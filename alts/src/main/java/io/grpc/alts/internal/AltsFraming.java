      }
      int dataLength = frameLength - FRAME_LENGTH_HEADER_SIZE;
   *
      // Save some space for framing, we'll fill that in later.
  static final class Producer {
      ((Buffer) buffer).position(0);
    /** Returns true if we've parsed a complete frame. */
  }
 * You may obtain a copy of the License at
     * aliases the internal buffer, that is, it shares memory with the internal buffer. No further
   *
  /**
      Preconditions.checkArgument(maxFrameSize > getFramePrefixLength() + getFrameSuffixLength());
        ((Buffer) src).position(src.position() + count);
      int frameLength = buffer.position() + getFrameSuffixLength();
  /**
   *   <li>readBytes will read from the input
  }
     * needed. To obtain a full frame this method must be called repeatedly until it returns true.
     */

      }
      copy(buffer, input);
      }

    Producer(int maxFrameSize) {
  private static final int INITIAL_BUFFER_CAPACITY = 1024 * 64;
        ((Buffer) bufferAlias).flip();
      buffer.putInt(dataLength);
   *   <li>{@code isComplete()} returns true and {@code getByteBuffer()} returns the contents of a
   * Producer producer = new Producer();

  public static final class Parser {
   * ByteBuffer outputBuffer = writeBytesToMyStream();
   */

      }
        ((Buffer) buffer).limit(frameLength);
package io.grpc.alts.internal;
   *   parser.writeBytes(outputBuffer); }
      reset();
    }
     */

    producer.readBytes(inputAlias);
     * readBytes and that the client requires writeBytes to start returning data. isComplete() is
      Preconditions.checkNotNull(input);
      if (isComplete) {
      Preconditions.checkNotNull(input);
      // Get the length of the complete frame.
   * <pre>{@code
    void flush() throws GeneralSecurityException {

    return MAX_DATA_LENGTH;
    }

 *     http://www.apache.org/licenses/LICENSE-2.0
   * <p>Sample usage:
    /** Resets the state, preparing to parse a new frame. Must be called between frames. */
  private static void copy(ByteBuffer dst, ByteBuffer src) {
        dst.put(slice);
      Preconditions.checkArgument(
      return result;
 * Unless required by applicable law or agreed to in writing, software
   *   <li>readBytes will read from the input
        return null;
   * <p>Alternatively, this class guarantees that one of the following is true:
   * early if there is no room left in dst.

}
    /**
    }
      int result = FRAME_LENGTH_HEADER_SIZE + FRAME_MESSAGE_TYPE_HEADER_SIZE;
   *
    Producer() {
     */
    public Parser() {
  private static final int FRAME_MESSAGE_TYPE_HEADER_SIZE = 4;
      // Write the data length and the message type.
        dst.put(src);
   *   <li>readBytes will read from the input
    }
     * Reads bytes from input, parsing them into a frame. Returns false if and only if more data is
   *       processed frame.
    return FRAME_LENGTH_HEADER_SIZE + FRAME_MESSAGE_TYPE_HEADER_SIZE;
   *   <li>writeBytes will write to the output

   *
      if (buffer.position() == FRAME_LENGTH_HEADER_SIZE && input.hasRemaining()) {
   * }
    /** The length of the frame prefix data, including the message length/type fields. */
      }
     * Returns a ByteBuffer containing a complete raw frame, if it's available. Should only be
   *   <li>readBytes will read from the input
          INITIAL_BUFFER_CAPACITY > getFramePrefixLength() + getFrameSuffixLength());
/** Framing and deframing methods and classes used by handshaker. */
   * ByteBuffer outputBuffer = producer.getRawFrame();
      // Read the remaining data into the internal buffer.
    }
    }
      reset();
        }
