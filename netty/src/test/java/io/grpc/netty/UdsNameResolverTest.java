    List<SocketAddress> addresses = eag.getAddresses();
 * See the License for the specific language governing permissions and

 * you may not use this file except in compliance with the License.
import io.grpc.SynchronizationContext;
import org.junit.Test;
  private static final int DEFAULT_PORT = 887;
    DomainSocketAddress domainSocketAddress = (DomainSocketAddress) addresses.get(0);
import org.mockito.Captor;
import io.grpc.ChannelLogger;
    udsNameResolver = new UdsNameResolver(null, "sock.sock", args);
  public void testValidTargetPath() {
        throw new AssertionError(e);

 *
import org.mockito.Mock;
import org.mockito.junit.MockitoRule;
import static org.mockito.Mockito.mock;
  @Captor
  }
    verify(mockListener).onResult2(resultCaptor.capture());
  @Test
  private UdsNameResolver udsNameResolver;
import org.junit.Rule;
import static org.mockito.Mockito.verify;

import org.junit.runner.RunWith;
/*
    EquivalentAddressGroup eag = list.get(0);
  private final NameResolver.Args args = NameResolver.Args.newBuilder()
import io.grpc.internal.FakeClock;
}
    List<EquivalentAddressGroup> list = result.getAddressesOrError().getValue();
import static org.junit.Assert.fail;
 *
    try {
 *     http://www.apache.org/licenses/LICENSE-2.0
  private NameResolver.Listener2 mockListener;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * limitations under the License.
      .setScheduledExecutorService(fakeExecutor.getScheduledExecutorService())
import io.grpc.NameResolver.ServiceConfigParser;
  @Mock
    udsNameResolver.start(mockListener);
    assertThat(list).isNotNull();
      .build();
import static com.google.common.truth.Truth.assertThat;
  @Rule
import java.net.SocketAddress;
  private final FakeClock fakeExecutor = new FakeClock();
import java.util.List;
/** Unit tests for {@link UdsNameResolver}. */
    NameResolver.ResolutionResult result = resultCaptor.getValue();
      udsNameResolver = new UdsNameResolver("somehost", "sock.sock", args);
import io.grpc.NameResolver;
      .setDefaultPort(DEFAULT_PORT)

 * Copyright 2015 The gRPC Authors
import org.junit.runners.JUnit4;
import io.grpc.internal.GrpcUtil;
      });
  }
  public void testNonNullAuthority() {
import io.grpc.EquivalentAddressGroup;
    assertThat(addresses).hasSize(1);

    } catch (IllegalArgumentException e) {
      .setChannelLogger(mock(ChannelLogger.class))
      assertThat(e).hasMessageThat().isEqualTo("authority not supported: somehost");
  @Test
    assertThat(list).hasSize(1);
 * distributed under the License is distributed on an "AS IS" BASIS,
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
    assertThat(eag).isNotNull();
@RunWith(JUnit4.class)
 */
    assertThat(udsNameResolver.getServiceAuthority()).isEqualTo("sock.sock");
  private final SynchronizationContext syncContext = new SynchronizationContext(
import org.mockito.ArgumentCaptor;

    }
import io.netty.channel.unix.DomainSocketAddress;
  private ArgumentCaptor<NameResolver.ResolutionResult> resultCaptor;
      fail("exception expected");
  public final MockitoRule mocks = MockitoJUnit.rule();
package io.grpc.netty;
      .setSynchronizationContext(syncContext)
 * You may obtain a copy of the License at
    assertThat(addresses.get(0)).isInstanceOf(DomainSocketAddress.class);
    assertThat(domainSocketAddress.path()).isEqualTo("sock.sock");
      .setServiceConfigParser(mock(ServiceConfigParser.class))
public class UdsNameResolverTest {
      (t, e) -> {

      .setProxyDetector(GrpcUtil.DEFAULT_PROXY_DETECTOR)
 * Unless required by applicable law or agreed to in writing, software

import org.mockito.junit.MockitoJUnit;

