    verifyNoMoreInteractions(mockLoadReportingService);
    // Fast-forward to a moment before the retry

    // Balancer closes it with an error.
              .contains("LrsRpcRetryTask");
 */
 * See the License for the specific language governing permissions and
    fakeClock.forwardNanos(1);
    addFakeStatsData();
    clusterStats = Iterables.getOnlyElement(request.getClusterStatsList());
      dropStats1.recordDroppedRequest("lb");
    verify(requestObserver).onNext(eq(buildInitialRequest()));
      }
    assertEquals(0, fakeClock.numPendingTasks(LRS_RPC_RETRY_TASK_FILTER));
  private void stopLoadReportingInSyncContext() {
import io.grpc.Context;
    assertThat(localityStats.getLocality().getSubZone()).isEqualTo("subZone1");
    assertEquals(0, fakeClock.numPendingTasks(LOAD_REPORTING_TASK_FILTER));

  private final LoadStatsManager2 loadStatsManager =
    assertThat(loadMetricStats.getNumRequestsFinishedWithMetric()).isEqualTo(3L);
    verify(mockLoadReportingService).streamLoadStats(lrsResponseObserverCaptor.capture());
import io.grpc.Context.CancellationListener;
    requestObserver = lrsRequestObservers.poll();
    assertThat(Durations.toSeconds(clusterStats.getLoadReportInterval())).isEqualTo(10L);
import static org.mockito.Mockito.verify;
    assertThat(scheduledTask.isCancelled()).isTrue();
 *
        Iterables.getOnlyElement(clusterStats.getUpstreamLocalityStatsList());
        }
    mockLoadReportingService = mock(LoadReportingServiceGrpc.LoadReportingServiceImplBase.class,
    verify(requestObserver, times(7)).onNext(requestCaptor.capture());
    assertEquals(1, fakeClock.numPendingTasks(LRS_RPC_RETRY_TASK_FILTER));
    assertThat(callEnded.get()).isTrue();
    assertThat(localityStats.getTotalSuccessfulRequests()).isEqualTo(0L);
    }

      public void run() {
    // Balancer sends a response asking for loads of the cluster.
    inOrder.verify(mockLoadReportingService).streamLoadStats(lrsResponseObserverCaptor.capture());
    assertThat(localityStats.getTotalSuccessfulRequests()).isEqualTo(0L);
    assertThat(loadMetricStats.getTotalMetricValue()).isEqualTo(3.14159 + 1.618 - 2.718);
    responseObserver.onNext(LoadStatsResponse.newBuilder().addClusters(CLUSTER1)
        Iterables.getOnlyElement(fakeClock.getPendingTasks(LOAD_REPORTING_TASK_FILTER));

    requestObserver = lrsRequestObservers.poll();
          .setMetadata(ImmutableMap.of("TRAFFICDIRECTOR_NETWORK_HOSTNAME", "default"))
    fakeClock.forwardNanos(1);
    fakeClock.forwardNanos(4);
    assertThat(localityStats.getLocality().getZone()).isEqualTo("zone1");
    assertThat(localityStats.getLocality().getZone()).isEqualTo("zone1");
import org.junit.runners.JUnit4;
    assertThat(localityStats1.getTotalErrorRequests()).isEqualTo(0L);
        backoffPolicy2);
    assertEquals(0, fakeClock.numPendingTasks(LRS_RPC_RETRY_TASK_FILTER));
    assertThat(localityStats.getTotalIssuedRequests()).isEqualTo(31L);
  public void raceBetweenStopAndLrsStreamRetry() {

      };
import org.mockito.junit.MockitoJUnit;
  @Test

          .setId("LRS test")

    // Reporting task cancelled
    verify(mockLoadReportingService).streamLoadStats(lrsResponseObserverCaptor.capture());
        .isEqualTo("lb");
              @Override

  private ArgumentCaptor<Throwable> errorCaptor;

        Iterables.getOnlyElement(clusterStats1.getUpstreamLocalityStatsList());
                      @Override
                            .putFields(

    fakeClock.forwardTime(1, TimeUnit.MILLISECONDS);
    assertThat(localityStats.getLocality().getRegion()).isEqualTo("region1");
    assertThat(Durations.toSeconds(clusterStats1.getLoadReportInterval())).isEqualTo(20L);
    assertThat(Durations.toSeconds(clusterStats.getLoadReportInterval()))
                Node.newBuilder()
  private final SynchronizationContext syncContext = new SynchronizationContext(
 * Unless required by applicable law or agreed to in writing, software
    assertThat(localityStats.getLocality().getRegion()).isEqualTo("region1");
    assertThat(localityStats.getLoadMetricStatsCount()).isEqualTo(1);
import java.util.concurrent.atomic.AtomicBoolean;
    assertThat(localityStats.getLocality().getSubZone()).isEqualTo("subZone2");
  private LoadReportClient lrsClient;
    assertThat(localityStats.getTotalErrorRequests()).isEqualTo(0L);
  public void lrsStreamClosedAndRetried() {
        .setLoadReportingInterval(Durations.fromNanos(1234L)).build());
    // Fast-forward to a moment before the retry, the time spent in the last try is deducted.
    assertThat(localityStats.getTotalSuccessfulRequests()).isEqualTo(0L);
    assertEquals(1, fakeClock.numPendingTasks(LOAD_REPORTING_TASK_FILTER));
    assertThat(clusterStats.getClusterServiceName()).isEqualTo(EDS_SERVICE_NAME1);
    StreamObserver<LoadStatsRequest> requestObserver =
  private static final String EDS_SERVICE_NAME2 = "backend-service-bar.googleapis.com";
            new GrpcXdsTransportFactory(null).createForTest(channel),
    verify(backoffPolicy2, times(2)).nextBackoffNanos();
                        callEnded.set(true);
    // loads to cluster1 only.

        public boolean shouldAccept(Runnable command) {
  @SuppressWarnings("unchecked")
    localityStats1.recordBackendLoadMetricStats(ImmutableMap.of("named1", -2.718));
    UpstreamLocalityStats localityStats2 =
        InProcessChannelBuilder.forName("fakeLoadReportingServer").directExecutor().build());
    assertEquals("CANCELLED: client cancelled", errorCaptor.getValue().getMessage());
  @Test
    inOrder.verify(backoffPolicy1).nextBackoffNanos();
      @Override
    assertThat(loadMetricStats2.getTotalMetricValue()).isEqualTo(1.414);
import org.junit.Before;
import com.google.protobuf.Struct;
  private static final Locality LOCALITY1 = Locality.create("region1", "zone1", "subZone1");
          throw new AssertionError(e);
    assertThat(lrsRequestObservers).hasSize(1);
    ClusterDropStats dropStats2 = loadStatsManager.getClusterDropStats(CLUSTER2, EDS_SERVICE_NAME2);
    ClusterDropStats dropStats1 = loadStatsManager.getClusterDropStats(CLUSTER1, EDS_SERVICE_NAME1);
    // Fast-forward to a moment before the retry
import com.google.common.collect.Iterables;
    assertThat(localityStats.getTotalIssuedRequests()).isEqualTo(0L);

    // Then time for retry
    verify(requestObserver, times(8)).onNext(requestCaptor.capture());
  private ArgumentCaptor<LoadStatsRequest> requestCaptor;
            NODE,
    assertThat(clusterStats.getDroppedRequestsCount()).isEqualTo(0);
    requestObserver = lrsRequestObservers.poll();
  @Test
  @Test
  @Mock
import io.grpc.SynchronizationContext;
    verify(mockLoadReportingService).streamLoadStats(lrsResponseObserverCaptor.capture());
    assertThat(localityStats.getTotalIssuedRequests()).isEqualTo(31L);
    EndpointLoadMetricStats loadMetricStats = Iterables.getOnlyElement(
    fakeClock.forwardTime(10L, TimeUnit.SECONDS);
        }
    clusterStats = Iterables.getOnlyElement(request.getClusterStatsList());
import io.envoyproxy.envoy.config.endpoint.v3.ClusterStats;
    fakeClock.forwardNanos(1);
        delegatesTo(
    assertThat(localityStats.getTotalErrorRequests()).isEqualTo(0L);
        new LoadReportClient(
    fakeClock.forwardTime(10L, TimeUnit.SECONDS);
    verify(backoffPolicyProvider, times(2)).get();
  private ManagedChannel channel;
    assertThat(localityStats.getLocality().getZone()).isEqualTo("zone1");
    assertThat(localityStats1.getTotalRequestsInProgress()).isEqualTo(31L);
import java.util.ArrayDeque;


    fakeClock.forwardNanos(10);
import com.google.common.collect.ImmutableMap;
    // Simulate receiving a response from traffic director.
    StreamObserver<LoadStatsRequest> requestObserver =
    assertEquals(1234, scheduledTask.getDelay(TimeUnit.NANOSECONDS));
    fakeClock.forwardNanos(TimeUnit.SECONDS.toNanos(2) - 1);
    assertThat(clusterStats.getTotalDroppedRequests()).isEqualTo(52L);
    assertThat(localityStats.getLoadMetricStatsCount()).isEqualTo(1);
    assertThat(clusterStats.getClusterServiceName()).isEqualTo(EDS_SERVICE_NAME2);
import static org.mockito.Mockito.inOrder;

        lrsClient.startLoadReporting();
    responseObserver.onCompleted();
import io.grpc.ManagedChannel;
    assertThat(localityStats.getTotalIssuedRequests()).isEqualTo(0L);
          return command.toString()
  private ArgumentCaptor<StreamObserver<LoadStatsResponse>> lrsResponseObserverCaptor;

    fakeClock.forwardTime(999, TimeUnit.MILLISECONDS);
import com.google.protobuf.Value;
        .thenReturn(TimeUnit.SECONDS.toNanos(2L), TimeUnit.SECONDS.toNanos(20L));
    lrsClient =
      }
                callEnded.set(false);
    verify(requestObserver).onNext(eq(buildInitialRequest()));
    stopLoadReportingInSyncContext();
    // Management server asks to report loads for cluster1.
    ClusterStats clusterStats1 = findClusterStats(request.getClusterStatsList(), CLUSTER1);
      EnvoyProtoData.Node.newBuilder()
                Context.current().addListener(
    assertThat(Iterables.getOnlyElement(clusterStats.getDroppedRequestsList()).getDroppedCount())
  private final ArrayDeque<StreamObserver<LoadStatsRequest>> lrsRequestObservers =
        @Override
  }
            backoffPolicyProvider,
    fakeClock.forwardNanos(TimeUnit.SECONDS.toNanos(20) - 4 - 1);
  }


    verifyNoMoreInteractions(backoffPolicyProvider);
    localityStats2.recordCallFinished(Status.OK);
/*
                StreamObserver<LoadStatsRequest> requestObserver =
    fakeClock.forwardNanos(1233);
    UpstreamLocalityStats localityStats =
    assertThat(localityStats.getTotalSuccessfulRequests()).isEqualTo(0L);
            .build();
    clusterStats = Iterables.getOnlyElement(request.getClusterStatsList());

    assertThat(localityStats.getLocality().getRegion()).isEqualTo("region1");
    fakeClock.forwardNanos(1234);
                lrsRequestObservers.add(requestObserver);
        .isEqualTo(23L);
    verifyNoMoreInteractions(mockLoadReportingService);
    responseObserver.onError(Status.UNAVAILABLE.asException());
/**

          return command.toString()
    assertThat(loadMetricStats2.getNumRequestsFinishedWithMetric()).isEqualTo(1L);
import io.envoyproxy.envoy.config.core.v3.Node;
    assertEquals(0, fakeClock.numPendingTasks(LRS_RPC_RETRY_TASK_FILTER));
    // accidental closed loop of retries to 1 QPS.
    assertThat(lrsRequestObservers).hasSize(1);
    assertThat(localityStats.getLocality().getZone()).isEqualTo("zone2");
    assertEquals(1, fakeClock.numPendingTasks(LRS_RPC_RETRY_TASK_FILTER));
  }
    verify(requestObserver, times(2)).onNext(requestCaptor.capture());
    assertThat(localityStats.getLocality().getZone()).isEqualTo("zone2");
    LoadStatsRequest request = requestCaptor.getValue();
    assertThat(localityStats.getTotalRequestsInProgress()).isEqualTo(31L);
    verify(requestObserver).onNext(eq(buildInitialRequest()));
 * limitations under the License.
    assertThat(clusterStats.getClusterServiceName()).isEqualTo(EDS_SERVICE_NAME1);
        Iterables.getOnlyElement(fakeClock.getPendingTasks(LOAD_REPORTING_TASK_FILTER));
    verifyNoMoreInteractions(mockLoadReportingService);
 */
    localityStats = Iterables.getOnlyElement(clusterStats.getUpstreamLocalityStatsList());
  }
    request = requestCaptor.getValue();

    responseObserver.onNext(LoadStatsResponse.newBuilder().addClusters(CLUSTER1)
    // Then time for retry
 *     http://www.apache.org/licenses/LICENSE-2.0
    assertThat(localityStats1.getLocality().getZone()).isEqualTo("zone1");
@RunWith(JUnit4.class)
    verifyNoMoreInteractions(mockLoadReportingService);
    assertThat(localityStats.getTotalSuccessfulRequests()).isEqualTo(0L);
  private ClusterStats findClusterStats(List<ClusterStats> clusterStatsList, String clusterName) {
    FakeClock.ScheduledTask scheduledTask =
    localityStats = Iterables.getOnlyElement(clusterStats.getUpstreamLocalityStatsList());
    assertThat(localityStats1.getLocality().getSubZone()).isEqualTo("subZone1");
                assertThat(callEnded.get()).isTrue();  // ensure previous call was ended
    assertThat(clusterStats2.getTotalDroppedRequests()).isEqualTo(23L);
  private final FakeClock fakeClock = new FakeClock();


                    .setMetadata(
    request = requestCaptor.getValue();
                    new CancellationListener() {
    channel = cleanupRule.register(
  private final AtomicBoolean callEnded = new AtomicBoolean(true);
    assertThat(localityStats.getLocality().getRegion()).isEqualTo("region2");
    verify(mockLoadReportingService).streamLoadStats(lrsResponseObserverCaptor.capture());
    assertEquals(0, fakeClock.numPendingTasks(LOAD_REPORTING_TASK_FILTER));

        .isEqualTo(52L);
    verify(requestObserver).onNext(eq(buildInitialRequest()));
    responseObserver = lrsResponseObserverCaptor.getValue();
    // Simulate a race condition where the task has just started when its cancelled
    return
            fakeClock.getStopwatchSupplier());
    // Will be on the second retry (20s) of backoff sequence 2.
        .setLoadReportingInterval(Durations.fromSeconds(10L)).build());
    inOrder.verify(backoffPolicy1).nextBackoffNanos();
                      public void cancelled(Context context) {
    assertThat(localityStats1.getLoadMetricStatsList()).isEmpty();
  private LoadReportingServiceGrpc.LoadReportingServiceImplBase mockLoadReportingService;

    UpstreamLocalityStats localityStats1 =
  @Test
import io.grpc.inprocess.InProcessServerBuilder;
        }
        Iterables.getOnlyElement(lrsRequestObservers);

    assertThat(localityStats2.getLocality().getZone()).isEqualTo("zone2");
    assertThat(localityStats.getLoadMetricStatsList()).isEmpty();
  @Mock
    // Then time for retry
    assertThat(clusterStats.getTotalDroppedRequests()).isEqualTo(0L);
    assertThat(Iterables.getOnlyElement(clusterStats.getDroppedRequestsList()).getDroppedCount())
    assertThat(loadMetricStats.getNumRequestsFinishedWithMetric()).isEqualTo(3L);
    assertThat(clusterStats.getDroppedRequestsCount()).isEqualTo(0L);
        .thenReturn(TimeUnit.SECONDS.toNanos(1L), TimeUnit.SECONDS.toNanos(10L));
    fakeClock.forwardTime(10L, TimeUnit.SECONDS);
 *
    responseObserver.onCompleted();
    assertThat(loadMetricStats.getMetricName()).isEqualTo("named1");
import io.grpc.inprocess.InProcessChannelBuilder;
    }

    assertThat(clusterStats.getTotalDroppedRequests()).isEqualTo(0L);
import io.envoyproxy.envoy.service.load_stats.v3.LoadStatsRequest;
    fakeClock.forwardNanos(1);
import org.mockito.ArgumentCaptor;
import org.junit.After;
    inOrder.verify(mockLoadReportingService).streamLoadStats(lrsResponseObserverCaptor.capture());
    ClusterLocalityStats localityStats2 =
    responseObserver.onNext(LoadStatsResponse.newBuilder().addClusters(CLUSTER1)
    assertEquals(1, fakeClock.numPendingTasks(LOAD_REPORTING_TASK_FILTER));
    assertThat(requestCaptor.getValue().getClusterStatsCount()).isEqualTo(0);
    ClusterStats clusterStats = Iterables.getOnlyElement(request.getClusterStatsList());
      });
        .setLoadReportingInterval(Durations.fromSeconds(20L)).build());
        .setLoadReportingInterval(Durations.fromNanos(10L)).build());
        .isEqualTo(1L + 10L + 2L + 20L);
    request = requestCaptor.getValue();
                    mock(StreamObserver.class);
    assertThat(localityStats.getLocality().getSubZone()).isEqualTo("subZone2");
    verify(requestObserver, times(6)).onNext(requestCaptor.capture());
        Iterables.getOnlyElement(clusterStats.getUpstreamLocalityStatsList());
    assertThat(localityStats.getLocality().getZone()).isEqualTo("zone1");
    assertThat(request.getClusterStatsCount()).isEqualTo(2);
    StreamObserver<LoadStatsRequest> requestObserver =
    assertThat(localityStats.getTotalSuccessfulRequests()).isEqualTo(0L);
        localityStats.getLoadMetricStatsList());
      @Override
    verifyNoMoreInteractions(requestObserver);
    responseObserver = lrsResponseObserverCaptor.getValue();
