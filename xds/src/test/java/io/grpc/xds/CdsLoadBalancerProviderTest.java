    Map<String, ?> rawLbConfigMap = (Map<String, ?>) JsonParser.parse(rawCdsLbConfig);

@RunWith(JUnit4.class)
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

    assertThat(config.name).isEqualTo("cluster-foo.googleapis.com");
    Helper helper = mock(Helper.class);
        new Thread.UncaughtExceptionHandler() {
        + "  \"cluster\": \"cluster-foo.googleapis.com\"\n"

 * See the License for the specific language governing permissions and
/*
 * you may not use this file except in compliance with the License.


 * distributed under the License is distributed on an "AS IS" BASIS,

    ConfigOrError result = provider.parseLoadBalancingPolicyConfig(rawLbConfigMap);
import io.grpc.LoadBalancerProvider;
          }
package io.grpc.xds;
  }
        LoadBalancerRegistry.getDefaultRegistry().getProvider(XdsLbPolicies.CDS_POLICY_NAME);
 * Unless required by applicable law or agreed to in writing, software
  @Test
    LoadBalancerProvider provider = new CdsLoadBalancerProvider();
/** Unit tests for {@link CdsLoadBalancerProvider}. */
import org.junit.Test;
        + "}";
import static com.google.common.truth.Truth.assertThat;
import io.grpc.SynchronizationContext;
import io.grpc.xds.CdsLoadBalancerProvider.CdsConfig;
    SynchronizationContext syncContext = new SynchronizationContext(
    LoadBalancerProvider provider =
import org.junit.runners.JUnit4;
 * You may obtain a copy of the License at
  public void parseCdsLoadBalancingPolicyConfig() throws IOException {
import static org.mockito.Mockito.when;

import io.grpc.NameResolver.ConfigOrError;
    assertThat(loadBalancer).isInstanceOf(CdsLoadBalancer2.class);
import io.grpc.LoadBalancerRegistry;
    assertThat(result.getConfig()).isNotNull();
import io.grpc.LoadBalancer.Helper;
 */
          public void uncaughtException(Thread t, Throwable e) {
  }
public class CdsLoadBalancerProviderTest {
import java.util.Map;
 * limitations under the License.
    @SuppressWarnings("unchecked")
import java.io.IOException;
 *     http://www.apache.org/licenses/LICENSE-2.0
import static org.mockito.Mockito.mock;
    CdsConfig config = (CdsConfig) result.getConfig();
    assertThat(provider).isInstanceOf(CdsLoadBalancerProvider.class);
import org.junit.runner.RunWith;
        });

  public void providesLoadBalancer()  {
 *
  @Test
import io.grpc.LoadBalancer;
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Test
}
    when(helper.getSynchronizationContext()).thenReturn(syncContext);
  }
import io.grpc.internal.JsonParser;

    LoadBalancer loadBalancer = provider.newLoadBalancer(helper);
 *
          @Override
  public void provided() {
    CdsLoadBalancerProvider provider = new CdsLoadBalancerProvider();
            throw new AssertionError(e);
 *
    String rawCdsLbConfig = "{\n"
 * Copyright 2020 The gRPC Authors
