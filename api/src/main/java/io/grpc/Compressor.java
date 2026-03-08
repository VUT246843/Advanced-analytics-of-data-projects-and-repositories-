 *
public interface Compressor {
   * @return An output stream that compresses

   */
   *

 * you may not use this file except in compliance with the License.
import java.io.IOException;
package io.grpc;
 * Represents a message compressor.

  OutputStream compress(OutputStream os) throws IOException;
   * @param os The output stream of uncompressed data
 * limitations under the License.
 *     http://www.apache.org/licenses/LICENSE-2.0
   */
   * Wraps an existing output stream with a compressing output stream.
/**
 */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Unless required by applicable law or agreed to in writing, software
import java.io.OutputStream;

}
 * Licensed under the Apache License, Version 2.0 (the "License");
  /**
 */
 * Copyright 2015 The gRPC Authors
   * <p>This can be values such as "gzip", "deflate", "snappy", etc.
  String getMessageEncoding();

/*
 * See the License for the specific language governing permissions and
   * Returns the message encoding that this compressor uses.
 * You may obtain a copy of the License at
  /**
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/1704")
 *
