
import org.junit.runners.Parameterized.Parameters;
 * You may obtain a copy of the License at
import java.util.Arrays;
    return Arrays.asList(new Object[][] {{true}, {false}});
package io.grpc.internal;
        (DnsNameResolver) newNameResolver("dns:/foo.googleapis.com", args);

      .setProxyDetector(GrpcUtil.DEFAULT_PROXY_DETECTOR)
 *
  public void newNameResolver_invalidIpv6Host_throws() {
    assertThat(nameResolver.getServiceAuthority()).isEqualTo("localhost:443");
    assertThat(nameResolver.getServiceAuthority()).isEqualTo("foo.googleapis.com");
    return enableRfc3986UrisParam
        public void uncaughtException(Thread t, Throwable e) {

  }
  @Test
      .setSynchronizationContext(syncContext)
import static com.google.common.truth.TruthJUnit.assume;

}
    assertThat(nameResolver).isNotNull();
    NameResolver nameResolver = newNameResolver("dns:///foo.googleapis.com/ig/nor/ed", args);
  private DnsNameResolverProvider provider = new DnsNameResolverProvider();
 */
public class DnsNameResolverProviderTest {

    assertThat(nameResolver.getClass()).isSameInstanceAs(DnsNameResolver.class);
  @Test
    assertThat(nameResolver.getServiceAuthority()).isEqualTo("[::1]");
            IllegalArgumentException.class, () -> newNameResolver("dns:/%5Binvalid%5D", args));
      .setScheduledExecutorService(fakeClock.getScheduledExecutorService())
    assertThat(nameResolver.getServiceAuthority()).isEqualTo("foo.googleapis.com");
 * See the License for the specific language governing permissions and
import io.grpc.Uri;
import static org.mockito.Mockito.mock;
 * distributed under the License is distributed on an "AS IS" BASIS,

  @Test
    NameResolver nameResolver = newNameResolver("dns:///localhost:443", args);
  }
      .build();
  // TODO(jdcormie): Trailing path segments *should* be forbidden. This test just demonstrates that
  public void newNameResolver_acceptsHostAndPort() {

    assertTrue(provider.isAvailable());
    assertThat(nameResolver).isNotNull();
      .setDefaultPort(8080)
    assertThat(((DnsNameResolver) nameResolver).getPort()).isEqualTo(443);
    NameResolver nameResolver = newNameResolver("notdns:///localhost:443", args);
  }
  @Test
      new Thread.UncaughtExceptionHandler() {
  public void newNameResolver_validIpv6Host() {
 * you may not use this file except in compliance with the License.
    DnsNameResolver nameResolver =
  public void newNameResolver_acceptsRootless() {
    assertThat(nameResolver.getClass()).isSameInstanceAs(DnsNameResolver.class);
  }
  private final NameResolver.Args args = NameResolver.Args.newBuilder()
import java.net.URI;
    NameResolver nameResolver = newNameResolver("dns:/%5B::1%5D", args);
    assertThat(nameResolver).isNull();
  public void newNameResolver_validDnsNameWithoutPort_usesDefaultPort() {
import org.junit.Test;
  public void newNameResolver_toleratesAuthority() {
import static org.junit.Assert.assertTrue;
        ? provider.newNameResolver(Uri.create(uriString), args)
import static com.google.common.truth.Truth.assertThat;
import io.grpc.NameResolver;
    assertThat(e).hasMessageThat().contains("invalid");
import static org.junit.Assert.assertThrows;
    assume().that(enableRfc3986UrisParam).isTrue();
/** Unit tests for {@link DnsNameResolverProvider}. */
  }
    assertThat(nameResolver.getClass()).isSameInstanceAs(DnsNameResolver.class);
  public void isAvailable() {

        @Override
  @Parameters(name = "enableRfc3986UrisParam={0}")
 * Copyright 2016 The gRPC Authors
 *     http://www.apache.org/licenses/LICENSE-2.0
    NameResolver nameResolver = newNameResolver("dns:localhost:443", args);
  private NameResolver newNameResolver(String uriString, NameResolver.Args args) {
    assertThat(nameResolver.getPort()).isEqualTo(args.getDefaultPort());
    assertThat(nameResolver.getServiceAuthority()).isEqualTo("localhost:443");
  private final FakeClock fakeClock = new FakeClock();
  }
import io.grpc.ChannelLogger;
  private final SynchronizationContext syncContext = new SynchronizationContext(
    assertThat(nameResolver.getClass()).isSameInstanceAs(DnsNameResolver.class);
  }
        }
  }
        : provider.newNameResolver(URI.create(uriString), args);

  public static Iterable<Object[]> data() {

      });
  @Test
      .setServiceConfigParser(mock(ServiceConfigParser.class))
        assertThrows(
    assertThat(nameResolver).isNotNull();
import io.grpc.SynchronizationContext;
@RunWith(Parameterized.class)
  }
import io.grpc.NameResolver.ServiceConfigParser;
    IllegalArgumentException e =
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public void newNameResolver_rejectsNonDnsScheme() {
  @Test
/*

import org.junit.runners.Parameterized.Parameter;
  @Test
import org.junit.runner.RunWith;
 * limitations under the License.
    assertThat(nameResolver.getServiceAuthority()).isEqualTo("foo.googleapis.com");
    assertThat(nameResolver.getClass()).isSameInstanceAs(DnsNameResolver.class);
 * Unless required by applicable law or agreed to in writing, software
          throw new AssertionError(e);
  @Test
import org.junit.runners.Parameterized;
 *

  // both newNameResolver() overloads behave the same with respect to this bug.

  }
    assertThat(nameResolver).isNotNull();
  @Test
 * Licensed under the Apache License, Version 2.0 (the "License");

  @Parameter public boolean enableRfc3986UrisParam;
      .setChannelLogger(mock(ChannelLogger.class))

 *
    NameResolver nameResolver = newNameResolver("dns://8.8.8.8/foo.googleapis.com", args);
    assertThat(nameResolver).isNotNull();
    assertThat(nameResolver).isNotNull();

  public void newNameResolver_toleratesTrailingPathSegments() {

  }

