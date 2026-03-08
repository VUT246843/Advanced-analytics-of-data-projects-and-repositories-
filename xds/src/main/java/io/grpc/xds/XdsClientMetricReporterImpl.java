        resourceCountsByAuthorityAndState
    if (gaugeRegistration != null) {
  }
      boolean isResourceCached) {

       "grpc.xds_client.server_failure",

  private static final LongCounterMetricInstrument RESOURCE_UPDATES_INVALID_COUNTER;
        Arrays.asList(target, xdsServer), Collections.emptyList());
        Arrays.asList("grpc.target", "grpc.xds.server", "grpc.xds.resource_type"),
  void reportCallbackMetrics(BatchRecorder recorder, XdsClient xdsClient) {
            + " will be reset to 1 when we receive the first response on an ADS stream.", "{bool}",
    RESOURCES_GAUGE = metricInstrumentRegistry.registerLongGauge("grpc.xds_client.resources",
    try {
  private static final LongCounterMetricInstrument SERVER_FAILURE_COUNTER;
    MetricReporterCallback(BatchRecorder recorder, String target) {
      Future<Void> reportServerConnectionsCompleted = xdsClient.reportServerConnections(callback);
        Arrays.asList("grpc.target", "grpc.xds.server"), Collections.emptyList(), false);
        "EXPERIMENTAL. A counter of resources received that were considered invalid.", "{resource}",
        return "unknown";
    private final String target;
          Long count = stateEntry.getValue();
import java.util.Map;
 * Unless required by applicable law or agreed to in writing, software
    }
      recorder.recordLongGauge(CONNECTED_GAUGE, isConnected ? 1 : 0,
 * Licensed under the Apache License, Version 2.0 (the "License");
          getResourceMetadataCompleted = xdsClient.getSubscribedResourcesMetadataSnapshot();
        reportCallbackMetrics(recorder, xdsClient);
  }
      // authority = #old, for non-xdstp resource names
          getResourceMetadataCompleted.get(10, TimeUnit.SECONDS);

        return "acked";
      default:
  private static final LongCounterMetricInstrument RESOURCE_UPDATES_VALID_COUNTER;
    metricRecorder.addLongCounter(RESOURCE_UPDATES_INVALID_COUNTER, invalidResourceCount,
        Map<String, Long> stateCounts = authorityEntry.getValue();
          Collections.emptyList());

  @Nullable
      Map<String, Map<String, Long>> resourceCountsByAuthorityAndState = new HashMap<>();
    metricRecorder.addLongCounter(SERVER_FAILURE_COUNTER, serverFailure,
        String cacheState = cacheStateFromResourceStatus(metadata.getStatus(), metadata.isCached());
import java.util.logging.Logger;

            + " created. It will be set to 0 when we have a connectivity failure or when the ADS"
  void setXdsClient(XdsClient xdsClient) {
    } catch (ExecutionException | TimeoutException | InterruptedException e) {
import io.grpc.MetricRecorder.Registration;
      MetricReporterCallback callback) {
  }
import io.grpc.xds.client.XdsClient.ResourceMetadata.ResourceMetadataStatus;
        Arrays.asList("grpc.target", "grpc.xds.server"), Collections.emptyList(), false);
import io.grpc.MetricRecorder.BatchRecorder;
      String xdsServer, String resourceType) {

    this.gaugeRegistration = metricRecorder.registerBatchCallback(new BatchCallback() {
        Collections.emptyList(), false);
  }
import io.grpc.MetricRecorder.BatchCallback;
      Void unused = reportServerConnectionsCompleted.get(5, TimeUnit.SECONDS);

import java.util.Collections;
      for (Map.Entry<String, Map<String, Long>> authorityEntry
  }
          Arrays.asList(target, xdsServer), Collections.emptyList());
  }
        Collections.emptyList(), false);
        ResourceMetadata metadata = resourceEntry.getValue();
            + " be incremented even for resources that have not changed.", "{resource}",
  public void reportResourceUpdates(long validResourceCount, long invalidResourceCount,
        "grpc.xds_client.resource_updates_invalid",
        String authority = XdsClient.getAuthorityFromResourceName(resourceName);
package io.grpc.xds;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
            .merge(cacheState, 1L, Long::sum);

    }
          callback.reportResourceCountGauge(count, authority, cacheState, type.typeUrl());
        return "requested";
    this.metricRecorder = metricRecorder;

import io.grpc.MetricInstrumentRegistry;
  static final class MetricReporterCallback implements ServerConnectionCallback {
import java.util.logging.Level;
      }
import io.grpc.LongCounterMetricInstrument;
  private static final LongGaugeMetricInstrument CONNECTED_GAUGE;
 * You may obtain a copy of the License at
    // register gauge here
      Map<String, ResourceMetadata> resources = metadataByTypeEntry.getValue();
            : resourceCountsByAuthorityAndState.entrySet()) {
    }, CONNECTED_GAUGE, RESOURCES_GAUGE);
  @VisibleForTesting
  private final String target;
        Thread.currentThread().interrupt(); // re-set the current thread's interruption state
  }
            + " server. For a given server, this will be set to 1 when the stream is initially"
  }
    switch (metadataStatus) {
      gaugeRegistration = null;
  XdsClientMetricReporterImpl(MetricRecorder metricRecorder, String target) {
    assert gaugeRegistration == null;
 * limitations under the License.

      }
import io.grpc.xds.client.XdsClient;
      }
      computeAndReportResourceCounts(metadataByType, callback);
