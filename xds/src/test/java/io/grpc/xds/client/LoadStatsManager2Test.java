import org.junit.runner.RunWith;
  }

    ClusterLocalityStats counter = loadStatsManager.getClusterLocalityStats(
    assertThat(localityStats.loadMetricStatsMap().containsKey("named1")).isTrue();
        Iterables.getOnlyElement(stats.upstreamLocalityStatsList());
    assertThat(findDroppedRequestCount(stats.droppedRequestsList(), "lb")).isEqualTo(1L);
    counter.recordCallFinished(Status.OK);
    loadCounter1.recordBackendLoadMetricStats(ImmutableMap.of("named1", 1.618));
import javax.annotation.Nullable;
        .isWithin(TOLERANCE).of(123.4);
    loadCounter2.recordCallFinished(Status.UNAVAILABLE);
      if (stats.clusterName().equals(cluster)
          && Objects.equals(stats.clusterServiceName(), edsServiceName)) {
  private static final String CLUSTER_NAME1 = "cluster-foo.googleapis.com";
    assertThat(stats2.upstreamLocalityStatsList()).isEmpty();  // no per-locality stats
      if (stats.locality().equals(locality)) {
import io.grpc.xds.client.Stats.UpstreamLocalityStats;
    loadStats1 = findLocalityStats(stats1.upstreamLocalityStatsList(), LOCALITY1);
    assertThat(stats1).isNotNull();
    assertThat(loadStats1.totalSuccessfulRequests()).isEqualTo(1L);
    localityStats = Iterables.getOnlyElement(stats.upstreamLocalityStatsList());
    ClusterStats stats = Iterables.getOnlyElement(
    LoadStatsManager2.isEnabledOrcaLrsPropagation = originalVal;

  @Test
    assertThat(localityStats.loadMetricStatsMap().isEmpty()).isTrue();
 *
 *
    ClusterDropStats dropCounter2 = loadStatsManager.getClusterDropStats(
  private static final Locality LOCALITY2 =
      List<ClusterStats> statsList, String cluster, @Nullable String edsServiceName) {
    ClusterLocalityStats ref1 = loadStatsManager.getClusterLocalityStats(
        .isWithin(TOLERANCE).of(567.8);
    assertThat(loadStats2.totalIssuedRequests()).isEqualTo(9L);
        1L);
    assertThat(drop).isNotNull();
        CLUSTER_NAME1, EDS_SERVICE_NAME1);
    assertThat(localityStats.loadMetricStatsMap().containsKey("named1")).isTrue();
  private static final String EDS_SERVICE_NAME2 = "backend-service-bar.googleapis.com";
    ref1.recordCallStarted();
    assertThat(stats1.loadReportIntervalNano()).isEqualTo(TimeUnit.SECONDS.toNanos(5L + 10L));


      }

    List<ClusterStats> clusterStatsList = loadStatsManager.getClusterStatsReports(CLUSTER_NAME1);
    assertThat(localityStats.loadMetricStatsMap().get("named_metrics.named1").totalMetricValue())
  @Test
        CLUSTER_NAME1, EDS_SERVICE_NAME1, LOCALITY2);
        loadStats2.loadMetricStatsMap().get("named3").numRequestsFinishedWithMetric()).isEqualTo(
    assertThat(localityStats.totalIssuedRequests()).isEqualTo(2L);
    ClusterLocalityStats stats = loadStatsManager.getClusterLocalityStats(
        Arrays.asList("cpu_utilization", "named_metrics.named1"));
        .of(-2.718);
 */

    assertThat(loadStats2.totalIssuedRequests()).isEqualTo(0L);
    assertThat(stats.totalDroppedRequests()).isEqualTo(1L);

  }
        loadStatsManager.getClusterStatsReports(CLUSTER_NAME1));
