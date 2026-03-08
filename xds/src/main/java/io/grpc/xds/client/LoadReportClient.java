      }

        logger.log(XdsLogLevel.DEBUG, "Initial LRS response received");
    retryStopwatch.reset().start();

        public void run() {
    }
  private ScheduledHandle lrsRpcRetryTimer;
    }
      if (lrsStream == this) {
    this.retryStopwatch = checkNotNull(stopwatchSupplier, "stopwatchSupplier").get();
import io.grpc.MethodDescriptor;
          .setLoadReportInterval(Durations.fromNanos(stats.loadReportIntervalNano()))
    }
    this.timerService = checkNotNull(scheduledExecutorService, "timeService");
/**
  }
      return builder
                        .setNumRequestsFinishedWithMetric(
      SynchronizationContext syncContext,
 * You may obtain a copy of the License at
 * Client of xDS load reporting service based on LRS protocol, which reports load stats of

        .addClientFeatures("envoy.lrs.supports_send_all_clusters").build();
   * stats periodically. Calling this method on an already started {@link LoadReportClient} is
          handleRpcResponse(response.getClustersList(), response.getSendAllClusters(),
      }

      logger.log(
import io.grpc.xds.client.Stats.DroppedRequests;
   * Establishes load reporting communication and negotiates with traffic director to report load
      this.call = xdsTransport.createStreamingCall(method.getFullMethodName(),
      }
    private void scheduleNextLoadReport() {
  private LrsStream lrsStream;
      closed = true;
      }
import com.google.protobuf.util.Durations;
      LoadStatsManager2 loadStatsManager,
import com.google.common.base.Stopwatch;
      BackoffPolicy.Provider backoffPolicyProvider,
import io.grpc.Status;
        lrsRpcRetryPolicy = backoffPolicyProvider.get();
  }
    void handleRpcResponse(List<String> clusters, boolean sendAllClusters,
      if (loadReportTimer != null && loadReportTimer.isPending()) {
import io.grpc.xds.client.XdsLogger.XdsLogLevel;
    logger.log(XdsLogLevel.INFO, "Created");
  @VisibleForTesting
        loadReportTimer = syncContext.schedule(
import io.envoyproxy.envoy.service.load_stats.v3.LoadStatsResponse;
        logger.log(XdsLogLevel.INFO, "Report loads for all clusters");
      if (closed) {
    }
    boolean closed;
      }
    boolean initialResponseReceived;
    syncContext.throwIfNotInThisSynchronizationContext();
  private final SynchronizationContext syncContext;
          "LRS stream closed with status {0}: {1}. Cause: {2}",
    if (!started) {
      Supplier<Stopwatch> stopwatchSupplier) {
        loadReportTimer.cancel();
    private void handleStreamClosed(Status status) {
        loadReportTimer.cancel();
          status.getCode(), status.getDescription(), status.getCause());
      Node node,
      }
      if (closed) {
        public void run() {


      }
      if (reportAllClusters) {
  private final class LrsStream implements EventHandler<LoadStatsResponse> {

    }
          if (status.isOk()) {
import javax.annotation.Nullable;
    @Override
    private final StreamingCall<LoadStatsRequest, LoadStatsResponse> call;
      }
      ScheduledExecutorService scheduledExecutorService,
    }
    public void onRecvMessage(LoadStatsResponse response) {
    }
    public void onStatusReceived(final Status status) {
            .setTotalErrorRequests(upstreamLocalityStats.totalErrorRequests())
import io.envoyproxy.envoy.service.load_stats.v3.LoadReportingServiceGrpc;
  private static final MethodDescriptor<LoadStatsRequest, LoadStatsResponse> method =
  private final XdsLogger logger;
import java.util.concurrent.ScheduledExecutorService;
import io.grpc.InternalLogId;
    this.xdsTransport = checkNotNull(xdsTransport, "xdsTransport");
    lrsStream = new LrsStream();
@Internal
      }
import java.util.stream.Collectors;
import io.grpc.internal.BackoffPolicy;
    }
        logger.log(XdsLogLevel.INFO, "Report loads for clusters: ", clusters);
import java.util.Collections;
    startLrsRpc();
  @VisibleForTesting
      }
    }
            new LoadReportingTask(this), intervalNano, TimeUnit.NANOSECONDS, timerService);

                    io.envoyproxy.envoy.config.core.v3.Locality.newBuilder()
    @Override
              .setClusterName(stats.clusterName());
    this.backoffPolicyProvider = checkNotNull(backoffPolicyProvider, "backoffPolicyProvider");
        loadReportTimer = null;
    LoadReportingTask(LrsStream stream) {
            new LrsRpcRetryTask(), delayNanos, TimeUnit.NANOSECONDS, timerService);
                           long loadReportIntervalNano) {

    this.node = checkNotNull(node, "node").toBuilder()
      logger.log(XdsLogLevel.INFO, "Update load reporting interval to {0} ns", intervalNano);
            handleStreamClosed(Status.UNAVAILABLE.withDescription("Closed by server"));

    logger.log(XdsLogLevel.INFO, "Stopping load reporting RPC");
      // The back-off policy determines the interval between consecutive RPC upstarts, thus the
          io.envoyproxy.envoy.config.endpoint.v3.ClusterStats.newBuilder()
      closed = true;
    this.loadStatsManager = checkNotNull(loadStatsManager, "loadStatsManager");
      this.stream = stream;
    List<String> clusterNames;  // clusters to report loads for, if not report all.
  @Nullable
      if (stats.clusterServiceName() != null) {
      // depending on how much time was spent in the previous RPC.
      lrsStream.close(Status.CANCELLED.withDescription("stop load reporting").asException());
  public void stopLoadReporting() {
  private final Stopwatch retryStopwatch;
 * Copyright 2019 The gRPC Authors
    }
            .addAllLoadMetricStats(
    @Override
 */
          LoadStatsRequest.newBuilder().setNode(node.toEnvoyProtoNode());
      reportAllClusters = sendAllClusters;
            .setTotalIssuedRequests(upstreamLocalityStats.totalIssuedRequests())
