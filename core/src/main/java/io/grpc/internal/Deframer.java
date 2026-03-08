 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

  void deframe(ReadableBuffer data);
 * distributed under the License is distributed on an "AS IS" BASIS,
   * Closes this deframer and frees any resources. After this method is called, additional calls
  void setMaxInboundMessageSize(int messageSize);
  void closeWhenComplete();
  void close();
   * @param data the raw data read from the remote endpoint. Must be non-null.
   * @param decompressor the decompressing wrapper.

   * any per-message decompressor set by {@link #setDecompressor}.

 *
public interface Deframer {
   */
   * @param numMessages the requested number of messages to be delivered to the listener.
  /**
   * will have no effect.
   *
  void request(int numMessages);
   * time, and thus will not be available at the time of construction. This should only be set once,

   * Sets the decompressor available to use. The message encoding for the stream comes later in
   */
  void setFullStreamDecompressor(GzipInflatingBuffer fullStreamDecompressor);
 * See the License for the specific language governing permissions and
 * limitations under the License.
   */
package io.grpc.internal;
 * Licensed under the Apache License, Version 2.0 (the "License");
 * Unless required by applicable law or agreed to in writing, software

  /**
 * Copyright 2017 The gRPC Authors

import io.grpc.Decompressor;
/** Interface for deframing gRPC messages. */
   *
/*
   * delivered.
  /**
   */
   * since the compression codec cannot change after the headers have been sent.
   *
   * @param fullStreamDecompressor the decompressing wrapper
   * Adds the given data to this deframer and attempts delivery to the listener.
 * You may obtain a copy of the License at
  /** Close when any messages currently queued have been requested and delivered. */
   * <p>If {@link #close()} has been called, this method will have no effect.
   */
  void setDecompressor(Decompressor decompressor);

   *
 * you may not use this file except in compliance with the License.

  /**
   *
 *

   * Sets the decompressor used for full-stream decompression. Full-stream decompression disables
}
 */
   * Requests up to the given number of messages from the call. No additional messages will be

 *     http://www.apache.org/licenses/LICENSE-2.0
  /**
 *