import io.grpc.MetricRecorder;
      ListenableFuture<Map<XdsResourceType<?>, Map<String, ResourceMetadata>>>
  private static final LongGaugeMetricInstrument RESOURCES_GAUGE;
import io.grpc.xds.client.XdsResourceType;
      // Normally this shouldn't take long, but adding a timeout to avoid indefinite blocking
 * Copyright 2024 The gRPC Authors
      if (e instanceof InterruptedException) {

    for (Map.Entry<XdsResourceType<?>, Map<String, ResourceMetadata>> metadataByTypeEntry :
  private final MetricRecorder metricRecorder;
  static {
  public void reportServerFailure(long serverFailure, String xdsServer) {

  @Override
/*
/**
import com.google.common.annotations.VisibleForTesting;

            + " unhealthy when we have a connectivity failure or when the ADS stream fails without"
  private Registration gaugeRegistration = null;
        return isResourceCached ? "nacked_but_cached" : "nacked";
        Arrays.asList(target, xdsServer, resourceType), Collections.emptyList());
            .computeIfAbsent(authority, k -> new HashMap<>())
          Arrays.asList(target, authority == null ? "#old" : authority, cacheState, resourceType),
import java.util.concurrent.TimeoutException;
      this.recorder = recorder;
        metadataByType.entrySet()) {
      Map<XdsResourceType<?>, Map<String, ResourceMetadata>> metadataByType =
        return "does_not_exist";
 * See the License for the specific language governing permissions and
import java.util.HashMap;
    RESOURCE_UPDATES_VALID_COUNTER = metricInstrumentRegistry.registerLongCounter(
            + " stream fails without seeing a response message, as per gRFC A57. Once set to 0, it"
  private void computeAndReportResourceCounts(
        Arrays.asList("grpc.target", "grpc.xds.server", "grpc.xds.resource_type"),



    }
import java.util.concurrent.TimeUnit;
import java.util.concurrent.Future;
      }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
      XdsClientMetricReporterImpl.class.getName());
      for (Map.Entry<String, ResourceMetadata> resourceEntry : resources.entrySet()) {
 * XdsClientMetricReporter implementation.
        String resourceName = resourceEntry.getKey();

    private final BatchRecorder recorder;
      case REQUESTED:
      case ACKED:
 */
        }

 *
    }
      case DOES_NOT_EXIST:
 */
    MetricInstrumentRegistry metricInstrumentRegistry
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.xds.client.XdsClient.ServerConnectionCallback;
      gaugeRegistration.close();
            + " seeing a response message, as per gRFC A57.", "{failure}",
  private static final Logger logger = Logger.getLogger(

      XdsResourceType<?> type = metadataByTypeEntry.getKey();
  private static String cacheStateFromResourceStatus(ResourceMetadataStatus metadataStatus,
        "EXPERIMENTAL. A counter of xDS servers going from healthy to unhealthy. A server goes"
        Arrays.asList(target, xdsServer, resourceType), Collections.emptyList());
  void close() {
    this.target = target;
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
    }

  @Override
      this.target = target;
        = MetricInstrumentRegistry.getDefaultRegistry();
import io.grpc.LongGaugeMetricInstrument;
      Map<XdsResourceType<?>, Map<String, ResourceMetadata>> metadataByType,
 *
    SERVER_FAILURE_COUNTER = metricInstrumentRegistry.registerLongCounter(
            "grpc.xds.resource_type"), Collections.emptyList(), false);
      logger.log(Level.WARNING, "Failed to report gauge metrics", e);

      // Report metrics
      @Override
        Arrays.asList("grpc.target", "grpc.xds.authority", "grpc.xds.cache_state",
        String resourceType) {
        "EXPERIMENTAL. Whether or not the xDS client currently has a working ADS stream to the xDS"

    RESOURCE_UPDATES_INVALID_COUNTER = metricInstrumentRegistry.registerLongCounter(
        "EXPERIMENTAL.  Number of xDS resources.", "{resource}",

    metricRecorder.addLongCounter(RESOURCE_UPDATES_VALID_COUNTER, validResourceCount,
    public void reportServerConnectionGauge(boolean isConnected, String xdsServer) {
import io.grpc.xds.client.XdsClientMetricReporter;
      case NACKED:
        "EXPERIMENTAL. A counter of resources received that were considered valid. The counter will"
    MetricReporterCallback callback = new MetricReporterCallback(recorder, target);
import javax.annotation.Nullable;
import java.util.Arrays;

 * you may not use this file except in compliance with the License.
    void reportResourceCountGauge(long resourceCount, String authority, String cacheState,
        for (Map.Entry<String, Long> stateEntry : stateCounts.entrySet()) {
      recorder.recordLongGauge(RESOURCES_GAUGE, resourceCount,
    CONNECTED_GAUGE = metricInstrumentRegistry.registerLongGauge("grpc.xds_client.connected",
        "grpc.xds_client.resource_updates_valid",
import io.grpc.xds.client.XdsClient.ResourceMetadata;

final class XdsClientMetricReporterImpl implements XdsClientMetricReporter {
 *
      public void accept(BatchRecorder recorder) {
    @Override
          String cacheState = stateEntry.getKey();
}
    }

        String authority = authorityEntry.getKey();
    }
