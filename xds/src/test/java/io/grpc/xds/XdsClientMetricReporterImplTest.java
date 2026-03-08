    TestlogHandler testLogHandler = new TestlogHandler();
import org.mockito.InOrder;
  public void reportCallbackMetrics_computeAndReportResourceCounts() {
    verifyNoInteractions(mockBatchRecorder);
    when(mockXdsClient.reportServerConnections(any(ServerConnectionCallback.class)))
import com.google.common.collect.ImmutableMap;
    // LDS resource requested
    // Closes registered gauges
        ResourceMetadata.newResourceMetadataAcked(rawListener, "42", nanosLastUpdate);
    callback.reportServerConnectionGauge(true, server);
    // verify(mockXdsClient).reportResourceCounts(resourceCallbackCaptor.capture());
        eq(Arrays.asList(target, "authority1", "requested", listenerResource.typeUrl())), any());
        eqMetricInstrumentName("grpc.xds_client.connected"), eq(1L),
        getResourceMetadataCompleted = Futures.immediateFuture(metadataByType);
        eqMetricInstrumentName("grpc.xds_client.resources"));
import static org.mockito.ArgumentMatchers.argThat;
    // Get the captured callback

  @Captor

import io.grpc.MetricSink;
        any());
    ldsResourceMetadataMap.put("resource3",
    logger.addHandler(testLogHandler);
      @Override
        eq(Lists.newArrayList(target, server, resourceTypeUrl)),
            eq(1L), any(), any());
