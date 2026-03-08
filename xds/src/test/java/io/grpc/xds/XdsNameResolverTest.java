
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
    xdsClient.deliverLdsUpdateForRdsName(RDS_RESOURCE_NAME);
    resolver.start(mockListener);
  @Mock
            Route.forAction(
      deliverRdsUpdate(resourceName, ImmutableList.of(virtualHost));
   */
    void deliverLdsUpdateWithFaultInjection(
    assertThat(result.getAttributes().get(XdsAttributes.XDS_CLIENT)).isNotNull();
    assertClusterResolutionResult(call1, cluster1);
        null);
          }
    assertClusterResolutionResult(call1, cluster1);
        Arrays.asList(cluster1, cluster2), (Map<String, ?>) result.getServiceConfig().getConfig());
    xdsClient.deliverRdsUpdate(RDS_RESOURCE_NAME, Collections.singletonList(virtualHost));
    }

    ImmutableList<StatefulFilter> lds1Snapshot = statefulFilterProvider.getAllInstances();
    Route route2 = Route.forAction(
      targetUri = new URI(AUTHORITY);
                    true, true, false, false)))))
    assertThat(status.getCode()).isEqualTo(Code.UNAVAILABLE);
        ImmutableMap.of(
          overrideConfig);
        .isSameInstanceAs(configSelector);
        null,

    assertWithMessage("RDS 3: Expected Filter instances to be reused on per-route filter overrides")

      targets.add(target);

