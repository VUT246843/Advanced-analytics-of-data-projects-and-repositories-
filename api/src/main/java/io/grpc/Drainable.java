public interface Drainable {
   * Transfers the entire contents of this stream to the specified target.
 *
  int drainTo(OutputStream target) throws IOException;
 *
 */
 * Copyright 2014 The gRPC Authors
 * You may obtain a copy of the License at
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

 */
  /**
 * the content directly to the {@code OutputStream}.
 * you may not use this file except in compliance with the License.
 * Licensed under the Apache License, Version 2.0 (the "License");
   * @return number of bytes written.

 * Extension to an {@link java.io.InputStream} or alike by adding a method that transfers all
 *
 * through {@code read()}, then writing the {@code OutputStream}, the implementation can write
   * @param target to write to.
 *     http://www.apache.org/licenses/LICENSE-2.0
import java.io.IOException;
 * limitations under the License.
}
 * distributed under the License is distributed on an "AS IS" BASIS,
   *

/**

   */
 * <p>This can be used for optimizing for the case where the content of the input stream will be
import java.io.OutputStream;
/*
package io.grpc;
 *
 * written to an {@link OutputStream} eventually. Instead of copying the content to a byte array
 * content to an {@link OutputStream}.
 * See the License for the specific language governing permissions and
 * Unless required by applicable law or agreed to in writing, software
