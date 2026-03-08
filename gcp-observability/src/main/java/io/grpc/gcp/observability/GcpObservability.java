    return "java-" + jvmName;
import io.grpc.InternalConfigurator;
import java.util.List;
    final List<ServerStreamTracer.Factory> tracerFactories;
      }
    public void configureServerBuilder(ServerBuilder<?> builder) {
  }
    ObservabilityConfigurator(
 * Copyright 2022 The gRPC Authors
import io.grpc.gcp.observability.interceptors.LogHelper;
import io.grpc.ClientInterceptor;

   */

 *
      Sink sink,
   * Method to close along with sleep time explicitly.
              LabelValue.create(mapEntry.getValue()));
      Sink sink,
  /**
  private static final Logger logger = Logger.getLogger(GcpObservability.class.getName());
package io.grpc.gcp.observability;
 * Unless required by applicable law or agreed to in writing, software
    }
import io.grpc.gcp.observability.interceptors.InternalLoggingServerInterceptor;
        ObservabilityCensusConstants.GRPC_SERVER_RECEIVED_COMPRESSED_MESSAGE_BYTES_PER_RPC_VIEW);
          new InternalLoggingServerInterceptor.FactoryImpl(helper, configFilterHelper));
    }
  static GcpObservability grpcInit(
import io.opencensus.exporter.trace.stackdriver.StackdriverTraceConfiguration;
 *
    synchronized (GcpObservability.class) {
          LabelValue.create(generateDefaultMetricTagValue()));
    InternalConfiguratorRegistry.setConfigurators(Arrays.asList(
        builder.intercept(interceptor);
    }
    viewManager.registerView(RpcViewConstants.GRPC_SERVER_SERVER_LATENCY_VIEW);
  // TODO(dnvindhya): Remove <channel/server>InterceptorFactory and replace with respective
      }
    if (jvmName.indexOf('@') < 1) {
      statsConfigurationBuilder.setExportInterval(Duration.create(METRICS_EXPORT_INTERVAL, 0));
import java.io.IOException;
/** The main class for gRPC Google Cloud Platform Observability features. */
          constantLabels.putIfAbsent(LabelKey.create(mapEntry.getKey(), mapEntry.getKey()),
      if (projectId != null) {
      for (ServerInterceptor interceptor : serverInterceptors) {
    }

import io.grpc.ManagedChannelProvider.ProviderNotFoundException;
      TraceLoggingHelper traceLoggingHelper = new TraceLoggingHelper(
import java.util.HashMap;

import io.grpc.census.InternalCensusStatsAccessor;
import java.net.UnknownHostException;
    if (instance == null) {
          InternalCensusStatsAccessor.getServerStreamTracerFactory(true, true, false));
          observabilityConfig.getProjectId());
  private void setProducer(
import java.lang.management.ManagementFactory;
import com.google.common.collect.ImmutableList;
  private final ArrayList<ServerStreamTracer.Factory> tracerFactories = new ArrayList<>();
    }
    this.config = checkNotNull(config);
    }
      InternalLoggingChannelInterceptor.Factory channelInterceptorFactory,
 * Licensed under the Apache License, Version 2.0 (the "License");
      instance = null;
    return instance;

    viewManager.registerView(
          LabelKey.create(DEFAULT_METRIC_CUSTOM_TAG_KEY, DEFAULT_METRIC_CUSTOM_TAG_KEY),
    viewManager.registerView(RpcViewConstants.GRPC_SERVER_STARTED_RPC_VIEW);
      clientInterceptors.add(channelInterceptorFactory.create());
      }
      StackdriverStatsConfiguration.Builder statsConfigurationBuilder =

          logger.log(Level.SEVERE, "Caught exception during sleep", e);
      InternalLoggingChannelInterceptor.Factory channelInterceptorFactory,
  @VisibleForTesting
    viewManager.registerView(RpcViewConstants.GRPC_CLIENT_STARTED_RPC_VIEW);
          new InternalLoggingChannelInterceptor.FactoryImpl(helper, configFilterHelper),
      TraceConfig traceConfig = Tracing.getTraceConfig();
    viewManager.registerView(ObservabilityCensusConstants.GRPC_CLIENT_API_LATENCY_VIEW);
      }
