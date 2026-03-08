 *
/**
    LoadBalancerProvider hcRoundRobin = new HealthCheckingRoundRobinLoadBalancerProvider();
 * limitations under the License.


        LoadBalancerRegistry.getDefaultRegistry().getProvider("round_robin");
            HealthCheckingRoundRobinLoadBalancerProvider.newRoundRobinProvider().getPolicyName());

/*
 * Unless required by applicable law or agreed to in writing, software
    assertThat(hcRoundRobin.getPolicyName())
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.


import io.grpc.LoadBalancerRegistry;

  }
 * you may not use this file except in compliance with the License.
}
            HealthCheckingRoundRobinLoadBalancerProvider.newRoundRobinProvider().getPriority() + 1);
import static com.google.common.truth.Truth.assertThat;
import org.junit.runners.JUnit4;
 * You may obtain a copy of the License at
 */
    assertThat(hcRoundRobin).isInstanceOf(
    assertThat(hcRoundRobin.getPriority())
 * Tests for {@link HealthCheckingRoundRobinLoadBalancerProvider}.
import io.grpc.LoadBalancerProvider;
  @Test
  public void registry() {
  @Test
import org.junit.Test;
@RunWith(JUnit4.class)
  }
    LoadBalancerProvider hcRoundRobin =
        .isEqualTo(
package io.grpc.protobuf.services.internal;
 * Licensed under the Apache License, Version 2.0 (the "License");
        .isEqualTo(
 * Copyright 2018 The gRPC Authors
import org.junit.runner.RunWith;
  public void policyName() {
  }
 * See the License for the specific language governing permissions and
 *     http://www.apache.org/licenses/LICENSE-2.0
 * distributed under the License is distributed on an "AS IS" BASIS,
        HealthCheckingRoundRobinLoadBalancerProvider.class);
 *
    LoadBalancerProvider hcRoundRobin = new HealthCheckingRoundRobinLoadBalancerProvider();
public class HealthCheckingRoundRobinLoadBalancerProviderTest {
  @Test
 *
 */
  public void priority() {
