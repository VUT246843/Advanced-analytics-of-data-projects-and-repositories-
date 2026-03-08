

 * MessageFramer.Sink}.

          .asRuntimeException();
    } catch (RuntimeException e) {
  private int writeUncompressed(InputStream message, int messageLength) throws IOException {
    if (maxOutboundMessageSize >= 0 && messageLength > maxOutboundMessageSize) {
 *
    int written = -1;
  }
    }
    messagesBuffered = 1;
        return;
   * closed or disposed, additional calls to this method will have no affect.

      buffer.release();
   *
    } else {
      @SuppressWarnings("BetaApi") // ByteStreams is not Beta in v27
      if (current != null && current.writableBytes() > 0) {
import com.google.common.io.ByteStreams;
    }
        current.write((byte)b);
        written = writeCompressed(message, messageLength);
      }
        int numMessages);
   * Write a message that has been serialized to a sequence of buffers.
    return written;
  @Override
      throw Status.RESOURCE_EXHAUSTED
  private Compressor compressor = Codec.Identity.NONE;
  /** OutputStream whose write()s are passed to the framer. */
     * @param numMessages the number of messages that this series of frames represents
  }
      }
   */
 * You may obtain a copy of the License at

      throw Status.INTERNAL.withDescription(err).asRuntimeException();
    }

  // effectively final.  Can only be set once.
    // The final message may not be completely written because we do not flush the last buffer.
    this.bufferAllocator = checkNotNull(bufferAllocator, "bufferAllocator");
  }
  }
  private int maxOutboundMessageSize = NO_MAX_OUTBOUND_MESSAGE_SIZE;
    public void write(int b) {
import static com.google.common.base.Preconditions.checkNotNull;
      byte[] singleByte = new byte[]{(byte)b};
    buffer = bufferList.get(bufferList.size() - 1);
      written = writeToOutputStream(message, compressingStream);
import java.util.ArrayList;
  private final StatsTraceContext statsTraceCtx;
      }
  public void close() {
    WritableBuffer writeableHeader = bufferAllocator.allocate(HEADER_LENGTH);
      throws IOException {
     * {@link #write(byte[], int, int)}.
   * Produce a collection of {@link WritableBuffer} instances from the data written to an
    return written;
  private class OutputStreamAdapter extends OutputStream {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    } catch (StatusRuntimeException e) {
  private boolean messageCompression = true;
          .withDescription(
    writeableHeader.write(headerScratch.array(), 0, headerScratch.position());
  @Override
  /**
      int readable = 0;
    return this;
      // This makes an unnecessary copy of the bytes when bytebuf supports array(). However, we
  }
    headerScratch.clear();
    this.compressor = checkNotNull(compressor, "Can't pass an empty compressor");
    this.sink = checkNotNull(sink, "sink");
      return writeKnownLengthUncompressed(message, messageLength);
      while (len > 0) {
    int written = writeToOutputStream(message, bufferChain);
    if (messageLength != -1 && written != messageLength) {
      messageLength = getKnownLength(message);
      throw e;
    }
                  Locale.US, "message too large %d > %d", messageLength , maxOutboundMessageSize))
    }
              String.format(
      String err = String.format("Message length inaccurate %s != %s", written, messageLength);
    public void write(byte[] b, int off, int len) {
    return writeToOutputStream(message, outputStreamAdapter);
   *
    while (len > 0) {
  private int writeKnownLengthUncompressed(InputStream message, int messageLength)
          len -= canWrite;
   * @param bufferAllocator allocates buffers that the transport can commit to the wire.
  public MessageFramer(
     */
  public void writePayload(InputStream message) {
    }
    }
      long written = ByteStreams.copy(message, outputStream);
    // Allocate the initial buffer chunk based on frame header + payload length.
     * Delivers a frame via the transport.
  // Tracing and stats-related states
          bufferList.add(current);
  }
  }
              String.format(
    verifyNotClosed();
  private void writeRaw(byte[] b, int off, int len) {
    headerScratch.clear();
  private int knownLengthPendingAllocation;
    @Override
     *
  private void releaseBuffer() {

    private int readableBytes() {
          current.write(b, off, canWrite);
   */
      throw Status.RESOURCE_EXHAUSTED
          int needed = Math.max(len, current.readableBytes() * 2);
      closed = true;
   * @param sink the sink used to deliver frames to the transport
      // defensively to prevent buffer leak issues if the framer code changes later.
    closed = true;
  @Override
        checkState(knownLengthPendingAllocation > 0, "knownLengthPendingAllocation reached 0");
   * Sink implemented by the transport layer to receive frames and forward them to their
          off += canWrite;
   * Flushes any buffered data in the framer to the sink.
    // Note that we are always delivering a small message to the transport here which
   */
    buffer = null;
          .withDescription("Failed to frame message")
    // Do not report the last message as sent.
      return ((Drainable) message).drainTo(outputStream);
      // expect performance-critical code to support drainTo().
    // may incur transport framing overhead as it may be sent separately to the contents
    statsTraceCtx.outboundMessage(currentMessageSeqNo);
        knownLengthPendingAllocation -= min(knownLengthPendingAllocation, buffer.writableBytes());
  /**
   * {@link OutputStream}.
  private boolean closed;

    WritableBuffer buf = buffer;
  private final ByteBuffer headerScratch = ByteBuffer.allocate(HEADER_LENGTH);

      compressingStream.close();
   */
    /**
     * @param frame a non-empty buffer to deliver or {@code null} if the framer is being
      throw new IllegalStateException("Framer already closed");

      throw Status.INTERNAL
  /**
import io.grpc.Codec;
    return closed;

    checkState(maxOutboundMessageSize == NO_MAX_OUTBOUND_MESSAGE_SIZE, "max size already set");
      if (buffer != null && buffer.writableBytes() == 0) {
      writeRaw(b, off, len);
  private final class BufferChainOutputStream extends OutputStream {
    if (!isClosed()) {
     * This is slow, don't call it.  If you care about write overhead, use a BufferedOutputStream.
      if (messageLength != 0 && compressed) {
    /**
  private int writeCompressed(InputStream message, int unusedMessageLength) throws IOException {

 *
    }
      throws IOException {
  private static final int HEADER_LENGTH = 5;
   * Writes out a payload message.
  }
   * Closes the framer and releases any buffers, but does not flush. After the framer is
  }
    }
import static com.google.common.base.Preconditions.checkArgument;
import io.grpc.Status;
    if (isClosed()) {
    if (messageLength != -1) {
        @Nullable WritableBuffer frame,
  private static final byte UNCOMPRESSED = 0;
      write(singleByte, 0, 1);
  }
    BufferChainOutputStream bufferChain = new BufferChainOutputStream();

     * {@link #write(byte[], int, int)}.
      off += toWrite;
    }
  private final WritableBufferAllocator bufferAllocator;
      buffer = null;
    @Override
    private final List<WritableBuffer> bufferList = new ArrayList<>();

    messagesBuffered = 0;
    }
    writeBufferChain(bufferChain, true);
    @Override
    /**
    if (inputStream instanceof KnownLength || inputStream instanceof ByteArrayInputStream) {

        current = bufferAllocator.allocate(Math.max(FIRST_BUFFER_SIZE, len));
          .withDescription(
      return readable;
 * See the License for the specific language governing permissions and
    if (message instanceof Drainable) {

      if (current == null) {
        readable += writableBuffer.readableBytes();
 * distributed under the License is distributed on an "AS IS" BASIS,
      sink.deliverFrame(bufferList.get(i), false, false, 0);
  }
    maxOutboundMessageSize = maxSize;
  @Override

 *     http://www.apache.org/licenses/LICENSE-2.0
     */
import io.grpc.Compressor;
  /**
  }
  }
 * limitations under the License.
     */
    }
    // Assign the current buffer to the last in the chain so it can be used
    knownLengthPendingAllocation = HEADER_LENGTH + messageLength;
   * disposed, additional calls to this method will have no affect.

    currentMessageWireSize = 0;
      return;
    messageCompression = enable;
  public interface Sink {
import javax.annotation.Nullable;
     * Better yet, you can use your own single byte buffer and call
    }
    messagesBuffered++;
    try {
    int written;
    }
import io.grpc.StatusRuntimeException;
    }
        buffer = bufferAllocator.allocate(knownLengthPendingAllocation);
import io.grpc.Drainable;
 * Licensed under the Apache License, Version 2.0 (the "License");
  /**
  }
    }
    // Commit all except the last buffer to the sink

    this.statsTraceCtx = checkNotNull(statsTraceCtx, "statsTraceCtx");
      write(singleByte, 0, 1);

    }
    statsTraceCtx.outboundMessageSent(currentMessageSeqNo, currentMessageWireSize, written);
          // the allocator may allocate more or less than this amount.
        commitToSink(false, false);

 * you may not use this file except in compliance with the License.
  // transportTracer is nullable until it is integrated with client transports
          .asRuntimeException();
  }
 * Encodes gRPC messages to be delivered via the transport layer which implements {@link
    // of the GRPC frame.
      }
  public MessageFramer setCompressor(Compressor compressor) {
   * {@link #close()} or {@link #dispose()}.
  private int messagesBuffered;
    sink.deliverFrame(writeableHeader, false, false, messagesBuffered - 1);
 */
   */
      buffer.write(b, off, toWrite);
/**
          .withDescription("Failed to frame message")
import java.io.OutputStream;
          .withCause(e)
          current = bufferAllocator.allocate(needed);
    private WritableBuffer current;
   * Creates a {@code MessageFramer}.
 * Unless required by applicable law or agreed to in writing, software
   */
import io.grpc.KnownLength;

    }
      }
  /**
    statsTraceCtx.outboundWireSize(currentMessageWireSize);
  }
          .asRuntimeException();
        } else {
  @Override
      throw Status.INTERNAL
          .asRuntimeException();
  private long currentMessageWireSize;
  private final OutputStreamAdapter outputStreamAdapter = new OutputStreamAdapter();
 */
    // Note that the allocator may allocate a buffer larger or smaller than this length
      throw Status.RESOURCE_EXHAUSTED
  @Override
  /**

import java.io.ByteArrayInputStream;
    writeRaw(headerScratch.array(), 0, headerScratch.position());
  /**
  private WritableBuffer buffer;
  private void writeBufferChain(BufferChainOutputStream bufferChain, boolean compressed) {
    int messageLength = bufferChain.readableBytes();

 * Copyright 2014 The gRPC Authors
        }

import java.io.InputStream;
    int messageLength = -2;
    // for future writes or written with end-of-stream=true on close.
   */
    if (buffer != null && buffer.readableBytes() > 0) {
    return -1;

  public boolean isClosed() {
   * @param message contains the message to be written out. It will be completely consumed.

  private static final int NO_MAX_OUTBOUND_MESSAGE_SIZE = -1;
  public void dispose() {
  public void setMaxOutboundMessageSize(int maxSize) {
    return this;
    currentMessageWireSize = messageLength;

      int toWrite = min(len, buffer.writableBytes());
    @Override
import java.nio.ByteBuffer;
      return inputStream.available();
public class MessageFramer implements Framer {
      }
      currentMessageWireSize = messageLength;
        boolean endOfStream,
      Sink sink, WritableBufferAllocator bufferAllocator, StatsTraceContext statsTraceCtx) {
  /**
    if (buffer != null) {
  }
import static com.google.common.base.Preconditions.checkState;
      }
        bufferList.add(current);
              String.format(
  private void verifyNotClosed() {
    if (maxOutboundMessageSize >= 0 && written > maxOutboundMessageSize) {
          .asRuntimeException();
    releaseBuffer();
    }
  private static final byte COMPRESSED = 1;
        boolean flush,
    statsTraceCtx.outboundUncompressedSize(written);
  }
  private int currentMessageSeqNo = -1;
    public void write(int b) {
  private static int writeToOutputStream(InputStream message, OutputStream outputStream)
          // Assume message is twice as large as previous assumption if were still not done,
    writeBufferChain(bufferChain, false);
    BufferChainOutputStream bufferChain = new BufferChainOutputStream();
/*
    } catch (IOException e) {
   */
    for (int i = 0; i < bufferList.size() - 1; i++) {
    private static final int FIRST_BUFFER_SIZE = 4096;
    boolean compressed = messageCompression && compressor != Codec.Identity.NONE;
  public MessageFramer setMessageCompression(boolean enable) {
    }
      byte[] singleByte = new byte[]{(byte)b};
    currentMessageSeqNo++;
import static java.lang.Math.min;
import java.util.List;
import java.util.Locale;
    List<WritableBuffer> bufferList = bufferChain.bufferList;
    headerScratch.put(compressed ? COMPRESSED : UNCOMPRESSED).putInt(messageLength);
  private void commitToSink(boolean endOfStream, boolean flush) {
      for (WritableBuffer writableBuffer : bufferList) {

  public void flush() {
      if (buffer == null) {
  /**
}

                  Locale.US, "message too large %d > %d", written , maxOutboundMessageSize))

   */
   * Flushes and closes the framer and releases any buffers. After the framer is closed or

package io.grpc.internal;
      if (buffer != null && buffer.readableBytes() == 0) {
  }

        written = writeUncompressed(message, messageLength);
     * @param endOfStream whether the frame is the last one for the GRPC stream
    try {
      } else {
   */
        // Request len bytes initially from the allocator, it may give us more.

   * Indicates whether or not this framer has been closed via a call to either
    void deliverFrame(
          .withCause(e)
          .withDescription(
    if (messageLength == 0) {
      len -= toWrite;
import java.io.IOException;
  private int getKnownLength(InputStream inputStream) throws IOException {

    } finally {
      }
   * if &gt; 0 - the number of bytes to allocate for the current known-length message.
     * This is slow, don't call it.  If you care about write overhead, use a BufferedOutputStream.
    OutputStream compressingStream = compressor.compress(bufferChain);
      commitToSink(true, true);
   * Write an unserialized message with a known length, uncompressed.
    }

      commitToSink(false, true);
      return (int) written;
  private final Sink sink;
  /**

     *              closed and there is no data to deliver.
  @Override
        int canWrite = Math.min(len, current.writableBytes());
     * Better yet, you can use your own single byte buffer and call
   * destination.
      // This should not be possible, since sink#deliverFrame doesn't throw.
      // With the current code we don't expect readableBytes > 0 to be possible here, added
    public void write(byte[] b, int off, int len) {
      buffer = writeableHeader;
     * @param flush {@code true} if more data may not be arriving soon
  @Override
      // the payload had 0 length so make the header the current buffer.
  }
 *
        releaseBuffer();
    sink.deliverFrame(buf, endOfStream, flush, messagesBuffered);
   */
  }
    headerScratch.put(UNCOMPRESSED).putInt(messageLength);
        if (canWrite == 0) {
    if (maxOutboundMessageSize >= 0 && messageLength > maxOutboundMessageSize) {

                  Locale.US, "message too large %d > %d", messageLength , maxOutboundMessageSize))
  }
      checkArgument(written <= Integer.MAX_VALUE, "Message size overflow: %s", written);
