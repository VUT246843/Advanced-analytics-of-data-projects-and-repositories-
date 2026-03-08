  final class ClientTransportOptions {
import java.util.Collection;
  @CheckReturnValue
    }
    /** Sets the non-null authority. */
    public Attributes getEagAttributes() {
      SocketAddress serverAddress,
   */
          && this.eagAttributes.equals(that.eagAttributes)
        return false;

   */

   * object is discarded. This allows using {@code final} for those fields as well as avoids
   * usage.
    }

/** Pre-configured factory for creating {@link ConnectionClientTransport} instances. */
    public ClientTransportOptions setAuthority(String authority) {
 *
      return eagAttributes;
   * Options passed to {@link #newClientTransport}. Although it is safe to save this object if
    }
  }

    }
    }
      this.connectProxiedSocketAddr = connectProxiedSocketAddr;

  }
   *
   * received, it is generally expected that the useful fields are copied and then the options
      return connectProxiedSocketAddr;
  ConnectionClientTransport newClientTransport(
   * {@link #newClientTransport}. No guarantees about thread-safety are made.
   * ChannelCredentials is not supported by the current ClientTransportFactory settings.
    public ClientTransportOptions setUserAgent(@Nullable String userAgent) {
    /** Sets the non-null EquivalentAddressGroup's attributes. */
   * Returns the {@link SocketAddress} types this transport supports.


public interface ClientTransportFactory extends Closeable {
    public ClientTransportOptions setChannelLogger(ChannelLogger channelLogger) {
   *
      this.userAgent = userAgent;
  /**
    private ChannelLogger channelLogger;
      return channelLogger;
   */
import io.grpc.Attributes;

/*
 * Copyright 2014 The gRPC Authors
 *
  ScheduledExecutorService getScheduledExecutorService();
      this.channelLogger = channelLogger;
      return this;

      return this;
import java.net.SocketAddress;
      this.callCredentials = callCredentials;
import java.io.Closeable;
package io.grpc.internal;

   * <p>The executor should not be used after the factory has been closed. The caller should ensure
   */
      this.eagAttributes = eagAttributes;
   * <a href="https://github.com/grpc/grpc-java/issues/1981">known issue</a> that ClientCallImpl may
   */
      return authority;
      Preconditions.checkNotNull(eagAttributes, "eagAttributes");
 *
import io.grpc.ChannelCredentials;
      }

   * Swaps to a new ChannelCredentials with all other settings unchanged. Returns null if the
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      return this.authority.equals(that.authority)
   * @param options additional configuration
    }

 * Unless required by applicable law or agreed to in writing, software
    @Nullable
 */
    private String authority = "unknown-authority";
        @Nullable HttpConnectProxiedSocketAddress connectProxiedSocketAddr) {
    }
        ClientTransportFactory transportFactory, @Nullable CallCredentials callCredentials) {
      return this;
    private Attributes eagAttributes = Attributes.EMPTY;
   * Releases any resources.


    final ClientTransportFactory transportFactory;
  void close();
      ClientTransportOptions options,
  @Override

    public String getUserAgent() {
    @Nullable private String userAgent;
    @Nullable
 *     http://www.apache.org/licenses/LICENSE-2.0

   * any outstanding tasks are cancelled before the factory is closed. However, it is a
  Collection<Class<? extends SocketAddress>> getSupportedSocketAddressTypes();
 * You may obtain a copy of the License at
  SwapChannelCredentialsResult swapChannelCredentials(ChannelCredentials channelCreds);
    public ClientTransportOptions setHttpConnectProxiedSocketAddress(
    @Nullable final CallCredentials callCredentials;
      return userAgent;
import java.util.concurrent.ScheduledExecutorService;
import io.grpc.CallCredentials;
          && Objects.equal(this.userAgent, that.userAgent)
   * callee; the caller should not reuse or read from the options after this method is called.
      this.authority = Preconditions.checkNotNull(authority, "authority");
   * <p>After this method has been called, it's no longer valid to call
   * @param channelLogger logger for the transport.
      return this;
    public ClientTransportOptions setEagAttributes(Attributes eagAttributes) {
}
    }
import javax.annotation.Nullable;
    @Override
    }
      return Objects.hashCode(authority, eagAttributes, userAgent, connectProxiedSocketAddr);
import com.google.common.base.Objects;
   *

      if (!(o instanceof ClientTransportOptions)) {
  @Nullable
    public ChannelLogger getChannelLogger() {
 * See the License for the specific language governing permissions and
 * Licensed under the Apache License, Version 2.0 (the "License");
import com.google.errorprone.annotations.CheckReturnValue;
    }
    @Nullable private HttpConnectProxiedSocketAddress connectProxiedSocketAddr;
    public boolean equals(Object o) {
 * limitations under the License.
   * to allow cancelled scheduled runnables to be GCed.
import io.grpc.HttpConnectProxiedSocketAddress;
  final class SwapChannelCredentialsResult {
  /**
   */
 * distributed under the License is distributed on an "AS IS" BASIS,
   * Creates an unstarted transport for exclusive use. Ownership of {@code options} is passed to the
    }

    public int hashCode() {
  /**
import com.google.common.base.Preconditions;
import io.grpc.ChannelLogger;
      ChannelLogger channelLogger);
    }
  /**
   * retaining unused objects contained in the options.
  /**
      ClientTransportOptions that = (ClientTransportOptions) o;
    }
   * @param serverAddress the address that the transport is connected to
    public SwapChannelCredentialsResult(

 * you may not use this file except in compliance with the License.

    public HttpConnectProxiedSocketAddress getHttpConnectProxiedSocketAddress() {
    @Override
    public String getAuthority() {


  /**
   * Returns an executor for scheduling provided by the transport. The service should be configured
      this.transportFactory = Preconditions.checkNotNull(transportFactory, "transportFactory");
          && Objects.equal(this.connectProxiedSocketAddr, that.connectProxiedSocketAddr);
   * use this executor after close, so implementations should not go out of their way to prevent
      return this;
