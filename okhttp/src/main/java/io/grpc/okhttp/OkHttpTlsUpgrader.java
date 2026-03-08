 * Copyright 2014 The gRPC Authors
      return host.substring(1, host.length() - 1);
    spec.apply(sslSocket, false);
   *
  static final List<Protocol> TLS_PROTOCOLS =
import java.util.List;
import com.google.common.base.Preconditions;
   * @see <a href="https://tools.ietf.org/html/rfc5280#section-4.2.1.6">RFC5280</a>
        socket, host, port, true /* auto close */);
 */
import javax.annotation.Nonnull;
package io.grpc.okhttp;
   */
 *
 * Unless required by applicable law or agreed to in writing, software
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * Converts a host from URI to X509 format.
 * A helper class that located in package com.squareup.okhttp, so that we can use OkHttp internals
   * @throws IOException if an IO error was encountered during the upgrade handshake.
        negotiatedProtocol);
        sslSocket, host, spec.supportsTlsExtensions() ? TLS_PROTOCOLS : null);
 * limitations under the License.
      throw new SSLPeerUnverifiedException("Cannot verify hostname: " + host);
/**
 *
    String negotiatedProtocol = OkHttpProtocolNegotiator.get().negotiate(
   * @throws RuntimeException if the upgrade negotiation failed.
    }
  /*
   * HTTP_2 be present and that GRPC_EXP should be preferenced over HTTP_2.
   *
      ConnectionSpec spec) throws IOException {
 * Licensed under the Apache License, Version 2.0 (the "License");
import java.util.Arrays;

import java.io.IOException;
/*
      Collections.unmodifiableList(Arrays.asList(Protocol.HTTP_2));
import io.grpc.okhttp.internal.ConnectionSpec;
  /**
        "Only " + TLS_PROTOCOLS + " are supported, but negotiated protocol is %s",

    return host;

  }
   * omit these brackets in X509 certificate subjectAltName extensions per RFC5280.

 * You may obtain a copy of the License at
import javax.net.ssl.SSLSocketFactory;
        TLS_PROTOCOLS.contains(Protocol.get(negotiatedProtocol)),
   * Upgrades given Socket to be an SSLSocket.
    SSLSocket sslSocket = (SSLSocket) sslSocketFactory.createSocket(
 *     http://www.apache.org/licenses/LICENSE-2.0
import java.net.Socket;
  static String canonicalizeHost(String host) {
    if (!hostnameVerifier.verify(canonicalizeHost(host), sslSocket.getSession())) {
    if (host.startsWith("[") && host.endsWith("]")) {
      @Nonnull HostnameVerifier hostnameVerifier, Socket socket, String host, int port,
    Preconditions.checkNotNull(spec, "spec");
import java.util.Collections;

 * distributed under the License is distributed on an "AS IS" BASIS,
import javax.net.ssl.SSLPeerUnverifiedException;
    Preconditions.checkState(
 *
    Preconditions.checkNotNull(socket, "socket");
final class OkHttpTlsUpgrader {
  @VisibleForTesting
   * @return {@code host} in a form consistent with X509 certificates
  /**
   */
    }

    return sslSocket;
  public static SSLSocket upgrade(SSLSocketFactory sslSocketFactory,
  }
import javax.net.ssl.SSLSocket;
   *
   */
   * @see <a href="https://www.ietf.org/rfc/rfc2732.txt">RFC2732</a>
import javax.net.ssl.HostnameVerifier;
   *
import io.grpc.okhttp.internal.Protocol;
 * to do TLS upgrading.
   * List of ALPN/NPN protocols in order of preference. GRPC_EXP requires that
 * See the License for the specific language governing permissions and
import com.google.common.annotations.VisibleForTesting;
    Preconditions.checkNotNull(sslSocketFactory, "sslSocketFactory");
  @VisibleForTesting
 * you may not use this file except in compliance with the License.
}
   * <p>IPv6 host addresses derived from URIs are enclosed in square brackets per RFC2732, but

 */
