  /**
                                    List<String> optionalLabelValues) {
   * @param metricInstrument    The counter metric instrument identifies metric measure to add.
   * @return Size of metric measures.
import java.util.List;
  }


   */
   * Returns a set of optional label names for metrics that the sink actually wants.
   * @param optionalLabelValues A list of additional, optional label values for the metric.
 * distributed under the License is distributed on an "AS IS" BASIS,
   *
   * @param callback The callback to call to record.
  /**
   * @param metricInstrument The histogram metric instrument identifies metric measure to record.
   * @param metricInstrument The histogram metric instrument identifies metric measure to record.
  Set<String> getOptionalLabels();
   *
      CallbackMetricInstrument... metricInstruments) {
   * @param value The value to record. MUST be non-negative.
 * limitations under the License.
  /**
   */
  default void addLongUpDownCounter(LongUpDownCounterMetricInstrument metricInstrument, long value,
   */

  /**
   * instrument.
  default Registration registerBatchCallback(Runnable callback,
   */
    return () -> { };
   *
      List<String> requiredLabelValues, List<String> optionalLabelValues) {
   *
   *
  }
/*
  }
   * @param optionalLabelValues A list of additional, optional label values for the metric.
public interface MetricSink {
  int getMeasuresSize();
   * @param value The value to record.
   *
   * @param value The value to record.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * @param metricInstrument The counter metric instrument identifies metric measure to add.
  }



  void updateMeasures(List<MetricInstrument> instruments);


/**
 */
  }
   * Record a long gauge value.
   * instrument.
 * See the License for the specific language governing permissions and
   * Adds a value for a long valued counter metric associated with specified metric instrument.
@Internal
   * @param optionalLabelValues A list of additional, optional label values for the metric.

   */
   * @param value The value to record.
 * Unless required by applicable law or agreed to in writing, software


   * Registers a callback to produce metric values for only the listed instruments. The returned
   * Adds a value for a long valued up down counter metric associated with specified metric
  /**
   * @return A set of enabled metric names.
   * @param metricInstruments The metric instruments the callback will record against.
  Map<String, Boolean> getEnabledMetrics();
   *
   * Records a value for a long valued histogram metric associated with specified metric
   * instrument.
  /**
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
  /**
  /**

   * @param requiredLabelValues A list of required label values for the metric.
      List<String> requiredLabelValues, List<String> optionalLabelValues){
}
   * @param optionalLabelValues A list of additional, optional label values for the metric.
 *
  default void recordLongHistogram(LongHistogramMetricInstrument metricInstrument, long value,
  interface Registration extends MetricRecorder.Registration {}
 * An internal interface representing a receiver or aggregator of gRPC metrics data.
      List<String> requiredLabelValues, List<String> optionalLabelValues) {
   * based on registered metrics (via MetricInstrumentRegistry) and are ordered according to their
import java.util.Map;
   */
  default void recordDoubleHistogram(DoubleHistogramMetricInstrument metricInstrument, double value,
   * @return A set of optional label names.
   * @param requiredLabelValues A list of required label values for the metric.
   *
   * Returns size of metric measures used to record metric values. These measures are created
   * @param optionalLabelValues A list of additional, optional label values for the metric.
  default void addLongCounter(LongCounterMetricInstrument metricInstrument, long value,
  default void addDoubleCounter(DoubleCounterMetricInstrument metricInstrument, double value,
 * Copyright 2024 The gRPC Authors
   * Returns a set of names for the metrics that are currently enabled or disabled.
  default void recordLongGauge(LongGaugeMetricInstrument metricInstrument, long value,
   * @param value The value to record.
   *
   * @param value               The value to record. May be positive, negative or zero.
   * @param metricInstrument The counter metric instrument identifies metric measure to add.
  }
 * You may obtain a copy of the License at
   */


 *     http://www.apache.org/licenses/LICENSE-2.0
                                    List<String> requiredLabelValues,
   * @param requiredLabelValues A list of required label values for the metric.
   * Records a value for a double-precision histogram metric associated with specified metric

   *
 * you may not use this file except in compliance with the License.
  /**
package io.grpc;
   */
import java.util.Set;
  /**
 */
  }
   * @param requiredLabelValues A list of required label values for the metric.
   * @param requiredLabelValues A list of required label values for the metric.
   * @param optionalLabelValues A list of additional, optional label values for the metric.
   * registration must be closed when no longer needed, which will remove the callback.
   */
   * Adds a value for a double-precision counter associated with specified metric instrument.
                              List<String> requiredLabelValues, List<String> optionalLabelValues) {
   * @param requiredLabelValues A list of required label values for the metric.
      List<String> requiredLabelValues, List<String> optionalLabelValues) {
 *
   * registration sequence.
   */
