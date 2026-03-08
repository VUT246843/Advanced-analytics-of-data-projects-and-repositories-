 * You may obtain a copy of the License at
@Internal
          JsonUtil.getListOfObjects(rawConfig, "childPolicy"));
import io.grpc.LoadBalancer.Helper;
  }
        return ConfigOrError.fromError(GrpcUtil.statusWithDetails(
 * "xds_wrr_locality_experimental".
import io.grpc.NameResolver.ConfigOrError;
  public int getPriority() {
 *     http://www.apache.org/licenses/LICENSE-2.0
package io.grpc.xds;
  public LoadBalancer newLoadBalancer(Helper helper) {
import io.grpc.util.GracefulSwitchLoadBalancer;
      if (childConfig.getError() != null) {
 *
    try {
 *
/*
import io.grpc.LoadBalancerRegistry;
      return ConfigOrError.fromConfig(new WrrLocalityConfig(childConfig.getConfig()));
  public boolean isAvailable() {
 */
            childConfig.getError()));
            "Failed to parse child policy in wrr_locality LB policy",
 * Licensed under the Apache License, Version 2.0 (the "License");
    }
import io.grpc.Internal;
 * limitations under the License.

 *

  public ConfigOrError parseLoadBalancingPolicyConfig(Map<String, ?> rawConfig) {
 * through {@link LoadBalancerRegistry#getProvider} by using the name
import io.grpc.internal.JsonUtil;
 */
    return new WrrLocalityLoadBalancer(helper);

    return true;
    return XdsLbPolicies.WRR_LOCALITY_POLICY_NAME;
 * Unless required by applicable law or agreed to in writing, software
 * you may not use this file except in compliance with the License.
/**
}
  @Override
 * The provider for {@link WrrLocalityLoadBalancer}. An instance of this class should be acquired
import io.grpc.xds.WrrLocalityLoadBalancer.WrrLocalityConfig;
 * Copyright 2022 The gRPC Authors
      }
    return 5;
import io.grpc.Status;
  }


  @Override
  @Override
  @Override
  }
  @Override
      ConfigOrError childConfig = GracefulSwitchLoadBalancer.parseLoadBalancingPolicyConfig(
  public String getPolicyName() {

            Status.Code.INTERNAL,
      return ConfigOrError.fromError(Status.INTERNAL.withCause(e)
public final class WrrLocalityLoadBalancerProvider extends LoadBalancerProvider {

 * distributed under the License is distributed on an "AS IS" BASIS,
import java.util.Map;
import io.grpc.internal.GrpcUtil;
 * See the License for the specific language governing permissions and

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.LoadBalancerProvider;
import io.grpc.LoadBalancer;
  }
          .withDescription("Failed to parse wrr_locality LB config: " + rawConfig));
    } catch (RuntimeException e) {
  }
