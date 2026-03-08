        try {
    assertThat(lds1ChainAFilter1.isShutdown()).isTrue();
    EnvoyServerProtoData.FilterChain filterChain = EnvoyServerProtoData.FilterChain.create(
import io.grpc.xds.XdsServerWrapper.ConfigApplyingInterceptor;
            selectorManager, new FakeXdsClientPoolFactory(xdsClient),
        serverStart.set(xdsServerWrapper.start());
    HttpConnectionManager httpConnectionManager = HttpConnectionManager.forVirtualHosts(
    FilterChain chainDefault = createFilterChain("chain_default",
    assertThat(lds2ChainADefault2Alt.isShutdown()).isFalse();
            .setResponseMarshaller(TestMethodDescriptors.voidMarshaller())
    verify(mockServer, never()).shutdown();
  }
    assertThat(lds1ChainDefaultFilter2.isShutdown()).isFalse();
    FilterChain lds2FilterChain = createFilterChain("chain_0",
  public void interceptor_success() throws Exception {
            .setFullMethodName(path)
import io.grpc.ServerCall;
    realInterceptor.interceptCall(serverCall, new Metadata(), mockNext);
    when(mockServer.isTerminated()).thenReturn(true);
    // Verify that StatefulFilter with different filter names result in different Filter instances.
  @SuppressWarnings("unchecked")
    // As with any other Route update, typed_per_filter_config overrides should not result in
        try {
      }
    filterRegistry.register(filterProvider);
  @Test
      public void run() {
    return selectorManager.getSelectorToUpdateSelector().getRoutingConfigs();
    assertThat(lds1ChainDefaultFilter1.isShutdown()).isFalse();
            .servers(Arrays.asList(
    StatefulFilter lds1ChainDefaultFilter1 = lds1Snapshot.get(2);
  }

  @Test
    ServerCallHandler<Void, Void> next = mock(ServerCallHandler.class);
    assertThat(sslSupplier.isShutdown()).isTrue();
    assertThat(realConfig.interceptors()).isEqualTo(ImmutableMap.of());
    // Redundant check just in case StatefulFilter synchronization is broken.
      assertThat(((StatusException)cause).getStatus().getCode())
    xdsClient.deliverLdsUpdate(chainA, chainDefault);
    xdsClient.deliverRdsUpdate(rdsName, filterStateTestVhost());

            new Runnable() {
    assertThat(ldsResource).isEqualTo("grpc/server?udpa.resource.listening_address=0.0.0.0:1");
    StatefulFilter lds1ChainDefaultFilter2 = lds1Snapshot.get(1);
    StatefulFilter lds2ChainAFilter2Alt = lds2SnapshotAlt.get(0);
    assertThat(lds4Snapshot).containsAtLeastElementsIn(lds1Snapshot);

    try {
      StatefulFilter.Provider statefulFilterProvider) {
    EnvoyServerProtoData.FilterChain f0 = createFilterChain("filter-chain-0", hcmVirtual);
    verify(mockServer).start();
    assertThat(chainAFilter1.isShutdown()).isFalse();
    when(filterProvider.isServerFilter()).thenReturn(true);
  @Rule
    assertThat(realConfig.virtualHosts()).isEqualTo(httpConnectionManager.virtualHosts());
    final SettableFuture<Server> start = SettableFuture.create();
        }
          start.set(xdsServerWrapper.start());
    assertThat(selectorManager.getSelectorToUpdateSelector().getDefaultSslContextProviderSupplier())
    return result.build();
    when(mockServer.isTerminated()).thenReturn(true);
        interceptorTrace.add(0);
    ServerInterceptor interceptor0 = new ServerInterceptor() {
        Collections.singletonList(createVirtualHost("virtual-host-0")));
    when(mockServer.awaitTermination(anyLong(), any(TimeUnit.class))).thenReturn(true);
    VirtualHost virtualHost =
  }
    assertWithMessage("LDS 1: expected to create filter instances").that(lds1Snapshot).hasSize(3);
    // Filter "STATEFUL_2" has different typeUrl, and should be treated as a new filter.
    assertThat(ldsWatched).isEqualTo("grpc/server?udpa.resource.listening_address=0.0.0.0:1");
    when(xdsClient.getBootstrapInfo()).thenReturn(b);
  private static final String STATEFUL_1 = "stateful_1";
    scheduleServerStart(xdsServerWrapper, serverStart);
          start.set(xdsServerWrapper.start());
   * Verifies that all filter instances are shutdown (closed) on LDS resource not found.
    verifyServerStarted(serverStart);
  }
    String ldsWatched = xdsClient.ldsResource.get(5, TimeUnit.SECONDS);
        .servers(Arrays.asList(

}
  public void interceptor_virtualHostNotMatch() throws Exception {
  public void shutdown_pendingRetry() throws Exception {
    verifyServerStarted(serverStart);
        .getRoutingConfigs().get(filterChain).get().interceptors().get(route);

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertThat(realConfig.virtualHosts()).isEqualTo(
    } catch (TimeoutException ex) {
    FilterChain filterChain0 = createFilterChain("filter-chain-0", createRds("rds"));
            PathMatcher.fromPath("/FooService/barMethod", true),
        try {
  @Test
                Bootstrapper.ServerInfo.create("uri", InsecureChannelCredentials.create())))
  @Test
    XdsClient xdsClient = mock(XdsClient.class);
          start.set(xdsServerWrapper.start());
    ArgumentCaptor<ConfigApplyingInterceptor> interceptorCaptor =
    FilterRegistry filterRegistry = filterStateTestFilterRegistry(statefulFilterProvider);
  private static final RouterFilter.Provider ROUTER_FILTER_PROVIDER = new RouterFilter.Provider();
                  start.setException(ex);
    verify(mockServer).shutdown();
      @Override
            ImmutableMap.<String, FilterConfig>of());
    xdsServerWrapper = new XdsServerWrapper("10.1.2.3:1", mockBuilder, listener,
    assertThat(realConfig.virtualHosts()).isEqualTo(
            ArgumentCaptor.forClass(ConfigApplyingInterceptor.class);
    return VirtualHost.create(
      }
    // LDS 1.
    String altTypeUrl = "type.googleapis.com/grpc.test.AltStatefulFilter";
        createHcm(vhost, filterStateTestConfigs(STATEFUL_1, STATEFUL_2)));
      @Override
    when(serverCall.getAuthority()).thenReturn("foo.google.com");
        try {
    ServerCallHandler<Void, Void> mockNext = mock(ServerCallHandler.class);
    when(filter.buildServerInterceptor(f0, f0Override)).thenReturn(interceptor1);
    StatefulFilter.Provider statefulFilterProvider = new StatefulFilter.Provider();
    });
    when(mockServer.start()).thenThrow(new IOException("error1!"))
        NO_FILTER_OVERRIDES);
        any(SynchronizationContext.class));
        selectorManager.getSelectorToUpdateSelector().getRoutingConfigs().get(f0).get();
import static org.mockito.Mockito.never;
        Collections.singletonList(createVirtualHost("virtual-host-1")));
    assertThat(executor.forwardNanos(RETRY_DELAY_NANOS)).isEqualTo(1);
    FilterChain lds2ChainA = createFilterChain("chain_a",
import java.util.concurrent.TimeoutException;
        Bootstrapper.BootstrapInfo.builder()
    verify(mockServer, times(2)).start();
      public void run() {
    // creating new filter instances.
    verify(mockServer).start();
    final SettableFuture<Server> start = SettableFuture.create();
            new ArrayList<NamedFilterConfig>());
import org.junit.runner.RunWith;
    FilterChain f1 = createFilterChain("filter-chain-1", createRds("rds"));
    ConfigApplyingInterceptor interceptor = interceptorCaptor.getValue();
    }
        try {
    assertThat(selectorManager.getSelectorToUpdateSelector().getRoutingConfigs().size())
    String ldsResource = xdsClient.ldsResource.get(5, TimeUnit.SECONDS);
    StatefulFilter lds1ChainDefaultFilter2 = lds1Snapshot.get(3);
        eq(listenerResource),
    return filterStateTestVhost("stateful-vhost", NO_FILTER_OVERRIDES);
    });
        try {
    ArgumentCaptor<ConfigApplyingInterceptor> interceptorCaptor =
    FilterChain f0 = createFilterChain("filter-chain-0", hcm_virtual);
import java.util.Map;
      @Override
    HttpConnectionManager hcmVirtual = HttpConnectionManager.forVirtualHosts(
    Route route = Route.forAction(routeMatch, null,
        any(SynchronizationContext.class));
            .thenThrow(new IOException("error2!"))
            filterRegistry, executor.getScheduledExecutorService());
        Collections.singletonList(createVirtualHost("virtual-host-0")));
    when(mockServer.isTerminated()).thenReturn(true);
    assertThat(selectorManager.getSelectorToUpdateSelector().getRoutingConfigs().size())

  public void shutdown_afterResourceNotExist() throws Exception {
    verifyServerStarted(serverStart);

import org.junit.Rule;
            PathMatcher.fromPath(path, true),
        }

    assertThat(realConfig.interceptors()).isEqualTo(ImmutableMap.of());
  public void onChanged_listenerAddressMissingPort()
  @Test
      } catch (Exception e) {
        Attributes.newBuilder().set(ATTR_SERVER_ROUTING_CONFIG,
    verify(mockServer, times(2)).start();
        .isEqualTo(1);
    assertThat(realConfig.virtualHosts()).isEqualTo(
        ImmutableList.of(filterStateTestRoute(perRouteOverrides)),
    String ldsResource = xdsClient.ldsResource.get(5, TimeUnit.SECONDS);
    ImmutableList<StatefulFilter> lds2Snapshot = statefulFilterProvider.getAllInstances();
      }
  }
  }

      public void run() {
    // RDS 2: exactly the same as RDS 1.
    // LDS 4: Filter "STATEFUL_2" added back.
        }
    Executors.newSingleThreadExecutor().execute(new Runnable() {
          Metadata headers, ServerCallHandler<ReqT, RespT> next) {
            Collections.singletonList(createVirtualHost("virtual-host-1")));
      fail("should have thrown but not");

    final SettableFuture<Server> start = SettableFuture.create();
import org.junit.runners.JUnit4;
    final SettableFuture<Server> start = SettableFuture.create();
    assertThat(lds1Filter1).isNotSameInstanceAs(lds1Filter2);
    assertThat(ldsWatched).isEqualTo("grpc/server?udpa.resource.listening_address=0.0.0.0:1");
    Executors.newSingleThreadExecutor().execute(new Runnable() {
    ServerRoutingConfig realConfig =
  }
    FilterChain chainDefault = createFilterChain("chain_default",
          start.setException(ex);
    verify(listener).onServing();
        ImmutableMap.<String, FilterConfig>of());
      public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> call,
            PathMatcher.fromPath("/FooService/barMethod", true),
    when(serverCall.getMethodDescriptor()).thenReturn(createMethod("FooService/barMethod"));
          start.setException(ex);
        mock(TlsContextManager.class));
    // a new instance should be created.
        createMatchSrcIp("3fff:b::/32"));
    ImmutableList<StatefulFilter> rds3Snapshot = statefulFilterProvider.getAllInstances();
          start.setException(ex);

    // server shutdown after resourceDoesNotExist

    FilterChain chainA = createFilterChain("chain_a",
        }
  public void shutdown() throws Exception {
import io.grpc.testing.TestMethodDescriptors;
    Filter filter = mock(Filter.class);
    xdsClient.deliverRdsUpdate("rds",
    verify(listener, times(1)).onServing();
  public void error() throws Exception {
        matcherA);
import static org.mockito.Mockito.reset;
    assertThat(sslSupplier1.isShutdown()).isTrue();
  @SuppressWarnings("unchecked")
    // LDS 2: In chain B filter with name STATEFUL_1 is replaced STATEFUL_2.

          start.set(xdsServerWrapper.start());
    reset(listener);
    xdsClient.deliverRdsUpdate("rds",

    verify(mockBuilder, times(1)).build();
    });
      @Override
    }
            0L, Collections.singletonList(virtualHost), new ArrayList<NamedFilterConfig>());
      @Override
    when(filterProvider.isServerFilter()).thenReturn(true);
    ImmutableList<StatefulFilter> lds1Snapshot = statefulFilterProvider.getAllInstances();
        }

import io.grpc.ServerCallHandler;
    StatefulFilter chainDefaultFilter1 = lds1Snapshot.get(4);
            Collections.<HeaderMatcher>emptyList(), null);
    assertThat(realConfig.interceptors()).isEqualTo(ImmutableMap.of());
      assertThat(ex.getCause()).isInstanceOf(IOException.class);
            "virtual-host", Collections.singletonList("auth"), new ArrayList<Route>(),
    assertThat(realConfig.virtualHosts()).isEqualTo(
    try {
    assertThat(realConfig.interceptors()).isEqualTo(ImmutableMap.of());
    // xds update after start
        createHcm(vhost, filterStateTestConfigs(STATEFUL_1, STATEFUL_2)));
        .isSameInstanceAs(f2.sslContextProviderSupplier());
          start.set(xdsServerWrapper.start());
    StatefulFilter.Provider altStatefulFilterProvider = new StatefulFilter.Provider(altTypeUrl);
            "xdstp://xds.authority.com/envoy.config.listener.v3.Listener/grpc/server/%s")
    start.get(5000, TimeUnit.MILLISECONDS);
          xdsServerWrapper.start();
  @Test
    assertWithMessage("LDS 1: expected to create filter instances").that(lds1Snapshot).hasSize(2);
        try {
            Collections.singletonList(createVirtualHost("virtual-host-2")));
    return createHcmForRds(name, ImmutableList.of(config));
    xdsServerWrapper.awaitTermination();
    verify(next, never()).startCall(any(ServerCall.class), any(Metadata.class));