import org.mockito.junit.MockitoRule;
  @Captor
        loadStatsManager.getClusterLocalityStats(CLUSTER2, EDS_SERVICE_NAME2, LOCALITY2);
    fakeClock.forwardTime(10L, TimeUnit.SECONDS);
import io.envoyproxy.envoy.service.load_stats.v3.LoadStatsResponse;
    assertThat(localityStats.getTotalErrorRequests()).isEqualTo(0L);
                    }, MoreExecutors.directExecutor());
    fakeClock.forwardNanos(TimeUnit.SECONDS.toNanos(10) - 1);
    // Load reporting task is scheduled
    // Then breaks the RPC
  private static final String EDS_SERVICE_NAME1 = "backend-service-foo.googleapis.com";
public class LoadReportClientTest {
        localityStats.getLoadMetricStatsList());
        lrsClient.stopLoadReporting();
    // First balancer RPC
    StreamObserver<LoadStatsRequest> requestObserver = lrsRequestObservers.poll();
    // Will reset the retry sequence retry after a delay. We want to always delay, to restrict any
                  final StreamObserver<LoadStatsResponse> responseObserver) {

    assertEquals(0, fakeClock.numPendingTasks(LRS_RPC_RETRY_TASK_FILTER));

  public final MockitoRule mocks = MockitoJUnit.rule();
    responseObserver.onNext(LoadStatsResponse.newBuilder().addClusters(CLUSTER1)
      new FakeClock.TaskFilter() {
  @Rule
    // Management server asks loads for a cluster that client has no load data.
import com.google.common.util.concurrent.MoreExecutors;
import static org.mockito.Mockito.times;
    localityStats1.recordBackendLoadMetricStats(ImmutableMap.of("named1", 3.14159));
 * Licensed under the Apache License, Version 2.0 (the "License");
    assertThat(localityStats.getTotalRequestsInProgress()).isEqualTo(31L);
    verify(backoffPolicy1, times(2)).nextBackoffNanos();
        .setLoadReportingInterval(Durations.fromSeconds(10L)).build());
    // Load reports for cluster1 is no longer wanted.

import io.grpc.testing.GrpcCleanupRule;
        localityStats2.getLoadMetricStatsList());
    assertThat(clusterStats.getClusterName()).isEqualTo(CLUSTER2);
    verify(requestObserver, times(3)).onNext(requestCaptor.capture());
import org.junit.runner.RunWith;
    assertThat(localityStats.getLocality().getSubZone()).isEqualTo("subZone1");
    assertThat(Iterables.getOnlyElement(clusterStats2.getDroppedRequestsList()).getDroppedCount())
    ClusterStats clusterStats2 = findClusterStats(request.getClusterStatsList(), CLUSTER2);
import io.grpc.internal.FakeClock;
  }
    assertThat(localityStats2.getTotalSuccessfulRequests()).isEqualTo(1L);
