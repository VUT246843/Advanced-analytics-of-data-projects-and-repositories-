import org.junit.Before;
 * you may not use this file except in compliance with the License.
    S2AIdentity fakeIdentity = S2AIdentity.fromSpiffeId("fake-spiffe-id");
public final class GetAuthenticationMechanismsTest {
import java.util.Optional;

  public void getAuthMechanisms_emptyIdentity_success() {
  public void getAuthMechanisms_nonEmptyIdentity_success() {
  @Before
import org.junit.AfterClass;
                    .build()));
 
  private static final String TOKEN = "access_token";
    originalAccessToken = SingleTokenFetcher.getAccessToken();
 * See the License for the specific language governing permissions and
        .isEqualTo(
    expect
  }
  public static void tearDownClass() {
 * You may obtain a copy of the License at
                    .setToken("access_token")
}
    SingleTokenFetcher.setAccessToken(originalAccessToken);
    expect
  @Test
 * Unless required by applicable law or agreed to in writing, software
 * limitations under the License.


                    .setIdentity(fakeIdentity.getIdentity())
            Optional.of(AuthenticationMechanism.newBuilder().setToken("access_token").build()));
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        .that(GetAuthenticationMechanisms.getAuthMechanism(Optional.of(fakeIdentity), tokenManager))
  private Optional<AccessTokenManager> tokenManager;

  @Test
/*
  @BeforeClass
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
import org.junit.BeforeClass;
    tokenManager = AccessTokenManager.create();
    SingleTokenFetcher.setAccessToken(TOKEN);
/** Unit tests for {@link GetAuthenticationMechanisms}. */
package io.grpc.s2a.internal.handshaker;
import org.junit.runners.JUnit4;
import com.google.common.truth.Expect;

  @Rule public final Expect expect = Expect.create();

import org.junit.Test;
import org.junit.runner.RunWith;
 */
import io.grpc.s2a.internal.handshaker.tokenmanager.SingleTokenFetcher;
  public void setUp() {
                AuthenticationMechanism.newBuilder()
 *
 *
  private static String originalAccessToken;
import com.google.s2a.proto.v2.AuthenticationMechanism;
  }
 * Copyright 2024 The gRPC Authors
  }
  }
  }
    // Set the token that the client will use to authenticate to the S2A.
        .that(GetAuthenticationMechanisms.getAuthMechanism(Optional.empty(), tokenManager))
        .isEqualTo(
 *     http://www.apache.org/licenses/LICENSE-2.0
 * distributed under the License is distributed on an "AS IS" BASIS,
            Optional.of(
import io.grpc.s2a.internal.handshaker.tokenmanager.AccessTokenManager;
import org.junit.Rule;

@RunWith(JUnit4.class)
  @AfterClass
import io.grpc.s2a.internal.handshaker.S2AIdentity;
  public static void setUpClass() {
