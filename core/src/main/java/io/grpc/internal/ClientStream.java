/**
  /**
 *
   */
 * Copyright 2014 The gRPC Authors
   * Sets the effective deadline of the RPC.
/*
   * the remote end-point is closed. This method may only be called once, and only after
}
   * Enables full-stream decompression, allowing the client stream to use {@link
   * @param decompressorRegistry the registry of decompressors for decoding responses
  void halfClose();
 * Extension of {@link Stream} to support client-side termination semantics.
   */
   */
  void setMaxOutboundMessageSize(int maxSize);
   */
   * time, although some attributes are there only after a certain point.
   */
import io.grpc.Deadline;
   *
  void appendTimeoutInsight(InsightBuilder insight);
   * from any thread.
 * limitations under the License.
 *

import io.grpc.DecompressorRegistry;
   * Attributes that the stream holds at the current moment.  Thread-safe and can be called at any
  /**
   * @param reason must be non-OK


  void setAuthority(String authority);
   */
   *

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * Starts stream. This method may only be called once.  It is safe to do latent initialization of
  void setDeadline(@Nonnull Deadline deadline);
 *

import javax.annotation.Nonnull;
   * GzipInflatingBuffer} to decode inbound GZIP compressed streams.
public interface ClientStream extends Stream {
   */

  void start(ClientStreamListener listener);
   * Append information that will be included in the locally generated DEADLINE_EXCEEDED errors to
import io.grpc.Attributes;
   */
  /**
 * See the License for the specific language governing permissions and
   * #start}.
   *
   */
   * Sets the max size sent to the remote endpoint.
  /**


  void setDecompressorRegistry(DecompressorRegistry decompressorRegistry);
   * that they can better diagnose the cause of the error.
 * you may not use this file except in compliance with the License.
  /**
 * You may obtain a copy of the License at
   * @param listener non-{@code null} listener of stream events

package io.grpc.internal;
 * <p>An implementation doesn't need to be thread-safe. All methods are expected to execute quickly.
   *
   * sent or received, however it may still be possible to receive buffered messages for a brief
 * Unless required by applicable law or agreed to in writing, software

  Attributes getAttributes();
   */
   * after {@link #start}, but else is safe to be called at any time and multiple times and
  void setFullStreamDecompression(boolean fullStreamDecompression);
  /**
 */

   * #start}. If the transport does not support compression, this may do nothing.
   * Sets the max size accepted from the remote endpoint.
  void setMaxInboundMessageSize(int maxSize);
import io.grpc.Status;
   * period until {@link ClientStreamListener#closed} is called. This method may only be called
   * Abnormally terminates the stream. After calling this method, no further messages will be
 * distributed under the License is distributed on an "AS IS" BASIS,
   */
   * <p>This method should not throw any exceptions.
 *
   * Closes the local side of this stream and flushes any remaining messages. After this is called,
   * {@link #start}.
  /**
   * the stream up until {@link #start} is called.
  /**
   * the given {@link InsightBuilder}, in order to tell the user about the state of the stream so
  /**
 */

 *     http://www.apache.org/licenses/LICENSE-2.0
  /**

 * Licensed under the Apache License, Version 2.0 (the "License");

  /**
  void cancel(Status reason);
   * no further messages may be sent on this stream, but additional messages may be received until
   * Sets the registry to find a decompressor for the framer. May only be called before {@link
   * Override the default authority with {@code authority}. May only be called before {@link
