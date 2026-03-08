    ReadableBuffer buffer = mock(ReadableBuffer.class);
  public void bufferInputStream_read_writesPartially() throws Exception {
    InputStream inputStream = ReadableBuffers.openStream(buffer, true);
  public void bufferInputStream_skipAfterDetached() throws IOException {
  }
    assertEquals("hello", ReadableBuffers.readAsString(buffer, UTF_8));
  @Test

  @Test
  @Test
    ReadableBuffer buffer = ReadableBuffers.wrap(MSG_BYTES);
    ReadableBuffer buffer = ReadableBuffers.wrap(MSG_BYTES);
 *
    ReadableBuffer buffer = mock(ReadableBuffer.class);
    stream.close();
  public void readAsString_checksNotNull() {
    assertEquals(5, inputStream.available());
  }
    InputStream stream = ReadableBuffers.openStream(buffer, false);
    InputStream inputStream = ReadableBuffers.openStream(buffer, true);
  }
 */
  @Test
 */
  public void bufferInputStream_getByteBufferDelegatesToBuffer() {

    InputStream inputStream = ReadableBuffers.openStream(buffer, true);
  public void bufferInputStream_readUnsignedByteAfterDetached() throws IOException {

  public void readArray_checksNotNull() {
import org.junit.runners.JUnit4;
    ReadableBuffer buffer = ReadableBuffers.wrap(MSG_BYTES);
  }
    byte[] first = new byte[5];
 *
    assertEquals(5, inputStream.available());
  public void bufferInputStream_partialReadAfterDetached() throws IOException {
    assertEquals(0, inputStream.available());
    assertEquals((int) 'e', detachedStream.read());

  @Test
    InputStream detachedStream = ((Detachable) inputStream).detach();
import org.junit.Test;
  public void empty_returnsEmptyBuffer() {
    ReadableBuffer buffer = ReadableBuffers.wrap(MSG_BYTES);
  }
public class ReadableBuffersTest {
    while (inputStream.available() != 0) {
    InputStream inputStream = ReadableBuffers.openStream(buffer, true);
import static org.mockito.Mockito.verify;
    inputStream.read(first);
import static org.junit.Assert.assertArrayEquals;
  @Test
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
/*
    assertEquals(0, detachedStream.available());
    InputStream detachedStream = ((Detachable) inputStream).detach();

    detachedStream.close();

  }
    ReadableBuffer buffer = ReadableBuffers.wrap(MSG_BYTES);
import java.nio.InvalidMarkException;
import static org.junit.Assert.assertTrue;
    byte[] newDest = new byte[2];
    InputStream inputStream = ReadableBuffers.openStream(buffer, true);
  public void bufferInputStream_read_returnsUnsignedByte() throws Exception {
    assertEquals(-1, inputStream.read());
 * you may not use this file except in compliance with the License.
    detachedStream.reset();
  @Test

    ReadableBuffer buffer = ReadableBuffers.wrap(MSG_BYTES);
  public void bufferInputStream_markAndReset() throws IOException {
  public void bufferInputStream_availableAfterDetached_returnsZeroByte() throws IOException {
  }
package io.grpc.internal;
    InputStream inputStream = ReadableBuffers.openStream(buffer, true);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    byte[] second = new byte[5];
  public void openStream_ignoresClose() throws Exception {
    ReadableBuffer buffer = ReadableBuffers.wrap(MSG_BYTES);
    InputStream detachedStream = ((Detachable) inputStream).detach();

    byte[] dest = new byte[3];
 * Copyright 2018 The gRPC Authors

    InputStream inputStream = ReadableBuffers.openStream(buffer, true);
  }
    assertEquals(3, detachedStream.available());
import static org.mockito.Mockito.mock;
/**
  @Test(expected = NullPointerException.class)
  }

    assertThrows(InvalidMarkException.class, () -> inputStream.reset());
    InputStream inputStream = ReadableBuffers.openStream(buffer, true);
  @Test
import static org.junit.Assert.assertEquals;
  public void bufferInputStream_available_returnsReadableBytes() throws Exception {
    assertEquals(0, inputStream.skip(2));
    assertEquals(3, inputStream.skip(3));

  }
  }
    assertEquals(2, detachedStream.skip(2));
      inputStream.read();
  @Test
    assertEquals(-1, inputStream.read(/*dest*/ new byte[1], /*destOffset*/ 0, /*length*/1));
    ReadableBuffer buffer = ReadableBuffers.wrap(MSG_BYTES);
import io.grpc.HasByteBuffer;
    assertArrayEquals(new byte[]{'h', 'e', 'l', 'l', 'o'}, ReadableBuffers.readArray(buffer));
 * See the License for the specific language governing permissions and
    ReadableBuffer buffer = ReadableBuffers.wrap(MSG_BYTES);
    inputStream.mark(3);
    verify(buffer, never()).close();

  @Test

 * Licensed under the Apache License, Version 2.0 (the "License");

    InputStream inputStream = ReadableBuffers.openStream(buffer, true);
    InputStream inputStream = ReadableBuffers.openStream(buffer, true);
    inputStream.skip(2);
    ReadableBuffers.readAsString(null, UTF_8);
    assertEquals((int) 'h', inputStream.read());
  @Test
  }
    InputStream inputStream = ReadableBuffers.openStream(buffer, true);
    verify(buffer, times(1)).close();
    when(buffer.readBytes(anyInt())).thenReturn(mock(ReadableBuffer.class));
    assertArrayEquals(first, second);
  }
  public void bufferInputStream_close_closesBuffer() throws Exception {
  }

    ((Detachable) inputStream).detach();
 * See also: {@link ReadableBuffersArrayTest}, {@link ReadableBuffersByteBufferTest}.
    byte[] dest = new byte[3];
 * limitations under the License.
  @Test(expected = NullPointerException.class)
  }
  public void readAsStringUtf8_returnsString() {
    ReadableBuffer buffer = ReadableBuffers.wrap(MSG_BYTES);
import static org.mockito.ArgumentMatchers.anyInt;

    assertEquals(3, inputStream.read(dest, /*destOffset*/ 0, /*length*/ 3));
    }
  public void bufferInputStream_markPreservedInForkedInputStream() throws IOException {
  private static final byte[] MSG_BYTES = "hello".getBytes(UTF_8);
    ReadableBuffer buffer = mock(ReadableBuffer.class);
    inputStream.mark(2);
  }
    assertArrayEquals(new byte[]{'l', 'o'}, newDest);
    detachedStream.skip(3);
    InputStream detachedStream = ((Detachable) inputStream).detach();
