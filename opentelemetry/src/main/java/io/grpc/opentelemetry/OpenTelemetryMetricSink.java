  @Override
    }

      boolean disableDefaultMetrics, List<String> optionalLabels) {

import com.google.common.collect.ImmutableSet;
              .setDescription(description)
    return instrument.isEnableByDefault() && !disableDefaultMetrics;

    }
  }
  private final Map<String, Boolean> enableMetrics;
    }
import io.grpc.LongUpDownCounterMetricInstrument;
  @Override
        metricInstrument.getOptionalLabelKeys(), requiredLabelValues, optionalLabelValues,
  public void updateMeasures(List<MetricInstrument> instruments) {
        break; // or (i+1) would overflow
      List<String> requiredLabelValues, List<String> optionalLabelValues) {
 *
    if (instrumentData == null) {
 *     http://www.apache.org/licenses/LICENSE-2.0
import com.google.common.annotations.VisibleForTesting;
      return optionalLabelsIndices;
  @Override
  public void addLongUpDownCounter(LongUpDownCounterMetricInstrument metricInstrument, long value,
    }
              .build();
              .setUnit(unit)
    return enableMetrics;
    BatchCallback closeable = openTelemetryMeter.batchCallback(
  @Override
        } else if (instrument instanceof DoubleHistogramMetricInstrument) {
      List<String> requiredLabelValues, List<String> optionalLabelValues, BitSet bitSet) {
    MeasuresData instrumentData = measures.get(metricInstrument.getIndex());
              .setDescription(description)
        instrumentData.getOptionalLabelsBitSet());
      if (!(instrumentData.getMeasure() instanceof ObservableMeasurement)) {
      }
        continue;

import io.grpc.MetricInstrument;
      List<MeasuresData> newMeasures = new ArrayList<>(instruments.size());
    Attributes attributes = createAttributes(metricInstrument.getRequiredLabelKeys(),
        } else if (instrument instanceof LongHistogramMetricInstrument) {
        instrumentData.getOptionalLabelsBitSet());
        }
          // initialize an empty list
              .setUnit(unit)
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      // Disabled metric

          openTelemetryMeasure = openTelemetryMeter.counterBuilder(name)
    counter.add(value, attributes);

      this.optionalLabelsIndices = optionalLabelsIndices;
    LongHistogram histogram = (LongHistogram) instrumentData.getMeasure();
        if (optionalLabels.isEmpty()) {
        instrumentData.getOptionalLabelsBitSet());
        metricInstrument.getOptionalLabelKeys(), requiredLabelValues, optionalLabelValues,
      return;
  }
      // Disabled metric
              bitSet.set(j);
    if (instrumentData == null) {
    Boolean explicitlyEnabled = enableMetrics.get(instrument.getName());

  private final Object lock = new Object();
    this.disableDefaultMetrics = disableDefaultMetrics;
    synchronized (lock) {
    }
    }
    List<ObservableMeasurement> measurements = new ArrayList<>(metricInstruments.length);
        continue;
    MeasuresData instrumentData = measures.get(metricInstrument.getIndex());
              .setUnit(unit)
        metricInstrument.getOptionalLabelKeys(), requiredLabelValues, optionalLabelValues,
  @Override
          newMeasures.add(null);
            }
        int index = instrument.getIndex();
    Attributes attributes = createAttributes(metricInstrument.getRequiredLabelKeys(),
 * You may obtain a copy of the License at
    final Object measure;
import io.grpc.LongGaugeMetricInstrument;

      List<String> requiredLabelValues, List<String> optionalLabelValues) {
              .setDescription(description)
        if (!shouldEnableMetric(instrument)) {
import io.grpc.DoubleHistogramMetricInstrument;
      measures = newMeasures;
        String name = instrument.getName();
        MetricInstrument instrument = instruments.get(i);
  }
  }
  public int getMeasuresSize() {
    MeasuresData instrumentData = measures.get(metricInstrument.getIndex());
    LongUpDownCounter counter = (LongUpDownCounter) instrumentData.getMeasure();
    // Required Labels
        } else if (instrument instanceof LongGaugeMetricInstrument) {

  @Override
              .build();

  }
    Attributes attributes = createAttributes(metricInstrument.getRequiredLabelKeys(),
      List<String> requiredLabelValues, List<String> optionalLabelValues) {
import static com.google.common.base.Preconditions.checkNotNull;
  public Set<String> getOptionalLabels() {
          }
  private static final Logger logger = Logger.getLogger(OpenTelemetryMetricSink.class.getName());
        String description = instrument.getDescription();
  public void recordDoubleHistogram(DoubleHistogramMetricInstrument metricInstrument, double value,
              .build();
              .setDescription(description)
}
    DoubleCounter counter = (DoubleCounter) instrumentData.getMeasure();
/*
    MeasuresData(BitSet optionalLabelsIndices, Object measure) {
  public void addLongCounter(LongCounterMetricInstrument metricInstrument, long value,
    counter.add(value, attributes);
      if (instrumentData == null) {
    this.openTelemetryMeter = checkNotNull(meter, "meter");
  OpenTelemetryMetricSink(Meter meter, Map<String, Boolean> enableMetrics,
 * you may not use this file except in compliance with the License.
    MeasuresData instrumentData = measures.get(metricInstrument.getIndex());

    return optionalLabels;
    final BitSet optionalLabelsIndices;
          continue;
        instrumentData.getOptionalLabelsBitSet());
final class OpenTelemetryMetricSink implements MetricSink {

    Attributes attributes = createAttributes(metricInstrument.getRequiredLabelKeys(),
      newMeasures.addAll(measures);
import java.util.List;
    if (explicitlyEnabled != null) {
    for (int i = 0; i < requiredLabelKeys.size(); i++) {
import io.opentelemetry.api.metrics.LongHistogram;
  public void addDoubleCounter(DoubleCounterMetricInstrument metricInstrument, double value,
import java.util.logging.Level;
  public Registration registerBatchCallback(Runnable callback,
      return Collections.unmodifiableList(measures);
import io.grpc.DoubleCounterMetricInstrument;
        } else if (instrument instanceof LongUpDownCounterMetricInstrument) {
          for (int j = 0; j < labels.size(); j++) {
              .setUnit(unit)
      List<String> requiredLabelValues, List<String> optionalLabelValues) {
              .setUnit(unit)
    if (instrumentData == null) {
 * Copyright 2024 The gRPC Authors
    for (int i = bitSet.nextSetBit(0); i >= 0; i = bitSet.nextSetBit(i + 1)) {
  List<MeasuresData> getMeasures() {
    DoubleHistogram histogram = (DoubleHistogram) instrumentData.getMeasure();
      return;
 * Licensed under the Apache License, Version 2.0 (the "License");
    public Object getMeasure() {
    counter.add(value, attributes);
        BitSet bitSet = new BitSet(instrument.getOptionalLabelKeys().size());
    gauge.record(value, attributes);
    ObservableLongMeasurement gauge = (ObservableLongMeasurement) instrumentData.getMeasure();
import io.opentelemetry.api.metrics.LongUpDownCounter;
        }
 * limitations under the License.
    }
    histogram.record(value, attributes);
          List<String> labels = instrument.getOptionalLabelKeys();
    // Optional labels
          openTelemetryMeasure = openTelemetryMeter.counterBuilder(name)
    if (instrumentData == null) {
      MeasuresData instrumentData = measures.get(metricInstrument.getIndex());
              .ofDoubles()
    return builder.build();
          openTelemetryMeasure = openTelemetryMeter.histogramBuilder(name)
                                   List<String> optionalLabelValues) {
        logger.log(Level.FINE, "Unsupported metric instrument type : {0} {1}",
  private volatile List<MeasuresData> measures = new ArrayList<>();


        callback, first, measurements.toArray(new ObservableMeasurement[0]));

  private boolean shouldEnableMetric(MetricInstrument instrument) {
import java.util.logging.Logger;
    MeasuresData instrumentData = measures.get(metricInstrument.getIndex());
import io.opentelemetry.api.metrics.DoubleCounter;
              .build();
import io.opentelemetry.api.metrics.LongCounter;
      if (measures.size() >= instruments.size()) {
    if (measurements.isEmpty()) {
        if (instrument instanceof DoubleCounterMetricInstrument) {
        // Check if the metric is disabled
        Object openTelemetryMeasure;
  public void recordLongGauge(LongGaugeMetricInstrument metricInstrument, long value,
    }
  @Override
import io.grpc.CallbackMetricInstrument;
      return;
          openTelemetryMeasure = null;
      // Disabled metric

      }
              .ofLongs()
            if (optionalLabels.contains(labels.get(j))) {
    MeasuresData instrumentData = measures.get(metricInstrument.getIndex());
import io.grpc.LongCounterMetricInstrument;
  private final Meter openTelemetryMeter;

 * See the License for the specific language governing permissions and
      }
  }
  }
import java.util.ArrayList;

    this.enableMetrics = ImmutableMap.copyOf(enableMetrics);
              .build();
  @Override

        } else {

              .setUnit(unit)
      return () -> { };
              .buildObserver();
import io.opentelemetry.api.metrics.ObservableMeasurement;
  }

    LongCounter counter = (LongCounter) instrumentData.getMeasure();
        newMeasures.add(index, new MeasuresData(bitSet, openTelemetryMeasure));
import java.util.BitSet;
        metricInstrument.getOptionalLabelKeys(), requiredLabelValues, optionalLabelValues,
              .setDescription(description)
      return;
    histogram.record(value, attributes);
      }
  }
      return;

    if (instrumentData == null) {

      // Reuse existing measures
 *
    this.optionalLabels = ImmutableSet.copyOf(optionalLabels);
  }
 *

      // Disabled metric

                                   List<String> requiredLabelValues,
      List<String> requiredLabelValues, List<String> optionalLabelValues) {
      // Disabled metric
  public void recordLongHistogram(LongHistogramMetricInstrument metricInstrument, long value,
 */
import io.grpc.MetricSink;

        }
              .setDescription(description)
        metricInstrument.getOptionalLabelKeys(), requiredLabelValues, optionalLabelValues,
  }
  private final Set<String> optionalLabels;
        // Disabled metric
      }
    public BitSet getOptionalLabelsBitSet() {
import io.opentelemetry.api.common.AttributesBuilder;
    ObservableMeasurement first = measurements.get(0);
    return measures.size();

import java.util.Collections;
        String unit = instrument.getUnit();
    }
          openTelemetryMeasure = openTelemetryMeter.upDownCounterBuilder(name)
      List<String> optionalLabelKeys,
  }
        } else if (instrument instanceof LongCounterMetricInstrument) {

  static final class MeasuresData {
import io.opentelemetry.api.metrics.ObservableLongMeasurement;
    }
      return explicitlyEnabled;
              .ofLongs()
          logger.log(Level.FINE, "Unsupported metric instrument type : {0}", instrument);
import com.google.common.collect.ImmutableMap;
        } else {
    }
        instrumentData.getOptionalLabelsBitSet());
