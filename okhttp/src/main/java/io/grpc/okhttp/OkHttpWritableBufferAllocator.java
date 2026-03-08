    capacityHint = Math.min(MAX_BUFFER,
  public static final int SEGMENT_SIZE_COPY = 8192; // Should equal Segment.SIZE
    // okio buffer uses fixed size Segments, round capacityHint up
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  private static final int MAX_BUFFER = 1024 * 1024;
  }
 */


/**
class OkHttpWritableBufferAllocator implements WritableBufferAllocator {
 *
  /**
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
   * Construct a new instance.
 *
 *

 * The default allocator for {@link OkHttpWritableBuffer}s used by the OkHttp transport. OkHttp
 * Copyright 2015 The gRPC Authors
   * For OkHttp we will often return a buffer smaller than the requested capacity as this is the
   */
import okio.Buffer;
 * cannot receive buffers larger than the max DATA frame size - 1 so we must set an upper bound on
  // Set the maximum buffer size to 1MB
   */
 * See the License for the specific language governing permissions and
package io.grpc.okhttp;
import io.grpc.internal.WritableBuffer;
  public WritableBuffer allocate(int capacityHint) {
 * the allocated buffer size here.

  @Override

  OkHttpWritableBufferAllocator() {
        (capacityHint + SEGMENT_SIZE_COPY - 1) / SEGMENT_SIZE_COPY * SEGMENT_SIZE_COPY);
   * mechanism for chunking a large GRPC message over many DATA frames.
import io.grpc.internal.WritableBufferAllocator;
 * limitations under the License.
 */

 *     http://www.apache.org/licenses/LICENSE-2.0
}
 * you may not use this file except in compliance with the License.
/*
  /**
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * You may obtain a copy of the License at
    return new OkHttpWritableBuffer(new Buffer(), capacityHint);
