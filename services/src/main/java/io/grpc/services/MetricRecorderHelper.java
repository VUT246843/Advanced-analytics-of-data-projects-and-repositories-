    return rate >= 0.0;
   */
  /**
 * Licensed under the Apache License, Version 2.0 (the "License");
   * Return true if the utilization value is in the range [0, 1] and false otherwise.
  static boolean isRateValid(double rate) {

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
final class MetricRecorderHelper {
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
   */
  /**
 *
 * Unless required by applicable law or agreed to in writing, software
 * Copyright 2023 The gRPC Authors

 *

  // Prevent instantiation.
   * [0, inf) and false otherwise. Occasionally users have over 100% cpu utilization and get a
 * limitations under the License.
 * See the License for the specific language governing permissions and
  }
 * You may obtain a copy of the License at

  /**
    return utilization >= 0.0;
   * Return true if the cpu utilization or application specific utilization value is in the range
package io.grpc.services;
 */
  static boolean isUtilizationValid(double utilization) {
 *     http://www.apache.org/licenses/LICENSE-2.0
  }

 */
 * {@link MetricRecorder} are inside the valid range.
  static boolean isCpuOrApplicationUtilizationValid(double utilization) {
  }
   */
}
  private MetricRecorderHelper() {

 * Utility helper class to check whether values for {@link CallMetricRecorder} and
/*
 *
 * you may not use this file except in compliance with the License.
   * Return true if a rate value (such as qps or eps) is in the range [0, inf) and false otherwise.
/**
   * allow cpu utilization > 1.0, similarly for application specific utilization.
   * runaway effect where the backend with highest qps gets more and more qps sent to it. So we
    return utilization >= 0.0 && utilization <= 1.0;
