  }
  }
    ServerProvider.NewServerBuilderResult result =
  }
    assertSame(NettyServerBuilder.class, provider.builderForPort(443).getClass());
  public void provided() {
import org.junit.runner.RunWith;
import io.grpc.ServerProvider;
  public void newServerBuilderForPort_fail() {
  }
        provider.newServerBuilderForPort(80, InsecureServerCredentials.create());
  private NettyServerProvider provider = new NettyServerProvider();
import static org.junit.Assert.assertTrue;
import io.grpc.ServerCredentials;
    assertThat(result.getServerBuilder()).isInstanceOf(NettyServerBuilder.class);
 *
    assertTrue(provider.isAvailable());
 * Unless required by applicable law or agreed to in writing, software
  @Test
 *

    ServerProvider.NewServerBuilderResult result = provider.newServerBuilderForPort(
 */

  @Test
  @Test
import static org.junit.Assert.assertSame;
  private static final class FakeServerCredentials extends ServerCredentials {}
  public void builderIsANettyBuilder() {

 * Copyright 2015 The gRPC Authors
 * limitations under the License.
import static org.junit.Assert.assertEquals;
import org.junit.runners.JUnit4;
    assertThat(result.getError()).contains("FakeServerCredentials");
  @Test
 * you may not use this file except in compliance with the License.
import io.grpc.InsecureServerCredentials;

  }
package io.grpc.netty;

        80, new FakeServerCredentials());
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertEquals(5, provider.priority());
  @Test
  public void basicMethods() {
@RunWith(JUnit4.class)
}
import org.junit.Test;
 * Licensed under the Apache License, Version 2.0 (the "License");
import static com.google.common.truth.Truth.assertThat;
/** Unit tests for {@link NettyServerProvider}. */
 * distributed under the License is distributed on an "AS IS" BASIS,
 *
  public void newServerBuilderForPort_success() {


 * You may obtain a copy of the License at

/*

 * See the License for the specific language governing permissions and

public class NettyServerProviderTest {
    assertSame(NettyServerProvider.class, ServerProvider.provider().getClass());
 *     http://www.apache.org/licenses/LICENSE-2.0
