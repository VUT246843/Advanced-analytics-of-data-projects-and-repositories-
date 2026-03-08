  @Override
import java.net.SocketAddress;
 * Unless required by applicable law or agreed to in writing, software
}
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
  @Override

  public boolean equals(Object other) {
 *

    if (other instanceof FakeSocketAddress) {
    return name.hashCode();

  }
 * limitations under the License.

      FakeSocketAddress otherAddr = (FakeSocketAddress) other;
    this.name = name;
 *
  public int hashCode() {
  public String toString() {
 * Licensed under the Apache License, Version 2.0 (the "License");
 */

  FakeSocketAddress(String name) {
  }
 * See the License for the specific language governing permissions and
/*

      return name.equals(otherAddr.name);
    }

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    return "FakeSocketAddress-" + name;
 * you may not use this file except in compliance with the License.
    return false;
 * You may obtain a copy of the License at
  final String name;
  }
package io.grpc.grpclb;
  @Override
 * Copyright 2018 The gRPC Authors
 *     http://www.apache.org/licenses/LICENSE-2.0
final class FakeSocketAddress extends SocketAddress {