import io.opencensus.trace.config.TraceConfig;
      try {

      this.clientInterceptors = ImmutableList.copyOf(
  @VisibleForTesting
      LogHelper helper = new LogHelper(sink);
  void closeWithSleepTime(long sleepTime, TimeUnit timeUnit) {
 * distributed under the License is distributed on an "AS IS" BASIS,
  // interceptors

      }
      sink.close();

  }
  }
    ViewManager viewManager = Stats.getViewManager();
      constantLabels.put(
import io.grpc.InternalConfiguratorRegistry;
      instance = grpcInit(sink, observabilityConfig,
      this.tracerFactories = ImmutableList.copyOf(
import io.opencensus.common.Duration;
    viewManager.registerView(RpcViewConstants.GRPC_CLIENT_ROUNDTRIP_LATENCY_VIEW);
      }
import io.grpc.gcp.observability.logging.GcpLogSink;
    }
      "google.logging.v2.LoggingServiceV2", "google.monitoring.v3.MetricService",
import java.util.concurrent.TimeUnit;
import java.util.Map;

    viewManager.registerView(
      ConfigFilterHelper configFilterHelper = ConfigFilterHelper.getInstance(observabilityConfig);

    }
    if (config.isEnableCloudTracing()) {
        List<ServerStreamTracer.Factory> tracerFactories) {
import io.grpc.ManagedChannelBuilder;
}
 *
  private GcpObservability(
  void registerStackDriverExporter(String projectId, Map<String, String> customTags)
      for (ServerStreamTracer.Factory factory : tracerFactories) {
  private final Sink sink;
import java.util.logging.Logger;
        hostname = InetAddress.getLocalHost().getHostName();
      clientInterceptors.add(getConditionalInterceptor(
 * limitations under the License.

      InternalLoggingServerInterceptor.Factory serverInterceptorFactory)
        logger.log(Level.INFO, "Unable to get the hostname.", e);
      if (customTags != null) {
      registerObservabilityViews();
      } catch (UnknownHostException e) {
      return "java-" + new SecureRandom().nextInt() + "@" + hostname;
      tracerFactories.add(
                e -> AttributeValue.stringAttributeValue(e.getValue())));
      Sink sink = new GcpLogSink(observabilityConfig.getProjectId(), observabilityConfig,
    final List<ServerInterceptor> serverInterceptors;
  }
        traceConfigurationBuilder.setProjectId(projectId);
          SERVICES_TO_EXCLUDE, traceLoggingHelper);
    final String jvmName = ManagementFactory.getRuntimeMXBean().getName();
  static final String DEFAULT_METRIC_CUSTOM_TAG_KEY = "opencensus_task";
    this.sink = checkNotNull(sink);
  private final ObservabilityConfig config;
    closeWithSleepTime(2 * METRICS_EXPORT_INTERVAL, TimeUnit.SECONDS);
import java.util.logging.Level;
  /** Un-initialize/shutdown grpc-observability. */
import io.grpc.gcp.observability.interceptors.ConfigFilterHelper;
        Map<String, AttributeValue> fixedAttributes = customTags.entrySet().stream()
      }
import io.opencensus.trace.AttributeValue;
   *
    viewManager.registerView(
import java.util.Arrays;

   * @throws ProviderNotFoundException if no underlying channel/server provider is available.
          timeUnit.sleep(sleepTime);
public final class GcpObservability implements AutoCloseable {
        throw new IllegalStateException("GcpObservability already closed!");
import io.opencensus.exporter.stats.stackdriver.StackdriverStatsExporter;
      instance.registerStackDriverExporter(observabilityConfig.getProjectId(),
  private static GcpObservability instance = null;
      serverInterceptors.add(serverInterceptorFactory.create());
      }
import io.grpc.census.internal.ObservabilityCensusConstants;
      if (customTags != null) {
      if (instance == null) {
      ObservabilityConfig config) {
    @Override
      this.serverInterceptors = ImmutableList.copyOf(
  private static final int METRICS_EXPORT_INTERVAL = 30;

      instance = new GcpObservability(sink, config);
import io.opencensus.metrics.LabelValue;
        }
          StackdriverTraceConfiguration.builder();
  public void close() {
    if (config.isEnableCloudMonitoring()) {
import static com.google.common.base.Preconditions.checkNotNull;
          checkNotNull(tracerFactories, "tracerFactories"));
          Thread.currentThread().interrupt();
  @Override
      statsConfigurationBuilder.setConstantLabels(constantLabels);
    // client views
   */
import io.grpc.ServerBuilder;
        for (Map.Entry<String, String> mapEntry : customTags.entrySet()) {
      StackdriverTraceConfiguration.Builder traceConfigurationBuilder =
        (m, c) -> !SERVICES_TO_EXCLUDE.contains(m.getServiceName()));


      builder.intercept(clientInterceptors);
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.opencensus.trace.Tracing;
      ObservabilityConfigImpl observabilityConfig = ObservabilityConfigImpl.getInstance();
      StackdriverTraceExporter.createAndRegister(traceConfigurationBuilder.build());
/*
        ObservabilityCensusConstants.GRPC_SERVER_SENT_COMPRESSED_MESSAGE_BYTES_PER_RPC_VIEW);


  public static synchronized GcpObservability grpcInit() throws IOException {
    if (config.isEnableCloudMonitoring()) {
import io.opencensus.exporter.trace.stackdriver.StackdriverTraceExporter;
        List<ServerInterceptor> serverInterceptors,

      clientInterceptors.add(
   *
import java.net.InetAddress;
 * You may obtain a copy of the License at
      if (projectId != null) {
import io.grpc.gcp.observability.logging.TraceLoggingHelper;
          // Sleeping before shutdown to ensure all metrics and traces are flushed
          observabilityConfig.getCustomTags());
  }
import com.google.common.collect.ImmutableSet;
  static ConditionalClientInterceptor getConditionalInterceptor(ClientInterceptor interceptor) {
      InternalLoggingServerInterceptor.Factory serverInterceptorFactory) {
import io.opencensus.metrics.LabelKey;
      }
 * you may not use this file except in compliance with the License.
  private final ArrayList<ClientInterceptor> clientInterceptors = new ArrayList<>();
        ObservabilityCensusConstants.GRPC_CLIENT_SENT_COMPRESSED_MESSAGE_BYTES_PER_RPC_VIEW);
        }
        ObservabilityCensusConstants.GRPC_CLIENT_RECEIVED_COMPRESSED_MESSAGE_BYTES_PER_RPC_VIEW);
import io.grpc.census.InternalCensusTracingAccessor;
      "google.devtools.cloudtrace.v2.TraceService");

import io.opencensus.exporter.stats.stackdriver.StackdriverStatsConfiguration;
    }
      traceConfig.updateActiveTraceParams(
      String hostname = "localhost";
  static final class ObservabilityConfigurator implements InternalConfigurator {
      Map<LabelKey, LabelValue> constantLabels = new HashMap<>();
import io.opencensus.stats.Stats;

  @VisibleForTesting
          checkNotNull(serverInterceptors, "serverInterceptors"));
    viewManager.registerView(RpcViewConstants.GRPC_CLIENT_COMPLETED_RPC_VIEW);
  }
    // server views
    if (instance == null) {
        traceConfigurationBuilder.setFixedAttributes(fixedAttributes);
   * @param sleepTime sleepTime
    if (config.isEnableCloudTracing()) {
        new ObservabilityConfigurator(clientInterceptors, serverInterceptors, tracerFactories)));
  @VisibleForTesting
import io.opencensus.stats.ViewManager;

        builder.addStreamTracerFactory(factory);
        List<ClientInterceptor> clientInterceptors,
        statsConfigurationBuilder.setProjectId(projectId);
          checkNotNull(clientInterceptors, "clientInterceptors"));
          traceConfig.getActiveTraceParams().toBuilder().setSampler(config.getSampler()).build());
 */
    final List<ClientInterceptor> clientInterceptors;
          StackdriverStatsConfiguration.builder();
  }
  /**
            .collect(Collectors.toMap(e -> e.getKey(),
      tracerFactories.add(InternalCensusTracingAccessor.getServerStreamTracerFactory());
import java.util.stream.Collectors;
   * Initialize grpc-observability.
    if (config.isEnableCloudLogging()) {
        try {

  }
          InternalCensusStatsAccessor.getClientInterceptor(true, true, false, true)));

import io.grpc.gcp.observability.logging.Sink;
    }

      StackdriverStatsExporter.createAndRegister(statsConfigurationBuilder.build());
    return instance;
  private final ArrayList<ServerInterceptor> serverInterceptors = new ArrayList<>();
      instance.setProducer(channelInterceptorFactory, serverInterceptorFactory);
  }
    }
  }
  static final ImmutableSet<String> SERVICES_TO_EXCLUDE = ImmutableSet.of(
  }
import io.opencensus.contrib.grpc.metrics.RpcViewConstants;
    }
  private static String generateDefaultMetricTagValue() {
import io.grpc.gcp.observability.interceptors.ConditionalClientInterceptor;
      throws IOException {
 * See the License for the specific language governing permissions and
    @Override
import java.security.SecureRandom;
import io.grpc.ServerStreamTracer;
import io.grpc.ServerInterceptor;
  private static void registerObservabilityViews() {
import com.google.common.annotations.VisibleForTesting;
    viewManager.registerView(RpcViewConstants.GRPC_SERVER_COMPLETED_RPC_VIEW);
      if (config.isEnableCloudMonitoring() || config.isEnableCloudTracing()) {
    return new ConditionalClientInterceptor(interceptor,
import io.grpc.gcp.observability.interceptors.InternalLoggingChannelInterceptor;
import java.util.ArrayList;
        } catch (InterruptedException e) {
      throws IOException {
    public void configureChannelBuilder(ManagedChannelBuilder<?> builder) {
    viewManager.registerView(
          getConditionalInterceptor(InternalCensusTracingAccessor.getClientInterceptor()));
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      ObservabilityConfig config,
