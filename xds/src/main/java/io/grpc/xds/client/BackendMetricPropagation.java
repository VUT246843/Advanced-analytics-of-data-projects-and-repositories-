
  }
 * See the License for the specific language governing permissions and
    }
@Internal
   */


 *
  public final boolean propagateMemUtilization;
 * distributed under the License is distributed on an "AS IS" BASIS,
    boolean propagateAllNamedMetrics = false;
   *
    }
    BackendMetricPropagation that = (BackendMetricPropagation) o;
      }
      ImmutableSet<String> namedMetricKeys) {
    this.namedMetricKeys = checkNotNull(namedMetricKeys, "namedMetricKeys");
  public final boolean propagateCpuUtilization;
public final class BackendMetricPropagation {
    this.propagateCpuUtilization = propagateCpuUtilization;
package io.grpc.xds.client;
 * limitations under the License.
        case "named_metrics.*":
 * Unless required by applicable law or agreed to in writing, software
        propagateCpuUtilization,
    this.propagateAllNamedMetrics = propagateAllNamedMetrics;



 * Licensed under the Apache License, Version 2.0 (the "License");
        case "mem_utilization":
import java.util.Objects;
            String metricKey = spec.substring("named_metrics.".length());
    return propagateAllNamedMetrics || namedMetricKeys.contains(metricKey);
        continue;
            }
  private final boolean propagateAllNamedMetrics;
import com.google.common.collect.ImmutableSet;
      }
  }
      @Nullable java.util.List<String> metricSpecs) {
        propagateMemUtilization,
          break;
              namedMetricKeysBuilder.add(metricKey);
 * you may not use this file except in compliance with the License.
import io.grpc.Internal;
          propagateAllNamedMetrics = true;
  @Override
          break;
        && propagateApplicationUtilization == that.propagateApplicationUtilization
 */
  public boolean shouldPropagateNamedMetric(String metricKey) {
      return new BackendMetricPropagation(false, false, false, false, ImmutableSet.of());
        namedMetricKeysBuilder.build());
    if (this == o) {
  private BackendMetricPropagation(
 * Copyright 2025 The gRPC Authors
      boolean propagateMemUtilization,
    boolean propagateCpuUtilization = false;
        propagateApplicationUtilization, propagateAllNamedMetrics, namedMetricKeys);
      boolean propagateApplicationUtilization,
          propagateApplicationUtilization = true;
        && propagateAllNamedMetrics == that.propagateAllNamedMetrics
      boolean propagateAllNamedMetrics,
          break;
    for (String spec : metricSpecs) {
 */
    }
import static com.google.common.base.Preconditions.checkNotNull;
      boolean propagateCpuUtilization,
  }
import javax.annotation.Nullable;

   */
        && propagateMemUtilization == that.propagateMemUtilization

   * Creates a BackendMetricPropagation from a list of metric specifications.

    return Objects.hash(propagateCpuUtilization, propagateMemUtilization,
 * You may obtain a copy of the License at
 * to LRS load reports, as defined in gRFC A85.
  public int hashCode() {
  /**
/**
   * Returns whether the given named metric key should be propagated.
        propagateApplicationUtilization,
    return propagateCpuUtilization == that.propagateCpuUtilization
    boolean propagateMemUtilization = false;
   * @param metricSpecs list of metric specification strings from CDS resource
          }
 * Represents the configuration for which ORCA metrics should be propagated from backend
            if (!metricKey.isEmpty()) {
    boolean propagateApplicationUtilization = false;

}      return true;
    ImmutableSet.Builder<String> namedMetricKeysBuilder = ImmutableSet.builder();
  @Override
  }
 *
        default:
      return false;
          propagateMemUtilization = true;

        propagateAllNamedMetrics,
    return new BackendMetricPropagation(

        case "application_utilization":
   * @return BackendMetricPropagation instance
  public boolean equals(Object o) {
  }
          propagateCpuUtilization = true;
    }
    this.propagateApplicationUtilization = propagateApplicationUtilization;
  private final ImmutableSet<String> namedMetricKeys;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
/*
  /**
        && Objects.equals(namedMetricKeys, that.namedMetricKeys);
      if (spec == null) {
  public final boolean propagateApplicationUtilization;

          break;
          if (spec.startsWith("named_metrics.")) {
        case "cpu_utilization":
  public static BackendMetricPropagation fromMetricSpecs(
    this.propagateMemUtilization = propagateMemUtilization;
      switch (spec) {
 *
    if (o == null || getClass() != o.getClass()) {
 *     http://www.apache.org/licenses/LICENSE-2.0
    if (metricSpecs == null || metricSpecs.isEmpty()) {
