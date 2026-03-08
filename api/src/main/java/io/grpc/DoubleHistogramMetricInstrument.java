    this.bucketBoundaries = bucketBoundaries;
/**
  public List<Double> getBucketBoundaries() {
 * you may not use this file except in compliance with the License.
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public DoubleHistogramMetricInstrument(int index, String name, String description, String unit,
 * distributed under the License is distributed on an "AS IS" BASIS,
  private final List<Double> bucketBoundaries;

 * limitations under the License.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
}
    super(index, name, description, unit, requiredLabelKeys, optionalLabelKeys, enableByDefault);
 * Unless required by applicable law or agreed to in writing, software
 */
    return bucketBoundaries;
 *
      List<Double> bucketBoundaries, List<String> requiredLabelKeys, List<String> optionalLabelKeys,
/*
 *

 * You may obtain a copy of the License at

 * See the License for the specific language governing permissions and
import java.util.List;
 * Copyright 2024 The gRPC Authors
 * Represents a double-valued histogram metric instrument.
  }
      boolean enableByDefault) {
@Internal
public final class DoubleHistogramMetricInstrument extends PartialMetricInstrument {
package io.grpc;
 *     http://www.apache.org/licenses/LICENSE-2.0

 */

