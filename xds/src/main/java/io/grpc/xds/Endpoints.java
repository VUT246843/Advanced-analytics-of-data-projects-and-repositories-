    abstract EquivalentAddressGroup eag();
    // Locality's priority level.
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
 * Unless required by applicable law or agreed to in writing, software

    }
        int priority, ImmutableMap<String, Object> localityMetadata) {
  private Endpoints() {}
  }
    abstract ImmutableMap<String, Object> localityMetadata();

    abstract ImmutableList<LbEndpoint> endpoints();
final class Endpoints {

      if (loadBalancingWeight == 0) {

    abstract String hostname();

      checkArgument(localityWeight > 0, "localityWeight must be greater than 0");
        boolean isHealthy, String hostname, ImmutableMap<String, Object> endpointMetadata) {
 * distributed under the License is distributed on an "AS IS" BASIS,
  abstract static class DropOverload {
import java.util.List;
      }
/** Locality and endpoint level load balancing configurations. */
package io.grpc.xds;

  }
 * You may obtain a copy of the License at
 */
    static DropOverload create(String category, int dropsPerMillion) {
    static LbEndpoint create(String address, int port, int loadBalancingWeight, boolean isHealthy,
import com.google.common.collect.ImmutableMap;
  @AutoValue



    // The endpoint address to be connected to.
    abstract int dropsPerMillion();


          new EquivalentAddressGroup(new InetSocketAddress(InetAddresses.forString(address), port)),
    }
      return new AutoValue_Endpoints_LbEndpoint(
import static com.google.common.base.Preconditions.checkArgument;
import com.google.common.annotations.VisibleForTesting;
    // Only for testing.
    static LocalityLbEndpoints create(List<LbEndpoint> endpoints, int localityWeight,

}
  abstract static class LbEndpoint {
    @VisibleForTesting
  /** Represents a drop policy. */
/*
    abstract int priority();
          ImmutableList.copyOf(endpoints), localityWeight, priority, localityMetadata);
        String hostname, ImmutableMap<String, Object> endpointMetadata) {
      return new AutoValue_Endpoints_LocalityLbEndpoints(
          eag, loadBalancingWeight, isHealthy, hostname, endpointMetadata);
  /** Represents a single endpoint to be load balanced. */
    abstract boolean isHealthy();

  abstract static class LocalityLbEndpoints {

          loadBalancingWeight, isHealthy, hostname, endpointMetadata);
    abstract int localityWeight();
import java.net.InetSocketAddress;
 *     http://www.apache.org/licenses/LICENSE-2.0
import com.google.common.net.InetAddresses;
        loadBalancingWeight = 1;
import com.google.common.collect.ImmutableList;
    static LbEndpoint create(EquivalentAddressGroup eag, int loadBalancingWeight,
 * Copyright 2021 The gRPC Authors
  /** Represents a group of endpoints belong to a single locality. */
import io.grpc.EquivalentAddressGroup;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    abstract ImmutableMap<String, Object> endpointMetadata();
    // Endpoints to be load balanced.
 * limitations under the License.
 *
 *
  @AutoValue
    // Whether the endpoint is healthy.
    // Locality's weight for inter-locality load balancing. Guaranteed to be greater than 0.
    }
 *

      return new AutoValue_Endpoints_DropOverload(category, dropsPerMillion);
    }
  @AutoValue
    abstract String category();
 * you may not use this file except in compliance with the License.

 * See the License for the specific language governing permissions and

import com.google.auto.value.AutoValue;
    // Endpoint's weight for load balancing. Guaranteed not to be 0.

    abstract int loadBalancingWeight();
      return LbEndpoint.create(

