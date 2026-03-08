}
package io.grpc.internal;
 * Copyright 2014 The gRPC Authors

 * See the License for the specific language governing permissions and
 * distributed under the License is distributed on an "AS IS" BASIS,
public interface ServerStreamListener extends StreamListener {
import io.grpc.Status;
  /**
   * guaranteed to always be the final call on a listener. No further callbacks will be issued.
 *

/*
 * Unless required by applicable law or agreed to in writing, software
 * Licensed under the Apache License, Version 2.0 (the "License");
   * <p>This method should return quickly, as the same thread may be used to process other streams.

  void halfClosed();
 */
 * You may obtain a copy of the License at

   * Called when the remote side of the transport gracefully closed, indicating the client had no
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   */
 *
   * io.grpc.Status.Code#OK} implies normal termination of the stream.
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
   * status is always library-generated and only is concerned with transport-level stream shutdown
   *
   * @param status details about the remote closure
/** An observer of server-side stream events. */
   * (the call itself may have had a failing status, but if the stream terminated cleanly with the
   */
   * Any other value implies abnormal termination. Since clients cannot send status, the passed
   * <p>This method should return quickly, as the same thread may be used to process other streams.
   * more data to send. No further messages will be received on the stream.
   *
   *
 * you may not use this file except in compliance with the License.
 * limitations under the License.
   * status appearing to have been sent, then the passed status here would be {@code OK}). This is
  void closed(Status status);
   * Called when the stream is fully closed. A status code of {@link
  /**
