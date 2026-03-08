
 * Licensed under the Apache License, Version 2.0 (the "License");
    public InputStream decompress(InputStream is) throws IOException {
}
 * Encloses classes related to the compression and decompression of messages.

 *
    @Override
    /**
  final class Gzip implements Codec {
    }
   * A gzip compressor and decompressor.  In the future this will likely support other
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/1704")
    private Identity() {}
    @Override
 */
import java.io.InputStream;
 * See the License for the specific language governing permissions and
public interface Codec extends Compressor, Decompressor {
   * compression methods, such as compression level.
  final class Identity implements Codec {
      return "identity";
 *     http://www.apache.org/licenses/LICENSE-2.0
package io.grpc;
 * You may obtain a copy of the License at
  /**
import java.util.zip.GZIPOutputStream;
      return "gzip";
  }
      return new GZIPOutputStream(os);
      return new GZIPInputStream(is);
    public OutputStream compress(OutputStream os) throws IOException {
    @Override
    public String getMessageEncoding() {
import java.io.IOException;
     * Special sentinel codec indicating that no compression should be used.  Users should use

    }
  }

 * limitations under the License.
    public String getMessageEncoding() {
    }
    }
    public OutputStream compress(OutputStream os) {
 *
  /**
    @Override

/**
/*
    }
      return is;
   */
 */
import java.io.OutputStream;
    public static final Codec NONE = new Identity();
   */
     * reference equality to see if compression is disabled.

 *

 * distributed under the License is distributed on an "AS IS" BASIS,
      return os;
 * you may not use this file except in compliance with the License.
   * The "identity", or "none" codec.  This codec is special in that it can be used to explicitly

    @Override

    @Override
   * disable Call compression on a Channel that by default compresses.
 * Unless required by applicable law or agreed to in writing, software
    public InputStream decompress(InputStream is) {
 *
     */
import java.util.zip.GZIPInputStream;

    }
 * Copyright 2015 The gRPC Authors