import static org.mockito.Mockito.verifyNoInteractions;

        observer, Status.INTERNAL.withDescription("RPC terminated due to fault injection"));
    verify(mockListener).onResult2(resolutionResultCaptor.capture());
    try {
                ImmutableMap.of()),
    assertServiceConfigForLoadBalancingConfig(
        .that(lds4Snapshot).hasSize(3);
import io.grpc.LoadBalancer.PickSubchannelArgs;
    clientCall.start(new NoopClientCallListener<>(), new Metadata());
          ImmutableMap.of(

    assertThat(error.getCode()).isEqualTo(Code.UNAVAILABLE);
        syncContext, scheduler, xdsClientPoolFactory, mockRandom,
        RDS_RESOURCE_NAME, httpFilterFaultConfig);
        perRouteOverrides);
        + "      \"maxAttempts\" : 4,\n"


    List<Map<String, ?>> rawMethodConfigs =
 */
    verify(mockListener, never()).onError(any(Status.class));
        cluster1, httpFilterFaultConfig, virtualHostFaultConfig, routeFaultConfig,
            httpMaxStreamDurationNano, virtualHosts, null));
    ResolutionResult result = resolutionResultCaptor.getValue();
        List<ResourceWatcher<EdsUpdate>> edsCopy = edsWatchers.values().stream()
                ImmutableMap.of())));
      // Verify the raw service config contains a single method config for method with the
        .isEqualTo("io.grpc.internal.ManagedChannelServiceConfig");
    verifyRpcSucceeded(observer);
   * LDS update.

        Arrays.asList(
      }
    void deliverLdsResourceNotFound() {
    verify(listener).onClose(errorCaptor.capture(), any(Metadata.class));
        Collections.emptyMap(), CallOptions.DEFAULT);
    xdsClient.deliverError(Status.UNAVAILABLE.withDescription("server unreachable"));
    verify(mockListener, times(2)).onResult2(resolutionResultCaptor.capture());
    List<Map<String, ?>> rawLbConfigs =
        List<ResourceWatcher<RdsUpdate>> resourceWatchers =
        targetUri, null, serviceAuthority, null, serviceConfigParser, syncContext,
            + "              \"cluster\": \"cluster-baz\"\n"
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();

    assertThat(lds1Filter2.isShutdown()).isFalse();
      .setScheduledExecutorService(fakeClock.getScheduledExecutorService())
    // because maxActiveFaults is exceeded.
    xdsClient.deliverLdsResourceNotFound();
    resolver.start(mockListener);
        edsCopy.forEach(w -> w.onResourceChanged(StatusOr.fromStatus(error)));

    VirtualHost virtualHost = VirtualHost.create("does not matter",
        JsonUtil.getObject(lbConfig, "cluster_manager_experimental");
    // LDS 4: Filter "STATEFUL_2" added back.
    assertThat(error.getCause()).hasMessageThat().contains("Invalid bootstrap");
    httpFilterFaultConfig = FaultConfig.create(

import io.grpc.xds.VirtualHost.Route.RouteAction.HashPolicy;
    Result result = configSelector.selectConfig(
    public ConfigOrError parseServiceConfig(Map<String, ?> rawServiceConfig) {
          break;
    FaultConfig httpFilterFaultConfig = FaultConfig.create(

    StatefulFilter.Provider statefulFilterProvider = filterStateTestSetupResolver();
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
    Object config = selectResult.getConfig();
    assertThat(result.getAttributes().get(XdsAttributes.XDS_CLIENT)).isNotNull();
    }
    when(mockListener.onResult2(any())).thenReturn(Status.OK);
      return "foo.authority";
                    null,

    resolver.start(mockListener);
    VirtualHost vhost = filterStateTestVhost();
      });
        weightedClusterFaultConfig);
            ImmutableList.copyOf(rdsWatchers.get(resourceName));


    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
    Map<String, ?> lbConfig2 = Iterables.getOnlyElement(rawLbConfigs2);
  }
  public void resolved_fallbackToHttpMaxStreamDurationAsTimeout() {
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
                    null,
    assertThat(status.getDescription())
    // Simulate management server adds back the previously used RDS resource.
      .build();
    }
        .isEqualTo(expectedServiceConfig);
  @SuppressWarnings("unchecked")
        call.methodDescriptor, CallOptions.DEFAULT, channel);
    assertThat(error.getDescription()).contains("server unreachable");
          assertThat(rdsWatchers).containsKey(resourceName);
  private TestCall<?, ?> testCall;
            + "          \"lbPolicy\": [{\n"
    testCall.deliverErrorStatus();
    ResolutionResult result = resolutionResultCaptor.getValue();
        RouteMatch.withPathExactOnly("HelloService/hi"),
    // header abort, no header rate, fix rate = 0
        + "    \"retryPolicy\": {\n"
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
      @Override
    observer = startNewCall(TestMethodDescriptors.voidMethod(), configSelector,
    expectedLdsResourceName =
  public void resolved_raceBetweenCallAndRepeatedResourceUpdate() {
            + "            }\n"
        "childPolicy",
  @Test
        FaultDelay.forFixedDelay(5000L, FaultConfig.FractionalPercent.perMillion(1000_000)),
 * Unless required by applicable law or agreed to in writing, software

    return filterStateTestVhost(NO_FILTER_OVERRIDES);
        "{\n"
    expectedLdsResourceName =
    } else {
        configSelector, Collections.emptyMap(), CallOptions.DEFAULT);
            + "                \"lookupService\": \"rls.bigtable.google.com\"\n"
              false),
    createAndDeliverClusterUpdates(xdsClient, cluster1);
            HEADER_ABORT_GRPC_STATUS_KEY.name(),

            ImmutableMap.of()));
        Arrays.asList(cluster1, cluster2, "another-cluster"),
    when(mockRandom.nextInt(anyInt())).thenReturn(90, 10);
 *     http://www.apache.org/licenses/LICENSE-2.0
    verify(mockListener, times(5)).onResult2(resolutionResultCaptor.capture());
  public void resolving_rdsResourceNotFound() {
      syncContext.execute(() -> {
import static io.grpc.xds.FaultFilter.HEADER_ABORT_GRPC_STATUS_KEY;

  public void tearDown() {
    resolver.start(mockListener);
    verify(mockListener).onResult2(resolutionResultCaptor.capture());
            ImmutableList.copyOf(cdsWatchers.get(clusterName));
        null,
    ImmutableList<StatefulFilter> lds1Snapshot = statefulFilterProvider.getAllInstances();

    assertThat(lds1Filter2.isShutdown()).isTrue();
    resolver.shutdown();

        NO_FILTER_OVERRIDES);
    reset(mockListener);
      assertThat(JsonUtil.getObject(cdsLbPolicy, "cds_experimental"))
    // header delay, header delay rate = 60 %
        FaultDelay.forFixedDelay(5000L, FaultConfig.FractionalPercent.perMillion(600_000)),
                RouteAction.forCluster(
        CallOptions.DEFAULT);
  @Test
            + "        },\n"
    verifyRpcDelayedThenAborted(
            ImmutableMap.of());
    observer = startNewCall(TestMethodDescriptors.voidMethod(), configSelector,
    }
        RouteAction.forCluster(
        + "  }]\n"
    // Naming: lds<LDS#>Filter<name#>
        (Map<String, ?>) resultCaptor.getAllValues().get(0).getServiceConfig().getConfig());
    // RDS 1.
        Collections.singletonList(AUTHORITY), Collections.singletonList(route),
    StatefulFilter lds1Filter2 = lds1Snapshot.get(1);
    ResolutionResult result = resolutionResultCaptor.getValue();
    xdsClient.deliverLdsUpdate(
    assertCallSelectClusterResult(call1, configSelector, cluster1, null);
    String targetAuthority = "xds.authority.com";

    long timeoutNano = TimeUnit.SECONDS.toNanos(1L) + 1L; // 1.0000000001s
import static org.mockito.Mockito.when;
  @Before
              "channel_creds", ImmutableList.of(
    resolver.shutdown();
    Result selectResult = configSelector.selectConfig(

import static org.mockito.AdditionalAnswers.delegatesTo;
    Set<String> targets = new HashSet<>();
          JsonUtil.getListOfObjects(config, "methodConfig");
        Arrays.asList(
  public void generateServiceConfig_forPerMethodConfig() throws IOException {
          ldsWatcher.onResourceChanged(StatusOr.fromStatus(notFoundStatus));
      syncContext.execute(() -> {
        @Nullable FaultConfig routFaultConfig, @Nullable FaultConfig weightedClusterFaultConfig) {
   * Verifies that all filter instances are shutdown (closed) on RDS resource not found.
                    cluster1,
            cluster1, Collections.emptyList(), null, null, false), // per-route timeout unset
        syncContext, scheduler, xdsClientPoolFactory, mockRandom, filterRegistry, rawBootstrap,
        + "  \"methodConfig\": [{\n"
    // With an ambient error, no new resolution should happen.

    createAndDeliverClusterUpdates(xdsClient, cluster1);
        MoreObjects.toStringHelper("RetryPolicy")
    xdsClient.deliverLdsUpdateWithFaultInjection(cluster1, httpFilterFaultConfig, null, null, null);
    resolver.start(mockListener);
        newPickSubchannelArgs(call1.methodDescriptor, new Metadata(), CallOptions.DEFAULT));
    verify(mockListener).onResult2(resolutionResultCaptor.capture());
    httpFilterFaultConfig = FaultConfig.create(
  private BootstrapInfo bootstrapInfo = BootstrapInfo.builder()
    ImmutableList.Builder<NamedFilterConfig> result = ImmutableList.builder();

            + "    }\n"
    Status error = errorCaptor.getValue();
    // LDS 2: resource not found.
    // config changed

        createAndDeliverClusterUpdates(this, clusterNames.toArray(new String[0]));
        @Override
                            "val")),
          .forEds(clusterName, clusterName, null, null, null, null, false, null)
          overrideConfig);
        ImmutableMap.of(HEADER_ABORT_HTTP_STATUS_KEY.name(), "404",
        Arrays.asList(
            .flatMap(List::stream).collect(java.util.stream.Collectors.toList());
        + "    },\n"
        .register(statefulFilterProvider, altStatefulFilterProvider, ROUTER_FILTER_PROVIDER);

    assertEmptyResolutionResult(RDS_RESOURCE_NAME);
      return new ObjectPool<XdsClient>() {
            cluster2, Collections.emptyList(), TimeUnit.SECONDS.toNanos(20L), null, false),
        JsonUtil.getObject(clusterManagerLbConfig, "childPolicy");
        Arrays.asList(cluster1, cluster2), resolutionResultCaptor.getAllValues().get(2));
      deliverLdsUpdateForRdsNameWithFilters(rdsName, null);
    }
    InternalConfigSelector configSelector = resolveToClusters();
        null);
        metricRecorder, nameResolverArgs);
          }
    // CallOptions actually received from the channel when the call is created.
                ImmutableList.of(ServerInfo.create(
  private final TestChannel channel = new TestChannel();
    return result.build();
    ImmutableList<StatefulFilter> lds4Snapshot = statefulFilterProvider.getAllInstances();

    createAndDeliverClusterUpdates(xdsClient, cluster1);
    resolver = new XdsNameResolver(
  }
    ResolutionResult result = resolutionResultCaptor.getValue();
    // Two updates: one for XdsNameResolver releasing the cluster, and another for
  private static final class CallInfo {

    startNewCall(TestMethodDescriptors.voidMethod(), configSelector,
import java.util.List;
  }
        .getAttributes().get(InternalConfigSelector.KEY);
    }
    verify(mockListener).onError(errorCaptor.capture());
        configSelector, Collections.emptyMap(), CallOptions.DEFAULT);
        configSelector, Collections.emptyMap(), CallOptions.DEFAULT);
        Collections.singletonList(
        "childPolicy",
    VirtualHost vhost3 = filterStateTestVhost(ImmutableMap.of(
  }
import static org.mockito.Mockito.verifyNoMoreInteractions;
    assertThat(testCall).isNull();
        ImmutableMap.of());
    expectedServiceConfig =
      Map<String, ?> methodConfig = Iterables.getOnlyElement(rawMethodConfigs);
    StatefulFilter.Provider statefulFilterProvider = filterStateTestSetupResolver();
    reset(mockListener);
  }
import org.mockito.junit.MockitoJUnit;
        nameResolverArgs);
    long hash2 = testCall.callOptions.getOption(XdsNameResolver.RPC_HASH_KEY);
    Map<String, ?> clusterManagerLbConfig =
        xdsClientPoolFactory, mockRandom, FilterRegistry.getDefaultRegistry(), rawBootstrap,
        rdsCopy.forEach(w -> w.onResourceChanged(StatusOr.fromStatus(error)));
            cluster1, Collections.emptyList(), TimeUnit.SECONDS.toNanos(15L), null, false),
    resolver = new XdsNameResolver(targetUri, null, AUTHORITY, null,
    verify(mockListener).onResult2(resolutionResultCaptor.capture());

 *
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
      };
    Route route = Route.forAction(RouteMatch.withPathExactOnly(call1.getFullMethodNameForPath()),


    // Two consecutive service config updates: one for removing clcuster1,
    XdsNameResolver.enableTimeout = true;
    startNewCall(TestMethodDescriptors.voidMethod(), configSelector,
    verify(mockListener, times(3)).onResult2(resolutionResultCaptor.capture());
    assertThat(xdsClient.rdsWatchers.keySet()).containsExactly(RDS_RESOURCE_NAME);
    ImmutableList<StatefulFilter> lds3Snapshot = statefulFilterProvider.getAllInstances();
    createAndDeliverClusterUpdates(xdsClient, cluster1);
      if (targets.isEmpty()) {
    Map<String, ?> expectedServiceConfig =
        case "CDS":
        mock(Filter.Provider.class, delegatesTo(FAULT_FILTER_PROVIDER));
    xdsClient.deliverLdsUpdateForRdsName(RDS_RESOURCE_NAME);
        ImmutableList.of(expectedLdsResourceName),
    resolver.start(mockListener);
            .toString());
import io.grpc.xds.Filter.FilterConfig;
    // Once all calls are finished, new call should be delayed.

        .isEqualTo("cluster_specifier_plugin:" + expectedPluginName);
  public void resolved_routeActionHasAutoHostRewrite_emitsCallOptionForTheSame() {
    verifyNoInteractions(mockListener);

      .setChannelLogger(mock(ChannelLogger.class))
    // Nothing in the alternative provider.
        ldsWatcher.onResourceChanged(StatusOr.fromValue(ldsUpdate));
                    false),
  /**

    configSelector = result.getAttributes().get(InternalConfigSelector.KEY);
                    null,
    // a new instance should be created.
        .that(rds2Snapshot).isEqualTo(rds1Snapshot);
    assertThat(hash2).isNotEqualTo(hash1);
  public void generateServiceConfig_forClusterManagerLoadBalancingConfig() throws IOException {
    result = resolutionResultCaptor.getValue();
    httpFilterFaultConfig = FaultConfig.create(
    observer = startNewCall(TestMethodDescriptors.voidMethod(), configSelector,
    return statefulFilterProvider;
    long hash3 = testCall.callOptions.getOption(XdsNameResolver.RPC_HASH_KEY);
    assertThat(XdsNameResolver.matchHostName("baz-bar.foo.googleapis", pattern)).isFalse();

    reset(mockListener);
                RouteAction.forCluster(
    assertThat(configResult.getStatus().getDescription()).contains(resource);
        CallOptions.DEFAULT);

    assertThat(clusterManagerLbConfig2).isEqualTo(expectedClusterManagerLbConfig2);
    StatefulFilter.Provider statefulFilterProvider = filterStateTestSetupResolver();
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
    createAndDeliverClusterUpdates(xdsClient, cluster1);
        if (cluster != null) {
            + "        }\n"

        configSelector, Collections.emptyMap(), CallOptions.DEFAULT);
    }
          break;
          Collections.singletonList(expectedLdsResourceName),
  public void resolving_rdsResourceRevokedAndAddedBack() {
    createAndDeliverClusterUpdates(xdsClient, cluster1);
          rdsWatchers.computeIfAbsent(resourceName, k -> new ArrayList<>())

    assertThat(lbConfig2.keySet()).containsExactly("cluster_manager_experimental");
                RouteMatch.withPathExactOnly(call1.getFullMethodNameForPath()),
    xdsClient.deliverLdsUpdate(0L, Arrays.asList(virtualHost));
        RouteAction.forCluster(
        RDS_RESOURCE_NAME,
import org.junit.Before;
      switch (type.typeName()) {
   * Verifies the lifecycle of HCM filter instances across LDS updates.
  @SuppressWarnings("unchecked")
    assertClusterResolutionResult(call1, cluster1);
    private final Map<String, List<ResourceWatcher<CdsUpdate>>> cdsWatchers = new HashMap<>();
            Status.UNAVAILABLE, FaultConfig.FractionalPercent.perMillion(1000_000)),
    assertThat(result.getAddressesOrError().getValue()).isEmpty();
    expectedServiceConfigJson = "{}";
    void deliverLdsUpdate(final List<Route> routes) {
            ImmutableMap.of());
    if (xdsClient != null) {
    assertThat(XdsNameResolver.matchHostName("foo.googleapis.com", pattern)).isFalse();
    public <T extends ResourceUpdate> void watchXdsResource(XdsResourceType<T> resourceType,
        Arrays.asList(
    // Naming: lds<LDS#>Filter<name#>

    return Arrays.asList(
    Status status = selectResult.getStatus();
            "RPC terminated due to fault injection: unauthenticated"));
    xdsClient.deliverLdsUpdate(
    verify(mockListener).onResult2(resolutionResultCaptor.capture());
    @Override
   *   1. Must have one unique instance per HCM filter name.
  @Test
        ImmutableMap.of("custom-key", "value"), CallOptions.DEFAULT);
        Collections.singletonList(
                        HashPolicy.forHeader(false, "custom-key", null, null)),
    observer = startNewCall(TestMethodDescriptors.voidMethod(), configSelector,
        observer,
                ImmutableMap.of())));
    virtualHost =

  private final ServiceConfigParser serviceConfigParser = new ServiceConfigParser() {
    ResolutionResult result = resolutionResultCaptor.getValue();
    // header abort grpc status key provided, rpc should fail
    assertThat(lds4Filter2.isShutdown()).isFalse();

    }
      listener.onClose(Status.UNAVAILABLE, new Metadata());
    InternalConfigSelector configSelector = result.getAttributes().get(InternalConfigSelector.KEY);
    result = resolutionResultCaptor.getValue();
        final FaultConfig routeFaultConfig,
                    cluster2, Collections.emptyList(),

            + "              ],\n"
    // Standard basic route for filterState tests.
    verify(mockListener, times(2)).onResult2(resolutionResultCaptor.capture());
  @After
import io.grpc.ChannelLogger;
    Route route = Route.forAction(RouteMatch.withPathExactOnly(call1.getFullMethodNameForPath()),
  private final CallInfo call2 = new CallInfo("GreetService", "bye");
    assertThat(error.getCode()).isEqualTo(Code.INVALID_ARGUMENT);
  }
    assertThat(errorCaptor.getValue().getDescription())
  @Test
    String serviceAuthority = "[::FFFF:129.144.52.38]:80";
    verify(mockListener, times(2)).onResult2(resolutionResultCaptor.capture());
          "Resource not found: " + expectedLdsResourceName);
        if (!edsWatchers.containsKey(name)) {
        newPickSubchannelArgs(call.methodDescriptor, new Metadata(), CallOptions.DEFAULT));
                    cluster1,
                ImmutableMap.of())));
    assertThat(error.getDescription()).isEqualTo(
    assertServiceConfigForLoadBalancingConfig(clusters, config);

    InternalConfigSelector configSelector =
                ImmutableMap.of())));
        cluster1, httpFilterFaultConfig, virtualHostFaultConfig, null, null);
        public XdsClient getObject() {
    private CallInfo(String service, String method) {
              .add((ResourceWatcher<CdsUpdate>) watcher);
      syncContext.execute(() -> {
        final String cluster,
import java.util.HashSet;
   * Verifies that all filter instances are shutdown (closed) on LDS resource not found.
  private final class TestChannel extends Channel {
    ClientCall.Listener<RespT> listener = mock(ClientCall.Listener.class);
                    null, false),
    xdsClient.deliverRdsUpdate(alternativeRdsResource, Collections.singletonList(virtualHost));
    void deliverLdsUpdateOnly(long httpMaxStreamDurationNano, List<VirtualHost> virtualHosts) {
    TestCall<?, ?> firstCall = testCall;
            ImmutableMap.of());
    configSelector = result.getAttributes().get(InternalConfigSelector.KEY);
    assertThat(status.isOk()).isFalse();
    assertWithMessage("LDS 3: Expected %s to be shut down", lds1Filter2)
        ldsWatcher.onResourceChanged(StatusOr.fromValue(ldsUpdate));
                ImmutableMap.of())));
    }
    @Override
    }
        .isEqualTo(expectedServiceConfig);

    ClientCall.Listener<Void> observer = startNewCall(TestMethodDescriptors.voidMethod(),
        RouteAction.forCluster(
        httpFilterFaultConfig = FaultConfig.create(
    clientCall.start(new NoopClientCallListener<>(), new Metadata());
    when(mockListener.onResult2(any())).thenReturn(Status.OK);
    assertCallSelectClusterResult(call, configSelector, expectedCluster, null);
  private static final String ROUTER_FILTER_INSTANCE_NAME = "envoy.router";
    verify(mockListener).onResult2(resolutionResultCaptor.capture());

        null);
    verify(mockListener, times(3)).onResult2(resolutionResultCaptor.capture());
    assertThat(clusterManagerLbConfig).isEqualTo(expectedClusterManagerLbConfig);
          new NamedFilterConfig(FAULT_FILTER_INSTANCE_NAME, httpFilterFaultConfig),

    Map<String, ?> clusterManagerLbConfig =
    result = resolutionResultCaptor.getValue();
    assertEmptyResolutionResult(expectedLdsResourceName);
import io.grpc.NameResolver.ConfigOrError;
                RouteAction.forCluster(
                    "/" + TestMethodDescriptors.voidMethod().getFullMethodName()),
              .setRequestMarshaller(TestMethodDescriptors.voidMarshaller())
   *   2. A new filter instance must be created for the new filter with different typeUrl.
    xdsClient.deliverLdsUpdate(
    xdsClient.deliverRdsUpdate(RDS_RESOURCE_NAME, Collections.singletonList(virtualHost));
            Deadline.after(4000, TimeUnit.NANOSECONDS, fakeTicker)));
    assertThat(error.getCode()).isEqualTo(Code.UNAVAILABLE);
    result = resolutionResultCaptor.getValue();

  @SuppressWarnings("unchecked")
    verifyRpcFailed(
    assertThat(XdsNameResolver.generateServiceConfigWithMethodConfig(
            ImmutableMap.of());
          new NamedFilterConfig(ROUTER_FILTER_INSTANCE_NAME, RouterFilter.ROUTER_CONFIG));
    configSelector = result.getAttributes().get(InternalConfigSelector.KEY);
    StatefulFilter.Provider statefulFilterProvider = filterStateTestSetupResolver();
                    "td.googleapis.com", InsecureChannelCredentials.create(),
  }
  private Route filterStateTestRoute(ImmutableMap<String, FilterConfig> perRouteOverrides) {
    InternalConfigSelector configSelector = resolutionResultCaptor.getValue()
    Route route1 = Route.forAction(RouteMatch.withPathExactOnly(call1.getFullMethodNameForPath()),
      ClientCall.Listener<Void> listener, Status expectedStatus) {
          if (weightedClusters == null) {
  @Test
  private void verifyRpcDelayed(ClientCall.Listener<Void> observer, long expectedDelayNanos) {
          ClusterWeight.create(cluster1, 100, overrideConfig);
  public void filterState_noShutdown_onRdsAmbientError() {
    ResolutionResult result = resolutionResultCaptor.getValue();
    Map<String, ?> config = (Map<String, ?>) result.getServiceConfig().getConfig();
            Route.forAction(

            Route.forAction(
    StatefulFilter lds1Filter1 = lds1Snapshot.get(0);
    // longer routed to cluster1.
    verify(mockListener, never()).onResult2(any());
    xdsClient.deliverLdsUpdateWithFaultInjection(cluster1, httpFilterFaultConfig, null, null, null);
import static com.google.common.truth.Truth.assertThat;
    }
      });
      CallInfo call, InternalConfigSelector configSelector, String expectedPluginName,
        serviceConfigParser, syncContext, scheduler,
                        "rls-plugin-foo",
        Status.UNAUTHENTICATED.withDescription(

    reset(mockListener);
    bootstrapInfo = BootstrapInfo.builder()
    // LDS 2: filter configs with the same names.


          ? ImmutableMap.of()
        (Map<String, ?>) result.getServiceConfig().getConfig());
    verify(mockListener, times(3)).onResult2(resolutionResultCaptor.capture());
    // Naming: lds<LDS#>Filter<name#>
        metricRecorder, nameResolverArgs);
        Arrays.asList(
import static org.mockito.Mockito.atLeast;
    Result selectResult = configSelector.selectConfig(
  @Test
      .node(Node.newBuilder().build())
   *   1. Must have instantiated by the initial LDS/RDS.
  }
                ImmutableMap.of()),

        Collections.singletonList(AUTHORITY), Collections.singletonList(route),
    ));
    assertServiceConfigForLoadBalancingConfig(
        .build();

  private void verifyRpcSucceeded(ClientCall.Listener<Void> observer) {
    // no header abort key provided in metadata, rpc should succeed
    // Second call, with no custom header.
  public void resolving_noTargetAuthority_templateWithXdstp() {
    FilterRegistry filterRegistry = FilterRegistry.newRegistry()
        Durations.fromMillis(200), null);
        filterStateTestConfigs(STATEFUL_1, STATEFUL_2));
    verify(mockListener).onResult2(resolutionResultCaptor.capture());
import io.grpc.xds.client.Bootstrapper.ServerInfo;
  }
    startNewCall(TestMethodDescriptors.voidMethod(), configSelector,
        FaultAbort.forHeader(FaultConfig.FractionalPercent.perHundred(70)),
    Result result = selector.selectConfig(newPickSubchannelArgs(method, metadata, callOptions));
    @SuppressWarnings("unchecked")
        + "%5B::FFFF:129.144.52.38%5D:80?bar=2&foo=1"; // query param canonified
    ClientCall.Listener<Void> observer1 = startNewCall(TestMethodDescriptors.voidMethod(),
    assertThat(lds1Filter1).isNotSameInstanceAs(lds1Filter2);
    assertCallSelectClusterResult(call1, configSelector, cluster2, 20.0);
  private static final String FAULT_FILTER_INSTANCE_NAME = "envoy.fault";
    expectedServiceConfig =
        "cluster");
    FaultConfig httpFilterFaultConfig = FaultConfig.create(
  public final MockitoRule mocks = MockitoJUnit.rule();
    }
    assertThat(hash2).isEqualTo(hash1);
    assertThat(XdsNameResolver.matchHostName("oo.googleapis.com", pattern)).isFalse();
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
  }
import io.grpc.xds.client.Bootstrapper.AuthorityInfo;
            + "          }]\n"
        .node(Node.newBuilder().build())
  public void resolving_matchingVirtualHostNotFoundForOverrideAuthority() {
        .node(Node.newBuilder().build())
                ImmutableMap.of())));

  @Test
    pattern = "foo-*";
    assertClusterResolutionResult(call1, cluster1);
  /**
                                                                  ResourceWatcher<T> watcher) {
          : ImmutableMap.of(FAULT_FILTER_INSTANCE_NAME, routeFaultConfig);
        Collections.singletonList(cluster1),
  private void assertClusterResolutionResult(CallInfo call, String expectedCluster) {
      });
                RouteAction.forClusterSpecifierPlugin(
          ldsWatcher = null;
            .add("maxBackoffNanos", TimeUnit.MILLISECONDS.toNanos(200))
    @SuppressWarnings("unchecked")
import io.grpc.xds.VirtualHost.Route.RouteAction.ClusterWeight;
    verifyNoInteractions(observer);
      deliverRdsUpdate(resourceName, virtualHost);
            null, false),
              .setResponseMarshaller(TestMethodDescriptors.voidMarshaller())
    resolver = new XdsNameResolver(targetUri, null, AUTHORITY, null, realParser, syncContext,
          new NamedFilterConfig(FAULT_FILTER_INSTANCE_NAME, httpFilterFaultConfig),
        .isEqualTo(expectedServiceConfig);
    when(mockListener.onResult2(any())).thenReturn(Status.OK);
        ImmutableMap.of());
    Map<String, ?> resultServiceConfig2 = (Map<String, ?>) result2.getServiceConfig().getConfig();
    resolver = new XdsNameResolver(targetUri, null, AUTHORITY, "random",
      if (httpFilterFaultConfig == null) {
    // Shutdown.
  }
        Collections.singletonList(
            rdsWatchers.remove(resourceName);
  }
    // Purely validating the data (io.grpc.internal.RetryPolicy).
    // Verify the shutdown state.
        .build();

    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
      });

import io.grpc.Channel;
          continue;
  public void filterState_noShutdown_onLdsDeletion() {
    assertThat(result.getStatus().isOk()).isTrue();

    observer = startNewCall(TestMethodDescriptors.voidMethod(), configSelector,
        FaultAbort.forStatus(Status.UNKNOWN, FaultConfig.FractionalPercent.perMillion(1000_000)),
    firstCall.deliverErrorStatus();  // completes previous call
    verifyRpcSucceeded(observer);
    result = resolutionResultCaptor.getValue();
  public void resolved_simpleCallSucceeds_routeToWeightedCluster() {
  public void resolved_rpcHashingByHeader_withoutSubstitution() {
      Route route = Route.forAction(
        return;
    verify(mockListener).onResult2(resolutionResultCaptor.capture());
                ImmutableMap.of())));
    ImmutableList<StatefulFilter> rds1Snapshot = statefulFilterProvider.getAllInstances();
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
    configSelector = result.getAttributes().get(InternalConfigSelector.KEY);
  public void filterState_survivesRds() {
                RouteAction.forClusterSpecifierPlugin(
          ldsWatcher.onResourceChanged(StatusOr.fromStatus(error));
            Collections.singletonList(route1),
        + "  }]\n"
        String cluster = r.routeAction().cluster();

        FaultDelay.forHeader(FaultConfig.FractionalPercent.perMillion(0)), null, null);
    void deliverResponseHeaders() {
    assertThat(lds1Filter1.isShutdown()).isFalse();
    assertCallSelectClusterResult(call1, configSelector, cluster1, 15.0);
        .register(statefulFilterProvider, ROUTER_FILTER_PROVIDER);
    Map<String, ?> expectedRlsLbConfig2 = ImmutableMap.of(
      xdsClient.deliverCdsUpdate(clusterName, forEds.build());
        + "      \"backoffMultiplier\": 2,\n"
                    Collections.emptyList(),
        Arrays.asList(cluster2, "another-cluster"),
          assertThat(ldsResource).isNull();


      // Allow tests to test shutdown.
import io.grpc.xds.XdsEndpointResource.EdsUpdate;
      ImmutableList<NamedFilterConfig> filterChain = ImmutableList.of(
    resolver.start(mockListener);

    xdsClient.deliverLdsUpdateWithFilters(vhost, filterStateTestConfigs(STATEFUL_1, STATEFUL_2));
    }
    for (String name : names) {
    assertServiceConfigForLoadBalancingConfig(
                    TimeUnit.SECONDS.toNanos(15L), null, false),
            String resourceName,
            Route.forAction(
    assertClusterResolutionResult(call1, cluster1);
  }
      syncContext.execute(() -> {
        case "EDS":
  public void resolved_faultConfigOverrideInLdsUpdate() {
    assertClusterResolutionResult(call1, cluster1);
              null,
    Map<String, ?> expectedClusterManagerLbConfig = ImmutableMap.of(
                RouteMatch.withPathExactOnly(call2.getFullMethodNameForPath()),
  private NameResolver.Listener2 mockListener;
        Arrays.asList(
        FaultDelay.forFixedDelay(5000L, FaultConfig.FractionalPercent.perMillion(1000_000)),
    assertThat(config.getClass().getName())
    }
  }
    resolver = null;  // no need to shutdown again in the teardown.
                    null, false),

        (Map<String, ?>) resolutionResultCaptor.getValue().getServiceConfig().getConfig());
  private final NameResolver.Args nameResolverArgs = NameResolver.Args.newBuilder()
    // No changes in the snapshot of normal stateful filters.
  private void verifyRpcFailed(
  }
    String altTypeUrl = "type.googleapis.com/grpc.test.AltStatefulFilter";
  }
            + "            \"rls_experimental\": {\n"
    Status error = errorCaptor.getValue();

        Arrays.asList(cluster1, cluster2), resolutionResultCaptor.getAllValues().get(3));
        null,
    @Override
        call1, configSelector, "rls-plugin-foo", 20.0);
    reset(mockListener);
    assertThat(lds4Snapshot).containsAtLeastElementsIn(lds1Snapshot);
        null);
    assertThat(XdsNameResolver.matchHostName("bar.googleapis.com", pattern)).isFalse();
        "notfound.google.com", AUTHORITY, null, serviceConfigParser, syncContext, scheduler,
                RouteMatch.withPathExactOnly(call1.getFullMethodNameForPath()),
      .setSynchronizationContext(syncContext)
        null);
      }
          assertThat(resourceName).isEqualTo(expectedLdsResourceName);
  @Test
    ImmutableList<StatefulFilter> lds1SnapshotAlt = altStatefulFilterProvider.getAllInstances();
    assertThat(XdsNameResolver.matchHostName("googleapis.com", pattern)).isFalse();
    // A new filter instance is created by altStatefulFilterProvider.
    @Override
        createAndDeliverClusterUpdates(this, cluster);
    startNewCall(TestMethodDescriptors.voidMethod(), configSelector,
        RouteMatch.withPathExactOnly(call1.getFullMethodNameForPath()),
    FaultConfig routeFaultConfig = FaultConfig.create(
  private List<VirtualHost> buildUnmatchedVirtualHosts() {
    when(mockListener.onResult2(any())).thenReturn(Status.OK);
      Status notFoundStatus = Status.UNAVAILABLE.withDescription(
  @Test
        (Map<String, ?>) JsonParser.parse(expectedServiceConfigJson);
        null);
      xdsClient.deliverEdsUpdate(clusterName, edsUpdate);
      overrideConfig = routFaultConfig == null
    Route route = Route.forAction(RouteMatch.withPathExactOnly(call1.getFullMethodNameForPath()),
      syncContext.execute(() -> {

        Collections.emptyMap(), CallOptions.DEFAULT);
        observer, Status.UNKNOWN.withDescription("RPC terminated due to fault injection"));
import io.grpc.internal.JsonParser;

                RouteAction.forCluster(
            Executor syncContext) {
    StatefulFilter lds1Filter1 = rds1Snapshot.get(0);
            Route.forAction(
        RdsUpdate update = new RdsUpdate(virtualHosts);
  @SuppressWarnings("unchecked")
    assertThat(status.getDescription()).isEqualTo("Could not find xDS route matching RPC");

 * you may not use this file except in compliance with the License.
                    null,


  public void resolved_simpleCallFailedToRoute_routeWithNonForwardingAction() {
        filterStateTestConfigs(STATEFUL_1, STATEFUL_2));
    assertThat(XdsNameResolver.matchHostName("bar-.googleapis.com", pattern)).isFalse();
        JsonUtil.getListOfObjects(actualServiceConfig, "loadBalancingConfig");
    startNewCall(TestMethodDescriptors.voidMethod(), configSelector,
  private final CallInfo call1 = new CallInfo("HelloService", "hi");
        4, ImmutableList.of(Code.UNAVAILABLE, Code.CANCELLED), Durations.fromMillis(100),
    resolver.start(mockListener);
    when(mockRandom.nextInt(1000_000)).thenReturn(500_000); // 50%
import io.grpc.LoadBalancer.PickDetailsConsumer;
            .flatMap(List::stream).collect(java.util.stream.Collectors.toList());
  public void matchHostName_postfixWildCard() {
            Collections.emptyList(),
  public void matchHostName_exactlyMatch() {
    assertThat(resolutionResultCaptor.getValue().getServiceConfig().getConfig())
    verify(mockListener, never()).onError(any(Status.class));

        LdsUpdate ldsUpdate = LdsUpdate.forApiListener(HttpConnectionManager.forRdsName(
    }
        ImmutableMap.of("custom-key", "custom-val", "another-key", "another-value"),
      });
        Status.UNIMPLEMENTED.withDescription(
  @Rule
    // RDS 3: Contains a per-route override for STATEFUL_1.
    result = resolutionResultCaptor.getValue();
        List<ResourceWatcher<RdsUpdate>> resourceWatchers =
        Collections.emptyMap(),
  @Test
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
    lenient()
        public void uncaughtException(Thread t, Throwable e) {
  private final FakeClock fakeClock = new FakeClock();
    xdsClient.deliverLdsUpdateForRdsNameWithFaultInjection(
        Status.UNIMPLEMENTED.withDescription(
            ImmutableMap.of());
  @Test
            + " Deadline CallOptions was exceeded after 0.000004000s"));
    // VirtualHost fault config override
        "stateful-vhost",
    InternalConfigSelector configSelector = resolutionResultCaptor.getValue()
    when(mockListener.onResult2(any())).thenReturn(Status.OK);

      createAndDeliverClusterUpdates(this, cluster1);
        .servers(ImmutableList.of(ServerInfo.create(
        resolutionResultCaptor.getValue().getAttributes().get(InternalConfigSelector.KEY);
    assertThat(clusterManagerChildLbPolicies.keySet())
        case "RDS":

        case "RDS":
  }
    result = resolutionResultCaptor.getValue();
    resolver.start(mockListener);
    assertWithMessage("LDS 4: Expected a new filter instance for %s", STATEFUL_2)
            Status.UNAUTHENTICATED, FaultConfig.FractionalPercent.perMillion(1000_000)),
import io.grpc.xds.VirtualHost.Route.RouteMatch.PathMatcher;
    // First call, with header "custom-key": "custom-value".
  }
    }
        null,
   */
    assertThat(lds1Filter2.isShutdown()).isFalse();
  @Test
 * You may obtain a copy of the License at
        FaultAbort.forStatus(
            HEADER_ABORT_PERCENTAGE_KEY.name(), "60"), CallOptions.DEFAULT);
                    Collections.singletonList(

    // Filter names hasn't changed, so expecting no new StatefulFilter instances.
          .containsExactly("cluster", clusters.get(i));
        syncContext, scheduler,
              null,
      Double expectedTimeoutSec) {
    assertEmptyResolutionResult(RDS_RESOURCE_NAME);
  @Test
                RouteAction.forCluster(cluster2, Collections.emptyList(),
        ImmutableMap.of(HEADER_ABORT_HTTP_STATUS_KEY.name(), "404"), CallOptions.DEFAULT);
    resolver.start(mockListener);
    xdsClient.deliverLdsUpdateForRdsName(RDS_RESOURCE_NAME);
        ImmutableList.of(ImmutableMap.of("cds_experimental", ImmutableMap.of("is_dynamic", true))),
        JsonUtil.getObject(lbConfig, "cluster_manager_experimental");
    assertWithMessage("RDS 1: Expected to create filter instances").that(rds1Snapshot).hasSize(2);
        ImmutableMap.of());
    resolver.start(mockListener);
        metricRecorder, nameResolverArgs);
    assertThat(lds1Filter2.isShutdown()).isTrue();
        newPickSubchannelArgs(call1.methodDescriptor, new Metadata(), CallOptions.DEFAULT));
