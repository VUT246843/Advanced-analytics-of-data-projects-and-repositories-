      return new TrailersCapturingClientCall<>(next.newCall(method, callOptions));
    OrcaLoadReport report =
            CallMetricRecorder.getCurrent().recordCpuUtilizationMetric(cpuUtilizationMetrics);

import java.util.HashMap;
    qpsMetrics = 3.1415926535;
          super(responseListener);
      @Override
    epsMetrics = 1.618;
        metricRecorder);

          @Override
import org.junit.runner.RunWith;
          super.onClose(status, trailers);
    applicationUtilizationMetrics = 0.99887;

    ServerInterceptor metricReportingServerInterceptor = new OrcaMetricReportingServerInterceptor(
    assertThat(report.getMemUtilization()).isEqualTo(0.764);
  private static final MethodDescriptor<SimpleRequest, SimpleResponse> SIMPLE_METHOD =
    metricRecorder.setEpsMetric(3.14159);
  public void noTrailerReportIfNoRecordedMetrics() {
            responseObserver.onNext(response);
    channelToUse =
    cpuUtilizationMetrics = 0.3465;
    metricRecorder.putUtilizationMetric("util1", 0.01);
    SimpleServiceGrpc.SimpleServiceImplBase simpleServiceImpl =
            responseObserver.onNext(response);
    grpcCleanupRule.register(
    final AtomicReference<CallMetricRecorder> callMetricRecorderCapture = new AtomicReference<>();
    memoryUtilizationMetrics = 0.764;
      }
  private double memoryUtilizationMetrics = 0;
    assertThat(report.getMemUtilization()).isEqualTo(0.967);
        .containsExactly("named1", 0.777, "named2", 737.747, "named3", -0.380);
    assertThat(report.getApplicationUtilization()).isEqualTo(0.99887);
    assertThat(report.getRequestCostMap())
    applicationNamedMetrics.put("named2", 737.747);
    applicationUtilizationMetricsMap.put("util3", 0.5342);
  @Test
    assertThat(report.getCpuUtilization()).isEqualTo(0.3465);
            .build().start());
    applicationUtilizationMetricsMap.put("util1", 0.1482);
    applicationUtilizationMetricsMap.put("util1", 0.1082);

        receivedTrailers.get(OrcaMetricReportingServerInterceptor.ORCA_ENDPOINT_LOAD_METRICS_KEY);
  }
    assertThat(report.getRpsFractional()).isEqualTo(5142.77);
              SimpleRequest request, StreamObserver<SimpleResponse> responseObserver) {
        @Override
import io.grpc.inprocess.InProcessChannelBuilder;
                ServerInterceptors.intercept(simpleServiceImpl, metricReportingServerInterceptor))
  }
        };
              CallMetricRecorder.getCurrent().recordNamedMetric(entry.getKey(), entry.getValue());
        }
        TrailersCapturingClientCallListener(ClientCall.Listener<RespT> responseListener) {

    epsMetrics = 2233.88;
 * limitations under the License.

    assertThat(callMetricRecorderCapture.get()).isSameInstanceAs(callMetricRecorder);
  @Rule

    assertThat(report.getMemUtilization()).isEqualTo(0.764);
    final CallMetricRecorder callMetricRecorder = new CallMetricRecorder();
    assertThat(report.getCpuUtilization()).isEqualTo(0.3465);
            }


