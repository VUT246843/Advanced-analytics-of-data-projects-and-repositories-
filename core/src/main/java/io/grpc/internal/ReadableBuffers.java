      ((Buffer) bytes).position(bytes.position() + length);

      checkReadable(1);
    public boolean markSupported() {
  /**
        ((Buffer) bytes).position(bytes.position() + length);
  /**

          "offset + length exceeds array boundary");
      buffer.reset();
   */
    }
    public void mark() {
        // The buffer doesn't support array(). Copy the data to an intermediate buffer.
    @Override
   * A {@link ReadableBuffer} that is backed by a {@link ByteBuffer}.
      return buffer.markSupported();

  /**
  }
      return bytes.array();
  /**
    @Override


    }
    public long skip(long n) throws IOException {

   * Reads the entire {@link ReadableBuffer} to a new {@link String} with the given charset.
    public boolean markSupported() {
   *


  public static ReadableBuffer wrap(byte[] bytes, int offset, int length) {
    int length = buffer.readableBytes();
      bytes.reset();
    public boolean hasArray() {
      bytes.get(dest, destOffset, length);
      offset = mark;
  }
      buffer.close();
  }
    }
 * Licensed under the Apache License, Version 2.0 (the "License");
   * Reads the entire {@link ReadableBuffer} to a new {@link String} using UTF-8 decoding.
  public static byte[] readArray(ReadableBuffer buffer) {
        throw new InvalidMarkException();
      ((Buffer) bytes).position(bytes.position() + length);
      return bytes[offset++] & 0xFF;
      if (hasArray()) {
   */
    }
      return bytes.remaining();
    @Override
   * A {@link ReadableBuffer} that is backed by a byte array.
 * You may obtain a copy of the License at
import java.io.InputStream;
      return end - offset;

    public void reset() {
      return true;
      return bytes;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * Creates a new {@link InputStream} backed by the given buffer. Any read taken on the stream will
   *
      this.bytes = Preconditions.checkNotNull(bytes, "bytes");
    public int read() {
    }

    public BufferInputStream(ReadableBuffer buffer) {
    }
    }
      return buffer.byteBufferSupported();
