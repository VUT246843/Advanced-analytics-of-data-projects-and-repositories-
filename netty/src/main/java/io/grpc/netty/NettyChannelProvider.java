import io.grpc.ChannelCredentials;
  }
public final class NettyChannelProvider extends ManagedChannelProvider {

  @Override

  @Override
  public NewChannelBuilderResult newChannelBuilder(String target, ChannelCredentials creds) {
import java.util.Collection;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Override
 *     http://www.apache.org/licenses/LICENSE-2.0
import java.net.SocketAddress;
import io.grpc.Internal;
      return NewChannelBuilderResult.error(result.error);
    return NettyChannelBuilder.forTarget(target);

  protected Collection<Class<? extends SocketAddress>> getSupportedSocketAddressTypes() {
 */
}
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
    }
  public boolean isAvailable() {
  public NettyChannelBuilder builderForAddress(String name, int port) {
  @Override
    if (result.error != null) {
  }
  }

  }
 * See the License for the specific language governing permissions and
/** Provider for {@link NettyChannelBuilder} instances. */
  @Override
    return 5;
package io.grpc.netty;
  public int priority() {
 * you may not use this file except in compliance with the License.
 *
    return true;
 * Licensed under the Apache License, Version 2.0 (the "License");
 * You may obtain a copy of the License at
/*



  @Override
    ProtocolNegotiators.FromChannelCredentialsResult result = ProtocolNegotiators.from(creds);
 *
import io.grpc.ManagedChannelProvider;

  }
        new NettyChannelBuilder(target, creds, result.callCredentials, result.negotiator));
    return NewChannelBuilderResult.channelBuilder(
 * Unless required by applicable law or agreed to in writing, software
    return NettyChannelBuilder.getSupportedSocketAddressTypes();
  }
  public NettyChannelBuilder builderForTarget(String target) {
    return NettyChannelBuilder.forAddress(name, port);
 * Copyright 2015 The gRPC Authors
@Internal
 * limitations under the License.
