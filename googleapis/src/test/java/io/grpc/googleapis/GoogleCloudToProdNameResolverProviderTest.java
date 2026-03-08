
  public void provided() {
public class GoogleCloudToProdNameResolverProviderTest {
  private final SynchronizationContext syncContext = new SynchronizationContext(
  public void experimentalNewNameResolver() {
import io.grpc.ChannelLogger;
    for (NameResolverProvider current
  @Test
/**
 * See the License for the specific language governing permissions and

        .isInstanceOf(GoogleCloudToProdNameResolver.class);
}
import org.junit.Test;
 *
import io.grpc.internal.GrpcUtil;
  private final NameResolver.Args args = NameResolver.Args.newBuilder()
        }
    }
  }
  private final FakeClock fakeClock = new FakeClock();
      });
  }
      .setProxyDetector(GrpcUtil.NOOP_PROXY_DETECTOR)
 *
  @Test
 *     http://www.apache.org/licenses/LICENSE-2.0

        .isInstanceOf(GoogleCloudToProdNameResolver.class);
      .setServiceConfigParser(mock(ServiceConfigParser.class))
      }
 * you may not use this file except in compliance with the License.
        @Override
 * distributed under the License is distributed on an "AS IS" BASIS,
    fail("GoogleCloudToProdNameResolverProvider not registered");
@RunWith(JUnit4.class)
import org.junit.runner.RunWith;

 * limitations under the License.
        NameResolverProvider.class, getClass().getClassLoader())) {
import static org.mockito.Mockito.mock;
    assertThat(new GoogleCloudToProdExperimentalNameResolverProvider()
      new Thread.UncaughtExceptionHandler() {
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
        public void uncaughtException(Thread t, Throwable e) {
      if (current instanceof GoogleCloudToProdNameResolverProvider) {
      .setSynchronizationContext(syncContext)

import io.grpc.InternalServiceProviders;
      .setDefaultPort(8080)
        return;
        .newNameResolver(URI.create("google-c2p:///foo.googleapis.com"), args))

        return;
      if (current instanceof GoogleCloudToProdExperimentalNameResolverProvider) {
/*
  @Test
        : InternalServiceProviders.getCandidatesViaServiceLoader(
import org.junit.runners.JUnit4;
        NameResolverProvider.class, getClass().getClassLoader())) {
    assertThat(provider
        : InternalServiceProviders.getCandidatesViaServiceLoader(
        .newNameResolver(URI.create("google-c2p-experimental:///foo.googleapis.com"), args))
      .build();
  private GoogleCloudToProdNameResolverProvider provider =
import io.grpc.SynchronizationContext;
import java.net.URI;
  public void newNameResolver() {
package io.grpc.googleapis;
 */
  public void experimentalProvided() {

 * Copyright 2021 The gRPC Authors
import static org.junit.Assert.fail;
  }
import io.grpc.NameResolverProvider;
import io.grpc.NameResolver.ServiceConfigParser;
import io.grpc.NameResolver;
          throw new AssertionError(e);
    for (NameResolverProvider current

 */
    fail("GoogleCloudToProdExperimentalNameResolverProvider not registered");

 * Unit tests for {@link GoogleCloudToProdNameResolverProvider}.
    }

  @Test
import io.grpc.internal.FakeClock;
      .setScheduledExecutorService(fakeClock.getScheduledExecutorService())
import static com.google.common.truth.Truth.assertThat;
      new GoogleCloudToProdNameResolverProvider();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      }
 * Unless required by applicable law or agreed to in writing, software
 * You may obtain a copy of the License at
 *
      .setChannelLogger(mock(ChannelLogger.class))
