package com.spotify.confidence;

import com.google.common.annotations.VisibleForTesting;
import com.google.protobuf.CodedOutputStream;
import com.spotify.confidence.shaded.flags.resolver.v1.ResolveReason;
import com.spotify.telemetry.v1.LibraryTraces;
import com.spotify.telemetry.v1.Monitoring;
import com.spotify.telemetry.v1.Platform;
import java.util.ArrayDeque;
import java.util.function.Consumer;
import javax.annotation.Nullable;

public class Telemetry {
  static final int MAX_UPLOAD_BYTES = 256 * 1024;
  // Room for client_secret, wrapper fields and growth of nested length prefixes.
  private static final int REQUEST_OVERHEAD_BYTES = 512;
  private static final int TRACES_FIELD_NUMBER = 3;

  private final ArrayDeque<LibraryTraces.Trace> traces = new ArrayDeque<>();
  private final boolean isProvider;
  private final @Nullable Consumer<Monitoring> uploader;
  private final int maxBytes;
  private int tracesBytes = 0;

  public Telemetry() {
    this(false);
  }

  public Telemetry(boolean isProvider) {
    this(isProvider, null);
  }

  public Telemetry(boolean isProvider, @Nullable Consumer<Monitoring> uploader) {
    this(isProvider, uploader, MAX_UPLOAD_BYTES);
  }

  @VisibleForTesting
  Telemetry(boolean isProvider, @Nullable Consumer<Monitoring> uploader, int maxBytes) {
    this.isProvider = isProvider;
    this.uploader = uploader;
    this.maxBytes = maxBytes - REQUEST_OVERHEAD_BYTES;
  }

  public void appendLatency(long latency) {
    append(
        LibraryTraces.Trace.newBuilder()
            .setId(LibraryTraces.TraceId.TRACE_ID_RESOLVE_LATENCY)
            .setRequestTrace(
                LibraryTraces.Trace.RequestTrace.newBuilder()
                    .setMillisecondDuration(latency)
                    .setStatus(LibraryTraces.Trace.RequestTrace.Status.STATUS_SUCCESS)
                    .build())
            .build());
  }

  public void appendEvaluation(
      LibraryTraces.Trace.EvaluationTrace.EvaluationReason reason,
      LibraryTraces.Trace.EvaluationTrace.EvaluationErrorCode errorCode) {
    append(
        LibraryTraces.Trace.newBuilder()
            .setId(LibraryTraces.TraceId.TRACE_ID_FLAG_EVALUATION)
            .setEvaluationTrace(
                LibraryTraces.Trace.EvaluationTrace.newBuilder()
                    .setReason(reason)
                    .setErrorCode(errorCode)
                    .build())
            .build());
  }

  private void append(LibraryTraces.Trace trace) {
    final int size = CodedOutputStream.computeMessageSize(TRACES_FIELD_NUMBER, trace);
    Monitoring toUpload = null;
    synchronized (this) {
      if (uploader != null && !traces.isEmpty() && tracesBytes + size > maxBytes) {
        toUpload = drain();
      }
      while (!traces.isEmpty() && tracesBytes + size > maxBytes) {
        tracesBytes -= CodedOutputStream.computeMessageSize(TRACES_FIELD_NUMBER, traces.poll());
      }
      traces.add(trace);
      tracesBytes += size;
    }
    upload(toUpload);
  }

  /** Uploads buffered traces, fire-and-forget. */
  public void flush() {
    final Monitoring toUpload;
    synchronized (this) {
      toUpload = traces.isEmpty() ? null : drain();
    }
    upload(toUpload);
  }

  private Monitoring drain() {
    final Monitoring snapshot = getSnapshotInternal();
    traces.clear();
    tracesBytes = 0;
    return snapshot;
  }

  private void upload(@Nullable Monitoring monitoring) {
    if (monitoring == null || uploader == null) return;
    try {
      uploader.accept(monitoring);
    } catch (RuntimeException ignored) {
      // Telemetry must never fail the caller.
    }
  }

