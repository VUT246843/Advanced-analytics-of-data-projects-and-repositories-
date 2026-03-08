   * io.grpc.StatusRuntimeException}, but other {@code Throwable} types are possible. Callers should
 * callbacks because the methods cannot be called concurrently.
 * stream messages. It is used for all {@link io.grpc.MethodDescriptor.MethodType}, including

 * {@link ClientCallStreamObserver} and {@link ServerCallStreamObserver} to avoid excessive
 * distributed under the License is distributed on an "AS IS" BASIS,
   * <p>{@code t} should be a {@link io.grpc.StatusException} or {@link
   */
 * thread-compatible</a>). Separate {@code StreamObserver}s do
   * allowed.
  /**
 * to perform blocking operations in their implementations. However, doing so will delay other
   * @param value the value passed to the stream
 * Receives notifications from an observable stream of messages.
   * propagating it.
   * {@link io.grpc.Status#asRuntimeException()}. Implementations should generally convert to a
 *     http://www.apache.org/licenses/LICENSE-2.0
 * library to the application. For incoming messages, the application implements the
 * limitations under the License.
   * exception is thrown by an implementation of {@code onCompleted} no further calls to any method
   * Receives a value from the stream.
  /**
 *
   * <p>May only be called once and if called it must be the last method called. In particular if an
   * <p>Can be called many times but is never called after {@link #onError(Throwable)} or {@link
 *
   * Receives a terminating error from the stream.
   * most once for client streaming calls, but may receive many onNext callbacks.
   * server streaming calls, but may receive many onNext callbacks.  Servers may invoke onNext at
 * {@code StreamObserver} and passes it to the GRPC library for receiving.
 * <p>This API is asynchronous, so methods may return before the operation completes. The API
   *
 */
 * See the License for the specific language governing permissions and

   *
   *
   *
 * <p>Implementations are not required to be thread-safe (but should be
public interface StreamObserver<V>  {
 *


/**
 * not need to be synchronized together; incoming and outgoing directions are independent.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   */
   * @param t the error occurred on the stream
   * exception is thrown by an implementation of {@code onError} no further calls to any method are
 * you may not use this file except in compliance with the License.
 * Unless required by applicable law or agreed to in writing, software
 * <p>It is used by both the client stubs and service implementations for sending or receiving
   * {@code Status} via {@link io.grpc.Status#fromThrowable(Throwable)}.
   *
   */
 * Since individual {@code StreamObserver}s are not thread-safe, if multiple threads will be
 *
   *
 * You may obtain a copy of the License at
 */
 *
   * <p>May only be called once and if called it must be the last method called. In particular if an
   *
 * <a href="https://web.archive.org/web/20210125044505/https://www.ibm.com/developerworks/java/library/j-jtp09263/index.html">
   * generally convert from a {@link io.grpc.Status} via {@link io.grpc.Status#asException()} or
   *
  void onCompleted();
   * <p>Unary calls must invoke onNext at most once.  Clients may invoke onNext at most once for
package io.grpc.stub;
  void onError(Throwable t);
   * <p>If an exception is thrown by an implementation the caller is expected to terminate the
 *
   * stream by calling {@link #onError(Throwable)} with the caught exception prior to
 * Copyright 2014 The gRPC Authors
  /**
 * <p>gRPC guarantees it does not block on I/O in its implementation, but applications are allowed
   * Receives a notification of successful stream completion.
 *
 * {@code UNARY} calls.  For outgoing messages, a {@code StreamObserver} is provided by the GRPC
  void onNext(V value);
   * are allowed.
 * writing to a {@code StreamObserver} concurrently, the application must synchronize calls.
 * provides no guarantees for how quickly an operation will complete, so utilizing flow control via
 * Licensed under the Apache License, Version 2.0 (the "License");
}
 * client-side causes the RPC to be cancelled and discards all messages, so completes quickly.
 * buffering is recommended for streaming RPCs. gRPC's implementation of {@code onError()} on
/*
   * #onCompleted()} are called.
