/*
@ThreadSafe
  boolean shouldThrottle();
  void registerBackendResponse(boolean throttled);

   * shouldThrottle.
 * Unless required by applicable law or agreed to in writing, software
   * Registers a response received from the backend for a request allowed by shouldThrottle. This
 * Licensed under the Apache License, Version 2.0 (the "License");
  /**
 * you may not use this file except in compliance with the License.
   * Checks if a given request should be throttled by the client. This should be called for every

}
   * should be called for every response received from the backend (i.e., once for each request for
 * See the License for the specific language governing permissions and
   * @param throttled specifies whether the request was throttled by the backend.
/**
 * Copyright 2020 The gRPC Authors
 */
   */
 * distributed under the License is distributed on an "AS IS" BASIS,
  /**
 * A strategy for deciding when to throttle requests at the client.
 * You may obtain a copy of the License at
   *

   * request before allowing it to hit the network. If the returned value is true, the request
 *
   * should be aborted immediately (as if it had been throttled by the server).

   */
 *
   * which ShouldThrottle returned false). This updates the internal statistics used by
package io.grpc.rls;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

 *
 *     http://www.apache.org/licenses/LICENSE-2.0
   * <p>This updates internal state and should be called exactly once for each request.
 */
 * limitations under the License.
   *
interface Throttler {
import javax.annotation.concurrent.ThreadSafe;
