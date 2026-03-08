 * distributed under the License is distributed on an "AS IS" BASIS,
public abstract class ServerTransportFilter {

   */
  public void transportTerminated(Attributes transportAttrs) {
  public Attributes transportReady(Attributes transportAttrs) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * handshake, are done at this point.
  }
 * Licensed under the Apache License, Version 2.0 (the "License");
package io.grpc;
 * ServerCall#getAttributes}.
   * @param transportAttrs current transport attributes
 * transport attributes.
   *
 *
   * Called when a transport is terminated.  Default implementation is no-op.
 *
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/2132")
 * <p>Multiple filters maybe registered to a server, in which case the output of a filter is the
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
 * You may obtain a copy of the License at
   * @return new transport attributes. Default implementation returns the passed-in attributes
 * Unless required by applicable law or agreed to in writing, software
   *
 *
 */
 * transport attributes.  Attributes returned by this filter will be merged into {@link
 * See the License for the specific language governing permissions and
    return transportAttrs;
   * #transportReady} of the last executed filter.
   * Called when a transport is ready to process streams.  All necessary handshakes, e.g., TLS
 * limitations under the License.
  /**
 * input of the next filter.  For example, what returned by {@link #transportReady} of a filter is
 * Copyright 2016 The gRPC Authors
   *
 *
}
/*

 * you may not use this file except in compliance with the License.
 *
   * Attributes.newBuilder(transportAttrs)}, instead of creating one from scratch.
 */

/**
 * passed to the same method of the next filter, and the last filter's return value is the effective
 * <p>{@link Grpc} defines commonly used attributes.
  /**
 * Listens on server transport life-cycle events, with the capability to read and/or change
   *         intact.
   *
   */
   * <p>Note the implementation should always inherit the passed-in attributes using {@code
   * @param transportAttrs the effective transport attributes, which is what returned by {@link
