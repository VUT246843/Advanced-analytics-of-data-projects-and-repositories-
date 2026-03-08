 */

    for (Compressor c : cs) {
      new Codec.Gzip(),
  public Compressor lookupCompressor(String compressorName) {
    return compressors.get(compressorName);
import static com.google.common.base.Preconditions.checkArgument;
 * Licensed under the Apache License, Version 2.0 (the "License");
   * Currently the registry just contains support for gzip.
  private final ConcurrentMap<String, Compressor> compressors;
  /**

 * You may obtain a copy of the License at
import java.util.concurrent.ConcurrentMap;
  private static final CompressorRegistry DEFAULT_INSTANCE = new CompressorRegistry(
 *

  }
   * Returns a new instance with no registered compressors.
public final class CompressorRegistry {
 *
 * Unless required by applicable law or agreed to in writing, software
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Encloses classes related to the compression and decompression of messages.
import java.util.concurrent.ConcurrentHashMap;
 * Copyright 2015 The gRPC Authors
  public static CompressorRegistry getDefaultInstance() {
   *
    }
  }
/*

  public static CompressorRegistry newEmptyInstance() {
    return DEFAULT_INSTANCE;
 * limitations under the License.

 * See the License for the specific language governing permissions and
}
    checkArgument(!encoding.contains(","), "Comma is currently not allowed in message encoding");

import javax.annotation.Nullable;
@ThreadSafe
   */
    String encoding = c.getMessageEncoding();
   * @param c The compressor to register
  /**
      Codec.Identity.NONE);
  }
  }
   */
  CompressorRegistry(Compressor ...cs) {
/**
  /**
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

 *     http://www.apache.org/licenses/LICENSE-2.0
   * Returns the default instance used by gRPC when the registry is not specified.
import javax.annotation.concurrent.ThreadSafe;
  @VisibleForTesting


  public void register(Compressor c) {
   */
    compressors = new ConcurrentHashMap<>();
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/1704")
 */
    return new CompressorRegistry();
package io.grpc;
 * you may not use this file except in compliance with the License.
import com.google.common.annotations.VisibleForTesting;
      compressors.put(c.getMessageEncoding(), c);

  @Nullable
  }
    compressors.put(encoding, c);
   * Registers a compressor for both decompression and message encoding negotiation.
