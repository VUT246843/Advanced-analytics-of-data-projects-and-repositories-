

      return ConfigOrError.fromConfig(new LeastRequestConfig(choiceCount));
import com.google.common.annotations.VisibleForTesting;
    return true;
 * Licensed under the Apache License, Version 2.0 (the "License");
 */
  @Override
 * See the License for the specific language governing permissions and
 */
      }
import io.grpc.Internal;
 * limitations under the License.
import io.grpc.LoadBalancer;
  // Minimum number of choices allowed.
 * You may obtain a copy of the License at
    try {
  static final Integer DEFAULT_CHOICE_COUNT = 2;
          Status.UNAVAILABLE.withCause(e).withDescription(
        choiceCount = DEFAULT_CHOICE_COUNT;
  public int getPriority() {
import io.grpc.xds.LeastRequestLoadBalancer.LeastRequestConfig;
  @Override
 *
import io.grpc.internal.JsonUtil;
  public LoadBalancer newLoadBalancer(LoadBalancer.Helper helper) {
    return new LeastRequestLoadBalancer(helper);
            "Invalid 'choiceCount' in least_request_experimental config"));
  }
  public boolean isAvailable() {

    }

      Integer choiceCount = JsonUtil.getNumberAsInteger(rawConfig, "choiceCount");
  @VisibleForTesting
  static final int MIN_CHOICE_COUNT = 2;
      return ConfigOrError.fromError(

    return 5;
    return "least_request_experimental";
  @Override
 * you may not use this file except in compliance with the License.
  }
/*
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
  static final int MAX_CHOICE_COUNT = 10;
    } catch (RuntimeException e) {

  // Maximum number of choices allowed.
 *
import io.grpc.Status;
  // Same as ClientXdsClient.DEFAULT_LEAST_REQUEST_CHOICE_COUNT
      }
  @Override
  @Override
  }
        return ConfigOrError.fromError(Status.UNAVAILABLE.withDescription(
      if (choiceCount == null) {
  public String getPolicyName() {
}
      if (choiceCount < MIN_CHOICE_COUNT) {
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Copyright 2021 The gRPC Authors
public final class LeastRequestLoadBalancerProvider extends LoadBalancerProvider {
@Internal
  public ConfigOrError parseLoadBalancingPolicyConfig(Map<String, ?> rawConfig) {
              "Failed to parse least_request_experimental LB config: " + rawConfig));
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import java.util.Map;
 * Provider for the "least_request_experimental" balancing policy.

import io.grpc.NameResolver.ConfigOrError;
 * Unless required by applicable law or agreed to in writing, software

/**
import io.grpc.LoadBalancerProvider;
package io.grpc.xds;
 *
