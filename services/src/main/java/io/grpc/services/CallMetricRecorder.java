   *
   *

    if (disabled || !MetricRecorderHelper.isCpuOrApplicationUtilizationValid(value)) {

    disabled = true;
  private volatile boolean disabled;
    return this;
      return this;
  /**
      new AtomicReference<>();
   * <p>A latter record will overwrite its former name-sakes.
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/6012")
   * outside the valid range are ignored. If RPC has already finished, this method is no-op.
  private final AtomicReference<ConcurrentHashMap<String, Double>> requestCostMetrics =
   * @return this recorder object

   *

  Map<String, Double> finalizeAndDump() {
    qps = value;
      // to create these maps that might be discarded.
   * Returns the call metric recorder attached to the current {@link Context}.  If there is none,
   * Records a call metric measurement for request cost.
   * @since 1.47.0

  public CallMetricRecorder recordQpsMetric(double value) {
 *     http://www.apache.org/licenses/LICENSE-2.0

   *
 * Licensed under the Apache License, Version 2.0 (the "License");
    return this;
    return recorder != null ? recorder : NOOP;
   * @return this recorder object
   *
   * Records a call metric measurement for memory utilization in the range [0, 1]. Values outside
    }
    }
   * @since 1.23.0
import java.util.concurrent.atomic.AtomicReference;
  public CallMetricRecorder recordCpuUtilizationMetric(double value) {
   * this method is no-op.
   */
  public CallMetricRecorder recordUtilizationMetric(String name, double value) {
  }
  @InlineMe(replacement = "this.recordRequestCostMetric(name, value)")


import javax.annotation.concurrent.ThreadSafe;
   *     This method will be removed in the future.
 * you may not use this file except in compliance with the License.
    }
    }
   *
    }

   *
      savedNamedMetrics = Collections.emptyMap();
    Map<String, Double> savedRequestCostMetrics = finalizeAndDump();

    if (requestCostMetrics.get() == null) {
   * @return this recorder object
      savedUtilizationMetrics = Collections.emptyMap();
    if (disabled || !MetricRecorderHelper.isUtilizationValid(value)) {
  }
   * values.
      return this;
   * @since 1.47.0
  /**
   * Records a call metric measurement for request cost.

   */
    }
  /**
   *
    return new MetricReport(cpuUtilizationMetric, applicationUtilizationMetric,
    }
import io.grpc.Context;
      return this;
  }
  public CallMetricRecorder recordNamedMetric(String name, double value) {
    return Collections.unmodifiableMap(savedMetrics);
      return this;
   *
   */
    if (utilizationMetrics.get() == null) {
    namedMetrics.get().put(name, value);
  public CallMetricRecorder recordRequestCostMetric(String name, double value) {
 *
   * range are ignored. If RPC has already finished, this method is no-op.
   * @return this recorder object
  private final AtomicReference<ConcurrentHashMap<String, Double>> utilizationMetrics =
  static final Context.Key<CallMetricRecorder> CONTEXT_KEY =
  public CallMetricRecorder recordApplicationUtilizationMetric(double value) {
 */

import com.google.common.annotations.VisibleForTesting;
   * returns a no-op recorder.

  /**
   * @return this recorder object
  }
    return this;
   *
   * <p>A latter record will overwrite its former name-sakes.
      return this;
   * @return this recorder object
    applicationUtilizationMetric = value;
  MetricReport finalizeAndDump2() {
    }
    }
      return Collections.emptyMap();
    return this;
  }
   *
  private static final CallMetricRecorder NOOP = new CallMetricRecorder().disable();
  @VisibleForTesting
   * @return a map containing all saved metric name-value pairs.
public final class CallMetricRecorder {
   *
  private final AtomicReference<ConcurrentHashMap<String, Double>> namedMetrics =
   * @return this recorder object
   * Returns all save metric values. No more metric values will be recorded after this method is
   *
    }
   * If RPC has already finished, this method is no-op.
  private double eps = 0;

   *
   * @return a per-request ORCA reports containing all saved metrics.
   * Returns all request cost metric values. No more metric values will be recorded after this
        Collections.unmodifiableMap(savedNamedMetrics)
 * Copyright 2019 The gRPC Authors
    }

    eps = value;
   * <p>A latter record will overwrite its former name-sakes.
    Map<String, Double> savedMetrics = requestCostMetrics.get();
    requestCostMetrics.get().put(name, value);
 * You may obtain a copy of the License at
   *
import io.grpc.ExperimentalApi;
   * @since 1.47.0
   * @return this recorder object
  public CallMetricRecorder recordEpsMetric(double value) {
      return this;
   * Records a call metric measurement for queries per second (qps) in the range [0, inf). Values
   */
  @Deprecated
    cpuUtilizationMetric = value;
   * Records a call metric measurement for errors per second (eps) in the range [0, inf). Values
      return this;
    if (disabled || !MetricRecorderHelper.isUtilizationValid(value)) {
    if (disabled) {
    CallMetricRecorder recorder = CONTEXT_KEY.get();
 */
   * valid range are ignored. If RPC has already finished, this method is no-op.
      new AtomicReference<>();
}
   * handler was called.  If it is called from a different thread, the Context must be propagated to
   */
   *
   * called. Calling this method multiple times returns the same collection of metric values.
   * If RPC has already finished, this method is no-op.

  /**
    utilizationMetrics.get().put(name, value);
  private CallMetricRecorder disable() {
   */
    if (namedMetrics.get() == null) {
   * <p>A latter record will overwrite its former name-sakes.
   * Records an application-specific opaque custom metric measurement. If RPC has already finished,
   * Records a call metric measurement for utilization in the range [0, 1]. Values outside the valid
  }
        memoryUtilizationMetric, qps, eps, Collections.unmodifiableMap(savedRequestCostMetrics),
      requestCostMetrics.compareAndSet(null, new ConcurrentHashMap<String, Double>());
import java.util.concurrent.ConcurrentHashMap;
/*
   * <p>A latter record will overwrite its former name-sakes.
  /**
 * limitations under the License.
    if (disabled || !MetricRecorderHelper.isCpuOrApplicationUtilizationValid(value)) {
  boolean isDisabled() {
   */
   *
      namedMetrics.compareAndSet(null, new ConcurrentHashMap<String, Double>());
    }
  }
   */
   * <p>A latter record will overwrite its former name-sakes.
import java.util.Map;
    Map<String, Double> savedUtilizationMetrics = utilizationMetrics.get();
    }
      new AtomicReference<>();
 *
    memoryUtilizationMetric = value;
   * @deprecated use {@link #recordRequestCostMetric} instead.
  }
  }
   */
  /**

    return disabled;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    );
import java.util.Collections;
      utilizationMetrics.compareAndSet(null, new ConcurrentHashMap<String, Double>());
 * Utility to record call metrics for load-balancing. One instance per call.
      // The chance of race of creation of the map should be very small, so it should be fine
   *
    return this;
   */
  /**
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
  /**
  }
import com.google.errorprone.annotations.InlineMe;
    return this;
    }
      // The chance of race of creation of the map should be very small, so it should be fine
   * @since 1.23.0
   * the valid range are ignored. If RPC has already finished, this method is no-op.
 * Unless required by applicable law or agreed to in writing, software
   */
   * <p>A latter record will overwrite its former name-sakes.
      // to create these maps that might be discarded.
   * Records a call metric measurement for application specific utilization in the range [0, inf).
   * @since 1.54.0
  /**
        Collections.unmodifiableMap(savedUtilizationMetrics),
   * outside the valid range are ignored. If RPC has already finished, this method is no-op.
/**
  }
   *
   * method is called. Calling this method multiple times returns the same collection of metric
   */
    Map<String, Double> savedNamedMetrics = namedMetrics.get();

 *
   * @since 1.48.1
    return this;
   *
      // The chance of race of creation of the map should be very small, so it should be fine

  /**
  public CallMetricRecorder recordCallMetric(String name, double value) {
      Context.key("io.grpc.services.CallMetricRecorder");
  private double qps = 0;
  /**
   * Turn this recorder into a no-op one.
   *
   * <b>DO NOT</b> save the returned object or share it between different RPC calls.
  private double applicationUtilizationMetric = 0;
  private double cpuUtilizationMetric = 0;
    disabled = true;
   * <p><strong>IMPORTANT:</strong>It returns the recorder specifically for the current RPC call.
   *
    if (disabled || !MetricRecorderHelper.isRateValid(value)) {
  }
@ThreadSafe
  public CallMetricRecorder recordMemoryUtilizationMetric(double value) {
   * <p><strong>IMPORTANT:</strong>It must be called under the {@link Context} under which the RPC
    return this;
   */
   * Records a call metric measurement for CPU utilization in the range [0, inf). Values outside the
   * Values outside the valid range are ignored. If RPC has already finished, this method is no-op.
    if (savedMetrics == null) {
 * See the License for the specific language governing permissions and
    if (savedNamedMetrics == null) {
   * <p>A latter record will overwrite its former name-sakes.
      // to create these maps that might be discarded.
  private double memoryUtilizationMetric = 0;
    if (disabled) {
      return this;
   *
    if (savedUtilizationMetrics == null) {
    if (disabled || !MetricRecorderHelper.isRateValid(value)) {
    return this;
  public static CallMetricRecorder getCurrent() {
   * @return this recorder object
   * <p>A latter record will overwrite its former name-sakes.
   * the same thread, e.g., with {@link Context#wrap(Runnable)}.
package io.grpc.services;
    return recordRequestCostMetric(name, value);
  }
  /**
