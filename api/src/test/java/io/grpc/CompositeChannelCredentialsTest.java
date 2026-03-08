 *
import org.junit.runners.JUnit4;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      @Override
@RunWith(JUnit4.class)
 * See the License for the specific language governing permissions and

 * Copyright 2020 The gRPC Authors
  public void withoutBearTokenGivesCredsWithoutCallCreds() {
}
package io.grpc;
    ChannelCredentials channelChreds = new ChannelCredentials() {
    };

      }
public class CompositeChannelCredentialsTest {
 * You may obtain a copy of the License at
 *     http://www.apache.org/licenses/LICENSE-2.0
import org.junit.Test;
      public ChannelCredentials withoutBearerTokens() {


    CallCredentials callCreds = mock(CallCredentials.class);
/** Tests for {@link CompositeChannelCredentials}. */
    assertThat(comp.withoutBearerTokens()).isEqualTo(channelChreds);
  }
 * Unless required by applicable law or agreed to in writing, software
        return this;
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
import org.junit.runner.RunWith;
  @Test
 *
 * limitations under the License.
    ChannelCredentials comp = CompositeChannelCredentials.create(channelChreds, callCreds);
import static com.google.common.truth.Truth.assertThat;
/*
 *
import static org.mockito.Mockito.mock;
 */
 * distributed under the License is distributed on an "AS IS" BASIS,