import com.google.common.collect.ImmutableList;
    return MethodDescriptor.<Void, Void>newBuilder()
  /**
    VirtualHost virtualHost  = VirtualHost.create(
        selectorManager, new FakeXdsClientPoolFactory(xdsClient),
  }
            mock(TlsContextManager.class));
        RouteMatch.withPathExactOnly("/grpc.test.HelloService/SayHello"), null, perRouteOverrides);
    assertThat(ldsResource).isEqualTo("grpc/server?udpa.resource.listening_address=10.1.2.3:1");

  @Test
    final SettableFuture<Server> start = SettableFuture.create();
        ImmutableMap.<String, FilterConfig>of());
    }
    SettableFuture<Server> serverStart = filterStateTestStartServer(filterRegistry);
      public void run() {

    assertThat(realConfig.virtualHosts()).isEmpty();
    VirtualHost virtualHost  = VirtualHost.create(
    Status notFoundStatus = Status.NOT_FOUND.withDescription("Resource r0 does not exist");

    assertThat(sslSupplier3.isShutdown()).isTrue();

          start.set(xdsServerWrapper.start());
    assertThat(xdsClient.isShutDown()).isTrue();
    assertThat(ldsWatched).isEqualTo("grpc/server?udpa.resource.listening_address=0.0.0.0:1");
    assertThat(realConfig.interceptors()).isEqualTo(ImmutableMap.of());
        ImmutableMap.of("filter-config-name-0", f0Override));
    // STATEFUL_2 in default chain not the same STATEFUL_1 in chain A
    xdsClient.deliverLdsUpdate(lds1ChainA, lds1ChainDefault);
    verify(xdsClient, timeout(5000)).watchXdsResource(
                "cluster", Collections.<Route.RouteAction.HashPolicy>emptyList(), null, null,
    xdsServerWrapper.shutdown();
        new RdsUpdate(Collections.singletonList(createVirtualHost("virtual-host-1")))));
        }
      @Override
  public void tearDown() {
      fail("Start should throw exception");
      public void run() {
        Collections.singletonList(createVirtualHost("virtual-host-2")));
    ServerCallHandler<Void, Void> mockNext = mock(ServerCallHandler.class);
    assertThat(lds2ChainAFilter2Alt).isNotSameInstanceAs(lds1ChainAFilter2);
        interceptorTrace.add(1);
  }
          start.set(xdsServerWrapper.start());
          start.set(xdsServerWrapper.start());
        }
    FilterChain chainA = createFilterChain("chain_a",
    HttpConnectionManager httpConnectionManager = HttpConnectionManager.forVirtualHosts(

    // LDS 1.
    verify(mockServer).start();
    });
        Arrays.asList(new NamedFilterConfig("filter-config-name-0", f0),
    xdsClient.deliverLdsUpdate(ImmutableList.of(lds1ChainA, lds1ChainB), null);
  }
        try {
        .that(lds1Filter2.isShutdown()).isTrue();
        Collections.singletonList(createVirtualHost("virtual-host-1")));
    verify(next, never()).startCall(any(ServerCall.class), any(Metadata.class));
            XdsServerTestHelper.RAW_BOOTSTRAP, filterRegistry);
    verify(mockServer, times(1)).shutdown();
        try {
        Collections.singletonList(createVirtualHost("virtual-host-0")));
    when(mockServer.isShutdown()).thenReturn(true);

            Collections.singletonList(createVirtualHost("virtual-host-1")));
    xdsClient.deliverLdsUpdate(Collections.singletonList(filterChain0), null);
    when(filter.buildServerInterceptor(f0, null)).thenReturn(interceptor0);

    assertThat(lds4Filter2.isShutdown()).isFalse();
            ImmutableMap.<String, FilterConfig>of());

    StatefulFilter lds2ChainADefault2Alt = lds2SnapshotAlt.get(1);
    assertThat(realConfig.virtualHosts()).isEqualTo(

        createRoutingConfig(
    assertThat(status.getDescription()).isEqualTo("Could not find xDS virtual host matching RPC");
                    ImmutableMap.<String, FilterConfig>of());
  }
        createHcm(vhostA, filterStateTestConfigs(STATEFUL_1, STATEFUL_2)),
    assertThat(start.get()).isSameInstanceAs(xdsServerWrapper);
    assertThat(ldsResource).isEqualTo("grpc/server?udpa.resource.listening_address=10.1.2.3:1");
      public void run() {
  public static void scheduleServerStart(
  public void testBootstrap_templateWithXdstp() throws Exception {
    }
import io.grpc.InsecureChannelCredentials;
    assertThat(selectorManager.getSelectorToUpdateSelector().getRoutingConfigs().size())
    assertThat(realConfig.virtualHosts()).isEqualTo(
        } catch (Exception ex) {
    realInterceptor.interceptCall(serverCall, new Metadata(), mockNext);
        }
    StatefulFilter.Provider statefulFilterProvider = new StatefulFilter.Provider();
            new AtomicReference<>(routingConfig)).build());
    assertThat(chainAFilter2.isShutdown()).isFalse();
    Filter.Provider filterProvider = mock(Filter.Provider.class);
    SslContextProviderSupplier sslSupplier1 = filterChain1.sslContextProviderSupplier();
    assertWithMessage("LDS 2: expected a distinct instance of filter %s for Chain B", STATEFUL_1)
        return next.startCall(call, headers);
@RunWith(JUnit4.class)
      }
        XdsServerTestHelper.RAW_BOOTSTRAP,
    ServerCall<Void, Void> serverCall = mock(ServerCall.class);
        return next.startCall(call, headers);
        createHcm(vhostB, filterStateTestConfigs(STATEFUL_1)),
import io.grpc.xds.internal.security.CommonTlsContextTestsUtil;
    assertThat(xdsServerWrapper.isShutdown()).isTrue();
        createHcmForRds(rdsName, filterStateTestConfigs(STATEFUL_2)));

    xdsClient.awaitRds(FakeXdsClient.DEFAULT_TIMEOUT);
    // LDS 2: resource not found.
    // Setup the server with filter containing StatefulFilter.Provider for two distict type URLs.
    SettableFuture<Server> serverStart = filterStateTestStartServer(filterRegistry);
    ServerRoutingConfig routingConfig =
  @Test
      @Override
import io.grpc.xds.VirtualHost.Route;
                "uri", InsecureChannelCredentials.create())))
    assertThat(lds1ChainAFilter2.isShutdown()).isTrue();
  }
        XdsServerTestHelper.RAW_BOOTSTRAP,
    // Filter names hasn't changed, so expecting no new StatefulFilter instances.
import java.util.concurrent.TimeUnit;
    HttpConnectionManager hcmVirtual = HttpConnectionManager.forVirtualHosts(
          start.set(xdsServerWrapper.start());
    xdsClient.deliverLdsUpdate(Collections.singletonList(f0), f1);
  @Test
        .node(EnvoyProtoData.Node.newBuilder().setId("id").build())
        } catch (Exception ex) {
   * Verifies that all filter instances of a filter chain are shutdown when said chain is removed.
import java.util.ArrayList;
    FilterChain chainB = createFilterChain("chain_b",
                    "virtual-host", Collections.singletonList("auth"), new ArrayList<Route>(),
    StatefulFilter lds1ChainAFilter2 = lds1Snapshot.get(1);
    final SettableFuture<Server> start = SettableFuture.create();
    when(filterProvider.typeUrls()).thenReturn(new String[]{"filter-type-url"});
    Bootstrapper.BootstrapInfo b = Bootstrapper.BootstrapInfo.builder()
      @Override
      @Override
    ImmutableList<StatefulFilter> lds4Snapshot = statefulFilterProvider.getAllInstances();
          start.setException(ex);
  @SuppressWarnings("unchecked")
import io.grpc.xds.Filter.NamedFilterConfig;
            selectorManager, new FakeXdsClientPoolFactory(xdsClient),
    // RDS 1.
    }
   * Verifies a special case where an existing filter is has a different typeUrl in a subsequent
        "Missing or broken xDS routing config: RDS config unavailable.");
    assertThat(realConfig.virtualHosts()).isEqualTo(
        try {
    assertThat(interceptorTrace).isEqualTo(Arrays.asList(1, 0));
    });
    Bootstrapper.BootstrapInfo b =
import io.grpc.xds.Filter.FilterConfig;
    assertWithMessage("LDS 2: Expected Filter instances to be reused across LDS updates")
    xdsClient.deliverLdsUpdateWithApiListener(0L, Arrays.asList(virtualHost));
    // Verify that filter with name STATEFUL_2 produced separate instances unique per filter chain.

      throws ExecutionException, InterruptedException, TimeoutException {
  public void onChanged_listenerAddressMismatch()
    verify(listener, times(4)).onNotServing(any(StatusException.class));
    assertWithMessage("LDS 2: expected new filter instances for type %s", altTypeUrl)
    FilterChain filterChain1 = createFilterChain("filter-chain-1", createRds("rds"));
    String ldsResource = xdsClient.ldsResource.get(5, TimeUnit.SECONDS);
    StatefulFilter lds1ChainBFilter2 = lds1Snapshot.get(2);

    when(filterProvider.typeUrls()).thenReturn(new String[]{"filter-type-url"});
            Collections.singletonList(createVirtualHost("virtual-host-0")));
    assertWithMessage("chainDefaultFilter1").that(chainDefaultFilter1.isShutdown()).isTrue();
      String name, ImmutableMap<String, FilterConfig> perRouteOverrides) {
    verify(mockNext).startCall(eq(serverCall), any(Metadata.class));
      fail("server should not start()");
    FilterChain filterChain3 = createFilterChain("filter-chain-2", createRds("rds"));
        try {
    ImmutableList<StatefulFilter> lds1Snapshot = statefulFilterProvider.getAllInstances();
          start.setException(ex);
    assertThat(lds1Filter1.isShutdown()).isFalse();
      public void run() {

    xdsClient.awaitRds(FakeXdsClient.DEFAULT_TIMEOUT);
      }
        .that(lds2Snapshot).isEqualTo(lds1Snapshot);
    final SettableFuture<Server> start = SettableFuture.create();
    when(mockServer.start()).thenThrow(new IOException("error!"));
            Collections.singletonList(createVirtualHost("virtual-host-1")));
      public void run() {
    interceptor.interceptCall(serverCall, new Metadata(), next);

import com.google.common.collect.ImmutableMap;
    verify(listener, times(4)).onNotServing(any(StatusException.class));
        createMatchSrcIp("3fff:a::/32"));
    start.get(5000, TimeUnit.MILLISECONDS);
    xdsServerWrapper.awaitTermination();
        selectorManager, new FakeXdsClientPoolFactory(xdsClient),
  }
      @Override
        any(ResourceWatcher.class),
        Collections.singletonList(createVirtualHost("virtual-host-0")));
    // Naming: lds<LDS#>Chain<name>Filter<name#>
    xdsClient.ldsWatcher.onResourceChanged(StatusOr.fromStatus(Status.INTERNAL));
            Collections.singletonList(createVirtualHost("virtual-host-1")));
    try {
          start.setException(ex);
import static org.mockito.ArgumentMatchers.any;
          start.setException(ex);
    when(filterProvider.typeUrls()).thenReturn(new String[]{"filter-type-url"});
        } catch (Exception ex) {
    });
  // End filter state tests.

    VirtualHost virtualHost = createVirtualHost("virtual-host-0");
    StatefulFilter lds1Filter2 = lds1Snapshot.get(1);
    Executors.newSingleThreadExecutor().execute(new Runnable() {
    verify(serverCall).close(statusCaptor.capture(), any(Metadata.class));
  }
    Status status = statusCaptor.getValue();

    } catch (TimeoutException ex) {
    verify(listener, times(1)).onNotServing(any(Throwable.class));
        any(ResourceWatcher.class),
    assertWithMessage("RDS 2: Expected Filter instances to be reused across RDS route updates")
    assertThat(selectorManager.getSelectorToUpdateSelector().getDefaultSslContextProviderSupplier())
    StatefulFilter lds1Filter1 = lds1Snapshot.get(0);
  @Test
    EnvoyServerProtoData.FilterChain filterChain = createFilterChain("filter-chain-0", hcmVirtual);
      assertThat(ex.getCause().getMessage()).isEqualTo("error!");
        try {


    EnvoyServerProtoData.FilterChain f4 = createFilterChain("filter-chain-4", createRds("r1"));
    // Test a normal chain and the default chain, as it's handled separately.
    assertThat(ldsResource).isEqualTo("grpc/server?udpa.resource.listening_address=10.1.2.3:1");
    assertWithMessage("chainBFilter1").that(chainBFilter1.isShutdown()).isTrue();
    FilterConfig f0 = mock(FilterConfig.class);
      public void run() {
    Executors.newSingleThreadExecutor().execute(new Runnable() {
    xdsClient.ldsResource.get(5, TimeUnit.SECONDS);
    StatefulFilter lds1Filter2 = lds1Snapshot.get(1);
    xdsClient.deliverRdsResourceNotFound(rdsName);
      serverStart.get(5, TimeUnit.SECONDS);
    assertThat(executor.numPendingTasks()).isEqualTo(1);
    EnvoyServerProtoData.FilterChain f1 = createFilterChain("filter-chain-1", createRds("r0"));
  @Test
      public void run() {
        } catch (Exception ex) {
            .build();
    assertThat(start.isDone()).isFalse();
    StatefulFilter lds1ChainDefaultFilter2 = lds1Snapshot.get(1);
        Collections.singletonList(createVirtualHost("virtual-host-1")));

    XdsClient xdsClient = mock(XdsClient.class);
        .get(filterChain).get()).isEqualTo(noopConfig);
  public void buildInterceptor_rds() throws Exception {
    realConfig = selectorManager.getSelectorToUpdateSelector().getRoutingConfigs()
    String ldsResource = xdsClient.ldsResource.get(5, TimeUnit.SECONDS);
    xdsClient.deliverLdsUpdate(listenerUpdate);
    // RDS 1: Standard vhost with a route.
  private static FilterChain createFilterChain(String name, HttpConnectionManager hcm) {

    assertWithMessage("LDS 1: expected to create filter instances").that(lds1Snapshot).hasSize(2);
    FilterChain lds3ChainDefault = createFilterChain("chain_default",
        XdsServerTestHelper.RAW_BOOTSTRAP, filterRegistry);
    return HttpConnectionManager.forVirtualHosts(0L, ImmutableList.of(vhost), filterConfigs);
      assertThat(ex.getCause().getMessage()).isEqualTo("error!");
    verify(mockBuilder).intercept(interceptorCaptor.capture());
        name,
      }
      VirtualHost vhost, List<NamedFilterConfig> filterConfigs) {
    try {
  @Mock
    xdsClient.ldsWatcher.onResourceChanged(StatusOr.fromStatus(notFoundStatus));
        .that(lds2SnapshotAlt).hasSize(2);
  private XdsServerWrapper xdsServerWrapper;
    // ChainA filters not shutdown (just in case).
      public void run() {

    assertThat(lds2ChainADefault2Alt).isNotSameInstanceAs(lds1ChainDefaultFilter2);
    // LDS 2: ChainB and ChainDefault are gone.
            ArgumentCaptor.forClass(ConfigApplyingInterceptor.class);
    StatefulFilter lds1ChainAFilter1 = lds1Snapshot.get(0);
  }
    StatefulFilter lds1ChainAFilter1 = lds1Snapshot.get(0);
    ImmutableList<NamedFilterConfig> configs = filterStateTestConfigs(STATEFUL_1, STATEFUL_2);
        } catch (Exception ex) {
    LdsUpdate listenerUpdate = LdsUpdate.forTcpListener(
    Executors.newSingleThreadExecutor().execute(new Runnable() {
    StatefulFilter lds3ChainDefaultFilter1 = lds3Snapshot.get(4);
      fail("Start should throw exception");
      public void run() {
            .build();
    xdsClient.awaitRds(FakeXdsClient.DEFAULT_TIMEOUT);
    assertThat(getSelectorRoutingConfigs()).hasSize(1);
        createHcm(vhost, filterStateTestConfigs(STATEFUL_1)));
    assertThat(selectorManager.getSelectorToUpdateSelector().getRoutingConfigs().size())
    verify(mockServer).shutdown();
    // LDS 3: Add default chain
    return HttpConnectionManager.forRdsName(0L, name, filterConfigs);

    assertThat(status.getCode()).isEqualTo(Status.UNAVAILABLE.getCode());
    ServerRoutingConfig realConfig =
  }
    StatefulFilter.Provider statefulFilterProvider = new StatefulFilter.Provider();
  @Mock
        VirtualHost.create(
    XdsClient xdsClient = mock(XdsClient.class);
  }
 * Unless required by applicable law or agreed to in writing, software

  }
    } catch (ExecutionException ex) {
    assertThat(xdsClient.isShutDown()).isTrue();
        VirtualHost.create(
    assertThat(selectorManager.getSelectorToUpdateSelector().getRoutingConfigs().size())
          start.set(xdsServerWrapper.start());
    verify(listener, never()).onServing();
    when(filterProvider.newInstance(any(String.class))).thenReturn(filter);
    assertWithMessage("LDS 1: expected to create filter instances").that(lds1Snapshot).hasSize(2);
    StatefulFilter lds1ChainAFilter1 = lds1Snapshot.get(0);

    ImmutableList<StatefulFilter> lds3Snapshot = statefulFilterProvider.getAllInstances();
        VirtualHost.create(
    ImmutableList<StatefulFilter> rds1Snapshot = statefulFilterProvider.getAllInstances();
    for (String name : names) {
    assertThat(realConfig.virtualHosts()).isEqualTo(hcmVirtual.virtualHosts());
import io.grpc.MethodDescriptor;

    final SettableFuture<Server> start = SettableFuture.create();
    xdsClient.ldsResource.get(5, TimeUnit.SECONDS);
    EnvoyServerProtoData.FilterChain filterChain = EnvoyServerProtoData.FilterChain.create(
      }
        ImmutableList.of(CidrRange.create(ip, subnetMask)),
    verifyServerStarted(serverStart);
    Executors.newSingleThreadExecutor().execute(new Runnable() {
        ImmutableList.of(),

        matcherB);
  private static VirtualHost filterStateTestVhost() {
            ImmutableMap.<String, FilterConfig>of());
    assertThat(xdsServerWrapper.awaitTermination(5, TimeUnit.SECONDS)).isTrue();

    ServerCall<Void, Void> serverCall = mock(ServerCall.class);
import java.util.Arrays;
      }
  private ImmutableList<VirtualHost> getSelectorVhosts(FilterChain fc) {
    when(serverCall.getAttributes()).thenReturn(
    final SettableFuture<Server> start = SettableFuture.create();
    assertThat(getSelectorVhosts(fc1)).containsExactly(vhost1);
    xdsClient.deliverLdsUpdate(Collections.singletonList(filterChain3), null);
  public void filterState_shutdown_onServerShutdown() {
          start.set(xdsServerWrapper.start());
  @Test
    xdsServerWrapper.shutdown();
    verify(listener, timeout(10000)).onNotServing(any());

    verify(listener, timeout(5000)).onServing();
    assertWithMessage("RDS 1: Expected Filter instances to be reused across RDS route updates")
    assertThat(interceptorTrace).isEqualTo(Arrays.asList(1, 0));
    final SettableFuture<Server> start = SettableFuture.create();
    });
      }
    // Verify the shutdown state.
import org.mockito.junit.MockitoRule;
  @SuppressWarnings("unchecked")
    assertWithMessage("LDS 1: expected to create filter instances").that(lds1Snapshot).hasSize(2);
    assertThat(realConfig.virtualHosts()).isEqualTo(
        createRoutingConfig("/FooService/barMethod", "foo.google.com");
    final ServerCall.Listener<Void> listener = new ServerCall.Listener<Void>() {};
    assertWithMessage("LDS 3: Expected %s to be shut down", lds1Filter2)
        Arrays.asList(new NamedFilterConfig("filter-config-name-0", f0),
      }
    ServerRoutingConfig routingConfig =
      fail("server should not start() successfully.");

    verify(serverCall).close(statusCaptor.capture(), any(Metadata.class));
    // Confirm two new distict instances of STATEFUL_2 were created.
  private void verifyServerStarted(SettableFuture<Server> serverStart) {
    verify(listener, times(1)).onServing();
    RouteMatch routeMatch =
    // Naming: lds<LDS#>Chain<name>Filter<name#>
        XdsServerTestHelper.RAW_BOOTSTRAP,
    verify(mockServer).start();
    // Verify the shutdown state.
      start.get(5000, TimeUnit.MILLISECONDS);
                }
    LdsUpdate listenerUpdate = LdsUpdate.forTcpListener(
    verify(mockServer, never()).start();
    assertThat(xdsClient.isShutDown()).isTrue();
    xdsClient.ldsResource.get(5, TimeUnit.SECONDS);

    Executors.newSingleThreadExecutor().execute(new Runnable() {
        .get(filterChain2).get();
        createHcm(vhost, filterStateTestConfigs(STATEFUL_1)));
    assertThat(statefulFilterProvider.getAllInstances()).isEqualTo(lds1Snapshot);
    Status notFoundStatus = Status.NOT_FOUND.withDescription("Resource not found: " + ldsResource);
        new NamedFilterConfig(ROUTER_FILTER_INSTANCE_NAME, RouterFilter.ROUTER_CONFIG)
            Route.RouteAction.forCluster(
            "foo.google.com",
  }
    realConfig = selectorManager.getSelectorToUpdateSelector().getRoutingConfigs()
    FilterChain lds2ChainDefault = createFilterChain("chain_default", createHcm(vhost, lds2Confgs));
          start.setException(ex);
    FilterChain lds1ChainB = createFilterChain("chain_b",

        filterRegistry, executor.getScheduledExecutorService());
            VirtualHost.create(
        selectorManager.getSelectorToUpdateSelector().getRoutingConfigs().get(f0).get();
    assertThat(lds1ChainAFilter2.isShutdown()).isFalse();
    return FilterChainMatch.create(

 * You may obtain a copy of the License at

    assertThat(status.getDescription()).isEqualTo("Invalid xDS route action for matching "
        .getRoutingConfigs().get(filterChain).get().interceptors().get(route);
    Executors.newSingleThreadExecutor().execute(new Runnable() {
    return filterStateTestVhost(name, NO_FILTER_OVERRIDES);
        Bootstrapper.BootstrapInfo.builder()
        createHcm(vhost, filterStateTestConfigs(STATEFUL_2)));
    assertThat(start.isDone()).isFalse(); //shall we set initialStatus when shutdown?
    realConfig = selectorManager.getSelectorToUpdateSelector().getRoutingConfigs().get(f0).get();
          start.set(xdsServerWrapper.start());
            "virtual-host", Collections.singletonList("auth"), new ArrayList<Route>(),
    String[] srcParts = srcCidr.split("/", 2);
      }
    return FilterRegistry.newRegistry().register(statefulFilterProvider, ROUTER_FILTER_PROVIDER);
    final SettableFuture<Server> start = SettableFuture.create();

      }
      @Override
        try {
          start.set(xdsServerWrapper.start());
    ServerCallHandler<Void, Void> next = mock(ServerCallHandler.class);
      start.get(START_WAIT_AFTER_LISTENER_MILLIS, TimeUnit.MILLISECONDS);


import io.grpc.xds.client.XdsClient.ResourceWatcher;
  /**
    String ldsWatched = xdsClient.ldsResource.get(5, TimeUnit.SECONDS);
    Executors.newSingleThreadExecutor().execute(() -> {

        matcherA);
          Metadata headers, ServerCallHandler<ReqT, RespT> next) {
        createHcm(vhostA, filterStateTestConfigs(STATEFUL_1, STATEFUL_2)),
    // Confirm correct STATEFUL_2 has been shut down.
    realConfig = selectorManager.getSelectorToUpdateSelector().getDefaultRoutingConfig().get();
    realConfig = selectorManager.getSelectorToUpdateSelector().getDefaultRoutingConfig().get();
    assertThat(realInterceptor).isNotNull();
    when(filterProvider.newInstance(any(String.class))).thenReturn(filter);

import io.grpc.xds.StatefulFilter.Config;
        } catch (Exception ex) {
      verify(mockServer).start();
    xdsClient.setExpectedRdsCount(3);
    Status notFoundStatus = Status.NOT_FOUND.withDescription("Resource not found: " + ldsResource);
    xdsServerWrapper = new XdsServerWrapper("[::FFFF:129.144.52.38]:80", mockBuilder, listener,
    ConfigApplyingInterceptor interceptor = interceptorCaptor.getValue();
        }
    Filter.Provider filterProvider = mock(Filter.Provider.class);
            XdsServerTestHelper.RAW_BOOTSTRAP,
    verify(listener, times(1)).onNotServing(any(StatusException.class));
    assertThat(status.getDescription()).isEqualTo("Could not find xDS route matching RPC");
  }
    StatefulFilter chainAFilter1 = lds1Snapshot.get(0);
    // Verify shutdown.
      String path, String domain, Route.RouteAction action) {
            Collections.singletonList(createVirtualHost("virtual-host-1")));
public class XdsServerWrapperTest {
import io.grpc.xds.client.Bootstrapper;

        0L, Collections.singletonList(virtualHost), new ArrayList<NamedFilterConfig>());
    xdsClient.ldsResource.get(5, TimeUnit.SECONDS);

          start.setException(ex);


          Metadata headers, ServerCallHandler<ReqT, RespT> next) {
    FilterChain f0 = createFilterChain("filter-chain-0", createRds("rds"));
    ServerCall<Void, Void> serverCall = mock(ServerCall.class);
    StatefulFilter chainAFilter2 = lds1Snapshot.get(1);
        ImmutableList.of(),
    when(serverCall.getAttributes()).thenReturn(
      public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> call,
      }
  }
    } catch (InterruptedException | ExecutionException | TimeoutException e) {
    final SettableFuture<Server> start = SettableFuture.create();

    assertThat(ldsWatched).isEqualTo("grpc/server?udpa.resource.listening_address=0.0.0.0:1");
    SettableFuture<Server> serverStart = filterStateTestStartServer(filterRegistry);
          start.setException(ex);
    assertThat(realConfig.virtualHosts()).isEqualTo(
    interceptor.interceptCall(serverCall, new Metadata(), next);
    // No changes in the snapshot of normal stateful filters.
    assertThat(xdsServerWrapper.isTerminated()).isTrue();
        ImmutableMap.<String, FilterConfig>of());
    verify(listener, timeout(10000)).onNotServing(any());
  private ServerRoutingConfig getSelectorRoutingConfig(FilterChain fc) {
    StatefulFilter lds2ChainBFilter1 = lds2Snapshot.get(3);
    StatefulFilter chainDefaultFilter2 = lds1Snapshot.get(5);
import static org.mockito.Mockito.timeout;
  @SuppressWarnings("unchecked")
      @Override

    assertThat(lds1ChainDefaultFilter2.isShutdown()).isTrue();
import io.grpc.StatusOr;
  public void discoverState_rds_onError_and_resourceNotExist() throws Exception {
    EnvoyServerProtoData.FilterChain f3 = createFilterChain("filter-chain-3", createRds("r2"));
    filterRegistry.register(filterProvider);
        }

    assertThat(lds4Filter2).isNotSameInstanceAs(lds1Filter2);

  public void filterState_shutdown_onLdsNotFound() {

    verify(mockServer).start();
      @Override
  @Test
  }
        .isEqualTo(1);
        .that(lds3Snapshot).hasSize(6);
      @Override
      }
    verify(listener, times(2)).onNotServing(any(StatusException.class));
    interceptor.interceptCall(serverCall, new Metadata(), next);
    assertThat(selectorManager.getSelectorToUpdateSelector().getRoutingConfigs().size())
        .isEqualTo(1);
import java.io.IOException;
    Executors.newSingleThreadExecutor().execute(new Runnable() {
    assertThat(interceptorTrace).isEqualTo(Arrays.asList(0, 0));
    verify(mockServer, times(4)).shutdown();
    assertThat(sslSupplier2.isShutdown()).isTrue();


    Executors.newSingleThreadExecutor().execute(new Runnable() {
  private static VirtualHost filterStateTestVhost(
  public void filterState_specialCase_sameNameDifferentTypeUrl() {
    verify(mockBuilder, times(1)).build();
    verify(mockNext).startCall(eq(serverCall), any(Metadata.class));

            Collections.<HeaderMatcher>emptyList(), null);
    assertThat(realConfig.interceptors()).isEqualTo(ImmutableMap.of());
      @Override
    Executors.newSingleThreadExecutor().execute(new Runnable() {
    StatefulFilter.Provider statefulFilterProvider = new StatefulFilter.Provider();
    when(mockServer.start()).thenThrow(new IOException("error!"))
    ConfigApplyingInterceptor interceptor = interceptorCaptor.getValue();
    FilterChainMatch matcherA = createMatchSrcIp("3fff:a::/32");
    assertThat(ldsWatched).isEqualTo("grpc/server?udpa.resource.listening_address=0.0.0.0:1");
      @Override
    FilterChain lds1ChainA = createFilterChain("chain_a", createHcm(vhost, lds1Confgs));
    xdsClient.rdsWatchers.get("r0").onResourceChanged(StatusOr.fromStatus(notFoundStatus));
  public void interceptor_invalidRouteAction() throws Exception {
    } catch (ExecutionException ex) {
    assertThat(status.getCode()).isEqualTo(Status.UNAVAILABLE.getCode());
    verify(listener, times(3)).onNotServing(any(StatusException.class));
    // no op
        ArgumentCaptor.forClass(ConfigApplyingInterceptor.class);
      assertThat(ex.getCause()).isInstanceOf(IOException.class);
    HttpConnectionManager hcm_virtual = HttpConnectionManager.forVirtualHosts(
  }
    xdsClient.deliverLdsUpdate(Arrays.asList(f0, f1), null);
        eq("grpc/server?udpa.resource.listening_address=[::FFFF:129.144.52.38]:80"),
    verify(listener).onServing();
      try {
      }

    ServerInterceptor interceptor1 = new ServerInterceptor() {
    assertThat(realConfig.virtualHosts()).isEqualTo(
        XdsServerTestHelper.RAW_BOOTSTRAP,
          start.setException(ex);
    XdsListenerResource listenerResource = XdsListenerResource.getInstance();
    verify(listener, timeout(5000)).onNotServing(any());
    });
    xdsServerWrapper.shutdown();
    assertThat(realConfig.interceptors()).isEqualTo(ImmutableMap.of());
      throw new AssertionError("serverStart future failed to resolve within the timeout", e);
        }
    FilterChain lds1FilterChain = createFilterChain("chain_0",
    return serverStart;
      throws ExecutionException, InterruptedException, TimeoutException {
    xdsClient.deliverLdsUpdate(Collections.singletonList(filterChain), null);
    StatefulFilter lds3ChainDefaultFilter2 = lds3Snapshot.get(5);
        VirtualHost.create(
      assertThat(ex.getCause()).isInstanceOf(IOException.class);

    assertThat(xdsClient.rdsWatchers.get("rds")).isNull();
    XdsListenerResource listenerResource = XdsListenerResource.getInstance();
        "v1", Collections.singletonList("foo.google.com"), Arrays.asList(route),

    xdsClient.ldsWatcher.onResourceChanged(StatusOr.fromStatus(notFoundStatus));
        Attributes.newBuilder()
import io.grpc.xds.FilterChainMatchingProtocolNegotiators.FilterChainMatchingHandler.FilterChainSelector;
import static com.google.common.truth.Truth.assertThat;
    xdsClient.deliverRdsUpdate("rds",
    xdsServerWrapper = new XdsServerWrapper("10.1.2.3:1", mockBuilder, listener,

    ImmutableList.Builder<NamedFilterConfig> result = ImmutableList.builder();
        }

            .setType(MethodDescriptor.MethodType.UNKNOWN)
            ImmutableMap.<String, FilterConfig>of());
        .isEqualTo("grpc/server?udpa.resource.listening_address=0.0.0.0:1");
          start.setException(ex);

    assertThat(lds3ChainDefaultFilter1).isNotSameInstanceAs(lds2ChainBFilter1);
    final List<Integer> interceptorTrace = new ArrayList<>();


    verifyServerStarted(serverStart);
  @Test
    });
    ));
    verify(serverCall).close(statusCaptor.capture(), any(Metadata.class));
    assertThat(selectorManager.getSelectorToUpdateSelector().getRoutingConfigs()
      }
        matcherA);
    );
    assertWithMessage("LDS 3: Expected two new distinct filter instances for default chain")
    xdsClient.deliverLdsUpdate(ImmutableList.of(lds2ChainA, lds2ChainB), null);
    assertThat(lds1Filter1).isNotSameInstanceAs(lds1Filter2);
    TlsContextManager tlsContextManager = mock(TlsContextManager.class);
    // LDS 1.
    Status status = statusCaptor.getValue();

    VirtualHost vhost3 = filterStateTestVhost(vhost1.name(), ImmutableMap.of(
      }
    // Vhosts won't change too.
    verify(mockServer).start();
    xdsClient.awaitRds(FakeXdsClient.DEFAULT_TIMEOUT);
    verify(mockServer, times(5)).shutdown();
    } catch (ExecutionException ex) {
    // Shutdown.
    xdsServerWrapper.shutdown();
        STATEFUL_1, new Config("RDS3")
        EnvoyServerProtoData.ConnectionSourceType.ANY,
    Executors.newSingleThreadExecutor().execute(new Runnable() {
    VirtualHost virtualHost  = VirtualHost.create(
    // Again, no new StatefulFilter instances should be created.
    verify(next).startCall(eq(serverCall), any(Metadata.class));
    xdsClient.ldsResource.get(5, TimeUnit.SECONDS);
    verify(listener, timeout(10000)).onNotServing(any());
  @Test

            "filter-chain-foo", createMatch(), httpConnectionManager, createTls(),
    ImmutableList<StatefulFilter> lds1Snapshot = statefulFilterProvider.getAllInstances();
            .set(ATTR_SERVER_ROUTING_CONFIG, new AtomicReference<>(routingConfig)).build());

        RouteMatch.create(
    assertWithMessage("chainBFilter2").that(chainBFilter2.isShutdown()).isTrue();

    });

    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
import org.mockito.junit.MockitoJUnit;
        .isEqualTo(2);
    ServerRoutingConfig realConfig = ServerRoutingConfig.create(
    FilterConfig f0 = mock(FilterConfig.class);
    assertThat(f1.sslContextProviderSupplier().isShutdown()).isTrue();
        createRoutingConfig("/FooService/barMethod", "foo.google.com");
    return createRoutingConfig(path, domain, null);
    assertWithMessage("LDS 1: expected to create filter instances").that(lds1Snapshot).hasSize(6);
    assertThat(start.isDone()).isFalse();
    xdsClient.deliverLdsUpdate(Arrays.asList(f0, f2), f3);
    EnvoyServerProtoData.FilterChain f0 = createFilterChain("filter-chain-0", createRds("r0"));

    Executors.newSingleThreadExecutor().execute(new Runnable() {
      public void run() {
          start.set(xdsServerWrapper.start());
    verify(mockServer).shutdown();
              .isEqualTo(Status.UNAVAILABLE.getCode());
    xdsClient.deliverLdsUpdate(Collections.singletonList(filterChain1), null);
    assertThat(lds1Filter1.idx).isEqualTo(0);
        createHcm(filterStateTestVhost("stateful_vhost_b"), configs),
import com.google.common.util.concurrent.SettableFuture;
        } catch (Exception ex) {
        "filter-chain-foo", createMatch(), httpConnectionManager, createTls(),
  public void onChanged_listenerIsNull()
    realConfig = selectorManager.getSelectorToUpdateSelector().getRoutingConfigs().get(f1).get();
    verify(mockBuilder).intercept(interceptorCaptor.capture());
    verify(mockNext, times(2)).startCall(eq(serverCall), any(Metadata.class));

      @Override
    saveRdsWatcher.onResourceChanged(StatusOr.fromValue(
    assertThat(lds2ChainBFilter1).isNotSameInstanceAs(lds1ChainAFilter1);
      }
    }
  private static ServerRoutingConfig createRoutingConfig(String path, String domain) {

    });
    Route route = Route.forAction(routeMatch, null,
    when(f0.typeUrl()).thenReturn("filter-type-url");
        try {
import io.grpc.xds.internal.security.SslContextProviderSupplier;
    xdsClient.deliverLdsUpdate(Arrays.asList(f0, f1), f2);
      }
   * Verifies that filter instances are NOT shutdown on RDS_RESOURCE_NAME not found.
      start.get(5000, TimeUnit.MILLISECONDS);
        try {
        .execute(
    xdsClient.deliverLdsUpdate(ImmutableList.of(lds2ChainA, lds2ChainB), lds3ChainDefault);
    EnvoyServerProtoData.FilterChain filterChain = EnvoyServerProtoData.FilterChain.create(
      public void run() {
                .set(ATTR_SERVER_ROUTING_CONFIG, new AtomicReference<>(routingConfig)).build());
    assertWithMessage("LDS 4: Expected a new filter instance for %s", STATEFUL_2)
    VirtualHost vhost = filterStateTestVhost();
   */
    realConfig = selectorManager.getSelectorToUpdateSelector().getRoutingConfigs().get(f2).get();

        createHcm(vhost, filterStateTestConfigs(STATEFUL_1, STATEFUL_2)));
  private FakeXdsClient xdsClient = new FakeXdsClient();
        selectorManager.getSelectorToUpdateSelector().getRoutingConfigs().get(f1).get();
   *
    when(filter.buildServerInterceptor(f0, f0Override)).thenReturn(interceptor1);
  public void interceptor_failingRouterConfig() throws Exception {
      @Override

    VirtualHost virtualHost =
    // Neither should any subsequent RDS updates.
    Route route = Route.forAction(routeMatch, null,
import io.grpc.xds.EnvoyServerProtoData.FilterChainMatch;

    xdsClient.deliverLdsUpdate(Collections.singletonList(filterChain), null);
    xdsClient.deliverLdsUpdate(Arrays.asList(f0, f1), null);
    });
          start.setException(ex);
    LdsUpdate listenerUpdate = LdsUpdate.forTcpListener(
    when(filterProvider.typeUrls()).thenReturn(new String[]{"filter-type-url"});
          Metadata headers, ServerCallHandler<ReqT, RespT> next) {
        .that(rds3Snapshot).isEqualTo(lds1Snapshot);
            + "%5B::FFFF:129.144.52.38%5D:80"),
    final SettableFuture<Server> start = SettableFuture.create();
      }
    assertThat(realConfig.virtualHosts()).isEmpty();

        }
    assertThat(lds1Filter2.idx).isEqualTo(1);
        }
