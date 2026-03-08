 */
 * you may not use this file except in compliance with the License.
 * Unless required by applicable law or agreed to in writing, software
/*
 * Copyright 2024 The gRPC Authors
 *

      List<String> requiredLabelKeys, List<String> optionalLabelKeys, boolean enableByDefault) {
@Internal
 * See the License for the specific language governing permissions and

 *
}
package io.grpc;
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
import java.util.List;

 */
/**
  public DoubleCounterMetricInstrument(int index, String name, String description, String unit,
 * limitations under the License.
 *     http://www.apache.org/licenses/LICENSE-2.0
    super(index, name, description, unit, requiredLabelKeys, optionalLabelKeys, enableByDefault);
  }
 * You may obtain a copy of the License at
 * Represents a double-valued counter metric instrument.
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
public final class DoubleCounterMetricInstrument extends PartialMetricInstrument {