import io.grpc.xds.client.Stats.UpstreamLocalityStats;
                        .setZone(upstreamLocalityStats.locality().zone())
        ClusterStats stats) {
 *     http://www.apache.org/licenses/LICENSE-2.0
        return;
import com.google.common.base.Supplier;
      scheduleNextLoadReport();
    boolean reportAllClusters;
  private static class LoadReportingTask implements Runnable {
                .setDroppedCount(droppedRequests.droppedCount()));
    public void run() {
      call.start(this);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      if (loadReportTimer != null && loadReportTimer.isPending()) {
  private final Node node;
import io.grpc.xds.client.XdsTransportFactory.EventHandler;
    started = false;
      }
        lrsRpcRetryTimer = syncContext.schedule(
  private final InternalLogId logId;
      return;
   * {@link LoadReportClient} is no-op.
  }
    logger.log(XdsLogLevel.INFO, "Starting load reporting RPC");
  public final LoadStatsManager2 loadStatsManager;
    started = true;
    private void close(Exception error) {
        clusterNames = clusters;
      lrsRpcRetryTimer.cancel();
      }
      for (DroppedRequests droppedRequests : stats.droppedRequestsList()) {

  private final XdsTransport xdsTransport;

import java.util.concurrent.TimeUnit;
      } else {
          logger.log(XdsLogLevel.DEBUG, "Received LRS response:\n{0}", response);
            handleStreamClosed(status);
    }
    logId = InternalLogId.allocate("lrs-client", null);
      LoadStatsRequest request = requestBuilder.build();
        // Reset the backoff sequence if balancer has sent the initial response, or backoff sequence
        lrsStream = null;
    }
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.Internal;
    logger = XdsLogger.withLogId(logId);
/*
        }
        clusterStatsList = new ArrayList<>();
  public boolean lrsStreamIsNull() {
      } else {
import io.grpc.SynchronizationContext.ScheduledHandle;
      } else {
        initialResponseReceived = true;
          } else {
import io.grpc.SynchronizationContext;
  }
    }
          method.getRequestMarshaller(), method.getResponseMarshaller());
      LoadReportingServiceGrpc.getStreamLoadStatsMethod();
        }


    this.syncContext = checkNotNull(syncContext, "syncContext");
public final class LoadReportClient {
}
                        .build())
 * limitations under the License.
    }
      }
  }
      syncContext.execute(new Runnable() {
      return;
          .setTotalDroppedRequests(stats.totalDroppedRequests())
          clusterStatsList.addAll(loadStatsManager.getClusterStatsReports(name));
      for (UpstreamLocalityStats upstreamLocalityStats : stats.upstreamLocalityStatsList()) {
      XdsTransport xdsTransport,
      }
        @Override
    @Override
 * you may not use this file except in compliance with the License.
    return lrsStream == null;
    }
 * Unless required by applicable law or agreed to in writing, software

    if (started) {
                .setCategory(droppedRequests.category())
import java.util.ArrayList;
          }
        builder.addUpstreamLocalityStats(
    if (lrsRpcRetryTimer != null && lrsRpcRetryTimer.isPending()) {
        // has never been initialized.
      stream.sendLoadReport();
  public LoadReportClient(
    }
      });
  private void startLrsRpc() {
      sendLoadStatsRequest(clusterStatsList);
      }
      }
   */
                        .setSubZone(upstreamLocalityStats.locality().subZone()))
    }
  @VisibleForTesting
import java.util.List;

  }
    public void onReady() {}
