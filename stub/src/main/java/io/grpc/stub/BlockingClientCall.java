 * </ul>
   * Wait if necessary for a value to be available from the server. If there is an available value
 *   <li>{@link #write(Object)}
 *   <li>{@link #hasNext()}
  }
    executor.drain();
   * Send a value to the stream for sending to server, wait if necessary for the grpc stream to be
   *
   * <p><br><b>WARNING: </b>Doing only writes without reads can lead to deadlocks as a result of
    final Status status;
   */
  /**
  /**
   * <p><br><b>NOTE: </b>This method will return as soon as it passes the request to the grpc stream
 * @param <RespT> Type of the Response Message
  }
   * Status that server sent when closing channel from its side.

   * @return true if the request is sent to stream, false if skipped
    }
   *
   * layer. It will not block while the message is being sent on the wire and returning true does
  }
 *
    return !buffer.isEmpty();
   * @return True when there is a value to read.  Return false if stream closed cleanly.
      throw new IllegalStateException(
    } else {
  private boolean writeClosed;
    call.sendMessage(request);
      logger.finer("Client Blocking read had value:  " + bufferedValue);
import java.util.concurrent.atomic.AtomicReference;
 * Unless required by applicable law or agreed to in writing, software
  boolean skipWaitingForRead() {

   * operating under resource constraints, requires reads to be done in order to progress writes.
  private boolean isWriteLegal() {

 *
  boolean isEitherReadOrWriteReady() {
  /**
      throw currentCloseState.status.asException(currentCloseState.trailers);
  }
}

    RespT bufferedValue = buffer.poll();

  private final class QueuingListener extends ClientCall.Listener<RespT> {
    CloseState(Status status, Metadata trailers) {
      Preconditions.checkState(wasSet, "ClientCall already closed");
    } catch (TimeoutException e) {
   * @return true if legal to write and write will not block
   * Check whether we'll ever be able to do writes or should terminate.
  }
  /**
   * @return true if the request is sent to stream, false if skipped
   */
 *
  /**
    CloseState savedCloseState = closeState.get();
   * flow control, imposed by networks to protect intermediary routers and endpoints that are

    }
   * @return value from server or null (if stream has been closed)
   */
import io.grpc.Metadata;
   *

  }

   */
   *
