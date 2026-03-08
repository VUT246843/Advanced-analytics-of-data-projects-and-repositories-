/**
    buffer.readBytes(stream, msg.length());
    assertEquals(msg.length() - offset, buffer.readableBytes());
    ReadableBuffer buffer = buffer();
    assertArrayEquals(new byte[] {'h', 'e'}, Arrays.copyOfRange(array, 1, 3));
    buffer.readBytes(array, 0, array.length);
    int offset = 5;
 */
package io.grpc.internal;
import static org.junit.Assert.assertArrayEquals;
 *
  @Test
    assertEquals(2, newBuffer.readableBytes());
  }
    assertEquals(msg.length(), buffer.readableBytes());
    ByteBuffer byteBuffer = buffer.getByteBuffer();
    ReadableBuffer buffer = buffer();
    buffer.readBytes(offset);
  }
    assertEquals(0, buffer.readableBytes());
import java.io.ByteArrayOutputStream;
    Assume.assumeTrue(buffer.byteBufferSupported());
  @Test

  @Test
  public void markAndResetWithReadShouldSucceed() {
 * you may not use this file except in compliance with the License.
 *

    buffer.mark();
    assertEquals(msg.length() - offset - testLen, buffer.readableBytes());
    for (int ix = 0; ix < msg.length(); ++ix) {
  public void partialReadToArrayShouldSucceed() {
 * You may obtain a copy of the License at
 * Unless required by applicable law or agreed to in writing, software
  @Test
    int offset = 5;
  }

  }
  public void readToStreamShouldSucceed() throws Exception {
      assertEquals(msg.charAt(ix), buffer.readUnsignedByte());
    ByteArrayOutputStream stream = new ByteArrayOutputStream();
 *
    StringBuilder buf = new StringBuilder();
    ReadableBuffer buffer = buffer();

    ReadableBuffer newBuffer = buffer.readBytes(2);

    int initialRemaining = byteBuffer.remaining();
  public void partialReadToReadableBufferShouldSucceed() {
    assertEquals(msg.length(), buffer.readableBytes());
      assertEquals(msg.length() - ix, buffer.readableBytes());
  @Test
 * limitations under the License.
  @Test
    buffer.readBytes(array, 1, 2);

    byteBuffer.get(new byte[byteBuffer.remaining()]);
    byte[] array1 = new byte[testLen];
  }
    assertEquals(msg.length() - 2, buffer.readableBytes());
  public void partialReadToStreamShouldSucceed() throws Exception {

    ByteArrayOutputStream stream = new ByteArrayOutputStream();
    buffer.readBytes(new byte[100], 0, 100);
    buffer.readBytes(stream, 2);
 * Licensed under the Apache License, Version 2.0 (the "License");
/*
    buffer.readBytes(new byte[offset], 0, offset);
import static java.nio.charset.StandardCharsets.UTF_8;
    assertEquals(0, buffer.readableBytes());

 *     http://www.apache.org/licenses/LICENSE-2.0
    byte[] array = new byte[msg.length()];
    ReadableBuffer second = buffer.readBytes(testLen);
    assertEquals(0, buffer.readableBytes());
    ReadableBuffer buffer = buffer();
  @Test
import org.junit.Test;
    first.readBytes(array1, 0, testLen);
  // Use a long string to ensure that any chunking/splitting works correctly.

    ByteBuffer byteBuffer = buffer.getByteBuffer();

    assertEquals(b, buffer.readUnsignedByte());
    assertEquals(msg.length() - offset, buffer.readableBytes());
  @Test
    ReadableBuffer buffer = buffer();
    ReadableBuffer buffer = buffer();
      buf.append(toRepeat);
 * distributed under the License is distributed on an "AS IS" BASIS,
    byte[] array2 = new byte[testLen];
  }
  }
    assertEquals(msg.length() - offset - 1, buffer.readableBytes());
  public void markAndResetWithReadToReadableBufferShouldSucceed() {
  protected static final String msg = repeatUntilLength("hello", 8 * 1024);
  }
  public void bufferShouldReadAllBytes() {
    ReadableBuffer first = buffer.readBytes(testLen);
    newBuffer.readBytes(array, 0, 2);



    byte[] array = new byte[msg.length()];
import java.nio.ByteBuffer;
}
import static org.junit.Assert.assertEquals;
    ReadableBuffer buffer = buffer();
  }
  @Test
    assertEquals(msg.length() - 2, buffer.readableBytes());
@RunWith(JUnit4.class)
    buffer.reset();
    assertArrayEquals(msg.getBytes(UTF_8), stream.toByteArray());
  private static String repeatUntilLength(String toRepeat, int length) {
    assertArrayEquals(array1, array2);
    assertEquals(initialRemaining, byteBuffer.remaining());
    while (buf.length() < length) {
    }
    assertEquals(msg.length() - 2, buffer.readableBytes());
    assertArrayEquals(new byte[] {'h', 'e'}, Arrays.copyOfRange(array, 0, 2));     
    buffer.mark();
 * See the License for the specific language governing permissions and
    second.readBytes(array2, 0, testLen);
import org.junit.runner.RunWith;
    }
import org.junit.runners.JUnit4;
public abstract class ReadableBufferTestBase {

 * Abstract base class for tests of {@link ReadableBuffer} subclasses.
    ReadableBuffer buffer = buffer();
  public void getByteBufferIsNotAffectedByBufferRead() {
 * Copyright 2014 The gRPC Authors
    int testLen = 100;
    return buf.toString();

    int b = buffer.readUnsignedByte();
  @Test
import org.junit.Assume;
 */

  protected abstract ReadableBuffer buffer();
  }
  }
  public void readToArrayShouldSucceed() {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    Assume.assumeTrue(buffer.byteBufferSupported());
    ReadableBuffer buffer = buffer();
    assertArrayEquals(msg.getBytes(UTF_8), array);
import java.util.Arrays;
    buffer.reset();
  public void getByteBufferDoesNotAffectBufferPosition() {
    buf.setLength(length);
    assertArrayEquals(new byte[]{'h', 'e'}, Arrays.copyOfRange(stream.toByteArray(), 0, 2));
    ReadableBuffer buffer = buffer();
    byte[] array = new byte[2];
