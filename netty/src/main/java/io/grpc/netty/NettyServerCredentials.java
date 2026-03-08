    return negotiator;
 */
 * Licensed under the Apache License, Version 2.0 (the "License");
 * Copyright 2020 The gRPC Authors
  }
}
 *


 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    return new NettyServerCredentials(negotiator);
 * limitations under the License.
final class NettyServerCredentials extends ServerCredentials {
  }
  }
  public ProtocolNegotiator.ServerFactory getNegotiator() {
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.ServerCredentials;
    this.negotiator = Preconditions.checkNotNull(negotiator, "negotiator");

/** A credential with full control over the security handshake. */
 *


package io.grpc.netty;
 * You may obtain a copy of the License at
 *
  public static ServerCredentials create(ProtocolNegotiator.ServerFactory negotiator) {
  private NettyServerCredentials(ProtocolNegotiator.ServerFactory negotiator) {
 *     http://www.apache.org/licenses/LICENSE-2.0
 * See the License for the specific language governing permissions and
  private final ProtocolNegotiator.ServerFactory negotiator;
/*
import com.google.common.base.Preconditions;
 * you may not use this file except in compliance with the License.
 * Unless required by applicable law or agreed to in writing, software

