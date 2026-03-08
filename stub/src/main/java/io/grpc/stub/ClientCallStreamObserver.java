   * <p>Because there is a processing delay to deliver this notification, it is possible for
   * are serialized with calls to the 'inbound' {@link StreamObserver}.
   * <em>another</em> {@code onReadyHandler} callback.

   * concurrent writes to cause {@code isReady() == false} within this callback. Handle "spurious"
 * manually casting the {@code StreamObserver} returned by a stub.
   *


   *
   * <p>This method is safe to call from multiple threads without external synchronization.
   * thread will always be used to execute the {@link Runnable}, it is guaranteed that executions
   *
   * Prevent any further processing for this {@code ClientCallStreamObserver}. No further messages
   * @param message if not {@code null}, will appear as the description of the CANCELLED status
}
   * <p>This method may only be called during {@link ClientResponseObserver#beforeStart
   * performance. Also note that the provided information will not be sent to the server.
   */
   * StreamObserver#onNext(Object)} unless it is {@link #request request()}ed. Since {@code
  /**
/*
 * Licensed under the Apache License, Version 2.0 (the "License");
   * @param count more messages

 * client calls. An instance of this class is obtained via {@link ClientResponseObserver}, or by
 * You may obtain a copy of the License at
 * <p>Like {@code StreamObserver}, implementations are not required to be thread-safe; if multiple
   * <p>If {@code false}, the runnable passed to {@link #setOnReadyHandler} will be called after
  /**
   * notifications by checking {@code isReady()}'s current value instead of assuming it is now
/**
public abstract class ClientCallStreamObserver<ReqT> extends CallStreamObserver<ReqT> {
   * changes from {@code false} to {@code true}.  While it is not guaranteed that the same
import javax.annotation.Nullable;
package io.grpc.stub;
   * Swaps to manual flow control where no message will be delivered to {@link
   *
   * Set a {@link Runnable} that will be executed every time the stream {@link #isReady()} state
  @Override
 */
   */
  }
   * {@code isReady()} transitions to {@code true}.
   *
 * See the License for the specific language governing permissions and
 * "real" RPCs suitable for testing and make a fake for the server-side.
   * observer.
  public abstract void setMessageCompression(boolean enable);
   *
  @Override

 *
   *
  public void disableAutoRequestWithInitial(int request) {
   * application is free to ignore it, however doing so may result in excessive buffering within the
  @Override
   *
   *
  public abstract boolean isReady();
  public abstract void request(int count);
 * A refinement of {@link CallStreamObserver} that allows for lower-level interaction with
   */
 * you may not use this file except in compliance with the License.
   * call. Cancelling an already
 *
   * without requiring excessive buffering internally. This value is just a suggestion and the
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Unless required by applicable law or agreed to in writing, software
   * <p>It is recommended that at least one of the arguments to be non-{@code null}, to provide
    throw new UnsupportedOperationException();

   * @param onReadyHandler to call when peer is ready to receive more messages.
   *
  /**
 * distributed under the License is distributed on an "AS IS" BASIS,

   * Sets message compression for subsequent calls to {@link #onNext}.
   * specified.
   */
  /**
   * {@code true}. If {@code isReady() == false} the normal expectations apply, so there would be
   * request()} may not be called before the call is started, a number of initial requests may be
 * limitations under the License.
 *
 */
   */
 * Copyright 2016 The gRPC Authors
 *
   * {@link StreamObserver}.
   * ClientResponseObserver.beforeStart()}.
   * will be received. The server is informed of cancellations, but may not stop processing the
 *
  /**
   * useful debug information. Both argument being null may log warnings and result in suboptimal
 * <p>DO NOT MOCK: The API is too complex to reliably mock. Use InProcessChannelBuilder to create
   * If {@code true}, indicates that the observer is capable of sending additional messages
   */
  /**
 *     http://www.apache.org/licenses/LICENSE-2.0
   * <p>No other methods on this class can be called after this method has been called.
   * <p>May only be called during {@link ClientResponseObserver#beforeStart}.

  @Override
   * @param enable whether to enable compression.
 * threads will be writing to an instance concurrently, the application must synchronize its calls.
   *
   * Requests the peer to produce {@code count} more messages to be delivered to the 'inbound'
  public abstract void setOnReadyHandler(Runnable onReadyHandler);
   * {@code cancel()}ed {@code ClientCallStreamObserver} has no effect.
   * @param cause if not {@code null}, will appear as the cause of the CANCELLED status
  public abstract void cancel(@Nullable String message, @Nullable Throwable cause);
