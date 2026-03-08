        public int read(ReadableBuffer buffer, int length, Void unused, int value) {
      ReadableBuffer next = readableBuffers.peek();
  public boolean markSupported() {
    return true;

    } else {
    readableBytes -= length;

import java.util.Deque;
      buffer.reset();
      // Perform the read operation for this buffer.
      readableBytes += buffer.readableBytes();
        if (newComposite == null) {
        rewindableBuffers.remove().close();
        }
package io.grpc.internal;
      };
 * the composite has read past the end of a given buffer, that buffer is automatically closed and
      if (!buffer.markSupported()) {
      throw new AssertionError("Failed executing read operation");
 *
  public void reset() {
      readableBuffers.add(subBuffer);
  }
    CompositeReadableBuffer newComposite = null;
 */
      return execute(op, length, dest, value);
 * limitations under the License.
  @Override
        next.mark();
    while ((buffer = rewindableBuffers.pollLast()) != null) {
  public void skipBytes(int length) {
   * A simple read operation to perform on a single {@link ReadableBuffer}.
    }
      readableBytes -= lengthToCopy;
    }
        public int read(ReadableBuffer buffer, int length, Void unused, int unused2) {
        }
      new NoThrowReadOperation<byte[]>() {
   * If the current buffer is exhausted, removes and closes it.
    }
      } else {
          buffer.readBytes(dest, length);
  }

      }

      }
   * satisfy the requested {@code length}.
    if (markHead) {
        @Override
import java.nio.InvalidMarkException;
    if (length > 0) {

  /**
  /**
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
              length == 0 ? 2 : Math.min(readableBuffers.size() + 2, 16));
      new NoThrowReadOperation<Void>() {
  private static final NoThrowReadOperation<Void> SKIP_OP =
      int currentRemain = buffer.readableBytes();
  @Override
    enqueueBuffer(buffer);
  }
        @Override
    ReadableBuffer buffer;
  }
 *     http://www.apache.org/licenses/LICENSE-2.0


  @Override
      }
  }
  @Override
  private final Deque<ReadableBuffer> readableBuffers;
    }
  }
  @Override
  public void addBuffer(ReadableBuffer buffer) {
     * aggregation over the sequence of buffers in a {@link CompositeReadableBuffer}.
    return readableBuffers.peek().getByteBuffer();
    }
        @Override
    readableBytes += compositeBuffer.readableBytes;
    while (!rewindableBuffers.isEmpty()) {
    }
    if (buffer != null) {
  }
          advanceBuffer();

  }
  }
  private interface NoThrowReadOperation<T> extends ReadOperation<T> {
      buffer.mark();
    }
 * A {@link ReadableBuffer} that is composed of 0 or more {@link ReadableBuffer}s. This provides a

        }
import java.io.OutputStream;
  public void close() {
 * Unless required by applicable law or agreed to in writing, software
      // Should never get here.

  @Override
    execute(STREAM_OP, length, dest, 0);
      return null;

    int read(ReadableBuffer buffer, int length, T dest, int value) throws IOException;

  @Override
   * Removes one buffer from the front and closes it.
    while (!readableBuffers.isEmpty()) {

        } else {
    }
    return true;
        return false;
      throw new AssertionError(e); // shouldn't happen
    }
 * Licensed under the Apache License, Version 2.0 (the "License");
    readableBuffers = new ArrayDeque<>();
     * {@code value} is the return value from the prior buffer, or the "initial" value passed
  public CompositeReadableBuffer(int initialCapacity) {
   * All state management for the buffers is done by
    } while (length > 0);
 *
      readableBuffers.remove().close();
    executeNoThrow(SKIP_OP, length, null, 0);
      return;
   */
  }
    }
    }
      if (!buffer.byteBufferSupported()) {
   */
          return buffer.readUnsignedByte();
      ReadableBuffer buffer = readableBuffers.peek();
          buffer.readBytes(dest, offset, length);
    if (rewindableBuffers != null) {
      advanceBuffer();
        }
    }
    }