/*

    public void publish(LogRecord record) {
    reportServerConnectionsCompleted.set(null);

        eqMetricInstrumentName("grpc.xds_client.resources"));
        .thenReturn(future);
import com.google.protobuf.Any;
    verify(mockBatchRecorder).recordLongGauge(eqMetricInstrumentName("grpc.xds_client.resources"),
      delegatesTo(new BatchRecorderImpl()));
    verify(mockBatchRecorder).recordLongGauge(eqMetricInstrumentName("grpc.xds_client.resources"),
        ResourceMetadata.newResourceMetadataDoesNotExist());
        eq((long) 5),
    callback.reportServerConnectionGauge(true, "xdsServer");
    when(mockXdsClient.reportServerConnections(any(MetricReporterCallback.class)))
    Map<String, ResourceMetadata> cdsResourceMetadataMap = new HashMap<>();
    verify(mockMetricRecorder).addLongCounter(
  @Mock
    reporter.setXdsClient(mockXdsClient);
    // LDS resources acked
        ResourceMetadata.newResourceMetadataNacked(requestedRdsResourceMetadata, "24",
  private ArgumentCaptor<BatchCallback> gaugeBatchCallbackCaptor;
 *     http://www.apache.org/licenses/LICENSE-2.0
import org.junit.runner.RunWith;
        eq(Lists.newArrayList()));
    SettableFuture<Void> future = SettableFuture.create();
 * You may obtain a copy of the License at

        eq(1L),
    future.set(null);
package io.grpc.xds;
import static org.mockito.AdditionalAnswers.delegatesTo;
    when(mockXdsClient.reportServerConnections(any(MetricReporterCallback.class)))
    SettableFuture<Void> reportServerConnectionsCompleted = SettableFuture.create();
    // Create a future that will throw an exception
    Logger logger = Logger.getLogger(XdsClientMetricReporterImpl.class.getName());
    SettableFuture<Void> future = SettableFuture.create();
        .thenReturn(reportServerConnectionsCompleted);



 * Unless required by applicable law or agreed to in writing, software
    MetricSink.Registration mockRegistration = mock(MetricSink.Registration.class);
    public List<LogRecord> getLogs() {
import org.mockito.Captor;
    assertThat(testLogHandler.getLogs().get(0).getMessage()).isEqualTo(
    reporter.reportResourceUpdates(10, 5, server, resourceTypeUrl);
  @Test
            nanosLastUpdate, "nacked after previous ack", true));
  }
    Map<XdsResourceType<?>, Map<String, ResourceMetadata>> metadataByType = new HashMap<>();
    verify(mockBatchRecorder, times(1)).recordLongGauge(
    // CDS resource unknown

    verifyNoMoreInteractions(mockBatchRecorder);
import org.junit.Before;
import com.google.common.collect.Lists;
import static org.mockito.Mockito.verifyNoInteractions;
import java.util.HashMap;
  private XdsClient mockXdsClient;
 *
    @Override
    Any rawListener = Any.pack(Listener.newBuilder().setName("listener.googleapis.com").build());

  @Test
 * distributed under the License is distributed on an "AS IS" BASIS,
  public void close_closesGaugeRegistration() {
    ldsResourceMetadataMap.put("xdstp:/no_authority",
    // Verify that reportResourceCountGauge is never called
    @Override
    reporter.reportCallbackMetrics(mockBatchRecorder, mockXdsClient);
    rdsResourceMetadataMap.put("xdstp://authority6",


        eq(2L),
  @SuppressWarnings("TypeParameterUnusedInFormals")
import java.util.ArrayList;
    });
import java.util.Collections;
  static class TestlogHandler extends Handler {
    // Verify that the xdsClient methods were called
import io.grpc.xds.client.XdsClient;

 * See the License for the specific language governing permissions and

  public void setXdsClient_reportCallbackMetrics_resourceCountsFails() {
        eq(Arrays.asList(target, "authority5", "nacked", routeConfigResource.typeUrl())), any());

        any());
import java.util.logging.Logger;
    public void flush() {}
 * Copyright 2024 The gRPC Authors
public class XdsClientMetricReporterImplTest {
    // with the captured callback
    ldsResourceMetadataMap.put("xdstp://authority1",
import static org.mockito.Mockito.inOrder;
        "Failed to report gauge metrics");
import io.grpc.xds.client.XdsResourceType;
    ResourceMetadata requestedRdsResourceMetadata = ResourceMetadata.newResourceMetadataRequested();
    // RDS resource nacked
    long nanosLastUpdate = 1577923199_606042047L;
    assertThat(testLogHandler.getLogs().get(0).getLevel()).isEqualTo(Level.WARNING);
    inOrder.verifyNoMoreInteractions();
    reporter.reportCallbackMetrics(mockBatchRecorder, mockXdsClient);
  @Test
    verify(mockBatchRecorder, times(1)).recordLongGauge(
import java.util.Map;
    ListenableFuture<Map<XdsResourceType<?>, Map<String, ResourceMetadata>>>
    String cacheState = "requested";
    reporter.reportCallbackMetrics(mockBatchRecorder, mockXdsClient);

    future.set(null);
  public void reportServerFailure() {
    // authority = #old, for non-xdstp resource names
    verify(mockXdsClient).reportServerConnections(any());
import io.grpc.xds.client.XdsClient.ServerConnectionCallback;
import static org.mockito.Mockito.verify;

    when(mockXdsClient.getSubscribedResourcesMetadataSnapshot())
        ResourceMetadata.newResourceMetadataNacked(ackedLdsResource, "44",
  }
    // For reporting resource counts connections, return a normally completed future

 * limitations under the License.
    MetricReporterCallback callback = (MetricReporterCallback)
        eq(1L),
    List<LogRecord> logs = new ArrayList<>();
import com.google.common.util.concurrent.SettableFuture;
  private BatchRecorder mockBatchRecorder = mock(BatchRecorder.class,

  }
        eq(1L),
    metadataByType.put(listenerResource, Collections.emptyMap());
    reportServerConnectionsCompleted.set(null);
    verify(mockBatchRecorder).recordLongGauge(eqMetricInstrumentName("grpc.xds_client.resources"),
        eq(Lists.newArrayList()));

    when(mockXdsClient.reportServerConnections(any())).thenReturn(serverConnectionsFeature);
        eq(Lists.newArrayList()));
    XdsResourceType<?> listenerResource = XdsListenerResource.getInstance();
    verify(mockMetricRecorder).addLongCounter(
 *

        ArgumentCaptor.forClass(ServerConnectionCallback.class);
  }
        .thenReturn(getResourceMetadataCompleted);
        .thenReturn(reportServerConnectionsCompleted);
        eqMetricInstrumentName("grpc.xds_client.connected"),
    SettableFuture<Void> future = SettableFuture.create();
    ldsResourceMetadataMap.put("resource2", ackedLdsResource);
  public void metricReporterCallback() {


    return argThat(new ArgumentMatcher<T>() {

    // Sets XdsClient and register the gauges

 */

    SettableFuture<Void> reportServerConnectionsCompleted = SettableFuture.create();
  }
  @Test
    ResourceMetadata ackedLdsResource =
      "resourceTypeUrl.googleapis.com/envoy.config.cluster.v3.Cluster";
