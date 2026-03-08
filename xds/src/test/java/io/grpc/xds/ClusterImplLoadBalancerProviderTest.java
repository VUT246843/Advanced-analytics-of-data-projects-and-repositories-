    LoadBalancer loadBalancer = provider.newLoadBalancer(helper);
import org.junit.Test;

  }
import io.grpc.LoadBalancerRegistry;
import io.grpc.LoadBalancer.Helper;
 *     http://www.apache.org/licenses/LICENSE-2.0
import org.junit.runners.JUnit4;
}
 * limitations under the License.

    assertThat(provider).isInstanceOf(ClusterImplLoadBalancerProvider.class);
import static org.mockito.Mockito.when;
 *
 * Tests for {@link ClusterImplLoadBalancerProvider}.
    assertThat(loadBalancer).isInstanceOf(ClusterImplLoadBalancer.class);
    LoadBalancerProvider provider = new ClusterImplLoadBalancerProvider();
 * Unless required by applicable law or agreed to in writing, software

 * Copyright 2020 The gRPC Authors
@RunWith(JUnit4.class)
  }
  public void provided() {
    LoadBalancerProvider provider =
 *

  @Test
  public void providesLoadBalancer()  {
/**
    Helper helper = mock(Helper.class);
import static com.google.common.truth.Truth.assertThat;
 */
import io.grpc.LoadBalancer;
 * you may not use this file except in compliance with the License.
import io.grpc.LoadBalancerProvider;
 * distributed under the License is distributed on an "AS IS" BASIS,
    when(helper.getAuthority()).thenReturn("api.google.com");
            XdsLbPolicies.CLUSTER_IMPL_POLICY_NAME);

import org.junit.runner.RunWith;
 * Licensed under the Apache License, Version 2.0 (the "License");

 *
 * See the License for the specific language governing permissions and
 * You may obtain a copy of the License at
public class ClusterImplLoadBalancerProviderTest {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
/*
import static org.mockito.Mockito.mock;
  @Test
package io.grpc.xds;
        LoadBalancerRegistry.getDefaultRegistry().getProvider(
 */