import java.util.Collections;

import io.grpc.ServerBuilder;
        0L, Collections.singletonList(virtualHost), new ArrayList<NamedFilterConfig>());
        createHcmForRds(rdsName, filterStateTestConfigs(STATEFUL_1, STATEFUL_2)));
  public void testBootstrap() throws Exception {
    };

    ResourceWatcher<RdsUpdate> saveRdsWatcher = xdsClient.rdsWatchers.get("rds");
    // Filter "STATEFUL_2" should be treated as any other new filter name in an LDS update:
            Collections.singletonList(createVirtualHost("virtual-host-1")));
    // Two new filter instances is created by altStatefulFilterProvider for chainA and chainDefault.
    // LDS 3: Filter "STATEFUL_2" removed.
          // ignore
          start.setException(ex);
    // Naming: lds<LDS#>Chain<name>Filter<name#>
    return FilterChain.create(name, filterChainMatch, hcm, createTls(), tlsContextManager);
            });
    // LDS 1.
    FilterRegistry filterRegistry = filterStateTestFilterRegistry(statefulFilterProvider);
    when(xdsClient.getBootstrapInfo()).thenReturn(b);
  private XdsServingStatusListener listener;
      public void run() {
  }
            0L, Collections.singletonList(virtualHost), new ArrayList<NamedFilterConfig>());
    assertThat(lds1ChainAFilter1.isShutdown()).isFalse();
    assertThat(xdsClient.rdsWatchers).isEmpty();
        return next.startCall(call, headers);
    when(mockServer.awaitTermination(anyLong(), any(TimeUnit.class))).thenReturn(true);
        0L, Collections.singletonList(virtualHost), new ArrayList<NamedFilterConfig>());

  }
    };
    xdsClient.awaitRds(FakeXdsClient.DEFAULT_TIMEOUT);
    assertThat(status.getCode()).isEqualTo(Status.UNAVAILABLE.getCode());
      }

    verify(listener, times(3)).onNotServing(any(StatusException.class));

