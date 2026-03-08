    Long randomSeed;

    ConfigOrError parsedConfig = new PickFirstLoadBalancerProvider().parseLoadBalancingPolicyConfig(
import io.grpc.internal.PickFirstLeafLoadBalancer.PickFirstLeafLoadBalancerConfig;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    }
      PickFirstLeafLoadBalancerConfig config =
  public void parseWithoutConfig() {
 * you may not use this file except in compliance with the License.
import org.junit.runners.JUnit4;
/*
        rawConfig);

 *
  }
 *
package io.grpc.internal;
    }
      shuffleAddressList = config.shuffleAddressList;
 * See the License for the specific language governing permissions and
import static com.google.common.truth.Truth.assertThat;
  @Test
 * Copyright 2023 The gRPC Authors
    assertThat(shuffleAddressList).isNull();
    Map<String, Object> rawConfig = new HashMap<>();

      shuffleAddressList = config.shuffleAddressList;
 * Unless required by applicable law or agreed to in writing, software
 * Licensed under the Apache License, Version 2.0 (the "License");
    Boolean shuffleAddressList;
      PickFirstLoadBalancerConfig config = (PickFirstLoadBalancerConfig) parsedConfig.getConfig();
 */
    Long randomSeed;
 * distributed under the License is distributed on an "AS IS" BASIS,
      shuffleAddressList = config.shuffleAddressList;
import io.grpc.internal.PickFirstLoadBalancer.PickFirstLoadBalancerConfig;
    assertThat(shuffleAddressList).isTrue();
    assertThat(randomSeed).isNull();
 *     http://www.apache.org/licenses/LICENSE-2.0
    if (PickFirstLoadBalancerProvider.isEnabledNewPickFirst()) {

    } else {

      randomSeed = config.randomSeed;
        rawConfig);

      shuffleAddressList = config.shuffleAddressList;
  public void parseWithConfig() {
import org.junit.Test;


 *
          (PickFirstLeafLoadBalancerConfig) parsedConfig.getConfig();
    } else {
      randomSeed = config.randomSeed;
 * limitations under the License.

public class PickFirstLoadBalancerProviderTest {
      randomSeed = config.randomSeed;
import io.grpc.NameResolver.ConfigOrError;
import java.util.HashMap;
  }

    assertThat(randomSeed).isNull();
      PickFirstLoadBalancerConfig config = (PickFirstLoadBalancerConfig) parsedConfig.getConfig();

          (PickFirstLeafLoadBalancerConfig) parsedConfig.getConfig();
    ConfigOrError parsedConfig = new PickFirstLoadBalancerProvider().parseLoadBalancingPolicyConfig(
      PickFirstLeafLoadBalancerConfig config =

import org.junit.runner.RunWith;
      randomSeed = config.randomSeed;
  @Test
import java.util.Map;
    Map<String, Object> rawConfig = new HashMap<>();
@RunWith(JUnit4.class)
 * You may obtain a copy of the License at
    rawConfig.put("shuffleAddressList", true);
}
    if (PickFirstLoadBalancerProvider.isEnabledNewPickFirst()) {
    Boolean shuffleAddressList;
