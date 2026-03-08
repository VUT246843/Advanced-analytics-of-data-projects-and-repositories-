final class BufUnwrapper implements AutoCloseable {

}
    return nioBuffers(buf, singleReadBuffer);
   * on code from Netty's {@code SslHandler}. This method returns NIO buffers that span the readable
   * Called to get access to the underlying NIO buffers for a {@link ByteBuf} that will be used for
    try {
  ByteBuffer[] writableNioBuffers(ByteBuf buf) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    // the capacity available.
   * Called to get access to the underlying NIO buffers for a {@link ByteBuf} that will be used for
import java.nio.ByteBuffer;
 *

    singleWriteBuffer[0] = null;
    // CompositeByteBuf.nioBuffers() which is better than walking the composed ByteBuf in most

 *
 * You may obtain a copy of the License at
  private static ByteBuffer[] nioBuffers(ByteBuf buf, ByteBuffer[] singleBuffer) {
 *
 */
 * limitations under the License.
    int readerIndex = buf.readerIndex();


    // ByteBuf. The worst that can happen is that we allocate an extra ByteBuffer[] in
    // Set the writer index to the capacity to guarantee that the returned NIO buffers will have
   */
 * See the License for the specific language governing permissions and
 * distributed under the License is distributed on an "AS IS" BASIS,
  @Override
      buf.writerIndex(writerIndex);
  /**
    singleReadBuffer[0] = null;
    }
 * Unless required by applicable law or agreed to in writing, software
/*
    // As CompositeByteBuf.nioBufferCount() can be expensive (as it needs to check all composed

   */
    }
  ByteBuffer[] readableNioBuffers(ByteBuf buf) {
  }
    return buf.nioBuffers();
    // ByteBuf to calculate the count) we will just assume a CompositeByteBuf contains more than 1
    buf.writerIndex(buf.capacity());
/** Unwraps {@link ByteBuf}s into {@link ByteBuffer}s. */
package io.grpc.alts.internal;
    buf.readerIndex(writerIndex);
   * reading.
  }
   */
    // cases.
      singleBuffer[0] = buf.internalNioBuffer(buf.readerIndex(), buf.readableBytes());
    if (!(buf instanceof CompositeByteBuf) && buf.nioBufferCount() == 1) {
    int writerIndex = buf.writerIndex();
      return nioBuffers(buf, singleWriteBuffer);
  /**
 * Copyright 2018 The gRPC Authors
      // allocation to a minimum.
      buf.readerIndex(readerIndex);
  }
  public void close() {
   * Optimized accessor for obtaining the underlying NIO buffers for a Netty {@link ByteBuf}. Based
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Licensed under the Apache License, Version 2.0 (the "License");
   * writing.
      // Restore the writer index before returning.
 * you may not use this file except in compliance with the License.
      // We know its only backed by 1 ByteBuffer so use internalNioBuffer to keep object
  private final ByteBuffer[] singleReadBuffer = new ByteBuffer[1];

import io.netty.buffer.ByteBuf;
      return singleBuffer;
    } finally {

  }

  private final ByteBuffer[] singleWriteBuffer = new ByteBuffer[1];

import io.netty.buffer.CompositeByteBuf;
  /**
   * region of the {@link ByteBuf}.
