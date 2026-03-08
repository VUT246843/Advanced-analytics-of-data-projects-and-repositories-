@Internal
        default:

 *
    }
    }
    List<String> policiesTried = new ArrayList<>();
    return "grpclb";
import java.util.List;
            .UNAVAILABLE
        new GrpclbLoadBalancer(
  }
              GrpclbConfig.create(Mode.ROUND_ROBIN, serviceName, timeoutMs));
            Stopwatch.createUnstarted(),
package io.grpc.grpclb;
              GrpclbConfig.create(Mode.PICK_FIRST, serviceName, timeoutMs));
  }
  @Override
        JsonUtil.getStringAsDuration(rawLoadBalancingPolicyConfig, "initialFallbackTimeout");
 * Unless required by applicable law or agreed to in writing, software
      return ConfigOrError.fromError(
  ConfigOrError parseLoadBalancingConfigPolicyInternal(
      return parseLoadBalancingConfigPolicyInternal(rawLoadBalancingConfigPolicy);
  public String getPolicyName() {
 * distributed under the License is distributed on an "AS IS" BASIS,
    try {
          Status.fromThrowable(e).withDescription(

 * limitations under the License.
        Status
/**
              .unwrapLoadBalancingConfigList(JsonUtil.checkObjectList(rawChildPolicies));
  public int getPriority() {
    List<LbConfig> childPolicies = null;
      timeoutMs = initialFallbackTimeoutNs / 1000000;
import java.util.ArrayList;
}
import com.google.common.base.Stopwatch;
import io.grpc.Context;
    if (rawLoadBalancingPolicyConfig == null) {
 * Copyright 2018 The gRPC Authors
      return ConfigOrError.fromConfig(
  @Override
  public LoadBalancer newLoadBalancer(LoadBalancer.Helper helper) {
          GrpclbConfig.create(DEFAULT_MODE, serviceName, timeoutMs));
/*
            new CachedSubchannelPool(helper),
    return true;
            TimeProvider.SYSTEM_TIME_PROVIDER,
            Context.ROOT,
    }
 * The provider for the "grpclb" balancing policy.  This class should not be directly referenced in

      String childPolicyName = childPolicy.getPolicyName();
import io.grpc.internal.ServiceConfigUtil.LbConfig;
 *
  }
    }
  @Override
        case "round_robin":
 * You may obtain a copy of the License at
import io.grpc.Status;

      switch (childPolicyName) {
    List<?> rawChildPolicies = JsonUtil.getList(rawLoadBalancingPolicyConfig, "childPolicy");
  public ConfigOrError parseLoadBalancingPolicyConfig(

  public boolean isAvailable() {
          ServiceConfigUtil
    if (childPolicies == null || childPolicies.isEmpty()) {
            new ExponentialBackoffPolicy.Provider());
import java.util.Map;
    return ConfigOrError.fromError(

                "None of " + policiesTried + " specified child policies are available."));

import io.grpc.LoadBalancer;
    }
              "Failed to parse GRPCLB config: " + rawLoadBalancingConfigPolicy));
 */
    return
  @Override
import io.grpc.internal.JsonUtil;

        case "pick_first":
      Map<String, ?> rawLoadBalancingConfigPolicy) {
 * Licensed under the Apache License, Version 2.0 (the "License");

          return ConfigOrError.fromConfig(
    Long initialFallbackTimeoutNs =
import io.grpc.NameResolver.ConfigOrError;
 * you may not use this file except in compliance with the License.

import io.grpc.internal.TimeProvider;
import io.grpc.LoadBalancerProvider;
 */
    return 5;
    } catch (RuntimeException e) {
  private static final Mode DEFAULT_MODE = Mode.ROUND_ROBIN;
      }
  }
      childPolicies =
    }
    long timeoutMs = GrpclbState.FALLBACK_TIMEOUT_MS;

            .withDescription(
  }
 *
 * with the name "grpclb".
import io.grpc.internal.ExponentialBackoffPolicy;
import io.grpc.grpclb.GrpclbState.Mode;
 * See the License for the specific language governing permissions and
    if (rawChildPolicies != null) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    String serviceName = JsonUtil.getString(rawLoadBalancingPolicyConfig, "serviceName");
 *     http://www.apache.org/licenses/LICENSE-2.0
          return ConfigOrError.fromConfig(
 * code.  The policy should be accessed through {@link io.grpc.LoadBalancerRegistry#getProvider}
public final class GrpclbLoadBalancerProvider extends LoadBalancerProvider {
    if (initialFallbackTimeoutNs != null) {

          policiesTried.add(childPolicyName);
            helper,
  }
import io.grpc.internal.ServiceConfigUtil;
      return ConfigOrError.fromConfig(GrpclbConfig.create(DEFAULT_MODE));

    for (LbConfig childPolicy : childPolicies) {
import io.grpc.Internal;
      Map<String, ?> rawLoadBalancingPolicyConfig) {
  @Override
