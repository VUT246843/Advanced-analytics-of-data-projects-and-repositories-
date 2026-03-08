   *
  public List<String> getRequiredLabelKeys();
}
  public String getUnit();
   */
   * @return a list of required label keys.
   * Returns the name of the metric.

 * Represents a metric instrument. Metric instrument contains information used to describe a metric.
/*

  /**
 *
   *
@Internal

   */
   * Returns the unit of measurement for the metric.

   */
  public boolean isEnableByDefault();
  public String getDescription();
   */
import java.util.List;
   * @return the name of the metric.
 * You may obtain a copy of the License at
 * Unless required by applicable law or agreed to in writing, software
 * See the License for the specific language governing permissions and
 *
   */
/**
public interface MetricInstrument {
   * @return a list of optional label keys.
package io.grpc;
   *         {@code false} otherwise.
 *

 * Copyright 2024 The gRPC Authors
  public String getName();
 *     http://www.apache.org/licenses/LICENSE-2.0
  /**
 * distributed under the License is distributed on an "AS IS" BASIS,
 */
 * you may not use this file except in compliance with the License.
  public List<String> getOptionalLabelKeys();
 * limitations under the License.
   * Indicates whether this metric instrument is enabled by default.

  /**
   *
   * Returns a list of optional label keys for this metric instrument.
   * Returns the unique index of this metric instrument.
  public int getIndex();
   * @return a description of the metric.
   *

  /**
   * Returns a list of required label keys for this metric instrument.
   * @return the unit of measurement.
   * Returns a description of the metric.
   * @return the index of the metric instrument.

   *

 */
   */
   *
   */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Licensed under the Apache License, Version 2.0 (the "License");
  /**
  /**
   *
  /**
   * @return {@code true} if this metric instrument is enabled by default,
