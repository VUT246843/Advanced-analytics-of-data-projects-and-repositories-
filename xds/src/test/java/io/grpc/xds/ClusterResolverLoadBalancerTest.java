          .setPriority(1)
  }
    assertThat(childBalancer.name).isEqualTo(PRIORITY_POLICY_NAME);
  public void tearDown() throws Exception {
    startXdsDepManager();
        .setClusterName(EDS_SERVICE_NAME)
        "wrr_locality_experimental");

import org.junit.Before;
import io.envoyproxy.envoy.config.core.v3.Metadata;
    ClusterLoadAssignment clusterLoadAssignment = ClusterLoadAssignment.newBuilder()
        .addEndpoints(LocalityLbEndpoints.newBuilder()
    assertThat(outlier.successRateEjection.enforcementPercentage).isEqualTo(81);
          .setLoadBalancingWeight(UInt32Value.of(50))
        eq(ConnectivityState.TRANSIENT_FAILURE), pickerCaptor.capture());
    return new EquivalentAddressGroup(newInetSocketAddress(ip, port));
  private final XdsClient xdsClient = XdsTestUtils.createXdsClient(
        GracefulSwitchLoadBalancerAccessor.getChildProvider(wrrLocalityConfig1.childConfig);
    loadBalancer.shutdown();
  private final FakeClock fakeClock = new FakeClock();
    // Check the non-rewritten address
      .setEdsClusterConfig(Cluster.EdsClusterConfig.newBuilder()
        Status ret = listener.onResult2(ResolutionResult.newBuilder()
    assertThat(
        GracefulSwitchLoadBalancerAccessor.getChildConfig(priorityChildConfig.childConfig);
    public void handleNameResolutionError(Status error) {
        Arrays.asList(
        .build();
  @Test
        .setLocality(locality)
    PriorityLbConfig priorityLbConfig = (PriorityLbConfig) childBalancer.config;
 * You may obtain a copy of the License at
    }
      resolvers.remove(this);
  }
          .addLbEndpoints(newSocketLbEndpoint("127.0.0.1", 8080))
  }
      childBalancers.remove(this);
        .setClusterName(EDS_SERVICE_NAME)
  }
        assertThat(eag.getAttributes().get(io.grpc.xds.XdsAttributes.ATTR_LOCALITY_WEIGHT))
    LoadStatsManager2.isEnabledOrcaLrsPropagation = true;
            .get(XdsInternalAttributes.ATTR_ADDRESS_NAME)).isEqualTo("hostname1");
            throw new AssertionError("" + xdsConfig.getStatus());
          EDS_SERVICE_NAME, edsUpdates.next()));
import io.envoyproxy.envoy.extensions.transport_sockets.http_11_proxy.v3.Http11ProxyUpstreamTransport;
        .isEqualTo(CdsLoadBalancer2.pickFirstWeightedShuffling ? 0x0AAAAAAA /* 1/12 */ : 10);
    private Object config;
  }
            createEndpoints(LOCALITY2, 0)));
import io.envoyproxy.envoy.config.core.v3.SocketAddress;
    assertThat(outlier.failurePercentageEjection.enforcementPercentage).isEqualTo(83);
import com.google.protobuf.Any;

    ClusterLoadAssignment clusterLoadAssignment = ClusterLoadAssignment.newBuilder()
  private static final Cluster LOGICAL_DNS_CLUSTER = Cluster.newBuilder()
    // Get the rewritten address
                "type.googleapis.com/" + Http11ProxyUpstreamTransport.getDescriptor().getFullName())


    FakeLoadBalancer childBalancer = Iterables.getOnlyElement(childBalancers);
    }
    assertThat(priorityChildConfig2.ignoreReresolution).isTrue();


    String expectedDescription = "Error retrieving CDS resource " + CLUSTER + ": NOT_FOUND. "
    FakeLoadBalancer childBalancer = Iterables.getOnlyElement(childBalancers);
          .addLbEndpoints(newSocketLbEndpoint("127.0.0.2", 8080)))
            createEndpoints(LOCALITY1, 0),
            .build()),
    XdsClusterResource.isEnabledXdsHttpConnect = originalIsEnabledXdsHttpConnect;

import io.grpc.HttpConnectProxiedSocketAddress;
    public void shutdown() {
      Arrays.asList("control-plane.example.com"),
    assertClusterImplConfig(clusterImplConfig1, CLUSTER, EDS_SERVICE_NAME, null, null,
    verify(helper, never()).updateBalancingState(eq(ConnectivityState.TRANSIENT_FAILURE), any());
    }
        .isEqualTo(CLUSTER_IMPL_POLICY_NAME);
import static org.mockito.Mockito.verify;
    assertThat(addr.getAddresses())
            return;
    assertThat(GracefulSwitchLoadBalancerAccessor.getChildProvider(priorityChildConfig.childConfig)

        .setClusterName(EDS_SERVICE_NAME)
  @Test
    }
      return null;
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, ImmutableMap.of());
    WrrLocalityConfig wrrLocalityConfig = (WrrLocalityConfig)
      return Status.OK;
          .setLocality(LOCALITY2)
          .addLbEndpoints(newSocketLbEndpoint("127.0.0.1", 8080))
    return LocalityLbEndpoints.newBuilder()

          .addLbEndpoints(newSocketLbEndpoint("127.0.0.2", 8080)))
        null, Collections.emptyList(), WRR_LOCALITY_POLICY_NAME);
  }
        .build();
  @Test
          .addLbEndpoints(newSocketLbEndpoint("127.0.0.2", 8000)))
    xdsDepManager.start(
    assertThat(resolver.refreshCount).isEqualTo(0);
    FakeLoadBalancer childBalancer = Iterables.getOnlyElement(childBalancers);
    private final String policyName;


import io.grpc.util.OutlierDetectionLoadBalancerProvider;
    PriorityLbConfig priorityLbConfig = (PriorityLbConfig) childBalancer.config;
        BackendMetricPropagation.fromMetricSpecs(metricSpecs);
  @Test

          .addLbEndpoints(newSocketLbEndpoint("127.0.0.1", 8080)))
    assertAddressesEqual(
import java.net.URI;
            .setEnforcingFailurePercentage(UInt32Value.of(83))
        .directExecutor()
  }
        GracefulSwitchLoadBalancerAccessor.getChildConfig(priorityChildConfig2.childConfig);
    startXdsDepManager();
    lbRegistry.register(new FakeLoadBalancerProvider(CLUSTER_IMPL_POLICY_NAME));
 *
        .isEqualTo(CLUSTER_IMPL_POLICY_NAME);
import io.grpc.LoadBalancer.PickResult;
    ClusterLoadAssignment clusterLoadAssignment = ClusterLoadAssignment.newBuilder()
          }
  public void cdsMissing_handledDirectly() {
import io.envoyproxy.envoy.config.endpoint.v3.LbEndpoint;
  private XdsDependencyManager xdsDepManager;
  @Test
 *
import io.grpc.xds.internal.XdsInternalAttributes;
    String priority2 = CLUSTER + "[child2]";
        CLUSTER, EDS_CLUSTER));
    startXdsDepManager(new CdsConfig(CLUSTER));
      xdsDepManager.shutdown();
        .addEndpoints(LocalityLbEndpoints.newBuilder()
    protected void deliverEndpointAddresses(List<EquivalentAddressGroup> addresses) {
import io.envoyproxy.envoy.config.core.v3.HealthStatus;
        .get(XdsInternalAttributes.ATTR_ADDRESS_NAME)).isEqualTo(DNS_HOST_NAME + ":9000");
          }
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
    PriorityChildConfig priorityChildConfig2 = priorityLbConfig.childConfigs.get(priority2);

        Arrays.asList(createEndpoints(LOCALITY1, 0)),
            .setAds(AggregatedConfigSource.newBuilder())))
        .setSynchronizationContext(syncContext)
import com.google.protobuf.UInt64Value;
          .setLocality(LOCALITY2)
        GracefulSwitchLoadBalancerAccessor.getChildConfig(priorityChildConfig.childConfig);
import io.grpc.xds.client.BackendMetricPropagation;
    }
          throw new AssertionError(e);
