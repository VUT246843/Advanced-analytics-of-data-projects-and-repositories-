            "TLS unsupported with the " + config.transport + " transport");
 * Licensed under the Apache License, Version 2.0 (the "License");
      this(type, description, defaultValue, false);
    public boolean isRequired() {

import java.net.InetSocketAddress;
          int port = addr.getPort() == 0 ? Utils.pickUnusedPort() : addr.getPort();

 * Copyright 2015 The gRPC Authors
    private final boolean tlsSupported;
        SocketAddressValidator.INET),
        builder.append(transport.description);
    public String getName() {
 */

    @Override
    public String toString() {

    }
    private final String type;
    }
     *
    FLOW_CONTROL_WINDOW("BYTES", "The HTTP/2 flow control window.",
 * You may obtain a copy of the License at
        "" + DEFAULT.flowControlWindow) {
      if (config.tls && !config.transport.tlsSupported) {
      protected void setServerValue(ServerConfiguration config, String value) {
    ADDRESS("STR", "Socket address (host:port) or Unix Domain Socket file name "
import java.util.Collection;

  }
    }
 * Unless required by applicable law or agreed to in writing, software
    NETTY_EPOLL(true, "The Netty native EPOLL transport. Using this with TLS requires that "

          InetSocketAddress addr = (InetSocketAddress) address;
          // Re-create the address so that the server is available on all local addresses.
        config.flowControlWindow = parseInt(value);
  }

    }
import java.util.List;
      return builder.toString();

  }
        + "OpenSSL be installed and configured as described in "
    NETTY_UNIX_DOMAIN_SOCKET(false, "The Netty Unix Domain Socket transport. This currently "
   * All of the supported transports.
    @Override
   */
    },
  int flowControlWindow = NettyChannelBuilder.DEFAULT_FLOW_CONTROL_WINDOW;

    public String getDescription() {

      protected void setServerValue(ServerConfiguration config, String value) {
     * Validates the given address for this transport.
        + "(unix:///path/to/file), depending on the transport selected.", null, true) {
    static String getDescriptionString() {
        first = false;
              SocketAddressValidator socketAddressValidator) {

    }

        if (address instanceof InetSocketAddress) {
import java.util.Collections;
        SocketAddressValidator.INET),
        SocketAddressValidator.UDS);
  static Builder newBuilder() {
    @Override
import static java.lang.Integer.parseInt;
    public void setValue(Configuration config, String value) {
      this.description = description;
/*
    public String getDefaultValue() {
    }
      // Verify that the address type is correct for the transport type.
    private Builder() {
    ServerParam(String type, String description, String defaultValue, boolean required) {
  boolean directExecutor;

      if (!socketAddressValidator.isValidSocketAddress(address)) {
            "Invalid address " + address + " for transport " + this);
    @Override
        + "http://netty.io/wiki/forked-tomcat-native.html. Only supported on Linux.",
    @Override
      }
      this.required = required;
  }
  private static final ServerConfiguration DEFAULT = new ServerConfiguration();
    TRANSPORT("STR", Transport.getDescriptionString(), DEFAULT.transport.toString()) {
      return required;

    };
    protected ServerConfiguration newConfiguration() {
    private static List<Param> supportedParams() {
 *
    }
        config.tls = parseBoolean(value);

    }
  }
    },
    Transport(boolean tlsSupported, String description,

  public enum Transport {
      return PARAMS;

    private final String description;
 * Configuration options for benchmark servers.
          builder.append("\n");
  static class Builder extends AbstractConfigurationBuilder<ServerConfiguration> {
    ServerParam(String type, String description, String defaultValue) {
      return name().toLowerCase(Locale.ROOT);
      }
import static io.grpc.benchmarks.Utils.parseBoolean;
        config.transport = Transport.valueOf(value.toUpperCase(Locale.ROOT));
    NETTY_NIO(true, "The Netty Java NIO transport. Using this with TLS requires "
      config.transport.validateSocketAddress(config.address);
        + "that the Java bootclasspath be configured with Jetty ALPN boot.",
        config.address = address;
    @Override
    TLS("", "Enable TLS.", "" + DEFAULT.tls) {
class ServerConfiguration implements Configuration {
package io.grpc.benchmarks.qps;
    public String getType() {
import java.util.Locale;
      }

      return Collections.unmodifiableList(new ArrayList<Param>(
  private ServerConfiguration() {
          address = new InetSocketAddress(port);
      @Override
    @Override
  /**

import java.util.ArrayList;
  boolean tls;
    }
      for (Transport transport : Transport.values()) {
      this.socketAddressValidator = socketAddressValidator;
    }
    private final String defaultValue;
        builder.append(": ");
    protected ServerConfiguration build0(ServerConfiguration config) {

        if (!first) {
    private final String description;
 * distributed under the License is distributed on an "AS IS" BASIS,
  enum ServerParam implements AbstractConfigurationBuilder.Param {

      @Override
        + "does not support TLS.",
      return name().toLowerCase(Locale.ROOT);
      setServerValue((ServerConfiguration) config, value);
    return new Builder();
import io.grpc.netty.NettyChannelBuilder;
 * See the License for the specific language governing permissions and
      }
        }
 * you may not use this file except in compliance with the License.
    /**
    }
  SocketAddress address;
import java.util.Arrays;
import io.grpc.benchmarks.Utils;
        throw new IllegalArgumentException(

    },
      }
     * @throws IllegalArgumentException if the given address is invalid for this transport.
    private final SocketAddressValidator socketAddressValidator;
 */
        }
 *     http://www.apache.org/licenses/LICENSE-2.0
      protected void setServerValue(ServerConfiguration config, String value) {
     */
      this.type = type;
      StringBuilder builder = new StringBuilder("Select the transport to use. Options:\n");

        config.directExecutor = parseBoolean(value);
    }
        throw new IllegalArgumentException(
      return type;

      @Override
      this.tlsSupported = tlsSupported;

    }

    @Override
    void validateSocketAddress(SocketAddress address) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * limitations under the License.
      }
    }
}
import java.net.SocketAddress;

        builder.append(transport);
      return config;
    DIRECTEXECUTOR("", "Don't use a threadpool for RPC calls, instead execute calls directly "
      @Override
      return new ServerConfiguration();
      }
import io.grpc.benchmarks.SocketAddressValidator;

    @Override
    protected abstract void setServerValue(ServerConfiguration config, String value);
    },
 *
      }
/**
 *
          Arrays.asList(ServerParam.values())));
    }
    protected Collection<Param> getParams() {
  Transport transport = Transport.NETTY_NIO;
      return description;
      boolean first = true;
      @Override
    @Override
        + "in the transport thread.", "" + DEFAULT.directExecutor) {


      protected void setServerValue(ServerConfiguration config, String value) {
    private static final List<Param> PARAMS = supportedParams();
      protected void setServerValue(ServerConfiguration config, String value) {
        SocketAddress address = Utils.parseServerSocketAddress(value);
    private final boolean required;
      this.description = description;
    }
    }
      return defaultValue;
      this.defaultValue = defaultValue;

