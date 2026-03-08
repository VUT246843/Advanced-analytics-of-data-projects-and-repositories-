  @Test
      buf.release();
      Truth.assertThat(writableBufs).hasLength(1);
 * Copyright 2018 The gRPC Authors
      buf.release();

  public void writableNioBuffers_indexesPreserved() {
    } finally {
    } finally {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    int ridx = buf.readerIndex();

  public void writableNioBuffers_worksWithNormal() {
      internalBufs[0].put((byte) 'a');
      internalBufs[0].put((byte) 'a');
 * See the License for the specific language governing permissions and
    } finally {
      Truth.assertThat(internalBufs).hasLength(1);
import org.junit.runners.JUnit4;
      buf.release();
import com.google.common.truth.Truth;
      assertEquals(ridx, buf.readerIndex());
      Truth.assertThat(readableBufs).hasLength(1);
      Truth.assertThat(readableBufs[0]).isNotNull();
 *

      buf.release();
      ByteBuffer[] internalBufs = unwrapper.writableNioBuffers(buf);
import io.netty.buffer.ByteBuf;
  public void writableNioBuffers_worksWithComposite() {
public class BufUnwrapperTest {
      internalBufs[0].put((byte) 'a');
    } finally {
 *     http://www.apache.org/licenses/LICENSE-2.0
      ByteBuffer[] internalBufs = unwrapper.readableNioBuffers(buf);

  @Test
  @Test
      Truth.assertThat(internalBufs).hasLength(1);
@RunWith(JUnit4.class)
  public void readableNioBuffers_worksWithNormal() {
    try (BufUnwrapper unwrapper = new BufUnwrapper()) {
 * You may obtain a copy of the License at
      assertEquals(widx, buf.writerIndex());
import static org.junit.Assert.assertEquals;
    }
      assertEquals('a', buf.readByte());

      unwrapper.close();

}
 * you may not use this file except in compliance with the License.
import java.nio.ByteBuffer;

    int widx = buf.writerIndex();
      Truth.assertThat(writableBufs[0]).isNull();
 * distributed under the License is distributed on an "AS IS" BASIS,
    CompositeByteBuf buf = alloc.compositeBuffer();
/*
 *
    try (BufUnwrapper unwrapper = new BufUnwrapper()) {
      assertEquals(cap, buf.capacity());
      assertEquals('a', internalBufs[0].get(0));
 * Licensed under the Apache License, Version 2.0 (the "License");

package io.grpc.alts.internal;
    }
 *
  public void readableNioBuffers_worksWithComposite() {

  }
    try (BufUnwrapper unwrapper = new BufUnwrapper()) {
  @Test
      buf.writerIndex(1);
      buf.writerIndex(1);
import org.junit.Test;
  @Test

      Truth.assertThat(internalBufs).hasLength(1);
import io.netty.buffer.UnpooledByteBufAllocator;
    CompositeByteBuf buf = alloc.compositeBuffer();
    ByteBuf buf = alloc.buffer();
      assertEquals('a', buf.readByte());

    buf.addComponent(alloc.buffer(1));

    }
    ByteBuf buf = alloc.buffer(1).writeByte('a');
    buf.capacity(1);
      ByteBuffer[] readableBufs = unwrapper.readableNioBuffers(buf);
      ByteBuffer[] internalBufs = unwrapper.writableNioBuffers(buf);
import io.netty.buffer.CompositeByteBuf;
      buf.release();

    } finally {
    }
      assertEquals('a', internalBufs[0].get(0));
 * Unless required by applicable law or agreed to in writing, software
      Truth.assertThat(internalBufs).hasLength(1);
      ByteBuffer[] internalBufs = unwrapper.writableNioBuffers(buf);

import org.junit.runner.RunWith;
      Truth.assertThat(readableBufs[0]).isNull();
    } finally {

    ByteBuf buf = alloc.buffer(1);
    try {
  }
  private final ByteBufAllocator alloc = UnpooledByteBufAllocator.DEFAULT;
    try (BufUnwrapper unwrapper = new BufUnwrapper()) {
      Truth.assertThat(internalBufs).hasLength(1);
  @Test
  public void closeEmptiesBuffers() {
import io.netty.buffer.ByteBufAllocator;
  }
      ByteBuffer[] writableBufs = unwrapper.writableNioBuffers(buf);
    }
    BufUnwrapper unwrapper = new BufUnwrapper();
    ByteBuf buf = alloc.buffer(1);

    }
    buf.addComponent(true, alloc.buffer(1).writeByte('a'));
  }
      ByteBuffer[] internalBufs = unwrapper.readableNioBuffers(buf);
 * limitations under the License.

 */
  }



      buf.release();

    int cap = buf.capacity();
  }
    try (BufUnwrapper unwrapper = new BufUnwrapper()) {
      Truth.assertThat(writableBufs[0]).isNotNull();