import static java.util.stream.Collectors.toList;
  @Test
    public String getDefaultScheme() {
    @Override
import io.grpc.xds.CdsLoadBalancerProvider.CdsConfig;
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, ImmutableMap.of(
      syncContext.execute(() -> {
      if (locality.equals(locality1)) {
        .isEqualTo(Arrays.asList(newInetSocketAddress("127.0.0.1", 8080)));
    resolver.deliverError(status);
          .setLoadBalancingWeight(UInt32Value.of(100))
    // Assert that the proxy address is correctly set from locality metadata
        GracefulSwitchLoadBalancerAccessor.getChildConfig(priorityChildConfig.childConfig);
    public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_EDS, ImmutableMap.of(
      // trigger does not exist timer, so broken config is more obvious
        (HttpConnectProxiedSocketAddress) rewrittenAddress;
    }
            createEndpoints(LOCALITY1, 0),
  @Test
    @Override
    assertThat(outlier.failurePercentageEjection.threshold).isEqualTo(82);
        .setHealthStatus(HealthStatus.HEALTHY);
    assertThat(proxiedSocket.getProxyAddress()).isEqualTo(newInetSocketAddress("127.0.0.2", 8081));
        EDS_SERVICE_NAME, clusterLoadAssignment));
import java.util.ArrayList;

import static io.grpc.xds.XdsTestControlPlaneService.ADS_TYPE_URL_RDS;
    XdsClusterResource.isEnabledXdsHttpConnect = true;
    @Override

    }
    startXdsDepManager();
      this.name = name;
  }
    FakeLoadBalancer childBalancer = Iterables.getOnlyElement(childBalancers);
  }
import io.grpc.util.OutlierDetectionLoadBalancer.OutlierDetectionLoadBalancerConfig;
  }
      return policyName;
    FakeNameResolver resolver = assertResolverCreated("/" + DNS_HOST_NAME + ":9000");
    }
        .setLbPolicy(Cluster.LbPolicy.ROUND_ROBIN)
        childBalancer.addresses);
    ClusterLoadAssignment clusterLoadAssignment = ClusterLoadAssignment.newBuilder()
    public NameResolver newNameResolver(URI targetUri, NameResolver.Args args) {
  @SuppressWarnings("AddressSelection")

        .build();
        .isEqualTo(childPolicy);
      .setType(Cluster.DiscoveryType.EDS)
import io.grpc.StatusOr;
  public void edsUpdatePriorityName_swapTwoPriorities() {
    // Assert that the target address is the original address
    xdsDepManager = new XdsDependencyManager(
            .isEqualTo(30);

    return Address.newBuilder()
          .setLocality(LOCALITY1)
    assertThat(((PriorityLbConfig) childBalancer.config).priorities).hasSize(1);
    assertThat(outlier.successRateEjection.requestVolume).isEqualTo(108);
    }
    LoadStatsManager2.isEnabledOrcaLrsPropagation = true;
            .setMaximumRingSize(UInt64Value.of(100))
    PriorityChildConfig priorityChildConfig =
        .setTransportSocket(TransportSocket.newBuilder()
        SERVER_NAME,
  private class FakeNameResolver extends NameResolver {

      throws Exception {
  @Test

  private boolean originalIsEnabledXdsHttpConnect;
      assertThat(eag.getAttributes().get(io.grpc.xds.XdsAttributes.ATTR_LOCALITY))
  }
  private final List<FakeLoadBalancer> childBalancers = new ArrayList<>();
        .setScheduledExecutorService(fakeClock.getScheduledExecutorService())
          .addLbEndpoints(newSocketLbEndpoint("127.0.1.1", 8080)
    PriorityChildConfig priorityChildConfig =

      List<EquivalentAddressGroup> expected, List<EquivalentAddressGroup> actual) {
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_EDS, ImmutableMap.of(
  @After
  }
import io.grpc.xds.RingHashLoadBalancer.RingHashConfig;
    assertThat(
          .setLocality(LOCALITY1)
  private class FakeNameResolverProvider extends NameResolverProvider {
  public void edsUpdatePriorityName_addOnePriority() {
        (ClusterImplConfig) GracefulSwitchLoadBalancerAccessor.getChildConfig(outlier.childConfig),
    assertThat(childBalancer.addresses.get(0).getAttributes()
    // Endpoints in LOCALITY1 have no endpoint-level weight specified, so all endpoints within
          .setLocality(LOCALITY1)
        .setOutlierDetection(OutlierDetection.newBuilder()
  private Helper helper;
            createEndpoints(LOCALITY3, 0),
        .setChannelLogger(mock(ChannelLogger.class))
import io.envoyproxy.envoy.config.endpoint.v3.ClusterLoadAssignment;

    assertThat(priorityLbConfig.priorities).containsExactly(CLUSTER + "[child1]");
        .addEndpoints(LocalityLbEndpoints.newBuilder()
    assertThat(outlier.failurePercentageEjection).isNull();

    public void shutdown() {
public class ClusterResolverLoadBalancerTest {
    LoadBalancerProvider childProvider1 =
    assertThat(clusterImplConfig.backendMetricPropagation).isEqualTo(backendMetricPropagation);
import com.google.protobuf.UInt32Value;
  @Test
    FakeLoadBalancer childBalancer = Iterables.getOnlyElement(childBalancers);
    assertThat(childBalancers).hasSize(1);
      childBalancers.add(balancer);
    HttpConnectProxiedSocketAddress proxiedSocket =
            createEndpoints(LOCALITY2, 1),
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, ImmutableMap.of(
import com.google.common.collect.Iterables;
@RunWith(JUnit4.class)
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_EDS, ImmutableMap.of(
          .addLbEndpoints(newSocketLbEndpoint("127.0.0.1", 8080)
            .setFailurePercentageRequestVolume(UInt32Value.of(112)))
        + "Details: Timed out waiting for resource " + CLUSTER + " from xDS server nodeID: node-id";
            .setHealthStatus(HealthStatus.UNHEALTHY))
    Status actualStatus = result.getStatus();
import io.grpc.Attributes;
    assertThat(clusterImplConfig.backendMetricPropagation).isEqualTo(backendMetricPropagation);
 * limitations under the License.
  }
    verify(helper).updateBalancingState(
    assertThat(actualStatus.getDescription()).isEqualTo(expectedStatus.getDescription());
        GracefulSwitchLoadBalancerAccessor.getChildConfig(priorityChildConfig1.childConfig);
    assertThat(childBalancers).hasSize(1);

            CLUSTER + "[child3]"),
            .setClusterName(EDS_SERVICE_NAME)
        .addEndpoints(LocalityLbEndpoints.newBuilder()
      return balancer;
        .build();
    private final Helper helper;

    startXdsDepManager();
import io.envoyproxy.envoy.config.core.v3.Address;
        new FakeLoadBalancerProvider("pick_first")); // needed by logical_dns
        null, Collections.emptyList(), WRR_LOCALITY_POLICY_NAME);
            createEndpoints(LOCALITY2, 0),
        eq(ConnectivityState.TRANSIENT_FAILURE), pickerCaptor.capture());
import org.junit.runner.RunWith;
import io.grpc.NameResolverRegistry;
          .addLbEndpoints(newSocketLbEndpoint("127.0.0.1", 8000)))
  private static final Locality LOCALITY3 = Locality.newBuilder()
    assertThat(outlier.maxEjectionPercent).isEqualTo(80);
  }
        .build()
        });
        EDS_SERVICE_NAME, clusterLoadAssignment));
        Arrays.asList(createEndpoints(LOCALITY1, 0), createEndpoints(LOCALITY2, 1)));
    assertThat(childBalancers).hasSize(1);
    java.net.SocketAddress rewrittenAddress = childBalancer.addresses.get(0).getAddresses().get(0);
      config = resolvedAddresses.getLoadBalancingPolicyConfig();
  public void cdsRevoked_handledDirectly() {
    assertThat(config.dropCategories).isEqualTo(dropCategories);
      .setName(CLUSTER)
    verify(helper, never()).updateBalancingState(eq(ConnectivityState.TRANSIENT_FAILURE), any());
import io.envoyproxy.envoy.config.cluster.v3.Cluster;
        .withDescription("No usable endpoint from cluster: " + CLUSTER);
      .build();
    }
      controlPlaneService.setXdsConfig(ADS_TYPE_URL_EDS, ImmutableMap.of(
        .isEqualTo(CdsLoadBalancer2.pickFirstWeightedShuffling ? 0x0AAAAAAA /* 1/12 */ : 10);
    assertThat(addr2.getAddresses())
    assertThat(childBalancers).hasSize(0);  // Graceful switch handles it, so no child policies yet
  private static void assertAddressesEqual(
            .setEnforcingFailurePercentage(UInt32Value.of(0)))
              .setAddress(newAddress("127.0.0.1", 8000)))))
      .setRegion("test-region-3")
          .setLoadBalancingWeight(UInt32Value.of(100))
import static org.mockito.Mockito.never;
        childBalancer.addresses.get(0).getAttributes()

import com.google.common.collect.ImmutableMap;
import io.grpc.xds.client.Bootstrapper.ServerInfo;
        .getPolicyName())
 * you may not use this file except in compliance with the License.
  @Test
      io.grpc.xds.client.Locality locality =
            createEndpoints(LOCALITY2, 1)),

      return true;
    assertThat(proxiedSocket.getTargetAddress()).isEqualTo(newInetSocketAddress("127.0.0.1", 8080));
import io.grpc.ChannelLogger;

    FakeLoadBalancer childBalancer = Iterables.getOnlyElement(childBalancers);
    PriorityLbConfig priorityLbConfig = (PriorityLbConfig) childBalancer.config;
  private final NameResolverRegistry nsRegistry = new NameResolverRegistry();
        eq(ConnectivityState.TRANSIENT_FAILURE), pickerCaptor.capture());
    verifyEdsPriorityNames(Arrays.asList(CLUSTER + "[child2]"),


    }
    assertThat(childBalancer.name).isEqualTo(PRIORITY_POLICY_NAME);
          .setLocality(LOCALITY1)
