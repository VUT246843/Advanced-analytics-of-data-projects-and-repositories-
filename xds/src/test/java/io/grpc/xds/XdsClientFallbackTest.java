  public void connect_then_mainServerDown_fallbackServerUp() throws Exception {
            new GrpcXdsTransportFactory(null),

    fakeClock.forwardTime(15000, TimeUnit.MILLISECONDS); // Does not exist timer
    InOrder inOrder = inOrder(ldsWatcher, rdsWatcher, rdsWatcher2, rdsWatcher3);
            MessagePrinter.INSTANCE,
      mock(XdsClient.ResourceWatcher.class, delegatesTo(raalCdsWatcher));
    XdsTransportFactory xdsTransportFactory = new XdsTransportFactory() {
        argThat(statusOr -> !statusOr.hasValue()));
    // even after an error, a valid one will still work
 * Licensed under the Apache License, Version 2.0 (the "License");
  private static final String DUMMY_TARGET = "TEST_TARGET";
    verify(cdsWatcher, timeout(5000)).onResourceChanged(argThat(StatusOr::hasValue));
  private static final String FALLBACK_EDS_NAME = "fallback-" + EDS_NAME;
    assertThat(statusOr.hasValue()).isTrue();
import org.junit.runner.RunWith;
    mainXdsServer.restartXdsServer();
  public void both_down_restart_main() {
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), MAIN_SERVER, ldsWatcher);
  @Test

  @Mock
  }
      xdsClient = xdsClientPool.returnObject(xdsClient);
    String validUri = "localhost:" + mainXdsServer.getServer().getPort();
    // Asking for something not in cache should force a fallback
        StatusOr.fromValue(XdsListenerResource.LdsUpdate.forApiListener(
                ),
    assertThat(statusOr.getValue()).isEqualTo(
        return entry.getKey();
    verify(ldsWatcher, never()).onResourceChanged(argThat(StatusOr::hasValue));
    if (mainXdsServer == null) {
        StatusOr.fromValue(XdsListenerResource.LdsUpdate.forApiListener(
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();

  @Test
    verify(rdsWatcher, timeout(5000)).onResourceChanged(rdsUpdateCaptor.capture());


    xdsClient.watchXdsResource(XdsListenerResource.getInstance(),

import java.util.Arrays;
          log.log(Level.FINE, "LDS ambient error: " + error.getDescription());
        public void onAmbientError(Status error) {
            xdsClientMetricReporter);
    // Watch a new resource; should now come from the main server.
    SharedXdsClientPoolProvider clientPoolProvider = new SharedXdsClientPoolProvider();
    assertThat(cdsUpdateCaptor2.getValue().getStatus().isOk()).isTrue();
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), MAIN_SERVER, ldsWatcher2);
        argThat(statusOr -> statusOr.hasValue() && statusOr.getValue().equals(
    controlPlane.setRdsConfig(rdsName,
        argThat(statusOr -> !statusOr.hasValue()));

  public void testGoodUrlFollowedByBadUrl() {

      new XdsClient.ResourceWatcher<LdsUpdate>() {
    verify(ldsWatcher, timeout(5000)).onResourceChanged(
    String garbageUri = "some. garbage";
    xdsClient.watchXdsResource(XdsRouteConfigureResource.getInstance(), RDS_NAME, rdsWatcher2);
import static org.mockito.ArgumentMatchers.argThat;
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), MAIN_SERVER, ldsWatcher);
    fallbackServer.restartXdsServer();
        argThat(statusOr -> !statusOr.hasValue()));
        XdsListenerResource.LdsUpdate.forApiListener(FALLBACK_HTTP_CONNECTION_MANAGER)));
  private boolean originalEnableXdsFallback;
          new Filter.NamedFilterConfig("terminal-filter", RouterFilter.ROUTER_CONFIG)));
    xdsClient = xdsClientPool.getObject();
  }
      @Override
    assertThat(getLrsServerInfo("localhost:" + mainXdsServer.getServer().getPort())).isNotNull();
  private Map<String, ?> defaultBootstrapOverride() {
import io.grpc.xds.XdsListenerResource.LdsUpdate;
  private static void setAdsConfig(ControlPlaneRule controlPlane, String serverName) {
import io.grpc.xds.XdsClusterResource.CdsUpdate;
            MAIN_HTTP_CONNECTION_MANAGER)));
    verify(ldsWatcher2, timeout(5000)).onResourceChanged(StatusOr.fromValue(
    String edsName = isMainServer ? EDS_NAME : FALLBACK_EDS_NAME;
          if (update.hasValue()) {
            "cluster", CLUSTER_NAME),

                     ? RDS_NAME
            new ExponentialBackoffPolicy.Provider(),
  private ArgumentCaptor<StatusOr<LdsUpdate>> ldsUpdateCaptor;
  public void mainServerDown_fallbackServerUp() {
    }
    xdsClient = xdsClientPool.getObject();
  public ControlPlaneRule fallbackServer =
  private ObjectPool<XdsClient> xdsClientPool;
            Grpc.newChannelBuilder(serverInfo.target(), channelCredentials)
import io.grpc.Status;


      // FakeClock is not thread-safe, and the retry scheduling is concurrent to this test thread
  @Mock


  private XdsClient.ResourceWatcher<XdsRouteConfigureResource.RdsUpdate> rdsWatcher3;
        public void onResourceChanged(StatusOr<LdsUpdate> update) {
      new XdsClient.ResourceWatcher<CdsUpdate>() {
    verify(ldsWatcher, never()).onResourceChanged(StatusOr.fromValue(
                "server_features", Collections.singletonList("xds_v3")
import io.grpc.xds.client.XdsClientMetricReporter;
            MessagePrinter.INSTANCE,
    mainXdsServer.restartXdsServer();
    String validUri = "localhost:" + mainXdsServer.getServer().getPort();
import static com.google.common.truth.Truth.assertThat;
}
    // Make sure that rdsWatcher wasn't called again
  private static final String MAIN_SERVER = "main-server";
    return ImmutableMap.of(
      Integer count = me.getValue();
            new ExponentialBackoffPolicy.Provider(),

        LdsUpdate.forApiListener(MAIN_HTTP_CONNECTION_MANAGER));

  private static final String EDS_NAME = "eds-service-0";
    mainXdsServer.getServer().shutdownNow();
    fallbackServer.restartXdsServer();
  public void useBadAuthority() {
            "id", UUID.randomUUID().toString(),
    xdsClient.watchXdsResource(
    XdsClientImpl client =

    controlPlane.setCdsConfig(clusterName, ControlPlaneRule.buildCluster(clusterName, edsName));
            MAIN_HTTP_CONNECTION_MANAGER)));
    fallbackServer.getServer().shutdownNow();
  }
  private static final String CLUSTER_NAME = "cluster0";
    verifyNoSubscribers(fallbackServer);
    xdsClient.watchXdsResource(XdsClusterResource.getInstance(), FALLBACK_CLUSTER_NAME, cdsWatcher);
            log.log(Level.FINE, "CDS update: " + update.getValue());
      }
            FALLBACK_HTTP_CONNECTION_MANAGER)));
    }
      };

        XdsRouteConfigureResource.getInstance(), RDS_NAME, rdsWatcher2);
    mainXdsServer.restartXdsServer();