import com.google.common.annotations.VisibleForTesting;

   *

    return closeState.get() != null || !buffer.isEmpty();
  }
    if (bufferedValue != null) {
  Status getClosedStatus() {
  private static final Logger logger = Logger.getLogger(BlockingClientCall.class.getName());
   * Send a value to the stream for sending to server, wait if necessary for the grpc stream to be
 *   <li>{@link #cancel(String, Throwable)}
 *   <li>{@link #halfClose()}
   * @see ClientCall#halfClose()
  @VisibleForTesting
 */
  }

 * you may not use this file except in compliance with the License.
   * for a value to be available or the stream to be closed.
    CloseState currentCloseState = closeState.get();
   */
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
    executor.waitAndDrainWithTimeout(waitForever, endNanoTime, predicate, this);

  /**
    }
      this.status = Preconditions.checkNotNull(status, "status");
  public RespT read() throws InterruptedException, StatusException {

   * Check that write hasn't been marked complete and stream is ready to receive a write (so will
    return !buffer.isEmpty();
   * <p><br><b>NOTE: </b>This method will return as soon as it passes the request to the grpc stream
    return (isWriteLegal() && isWriteReady()) || isReadReady();
 * You may obtain a copy of the License at
   * @param request Message to send to the server
  }
   *
  /**

import java.util.logging.Level;
    }
  private AtomicReference<CloseState> closeState = new AtomicReference<>();

   *
import java.util.logging.Logger;
  ClientCall.Listener<RespT> getListener() {
    executor.waitAndDrain((x) -> !x.buffer.isEmpty() || x.closeState.get() != null, this);
    } else if (savedCloseState.status.isOk()) {
  public boolean hasNext() throws InterruptedException, StatusException {
      throw savedCloseState.status.asException(savedCloseState.trailers);
   * @param unit A TimeUnit determining how to interpret the timeout parameter
   * for a value to be available, the stream to be closed or the timeout to expire.
   * Indicate that no more writes will be done and the stream will be closed from the client side.
      throws InterruptedException, TimeoutException, StatusException {
  private static final class CloseState {
    writeClosed = true;
   * @throws TimeoutException if write does not become ready before the specified timeout expires
      CloseState newCloseState = new CloseState(status, trailers);
   * Wait with timeout, if necessary, for a value to be available from the server. If there is an
   */
    writeClosed = true;
/**
    if (currentCloseState != null && !currentCloseState.status.isOk()) {
 * <ul>
   *
      return null;
      throws InterruptedException, TimeoutException, StatusException {
  public void cancel(String message, Throwable cause) {
      return bufferedValue;
    call.halfClose();

  @VisibleForTesting
   * @throws StatusException If the stream was closed in an error state
  BlockingClientCall(ClientCall<ReqT, RespT> call, ThreadSafeThreadlessExecutor executor) {
import java.util.concurrent.ArrayBlockingQueue;
    buffer = new ArrayBlockingQueue<>(1);
   *
    long endNanoTime = System.nanoTime() + unit.toNanos(timeout);
    return (state == null) ? null : state.status;
  }
    try {
 *
  @VisibleForTesting
  public boolean write(ReqT request) throws InterruptedException, StatusException {
   * return it immediately, if the stream is closed return a null. Otherwise, wait for a value to be
      boolean wasSet = closeState.compareAndSet(null, newCloseState);
   *
    final Metadata trailers;

   * @throws StatusException If the stream has closed in an error state
   */
  /**
 */
 * various blocking stream methods in {@link ClientCalls} which are used by the generated stubs.
 * Copyright 2023 The gRPC Authors
   * @param timeout how long to wait before giving up.  Values &lt;= 0 are no wait
 *     http://www.apache.org/licenses/LICENSE-2.0

   * @param timeout How long to wait before giving up.  Values &lt;= 0 are no wait
   * Cancel stream and stop any further writes.  Note that some reads that are in flight may still

   */
   * @return True if writes haven't been closed and the server hasn't closed the stream
   * @throws StatusException If the stream has closed in an error state
    Predicate<BlockingClientCall<ReqT, RespT>> predicate =

    @Override
    executor.drain();
    return isWriteLegal() && call.isReady();

   * @throws StatusException If the stream has closed in an error state
    return new QueuingListener();
import io.grpc.ExperimentalApi;
   * @param request Message to send to the server
   * @return null if stream not closed by server, otherwise Status sent by server

   */
    } else if (!currentCloseState.status.isOk()) {
  }
   *
  @VisibleForTesting
   * <p>If write is not legal at the time of call, immediately returns false
  }

 *
 * <p>Write methods consist of:

    executor.drain();
   * Check for whether some action is ready.
   * @throws TimeoutException if no read becomes ready before the specified timeout expires
   *
  }
   * the last sent value is read.
 *
   * Furthermore, the server closing the stream will only be identified after
    if (writeClosed) {
          "The message disappeared... are you reading from multiple threads?");
    @Override
    public void onMessage(RespT value) {
    public void onClose(Status status, Metadata trailers) {
    } else {
   * ready.
  }
  }
 *   <li>{@link #write(Object, long timeout, TimeUnit unit)}
    if (logger.isLoggable(Level.FINER)) {
    if (savedCloseState == null) {

 * @param <ReqT> Type of the Request Message
    CloseState currentCloseState;
  private final ThreadSafeThreadlessExecutor executor;
  /**

 * over the stream and receiving from the stream.  Also supports terminating the call.
    Predicate<BlockingClientCall<ReqT, RespT>> predicate = BlockingClientCall::skipWaitingForRead;
  }
   * <p><br><b>WARNING: </b>Doing only writes without reads can lead to deadlocks.  This is because
      buffer.add(value);
import com.google.common.base.Predicate;
      return write(true, request, 0);
      Preconditions.checkState(closeState.get() == null, "ClientCall already closed");
   * false.  If the stream was closed with an error status, throw a StatusException. Otherwise, wait
import io.grpc.StatusException;
   * ready up to specified timeout.

    if (writeClosed) {
  private RespT read(boolean waitForever, long endNanoTime)
 * See the License for the specific language governing permissions and

    return write(false, request, endNanoTime);
    return read(false, endNanoTime);

   *
   */
      call.sendMessage(request);
   * available value, return true immediately.  If the stream was closed with Status.OK, return
 * <ul>
   */
 * </ul>
  }
   * available or the stream to be closed
          "halfClose cannot be called after already half closed or cancelled");
      return true;
    }
   * @throws StatusException If the stream has closed in an error state
