    stopDelivery = true;
      return;
   * Processes the GRPC message body, which depending on frame header flags may be compressed.
    }
  private void processHeader() {
  /**
import io.grpc.Decompressor;
        fullStreamDecompressor.close();
        throw new IOException("Mark not supported");
   */
    maxInboundMessageSize = messageSize;
      }
    return unprocessed == null && fullStreamDecompressor == null;
 * you may not use this file except in compliance with the License.
   *

          unlimitedStream, maxInboundMessageSize, statsTraceCtx);
          } catch (IOException e) {
  private final StatsTraceContext statsTraceCtx;
      close();
        checkNotNull(fullStreamDecompressor, "Can't pass a null full stream decompressor");
   * of the deframing thread, and must be followed by a call to {@link #close()} in the deframing

          .asRuntimeException();
     *
    this.statsTraceCtx = checkNotNull(statsTraceCtx, "statsTraceCtx");
    } else {
  private void deliver() {
  /**
       * has requested another message.  At this point in the function, either all frames have been
          if (unprocessed.readableBytes() == 0) {
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
    private final StatsTraceContext statsTraceCtx;
   * Processes the GRPC compression header which is composed of the compression flag and the outer
        deliver();
      while (!stopDelivery && pendingDeliveries > 0 && readRequiredBytes()) {
            nextFrame.addBuffer(ReadableBuffers.wrap(inflatedBuffer, inflatedIndex, n));
 *     http://www.apache.org/licenses/LICENSE-2.0
      if (totalBytesRead > 0) {
  boolean hasPendingDeliveries() {
        (compressedFlag || fullStreamDecompressor != null) ? -1 : inboundBodyWireSize);
     */
    int deflatedBytesRead = 0;

          int toRead = Math.min(missingBytes, unprocessed.readableBytes());
    try {
    statsTraceCtx.inboundMessageRead(currentMessageSeqNo, inboundBodyWireSize,
      mark = count;
      return;
    @Override
      verifySize();
    }
            // deliveries remaining.
            deflatedBytesRead += fullStreamDecompressor.getAndResetDeflatedBytesConsumed();
  private InputStream getUncompressedBody() {
  }
    if (isClosed()) {
      /*
  @Override
    @Override
        needToCloseData = false;


              inflatedBuffer = new byte[Math.min(missingBytes, MAX_BUFFER_SIZE)];
    }
    try {
  private GzipInflatingBuffer fullStreamDecompressor;
    nextFrame = null;
          }
            throw new RuntimeException(e);
    public int read() throws IOException {

      return result;

      if (count > maxCount) {
   * Sets a flag to interrupt delivery of any currently queued messages. This may be invoked outside
}
    pendingDeliveries += numMessages;
   * @param listener listener for deframer events.
  private boolean isStalled() {

       */
    }
      }
    }
     *

    public int read(byte[] b, int off, int len) throws IOException {
    }
            }
      if (nextFrame == null) {
              inflatedIndex = 0;
      nextFrame = null;
   * @param maxMessageSize the maximum allowed size for received messages.
  /**
      if (needToCloseData) {
          } else {
  private boolean closeWhenComplete = false;
    } finally {
        }
      return fullStreamDecompressor.isStalled();
     * Called when the deframer closes.
              // No more inflated data is available.
    currentMessageSeqNo++;
      if (result != -1) {
    compressedFlag = (type & COMPRESSED_FLAG_MASK) != 0;
    inboundBodyWireSize = 0;
    @Override
      if (stopDelivery) {

              return false;
    public synchronized void reset() throws IOException {
      InputStream messageToReturn = message;
  @Override
   * A listener of deframing events. These methods will be invoked from the deframing thread.
    // unknown until all bytes are read, and we don't know when it happens.
import java.io.Closeable;
    } else if (isStalled()) {
            processHeader();


        nextFrame = new CompositeReadableBuffer();
  }
        throw new IOException("Mark not set");
      TransportTracer transportTracer) {
      return true;
    if (isClosed()) {
  private int requiredLength = HEADER_LENGTH;
      }
      throw Status.RESOURCE_EXHAUSTED.withDescription(
    state = State.HEADER;
          case BODY:
          "Can't decode compressed gRPC message as compression not configured")

    this.decompressor = checkNotNull(decompressor, "decompressor");
          .asRuntimeException();
     * @param hasPartialMessage whether the deframer contained an incomplete message at closing.
  }


  private final TransportTracer transportTracer;
  }
     * This is typically used to indicate to the underlying transport that more data can be
   */
    // request more messages. This is safe as we simply loop until pendingDelivers = 0
import static com.google.common.base.Preconditions.checkNotNull;
      // Enforce the maxMessageSize limit on the returned stream.
      while ((missingBytes = requiredLength - nextFrame.readableBytes()) > 0) {
    this.listener = checkNotNull(listener, "sink");
   * additional messages before noticing that the {@code stopDelivery} flag has been set.
      }
      }
    if (requiredLength < 0 || requiredLength > maxInboundMessageSize) {
    try {
            inboundBodyWireSize += deflatedBytesRead;
   * Indicates whether or not this deframer has been closed.
     * Called to deliver the next complete message.
   *                     {@code NONE} meaning unsupported

    checkState(this.fullStreamDecompressor == null, "full stream decompressor already set");
  /**
    void deframeFailed(Throwable cause);
    }
      if (!in.markSupported()) {
      return result;
    public InputStream next() {
 *
    this.fullStreamDecompressor =
      throw Status.INTERNAL.withDescription(
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      this.maxMessageSize = maxMessageSize;
    try {
 *
        nextFrame.close();
  private int inflatedIndex;
  private static final int COMPRESSED_FLAG_MASK = 1;
    this.listener = listener;
    public long skip(long n) throws IOException {
      reportCount();
    checkState(decompressor == Codec.Identity.NONE, "per-message decompressor already set");
            inboundBodyWireSize += totalBytesRead;
  }
    HEADER, BODY
  private boolean readRequiredBytes() {
    private SingleMessageProducer(InputStream message) {
          totalBytesRead += toRead;
  }
     * @param numBytes the number of bytes read from the deframer's input source.
    checkState(fullStreamDecompressor == null, "Already set full stream decompressor");

 * limitations under the License.
        close();
      if (result != -1) {
 * See the License for the specific language governing permissions and
    /**
    // Continue reading the frame body.
          fullStreamDecompressor.addGzippedBytes(data);
          .asRuntimeException();
  @Override
  public void setFullStreamDecompressor(GzipInflatingBuffer fullStreamDecompressor) {
   * frame length.
  }
   */
    listener.messagesAvailable(new SingleMessageProducer(stream));
import java.io.IOException;

      verifySize();
      throw Status.INTERNAL.withDescription(
      return;
        throw Status.RESOURCE_EXHAUSTED
      if (unprocessed != null) {
            pendingDeliveries--;
  private static final int RESERVED_MASK = 0xFE;
  public interface Listener {
  public void close() {
       * frame and not in unprocessed.  If there is extra data but no pending deliveries, it will
  @Override
   * Reads and delivers as many messages to the listener as possible.

  private static final int MAX_BUFFER_SIZE = 1024 * 1024 * 2;
  }
  private int maxInboundMessageSize;
  }
  public void setDecompressor(Decompressor decompressor) {
        }
      // it's okay to mark even if mark isn't supported, as reset won't work

            inflatedIndex += n;
  }
        } else {
    unprocessed = null;

    requiredLength = HEADER_LENGTH;
          default:
  /**
     * Called when the given number of bytes has been read from the input source of the deframer.
      }
  }
  }
      in.reset();

import java.io.FilterInputStream;
  }
          } catch (DataFormatException e) {
import java.util.zip.DataFormatException;
    }
  private Decompressor decompressor;
  }
    statsTraceCtx.inboundMessage(currentMessageSeqNo);
            throw new RuntimeException(e);
      }
        hasPartialMessage = hasPartialMessage || fullStreamDecompressor.hasPartialData();
    this.maxInboundMessageSize = maxMessageSize;

 * Copyright 2014 The gRPC Authors


    private long mark = -1;
            int n = fullStreamDecompressor.inflateBytes(inflatedBuffer, inflatedIndex, bytesToRead);
    void deframerClosed(boolean hasPartialMessage);
   */
    inDelivery = true;
          case HEADER:
     */
    } else {

 * Deframer for GRPC frames.
      }
      InputStream unlimitedStream =
  private CompositeReadableBuffer nextFrame;
    } finally {
  }
        statsTraceCtx.inboundUncompressedSize(count - maxCount);
     *
            processBody();
 *
    @Nullable
        switch (state) {
    private final int maxMessageSize;
      return result;
    }
            int bytesToRead = Math.min(missingBytes, inflatedBuffer.length - inflatedIndex);
      StatsTraceContext statsTraceCtx,
      if (count > maxMessageSize) {
            // Read the body and deliver the message.
     * @param producer single message producer wrapping the message.
  private int inboundBodyWireSize;
      if (fullStreamDecompressor != null) {
            // Since we've delivered a message, decrement the number of pending
    if (fullStreamDecompressor != null) {
          String.format(Locale.US, "gRPC message exceeds maximum size %d: %d",
            if (n == 0) {
    boolean hasPartialMessage = nextFrame != null && nextFrame.readableBytes() > 0;
 */
    // because the uncompressed bytes are provided through an InputStream whose total size is
      if (nextFrame != null) {
    checkNotNull(data, "data");

  public void deframe(ReadableBuffer data) {

    // Update the required length to include the length of the frame.
      in.mark(readlimit);
      }
            }
    /**
   * Create a deframer.
      throw new RuntimeException(e);

      // Process the uncompressed bytes.

 */
      message = null;
      // Read until the buffer contains all the required bytes.
      }
   * An {@link InputStream} that enforces the {@link #maxMessageSize} limit for compressed frames.
import io.grpc.Codec;
    /**
      if (mark == -1) {
/*
@NotThreadSafe
    private void verifySize() {
      this.statsTraceCtx = statsTraceCtx;
        count++;
  /**
  }
 * made in the deframing thread.
        }
    // There is no reliable way to get the uncompressed size per message when it's compressed,
      if (closeWhenComplete && isStalled()) {
  private boolean compressedFlag;
  private State state = State.HEADER;
  }
import java.io.InputStream;
package io.grpc.internal;

    @Override
    } finally {
  void stopDelivery() {
        count += result;
      int maxMessageSize,
  /** Returns true if this deframer has already been closed or scheduled to close. */
            statsTraceCtx.inboundWireSize(deflatedBytesRead);
      if (!isClosedOrScheduledToClose()) {
    if ((type & RESERVED_MASK) != 0) {
        return;
      count += result;
    void bytesRead(int numBytes);
    try {
            break;
        unprocessed.close();
          "gRPC frame header malformed: reserved bits not zero")
  public MessageDeframer(
      return new SizeEnforcingInputStream(
import static com.google.common.base.Preconditions.checkArgument;

   * @return {@code true} if all of the required bytes have been read.
    } catch (IOException e) {
       * soon as the buffered input has been consumed, independent of whether the application
    return isClosed() || closeWhenComplete;

import static com.google.common.base.Preconditions.checkState;
    private long count;
          if (fullStreamDecompressor != null) {
    checkArgument(numMessages > 0, "numMessages must be > 0");
        data.close();
            if (inflatedBuffer == null || inflatedIndex == inflatedBuffer.length) {
 * Unless required by applicable law or agreed to in writing, software
 * <p>This class is not thread-safe. Unless otherwise stated, all calls to public methods should be
      count = mark;
      int result = in.read(b, off, len);
 * Licensed under the Apache License, Version 2.0 (the "License");

    this.decompressor = checkNotNull(decompressor, "Can't pass an empty decompressor");
  /**

        maxCount = count;
     * @param cause the actual failure
              maxInboundMessageSize, requiredLength))
    listener.deframerClosed(hasPartialMessage);
  static final class SizeEnforcingInputStream extends FilterInputStream {
    }
      }
    }
       * delivered, or unprocessed is empty.  If there is a partial message, it will be inside next
        }

   *
   */
    }
            break;
        if (fullStreamDecompressor != null) {
  private Listener listener;
      }
  }
  private volatile boolean stopDelivery = false;
  }
      }
  public boolean isClosed() {
  @Override
    return ReadableBuffers.openStream(nextFrame, true);
    private void reportCount() {

            .asRuntimeException();
  public void request(int numMessages) {
      reportCount();
    private InputStream message;

 *
      }

    }
      }
            statsTraceCtx.inboundWireSize(totalBytesRead);
      return;
   * @param decompressor the compression used if a compressed frame is encountered, with
    } finally {
  private static class SingleMessageProducer implements StreamListener.MessageProducer {
    public synchronized void mark(int readlimit) {
     */
            // No more data is available.
import javax.annotation.concurrent.NotThreadSafe;
      super(in);
            // With compressed streams, totalBytesRead can include gzip header and trailer metadata
  }
      }
   */
  private int currentMessageSeqNo = -1;
   */
      unprocessed = null;

  /**
   */
       * We are stalled when there are no more bytes to process. This allows delivering errors as
    void messagesAvailable(StreamListener.MessageProducer producer);
  }
  }

import io.grpc.Status;

            totalBytesRead += fullStreamDecompressor.getAndResetBytesConsumed();
    requiredLength = nextFrame.readInt();
    deliver();
            throw new AssertionError("Invalid state: " + state);
import com.google.common.annotations.VisibleForTesting;
      long result = in.skip(n);
    }
      int missingBytes;
  private CompositeReadableBuffer unprocessed = new CompositeReadableBuffer();
          }
      return unprocessed.readableBytes() == 0;
    @Override

    }

 * You may obtain a copy of the License at
    int totalBytesRead = 0;
      verifySize();
  /**
      inDelivery = false;
  private long pendingDeliveries;
  @Override
    if (decompressor == Codec.Identity.NONE) {
    // We can have reentrancy here when using a direct executor, triggered by calls to

    state = State.BODY;
  private static final int HEADER_LENGTH = 5;
    nextFrame.touch();
     * Called when a {@link #deframe(ReadableBuffer)} operation failed.
        listener.bytesRead(totalBytesRead);
  public void setMaxInboundMessageSize(int messageSize) {
      int result = in.read();
    this.transportTracer = checkNotNull(transportTracer, "transportTracer");
  private byte[] inflatedBuffer;

    transportTracer.reportMessageReceived();

        if (state == State.BODY) {
  @VisibleForTesting
    }
    }
      reportCount();
      return messageToReturn;
     */
    /**
  private InputStream getCompressedBody() {
      Listener listener,


    boolean needToCloseData = true;
    return pendingDeliveries != 0;
            .withDescription("Decompressed gRPC message exceeds maximum size " + maxMessageSize)
    if (inDelivery) {
       * be in unprocessed.
          }
import java.util.Locale;
    if (isClosed()) {
      this.message = message;
    }
   */
     * accepted.
    }
    SizeEnforcingInputStream(InputStream in, int maxMessageSize, StatsTraceContext statsTraceCtx) {
    }

      closeWhenComplete = true;
      Decompressor decompressor,

      }
          try {
   * thread. Without a subsequent call to {@link #close()}, the deframer may hang waiting for
  private boolean inDelivery = false;
      fullStreamDecompressor = null;
    @Override
  public void closeWhenComplete() {
  void setListener(Listener listener) {
   * Attempts to read the required bytes into nextFrame.
     *
    // Done with this frame, begin processing the next header.

        if (fullStreamDecompressor != null) {
    }
            return false;
          nextFrame.addBuffer(unprocessed.readBytes(toRead));
  @Override
  private void processBody() {
import javax.annotation.Nullable;
    private long maxCount;
          decompressor.decompress(ReadableBuffers.openStream(nextFrame, true));
  private boolean isClosedOrScheduledToClose() {
    }
    int type = nextFrame.readUnsignedByte();
    InputStream stream = compressedFlag ? getCompressedBody() : getUncompressedBody();

        } else {
/**
        close();
  }
          unprocessed.addBuffer(data);
  private enum State {
    statsTraceCtx.inboundUncompressedSize(nextFrame.readableBytes());
    }

public class MessageDeframer implements Closeable, Deframer {
