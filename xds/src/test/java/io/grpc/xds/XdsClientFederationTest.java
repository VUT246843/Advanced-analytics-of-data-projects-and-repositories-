    assertThat(loadStatManagers).containsNoDuplicates();
  // Waits for all SynchronizationContext tasks to finish, assuming no new ones get added.
        "xdstp://server-one/envoy.config.listener.v3.Listener/test-server", mockDirectPathWatcher);
      return !statusOr.hasValue()
  public void lrsClientsHaveDistinctLoadStatsManagers() {
      "xdstp://server-one/envoy.config.listener.v3.Listener/test-server");
  public void isolatedResourceDeletions() {
    HashSet<LoadStatsManager2> loadStatManagers = new HashSet<>();
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();


          Locality.create("", "", ""));
   * Assures that {@link LoadReportClient}s have distinct {@link LoadStatsManager2}s so that they
    directpathPa.setLdsConfig(ControlPlaneRule.buildServerListener(),
  /**
                        ),
    LdsUpdate expectedUpdate = LdsUpdate.forApiListener(
import com.google.common.collect.ImmutableList;
  private ObjectPool<XdsClient> xdsClientPool;
 *
  public void lrsClientsStartedForDropStats() throws InterruptedException, ExecutionException {

    verify(mockWatcher, timeout(20000)).onResourceChanged(argThat(statusOr -> {
  public void lrsClientsStartedForLocalityStats() throws InterruptedException, ExecutionException {
package io.grpc.xds;
import io.grpc.StatusOr;
                )
    }
      xdsClient.addClusterDropStats(entry.getKey(), "clusterName", "edsServiceName");
    directpathPa.setLdsConfig(ControlPlaneRule.buildServerListener(),
 * you may not use this file except in compliance with the License.
      assertThat(entry.getValue().lrsStreamIsNull()).isFalse();
    }
  public ControlPlaneRule directpathPa = new ControlPlaneRule().setServerHostName(

  private static void waitForSyncContext(XdsClient xdsClient)
import static com.google.common.truth.Truth.assertThat;

   * Assures that resource deletions happening in one control plane do not trigger deletion events
 * limitations under the License.
    assertThat(xdsClient.getServerLrsClientMap().size()).isEqualTo(2);
  @Test
    xdsClient.getSubscribedResourcesMetadataSnapshot().get();
  @Mock
    );
    assertThat(captor.getValue().hasValue()).isTrue();
    // With two control planes and a watcher for each, there should be two LRS clients.
    ArgumentCaptor<StatusOr<LdsUpdate>> captor = ArgumentCaptor.forClass(StatusOr.class);
            "xdstp://server-one/envoy.config.listener.v3.Listener/test-server"));
                "xds_servers", ImmutableList.of(
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(),
public class XdsClientFederationTest {
    // watcher of another control plane (here the DirectPath one).
            "id", UUID.randomUUID().toString(),
import org.junit.Test;
    for (Entry<ServerInfo, LoadReportClient> entry : xdsClient.getServerLrsClientMap().entrySet()) {
  private XdsClient xdsClient;
    // With two control planes and a watcher for each, there should be two LRS clients.
    trafficdirector.setLdsConfig(ControlPlaneRule.buildServerListener(),

        ControlPlaneRule.buildClientListener(
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(),
  private ResourceWatcher<LdsUpdate> mockWatcher;

  public void cleanUp() {
import static org.mockito.Mockito.never;

  public ControlPlaneRule trafficdirector = new ControlPlaneRule().setServerHostName("test-server");
import org.mockito.junit.MockitoRule;
import io.grpc.xds.XdsListenerResource.LdsUpdate;
 * You may obtain a copy of the License at
    trafficdirector.setLdsConfig(ControlPlaneRule.buildServerListener(),
 * Tests for xDS control plane federation scenarios.

import org.mockito.ArgumentCaptor;
 */
  @Test

        ControlPlaneRule.buildClientListener(
import org.junit.runner.RunWith;
    verify(mockWatcher, timeout(10000)).onResourceChanged(captor.capture());
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        "xds_servers", ImmutableList.of(
import org.junit.After;
                    ImmutableMap.of("type", "insecure")
 * distributed under the License is distributed on an "AS IS" BASIS,
    @SuppressWarnings("unchecked")
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(),

  private static final String DUMMY_TARGET = "dummy";
    // With two control planes and a watcher for each, there should be two LRS clients.
        ControlPlaneRule.buildClientListener(
import io.grpc.xds.Filter.NamedFilterConfig;
  /**

            "xdstp://server-one/envoy.config.listener.v3.Listener/test-server"));
    xdsClientPool = clientPoolProvider.getOrCreate(
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), "test-server", mockWatcher);
            "cluster", "cluster0"),
import org.junit.Rule;
  private ResourceWatcher<LdsUpdate> mockDirectPathWatcher;
        DUMMY_TARGET,

  }
    // Collect the LoadStatManagers and make sure they are distinct for each control plane.
import io.grpc.xds.client.Bootstrapper.ServerInfo;
      xdsClient.addClusterDropStats(entry.getKey(), "clusterName", "edsServiceName");
    directpathPa.setLdsConfig(ControlPlaneRule.buildServerListener(),
            new NamedFilterConfig("terminal-filter", RouterFilter.ROUTER_CONFIG))));
  }
    }));
        ControlPlaneRule.buildClientListener("new-server"));

      xdsClient.addClusterLocalityStats(entry.getKey(), "clusterName", "edsServiceName",
  @Before
   * Assures that when an {@link XdsClient} is asked to add cluster locality stats it appropriately
    assertThat(captor.getValue().getValue()).isEqualTo(expectedUpdate);
    SharedXdsClientPoolProvider clientPoolProvider = new SharedXdsClientPoolProvider();
      waitForSyncContext(xdsClient);
      throws InterruptedException, ExecutionException {
    assertThat(captor.getValue().getValue()).isEqualTo(expectedUpdate);
    trafficdirector.setLdsConfig(ControlPlaneRule.buildServerListener(),
import java.util.Collections;
import org.mockito.Mock;
  @Test
 */
 * Unless required by applicable law or agreed to in writing, software
        ControlPlaneRule.buildClientListener("test-server"));
import static org.mockito.Mockito.verify;
import org.junit.runners.JUnit4;
    }
  }
import com.google.common.collect.ImmutableMap;
    // By setting the LDS config with a new server name we effectively make the old server to go

    for (Entry<ServerInfo, LoadReportClient> entry : xdsClient.getServerLrsClientMap().entrySet()) {
  @Rule
 *
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), "test-server", mockWatcher);
import io.grpc.xds.client.Locality;

  }
