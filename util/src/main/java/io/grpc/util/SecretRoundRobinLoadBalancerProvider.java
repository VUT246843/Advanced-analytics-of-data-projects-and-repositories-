    @Override

 *
// requires the provider to be public, but we can hide it under a package-private class.
 * distributed under the License is distributed on an "AS IS" BASIS,
      return "round_robin";
/*
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Licensed under the Apache License, Version 2.0 (the "License");

 * Copyright 2018 The gRPC Authors
    @Override
 * You may obtain a copy of the License at

 *

    private static final String NO_CONFIG = "no service config";

    public LoadBalancer newLoadBalancer(LoadBalancer.Helper helper) {
  }
    }
  private SecretRoundRobinLoadBalancerProvider() {

// Make it package-private so that it cannot be directly referenced by users.  Java service loader

    @Override
 * limitations under the License.
import io.grpc.LoadBalancerProvider;
    public String getPolicyName() {
      return 5;
 * you may not use this file except in compliance with the License.
      return ConfigOrError.fromConfig(NO_CONFIG);
 * Provider for the "round_robin" balancing policy.
/**
  }
final class SecretRoundRobinLoadBalancerProvider {
      return new RoundRobinLoadBalancer(helper);

 *     http://www.apache.org/licenses/LICENSE-2.0
    }

      return true;
import java.util.Map;
  public static final class Provider extends LoadBalancerProvider {

    public int getPriority() {
    public boolean isAvailable() {
    }
}
import io.grpc.NameResolver.ConfigOrError;
    @Override
        Map<String, ?> rawLoadBalancingPolicyConfig) {
 * Unless required by applicable law or agreed to in writing, software
 *
 */
import io.grpc.LoadBalancer;
    public ConfigOrError parseLoadBalancingPolicyConfig(
    }

package io.grpc.util;
    @Override
 * See the License for the specific language governing permissions and
 */
    }
