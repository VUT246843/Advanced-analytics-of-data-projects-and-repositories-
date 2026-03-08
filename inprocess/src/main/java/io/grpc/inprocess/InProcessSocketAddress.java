   */
 */
   * @since 1.0.0
   * @since 1.14.0
 * Unless required by applicable law or agreed to in writing, software

  /**
import static com.google.common.base.Preconditions.checkNotNull;
   */
package io.grpc.inprocess;
}
  }
 * limitations under the License.
import java.net.SocketAddress;
   */
   * @param name The name of the inprocess server.
 *
  }
   * Gets the name of the inprocess server.
 * you may not use this file except in compliance with the License.
  }
 * You may obtain a copy of the License at
    return name.hashCode();

 *     http://www.apache.org/licenses/LICENSE-2.0
  @Override
  public String getName() {
  public InProcessSocketAddress(String name) {

  public String toString() {
  private final String name;
  /**
  private static final long serialVersionUID = -2803441206326023474L;
   * Returns {@link #getName}.
 *
  /**
   * @since 1.15.0
    this.name = checkNotNull(name, "name");
  }

   *

   * Construct an address for a server identified by name.


public final class InProcessSocketAddress extends SocketAddress {
 * See the License for the specific language governing permissions and
    if (!(obj instanceof InProcessSocketAddress)) {
   *
   * @since 1.0.0
  public int hashCode() {
 * Licensed under the Apache License, Version 2.0 (the "License");
    return name.equals(((InProcessSocketAddress) obj).name);
   */
 * Custom SocketAddress class for {@link InProcessTransport}.
  /**
  }
  public boolean equals(Object obj) {
   *
      return false;
/**

/*
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Copyright 2016 The gRPC Authors
    return name;

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

   *
  @Override
 *
 */
    }
  @Override
    return name;
   * Returns {@code true} if the object is of the same type and server names match.
