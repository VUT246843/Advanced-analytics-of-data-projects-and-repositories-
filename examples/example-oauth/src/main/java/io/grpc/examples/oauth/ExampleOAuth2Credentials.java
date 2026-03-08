   * implementation will contact the authorization server to get an access
 * Unless required by applicable law or agreed to in writing, software
import java.time.Instant;
 * you may not use this file except in compliance with the License.
   * fresh access and refresh tokens from the authorization server.
 * will maintain a refresh token and use it to exchange it for a new
import java.util.Date;
    super(new AccessToken(Constant.ACCESS_TOKEN + ":" + clientId,
package io.grpc.examples.oauth;
  public AccessToken refreshAccessToken() throws IOException {

      throw new IOException("No existing token found");
  public ExampleOAuth2Credentials(String clientId) {
  }
    String tokenValue = accessToken.getTokenValue();

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import java.io.IOException;
}
   */
import com.google.auth.oauth2.AccessToken;

    }
/*
 *
 * See the License for the specific language governing permissions and
   *
public class ExampleOAuth2Credentials extends OAuth2Credentials {


 *
   */
 * Copyright 2023 The gRPC Authors
   * token and a refresh token.
 */
  @Override
  /**
        new Date()));
    AccessToken accessToken = getAccessToken();
   * Creates an access token using the passed in clientId. A real
  /**
 * limitations under the License.
    if (accessToken == null) {
 * Subclass of {@link OAuth2Credentials } with a simple implementation of
 * Licensed under the Apache License, Version 2.0 (the "License");
 * access token from the authorization server.
 * distributed under the License is distributed on an "AS IS" BASIS,
 * {@link OAuth2Credentials#refreshAccessToken()}. A real implementation
 */
 * You may obtain a copy of the License at
/**
import com.google.auth.oauth2.OAuth2Credentials;
  }
    return new AccessToken(tokenValue + ":" + Constant.REFRESH_SUFFIX,
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
        Date.from((Instant.now().plusSeconds(120))));

   * Refreshes access token by simply appending ":+1" to the previous value.
   * A real implementation will use the existing refresh token to get
