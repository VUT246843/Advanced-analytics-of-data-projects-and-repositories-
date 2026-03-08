 * limitations under the License.
    }
  }
    }
import io.grpc.LoadBalancerProvider;
  public int getPriority() {
  }
    if (requestHashHeader == null) {
    if (maxRingSize > maxRingSizeCap) {
    if (minRingSize == null) {
    try {

  }

package io.grpc.xds;
  }
              "Failed parsing configuration for " + getPolicyName()));
public final class RingHashLoadBalancerProvider extends LoadBalancerProvider {
  static final long DEFAULT_MAX_RING_SIZE = 4 * 1024L;

  public LoadBalancer newLoadBalancer(Helper helper) {
    } catch (RuntimeException e) {
    if (GrpcUtil.getFlag("GRPC_EXPERIMENTAL_RING_HASH_SET_REQUEST_HASH_KEY", false)) {
    return ConfigOrError.fromConfig(
@Internal


import io.grpc.xds.RingHashLoadBalancer.RingHashConfig;
      maxRingSize = maxRingSizeCap;
import io.grpc.LoadBalancer.Helper;

 * Licensed under the Apache License, Version 2.0 (the "License");
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.internal.JsonUtil;
    if (minRingSize <= 0 || maxRingSize <= 0 || minRingSize > maxRingSize) {
}
 * See the License for the specific language governing permissions and
    if (maxRingSize == null) {
    long maxRingSizeCap = RingHashOptions.getRingSizeCap();
      return ConfigOrError.fromError(Status.UNAVAILABLE.withDescription(
  @Override
    return enableRingHash;
          || Boolean.parseBoolean(System.getenv("GRPC_XDS_EXPERIMENTAL_ENABLE_RING_HASH"));
      minRingSize = maxRingSizeCap;
      Map<String, ?> rawLoadBalancingPolicyConfig) {
  @VisibleForTesting
      requestHashHeader = "";
  // Same as ClientXdsClient.DEFAULT_RING_HASH_LB_POLICY_MIN_RING_SIZE

 * you may not use this file except in compliance with the License.
  // Same as ClientXdsClient.DEFAULT_RING_HASH_LB_POLICY_MAX_RING_SIZE
import io.grpc.Status;
  @Override
      maxRingSize = DEFAULT_MAX_RING_SIZE;

  public String getPolicyName() {
  }
  @Override
 *
    }
import io.grpc.NameResolver.ConfigOrError;
 */
          "Invalid 'minRingSize'/'maxRingSize'"));
import io.grpc.xds.RingHashOptions;
    Long minRingSize = JsonUtil.getNumberAsLong(rawLoadBalancingPolicyConfig, "minRingSize");
      Strings.isNullOrEmpty(System.getenv("GRPC_XDS_EXPERIMENTAL_ENABLE_RING_HASH"))
    }
    }
  static final long DEFAULT_MIN_RING_SIZE = 1024L;
import io.grpc.LoadBalancer;
import java.util.Map;
 * You may obtain a copy of the License at
  @Override

    if (minRingSize > maxRingSizeCap) {
/**
    return 5;
 *
 */

          Status.UNAVAILABLE.withCause(e).withDescription(
 * The provider for the "ring_hash_experimental" balancing policy.
  @VisibleForTesting
 * Unless required by applicable law or agreed to in writing, software
  @Override
 * Copyright 2021 The gRPC Authors
    }
      minRingSize = DEFAULT_MIN_RING_SIZE;
import io.grpc.Internal;
    }
  public ConfigOrError parseLoadBalancingPolicyConfig(Map<String, ?> rawLoadBalancingPolicyConfig) {
      return parseLoadBalancingPolicyConfigInternal(rawLoadBalancingPolicyConfig);

    return new RingHashLoadBalancer(helper);
    }
      return ConfigOrError.fromError(
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import com.google.common.base.Strings;
    return "ring_hash_experimental";
  public boolean isAvailable() {
import com.google.common.annotations.VisibleForTesting;
 *
    String requestHashHeader = "";
import io.grpc.internal.GrpcUtil;
        new RingHashConfig(minRingSize, maxRingSize, requestHashHeader));
 * distributed under the License is distributed on an "AS IS" BASIS,
/*
      requestHashHeader = JsonUtil.getString(rawLoadBalancingPolicyConfig, "requestHashHeader");
  private ConfigOrError parseLoadBalancingPolicyConfigInternal(
    Long maxRingSize = JsonUtil.getNumberAsLong(rawLoadBalancingPolicyConfig, "maxRingSize");
  }
  private static final boolean enableRingHash =
