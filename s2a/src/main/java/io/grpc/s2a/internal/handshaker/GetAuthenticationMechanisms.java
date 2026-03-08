 * Unless required by applicable law or agreed to in writing, software
 * You may obtain a copy of the License at
              AuthenticationMechanism.newBuilder()
final class GetAuthenticationMechanisms {
   */
   * @param tokenManager the token manager to use for fetching tokens.
 * See the License for the specific language governing permissions and
import com.google.errorprone.annotations.Immutable;

                  .setToken(manager.getToken(localIdentity.get()))
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    if (!localIdentity.isPresent()) {
      return Optional.of(
 *
                  .build());
    }
@Immutable
   * @return an {@link AuthenticationMechanism} for the given local identity.
import io.grpc.s2a.internal.handshaker.tokenmanager.AccessTokenManager;
 *
 * limitations under the License.
 * you may not use this file except in compliance with the License.
      return Optional.empty();
  static Optional<AuthenticationMechanism> getAuthMechanism(Optional<S2AIdentity> localIdentity,

 *
    AccessTokenManager manager = tokenManager.get();
      Optional<AccessTokenManager> tokenManager) {
    if (!tokenManager.isPresent()) {
/*
}    // If no identity is provided, fetch the default access token and DO NOT attach an identity
 * Licensed under the Apache License, Version 2.0 (the "License");
              AuthenticationMechanism.newBuilder().setToken(manager.getDefaultToken()).build());
    // to the request.
   * Retrieves the authentication mechanism for a given local identity.
      // Fetch an access token for the provided identity.
import com.google.s2a.proto.v2.AuthenticationMechanism;
  }
 *     http://www.apache.org/licenses/LICENSE-2.0


 * Copyright 2024 The gRPC Authors
  static final Optional<AccessTokenManager> TOKEN_MANAGER = AccessTokenManager.create();
   *
   * @param localIdentity the identity for which to fetch a token.
import io.grpc.s2a.internal.handshaker.S2AIdentity;
 */
  /**
    }
/** Retrieves the authentication mechanism for a given local identity. */
  private GetAuthenticationMechanisms() {}
 * distributed under the License is distributed on an "AS IS" BASIS,
import java.util.Optional;
      return Optional.of(

package io.grpc.s2a.internal.handshaker;
    } else {
                  .setIdentity(localIdentity.get().getIdentity())