import java.util.Arrays;
        .isEqualTo(CLUSTER_IMPL_POLICY_NAME);
    return resolver;
  }
    assertPicker(pickerCaptor.getValue(), expectedError, null);
        .build();
              .putTypedFilterMetadata(
    }
import io.grpc.EquivalentAddressGroup;
        = expected.stream().map(EquivalentAddressGroup::getAddresses).collect(toList());
    String expectedDescription = "Error retrieving EDS resource " + EDS_SERVICE_NAME
        EDS_SERVICE_NAME, clusterLoadAssignment));
      .setZone("test-zone-2")
  }
        GracefulSwitchLoadBalancerAccessor.getChildConfig(priorityChildConfig.childConfig);
    ClusterLoadAssignment clusterLoadAssignment = ClusterLoadAssignment.newBuilder()
          .setLocality(LOCALITY1)
          .addLbEndpoints(newSocketLbEndpoint("127.0.0.1", 8000)
    assertThat(outlier.successRateEjection.stdevFactor).isEqualTo(105);
    }
  public void onlyEdsClusters_resourceNeverExist_returnErrorPicker() {
      .setSubZone("test-subzone-1")
    assertThat(childBalancers).isEmpty();
import io.grpc.xds.PriorityLoadBalancerProvider.PriorityLbConfig.PriorityChildConfig;
  @Test
    cleanupRule.register(InProcessServerBuilder
        .isEqualTo(CdsLoadBalancer2.pickFirstWeightedShuffling ? 0x6AAAAAAA /* 5/6 */ : 50 * 60);
  }
        GracefulSwitchLoadBalancerAccessor.getChildProvider(wrrLocalityConfig2.childConfig);
    assertThat(GracefulSwitchLoadBalancerAccessor.getChildProvider(priorityChildConfig.childConfig)
      }
    assertThat(outlier.successRateEjection).isNull();
  public void edsUpdatePriorityName_twoPriorities() {
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_EDS, ImmutableMap.of());
    verify(helper, never()).updateBalancingState(eq(ConnectivityState.TRANSIENT_FAILURE), any());
    for (EquivalentAddressGroup eag : childBalancer.addresses) {
            .forName(serverInfo.target())
    public void refresh() {
    assertThat(childProvider2.getPolicyName()).isEqualTo("round_robin");
    FakeLoadBalancer childBalancer = Iterables.getOnlyElement(childBalancers);
          .getPolicyName())
        Arrays.asList(
    resolver.deliverEndpointAddresses(Arrays.asList(
import org.mockito.Mock;
  @SuppressWarnings("unchecked")
        .isEqualTo(Arrays.asList(newInetSocketAddress("127.0.0.1", 8080)));
  public void endpointAddressRewritten_whenProxyMetadataIsInEndpointMetadata() {
import io.grpc.ConnectivityState;
    boolean originalVal = LoadStatsManager2.isEnabledOrcaLrsPropagation;
        .addAllLrsReportEndpointMetrics(metricSpecs)

        .setServiceConfigParser(mock(ServiceConfigParser.class))
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, ImmutableMap.of(
        CLUSTER, cluster));

        .setOutlierDetection(OutlierDetection.newBuilder()

  public void onlyLogicalDnsCluster_endpointsResolved() {
        .setEndpoint(Endpoint.newBuilder()
        assertThat(ret.getCode()).isEqualTo(Status.Code.OK);
    PriorityChildConfig priorityChildConfig = priorityLbConfig.childConfigs.get(priority);
 * distributed under the License is distributed on an "AS IS" BASIS,
          .setAddress(newAddress(ip, port)))
                .set(io.grpc.xds.XdsAttributes.XDS_CLUSTER_SUBSCRIPT_REGISTRY, xdsDepManager)
      fakeClock);
          .setLocality(LOCALITY2)
import static org.mockito.ArgumentMatchers.eq;
        .build();
          .addLbEndpoints(newSocketLbEndpoint("127.0.0.2", 8000)))
import static io.grpc.xds.XdsLbPolicies.PRIORITY_POLICY_NAME;
    assertThat(addr1.getAddresses())
    verify(helper, never()).updateBalancingState(eq(ConnectivityState.TRANSIENT_FAILURE), any());
import static org.mockito.Mockito.mock;
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, ImmutableMap.of(
  public void edsClustersWithRingHashEndpointLbPolicy_oppositePickFirstWeightedShuffling()
    @Override
    PriorityLbConfig priorityLbConfig = (PriorityLbConfig) childBalancer.config;
      shutdown = true;
      xdsDepManager.requestReresolution();
          .setLoadBalancingWeight(UInt32Value.of(10))
        Iterables.getOnlyElement(priorityLbConfig.childConfigs.values());
    protected void deliverError(Status error) {
        childBalancer.addresses);

    assertThat(childBalancers).isEmpty();
          .setLoadBalancingWeight(UInt32Value.of(100))
  private void startXdsDepManager() {
    EquivalentAddressGroup addr1 = childBalancer.addresses.get(0);
        GracefulSwitchLoadBalancerAccessor.getChildConfig(clusterImplConfig.childConfig);
          .addLbEndpoints(newSocketLbEndpoint("127.0.0.1", 8000)
    verify(helper).updateBalancingState(
      this.targetUri = targetUri;
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_EDS, ImmutableMap.of(
    verify(helper, never()).updateBalancingState(eq(ConnectivityState.TRANSIENT_FAILURE), any());
            .setAddress(ip)
        .setPriority(priority)
  private static final Cluster EDS_CLUSTER = Cluster.newBuilder()
    nsRegistry.register(new FakeNameResolverProvider());
        CLUSTER, cluster));
        args);
    PickResult result = picker.pickSubchannel(mock(PickSubchannelArgs.class));

            .addLbEndpoints(newSocketLbEndpoint(DNS_HOST_NAME, 9000))))
          .addLbEndpoints(newSocketLbEndpoint("127.0.0.1", 8080))
      FakeLoadBalancer balancer = new FakeLoadBalancer(policyName, helper);
            createEndpoints(LOCALITY3, 2)));
    WrrLocalityConfig wrrLocalityConfig1 = (WrrLocalityConfig)

  }
    LoadBalancerProvider childProvider =
                      .setAddressesOrError(StatusOr.fromStatus(error)).build()));
    startXdsDepManager();
    assertPicker(pickerCaptor.getValue(), expectedError, null);

        .addEndpoints(LocalityLbEndpoints.newBuilder()
  @SuppressWarnings("unchecked")
    startXdsDepManager();
    // Has two localities with different priorities
            .setPortValue(port));
            .setSuccessRateMinimumHosts(UInt32Value.of(107))
      .setZone("test-zone-3")
    assertThat(childBalancers).hasSize(1);
    assertThat(childBalancers).hasSize(1);
    }
    doAnswer((inv) -> {


          .setLocality(LOCALITY1)
    startXdsDepManager();
          InProcessChannelBuilder
        "my-route", XdsTestUtils.buildRouteConfiguration(SERVER_NAME, "my-route", CLUSTER)));
    assertThat(outlier.baseEjectionTimeNanos).isEqualTo(102);
        eq(ConnectivityState.TRANSIENT_FAILURE), pickerCaptor.capture());
            .build())
    startXdsDepManager();
    protected boolean isAvailable() {
    startXdsDepManager();
        syncContext,
        LOCALITY1.getRegion(), LOCALITY1.getZone(), LOCALITY1.getSubZone());
