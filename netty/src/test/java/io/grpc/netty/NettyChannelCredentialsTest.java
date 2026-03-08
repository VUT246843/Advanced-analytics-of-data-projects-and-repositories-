        NettyChannelCredentials.create(mock(ClientFactory.class));
/*
import org.junit.Test;
 * limitations under the License.

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
 * you may not use this file except in compliance with the License.
  public void withoutBearTokenGivesItself() {
import org.junit.runners.JUnit4;
import org.junit.runner.RunWith;
import static org.mockito.Mockito.mock;
 * distributed under the License is distributed on an "AS IS" BASIS,
 * You may obtain a copy of the License at
    ChannelCredentials nettyChannelCreds =
 * Copyright 2020 The gRPC Authors
 *

 * See the License for the specific language governing permissions and
package io.grpc.netty;
 * Licensed under the Apache License, Version 2.0 (the "License");
public class NettyChannelCredentialsTest {
  @Test
}
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.ChannelCredentials;
@RunWith(JUnit4.class)
import static com.google.common.truth.Truth.assertThat;


/** Tests for {@link NettyChannelCredentials}. */
 */
 *     http://www.apache.org/licenses/LICENSE-2.0
    assertThat(nettyChannelCreds.withoutBearerTokens()).isEqualTo(nettyChannelCreds);
  }
 *
import io.grpc.netty.ProtocolNegotiator.ClientFactory;
