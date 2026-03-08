  /**
   *
   * Chromium's binary-framed protocol that includes header compression,
}
 * the protocol (http/1.1, spdy/3.1, etc.). OkHttp uses the word <i>protocol</i>
public enum Protocol {
    if (protocol.equals(HTTP_1_0.protocol)) return HTTP_1_0;
    if (protocol.equals(HTTP_1_1.protocol)) return HTTP_1_1;

   */

 */
   * default.

  /**
  }
 *
   * HTTP/1.1 semantics are layered on HTTP/2.
   * An obsolete plaintext framing that does not use persistent sockets by
  private final String protocol;
   * <p>HTTP/2 requires deployments of HTTP/2 that use TLS 1.2 support
   * Returns the string used to identify this protocol for ALPN, like
    return protocol;
    if (protocol.equals(SPDY_3.protocol)) return SPDY_3;
 *
 * Licensed under the Apache License, Version 2.0 (the "License");

 * selection.
   * A plaintext framing that includes persistent connections.
   */
  /**
   * @throws IOException if {@code protocol} is unknown.
 * Forked from OkHttp 2.5.0
  /**

  @Override public String toString() {

   * of the SPDY spec.
   * 3.1</a>. Future releases of OkHttp may use this identifier for a newer draft
   * Returns the protocol identified by {@code protocol}.
  SPDY_3("spdy/3.1"),
   */

import java.io.IOException;
 * limitations under the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * "http/1.1", "spdy/3.1" or "h2".
  public static Protocol get(String protocol) throws IOException {

 *
/**
   * revisions to that spec.
  Protocol(String protocol) {
 * You may obtain a copy of the License at
   *
   * href="http://dev.chromium.org/spdy/spdy-protocol/spdy-protocol-draft3-1">draft
 *
   * multiplexing multiple requests on the same socket, and server-push.
 * you may not use this file except in compliance with the License.
  }
  HTTP_1_1("http/1.1"),
  }
   * , present in Java 8+ and Android 5+. Servers that enforce this may send an
 */
   *
   */
 * See the License for the specific language governing permissions and
 * Copyright (C) 2014 Square, Inc.
   * exception message including the string {@code INADEQUATE_SECURITY}.
  /**
 * href="http://tools.ietf.org/html/draft-ietf-tls-applayerprotoneg">ALPN</a>
package io.grpc.okhttp.internal;
   * <p>This version of OkHttp implements <a
/*
   * {@linkplain CipherSuite#TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256}
  HTTP_1_0("http/1.0"),
  HTTP_2("h2");
  /**
 * Protocols that OkHttp implements for <a
 */
 * to identify how HTTP messages are framed.
/*
    // Unroll the loop over values() to save an allocation.
   */
   * <p>This version of OkHttp implements SPDY 3 <a
   * HTTP/1.1 semantics are layered on SPDY/3.
    if (protocol.equals(HTTP_2.protocol)) return HTTP_2;
   * href="http://www.ietf.org/rfc/rfc2616.txt">RFC 2616</a>, and tracks
 * distributed under the License is distributed on an "AS IS" BASIS,
   */
    throw new IOException("Unexpected protocol: " + protocol);
 * <h3>Protocol vs Scheme</h3>
   * multiplexing multiple requests on the same socket, and server-push.
 *      http://www.apache.org/licenses/LICENSE-2.0
   * The IETF's binary-framed protocol that includes header compression,


    this.protocol = protocol;
 * Despite its name, {@link java.net.URL#getProtocol()} returns the
 * Unless required by applicable law or agreed to in writing, software
 * {@linkplain java.net.URI#getScheme() scheme} (http, https, etc.) of the URL, not
