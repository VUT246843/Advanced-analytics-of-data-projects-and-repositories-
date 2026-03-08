 *     http://www.apache.org/licenses/LICENSE-2.0
  }
}
  private final NettyChannelBuilder delegate;
 * You may obtain a copy of the License at

  @SuppressWarnings("deprecation") // Not extending ForwardingChannelBuilder2 to preserve ABI.
 *

import io.grpc.internal.GrpcUtil;
 * See the License for the specific language governing permissions and
  @Override
 * distributed under the License is distributed on an "AS IS" BASIS,
 */
 *
 */
 * Unless required by applicable law or agreed to in writing, software
public final class GoogleDefaultChannelBuilder
import io.grpc.ForwardingChannelBuilder;
  }

 * using ALTS if applicable and using TLS as fallback.
  private GoogleDefaultChannelBuilder(String target) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }

  /** "Overrides" the static method in {@link ManagedChannelBuilder}. */
  public static GoogleDefaultChannelBuilder forAddress(String name, int port) {

 *
 * limitations under the License.
/*

    return delegate;
 * Licensed under the Apache License, Version 2.0 (the "License");
    return new GoogleDefaultChannelBuilder(target);
    delegate = NettyChannelBuilder.forTarget(target, GoogleDefaultChannelCredentials.create());
  }
import io.grpc.ManagedChannelBuilder;
    extends ForwardingChannelBuilder<GoogleDefaultChannelBuilder> {
package io.grpc.alts;
  public static GoogleDefaultChannelBuilder forTarget(String target) {
 * you may not use this file except in compliance with the License.
  /** "Overrides" the static method in {@link ManagedChannelBuilder}. */
import io.grpc.netty.NettyChannelBuilder;
    return forTarget(GrpcUtil.authorityFromHostAndPort(name, port));
/**
 * Copyright 2018 The gRPC Authors
 * Google default version of {@code ManagedChannelBuilder}. This class sets up a secure channel
  protected NettyChannelBuilder delegate() {


