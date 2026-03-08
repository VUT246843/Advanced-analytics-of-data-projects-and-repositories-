        OpenTelemetrySdk.builder().setTracerProvider(tracerProvider).build();
        .getTracerProvider()
        .addOptionalLabel("version")
    ManagedChannelBuilder<?> mockChannelBuilder = mock(ManagedChannelBuilder.class);
  @After
 *     http://www.apache.org/licenses/LICENSE-2.0
    assertThat(module.getEnableMetrics()).isEmpty();
            .setInstrumentationVersion(GrpcUtil.IMPLEMENTATION_VERSION)
 * Licensed under the Apache License, Version 2.0 (the "License");
    assertThat(openTelemetryModule.getMeterProvider()).isNotNull();
import static org.mockito.Mockito.mock;
    assertThat(module.getMeterProvider()).isNotNull();
    GrpcOpenTelemetry.Builder builder = GrpcOpenTelemetry.newBuilder();
package io.grpc.opentelemetry;

    OpenTelemetrySdk sdk =
 * Copyright 2023 The gRPC Authors
  public void enableDisableMetrics() {
    grpcOpenTelemetry.configureChannelBuilder(mockChannelBuilder);
    verify(mockServerBuiler).intercept(any());

  private boolean originalEnableOtelTracing;
    assertThat(module.getTracer()).isSameInstanceAs(noopOpenTelemetry
    builder.enableMetrics(Arrays.asList("metric1", "metric4"));
import io.grpc.ManagedChannelBuilder;
 * See the License for the specific language governing permissions and

  }
import io.grpc.ServerBuilder;
    builder.disableAllMetrics();
    assertThat(grpcOpenTelemetry.getOpenTelemetryInstance()).isSameInstanceAs(sdk);
import io.grpc.internal.GrpcUtil;
    GrpcOpenTelemetry module = GrpcOpenTelemetry.newBuilder().build();
import io.opentelemetry.sdk.trace.SdkTracerProvider;
    GrpcOpenTelemetry openTelemetryModule = GrpcOpenTelemetry.newBuilder()
  }
    builder.disableMetrics(Arrays.asList("metric2", "metric3"));
    GrpcOpenTelemetry module = builder.build();
  public void disableAllMetrics() {
  public void buildTracer() {

import static org.mockito.ArgumentMatchers.any;

  public void setup() {
import org.junit.runners.JUnit4;
  public void tearDown() {
    TargetFilter internalFilter = module.getTargetAttributeFilter();
    assertThat(module.getMeterProvider())
  }
  private final InMemoryMetricReader inMemoryMetricReader = InMemoryMetricReader.create();
    grpcOpenTelemetry.configureServerBuilder(mockServerBuiler);


    assertThat(module.getOpenTelemetryInstance()).isSameInstanceAs(noopOpenTelemetry);
        .isSameInstanceAs(noopOpenTelemetry.getMeterProvider());
 * distributed under the License is distributed on an "AS IS" BASIS,
    assertThat(module.getEnableMetrics().get("metric3")).isFalse();
import io.grpc.MetricSink;
        .getMeterProvider()



  @Test
        .setInstrumentationVersion(GrpcUtil.IMPLEMENTATION_VERSION)

        OpenTelemetrySdk.builder().setMeterProvider(meterProvider).build();
    assertThat(module.getMeter()).isSameInstanceAs(noopOpenTelemetry
    GrpcOpenTelemetry module = builder.build();
            .setInstrumentationVersion(GrpcUtil.IMPLEMENTATION_VERSION)
import org.junit.runner.RunWith;
import static com.google.common.truth.Truth.assertThat;
    GrpcOpenTelemetry grpcOpenTelemetry = GrpcOpenTelemetry.newBuilder()
  }
  }
    assertThat(module.getSink()).isInstanceOf(MetricSink.class);
        .build();
        .build());
  @Test


        .targetAttributeFilter(t -> t.contains("allowed.com"))
 *
import static org.mockito.Mockito.verify;
            .build());
  private final OpenTelemetry noopOpenTelemetry = OpenTelemetry.noop();
  @Test
    GrpcOpenTelemetry module = GrpcOpenTelemetry.newBuilder()
