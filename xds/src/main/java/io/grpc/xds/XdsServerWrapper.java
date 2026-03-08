        Filter filter = chainFilters.computeIfAbsent(
import java.net.InetAddress;
      xdsClient = xdsClientPool.returnObject(xdsClient);
      }
    return this;
            HashMap<String, Filter> chainFilters = activeFilters.get(filterChain.name());
      Route selectedRoute = null;
      if (!initialStarted) {
      if (stopped) {
    }
        listener,
    private void shutdownActiveFilters() {
    }
      for (String filterKey : filtersToShutdown) {
        if (!allRds.contains(entry.getKey())) {
      }
  private final class RestartTask implements Runnable {
      }
      shutdownActiveFilters();
    syncContext.execute(new Runnable() {

      replacement = XdsClient.percentEncodePath(replacement);
      updateActiveFilters();
import io.grpc.Attributes;
import io.grpc.ServerBuilder;
  abstract static class ServerRoutingConfig {
      logger.log(Level.FINEST, "Received Lds update {0}", ldsUpdate);
import java.util.concurrent.CountDownLatch;
package io.grpc.xds;
        }
    this.listener = checkNotNull(listener, "listener");
    if (listenerTemplate == null) {
        checkNotNull(filter, "filter %s", filterKey);
        if (RoutingUtils.matchRoute(
    }
            .asException();
import io.grpc.xds.XdsRouteConfigureResource.RdsUpdate;
      return perRouteInterceptors.buildOrThrow();
      if (!update.hasValue()) {
  // Filter instances are unique per Server, per FilterChain, and per filter's name+typeUrl.
import io.grpc.internal.GrpcUtil;
      this.resourceName = checkNotNull(resourceName, "resourceName");
import com.google.common.collect.ImmutableMap;
 * you may not use this file except in compliance with the License.
    this.delegateBuilder = checkNotNull(delegateBuilder, "delegateBuilder");
                hcm.rdsName(), rdsState, syncContext);
      // discovered for the first time. Later changes on rds will be applied through virtual host
          logger.log(Level.WARNING, "Error loading RDS resource {0} from XdsClient: {1}.",
          ScheduledExecutorService timeService) {
      return toRelease;
        routingConfig = ServerRoutingConfig.FAILING_ROUTING_CONFIG;

      for (String chainToShutdown : removedChains) {
import static com.google.common.base.Preconditions.checkState;
    private void updateActiveFiltersForChain(
      }
import io.grpc.xds.client.XdsClient;
      if (bootstrapOverride == null) {
          || ldsAddressHnP.getPort() != listenerAddressHnP.getPort()) {
            new Metadata());
        filterChainSelectorManager,
    xdsClient = xdsClientPool.getObject();
        defaultChainConfigs = defaultFilterChain.httpConnectionManager().httpFilterConfigs();
      for (SslContextProviderSupplier supplier: oldSslSuppliers) {
      savedRdsRoutingConfigRef.put(filterChain, routingConfigRef);
        updateActiveFiltersForChain(chainFilters, null);
  private final ServerBuilder<?> delegateBuilder;
  public Server shutdown() {
      private boolean isPending = true;
  private boolean initialStarted;

  }
      for (Map.Entry<String, RouteDiscoveryState> entry: routeDiscoveryStates.entrySet()) {
      XdsServingStatusListener listener,
   */
    });
        handleConfigNotFoundOrMismatch(
            savedVirtualHosts = ImmutableList.copyOf(update.getValue().virtualHosts);
    }
            String name = namedFilter.name;
      // Swap the selectors, initiate a graceful shutdown of the old one.
      }
          Metadata headers, ServerCallHandler<ReqT, RespT> next) {
    return delegate.getMutableServices();
  public List<ServerServiceDefinition> getMutableServices() {
      ImmutableMap.Builder<Route, ServerInterceptor> perRouteInterceptors =
            ServerInterceptor interceptor = filter.buildServerInterceptor(config, overrideConfig);
  private final AtomicBoolean started = new AtomicBoolean(false);
        updateSelector();
        routingConfig = ServerRoutingConfig.create(savedVhosts,
      throw (exception instanceof IOException) ? (IOException) exception :
    } catch (InterruptedException | ExecutionException e) {
      }


import java.util.concurrent.ScheduledExecutorService;
    }
      }
        syncContext.execute(() -> {
        for (Route route : virtualHost.routes()) {
      }
        String rdsName = rdsState.resourceName;
        ImmutableList.<VirtualHost>of(), ImmutableMap.<Route, ServerInterceptor>of());
      }
          @Nullable Map<String, ?> bootstrapOverride,
      shutdownActiveFilters();
        public <ReqT, RespT> Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> call,
        selector = new FilterChainSelector(

        }
        if (!delegate.isShutdown()) {
          for (NamedFilterConfig namedFilter : filterConfigs) {
    return delegate.getImmutableServices();
      filterChainSelectorManager.updateSelector(selector);
          RouteDiscoveryState rdsState = routeDiscoveryStates.get(hcm.rdsName());

      activeFilters.clear();
      // Inlined routes.
        HashMap<String, Filter> chainFilters = activeFilters.get(filterChain.name());
  }
      throw new RuntimeException(e);
      if (ldsUpdate.listener() == null) {
import io.grpc.Server;
    if (isServing) {
    }
import io.grpc.xds.internal.security.SslContextProviderSupplier;

      initialStartFuture.set(statusException);

        restartTimer.cancel();

        StatusException statusException = Status.UNAVAILABLE.withDescription(
        new RestartTask(), RETRY_DELAY_NANOS, TimeUnit.NANOSECONDS, timeService);
          // intercept forward
  private volatile Server delegate;
    isServing = false;
        // filter chain state has not yet been applied to filterChainSelectorManager and there
import io.grpc.xds.ThreadSafeRandom.ThreadSafeRandomImpl;
      releaseSuppliersInFlight();
 * You may obtain a copy of the License at
      }
      public void run() {
      BootstrapInfo bootstrapInfo;
  private final String listenerAddress;
      }
    }
import java.util.Set;
    try {
        if (isLastPending) {
    }
     * */
      public void run() {
        removedChains.remove(filterChain.name());
    private void updateSelector() {
import java.util.logging.Logger;
      exception = initialStartFuture.get();

      filterChainSelectorManager.updateSelector(FilterChainSelector.NO_FILTER_CHAIN);
      for (HashMap<String, Filter> chainFilters : activeFilters.values()) {
      routeDiscoveryStates.keySet().retainAll(allRds);
      } else {
  private void internalShutdown() {
  public List<ServerServiceDefinition> getServices() {
      discoveryState.shutdown();
      // This is regenerated in generateRoutingConfig() calls below.
    }
      // Now that we have valid Transport Socket config, we can start/restart listening on a port.
      } else {
 */
        listenerAddress,
          if (!routeDiscoveryStates.containsKey(resourceName)) {
          ImmutableMap.builder();
    private boolean stopped;
    return shutdown.get();
          if (savedVirtualHosts == null) {
    });
     * Server routing configuration.
      }
          }
      // Release old resources.
      }

        routeInterceptor = perRouteInterceptors.get(selectedRoute);
      cleanUpRouteDiscoveryStates();
  private final FilterRegistry filterRegistry;
    Exception exception;
    @Override
 * Unless required by applicable law or agreed to in writing, software
          // Override vhost filter configs with more specific per-route configs.
  @Override
      // Shutdown all filters of chains missing from the LDS.
          }
  @Override
    }

          delegate.shutdownNow();
import com.google.common.collect.ImmutableList;

        return;
        xdsClient.cancelXdsResourceWatch(XdsRouteConfigureResource.getInstance(), rdsName,

      if (!ldsAddressHnP.hasPort() || !listenerAddressHnP.hasPort()
            Status.UNKNOWN.withDescription(
          }
    if (!shutdown.compareAndSet(false, true)) {
            generateRoutingConfig(defaultFilterChain, activeFiltersDefaultChain));
      for (SslContextProviderSupplier s: toRelease) {
      });
      MethodDescriptor<ReqT, RespT> method = call.getMethodDescriptor();
  private final FilterChainSelectorManager filterChainSelectorManager;
  private final CountDownLatch internalTerminationLatch = new CountDownLatch(1);
      ServerBuilder<?> delegateBuilder,
        initialStartFuture.set(null);
    } catch (IOException e) {
        xdsClientPoolFactory,
          logger.log(Level.SEVERE, "Exception!" + e);
    @VisibleForTesting
    }
      }

      private void maybeUpdateSelector() {
import javax.annotation.Nullable;
        = new HashMap<>();
          String description = error.getDescription() == null ? "" : error.getDescription() + " ";
        initialStarted = true;
            rdsState);
      List<FilterChain> allFilterChains = filterChains;
      ServerInterceptor routeInterceptor = noopInterceptor;
        call.close(Status.UNAVAILABLE.withDescription("Could not find xDS route matching RPC"),
        String filterKey = namedFilter.filterStateKey();
  }
            new Metadata());
        SharedResourceHolder.get(GrpcUtil.TIMER_SERVICE));

import io.grpc.StatusOr;
    return delegate.getPort();
import io.grpc.MetricRecorder;
import com.google.common.util.concurrent.SettableFuture;
      }
        return new Listener<ReqT>() {};
      Map<Route, ServerInterceptor> perRouteInterceptors = routingConfig.interceptors();
      InetAddress listenerIp = InetAddresses.forString(listenerAddressHnP.getHost());

      }
            if (savedVirtualHosts == null && !isPending) {
      defaultFilterChain = ldsUpdate.listener().defaultFilterChain();
            return; // Watcher has been cancelled.
  @VisibleForTesting
      for (FilterChain filterChain: filterChains) {
            perRouteInterceptors.put(route, noopInterceptor);
      initialStartFuture.set(statusException);

import static com.google.common.base.Preconditions.checkNotNull;
            String filterKey = namedFilter.filterStateKey();
              new Object[]{resourceName, errorWithNodeId});
import io.grpc.xds.FilterChainMatchingProtocolNegotiators.FilterChainMatchingHandler.FilterChainSelector;
    if (listenerTemplate.startsWith(XDSTP_SCHEME)) {
                    listenerAddress, ldsAddress)).asException());
          if (f.sslContextProviderSupplier() != null) {
        this.resourceName = checkNotNull(resourceName, "resourceName");

            generatePerRouteInterceptors(hcm.httpFilterConfigs(), savedVhosts, chainFilters));
            route.routeMatch(), "/" + method.getFullMethodName(), headers, random)) {
        handleConfigNotFoundOrMismatch(statusException);
    }
  private final AtomicBoolean shutdown = new AtomicBoolean(false);
    }
      xdsClient.cancelXdsResourceWatch(XdsListenerResource.getInstance(), resourceName, this);
    }