import org.mockito.junit.MockitoJUnit;
        EDS_SERVICE_NAME, clusterLoadAssignment));
      .setName(CLUSTER)
              .setAddresses(Collections.emptyList())
        .build();
      serverInfo -> new GrpcXdsTransportFactory.GrpcXdsTransport(
    @Override

    lbRegistry.register(
  public void outlierDetection_fullConfig() {
import io.grpc.xds.Endpoints.DropOverload;
    PriorityLbConfig priorityLbConfig = (PriorityLbConfig) childBalancer.config;

    assertThat(childBalancers).hasSize(1);
  }
    startXdsDepManager();
  public void logicalDnsLookupFailed_failsRpcs() {
    assertThat(

    protected int priority() {
            createEndpoints(LOCALITY3, 2)),
  public void handleEdsResource_noHealthyEndpoint() {
    @Override
  @Test
    public int getPriority() {

import io.envoyproxy.envoy.config.cluster.v3.OutlierDetection;
    verify(helper, never()).updateBalancingState(eq(ConnectivityState.TRANSIENT_FAILURE), any());
    }
import static io.grpc.xds.XdsLbPolicies.WRR_LOCALITY_POLICY_NAME;
        @Override
      String childPolicy) {
      });
  }
    public String getServiceAuthority() {
  private static Address.Builder newAddress(String ip, int port) {
    // Get the rewritten address
    Cluster cluster = EDS_CLUSTER.toBuilder()
    HttpConnectProxiedSocketAddress proxiedSocket =
        GracefulSwitchLoadBalancerAccessor.getChildProvider(wrrLocalityConfig3.childConfig);
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_EDS, ImmutableMap.of(
    assertThat(childBalancers).isEmpty();
        .setLbPolicy(Cluster.LbPolicy.LEAST_REQUEST)
    Cluster cluster = EDS_CLUSTER.toBuilder()
        Arrays.asList(newInetSocketAddressEag("127.0.0.1", 8000)),
                "type.googleapis.com/" + Http11ProxyUpstreamTransport.getDescriptor().getFullName())

  /** Asserts two list of EAGs contains same addresses, regardless of attributes. */
            .addAllEndpoints(update)
            .get(io.grpc.xds.XdsAttributes.ATTR_LOCALITY_WEIGHT)).isEqualTo(100);
        .setClusterName(EDS_SERVICE_NAME)
        .addService(controlPlaneService)
        null, Collections.emptyList(), "ring_hash_experimental");
import io.grpc.xds.PriorityLoadBalancerProvider.PriorityLbConfig;
  }
    return new InetSocketAddress(ip, port);
    assertThat(resolvers).isEmpty();
  }
        childBalancer.addresses.get(0).getAddresses().get(0);
  private final class FakeLoadBalancer extends LoadBalancer {
          .setEdsConfig(ConfigSource.newBuilder()
    String priority1 = CLUSTER + "[child1]";
import io.envoyproxy.envoy.config.core.v3.AggregatedConfigSource;
    FakeNameResolver resolver = assertResolverCreated("/" + DNS_HOST_NAME + ":9000");
    PriorityChildConfig priorityChildConfig1 = priorityLbConfig.childConfigs.get(priority1);
        null, Collections.emptyList(), WRR_LOCALITY_POLICY_NAME);
    ClusterLoadAssignment clusterLoadAssignment = ClusterLoadAssignment.newBuilder()
    FakeLoadBalancer(String name, Helper helper) {
    Cluster cluster = EDS_CLUSTER.toBuilder()
    assertThat(childBalancer.addresses).hasSize(1);
    FakeLoadBalancerProvider(String policyName) {
            .setHealthStatus(HealthStatus.UNHEALTHY)))
 *     http://www.apache.org/licenses/LICENSE-2.0
    assertThat(ringHashConfig.minRingSize).isEqualTo(10L);
import io.grpc.LoadBalancer.ResolvedAddresses;


    }
import java.util.List;
    assertThat(addr1.getAttributes().get(io.grpc.xds.XdsAttributes.ATTR_SERVER_WEIGHT))
    @Override
import org.junit.Rule;
    assertThat(resolvers).hasSize(1);
import io.grpc.xds.client.XdsClient;
import io.grpc.LoadBalancer.Subchannel;
    String priority2 = CLUSTER + "[child2]";
  }
import io.grpc.testing.GrpcCleanupRule;
    assertPicker(pickerCaptor.getValue(), expectedError, null);
      @Nullable UpstreamTlsContext tlsContext, List<DropOverload> dropCategories,
    public boolean isAvailable() {


      this.policyName = policyName;
    assertThat(addr2.getAttributes().get(io.grpc.xds.XdsAttributes.ATTR_SERVER_WEIGHT))
    startXdsDepManager(cdsConfig, true);
  }
    }
    FakeNameResolver resolver = assertResolverCreated("/" + DNS_HOST_NAME + ":9000");
