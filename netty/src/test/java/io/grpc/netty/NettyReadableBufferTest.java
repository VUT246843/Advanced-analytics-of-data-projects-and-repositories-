    CompositeByteBuf composite = Unpooled.compositeBuffer(10);
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Unless required by applicable law or agreed to in writing, software
import static org.junit.Assert.assertEquals;
  }
  @Test
  }
import static org.junit.Assert.assertTrue;

 * Tests for {@link NettyReadableBuffer}.
import org.junit.Before;
  protected ReadableBuffer buffer() {
  }
    assertEquals(0, buffer.buffer().refCnt());
 */
 * See the License for the specific language governing permissions and

 * Copyright 2014 The gRPC Authors
 *
import io.grpc.internal.ReadableBufferTestBase;
    buffer = new NettyReadableBuffer(composite);
import static java.nio.charset.StandardCharsets.UTF_8;
import com.google.common.base.Splitter;
  @Override


    byte[] array = new byte[chunkLen];

}
  public void getByteBufferFromCompositeBufferReturnsOnlyFirstComponent() {
    int chunks = 4;
 * distributed under the License is distributed on an "AS IS" BASIS,
    buffer = new NettyReadableBuffer(Unpooled.copiedBuffer(msg, UTF_8));
  @Test
import java.nio.ByteBuffer;
    assertTrue(buffer.byteBufferSupported());

    assertEquals(0, buffer.buffer().refCnt());
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }

  public void closeMultipleTimesShouldReleaseBufferOnce() {
 *
 *
    int chunkLen = msg.length() / chunks;
    byteBuffer.get(arr);
    buffer.close();
    for (String chunk : Splitter.fixedLength(chunkLen).split(msg)) {
  }
  }
public class NettyReadableBufferTest extends ReadableBufferTestBase {

  public void setup() {
import org.junit.runner.RunWith;

import org.junit.Test;
/**
  @Test
    assertArrayEquals(msg.substring(0, chunkLen).getBytes(UTF_8), array);
import io.grpc.internal.ReadableBuffer;
  private NettyReadableBuffer buffer;
import static org.junit.Assert.assertArrayEquals;
  public void closeShouldReleaseBuffer() {
    buffer.close();
 * Licensed under the Apache License, Version 2.0 (the "License");
    assertArrayEquals(msg.getBytes(UTF_8), arr);
 * limitations under the License.
package io.grpc.netty;
@RunWith(JUnit4.class)
 * You may obtain a copy of the License at
    }
  @Test
    byte[] arr = new byte[byteBuffer.remaining()];
    buffer.close();
  public void getByteBufferFromSingleNioBufferBackedBuffer() {
/*
import io.netty.buffer.CompositeByteBuf;
    ByteBuffer byteBuffer = buffer.getByteBuffer();
    buffer.getByteBuffer().get(array);
  @Before
 * you may not use this file except in compliance with the License.

import org.junit.runners.JUnit4;
import io.netty.buffer.Unpooled;
      composite.addComponent(true, Unpooled.copiedBuffer(chunk.getBytes(UTF_8)));
    return buffer;
 */