import java.util.concurrent.atomic.AtomicReference;
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
      }
          }
import java.util.concurrent.atomic.AtomicBoolean;
      List<SslContextProviderSupplier> oldSslSuppliers = getSuppliersInUse();
      StatusException statusException =
        routingConfigs.put(filterChain, generateRoutingConfig(filterChain, chainFilters));

          }
      // list atomic ref.
      }
      ImmutableList<VirtualHost> savedVhosts = rds.savedVirtualHosts;
          updateRdsRoutingConfig();
      }

          virtualHosts, call.getAuthority());

        }
import io.grpc.xds.VirtualHost.Route;
  }
              "Can only support xDS v3 with listener resource name template").asException();
      new Thread.UncaughtExceptionHandler() {
    }
      }
          // them sequentially. The order is preserved.
      } else {
          // Interceptors for this vhost/route combo.
import io.grpc.ServerInterceptor;
import io.grpc.internal.ObjectPool;
        return new ServerCall.Listener<ReqT>() {};
        delegateBuilder,

                String.format("Listener %s unavailable: %s", resourceName, status.getDescription()))
              "Failed to initialize xDS").withCause(e).asException();
      for (FilterChain filterChain : allFilterChains) {
    }
      savedRdsRoutingConfigRef.clear();
      }
      if (selectedRoute.routeAction() != null) {
        }
      isServing = true;
    private DiscoveryState(String resourceName) {
        return false;
      public <ReqT, RespT> Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> call,
          if (!routeDiscoveryStates.containsKey(resourceName)) {
          // Therefore, we do NOT call maybeUpdateSelector() here.
        }
      List<SslContextProviderSupplier> toRelease = new ArrayList<>();
      if (virtualHost == null) {
      if (vhosts != null) {

        return;

      return routingConfigRef;
      }
  @Override
      }
                String.format(
        checkNotNull(chainFilters, "chainFilters");
          routingConfigRef.get();
import java.util.List;
      checkNotNull(rds, "rds");

      syncContext.throwIfNotInThisSynchronizationContext();
          FilterRegistry filterRegistry,
  @Override


import io.grpc.StatusException;
              entry.getKey(), entry.getValue());
  }
    private FilterChain defaultFilterChain;
