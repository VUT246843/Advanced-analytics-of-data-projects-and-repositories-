    Buffer buffer = new Buffer();
  }
    }
 * Copyright 2018 The gRPC Authors
      while ((r = runnables.poll()) != null) {

  public void flushCoalescing_shouldMergeWrites() throws IOException {
    sink.becomeConnected(mockedSink, socket);
    Buffer buffer = new Buffer();
    queueingExecutor.runAll();
    inOrder.verify(mockedSink).flush();
  private final Socket socket = mock(Socket.class);
    byte[] secondData = "a longer string".getBytes(StandardCharsets.UTF_8);
      sink.flush();
  }

      assertThat(e).hasMessageThat().contains("closed");
  }

    buffer.writeUtf8("any message");
    sink.flush();
    int padding = 10;

    sink.write(buffer, buffer.size());
    sink.write(buffer, buffer.size());
   * QueueingExecutor#runAll} in serial order.
    sink.write(buffer.write(firstData), buffer.size());
    sink.becomeConnected(mockedSink, socket);
  }

    queueingExecutor.runAll();
  @Test
    // writing smaller than completed segment, shouldn't trigger write to Sink.
import org.mockito.ArgumentCaptor;
    Exception ioException = new IOException("some exception");

    }
      // do nothing
    sink.flush();
      assertThat(e).hasMessageThat().contains("closed");
  private final QueueingExecutor queueingExecutor = new QueueingExecutor();
    verify(exceptionHandler, never()).onException(any(Throwable.class));
    InOrder inOrder = inOrder(mockedSink);
    // first trying to send of all complete segments, but not the padding
  public void write_shouldCachePreviousException() throws IOException {
/** Tests for {@link AsyncSink}. */
 *
    sink.close();
import static org.mockito.Mockito.reset;
  @Test
    byte[] secondData = "a longer string".getBytes(StandardCharsets.UTF_8);
 * See the License for the specific language governing permissions and

import org.mockito.InOrder;
    Buffer buffer = new Buffer();
    inOrder.verify(mockedSink)

    Buffer buffer = new Buffer().write(firstData);
    try {
  @Test

 * you may not use this file except in compliance with the License.
    inOrder.verify(mockedSink).flush();
      sink.flush();
      // removes byteCount bytes from source.
    sink.close();
import static org.mockito.ArgumentMatchers.eq;
    @Override
    inOrder.verify(mockedSink)
    sink.write(buffer.write(firstData), buffer.size());
    sink.becomeConnected(mockedSink, socket);
  public void close_writeShouldThrowException() {
import static org.mockito.ArgumentMatchers.any;
    public void execute(Runnable command) {
    buffer.writeUtf8("any message");


  }
    queueingExecutor.runAll();
  public void flushCoalescing_shouldMergeTwoQueuedFlushesAndWrites() throws IOException {
  public void writeAndFlush_beforeConnected() throws IOException {
    sink.flush();
import java.nio.charset.StandardCharsets;
  @Test
    }
    queueingExecutor.runAll();
    sink.becomeConnected(mockedSink, socket);
    sink.becomeConnected(mockedSink, socket);
    queueingExecutor.runAll();
    assertThat(t).isInstanceOf(IOException.class);

 * You may obtain a copy of the License at
    sink.flush();
        r.run();
    sink.write(buffer.write(secondData), buffer.size());
    verify(mockedSink).write(any(Buffer.class), eq((long) payloadSize - completeSegmentBytes));
import static org.mockito.Mockito.mock;
    queueingExecutor.runAll();
import okio.Sink;
    verify(exceptionHandler, never()).onException(any(Throwable.class));
package io.grpc.okhttp;
    sink.flush();
    queueingExecutor.runAll();
      runnables.add(command);
    sink.becomeConnected(mockedSink, socket);
import java.util.concurrent.ConcurrentLinkedQueue;
  /**
    queueingExecutor.runAll();
    assertThat(t).hasMessageThat().contains("unavailable sink");
  /** Test sink to mimic real Sink behavior since write has a side effect. */
      assertThat(e).hasMessageThat().contains("closed");


    queueingExecutor.runAll();
import static org.mockito.ArgumentMatchers.anyLong;
 *     http://www.apache.org/licenses/LICENSE-2.0

    byte[] firstData = "a string".getBytes(StandardCharsets.UTF_8);
  public void flushCoalescing_shouldNotMergeTwoDistinctFlushes() throws IOException {

import static org.mockito.Mockito.CALLS_REAL_METHODS;

import static org.junit.Assert.fail;
 * Licensed under the Apache License, Version 2.0 (the "License");
    }
    verify(mockedSink, never()).flush();
  private final Sink mockedSink = mock(VoidSink.class, CALLS_REAL_METHODS);


  public void flush_shouldThrowIfAlreadyClosed() throws IOException {
  }
import static org.mockito.Mockito.never;
    doThrow(ioException)
    try {
    sink.becomeConnected(mockedSink, socket);
    sink.write(buffer.writeUtf8("hello"), buffer.size());
    queueingExecutor.runAll();
    byte[] firstData = "a string".getBytes(StandardCharsets.UTF_8);

  public void write_shouldThrowIfAlreadyClosed() throws IOException {
  }
  }
    sink.write(buffer, buffer.size());
    inOrder.verify(mockedSink).write(any(Buffer.class), anyLong());
  public void noCoalesceRequired() throws IOException {
    sink.write(buffer, completeSegmentBytes + padding);
  public void write_callSinkIfBufferIsLargerThanSegmentSize() throws IOException {
    inOrder.verify(mockedSink).write(any(Buffer.class), anyLong());
    inOrder.verify(mockedSink).write(any(Buffer.class), anyLong());
import static org.mockito.Mockito.verify;
    InOrder inOrder = inOrder(mockedSink);
    verify(mockedSink, never()).flush();
    }
    sink.write(buffer, buffer.size());
@RunWith(JUnit4.class)
    queueingExecutor.runAll();
import okio.Timeout;
import java.util.concurrent.Executor;
      assertThat(e).hasMessageThat().contains("closed");
public class AsyncSinkTest {
    sink.write(buffer.writeUtf8("hello"), buffer.size());
  }
import static com.google.common.truth.Truth.assertThat;
import static org.mockito.Mockito.timeout;
    try {
   */
    // flush should write everything.
    assertThat(buffer.size()).isEqualTo((long) (payloadSize - completeSegmentBytes - padding));
    public void close() throws IOException {

import org.junit.runner.RunWith;
import static org.mockito.Mockito.doThrow;

    queueingExecutor.runAll();
      sink.write(new Buffer(), 0);
    sink.close();
import io.grpc.okhttp.ExceptionHandlingFrameWriter.TransportExceptionHandler;
      queueingExecutor.runAll();

import java.io.IOException;
    doThrow(ioException)
    verify(mockedSink, never()).flush();
    inOrder.verify(mockedSink).flush();
    sink.flush();

    ArgumentCaptor<Throwable> captor = ArgumentCaptor.forClass(Throwable.class);
import org.junit.Test;
    assertThat(buffer.exhausted()).isTrue();
      queueingExecutor.runAll();
   * Executor queues incoming runnables instead of running it. Runnables can be invoked via {@link
 */
import okio.Buffer;
    buffer.writeUtf8("any message");
    queueingExecutor.runAll();
  }
    sink.write(buffer, buffer.size());
      fail("should fail");
      fail("should throw ioException");

    assertThat(completeSegmentBytes).isLessThan(payloadSize);
    queueingExecutor.runAll();

    sink.close();
  public void close_flushShouldThrowException() throws IOException {
    sink.becomeConnected(mockedSink, socket);

        .write(any(Buffer.class), eq((long) firstData.length + secondData.length));
  @Test
    Throwable t = captor.getValue();
      queueingExecutor.runAll();
  }
import org.junit.runners.JUnit4;
    queueingExecutor.runAll();
    @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        .when(mockedSink).write(any(Buffer.class), anyLong());
import static org.mockito.Mockito.inOrder;

/*

    buffer.write(new byte[payloadSize]);

 *
    sink.write(buffer.write(secondData), buffer.size());
    try {
    }
  @Test


  @Test
    sink.close();
    verify(mockedSink).flush();
      // do nothing
      sink.write(buffer, buffer.size());
  @Test
    Buffer buffer = new Buffer();
    Buffer buffer = new Buffer();
    sink.write(buffer, buffer.size());
    inOrder.verify(mockedSink).flush();

    reset(mockedSink);
    buffer = new Buffer().write(secondData);

}
    int completeSegmentBytes = (int) buffer.completeSegmentByteCount();
    InOrder inOrder = inOrder(mockedSink);
  }
  }

    Exception ioException = new IOException("some exception");
  private final TransportExceptionHandler exceptionHandler = mock(TransportExceptionHandler.class);
      return Timeout.NONE;
  public void close_multipleCloseShouldNotThrow() throws IOException {
    } catch (IOException e) {
  private static class VoidSink implements Sink {
    public void runAll() {
    }
      Runnable r;

    Buffer buffer = new Buffer();
 * limitations under the License.


    int payloadSize = 8192 * 2 - 1;
    verify(exceptionHandler, timeout(1000)).onException(ioException);
    Buffer buffer = new Buffer();
    Buffer buffer = new Buffer();
    InOrder inOrder = inOrder(mockedSink);
import java.net.Socket;
    sink.write(buffer, buffer.size());
  @Test
    byte[] firstData = "a string".getBytes(StandardCharsets.UTF_8);
      fail("should throw ioException");
    sink.becomeConnected(mockedSink, socket);
  @Test
    verify(mockedSink, never()).write(any(Buffer.class), anyLong());
  private static class QueueingExecutor implements Executor {
    }
    } catch (IOException e) {

      }
    sink.flush();
    public void flush() throws IOException {

    public Timeout timeout() {
  @Test
        .when(mockedSink).write(any(Buffer.class), anyLong());
    queueingExecutor.runAll();
    }


    }
    verify(mockedSink).write(any(Buffer.class), eq((long) completeSegmentBytes));
import io.grpc.internal.SerializingExecutor;
 * Unless required by applicable law or agreed to in writing, software
    private final Queue<Runnable> runnables = new ConcurrentLinkedQueue<>();
    } catch (IOException e) {
    byte[] secondData = "a longer string".getBytes(StandardCharsets.UTF_8);

  private final AsyncSink sink =
    } catch (IOException e) {



    public void write(Buffer source, long byteCount) throws IOException {
  }
      fail("should fail");
    sink.flush();
    sink.close();
      source.read(new byte[(int) byteCount], 0, (int) byteCount);
    inOrder.verify(mockedSink).flush();
    // OkHttp is using 8192 as segment size.
  @Test
    verify(exceptionHandler).onException(captor.capture());
    sink.becomeConnected(mockedSink, socket);
        .write(any(Buffer.class), eq((long) firstData.length + secondData.length));
    @Override
    sink.flush();
 *
    @Override
    @Override
 * distributed under the License is distributed on an "AS IS" BASIS,
      AsyncSink.sink(new SerializingExecutor(queueingExecutor), exceptionHandler, 10000);
    queueingExecutor.runAll();
import java.util.Queue;
    verify(mockedSink, never()).write(any(Buffer.class), anyLong());
