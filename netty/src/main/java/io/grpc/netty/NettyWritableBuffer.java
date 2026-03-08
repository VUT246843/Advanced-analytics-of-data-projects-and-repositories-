  }
  @Override
    return bytebuf.readableBytes();
  public int readableBytes() {

  @Override
 * The {@link WritableBuffer} used by the Netty transport.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public int writableBytes() {
 * Copyright 2015 The gRPC Authors
/**
 *     http://www.apache.org/licenses/LICENSE-2.0
  public void release() {
 * limitations under the License.
import io.netty.buffer.ByteBuf;
package io.grpc.netty;
    return bytebuf.writableBytes();

 *
 * distributed under the License is distributed on an "AS IS" BASIS,
 *
    return bytebuf;
    bytebuf.release();
    this.bytebuf = bytebuf;

class NettyWritableBuffer implements WritableBuffer {
 *

 * Licensed under the Apache License, Version 2.0 (the "License");

 * Unless required by applicable law or agreed to in writing, software

    bytebuf.writeByte(b);
  @Override
  public void write(byte[] src, int srcIndex, int length) {

  }
  }
  }

 * you may not use this file except in compliance with the License.
  private final ByteBuf bytebuf;
 */
 */
  }
    bytebuf.writeBytes(src, srcIndex, length);
  @Override
 * You may obtain a copy of the License at
  }

 * See the License for the specific language governing permissions and
  }

  NettyWritableBuffer(ByteBuf bytebuf) {
  ByteBuf bytebuf() {
  public void write(byte b) {
/*

import io.grpc.internal.WritableBuffer;
  @Override
}
