 * See the License for the specific language governing permissions and
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
/*
 *
   * Request a new {@link WritableBuffer} with the given {@code capacityHint}. The allocator is
package io.grpc.internal;

/**
 *
 * An allocator of buffers provided by the transport implementation to {@link MessageFramer} so
   * free to return a buffer with a greater or lesser capacity.
 * Unless required by applicable law or agreed to in writing, software
 * limitations under the License.
  /**

 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
}

 * Licensed under the Apache License, Version 2.0 (the "License");
 */
 * distributed under the License is distributed on an "AS IS" BASIS,
public interface WritableBufferAllocator {
   */
 * Copyright 2015 The gRPC Authors
  WritableBuffer allocate(int capacityHint);
 * you may not use this file except in compliance with the License.
 */
 * it can send chunks of data to the transport in a form that the transport can directly serialize.
