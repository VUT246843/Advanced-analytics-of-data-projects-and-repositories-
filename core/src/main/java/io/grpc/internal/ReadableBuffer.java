
  /**
   *

   */
import java.io.Closeable;

   * should first check {@link #byteBufferSupported}.
   * @throws UnsupportedOperationException the buffer does not support this method

  @Override
   * such a buffer, the method does nothing.
  /**
 * you may not use this file except in compliance with the License.

   * Repositions this buffer to the position at the time {@link #mark} was last called on this
   */

 *
  @Nullable

   * {@link IndexOutOfBoundsException}.
   * Gets a {@link ByteBuffer} that contains some bytes of the content next to be read, or {@code
 * read position which is incremented after each read call.
  /**
   * bytes.
  int readableBytes();
  /**
  boolean hasArray();
   * @throws UnsupportedOperationException the buffer does not support this method
  void reset();
  boolean markSupported();
   * repositions this stream at the last marked position so that subsequent reads re-read the same
  /**
   * Indicates whether or not this buffer exposes a backing array.
  /**
 * array.
   */
   * @throws IndexOutOfBoundsException if required bytes are not readable
 */
   *     small.



  byte[] array();
  void readBytes(OutputStream dest, int length) throws IOException;
   * Gets the backing array for this buffer. This is an optional method, so callers should first
  default void touch() {}
   * is implementation specific. The position of this buffer is unchanged after calling this
   * method. The returned buffer's content should not be modified, but the position, limit, and
   */
   * buffer does not affect the position, limit, and mark of this buffer. Buffers returned by this
   * @param dest the destination array to receive the bytes.
   * Gets the current number of readable bytes remaining in this buffer.
   * Note that the current callsite has access to this buffer, or do nothing. This is only useful
   *
  /**
   * method have independent position, limit and mark. This is an optional method, so callers

   * @throws IndexOutOfBoundsException if required bytes are not readable
   * read position by 4.
   * Indicates whether or not {@link #getByteBuffer} operation is supported for this buffer.
   */
   * buffer.
 * Unless required by applicable law or agreed to in writing, software
/*
   *
   *
import java.io.IOException;
  int readInt();
   */
   */
  void skipBytes(int length);
  /**
  boolean byteBufferSupported();
   */
   * @throws IndexOutOfBoundsException if required bytes are not readable
   * Gets the offset in the backing array of the current read position. This is an optional method,
/**
   */
import javax.annotation.Nullable;
   * copying. However, that means that the returned buffer may keep the (possibly much larger)
 *
 * See the License for the specific language governing permissions and
   */
package io.grpc.internal;
   * Reads {@code length} bytes from this buffer and writes them to the destination array.
  void readBytes(byte[] dest, int destOffset, int length);

 * Interface for an abstract byte buffer. Buffers are intended to be a read-only, except for the
   * check {@link #hasArray}.
   * Indicates whether or not {@link #mark} operation is supported for this buffer.
   * leaked. That can make it much easier to track down where the buffer was leaked. If this isn't
   * @throws IndexOutOfBoundsException if required bytes are not readable or {@code dest} is too
   * null} if this buffer has been exhausted. The number of bytes contained in the returned buffer
   */
   * Increments the read position by the given length.
  /**

  /**
   * Marks the current position in this buffer. A subsequent call to the {@link #reset} method
   * @throws UnsupportedOperationException the buffer does not support this method.
   * Reads the next unsigned byte from this buffer and increments the read position by 1.
   * backing memory in use even after this buffer is closed.
import java.io.OutputStream;
 * Copyright 2014 The gRPC Authors
   */
   * so callers should first check {@link #hasArray}
   * @throws IndexOutOfBoundsException if required bytes are not readable
   * Reads {@code length} bytes from this buffer and writes them to the destination stream.
  /**
  int readUnsignedByte();
   * @param length the number of bytes to be copied.
 * You may obtain a copy of the License at
  int arrayOffset();
}
 * Licensed under the Apache License, Version 2.0 (the "License");
   * @param destOffset the starting offset in the destination array.
   *

   * Reads {@code length} bytes from this buffer and returns a new Buffer containing them. Some
public interface ReadableBuffer extends Closeable {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  void close();
   * Reads a 4-byte signed integer from this buffer using big-endian byte ordering. Increments the
   * implementations may return a Buffer sharing the backing memory with this buffer to prevent

  ByteBuffer getByteBuffer();
   *
  /**
   * when the buffer has leak detection and intrumentation to record usages before the buffer was
 * <p>Buffers may optionally expose a backing array for optimization purposes, similar to what is

   * Increments the read position by {@code length}. If the required bytes are not readable, throws

  /**
  /**
   * @throws IOException thrown if any error was encountered while writing to the stream.
  /**
   *
   * mark may be changed. Operations for changing the position, limit, and mark of the returned
 *
 * distributed under the License is distributed on an "AS IS" BASIS,

 *     http://www.apache.org/licenses/LICENSE-2.0
  /**
  /**
import java.nio.ByteBuffer;
 */
   * Increments the read position by {@code length}.
   * Closes this buffer and releases any resources.
   *
   */
   */
   */
   */
   * @throws IndexOutOfBoundsException if required bytes are not readable
   * @param dest the destination stream to receive the bytes.
   * @param length the number of bytes to contain in returned Buffer.

 * limitations under the License.

   */
 *
   * @param length the number of bytes to be copied.
   *
 * done in {@link ByteBuffer}. It is not expected that callers will attempt to modify the backing
  ReadableBuffer readBytes(int length);
  void mark();
