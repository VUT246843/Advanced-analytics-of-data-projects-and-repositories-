
 * limitations under the License.
   * Uses TLS ALPN/NPN negotiation, assumes an SSL connection.
/*
  /**
 *
public enum NegotiationType {
   */
/**
 * Identifies the negotiation used for starting up HTTP/2.
import io.grpc.ExperimentalApi;

 * Licensed under the Apache License, Version 2.0 (the "License");
}
 */
  PLAINTEXT
 *     http://www.apache.org/licenses/LICENSE-2.0
   * Use the HTTP UPGRADE protocol for a plaintext (non-SSL) upgrade from HTTP/1.1 to HTTP/2.

   */
  TLS,
 * you may not use this file except in compliance with the License.
  /**
 * Unless required by applicable law or agreed to in writing, software
 *
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/1784")
 * You may obtain a copy of the License at
  PLAINTEXT_UPGRADE,

 * distributed under the License is distributed on an "AS IS" BASIS,
   */
 *
   * directly without an upgrade.
  /**

   * Just assume the connection is plaintext (non-SSL) and the remote endpoint supports HTTP/2
 * See the License for the specific language governing permissions and
 * Copyright 2014 The gRPC Authors
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 */
package io.grpc.netty;
