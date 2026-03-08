 * A gRPC object of orca load report. LB policies listening at per-rpc or oob orca load reports
  private double cpuUtilization;
import java.util.Map;
    this.applicationUtilization = applicationUtilization;
 * See the License for the specific language governing permissions and

 * will be notified of the metrics data in this data format.
    return requestCostMetrics;
  }
  public Map<String, Double> getNamedMetrics() {
  public double getMemoryUtilization() {
import com.google.common.base.MoreObjects;
      double qps, double eps, Map<String, Double> requestCostMetrics,
  private double applicationUtilization;
    return applicationUtilization;

  public Map<String, Double> getUtilizationMetrics() {
 * you may not use this file except in compliance with the License.
  public String toString() {
    this.utilizationMetrics = checkNotNull(utilizationMetrics, "utilizationMetrics");
      Map<String, Double> utilizationMetrics, Map<String, Double> namedMetrics) {
  public Map<String, Double> getRequestCostMetrics() {
    return qps;
    this.namedMetrics = checkNotNull(namedMetrics, "namedMetrics");
    return namedMetrics;
  }

    return MoreObjects.toStringHelper(this)
    return utilizationMetrics;
 *

  private double qps;
        .add("qps", qps)

    this.eps = eps;
/*
 *
        .add("requestCost", requestCostMetrics)
  private double eps;
 */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        .add("applicationUtilization", applicationUtilization)
 * Copyright 2022 The gRPC Authors
/**
  public double getQps() {
  }
  MetricReport(double cpuUtilization, double applicationUtilization, double memoryUtilization,
public final class MetricReport {
        .add("utilization", utilizationMetrics)
  }
    return eps;
    return memoryUtilization;
  private Map<String, Double> requestCostMetrics;
    this.cpuUtilization = cpuUtilization;
 * limitations under the License.
package io.grpc.services;
  public double getEps() {
 *
 *     http://www.apache.org/licenses/LICENSE-2.0


  }

 * Unless required by applicable law or agreed to in writing, software
  }
        .add("named", namedMetrics)
 * Licensed under the Apache License, Version 2.0 (the "License");
  private Map<String, Double> utilizationMetrics;
  public double getApplicationUtilization() {
        .add("memoryUtilization", memoryUtilization)
    return cpuUtilization;
    this.requestCostMetrics = checkNotNull(requestCostMetrics, "requestCostMetrics");
import static com.google.common.base.Preconditions.checkNotNull;
 */
  }
  }

        .add("cpuUtilization", cpuUtilization)

 * You may obtain a copy of the License at
import io.grpc.ExperimentalApi;
        .toString();

    this.memoryUtilization = memoryUtilization;
}
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
    this.qps = qps;

  private Map<String, Double> namedMetrics;
        .add("eps", eps)
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/9381")
  @Override

  private double memoryUtilization;
  public double getCpuUtilization() {

  }
