        return new RandomSubsettingLoadBalancerConfig(
import io.grpc.EquivalentAddressGroup;
            subsetSize,
    ArrayList<EndpointWithHash> endpointWithHashList =
    }
  private static final class EndpointWithHash {
    }
  private ResolvedAddresses filterEndpoints(ResolvedAddresses resolvedAddresses, int subsetSize) {
 * Wraps a child {@code LoadBalancer}, separating the total set of backends into smaller subsets for
            resolvedAddresses.getLoadBalancingPolicyConfig();
  }
    for (EquivalentAddressGroup addressGroup : resolvedAddresses.getAddresses()) {
  public static final class RandomSubsettingLoadBalancerConfig {
    private RandomSubsettingLoadBalancerConfig(int subsetSize, Object childConfig) {
 * the child balancer to balance across.
      this.subsetSize = subsetSize;
  @Override
      this.childConfig = childConfig;
            .setLoadBalancingPolicyConfig(config.childConfig)
import java.util.ArrayList;
    }
import java.util.Comparator;

 * <p>This implements random subsetting gRFC:

    switchLb.shutdown();

    ArrayList<EquivalentAddressGroup> addressGroups = new ArrayList<>(subsetSize);
    for (int idx = 0; idx < subsetSize; ++idx) {

 *     http://www.apache.org/licenses/LICENSE-2.0
        new ArrayList<>(resolvedAddresses.getAddresses().size());
 * distributed under the License is distributed on an "AS IS" BASIS,
      Object childConfig;
import java.nio.charset.StandardCharsets;
import com.google.common.annotations.VisibleForTesting;
  @Override
      }
import java.util.Collections;
      addressGroups.add(endpointWithHashList.get(idx).addressGroup);
 * limitations under the License.
  // implements the subsetting algorithm, as described in A68:
    public static class Builder {
 *
    public final long hashCode;
      this.hashCode = hashCode;
import java.util.Random;
  }
 */
          StandardCharsets.UTF_8);
    if (subsetSize >= resolvedAddresses.getAddresses().size()) {
 */
package io.grpc.util;
      int subsetSize;
 * See the License for the specific language governing permissions and
    public final int subsetSize;

    }
    public final Object childConfig;
    switchLb.handleNameResolutionError(error);
      public RandomSubsettingLoadBalancerConfig build() {

 * Licensed under the Apache License, Version 2.0 (the "License");
  public void shutdown() {
    hashFunc = Hashing.murmur3_128(seed);
    this(helper, new Random().nextInt());
  private final GracefulSwitchLoadBalancer switchLb;

  }
        // clamping subset size to Integer.MAX_VALUE due to collection indexing limitations in JVM

  RandomSubsettingLoadBalancer(Helper helper, int seed) {

    public EndpointWithHash(EquivalentAddressGroup addressGroup, long hashCode) {
  private static final class HashAddressComparator implements Comparator<EndpointWithHash> {
import io.grpc.LoadBalancer;
      public Builder setSubsetSize(long subsetSize) {
/**
  public RandomSubsettingLoadBalancer(Helper helper) {
      public Builder setChildConfig(Object childConfig) {
  private final HashFunction hashFunc;
        (RandomSubsettingLoadBalancerConfig)
 * Copyright 2025 The gRPC Authors

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
            .build());
    public final EquivalentAddressGroup addressGroup;
  public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {

 *
        this.childConfig = checkNotNull(childConfig, "childConfig");
    }
import com.google.common.primitives.Ints;
      this.addressGroup = addressGroup;

  // https://github.com/grpc/proposal/pull/423
        checkState(subsetSize != 0L, "Subset size must be set before building the config");
  }
  }

    }

      return Long.compare(lhs.hashCode, rhs.hashCode);
/*
    Collections.sort(endpointWithHashList, new HashAddressComparator());
import static com.google.common.base.Preconditions.checkNotNull;

    return switchLb.acceptResolvedAddresses(
import com.google.common.hash.HashFunction;
    return resolvedAddresses.toBuilder().setAddresses(addressGroups).build();
        subsetAddresses.toBuilder()
 * You may obtain a copy of the License at
    switchLb = new GracefulSwitchLoadBalancer(checkNotNull(helper, "helper"));
  }
    @Override
        this.subsetSize = Ints.saturatedCast(subsetSize);
import static com.google.common.base.Preconditions.checkArgument;
}
        checkArgument(subsetSize > 0L, "Subset size must be greater than 0");
  }

 *
import com.google.common.hash.Hashing;
 * https://https://github.com/grpc/proposal/blob/master/A68-random-subsetting.md

import com.google.common.hash.HashCode;
          addressGroup.getAddresses().get(0).toString(),

        return this;


      endpointWithHashList.add(new EndpointWithHash(addressGroup, hashCode.asLong()));
  public void handleNameResolutionError(Status error) {
 * Unless required by applicable law or agreed to in writing, software

 * you may not use this file except in compliance with the License.

      }

  }

  }
    ResolvedAddresses subsetAddresses = filterEndpoints(resolvedAddresses, config.subsetSize);
import io.grpc.Status;
            checkNotNull(childConfig, "childConfig"));

  @Override
    }
    public int compare(EndpointWithHash lhs, EndpointWithHash rhs) {
    RandomSubsettingLoadBalancerConfig config =
      }

      HashCode hashCode = hashFunc.hashString(
        return this;

final class RandomSubsettingLoadBalancer extends LoadBalancer {
 *

import static com.google.common.base.Preconditions.checkState;
  @VisibleForTesting
      return resolvedAddresses;
