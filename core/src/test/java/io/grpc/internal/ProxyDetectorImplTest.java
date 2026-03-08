
  public final MockitoRule mocks = MockitoJUnit.rule();
  private Supplier<ProxySelector> proxySelectorSupplier;
/*
            anyString(),
            .setTargetAddress(destination)
        .thenReturn(ImmutableList.of(java.net.Proxy.NO_PROXY));
    assertNotNull(detected);
 *
 *     http://www.apache.org/licenses/LICENSE-2.0

            .setUsername(proxyUser)
        .setTargetAddress(destination)
            .setPassword(proxyPassword)
        detected);
            new InetSocketAddress(InetAddress.getByName(unresolvedProxy.getHostName()), proxyPort))

        new Supplier<ProxySelector>() {
import static org.junit.Assert.assertNotEquals;
        proxyPassword.toCharArray());
    PasswordAuthentication auth = new PasswordAuthentication(
import com.google.common.base.Supplier;
        .setProxyAddress(
  @Before
    InetSocketAddress otherProxy = InetSocketAddress.createUnresolved("10.0.0.2", 11111);
  }

    when(authenticator.requestPasswordAuthentication(
    ProxyDetectorImpl proxyDetector = new ProxyDetectorImpl(
import static org.mockito.Mockito.when;
    assertEquals(proxySocketAddress, detected);
import java.net.InetAddress;
    when(proxySelector.select(any(URI.class))).thenReturn(ImmutableList.of(proxy));
  private InetSocketAddress unresolvedProxy;
 * Unless required by applicable law or agreed to in writing, software
 * Copyright 2017 The gRPC Authors
    ProxiedSocketAddress detected = proxyDetector.proxyFor(destination);
  }
import static junit.framework.TestCase.assertFalse;
            return null;
  @Test
import static org.mockito.ArgumentMatchers.anyString;
    assertFalse(resolved.isUnresolved());
          public ProxySelector get() {
    Proxy proxy1 = new java.net.Proxy(java.net.Proxy.Type.HTTP, unresolvedProxy);
    assertNotNull(detected);
    assertEquals(
  }
import static org.junit.Assert.assertEquals;
  private ProxyDetector proxyDetector;
    InetSocketAddress resolved = new InetSocketAddress(InetAddress.getByName("10.1.2.3"), 10);

            .setProxyAddress(
    when(proxySelector.select(any(URI.class))).thenReturn(ImmutableList.of(proxy1));
 * Licensed under the Apache License, Version 2.0 (the "License");
import static org.mockito.ArgumentMatchers.any;
      }
        .build();
@RunWith(JUnit4.class)
  @Test
  }
          }
  }
  @Test
  @Test
import io.grpc.HttpConnectProxiedSocketAddress;
import org.junit.runner.RunWith;
import static org.junit.Assert.assertNotNull;
import java.net.InetSocketAddress;
    unresolvedProxy = InetSocketAddress.createUnresolved("10.0.0.1", proxyPort);
        return proxySelector;
    proxySocketAddress = HttpConnectProxiedSocketAddress.newBuilder()
  public void returnNullWhenNoProxy() throws Exception {
    Proxy proxy1 = new java.net.Proxy(java.net.Proxy.Type.HTTP, unresolvedProxy);
import java.net.SocketAddress;
  }
  public void unresolvedProxyAddressBecomesResolved() throws Exception {
 */
  @Test
import io.grpc.ProxyDetector;
import java.net.ProxySelector;
      @Override
    when(proxySelector.select(any(URI.class))).thenReturn(ImmutableList.of(proxy));
