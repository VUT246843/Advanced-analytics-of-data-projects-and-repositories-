  @Override
   * Describe the {@link Transport}.
    this.description = description;
  /**
  final String description;
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
 *     http://www.apache.org/licenses/LICENSE-2.0
  /**
 * All of the supported transports.
  }

      SocketAddressValidator.INET),
   * @throws IllegalArgumentException if the given address is invalid for this transport.
    boolean first = true;

      + "OpenSSL be installed and configured as described in "
      builder.append(": ");
  }
          "Invalid address " + address + " for transport " + this);
  }

  NETTY_NIO(true, "The Netty Java NIO transport. Using this with TLS requires "
 *
    for (Transport transport : Transport.values()) {
   */
public enum Transport {
   *
  }
      if (!first) {

    return builder.toString();
 * you may not use this file except in compliance with the License.
 */

      first = false;
package io.grpc.benchmarks;
  public static String getDescriptionString() {

   */
}
      }

 */
/**
  NETTY_EPOLL(true, "The Netty native EPOLL transport. Using this with TLS requires that "
    this.socketAddressValidator = socketAddressValidator;
 * See the License for the specific language governing permissions and
 * You may obtain a copy of the License at
    }
/*
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Copyright 2016 The gRPC Authors
            SocketAddressValidator socketAddressValidator) {
  public String toString() {
      builder.append(transport);
import java.util.Locale;
    StringBuilder builder = new StringBuilder("Select the transport to use. Options:\n");
        builder.append("\n");
      + "http://netty.io/wiki/forked-tomcat-native.html. Only supported on Linux.",
      builder.append(transport.description);
  public final boolean tlsSupported;
    this.tlsSupported = tlsSupported;

  OK_HTTP(true, "The OkHttp transport.", SocketAddressValidator.INET);
 *
  NETTY_UNIX_DOMAIN_SOCKET(false, "The Netty Unix Domain Socket transport. This currently "
 * limitations under the License.
      SocketAddressValidator.INET),
 * Unless required by applicable law or agreed to in writing, software
    return name().toLowerCase(Locale.ROOT);
      + "does not support TLS.", SocketAddressValidator.UDS),
 * Licensed under the Apache License, Version 2.0 (the "License");
    if (!socketAddressValidator.isValidSocketAddress(address)) {
      + "that the Java bootclasspath be configured with Jetty ALPN boot.",
  final SocketAddressValidator socketAddressValidator;
  public void validateSocketAddress(String address) {
    }
      throw new IllegalArgumentException(
   * Validates the given address for this transport.
  Transport(boolean tlsSupported, String description,
