import org.junit.runner.RunWith;
import io.grpc.NameResolver;
            "node", ImmutableMap.of(
  }
import static com.google.common.truth.Truth.assertThat;
  @Test
            .isEqualTo("ENVOY_NODE_ID");
    fail("XdsNameResolverProvider not registered");
        }
          throw new AssertionError(e);
    assertThat(resolver).isNotNull();
    resolver.shutdown();
    XdsNameResolverProvider provider = XdsNameResolverProvider.createForTest("no-scheme", b);
      .setChannelLogger(mock(ChannelLogger.class))
        : InternalServiceProviders.getCandidatesViaServiceLoader(
    assertThat(
import static org.mockito.Mockito.mock;

  }
  public void newProvider_overrideBootstrap() {
  @Test
    registry.deregister(provider0);
    registry.register(provider1);
import io.grpc.NameResolverRegistry;

    registry.register(provider0);
            )
        provider.newNameResolver(URI.create("xds:///foo.googleapis.com"), args))
    assertThat(resolver.getServiceAuthority()).isEqualTo("1234%2Fpath%2Ffoo.googleapis.com:8080");
    assertThat(resolver).isNotNull();
    for (NameResolverProvider current
    assertThat(resolver.getServiceAuthority()).isEqualTo("foo.googleapis.com");
      .setMetricRecorder(mock(MetricRecorder.class))
import io.grpc.MetricRecorder;

import io.grpc.NameResolver.ServiceConfigParser;

                            "channel_creds", Collections.singletonList(
public class XdsNameResolverProviderTest {
            new HashMap<String, String>());
            .newNameResolver(URI.create("no-scheme:///localhost"), args);
  public void newProvider_multipleScheme() {
    assertThat(resolver).isNotNull();
 *
  @Test
        NameResolverProvider.class, getClass().getClassLoader())) {
    NameResolverRegistry registry = new NameResolverRegistry();
        .isInstanceOf(XdsNameResolver.class);
@RunWith(JUnit4.class)
  public void validName_urlwithTargetAuthorityAndExtractedAuthorityInvalidWithoutEncoding() {
      .setSynchronizationContext(syncContext)
        provider.newNameResolver(
import java.util.Collections;
  public void provided() {
    XdsNameResolverProvider provider0 = XdsNameResolverProvider.createForTest("no-scheme", null);
      });
import org.junit.runners.JUnit4;
            .newNameResolver(URI.create("xds:///localhost"), args)).isNotNull();
        provider.newNameResolver(URI.create("notxds://1.1.1.1/foo.googleapis.com"),
    registry.register(provider);
 * See the License for the specific language governing permissions and
    XdsNameResolverProvider provider1 = XdsNameResolverProvider.createForTest("new-xds-scheme",

    NameResolverRegistry registry = NameResolverRegistry.getDefaultRegistry();
      new Thread.UncaughtExceptionHandler() {
        .isInstanceOf(XdsNameResolver.class);
 * Unless required by applicable law or agreed to in writing, software
            URI.create("xds://trafficdirector.google.com/foo.googleapis.com"), args);
    );
 * you may not use this file except in compliance with the License.

                    "id", "ENVOY_NODE_ID",
    assertThat(
import io.grpc.internal.GrpcUtil;
import static org.junit.Assert.fail;
        public void uncaughtException(Thread t, Throwable e) {
    assertThat(provider.isAvailable()).isTrue();

  @Test
  public void newNameResolver() {
        provider.newNameResolver(URI.create("xds:///foo.googleapis.com"), args);
  }
  }
      }
import io.grpc.ChannelLogger;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    registry.deregister(provider1);
                    ImmutableMap.of(

    assertThat(registry.asFactory()
    XdsNameResolver resolver =
    XdsNameResolver resolver =
            .newNameResolver(URI.create("new-xds-scheme:///localhost"), args)).isNull();
  public void isAvailable() {
      .setServiceConfigParser(mock(ServiceConfigParser.class))
    assertThat(resolver).isNotNull();
 * distributed under the License is distributed on an "AS IS" BASIS,

        .isNull();

    XdsNameResolver resolver = 
  @Test
 *
  public void validName_noAuthority() {
  private XdsNameResolverProvider provider = new XdsNameResolverProvider();

  }
}
                            "server_uri", "trafficdirector.googleapis.com:443",
  @Test
        @Override
    assertThat(((XdsNameResolver)resolver).getXdsClient().getBootstrapInfo().node().getId())
import org.junit.Test;
import io.grpc.InternalServiceProviders;
    assertThat(resolver.getServiceAuthority()).isEqualTo("1234%2Fpath%2Ffoo.googleapis.com:8080");
/** Unit tests for {@link XdsNameResolverProvider}. */
 *
        provider.newNameResolver(URI.create("xds://1.1.1.1/foo.googleapis.com"), args))
 * You may obtain a copy of the License at
 * Licensed under the Apache License, Version 2.0 (the "License");
 * Copyright 2019 The gRPC Authors
  }
            .newNameResolver(URI.create("new-xds-scheme:///localhost"), args)).isNotNull();
  }
        provider.newNameResolver(URI.create("xds:///1234/path/foo.googleapis.com:8080"), args);
  private final FakeClock fakeClock = new FakeClock();
      .setProxyDetector(GrpcUtil.NOOP_PROXY_DETECTOR)
    Map<String, ?> b = ImmutableMap.of(
  public void validName_withAuthority() {

      .build();
import io.grpc.SynchronizationContext;
  private final NameResolver.Args args = NameResolver.Args.newBuilder()
  }
  @Test
    assertThat(resolver).isInstanceOf(XdsNameResolver.class);
package io.grpc.xds;
    XdsNameResolver resolver = provider.newNameResolver(URI.create(
        return;
                    "cluster", "ENVOY_CLUSTER"),
      .setDefaultPort(8080)

            "xds_servers", Collections.singletonList(

      .setScheduledExecutorService(fakeClock.getScheduledExecutorService())
    assertThat(registry.asFactory()
    assertThat(
  @Test
    assertThat(resolver.getServiceAuthority()).isEqualTo("foo.googleapis.com");
                            )
import io.grpc.internal.FakeClock;
import com.google.common.collect.ImmutableMap;
            .newNameResolver(URI.create("no-scheme:///localhost"), args)).isNotNull();
  private final SynchronizationContext syncContext = new SynchronizationContext(

            .newNameResolver(URI.create("xds:///localhost"), args)).isNotNull();
 *     http://www.apache.org/licenses/LICENSE-2.0
import java.net.URI;
                    )
  }
    resolver.start(mock(NameResolver.Listener2.class));
    assertThat(registry.asFactory()
                                    ImmutableMap.of("type", "insecure")
    }
import io.grpc.NameResolverProvider;
        "xds://trafficdirector.google.com/1234/path/foo.googleapis.com:8080"), args);
    assertThat(registry.asFactory()
import java.util.Map;
  @Test
    assertThat(registry.asFactory()
            args))
      if (current instanceof XdsNameResolverProvider) {
 */
    NameResolver resolver = registry.asFactory()
 * limitations under the License.
/*
  public void validName_urlExtractedAuthorityInvalidWithoutEncoding() {
    registry.deregister(provider);
import java.util.HashMap;
