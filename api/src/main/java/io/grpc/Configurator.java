  /**
   */
 *
  default void configureChannelBuilder(ManagedChannelBuilder<?> channelBuilder) {}
 * See the License for the specific language governing permissions and
 * you may not use this file except in compliance with the License.
 * Copyright 2024 The gRPC Authors
 * distributed under the License is distributed on an "AS IS" BASIS,
/*


 *     http://www.apache.org/licenses/LICENSE-2.0
   *
   * @param serverBuilder the server builder being constructed
 * Provides hooks for modifying gRPC channels and servers during their construction.
   */
  /**
}
 * Unless required by applicable law or agreed to in writing, software
/**
   *
package io.grpc;
 */
   * @param channelBuilder the channel builder being constructed
 */

 * limitations under the License.
   * Allows implementations to modify the channel builder.
 * Licensed under the Apache License, Version 2.0 (the "License");
interface Configurator {
 * You may obtain a copy of the License at
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  default void configureServerBuilder(ServerBuilder<?> serverBuilder) {}
 *
 *
   * Allows implementations to modify the server builder.
