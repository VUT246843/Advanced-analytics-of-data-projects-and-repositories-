  @Test
    assertEquals(0, composite.readableBytes());
    int remaining = composite.readableBytes();
    when(buffer3.byteBufferSupported()).thenReturn(false);
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
    assertEquals(remaining, composite.readableBytes());
    }
import org.junit.runner.RunWith;
    int b = composite.readUnsignedByte();
    composite.addBuffer(buffer1);
    when(buffer2.byteBufferSupported()).thenReturn(true);
    assertEquals(EXPECTED_VALUE.length(), composite.readableBytes());
    composite.addBuffer(buffer2);

    composite.mark();
    for (int startIndex = 0, endIndex = 0; startIndex < value.length(); startIndex = endIndex) {
    int remaining = EXPECTED_VALUE.length();
  }

  @Test
    ReadableBuffer buffer = mock(ReadableBuffer.class);
    assertFalse(composite.byteBufferSupported());

    composite.skipBytes(5);
    composite.readBytes(bos, 1);
    assertEquals(0, composite.readableBytes());
    composite = new CompositeReadableBuffer();
    }
  }
 */
    when(buffer2.markSupported()).thenReturn(true);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

  public void getByteBufferDelegatesToComponents() {
  }
    ByteArrayOutputStream first = new ByteArrayOutputStream();
    byte[] first = new byte[EXPECTED_VALUE.length()];
    ReadableBuffer buffer1 = mock(ReadableBuffer.class);