import java.util.ArrayList;
    }
  // FilterChain.name -> <NamedFilterConfig.filterStateKey -> filter_instance>.
import io.grpc.MethodDescriptor;
      XdsClientPoolFactory xdsClientPoolFactory,
    };
      }
    }
              && (supplier = defaultFilterChain.sslContextProviderSupplier()) != null) {
      };
  @Override
import java.io.IOException;

        updateActiveFiltersForChain(
        ImmutableMap<Route, ServerInterceptor> interceptors) {
            }
  }
/*
          // Per gRFC A88, ambient errors should not trigger a configuration change.
      if (!pendingRds.isEmpty()) {
        initialStarted = true;
      xdsClient = xdsClientPool.returnObject(xdsClient);
    }
    try {
        if (supplier != null) {
      listener.onServing();
      for (RouteDiscoveryState rdsState : routeDiscoveryStates.values()) {
    private void handleConfigNotFoundOrMismatch(StatusException exception) {
          String listenerAddress,

  private DiscoveryState discoveryState;
  public List<ServerServiceDefinition> getImmutableServices() {
      filterChainSelectorManager.updateSelector(FilterChainSelector.NO_FILTER_CHAIN);
            checkNotNull(filter, "chainFilters.get(%s)", filterKey);
          List<ServerInterceptor> interceptors = new ArrayList<>(filterConfigs.size());
    logger.log(Level.FINER, "Shutting down XdsServerWrapper");
          break;
      List<SslContextProviderSupplier> toRelease = getSuppliersInUse();

      if (defaultFilterChain != null
              .putAll(route.filterConfigOverrides())
    if (restartTimer != null && restartTimer.isPending()) {
          description + "xDS node ID: " + xdsClient.getBootstrapInfo().node().getId());
  final class ConfigApplyingInterceptor implements ServerInterceptor {
      ServerRoutingConfig routingConfig;
            FilterConfig config = namedFilter.filterConfig;
    }
          }


    this.filterChainSelectorManager
        allFilterChains = new ArrayList<>(filterChains);
          FilterChainSelectorManager filterChainSelectorManager,
        delegate.shutdown();  // let in-progress calls finish
            continue;

      @Nullable Map<String, ?> bootstrapOverride,

  @VisibleForTesting
    return delegate.awaitTermination(remainingTime, TimeUnit.NANOSECONDS);
          // Short circuit.
      return;

      if (selector != null) {
  }
      routeDiscoveryStates.clear();
        boolean isLastPending = pendingRds.remove(resourceName) && pendingRds.isEmpty();
          allRds.add(hcm.rdsName());
      HttpConnectionManager hcm = filterChain.httpConnectionManager();
    this.delegate = delegateBuilder.build();
 *
        if (hcm.virtualHosts() == null) {
      if (interceptors.size() == 1) {
    delegate.awaitTermination();
      private ImmutableList<VirtualHost> savedVirtualHosts;
import java.util.logging.Level;
    };
    // called in syncContext
  }
  static final long RETRY_DELAY_NANOS = TimeUnit.MINUTES.toNanos(1);
import static io.grpc.xds.client.Bootstrapper.XDSTP_SCHEME;
  private final XdsServingStatusListener listener;
    }
      if (routingConfig == null || routingConfig == ServerRoutingConfig.FAILING_ROUTING_CONFIG) {
    private void cleanUpRouteDiscoveryStates() {
import com.google.common.net.InetAddresses;
  private final class DiscoveryState implements ResourceWatcher<LdsUpdate> {
  @Override
        }
        Filter filterToShutdown = chainFilters.remove(filterKey);
  private ObjectPool<XdsClient> xdsClientPool;

      }
      if (selectedRoute == null) {
    private final String resourceName;
  }
  private ScheduledHandle restartTimer;
      @Override
        });
      return;
    private ImmutableMap<Route, ServerInterceptor> generatePerRouteInterceptors(
        = checkNotNull(filterChainSelectorManager, "filterChainSelectorManager");
 *     http://www.apache.org/licenses/LICENSE-2.0
        handleConfigNotFoundOrMismatch(
      checkNotNull(virtualHosts, "virtualHosts");
      for (Route route : virtualHost.routes()) {
        return;
      VirtualHost virtualHost = RoutingUtils.findVirtualHostForHostName(
      if (restartTimer != null) {
          savedRdsRoutingConfigRef.get(filterChain).set(updatedRoutingConfig);
import java.util.HashMap;
    private ServerInterceptor combineInterceptors(final List<ServerInterceptor> interceptors) {
          delegate.shutdown();
        return next.startCall(call, headers);

      listener.onNotServing(exception);
            pendingRds.add(hcm.rdsName());
  @Override

      ImmutableList<VirtualHost> vhosts = hcm.virtualHosts();
            routingConfigs.build(),
        isPending = false;
        checkNotNull(filtersToShutdown, "filtersToShutdown of chain %s", chainToShutdown);
      }
      String ldsAddress = ldsUpdate.listener().address();

        filtersToShutdown.remove(filterKey);
      SharedResourceHolder.release(GrpcUtil.TIMER_SERVICE, timeService);
    public static ServerRoutingConfig create(
    if (exception != null) {
      }
            xdsClient.watchXdsResource(XdsRouteConfigureResource.getInstance(),
            if (interceptor != null) {
    private void releaseSuppliersInFlight() {
            updatedRoutingConfig = ServerRoutingConfig.FAILING_ROUTING_CONFIG;

      return this;
        return new AtomicReference<>(routingConfig);
    private final ServerInterceptor noopInterceptor = new ServerInterceptor() {
      if (savedVhosts != null) {
          }
        call.close(Status.UNAVAILABLE.withDescription("Invalid xDS route action for matching "
  }
      AtomicReference<ServerRoutingConfig> routingConfigRef =
    if (sharedTimeService) {
  public static final Attributes.Key<AtomicReference<ServerRoutingConfig>>
  XdsServerWrapper(
      return new AutoValue_XdsServerWrapper_ServerRoutingConfig(virtualHosts, interceptors);
    /**
      logger.log(Level.FINEST, "Updating selector {0}", selector);
      checkNotNull(chainFilters, "chainFilters");

        @Override
    @Nullable
      // Prepare the new selector.

      List<VirtualHost> virtualHosts = routingConfig.virtualHosts();
          return next.startCall(call, headers);
      public void onAmbientError(final Status error) {
import io.grpc.SynchronizationContext.ScheduledHandle;
      }
      }
      startDelegateServer();
    @Override
          logger.log(Level.FINEST, "Updating filter chain {0} rds routing config: {1}",
    return internalTerminationLatch.getCount() == 0 && delegate.isTerminated();
      }
      InetAddress ldsIp = InetAddresses.forString(ldsAddressHnP.getHost());
import java.util.Map;
        SslContextProviderSupplier defaultSupplier =
  }
import io.grpc.xds.client.Bootstrapper.BootstrapInfo;
  public boolean isShutdown() {
        }
      Attributes.Key.create("io.grpc.xds.ServerWrapper.serverRoutingConfig");
    String replacement = listenerAddress;
      delegate = delegateBuilder.build();
      // Update the selector to use the most recently updated configs only after all rds have been
            + "route: only Route.non_forwarding_action should be allowed."), new Metadata());
            Filter filter = chainFilters.get(filterKey);
      }
          selectedRoute = route;
  private final HashMap<String, Filter> activeFiltersDefaultChain = new HashMap<>();


      if (ldsAddress == null || ldsUpdate.listener().protocol() != Protocol.TCP
    private boolean ipAddressesMatch(String ldsAddress) {
      }
        }
        allFilterChains.add(defaultFilterChain);
        });
            generatePerRouteInterceptors(hcm.httpFilterConfigs(), vhosts, chainFilters));


                new Object[]{resourceName, update.getStatus()});
              logger.log(Level.WARNING, "Received valid Rds {0} configuration.", resourceName);
      restartTimer = syncContext.schedule(
    }
          Status errorWithNodeId = error.withDescription(


            .withCause(status.asException())
  private final SynchronizationContext syncContext = new SynchronizationContext(
          updateSelector();

 * Copyright 2021 The gRPC Authors

    if (xdsClient != null) {


    private void shutdown() {
      // Prepare server routing config map.
        List<VirtualHost> virtualHosts,
      }
  @AutoValue
    this.listenerAddress = checkNotNull(listenerAddress, "listenerAddress");
      xdsClientPool = xdsClientPoolFactory.getOrCreate(
    public void run() {
          if (!resourceName.equals(hcm.rdsName())) {
      filterChains = ldsUpdate.listener().filterChains();
      ImmutableList<NamedFilterConfig> defaultChainConfigs = null;
          }
          // TODO(chengyuanzhang): implement cleanup.

      if (interceptors.isEmpty()) {
      }
    abstract ImmutableList<VirtualHost> virtualHosts();
    private List<FilterChain> filterChains = new ArrayList<>();
import java.util.concurrent.TimeUnit;
          xdsClient.cancelXdsResourceWatch(XdsRouteConfigureResource.getInstance(),
          // In both cases, a change has occurred that requires a config update.
            toRelease.add(f.sslContextProviderSupplier());
      if (filterConfigs == null) {
          supplier.close();
          Metadata headers, ServerCallHandler<ReqT, RespT> next) {
          || !ipAddressesMatch(ldsAddress)) {
 *
import io.envoyproxy.envoy.config.core.v3.SocketAddress.Protocol;
                interceptors.get(i), next);
      FilterChainSelector selector;
    @Override

      if (!isServing) {
      }
      @Override
      isServing = false;
        return interceptors.get(0);

        internalShutdown();
      if (defaultFilterChain != null) {
      }
      if (pendingRds.isEmpty()) {
              description + "xDS node ID: " + xdsClient.getBootstrapInfo().node().getId());
      if (stopped) {
    }

    });
        updateActiveFiltersForChain(filtersToShutdown, null);

    }
      @Override
      } else {
        @Nullable List<NamedFilterConfig> filterConfigs,
  }
    private final Map<String, RouteDiscoveryState> routeDiscoveryStates = new HashMap<>();
import io.grpc.SynchronizationContext;
      StatusException statusException = Status.UNAVAILABLE.withDescription(
    public <ReqT, RespT> Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> call,
          XdsServingStatusListener listener,
      Set<String> allRds = new HashSet<>();
              interceptors.add(interceptor);
  public boolean awaitTermination(long timeout, TimeUnit unit) throws InterruptedException {
      }
        if (!delegate.isShutdown()) {
        pendingRds.clear();
    discoveryState = new DiscoveryState(listenerTemplate.replaceAll("%s", replacement));
          if (rdsState == null) {
        for (FilterChain f: selector.getRoutingConfigs().keySet()) {
        filterRegistry,
      return new ServerInterceptor() {
                hcm.httpFilterConfigs(), savedVirtualHosts, chainFilters);
    // Most recently discovered default filter chain.
          }
        filterToShutdown.close();
        s.close();
        for (FilterChain filterChain : savedRdsRoutingConfigRef.keySet()) {

    }

import java.util.concurrent.ExecutionException;
      updateActiveFiltersForChain(activeFiltersDefaultChain, null);
    this.bootstrapOverride = bootstrapOverride;


            defaultFilterChain.sslContextProviderSupplier(),
        }
            filterChain.httpConnectionManager().httpFilterConfigs());

        if (defaultSupplier != null) {
      for (FilterChain filterChain: filterChains) {
    public void onResourceChanged(final StatusOr<LdsUpdate> update) {
      final LdsUpdate ldsUpdate = update.getValue();
          // Combine interceptors produced by different filters into a single one that executes
import io.grpc.xds.XdsListenerResource.LdsUpdate;
          } else {
        internalStart();
import com.google.common.annotations.VisibleForTesting;
  private final HashMap<String, HashMap<String, Filter>> activeFilters = new HashMap<>();
  @Override
      }
    @Override
          HttpConnectionManager hcm = filterChain.httpConnectionManager();
        bootstrapOverride,

import io.grpc.ServerCall.Listener;

import io.grpc.ServerCallHandler;
  }
        call.close(
            updatedRoutingConfig = ServerRoutingConfig.create(savedVirtualHosts, interceptors);
        s.close();
  private final ScheduledExecutorService timeService;
      Status errorWithNodeId = error.withDescription(
        checkNotNull(provider, "provider %s", typeUrl);
      FilterRegistry filterRegistry) {
            filterKey, k -> provider.newInstance(namedFilter.name));

  public List<? extends SocketAddress> getListenSockets() {
      }
  }
 * limitations under the License.


import io.grpc.xds.XdsServerBuilder.XdsServingStatusListener;
      // Prepare the list of current selector's resources to close later.
    long remainingTime = unit.toNanos(timeout) - (System.nanoTime() - startTime);
    }
      logger.log(Level.FINE, "Fail to start delegate server: {0}", e);
import io.grpc.ServerServiceDefinition;
        }
            activeFilters.computeIfAbsent(filterChain.name(), k -> new HashMap<>()),
  private final @Nullable Map<String, ?> bootstrapOverride;
  }
import com.google.common.net.HostAndPort;
    if (!internalTerminationLatch.await(timeout, unit)) {
  // Must run in SynchronizationContext
final class XdsServerWrapper extends Server {
        internalShutdown();
      String listenerAddress,
      for (VirtualHost virtualHost : virtualHosts) {
    }
  private XdsClient xdsClient;
      return routeInterceptor.interceptCall(call, headers, next);
    private List<SslContextProviderSupplier> getSuppliersInUse() {
          XdsClientPoolFactory xdsClientPoolFactory,
  }
            continue;
    this.xdsClientPoolFactory = checkNotNull(xdsClientPoolFactory, "xdsClientPoolFactory");
          ServerRoutingConfig updatedRoutingConfig;
    private final Set<String> pendingRds = new HashSet<>();
  public Server start() throws IOException {
      return;
      logger.log(Level.FINE, "Stop watching LDS resource {0}", resourceName);
    static final ServerRoutingConfig FAILING_ROUTING_CONFIG = ServerRoutingConfig.create(
          for (int i = interceptors.size() - 1; i >= 0; i--) {
    if (!shutdown.compareAndSet(false, true)) {
    String listenerTemplate = xdsClient.getBootstrapInfo().serverListenerResourceNameTemplate();
        filterConfigs = ImmutableList.of();
      ImmutableMap.Builder<FilterChain, AtomicReference<ServerRoutingConfig>> routingConfigs =
      }
    this.filterRegistry = checkNotNull(filterRegistry,"filterRegistry");
      String description = error.getDescription() == null ? "" : error.getDescription() + " ";
      }
            Status.UNAVAILABLE.withDescription("Could not find xDS virtual host matching RPC"),

      return listenerIp.equals(ldsIp);
      @Override
        call.close(Status.UNAVAILABLE.withDescription(errorMsg), new Metadata());
        supplier = filterChain.sslContextProviderSupplier();
        listener.onNotServing(errorWithNodeId.asException());
        public void uncaughtException(Thread t, Throwable e) {

            Metadata headers, ServerCallHandler<ReqT, RespT> next) {
      // Routes from RDS.
  }
      return this;
            Status.NOT_FOUND.withDescription("Listener is null in LdsUpdate").asException());
  public boolean isTerminated() {
  @Override
import io.grpc.ServerCall;
      RouteDiscoveryState rds = routeDiscoveryStates.get(hcm.rdsName());

        }
                    "Listener address mismatch: expected %s, but got %s.",
      }
  public Server shutdownNow() {
    }
import io.grpc.xds.Filter.NamedFilterConfig;
        bootstrapInfo = GrpcBootstrapperImpl.defaultBootstrap();
        syncContext.execute(() -> {
          "#server", bootstrapInfo, new MetricRecorder() {});
      public void run() {
    private final class RouteDiscoveryState implements ResourceWatcher<RdsUpdate> {
      FilterChainSelector selector = filterChainSelectorManager.getSelectorToUpdateSelector();
import io.grpc.xds.EnvoyServerProtoData.FilterChain;
        activeFilters.remove(chainToShutdown);
      List<SslContextProviderSupplier> toRelease = getSuppliersInUse();
  /**
  XdsServerWrapper(
      if (!delegate.isShutdown()) {
        bootstrapInfo = new GrpcBootstrapperImpl().bootstrap(bootstrapOverride);
              new IOException(exception);
          ServerBuilder<?> delegateBuilder,
          maybeUpdateSelector();
        checkNotNull(filterToShutdown, "filterToShutdown %s", filterKey);
      }
          perRouteInterceptors.put(route, combineInterceptors(interceptors));
      }
    // Track pending RDS resources using rds name.
  private static final Logger logger = Logger.getLogger(XdsServerWrapper.class.getName());
        return;
      @Override
  private void startDelegateServer() {
        }
  private final SettableFuture<Exception> initialStartFuture = SettableFuture.create();

  }
      for (SslContextProviderSupplier s: toRelease) {
import io.grpc.InternalServerInterceptors;
    // RDS resource name is the key.
    }
}
        selector = new FilterChainSelector(routingConfigs.build());
  private final XdsClientPoolFactory xdsClientPoolFactory;
      logger.log(Level.FINER, "Delegate server started.");
  }
      private final String resourceName;
import com.google.auto.value.AutoValue;
 * Licensed under the Apache License, Version 2.0 (the "License");
      startDelegateServer();
        ImmutableList<VirtualHost> virtualHosts,
  @Override
    long startTime = System.nanoTime();
        Map<String, Filter> chainFilters) {
          }
    }
      if (perRouteInterceptors != null && perRouteInterceptors.get(selectedRoute) != null) {
        return new ServerCall.Listener<ReqT>() {};
    return this;
import io.grpc.Status;
    private void updateActiveFilters() {
        initialStartFuture.set(e);
              new Object[]{filterChain.name(), updatedRoutingConfig});
    // called in syncContext
      // Shutdown filters not present in current HCM.
    this(
    }
  private void internalStart() {
          toRelease.add(defaultSupplier);
  public void awaitTermination() throws InterruptedException {
      HostAndPort listenerAddressHnP = HostAndPort.fromString(listenerAddress);
 * See the License for the specific language governing permissions and
    if (discoveryState != null) {
      private void updateRdsRoutingConfig() {
        Status status = update.getStatus();
    }
      for (FilterChain filterChain : filterChains) {

    syncContext.execute(new Runnable() {
import io.grpc.internal.SharedResourceHolder;


  private boolean isServing;
    }
      xdsClient.watchXdsResource(
          Status.UNAVAILABLE.withDescription(
      private RouteDiscoveryState(String resourceName) {
          call.getAttributes().get(ATTR_SERVER_ROUTING_CONFIG);
    }
    }
          } else {
    return this;
      ServerRoutingConfig routingConfig = routingConfigRef == null ? null :
        String errorMsg = "Missing or broken xDS routing config: RDS config unavailable.";
          if (filterConfigs == null) {
      Set<String> filtersToShutdown = new HashSet<>(chainFilters.keySet());
      }
    private AtomicReference<ServerRoutingConfig> generateRoutingConfig(
      }
      if (defaultFilterChain != null) {
  // Must run in SynchronizationContext
import java.net.SocketAddress;
      savedRdsRoutingConfigRef.clear();

      Set<String> removedChains = new HashSet<>(activeFilters.keySet());
  @Override
      checkNotNull(interceptors, "interceptors");
  @Override
            ImmutableMap<Route, ServerInterceptor> interceptors = generatePerRouteInterceptors(
        return noopInterceptor;
      return;
    checkState(started.compareAndSet(false, true), "Already started");
      listener.onNotServing(statusException);
      }
    private final ServerInterceptor noopInterceptor = new ServerInterceptor() {
   * The HttpConnectionManager level configuration.
      restartTimer.cancel();
        supplier.close();
        }
                selector.getDefaultSslContextProviderSupplier();
      // Default chain.
import io.grpc.Metadata;
      HostAndPort ldsAddressHnP = HostAndPort.fromString(ldsAddress);
  private boolean sharedTimeService;
    syncContext.execute(new Runnable() {
  public int getPort() {
      updateActiveFiltersForChain(activeFiltersDefaultChain, defaultChainConfigs);
    abstract ImmutableMap<Route, ServerInterceptor> interceptors();
          XdsListenerResource.getInstance(), resourceName, this, syncContext);
      }
    }

      }
        routingConfig = ServerRoutingConfig.create(vhosts,
    this.timeService = checkNotNull(timeService, "timeService");
import java.util.HashSet;
          }
            logger.log(Level.WARNING, "Rds {0} unavailable: {1}",
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.xds.client.XdsClient.ResourceWatcher;
      }
    } catch (Exception e) {
            routeDiscoveryStates.put(hcm.rdsName(), rdsState);

          Map<String, FilterConfig> perRouteOverrides = ImmutableMap.<String, FilterConfig>builder()
        supplier.close();
        return;
  // Default filter chain Filter instances are unique per Server, and per filter's name+typeUrl.

      delegate.start();
            next = InternalServerInterceptors.interceptCallHandlerCreate(
        initialStartFuture.set(new IOException("server is forcefully shut down"));
    try {
            return; // Watcher has been cancelled.
    public void onAmbientError(final Status error) {
  // Must be accessed in syncContext.
    sharedTimeService = true;

        return next.startCall(call, headers);
  private final ThreadSafeRandom random = ThreadSafeRandomImpl.instance;
        return new Listener<ReqT>() {};


    // Most recently discovered filter chains.
      AtomicReference<ServerRoutingConfig> routingConfigRef = new AtomicReference<>(routingConfig);
      FilterChainSelectorManager filterChainSelectorManager,
              .putAll(virtualHost.filterConfigOverrides())
      if (defaultFilterChain != null) {
  @VisibleForTesting
            FilterConfig overrideConfig = perRouteOverrides.get(name);
        Map<String, Filter> chainFilters, @Nullable List<NamedFilterConfig> filterConfigs) {
      ATTR_SERVER_ROUTING_CONFIG =
import io.grpc.xds.Filter.FilterConfig;

      @Override

    if (restartTimer != null) {
    // Prebuilt per route server interceptors from http filter configs.
      cleanUpRouteDiscoveryStates();
      logger.log(Level.FINE, "Error from XdsClient", errorWithNodeId);
      public <ReqT, RespT> Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> call,

        Filter.Provider provider = filterRegistry.get(typeUrl);
      @Override
    if (delegate.isShutdown()) {
    return delegate.getServices();
      }
          if (update.hasValue()) {
      }
            rdsState = new RouteDiscoveryState(hcm.rdsName());
            }
              .buildKeepingLast();
        releaseSuppliersInFlight();
      public void onResourceChanged(final StatusOr<RdsUpdate> update) {
        listener.onNotServing(e);
    private final Map<FilterChain, AtomicReference<ServerRoutingConfig>> savedRdsRoutingConfigRef 
        String typeUrl = namedFilter.filterConfig.typeUrl();
    this.delegateBuilder.intercept(new ConfigApplyingInterceptor());
        @Override
 *
    // called in syncContext
            savedVirtualHosts = null;
      SslContextProviderSupplier supplier;
      if (!initialStarted) {
        FilterChain filterChain, Map<String, Filter> chainFilters) {
    internalTerminationLatch.await();
      listener.onNotServing(statusException);

      for (NamedFilterConfig namedFilter : filterConfigs) {
      }
          if (rdsState.isPending) {

        HttpConnectionManager hcm = filterChain.httpConnectionManager();
      }
        HashMap<String, Filter> filtersToShutdown = activeFilters.get(chainToShutdown);
      stopped = true;

        Metadata headers, ServerCallHandler<ReqT, RespT> next) {
    internalTerminationLatch.countDown();
        logger.log(Level.FINE, "Stop watching RDS resource {0}", rdsName);
  // NamedFilterConfig.filterStateKey -> filter_instance.
      return false;
  }
          new ImmutableMap.Builder<>();
    return delegate.getListenSockets();
