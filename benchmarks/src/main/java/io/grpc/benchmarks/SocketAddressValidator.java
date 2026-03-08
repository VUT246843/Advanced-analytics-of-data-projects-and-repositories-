 * Copyright 2015 The gRPC Authors
    }
    }
    @Override
import com.google.errorprone.annotations.Immutable;
 * You may obtain a copy of the License at
public interface SocketAddressValidator {
   * Returns {@code true} if the given address is valid.
  };
    public boolean isValidSocketAddress(String address) {

    @Override
    }
 *
 * limitations under the License.
  /**
 * you may not use this file except in compliance with the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
/**
  /**
@Immutable
  SocketAddressValidator UDS = new SocketAddressValidator() {
      return "DomainSocketAddress".equals(address.getClass().getSimpleName());
      return address instanceof InetSocketAddress;
  boolean isValidSocketAddress(SocketAddress address);

      return address.startsWith("unix://");
   * Returns {@code true} if the given address is valid.
import java.net.SocketAddress;

 * Unless required by applicable law or agreed to in writing, software

 *
   * Verifier for {@link InetSocketAddress}es.
    public boolean isValidSocketAddress(String address) {
    @Override
   */
 * See the License for the specific language governing permissions and
    public boolean isValidSocketAddress(SocketAddress address) {
    public boolean isValidSocketAddress(SocketAddress address) {

  SocketAddressValidator INET = new SocketAddressValidator() {
    @Override
package io.grpc.benchmarks;
 *     http://www.apache.org/licenses/LICENSE-2.0
/*
   */
 * Verifies whether or not the given {@link SocketAddress} is valid.
 * Licensed under the Apache License, Version 2.0 (the "License");
import java.net.InetSocketAddress;
   */
   */
    }

 *
 * distributed under the License is distributed on an "AS IS" BASIS,
  };
  boolean isValidSocketAddress(String address);
   * Verifier for Netty Unix Domain Socket addresses.


 */
  /**
}
      return !address.startsWith("unix://");
  /**
 */
