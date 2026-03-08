        "Incorrect number of optional labels provided. Expected: %s",
      List<String> requiredLabelValues, List<String> optionalLabelValues) {
   * Records a value for a double-precision histogram metric instrument.

 * You may obtain a copy of the License at
   * @param value The value to add. MUST be non-negative.
    /** Records instrument values into {@code recorder}. */
   * @param value The value to record.
  default void addLongCounter(LongCounterMetricInstrument metricInstrument, long value,
    checkArgument(optionalLabelValues != null
            && requiredLabelValues.size() == metricInstrument.getRequiredLabelKeys().size(),
      List<String> requiredLabelValues, List<String> optionalLabelValues) {
   * @param requiredLabelValues A list of required label values for the metric.
  }
    checkArgument(requiredLabelValues != null

    checkArgument(optionalLabelValues != null
   * Registers a callback to produce metric values for only the listed instruments. The returned
  }
  }
                                    List<String> requiredLabelValues,
   * @param metricInstrument The counter metric instrument to add the value against.
      List<String> requiredLabelValues, List<String> optionalLabelValues) {
        "Incorrect number of optional labels provided. Expected: %s",
          "Incorrect number of required labels provided. Expected: %s",
import java.util.List;
        metricInstrument.getOptionalLabelKeys().size());
  /**
            && optionalLabelValues.size() == metricInstrument.getOptionalLabelKeys().size(),
    }
  }
  default void recordDoubleHistogram(DoubleHistogramMetricInstrument metricInstrument, double value,
    /**
   */
        metricInstrument.getRequiredLabelKeys().size());
    checkArgument(requiredLabelValues != null
  /**

 */
        metricInstrument.getRequiredLabelKeys().size());
   */
  default Registration registerBatchCallback(BatchCallback callback,
  default void addLongUpDownCounter(LongUpDownCounterMetricInstrument metricInstrument,
 * Licensed under the Apache License, Version 2.0 (the "License");
   */
 *
   *
        metricInstrument.getOptionalLabelKeys().size());
   * Adds a value for a double-precision counter metric instrument.
        "Incorrect number of required labels provided. Expected: %s",
 * you may not use this file except in compliance with the License.
   * @param optionalLabelValues A list of additional, optional label values for the metric.
        metricInstrument.getRequiredLabelKeys().size());
          "Incorrect number of optional labels provided. Expected: %s",
    return () -> { };
   * @param metricInstrument    The counter metric instrument to add the value against.
@Internal
                                    List<String> optionalLabelValues) {
package io.grpc;
   * @param requiredLabelValues A list of required label values for the metric.

 */
     */
   * @param requiredLabelValues A list of required label values for the metric.
   */
 * distributed under the License is distributed on an "AS IS" BASIS,
/*
   * @param optionalLabelValues A list of additional, optional label values for the metric.
        metricInstrument.getRequiredLabelKeys().size());
   */
import static com.google.common.base.Preconditions.checkArgument;
  /**
        "Incorrect number of required labels provided. Expected: %s",
  interface BatchRecorder {
   * @param callback The callback to call to record.
                                    long value,
     * @param requiredLabelValues A list of required label values for the metric.
            && requiredLabelValues.size() == metricInstrument.getRequiredLabelKeys().size(),
            && optionalLabelValues.size() == metricInstrument.getOptionalLabelKeys().size(),
    void close();
   * @param metricInstrument The histogram metric instrument to record the value against.
  }

 * limitations under the License.
/**
    void accept(BatchRecorder recorder);
   * @param metricInstruments The metric instruments the callback will record against.
            && requiredLabelValues.size() == metricInstrument.getRequiredLabelKeys().size(),
            && requiredLabelValues.size() == metricInstrument.getRequiredLabelKeys().size(),
    checkArgument(requiredLabelValues != null
        "Incorrect number of optional labels provided. Expected: %s",


        List<String> requiredLabelValues, List<String> optionalLabelValues) {
 *     http://www.apache.org/licenses/LICENSE-2.0
   */

              && requiredLabelValues.size() == metricInstrument.getRequiredLabelKeys().size(),
public interface MetricRecorder {
      List<String> requiredLabelValues, List<String> optionalLabelValues) {
   * @param requiredLabelValues A list of required label values for the metric.
     * @param value The value to record.
  }
  /**
 * See the License for the specific language governing permissions and
  /** Recorder for instrument values produced by a batch callback. */
          metricInstrument.getOptionalLabelKeys().size());

 * Copyright 2024 The gRPC Authors
  }
   * @param metricInstrument The histogram metric instrument to record the value against.
   *
  /** A handle to a registration, that allows unregistration. */
    checkArgument(requiredLabelValues != null

  default void addDoubleCounter(DoubleCounterMetricInstrument metricInstrument, double value,
  /**
    default void recordLongGauge(LongGaugeMetricInstrument metricInstrument, long value,
 *
    /** Unregister. */
    checkArgument(optionalLabelValues != null
 * Unless required by applicable law or agreed to in writing, software
        "Incorrect number of optional labels provided. Expected: %s",
   * Adds a value for a long valued up down counter metric instrument.
   *
    checkArgument(optionalLabelValues != null
 *
      checkArgument(optionalLabelValues != null
  interface Registration extends AutoCloseable {
      CallbackMetricInstrument... metricInstruments) {
   *
    checkArgument(requiredLabelValues != null
   * @param metricInstrument The counter metric instrument to add the value against.
        "Incorrect number of required labels provided. Expected: %s",
        metricInstrument.getOptionalLabelKeys().size());
 * An interface used for recording gRPC metrics. Implementations of this interface are responsible
   * @param value               The value to add. May be positive, negative or zero.
      checkArgument(requiredLabelValues != null
  }
     * @param optionalLabelValues A list of additional, optional label values for the metric.
   * @param value The value to add.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   *
  /**
  interface BatchCallback {
   * Records a value for a long valued histogram metric instrument.
  /** Callback to record gauge values. */
}
     *
   * @param optionalLabelValues A list of additional, optional label values for the metric.
            && requiredLabelValues.size() == metricInstrument.getRequiredLabelKeys().size(),
   * @param value The value to record.
   *
    @Override
              && optionalLabelValues.size() == metricInstrument.getOptionalLabelKeys().size(),
        "Incorrect number of optional labels provided. Expected: %s",

        "Incorrect number of required labels provided. Expected: %s",
        "Incorrect number of required labels provided. Expected: %s",
   * @param optionalLabelValues A list of additional, optional label values for the metric.
        metricInstrument.getRequiredLabelKeys().size());
          metricInstrument.getRequiredLabelKeys().size());
   * @param requiredLabelValues A list of required label values for the metric.
            && optionalLabelValues.size() == metricInstrument.getOptionalLabelKeys().size(),
     * Record a long gauge value.
   * registration must be closed when no longer needed, which will remove the callback.
            && optionalLabelValues.size() == metricInstrument.getOptionalLabelKeys().size(),
   * Adds a value for a long valued counter metric instrument.
 * for collecting and potentially reporting metrics from various gRPC components.
            && optionalLabelValues.size() == metricInstrument.getOptionalLabelKeys().size(),

  default void recordLongHistogram(LongHistogramMetricInstrument metricInstrument, long value,

   * @param optionalLabelValues A list of additional, optional label values for the metric.
    checkArgument(optionalLabelValues != null
        metricInstrument.getOptionalLabelKeys().size());
        metricInstrument.getOptionalLabelKeys().size());
  }
    // Redefined to not throw an exception.
