 * limitations under the License.
    }
 */

    buffer().write(b, 5, 5);
   * Returns a new buffer for every test case with

  public void testWritableAndReadableBytes() {
    buffer().write(new byte[1], -1, 0);
import org.junit.Test;

    }
 *
public abstract class WritableBufferTestBase {

 * distributed under the License is distributed on an "AS IS" BASIS,
    buffer().write(new byte[10], 0, 5);
  /**
    for (byte i = 0; i < b.length; i++) {

    buffer().write(new byte[1], 0, -1);
  public void testWriteSrcIndexAndLengthExceedSrcLength() {
 * Copyright 2015 The gRPC Authors
  @Test

   */
  }
    // Write in chunks of 10 bytes

 */
    for (int i = 0; i < 10; i++) {
    byte[] b = new byte[100];
  public void testWriteNegativeLength() {
  @Test(expected = RuntimeException.class)
@RunWith(JUnit4.class)
    assertArrayEquals(b, writtenBytes());
    for (byte i = 5; i < 10; i++) {
  @Test
  }


 *     http://www.apache.org/licenses/LICENSE-2.0
  public void testWriteNegativeSrcIndex() {
      assertEquals(10 * (i + 1), buffer().readableBytes());
  public void testWriteSrcIndex() {

    assertEquals(5, buffer().readableBytes());
   * Bytes written to {@link #buffer()}.
  @Test(expected = IndexOutOfBoundsException.class)
 * You may obtain a copy of the License at
    buffer().write(new byte[buffer().writableBytes()], 1, buffer().writableBytes());
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

import static org.junit.Assert.assertEquals;
/**
  @Test(expected = IndexOutOfBoundsException.class)
    int before = buffer().writableBytes();

    buffer().write(new byte[10], 1, 10);
      b[i] = i;
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Test
  }
package io.grpc.internal;
      buffer().write(b, 10 * i, 10);
import org.junit.runner.RunWith;
  protected abstract WritableBuffer buffer();
  }

  public void testMultipleWrites() {
   * at least 100 byte of capacity.
  }
  public void testWriteSrcIndexAndLengthExceedWritableBytes() {
}
  }
      assertEquals(5 + i, writtenBytes[i]);
 * Unless required by applicable law or agreed to in writing, software
    byte[] writtenBytes = writtenBytes();
    assertEquals(5, before - buffer().writableBytes());
      b[i] = i;
    assertEquals(5, writtenBytes.length);
 * you may not use this file except in compliance with the License.
    for (int i = 0; i < writtenBytes.length; i++) {

    assertEquals(5, buffer().readableBytes());
    }
 * See the License for the specific language governing permissions and


/*
import org.junit.runners.JUnit4;
  /**
    byte[] b = new byte[10];
  @Test(expected = IndexOutOfBoundsException.class)
  protected abstract byte[] writtenBytes();
 *
import static org.junit.Assert.assertArrayEquals;
   */

 *
    }

 * Abstract base class for tests of {@link WritableBuffer} subclasses.
  }
