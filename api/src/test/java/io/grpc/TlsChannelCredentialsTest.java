 *
 * you may not use this file except in compliance with the License.
 *


@RunWith(JUnit4.class)
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Test
/** Tests for {@link TlsChannelCredentials}. */
 * limitations under the License.
public class TlsChannelCredentialsTest {

 * See the License for the specific language governing permissions and
import static com.google.common.truth.Truth.assertThat;
/*
 */
import org.junit.runners.JUnit4;
}
import org.junit.Test;
  }

    ChannelCredentials tlsCreds = TlsChannelCredentials.create();
 *
 * Unless required by applicable law or agreed to in writing, software
import org.junit.runner.RunWith;
 * You may obtain a copy of the License at
package io.grpc;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertThat(tlsCreds.withoutBearerTokens()).isEqualTo(tlsCreds);
 * Licensed under the Apache License, Version 2.0 (the "License");
  public void withoutBearTokenGivesItself() {
 * Copyright 2020 The gRPC Authors
 * distributed under the License is distributed on an "AS IS" BASIS,
