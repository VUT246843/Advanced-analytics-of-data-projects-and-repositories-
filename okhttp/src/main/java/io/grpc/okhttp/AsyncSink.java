      controlFramesInWrite++;
    }
            PerfMark.linkIn(link);

/**
  }
              flushEnqueued = false;
          throw new IOException("Unable to perform write due to unavailable sink.");
        }
  public void write(Buffer source, long byteCount) throws IOException {
 * exceptions will be delivered via a callback.
 * Licensed under the Apache License, Version 2.0 (the "License");
  /**
   * Sets the actual sink. It is allowed to call write / flush operations on the sink iff calling
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.internal.SerializingExecutor;
        } catch (IOException e) {
  @Nullable
        final Link link = PerfMark.linkOut();
        }
        }
            synchronized (lock) {
  /**
              // won't accumulate over time
import java.net.Socket;
    if (closed) {
      super.ping(ack, payload1, payload2);
  private boolean controlFramesExceeded;
  }
  private abstract class WriteRunnable implements Runnable {
 * limitations under the License.
    this.maxQueuedControlFrames = maxQueuedControlFrames;
            synchronized (lock) {

    this.transportExceptionHandler = checkNotNull(exceptionHandler, "exceptionHandler");
      }
}
    }
          try (TaskCloseable ignore = PerfMark.traceTask("WriteRunnable.runWrite")) {
  private Sink sink;
        buffer.write(source, byteCount);
   */
      controlFramesInWrite++;
            sink.write(buf, buf.size());
  private final Buffer buffer = new Buffer();
  FrameWriter limitControlFramesWriter(FrameWriter delegate) {
import io.grpc.okhttp.internal.framed.ErrorCode;
      serializingExecutor.execute(new WriteRunnable() {
          }
      });
        @Override
  private final Object lock = new Object();
            sink.close();
  @Override
          transportExceptionHandler.onException(e);
        } catch (IOException e) {
          Buffer buf = new Buffer();
package io.grpc.okhttp;
          transportExceptionHandler.onException(e);
            sink.flush();
  @GuardedBy("lock")
      synchronized (lock) {
        queuedControlFrames += controlFramesInWrite;
        if (!controlFramesExceeded && queuedControlFrames > maxQueuedControlFrames) {
  private boolean writeEnqueued = false;

            return;
import java.io.IOException;
            PerfMark.linkIn(link);
            socket.close();
 */
  @GuardedBy("lock")
      throw new IOException("closed");
            int writingControlFrames;
        buffer.close();
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

  private final SerializingExecutor serializingExecutor;
  @Override
  private boolean closed = false;
      int maxQueuedControlFrames) {
    }
              buf.write(buffer, buffer.size());
    }
        }
  }

        public void doRun() throws IOException {
    @Override
        controlFramesInWrite++;
        if (sink == null) {
final class AsyncSink implements Sink {
          return;
  private int queuedControlFrames;
          transportExceptionHandler.onException(e);
    public final void run() {
  private Socket socket;
  public Timeout timeout() {
      }

  }
              writingControlFrames = queuedControlFrames;
import io.perfmark.TaskCloseable;
 * Unless required by applicable law or agreed to in writing, software
      }
      if (ack) {
          transportExceptionHandler.onException(e);
      } catch (Exception e) {
  @Override
 * You may obtain a copy of the License at
      if (closeSocket) {
import static com.google.common.base.Preconditions.checkNotNull;
    checkNotNull(source, "source");
    public abstract void doRun() throws IOException;
      super(delegate);
  private boolean flushEnqueued = false;
 *
        @Override
      super.ackSettings(peerSettings);
          closeSocket = true;
    @Override
    if (closed) {
        transportExceptionHandler.onException(e);
    public void rstStream(int streamId, ErrorCode errorCode) throws IOException {
 * Copyright 2018 The gRPC Authors
          }
 * you may not use this file except in compliance with the License.
    return Timeout.NONE;

      serializingExecutor.execute(new WriteRunnable() {
        try {
import okio.Timeout;
      int maxQueuedControlFrames) {
    return new LimitControlFramesWriter(delegate);
      }
 * distributed under the License is distributed on an "AS IS" BASIS,
  @Nullable
import javax.annotation.Nullable;
        }
          try (TaskCloseable ignore = PerfMark.traceTask("WriteRunnable.runFlush")) {
          if (sink != null && buffer.size() > 0) {
        }
 * coalescing to minimize network packing transmit. Because I/O is handled asynchronously, most I/O
      });
  private final TransportExceptionHandler transportExceptionHandler;
      }
    public void ackSettings(Settings peerSettings) throws IOException {
  void becomeConnected(Sink sink, Socket socket) {
            sink.write(buffer, buffer.size());
        try {
  @GuardedBy("lock")
 * See the License for the specific language governing permissions and

 */
  private int controlFramesInWrite;

  }
  }
          socket.close();
            }
        if (flushEnqueued) {
  public void flush() throws IOException {
          if (sink != null) {
  private class LimitControlFramesWriter extends ForwardingFrameWriter {
   *
    checkState(this.sink == null, "AsyncSink's becomeConnected should only be called once.");
        }
    try (TaskCloseable ignore = PerfMark.traceTask("AsyncSink.flush")) {
          if (writeEnqueued || flushEnqueued || buffer.completeSegmentByteCount() <= 0) {
import io.grpc.okhttp.internal.framed.FrameWriter;
      boolean closeSocket = false;

import io.grpc.okhttp.internal.framed.Settings;
          controlFramesExceeded = true;

    }
          Buffer buf = new Buffer();
    this.sink = checkNotNull(sink, "sink");
    serializingExecutor.execute(new Runnable() {
 *
      }
  public void close() {
 * A sink that asynchronously write / flushes a buffer internally. AsyncSink provides flush
          }
/*

  }
    try (TaskCloseable ignore = PerfMark.traceTask("AsyncSink.write")) {
    if (closed) {
            sink.write(buf, buf.size());
      @Override

    this.socket = checkNotNull(socket, "socket");
  static AsyncSink sink(
        public void doRun() throws IOException {
              buf.write(buffer, buffer.completeSegmentByteCount());
  private final int maxQueuedControlFrames;
import io.perfmark.PerfMark;
import static com.google.common.base.Preconditions.checkState;
        flushEnqueued = true;

  }
      return;
        }
   * {@link #limitControlFramesWriter(FrameWriter)}.
    }

    });
              writeEnqueued = false;

    return new AsyncSink(executor, exceptionHandler, maxQueuedControlFrames);
 *

    this.serializingExecutor = checkNotNull(executor, "executor");
      synchronized (lock) {
import okio.Buffer;
        } catch (IOException e) {
        } else {
    @Override
   */
      SerializingExecutor executor, TransportExceptionHandler exceptionHandler,
import io.perfmark.Link;
   * {@code maxQueuedControlFrames} is only effective for frames written with
    @Override
              // Imprecise because we only tranfer complete segments, but not by much and error
            }
        return;
            synchronized (lock) {
          }
    closed = true;
    }
   * <p>should only be called once by thread of executor.
        } catch (IOException e) {
        }
            }
        doRun();
    }
import com.google.errorprone.annotations.concurrent.GuardedBy;
        final Link link = PerfMark.linkOut();
          }
          }
    }
      try {
      super.rstStream(streamId, errorCode);

        try {
          writeEnqueued = true;

        controlFramesInWrite = 0;
   * this method is scheduled in the executor. The socket is needed for closing.
    public void ping(boolean ack, int payload1, int payload2) throws IOException {
    }
  @Override
    public LimitControlFramesWriter(FrameWriter delegate) {
      throw new IOException("closed");

  private AsyncSink(SerializingExecutor executor, TransportExceptionHandler exceptionHandler,
      public void run() {
              queuedControlFrames -= writingControlFrames;
import io.grpc.okhttp.ExceptionHandlingFrameWriter.TransportExceptionHandler;
  }
import okio.Sink;
          if (socket != null) {

        try {
