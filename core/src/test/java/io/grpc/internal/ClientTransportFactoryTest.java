              .setAuthority(authority),
        .addEqualityGroup(

      HttpConnectProxiedSocketAddress.newBuilder()
            new ClientTransportOptions()
  private HttpConnectProxiedSocketAddress proxySocketAddress =
              .setEagAttributes(Attributes.EMPTY))
 * See the License for the specific language governing permissions and
              .setEagAttributes(eagAttributes)
        .addEqualityGroup(
import java.net.InetSocketAddress;
    new EqualsTester()

  private Attributes eagAttributes =
    ClientTransportOptions cto = new ClientTransportOptions();
import org.junit.runners.JUnit4;
    assertThat(cto.getEagAttributes()).isEqualTo(Attributes.EMPTY);
        .setUserAgent(userAgent)

              .setAuthority(authority)
    assertThat(cto.getAuthority()).isNotNull();
              .setHttpConnectProxiedSocketAddress(proxySocketAddress))
  }

              .setUserAgent(userAgent)
  public void clientTransportOptions_init_checkNotNulls() {
        .testEquals();
              .setUserAgent(userAgent)
public final class ClientTransportFactoryTest {
        .addEqualityGroup(
  @Test
 * Unless required by applicable law or agreed to in writing, software
              .setUserAgent(userAgent))
  }
              .setAuthority(authority)
        .addEqualityGroup(new ClientTransportOptions())
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
        .setEagAttributes(eagAttributes)
      .setProxyAddress(new InetSocketAddress(0))

 */
 * Copyright 2018 The gRPC Authors
  private String authority = "testing123";
  private String userAgent = "best-ua/3.14";
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
            new ClientTransportOptions()
      Attributes.newBuilder().set(Attributes.Key.create("fake key"), "fake value").build();
              .setEagAttributes(eagAttributes)
import org.junit.Test;
  public void clientTransportOptions_getsMatchSets() {
import io.grpc.HttpConnectProxiedSocketAddress;
 * You may obtain a copy of the License at
            new ClientTransportOptions()
 *
        .setAuthority(authority)
    assertThat(cto.getEagAttributes()).isEqualTo(eagAttributes);
            new ClientTransportOptions()
}
  }
@RunWith(JUnit4.class)
              .setEagAttributes(eagAttributes))
 * limitations under the License.

  @Test
  public void clientTransportOptions_equals() {
              .setAuthority(authority)
 * distributed under the License is distributed on an "AS IS" BASIS,
        .addEqualityGroup(
 * you may not use this file except in compliance with the License.
        .setHttpConnectProxiedSocketAddress(proxySocketAddress);
            new ClientTransportOptions()
 *
      .build();

              .setAuthority(authority)
    assertThat(cto.getHttpConnectProxiedSocketAddress()).isSameInstanceAs(proxySocketAddress);
              .setHttpConnectProxiedSocketAddress(proxySocketAddress),
              .setEagAttributes(eagAttributes)
import org.junit.runner.RunWith;
    ClientTransportOptions cto = new ClientTransportOptions()
package io.grpc.internal;
      .setTargetAddress(InetSocketAddress.createUnresolved("localhost", 100))
import io.grpc.Attributes;
              .setAuthority(authority)
import static com.google.common.truth.Truth.assertThat;
  @Test
import io.grpc.internal.ClientTransportFactory.ClientTransportOptions;
/*
            new ClientTransportOptions()
    assertThat(cto.getUserAgent()).isEqualTo(userAgent);
    assertThat(cto.getAuthority()).isEqualTo(authority);
import com.google.common.testing.EqualsTester;
 * Licensed under the Apache License, Version 2.0 (the "License");
