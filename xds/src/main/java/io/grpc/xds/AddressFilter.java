 * Copyright 2020 The gRPC Authors

        filteredAddresses.add(
import java.util.ArrayList;
        attrBuilder.set(PATH_CHAIN_KEY, pathChain);
  @ResolutionResultAttr
    Attributes.Builder attrBuilder = address.getAttributes().toBuilder().discard(PATH_CHAIN_KEY);
import javax.annotation.Nullable;
 * You may obtain a copy of the License at
   * EquivalentAddressGroup. This method does not modify the input address.
 *     http://www.apache.org/licenses/LICENSE-2.0
 * limitations under the License.
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * Returns the next level hierarchical addresses derived from the given hierarchical addresses
    return Collections.unmodifiableList(filteredAddresses);
  static EquivalentAddressGroup setPathFilter(EquivalentAddressGroup address, List<String> names) {
        pathChain = new PathChain(name);
 * See the License for the specific language governing permissions and
 * Licensed under the Apache License, Version 2.0 (the "License");
      }
   * This method does not modify the input addresses.
  }


      } else {
    return new EquivalentAddressGroup(address.getAddresses(), attrBuilder.build());
  /**
import io.grpc.Attributes;
 * you may not use this file except in compliance with the License.
            new EquivalentAddressGroup(address.getAddresses(), filteredAddressAttrs));

    PathChain(String name) {
 *
import io.grpc.NameResolver.ResolutionResultAttr;
    checkNotNull(names, "names");
    }
    @Override
    for (EquivalentAddressGroup address : addresses) {
 */

 * distributed under the License is distributed on an "AS IS" BASIS,
    for (String name : names) {

  private static final Attributes.Key<PathChain> PATH_CHAIN_KEY =
        pathChain.next = new PathChain(name);
import java.util.Collections;
package io.grpc.xds;

final class AddressFilter {
 * Unless required by applicable law or agreed to in writing, software
  // Prevent instantiation.
   * with the given filter name (any non-hierarchical addresses in the input will be ignored).
import java.util.List;
    final String name;
      this.name = checkNotNull(name, "name");
    @Nullable PathChain next;
    checkNotNull(name, "name");
  /**
    }
 *
  static List<EquivalentAddressGroup> filter(List<EquivalentAddressGroup> addresses, String name) {

      Attributes.Key.create("io.grpc.xds.AddressFilter.PATH_CHAIN_KEY");
      }
      if (pathChain != null && pathChain.name.equals(name)) {
}
import static com.google.common.base.Preconditions.checkNotNull;
import io.grpc.EquivalentAddressGroup;
      return name + (next == null ? "" : ", " + next);
    PathChain pathChain = null;
    checkNotNull(addresses, "addresses");
  }

    List<EquivalentAddressGroup> filteredAddresses = new ArrayList<>();
      if (pathChain == null) {
      PathChain pathChain = address.getAttributes().get(PATH_CHAIN_KEY);
  private AddressFilter() {}
   */
/*
 *
  private static final class PathChain {
   * Returns a new EquivalentAddressGroup by setting a path filter to the given
        Attributes filteredAddressAttrs =
   */
    checkNotNull(address, "address");
    }
    public String toString() {
    }

            address.getAttributes().toBuilder().set(PATH_CHAIN_KEY, pathChain.next).build();
