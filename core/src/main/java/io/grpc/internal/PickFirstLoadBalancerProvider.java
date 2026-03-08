 * <p>This provides no load-balancing over the addresses from the {@link NameResolver}.  It walks

import io.grpc.internal.PickFirstLeafLoadBalancer.PickFirstLeafLoadBalancerConfig;

 */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public static boolean isEnabledNewPickFirst() {
      GrpcUtil.getFlag("GRPC_EXPERIMENTAL_ENABLE_NEW_PICK_FIRST", false);
  @VisibleForTesting
    } else {
  }
 * limitations under the License.
      return ConfigOrError.fromError(
          Status.UNAVAILABLE.withCause(e).withDescription(
  @Override
 *
import io.grpc.Status;
  public static final String GRPC_PF_USE_HAPPY_EYEBALLS = "GRPC_PF_USE_HAPPY_EYEBALLS";
      return new PickFirstLeafLoadBalancer(helper);
import io.grpc.internal.PickFirstLoadBalancer.PickFirstLoadBalancerConfig;
  public boolean isAvailable() {
 * You may obtain a copy of the License at
 * See the License for the specific language governing permissions and
/*

}

  public LoadBalancer newLoadBalancer(LoadBalancer.Helper helper) {
package io.grpc.internal;
  static boolean enableNewPickFirst =
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
 * down the address list and sticks to the first that works.

    }
  }
import com.google.common.annotations.VisibleForTesting;

    Boolean shuffleAddressList = JsonUtil.getBoolean(rawLbPolicyConfig, SHUFFLE_ADDRESS_LIST_KEY);
 * you may not use this file except in compliance with the License.
  }
 * distributed under the License is distributed on an "AS IS" BASIS,


    }

  private static Object getLbPolicyConfig(Map<String, ?> rawLbPolicyConfig) {
  public ConfigOrError parseLoadBalancingPolicyConfig(Map<String, ?> rawLbPolicyConfig) {
  @Override

  @Override
 */
 *
  public static boolean isEnabledHappyEyeballs() {
    } catch (RuntimeException e) {
 * Copyright 2018 The gRPC Authors
    } else {
  }
  }

    return true;
  }
  private static final String SHUFFLE_ADDRESS_LIST_KEY = "shuffleAddressList";
    return enableNewPickFirst;
    }
  }
      return ConfigOrError.fromConfig(config);
/**

    return GrpcUtil.getFlag(GRPC_PF_USE_HAPPY_EYEBALLS, false);
      Object config = getLbPolicyConfig(rawLbPolicyConfig);
 * Provider for the "pick_first" balancing policy.
    return "pick_first";
 * Unless required by applicable law or agreed to in writing, software
      return new PickFirstLoadBalancerConfig(shuffleAddressList);
      return new PickFirstLeafLoadBalancerConfig(shuffleAddressList);
    return 5;
  @Override
 *     http://www.apache.org/licenses/LICENSE-2.0
import java.util.Map;
    if (enableNewPickFirst) {
import io.grpc.NameResolver.ConfigOrError;
import io.grpc.LoadBalancerProvider;
public final class PickFirstLoadBalancerProvider extends LoadBalancerProvider {
  public int getPriority() {
    try {
  }
 *
    if (enableNewPickFirst) {
  public String getPolicyName() {
import io.grpc.LoadBalancer;
      return new PickFirstLoadBalancer(helper);

  @Override
              "Failed parsing configuration for " + getPolicyName()));
import io.grpc.NameResolver;