import io.opentelemetry.api.metrics.Meter;
import java.util.Map;
import io.opentelemetry.api.metrics.BatchCallback;
          // Adding null measure for disabled Metric
  }
        metricInstrument.getOptionalLabelKeys(), requiredLabelValues, optionalLabelValues,
    if (instrumentData == null) {
      return;
    AttributesBuilder builder = Attributes.builder();

    }
import io.opentelemetry.api.metrics.DoubleHistogram;
          openTelemetryMeasure = openTelemetryMeter.histogramBuilder(name)
        // Already up-to-date
import java.util.Set;
      measurements.add((ObservableMeasurement) instrumentData.getMeasure());
    Attributes attributes = createAttributes(metricInstrument.getRequiredLabelKeys(),
  private Attributes createAttributes(List<String> requiredLabelKeys,
import io.grpc.LongHistogramMetricInstrument;
    return closeable::close;
      return measure;
        return;
 * Unless required by applicable law or agreed to in writing, software
  private final boolean disableDefaultMetrics;
      for (int i = measures.size(); i < instruments.size(); i++) {
    }
  }
          openTelemetryMeasure = openTelemetryMeter.gaugeBuilder(name)
  public Map<String, Boolean> getEnabledMetrics() {
      CallbackMetricInstrument... metricInstruments) {
  @Override
      this.measure = measure;
  }
        instrumentData.getOptionalLabelsBitSet());
      builder.put(requiredLabelKeys.get(i), requiredLabelValues.get(i));
      builder.put(optionalLabelKeys.get(i), optionalLabelValues.get(i));
  @VisibleForTesting
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
            new Object[] {metricInstrument, instrumentData.getMeasure().getClass()});
    }
  @Override

  @Override

    synchronized (lock) {
import io.opentelemetry.api.common.Attributes;
    }
    Attributes attributes = createAttributes(metricInstrument.getRequiredLabelKeys(),
    measurements.remove(0);
    for (CallbackMetricInstrument metricInstrument: metricInstruments) {
      if (i == Integer.MAX_VALUE) {
package io.grpc.opentelemetry;
    }
      // Disabled metric
