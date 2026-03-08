  @Override
  @Override
  public int readableBytes() {
    return new OkHttpReadableBuffer(buf);
/*
    try {
    }
        throw new IndexOutOfBoundsException("EOF trying to read " + length + " bytes");

  public ReadableBuffer readBytes(int length) {
    }

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
/**
      return buffer.readByte() & 0x000000FF;
 *
    buffer.clear();
  public void skipBytes(int length) {
 * A {@link ReadableBuffer} implementation that is backed by an {@link okio.Buffer}.
 */
      throw new IndexOutOfBoundsException(e.getMessage());
 * limitations under the License.

  }


    return (int) buffer.size();
      buffer.skip(length);
 *
  @Override

 * distributed under the License is distributed on an "AS IS" BASIS,
    }
import java.io.IOException;
 * you may not use this file except in compliance with the License.


  OkHttpReadableBuffer(okio.Buffer buffer) {
 * Copyright 2014 The gRPC Authors
  }
  public void readBytes(byte[] dest, int destOffset, int length) {

import io.grpc.internal.AbstractReadableBuffer;
  }
  }
    } catch (EOFException e) {
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Override
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Override

 *
  public void readBytes(OutputStream dest, int length) throws IOException {
  }
 * Unless required by applicable law or agreed to in writing, software
  private void fakeEofExceptionMethod() throws EOFException {}
    try {
  }
      }
class OkHttpReadableBuffer extends AbstractReadableBuffer {


package io.grpc.okhttp;
}
    buf.write(buffer, length);
    buffer.writeTo(dest, length);
import java.io.OutputStream;
      length -= bytesRead;
  }
    okio.Buffer buf = new okio.Buffer();
 * You may obtain a copy of the License at
  public int readUnsignedByte() {
 * See the License for the specific language governing permissions and
  }
      destOffset += bytesRead;
import java.io.EOFException;
      throw new IndexOutOfBoundsException(e.getMessage());
    while (length > 0) {
  @Override
  private final okio.Buffer buffer;
      if (bytesRead == -1) {
  @Override
      int bytesRead = buffer.read(dest, destOffset, length);
    } catch (EOFException e) {
  public void close() {
    this.buffer = buffer;
 */
      fakeEofExceptionMethod(); // Okio 2.x can throw EOFException from readByte()
import io.grpc.internal.ReadableBuffer;
