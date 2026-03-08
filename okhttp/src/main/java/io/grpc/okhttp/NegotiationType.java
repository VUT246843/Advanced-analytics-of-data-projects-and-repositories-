 * See the License for the specific language governing permissions and
 * limitations under the License.

 *     OkHttpChannelBuilder#useTransportSecurity()} directly rather than {@link
/**
  /**


 */
public enum NegotiationType {
package io.grpc.okhttp;
   */
  /**
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Unless required by applicable law or agreed to in writing, software
 *
 *
  TLS,
 *     http://www.apache.org/licenses/LICENSE-2.0
   * Just assume the connection is plaintext (non-SSL) and the remote endpoint supports HTTP/2
 * Identifies the negotiation used for starting up HTTP/2.
   */
   * Uses TLS ALPN/NPN negotiation, assumes an SSL connection.
 */
 * You may obtain a copy of the License at
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
@Deprecated
}
 * @deprecated use {@link OkHttpChannelBuilder#usePlaintext()} or {@link
 *
   * directly without an upgrade.
/*
 * you may not use this file except in compliance with the License.
 *     OkHttpChannelBuilder#negotiationType(NegotiationType)}.
 * Copyright 2015 The gRPC Authors
  PLAINTEXT
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
