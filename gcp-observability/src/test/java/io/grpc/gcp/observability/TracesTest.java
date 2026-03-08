        List<String> traceIdList = new ArrayList<>();
          mock(InternalLoggingChannelInterceptor.Factory.class);
  }
   * 4. This test is expected to pass when ran with above setup. This has been verified manually.
    @Override
        String traceOrder = "start";
import java.io.IOException;
        int port = cleanupRule.register(server).getPort();

          assertThat(trace.getSpansList()).hasSize(3);
 *     http://www.apache.org/licenses/LICENSE-2.0
   * End to end cloud trace test.
import com.google.devtools.cloudtrace.v1.TraceSpan;
 * Unless required by applicable law or agreed to in writing, software
      }
import io.opencensus.trace.samplers.Samplers;
      try {
import static org.mockito.Mockito.when;

                "span:Sent.grpc.testing.SimpleService +%s:%s", CUSTOM_TAG_KEY, CUSTOM_TAG_VALUE);
                .build()
  private static final String PROJECT_ID = "PROJECT";
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
                .setStartTime(Timestamps.fromMillis(startMillis))

      new StaticTestingClassLoader(getClass().getClassLoader(),
   *
          for (TraceSpan span : trace.getSpansList()) {
    public void run() {

import com.google.cloud.trace.v1.TraceServiceClient.ListTracesPagedResponse;


      when(mockConfig.getSampler()).thenReturn(Samplers.alwaysSample());
                cleanupRule.register(
  private static final String CUSTOM_TAG_VALUE =
                .addService(new ObservabilityTestHelper.SimpleServiceImpl())
      String.format("payment-%s", String.valueOf(System.currentTimeMillis()));
 *
        for (String traceId : traceIdList) {
import io.grpc.gcp.observability.logging.GcpLogSink;
   * PROJECT_ID
        classLoader.loadClass(TracesTest.StaticTestingClassTestTracesExporter.class.getName());
        // Adding sleep to ensure traces are exported before querying cloud tracing backend
  private static final String CUSTOM_TAG_KEY = "service";
import org.junit.Test;
 * You may obtain a copy of the License at
            ServerBuilder.forPort(0)
import java.util.ArrayList;
import io.grpc.Server;

        TimeUnit.SECONDS.sleep(10);
import java.util.concurrent.TimeUnit;
   * locally,
import com.google.devtools.cloudtrace.v1.Trace;
@RunWith(JUnit4.class)
  @Ignore
import java.util.Collections;
            GcpObservability.grpcInit(
        ListTracesPagedResponse traceResponse = traceServiceClient.listTraces(traceRequest);
            assertThat(span.getLabelsMap().get(CUSTOM_TAG_KEY)).isEqualTo(CUSTOM_TAG_VALUE);
import static org.mockito.Mockito.mock;
                .build();

  private final StaticTestingClassLoader classLoader =
import java.util.List;
        GcpObservability observability =
      InternalLoggingChannelInterceptor.Factory mockChannelInterceptorFactory =
   * <p>Ignoring test, because it calls external Cloud Tracing APIs. To test cloud trace setup
        observability.registerStackDriverExporter(PROJECT_ID, CUSTOM_TAGS);
            String.format(
import org.junit.Ignore;
            .isEqualTo("Hello buddy");
import io.grpc.gcp.observability.interceptors.InternalLoggingServerInterceptor;


        assertThat(traceResponse.iterateAll()).isNotEmpty();
          // This checks Cloud trace for the new trace that was just created.
import com.google.devtools.cloudtrace.v1.ListTracesRequest;
          Trace trace = traceServiceClient.getTrace(getTraceRequest);
            ListTracesRequest.newBuilder()
        throw new AssertionError("Exception while testing traces", e);
import io.grpc.testing.protobuf.SimpleServiceGrpc;
        ListTracesRequest traceRequest =
  /**
 *
import io.grpc.ServerBuilder;
                .setEndTime(Timestamps.fromMillis(System.currentTimeMillis()))
   */
        Server server =
import org.junit.ClassRule;
                .setFilter(traceFilter)
        long startMillis = System.currentTimeMillis() - ((60 * 1) * 1000);
              GetTraceRequest.newBuilder().setProjectId(PROJECT_ID).setTraceId(traceId).build();
    Class<?> runnable =
   * 3. Comment @Ignore annotation
   * 2. Assign permissions to service account to write traces to project specified by variable
  public void testTracesExporter() throws Exception {
  public static final GrpcCleanupRule cleanupRule = new GrpcCleanupRule();
import io.grpc.testing.GrpcCleanupRule;
      Collections.singletonMap(CUSTOM_TAG_KEY, CUSTOM_TAG_VALUE);
                .start();
      when(mockConfig.isEnableCloudTracing()).thenReturn(true);
import static com.google.common.truth.Truth.assertThat;
package io.grpc.gcp.observability;
  private static final Map<String, String> CUSTOM_TAGS =

import io.grpc.gcp.observability.interceptors.InternalLoggingChannelInterceptor;
import com.google.devtools.cloudtrace.v1.GetTraceRequest;
        for (Trace t : traceResponse.iterateAll()) {
                mockSink, mockConfig, mockChannelInterceptorFactory, mockServerInterceptorFactory);
        }
      when(mockConfig.getProjectId()).thenReturn(PROJECT_ID);

            assertThat(span.getName()).contains("grpc.testing.SimpleService.UnaryRpc");
                    ManagedChannelBuilder.forAddress("localhost", port).usePlaintext().build()));
   * 1. Set up Cloud auth credentials
        String traceFilter =
          GetTraceRequest getTraceRequest =
          mock(InternalLoggingServerInterceptor.Factory.class);
      ObservabilityConfig mockConfig = mock(ObservabilityConfig.class);
        assertThat(ObservabilityTestHelper.makeUnaryRpcViaClientStub("buddy", stub))
    ((Runnable) runnable.getDeclaredConstructor().newInstance()).run();
/*
 * Copyright 2022 The gRPC Authors
import java.util.regex.Pattern;
          Pattern.compile("io\\.grpc\\..*|io\\.opencensus\\..*"));
      Sink mockSink = mock(GcpLogSink.class);

import com.google.cloud.trace.v1.TraceServiceClient;
        }
  }
 *
          }
public class TracesTest {
 * See the License for the specific language governing permissions and
import io.grpc.gcp.observability.logging.Sink;
        SimpleServiceGrpc.SimpleServiceBlockingStub stub =

      InternalLoggingServerInterceptor.Factory mockServerInterceptorFactory =
 * you may not use this file except in compliance with the License.
import org.junit.runner.RunWith;
 * Licensed under the Apache License, Version 2.0 (the "License");
      } catch (IOException | InterruptedException e) {
        TraceServiceClient traceServiceClient = TraceServiceClient.create();
                .setOrderBy(traceOrder)
                .setProjectId(PROJECT_ID)
    }
import io.grpc.ManagedChannelBuilder;
            SimpleServiceGrpc.newBlockingStub(

 * distributed under the License is distributed on an "AS IS" BASIS,
import com.google.protobuf.util.Timestamps;
        // Restrict time to last 1 minute
          traceIdList.add(t.getTraceId());
  @Test
  public static final class StaticTestingClassTestTracesExporter implements Runnable {
 * limitations under the License.
        observability.close();
 */
import org.junit.runners.JUnit4;
import java.util.Map;
  @ClassRule
}
import io.grpc.StaticTestingClassLoader;
