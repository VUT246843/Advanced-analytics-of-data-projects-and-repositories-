  @ThreadSafe
  public final class ClusterLocalityStats {
          cluster,
    if (!allDropStats.containsKey(cluster) && !allLoadStats.containsKey(cluster)) {
import javax.annotation.concurrent.ThreadSafe;
  }
    ReferenceCounted<ClusterLocalityStats> ref = localityStats.get(locality);
          clusterName, edsServiceName, locality);
    private ClusterDropStatsSnapshot snapshot() {
    private final ConcurrentMap<String, AtomicLong> categorizedDrops = new ConcurrentHashMap<>();
        }
        cluster, edsServiceName, locality);
      long duration = stopwatch.elapsed(TimeUnit.NANOSECONDS);
        namedMetrics.forEach((name, value) -> updateLoadMetricStats(name, value));
    }
import com.google.common.base.Stopwatch;
            && allDropStats.get(cluster).containsKey(edsServiceName),

    if (!perClusterCounters.containsKey(edsServiceName)) {
      Set<String> toDiscard = new HashSet<>();
import io.grpc.xds.client.Stats.UpstreamLocalityStats;
        if (builder == null) {
    if (clusterDropStats != null) {

    }
        Map<Locality, ReferenceCounted<ClusterLocalityStats>> localityStats =
      LoadStatsManager2.this.releaseClusterLocalityLoadCounter(
     * LoadStatsManager2#getClusterDropStats}). The object may still be recording
        }
    Set<String> allClusters = Sets.union(allDropStats.keySet(), allLoadStats.keySet());
    /**
            clusterLoadStats.get(edsServiceName);
      callsIssued.getAndIncrement();
    }
     *
      }
          builder.addUpstreamLocalityStats(upstreamLocalityStats);

      if (backendMetricPropagation.propagateMemUtilization && memUtilization > 0) {
  /**
      if (!loadMetricStatsMap.containsKey(metricName)) {
public final class LoadStatsManager2 {
     * point will be included in load reports.
          // Use the max (drops/loads) recording interval as the overall interval for the
        allLoadStats.get(cluster);
    }
      perClusterCounters.put(
          toDiscard.add(edsServiceName);
      LoadStatsManager2.this.releaseClusterDropCounter(clusterName, edsServiceName);
        for (Locality locality : localityStats.keySet()) {
    private final long callsIssued;
  }
      }
    return ref.get();
    }
      allLoadStats.put(
          UpstreamLocalityStats upstreamLocalityStats = UpstreamLocalityStats.create(
      this.edsServiceName = edsServiceName;
    /**
        perClusterCounters.get(edsServiceName);
          edsServiceName,
  private final Supplier<Stopwatch> stopwatchSupplier;
      } else {
import com.google.common.base.Supplier;
    }
import io.grpc.Status;
   * clusters since the previous call of this method or {@link #getClusterStatsReports} for each
     * @param applicationUtilization Application utilization metric value
     */
      this.backendMetricPropagation = backendMetricPropagation;
    }
        ClusterStats.Builder builder = ClusterStats.newBuilder().clusterName(cluster);

 */
import java.util.concurrent.TimeUnit;
      String cluster, @Nullable String edsServiceName) {
import javax.annotation.Nullable;
        Map<String, Long> categorizedDrops, long uncategorizedDrops, long durationNano) {
  }
          builder = ClusterStats.newBuilder().clusterName(cluster);
    private final Locality locality;
   * use {@link ClusterLocalityStats#release} to release its <i>hard</i> reference
          if (ref.getReferenceCount() == 0 && snapshot.callsInProgress == 0) {
    }
          updateLoadMetricStats("named_metrics." + name, value);
import java.util.HashMap;
              Math.max(builder.loadReportIntervalNano(), snapshot.durationNano));
     * requests counter of 1 and the {@code value} if the key is not present in the map. Otherwise,
  /**
     */
      return Collections.emptyList();
   * Recorder for dropped requests. One instance per cluster with edsServiceName.
     * Records a request being issued.
      @Nullable BackendMetricPropagation backendMetricPropagation) {



     * reporting. Metrics are filtered based on the backend metric propagation configuration
      String cluster, @Nullable String edsServiceName) {
     * increments the finished requests counter and adds the {@code value} to the existing
     */
    }
      this.loadMetricStatsMap = Collections.unmodifiableMap(
   * Gets or creates the stats object for recording loads for the specified locality (in the
     */
import java.util.concurrent.ConcurrentHashMap;
    /**
    ref.release();
  }
     * metric key {@code name}, creates a new {@link BackendLoadMetricStats} with a finished
 *     http://www.apache.org/licenses/LICENSE-2.0
      res.addAll(getClusterStatsReports(cluster));
      }
package io.grpc.xds.client;
        String clusterName, @Nullable String edsServiceName, Stopwatch stopwatch) {
    private final AtomicLong callsInProgress = new AtomicLong();
    }
        long durationNano, Map<String, BackendLoadMetricStats> loadMetricStatsMap) {
    /**
      allDropStats.put(cluster, new HashMap<String, ReferenceCounted<ClusterDropStats>>());
  }
          builder.clusterServiceName(edsServiceName);
      GrpcUtil.getFlag("GRPC_EXPERIMENTAL_XDS_ORCA_LRS_PROPAGATION", false);
 * granularity and load stats (request counts) are maintained in locality granularity.
      stopwatch.reset().start();
      this.uncategorizedDrops = uncategorizedDrops;
      localityStats.put(
 * limitations under the License.
     * @param memUtilization Memory utilization metric value
    private final long callsInProgress;
          totalCategorizedDrops += entry.getValue();
    private ClusterLocalityStatsSnapshot snapshot() {
     * Records a dropped request with the specified category.
     * Release the <i>hard</i> reference for this stats object (previously obtained via {@link
 * Licensed under the Apache License, Version 2.0 (the "License");
   * when it is safe to discard the future stats for the locality.

      String cluster, @Nullable String edsServiceName, Locality locality,
      callsInProgress.getAndDecrement();
      if (counter != null) {
    }
    private final Stopwatch stopwatch;
      this.callsFailed = callsFailed;
   * #getAllClusterStatsReports}. A {@link ClusterStats} includes stats for a specific cluster with
            totalCategorizedDrops + dropStatsSnapshot.uncategorizedDrops);
    return getClusterLocalityStats(cluster, edsServiceName, locality, null);
   */
    if (!perClusterCounters.containsKey(edsServiceName)) {
      return new ClusterLocalityStatsSnapshot(callsSucceeded.getAndSet(0), callsInProgress.get(),
import io.grpc.xds.client.Stats.ClusterStats;
  // Recorders for loads of each cluster:edsServiceName:locality.
   * specified cluster with edsServiceName) with the specified backend metric propagation
        if (backendMetricPropagation.shouldPropagateNamedMetric(name)) {
    }
    ref.retain();
    /**
        return;
    ReferenceCounted<ClusterDropStats> ref = allDropStats.get(cluster).get(edsServiceName);
          builder.loadReportIntervalNano(
        long callsSucceeded, long callsInProgress, long callsFailed, long callsIssued,
import io.grpc.xds.client.Stats.DroppedRequests;
      for (String edsServiceName : clusterLoadStats.keySet()) {
        allLoadStats.get(cluster);

 * distributed under the License is distributed on an "AS IS" BASIS,
    }
  private static final class ClusterLocalityStatsSnapshot {
    for (ClusterStats.Builder builder : statsReportBuilders.values()) {

        "stats for cluster %s, edsServiceName %s do not exist", cluster, edsServiceName);
    /**
   * Recorder for client loads. One instance per locality (in cluster with edsService).
  /**
}
      }
  }
    List<ClusterStats> res = new ArrayList<>();
 *
      Map<String, BackendLoadMetricStats> loadMetricStatsMapCopy;
  }
            localitiesToDiscard.add(locality);
    @Nullable
        if (ref.getReferenceCount() == 0) {  // stats object no longer needed after snapshot
   * configuration. The returned object is reference counted and the caller should
    ReferenceCounted<ClusterDropStats> ref = perClusterCounters.get(edsServiceName);
          edsServiceName, new HashMap<Locality, ReferenceCounted<ClusterLocalityStats>>());
    for (String cluster : allClusters) {
        }
   */
      }
        localityStats.keySet().removeAll(localitiesToDiscard);
   * specified cluster since the previous call of this method or {@link
      for (String edsServiceName : clusterDropStats.keySet()) {
@ThreadSafe
          locality,
    return Collections.unmodifiableList(res);
        long totalCategorizedDrops = 0L;
     * @param cpuUtilization CPU utilization metric value
        updateLoadMetricStats("application_utilization", applicationUtilization);
      perClusterCounters.put(
  synchronized List<ClusterStats> getAllClusterStatsReports() {
  public synchronized ClusterDropStats getClusterDropStats(

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
      } else {
    // Populate drop stats.
    }
   * edsServiceName.
  @ThreadSafe
              snapshot.callsInProgress, snapshot.loadMetricStatsMap);
      if (!isEnabledOrcaLrsPropagation) {
    checkState(allLoadStats.containsKey(cluster)
  }
    public void recordDroppedRequest() {
    private final String clusterName;
  public static boolean isEnabledOrcaLrsPropagation =
    List<ClusterStats> res = new ArrayList<>();
        ClusterStats.Builder builder = statsReportBuilders.get(edsServiceName);
 *
   */
        String clusterName, @Nullable String edsServiceName, Locality locality,
        statsReportBuilders.put(edsServiceName, builder);
    private ClusterDropStats(
import java.util.Map;
    private final AtomicLong callsSucceeded = new AtomicLong();
      namedMetrics.forEach((name, value) -> {
   * future stats for the cluster.
      clusterLoadStats.keySet().removeAll(toDiscard);
    }
      }
 *
      stopwatch.reset().start();
    ref.retain();
    // Populate load stats for all localities in the cluster.

  /**
    if (clusterLoadStats != null) {
      this.edsServiceName = edsServiceName;
        callsSucceeded.getAndIncrement();
    }
    checkState(allDropStats.containsKey(cluster)

      this.callsInProgress = callsInProgress;
      this.clusterName = checkNotNull(clusterName, "clusterName");
     * Records all custom named backend load metric stats for per-call load reporting. For each
      for (Map.Entry<String, AtomicLong> entry : categorizedDrops.entrySet()) {
  private synchronized void releaseClusterDropCounter(
   */
        }
     */
    Map<String, ReferenceCounted<ClusterDropStats>> perClusterCounters = allDropStats.get(cluster);
    public void recordCallStarted() {
    private final String edsServiceName;
      synchronized (this) {
        updateLoadMetricStats("mem_utilization", memUtilization);
    public synchronized void recordTopLevelMetrics(double cpuUtilization, double memUtilization,
 * You may obtain a copy of the License at
import static com.google.common.base.Preconditions.checkNotNull;
    private final AtomicLong callsFailed = new AtomicLong();
    private final String edsServiceName;
      }
    private final AtomicLong uncategorizedDrops = new AtomicLong();
        ReferenceCounted<ClusterDropStats> ref = clusterDropStats.get(edsServiceName);
        loadMetricStatsMap.get(metricName).addMetricValueAndIncrementRequestsFinished(value);
          ReferenceCounted.wrap(new ClusterLocalityStats(cluster, edsServiceName,

 * See the License for the specific language governing permissions and
        double applicationUtilization) {
            && allLoadStats.get(cluster).containsKey(edsServiceName)
      stopwatch.reset().start();
     * {@link BackendLoadMetricStats}.
      this.callsIssued = callsIssued;
/**
    private final AtomicLong callsIssued = new AtomicLong();
        updateLoadMetricStats("cpu_utilization", cpuUtilization);
import io.grpc.xds.client.Stats.BackendLoadMetricStats;
      String cluster, @Nullable String edsServiceName, Locality locality) {
        loadMetricStatsMapCopy = Collections.unmodifiableMap(loadMetricStatsMap);
    Map<String, ReferenceCounted<ClusterDropStats>> clusterDropStats = allDropStats.get(cluster);
   * edsServiceName. The returned object is reference counted and the caller should use {@link
  public final class ClusterDropStats {
     * recording loads after this method, but there is no guarantee loads recorded after this
          ClusterLocalityStatsSnapshot snapshot = ref.get().snapshot();
      this.stopwatch = checkNotNull(stopwatch, "stopwatch");
      if (status.isOk()) {
   * Gets the traffic stats (drops and loads) as a list of {@link ClusterStats} recorded for all
    }

    private final long durationNano;
   * specific cluster. A {@link ClusterStats} includes stats for a specific cluster with
          statsReportBuilders.put(edsServiceName, builder);
  private final Map<String, Map<String, ReferenceCounted<ClusterDropStats>>> allDropStats =
      this.stopwatch = checkNotNull(stopwatch, "stopwatch");
import com.google.common.annotations.VisibleForTesting;
      AtomicLong counter = categorizedDrops.putIfAbsent(category, new AtomicLong(1L));
        loadMetricStatsMap = new HashMap<>();
      this.durationNano = durationNano;
    if (!allLoadStats.containsKey(cluster)) {
    public void recordDroppedRequest(String category) {
    private final long callsFailed;
import com.google.common.collect.Sets;
    /**

    public void release() {
          toDiscard.add(edsServiceName);
    private final Map<String, BackendLoadMetricStats> loadMetricStatsMap;
     * Records top-level ORCA metrics (CPU, memory, application utilization) for per-call load
    }
              locality, snapshot.callsIssued, snapshot.callsSucceeded, snapshot.callsFailed,
        builder.totalDroppedRequests(
    private Map<String, BackendLoadMetricStats> loadMetricStatsMap = new HashMap<>();
      this.categorizedDrops = Collections.unmodifiableMap(
   * edsServiceName.
/*
import java.util.ArrayList;

      uncategorizedDrops.getAndIncrement();
    ReferenceCounted<ClusterLocalityStats> ref =
import java.util.concurrent.atomic.AtomicLong;
    if (!localityStats.containsKey(locality)) {
    private final long durationNano;
import java.util.List;
     * Release the <i>hard</i> reference for this stats object (previously obtained via {@link
    public synchronized void recordBackendLoadMetricStats(Map<String, Double> namedMetrics) {
  public synchronized List<ClusterStats> getClusterStatsReports(String cluster) {
  }
      // be included in any snapshot. This is acceptable and the race window is extremely small.
        "stats for cluster %s, edsServiceName %s, locality %s not exits",
    private final Map<String, Long> categorizedDrops;
      this.callsSucceeded = callsSucceeded;
     * Records a request finished with the given status.
              cluster, edsServiceName, stopwatchSupplier.get())));
   * Gets the traffic stats (drops and loads) as a list of {@link ClusterStats} recorded for the
    if (!allDropStats.containsKey(cluster)) {
      res.add(builder.build());
      long duration = stopwatch.elapsed(TimeUnit.NANOSECONDS);
        }
     * if configured.
     */
     * Records a dropped request without category.
    public void recordCallFinished(Status status) {
    private final long uncategorizedDrops;
  public LoadStatsManager2(Supplier<Stopwatch> stopwatchSupplier) {
import static com.google.common.base.Preconditions.checkState;
    Map<String, Map<Locality, ReferenceCounted<ClusterLocalityStats>>> perClusterCounters =
   * ClusterDropStats#release()} to release its <i>hard</i> reference when it is safe to discard
 */
          ReferenceCounted.wrap(new ClusterDropStats(
          }
    Map<String, Map<Locality, ReferenceCounted<ClusterLocalityStats>>> clusterLoadStats =
     * be included in load reports.
    private ClusterDropStatsSnapshot(
    }
        loadMetricStatsMap.put(metricName, new BackendLoadMetricStats(1, value));
      return new ClusterDropStatsSnapshot(drops, uncategorizedDrops.getAndSet(0), duration);
        Set<Locality> localitiesToDiscard = new HashSet<>();
          new HashMap<String, Map<Locality, ReferenceCounted<ClusterLocalityStats>>>());
      }

    public void release() {
        Stopwatch stopwatch, BackendMetricPropagation backendMetricPropagation) {
          checkNotNull(categorizedDrops, "categorizedDrops"));
  public synchronized ClusterLocalityStats getClusterLocalityStats(
    private final BackendMetricPropagation backendMetricPropagation;
      String cluster, @Nullable String edsServiceName, Locality locality) {
    }
        callsFailed.getAndIncrement();
        ClusterDropStatsSnapshot dropStatsSnapshot = ref.get().snapshot();
          if (edsServiceName != null) {
import java.util.concurrent.ConcurrentMap;

    return ref.get();
      this.durationNano = durationNano;

      if (backendMetricPropagation.propagateApplicationUtilization && applicationUtilization > 0) {
      }
     * LoadStatsManager2#getClusterLocalityStats}). The object may still be
      // There is a race between this method and snapshot(), causing one drop recorded but may not
    /**
        builder.loadReportIntervalNano(dropStatsSnapshot.durationNano);
  private synchronized void releaseClusterLocalityLoadCounter(
 * you may not use this file except in compliance with the License.

     */
import java.util.HashSet;
          ReferenceCounted<ClusterLocalityStats> ref = localityStats.get(locality);
    private ClusterLocalityStats(
    Map<String, ClusterStats.Builder> statsReportBuilders = new HashMap<>();
            builder.clusterServiceName(edsServiceName);
import java.util.Set;
      new HashMap<>();
    private final String clusterName;
      Map<Locality, ReferenceCounted<ClusterLocalityStats>>>> allLoadStats = new HashMap<>();

          // Only discard stats object after all in-flight calls under recording had finished.
    }
          builder.addDroppedRequests(DroppedRequests.create(entry.getKey(), entry.getValue()));
     * drops after this method, but there is no guarantee drops recorded after this point will
    }
      callsInProgress.getAndIncrement();
          // cluster's stats. In general, they should be mostly identical.
    ref.release();
        drops.put(entry.getKey(), entry.getValue().get());

      categorizedDrops.clear();

import io.grpc.internal.GrpcUtil;
   */
   * Gets or creates the stats object for recording drops for the specified cluster with
      stopwatch.reset().start();
  private static final class ClusterDropStatsSnapshot {
  }

        for (Map.Entry<String, Long> entry : dropStatsSnapshot.categorizedDrops.entrySet()) {
      }
    private final Stopwatch stopwatch;
      }
    }

    private void updateLoadMetricStats(String metricName, double value) {
    }
  private final Map<String, Map<String,
 * Manages client side traffic stats. Drop stats are maintained in cluster (with edsServiceName)
      clusterDropStats.keySet().removeAll(toDiscard);


      if (backendMetricPropagation.propagateCpuUtilization && cpuUtilization > 0) {
import io.grpc.Internal;
    @Nullable
        }
        }
        allLoadStats.get(cluster).get(edsServiceName).get(locality);
      Map<String, Long> drops = new HashMap<>();
    }
          callsFailed.getAndSet(0), callsIssued.getAndSet(0), duration, loadMetricStatsMapCopy);
      });

      this.clusterName = checkNotNull(clusterName, "clusterName");
    private final long callsSucceeded;
  }
import java.util.Collections;
  // Recorders for drops of each cluster:edsServiceName.
        counter.getAndIncrement();
        if (edsServiceName != null) {
            && allLoadStats.get(cluster).get(edsServiceName).containsKey(locality),
          checkNotNull(loadMetricStatsMap, "loadMetricStatsMap"));
    return Collections.unmodifiableList(res);
     * Metrics are filtered based on the backend metric propagation configuration if configured.
      Set<String> toDiscard = new HashSet<>();
  @VisibleForTesting

  /**
  @VisibleForTesting
 * Unless required by applicable law or agreed to in writing, software
 * Copyright 2021 The gRPC Authors
  public synchronized ClusterLocalityStats getClusterLocalityStats(
          }
    Map<Locality, ReferenceCounted<ClusterLocalityStats>> localityStats =
              locality, stopwatchSupplier.get(), backendMetricPropagation)));

      this.locality = checkNotNull(locality, "locality");

        if (localityStats.isEmpty()) {
  @VisibleForTesting
   */
  /**
    this.stopwatchSupplier = checkNotNull(stopwatchSupplier, "stopwatchSupplier");
    private ClusterLocalityStatsSnapshot(
     */
@Internal
    @Nullable
