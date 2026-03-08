        .directExecutor()
import org.junit.runners.JUnit4;
  private final NameResolverRegistry nameResolverRegistry = new NameResolverRegistry();
    Cluster rootCluster =
          ENDPOINT_HOSTNAME, ENDPOINT_PORT);
    xdsDependencyManager.start(xdsConfigWatcher);
              .setEndpoint(Endpoint.newBuilder()
 */
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS,
    inOrder.verify(xdsConfigWatcher).onUpdate(xdsUpdateCaptor.capture());

    assertThat(edsForB.clusterName).isEqualTo(edsName);

        XdsTestUtils.buildAggCluster("clusterA1", Arrays.asList("clusterA11", "clusterA12"));
    clusterMap.put("clusterB", clusterB);
    verify(xdsConfigWatcher).onUpdate(xdsUpdateCaptor.capture());
      .setNameResolverRegistry(nameResolverRegistry)
  }
    // Setup initial config A -> A1 -> (A11, A12)
import io.grpc.xds.client.XdsClient.ResourceMetadata;
import io.envoyproxy.envoy.config.endpoint.v3.LbEndpoint;
    InOrder inOrder = Mockito.inOrder(xdsConfigWatcher);


import io.grpc.internal.FakeClock;
    assertThat(xdsUpdateCaptor.getValue().getValue().getClusters().keySet())
    xdsDependencyManager.start(xdsConfigWatcher);
        "wrong-virtual-host", XdsTestUtils.RDS_NAME, XdsTestUtils.CLUSTER_NAME);
        .isEqualTo("Could not find dns name resolver");
    assertThat(lastConfigClusters).hasSize(childNames.size() + 1);
        testWatcher.lastConfig.getClusters();
    XdsTestUtils.setAdsConfig(controlPlaneService, serverName, "RDS", "CDS", "EDS",
  @After
      xdsDependencyManager.shutdown();
    inOrder.verify(xdsConfigWatcher).onUpdate(argThat(nameMatcher));
  @Test
    Cluster clusterA1 =
  private final AtomicBoolean lrsEnded = new AtomicBoolean(true);
        XdsTestUtils.buildAggCluster("clusterA", Arrays.asList("clusterA1", "clusterAB1"));

        .isTrue();
  private static class TestWatcher implements XdsDependencyManager.XdsConfigWatcher {
    verify(xdsConfigWatcher).onUpdate(
    assertThat(xdsDependencyManager.buildUpdate().getValue()).isEqualTo(initialConfig);
    xdsDependencyManager.start(xdsConfigWatcher);

    inOrder.verify(xdsConfigWatcher).onUpdate(StatusOr.fromValue(defaultXdsConfig));
    private final List<String> expectedNames;
    FakeSocketAddress fakeAddress = new FakeSocketAddress();
        "EDS",
    inOrder.verify(xdsConfigWatcher).onUpdate(StatusOr.fromValue(defaultXdsConfig));
    }
          XdsRouteConfigureResource.getInstance(), serverName, resourceWatcher);
      .setDefaultPort(8080)

        ENDPOINT_HOSTNAME + "2", ENDPOINT_PORT + 2);



    String edsName = "sharedEds";
    }

    Closeable subscription1 = xdsDependencyManager.subscribeToCluster(rootName1);
    defaultXdsConfig = XdsTestUtils.getDefaultXdsConfig(serverName);
    assertThat(xdsDependencyManager.buildUpdate().getValue()).isEqualTo(initialConfig);
  public final MockitoRule mocks = MockitoJUnit.rule();

                1, 0, ImmutableMap.of())),
  public static final String CLUSTER_TYPE_NAME = XdsClusterResource.getInstance().typeName();
