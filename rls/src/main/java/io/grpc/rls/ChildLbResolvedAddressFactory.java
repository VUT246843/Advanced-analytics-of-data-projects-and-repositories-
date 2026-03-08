final class ChildLbResolvedAddressFactory implements ResolvedAddressFactory {

 * Unless required by applicable law or agreed to in writing, software
 *
    return ResolvedAddresses.newBuilder()
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
        .setAddresses(addresses)

  private final List<EquivalentAddressGroup> addresses;
/*
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Copyright 2020 The gRPC Authors
import io.grpc.LoadBalancer.ResolvedAddresses;
  }
 */
import java.util.Collections;
import java.util.List;
        .setLoadBalancingPolicyConfig(childLbConfig)
package io.grpc.rls;
 * Licensed under the Apache License, Version 2.0 (the "License");
    this.attributes = checkNotNull(attributes, "attributes");
 * you may not use this file except in compliance with the License.
  ChildLbResolvedAddressFactory(
  @Override
        .setAttributes(attributes)
  }
  public ResolvedAddresses create(Object childLbConfig) {
      List<EquivalentAddressGroup> addresses, Attributes attributes) {
 * See the License for the specific language governing permissions and
    this.addresses = Collections.unmodifiableList(checkNotNull(addresses, "addresses"));

        .build();
import io.grpc.EquivalentAddressGroup;
import io.grpc.Attributes;

 * distributed under the License is distributed on an "AS IS" BASIS,



 * limitations under the License.
  private final Attributes attributes;
}
 * You may obtain a copy of the License at
import static com.google.common.base.Preconditions.checkNotNull;
/** Factory to create {@link io.grpc.LoadBalancer.ResolvedAddresses} from child load-balancers. */
 *
