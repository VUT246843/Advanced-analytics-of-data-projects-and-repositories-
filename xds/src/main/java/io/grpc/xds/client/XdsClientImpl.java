          subscribedResourceTypeUrls.put(type.typeUrl(), type);

    metricReporter.reportResourceUpdates(Long.valueOf(parsedResources.size()),
      subscriber.onError(
          cpc, authority);
      if (getServerInfos(authority) == null) {
  private final ScheduledExecutorService timeService;
        }
          + ", data=" + data
        StatusOr<T> update = StatusOr.fromStatus(status);
      if (activatedCpClients.values().stream().noneMatch(list -> list.contains(cpc))) {
          watchers.get(watcher).execute(() -> {

  public void startMissingResourceTimers(Collection<String> resourceNames,
    private ScheduledHandle respTimer;
    if (errors.isEmpty()) {
import java.io.IOException;
          if (processingTracker != null) {
          }
    for (Map.Entry<String, ResourceSubscriber<?>> entry : subscribedResources.entrySet()) {
      new Thread.UncaughtExceptionHandler() {
    ResourceSubscriber(XdsResourceType<T> type, String resource) {
  }
      if (!absent) {
      }
  @Override
          } finally {
    }
      ResourceSubscriber<?> subscriber = subscriberMap.get(resourceName);
    List<ControlPlaneClient> controlPlaneClients = activatedCpClients.get(authority);

      getSubscribedResourcesMetadataSnapshot() {
      ControlPlaneClient cpc = serverCpClientMap.get(serverInfo);
    @Nullable
  }
    syncContext.execute(new Runnable() {
    }
      }
              }
          ? getResourceKeys(xdsResourceType)
          serverInfo.target(), e.getMessage());
      AuthorityInfo authorityInfo = bootstrapInfo.authorities().get(authority);

          if (controlPlaneClients != null) {
  public <T extends ResourceUpdate> void cancelXdsResourceWatch(XdsResourceType<T> type,
    }
        return; // Not considered an error
      // Handle data errors (resource deletions) based on fail_on_data_errors server feature.
        } else {
  @Override
    throw new IOException("All xds transports for authority " + authority + " are in backoff");
  }
    public void handleStreamClosed(Status status, boolean shouldTryFallback) {
        respTimer.cancel();
            if (isShutdown) {
        "Received {0} Response version {1} nonce {2}. Parsed resources: {3}",
  private final XdsLogger logger;
        target, authoritiesForCpc);
      throw new IllegalArgumentException("No xds servers found for authority " + authority);
  // ResourceTypes that do not have subscribers does not show up in the snapshot keys.
        // We have cached data, so this is an ambient error.
    private String errorDescription;
      }
  @Override
        });
              : Status.NOT_FOUND.withDescription(
    return securityConfig;
        cpc.sendDiscoveryRequests();

    // See https://github.com/grpc/proposal/blob/master/A53-xds-ignore-resource-deletion.md

      }
    ControlPlaneClient targetCpc = serverCpClientMap.get(serverInfo);
    ControlPlaneClient cpcToUse;
      @Nullable BackendMetricPropagation backendMetricPropagation) {
      @SuppressWarnings("unchecked")
    serverLrsClientMap.put(serverInfo, lrsClient);
    void removeWatcher(ResourceWatcher<T> watcher) {
              "Resource " + resource + " deleted from server");
    syncContext.throwIfNotInThisSynchronizationContext();

    }
      for (ResourceSubscriber<?> subscriber : subscriberMap.values()) {
      xdsTransport = xdsTransportFactory.create(serverInfo);
    );
        stopwatchSupplier,

      metadata = ResourceMetadata.newResourceMetadataRequested();

  }
  }
      @Override
      Locality locality,
        @Override
            resourceDeletionIgnored = true;
          xdsResourceType.typeName(), args.versionInfo, args.nonce, errorDetail);
      }
        logger.log(XdsLogLevel.DEBUG,
    this.bootstrapInfo = bootstrapInfo;

/**
              tracker.onComplete();
    syncContext.execute(
import java.util.Collections;
                  "Timed out waiting for resource " + resource + " from xDS server");
          Status deletionStatus = Status.NOT_FOUND.withDescription(

      this.resource = resource;
    } else {
    logger.log(XdsLogLevel.DEBUG, "Creating control plane client for {0}", serverInfo.target());
      handleResourceUpdate(args, resources, xdsResourceType, isFirstResponse, processingTracker);
    }
            }
   * If there already was an active CPC for this authority, and it is different from the one
      syncContext.throwIfNotInThisSynchronizationContext();
    }
    } catch (IOException e) {
      this.serverInfo = serverInfo;
        // When client becomes ready, it triggers a restartTimer for all relevant subscribers.
      // Include node ID in xds failures to allow cross-referencing with control plane logs
            (ResourceSubscriber<T>) resourceSubscribers.get(type).get(resourceName);
              ? Status.UNAVAILABLE.withDescription(
      if (cpcsForAuth == null) {
          bootstrapInfo, securityConfig, toParseResourceNames);
      }
        @Override
    long updateTime = timeProvider.currentTimeNanos();
 */
      }
    try {
  public boolean isShutDown() {
          resourceSubscribers.put(type, new HashMap<>());
    this.messagePrinter = messagePrinter;
    boolean isWatched() {
      // When xdsDataErrorHandlingEnabled is true and fail_on_data_errors is not present,
              Status.NOT_FOUND.withDescription("Resource " + resource + " does not exist")));
          logger.log(

      Status errorAugmented = Status.fromCode(error.getCode())
        } else if (savedError != null) {
      logger.log(XdsLogLevel.DEBUG, "Adding control plane client {0} to authority {1}",
  private ControlPlaneClient getActiveCpc(String authority) {

  /** Map of authority to its activated control plane client (affected by xds fallback).
    return controlPlaneClient;
  /**
          if (shouldTryFallback && manageControlPlaneClient(subscriber).didFallback) {
        onAmbientError(errorAugmented, tracker);
        }

        loadStatsManager, xdsTransport, bootstrapInfo.node(),
        // Old behavior: Use ignore_resource_deletion server feature
        }

          }
    this.timeProvider = timeProvider;
    this.xdsTransportFactory = xdsTransportFactory;
    }
      serverCpClientMap.forEach((serverInfo, controlPlaneClient) ->
      @Override
          if (resourceSubscribers.get(type).isEmpty()) {
                                                          Executor watcherExecutor) {


             ? activeCpc.getServerInfo().target()
      @SuppressWarnings("unchecked")

    @Override
public final class XdsClientImpl extends XdsClient implements ResourceStore {
              return;
      ResourceSubscriber<T> subscriber = (ResourceSubscriber<T>) entry.getValue();
          if (!authoritiesForClosedCpc.contains(subscriber.authority)) {
                ProcessingTracker processingTracker) {

      if (getActiveCpc(subscriber.authority) == controlPlaneClient) {
          if (subscriber.errorDescription == null) {
      }
        .collect(Collectors.toList());
  @Override
      return authorityInfo.xdsServers();
        for (Map.Entry<ResourceWatcher<T>, Executor> entry : watchers.entrySet()) {
  }
      T savedData = data;
        subscriber.errorDescription = "Bad configuration:  " + e.getMessage();
      public void run() {
      cpcToUse.sendDiscoveryRequests();
          parsedResource.getRawResource(), version, updateTime);
            metadataMap.put(resourceEntry.getKey(), resourceEntry.getValue().metadata);
    ValidatedResourceUpdate<T> result = xdsResourceType.parse(args, resources);
  @Override

  }
            }
        continue;
    final SettableFuture<Map<XdsResourceType<?>, Map<String, ResourceMetadata>>> future =
import io.grpc.Status;
          status = serverInfo.resourceTimerIsTransientError()
          @Override
  public static final int EXTENDED_RESOURCE_FETCH_TIMEOUT_SEC = 30;
    }
      return null;
      XdsResourceType.Args args = new XdsResourceType.Args(serverInfo, versionInfo, nonce,
    return future;
  public Future<Void> reportServerConnections(ServerConnectionCallback callback) {
   *     subscriber's authority or CPC's for all are in backoff), and whether did a fallback.

import java.util.List;
      return "ResourceSubscriber{"
    if (cpcToUse != activeCpClient) {
        return;
        subscriber.onError(Status.UNAVAILABLE.withDescription(errorDetail), processingTracker);
      // we treat deletions as ambient errors and keep using the cached resource.
      return new CpcWithFallbackState(null, false);
  public Collection<String> getSubscribedResources(
    List<String> asList = activatedCpClients.entrySet().stream()
      TimeProvider timeProvider,
        resourceSubscribers.get(resourceType);
            (ResourceSubscriber<T>) resourceSubscribers.get(type).get(resourceName);
      addCpcToAuthority(subscriber.authority, cpcToUse); // makes it active
            subscriber.onError(status, null);
        if (!xdsDataErrorHandlingEnabled && ignoreResourceDeletionEnabled) {
          Status.INVALID_ARGUMENT.withDescription(subscriber.errorDescription), null);
    if (controlPlaneClients == null || controlPlaneClients.isEmpty()) {
    Set<ControlPlaneClient> cpcsToShutdown = new HashSet<>();
              e);
          subscriber.onError(status, null);
        .filter(entry -> entry.getValue().contains(targetCpc))
 * You may obtain a copy of the License at
        message += " for which we previously ignored a deletion";
   */

    if (controlPlaneClients.contains(cpcToUse)) {
    return addClusterLocalityStats(serverInfo, clusterName, edsServiceName, locality, null);
import java.util.Collection;
      }
 * you may not use this file except in compliance with the License.
        break;
}
      logger.log(XdsLogLevel.WARNING,
      @Override
    }
      }
        for (XdsResourceType<?> resourceType : resourceSubscribers.keySet()) {
                tracker.onComplete();
  /** Maps typeUrl to the corresponding XdsResourceType. */
          }
        public String toString() {
import javax.annotation.Nullable;
        }
        // delete cached data so onError will call onResourceChanged instead of onAmbientError.

import io.grpc.xds.client.Bootstrapper.AuthorityInfo;
      Bootstrapper.BootstrapInfo bootstrapInfo,
    syncContext.execute(new Runnable() {
  @Override
      }
    @Override
    @Override
        new ResponseHandler(serverInfo),
            continue; // since we did fallback, don't consider it an error
      boolean ignoreResourceDeletionEnabled = serverInfo.ignoreResourceDeletion();
    Map<String, ResourceSubscriber<? extends ResourceUpdate>> subscribedResources =
      }
        cpcsForAuth.subList(index + 1, cpcsForAuth.size()).clear(); // remove lower priority cpcs
    return isShutdown;
 *
              xdsChannel.shutdown();
      }
    // Everything existed and is in backoff so throw
                                                                String resourceName,
import io.grpc.Internal;
    if (isFirstResponse) {
      // For State of the World services, notify watchers when their watched resource is missing
import java.util.HashMap;
    SettableFuture<Void> future = SettableFuture.create();
      // the same xDS server that the ResourceSubscriber is subscribed to.
            if (cpcToUse.cpc != null) {
        StatusOr<T> update = StatusOr.fromStatus(errorAugmented);

        } else if (savedAbsent) {

    ControlPlaneClient controlPlaneClient = new ControlPlaneClient(
    if (serverInfos == null) {
 * Copyright 2020 The gRPC Authors
        }

      });
      @Override
        respTimer = null;
      if (parsedResources.containsKey(resourceName)) {
      XdsLogLevel logLevel = XdsLogLevel.INFO;


          processingTracker.startTask();

      xdsTransport =
  /** Tracks a single subscribed resource. */
    logger.log(XdsLogLevel.INFO, "Created");
      if (index > -1) {
        

            } finally {
        lastError = null;
 * XdsClient implementation.
              }
        }
      watchers.remove(watcher);
  private final InternalLogId logId;
            authoritiesForClosedCpc.remove(subscriber.authority);
        // New behavior (per gRFC A88): Default is to treat deletions as ambient errors
   * @return identified CPC or {@code null} (if there are no valid ServerInfos associated with the
        }
      logger.log(XdsLogLevel.DEBUG,

        // The resource update is invalid (NACK). Handle as a data error.
    LoadStatsManager2 loadStatsManager = loadStatsManagerMap.get(serverInfo);

        loadStatsManager.getClusterDropStats(clusterName, edsServiceName);
        if (subscriber == null) {
      }
      @Nullable String edsServiceName,
          try {
          subscriber = new ResourceSubscriber<>(type, resourceName);
    String errorDetail = null;

        bootstrapInfo.node(),
    } else {
    }

    return logId.toString();
          .newResourceMetadataNacked(metadata, rejectedVersion, rejectedTime, rejectedDetails,
              "Resource " + resource + " deleted from server");
  public String toString() {
    }
          metadataSnapshot.put(resourceType, metadataMap.buildOrThrow());
          }
  private Collection<String> getActiveAuthorities(ControlPlaneClient cpc) {
        if (subscriber == null) {
      String message = "Unsubscribing {0} resource {1} from server {2}";
        }
            processingTracker);
  @Override
          watcher.onResourceChanged(StatusOr.fromValue(savedData));
          + ", errorDescription='" + errorDescription + '\''
          status = Status.NOT_FOUND.withDescription("Resource " + resource + " does not exist");
    // if there are any missing CPCs between the last one and cpcToUse, add them + add cpcToUse
    logger.log(XdsLogLevel.DEBUG, "Cleaning up resource timers for CPC {0}, authorities {1}",
      ServerInfo serverInfo = activeCpc.getServerInfo();
    private boolean resourceDeletionIgnored;
  private final Supplier<Stopwatch> stopwatchSupplier;
      return bootstrapInfo.servers();
        continue;
            if (authoritiesForClosedCpc.isEmpty()) {
  public LoadStatsManager2.ClusterDropStats addClusterDropStats(
import io.grpc.SynchronizationContext;
      final ServerInfo serverInfo, String clusterName, @Nullable String edsServiceName,
    Map<String, ResourceSubscriber<? extends ResourceUpdate>> subscriberMap =
        subscriber.removeWatcher(watcher);
      // when debugging.
  private final SynchronizationContext syncContext = new SynchronizationContext(
          // try to fallback to lower priority control plane client
  }
          logger.log(XdsLogLevel.INFO, "Subscribe {0} resource {1}", type, resourceName);
  private final Bootstrapper.BootstrapInfo bootstrapInfo;


            + resource;

    for (ServerInfo serverInfo : serverInfos) {
    return loadCounter;
      metadata = ResourceMetadata
        respTimer.cancel();
    XdsTransportFactory.XdsTransport xdsTransport;
  /** Maps resource type to the corresponding map of subscribers (keyed by resource name). */
            entry.getKey().onAmbientError(error);
              Status.INVALID_ARGUMENT.withDescription(errorDescription)));
      // When xdsDataErrorHandlingEnabled is false, use the old behavior (ignore_resource_deletion).
import com.google.common.util.concurrent.ListenableFuture;
      respTimer = syncContext.schedule(
      }
        for (ResourceWatcher<T> watcher : watchers.keySet()) {
      ServerInfo serverInfo = serverInfos.get(i);
      XdsClientMetricReporter metricReporter) {
  public ListenableFuture<Map<XdsResourceType<?>, Map<String, ResourceMetadata>>>
  private <T extends ResourceUpdate> CpcWithFallbackState manageControlPlaneClient(
      return data != null || absent;
      MessagePrettyPrinter messagePrinter,
        cpcsToShutdown.addAll(cpcsForAuth.subList(index + 1, cpcsForAuth.size()));


      ScheduledExecutorService timeService,
              activeCpClient.getServerInfo().target());
          public void run() {
      return activeCpc;
          + ", authority='" + authority + '\''
  }
        return;

        // Handle data errors (NACKs) based on fail_on_data_errors server feature.
        didFallback = cpcToUse != null && !cpcToUse.isInError();
import io.grpc.internal.BackoffPolicy;
              return; // optimization: no need to continue once all authorities have done fallback
    });
      public void run() {
    }
      errorDetail = Joiner.on('\n').join(errors);
        }
        // No data, this is a definitive resource error.
        }
      this.data = parsedResource.getResourceUpdate();
      return null;
            CpcWithFallbackState cpcToUse = manageControlPlaneClient(subscriber);
            continue;
        } else {
        Long.valueOf(invalidResources.size()),
    return ImmutableMap.copyOf(serverLrsClientMap);
    }

    private String getTarget() {
  // cpcForThisStream is null when doing shutdown
    if (!resourceSubscribers.containsKey(xdsResourceType)) {
      }
  }
            } finally {
        }
  private final Map<XdsResourceType<? extends ResourceUpdate>,
  private volatile boolean isShutdown;
