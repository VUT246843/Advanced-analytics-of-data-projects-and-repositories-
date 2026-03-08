    }
      if (virtualHosts == null) {
        }
    }
              data = StatusOr.fromStatus(error);
    }
import com.google.common.collect.ImmutableMap;
    CdsWatcher cdsWatcher = (CdsWatcher) tracer.getWatcher(CDS_TYPE, clusterName);
  }
              tracer.getWatcher(DNS_TYPE, cdsUpdate.dnsHostName());
    return config;

    CdsWatcher(String resourceName) {
    return clusters;
 * distributed under the License is distributed on an "AS IS" BASIS,
      }
        break;

    StatusOr<XdsConfig> config = buildUpdate(
            || newUpdate.getStatus().getCode() == Status.Code.INTERNAL);
    }
  }
        for (String childCluster : cdsUpdate.prioritizedClusterNames()) {
    String resourceName = watcher.resourceName;
  }
  private interface TrackedWatcher<T> {
      implements ResourceWatcher<T>, TrackedWatcher<T> {
import io.grpc.xds.VirtualHost.Route.RouteAction.ClusterWeight;

    }
    try {
  }
      if (watcher == null) {
      return toContextStr(type.typeName(), resourceName);
        LocalityLbEndpoints.create(endpoints, 1, 0, ImmutableMap.of());
      addresses.addAll(eag.getAddresses());
    public String getServiceAuthority() {
      builder.addCluster(me.getKey(), me.getValue());

      List<VirtualHost> virtualHosts = hcm.virtualHosts();
    private StatusOr<T> data;
      clusters.put(clusterName, StatusOr.fromStatus(
    }
    }
    addWatcher(RDS_TYPE, new RdsWatcher(resourceName));
    });
          Status.INTERNAL.withDescription("Could not find dns name resolver"));
        }
      if (cancelled) {
    return typeName + " resource " + resourceName;
        Collections.singletonMap(LOGICAL_DNS_CLUSTER_LOCALITY, lbEndpoints),
  }
  private void addClusterWatcher(String clusterName) {
          Status.INTERNAL.withDescription(
      ambientError = error.withDescription(
    public void start() {
            addDnsWatcher(update.dnsHostName());
    public final TrackedWatcherTypeEnum typeEnum;
      } else {
        }
      if (httpConnectionManager == null) {
      super(XdsRouteConfigureResource.getInstance(), checkNotNull(resourceName, "resourceName"));
    private static <T> TypeWatchers<T> newTypeWatchers(TrackedWatcherType<T> type) {
    }
      LinkedHashSet<String> ancestors,
    checkState(this.xdsConfigWatcher == null, "dep manager may not be restarted");

  private static final class FailingNameResolver extends NameResolver {
 * referenced resources or updates the XdsConfig and notifies the XdsConfigWatcher.  Each instance
 * maintains the watchers for the xds resources and when an update is received, it either requests
    } catch (URISyntaxException e) {
      if (missingResult()) {
  }
  @VisibleForTesting
      }
      subscriptions.clear();
    this.xdsConfigWatcher = checkNotNull(xdsConfigWatcher, "xdsConfigWatcher");

  }
        nameResolverArgs.getNameResolverRegistry().getProviderForScheme("dns");
        continue;
      return "bug-if-you-see-this-authority";
    }
      if (action.cluster() != null) {
import com.google.common.annotations.VisibleForTesting;
  private <T extends ResourceUpdate> void addWatcher(
            // gRFC A37 says: If any of a CDS policy's watchers reports that the resource does not
        return null;
    if (!statusOrRdsUpdate.hasValue()) {

  }
    return subscription;

  static boolean enableLogicalDns = true;
    XdsListenerResource.LdsUpdate ldsUpdate = ldsWatcher.getData().getValue();
      public void onResult(final NameResolver.ResolutionResult resolutionResult) {

        syncContext.execute(new Runnable() {
      return data;
  private static final TrackedWatcherType<XdsListenerResource.LdsUpdate> LDS_TYPE =
  }
        TypeWatchers<?> orig = resourceWatchers.get(key);
      if (rdsName == null) {
        for (ClusterWeight weighedCluster : action.weightedClusters()) {
            // that was not originally implemented in gRPC Java. So we're keeping Java's old


  // DNS-resolved endpoints do not have the definition of the locality it belongs to, just hardcode
            if (cancelled) {
      @SuppressWarnings("unchecked")
  }
          child = new EndpointConfig(edsWatcher.getData());
      }
      return StatusOr.fromStatus(dnsData.getStatus());
      return getData();
      return new FailingNameResolver(
              "Aggregate cluster cycle detected: " + ancestors)));

    }
            // DnsNameResolver cannot distinguish between address-not-found and transient errors.
      }
      XdsClient xdsClient,
      xdsClient.cancelXdsResourceWatch(type, resourceName, this);
    public TrackedWatcherType(TrackedWatcherTypeEnum typeEnum) {
      if (cancelled) {
        updateRoutes(virtualHosts);
    syncContext.execute(() -> addWatcher(LDS_TYPE, new LdsWatcher(listenerName)));
    private boolean cancelled;
    @Nullable
    public void subscribeToChildren(RdsUpdate update) {
import com.google.common.collect.ImmutableList;

        // bug
    }
      boolean changed = false; // Help out the GC by preferring old objects
    /**

  }
      TypeWatchers<?> typeWatchers = resourceWatchers.get(watcherType.typeEnum);
    builder.setVirtualHost(activeVirtualHost);
      maybePublishConfig();
      public Status onResult2(final NameResolver.ResolutionResult resolutionResult) {
            if (!hasDataValue()) {

    checkNotNull(subscription, "subscription");
        for (TrackedWatcher<?> watcher : watchers.watchers.values()) {
      }

      resourceWatchers.clear();
      @Override


    if (provider == null) {
      return StatusOr.fromStatus(Status.UNAVAILABLE.withDescription(
   * For all logical dns clusters refresh their results.
    WatcherTracer tracer = new WatcherTracer(resourceWatchers);
          update.prioritizedClusterNames()

  private static class TypeWatchers<T> {

  }
      if (update.hasValue()) {

          clusters.add(weighedCluster.name());
    }
          child = new EndpointConfig(StatusOr.fromStatus(
      if (cancelled) {
import static com.google.common.base.Preconditions.checkNotNull;
    private final NameResolver resolver;
    StatusOr<RdsUpdate> statusOrRdsUpdate = routeSource.getRdsUpdate();
        || (newUpdate.getStatus().getCode() == Status.Code.UNAVAILABLE

    }
        data = StatusOr.fromStatus(translatedStatus);
    }
    RdsUpdateSupplier routeSource = ((LdsWatcher) ldsWatcher).getRouteSource(tracer);
        }
      if (httpConnectionManager == null) {
      resolver.start(new NameResolverListener());
            // But there's currently disagreement about whether that is actually what we want, and
      addConfigForCluster(clusters, subscription.getClusterName(), ancestors, tracer);
    private RdsWatcher getRdsWatcher(XdsListenerResource.LdsUpdate update, WatcherTracer tracer) {

import io.grpc.EquivalentAddressGroup;

  private void addEdsWatcher(String edsServiceName) {
        return this;
      this.watcherType = checkNotNull(watcherType, "watcherType");
          orig.watchers.get(name).close();
final class XdsDependencyManager implements XdsConfig.XdsClusterSubscriptionRegistry {
      }
      }
    }
    RdsUpdate rdsUpdate = statusOrRdsUpdate.getValue();
    LDS, RDS, CDS, EDS, DNS
        return null;
            // hasDataValue(); pass it as the note instead
  private static final TrackedWatcherType<RdsUpdate> RDS_TYPE =
          if (used.watchers.containsKey(name)) {
      return getData() == null;
    }
    this.dataPlaneAuthority = checkNotNull(dataPlaneAuthority, "dataPlaneAuthority");
    }
      }

      return clusterName;
    public void close() {

                toContextString(),
        ancestors.add(clusterName);
    public StatusOr<RdsUpdate> getRdsUpdate() {
          break;
    }

      TrackedWatcherType<T> watcherType, XdsWatcherBase<T> watcher) {
      return data;
      if (!hasDataValue()) {
    }
        return StatusOr.fromStatus(Status.UNAVAILABLE.withDescription("Not yet loaded"));
    public void refresh() {
        break;
    return " nodeID: " + xdsClient.getBootstrapInfo().node().getId();
  private enum TrackedWatcherTypeEnum {
      if (!subscriptions.remove(subscription)) {
import io.grpc.xds.client.Locality;

  private class RdsWatcher extends XdsWatcherBase<RdsUpdate> implements RdsUpdateSupplier {
    }
    NameResolver bareResolver = provider.newNameResolver(uri, nameResolverArgs);
        return;
      } else {
    @Override
          child = new EndpointConfig(StatusOr.fromStatus(Status.INTERNAL.withDescription(

      }
  private String nodeInfo() {
        clusters.add(action.cluster());

    public String toContextString() {
      }
    checkState(this.xdsConfigWatcher != null, "dep manager must first be started");
import java.util.List;
      this.clusterName = checkNotNull(clusterName, "clusterName");
      HttpConnectionManager httpConnectionManager = update.httpConnectionManager();
import io.grpc.xds.Endpoints.LocalityLbEndpoints;

    @Nullable
    }
  private static final Locality LOGICAL_DNS_CLUSTER_LOCALITY = Locality.create("", "", "");
            tracer.getWatcher(EDS_TYPE, cdsWatcher.getEdsServiceName());
      new TrackedWatcherType<>(TrackedWatcherTypeEnum.RDS);
      releaseSubscription(this);
      checkNotNull(status, "status");
    if (clusters.containsKey(clusterName)) {
   * the watchers.

      return;
          TrackedWatcher<List<EquivalentAddressGroup>> dnsWatcher =
    }
      return httpConnectionManager.rdsName();
      return StatusOr.fromValue(new RdsUpdate(virtualHosts));
  private abstract class XdsWatcherBase<T extends ResourceUpdate>
        case LOGICAL_DNS:
      return Collections.emptySet();
        return;
  StatusOr<XdsConfig> buildUpdate() {
        addRdsWatcher(rdsName);
      default:
    public void close() {
  private final NameResolver.Args nameResolverArgs;
  }
      String listenerName,
  public static String toContextStr(String typeName, String resourceName) {
  private final String listenerName;
    }
   */
    StatusOr<T> getData();
  }
            String.format("Error retrieving %s: %s. Details: %s%s",
      checkArgument(!status.isOk(), "Status must not be OK");

    if (!ldsWatcher.getData().hasValue()) {
      assert rdsWatcher != null;
      resourceWatchers.put(watcherType.typeEnum, typeWatchers);
    NameResolverProvider provider =
      SynchronizationContext syncContext,
    private XdsWatcherBase(XdsResourceType<T> type, String resourceName) {
      for (TrackedWatcherTypeEnum key : resourceWatchers.keySet()) {
      for (TypeWatchers<?> watchers : resourceWatchers.values()) {
      return rdsWatcher;
            // TODO: Once the resolution note API is available, don't throw away the error if
        new XdsConfig.XdsClusterConfig(clusterName, cdsUpdate, child)));
      return new FailingNameResolver(
              "Unknown type in cluster " + clusterName + " " + cdsUpdate.clusterType())));

    }
 */
      if (missingResult()) {
      new TrackedWatcherType<>(TrackedWatcherTypeEnum.EDS);
  }
    switch (cdsUpdate.clusterType()) {
    String getClusterName() {
    XdsClusterResource.CdsUpdate cdsUpdate = cdsWatcherDataOr.getValue();
  }
    @Override
      }

      if (cancelled) {
      this.resourceName = checkNotNull(resourceName, "resourceName");
    clusters.put(clusterName, StatusOr.fromValue(
  }
import io.grpc.xds.XdsClusterResource.CdsUpdate.ClusterType;
import java.util.ArrayList;
      clusters.put(clusterName, StatusOr.fromStatus(
        return StatusOr.fromStatus(getData().getStatus());
    syncContext.execute(() -> {
            Status.UNAVAILABLE.withDescription("Not an API listener" + nodeInfo()));

            }
    @SuppressWarnings("unused")
    default boolean hasDataValue() {
 *
      new TrackedWatcherType<>(TrackedWatcherTypeEnum.DNS);
    StatusOr<XdsClusterResource.CdsUpdate> cdsWatcherDataOr = cdsWatcher.getData();

 * You may obtain a copy of the License at
    });
    }
        } else {
    }
        return StatusOr.fromStatus(Status.UNAVAILABLE.withDescription("Not yet loaded"));
    @SuppressWarnings("unchecked")
import io.grpc.internal.RetryingNameResolver;
 * See the License for the specific language governing permissions and
    checkNotNull(clusterName, "clusterName");

      if (hcm == null) {
  }
  private class EdsWatcher extends XdsWatcherBase<XdsEndpointResource.EdsUpdate> {
    }
      new TrackedWatcherType<>(TrackedWatcherTypeEnum.CDS);
            leafNames.addAll(((AggregateConfig) children).getLeafNames());
    addWatcher(EDS_TYPE, new EdsWatcher(edsServiceName));
    });

                status.getDescription() != null ? status.getDescription() : "",
    }
              error.getCode(),
      }
        // be easily implemented with getRdsWatcher().getRdsUpdate(), but getting here is likely a
      implements RdsUpdateSupplier {
import io.grpc.Status;


    LocalityLbEndpoints lbEndpoints =
    TypeWatchers<?> typeWatchers = resourceWatchers.get(watcherType.typeEnum);
      assert typeWatchers.watcherType == watcherType;
        child = new EndpointConfig(StatusOr.fromStatus(Status.UNAVAILABLE.withDescription(
import java.util.Map;
      assert cdsUpdate.clusterType() == ClusterType.EDS;
  private static final TrackedWatcherType<XdsClusterResource.CdsUpdate> CDS_TYPE =
  private class LdsWatcher extends XdsWatcherBase<XdsListenerResource.LdsUpdate>
    if (activeVirtualHost == null) {
    public void subscribeToChildren(XdsListenerResource.LdsUpdate update) {
  private void updateRoutes(List<VirtualHost> virtualHosts) {
    @Override
        resourceWatchers.putAll(usedWatchers);
        return null;
        edsServiceName = cdsUpdate.clusterName();
    ClusterSubscription subscription = new ClusterSubscription(clusterName);
import java.util.LinkedHashSet;

              error.getDescription() != null ? error.getDescription() : "",
    public FailingNameResolver(Status status) {
    syncContext.execute(() -> {
     * An updated XdsConfig or RPC-safe Status. The status code will be either UNAVAILABLE or
        if (edsWatcher != null) {
    }
import io.grpc.xds.client.XdsClient.ResourceWatcher;
import io.grpc.xds.client.XdsClient;
    if (clusters.containsKey(clusterName)) {
    @Override
  }
        if (cancelled) {
        case AGGREGATE:
import java.util.Collections;
  }
  }
  private static Set<String> getClusterNamesFromVirtualHost(VirtualHost virtualHost) {

        return StatusOr.fromStatus(Status.INTERNAL.withDescription("Routes are in RDS, not LDS"));
      String rdsName = getRdsName(update);
        return this;
    @Override
  private StatusOr<XdsConfig> lastUpdate = null;
import io.grpc.StatusOr;
    }
    private StatusOr<List<EquivalentAddressGroup>> data;
      this.resolver = createNameResolver(dnsHostName, nameResolverArgs);
      cancelled = true;
    private final String clusterName;
      }
          }
    public StatusOr<RdsUpdate> getRdsUpdate() {
      public void onError(final Status error) {
     */
      @Override
    if (getWatchers(EDS_TYPE).containsKey(edsServiceName)) {

          } else {
      TrackedWatcher<T> watcher = tTypeWatchers.watchers.get(name);
   */
 *
    builder.setRoute(rdsUpdate);
    XdsConfig.XdsConfigBuilder builder = new XdsConfig.XdsConfigBuilder();
import static com.google.common.base.Preconditions.checkArgument;

import io.grpc.NameResolver;
  }
      }
  /** State for tracing garbage collector. */
      for (Map.Entry<TrackedWatcherTypeEnum, TypeWatchers<?>> me : resourceWatchers.entrySet()) {
          watcher.close();
      // If a cycle is detected, we'll have detected it while recursing, so now there will be a key

    }
      String dataPlaneAuthority,
    }
              toContextString(),

  }

 * Copyright 2024 The gRPC Authors
      }
        RoutingUtils.findVirtualHostForHostName(rdsUpdate.virtualHosts, dataPlaneAuthority);
    private final Status status;
  private static StatusOr<XdsEndpointResource.EdsUpdate> dnsToEdsUpdate(
      super(XdsClusterResource.getInstance(), checkNotNull(resourceName, "resourceName"));
            // Assume it is a transient error.
    }
      @SuppressWarnings("unchecked")

      List<VirtualHost> virtualHosts;
        return this;
  }
  private void maybePublishConfig() {
      new TrackedWatcherType<>(TrackedWatcherTypeEnum.LDS);
    }
        }
    }
      return;
        }
    @Override



/*
    private final XdsResourceType<T> type;
              maybePublishConfig();
    }

    return tTypeWatchers.watchers;

      }
      String clusterName,
      }
    }
    }
    public StatusOr<T> getData() {
      return;
      String error = "Failed to find virtual host matching hostname: " + dataPlaneAuthority;
      WatcherTracer tracer) {
  // to an empty locality.
        // preserves the priority across all aggregate clusters
import javax.annotation.Nullable;
  private final Map<TrackedWatcherTypeEnum, TypeWatchers<?>> resourceWatchers =
    @Nullable
      return;
    final TrackedWatcherType<T> watcherType;
  }
      }

    for (Map.Entry<String, StatusOr<XdsConfig.XdsClusterConfig>> me : clusters.entrySet()) {

    if (typeWatchers == null) {
import io.grpc.xds.client.XdsResourceType;
      return data != null && data.hasValue();
          return Status.OK;
      Map<String, StatusOr<XdsConfig.XdsClusterConfig>> clusters,
    xdsConfigWatcher.onUpdate(lastUpdate);
    if (waitingOnResource) {
            continue;
        }
  private final XdsClient xdsClient;
          Status.INTERNAL.withDescription("Bug, invalid URI creation: " + dnsHostName)
    // Key is resource name
            .withCause(e));
    }
    private final String resourceName;


      VirtualHost.Route.RouteAction action = route.routeAction();
    // Iterate watchers and build the XdsConfig
    this.syncContext = checkNotNull(syncContext, "syncContext");
      }
        if (enableLogicalDns) {
    assert typeWatchers.watcherType == watcherType;
    }
    if (routeSource == null) {
      }
    }
    @Override
    private LdsWatcher(String resourceName) {
    private EdsWatcher(String resourceName) {
    public void start(Listener2 listener) {
        maybePublishConfig();
    this.nameResolverArgs = checkNotNull(nameResolverArgs, "nameResolverArgs");
    public StatusOr<List<EquivalentAddressGroup>> getData() {
      if (virtualHosts != null) {
 * Licensed under the Apache License, Version 2.0 (the "License");
    tracer.closeUnusedWatchers();
    VirtualHost virtualHost =
  }
  public void requestReresolution() {
    boolean waitingOnResource = resourceWatchers.values().stream()
}
          StatusOr<XdsConfig.XdsClusterConfig> config = clusters.get(childCluster);
  }

      if (rdsName != null) {
              Status.INTERNAL.withDescription("Logical DNS in dependency manager unsupported")));
      return;
        subscription.closed = true;
    boolean cancelled;
            // TRANSIENT_FAILURE if it has never passed a config to its child.

      updateRoutes(update.virtualHosts);
        DnsWatcher dnsWatcher = (DnsWatcher) watcher;
    syncContext.throwIfNotInThisSynchronizationContext();
  private void addRdsWatcher(String resourceName) {
  }
  public void start(XdsConfigWatcher xdsConfigWatcher) {
    for (VirtualHost.Route route : virtualHost.routes()) {
          }
    List<SocketAddress> addresses = new ArrayList<>();
        usedWatchers.put(me.getKey(), newTypeWatchers(me.getValue().watcherType));
      } else if (action.weightedClusters() != null) {
    if (Objects.equals(newUpdate, lastUpdate)) {
    }
    });
      listener.onError(status);
      this.resourceWatchers = resourceWatchers;
    final Map<String, TrackedWatcher<T>> watchers = new HashMap<>();
      }
  }

    @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        "fakeEds_logicalDns",
  }
    Map<String, StatusOr<XdsConfig.XdsClusterConfig>> clusters = new HashMap<>();
        for (String name : orig.watchers.keySet()) {
    XdsResourceType<T> type = watcher.type;
      if (!getData().hasValue()) {
 * This class acts as a layer of indirection between the XdsClient and the NameResolver. It
    protected abstract void subscribeToChildren(T update);
    public void subscribeToChildren(XdsEndpointResource.EdsUpdate update) {}
  private void addDnsWatcher(String dnsHostName) {
            // exist the policy should report that it is in TRANSIENT_FAILURE. If any of the
    syncContext.execute(() -> {
    public void onResourceChanged(StatusOr<T> update) {
  private static void addConfigForCluster(
      new EnumMap<>(TrackedWatcherTypeEnum.class);
  private <T> Map<String, TrackedWatcher<T>> getWatchers(TrackedWatcherType<T> watcherType) {
    @Nullable
    newClusters.forEach((cluster) -> addClusterWatcher(cluster));

    if (getWatchers(CDS_TYPE).containsKey(clusterName)) {
    }
    default boolean missingResult() {
  }
  private static final int MAX_CLUSTER_RECURSION_DEPTH = 16; // Specified by gRFC A37
      return (RdsWatcher) tracer.getWatcher(RDS_TYPE, rdsName);
    if (getWatchers(DNS_TYPE).containsKey(dnsHostName)) {
    boolean closed; // Accessed from syncContext
          }
  public interface XdsConfigWatcher {
      }
          changed = true;
    public void subscribeToChildren(XdsClusterResource.CdsUpdate update) {

 */
          if (enableLogicalDns) {
      }
        // TCP listener. Unsupported config
  private void releaseSubscription(ClusterSubscription subscription) {

    private class NameResolverListener extends NameResolver.Listener2 {
          "Bug: No route source found for listener " + dataPlaneAuthority));
            continue;
      return watcher;
  private static final TrackedWatcherType<List<EquivalentAddressGroup>> DNS_TYPE =
    syncContext.execute(() -> {
  private XdsConfigWatcher xdsConfigWatcher;
import java.util.Objects;
      maybePublishConfig();
    assert newUpdate.hasValue()
    public <T> TrackedWatcher<T> getWatcher(TrackedWatcherType<T> watcherType, String name) {
      }
      if (changed) {
  private final SynchronizationContext syncContext;
      switch (update.clusterType()) {
  public void shutdown() {
    @Override
        subscribeToChildren(update.getValue());

 *
        = tracer.getWatcher(LDS_TYPE, listenerName);
    public ClusterSubscription(String clusterName) {
    }
    }
    public WatcherTracer(Map<TrackedWatcherTypeEnum, TypeWatchers<?>> resourceWatchers) {
        // Re-inserting a present element into a LinkedHashSet does not reorder the entries, so it
    DnsWatcher watcher = new DnsWatcher(dnsHostName, nameResolverArgs);

    void close();
    @Override
    URI uri;
      subscription.closed = true;
    }
    @Override
      return;
      }
    TypeWatchers(TrackedWatcherType<T> watcherType) {
      @SuppressWarnings("NonApiType") // Need order-preserving set for errors

    for (EquivalentAddressGroup eag : dnsData.getValue()) {
        .flatMap(typeWatchers -> typeWatchers.watchers.values().stream())
import java.net.URI;
    LinkedHashSet<String> ancestors = new LinkedHashSet<>();
        case EDS:
      addConfigForCluster(clusters, cluster, ancestors, tracer);
    if (virtualHost == null) {
    EquivalentAddressGroup eag = new EquivalentAddressGroup(addresses);
    }

  private final class ClusterSubscription implements XdsConfig.Subscription {
      RdsWatcher rdsWatcher = getRdsWatcher(getData().getValue(), tracer);
      XdsClusterResource.CdsUpdate cdsUpdate = getData().getValue();
      usedTypeWatchers.watchers.put(name, watcher);
    if (getWatchers(RDS_TYPE).containsKey(resourceName)) {
 * applies to a single data plane authority.

          Status.INTERNAL.withDescription("Recursion limit reached: " + ancestors)));
        LinkedHashSet<String> leafNames = new LinkedHashSet<String>();
    @Override

import java.net.URISyntaxException;
    this.listenerName = checkNotNull(listenerName, "listenerName");
    public void onAmbientError(Status error) {
      }
  }
      @Override
  private final class DnsWatcher implements TrackedWatcher<List<EquivalentAddressGroup>> {
        });
  }
      ambientError = null;

      String edsServiceName = cdsUpdate.edsServiceName();
import java.net.SocketAddress;
     * INTERNAL.
    // start the ball rolling
  /**

        new ArrayList<>()));
import io.grpc.xds.XdsConfig.XdsClusterConfig.EndpointConfig;
  XdsDependencyManager(
      return;
      return new FailingNameResolver(
    }
      if (virtualHosts != null) {
    Set<String> clusters = new HashSet<>();

      }
import io.grpc.NameResolverProvider;
      case EDS:
  private final Set<ClusterSubscription> subscriptions = new HashSet<>();
      if (typeWatchers == null) {
      NameResolver.Args nameResolverArgs) {
      WatcherTracer tracer,
 * limitations under the License.
      return StatusOr.fromStatus(statusOrRdsUpdate.getStatus());

      uri = new URI("dns", "", "/" + dnsHostName, null);
      return;
    public void close() {
              return;
   * Check if all resources have results, and if so, generate a new XdsConfig and send it to all
    }
        return;
      }
            // watchers reports a transient ADS stream error, the policy should report that it is in
          String.format("Ambient error for %s: %s. Details: %s%s",


    if (!dnsData.hasValue()) {
    private Status ambientError;
    getWatchers(watcherType).put(resourceName, watcher);
          if (children instanceof AggregateConfig) {
    if (bareResolver == null) {
      TypeWatchers<T> tTypeWatchers = (TypeWatchers<T>) typeWatchers;

    void onUpdate(StatusOr<XdsConfig> config);
      cancelled = true;
import static com.google.common.base.Preconditions.checkState;
    }

    }
        return; // shutdown() called
import io.grpc.xds.XdsRouteConfigureResource.RdsUpdate;

      return;
    return RetryingNameResolver.wrap(bareResolver, nameResolverArgs);
  }
    StatusOr<XdsConfig> newUpdate = buildUpdate();
      }
        // Code shouldn't trigger this case, as it should be calling RdsWatcher instead. This would
        ancestors.remove(clusterName);
              nodeInfo()));
    }
    builder.setListener(ldsUpdate);
      return StatusOr.fromStatus(ldsWatcher.getData().getStatus());

          if (!config.hasValue()) {
            leafNames.add(childCluster);

    @Override
      String dataPlaneAuthority,
          break;
    private String getRdsName(XdsListenerResource.LdsUpdate update) {

            }
      return StatusOr.fromStatus(Status.UNAVAILABLE.withDescription(
    if (ldsWatcher == null) {

    }
      // present. We don't want to overwrite it with a non-error value.
  private static NameResolver createNameResolver(

 *     http://www.apache.org/licenses/LICENSE-2.0
    @Nullable
          addEdsWatcher(getEdsServiceName());
    }
        return StatusOr.fromStatus(
        virtualHosts = httpConnectionManager.virtualHosts();
      super(XdsEndpointResource.getInstance(), checkNotNull(resourceName, "resourceName"));

    xdsClient.watchXdsResource(type, resourceName, watcher, syncContext);
  @Override
  private interface RdsUpdateSupplier {
import java.util.HashMap;
      this.type = checkNotNull(type, "type");

        default:
    }
import java.util.EnumMap;
import java.util.HashSet;
    TypeWatchers<T> tTypeWatchers = (TypeWatchers<T>) typeWatchers;
      super(XdsListenerResource.getInstance(), resourceName);
      if (hcm == null) {
  private static StatusOr<XdsConfig> buildUpdate(
    StatusOr<RdsUpdate> getRdsUpdate();
        Endpoints.LbEndpoint.create(eag, 1, true, dnsHostName, ImmutableMap.of()));
    @Override
          addConfigForCluster(clusters, childCluster, ancestors, tracer);
    }
    }
              .forEach(name -> addClusterWatcher(name));
  }
      this.status = status;
 * Unless required by applicable law or agreed to in writing, software
        } else {
    }
          public void run() {

        RoutingUtils.findVirtualHostForHostName(virtualHosts, dataPlaneAuthority);

    public RdsUpdateSupplier getRouteSource(WatcherTracer tracer) {
import java.util.Set;
    }
        Status translatedStatus = Status.UNAVAILABLE.withDescription(
    private final Map<TrackedWatcherTypeEnum, TypeWatchers<?>> usedWatchers;
    if (ancestors.contains(clusterName)) {
    }


      String listenerName,
        return;
      HttpConnectionManager hcm = getData().getValue().httpConnectionManager();

      if (getWatchers(LDS_TYPE).isEmpty()) {
    getWatchers(DNS_TYPE).put(dnsHostName, watcher);
      resolver.refresh();
              "EDS resource not found for cluster " + clusterName)));
    @Override
      }

      this.usedWatchers = new EnumMap<>(TrackedWatcherTypeEnum.class);
  private class CdsWatcher extends XdsWatcherBase<XdsClusterResource.CdsUpdate> {
        Status status = update.getStatus();
                status.getCode(),
    VirtualHost activeVirtualHost =
        return null;
import io.grpc.xds.XdsConfig.XdsClusterConfig.AggregateConfig;
    for (ClusterSubscription subscription : subscriptions) {
        return resolutionResult.getAddressesOrError().getStatus();
        TypeWatchers<?> used = usedWatchers.get(key);
    @Override
      return;
      String dnsHostName,

    watcher.start();
    }
          break;
            //
    if (ancestors.size() > MAX_CLUSTER_RECURSION_DEPTH) {
          @Override
      String rdsName = getRdsName(update);
    TrackedWatcher<XdsListenerResource.LdsUpdate> ldsWatcher
    }
          }

    for (String cluster : getClusterNamesFromVirtualHost(activeVirtualHost)) {
        syncContext.execute(() -> onResult2(resolutionResult));
      NameResolver.Args nameResolverArgs) {
  @SuppressWarnings("UnusedTypeParameter")

      Set<ClusterSubscription> subscriptions) {
      return edsServiceName;

                nodeInfo()));
      }
    }
        tracer, listenerName, dataPlaneAuthority, subscriptions);
    }
        child = new AggregateConfig(ImmutableList.copyOf(leafNames));
      case AGGREGATE:
          "Bug: No listener watcher found for " + listenerName));
      TypeWatchers<T> usedTypeWatchers = (TypeWatchers<T>) usedWatchers.get(watcherType.typeEnum);
  private final String dataPlaneAuthority;
      for (TrackedWatcher<List<EquivalentAddressGroup>> watcher : getWatchers(DNS_TYPE).values()) {
    Set<String> newClusters = getClusterNamesFromVirtualHost(virtualHost);
      this.typeEnum = checkNotNull(typeEnum, "typeEnum");
/**
    return StatusOr.fromValue(new XdsEndpointResource.EdsUpdate(
      HttpConnectionManager hcm = getData().getValue().httpConnectionManager();
    // Get all cluster names to which requests can be routed through the virtual host.
      if (subscription.closed) {
      StatusOr<T> data = getData();
  }
import static io.grpc.xds.client.XdsClient.ResourceUpdate;
    public void closeUnusedWatchers() {
        .anyMatch(TrackedWatcher::missingResult);
      case LOGICAL_DNS:
    private final Map<TrackedWatcherTypeEnum, TypeWatchers<?>> resourceWatchers;
      resolver.shutdown();
      }

            // cycle).
        data = update;
    XdsConfig.XdsClusterConfig.ClusterChild child;



      subscriptions.add(subscription);

import io.grpc.SynchronizationContext;



    return StatusOr.fromValue(builder.build());
          }
    @Nullable
    public DnsWatcher(String dnsHostName, NameResolver.Args nameResolverArgs) {
    public String getEdsServiceName() {
 * you may not use this file except in compliance with the License.
      addClusterWatcher(clusterName);
    if (!cdsWatcherDataOr.hasValue()) {
    /** Shut down unused watchers. */
      }
  /**

        break;

            leafNames.add(childCluster);
    }
      }
      return; // shutdown() called

      return StatusOr.fromStatus(Status.UNAVAILABLE.withDescription(error));
        // TCP listener. Unsupported config
          XdsConfig.XdsClusterConfig.ClusterChild children = config.getValue().getChildren();
    // Create a config and discard any watchers not accessed
        return;
    }
      HttpConnectionManager httpConnectionManager = update.httpConnectionManager();
        return; // shutdown() called
        virtualHosts = Collections.emptyList(); // Not null, to not delegate to RDS

        data = resolutionResult.getAddressesOrError();
          child = new EndpointConfig(dnsToEdsUpdate(dnsWatcher.getData(), cdsUpdate.dnsHostName()));


    public RdsWatcher(String resourceName) {
      if (action == null) {
      return new TypeWatchers<T>(type);
    lastUpdate = newUpdate;
  }

    syncContext.throwIfNotInThisSynchronizationContext();
    syncContext.throwIfNotInThisSynchronizationContext();
    List<Endpoints.LbEndpoint> endpoints = ImmutableList.of(
      if (edsServiceName == null) {
    }
      typeWatchers = new TypeWatchers<T>(watcherType);
      StatusOr<List<EquivalentAddressGroup>> dnsData, String dnsHostName) {
    if (getWatchers(LDS_TYPE).isEmpty()) {
          Status.INTERNAL.withDescription("DNS name resolver provider returned null: " + uri));

            // behavior for now and only failing the "leaves" (which is a bit arbitrary for a
    public void shutdown() {}
        TrackedWatcher<XdsEndpointResource.EdsUpdate> edsWatcher =

      clusters.put(clusterName, StatusOr.fromStatus(cdsWatcherDataOr.getStatus()));
      return;
    addWatcher(CDS_TYPE, new CdsWatcher(clusterName));


        dnsWatcher.refresh();
    }

  private static final class TrackedWatcherType<T> {
    this.xdsClient = checkNotNull(xdsClient, "xdsClient");
  public XdsConfig.Subscription subscribeToCluster(String clusterName) {
  private static final class WatcherTracer {
      List<VirtualHost> virtualHosts = hcm.virtualHosts();
package io.grpc.xds;
  private static final TrackedWatcherType<XdsEndpointResource.EdsUpdate> EDS_TYPE =
      }
