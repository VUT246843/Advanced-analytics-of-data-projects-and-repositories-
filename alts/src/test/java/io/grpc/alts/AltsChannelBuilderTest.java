
 * See the License for the specific language governing permissions and
package io.grpc.alts;
import static com.google.common.truth.Truth.assertThat;
    AltsChannelBuilder builder =
 */
    ProtocolNegotiator protocolNegotiator = builder.getProtocolNegotiatorForTest();
 *
 * you may not use this file except in compliance with the License.
import org.junit.runner.RunWith;
    assertThat(protocolNegotiator).isNotNull();
        .isEqualTo("ClientAltsProtocolNegotiator");
 * limitations under the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        AltsChannelBuilder.forTarget("localhost:8080").enableUntrustedAltsForTesting();
/*
  public void buildsNettyChannel() {

  @Test
    assertThat(protocolNegotiator.getClass().getSimpleName())
  }

public final class AltsChannelBuilderTest {
 * Copyright 2018 The gRPC Authors
 * Unless required by applicable law or agreed to in writing, software


import io.grpc.netty.InternalProtocolNegotiator.ProtocolNegotiator;
 * Licensed under the Apache License, Version 2.0 (the "License");
 * distributed under the License is distributed on an "AS IS" BASIS,
import org.junit.runners.JUnit4;
 *     http://www.apache.org/licenses/LICENSE-2.0
 * You may obtain a copy of the License at
@RunWith(JUnit4.class)
    // Avoids exposing this class
 *
 *

}
import org.junit.Test;
