
    call.halfClose();
    defaultTestService.clearApplicationUtilizationMetric();
        .setReportInterval(Duration.newBuilder().setSeconds(0).setNanos(500).build()).build());
        } catch (Exception ex) {
        OpenRcaServiceGrpc.getStreamCoreMetricsMethod(), CallOptions.DEFAULT);
  private MetricRecorder defaultTestService;
import io.grpc.Server;
    assertThat(fakeClock.forwardTime(1, TimeUnit.SECONDS)).isEqualTo(0);
            .addService(orcaService)
    verify(listener).onMessage(eq(expect));
            .build()
    verify(listener).onMessage(eq(expect));
package io.grpc.xds.orca;
    defaultTestService.putUtilizationMetric("omg", 1.00);
    defaultTestService.removeUtilizationMetric("util");
    assertThat(reports.next()).isEqualTo(goldenReport);
    assertThat(fakeClock.forwardTime(1, TimeUnit.SECONDS)).isEqualTo(0);
    assertThat(fakeClock.getPendingTasks().size()).isEqualTo(1);
    goldenReport = OrcaLoadReport.newBuilder()
    defaultTestService.setQpsMetric(1239.01);
    assertThat(((OrcaServiceImpl)orcaServiceImpl).clientCount.get()).isEqualTo(1);
 * Unless required by applicable law or agreed to in writing, software

}
    defaultTestService.setEpsMetric(-0.001);
 *
  }

    defaultTestService.putUtilizationMetric("buffer", 0.2);

    assertThat(fakeClock.getPendingTasks().size()).isEqualTo(2);
    OrcaLoadReport expect = OrcaLoadReport.newBuilder().putUtilization("buffer", 0.2)
    ClientCall<OrcaLoadReportRequest, OrcaLoadReport> call = channel.newCall(
import io.grpc.testing.GrpcCleanupRule;
    verify(listener).onMessage(eq(expect));
  public void testRequestIntervalLess() {
    assertThat(((OrcaServiceImpl)orcaServiceImpl).clientCount.get()).isEqualTo(0);
import java.util.Random;
    OrcaLoadReport expect = OrcaLoadReport.newBuilder().putUtilization("omg", 1.00).build();
  private Server oobServer;
import io.grpc.CallOptions;
import static com.google.common.truth.Truth.assertThat;
    ArgumentCaptor<Status> callCloseCaptor = ArgumentCaptor.forClass(Status.class);
    ClientCall<OrcaLoadReportRequest, OrcaLoadReport> call = channel.newCall(
    startServerAndGetChannel(OrcaServiceImpl.createService(
    assertThat(fakeClock.forwardTime(1, TimeUnit.SECONDS)).isEqualTo(1);
  private final FakeClock fakeClock = new FakeClock();
    goldenReport = OrcaLoadReport.newBuilder()
    assertThat(((OrcaServiceImpl)orcaServiceImpl).clientCount.get()).isEqualTo(2);
    defaultTestService.setQpsMetric(1.9);
      public void run() {
        .setApplicationUtilization(0.314159).setRpsFractional(1.9).setEps(0.2233).build();
    defaultTestService.setApplicationUtilizationMetric(goldenReport.getApplicationUtilization());
    defaultTestService = MetricRecorder.newInstance();
    call.halfClose();
  public void testRequestIntervalGreater() {
    call.request(1);
    defaultTestService.putUtilizationMetric("buffer", 0.2);
    assertThat(fakeClock.forwardTime(1, TimeUnit.SECONDS)).isEqualTo(0);
    call.request(1);
    call2.request(1);
    reset(listener);
    defaultTestService.clearMemoryUtilizationMetric();
    defaultTestService.clearEpsMetric();
        defaultTestService, 1, TimeUnit.SECONDS);
    assertThat(fakeClock.forwardTime(10, TimeUnit.SECONDS)).isEqualTo(0);
    defaultTestService.setMemoryUtilizationMetric(1.001);
    defaultTestService.setMemoryUtilizationMetric(0.4);
  public void testReportingLifeCycle_serverShutdown() {
    defaultTestService.clearQpsMetric();
        InProcessServerBuilder.forName("orca-service-test")
  @Mock
public class OrcaServiceImplTest {
    defaultTestService.setAllUtilizationMetrics(firstUtilization);
        OpenRcaServiceGrpc.getStreamCoreMetricsMethod(), CallOptions.DEFAULT);
  private BindableService orcaServiceImpl;
    call.request(1);
    OrcaLoadReport expect = OrcaLoadReport.newBuilder().putUtilization("buffer", 0.2).build();
        .setMemUtilization(0.4)
    defaultTestService.removeUtilizationMetric("buffer0");
 * limitations under the License.
    call.request(1);
import org.junit.Test;

  @Test
  }
    assertThat(reports.next()).isEqualTo(goldenReport);
    verifyNoInteractions(listener);
  ClientCall.Listener<OrcaLoadReport> listener;
        .setApplicationUtilization(random.nextDouble() * 10)
    Iterator<OrcaLoadReport> reports = OpenRcaServiceGrpc.newBlockingStub(channel)
        OpenRcaServiceGrpc.getStreamCoreMetricsMethod(), CallOptions.DEFAULT);
import io.grpc.inprocess.InProcessServerBuilder;
    assertThat(((OrcaServiceImpl)orcaServiceImpl).clientCount.get()).isEqualTo(0);
 */
  public void setup() throws Exception {
import java.util.concurrent.TimeUnit;
    assertThat(fakeClock.forwardTime(9, TimeUnit.SECONDS)).isEqualTo(1);
        defaultTestService.setMemoryUtilizationMetric(0.4);
        .setRpsFractional(1239.01)
    reset(listener);
        .setCpuUtilization(random.nextDouble() * 10)
    call.sendMessage(OrcaLoadReportRequest.newBuilder()
    Iterator<OrcaLoadReport> reports = OpenRcaServiceGrpc.newBlockingStub(channel)
    assertThat(((OrcaServiceImpl)orcaServiceImpl).clientCount.get()).isEqualTo(1);
 * You may obtain a copy of the License at
        .build();
    call.request(1);
        }
          throw new AssertionError(ex);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

  @Test
    call.start(listener, new Metadata());
        .putAllUtilization(firstUtilization)
        .setMemUtilization(random.nextDouble())
        OpenRcaServiceGrpc.getStreamCoreMetricsMethod(), CallOptions.DEFAULT);
    assertThat(fakeClock.getPendingTasks().size()).isEqualTo(1);
    verify(listener).onMessage(eq(expect));
    assertThat(callCloseCaptor.getValue().getCode()).isEqualTo(Status.Code.UNAVAILABLE);
 * you may not use this file except in compliance with the License.
 * See the License for the specific language governing permissions and
    call.request(1);
    defaultTestService.putUtilizationMetric("buffer", 0.2);
    defaultTestService.setMemoryUtilizationMetric(goldenReport.getMemUtilization());
    OrcaLoadReport expect = OrcaLoadReport.newBuilder().putUtilization("buffer", 0.2).build();
    new Thread(new Runnable() {
  @Rule
    call2.sendMessage(OrcaLoadReportRequest.newBuilder().build());
        .streamCoreMetrics(OrcaLoadReportRequest.newBuilder().build());
    defaultTestService.setApplicationUtilizationMetric(0.314159);
import io.grpc.services.MetricRecorder;
import com.google.common.collect.ImmutableMap;
import io.grpc.ManagedChannel;
    verify(listener, never()).onClose(any(), any());
    verify(listener).onMessage(eq(expect));
    channel.shutdownNow();
    defaultTestService.setCpuUtilizationMetric(goldenReport.getCpuUtilization());
        .build();
    expect = OrcaLoadReport.newBuilder().putUtilization("buffer", 0.2).build();
  public void testMultipleClients() {
 *     http://www.apache.org/licenses/LICENSE-2.0
            .directExecutor().build());
import static org.mockito.Mockito.verifyNoInteractions;
    defaultTestService.setAllUtilizationMetrics(firstUtilization);

          barrier.await();
    oobServer.shutdownNow();
    defaultTestService.removeUtilizationMetric("buffer0");
    call.halfClose();
import java.util.concurrent.CyclicBarrier;
    call2.halfClose();
    assertThat(callCloseCaptor.getValue().getCode()).isEqualTo(Status.Code.UNAVAILABLE);
  @Test
    defaultTestService.clearCpuUtilizationMetric();
 *
    assertThat(fakeClock.forwardTime(500, TimeUnit.NANOSECONDS)).isEqualTo(0);
  private final Random random = new Random();
  }
        } catch (Exception ex) {
    defaultTestService.removeUtilizationMetric("queue-not-exist");
    defaultTestService = MetricRecorder.newInstance();
  @Test
import io.grpc.Metadata;
import org.mockito.Mock;
        .setReportInterval(Duration.newBuilder().setSeconds(10).build()).build());
    assertThat(reports.next()).isEqualTo(goldenReport);
        try {
    assertThat(fakeClock.forwardTime(20, TimeUnit.SECONDS)).isEqualTo(1);
    verify(listener).onMessage(eq(expect));
    call.start(listener, new Metadata());
    defaultTestService.putUtilizationMetric("buffer", 0.2);
  @Before
    ClientCall<OrcaLoadReportRequest, OrcaLoadReport> call = channel.newCall(
/*
 *

    defaultTestService.setMemoryUtilizationMetric(0.5);
import io.grpc.ClientCall;
 * Licensed under the Apache License, Version 2.0 (the "License");
    defaultTestService.setEpsMetric(1.618);
        defaultTestService.removeUtilizationMetric("util");
import com.github.xds.service.orca.v3.OrcaLoadReportRequest;
    call.halfClose();
    defaultTestService.setCpuUtilizationMetric(0.1);
        .putAllUtilization(firstUtilization)
    defaultTestService.removeUtilizationMetric("util-not-exist");
import io.grpc.BindableService;
    call.start(listener, new Metadata());
  private ManagedChannel channel;
        OpenRcaServiceGrpc.getStreamCoreMetricsMethod(), CallOptions.DEFAULT);
        .putUtilization("queue", 1.0)
        .setEps(1.618)
import org.mockito.junit.MockitoRule;
    defaultTestService.putUtilizationMetric("util-out-of-range", -0.001);
  @After
    barrier.await();
          barrier.await();
    verify(listener).onMessage(eq(expect));
 * Copyright 2022 The gRPC Authors
    call.sendMessage(OrcaLoadReportRequest.newBuilder()
    verify(listener).onClose(callCloseCaptor.capture(), any());
import io.grpc.internal.FakeClock;
    }).start();
import org.junit.runners.JUnit4;
  @Test
import static org.mockito.Mockito.verify;
    assertThat(fakeClock.forwardTime(1, TimeUnit.SECONDS)).isEqualTo(1);
        .putAllUtilization(firstUtilization)
    defaultTestService.setQpsMetric(-0.001);
    channel = grpcCleanup.register(
    ArgumentCaptor<Status> callCloseCaptor = ArgumentCaptor.forClass(Status.class);
        defaultTestService.setAllUtilizationMetrics(firstUtilization);
import org.junit.runner.RunWith;
    defaultTestService.clearEpsMetric();
  }
    reset(listener);
  }
import static org.mockito.Mockito.times;
  }
import org.junit.Rule;
  @SuppressWarnings("unchecked")
    verifyNoInteractions(listener);
    defaultTestService.removeUtilizationMetric("buffer0");
    verify(listener).onMessage(eq(expect));
    startServerAndGetChannel(orcaServiceImpl);
import org.mockito.ArgumentCaptor;
  @SuppressWarnings("unchecked")
import io.grpc.Status;
import static org.mockito.Mockito.never;
    call2.start(listener, new Metadata());
import static org.mockito.ArgumentMatchers.eq;
    call.request(1);
    defaultTestService.setApplicationUtilizationMetric(-0.001);
import java.util.Iterator;
    assertThat(reports.next()).isEqualTo(
    verifyNoInteractions(listener);
    channel.shutdownNow();
        OrcaLoadReport.newBuilder().setCpuUtilization(0.1).build());
    defaultTestService.putUtilizationMetric("util-out-of-range", 1.001);
        .streamCoreMetrics(OrcaLoadReportRequest.newBuilder().build());

      @Override
  }
    call.sendMessage(OrcaLoadReportRequest.newBuilder()
        }
        OrcaLoadReport.newBuilder().setCpuUtilization(0.1).build());
    assertThat(fakeClock.getPendingTasks().size()).isEqualTo(0);
import io.grpc.inprocess.InProcessChannelBuilder;

import org.junit.Before;
    assertThat(reports.next()).isEqualTo(goldenReport);
        try {
    defaultTestService.clearApplicationUtilizationMetric();

    call.sendMessage(OrcaLoadReportRequest.newBuilder()
import static org.mockito.ArgumentMatchers.any;
import com.github.xds.data.orca.v3.OrcaLoadReport;
import static org.mockito.Mockito.reset;

  @Rule
    defaultTestService.setCpuUtilizationMetric(-0.001);
    oobServer = grpcCleanup.register(
    ClientCall<OrcaLoadReportRequest, OrcaLoadReport> call2 = channel.newCall(
 * distributed under the License is distributed on an "AS IS" BASIS,
    channel.shutdownNow();
    defaultTestService.setMemoryUtilizationMetric(-0.001);
    ClientCall<OrcaLoadReportRequest, OrcaLoadReport> call = channel.newCall(
        .putUtilization("queue", 1.0)
        .putUtilization("util", 0.1)
        .build();
        InProcessChannelBuilder.forName("orca-service-test")
      }
    assertThat(reports.next()).isEqualTo(
    call.sendMessage(OrcaLoadReportRequest.newBuilder().build());
        .setReportInterval(Duration.newBuilder().setSeconds(0).setNanos(500).build()).build());
    defaultTestService.setEpsMetric(0.2233);
  }
    fakeClock.forwardTime(1, TimeUnit.SECONDS);
import org.mockito.junit.MockitoJUnit;
    verify(listener, times(2)).onClose(callCloseCaptor.capture(), any());
    fakeClock.forwardTime(1, TimeUnit.SECONDS);
  public final MockitoRule mocks = MockitoJUnit.rule();
    assertThat(((OrcaServiceImpl)orcaServiceImpl).clientCount.get()).isEqualTo(0);
  }
    assertThat(reports.next()).isEqualTo(goldenReport);
    call.start(listener, new Metadata());
  @SuppressWarnings("unchecked")
    call.request(1);

  private void startServerAndGetChannel(BindableService orcaService) throws Exception {
import org.junit.After;
    defaultTestService.putUtilizationMetric("queue", 1.0);
@RunWith(JUnit4.class)
            .start());
  @Test
    barrier.await();
        .setReportInterval(Duration.newBuilder().setSeconds(10).build()).build());
          throw new AssertionError(ex);
    CyclicBarrier barrier = new CyclicBarrier(2);
  public final GrpcCleanupRule grpcCleanup = new GrpcCleanupRule();
    call.start(listener, new Metadata());
    verify(listener).onMessage(eq(expect));

  public void teardown() throws Exception {
    fakeClock.forwardTime(1, TimeUnit.SECONDS);
    call.halfClose();
    orcaServiceImpl = OrcaServiceImpl.createService(fakeClock.getScheduledExecutorService(),
  public void testReportingLifeCycle() {
    fakeClock.forwardTime(1, TimeUnit.SECONDS);

  public void testApis() throws Exception {
            .directExecutor()
  @Test
import com.github.xds.service.orca.v3.OpenRcaServiceGrpc;
    OrcaLoadReport goldenReport = OrcaLoadReport.newBuilder()
        OpenRcaServiceGrpc.getStreamCoreMetricsMethod(), CallOptions.DEFAULT);

    ImmutableMap<String, Double> firstUtilization = ImmutableMap.of("util", 0.1);

import com.google.protobuf.Duration;
    OrcaLoadReport expect = OrcaLoadReport.newBuilder().putUtilization("buffer", 0.2).build();
    oobServer.shutdownNow();
    defaultTestService.clearQpsMetric();
    expect = OrcaLoadReport.newBuilder(expect).setMemUtilization(0.5).build();
  }
        fakeClock.getScheduledExecutorService(), defaultTestService));
    ClientCall<OrcaLoadReportRequest, OrcaLoadReport> call = channel.newCall(
  public void testRequestIntervalDefault() throws Exception {