import com.google.common.collect.ImmutableList;

  @Test
 * See the License for the specific language governing permissions and


    };
    assertNull(proxyDetector.proxyFor(destination));


 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public void authRequired() throws Exception {
    when(proxySelector.select(any(URI.class))).thenReturn(ImmutableList.of(proxy1, proxy2));
    proxyDetector = new ProxyDetectorImpl(proxySelectorSupplier, authenticator);
  @Rule
import static org.mockito.Mockito.mock;
import io.grpc.ProxiedSocketAddress;
  public void setUp() throws Exception {
    Proxy proxy2 = new java.net.Proxy(java.net.Proxy.Type.HTTP, otherProxy);

import org.junit.Rule;
import java.net.Proxy;
  // Mainly for InProcessSocketAddress
 *
  private InetSocketAddress destination = InetSocketAddress.createUnresolved("10.10.10.10", 5678);
    assertEquals(proxySocketAddress, detected);
import org.junit.Before;
            AdditionalMatchers.or(anyString(), ArgumentMatchers.<String>any())))
        },
  @Test

  @Mock private ProxyDetectorImpl.AuthenticationProvider authenticator;
package io.grpc.internal;
  public void detectProxyForUnresolvedDestination() throws Exception {
 * distributed under the License is distributed on an "AS IS" BASIS,
  public void pickFirstHttpProxy() throws Exception {
    assertNull(proxyDetector.proxyFor(mock(SocketAddress.class)));
    final String proxyUser = "testuser";
    assertNotEquals(unresolvedProxy, otherProxy);
    ProxiedSocketAddress detected = proxyDetector.proxyFor(resolved);
import org.mockito.junit.MockitoRule;
 * You may obtain a copy of the License at
    assertNull(proxyDetector.proxyFor(destination));
import java.net.PasswordAuthentication;
    final String proxyPassword = "testpassword";
          @Override
public class ProxyDetectorImplTest {
        authenticator);
import org.mockito.Mock;
  private HttpConnectProxiedSocketAddress proxySocketAddress;
import org.mockito.ArgumentMatchers;
        proxyUser,
import java.net.URI;
    Proxy proxy = new Proxy(Proxy.Type.HTTP, unresolvedProxy);

        HttpConnectProxiedSocketAddress.newBuilder()
  private final int proxyPort = 1234;
    assertNotNull(detected);
 * you may not use this file except in compliance with the License.
        .build();
    ProxiedSocketAddress detected = proxyDetector.proxyFor(destination);

    ProxiedSocketAddress detected = proxyDetector.proxyFor(destination);
    assertFalse(((InetSocketAddress) proxy.getProxyAddress()).isUnresolved());
    Proxy proxy = new Proxy(Proxy.Type.HTTP, unresolvedProxy);
  }
            anyInt(),
        .setProxyAddress(
import org.junit.Test;
    assertEquals(expected, detected);
  }

        .thenReturn(auth);
import static org.mockito.ArgumentMatchers.anyInt;
            anyString(),
  }
          new InetSocketAddress(InetAddress.getByName(unresolvedProxy.getHostName()), proxyPort))
        (HttpConnectProxiedSocketAddress) proxyDetector.proxyFor(destination);
  public void proxySelectorReturnsNull() throws Exception {
    when(proxySelector.select(any(URI.class))).thenReturn(ImmutableList.of(proxy));
      public ProxySelector get() {


    HttpConnectProxiedSocketAddress expected = HttpConnectProxiedSocketAddress.newBuilder()
        .setTargetAddress(resolved)
  @Test
                    InetAddress.getByName(unresolvedProxy.getHostName()),
            .build(),
            ArgumentMatchers.<InetAddress>any(),
import static org.junit.Assert.assertTrue;
}
import static org.junit.Assert.assertNull;
 *
  public void detectProxyForResolvedDestination() throws Exception {
    HttpConnectProxiedSocketAddress proxy =
import org.mockito.junit.MockitoJUnit;
 * limitations under the License.
import org.junit.runners.JUnit4;
    InetSocketAddress unresolvedProxy = InetSocketAddress.createUnresolved("10.0.0.100", 1234);
  @Mock private ProxySelector proxySelector;
    Proxy proxy = new java.net.Proxy(java.net.Proxy.Type.HTTP, unresolvedProxy);
    proxySelectorSupplier = new Supplier<ProxySelector>() {
import org.mockito.AdditionalMatchers;
                    unresolvedProxy.getPort()))

                new InetSocketAddress(
  public void noProxyForNonInetSocket() throws Exception {
            anyString(),
    assertTrue(unresolvedProxy.isUnresolved());

    when(proxySelector.select(any(URI.class)))