import io.grpc.xds.client.XdsClient;
        new NamedFilterConfig(ROUTER_FILTER_INSTANCE_NAME, RouterFilter.ROUTER_CONFIG);
    xdsClient.deliverLdsUpdate(lds2ChainA, lds2ChainDefault);
        } catch (Exception ex) {
        }
        } catch (Exception ex) {
    when(mockServer.isShutdown()).thenReturn(false);
    start.get(5000, TimeUnit.MILLISECONDS);
        .isSameInstanceAs(FilterChainSelector.NO_FILTER_CHAIN);
    // Naming: lds<LDS#>Chain<name>Filter<name#>
    when(mockBuilder.build()).thenReturn(mockServer);
  public void testBootstrap_noTemplate() throws Exception {
    // LDS 2: filter configs with the same names.
    HttpConnectionManager httpConnectionManager = HttpConnectionManager.forVirtualHosts(
            "/FooService/barMethod",
        }
            "filter-chain-foo", createMatch(), httpConnectionManager, createTls(),
        .get(filterChain1).get();
    when(filterProvider.typeUrls()).thenReturn(new String[]{"filter-type-url"});
        }
    assertThat(lds1ChainAFilter1.isShutdown()).isTrue();
            "virtual-host", Collections.singletonList("auth"), new ArrayList<Route>(),
  }
    verify(listener, times(2)).onNotServing(any(StatusException.class));
    ServerCall<Void, Void> serverCall = mock(ServerCall.class);
                    ImmutableMap.<String, FilterConfig>of());
    assertThat(realConfig.interceptors()).isEqualTo(ImmutableMap.of());
    verify(mockServer, times(4)).start();
    // LDS 1.
    assertThat(realInterceptor).isNotNull();
    xdsClient.ldsResource.get(5, TimeUnit.SECONDS);
  public final MockitoRule mocks = MockitoJUnit.rule();
      assertThat(ex).hasCauseThat().isInstanceOf(IOException.class);
      @Override
    FilterChain lds2ChainA = createFilterChain("chain_a", createHcm(vhost, lds2Confgs));


