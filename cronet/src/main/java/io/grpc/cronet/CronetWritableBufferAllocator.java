 *
 *
 * you may not use this file except in compliance with the License.
/**
import io.grpc.internal.WritableBufferAllocator;
   * Construct a new instance.

  CronetWritableBufferAllocator() {
 * You may obtain a copy of the License at
    return new CronetWritableBuffer(ByteBuffer.allocateDirect(capacityHint), capacityHint);
 */
 * Licensed under the Apache License, Version 2.0 (the "License");
 * limitations under the License.


  @Override
  }
  }
  public WritableBuffer allocate(int capacityHint) {
 * See the License for the specific language governing permissions and
 * Copyright 2016 The gRPC Authors
/*
}
  // Set the maximum buffer size to 1MB
class CronetWritableBufferAllocator implements WritableBufferAllocator {
    capacityHint = Math.min(MAX_BUFFER, capacityHint);
 */
 * Unless required by applicable law or agreed to in writing, software
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   */
 * The default allocator for {@link CronetWritableBuffer}s used by the Cronet transport.
import io.grpc.internal.WritableBuffer;
 *
import java.nio.ByteBuffer;
package io.grpc.cronet;


 *     http://www.apache.org/licenses/LICENSE-2.0
 * distributed under the License is distributed on an "AS IS" BASIS,
  /**
  private static final int MAX_BUFFER = 1024 * 1024;
