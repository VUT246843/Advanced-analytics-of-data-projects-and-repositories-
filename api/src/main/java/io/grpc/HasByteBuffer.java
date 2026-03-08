 * distributed under the License is distributed on an "AS IS" BASIS,
  /**
}
 * <p>This can be used for optimizing the case for the consumer of a {@link ByteBuffer}-backed
 * Unless required by applicable law or agreed to in writing, software
import javax.annotation.Nullable;
   *
  boolean byteBufferSupported();
   * buffer does not affect the position, limit, and mark of this input stream. This is an optional
 *
 * content to a byte array and read from it.
  /**
 *
/**
 * ByteBuffer}s.
public interface HasByteBuffer {
   * null} if has reached end of the content. The number of bytes contained in the returned buffer
  @Nullable
 * See the License for the specific language governing permissions and
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
   * Indicates whether or not {@link #getByteBuffer} operation is supported.
 * You may obtain a copy of the License at
  ByteBuffer getByteBuffer();
   * stream. The returned buffer's content should not be modified, but the position, limit, and
   * Gets a {@link ByteBuffer} containing some bytes of the content next to be read, or {@code
 *
   * method, so callers should first check {@link #byteBufferSupported}.

import java.nio.ByteBuffer;
   * mark may be changed. Operations for changing the position, limit, and mark of the returned
/*
 * input stream supports efficient reading from {@link ByteBuffer}s directly. This turns the reader

 */
   */
   * @throws UnsupportedOperationException if this operation is not supported.
 *     http://www.apache.org/licenses/LICENSE-2.0

   * is implementation specific. Calling this method does not change the position of the input
   */
 * Copyright 2020 The gRPC Authors
 * you may not use this file except in compliance with the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 */
 * limitations under the License.
package io.grpc;
 * interface from an {@link java.io.InputStream} to {@link ByteBuffer}s, without copying the

 * Extension to an {@link java.io.InputStream} whose content can be accessed as {@link

