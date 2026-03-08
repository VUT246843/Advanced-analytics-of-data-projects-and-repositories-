    assertThat(localityStats2.totalSuccessfulRequests()).isEqualTo(0L);

    if (authorityHostname != null) {
import io.grpc.xds.internal.security.CommonTlsContextTestsUtil;
    assertThat(currentState).isEqualTo(ConnectivityState.READY);
import io.grpc.NameResolver;
    if (PickFirstLoadBalancerProvider.isEnabledNewPickFirst()) {
        buildWeightedTargetConfig(ImmutableMap.of(locality, 10));
  private final class FakeXdsClient extends XdsClient {
    assertThat(downstreamBalancers).hasSize(1);  // one leaf balancer
    public void shutdown() {

    @Override
    trailersWithOrcaLoadReport1.put(ORCA_ENDPOINT_LOAD_METRICS_KEY,
      PickResult result = currentPicker.pickSubchannel(pickSubchannelArgs);
    WeightedTargetConfig weightedTargetConfig =
      int weight = localityWeights.get(locality);
    assertThat(localityStats.totalIssuedRequests()).isEqualTo(1L);
    CreateSubchannelArgs args =
import static org.mockito.Mockito.when;
  public void nameResolutionError_afterChildPolicyInstantiated_propagateToDownstream() {
    assertThat(downstreamBalancers).hasSize(1);  // one leaf balancer
        buildWeightedTargetConfig(ImmutableMap.of(locality, 10));

          assertThat(state.getState()).isEqualTo(ConnectivityState.READY);
            .setLoadBalancingPolicyConfig(config)
  @Test
    }
        }
    public void updateAddresses(List<EquivalentAddressGroup> addrs) {
    assertThat(localityStats.loadMetricStatsMap()).containsKey("cpu_utilization");
    assertThat(localityStats2.totalIssuedRequests()).isEqualTo(1L);
    fakeSubchannel.setConnectedEagIndex(0);
      SslContextProviderSupplier supplier =
    assertThat(result.getStatus().isOk()).isFalse();
    ClusterStats clusterStats =
    FakeSubchannel fakeSubchannel = helper.subchannels.poll();
      }
import java.util.List;
        .isEqualTo(endpoint.getAddresses());
package io.grpc.xds;
    assertThat(currentState).isEqualTo(ConnectivityState.READY);
        Collections.singletonList(DropOverload.create("lb", 1_000_000)),
  @Test
        UpstreamTlsContext upstreamTlsContext) {

    assertThat(leafBalancer.name).isEqualTo("round_robin");
    loadBalancer = null;
      TestMethodDescriptors.voidMethod(), new Metadata(), CallOptions.DEFAULT,
        CreateSubchannelArgs.newBuilder()
    FakeSubchannel fakeSubchannel = helper.subchannels.poll();
  }
        null, Collections.<DropOverload>emptyList(),
        .isSameInstanceAs(xdsClient);
      SslContextProvider sslContextProvider = mock(SslContextProvider.class);
        buildWeightedTargetConfig(ImmutableMap.of(locality, 10));
import io.grpc.ConnectivityState;
    streamTracer.streamClosed(Status.OK);
    assertThat(Iterables.getOnlyElement(leafBalancer.addresses).getAddresses())
            .putNamedMetrics("named2", -1.618).build());
            .setCpuUtilization(0.5)
    // No more references are held for localityStats1 hence dropped.

      assertThat(result.getStatus().isOk()).isFalse();
import io.grpc.LoadBalancer.FixedResultPicker;
    public SynchronizationContext getSynchronizationContext() {
          CreateSubchannelArgs.newBuilder()
            weightedTargetProvider, weightedTargetConfig),
            ConnectivityState.READY,
    @Override
      System.clearProperty("GRPC_EXPERIMENTAL_XDS_AUTHORITY_REWRITE");
    @Override
  }
    public Subchannel createSubchannel(CreateSubchannelArgs args) {
    assertThat(Iterables.getOnlyElement(downstreamBalancers)).isSameInstanceAs(leafBalancer);
import java.util.concurrent.atomic.AtomicLong;
    ClientStreamTracer streamTracer1 = result.getStreamTracerFactory().newClientStreamTracer(
    LoadStatsManager2.isEnabledOrcaLrsPropagation = originalVal;
    ClusterImplLoadBalancer.enableCircuitBreaking = originalEnableCircuitBreaking;
    Metadata trailersWithOrcaLoadReport2 = new Metadata();

        Iterables.getOnlyElement(loadStatsManager.getClusterStatsReports(CLUSTER));
      when(sslContextProvider.getUpstreamTlsContext()).thenReturn(upstreamTlsContext);
    private final Queue<FakeSubchannel> subchannels = new LinkedList<>();

    PickResult result = currentPicker.pickSubchannel(pickSubchannelArgs);

    public ManagedChannel createOobChannel(EquivalentAddressGroup eag, String authority) {
    private ConnectivityStateInfo state = ConnectivityStateInfo.forNonError(ConnectivityState.IDLE);
      assertThat(clusterStats.totalDroppedRequests()).isEqualTo(0L);
            weightedTargetProvider, weightedTargetConfig),
    ClusterStats clusterStats =
    when(mockRandom.nextInt(anyInt())).thenReturn(499_999, 999_999, 1_000_000);
        .isEqualTo(endpoint.getAddresses());
    // Simulates leaf load balancer creating subchannels.
    }
  private static final String CLUSTER = "cluster-foo.googleapis.com";
        ServerInfo lrsServerInfo, String clusterName, @Nullable String edsServiceName,
    FakeSubchannel fakeSubchannel = helper.subchannels.poll();
    result = currentPicker.pickSubchannel(pickSubchannelArgs);  // 102th request
    if (enableCircuitBreaking) {

            .putNamedMetrics("named2", -1.618).build());
        ServerInfo lrsServerInfo, String clusterName, @Nullable String edsServiceName) {
    assertThat(localityStats.loadMetricStatsMap().containsKey("named2")).isTrue();
    ClusterImplConfig config = new ClusterImplConfig(CLUSTER, EDS_SERVICE_NAME, LRS_SERVER_INFO,
      private FakeSocketAddress(String name) {
      FakeSubchannel subchannel = new FakeSubchannel(args.getAddresses(), args.getAttributes());
          return false;
      deliverSubchannelState(PickResult.withSubchannel(subchannel), state);
    }
            weightedTargetProvider, weightedTargetConfig),
          ClientStreamTracer.StreamInfo.newBuilder().build(), new Metadata());
    assertThat(localityStats1.totalErrorRequests()).isEqualTo(0L);
    assertThat(Iterables.getOnlyElement(leafBalancer.addresses).getAddresses())
    streamTracer1.streamClosed(Status.OK);
      this.helper = helper;
      this.name = name;
      assertThat(currentState).isEqualTo(ConnectivityState.READY);
    fakeSubchannel.updateState(ConnectivityStateInfo.forNonError(ConnectivityState.READY));
    BackendMetricPropagation backendMetricPropagation = BackendMetricPropagation.fromMetricSpecs(
  private final LoadStatsManager2 loadStatsManager =
            .build();
  }
        clusterStats.upstreamLocalityStatsList();
    fakeSubchannel.setConnectedEagIndex(0);

import org.junit.After;
    leafBalancer.createSubChannel();
    streamTracer2.inboundTrailers(trailersWithOrcaLoadReport2);
import java.util.Collections;
      PickResult result = currentPicker.pickSubchannel(pickSubchannelArgs);
    private SubchannelStateListener listener;


    WeightedTargetConfig weightedTargetConfig =
            weightedTargetProvider, weightedTargetConfig),
import io.grpc.Status.Code;
  private SubchannelPicker currentPicker;
  }
    clusterStats = Iterables.getOnlyElement(loadStatsManager.getClusterStatsReports(CLUSTER));
    public SslContextProvider releaseClientSslContextProvider(
        upstreamLocalityStats -> upstreamLocalityStats.locality().equals(locality1));
  @Test
      return loadStatsManager.getClusterLocalityStats(

        new FakeLoadBalancerProvider(XdsLbPolicies.WEIGHTED_TARGET_POLICY_NAME);
    fakeSubchannel.updateState(ConnectivityStateInfo.forNonError(ConnectivityState.CONNECTING));
import java.net.SocketAddress;
 *     http://www.apache.org/licenses/LICENSE-2.0

    UpstreamLocalityStats localityStats =
    FakeLoadBalancer leafBalancer = Iterables.getOnlyElement(downstreamBalancers);
    }
      TestMethodDescriptors.voidMethod(), new Metadata(), CallOptions.DEFAULT, detailsConsumer);
    EquivalentAddressGroup endpoint = makeAddress("endpoint-addr", locality);
    ClusterImplConfig config = new ClusterImplConfig(CLUSTER, EDS_SERVICE_NAME, LRS_SERVER_INFO,
    Object weightedTargetConfig = new Object();
    }
            .setApplicationUtilization(1.414)
    LoadBalancerProvider weightedTargetProvider = new WeightedTargetLoadBalancerProvider();
    private Attributes attributes;
        return name;
        return Objects.equals(name, that.name);
        GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(
    subchannel = leafBalancer.helper.createSubchannel(args);  // creates new connections

    private final Attributes attrs;
        buildWeightedTargetConfig(ImmutableMap.of(locality, 10));
  @Test
    @Override
    assertThat(localityStats.loadMetricStatsMap()).doesNotContainKey("mem_utilization");
    assertThat(clusterStats.totalDroppedRequests()).isEqualTo(0L);
import io.grpc.LoadBalancer.SubchannelStateListener;

    }
          Status.UNAVAILABLE.withDescription("Try second address instead")));
    ClusterImplConfig config = new ClusterImplConfig(CLUSTER, EDS_SERVICE_NAME, LRS_SERVER_INFO,
    streamTracer2.streamClosed(Status.UNAVAILABLE);
  private WeightedTargetConfig buildWeightedTargetConfig(Map<Locality, Integer> localityWeights) {
              weightedTargetProvider, weightedTargetConfig),
        null, Collections.emptyMap(), null);
   */
