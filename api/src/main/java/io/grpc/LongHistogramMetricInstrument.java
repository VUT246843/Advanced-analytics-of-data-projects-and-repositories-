    return bucketBoundaries;
  public LongHistogramMetricInstrument(int index, String name, String description, String unit,
    super(index, name, description, unit, requiredLabelKeys, optionalLabelKeys, enableByDefault);
 * See the License for the specific language governing permissions and
public final class LongHistogramMetricInstrument extends PartialMetricInstrument {
 * you may not use this file except in compliance with the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *     http://www.apache.org/licenses/LICENSE-2.0
  public List<Long> getBucketBoundaries() {
 * Licensed under the Apache License, Version 2.0 (the "License");
/**
 *
 */
 * limitations under the License.
 * Unless required by applicable law or agreed to in writing, software
 * Copyright 2024 The gRPC Authors

  private final List<Long> bucketBoundaries;
/*
 * distributed under the License is distributed on an "AS IS" BASIS,
 *
import java.util.List;
}
  }
    this.bucketBoundaries = bucketBoundaries;
 */

@Internal
 * Represents a long-valued histogram metric instrument.
 * You may obtain a copy of the License at
      List<Long> bucketBoundaries, List<String> requiredLabelKeys, List<String> optionalLabelKeys,
package io.grpc;
  }
 *
      boolean enableByDefault) {