import io.grpc.Status;
    assertThat(localityStats.totalRequestsInProgress()).isEqualTo(0L);
    BackendMetricPropagation backendMetricPropagation = BackendMetricPropagation.fromMetricSpecs(
    // release the counter, but requests still in-flight
        CLUSTER_NAME2, null, LOCALITY3);
    assertThat(stats3.upstreamLocalityStatsList()).hasSize(1);  // one localities
        2.718);
    counter.recordBackendLoadMetricStats(ImmutableMap.of("named1", 1.414));
    localityStats = Iterables.getOnlyElement(stats.upstreamLocalityStatsList());
    assertThat(localityStats.loadMetricStatsMap().get("named_metrics.named2").totalMetricValue())

    assertThat(stats2.loadReportIntervalNano()).isEqualTo(TimeUnit.SECONDS.toNanos(3L));

    assertThat(localityStats.loadMetricStatsMap()).containsKey("cpu_utilization");
    assertThat(clusterStatsList).hasSize(2);
    ref2.recordBackendLoadMetricStats(ImmutableMap.of("named1", -1.0, "named2", 2.718));
    loadCounter3.recordCallStarted();
import io.grpc.xds.client.LoadStatsManager2.ClusterLocalityStats;
    ClusterDropStats ref1 = loadStatsManager.getClusterDropStats(
    stats = Iterables.getOnlyElement(loadStatsManager.getClusterStatsReports(CLUSTER_NAME1));
    assertThat(loadStats1.totalIssuedRequests()).isEqualTo(19L);
    loadCounter2.recordBackendLoadMetricStats(ImmutableMap.of("named3", 0.0009));
    ClusterStats stats = Iterables.getOnlyElement(
        findLocalityStats(stats1.upstreamLocalityStatsList(), LOCALITY1);
    }

        CLUSTER_NAME1, EDS_SERVICE_NAME1);
    assertThat(localityStats.totalIssuedRequests()).isEqualTo(0L);
    ref2.recordDroppedRequest("throttle");
  private static UpstreamLocalityStats findLocalityStats(
        loadStats1.loadMetricStatsMap().get("named1").numRequestsFinishedWithMetric()).isEqualTo(
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.xds.client.Stats.ClusterStats;
    assertThat(stats2.totalDroppedRequests()).isEqualTo(0L);  // no new drops recorded
    assertThat(loadStats1.totalIssuedRequests()).isEqualTo(0L);
    assertThat(loadStats3.totalRequestsInProgress()).isEqualTo(1L);

  public void sharedLoadCounterStatsAggregation() {
    assertThat(stats2.upstreamLocalityStatsList()).isEmpty();  // no per-locality stats
    }
import io.grpc.xds.client.Stats.DroppedRequests;
    assertThat(stats1.totalDroppedRequests()).isEqualTo(0L);  // no new drops recorded
/**
    ClusterStats stats2 = findClusterStats(allStats, CLUSTER_NAME1, EDS_SERVICE_NAME2);
    ClusterStats report = Iterables.getOnlyElement(
public class LoadStatsManager2Test {
    assertThat(stats.totalDroppedRequests()).isEqualTo(4L);  // 2 cagetorized + 2 uncategoized
    assertThat(loadStats1.loadMetricStatsMap().get("named1").totalMetricValue()).isWithin(TOLERANCE)
    assertThat(localityStats.totalIssuedRequests()).isEqualTo(1L + 2L);
    }
    loadStats2 = findLocalityStats(stats1.upstreamLocalityStatsList(), LOCALITY2);
    assertThat(loadStats2.totalRequestsInProgress()).isEqualTo(9L - 1L);
 * You may obtain a copy of the License at

    assertThat(localityStats.totalRequestsInProgress())
  }
    assertThat(stats2.droppedRequestsList()).isEmpty();  // no categorized drops
    for (UpstreamLocalityStats stats : localityStatsList) {
    LoadStatsManager2.isEnabledOrcaLrsPropagation = true;
    assertThat(
  @Nullable
    UpstreamLocalityStats loadStats2 =
    assertThat(localityStats.loadMetricStatsMap()).containsKey("named_metrics.named2");
    loadCounter1.recordBackendLoadMetricStats(ImmutableMap.of("named1", 99.0));
    assertThat(loadStats1.loadMetricStatsMap().containsKey("named2")).isTrue();
  }
    assertThat(localityStats.loadMetricStatsMap()).doesNotContainKey("mem_utilization");
    assertThat(localityStats.loadMetricStatsMap().containsKey("named2")).isTrue();
    assertThat(localityStats.loadMetricStatsMap()).containsKey("named_metrics.named1");
 * Unit tests for {@link LoadStatsManager2}.
        loadStatsManager.getClusterStatsReports(CLUSTER_NAME1));
    ClusterLocalityStats loadCounter1 = loadStatsManager.getClusterLocalityStats(
    counter.recordBackendLoadMetricStats(ImmutableMap.of("named1", 2.718));
    ClusterLocalityStats ref2 = loadStatsManager.getClusterLocalityStats(
    stats.recordCallFinished(Status.OK);
    ClusterStats report = Iterables.getOnlyElement(
        loadStats1.loadMetricStatsMap().get("named2").numRequestsFinishedWithMetric()).isEqualTo(
        .of(3.14159 + 1.618 + 99 - 97.23);
    assertThat(loadStats2.totalRequestsInProgress()).isEqualTo(8L);  // still in-progress
        Arrays.asList("named_metrics.*"));
        .isEqualTo(2L);  // retained by in-flight calls
    assertThat(stats1.upstreamLocalityStatsList()).hasSize(2);  // two localities
    ClusterStats stats = Iterables.getOnlyElement(
  public void dropCounterDelayedDeletionAfterReported() {
 * Licensed under the Apache License, Version 2.0 (the "License");

    assertThat(localityStats.totalRequestsInProgress()).isEqualTo(1L + 2L - 1L - 1L);


    stats2 = findClusterStats(clusterStatsList, CLUSTER_NAME1, EDS_SERVICE_NAME2);
  public void recordAndGetReport() {
    counter.recordDroppedRequest("lb");
        CLUSTER_NAME1, EDS_SERVICE_NAME1, LOCALITY1, backendMetricPropagation);
    assertThat(localityStats.totalSuccessfulRequests()).isEqualTo(0L);
import java.util.Arrays;

  }

      loadCounter2.recordCallStarted();
    BackendMetricPropagation backendMetricPropagation = BackendMetricPropagation.fromMetricSpecs(
      new LoadStatsManager2(fakeClock.getStopwatchSupplier());

    ClusterLocalityStats loadCounter3 = loadStatsManager.getClusterLocalityStats(
    ClusterDropStats ref2 = loadStatsManager.getClusterDropStats(
        loadStatsManager.getClusterStatsReports(CLUSTER_NAME1));
        loadStatsManager.getClusterStatsReports(CLUSTER_NAME1));
    assertThat(localityStats.loadMetricStatsMap().get("cpu_utilization").totalMetricValue())
    counter.recordCallFinished(Status.UNAVAILABLE);
  private static long findDroppedRequestCount(
    assertThat(findDroppedRequestCount(stats1.droppedRequestsList(), "lb")).isEqualTo(1L);
    assertThat(localityStats.totalErrorRequests()).isEqualTo(0L);
    assertThat(localityStats.loadMetricStatsMap().get("named2").totalMetricValue()).isEqualTo(
  }
    stats1 = findClusterStats(clusterStatsList, CLUSTER_NAME1, EDS_SERVICE_NAME1);
    assertThat(findDroppedRequestCount(stats1.droppedRequestsList(), "throttle")).isEqualTo(1L);
 *
    ref1.recordBackendLoadMetricStats(ImmutableMap.of("named1", 3.14159));
        2L);
    assertThat(stats1.loadReportIntervalNano()).isEqualTo(TimeUnit.SECONDS.toNanos(3L));
    ClusterStats stats = Iterables.getOnlyElement(
    assertThat(localityStats.totalErrorRequests()).isEqualTo(0L);

        CLUSTER_NAME1, EDS_SERVICE_NAME1);
    assertThat(loadStatsManager.getClusterStatsReports(CLUSTER_NAME1)).isEmpty();
    assertThat(stats3.loadReportIntervalNano()).isEqualTo(TimeUnit.SECONDS.toNanos(5L + 10L));
    ref2.recordDroppedRequest();
    UpstreamLocalityStats localityStats =
    assertThat(loadStats1.totalErrorRequests()).isEqualTo(0L);

      Locality.create("test_region3", "test_zone3", "test_subzone3");

      loadCounter1.recordCallStarted();
import java.util.Objects;
        localityStats.loadMetricStatsMap().get("named1").numRequestsFinishedWithMetric()).isEqualTo(
    assertThat(loadStats1.totalSuccessfulRequests()).isEqualTo(0L);
        .of(0.0009);

    assertThat(localityStats.loadMetricStatsMap()).containsKey("named_metrics.named1");
    assertThat(loadStatsManager.getClusterStatsReports(CLUSTER_NAME1)).isEmpty();
    UpstreamLocalityStats loadStats3 =
    assertThat(loadStats2.totalErrorRequests()).isEqualTo(1L);
      List<DroppedRequests> droppedRequestsLists, String category) {
        findLocalityStats(stats1.upstreamLocalityStatsList(), LOCALITY2);
        CLUSTER_NAME1, EDS_SERVICE_NAME1, LOCALITY1);
    ref1.recordBackendLoadMetricStats(ImmutableMap.of("named1", 1.618));
  private static ClusterStats findClusterStats(

      Locality.create("test_region2", "test_zone2", "test_subzone2");
    assertThat(loadStats3.totalSuccessfulRequests()).isEqualTo(0L);
    for (DroppedRequests stats : droppedRequestsLists) {
 * distributed under the License is distributed on an "AS IS" BASIS,
    DroppedRequests drop = null;
    ClusterDropStats counter = loadStatsManager.getClusterDropStats(
    assertThat(stats3.totalDroppedRequests()).isEqualTo(0L);  // no drops recorded
    assertThat(loadStats2.totalErrorRequests()).isEqualTo(0L);
    stats = Iterables.getOnlyElement(loadStatsManager.getClusterStatsReports(CLUSTER_NAME1));
    boolean originalVal = LoadStatsManager2.isEnabledOrcaLrsPropagation;
import com.google.common.collect.ImmutableMap;
    assertThat(stats.totalDroppedRequests()).isEqualTo(0L);
  private static final Locality LOCALITY3 =
        Iterables.getOnlyElement(stats3.upstreamLocalityStatsList());
      }
  @Test
    boolean originalVal = LoadStatsManager2.isEnabledOrcaLrsPropagation;
    assertThat(localityStats.totalSuccessfulRequests()).isEqualTo(1L);
    for (ClusterStats stats : statsList) {
      }

        Iterables.getOnlyElement(report.upstreamLocalityStatsList());
        CLUSTER_NAME1, EDS_SERVICE_NAME2);
    assertThat(localityStats.loadMetricStatsMap()).doesNotContainKey("named_metrics.named2");
  @Test
    assertThat(localityStats.totalIssuedRequests()).isEqualTo(0L);
  private static final Locality LOCALITY1 =
        2.718 + 1.414);
        CLUSTER_NAME1, EDS_SERVICE_NAME1, LOCALITY1, backendMetricPropagation);
    dropCounter1.recordDroppedRequest("lb");
  public void recordMetrics_orcaLrsPropagationEnabled_wildcardNamedMetrics() {
    return null;

    assertThat(stats.droppedRequestsList()).hasSize(1);
    assertThat(localityStats.loadMetricStatsMap().get("named_metrics.named1").totalMetricValue())
        1L);
      Locality.create("test_region1", "test_zone1", "test_subzone1");
    assertThat(
    assertThat(loadStats3.totalErrorRequests()).isEqualTo(0L);
    ref2.recordCallStarted();
  private static final double TOLERANCE = 1.0e-10;
  private final FakeClock fakeClock = new FakeClock();
    assertThat(
    assertThat(localityStats.totalRequestsInProgress()).isEqualTo(2L);
import io.grpc.xds.client.LoadStatsManager2.ClusterDropStats;
        1L);

    assertThat(stats.droppedRequestsList()).isEmpty();
    stats.recordTopLevelMetrics(0.8, 0.5, 0.0); // cpu, mem, app
    assertThat(loadStats2.loadMetricStatsMap()).isEmpty();
  public void sharedDropCounterStatsAggregation() {
    assertThat(stats1.totalDroppedRequests()).isEqualTo(1L + 1L);
}
package io.grpc.xds.client;
    assertThat(loadStats1).isNotNull();
    UpstreamLocalityStats localityStats =
    assertThat(stats1.droppedRequestsList()).isEmpty();
import java.util.List;
import com.google.common.collect.Iterables;
        return stats;
        TOLERANCE).of(1.618 + 3.14159 - 1);
    ref1.recordDroppedRequest("lb");
    assertThat(loadStats1.loadMetricStatsMap()).isEmpty();
    assertThat(localityStats.totalErrorRequests()).isEqualTo(1L);
        localityStats.loadMetricStatsMap().get("named2").numRequestsFinishedWithMetric()).isEqualTo(
    List<ClusterStats> allStats = loadStatsManager.getAllClusterStatsReports();
    ClusterLocalityStats stats = loadStatsManager.getClusterLocalityStats(
    ref1.recordCallFinished(Status.OK);
    stats.recordBackendLoadMetricStats(ImmutableMap.of("named1", 123.4, "named2", 567.8));
/*
    assertThat(findDroppedRequestCount(stats.droppedRequestsList(), "throttle")).isEqualTo(1L);
    loadCounter1.recordBackendLoadMetricStats(ImmutableMap.of("named1", 3.14159));
    assertThat(loadStats2.totalSuccessfulRequests()).isEqualTo(0L);
        return stats;
import org.junit.Test;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        3L);
    assertThat(localityStats.loadMetricStatsMap().isEmpty()).isTrue();
    assertThat(loadStats1.totalRequestsInProgress()).isEqualTo(18L);  // still in-progress
    loadCounter1.recordCallFinished(Status.OK);
  @Nullable
import java.util.concurrent.TimeUnit;
    fakeClock.forwardTime(5L, TimeUnit.SECONDS);

    LoadStatsManager2.isEnabledOrcaLrsPropagation = originalVal;
  }
import org.junit.runners.JUnit4;

    assertThat(loadStats1.totalRequestsInProgress()).isEqualTo(19L - 1L);
    ClusterStats stats3 = findClusterStats(allStats, CLUSTER_NAME2, null);
 *     http://www.apache.org/licenses/LICENSE-2.0
        4L);
    assertThat(loadStats2.totalSuccessfulRequests()).isEqualTo(0L);
    assertThat(loadStats2.loadMetricStatsMap().containsKey("named3")).isTrue();
 * See the License for the specific language governing permissions and
    assertThat(stats3.droppedRequestsList()).isEmpty();
    assertThat(loadStats1.loadMetricStatsMap().containsKey("named1")).isTrue();
  @Test
 */
    counter.release();
  }
        loadStatsManager.getClusterStatsReports(CLUSTER_NAME1));
    counter.recordCallStarted();
    ref2.recordCallStarted();
        CLUSTER_NAME1, EDS_SERVICE_NAME1, LOCALITY1);
        CLUSTER_NAME1, EDS_SERVICE_NAME1, LOCALITY1);
      List<UpstreamLocalityStats> localityStatsList, Locality locality) {
    dropCounter1.recordDroppedRequest("throttle");
    return drop.droppedCount();
    UpstreamLocalityStats localityStats =
        Iterables.getOnlyElement(report.upstreamLocalityStatsList());
    fakeClock.forwardTime(10L, TimeUnit.SECONDS);
        Iterables.getOnlyElement(stats.upstreamLocalityStatsList());
    UpstreamLocalityStats loadStats1 =
    loadCounter1.recordBackendLoadMetricStats(ImmutableMap.of("named1", -97.23, "named2", -2.718));
import io.grpc.internal.FakeClock;
@RunWith(JUnit4.class)
    assertThat(stats.droppedRequestsList()).hasSize(2);
    assertThat(allStats).hasSize(3);  // three cluster:edsServiceName
    assertThat(localityStats.loadMetricStatsMap().get("named1").totalMetricValue()).isWithin(
  }
    for (int i = 0; i < 9; i++) {
    assertThat(loadStats3.loadMetricStatsMap()).isEmpty();
    assertThat(stats1.droppedRequestsList()).hasSize(2);


    }
      if (stats.category().equals(category)) {
    LoadStatsManager2.isEnabledOrcaLrsPropagation = true;
    stats.recordCallFinished(Status.OK);
    assertThat(loadStats2.loadMetricStatsMap().get("named3").totalMetricValue()).isWithin(TOLERANCE)
    assertThat(localityStats.totalErrorRequests()).isEqualTo(1L);
  private static final String EDS_SERVICE_NAME1 = "backend-service-foo.googleapis.com";
    assertThat(stats2.droppedRequestsList()).isEmpty();
  private final LoadStatsManager2 loadStatsManager =
    ref1.recordDroppedRequest();
    }
    assertThat(
    for (int i = 0; i < 19; i++) {
        CLUSTER_NAME1, EDS_SERVICE_NAME1);
        .isWithin(TOLERANCE).of(123.4);

 * Copyright 2021 The gRPC Authors
  public void recordMetrics_orcaLrsPropagationEnabled_specificMetrics() {
    counter.recordCallStarted();
    assertThat(Iterables.getOnlyElement(stats.droppedRequestsList()).droppedCount())
    return null;
  }
    assertThat(loadStats1.totalErrorRequests()).isEqualTo(0L);
 * you may not use this file except in compliance with the License.
    stats = Iterables.getOnlyElement(loadStatsManager.getClusterStatsReports(CLUSTER_NAME1));
        .isWithin(TOLERANCE).of(0.8);
    UpstreamLocalityStats localityStats =
    assertThat(loadStats1.loadMetricStatsMap().get("named2").totalMetricValue()).isWithin(TOLERANCE)
  @Test
    assertThat(stats2.loadReportIntervalNano()).isEqualTo(TimeUnit.SECONDS.toNanos(5L + 10L));
  public void loadCounterDelayedDeletionAfterAllInProgressRequestsReported() {
        CLUSTER_NAME1, EDS_SERVICE_NAME1, LOCALITY1);
    assertThat(loadStats3.totalIssuedRequests()).isEqualTo(1L);
        localityStats.loadMetricStatsMap().get("named1").numRequestsFinishedWithMetric()).isEqualTo(
    dropCounter2.recordDroppedRequest();
    assertThat(stats1.upstreamLocalityStatsList()).hasSize(2);  // two localities
        .isEqualTo(1L);
        drop = stats;
    ClusterDropStats dropCounter1 = loadStatsManager.getClusterDropStats(
    assertThat(
    ClusterLocalityStats loadCounter2 = loadStatsManager.getClusterLocalityStats(
    ClusterStats stats1 = findClusterStats(allStats, CLUSTER_NAME1, EDS_SERVICE_NAME1);
    stats.recordBackendLoadMetricStats(ImmutableMap.of("named1", 123.4, "named2", 567.8));
    fakeClock.forwardTime(3L, TimeUnit.SECONDS);
  private static final String CLUSTER_NAME2 = "cluster-bar.googleapis.com";

    assertThat(localityStats.loadMetricStatsMap().get("named1").totalMetricValue()).isEqualTo(
    ref2.recordCallFinished(Status.UNAVAILABLE);
 * limitations under the License.
    assertThat(localityStats.totalSuccessfulRequests()).isEqualTo(1L);
        loadStatsManager.getClusterStatsReports(CLUSTER_NAME1));
    assertThat(localityStats.totalSuccessfulRequests()).isEqualTo(0L);
    assertThat(

    assertThat(stats2.totalDroppedRequests()).isEqualTo(1L);
    counter.release();
  @Test
import static com.google.common.truth.Truth.assertThat;