import io.grpc.xds.ClusterImplLoadBalancerProvider.ClusterImplConfig;
      subchannel.requestConnection();
import io.grpc.xds.client.XdsClient;
    }
import io.grpc.Status;
        upstreamTlsContext, Collections.emptyMap(), null);
    assertThat(currentState).isEqualTo(ConnectivityState.READY);
      attributes = resolvedAddresses.getAttributes();
import io.grpc.ManagedChannel;
import org.mockito.junit.MockitoRule;
    assertThat(result.getStatus().isOk()).isTrue();
import io.grpc.LoadBalancer.PickDetailsConsumer;
  private final FakeTlsContextManager tlsContextManager = new FakeTlsContextManager();
    // One locality with two endpoints.
  @Test
    @Override
    for (EquivalentAddressGroup eag : subchannel.getAllAddresses()) {
  }
      // no-op
            .setAddresses(Collections.singletonList(endpoint))
    FakeLoadBalancer leafBalancer = Iterables.getOnlyElement(downstreamBalancers);
    assertThat(currentState).isEqualTo(ConnectivityState.READY);

      public String toString() {
    private final Helper helper;
        null, Collections.emptyMap(), null);
  private final class FakeLoadBalancerProvider extends LoadBalancerProvider {
    private List<EquivalentAddressGroup> addresses;
    }
    FakeLoadBalancer leafBalancer = Iterables.getOnlyElement(downstreamBalancers);
    ClientStreamTracer streamTracer = result.getStreamTracerFactory().newClientStreamTracer(
        Iterables.getOnlyElement(clusterStats.upstreamLocalityStatsList());
    deliverAddressesAndConfig(Collections.singletonList(endpoint), config);
    private final String policyName;
            new FixedResultPicker(PickResult.withSubchannel(subchannel)));
    FakeLoadBalancer leafBalancer = Iterables.getOnlyElement(downstreamBalancers);
 *
    subtest_maxConcurrentRequests_appliedWithDefaultValue(false);
      }
    assertThat(
              .build();
    @Override
    assertThat(localityStats.locality()).isEqualTo(locality);
    deliverAddressesAndConfig(Collections.singletonList(endpoint), configWithWrrLocality);
   * If the control plane switches from using the legacy lb_policy field in the xDS Cluster proto
/*
      Metadata.Key.of(
      downstreamBalancers.remove(this);
    FakeLoadBalancer leafBalancer = Iterables.getOnlyElement(downstreamBalancers);
    fakeSubchannel.updateState(ConnectivityStateInfo.forNonError(ConnectivityState.CONNECTING));
    @Override
      assertThat(leafBalancer.name).isEqualTo("round_robin");
      fakeSubchannel = helper.subchannels.poll();
    deliverAddressesAndConfig(Collections.singletonList(endpoint), config);
    for (Locality locality : localityWeights.keySet()) {
        clusterStats.upstreamLocalityStatsList());
    subchannel.shutdown(); // stats recorder released
    // load report.

  public void pickFirstLoadReport_onUpdateAddress() {
  public void pick_addsOptionalLabels() {
      addresses = resolvedAddresses.getAddresses();
    assertThat(result.getStatus().getCode()).isEqualTo(Code.UNAVAILABLE);
        assertThat(eag.getAttributes().get(XdsInternalAttributes.ATTR_ADDRESS_NAME))
import org.mockito.Mock;
      return AUTHORITY;
    UpstreamTlsContext upstreamTlsContext =
            "google_cloud_private_spiffe", true);
            .isEqualTo("authority-host-name");
        attributes.build());
    assertThat(localityStats.totalSuccessfulRequests()).isEqualTo(1L);
    PickResult result = currentPicker.pickSubchannel(pickSubchannelArgs);
    Subchannel subchannel = leafBalancer.createSubChannel();
    PickResult result = currentPicker.pickSubchannel(pickSubchannelArgs);
    EquivalentAddressGroup endpoint = makeAddress("endpoint-addr", locality);
        return Objects.hash(name);
      for (EquivalentAddressGroup eag : subchannel.getAllAddresses()) {
    public List<EquivalentAddressGroup> getAllAddresses() {
@RunWith(JUnit4.class)
    LoadBalancerProvider weightedTargetProvider = new WeightedTargetLoadBalancerProvider();
        null, Collections.<DropOverload>emptyList(),
  private final FakeClock fakeClock = new FakeClock();

    deliverAddressesAndConfig(Arrays.asList(endpoint1, endpoint2), config);
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertThat(currentState).isEqualTo(ConnectivityState.READY);
import org.junit.runners.JUnit4;
        null, Collections.emptyMap(), null);
        GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(
    fakeSubchannel.updateState(ConnectivityStateInfo.forNonError(ConnectivityState.IDLE));
  }
      assertThat(result.getStatus().isOk()).isTrue();
        1L);
  }
import io.grpc.LoadBalancer.PickResult;
    ClusterImplConfig configWithWeightedTarget = new ClusterImplConfig(CLUSTER, EDS_SERVICE_NAME,
        null, Collections.emptyMap(), null);
    deliverAddressesAndConfig(Collections.singletonList(endpoint), config);
    leafBalancer.deliverSubchannelState(PickResult.withNoResult(), ConnectivityState.CONNECTING);
    }
    assertThat(result.getStatus().isOk()).isTrue();
        upstreamTlsContext, Collections.emptyMap(), null);
        if (infoObject.getState() == ConnectivityState.READY) {
    fakeSubchannel.setConnectedEagIndex(0);

  private final Locality locality =


            weightedTargetProvider, weightedTargetConfig),

            .setLoadBalancingPolicyConfig(config)
    }
    return new WeightedTargetConfig(Collections.unmodifiableMap(targets));
    // An address update should also retain the cluster attribute.
    @Override
    for (int i = 0; i < ClusterImplLoadBalancer.DEFAULT_PER_CLUSTER_MAX_CONCURRENT_REQUESTS; i++) {
    assertThat(leafBalancer.name).isEqualTo("round_robin");
import io.grpc.xds.client.Stats.ClusterStats;
    assertThat(currentState).isEqualTo(ConnectivityState.TRANSIENT_FAILURE);
        null, Collections.<DropOverload>emptyList(),
      return true;
    void deliverSubchannelState(final PickResult result, ConnectivityState state) {
    loadBalancer = new ClusterImplLoadBalancer(helper, mockRandom);
        TOLERANCE).of(3.14159 + 2.718);
            .setCpuUtilization(0.5)
      streamTracerFactory.newClientStreamTracer(
        null, Collections.emptyMap(), null);
            weightedTargetProvider, weightedTargetConfig),
    FakeLoadBalancer childBalancer = Iterables.getOnlyElement(downstreamBalancers);
          buildWeightedTargetConfig(ImmutableMap.of(locality, 10));
        if (this == o) {
        ClientStreamTracer.StreamInfo.newBuilder().build(), new Metadata());  // second RPC call
    @Override
    public void updateBalancingState(
    }
import io.grpc.SynchronizationContext;
  private final FakeXdsClient xdsClient = new FakeXdsClient();
    }
import io.grpc.CallOptions;
            .setRpsFractional(1.414).putNamedMetrics("named1", 3.14159)
          eag.getAttributes().get(SecurityProtocolNegotiators.ATTR_SSL_CONTEXT_PROVIDER_SUPPLIER);

                    .set(io.grpc.xds.XdsAttributes.XDS_CLIENT, xdsClient)

    // load report.
    deliverAddressesAndConfig(Collections.singletonList(endpoint), config);
    } else {

import java.util.Arrays;
            weightedTargetProvider, weightedTargetConfig),

    subchannel.start(infoObject -> {
    PickDetailsConsumer detailsConsumer = mock(PickDetailsConsumer.class);

      this.listener = checkNotNull(listener, "listener");
  }
                    .set(io.grpc.xds.XdsAttributes.CALL_COUNTER_PROVIDER, callCounterProvider)
      ClientStreamTracer.Factory streamTracerFactory = result.getStreamTracerFactory();
    assertThat(localityStats.loadMetricStatsMap()).doesNotContainKey("mem_utilization");

    }
      subchannel.start(infoObject -> {
    @Override
      assertThat(downstreamBalancers).hasSize(1);  // one leaf balancer
              .isIn(Arrays.asList(ConnectivityState.IDLE, ConnectivityState.TRANSIENT_FAILURE));
    assertThat(downstreamBalancers).hasSize(1);  // one leaf balancer
    assertThat(result.getStatus().getCode()).isEqualTo(Code.UNIMPLEMENTED);
    assertThat(localityStats.totalRequestsInProgress()).isEqualTo(0L);
    deliverAddressesAndConfig(Collections.singletonList(endpoint), configWithWeightedTarget);
    WeightedTargetConfig weightedTargetConfig =
      fakeSubchannel.setConnectedEagIndex(1);
    }
      return policyName;
      assertThat(eag.getAttributes().get(io.grpc.xds.XdsAttributes.ATTR_CLUSTER_NAME))
    private final String name;
    PickResult result = currentPicker.pickSubchannel(pickSubchannelArgs);
  }
        GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(

    assertThat(clusterStats.upstreamLocalityStatsList()).isEmpty();  // no longer reported
    deliverAddressesAndConfig(Collections.singletonList(endpoint), config);
    childBalancer = Iterables.getOnlyElement(downstreamBalancers);
  @Test
  private void subtest_maxConcurrentRequests_appliedByLbConfig(boolean enableCircuitBreaking) {
      ClientStreamTracer.Factory streamTracerFactory = result.getStreamTracerFactory();
    assertThat(leafBalancer.name).isEqualTo("round_robin");
    clusterStats = Iterables.getOnlyElement(loadStatsManager.getClusterStatsReports(CLUSTER));
        .isWithin(TOLERANCE).of(0.5);
    @Override
    EquivalentAddressGroup endpoint2 = makeAddress("endpoint-addr2", locality2);
        this.name = name;
    ClientStreamTracer streamTracer3 = result.getStreamTracerFactory().newClientStreamTracer(

        null, Collections.emptyMap(), null);
  public void recordLoadStats_orcaLrsPropagationEnabled() {
    Locality locality1 =
    EquivalentAddressGroup endpoint2 = makeAddress("endpoint-addr2", locality);

    EquivalentAddressGroup endpoint = makeAddress("endpoint-addr", locality);
          assertThat(state.getState())
        null, Collections.emptyMap(), null);
  private ThreadSafeRandom mockRandom;
    assertThat(localityStats.loadMetricStatsMap().get("named1").totalMetricValue()).isWithin(
    @Override
    assertThat(result.getStatus().getDescription()).isEqualTo("Dropped: lb");

          null, Collections.emptyMap(), null);
  public void maxConcurrentRequests_appliedWithDefaultValue_disableCircuitBreaking() {
        GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(
    localityStats2 = Iterables.getOnlyElement(clusterStats.upstreamLocalityStatsList());
        ClientStreamTracer.StreamInfo.newBuilder().build(), new Metadata());  // first RPC call
        .isEqualTo(1L);
    assertThat(result.getStatus().getDescription()).isEqualTo("Dropped: throttle");
          .isEqualTo(CLUSTER);
        buildWeightedTargetConfig(ImmutableMap.of(locality, 10));
      ServerInfo.create("api.google.com", InsecureChannelCredentials.create());

import com.github.xds.data.orca.v3.OrcaLoadReport;
  public void maxConcurrentRequests_appliedByLbConfig_disableCircuitBreaking() {
            eag.getAttributes().get(SecurityProtocolNegotiators.ATTR_SSL_CONTEXT_PROVIDER_SUPPLIER))
    }
    }
        OrcaLoadReport.newBuilder().setApplicationUtilization(1.414).setMemUtilization(0.034)
    Subchannel subchannel = leafBalancer.helper.createSubchannel(args);

  }
            .setAddresses(leafBalancer.addresses)
import io.grpc.InsecureChannelCredentials;

      new Thread.UncaughtExceptionHandler() {
    assertThat(downstreamBalancers).hasSize(1);  // one leaf balancer
      boolean enableCircuitBreaking) {
import io.grpc.xds.WeightedTargetLoadBalancerProvider.WeightedPolicySelection;
      return balancer;
    subtest_maxConcurrentRequests_appliedByLbConfig(false);
import java.util.Objects;
                    .build())
    Subchannel subchannel = leafBalancer.helper.createSubchannel(args);
    ClusterStats clusterStats =
      throw new UnsupportedOperationException("should not be called");
            .putNamedMetrics("named1", 3.14159)
        GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(
    // The value will be determined by the parent policy, so can be different than the value used in


      }
        ClientStreamTracer.StreamInfo.newBuilder().build(), new Metadata());  // third RPC call
          ProtoUtils.metadataMarshaller(OrcaLoadReport.getDefaultInstance()));
    assertThat(localityStats1.totalSuccessfulRequests()).isEqualTo(0L);
    }
    LoadStatsManager2.isEnabledOrcaLrsPropagation = false;
  @Mock
    ClusterImplConfig config = new ClusterImplConfig(CLUSTER, EDS_SERVICE_NAME, LRS_SERVER_INFO,
    assertThat(localityStats.loadMetricStatsMap().containsKey("named1")).isTrue();
    if (enableCircuitBreaking) {
        buildWeightedTargetConfig(ImmutableMap.of(locality, 10));
  }
    } else {

    assertThat(localityStats.loadMetricStatsMap()).doesNotContainKey("cpu_utilization");
  }
        null, Collections.<DropOverload>emptyList(),
    WeightedTargetConfig weightedTargetConfig =
    EquivalentAddressGroup endpoint1 = makeAddress("endpoint-addr1", locality,
    fakeSubchannel.setConnectedEagIndex(0);
  private static final Metadata.Key<OrcaLoadReport> ORCA_ENDPOINT_LOAD_METRICS_KEY =
    fakeSubchannel.updateState(ConnectivityStateInfo.forNonError(ConnectivityState.CONNECTING));
    ClusterImplLoadBalancer.enableCircuitBreaking = originalEnableCircuitBreaking;
    }
    @Override
        CreateSubchannelArgs.newBuilder()
    assertThat(clusterStats.clusterServiceName()).isEqualTo(EDS_SERVICE_NAME);
        Arrays.asList("application_utilization", "cpu_utilization", "named_metrics.named1"));
    loadBalancer = null;
            this.connectionRequested = false;
    public Attributes getAttributes() {
          eag.getAttributes().get(SecurityProtocolNegotiators.ATTR_SSL_CONTEXT_PROVIDER_SUPPLIER);
    assertThat(Iterables.getOnlyElement(clusterStats.droppedRequestsList()).droppedCount())
import java.util.ArrayList;
      // Simulates leaf load balancer creating subchannels.
  /**
    public void start(SubchannelStateListener listener) {
    loadBalancer.requestConnection();
    result = currentPicker.pickSubchannel(pickSubchannelArgs);
  }
    Object weightedTargetConfig = new Object();
      LoadBalancerProvider weightedTargetProvider = new WeightedTargetLoadBalancerProvider();
    }
    result = currentPicker.pickSubchannel(pickSubchannelArgs);
    deliverAddressesAndConfig(Collections.singletonList(endpoint), config);
    assertThat(childBalancer.name).isEqualTo(XdsLbPolicies.WRR_LOCALITY_POLICY_NAME);
        .set(io.grpc.xds.XdsAttributes.ATTR_LOCALITY, locality)
    if (enableCircuitBreaking) {
    WeightedTargetConfig weightedTargetConfig =
      assertThat(eag.getAttributes().get(XdsInternalAttributes.ATTR_ADDRESS_NAME))
        ResolvedAddresses.newBuilder()
    fakeSubchannel.setConnectedEagIndex(0);
          CreateSubchannelArgs.newBuilder().setAddresses(addresses).build());
      deliverAddressesAndConfig(Arrays.asList(endpoint1), config);
              .setAddresses(leafBalancer.addresses)
        Locality locality, BackendMetricPropagation backendMetricPropagation) {
    }
        @Override
import io.grpc.protobuf.ProtoUtils;
  @Test
    maxConcurrentRequests = 101L;
import static org.mockito.Mockito.verify;

        GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(
import java.util.Map;
    @Override
          ClientStreamTracer.StreamInfo.newBuilder().build(), new Metadata());
        upstreamLocalityStats -> upstreamLocalityStats.locality().equals(locality2));
    Locality locality2 =
import io.grpc.internal.PickFirstLoadBalancerProvider;
        null, Collections.emptyMap(), null);
    PickResult result = currentPicker.pickSubchannel(pickSubchannelArgs);
    ClusterImplConfig config = new ClusterImplConfig(CLUSTER, EDS_SERVICE_NAME, LRS_SERVER_INFO,
    assertThat(clusterStats.totalDroppedRequests()).isEqualTo(1L);
    WeightedTargetConfig weightedTargetConfig =
      SslContextProviderSupplier supplier =
    pickSubchannelArgs = new PickSubchannelArgsImpl(
    ClusterImplConfig config = new ClusterImplConfig(CLUSTER, EDS_SERVICE_NAME, LRS_SERVER_INFO,
    FakeLoadBalancer leafBalancer = Iterables.getOnlyElement(downstreamBalancers);
    WeightedTargetConfig weightedTargetConfig =
        DownstreamTlsContext downstreamTlsContext) {
    assertThat(downstreamBalancers).hasSize(1);  // one leaf balancer
  private static final String EDS_SERVICE_NAME = "service.googleapis.com";
      });

        null, Collections.<DropOverload>emptyList(),
        null, Collections.<DropOverload>emptyList(),
        localityStats.loadMetricStatsMap().get("named1").numRequestsFinishedWithMetric()).isEqualTo(
    Subchannel subchannel = leafBalancer.createSubChannel();
      this.state = newState;
      return Status.OK;
        GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(
  }
      return null;
    @Override
    trailersWithOrcaLoadReport.put(ORCA_ENDPOINT_LOAD_METRICS_KEY,
        null, Collections.emptyMap(), null);
  private final FakeLbHelper helper = new FakeLbHelper();

        if (infoObject.getState() == ConnectivityState.READY) {
      }
    assertThat(localityStats.loadMetricStatsMap()).containsKey("application_utilization");
    EquivalentAddressGroup endpoint = makeAddress("endpoint-addr", locality);
          throw new AssertionError(e);
    ClientStreamTracer streamTracer2 = result.getStreamTracerFactory().newClientStreamTracer(
    assertThat(localityStats.totalErrorRequests()).isEqualTo(0L);
import io.grpc.LoadBalancer.Subchannel;
    if (loadBalancer != null) {
 */
      });
