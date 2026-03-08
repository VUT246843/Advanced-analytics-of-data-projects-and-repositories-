  <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
 * stub implementations. Common examples of such behavior include:
   *
 * </ul>
   * around the result of {@code next.newCall()}, whereas a simpler implementation may just modify
}
   * Intercept {@link ClientCall} creation by the {@code next} {@link Channel}.

 * <p>The interceptor may be called for multiple {@link ClientCall calls} by one or more threads
   * @param callOptions the runtime options to be applied to this call.
 * You may obtain a copy of the License at
 *
package io.grpc;
 *
 * Copyright 2014 The gRPC Authors
 *
import javax.annotation.concurrent.ThreadSafe;
/*
 *
 * <p>Implementers use this mechanism to add cross-cutting behavior to {@link Channel} and
   * other than the current {@code Context}. The outcome of such usage is undefined and may cause
 *
   * @return the call object for the remote operation, never {@code null}.
public interface ClientInterceptor {
 * <li>Logging and monitoring call behavior</li>
 * Unless required by applicable law or agreed to in writing, software
   * the header metadata prior to returning the result of {@code next.newCall()}.
 * without completing the previous ones first. Refer to the

 *     http://www.apache.org/licenses/LICENSE-2.0
/**
  /**
 * <li>Adding metadata for proxies to observe</li>
 * safety of the returned listener.
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * CallCredentials}. But a {@code ClientInterceptor} could set the {@code
 * <p>Providing authentication credentials is better served by {@link
   *
 * <li>Request and response rewriting</li>
   * memory leak due to unbounded chain of {@code Context}s.
 * limitations under the License.
      MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next);
 */
   * @param next the channel which is being intercepted.
 * {@link io.grpc.ClientCall.Listener ClientCall.Listener} docs for more details regarding thread
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 */
@ThreadSafe
   */
 * <ul>
 * See the License for the specific language governing permissions and
   * @param method the remote method to be called.
 * CallCredentials} within the {@link CallOptions}.
 *
   * <p>Many variations of interception are possible. Complex implementations may return a wrapper
 * Interface for intercepting outgoing calls before they are dispatched by a {@link Channel}.
   * <p>{@code next.newCall()} <strong>must not</strong> be called under a different {@link Context}
   *

