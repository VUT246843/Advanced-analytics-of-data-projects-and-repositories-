
      ServerCredentials creds) {
public final class InternalServerProvider {
 * limitations under the License.
 *
 * Copyright 2022 The gRPC Authors
  }
@Internal
 * You may obtain a copy of the License at
 * Unless required by applicable law or agreed to in writing, software
}
 *

import io.grpc.ServerProvider.NewServerBuilderResult;
 *     http://www.apache.org/licenses/LICENSE-2.0
/*
  private InternalServerProvider() {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Licensed under the Apache License, Version 2.0 (the "License");


 *
package io.grpc;
 * See the License for the specific language governing permissions and
  }
    return provider.newServerBuilderForPort(port, creds);
  }
    return provider.builderForPort(port);
 * distributed under the License is distributed on an "AS IS" BASIS,
  public static ServerBuilder<?> builderForPort(ServerProvider provider, int port) {
/** Internal accessor for {@link ServerProvider}. */

 * you may not use this file except in compliance with the License.

  public static NewServerBuilderResult newServerBuilderForPort(ServerProvider provider, int port,
 */