import java.util.logging.LogRecord;
        getResourceMetadataCompleted = Futures.immediateFuture(metadataByType);
import java.util.logging.Handler;
    reporter.setXdsClient(mockXdsClient);
    verify(mockMetricRecorder)

  private static final String resourceTypeUrl =
      return logs;
    logger.addHandler(testLogHandler);
    // verify(mockXdsClient).reportResourceCounts(any());

    when(mockXdsClient.reportServerConnections(any(ServerConnectionCallback.class)))

import static com.google.common.truth.Truth.assertThat;
import com.google.common.util.concurrent.Futures;


        eq(Lists.newArrayList(target, server)),
  static class MetricRecorderImpl implements MetricRecorder {
    verify(mockBatchRecorder).recordLongGauge(eqMetricInstrumentName("grpc.xds_client.resources"),
import io.grpc.MetricRecorder;
}
    gaugeBatchCallbackCaptor.getValue().accept(mockBatchRecorder);
    callback.reportResourceCountGauge(10, "MrPotatoHead",
  private static final String target = "test-target";
      }
    verify(mockXdsClient).reportServerConnections(serverConnectionCallbackCaptor.capture());
  public void reportResourceUpdates() {
        ImmutableMap.of()));
  }
import static org.mockito.ArgumentMatchers.eq;
        serverConnectionCallbackCaptor.getValue();
  @Test
import static org.mockito.ArgumentMatchers.any;
        ImmutableMap.of()));
    public void close() {}
    // LDS resource nacked but cached
  @Test
        ResourceMetadata.newResourceMetadataRequested());
    metadataByType.put(listenerResource, ldsResourceMetadataMap);
        eq(Lists.newArrayList(target, server, resourceTypeUrl)),
import org.mockito.junit.MockitoJUnit;
        .thenReturn(reportServerConnectionsCompleted);
  static class BatchRecorderImpl implements BatchRecorder {
        eq(Arrays.asList(target, "", "nacked_but_cached", listenerResource.typeUrl())), any());
        eqMetricInstrumentName("grpc.xds_client.resource_updates_invalid"),
    when(mockXdsClient.getSubscribedResourcesMetadataSnapshot()).thenReturn(Futures.immediateFuture(
import org.junit.Test;
    TestlogHandler testLogHandler = new TestlogHandler();


  }
    serverConnectionsFeature.setException(new Exception("test"));
        eq(Lists.newArrayList()));
  }
import java.util.List;
  public void reportCallbackMetrics_computeAndReportResourceCounts_nullMetadata() {
  }
        new MetricReporterCallback(mockBatchRecorder, target);
    // Trigger the internal call to reportCallbackMetrics()
    Map<String, ResourceMetadata> rdsResourceMetadataMap = new HashMap<>();
    when(mockXdsClient.getSubscribedResourcesMetadataSnapshot())

    reportServerConnectionsCompleted.set(null);
    BatchCallback gaugeBatchCallback = gaugeBatchCallbackCaptor.getValue();

  @Rule
    cdsResourceMetadataMap.put("xdstp://authority7", ResourceMetadata.newResourceMetadataUnknown());
        eq(Arrays.asList(target, "authority6", "does_not_exist", routeConfigResource.typeUrl())),
  }

    InOrder inOrder = inOrder(mockBatchRecorder);
    XdsResourceType<?> listenerResource = XdsListenerResource.getInstance();

  private XdsClientMetricReporterImpl reporter;