import static io.grpc.xds.client.XdsResourceType.ParsedResource;

    });
    return bootstrapInfo;
      }

  private ImmutableList<ServerInfo> getServerInfos(String authority) {

    private void onAmbientError(Status error, @Nullable ProcessingTracker tracker) {
  @Override
        .filter(entry -> !entry.getValue().isEmpty()
  }
  private final Map<ServerInfo, LoadStatsManager2> loadStatsManagerMap = new HashMap<>();
        .collect(Collectors.toList());


          metadata = ResourceMetadata.newResourceMetadataDoesNotExist();
      cpcToUse = getOrCreateControlPlaneClient(subscriber.authority);
        resourceSubscribers.getOrDefault(type, Collections.emptyMap());
      }

            try {
        });

    return retVal.isEmpty() ? null : retVal;
        .map(Map.Entry::getKey)
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

            ImmutableMap.builder();
import io.grpc.xds.client.XdsLogger.XdsLogLevel;
          if (tracker != null) {
      Collection<String> authoritiesForClosedCpc = getActiveAuthorities(cpcClosed);

          watcher.onResourceChanged(StatusOr.fromStatus(savedError));
    // Tracks whether the deletion has been ignored per bootstrap server feature.
    Map<String, ResourceSubscriber<? extends ResourceUpdate>> resources =
  }
          }
  public Map<ServerInfo, LoadReportClient> getServerLrsClientMap() {
            continue;

    List<String> errors = result.errors;
  }
        subscriber.onAbsent(processingTracker, args.serverInfo);
          }
        if (!subscriber.isWatched()) {
      ControlPlaneClient cpc = getOrCreateControlPlaneClient(serverInfo);
  private final Map<ServerInfo, ControlPlaneClient> serverCpClientMap = new HashMap<>();
  @VisibleForTesting
          }
            }
              type.typeName(), resourceName);
    ImmutableList<ServerInfo> serverInfos = getServerInfos(authority);
    } catch (Exception e) {

  @VisibleForTesting
  }
      }
    }
            });
        SettableFuture.create();
          return;
