import io.grpc.MetricInstrument;
   */
    MetricRecorder.super.recordLongHistogram(metricInstrument, value, requiredLabelValues,
      sink.recordLongGauge(metricInstrument, value, requiredLabelValues, optionalLabelValues);
   * @param requiredLabelValues the required label values for the metric.
      int measuresSize = sink.getMeasuresSize();
   * @param metricInstrument the {@link LongCounterMetricInstrument} to record.
        // Measures may need updating in two cases:
   * @param value the value to record. Must be non-negative.
  }
    MetricRecorder.super.addLongUpDownCounter(metricInstrument, value, requiredLabelValues,
   */
      // Registering the callback checked that the instruments were be present in sink.
  @Override
  @VisibleForTesting
import io.grpc.LongHistogramMetricInstrument;
    for (MetricSink sink : metricSinks) {
 *     http://www.apache.org/licenses/LICENSE-2.0
 * you may not use this file except in compliance with the License.
   * Records a long histogram value.
 */

   * Records a long counter value.
  /** Recorder for instrument values produced by a batch callback. */
import com.google.common.annotations.VisibleForTesting;
 * You may obtain a copy of the License at
 *
      BatchRecorder.super.recordLongGauge(metricInstrument, value, requiredLabelValues,
  /**

      }
      sink.addDoubleCounter(metricInstrument, value, requiredLabelValues, optionalLabelValues);
    for (MetricSink sink : metricSinks) {
      // TODO(dnvindhya): Move updating measures logic from sink to here
   * @param metricInstrument the {@link DoubleCounterMetricInstrument} to record.
    MetricRecorder.super.addDoubleCounter(metricInstrument, value, requiredLabelValues,

  }
  @Override
  @Override
      }
  private final List<MetricSink> metricSinks;

      }
      int measuresSize = sink.getMeasuresSize();
    for (MetricSink sink : metricSinks) {
      largestMetricInstrumentIndex =
import io.grpc.MetricRecorder;
      int measuresSize = sink.getMeasuresSize();
  @Override
   * @param value               the value to record. May be positive, negative or zero.
      }
package io.grpc.internal;
  /**
   *
  public void addLongUpDownCounter(LongUpDownCounterMetricInstrument metricInstrument, long value,
import io.grpc.LongUpDownCounterMetricInstrument;
  }
   * @param optionalLabelValues the optional label values for the metric.
      this.sink = checkNotNull(sink, "sink");
   * @param value the value to record.

  public Registration registerBatchCallback(BatchCallback callback,
      int measuresSize = sink.getMeasuresSize();
          Math.max(largestMetricInstrumentIndex, metricInstrument.getIndex());
    for (MetricSink sink : metricSinks) {
 * <p>This class encapsulates the interaction with metric sinks, including updating them with
   * @param requiredLabelValues the required label values for the metric.
import java.util.BitSet;
      List<String> requiredLabelValues, List<String> optionalLabelValues) {
   * @param optionalLabelValues the optional label values for the metric.
   * Records a double counter value.
                                   List<String> requiredLabelValues,
    @Override
    for (MetricSink sink : metricSinks) {
        // 2. When new metric instruments are registered, requiring the sink to accommodate them.
   * @param metricInstrument    the {@link io.grpc.LongUpDownCounterMetricInstrument} to record.
 *
    BitSet allowedInstruments = new BitSet();
   */
    }
        sink.updateMeasures(registry.getMetricInstruments());
   * @param requiredLabelValues the required label values for the metric.
    }
          "Instrument was not listed when registering callback: %s", metricInstrument);
   * Records a double histogram value.
  public void addLongCounter(LongCounterMetricInstrument metricInstrument, long value,
  private final MetricInstrumentRegistry registry;
  /**
  @Override
    this.metricSinks = metricSinks;
 *
  /**
   * @param requiredLabelValues the required label values for the metric.
  MetricRecorderImpl(List<MetricSink> metricSinks, MetricInstrumentRegistry registry) {
    public void recordLongGauge(LongGaugeMetricInstrument metricInstrument, long value,
    MetricRecorder.super.addLongCounter(metricInstrument, value, requiredLabelValues,
        optionalLabelValues);
        // 2. When new metric instruments are registered, requiring the sink to accommodate them.

 * Unless required by applicable law or agreed to in writing, software

        sink.updateMeasures(registry.getMetricInstruments());
        // 2. When new metric instruments are registered, requiring the sink to accommodate them.
   *
import io.grpc.MetricInstrumentRegistry;
        // 1. When the sink is initially created with an empty list of measures.
        registration.close();
 * limitations under the License.
        // 1. When the sink is initially created with an empty list of measures.
    List<MetricSink.Registration> registrations = new ArrayList<>();
      checkArgument(allowedInstruments.get(metricInstrument.getIndex()),
}
    private final MetricSink sink;
                                   List<String> optionalLabelValues) {
import static com.google.common.base.Preconditions.checkArgument;
        // Measures may need updating in two cases:
      sink.addLongCounter(metricInstrument, value, requiredLabelValues, optionalLabelValues);
    MetricRecorder.super.recordDoubleHistogram(metricInstrument, value, requiredLabelValues,
        List<String> requiredLabelValues, List<String> optionalLabelValues) {
import io.grpc.LongCounterMetricInstrument;
 * distributed under the License is distributed on an "AS IS" BASIS,
        // 1. When the sink is initially created with an empty list of measures.
      if (measuresSize <= metricInstrument.getIndex()) {
    return () -> {

   * @param optionalLabelValues the optional label values for the metric.
    }
      List<String> requiredLabelValues, List<String> optionalLabelValues) {
    };
      sink.recordDoubleHistogram(metricInstrument, value, requiredLabelValues, optionalLabelValues);
   *
        optionalLabelValues);
      if (measuresSize <= metricInstrument.getIndex()) {
import io.grpc.DoubleCounterMetricInstrument;
        // 2. When new metric instruments are registered, requiring the sink to accommodate them.
 * monitoring systems by configuring one or more {@link MetricSink}s.
      this.allowedInstruments = checkNotNull(allowedInstruments, "allowedInstruments");
        // 1. When the sink is initially created with an empty list of measures.
          optionalLabelValues);
import io.grpc.CallbackMetricInstrument;
   * Adds a long up down counter value.
   * @param metricInstrument the {@link LongHistogramMetricInstrument} to record.
        sink.updateMeasures(registry.getMetricInstruments());
  static class BatchRecorderImpl implements BatchRecorder {
import io.grpc.DoubleHistogramMetricInstrument;

        sink.updateMeasures(registry.getMetricInstruments());
      List<String> requiredLabelValues, List<String> optionalLabelValues) {
      allowedInstruments.set(metricInstrument.getIndex());
        // 1. When the sink is initially created with an empty list of measures.
    this.registry = registry;
  public void recordLongHistogram(LongHistogramMetricInstrument metricInstrument, long value,

  public void recordDoubleHistogram(DoubleHistogramMetricInstrument metricInstrument, double value,
 * Licensed under the Apache License, Version 2.0 (the "License");
final class MetricRecorderImpl implements MetricRecorder {
        // Measures may need updating in two cases:
        // Measures may need updating in two cases:

      BatchRecorder singleSinkRecorder = new BatchRecorderImpl(sink, allowedInstruments);
   * @param optionalLabelValues the optional label values for the metric.
   */
      registrations.add(sink.registerBatchCallback(

 * the latest set of {@link MetricInstrument}s provided by the {@link MetricInstrumentRegistry}.
    BatchRecorderImpl(MetricSink sink, BitSet allowedInstruments) {
 * Copyright 2024 The gRPC Authors
      CallbackMetricInstrument... metricInstruments) {
    private final BitSet allowedInstruments;
/**
import io.grpc.MetricSink;
        sink.updateMeasures(registry.getMetricInstruments());
    for (MetricSink sink : metricSinks) {
    }
  }
      List<String> requiredLabelValues, List<String> optionalLabelValues) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    }
   * @param value the value to record.
        // Measures may need updating in two cases:
        optionalLabelValues);
      if (measuresSize <= metricInstrument.getIndex()) {
import static com.google.common.base.Preconditions.checkNotNull;
      if (measuresSize <= metricInstrument.getIndex()) {
    }
        // 1. When the sink is initially created with an empty list of measures.
      for (MetricSink.Registration registration : registrations) {
      sink.recordLongHistogram(metricInstrument, value, requiredLabelValues, optionalLabelValues);
/*
      }
        // 2. When new metric instruments are registered, requiring the sink to accommodate them.
    }
        optionalLabelValues);
        sink.updateMeasures(registry.getMetricInstruments());
   * @param requiredLabelValues the required label values for the metric.
 * See the License for the specific language governing permissions and
   * @param metricInstrument the {@link DoubleHistogramMetricInstrument} to record.
          () -> callback.accept(singleSinkRecorder), metricInstruments));
   *
  }

  public void addDoubleCounter(DoubleCounterMetricInstrument metricInstrument, double value,
 *
import io.grpc.LongGaugeMetricInstrument;
      int measuresSize = sink.getMeasuresSize();
   * @param optionalLabelValues the optional label values for the metric.
    for (CallbackMetricInstrument metricInstrument : metricInstruments) {
   */
  /**
  }
        // 2. When new metric instruments are registered, requiring the sink to accommodate them.
 */
      if (measuresSize <= metricInstrument.getIndex()) {
        // Measures may need updating in two cases:
  }
      }
import java.util.ArrayList;
   * @param value the value to record.
    long largestMetricInstrumentIndex = -1;
  @Override
 * Provides a central point  for gRPC components to record metric values. Metrics can be exported to
import java.util.List;

      sink.addLongUpDownCounter(metricInstrument, value, requiredLabelValues, optionalLabelValues);
   *
  }
    }
    }

      }
      int measuresSize = sink.getMeasuresSize();
      if (measuresSize <= largestMetricInstrumentIndex) {
        optionalLabelValues);
