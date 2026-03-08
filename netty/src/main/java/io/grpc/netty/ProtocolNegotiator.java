
 *
import java.util.concurrent.Executor;
  /**
    ProtocolNegotiator newNegotiator(ObjectPool<? extends Executor> offloadExecutorPool);
 * You may obtain a copy of the License at
}
 */
     * @param offloadExecutorPool an executor pool for time-consuming tasks
/**
interface ProtocolNegotiator {

   * returned by {@link #newHandler} can outlive their parent negotiator on server-side, but not
  }
  ChannelHandler newHandler(GrpcHttp2ConnectionHandler grpcHandler);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   */

   */


   * Releases resources held by this negotiator. Called when the Channel transitions to terminated
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
  /**
   * successfully, the provided handler is installed. Must call {@code
import io.grpc.internal.ObjectPool;
   */
/*
 * See the License for the specific language governing permissions and
    /** Creates a new negotiator. */
     *
    /**
     */
import io.netty.util.AsciiString;
   * or when InternalServer is shutdown (depending on client or server). That means handlers
    /** Returns the implicit port to use if no port was specified explicitly by the user. */

   * Creates a new handler to control the protocol negotiation. Once the negotiation has completed
    ProtocolNegotiator newNegotiator();
    int getDefaultPort();
package io.grpc.netty;
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 * An class that provides a Netty handler to control protocol negotiation.
  }
     * Creates a new negotiator.
  /**
 * Copyright 2015 The gRPC Authors
  AsciiString scheme();
import io.netty.channel.ChannelHandler;
   * grpcHandler.onHandleProtocolNegotiationCompleted()} at certain point if the negotiation has
 * limitations under the License.
 *

   * on client-side.
  interface ClientFactory {
 */

 * Unless required by applicable law or agreed to in writing, software
  void close();
  interface ServerFactory {
 * distributed under the License is distributed on an "AS IS" BASIS,
   * completed successfully.

   * The HTTP/2 scheme to be used when sending {@code HEADERS}.

