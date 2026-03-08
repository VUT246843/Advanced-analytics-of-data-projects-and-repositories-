    SingleTokenFetcher.setAccessToken(TOKEN);
  @Test
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import java.util.Optional;
  private static final String TOKEN = "token";

  }
    assertThat(manager.get().getToken(IDENTITY)).isEqualTo(TOKEN);
 *
import org.junit.runner.RunWith;
    Optional<AccessTokenManager> manager = AccessTokenManager.create();
    SingleTokenFetcher.setAccessToken(TOKEN);
    assertThat(SingleTokenFetcher.create()).isEmpty();
    Optional<AccessTokenManager> manager = AccessTokenManager.create();
/*

import org.junit.runners.JUnit4;

 *     http://www.apache.org/licenses/LICENSE-2.0
 * Unless required by applicable law or agreed to in writing, software
 * limitations under the License.
  public void tearDown() {
    assertThat(AccessTokenManager.create()).isEmpty();
    assertThat(manager).isPresent();
import org.junit.Test;
 * You may obtain a copy of the License at
    assertThat(manager.get().getToken(IDENTITY)).isEqualTo(TOKEN);
 *
  public void setUp() {

    SingleTokenFetcher.setAccessToken(originalAccessToken);

    originalAccessToken = SingleTokenFetcher.getAccessToken();
  public void getToken_noEnvironmentVariable() throws Exception {

 * See the License for the specific language governing permissions and
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
  public void create_success() throws Exception {
import org.junit.After;
  private static final S2AIdentity IDENTITY = S2AIdentity.fromSpiffeId("spiffe_id");
  @Test
}


 *
 */

import org.junit.Before;
  @Test
 * Copyright 2024 The gRPC Authors
 * Licensed under the Apache License, Version 2.0 (the "License");
import static com.google.common.truth.Truth.assertThat;
  @After
    assertThat(manager.get().getDefaultToken()).isEqualTo(TOKEN);
  }
  }
public final class SingleTokenAccessTokenManagerTest {
  public void create_noEnvironmentVariable() throws Exception {
  @Before
  public void getToken_success() throws Exception {
package io.grpc.s2a.internal.handshaker.tokenmanager;
@RunWith(JUnit4.class)
    SingleTokenFetcher.setAccessToken(null);
    assertThat(manager).isPresent();

  private String originalAccessToken;
    Optional<AccessTokenManager> manager = AccessTokenManager.create();
  }
  public void getDefaultToken_success() throws Exception {
  @Test
    SingleTokenFetcher.setAccessToken(TOKEN);
import io.grpc.s2a.internal.handshaker.S2AIdentity;
 * you may not use this file except in compliance with the License.
  }
  @Test

  }
    assertThat(manager).isPresent();