import static com.google.common.truth.Truth.assertWithMessage;
import io.grpc.xds.client.XdsTransportFactory;
      );
  public void setUp() throws XdsInitializationException {
            xdsClientMetricReporter);
import io.grpc.internal.ExponentialBackoffPolicy;
import io.grpc.MetricRecorder;
    verify(ldsWatcher, timeout(5000)).onResourceChanged(ldsUpdateCaptor.capture());
        ControlPlaneRule.buildClientListener(MAIN_SERVER, rdsName));
          new Filter.NamedFilterConfig("terminal-filter", RouterFilter.ROUTER_CONFIG)));
  private final MetricRecorder metricRecorder = new MetricRecorder() {};
      public XdsTransport create(Bootstrapper.ServerInfo serverInfo) {
    inOrder.verify(cdsWatcher2, timeout(5000)).onResourceChanged(cdsUpdateCaptor2.capture());
  }
  public void used_then_mainServerRestart_fallbackServerUp() {
        StatusOr.fromValue(XdsListenerResource.LdsUpdate.forApiListener(
    xdsClient.watchXdsResource(XdsRouteConfigureResource.getInstance(), RDS_NAME, rdsWatcher);
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), MAIN_SERVER, ldsWatcher);
    assertThat(statusOr.getValue()).isEqualTo(
  private static final String RDS_NAME = "route-config.googleapis.com";
        CommonBootstrapperTestUtils.createXdsClient(
            xdsClientMetricReporter);
        public void onAmbientError(Status error) {
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), MAIN_SERVER, ldsWatcher);
    xdsClient.watchXdsResource(XdsRouteConfigureResource.getInstance(), RDS_NAME, rdsWatcher);
import org.mockito.junit.MockitoRule;
        }
