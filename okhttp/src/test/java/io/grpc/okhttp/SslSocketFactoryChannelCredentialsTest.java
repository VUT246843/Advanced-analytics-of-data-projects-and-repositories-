 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * Copyright 2020 The gRPC Authors
}
import static com.google.common.truth.Truth.assertThat;

 *     http://www.apache.org/licenses/LICENSE-2.0
package io.grpc.okhttp;

 * distributed under the License is distributed on an "AS IS" BASIS,

 *
  @Test
import static org.mockito.Mockito.mock;
import javax.net.ssl.SSLSocketFactory;
/*
        SslSocketFactoryChannelCredentials.create(mock(SSLSocketFactory.class));
import io.grpc.ChannelCredentials;
  }
 * You may obtain a copy of the License at
 * Licensed under the Apache License, Version 2.0 (the "License");
import org.junit.runners.JUnit4;
public class SslSocketFactoryChannelCredentialsTest {

 * Unless required by applicable law or agreed to in writing, software
 */
import org.junit.Test;
    assertThat(sslSocketFactoryCreds.withoutBearerTokens()).isEqualTo(sslSocketFactoryCreds);
@RunWith(JUnit4.class)
 *
 * limitations under the License.
 * you may not use this file except in compliance with the License.
    ChannelCredentials sslSocketFactoryCreds =
import org.junit.runner.RunWith;
/** Tests for {@link SslSocketFactoryChannelCredentials}. */
  public void withoutBearTokenGivesItself() {