import org.junit.Rule;
      dropStats2.recordDroppedRequest("throttle");
    assertThat(Durations.toSeconds(clusterStats.getLoadReportInterval())).isEqualTo(10L);
  private BackoffPolicy backoffPolicy1;
    clusterStats = Iterables.getOnlyElement(request.getClusterStatsList());
    inOrder.verify(mockLoadReportingService).streamLoadStats(lrsResponseObserverCaptor.capture());
    // Management server asks to report loads for all clusters.
    assertThat(localityStats2.getTotalRequestsInProgress()).isEqualTo(45L - 1L);
package io.grpc.xds;
    assertEquals(1, fakeClock.numPendingTasks(LRS_RPC_RETRY_TASK_FILTER));
    scheduledTask.command.run();
      public void run() {
            new LoadReportingServiceGrpc.LoadReportingServiceImplBase() {
    localityStats2.recordBackendLoadMetricStats(ImmutableMap.of("named2", 1.414));
    cleanupRule.register(InProcessServerBuilder.forName("fakeLoadReportingServer").directExecutor()
  public final GrpcCleanupRule cleanupRule = new GrpcCleanupRule();
    StreamObserver<LoadStatsResponse> responseObserver = lrsResponseObserverCaptor.getValue();
    // Close RPC stream.
    assertEquals(0, fakeClock.numPendingTasks(LOAD_REPORTING_TASK_FILTER));
import io.grpc.xds.client.LoadStatsManager2.ClusterLocalityStats;
    StreamObserver<LoadStatsResponse> responseObserver = lrsResponseObserverCaptor.getValue();
  private static final String CLUSTER2 = "cluster-bar.googleapis.com";
 * Copyright 2019 The gRPC Authors
    requestObserver = lrsRequestObservers.poll();
    assertThat(clusterStats.getClusterName()).isEqualTo(CLUSTER1);
    when(backoffPolicyProvider.get()).thenReturn(backoffPolicy1, backoffPolicy2);
      new LoadStatsManager2(fakeClock.getStopwatchSupplier());
        .isEqualTo(52L);
    assertThat(Durations.toSeconds(clusterStats.getLoadReportInterval())).isEqualTo(20L);
    responseObserver = lrsResponseObserverCaptor.getValue();

        .setLoadReportingInterval(Durations.fromSeconds(20L)).build());
    });
    assertThat(localityStats1.getLocality().getRegion()).isEqualTo("region1");
