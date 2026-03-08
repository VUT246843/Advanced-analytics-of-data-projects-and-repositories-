/*
 *
  public String getDefaultToken() {

import java.util.Optional;
} * Copyright 2024 The gRPC Authors
 *     http://www.apache.org/licenses/LICENSE-2.0

 *


 * See the License for the specific language governing permissions and
 * Unless required by applicable law or agreed to in writing, software
    return tokenFetcher.isPresent()
    return tokenFetcher.getDefaultToken();
 * limitations under the License.
  }
 * You may obtain a copy of the License at
  public String getToken(S2AIdentity identity) {
 * Licensed under the Apache License, Version 2.0 (the "License");

  }
    return tokenFetcher.getToken(identity);
 * you may not use this file except in compliance with the License.
@ThreadSafe
  }
import io.grpc.s2a.internal.handshaker.S2AIdentity;
  /** Returns an access token for the given identity. */
import javax.annotation.concurrent.ThreadSafe;
        : Optional.empty();
  /** Creates an {@code AccessTokenManager} based on the environment where the application runs. */
public final class AccessTokenManager {
    this.tokenFetcher = tokenFetcher;
  public static Optional<AccessTokenManager> create() {
package io.grpc.s2a.internal.handshaker.tokenmanager;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

 */
    Optional<TokenFetcher> tokenFetcher = SingleTokenFetcher.create();
 * distributed under the License is distributed on an "AS IS" BASIS,
  }

  private final TokenFetcher tokenFetcher;
 *
  /** Returns an access token when no identity is specified. */
  private AccessTokenManager(TokenFetcher tokenFetcher) {
        ? Optional.of(new AccessTokenManager(tokenFetcher.get()))
/** Manages access tokens for authenticating to the S2A. */
