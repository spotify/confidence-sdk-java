package com.spotify.confidence;

import com.google.common.base.Strings;
import com.google.protobuf.Struct;
import com.spotify.confidence.shaded.flags.resolver.v1.*;
import com.spotify.confidence.shaded.flags.resolver.v1.Sdk.Builder;
import com.spotify.telemetry.v1.Monitoring;
import io.grpc.ManagedChannel;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

public class GrpcFlagResolver implements FlagResolver {
  private final ManagedChannel managedChannel;
  private final String clientSecret;
  private final Builder sdkBuilder = Sdk.newBuilder().setVersion(ConfidenceUtils.getSdkVersion());

  private final FlagResolverServiceGrpc.FlagResolverServiceFutureStub stub;
  private final InternalFlagLoggerServiceGrpc.InternalFlagLoggerServiceFutureStub telemetryStub;
  private final int deadlineMillis;

  public GrpcFlagResolver(String clientSecret, ManagedChannel managedChannel, int deadlineMillis) {
    if (Strings.isNullOrEmpty(clientSecret)) {
      throw new IllegalArgumentException("clientSecret must be a non-empty string.");
    }
    this.clientSecret = clientSecret;
    this.managedChannel = managedChannel;
    this.deadlineMillis = deadlineMillis;
    this.stub = FlagResolverServiceGrpc.newFutureStub(managedChannel);
    this.telemetryStub = InternalFlagLoggerServiceGrpc.newFutureStub(managedChannel);
  }

  public CompletableFuture<ResolveFlagsResponse> resolve(
      String flag, Struct context, Boolean isProvider) {
    return GrpcUtil.toCompletableFuture(
        stub.withDeadlineAfter(deadlineMillis, TimeUnit.MILLISECONDS)
            .resolveFlags(
                ResolveFlagsRequest.newBuilder()
                    .setClientSecret(this.clientSecret)
                    .addAllFlags(List.of(flag))
                    .setEvaluationContext(context)
                    .setSdk(
                        sdkBuilder
                            .setId(
                                isProvider
                                    ? SdkId.SDK_ID_JAVA_PROVIDER
                                    : SdkId.SDK_ID_JAVA_CONFIDENCE)
                            .build())
                    .setApply(true)
                    .build()));
  }

  /** Fire-and-forget, at-most-once: failures are ignored and never retried. */
  public void uploadTelemetry(Monitoring monitoring) {
    telemetryStub
        .withDeadlineAfter(deadlineMillis, TimeUnit.MILLISECONDS)
        .uploadTelemetry(
            UploadTelemetryRequest.newBuilder()
                .setClientSecret(clientSecret)
                .setMonitoring(monitoring)
                .build());
  }

  public void close() {
    // Graceful shutdown so a final telemetry upload started on close can complete.
    managedChannel.shutdown();
  }
}
