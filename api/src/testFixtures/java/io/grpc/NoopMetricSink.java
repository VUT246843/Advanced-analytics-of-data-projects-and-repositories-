
  public Map<String, Boolean> getEnabledMetrics() {
import java.util.Set;
 *
  }
public class NoopMetricSink implements MetricSink {
 * you may not use this file except in compliance with the License.
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Unless required by applicable law or agreed to in writing, software
/**
package io.grpc;
  @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

  private int size;

    return Collections.emptySet();

  @Override
  @Override
 * Copyright 2024 The gRPC Authors
 * distributed under the License is distributed on an "AS IS" BASIS,
    size = instruments.size();
    return size;
 * Licensed under the Apache License, Version 2.0 (the "License");
 * limitations under the License.
  @Override
}
  }
 * A MetricSink that discards all records.
  public synchronized int getMeasuresSize() {
import java.util.Collections;

  }

 *
 *
import java.util.Map;
 * You may obtain a copy of the License at
    return Collections.emptyMap();

 */
import java.util.List;
 */
  public synchronized void updateMeasures(List<MetricInstrument> instruments) {
  public Set<String> getOptionalLabels() {
/*
 * See the License for the specific language governing permissions and
