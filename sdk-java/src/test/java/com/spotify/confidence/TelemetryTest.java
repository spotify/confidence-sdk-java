package com.spotify.confidence;

import static org.assertj.core.api.Assertions.assertThat;

import com.google.protobuf.CodedOutputStream;
import com.spotify.telemetry.v1.LibraryTraces;
import com.spotify.telemetry.v1.Monitoring;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class TelemetryTest {
  private static final int CAP = 512 + 3 * latencyTraceSize();

  // Request overhead (512) is reserved by Telemetry, so CAP fits exactly three latency traces.
  private static int latencyTraceSize() {
    final Telemetry t = new Telemetry();
    t.appendLatency(100);
    final LibraryTraces.Trace trace = t.getSnapshotInternal().getLibraryTraces(0).getTraces(0);
    return CodedOutputStream.computeMessageSize(3, trace);
  }

  @Test
  void flushesBeforeTheTraceThatCrossesTheCap() {
    final List<Monitoring> uploads = new ArrayList<>();
    final Telemetry telemetry = new Telemetry(false, uploads::add, CAP);

    for (int i = 0; i < 3; i++) telemetry.appendLatency(100);
    assertThat(uploads).isEmpty();

    telemetry.appendLatency(100);
    assertThat(uploads).hasSize(1);
    assertThat(uploads.get(0).getLibraryTraces(0).getTracesCount()).isEqualTo(3);
    assertThat(telemetry.getSnapshotInternal().getLibraryTraces(0).getTracesCount()).isEqualTo(1);
  }

  @Test
  void dropsOldestWhenNoUploader() {
    final Telemetry telemetry = new Telemetry(false, null, CAP);
    for (int i = 0; i < 4; i++) telemetry.appendLatency(100 + i);

    final var traces = telemetry.getSnapshotInternal().getLibraryTraces(0).getTracesList();
    assertThat(traces).hasSize(3);
    assertThat(traces.get(0).getRequestTrace().getMillisecondDuration()).isEqualTo(101);
  }

  @Test
  void flushUploadsOnceAndSwallowsUploaderFailures() {
    final List<Monitoring> uploads = new ArrayList<>();
    final Telemetry telemetry =
        new Telemetry(
            false,
            m -> {
              uploads.add(m);
              throw new RuntimeException("boom");
            },
            CAP);
    telemetry.appendLatency(100);

    telemetry.flush();
    telemetry.flush();

    assertThat(uploads).hasSize(1);
  }
}
