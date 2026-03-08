    return buffer.remaining();
    buffer.put(src, srcIndex, length);
  public void write(byte[] src, int srcIndex, int length) {
  @Override

 * Copyright 2016 The gRPC Authors
}

  public void release() {
    this.buffer = Preconditions.checkNotNull(buffer, "buffer");
 */
import com.google.common.base.Preconditions;
  public void write(byte b) {

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
  public CronetWritableBuffer(ByteBuffer buffer, int capacity) {
 * distributed under the License is distributed on an "AS IS" BASIS,
 * limitations under the License.
  @Override
package io.grpc.cronet;
  @Override
class CronetWritableBuffer implements WritableBuffer {
  @Override
  }
  public int writableBytes() {


import io.grpc.internal.WritableBuffer;

  }
 * Licensed under the Apache License, Version 2.0 (the "License");
  public int readableBytes() {
  ByteBuffer buffer() {

  private final ByteBuffer buffer;
 * You may obtain a copy of the License at
  }
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
    buffer.put(b);

 * you may not use this file except in compliance with the License.
/*
    return buffer.position();
    return buffer;
 * See the License for the specific language governing permissions and
import java.nio.ByteBuffer;
  }
 *
  }


  }
  }
  @Override
 * Unless required by applicable law or agreed to in writing, software
