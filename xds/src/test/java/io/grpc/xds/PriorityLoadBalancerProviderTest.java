

  private Object newChildConfig(LoadBalancerProvider provider, Object config) {
  @Test
import org.junit.Test;

import static org.mockito.Mockito.mock;
import static org.junit.Assert.assertThrows;
 * limitations under the License.
    Map<String, PriorityChildConfig> childConfigs =
  public void priorityLbConfig_missingChildConfig() {

 * You may obtain a copy of the License at
        ImmutableMap.of(
import io.grpc.LoadBalancerProvider;
import org.junit.runners.JUnit4;
            "p1",
import io.grpc.util.GracefulSwitchLoadBalancer;
  }
import java.util.Map;
/*
 *
@RunWith(JUnit4.class)
                newChildConfig(mock(LoadBalancerProvider.class), null), true));
    List<String> priorities = ImmutableList.of();
            new PriorityChildConfig(
public class PriorityLoadBalancerProviderTest {
  @SuppressWarnings("ExpectedExceptionChecker")


    return GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(provider, config);
import com.google.common.collect.ImmutableList;
    assertThrows(IllegalArgumentException.class,
            new PriorityChildConfig(
 * See the License for the specific language governing permissions and
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.xds.PriorityLoadBalancerProvider.PriorityLbConfig.PriorityChildConfig;
import org.junit.runner.RunWith;
 * you may not use this file except in compliance with the License.
        () -> new PriorityLbConfig(childConfigs, priorities));
                newChildConfig(mock(LoadBalancerProvider.class), null), true));
  @SuppressWarnings("ExpectedExceptionChecker")
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    List<String> priorities = ImmutableList.of("p0", "p1");
        ImmutableMap.of(
 * Unless required by applicable law or agreed to in writing, software
  @Test
/** Tests for {@link PriorityLoadBalancerProvider}. */
  }
    Map<String, PriorityChildConfig> childConfigs =
package io.grpc.xds;
  public void priorityLbConfig_emptyPriorities() {
        () -> new PriorityLbConfig(childConfigs, priorities));
import java.util.List;
}
import com.google.common.collect.ImmutableMap;


 */
 *

 * distributed under the License is distributed on an "AS IS" BASIS,
    assertThrows(IllegalArgumentException.class,
  }
 * Copyright 2020 The gRPC Authors
 *     http://www.apache.org/licenses/LICENSE-2.0
            "p0",
 *
import io.grpc.xds.PriorityLoadBalancerProvider.PriorityLbConfig;
