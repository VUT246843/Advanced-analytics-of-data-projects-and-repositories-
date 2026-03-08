import io.grpc.MetricSink;
    // Create sink
                                        .hasValue(99))));
    // Invoke updateMeasures
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
                                .hasPointsSatisfying(
    sink = new OpenTelemetryMetricSink(testMeter, enabledMetrics, true, optionalLabels);
import io.grpc.opentelemetry.internal.OpenTelemetryConstants;

    sink.updateMeasures(Arrays.asList(longGaugeInstrumentEnabled, longGaugeInstrumentDisabled));
    LongHistogramMetricInstrument longHistogramInstrument =
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
    // set up sink with disabled metric
    com.google.common.truth.Truth.assertThat(sink.getMeasures().get(1)).isNull();
                                        point

            "bytes",
      sink.recordLongGauge(
            "Active Carrier Pigeons", "pigeons",
    // set up sink with disabled metric
        .isInstanceOf(DoubleCounter.class);

  private OpenTelemetryMetricSink sink;
        Collections.emptyList());
import java.util.Arrays;
            metric ->
    // Invoke updateMeasures
    com.google.common.truth.Truth.assertThat(sink.getMeasuresSize()).isEqualTo(3);

                                        .hasSum(123L))));

            Collections.emptyList(), false);
                    .hasUnit("s")
    sink.updateMeasures(Arrays.asList(doubleHistogramInstrument, longHistogramInstrument));
                assertThat(metric)
        new LongUpDownCounterMetricInstrument(2, "active_carrier_pigeons",
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
                    .hasName("active_carrier_pigeons")
}
            "count", Collections.emptyList(), Collections.emptyList(), true),
      .getMeter(OpenTelemetryConstants.INSTRUMENTATION_SCOPE);
    // Invoke updateMeasures
    // Create sink
    Map<String, Boolean> enabledMetrics = new HashMap<>();
                                            .hasValue(123L))),
                                    point
 * you may not use this file except in compliance with the License.

    Map<String, Boolean> enabledMetrics = new HashMap<>();
                    .hasDescription("Client latency")
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
                assertThat(metric)
                                        .hasCount(1)
                assertThat(metric)
  @Test
    sink.recordLongHistogram(longHistogramInstrument, 123L, Collections.emptyList(),
    sink.updateMeasures(Arrays.asList(doubleHistogramInstrument, longHistogramInstrument));
    sink.addLongCounter(longCounterInstrument, 123L, Collections.emptyList(),
                    .hasUnit("s")
                                    point ->
    // Create sink
                    .hasUnit("bytes")
                assertThat(metric)
package io.grpc.opentelemetry;
        Collections.emptyList());


                                        point
        new LongCounterMetricInstrument(0, "client_latency", "Client latency", "s",
import io.opentelemetry.api.common.AttributeKey;

                    .hasDescription("Active Carrier Pigeons")
    enabledMetrics.put("server_message_size", false);
    LongUpDownCounterMetricInstrument longUpDownCounterInstrument =
    enabledMetrics.put("client_latency", false);
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
    // Metric is explicitly enabled for sink
            Collections.emptyList(), Collections.emptyList(), true);
import java.util.Map;
    // Metric is explicitly disabled

    LongCounterMetricInstrument longCounterInstrument =
    );
    List<String> optionalLabels = Arrays.asList("optional_label_key_2");

    // Invoke updateMeasures
import org.junit.runners.JUnit4;

    com.google.common.truth.Truth.assertThat(sink.getMeasures().get(2).getMeasure())
                    .hasUnit("pigeons")
            Collections.emptyList(), Collections.emptyList(), false);
    assertThat(openTelemetryTesting.getMetrics())
    sink = new OpenTelemetryMetricSink(testMeter, enabledMetrics, false, Collections.emptyList());
  @Test
    com.google.common.truth.Truth.assertThat(sink.getMeasuresSize()).isEqualTo(3);
