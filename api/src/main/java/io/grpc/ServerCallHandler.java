 * limitations under the License.
 * You may obtain a copy of the License at
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
}
   *
   * <p>Returns a non-{@code null} listener for the incoming call. Callers of this method must
   *
  ServerCall.Listener<RequestT> startCall(
   * @param headers request headers received from the client but open to modification by an owner
import javax.annotation.concurrent.ThreadSafe;
/**
 * Interface to initiate processing of incoming remote calls. Advanced applications and generated
 *     http://www.apache.org/licenses/LICENSE-2.0
   * and {@link Metadata} arguments to the {@link ServerCallHandler} implementation for processing.
   * if {@link #startCall} throws an exception, the caller must handle it by closing {@code call}
 * you may not use this file except in compliance with the License.
   *

 * distributed under the License is distributed on an "AS IS" BASIS,
      ServerCall<RequestT, ResponseT> call,
   * thread, say).
 */

   * <p>Callers of this method transfer their ownership of the non-thread-safe {@link ServerCall}
   * @param call object for responding to the remote client.
 * Licensed under the Apache License, Version 2.0 (the "License");
   * Ownership means that the implementation may invoke methods on {@code call} and {@code headers}
   * and the implementation loses the right to call methods on these objects (from some other
      Metadata headers);
 *
   * while {@link #startCall} runs and at any time after it returns normally. On the other hand, if
 *
   * {@link #startCall} throws, ownership of {@code call} and {@code headers} reverts to the caller
   * @return listener for processing incoming request messages for {@code call}
  /**
   * either to {@link ServerCall#close} for itself or by throwing an exception, but not both.
   * arrange for events associated with {@code call} to be delivered there.
 *
   * with an error. Since {@code call} can only be closed once, an implementation can report errors
public interface ServerCallHandler<RequestT, ResponseT> {
 * Unless required by applicable law or agreed to in writing, software
 * See the License for the specific language governing permissions and
 * Copyright 2014 The gRPC Authors
 */
   */
package io.grpc;
   *

@ThreadSafe
 * code will implement this interface to allows {@link Server}s to invoke service methods.
/*
   * <p>Ownership also includes the responsibility to eventually close {@code call}. In particular,
   * Starts asynchronous processing of an incoming call.
