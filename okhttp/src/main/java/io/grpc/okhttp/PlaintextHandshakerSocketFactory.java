 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * limitations under the License.
        .set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, socket.getRemoteSocketAddress())
import io.grpc.internal.GrpcAttributes;
import io.grpc.Grpc;

 * you may not use this file except in compliance with the License.
/**
  public HandshakeResult handshake(Socket socket, Attributes attributes) throws IOException {
 */
        .set(Grpc.TRANSPORT_ATTR_LOCAL_ADDR, socket.getLocalSocketAddress())
 *
import io.grpc.SecurityLevel;
 * distributed under the License is distributed on an "AS IS" BASIS,
final class PlaintextHandshakerSocketFactory implements HandshakerSocketFactory {
import java.net.Socket;
 */
 * Licensed under the Apache License, Version 2.0 (the "License");
}

/*
 * Copyright 2022 The gRPC Authors
 * See the License for the specific language governing permissions and

  @Override
  }
 *
 *
    return new HandshakeResult(socket, attributes, null);
 * Unless required by applicable law or agreed to in writing, software
 *     http://www.apache.org/licenses/LICENSE-2.0
        .build();
import io.grpc.Attributes;
 * You may obtain a copy of the License at
        .set(GrpcAttributes.ATTR_SECURITY_LEVEL, SecurityLevel.NONE)
    attributes = attributes.toBuilder()
import java.io.IOException;
 * No-thrills plaintext handshaker.
package io.grpc.okhttp;
