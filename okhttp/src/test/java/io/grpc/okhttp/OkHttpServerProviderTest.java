
import org.junit.Test;
  @Test

  @Test

  public void provided() {
@RunWith(JUnit4.class)
  private static final class FakeServerCredentials extends ServerCredentials {}
  private OkHttpServerProvider provider = new OkHttpServerProvider();

import org.junit.runners.JUnit4;
  @Test
  public void builderIsAOkHttpBuilder() {
    assertThat(provider.isAvailable()).isTrue();
  }

 * See the License for the specific language governing permissions and
  }
public class OkHttpServerProviderTest {
        80, new FakeServerCredentials());
import io.grpc.ServerRegistryAccessor;
  }
    assertThat(provider.priority()).isEqualTo(4);
import static com.google.common.truth.Truth.assertThat;
    assertThrows(UnsupportedOperationException.class, () -> provider.builderForPort(80));
 * limitations under the License.

/*

import static org.junit.Assert.assertThrows;
  public void newServerBuilderForPort_success() {
    assertThat(ServerRegistryAccessor.getHardCodedClasses()).contains(OkHttpServerProvider.class);
import org.junit.runner.RunWith;

 *
import io.grpc.ServerCredentials;
    ServerProvider.NewServerBuilderResult result = provider.newServerBuilderForPort(
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Test
 * distributed under the License is distributed on an "AS IS" BASIS,
    assertThat(result.getServerBuilder()).isInstanceOf(OkHttpServerBuilder.class);
 * Copyright 2023 The gRPC Authors
        provider.newServerBuilderForPort(80, InsecureServerCredentials.create());

/** Unit tests for {@link OkHttpServerProvider}. */
    assertThat(ServerProvider.provider()).isInstanceOf(OkHttpServerProvider.class);
    ServerProvider.NewServerBuilderResult result =
  public void basicMethods() {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

 * Licensed under the Apache License, Version 2.0 (the "License");
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.ServerProvider;
package io.grpc.okhttp;
 * You may obtain a copy of the License at
  public void newServerBuilderForPort_fail() {
}
 * you may not use this file except in compliance with the License.
  @Test
  }
import io.grpc.InsecureServerCredentials;
  public void providedHardCoded() {
 */
    assertThat(result.getError()).contains("FakeServerCredentials");
  }

  @Test
  }
 *