import static org.mockito.Mockito.verifyNoMoreInteractions;
    FakeClock.ScheduledTask scheduledTask =
    // Fast-forward to a moment before the retry of backoff sequence 2 (2s)
    assertEquals(0, fakeClock.numPendingTasks(LRS_RPC_RETRY_TASK_FILTER));
    assertThat(Durations.toSeconds(clusterStats.getLoadReportInterval())).isEqualTo(10L);
  // bootstrap node identifier
    syncContext.execute(new Runnable() {

    assertEquals(0, fakeClock.numPendingTasks(LOAD_REPORTING_TASK_FILTER));
    // Balancer closes it immediately (erroneously)
    assertThat(localityStats2.getLoadMetricStatsCount()).isEqualTo(1);
import org.junit.Test;
 *
  private static LoadStatsRequest buildInitialRequest() {

  @Captor
  }
    verify(requestObserver).onNext(eq(buildInitialRequest()));
    // Wrapping up
    assertThat(localityStats.getTotalRequestsInProgress()).isEqualTo(31L);

  public void raceBetweenStopAndLoadReporting() {
  @Before
    assertThat(localityStats.getTotalErrorRequests()).isEqualTo(0L);
    // Then time for retry
        .isEqualTo(10L + 10L + 20L + 20L);
    assertThat(Iterables.getOnlyElement(clusterStats2.getDroppedRequestsList()).getCategory())
    assertThat(loadMetricStats.getMetricName()).isEqualTo("named1");
import org.mockito.Captor;
    UpstreamLocalityStats localityStats =
    assertEquals(0, fakeClock.numPendingTasks(LRS_RPC_RETRY_TASK_FILTER));

import static org.junit.Assert.assertEquals;
  public void tearDown() {
    assertThat(localityStats.getLocality().getSubZone()).isEqualTo("subZone1");
  @Captor
    return null;
      }
    assertThat(clusterStats.getClusterServiceName()).isEqualTo(EDS_SERVICE_NAME1);
    assertThat(loadMetricStats.getTotalMetricValue()).isEqualTo(3.14159 + 1.618 - 2.718);
    assertThat(clusterStats.getDroppedRequestsCount()).isEqualTo(0L);
    assertThat(localityStats2.getLocality().getSubZone()).isEqualTo("subZone2");
    for (int i = 0; i < 45; i++) {
    inOrder.verify(mockLoadReportingService).streamLoadStats(lrsResponseObserverCaptor.capture());
    verify(requestObserver, times(5)).onNext(requestCaptor.capture());
import io.grpc.stub.StreamObserver;
    localityStats = Iterables.getOnlyElement(clusterStats.getUpstreamLocalityStatsList());
    fakeClock.forwardTime(10L, TimeUnit.SECONDS);
    StreamObserver<LoadStatsResponse> responseObserver = lrsResponseObserverCaptor.getValue();
    StreamObserver<LoadStatsRequest> requestObserver = lrsRequestObservers.poll();
    inOrder.verify(backoffPolicyProvider).get();

    assertThat(Durations.toSeconds(clusterStats2.getLoadReportInterval()))
    fakeClock.forwardTime(10, TimeUnit.SECONDS);
    // Fail the retry after spending 4ns
    // Management server updates the interval of sending load reports, while still asking for
        ));
 * Unit tests for {@link LoadReportClient}.
    assertThat(clusterStats.getClusterName()).isEqualTo(CLUSTER2);
import org.mockito.Mock;
    assertEquals(1, scheduledTask.getDelay(TimeUnit.SECONDS));
    assertThat(localityStats.getLocality().getRegion()).isEqualTo("region2");
                                Value.newBuilder().setStringValue("default").build())))
    assertThat(lrsRequestObservers).hasSize(1);
    responseObserver = lrsResponseObserverCaptor.getValue();
    localityStats1.recordBackendLoadMetricStats(ImmutableMap.of("named1", 1.618));
    fakeClock.forwardNanos(1);

    responseObserver.onError(Status.UNAVAILABLE.asException());
        Iterables.getOnlyElement(lrsRequestObservers);
    fakeClock.forwardTime(10L, TimeUnit.SECONDS);
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
        .addService(mockLoadReportingService).build().start());

    assertThat(clusterStats.getClusterName()).isEqualTo(CLUSTER1);
    responseObserver.onNext(LoadStatsResponse.newBuilder().addClusters("unknown.googleapis.com")
    assertThat(Iterables.getOnlyElement(clusterStats.getDroppedRequestsList()).getCategory())
            .setNode(
    request = requestCaptor.getValue();
    assertThat(Iterables.getOnlyElement(clusterStats.getDroppedRequestsList()).getCategory())
    }
      new ArrayDeque<>();
    assertThat(localityStats.getTotalErrorRequests()).isEqualTo(0L);
    syncContext.execute(new Runnable() {
        @Override
    assertThat(clusterStats.getClusterServiceName()).isEqualTo(EDS_SERVICE_NAME1);
    verifyNoMoreInteractions(requestObserver);
    assertEquals(1, fakeClock.numPendingTasks(LRS_RPC_RETRY_TASK_FILTER));
    verifyNoMoreInteractions(requestObserver);
        loadStatsManager.getClusterLocalityStats(CLUSTER1, EDS_SERVICE_NAME1, LOCALITY1);
  public void raceBetweenLoadReportingAndLrsStreamClosure() {

      new FakeClock.TaskFilter() {
    responseObserver.onNext(LoadStatsResponse.newBuilder().setSendAllClusters(true)
    assertThat(clusterStats.getTotalDroppedRequests()).isEqualTo(52L);
    when(backoffPolicy2.nextBackoffNanos())
import org.mockito.InOrder;

import io.grpc.xds.client.Locality;
    assertThat(localityStats.getTotalIssuedRequests()).isEqualTo(0L);
  private void addFakeStatsData() {
  public void setUp() throws Exception {
  public void periodicLoadReporting() {
                      }
  }
    assertThat(localityStats.getLoadMetricStatsList()).isEmpty();
    verify(requestObserver, times(2)).onNext(requestCaptor.capture());
 * You may obtain a copy of the License at
    inOrder.verify(backoffPolicy2).nextBackoffNanos();
        @Override

  }

    // No report sent. No new task scheduled
    assertThat(lrsRequestObservers).hasSize(1);
    assertThat(clusterStats.getClusterName()).isEqualTo(CLUSTER1);
    assertThat(localityStats2.getLocality().getRegion()).isEqualTo("region2");
  private static final Locality LOCALITY2 = Locality.create("region2", "zone2", "subZone2");
                return requestObserver;
    assertThat(clusterStats.getClusterServiceName()).isEqualTo(EDS_SERVICE_NAME2);
  @Rule
import static com.google.common.truth.Truth.assertThat;
    // Will continue the backoff sequence 1 (10s)
    assertEquals(1983, scheduledTask.getDelay(TimeUnit.NANOSECONDS));
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertThat(lrsRequestObservers).hasSize(1);
    responseObserver.onError(Status.UNAVAILABLE.asException());
    fakeClock.forwardTime(20L, TimeUnit.SECONDS);
    assertThat(localityStats2.getTotalIssuedRequests()).isEqualTo(45L);
    inOrder.verify(mockLoadReportingService).streamLoadStats(lrsResponseObserverCaptor.capture());
    verify(requestObserver).onNext(eq(buildInitialRequest()));

import io.envoyproxy.envoy.config.endpoint.v3.UpstreamLocalityStats;
    assertThat(clusterStats1.getDroppedRequestsCount()).isEqualTo(0L);
import static org.mockito.ArgumentMatchers.eq;
    assertThat(localityStats1.getTotalSuccessfulRequests()).isEqualTo(0L);
        .isEqualTo("lb");
    inOrder.verify(backoffPolicy2).nextBackoffNanos();
    StreamObserver<LoadStatsResponse> responseObserver = lrsResponseObserverCaptor.getValue();
    stopLoadReportingInSyncContext();
    ClusterLocalityStats localityStats1 =
    StreamObserver<LoadStatsResponse> responseObserver = lrsResponseObserverCaptor.getValue();
    // First balancer RPC

    EndpointLoadMetricStats loadMetricStats2 = Iterables.getOnlyElement(
import io.envoyproxy.envoy.service.load_stats.v3.LoadReportingServiceGrpc;

        .setLoadReportingInterval(Durations.fromNanos(5L)).build());
    request = requestCaptor.getValue();
  @After
              .contains("LoadReportingTask");
  }

  private static final FakeClock.TaskFilter LOAD_REPORTING_TASK_FILTER =
      new Thread.UncaughtExceptionHandler() {
    }
            fakeClock.getScheduledExecutorService(),
    fakeClock.forwardNanos(TimeUnit.SECONDS.toNanos(1) - 1);
    fakeClock.forwardTime(20L, TimeUnit.SECONDS);
                    .addClientFeatures("envoy.lrs.supports_send_all_clusters")
    assertThat(loadMetricStats2.getMetricName()).isEqualTo("named2");
            loadStatsManager,
        LoadStatsRequest.newBuilder()
    }
    assertThat(clusterStats.getClusterName()).isEqualTo(CLUSTER1);
  private BackoffPolicy.Provider backoffPolicyProvider;
    assertThat(localityStats2.getTotalErrorRequests()).isEqualTo(0L);
    });
    // Will start backoff sequence 1 (1s)
}
import io.grpc.Status;
      };
  private static final FakeClock.TaskFilter LRS_RPC_RETRY_TASK_FILTER =
    for (int i = 0; i < 52; i++) {

        public boolean shouldAccept(Runnable command) {
    stopLoadReportingInSyncContext();
    assertThat(localityStats.getTotalRequestsInProgress()).isEqualTo(44L);
    FakeClock.ScheduledTask scheduledTask =
    EndpointLoadMetricStats loadMetricStats = Iterables.getOnlyElement(
        return stats;
    for (ClusterStats stats : clusterStatsList) {
    // Load reporting back to normal.

    verify(requestObserver, times(4)).onNext(requestCaptor.capture());
import static org.mockito.Mockito.mock;
    for (int i = 0; i < 31; i++) {
    verify(requestObserver).onNext(eq(buildInitialRequest()));
import io.grpc.xds.client.LoadStatsManager2.ClusterDropStats;
    assertThat(clusterStats.getTotalDroppedRequests()).isEqualTo(0L);
      if (stats.getClusterName().equals(clusterName)) {
    for (int i = 0; i < 23; i++) {
        Iterables.getOnlyElement(fakeClock.getPendingTasks(LRS_RPC_RETRY_TASK_FILTER));
        .isEqualTo("throttle");
        Iterables.getOnlyElement(lrsRequestObservers);
    assertThat(clusterStats1.getTotalDroppedRequests()).isEqualTo(0L);
    assertThat(scheduledTask.isCancelled()).isTrue();
    verify(requestObserver).onNext(eq(buildInitialRequest()));
    assertThat(localityStats.getLocality().getSubZone()).isEqualTo("subZone1");
import io.grpc.xds.client.LoadStatsManager2;
    responseObserver.onNext(LoadStatsResponse.newBuilder().addClusters(CLUSTER1)
    responseObserver.onNext(LoadStatsResponse.newBuilder().addClusters(CLUSTER1)

import io.grpc.internal.BackoffPolicy;
    verify(requestObserver).onError(errorCaptor.capture());
import io.grpc.xds.client.EnvoyProtoData;
    verify(requestObserver).onNext(eq(buildInitialRequest()));
        public void uncaughtException(Thread t, Throwable e) {
  @Mock
                        Struct.newBuilder()
    assertThat(clusterStats.getDroppedRequestsCount()).isEqualTo(0L);
import com.google.protobuf.util.Durations;
                    .setId("LRS test")
    assertThat(localityStats.getLocality().getRegion()).isEqualTo("region1");
      localityStats2.recordCallStarted();
            syncContext,
                                "TRAFFICDIRECTOR_NETWORK_HOSTNAME",
    assertThat(localityStats.getTotalRequestsInProgress()).isEqualTo(31L);
 * you may not use this file except in compliance with the License.
    assertThat(Durations.toSeconds(clusterStats.getLoadReportInterval())).isEqualTo(10L);
    localityStats = Iterables.getOnlyElement(clusterStats.getUpstreamLocalityStatsList());
            }

    ClusterStats clusterStats = Iterables.getOnlyElement(request.getClusterStatsList());
    when(backoffPolicy1.nextBackoffNanos())
    responseObserver.onCompleted();
    assertThat(localityStats.getTotalIssuedRequests()).isEqualTo(0L);
              public StreamObserver<LoadStatsRequest> streamLoadStats(
    responseObserver.onNext(LoadStatsResponse.newBuilder().addClusters(CLUSTER2)
import java.util.List;
    assertThat(localityStats1.getTotalIssuedRequests()).isEqualTo(0L);
        .setLoadReportingInterval(Durations.fromSeconds(20L)).build());
import io.envoyproxy.envoy.config.endpoint.v3.EndpointLoadMetricStats;
    inOrder.verify(backoffPolicyProvider).get();
import io.grpc.xds.client.LoadReportClient;
import java.util.concurrent.TimeUnit;
    assertThat(localityStats.getLoadMetricStatsList()).isEmpty();
  private static final String CLUSTER1 = "cluster-foo.googleapis.com";
import static org.mockito.AdditionalAnswers.delegatesTo;
  private static final EnvoyProtoData.Node NODE =
    assertThat(lrsRequestObservers).hasSize(1);
    assertThat(localityStats.getTotalErrorRequests()).isEqualTo(0L);
              }
  private BackoffPolicy backoffPolicy2;
    verifyNoMoreInteractions(requestObserver);
        .setLoadReportingInterval(Durations.fromNanos(1983L)).build());
        Iterables.getOnlyElement(clusterStats2.getUpstreamLocalityStatsList());
      localityStats1.recordCallStarted();
  }
    assertThat(localityStats.getLoadMetricStatsList()).isEmpty();

    LoadStatsRequest request = requestCaptor.getValue();

          .build();

    assertThat(localityStats.getTotalRequestsInProgress()).isEqualTo(44L);

    InOrder inOrder = inOrder(mockLoadReportingService, backoffPolicyProvider, backoffPolicy1,
import static org.mockito.Mockito.when;