import static org.junit.Assert.fail;
  @Test
  }
  public void markSupportedOnlyAllComponentsSupportMark() {
    composite = new CompositeReadableBuffer();
import org.junit.After;
  }
    for (int ix = 0; ix < EXPECTED_VALUE.length(); ++ix) {
    composite.readBytes(second, 0, EXPECTED_VALUE.length());
  public void setup() {
  public void canUseByteBufferOnlyAllComponentsSupportUsingByteBuffer() {
      fail();
  @Test
    composite.mark();
import static org.mockito.Mockito.verify;
    composite.reset();
    composite = new CompositeReadableBuffer();

  @Test
    assertTrue(composite.markSupported());
  public void markAndResetWithReadReadableBufferShouldSucceed() {
    composite.skipBytes(1);
    writeIndex += remaining;
package io.grpc.internal;
    assertEquals(EXPECTED_VALUE, new String(bos.toByteArray(), UTF_8));
    ReadableBuffer second = composite.readBytes(1);

  }

    composite.addBuffer(ReadableBuffers.wrap(EXPECTED_VALUE.getBytes(UTF_8)));
 * Licensed under the Apache License, Version 2.0 (the "License");
    composite.close();
    ReadableBuffer buffer2 = mock(ReadableBuffer.class);
  @After

    assertEquals(EXPECTED_VALUE, new String(bytes, UTF_8));
    byte[] in = {1};

    assertEquals(EXPECTED_VALUE.length() - writeIndex, composite.readableBytes());
  public void readUnsignedByteShouldSucceed() {
    } catch (InvalidMarkException expected) {
 * you may not use this file except in compliance with the License.
    when(buffer1.markSupported()).thenReturn(true);

    }
  public void readStreamShouldSucceed() throws IOException {
    composite.skipBytes(1);
    assertEquals(1, composite.readUnsignedByte());
    composite.addBuffer(buffer2);

  }
    assertEquals(remaining, composite.readableBytes());

    assertEquals(0, composite.readableBytes());

    ReadableBuffer buffer2 = mock(ReadableBuffer.class);
    composite.close();
    composite.readBytes(first, 0, EXPECTED_VALUE.length());
    composite.mark();
    splitAndAdd(EXPECTED_VALUE);
  @Test
  public void closeShouldCloseBuffers() {
 *
  public void resetUnmarkedShouldThrow() {
    ReadableBuffer first = composite.readBytes(1);
    when(buffer3.markSupported()).thenReturn(false);

    verify(buffer).getByteBuffer();

    when(buffer1.byteBufferSupported()).thenReturn(true);
  @Test
    composite.getByteBuffer();
    splitAndAdd(EXPECTED_VALUE);
public class CompositeReadableBufferTest {
      assertEquals(EXPECTED_VALUE.charAt(ix), (char) c);
    assertEquals(remaining, composite.readableBytes());
    int remaining = composite.readableBytes();
  @Test
 */
    composite.addBuffer(buffer1);
  @Test



    assertEquals(EXPECTED_VALUE.length(), composite.readableBytes());
import org.junit.runners.JUnit4;
import static org.mockito.Mockito.when;
    assertTrue(composite.markSupported());
    composite.addBuffer(buffer3);
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
  }
  @Test
  @Test
    assertEquals(first.readUnsignedByte(), second.readUnsignedByte());
  }
    byte[] second = new byte[EXPECTED_VALUE.length()];
    ReadableBuffer buffer3 = mock(ReadableBuffer.class);
    assertEquals(remaining, composite.readableBytes());
    assertArrayEquals(first.toByteArray(), second.toByteArray());
    composite.readBytes(EXPECTED_VALUE.length() / 2);
import org.junit.Test;
  @Before
    composite.readBytes(bytes, writeIndex, 1);
  public void skipBytesShouldSucceed() {
    composite.readBytes(bos, remaining);

    assertEquals(remaining, composite.readableBytes());
    ReadableBuffer buffer1 = mock(ReadableBuffer.class);
 * Copyright 2014 The gRPC Authors
      String part = value.substring(startIndex, endIndex);
    assertEquals(0, composite.readableBytes());
  }
    composite.reset();
  }
  public void markAgainShouldOverwritePreviousMark() {
  public void singleBufferShouldSucceed() {
  }
    remaining--;
    composite.readBytes(second, EXPECTED_VALUE.length() / 2);
  public void markAndResetWithReadUnsignedByteShouldSucceed() {
 * You may obtain a copy of the License at
      composite.addBuffer(ReadableBuffers.wrap(part.getBytes(UTF_8)));
@RunWith(JUnit4.class)
import java.nio.InvalidMarkException;
    composite.mark();
    composite.addBuffer(buffer);
    assertEquals(bytes.length, writeIndex);
  }
import java.io.ByteArrayOutputStream;
    composite.skipBytes(remaining);
    try {
    assertEquals(EXPECTED_VALUE.length() - writeIndex, composite.readableBytes());
  }
  public void teardown() {
    composite.addBuffer(ReadableBuffers.wrap(new byte[0]));
  @Test
 * Tests for {@link CompositeReadableBuffer}.


 *
      composite.reset();
    ByteArrayOutputStream second = new ByteArrayOutputStream();
    composite.reset();
    assertEquals(remaining, composite.readableBytes());
  @Test

  private CompositeReadableBuffer composite;
    assertTrue(composite.byteBufferSupported());
    remaining -= 5;

    ByteArrayOutputStream bos = new ByteArrayOutputStream();
  public void markAndResetWithReadByteArrayShouldSucceed() {
    composite.skipBytes(EXPECTED_VALUE.length() / 2);
    composite.readBytes(bytes, writeIndex, 5);
}

    assertEquals(value.length(), composite.readableBytes());
    remaining -= 5;
    verify(mock1).close();
    ReadableBuffer buffer3 = mock(ReadableBuffer.class);
 * Unless required by applicable law or agreed to in writing, software
    composite.addBuffer(ReadableBuffers.wrap(in));
/*
    assertEquals(0, composite.readableBytes());
    composite.readBytes(bytes, writeIndex, remaining);
  @Test
import org.junit.Before;
    composite = new CompositeReadableBuffer();
    assertEquals(0, composite.readableBytes());
    composite.mark();
    composite.skipBytes(EXPECTED_VALUE.length() / 2);

    composite.mark();
    assertFalse(composite.markSupported());
    ReadableBuffer mock1 = mock(ReadableBuffer.class);
    composite.readUnsignedByte();
    composite.reset();
  public void markAndResetWithSkipBytesShouldSucceed() {

  }
import static org.junit.Assert.assertArrayEquals;

import static org.junit.Assert.assertFalse;
    composite = new CompositeReadableBuffer();
 *
  }
  @Test

/**

  }

import static java.nio.charset.StandardCharsets.UTF_8;
 * See the License for the specific language governing permissions and
  }
    assertEquals(EXPECTED_VALUE.length(), composite.readableBytes());
      endIndex = Math.min(value.length(), startIndex + partLength);
    composite.reset();

    composite.addBuffer(buffer3);
  private static final String EXPECTED_VALUE = "hello world";
    composite.reset();
  @Test
  public void readByteArrayShouldSucceed() {
import static org.mockito.Mockito.mock;
      int c = composite.readUnsignedByte();
    writeIndex++;
  public void bufferAddedAfterMarkedShouldBeIncluded() {
    assertEquals(EXPECTED_VALUE.length() - 1, composite.readableBytes());
    composite.skipBytes(EXPECTED_VALUE.length() / 2);
    remaining--;
  }
    composite = new CompositeReadableBuffer();
 * limitations under the License.
  private void splitAndAdd(String value) {
    composite.addBuffer(mock2);
    composite = new CompositeReadableBuffer();
    assertTrue(composite.byteBufferSupported());
    writeIndex += 5;
    composite.mark();
    int remaining = EXPECTED_VALUE.length();
  @Test
    int writeIndex = 0;
    composite = new CompositeReadableBuffer();

  public void markAndResetWithReadStreamShouldSucceed() throws IOException {
    int partLength = Math.max(1, value.length() / 4);

import static org.junit.Assert.assertTrue;
    assertEquals(EXPECTED_VALUE.length(), composite.readableBytes());
import static org.junit.Assert.assertEquals;
    composite.readBytes(first, EXPECTED_VALUE.length() / 2);
import java.io.IOException;

    assertArrayEquals(first, second);
    composite.addBuffer(mock1);
    composite.mark();
    byte[] bytes = new byte[composite.readableBytes()];
    composite.reset();
  @Test
    verify(mock2).close();
    assertEquals(EXPECTED_VALUE.length(), composite.readableBytes());
    ReadableBuffer mock2 = mock(ReadableBuffer.class);

    assertEquals(EXPECTED_VALUE, ReadableBuffers.readAsStringUtf8(composite));
    composite.readBytes(bos, 5);
    assertEquals(b, composite.readUnsignedByte());

  public void readUnsignedByteShouldSkipZeroLengthBuffer() {
    int remaining = composite.readableBytes();
