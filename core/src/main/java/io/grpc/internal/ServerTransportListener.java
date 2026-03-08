 * you may not use this file except in compliance with the License.
import io.grpc.Metadata;
   * @param stream the newly created stream.
 */
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Licensed under the Apache License, Version 2.0 (the "License");
   * @param method the fully qualified method name being called on the server.
/*
import io.grpc.Attributes;
 *
   */
package io.grpc.internal;

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
   *
 * the transport thread.

  void transportTerminated();
  /**
   * @param headers containing metadata for the call.
   * Called when a new stream was created by the remote client.
   * @return the effective transport attributes that is used as the basis of call attributes
   *
   * @param attributes transport attributes
 *
}
  void streamCreated(ServerStream stream, String method, Metadata headers);
  Attributes transportReady(Attributes attributes);
 * Unless required by applicable law or agreed to in writing, software
 */
 * See the License for the specific language governing permissions and

 * Copyright 2014 The gRPC Authors

   * The transport completed shutting down. All resources have been released.
  /**

  /**
   * The transport has finished all handshakes and is ready to process streams.
 * A observer of a server-side transport for stream creation events. Notifications must occur from
 * distributed under the License is distributed on an "AS IS" BASIS,
   */
 * limitations under the License.
   */
public interface ServerTransportListener {
 * You may obtain a copy of the License at
   *
/**
