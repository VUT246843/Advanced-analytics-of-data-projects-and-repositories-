 * distributed under the License is distributed on an "AS IS" BASIS,
              .record(retriesPerCall, baseAttributes, otelContext);
  private final Supplier<Stopwatch> stopwatchSupplier;
      }
    @Nullable private static final AtomicLongFieldUpdater<ClientTracer> inboundWireSizeUpdater;
      // Skip recording for the first time, since it is already recorded in

      }
        }
      if (module.resource.clientAttemptCountCounter() != null) {
    }

        logger.log(Level.SEVERE, "Creating atomic field updaters failed", t);
    final String fullMethodName;
      // attempt, as first attempt cannot be a transparent retry.
 * You may obtain a copy of the License at
          delegate().start(
      final List<OpenTelemetryPlugin.ServerStreamPlugin> streamPlugins;
  private final boolean localityEnabled;
        // When the server's deadline expires, it can only reset the stream with CANCEL and no

                             OpenTelemetryMetricsResource resource,
          "grpc.client.attempt.rcvd_total_compressed_message_size",
     * (potentially racy) direct updates of the volatile variables.
  private static final class ClientTracer extends ClientStreamTracer {
        plugin.addLabels(builder);
      if (module.resource.clientCallRetriesCounter() != null) {
        inboundWireSize += bytes;
    public void outboundWireSize(long bytes) {
    @Nullable private static final AtomicLongFieldUpdater<ServerTracer> outboundWireSizeUpdater;
        }
      }
      boolean shouldRecordFinishedCall = false;
    }

      if (plugin.enablePluginForChannel(target)) {
        streamPlugins = Collections.unmodifiableList(streamPluginsMutable);
import io.opentelemetry.api.common.AttributesBuilder;
    }
        locality = value;
    public void streamClosed(Status status) {
      outboundWireSizeUpdater = tmpOutboundWireSizeUpdater;
      long elapsedTimeNanos = stopwatch.elapsed(TimeUnit.NANOSECONDS);
      }
 * starts earlier than the ServerCall. Therefore, only one tracer is created per stream/call, and
    @GuardedBy("lock")
 * <p>On the client-side, a factory is created for each call, and the factory creates a stream
        // description. Since our timer may be delayed in firing, we double-check the deadline and
  /**

    Code statusCode;
import java.util.logging.Logger;
          finishedCallToBeRecorded = true;
        }
          next.newCall(method, callOptions.withStreamTracerFactory(tracerFactory));
      Context otelContext = otelContextWithBaggage();
      if (attemptsPerCall.get() == 0) {
          "grpc.server.call.rcvd_total_compressed_message_size");
    }
      }
import java.util.concurrent.TimeUnit;
import static io.grpc.opentelemetry.internal.OpenTelemetryConstants.STATUS_KEY;
 * limitations under the License.
      }
        tmpInboundWireSizeUpdater = null;

        for (OpenTelemetryPlugin plugin : plugins) {
        streamPlugins = Collections.emptyList();
              METHOD_KEY, fullMethodName,
import com.google.common.annotations.VisibleForTesting;
        }
        tmpOutboundWireSizeUpdater =
      }
        module.resource.serverCallCountCounter().add(1, attribute);
      }
        inboundWireSizeUpdater.getAndAdd(this, bytes);
        streamClosed = 1;
      this.streamPlugins = checkNotNull(streamPlugins, "streamPlugins");
      io.opentelemetry.api.common.Attributes baseAttributes =
        module.resource.serverCallDurationCounter()
      return new ServerTracer(OpenTelemetryMetricsModule.this, fullMethodName, streamPlugins);
import io.grpc.ClientInterceptor;
          OpenTelemetryMetricsModule.this, target,
 * it's the tracer that reports the summary to OpenTelemetry.
    }

      this.info = info;
   * Returns the server tracer factory.
    private final String fullMethodName;
    }
      } else {
    this.targetAttributeFilter = targetAttributeFilter;
          module.resource.clientAttemptCountCounter().add(1, attribute);
  private final boolean backendServiceEnabled;
            .record(inboundWireSize, attributes, otelContext);
    private final Stopwatch callStopWatch;


import io.grpc.ClientStreamTracer.StreamInfo;
      }
      }
        if (activeStreams == 0 && !finishedCallToBeRecorded) {
    void callEnded(Status status) {
        inboundWireSize += bytes;
      return newClientTracer(info);
          module.resource.clientCallTransparentRetriesCounter()
    public void inboundWireSize(long bytes) {
        String fullMethodName,
      // Duration
      }
          statusCode = Code.DEADLINE_EXCEEDED;
import io.grpc.ClientStreamTracer;
      }
      }
import com.google.common.collect.ImmutableList;
        }
    return new ServerTracerFactory();
          "grpc.client.call.duration",
        // turn the failure into the likely more helpful DEADLINE_EXCEEDED status.
            baseAttributes,

          "grpc.server.call.duration",
      attemptNanos = stopwatch.elapsed(TimeUnit.NANOSECONDS);
        }
      }

        tmpOutboundWireSizeUpdater = null;
    void recordFinishedCall() {
      if (attemptsPerCall.get() > 0) {
      this.attemptsState = attemptsState;
      if (module.resource.clientCallHedgesCounter() != null) {
            AtomicLongFieldUpdater.newUpdater(ServerTracer.class, "outboundWireSize");

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * to a stable placeholder value.
      for (OpenTelemetryPlugin.ServerStreamPlugin plugin : streamPlugins) {
import static io.grpc.opentelemetry.internal.OpenTelemetryConstants.METHOD_KEY;
    @Override
          .put(STATUS_KEY, status.getCode().toString());
        hedgedAttemptsPerCall.incrementAndGet();
import static io.grpc.opentelemetry.internal.OpenTelemetryConstants.BACKEND_SERVICE_KEY;
        for (OpenTelemetryPlugin plugin : plugins) {
          retryDelayNanos = attemptDelayStopwatch.elapsed(TimeUnit.NANOSECONDS);
    public void streamClosed(Status status) {
        ImmutableList.builderWithExpectedSize(plugins.size());

  }
    /**
          // TODO(https://github.com/grpc/grpc-java/issues/7921): this shouldn't happen
      }
    @Nullable private static final AtomicIntegerFieldUpdater<ServerTracer> streamClosedUpdater;
      // Transparent Retry counts
        tracer.recordFinishedAttempt();
      this.status = status;
import io.grpc.opentelemetry.GrpcOpenTelemetry.TargetFilter;
    volatile long inboundWireSize;
        module.resource.clientCallRetryDelayCounter().record(
      }
    // Called whenever each attempt is ended.
        streamPlugins = Collections.unmodifiableList(streamPlugins);
    }
            baseAttributes.toBuilder()
              headers);


  }
      }
    }
      }
          return new ClientStreamTracer() {};

      Deadline deadline = info.getCallOptions().getDeadline();

        tmpInboundWireSizeUpdater =
 */
 * the {@code grpc.target} attribute in client-side metrics by mapping disallowed targets
        tmpOutboundWireSizeUpdater =
        io.opentelemetry.api.common.Attributes attribute =
  OpenTelemetryMetricsModule(Supplier<Stopwatch> stopwatchSupplier,
          "grpc.server.call.sent_total_compressed_message_size",
  @VisibleForTesting
      } else if (info.isHedging()) {
      }
    final Stopwatch stopwatch;
      statusCode = status.getCode();

        }
      }
          return;
      }
      } else {
        StreamInfo info, String target, String fullMethodName,
    final OpenTelemetryMetricsModule module;
  }
    public void inboundWireSize(long bytes) {
  }
          "grpc.client.attempt.sent_total_compressed_message_size",
              .record(transparentRetries, baseAttributes, otelContext);
    void attemptEnded() {
        outboundWireSize += bytes;
import io.grpc.ClientCall;
 *     http://www.apache.org/licenses/LICENSE-2.0
    this.stopwatchSupplier = checkNotNull(stopwatchSupplier, "stopwatchSupplier");
            plugin.addMetadata(headers);
            new ArrayList<>(plugins.size());
      callLatencyNanos = callStopWatch.elapsed(TimeUnit.NANOSECONDS);
            finishedCallToBeRecorded = true;
 * See the License for the specific language governing permissions and
      this.callPlugins = checkNotNull(callPlugins, "callPlugins");
      }
                  tracerFactory.callEnded(status);
  private static final Logger logger = Logger.getLogger(OpenTelemetryMetricsModule.class.getName());

    long attemptNanos;
          streamPlugins.add(plugin.newClientStreamPlugin());
                .put(STATUS_KEY, status.getCode().toString())
    private final AtomicLong transparentRetriesPerCall = new AtomicLong();
        if (finishedCallToBeRecorded) {
  }
        }
    Baggage baggage = BAGGAGE_KEY.get();
  private final OpenTelemetryMetricsResource resource;
          attemptDelayStopwatch.stop();
        logger.log(Level.SEVERE, "Creating atomic field updaters failed", t);
      this.module = module;
      if (module.resource.clientCallDurationCounter() != null) {
     * JDK reflection API that triggers a NoSuchFieldException. When this occurs, we fall back to
    @SuppressWarnings("NonAtomicVolatileUpdate")
      isGeneratedMethod = isSampledToLocalTracing;
        recordFinishedCall();
      AtomicLongFieldUpdater<ServerTracer> tmpInboundWireSizeUpdater;
 * you may not use this file except in compliance with the License.
        MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {
        if (module.resource.clientAttemptCountCounter() != null) {
import static io.grpc.opentelemetry.internal.OpenTelemetryConstants.LOCALITY_KEY;
        if (savedLocality == null) {
      if (!callPlugins.isEmpty()) {
      streamClosedUpdater = tmpStreamClosedUpdater;
      io.opentelemetry.api.common.Attributes attributes = builder.build();
  private static final class ServerTracer extends ServerStreamTracer {

                  super.onClose(status, trailers);
  private static final double SECONDS_PER_NANO = 1e-9;
     * is a no-op.
      if (inboundWireSizeUpdater != null) {

    private boolean finishedCallToBeRecorded;
      this.plugins = checkNotNull(plugins, "plugins");
     * Record a finished stream and mark the current time as the end time.

    void recordFinishedAttempt() {
          callPlugins);
              .record(hedges, baseAttributes, otelContext);
      callStopWatch.stop();
    this(stopwatchSupplier, resource, optionalLabels, plugins, null);
      try {
      if (module.resource.serverTotalSentCompressedMessageSizeCounter() != null) {
            .record(inboundWireSize, attribute, otelContext);
     * (potentially racy) direct updates of the volatile variables.
      // CallAttemptsTracerFactory constructor. attemptsPerCall will be non-zero after the first
  String recordTarget(String target) {
        String target,

     */
      AtomicLongFieldUpdater<ClientTracer> tmpOutboundWireSizeUpdater;
 * Copyright 2023 The gRPC Authors
      boolean shouldRecordFinishedCall = false;
          return;
    @Override
      }

      for (OpenTelemetryPlugin.ClientStreamPlugin plugin : streamPlugins) {
      this.stopwatch = module.stopwatchSupplier.get().start();
    private final String target;

      this.callStopWatch = module.stopwatchSupplier.get().start();

    }
      OpenTelemetryMetricsResource resource,
        plugin.inboundHeaders(headers);
        tmpStreamClosedUpdater =
      }

    }

            .record(attemptNanos * SECONDS_PER_NANO, attribute, otelContext);
          if (callEnded && !finishedCallToBeRecorded) {
    }
      }
            AtomicLongFieldUpdater.newUpdater(ServerTracer.class, "inboundWireSize");
        pluginBuilder.add(plugin);
        long hedges = hedgedAttemptsPerCall.get();
        List<OpenTelemetryPlugin.ServerStreamPlugin> streamPlugins) {
      } else {
      if (module.localityEnabled) {
    @SuppressWarnings("NonAtomicVolatileUpdate")
    @Override
      if (module.resource.clientAttemptDurationCounter() != null ) {
        if (streamClosed != 0) {
    private int activeStreams;
/**
    }
        List<OpenTelemetryPlugin.ServerStreamPlugin> streamPluginsMutable =
      } else {
    CallAttemptsTracerFactory(
        outboundWireSizeUpdater.getAndAdd(this, bytes);
            AtomicLongFieldUpdater.newUpdater(ClientTracer.class, "inboundWireSize");
      if (inboundWireSizeUpdater != null) {
    return targetAttributeFilter;
        inboundWireSizeUpdater.getAndAdd(this, bytes);
        if (++activeStreams == 1 && attemptDelayStopwatch.isRunning()) {
      AtomicLongFieldUpdater<ClientTracer> tmpInboundWireSizeUpdater;
  }
 *
  TargetFilter getTargetAttributeFilter() {
        @Override
        callPlugins = Collections.unmodifiableList(callPluginsMutable);
    this.resource = checkNotNull(resource, "resource");
      try {

          TARGET_KEY, target);
      } else {
    for (OpenTelemetryPlugin plugin : plugins) {
        }
      if (module.resource.serverCallDurationCounter() != null) {
          shouldRecordFinishedCall = true;
    @Override
import io.grpc.Status;
    private volatile int streamClosed;
      if (outboundWireSizeUpdater != null) {
      // Only record method name as an attribute if isSampledToLocalTracing is set to true,
    private final AtomicLong hedgedAttemptsPerCall = new AtomicLong();
        attemptsPerCall.incrementAndGet();
    public void inboundTrailers(Metadata trailers) {
      }
      } else {
      ClientCall<ReqT, RespT> call =
import io.opentelemetry.api.baggage.Baggage;
      return new ClientTracer(this, module, info, target, fullMethodName, streamPlugins);
    ImmutableList.Builder<OpenTelemetryPlugin> pluginBuilder =
      }
     * When using Atomic*FieldUpdater, some Samsung Android 5.0.x devices encounter a bug in their
 * tracer for each attempt. If there is no stream created when the call is ended, we still create a
import io.grpc.Channel;
      this.fullMethodName = fullMethodName;
        recordFinishedCall();
 * tracer. It's the tracer that reports per-attempt stats, and the factory that reports the stats
      Context otelContext = otelContextWithBaggage();
        }
      if ("grpc.lb.locality".equals(key)) {

      }
          savedBackendService = "";
      }
          }
    ClientTracer(CallAttemptsTracerFactory attemptsState, OpenTelemetryMetricsModule module,
import java.util.List;
        OpenTelemetryMetricsModule module,
      // created methods result in high cardinality metrics.
 */

    private volatile boolean isGeneratedMethod;
      }
      stopwatch.stop();
  }
      if (info.isTransparentRetry()) {
     */

    @Override
    }
    }
  // fractional seconds.
    }
import com.google.common.base.Supplier;
    this.backendServiceEnabled = optionalLabels.contains(BACKEND_SERVICE_KEY.getKey());
 *
        module.resource.clientCallDurationCounter().record(
  private final TargetFilter targetAttributeFilter;
        List<OpenTelemetryPlugin.ClientStreamPlugin> streamPlugins) {
      this.streamPlugins = streamPlugins;

      ImmutableSet.of(
        callPlugins = Collections.emptyList();
      synchronized (lock) {
 *
    volatile String locality;
  }

    @Override
 * <p>On the server-side, there is only one ServerStream per each ServerCall, and ServerStream
package io.grpc.opentelemetry;
    private final OpenTelemetryMetricsModule module;
import static io.grpc.opentelemetry.internal.OpenTelemetryConstants.TARGET_KEY;
        if (streamClosedUpdater.getAndSet(this, 1) != 0) {
      for (OpenTelemetryPlugin.ClientStreamPlugin plugin : streamPlugins) {
        }


        List<OpenTelemetryPlugin.ClientCallPlugin> callPlugins) {
  }
import io.grpc.CallOptions;
      if (module.resource.clientTotalReceivedCompressedMessageSizeCounter() != null) {
    @GuardedBy("lock")
import io.grpc.MethodDescriptor;
 * Provides factories for {@link StreamTracer} that records metrics to OpenTelemetry.

      final List<OpenTelemetryPlugin.ClientCallPlugin> callPlugins;
        String savedLocality = locality;
        plugin.addLabels(builder);
        }
      this.target = checkNotNull(target, "target");
        outboundWireSize += bytes;
        }
    ServerTracer(OpenTelemetryMetricsModule module, String fullMethodName,
      if (module.backendServiceEnabled) {
        );
      }
            .record(outboundWireSize, attribute, otelContext);
    final String target;
      };
        if (deadline.isExpired()) {
      outboundWireSizeUpdater = tmpOutboundWireSizeUpdater;
            io.opentelemetry.api.common.Attributes.of(METHOD_KEY, fullMethodName,
  }
   */
                TARGET_KEY, target);
      List<OpenTelemetryPlugin.ClientStreamPlugin> streamPlugins = Collections.emptyList();
import java.util.concurrent.atomic.AtomicLong;

    @Nullable private static final AtomicLongFieldUpdater<ServerTracer> inboundWireSizeUpdater;
      Context otelContext = otelContextWithBaggage();
    private final Stopwatch attemptDelayStopwatch;
    @Override
    private final Stopwatch stopwatch;
     * <p>Can be called from any thread without synchronization.  Calling it the second time or more
    final CallAttemptsTracerFactory attemptsState;
          return;
    private final Object lock = new Object();
      } catch (Throwable t) {
    /*
        outboundWireSizeUpdater.getAndAdd(this, bytes);
    volatile long outboundWireSize;
      return target;
    @Nullable private static final AtomicLongFieldUpdater<ClientTracer> outboundWireSizeUpdater;
import io.grpc.Status.Code;
    }
            .record(outboundWireSize, attributes, otelContext);
      }

      stopwatch.stop();
import javax.annotation.Nullable;
 *
            new ArrayList<>(plugins.size());
    private volatile long outboundWireSize;
    }
import io.grpc.ForwardingClientCallListener.SimpleForwardingClientCallListener;
     * JDK reflection API that triggers a NoSuchFieldException. When this occurs, we fall back to
  private static Context otelContextWithBaggage() {
    private final AtomicLong attemptsPerCall = new AtomicLong();
        module.resource.clientTotalReceivedCompressedMessageSizeCounter()
        tmpOutboundWireSizeUpdater = null;
   */
        streamPlugins = new ArrayList<>(callPlugins.size());
      }
  // Using floating point because TimeUnit.NANOSECONDS.toSeconds would discard
      this.stopwatch = module.stopwatchSupplier.get().start();
      // created methods result in high cardinality metrics.
        for (OpenTelemetryPlugin.ClientCallPlugin plugin : callPlugins) {

import java.util.Collections;
      } catch (Throwable t) {
/*
        tmpInboundWireSizeUpdater = null;
import io.opentelemetry.context.Context;
        for (OpenTelemetryPlugin.ClientCallPlugin plugin : callPlugins) {
    @GuardedBy("lock")
          for (OpenTelemetryPlugin.ClientCallPlugin plugin : callPlugins) {
      AtomicIntegerFieldUpdater<ServerTracer> tmpStreamClosedUpdater;
    @SuppressWarnings("NonAtomicVolatileUpdate")
          );
      final CallAttemptsTracerFactory tracerFactory = new CallAttemptsTracerFactory(
              },
          attemptDelayStopwatch.start();
        }
      for (OpenTelemetryPlugin.ClientStreamPlugin plugin : streamPlugins) {
import io.grpc.Deadline;
        if (hedges > 0) {
          streamPluginsMutable.add(plugin.newServerStreamPlugin(headers));
 * <p>This module optionally applies a target attribute filter to limit the cardinality of
          io.opentelemetry.api.common.Attributes.of(
    /*
    return isGeneratedMethod ? fullMethodName : "other";
      inboundWireSizeUpdater = tmpInboundWireSizeUpdater;
    @Override
        List<OpenTelemetryPlugin.ClientCallPlugin> callPluginsMutable =
  @Nullable
    }
    public void serverCallStarted(ServerCallInfo<?, ?> callInfo) {
      if (module.resource.serverTotalReceivedCompressedMessageSizeCounter() != null) {
          METHOD_KEY, fullMethodName,
      if (module.resource.clientCallTransparentRetriesCounter() != null) {
import io.grpc.ServerStreamTracer;
          module.resource.clientCallHedgesCounter()
 *
                public void onClose(Status status, Metadata trailers) {
    }
          .put(TARGET_KEY, target)
      io.opentelemetry.api.common.Attributes attribute = builder.build();
              new SimpleForwardingClientCallListener<RespT>(responseListener) {
        module.resource.serverTotalSentCompressedMessageSizeCounter()

      @Nullable TargetFilter targetAttributeFilter) {
      if ("grpc.lb.backend_service".equals(key)) {

          }
import java.util.ArrayList;

    static {
        module.resource.clientAttemptDurationCounter()
          "grpc.client.attempt.duration",
    volatile String backendService;
    }
          io.opentelemetry.api.common.Attributes.of(
      }
import static com.google.common.base.Preconditions.checkNotNull;
    private final ImmutableList<OpenTelemetryPlugin> plugins;
                }
      if (outboundWireSizeUpdater != null) {
    }
import static io.grpc.opentelemetry.internal.OpenTelemetryConstants.BAGGAGE_KEY;
          module.resource.clientCallRetriesCounter()
    if (baggage == null) {
    }
    private final String target;
            AtomicLongFieldUpdater.newUpdater(ClientTracer.class, "outboundWireSize");
import java.util.concurrent.atomic.AtomicLongFieldUpdater;

    private final List<OpenTelemetryPlugin.ClientCallPlugin> callPlugins;
 *
      AttributesBuilder builder = io.opentelemetry.api.common.Attributes.builder()
        String savedBackendService = backendService;
          // This can be the case when the call is cancelled but a retry attempt is created.
            callLatencyNanos * SECONDS_PER_NANO,
    private long callLatencyNanos;
      // which is true for all generated methods. Otherwise, programmatically
        long transparentRetries = transparentRetriesPerCall.get();
        tmpStreamClosedUpdater = null;
    }
            AtomicIntegerFieldUpdater.newUpdater(ServerTracer.class, "streamClosed");
        callEnded = true;
            retryDelayNanos * SECONDS_PER_NANO,

    private volatile long inboundWireSize;
        module.resource.serverTotalReceivedCompressedMessageSizeCounter()
      if (plugins.isEmpty()) {
        builder.put(LOCALITY_KEY, savedLocality);
          .put(STATUS_KEY, statusCode.toString());
        tracer.statusCode = status.getCode();
                .build(),

    return targetAttributeFilter.test(target) ? target : "other";
                             Collection<String> optionalLabels, List<OpenTelemetryPlugin> plugins) {
  }

      }
import io.grpc.StreamTracer;
    public void outboundWireSize(long bytes) {
  @VisibleForTesting
import io.grpc.ForwardingClientCall.SimpleForwardingClientCall;
      this.target = checkNotNull(target, "target");
  /**
  @VisibleForTesting

      recordFinishedAttempt();
        builder.put(BACKEND_SERVICE_KEY, savedBackendService);
        plugin.inboundTrailers(trailers);
    private Status status;
    return Context.current().with(baggage);
      // Retry counts
    }
      synchronized (lock) {
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
      return new SimpleForwardingClientCall<ReqT, RespT>(call) {
        if (retriesPerCall > 0) {
        public void start(Listener<RespT> responseListener, Metadata headers) {
        }
        tracer.attemptNanos = attemptDelayStopwatch.elapsed(TimeUnit.NANOSECONDS);

    public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
          .put(METHOD_KEY, recordMethodName(fullMethodName, isGeneratedMethod))

      if (statusCode == Code.CANCELLED && deadline != null) {
        long retriesPerCall = Math.max(attemptsPerCall.get() - 1, 0);
      this.fullMethodName = checkNotNull(fullMethodName, "fullMethodName");
import com.google.errorprone.annotations.concurrent.GuardedBy;
      return Context.current();
      if (shouldRecordFinishedCall) {
        if (callEnded) {
        module.resource.clientAttemptCountCounter().add(1, attribute);
    this.plugins = ImmutableList.copyOf(plugins);
          callPluginsMutable.add(plugin.newClientCallPlugin());
      attemptsState.attemptEnded();
    private long retryDelayNanos;
import com.google.common.base.Stopwatch;
        if (savedBackendService == null) {
          .put(METHOD_KEY, fullMethodName)
  final class ServerTracerFactory extends ServerStreamTracer.Factory {
      if (module.resource.clientCallRetryDelayCounter() != null) {
    static {
  private final ImmutableList<OpenTelemetryPlugin> plugins;

        }
    @Override
        if (transparentRetries > 0) {
    final StreamInfo info;
final class OpenTelemetryMetricsModule {
    private boolean callEnded;
      } else {
  ServerStreamTracer.Factory getServerTracerFactory() {
    String filteredTarget = recordTarget(target);
import com.google.common.collect.ImmutableSet;
      io.opentelemetry.api.common.Attributes attribute =
        }
          "grpc.server.call.started",

      AttributesBuilder builder = io.opentelemetry.api.common.Attributes.builder()
 * Licensed under the Apache License, Version 2.0 (the "License");
      // Base attributes
   * Returns the client interceptor that facilitates OpenTelemetry metrics reporting.
      }
      }
      // Only record method name as an attribute if isSampledToLocalTracing is set to true,
            otelContext
      AtomicLongFieldUpdater<ServerTracer> tmpOutboundWireSizeUpdater;
    this.localityEnabled = optionalLabels.contains(LOCALITY_KEY.getKey());
      this.target = target;
    public void addOptionalLabel(String key, String value) {
      boolean isSampledToLocalTracing = callInfo.getMethodDescriptor().isSampledToLocalTracing();
      this.module = checkNotNull(module, "module");
        }

      if (module.resource.clientTotalSentCompressedMessageSizeCounter() != null) {
import java.util.Collection;
     *
      this.fullMethodName = fullMethodName;
    }
  ClientInterceptor getClientInterceptor(String target) {
      if (shouldRecordFinishedCall) {
      if (plugins.isEmpty()) {
      this.attemptDelayStopwatch = module.stopwatchSupplier.get();
        if (--activeStreams == 0) {
    public ServerStreamTracer newServerStreamTracer(String fullMethodName, Metadata headers) {
      // Retry delay
  static String recordMethodName(String fullMethodName, boolean isGeneratedMethod) {
      synchronized (lock) {

      }
    private ClientTracer newClientTracer(StreamInfo info) {
      if (module.resource.serverCallCountCounter() != null) {
            otelContext
      Collection<String> optionalLabels, List<OpenTelemetryPlugin> plugins,
    final List<OpenTelemetryPlugin.ClientStreamPlugin> streamPlugins;
  }
    private final List<OpenTelemetryPlugin.ServerStreamPlugin> streamPlugins;
     * When using Atomic*FieldUpdater, some Samsung Android 5.0.x devices encounter a bug in their
        }
      io.opentelemetry.api.common.Attributes attribute = io.opentelemetry.api.common.Attributes.of(
    @Override
          savedLocality = "";
    private final OpenTelemetryMetricsModule module;
    return new MetricsClientInterceptor(filteredTarget, pluginBuilder.build());
                @Override
            shouldRecordFinishedCall = true;
      // Record here in case mewClientStreamTracer() would never be called.
      if (streamClosedUpdater != null) {
  static final class CallAttemptsTracerFactory extends ClientStreamTracer.Factory {
 * Unless required by applicable law or agreed to in writing, software
    }
    public void inboundHeaders(Metadata headers) {
        backendService = value;
      inboundWireSizeUpdater = tmpInboundWireSizeUpdater;
      this.module = checkNotNull(module, "module");
    MetricsClientInterceptor(String target, ImmutableList<OpenTelemetryPlugin> plugins) {
  @VisibleForTesting
              TARGET_KEY, target
    @Override
  public static final ImmutableSet<String> DEFAULT_PER_CALL_METRICS_SET =
        tmpInboundWireSizeUpdater =
  }
      }
 * of the overall RPC, such as RETRIES_PER_CALL, to OpenTelemetry.
    private final String fullMethodName;
        );
              METHOD_KEY, recordMethodName(fullMethodName, isSampledToLocalTracing));
            .record(elapsedTimeNanos * SECONDS_PER_NANO, attributes, otelContext);
        transparentRetriesPerCall.incrementAndGet();
    @Override
        module.resource.clientTotalSentCompressedMessageSizeCounter()
    if (targetAttributeFilter == null || target == null) {
      }
    @SuppressWarnings("NonAtomicVolatileUpdate")
          recordMethodName(method.getFullMethodName(), method.isSampledToLocalTracing()),
    public ClientStreamTracer newClientStreamTracer(StreamInfo info, Metadata metadata) {
}

  OpenTelemetryMetricsModule(Supplier<Stopwatch> stopwatchSupplier,
        ClientTracer tracer = newClientTracer(null);
      }
import io.grpc.Metadata;
      } else {
     */
      // which is true for all generated methods. Otherwise, programatically
    }
          "grpc.client.attempt.started",
      // Hedge counts
    @Override
  final class MetricsClientInterceptor implements ClientInterceptor {
          callOptions = plugin.filterCallOptions(callOptions);
import java.util.logging.Level;