/*
        }
      };
      buffer.reset();
      } else {
    compositeBuffer.readableBytes = 0;
    return executeNoThrow(UBYTE_OP, 1, null, 0);
      throw new InvalidMarkException();
      int lengthToCopy = Math.min(length, buffer.readableBytes());
  public ReadableBuffer readBytes(int length) {

    compositeBuffer.close();
  @Nullable
 * removed from the composite.
            throws IOException {
  private static final ReadOperation<OutputStream> STREAM_OP =
    }
          readBuffer = readableBuffers.poll();
  @Override
        newBuffer = readBuffer;
      rewindableBuffers.remove().close();
    try {
    if (!marked) {
   * expected that this {@code CompositeBuffer} has complete ownership. Any attempt to modify the
}
    for (ReadableBuffer buffer : readableBuffers) {
     * This method can also be used to simultaneously perform operation-specific int-valued
   * Adds a new {@link ReadableBuffer} at the end of the buffer list. After a buffer is added, it is
import javax.annotation.Nullable;
  private interface ReadOperation<T> {

    checkReadable(length);
      ReadableBuffer subBuffer = compositeBuffer.readableBuffers.remove();
  private void enqueueBuffer(ReadableBuffer buffer) {
    marked = true;
    if (readableBuffers.isEmpty()) {
    @Override
      return ReadableBuffers.empty();
  private static final NoThrowReadOperation<Void> UBYTE_OP =
    if (!readableBuffers.isEmpty()) {

      ReadableBuffer readBuffer;
    ReadableBuffer newBuffer = null;
    executeNoThrow(BYTE_ARRAY_OP, length, dest, destOffset);
          newBuffer = newComposite;
 *

  private <T> int executeNoThrow(NoThrowReadOperation<T> op, int length, T dest, int value) {

          buffer.skipBytes(length);
  /**
      readableBuffers.remove().close();
    if (marked) {
    ReadableBuffer buffer = readableBuffers.peek();

          newComposite.addBuffer(newBuffer);
/**
  }
        if (marked) {

  /**
    if (length <= 0) {
  private int readableBytes;

  public ByteBuffer getByteBuffer() {
      readableBytes += (buffer.readableBytes() - currentRemain);
  private Deque<ReadableBuffer> rewindableBuffers;
 * You may obtain a copy of the License at
  public void mark() {
import java.util.ArrayDeque;
      int readable = buffer.readableBytes();
 * See the License for the specific language governing permissions and
    }
  }
      ReadableBuffer buffer = readableBuffers.peek();

  public CompositeReadableBuffer() {
  private boolean marked;
  }
     * returned by the operation called on the last buffer.

  public int readableBytes() {
  }
          readBuffer = buffer.readBytes(readable);
   * {@link CompositeReadableBuffer#execute(ReadOperation, int, Object, int)}.

  private void advanceBuffer() {
        readBuffer = buffer.readBytes(length);
    return newBuffer;
  public void readBytes(byte[] dest, int destOffset, int length) {
      advanceBufferIfNecessary();
          return 0;
 * you may not use this file except in compliance with the License.
  }
        length -= readable;
        newComposite.addBuffer(readBuffer);
          return 0;
      if (readable > length) {
 * distributed under the License is distributed on an "AS IS" BASIS,
      if (newBuffer == null) {
    while (!compositeBuffer.readableBuffers.isEmpty()) {
   */

    }
  }
    for (ReadableBuffer buffer : readableBuffers) {
      if (next != null) {
    boolean markHead = marked && readableBuffers.isEmpty();
        return false;
    return readableBytes;
    }
      }
      new NoThrowReadOperation<Void>() {

     */
   */

      rewindableBuffers = new ArrayDeque<>(Math.min(readableBuffers.size(), 16));

 * facade that allows multiple buffers to be treated as one.
 *
    }

    return value;
    }
  @Override
    } catch (IOException e) {

public class CompositeReadableBuffer extends AbstractReadableBuffer {
    /**
  /**
      readableBuffers.peek().mark();
  private static final NoThrowReadOperation<byte[]> BYTE_ARRAY_OP =
  }
  }
    if (!(buffer instanceof CompositeReadableBuffer)) {
      rewindableBuffers.add(readableBuffers.remove());
      }

    }
      readableBuffers.add(buffer);
  @Override
    for (; length > 0 && !readableBuffers.isEmpty(); advanceBufferIfNecessary()) {
      value = op.read(buffer, lengthToCopy, dest, value);
   * Executes the given {@link ReadOperation} against the {@link ReadableBuffer}s required to
        public int read(ReadableBuffer buffer, int length, OutputStream dest, int unused)
  }
    CompositeReadableBuffer compositeBuffer = (CompositeReadableBuffer) buffer;
        public int read(ReadableBuffer buffer, int length, byte[] dest, int offset) {
  }
          newComposite = new CompositeReadableBuffer(
  @Override
      while (!rewindableBuffers.isEmpty()) {
    readableBuffers = new ArrayDeque<>(initialCapacity);
          return offset + length;
  public boolean byteBufferSupported() {
   */
import java.nio.ByteBuffer;
        }
      length -= lengthToCopy;
   * buffer (i.e. modifying the readable bytes) may result in corruption of the internal state of
   * this {@code CompositeBuffer}.
    int read(ReadableBuffer buffer, int length, T dest, int value);
      };
    checkReadable(length);

      readableBuffers.addFirst(buffer);
 * Copyright 2014 The gRPC Authors
        length = 0;
        @Override
    }

      }
 * <p>When a buffer is added to a composite, its life cycle is controlled by the composite. Once
  }
     * to {@code execute()} in the case of the first buffer. {@code execute()} returns the value

  private <T> int execute(ReadOperation<T> op, int length, T dest, int value) throws IOException {

  public int readUnsignedByte() {
      };
  public void readBytes(OutputStream dest, int length) throws IOException {

    if (rewindableBuffers == null) {
  private void advanceBufferIfNecessary() {
    do {
    if (buffer.readableBytes() == 0) {
  }
    ReadableBuffer buffer = readableBuffers.peek();
    if ((buffer = readableBuffers.peek()) != null) {
 */
import java.io.IOException;
      new ReadOperation<OutputStream>() {

  @Override

      readableBytes += buffer.readableBytes();
