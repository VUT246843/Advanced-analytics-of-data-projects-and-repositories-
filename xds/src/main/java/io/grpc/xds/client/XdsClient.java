        executor.execute(completionListener);
    /** The last successfully updated xDS resource as it was returned by the server. */
   * Convert the XDSTP resource name to its canonical version.
    /**
   * caller should use {@link LoadStatsManager2.ClusterLocalityStats#release} to release its
      this.errorState = errorState;
   */
      this.completionListener = completionListener;
    throw new UnsupportedOperationException();
    for (String query : queries) {
import java.util.concurrent.atomic.AtomicInteger;
 * server. It may create multiple RPC streams (or a single ADS stream) for a series of xDS


    public ResourceMetadataStatus getStatus() {
 * An {@link XdsClient} instance encapsulates all of the logic for communicating with the xDS

      }

  }

  public interface ResourceWatcher<T extends ResourceUpdate> {
        List<Any> resources, String nonce, boolean isFirstResponse,
    if (queries.size() < 2) {
  public interface ResourceUpdate {}

   * Returns the implementation specific security configuration used in this XdsClient.
  /**
  /**


  /** Callback used to report a gauge metric value for server connections. */

 *
    private final ResourceMetadataStatus status;
      return false;
    public static ResourceMetadata newResourceMetadataAcked(
import static com.google.common.base.Preconditions.checkNotNull;
  public Object getSecurityConfig() {

    throw new UnsupportedOperationException();
    /**
        authority = "";
  interface ResourceStore {
   */
  }
  }
   * Registers a data watcher for the given Xds resource.
   * to the load reporting server. The returned object is reference counted and the caller should
  public static String percentEncodePath(String input) {
    @Nullable private final Any rawResource;
      authority = null;

    List<String> pathSegs = slashSplitter.splitToList(path);
  public void shutdown() {
   * Reports whether xDS client has a "working" ADS stream to xDS server. The definition of a
  public interface ServerConnectionCallback {
    void onAmbientError(Status error);

    throw new UnsupportedOperationException();
      return new ResourceMetadata(ResourceMetadataStatus.DOES_NOT_EXIST, "", 0, false, null, null);
   */
    /**
    throw new UnsupportedOperationException();
      return new ResourceMetadata(ResourceMetadataStatus.NACKED,
   */

  }
   */
    private final Executor executor;
  }
   *
    return authority;
     * <a href="https://github.com/envoyproxy/envoy/blob/main/api/envoy/admin/v3/config_dump.proto">
    if (!resourceName.startsWith(XDSTP_SCHEME)) {
     * resource.
     */
    List<String> canonicalContextParams = new ArrayList<>(queries.size());
      }
      Bootstrapper.ServerInfo serverInfo, String clusterName, @Nullable String edsServiceName) {
import java.net.URI;
    checkNotNull(resourceName, "resourceName");
    }
     *   */
import com.google.common.base.Splitter;
  public <T extends ResourceUpdate> void watchXdsResource(XdsResourceType<T> type,
      this.rawResource = rawResource;
    }
import java.util.Map;
    // Must be synchronized.
    // Must be synchronized.
    return Joiner.on('/').join(encodedSegs);
      private final String failedVersion;
    void onResourceChanged(StatusOr<T> update);
   * use {@link LoadStatsManager2.ClusterDropStats#release} to release its <i>hard</i> reference
     *
import java.util.List;

    private final AtomicInteger pendingTask = new AtomicInteger(1);
    private final long updateTimeNanos;
    String path = uri.getPath();

    throw new UnsupportedOperationException();
      return resourceName;
  /*
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/10862")
   * - Keep {@link Status} description in one form or another, as it contains valuable debugging

  }

     * previously received resource.
   * <i>hard</i> reference when it is safe to stop reporting RPC loads for the specified locality
     * Resource status from the view of a xDS client, which tells the synchronization
    public static ResourceMetadata newResourceMetadataNacked(

 * limitations under the License.
   * using the returned object to record RPCs. Load stats recorded with the returned object will

   *
      return new ResourceMetadata(ResourceMetadataStatus.UNKNOWN, "", 0, false,null, null);
    List<String> queries = ampSplitter.splitToList(rawQuery);

import io.grpc.StatusOr;
      }
    throw new UnsupportedOperationException();
  public LoadStatsManager2.ClusterLocalityStats addClusterLocalityStats(
    throw new UnsupportedOperationException();
      return true;
        Any rawResource, String version, long updateTimeNanos) {
   * in the future.

          ResourceMetadataStatus.ACKED, version, updateTimeNanos, true, rawResource, null);
   *
  public static String getAuthorityFromResourceName(String resourceNames) {
   *     to LRS load reports. If null, all metrics will be propagated (legacy behavior).
        ResourceMetadata metadata, String failedVersion, long failedUpdateTime,
      return status;
   */
   * in the future.
    public static ResourceMetadata newResourceMetadataDoesNotExist() {
      /** Details about the last failed update attempt. */
     */
      return version;
   * using the returned object to record RPCs. Load stats recorded with the returned object will
    /**
    Splitter slashSplitter = Splitter.on('/').omitEmptyStrings();
   * Watcher interface for a single requested xDS resource.
        @Nullable Any rawResource, @Nullable UpdateFailureState errorState) {
        this.failedUpdateTimeNanos = failedUpdateTimeNanos;
      if (pendingTask.decrementAndGet() == 0) {
}
    Iterable<String> pathSegs = Splitter.on('/').split(input);
  /**
    void reportServerConnectionGauge(boolean isConnected, String xdsServer);
      private final String failedDetails;

      return resourceName;
   * Returns the authority from the resource name.
    if (path == null) {

    throw new UnsupportedOperationException();
   * they are at the moment of the call.
     * Called to deliver a resource update or an error. If an error is passed after a valid
      getSubscribedResourcesMetadataSnapshot() {
 * You may obtain a copy of the License at
        return failedUpdateTimeNanos;
    }
      if (authority == null) {
     * Captures error metadata of failed resource updates.
   */
      return rawResource;
  /**
          new UpdateFailureState(failedVersion, failedUpdateTime, failedDetails));
  /**

    if (resourceNames.startsWith(XDSTP_SCHEME)) {
    if (pathSegs.size() < 2) {
     * <p>This is a native representation of xDS ConfigDump UpdateFailureState, see
   * Returns the config used to bootstrap this XdsClient {@link Bootstrapper.BootstrapInfo}.

  public <T extends ResourceUpdate> void watchXdsResource(XdsResourceType<T> type,
   */
      this.executor = executor;
   * Adds load stats for the specified locality (in the specified cluster with edsServiceName) by

    } catch (URISyntaxException e) {
      UNKNOWN, REQUESTED, DOES_NOT_EXIST, ACKED, NACKED, TIMEOUT
/*
      checkNotNull(rawResource, "rawResource");

     */
      Executor executor) {
  public Future<Void> reportServerConnections(ServerConnectionCallback callback) {

    void handleResourceResponse(
   *   information.
    }


    }
    }
    public long getUpdateTimeNanos() {
    try {
  }
    Map<String, XdsResourceType<?>> getSubscribedResourceTypesWithTypeUrl();
      this.cached = cached;
   *   https://grpc.github.io/grpc/core/md_doc_statuscodes.html. If the code needs to be
      private final long failedUpdateTimeNanos;
   */
     * config_dump.proto</a>
      ResourceWatcher<T> watcher) {
    }
  }
   * Returns {@code true} if {@link #shutdown()} has been called.
    /** Called when a xds response is received. */
    /** The client status of this resource. */
      checkNotNull(metadata, "metadata");
  }
    if (rawQuery == null) {
    public boolean isCached() {
  }
      URI uri = URI.create(resourceNames);
    Collection<String> getSubscribedResources(
   */
    /** The last successfully updated version of the resource. */
   * Percent encode the input using the url path segment escaper.
   */
    }
      return false;
import java.net.URISyntaxException;

  public static final class ResourceMetadata {
public abstract class XdsClient {
    }
   * be reported to the load reporting server. The returned object is reference counted and the
  public Map<Bootstrapper.ServerInfo, LoadReportClient> getServerLrsClientMap() {
 */
import java.util.ArrayList;
    /** Returns whether the resource was cached. */
  public static boolean isResourceNameValid(String resourceName, String typeUrl) {
      return new ResourceMetadata(
    // path must be in the form of /{resource type}/{id/*}
   * Shutdown this {@link XdsClient} and release resources.
  }
    }
     */
    void handleStreamClosed(Status error, boolean shouldTryFallback);
      }
    String rawQuery = uri.getRawQuery();
     * the active one, or {@code null} if no such resources are currently subscribed to.
    throw new UnsupportedOperationException();
    private final boolean cached;
  }
  /**
        ServerInfo serverInfo, XdsResourceType<? extends ResourceUpdate> type);
 * distributed under the License is distributed on an "AS IS" BASIS,
      this.status = checkNotNull(status, "status");
    Collections.sort(canonicalContextParams);
    String type = pathSegs.get(0);
     * one of those for which the ControlPlaneClient associated with the specified ServerInfo is
  }
   */
      }
    public static final class UpdateFailureState {
 * are provided for each set of data needed by gRPC.
     * <a href="https://github.com/envoyproxy/envoy/blob/main/api/envoy/admin/v3/config_dump.proto">
import java.util.concurrent.Executor;
    return resourceName.replace(rawQuery, canonifiedQuery);
    }

    }
    Splitter ampSplitter = Splitter.on('&').omitEmptyStrings();
  public ListenableFuture<Map<XdsResourceType<?>, Map<String, ResourceMetadata>>>
    }
    }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    public static ResourceMetadata newResourceMetadataTimeout() {
     * Returns the collection of resources currently subscribed to which have an authority matching
    return addClusterLocalityStats(serverInfo, clusterName, edsServiceName, locality, null);
      Locality locality, @Nullable BackendMetricPropagation backendMetricPropagation) {
      return updateTimeNanos;
    /** The metadata capturing the error details of the last rejected update of the resource. */
      private UpdateFailureState(
    public static ResourceMetadata newResourceMetadataRequested() {

    throw new UnsupportedOperationException();
  public boolean isShutDown() {
   * to record dropped requests. Drop stats recorded with the returned object will be reported
    }

    private ResourceMetadata(
   *     href="https://github.com/grpc/proposal/blob/master/A78-grpc-metrics-wrr-pf-xds.md#xdsclient">
  }
      Bootstrapper.ServerInfo serverInfo, String clusterName, @Nullable String edsServiceName,
      encodedSegs.add(UrlEscapers.urlPathSegmentEscaper().escape(pathSeg));
import java.util.concurrent.Future;
   * caller should use {@link LoadStatsManager2.ClusterLocalityStats#release} to release its
      this.updateTimeNanos = updateTimeNanos;
  /**

    public UpdateFailureState getErrorState() {
    String authority;
      uri = new URI(resourceName);
      Locality locality) {

import java.util.Collections;
    }
  public Bootstrapper.BootstrapInfo getBootstrapInfo() {
      public String getFailedDetails() {
  public LoadStatsManager2.ClusterLocalityStats addClusterLocalityStats(
   * Unregisters the given resource watcher.
  }
    }
     * resource has been delivered, the watcher should stop using the previously delivered
    }
  /**
 * See the License for the specific language governing permissions and
    List<String> encodedSegs = new ArrayList<>();
     * config_dump.proto</a>
   * be reported to the load reporting server. The returned object is reference counted and the

    }
  }

   * responsible for sending load reports to the control plane servers.

      return new ResourceMetadata(ResourceMetadataStatus.TIMEOUT, "", 0, false, null, null);
   * <p>Note that we expect that the implementer to:
        ResourceMetadataStatus status, String version, long updateTimeNanos, boolean cached,
  /**
    void startTask() {
      String resourceName,
    @Nullable

  /*

    String canonifiedQuery = Joiner.on('&').join(canonicalContextParams);

   * - Comply with the guarantee to not generate certain statuses by the library:
  public <T extends ResourceUpdate> void cancelXdsResourceWatch(XdsResourceType<T> type,
    URI uri = URI.create(resourceName);
 * you may not use this file except in compliance with the License.
    for (String pathSeg : pathSegs) {

import static io.grpc.xds.client.Bootstrapper.XDSTP_SCHEME;
    private final String version;
import io.grpc.xds.client.Bootstrapper.ServerInfo;
  }
    }
  /**
  /**
import javax.annotation.Nullable;
      ResourceWatcher<T> watcher,
    /** Called when the ADS stream is closed passively. */
   *
    ProcessingTracker(Runnable completionListener, Executor executor) {
    }
 * Licensed under the Apache License, Version 2.0 (the "License");
  /**
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/10862")
    public static ResourceMetadata newResourceMetadataUnknown() {
    }
  }
    return true;
  static final class ProcessingTracker {
    }

    public enum ResourceMetadataStatus {
    public String getVersion() {
  /**
   */
      authority = uri.getAuthority();
      String resourceName,
   */
 * Unless required by applicable law or agreed to in writing, software
    void onComplete() {
      return cached;
      return errorState;
   * @see <a
import com.google.common.net.UrlEscapers;
          metadata.getVersion(), metadata.getUpdateTimeNanos(), cached, metadata.getRawResource(),
     * an existing timer for the resource, start a timer for the resource.
      Bootstrapper.ServerInfo serverInfo, String clusterName, @Nullable String edsServiceName,
      public String getFailedVersion() {
/**
     * @param serverInfo the xds server to get the resources from
        this.failedDetails = checkNotNull(failedDetails, "failedDetails");
      /** The rejected version string of the last failed update attempt. */
 *
                                    XdsResourceType<?> resourceType);
import java.util.Collection;
    @Nullable
      return new ResourceMetadata(ResourceMetadataStatus.REQUESTED, "", 0, false, null, null);
   * <p>The snapshot is a map from the "resource type" to

    @Nullable private final UpdateFailureState errorState;
      return resourceName;
    /** The timestamp when the resource was last successfully updated. */
      ResourceWatcher<T> watcher) {
   * Adds load stats for the specified locality (in the specified cluster with edsServiceName) by
     *

     * wildcard mode.
        ProcessingTracker processingTracker);
import com.google.protobuf.Any;
   * Adds drop stats for the specified cluster with edsServiceName by using the returned object
package io.grpc.xds.client;
        this.failedVersion = checkNotNull(failedVersion, "failedVersion");
      }

      /** Timestamp of the last failed update attempt. */
      public long getFailedUpdateTimeNanos() {
  }
 */
  }
      return false;
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/10862")
        String failedDetails, boolean cached) {
 * protocols (e.g., LDS, RDS, VHDS, CDS and EDS) over a single channel. Watch-based interfaces
    /**
   */
import io.grpc.ExperimentalApi;
   * @param backendMetricPropagation Configuration for which backend metrics should be propagated
    @Nullable
      pendingTask.incrementAndGet();
   * <i>hard</i> reference when it is safe to stop reporting RPC loads for the specified locality
import com.google.common.util.concurrent.ListenableFuture;
     * For any of the subscribers to one of the specified resources, if there isn't a result or
    }
  /**

      canonicalContextParams.add(query);
     * Called to deliver a transient error that should not affect the watcher's use of any
   */
        XdsResourceType<?> resourceType, ServerInfo serverInfo, String versionInfo,
   * when it is safe to stop reporting dropped RPCs for the specified cluster in the future.
     * <p>Note an empty collection indicates subscribing to resources of the given type with
  // Must be synchronized.
   *     A78-grpc-metrics-wrr-pf-xds.md</a>
import com.google.common.util.concurrent.MoreExecutors;
    URI uri;
  interface XdsResponseHandler {
  }

  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/10862")
    public Any getRawResource() {
    /**
  /**
 *
    private final Runnable completionListener;
  }

  }
   * The metadata of the xDS resource; used by the xDS config dump.
    watchXdsResource(type, resourceName, watcher, MoreExecutors.directExecutor());
   *   propagated to the channel, override it with {@link io.grpc.Status.Code#UNAVAILABLE}.
    if (!type.equals(slashSplitter.splitToList(typeUrl).get(1))) {
 *     http://www.apache.org/licenses/LICENSE-2.0
    }
    checkNotNull(resourceName, "resourceName");
   * Returns a {@link ListenableFuture} to the snapshot of the subscribed resources as
    }
      this.version = checkNotNull(version, "version");
     * @param type       the type of the resources that should be retrieved
    }
    } else {
     * status between the xDS client and the xDS server.
   * working stream is defined in gRFC A78.
   */
          String failedVersion, long failedUpdateTimeNanos, String failedDetails) {
  public static String canonifyResourceName(String resourceName) {

      return false;
   * a map ("resource name": "resource metadata").
     *
  public LoadStatsManager2.ClusterDropStats addClusterDropStats(


    void startMissingResourceTimers(Collection<String> resourceNames,
     */
import io.grpc.Status;
 * Copyright 2019 The gRPC Authors
   * Returns a map of control plane server info objects to the LoadReportClients that are


    }
import com.google.common.base.Joiner;

     *
    if (!resourceName.startsWith(XDSTP_SCHEME)) {
        return failedDetails;
      String resourceName,
    throw new UnsupportedOperationException();
        return failedVersion;
    }
     * <p>This is a native representation of xDS ConfigDump ClientResourceStatus, see
