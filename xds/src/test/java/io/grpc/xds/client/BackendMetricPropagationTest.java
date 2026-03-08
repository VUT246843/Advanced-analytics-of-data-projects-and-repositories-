
    assertThat(config.propagateApplicationUtilization).isFalse();
 *
 */
        asList(
    assertThat(config.propagateCpuUtilization).isFalse();
 * Licensed under the Apache License, Version 2.0 (the "License");
    assertThat(config.propagateCpuUtilization).isTrue();
 * distributed under the License is distributed on an "AS IS" BASIS,
    assertThat(config.propagateApplicationUtilization).isFalse();
 * you may not use this file except in compliance with the License.
  public void fromMetricSpecs_malformedAndUnknownSpecs_areIgnored() {
            "named_metrics.valid"
    assertThat(config.propagateApplicationUtilization).isFalse();
  public void fromMetricSpecs_mixedStandardAndNamed() {
import static com.google.common.truth.Truth.assertThat;
    assertThat(config.propagateMemUtilization).isTrue();

    assertThat(config.shouldPropagateNamedMetric("foo")).isTrue();
        ImmutableList.of(
 * limitations under the License.
  }
  @Test
    BackendMetricPropagation config = BackendMetricPropagation.fromMetricSpecs(
    assertThat(config.propagateCpuUtilization).isTrue();
    assertThat(config.shouldPropagateNamedMetric("disk_utilization")).isFalse();
  @Test
 * Unit tests for {@link BackendMetricPropagation}.
    assertThat(config.shouldPropagateNamedMetric("baz")).isFalse();
/**
    assertThat(config.propagateMemUtilization).isFalse();
  public void fromMetricSpecs_specificNamedMetrics() {
  }
    assertThat(config.propagateApplicationUtilization).isTrue();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import org.junit.runner.RunWith;
    assertThat(config.shouldPropagateNamedMetric("bar")).isTrue();
    BackendMetricPropagation config = BackendMetricPropagation.fromMetricSpecs(
        ImmutableList.of("cpu_utilization", "mem_utilization", "application_utilization"));
    assertThat(config.shouldPropagateNamedMetric("bar")).isFalse();
    BackendMetricPropagation config = BackendMetricPropagation.fromMetricSpecs(
  public void fromMetricSpecs_nullInput() {

        ));

import org.junit.Test;
    assertThat(config.propagateCpuUtilization).isFalse();
            "named_metrics.foo",
  @Test
    assertThat(config.shouldPropagateNamedMetric("any")).isFalse();
    assertThat(config.propagateCpuUtilization).isFalse();
            "named_metrics.",       // empty key

    assertThat(config.propagateMemUtilization).isFalse();
    BackendMetricPropagation config = BackendMetricPropagation.fromMetricSpecs(

  }
            null,                   // ignored
    assertThat(config.shouldPropagateNamedMetric("another_key")).isTrue();
    assertThat(config.propagateMemUtilization).isTrue();
  }
 * Unless required by applicable law or agreed to in writing, software
 *

        ImmutableList.of("cpu_utilization", "mem_utilization"));
  public void fromMetricSpecs_duplicateSpecs_areHandledGracefully() {

 * See the License for the specific language governing permissions and
  public void fromMetricSpecs_wildcardAndSpecificNamedMetrics() {

 *

    assertThat(config.shouldPropagateNamedMetric("any")).isFalse();
  @Test
  }
import static java.util.Arrays.asList;
  public void fromMetricSpecs_emptyInput() {
    assertThat(config.shouldPropagateNamedMetric("baz")).isFalse();
    assertThat(config.propagateCpuUtilization).isTrue();


@RunWith(JUnit4.class)
    BackendMetricPropagation config = BackendMetricPropagation.fromMetricSpecs(
        ImmutableList.of("named_metrics.*"));

    assertThat(config.propagateMemUtilization).isFalse();
  @Test
 *     http://www.apache.org/licenses/LICENSE-2.0
            "disk_utilization",
public class BackendMetricPropagationTest {
    assertThat(config.shouldPropagateNamedMetric("any")).isFalse();
    assertThat(config.shouldPropagateNamedMetric("bar")).isTrue();

    BackendMetricPropagation config = BackendMetricPropagation.fromMetricSpecs(ImmutableList.of());

    BackendMetricPropagation config = BackendMetricPropagation.fromMetricSpecs(null);
            "cpu_utilization",
  @Test
    assertThat(config.propagateMemUtilization).isFalse();


    assertThat(config.shouldPropagateNamedMetric("any")).isFalse();
    BackendMetricPropagation config = BackendMetricPropagation.fromMetricSpecs(
    assertThat(config.propagateCpuUtilization).isTrue();
  @Test
 * You may obtain a copy of the License at
  public void fromMetricSpecs_allStandardMetrics() {
    assertThat(config.shouldPropagateNamedMetric("foo")).isTrue();
package io.grpc.xds.client;

            "cpu_utilization",
}
            "cpu_utilization",
  }
    assertThat(config.shouldPropagateNamedMetric("")).isFalse(); // from the empty key
        ImmutableList.of("named_metrics.foo", "named_metrics.*"));
    assertThat(config.propagateCpuUtilization).isTrue();
    assertThat(config.shouldPropagateNamedMetric("bar")).isTrue();

 */
  public void fromMetricSpecs_wildcardNamedMetrics() {
    assertThat(config.propagateMemUtilization).isFalse();

  @Test
        ImmutableList.of("named_metrics.foo", "named_metrics.bar"));

  }

    assertThat(config.shouldPropagateNamedMetric("any_key")).isTrue();
    BackendMetricPropagation config = BackendMetricPropagation.fromMetricSpecs(

    assertThat(config.shouldPropagateNamedMetric("valid")).isTrue();
    assertThat(config.propagateApplicationUtilization).isFalse();
  }
  }
  public void fromMetricSpecs_partialStandardMetrics() {
    BackendMetricPropagation config = BackendMetricPropagation.fromMetricSpecs(
        ImmutableList.of("cpu_utilization", "named_metrics.foo", "named_metrics.bar"));
import com.google.common.collect.ImmutableList;
  @Test
    assertThat(config.shouldPropagateNamedMetric("any_other_key")).isTrue();

            "named_metrics.foo"));
/*
    assertThat(config.shouldPropagateNamedMetric("any")).isFalse();
 * Copyright 2025 The gRPC Authors
    assertThat(config.shouldPropagateNamedMetric("foo")).isTrue();
    assertThat(config.shouldPropagateNamedMetric("foo")).isTrue();
import org.junit.runners.JUnit4;
  @Test
  }
