 */
package io.grpc;
  public void transportTerminated(Attributes transportAttrs) {
 * distributed under the License is distributed on an "AS IS" BASIS,
   * Called when a transport is ready to accept traffic (when a connection has been established).
    return transportAttrs;
  public Attributes transportReady(Attributes transportAttrs) {
   * Called when a transport completed shutting down. All resources have been released.
 * limitations under the License.
 * You may obtain a copy of the License at
 * you may not use this file except in compliance with the License.
   */
  /**
   * The default implementation is a no-op.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Listens on the client transport life-cycle events. These filters do not have the capability
   * @param transportAttrs the effective transport attributes, which is what is returned by {@link
 *

   * @param transportAttrs current transport attributes
@ExperimentalApi("https://gitub.com/grpc/grpc-java/issues/10652")
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
 * for transport observability. Multiple filters may be registered to the client.
  /**

  }
 * to modify the channels or transport life-cycle event behavior, but they can be useful hooks
 * @since 1.62.0
 * Copyright 2023 The gRPC Authors
/*
 */
 * See the License for the specific language governing permissions and
 *
 * Unless required by applicable law or agreed to in writing, software
 *
/**
   * Default implementation is a no-op
   *
   * #transportReady} of the last executed filter.
   * @return new transport attributes. Default implementation returns the passed-in attributes
public abstract class ClientTransportFilter {
   *     intact.
   * All streams have either been closed or transferred off this transport.
   */

   *
}
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
   *
