      ((NettyChannelBuilder) result.getChannelBuilder())
import java.net.SocketAddress;
  @Override
import io.netty.channel.unix.DomainSocketAddress;
}
 * You may obtain a copy of the License at
  public boolean isAvailable() {
    Preconditions.checkState(isAvailable());


 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
/** Provider for {@link NettyChannelBuilder} instances for UDS channels. */
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
import io.grpc.Internal;

    throw new AssertionError("NettyChannelProvider shadows this implementation");
  public NettyChannelBuilder builderForAddress(String name, int port) {
  @Override
public final class UdsNettyChannelProvider extends ManagedChannelProvider {
@Internal

  }
 * limitations under the License.
 */
    if (result.getChannelBuilder() != null) {
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
  @Override
    }
 *     http://www.apache.org/licenses/LICENSE-2.0
 * you may not use this file except in compliance with the License.
  @Override

  @Override
    return (Utils.EPOLL_DOMAIN_CLIENT_CHANNEL_TYPE != null);
 *
    return result;
    NewChannelBuilderResult result = new NettyChannelProvider().newChannelBuilder(target, creds);
 * Copyright 2015 The gRPC Authors
 * See the License for the specific language governing permissions and
          .eventLoopGroupPool(SharedResourcePool.forResource(Utils.DEFAULT_WORKER_EVENT_LOOP_GROUP))
import java.util.Collections;
package io.grpc.netty;
 * Unless required by applicable law or agreed to in writing, software
  public NettyChannelBuilder builderForTarget(String target) {
    throw new AssertionError("NettyChannelProvider shadows this implementation");
/*
  @Override
          .channelType(Utils.EPOLL_DOMAIN_CLIENT_CHANNEL_TYPE, DomainSocketAddress.class);
    return 3;

  }

import io.grpc.ChannelCredentials;

  protected Collection<Class<? extends SocketAddress>> getSupportedSocketAddressTypes() {

  }
  public NewChannelBuilderResult newChannelBuilder(String target, ChannelCredentials creds) {
import java.util.Collection;
  }
 *
 *
import io.grpc.internal.SharedResourcePool;
import com.google.common.base.Preconditions;
    return Collections.singleton(DomainSocketAddress.class);
import io.grpc.ManagedChannelProvider;
  public int priority() {
