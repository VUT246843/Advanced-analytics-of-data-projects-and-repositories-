/*
}
package io.grpc.internal;
 * Copyright 2025 The gRPC Authors
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
public interface DisconnectError {
 * distributed under the License is distributed on an "AS IS" BASIS,
 * you may not use this file except in compliance with the License.
   *
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
   */
 *

/**
 *     http://www.apache.org/licenses/LICENSE-2.0
import javax.annotation.concurrent.Immutable;
  /**
 */

 * limitations under the License.
  String toErrorString();
 * You may obtain a copy of the License at
@Immutable
 * Unless required by applicable law or agreed to in writing, software
 * See the License for the specific language governing permissions and
 */
 * Represents the reason for a subchannel disconnection.
   * Returns the string representation suitable for use as an error tag.

 * dynamic ones.
 * Implementations are either the SimpleDisconnectError enum or the GoAwayDisconnectError class for
   * @return The formatted error tag string.