import java.util.Arrays;
import org.junit.Before;


        .sdk(sdk)
  @Test
    assertThat(module.getEnableMetrics()).isEmpty();
    OpenTelemetrySdk sdk =
import org.junit.After;
        tracerProvider.tracerBuilder("grpc-java")

  private final SdkTracerProvider tracerProvider = SdkTracerProvider.builder().build();
        meterProvider.meterBuilder("grpc-java")
    verify(mockServerBuiler, times(2)).addStreamTracerFactory(any());
    assertThat(grpcOpenTelemetry.getTracer()).isSameInstanceAs(
        .meterBuilder("grpc-java")
import io.grpc.ClientInterceptor;
import io.opentelemetry.sdk.testing.exporter.InMemoryMetricReader;
  }

import static org.mockito.Mockito.verifyNoMoreInteractions;

  @Test

        .build();
  @Before
 *
    assertThat(openTelemetryModule.getOptionalLabels()).isEqualTo(ImmutableList.of("version"));
    assertThat(internalFilter.test("allowed.com")).isTrue();
}
  private final SdkMeterProvider meterProvider =
    originalEnableOtelTracing = GrpcOpenTelemetry.ENABLE_OTEL_TRACING;


    assertThat(module.getEnableMetrics().get("metric1")).isTrue();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertThat(module.getEnableMetrics().get("metric4")).isTrue();

  }
import io.grpc.opentelemetry.GrpcOpenTelemetry.TargetFilter;
    assertThat(openTelemetryModule.getOpenTelemetryInstance()).isSameInstanceAs(sdk);

  // TODO(dnvindhya): Add tests for configurator
        .sdk(sdk).build();
    GrpcOpenTelemetry.Builder builder = GrpcOpenTelemetry.newBuilder();
 * You may obtain a copy of the License at

        .enableTracing(true)
  public void build() {
  public void builderTargetAttributeFilter() {
 */

    builder.enableMetrics(Arrays.asList("metric1", "metric4"));
    verifyNoMoreInteractions(mockServerBuiler);
 * Unless required by applicable law or agreed to in writing, software
  @Test
 * you may not use this file except in compliance with the License.
        .setInstrumentationVersion(GrpcUtil.IMPLEMENTATION_VERSION)
    );
        .tracerBuilder("grpc-java")
 *
  }
import io.opentelemetry.sdk.metrics.SdkMeterProvider;
            .build());
    assertThat(module.getEnableMetrics().get("metric2")).isFalse();
  public void builderDefaults() {
 * limitations under the License.

      SdkMeterProvider.builder().registerMetricReader(inMemoryMetricReader).build();
/*
        .build()
    assertThat(module.getOptionalLabels()).isEmpty();
    assertThat(openTelemetryModule.getMeter()).isSameInstanceAs(
import io.opentelemetry.api.OpenTelemetry;
import io.opentelemetry.sdk.OpenTelemetrySdk;
import static org.mockito.Mockito.times;
@RunWith(JUnit4.class)
    assertThat(module.getOpenTelemetryInstance()).isNotNull();
import org.junit.Test;
    builder.disableMetrics(Arrays.asList("metric2", "metric3"));
import com.google.common.collect.ImmutableList;

    ServerBuilder<?> mockServerBuiler = mock(ServerBuilder.class);
    assertThat(internalFilter.test("example.com")).isFalse();
    GrpcOpenTelemetry.ENABLE_OTEL_TRACING = originalEnableOtelTracing;
    verify(mockChannelBuilder).intercept(any(ClientInterceptor.class));
public class GrpcOpenTelemetryTest {
