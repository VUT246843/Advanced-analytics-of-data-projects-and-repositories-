import javax.annotation.concurrent.NotThreadSafe;
   * @param s2aAddress the address of the S2A server used to secure the connection.
    public Builder setLocalSpiffeId(String localSpiffeId) {
      return this;
     * Sets the local identity of the client in the form of a SPIFFE ID. The client may set at most
     * identity, if one exists.
      localIdentity = S2AIdentity.fromHostname(localHostname);
 * you may not use this file except in compliance with the License.
    public ChannelCredentials build() {
    checkArgument(!isNullOrEmpty(s2aAddress), "S2A address must not be null or empty.");
      return InternalNettyChannelCredentials.create(buildProtocolNegotiatorFactory());
import static com.google.common.base.Strings.isNullOrEmpty;

    private @Nullable S2AStub stub = null;
   * Creates a channel credentials builder for establishing an S2A-secured connection.
 * use on the client side of a gRPC connection.
 * See the License for the specific language governing permissions and
    /**
    Builder(String s2aAddress, ChannelCredentials s2aChannelCredentials) {
   */

import org.checkerframework.checker.nullness.qual.Nullable;
    }
      checkNotNull(localSpiffeId);
 * Configures gRPC to use S2A for transport security when establishing a secure channel. Only for
    checkNotNull(s2aChannelCredentials, "S2A channel credentials must not be null");
    return new Builder(s2aAddress, s2aChannelCredentials);
     * identity, if one exists.
    private final ChannelCredentials s2aChannelCredentials;
     */

      return this;
    public Builder setLocalHostname(String localHostname) {
  }
import io.grpc.netty.InternalProtocolNegotiator;
import io.grpc.internal.ObjectPool;
      checkNotNull(localHostname);
    @CanIgnoreReturnValue

      this.s2aChannelCredentials = s2aChannelCredentials;
  /** Builds an {@code S2AChannelCredentials} instance. */
 *     http://www.apache.org/licenses/LICENSE-2.0
     * local identity. If no local identity is specified, then the S2A chooses a default local
 *
     * Sets the local identity of the client in the form of a hostname. The client may set at most 1
      return this;
      checkNotNull(stub);

   * @param s2aChannelCredentials the credentials to be used when connecting to the S2A.
    }
    /**
    @CanIgnoreReturnValue
    private final String s2aAddress;
 *
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.Channel;
     */
public final class S2AChannelCredentials {
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Copyright 2024 The gRPC Authors

import io.grpc.s2a.internal.channel.S2AHandshakerServiceChannel;
 * You may obtain a copy of the License at
     */
     * Sets the local identity of the client in the form of a UID. The client may set at most 1
 */
import com.google.common.annotations.VisibleForTesting;
     */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    /**
      this.stub = stub;

    }
import io.grpc.internal.SharedResourcePool;


      checkNotNull(s2aChannelPool, "s2aChannelPool");
   * @return a {@code S2AChannelCredentials.Builder} instance.
 */
  }
import io.grpc.s2a.internal.handshaker.S2AIdentity;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
}
/**
      localIdentity = S2AIdentity.fromSpiffeId(localSpiffeId);
import io.grpc.netty.InternalNettyChannelCredentials;
    /**
      checkNotNull(localUid);
  public static Builder newBuilder(String s2aAddress, ChannelCredentials s2aChannelCredentials) {
  /**
      checkArgument(localIdentity == null, "localIdentity is already set.");
    @CanIgnoreReturnValue
    }
     * local identity. If no local identity is specified, then the S2A chooses a default local
      localIdentity = S2AIdentity.fromUid(localUid);
   *
import static com.google.common.base.Preconditions.checkArgument;
import io.grpc.s2a.internal.handshaker.S2AStub;
      checkArgument(localIdentity == null, "localIdentity is already set.");
import io.grpc.s2a.internal.handshaker.S2AProtocolNegotiatorFactory;
      this.s2aAddress = s2aAddress;
import io.grpc.ExperimentalApi;
  public static final class Builder {

 * Licensed under the Apache License, Version 2.0 (the "License");
  private S2AChannelCredentials() {}
/*
    private @Nullable S2AIdentity localIdentity = null;
    }
import static com.google.common.base.Preconditions.checkNotNull;
      ObjectPool<Channel> s2aChannelPool =
    public Builder setLocalUid(String localUid) {
import io.grpc.ChannelCredentials;


    }
  @NotThreadSafe
 * limitations under the License.
    Builder setStub(S2AStub stub) {
     * Sets the stub to use to communicate with S2A. This is only used for testing that the
          SharedResourcePool.forResource(
     * stream to S2A gets closed.
    }
              S2AHandshakerServiceChannel.getChannelResource(s2aAddress, s2aChannelCredentials));
package io.grpc.s2a;
    @VisibleForTesting
      return S2AProtocolNegotiatorFactory.createClientFactory(localIdentity, s2aChannelPool, stub);
      checkArgument(localIdentity == null, "localIdentity is already set.");
     * 1 local identity. If no local identity is specified, then the S2A chooses a default local
     * identity, if one exists.
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/11533")
      return this;
 *
    InternalProtocolNegotiator.ClientFactory buildProtocolNegotiatorFactory() {

