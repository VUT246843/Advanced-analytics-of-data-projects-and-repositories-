  }

 * distributed under the License is distributed on an "AS IS" BASIS,
    assertSame(OkHttpChannelBuilder.class, provider.builderForAddress("localhost", 443).getClass());
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  private OkHttpChannelProvider provider = new OkHttpChannelProvider();
      }
/*
        TlsChannelCredentials.newBuilder().requireFakeFeature().build());
  public void provided() {
 *
    assertThat(provider.builderForTarget("localhost:443")).isInstanceOf(OkHttpChannelBuilder.class);

    }

        return;
  public void newChannelBuilder_success() {
 * See the License for the specific language governing permissions and
package io.grpc.okhttp;
  @Test
      if (current == OkHttpChannelProvider.class) {
    }
  @Test
import io.grpc.InternalServiceProviders;
  @Test
      }
 * Licensed under the Apache License, Version 2.0 (the "License");
/** Unit tests for {@link OkHttpChannelProvider}. */
  @Test
        provider.newChannelBuilder("localhost:443", TlsChannelCredentials.create());
import org.junit.Test;
 * you may not use this file except in compliance with the License.
    NewChannelBuilderResult result =
import static com.google.common.truth.Truth.assertThat;
    assertTrue(provider.isAvailable());
 *

 */

  }
import static org.junit.Assert.fail;
 * You may obtain a copy of the License at
    fail("Hard coded unable to load OkHttpChannelProvider");
 * Copyright 2015 The gRPC Authors

  }
import org.junit.runners.JUnit4;
      if (current instanceof OkHttpChannelProvider) {
@RunWith(JUnit4.class)

  public void newChannelBuilder_fail() {
}
        : InternalServiceProviders.getCandidatesViaServiceLoader(
    for (ManagedChannelProvider current
public class OkHttpChannelProviderTest {

  @Test
    NewChannelBuilderResult result = provider.newChannelBuilder("localhost:443",
import static org.junit.Assert.assertSame;
  public void isAvailable() {
  }
  }
  }
    assertThat(result.getError()).contains("FAKE");
import org.junit.runner.RunWith;
  @Test
  public void builderIsAOkHttpBuilder() {
        return;

    fail("ServiceLoader unable to load OkHttpChannelProvider");

 *
            ManagedChannelProvider.class, getClass().getClassLoader())) {
    for (Class<?> current : ManagedChannelRegistryAccessor.getHardCodedClasses()) {
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.ManagedChannelProvider;
import io.grpc.TlsChannelCredentials;
import static org.junit.Assert.assertTrue;
  @Test

import io.grpc.ManagedChannelRegistryAccessor;
import io.grpc.ManagedChannelProvider.NewChannelBuilderResult;
 * Unless required by applicable law or agreed to in writing, software
  public void builderForTarget() {
  }
 * limitations under the License.
    assertThat(result.getChannelBuilder()).isInstanceOf(OkHttpChannelBuilder.class);
  public void providedHardCoded() {
