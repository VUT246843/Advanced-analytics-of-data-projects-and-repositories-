 * Unless required by applicable law or agreed to in writing, software
      }

import org.junit.Test;
  @Test
 */
 * limitations under the License.
      @Override
    ChannelCredentials choice = ChoiceChannelCredentials.create(creds1, creds2);
/** Tests for {@link ChoiceChannelCredentials}. */
import org.junit.runner.RunWith;
      public ChannelCredentials withoutBearerTokens() {
    final ChannelCredentials creds1WithoutToken = mock(ChannelCredentials.class);
    ChannelCredentials choiceWithouToken = choice.withoutBearerTokens();
 * you may not use this file except in compliance with the License.
        .containsExactly(creds1WithoutToken, creds2WithoutToken);
import static org.mockito.Mockito.mock;
  public void withoutBearTokenGivesChoiceOfCredsWithoutToken() {
 * distributed under the License is distributed on an "AS IS" BASIS,
      }
    assertThat(((ChoiceChannelCredentials) choiceWithouToken).getCredentialsList())
      public ChannelCredentials withoutBearerTokens() {
    final ChannelCredentials creds2WithoutToken = mock(ChannelCredentials.class);
 * Licensed under the Apache License, Version 2.0 (the "License");
/*
 *     http://www.apache.org/licenses/LICENSE-2.0
@RunWith(JUnit4.class)
public class ChoiceChannelCredentialsTest {
    assertThat(choiceWithouToken).isInstanceOf(ChoiceChannelCredentials.class);
 * You may obtain a copy of the License at
        return creds1WithoutToken;

 *
import org.junit.runners.JUnit4;
      @Override
    };
        return creds2WithoutToken;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
import static com.google.common.truth.Truth.assertThat;
 *
 * Copyright 2020 The gRPC Authors

 *
    ChannelCredentials creds1 = new ChannelCredentials() {

}
  }
package io.grpc;
    ChannelCredentials creds2 = new ChannelCredentials() {
    };