package io.grpc.stub;
      throw new IllegalStateException("Writes cannot be done after calling halfClose or cancel");
    }
    } else if ((currentCloseState = closeState.get()) == null) {
   * happen after the cancel.
    this.call = call;
      throw new IllegalStateException(
 *
    this.executor = executor;
  }
  public void halfClose() {
      throws InterruptedException, TimeoutException, StatusException {
    }
    }
  }
import java.util.concurrent.TimeoutException;
        (x) -> x.call.isReady() || x.closeState.get() != null;
  public boolean write(ReqT request, long timeout, TimeUnit unit)

 *   <li>{@link #read()}
      return read(true, 0);
 * <p>Read methods consist of:
   * @param cause if not {@code null}, will appear as the cause of the CANCELLED status

import io.grpc.ClientCall;
   * Wait for a value to be available from the server. If there is an
 * Wraps a ClientCall and converts from async communication to the sync paradigm used by the
      return false;
 * Represents a bidirectional streaming call from a client.  Allows in a blocking manner, sending
   *
      call.request(1);
 * <p>Supports separate threads for reads and writes, but only 1 of each
   * not guarantee that the server gets the message.
/*
   * @param unit a TimeUnit determining how to interpret the timeout parameter
public final class BlockingClientCall<ReqT, RespT> {

   * Check whether there are any values waiting to be read.
 * Licensed under the Apache License, Version 2.0 (the "License");
    return !writeClosed && closeState.get() == null;

 * limitations under the License.
   * <p>If write is not legal at the time of call, immediately returns false
import io.grpc.stub.ClientCalls.ThreadSafeThreadlessExecutor;
      throw new AssertionError("should never happen", e);
   *
import java.util.concurrent.TimeUnit;
      throw new RuntimeException(e); // should never happen
    }
import java.util.concurrent.BlockingQueue;
import io.grpc.Status;
   * @return True if legal to write and writeOrRead can run without blocking
      this.trailers = trailers;
import com.google.common.base.Preconditions;
    } catch (TimeoutException e) {
    long endNanoTime = System.nanoTime() + unit.toNanos(timeout);
  private final BlockingQueue<RespT> buffer;
   * @return true if read will not block
   * @return value from server or null if stream has been closed
  public RespT read(long timeout, TimeUnit unit) throws InterruptedException, TimeoutException,
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
  boolean isWriteReady() {
    CloseState state = closeState.get();
    }
   * not block).
  void sendSingleRequest(ReqT request) {


  private final ClientCall<ReqT, RespT> call;
  private boolean write(boolean waitForever, ReqT request, long endNanoTime)

    call.cancel(message, cause);
  boolean isReadReady() {
   * not guarantee that the server gets the message.
    }
 *   <li>{@link #read(long timeout, TimeUnit unit)}
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  /**
   * @param message if not {@code null}, will appear as the description of the CANCELLED status
  /**

    try {
   * last sent value is read.
   *
   * flow control.  Furthermore, the server closing the stream will only be identified after the
      StatusException {
   * layer. It will not block while the message is being sent on the wire and returning true does
   *
    executor.waitAndDrainWithTimeout(waitForever, endNanoTime, predicate, this);
   */

  /**
   * available value, return it immediately.  If the stream is closed return a null. Otherwise, wait
      throw currentCloseState.status.asException(currentCloseState.trailers);
