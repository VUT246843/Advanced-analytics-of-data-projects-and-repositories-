 *
      }
  @Test
  }
import org.junit.runner.RunWith;
    fail("ServiceLoader unable to load NettyChannelProvider");
  @Test
package io.grpc.netty;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;
  @Test
  }

import io.grpc.TlsChannelCredentials;

    assertThat(provider.builderForTarget("localhost:443")).isInstanceOf(NettyChannelBuilder.class);
  }
import io.grpc.ManagedChannelProvider.NewChannelBuilderResult;
 * See the License for the specific language governing permissions and
  @Test
      if (current instanceof NettyChannelProvider) {
  public void provided() {
    assertThat(result.getError()).contains("FAKE");
    NewChannelBuilderResult result = provider.newChannelBuilder("localhost:443",
import io.grpc.ManagedChannelRegistryAccessor;
public class NettyChannelProviderTest {
  private NettyChannelProvider provider = new NettyChannelProvider();
    fail("Hard coded unable to load NettyChannelProvider");
    assertSame(NettyChannelBuilder.class, provider.builderForAddress("localhost", 443).getClass());
 * Copyright 2015 The gRPC Authors
 * Unless required by applicable law or agreed to in writing, software
/** Unit tests for {@link NettyChannelProvider}. */
 * Licensed under the Apache License, Version 2.0 (the "License");
    for (ManagedChannelProvider current
  }
    }
    assertThat(result.getChannelBuilder()).isInstanceOf(NettyChannelBuilder.class);
        : InternalServiceProviders.getCandidatesViaServiceLoader(
 *

 * limitations under the License.
        provider.newChannelBuilder("localhost:443", TlsChannelCredentials.create());
    for (Class<?> current : ManagedChannelRegistryAccessor.getHardCodedClasses()) {

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    NewChannelBuilderResult result =
      if (current == NettyChannelProvider.class) {
import org.junit.runners.JUnit4;

  public void providedHardCoded() {
 * You may obtain a copy of the License at
    assertTrue(provider.isAvailable());
    }
  public void builderForTarget() {
            ManagedChannelProvider.class, getClass().getClassLoader())) {
}
import static org.junit.Assert.assertEquals;
  @Test

  public void newChannelBuilder_fail() {
import static org.junit.Assert.assertSame;
import org.junit.Test;
 */
import io.grpc.InternalServiceProviders;

 *


  }
        TlsChannelCredentials.newBuilder().requireFakeFeature().build());
 * you may not use this file except in compliance with the License.
import static com.google.common.truth.Truth.assertThat;
  public void basicMethods() {
  public void newChannelBuilder_success() {
 * distributed under the License is distributed on an "AS IS" BASIS,
        return;
        return;
  }
  @Test
  @Test
    assertEquals(5, provider.priority());

@RunWith(JUnit4.class)
      }
  public void builderIsANettyBuilder() {
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
import io.grpc.ManagedChannelProvider;
/*
