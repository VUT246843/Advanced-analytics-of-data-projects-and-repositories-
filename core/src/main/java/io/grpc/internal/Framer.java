  void flush();
public interface Framer {
 *
}

import io.grpc.Compressor;
/*
package io.grpc.internal;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  boolean isClosed();

  /** Closes, with flush. */


  Framer setMessageCompression(boolean enable);
 * Unless required by applicable law or agreed to in writing, software
 *
  /** Closes, without flush. */
  /**
 *

import java.io.InputStream;
  void setMaxOutboundMessageSize(int maxSize);

  /** Set a size limit for each outbound message. */ 
  void dispose();
  Framer setCompressor(Compressor compressor);
  /** Set the compressor used for compression. */
   */
   *
 *     http://www.apache.org/licenses/LICENSE-2.0
 */
 * Copyright 2017 The gRPC Authors
   * Writes out a payload message.
  /** Enable or disable compression. */
  void close();
  /** Flush the buffered payload. */
  void writePayload(InputStream message);
  /** Returns whether the framer is closed. */
 * You may obtain a copy of the License at
 * See the License for the specific language governing permissions and


 * limitations under the License.
/** Interface for framing gRPC messages. */

 * you may not use this file except in compliance with the License.
   * @param message contains the message to be written out. It will be completely consumed.
 * Licensed under the Apache License, Version 2.0 (the "License");
 * distributed under the License is distributed on an "AS IS" BASIS,

