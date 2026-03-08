 *     http://www.apache.org/licenses/LICENSE-2.0
 *
    LoadBalancerProvider lbProviderBar = new LoadBalancerProvider() {
import org.junit.runner.RunWith;
            new WeightedPolicySelection(
package io.grpc.xds;
                20,

        + "  }"
    };
import io.grpc.LoadBalancer.Helper;
public class WeightedTargetLoadBalancerProviderTest {
            new WeightedPolicySelection(
      }

import static org.mockito.Mockito.mock;
 * limitations under the License.
            "target_1",
        + "        {'unsupported_policy' : {}},"
        + "    }"
    final Object barConfig = new Object();
        + "      'weight' : 10,"
      }
    ConfigOrError parsedConfig =

import io.grpc.LoadBalancerRegistry;
import io.grpc.xds.WeightedTargetLoadBalancerProvider.WeightedTargetConfig;
      @Override
      public String getPolicyName() {
  @Test
        + "  'targets' : {"
 * Licensed under the Apache License, Version 2.0 (the "License");
      @Override
    lbRegistry.register(lbProviderBar);
    LoadBalancerProvider lbProviderFoo = new LoadBalancerProvider() {
                    lbProviderBar, barConfig)))));
      }
      public LoadBalancer newLoadBalancer(Helper helper) {
      @Override
        return true;
@RunWith(JUnit4.class)
      public ConfigOrError parseLoadBalancingPolicyConfig(Map<String, ?> rawConfig) {
        + "}").replace('\'', '"');
import io.grpc.xds.WeightedTargetLoadBalancerProvider.WeightedPolicySelection;
            "target_2",
 *

        return 5;

      @Override
        return "bar_policy";

 */
 * See the License for the specific language governing permissions and
        new WeightedTargetConfig(ImmutableMap.of(
        return ConfigOrError.fromConfig(fooConfig);
import io.grpc.util.GracefulSwitchLoadBalancer;
      }
 *
        return mock(LoadBalancer.class);

      public boolean isAvailable() {
        + "        {'foo_policy' : {}}"
        + "      'weight' : 20,"
      @Override

  public void parseWeightedTargetConfig() throws Exception {
        + "      ]"
    ConfigOrError expectedConfig = ConfigOrError.fromConfig(
    LoadBalancerRegistry lbRegistry = new LoadBalancerRegistry();
      @Override
        new WeightedTargetLoadBalancerProvider(lbRegistry);
                GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(
        + "      'childPolicy' : ["
    lbRegistry.register(lbProviderFoo);


        return true;
import static com.google.common.truth.Truth.assertThat;
import com.google.common.collect.ImmutableMap;
        + "    'target_2' : {"

        return 5;

      public boolean isAvailable() {
                10,
        + "        {'bar_policy' : {}}"
    final Object fooConfig = new Object();
    @SuppressWarnings("unchecked")
      }
        + "        {'unsupported_policy' : {}},"
    };
import io.grpc.LoadBalancerProvider;
import io.grpc.NameResolver.ConfigOrError;
 * Copyright 2020 The gRPC Authors
      public int getPriority() {
        + "      'childPolicy' : ["
import org.junit.Test;
      }
      public String getPolicyName() {
      public int getPriority() {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        return "foo_policy";
      }
        return mock(LoadBalancer.class);

}
      public ConfigOrError parseLoadBalancingPolicyConfig(Map<String, ?> rawConfig) {
        + "    'target_1' : {"
      public LoadBalancer newLoadBalancer(Helper helper) {
      @Override
import io.grpc.internal.JsonParser;
  }
    assertThat(parsedConfig).isEqualTo(expectedConfig);
      }
      @Override
                GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(
        + "      ]"
      }
        + "    },"
 * you may not use this file except in compliance with the License.
/*
    Map<String, ?> rawLbConfigMap = (Map<String, ?>) JsonParser.parse(weightedTargetConfigJson);
 * You may obtain a copy of the License at
                    lbProviderFoo, fooConfig)),

    String weightedTargetConfigJson = ("{"
        weightedTargetLoadBalancerProvider.parseLoadBalancingPolicyConfig(rawLbConfigMap);
 * distributed under the License is distributed on an "AS IS" BASIS,
/** Tests for {@link WeightedTargetLoadBalancerProvider}. */
        return ConfigOrError.fromConfig(barConfig);

    WeightedTargetLoadBalancerProvider weightedTargetLoadBalancerProvider =
import io.grpc.LoadBalancer;
      @Override
      }
      @Override
import org.junit.runners.JUnit4;
 * Unless required by applicable law or agreed to in writing, software
import java.util.Map;
