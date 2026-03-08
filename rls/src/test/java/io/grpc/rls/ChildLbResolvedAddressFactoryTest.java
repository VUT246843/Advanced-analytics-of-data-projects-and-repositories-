    Attributes attr = Attributes.newBuilder().build();
 *     http://www.apache.org/licenses/LICENSE-2.0
package io.grpc.rls;
    assertThat(resolvedAddress.getLoadBalancingPolicyConfig()).isEqualTo(config1);
    assertThat(resolvedAddress.getAddresses()).isEqualTo(addrs);
}
 * Copyright 2020 The gRPC Authors
 * Licensed under the Apache License, Version 2.0 (the "License");
    
 * distributed under the License is distributed on an "AS IS" BASIS,
/*
    Object config2 = "different object";
    assertThat(resolvedAddress.getAddresses()).isEqualTo(addrs);
import io.grpc.Attributes;
import org.junit.runner.RunWith;
 * Unless required by applicable law or agreed to in writing, software
 */
 * you may not use this file except in compliance with the License.

    List<EquivalentAddressGroup> addrs = new ArrayList<>();
 *
import io.grpc.EquivalentAddressGroup;
    
 *
public class ChildLbResolvedAddressFactoryTest {
import org.junit.runners.JUnit4;
import static org.mockito.Mockito.mock;
import java.util.List;
    assertThat(resolvedAddress.getLoadBalancingPolicyConfig()).isEqualTo(config2);
    
    Object config1 = new Object();

import org.junit.Test;
  @Test


 * You may obtain a copy of the License at
    assertThat(resolvedAddress.getAttributes()).isEqualTo(attr);
    ResolvedAddresses resolvedAddress = factory.create(config1);
 * See the License for the specific language governing permissions and
  public void create() {
@RunWith(JUnit4.class)
import java.util.ArrayList;
 *
import io.grpc.LoadBalancer.ResolvedAddresses;

    ChildLbResolvedAddressFactory factory = new ChildLbResolvedAddressFactory(addrs, attr);
import java.net.SocketAddress;
 * limitations under the License.

    addrs.add(new EquivalentAddressGroup(mock(SocketAddress.class)));
import static com.google.common.truth.Truth.assertThat;
    assertThat(resolvedAddress.getAttributes()).isEqualTo(attr);
    resolvedAddress = factory.create(config2);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

  }
