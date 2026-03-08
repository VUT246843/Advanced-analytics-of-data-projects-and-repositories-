 * Licensed under the Apache License, Version 2.0 (the "License");
   * @return a listener for stream creation events on the transport.
 * limitations under the License.

 * distributed under the License is distributed on an "AS IS" BASIS,
 *
   * The server is shutting down. No new transports will be processed, but existing transports may
 * you may not use this file except in compliance with the License.

   */
  /**
package io.grpc.internal;
 */
 * A listener to a server for transport creation events. The listener need not be thread-safe, so
 */
 * You may obtain a copy of the License at
  /**
/**
   * Called upon the establishment of a new client connection.
 * See the License for the specific language governing permissions and
   * resources have been released.
 * notifications must be properly synchronized externally.
public interface ServerListener {
 * Unless required by applicable law or agreed to in writing, software
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

/*
 * Copyright 2014 The gRPC Authors
   * @param transport the new transport to be observed.
   *
  ServerTransportListener transportCreated(ServerTransport transport);
}
   */
   * continue. Shutdown is only caused by a call to {@link InternalServer#shutdown()}. All
  void serverShutdown();
 *
 *

 *     http://www.apache.org/licenses/LICENSE-2.0
