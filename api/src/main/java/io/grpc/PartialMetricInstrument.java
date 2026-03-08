    this.description = description;
  }
    this.unit = unit;
 *
 * Copyright 2024 The gRPC Authors

   * @param unit              the unit of measurement for the metric
 * distributed under the License is distributed on an "AS IS" BASIS,
    return description;

  protected final boolean enableByDefault;
  }
    return enableByDefault;
    return requiredLabelKeys;


  @Override
  public String getName() {
  }
   * @param requiredLabelKeys a list of required label keys for the metric
  public boolean isEnableByDefault() {
  protected final String unit;
  protected PartialMetricInstrument(int index, String name, String description, String unit,

   * @param description       a description of the metric
    this.index = index;
  @Override
 * you may not use this file except in compliance with the License.
  }
  @Override
  public List<String> getRequiredLabelKeys() {

/*
  protected final String description;

      List<String> requiredLabelKeys, List<String> optionalLabelKeys, boolean enableByDefault) {
 *     http://www.apache.org/licenses/LICENSE-2.0
   * @param optionalLabelKeys a list of optional label keys for the metric

  }

 * Licensed under the Apache License, Version 2.0 (the "License");
   * Constructs a new PartialMetricInstrument with the specified attributes.
    this.enableByDefault = enableByDefault;
 * Unless required by applicable law or agreed to in writing, software
  public String getDescription() {
  }
  protected final int index;

  @Override
    this.name = name;
abstract class PartialMetricInstrument implements MetricInstrument {
}
   * @param enableByDefault   whether the metric should be enabled by default
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  protected final String name;
    return index;
  /**
 */
    return getClass().getName() + "(" + getName() + ")";
  public int getIndex() {
    return unit;
   * @param name              the name of the metric
   * @param index             the unique index of this metric instrument
import java.util.List;
 *
@Internal
  @Override
  @Override
  @Override
  }

   */
    this.requiredLabelKeys = ImmutableList.copyOf(requiredLabelKeys);
  protected final List<String> optionalLabelKeys;
    return name;
 * A partial implementation of the {@link MetricInstrument} interface. This class
/**
 * provides common fields and functionality for metric instruments.
package io.grpc;
 */
 * You may obtain a copy of the License at
  }
  public String getUnit() {

import com.google.common.collect.ImmutableList;
  @Override
  }
 * limitations under the License.
 *
   *
    return optionalLabelKeys;
  protected final List<String> requiredLabelKeys;
  public List<String> getOptionalLabelKeys() {
  public String toString() {
 * See the License for the specific language governing permissions and
    this.optionalLabelKeys = ImmutableList.copyOf(optionalLabelKeys);
