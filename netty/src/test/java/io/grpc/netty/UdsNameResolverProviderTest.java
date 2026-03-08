        throw new AssertionError(e);
  @Test

    assertThat(domainSocketAddress.path()).isEqualTo("sock.sock");
import static com.google.common.truth.TruthJUnit.assume;
  }
 *

 * See the License for the specific language governing permissions and
import org.junit.runners.Parameterized;
      .setServiceConfigParser(mock(ServiceConfigParser.class))
  private static final int DEFAULT_PORT = 887;
    NameResolver.ResolutionResult result = resultCaptor.getValue();

 * Unless required by applicable law or agreed to in writing, software
    try {
import org.junit.Test;
    UdsNameResolver udsNameResolver = newNameResolver("unix:///sock.sock?query#fragment", args);

  @Parameters(name = "enableRfc3986UrisParam={0}")
import org.mockito.Mock;
    assume().that(enableRfc3986UrisParam).isTrue();
  private final SynchronizationContext syncContext = new SynchronizationContext(
    assertThat(udsNameResolver).isNotNull();


    DomainSocketAddress domainSocketAddress = startAndGetUniqueResolvedAddress(udsNameResolver);
    UdsNameResolver udsNameResolver = newNameResolver("unix:sock.sock?query#fragment", args);
 *
  }
  @Rule

  public void testUnixRelativePathDoesNotIncludeQueryOrFragment() {
    return Arrays.asList(new Object[][] {{true}, {false}});
  public void testUnixAbsolutePath() {
public class UdsNameResolverProviderTest {
import io.netty.channel.unix.DomainSocketAddress;
import java.util.Arrays;
    return (DomainSocketAddress) addresses.get(0);
import java.net.URI;
  @Mock
  @Test
    DomainSocketAddress domainSocketAddress = startAndGetUniqueResolvedAddress(udsNameResolver);
  @Test
      assertThat(e).hasMessageThat().isEqualTo("authority not supported: localhost");
  public void testUnixRelativePath() {
    UdsNameResolver udsNameResolver = newNameResolver("unix:///sock.sock", args);
    assertThat(addresses).hasSize(1);
  }
      .setProxyDetector(GrpcUtil.DEFAULT_PROXY_DETECTOR)
  }
import io.grpc.EquivalentAddressGroup;
 *
import io.grpc.SynchronizationContext;
 * You may obtain a copy of the License at
    return enableRfc3986UrisParam
    EquivalentAddressGroup eag = list.get(0);
    assertThat(list).isNotNull();
/** Unit tests for {@link UdsNameResolverProvider}. */
import io.grpc.internal.FakeClock;
import static com.google.common.truth.Truth.assertThat;
  }
        ? (UdsNameResolver) udsNameResolverProvider.newNameResolver(Uri.create(uriString), args)
 */
  @Test
      newNameResolver("unix://localhost/sock.sock", args);
import org.junit.runners.Parameterized.Parameters;
 * distributed under the License is distributed on an "AS IS" BASIS,
  @Test
  private NameResolver.Listener2 mockListener;
      .setDefaultPort(DEFAULT_PORT)

/*
  }
import io.grpc.internal.GrpcUtil;
import io.grpc.Uri;
    assertThat(list).hasSize(1);
 * limitations under the License.
import static org.junit.Assert.fail;
    assertThat(domainSocketAddress.path()).isEqualTo("sock.sock");
  }


    assertThat(addresses.get(0)).isInstanceOf(DomainSocketAddress.class);
  private DomainSocketAddress startAndGetUniqueResolvedAddress(UdsNameResolver udsNameResolver) {
import static org.mockito.Mockito.verify;

import java.util.List;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public void testUnixAbsolutePathDoesNotIncludeQueryOrFragment() {
  public void testUnixAbsoluteAlternatePath() {
package io.grpc.netty;

    assertThat(domainSocketAddress.path()).isEqualTo("/sock.sock");
  @Parameter public boolean enableRfc3986UrisParam;
 *     http://www.apache.org/licenses/LICENSE-2.0
    assertThat(eag).isNotNull();
    } catch (IllegalArgumentException e) {
      .setScheduledExecutorService(fakeExecutor.getScheduledExecutorService())
  UdsNameResolverProvider udsNameResolverProvider = new UdsNameResolverProvider();
  public void testUnixPathWithAuthority() {
import org.junit.runners.Parameterized.Parameter;
        : udsNameResolverProvider.newNameResolver(URI.create(uriString), args);

  public final MockitoRule mocks = MockitoJUnit.rule();
    DomainSocketAddress domainSocketAddress = startAndGetUniqueResolvedAddress(udsNameResolver);
 * you may not use this file except in compliance with the License.
    assertThat(domainSocketAddress.path()).isEqualTo("/sock.sock");
      fail("exception expected");
  public static Iterable<Object[]> data() {
    List<SocketAddress> addresses = eag.getAddresses();

import org.mockito.ArgumentCaptor;
      });
    udsNameResolver.start(mockListener);

  }
      .setSynchronizationContext(syncContext)
    // This test fails without RFC 3986 support because of a bug in the legacy java.net.URI-based
import io.grpc.ChannelLogger;
@RunWith(Parameterized.class)
}
  private final NameResolver.Args args = NameResolver.Args.newBuilder()
    UdsNameResolver udsNameResolver = newNameResolver("unix:/sock.sock", args);
    }
    // NRP implementation.
    UdsNameResolver udsNameResolver = newNameResolver("unix:sock.sock", args);
    DomainSocketAddress domainSocketAddress = startAndGetUniqueResolvedAddress(udsNameResolver);

      (t, e) -> {
    assertThat(domainSocketAddress.path()).isEqualTo("/sock.sock");
      .setChannelLogger(mock(ChannelLogger.class))
import org.mockito.junit.MockitoRule;
  private ArgumentCaptor<NameResolver.ResolutionResult> resultCaptor;
import io.grpc.NameResolver.ServiceConfigParser;
import org.junit.Rule;
    DomainSocketAddress domainSocketAddress = startAndGetUniqueResolvedAddress(udsNameResolver);

    List<EquivalentAddressGroup> list = result.getAddressesOrError().getValue();
import java.net.SocketAddress;
import org.mockito.Captor;

      .build();
  private UdsNameResolver newNameResolver(String uriString, NameResolver.Args args) {
 * Licensed under the Apache License, Version 2.0 (the "License");

  private final FakeClock fakeExecutor = new FakeClock();
 * Copyright 2015 The gRPC Authors
import static org.mockito.Mockito.mock;
import org.junit.runner.RunWith;
import io.grpc.NameResolver;
    verify(mockListener).onResult2(resultCaptor.capture());

  @Captor
import org.mockito.junit.MockitoJUnit;
  }
  @Test
