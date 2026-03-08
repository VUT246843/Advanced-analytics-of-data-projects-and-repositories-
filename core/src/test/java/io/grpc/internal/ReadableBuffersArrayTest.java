
    return ReadableBuffers.wrap(msg.getBytes(UTF_8), 0, msg.length());
  @Override
/*
}
 * int, int)}.

 * Licensed under the Apache License, Version 2.0 (the "License");
import static org.junit.Assert.assertTrue;
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
    assertEquals(2, buffer.arrayOffset());
  @Test
import org.junit.runner.RunWith;
    assertEquals(1, buffer.arrayOffset());
 *
import static org.junit.Assert.assertEquals;
 * See the License for the specific language governing permissions and
    assertSame(array, buffer.array());

    buffer.readUnsignedByte();
import static java.nio.charset.StandardCharsets.UTF_8;
 */
  }

 *     http://www.apache.org/licenses/LICENSE-2.0
 * Copyright 2014 The gRPC Authors
 */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
/**

  public void bufferShouldExposeArray() {
    ReadableBuffer buffer = wrap(array, 1, msg.length() - 1);
import org.junit.Test;
    byte[] array = msg.getBytes(UTF_8);
import org.junit.runners.JUnit4;
 * Unless required by applicable law or agreed to in writing, software
import static io.grpc.internal.ReadableBuffers.wrap;
public class ReadableBuffersArrayTest extends ReadableBufferTestBase {
 * limitations under the License.
package io.grpc.internal;
 * you may not use this file except in compliance with the License.
  protected ReadableBuffer buffer() {
    // Now read a byte and verify that the offset changes.
 *
 * Tests for the array-backed {@link ReadableBuffer} returned by {@link ReadableBuffers#wrap(byte[],

@RunWith(JUnit4.class)
import static org.junit.Assert.assertSame;

 * You may obtain a copy of the License at
    assertTrue(buffer.hasArray());