import io.grpc.xds.client.XdsClient.ResourceMetadata;
        eqMetricInstrumentName("grpc.xds_client.resource_updates_valid"), eq((long) 10),
    inOrder.verify(mockBatchRecorder)

    gaugeBatchCallback.accept(mockBatchRecorder);
    future.set(null);
import org.mockito.junit.MockitoRule;
 * Licensed under the Apache License, Version 2.0 (the "License");
  public void metricGauges() {
        .thenReturn(Futures.immediateFuture(ImmutableMap.of()));
            nanosLastUpdate, "nacked after request", false));

  public void reportCallbackMetrics_computeAndReportResourceCounts_emptyResources() {

  }
  @Test
      delegatesTo(new MetricRecorderImpl()));
import org.mockito.Mock;
        getResourceMetadataCompleted = Futures.immediateFailedFuture(
import com.google.common.util.concurrent.ListenableFuture;
    when(mockXdsClient.getSubscribedResourcesMetadataSnapshot())
    assertThat(testLogHandler.getLogs().get(0).getLevel()).isEqualTo(Level.WARNING);
import io.envoyproxy.envoy.config.listener.v3.Listener;
        .thenReturn(getResourceMetadataCompleted);

    reporter.reportServerFailure(1, server);

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    verify(mockXdsClient).reportServerConnections(any(ServerConnectionCallback.class));
    verify(mockMetricRecorder).addLongCounter(
        .thenReturn(getResourceMetadataCompleted);
        eq(Collections.emptyList()));
        return instrument.getName().equals(name);

    }
  }
    MetricReporterCallback callback =

        "acked", resourceTypeUrl);
  }
    metadataByType.put(routeConfigResource, rdsResourceMetadataMap);
    metadataByType.put(clusterResource, cdsResourceMetadataMap);

        eq(Lists.newArrayList(target, server)),
import static org.mockito.Mockito.verifyNoMoreInteractions;

import io.grpc.xds.XdsClientMetricReporterImpl.MetricReporterCallback;
        .registerBatchCallback(gaugeBatchCallbackCaptor.capture(), any(), any());
 *