import java.util.concurrent.Executor;

            try {
  private ControlPlaneClient getOrCreateControlPlaneClient(ServerInfo serverInfo) {
import java.util.Map;
    void stopTimer() {
      XdsTransportFactory xdsTransportFactory,
      this.metadata = ResourceMetadata.newResourceMetadataUnknown();
    private CpcWithFallbackState(ControlPlaneClient cpc, boolean didFallback) {
          List<ControlPlaneClient> controlPlaneClients =
  @Override

      this.authority = getAuthorityFromResourceName(resource);

    } catch (IllegalArgumentException e) {
              watcher.onResourceChanged(update);
              !controlPlaneClient.isInError(), serverInfo.target()));
      controlPlaneClient.nackResponse(xdsResourceType, args.nonce, errorDetail);
    @Nullable
import java.util.concurrent.TimeUnit;
    LoadStatsManager2.ClusterDropStats dropCounter =
  @Override
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Licensed under the Apache License, Version 2.0 (the "License");
      ControlPlaneClient cpcClosed = serverCpClientMap.get(serverInfo);
import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;
          new ControlPlaneClient.FailingXdsTransport(Status.UNAVAILABLE.withDescription(msg));
import com.google.common.collect.ImmutableMap;
        // based on whether data exists after the above deletion.
              lrsClient.stopLoadReporting();
        serverLrsClientMap.get(serverInfo).startLoadReporting();
        // When xdsDataErrorHandlingEnabled is true and fail_on_data_errors is present,
        respTimer.cancel();
    return dropCounter;
import static com.google.common.base.Preconditions.checkArgument;
        xdsResourceType.typeName(), args.versionInfo, args.nonce, result.unpackedResources);
          }
      }
  }
    void onData(ParsedResource<T> parsedResource, String version, long updateTime,
          + '}';
          }
      logger.log(logLevel, message, type, resource, getTarget());
      if (invalidResources.contains(resourceName)) {
    private final XdsResourceType<T> type;
          });
            try {
    public void handleResourceResponse(
      this.didFallback = didFallback;
        subscriber.onRejected(args.versionInfo, updateTime, errorDetail);
      }
  private final BackoffPolicy.Provider backoffPolicyProvider;
        }
        continue;
      stopTimer();
    for (int i = controlPlaneClients.size(); i < serverInfos.size(); i++) {

    }
      }

      return;
        syncContext,
        ResourceSubscriber<T> subscriber =
  }
  private final class ResourceSubscriber<T extends ResourceUpdate> {
        data = null;
    public String toString() {
      }
          }
