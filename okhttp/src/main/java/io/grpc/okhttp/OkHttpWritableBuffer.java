import io.grpc.internal.WritableBuffer;
    writableBytes = capacity;
  public void release() {
class OkHttpWritableBuffer implements WritableBuffer {

/*

  }
  public int readableBytes() {

 * You may obtain a copy of the License at
  public int writableBytes() {
  }
    writableBytes -= 1;
 * Copyright 2015 The gRPC Authors
 *
  @Override

    this.buffer = buffer;
    return readableBytes;
    buffer.writeByte(b);
import okio.Buffer;
 *     http://www.apache.org/licenses/LICENSE-2.0
 * distributed under the License is distributed on an "AS IS" BASIS,
 *
    readableBytes += length;
 * you may not use this file except in compliance with the License.
    return buffer;
    readableBytes += 1;
  OkHttpWritableBuffer(Buffer buffer, int capacity) {

  }
  @Override
}
 * Unless required by applicable law or agreed to in writing, software
 * limitations under the License.

  private int readableBytes;

    writableBytes -= length;
  @Override

  }
 * Licensed under the Apache License, Version 2.0 (the "License");

  }
package io.grpc.okhttp;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
  private int writableBytes;
    return writableBytes;
  public void write(byte b) {


    buffer.write(src, srcIndex, length);
  @Override
  }
  private final Buffer buffer;
 */
 * See the License for the specific language governing permissions and
  Buffer buffer() {
  @Override
 *
  public void write(byte[] src, int srcIndex, int length) {
