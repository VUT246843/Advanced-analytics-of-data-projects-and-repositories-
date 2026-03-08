   * behavior until {@link ClientCall#start(ClientCall.Listener, Metadata)} is
  /**
   *

   */
/**
   * {@code host:port}.
  public abstract <RequestT, ResponseT> ClientCall<RequestT, ResponseT> newCall(
 * Licensed under the Apache License, Version 2.0 (the "License");
  /**
 *     http://www.apache.org/licenses/LICENSE-2.0
package io.grpc;
 * code will not use this class directly but rather work with stubs that have been bound to a
 * limitations under the License.
 *
   * @since 1.0.0
 * Unless required by applicable law or agreed to in writing, software
 */
public abstract class Channel {
 * You may obtain a copy of the License at
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Channel that was decorated during application initialization.

 *

 * you may not use this file except in compliance with the License.
 * See the License for the specific language governing permissions and
   * The authority of the destination this channel connects to. Typically this is in the format
 * <p>Applications can add common cross-cutting behaviors to stubs by decorating Channel
import javax.annotation.concurrent.ThreadSafe;
   */
   *
 * Copyright 2014 The gRPC Authors
   * @since 1.0.0
  public abstract String authority();
 * A virtual connection to a conceptual endpoint, to perform RPCs. A channel is free to have zero or
 * directly.
@ThreadSafe
   * @param methodDescriptor describes the name and parameter types of the operation to call.
 * to determine which actual endpoints to use and may change it every RPC, permitting client-side
   * {@link MethodDescriptor}. The returned {@link ClientCall} does not trigger any remote
/*
   * @param callOptions runtime options to be applied to this call.

 * distributed under the License is distributed on an "AS IS" BASIS,
 *
 *
}
      MethodDescriptor<RequestT, ResponseT> methodDescriptor, CallOptions callOptions);
 */
   * invoked.
 * load balancing. Applications are generally expected to use stubs instead of calling this class
   * @return a {@link ClientCall} bound to the specified method.
   * Create a {@link ClientCall} to the remote operation specified by the given
 * implementations using {@link ClientInterceptor}. It is expected that most application
 * many actual connections to the endpoint based on configuration, load, etc. A channel is also free
