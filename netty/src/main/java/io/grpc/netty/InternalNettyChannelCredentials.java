/*
   *
 * You may obtain a copy of the License at
    return NettyChannelCredentials.create(negotiator);
import io.grpc.Internal;
 * distributed under the License is distributed on an "AS IS" BASIS,
        return result.negotiator.getDefaultPort();
public final class InternalNettyChannelCredentials {
 * limitations under the License.
 * you may not use this file except in compliance with the License.

    }
@Internal
 * Unless required by applicable law or agreed to in writing, software
}
  public static InternalProtocolNegotiator.ClientFactory toNegotiator(
      throw new IllegalArgumentException(result.error);

  /** Creates a {@link ChannelCredentials} that will use the provided {@code negotiator}. */
      public int getDefaultPort() {
 *
      public InternalProtocolNegotiator.ProtocolNegotiator newNegotiator() {
 */
/**
 * See the License for the specific language governing permissions and
    final class ClientFactory implements InternalProtocolNegotiator.ClientFactory {

   * Converts a {@link ChannelCredentials} to a negotiator, in similar fashion as for a new channel.
    return new ClientFactory();


        ProtocolNegotiators.from(channelCredentials);
  public static ChannelCredentials create(InternalProtocolNegotiator.ClientFactory negotiator) {
   * @throws IllegalArgumentException if unable to convert

package io.grpc.netty;
  /**
import io.grpc.ChannelCredentials;
        return new InternalProtocolNegotiator.ProtocolNegotiatorAdapter(
    if (result.error != null) {
 *     http://www.apache.org/licenses/LICENSE-2.0
    }
   */
      }

 * Internal {@link NettyChannelCredentials} accessor.  This is intended for usage internal to the
      ChannelCredentials channelCredentials) {
 * gRPC team. If you *really* think you need to use this, contact the gRPC team first.
    final ProtocolNegotiators.FromChannelCredentialsResult result =
      @Override

      @Override
  }
 *
      }
 */
  }
  private InternalNettyChannelCredentials() {}
            result.negotiator.newNegotiator());
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Copyright 2020 The gRPC Authors
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
