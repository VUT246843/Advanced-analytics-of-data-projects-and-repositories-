  }
 * See the License for the specific language governing permissions and
    double mem = callMetricRecorderReport.getMemoryUtilization();
      new OrcaMetricReportingServerInterceptor(null);
          "endpoint-load-metrics-bin",
 */
 * Cost Aggregation (ORCA).
      Metadata.Key.of(
        .setEps(internalReport.getEps())
    CallMetricRecorder callMetricRecorder = InternalCallMetricRecorder.CONTEXT_KEY.get(ctx);
        trailerAttachingCall,
import io.grpc.Status;
    return new OrcaMetricReportingServerInterceptor(metricRecorder);
import io.grpc.ServerCall.Listener;
  OrcaMetricReportingServerInterceptor(@Nullable MetricRecorder metricRecorder) {
                InternalCallMetricRecorder.finalizeAndDump2(finalCallMetricRecorder));
    if (callMetricRecorder == null) {
    }
    double rps = callMetricRecorderReport.getQps();
    return INSTANCE;
    return OrcaLoadReport.newBuilder()


    this.metricRecorder = metricRecorder;
        .putAllNamedMetrics(internalReport.getNamedMetrics());
import io.grpc.protobuf.ProtoUtils;
    Context ctx = Context.current();
    double cpu = callMetricRecorderReport.getCpuUtilization();
    if (isReportValueSet(mem)) {
            OrcaLoadReport.Builder reportBuilder = metricRecorder != null ? fromInternalReport(
  private final MetricRecorder metricRecorder;
      OrcaLoadReport.Builder metricRecorderReportBuilder,
        .setApplicationUtilization(internalReport.getApplicationUtilization())
        .putAllRequestCost(internalReport.getRequestCostMetrics())
        .putAllNamedMetrics(callMetricRecorderReport.getNamedMetrics());
 *
 *

import io.grpc.Metadata;
   */
import io.grpc.services.InternalMetricRecorder;
 * Licensed under the Apache License, Version 2.0 (the "License");
          ProtoUtils.metadataMarshaller(OrcaLoadReport.getDefaultInstance()));
    ServerCall<ReqT, RespT> trailerAttachingCall =
 * A {@link ServerInterceptor} that intercepts a {@link ServerCall} by running server-side RPC
import io.grpc.services.InternalCallMetricRecorder;
      ServerCall<ReqT, RespT> call, Metadata headers, ServerCallHandler<ReqT, RespT> next) {
      MetricReport callMetricRecorderReport
 * @since 1.23.0

  /**
        };

      callMetricRecorder = InternalCallMetricRecorder.newCallMetricRecorder();
    }

        .setCpuUtilization(internalReport.getCpuUtilization())
    return value != 0;
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/9127")
   * higher precedence compared to metrics from {@link MetricRecorder}.

  private static boolean isReportValueSet(double value) {

    }
import com.github.xds.data.orca.v3.OrcaLoadReport;
  ) {
        .putAllRequestCost(callMetricRecorderReport.getRequestCostMetrics())
    return Contexts.interceptCall(
                : OrcaLoadReport.newBuilder();
  }
/**
    }
import io.grpc.ServerInterceptor;
/*
import io.grpc.ForwardingServerCall.SimpleForwardingServerCall;
          public void close(Status status, Metadata trailers) {
  }
      metricRecorderReportBuilder.setRpsFractional(rps);
        new SimpleForwardingServerCall<ReqT, RespT>(call) {
import io.grpc.ExperimentalApi;
  }
    }
import com.google.common.annotations.VisibleForTesting;
  }
 *
  public static OrcaMetricReportingServerInterceptor getInstance() {
   */
    if (isReportValueSet(cpu)) {
 * distributed under the License is distributed on an "AS IS" BASIS,
  @Override
  }
  private static void mergeMetrics(

            mergeMetrics(reportBuilder,
import io.grpc.Contexts;
    if (isReportValueSet(applicationUtilization)) {
   * such that metrics from the given {@link MetricReport} for {@link CallMetricRecorder} takes a
   * {@link MetricRecorder}. When both {@link CallMetricRecorder} and {@link MetricRecorder} exist,
import io.grpc.services.MetricReport;
 * You may obtain a copy of the License at
import io.grpc.ServerCallHandler;
    // Overwrite only if the values from the given MetricReport for CallMetricRecorder are set
  @VisibleForTesting
 * applications and sends to client side along with the response in the format of Open Request
            OrcaLoadReport report = reportBuilder.build();
      ctx = ctx.withValue(InternalCallMetricRecorder.CONTEXT_KEY, callMetricRecorder);
            }
  @VisibleForTesting
 * handling under a {@link Context} that records custom per-request metrics provided by server
  private static OrcaLoadReport.Builder fromInternalReport(MetricReport internalReport) {
  @Nullable
    if (isReportValueSet(eps)) {
   * Modify the given {@link OrcaLoadReport.Builder} containing metrics for {@link MetricRecorder}
    double applicationUtilization = callMetricRecorderReport.getApplicationUtilization();
    }
 *
        next);
        .setMemUtilization(internalReport.getMemoryUtilization())
 * Copyright 2019 The gRPC Authors
            if (!report.equals(OrcaLoadReport.getDefaultInstance())) {
 */
          }
 * limitations under the License.
}
import io.grpc.ServerCall;
      metricRecorderReportBuilder.setMemUtilization(mem);
  private static final OrcaMetricReportingServerInterceptor INSTANCE =
  public static OrcaMetricReportingServerInterceptor create(
            super.close(status, trailers);
          @Override

  public <ReqT, RespT> Listener<ReqT> interceptCall(
   * Creates a new {@link OrcaMetricReportingServerInterceptor} instance with the given
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  /**
    final CallMetricRecorder finalCallMetricRecorder = callMetricRecorder;
      metricRecorderReportBuilder.setEps(eps);
              trailers.put(ORCA_ENDPOINT_LOAD_METRICS_KEY, report);
   * higher precedence.
        .putAllUtilization(internalReport.getUtilizationMetrics())
 * Unless required by applicable law or agreed to in writing, software
  static final Metadata.Key<OrcaLoadReport> ORCA_ENDPOINT_LOAD_METRICS_KEY =

import javax.annotation.Nullable;
        ctx,

   * the metrics are merged such that per-request metrics from {@link CallMetricRecorder} takes a
import io.grpc.services.CallMetricRecorder;
        headers,
      metricRecorderReportBuilder.setApplicationUtilization(applicationUtilization);
    metricRecorderReportBuilder.putAllUtilization(callMetricRecorderReport.getUtilizationMetrics())
    double eps = callMetricRecorderReport.getEps();
import io.grpc.services.MetricRecorder;
public final class OrcaMetricReportingServerInterceptor implements ServerInterceptor {
 * you may not use this file except in compliance with the License.
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.Context;
      metricRecorderReportBuilder.setCpuUtilization(cpu);
      @Nullable MetricRecorder metricRecorder) {
  }
    if (isReportValueSet(rps)) {
                InternalMetricRecorder.getMetricReport(metricRecorder))
        .setRpsFractional(internalReport.getQps())
package io.grpc.xds.orca;