import org.junit.Before;
  @Captor
import java.net.InetSocketAddress;
  }
    // Sleep for the ADS stream disconnect to be processed and for the retry to fail. Between those
                    ImmutableMap.of("type", "insecure")
    fallbackServer.restartXdsServer();
    verify(rdsWatcher2, timeout(5000)).onResourceChanged(argThat(StatusOr::hasValue));
        argThat(statusOr -> !statusOr.hasValue()));
        XdsRouteConfigureResource.getInstance(), FALLBACK_RDS_NAME, rdsWatcher3);
    for (Map.Entry<String, Integer> me : rule.getService().getSubscriberCounts().entrySet()) {
        public void onResourceChanged(StatusOr<CdsUpdate> update) {
        xdsTransportFactory, fakeClock, new ExponentialBackoffPolicy.Provider(),
  }
  private final XdsClient.ResourceWatcher<XdsListenerResource.LdsUpdate> ldsWatcher =

    verify(ldsWatcher, timeout(5000)).onResourceChanged(
    InOrder inOrder = inOrder(ldsWatcher, rdsWatcher, cdsWatcher, cdsWatcher2);
    return null;
import io.grpc.StatusOr;
  @Test
    String garbageUri = "some. garbage";
    verify(ldsWatcher, never()).onAmbientError(any(Status.class));
    setAdsConfig(fallbackServer, FALLBACK_SERVER);
    inOrder.verify(cdsWatcher, timeout(5000)).onResourceChanged(cdsUpdateCaptor1.capture());
    xdsClient = xdsClientPool.getObject();
    // Setup xdsClient to fail on stream creation
    xdsClient = xdsClientPool.getObject();
    }

import org.mockito.Mockito;
    verify(rdsWatcher3, timeout(5000)).onResourceChanged(argThat(StatusOr::hasValue));
import java.util.Collections;
  @Test
      if (entry.getKey().target().equals(target)) {

        XdsClusterResource.getInstance(), CLUSTER_NAME, cdsWatcher2);
import io.grpc.xds.client.XdsClientImpl;
            MessagePrinter.INSTANCE,
  @Mock
import static org.mockito.Mockito.mock;
    verify(ldsWatcher, timeout(5000)).onResourceChanged(ldsUpdateCaptor.capture());
  private static final String FALLBACK_SERVER = "fallback-server";
  public void fallbackFromBadUrlToGoodOne() {
    ExecutorService executor = Executors.newFixedThreadPool(1);
  @Test
        .onResourceChanged(argThat(statusOr -> !statusOr.hasValue()));
    for (int i = 0; i < 5; i++) {

    inOrder.verify(ldsWatcher, timeout(5000)).onResourceChanged(
    CommonBootstrapperTestUtils.setEnableXdsFallback(originalEnableXdsFallback);

    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), MAIN_SERVER, ldsWatcher);

            fakeClock,
    log.log(Level.FINE,
        DUMMY_TARGET,
        return new GrpcXdsTransportFactory.GrpcXdsTransport(
    assertThat(ldsUpdateCaptor.getValue().hasValue()).isTrue();
    XdsClientImpl client =
        String.format("Set ADS config for %s with address %s", serverName, edsInetSocketAddress));
        new GrpcBootstrapperImpl().bootstrap(defaultBootstrapOverride()),
    verify(ldsWatcher, never()).onResourceChanged(StatusOr.fromValue(
    inOrder.verify(rdsWatcher, timeout(5000)).onResourceChanged(rdsUpdateCaptor.capture());
        StatusOr.fromValue(XdsListenerResource.LdsUpdate.forApiListener(
            new ExponentialBackoffPolicy.Provider(),
      throw new XdsInitializationException("Failed to create ControlPlaneRule for main TD server");
  public ControlPlaneRule mainXdsServer =
import org.junit.Rule;
        .onResourceChanged(argThat(statusOr -> !statusOr.hasValue()));
 * You may obtain a copy of the License at
  @Test
    verify(ldsWatcher, timeout(5000)).onResourceChanged(
    verify(ldsWatcher, timeout(5000)).onResourceChanged(
            Arrays.asList(garbageUri, validUri),

    verify(rdsWatcher2, timeout(5000).atLeastOnce())
    inOrder.verify(rdsWatcher3, timeout(5000)).onResourceChanged(
  }
    assertThat(statusOr.getStatus().getDescription()).contains(garbageUri2);

  @Rule(order = 1)
    xdsClient = xdsClientPool.getObject();
    // Watch another resource, also from the fallback server.
  private static final String FALLBACK_RDS_NAME = "fallback-" + RDS_NAME;
    inOrder.verify(ldsWatcher, timeout(5000)).onResourceChanged(
    xdsClient.watchXdsResource(
      HttpConnectionManager.forRdsName(0, RDS_NAME, ImmutableList.of(
  private ArgumentCaptor<StatusOr<RdsUpdate>> rdsUpdateCaptor;
    verify(ldsWatcher2, timeout(5000)).onResourceChanged(StatusOr.fromValue(
        .onResourceChanged(ldsUpdateCaptor.capture());

    verify(ldsWatcher, timeout(5000)).onResourceChanged(
  @Mock
  @Mock
                "channel_creds", Collections.singletonList(
    // Shouldn't do fallback since all watchers are loaded
            fakeClock,
        .get("type.googleapis.com/envoy.config.listener.v3.Listener")).isEqualTo(1);
import org.mockito.ArgumentCaptor;
      assertWithMessage("Type with non-zero subscribers is: %s", type)
        : xdsClient.getServerLrsClientMap().entrySet()) {
  @SuppressWarnings("unchecked")
public class XdsClientFallbackTest {
  public void connect_then_mainServerRestart_fallbackServerdown() {
  private final XdsClient.ResourceWatcher<CdsUpdate> cdsWatcher =
 *
      String type = me.getKey();
                    ImmutableMap.of("type", "insecure")
            log.log(Level.FINE, "LDS update: " + update.getValue());
    verify(rdsWatcher, times(1)).onResourceChanged(any());
    verify(cdsWatcher2, timeout(5000)).onResourceChanged(
        new GrpcBootstrapperImpl().bootstrap(defaultBootstrapOverride()),
    controlPlane.setLdsConfig(ControlPlaneRule.buildServerListener(),
    String clusterName = isMainServer ? CLUSTER_NAME : FALLBACK_CLUSTER_NAME;
 * Unless required by applicable law or agreed to in writing, software
    verify(rdsWatcher, timeout(5000)).onResourceChanged(argThat(StatusOr::hasValue));
        XdsRouteConfigureResource.getInstance(), RDS_NAME, rdsWatcher);
import static org.mockito.Mockito.never;
    verify(ldsWatcher, times(1)).onResourceChanged(any());

    client.watchXdsResource(XdsListenerResource.getInstance(), MAIN_SERVER, ldsWatcher);
    verify(ldsWatcher2, timeout(5000)).onResourceChanged(ldsUpdateCaptor.capture());
    verify(ldsWatcher, never()).onAmbientError(any());
    fakeClock.forwardTime(20, TimeUnit.SECONDS);
    @SuppressWarnings("unchecked")
  @Mock



            )

  private XdsClient xdsClient;

import io.grpc.xds.client.LoadReportClient;
    mainXdsServer.restartXdsServer();
import static org.mockito.Mockito.timeout;
        }

    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), MAIN_SERVER, ldsWatcher);
            Arrays.asList(validUri, garbageUri),
    @SuppressWarnings("unchecked")
    assertThat(ldsUpdateCaptor.getValue().getValue()).isEqualTo(
              .executor(executor)
        XdsListenerResource.LdsUpdate.forApiListener(MAIN_HTTP_CONNECTION_MANAGER));
    assertThat(cdsUpdateCaptor1.getValue().getStatus().isOk()).isTrue();
      TimeUnit.SECONDS.sleep(1);
  public void testTwoBadUrl()  {
        @Override
import static org.mockito.Mockito.times;
    fakeClock.forwardTime(20, TimeUnit.SECONDS);
    controlPlane.setEdsConfig(edsName,
        "node", ImmutableMap.of(
    StatusOr<LdsUpdate> statusOr = ldsUpdateCaptor.getValue();
 * distributed under the License is distributed on an "AS IS" BASIS,


  private XdsClient.ResourceWatcher<XdsListenerResource.LdsUpdate> ldsWatcher2;
import static org.mockito.AdditionalAnswers.delegatesTo;
import java.util.UUID;
            ImmutableMap.of(
            log.log(Level.FINE, "LDS resource error: " + update.getStatus().getDescription());
    verify(rdsWatcher2, timeout(5000)).onResourceChanged(argThat(StatusOr::hasValue));
    xdsClient.watchXdsResource(XdsRouteConfigureResource.getInstance(),
    client.shutdown();
    verify(cdsWatcher, timeout(5000)).onResourceChanged(any());
  @Test
import io.grpc.xds.client.XdsClient;
         "xds_servers", ImmutableList.of(

        argThat(statusOr -> statusOr.hasValue() && statusOr.getValue().equals(

import io.grpc.xds.client.XdsInitializationException;
            log.log(Level.FINE, "CDS resource error: " + update.getStatus().getDescription());
    verify(ldsWatcher, timeout(5000).atLeastOnce())
    xdsClientPool = clientPoolProvider.getOrCreate(
  }


        }
    executor.shutdown();
    inOrder.verify(rdsWatcher, timeout(5000)).onResourceChanged(
    ArgumentCaptor<StatusOr<CdsUpdate>> cdsUpdateCaptor1 = ArgumentCaptor.forClass(StatusOr.class);
                "server_uri", "localhost:" + fallbackServer.getServer().getPort(),
      mock(XdsClient.ResourceWatcher.class, delegatesTo(raalLdsWatcher));
    ArgumentCaptor<StatusOr<RdsUpdate>> rdsUpdateCaptor = ArgumentCaptor.forClass(StatusOr.class);
    fallbackServer.restartXdsServer();
  @After
 * See the License for the specific language governing permissions and
    InetSocketAddress edsInetSocketAddress =
        @Override

  }

        StatusOr.fromValue(LdsUpdate.forApiListener(MAIN_HTTP_CONNECTION_MANAGER)));
  }
import org.junit.runners.JUnit4;
    // Should just get from cache
import org.junit.After;
import io.grpc.xds.XdsRouteConfigureResource.RdsUpdate;

          } else {
    String garbageUri2 = "other garbage";

  @SuppressWarnings("unchecked")

            new GrpcXdsTransportFactory(null),
    xdsClient.watchXdsResource(XdsClusterResource.getInstance(), CLUSTER_NAME, cdsWatcher2);
            XdsListenerResource.LdsUpdate.forApiListener(MAIN_HTTP_CONNECTION_MANAGER))));
  private static void verifyNoSubscribers(ControlPlaneRule rule) {
import io.grpc.Grpc;
    }
    xdsClient.watchXdsResource(
    // Note: This is not an inOrder verification because the timing of the switchover

import org.mockito.Captor;


        @Override
 *
 * Copyright 2024 The gRPC Authors
import java.util.concurrent.Executors;
    client.watchXdsResource(XdsListenerResource.getInstance(), MAIN_SERVER, ldsWatcher);
import io.grpc.internal.FakeClock;
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), MAIN_SERVER, ldsWatcher);

    assertThat(fallbackServer.getService().getSubscriberCounts()

        metricRecorder);
    StatusOr<LdsUpdate> statusOr = ldsUpdateCaptor.getValue();
    xdsClient.watchXdsResource(XdsListenerResource.getInstance(), MAIN_SERVER, ldsWatcher2);
            DataPlaneRule.ENDPOINT_HOST_NAME, edsInetSocketAddress.getPort(), edsName));
        XdsListenerResource.LdsUpdate.forApiListener(FALLBACK_HTTP_CONNECTION_MANAGER)));
      }
        XdsListenerResource.LdsUpdate.forApiListener(MAIN_HTTP_CONNECTION_MANAGER));
    // can vary. We just need to verify it happens.
  @Test
    ArgumentCaptor<StatusOr<CdsUpdate>> cdsUpdateCaptor2 = ArgumentCaptor.forClass(StatusOr.class);
import org.junit.Test;
  private XdsClient.ResourceWatcher<XdsRouteConfigureResource.RdsUpdate> rdsWatcher2;
    // Test that resource defined in main but not fallback is handled correctly

          // Logic from the old onError method for transient errors.

    assertThat(rdsUpdateCaptor.getValue().hasValue()).isTrue();
  @Captor
    mainXdsServer.restartXdsServer();
    originalEnableXdsFallback = CommonBootstrapperTestUtils.setEnableXdsFallback(true);

    client.shutdown();
import java.util.logging.Level;
        .get("type.googleapis.com/envoy.config.listener.v3.Listener")).isEqualTo(1);
        badPrefix + "route-config3.googleapis.bad", rdsWatcher3);
        badPrefix + "route-config.googleapis.bad", rdsWatcher);
            Arrays.asList(garbageUri1, garbageUri2),
    verify(cdsWatcher, timeout(5000)).onResourceChanged(
        argThat(statusOr -> !statusOr.hasValue()
            ),
    verifyNoSubscribers(mainXdsServer);
  private XdsClient.ResourceWatcher<XdsRouteConfigureResource.RdsUpdate> rdsWatcher;
            fakeClock,
                "server_features", Collections.singletonList("xds_v3")


 *
        ChannelCredentials channelCredentials =
    StatusOr<LdsUpdate> statusOr = ldsUpdateCaptor.getValue();
import org.mockito.InOrder;
    client.watchXdsResource(XdsListenerResource.getInstance(), MAIN_SERVER, ldsWatcher);

                ),
  }
    xdsClient = xdsClientPool.getObject();
    verify(cdsWatcher2, never()).onResourceChanged(

    if (xdsClient != null) {
      };
    fallbackServer.getServer().shutdownNow();
  @Test
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        argThat(statusOr -> !statusOr.hasValue()
    mainXdsServer.getServer().shutdownNow();

  private Bootstrapper.ServerInfo getLrsServerInfo(String target) {
    // xdsClient should succeed in stream creation as it doesn't need to use the bad url

    // Setup xdsClient to fail on stream creation
    assertThat(statusOr.hasValue()).isTrue();
        (InetSocketAddress) controlPlane.getServer().getListenSockets().get(0);

    xdsClient.watchXdsResource(
  @Rule(order = 0)
            && statusOr.getStatus().getDescription().contains(CLUSTER_NAME)));
 * you may not use this file except in compliance with the License.
    verify(rdsWatcher, never()).onResourceChanged(argThat(StatusOr::hasValue));
    mainXdsServer.restartXdsServer();
    log.log(Level.FINE, "Fallback port = " + fallbackServer.getServer().getPort());
    xdsClient.watchXdsResource(XdsRouteConfigureResource.getInstance(),

import java.util.Map;
    verify(ldsWatcher, Mockito.timeout(5000).atLeastOnce())


    verify(ldsWatcher, never()).onResourceChanged(argThat(StatusOr::hasValue));
  private XdsClient.ResourceWatcher<CdsUpdate> cdsWatcher2;
  @Test
import static org.mockito.Mockito.verify;
    String garbageUri1 = "some. garbage";
  private final FakeClock fakeClock = new FakeClock();
    xdsClient.watchXdsResource(XdsClusterResource.getInstance(), CLUSTER_NAME, cdsWatcher);
    @SuppressWarnings("unchecked")
        ),
  public void cleanUp() {

      executor.submit(() -> fakeClock.forwardTime(1000, TimeUnit.MILLISECONDS)).get();
          }
  private static final Logger log = Logger.getLogger(XdsClientFallbackTest.class.getName());
    setAdsConfig(mainXdsServer, MAIN_SERVER);
    xdsClient = xdsClientPool.getObject();
  }

  @Before

              .build());
          } else {
/*
        CommonBootstrapperTestUtils.createXdsClient(
                "server_uri", "localhost:" + mainXdsServer.getServer().getPort(),
    for (Map.Entry<Bootstrapper.ServerInfo, LoadReportClient> entry
        @Override
    mainXdsServer.getServer().shutdownNow();
            LdsUpdate.forApiListener(MAIN_HTTP_CONNECTION_MANAGER))));
    xdsClient.watchXdsResource(XdsRouteConfigureResource.getInstance(),
import java.util.concurrent.TimeUnit;
    xdsClient.shutdown();
  private final XdsClient.ResourceWatcher<XdsListenerResource.LdsUpdate> raalLdsWatcher =
  private static final HttpConnectionManager FALLBACK_HTTP_CONNECTION_MANAGER =
 */
    mainXdsServer.restartXdsServer();
        argThat(statusOr -> statusOr.hasValue()));
        }
    verify(ldsWatcher, timeout(5000)).onResourceChanged(
            && statusOr.getStatus().getCode() == Status.Code.NOT_FOUND));
        XdsListenerResource.LdsUpdate.forApiListener(MAIN_HTTP_CONNECTION_MANAGER)));
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.concurrent.ExecutorService;
    // The existing ldsWatcher should receive a new update from the main server.
  private final XdsClient.ResourceWatcher<CdsUpdate> raalCdsWatcher =
            FALLBACK_HTTP_CONNECTION_MANAGER)));

    String badPrefix = "xdstp://authority.xds.bad/envoy.config.listener.v3.Listener/";
    String rdsName = isMainServer

    boolean isMainServer = serverName.equals(MAIN_SERVER);
    XdsClientImpl client =