import io.grpc.ServerInterceptors;
    applicationNamedMetrics.put("named1", 0.777);
  public void responseTrailersContainMergedMetricsFromCallMetricRecorderAndMetricRecorder() {
import io.grpc.ForwardingClientCallListener.SimpleForwardingClientCallListener;
            }
              CallMetricRecorder.getCurrent().recordUtilizationMetric(entry.getKey(),
        new SimpleServiceGrpc.SimpleServiceImplBase() {

        new SimpleServiceGrpc.SimpleServiceImplBase() {

          public Context filterContext(Context context) {
  }
    metricRecorder.setCpuUtilizationMetric(0.314159);
 *     http://www.apache.org/licenses/LICENSE-2.0
    assertThat(report.getApplicationUtilization()).isEqualTo(1.414);
      public ServerStreamTracer newServerStreamTracer(String fullMethodName, Metadata headers) {
    ClientCalls.blockingUnaryCall(channelToUse, SIMPLE_METHOD, CallOptions.DEFAULT, REQUEST);
  private double epsMetrics = 0;
 * Licensed under the Apache License, Version 2.0 (the "License");

            for (Map.Entry<String, Double> entry : applicationNamedMetrics.entrySet()) {
import org.junit.runners.JUnit4;
          public void unaryRpc(
    ClientCalls.blockingUnaryCall(channelToUse, SIMPLE_METHOD, CallOptions.DEFAULT, REQUEST);
          }
            CallMetricRecorder.getCurrent().recordQpsMetric(qpsMetrics);
                SimpleResponse.newBuilder().setResponseMessage("Simple response").build();
        .isNull();
    SimpleServiceGrpc.SimpleServiceImplBase simpleServiceImpl =
    ManagedChannel channel =
import io.grpc.ClientInterceptors;
            .forName(serverName)


package io.grpc.xds.orca;
import java.util.Map;

    assertThat(report.getNamedMetricsMap())
    Metadata receivedTrailers = trailersCapture.get();
import io.grpc.ClientInterceptor;
    applicationCostMetrics.put("cost1", 1231.4543);


/*
    assertThat(report.getRequestCostMap()).isEmpty();
        receivedTrailers.get(OrcaMetricReportingServerInterceptor.ORCA_ENDPOINT_LOAD_METRICS_KEY))
  @Test
import io.grpc.Status;
    memoryUtilizationMetrics = 0.967;
            .directExecutor()
 */
        OrcaMetricReportingServerInterceptor.getInstance();
    applicationUtilizationMetricsMap.put("util3", 0.5742);
import io.grpc.stub.ClientCalls;
      public void start(Listener<RespT> responseListener, Metadata headers) {
              SimpleRequest request, StreamObserver<SimpleResponse> responseObserver) {

 *
  @Before
import java.util.concurrent.atomic.AtomicReference;
import io.grpc.services.MetricRecorder;
    metricRecorder.putUtilizationMetric("util3", 0.99);
          }
import com.github.xds.data.orca.v3.OrcaLoadReport;
        InProcessServerBuilder
        receivedTrailers.get(OrcaMetricReportingServerInterceptor.ORCA_ENDPOINT_LOAD_METRICS_KEY);
      @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
    }
import io.grpc.testing.protobuf.SimpleResponse;
        grpcCleanupRule.register(InProcessChannelBuilder.forName(serverName).build());
  private final Map<String, Double> applicationUtilizationMetricsMap = new HashMap<>();
      }
      private final class TrailersCapturingClientCallListener
            }

        trailersCapture.set(null);
    public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
    assertThat(report.getApplicationUtilization()).isEqualTo(2.718);
    cpuUtilizationMetrics = 0.3465;
    assertThat(report.getNamedMetricsMap())
    applicationCostMetrics.put("cost2", 0.1367);
            .addStreamTracerFactory(callMetricRecorderSharingStreamTracerFactory)

  }
    ClientCalls.blockingUnaryCall(channelToUse, SIMPLE_METHOD, CallOptions.DEFAULT, REQUEST);
    applicationNamedMetrics.put("named2", 737.747);
    TrailersCapturingClientInterceptor(AtomicReference<Metadata> trailersCapture) {
    ClientCalls.blockingUnaryCall(channel, SIMPLE_METHOD, CallOptions.DEFAULT, REQUEST);
            SimpleResponse response =
        .containsExactly("util1", 0.1082, "util2", 0.4936, "util3", 0.5342);
 */
      }
        InProcessServerBuilder
 * Unless required by applicable law or agreed to in writing, software
    OrcaLoadReport report =


    applicationUtilizationMetricsMap.put("util2", 0.4036);

import java.io.IOException;
import io.grpc.ClientCall;
    metricRecorder.setApplicationUtilizationMetric(2.718);
  @Test
import org.junit.Before;
    OrcaLoadReport report =

import io.grpc.testing.protobuf.SimpleServiceGrpc;
import io.grpc.Channel;

import io.grpc.Metadata;
 * Tests for {@link OrcaMetricReportingServerInterceptor}.
        ClientInterceptors.intercept(
        receivedTrailers.get(OrcaMetricReportingServerInterceptor.ORCA_ENDPOINT_LOAD_METRICS_KEY);
import io.grpc.testing.GrpcCleanupRule;
  public void responseTrailersContainMergedMetricsFromCallMetricRecorderAndMetricRecorderNoMap() {
  private double cpuUtilizationMetrics = 0;
    metricRecorder.putUtilizationMetric("serverUtil2", 0.2233);

    assertThat(report.getEps()).isEqualTo(3.14159);
    Metadata receivedTrailers = trailersCapture.get();
            responseObserver.onCompleted();
                ServerInterceptors.intercept(simpleServiceImpl, metricReportingServerInterceptor))
        public void onClose(Status status, Metadata trailers) {
                .recordApplicationUtilizationMetric(applicationUtilizationMetrics);
    private final class TrailersCapturingClientCall<ReqT, RespT>
import io.grpc.testing.protobuf.SimpleRequest;
  @Test
  }
            .addService(
  @Test
    Metadata receivedTrailers = trailersCapture.get();
 * you may not use this file except in compliance with the License.
import io.grpc.CallOptions;
            return context.withValue(InternalCallMetricRecorder.CONTEXT_KEY, callMetricRecorder);
        grpcCleanupRule.register(InProcessChannelBuilder.forName(serverName).build());
            responseObserver.onCompleted();
    ClientCalls.blockingUnaryCall(channelToUse, SIMPLE_METHOD, CallOptions.DEFAULT, REQUEST);
            .addService(
}
@RunWith(JUnit4.class)
import io.grpc.ForwardingClientCall.SimpleForwardingClientCall;
  private double applicationUtilizationMetrics = 0;
                  entry.getValue());
    ManagedChannel baseChannel =
    metricRecorder.setMemoryUtilizationMetric(0.764);
            "serverUtil2", 0.2233);
    assertThat(report.getRpsFractional()).isEqualTo(3.1415926535);
 * See the License for the specific language governing permissions and
          }
  private Channel channelToUse;
    applicationUtilizationMetrics = 1.414;
