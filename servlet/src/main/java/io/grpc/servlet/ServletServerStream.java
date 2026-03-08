 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      consumer.accept(
    public void bytesRead(int numBytes) {
 *
      writer.onWritePossible();
    private int index;
   */
      if (logger.isLoggable(WARNING)) {
  @Override
import io.grpc.internal.StatsTraceContext;
 */
    }
  private final String authority;
    @Override
        transportState.runOnTransportThread(
    if (logger.isLoggable(FINE)) {
      try {
      }
    @Override
      if (logger.isLoggable(FINE)) {
 * you may not use this file except in compliance with the License.
    this.attributes = attributes;
      }
    this.authority = authority;
import static java.util.logging.Level.FINEST;
      this.bytes = new byte[min(1024 * 1024, capacityHint)];

        logger.log(WARNING, String.format("[{%s}] Exception when flushBuffer", logId), e);
    @Override
final class ServletServerStream extends AbstractServerStream {
import io.grpc.internal.SerializingExecutor;
      super(maxMessageSize, statsTraceCtx, transportTracer);
    }
import com.google.common.io.BaseEncoding;
    @Override
import io.grpc.InternalLogId;
    @Override
    }

    public void onError(Throwable t) {
 *
    @Override
  }
  static String toHexString(byte[] bytes, int length) {
  @Override
  private static final Logger logger = Logger.getLogger(ServletServerStream.class.getName());



import io.grpc.internal.TransportFrameUtil;
    public void onWritePossible() throws IOException {
      transportThreadExecutor.execute(r);
      return trailers;

    @Override
      // close() calls writeTrailers(), which calls AsyncContext.complete()

    @Override
    public void deframeFailed(Throwable cause) {
  private final class GrpcWriteListener implements WriteListener {
  }
    public Map<String, String> get() {
    private final int capacity;
  public Attributes getAttributes() {
        return;

            FINEST,

      // There is no way to RST_STREAM with CANCEL code, so write trailers instead
  private final class Sink implements AbstractServerStream.Sink {

      } catch (IOException e) {
      // no-op
  }
    return -1;
      try {
    public void release() {}

      return capacity - index;
      // If the resp is not committed, cancel() to avoid being redirected to an error page.
          if (numBytes > 0) {

  }
      resp.setTrailerFields(trailerSupplier);
import io.grpc.Metadata;
    if (length > 80) {

import javax.servlet.AsyncContext;
    return sink;
        }
    }
      hex += "...";
    @Override

import java.util.Map;
  }
    this.resp = (HttpServletResponse) asyncCtx.getResponse();
            "[{0}] writeTrailers: {1}, headersSent = {2}, status = {3}",
    for (int i = 0; i < serializedHeaders.length; i += 2) {
    }
    if (length > 64) {

    @Override
import static java.lang.Math.max;
  protected ServletTransportState transportState() {
          }
      } else {
      if (!resp.isCommitted()) {
  private final AsyncServletOutputStreamWriter writer;
}

      // Else, the container will send RST_STREAM at the end.

        int maxMessageSize, StatsTraceContext statsTraceCtx, TransportTracer transportTracer) {

  private static void serializeHeaders(Metadata metadata, BiConsumer<String, String> consumer) {
 * distributed under the License is distributed on an "AS IS" BASIS,
  private final Sink sink = new Sink();
  @Override
    }
    public int writableBytes() {
        if (frame != null) {
      if (logger.isLoggable(FINEST)) {
    }

    resp.getOutputStream().setWriteListener(new GrpcWriteListener());

  protected Sink abstractServerStreamSink() {

          writer.writeBytes(((ByteArrayWritableBuffer) frame).bytes, frame.readableBytes());
  private static final class ByteArrayWritableBuffer implements WritableBuffer {
    @Override
  }
    public void runOnTransportThread(Runnable r) {
    public void writeFrame(@Nullable WritableBuffer frame, boolean flush, int numMessages) {
      writer.complete();
    }
        logger.log(FINE, String.format("[{%s}] Error: ", logId), t);
    this.writer = new AsyncServletOutputStreamWriter(
import java.io.IOException;
      } catch (IOException e) {
    public void write(byte b) {
import com.google.common.util.concurrent.MoreExecutors;

  }
 * You may obtain a copy of the License at
    ByteArrayWritableBuffer(int capacityHint) {
      transportState.runOnTransportThread(() -> transportState.transportReportStatus(status));
      }
    return hex;
            "[{0}] writeFrame: numBytes = {1}, flush = {2}, numMessages = {3}",
      int offset = max(64, length - 16);
   * If the async servlet operation has been completed.


import javax.annotation.Nullable;
  public int streamId() {
      writeHeadersToServletResponse(headers);

import java.util.function.Supplier;
    }
        logger.log(
  }
    }
import static java.util.logging.Level.FINE;
      if (logger.isLoggable(FINE)) {
    return attributes;
 * Copyright 2018 The gRPC Authors
  private final HttpServletResponse resp;
      }

      if (asyncCompleted) {
        cancel(Status.fromThrowable(t));
import static java.util.logging.Level.WARNING;
 * See the License for the specific language governing permissions and

  @Override
    private ServletTransportState(
            new Object[]{logId, frame == null ? 0 : frame.readableBytes(), flush, numMessages});
      hex += BaseEncoding.base16().encode(bytes, offset, length - offset);
    return authority;

            onSendingBytes(numBytes);
      }
  }
      bytes[index++] = b;


      InternalLogId logId) throws IOException {
            FINE,
 *     http://www.apache.org/licenses/LICENSE-2.0
    final TrailerSupplier trailerSupplier = new TrailerSupplier();
      // no flow control yet
    resp.setStatus(HttpServletResponse.SC_OK);

          new String(serializedHeaders[i], StandardCharsets.US_ASCII),
          new String(serializedHeaders[i + 1], StandardCharsets.US_ASCII));
    final Map<String, String> trailers = Collections.synchronizedMap(new HashMap<>());
    }
    super(ByteArrayWritableBuffer::new, statsTraceCtx);
  }
        return;
        writeHeadersToServletResponse(trailers);
    }
    public void cancel(Status status) {
    // Discard any application supplied duplicates of the reserved headers
        if (flush) {

  final class ServletTransportState extends TransportState {
  ServletServerStream(
package io.grpc.servlet;
import static io.grpc.internal.GrpcUtil.CONTENT_TYPE_GRPC;
        new ServletTransportState(maxInboundMessageSize, statsTraceCtx, new TransportTracer());
    metadata.discardAll(GrpcUtil.TE_HEADER);
  }
      AsyncContext asyncCtx,

 * Unless required by applicable law or agreed to in writing, software
import io.grpc.Attributes;

    TrailerSupplier() {}
    public void writeHeaders(Metadata headers, boolean flush) {
      if (frame == null && !flush) {

  private final ServletTransportState transportState;
    return transportState;
      Attributes attributes,
import javax.servlet.http.HttpServletResponse;
      logger.log(FINE, "[{0}] writeHeaders {1}", new Object[] {logId, metadata});
        serializeHeaders(trailers,
    metadata.discardAll(GrpcUtil.USER_AGENT_KEY);
      int maxInboundMessageSize,
      if (!headersSent) {
  volatile boolean asyncCompleted = false;
        cancel(Status.fromThrowable(e));
      }


import io.grpc.internal.AbstractServerStream;
  public String getAuthority() {
            new Object[] {logId, trailers, headersSent, status});
      }
    }
    }
    }
    }
 * limitations under the License.
    transportState =
        writer.flush();

      return index;
    public int readableBytes() {
import io.grpc.internal.WritableBuffer;
import javax.servlet.WriteListener;


        logger.log(
      this.capacity = bytes.length;
    }
      } else {
      }
      System.arraycopy(src, srcIndex, bytes, index, length);
      index += length;
import io.grpc.internal.GrpcUtil;
import java.util.Collections;
import java.util.HashMap;
        logger.log(WARNING, String.format("[{%s}] Exception writing message", logId), e);
  private final InternalLogId logId;
    }

    byte[][] serializedHeaders = TransportFrameUtil.toHttp2Headers(metadata);
          writer.flush();
import java.util.function.BiConsumer;
    resp.setContentType(CONTENT_TYPE_GRPC);

  private static final class TrailerSupplier implements Supplier<Map<String, String>> {
      }
/*
import io.grpc.internal.TransportTracer;
    @Override
  }
import java.nio.charset.StandardCharsets;
        asyncCtx, transportState, logId);
        logger.fine("ignore cancel as already completed");
  @Override

    this.logId = logId;
        logger.log(WARNING, String.format("[{%s}] Exception processing message", logId), cause);
import io.grpc.Status;
      cancel(Status.fromThrowable(cause));
    public void writeTrailers(Metadata trailers, boolean headersSent, Status status) {
 * Licensed under the Apache License, Version 2.0 (the "License");
    public void write(byte[] src, int srcIndex, int length) {
    }
  /**
      close(status, new Metadata());
  }
  private void writeHeadersToServletResponse(Metadata metadata) {
    @Override
    serializeHeaders(metadata, resp::addHeader);
    private final SerializingExecutor transportThreadExecutor =

  private final Attributes attributes;

    @Override
    @Override
      }
import java.util.logging.Logger;
            (k, v) -> trailerSupplier.get().merge(k, v, (oldV, newV) -> oldV + "," + newV));
    }
import static io.grpc.internal.GrpcUtil.CONTENT_TYPE_KEY;
        cancel(Status.fromThrowable(e));
  }

      String authority,
      StatsTraceContext statsTraceCtx,
    final byte[] bytes;
          int numBytes = frame.readableBytes();
 *
    metadata.discardAll(CONTENT_TYPE_KEY);


        }
import static java.lang.Math.min;
            () -> transportState.transportReportStatus(Status.fromThrowable(t)));
    String hex = BaseEncoding.base16().encode(bytes, 0, min(length, 64));
        new SerializingExecutor(MoreExecutors.directExecutor());