import io.grpc.xds.client.Bootstrapper;
  // This is basically a control test to make sure everything is set up correctly.
                "channel_creds", Collections.singletonList(
 * limitations under the License.
        MessagePrinter.INSTANCE, xdsClientMetricReporter);
  private static final String FALLBACK_CLUSTER_NAME = "fallback-" + CLUSTER_NAME;
    verify(ldsWatcher, timeout(16000)).onResourceChanged(
        ControlPlaneRule.buildClusterLoadAssignment(edsInetSocketAddress.getHostName(),
  private static final HttpConnectionManager MAIN_HTTP_CONNECTION_MANAGER =
        badPrefix + "listener.googleapis.com", ldsWatcher);
        StatusOr.fromValue(LdsUpdate.forApiListener(MAIN_HTTP_CONNECTION_MANAGER)));

        badPrefix + "route-config2.googleapis.bad", rdsWatcher2);

            && statusOr.getStatus().getCode() == Status.Code.NOT_FOUND
    }
    xdsClient.watchXdsResource(XdsClusterResource.getInstance(), FALLBACK_CLUSTER_NAME, cdsWatcher);
import io.grpc.ChannelCredentials;

        XdsListenerResource.LdsUpdate.forApiListener(FALLBACK_HTTP_CONNECTION_MANAGER)));
    // two sleeps we need the fakeClock to progress by 1 second to restart the ADS stream.

      new ControlPlaneRule().setServerHostName(MAIN_SERVER);
        XdsListenerResource.LdsUpdate.forApiListener(FALLBACK_HTTP_CONNECTION_MANAGER)));

