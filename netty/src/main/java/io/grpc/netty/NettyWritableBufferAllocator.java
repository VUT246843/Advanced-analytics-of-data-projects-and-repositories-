}
 * The default allocator for {@link NettyWritableBuffer}s used by the Netty transport. We set a

  public WritableBuffer allocate(int capacityHint) {
 * you may not use this file except in compliance with the License.
 * buffers of arbitrary size and will chunk them based on flow-control so there is no transport
 * Copyright 2015 The gRPC Authors

  @Override
 *
 * outside of the arena-pool which are orders of magnitude slower. The Netty transport can receive
  }

import io.grpc.internal.WritableBufferAllocator;

 */
    capacityHint = Math.min(MAX_BUFFER, capacityHint);


    this.allocator = allocator;
 * Unless required by applicable law or agreed to in writing, software
/**
 * distributed under the License is distributed on an "AS IS" BASIS,
/*
 * minimum bound to avoid unnecessary re-allocation for small follow-on writes and to facilitate
  NettyWritableBufferAllocator(ByteBufAllocator allocator) {
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.netty.buffer.ByteBufAllocator;
  }
    return new NettyWritableBuffer(allocator.buffer(capacityHint, capacityHint));
 * <p>Note: It is assumed that most applications will be using Netty's direct buffer pools for
  // Set the maximum buffer size to 1MB.
 * limitations under the License.
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 */
import io.grpc.internal.WritableBuffer;
 *
 * requirement for an upper bound.
 * Licensed under the Apache License, Version 2.0 (the "License");
  private final ByteBufAllocator allocator;
package io.grpc.netty;
 * maximum performance.

class NettyWritableBufferAllocator implements WritableBufferAllocator {
 * Netty's caching of buffer objects for small writes. We set an upper-bound to avoid allocations
 * You may obtain a copy of the License at
 * See the License for the specific language governing permissions and
  private static final int MAX_BUFFER = 1024 * 1024;
 *
