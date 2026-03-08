import org.junit.runners.JUnit4;
 * Tests for {@link WrrLocalityLoadBalancerProvider}.
    LoadBalancerProvider childProvider =
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * limitations under the License.
}
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
  public void provided() {
package io.grpc.xds;
public class WrrLocalityLoadBalancerProviderTest {
import org.junit.Test;
    Map<String, ?> rawConfig = ImmutableMap.of("childPolicy",
import static org.mockito.Mockito.when;
import io.grpc.LoadBalancer;
  }
  }

            XdsLbPolicies.WRR_LOCALITY_POLICY_NAME);

  @Test
 * You may obtain a copy of the License at
  @Test
 *
        GracefulSwitchLoadBalancerAccessor.getChildProvider(config.childConfig);
import com.google.common.collect.ImmutableMap;
 *
  public void parseConfig() {
    assertThat(loadBalancer).isInstanceOf(WrrLocalityLoadBalancer.class);
 * See the License for the specific language governing permissions and
 */

 * Unless required by applicable law or agreed to in writing, software

import org.junit.runner.RunWith;
    LoadBalancer loadBalancer = provider.newLoadBalancer(helper);
    NameResolver.ConfigOrError configOrError = provider.parseLoadBalancingPolicyConfig(rawConfig);
 *
    LoadBalancerProvider provider = new WrrLocalityLoadBalancerProvider();

 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.NameResolver;
    WrrLocalityLoadBalancerProvider provider = new WrrLocalityLoadBalancerProvider();
 * Copyright 2022 The gRPC Authors
import io.grpc.LoadBalancerProvider;
  public void providesLoadBalancer()  {
/**
 * Licensed under the Apache License, Version 2.0 (the "License");
@RunWith(JUnit4.class)
    Helper helper = mock(Helper.class);

    WrrLocalityConfig config = (WrrLocalityConfig) configOrError.getConfig();
    LoadBalancerProvider provider =
 */
import static com.google.common.truth.Truth.assertThat;
import com.google.common.collect.ImmutableList;

 * you may not use this file except in compliance with the License.

import static org.mockito.Mockito.mock;
/*
        ImmutableList.of(ImmutableMap.of("round_robin", ImmutableMap.of())));
import io.grpc.LoadBalancer.Helper;
import io.grpc.xds.WrrLocalityLoadBalancer.WrrLocalityConfig;
    when(helper.getAuthority()).thenReturn("api.google.com");
import io.grpc.LoadBalancerRegistry;
        LoadBalancerRegistry.getDefaultRegistry().getProvider(
import io.grpc.util.GracefulSwitchLoadBalancerAccessor;
    assertThat(provider).isInstanceOf(WrrLocalityLoadBalancerProvider.class);
    assertThat(childProvider.getPolicyName()).isEqualTo("round_robin");
import java.util.Map;
  @Test