import io.grpc.internal.PickSubchannelArgsImpl;
    loadBalancer.shutdown();

import java.util.HashMap;
    result = currentPicker.pickSubchannel(pickSubchannelArgs);
    // When the trailer contains an ORCA report, the listener callback will be invoked.
    assertThat(result.getStatus().isOk()).isFalse();
            .setAddresses(leafBalancer.addresses)
import static org.mockito.Mockito.mock;
      fakeSubchannel.updateState(ConnectivityStateInfo.forNonError(ConnectivityState.READY));
        GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(
import io.grpc.xds.EnvoyServerProtoData.DownstreamTlsContext;
    assertThat(currentState).isEqualTo(ConnectivityState.READY);

  private final SynchronizationContext syncContext = new SynchronizationContext(
    fakeSubchannel.updateState(ConnectivityStateInfo.forNonError(ConnectivityState.READY));
    LoadBalancerProvider weightedTargetProvider = new WeightedTargetLoadBalancerProvider();
          assertThat(state.getState()).isEqualTo(ConnectivityState.CONNECTING);
    LoadStatsManager2.isEnabledOrcaLrsPropagation = originalVal;
    private FakeSubchannel(List<EquivalentAddressGroup> eags, Attributes attrs) {
    PickResult result = currentPicker.pickSubchannel(pickSubchannelArgs);
    // A real subchannel would get these attributes from the connected address's EAG locality.

        // Unique but arbitrary string
  }
   * xds_wrr_locality (this could happen the opposite way as well). This test assures that this
import io.grpc.xds.client.LoadStatsManager2;
        GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(
  }

      this.attrs = attrs;
      assertThat(supplier.getTlsContext()).isEqualTo(upstreamTlsContext);
    assertThat(currentState).isEqualTo(ConnectivityState.CONNECTING);
    }
    }
   * results in the child LB changing if this were to happen. If this is not done correctly the new
    EquivalentAddressGroup endpoint1 = makeAddress("endpoint-addr1", locality);