import io.grpc.LoadBalancer.SubchannelPicker;
        GracefulSwitchLoadBalancerAccessor.getChildConfig(clusterImplConfig.childConfig);
    assertThat(proxiedSocket.getProxyAddress()).isEqualTo(newInetSocketAddress("127.0.0.2", 8081));
        Collections.<DropOverload>emptyList(), "wrr_locality_experimental");
          .addLbEndpoints(newSocketLbEndpoint("127.0.0.3", 8082)))
            .setEnforcingSuccessRate(UInt32Value.of(0))
 * Copyright 2020 The gRPC Authors
        EDS_SERVICE_NAME, clusterLoadAssignment));
        .addEndpoints(LocalityLbEndpoints.newBuilder()
    if (forwardTime) {
import io.grpc.LoadBalancer.Helper;
    }
    assertClusterImplConfig(clusterImplConfig, CLUSTER, EDS_SERVICE_NAME, null, null,

        .build();
        .setClusterName(EDS_SERVICE_NAME)
    @Override
    assertThat(childBalancer.shutdown).isTrue();
      .setRegion("test-region-1")
          .addLbEndpoints(LbEndpoint.newBuilder()
 */
    CdsLoadBalancer2.pickFirstWeightedShuffling = !CdsLoadBalancer2.pickFirstWeightedShuffling;

  public void onlyLogicalDnsCluster_handleRefreshNameResolution() {
    }
  }
        xdsConfig -> {
    assertThat(priorityChildConfig.ignoreReresolution).isFalse();
    @Override
    private int refreshCount;
        .addEndpoints(LocalityLbEndpoints.newBuilder()
            .setMetadata(Metadata.newBuilder()
  }
    boolean original = CdsLoadBalancer2.pickFirstWeightedShuffling;
      .setZone("test-zone-1")
        .addLbEndpoints(newSocketLbEndpoint("127.0." + priority + ".1", 8080))
            .setFailurePercentageThreshold(UInt32Value.of(82))
      .build();
            newInetSocketAddress("127.0.2.1", 9000), newInetSocketAddress("127.0.2.2", 9000)))),
  private final List<FakeNameResolver> resolvers = new ArrayList<>();
import io.grpc.NameResolver;
          .setLocality(LOCALITY1)
    }
        Iterables.getOnlyElement(priorityLbConfig.childConfigs.values());
  @Rule
    verify(helper, never()).updateBalancingState(eq(ConnectivityState.TRANSIENT_FAILURE), any());
    verify(helper).updateBalancingState(

    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, ImmutableMap.of());
  @Before

      return 0;  // doesn't matter
    Cluster cluster = EDS_CLUSTER.toBuilder()

        EDS_SERVICE_NAME, edsUpdates.next()));
    Status expectedError = Status.UNAVAILABLE.withDescription(expectedDescription);
    verify(helper, never()).updateBalancingState(eq(ConnectivityState.TRANSIENT_FAILURE), any());
        .addEndpoints(LocalityLbEndpoints.newBuilder()
    assertThat(rewrittenAddress).isInstanceOf(HttpConnectProxiedSocketAddress.class);
    assertThat(((PriorityLbConfig) childBalancer.config).priorities).containsExactly(priority2);
        Arrays.asList(new EquivalentAddressGroup(Arrays.asList(

            .setBaseEjectionTime(Duration.newBuilder().setNanos(102))
      @Nullable Subchannel expectedSubchannel)  {
    assertThat(config.maxConcurrentRequests).isEqualTo(maxConcurrentRequests);
    @Override
    // Assert that the proxy address is correctly set
    // Simple case with one priority and one locality
    assertThat(resolver.targetUri.getPath()).isEqualTo(uriPath);


        CLUSTER, cluster));
        .setLoadBalancingWeight(UInt32Value.of(70))
          .setLoadBalancingWeight(UInt32Value.of(100))
  @Test
                Any.pack(newAddress("127.0.0.2", 8081).build()))))
        .isEqualTo(CLUSTER_IMPL_POLICY_NAME);
    // Simple case with one priority and one locality

    originalIsEnabledXdsHttpConnect = XdsClusterResource.isEnabledXdsHttpConnect;
    verify(helper).updateBalancingState(
import java.util.Collections;
  private CdsLoadBalancer2 loadBalancer;
  public void endpointAddressRewritten_whenProxyMetadataIsInLocalityMetadata() {
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_EDS, ImmutableMap.of(
      });
            .setLoadBalancingWeight(UInt32Value.of(60))))
    verify(helper).updateBalancingState(
    ClusterImplConfig clusterImplConfig = (ClusterImplConfig)
    Status expectedError = Status.UNAVAILABLE.withDescription(expectedDescription);
          .setLocality(LOCALITY1)
    BackendMetricPropagation backendMetricPropagation =
    childBalancer.helper.refreshNameResolution();
 * See the License for the specific language governing permissions and
      @Nullable String edsServiceName, ServerInfo lrsServerInfo, Long maxConcurrentRequests,
  public void edsMissing_failsRpcs() {
      .setRegion("test-region-2")
  private static EquivalentAddressGroup newInetSocketAddressEag(String ip, int port) {
  @SuppressWarnings("unchecked")
    assertThat(xdsClient.getSubscribedResourcesMetadataSnapshot().get()).isEmpty();

  private static final Locality LOCALITY2 = Locality.newBuilder()
          .addLbEndpoints(newSocketLbEndpoint("127.0.0.1", 8000)))
  private void verifyEdsPriorityNames(List<String> want, List<LocalityLbEndpoints>... updates) {
        .build();

    assertThat(rewrittenAddress).isInstanceOf(HttpConnectProxiedSocketAddress.class);
    Cluster cluster = EDS_CLUSTER.toBuilder()
  private final XdsTestControlPlaneService controlPlaneService = new XdsTestControlPlaneService();
        SERVER_NAME, ControlPlaneRule.buildClientListener(SERVER_NAME, "my-route")));
              .build());

        .addEndpoints(LocalityLbEndpoints.newBuilder()
  private static final String DNS_HOST_NAME = "dns-service.googleapis.com";
 * Licensed under the Apache License, Version 2.0 (the "License");

      return true;
  public void edsClustersEndpointHostname_addedToAddressAttribute() {
    assertThat(priorityLbConfig.priorities)
  @Test
    startXdsDepManager(new CdsConfig(CLUSTER), /* forwardTime= */ false);
        CLUSTER, cluster));
    private boolean shutdown;
  @Test
