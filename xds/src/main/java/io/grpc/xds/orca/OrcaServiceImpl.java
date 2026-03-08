import io.grpc.services.MetricReport;
    final long reportIntervalNanos;
        new Thread.UncaughtExceptionHandler() {
  public static BindableService createService(ScheduledExecutorService timeService,

   */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import java.util.logging.Logger;
    public void run() {
      this.responseObserver = (ServerCallStreamObserver<OrcaLoadReport>) responseObserver;
            }
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
    this.minReportIntervalNanos = minInterval > 0 ? timeUnit.toNanos(minInterval)
   * Empty or invalid (non-positive) minInterval config in will be treated to this default value.
  private final class RealOrcaServiceImpl extends OpenRcaServiceGrpc.OpenRcaServiceImplBase {
                                       MetricRecorder metricRecorder) {

 * See the License for the specific language governing permissions and
    public void streamCoreMetrics(
  private final RealOrcaServiceImpl delegate = new RealOrcaServiceImpl();
import io.grpc.stub.ServerCallStreamObserver;
          @Override
 *
      clientCount.getAndIncrement();

      if (periodicReportTimer != null && periodicReportTimer.isPending()) {
import java.util.concurrent.TimeUnit;
  private OrcaServiceImpl(long minInterval, TimeUnit timeUnit, ScheduledExecutorService timeService,
import com.github.xds.data.orca.v3.OrcaLoadReport;
 * You may obtain a copy of the License at
        : DEFAULT_MIN_REPORT_INTERVAL_NANOS;


import java.util.concurrent.atomic.AtomicInteger;
    @Override
  }
    @Override
        });
import com.github.xds.service.orca.v3.OpenRcaServiceGrpc;
 * you may not use this file except in compliance with the License.
        .putAllUtilization(internalReport.getUtilizationMetrics())
  private static final Logger logger = Logger.getLogger(OrcaServiceImpl.class.getName());
 */
 * Copyright 2022 The gRPC Authors
  public ServerServiceDefinition bindService() {
import io.grpc.SynchronizationContext;
        public void run() {
    }
            @Override
      responseObserver.onNext(report);
   *        request is invalid (non-positive) or below this value, they will be treated
    SynchronizationContext.ScheduledHandle periodicReportTimer;
   * Constructs a service to report server metrics. Config the report interval lower bound, the
    final ServerCallStreamObserver<OrcaLoadReport> responseObserver;
package io.grpc.xds.orca;
import io.grpc.ExperimentalApi;
 * Implements a {@link BindableService} that generates Out-Of-Band server metrics.
/*
        .setEps(internalReport.getEps())
        @Override
    this.timeService = checkNotNull(timeService, "timeService");
  /**
 * distributed under the License is distributed on an "AS IS" BASIS,
        .setMemUtilization(internalReport.getMemoryUtilization())


import io.grpc.ServerServiceDefinition;
      });
    final SynchronizationContext syncContext = new SynchronizationContext(
              }
  public static final long DEFAULT_MIN_REPORT_INTERVAL_NANOS = TimeUnit.SECONDS.toNanos(30);
    OrcaClient(OrcaLoadReportRequest request, StreamObserver<OrcaLoadReport> responseObserver) {
import com.google.common.annotations.VisibleForTesting;
                                              MetricRecorder metricsRecorder,
          syncContext.execute(new Runnable() {
 *

            public void run() {

public final class OrcaServiceImpl implements BindableService {
  private final long minReportIntervalNanos;
 * Unless required by applicable law or agreed to in writing, software
 */
  private MetricRecorder metricRecorder;
      OrcaClient client = new OrcaClient(request, responseObserver);
    this.metricRecorder = checkNotNull(orcaMetrics, "orcaMetrics");
                         MetricRecorder orcaMetrics) {
 *
import io.grpc.stub.StreamObserver;
  /**
      this.responseObserver.setOnCancelHandler(new Runnable() {

        .setApplicationUtilization(internalReport.getApplicationUtilization())
    return new OrcaServiceImpl(DEFAULT_MIN_REPORT_INTERVAL_NANOS, TimeUnit.NANOSECONDS,
              if (periodicReportTimer != null) {
   */
 *     http://www.apache.org/licenses/LICENSE-2.0

import io.grpc.services.InternalMetricRecorder;
/**

      OrcaLoadReport report = generateMetricsReport();
  private final class OrcaClient implements Runnable {
        .setRpsFractional(internalReport.getQps())
 * Register the returned service to the server, then a client can request for periodic load reports.
            logger.log(Level.SEVERE, "Exception!" + e);
    }
          });
      client.run();
              clientCount.getAndDecrement();
                periodicReportTimer.cancel();
        }

  public static BindableService createService(ScheduledExecutorService timeService,
  private OrcaLoadReport generateMetricsReport() {
import io.grpc.services.MetricRecorder;
    return new OrcaServiceImpl(minInterval, timeUnit, timeService,  metricsRecorder);
  }
        return;
   *
                                              long minInterval, TimeUnit timeUnit) {
      }
  }
        timeService, metricRecorder);
        .build();
   * @param minInterval configures the minimum metrics reporting interval for the
  final AtomicInteger clientCount = new AtomicInteger(0);
}
  }
  }
   *        service. Bad configuration (non-positive) will be overridden to service default (30s).
import java.util.logging.Level;

   *        as this value.
    }
import io.grpc.BindableService;
          public void uncaughtException(Thread t, Throwable e) {
   *        Minimum metrics reporting interval means, if the setting in the client's
import com.google.protobuf.util.Durations;
import java.util.concurrent.ScheduledExecutorService;
    return delegate.bindService();
      this.reportIntervalNanos = Math.max(Durations.toNanos(
  @Override
 * limitations under the License.
          checkNotNull(request).getReportInterval()), minReportIntervalNanos);
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/9006")
        OrcaLoadReportRequest request, StreamObserver<OrcaLoadReport> responseObserver) {

  }
          }
      periodicReportTimer = syncContext.schedule(OrcaClient.this, reportIntervalNanos,
import com.github.xds.service.orca.v3.OrcaLoadReportRequest;
  private final ScheduledExecutorService timeService;
    return OrcaLoadReport.newBuilder().setCpuUtilization(internalReport.getCpuUtilization())
   * executor to run the timer, and a {@link MetricRecorder} that contains metrics data.
  @VisibleForTesting
        InternalMetricRecorder.getMetricReport(metricRecorder);
          TimeUnit.NANOSECONDS, timeService);
    MetricReport internalReport =
import static com.google.common.base.Preconditions.checkNotNull;
