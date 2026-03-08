

 * Copyright 2025 The gRPC Authors
 * Represents a fixed, static reason for disconnection.
  SOCKET_ERROR("socket error"),
}
  /**
  /**
 *
public enum SimpleDisconnectError implements DisconnectError {
  public String toErrorString() {

  UNKNOWN("unknown");
/**

   * Any socket error not covered by other specific disconnect errors.
 * Licensed under the Apache License, Version 2.0 (the "License");
   */
 * you may not use this file except in compliance with the License.
   * Connection was aborted (e.g., ECONNABORTED, WSAECONNABORTED).
  /**
import javax.annotation.concurrent.Immutable;
@Immutable

 * distributed under the License is distributed on an "AS IS" BASIS,
   * The subchannel was shut down for various reasons like parent channel shutdown,
   * A catch-all for any other unclassified reason.
   * from gRPC keepalives.
  }
   * idleness, or load balancing policy changes.
  SUBCHANNEL_SHUTDOWN("subchannel shutdown"),
  CONNECTION_ABORTED("connection aborted"),

  CONNECTION_TIMED_OUT("connection timed out"),
  SimpleDisconnectError(String errorTag) {
  /**
/*

 * Unless required by applicable law or agreed to in writing, software
 */
 * limitations under the License.
   */
   * Connection timed out (e.g., ETIMEDOUT, WSAETIMEDOUT), including closures
 */
  /**
  private final String errorTag;
  @Override

  /**
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

 * You may obtain a copy of the License at


   */
    return this.errorTag;
  CONNECTION_RESET("connection reset"),
 *
    this.errorTag = errorTag;
 *     http://www.apache.org/licenses/LICENSE-2.0
package io.grpc.internal;
 *
   */
 * See the License for the specific language governing permissions and
   */
   * Connection was reset (e.g., ECONNRESET, WSAECONNERESET).
  }
   */
