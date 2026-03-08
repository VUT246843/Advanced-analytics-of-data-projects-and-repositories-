      writeChain.offer(actionItem);
   * boolean successful = writeState.compareAndSet(curState, newState); // try to mark a boundary
      ServletTransportState transportState,

import java.io.IOException;
import java.util.Queue;
    }
    try {
        boolean successful =
 *     http://www.apache.org/licenses/LICENSE-2.0
import static io.grpc.servlet.ServletServerStream.toHexString;
      WriteState curState = writeState.get();
     */
   * the queue is not drained.
    this.completeAction = completeAction;
  }
import java.util.concurrent.ConcurrentLinkedQueue;
     * check of {@link javax.servlet.ServletOutputStream#isReady()} is true.
        }
    }
  interface ActionItem {
  @VisibleForTesting
      }
    if (curState.readyAndDrained) { // write to the outputStream directly
    while (isReady.getAsBoolean()) {
    }
  void flush() throws IOException {
      this.readyAndDrained = readyAndDrained;
      transportState.runOnTransportThread(() -> transportState.onSentBytes(numBytes));
  void complete() {
      assureReadyAndDrainedTurnsFalse();
    runOrBuffer(flushAction);
 *
      InternalLogId logId) throws IOException {
      // else, state changed by another thread (runOrBuffer()), need to drain the writeChain
                + " stream is still ready");
  private void runOrBuffer(ActionItem actionItem) throws IOException {

  private static final class WriteState {
    this.completeAction = () -> {
   * Constructor without java.util.logging and javax.servlet.* dependency, so that Lincheck can run.
   * if (successful) {

    // Just in case due to a race condition readyAndDrained is still true at this moment and is
   *   // state is changed by another thread while doSomething(), need recompute


      }
   */
  /** Called from the container thread {@link javax.servlet.WriteListener#onWritePossible()}. */
 */
      ActionItem flushAction,
  }
        checkState(

  }
        // state has not changed since.
    WriteState(boolean readyAndDrained) {

 *
        actionItem.run();
   * <p>There are two threads, the container thread (calling {@code onWritePossible()}) and the
   * @param writeAction Provides an {@link ActionItem} to write given bytes with specified length.


    this.flushAction = () -> {

  private final Log log;
        log.finest(
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      log.fine("call is completing");
  }
   * Either execute the write action directly, or buffer the action and let the container thread
      // actually completeAction does not throw IOException
package io.grpc.servlet;
import static java.util.logging.Level.FINEST;
      return false;
      Log log) {
   */
          checkState(lastItem == actionItem, "Bug: lastItem != actionItem");

      }
    }
      }
import java.util.logging.Level;
      if (!writeState.compareAndSet(curState, curState.withReadyAndDrained(false))) {
   * drain it.
    static final WriteState DEFAULT = new WriteState(false);
  private final BooleanSupplier isReady;
import com.google.common.annotations.VisibleForTesting;
   *

     *
import static java.util.logging.Level.FINE;
  /** Called from application thread. */
import static com.google.common.base.Preconditions.checkState;
 * See the License for the specific language governing permissions and
      }
   */
   *   // state has not changed since
  @FunctionalInterface
     * servlet output stream and the check of {@link javax.servlet.ServletOutputStream#isReady()}

  // returns false and before writeState.compareAndSet()
      log.finest("flushBuffer");


  @VisibleForTesting
   * Memory boundary for write actions.
          logger.log(FINE, "[" + logId + "]" + str, params);
          logger.log(FINEST, "[" + logId + "] " + str, params);
      if (writeState.compareAndSet(curState, curState.withReadyAndDrained(true))) {
        log.finest("the servlet output stream becomes not ready");

 * distributed under the License is distributed on an "AS IS" BASIS,
     */
    while (writeState.get().readyAndDrained) {
   * application thread (calling {@code runOrBuffer()}) that read and update the
    void run() throws IOException;
        if (logger.isLoggable(FINE)) {
import io.grpc.InternalLogId;
        log.finest("outbound data: length={0}, bytes={1}", numBytes, toHexString(bytes, numBytes));
      BiFunction<byte[], Integer, ActionItem> writeAction,
      public boolean isLoggable(Level level) {
  void onWritePossible() throws IOException {
        return;
  // for a theoretical race condition that onWritePossible() is called immediately after isReady()
     * right after that returns false, or the action item is buffered into the writeChain.
      if (actionItem == completeAction) {
   * writeState. Only onWritePossible() may turn {@code readyAndDrained} from false to true, and
    }
            transportState.complete();
   * <p>Called from application thread.
      AsyncContext asyncContext,
 * limitations under the License.
  /** Called from application thread. */
      asyncContext.getResponse().flushBuffer();
    this.isReady = isReady;
   * }

      // again
        LockSupport.unpark(parkingThread);

    log.finest("onWritePossible: EXIT. The servlet output stream becomes not ready");
    }
    default void finest(String str, Object...params) {}
    final boolean readyAndDrained;
  void writeBytes(byte[] bytes, int numBytes) throws IOException {
  /**
      if (log.isLoggable(Level.FINEST)) {
    Logger logger = Logger.getLogger(AsyncServletOutputStreamWriter.class.getName());
        if (logger.isLoggable(FINEST)) {

      ActionItem actionItem = writeChain.poll();
      LockSupport.parkNanos(TimeUnit.MINUTES.toNanos(1)); // should return immediately
        ActionItem lastItem = writeChain.poll();
    WriteState withReadyAndDrained(boolean readyAndDrained) {
     * runOrBuffer()} can set it to false.
    }
     * {@code onWritePossible()} exits while currently there is no more data to write, but the last
      actionItem.run();

   * only runOrBuffer() may turn it from true to false.
            log.fine("call completed");
  }
  private final ActionItem flushAction;
   * New write actions will be buffered into this queue if the servlet output stream is not ready or
          });
    this.writeAction = (byte[] bytes, Integer numBytes) -> () -> {

 * Copyright 2019 The gRPC Authors
    log.finest("onWritePossible: ENTRY. The servlet output stream becomes ready");
   * <pre>
  /**
      public void finest(String str, Object... params) {
}
  /** Write actions, e.g. writeBytes, flush, complete. */
      }
          () -> {
   * </pre>
   *
  AsyncServletOutputStreamWriter(
  }
    this.isReady = outputStream::isReady;
import java.util.function.BiFunction;
    WriteState curState = writeState.get();
    parkingThread = Thread.currentThread();
    default boolean isLoggable(Level level) {
    } catch (IOException ignore) {
    this.writeAction = writeAction;
  }
     * The servlet output stream is ready and the writeChain is empty.
 * You may obtain a copy of the License at
  AsyncServletOutputStreamWriter(
  }
      public void fine(String str, Object... params) {
      if (!isReady.getAsBoolean()) {
   *
    // readyAndDrained should have been set to false already.
    runOrBuffer(writeAction.apply(bytes, numBytes));
            writeState.get().readyAndDrained,
      outputStream.write(bytes, 0, numBytes);
    if (writeState.get().readyAndDrained) {
     * <p>readyAndDrained turns from false to true when:
     * {@code runOrBuffer()} exits while either the action item is written directly to the
   * WriteState curState = writeState.get();  // mark a boundary
  /**
    };
  }
   *   return;
      transportState.runOnTransportThread(
    // being set to false by runOrBuffer() concurrently.
        checkState(successful, "Bug: curState is unexpectedly changed by another thread");
    };
    parkingThread = null;
        return;

            "Bug: onWritePossible() should have changed readyAndDrained to true, but not");
     * Only {@code onWritePossible()} can set readyAndDrained to true, and only {@code
            asyncContext.complete();
    }
    };
final class AsyncServletOutputStreamWriter {
    } else { // buffer to the writeChain
  private final Queue<ActionItem> writeChain = new ConcurrentLinkedQueue<>();
  @VisibleForTesting // Lincheck test can not run with java.util.logging dependency.
   *
  /**
        continue;
  interface Log {
import com.google.errorprone.annotations.CheckReturnValue;
   */
  @Nullable
 * Licensed under the Apache License, Version 2.0 (the "License");
        return logger.isLoggable(level);
    this.log = new Log() {
import javax.servlet.ServletOutputStream;
import io.grpc.servlet.ServletServerStream.ServletTransportState;
   * } else {
          runOrBuffer(lastItem);
      }
  private final ActionItem completeAction;

    this.log = log;
    /**

      }
  private final AtomicReference<WriteState> writeState = new AtomicReference<>(WriteState.DEFAULT);
  // SPSC queue would do
     *
  private void assureReadyAndDrainedTurnsFalse() {
        }
      @Override
    ServletOutputStream outputStream = asyncContext.getResponse().getOutputStream();
  private final BiFunction<byte[], Integer, ActionItem> writeAction;

    };
        if (lastItem != null) {
            writeState.compareAndSet(curState, curState.withReadyAndDrained(false));

     * <p>readyAndDrained turns from true to false when:
    @CheckReturnValue
      return new WriteState(readyAndDrained);
  }
      BooleanSupplier isReady,

      @Override
      runOrBuffer(completeAction);
 * you may not use this file except in compliance with the License.
  }
import javax.annotation.Nullable;
   * @param isReady Indicates whether the writer can write bytes at the moment (asynchronously).
  /** Called from application thread. */
   * doSomething();  // do something within the boundary

import java.util.logging.Logger;
      ActionItem completeAction,
 *
import java.util.concurrent.atomic.AtomicReference;

      } // state has not changed since
import java.util.function.BooleanSupplier;
/*
import java.util.concurrent.locks.LockSupport;
import java.util.concurrent.TimeUnit;
    default void fine(String str, Object...params) {}
import javax.servlet.AsyncContext;
      if (actionItem != null) {
    this.flushAction = flushAction;
    /**
      @Override
/** Handles write actions from the container thread and the application thread. */
  private volatile Thread parkingThread;
        }
 * Unless required by applicable law or agreed to in writing, software
            "onWritePossible: EXIT. All data available now is sent out and the servlet output"
