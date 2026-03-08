  }
 * <p>This test should only call AsyncServletOutputStreamWriter's API surface and not rely on any
import static org.jetbrains.lincheck.datastructures.ManagedStrategyGuaranteeKt.forClasses;
      writer.onWritePossible();

   *
import org.jetbrains.lincheck.datastructures.BooleanGen;
    ActionItem flushAction = () -> {
    keepReadyArray[producerIndex] = keepReady;
  public int hashCode() {
        () -> { },
          assertEquals("write in wrong order", bytes[0], (byte) consumerIndex);
    } else if (isReadyReturnedFalse) {
  public void write(@Param(name = "keepReady") boolean keepReady) throws IOException {
@Param(name = "keepReady", gen = BooleanGen.class)
    producerIndex++;
import static org.junit.Assert.assertEquals;
 * See the License for the specific language governing permissions and
  // @com.google.errorprone.annotations.Keep // called by lincheck reflectively
import org.junit.runner.RunWith;
import static org.junit.Assert.assertFalse;
  /**
        flushAction,
    keepReadyArray[producerIndex] = keepReady;

 * Lincheck.
  private static final int OPERATIONS_PER_THREAD = 6;

                    AtomicReference.class.getName())
  public final boolean equals(Object o) {
    writer.flush();
        .addGuarantee(
  }
        .actorsBefore(0)
  @Override
  private int consumerIndex;
/**
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Operation(nonParallelGroup = "write")
 * Unless required by applicable law or agreed to in writing, software
import static org.junit.Assert.assertTrue;
    consumerIndex++;
  private int bytesWritten;
 * you may not use this file except in compliance with the License.
 * operations are linearizable in each interleave scenario.
    options.check(AsyncServletOutputStreamWriterConcurrencyTest.class);
  private final AtomicBoolean initialOnWritePossible = new AtomicBoolean(true);
  }
          writeOrFlush();
          // The byte to be written must equal to consumerIndex, otherwise execution order is wrong
      assertTrue("flush must only be called while isReady() is true", isReady);
        .threads(2)
import io.grpc.servlet.AsyncServletOutputStreamWriter.Log;
  @Test
  @Operation(nonParallelGroup = "update")
        this::isReady,
import org.jetbrains.lincheck.datastructures.Param;
 */
   * @param keepReady when flushing:
        };
    }
   * The container initiates the first call shortly after {@code startAsync}.
  }
import org.jetbrains.lincheck.datastructures.Operation;
  /** If the writer is not ready, let it turn ready and call writer.onWritePossible(). */
    if (initialOnWritePossible.compareAndSet(true, false)) {
   *                  the ServletOutputStream should remain ready if keepReady == true;
 * Copyright 2022 The gRPC Authors

  private volatile boolean isReadyReturnedFalse;
import io.grpc.servlet.AsyncServletOutputStreamWriter.ActionItem;
      isReady = true;

  }
  private final boolean[] keepReadyArray = new boolean[OPERATIONS_PER_THREAD];

  /**
        new Log() {});
          assertTrue("write should only be called while isReady() is true", isReady);
      writeOrFlush();
        && bytesWritten == ((AsyncServletOutputStreamWriterConcurrencyTest) o).bytesWritten;
   *                  the ServletOutputStream should become unready if keepReady == false.
import java.util.concurrent.atomic.AtomicReference;
    return bytesWritten;
        .actorsPerThread(OPERATIONS_PER_THREAD)
  public void maybeOnWritePossible() throws IOException {
  @Operation(nonParallelGroup = "write")
 * Licensed under the Apache License, Version 2.0 (the "License");
  public void linCheck() {
      isReadyReturnedFalse = false;
public class AsyncServletOutputStreamWriterConcurrencyTest {
  public AsyncServletOutputStreamWriterConcurrencyTest() {
@ModelCheckingCTest
    return copyOfIsReady;
  // @com.google.errorprone.annotations.Keep

    producerIndex++;
      isReady = false;
          bytesWritten++;
            forClasses(
                    ConcurrentLinkedQueue.class.getName(),
    if (!keepReady) {

 * limitations under the License.
      isReady = true;
 * You may obtain a copy of the License at
@RunWith(JUnit4.class)
import org.jetbrains.lincheck.datastructures.ModelCheckingOptions;

  }
   */
        .actorsAfter(0)
 * distributed under the License is distributed on an "AS IS" BASIS,
      isReadyReturnedFalse = true;
  }
    if (!copyOfIsReady) {
   * Writes a single byte with value equal to {@link #producerIndex}.

  /**
import java.io.IOException;
/*
    boolean keepReady = keepReadyArray[consumerIndex];
  /** Public no-args constructor. */
    writer = new AsyncServletOutputStreamWriter(
import org.jetbrains.kotlinx.lincheck.strategy.managed.modelchecking.ModelCheckingCTest;
    boolean copyOfIsReady = isReady;
 * <p>The test executes two threads concurrently, one for write and flush, and the other for
   */
      assertFalse("isReady() already returned false, onWritePossible() will be invoked",
    return o instanceof AsyncServletOutputStreamWriterConcurrencyTest
 *
   * @param keepReady when the byte is written:
  private boolean isReady() {
import java.util.concurrent.atomic.AtomicBoolean;
    writer.writeBytes(new byte[]{(byte) producerIndex}, 1);
        (bytes, numBytes) -> () -> {
   *
   */
 * onWritePossible up to {@link #OPERATIONS_PER_THREAD} operations on each thread. Lincheck will
 * Test concurrency correctness of {@link AsyncServletOutputStreamWriter} using model checking with
 *
 *
   *                  the ServletOutputStream should become unready if keepReady == false.
    }
  }
 * test all possibly interleaves (on context switch) between the two threads, and then verify the
    }
}
  @Override
  }
    BiFunction<byte[], Integer, ActionItem> writeAction =
  // when isReadyReturnedFalse, writer.onWritePossible() will be called.
 *     http://www.apache.org/licenses/LICENSE-2.0

  private void writeOrFlush() {

                .allMethods()
    ModelCheckingOptions options = new ModelCheckingOptions()
      writer.onWritePossible();
  // @com.google.errorprone.annotations.Keep // called by lincheck reflectively

import java.util.concurrent.ConcurrentLinkedQueue;
                .treatAsAtomic());
import org.junit.runners.JUnit4;
  private int producerIndex;
import java.util.function.BiFunction;

 *
 */

        writeAction,
package io.grpc.servlet;
          isReadyReturnedFalse);
 * implementation detail such as whether it's using a lock-free approach or not.
  public void flush(@Param(name = "keepReady") boolean keepReady) throws IOException {


    };
   *                  the ServletOutputStream should remain ready if keepReady == true;
  private volatile boolean isReady;
 *
  private final AsyncServletOutputStreamWriter writer;
import org.junit.Test;
   * Flushes the writer.
