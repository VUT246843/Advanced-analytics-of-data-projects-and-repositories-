    @IgnoreJRERequirement
    if (ENABLE_OTEL_TRACING) {
    private final Map<String, Boolean> enableMetrics = new HashMap<>();
          meter.counterBuilder("grpc.client.attempt.started")
  OpenTelemetry getOpenTelemetryInstance() {


    InternalManagedChannelBuilder.interceptWithTarget(
                  "Time taken to complete a call from server transport's perspective")
     */
     */
          meter.histogramBuilder("grpc.client.call.duration")
                  "grpc.client.attempt.duration")
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
              .setUnit("{retry}")
  }
import static com.google.common.base.Preconditions.checkNotNull;
    return builder.build();
          meter.histogramBuilder(
    this.disableDefault = builder.disableAll;
        }));
import static io.grpc.internal.GrpcUtil.IMPLEMENTATION_VERSION;
import com.google.common.base.Stopwatch;
    if (isMetricEnabled("grpc.client.call.hedges", enableMetrics, disableDefault)) {
      return this;
          meter.histogramBuilder(
              .setUnit("s")
              .setDescription("Compressed message bytes sent per client call attempt")
              .setDescription("Number of retries during the client call. "
  /**
    }
  @VisibleForTesting
              .setExplicitBucketBoundariesAdvice(LATENCY_BUCKETS)
     * <p>If unset, all targets are recorded as-is.
    /**
    }
  private final Map<String, Boolean> enableMetrics;
  private final OpenTelemetryTracingModule openTelemetryTracingModule;

package io.grpc.opentelemetry;
      return this;
              .ofLongs()
        .setInstrumentationVersion(IMPLEMENTATION_VERSION)
     */
    public Builder addOptionalLabel(String optionalLabelKey) {
      if (filter == null) {
    }
      } else {
    boolean test(String target);
import java.util.Map;
import io.grpc.internal.GrpcUtil;
  @VisibleForTesting


    if (isMetricEnabled("grpc.client.attempt.started", enableMetrics, disableDefault)) {
     *
 *
              .setUnit("By")
   * Registers GrpcOpenTelemetry globally, applying its configuration to all subsequently created
  static boolean ENABLE_OTEL_TRACING =
              .ofLongs()
  private final MeterProvider meterProvider;
                  "grpc.client.call.retry_delay")

  Tracer getTracer() {

import com.google.common.collect.ImmutableMap;
              .build());
    if (isMetricEnabled("grpc.client.call.duration", enableMetrics, disableDefault)) {

    Builder plugin(OpenTelemetryPlugin plugin) {
    }
        this.enableMetrics.put(metric, false);
import io.opentelemetry.api.metrics.MeterProvider;
  }
 *  <p>GrpcOpenTelemetry uses {@link io.opentelemetry.api.OpenTelemetry} APIs for instrumentation.
/*

              .ofLongs()
    return this.openTelemetryTracingModule.getTracer();
import io.opentelemetry.api.OpenTelemetry;

   */
  @VisibleForTesting
    return this.openTelemetrySdk;
  Meter getMeter() {
    this.enableMetrics = ImmutableMap.copyOf(builder.enableMetrics);

    if (isMetricEnabled("grpc.client.call.transparent_retries", enableMetrics,

    }
    this.meterProvider = checkNotNull(openTelemetrySdk.getMeterProvider(), "meterProvider");
      ENABLE_OTEL_TRACING = enable;
              .setExplicitBucketBoundariesAdvice(LATENCY_BUCKETS)
    if (isMetricEnabled("grpc.server.call.sent_total_compressed_message_size",
 * Unless required by applicable law or agreed to in writing, software
      return this;
        disableDefault)) {
      serverBuilder.intercept(openTelemetryTracingModule.getServerSpanPropagationInterceptor());
      builder.clientTotalReceivedCompressedMessageSizeCounter(
          public void configureServerBuilder(ServerBuilder<?> serverBuilder) {
      for (String metric : disableMetrics) {
      builder.clientTotalSentCompressedMessageSizeCounter(
    }
  }
      return this;
      plugins.add(checkNotNull(plugin, "plugin"));
  private final OpenTelemetryMetricsResource resource;
    /**
  }
import com.google.common.collect.ImmutableList;
      builder.intercept(openTelemetryTracingModule.getClientInterceptor());
import static io.grpc.opentelemetry.internal.OpenTelemetryConstants.LATENCY_BUCKETS;
    public Builder sdk(OpenTelemetry sdk) {
   *
              .build());
      return this;
    this.openTelemetryMetricsModule = new OpenTelemetryMetricsModule(
    }

                  "grpc.server.call.rcvd_total_compressed_message_size")
              .setDescription("Compressed message bytes received per call attempt")
/**
    }
    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/12595")
  public static class Builder {
    /**
              .setDescription("Number of server calls started")
     */
    this.openTelemetryTracingModule = new OpenTelemetryTracingModule(openTelemetrySdk);
          @Override
  private final boolean disableDefault;
    this.resource = createMetricInstruments(meter, enableMetrics, disableDefault);
              .setExplicitBucketBoundariesAdvice(LATENCY_BUCKETS)

      this.disableAll = true;
    return this.enableMetrics;
import java.util.Collections;
              .setUnit("By")
      builder.serverTotalSentCompressedMessageSizeCounter(
    }
import io.grpc.InternalManagedChannelBuilder;
              .setDescription("Number of transparent retries during the client call. "
    public GrpcOpenTelemetry build() {
import com.google.common.annotations.VisibleForTesting;
    private final List<OpenTelemetryPlugin> plugins = new ArrayList<>();
    /**
            GrpcOpenTelemetry.this.configureServerBuilder(serverBuilder);
  }
     * attribute.
              .build());
     *
   * @param serverBuilder the server builder to configure
    public Builder enableMetrics(Collection<String> enableMetrics) {
import java.util.HashMap;
    private boolean disableAll;
  public static Builder newBuilder() {
      this.openTelemetrySdk = sdk;
  interface TargetFilter {
    }
     * Sets the {@link io.opentelemetry.api.OpenTelemetry} entrypoint to use. This can be used to
  }
              .build());
    private TargetFilter targetFilter;

              .setUnit("{transparent_retry}")
              .setDescription("Time taken to complete a client call attempt")

     * configure OpenTelemetry by returning the instance created by a

      }
    return optionalLabels;
  /**
              .setDescription(
  private final Meter meter;

                  "grpc.server.call.sent_total_compressed_message_size")
              .build());
      return this;
              .setExplicitBucketBoundariesAdvice(SIZE_BUCKETS)
      for (String metric : enableMetrics) {
        disableDefault)) {
   * Builder for configuring {@link GrpcOpenTelemetry}.
import io.grpc.opentelemetry.internal.OpenTelemetryConstants;
              .setExplicitBucketBoundariesAdvice(SIZE_BUCKETS)
import java.util.ArrayList;
    if (isMetricEnabled("grpc.server.call.started", enableMetrics, disableDefault)) {
              .setUnit("By")

    }
    if (ENABLE_OTEL_TRACING) {
          }
    public Builder disableAllMetrics() {
        .meterBuilder(OpenTelemetryConstants.INSTRUMENTATION_SCOPE)

 */
    return this.openTelemetryMetricsModule.getTargetAttributeFilter();
          meter.histogramBuilder(
              .setUnit("{attempt}")
import io.grpc.ExperimentalApi;
     * <p>If the predicate returns {@code true}, the original target is recorded. Otherwise,
    }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.


 */
        STOPWATCH_SUPPLIER, resource, optionalLabels, builder.plugins,
  }
  @VisibleForTesting
      builder.clientAttemptDurationCounter(
  @VisibleForTesting
    @Nullable
   */
              .build());
              .build());
  }
  public void configureChannelBuilder(ManagedChannelBuilder<?> builder) {
 *  When no SDK is explicitly added no telemetry data will be collected. See
                  "grpc.client.call.transparent_retries")
 *     http://www.apache.org/licenses/LICENSE-2.0
                  "Time taken by gRPC to complete an RPC from application's perspective")
import static io.grpc.opentelemetry.internal.OpenTelemetryConstants.HEDGE_BUCKETS;

    private final Collection<String> optionalLabels = new ArrayList<>();
    /* To ensure baggage propagation to metrics, we need the tracing
    private Builder() {}
   * Configures the given {@link ManagedChannelBuilder} with OpenTelemetry metrics instrumentation.
      return explicitlyEnabled;
    tracers to be initialised before metrics */

          meter.counterBuilder("grpc.server.call.started")
  }
import io.grpc.MetricSink;

    }
              .setUnit("By")
      builder.clientCallTransparentRetriesCounter(
import static io.grpc.opentelemetry.internal.OpenTelemetryConstants.RETRY_BUCKETS;
    }
  }

 *
     * Disables the specified metrics from being collected and exported.
import java.util.function.Predicate;
  };
      }
  }

  Map<String, Boolean> getEnableMetrics() {
import io.grpc.ManagedChannelBuilder;
                  + "client call")
              .setUnit("s")
    InternalManagedChannelBuilder.addMetricSink(builder, sink);
  }
        this.targetFilter = filter::test;

   * Configures the given {@link ServerBuilder} with OpenTelemetry metrics instrumentation.
    Boolean explicitlyEnabled = enableMetrics.get(metricName);
    this.optionalLabels = ImmutableList.copyOf(builder.optionalLabels);
  /**
  static OpenTelemetryMetricsResource createMetricInstruments(Meter meter,
    serverBuilder.addStreamTracerFactory(openTelemetryMetricsModule.getServerTracerFactory());
}
          meter.histogramBuilder(
      this.enableMetrics.clear();
  List<String> getOptionalLabels() {
    /**
    public Builder targetAttributeFilter(@Nullable Predicate<String> filter) {
    }
              .ofLongs()
  MeterProvider getMeterProvider() {
      builder.serverCallDurationCounter(
  }
          meter.histogramBuilder(
      builder.serverTotalReceivedCompressedMessageSizeCounter(
      serverBuilder.addStreamTracerFactory(
    return this.resource;
    if (isMetricEnabled("grpc.client.call.retry_delay", enableMetrics, disableDefault)) {
    this.sink = new OpenTelemetryMetricSink(meter, enableMetrics, disableDefault, optionalLabels);
              .ofLongs()
      return new GrpcOpenTelemetry(this);
  /**
    }
import java.util.List;
  @VisibleForTesting
    }
              .build());
     * metrics are enabled.
 *
     */
      return Stopwatch.createUnstarted();
        disableDefault)) {
    return this.meterProvider;
    public Builder disableMetrics(Collection<String> disableMetrics) {
import io.opentelemetry.api.trace.Tracer;
   */
    if (isMetricEnabled("grpc.client.attempt.rcvd_total_compressed_message_size", enableMetrics,

  private final MetricSink sink;
    /**
      Map<String, Boolean> enableMetrics, boolean disableDefault) {
    if (isMetricEnabled("grpc.server.call.rcvd_total_compressed_message_size",
    }
     * optionalLabelKey.
  private GrpcOpenTelemetry(Builder builder) {
  MetricSink getSink() {
 *

              .setUnit("{hedge}")

 *  {@code io.opentelemetry.sdk.OpenTelemetrySdk} for information on how to construct the SDK.
      builder.clientCallHedgesCounter(

              .setDescription("Number of client call attempts started")
        new InternalConfigurator() {
     */

 * you may not use this file except in compliance with the License.
     * Returns a new {@link GrpcOpenTelemetry} built with the configuration of this {@link
import io.grpc.ServerBuilder;
     * Adds optionalLabelKey to all the metrics that can provide value for the
  private final OpenTelemetryMetricsModule openTelemetryMetricsModule;
              .setDescription(
        .build();
    this.openTelemetrySdk = checkNotNull(builder.openTelemetrySdk, "openTelemetrySdk");

 * You may obtain a copy of the License at
    InternalConfiguratorRegistry.setConfigurators(Collections.singletonList(
  private static final Supplier<Stopwatch> STOPWATCH_SUPPLIER = new Supplier<Stopwatch>() {
import static io.grpc.opentelemetry.internal.OpenTelemetryConstants.TRANSPARENT_RETRY_BUCKETS;

  public void registerGlobal() {
                  + "If there were no hedges, 0 is not reported.")
      boolean disableDefault) {
        enableMetrics, disableDefault)) {
          @Override
  @VisibleForTesting
    }
  }
    }
      this.optionalLabels.add(optionalLabelKey);
        this.targetFilter = null;
          public void configureChannelBuilder(ManagedChannelBuilder<?> channelBuilder) {
 * limitations under the License.
              .build());
          meter.histogramBuilder(


              .setDescription("Total time of delay while there is no active attempt during the "
     */
 * See the License for the specific language governing permissions and
      builder.clientCallRetriesCounter(
    /**
              .build());
            GrpcOpenTelemetry.this.configureChannelBuilder(channelBuilder);
      GrpcUtil.getFlag("GRPC_EXPERIMENTAL_ENABLE_OTEL_TRACING", false);
     * Enables the specified metrics for collection and export. By default, only a subset of

  }
                  + "If there were no transparent retries, 0 is not reported.")
  private final OpenTelemetry openTelemetrySdk;
    if (isMetricEnabled("grpc.client.call.retries", enableMetrics, disableDefault)) {
   * gRPC channels and servers.
              .build());
import com.google.common.base.Supplier;
public final class GrpcOpenTelemetry {
   */

import io.grpc.InternalConfigurator;

    if (isMetricEnabled("grpc.client.attempt.sent_total_compressed_message_size", enableMetrics,
     * Sets an optional filter to control recording of the {@code grpc.target} metric
      builder.serverCallCountCounter(
    return OpenTelemetryMetricsModule.DEFAULT_PER_CALL_METRICS_SET.contains(metricName)
              .setUnit("s")
  }
              .setExplicitBucketBoundariesAdvice(SIZE_BUCKETS)
   * Internal interface to avoid storing a {@link java.util.function.Predicate} directly, ensuring
              .setExplicitBucketBoundariesAdvice(HEDGE_BUCKETS)
              .setDescription("Compressed message bytes received per server call")
    this.meter = this.meterProvider
import javax.annotation.Nullable;
     * Disable all metrics. If set to true all metrics must be explicitly enabled.
              .setExplicitBucketBoundariesAdvice(TRANSPARENT_RETRY_BUCKETS)
  public void configureServerBuilder(ServerBuilder<?> serverBuilder) {
                  "grpc.client.attempt.sent_total_compressed_message_size")
        && !disableDefault;
              .setExplicitBucketBoundariesAdvice(LATENCY_BUCKETS)
  /**
                  "grpc.client.attempt.rcvd_total_compressed_message_size")
          meter.histogramBuilder(
import java.util.Collection;
      builder.clientAttemptCountCounter(
  static boolean isMetricEnabled(String metricName, Map<String, Boolean> enableMetrics,
import io.opentelemetry.api.metrics.Meter;
 *
      builder.clientCallDurationCounter(
  OpenTelemetryMetricsResource getResource() {
  @VisibleForTesting
    if (isMetricEnabled("grpc.server.call.duration", enableMetrics, disableDefault)) {
              .setDescription("Number of hedges during the client call. "
    private OpenTelemetry openTelemetrySdk = OpenTelemetry.noop();
        builder, openTelemetryMetricsModule::getClientInterceptor);
     * the target is recorded as {@code "other"} to limit metric cardinality.
      }
              .setUnit("s")
          openTelemetryTracingModule.getServerTracerFactory());
              .ofLongs()
 * Licensed under the Apache License, Version 2.0 (the "License");
                  "grpc.client.call.retries")
    public Stopwatch get() {
          meter.histogramBuilder("grpc.server.call.duration")
  @VisibleForTesting

    OpenTelemetryMetricsResource.Builder builder = OpenTelemetryMetricsResource.builder();


  private final List<String> optionalLabels;
              .setUnit("{call}")
   * compatibility with Android devices (API level < 24) that do not use library desugaring.
import io.grpc.InternalConfiguratorRegistry;
    }
    if (isMetricEnabled("grpc.client.attempt.duration", enableMetrics, disableDefault)) {
 *  The entrypoint for OpenTelemetry metrics functionality in gRPC.
     * Builder}.
              .build());
        enableMetrics, disableDefault)) {

  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/10591")
 * Copyright 2023 The gRPC Authors
          meter.histogramBuilder(
    }
                  + "If there were no retries, 0 is not reported.")
      builder.clientCallRetryDelayCounter(
          }
              .setDescription("Compressed message bytes sent per server call")
 * distributed under the License is distributed on an "AS IS" BASIS,
      return this;
    }
    }

    Builder enableTracing(boolean enable) {
              .ofLongs()
      return this;
    }

          meter.histogramBuilder(
    return sink;

                  "grpc.client.call.hedges")
              .build());
  }
import static io.grpc.opentelemetry.internal.OpenTelemetryConstants.SIZE_BUCKETS;
     * {@code io.opentelemetry.sdk.OpenTelemetrySdkBuilder}.
              .setExplicitBucketBoundariesAdvice(RETRY_BUCKETS)
    return this.meter;
  }

    }

    @Override
              .setExplicitBucketBoundariesAdvice(SIZE_BUCKETS)

  TargetFilter getTargetAttributeFilter() {
   */
  @VisibleForTesting
        builder.targetFilter);
    if (explicitlyEnabled != null) {
    return new Builder();
        this.enableMetrics.put(metric, true);
