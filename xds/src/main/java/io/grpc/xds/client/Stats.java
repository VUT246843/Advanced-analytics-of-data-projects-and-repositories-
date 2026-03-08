    public abstract ImmutableMap<String, BackendLoadMetricStats> loadMetricStatsMap();
    abstract String clusterName();
  }


    public static UpstreamLocalityStats create(Locality locality, long totalIssuedRequests,


    }
  private Stats() {}

@Internal

  }

      return numRequestsFinishedWithMetric;
import java.util.Map;
 * Copyright 2021 The gRPC Authors
          ImmutableMap.copyOf(loadMetricStatsMap));
  }
  @AutoValue
      abstract ClusterStats build();
    public abstract String clusterServiceName();
      return new AutoValue_Stats_UpstreamLocalityStats(locality, totalIssuedRequests,
      numRequestsFinishedWithMetric += 1;
    public abstract ImmutableList<DroppedRequests> droppedRequestsList();
      abstract long loadReportIntervalNano();

/** Represents client load stats. */
import com.google.common.collect.ImmutableMap;
  /**

    public static DroppedRequests create(String category, long droppedCount) {
    }
public final class Stats {
  public static final class BackendLoadMetricStats {
    public abstract long totalIssuedRequests();

    public void addMetricValueAndIncrementRequestsFinished(double metricValue) {
 * limitations under the License.
}
                                        long totalSuccessfulRequests, long totalErrorRequests,
     * the existing {@link BackendLoadMetricStats}.

      return new AutoValue_Stats_ClusterStats.Builder()
        return this;


    }
    private double totalMetricValue;
    @Nullable
      abstract Builder clusterServiceName(String clusterServiceName);



 * Unless required by applicable law or agreed to in writing, software
 *
                                        Map<String, BackendLoadMetricStats> loadMetricStatsMap) {
                                        long totalRequestsInProgress,

      abstract ImmutableList.Builder<UpstreamLocalityStats> upstreamLocalityStatsListBuilder();
   * Load metric stats for multi-dimensional load balancing.
    private long numRequestsFinishedWithMetric;
      }
    BackendLoadMetricStats(long numRequestsFinishedWithMetric, double totalMetricValue) {

      return totalMetricValue;

     */
    @SuppressWarnings("UnusedReturnValue")
    /**
    public abstract static class Builder {
 * See the License for the specific language governing permissions and
        upstreamLocalityStatsListBuilder().add(upstreamLocalityStats);
   */
      return new AutoValue_Stats_DroppedRequests(category, droppedCount);

      this.totalMetricValue = totalMetricValue;
          .totalDroppedRequests(0L)  // default initialization
import com.google.common.collect.ImmutableList;
  /** Cluster-level load stats. */
  @AutoValue
 * Licensed under the Apache License, Version 2.0 (the "License");
 *     http://www.apache.org/licenses/LICENSE-2.0
      totalMetricValue += metricValue;
    public abstract ImmutableList<UpstreamLocalityStats> upstreamLocalityStatsList();
      abstract ImmutableList.Builder<DroppedRequests> droppedRequestsListBuilder();

      Builder addUpstreamLocalityStats(UpstreamLocalityStats upstreamLocalityStats) {
      this.numRequestsFinishedWithMetric = numRequestsFinishedWithMetric;
import com.google.auto.value.AutoValue;
    }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          .loadReportIntervalNano(0L);
 */

/*
    public abstract long totalErrorRequests();

import javax.annotation.Nullable;
     * Adds the given {@code metricValue} and increments the number of requests finished counter for

  }
package io.grpc.xds.client;
    public abstract Locality locality();
 * distributed under the License is distributed on an "AS IS" BASIS,
    public double totalMetricValue() {
      }
      abstract Builder clusterName(String clusterName);



  public abstract static class UpstreamLocalityStats {
    @AutoValue.Builder

    }
    }

  /** Stats for dropped requests. */
 * You may obtain a copy of the License at
      abstract Builder loadReportIntervalNano(long loadReportIntervalNano);
  public abstract static class ClusterStats {
    public abstract long totalDroppedRequests();
import io.grpc.Internal;
        droppedRequestsListBuilder().add(droppedRequests);


          totalSuccessfulRequests, totalErrorRequests, totalRequestsInProgress,
  @AutoValue
    public abstract long totalRequestsInProgress();
    public long numRequestsFinishedWithMetric() {
    public abstract String category();
    }
  public abstract static class DroppedRequests {

    }

    public abstract long loadReportIntervalNano();

 *


      Builder addDroppedRequests(DroppedRequests droppedRequests) {
    public abstract long droppedCount();
 *
    public static Builder newBuilder() {
    public abstract long totalSuccessfulRequests();
 * you may not use this file except in compliance with the License.
        return this;
  /** Load stats aggregated in locality level. */
      abstract Builder totalDroppedRequests(long totalDroppedRequests);
