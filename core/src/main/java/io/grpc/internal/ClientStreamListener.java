     * The RPC may have been processed by the server.
     * The RPC is dropped (by load balancer).
   * further callbacks will be issued.

 */
   * @param trailers trailing metadata
   *
/** An observer of client-side stream events. */

 * Copyright 2014 The gRPC Authors
    DROPPED,
 * you may not use this file except in compliance with the License.
   *
     */
   * Called when the stream is fully closed. {@link
     */
import io.grpc.Status;

   * are not required to call this method if no header information is received, this would occur
     * The stream is closed even before anything leaves the client.
  void headersRead(Metadata headers);
    /**

import io.grpc.Metadata;
   */
   * <p>This method should return quickly, as the same thread may be used to process other streams.
  }
}
 * Licensed under the Apache License, Version 2.0 (the "License");
    MISCARRIED
     * Some part of the RPC may have been sent, but the server has guaranteed it didn't process any
  enum RpcProgress {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  /**
   */
    REFUSED,
   *
   * @param status details about the remote closure
   * when a stream immediately terminates with an error and only
     */
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
    /**
    /**
    PROCESSED,
  /**
   * Called upon receiving all header information from the remote end-point. Note that transports
 * See the License for the specific language governing permissions and
   * to have been sent from the remote server. Any other status code may have been caused by
   * @param rpcProgress RPC progress when client stream listener is closed
 * Unless required by applicable law or agreed to in writing, software
   * @param headers the fully buffered received headers.
public interface ClientStreamListener extends StreamListener {

    /**
/*
 *     http://www.apache.org/licenses/LICENSE-2.0
   * abnormal stream termination. This is guaranteed to always be the final call on a listener. No
package io.grpc.internal;
   *
 * limitations under the License.
   * {@link #closed(io.grpc.Status, RpcProgress, Metadata)} is called.
 *
 * You may obtain a copy of the License at
   * io.grpc.Status.Code#OK} is the only status code that is guaranteed
  void closed(Status status, RpcProgress rpcProgress, Metadata trailers);
  /**
   * The progress of the RPC when client stream listener is closed.
     * part of the RPC.
   * <p>This method should return quickly, as the same thread may be used to process other streams.
   */
     */
 *