/**
  private final MetricRecorder metricRecorder = new MetricRecorder() {};
import java.util.HashSet;
import static org.mockito.ArgumentMatchers.any;
import java.util.concurrent.ExecutionException;
  @Test
    assertThat(xdsClient.getServerLrsClientMap().size()).isEqualTo(2);
 * Licensed under the Apache License, Version 2.0 (the "License");
    // corresponding LRS client should be started
        ControlPlaneRule.buildClientListener("test-server"));

            "xdstp://server-one/envoy.config.listener.v3.Listener/test-server"));
import io.grpc.xds.client.XdsClient;
 * See the License for the specific language governing permissions and
import io.grpc.MetricRecorder;
import io.grpc.xds.client.XdsInitializationException;
    trafficdirector.setLdsConfig(ControlPlaneRule.buildServerListener(),
        ControlPlaneRule.buildClientListener("test-server"));
            ImmutableMap.of(
   */
                "server_features", Collections.singletonList("xds_v3")
  /**

        "xdstp://server-one/envoy.config.listener.v3.Listener/test-server", mockDirectPathWatcher);
    xdsClientPool.returnObject(xdsClient);

                        "server_features", Collections.singletonList("xds_v3")
import org.junit.Before;
            "server-one", ImmutableMap.of(
import static org.mockito.Mockito.times;
                ),
                            ImmutableMap.of("type", "insecure")

          && statusOr.getStatus().getDescription().contains("test-server");
import io.grpc.internal.ObjectPool;
import static org.mockito.ArgumentMatchers.argThat;
      waitForSyncContext(xdsClient);
        ControlPlaneRule.buildClientListener(
import io.grpc.Status;
                    ImmutableMap.of(
 *
import io.grpc.xds.client.XdsClient.ResourceWatcher;
    verify(mockDirectPathWatcher, timeout(10000)).onResourceChanged(captor.capture());


        "xdstp://server-one/envoy.config.listener.v3.Listener/test-server", mockDirectPathWatcher);
    verify(mockDirectPathWatcher, never()).onAmbientError(any());
@RunWith(JUnit4.class)
            ),
                        "server_uri", "localhost:" + directpathPa.getServer().getPort(),
   * Assures that when an {@link XdsClient} is asked to add cluster locality stats it appropriately
   * starts {@link LoadReportClient}s to do that.
import java.util.Map;
   */
  private Map<String, ?> defaultBootstrapOverride() {
        ControlPlaneRule.buildClientListener("test-server"));

    // finish.
    directpathPa.setLdsConfig(ControlPlaneRule.buildServerListener(),
    // corresponding LRS client should be started
    // We use this method just to have a task added to the sync context queue and wait for it to
        HttpConnectionManager.forRdsName(0, "route-config.googleapis.com", ImmutableList.of(

    // away as it is not in the configuration anymore. This change in one control plane (here the
    xdsClient = xdsClientPool.getObject();
import org.mockito.junit.MockitoJUnit;


  }
  }
  public void setUp() throws XdsInitializationException {
      assertThat(entry.getValue().lrsStreamIsNull()).isFalse();
}
import io.grpc.xds.client.LoadReportClient;
            )
        metricRecorder);
        )
  @Rule
  }
                "channel_creds", Collections.singletonList(
    assertThat(captor.getValue().hasValue()).isTrue();
  /**
        "authorities", ImmutableMap.of(
        "node", ImmutableMap.of(
  @After
 *     http://www.apache.org/licenses/LICENSE-2.0

import java.util.Map.Entry;



                    )
    // When the XdsClient is asked to report drop stats for a control plane server, the
import java.util.UUID;
  @Mock

   * in watchers of resources on other control planes.
    trafficdirector.setLdsConfig(ControlPlaneRule.buildServerListener(),
    assertThat(xdsClient.getServerLrsClientMap().size()).isEqualTo(2);
        "xdstp://server-one/envoy.config.listener.v3.Listener/test-server", mockDirectPathWatcher);
    for (Entry<ServerInfo, LoadReportClient> entry : xdsClient.getServerLrsClientMap().entrySet()) {
   * starts {@link LoadReportClient}s to do that.
                "server_uri", "localhost:" + trafficdirector.getServer().getPort(),
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), "test-server", mockWatcher);
    verify(mockDirectPathWatcher, times(1)).onResourceChanged(any());
    // "normal TrafficDirector" one) should not trigger an onResourceDoesNotExist() call on a
          && statusOr.getStatus().getCode() == Status.Code.NOT_FOUND

    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), "test-server", mockWatcher);
   */
/*
 * Copyright 2023 The gRPC Authors
   * only report on the traffic for their own control plane.
  }
                        "channel_creds", Collections.singletonList(
    // When the XdsClient is asked to report locality stats for a control plane server, the
   */
import io.grpc.xds.client.LoadStatsManager2;
    return ImmutableMap.of(
import static org.mockito.Mockito.timeout;
      loadStatManagers.add(entry.getValue().loadStatsManager);
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(),
            "xdstp://server-one/envoy.config.listener.v3.Listener/test-server"));
            "server-two", ImmutableMap.of()
            "", ImmutableMap.of(),
        ),
        new GrpcBootstrapperImpl().bootstrap(defaultBootstrapOverride()),