/*
    public void skipBytes(int length) {
      return true;
  /**
      ReadableBuffer detachedBuffer = buffer;
    }
 * distributed under the License is distributed on an "AS IS" BASIS,
   */
 */
  /**
    @Override
    }
    public byte[] array() {
    public int available() throws IOException {
    @Override
    byte[] bytes = new byte[length];
    @Override
      return buffer.readUnsignedByte();
        return -1;
      buffer.mark();
      offset += length;
      checkReadable(1);
      int originalOffset = offset;


    }
    int offset;

  public static InputStream openStream(ReadableBuffer buffer, boolean owner) {
        return -1;
   */
        // Ignore.
   * Creates a new {@link ReadableBuffer} that is backed by the given {@link ByteBuffer}. Calls to

      Preconditions.checkArgument(length >= 0, "length must be >= 0");
  public static ReadableBuffer empty() {
      return length;
  public static ReadableBuffer ignoreClose(ReadableBuffer buffer) {
    }
 *
  public static String readAsString(ReadableBuffer buffer, Charset charset) {
      checkReadable(length);
 * limitations under the License.

 *

      bytes.mark();
   * @return a wrapper around {@code buffer} that ignores calls to {@link ReadableBuffer#close}.
import io.grpc.HasByteBuffer;
    @Override
        bytes.get(array);
    public int readUnsignedByte() {
    return EMPTY_BUFFER;
   * Creates a new {@link ReadableBuffer} that is backed by the given byte array.
   * Shortcut for {@code wrap(bytes, 0, bytes.length}.
    private ReadableBuffer buffer;
  private ReadableBuffers() {}
    }


  /**
      }
    public void reset() throws IOException {
      length = Math.min(buffer.readableBytes(), length);
    @Override
    return new BufferInputStream(owner ? buffer : ignoreClose(buffer));
   * automatically increment the read position of this buffer. Closing the stream, however, does not
    public ByteReadableBufferWrapper readBytes(int length) {
    public byte[] array() {
  private static final ReadableBuffer EMPTY_BUFFER = new ByteArrayWrapper(new byte[0]);
 *
  public static ReadableBuffer wrap(ByteBuffer bytes) {
      offset += length;
    @Override
      ByteBuffer buffer = bytes.duplicate();

import io.grpc.KnownLength;
    @Override
 *     http://www.apache.org/licenses/LICENSE-2.0

    @Override
        // EOF.
  }


    @Override
    @Override
      return new ByteReadableBufferWrapper(buffer);
 * Unless required by applicable law or agreed to in writing, software
    @Override
      return buffer.readableBytes();
      checkReadable(length);
   * @param buffer the buffer backing the new {@link InputStream}.
      Preconditions.checkArgument(offset + length <= bytes.length,
    return new ForwardingReadableBuffer(buffer) {
      offset += length;
    }

    }
    public void readBytes(OutputStream dest, int length) throws IOException {
   */
  /**
    ByteReadableBufferWrapper(ByteBuffer bytes) {
   */
    return readAsString(buffer, UTF_8);
    }
    @Override

      return true;
   */
    @Override
    public boolean byteBufferSupported() {

      public void close() {
      return new ByteArrayWrapper(bytes, originalOffset, length);

    public boolean markSupported() {
    @Override
  }
  }
    final int end;
      return length;
   */
   * @param buffer the buffer to be decorated.
      return bytes.slice();
    }
    public int readableBytes() {
      return bytes.arrayOffset() + bytes.position();
      this.buffer = Preconditions.checkNotNull(buffer, "buffer");
package io.grpc.internal;
   */
    public InputStream detach() {
    @Override

      checkReadable(length);
    }
    }
   * @param owner if {@code true}, the returned stream will close the buffer when closed.
  }
   * An {@link InputStream} that is backed by a {@link ReadableBuffer}.
  }
    ByteArrayWrapper(byte[] bytes, int offset, int length) {
      this(bytes, 0, bytes.length);
   * @param length the length of the buffer from the {@code offset} index.
  /**
import static java.nio.charset.StandardCharsets.UTF_8;
  /**

      if (mark == -1) {

    public void close() throws IOException {
      buffer.skipBytes(length);
      buffer = buffer.readBytes(0);
    @Override
    Preconditions.checkNotNull(charset, "charset");
 * Copyright 2014 The gRPC Authors
      checkReadable(length);
    }
import java.io.IOException;
   * will contain no readable bytes.
        // EOF.
    }

    }
    return new ByteArrayWrapper(bytes, 0, bytes.length);
    @Override

    };
    @Override

   */
public final class ReadableBuffers {
      checkReadable(length);
   * read from the buffer will increment the position of the {@link ByteBuffer}.
    }
    final byte[] bytes;
      }
import java.nio.ByteBuffer;
    public void readBytes(byte[] dest, int destOffset, int length) {
    }
    @Override
    byte[] bytes = readArray(buffer);
    return new String(bytes, charset);
    }
    public int read(byte[] dest, int destOffset, int length) throws IOException {
  public static String readAsStringUtf8(ReadableBuffer buffer) {
    }
   * @param bytes the byte array being wrapped.
/**

    @Override

      } else {
}
 * See the License for the specific language governing permissions and
    }
    public void mark(int readlimit) {
  public static ReadableBuffer wrap(byte[] bytes) {
    @Override
  private static class ByteArrayWrapper extends AbstractReadableBuffer {
    public void skipBytes(int length) {
    @Override
    public ByteBuffer getByteBuffer() {


    public boolean hasArray() {
import java.io.OutputStream;
    public boolean byteBufferSupported() {
      Preconditions.checkArgument(offset >= 0, "offset must be >= 0");
    public int arrayOffset() {
    @Override
   * @param offset the starting offset for the buffer within the byte array.
    }
    }
    }
    @Override
    }
    }

    public ByteBuffer getByteBuffer() {

  }

      checkReadable(length);
    int mark = -1;
    }
    @Override
      }
 */
   * Reads an entire {@link ReadableBuffer} to a new array. After calling this method, the buffer
    public void readBytes(OutputStream dest, int length) throws IOException {
import java.nio.charset.Charset;
  }
    @Nullable
  /**
    }
   * Returns an empty {@link ReadableBuffer} instance.
    @Override
  /**
    }

      return bytes.hasArray();
      dest.write(bytes, offset, length);
      if (buffer.readableBytes() == 0) {
    }
    }
      ((Buffer) buffer).limit(bytes.position() + length);
 * you may not use this file except in compliance with the License.


      return offset;
    }

    return new ByteArrayWrapper(bytes, offset, length);
      return new BufferInputStream(detachedBuffer);
      int length = (int) Math.min(buffer.readableBytes(), n);
import javax.annotation.Nullable;
    @Override
    ByteArrayWrapper(byte[] bytes) {
    final ByteBuffer bytes;
   * affect the original buffer.
      this.offset = offset;
      offset += length;
   */
      this.bytes = Preconditions.checkNotNull(bytes, "bytes");
      return buffer.getByteBuffer();
  private static class ByteReadableBufferWrapper extends AbstractReadableBuffer {
      implements KnownLength, HasByteBuffer, Detachable {

    Preconditions.checkNotNull(buffer, "buffer");
  }
      detachedBuffer.touch();
    @Override
    @Override
    public int readableBytes() {

        dest.write(array);
   * Decorates the given {@link ReadableBuffer} to ignore calls to {@link ReadableBuffer#close}.
      return bytes.get() & 0xFF;
      checkReadable(length);

        byte[] array = new byte[length];
    }
      buffer.readBytes(dest, destOffset, length);

   */
    @Override
      if (buffer.readableBytes() == 0) {
    buffer.readBytes(bytes, 0, length);
import com.google.common.base.Preconditions;
    }
    }
    @Override
    return bytes;


    public ByteArrayWrapper readBytes(int length) {

      }
    public void reset() {
import java.nio.Buffer;


      @Override
      this.end = offset + length;
  private static final class BufferInputStream extends InputStream
    public int arrayOffset() {
   *
    @Override
      mark = offset;
 * Utility methods for creating {@link ReadableBuffer} instances.
    }
  }
    public int readUnsignedByte() {

    public void mark() {
    public void readBytes(byte[] dest, int destIndex, int length) {
import io.grpc.Detachable;
        dest.write(array(), arrayOffset(), length);
      System.arraycopy(bytes, offset, dest, destIndex, length);
      return true;


      }

    @Override
    @Override



import java.nio.InvalidMarkException;
    return new ByteReadableBufferWrapper(bytes);