/**
            .forName(serverName)
        MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {
            for (Map.Entry<String, Double> entry : applicationUtilizationMetricsMap.entrySet()) {
    }
import org.junit.Test;
      }

public class OrcaMetricReportingServerInterceptorTest {
  private double qpsMetrics = 0;
            CallMetricRecorder.getCurrent().recordMemoryUtilizationMetric(memoryUtilizationMetrics);
 * Copyright 2019 The gRPC Authors
    assertThat(report.getRpsFractional()).isEqualTo(1.618);
  private static final class TrailersCapturingClientInterceptor implements ClientInterceptor {

    }
    qpsMetrics = 5142.77;
  public final GrpcCleanupRule grpcCleanupRule = new GrpcCleanupRule();
  public void setUp() throws Exception {
  private static final SimpleRequest REQUEST =
      SimpleServiceGrpc.getUnaryRpcMethod();
      TrailersCapturingClientCall(ClientCall<ReqT, RespT> call) {
import io.grpc.inprocess.InProcessServerBuilder;
    Metadata receivedTrailers = trailersCapture.get();
  private MetricRecorder metricRecorder;
      SimpleRequest.newBuilder().setRequestMessage("Simple request").build();
    applicationNamedMetrics.put("named3", -0.380);
 *
                  entry.getValue());

    String serverName = InProcessServerBuilder.generateName();
        super.start(new TrailersCapturingClientCallListener(responseListener), headers);
    metricRecorder.setQpsMetric(1.618);
    assertThat(report.getUtilizationMap())
            CallMetricRecorder.getCurrent().recordEpsMetric(epsMetrics);
  private final AtomicReference<Metadata> trailersCapture = new AtomicReference<>();
    applicationNamedMetrics.put("named3", -0.380);
    assertThat(report.getCpuUtilization()).isEqualTo(0.314159);
            for (Map.Entry<String, Double> entry : applicationCostMetrics.entrySet()) {
 * distributed under the License is distributed on an "AS IS" BASIS,
    String serverName = InProcessServerBuilder.generateName();

import io.grpc.services.CallMetricRecorder;
    @Override
      this.trailersCapture = trailersCapture;
import io.grpc.ServerInterceptor;
            SimpleResponse response =
    ServerInterceptor metricReportingServerInterceptor =

  private final Map<String, Double> applicationNamedMetrics = new HashMap<>();
import static com.google.common.truth.Truth.assertThat;
    assertThat(
        }
          @Override
import io.grpc.MethodDescriptor;
        };
                SimpleResponse.newBuilder().setResponseMessage("Simple response").build();
import io.grpc.Context;

    metricRecorder.putUtilizationMetric("serverUtil1", 0.7467);
        .containsExactly("util1", 0.1482, "util2", 0.4036, "util3", 0.5742, "serverUtil1", 0.7467,
    assertThat(report.getRequestCostMap()).isEmpty();
  private final Map<String, Double> applicationCostMetrics = new HashMap<>();
    metricRecorder.setQpsMetric(1.618);
    metricRecorder.setEpsMetric(3.14159);
            baseChannel, new TrailersCapturingClientInterceptor(trailersCapture));
    final AtomicReference<Metadata> trailersCapture;
        .containsExactly("named1", 0.777, "named2", 737.747, "named3", -0.380);
          public void unaryRpc(
    assertThat(report.getUtilizationMap())

    callMetricRecorderSharingStreamTracerFactory = new ServerStreamTracer.Factory() {
            callMetricRecorderCapture.set(CallMetricRecorder.getCurrent());

    assertThat(report.getUtilizationMap()).isEmpty();
    assertThat(report.getEps()).isEqualTo(2233.88);
import io.grpc.stub.StreamObserver;
  public void shareCallMetricRecorderInContext() throws IOException {
  }
import io.grpc.ManagedChannel;
    metricRecorder = MetricRecorder.newInstance();
    grpcCleanupRule.register(
        .containsExactly("cost1", 1231.4543, "cost2", 0.1367, "cost3", 7614.145);
            .directExecutor()
    ServerStreamTracer.Factory callMetricRecorderSharingStreamTracerFactory;
    metricRecorder.setApplicationUtilizationMetric(2.718);
import io.grpc.ServerStreamTracer;
    applicationNamedMetrics.put("named1", 0.777);
            .build().start());
          extends SimpleForwardingClientCallListener<RespT> {
    applicationUtilizationMetricsMap.put("util2", 0.4936);
          @Override
    };
import org.junit.Rule;
            CallMetricRecorder.getCurrent()
        super(call);
  public void responseTrailersContainAllReportedMetricsFromCallMetricRecorder() {
 * You may obtain a copy of the License at
import io.grpc.services.InternalCallMetricRecorder;
        return new ServerStreamTracer() {
  }
          trailersCapture.set(trailers);
    metricRecorder.setMemoryUtilizationMetric(0.764);
    applicationCostMetrics.put("cost3", 7614.145);
        extends SimpleForwardingClientCall<ReqT, RespT> {
    assertThat(report.getEps()).isEqualTo(1.618);
              CallMetricRecorder.getCurrent().recordRequestCostMetric(entry.getKey(),
        };
