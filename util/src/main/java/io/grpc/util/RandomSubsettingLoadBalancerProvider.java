
import java.util.Map;
import io.grpc.LoadBalancerProvider;
 */

  @Override
      return ConfigOrError.fromError(
          Status.UNAVAILABLE
 *     http://www.apache.org/licenses/LICENSE-2.0
            .setChildConfig(childConfig.getConfig())


          .withCause(childConfig.getError().asRuntimeException()));
 * Copyright 2025 The gRPC Authors
    return ConfigOrError.fromConfig(

import io.grpc.Status;
import io.grpc.NameResolver.ConfigOrError;
    } catch (RuntimeException e) {
 * See the License for the specific language governing permissions and
    if (subsetSize == null) {
 * you may not use this file except in compliance with the License.
              "Failed to parse child in " + getPolicyName() + ", LB policy config=" + rawConfig)
  }
  private static final String POLICY_NAME = "random_subsetting_experimental";
 * You may obtain a copy of the License at
    return new RandomSubsettingLoadBalancer(helper);
    if (childConfig.getError() != null) {
  }
@Internal
    try {
            .build());
import io.grpc.Internal;
 * limitations under the License.
import io.grpc.internal.JsonUtil;
  public int getPriority() {
  }

      return ConfigOrError.fromError(
  public String getPolicyName() {

      return ConfigOrError.fromError(Status.UNAVAILABLE
    return POLICY_NAME;
 *
              .withCause(e)

    ConfigOrError childConfig = GracefulSwitchLoadBalancer.parseLoadBalancingPolicyConfig(
  public ConfigOrError parseLoadBalancingPolicyConfig(Map<String, ?> rawConfig) {
    Long subsetSize = JsonUtil.getNumberAsLong(rawConfig, "subsetSize");
import io.grpc.LoadBalancer;
 *
  @Override
  private ConfigOrError parseLoadBalancingPolicyConfigInternal(Map<String, ?> rawConfig) {
    return 5;
  @Override
    }
              "Subset size missing in " + getPolicyName() + ", LB policy config=" + rawConfig));
    return true;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
  @Override
 * distributed under the License is distributed on an "AS IS" BASIS,
  public boolean isAvailable() {
  @Override
            .setSubsetSize(subsetSize)
        new RandomSubsettingLoadBalancer.RandomSubsettingLoadBalancerConfig.Builder()
  public LoadBalancer newLoadBalancer(LoadBalancer.Helper helper) {
package io.grpc.util;

 * Licensed under the Apache License, Version 2.0 (the "License");
  }
      return parseLoadBalancingPolicyConfigInternal(rawConfig);
/*
          Status.UNAVAILABLE.withDescription(

          .withDescription(
    }
}
        JsonUtil.getListOfObjects(rawConfig, "childPolicy"));
 * Unless required by applicable law or agreed to in writing, software
 *
    }
              .withDescription("Failed parsing configuration for " + getPolicyName()));
public final class RandomSubsettingLoadBalancerProvider extends LoadBalancerProvider {

  }