import java.nio.ByteOrder;
import com.google.common.base.Preconditions;
 *
      return isComplete;
      isComplete = true;
      if (!buffer.hasRemaining()) {
   *
  static int getFrameMessageTypeHeaderSize() {
          buffer = ByteBuffer.allocate(frameLength);
 */
        ((Buffer) buffer).flip();
 *
   *
   * }</pre>
      ((Buffer) buffer).position(getFramePrefixLength());
    Preconditions.checkNotNull(input);
   * </ul>
    return output;
  static ByteBuffer toFrame(ByteBuffer input, int dataSize) throws GeneralSecurityException {
 * See the License for the specific language governing permissions and
   *

     * Completes the current frame, signaling that no further data is available to be passed to
  }
      // Avoid an allocation if possible.
    return FRAME_LENGTH_HEADER_SIZE;
    }
   * <pre>{@code
    /** Resets the state, preparing to construct a new frame. Must be called between frames. */

  /**
import java.nio.Buffer;
      // Set the limit and move to the start.
   * while (!parser.isComplete()) {
   * <ul>
   * Copy as much as possible to dst from src. Unlike {@link ByteBuffer#put(ByteBuffer)}, this stops
    int getFrameSuffixLength() {
     * operations are permitted on this object until the caller has processed the data it needs from
      buffer = ByteBuffer.allocate(maxFrameSize);
   * <ul>
    if (dataSize > input.remaining()) {
    }
      return 0;

    /**
        int frameLength = dataLength + FRAME_LENGTH_HEADER_SIZE;
   * }</pre>
      ByteBuffer result = buffer.duplicate();
   * <pre>{@code
   *

      ((Buffer) buffer).limit(buffer.limit() + getFrameSuffixLength());
     * called when isComplete() returns true, otherwise null is returned. The returned object

 * Licensed under the Apache License, Version 2.0 (the "License");

   *   producer.writeBytes(outputBuffer);
   *
   * Producer producer = new Producer();

   *   ByteBuffer inputBuffer = readBytesFromMyStream();
    private ByteBuffer buffer;
    ((Buffer) inputAlias).limit(input.position() + dataSize);
      if (isComplete) {

   */
      return result;
   *   producer.readBytes(inputBuffer);
      copy(buffer, input);
      if (!isComplete) {
    }
      return result;
        }
     * needed. To obtain a full frame this method must be called repeatedly until it returns true.
  static int getFrameLengthHeaderSize() {
    public boolean readBytes(ByteBuffer input) throws GeneralSecurityException {
    int getFrameSuffixLength() {
        flush();
      reset();
   *
    public boolean isComplete() {
   * <p>Sample usage:
 * Copyright 2018 The gRPC Authors

    /** The length of the frame prefix data, including the message length/type fields. */
  // The size of the frame field. Must correspond to the size of int, 4 bytes.
     * called when isComplete() returns true, otherwise null is returned. The returned object
   * }</pre>
      buffer.putInt(MESSAGE_TYPE);
    return FRAME_MESSAGE_TYPE_HEADER_SIZE;
        ByteBuffer slice = src.slice();
    private void reset() {
    ByteBuffer inputAlias = input.duplicate();
public final class AltsFraming {
      ((Buffer) buffer).clear();
  private static final int FRAME_LENGTH_HEADER_SIZE = 4;
import java.security.GeneralSecurityException;
   *   parser.readBytes(inputBuffer);
      // Move the position back to 0, the frame is ready.
   * producer.flush();
      // Advance the limit to allow a crypto suffix.
   *   <li>{@code isComplete()} returns true and {@code getByteBuffer()} returns the contents of a
     * the returned byte buffer.
        ((Buffer) slice).limit(count);
  private static final int MESSAGE_TYPE = 6;
    /**
   *
   * while (!producer.isComplete()) {
   * <p>Alternatively, this class guarantees that one of the following is true:
      if (!isComplete) {
   */
          throw new IllegalArgumentException("Invalid frame length " + dataLength);
 *
    }

      }
    int getFramePrefixLength() {
   *
   *
import java.nio.ByteBuffer;
      return isComplete;
      ((Buffer) buffer).flip();
   *   parser.readBytes(inputBuffer);
      // If we have enough bytes to determine the length, read the length and ensure that our
    ((Buffer) input).position(inputAlias.position());
     * aliases the internal buffer, that is, it shares memory with the internal buffer. No further
      this(INITIAL_BUFFER_CAPACITY);
   * <p>This class guarantees that one of the following is true:
   *
  static int getFramingOverhead() {
   * Parser parser = new Parser();
      }

   *
      while (buffer.position() < FRAME_LENGTH_HEADER_SIZE && input.hasRemaining()) {
   * <p>This class guarantees that one of the following is true:
     * the returned byte buffer.
    private boolean isComplete;
      ((Buffer) buffer).clear();
      if (!buffer.hasRemaining()) {
  }
  }
   * A helper class to write a frame.

   * while (inputBuffer.hasRemaining() || outputBuffer.hasRemaining()) {
    }
  }
  }
      } else {

     * Returns a ByteBuffer containing a complete raw frame, if it's available. Should only be
   * ByteBuffer inputBuffer = readBytesFromMyStream();
/*
    }
  static int getMaxDataLength() {

    }
   * created.
   *       processed frame.
   */

  }
      return 0;
   * <ul>
   * ByteBuffer inputBuffer = readBytesFromMyStream();
    }
 * distributed under the License is distributed on an "AS IS" BASIS,
      return result;
        return null;
        int dataLength = bufferAlias.getInt();
        // Maybe resize the buffer
   * </ul>
      }
          buffer.order(ByteOrder.LITTLE_ENDIAN);

     */
    /**

    }
      // TODO: Similarly extract and check message type.
    Producer producer = new Producer();
    private boolean isComplete = false;
        int count = Math.min(dst.remaining(), src.remaining());
   * </ul>
    producer.flush();
   * <pre>{@code

     * guaranteed to return true after this call.
      // internal buffer is large enough.
      if (isComplete) {
    /**

      ByteBuffer result = buffer.duplicate();
   * <ul>

   * }
   * </ul>
    boolean readBytes(ByteBuffer input) throws GeneralSecurityException {
        return true;
   * ByteBuffer outputBuffer = writeBytesToMyStream();
      ((Buffer) buffer).limit(buffer.limit() - getFrameSuffixLength());


   * ByteBuffer outputBuffer = parser.getRawFrame();
    if (dst.hasRemaining() && src.hasRemaining()) {
  // TODO: Make this the responsibility of the caller.
  // Left package-private for testing.

    ByteBuffer output = producer.getRawFrame();
        return true;
        ByteBuffer bufferAlias = buffer.duplicate();
  private static final int MAX_DATA_LENGTH = 1024 * 1024;
   * }

    private void reset() {
        if (buffer.capacity() < frameLength) {

      if (dst.remaining() >= src.remaining()) {
   * <p>Sample usage:
        if (dataLength < FRAME_MESSAGE_TYPE_HEADER_SIZE || dataLength > MAX_DATA_LENGTH) {
        bufferAlias.order(ByteOrder.LITTLE_ENDIAN);
      int result = FRAME_LENGTH_HEADER_SIZE + FRAME_MESSAGE_TYPE_HEADER_SIZE;
   * Creates a frame of length dataSize + FRAME_HEADER_SIZE using the input bytes, if dataSize <=
        buffer.put(input.get());


   * A helper class to read a frame.
  /**
      isComplete = false;
    }
    public ByteBuffer getRawFrame() {
 * you may not use this file except in compliance with the License.
      // Read enough bytes to determine the length
   * Parser parser = new Parser();
   *   <li>writeBytes will write to the output
  private AltsFraming() {}
     */
        return;
    ByteBuffer getRawFrame() {
      }

   * input.remaining(). Otherwise, a frame of length input.remaining() + FRAME_HEADER_SIZE is
          buffer.putInt(dataLength);
     * operations are permitted on this object until the caller has processed the data it needs from
     * Reads bytes from input, parsing them into a frame. Returns false if and only if more data is


      buffer.order(ByteOrder.LITTLE_ENDIAN);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      isComplete = false;
    private ByteBuffer buffer = ByteBuffer.allocate(INITIAL_BUFFER_CAPACITY);
   *
      dataSize = input.remaining();
   *   producer.readBytes(inputBuffer);
        isComplete = true;
      }
      return isComplete;
    int getFramePrefixLength() {
 * limitations under the License.
   * }</pre>
   *   ByteBuffer inputBuffer = readBytesFromMyStream();
   * <p>Sample usage:
    }
   * while (inputBuffer.hasRemaining() || outputBuffer.hasRemaining()) {
