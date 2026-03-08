 * {@link ServerCallStreamObserver}.
 * distributed under the License is distributed on an "AS IS" BASIS,
 */
   *
 * Licensed under the Apache License, Version 2.0 (the "License");
   * are serialized with calls to the 'inbound' {@link StreamObserver}.
   * thread will always be used to execute the {@link Runnable}, it is guaranteed that executions
   * Set a {@link Runnable} that will be executed every time the stream {@link #isReady()} state
   *   </li>
 *
   * concurrent writes to cause {@code isReady() == false} within this callback. Handle "spurious"
 *   the client. This is implemented by the server application and returned from service
}
   *   client and server.
  public abstract void setOnReadyHandler(Runnable onReadyHandler);
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/8499")
 * one is {@link ClientCallStreamObserver} and the service-side one is
 *

 * See the License for the specific language governing permissions and
   * to the 'inbound' {@link io.grpc.stub.StreamObserver#onNext(Object)} has completed. If disabled
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * ClientCallStreamObserver#disableAutoRequestWithInitial disableAutoRequestWithInitial(1)}.
 * <p>Like {@code StreamObserver}, implementations are not required to be thread-safe; if multiple
 *   <li>'inbound', server-side - which the GRPC runtime calls when it receives messages from
   * with {@link ServerCallStreamObserver#disableAutoRequest}. On client-side {@link
 *   <li>'outbound', client-side - which the GRPC runtime provides to the client application and the
   *   <li>{@link io.grpc.MethodDescriptor.MethodType#CLIENT_STREAMING} operations on the client.
 * <ul>
 *   </li>
import io.grpc.ExperimentalApi;
   *   </li>
   */

   *
   * {@link StreamObserver}.
 *   on a stub object.
   *
  public abstract void request(int count);
 *   <li>'outbound', server-side - which the GRPC runtime provides to the server application and
   * @param enable whether to enable compression.
 *   </li>
   */
package io.grpc.stub;
   * <p>If {@code false}, the runnable passed to {@link #setOnReadyHandler} will be called after
 *     http://www.apache.org/licenses/LICENSE-2.0
   * one message. This is true for:
   *
  public abstract void setMessageCompression(boolean enable);
  /**
   * ClientResponseObserver#beforeStart}. On server-side it may only be called during the initial
  /**
   * 
 *

  public abstract void disableAutoInboundFlowControl();
public abstract class CallStreamObserver<V> implements StreamObserver<V> {
   * @param count more messages
 * </ul>
 */
   * application is free to ignore it, however doing so may result in excessive buffering within the
   * <p>Note that for cases where the runtime knows that only one inbound message is allowed
   * without requiring excessive buffering internally. This value is just a suggestion and the
 *
 *
 * limitations under the License.
 * You may obtain a copy of the License at
 *
/**
 * A refinement of StreamObserver provided by the GRPC runtime to the application (the client or
   * </p>
   * observer.
   */
/*
   * Requests the peer to produce {@code count} more messages to be delivered to the 'inbound'
   * <p>Because there is a processing delay to deliver this notification, it is possible for
 * "real" RPCs suitable for testing.
 *   </li>
 *   <li>'inbound', client-side - which the GRPC runtime calls when it receives messages from
   * notifications by checking {@code isReady()}'s current value instead of assuming it is now
 * @param <V> type of outbound message.
 * the server) that allows for more complex interactions with call behavior.
 * Unless required by applicable law or agreed to in writing, software


  /**
   *   <li>{@link io.grpc.MethodDescriptor.MethodType#UNARY} operations on both the
   * ClientResponseObserver#beforeStart}. On server-side it may only be called during the initial
   *
   * calling this method will have no effect and the runtime will always permit one and only
   * <p>This method is safe to call from multiple threads without external synchronization.
   *   </li>
 * <p>DO NOT MOCK: The API is too complex to reliably mock. Use InProcessChannelBuilder to create
  public abstract boolean isReady();
 *   </li>
 *   implementations of client-side streaming and bidirectional streaming methods.

   * <ul>
   * call to the application, before the service returns its {@code StreamObserver}.
 *   the server uses this {@code StreamObserver} to send messages (responses) to the client.
   * Sets message compression for subsequent calls to {@link #onNext}.
   * <p>On client-side this method may only be called during {@link
  /**
   * </ul>
   * <em>another</em> {@code onReadyHandler} callback.
   * changes from {@code false} to {@code true}.  While it is not guaranteed that the same
 * <p>Implementations of this class represent the 'outbound' message streams. The client-side
   * {@code isReady()} transitions to {@code true}.
   *
   */
   * <p>On client-side this method may only be called during {@link
 *   client uses this {@code StreamObserver} to send messages to the server.
   * @param onReadyHandler to call when peer is ready to receive more messages.
   */
 * you may not use this file except in compliance with the License.
   *
  /**
   * {@code true}. If {@code isReady() == false} the normal expectations apply, so there would be
   * If {@code true}, indicates that the observer is capable of sending additional messages

 * <p>In any call there are logically four {@link StreamObserver} implementations:
 *
 *   the server. This is implemented by the client application and passed into a service method
   * Disables automatic flow control where a token is returned to the peer after a call
   *   <li>{@link io.grpc.MethodDescriptor.MethodType#SERVER_STREAMING} operations on the server.

   * call to the application, before the service returns its {@code StreamObserver}.
   * an application must make explicit calls to {@link #request} to receive messages.
 *
   * <p>This API is being replaced, but is not yet deprecated. On server-side it being replaced
   *
 * Copyright 2016 The gRPC Authors
 * threads will be writing to an instance concurrently, the application must synchronize its calls.
   *