import com.google.common.annotations.VisibleForTesting;
      Locality locality) {

              activatedCpClients.get(subscriber.authority);
            resourceSubscribers.remove(type);
        loadStatsManager.getClusterLocalityStats(
    syncContext.execute(new Runnable() {
      watcherExecutor.execute(() -> {
    void onRejected(String rejectedVersion, long rejectedTime, String rejectedDetails) {
          logger.log(XdsLogLevel.WARNING, "double cancel of resource watch for {0}:{1}",
        }
            }
        timeService,
      ControlPlaneClient activeCpc = getActiveCpc(authority);
          return;
              processingTracker.onComplete();
      String resourceName = entry.getKey();
        }
        }
      return serverCpClientMap.get(serverInfo);

      syncContext.throwIfNotInThisSynchronizationContext();
          return;
    ControlPlaneClient activeCpc = getActiveCpc(authority);
      @Override
  public <T extends ResourceUpdate> void watchXdsResource(XdsResourceType<T> type,
          }
            for (ControlPlaneClient xdsChannel : serverCpClientMap.values()) {
      }
          callback.reportServerConnectionGauge(
  private ControlPlaneClient getOrCreateControlPlaneClient(String authority) throws IOException {
      logger.log(XdsLogLevel.WARNING, msg);
            getTarget(), type, resource);
          if (savedError != null) {
      }
    }
        serverInfo,
import java.util.stream.Collectors;
        // Happy path: the resource updated successfully. Notify the watchers of the update.
      return (activeCpc != null)
    void onError(Status error, @Nullable ProcessingTracker tracker) {
            } finally {
        activatedCpClients.computeIfAbsent(authority, k -> new ArrayList<>());


        backoffPolicyProvider,
          "Failed processing {0} Response version {1} nonce {2}. Errors:\n{3}",
  }
  }
    private final String authority;
      if (!Objects.equals(oldData, data)) {

  }

        return;

                                                          ResourceWatcher<T> watcher,
package io.grpc.xds.client;
 *
            tracker.startTask();
  }
    }

        public void run() {
      this.type = type;
        // When xdsDataErrorHandlingEnabled is false, use old behavior (always keep cached data).

    for (String resourceName : resourceNames) {
    // used by another authority.  If they are still being used let the XDS server know that we
    void onAbsent(@Nullable ProcessingTracker processingTracker, ServerInfo serverInfo) {
        if (tracker != null) {

    // one, from activatedCpClients storing them all in cpcsToShutdown.
  public Object getSecurityConfig() {
    try {
          if (!resourceDeletionIgnored) {
    return Collections.unmodifiableMap(subscribedResourceTypeUrls);
 * See the License for the specific language governing permissions and
          onAbsent(null, activeCpc.getServerInfo());
  public Map<String, XdsResourceType<?>> getSubscribedResourceTypesWithTypeUrl() {
            clusterName, edsServiceName, locality, backendMetricPropagation);
            cleanUpResourceTimers(null);


    private Status lastError;
  @VisibleForTesting
   * Gets a ControlPlaneClient for the subscriber's authority, creating one if necessary.
    }
      }
  private final XdsClientMetricReporter metricReporter;
    if (authority != null) {
  private Set<String> getResourceKeys(XdsResourceType<?> xdsResourceType) {
  }
        new Runnable() {
    }
        args.getServerInfo().target(), xdsResourceType.typeUrl());
          metadata = serverInfo.resourceTimerIsTransientError()
      if (respTimer != null && respTimer.isPending()) {  // too early to conclude absence
          if (subscriber.hasResult()) {
        }
      public void run() {
  @Nullable
      logger.log(XdsLogLevel.INFO, "Conclude {0} resource {1} not exist", type, resource);
   * identified, then do fallback to the identified one (cpcToUse).


        cpc.shutdown();
      if (data != null) {
  @SuppressWarnings("unchecked")
        if (xdsDataErrorHandlingEnabled && !failOnDataErrors) {
  private final Object securityConfig;
        }
          new ResourceNotFound(), timeoutSec, TimeUnit.SECONDS, timeService);
    LoadStatsManager2 loadStatsManager = loadStatsManagerMap.get(serverInfo);
import io.grpc.internal.TimeProvider;
          subscriber.cancelResourceWatch();
              cpcToUse.cpc.adjustResourceSubscription(type);

    }
    Collection<String> authoritiesForCpc = getActiveAuthorities(cpcForThisStream);
      if (data != null || absent) {  // resource already resolved
        .filter(entry -> authorities.contains(entry.getValue().authority))
      return cpc;
            }
      for (Map<String, ResourceSubscriber<? extends ResourceUpdate>> subscriberMap :
        serverCpClientMap.remove(cpc.getServerInfo());
import io.grpc.SynchronizationContext.ScheduledHandle;
    if (targetCpc == null) {
            "Couldn't find closing CPC for {0}, so skipping cleanup and reporting", serverInfo);
    ControlPlaneClient cpc;

      ResourceUpdate oldData = this.data;
          return type + this.getClass().getSimpleName();
    }
        if (cpcForThisStream == null || authoritiesForCpc.contains(subscriber.authority)) {
  }
        absent = true;
    this.metricReporter = metricReporter;
        ProcessingTracker processingTracker) {
  @Override
 * limitations under the License.

    }
    // This should include all of the authorities that targetCpc or a fallback from it is serving
          });
        logger.log(XdsLogLevel.FORCE_INFO, "xds server {0}: server returned new version "
    boolean didFallback = false;
                                                          String resourceName,
    }
      future.set(null);
              XdsLogLevel.ERROR,
      controlPlaneClients.add(cpc);
    void restartTimer() {
    ResponseHandler(ServerInfo serverInfo) {
            }
    serverCpClientMap.put(serverInfo, controlPlaneClient);
      if (type.isFullStateOfTheWorld() && data != null) {
import com.google.common.util.concurrent.SettableFuture;
    }
/*
            subscribedResourceTypeUrls.remove(type.typeUrl());
import com.google.protobuf.Any;
  final Map<ServerInfo, LoadReportClient> serverLrsClientMap = new HashMap<>();
          }

          ImmutableMap.Builder<String, ResourceMetadata> metadataMap = ImmutableMap.builder();

      if (cpc.isInError()) {
      final ServerInfo serverInfo,
    this.timeService = timeService;
        .map(Map.Entry::getKey)
  }
    String target = cpcForThisStream == null ? "null" : cpcForThisStream.getServerInfo().target();
import java.util.HashSet;
        Status status;
    return new CpcWithFallbackState(cpcToUse, didFallback);
        for (Map.Entry<ResourceWatcher<T>, Executor> entry : watchers.entrySet()) {
  public LoadStatsManager2.ClusterLocalityStats addClusterLocalityStats(
    }
    private final String resource;
    return (asList.size() < 100) ? asList : new HashSet<>(asList);
        return null;
      }
          onAmbientError(deletionStatus, processingTracker);
import static io.grpc.xds.client.XdsResourceType.ValidatedResourceUpdate;
              if (processingTracker != null) {
          ? EXTENDED_RESOURCE_FETCH_TIMEOUT_SEC : INITIAL_RESOURCE_FETCH_TIMEOUT_SEC;
  }

        if (respTimer == null) {
          logger.log(XdsLogLevel.INFO, "Falling back to XDS server {0}",
        resourceSubscribers.getOrDefault(xdsResourceType, Collections.emptyMap());
    }
    this.backoffPolicyProvider = backoffPolicyProvider;

        }
 */

      public void run() {
            }
import static com.google.common.base.Preconditions.checkNotNull;
      if (resourceDeletionIgnored) {

            isShutdown = true;
    logger.log(XdsLogger.XdsLogLevel.INFO,
      if (respTimer != null && respTimer.isPending()) {
      String clusterName,
      return null;
      public void run() {
        subscriber.addWatcher(watcher, watcherExecutor);

  private final TimeProvider timeProvider;
import io.grpc.InternalLogId;
    }
      if (status.isOk()) {
      controlPlaneClient.ackResponse(xdsResourceType, args.versionInfo, args.nonce);
          watcher.onResourceChanged(StatusOr.fromStatus(
  }
    }
 *
    Map<String, ParsedResource<T>> parsedResources = result.parsedResources;
  @Nullable
    private T data;
    private final Map<ResourceWatcher<T>, Executor> watchers = new HashMap<>();
      if (!xdsResourceType.isFullStateOfTheWorld()) {
          }
              if (tracker != null) {
    Set<String> invalidResources = result.invalidResources;
          throw new AssertionError(e);
import io.grpc.StatusOr;
          onAmbientError(deletionStatus, processingTracker);
      int timeoutSec = serverInfo.resourceTimerIsTransientError()
 * distributed under the License is distributed on an "AS IS" BASIS,
      return !watchers.isEmpty();
          .withCause(error.getCause());


      });


import com.google.common.base.Stopwatch;
            for (final LoadReportClient lrsClient : serverLrsClientMap.values()) {
      cleanUpResourceTimers(cpcClosed);
      if (cpc == cpcToUse) {
import io.grpc.xds.client.Bootstrapper.ServerInfo;
        serverLrsClientMap.get(serverInfo).startLoadReporting();
              ? ResourceMetadata.newResourceMetadataTimeout()
      String description = error.getDescription() == null ? "" : error.getDescription() + " ";
          });
    @Nullable
    List<ControlPlaneClient> controlPlaneClients =
        return;
              entry.getKey().onResourceChanged(update);
      }
      String msg = String.format("Failed to create xds transport for %s: %s",
  public XdsClientImpl(
   * The last entry in the list for each value is the "active" CPC for the matching key */
    private ResourceMetadata metadata;
          + ", absent=" + absent

      }
    }
            && args.serverInfo.failOnDataErrors()) {
      syncContext.throwIfNotInThisSynchronizationContext();
import io.grpc.xds.client.XdsClient.ResourceStore;
  private void addCpcToAuthority(String authority, ControlPlaneClient cpcToUse) {
    boolean didFallback;
              : ResourceMetadata.newResourceMetadataDoesNotExist();
import com.google.common.base.Joiner;
      this.metadata = ResourceMetadata.newResourceMetadataAcked(

        this.errorDescription = "Wrong configuration: xds server does not exist for resource "
  private static class CpcWithFallbackState {

    void addWatcher(ResourceWatcher<T> watcher, Executor watcherExecutor) {
        continue;
      Map<String, ResourceSubscriber<? extends ResourceUpdate>>>
      @Nullable String edsServiceName) {
        return;
          // If subscriber already has data, this is an ambient error.
    return resourceSubscribers.get(xdsResourceType).keySet();
          }
        respTimer = null;
              cpcToUse.getServerInfo().target());
      resourceSubscribers = new HashMap<>();
      Set<String> toParseResourceNames =
        .collect(Collectors.toList());
      if (resourceDeletionIgnored) {
    if (serverCpClientMap.containsKey(serverInfo)) {
          entry.getValue().execute(() -> {


      }
        ResourceSubscriber<T> subscriber =
          logger.log(XdsLogLevel.WARNING, "No working fallback XDS Servers found from {0}",
          tracker.startTask();
    });
      ServerInfo serverInfo, XdsResourceType<? extends ResourceUpdate> type) {
              cpc.adjustResourceSubscription(type);
      if (cpcClosed == null) {
      checkArgument(!watchers.containsKey(watcher), "watcher %s already registered", watcher);
    return controlPlaneClients.get(controlPlaneClients.size() - 1);
        this,

  private void shutdownLowerPriorityCpcs(ControlPlaneClient activatedCpc) {
          + ", watchers=" + watchers.size()
    }
      }
      }
    // no longer are interested in subscriptions for authorities we are no longer responsible for.
          xdsResourceType.shouldRetrieveResourceKeysForArgs()
        respTimer.cancel();
                serverInfo.target(), type, resource);
          + "resource='" + resource + '\''
          subscriber.authority, e.getMessage());
              entry.getKey().onResourceChanged(update);
      }
import com.google.common.collect.ImmutableList;
    @Nullable
      int index = cpcsForAuth.indexOf(activatedCpc);
          return;
    ControlPlaneClient activeCpClient = getActiveCpc(subscriber.authority);
      boolean xdsDataErrorHandlingEnabled = BootstrapperImpl.xdsDataErrorHandlingEnabled;
    loadStatsManagerMap.put(serverInfo, loadStatsManager);
      Supplier<Stopwatch> stopwatchSupplier,
        // A map from a "resource type" to a map ("resource name": "resource metadata")
      boolean isFirstResponse, ProcessingTracker processingTracker) {
            processingTracker.startTask();
    return future;
      BackoffPolicy.Provider backoffPolicyProvider,
      // Initialize metadata in UNKNOWN state to cover the case when resource subscriber,

  private void cleanUpResourceTimers(ControlPlaneClient cpcForThisStream) {
    }
      return new CpcWithFallbackState(null, false);
        if (didFallback) {
      // is created but not yet requested because the client is in backoff.
    }
    final ServerInfo serverInfo;
  }
          resourceSubscribers.values()) {
  }
          "Could not create a control plane client for authority {0}: {1}",


  private class ResponseHandler implements XdsResponseHandler {
              type, resource);
    }
import java.util.ArrayList;
    @Nullable
    }
      checkNotNull(xdsResourceType, "xdsResourceType");
            if (tracker != null) {
  }
    }

        continue;
  @Override
      class ResourceNotFound implements Runnable {
    logger = XdsLogger.withLogId(logId);
          respTimer = null;
      Status savedError = lastError;
            controlPlaneClients.forEach((cpc) -> {
  public static final int INITIAL_RESOURCE_FETCH_TIMEOUT_SEC = 15;

            }
        syncContext, timeService, backoffPolicyProvider, stopwatchSupplier);
  @Override
    this.stopwatchSupplier = stopwatchSupplier;
import java.util.concurrent.Future;
import java.util.Set;
 * Unless required by applicable law or agreed to in writing, software
    syncContext.execute(() -> {
      } else {
    // Since this is usually used for contains, use a set when the list is large
    }
      if (isWatched()) {
      }
        if (BootstrapperImpl.xdsDataErrorHandlingEnabled && subscriber.data != null
        }
          // TODO: better error handling.
  private final Map<String, List<ControlPlaneClient>> activatedCpClients = new HashMap<>();

              data != null);
    Collection<String> retVal = resources.entrySet().stream()
          subscriber.stopTimer();
    ImmutableList<ServerInfo> serverInfos = getServerInfos(authority);
                processingTracker.onComplete();
    List<String> authorities = activatedCpClients.entrySet().stream()

      if (respTimer != null && respTimer.isPending()) {
    }
            logger.log(XdsLogLevel.FORCE_WARNING,
      if (subscriber.errorDescription == null) {
        @Override
      final ServerInfo serverInfo, String clusterName,
    private boolean absent;
    for (ControlPlaneClient cpc : cpcsToShutdown) {

      metricReporter.reportServerFailure(1L, serverInfo.target());
    });
        // Call onError, which will decide whether to call onResourceChanged or onAmbientError
    });



        .map(Map.Entry::getKey)

    }
  private final XdsTransportFactory xdsTransportFactory;
      if (subscriber.respTimer == null && !subscriber.hasResult()) {
      ResourceSubscriber<T> subscriber) {

    syncContext.execute(new Runnable() {
        if (savedData != null) {
          .withDescription(description + "nodeID: " + bootstrapInfo.node().getId())
      if (authorityInfo == null || authorityInfo.xdsServers().isEmpty()) {
      lastError = null;
      }
      if (activeCpClient != null) {
        future.set(metadataSnapshot.buildOrThrow());
    }
  // Longest time to wait, since the subscription to some resource, for concluding its absence.
          resourceSubscribers.get(type).remove(resourceName);

      }
        subscriber.restartTimer();
    LoadReportClient lrsClient = new LoadReportClient(
      if (activeCpc == null || !activeCpc.isReady()) {
      boolean savedAbsent = absent;
        subscriber.onData(parsedResources.get(resourceName), args.versionInfo, updateTime,
    LoadStatsManager2.ClusterLocalityStats loadCounter =
      } else {
    });
      checkArgument(invalidResources.isEmpty(), "found invalid resources but missing errors");
  // As XdsClient APIs becomes resource agnostic, subscribed resource types are dynamic.
        resourceDeletionIgnored = false;
            watcher.onAmbientError(savedError);
    boolean hasResult() {

      if (respTimer != null) {
              "Uncaught exception in XdsClient SynchronizationContext. Panic!",
      if (respTimer != null && respTimer.isPending()) {
      // Initial fetch scheduled or rescheduled, transition metadata state to REQUESTED.
          + ", type=" + type
        logLevel = XdsLogLevel.FORCE_INFO;
      watchers.put(watcher, watcherExecutor);
      }

                "xds server {0}: ignoring deletion for resource type {1} name {2}}",

  }
          resourceSubscribers.get(type).put(resourceName, subscriber);
        ImmutableMap.Builder<XdsResourceType<?>, Map<String, ResourceMetadata>> metadataSnapshot =

  @Override
        if (!resourceSubscribers.containsKey(type)) {
  private <T extends ResourceUpdate> void handleResourceUpdate(
        xdsTransport,
      boolean failOnDataErrors = serverInfo.failOnDataErrors();

        if (errorDescription != null) {
        entry.getValue().execute(() -> {
  public LoadStatsManager2.ClusterLocalityStats addClusterLocalityStats(
          + ", resourceDeletionIgnored=" + resourceDeletionIgnored
        List<Any> resources, String nonce, boolean isFirstResponse,
          logger.log(XdsLogLevel.INFO, "{0} resource {1} initial fetch timeout",
          for (Map.Entry<String, ResourceSubscriber<? extends ResourceUpdate>> resourceEntry
    logId = InternalLogId.allocate("xds-client", null);
        XdsResourceType<?> xdsResourceType, ServerInfo serverInfo, String versionInfo,
      XdsResourceType.Args args, List<Any> resources, XdsResourceType<T> xdsResourceType,

          : null;
    // Shutdown any lower priority control plane clients identified above that aren't still being
      this.cpc = cpc;
  }

   *
        for (ResourceSubscriber<? extends ResourceUpdate> subscriber : subscriberMap.values()) {
      // Nothing else to do for incremental ADS resources.
        }
          watcher.onResourceChanged(StatusOr.fromStatus(
    this.securityConfig = securityConfig;
  public void shutdown() {
            && cpc == entry.getValue().get(entry.getValue().size() - 1))
            activatedCpClients.clear();
  public Bootstrapper.BootstrapInfo getBootstrapInfo() {
    LoadStatsManager2 loadStatsManager = new LoadStatsManager2(stopwatchSupplier);
    syncContext.execute(new Runnable() {
        respTimer = null;
    void cancelResourceWatch() {
    @Nullable
        throw new IllegalStateException("Can't cancel resource watch with active watchers present");
  @Override
      }
      for (Map.Entry<ResourceWatcher<T>, Executor> entry : watchers.entrySet()) {
          entry.getValue().execute(() -> {
      // from the ADS update. Note that we can only do this if the resource update is coming from

    for ( List<ControlPlaneClient> cpcsForAuth : activatedCpClients.values()) {
            resourceDeletionIgnored = true;
      this.lastError = errorAugmented;
    // Optimize for the common case of a working ads stream already exists for the authority
                serverInfo.target(), type, resource);
        messagePrinter
      absent = false;
      checkArgument(watchers.containsKey(watcher), "watcher %s not registered", watcher);
  }
              : resourceSubscribers.get(resourceType).entrySet()) {
        }
@Internal
                + "of resource for which we previously ignored a deletion: type {1} name {2}",
          if (!resourceDeletionIgnored) {
                                                                ResourceWatcher<T> watcher) {
      shutdownLowerPriorityCpcs(controlPlaneClient);
      ControlPlaneClient activeCpc = getActiveCpc(authority);


             : "unknown";
            }


                "xds server {0}: ignoring deletion for resource type {1} name {2}}",

  private final Map<String, XdsResourceType<?>> subscribedResourceTypeUrls = new HashMap<>();
    // For each authority, remove any control plane clients, with lower priority than the activated
        StatusOr<T> update = StatusOr.fromValue(data);
  private final MessagePrettyPrinter messagePrinter;
          subscriber.data = null;
      Object securityConfig,
            logger.log(XdsLogLevel.FORCE_WARNING,
      }

    if (activeCpc != null && !activeCpc.isInError()) {
        public void uncaughtException(Thread t, Throwable e) {
  @Override
      // When fail_on_data_errors is present, we delete the cached resource and fail.
                  "Timed out waiting for resource " + resource + " from xDS server")
    ControlPlaneClient controlPlaneClient = serverCpClientMap.get(args.serverInfo);
                                         XdsResourceType<?> resourceType) {
    for (Map<String, ResourceSubscriber<?>> subscriberMap : resourceSubscribers.values()) {
import com.google.common.base.Supplier;
          Status deletionStatus = Status.NOT_FOUND.withDescription(
