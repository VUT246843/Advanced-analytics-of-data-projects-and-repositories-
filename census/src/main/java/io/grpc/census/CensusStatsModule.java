        inboundMessageCountUpdater.getAndIncrement(this);
    @SuppressWarnings("NonAtomicVolatileUpdate")
    private static final AtomicLongFieldUpdater<ServerTracer> inboundUncompressedSizeUpdater;
        if (--activeStreams == 0) {
        tmpOutboundWireSizeUpdater = null;
        inboundWireSizeUpdater.getAndAdd(this, bytes);
            AtomicIntegerFieldUpdater.newUpdater(ServerTracer.class, "streamClosed");
import java.util.concurrent.TimeUnit;
            AtomicLongFieldUpdater.newUpdater(ServerTracer.class, "outboundWireSize");
import java.util.logging.Logger;

      } else {
              new SimpleForwardingClientCallListener<RespT>(responseListener) {
    @Override
              } catch (TagContextSerializationException e) {
import io.grpc.StreamTracer;
        headers.discardAll(module.statsHeader);
      }
        return;
    @Override
      if (outboundWireSizeUpdater != null) {
      statusCode = status.getCode();
      outboundMessageCountUpdater = tmpOutboundMessageCountUpdater;
     */
      }
              .put(RpcMeasureConstants.GRPC_SERVER_RECEIVED_MESSAGES_PER_RPC, inboundMessageCount)

      AtomicIntegerFieldUpdater<ServerTracer> tmpStreamClosedUpdater;
        CensusStatsModule module,
    public void outboundWireSize(long bytes) {
              try {
      this.stopwatch = module.stopwatchSupplier.get().start();
import io.grpc.MethodDescriptor;
          return;
      TagValue statusTag = TagValue.create(statusCode.toString());
            AtomicLongFieldUpdater.newUpdater(ClientTracer.class, "inboundWireSize");

        tmpOutboundWireSizeUpdater =
                  DeprecatedCensusConstants.RPC_CLIENT_UNCOMPRESSED_REQUEST_BYTES,
      startCtx = module.tagger.toBuilder(parentCtx)
 *
              .put(RpcMeasureConstants.GRPC_SERVER_RECEIVED_BYTES_PER_RPC, (double) inboundWireSize)
      }
    private final CensusStatsModule module;
      AtomicLongFieldUpdater<ServerTracer> tmpInboundMessageCountUpdater;
            .put(RpcMeasureConstants.GRPC_CLIENT_STARTED_RPCS, 1)
      AtomicLongFieldUpdater<ServerTracer> tmpOutboundUncompressedSizeUpdater;
    private static final AtomicLongFieldUpdater<ClientTracer> inboundUncompressedSizeUpdater;
 * Copyright 2016 The gRPC Authors
        outboundUncompressedSize += bytes;
      final Tagger tagger,
      AtomicLongFieldUpdater<ClientTracer> tmpOutboundMessageCountUpdater;
          module
      module.recordRealTimeMetric(
                return tagCtxSerializer.toByteArray(context);
     * (potentially racy) direct updates of the volatile variables.
          // point.
      inboundUncompressedSizeUpdater = tmpInboundUncompressedSizeUpdater;
      if (!module.recordRetryMetrics) {
    @Override
          return new ClientStreamTracer() {};
        if (++activeStreams == 1 && stopwatch.isRunning()) {
      long elapsedTimeNanos = stopwatch.elapsed(TimeUnit.NANOSECONDS);
      this.parentCtx = checkNotNull(parentCtx, "parentCtx");
import java.util.logging.Level;
  final Metadata.Key<TagContext> statsHeader;
      ClientStreamTracer.Factory {
    public void inboundWireSize(long bytes) {
    this.propagateTags = propagateTags;
    final Stopwatch stopwatch;
    public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
     * JDK reflection API that triggers a NoSuchFieldException. When this occurs, we fallback to
              // removed.
          retryDelayNanos = stopwatch.elapsed(TimeUnit.NANOSECONDS);
     *
    private final AtomicLong attemptsPerCall = new AtomicLong();
    private static final AtomicLongFieldUpdater<ClientTracer> outboundUncompressedSizeUpdater;
    private final CensusStatsModule module;
              .put(
      this.info = info;
    @Nullable
    }
              .toBuilder(startCtx)
      } else {
    static {
              .tagger
      if (attempts > 0) {
                  DeprecatedCensusConstants.RPC_SERVER_UNCOMPRESSED_RESPONSE_BYTES,
        inboundWireSize += bytes;
              .put(RpcMeasureConstants.GRPC_SERVER_SENT_MESSAGES_PER_RPC, outboundMessageCount)
      } else if (inboundMetricTracer != null) {
            }
      AtomicLongFieldUpdater<ClientTracer> tmpOutboundWireSizeUpdater;
    void callEnded(Status status) {

    @GuardedBy("lock")
import javax.annotation.Nullable;
      this.startCtx = startCtx;
      module.recordRealTimeMetric(
            @Override
            "grpc.io/client/retries_per_call", "Number of retries per call", "1");
              // TODO(carl-mastrangelo): currently we only make sure the correctness. We may need to
      this.stopwatch = module.stopwatchSupplier.get().start();
    static final MeasureLong RETRIES_PER_CALL =
      if (!module.recordFinishedRpcs) {
      measureMap.record(
    @Nullable private static final AtomicLongFieldUpdater<ServerTracer> inboundWireSizeUpdater;
          });
      if (inboundReceivedOrClosed.compareAndSet(false, true)) {
    static {
 * Licensed under the Apache License, Version 2.0 (the "License");
      measureMap.record(
              // The latency is double value
    // Called whenever each attempt is ended.
    @SuppressWarnings({"NonAtomicVolatileUpdate", "NonAtomicOperationOnVolatileField"})
          startCtx, RpcMeasureConstants.GRPC_CLIENT_RECEIVED_BYTES_PER_METHOD, (double) bytes);
      MeasureMap measureMap =
        }
  private final boolean recordStartedRpcs;
 *
    public ServerStreamTracer newServerStreamTracer(String fullMethodName, Metadata headers) {
    }
     * (potentially racy) direct updates of the volatile variables.
    @SuppressWarnings("NonAtomicVolatileUpdate")
        outboundMessageCount++;
final class CensusStatsModule {
    ClientTracer(
            public TagContext parseBytes(byte[] serialized) {
 * Unless required by applicable law or agreed to in writing, software

        Tags.getTagPropagationComponent().getBinarySerializer(),
  /**
      Deadline deadline = info.getCallOptions().getDeadline();
      final TagContextBinarySerializer tagCtxSerializer,
  private static final class ClientTracer extends ClientStreamTracer {
        measureMap.put(DeprecatedCensusConstants.RPC_CLIENT_ERROR_COUNT, 1);
              .put(DeprecatedCensusConstants.RPC_CLIENT_FINISHED_COUNT, 1)
      if (inboundMessageCountUpdater != null) {
    }

        propagateTags, recordStartedRpcs, recordFinishedRpcs, recordRealTimeMetrics,
      TagContext parentCtx = tagger.getCurrentTagContext();
      }
        tmpInboundUncompressedSizeUpdater =
    public void streamClosed(Status status) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
                  roundtripNanos / NANOS_PER_MILLI)
              .put(RpcMeasureConstants.GRPC_CLIENT_SENT_MESSAGES_PER_RPC, outboundMessageCount)
    }
        if (streamClosedUpdater.getAndSet(this, 1) != 0) {
    public void inboundUncompressedSize(long bytes) {
              // TODO(songya): remove the deprecated measure constants once they are completed
    private long retryDelayNanos;
 * distributed under the License is distributed on an "AS IS" BASIS,
          stopwatch.start();
  final class StatsClientInterceptor implements ClientInterceptor {
  }
    }
 * starts earlier than the ServerCall.  Therefore, only one tracer is created per stream/call and
          parentCtx, RpcMeasureConstants.GRPC_SERVER_SENT_MESSAGES_PER_METHOD, 1);
  }
        tmpOutboundMessageCountUpdater =
        tmpStreamClosedUpdater = null;
      };
      }
      roundtripNanos = stopwatch.elapsed(TimeUnit.NANOSECONDS);

    @SuppressWarnings("NonAtomicVolatileUpdate")
        inboundWireSizeUpdater.getAndAdd(this, bytes);
import io.grpc.Deadline;
        }
    }

        Measure.MeasureLong.create(

    private volatile long inboundWireSize;
  private static final class ServerTracer extends ServerStreamTracer {
      return new ClientTracer(this, module, parentCtx, startCtx, info);
      outboundWireSizeUpdater = tmpOutboundWireSizeUpdater;
import io.grpc.CallOptions;

                return tagCtxSerializer.fromByteArray(serialized);
        Tags.getTagger(),
import com.google.errorprone.annotations.concurrent.GuardedBy;
        outboundMessageCountUpdater.getAndIncrement(this);
        tmpInboundWireSizeUpdater = null;
              .put(DeprecatedCensusConstants.RPC_SERVER_FINISHED_COUNT, 1)
      module.recordRealTimeMetric(
      long attempts = attemptsPerCall.get();
      this.attemptsState = attemptsState;
import io.grpc.ClientStreamTracer.StreamInfo;
    static final MeasureDouble RETRY_DELAY_PER_CALL =
import io.opencensus.stats.Measure;
     * Record a finished stream and mark the current time as the end time.
          startCtx, RpcMeasureConstants.GRPC_CLIENT_RECEIVED_MESSAGES_PER_METHOD, 1);
      TagContext parentCtx = headers.get(statsHeader);
      if (shouldRecordFinishedCall) {
     * When using Atomic*FieldUpdater, some Samsung Android 5.0.x devices encounter a bug in their
import io.grpc.Attributes;
    @Nullable private static final AtomicLongFieldUpdater<ClientTracer> inboundWireSizeUpdater;
    return new StatsClientInterceptor();
          if (callEnded && !finishedCallToBeRecorded) {
 *     http://www.apache.org/licenses/LICENSE-2.0
    }
          .put(API_LATENCY_PER_CALL, callLatencyNanos / NANOS_PER_MILLI);
    private final Stopwatch stopwatch;
      TagValue methodTag = TagValue.create(fullMethodName);
    }
        // When the server's deadline expires, it can only reset the stream with CANCEL and no
    @SuppressWarnings("NonAtomicVolatileUpdate")
      attemptsState.attemptEnded();
              // The latency is double value
      synchronized (lock) {
              },
        }
              .put(
    @Override
              .put(
      AtomicLongFieldUpdater<ServerTracer> tmpInboundUncompressedSizeUpdater;


      if (outboundUncompressedSizeUpdater != null) {
        Metadata.Key.of("grpc-tags-bin", new Metadata.BinaryMarshaller<TagContext>() {
    private long callLatencyNanos;


}
      }
      boolean recordRealTimeMetrics, boolean recordRetryMetrics) {
      MeasureMap measureMap =
  private void recordRealTimeMetric(TagContext ctx, MeasureLong measure, long value) {
      }

      }
        }
import io.opencensus.stats.StatsRecorder;
      module.recordRealTimeMetric(
  /**
  @VisibleForTesting
    @SuppressWarnings("NonAtomicVolatileUpdate")

      } else {
 * You may obtain a copy of the License at
import io.opencensus.tags.TagContext;
  }
      }
        outboundMessageCount++;
      return ContextUtils.withValue(context, parentCtx);
import io.opencensus.tags.propagation.TagContextBinarySerializer;

        }
      if (inboundReceivedOrClosed.compareAndSet(false, true)) {
      callStopwatch.stop();
          .putLocal(RpcMeasureConstants.GRPC_CLIENT_METHOD, methodTag)
  static final class CallAttemptsTracerFactory extends
 * <p>On the server-side, there is only one ServerStream per each ServerCall, and ServerStream
    public void outboundUncompressedSize(long bytes) {
      } // Otherwise will report stats in callEnded() to guarantee all inbound metrics are recorded.
    @GuardedBy("lock")
  private final boolean propagateTags;
        outboundUncompressedSizeUpdater.getAndAdd(this, bytes);
    }
              } catch (Exception e) {

 * <p>On the client-side, a factory is created for each call, and the factory creates a stream
        parentCtx = tagger.empty();
      if (inboundWireSizeUpdater != null) {

        ClientTracer tracer = new ClientTracer(this, module, parentCtx, startCtx, null);
import io.grpc.ServerStreamTracer;
          module
      }
        tmpInboundWireSizeUpdater =
      } else {
import io.opencensus.tags.propagation.TagContextSerializationException;
    private final Stopwatch stopwatch;
      measureMap.record(
            finishedCallToBeRecorded = true;
   * Creates a {@link CensusStatsModule} with the given OpenCensus implementation.
        tmpInboundUncompressedSizeUpdater = null;
  CensusStatsModule(

      } else {
      ClientCall<ReqT, RespT> call =
          recordFinishedAttempt();
      outboundMessageCountUpdater = tmpOutboundMessageCountUpdater;
    @Nullable
        recordFinishedCall();
        retriesPerCall = attempts - 1;
    private static final AtomicLongFieldUpdater<ServerTracer> outboundUncompressedSizeUpdater;
      boolean shouldRecordFinishedCall = false;
        tracer.statusCode = status.getCode();
    private Status status;
    }
    this.recordRetryMetrics = recordRetryMetrics;
    return new ServerTracerFactory();
          finishedCallToBeRecorded = true;
      }
          headers.put(module.statsHeader, parentCtx);

      this.callStopwatch = module.stopwatchSupplier.get().start();
              .toBuilder(parentCtx)
    }
      this.parentCtx = checkNotNull(parentCtx, "parentCtx");

        tracer.roundtripNanos = stopwatch.elapsed(TimeUnit.NANOSECONDS);
    public ClientStreamTracer newClientStreamTracer(StreamInfo info, Metadata metadata) {
    @Override
        tmpInboundUncompressedSizeUpdater =

    final CensusStatsModule module;
      AtomicLongFieldUpdater<ClientTracer> tmpInboundMessageCountUpdater;
      } else {

    @Override
          stopwatch.stop();
        inboundUncompressedSize += bytes;

    @Nullable private static final AtomicLongFieldUpdater<ClientTracer> outboundWireSizeUpdater;
    @Override

        if (activeStreams == 0 && !finishedCallToBeRecorded) {
    @Nullable private static final AtomicLongFieldUpdater<ServerTracer> outboundWireSizeUpdater;
    this(
        return;
      AtomicLongFieldUpdater<ServerTracer> tmpOutboundMessageCountUpdater;
    }
              .build();
    }
      TagValue methodTag = TagValue.create(fullMethodName);
    }
   */
        tracer.recordFinishedAttempt();
        callEnded = true;
    private boolean callEnded;
      inboundMessageCountUpdater = tmpInboundMessageCountUpdater;
                logger.log(Level.FINE, "Failed to parse stats header", e);
  private static final Logger logger = Logger.getLogger(CensusStatsModule.class.getName());
        return;
        // Because inboundUncompressedSize() might be called after streamClosed(),
    public void inboundMessage(int seqNo) {
      boolean propagateTags, boolean recordStartedRpcs, boolean recordFinishedRpcs,
      }
                @Override
    }
     * JDK reflection API that triggers a NoSuchFieldException. When this occurs, we fallback to
    private volatile long outboundMessageCount;
import io.grpc.census.internal.DeprecatedCensusConstants;
  }
        }
                  tracerFactory.callEnded(status);
      }
      if (outboundWireSizeUpdater != null) {

              .put(RpcMeasureConstants.GRPC_CLIENT_RECEIVED_BYTES_PER_RPC, (double) inboundWireSize)
    public Context filterContext(Context context) {
      if (module.recordStartedRpcs) {
      try {
    volatile long inboundUncompressedSize;
        stopwatchSupplier,
      if (outboundMessageCountUpdater != null) {
import io.grpc.ForwardingClientCallListener.SimpleForwardingClientCallListener;
  }
      }
      streamClosedUpdater = tmpStreamClosedUpdater;
import java.util.concurrent.atomic.AtomicLong;
              .put(RpcMeasureConstants.GRPC_CLIENT_RECEIVED_MESSAGES_PER_RPC, inboundMessageCount)
        inboundMessageCount++;
    @Override
              .statsRecorder

import io.grpc.Context;
      }
    @Override
        TagContext parentCtx) {
  /**
  @VisibleForTesting
        inboundMessageCountUpdater.getAndIncrement(this);
          startCtx, RpcMeasureConstants.GRPC_CLIENT_SENT_BYTES_PER_METHOD, (double) bytes);
    @Nullable private static final AtomicLongFieldUpdater<ClientTracer> inboundMessageCountUpdater;
        tmpOutboundMessageCountUpdater = null;
 * See the License for the specific language governing permissions and
    CallAttemptsTracerFactory(
    static final MeasureLong TRANSPARENT_RETRIES_PER_CALL =
    private volatile long outboundUncompressedSize;
      MeasureMap measureMap = module.statsRecorder.newMeasureMap()
 * tracer. It's the tracer that reports per-attempt stats, and the factory that reports the stats

          return;
   * Creates a {@link CensusStatsModule} with the default OpenCensus implementation.
          .put(RETRIES_PER_CALL, retriesPerCall)
        module.statsRecorder.newMeasureMap()
    volatile long inboundWireSize;
    private final TagContext parentCtx;
    @Override
            AtomicLongFieldUpdater.newUpdater(ServerTracer.class, "inboundWireSize");
          parentCtx, RpcMeasureConstants.GRPC_SERVER_SENT_BYTES_PER_METHOD, (double) bytes);
    ClientTracer inboundMetricTracer;
                  super.onClose(status, trailers);
        attemptsState.inboundMetricTracer = this;
      measureMap.record(ctx);
        if (deadline.isExpired()) {
    public void inboundUncompressedSize(long bytes) {

        tmpOutboundUncompressedSizeUpdater =
      this.module = checkNotNull(module, "module");
          }
                  RpcMeasureConstants.GRPC_CLIENT_ROUNDTRIP_LATENCY,
 * tracer for each attempt. If there is no stream created when the call is ended, we still create a
    @Override
              .statsRecorder
      }
        // Record here in case newClientStreamTracer() would never be called.
            AtomicLongFieldUpdater.newUpdater(ServerTracer.class, "inboundUncompressedSize");
import io.opencensus.stats.Stats;
        tmpInboundWireSizeUpdater = null;
        Measure.MeasureLong.create(
     * When using Atomic*FieldUpdater, some Samsung Android 5.0.x devices encounter a bug in their
              .tagger

import io.opencensus.tags.unsafe.ContextUtils;
package io.grpc.census;
      if (module.propagateTags) {
    /*
            .put(RpcMeasureConstants.GRPC_SERVER_STARTED_RPCS, 1)
      }
      module.recordRealTimeMetric(
          // TODO(https://github.com/grpc/grpc-java/issues/7921): this shouldn't happen
      AtomicLongFieldUpdater<ClientTracer> tmpInboundUncompressedSizeUpdater;
              headers);
        outboundWireSizeUpdater.getAndAdd(this, bytes);
    @Override
    /**
            .record(startCtx);
            "grpc.io/client/transparent_retries_per_call", "Transparent retries per call", "1");
  CensusStatsModule(Supplier<Stopwatch> stopwatchSupplier,
      stopwatch.stop();
      }

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
            AtomicLongFieldUpdater.newUpdater(ClientTracer.class, "outboundUncompressedSize");
    final StreamInfo info;
    this.recordFinishedRpcs = recordFinishedRpcs;

        if (!module.tagger.empty().equals(parentCtx)) {
    }
    @Override
      inboundUncompressedSizeUpdater = tmpInboundUncompressedSizeUpdater;
          module.tagger
 *
            AtomicLongFieldUpdater.newUpdater(ClientTracer.class, "inboundMessageCount");
    @SuppressWarnings("NonAtomicVolatileUpdate")
    final CallAttemptsTracerFactory attemptsState;
  ServerStreamTracer.Factory getServerTracerFactory() {
              try {
  /**
              .build());
import com.google.common.base.Stopwatch;
      try {
 * Provides factories for {@link StreamTracer} that records stats to Census.
    @Override
  }
      }
    /*
import io.grpc.ClientCall;
import io.grpc.Status;
                return tagger.empty();
  }
      if (outboundMessageCountUpdater != null) {
        outboundWireSizeUpdater.getAndAdd(this, bytes);
    public void outboundUncompressedSize(long bytes) {
      this.status = status;
  @VisibleForTesting
    checkNotNull(tagCtxSerializer, "tagCtxSerializer");
    volatile long inboundMessageCount;
    private final String fullMethodName;
      if (streamClosedUpdater != null) {
      inboundWireSizeUpdater = tmpInboundWireSizeUpdater;
    public void outboundMessage(int seqNo) {
        }
        CallAttemptsTracerFactory attemptsState, CensusStatsModule module, TagContext parentCtx,
import io.grpc.Metadata;
    long roundtripNanos;
        inboundMessageCount++;
        // description. Since our timer may be delayed in firing, we double-check the deadline and
      measureMap.record(ctx);
      TagValue statusTag = TagValue.create(status.getCode().toString());
      } else {
      }
    final AtomicBoolean inboundReceivedOrClosed = new AtomicBoolean();
    }
        streamClosed = 1;
      this.stopwatch = module.stopwatchSupplier.get();
     * is a no-op.
            AtomicLongFieldUpdater.newUpdater(ClientTracer.class, "outboundMessageCount");
            @Override
      final CallAttemptsTracerFactory tracerFactory = new CallAttemptsTracerFactory(
      } else {
        CensusStatsModule module, TagContext parentCtx, String fullMethodName) {
          // Stream is closed early. So no need to record metrics for any inbound events after this
    @GuardedBy("lock")
  ClientInterceptor getClientInterceptor() {
    @Override
      inboundWireSizeUpdater = tmpInboundWireSizeUpdater;
      if (outboundUncompressedSizeUpdater != null) {
    volatile long outboundUncompressedSize;
        // so inboundMetricTracer.statusCode is guaranteed to be assigned already.
import io.opencensus.stats.Measure.MeasureDouble;

  final class ServerTracerFactory extends ServerStreamTracer.Factory {
      }
      if (shouldRecordFinishedCall) {
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
              .build());
import io.opencensus.tags.Tagger;
      if (inboundMessageCountUpdater != null) {
        tmpOutboundUncompressedSizeUpdater = null;
  private final boolean recordFinishedRpcs;
    @Nullable
    volatile long outboundWireSize;
          tagger
  }
              .putLocal(RpcMeasureConstants.GRPC_SERVER_METHOD, methodTag)
/**
        MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {
    private final TagContext startCtx;
      synchronized (lock) {
    @Nullable private static final AtomicLongFieldUpdater<ServerTracer> outboundMessageCountUpdater;
        tmpInboundMessageCountUpdater =
              .putLocal(RpcMeasureConstants.GRPC_CLIENT_METHOD, methodTag)

        outboundWireSize += bytes;
 * limitations under the License.

    private final Object lock = new Object();
    this.tagger = checkNotNull(tagger, "tagger");
        attemptsPerCall.incrementAndGet();
      TagValue statusTag = TagValue.create(status.getCode().toString());
    }
        tmpOutboundWireSizeUpdater = null;
        outboundUncompressedSizeUpdater.getAndAdd(this, bytes);
          return;
      } else {
    }
    @SuppressWarnings("NonAtomicVolatileUpdate")
    @Override
import io.grpc.ForwardingClientCall.SimpleForwardingClientCall;
    @Nullable private static final AtomicIntegerFieldUpdater<ServerTracer> streamClosedUpdater;
    private volatile long inboundUncompressedSize;
import static io.grpc.census.internal.ObservabilityCensusConstants.API_LATENCY_PER_CALL;
              .toBuilder(parentCtx)

            "grpc.io/client/retry_delay_per_call", "Retry delay per call", "ms");
        tmpInboundUncompressedSizeUpdater = null;
              }
    public void inboundMessage(int seqNo) {
    @SuppressWarnings("NonAtomicVolatileUpdate")

import io.opencensus.stats.MeasureMap;
              .put(RpcMeasureConstants.GRPC_CLIENT_SENT_BYTES_PER_RPC, (double) outboundWireSize)
 *
      }
    if (recordRealTimeMetrics) {
        inboundMetricTracer.recordFinishedAttempt();
      TagValue methodTag = TagValue.create(fullMethodName);
      if (!module.recordFinishedRpcs) {
        }
    @Nullable
      module.recordRealTimeMetric(
  }
        module.statsRecorder.newMeasureMap()
     */
              .put(RpcMeasureConstants.GRPC_SERVER_SENT_BYTES_PER_RPC, (double) outboundWireSize)
import io.opencensus.tags.Tags;
            AtomicLongFieldUpdater.newUpdater(ServerTracer.class, "outboundMessageCount");
      AtomicLongFieldUpdater<ClientTracer> tmpOutboundUncompressedSizeUpdater;
   * Returns the client interceptor that facilitates Census-based stats reporting.
   */
                  (double) outboundUncompressedSize)
    // TODO(zdapeng): optimize memory allocation using AtomicFieldUpdater.
              .build());
    this.stopwatchSupplier = checkNotNull(stopwatchSupplier, "stopwatchSupplier");
    // write @GuardedBy("lock") and happens before read
    }
      }
   * Returns the server tracer factory.
        if (callEnded) {

      }
      boolean propagateTags, boolean recordStartedRpcs, boolean recordFinishedRpcs,
import static com.google.common.base.Preconditions.checkNotNull;

 * you may not use this file except in compliance with the License.

              .put(
      MeasureMap measureMap = statsRecorder.newMeasureMap().put(measure, value);
    this.recordRealTimeMetrics = recordRealTimeMetrics;
import io.grpc.ClientInterceptor;
            shouldRecordFinishedCall = true;
      boolean recordRealTimeMetrics, boolean recordRetryMetrics) {
    volatile long outboundMessageCount;
        if (streamClosed != 0) {
            .record(startCtx);
    private final Stopwatch callStopwatch;
        tmpStreamClosedUpdater =
/*
              .putLocal(RpcMeasureConstants.GRPC_CLIENT_STATUS, statusTag)
 */
        // activeStreams has been decremented to 0 by attemptEnded(),
      if (info.isTransparentRetry()) {
      long retriesPerCall = 0;
    ServerTracer(
      synchronized (lock) {
    public void inboundWireSize(long bytes) {
      module.recordRealTimeMetric(
 *
import io.opencensus.stats.Measure.MeasureLong;
    }
        }
    private boolean finishedCallToBeRecorded;
    }
      if (module.recordStartedRpcs) {
        tmpInboundMessageCountUpdater = null;

    this.recordStartedRpcs = recordStartedRpcs;
      }
      parentCtx =
                  (double) inboundUncompressedSize);
                  DeprecatedCensusConstants.RPC_SERVER_UNCOMPRESSED_REQUEST_BYTES,
          CensusStatsModule.this, parentCtx, method.getFullMethodName());
        }
      }
      this.parentCtx = parentCtx;
          shouldRecordFinishedCall = true;
      } else {
          startCtx, RpcMeasureConstants.GRPC_CLIENT_SENT_MESSAGES_PER_METHOD, 1);
  private final boolean recordRetryMetrics;
    public void outboundMessage(int seqNo) {
          statusCode = Code.DEADLINE_EXCEEDED;
        measureMap.put(DeprecatedCensusConstants.RPC_SERVER_ERROR_COUNT, 1);
              .newMeasureMap()
        tmpOutboundMessageCountUpdater =
      outboundUncompressedSizeUpdater = tmpOutboundUncompressedSizeUpdater;
        tmpInboundWireSizeUpdater =
        tmpOutboundWireSizeUpdater =
            .record(parentCtx);
        tmpOutboundUncompressedSizeUpdater = null;
import io.grpc.Status.Code;
            }
      if (statusCode != Code.OK) {
        tmpInboundMessageCountUpdater = null;
            AtomicLongFieldUpdater.newUpdater(ServerTracer.class, "outboundUncompressedSize");
     */

  private final boolean recordRealTimeMetrics;
      }
      if (attemptsPerCall.get() == 0) {
      } else {
    private final AtomicLong transparentRetriesPerCall = new AtomicLong();
    private int activeStreams;
    @Nullable private static final AtomicLongFieldUpdater<ClientTracer> outboundMessageCountUpdater;
              // optimize out the allocation and copy in the future.
    @SuppressWarnings("NonAtomicVolatileUpdate")
      } else {
import io.opencensus.contrib.grpc.metrics.RpcMeasureConstants;
  private final Supplier<Stopwatch> stopwatchSupplier;
              .put(
      if (inboundUncompressedSizeUpdater != null) {
    }
        tmpOutboundMessageCountUpdater = null;
                  RpcMeasureConstants.GRPC_SERVER_SERVER_LATENCY,
        logger.log(Level.SEVERE, "Creating atomic field updaters failed", t);

        inboundUncompressedSize += bytes;
              .put(
              .newMeasureMap()
    if (recordRealTimeMetrics) {
    @Override
          parentCtx, RpcMeasureConstants.GRPC_SERVER_RECEIVED_BYTES_PER_METHOD, (double) bytes);
      } else {
      StatsRecorder statsRecorder, Supplier<Stopwatch> stopwatchSupplier,
    }
      this.module = checkNotNull(module, "module");
        inboundUncompressedSizeUpdater.getAndAdd(this, bytes);
        TagContext startCtx, StreamInfo info) {
      // New RPCs on client-side inherit the tag context from the current Context.
      }
    }
        transparentRetriesPerCall.incrementAndGet();
    }
    void recordFinishedAttempt() {
      } catch (Throwable t) {
        outboundUncompressedSize += bytes;
      if (module.recordStartedRpcs && attemptsPerCall.get() > 0) {
import io.grpc.Channel;
   */
        }
import java.util.concurrent.atomic.AtomicBoolean;
        outboundWireSize += bytes;
      if (statusCode == Status.Code.CANCELLED && deadline != null) {
          .put(TRANSPARENT_RETRIES_PER_CALL, transparentRetriesPerCall.get())
    void recordFinishedCall() {
      }
              .putLocal(RpcMeasureConstants.GRPC_SERVER_STATUS, statusTag)
  private final Tagger tagger;
import com.google.common.annotations.VisibleForTesting;
      }
        module.statsRecorder.newMeasureMap()
        Stats.getStatsRecorder(),
      if (parentCtx == null) {
              }
    public void outboundWireSize(long bytes) {
      module.recordRealTimeMetric(
     * <p>Can be called from any thread without synchronization.  Calling it the second time or more
    private volatile int streamClosed;

            AtomicLongFieldUpdater.newUpdater(ClientTracer.class, "outboundWireSize");
        logger.log(Level.SEVERE, "Creating atomic field updaters failed", t);
      outboundWireSizeUpdater = tmpOutboundWireSizeUpdater;
      AtomicLongFieldUpdater<ServerTracer> tmpOutboundWireSizeUpdater;

            public byte[] toBytes(TagContext context) {
    // write happens before read
    }
import io.grpc.ClientStreamTracer;
          module
      if (inboundWireSizeUpdater != null) {
    @Override
      stopwatch.stop();
    @SuppressWarnings("NonAtomicVolatileUpdate")


            AtomicLongFieldUpdater.newUpdater(ServerTracer.class, "inboundMessageCount");
      }
    final TagContext parentCtx;
          // This can be the case when the called is cancelled but a retry attempt is created.
        Measure.MeasureDouble.create(
      } catch (Throwable t) {
        if (module.recordFinishedRpcs) {
      AtomicLongFieldUpdater<ServerTracer> tmpInboundWireSizeUpdater;

    @SuppressWarnings("NonAtomicVolatileUpdate")
    public void streamClosed(Status status) {
        if (finishedCallToBeRecorded) {
        tmpInboundMessageCountUpdater =
      } else {
    private volatile long inboundMessageCount;
        inboundUncompressedSizeUpdater.getAndAdd(this, bytes);
    @Nullable private static final AtomicLongFieldUpdater<ServerTracer> inboundMessageCountUpdater;
      if (!module.recordFinishedRpcs) {
              // TODO(songya): remove the deprecated measure constants once they are completed
              // removed.
          .build();
        // turn the failure into the likely more helpful DEADLINE_EXCEEDED status.
    void attemptEnded() {
      return new ServerTracer(CensusStatsModule.this, parentCtx);
      this.fullMethodName = checkNotNull(fullMethodName, "fullMethodName");
      }
      }

                  (double) inboundUncompressedSize);
      boolean shouldRecordFinishedCall = false;
              .putLocal(RpcMeasureConstants.GRPC_CLIENT_STATUS, statusTag)
    @Override
                public void onClose(Status status, Metadata trailers) {
    Code statusCode;
                  elapsedTimeNanos / NANOS_PER_MILLI)
        inboundWireSize += bytes;
      if (!status.isOk()) {
        recordFinishedCall();
                }

  private final StatsRecorder statsRecorder;
import io.opencensus.tags.TagValue;
              .toBuilder(parentCtx)
    }
  }
 * it's the tracer that reports the summary to Census.
        outboundMessageCountUpdater.getAndIncrement(this);
        // we will report stats in callEnded(). Note that this attempt is already committed.
  private void recordRealTimeMetric(TagContext ctx, MeasureDouble measure, double value) {
    final TagContext startCtx;
        tmpOutboundUncompressedSizeUpdater =
          delegate().start(
    public void streamCreated(Attributes transportAttrs, Metadata headers) {
          .put(RETRY_DELAY_PER_CALL, retryDelayNanos / NANOS_PER_MILLI)
    private final TagContext parentCtx;
    }
      }
      AtomicLongFieldUpdater<ClientTracer> tmpInboundWireSizeUpdater;
      return new SimpleForwardingClientCall<ReqT, RespT>(call) {
    }
                  DeprecatedCensusConstants.RPC_CLIENT_UNCOMPRESSED_RESPONSE_BYTES,
import com.google.common.base.Supplier;
            .put(RpcMeasureConstants.GRPC_CLIENT_STARTED_RPCS, 1)
      MeasureMap measureMap = statsRecorder.newMeasureMap().put(measure, value);
  }
   */
        public void start(Listener<RespT> responseListener, Metadata headers) {
      }
    private volatile long outboundWireSize;
        recordRetryMetrics);
        return;
      outboundUncompressedSizeUpdater = tmpOutboundUncompressedSizeUpdater;
                  (double) outboundUncompressedSize)
 */
      this.module = module;
    this.statsHeader =
      inboundMessageCountUpdater = tmpInboundMessageCountUpdater;
    this.statsRecorder = checkNotNull(statsRecorder, "statsRecorder");
        @Override
                throw new RuntimeException(e);
      if (inboundUncompressedSizeUpdater != null) {
      }
 * of the overall RPC, such as RETRIES_PER_CALL, to Census.
      callLatencyNanos = callStopwatch.elapsed(TimeUnit.NANOSECONDS);
  private static final double NANOS_PER_MILLI = TimeUnit.MILLISECONDS.toNanos(1);
            AtomicLongFieldUpdater.newUpdater(ClientTracer.class, "inboundUncompressedSize");
  @VisibleForTesting
          module
          next.newCall(method, callOptions.withStreamTracerFactory(tracerFactory));
          parentCtx, RpcMeasureConstants.GRPC_SERVER_RECEIVED_MESSAGES_PER_METHOD, 1);