import org.junit.After;
    InetAddress ip = InetAddresses.forString(srcParts[0]);
    verify(mockBuilder, times(1)).build();
        ImmutableList.of(),

      }
   *   1. The old filter instance must be shutdown.
    assertThat(realConfig.interceptors()).isEqualTo(ImmutableMap.of());
package io.grpc.xds;
  /**
        Collections.<String, FilterConfig>emptyMap());
        .serverListenerResourceNameTemplate(
  static EnvoyServerProtoData.DownstreamTlsContext createTls() {
    FilterChain lds1ChainA = createFilterChain("chain_a",
    // Server didn't start, but filter instances should have already been created.
    EnvoyServerProtoData.FilterChain filterChain = EnvoyServerProtoData.FilterChain.create(
    VirtualHost virtualHost =
  /**
import io.grpc.xds.XdsRouteConfigureResource.RdsUpdate;
        } catch (Exception ex) {
        .isEqualTo(1);
    VirtualHost vhost1 = filterStateTestVhost();
    });
          start.setException(ex);
    xdsClient.deliverRdsUpdate("r0",
  public void filterState_survivesRds() throws Exception {
    xdsServerWrapper.awaitTermination(1, TimeUnit.SECONDS);
    assertThat(selectorManager.getSelectorToUpdateSelector().getRoutingConfigs().size())
import io.grpc.Metadata;
        } catch (Exception ex) {
        selectorManager, new FakeXdsClientPoolFactory(xdsClient),
  @SuppressWarnings("unchecked")
    Bootstrapper.BootstrapInfo b =
              public void run() {
    verify(mockBuilder).intercept(interceptorCaptor.capture());
    } catch (IOException e) {
    // that this is accounted for when we're tracking active filters per unique FilterChain.
        serverStart.setException(e);
        new NamedFilterConfig(STATEFUL_1, new StatefulFilter.Config(STATEFUL_1)),

    SslContextProviderSupplier sslSupplier2 = filterChain2.sslContextProviderSupplier();
    ImmutableList<StatefulFilter> lds2Snapshot = statefulFilterProvider.getAllInstances();
    // re-deliver lds resource
    }
                  start.set(xdsServerWrapper.start());
  }
    assertThat(selectorManager.getSelectorToUpdateSelector().getRoutingConfigs().size())

  public void setup() {
            ImmutableMap.<String, FilterConfig>of());
      Throwable cause = ex.getCause().getCause();
   */
      ImmutableList.<VirtualHost>of(), ImmutableMap.<Route, ServerInterceptor>of());
    when(mockServer.isTerminated()).thenReturn(true);
  private static FilterChainMatch createMatchSrcIp(String srcCidr) {
    StatefulFilter chainBFilter1 = lds1Snapshot.get(2);
        interceptorTrace.add(0);
import io.grpc.xds.XdsServerTestHelper.FakeXdsClient;
    xdsServerWrapper = new XdsServerWrapper("10.1.2.3:1", mockBuilder, listener,
    ImmutableList<StatefulFilter> lds2Snapshot = statefulFilterProvider.getAllInstances();
    assertThat(realConfig.interceptors()).isEqualTo(ImmutableMap.of());
  }


        try {
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
  private static ImmutableList<NamedFilterConfig> filterStateTestConfigs(String... names) {
import java.net.InetAddress;
  // Begin filter state tests.
        return next.startCall(call, headers);
        Collections.singletonList(createVirtualHost("virtual-host-2")));
    Executors.newSingleThreadExecutor().execute(new Runnable() {
    Executors.newSingleThreadExecutor().execute(new Runnable() {
  // Readability: makes it simpler to distinguish resource parameters.

        "filter-chain-foo", createMatch(), httpConnectionManager, createTls(),
   */
        ImmutableList.of(),
        }

  @Test
  @Test
    assertThat(realConfig.virtualHosts()).isEqualTo(
    StatefulFilter.Provider statefulFilterProvider = new StatefulFilter.Provider();
import io.grpc.ServerInterceptor;
        .get(filterChain3).get();
  public void discoverState_restart_afterResourceNotExist() throws Exception {
              @Override
    final SettableFuture<Server> start = SettableFuture.create();
    xdsServerWrapper = new XdsServerWrapper("0.0.0.0:1", mockBuilder, listener,
    verify(listener, timeout(10000)).onNotServing(any());
    virtualHost  = VirtualHost.create(
    assertThat(selectorManager.getSelectorToUpdateSelector().getRoutingConfigs().size())
  }
    xdsClient.deliverRdsUpdate("r1",
    xdsServerWrapper.shutdownNow();

    StatefulFilter.Provider statefulFilterProvider = new StatefulFilter.Provider();
    EnvoyServerProtoData.FilterChain filterChain = createFilterChain("filter-chain-0", rdsHcm);
    xdsClient.awaitRds(FakeXdsClient.DEFAULT_TIMEOUT);
        .isSameInstanceAs(FilterChainSelector.NO_FILTER_CHAIN);
            ImmutableMap.<String, FilterConfig>of())),
 * Licensed under the Apache License, Version 2.0 (the "License");
    StatefulFilter lds1ChainAFilter2 = lds1Snapshot.get(1);
        Collections.singletonList(createVirtualHost("virtual-host-1")));
    ImmutableList<StatefulFilter> lds3Snapshot = statefulFilterProvider.getAllInstances();
  }
    String ldsWatched = xdsClient.ldsResource.get(5, TimeUnit.SECONDS);
  public void onChanged_listenerAddressPortMismatch()
        "v1", Collections.singletonList(domain),
  }
  public void filterState_shutdown_noShutdownOnRdsNotFound() throws Exception {
import io.grpc.xds.EnvoyServerProtoData.Listener;
          start.setException(ex);
import java.util.concurrent.Executors;
      String name, List<NamedFilterConfig> filterConfigs) {
    assertThat(xdsClient.ldsResource).isNull();
    StatefulFilter lds1ChainAFilter1 = lds1Snapshot.get(0);
    assertThat(xdsServerWrapper.awaitTermination(5, TimeUnit.SECONDS)).isTrue();
      public void run() {
    EnvoyServerProtoData.FilterChain f5 = createFilterChain("filter-chain-4", createRds("r1"));
    realConfig = selectorManager.getSelectorToUpdateSelector().getRoutingConfigs().get(f1).get();
    }
            new AtomicReference<>(ServerRoutingConfig.FAILING_ROUTING_CONFIG)).build());
    xdsClient.ldsWatcher.onAmbientError(Status.DEADLINE_EXCEEDED);
    xdsClient.deliverRdsUpdate("rds",
        Collections.singletonList(createVirtualHost("virtual-host-0")));

    SettableFuture<Server> serverStart = filterStateTestStartServer(filterRegistry);
import static org.mockito.Mockito.times;
            Collections.singletonList(createVirtualHost("virtual-host-1")));
    FilterConfig f0Override = mock(FilterConfig.class);
    ServerInterceptor realInterceptor = selectorManager.getSelectorToUpdateSelector()
    // Standard basic route for filterState tests.
    interceptorTrace.clear();
    });
    Executors.newSingleThreadExecutor().execute(new Runnable() {
          start.setException(ex);
            .build();
            0L, Collections.singletonList(virtualHost), new ArrayList<NamedFilterConfig>());
      // expect to block here.
    assertThat(getSelectorVhosts(fc1)).containsExactly(vhost1);
    start.get(5000, TimeUnit.MILLISECONDS);


        }
    xdsClient.deliverLdsUpdate(lds2FilterChain, null);
      @Override
          start.setException(ex);
    verify(listener, times(1)).onServing();
        } catch (IOException ex) {
        } catch (Exception ex) {
   * <p>Expectations:
    realConfig = selectorManager.getSelectorToUpdateSelector().getRoutingConfigs()
        Collections.singletonList(createVirtualHost("virtual-host-1")));
    ImmutableList<StatefulFilter> lds1Snapshot = statefulFilterProvider.getAllInstances();
    xdsClient.deliverLdsUpdate(Collections.singletonList(f0), f1);
    when(f0.typeUrl()).thenReturn("filter-type-url");
          start.set(xdsServerWrapper.start());
      @Override

    VirtualHost virtualHost =

      @Override

        createHcm(vhost, filterStateTestConfigs(STATEFUL_2)));
import io.grpc.xds.XdsServerBuilder.XdsServingStatusListener;
        createHcm(vhostA, filterStateTestConfigs(STATEFUL_1, STATEFUL_2)),
            new NamedFilterConfig("filter-config-name-1", f0)));
