import java.util.List;
    EquivalentAddressGroup filteredAddress1 = addresses.get(1);
 *
@RunWith(JUnit4.class)
 * distributed under the License is distributed on an "AS IS" BASIS,
public class AddressFilterTest {
import java.net.SocketAddress;
  public void filterAddresses() {
import io.grpc.EquivalentAddressGroup;
/*
        AddressFilter.filter(Arrays.asList(eag0, eag1, eag2, eag3), "A");
    List<EquivalentAddressGroup> addresses =
    eag3 = AddressFilter.setPathFilter(eag3, Arrays.asList("A", "B"));

import io.grpc.Attributes;
        new EquivalentAddressGroup(
    EquivalentAddressGroup eag2 = new EquivalentAddressGroup(new InetSocketAddress(8002));
 * Unless required by applicable law or agreed to in writing, software
package io.grpc.xds;
    eag1 = AddressFilter.setPathFilter(eag1, Arrays.asList("A", "B"));
import org.junit.Test;
    EquivalentAddressGroup eag0 = new EquivalentAddressGroup(new InetSocketAddress(8000));
  @Test
 * Licensed under the Apache License, Version 2.0 (the "License");
    Attributes.Key<String> key1 = Attributes.Key.create("key1");

        new EquivalentAddressGroup(new InetSocketAddress(8001), attributes1);
    EquivalentAddressGroup filteredAddress0 = addresses.get(0);
 * Copyright 2020 The gRPC Authors
 *
    assertThat(filteredAddress1.getAddresses()).containsExactlyElementsIn(eag3.getAddresses());

    addresses = AddressFilter.filter(addresses, "B");
/** Tests for {@link AddressFilter}. */
    Attributes attributes1 = Attributes.newBuilder().set(key1, "value1").build();
    eag2 = AddressFilter.setPathFilter(eag2, Arrays.asList("D", "C"));
import java.util.Arrays;
import org.junit.runners.JUnit4;
    assertThat(addresses).hasSize(3);
    assertThat(filteredAddress0.getAttributes().get(key1)).isEqualTo("value1");
 * See the License for the specific language governing permissions and
 *
  }
import static com.google.common.truth.Truth.assertThat;
    assertThat(addresses).hasSize(2);
    EquivalentAddressGroup eag3 =
 * you may not use this file except in compliance with the License.

    eag0 = AddressFilter.setPathFilter(eag0, Arrays.asList("A", "C"));

}
 */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import org.junit.runner.RunWith;
 * limitations under the License.
            Arrays.<SocketAddress>asList(new InetSocketAddress(8003), new InetSocketAddress(8083)));
    assertThat(filteredAddress0.getAddresses()).containsExactlyElementsIn(eag1.getAddresses());
import java.net.InetSocketAddress;
    EquivalentAddressGroup eag1 =
 *     http://www.apache.org/licenses/LICENSE-2.0
 * You may obtain a copy of the License at