import static io.grpc.xds.FaultFilter.HEADER_ABORT_HTTP_STATUS_KEY;
        resourceWatchers.forEach(w -> w.onResourceChanged(StatusOr.fromValue(update)));
  public void resolved_rpcHashingByChannelId() {
    // First call, with header "custom-key": "custom-value".
    when(mockListener.onResult2(any())).thenReturn(Status.OK);
  public void resolved_faultDelayInLdsUpdate() {
  private static final ImmutableList<HashPolicy> NO_HASH_POLICIES = ImmutableList.of();
        targetList.add(targetUri.toString());
  /**
              Collections.singletonList(clusterWeight),
        clusterNames.addAll(getClusterNames(vh.routes()));
    result.add(new NamedFilterConfig(ROUTER_FILTER_INSTANCE_NAME, RouterFilter.ROUTER_CONFIG));
    when(mockRandom.nextInt(1000_000)).thenReturn(500_000); // 50%
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
            "RPC terminated due to fault injection: HTTP status code 404"));
  }
    testCall = null;

        null,
    observer = startNewCall(TestMethodDescriptors.voidMethod(), configSelector,
                    null,
  }
    resolver.start(mockListener);
    verify(mockListener).onResult2(resolutionResultCaptor.capture());
    verifyRpcFailed(
          Collections.singletonList(route),

   * <p>Filter instances:
  private void assertCallSelectClusterResult(
    InternalConfigSelector configSelector = result.getAttributes().get(InternalConfigSelector.KEY);
    xdsClient.deliverLdsUpdate(
    resolver = new XdsNameResolver(targetUri, null, AUTHORITY, null,
                ImmutableMap.of())));
                    null, false),
    ClientCall.Listener<Void> observer2 = startNewCall(TestMethodDescriptors.voidMethod(),
    assertThat(lds1Filter1.isShutdown()).isTrue();
    ClientCall.Listener<Void> observer = startNewCall(TestMethodDescriptors.voidMethod(),
          break;
    assertThat(testCall).isNotNull();
        @Nullable List<NamedFilterConfig> filterConfigs) {
    assertThat(error.getDescription()).contains("server unreachable");
    return listener;
                    false),
    reset(mockListener);
        final FaultConfig virtualHostFaultConfig,
 * limitations under the License.
    String serviceAuthority = "path/to/service";
            Route.forAction(
    resolver.start(mockListener);
    VirtualHost vhost = filterStateTestVhost();
      });
      testCall = call;
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
   *   1. The old filter instance must be shutdown.
    StatefulFilter lds1Filter2 = lds1Snapshot.get(1);
      for (Route r : routes) {
      }
        "xdstp://xds.authority.com/envoy.config.listener.v3.Listener/"
    reset(mockListener);
  @Test
    resolver.start(mockListener);

import org.junit.Rule;
    assertThat(error.getCause()).isNull();
    resolver.start(mockListener);
                ImmutableMap.of())));
          overrideConfig);
                    null, false),
    }
    }
    String pattern = "foo.*";
    when(mockListener.onResult2(any())).thenReturn(Status.OK);
  }
    when(mockListener.onResult2(any())).thenReturn(Status.OK);
  }
  }
    ImmutableList<StatefulFilter> rds2Snapshot = statefulFilterProvider.getAllInstances();
        LdsUpdate ldsUpdate = LdsUpdate.forApiListener(HttpConnectionManager.forRdsName(
    // WeightedCluster fault config override
          RouteAction.forWeightedClusters(
    verify(mockListener, times(3)).onResult2(resolutionResultCaptor.capture());
        + "      \"backoffMultiplier\": 2,\n"
      return new ArrayList<>(targets);
    resolver.start(mockListener);
    long hash1 = testCall.callOptions.getOption(XdsNameResolver.RPC_HASH_KEY);
        (Map<String, ?>) JsonParser.parse(expectedServiceConfigJson);
    expectedServiceConfigJson = "{\n"
        ldsWatcher.onResourceChanged(StatusOr.fromValue(ldsUpdate));
                RouteMatch.withPathExactOnly(call2.getFullMethodNameForPath()),
  }
        (Map<String, ?>) resultCaptor.getValue().getServiceConfig().getConfig());
      expectedChildLbClusterNames.add("cluster:" + cluster);
    assertCallSelectClusterResult(call1, configSelector, cluster1, 5.0);
        ImmutableMap.of("custom-key", "value1"),
      List<NamedFilterConfig> filterChain = ImmutableList.of(
                    cluster1, Collections.emptyList(), TimeUnit.SECONDS.toNanos(15L),
    assertServiceConfigForLoadBalancingConfig(
            0L, Collections.singletonList(vhost), filterConfigs));
    assertThat(XdsNameResolver.matchHostName("bar.foo.googleapis.com", pattern)).isTrue();
    verify(mockListener, times(2)).onResult2(resolutionResultCaptor.capture());
    assertServiceConfigForLoadBalancingConfig(
      Route route = Route.forAction(
    // LDS 1.
    long hash3 = testCall.callOptions.getOption(XdsNameResolver.RPC_HASH_KEY);
    assertWithMessage("LDS 1: expected to create filter instances").that(lds1Snapshot).hasSize(2);
    xdsClient.deliverLdsUpdateWithFaultInjection(cluster1, httpFilterFaultConfig, null, null, null);
    // header delay, no header rate, fix rate = 60 %
      metadata.put(Metadata.Key.of(key, Metadata.ASCII_STRING_MARSHALLER), headers.get(key));
    assertThat(xdsClient.rdsWatchers.keySet()).contains(alternativeRdsResource);
        .node(Node.newBuilder().build())
                RouteAction.forCluster(
  @Mock
                RouteAction.forCluster(
        ImmutableMap.of(HEADER_DELAY_KEY.name(), "1000", HEADER_DELAY_PERCENTAGE_KEY.name(), "60"),
    void deliverLdsResourceDeletion() {
          ? ImmutableMap.of()
        Collections.singletonList(filterStateTestVhost()));
                RouteMatch.withPathExactOnly(call1.getFullMethodNameForPath()),
  public void resolving_matchingVirtualHostNotFound_matchingOverrideAuthority() {
                    "another-cluster", Collections.emptyList(),
    verify(mockListener, times(3)).onResult2(resultCaptor.capture());
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
import io.grpc.xds.client.EnvoyProtoData.Node;
    verifyNoMoreInteractions(mockListener);
          Collections.singletonList(route),
                    null,
    when(mockRandom.nextInt(1000_000)).thenReturn(500_000); // 50%
    assertEmptyResolutionResult(expectedLdsResourceName);
        .that(lds2SnapshotAlt).hasSize(1);
    assertThat(lds1Filter1.isShutdown()).isTrue();
        Collections.singletonList(cluster1),

    xdsClient.deliverError(Status.UNAVAILABLE.withDescription("server unreachable"));
        ImmutableMap.of());
    assertServiceConfigForLoadBalancingConfig(
    xdsClient = (FakeXdsClient) resolver.getXdsClient();
    assertThat(lds1Filter2.idx).isEqualTo(1);
    ClientCall<ReqT, RespT> call = ClientInterceptors.intercept(channel,
    }
        ImmutableMap.of(HEADER_ABORT_HTTP_STATUS_KEY.name(), "404",
    xdsClient.deliverLdsUpdateWithFilters(vhost, filterStateTestConfigs(STATEFUL_1, STATEFUL_2));
    xdsClient.deliverLdsUpdate(
        observer,

      }
        .build();
            + "          \"lbPolicy\": [{\n"
    InternalConfigSelector configSelector = resolveToClusters();
        .that(lds1Filter2.isShutdown()).isTrue();
  }

      public long nanoTime() {
    resolver = new XdsNameResolver(targetUri,
    assertClusterResolutionResult(call1, cluster1);
  }
    Map<String, ?> expectedRlsLbConfig = ImmutableMap.of(
    Result selectResult = configSelector.selectConfig(
                RouteMatch.withPathExactOnly(
                    "another-cluster", Collections.emptyList(),
        Collections.emptyMap(), CallOptions.DEFAULT);
                ImmutableMap.of()),
        /* maxActiveFaults= */ 1);
   *   2. Must be reused when an LDS update with HCM contains a filter with the same name.
    private final String method;
    void deliverLdsUpdateForRdsNameWithFilters(

          MethodDescriptor.<Void, Void>newBuilder()
          cdsWatchers.computeIfAbsent(resourceName, k -> new ArrayList<>())
    assertThat(XdsNameResolver.matchHostName("-bar.foo.googleapis.com", pattern)).isFalse();

        newPickSubchannelArgs(call1.methodDescriptor, new Metadata(), CallOptions.DEFAULT));
      return;
import java.net.URI;
  @Test
                    "/" + TestMethodDescriptors.voidMethod().getFullMethodName()),
    StatefulFilter rds1Filter1 = rds1Snapshot.get(0);
    assertThat(XdsNameResolver.generateServiceConfigWithMethodConfig(null, retryPolicy))
