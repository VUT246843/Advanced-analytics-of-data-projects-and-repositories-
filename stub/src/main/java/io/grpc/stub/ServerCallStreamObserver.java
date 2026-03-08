
   */
  public abstract void setMessageCompression(boolean enable);
   * </ul>
  /**
   * unsupported. This may only be set during stream initialization before
  public abstract void setOnCancelHandler(Runnable onCancelHandler);
   *

   *
 * threads will be writing to an instance concurrently, the application must synchronize its calls.
    throw new UnsupportedOperationException();
   * @param onCloseHandler to execute when the call has been closed cleanly.

   * <p>This method may only be called during the initial call to the application, before the
   * {@link StreamObserver}.
 *

  }

   * <p>This method is safe to call from multiple threads without external synchronization.
   *
   * <p>It may only be called during the initial call to the application, before the service returns
   * however that the client still may have not received all the messages due to network delay,
   * Set a {@link Runnable} that will be executed every time the stream {@link #isReady()} state
 * limitations under the License.
   *
   */
   * notifications by checking {@code isReady()}'s current value instead of assuming it is now
   *
   */
   *
 *
   * <p>This method may safely be called concurrently from multiple threads.
   * 'inbound' {@link StreamObserver}. That also means that the callback will be delayed if other
   * @param onCancelHandler to call when client has cancelled the call.
   * <p>It is guaranteed that execution of the {@link Runnable} is serialized with calls to the
}
   *
   * all the messages and trailing metadata have been sent and the stream has been closed. Note
   */
 */
   * {@code isReady()} transitions to {@code true}.
   *
   * @param count more messages
   */
   * @param onReadyHandler to call when peer is ready to receive more messages.
   * this method will have no effect. This is true for:
   * @param enable whether to enable compression.
/*
 * Unless required by applicable law or agreed to in writing, software


   * <p>It is safe to call this even if the client does not support the compression format chosen.

 * <p>DO NOT MOCK: The API is too complex to reliably mock. Use InProcessChannelBuilder to create
   *                 positive integer.
   * <p>It is guaranteed that execution of {@code onCloseHandler} is serialized with calls to
  /**
   * <p>Because there is a processing delay to deliver this notification, it is possible for

  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/11021")
   * {@code true}. If {@code isReady() == false} the normal expectations apply, so there would be
 * Licensed under the Apache License, Version 2.0 (the "License");
   * messages. Default gRPC servers support the "gzip" compressor.
   * The implementation will handle negotiation with the client and may fall back to no compression.
   * Swaps to manual flow control where no message will be delivered to {@link
 * "real" RPCs suitable for testing and interact with the server using a normal client stub.
   * point of view: either {@link #onCompleted()} or {@link #onError(Throwable)} has been called,
   *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   *
   * Cancellations can be caused by timeouts, explicit cancellation by the client, network errors,
   * service returns its {@code StreamObserver}.
  /**
   * <p>If {@code false}, the runnable passed to {@link #setOnReadyHandler} will be called after
 * you may not use this file except in compliance with the License.
  public abstract boolean isCancelled();
  @Override
   * {@link #isReady()} will return false. A call may ignore this property if
   * Cancellations can be caused by timeouts, explicit cancellation by client, network errors, and
   * are serialized with calls to the 'inbound' {@link StreamObserver}.
 * Copyright 2016 The gRPC Authors
   * If {@code true}, indicates that the observer is capable of sending additional messages
 */
import static com.google.common.base.Preconditions.checkArgument;
  public abstract void setOnReadyHandler(Runnable onReadyHandler);
   * callbacks are running; if one of those other callbacks runs for a significant amount of time
   *
   *
   * thread will always be used to execute the {@link Runnable}, it is guaranteed that executions
  public void disableAutoRequest() {
  public void setOnCloseHandler(Runnable onCloseHandler) {

   *
 * You may obtain a copy of the License at
   * A hint to the call that specifies how many bytes must be queued before
    checkArgument(numBytes > 0, "numBytes must be positive: %s", numBytes);
   * Requests the peer to produce {@code count} more messages to be delivered to the 'inbound'
import io.grpc.ExperimentalApi;
   *
   */
  public void setOnReadyThreshold(int numBytes) {
   *
   * it can poll {@link #isCancelled()}, which is not delayed.
   *
   * </p>
  /**
  }
public abstract class ServerCallStreamObserver<RespT> extends CallStreamObserver<RespT> {
   * service returns its {@link StreamObserver request observer}.</p>
 *

  /**
 * <p>Like {@code StreamObserver}, implementations are not required to be thread-safe; if multiple
 * cancellation events on the server side. An instance of this class is obtained by casting the

   * processing to save resources, since the client will not be processing any further methods.
   * <ul>
/**
   */
   * <p>May only be called during the initial call to the application, before the service returns
   * its {@code StreamObserver}.
 * See the License for the specific language governing permissions and
package io.grpc.stub;
   */
  @Override
   * <p>Note that for cases where the message is received before the service handler is invoked,
  }
   * Sets a {@link Runnable} to be executed when the call is closed cleanly from the server's
  public abstract boolean isReady();


   * @param numBytes The number of bytes that must be queued. Must be a
   * without requiring excessive buffering internally. This value is just a suggestion and the

 *
 *     http://www.apache.org/licenses/LICENSE-2.0
   * when the RPC terminates.</p>
 * distributed under the License is distributed on an "AS IS" BASIS,
   * <p>This method may only be called during the initial call to the application, before the
   * similar.
  /**
   * Sets a {@link Runnable} to be called if the call is cancelled and the server is encouraged to
   * any messages are set.
  /**
   *
   * <em>another</em> {@code onReadyHandler} callback.
   * its {@code StreamObserver}.
   * concurrent writes to cause {@code isReady() == false} within this callback. Handle "spurious"
  public abstract void request(int count);
   * @param compression the compression algorithm to use.
   * <p>Exactly one of {@code onCloseHandler} and {@code onCancelHandler} is guaranteed to be called
 *
   * Sets the compression algorithm to use for the call. May only be called before sending any
   * other callbacks are running.</p>
   *
   * @throws IllegalArgumentException if the compressor name can not be found.
   *
  /**
   * Returns {@code true} when the call is cancelled and the server is encouraged to abort
   * substantially benefit from observing cancellation, using a no-op {@code onCancelHandler} is
   * application is free to ignore it, however doing so may result in excessive buffering within the
  public abstract void setCompression(String compression);
 * A refinement of {@link CallStreamObserver} to allows for interaction with call
   * {@link #onNext}. If the caller is already handling cancellation via polling or cannot
   * abort processing to save resources, since the client will not process any further messages.
 * {@code StreamObserver} passed as an argument to service implementations.
   */
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/8467")
   * the 'inbound' {@link StreamObserver}. That also means that the callback will be delayed if
   * <p>Setting the onCancelHandler will suppress the on-cancel exception thrown by
   *   <li>{@link io.grpc.MethodDescriptor.MethodType#SERVER_STREAMING} operations.</li>
   */
  /**
   * useful just to suppress the {@code onNext()} exception.
  @Override
   * StreamObserver#onNext(Object)} unless it is {@link #request request()}ed.
  @Override
   * observer.
   *

   *   <li>{@link io.grpc.MethodDescriptor.MethodType#UNARY} operations.</li>
    throw new UnsupportedOperationException();
  /**
   *
   *
   * Sets message compression for subsequent calls to {@link #onNext}.
   * etc.
   * changes from {@code false} to {@code true}.  While it is not guaranteed that the same
   * client crashes, and cancellation races.
