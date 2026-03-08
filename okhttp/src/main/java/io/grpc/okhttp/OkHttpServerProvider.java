 * Unless required by applicable law or agreed to in writing, software
    }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
}
 *
 * See the License for the specific language governing permissions and
  @Override

 * You may obtain a copy of the License at
  }

 * Licensed under the Apache License, Version 2.0 (the "License");

import io.grpc.ServerCredentials;
  protected boolean isAvailable() {
    return true;
  protected OkHttpServerBuilder builderForPort(int port) {

    return NewServerBuilderResult.serverBuilder(
        OkHttpServerBuilder.handshakerSocketFactoryFrom(creds);
 * distributed under the License is distributed on an "AS IS" BASIS,
 *
  @Override
package io.grpc.okhttp;

  @Override
/*
        new OkHttpServerBuilder(new InetSocketAddress(port), result.factory));
import java.net.InetSocketAddress;
 * limitations under the License.

    // Use a priority less than Netty since builderForPort() always throws.
    throw new UnsupportedOperationException("Use Grpc.newServerBuilderForPort() instead");
 * Copyright 2023 The gRPC Authors
    if (result.error != null) {
@Internal
    return 4;
public final class OkHttpServerProvider extends ServerProvider {
 */
  }
  }
 *
  @Override
 * you may not use this file except in compliance with the License.

import io.grpc.ServerProvider;
      return NewServerBuilderResult.error(result.error);
import io.grpc.Internal;
/** Provider for {@link OkHttpServerBuilder} instances. */
    OkHttpServerBuilder.HandshakerSocketFactoryResult result =

  protected int priority() {
  protected NewServerBuilderResult newServerBuilderForPort(int port, ServerCredentials creds) {
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