import org.junit.After;

    LoadStatsManager2.isEnabledOrcaLrsPropagation = originalVal;

            .setMaxEjectionTime(Duration.newBuilder().setNanos(103))
    assertThat(childProvider3.getPolicyName()).isEqualTo("round_robin");
          .addLbEndpoints(newSocketLbEndpoint("127.0.0.3", 8080)))

            .build())
    while (edsUpdates.hasNext()) {
          .setPriority(0)
    PriorityChildConfig priorityChildConfig =
        .map(update -> ClusterLoadAssignment.newBuilder()
    if (actualStatus.isOk()) {
      .build();
  private static void assertPicker(SubchannelPicker picker, Status expectedStatus,
        .build();
  @Test
            .setHealthStatus(HealthStatus.UNHEALTHY)))
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_EDS, ImmutableMap.of(
    FakeLoadBalancer childBalancer = Iterables.getOnlyElement(childBalancers);
  private final SynchronizationContext syncContext = new SynchronizationContext(
        = actual.stream().map(EquivalentAddressGroup::getAddresses).collect(toList());
        .build();
    PriorityLbConfig priorityLbConfig = (PriorityLbConfig) childBalancer.config;
    startXdsDepManager();

  }
    startXdsDepManager(new CdsConfig(CLUSTER), /* forwardTime= */ false);
        .build();
  public void edsClustersWithRingHashEndpointLbPolicy() throws Exception {
        .addEndpoints(LocalityLbEndpoints.newBuilder()
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_RDS, ImmutableMap.of(

    ClusterLoadAssignment clusterLoadAssignment = ClusterLoadAssignment.newBuilder()
    public LoadBalancer newLoadBalancer(Helper helper) {

  private static final String EDS_SERVICE_NAME = "backend-service-foo.googleapis.com";
          .setLoadBalancingWeight(UInt32Value.of(30))
            .putTypedFilterMetadata(
  }
    fakeClock.forwardTime(10, TimeUnit.MINUTES);
        .setNameResolverRegistry(nsRegistry)
            .setMaxEjectionPercent(UInt32Value.of(80))
 *

  private static LbEndpoint.Builder newSocketLbEndpoint(String ip, int port) {
    // Assert that the address was rewritten
    }
        + "Details: Resource " + CLUSTER + " does not exist nodeID: node-id";
    assertThat(resolver.refreshCount).isEqualTo(1);
        .addAllLrsReportEndpointMetrics(metricSpecs)
    List<String> metricSpecs = Arrays.asList("cpu_utilization");
        EDS_SERVICE_NAME, clusterLoadAssignment));
  }

    startXdsDepManager();
import static io.grpc.xds.XdsTestControlPlaneService.ADS_TYPE_URL_EDS;

      .setType(Cluster.DiscoveryType.LOGICAL_DNS)
    OutlierDetectionLoadBalancerConfig outlier = (OutlierDetectionLoadBalancerConfig)
        .isEqualTo(Arrays.asList(newInetSocketAddress("127.0.0.2", 8080)));
        CLUSTER, cluster));
    assertThat(outlier.intervalNanos).isEqualTo(101);
    assertPicker(pickerCaptor.getValue(), expectedStatus, null);
  private ArgumentCaptor<SubchannelPicker> pickerCaptor;
  @SuppressWarnings("unchecked")
  public void onlyEdsClusters_receivedEndpoints() {
import static io.grpc.xds.XdsTestControlPlaneService.ADS_TYPE_URL_CDS;
    assertThat(childBalancers).hasSize(1);
    assertThat(addr3.getAttributes().get(io.grpc.xds.XdsAttributes.ATTR_SERVER_WEIGHT))
      assertThat(result.getSubchannel()).isSameInstanceAs(expectedSubchannel);
  @Test

    // Proxy address in endpointMetadata, and no proxy in locality metadata
    EquivalentAddressGroup addr3 = childBalancer.addresses.get(2);
        eq(ConnectivityState.TRANSIENT_FAILURE), pickerCaptor.capture());
  private final class FakeLoadBalancerProvider extends LoadBalancerProvider {
  private void startXdsDepManager(final CdsConfig cdsConfig) {
import io.grpc.xds.client.LoadStatsManager2;
  private final LoadBalancerRegistry lbRegistry = new LoadBalancerRegistry();
          .setLocality(LOCALITY1)
      syncContext.execute(() -> listener.onResult2(ResolutionResult.newBuilder()
import io.grpc.internal.GrpcUtil;
    startXdsDepManager();
  }
    String expectedDescription = "Error retrieving CDS resource " + CLUSTER + ": NOT_FOUND. "
        }
    assertThat(childProvider.getPolicyName()).isEqualTo("least_request_experimental");

import io.grpc.xds.ClusterImplLoadBalancerProvider.ClusterImplConfig;
    assertThat(GracefulSwitchLoadBalancerAccessor.getChildProvider(priorityChildConfig1.childConfig)
      .setLoadAssignment(ClusterLoadAssignment.newBuilder()
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_EDS, ImmutableMap.of(
        .build();
          eag.getAttributes().get(io.grpc.xds.XdsAttributes.ATTR_LOCALITY);
        EDS_SERVICE_NAME, clusterLoadAssignment));
          if (loadBalancer == null) {
    verify(helper, never()).updateBalancingState(eq(ConnectivityState.TRANSIENT_FAILURE), any());
    return LbEndpoint.newBuilder()
import org.mockito.Captor;
            .setTypedConfig(Any.pack(Http11ProxyUpstreamTransport.getDefaultInstance())))
    assertThat(proxiedSocket.getTargetAddress()).isEqualTo(newInetSocketAddress("127.0.0.1", 8080));
    ClusterImplConfig clusterImplConfig = (ClusterImplConfig)
    ClusterLoadAssignment clusterLoadAssignment = ClusterLoadAssignment.newBuilder()
    verifyEdsPriorityNames(Arrays.asList(CLUSTER + "[child3]", CLUSTER + "[child1]"),
    assertThat(childBalancers).isEmpty();
        GracefulSwitchLoadBalancerAccessor.getChildProvider(wrrLocalityConfig.childConfig);
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_EDS, ImmutableMap.of(
        .setRingHashLbConfig(Cluster.RingHashLbConfig.newBuilder()


    assertThat(childBalancers).hasSize(1);
        EDS_SERVICE_NAME, clusterLoadAssignment));
    assertThat(priorityChildConfig1.ignoreReresolution).isTrue();
import io.grpc.NameResolverProvider;
    }
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, ImmutableMap.of());
    assertThat(outlier.successRateEjection.minimumHosts).isEqualTo(107);
    lbRegistry.register(new WrrLocalityLoadBalancerProvider());
  @Mock
    assertClusterImplConfig(clusterImplConfig2, CLUSTER, EDS_SERVICE_NAME, null, null,
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, ImmutableMap.of(
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_EDS, ImmutableMap.of(

    LoadBalancerProvider childProvider2 =
 * Unless required by applicable law or agreed to in writing, software
        .setClusterName(EDS_SERVICE_NAME)
    assertThat(childBalancer.name).isEqualTo(PRIORITY_POLICY_NAME);
        Arrays.asList(new EquivalentAddressGroup(newInetSocketAddress("127.0.0.2", 8000))),
    XdsClusterResource.isEnabledXdsHttpConnect = true;
    startXdsDepManager();
import io.grpc.Status;
import io.envoyproxy.envoy.config.core.v3.TransportSocket;
    WrrLocalityConfig wrrLocalityConfig3 = (WrrLocalityConfig)
    assertThat(GracefulSwitchLoadBalancerAccessor.getChildProvider(priorityChildConfig2.childConfig)
    FakeLoadBalancer childBalancer = Iterables.getOnlyElement(childBalancers);
        .setClusterName(EDS_SERVICE_NAME)
  @Test
import io.grpc.inprocess.InProcessChannelBuilder;
  @SuppressWarnings("unchecked")
    FakeLoadBalancer childBalancer = Iterables.getOnlyElement(childBalancers);

        GracefulSwitchLoadBalancerAccessor.getChildConfig(clusterImplConfig1.childConfig);
        EDS_SERVICE_NAME, clusterLoadAssignment));

import org.mockito.ArgumentCaptor;
        newInetSocketAddressEag("127.0.2.1", 9000), newInetSocketAddressEag("127.0.2.2", 9000)));

      return resolver;
    resolver.deliverEndpointAddresses(Arrays.asList(newInetSocketAddressEag("127.0.2.1", 9000)));
    assertThat(actualStatus.getCode()).isEqualTo(expectedStatus.getCode());
        EDS_SERVICE_NAME, ControlPlaneRule.buildClusterLoadAssignment(
        .setDefaultPort(8080)
/*
  }

    assertThat(config.lrsServerInfo).isEqualTo(lrsServerInfo);
    assertThat(childBalancer.addresses).hasSize(3);
  }
    assertThat(fakeClock.getPendingTasks()).isEmpty();
  private static void assertClusterImplConfig(ClusterImplConfig config, String cluster,
    FakeLoadBalancer childBalancer = Iterables.getOnlyElement(childBalancers);
/** Tests for {@link ClusterResolverLoadBalancer}. */
  public void edsClustersWithLeastRequestEndpointLbPolicy() {
    assertThat(childBalancers).hasSize(0);  // Graceful switch handles it, so no child policies yet
  @Test
import javax.annotation.Nullable;

    lbRegistry.register(new RingHashLoadBalancerProvider());
        .containsExactly(priority1, priority2).inOrder();
    verify(helper, never()).updateBalancingState(eq(ConnectivityState.TRANSIENT_FAILURE), any());
        + ": NOT_FOUND. Details: Timed out waiting for resource " + EDS_SERVICE_NAME
        assertThat(eag.getAttributes().get(io.grpc.xds.XdsAttributes.ATTR_LOCALITY_WEIGHT))
          loadBalancer.acceptResolvedAddresses(ResolvedAddresses.newBuilder()
            .setFailurePercentageMinimumHosts(UInt32Value.of(111))
            .setTypedConfig(Any.pack(Http11ProxyUpstreamTransport.getDefaultInstance())))
      edsClustersWithRingHashEndpointLbPolicy();
  }
      addresses = resolvedAddresses.getAddresses();
    io.grpc.xds.client.Locality locality2 = io.grpc.xds.client.Locality.create(
import io.envoyproxy.envoy.config.endpoint.v3.LocalityLbEndpoints;
                  Any.pack(newAddress("127.0.0.2", 8081).build()))))
    java.net.SocketAddress normalAddress = childBalancer.addresses.get(1).getAddresses().get(0);
    assertClusterImplConfig(clusterImplConfig, CLUSTER, EDS_SERVICE_NAME, null, null,
            createEndpoints(LOCALITY1, 1),
    }
        CLUSTER, cluster));
}
        .setClusterName(EDS_SERVICE_NAME)
    assertPicker(pickerCaptor.getValue(), expectedError, null);
    private final URI targetUri;
        .build();
      this.helper = helper;
          .setLocality(LOCALITY1)
    FakeNameResolver resolver = Iterables.getOnlyElement(resolvers);
    verifyEdsPriorityNames(Arrays.asList(CLUSTER + "[child2]", CLUSTER + "[child1]",
import io.grpc.internal.FakeClock;
import static com.google.common.truth.Truth.assertThat;
    assertThat(childBalancers).hasSize(1);
import io.grpc.LoadBalancer;
  }

        + "Details: Timed out waiting for resource " + CLUSTER + " from xDS server nodeID: node-id";
            .directExecutor()
    verify(helper).updateBalancingState(

    }
  private void startXdsDepManager(final CdsConfig cdsConfig, boolean forwardTime) {

    Iterator<ClusterLoadAssignment> edsUpdates = Arrays.asList(updates).stream()
    private final String name;
      } else if (locality.equals(locality2)) {
  public final GrpcCleanupRule cleanupRule = new GrpcCleanupRule();
    EquivalentAddressGroup addr2 = childBalancer.addresses.get(1);
                .build())
    Status expectedError = Status.UNAVAILABLE.withDescription(expectedDescription);
    assertThat(childBalancer.addresses).hasSize(1);
        .forName("control-plane.example.com")
    @Override
          .setLoadBalancingWeight(UInt32Value.of(100))
import static org.mockito.Mockito.when;
  @Test
    String expectedDescription = "Error retrieving CDS resource " + CLUSTER + ": NOT_FOUND. "
            .setMinimumRingSize(UInt64Value.of(10))
    ClusterLoadAssignment clusterLoadAssignment = ClusterLoadAssignment.newBuilder()
import io.grpc.xds.WrrLocalityLoadBalancer.WrrLocalityConfig;
    assertThat(outlier.failurePercentageEjection.minimumHosts).isEqualTo(111);

    EquivalentAddressGroup addr = childBalancer.addresses.get(0);
      .setSubZone("test-subzone-3")
  private static final Locality LOCALITY1 = Locality.newBuilder()
    assertThat(actualAddresses).isEqualTo(expectedAddresses);
  public void setUp() throws Exception {

                .set(io.grpc.xds.XdsAttributes.XDS_CONFIG, xdsConfig.getValue())
          .setServiceName(EDS_SERVICE_NAME)
          .setLocality(LOCALITY1)
        .setTransportSocket(TransportSocket.newBuilder()

    }
        .addEndpoints(LocalityLbEndpoints.newBuilder()
        .setProxyDetector(GrpcUtil.NOOP_PROXY_DETECTOR)
        .addEndpoints(LocalityLbEndpoints.newBuilder()
        Arrays.asList(
        CLUSTER, LOGICAL_DNS_CLUSTER));
    public void start(final Listener2 listener) {
    // No proxy address in endpointMetadata, and proxy in locality metadata
          .setLoadBalancingWeight(UInt32Value.of(100))
  }
    assertThat(normalAddress).isEqualTo(newInetSocketAddress("127.0.0.3", 8082));
        .build();
            .setInterval(Duration.newBuilder().setNanos(101))
    ClusterImplConfig clusterImplConfig = (ClusterImplConfig)
        .build();
      } else {
    assertThat(childBalancer.name).isEqualTo(PRIORITY_POLICY_NAME);
        .setClusterName(EDS_SERVICE_NAME)
  private static InetSocketAddress newInetSocketAddress(String ip, int port) {
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_EDS, ImmutableMap.of(
        Arrays.asList(createEndpoints(LOCALITY2, 0)));
import java.net.InetSocketAddress;
    @Override
          .setLoadBalancingWeight(UInt32Value.of(100))
          .setLocality(LOCALITY1)
    assertAddressesEqual(
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, ImmutableMap.of(
import static org.mockito.ArgumentMatchers.any;
        .build();
      resolvers.add(resolver);
        .addEndpoints(LocalityLbEndpoints.newBuilder()

  public void outlierDetection_disabledConfig() {
    loadBalancer = new CdsLoadBalancer2(helper, lbRegistry);
  }
    protected Listener2 listener;

        .addEndpoints(LocalityLbEndpoints.newBuilder()
      throw new UnsupportedOperationException("should not be called");
  @Test

    controlPlaneService.setXdsConfig(ADS_TYPE_URL_LDS, ImmutableMap.of(
    when(helper.getAuthority()).thenReturn("api.google.com");
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_EDS, ImmutableMap.of(
    java.net.SocketAddress rewrittenAddress =
    assertAddressesEqual(
        Arrays.asList(
    startXdsDepManager();
    List<String> metricSpecs = Arrays.asList("cpu_utilization");

            .setHealthStatus(HealthStatus.UNHEALTHY)))
package io.grpc.xds;
            .isEqualTo(70);
        childBalancer.addresses);
    FakeLoadBalancer childBalancer = Iterables.getOnlyElement(childBalancers);
    verify(helper, never()).updateBalancingState(eq(ConnectivityState.TRANSIENT_FAILURE), any());
          .setMetadata(Metadata.newBuilder()
    startXdsDepManager(new CdsConfig(CLUSTER), /* forwardTime= */ false);
        .addEndpoints(LocalityLbEndpoints.newBuilder()

import io.grpc.LoadBalancerProvider;
    verify(helper, never()).updateBalancingState(eq(ConnectivityState.TRANSIENT_FAILURE), any());

          .setLoadBalancingWeight(UInt32Value.of(100))
        .isEqualTo(CLUSTER_IMPL_POLICY_NAME);

                .setAddressesOrError(StatusOr.fromValue(addresses)).build());
      CdsLoadBalancer2.pickFirstWeightedShuffling = original;
      refreshCount++;
        GracefulSwitchLoadBalancerAccessor.getChildConfig(priorityChildConfig.childConfig);
      FakeNameResolver resolver = new FakeNameResolver(targetUri);
    assertThat(childBalancers).hasSize(0);  // Graceful switch handles it, so no child policies yet
                  "envoy.http11_proxy_transport_socket.proxy_address",

        EDS_SERVICE_NAME, clusterLoadAssignment));
    assertThat(childBalancers).hasSize(1);
    ClusterImplConfig clusterImplConfig2 = (ClusterImplConfig)
            createEndpoints(LOCALITY1, 1),
              .setLoadBalancingPolicyConfig(cdsConfig)
  }
          GracefulSwitchLoadBalancerAccessor.getChildProvider(config.childConfig).getPolicyName())
  @Test
    assertThat(config.tlsContext).isEqualTo(tlsContext);

          .setLoadBalancingWeight(UInt32Value.of(100))
    @Override
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_EDS, ImmutableMap.of(
    assertThat(ringHashConfig.maxRingSize).isEqualTo(100L);
        EDS_SERVICE_NAME, clusterLoadAssignment));
        .build();
    OutlierDetectionLoadBalancerConfig outlier = (OutlierDetectionLoadBalancerConfig)
        .getPolicyName())
import io.envoyproxy.envoy.config.core.v3.ConfigSource;
      assertThat(targetUri.getScheme()).isEqualTo("dns");
    ClusterLoadAssignment clusterLoadAssignment = ClusterLoadAssignment.newBuilder()
        .setSocketAddress(SocketAddress.newBuilder()
    if (xdsDepManager != null) {
    Status expectedError = Status.UNAVAILABLE.withDescription(expectedDescription);
    assertPicker(pickerCaptor.getValue(), status, null);
  public void handleEdsResource_ignoreLocalitiesWithNoHealthyEndpoints() {
    io.grpc.xds.client.Locality locality2 = io.grpc.xds.client.Locality.create(
    assertThat(addr3.getAddresses())
import java.util.Iterator;
    assertThat(priorityLbConfig.priorities).containsExactly(CLUSTER + "[child1]");
    String priority = Iterables.getOnlyElement(priorityLbConfig.priorities);
          .setLoadBalancingWeight(UInt32Value.of(100))
import io.envoyproxy.envoy.config.endpoint.v3.Endpoint;
        Iterables.getOnlyElement(priorityLbConfig.childConfigs.values());

        Iterables.getOnlyElement(priorityLbConfig.childConfigs.values());
          .setLoadBalancingWeight(UInt32Value.of(100))
    assertThat(priorityLbConfig.priorities).isEqualTo(want);
  public void handleEdsResource_ignoreUnhealthyEndpoints() {
        .build();
    Status status = Status.UNAVAILABLE.withDescription("OH NO! Who would have guessed?");
    private FakeNameResolver(URI targetUri) {
    assertThat(config.cluster).isEqualTo(cluster);
    Cluster cluster = EDS_CLUSTER.toBuilder()
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, ImmutableMap.of(
        childBalancer.addresses.get(0).getAttributes()
    assertClusterImplConfig(
      return 0;  // doesn't matter
    } finally {
    }
    }
    assertThat(childBalancers).hasSize(0);  // no child LB policy created
import java.util.concurrent.TimeUnit;
      new Thread.UncaughtExceptionHandler() {

    WrrLocalityConfig wrrLocalityConfig2 = (WrrLocalityConfig)
    startXdsDepManager();
  }
    PriorityLbConfig priorityLbConfig = (PriorityLbConfig) childBalancer.config;
  @Test
      .build();
    xdsClient.shutdown();
          .addLbEndpoints(newSocketLbEndpoint("127.0.0.2", 8000)))
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, ImmutableMap.of(
        + " from xDS server nodeID: node-id";
import org.mockito.junit.MockitoRule;
        BackendMetricPropagation.fromMetricSpecs(metricSpecs);
          .setLoadBalancingWeight(UInt32Value.of(100))
      fakeClock.forwardTime(10, TimeUnit.MINUTES);

    io.grpc.xds.client.Locality locality1 = io.grpc.xds.client.Locality.create(
    LoadBalancerProvider childProvider3 =
        EDS_SERVICE_NAME, clusterLoadAssignment));
            .setSuccessRateRequestVolume(UInt32Value.of(108))
      this.listener = listener;
  }

          .addLbEndpoints(newSocketLbEndpoint("127.0.0.1", 8000)
    ClusterLoadAssignment clusterLoadAssignment = ClusterLoadAssignment.newBuilder()
        .setClusterName(EDS_SERVICE_NAME)
    assertClusterImplConfig(clusterImplConfig, CLUSTER, null, null, null, null,
          .setPriority(1)
              .setHostname("hostname1")
      .setSubZone("test-subzone-2")
    List<List<java.net.SocketAddress>> actualAddresses
import io.grpc.LoadBalancer.PickSubchannelArgs;
import org.junit.runners.JUnit4;
    assertPicker(pickerCaptor.getValue(), expectedError, null);
        .setClusterName(EDS_SERVICE_NAME)
    FakeLoadBalancer childBalancer = Iterables.getOnlyElement(childBalancers);
        LOCALITY2.getRegion(), LOCALITY2.getZone(), LOCALITY2.getSubZone());

    assertThat(childProvider1.getPolicyName()).isEqualTo("round_robin");


    lbRegistry.register(new FakeLoadBalancerProvider(PRIORITY_POLICY_NAME));
          .setPriority(0)
    verify(helper, never()).updateBalancingState(eq(ConnectivityState.TRANSIENT_FAILURE), any());
            .setName(
    private List<EquivalentAddressGroup> addresses;
          .setLocality(LOCALITY2)
    // Assert that the target address is the original address
import io.grpc.NameResolver.ServiceConfigParser;
            .setSuccessRateStdevFactor(UInt32Value.of(105))
            .setEnforcingSuccessRate(UInt32Value.of(81))
    try {
            "127.0.0.1", "", 8080, EDS_SERVICE_NAME)));
    // LOCALITY1 are equally weighted.
      return "dns";
        CLUSTER, logicalDnsClusterWithMetrics));
  @Captor
    assertThat(outlier.failurePercentageEjection.requestVolume).isEqualTo(112);
  }

        SERVER_NAME,
        .isEqualTo(Arrays.asList(newInetSocketAddress("127.0.1.1", 8080)));
    NameResolver.Args args = NameResolver.Args.newBuilder()

  }
        GracefulSwitchLoadBalancerAccessor.getChildConfig(clusterImplConfig1.childConfig);
        .build();
          .addEndpoints(LocalityLbEndpoints.newBuilder()
  @Test
    assertThat(childBalancer.name).isEqualTo(PRIORITY_POLICY_NAME);
    assertThat(priorityChildConfig.ignoreReresolution).isTrue();
  }
    public String getPolicyName() {
    FakeLoadBalancer childBalancer = Iterables.getOnlyElement(childBalancers);
  private static final String CLUSTER = "cluster-foo.googleapis.com";
    assertThat(GracefulSwitchLoadBalancerAccessor.getChildProvider(priorityChildConfig.childConfig)
              .setAttributes(Attributes.newBuilder()
    RingHashConfig ringHashConfig = (RingHashConfig)
    ClusterImplConfig clusterImplConfig1 = (ClusterImplConfig)

    Status expectedStatus = Status.UNAVAILABLE
import io.grpc.xds.EnvoyServerProtoData.UpstreamTlsContext;
import io.grpc.inprocess.InProcessServerBuilder;
  public void edsUpdatePriorityName_mergeTwoPriorities() {
        public void uncaughtException(Thread t, Throwable e) {
import static io.grpc.xds.XdsLbPolicies.CLUSTER_IMPL_POLICY_NAME;
        .setClusterName(EDS_SERVICE_NAME)
import org.junit.Test;

    assertThat(outlier.maxEjectionTimeNanos).isEqualTo(103);
    assertThat(config.edsServiceName).isEqualTo(edsServiceName);
import static org.mockito.Mockito.doAnswer;
    for (EquivalentAddressGroup eag : childBalancer.addresses) {
    lbRegistry.register(new OutlierDetectionLoadBalancerProvider());

import com.google.protobuf.Duration;
          .isEqualTo(locality2);

    List<List<java.net.SocketAddress>> expectedAddresses
    LoadStatsManager2.isEnabledOrcaLrsPropagation = originalVal;
import io.grpc.util.GracefulSwitchLoadBalancerAccessor;
                "envoy.http11_proxy_transport_socket.proxy_address",
        CLUSTER, EDS_SERVICE_NAME, null, null, null, Collections.emptyList(),
            .setEndpoint(Endpoint.newBuilder()
    boolean originalVal = LoadStatsManager2.isEnabledOrcaLrsPropagation;
import static io.grpc.xds.XdsLbPolicies.WEIGHTED_TARGET_POLICY_NAME;
    FakeLoadBalancer childBalancer = Iterables.getOnlyElement(childBalancers);
    PriorityChildConfig priorityChildConfig =
    Cluster logicalDnsClusterWithMetrics = LOGICAL_DNS_CLUSTER.toBuilder()
        (HttpConnectProxiedSocketAddress) rewrittenAddress;
        .iterator();
            .setName(
    @Override
    lbRegistry.register(new FakeLoadBalancerProvider(WEIGHTED_TARGET_POLICY_NAME));
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_EDS, ImmutableMap.of(
import io.grpc.LoadBalancerRegistry;
    verifyEdsPriorityNames(Arrays.asList(CLUSTER + "[child1]", CLUSTER + "[child2]"),
          if (!xdsConfig.hasValue()) {
    assertThat(childBalancers).hasSize(1);  // child LB policy created
        eq(ConnectivityState.TRANSIENT_FAILURE), pickerCaptor.capture());
  private static final String SERVER_NAME = "example.com";
    assertThat(childBalancer.name).isEqualTo(PRIORITY_POLICY_NAME);
  private LocalityLbEndpoints createEndpoints(Locality locality, int priority) {
          .addLbEndpoints(newSocketLbEndpoint("127.0.0.1", 8000)
        .build();
        .addEndpoints(LocalityLbEndpoints.newBuilder()
    }).when(helper).refreshNameResolution();


    @Override
        .setLbPolicy(Cluster.LbPolicy.RING_HASH)

  public void handleEdsResource_ignorePrioritiesWithNoHealthyEndpoints() {
        xdsClient,
    startXdsDepManager();
            createEndpoints(LOCALITY3, 2),
    verify(helper, never()).updateBalancingState(eq(ConnectivityState.TRANSIENT_FAILURE), any());
        CLUSTER, LOGICAL_DNS_CLUSTER));
    BackendMetricPropagation backendMetricPropagation =
    assertThat(childBalancer.name).isEqualTo(PRIORITY_POLICY_NAME);
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, ImmutableMap.of(
  }
  private FakeNameResolver assertResolverCreated(String uriPath) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        LOCALITY2.getRegion(), LOCALITY2.getZone(), LOCALITY2.getSubZone());
        throw new AssertionError("Unexpected locality region: " + locality.region());
import io.envoyproxy.envoy.config.core.v3.Locality;
    fakeClock.forwardTime(10, TimeUnit.MINUTES);
          .setLoadBalancingWeight(UInt32Value.of(70))
    controlPlaneService.setXdsConfig(ADS_TYPE_URL_CDS, ImmutableMap.of(

import io.grpc.SynchronizationContext;
        .start());
import static io.grpc.xds.XdsTestControlPlaneService.ADS_TYPE_URL_LDS;
        GracefulSwitchLoadBalancerAccessor.getChildConfig(clusterImplConfig1.childConfig);
    ClusterLoadAssignment clusterLoadAssignment = ClusterLoadAssignment.newBuilder()
      .build();

        .getPolicyName())
        .getPolicyName())