import static com.google.common.base.Preconditions.checkArgument;
        for (String name : clusterNames) {
  private boolean started;
  public void startLoadReporting() {
        startLrsRpc();

    if (lrsStream != null) {
 * distributed under the License is distributed on an "AS IS" BASIS,
    private void cleanUp() {
    void sendLoadStatsRequest(List<ClusterStats> clusterStatsList) {
        }
import io.grpc.xds.client.EnvoyProtoData.Node;
import io.envoyproxy.envoy.service.load_stats.v3.LoadStatsRequest;
            io.envoyproxy.envoy.config.endpoint.v3.UpstreamLocalityStats.newBuilder()
        return;
      if (delayNanos <= 0) {
   * no-op.
        requestBuilder.addClusterStats(buildClusterStats(stats));
    // Do not shut down channel as it is not owned by LrsClient.
      return;
        return;
          call.startRecvMessage();
    private io.envoyproxy.envoy.config.endpoint.v3.ClusterStats buildClusterStats(
      logger.log(XdsLogLevel.DEBUG, "Sent LoadStatsRequest\n{0}", request);
        clusterStatsList = loadStatsManager.getAllClusterStatsReports();
    checkState(lrsStream == null, "previous lbStream has not been cleared yet");
      sendLoadStatsRequest(Collections.<ClusterStats>emptyList());
    if (!started) {

 * gRPC client's perspective to a management server.


      List<ClusterStats> clusterStatsList;
      intervalNano = loadReportIntervalNano;
      if (closed) {
                        .setMetricName(e.getKey())
    public void run() {
  }
      for (ClusterStats stats : clusterStatsList) {
 */
                .setLocality(
                        .setTotalMetricValue(e.getValue().totalMetricValue())
    }

                    e -> io.envoyproxy.envoy.config.endpoint.v3.EndpointLoadMetricStats.newBuilder()
      logger.log(XdsLogLevel.DEBUG, "Sending initial LRS request");
  @Nullable
    @Override
      // actual delay may be smaller than the value from the back-off policy, or even negative,
    syncContext.throwIfNotInThisSynchronizationContext();
      startLrsRpc();
  @Nullable
                upstreamLocalityStats.loadMetricStatsMap().entrySet().stream().map(
      io.envoyproxy.envoy.config.endpoint.v3.ClusterStats.Builder builder =
import static com.google.common.base.Preconditions.checkNotNull;
import io.grpc.xds.client.XdsTransportFactory.StreamingCall;

    }

        @Override
            io.envoyproxy.envoy.config.endpoint.v3.ClusterStats.DroppedRequests.newBuilder()
      });
          lrsRpcRetryPolicy.nextBackoffNanos() - retryStopwatch.elapsed(TimeUnit.NANOSECONDS);
      if (reportAllClusters) {
import io.grpc.xds.client.XdsTransportFactory.XdsTransport;
      call.sendMessage(request);
    LrsStream() {
      logger.log(XdsLogLevel.INFO, "Retry LRS stream in {0} ns", delayNanos);
      scheduleNextLoadReport();
        return;
            .setTotalRequestsInProgress(upstreamLocalityStats.totalRequestsInProgress())
          .build();
 *
      long delayNanos =

                        .setRegion(upstreamLocalityStats.locality().region())
      // Cancel pending load report and reschedule with updated load reporting interval.
            .setTotalSuccessfulRequests(upstreamLocalityStats.totalSuccessfulRequests())
        loadReportTimer = null;
package io.grpc.xds.client;
  private class LrsRpcRetryTask implements Runnable {

                            e.getValue().numRequestsFinishedWithMetric())
import com.google.common.annotations.VisibleForTesting;
    ScheduledHandle loadReportTimer;
                .collect(Collectors.toList())));
    private void sendLoadReport() {
      if (closed) {

      LoadStatsRequest.Builder requestBuilder =
 *
      if (intervalNano > 0) {
   * Terminates load reporting. Calling this method on an already stopped
      call.sendError(error);
    private final LrsStream stream;
    long intervalNano = -1;

   */
import io.grpc.xds.client.Stats.ClusterStats;
  /**
  private final ScheduledExecutorService timerService;
  }
 * See the License for the specific language governing permissions and
  /**
      cleanUp();
  private final BackoffPolicy.Provider backoffPolicyProvider;

      syncContext.execute(new Runnable() {
        builder.addDroppedRequests(
          XdsLogLevel.ERROR,
              Durations.toNanos(response.getLoadReportingInterval()));
      }
import static com.google.common.base.Preconditions.checkState;
      checkArgument(!status.isOk(), "unexpected OK status");
  private BackoffPolicy lrsRpcRetryPolicy;
      cleanUp();
        builder.setClusterServiceName(stats.clusterServiceName());
      if (!initialResponseReceived) {
      if (initialResponseReceived || lrsRpcRetryPolicy == null) {
 *
