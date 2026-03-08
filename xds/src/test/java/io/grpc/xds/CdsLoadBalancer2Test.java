
                    .setSocketAddress(SocketAddress.newBuilder()
 */
              .setMaxRequests(UInt32Value.newBuilder().setValue(200))))
  private static void assertPickerStatus(SubchannelPicker picker, Status expectedStatus)  {
                .addClusters(cluster3)
        EDS_SERVICE_NAME, ControlPlaneRule.buildClusterLoadAssignment(
        .isEqualTo("cluster-01.googleapis.com");
  private XdsDependencyManager xdsDepManager;
        + NODE_ID;
  @Test
import com.google.protobuf.Any;
      this(policyName, null);
          .setClusterType(Cluster.CustomClusterType.newBuilder()
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, ImmutableMap.of(CLUSTER, cluster));
              .setPriority(RoutingPriority.DEFAULT)
  private final io.grpc.xds.EnvoyServerProtoData.UpstreamTlsContext upstreamTlsContext =
    CdsLoadBalancerProvider cdsLoadBalancerProvider = new CdsLoadBalancerProvider(lbRegistry);
    NameResolver.Args nameResolverArgs = NameResolver.Args.newBuilder()
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, ImmutableMap.of(
    assertThat(actualStatus.getDescription()).contains("Invalid LoadBalancingPolicy");
    assertThat(childBalancer.shutdown).isTrue();
    @Override
                    .setValue(Struct.newBuilder()
        .setSynchronizationContext(syncContext)
    @Override
    lbRegistry.register(new FakeLoadBalancerProvider("round_robin"));
            .setTypedConfig(Any.pack(UpstreamTlsContext.newBuilder()
import io.grpc.internal.FakeClock;
        SERVER_NAME, ControlPlaneRule.buildClientListener(SERVER_NAME, "my-route")));
        .setLoadBalancingPolicy(LoadBalancingPolicy.newBuilder()
    assertThat(childLbConfig.maxConcurrentRequests).isEqualTo(200L);
    assertThat(childLbConfig.priorities.get(0)).isEqualTo(cluster3);


import io.envoyproxy.envoy.config.cluster.v3.LoadBalancingPolicy;
          .setName(cluster1)
    assertThat(childBalancer.upstreamError.getCode()).isEqualTo(Code.UNAVAILABLE);
                .addClusters(cluster2)
        .setEdsClusterConfig(Cluster.EdsClusterConfig.newBuilder()
  }
  public void nonAggregateCluster_resourceUpdate() {
        .setScheduledExecutorService(fakeClock.getScheduledExecutorService())
          .build(),
                    .setTypeUrl("type.googleapis.com/unknownLb")
    verify(helper).updateBalancingState(
        .setTransportSocket(TransportSocket.newBuilder()

    assertThat(cluster2ImplConfig.cluster)
import static io.grpc.xds.XdsTestControlPlaneService.ADS_TYPE_URL_CDS;
    assertPickerStatus(pickerCaptor.getValue(), unavailable);
    @Override
    lbRegistry.register(new FakeLoadBalancerProvider(PRIORITY_POLICY_NAME));
 * you may not use this file except in compliance with the License.
            .setName("envoy.clusters.aggregate")
        xdsClient,
  public void dynamicCluster() {
    assertThat(childBalancers).hasSize(1);


    xdsClient.shutdown();

 * Tests for {@link CdsLoadBalancer2}.
    Status unavailable = Status.UNAVAILABLE.withDescription(expectedDescription);
import static io.grpc.xds.XdsLbPolicies.CLUSTER_IMPL_POLICY_NAME;
    startXdsDepManager();
    assertThat(this.lastXdsConfig.getClusters()).containsKey(clusterName);
import static org.mockito.Mockito.verify;
          }
      return 0;  // doesn't matter

    }
 */
      .setEdsClusterConfig(Cluster.EdsClusterConfig.newBuilder()

        "my-route", XdsTestUtils.buildRouteConfiguration(SERVER_NAME, "my-route", CLUSTER)));
            .setTypedConfig(Any.pack(ClusterConfig.newBuilder()
  }
    @Override
          .setEdsConfig(ConfigSource.newBuilder()
                  .setAddress(Address.newBuilder()
import io.grpc.xds.CdsLoadBalancerProvider.CdsConfig;

              .setPriority(RoutingPriority.DEFAULT)
    FakeLoadBalancerProvider(String policyName) {
          .setLbPolicy(Cluster.LbPolicy.RING_HASH)
        eq(ConnectivityState.CONNECTING), any(SubchannelPicker.class));
        CLUSTER, Cluster.newBuilder()
    Status actualStatus = result.getStatus();
      return super.parseLoadBalancingPolicyConfig(rawLoadBalancingPolicyConfig);

    PriorityLoadBalancerProvider.PriorityLbConfig.PriorityChildConfig childConfig2 =
import io.envoyproxy.envoy.config.cluster.v3.CircuitBreakers;
    public int getPriority() {
            .setAds(AggregatedConfigSource.newBuilder())))
        nameResolverArgs);
        cluster1, EDS_CLUSTER.toBuilder().setName(cluster1).build(),
  @After
    verify(helper).updateBalancingState(
              .setLoadBalancingPolicyConfig(cdsConfig)
        // CLUSTER (aggr.) -> [cluster1 (missing)]
      return true;
    FakeLoadBalancer(String name) {
    String expectedDescription = "Error retrieving CDS resource " + CLUSTER + ": NOT_FOUND. "
      this.name = name;
import io.grpc.LoadBalancerRegistry;
    assertPickerStatus(pickerCaptor.getValue(), status);
    public NameResolver.ConfigOrError parseLoadBalancingPolicyConfig(
    assertThat(childLbConfig.priorities.get(1)).isEqualTo(cluster4);
    lbRegistry.register(new PriorityLoadBalancerProvider());
        syncContext,
    assertThat(childBalancers).hasSize(1);
    assertThat(childBalancer.shutdown).isFalse();
import io.envoyproxy.envoy.config.cluster.v3.OutlierDetection;
    String clusterName = "cluster2";
          .setClusterType(Cluster.CustomClusterType.newBuilder()
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_RDS, ImmutableMap.of(
  private final LoadBalancerRegistry lbRegistry = new LoadBalancerRegistry();
  private Helper helper;

  public void tearDown() {
    FakeLoadBalancer childBalancer = Iterables.getOnlyElement(childBalancers);
        .forName("control-plane.example.com")
            .setName("envoy.clusters.aggregate")
    PickResult result = pickerCaptor.getValue().pickSubchannel(mock(PickSubchannelArgs.class));
import static org.mockito.Mockito.when;
        + "Details: Timed out waiting for resource " + CLUSTER
    assertThat(
import io.envoyproxy.envoy.config.core.v3.AggregatedConfigSource;
            .setName(CLUSTER)
        eq(ConnectivityState.TRANSIENT_FAILURE), pickerCaptor.capture());
        cluster1, Cluster.newBuilder()
    lbRegistry.register(cdsLoadBalancerProvider);
import java.util.Collections;
    assertThat(childBalancers).isEmpty();
    }
    public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
    }
    startXdsDepManager();
    Status actualStatus = result.getStatus();
    lbRegistry.register(new FakeLoadBalancerProvider(CLUSTER_IMPL_POLICY_NAME));
  @Captor
    assertThat(childBalancers).isEmpty();

    verify(helper).updateBalancingState(
          .setSelf(SelfConfigSource.getDefaultInstance()))
    loadBalancer = (CdsLoadBalancer2) cdsLoadBalancerProvider.newLoadBalancer(helper);
    assertThat(childBalancers).hasSize(2);
  private static final String NODE_ID = "node-id";

import com.github.xds.type.v3.TypedStruct;
    CdsLoadBalancerProvider cdsLoadBalancerProvider = new CdsLoadBalancerProvider(lbRegistry);
  @Test
  private final XdsTestControlPlaneService controlPlaneService = new XdsTestControlPlaneService();
    FakeLoadBalancerProvider(String policyName, LoadBalancerProvider configParsingDelegate) {
    // trigger does not exist timer, so broken config is more obvious
        .build();
    lbRegistry.register(new PriorityLoadBalancerProvider());

import io.grpc.testing.GrpcCleanupRule;
            .setTypedConfig(Any.pack(ClusterConfig.newBuilder()
 * distributed under the License is distributed on an "AS IS" BASIS,
        + " from xDS server nodeID: " + NODE_ID;
package io.grpc.xds;
    assertThat(cluster1ImplConfig.edsServiceName)
    lbRegistry.register(new FakeLoadBalancerProvider("outlier_detection_experimental"));
    }

    String expectedDescription = "Error retrieving CDS resource " + CLUSTER + ": NOT_FOUND. "
          .setEdsConfig(ConfigSource.newBuilder()
    private boolean shutdown;
    verify(helper, never()).updateBalancingState(eq(ConnectivityState.TRANSIENT_FAILURE), any());
        .updateBalancingState(eq(ConnectivityState.TRANSIENT_FAILURE), pickerCaptor.capture());
  }
    String expectedDescription = "Error retrieving CDS resource " + cluster1 + ": NOT_FOUND. "
/*
        .setCircuitBreakers(CircuitBreakers.newBuilder()
                .addClusters(cluster4)
        eq(ConnectivityState.TRANSIENT_FAILURE), pickerCaptor.capture());
            .setName("envoy.clusters.aggregate")
        .isEqualTo("cds_experimental");
            .getPolicyName())
        .build();
import java.util.List;
    lbRegistry.register(cdsLoadBalancerProvider);

    public String getPolicyName() {
}
 *
  }
            .setAds(AggregatedConfigSource.newBuilder())))
    verify(helper).updateBalancingState(
    assertThat(childBalancer.name).isEqualTo(PRIORITY_POLICY_NAME);
    PickResult result = picker.pickSubchannel(mock(PickSubchannelArgs.class));
            return;
        .setOutlierDetection(OutlierDetection.getDefaultInstance())
    verify(helper)
        // cluster1 (aggr.) -> [cluster3 (EDS), cluster4 (EDS)]
    Status actualStatus = result.getStatus();
    assertThat(this.lastXdsConfig.getClusters()).doesNotContainKey(clusterName);
import io.grpc.Status;
  private CdsLoadBalancer2 loadBalancer;
        GracefulSwitchLoadBalancerAccessor.getChildProvider(childConfig4.childConfig)
        cluster2, EDS_CLUSTER.toBuilder().setName(cluster2).build()));
import org.junit.Before;
import io.grpc.inprocess.InProcessServerBuilder;
  public void nonAggregateCluster_resourceNotExist_returnErrorPicker() {
        clusterName, cluster,
        SERVER_NAME,
    }
            .addThresholds(CircuitBreakers.Thresholds.newBuilder()
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, ImmutableMap.of(CLUSTER, cluster));

    Status actualStatus = result.getStatus();
    lbRegistry.register(cdsLoadBalancerProvider);
  public void discoverAggregateCluster_createsPriorityLbPolicy() {
              .setPriority(RoutingPriority.DEFAULT)
    assertThat(actualStatus.getCode()).isEqualTo(Status.Code.UNAVAILABLE);
  private void startXdsDepManager(final CdsConfig cdsConfig) {
        .setChannelLogger(mock(ChannelLogger.class))
        .contains("aggregate ClusterConfig.clusters must not be empty");
        CLUSTER, Cluster.newBuilder().setName(CLUSTER).build()));
      .build();
                .addClusters(cluster1)
import static io.grpc.xds.XdsTestControlPlaneService.ADS_TYPE_URL_EDS;
        .isEqualTo("cluster-02.googleapis.com");
        return configParsingDelegate.parseLoadBalancingPolicyConfig(rawLoadBalancingPolicyConfig);
  public void aggregateCluster_noNonAggregateClusterExits_returnErrorPicker() {
import io.envoyproxy.envoy.config.core.v3.SocketAddress;
    assertThat(cluster1ImplConfig.cluster)
import io.grpc.ConnectivityState;
        new LeastRequestLoadBalancerProvider()));
  public void invalidLbConfig() {
import java.util.concurrent.TimeUnit;
            childLbConfig.childConfigs.get(cluster2);
        .setEdsClusterConfig(Cluster.EdsClusterConfig.newBuilder()
    PriorityLoadBalancerProvider.PriorityLbConfig childLbConfig =

    @Override
    childLbConfig = (ClusterImplConfig) childBalancer.config;

import io.grpc.LoadBalancer.ResolvedAddresses;

      this.configParsingDelegate = configParsingDelegate;
import io.grpc.LoadBalancer.PickSubchannelArgs;

    verify(helper).updateBalancingState(
    assertThat(childLbConfig.priorities).hasSize(3);

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
          .setClusterType(Cluster.CustomClusterType.newBuilder()

                .addClusters(cluster1)
    assertThat(childBalancer.shutdown).isTrue();
  public void discoverAggregateCluster_testChildCdsLbPolicyParsing() {
    Cluster cluster = EDS_CLUSTER.toBuilder()
import java.util.Arrays;
    FakeLoadBalancer childBalancer = Iterables.getOnlyElement(childBalancers);
    startXdsDepManager();
import io.envoyproxy.envoy.config.core.v3.TransportSocket;
    @Override
        .directExecutor()
import io.grpc.LoadBalancer;
      shutdownLoadBalancer();
import io.envoyproxy.envoy.config.endpoint.v3.ClusterLoadAssignment;
                .setTypedConfig(Any.pack(ClusterConfig.newBuilder()
          .setLoadAssignment(ClusterLoadAssignment.newBuilder()
    Cluster cluster = Cluster.newBuilder()
  @Before
public class CdsLoadBalancer2Test {

    assertThat(actualStatus.getDescription()).isEqualTo(expectedStatus.getDescription());
    private final String policyName;

import org.mockito.Mock;
  public void handleNameResolutionErrorFromUpstream_afterChildLbCreated_fallThrough() {
    assertThat(cluster2ImplConfig.edsServiceName)
        .setType(Cluster.DiscoveryType.EDS)
    assertThat(childLbConfig.priorities.get(2)).isEqualTo(cluster2);
    CdsLoadBalancerProvider cdsLoadBalancerProvider = new CdsLoadBalancerProvider(lbRegistry);
        .setName(CLUSTER)
    loadBalancer = (CdsLoadBalancer2) cdsLoadBalancerProvider.newLoadBalancer(helper);
    loadBalancer.handleNameResolutionError(Status.UNAVAILABLE.withDescription("unreachable"));
    lbRegistry.register(new FakeLoadBalancerProvider("least_request_experimental",
  }
          .setClusterType(Cluster.CustomClusterType.newBuilder()
              .setMaxRequests(UInt32Value.newBuilder().setValue(100))))
                .build())))
  }
    assertThat(childLbConfig.childConfigs).hasSize(3);
                .setTypedConfig(Any.pack(TypedStruct.newBuilder()
import io.envoyproxy.envoy.config.endpoint.v3.LbEndpoint;
                .build())))
import io.grpc.LoadBalancer.PickResult;
  private XdsConfig lastXdsConfig;
                .set(XdsAttributes.XDS_CLUSTER_SUBSCRIPT_REGISTRY, xdsDepManager)
      xdsDepManager.shutdown();
        // CLUSTER (aggr.) -> []
            .setClusterType(Cluster.CustomClusterType.newBuilder()
  private static final Cluster EDS_CLUSTER = Cluster.newBuilder()
                      .putFields("minRingSize", Value.newBuilder().setNumberValue(-1).build()))
  }
      CommonTlsContextTestsUtil.buildUpstreamTlsContext("cert-instance-name", true);
    verify(helper, never()).updateBalancingState(eq(ConnectivityState.TRANSIENT_FAILURE), any());
import io.envoyproxy.envoy.config.cluster.v3.LoadBalancingPolicy.Policy;
            .directExecutor()
    String cluster4 = "cluster-04.googleapis.com";
        .build();
        .setProxyDetector((address) -> null)
    assertPickerStatus(pickerCaptor.getValue(), status);
  }
    String cluster3 = "cluster-03.googleapis.com";
        .isEqualTo("backend-service-1.googleapis.com");
    lbRegistry.register(
        .build();
        new FakeLoadBalancerProvider("ring_hash_experimental", new RingHashLoadBalancerProvider()));
        eq(ConnectivityState.TRANSIENT_FAILURE), pickerCaptor.capture());
import io.grpc.LoadBalancerProvider;


      childBalancers.remove(this);
    startXdsDepManager();
    ClusterImplConfig childLbConfig = (ClusterImplConfig) childBalancer.config;

                .build())
    assertThat(childBalancer.upstreamError.getDescription()).isEqualTo("unreachable");

    Status status = Status.UNAVAILABLE.withDescription("unreachable");
  private final List<FakeLoadBalancer> childBalancers = new ArrayList<>();


    }
            .setTypedConfig(Any.pack(ClusterConfig.newBuilder()
    verify(helper, never()).updateBalancingState(eq(ConnectivityState.TRANSIENT_FAILURE), any());


    verify(helper, never()).updateBalancingState(eq(ConnectivityState.TRANSIENT_FAILURE), any());
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, ImmutableMap.of(CLUSTER, cluster));
    shutdownLoadBalancer();
        childLbConfig.childConfigs.get(cluster4);
import io.envoyproxy.envoy.config.core.v3.SelfConfigSource;
    if (loadBalancer != null) {
import io.grpc.ChannelLogger;
        .build();
    PickResult result = pickerCaptor.getValue().pickSubchannel(mock(PickSubchannelArgs.class));
    verify(helper, never()).updateBalancingState(eq(ConnectivityState.TRANSIENT_FAILURE), any());
    ClusterImplConfig cluster1ImplConfig =
        .setLbPolicy(Cluster.LbPolicy.ROUND_ROBIN)
    assertThat(childBalancers).isEmpty();
  private final class FakeLoadBalancerProvider extends LoadBalancerProvider {
  public void setUp() throws Exception {
        .setServiceConfigParser(mock(NameResolver.ServiceConfigParser.class))
  @Mock
                      .setAddress("dns.example.com")
import org.mockito.ArgumentCaptor;
      fakeClock);

import static io.grpc.xds.XdsTestControlPlaneService.ADS_TYPE_URL_LDS;
              .addLbEndpoints(LbEndpoint.newBuilder()
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, ImmutableMap.of(
          if (loadBalancer == null) {
  @Test
        GracefulSwitchLoadBalancerAccessor.getChildProvider(childConfig2.childConfig)
  private static final String SERVER_NAME = "example.com";
  }
  }
              .setMaxRequests(UInt32Value.newBuilder().setValue(100))))
import com.google.protobuf.Value;
    verify(helper).updateBalancingState(
    assertThat(
        .build();
import java.util.Map;
 * Copyright 2020 The gRPC Authors
    }
    childBalancer = Iterables.getOnlyElement(childBalancers);
      shutdown = true;
        GracefulSwitchLoadBalancerAccessor.getChildProvider(childConfig3.childConfig)
                .setEndpoint(Endpoint.newBuilder()
                .addClusters(cluster3)
  @Rule

        CLUSTER, Cluster.newBuilder()
        .isEqualTo("backend-service-1.googleapis.com");
import io.grpc.Status.Code;
import com.google.protobuf.Struct;
          loadBalancer.acceptResolvedAddresses(ResolvedAddresses.newBuilder()
        SERVER_NAME,
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, ImmutableMap.of(CLUSTER, cluster));
import io.envoyproxy.envoy.config.endpoint.v3.Endpoint;
        .isEqualTo("cds_experimental");
        eq(ConnectivityState.TRANSIENT_FAILURE), pickerCaptor.capture());

          .setType(Cluster.DiscoveryType.LOGICAL_DNS)
  @Test
import io.grpc.NameResolver;
            .setName(cluster3)
      this.policyName = policyName;
    private Object config;
      childBalancers.add(balancer);
    cluster = EDS_CLUSTER.toBuilder()
    assertThat(childBalancer.name).isEqualTo(PRIORITY_POLICY_NAME);
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, ImmutableMap.of());

  private void shutdownLoadBalancer() {
                    .build())))))
          .setEdsConfig(ConfigSource.newBuilder()
    PriorityLoadBalancerProvider.PriorityLbConfig.PriorityChildConfig childConfig3 =
                    .build())))))
                  .setMaxRequests(UInt32Value.newBuilder().setValue(100))))
    assertThat(childLbConfig.cluster).isEqualTo(CLUSTER);
        CLUSTER, Cluster.newBuilder()


import io.grpc.LoadBalancer.SubchannelPicker;

import io.envoyproxy.envoy.config.core.v3.RoutingPriority;
                    .addClusters(cluster1)
  public void nonAggregateCluster_resourceRevoked() {
    assertThat(childBalancers).isEmpty();
  @Test
    @Override
      .setName(CLUSTER)
        CLUSTER, Cluster.newBuilder()

            .setName("envoy.clusters.aggregate")
    loadBalancer = (CdsLoadBalancer2) cdsLoadBalancerProvider.newLoadBalancer(helper);
    lbRegistry.register(new PriorityLoadBalancerProvider());
import static com.google.common.truth.Truth.assertThat;
      FakeLoadBalancer balancer = new FakeLoadBalancer(policyName);
        xdsConfig -> {
            .build(),
    Cluster cluster = Cluster.newBuilder()
        // CLUSTER (aggr.) -> [cluster1 (EDS), cluster2 (EDS)]
            .setName("envoy.transport_sockets.tls")
    verify(helper, never()).updateBalancingState(eq(ConnectivityState.TRANSIENT_FAILURE), any());
                .setCommonTlsContext(upstreamTlsContext.getCommonTlsContext())
  // Both priorities will get tried using real priority LB policy.

            .setAds(AggregatedConfigSource.newBuilder())))
            .build(),
  @Test
        cluster4, EDS_CLUSTER.toBuilder().setName(cluster4).build()));
    String cluster2 = "cluster-02.googleapis.com";
    verify(helper, never()).updateBalancingState(eq(ConnectivityState.TRANSIENT_FAILURE), any());

        .setEdsClusterConfig(Cluster.EdsClusterConfig.newBuilder()
import org.junit.runner.RunWith;
  }
import com.google.common.collect.Iterables;
    startXdsDepManager();
        .setType(Cluster.DiscoveryType.EDS)
        eq(ConnectivityState.TRANSIENT_FAILURE), pickerCaptor.capture());
        + "Details: Timed out waiting for resource " + cluster1 + " from xDS server nodeID: "
                .build())))
import io.grpc.NameResolverRegistry;
    }
        cluster2, Cluster.newBuilder()
    @Override
          .setServiceName(EDS_SERVICE_NAME)
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, ImmutableMap.of(
  @Test
    FakeLoadBalancer childBalancer = Iterables.getOnlyElement(childBalancers);
    xdsDepManager = new XdsDependencyManager(
                    .build())))
    }
        .setNameResolverRegistry(new NameResolverRegistry())
import com.google.common.collect.ImmutableMap;
  @Test
 * limitations under the License.
    FakeLoadBalancer childBalancer = Iterables.getOnlyElement(childBalancers);
    String cluster1 = "cluster-01.googleapis.com";
import static org.mockito.ArgumentMatchers.any;
      return policyName;
      .setType(Cluster.DiscoveryType.EDS)
    private final LoadBalancerProvider configParsingDelegate;
  public void handleNameResolutionErrorFromUpstream_beforeChildLbCreated_failingPicker() {
 * Unless required by applicable law or agreed to in writing, software
    assertThat(
    FakeLoadBalancer childBalancer = Iterables.getOnlyElement(childBalancers);
  }
  @Test
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, ImmutableMap.of(CLUSTER, cluster));
    lbRegistry.register(new PriorityLoadBalancerProvider());

import org.junit.Test;
          .build()));
import org.mockito.junit.MockitoJUnit;
    loadBalancer.handleNameResolutionError(status);
import io.grpc.LoadBalancer.Helper;
            .setTypedConfig(Any.pack(ClusterConfig.newBuilder()
import com.google.protobuf.UInt32Value;
            .getPolicyName())
    verify(helper, never()).updateBalancingState(eq(ConnectivityState.TRANSIENT_FAILURE), any());
              .setTypedExtensionConfig(TypedExtensionConfig.newBuilder()
        .setLrsServer(ConfigSource.newBuilder()

    PriorityLoadBalancerProvider.PriorityLbConfig.PriorityChildConfig childConfig4 =
          .setName(CLUSTER)
    if (xdsDepManager != null) {
    }
    assertThat(childBalancers).isEmpty();
    Cluster cluster = EDS_CLUSTER.toBuilder()
            throw new AssertionError("" + xdsConfig.getStatus());
    loadBalancer = (CdsLoadBalancer2) cdsLoadBalancerProvider.newLoadBalancer(helper);


          this.lastXdsConfig = xdsConfig.getValue();

            .setAds(AggregatedConfigSource.newBuilder())))
    private Status upstreamError;
    String cluster1 = "cluster-01.googleapis.com";
          .build(),
import org.junit.runners.JUnit4;
    startXdsDepManager();
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_EDS, ImmutableMap.of(
  @Test
    when(helper.getSynchronizationContext()).thenReturn(syncContext);
    when(helper.getScheduledExecutorService()).thenReturn(fakeClock.getScheduledExecutorService());
    ClusterImplConfig childLbConfig = (ClusterImplConfig) childBalancer.config;
          .setName(CLUSTER)
        .isEqualTo("cds_experimental");
  }
    PickResult result = pickerCaptor.getValue().pickSubchannel(mock(PickSubchannelArgs.class));
      upstreamError = error;
    assertThat(childBalancers).hasSize(1);
 * You may obtain a copy of the License at

        eq(ConnectivityState.TRANSIENT_FAILURE), pickerCaptor.capture());
@RunWith(JUnit4.class)
    startXdsDepManager();
import io.grpc.Attributes;
  }
        (ClusterImplConfig) childBalancers.get(1).config;
            (PriorityLoadBalancerProvider.PriorityLbConfig) childBalancer.config;
    SynchronizationContext syncContext = new SynchronizationContext((t, e) -> {

            .addThresholds(CircuitBreakers.Thresholds.newBuilder()
    Cluster cluster = Cluster.newBuilder()
    String cluster1 = "cluster-01.googleapis.com";

import io.grpc.xds.internal.security.CommonTlsContextTestsUtil;
import static io.grpc.xds.XdsTestControlPlaneService.ADS_TYPE_URL_RDS;
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_LDS, ImmutableMap.of(
          .setEdsConfig(ConfigSource.newBuilder()
          if (!xdsConfig.hasValue()) {
            .addPolicies(Policy.newBuilder()
import org.mockito.Captor;
          .build()));
            childLbConfig.childConfigs.get(cluster3);
 * Licensed under the Apache License, Version 2.0 (the "License");
    public boolean isAvailable() {
    lbRegistry.register(cdsLoadBalancerProvider);
        .setCircuitBreakers(CircuitBreakers.newBuilder()
  }
  private final class FakeLoadBalancer extends LoadBalancer {
  public final GrpcCleanupRule cleanupRule = new GrpcCleanupRule();
    fakeClock.forwardTime(10, TimeUnit.MINUTES);
 *     http://www.apache.org/licenses/LICENSE-2.0
        cluster3, EDS_CLUSTER.toBuilder()
  }
    private final String name;
          InProcessChannelBuilder
  public void discoverTopLevelCluster() {
import static org.mockito.Mockito.mock;
 *
import io.grpc.util.GracefulSwitchLoadBalancerAccessor;
                    .setTypeUrl("type.googleapis.com/ring_hash_experimental")
import io.envoyproxy.envoy.extensions.clusters.aggregate.v3.ClusterConfig;
import static org.mockito.Mockito.never;
    assertThat(childBalancer.name).isEqualTo(PRIORITY_POLICY_NAME);
        .setEdsClusterConfig(Cluster.EdsClusterConfig.newBuilder()
    Status unavailable = Status.UNAVAILABLE.withDescription(expectedDescription);
import io.grpc.inprocess.InProcessChannelBuilder;
    startXdsDepManager(new CdsConfig(CLUSTER));
      serverInfo -> new GrpcXdsTransportFactory.GrpcXdsTransport(
    Status status = Status.UNAVAILABLE.withDescription(expectedDescription);
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, ImmutableMap.of(
  private final FakeClock fakeClock = new FakeClock();
          .setLbPolicy(Cluster.LbPolicy.RING_HASH)
          .build(),
  }
      Arrays.asList("control-plane.example.com"),
                .set(XdsAttributes.XDS_CONFIG, xdsConfig.getValue())
        .setType(Cluster.DiscoveryType.EDS)
    Cluster cluster = Cluster.newBuilder()
    startXdsDepManager();
          .setServiceName(EDS_SERVICE_NAME)
    assertThat(childLbConfig.cluster).isEqualTo(CLUSTER);
          .setServiceName(EDS_SERVICE_NAME)
          .setName(CLUSTER)
                .build())))
                .addThresholds(CircuitBreakers.Thresholds.newBuilder()
        // CLUSTER (aggr.) -> [cluster1 (aggr.), cluster2 (logical DNS), cluster3 (EDS)]
    public void shutdown() {
        (ClusterImplConfig) childBalancers.get(0).config;
    }
  @Test

    assertThat(childBalancers).hasSize(1);
  @Test
    LoadBalancer lb = this.loadBalancer;
import org.junit.After;
  }
        .start());

import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.UpstreamTlsContext;
            .setCircuitBreakers(CircuitBreakers.newBuilder()
import org.mockito.junit.MockitoRule;
        .setName(CLUSTER)
  private static final String CLUSTER = "cluster-foo.googleapis.com";
    });
    assertThat(childLbConfig.maxConcurrentRequests).isEqualTo(100L);
    startXdsDepManager();
import io.grpc.xds.client.XdsClient;
    assertPickerStatus(pickerCaptor.getValue(), unavailable);
                  .setPriority(RoutingPriority.DEFAULT)
    public LoadBalancer newLoadBalancer(Helper helper) {

    lb.shutdown();
import static io.grpc.xds.XdsLbPolicies.PRIORITY_POLICY_NAME;

        });
          .setServiceName(EDS_SERVICE_NAME)
              .setTypedExtensionConfig(TypedExtensionConfig.newBuilder()
      return Status.OK;
  public void aggregateCluster_noChildren() {
    }
        .setDefaultPort(8080)
    assertThat(childBalancers).hasSize(1);
        .addService(controlPlaneService)

            .forName(serverInfo.target())
        Map<String, ?> rawLoadBalancingPolicyConfig) {
/**
import static org.mockito.ArgumentMatchers.eq;
        + "Details: Resource " + CLUSTER + " does not exist nodeID: " + NODE_ID;
import io.envoyproxy.envoy.config.core.v3.Address;
    this.loadBalancer = null; // Must avoid calling acceptResolvedAddresses after shutdown
  private void startXdsDepManager() {
  private final XdsClient xdsClient = XdsTestUtils.createXdsClient(
                .setTypedConfig(Any.pack(TypedStruct.newBuilder()

  }
  private ArgumentCaptor<SubchannelPicker> pickerCaptor;
    String cluster2 = "cluster-02.googleapis.com";
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, ImmutableMap.of(CLUSTER, cluster));
    cleanupRule.register(InProcessServerBuilder
import java.util.ArrayList;
  public void unknownLbProvider() {
        .setName(CLUSTER)
import io.envoyproxy.envoy.config.core.v3.TypedExtensionConfig;
          .setName(cluster2)
  @Test
                .setName("envoy.clusters.aggregate")
              .setAttributes(Attributes.newBuilder()
          }
              .setAddresses(Collections.emptyList())
        .setName(CLUSTER)
    assertThat(actualStatus.getDescription()).contains("Invalid 'minRingSize'");
            .build()),
          new WrrLocalityLoadBalancerProvider()));
    assertThat(actualStatus.getCode()).isEqualTo(expectedStatus.getCode());
            .getPolicyName())
      throw new AssertionError(e);
      config = resolvedAddresses.getLoadBalancingPolicyConfig();
  }
    startXdsDepManager(new CdsConfig(clusterName, /*dynamic=*/ true));

    ClusterImplConfig cluster2ImplConfig =
    FakeLoadBalancer childBalancer = Iterables.getOnlyElement(childBalancers);
          .setEdsConfig(ConfigSource.newBuilder()
    assertThat(actualStatus.getDescription())
              .build());
                    .addClusters(cluster2)
        .setType(Cluster.DiscoveryType.EDS)
      }
        .build()
import io.envoyproxy.envoy.config.cluster.v3.Cluster;
    verify(helper).updateBalancingState(
            "127.0.0.1", "", 1234, EDS_SERVICE_NAME)));
      if (configParsingDelegate != null) {
  }
        .setCircuitBreakers(CircuitBreakers.newBuilder()
    startXdsDepManager();
            .addPolicies(Policy.newBuilder()
        .setName(clusterName)
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
import io.envoyproxy.envoy.config.core.v3.ConfigSource;
    assertThat(childBalancers).hasSize(1);
    CdsLoadBalancerProvider cdsLoadBalancerProvider = new CdsLoadBalancerProvider(lbRegistry);
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, ImmutableMap.of(CLUSTER, EDS_CLUSTER));
import io.envoyproxy.envoy.config.endpoint.v3.LocalityLbEndpoints;
            .addThresholds(CircuitBreakers.Thresholds.newBuilder()
            .setAds(AggregatedConfigSource.newBuilder())))
                      .setPortValue(1111)))))))
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, ImmutableMap.of(
                    .setValue(Struct.getDefaultInstance())
    assertThat(actualStatus.getCode()).isEqualTo(Status.Code.UNAVAILABLE);

    assertThat(actualStatus.getCode()).isEqualTo(Status.Code.UNAVAILABLE);
    xdsDepManager.start(
 *
      return balancer;
  private static final String EDS_SERVICE_NAME = "backend-service-1.googleapis.com";
        .build();
            .addEndpoints(LocalityLbEndpoints.newBuilder()
    public void handleNameResolutionError(Status error) {
import io.grpc.xds.ClusterImplLoadBalancerProvider.ClusterImplConfig;
        .setLoadBalancingPolicy(LoadBalancingPolicy.newBuilder()

    lbRegistry.register(new FakeLoadBalancerProvider("wrr_locality_experimental",
                .build())))
import org.junit.Rule;
          .setServiceName(EDS_SERVICE_NAME)
import io.grpc.SynchronizationContext;
    startXdsDepManager();
        .build();
    }
