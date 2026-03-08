 * Copyright 2015 The gRPC Authors
 *
package io.grpc;
   * @param is The input stream of uncompressed data
  /**
import java.io.IOException;
 */
 * you may not use this file except in compliance with the License.
 *
   * <p>This can be values such as "gzip", "deflate", "snappy", etc.
import java.io.InputStream;
   *
   * Returns the message encoding that this compressor uses.
   */

 * Represents a message decompressor.
   * Wraps an existing input stream with a decompressing input stream.
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/1704")
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  InputStream decompress(InputStream is) throws IOException;
 *     http://www.apache.org/licenses/LICENSE-2.0
 * limitations under the License.
 * Licensed under the Apache License, Version 2.0 (the "License");
/*
 */
   */
 * Unless required by applicable law or agreed to in writing, software
public interface Decompressor {
  String getMessageEncoding();
   * @return An input stream that decompresses


 * You may obtain a copy of the License at

 * distributed under the License is distributed on an "AS IS" BASIS,

 * See the License for the specific language governing permissions and
/**
  /**
}