import io.opentelemetry.sdk.testing.junit4.OpenTelemetryRule;


            Collections.emptyList(),
    // Invoke updateMeasures
    enabledMetrics.put("server_calls_started", true);
        new LongCounterMetricInstrument(1, "server_calls_started", "Number of server calls started",
        new DoubleCounterMetricInstrument(1, "client_calls_started",
    sink = new OpenTelemetryMetricSink(testMeter, enabledMetrics, false, Collections.emptyList());

    sink.addLongCounter(longCounterInstrument, 123L,
    // Create sink
    assertThat(openTelemetryTesting.getMetrics())

    enabledMetrics.put("ghosts_in_the_wire", true);
                    .hasDoubleSumSatisfying(
import io.grpc.LongUpDownCounterMetricInstrument;



import io.opentelemetry.api.metrics.DoubleCounter;
        .isInstanceOf(LongCounter.class);
                    .hasName("ghosts_in_the_wire")
            "bytes",
    LongGaugeMetricInstrument longGaugeInstrumentDisabled =
    Map<String, Boolean> enabledMetrics = new HashMap<>();
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
import io.grpc.LongCounterMetricInstrument;
    com.google.common.truth.Truth.assertThat(sink.getMeasures().get(2)).isNull();
            Collections.emptyList(), Collections.emptyList(), false);
    assertThat(openTelemetryTesting.getMetrics())
    MetricSink.Registration registration = sink.registerBatchCallback(() -> {


import io.grpc.MetricInstrument;
            Collections.emptyList(), Collections.emptyList(), false);
                                point ->
                        doubleSum ->
    // Metric is enabled by default

        Collections.emptyList());
                    .hasName("client_latency")
    enabledMetrics.put("client_message_size", true);


            ImmutableList.of("required_label_key_1", "required_label_key_2"),
            metric ->
            "Number of client calls started", "count", Collections.emptyList(),
            metric ->

                                        .hasCount(1)
  public void addHistogram_disabledMetric() {
    assertThat(openTelemetryTesting.getMetrics()).isEmpty();
    sink.updateMeasures(Arrays.asList(instrument, longUpDownCounterInstrument));
  @Test
                                    point ->
  public void registerBatchCallback_allDisabled() {

      sink.recordLongGauge(
            Collections.emptyList(), Collections.emptyList(), true)
        .satisfiesExactlyInAnyOrder(
                    .hasName("server_message_size")

                                .hasPointsSatisfying(
 */
        new LongGaugeMetricInstrument(0, "disk", "Amount of disk used", "By",
    enabledMetrics.put("client_latency", true);
    );
            metric ->
        new LongCounterMetricInstrument(0, "client_latency", "Client latency", "s",
  }
                    .hasUnit("count")
                                    point
                            longSum
  @Test
    // Invoke updateMeasures
    assertThat(openTelemetryTesting.getMetrics()).isEmpty();
        Collections.emptyList());
    sink.updateMeasures(Arrays.asList(longGaugeInstrumentDisabled));
                        histogram ->
    sink.addLongCounter(instrument, 123L, Collections.emptyList(), Collections.emptyList());
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
            Collections.emptyList(),
                    .hasLongGaugeSatisfying(
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))

    sink = new OpenTelemetryMetricSink(testMeter, enabledMetrics, false, optionalLabels);
  public void updateMeasure_disabledMetrics() {
  @Rule
    sink.updateMeasures(instruments);
  private final Meter testMeter = openTelemetryTesting.getOpenTelemetry()
            Collections.emptyList(), Collections.emptyList(), false);

  }
            Collections.emptyList(),
                        longSum ->
    sink.recordLongHistogram(longHistogramInstrument, 123L, Collections.emptyList(),
  @Test
                                    point ->
        new LongUpDownCounterMetricInstrument(1, "ghosts_in_the_wire",

    }, longGaugeInstrumentEnabled, longGaugeInstrumentDisabled);
    DoubleHistogramMetricInstrument doubleHistogramInstrument =
    sink.addLongUpDownCounter(longUpDownCounterInstrument, -3L, Collections.emptyList(),
 *
                                .hasPointsSatisfying(

    LongHistogramMetricInstrument longHistogramInstrument =
import java.util.List;
            Collections.emptyList(), false);
    registration.close();
            ImmutableList.of("required_label_key_1", "required_label_key_2"),
  }
    enabledMetrics.put("memory", true);

    MetricSink.Registration registration = sink.registerBatchCallback(() -> {
                assertThat(metric)
 * Unless required by applicable law or agreed to in writing, software
    // Create sink

import java.util.Collections;
    // Create sink
    assertThat(openTelemetryTesting.getMetrics())
        new LongHistogramMetricInstrument(1, "server_message_size", "Received message size",

    enabledMetrics.put("client_latency", true);
import com.google.common.collect.ImmutableList;
        longUpDownCounterInstrument));
        new DoubleHistogramMetricInstrument(2, "client_message_size", "Sent message size", "bytes",


        new DoubleHistogramMetricInstrument(0, "client_message_size", "Sent message size", "bytes",
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
        new LongUpDownCounterMetricInstrument(1, "active_carrier_pigeons",
        new LongHistogramMetricInstrument(1, "server_message_size", "Received message size",
                            histogram.hasPointsSatisfying(


            "Number of Ghosts Haunting the Wire", "{ghosts}",
    LongCounterMetricInstrument longCounterInstrument =
  }
                    .hasLongSumSatisfying(
        AttributeKey.stringKey("required_label_key_1"), "required_label_value_1",
    sink.addLongUpDownCounter(longUpDownCounterInstrument, -400L,
            ImmutableList.of("optional_label_key_1", "optional_label_key_2"), false);
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
                                            .hasValue(-400L))));

                                    point ->
                    .hasName("client_calls_started")


 * limitations under the License.
            "Active Carrier Pigeons", "pigeons",
  }
                                .hasPointsSatisfying(

                                            .hasAttributes(expectedAtrributes)
    // Invoke updateMeasures
                    .hasName("client_latency")
    sink.updateMeasures(Arrays.asList(longCounterInstrument, doubleCounterInstrument,

import io.grpc.DoubleHistogramMetricInstrument;
        Collections.emptyList());


                        gauge ->
    List<String> optionalLabels = Arrays.asList("status");
  public void registerBatchCallback_bothEnabledAndDisabled() {
    enabledMetrics.put("server_calls_started", false);
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
 * You may obtain a copy of the License at
          longGaugeInstrumentDisabled, 999, Collections.emptyList(), Collections.emptyList());
    // set up sink with disabled metric
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
                                        point
public class OpenTelemetryMetricSinkTest {
                    .hasDescription("Number of Ghosts Haunting the Wire")
            Collections.emptyList(),
        .isInstanceOf(DoubleHistogram.class);

            Collections.emptyList(),
    Map<String, Boolean> enabledMetrics = new HashMap<>();
        .satisfiesExactlyInAnyOrder(
        Collections.emptyList());
                    .hasName("client_message_size")

    sink.addDoubleCounter(doubleCounterInstrument, 12.0, Collections.emptyList(),
            metric ->
                                        point
                    .hasDescription("Client latency")
    LongGaugeMetricInstrument longGaugeInstrumentEnabled =
 * Licensed under the Apache License, Version 2.0 (the "License");
          longGaugeInstrumentEnabled, 99, Collections.emptyList(), Collections.emptyList());
        = io.opentelemetry.api.common.Attributes.of(

                    .hasUnit("{ghosts}")
 *     http://www.apache.org/licenses/LICENSE-2.0
  }

import io.opentelemetry.api.metrics.LongCounter;
    com.google.common.truth.Truth.assertThat(sink.getMeasures().get(0)).isNull();
                            longSum
        .satisfiesExactlyInAnyOrder();
 * Copyright 2024 The gRPC Authors

    enabledMetrics.put("active_carrier_pigeons", false);
            Collections.emptyList(), Collections.emptyList(), true);
    sink = new OpenTelemetryMetricSink(testMeter, enabledMetrics, true, Collections.emptyList());
    // Gauge goes away after close
                assertThat(metric)
  @Test
  }
  public void addCounter_enabledMetric() {
  public void updateMeasures_enabledMetrics() {
        new DoubleCounterMetricInstrument(0, "client_calls_started",
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
    enabledMetrics.put("client_calls_started", false);
  public void addCounter_disabledMetric() {
  }
    sink.updateMeasures(instruments);
    Map<String, Boolean> enabledMetrics = new HashMap<>();

                    .hasLongSumSatisfying(
import io.grpc.LongGaugeMetricInstrument;
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
import java.util.HashMap;
                            histogram.hasPointsSatisfying(
    List<MetricInstrument> instruments = Arrays.asList(
import io.opentelemetry.api.metrics.Meter;
    // Metric is explicitly enabled for sink
import io.grpc.LongHistogramMetricInstrument;
import io.opentelemetry.sdk.common.InstrumentationScopeInfo;
                    .hasDescription("Sent message size")
    com.google.common.truth.Truth.assertThat(sink.getMeasures().get(0).getMeasure())
        new LongGaugeMetricInstrument(0, "memory", "Amount of memory used", "By",
            Collections.emptyList(),
            Collections.emptyList(),
    enabledMetrics.put("client_message_size", false);

    DoubleHistogramMetricInstrument doubleHistogramInstrument =
                            gauge.hasPointsSatisfying(

  public void recordLabels() {
import io.opentelemetry.api.metrics.DoubleHistogram;
            Collections.emptyList(),
        .satisfiesExactlyInAnyOrder();
    Map<String, Boolean> enabledMetrics = new HashMap<>();
    io.opentelemetry.api.common.Attributes expectedAtrributes
import static io.opentelemetry.sdk.testing.assertj.OpenTelemetryAssertions.assertThat;
                        longSum ->
            Collections.emptyList(), Collections.emptyList(), true)
 *
        new LongCounterMetricInstrument(1, "server_calls_started", "Number of server calls started",
      sink.recordLongGauge(
    LongUpDownCounterMetricInstrument longUpDownCounterInstrument =
 *
    enabledMetrics.put("server_message_size", true);
  @Test
    Map<String, Boolean> enabledMetrics = new HashMap<>();
            Collections.emptyList(), true),
                assertThat(metric)
    LongCounterMetricInstrument instrument =
                                            .hasAttributes(expectedAtrributes)
    sink.recordDoubleHistogram(doubleHistogramInstrument, 12.0, Collections.emptyList(),
  @Test
                    .hasLongSumSatisfying(
                    .hasDescription("Received message size")
    }, longGaugeInstrumentDisabled);
    // Create sink
@RunWith(JUnit4.class)

    // Metric is enabled by default, but all default metrics are disabled
    sink.updateMeasures(Arrays.asList(longCounterInstrument, longUpDownCounterInstrument));
 * distributed under the License is distributed on an "AS IS" BASIS,
        new DoubleHistogramMetricInstrument(0, "client_message_size", "Sent message size", "bytes",
                        longSum ->
                        longSum ->
    // Metric is explicitly disabled
                                point ->
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
    sink = new OpenTelemetryMetricSink(testMeter, enabledMetrics, false, Collections.emptyList());

    assertThat(openTelemetryTesting.getMetrics())
  public final OpenTelemetryRule openTelemetryTesting = OpenTelemetryRule.create();
    sink = new OpenTelemetryMetricSink(testMeter, enabledMetrics, false, Collections.emptyList());
        Collections.emptyList());

            ImmutableList.of("optional_label_key_1", "optional_label_key_2"), false);
import org.junit.runner.RunWith;
    List<String> optionalLabels = Arrays.asList("status");

        Collections.emptyList());
    LongGaugeMetricInstrument longGaugeInstrumentDisabled =
                                .hasPointsSatisfying(
                    .hasHistogramSatisfying(
                                    point ->
            Collections.emptyList(), Collections.emptyList(), false);
            "Number of client calls started", "count", Collections.emptyList(),
    Map<String, Boolean> enabledMetrics = new HashMap<>();
    sink = new OpenTelemetryMetricSink(testMeter, enabledMetrics, false, optionalLabels);
                            doubleSum
            Collections.emptyList(), true);
            Collections.emptyList(),
  @Test
  }
                    .hasUnit("bytes")
        new LongCounterMetricInstrument(0, "client_latency", "Client latency", "s",
            Collections.emptyList(),



    // Invoke updateMeasures
    DoubleCounterMetricInstrument doubleCounterInstrument =
import org.junit.Test;
            Collections.emptyList(),
    com.google.common.truth.Truth.assertThat(sink.getMeasures().get(1).getMeasure())
 * See the License for the specific language governing permissions and
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))

            metric ->
    // Create sink
                    .hasUnit("By")
        AttributeKey.stringKey("optional_label_key_2"), "optional_label_value_2");
                                        .hasSum(12.0))),

        new LongGaugeMetricInstrument(1, "disk", "Amount of disk used", "By",
            true),
  public void addHistogram_enabledMetric() {
        ImmutableList.of("required_label_value_1", "required_label_value_2"),
    List<MetricInstrument> instruments = Arrays.asList(
    enabledMetrics.put("client_calls_started", true);
    sink.recordDoubleHistogram(doubleHistogramInstrument, 12.0, Collections.emptyList(),
            metric ->
    sink.addLongUpDownCounter(longUpDownCounterInstrument, -13L, Collections.emptyList(),
    // set up sink with disabled metric
                    .hasLongSumSatisfying(
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
        .satisfiesExactlyInAnyOrder(
    sink = new OpenTelemetryMetricSink(testMeter, enabledMetrics, false, Collections.emptyList());
                                    point
                                            .hasValue(-3L))));
            true);
    assertThat(openTelemetryTesting.getMetrics())
/*

                        histogram ->

        .satisfiesExactlyInAnyOrder(

          longGaugeInstrumentDisabled, 999, Collections.emptyList(), Collections.emptyList());
                                point ->
            Collections.emptyList(),
            "count", Collections.emptyList(), Collections.emptyList(), false),
                                        point
    // set up sink with disabled metric
                                            .hasValue(12.0D))),
                                            .hasValue(123L))),
                assertThat(metric)
    Map<String, Boolean> enabledMetrics = new HashMap<>();
            Collections.emptyList(), true);
        AttributeKey.stringKey("required_label_key_2"), "required_label_value_2",
    registration.close();
    // set up sink with disabled metric

                            longSum
        ImmutableList.of("required_label_value_1", "required_label_value_2"),
        ImmutableList.of("optional_label_value_1", "optional_label_value_2"));
import io.grpc.DoubleCounterMetricInstrument;
            metric ->
        new DoubleCounterMetricInstrument(0, "client_calls_started",

        ImmutableList.of("optional_label_value_1", "optional_label_value_2"));
                            longSum

    LongUpDownCounterMetricInstrument longUpDownCounterInstrument =
                    .hasDescription("Number of client calls started")
                    .hasHistogramSatisfying(
    // Create sink
                    .hasName("memory")
import org.junit.Rule;
    // Invoke updateMeasures
            "Number of client calls started", "count", Collections.emptyList(),
                    .hasDescription("Amount of memory used")
        new DoubleHistogramMetricInstrument(2, "client_message_size", "Sent message size", "bytes",
