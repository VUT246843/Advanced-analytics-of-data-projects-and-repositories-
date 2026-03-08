 * Licensed under the Apache License, Version 2.0 (the "License");
  @Override
  @Override
  }
  }

  }
    return true;
  }
   * If the first call to close, calls {@link ByteBuf#release} to release the internal Netty buffer.
    return buffer.arrayOffset() + buffer.readerIndex();
    buffer.resetReaderIndex();
  ByteBuf buffer() {
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Override
 *
 * See the License for the specific language governing permissions and
  }
import java.io.OutputStream;
  private boolean closed;
  }
    return buffer.nioBufferCount() > 0;
  public void mark() {

  }
import com.google.common.base.Preconditions;

  }
    buffer.readBytes(dest, index, length);
  public void touch() {
    buffer.skipBytes(length);
  public void reset() {
  public void readBytes(OutputStream dest, int length) {
  }
}
    // Don't allow slices to close. Also, only allow close to be called once.
import io.netty.buffer.ByteBuf;
  @Override

class NettyReadableBuffer extends AbstractReadableBuffer {

  }
 * Copyright 2014 The gRPC Authors
  @Override
  public int readUnsignedByte() {
  @Override
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
  @Override
/**
    return buffer.hasArray();
  }
 * You may obtain a copy of the License at
/*
  @Override
    try {
  @Override
      throw new RuntimeException(e);
  @Override

   */


    return buffer.array();
  public int arrayOffset() {
  private final ByteBuf buffer;
 *
  public NettyReadableBuffer readBytes(int length) {
  public void skipBytes(int length) {
  NettyReadableBuffer(ByteBuf buffer) {
  /**
    return buffer.readUnsignedByte();
  }
  public boolean hasArray() {
      buffer.readBytes(dest, length);

package io.grpc.netty;
  @Override

  }
 * A {@link java.nio.Buffer} implementation that is backed by a Netty {@link ByteBuf}. This class
import io.grpc.internal.AbstractReadableBuffer;
    this.buffer = Preconditions.checkNotNull(buffer, "buffer");

 *
    return buffer;
  @Override

  public boolean byteBufferSupported() {
  public boolean markSupported() {
      buffer.release();
  public ByteBuffer getByteBuffer() {
  @Override
      closed = true;
  @Override

  public byte[] array() {
 * limitations under the License.
    if (!closed) {
    return buffer.readableBytes();
    buffer.touch();

 * does not call {@link ByteBuf#retain}, so if that is needed it should be called prior to creating
    }



import java.nio.ByteBuffer;
 * Unless required by applicable law or agreed to in writing, software
    }
    return new NettyReadableBuffer(buffer.readRetainedSlice(length));
  public void close() {

 * you may not use this file except in compliance with the License.

  }
  public void readBytes(byte[] dest, int index, int length) {
  }
    return buffer.nioBufferCount() == 1 ? buffer.nioBuffer() : buffer.nioBuffers()[0];

  public int readableBytes() {
 * this buffer.
    buffer.markReaderIndex();
  }
 */
import java.io.IOException;
    } catch (IOException e) {

 */
  @Override
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Override