import io.grpc.EquivalentAddressGroup;
import static org.mockito.Mockito.times;
      log.fine("Config update: " + update);
    private void verifyStats(int updt, int err) {
import org.junit.After;
    XdsTestUtils.setAdsConfig(controlPlaneService, serverName, "RDS", "CDS", "EDS",
          XdsListenerResource.getInstance(), serverName, resourceWatcher);
import io.envoyproxy.envoy.config.cluster.v3.Cluster;
        MoreExecutors.directExecutor());
    verify(resourceWatcher).onResourceChanged(argThat(StatusOr::hasValue));
    verify(xdsConfigWatcher).onUpdate(any());
    }
    assertThat(xdsUpdateCaptor.getValue().getValue().getClusters().keySet())
        .setLoadAssignment(ClusterLoadAssignment.newBuilder()
    clusterMap.put("clusterA", clusterA);
    assertThat(status.getDescription()).contains(rootName1);
 *
    xdsDependencyManager.start(xdsConfigWatcher);

        ENDPOINT_HOSTNAME, ENDPOINT_PORT);

         AB1 has shared EDS Clusters A11 && AB11
  @Test
        argThat(StatusOrMatcher.hasStatus(statusHasCode(Status.Code.UNAVAILABLE)
  @Test
import java.util.Collections;

        .contains("Failed to find virtual host matching hostname: " + serverName);

  public void testCorruptLds() {
        XdsTestUtils.buildRouteConfiguration(serverName, XdsTestUtils.RDS_NAME, rootName);

    fakeClock.forwardTime(16, TimeUnit.SECONDS);
    XdsTestUtils.setAdsConfig(controlPlaneService, serverName, "RDS", "CDS", "EDS",
    XdsTestUtils.setAdsConfig(controlPlaneService, serverName, "RDS", "CDS", "EDS",
      }
     * Configure Xds server with the following cluster tree and point RDS to root:
        resourceWatcher,

  public void testMissingLds() {
    ClusterLoadAssignment clusterLoadAssignment = ControlPlaneRule.buildClusterLoadAssignment(
    assertThat(testWatcher.lastConfig).isEqualTo(defaultXdsConfig);
import org.junit.Before;
  @Test
    }
      // Shutdown before any updates. This will unsubscribe from XdsClient, but only after this
      XdsTestUtils.setAdsConfig(controlPlaneService, serverName, "RDS", "CDS", "EDS",

 * Licensed under the Apache License, Version 2.0 (the "License");
    XdsDependencyManager.enableLogicalDns = true;
    inOrder.verify(xdsConfigWatcher).onUpdate(StatusOr.fromValue(defaultXdsConfig));
    XdsConfig initialConfig = xdsUpdateCaptor.getValue().getValue();
    verify(xdsConfigWatcher).onUpdate(StatusOr.fromValue(defaultXdsConfig));
    clusterMap.put("root", rootCluster);
    // Verify that the config is updated as expected
    // Orphan the cycle and it is discarded
    xdsClient.watchXdsResource(
        resourceWatcher,
    XdsConfig config = xdsUpdateCaptor.getValue().getValue();
          ENDPOINT_HOSTNAME, ENDPOINT_PORT);

    }
    clusterMap.put("clusterA", clusterA);
    });
    Listener serverListener =
    Map<String, Message> edsMap = new HashMap<>();
    builder = ImmutableSet.builder();
import static io.grpc.xds.XdsTestControlPlaneService.ADS_TYPE_URL_CDS;

    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS,
  public void testMultipleParentsInCdsTree() throws IOException {
        .isEqualTo(Status.Code.UNAVAILABLE);
    controlPlaneService.setXdsConfig(

  @Test
import io.grpc.inprocess.InProcessChannelBuilder;
        "dns:///dns.example.com:1111", fakeAddress));
import io.envoyproxy.envoy.config.core.v3.Address;
  public void testChangeRdsName_FromLds_complexTree() {
      assertThat(childResource.clusterType()).isEqualTo(EDS);
    StatusOr<EdsUpdate> endpointOr = ((XdsClusterConfig.EndpointConfig) clusterChild).getEndpoint();
    public void onUpdate(StatusOr<XdsConfig> update) {
    // Start the actual test
        mock(XdsClient.ResourceWatcher.class);
    List<String> childNames = Arrays.asList("clusterC", "clusterB", "clusterA");

    Map<String, Message> clusterMap = new HashMap<>();
 *
      String edsName = XdsTestUtils.EDS_NAME + i;
    verify(xdsConfigWatcher).onUpdate(xdsUpdateCaptor.capture());
        return false;
    return endpoint;
  }
    Closeable rootSub = xdsDependencyManager.subscribeToCluster("root");

  }
    assertThat(lrsEnded.get()).isTrue();
                Arrays.asList(Endpoints.LbEndpoint.create(
        XdsTestUtils.buildAggCluster("clusterA", Arrays.asList("clusterA2"));
    Cluster clusterB =
                    .setAddress("dns.example.com")
    }
    if (xdsDependencyManager != null) {
  private Listener buildInlineClientListener(String rdsName, String clusterName) {
        config.getClusters().get(CLUSTER_NAME).getValue().getChildren();
 *     http://www.apache.org/licenses/LICENSE-2.0


    verify(xdsConfigWatcher).onUpdate(xdsUpdateCaptor.capture());
    Cluster clusterB =
  @Test
    testWatcher.verifyStats(3, 0);
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_LDS, ImmutableMap.of(serverName, serverListener));
      verify(resourceWatcher, times(2)).onResourceChanged(argThat(StatusOr::hasValue));
  }
      verify(resourceWatcher, times(2)).onResourceChanged(argThat(StatusOr::hasValue));
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_LDS,
    XdsClient.ResourceWatcher<XdsListenerResource.LdsUpdate> resourceWatcher =
import org.mockito.Captor;
        "root", "clusterA", "clusterA2", "clusterA21", "clusterA22"));
    assertThat(xdsUpdateCaptor.getValue().getValue().getClusters().keySet())
        XdsTestUtils.buildRouteConfiguration(serverName, XdsTestUtils.RDS_NAME, "clusterA");
    public boolean matches(StatusOr<XdsConfig> update) {
    String newRdsName = "newRdsName1";
        ImmutableMap.of(
    clusterLoadAssignment = ControlPlaneRule.buildClusterLoadAssignment(
    inOrder.verify(xdsConfigWatcher).onUpdate(StatusOr.fromValue(defaultXdsConfig));
        .isEqualTo(expectedClusters2);
    RouteConfiguration newRouteConfig =
        XdsTestUtils.buildAggCluster("clusterAB1", Arrays.asList("clusterA11", "clusterAB11"));
      assertThat(lastConfigClusters).containsKey(childName);
    assertThat(config.getClusters().get("clusterA").getStatus().getDescription()).contains("cycle");
import io.grpc.internal.testing.FakeNameResolverProvider;
  }
        .containsExactly("root", "clusterA", "clusterB");
import org.mockito.ArgumentCaptor;
        ADS_TYPE_URL_RDS, ImmutableMap.of(XdsTestUtils.RDS_NAME, routeConfig));
    assertThat(config.getVirtualHost().name()).isEqualTo(newRdsName);
  }
      .setChannelLogger(mock(ChannelLogger.class))

import io.grpc.internal.GrpcUtil;
      return xdsConfig.getClusters().size() == expectedNames.size()
    XdsTestUtils.addEdsClusters(clusterMap, edsMap, "clusterA21", "clusterA22");
  @Test
                  .setSocketAddress(SocketAddress.newBuilder()
        mock(XdsClient.ResourceWatcher.class);
    ImmutableSet.Builder<String> builder = ImmutableSet.builder();
import org.mockito.junit.MockitoJUnit;
    xdsDependencyManager.start(xdsConfigWatcher);
import java.util.ArrayDeque;
    Cluster clusterB = ControlPlaneRule.buildCluster("clusterB", edsName);
    Cluster cluster = Cluster.newBuilder()
        .build()
    Closeable clusterAB11Sub = xdsDependencyManager.subscribeToCluster("clusterAB11");
        XdsTestUtils.buildAggCluster("clusterB", Arrays.asList("clusterB1", "clusterAB1"));
    xdsDependencyManager.start(xdsConfigWatcher);
      // Runnable returns
        ImmutableMap.of(CLUSTER_NAME, cluster));

    xdsDependencyManager.shutdown();
    });
        .build();
    assertThat(clusterChild).isInstanceOf(XdsClusterConfig.EndpointConfig.class);
    testWatcher.verifyStats(2, 0);
     */
      }
      }

            .andDescriptionContains(rdsName))));
        "RDS",
        ImmutableMap.of(serverName, clientListener));
  }
  private TestWatcher testWatcher;

    assertThat(config.getClusters().get("clusterB").hasValue()).isTrue();
    xdsDependencyManager.start(xdsConfigWatcher);

        .getClusters().get(CLUSTER_NAME).getStatus();



                    .setAddress("dns.example.com")
    inOrder.verify(xdsConfigWatcher).onUpdate(xdsUpdateCaptor.capture());
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, clusterMap);
            statusHasCode(Status.Code.UNAVAILABLE).andDescriptionContains(ldsResourceName))));
    // Start the actual test
    inOrder.verify(xdsConfigWatcher).onUpdate(any());
  public void verify_config_update() {
    // Delete cluster
    List<String> childNames = Arrays.asList("clusterC", "clusterB", "clusterA");


        XdsListenerResource.getInstance(),
        ControlPlaneRule.buildServerListener().toBuilder().setName(serverName).build();
  }

    StatusOr<EdsUpdate> endpoint = ((XdsClusterConfig.EndpointConfig) clusterChild).getEndpoint();
        .forName("control-plane")

        XdsTestUtils.buildAggCluster("root", Arrays.asList("clusterA", "clusterB"));

          Cluster.newBuilder().setName(XdsTestUtils.CLUSTER_NAME).build()));
        XdsTestUtils.buildAggCluster("root", Arrays.asList("clusterA", "clusterB"));
    assertThat(aggConfig.getLeafNames()).isEqualTo(childNames);
    assertThat(returnedClusters.get(0).hasValue()).isTrue();

    String rdsName = "badRdsName";
