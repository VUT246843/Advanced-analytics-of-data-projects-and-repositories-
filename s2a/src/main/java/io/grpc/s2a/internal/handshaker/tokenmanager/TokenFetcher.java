/*
 * Unless required by applicable law or agreed to in writing, software
 * You may obtain a copy of the License at
 *
package io.grpc.s2a.internal.handshaker.tokenmanager;
  /** Returns an access token for the given identity. */  
 * distributed under the License is distributed on an "AS IS" BASIS,
}

 *
 */
 *
  String getToken(S2AIdentity identity);
 * See the License for the specific language governing permissions and
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
interface TokenFetcher {
 * limitations under the License.

 * Copyright 2024 The gRPC Authors
/** Fetches tokens used to authenticate to S2A. */
  String getDefaultToken();

 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.s2a.internal.handshaker.S2AIdentity;
 * you may not use this file except in compliance with the License.
  /** Returns an access token when no identity is specified. */
 *     http://www.apache.org/licenses/LICENSE-2.0