import io.grpc.LoadBalancer.Helper;
        null, Collections.<DropOverload>emptyList(),
    }
  public void recordLoadStats_orcaLrsPropagationDisabled() {
            .setMemUtilization(0.034)
    assertThat(leafBalancer.name).isEqualTo("round_robin");
 * Licensed under the Apache License, Version 2.0 (the "License");

      currentPicker = newPicker;
    for (EquivalentAddressGroup eag : subchannel.getAllAddresses()) {
    }
        FakeSocketAddress that = (FakeSocketAddress) o;
    assertThat(childBalancer.upstreamError.getDescription())
        new FakeLoadBalancerProvider(XdsLbPolicies.WEIGHTED_TARGET_POLICY_NAME);
        }
    FakeLoadBalancer leafBalancer = Iterables.getOnlyElement(downstreamBalancers);
        buildWeightedTargetConfig(ImmutableMap.of(locality, 10));
    }
    }
   * configuration would be given to the old LB implementation which would cause a channel panic.
      this.eags = eags;

import javax.annotation.Nonnull;
                    .build())
    fakeSubchannel.updateState(ConnectivityStateInfo.forNonError(ConnectivityState.CONNECTING));
        .isWithin(TOLERANCE).of(3.14159);
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
    assertThat(
        @Nonnull ConnectivityState newState, @Nonnull SubchannelPicker newPicker) {
        public void uncaughtException(Thread t, Throwable e) {
    assertThat(leafBalancer.name).isEqualTo("round_robin");
            .build());
          break;
  public void endpointAddressesAttachedWithClusterName() {
      PickDetailsConsumer detailsConsumer = mock(PickDetailsConsumer.class);
    streamTracer.inboundTrailers(trailersWithOrcaLoadReport);
import io.grpc.xds.XdsNameResolverProvider.CallCounterProvider;
    clusterStats =
        null, Collections.emptyMap(), null);
import io.grpc.LoadBalancerProvider;
            .setMemUtilization(0.034)
        .isEqualTo(endpoint.getAddresses());
    for (EquivalentAddressGroup eag : subchannel.getAllAddresses()) {

    clusterStats = Iterables.getOnlyElement(loadStatsManager.getClusterStatsReports(CLUSTER));
    }


      return null;
  }
        null, Collections.emptyMap(), null);
    ClusterImplConfig config = new ClusterImplConfig(CLUSTER, EDS_SERVICE_NAME, LRS_SERVER_INFO,
 * Unless required by applicable law or agreed to in writing, software

import static io.grpc.xds.ClusterImplLoadBalancer.ATTR_SUBCHANNEL_ADDRESS_NAME;

            weightedTargetProvider, weightedTargetConfig),
    @Override
  private int xdsClientRefs;
    Attributes.Builder attributes = Attributes.newBuilder()
  public void tearDown() {
    EquivalentAddressGroup endpoint1 = makeAddress("endpoint-addr1", locality1);
      currentState = newState;
    public void shutdown() {
          null, Collections.<DropOverload>emptyList(),
    }
  };
    assertThat(localityStats.totalSuccessfulRequests()).isEqualTo(1L);
        case CONNECTING:
          TestMethodDescriptors.voidMethod(), new Metadata(),
        .isEqualTo("lb");
    assertThat(localityStats.locality()).isEqualTo(locality);
      CreateSubchannelArgs args =
    return AddressFilter.setPathFilter(eag, Collections.singletonList(locality.toString()));
 * limitations under the License.
    assertThat(Iterables.getOnlyElement(clusterStats.droppedRequestsList()).droppedCount())

      });
            .setAttributes(
    EquivalentAddressGroup endpoint = makeAddress("endpoint-addr", locality);
import io.grpc.xds.WeightedTargetLoadBalancerProvider.WeightedTargetConfig;
    ClusterStats clusterStats =
        GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(
    FakeLoadBalancer leafBalancer = Iterables.getOnlyElement(downstreamBalancers);
import static io.grpc.xds.XdsNameResolver.AUTO_HOST_REWRITE_KEY;
          helper.updateBalancingState(
    BackendMetricPropagation backendMetricPropagation = BackendMetricPropagation.fromMetricSpecs(
  }

    assertThat(clusterStats.clusterServiceName()).isEqualTo(EDS_SERVICE_NAME);
import io.grpc.xds.client.LoadStatsManager2.ClusterLocalityStats;
    fakeSubchannel.updateState(ConnectivityStateInfo.forNonError(ConnectivityState.CONNECTING));

  }
        buildWeightedTargetConfig(ImmutableMap.of(locality, 10));

      Subchannel subchannel = helper.createSubchannel(
      throw new UnsupportedOperationException("should not be called");
    ClusterImplConfig config = new ClusterImplConfig(CLUSTER, EDS_SERVICE_NAME, LRS_SERVER_INFO,
import io.grpc.xds.internal.security.SecurityProtocolNegotiators;
        maxConcurrentRequests, Collections.<DropOverload>emptyList(),
    streamTracer3.streamClosed(Status.OK);
import io.grpc.Metadata;
    LoadBalancerProvider weightedTargetProvider = new WeightedTargetLoadBalancerProvider();
        CommonTlsContextTestsUtil.buildUpstreamTlsContext(
  }
        GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(
      return subchannel;
    assertThat(clusterStats.clusterServiceName()).isEqualTo(EDS_SERVICE_NAME);
  }
          .isEqualTo("Cluster max concurrent requests limit of 100 exceeded");
    assertThat(result.getStatus().getDescription()).isEqualTo("not found");
    assertThat(clusterStats.clusterServiceName()).isEqualTo(EDS_SERVICE_NAME);
    assertThat(result.getStatus().isOk()).isTrue();
    public String getPolicyName() {
  public void recordLoadStats() {
    loadBalancer.handleNameResolutionError(Status.UNIMPLEMENTED.withDescription("not found"));
        null, Collections.<DropOverload>emptyList(),
        null, Collections.emptyMap(), backendMetricPropagation);
    @Override
  }
      assertThat(clusterStats.totalDroppedRequests()).isEqualTo(0L);
    EquivalentAddressGroup endpoint = makeAddress("endpoint-addr", locality);
        localityStats.loadMetricStatsMap().get("named2").numRequestsFinishedWithMetric()).isEqualTo(
        @Override
          .isEqualTo("Cluster max concurrent requests limit of 101 exceeded");
      helper.updateBalancingState(state, picker);
    }
          GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(
      switch (newState.getState()) {
    assertThat(childBalancer.config).isSameInstanceAs(weightedTargetConfig);
            weightedTargetProvider, weightedTargetConfig),
    }
 * Tests for {@link ClusterImplLoadBalancer}.
    Map<String, WeightedPolicySelection> targets = new HashMap<>();
    // Config with a new UpstreamTlsContext.
import static com.google.common.base.Preconditions.checkNotNull;

      return new AtomicLong();
  @Test
      assertThat(result.getStatus().getDescription())
    trailersWithOrcaLoadReport.put(ORCA_ENDPOINT_LOAD_METRICS_KEY,
    @Override
    }
      assertThat(subchannel.getAttributes().get(ATTR_SUBCHANNEL_ADDRESS_NAME)).isEqualTo(
    }
        GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(
      assertThat(result.getStatus().isOk()).isTrue();
  public void maxConcurrentRequests_appliedByLbConfig_circuitBreakingEnabledByDefault() {

        SslContextProvider sslContextProvider) {
    // Locality load is reported for one last time in case of loads occurred since the previous
        OrcaLoadReport.newBuilder()
  private void deliverAddressesAndConfig(List<EquivalentAddressGroup> addresses,
  }
    LoadBalancerProvider weightedTargetProvider = new WeightedTargetLoadBalancerProvider();
    streamTracer1.streamClosed(Status.OK);
    Metadata trailersWithOrcaLoadReport1 = new Metadata();


    PickDetailsConsumer detailsConsumer = mock(PickDetailsConsumer.class);
    clusterStats = Iterables.getOnlyElement(loadStatsManager.getClusterStatsReports(CLUSTER));
        null, Collections.<DropOverload>emptyList(),
        ResolvedAddresses.newBuilder()
    assertThat(Iterables.getOnlyElement(clusterStats.droppedRequestsList()).category())
        GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(
        OrcaLoadReport.newBuilder()
    PickResult result = currentPicker.pickSubchannel(pickSubchannelArgs);
            weightedTargetProvider, weightedTargetConfig),
    LoadBalancerProvider weightedTargetProvider = new WeightedTargetLoadBalancerProvider();
    assertThat(clusterStats.totalDroppedRequests()).isEqualTo(1L);
    streamTracer2.streamClosed(Status.UNAVAILABLE);
    }
        Iterables.getOnlyElement(clusterStats.upstreamLocalityStatsList());
    @Override
        new FakeLoadBalancerProvider(XdsLbPolicies.WEIGHTED_TARGET_POLICY_NAME);
            .setApplicationUtilization(1.414)
    streamTracer.inboundTrailers(trailersWithOrcaLoadReport);

    public SslContextProvider findOrCreateClientSslContextProvider(
    assertThat(Iterables.getOnlyElement(clusterStats.droppedRequestsList()).category())
    assertThat(localityStats.loadMetricStatsMap()).doesNotContainKey("named_metrics.named2");
    assertThat(localityStats.loadMetricStatsMap().get("named_metrics.named1").totalMetricValue())
        LRS_SERVER_INFO,
import io.grpc.xds.client.LoadStatsManager2.ClusterDropStats;
          break;
    assertThat(childBalancer.attributes.get(io.grpc.xds.XdsAttributes.XDS_CLIENT))
        null, Collections.emptyMap(), null);
        null, Collections.emptyMap(), backendMetricPropagation);
    assertThat(localityStats.loadMetricStatsMap()).doesNotContainKey("named_metrics.named1");
          clusterName, edsServiceName, locality, backendMetricPropagation);
        this.connectionRequested = true;
      SubchannelPicker picker = new SubchannelPicker() {
      throw new UnsupportedOperationException("should not be called");
  public void endpointAddressesAttachedWithTlsConfig_securityEnabledByDefault() {
  @Test
            .setAddresses(leafBalancer.addresses)
      targets.put(locality.toString(), weightedLocalityLbPolicy);
        SslContextProvider sslContextProvider) {
    }
        "google_cloud_private_spiffe1", true);
            .putNamedMetrics("named2", 1.414)
    FakeLoadBalancer leafBalancer = Iterables.getOnlyElement(downstreamBalancers);
    assertThat(result.getStatus().isOk()).isTrue();
      pickSubchannelArgs = new PickSubchannelArgsImpl(
        Locality.create("other-region", "other-zone", "other-subzone");
    long maxConcurrentRequests = 100L;
    // Leaf balancer is created by Pick First. Get FakeSubchannel created to update attributes
    assertThat(localityStats2.totalErrorRequests()).isEqualTo(1L);
    public String getAuthority() {
    FakeSubchannel fakeSubchannel = helper.subchannels.poll();
        }
    assertThat(currentState).isEqualTo(ConnectivityState.READY);

    assertThat(localityStats2.totalIssuedRequests()).isEqualTo(0L);
    verify(detailsConsumer).addOptionalLabel("grpc.lb.backend_service", CLUSTER);
      new LoadStatsManager2(fakeClock.getStopwatchSupplier());
    pickSubchannelArgs = new PickSubchannelArgsImpl(

    localityStats = Iterables.getOnlyElement(clusterStats.upstreamLocalityStatsList());
        null, Collections.<DropOverload>emptyList(),
    @Override
    loadBalancer.handleNameResolutionError(
                Attributes.newBuilder()
    CreateSubchannelArgs args =
        case TRANSIENT_FAILURE:
    verify(detailsConsumer).addOptionalLabel("grpc.lb.backend_service", CLUSTER);
    clusterStats = Iterables.getOnlyElement(loadStatsManager.getClusterStatsReports(CLUSTER));
  private static final String AUTHORITY = "api.google.com";
    assertThat(localityStats.loadMetricStatsMap()).doesNotContainKey("named_metrics.named2");

    assertThat(localityStats2.totalSuccessfulRequests()).isEqualTo(0L);
  private final Object roundRobin = GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(
          eag.getAttributes().get(SecurityProtocolNegotiators.ATTR_SSL_CONTEXT_PROVIDER_SUPPLIER);
      assertThat(clusterStats.totalDroppedRequests()).isEqualTo(1L);
          .isEqualTo("authority-host-name");
import io.grpc.Attributes;
    WeightedTargetConfig weightedTargetConfig =
    Metadata trailersWithOrcaLoadReport = new Metadata();
        .isEqualTo("cannot reach server");
          new WeightedPolicySelection(weight, roundRobin);
    }
    loadBalancer.acceptResolvedAddresses(
        GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(pickFirstProvider,
        null, Collections.<DropOverload>emptyList(),
    deliverAddressesAndConfig(Arrays.asList(endpoint1, endpoint2), config);
  @Test
      listener.onSubchannelState(newState);
    FakeSubchannel fakeSubchannel = helper.subchannels.poll();
      assertThat(eag.getAttributes().get(io.grpc.xds.XdsAttributes.ATTR_CLUSTER_NAME))
  private final List<FakeLoadBalancer> downstreamBalancers = new ArrayList<>();
    assertThat(localityStats.loadMetricStatsMap().get("named3").totalMetricValue()).isWithin(

  }
    boolean originalVal = LoadStatsManager2.isEnabledOrcaLrsPropagation;
    }
      assertThat(result.getStatus().isOk()).isTrue();
    public void handleNameResolutionError(Status error) {
        Iterables.getOnlyElement(loadStatsManager.getClusterStatsReports(CLUSTER));
  public void nameResolutionError_beforeChildPolicyInstantiated_returnErrorPickerToUpstream() {

    assertThat(localityStats.loadMetricStatsMap()).doesNotContainKey("application_utilization");
import static com.google.common.truth.Truth.assertThat;
      fakeSubchannel.updateState(ConnectivityStateInfo.forTransientFailure(
      }
    public Attributes getConnectedAddressAttributes() {
    fakeSubchannel.updateState(ConnectivityStateInfo.forNonError(ConnectivityState.CONNECTING));
  public void pick_noResult_addsClusterLabel() {
      public boolean equals(Object o) {

import io.grpc.ClientStreamTracer;
  private final class FakeLoadBalancer extends LoadBalancer {

        ClientStreamTracer.StreamInfo.newBuilder().build(), new Metadata());

    ClusterImplConfig config = new ClusterImplConfig(CLUSTER, EDS_SERVICE_NAME, LRS_SERVER_INFO,
            .setAttributes(
        null, Collections.<DropOverload>emptyList(),
      assertThat(result.getStatus().isOk()).isFalse();
import com.google.common.collect.ImmutableMap;
  public void
    boolean originalEnableCircuitBreaking = ClusterImplLoadBalancer.enableCircuitBreaking;
    fakeSubchannel.updateState(ConnectivityStateInfo.forNonError(ConnectivityState.CONNECTING));
              new FixedResultPicker(PickResult.withSubchannel(subchannel)));
      }
        2L);
        Iterables.getOnlyElement(loadStatsManager.getClusterStatsReports(CLUSTER));
  @Test
 * See the License for the specific language governing permissions and
    }
          return true;
        }
import com.google.common.collect.Iterables;
    config = new ClusterImplConfig(CLUSTER, EDS_SERVICE_NAME, LRS_SERVER_INFO,
    WeightedTargetConfig weightedTargetConfig =
        public PickResult pickSubchannel(PickSubchannelArgs args) {
    fakeSubchannel.setConnectedEagIndex(0);
      };
    @Override

      Locality.create("test-region", "test-zone", "test-subzone");
      return syncContext;
          break;
            .putNamedMetrics("named1", 3.14159)
      fakeSubchannel.setConnectedEagIndex(0);
  @Before
    @Override
      public int hashCode() {
  @Test
    subtest_maxConcurrentRequests_appliedWithDefaultValue(true);
import io.grpc.xds.EnvoyServerProtoData.UpstreamTlsContext;
        }
 * you may not use this file except in compliance with the License.
        default:
    assertThat(clusterStats.clusterServiceName()).isEqualTo(EDS_SERVICE_NAME);
    System.setProperty("GRPC_EXPERIMENTAL_XDS_AUTHORITY_REWRITE", "true");
    // makeAddress() for the test.
    ClusterImplLoadBalancer.enableCircuitBreaking = false;

    private Status upstreamError;
    config = new ClusterImplConfig(CLUSTER, EDS_SERVICE_NAME, LRS_SERVER_INFO, null,
      assertThat(result.getStatus().isOk()).isFalse();
        GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(
    EquivalentAddressGroup endpoint = makeAddress("endpoint-addr", locality);
      this.policyName = policyName;
      config = resolvedAddresses.getLoadBalancingPolicyConfig();

    fakeSubchannel.updateState(ConnectivityStateInfo.forNonError(ConnectivityState.READY));
    UpstreamLocalityStats localityStats = Iterables.getOnlyElement(
    assertThat(localityStats2.locality()).isEqualTo(locality2);
    deliverAddressesAndConfig(Arrays.asList(endpoint1, endpoint2), config);
        null, Collections.emptyMap(), null);
    assertThat(subchannel.getAttributes().get(ATTR_SUBCHANNEL_ADDRESS_NAME)).isNull();
    LoadBalancerProvider weightedTargetProvider = new WeightedTargetLoadBalancerProvider();
    public LoadBalancer newLoadBalancer(Helper helper) {
      String authorityHostname) {
import static org.mockito.ArgumentMatchers.anyInt;
    assertThat(clusterStats.clusterServiceName()).isEqualTo(EDS_SERVICE_NAME);
    List<UpstreamLocalityStats> upstreamLocalityStatsList =

    deliverAddressesAndConfig(Arrays.asList(endpoint1), config);
        ClientStreamTracer.StreamInfo.newBuilder().build(), new Metadata());  // 101th request
      assertThat(result.getStatus().isOk()).isTrue();
    assertThat(result.getStatus().isOk()).isTrue();
  public void maxConcurrentRequests_appliedWithDefaultValue_circuitBreakingEnabledByDefault() {
  }
      }

        }
import org.junit.runner.RunWith;
    WeightedTargetConfig weightedTargetConfig =
            pickFirstConfig),
    subchannel.updateAddresses(leafBalancer.addresses);
    EquivalentAddressGroup eag = new EquivalentAddressGroup(new FakeSocketAddress(name),
    clusterStats = Iterables.getOnlyElement(loadStatsManager.getClusterStatsReports(CLUSTER));
    loadBalancer.shutdown();
      loadBalancer.shutdown();
    assertThat(

            .setAddresses(addresses)
    PickResult result = currentPicker.pickSubchannel(pickSubchannelArgs);
        LRS_SERVER_INFO,

            weightedTargetProvider, weightedTargetConfig),
  public void setUp() {
    FakeLoadBalancerProvider weightedTargetProvider =
    for (EquivalentAddressGroup eag : subchannel.getAllAddresses()) {
  /**
        maxConcurrentRequests, Collections.<DropOverload>emptyList(),

    for (EquivalentAddressGroup eag : subchannel.getAllAddresses()) {
    Object wrrLocalityConfig = new Object();

        null, Collections.<DropOverload>emptyList(),
        "authority-host-name");
      assertThat(result.getAuthorityOverride()).isEqualTo("authority-host-name");
      leafBalancer.deliverSubchannelState(subchannel, ConnectivityState.READY);
  }
          .isNull();
      assertThat(clusterStats.totalDroppedRequests()).isEqualTo(0L);
    leafBalancer.createSubChannel();
    FakeLoadBalancer leafBalancer = Iterables.getOnlyElement(downstreamBalancers);
    assertThat(clusterStats.totalDroppedRequests()).isEqualTo(0L);
        Locality.create("test-region", "test-zone", "test-subzone");
    // Simulates leaf load balancer creating subchannels.
        Arrays.asList("application_utilization", "cpu_utilization", "named_metrics.named1"));
            weightedTargetProvider, weightedTargetConfig),
    ClusterImplConfig config = new ClusterImplConfig(CLUSTER, EDS_SERVICE_NAME, LRS_SERVER_INFO,
      assertThat(supplier.isShutdown()).isFalse();
        Iterables.getOnlyElement(clusterStats.upstreamLocalityStatsList());
  private static EquivalentAddressGroup makeAddress(final String name, Locality locality) {
import io.grpc.xds.client.BackendMetricPropagation;
    ClusterImplLoadBalancer.enableCircuitBreaking = false;
      upstreamError = error;
        helper.updateBalancingState(
        ClientStreamTracer.StreamInfo.newBuilder().build(), new Metadata());  // first RPC call
    PickResult result = currentPicker.pickSubchannel(pickSubchannelArgs);
      streamTracerFactory.newClientStreamTracer(
    }

    ClusterImplConfig config = new ClusterImplConfig(CLUSTER, EDS_SERVICE_NAME, LRS_SERVER_INFO,
    ClientStreamTracer streamTracer = result.getStreamTracerFactory().newClientStreamTracer(
  // Verifies https://github.com/grpc/grpc-java/issues/11434.
          break;
      this.connectedAttributes = eags.get(eagIndex).getAttributes();
    assertThat(localityStats.loadMetricStatsMap().get("cpu_utilization").totalMetricValue())
import org.junit.Rule;
    private Attributes connectedAttributes;
    Subchannel createSubChannel() {
    FakeLoadBalancerProvider weightedTargetProvider =
          "authority-host-name");

    }
    deliverAddressesAndConfig(Collections.singletonList(endpoint), config);
    fakeSubchannel.updateState(ConnectivityStateInfo.forNonError(ConnectivityState.CONNECTING));
      fakeSubchannel.updateState(ConnectivityStateInfo.forNonError(ConnectivityState.CONNECTING));
        ClientStreamTracer.StreamInfo.newBuilder().build(), new Metadata());
    assertThat(result.getStatus().isOk()).isTrue();
    deliverAddressesAndConfig(Collections.singletonList(endpoint), config);
    }
                Attributes.newBuilder()
  @After
    upstreamTlsContext = CommonTlsContextTestsUtil.buildUpstreamTlsContext(
      return eags;
    // Locality load is reported for one last time in case of loads occurred since the previous
    public SslContextProvider releaseServerSslContextProvider(
    Object weightedTargetConfig = new Object();
import org.mockito.junit.MockitoJUnit;
   * Create a locality-labeled address.
 * distributed under the License is distributed on an "AS IS" BASIS,
    result.getStreamTracerFactory().newClientStreamTracer(
    assertThat(localityStats.loadMetricStatsMap().containsKey("named3")).isTrue();
    }
          }
    for (int i = 0; i < maxConcurrentRequests; i++) {
        buildWeightedTargetConfig(ImmutableMap.of(locality, 10));
            .build();
  public void dropRpcsWithRespectToLbConfigDropCategories() {
          if (state.getState() == ConnectivityState.IDLE) {
            weightedTargetProvider, weightedTargetConfig),
    public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
    @Override

    FakeLoadBalancer leafBalancer = Iterables.getOnlyElement(downstreamBalancers);
    subchannel.shutdown();
      assertThat(clusterStats.totalDroppedRequests()).isEqualTo(1L);

    CreateSubchannelArgs args =
    public AtomicLong getOrCreate(String cluster, @Nullable String edsServiceName) {
  @Test
import io.grpc.xds.client.Bootstrapper.ServerInfo;
      }
    assertThat(localityStats.loadMetricStatsMap().get("application_utilization").totalMetricValue())
    public ClusterDropStats addClusterDropStats(
    config = new ClusterImplConfig(CLUSTER, EDS_SERVICE_NAME, LRS_SERVER_INFO,
    assertThat(childBalancer.config).isSameInstanceAs(wrrLocalityConfig);
    class FakeSocketAddress extends SocketAddress {
      assertThat(result.getStatus().getCode()).isEqualTo(Code.UNAVAILABLE);
    }
  public void handleResolvedAddresses_propagateToChildPolicy() {
        GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(
        .isWithin(TOLERANCE).of(1.414);
        Iterables.getOnlyElement(loadStatsManager.getClusterStatsReports(CLUSTER));
    FakeLoadBalancerProvider weightedTargetProvider =
    assertThat(currentState).isEqualTo(ConnectivityState.READY);
        loadStatsManager.getClusterStatsReports(CLUSTER));
    UpstreamLocalityStats localityStats2 = Iterables.find(upstreamLocalityStatsList,
      WeightedTargetConfig weightedTargetConfig =
    assertThat(localityStats2.totalErrorRequests()).isEqualTo(0L);
    public ClusterLocalityStats addClusterLocalityStats(
/**
    assertThat(currentState).isEqualTo(ConnectivityState.READY);
            weightedTargetProvider, weightedTargetConfig),
    }
    for (EquivalentAddressGroup eag : subchannel.getAllAddresses()) {
  }

    } finally {
    LoadBalancerProvider weightedTargetProvider = new WeightedTargetLoadBalancerProvider();
    @Override
    assertThat(clusterStats.clusterServiceName()).isEqualTo(EDS_SERVICE_NAME);
  private final CallCounterProvider callCounterProvider = new CallCounterProvider() {
    @Override
import io.grpc.ConnectivityStateInfo;
      subchannel.start(infoObject -> {
      @Override
  @Test
    assertThat(clusterStats.totalDroppedRequests()).isEqualTo(0L);
import io.grpc.xds.client.Locality;
    assertThat(xdsClientRefs).isEqualTo(0);
        buildWeightedTargetConfig(ImmutableMap.of(locality, 10));
            .putNamedMetrics("named2", -1.618).build());
    ClusterImplConfig config = new ClusterImplConfig(CLUSTER, EDS_SERVICE_NAME, LRS_SERVER_INFO,
      assertThat(clusterStats.totalDroppedRequests()).isEqualTo(1L);
      subchannels.add(subchannel);
    assertThat(localityStats2.totalRequestsInProgress()).isEqualTo(0L);
    assertThat(localityStats.totalIssuedRequests()).isEqualTo(3L);
    @Override
    LoadStatsManager2.isEnabledOrcaLrsPropagation = true;
      fakeSubchannel.updateState(ConnectivityStateInfo.forNonError(ConnectivityState.READY));
    streamTracer1.inboundTrailers(trailersWithOrcaLoadReport1);
  @Test

    WeightedTargetConfig weightedTargetConfig =

    try {
    }
import io.grpc.LoadBalancer;
    FakeSubchannel fakeSubchannel = helper.subchannels.poll();
            assertWithMessage("Connection requested").that(this.connectionRequested).isTrue();
    loadBalancer.acceptResolvedAddresses(
   * to the newer load_balancing_policy then the child policy can switch from weighted_target to
  }
  }
      attributes.set(XdsInternalAttributes.ATTR_ADDRESS_NAME, authorityHostname);
    @Override
    subchannel.shutdown();


    streamTracer.streamClosed(Status.OK);
              ConnectivityState.READY,
            weightedTargetProvider, weightedTargetConfig),
    fakeSubchannel.updateState(ConnectivityStateInfo.forNonError(ConnectivityState.READY));
    assertThat(localityStats.totalSuccessfulRequests()).isEqualTo(1L);
    subchannel = leafBalancer.helper.createSubchannel(args);  // creates new connections
          .isEqualTo("Cluster max concurrent requests limit of 1024 exceeded");
    PickResult result = currentPicker.pickSubchannel(pickSubchannelArgs);

    FakeLoadBalancerProvider wrrLocalityProvider =
    assertThat(result.getAuthorityOverride()).isNull();
    @Override
    leafBalancer.deliverSubchannelState(subchannel, ConnectivityState.READY);
    ClusterImplConfig configWithWrrLocality = new ClusterImplConfig(CLUSTER, EDS_SERVICE_NAME,
        .set(EquivalentAddressGroup.ATTR_LOCALITY_NAME, locality.toString());
    deliverAddressesAndConfig(Collections.singletonList(endpoint), config);
    private boolean connectionRequested;
import io.grpc.LoadBalancerRegistry;
        .getDefaultRegistry().getProvider("pick_first");
        TOLERANCE).of(-1.618 + 1.414);
    EquivalentAddressGroup endpoint = makeAddress("endpoint-addr", locality);
 * You may obtain a copy of the License at
    assertThat(downstreamBalancers).hasSize(1);  // one leaf balancer
    // Removes UpstreamTlsContext from the config.
    verify(detailsConsumer).addOptionalLabel("grpc.lb.locality", locality.toString());
    }
    }
      TestMethodDescriptors.voidMethod(), new Metadata(), CallOptions.DEFAULT, detailsConsumer);

      assertThat(
      private final String name;
    fakeSubchannel.updateState(ConnectivityStateInfo.forNonError(ConnectivityState.READY));
    private Object config;
    void deliverSubchannelState(final Subchannel subchannel, ConnectivityState state) {
        null, Collections.singletonList(DropOverload.create("throttle", 500_000)),
  private static final class FakeTlsContextManager implements TlsContextManager {
    leafBalancer.createSubChannel();

  }
    clusterStats = Iterables.getOnlyElement(loadStatsManager.getClusterStatsReports(CLUSTER));

    public void updateState(ConnectivityStateInfo newState) {
}

    assertThat(result.getStatus().isOk()).isTrue();
  private static EquivalentAddressGroup makeAddress(final String name, Locality locality,
    assertThat(currentState).isEqualTo(ConnectivityState.READY);
          CallOptions.DEFAULT.withOption(AUTO_HOST_REWRITE_KEY, true), detailsConsumer);
  private final class FakeLbHelper extends LoadBalancer.Helper {
    PickResult result = currentPicker.pickSubchannel(pickSubchannelArgs);
    public int getPriority() {
    assertThat(childBalancer.upstreamError.getCode()).isEqualTo(Code.UNAVAILABLE);
      return subchannel;
        null, Collections.<DropOverload>emptyList(),
          .isEqualTo(CLUSTER);
        .getConfig();
      assertThat(result.getStatus().getCode()).isEqualTo(Code.UNAVAILABLE);
public class ClusterImplLoadBalancerTest {
      assertThat(supplier.getTlsContext()).isEqualTo(upstreamTlsContext);
import io.grpc.LoadBalancer.SubchannelPicker;
    public boolean isAvailable() {
    Subchannel subchannel = leafBalancer.createSubChannel();
  @Test
        TOLERANCE).of(0.009);
    assertThat(Iterables.getOnlyElement(childBalancer.addresses)).isEqualTo(endpoint);
  private static final ServerInfo LRS_SERVER_INFO =
            wrrLocalityProvider, wrrLocalityConfig),
    FakeLoadBalancerProvider(String policyName) {
    boolean originalVal = LoadStatsManager2.isEnabledOrcaLrsPropagation;
    Subchannel subchannel = leafBalancer.helper.createSubchannel(args);
      return tlsContextManager;
    //  Config update updates drop policies.

            weightedTargetProvider, weightedTargetConfig),
import java.util.LinkedList;
    LoadBalancerProvider weightedTargetProvider = new WeightedTargetLoadBalancerProvider();
    fakeSubchannel.setConnectedEagIndex(0);
    fakeSubchannel.updateState(ConnectivityStateInfo.forNonError(ConnectivityState.READY));
  }
    ClusterImplConfig config = new ClusterImplConfig(CLUSTER, EDS_SERVICE_NAME, LRS_SERVER_INFO,
    EquivalentAddressGroup endpoint2 = makeAddress("endpoint-addr2", locality);
    ClusterStats clusterStats =

    EquivalentAddressGroup endpoint = makeAddress("endpoint-addr", locality);
          return result;
    fakeSubchannel.setConnectedEagIndex(0);
    Object pickFirstConfig = pickFirstProvider.parseLoadBalancingPolicyConfig(new HashMap<>())
            weightedTargetProvider, weightedTargetConfig),
    FakeLoadBalancer childBalancer = Iterables.getOnlyElement(downstreamBalancers);
    assertThat(localityStats.loadMetricStatsMap().get("named2").totalMetricValue()).isWithin(
    assertThat(localityStats.totalIssuedRequests()).isEqualTo(0L);
    UpstreamLocalityStats localityStats =
    ClusterImplConfig config = new ClusterImplConfig(CLUSTER, EDS_SERVICE_NAME, LRS_SERVER_INFO,
        ClientStreamTracer.StreamInfo.newBuilder().build(), new Metadata());  // second RPC call
    @Override
    } else {
 */
        CreateSubchannelArgs.newBuilder()
  }

    Metadata trailersWithOrcaLoadReport = new Metadata();
  private ConnectivityState currentState;
import io.grpc.LoadBalancer.PickSubchannelArgs;
  private PickSubchannelArgs pickSubchannelArgs = new PickSubchannelArgsImpl(

    assertThat(currentState).isEqualTo(ConnectivityState.READY);
    assertThat(localityStats.loadMetricStatsMap().containsKey("named1")).isTrue();
    assertThat(localityStats.loadMetricStatsMap().isEmpty()).isTrue();
    fakeSubchannel.updateState(ConnectivityStateInfo.forNonError(ConnectivityState.READY));
import io.grpc.testing.TestMethodDescriptors;
import io.grpc.xds.Endpoints.DropOverload;
            weightedTargetProvider, weightedTargetConfig),
        null, Collections.emptyMap(), null);
import io.grpc.util.GracefulSwitchLoadBalancer;
    fakeSubchannel.updateState(ConnectivityStateInfo.forNonError(ConnectivityState.CONNECTING));

      return 0;  // doesn't matter

    subtest_maxConcurrentRequests_appliedByLbConfig(true);
            .setRpsFractional(0.905).putNamedMetrics("named1", 2.718)
import java.util.Queue;
    assertThat(localityStats.totalErrorRequests()).isEqualTo(0L);
    LoadBalancerProvider weightedTargetProvider = new WeightedTargetLoadBalancerProvider();
    FakeLoadBalancer childBalancer = Iterables.getOnlyElement(downstreamBalancers);
      SslContextProviderSupplier supplier =
    assertThat(childBalancer.name).isEqualTo(XdsLbPolicies.WEIGHTED_TARGET_POLICY_NAME);
import io.grpc.xds.internal.security.SslContextProviderSupplier;

      @Override
    assertThat(leafBalancer.name).isEqualTo("round_robin");

    public void setConnectedEagIndex(int eagIndex) {
      assertThat(result.getStatus().getDescription())
    assertThat(loadStatsManager.getClusterStatsReports(CLUSTER)).isEmpty();
        TestMethodDescriptors.voidMethod(), new Metadata(), CallOptions.DEFAULT, detailsConsumer);
          "authority-host-name");
      ClusterImplConfig config) {
    LoadBalancerProvider pickFirstProvider = LoadBalancerRegistry
  @Test
    assertThat(result.getStatus().isOk()).isTrue();
        GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(
    FakeSubchannel fakeSubchannel = helper.subchannels.poll();
  }
import io.grpc.xds.client.LoadReportClient;
    assertThat(localityStats.loadMetricStatsMap()).containsKey("named_metrics.named1");
    EquivalentAddressGroup endpoint = makeAddress("endpoint-addr", locality);
        OrcaLoadReport.newBuilder().setApplicationUtilization(0.99).setMemUtilization(0.123)
    pickSubchannelArgs = new PickSubchannelArgsImpl(
    public TlsContextManager getSecurityConfig() {
    public void refreshNameResolution() {}
    assertThat(result.getStatus().isOk()).isTrue();
    }
        2L);
import io.grpc.LoadBalancer.ResolvedAddresses;

    // Faksubchannel mimics update address and returns different locality
        localityStats.loadMetricStatsMap().get("named3").numRequestsFinishedWithMetric()).isEqualTo(
    clusterStats = Iterables.getOnlyElement(loadStatsManager.getClusterStatsReports(CLUSTER));
    }
    private final List<EquivalentAddressGroup> eags;
    public Map<ServerInfo, LoadReportClient> getServerLrsClientMap() {
        Status.UNAVAILABLE.withDescription("cannot reach server"));
    assertThat(localityStats.locality()).isEqualTo(locality1);

    // One locality with two endpoints.
    assertThat(downstreamBalancers).isEmpty();
    config = new ClusterImplConfig(CLUSTER, EDS_SERVICE_NAME, LRS_SERVER_INFO,

    leafBalancer.createSubChannel();
 *
    public void requestConnection() {
  private ClusterImplLoadBalancer loadBalancer;
  public void
    }
    deliverAddressesAndConfig(Arrays.asList(endpoint1, endpoint2), config);
    assertThat(result.getStatus().isOk()).isFalse();
import io.grpc.EquivalentAddressGroup;
    assertThat(localityStats.loadMetricStatsMap().containsKey("named2")).isTrue();
    return makeAddress(name, locality, null);
    UpstreamLocalityStats localityStats =
                    .set(io.grpc.xds.XdsAttributes.XDS_CLIENT, xdsClient)
    // Sub Channel wrapper args won't have the address name although addresses will.
        null, Collections.<DropOverload>emptyList(),

    public SslContextProvider findOrCreateServerSslContextProvider(
    ClientStreamTracer streamTracer2 = result.getStreamTracerFactory().newClientStreamTracer(
    fakeSubchannel.updateState(ConnectivityStateInfo.forNonError(ConnectivityState.READY));
    }
              ConnectivityState.READY,
        .isEqualTo(1L);
        case READY:
  private void subtest_maxConcurrentRequests_appliedWithDefaultValue(
        GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(
            .build();
        null, Collections.<DropOverload>emptyList(),
    PickDetailsConsumer detailsConsumer = mock(PickDetailsConsumer.class);
    ClientStreamTracer streamTracer1 = result.getStreamTracerFactory().newClientStreamTracer(
      new FakeLoadBalancerProvider("round_robin"), null);
            .build());
    ClusterStats clusterStats = Iterables.getOnlyElement(
    boolean originalEnableCircuitBreaking = ClusterImplLoadBalancer.enableCircuitBreaking;
      return loadStatsManager.getClusterDropStats(clusterName, edsServiceName);
        null, Collections.emptyMap(), null);
    EquivalentAddressGroup endpoint = makeAddress("endpoint-addr", locality);
    EquivalentAddressGroup endpoint1 = makeAddress("endpoint-addr1", locality);
   */
        case IDLE:
    assertThat(localityStats.totalErrorRequests()).isEqualTo(1L);
    assertThat(result.getStatus().getCode()).isEqualTo(Code.UNAVAILABLE);

    assertThat(Iterables.getOnlyElement(leafBalancer.addresses).getAddresses())
    result = currentPicker.pickSubchannel(pickSubchannelArgs);

        GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(
      @Override
    }
    assertThat(clusterStats.clusterServiceName()).isEqualTo(EDS_SERVICE_NAME);
      return connectedAttributes;
  public void handleResolvedAddresses_childPolicyChanges() {
import org.junit.Test;
      FakeLoadBalancer leafBalancer = Iterables.getOnlyElement(downstreamBalancers);
        if (!(o instanceof FakeSocketAddress)) {
import io.grpc.xds.client.Stats.UpstreamLocalityStats;
      EquivalentAddressGroup endpoint1 = makeAddress("endpoint-addr1", locality,
    LoadBalancerProvider weightedTargetProvider = new WeightedTargetLoadBalancerProvider();
    FakeSubchannel fakeSubchannel = helper.subchannels.poll();
      downstreamBalancers.add(balancer);
      assertThat(result.getStatus().getCode()).isEqualTo(Code.UNAVAILABLE);
      assertThat(supplier.isShutdown()).isTrue();
        endpointWithAuthorityHostname_autoHostRewriteNotEnabled_pickResultNoAuthorityHostname() {
        new FakeLoadBalancerProvider(XdsLbPolicies.WRR_LOCALITY_POLICY_NAME);
    // Simulates leaf load balancer creating subchannels.
  private static final class FakeSubchannel extends Subchannel {
    // Config update increments circuit breakers max_concurrent_requests threshold.
import static com.google.common.truth.Truth.assertWithMessage;
import javax.annotation.Nullable;
        endpointsWithAuthorityHostname_autoHostRewriteEnabled_pickResultHasAuthorityHostname() {
    }
import io.grpc.LoadBalancer.CreateSubchannelArgs;
    assertThat(localityStats1.totalIssuedRequests()).isEqualTo(0L);
    for (EquivalentAddressGroup eag : subchannel.getAllAddresses()) {
      new PickDetailsConsumer() {});
  @Test
    }

    });
      return sslContextProvider;
    assertThat(Iterables.getOnlyElement(downstreamBalancers)).isSameInstanceAs(leafBalancer);
    }
import org.junit.Before;
      if (state.getState() == ConnectivityState.IDLE) {
import io.grpc.xds.internal.XdsInternalAttributes;
        buildWeightedTargetConfig(ImmutableMap.of(locality, 10));
      FakeLoadBalancer balancer = new FakeLoadBalancer(policyName, helper);
      assertThat(result.getStatus().getDescription())
import io.grpc.internal.FakeClock;
      WeightedPolicySelection weightedLocalityLbPolicy =
      if (infoObject.getState() == ConnectivityState.READY) {
    } else {
      PickResult result = currentPicker.pickSubchannel(pickSubchannelArgs);
        .isEqualTo("throttle");
      ClusterImplConfig config = new ClusterImplConfig(CLUSTER, EDS_SERVICE_NAME, LRS_SERVER_INFO,
    deliverAddressesAndConfig(Arrays.asList(endpoint1, endpoint2), config);
        GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(
    UpstreamLocalityStats localityStats1 = Iterables.find(upstreamLocalityStatsList,
    assertThat(localityStats.totalRequestsInProgress()).isEqualTo(1L);
    assertThat(childBalancer.attributes.get(NameResolver.ATTR_BACKEND_SERVICE)).isEqualTo(CLUSTER);
        null, Collections.emptyMap(), null);
    ClusterStats clusterStats =
      assertThat(result.getStatus().isOk()).isTrue();
      return attrs;
 * Copyright 2020 The gRPC Authors

    assertThat(childBalancer.config).isSameInstanceAs(weightedTargetConfig);
    deliverAddressesAndConfig(Collections.singletonList(endpoint), config);
            .putNamedMetrics("named3", 0.009).build());
    trailersWithOrcaLoadReport2.put(ORCA_ENDPOINT_LOAD_METRICS_KEY,
import io.grpc.xds.internal.security.SslContextProvider;
          "endpoint-load-metrics-bin",
        Iterables.getOnlyElement(loadStatsManager.getClusterStatsReports(CLUSTER));
          helper.updateBalancingState(
  @Test

      Subchannel subchannel = leafBalancer.helper.createSubchannel(args);

    deliverAddressesAndConfig(Collections.singletonList(endpoint), config);

        Iterables.getOnlyElement(loadStatsManager.getClusterStatsReports(CLUSTER));
              new FixedResultPicker(PickResult.withSubchannel(subchannel)));

    FakeLoadBalancer(String name, Helper helper) {
        Iterables.getOnlyElement(loadStatsManager.getClusterStatsReports(CLUSTER));
  private static final double TOLERANCE = 1.0e-10;
