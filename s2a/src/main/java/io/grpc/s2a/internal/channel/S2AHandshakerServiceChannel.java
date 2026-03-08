    private final String targetAddress;
import static com.google.common.base.Preconditions.checkNotNull;
 * // Send an RPC over the channel to the S2A server running at localhost:1234.
      this.targetAddress = targetAddress;
  /**
    public String toString() {

  public static Resource<Channel> getChannelResource(
    /**

 * you may not use this file except in compliance with the License.
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import javax.annotation.concurrent.ThreadSafe;
              .build();

   * @param s2aChannelCredentials the credentials to use when establishing a connection to the S2A.
   */
public final class S2AHandshakerServiceChannel {

 */
 * limitations under the License.
     * Creates a {@code ManagedChannel} instance to the service running at {@code
 *
 * Resource<Channel> resource = S2AHandshakerServiceChannel.getChannelResource("localhost:1234",
}
     * targetAddress}.
 * Copyright 2024 The gRPC Authors
      return "grpc-s2a-channel";
 * See the License for the specific language governing permissions and
    public Channel create() {
    /** Destroys a {@code ManagedChannel} instance. */

   *
 * <p>Typical usage pattern is below:
    checkNotNull(s2aAddress);

      channel.shutdownNow();
    @Override
 * You may obtain a copy of the License at
  private S2AHandshakerServiceChannel() {}

   */
      this.channelCredentials = channelCredentials;
 *
package io.grpc.s2a.internal.channel;
 * Licensed under the Apache License, Version 2.0 (the "License");
   *     running at {@code s2aAddress}.
   * @param s2aAddress the address of the S2A, typically in the format {@code host:port}.
 *
/**
@ThreadSafe

  private static class ChannelResource implements Resource<Channel> {
    }
   * Defines how to create and destroy a {@link Channel} instance that uses shared resources. A
    @Override
  /**
    }
 * and a channel must be returned to the {@code Resource<Channel>} when it is no longer needed.
   * running at {@code s2aAddress}.
    private final ChannelCredentials channelCredentials;
 * }</pre>
              .directExecutor()
import static java.util.concurrent.TimeUnit.SECONDS;
 * Resource<Channel>} is a factory for creating gRPC channels to the S2A server at a given address,
 * <p>This is done as follows: for an S2A server, provides an implementation of gRPC's {@link
import io.grpc.internal.SharedResourceHolder.Resource;
     */

    }
   * at {@code targetAddress}.
      ManagedChannel channel = (ManagedChannel) instanceChannel;
    return new ChannelResource(s2aAddress, s2aChannelCredentials);
import io.grpc.ChannelCredentials;
              .idleTimeout(5, SECONDS)
   * @return a {@link ChannelResource} instance that manages a {@link Channel} to the S2A server
import io.grpc.netty.NettyChannelBuilder;
    public void close(Channel instanceChannel) {
 * If credentials are provided, they are used to secure the channel.
import io.grpc.Channel;
 * distributed under the License is distributed on an "AS IS" BASIS,
/*
import io.grpc.ManagedChannel;
      return NettyChannelBuilder.forTarget(targetAddress, channelCredentials)
 * Unless required by applicable law or agreed to in writing, software
      checkNotNull(instanceChannel);
    @Override
  }
 *
 *

    }
 * SharedResourceHolder.Resource} interface called a {@code Resource<Channel>}. A {@code
 * Channel channel = resource.create();
 * <pre>{@code
 * resource.close(channel);
      String s2aAddress, ChannelCredentials s2aChannelCredentials) {
   * channel created by {@code ChannelResource} is a plaintext, local channel to the service running
 * Provides APIs for managing gRPC channels to an S2A server. Each channel is local and plaintext.
   * Returns a {@link SharedResourceHolder.Resource} instance for managing channels to an S2A server
 *     http://www.apache.org/licenses/LICENSE-2.0
    public ChannelResource(String targetAddress, ChannelCredentials channelCredentials) {
 * creds);
 */
  }
