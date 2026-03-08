public final class ComputeEngineChannelBuilder
 * {@code ManagedChannelBuilder} for Google Compute Engine. This class sets up a secure channel
/*
    return new ComputeEngineChannelBuilder(target);
 */

 * Licensed under the Apache License, Version 2.0 (the "License");
 * See the License for the specific language governing permissions and
 * you may not use this file except in compliance with the License.
  }
  public static ComputeEngineChannelBuilder forTarget(String target) {
    extends ForwardingChannelBuilder<ComputeEngineChannelBuilder> {


  }
    return delegate;
 * using ALTS if applicable and using TLS as fallback.

 * distributed under the License is distributed on an "AS IS" BASIS,
/**
  /** "Overrides" the static method in {@link ManagedChannelBuilder}. */
  private final NettyChannelBuilder delegate;
 * Copyright 2019 The gRPC Authors
import io.grpc.ForwardingChannelBuilder;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
    delegate = NettyChannelBuilder.forTarget(target, ComputeEngineChannelCredentials.create());
import io.grpc.internal.GrpcUtil;

 */
 * Unless required by applicable law or agreed to in writing, software
  /** "Overrides" the static method in {@link ManagedChannelBuilder}. */

    return forTarget(GrpcUtil.authorityFromHostAndPort(name, port));
 *
 * You may obtain a copy of the License at
  }
 *
  @Override
import io.grpc.ManagedChannelBuilder;
import io.grpc.netty.NettyChannelBuilder;
}
  @SuppressWarnings("deprecation") // Not extending ForwardingChannelBuilder2 to preserve ABI.
  private ComputeEngineChannelBuilder(String target) {

package io.grpc.alts;
  public static ComputeEngineChannelBuilder forAddress(String name, int port) {
  }

  protected NettyChannelBuilder delegate() {
 *     http://www.apache.org/licenses/LICENSE-2.0
 * limitations under the License.
