    synchronized (lock) {
    int newInstrumentsCapacity = metricInstruments.length + INITIAL_INSTRUMENT_CAPACITY;
      }
  }
    checkNotNull(description, "description");
  /**
    checkNotNull(unit, "unit");
      int index = nextAvailableMetricIndex;
      }
 * You may obtain a copy of the License at
  /**
      }
   * @return the newly created DoubleHistogramMetricInstrument
        throw new IllegalStateException("Metric with name " + name + " already exists");
        throw new IllegalStateException("Metric with name " + name + " already exists");
      nextAvailableMetricIndex += 1;
    metricInstruments = resizedMetricInstruments;
import java.util.Set;
      metricInstruments[index] = instrument;
 * limitations under the License.
   * @param enableByDefault whether the metric should be enabled by default
      LongCounterMetricInstrument instrument = new LongCounterMetricInstrument(
      metricInstruments[index] = instrument;
      if (registeredMetricNames.contains(name)) {
          enableByDefault);
    checkNotNull(unit, "unit");
  @GuardedBy("lock")
import com.google.common.annotations.VisibleForTesting;
   */
      if (index + 1 == metricInstruments.length) {
   * @return the newly created LongHistogramMetricInstrument


   * Returns a list of registered metric instruments.
   * @param name the name of the metric

      List<String> requiredLabelKeys, List<String> optionalLabelKeys, boolean enableByDefault) {
    checkNotNull(optionalLabelKeys, "optionalLabelKeys");
      return instrument;
    checkNotNull(requiredLabelKeys, "requiredLabelKeys");
    checkNotNull(optionalLabelKeys, "optionalLabelKeys");
 */
      if (index + 1 == metricInstruments.length) {
  }
    }
   * @return the newly created LongGaugeMetricInstrument
      return instrument;
          index, name, description, unit, requiredLabelKeys, optionalLabelKeys,
      registeredMetricNames.add(name);
      nextAvailableMetricIndex += 1;
    }
      return instrument;
  MetricInstrumentRegistry() {}
      return instrument;
      metricInstruments[index] = instrument;
  /**
   * @param name              the name of the metric
      }
    checkNotNull(unit, "unit");
  private final Set<String> registeredMetricNames = new HashSet<>();
    checkNotNull(optionalLabelKeys, "optionalLabelKeys");
   * @throws IllegalStateException if a metric with the same name already exists
    synchronized (lock) {
   */
      if (registeredMetricNames.contains(name)) {
   * @param optionalLabelKeys a list of optional label keys
    checkArgument(!Strings.isNullOrEmpty(name), "missing metric name");
   * @param enableByDefault whether the metric should be enabled by default
      }
  public static synchronized MetricInstrumentRegistry getDefaultRegistry() {
          index, name, description, unit, requiredLabelKeys, optionalLabelKeys,
      metricInstruments[index] = instrument;
        throw new IllegalStateException("Metric with name " + name + " already exists");
  public LongHistogramMetricInstrument registerLongHistogram(String name,
   * @param requiredLabelKeys a list of required label keys
}
   * @param name the name of the metric
      if (index + 1 == metricInstruments.length) {
   * Registers a new Long Up Down Counter metric instrument.
      String description, String unit, List<String> requiredLabelKeys,
  /**
   * @param requiredLabelKeys a list of required label keys
        throw new IllegalStateException("Metric with name " + name + " already exists");
 * distributed under the License is distributed on an "AS IS" BASIS,
   * Registers a new Long Histogram metric instrument.
  @GuardedBy("lock")
      if (index + 1 == metricInstruments.length) {
   * @param description a description of the metric
  public List<MetricInstrument> getMetricInstruments() {
    synchronized (lock) {
      int index = nextAvailableMetricIndex;
                                                                     String description,
   */
  public LongCounterMetricInstrument registerLongCounter(String name,
  /**
    checkArgument(!Strings.isNullOrEmpty(name), "missing metric name");
  }
  }
        resizeMetricInstruments();
    }
      if (registeredMetricNames.contains(name)) {
      int index = nextAvailableMetricIndex;
 * A registry for globally registered metric instruments.
    synchronized (lock) {
   * @param unit the unit of measurement for the metric
    checkArgument(!Strings.isNullOrEmpty(name), "missing metric name");
import static com.google.common.base.Preconditions.checkNotNull;
   * Registers a new Double Histogram metric instrument.
      if (registeredMetricNames.contains(name)) {
   * @param unit the unit of measurement for the metric
  private final Object lock = new Object();
   * @param requiredLabelKeys a list of required label keys
   * @param enableByDefault whether the metric should be enabled by default
/*
  /**
   * @param requiredLabelKeys a list of required label keys
   * @param unit the unit of measurement for the metric
    return instance;

    }
    }
   * @return the newly created DoubleCounterMetricInstrument
   * @param enableByDefault whether the metric should be enabled by default
   * @return the newly created LongUpDownCounterMetricInstrument
   * @param description a description of the metric
      if (index + 1 == metricInstruments.length) {
          index, name, description, unit, bucketBoundaries, requiredLabelKeys,
          enableByDefault);
      List<String> optionalLabelKeys, boolean enableByDefault) {
   * @param requiredLabelKeys a list of required label keys
      LongGaugeMetricInstrument instrument = new LongGaugeMetricInstrument(
   * @throws IllegalStateException if a metric with the same name already exists
        resizeMetricInstruments();
  private MetricInstrument[] metricInstruments =
import java.util.Arrays;
      // TODO(dnvindhya): add limit for number of optional labels allowed
   */
    checkNotNull(description, "description");
          Arrays.asList(Arrays.copyOfRange(metricInstruments, 0, nextAvailableMetricIndex)));
          enableByDefault);
    checkNotNull(requiredLabelKeys, "requiredLabelKeys");
   * @param unit              the unit of measurement for the metric
      if (registeredMetricNames.contains(name)) {
    checkNotNull(unit, "unit");
  @VisibleForTesting
   * @param unit the unit of measurement for the metric
  @GuardedBy("lock")
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * you may not use this file except in compliance with the License.
      List<String> optionalLabelKeys, boolean enableByDefault) {
  /**
      return instrument;
      nextAvailableMetricIndex += 1;
      }
 *
    checkNotNull(requiredLabelKeys, "requiredLabelKeys");
    checkNotNull(unit, "unit");
    MetricInstrument[] resizedMetricInstruments = Arrays.copyOf(metricInstruments,
  public LongGaugeMetricInstrument registerLongGauge(String name, String description,
    checkNotNull(unit, "unit");
   * @return the newly created LongCounterMetricInstrument
 * See the License for the specific language governing permissions and
      }
   * @param optionalLabelKeys a list of optional label keys
        resizeMetricInstruments();
          index, name, description, unit, requiredLabelKeys, optionalLabelKeys,
  public DoubleCounterMetricInstrument registerDoubleCounter(String name,
import static com.google.common.base.Preconditions.checkArgument;

   * Registers a new Long Counter metric instrument.

    checkNotNull(description, "description");
   * @throws IllegalStateException if a metric with the same name already exists
      int index = nextAvailableMetricIndex;
 *     http://www.apache.org/licenses/LICENSE-2.0
   * @throws IllegalStateException if a metric with the same name already exists
public final class MetricInstrumentRegistry {
      }
      String description, String unit, List<String> requiredLabelKeys,
      String unit, List<String> requiredLabelKeys, List<String> optionalLabelKeys, boolean
   *
   * @param description a description of the metric
    }
    checkNotNull(optionalLabelKeys, "optionalLabelKeys");
   * @param unit the unit of measurement for the metric
   * Registers a new Long Gauge metric instrument.
      List<String> optionalLabelKeys, boolean enableByDefault) {
          optionalLabelKeys,
                                                                     boolean enableByDefault) {
   * Returns the default metric instrument registry.
    synchronized (lock) {
import java.util.List;
    checkArgument(!Strings.isNullOrEmpty(name), "missing metric name");
  private static MetricInstrumentRegistry instance;
  }
 * Licensed under the Apache License, Version 2.0 (the "License");
      return instrument;
   *
   * @param enableByDefault   whether the metric should be enabled by default
      }
    checkNotNull(requiredLabelKeys, "requiredLabelKeys");
   *
import com.google.common.base.Strings;
    synchronized (lock) {
      String description, String unit, List<Double> bucketBoundaries,
        newInstrumentsCapacity);
  private int nextAvailableMetricIndex;
    checkNotNull(requiredLabelKeys, "requiredLabelKeys");
   * @param optionalLabelKeys a list of optional label keys
 */
      nextAvailableMetricIndex += 1;
      registeredMetricNames.add(name);
 * Copyright 2024 The gRPC Authors
        throw new IllegalStateException("Metric with name " + name + " already exists");
   * Registers a new Double Counter metric instrument.
      if (index + 1 == metricInstruments.length) {
    checkNotNull(description, "description");
                                                                     List<String> optionalLabelKeys,
    checkNotNull(requiredLabelKeys, "requiredLabelKeys");
    checkNotNull(optionalLabelKeys, "optionalLabelKeys");
    synchronized (lock) {
      new MetricInstrument[INITIAL_INSTRUMENT_CAPACITY];
  private void resizeMetricInstruments() {
      }
 * Unless required by applicable law or agreed to in writing, software
                                                                     List<String> requiredLabelKeys,
    checkNotNull(optionalLabelKeys, "optionalLabelKeys");
      LongUpDownCounterMetricInstrument instrument = new LongUpDownCounterMetricInstrument(

      return Collections.unmodifiableList(
  public DoubleHistogramMetricInstrument registerDoubleHistogram(String name,
      instance = new MetricInstrumentRegistry();
   * @param name the name of the metric

      int index = nextAvailableMetricIndex;
          optionalLabelKeys,
  }
   * @param description       a description of the metric


    // Increase the capacity of the metricInstruments array by INITIAL_INSTRUMENT_CAPACITY
        throw new IllegalStateException("Metric with name " + name + " already exists");
    }

      }
    checkArgument(!Strings.isNullOrEmpty(name), "missing metric name");
   * @param bucketBoundaries recommended set of explicit bucket boundaries for the histogram
   */
      DoubleHistogramMetricInstrument instrument = new DoubleHistogramMetricInstrument(
   *
      nextAvailableMetricIndex += 1;
 *
   * @param bucketBoundaries recommended set of explicit bucket boundaries for the histogram
   * @param description a description of the metric
   * @param optionalLabelKeys a list of optional label keys
 *
        resizeMetricInstruments();
   *
  public LongUpDownCounterMetricInstrument registerLongUpDownCounter(String name,
      enableByDefault) {
      registeredMetricNames.add(name);
import java.util.Collections;
          enableByDefault);
      registeredMetricNames.add(name);
          index, name, description, unit, requiredLabelKeys, optionalLabelKeys,
      LongHistogramMetricInstrument instrument = new LongHistogramMetricInstrument(
   */
   * @throws IllegalStateException if a metric with the same name already exists
   * @param requiredLabelKeys a list of required label keys

    if (instance == null) {
          enableByDefault);
    checkNotNull(description, "description");
   */
        resizeMetricInstruments();
    }
  static final int INITIAL_INSTRUMENT_CAPACITY = 5;
      metricInstruments[index] = instrument;
  }
   * @param name the name of the metric
import com.google.errorprone.annotations.concurrent.GuardedBy;
  /**
    checkNotNull(bucketBoundaries, "bucketBoundaries");
    checkArgument(!Strings.isNullOrEmpty(name), "missing metric name");
      nextAvailableMetricIndex += 1;
      }
   * @throws IllegalStateException if a metric with the same name already exists
      registeredMetricNames.add(name);
        resizeMetricInstruments();

package io.grpc;
    checkNotNull(bucketBoundaries, "bucketBoundaries");
   * @param optionalLabelKeys a list of optional label keys
  @GuardedBy("lock")
      if (registeredMetricNames.contains(name)) {
                                                                     String unit,
   * @param enableByDefault whether the metric should be enabled by default

      int index = nextAvailableMetricIndex;
@Internal
  }
      String description, String unit, List<Long> bucketBoundaries, List<String> requiredLabelKeys,
   */
      metricInstruments[index] = instrument;
  }
   * @param description a description of the metric
   *
    checkNotNull(description, "description");
   * @param name the name of the metric
          index, name, description, unit, bucketBoundaries, requiredLabelKeys,
import java.util.HashSet;
   * @param optionalLabelKeys a list of optional label keys
      registeredMetricNames.add(name);

/**
          enableByDefault);
      DoubleCounterMetricInstrument instrument = new DoubleCounterMetricInstrument(
