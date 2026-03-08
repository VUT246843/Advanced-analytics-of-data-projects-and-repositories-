    return provider.builderForAddress(name, port);
  }
      String target, ChannelCredentials creds) {

@Internal

/** Internal accessor for {@link ManagedChannelProvider}. */
 * Licensed under the Apache License, Version 2.0 (the "License");
  public static ManagedChannelBuilder<?> builderForAddress(ManagedChannelProvider provider,
  private InternalManagedChannelProvider() {
/*
public final class InternalManagedChannelProvider {
 */
  public static boolean isAvailable(ManagedChannelProvider provider) {
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
 *
}
  }
import io.grpc.ManagedChannelProvider.NewChannelBuilderResult;
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * limitations under the License.

      String target) {
 *

 * You may obtain a copy of the License at

package io.grpc;
      String name, int port) {
  public static ManagedChannelBuilder<?> builderForTarget(ManagedChannelProvider provider,

    return provider.newChannelBuilder(target, creds);
 * See the License for the specific language governing permissions and

    return provider.builderForTarget(target);
  }
  }

 * Copyright 2022 The gRPC Authors
  public static NewChannelBuilderResult newChannelBuilder(ManagedChannelProvider provider,
    return provider.isAvailable();
 * you may not use this file except in compliance with the License.
 *
