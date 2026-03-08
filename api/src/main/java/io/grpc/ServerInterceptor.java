 */
 *
   * semantics of {@link ServerCallHandler#startCall} apply and the returned
   * Intercept {@link ServerCall} dispatch by the {@code next} {@link ServerCallHandler}. General
 *
 * <li>Logging and monitoring call behavior</li>
 *     http://www.apache.org/licenses/LICENSE-2.0
 * See the License for the specific language governing permissions and
 * limitations under the License.
   *
 * Interface for intercepting incoming calls before they are dispatched by
 *

      Metadata headers,
 * {@link ServerCallHandler}.
package io.grpc;
 * <ul>
}
 * <li>Enforcing valid authentication credentials</li>
   * Implementations must not throw an exception if they started processing that may use {@code
 * Unless required by applicable law or agreed to in writing, software
/**
 * </ul>
   *                e.g. authentication credentials.
 *
 * example of such behavior include:
@ThreadSafe
 */
import javax.annotation.concurrent.ThreadSafe;
   */
 * <p>Implementers use this mechanism to add cross-cutting behavior to server-side calls. Common
 * {@link io.grpc.ServerCall.Listener ServerCall.Listener} docs for more details regarding thread
   *
 * you may not use this file except in compliance with the License.

 * <li>Delegating calls to other servers</li>

 * without completing the previous ones first. Refer to the
      ServerCallHandler<ReqT, RespT> next);
  /**
 * Licensed under the Apache License, Version 2.0 (the "License");
   * call} on another thread.
   * {@link io.grpc.ServerCall.Listener} must not be {@code null}.
 * distributed under the License is distributed on an "AS IS" BASIS,
   * @return listener for processing incoming messages for {@code call}, never {@code null}.
/*
   * @param next next processor in the interceptor chain
   * @param headers which can contain extra call metadata from {@link ClientCall#start},
  <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
   * <p>If the implementation throws an exception, {@code call} will be closed with an error.
   * @param call object to receive response messages
public interface ServerInterceptor {
      ServerCall<ReqT, RespT> call,
 * You may obtain a copy of the License at
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * <p>The interceptor may be called for multiple {@link ServerCall calls} by one or more threads
 * Copyright 2014 The gRPC Authors
 * safety of the returned listener.
 *