import org.junit.runner.RunWith;
  }
import static org.mockito.Mockito.never;
  public void readArray_returnsBufferArray() {
    ReadableBuffer buffer = ReadableBuffers.wrap(MSG_BYTES);
    assertEquals(2, inputStream.read(dest, /*destOffset*/ 1, /*length*/ 2));
}

 *     http://www.apache.org/licenses/LICENSE-2.0
    assertArrayEquals(new byte[]{'h', 'e', 'l'}, dest);
  public void readAsString_returnsString() {
import static java.nio.charset.StandardCharsets.UTF_8;
    assertEquals(0, inputStream.available());
import static org.junit.Assert.assertThrows;
    ReadableBuffers.readArray(null);
    assertArrayEquals(new byte[]{0x00, 'h', 'e'}, dest);
    ((HasByteBuffer) inputStream).getByteBuffer();
    assertEquals((int) 'h', inputStream.read());
    ReadableBuffer buffer = ReadableBuffers.wrap(MSG_BYTES);
  @Test
import io.grpc.Detachable;
    inputStream.read(second);
    ReadableBuffer buffer = ReadableBuffers.empty();

    assertEquals(5, detachedStream.available());
  public void bufferInputStream_markDiscardedAfterDetached() throws IOException {
    inputStream.mark(5);

  public void bufferInputStream_read_writes() throws Exception {
    InputStream inputStream = ReadableBuffers.openStream(buffer, true);
@RunWith(JUnit4.class)
import static org.mockito.Mockito.times;
 * Tests for {@link ReadableBuffers}.
    ReadableBuffer buffer = ReadableBuffers.wrap(MSG_BYTES);
    verify(buffer).close();
    assertEquals(5, inputStream.read(dest, /*destOffset*/ 0, /*length*/ 5));


import java.io.IOException;

 * Unless required by applicable law or agreed to in writing, software
    assertArrayEquals(new byte[]{'h', 'e', 'l', 'l', 'o'}, dest);

 * You may obtain a copy of the License at
    byte[] dest = new byte[5];
    assertEquals(5, inputStream.available());
  public void bufferInputStream_closeAfterDetached() throws IOException {
    assertTrue(inputStream.markSupported());
  public void readAsStringUtf8_checksNotNull() {
    ReadableBuffer buffer = ReadableBuffers.wrap(MSG_BYTES);
    verify(buffer, never()).close();
    assertEquals(2, detachedStream.read(newDest, /*destOffset*/ 0, /*length*/ 2));
    assertEquals("hello", ReadableBuffers.readAsStringUtf8(buffer));
  @Test
  @Test
  @Test

    assertTrue(((HasByteBuffer) inputStream).byteBufferSupported());
    inputStream.close();
  @Test(expected = NullPointerException.class)
    InputStream inputStream = ReadableBuffers.openStream(buffer, true);
    inputStream.reset();
    InputStream detachedStream = ((Detachable) inputStream).detach();
  }

    when(buffer.byteBufferSupported()).thenReturn(true);
    InputStream inputStream = ReadableBuffers.openStream(buffer, true);
    verify(buffer).getByteBuffer();
    ReadableBuffers.readAsStringUtf8(null);
    assertEquals(-1, inputStream.read());
    InputStream detachedStream = ((Detachable) inputStream).detach();
import static org.mockito.Mockito.when;
  }
    inputStream.close();
  @Test
  @Test

  }
  @Test
import java.io.InputStream;
  @Test
    assertArrayEquals(new byte[0], buffer.array());
  }
    ReadableBuffer buffer = mock(ReadableBuffer.class);
  }