import io.grpc.SynchronizationContext;
        Status.UNAUTHENTICATED.withDescription(
        RouteAction.forCluster(
import io.grpc.internal.JsonUtil;
        Collections.singletonList(
  @Test
import io.grpc.internal.ScParser;
        Collections.singletonList(
            Route.forAction(
    assertWithMessage("LDS 2: expected a new filter instance of different type")
        final FaultConfig weightedClusterFaultConfig) {
    // header delay, no header rate, fix rate = 0
    InternalConfigSelector configSelector = resolutionResultCaptor.getValue()
        FaultAbort.forHeader(FaultConfig.FractionalPercent.perMillion(0)),
    Map<String, ?> config = (Map<String, ?>) result.getConfig();
        null,
    // Again, no new StatefulFilter instances should be created.
    verify(mockListener, times(5)).onResult2(resolutionResultCaptor.capture());
        .getAttributes().get(InternalConfigSelector.KEY);
        .servers(ImmutableList.of(ServerInfo.create(
        FilterRegistry.getDefaultRegistry(), rawBootstrap, metricRecorder, nameResolverArgs);
    assertThat(rds1Filter2.isShutdown()).isFalse();
                        HashPolicy.forHeader(false, "custom-key", null, null)),
            + "          \"lbPolicy\": [{\n"

    InternalConfigSelector configSelector = result.getAttributes().get(InternalConfigSelector.KEY);
import io.grpc.Status.Code;
    xdsClient.deliverLdsUpdate(
        Collections.singletonList(
        "invalid target URI: target authority not found in the bootstrap");

    createAndDeliverClusterUpdates(xdsClient, cluster1);
              FAULT_FILTER_INSTANCE_NAME, virtualHostFaultConfig);
        Collections.emptyMap(), CallOptions.DEFAULT);
        + "    \"name\": [ {} ],\n"
            + "            }\n"
        "childPolicyConfigTargetFieldName",
        RouteAction.forWeightedClusters(
            Collections.singletonList(route),

      }
    ClientCall<Void, Void> clientCall = interceptor.interceptCall(
    assertThat(xdsConfig).isNotNull();
    // LDS 1.

    resolver.start(mockListener);
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
        .authorities(
import static com.google.common.truth.Truth.assertWithMessage;
    startNewCall(TestMethodDescriptors.voidMethod(), configSelector,
        ImmutableMap.of("custom-key", "custom-value"), CallOptions.DEFAULT);
  // Readability: makes it simpler to distinguish resource parameters.
            Route.forAction(
    void deliverError(final Status error) {
    observer = startNewCall(TestMethodDescriptors.voidMethod(), configSelector,
   */
        4, ImmutableList.of(), Durations.fromMillis(100), Durations.fromMillis(200), null);
            Route.forAction(
                    cluster2, Collections.emptyList(), TimeUnit.SECONDS.toNanos(15L),
  @Test
    assertThat(lds2Filter2Alt).isNotSameInstanceAs(lds1Filter2);
        RouteMatch.withPathExactOnly("HelloService/greetings"),
            HEADER_ABORT_PERCENTAGE_KEY.name(), "60"), CallOptions.DEFAULT);
    resolver = new XdsNameResolver(targetUri, null, AUTHORITY, null, serviceConfigParser,
    public <T extends ResourceUpdate> void cancelXdsResourceWatch(XdsResourceType<T> type,
import io.grpc.xds.RouteLookupServiceClusterSpecifierPlugin.RlsPluginConfig;
        LdsUpdate ldsUpdate = LdsUpdate.forApiListener(HttpConnectionManager.forVirtualHosts(
    assertThat(result.getAttributes().get(XdsAttributes.XDS_CLIENT)).isNotNull();
    verifyRpcFailed(listener, expectedStatus);
    if (resolver == null) {
            TimeUnit.SECONDS.toNanos(20L),
    }
        return;
            timeoutNano, retryPolicyWithEmptyStatusCodes))
  private static final String STATEFUL_1 = "test.stateful.filter.1";
      assertThat(xdsClient.ldsWatcher).isNull();
    StatefulFilter.Provider statefulFilterProvider = filterStateTestSetupResolver();
    // Verify that StatefulFilter with different filter names result in different Filter instances.
            "xdstp://xds.authority.com/envoy.config.listener.v3.Listener/%s?id=1")
    for (String cluster : clusters) {


        observer,
  public void resolving_encounterErrorLdsWatcherOnly() {
    public ObjectPool<XdsClient> getOrCreate(
    String alternativeRdsResource = "route-configuration-alter.googleapis.com";
    resolver = new XdsNameResolver(targetUri, null, AUTHORITY, null, serviceConfigParser,
        String rdsName,
  @SuppressWarnings("unchecked")
    Result selectResult = configSelector.selectConfig(
                RouteMatch.withPathExactOnly(
    observer = startNewCall(TestMethodDescriptors.voidMethod(), configSelector,
        ImmutableMap.of());
    ImmutableList<StatefulFilter> lds2SnapshotAlt = altStatefulFilterProvider.getAllInstances();
        xdsClientPoolFactory, mockRandom, FilterRegistry.getDefaultRegistry(), rawBootstrap,
            ImmutableList.copyOf(rdsWatchers.get(resourceName));
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
        ImmutableMap.of(HEADER_ABORT_GRPC_STATUS_KEY.name(),
    verifyRpcFailed(
    xdsClient.deliverLdsUpdate(TimeUnit.SECONDS.toNanos(5L),
  private InternalConfigSelector resolveToClusters() {
                ImmutableMap.of())));
        RouteAction.forCluster(
  ArgumentCaptor<Status> errorCaptor;
    assertCallSelectRlsPluginResult(
                    Arrays.asList(
    xdsClient.deliverLdsUpdate(
  }
    ResolutionResult result = resolutionResultCaptor.getValue();
    verify(mockListener, atLeast(1)).onResult2(resolutionResultCaptor.capture());
    ClientCall<Void, Void> clientCall = interceptor.interceptCall(
    resolver.start(mockListener);
    xdsClient.deliverLdsUpdate(
        Arrays.asList(cluster1, cluster2), resolutionResultCaptor.getAllValues().get(1));
    xdsClient.deliverLdsUpdateWithFilters(vhost, filterStateTestConfigs(STATEFUL_1, STATEFUL_2));
      overrideConfig = virtualHostFaultConfig == null
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
        (Map<String, ?>) resolutionResultCaptor.getValue().getServiceConfig().getConfig());
        Collections.emptyMap(), metricRecorder, nameResolverArgs);
              null,
    ResolutionResult result = resolutionResultCaptor.getValue();
                RouteAction.forCluster(
    assertEmptyResolutionResult(RDS_RESOURCE_NAME);
            + "        },\n"
                    null,
        .servers(ImmutableList.of(ServerInfo.create(
    private void deliverEdsUpdate(String name, EdsUpdate update) {
        null);
          if (rdsWatchers.get(resourceName).isEmpty()) {
    assertServiceConfigForLoadBalancingConfig(
    assertEmptyResolutionResult(expectedLdsResourceName);
        Arrays.asList(cluster1, cluster2), (Map<String, ?>) result.getServiceConfig().getConfig());
        .clientDefaultListenerResourceNameTemplate("%s/id=1")
import io.grpc.internal.ObjectPool;
   *   3. Must be shutdown (closed) when an HCM in a LDS update doesn't a filter with the same name.
        call.methodDescriptor, CallOptions.DEFAULT, channel);
    @Override
  public void resolved_resourceUpdatedBeforeCallStarted() {

    FaultConfig virtualHostFaultConfig = FaultConfig.create(
    // Initial RDS update should not generate Filter instances.
  }
              PathMatcher.fromPrefix("/", false), Collections.emptyList(), null),
        ImmutableMap.of("custom-key", "custom-value"), CallOptions.DEFAULT);
        }
    @Override
    verify(mockListener).onResult2(resolutionResultCaptor.capture());
    configSelector = result.getAttributes().get(InternalConfigSelector.KEY);
        Collections.singletonList(
    // Lenient: suppress [MockitoHint] Unused warning, only used in resolved_fault* tests.
              false),
import static org.mockito.Mockito.reset;
      List<String> clusterNames = new ArrayList<>();
                RouteAction.forCluster(
                    cluster1,
    Route route3 = Route.forAction(
        RouteAction.forCluster(
import com.google.common.collect.ImmutableMap;
            continue;
    verify(mockListener).onResult2(resolutionResultCaptor.capture());
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
  @Test
        "cluster");
    }
    ResolutionResult result = resolutionResultCaptor.getValue();
    configSelector = resolutionResultCaptor.getValue().getAttributes().get(
import io.grpc.xds.VirtualHost.Route.RouteAction.RetryPolicy;
    }
        + "    \"timeout\": \"1.000000001s\"\n"
  private VirtualHost filterStateTestVhost() {
    verify(mockListener).onResult2(resolutionResultCaptor.capture());
import io.grpc.NameResolver;
    for (String key : headers.keySet()) {
    assertWithMessage("RDS 1: expected to create filter instances").that(rds1Snapshot).hasSize(2);
  private final String cluster2 = "cluster-bar.googleapis.com";
    expectedLdsResourceName = "xdstp://xds.authority.com/envoy.config.listener.v3.Listener/"
            "cluster_specifier_plugin:rls-plugin-foo",
    when(mockListener.onResult2(any())).thenReturn(Status.OK);
    InternalConfigSelector configSelector = resolveToClusters();
  private static void assertServiceConfigForLoadBalancingConfig(
 * Copyright 2020 The gRPC Authors
    void deliverRdsAmbientError(String resourceName, Status status) {
    // Verify that StatefulFilter with different filter names result in different Filter instances.
import java.util.Arrays;
    InternalConfigSelector configSelector = result.getAttributes().get(InternalConfigSelector.KEY);
    verify(mockListener).onResult2(resolutionResultCaptor.capture());
import java.util.concurrent.TimeUnit;
    assertThat(error.getDescription()).contains(expectedLdsResourceName);
        Arrays.asList(cluster1, cluster2),
            NamedPluginConfig.create("plugin-foo", RlsPluginConfig.create(rlsConfig)),
import io.grpc.xds.FaultConfig.FaultDelay;
    assertWithMessage("RDS 2: Expected Filter instances to be reused across RDS route updates")
    xdsClient.deliverLdsUpdateWithFilters(vhost, filterStateTestConfigs(STATEFUL_1, STATEFUL_2));

    ClientCall.Listener<Void> observer = startNewCall(TestMethodDescriptors.voidMethod(),
  public void resolved_simpleCallSucceeds() {
    fakeClock.forwardNanos(expectedDelayNanos);
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
      .setDefaultPort(8080)
    resolver.start(mockListener);
  }
      assertThat(xdsClient.rdsWatchers).isEmpty();
  private final ScheduledExecutorService scheduler = fakeClock.getScheduledExecutorService();
import org.junit.Test;
    createAndDeliverClusterUpdates(xdsClient, cluster2);
        mockRandom, FilterRegistry.getDefaultRegistry(), rawBootstrap, metricRecorder,
import io.grpc.ClientInterceptor;

  }
    verifyRpcSucceeded(observer2);
    verify(mockListener).onResult2(resolutionResultCaptor.capture());
  }
                    null,
        + "  }]\n"
        }
    xdsClient.deliverLdsUpdate(
        ImmutableMap.of());
            Route.forAction(
                ImmutableList.of(ImmutableMap.of("rls_experimental", expectedRlsLbConfig2)))));
import io.grpc.ClientCall;
import io.grpc.MethodDescriptor;
    ImmutableList<StatefulFilter> rds1Snapshot = statefulFilterProvider.getAllInstances();
    verifyRpcFailed(
            "cluster_specifier_plugin:rls-plugin-foo",
  @SuppressWarnings("unchecked")
        null,
    xdsClient.deliverLdsUpdateForRdsName(alternativeRdsResource);
    void deliverLdsUpdateForRdsName(String rdsName) {
      .build();
    createAndDeliverClusterUpdates(xdsClient, cluster1);
import java.util.Set;
        .node(Node.newBuilder().build())
    assertCallSelectClusterResult(call1, configSelector, cluster1, 15.0);
  public void resolving_matchingVirtualHostNotFoundInRdsResource() {
          edsWatchers.computeIfAbsent(resourceName, k -> new ArrayList<>())
              Collections.emptyList(),
    assertThat(XdsNameResolver.matchHostName("foo.googleapis.com", pattern)).isFalse();
    resolver.start(mockListener);
            Collections.singletonList(route2),
                    cluster1,
            + "              \"cluster\": \"cluster-foo\"\n"
            Route.forAction(
        + "    \"retryPolicy\": {\n"
                            ImmutableMap.of("lookupService", "rls-cbt-2.googleapis.com"))),
    resolver.start(mockListener);

    when(mockListener.onResult2(any())).thenReturn(Status.OK);
        @Override
    }
  @Test
  }
    // RDS 2: RDS_RESOURCE_NAME not found.
    startNewCall(TestMethodDescriptors.voidMethod(), configSelector,
  private StatefulFilter.Provider filterStateTestSetupResolver() {
    assertServiceConfigForLoadBalancingConfig(
    ResolutionResult result = resolutionResultCaptor.getValue();
    resolver.start(mockListener);

                            cluster2, 80, ImmutableMap.of())),
      Map<String, String> headers, CallOptions callOptions) {
        .clientDefaultListenerResourceNameTemplate(
    resolver.start(mockListener);
    assertThat(result.getAttributes().get(XdsAttributes.XDS_CLIENT)).isNotNull();
    verify(mockListener).onResult2(resolutionResultCaptor.capture());
                        ClusterWeight.create(cluster1, 20, ImmutableMap.of()),
    resolver.start(mockListener);
    when(mockRandom.nextInt(1000_000)).thenReturn(500_000); // 50%
import org.mockito.Captor;
    // Verify shutdown.
                RouteMatch.withPathExactOnly(

    resolver = new XdsNameResolver(targetUri,
import io.grpc.InternalConfigSelector.Result;
    // header abort, both http and grpc code keys provided, rpc should fail with http code
public class XdsNameResolverTest {
      for (VirtualHost vh : virtualHosts) {

        ImmutableMap.of());
                ImmutableMap.of())));
    assertCallSelectClusterResult(call1, configSelector, "another-cluster", 20.0);
import static io.grpc.xds.FaultFilter.HEADER_DELAY_PERCENTAGE_KEY;
    createAndDeliverClusterUpdates(xdsClient, cluster1);
@RunWith(JUnit4.class)
        default:
        "routeLookupConfig",
    xdsClient.deliverLdsUpdateForRdsName(RDS_RESOURCE_NAME);
import io.grpc.NoopClientCall.NoopClientCallListener;
    ResolutionResult result = resolutionResultCaptor.getValue();
                    true),

    InternalConfigSelector configSelector = result.getAttributes().get(InternalConfigSelector.KEY);
    Route route = Route.forAction(RouteMatch.withPathExactOnly(call1.getFullMethodNameForPath()),
                RouteAction.forCluster(
            Route.forAction(
                    cluster2, Collections.emptyList(), TimeUnit.SECONDS.toNanos(15L),
            + "  \"loadBalancingConfig\": [{\n"
import io.grpc.Deadline;
    assertThat(testCall).isNull();

                RouteMatch.withPathExactOnly(call1.getFullMethodNameForPath()),
    // First call, with header "custom-key": "custom-value".

    xdsClient.deliverLdsUpdateForRdsName(RDS_RESOURCE_NAME);
            "td.googleapis.com", InsecureChannelCredentials.create())))
            Route.forAction(

        ImmutableMap.of());

        null);
    assertClusterResolutionResult(call1, cluster1);
        VirtualHost.create("virtualhost", Collections.singletonList(AUTHORITY),

            ResourceWatcher<T> watcher,
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
      EdsUpdate edsUpdate = new EdsUpdate(clusterName,
    assertClusterResolutionResult(call1, cluster1);
    assertThat(result.getAddressesOrError().getValue()).isEmpty();
  private static final String STATEFUL_2 = "test.stateful.filter.2";
        testCall.callOptions.getOption(XdsNameResolver.XDS_CONFIG_CALL_OPTION_KEY);

    verifyRpcDelayed(observer1, 5000L);
    FaultConfig httpFilterFaultConfig = FaultConfig.create(

        newPickSubchannelArgs(call.methodDescriptor, new Metadata(), CallOptions.DEFAULT));
  }
    ImmutableList<StatefulFilter> lds1Snapshot = statefulFilterProvider.getAllInstances();
    CallInfo call = new CallInfo("FooService", "barMethod");
  @Captor
    Route route2 = Route.forAction(RouteMatch.withPathExactOnly(call1.getFullMethodNameForPath()),
    assertThat(testCall.callOptions.getOption(XdsNameResolver.CLUSTER_SELECTION_KEY))
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
            + "        \"cluster:cluster-baz\": {\n"
            "td.googleapis.com", InsecureChannelCredentials.create())))
                ImmutableMap.of()),
  }
    lenient().doReturn(Status.OK).when(mockListener).onResult2(any());
        resolutionResultCaptor.getValue().getAttributes().get(InternalConfigSelector.KEY);

  @SuppressWarnings("unchecked")
        } else {
    resolver.start(mockListener);
    InternalConfigSelector configSelector = result.getAttributes().get(InternalConfigSelector.KEY);
    ImmutableList<NamedFilterConfig> filterConfigs = ImmutableList.of(
              ImmutableMap.of());
    xdsClient.deliverLdsUpdateForRdsNameWithFilters(RDS_RESOURCE_NAME,
    xdsClient.deliverLdsUpdateWithFilters(vhost, filterConfigs);
    reset(mockListener);
  /**
        + "      \"maxBackoff\": \"0.200s\",\n"
    }
    assertWithMessage("LDS 3: Expected Filter instances to be reused across LDS updates")
    xdsClient.deliverLdsUpdateWithFaultInjection(cluster1, httpFilterFaultConfig, null, null, null);

                RouteMatch.withPathExactOnly(
                    "another-cluster", Collections.emptyList(),
        null,
        Collections.singletonList(
    verify(mockListener).onResult2(resolutionResultCaptor.capture());
            "td.googleapis.com", InsecureChannelCredentials.create())))
        targetUri, null, serviceAuthority, null, serviceConfigParser, syncContext, scheduler,

    httpFilterFaultConfig = FaultConfig.create(
      });
                    TimeUnit.SECONDS.toNanos(20L), null, false),

import java.net.URISyntaxException;
        targetUri, null, serviceAuthority, null, serviceConfigParser, syncContext, scheduler,
    verify(mockListener, never()).onError(any(Status.class));
        return;
        RouteAction.forCluster(cluster1, NO_HASH_POLICIES, null, null, true),
    xdsClient.deliverLdsUpdateWithFilters(vhost, filterStateTestConfigs(STATEFUL_1, STATEFUL_2));
    observer = startNewCall(TestMethodDescriptors.voidMethod(), configSelector,
    FaultConfig httpFilterFaultConfig = FaultConfig.create(
              FAULT_FILTER_INSTANCE_NAME, virtualHostFaultConfig);
    xdsClient.deliverRdsAmbientError(RDS_RESOURCE_NAME, Status.NOT_FOUND);

    assertThat(lds1Filter2.isShutdown()).isTrue();
    assertThat(hash2).isEqualTo(hash1);
    ImmutableList<StatefulFilter> lds1Snapshot = statefulFilterProvider.getAllInstances();
        + "      \"initialBackoff\": \"0.100s\",\n"
    assertThat(lds4Filter2).isNotSameInstanceAs(lds1Filter2);

    verify(mockListener, never()).onError(any(Status.class));
    verifyRpcFailed(
    bootstrapInfo = BootstrapInfo.builder()

  public void filterState_specialCase_sameNameDifferentTypeUrl() {

  }
        filterStateTestConfigs(STATEFUL_1, STATEFUL_2));
        VirtualHost.create("virtualhost-alter", Collections.singletonList(AUTHORITY),
        "childPolicy",
    InternalConfigSelector configSelector = result.getAttributes().get(InternalConfigSelector.KEY);
                RouteAction.forCluster(
    // Simulates making a call1 RPC.
    xdsClient.deliverRdsResourceNotFound(RDS_RESOURCE_NAME);
  private final Map<String, ?> rawBootstrap = ImmutableMap.of(
  private final SynchronizationContext syncContext = new SynchronizationContext(

    // assertThat(error.getDescription()).contains(RDS_RESOURCE_NAME);

                ClusterWeight.create("cluster-bar", 50, ImmutableMap.of()),
      ImmutableMap<String, FilterConfig> overrideConfig = weightedClusterFaultConfig == null
            Collections.singletonList(route),
import org.junit.runners.JUnit4;
    assertWithMessage("LDS 2: expected a new filter instance for type %s", altTypeUrl)
  private void assertCallSelectRlsPluginResult(
      ImmutableMap<String, FilterConfig> overrideConfig = weightedClusterFaultConfig == null
    resolver.start(mockListener);
                "lbPolicy",
import io.grpc.xds.ClusterSpecifierPlugin.NamedPluginConfig;
        .when(faultFilterProvider).newInstance(any(String.class));

        (Map<String, ?>) resolutionResultCaptor.getValue().getServiceConfig().getConfig());
    assertCallSelectRlsPluginResult(
    verify(mockListener).onResult2(resolutionResultCaptor.capture());
    StatefulFilter lds4Filter2 = lds4Snapshot.get(2);
  @Test
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();

    configSelector = result.getAttributes().get(InternalConfigSelector.KEY);
                RouteAction.forCluster(
            null, retryPolicyWithEmptyStatusCodes))
          assertThat(ldsWatcher).isNotNull();
  }
    result = resolutionResultCaptor.getValue();

    assertWithMessage("RDS 1: expected to create filter instances").that(rds1Snapshot).hasSize(2);
  @Test

    void deliverErrorStatus() {
    when(mockRandom.nextInt(anyInt())).thenReturn(90, 10);
      throw new UnsupportedOperationException("Should not be called");
  }
        ImmutableMap.of());
    Route route2 = Route.forAction(RouteMatch.withPathExactOnly(call2.getFullMethodNameForPath()),
  @Test
                    Collections.singletonList(HashPolicy.forChannelId(false)),
          ? ImmutableMap.of()

        ROUTER_FILTER_PROVIDER,
    resolver = new XdsNameResolver(
    ImmutableList<StatefulFilter> lds2Snapshot = statefulFilterProvider.getAllInstances();
            + "%5B::FFFF:129.144.52.38%5D:80?id=1";

              .roundRobinLbPolicy();
        .isEqualTo(expectedStatus.getDescription());
    assertThat(hash3).isNotEqualTo(hash1);
    // XdsDependencyManager updating the XdsConfig
import static org.mockito.ArgumentMatchers.anyLong;
    assertThat(XdsNameResolver.matchHostName("foo.com", pattern)).isTrue();
            Collections.singletonList(route),
            .add("initialBackoffNanos", TimeUnit.MILLISECONDS.toNanos(100))
        .clientDefaultListenerResourceNameTemplate(
    assertThat(xdsClient.rdsWatchers.keySet()).containsExactly(RDS_RESOURCE_NAME);
    // Updated service config still contains cluster1 while it is removed resource. New calls no
        + "    }\n"
    // First call, with header "custom-key": "value1".
    assertThat(error.getDescription()).contains("server unreachable");
                    Collections.singletonList(HashPolicy.forChannelId(false)),
  @Captor
    InternalConfigSelector configSelector = result.getAttributes().get(InternalConfigSelector.KEY);
            Route.forAction(

        + "        \"UNAVAILABLE\", \"CANCELLED\"\n"
  public void resolved_raceBetweenClusterReleasedAndResourceUpdateAddBackAgain() {
            null, null, null);
        xdsClientPoolFactory, mockRandom, FilterRegistry.getDefaultRegistry(), rawBootstrap,
    public String authority() {
      assertThat(childLbConfig.keySet()).containsExactly("lbPolicy");
import io.grpc.internal.GrpcUtil;
    resolver.start(mockListener);
      new Thread.UncaughtExceptionHandler() {
    Map<String, ?> config = (Map<String, ?>) result.getConfig();
          assertThat(edsWatchers).containsKey(resourceName);
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
      result.add(new NamedFilterConfig(name, new StatefulFilter.Config(name)));

            httpMaxStreamDurationNano, virtualHosts, null));
  }
    assertThat(lds1Filter1.isShutdown()).isFalse();
        CallOptions.DEFAULT);
          RouteMatch.create(
  public void resolved_simpleCallFailedToRoute_noMatchingRoute() {
    reset(mockListener);
    xdsClient.deliverLdsUpdate(
    testCall.deliverResponseHeaders();
        LdsUpdate ldsUpdate = LdsUpdate.forApiListener(HttpConnectionManager.forVirtualHosts(
        result.getInterceptor()).newCall(method, callOptions);
        null,
    xdsClient.deliverRdsUpdate(RDS_RESOURCE_NAME, Collections.singletonList(virtualHost));
  }

        + "  \"methodConfig\": [{\n"
    ResolutionResult result = resolutionResultCaptor.getValue();
            ImmutableMap.of());
      return call;
      assertThat(cdsLbPolicy.keySet()).containsExactly("cds_experimental");

        configSelector, Collections.emptyMap(), CallOptions.DEFAULT);
  public void resolving_translateErrorLds() {

    String serviceAuthority = "[::FFFF:129.144.52.38]:80";
    XdsClient xdsClient = new FakeXdsClient();
        Collections.singletonList(
        observer, Status.UNKNOWN.withDescription("RPC terminated due to fault injection"));
        return;
    long hash2 = testCall.callOptions.getOption(XdsNameResolver.RPC_HASH_KEY);
          }
    startNewCall(TestMethodDescriptors.voidMethod(), configSelector,

          break;
    Status error = selectResult.getStatus();

        CallOptions.DEFAULT);
    @Override
      TestCall<ReqT, RespT> call = new TestCall<>(callOptions);
        }

                        RlsPluginConfig.create(
        case "LDS":
        null);
    Map<String, ?> expectedClusterManagerLbConfig2 = ImmutableMap.of(
    verify(mockListener).onResult2(resolutionResultCaptor.capture());
  }
        resolutionResultCaptor.getValue().getAttributes().get(InternalConfigSelector.KEY);

    ServiceConfigParser realParser = new ScParser(
  }
    String expectedServiceConfigJson =
            + "              \"childPolicy\": [\n"
        });
  @Test
    xdsClient.deliverLdsUpdateWithFaultInjection(cluster1, httpFilterFaultConfig, null, null, null);
    // fixed delay, fix rate = 40%
import static io.grpc.xds.FaultFilter.HEADER_ABORT_PERCENTAGE_KEY;
  private XdsNameResolver resolver;
   *
                    TimeUnit.SECONDS.toNanos(20L), null, false),
            Status.UNAUTHENTICATED.withDescription("unauthenticated"),
                ImmutableMap.of())));

            + "              \"childPolicyConfigTargetFieldName\": \"cluster\"\n"
    ResolutionResult result = resolutionResultCaptor.getValue();
    XdsNameResolver.enableTimeout = originalEnableTimeout;
                    null, false),
        List<ResourceWatcher<CdsUpdate>> resourceWatchers =

                    cluster1, Collections.emptyList(), TimeUnit.SECONDS.toNanos(15L),
    assertThat(error.getCode()).isEqualTo(Code.UNAVAILABLE);
        + "      ]\n"

                    null,
        CallOptions.DEFAULT);
    InternalConfigSelector configSelector = result.getAttributes().get(InternalConfigSelector.KEY);
        JsonUtil.getListOfObjects(config, "methodConfig");
          : ImmutableMap.of(
                RouteMatch.withPathExactOnly(
        + "        \"UNAVAILABLE\", \"CANCELLED\"\n"
        null,
        }
    StatefulFilter rds1Filter2 = rds1Snapshot.get(1);
                    false),
    @Nullable
        configSelector, Collections.emptyMap(), CallOptions.DEFAULT);
    // Naming: lds<LDS#>Filter<name#>
  }

    StatefulFilter lds1Filter1 = lds1Snapshot.get(0);
        LdsUpdate ldsUpdate = LdsUpdate.forApiListener(HttpConnectionManager.forVirtualHosts(
        "routeLookupConfig",
      syncContext.execute(() -> {
            FaultConfig.FractionalPercent.perMillion(1000_000)),
                            // changed
    assertEmptyResolutionResult("random");
        public XdsClient returnObject(Object object) {
        FaultAbort.forHeader(FaultConfig.FractionalPercent.perMillion(600_000)),
          : ImmutableMap.of(
                    false),
        Status.UNIMPLEMENTED.withDescription(
        ImmutableList.of(ImmutableMap.of("cds_experimental", ImmutableMap.of("is_dynamic", true))),
 * See the License for the specific language governing permissions and
      });
    for (int i = 0; i < clusters.size(); i++) {
  @Test
    for (String clusterName : clusterNames) {
    xdsClient.deliverLdsUpdate(
  public void resolving_noTargetAuthority_xdstpWithMultipleSlashes() {
  }
        + "}";
    observer = startNewCall(TestMethodDescriptors.voidMethod(), configSelector,
  @Test
    reset(mockListener);

        List<String> targetList = new ArrayList<>();
    // Replace FaultFilter.Provider with the one returning FaultFilter injected with mockRandom.
    resolver.start(mockListener);
import java.util.concurrent.ScheduledExecutorService;
    Status status = selectResult.getStatus();
        "xds.authority.com", serviceAuthority, null, serviceConfigParser, syncContext, scheduler,
      syncContext.execute(() -> {
    xdsClient.deliverRdsUpdateWithFaultInjection(RDS_RESOURCE_NAME, null, routeFaultConfig, null);
        LdsUpdate ldsUpdate = LdsUpdate.forApiListener(HttpConnectionManager.forVirtualHosts(
        xdsClientPoolFactory, mockRandom, FilterRegistry.getDefaultRegistry(), rawBootstrap,
    assertCallSelectClusterResult(call1, configSelector, cluster1, 15.0);
                    "/" + TestMethodDescriptors.voidMethod().getFullMethodName()),
        new NamedFilterConfig(ROUTER_FILTER_INSTANCE_NAME, RouterFilter.ROUTER_CONFIG)

            ImmutableList.of(
    xdsClient.deliverLdsUpdateWithFaultInjection(cluster1, httpFilterFaultConfig, null, null, null);
    public <ReqT, RespT> ClientCall<ReqT, RespT> newCall(
import io.grpc.StatusOr;
  @Test
          assertThat(edsWatchers.get(resourceName)).contains(watcher);
    FaultConfig httpFilterFaultConfig = FaultConfig.create(
    assertThat(rds1Filter2.isShutdown()).isTrue();
import org.mockito.Mock;
  private static final String RDS_RESOURCE_NAME = "route-configuration.googleapis.com";
    xdsClient.deliverLdsResourceDeletion();
    // one for adding "another=cluster".

            + "                {\"cds_experimental\": {\n"
        if (ldsWatcher != null) {
        Collections.emptyMap(), CallOptions.DEFAULT);
            + "      }\n"
    InternalConfigSelector configSelector = result.getAttributes().get(InternalConfigSelector.KEY);
  /**
import com.google.re2j.Pattern;

    resolver = new XdsNameResolver(targetUri, null, AUTHORITY, AUTHORITY,
          JsonUtil.getObject(clusterManagerChildLbPolicies, expectedChildLbClusterNames.get(i));
                    "another-cluster", Collections.emptyList(),
import org.mockito.junit.MockitoRule;
    Route route1 = Route.forAction(RouteMatch.withPathExactOnly(call2.getFullMethodNameForPath()),
        + "      ]\n"

      }
    when(mockRandom.nextInt(1000_000)).thenReturn(500_000); // 50%
    }
import io.grpc.xds.client.XdsResourceType;
        + "}";
    resolver.start(mockListener);
      listener.onHeaders(new Metadata());
    assertThat((Map<String, ?>) result.getServiceConfig().getConfig()).isEmpty();
          cdsWatchers.get(resourceName).remove((ResourceWatcher<CdsUpdate>) watcher);
import org.junit.runner.RunWith;
      List<String> clusters, ResolutionResult result) {
        STATEFUL_1, new StatefulFilter.Config("RDS3")
  @Test
    void deliverLdsUpdate(long httpMaxStreamDurationNano, List<VirtualHost> virtualHosts) {
        Collections.singletonList(cluster1),
                    TimeUnit.SECONDS.toNanos(30L),
        configSelector, Collections.emptyMap(), CallOptions.DEFAULT);
    // LDS 1.
    StatefulFilter.Provider statefulFilterProvider = new StatefulFilter.Provider();
            + "}";
    assertThat(XdsNameResolver.generateServiceConfigWithMethodConfig(timeoutNano, null))
    public List<String> getTargets() {
                RouteAction.forCluster(
  }
    // No name resolution result until new RDS resource update is received. Do not use stale config
    // header abort, header abort rate = 60 %
        List<ResourceWatcher<RdsUpdate>> resourceWatchers =
    Result configResult = configSelector.selectConfig(
package io.grpc.xds;
    xdsClient.deliverRdsUpdate(
    ClientInterceptor interceptor = result.getInterceptor();
      }
  public void resolving_noTargetAuthority_templateWithoutXdstp() {
        "Deadline exceeded after up to 5000 ns of fault-injected delay:"
    // no header delay key provided in metadata, rpc should succeed immediately

        null,
                    false),
        FaultAbort.forStatus(
          assertThat(rdsWatchers.get(resourceName)).contains(watcher);
    String pattern = "*.foo.googleapis.com";
      if (!rdsWatchers.containsKey(resourceName)) {
  private final class FakeXdsClientPoolFactory implements XdsClientPoolFactory {
                RouteAction.forCluster(
    // Redundant check just in case StatefulFilter synchronization is broken.
    assertThat(testCall).isNull();
    bootstrapInfo = BootstrapInfo.builder()
        ImmutableMap.of("custom-key", "custom-value"), CallOptions.DEFAULT);
        xdsClientPoolFactory, mockRandom, FilterRegistry.getDefaultRegistry(), rawBootstrap,
                    TimeUnit.SECONDS.toNanos(20L),
import io.grpc.InternalConfigSelector;
  public void resolving_ldsResourceNotFound() { // hi
        xdsClientPoolFactory, mockRandom, FilterRegistry.getDefaultRegistry(), rawBootstrap,

          ? ImmutableMap.of()

    assertThat(result.getAddressesOrError().getValue()).isEmpty();
    // Verify that StatefulFilter with different filter names result in different Filter instances.
    Map<String, ?> clusterManagerLbConfig2 =
    testCall.deliverResponseHeaders();
    createAndDeliverClusterUpdates(xdsClient, cluster1);
            + "              \"cluster\": \"cluster-bar\"\n"
  }
        Collections.emptyMap(), CallOptions.DEFAULT);

    assertThat(testCall.callOptions.getOption(XdsNameResolver.CLUSTER_SELECTION_KEY))
        new NamedFilterConfig(STATEFUL_2, new StatefulFilter.Config(STATEFUL_2, altTypeUrl)),

            "td.googleapis.com", InsecureChannelCredentials.create(), true, true, false, false)))
          for (ClusterWeight wc : weightedClusters) {
    // header abort http status key provided, rpc should fail
  private static final class TestCall<ReqT, RespT> extends NoopClientCall<ReqT, RespT> {
 * Licensed under the Apache License, Version 2.0 (the "License");
                ImmutableMap.of())));
            ImmutableMap.of()),
    ResolutionResult result = resolutionResultCaptor.getValue();
    verify(mockListener).onResult2(resolutionResultCaptor.capture());
  @Test
                RouteMatch.withPathExactOnly(
    verify(mockListener).onResult2(resolutionResultCaptor.capture());
  @Test
      listener.onClose(Status.OK, new Metadata());
    assertThat(error.getCode()).isEqualTo(Code.UNAVAILABLE);
    xdsClient.deliverLdsUpdateOnly(0L, Arrays.asList(virtualHost));
            + "              \"routeLookupConfig\": {\n"
    assertThat(xdsClient.rdsWatchers.keySet()).containsExactly(alternativeRdsResource);
        (Map<String, ?>) resolutionResultCaptor.getValue().getServiceConfig().getConfig());
    VirtualHost virtualHost =
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
                RouteMatch.withPathExactOnly(call2.getFullMethodNameForPath()),
    assertThat(xdsClient.rdsWatchers.keySet()).isEmpty();  // stop subscribing to stale RDS resource
        FaultDelay.forHeader(FaultConfig.FractionalPercent.perMillion(600_000)), null, null);
    assertThat(error.getDescription()).contains(AUTHORITY);


    assertEmptyResolutionResult(expectedLdsResourceName);
      "xds_servers", ImmutableList.of(
    @SuppressWarnings("unchecked")
                        HashPolicy.forHeader(false, "custom-key", Pattern.compile("value"),
  public void filterState_shutdown_onResolverShutdown() {

        ImmutableList.of(filterStateTestRoute(perRouteOverrides)),
   */
        RouteMatch.withPathExactOnly("HelloService/hello"),
    verify(mockListener).onResult2(resolutionResultCaptor.capture());
    assertThat(hash3).isNotEqualTo(hash1);
                    "/" + TestMethodDescriptors.voidMethod().getFullMethodName()),
    InternalConfigSelector configSelector =
  @Test
        nameResolverArgs);
    }
    // fixed abort, fix rate = 60%
    // timeout and retry
            Route.forAction(
    xdsClient.deliverRdsUpdate(RDS_RESOURCE_NAME, buildUnmatchedVirtualHosts());
    assertThat(lds1Filter2.isShutdown()).isTrue();
          assertThat(resourceName).isEqualTo(expectedLdsResourceName);
    fakeClock.forwardTime(15, TimeUnit.SECONDS);
import io.grpc.xds.client.Bootstrapper.BootstrapInfo;
    verifyNoMoreInteractions(mockListener);
    InternalConfigSelector configSelector = resolveToClusters();
            + "                  \"is_dynamic\": true\n"
        metricRecorder, nameResolverArgs);
                    null,
import io.grpc.internal.PickSubchannelArgsImpl;
  // Stateful instance filter names.
    }
    // Should never be subscribing to more than one LDS and RDS resource at any point of time.

    xdsClient.deliverLdsUpdateForRdsName(RDS_RESOURCE_NAME);
        .that(lds2Snapshot).isEqualTo(lds1Snapshot);
import java.util.concurrent.atomic.AtomicLong;
        metricRecorder, nameResolverArgs);
      targetUri = null;
    verifyRpcFailed(
        .that(lds3Snapshot).isEqualTo(lds1Snapshot);
            + "          }]\n"
                        ClusterWeight.create(
        Collections.singletonList(cluster1),
        VirtualHost.create("virtualhost", Collections.singletonList("random"),
        newPickSubchannelArgs(call1.methodDescriptor, new Metadata(), CallOptions.DEFAULT));
    // RDS 2: exactly the same as RDS 1.
    verify(mockListener).onResult2(resolutionResultCaptor.capture());
    StatefulFilter.Provider statefulFilterProvider = new StatefulFilter.Provider();
    xdsClient.deliverLdsUpdateForRdsNameWithFilters(
   * Verifies a special case where an existing filter is has a different typeUrl in a subsequent
        }
                    "/" + TestMethodDescriptors.voidMethod().getFullMethodName()),
    @Override
        + "      \"initialBackoff\": \"0.100s\",\n"
    FaultConfig routeFaultConfig = FaultConfig.create(
      overrideConfig = routeFaultConfig == null
    xdsClient.deliverLdsUpdate(
        serviceConfigParser, syncContext, scheduler,
  @Test
    StatefulFilter lds1Filter2 = rds1Snapshot.get(1);
    @SuppressWarnings("unchecked")
    private String getFullMethodNameForPath() {
    assertThat(XdsNameResolver.matchHostName("bar.googleapis.com", pattern)).isFalse();
                RouteMatch.withPathExactOnly(call1.getFullMethodNameForPath()),
            cluster1, Collections.emptyList(), null, null, false), // per-route timeout unset
        String target, BootstrapInfo bootstrapInfo, MetricRecorder metricRecorder) {
      return "/" + service + "/" + method;
    xdsClient.deliverRdsResourceNotFound(RDS_RESOURCE_NAME);
    ResolutionResult result = resolutionResultCaptor.getValue();
  public void setUp() {
    resolver = new XdsNameResolver(targetUri, null, AUTHORITY, null, serviceConfigParser,
        xdsClientPoolFactory, mockRandom, FilterRegistry.getDefaultRegistry(), rawBootstrap,

                    NamedPluginConfig.create(
    // Verify shutdown.
        serviceConfigParser, syncContext, scheduler,
    public BootstrapInfo getBootstrapInfo() {
            Route.forAction(
        ImmutableMap.of());
          assertThat(ldsWatcher).isNull();
        resourceWatchers.forEach(w -> w.onResourceChanged(StatusOr.fromValue(update)));
import com.google.common.collect.ImmutableList;
        RouteAction.forCluster(
      syncContext.execute(() -> {
    result = resolutionResultCaptor.getValue();
              FAULT_FILTER_INSTANCE_NAME, weightedClusterFaultConfig);
    assertThat(xdsConfig.getClusters()).containsKey(expectedCluster); // Without "cluster:" prefix
    }

    Map<String, ?> clusterManagerChildLbPolicies =

        case "LDS":
      this.callOptions = callOptions;
        Status status = Status.UNAVAILABLE.withDescription("Resource not found: " + resourceName);
          Collections.singletonList(expectedLdsResourceName),
                    Collections.singletonList(
import static org.mockito.Mockito.never;
                    null, false),
            Route.forAction(
    createAndDeliverClusterUpdates(xdsClient, cluster1);
    private final String service;
          "virtual-host",
  @Test
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
            ImmutableMap.of());
    when(mockRandom.nextLong(anyLong())).thenReturn(90L, 10L);
  }
        VirtualHost.create("virtualhost-foo", Collections.singletonList("hello.googleapis.com"),
    verifyNoMoreInteractions(mockListener);
        rawBootstrap, metricRecorder, nameResolverArgs);
    assertClusterResolutionResult(call1, cluster1);
 * distributed under the License is distributed on an "AS IS" BASIS,
   * Verifies the raw service config contains an xDS load balancing config for the given clusters.
    when(mockRandom.nextInt(1000_000)).thenReturn(500_000); // 50%
    FilterRegistry filterRegistry = FilterRegistry.newRegistry()
      }
        .isEqualTo(expectedServiceConfig);
                    TimeUnit.SECONDS.toNanos(15L), null, false),
        .isTrue();
  }
  @Test
    // header abort, no header rate, fix rate = 60 %
      if (!cdsWatchers.containsKey(clusterName)) {
            + "        \"cluster:cluster-foo\": {\n"
          List<ClusterWeight> weightedClusters = r.routeAction().weightedClusters();
        .that(rds3Snapshot).isEqualTo(rds1Snapshot);
import com.google.common.collect.Iterables;
      .servers(ImmutableList.of(ServerInfo.create(
    resolver.start(mockListener);
  }
    assertThat(xdsClient.rdsWatchers.keySet()).containsExactly(RDS_RESOURCE_NAME);
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
    assertThat(result.getAddressesOrError().getValue()).isEmpty();
  private ArgumentCaptor<ResolutionResult> resolutionResultCaptor;
  }
        null);
    assertThat(result.getAttributes().get(XdsAttributes.CALL_COUNTER_PROVIDER)).isNotNull();
        ImmutableMap.of("custom-key", "custom-value"), CallOptions.DEFAULT);
        "childPolicy",
      });
    resolver.start(mockListener);
          RouteAction.forWeightedClusters(
        xdsClientPoolFactory, mockRandom, filterRegistry, rawBootstrap, metricRecorder,
    StatefulFilter lds1Filter1 = rds1Snapshot.get(0);
            Route.forAction(
import io.grpc.xds.Filter.NamedFilterConfig;
        "childPolicyConfigTargetFieldName",
  }
    assertWithMessage("LDS 1: expected to create filter instances").that(lds1Snapshot).hasSize(2);
  }
            TimeUnit.SECONDS.toNanos(15L),
      return clusterNames;
        (Map<String, ?>) result.getServiceConfig().getConfig());
            + "        \"cluster_specifier_plugin:plugin-foo\": {\n"
      CdsUpdate.Builder forEds = CdsUpdate
                ImmutableMap.of()),
    xdsClient.deliverLdsUpdate(

          rdsWatchers.get(resourceName).remove((ResourceWatcher<RdsUpdate>) watcher);


    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
            + "    \"cluster_manager_experimental\": {\n"
    StatefulFilter.Provider statefulFilterProvider = filterStateTestSetupResolver();
// TODO(chengyuanzhang): should do tests with ManagedChannelImpl.
                RouteMatch.withPathExactOnly(call2.getFullMethodNameForPath()),
    verifyRpcFailed(
    // LDS 3: Filter "STATEFUL_2" removed.
                        RlsPluginConfig.create(
    }
    @Override
    xdsClient.deliverRdsUpdate(RDS_RESOURCE_NAME, Collections.singletonList(virtualHost));
        (Map<String, ?>) result.getServiceConfig().getConfig());
      if (!rdsWatchers.containsKey(resourceName)) {
    assertThat(errorCaptor.getValue().getCode()).isEqualTo(expectedStatus.getCode());
    httpFilterFaultConfig = FaultConfig.create(
              FAULT_FILTER_INSTANCE_NAME, weightedClusterFaultConfig);
    List<String> expectedChildLbClusterNames = new ArrayList<>(clusters.size());
    resolver.start(mockListener);
    xdsClient.deliverError(Status.NOT_FOUND.withDescription("server unreachable"));
        resourceWatchers.forEach(w -> w.onResourceChanged(StatusOr.fromStatus(status)));
    FaultConfig weightedClusterFaultConfig = FaultConfig.create(
            + "        },\n"
   *   2. Must be reused by all subsequent RDS updates.
   * <p>Expectations:
      });
              .build();
            "RPC terminated due to fault injection: unauthenticated"));
    public ObjectPool<XdsClient> get(String target) {
    FaultConfig httpFilterFaultConfig = FaultConfig.create(
import static org.mockito.ArgumentMatchers.eq;
    VirtualHost vhost = filterStateTestVhost();
    xdsClient.deliverRdsUpdate(RDS_RESOURCE_NAME, Collections.singletonList(virtualHost));
  @Test
/*
        return targetList;
            + "              },\n"
                    // changed
            HEADER_ABORT_PERCENTAGE_KEY.name(), "60"), CallOptions.DEFAULT);

  /**
import static io.grpc.xds.FaultFilter.HEADER_DELAY_KEY;
    }
                "lbPolicy",
        VirtualHost.create("virtualhost-bar", Collections.singletonList("hi.googleapis.com"),
    verifyRpcSucceeded(observer);
    // LDS 1.

    verify(mockListener, times(4)).onResult2(resolutionResultCaptor.capture());
    return new PickSubchannelArgsImpl(method, headers, callOptions, new PickDetailsConsumer() {});
    assertCallSelectClusterResult(call1, configSelector, "another-cluster", 20.0);
              cluster, 100,
            .add("retryableStatusCodes", ImmutableList.of(Code.UNAVAILABLE))
    verify(mockListener).onError(errorCaptor.capture());
    InternalConfigSelector configSelector = result.getAttributes().get(InternalConfigSelector.KEY);

    xdsClient.deliverRdsUpdate(RDS_RESOURCE_NAME, filterStateTestVhost());

            + "          \"lbPolicy\": [{\n"
    xdsClient.deliverLdsUpdateForRdsNameWithFilters(RDS_RESOURCE_NAME,
    xdsClient.deliverLdsUpdate(0L, buildUnmatchedVirtualHosts());
        case "EDS":
        (Map<String, ?>) JsonParser.parse(expectedServiceConfigJson);
    // LDS 1.
    InternalConfigSelector configSelector = result.getAttributes().get(InternalConfigSelector.KEY);
            ImmutableList.copyOf(rdsWatchers.get(resourceName));
    verify(mockListener, times(4)).onResult2(resolutionResultCaptor.capture());
        RouteAction.forCluster(
        .servers(ImmutableList.of(ServerInfo.create(
    StatefulFilter lds1Filter1 = lds1Snapshot.get(0);
    }
              Collections.singletonList(clusterWeight),

        scheduler, xdsClientPoolFactory,
                  ImmutableMap.of(
            + "            \"cds_experimental\": {\n"
  public void resolved_noTimeout() {
        .isEqualTo("cluster:" + expectedCluster);
  @Test
            + "  }]\n"
    verifyRpcSucceeded(observer);
    ClientInterceptor interceptor = result.getInterceptor();
        httpFilterFaultConfig = FaultConfig.create(null, null, null);
        Durations.fromMillis(200), null);
    ResolutionResult result = resolutionResultCaptor.getValue();
        ImmutableMap.of());
    httpFilterFaultConfig = FaultConfig.create(
            Status.UNAUTHENTICATED, FaultConfig.FractionalPercent.perMillion(1000_000)),
        null);
    verify(mockListener).onResult2(resolutionResultCaptor.capture());

    ImmutableList<StatefulFilter> lds2Snapshot = statefulFilterProvider.getAllInstances();
    assertThat(XdsNameResolver.generateServiceConfigWithMethodConfig(timeoutNano, retryPolicy))
    xdsClient.deliverLdsUpdateWithFaultInjection(
        new NamedFilterConfig(STATEFUL_1, new StatefulFilter.Config(STATEFUL_1)),
    assertThat(XdsNameResolver.matchHostName("baz-bar.foo.googleapis.com", pattern))
    assertThat(XdsNameResolver.matchHostName("foo-.com", pattern)).isTrue();
    //  - with load balancing config being able to select cluster2 only

    assertServiceConfigForLoadBalancingConfig(
    verify(mockListener).onResult2(resolutionResultCaptor.capture());
import static org.mockito.Mockito.mock;
                    null,
    xdsClient.deliverLdsUpdateWithFilters(vhost, filterStateTestConfigs(STATEFUL_1, STATEFUL_2));
      assertThat(config).isEmpty();

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    // As with any other Route update, typed_per_filter_config overrides should not result in

        ImmutableMap.of(HEADER_DELAY_KEY.name(), "1000"), CallOptions.DEFAULT);
    // Verify the shutdown state.
 *
        ImmutableMap.of(HEADER_ABORT_HTTP_STATUS_KEY.name(), "404"), CallOptions.DEFAULT);
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
    }
import io.grpc.MethodDescriptor.MethodType;
        cluster1, httpFilterFaultConfig, virtualHostFaultConfig, routeFaultConfig, null);
    pattern = "*-bar.foo.googleapis.com";
                    cluster1,
    expectedServiceConfigJson = "{\n"
              null,
    assertThat(rds1Filter1.isShutdown()).isFalse();
        scheduler, xdsClientPoolFactory, mockRandom, FilterRegistry.getDefaultRegistry(),
    // Verify that the filters are NOT shut down.
    ClientCall.Listener<Void> observer = startNewCall(TestMethodDescriptors.voidMethod(),

                RouteMatch.withPathExactOnly(call2.getFullMethodNameForPath()),
        null,
  @Test
    verifyRpcSucceeded(observer);
  }
import io.grpc.xds.VirtualHost.Route.RouteMatch;
    String pattern = "foo.googleapis.com";
    ResolutionResult result = resolutionResultCaptor.getValue();
    private ResourceWatcher<LdsUpdate> ldsWatcher;
      }
    // Prepare filter registry with StatefulFilter of different typeUrl.
    assertThat(lds1Filter1.isShutdown()).isFalse();
    assertServiceConfigForLoadBalancingConfig(
    verifyRpcSucceeded(observer);
        FaultAbort.forStatus(
  }
    // no timeout and no retry
        ImmutableMap.of(HEADER_DELAY_KEY.name(), "1000"), CallOptions.DEFAULT);
    VirtualHost virtualHost =
  };
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
    FaultConfig httpFilterFaultConfig = FaultConfig.create(
    result = resolutionResultCaptor.getValue();
    InternalConfigSelector configSelector = result.getAttributes().get(InternalConfigSelector.KEY);
        Collections.singletonList(cluster1),
  public void resolving_matchingVirtualHostNotFoundInLdsResource() {
  }
    resolver.start(mockListener);
    // timeout only
  private ThreadSafeRandom mockRandom;
            + "                }}\n"
  }
            + "            \"cds_experimental\": {\n"
  private class FakeXdsClient extends XdsClient {
    assertWithMessage("LDS 1: expected to create filter instances").that(lds1Snapshot).hasSize(2);
   *
    verify(mockListener, times(3)).onResult2(resolutionResultCaptor.capture());
    String expectedServiceConfigJson = "{\n"
    }
            cluster1, Collections.emptyList(), TimeUnit.SECONDS.toNanos(15L), null, false),
            + "path/to/service?id=1";
          return;
  public void resolving_failToCreateXdsClientPool() {
  @Test
        FilterRegistry.getDefaultRegistry(), rawBootstrap, metricRecorder, nameResolverArgs);
    ResolutionResult result2 = resolutionResultCaptor.getValue();
    // retry with emtry retriable status codes only
    InternalConfigSelector configSelector = resolveToClusters();
      });
        serviceConfigParser, syncContext, scheduler,

    // However, there's no public accessor methods the data object.
            0, rdsName, filterConfigs));
        ImmutableMap.of());
        Collections.singletonList(virtualHost));
    xdsClient.deliverLdsResourceNotFound();  // revoke LDS resource
        ArgumentCaptor.forClass(ResolutionResult.class);
    assertServiceConfigForLoadBalancingConfig(
    resolver.start(mockListener);
                    null, false),
    assertThat(config.toString()).contains(
    InternalConfigSelector configSelector =
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
    //  - with load balancing config being able to select cluster1 and cluster2
  @Test
                ClusterWeight.create("cluster-baz", 50, ImmutableMap.of())),

    // header delay key provided, rpc should be delayed
    xdsClient.deliverLdsUpdate(0L, Collections.singletonList(virtualHost));
      });
          clusterNames.add(cluster);
  @Test
   * <p>Filter instances:


import static org.mockito.Mockito.lenient;
        .isEqualTo("Could not route RPC to Route with non-forwarding action");
  @Test
        4, ImmutableList.of(Code.UNAVAILABLE), Durations.fromMillis(100),
                    Collections.emptyList(),
            String.valueOf(Status.UNAUTHENTICATED.getCode().value()),
        ImmutableMap.of());
    reset(mockListener);

    }
    FilterRegistry filterRegistry = FilterRegistry.newRegistry().register(
import io.grpc.Metadata;
            .add("perAttemptRecvTimeoutNanos", null)
    VirtualHost virtualHost =
        null,
            "xdstp://xds.authority.com/envoy.config.listener.v3.Listener/%s?id=1")
                    null, false),
        return fakeClock.getTicker().read();
    verify(mockListener).onResult2(resolutionResultCaptor.capture());
        (Map<String, ?>) result.getServiceConfig().getConfig());
            Route.forNonForwardingAction(

        RouteAction.forCluster(
    verify(mockListener).onResult2(resolutionResultCaptor.capture());
    Map<String, ?> lbConfig = Iterables.getOnlyElement(rawLbConfigs);
            "cluster-foo", Collections.emptyList(), TimeUnit.SECONDS.toNanos(15L), null, false),
  @SuppressWarnings("unchecked")
    assertServiceConfigForLoadBalancingConfig(
        Arrays.asList(
    xdsClient.deliverLdsUpdate(
        ImmutableMap.of("lookupService", "rls-cbt.googleapis.com"),
import java.util.concurrent.Executor;
import com.google.protobuf.util.Durations;
    resolver = new XdsNameResolver(targetUri, null, AUTHORITY, null,
        .servers(ImmutableList.of(ServerInfo.create(
  public void filterState_shutdown_onLdsNotFound() {
                    retryPolicy,

    Map<String, ?> methodConfig = Iterables.getOnlyElement(rawMethodConfigs);

        JsonUtil.getListOfObjects(resultServiceConfig, "loadBalancingConfig");
            ImmutableList.copyOf(edsWatchers.get(name));
    }
    assertThat(resolver.getServiceAuthority()).isEqualTo("path%2Fto%2Fservice");
          ? ImmutableMap.of()
    expectedServiceConfig =
      MethodDescriptor<ReqT, RespT> method, InternalConfigSelector selector,
  private static final ImmutableMap<String, FilterConfig> NO_FILTER_OVERRIDES = ImmutableMap.of();
  }
        case "CDS":
              overrideConfig);
          : ImmutableMap.of(FAULT_FILTER_INSTANCE_NAME, routFaultConfig);
        newPickSubchannelArgs(call.methodDescriptor, new Metadata(), CallOptions.DEFAULT));
    startNewCall(TestMethodDescriptors.voidMethod(), configSelector,
    assertThat(result.getAttributes().get(InternalConfigSelector.KEY))
      // specified timeout.
import io.grpc.MetricRecorder;
                    cluster1,
      }
    createAndDeliverClusterUpdates(xdsClient, cluster1);
    observer = startNewCall(TestMethodDescriptors.voidMethod(), configSelector,
    // service authority.
    xdsClient.deliverLdsUpdateWithFaultInjection(cluster1, httpFilterFaultConfig, null, null, null);
        configSelector, Collections.emptyMap(), CallOptions.DEFAULT);
      this.method = method;
                RouteAction.forCluster(
        xdsClientPoolFactory, mockRandom, FilterRegistry.getDefaultRegistry(),
    Map<String, ?> resultServiceConfig = (Map<String, ?>) result.getServiceConfig().getConfig();
    when(mockRandom.nextInt(1000_000)).thenReturn(500_000); // 50%
        Collections.singletonList(cluster1),
                RouteAction.forCluster(
              .add((ResourceWatcher<EdsUpdate>) watcher);
    assertThat(testCall).isNull();
  }
                        HashPolicy.forHeader(false, "custom-key", null, null)),
          assertThat(cdsWatchers.get(resourceName)).contains(watcher);
                    cluster1,
        List<ResourceWatcher<EdsUpdate>> resourceWatchers =
    xdsClient.deliverLdsUpdateWithFaultInjection(cluster1, httpFilterFaultConfig, null, null, null);

        .isEqualTo(expectedServiceConfig);
      List<String> clusterNames = new ArrayList<>();
        + "    \"timeout\": \"1.000000001s\"\n"


        ImmutableMap.of());
    ClientCall.Listener<RespT> listener;
    StatefulFilter lds1Filter1 = lds1Snapshot.get(0);
    VirtualHost virtualHost =
                ImmutableMap.of()),
    resolver = new XdsNameResolver(targetUri, null, AUTHORITY, "random",
    Map<String, ?> rlsConfig = ImmutableMap.of("lookupService", "rls.bigtable.google.com");
    observer = startNewCall(TestMethodDescriptors.voidMethod(), configSelector,

    void deliverRdsUpdateWithFaultInjection(
    private List<String> getClusterNames(List<Route> routes) {
  private static void createAndDeliverClusterUpdates(
    resolver.start(mockListener);
                    Collections.singletonList(
  }
          ldsResource = resourceName;
        ldsWatcher.onResourceChanged(StatusOr.fromValue(ldsUpdate));

              .add((ResourceWatcher<RdsUpdate>) watcher);
      switch (resourceType.typeName()) {

    verify(mockListener).onResult2(resolutionResultCaptor.capture());
        metricRecorder, nameResolverArgs);
  private final String cluster1 = "cluster-foo.googleapis.com";
    Metadata metadata = new Metadata();
    assertThat(xdsClient.rdsWatchers.keySet()).containsExactly(RDS_RESOURCE_NAME);
    verifyRpcDelayed(observer, TimeUnit.MILLISECONDS.toNanos(1000));
    }
          : ImmutableMap.of(
    assertServiceConfigForLoadBalancingConfig(
        List<ResourceWatcher<CdsUpdate>> cdsCopy = cdsWatchers.values().stream()
  }

      });
        serviceConfigParser, syncContext, scheduler,
    assertThat(result.getAttributes().get(XdsAttributes.CALL_COUNTER_PROVIDER)).isNotNull();
        FaultAbort.forStatus(
      syncContext.execute(() -> {
            ImmutableMap.of(
      methodDescriptor =
    createAndDeliverClusterUpdates(xdsClient, "cluster-foo", "cluster-bar", "cluster-baz");
   *   3. Must be not shutdown (closed) by valid RDS updates.
    List<Map<String, ?>> rawLbConfigs =
            Route.forAction(
        LdsUpdate ldsUpdate = LdsUpdate.forApiListener(HttpConnectionManager.forVirtualHosts(

        true, 5, 5, new AutoConfiguredLoadBalancerFactory("pick-first"));
                            ImmutableMap.of("lookupService", "rls-cbt.googleapis.com"))),
  /** Creates and delivers both CDS and EDS updates for the given clusters. */
    verify(mockListener, never()).onResult2(any());
        .node(Node.newBuilder().build())
                RouteMatch.withPathExactOnly(call1.getFullMethodNameForPath()),
    ImmutableList<StatefulFilter> rds1Snapshot = statefulFilterProvider.getAllInstances();
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
import io.grpc.xds.XdsRouteConfigureResource.RdsUpdate;
      VirtualHost virtualHost =
import static org.mockito.Mockito.verify;
      assertThat(Iterables.getOnlyElement(methods)).isEmpty();
    Result selectResult = configSelector.selectConfig(
    resolver.start(mockListener);
          createAndDeliverClusterUpdates(this, clusterNames.toArray(new String[0]));
                    TimeUnit.SECONDS.toNanos(15L), null, false),
  @Test
        + "}";

    @SuppressWarnings("unchecked")
    resolver.start(mockListener);
    }
  }
      VirtualHost virtualHost = VirtualHost.create(
        resolutionResultCaptor.getValue().getAttributes().get(InternalConfigSelector.KEY);
    xdsClient.deliverRdsUpdate(RDS_RESOURCE_NAME, vhost1);
                    "/" + TestMethodDescriptors.voidMethod().getFullMethodName()),
   */
    ClientCall.Listener<Void> observer = startNewCall(TestMethodDescriptors.voidMethod(),
        .getAttributes().get(InternalConfigSelector.KEY);
    assertThat(XdsNameResolver.matchHostName("bar.foo.googleapis.com", pattern)).isFalse();
      });
    // RDS 1: Standard vhost with a route.

    when(mockListener.onResult2(any())).thenReturn(Status.OK);
        CallOptions.DEFAULT);
import io.grpc.testing.TestMethodDescriptors;
            .flatMap(List::stream).collect(java.util.stream.Collectors.toList());
import io.grpc.NoopClientCall;
  // End filter state tests.
    assertThat(lds1Filter1).isNotSameInstanceAs(lds1Filter2);
                    Collections.emptyList(),
    assertThat(lds1Filter1.idx).isEqualTo(0);
  @Test
    assertThat(status.isOk()).isFalse();
        RouteAction.forCluster(
    }
    xdsClient.deliverLdsUpdate(
      }
        .isSameInstanceAs(configSelector);
      Map<String, ?> cdsLbPolicy = Iterables.getOnlyElement(childLbConfigValues);

  }
                ImmutableMap.of())));
      FakeXdsClient xdsClient, String... clusterNames) {
          break;
        FaultConfig httpFilterFaultConfig,
        Collections.singletonList(cluster2),
    void deliverLdsUpdateWithFilters(VirtualHost vhost, List<NamedFilterConfig> filterConfigs) {
    xdsClient.deliverLdsUpdateForRdsName(RDS_RESOURCE_NAME);
import io.grpc.xds.FaultConfig.FaultAbort;
    assertCallSelectClusterResult(call1, configSelector, cluster1, 15.0);
    // Verify the shutdown state.
    xdsClient.deliverRdsUpdate(RDS_RESOURCE_NAME, vhost3);
        .that(lds2Snapshot).isEqualTo(lds1Snapshot);
    when(mockListener.onResult2(any())).thenReturn(Status.OK);
import org.mockito.ArgumentCaptor;
    bootstrapInfo = BootstrapInfo.builder()
        .isEqualTo(expectedServiceConfig);
        InternalConfigSelector.KEY);
                RouteMatch.withPathExactOnly(call2.getFullMethodNameForPath()),
import java.util.HashMap;
      syncContext.execute(() -> {
        + "      \"retryableStatusCodes\": [\n"
        syncContext, scheduler, xdsClientPoolFactory, mockRandom,
    fakeClock.forwardNanos(expectedDelayNanos);
    verify(mockListener, times(3)).onResult2(resolutionResultCaptor.capture());
        Collections.singletonList(
                RouteMatch.withPathExactOnly(call2.getFullMethodNameForPath()),
    private final Map<String, List<ResourceWatcher<RdsUpdate>>> rdsWatchers = new HashMap<>();
      ClientCall.Listener<Void> listener, long expectedDelayNanos, Status expectedStatus) {
    xdsClient.deliverLdsUpdateWithFaultInjection(cluster1, httpFilterFaultConfig, null, null, null);
      syncContext.execute(() -> {
    verifyRpcFailed(
    resolver.shutdown();
        FaultAbort.forStatus(Status.UNKNOWN, FaultConfig.FractionalPercent.perMillion(1000_000)),
          "virtual-host",
    // fixed delay, fix rate = 60%
          new NamedFilterConfig(ROUTER_FILTER_INSTANCE_NAME, RouterFilter.ROUTER_CONFIG));
                RouteMatch.withPathExactOnly(call1.getFullMethodNameForPath()),
                ImmutableMap.of())));
    verify(mockListener).onResult2(resolutionResultCaptor.capture());
        Collections.emptyMap(),
    assertThat(configResult.getStatus().getCode()).isEqualTo(Status.Code.UNAVAILABLE);
    assertThat(XdsNameResolver.generateServiceConfigWithMethodConfig(null, null))
    // Naming: lds<LDS#>Filter<name#>
        JsonUtil.getListOfObjects(resultServiceConfig2, "loadBalancingConfig");
                                                                  String resourceName,
            FaultConfig.FractionalPercent.perMillion(400_000)),
        VirtualHost.create("virtualhost", Collections.singletonList(AUTHORITY),
  }
      });
        ldsWatcher.onResourceChanged(StatusOr.fromValue(ldsUpdate));
    assertThat(lds4Filter2.idx).isEqualTo(2);
  private final FakeXdsClientPoolFactory xdsClientPoolFactory = new FakeXdsClientPoolFactory();
        if (!clusterNames.isEmpty()) {
      ));
    // A different resolver/Channel.
    String serviceAuthority = "[::FFFF:129.144.52.38]:80";
  public void resolving_withTargetAuthorityNotFound() {
import io.grpc.CallOptions;
  private VirtualHost filterStateTestVhost(ImmutableMap<String, FilterConfig> perRouteOverrides) {
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
  public void resolved_faultAbortInLdsUpdate() {
    // Filter "STATEFUL_2" should be treated as any other new filter name in an LDS update:
              .setType(MethodType.UNARY).setFullMethodName(service + "/" + method)
        + "      \"retryableStatusCodes\": [\n"
    // Third call, with header "custom-key": "value".
            "RPC terminated due to fault injection: HTTP status code 404"));
  // Begin filter state tests.
        ldsWatcher.onResourceChanged(StatusOr.fromValue(ldsUpdate));
    StatefulFilter lds1Filter2 = lds1Snapshot.get(1);
    verifyNoInteractions(listener);
        observer, Status.UNAVAILABLE.withDescription("RPC terminated due to fault injection"));
    ClientCall.Listener<Void> observer3 = startNewCall(TestMethodDescriptors.voidMethod(),
    // LDS 1.

          break;
    Status error = selectResult.getStatus();
    long hash1 = testCall.callOptions.getOption(XdsNameResolver.RPC_HASH_KEY);
    assertThat(XdsNameResolver.generateServiceConfigWithMethodConfig(
        null);
        (Map<String, ?>) result.getServiceConfig().getConfig());
        metricRecorder, nameResolverArgs);
                    null, false),
   */

        @Override
                ImmutableList.of(ImmutableMap.of("rls_experimental", expectedRlsLbConfig)))));
        metricRecorder, nameResolverArgs);
  }
    }
                    cluster2, Collections.emptyList(),
          overrideConfig);
    verifyRpcDelayedThenAborted(observer, 4000L, Status.DEADLINE_EXCEEDED.withDescription(
    xdsClient.deliverLdsUpdateWithFilters(vhost, filterStateTestConfigs(STATEFUL_1, STATEFUL_2));
    assertServiceConfigForLoadBalancingConfig(
        (Map<String, ?>) resolutionResultCaptor.getValue().getServiceConfig().getConfig());
    );
    xdsClient.deliverLdsResourceNotFound();
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
  private void assertEmptyResolutionResult(String resource) {
        }
    resolver = new XdsNameResolver(
    }
        List<ResourceWatcher<RdsUpdate>> rdsCopy = rdsWatchers.values().stream()
        FaultDelay.forHeader(FaultConfig.FractionalPercent.perHundred(70)), null, null);
        syncContext.execute(() -> {
import io.grpc.xds.XdsListenerResource.LdsUpdate;
            + "          }]\n"
  private static final String AUTHORITY = "foo.googleapis.com:80";
  }
            Collections.singletonList(route1),
    assertServiceConfigForLoadBalancingConfig(
                RouteAction.forCluster(
    // Send two calls, then the first call should delayed and the second call should not be delayed
    Status error = selectResult.getStatus();
          ldsResource = null;
    verifyRpcDelayed(observer3, 5000L);
    StatefulFilter lds1Filter1 = lds1Snapshot.get(0);
    StatefulFilter lds1Filter2 = lds1Snapshot.get(1);

  }
    InternalConfigSelector configSelector =
            "RPC terminated due to fault injection: HTTP status code 404"));
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
    xdsClient.deliverRdsResourceNotFound(RDS_RESOURCE_NAME);  // revoke RDS resource
    VirtualHost virtualHost =
 *
  public void resolved_resourceUpdateAfterCallStarted() {
        configSelector, Collections.emptyMap(), CallOptions.DEFAULT.withDeadline(
    assertThat(testCall.callOptions.getOption(XdsNameResolver.AUTO_HOST_REWRITE_KEY)).isTrue();
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();

    resolver.start(mockListener);

    xdsClient.deliverLdsUpdateWithFaultInjection(cluster1, httpFilterFaultConfig, null, null, null);
    assertThat(XdsNameResolver.matchHostName("bar.foo.googleapis.com", pattern)).isFalse();
}
    expectedLdsResourceName = "[::FFFF:129.144.52.38]:80/id=1";
    assertThat(lds2Filter2Alt.isShutdown()).isFalse();
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
    startNewCall(TestMethodDescriptors.voidMethod(), configSelector,
    originalEnableTimeout = XdsNameResolver.enableTimeout;
    }
                RouteMatch.withPathExactOnly(call2.getFullMethodNameForPath()),
    ClientCall.Listener<Void> observer = startNewCall(TestMethodDescriptors.voidMethod(),
      overrideConfig = virtualHostFaultConfig == null

        resolutionResultCaptor.getValue().getAttributes().get(InternalConfigSelector.KEY);
    assertThat(XdsNameResolver.matchHostName("foo.googleapis.com", pattern)).isTrue();
    ImmutableList<StatefulFilter> lds1Snapshot = statefulFilterProvider.getAllInstances();
          RouteMatch.create(
        Arrays.asList(cluster1, cluster2, "another-cluster"),
    xdsClient.deliverLdsUpdateWithFilters(vhost, filterStateTestConfigs(STATEFUL_1));
                RouteMatch.withPathExactOnly(call1.getFullMethodNameForPath()),
    // fixed abort, fix rate = 40%
            Route.forAction(
                RouteAction.forCluster(
        syncContext, scheduler, xdsClientPoolFactory, mockRandom, filterRegistry, rawBootstrap,
    testCall.deliverCompleted();
    List<Map<String, ?>> methods = JsonUtil.getListOfObjects(methodConfig, "name");


    verify(mockListener).onResult2(resolutionResultCaptor.capture());
    VirtualHost virtualHost =
    StatefulFilter lds2Filter2Alt = lds2SnapshotAlt.get(0);
                    null,
    }
  @SuppressWarnings("unchecked")
            + "          }]\n"

    // Third call, with no custom header.
    // retry only
    Deadline.Ticker fakeTicker = new Deadline.Ticker() {
              Collections.emptyList(),
      List<Map<String, ?>> methods = JsonUtil.getListOfObjects(methodConfig, "name");
                RouteMatch.withPathExactOnly(call1.getFullMethodNameForPath()),
    // Second call, with header "custom-key": "custom-val", "another-key": "another-value".
    long hash2 = testCall.callOptions.getOption(XdsNameResolver.RPC_HASH_KEY);
                RouteMatch.withPathExactOnly(call1.getFullMethodNameForPath()),
        RDS_RESOURCE_NAME,
    InternalConfigSelector configSelector = result.getAttributes().get(InternalConfigSelector.KEY);

    assertThat(lds1Filter1.isShutdown()).isFalse();
  }
        resourceWatchers.forEach(w -> w.onResourceChanged(StatusOr.fromValue(update)));
                    Collections.singletonList(
      if (!rdsWatchers.containsKey(resourceName)) {
  public void resolving_ldsResourceRevokedAndAddedBack() {
        observer, Status.UNAUTHENTICATED.withDescription("RPC terminated due to fault injection"));
        .containsExactlyElementsIn(expectedChildLbClusterNames);
                    cluster2, Collections.emptyList(), TimeUnit.SECONDS.toNanos(15L),
    assertThat(lds1Filter1.isShutdown()).isFalse();
    RetryPolicy retryPolicyWithEmptyStatusCodes = RetryPolicy.create(
import org.junit.After;
      });
            Status.UNAUTHENTICATED.withDescription("unauthenticated"),

    StatefulFilter.Provider statefulFilterProvider = filterStateTestSetupResolver();
/** Unit tests for {@link XdsNameResolver}. */
    // Route fault config override
    verify(mockListener).onResult2(resolutionResultCaptor.capture());
  }
                    TimeUnit.SECONDS.toNanos(15L), null, false),
    assertThat(lbConfig.keySet()).containsExactly("cluster_manager_experimental");
  public void resolved_faultDelayInLdsUpdate_callWithEarlyDeadline() {
    // The Service Authority must be URL encoded, but unlike the LDS resource name.
  @SuppressWarnings("unchecked")
    call.start(listener, metadata);
    bootstrapInfo = BootstrapInfo.builder()
              "virtual-host", Collections.singletonList(expectedLdsResourceName), routes,
    Filter.Provider faultFilterProvider =
    return Route.forAction(
                ImmutableMap.of()),

    resolver.start(mockListener);
    ResolutionResult result = resolutionResultCaptor.getValue();
            0L, Collections.singletonList(virtualHost), filterChain));
        call1, configSelector2, "rls-plugin-foo", 30.0);
                RouteMatch.withPathExactOnly(call1.getFullMethodNameForPath()),
        ImmutableMap.of());
  public void resolved_faultAbortAndDelayInLdsUpdateInLdsUpdate() {
  @Test
    Route route = Route.forAction(RouteMatch.withPathExactOnly(call1.getFullMethodNameForPath()),

    resolver = new XdsNameResolver(targetUri, null, AUTHORITY, null, serviceConfigParser,
      List<String> clusterNames = getClusterNames(routes);
        (Map<String, ?>) resolutionResultCaptor.getValue().getServiceConfig().getConfig());
    // Neither should any subsequent RDS updates.
        .build();
            cluster1, Collections.emptyList(), TimeUnit.SECONDS.toNanos(15L), null, false),
              PathMatcher.fromPrefix("/", false), Collections.emptyList(), null),
        observer,
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
        ImmutableMap.of("custom-key", "custom-val"),
      if (httpFilterFaultConfig == null) {
  }
  }
        "xdstp://xds.authority.com/envoy.config.listener.v3.Listener/"
                "xdstp://" + targetAuthority + "/envoy.config.listener.v3.Listener/%s?foo=1&bar=2",
          ? ImmutableMap.of()
  @Test
    result = resolutionResultCaptor.getValue();
    assertThat(status.getCode()).isEqualTo(Code.UNAVAILABLE);
    verifyRpcDelayed(observer, TimeUnit.MILLISECONDS.toNanos(1000));


    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
        VirtualHost.create("virtualhost", Collections.singletonList(AUTHORITY),
    resolver = new XdsNameResolver(targetUri, null, AUTHORITY, null, serviceConfigParser,
            Route.forAction(
                    null,
        FaultAbort.forStatus(
        ImmutableMap.of(
    assertClusterResolutionResult(call1, cluster1);
    void deliverRdsUpdate(String resourceName, List<VirtualHost> virtualHosts) {

    configSelector = result.getAttributes().get(InternalConfigSelector.KEY);
    xdsClient.deliverLdsUpdateWithFaultInjection(cluster1, httpFilterFaultConfig, null, null, null);

    assertThat(lds1SnapshotAlt).isEmpty();
      }
        }
                    false),

  @Test
    void deliverRdsResourceNotFound(String resourceName) {
  }

    };

  public void resolved_rpcHashingByHeader_withSubstitution() {
  public void retryPolicyInPerMethodConfigGeneratedByResolverIsValid() {
    when(mockListener.onResult2(any())).thenReturn(Status.OK);
  private static final RouterFilter.Provider ROUTER_FILTER_PROVIDER = new RouterFilter.Provider();
    assertThat(XdsNameResolver.matchHostName("foo-", pattern)).isFalse();

    StatefulFilter lds1Filter2 = rds1Snapshot.get(1);
      .setServiceConfigParser(mock(NameResolver.ServiceConfigParser.class))
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
        if (r.routeAction() == null) {
  public void resolved_faultDelayWithMaxActiveStreamsInLdsUpdate() {
    xdsClient.deliverLdsUpdateWithFaultInjection(cluster1, httpFilterFaultConfig, null, null, null);
    // creating new filter instances.
    @SuppressWarnings("unchecked")
    verify(mockListener).onResult2(resolutionResultCaptor.capture());

        null);
      this.listener = listener;
      List<Map<String, ?>> childLbConfigValues =
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
    Route route1 = Route.forAction(
    // timeout and retry with empty retriable status codes
      ClusterWeight clusterWeight =
    TestCall(CallOptions callOptions) {
  }
    @SuppressWarnings("unchecked")
    assertThat(rds1Filter1.isShutdown()).isTrue();
      .setProxyDetector(GrpcUtil.DEFAULT_PROXY_DETECTOR)
    VirtualHost vhost = filterStateTestVhost();
  @Test
          throw new AssertionError(e);
  public void resolving_ldsResourceUpdateRdsName() {
        + "      \"maxBackoff\": \"0.200s\",\n"
      VirtualHost virtualHost = VirtualHost.create(
    }
  }
      return bootstrapInfo;
import java.io.IOException;
   * Verifies that all filter instances are shutdown (closed) on LDS ResourceWatcher shutdown.
    assertCallSelectClusterResult(call1, configSelector, "another-cluster", 15.0);
    verifyRpcFailed(
    assertThat(XdsNameResolver.matchHostName("foo.googleapis", pattern)).isFalse();
          return xdsClient;
          VirtualHost.create(
            Collections.singletonList(route2),
  @Test
            + "      \"childPolicy\": {\n"
              "server_uri", "td.googleapis.com",
        cdsCopy.forEach(w -> w.onResourceChanged(StatusOr.fromStatus(error)));
        Arrays.asList(cluster2, "another-cluster"),
    // Second call, with header "custom-key": "custom-val".
      ClusterWeight clusterWeight =
            0L, Collections.singletonList(virtualHost), null));
          return null;

          edsWatchers.get(resourceName).remove((ResourceWatcher<EdsUpdate>) watcher);
    long hash1 = testCall.callOptions.getOption(XdsNameResolver.RPC_HASH_KEY);
        + "    \"name\": [ {} ],\n"
    when(mockRandom.nextLong()).thenReturn(123L);
                RouteAction.forCluster(
import io.grpc.xds.VirtualHost.Route.RouteAction;
      assertThat(JsonUtil.getString(methodConfig, "timeout")).isEqualTo(expectedTimeoutSec + "s");
  }
    assertThat(lbConfig.keySet()).containsExactly("cluster_manager_experimental");
    verify(mockListener, times(2)).onResult2(resolutionResultCaptor.capture());
          assertThat(cdsWatchers).containsKey(resourceName);
                      "type", "insecure")))
  }
  }
        Collections.singletonList(
            0L, rdsName, filterChain));
   *
    Map<String, ?> lbConfig = Iterables.getOnlyElement(rawLbConfigs);
            + "            }\n"
  /**

    assertThat(result.getAttributes().get(InternalConfigSelector.KEY))
                        "rls-plugin-foo",
                    TimeUnit.SECONDS.toNanos(20L),
    resolver.start(mockListener);
import java.util.ArrayList;
        .clientDefaultListenerResourceNameTemplate("test-%s")
    assertEmptyResolutionResult(expectedLdsResourceName);
    private void deliverCdsUpdate(String clusterName, CdsUpdate update) {
        ImmutableMap.of("lookupService", "rls-cbt-2.googleapis.com"),
    void deliverLdsUpdateForRdsNameWithFaultInjection(
            + "        \"cluster:cluster-bar\": {\n"
      syncContext.execute(() -> {
    assertThat(Iterables.getOnlyElement(methods)).isEmpty();
    httpFilterFaultConfig = FaultConfig.create(
    assertServiceConfigForLoadBalancingConfig(
  private static final FaultFilter.Provider FAULT_FILTER_PROVIDER = new FaultFilter.Provider();
          "td.googleapis.com", InsecureChannelCredentials.create())))
        .build();
    createAndDeliverClusterUpdates(xdsClient, cluster1);
            ImmutableMap.of(
    private final MethodDescriptor<Void, Void> methodDescriptor;
    xdsClient.deliverLdsUpdateWithFaultInjection(cluster1, httpFilterFaultConfig, null, null, null);
  public void resolving_matchingVirtualHostNotFound_notMatchingOverrideAuthority() {
    RetryPolicy retryPolicy = RetryPolicy.create(

import io.grpc.ClientInterceptors;
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
  public void filterState_survivesLds() {
  }
    RetryPolicy retryPolicy = RetryPolicy.create(
    assertThat(lds1Filter1).isNotSameInstanceAs(lds1Filter2);
    configSelector = result.getAttributes().get(InternalConfigSelector.KEY);
        .isEqualTo(JsonParser.parse(expectedServiceConfigJson));
    ArgumentCaptor<ResolutionResult> resultCaptor =
    assertThat(XdsNameResolver.matchHostName("bar-baz.foo.googleapis", pattern)).isFalse();

    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
            null, false),
      return ConfigOrError.fromConfig(rawServiceConfig);
    Route route = Route.forAction(RouteMatch.withPathExactOnly(call1.getFullMethodNameForPath()),
import io.grpc.internal.FakeClock;
    xdsClient.deliverLdsUpdateForRdsName(RDS_RESOURCE_NAME);
        FaultDelay.forFixedDelay(5000L, FaultConfig.FractionalPercent.perMillion(1000_000)),
    // use different ldsResourceName and service authority. The virtualhost lookup should use
        serviceConfigParser, syncContext, scheduler,
    assertThat(XdsNameResolver.matchHostName("foo-bar.com", pattern)).isTrue();
        String resourceName, @Nullable FaultConfig virtualHostFaultConfig,
    assertThat(XdsNameResolver.matchHostName("fo.googleapis.com", pattern)).isFalse();
  }
  @SuppressWarnings("unchecked")
            clusterNames.add(wc.name());
                RouteAction.forWeightedClusters(
        null);
      syncContext.execute(() -> {
  private final MetricRecorder metricRecorder = new MetricRecorder() {};
    assertClusterResolutionResult(call1, cluster1);
          XdsTestUtils.createMinimalLbEndpointsMap("127.0.0.3"), Collections.emptyList());
    assertClusterResolutionResult(call1, cluster1);
    xdsClient.deliverLdsUpdate(
    void deliverRdsUpdate(String resourceName, VirtualHost virtualHost) {
        ldsWatcher.onResourceChanged(StatusOr.fromValue(ldsUpdate));
    InternalConfigSelector configSelector = resolveToClusters();
  @SuppressWarnings("unchecked")

    assertEmptyResolutionResult(expectedLdsResourceName);
    resolver.start(mockListener);
    if (expectedTimeoutSec != null) {
import io.grpc.InsecureChannelCredentials;
    assertThat(error.getDescription()).isEqualTo("Failed to initialize xDS");
import javax.annotation.Nullable;
                    Collections.emptyList(),
            ImmutableMap.of(targetAuthority, AuthorityInfo.create(
        xdsClientPoolFactory, mockRandom, FilterRegistry.getDefaultRegistry(), rawBootstrap,
    InternalConfigSelector configSelector = result.getAttributes().get(InternalConfigSelector.KEY);
    return result.getAttributes().get(InternalConfigSelector.KEY);

    XdsConfig xdsConfig =
            cluster1, Collections.emptyList(), TimeUnit.SECONDS.toNanos(15L), null, false),
    final CallOptions callOptions;
        resourceWatchers.forEach(w -> w.onAmbientError(status));
    xdsClient.deliverLdsUpdateWithFaultInjection(
      this.service = service;
import static org.mockito.ArgumentMatchers.any;
    return VirtualHost.create(
    assertThat(JsonUtil.getString(methodConfig, "timeout")).isEqualTo(expectedTimeoutSec + "s");
        xdsClientPoolFactory, mockRandom, FilterRegistry.getDefaultRegistry(), rawBootstrap,
        + "      \"maxAttempts\" : 4,\n"
    xdsClient.deliverLdsUpdate(
    assertThat(error.getDescription()).contains(AUTHORITY);
  }

  public void resolved_routeActionNoAutoHostRewrite_doesntEmitCallOptionForTheSame() {

    assertWithMessage("LDS 1: expected to create filter instances").that(lds1Snapshot).hasSize(2);
  private boolean originalEnableTimeout;
    StatefulFilter lds1Filter2 = lds1Snapshot.get(1);
    assertThat(XdsNameResolver.matchHostName("foo.googleapis.com", pattern)).isTrue();
      syncContext.execute(() -> {
  @Test
          ClusterWeight.create(
            ImmutableList.of(route1, route2, route3),
  private static void assertServiceConfigForLoadBalancingConfig(
        newPickSubchannelArgs(call1.methodDescriptor, new Metadata(), CallOptions.DEFAULT));
            Collections.singletonList(route),
    } catch (URISyntaxException e) {
  @Test
    assertCallSelectClusterResult(call1, configSelector, cluster1, 20.0);
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();
          ldsWatcher = (ResourceWatcher<LdsUpdate>) watcher;
      List<Map<String, ?>> rawMethodConfigs =
            String.valueOf(Status.UNAUTHENTICATED.getCode().value()),
            "td.googleapis.com", InsecureChannelCredentials.create())))
            .add("backoffMultiplier", 2D)
import static org.mockito.Mockito.times;
  private URI targetUri;
            + "            \"cds_experimental\": {\n"
        newPickSubchannelArgs(call1.methodDescriptor, new Metadata(), CallOptions.DEFAULT));
    void deliverCompleted() {
                    null, false),
        (Map<String, ?>) JsonParser.parse(expectedServiceConfigJson);
    reset(mockListener);

    assertThat(XdsNameResolver.matchHostName("foo-bar", pattern)).isTrue();
    assertThat(result.getStatus().isOk()).isTrue();
      Status status = Status.NOT_FOUND.withDescription(
            Route.forAction(
        null,

  }
    Result result = configSelector.selectConfig(
import io.grpc.xds.XdsClusterResource.CdsUpdate;
  @Test
  public void filterState_shutdown_onRdsNotFound() {
    verifyNoMoreInteractions(mockListener);
  @Test
        FaultAbort.forStatus(Status.INTERNAL, FaultConfig.FractionalPercent.perMillion(1000_000)),
      List<String> clusters, Map<String, ?> actualServiceConfig) {

      CallInfo call, InternalConfigSelector configSelector, String expectedCluster,
  public void resolved_simpleCallSucceeds_routeToRls() {
  @Test
    observer = startNewCall(TestMethodDescriptors.voidMethod(), configSelector,
        MethodDescriptor<ReqT, RespT> methodDescriptor, CallOptions callOptions) {
        JsonUtil.getObject(lbConfig2, "cluster_manager_experimental");
    VirtualHost vhost1 = filterStateTestVhost();

    assertThat(XdsNameResolver.matchHostName("foo.googleapis.com", pattern)).isFalse();
    @SuppressWarnings("unchecked")
  public void matchHostName_prefixWildcard() {

    InternalConfigSelector configSelector =
  @Test
    xdsClient.deliverRdsUpdate(RDS_RESOURCE_NAME, Collections.singletonList(virtualHost));
    verify(mockListener).onResult2(resolutionResultCaptor.capture());
    assertThat(testCall.callOptions.getOption(XdsNameResolver.AUTO_HOST_REWRITE_KEY)).isNull();
                RouteAction.forCluster(
        RouteAction.forCluster(
      Map<String, ?> childLbConfig =
            + "            }\n"
import io.grpc.xds.VirtualHost.Route;
    expectedLdsResourceName = "test-" + expectedLdsResourceName;

                    cluster2, Collections.emptyList(), TimeUnit.SECONDS.toNanos(15L),
    FakeXdsClient xdsClient = (FakeXdsClient) resolver.getXdsClient();

            Status.UNAUTHENTICATED.withDescription("unauthenticated"),
        .doReturn(new FaultFilter(mockRandom, new AtomicLong()))
    // First call, with header "custom-key": "custom-value".
  }
import com.google.common.base.MoreObjects;
        ldsWatcher.onAmbientError(status);
    verify(mockListener).onResult2(resolutionResultCaptor.capture());
      @Nullable Double expectedTimeoutSec) {
        metricRecorder, nameResolverArgs);
    assertServiceConfigForLoadBalancingConfig(
            FaultConfig.FractionalPercent.perMillion(600_000)),
import static org.mockito.ArgumentMatchers.anyInt;
            cluster2, Collections.emptyList(), TimeUnit.SECONDS.toNanos(15L), null, false),
        faultFilterProvider);
        Collections.singletonList(cluster2),

        VirtualHost.create("virtualhost", Collections.singletonList(AUTHORITY),
        VirtualHost.create("virtualhost", Collections.singletonList(AUTHORITY),
    VirtualHost vhost = filterStateTestVhost();
    reset(mockListener);
  public void resolving_encounterErrorLdsAndRdsWatchers() {
    assertThat(result.getAddressesOrError().getValue()).isEmpty();
   */
    createAndDeliverClusterUpdates(xdsClient, cluster1);
            .add("maxAttempts", 4)
