   *         if the specified {@code srcIndex} is less than {@code 0},
 * the concrete network transports, like Netty and OkHttp.
   * Returns the number of bytes one can read from the buffer.
   *            {@code src.length}, or
  void write(byte b);

 * distributed under the License is distributed on an "AS IS" BASIS,
 *
   * @throws IndexOutOfBoundsException
 *
public interface WritableBuffer {
  int writableBytes();
/*
 * Copyright 2015 The gRPC Authors
 */
 * An interface for a byte buffer that can only be written to.
  /**
 * See the License for the specific language governing permissions and
  /**
 *
   */
   */
 * you may not use this file except in compliance with the License.

   * Appends a single byte to the buffer.  This is slow so don't call it.

package io.grpc.internal;
   * this buffer is no longer used and its resources can be reused.
   *         if {@code length} is greater than {@link #writableBytes()}
/**
 * limitations under the License.
   *
   * Releases the buffer, indicating to the {@link WritableBufferAllocator} that
  /**
}
   */

 *     http://www.apache.org/licenses/LICENSE-2.0
 * Unless required by applicable law or agreed to in writing, software
   * Returns the number of bytes one can write to the buffer.

  /**
   * Appends {@code length} bytes to the buffer from the source
   */
  void release();
   */
 */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  int readableBytes();
   *         if {@code srcIndex + length} is greater than
   * array starting at {@code srcIndex}.
  void write(byte[] src, int srcIndex, int length);
 * {@link WritableBuffer}s are a generic way to transfer bytes to

 * You may obtain a copy of the License at

 * Licensed under the Apache License, Version 2.0 (the "License");
  /**
