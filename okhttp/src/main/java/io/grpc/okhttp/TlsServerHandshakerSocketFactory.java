  private final SSLSocketFactory socketFactory;
import javax.net.ssl.SSLSocketFactory;
    sslSocket.setUseClientMode(false);

    this.socketFactory = credentials.getFactory();
 * Unless required by applicable law or agreed to in writing, software
  public TlsServerHandshakerSocketFactory(
  }
    }

import io.grpc.Attributes;
  }
import io.grpc.InternalChannelz;
  private final PlaintextHandshakerSocketFactory delegate = new PlaintextHandshakerSocketFactory();
    attributes = result.attributes.toBuilder()
    SSLSocket sslSocket = (SSLSocket) socket;
import io.grpc.Grpc;
      throw new IOException(
    socket = socketFactory.createSocket(result.socket, null, -1, true);
 *     http://www.apache.org/licenses/LICENSE-2.0
      SslSocketFactoryServerCredentials.ServerCredentials credentials) {

 * Licensed under the Apache License, Version 2.0 (the "License");
import java.util.Arrays;
 *
        new InternalChannelz.Security(new InternalChannelz.Tls(sslSocket.getSession())));
        .set(Grpc.TRANSPORT_ATTR_SSL_SESSION, sslSocket.getSession())
    if (!(socket instanceof SSLSocket)) {
  @Override
    String negotiatedProtocol = OkHttpProtocolNegotiator.get().negotiate(
import java.io.IOException;
import java.net.Socket;
 * distributed under the License is distributed on an "AS IS" BASIS,
      throw new IOException("Expected NPN/ALPN " + expectedProtocol + ": " + negotiatedProtocol);
        null,
          "SocketFactory " + socketFactory + " did not produce an SSLSocket: " + socket.getClass());
        .build();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    HandshakeResult result = delegate.handshake(socket, attributes);
 */
import io.grpc.okhttp.internal.ConnectionSpec;
    connectionSpec.apply(sslSocket, false);
 * See the License for the specific language governing permissions and
    if (!expectedProtocol.toString().equals(negotiatedProtocol)) {
import javax.net.ssl.SSLSocket;
 * Copyright 2022 The gRPC Authors
import io.grpc.internal.GrpcAttributes;
 * you may not use this file except in compliance with the License.
    Protocol expectedProtocol = Protocol.HTTP_2;
 * limitations under the License.
 * You may obtain a copy of the License at
 */

        .set(GrpcAttributes.ATTR_SECURITY_LEVEL, SecurityLevel.PRIVACY_AND_INTEGRITY)
    }
 *
/**
    return new HandshakeResult(socket, attributes,
  public HandshakeResult handshake(Socket socket, Attributes attributes) throws IOException {
        connectionSpec.supportsTlsExtensions() ? Arrays.asList(expectedProtocol) : null);
        sslSocket,
  private final ConnectionSpec connectionSpec;
 *
import io.grpc.SecurityLevel;
}
    this.connectionSpec = credentials.getConnectionSpec();
import io.grpc.okhttp.internal.Protocol;
 * TLS handshaker.
/*
final class TlsServerHandshakerSocketFactory implements HandshakerSocketFactory {

package io.grpc.okhttp;
