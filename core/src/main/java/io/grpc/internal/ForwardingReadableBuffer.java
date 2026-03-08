 */

import javax.annotation.Nullable;
  @Override
  public ReadableBuffer readBytes(int length) {
  @Override

  @Override
 * You may obtain a copy of the License at
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    return buf.getByteBuffer();
  }


  @Override
 * <p>This class just passes every operation through to the underlying buffer. Subclasses may
  public int readUnsignedByte() {
  public void readBytes(OutputStream dest, int length) throws IOException {
   */

    buf.reset();
  public void mark() {


    buf.touch();
    return buf.readUnsignedByte();
  private final ReadableBuffer buf;

    buf.mark();
 * limitations under the License.
  public void readBytes(byte[] dest, int destOffset, int length) {

  }
  @Override
    buf.readBytes(dest, destOffset, length);
  public void touch() {

  public int arrayOffset() {
  }
  @Override
 * Copyright 2014 The gRPC Authors

    return buf.hasArray();
    return buf.markSupported();
  }
  }
    buf.readBytes(dest, length);
    return buf.arrayOffset();
  public int readableBytes() {
public abstract class ForwardingReadableBuffer implements ReadableBuffer {
  @Override
package io.grpc.internal;
 */
  public void close() {

  @Override
 * Licensed under the Apache License, Version 2.0 (the "License");
  public byte[] array() {
  public int readInt() {
  }
  public boolean hasArray() {
/**
import java.io.OutputStream;
 * Base class for a wrapper around another {@link ReadableBuffer}.
import java.nio.ByteBuffer;
    return buf.readInt();
   *
 *
  }
/*
    return buf.readBytes(length);

 * Unless required by applicable law or agreed to in writing, software
  @Override
}
  @Override
  @Override
  @Override
  /**
  }
   * @param buf the underlying buffer
 *
  protected ForwardingReadableBuffer(ReadableBuffer buf) {
  }
  public boolean byteBufferSupported() {
    return MoreObjects.toStringHelper(this).add("delegate", buf).toString();
  }

    buf.skipBytes(length);
  public ByteBuffer getByteBuffer() {
    return buf.readableBytes();

  }
    this.buf = Preconditions.checkNotNull(buf, "buf");
import com.google.common.base.Preconditions;
  }
   * Constructor.
  }
  @Override
import java.io.IOException;
 * you may not use this file except in compliance with the License.

  }
 *
 * override methods to intercept certain operations.
  public void skipBytes(int length) {
  public String toString() {
  public void reset() {
  }
    return buf.array();

  }

  }
  }
import com.google.common.base.MoreObjects;
 * distributed under the License is distributed on an "AS IS" BASIS,

  @Override
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Override
 *
    buf.close();

    return buf.byteBufferSupported();

  }
  public boolean markSupported() {
  @Override

  @Override
  @Override

 * See the License for the specific language governing permissions and
  @Nullable
