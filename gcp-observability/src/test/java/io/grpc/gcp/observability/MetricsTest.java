  private static final Map<String, String> CUSTOM_TAGS = Collections.singletonMap(CUSTOM_TAG_KEY,
   *
 *
import org.junit.ClassRule;

import org.junit.runner.RunWith;
        String metricsFilter =
                mockSink, mockConfig, mockChannelInterceptorFactory, mockServerInterceptorFactory);
import org.junit.Ignore;
  public static final GrpcCleanupRule cleanupRule = new GrpcCleanupRule();

                .addService(new ObservabilityTestHelper.SimpleServiceImpl())
                    ManagedChannelBuilder.forAddress("localhost", port).usePlaintext().build()));
  private static final String CUSTOM_TAG_KEY = "Version";
import io.grpc.gcp.observability.interceptors.InternalLoggingServerInterceptor;
      Sink mockSink = mock(GcpLogSink.class);
  @ClassRule
 * Unless required by applicable law or agreed to in writing, software
  private static final String PROJECT_ID = "PROJECT";
        // Timeseries data
                cleanupRule.register(
 * you may not use this file except in compliance with the License.
          assertThat(ts.getMetric().getLabelsMap().get("grpc_client_method"))
                .start();
    ((Runnable) runnable.getDeclaredConstructor().newInstance()).run();
        GcpObservability observability =
        TimeUnit.SECONDS.sleep(40);
import io.grpc.Server;

   * setup locally,

                .setFilter(metricsFilter)

            String.format(
              .isEqualTo(TEST_CLIENT_METHOD);
      when(mockConfig.getProjectId()).thenReturn(PROJECT_ID);
                .setInterval(interval)
        ListTimeSeriesPagedResponse response = metricServiceClient.listTimeSeries(metricsRequest);
 *     http://www.apache.org/licenses/LICENSE-2.0
   * 1. Set up Cloud auth credentials
                "metric.type=\"custom.googleapis.com/opencensus/grpc.io/client/completed_rpcs\""
import io.grpc.ServerBuilder;
 *
 * You may obtain a copy of the License at
import static org.mockito.Mockito.when;
        int port = cleanupRule.register(server).getPort();
      ObservabilityConfig mockConfig = mock(ObservabilityConfig.class);
import com.google.monitoring.v3.TimeInterval;
 */
    }
            GcpObservability.grpcInit(
                .build()

import com.google.monitoring.v3.ListTimeSeriesRequest;
  }
import org.junit.runners.JUnit4;
      CUSTOM_TAG_VALUE);
        long startMillis = System.currentTimeMillis() - ((60 * 1) * 1000);
  @Test
import com.google.cloud.monitoring.v3.MetricServiceClient;
        Server server =
package io.grpc.gcp.observability;
import java.util.regex.Pattern;
                    + " AND metric.labels.grpc_client_method=\"%s\""
        MetricServiceClient metricServiceClient = MetricServiceClient.create();
          mock(InternalLoggingChannelInterceptor.Factory.class);
        observability.registerStackDriverExporter(PROJECT_ID, CUSTOM_TAGS);
import com.google.cloud.monitoring.v3.MetricServiceClient.ListTimeSeriesPagedResponse;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
                TEST_CLIENT_METHOD, CUSTOM_TAG_KEY, CUSTOM_TAG_VALUE);
    @Override
            .isEqualTo("Hello buddy");
 *
import io.grpc.gcp.observability.logging.GcpLogSink;
          assertThat(ts.getMetric().getLabelsMap().get("grpc_client_status")).isEqualTo("OK");

        ListTimeSeriesRequest metricsRequest =

            ServerBuilder.forPort(0)
import java.util.Collections;
          assertThat(ts.getPoints(0).getValue().getInt64Value()).isEqualTo(1);
        throw new AssertionError("Exception while testing metrics", e);
  /**
 * See the License for the specific language governing permissions and
  public static final class StaticTestingClassTestMetricsExporter implements Runnable {
            TimeInterval.newBuilder()
   * 4. This test is expected to pass when ran with above setup. This has been verified manually.
import com.google.monitoring.v3.ProjectName;
import io.grpc.testing.protobuf.SimpleServiceGrpc;
        observability.close();
 * Licensed under the Apache License, Version 2.0 (the "License");
        assertThat(response.iterateAll()).isNotEmpty();
        assertThat(ObservabilityTestHelper.makeUnaryRpcViaClientStub("buddy", stub))
                .setName(ProjectName.of(PROJECT_ID).toString())
  public void testMetricsExporter() throws Exception {

          mock(InternalLoggingServerInterceptor.Factory.class);
import io.grpc.gcp.observability.interceptors.InternalLoggingChannelInterceptor;
                .setEndTime(Timestamps.fromMillis(System.currentTimeMillis()))
   * <p>Ignoring test, because it calls external Cloud Monitoring APIs. To test cloud monitoring
import io.grpc.StaticTestingClassLoader;
import io.grpc.ManagedChannelBuilder;
        SimpleServiceGrpc.SimpleServiceBlockingStub stub =

        // Adding sleep to ensure metrics are exported before querying cloud monitoring backend
                .build();
        for (TimeSeries ts : response.iterateAll()) {
 * Copyright 2022 The gRPC Authors
import java.util.Map;
    Class<?> runnable =
      } catch (IOException | InterruptedException e) {
      }
                .setStartTime(Timestamps.fromMillis(startMillis))
import static com.google.common.truth.Truth.assertThat;
}
   * End to end cloud monitoring test.
  private static final String TEST_CLIENT_METHOD = "grpc.testing.SimpleService/UnaryRpc";
    public void run() {
        classLoader.loadClass(MetricsTest.StaticTestingClassTestMetricsExporter.class.getName());
                .build();

      try {
            ListTimeSeriesRequest.newBuilder()

        TimeInterval interval =
                    + " AND metric.labels.%s=%s",
import com.google.monitoring.v3.TimeSeries;
            SimpleServiceGrpc.newBlockingStub(

public class MetricsTest {
  private final StaticTestingClassLoader classLoader =
      InternalLoggingServerInterceptor.Factory mockServerInterceptorFactory =
@RunWith(JUnit4.class)
          Pattern.compile("io\\.grpc\\..*|io\\.opencensus\\..*"));
   * 3. Comment @Ignore annotation
import io.grpc.gcp.observability.logging.Sink;
      when(mockConfig.isEnableCloudMonitoring()).thenReturn(true);
      String.format("C67J9A-%s", String.valueOf(System.currentTimeMillis()));
   * PROJECT_ID
import java.util.concurrent.TimeUnit;
/*
import io.grpc.testing.GrpcCleanupRule;
import static org.mockito.Mockito.mock;
 * distributed under the License is distributed on an "AS IS" BASIS,
      InternalLoggingChannelInterceptor.Factory mockChannelInterceptorFactory =
      new StaticTestingClassLoader(getClass().getClassLoader(),
import java.io.IOException;
  private static final String CUSTOM_TAG_VALUE =
   */
import com.google.protobuf.util.Timestamps;

        }
  }
        // This checks Cloud monitoring for the new metrics that was just exported.
 * limitations under the License.
import org.junit.Test;
   * 2. Assign permissions to service account to write metrics to project specified by variable
  @Ignore
        // Restrict time to last 1 minute
