  /**
     * field. The headers will be sent in addition to any authentication headers (if username and
   */
     */
  public static final class Builder {
    private SocketAddress proxyAddress;

        && Objects.equal(headers, that.headers)
      this.headers = Collections.unmodifiableMap(
    }

  }


 * Licensed under the Apache License, Version 2.0 (the "License");
   */
      return this;
     * Sets the address to the target.  This is a required field.

import java.net.InetSocketAddress;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

import static com.google.common.base.Preconditions.checkState;
     * null}.
      this.password = password;
        .add("targetAddr", targetAddress)
}
  @Override
     * Sets the password used to connect to the proxy.  This is an optional field and can be {@code
 * You may obtain a copy of the License at
  private HttpConnectProxiedSocketAddress(
    checkNotNull(proxyAddress, "proxyAddress");
   * The builder for {@link HttpConnectProxiedSocketAddress}.
    if (proxyAddress instanceof InetSocketAddress) {
  private final String username;

  }
import static com.google.common.base.Preconditions.checkNotNull;

    private Builder() {
 *
    }
    if (!(o instanceof HttpConnectProxiedSocketAddress)) {

        .add("username", username)
      this.proxyAddress = checkNotNull(proxyAddress, "proxyAddress");
  public InetSocketAddress getTargetAddress() {
 * An {@link ProxiedSocketAddress} for making a connection to an endpoint via an HTTP CONNECT proxy.
import java.util.Map;
  private final SocketAddress proxyAddress;
   */
    return Objects.equal(proxyAddress, that.proxyAddress)
    return username;
    }
    }
  }
   * Returns the address to the target server.
     */
  public SocketAddress getProxyAddress() {

    public Builder setTargetAddress(InetSocketAddress targetAddress) {
 *     http://www.apache.org/licenses/LICENSE-2.0

    private String password;
        .add("hasPassword", password != null)
  }
 * Copyright 2019 The gRPC Authors
    }
import java.net.SocketAddress;
          "The proxy address %s is not resolved", proxyAddress);
    return password;
      checkState(!((InetSocketAddress) proxyAddress).isUnresolved(),
      return new HttpConnectProxiedSocketAddress(
     * Creates an {@code HttpConnectProxiedSocketAddress}.
          new HashMap<>(checkNotNull(headers, "headers")));
   * Returns the address to the proxy, which is already resolved.
    public HttpConnectProxiedSocketAddress build() {
    this.username = username;
  }
    /**
    public Builder setUsername(@Nullable String username) {
    return targetAddress;
   * Returns the password used to connect to the proxy. {@code null} if there is no password.
  @SuppressWarnings("serial")
  /**
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/12479")
 * limitations under the License.
/**
      return this;
    return proxyAddress;
  /**
   */
 */
  /**
    return new Builder();

    /**
public final class HttpConnectProxiedSocketAddress extends ProxiedSocketAddress {
  public int hashCode() {
    /**
import com.google.common.base.MoreObjects;
    /**
   */
 * Unless required by applicable law or agreed to in writing, software
    return Objects.hashCode(proxyAddress, targetAddress, username, password, headers);
      SocketAddress proxyAddress,
    return headers;

        .add("proxyAddr", proxyAddress)
   * Create a new builder.
  public static Builder newBuilder() {
    /**
          proxyAddress, targetAddress, headers, username, password);
     * Sets the address to the proxy, which is already resolved.  This is a required field.
        && Objects.equal(targetAddress, that.targetAddress)

     * Sets custom HTTP headers to be sent during the HTTP CONNECT handshake. This is an optional
  @Override
  private final Map<String, String> headers;
      @Nullable String password) {
     * Sets the username used to connect to the proxy.  This is an optional field and can be {@code
      @Nullable String username,
    }
   * Returns the username used to connect to the proxy. {@code null} if there is no username.
  public boolean equals(Object o) {
    // The resolution must be done by the HttpConnectProxiedSocketAddress producer, because
  public String getPassword() {
        && Objects.equal(username, that.username)
   */
 */
      this.username = username;
    private String username;

  }
        .add("headers", headers)
    }
    private Map<String, String> headers = Collections.emptyMap();
 *
  @Override
  public Map<String, String> getHeaders() {
 *
  }
    this.headers = headers;
      return false;
    }
    checkNotNull(targetAddress, "targetAddress");
    }
  private final String password;
    @Nullable
    public Builder setHeaders(Map<String, String> headers) {
    // consumers may not be allowed to do IO.
        .toString();
import java.util.HashMap;
  private final InetSocketAddress targetAddress;
      InetSocketAddress targetAddress,
   */
     */
  @Nullable

  }
  /**
      return this;
    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/12479")
     */
  private static final long serialVersionUID = 0L;
  @Nullable
     */
      Map<String, String> headers,
     * password are set).
    /**

    private InetSocketAddress targetAddress;
    @Nullable
     * null}.
 * See the License for the specific language governing permissions and
/*
     */
    public Builder setPassword(@Nullable String password) {

 * distributed under the License is distributed on an "AS IS" BASIS,
  }
import com.google.common.base.Objects;

        && Objects.equal(password, that.password);
 * you may not use this file except in compliance with the License.
  /**
  public String toString() {
      return this;
      this.targetAddress = checkNotNull(targetAddress, "targetAddress");
      return this;
  @Nullable

   * Returns the custom HTTP headers to be sent during the HTTP CONNECT handshake.
  public String getUsername() {

  }
        // Intentionally mask out password
  @Nullable
    this.password = password;


    HttpConnectProxiedSocketAddress that = (HttpConnectProxiedSocketAddress) o;
  }
    return MoreObjects.toStringHelper(this)
    public Builder setProxyAddress(SocketAddress proxyAddress) {
package io.grpc;
import javax.annotation.Nullable;

  /**
    this.targetAddress = targetAddress;
    this.proxyAddress = proxyAddress;
import java.util.Collections;