import org.junit.runners.JUnit4;
  }
    verify(mockBatchRecorder).recordLongGauge(eqMetricInstrumentName("grpc.xds_client.resources"),
import static org.mockito.Mockito.times;
        eq(1L),
import static org.mockito.Mockito.mock;
      logs.add(record);


import java.util.logging.Level;

    gaugeBatchCallbackCaptor.getValue().accept(mockBatchRecorder);

/**

        eqMetricInstrumentName("grpc.xds_client.server_failure"), eq((long) 1),
  @Test
  private static final String server = "trafficdirector.googleapis.com";
    inOrder.verify(mockBatchRecorder)
  @Test
  private MetricRecorder mockMetricRecorder = mock(MetricRecorder.class,
    // Verify that reportResourceCounts and reportServerConnections were called
        "Failed to report gauge metrics");
  private <T extends MetricInstrument> T eqMetricInstrumentName(String name) {
    reporter.close();
    callback.reportResourceCountGauge(10, authority, cacheState, resourceTypeUrl);
        eqMetricInstrumentName("grpc.xds_client.resources"), eq(10L),
        eqMetricInstrumentName("grpc.xds_client.resources"))).thenReturn(mockRegistration);
        .recordLongGauge(eqMetricInstrumentName("grpc.xds_client.connected"),
    SettableFuture<Void> serverConnectionsFeature = SettableFuture.create();

    verify(mockRegistration, times(1)).close();
    ListenableFuture<Map<XdsResourceType<?>, Map<String, ResourceMetadata>>>
        eq(Arrays.asList(target, "#old", "acked", listenerResource.typeUrl())), any());
    reporter.setXdsClient(mockXdsClient);
    SettableFuture<Void> reportServerConnectionsCompleted = SettableFuture.create();
    // "" for missing authority in the resource name
    reporter.setXdsClient(mockXdsClient);
    Logger logger = Logger.getLogger(XdsClientMetricReporterImpl.class.getName());
import static org.mockito.Mockito.when;
    assertThat(testLogHandler.getLogs().get(0).getMessage()).isEqualTo(
  public void setXdsClient_reportMetrics() throws Exception {
            new Exception("Error generating metadata snapshot"));
        eq(1L),
    verify(mockBatchRecorder).recordLongGauge(eqMetricInstrumentName("grpc.xds_client.resources"),
        eq(Arrays.asList(target, "authority7", "unknown", clusterResource.typeUrl())),
    Map<XdsResourceType<?>, Map<String, ResourceMetadata>> metadataByType = new HashMap<>();
        .recordLongGauge(eqMetricInstrumentName("grpc.xds_client.resources"), eq(10L), any(),
    // RDS resource does not exist
            any());
      public boolean matches(T instrument) {
    when(mockMetricRecorder.registerBatchCallback(any(MetricRecorder.BatchCallback.class),
    @Override
    when(mockXdsClient.getSubscribedResourcesMetadataSnapshot()).thenReturn(Futures.immediateFuture(
import org.mockito.ArgumentCaptor;
import org.junit.Rule;
    logger.removeHandler(testLogHandler);
    verify(mockMetricRecorder).registerBatchCallback(gaugeBatchCallbackCaptor.capture(),
    Map<String, ResourceMetadata> ldsResourceMetadataMap = new HashMap<>();
        eqMetricInstrumentName("grpc.xds_client.connected"),
  @Test
    ListenableFuture<Map<XdsResourceType<?>, Map<String, ResourceMetadata>>>
    when(mockXdsClient.reportServerConnections(any(MetricReporterCallback.class)))
    ArgumentCaptor<ServerConnectionCallback> serverConnectionCallbackCaptor =
import io.grpc.MetricRecorder.BatchCallback;
        .thenReturn(future);
    }
  }
        ResourceMetadata.newResourceMetadataAcked(rawListener, "43", nanosLastUpdate));
import org.mockito.ArgumentMatcher;
@RunWith(JUnit4.class)
    when(mockXdsClient.getSubscribedResourcesMetadataSnapshot())

        eqMetricInstrumentName("grpc.xds_client.connected"),

  private static final String authority = "test-authority";
  public final MockitoRule mocks = MockitoJUnit.rule();
    assertThat(testLogHandler.getLogs().size()).isEqualTo(1);
    XdsResourceType<?> clusterResource = XdsClusterResource.getInstance();
    logger.removeHandler(testLogHandler);
    assertThat(testLogHandler.getLogs().size()).isEqualTo(1);
import io.grpc.MetricRecorder.BatchRecorder;
import io.grpc.MetricInstrument;
    reporter = new XdsClientMetricReporterImpl(mockMetricRecorder, target);
        eq(Arrays.asList(target, authority, cacheState, resourceTypeUrl)),
    XdsResourceType<?> routeConfigResource = XdsRouteConfigureResource.getInstance();
    verify(mockMetricRecorder).registerBatchCallback(gaugeBatchCallbackCaptor.capture(),
 * you may not use this file except in compliance with the License.


import java.util.Arrays;
 */
  public void setUp() {
  @Before

 * Unit tests for {@link XdsClientMetricReporterImpl}.
    rdsResourceMetadataMap.put("xdstp://authority5",
