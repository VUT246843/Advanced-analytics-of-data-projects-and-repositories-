      checkArgument(!errorStatus.isOk(), "errorStatus should not be okay");
      } while (!refCount.compareAndSet(count, count + 1));
      routingConfig = new RoutingConfig(xdsConfig, httpMaxStreamDurationNano, routesData.build());
    String replacement = serviceAuthority;
        timeoutNanos = routeAction.timeoutNano();
              ClusterRefState.forRlsPlugin(clusterRefs.get(cluster).refCount, rlsPluginConfig);
          ? SharedXdsClientPoolProvider.getDefaultProvider()
      return combineInterceptors(filterInterceptors.build());
      this.xdsClientPoolFactory = checkNotNull(xdsClientPoolFactory, "xdsClientPoolFactory");
    this.encodedServiceAuthority = 
    private RoutingConfig(Status errorStatus) {
      if (stopped) {
import io.grpc.internal.GrpcUtil;
                    "is_dynamic", true))))
        }
    callCounterProvider = SharedCallCounterMap.getInstance();
              value = policy.regEx().matcher(value).replaceAll(policy.regExSubstitution());
            .put(
import com.google.common.collect.ImmutableMap;
      List<Route> routes = virtualHost.routes();
      replacement = XdsClient.percentEncodePath(replacement);
                cluster,

import java.util.ArrayList;
      return null;
      return Collections.emptyMap();
    }
      this.errorStatus = null;
              listener = new SimpleForwardingClientCallListener<RespT>(listener) {
        }
  // Must be accessed in syncContext.
  /**
import io.grpc.CallOptions;
          XdsLogLevel.INFO, "Generated service config: {0}", new Gson().toJson(rawServiceConfig));
            "invalid target URI: target authority not found in the bootstrap"));
      checkArgument(


import io.grpc.InternalLogId;
      this.xdsClientPool = new BootstrappingXdsClientPool(
        }
          return false;
      final long hash = generateHash(routeAction.hashPolicies(), headers);
   * </ol>
              new RouteData(route.routeMatch(), route.routeAction(), filterList.build()));
    if (hostName.length() < pattern.length()) {
    ConfigOrError parsedServiceConfig = serviceConfigParser.parseServiceConfig(rawServiceConfig);
          // Rotating the old value prevents duplicate hash rules from cancelling each other out
          bootstrapInfo = GrpcBootstrapperImpl.defaultBootstrap();
        if (newHash != null ) {
          "There must be exactly one non-null value in traditionalCluster and pluginConfig");

          Status.UNAVAILABLE.withDescription("Failed to initialize xDS").withCause(e));
    public void onUpdate(StatusOr<XdsConfig> updateOrStatus) {
    ldsResourceName = XdsClient.canonifyResourceName(ldsResourceName);

              ? Collections.emptySet() : Sets.difference(existingClusters, clusters);
  @Override
        Attributes.newBuilder()
 *     http://www.apache.org/licenses/LICENSE-2.0
   *     but not both.</li>
import java.util.Collections;
            public void start(Listener<RespT> listener, Metadata headers) {
      // the config selector handles the error message itself.
      String path = "/" + args.getMethodDescriptor().getFullMethodName();
      return interceptors.get(0);

  }
    }
import com.google.protobuf.util.Durations;
            .set(XdsAttributes.XDS_CONFIG, xdsConfig)

          cluster =
            .set(InternalConfigSelector.KEY, configSelector)
        String typeUrl = namedFilter.filterConfig.typeUrl();
      ImmutableList.Builder<RouteData> routesData = ImmutableList.builder();
    if (interceptors.size() == 1) {
import com.google.common.base.Strings;
          for (ClusterWeight weightedCluster : action.weightedClusters()) {
    }
              break;
  }
      URI targetUri, @Nullable String targetAuthority, String name,
      Set<String> filtersToShutdown = new HashSet<>(activeFilters.keySet());
    if (timeoutNano == null
    }
    Attributes attrs =
    // match one or more characters.
            @Override
      }
    }
  private static class RoutingConfig {
                public void onHeaders(Metadata headers) {
    XdsClient getObject() throws XdsInitializationException;
    /**
        }
  private static String getHeaderValue(Metadata headers, String headerName) {
      }

      // Prefix matching fails.
  private CallCounterProvider callCounterProvider;

    }

  private final String target;
  private final ThreadSafeRandom random;
      Long timeoutNanos = null;
    }
      }
      xdsDependencyManager.requestReresolution();
   * <li>A single asterisk (*) matches any domain.</li>
        AtomicInteger refCount,
          routesData.add(new RouteData(route.routeMatch(), null, ImmutableList.of()));
            .put("childPolicyConfigTargetFieldName", "cluster")
                @Override
    logId = InternalLogId.allocate("xds-resolver", name);
  }
    }
      return true;

  @Override
  // Filter instances are unique per channel, and per filter (name+typeUrl).
    /** null implies non-forwarding action. */
  XdsNameResolver(
          for (int i = 0; ; i++) {
      return false;
            selectedRoute = route;
    }
      SynchronizationContext syncContext, ScheduledExecutorService scheduler,
      if (existingClusters != null) {
      xdsDependencyManager.shutdown();
        listener.onError(Status.INVALID_ARGUMENT.withDescription(
      if (traditionalCluster != null) {
   */
  }

        selectedOverrideConfigs.putAll(weightedCluster.filterConfigOverrides());
import io.grpc.internal.ObjectPool;
        AtomicInteger refCount, @Nullable String traditionalCluster,
          shouldUpdateResult = true;
        @Nullable RlsPluginConfig rlsPluginConfig, @Nullable XdsConfig.Subscription subscription) {
   * <li>Asterisk (*) is only permitted in the left-most or the right-most part of the pattern,
      ClusterRefState clusterRefState = clusterRefs.get(cluster);
    Map<String, ?> rawServiceConfig = ImmutableMap.of(
      final String finalCluster = cluster;

        return;

          routesData.add(
            }

          @Override
                  if (!committed) {
      }
        syncContext, scheduler,
      final XdsConfig xdsConfig = routingCfg.xdsConfig;
    public XdsClient returnObject(XdsClient xdsClient) {
      }
      resolveState.shutdown();
        if (timeoutNanos <= 0) {
    private Map<String, ?> toLbPolicy() {
import io.grpc.InternalConfigSelector;
    private void updateRoutes(
        "name", Collections.singletonList(Collections.emptyMap()));

                  }
        long httpMaxStreamDurationNano,
import io.grpc.ClientCall;
      }
      // uniqueName -> pluginConfig
    return xdsClient;

    }
    }
        RouteAction action = route.routeAction();
                  releaseCluster(finalCluster);
      URI targetUri, String name, @Nullable String overrideAuthority,
   * VirtualHost-level configuration for request routing.
        if (selectedRoute == null) {
      // TODO(chengyuanzhang): avoid service config generation and parsing for each call.
        ThreadSafeRandomImpl.instance, FilterRegistry.getDefaultRegistry(), bootstrapOverride,
        ) {
      xdsDependencyManager =
import io.grpc.xds.VirtualHost.Route;
      this.xdsConfig = checkNotNull(xdsConfig, "xdsConfig");
      if (retryPolicy.perAttemptRecvTimeout() != null) {
  // NamedFilterConfig.filterStateKey -> filter_instance.
        if (selectedRoute.routeAction == null) {
      }
              prefixedClusterSpecifierPluginName(action.namedClusterSpecifierPluginConfig().name());
 *
        BootstrapInfo bootstrapInfo;
    private boolean retainCluster(String cluster) {
        } else {
  private final ConcurrentMap<String, ClusterRefState> clusterRefs = new ConcurrentHashMap<>();
      ServiceConfigParser serviceConfigParser,
          filters = selectedRoute.filterChoices.get(0);
 * Copyright 2019 The gRPC Authors
      return xdsClientPool.getObject();
        public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
    resolveState = new ResolveState(ldsResourceName);
    // HostName must be at least as long as the pattern because asterisk has to
    return "cluster:" + name;

      }
    SupplierXdsClientPool(Supplier<XdsClient> xdsClientSupplier) {
      return xdsClientPool.returnObject(xdsClient);
  }
      for (String cluster : clusters) {
      updateActiveFilters(null);
      if (count == 0) {
    if (!pattern.contains("*")) {
        codes.add(code.name());
            "perAttemptRecvTimeout", Durations.toString(retryPolicy.perAttemptRecvTimeout()));
  private final ScheduledExecutorService scheduler;
    }
    // The name might have multiple slashes so encode it before verifying.
                }
        @Nullable List<NamedFilterConfig> filterConfigs,
   * case-insensitive.

              next.newCall(method, callOptionsForCluster)) {
      }

    final ImmutableList<ClientInterceptor> filterChoices;

    }
        } else if (action.namedClusterSpecifierPluginConfig() != null) {
    this.targetAuthority = targetAuthority;
      checkArgument(traditionalCluster == null ^ rlsPluginConfig == null,
    XdsClient returnObject(XdsClient xdsClient);
    // Wildcard pattern
  public String getServiceAuthority() {
    if (pattern.indexOf('*', index + 1) != -1) {
  }
    if (logger.isLoggable(XdsLogLevel.INFO)) {
        String filterKey = namedFilter.filterStateKey();
    }
          ClusterRefState newClusterRefState =
        Filter filter = activeFilters.computeIfAbsent(
        checkNotNull(filter, "activeFilters.get(%s)", filterKey);
      }
      logger.log(
            .set(InternalConfigSelector.KEY, configSelector)
   * Returns {@code true} iff {@code hostName} matches the domain name {@code pattern} with
 * @see XdsNameResolverProvider

            .put("routeLookupConfig", rlsPluginConfig.config())
    this(targetUri, targetUri.getAuthority(), name, overrideAuthority, serviceConfigParser,
      this.target = checkNotNull(target, "target");
        && (retryPolicy == null || retryPolicy.retryableStatusCodes().isEmpty())) {
    target = targetUri.toString();
    }
  private final ConfigSelector configSelector = new ConfigSelector();

  }
          bootstrapInfo = new GrpcBootstrapperImpl().bootstrap(bootstrapOverride);
      Map<String, ?> rawServiceConfig =
    public XdsClient getObject() throws XdsInitializationException {
import io.grpc.xds.Filter.NamedFilterConfig;
        filtersToShutdown.remove(filterKey);
        XdsConfig xdsConfig,
    pattern = pattern.toLowerCase(Locale.US);
            accumulator += weightedCluster.weight();
            ImmutableMap.of("cluster", traditionalCluster));

      if (httpConnectionManager == null) {
  static final class RouteData {
 *
      Object config = parsedServiceConfig.getConfig();
        logger.log(XdsLogLevel.INFO, "API Listener: httpConnectionManager does not exist.");
        MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {
import io.grpc.ForwardingClientCall.SimpleForwardingClientCall;
    checkArgument(hostName.length() != 0 && !hostName.startsWith(".") && !hostName.endsWith("."),



          for (ClusterWeight weightedCluster : action.weightedClusters()) {
    return index == pattern.length() - 1
    }
      }
                ImmutableList.of(ImmutableMap.of(XdsLbPolicies.CDS_POLICY_NAME, ImmutableMap.of(

  public void refresh() {
        @Nullable List<NamedFilterConfig> filterConfigs) {
      @Nullable Map<String, ?> bootstrapOverride,
        // Need to update at least once
 *
        ImmutableList.of(ImmutableMap.of(
      this.xdsClientSupplier = checkNotNull(xdsClientSupplier, "xdsClientSupplier");
          return new SimpleForwardingClientCall<ReqT, RespT>(
  @Override
    final RouteAction routeAction;
      xdsDependencyManager.start(this);
        } else if (action.namedClusterSpecifierPluginConfig() != null) {
      for (String cluster : addedClusters) {
  }
import com.google.gson.Gson;
            }
  private final XdsLogger logger;
        if (policy.isTerminal() && hash != null) {
        if (!Objects.equals(rlsPluginConfig, clusterRefs.get(cluster).rlsPluginConfig)) {
          routeAction == null || !filterChoices.isEmpty(),
      String cluster;
    private final Supplier<XdsClient> xdsClientSupplier;
          clusterNameMap.put(prefixedName, action.cluster());
  // called in syncContext
      updateRoutes(update, virtualHost, streamDurationNano, filterConfigs);
              .build();
            final MethodDescriptor<ReqT, RespT> method, CallOptions callOptions,
        throw new AssertionError();
    BootstrappingXdsClientPool(
import io.grpc.StatusOr;
        @Nullable Map<String, ?> bootstrapOverride,
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
    private final XdsClientPoolFactory xdsClientPoolFactory;
  @Nullable
    public XdsClient getObject() throws XdsInitializationException {
  @VisibleForTesting
      }

      @Nullable String overrideAuthority, ServiceConfigParser serviceConfigParser,
            newHash = hashFunc.hashAsciiString(value);
        this.xdsClientPool =
import io.grpc.Status.Code;
  @VisibleForTesting

      if (count < 0) {
import io.grpc.xds.client.XdsClient;
    } catch (Exception e) {
    @Nullable

          }
    if (timeoutNano != null) {
    for (String name : clusterRefs.keySet()) {
  class ResolveState implements XdsDependencyManager.XdsConfigWatcher {
        throw new XdsInitializationException("Caller failed to initialize XDS_CLIENT_SUPPLIER");
          return Result.forError(routingCfg.errorStatus);

          filterInterceptors.add(interceptor);

      rawRetryPolicy.put("initialBackoff", Durations.toString(retryPolicy.initialBackoff()));
            .build())
            filterKey, k -> provider.newInstance(namedFilter.name));
        Filter filterToShutdown = activeFilters.remove(filterKey);
      this.xdsClientPool = new SupplierXdsClientPool(xdsClientSupplierArg);

import io.grpc.Status;
      CallOptions.Key.create("io.grpc.xds.AUTO_HOST_REWRITE_KEY");
    if (listenerNameTemplate.startsWith(XDSTP_SCHEME)) {
      return new ClusterRefState(refCount, name, null, checkNotNull(subscription, "subscription"));
      }
      } else {
  /**

      return hostName.equals(pattern);
          if (value != null) {
    }
        rawRetryPolicy.put(
      for (NamedFilterConfig namedFilter : filterConfigs) {
            clusters.add(prefixedName);
            .set(XdsAttributes.XDS_CLUSTER_SUBSCRIPT_REGISTRY, resolveState.xdsDependencyManager)
    private ClientInterceptor createFilters(
  private final Args nameResolverArgs;
      if (filterConfigs == null) {
      return;
    return Collections.singletonMap(
        VirtualHost virtualHost,
            .set(XdsAttributes.XDS_CLIENT, xdsClient)
      @Override
      XdsClient xdsClient = xdsClientSupplier.get();
      Map<String, String> clusterNameMap = new HashMap<>();
    private void releaseCluster(final String cluster) {
      for (HashPolicy policy : hashPolicies) {

    }
      listener.onResult2(ResolutionResult.newBuilder()
import java.util.concurrent.ConcurrentHashMap;
    Supplier<XdsClient> xdsClientSupplierArg =
        }
      for (String cluster : deletedClusters) {
    private final @Nullable MetricRecorder metricRecorder;
        }
            if (select < accumulator) {
      // Process Route
          // Discard route
    private void cleanUpRoutes(Status error) {
        if (count == 0) {
      }
      // uniqueName -> clusterName
import com.google.common.base.Joiner;
        RlsPluginConfig rlsPluginConfig) {
          MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {
    }
import java.util.HashMap;
          || Boolean.parseBoolean(System.getenv("GRPC_XDS_EXPERIMENTAL_ENABLE_TIMEOUT"));
      }
      if (shouldUpdateResult) {
      int count = clusterRefs.get(cluster).refCount.decrementAndGet();
        if (policy.type() == HashPolicy.Type.HEADER) {
      }
    final RouteMatch routeMatch;
 * protocol to retrieve service information and produce a service config to the caller.
      if (routeAction != null && routeAction.weightedClusters() != null) {

  private final XxHash64 hashFunc = XxHash64.INSTANCE;
  private static final class SupplierXdsClientPool implements XdsClientPool {
          newHash = hashFunc.hashLong(randomChannelId);
          ImmutableList.Builder<ClientInterceptor> filterList = ImmutableList.builder();
          filters = selectedRoute.filterChoices.get(0);
            filter.buildClientInterceptor(config, overrideConfig, scheduler);
      // Not a wildcard pattern -- hostName and pattern must match exactly.
  static final CallOptions.Key<Long> RPC_HASH_KEY =
                    releaseCluster(finalCluster);
      resolveState.refresh();
        if (interceptor != null) {
import io.grpc.SynchronizationContext;
import io.grpc.xds.client.XdsLogger;
  private XdsClient xdsClient;
      xdsClient = xdsClientPool.getObject();
 * limitations under the License.
        Long newHash = null;

import io.grpc.ClientInterceptor;
import java.util.concurrent.ScheduledExecutorService;
          .setServiceConfig(emptyServiceConfig)
      Map<String, ?> lbPolicy = clusterRefs.get(name).toLbPolicy();

    if (interceptors.size() == 0) {
    private final String authority;
import io.grpc.xds.VirtualHost.Route.RouteAction;
      return next.newCall(method, callOptions);
      public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
   *
          long select = random.nextLong(totalWeight);
          clusterRefs.get(cluster).refCount.incrementAndGet();
    private StatusOr<XdsConfig> lastConfigOrStatus;
        FilterConfig overrideConfig = selectedOverrideConfigs.get(name);

        && hostName.startsWith(pattern.substring(0, pattern.length() - 1));
        } else if (policy.type() == HashPolicy.Type.CHANNEL_ID) {
    @Nullable
          "filter may be empty only for non-forwarding action");
        } else if (action.weightedClusters() != null) {
        cleanUpRoutes(updateOrStatus.getStatus());
        @Nullable MetricRecorder metricRecorder) {
      do {
      this.refCount = refCount;
    ImmutableMap.Builder<String, Object> methodConfig = ImmutableMap.builder();

    if (!XdsClient.isResourceNameValid(ldsResourceName, XdsListenerResource.getInstance().typeUrl())
import io.grpc.xds.Filter.FilterConfig;
  static final CallOptions.Key<Boolean> AUTO_HOST_REWRITE_KEY =
            parsedServiceConfig.getError().augmentDescription(
          if (RoutingUtils.matchRoute(route.routeMatch, path, headers, random)) {
  private static String prefixedClusterSpecifierPluginName(String pluginName) {
    }
          }
    final AtomicInteger refCount;
                  delegate().onClose(status, trailers);
import com.google.common.collect.ImmutableList;
 *
    }
        String prefixedName;
    } catch (IllegalArgumentException e) {
        for (String cluster : existingClusters) {
      methodConfig.put("timeout", timeout);
            .set(XdsAttributes.CALL_COUNTER_PROVIDER, callCounterProvider)
          return Result.forError(Status.UNAVAILABLE.withDescription(
      methodConfig.put("retryPolicy", rawRetryPolicy.buildOrThrow());
          clusterRefs.remove(cluster).close();
    randomChannelId = random.nextLong();
      listenerNameTemplate = authorityInfo.clientListenerResourceNameTemplate();
        String name = namedFilter.name;
    }
        }
    @Override
          clusters.add(prefixedName);
  @VisibleForTesting
              updateResolutionResult(resolveState.lastConfigOrStatus.getValue());
      stopped = true;
    // Asterisk can only match prefix or suffix.
    private Set<String> existingClusters;  // clusters to which new requests can be routed
    }
      MetricRecorder metricRecorder, Args nameResolverArgs) {
import static com.google.common.base.Preconditions.checkNotNull;
        return new PassthroughClientInterceptor();
    private final @Nullable Map<String, ?> bootstrapOverride;

      }
                  delegate().onHeaders(headers);
import java.util.Set;
        }
          new XdsDependencyManager(xdsClient, syncContext, authority, ldsResourceName,
  private volatile RoutingConfig routingConfig;

    }
            "filter choices must match size of weighted clusters");
/**
      this.routeAction = routeAction;

import io.grpc.xds.RouteLookupServiceClusterSpecifierPlugin.RlsPluginConfig;
  }


            if (clusterRefs.get(cluster).refCount.get() != 0) {
import io.grpc.xds.client.Bootstrapper.AuthorityInfo;
              cluster = prefixedClusterName(weightedCluster.name());
      for (String filterKey : filtersToShutdown) {
  }
        } else if (action.cluster() != null) {
          xdsClientPoolFactory, target, bootstrapOverride, metricRecorder);
        existingClusters = null;
            break;
        return Result.forError(
            .build();
    @Override
      RetryPolicy retryPolicy = routeAction.retryPolicy();
        FilterConfig config = namedFilter.filterConfig;
  private static String prefixedClusterName(String name) {
          "retryableStatusCodes", Collections.unmodifiableList(codes));
    }

      CallOptions.Key.create("io.grpc.xds.CLUSTER_SELECTION_KEY");
    };
 * A {@link NameResolver} for resolving gRPC target names with "xds:" scheme.
      return false;
        }
            prefixedName = prefixedClusterSpecifierPluginName(
        updateResolutionResult(xdsConfig);

            XdsConfig.Subscription subscription =
          long oldHash = hash != null ? ((hash << 1L) | (hash >> 63L)) : 0;

            }
      int count;
        filterToShutdown.close();
      existingClusters = clusters;
        } else {
    @Override
      checkNotNull(xdsClientPoolFactory, "xdsClientPoolFactory");
        syncContext.execute(new Runnable() {
  private static class ClusterRefState {
              Status.UNAVAILABLE.withDescription("Could not find xDS route matching RPC"));
        updateActiveFilters(null);
      Set<String> clusters = new HashSet<>();
    }
    this.nameResolverArgs = checkNotNull(nameResolverArgs, "nameResolverArgs");
package io.grpc.xds;
        ImmutableList<ClientInterceptor> filterChoices) {
          }
      }
      return "application/grpc";
        return;
        next = ClientInterceptors.interceptForward(next, interceptors);
    // called in syncContext
              callOptions.withOption(CLUSTER_SELECTION_KEY, finalCluster)
        int count = clusterRefs.get(cluster).refCount.decrementAndGet();
      }
    String ldsResourceName = expandPercentS(listenerNameTemplate, replacement);
    int index = pattern.indexOf('*');
        }

  }
  static final CallOptions.Key<String> CLUSTER_SELECTION_KEY =
        if (clusterRefs.containsKey(cluster)) {
      return new PassthroughClientInterceptor();
      logger.log(XdsLogLevel.INFO, "Receive XDS resource update: {0}", updateOrStatus);

      listener.onError(Status.INVALID_ARGUMENT.withDescription(
    syncContext.throwIfNotInThisSynchronizationContext();
      }
                @Override
  private final SynchronizationContext syncContext;
              };
  XdsClient getXdsClient() {
        shouldUpdateResult = true;
        RouteAction action = selectedRoute.routeAction;
      for (NamedFilterConfig namedFilter : filterConfigs) {
            .setAttributes(attrs)
      // Shutdown filters not present in current HCM.
    @Nullable
                boolean committed;
import io.grpc.xds.client.XdsLogger.XdsLogLevel;
    }
          public void run() {
            prefixedName = prefixedClusterName(weightedCluster.name());
    private ClusterRefState(
        return ImmutableMap.of("rls_experimental", rlsConfig);

            final Channel next) {
        checkArgument(
      }
  private static final class BootstrappingXdsClientPool implements XdsClientPool {
      // Make newly added clusters selectable by config selector and deleted clusters no longer
        }
import java.util.Map;
    // Pattern matches hostname if suffix matching succeeds.
    this.syncContext = checkNotNull(syncContext, "syncContext");
import io.grpc.xds.XdsNameResolverProvider.CallCounterProvider;
      return true;
            clusterRefs.remove(cluster).close();
      RoutingConfig routingCfg;
    return "cluster_specifier_plugin:" + pluginName;
      }
    }
                  ImmutableList.of(new ClusterSelectionInterceptor(), filters)))
              .setInterceptor(combineInterceptors(
      if (authorityInfo == null) {
      VirtualHost virtualHost = update.getVirtualHost();
import io.grpc.xds.client.Bootstrapper.BootstrapInfo;
        }
      }
      // them sequentially. The order is preserved.
        // the rest of the hash policies.
    static ClusterRefState forCluster(
      for (ClientInterceptor filter : filterChoices) {
          ClientInterceptor filters = createFilters(filterConfigs, virtualHost, route, null);
  private final XdsClientPool xdsClientPool;
    if (!listener.onResult2(result).isOk()) {
    private ResolveState(String ldsResourceName) {
          return Result.forError(
      this.subscription = subscription;
      return new ClusterRefState(refCount, null, rlsPluginConfig, null);
    @Nullable
                  .withOption(RPC_HASH_KEY, hash);
  private final HashMap<String, Filter> activeFilters = new HashMap<>();
                    new AtomicInteger(1), rlsPluginConfigMap.get(cluster)));
          long totalWeight = 0;
      listenerNameTemplate = bootstrapInfo.clientDefaultListenerResourceNameTemplate();
      if (stopped) {
    final Status errorStatus;
    private void updateActiveFilters(@Nullable List<NamedFilterConfig> filterConfigs) {
}
          }


    if (retryPolicy != null && !retryPolicy.retryableStatusCodes().isEmpty()) {
import static com.google.common.base.Preconditions.checkArgument;
        return;
      this.rlsPluginConfig = rlsPluginConfig;
            clusterRefs.put(
      ImmutableList<NamedFilterConfig> filterConfigs = httpConnectionManager.httpFilterConfigs();
  private final String serviceAuthority;
          existingClusters == null ? clusters : Sets.difference(clusters, existingClusters);


          routesData.add(new RouteData(route.routeMatch(), route.routeAction(), filters));
        return false;
        } else if (action.weightedClusters() != null) {

    if (index != 0 && index != pattern.length() - 1) {
        "Invalid pattern/domain name");
      FilterRegistry filterRegistry, @Nullable Map<String, ?> bootstrapOverride,
    if (headerName.endsWith(Metadata.BINARY_HEADER_SUFFIX)) {
            clusters.add(prefixedName);
        checkNotNull(filter, "filter %s", filterKey);
              "Could not route RPC to Route with non-forwarding action"));
          String value = getHeaderValue(headers, policy.headerName());
      Map<String, FilterConfig> selectedOverrideConfigs =
      this.fallbackTimeoutNano = 0;
      HttpConnectionManager httpConnectionManager = update.getListener().httpConnectionManager();

            clusterRefs.remove(cluster).close();
    if (xdsClient != null) {
        bootstrapOverride == null
        ImmutableMap<String, ?> rlsConfig = new ImmutableMap.Builder<String, Object>()
          }
    }
          Result.newBuilder()
    }
      }

import io.grpc.xds.VirtualHost.Route.RouteAction.ClusterWeight;
                "childPolicy",

 * you may not use this file except in compliance with the License.
    String listenerNameTemplate;


        RouteMatch routeMatch,
 * <p>Resolving a gRPC target involves contacting the control plane management server via xDS
      CallOptions.Key.create("io.grpc.xds.RPC_HASH_KEY");
      class ClusterSelectionInterceptor implements ClientInterceptor {

      rawRetryPolicy.put("backoffMultiplier", 2D);
     */
                action.namedClusterSpecifierPluginConfig().name());
    }
      }
      }
import io.grpc.ClientInterceptors;
import io.grpc.Metadata;
      return hash == null ? random.nextLong() : hash;
  public void shutdown() {
    serviceAuthority = checkNotNull(name, "name");

    static ClusterRefState forRlsPlugin(

  /** An ObjectPool, except it can throw an exception. */
                xdsDependencyManager.subscribeToCluster(cluster.substring("cluster:".length()));
    try {
    }
      // Updates channel's load balancing config whenever the set of selectable clusters changes.
            if (resolveState.lastConfigOrStatus.hasValue()) {
          // and preserves all of the entropy.
      updateActiveFilters(filterConfigs);
          shouldUpdateResult = true;
        return ImmutableMap.of(
  static Map<String, ?> generateServiceConfigWithMethodConfig(
      if (enableTimeout) {
        releaseCluster(cluster);
import java.util.concurrent.atomic.AtomicInteger;

import java.util.Locale;
      Metadata headers = args.getHeaders();
  }
      this.bootstrapOverride = bootstrapOverride;
          if (routeAction.autoHostRewrite()) {
    final XdsConfig.Subscription subscription;
        cleanUpRoutes(updateOrStatus.getStatus());
          shouldUpdateResult = true;
import io.grpc.xds.VirtualHost.Route.RouteAction.HashPolicy;
  static final CallOptions.Key<XdsConfig> XDS_CONFIG_CALL_OPTION_KEY =
      String timeout = timeoutNano / 1_000_000_000.0 + "s";
  @Override
  // put()/remove() must be called in SyncContext, and get() can be called in any thread.
        XdsConfig xdsConfig, long fallbackTimeoutNano, ImmutableList<RouteData> routes) {

import javax.annotation.Nullable;
import io.grpc.xds.VirtualHost.Route.RouteMatch;
     * Only one of these interceptors should be used per-RPC. There are only multiple values in the
    try {
  public void start(Listener2 listener) {
      SynchronizationContext syncContext, ScheduledExecutorService scheduler,
  private void updateResolutionResult(XdsConfig xdsConfig) {
              resolveState.cleanUpRoutes(resolveState.lastConfigOrStatus.getStatus());
    }
          }
      CallOptions.Key.create("io.grpc.xds.XDS_CONFIG_CALL_OPTION_KEY");

          }

        "Invalid host name");
   */
    RouteData(RouteMatch routeMatch, @Nullable RouteAction routeAction, ClientInterceptor filter) {
          clusterRefs.put(cluster, newClusterRefState);
    @Nullable

  private final class ConfigSelector extends InternalConfigSelector {
    public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
      rawRetryPolicy.put("maxBackoff", Durations.toString(retryPolicy.maxBackoff()));
        }
    private void close() {
    }
  static boolean matchHostName(String hostName, String pattern) {
      // Populate all clusters to which requests can be routed to through the virtual host.

    private final String target;
        // If the policy is a terminal policy and a hash has been generated, ignore
    }
        if (action.cluster() != null) {
      lastConfigOrStatus = updateOrStatus;
        }
  private interface XdsClientPool {
import java.util.function.Supplier;
          if (clusterNameMap.containsKey(cluster)) {
      listener.onError(
        RlsPluginConfig rlsPluginConfig = rlsPluginConfigMap.get(cluster);
  static final class PassthroughClientInterceptor implements ClientInterceptor {
  private final String targetAuthority;

      MetricRecorder metricRecorder, Args nameResolverArgs) {
          routesData.add(new RouteData(route.routeMatch(), route.routeAction(), filters));
      selectedOverrideConfigs.putAll(route.filterConfigOverrides());
      resolveState.xdsDependencyManager.requestReresolution();
        checkNotNull(filter, "entry in filterChoices is null");
      if (weightedCluster != null) {
      return null;
  // Clusters (with reference counts) to which new/existing requests can be/are routed.
import io.grpc.xds.VirtualHost.Route.RouteAction.RetryPolicy;
   * <p>Wildcard pattern rules:
    Iterable<String> values = headers.getAll(key);
        }
        nameResolverArgs.getArg(XdsNameResolverProvider.XDS_CLIENT_SUPPLIER);
    resolveState.start();
    final RlsPluginConfig rlsPluginConfig;
  }
import java.util.Objects;
        AtomicInteger refCount, String name, XdsConfig.Subscription subscription) {
  private static String expandPercentS(String template, String replacement) {
          }
    } else {
          hash = oldHash ^ newHash;
        @Nullable VirtualHost virtualHost,
    return values == null ? null : Joiner.on(",").join(values);
                public void onClose(Status status, Metadata trailers) {
      if (!updateOrStatus.hasValue()) {
      XdsClientPoolFactory xdsClientPoolFactory, ThreadSafeRandom random,
  private final String encodedServiceAuthority;
    }
  }
            assert cluster.startsWith("cluster:");
  XdsNameResolver(
 * Unless required by applicable law or agreed to in writing, software
        if (bootstrapOverride == null) {
            XdsLbPolicies.CDS_POLICY_NAME,
    return encodedServiceAuthority;
    logger.log(XdsLogLevel.INFO, "Shutdown");
      if (subscription != null) {
      ImmutableMap.Builder<String, Object> rawRetryPolicy = ImmutableMap.builder();
          }
        return;
    @Override
    }
              nameResolverArgs);
        }
  private final ServiceConfigParser serviceConfigParser;
      List<String> codes = new ArrayList<>(retryPolicy.retryableStatusCodes().size());
      }
  private final String overrideAuthority;
  private ResolveState resolveState;
          prefixedName = prefixedClusterName(action.cluster());
    } else {
     * list for weighted clusters, in which case the order of the list mirrors the weighted
    public XdsClient returnObject(XdsClient xdsClient) {
      RouteData selectedRoute;
            } else {
      this.filterChoices = checkNotNull(filterChoices, "filterChoices");
import io.grpc.MethodDescriptor;
import io.grpc.ForwardingClientCallListener.SimpleForwardingClientCallListener;
          if (count == 0) {
              .setConfig(config)
            }
    private RoutingConfig(
    private final XdsDependencyManager xdsDependencyManager;
import io.grpc.xds.ClusterSpecifierPlugin.PluginConfig;
    this.overrideAuthority = overrideAuthority;
import static io.grpc.xds.client.Bootstrapper.XDSTP_SCHEME;
 */
    }
    return new ClientInterceptor() {
              throw new AssertionError();
      key = Metadata.Key.of(headerName, Metadata.ASCII_STRING_MARSHALLER);
        "methodConfig", Collections.singletonList(methodConfig.buildOrThrow()));
  static boolean enableTimeout =
    // At most one asterisk (*) is allowed.
              filters = selectedRoute.filterChoices.get(i);
    void refresh() {
          timeoutNanos = routingCfg.fallbackTimeoutNano;
            if (policy.regEx() != null && policy.regExSubstitution() != null) {

      if (config == null) {
          if (rlsPluginConfigMap.containsKey(cluster)) {
      @Nullable Long timeoutNano, @Nullable RetryPolicy retryPolicy) {
        shouldUpdateResult = false;
      }
          timeoutNanos = null;
    if (xdsClientSupplierArg != null) {
              delegate().start(listener, headers);
    if (targetAuthority == null) {

     * clusters.
      return true;
                "Failed to parse service config (method config)"));
      GrpcUtil.checkAuthority(GrpcUtil.AuthorityEscaper.encodeAuthority(serviceAuthority));
import io.grpc.NameResolver;
    this.serviceConfigParser = checkNotNull(serviceConfigParser, "serviceConfigParser");
        metricRecorder, nameResolverArgs);
                }
    @Override
import io.grpc.xds.client.XdsInitializationException;
    methodConfig.put(

      rawRetryPolicy.put("maxAttempts", (double) retryPolicy.maxAttempts());
          long accumulator = 0;
    ResolutionResult result =
      if (shouldUpdateResult && routingConfig != null) {
  }
        if (routingCfg.errorStatus != null) {
    private long generateHash(List<HashPolicy> hashPolicies, Metadata headers) {
        subscription.close();
            .buildOrThrow();
        count = refCount.get();
    ImmutableMap.Builder<String, Object> childPolicy = new ImmutableMap.Builder<>();
      this.routeMatch = checkNotNull(routeMatch, "routeMatch");
          int count = clusterRefs.get(cluster).refCount.decrementAndGet();
      } while (!retainCluster(cluster));
          new HashMap<>(virtualHost.filterConfigOverrides());
      authority = overrideAuthority != null ? overrideAuthority : encodedServiceAuthority;
    this.filterRegistry = checkNotNull(filterRegistry, "filterRegistry");

            clusterNameMap.put(prefixedName, weightedCluster.name());
      XdsConfig update = updateOrStatus.getValue();
          throw new AssertionError();
    }
 * See the License for the specific language governing permissions and
      ConfigOrError parsedServiceConfig = serviceConfigParser.parseServiceConfig(rawServiceConfig);
          };
 * Licensed under the Apache License, Version 2.0 (the "License");
    private boolean stopped;
      this.routes = checkNotNull(routes, "routes");
  // https://datatracker.ietf.org/doc/html/rfc3986#section-3.2.
  private static ClientInterceptor combineInterceptors(final List<ClientInterceptor> interceptors) {
    this.random = checkNotNull(random, "random");
                  .withOption(XDS_CONFIG_CALL_OPTION_KEY, xdsConfig)
        routingCfg = routingConfig;
        Filter.Provider provider = filterRegistry.get(typeUrl);
    checkArgument(pattern.length() != 0 && !pattern.startsWith(".") && !pattern.endsWith("."),
      this.fallbackTimeoutNano = fallbackTimeoutNano;
    public Result selectConfig(PickSubchannelArgs args) {
      // Combine interceptors produced by different filters into a single one that executes
  // Encoded version of the service authority as per 
  private final long randomChannelId;
      do {
        if (timeoutNanos == null) {
            }
      }
        XdsClientPoolFactory xdsClientPoolFactory,
        updateActiveFilters(null);
      }
        }

        }
    if (headerName.equals("content-type")) {


          PluginConfig pluginConfig = action.namedClusterSpecifierPluginConfig().config();
import io.grpc.Channel;
  }
      this.xdsConfig = null;
          if (pluginConfig instanceof RlsPluginConfig) {
    }
          CallOptions callOptionsForCluster =
  }
  }
  }
import io.grpc.MetricRecorder;
          }
      final RouteAction routeAction = selectedRoute.routeAction;

      if (clusterRefState == null) {
  }
  }
        @Override
      for (Code code : retryPolicy.retryableStatusCodes()) {
import java.net.URI;
      }
      // Without addresses the default LB (normally pick_first) should become TRANSIENT_FAILURE, and
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        } else {
                  committed = true;
      AuthorityInfo authorityInfo = bootstrapInfo.authorities().get(targetAuthority);
    final XdsConfig xdsConfig;
      boolean shouldUpdateResult = existingClusters == null;
    private void shutdown() {
      return;
        if (count == 0) {
      this.metricRecorder = metricRecorder;
                cluster,
    BootstrapInfo bootstrapInfo = xdsClient.getBootstrapInfo();
      }

      return null;
    final ImmutableList<RouteData> routes;
    if (resolveState != null) {

      }
    }
    private ObjectPool<XdsClient> xdsClientPool;
      long streamDurationNano = httpConnectionManager.httpMaxStreamDurationNano();
          break;
          }
    if (index == 0 && hostName.endsWith(pattern.substring(1))) {
    }
      if (xdsClientPool == null) {
import com.google.common.annotations.VisibleForTesting;
      Map<String, RlsPluginConfig> rlsPluginConfigMap = new HashMap<>();
final class XdsNameResolver extends NameResolver {
        Filter filter = activeFilters.get(filterKey);
      for (Route route : routes) {
  @Nullable
            ClusterWeight weightedCluster = action.weightedClusters().get(i);
    return template.replace("%s", replacement);
import java.util.concurrent.ConcurrentMap;

          .build());
            xdsClientPoolFactory.getOrCreate(target, bootstrapInfo, metricRecorder);
    }

        filterConfigs = ImmutableList.of();
    }
    }
        @Nullable ClusterWeight weightedCluster) {
      this(routeMatch, routeAction, ImmutableList.of(filter));
    }

  }
        ResolutionResult.newBuilder()
      return false;

 * You may obtain a copy of the License at
          cluster = prefixedClusterName(action.cluster());
            rlsPluginConfigMap.put(prefixedName, (RlsPluginConfig) pluginConfig);
    }
            .build();
import java.util.HashSet;
        } else {
      ImmutableList.Builder<ClientInterceptor> filterInterceptors = ImmutableList.builder();

            callOptionsForCluster = callOptionsForCluster.withOption(AUTO_HOST_REWRITE_KEY, true);
        "loadBalancingConfig",
      this.traditionalCluster = traditionalCluster;
      xdsClient = xdsClientPool.returnObject(xdsClient);
    RouteData(
import com.google.common.collect.Sets;
    private final ConfigOrError emptyServiceConfig =
    }
        serviceConfigParser.parseServiceConfig(Collections.<String, Object>emptyMap());
          ClientInterceptor filters = createFilters(filterConfigs, virtualHost, route, null);
    }
import java.util.List;
        ClientInterceptor interceptor =
        return;
  private final InternalLogId logId;
          // updateRoutes() discards routes with unknown actions
          "invalid listener resource URI for service authority: " + serviceAuthority));
      this.routes = null;
        }
    }
        for (RouteData route : routingCfg.routes) {
      if (filterConfigs == null) {
    logger.log(XdsLogLevel.INFO, "Created resolver for {0}", name);
    }

        @Nullable RouteAction routeAction,
      Long hash = null;
      // selectable.
      // Update service config to include newly added clusters.
      ClientInterceptor filters;
    }

    final String traditionalCluster;
        checkNotNull(filterToShutdown, "filterToShutdown %s", filterKey);
      }
        updateResolutionResult(xdsConfig);
        Route route,

    }
 */
          // XdsRouteConfigureResource verifies the total weight will not be 0 or exceed uint32
            ImmutableMap.of("childPolicy", childPolicy.buildOrThrow()))));
      Strings.isNullOrEmpty(System.getenv("GRPC_XDS_EXPERIMENTAL_ENABLE_TIMEOUT"))
    if (resolveState != null) {
    Metadata.Key<String> key;
import io.grpc.Attributes;
  private Listener2 listener;
        return next.newCall(method, callOptions);
        });
                ClusterRefState.forCluster(
    hostName = hostName.toLowerCase(Locale.US);
            .setServiceConfig(parsedServiceConfig)
        if (action == null) {
          : new SharedXdsClientPoolProvider(),
            routeAction.weightedClusters().size() == filterChoices.size(),
    this.listener = checkNotNull(listener, "listener");
    void start() {
          existingClusters == null
        selectedRoute = null;
      Set<String> deletedClusters =
/*
import io.grpc.xds.ThreadSafeRandom.ThreadSafeRandomImpl;
      if (xdsClient == null) {
   * <ol>
    if (pattern.length() == 1) {
      routingConfig = new RoutingConfig(error);
  private final FilterRegistry filterRegistry;
      } else {
    final long fallbackTimeoutNano;
  @VisibleForTesting
            filterList.add(createFilters(filterConfigs, virtualHost, route, weightedCluster));
 *


      Set<String> addedClusters =
    // hostName and pattern are now in lower case -- domain names are case-insensitive.
                    new AtomicInteger(1), clusterNameMap.get(cluster), subscription));
          .setAttributes(Attributes.newBuilder()
        checkNotNull(provider, "provider %s", typeUrl);
      return
      AtomicInteger refCount = clusterRefState.refCount;
      this.errorStatus = checkNotNull(errorStatus, "errorStatus");
            XdsLbPolicies.CLUSTER_MANAGER_POLICY_NAME,
    this.scheduler = checkNotNull(scheduler, "scheduler");
    @Override
          generateServiceConfigWithMethodConfig(timeoutNanos, retryPolicy);
    logger = XdsLogger.withLogId(logId);
  }
  @VisibleForTesting
      childPolicy.put(name, ImmutableMap.of("lbPolicy", ImmutableList.of(lbPolicy)));
        String target,
      return xdsClient;
      rawRetryPolicy.put(
import io.grpc.LoadBalancer.PickSubchannelArgs;
            totalWeight += weightedCluster.weight();
            clusterRefs.put(
                ClusterRefState.forRlsPlugin(
    }
        String filterKey = namedFilter.filterStateKey();
    @Override
