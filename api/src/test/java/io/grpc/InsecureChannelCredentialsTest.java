}
 *
  }
@RunWith(JUnit4.class)
import static com.google.common.truth.Truth.assertThat;
    ChannelCredentials insecureCreds = InsecureChannelCredentials.create();
 *     http://www.apache.org/licenses/LICENSE-2.0
  public void withoutBearTokenGivesItself() {
import org.junit.runner.RunWith;
/*
 *
package io.grpc;
public class InsecureChannelCredentialsTest {
 *
  @Test
 * Unless required by applicable law or agreed to in writing, software
 * limitations under the License.

import org.junit.Test;

 * you may not use this file except in compliance with the License.
    assertThat(insecureCreds.withoutBearerTokens()).isEqualTo(insecureCreds);
import org.junit.runners.JUnit4;

/** Tests for {@link InsecureChannelCredentials}. */
 * distributed under the License is distributed on an "AS IS" BASIS,

 * Copyright 2020 The gRPC Authors
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 */
 * You may obtain a copy of the License at
 * Licensed under the Apache License, Version 2.0 (the "License");