import io.grpc.xds.XdsListenerResource.LdsUpdate;
        "");
    );
          start.set(xdsServerWrapper.start());
    when(filterProvider.isServerFilter()).thenReturn(true);
    Executors.newSingleThreadExecutor()
    StatefulFilter chainBFilter2 = lds1Snapshot.get(3);
    ServerCallHandler<Void, Void> next = mock(ServerCallHandler.class);
    filterRegistry.register(filterProvider);

    verify(listener, never()).onServing();
    ArgumentCaptor<ConfigApplyingInterceptor> interceptorCaptor =
  }
    Executors.newSingleThreadExecutor().execute(new Runnable() {
    verifyServerStarted(serverStart);
import static io.grpc.xds.XdsServerWrapper.RETRY_DELAY_NANOS;

        Attributes.newBuilder().set(ATTR_SERVER_ROUTING_CONFIG,
      throw new AssertionError("mockServer.start() shouldn't throw", e);
    assertThat(interceptorTrace).isEqualTo(Arrays.asList(0));
            .thenReturn(mockServer);
    assertThat(xdsServerWrapper.isShutdown()).isTrue();
    final SettableFuture<Server> start = SettableFuture.create();
    xdsClient.awaitRds(FakeXdsClient.DEFAULT_TIMEOUT);
    xdsClient.rdsWatchers.get("r0").onAmbientError(Status.CANCELLED);
    // Test a normal chain and the default chain, as it's handled separately.
    // Verify the instance of STATEFUL_2 of the old type are shutdown.
    verify(mockServer).start();
    // Test a normal chain and the default chain, as it's handled separately.

        createHcm(filterStateTestVhost("stateful_vhost_default"), configs),
    xdsClient.deliverLdsUpdate(lds1FilterChain, null);
    String ldsResource = xdsClient.ldsResource.get(5, TimeUnit.SECONDS);

        matcherB);
    // RDS 2: RDS_RESOURCE_NAME not found.
    // ChainB and ChainDefault filters shutdown.
 *     http://www.apache.org/licenses/LICENSE-2.0
    assertThat(lds4Filter2.idx).isEqualTo(2);
    FilterRegistry filterRegistry = filterStateTestFilterRegistry(statefulFilterProvider);
        } catch (Exception ex) {

    assertThat(xdsClient.ldsResource).isNull();
          start.set(xdsServerWrapper.start());
  private ServerRoutingConfig noopConfig = ServerRoutingConfig.create(
    xdsClient.deliverRdsUpdate("r0",
            0L, Collections.singletonList(createVirtualHost("virtual-host-0")),
        selectorManager.getSelectorToUpdateSelector().getRoutingConfigs().get(filterChain1).get();
    assertThat(xdsServerWrapper.awaitTermination(5, TimeUnit.SECONDS)).isTrue();

        mock(TlsContextManager.class));
    xdsClient.deliverLdsUpdate(Collections.singletonList(filterChain), null);
  }
      }
      }
        ImmutableList.of(virtualHost), ImmutableMap.of(route, interceptor0));
    assertThat(realConfig.interceptors()).isEqualTo(ImmutableMap.of());
        Collections.singletonList(createVirtualHost("virtual-host-1")));
  @Test
    SslContextProviderSupplier sslSupplier = filterChain.sslContextProviderSupplier();
        0,

    // serving after not serving
        try {
    });
        } catch (Exception ex) {
    verifyServerStarted(serverStart);
        eq("xdstp://xds.authority.com/envoy.config.listener.v3.Listener/grpc/server/"
      assertThat(start.isDone()).isFalse();
    assertThat(getSelectorRoutingConfigs()).hasSize(1);
    start.get(5000, TimeUnit.MILLISECONDS);
    xdsClient.awaitRds(FakeXdsClient.DEFAULT_TIMEOUT);
    EnvoyServerProtoData.FilterChain f1 = createFilterChain("filter-chain-1", createRds("r0"));
    ServerCallHandler<Void, Void> next = mock(ServerCallHandler.class);
    verify(mockBuilder, times(2)).build();
        createHcm(filterStateTestVhost("stateful_vhost_a"), configs),
            Collections.<HeaderMatcher>emptyList(), null);
      start.get(5, TimeUnit.SECONDS);
    assertThat(selectorManager.getSelectorToUpdateSelector()).isNull();
    };

    ServerCall<Void, Void> serverCall = mock(ServerCall.class);
  @Test
        RouteMatch.create(
import org.mockito.ArgumentCaptor;
            .servers(Arrays.asList(
        .that(rds1Snapshot).isEqualTo(lds1Snapshot);
        createHcm(vhostB, filterStateTestConfigs(STATEFUL_2)),
    realInterceptor = selectorManager.getSelectorToUpdateSelector().getRoutingConfigs()
    xdsClient.rdsWatchers.get("r0").onResourceChanged(StatusOr.fromStatus(notFoundStatus));
    assertThat(lds3ChainDefaultFilter2).isNotSameInstanceAs(lds1ChainAFilter2);
            new NamedFilterConfig("filter-config-name-1", f0)));
    ServerRoutingConfig realConfig =
    String ldsResource = xdsClient.ldsResource.get(5, TimeUnit.SECONDS);
import io.grpc.Server;
    ImmutableList<NamedFilterConfig> lds1Confgs = filterStateTestConfigs(STATEFUL_1, STATEFUL_2);
import io.grpc.StatusException;
      // expect to block here.
    verify(mockServer).start();
    realConfig = selectorManager.getSelectorToUpdateSelector().getRoutingConfigs().get(f1).get();
    Status notFoundStatus = Status.NOT_FOUND.withDescription("Resource r0 does not exist");
          start.set(xdsServerWrapper.start());
        .that(lds2Snapshot).hasSize(4);
    verify(listener, times(1)).onServing();
          start.setException(ex);
    ServerInterceptor realInterceptor = selectorManager.getSelectorToUpdateSelector()
    xdsServerWrapper.shutdownNow();
    xdsClient.deliverRdsUpdate(rdsName, vhost1);
    assertWithMessage("LDS 1: expected to create filter instances").that(lds1Snapshot).hasSize(4);
  private static HttpConnectionManager createRds(String name) {
    xdsServerWrapper = new XdsServerWrapper("[::FFFF:129.144.52.38]:80", mockBuilder, listener,
      public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> call,
  }
 * Copyright 2021 The gRPC Authors
    } catch (ExecutionException ex) {
            Attributes.newBuilder()
    when(serverCall.getAttributes()).thenReturn(
  private FakeClock executor = new FakeClock();
    final ServerCall.Listener<Void> listener = new ServerCall.Listener<Void>() {};
  @Test
    xdsServerWrapper.shutdown();
        Listener.create("listener", "20.3.4.5:",
    xdsClient.deliverLdsUpdate(listenerUpdate);
    verify(listener, never()).onServing();
 *

    when(serverCall.getAuthority()).thenReturn("foo.google.com");

    realConfig = selectorManager.getSelectorToUpdateSelector().getRoutingConfigs().get(f1).get();
      assertThat(start.isDone()).isFalse();
        RouteMatch.create(
    xdsClient.deliverLdsUpdate(Collections.singletonList(filterChain), null);
  public void shutdown_inflight() throws Exception {
import org.junit.Before;
    SslContextProviderSupplier sslSupplier3 = filterChain3.sslContextProviderSupplier();
    SettableFuture<Server> serverStart = filterStateTestStartServer(filterRegistry);
            name, Collections.singletonList("auth"), new ArrayList<Route>(),
    FilterChain chainA = createFilterChain("chain_a",
    verifyBootstrapFail(b);
            Collections.singletonList(createVirtualHost("virtual-host-0")));
    Status status = statusCaptor.getValue();
      }
import io.grpc.xds.XdsServerTestHelper.FakeXdsClientPoolFactory;
      assertThat(ex.getCause()).isInstanceOf(IOException.class);
    xdsClient.deliverLdsUpdate(chainA, null);
import io.grpc.xds.EnvoyServerProtoData.FilterChain;
  public void initialStartIoException() throws Exception {
    assertThat(lds2ChainAFilter2Alt.isShutdown()).isFalse();
    realConfig = selectorManager.getSelectorToUpdateSelector().getDefaultRoutingConfig().get();

      public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> call,
    verify(mockBuilder, times(1)).build();
    assertWithMessage("chainDefaultFilter2").that(chainDefaultFilter2.isShutdown()).isTrue();
  @SuppressWarnings("unchecked")
    xdsClient.deliverRdsUpdate("r1",

    VirtualHost vhost = filterStateTestVhost();
    xdsClient.deliverRdsUpdate("rds",
    assertThat(realConfig.virtualHosts()).isEqualTo(
    HttpConnectionManager rdsHcm = HttpConnectionManager.forRdsName(0L, "r0",
  /**
            .serverListenerResourceNameTemplate("grpc/server?udpa.resource.listening_address=%s")
        Attributes.newBuilder().set(ATTR_SERVER_ROUTING_CONFIG,
  private SettableFuture<Server> filterStateTestStartServer(FilterRegistry filterRegistry) {
  private static MethodDescriptor<Void, Void> createMethod(String path) {
    EnvoyServerProtoData.FilterChain f2 = createFilterChain("filter-chain-2", createRds("r1"));
    return FilterChainMatch.create(
    assertThat(lds2ChainAFilter2Alt).isNotSameInstanceAs(lds2ChainADefault2Alt);

    ServerCallHandler<Void, Void> next = mock(ServerCallHandler.class);
    // cancel retry
  @After
    filterRegistry.register(filterProvider);

                false));
    // LDS 2: Filter STATEFUL_2 present, but with a different typeUrl: altTypeUrl.
  @Test
    return CommonTlsContextTestsUtil.buildTestInternalDownstreamTlsContext("CERT1", "VA1");
    assertThat(sslSupplier0.isShutdown()).isFalse();
    realConfig = selectorManager.getSelectorToUpdateSelector().getRoutingConfigs().get(f5).get();
  private static HttpConnectionManager createHcmForRds(
    }
    assertThat(realConfig.interceptors()).isEqualTo(ImmutableMap.of());

    verifyServerStarted(serverStart);

    });
        "");
  private ServerBuilder<?> mockBuilder;
import static org.mockito.Mockito.verify;
      throws ExecutionException, InterruptedException, TimeoutException {
    verify(mockServer, never()).start();
      public void run() {
    assertThat(realConfig.virtualHosts()).isEqualTo(
  private static FilterChain createFilterChain(
        ImmutableMap.<String, FilterConfig>of());
    SettableFuture<Server> serverStart = filterStateTestStartServer(filterRegistry);
  @Test
import io.grpc.xds.client.EnvoyProtoData;
        eq(listenerResource),
    xdsClient.ldsResource.get(5, TimeUnit.SECONDS);

    Executors.newSingleThreadExecutor().execute(new Runnable() {
        try {
    assertThat(selectorManager.getSelectorToUpdateSelector()).isNull();
  }
  private Map<FilterChain, AtomicReference<ServerRoutingConfig>> getSelectorRoutingConfigs() {

        }
    verify(next, never()).startCall(any(ServerCall.class), any(Metadata.class));
        ArgumentCaptor.forClass(ConfigApplyingInterceptor.class);
    assertThat(lds1ChainAFilter1.isShutdown()).isFalse();
  @Test

    });
        Listener.create("listener", "10.1.2.3:2",
    FilterChain lds3FilterChain = createFilterChain("chain_0",


    StatefulFilter lds1ChainDefaultFilter2 = lds1Snapshot.get(1);
    assertThat(selectorManager.getSelectorToUpdateSelector())
    // Server didn't start, but filter instances should have already been created.
    ImmutableList<StatefulFilter> lds1Snapshot = statefulFilterProvider.getAllInstances();
  }
        }
    assertThat(realConfig.interceptors()).isEqualTo(ImmutableMap.of());
  @Test
    verify(serverCall).close(statusCaptor.capture(), any(Metadata.class));
    // Verify shutdown.

        } catch (Exception ex) {
    verify(listener, times(1)).onNotServing(any(IOException.class));
    final SettableFuture<Server> start = SettableFuture.create();
    verify(mockBuilder, times(1)).build();
            ImmutableList.copyOf(Collections.singletonList(filterChain)), null, Protocol.TCP));
  }
      public void run() {
  }
    ImmutableList<StatefulFilter> lds1Snapshot = statefulFilterProvider.getAllInstances();
        } catch (Exception ex) {
    FilterChain chainDefault = createFilterChain("chain_default",
        ImmutableList.of("stateful.test.example.com"),
    verify(listener).onServing();
    assertThat(xdsServerWrapper.isTerminated()).isTrue();
  public void discoverState_oneRdsToMultipleFilterChain() throws Exception {
        .isEqualTo(1);
            Collections.singletonList(createVirtualHost("virtual-host-1")));
                    "virtual-host", Collections.singletonList("auth"), new ArrayList<Route>(),

    ImmutableList<StatefulFilter> lds1Snapshot = statefulFilterProvider.getAllInstances();
      public void run() {
    when(serverCall.getAuthority()).thenReturn("foo.google.com");
    verify(mockBuilder, times(1)).build();
    ArgumentCaptor<ConfigApplyingInterceptor> interceptorCaptor =
    xdsClient.deliverRdsUpdate(rdsName, vhost1);
    FilterChainMatch matcherB = createMatchSrcIp("3fff:b::/32");
      String name, HttpConnectionManager hcm, FilterChainMatch filterChainMatch) {
  @Before
    assertThat(executor.numPendingTasks()).isEqualTo(0);

            Collections.singletonList(createVirtualHost("virtual-host-2")));
    xdsClient.deliverLdsUpdate(chainA, chainDefault);
    final List<Integer> interceptorTrace = new ArrayList<>();

        ImmutableList.of(),

    assertThat(f1.sslContextProviderSupplier().isShutdown()).isTrue();
                try {
    // STATEFUL_1 in default chain not the same STATEFUL_1 in chain A or B
    };
      @Override
    xdsServerWrapper = new XdsServerWrapper("0.0.0.0:1", mockBuilder, listener,
    xdsServerWrapper.awaitTermination();
  @SuppressWarnings("unchecked")
    xdsClient.ldsWatcher.onResourceChanged(StatusOr.fromStatus(notFoundStatus));
    filterRegistry.register(filterProvider);
    HttpConnectionManager httpConnectionManager = HttpConnectionManager.forVirtualHosts(
  private static VirtualHost createVirtualHost(String name) {
        XdsServerTestHelper.RAW_BOOTSTRAP, filterRegistry);
    SslContextProviderSupplier sslSupplier0 = filterChain0.sslContextProviderSupplier();
    FilterRegistry filterRegistry = filterStateTestFilterRegistry(statefulFilterProvider);
    ServerInterceptor interceptor0 = new ServerInterceptor() {
    EnvoyServerProtoData.FilterChain f2 = createFilterChain("filter-chain-2", createRds("r0"));
        "v1", Collections.singletonList("foo.google.com"), Arrays.asList(route),
  }
        }
    return getSelectorRoutingConfigs().get(fc).get();
    assertThat(realConfig.interceptors()).isEqualTo(ImmutableMap.of());
        selectorManager.getSelectorToUpdateSelector().getRoutingConfigs().get(filterChain).get();
  private FilterChainSelectorManager selectorManager = new FilterChainSelectorManager();
    EnvoyServerProtoData.FilterChain f3 = createFilterChain("filter-chain-3", createRds("r0"));

        return next.startCall(call, headers);
  private static final int START_WAIT_AFTER_LISTENER_MILLIS = 100;
    FilterRegistry filterRegistry = filterStateTestFilterRegistry(statefulFilterProvider);
    assertThat(lds1ChainBFilter2.isShutdown()).isTrue();
        .build();
    VirtualHost virtualHost = createVirtualHost("virtual-host-0");
    xdsClient.deliverLdsUpdate(Collections.singletonList(filterChain2), null);
    xdsClient.deliverLdsUpdate(Collections.singletonList(filterChain), null);
    final List<Integer> interceptorTrace = new ArrayList<>();
  public void buildInterceptor_inline() throws Exception {
    Filter.Provider filterProvider = mock(Filter.Provider.class);
    // not serving after serving
    xdsServerWrapper = new XdsServerWrapper("10.1.2.3:1", mockBuilder, listener,
    reset(mockServer);
import static org.junit.Assert.fail;


    xdsServerWrapper.awaitTermination();
   */
        mock(TlsContextManager.class));
import io.grpc.xds.XdsServerWrapper.ServerRoutingConfig;
import org.junit.Test;
    verify(mockBuilder, times(1)).build();
    String ldsResource = xdsClient.ldsResource.get(5, TimeUnit.SECONDS);
  }
    ConfigApplyingInterceptor interceptor = interceptorCaptor.getValue();
          start.set(xdsServerWrapper.start());
    });
            new AtomicReference<>(realConfig)).build());
    assertWithMessage("LDS 3: Expected Filter instances to be reused across LDS updates")
    when(xdsClient.getBootstrapInfo()).thenReturn(b);
    start.get(5000, TimeUnit.MILLISECONDS);

    assertThat(executor.getPendingTasks().size()).isEqualTo(0);
  public void filterState_uniquePerFilterChain() {
        createHcmForRds(rdsName, filterStateTestConfigs(STATEFUL_1)));
    verify(listener, never()).onServing();
    final SettableFuture<Server> start = SettableFuture.create();
          xdsServerWrapper.start();
    // Initial RDS update should not generate Filter instances.
    assertThat(realConfig.interceptors()).isEqualTo(ImmutableMap.of());
    xdsClient.rdsWatchers.get("r0").onResourceChanged(StatusOr.fromStatus(Status.CANCELLED));
    assertThat(realConfig.interceptors()).isEqualTo(ImmutableMap.of());
    try {
      @Override
    });
import io.grpc.internal.FakeClock;
    try {
 * See the License for the specific language governing permissions and
    ServerCall<Void, Void> serverCall = mock(ServerCall.class);
        .isEqualTo(1);
  }
  public void shutdownNow_startThreadShouldNotLeak() throws Exception {
    NamedFilterConfig config =
          start.setException(ex);
            Collections.singletonList(createVirtualHost("virtual-host-1")));
    String ldsWatched = xdsClient.ldsResource.get(5, TimeUnit.SECONDS);
        Collections.singletonList(createVirtualHost("virtual-host-1")));

  private static final String STATEFUL_2 = "stateful_2";
    assertThat(lds1ChainAFilter2).isNotSameInstanceAs(lds1ChainBFilter2);
      @Override
    Executors.newSingleThreadExecutor().execute(new Runnable() {
      @Override
    xdsClient.deliverLdsResourceNotFound();
    xdsClient.awaitRds(FakeXdsClient.DEFAULT_TIMEOUT);
  @Test
    return ServerRoutingConfig.create(ImmutableList.<VirtualHost>of(virtualHost),
 */
  public void discoverState_rds() throws Exception {
      public void run() {
    xdsClient.deliverRdsUpdate("r2",
        interceptorTrace.add(0);
import io.grpc.Status;
        .isEqualTo(2);
        createHcm(vhost, filterStateTestConfigs(STATEFUL_1)));
    realInterceptor.interceptCall(serverCall, new Metadata(), mockNext);
            ImmutableList.copyOf(Collections.singletonList(filterChain)), null, Protocol.TCP));
    verify(mockServer, times(2)).start();
   */

    EnvoyServerProtoData.FilterChain filterChain = EnvoyServerProtoData.FilterChain.create(

    HttpConnectionManager httpConnectionManager = HttpConnectionManager.forVirtualHosts(
      @Override
        } catch (Exception ex) {
    final SettableFuture<Server> start = SettableFuture.create();
        try {
        .isEqualTo(1);
    assertThat(ldsResource).isEqualTo("grpc/server?udpa.resource.listening_address=10.1.2.3:1");
        new NamedFilterConfig(STATEFUL_2, new StatefulFilter.Config(STATEFUL_2, altTypeUrl)),
    FilterRegistry filterRegistry = FilterRegistry.newRegistry()
   *   2. A new filter instance must be created for the new filter with different typeUrl.
    final SettableFuture<Server> start = SettableFuture.create();
    assertThat(realInterceptor).isNotNull();
    return Route.forAction(
        .register(statefulFilterProvider, altStatefulFilterProvider, ROUTER_FILTER_PROVIDER);
      }
            PathMatcher.fromPath("/FooService/barMethod", true),
  private static VirtualHost filterStateTestVhost(String name) {
            "virtual-host", Collections.singletonList("auth"), new ArrayList<Route>(),
    assertThat(ldsWatched).isEqualTo("grpc/server?udpa.resource.listening_address=0.0.0.0:1");
            .thenReturn(mockServer);
    xdsClient.ldsResource.get(5, TimeUnit.SECONDS);
      throws ExecutionException, InterruptedException, TimeoutException {
    when(filterProvider.isServerFilter()).thenReturn(true);
    start.get(5000, TimeUnit.MILLISECONDS);
    VirtualHost vhost = filterStateTestVhost();
          Metadata headers, ServerCallHandler<ReqT, RespT> next) {
    verify(mockServer, times(3)).shutdown(); // This is the 3rd shutdown in the test.
    when(filter.buildServerInterceptor(f0, null)).thenReturn(interceptor0);
          start.setException(ex);
    String ldsWatched = xdsClient.ldsResource.get(5, TimeUnit.SECONDS);
    verify(listener).onServing();
          start.set(xdsServerWrapper.start());
  }
      start.get(5000, TimeUnit.MILLISECONDS);
            VirtualHost.create(
        ImmutableList.of(),
    verify(mockServer, times(1)).start();
        Listener.create("listener", "20.3.4.5:1",
    FilterRegistry filterRegistry = filterStateTestFilterRegistry(statefulFilterProvider);
        interceptorTrace.add(1);
        selectorManager, new FakeXdsClientPoolFactory(xdsClient),
    FilterChain filterChain = createFilterChain("filter-chain-1", createRds("rds"));
import java.util.List;
            .setRequestMarshaller(TestMethodDescriptors.voidMarshaller())
            .node(EnvoyProtoData.Node.newBuilder().setId("id").build())
    xdsClient.deliverLdsUpdate(ImmutableList.of(chainA, chainB), chainDefault);
      start.get(5000, TimeUnit.MILLISECONDS);
  @SuppressWarnings("unchecked")
          // ignore

        filterRegistry, executor.getScheduledExecutorService());
    verify(listener, never()).onServing();
    assertThat(xdsServerWrapper.isTerminated()).isTrue();
    assertThat(realConfig.virtualHosts()).isEqualTo(
      }
    xdsClient.deliverRdsUpdate("rds",
        0,

  /**
    verify(mockBuilder).intercept(interceptorCaptor.capture());
/*
  static FilterChainMatch createMatch() {
import static org.mockito.Mockito.mock;
    StatefulFilter lds1ChainAFilter1 = lds1Snapshot.get(0);
    verify(mockServer, never()).start();

  @Test
    ServerCall<Void, Void> serverCall = mock(ServerCall.class);
        } catch (Exception ex) {
import static org.mockito.Mockito.when;
    assertThat(sslSupplier0.isShutdown()).isTrue();
        .isEqualTo(2);
    interceptor.interceptCall(serverCall, new Metadata(), next);
import io.grpc.Attributes;
    when(mockServer.isShutdown()).thenReturn(true);
    assertThat(lds2Snapshot).isEqualTo(lds1Snapshot);
      assertThat(ex).hasCauseThat().hasMessageThat().isEqualTo("server is forcefully shut down");
    when(serverCall.getAuthority()).thenReturn("not-match.google.com");
  }
    assertWithMessage("LDS 1: expected to create filter instances").that(lds1Snapshot).hasSize(2);
    Filter.Provider filterProvider = mock(Filter.Provider.class);
    String rdsName = "rds.example.com";
    try {
    assertThat(realConfig.interceptors()).isEmpty();
    String ldsWatched = xdsClient.ldsResource.get(5, TimeUnit.SECONDS);
    verify(next, never()).startCall(any(ServerCall.class), any(Metadata.class));
    verify(mockServer).shutdown();
            Collections.<HeaderMatcher>emptyList(), null);
    VirtualHost virtualHost  = VirtualHost.create(
  }
    FilterChain fc1 = createFilterChain("fc1",
  }
    // Default filter chain is an exception from the uniqueness rule, and we need to make sure
        .that(rds2Snapshot).isEqualTo(lds1Snapshot);
            ArgumentCaptor.forClass(ConfigApplyingInterceptor.class);
    assertThat(f0.sslContextProviderSupplier().isShutdown()).isTrue();
      public void run() {
            ImmutableList.copyOf(Collections.singletonList(filterChain)), null, Protocol.TCP));
        "v1", Collections.singletonList("foo.google.com"), Arrays.asList(route),
        ImmutableList.of(),
            new ArrayList<NamedFilterConfig>());
    });
    xdsClient.deliverLdsUpdate(listenerUpdate);
    assertThat(lds1ChainDefaultFilter2.isShutdown()).isTrue();
            0L, Collections.singletonList(virtualHost), new ArrayList<NamedFilterConfig>());
  @Test
  }
    xdsClient.ldsWatcher.onResourceChanged(StatusOr.fromStatus(notFoundStatus));
    ServerRoutingConfig realConfig =
 * you may not use this file except in compliance with the License.
    assertThat(xdsServerWrapper.isShutdown()).isTrue();
    assertThat(sslSupplier1.isShutdown()).isFalse();
      start.get(START_WAIT_AFTER_LISTENER_MILLIS, TimeUnit.MILLISECONDS);
    // LDS 1.
import io.grpc.xds.VirtualHost.Route.RouteMatch.PathMatcher;
    VirtualHost vhostB = filterStateTestVhost("stateful_vhost_b");
  @Mock
    return getSelectorRoutingConfig(fc).virtualHosts();
    assertThat(ldsWatched).isEqualTo("grpc/server?udpa.resource.listening_address=0.0.0.0:1");
        createMatchSrcIp("3fff:defa::/32"));
  private void verifyBootstrapFail(Bootstrapper.BootstrapInfo b) throws Exception {
    assertThat(statefulFilterProvider.getAllInstances()).isEqualTo(lds1Snapshot);
    FilterChain lds1ChainDefault = createFilterChain("chain_default", createHcm(vhost, lds1Confgs));
          start.set(xdsServerWrapper.start());
    assertThat(getSelectorRoutingConfigs()).hasSize(1);
      }
    verify(mockServer, never()).start();
      public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> call,
      public void run() {
      fail("Start should throw exception");
    verify(mockServer, times(1)).shutdown();
    when(mockNext.startCall(any(ServerCall.class), any(Metadata.class))).thenReturn(listener);
    final SettableFuture<Server> start = SettableFuture.create();
    ImmutableList<StatefulFilter> lds2SnapshotAlt = altStatefulFilterProvider.getAllInstances();
        selectorManager, new FakeXdsClientPoolFactory(xdsClient),
    try {
    });

    };
        try {
    final SettableFuture<Server> start = SettableFuture.create();
    VirtualHost vhostA = filterStateTestVhost("stateful_vhost_a");
 * distributed under the License is distributed on an "AS IS" BASIS,
    ArgumentCaptor<ConfigApplyingInterceptor> interceptorCaptor =
    RouteMatch routeMatch =
    when(mockServer.isTerminated()).thenReturn(true);
import static org.mockito.ArgumentMatchers.eq;
    assertThat(f0.sslContextProviderSupplier().isShutdown()).isTrue();
      public void run() {
    xdsClient.awaitRds(FakeXdsClient.DEFAULT_TIMEOUT);
    // LDS 1.
    EnvoyServerProtoData.FilterChain f1 = createFilterChain("filter-chain-1", createRds("r0"));
    xdsClient.deliverRdsUpdate("r0",
    when(filterProvider.isServerFilter()).thenReturn(true);
    xdsClient.deliverRdsUpdate("rds",

    result.add(new NamedFilterConfig(ROUTER_FILTER_INSTANCE_NAME, RouterFilter.ROUTER_CONFIG));
import io.grpc.SynchronizationContext;
   * Verifies that all filter instances are shutdown (closed) on LDS ResourceWatcher shutdown.
    // Test a normal chain and the default chain, as it's handled separately.
    assertThat(selectorManager.getSelectorToUpdateSelector().getRoutingConfigs().size())
    xdsClient.deliverLdsUpdate(chainA, chainDefault);
        }
    when(mockNext.startCall(any(ServerCall.class), any(Metadata.class))).thenReturn(listener);
    return VirtualHost.create(
    VirtualHost virtualHost =
    assertThat(lds3ChainDefaultFilter1).isNotSameInstanceAs(lds1ChainAFilter1);
    VirtualHost virtualHost =

    ServerInterceptor interceptor1 = new ServerInterceptor() {
    assertThat(xdsClient.isShutDown()).isTrue();
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
    xdsClient.deliverLdsUpdate(Arrays.asList(f5, f3), f4);
    xdsServerWrapper = new XdsServerWrapper("0.0.0.0:1", mockBuilder, listener,
    assertThat(executor.getPendingTasks().size()).isEqualTo(1);
          start.set(xdsServerWrapper.start());
    interceptor.interceptCall(serverCall, new Metadata(), next);
        "v1", Collections.singletonList("foo.google.com"), Arrays.asList(route),
    SettableFuture<Server> serverStart = filterStateTestStartServer(filterRegistry);
        filterRegistry, executor.getScheduledExecutorService());
    ServerRoutingConfig routingConfig =
        try {
  }
        try {
        } catch (IOException ex) {
    ConfigApplyingInterceptor interceptor = interceptorCaptor.getValue();
        }
    Executors.newSingleThreadExecutor().execute(new Runnable() {
  @Test
    });
    xdsServerWrapper.shutdown();
    assertThat(xdsClient.ldsResource.get(5, TimeUnit.SECONDS))
    // Verify the new instances of STATEFUL_2 and the old instances of STATEFUL_1 are running.
    Executors.newSingleThreadExecutor().execute(new Runnable() {

    final SettableFuture<Server> start = SettableFuture.create();
 *
    FilterConfig f0Override = mock(FilterConfig.class);
        .that(lds4Snapshot).hasSize(3);

  }
        } catch (Exception ex) {
  public void filterState_survivesLds() {
  }

        + "route: only Route.non_forwarding_action should be allowed.");
    verify(mockServer, times(1)).start();
            0L, Collections.singletonList(createVirtualHost("virtual-host-0")),
    assertThat(status.getCode()).isEqualTo(Status.UNAVAILABLE.getCode());
        .isEqualTo(f3.sslContextProviderSupplier());
import io.grpc.xds.EnvoyServerProtoData.CidrRange;

    final SettableFuture<Server> start = SettableFuture.create();
    assertThat(getSelectorVhosts(fc1)).containsExactly(vhost3);
import io.grpc.xds.internal.Matchers.HeaderMatcher;
import static com.google.common.truth.Truth.assertWithMessage;
        0L, Collections.singletonList(virtualHost),
  }
    SettableFuture<Server> serverStart = SettableFuture.create();
        "filter-chain-foo", createMatch(), httpConnectionManager, createTls(),
          start.setException(ex);
  @Test
  @Test
    assertThat(status.getDescription()).isEqualTo(
      result.add(new NamedFilterConfig(name, new StatefulFilter.Config(name)));
    assertThat(selectorManager.getSelectorToUpdateSelector().getDefaultSslContextProviderSupplier())
        ImmutableMap.<Route, ServerInterceptor>of()
        Collections.singletonList(createVirtualHost("virtual-host-1")));
    verify(mockBuilder).intercept(interceptorCaptor.capture());
  private Server mockServer;
    final SettableFuture<Server> start = SettableFuture.create();

        XdsServerTestHelper.RAW_BOOTSTRAP, filterRegistry);
  }
import org.mockito.Mock;
import io.envoyproxy.envoy.config.core.v3.SocketAddress.Protocol;
    assertThat(sslSupplier1.isShutdown()).isFalse();
    } catch (ExecutionException ex) {
  @Test
    Integer subnetMask = Integer.valueOf(srcParts[1], 10);
      @Override
    verify(mockBuilder, times(3)).build();
  private static final ImmutableMap<String, FilterConfig> NO_FILTER_OVERRIDES = ImmutableMap.of();
    SettableFuture<Server> serverStart = filterStateTestStartServer(filterRegistry);
  @Test
    FilterChain chainA = createFilterChain("chain_a",
    verify(listener, never()).onNotServing(any(Throwable.class));
        try {
    xdsClient.deliverLdsUpdate(Collections.singletonList(filterChain), null);
    Status status = statusCaptor.getValue();
        try {
    verify(mockServer, never()).start();
    ServerInterceptor interceptor0 = new ServerInterceptor() {
    xdsServerWrapper.shutdown();
      fail("Start should throw exception");
        selectorManager, new FakeXdsClientPoolFactory(xdsClient),
    });
    StatefulFilter lds4Filter2 = lds4Snapshot.get(2);
    verify(mockServer, times(3)).start();
    HttpConnectionManager hcmVirtual = HttpConnectionManager.forVirtualHosts(
    Executors.newSingleThreadExecutor().execute(new Runnable() {
        filterRegistry, executor.getScheduledExecutorService());
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
            Bootstrapper.ServerInfo.create(
    when(serverCall.getAttributes()).thenReturn(
    verify(listener, timeout(5000)).onNotServing(any());
    when(mockServer.start()).thenThrow(new IOException("error!"));
    HttpConnectionManager hcmVirtual = HttpConnectionManager.forVirtualHosts(
    when(mockServer.isShutdown()).thenReturn(false);
    return createFilterChain(name, hcm, createMatch());
    FilterChain lds2ChainB = createFilterChain("chain_b",
    xdsClient.deliverRdsUpdate("r0", Collections.singletonList(virtualHost));
    xdsClient.ldsWatcher.onResourceChanged(StatusOr.fromStatus(notFoundStatus));
    assertThat(realConfig.interceptors()).isEmpty();
    try {
    assertThat(lds1ChainDefaultFilter2.isShutdown()).isTrue();
  private static Route filterStateTestRoute(ImmutableMap<String, FilterConfig> perRouteOverrides) {
  }
        } catch (Exception ex) {
    Status notFoundStatus = Status.NOT_FOUND.withDescription(
    ImmutableList<StatefulFilter> rds2Snapshot = statefulFilterProvider.getAllInstances();
    xdsClient.ldsResource.get(5, TimeUnit.SECONDS);
    assertThat(xdsServerWrapper.isTerminated()).isTrue();
import static io.grpc.xds.XdsServerWrapper.ATTR_SERVER_ROUTING_CONFIG;
      XdsServerWrapper xdsServerWrapper, SettableFuture<Server> serverStart) {
    assertThat(lds1Filter1.isShutdown()).isFalse();
import com.google.common.net.InetAddresses;
      public void run() {
    });
    assertThat(selectorManager.getSelectorToUpdateSelector())

    RouteMatch routeMatch =
                } catch (Exception ex) {
  }
        }
    StatefulFilter lds1Filter1 = lds1Snapshot.get(0);
    // Naming: lds<LDS#>Filter<name#>
  public void interceptor_routeNotMatch() throws Exception {
  }
    xdsClient.deliverRdsUpdate("r0", Collections.singletonList(virtualHost));
    ServerRoutingConfig realConfig =
    assertThat(xdsClient.ldsResource).isNull();
    RouteMatch routeMatch =
        } catch (Exception ex) {
      public void run() {

    String rdsName = "rds.example.com";
    // Naming: lds<LDS#>Chain<name>Filter<name#>
    FilterChain lds4FilterChain = createFilterChain("chain_0",
        ImmutableMap.of("filter-config-name-0", f0Override));
  }
        try {
  private static final String ROUTER_FILTER_INSTANCE_NAME = "envoy.router";
    xdsClient.deliverLdsUpdate(fc1, null);
 * limitations under the License.
        EnvoyServerProtoData.ConnectionSourceType.ANY,
  }
    when(mockServer.awaitTermination(anyLong(), any(TimeUnit.class))).thenReturn(true);
  }
         ImmutableMap.<String, FilterConfig>of());
    FilterRegistry filterRegistry = filterStateTestFilterRegistry(statefulFilterProvider);

      }
    VirtualHost vhost = filterStateTestVhost();
        RouteMatch.create(
    verify(xdsClient, timeout(5000)).watchXdsResource(
    assertThat(sslSupplier1.isShutdown()).isTrue();
    FilterChain f1 = createFilterChain("filter-chain-1", hcmVirtual);
    // Prepare multiple filter chains matchers for testing.
      @Override
    realConfig = selectorManager.getSelectorToUpdateSelector().getRoutingConfigs().get(f3).get();
    ImmutableList<NamedFilterConfig> lds2Confgs = ImmutableList.of(
        } catch (Exception ex) {
  private FilterRegistry filterStateTestFilterRegistry(
        } catch (Exception ex) {
 *
    FilterChain filterChain2 = createFilterChain("filter-chain-2", createRds("rds"));
          start.set(xdsServerWrapper.start());
import static org.mockito.ArgumentMatchers.anyLong;
    EnvoyServerProtoData.FilterChain f0 = createFilterChain("filter-chain-0", hcmVirtual);
    Filter filter = mock(Filter.class);
    when(serverCall.getMethodDescriptor()).thenReturn(createMethod("NotMatchMethod"));
    StatefulFilter.Provider statefulFilterProvider = new StatefulFilter.Provider();
    xdsClient.deliverLdsUpdate(Collections.singletonList(filterChain), null);
            .node(EnvoyProtoData.Node.newBuilder().setId("id").build())
  private static HttpConnectionManager createHcm(
    when(serverCall.getAttributes()).thenReturn(
      }
    assertWithMessage("RDS 3: Expected Filter instances to be reused on per-route filter overrides")
    assertThat(lds1Filter2.isShutdown()).isTrue();
  }
    FilterChain chainDefault = createFilterChain("chain_default",
  @Test
            mock(TlsContextManager.class));
import java.util.concurrent.atomic.AtomicReference;
                Bootstrapper.ServerInfo.create("uri", InsecureChannelCredentials.create())))
    Executors.newSingleThreadExecutor().execute(new Runnable() {
    Filter.Provider filterProvider = mock(Filter.Provider.class);
  }
              }
        "FakeXdsClient: Resource not found: " + ldsResource);
    xdsClient.deliverLdsUpdate(lds3FilterChain, null);
        .isSameInstanceAs(f4.sslContextProviderSupplier());
    // Naming: lds<LDS#>Filter<name#>
        ImmutableList.of(),
    });
import io.grpc.xds.VirtualHost.Route.RouteMatch;
        selectorManager, new FakeXdsClientPoolFactory(xdsClient),
        .that(lds3Snapshot).isEqualTo(lds1Snapshot);
    when(serverCall.getMethodDescriptor()).thenReturn(createMethod("FooService/barMethod"));
    Executors.newSingleThreadExecutor().execute(new Runnable() {
        .get(filterChain).get().interceptors().get(route);
    start.get(START_WAIT_AFTER_LISTENER_MILLIS, TimeUnit.MILLISECONDS);
   */

    assertThat(xdsServerWrapper.isTerminated()).isTrue();
   * Returns the least-specific match-all Filter Chain Match.
   * LDS update.
    xdsClient.setExpectedRdsCount(1);
    when(mockServer.isShutdown()).thenReturn(true);
  private FilterRegistry filterRegistry = FilterRegistry.getDefaultRegistry();
    // RDS 3: Contains a per-route override for STATEFUL_1.
      assertThat(cause).isInstanceOf(StatusException.class);

        Arrays.asList(Route.forAction(routeMatch, action,
    Executors.newSingleThreadExecutor().execute(new Runnable() {
        ImmutableList.of(),
    assertThat(realConfig.virtualHosts()).isEqualTo(
    xdsClient.deliverRdsUpdate(rdsName, vhost3);
      }
    assertThat(xdsServerWrapper.isShutdown()).isTrue();
    xdsClient.deliverLdsUpdate(lds4FilterChain, null);
  private static ServerRoutingConfig createRoutingConfig(
    }
    verify(mockServer).shutdown();
    ImmutableList<StatefulFilter> lds1Snapshot = statefulFilterProvider.getAllInstances();

    FilterChain filterChain = createFilterChain("filter-chain-1", createRds("rds"));
    });
      @Override
  }
    StatefulFilter.Provider statefulFilterProvider = new StatefulFilter.Provider();
          start.setException(ex);
  public void filterState_shutdown_onChainRemoved() {
  }
import java.util.concurrent.ExecutionException;
  @Test
  public void discoverState_virtualhost() throws Exception {