import java.util.Map;
          assertThat(ldsResource).isNotNull();
    xdsClient.deliverLdsUpdateWithFaultInjection(
                RouteAction.forCluster(
    resolver.start(mockListener);
    observer = startNewCall(TestMethodDescriptors.voidMethod(), configSelector,
        null);
    verifyRpcDelayed(observer, 5000L);
  private <ReqT, RespT> ClientCall.Listener<RespT> startNewCall(
                    cluster2, Collections.emptyList(), TimeUnit.SECONDS.toNanos(15L),
    List<Map<String, ?>> rawLbConfigs2 =
    public void start(ClientCall.Listener<RespT> listener, Metadata headers) {
        + "  \"methodConfig\": [{\n"
    verify(observer).onClose(eq(Status.OK), any(Metadata.class));

    verifyNoMoreInteractions(mockListener);
                    TimeUnit.SECONDS.toNanos(20L), null, false),
    ResolutionResult result = resolutionResultCaptor.getValue();
    assertWithMessage("LDS 1: expected to create filter instances").that(lds1Snapshot).hasSize(2);
        FaultAbort.forStatus(
        + "    \"name\": [ {} ],\n"
          : ImmutableMap.of(
    private final Map<String, List<ResourceWatcher<EdsUpdate>>> edsWatchers = new HashMap<>();
        FaultDelay.forFixedDelay(5000L, FaultConfig.FractionalPercent.perMillion(400_000)),
import io.grpc.xds.client.XdsClient;
          break;
    httpFilterFaultConfig = FaultConfig.create(
        metricRecorder, nameResolverArgs);
            cluster1, Collections.emptyList(), TimeUnit.SECONDS.toNanos(15L), null, false),
   * Verifies the lifecycle of HCM filter instances across RDS updates.
  private String expectedLdsResourceName = AUTHORITY;
            cluster1, Collections.emptyList(), TimeUnit.SECONDS.toNanos(15L), null, false),

  public void resolved_faultConfigOverrideInLdsAndInRdsUpdate() {
  private PickSubchannelArgs newPickSubchannelArgs(
import io.grpc.Status;

    @Override

    // Two new service config updates triggered:
        metricRecorder, nameResolverArgs);
    private String ldsResource;  // should always be AUTHORITY
        final String rdsName, @Nullable FaultConfig httpFilterFaultConfig) {
      MethodDescriptor<?, ?> method, Metadata headers, CallOptions callOptions) {

    configSelector = result.getAttributes().get(InternalConfigSelector.KEY);
    // XdsDepManager.buildUpdate doesn't allow this
    // Route fault config override
        RouteAction.forClusterSpecifierPlugin(
    // LDS 2: Filter STATEFUL_2 present, but with a different typeUrl: altTypeUrl.
                ImmutableMap.of())));
import io.grpc.NameResolver.ServiceConfigParser;
  private void verifyRpcDelayedThenAborted(
          "Resource not found: " + expectedLdsResourceName);
        default:
    // LDS 2: Deliver a resource deletion, which is now an ambient error.
    xdsClient.deliverLdsUpdate(
import io.grpc.NameResolver.ResolutionResult;
        observer, 5000L,
    xdsClient.deliverLdsUpdate(0L, buildUnmatchedVirtualHosts());
      }
  }
    assertServiceConfigForLoadBalancingConfig(
                ImmutableMap.of())));

            Route.forAction(
    }
            ImmutableList.of(),
    xdsClient.deliverRdsUpdate(RDS_RESOURCE_NAME, vhost1);
  @Test
    Result selectResult = configSelector.selectConfig(
  public void resolving_targetAuthorityInAuthoritiesMap() {
    StatefulFilter.Provider altStatefulFilterProvider = new StatefulFilter.Provider(altTypeUrl);
  private ImmutableList<NamedFilterConfig> filterStateTestConfigs(String... names) {
            Route.forAction(
import io.grpc.internal.AutoConfiguredLoadBalancerFactory;
  }
        null,
      if (ldsWatcher != null) {
    VirtualHost virtualHost = VirtualHost.create("does not matter",
    ImmutableList<StatefulFilter> rds3Snapshot = statefulFilterProvider.getAllInstances();
        }
  @Test
  }
import java.util.Collections;
    // Filter "STATEFUL_2" has different typeUrl, and should be treated as a new filter.
    assertClusterResolutionResult(call1, cluster1);
          JsonUtil.getListOfObjects(childLbConfig, "lbPolicy");
    configSelector = result.getAttributes().get(InternalConfigSelector.KEY);

    assertWithMessage("LDS 2: Expected Filter instances to be reused across LDS updates")
    InternalConfigSelector configSelector2 = result.getAttributes().get(InternalConfigSelector.KEY);

    verifyRpcSucceeded(observer);
  @Test

                ImmutableMap.of())));
          break;
    // Naming: lds<LDS#>Filter<name#>

      syncContext.execute(() -> {
                    NamedPluginConfig.create(

