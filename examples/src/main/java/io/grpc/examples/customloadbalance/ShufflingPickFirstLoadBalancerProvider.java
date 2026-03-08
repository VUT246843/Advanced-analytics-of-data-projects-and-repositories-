
    } catch (RuntimeException e) {
  public String getPolicyName() {
 * You may obtain a copy of the License at
    return "grpc.examples.customloadbalance.ShufflingPickFirst";
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Override
 * Copyright 2023 The gRPC Authors
 * See the License for the specific language governing permissions and
import io.grpc.LoadBalancer.Helper;
  public boolean isAvailable() {
  }
      return ConfigOrError.fromConfig(new ShufflingPickFirstLoadBalancer.Config(randomSeed));
 *
 *
          Status.UNAVAILABLE.withDescription("unable to parse LB config").withCause(e));
  }
      if (randomSeedObj instanceof Double) {
}
import io.grpc.NameResolver.ConfigOrError;
import io.grpc.Status;
 */
/*
import io.grpc.LoadBalancerProvider;


  public LoadBalancer newLoadBalancer(Helper helper) {
  @Override
  }
  @Override
      return ConfigOrError.fromError(

 * Unless required by applicable law or agreed to in writing, software
    // defensive when parsing it.

    try {
        randomSeed = ((Double) randomSeedObj).longValue();
    return 5;
  }
      }
 * Licensed under the Apache License, Version 2.0 (the "License");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

    }
  @Override
  public int getPriority() {
 * you may not use this file except in compliance with the License.
  @Override
public class ShufflingPickFirstLoadBalancerProvider extends LoadBalancerProvider {
      Object randomSeedObj = rawLoadBalancingPolicyConfig.get("randomSeed");
    return new ShufflingPickFirstLoadBalancer(helper);

 * distributed under the License is distributed on an "AS IS" BASIS,
  }
 *

    // The load balancing configuration generally comes from a remote source over the wire, be
 * limitations under the License.
    return true;

import io.grpc.LoadBalancer;
    Long randomSeed = null;
import java.util.Map;
  public ConfigOrError parseLoadBalancingPolicyConfig(Map<String, ?> rawLoadBalancingPolicyConfig) {
package io.grpc.examples.customloadbalance;
