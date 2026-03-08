    return token;
  private static final String ENVIRONMENT_VARIABLE = "S2A_ACCESS_TOKEN";
  }
   * Creates a {@code SingleTokenFetcher} from {@code ENVIRONMENT_VARIABLE}, and returns an empty
  }
  @VisibleForTesting

 * you may not use this file except in compliance with the License.
  }
 * See the License for the specific language governing permissions and

    accessToken = token;
  private final String token;
    return Optional.ofNullable(accessToken).map(SingleTokenFetcher::new);
  private SingleTokenFetcher(String token) {
 */
  }
    return accessToken;
 * Unless required by applicable law or agreed to in writing, software
 * You may obtain a copy of the License at
  public static Optional<TokenFetcher> create() {
/*
 * limitations under the License.

   * {@code Optional} instance if the token could not be fetched.
import com.google.common.annotations.VisibleForTesting;
   */
 *
    return token;


/** Fetches a single access token via an environment variable. */
 * Copyright 2024 The gRPC Authors
  @VisibleForTesting
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
  private static String accessToken = System.getenv(ENVIRONMENT_VARIABLE);
  public String getDefaultToken() {
 *

@SuppressWarnings("NonFinalStaticField")
 * distributed under the License is distributed on an "AS IS" BASIS,
    this.token = token;
}
  /**
 *
  }
  public static void setAccessToken(String token) {

 *     http://www.apache.org/licenses/LICENSE-2.0

package io.grpc.s2a.internal.handshaker.tokenmanager;
import java.util.Optional;
  @Override

import io.grpc.s2a.internal.handshaker.S2AIdentity;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public String getToken(S2AIdentity identity) {
  @Override
  public static String getAccessToken() {

public final class SingleTokenFetcher implements TokenFetcher {
