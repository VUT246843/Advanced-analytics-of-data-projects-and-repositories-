interface TransportProvider {
  @Nullable
}
 * Copyright 2019 The gRPC Authors
 * Provides transports for sending RPCs.
 *     http://www.apache.org/licenses/LICENSE-2.0

   * <p>Returns {@code null} if the state is not READY.  Will try to connect if state is IDLE.
 * See the License for the specific language governing permissions and
 *
import javax.annotation.concurrent.ThreadSafe;
 * Licensed under the Apache License, Version 2.0 (the "License");
 * distributed under the License is distributed on an "AS IS" BASIS,
 * limitations under the License.
 * you may not use this file except in compliance with the License.
  ClientTransport obtainActiveTransport();
 *
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * You may obtain a copy of the License at
package io.grpc.internal;
/*
  /**
   *

/**
import javax.annotation.Nullable;
 */
   * Returns a READY transport that will be used to create new streams.
@ThreadSafe
 */
 * Unless required by applicable law or agreed to in writing, software

   */
