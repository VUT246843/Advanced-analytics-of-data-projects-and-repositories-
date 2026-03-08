

   * @param headers to send to client.

  String getAuthority();
 *     http://www.apache.org/licenses/LICENSE-2.0
   * times and from any thread.
  void setOnReadyThreshold(int numBytes);
   */
  Attributes getAttributes();
import javax.annotation.Nullable;
   */
   *

   */
   * @param trailers an additional block of metadata to pass to the client on stream closure.

   * The context for recording stats and traces for this stream.
   *
   * A hint to the stream that specifies how many bytes must be queued before
  /**
 */
   * only be called once and cannot be called after calls to {@link Stream#writeMessage}
   * <p>Attempts to read from or write to the stream after closing
public interface ServerStream extends Stream {
 * you may not use this file except in compliance with the License.
  /**
   */
   *                 positive integer.
   * Writes custom metadata as headers on the response stream sent to the client. This method may
  void setDecompressor(Decompressor decompressor);
  void writeHeaders(Metadata headers, boolean flush);
/**
package io.grpc.internal;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.Decompressor;
  /**

import io.grpc.Status;
   */
   */
   * exceptions.
  /**
 * Extension of {@link Stream} to support server-side termination semantics.
import io.grpc.Attributes;
  /**

   * {@link io.grpc.Status.Code#OK} implies normal termination of the

   * Closes the stream for both reading and writing. A status code of

  int streamId();
  void cancel(Status status);
  /**
  /**
   * {@link #isReady()} will return false. A stream may ignore this property if
   * Tears down the stream, typically in the event of a timeout. This method may be called multiple
 * Copyright 2014 The gRPC Authors
   */
   */
 *
}
   * Attributes describing stream.  This is inherited from the transport attributes, and used

 * Unless required by applicable law or agreed to in writing, software
 */
   * @return the authority string. {@code null} if not available.
  /**
   *
   * Sets the server stream listener.
 * <p>An implementation doesn't need to be thread-safe. All methods are expected to execute quickly.
   * @param status details of the closure
  StatsTraceContext statsTraceContext();
   *
   *
   * do nothing.
   *
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Licensed under the Apache License, Version 2.0 (the "License");
   * @return Attributes container
 *
/*
   * The HTTP/2 stream id, or {@code -1} if not supported.
  void setListener(ServerStreamListener serverStreamListener);
   * @param decompressor the decompressor to use.
  /**
   * Sets the decompressor on the deframer. If the transport does not support compression, this may
 * limitations under the License.
   */

 *
  /**
import io.grpc.Metadata;
   * stream. Any other value implies abnormal termination.

   * or {@link #close}.

   * should be ignored by implementations, and should not throw
   * unsupported. This may only be set during stream initialization before
 * See the License for the specific language governing permissions and

   */
  @Nullable
   * any messages are set.
 * You may obtain a copy of the License at
   * Gets the authority this stream is addressed to.
 *
   * as the basis of {@link io.grpc.ServerCall#getAttributes}.
   * @param numBytes The number of bytes that must be queued. Must be a
  void close(Status status, Metadata trailers);