import io.grpc.xds.client.Locality;
    // Close 1 subscription shouldn't affect the other or RDS subscriptions
    testWatcher.verifyStats(1, 0);
import java.util.Map;
      // Runnable returns

  private static final Logger log = Logger.getLogger(XdsDependencyManagerTest.class.getName());

    // Update with a config that has a virtual host that doesn't match the server name
      } else {
  public void subscribeToClusterAfterShutdown() throws Exception {
import static org.mockito.Mockito.atLeastOnce;
import static io.grpc.xds.XdsTestControlPlaneService.ADS_TYPE_URL_LDS;
import java.util.logging.Logger;
    assertThat(xdsUpdateCaptor.getValue().getStatus().getDescription())

    XdsConfig config = xdsUpdateCaptor.getValue().getValue();


    xdsClient.watchXdsResource(
    edsForA.localityLbEndpointsMap.values().forEach(

  private final SynchronizationContext syncContext =
    clusterMap.put("clusterAB1", clusterAB1);
    syncContext.execute(() -> {
        ADS_TYPE_URL_RDS, ImmutableMap.of(XdsTestUtils.RDS_NAME, newRouteConfig));
    fakeClock.forwardTime(16, TimeUnit.SECONDS);
    });
  public void testChangeRdsName_fromLds() {
  public void testCdsCycleReclaimed() throws Exception {
    assertThat(edsForA).isEqualTo(edsForB);
    StatusOr<XdsClusterConfig> rootC = lastConfigClusters.get(rootName);
  }

    assertThat(clusterChild).isInstanceOf(XdsClusterConfig.EndpointConfig.class);
    Cluster clusterAB1 =
                  .setSocketAddress(SocketAddress.newBuilder()
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_LDS,

    assertThat(initialConfig.getClusters().keySet())
  private final String serverName = "the-service-name";
  }
  public void cdsUpdateAfterShutdown() {

  private final NameResolver.Args nameResolverArgs = NameResolver.Args.newBuilder()

    fakeClock.forwardTime(16, TimeUnit.SECONDS);
    xdsClient.watchXdsResource(

      .setSynchronizationContext(syncContext)
    Cluster clusterA2 =
 * Unless required by applicable law or agreed to in writing, software
    XdsTestUtils.setAdsConfig(controlPlaneService, serverName, "RDS", "CDS", "EDS",
  }
        ENDPOINT_HOSTNAME, ENDPOINT_PORT);
    @Override
        mock(XdsClient.ResourceWatcher.class);
      XdsTestUtils.setAdsConfig(controlPlaneService, serverName, "RDS", "CDS", "EDS2",
        mock(XdsClient.ResourceWatcher.class);

import static io.grpc.xds.XdsTestControlPlaneService.ADS_TYPE_URL_RDS;
  }

    assertThat(endpointOr.getStatus().getDescription())
            .addLbEndpoints(LbEndpoint.newBuilder()

    RouteConfiguration routeConfig = XdsTestUtils.buildRouteConfiguration(
        ADS_TYPE_URL_RDS, ImmutableMap.of(XdsTestUtils.RDS_NAME, routeConfig));
        throw new AssertionError(e);

        .containsExactly("eds_clusterA");
  @Test
          childConfigOr.getValue().getClusterResource();
  }

    assertThat(returnedClusters.get(1).hasValue()).isTrue();
        .build();
    controlPlaneService.setXdsConfig(
    assertThat(endpointOr.getStatus().getCode()).isEqualTo(Status.Code.INTERNAL);
 * Copyright 2024 The gRPC Authors
        ADS_TYPE_URL_RDS, ImmutableMap.of(XdsTestUtils.RDS_NAME, routeConfig));
    edsMap.clear();
    XdsTestUtils.addAggregateToExistingConfig(controlPlaneService, rootName1, childNames);
    xdsDependencyManager.start(xdsConfigWatcher);
import io.grpc.xds.XdsClusterResource.CdsUpdate;
    inOrder.verify(xdsConfigWatcher).onUpdate(xdsUpdateCaptor.capture());
 * You may obtain a copy of the License at

    // Create the maps and Update the config to have 2 clusters that refer to the same EDS resource
      xdsClient, syncContext, serverName, serverName, nameResolverArgs);
}
        builder.add(rootName2).add(CLUSTER_NAME).addAll(childNames2).build();
        XdsTestUtils.buildRouteConfiguration(serverName, XdsTestUtils.RDS_NAME, "clusterA11");
    controlPlaneService.setXdsConfig(

    assertThat(missingCluster.getStatus().getDescription()).contains(childNames.get(2));
    Map<String, Message> clusterMap = new HashMap<>();
    assertThat(watches.get(XdsClusterResource.getInstance()).keySet()).containsExactly("clusterC");
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, clusterMap);
    assertThat(xdsDependencyManager.buildUpdate().getValue()).isEqualTo(initialConfig);
      new SynchronizationContext((t, e) -> {
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_LDS,
    clusterMap.put("clusterA", XdsTestUtils.buildAggCluster("clusterA", Arrays.asList("clusterB")));

  public void tearDown() throws InterruptedException {
        XdsTestUtils.buildAggCluster("root", Arrays.asList("clusterA"));
    Map<XdsResourceType<?>, Map<String, ResourceMetadata>> watches =
    subscription1.close();
  @Rule

      StatusOr<EdsUpdate> endpoint = getEndpoint(childConfigOr);
        xdsClient.getSubscribedResourcesMetadataSnapshot().get();
import java.util.Queue;
      Collections.singletonList("control-plane"),
        .addService(lrsService)
import static io.grpc.xds.XdsTestControlPlaneService.ADS_TYPE_URL_EDS;

    XdsDependencyManager.enableLogicalDns = true;
    edsMap.put(edsName, clusterLoadAssignment);
                    .setPortValue(1111)))))))
    testWatcher.verifyStats(0, 1);
  @Test
      if (update.hasValue()) {
      .setProxyDetector(GrpcUtil.DEFAULT_PROXY_DETECTOR)

    xdsDependencyManager.start(xdsConfigWatcher);
  @Test
    XdsTestUtils.setAdsConfig(controlPlaneService, serverName, "RDS2", "CDS2", "EDS2",
import io.envoyproxy.envoy.config.endpoint.v3.Endpoint;
    xdsDependencyManager.start(xdsConfigWatcher);
          InProcessChannelBuilder.forName(serverInfo.target()).directExecutor().build()),
    int numError = 0;
    assertThat(getEndpoint(returnedClusters.get(0)).hasValue()).isTrue();
    Cluster rootCluster =
      });
    assertThat(testWatcher.lastConfig).isNotEqualTo(defaultXdsConfig);
    // Check that missing cluster reported Status and the other 2 are present
    for (int i = 0; i < childNames.size() - 1; i++) {
      xdsClient.cancelXdsResourceWatch(
  private final FakeClock fakeClock = new FakeClock();
    Set<String> expectedClusters = builder.add(rootName1).add(rootName2).add(CLUSTER_NAME)
      // Runnable returns
      xdsDependencyManager.shutdown();
        numUpdates++;
    xdsDependencyManager.start(xdsConfigWatcher);
    inOrder.verify(xdsConfigWatcher, never()).onUpdate(any());
      XdsTestUtils.setAdsConfig(controlPlaneService, serverName, "RDS", "CDS2", "EDS",
        XdsTestUtils.buildAggCluster("clusterA1", Arrays.asList("clusterA11", "clusterAB1"));

  private XdsConfig defaultXdsConfig; // set in setUp()
    Set<String> expectedClusters2 =
      assertThat(endpoint.hasValue()).isTrue();
import io.grpc.ChannelLogger;
  public void ldsUpdateAfterShutdown() {
import static org.mockito.Mockito.verify;
       B has EDS Cluster B1 && shared agg AB1; A has agg A1 && shared agg AB1
    return XdsTestUtils.buildInlineClientListener(rdsName, clusterName, serverName);

        argThat(StatusOrMatcher.hasStatus(statusHasCode(Status.Code.UNAVAILABLE)
    assertThat(rootC.getValue().getChildren()).isInstanceOf(XdsClusterConfig.AggregateConfig.class);
import org.junit.runner.RunWith;
    inOrder.verify(xdsConfigWatcher).onUpdate(any());
        ENDPOINT_HOSTNAME, ENDPOINT_PORT);
    List<StatusOr<XdsClusterConfig>> returnedClusters = new ArrayList<>();
    XdsTestUtils.setAggregateCdsConfig(controlPlaneService, serverName, rootName, childNames);
        ADS_TYPE_URL_CDS, ImmutableMap.of(XdsTestUtils.CLUSTER_NAME,
    Cluster clusterA1 =
  public void testComplexRegisteredAggregate() throws IOException {
        XdsRouteConfigureResource.getInstance(),

    verify(xdsConfigWatcher).onUpdate(
    clusterMap.put(CLUSTER_NAME, cluster);
import io.grpc.inprocess.InProcessServerBuilder;
    syncContext.execute(() -> {
  }

  private XdsDependencyManager xdsDependencyManager = new XdsDependencyManager(
    inOrder.verify(xdsConfigWatcher).onUpdate(xdsUpdateCaptor.capture());
import io.grpc.Status;
    savedEnableLogicalDns = XdsDependencyManager.enableLogicalDns;

        argThat(StatusOrMatcher.hasStatus(
        localityLbEndpoints -> assertThat(localityLbEndpoints.endpoints()).hasSize(1));
    clusterMap.put("clusterA1", clusterA1);
    clusterMap.put("clusterA", clusterA);
    rootSub = xdsDependencyManager.subscribeToCluster("root");
  @Test
    Map<String, Message> clusterMap = new HashMap<>();
  public void testDelayedSubscription() {
  }
import io.envoyproxy.envoy.config.listener.v3.Listener;
  }
    StatusOr<XdsClusterConfig> missingCluster = returnedClusters.get(2);

    Closeable subscription2 = xdsDependencyManager.subscribeToCluster(rootName2);
        XdsTestUtils.buildAggCluster("clusterA1", Arrays.asList("clusterA11", "clusterAB1"));
    XdsClusterConfig.ClusterChild clusterChild = childConfigOr.getValue()
    cleanupRule.register(InProcessServerBuilder
    inOrder.verify(xdsConfigWatcher).onUpdate(any());
public class XdsDependencyManagerTest {
    // Make sure that adding subscriptions that rds points at doesn't change the config
    XdsClient.ResourceWatcher<CdsUpdate> resourceWatcher =


        "fakeEds_logicalDns",
    XdsTestUtils.addEdsClusters(clusterMap, edsMap, "clusterA11", "clusterA12");
    XdsTestUtils.addEdsClusters(clusterMap, edsMap, "clusterC");

    XdsDependencyManager.enableLogicalDns = savedEnableLogicalDns;
    }
    @SuppressWarnings("unchecked")
    inOrder.verify(xdsConfigWatcher).onUpdate(xdsUpdateCaptor.capture());
    Status status = xdsUpdateCaptor.getValue().getValue()

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        xdsClient.getSubscribedResourcesMetadataSnapshot().get();
    @Override

    }
    XdsConfig lastConfig;
    Cluster rootCluster =

    clusterMap.put("clusterA", clusterA);
    clusterMap.put("root", rootCluster);
        MoreExecutors.directExecutor());

import com.google.common.collect.ImmutableSet;
  @Test
    InOrder inOrder = Mockito.inOrder(xdsConfigWatcher);
    assertThat(clusterChild).isInstanceOf(XdsClusterConfig.EndpointConfig.class);
      2 aggregates under root A & B
    nameResolverRegistry.register(new FakeNameResolverProvider(
import com.google.common.collect.ImmutableMap;

        config.getClusters().get(CLUSTER_NAME).getValue().getChildren();
 * See the License for the specific language governing permissions and
        .containsExactly("clusterA11");

    syncContext.execute(() -> {

    controlPlaneService.setXdsConfig(ADS_TYPE_URL_EDS, edsMap);
    Map<String, Message> edsMap = new HashMap<>();
    private List<Integer> getStats() {
    for (String childName : childNames) {
    xdsDependencyManager = new XdsDependencyManager(xdsClient, syncContext,
    xdsDependencyManager.start(xdsConfigWatcher);
    Cluster clusterA =
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, clusterMap);

    verify(xdsConfigWatcher).onUpdate(
    assertThat(missingCluster.getStatus().getCode()).isEqualTo(Status.Code.UNAVAILABLE);
  @Test
    inOrder.verify(xdsConfigWatcher).onUpdate(xdsUpdateCaptor.capture());
    assertThat(xdsUpdateCaptor.getValue().getValue().getClusters().get(rootName1).hasValue())
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_EDS, edsMap);
import io.grpc.xds.XdsEndpointResource.EdsUpdate;
  }

    controlPlaneService.setXdsConfig(ADS_TYPE_URL_EDS, edsMap);
    InOrder inOrder = Mockito.inOrder(xdsConfigWatcher);


    inOrder.verify(xdsConfigWatcher, atLeastOnce()).onUpdate(any());
import com.google.protobuf.Message;
      XdsTestUtils.createLrsService(lrsEnded, loadReportCalls);
    String rootName1 = "root_c";
        "127.0.1.2", ENDPOINT_HOSTNAME, ENDPOINT_PORT, "garbageEds");
    xdsDependencyManager.start(xdsConfigWatcher);
    assertThat(endpoint).isNotNull();
        "127.0.1.1", ENDPOINT_HOSTNAME, ENDPOINT_PORT, XdsTestUtils.EDS_NAME + 0);
            .addLbEndpoints(LbEndpoint.newBuilder()
    // Do initialization
    @SuppressWarnings("unchecked")
  public void testLogicalDns_success() {
            Locality.create("", "", ""),
import static io.grpc.StatusMatcher.statusHasCode;
import org.mockito.ArgumentMatchers;
  public void testUpdateToMissingVirtualHost() {

    verify(xdsConfigWatcher, never()).onUpdate(
    });
    xdsDependencyManager.start(xdsConfigWatcher);
    }
import io.envoyproxy.envoy.config.endpoint.v3.ClusterLoadAssignment;
    assertThat(xdsUpdateCaptor.getValue().getValue().getVirtualHost().name()).isEqualTo(newRdsName);
  static class ClusterNameMatcher implements ArgumentMatcher<StatusOr<XdsConfig>> {
      .build();
  }
        ImmutableMap.of(CLUSTER_NAME, cluster));
    // Update config so that one of the 2 "valid" clusters has an EDS resource, the other does not
        XdsClusterResource.getInstance(),
import org.mockito.Mockito;

import io.grpc.StatusOrMatcher;

    // The cycle is loaded and detected
    inOrder.verify(xdsConfigWatcher).onUpdate(StatusOr.fromValue(defaultXdsConfig));
      clusterMap.put(childNames.get(i), child);
  @Test
    Listener clientListener = buildInlineClientListener(newRdsName, "root");
        "127.0.1.4", ENDPOINT_HOSTNAME, ENDPOINT_PORT, edsName);
/** Unit tests for {@link XdsDependencyManager}. */
import static org.mockito.ArgumentMatchers.any;
    XdsClusterConfig.AggregateConfig aggConfig =
    XdsConfig config = xdsUpdateCaptor.getValue().getValue();
  }

    Map<String, Message> clusterMap = new HashMap<>();
        serverName, ldsResourceName, nameResolverArgs);
import io.grpc.StatusOr;
    clusterMap.put("root", rootCluster);
    verify(resourceWatcher).onResourceChanged(argThat(StatusOr::hasValue));
    controlPlaneService.setXdsConfig(
    ClusterLoadAssignment clusterLoadAssignment = ControlPlaneRule.buildClusterLoadAssignment(
    Listener clientListener = buildInlineClientListener(RDS_NAME, "root");
import java.util.concurrent.atomic.AtomicBoolean;
    EdsUpdate edsForA = getEndpoint(initialConfig.getClusters().get("clusterA")).getValue();
import static io.grpc.xds.XdsTestUtils.CLUSTER_NAME;
      if (!update.hasValue()) {
      StatusOr<XdsClusterConfig> childConfigOr = lastConfigClusters.get(childName);
  }
        resourceWatcher,
  }
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_LDS,
  @Test
    assertThat(subscription1).isNotNull();
  }
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_EDS, edsMap);
        .isEqualTo(expectedClusters);
        A1 has shared EDS Cluster A11 && shared agg AB1
    clusterMap.put("root", rootCluster);
import io.grpc.testing.GrpcCleanupRule;
            Endpoints.LocalityLbEndpoints.create(
    Map<String, Message> edsMap = new HashMap<>();

    controlPlaneService.setXdsConfig(
    fakeClock.forwardTime(16, TimeUnit.SECONDS);
    clusterMap.put("clusterAB1", clusterAB1);
  }
    controlPlaneService.setXdsConfig(
  }
      assertThat(endpoint.getValue().clusterName).isEqualTo(getEdsNameForCluster(childName));
package io.grpc.xds;
      Cluster child = ControlPlaneRule.buildCluster(childNames.get(i), edsName);
        A -> root, B -> root, A1 -> A, AB1 -> A|B|A1, B1 -> B, A11 -> A1|AB1, AB11 -> AB1
    InOrder inOrder = Mockito.inOrder(xdsConfigWatcher);
    Cluster clusterA1 =
    xdsDependencyManager.start(xdsConfigWatcher);
    xdsDependencyManager.start(xdsConfigWatcher);
    edsMap.put(XdsTestUtils.EDS_NAME + 0, clusterLoadAssignment);
        ADS_TYPE_URL_RDS, ImmutableMap.of(XdsTestUtils.RDS_NAME, routeConfig));
        .start());
        argThat(StatusOrMatcher.hasStatus(statusHasCode(Status.Code.UNAVAILABLE))));

    testWatcher = new TestWatcher();



        .addService(controlPlaneService)
    Listener clientListener = ControlPlaneRule.buildClientListener(serverName, rdsName);
    clusterMap.put("clusterB", clusterB);

  @Before
        XdsTestUtils.buildRouteConfiguration(serverName, XdsTestUtils.RDS_NAME, "clusterC");
      // Shutdown before any updates. This will unsubscribe from XdsClient, but only after this
 *
  public void testMissingRds() {
    inOrder.verify(xdsConfigWatcher).onUpdate(xdsUpdateCaptor.capture());
    Map<XdsResourceType<?>, Map<String, ResourceMetadata>> watches =
  private final Queue<XdsTestUtils.LrsRpcCall> loadReportCalls = new ArrayDeque<>();

        XdsTestUtils.buildAggCluster("clusterB", Arrays.asList("clusterB1", "clusterAB1"));
    XdsTestUtils.addAggregateToExistingConfig(controlPlaneService, rootName1, childNames);
    assertThat(getEndpoint(returnedClusters.get(1)).getStatus().getCode())
import java.util.ArrayList;
  public void rdsUpdateAfterShutdown() {
        XdsTestUtils.buildRouteConfiguration(serverName, XdsTestUtils.RDS_NAME, "root");
    rootSub.close();
        XdsTestUtils.buildRouteConfiguration(serverName, XdsTestUtils.RDS_NAME, "clusterA");

    xdsClient.watchXdsResource(
        (XdsClusterConfig.AggregateConfig) rootC.getValue().getChildren();
  public void edsUpdateAfterShutdown() {

    String ldsName = "badLdsName";
    fakeClock.forwardTime(16, TimeUnit.SECONDS);
    clusterMap.put("clusterA2", clusterA2);
      xdsDependencyManager.shutdown();
  private static StatusOr<EdsUpdate> getEndpoint(StatusOr<XdsClusterConfig> childConfigOr) {

    // Do the test
    Map<String, StatusOr<XdsClusterConfig>> lastConfigClusters =
import java.util.Set;
    RouteConfiguration routeConfig =
 * limitations under the License.
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, clusterMap);
        ImmutableMap.of(serverName, clientListener));
  }
    XdsTestUtils.addEdsClusters(clusterMap, edsMap, "clusterA");
  }
    testWatcher.verifyStats(0, 1);
import java.io.IOException;
    inOrder.verify(xdsConfigWatcher).onUpdate(xdsUpdateCaptor.capture());
    InOrder inOrder = Mockito.inOrder(xdsConfigWatcher);
    clusterMap.put("clusterA1", clusterA1);
    xdsDependencyManager.start(xdsConfigWatcher);
        ImmutableMap.of(serverName, clientListener));

    Map<String, Message> clusterMap = new HashMap<>();
    Cluster rootCluster =
    watches = xdsClient.getSubscribedResourcesMetadataSnapshot().get();

    List<String> childNames = Arrays.asList("clusterC", "clusterB", "clusterA");

    subscription2.close();
    assertThat(watches).doesNotContainKey(XdsEndpointResource.getInstance());
    Map<String, Message> edsMap = new HashMap<>();

          ENDPOINT_HOSTNAME + "2", ENDPOINT_PORT);
    inOrder.verify(xdsConfigWatcher).onUpdate(any());

        .setType(Cluster.DiscoveryType.LOGICAL_DNS)
        .setName(CLUSTER_NAME)
      As an alternate visualization, parents are:
  public void testCdsError() throws IOException {
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, clusterMap);
        ENDPOINT_HOSTNAME, ENDPOINT_PORT);
  }
  @Test
    fakeClock.forwardTime(16, TimeUnit.SECONDS);
    InOrder inOrder = Mockito.inOrder(xdsConfigWatcher);
    XdsClusterConfig.ClusterChild clusterChild =
  public void verify_basic_config() {





  public void testChangeAggCluster() {
    assertThat(getEndpoint(returnedClusters.get(1)).getStatus().getDescription())
    String ldsResourceName =
              .setEndpoint(Endpoint.newBuilder()
        argThat(StatusOrMatcher.hasStatus(
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, ImmutableMap.of());

        Arrays.asList()));
    InOrder inOrder = Mockito.inOrder(xdsConfigWatcher);
      return Arrays.asList(numUpdates, numError);
    int numUpdates = 0;
      if (xdsConfig == null || xdsConfig.getClusters() == null) {


  public final GrpcCleanupRule cleanupRule = new GrpcCleanupRule();
    ClusterNameMatcher(List<String> expectedNames) {
    xdsDependencyManager.start(xdsConfigWatcher);
    verify(xdsConfigWatcher).onUpdate(any());
    /*
    Map<String, Message> edsMap = new HashMap<>();
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_EDS, edsMap);
import com.google.common.util.concurrent.MoreExecutors;
                    1, true, "dns.example.com:1111", ImmutableMap.of())),

    XdsClusterConfig.ClusterChild clusterChild =
    assertThat(status.getCode()).isEqualTo(Status.Code.UNAVAILABLE);
        "xdstp://unknown.example.com/envoy.config.listener.v3.Listener/listener1";
      .setServiceConfigParser(mock(NameResolver.ServiceConfigParser.class))
    inOrder.verify(xdsConfigWatcher).onUpdate(xdsUpdateCaptor.capture());
    inOrder.verify(xdsConfigWatcher).onUpdate(any());
        XdsTestUtils.buildAggCluster("clusterA", Arrays.asList("clusterA1", "clusterAB1"));
  public static final String ENDPOINT_TYPE_NAME = XdsEndpointResource.getInstance().typeName();
    String rootName2 = "root_2";
    Cluster clusterA = ControlPlaneRule.buildCluster("clusterA", edsName);
    assertThat(edsForA.clusterName).isEqualTo(edsName);

    StatusOr<EdsUpdate> endpointOr = ((XdsClusterConfig.EndpointConfig) clusterChild).getEndpoint();
    assertThat(fakeClock.getPendingTasks()).isEmpty();
            .andDescriptionContains(ldsName))));
        ENDPOINT_HOSTNAME, ENDPOINT_PORT);
    routeConfig =
          XdsEndpointResource.getInstance(), serverName, resourceWatcher);


    // Update the cluster to A -> A2 -> (A21, A22)

        XdsEndpointResource.getInstance(),
import io.grpc.xds.XdsConfig.XdsClusterConfig;
    testWatcher.verifyStats(0, 1);
        ADS_TYPE_URL_RDS, ImmutableMap.of(XdsTestUtils.RDS_NAME, routeConfig));
            statusHasCode(Status.Code.UNAVAILABLE).andDescriptionContains("Not an API listener"))));
      xdsDependencyManager.shutdown();
import org.junit.Test;
    controlPlaneService.setXdsConfig(
    clusterMap.put("clusterB", XdsTestUtils.buildAggCluster("clusterB", Arrays.asList("clusterA")));
import org.mockito.junit.MockitoRule;
      // Shutdown before any updates. This will unsubscribe from XdsClient, but only after this
      // Shutdown before any updates. This will unsubscribe from XdsClient, but only after this
                    new EquivalentAddressGroup(fakeAddress),
  private final XdsTestControlPlaneService controlPlaneService = new XdsTestControlPlaneService();
      .setScheduledExecutorService(fakeClock.getScheduledExecutorService())
    // Now that it is released, we should only have A11
    Closeable subscription1 = xdsDependencyManager.subscribeToCluster(rootName1);
    inOrder.verify(xdsConfigWatcher).onUpdate(any());

    xdsClient.shutdown();
        serverName, ldsName, nameResolverArgs);
        ADS_TYPE_URL_RDS, ImmutableMap.of(XdsTestUtils.RDS_NAME, routeConfig));
    Cluster clusterA =
    @SuppressWarnings("unchecked")
 * you may not use this file except in compliance with the License.

    InOrder inOrder = Mockito.inOrder(xdsConfigWatcher);
  }
        return false;


    assertThat(endpointOr.getStatus()).isEqualTo(Status.OK);
import java.util.HashMap;

  public void verify_simple_aggregate() {

    xdsDependencyManager.start(xdsConfigWatcher);
import static io.grpc.xds.XdsTestUtils.ENDPOINT_HOSTNAME;
      XdsConfig xdsConfig = update.getValue();
    xdsDependencyManager = new XdsDependencyManager(xdsClient, syncContext,
  private ArgumentCaptor<StatusOr<XdsConfig>> xdsUpdateCaptor;
    testWatcher.verifyStats(0, 1);
        XdsTestUtils.buildRouteConfiguration(serverName, XdsTestUtils.RDS_NAME, "root");
    XdsTestUtils.setAdsConfig(controlPlaneService, serverName);

      returnedClusters.add(xdsUpdateCaptor.getValue().getValue().getClusters().get(childName));
  @Test
    inOrder.verify(xdsConfigWatcher).onUpdate(any());
    subscription.close();
  @Test
import static org.mockito.Mockito.mock;
    EdsUpdate edsForB = getEndpoint(initialConfig.getClusters().get("clusterB")).getValue();
import java.util.Arrays;
        XdsTestUtils.buildAggCluster("clusterA", Arrays.asList("clusterA1"));
        XdsTestUtils.buildAggCluster("clusterA2", Arrays.asList("clusterA21", "clusterA22"));
import io.envoyproxy.envoy.config.core.v3.SocketAddress;
  }
    String newRdsName = "newRdsName1";
import static io.grpc.xds.XdsTestUtils.ENDPOINT_PORT;
    testWatcher.verifyStats(1, 0);
import org.junit.Rule;
    XdsTestUtils.addAggregateToExistingConfig(controlPlaneService, rootName2, childNames2);
        ADS_TYPE_URL_RDS, ImmutableMap.of(XdsTestUtils.RDS_NAME, routeConfig));
import io.grpc.NameResolver;
  public void testTcpListenerErrors() {

    assertThat(xdsDependencyManager.buildUpdate().getValue()).isEqualTo(initialConfig);
        .setType(Cluster.DiscoveryType.LOGICAL_DNS)
    // and there is an EDS that doesn't have matching clusters
    XdsClient.ResourceWatcher<XdsRouteConfigureResource.RdsUpdate> resourceWatcher =
    XdsTestUtils.addEdsClusters(clusterMap, edsMap, "clusterA11", "clusterAB11", "clusterB1");
    syncContext.execute(() -> {
    clusterMap.put("clusterA1", clusterA1);
      assertThat(getStats()).isEqualTo(Arrays.asList(updt, err));

          && xdsConfig.getClusters().keySet().containsAll(expectedNames);
                    .setPortValue(1111)))))))
  @Captor
      XdsTestUtils.setAdsConfig(controlPlaneService, serverName, "RDS2", "CDS", "EDS",
  @Test
    // Check that missing EDS reported Status, the other one is present and the garbage EDS is not
@RunWith(JUnit4.class)
        resourceWatcher,
        lastConfig = update.getValue();
    String rootName = "root_c";
    xdsDependencyManager.start(xdsConfigWatcher);
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_EDS, edsMap);
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, clusterMap);
        MoreExecutors.directExecutor());
    config = xdsUpdateCaptor.getValue().getValue();
    // update config so that agg cluster references 2 existing & 1 non-existing cluster
    verify(xdsConfigWatcher).onUpdate(xdsUpdateCaptor.capture());
    testWatcher.verifyStats(0, 1);
      fakeClock);

    RouteConfiguration routeConfig =
    Cluster cluster = Cluster.newBuilder()
    InOrder inOrder = Mockito.inOrder(xdsConfigWatcher);
          ENDPOINT_HOSTNAME, ENDPOINT_PORT);
    Closeable subscription = xdsDependencyManager.subscribeToCluster("CDS");
import static org.mockito.AdditionalAnswers.delegatesTo;
import io.grpc.BindableService;
      // Runnable returns
    xdsDependencyManager.start(xdsConfigWatcher);
        .contains(XdsTestUtils.EDS_NAME + 1);
import io.grpc.NameResolverRegistry;
      assertThat(childResource.edsServiceName()).isEqualTo(getEdsNameForCluster(childName));

import static org.mockito.ArgumentMatchers.argThat;
  @Test
    List<String> childNames2 = Arrays.asList("clusterA", "clusterX");
        XdsTestUtils.buildAggCluster("clusterAB1", Arrays.asList("clusterA11", "clusterAB11"));


    Cluster clusterAB1 =
    assertThat(config.getClusters().get("clusterA").hasValue()).isTrue();

    xdsDependencyManager.start(xdsConfigWatcher);
  private XdsClient xdsClient = XdsTestUtils.createXdsClient(
    List<String> childNames = Arrays.asList("clusterC", "clusterB", "clusterA");

import java.util.concurrent.TimeUnit;
    inOrder.verify(xdsConfigWatcher).onUpdate(xdsUpdateCaptor.capture());
  private static class FakeSocketAddress extends java.net.SocketAddress {}
    InOrder inOrder = Mockito.inOrder(xdsConfigWatcher);
    assertThat(config.getClusters().get("clusterA").hasValue()).isFalse();
/*
    assertThat(adsEnded.get()).isTrue();
    InOrder inOrder = Mockito.inOrder(xdsConfigWatcher);
      xdsDependencyManager.shutdown();
        numError++;
import static com.google.common.truth.Truth.assertThat;
  }
import org.mockito.ArgumentMatcher;
    verify(xdsConfigWatcher).onUpdate(xdsUpdateCaptor.capture());
 * distributed under the License is distributed on an "AS IS" BASIS,
        .getChildren();
      xdsClient.cancelXdsResourceWatch(
    Status status = xdsUpdateCaptor.getValue().getValue().getClusters().get(rootName1).getStatus();
    XdsConfig config = xdsUpdateCaptor.getValue().getValue();
import java.util.List;
  @Test

    verify(xdsConfigWatcher).onUpdate(any());
    Map<String, Message> edsMap = new HashMap<>();
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_EDS, edsMap);
    xdsDependencyManager.start(xdsConfigWatcher);

import io.grpc.SynchronizationContext;

import java.io.Closeable;
    Cluster clusterA =
      xdsClient.cancelXdsResourceWatch(
    XdsConfig config = xdsUpdateCaptor.getValue().getValue();
      verify(resourceWatcher, times(2)).onResourceChanged(argThat(StatusOr::hasValue));


    clusterMap.clear();
import io.grpc.xds.client.XdsClient;
    xdsDependencyManager.start(xdsConfigWatcher);

  public void testCdsDeleteUnsubscribesChild() throws Exception {
import static io.grpc.xds.XdsClusterResource.CdsUpdate.ClusterType.EDS;
  public void testLogicalDns_noDnsNr() {
                .setAddress(Address.newBuilder()
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, clusterMap);
    Map<String, Message> clusterMap = new HashMap<>();

    controlPlaneService.setXdsConfig(
    xdsDependencyManager.start(xdsConfigWatcher);
  @Test
        .addAll(childNames).addAll(childNames2).build();
    XdsTestUtils.addEdsClusters(clusterMap, edsMap, "clusterA11", "clusterAB11", "clusterB1");
import static io.grpc.xds.XdsTestUtils.RDS_NAME;
    verify(resourceWatcher).onResourceChanged(argThat(StatusOr::hasValue));
    assertThat(config.getClusters().get("clusterA").hasValue()).isFalse();
    inOrder.verify(xdsConfigWatcher).onUpdate(xdsUpdateCaptor.capture());

    inOrder.verify(xdsConfigWatcher).onUpdate(xdsUpdateCaptor.capture());
    controlPlaneService.setXdsConfig(
    clusterA =
    for (String childName : childNames) {
      this.expectedNames = expectedNames;
    assertThat(endpointOr.getValue()).isEqualTo(new EdsUpdate(
    XdsClient.ResourceWatcher<XdsEndpointResource.EdsUpdate> resourceWatcher =
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_EDS, edsMap);
    String rootName1 = "root_c";
  @Test

  }
  public void setUp() throws Exception {
    ClusterNameMatcher nameMatcher = new ClusterNameMatcher(Arrays.asList(

    assertThat(watches.get(XdsEndpointResource.getInstance()).keySet())

    // Create the same tree as in testMultipleParentsInCdsTree
    inOrder.verify(xdsConfigWatcher).onUpdate(ArgumentMatchers.notNull());
        "CDS",
  private TestWatcher xdsConfigWatcher;
    RouteConfiguration routeConfig =
  @Test

        XdsTestUtils.buildAggCluster("root", Arrays.asList("clusterA", "clusterB"));
  @Rule
    verify(xdsConfigWatcher).onUpdate(

  @Test
import static io.grpc.xds.XdsTestUtils.getEdsNameForCluster;
        .setLoadAssignment(ClusterLoadAssignment.newBuilder()
        MoreExecutors.directExecutor());
        ImmutableMap.of(serverName, clientListener));
    verify(xdsConfigWatcher).onUpdate(any());
        serverName,
      serverInfo -> new GrpcXdsTransportFactory.GrpcXdsTransport(
    Map<String, Message> edsMap = new HashMap<>();
    assertThat(status.getDescription()).contains(XdsTestUtils.CLUSTER_NAME);

import io.envoyproxy.envoy.config.route.v3.RouteConfiguration;

  private final BindableService lrsService =
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, clusterMap);
  public void testMissingCdsAndEds() {
          .addEndpoints(LocalityLbEndpoints.newBuilder()
  private final AtomicBoolean adsEnded = new AtomicBoolean(true);

    assertThat(config.getClusters()).hasSize(8);
      xdsClient.cancelXdsResourceWatch(
    clusterMap.put("clusterB", clusterB);

    RouteConfiguration routeConfig =

import io.envoyproxy.envoy.config.endpoint.v3.LocalityLbEndpoints;

    assertThat(xdsUpdateCaptor.getValue().getValue()).isNotEqualTo(defaultXdsConfig);
    xdsConfigWatcher = mock(TestWatcher.class, delegatesTo(testWatcher));
  private boolean savedEnableLogicalDns;

    XdsConfig initialConfig = xdsUpdateCaptor.getValue().getValue();
      verify(resourceWatcher, times(2)).onResourceChanged(argThat(StatusOr::hasValue));
  }
      CdsUpdate childResource =

    Cluster cluster = XdsTestUtils.buildAggCluster(CLUSTER_NAME, childNames);
    Map<String, Message> clusterMap = new HashMap<>();
    // Make sure that closing subscriptions that rds points at doesn't change the config
    clusterMap.put("root", rootCluster);
    clusterMap.put("clusterA", clusterA);
    rootSub.close();
    @SuppressWarnings("unchecked")
    testWatcher.verifyStats(1, 0);
          XdsClusterResource.getInstance(), serverName, resourceWatcher);
  @Test
    edsMap.put("garbageEds", clusterLoadAssignment);

    // Make an explicit root subscription and then change RDS to point to A11
  public void testMultipleCdsReferToSameEds() {
import static org.mockito.Mockito.never;

    clusterAB11Sub.close();
import io.grpc.xds.client.XdsResourceType;
          .addEndpoints(LocalityLbEndpoints.newBuilder()
    verify(xdsConfigWatcher).onUpdate(xdsUpdateCaptor.capture());
    verify(resourceWatcher).onResourceChanged(argThat(StatusOr::hasValue));
    Listener clientListener = buildInlineClientListener(newRdsName, CLUSTER_NAME);
    RouteConfiguration routeConfig =
import org.mockito.InOrder;
        .setName(CLUSTER_NAME)
    xdsDependencyManager.start(xdsConfigWatcher);

                .setAddress(Address.newBuilder()
    assertThat(xdsUpdateCaptor.getValue().getValue().getClusters()).hasSize(8);