@RunWith(JUnit4.class)
    assertThat(getLrsServerInfo("localhost:" + fallbackServer.getServer().getPort())).isNull();
    assertThat(rdsUpdateCaptor.getValue().getStatus().isOk()).isTrue();
        CommonBootstrapperTestUtils.createXdsClient(
    verify(ldsWatcher, timeout(5000)).onResourceChanged(StatusOr.fromValue(
import org.mockito.Mock;
        "fallback-policy", "fallback"
    verify(rdsWatcher, timeout(5000)).onResourceChanged(argThat(StatusOr::hasValue));
    assertThat(statusOr.hasValue()).isFalse();
                     : FALLBACK_RDS_NAME;
          if (update.hasValue()) {

    };

package io.grpc.xds;
    // Initial resource fetch from the main server
import org.mockito.junit.MockitoJUnit;
            ImmutableMap.of(
            (ChannelCredentials) serverInfo.implSpecificConfig();
    assertThat(getLrsServerInfo("localhost:" + fallbackServer.getServer().getPort())).isNull();
          log.log(Level.FINE, "CDS ambient error: " + error.getDescription());
        XdsTestUtils.buildRouteConfiguration(MAIN_SERVER, rdsName, clusterName));
    verify(ldsWatcher, timeout(5000).atLeastOnce()).onResourceChanged(

            new GrpcXdsTransportFactory(null),

  }
  }
  // This test takes a long time because of the 16 sec timeout for non-existent resource
    assertThat(mainXdsServer.getService().getSubscriberCounts()
    mainXdsServer.getServer().shutdownNow();
          .that(count).isEqualTo(0);
            LdsUpdate.forApiListener(MAIN_HTTP_CONNECTION_MANAGER))));
    xdsClient.watchXdsResource(XdsRouteConfigureResource.getInstance(), RDS_NAME, rdsWatcher);

    mainXdsServer.getServer().shutdownNow();
import io.grpc.xds.client.CommonBootstrapperTestUtils;
  private XdsClientMetricReporter xdsClientMetricReporter;
    verifyNoSubscribers(fallbackServer);
  }
      HttpConnectionManager.forRdsName(0, FALLBACK_RDS_NAME, ImmutableList.of(
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
    XdsClientImpl xdsClient = CommonBootstrapperTestUtils.createXdsClient(
import static org.mockito.ArgumentMatchers.any;

  }


  public void mainDown_fallbackUp_restart_main() {
import static org.mockito.Mockito.inOrder;
    xdsClient.watchXdsResource(XdsClusterResource.getInstance(), CLUSTER_NAME, cdsWatcher);
      new ControlPlaneRule().setServerHostName(MAIN_SERVER);
          }
    client.shutdown();
import io.grpc.internal.ObjectPool;
  @Test
  public void everything_okay() {
    inOrder.verify(rdsWatcher2, timeout(5000)).onResourceChanged(


        argThat(statusOr -> statusOr.hasValue() && statusOr.getValue().equals(
import java.util.logging.Logger;