  public static LibraryTraces.Trace.EvaluationTrace.EvaluationReason mapReason(
      ResolveReason resolveReason, @Nullable ErrorType errorType) {
    if (errorType != null) {
      return LibraryTraces.Trace.EvaluationTrace.EvaluationReason.EVALUATION_REASON_ERROR;
    }
    switch (resolveReason) {
      case RESOLVE_REASON_MATCH:
        return LibraryTraces.Trace.EvaluationTrace.EvaluationReason
            .EVALUATION_REASON_TARGETING_MATCH;
      case RESOLVE_REASON_NO_SEGMENT_MATCH:
      case RESOLVE_REASON_NO_TREATMENT_MATCH:
        return LibraryTraces.Trace.EvaluationTrace.EvaluationReason.EVALUATION_REASON_DEFAULT;
      case RESOLVE_REASON_FLAG_ARCHIVED:
        return LibraryTraces.Trace.EvaluationTrace.EvaluationReason.EVALUATION_REASON_DISABLED;
      case RESOLVE_REASON_TARGETING_KEY_ERROR:
      case RESOLVE_REASON_ERROR:
        return LibraryTraces.Trace.EvaluationTrace.EvaluationReason.EVALUATION_REASON_ERROR;
      default:
        return LibraryTraces.Trace.EvaluationTrace.EvaluationReason.EVALUATION_REASON_UNSPECIFIED;
    }
  }

  public static LibraryTraces.Trace.EvaluationTrace.EvaluationErrorCode mapErrorCode(
      ResolveReason resolveReason, @Nullable ErrorType errorType) {
    if (errorType != null) {
      switch (errorType) {
        case FLAG_NOT_FOUND:
          return LibraryTraces.Trace.EvaluationTrace.EvaluationErrorCode
              .EVALUATION_ERROR_CODE_FLAG_NOT_FOUND;
        case INVALID_VALUE_TYPE:
          return LibraryTraces.Trace.EvaluationTrace.EvaluationErrorCode
              .EVALUATION_ERROR_CODE_TYPE_MISMATCH;
        case INVALID_CONTEXT:
          return LibraryTraces.Trace.EvaluationTrace.EvaluationErrorCode
              .EVALUATION_ERROR_CODE_INVALID_CONTEXT;
        case PARSE_ERROR:
          return LibraryTraces.Trace.EvaluationTrace.EvaluationErrorCode
              .EVALUATION_ERROR_CODE_PARSE_ERROR;
        case PROVIDER_NOT_READY:
          return LibraryTraces.Trace.EvaluationTrace.EvaluationErrorCode
              .EVALUATION_ERROR_CODE_PROVIDER_NOT_READY;
        default:
          return LibraryTraces.Trace.EvaluationTrace.EvaluationErrorCode
              .EVALUATION_ERROR_CODE_GENERAL;
      }
    }
    switch (resolveReason) {
      case RESOLVE_REASON_TARGETING_KEY_ERROR:
        return LibraryTraces.Trace.EvaluationTrace.EvaluationErrorCode
            .EVALUATION_ERROR_CODE_TARGETING_KEY_MISSING;
      case RESOLVE_REASON_ERROR:
        return LibraryTraces.Trace.EvaluationTrace.EvaluationErrorCode
            .EVALUATION_ERROR_CODE_GENERAL;
      default:
        return LibraryTraces.Trace.EvaluationTrace.EvaluationErrorCode
            .EVALUATION_ERROR_CODE_UNSPECIFIED;
    }
  }

  @VisibleForTesting
  public synchronized Monitoring getSnapshotInternal() {
    final LibraryTraces libraryTraces =
        LibraryTraces.newBuilder()
            .setLibrary(
                isProvider
                    ? LibraryTraces.Library.LIBRARY_OPEN_FEATURE
                    : LibraryTraces.Library.LIBRARY_CONFIDENCE)
            .setLibraryVersion(ConfidenceUtils.getSdkVersion())
            .addAllTraces(traces)
            .build();

    return Monitoring.newBuilder()
        .setPlatform(Platform.PLATFORM_JAVA)
        .addLibraryTraces(libraryTraces)
        .build();
  }

  public boolean isProvider() {
    return isProvider;
  }
}
