 * Unless required by applicable law or agreed to in writing, software
 * See the License for the specific language governing permissions and
 * You may obtain a copy of the License at
import com.google.common.base.Preconditions;
import io.grpc.ChannelCredentials;
  private final ProtocolNegotiator.ClientFactory negotiator;
  }
 */



  @Override
 *

 *
  private NettyChannelCredentials(ProtocolNegotiator.ClientFactory negotiator) {
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
 * you may not use this file except in compliance with the License.
  public ChannelCredentials withoutBearerTokens() {
final class NettyChannelCredentials extends ChannelCredentials {
  }
/*
 * Licensed under the Apache License, Version 2.0 (the "License");
/** A credential with full control over the security handshake. */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    return new NettyChannelCredentials(negotiator);
    this.negotiator = Preconditions.checkNotNull(negotiator, "negotiator");

 * Copyright 2020 The gRPC Authors
 *     http://www.apache.org/licenses/LICENSE-2.0

  }
}
 *
    return negotiator;

package io.grpc.netty;
  public ProtocolNegotiator.ClientFactory getNegotiator() {
 * limitations under the License.
  public static ChannelCredentials create(ProtocolNegotiator.ClientFactory negotiator) {
    return this;
