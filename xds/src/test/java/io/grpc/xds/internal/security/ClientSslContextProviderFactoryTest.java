            /* alpnProtocols= */ null,
  @Test
    verifyWatcher(sslContextProvider, watcherCaptor[0], true);
            new CertificateProvider.DistributorWatcher[1];
import io.grpc.xds.client.CommonBootstrapperTestUtils;
  @Test
    assertThat(sslContextProvider.getClass().getSimpleName()).isEqualTo(
                Object[] args = invocation.getArguments();
      throws XdsInitializationException {
 *     http://www.apache.org/licenses/LICENSE-2.0
            "root-default",
  }
import org.junit.runners.JUnit4;
import static org.mockito.Mockito.when;

                    /* alpnProtocols= */ null,
    @SuppressWarnings("deprecation")
    clientSslContextProviderFactory =
 * limitations under the License.
                    "root-default",

            "root-default",



        mock(CertificateProviderProvider.class);
import org.junit.Test;
    createAndRegisterProviderProvider(
    clientSslContextProviderFactory =
  public void setUp() {
 * you may not use this file except in compliance with the License.
    assertThat(sslContextProvider.getClass().getSimpleName()).isEqualTo(
                ImmutableSet.of(
    Bootstrapper.BootstrapInfo bootstrapInfo = CommonBootstrapperTestUtils.getTestBootstrapInfo();
      CertificateProviderRegistry certificateProviderRegistry,
                    StringMatcher.newBuilder().setExact("bar").build()))
                return new TestCertificateProvider(
import io.grpc.xds.internal.security.certprovider.CertProviderClientSslContextProviderFactory;
            new ClientSslContextProviderFactory(bootstrapInfo,
            new ClientSslContextProviderFactory(
            /* staticCertValidationContext= */ null);
        certificateProviderRegistry, watcherCaptor, "file_watcher", 1);
        CertificateValidationContext.newBuilder()
        CommonTlsContextTestsUtil.buildUpstreamTlsContextForCertProviderInstance(
          .getDelegate())
            .build();
import org.mockito.invocation.InvocationOnMock;
      assertThat(watcherCaptor.getDownstreamWatchers().iterator().next())
            /* alpnProtocols= */ null,
  }
            "cert-default",
  @Test

            .addAllMatchSubjectAltNames(
  }

    UpstreamTlsContext upstreamTlsContext =
            clientSslContextProviderFactory.create(upstreamTlsContext);
            /* staticCertValidationContext= */ null);
    certificateProviderRegistry.register(mockProviderProviderTestCa);
    if (usesDelegateWatcher) {
                ImmutableSet.of(
import io.grpc.xds.client.XdsInitializationException;
    assertThat(sslContextProvider.getClass().getSimpleName()).isEqualTo(
      CommonTlsContext.Builder builder, String certChain, String privateKey, String trustCa) {
import static org.mockito.ArgumentMatchers.eq;
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CommonTlsContext;
                    /* certName= */ null,
        new CertProviderClientSslContextProviderFactory(certificateProviderStore);
    assertThat(sslContextProvider.getClass().getSimpleName()).isEqualTo(
    SslContextProvider sslContextProvider =
    final CertificateProvider.DistributorWatcher[] watcherCaptor =
    TlsCertificate tlsCert =
import io.grpc.xds.internal.security.certprovider.CertificateProviderRegistry;
    createAndRegisterProviderProvider(certificateProviderRegistry, watcherCaptor, "testca", 0);
        "CertProviderClientSslContextProvider");
            clientSslContextProviderFactory.create(upstreamTlsContext);
                    (CertificateProvider.DistributorWatcher) args[1];
      boolean usesDelegateWatcher) {
                    /* certName= */ null,
      final CertificateProvider.DistributorWatcher[] watcherCaptor,
import org.junit.runner.RunWith;
 *
  public void createCertProviderClientSslContextProvider_onlyRootCert()
    CommonTlsContext.Builder builder = upstreamTlsContext.getCommonTlsContext().toBuilder();
    createAndRegisterProviderProvider(certificateProviderRegistry, watcherCaptor, "testca", 0);
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CertificateValidationContext;
    assertThat(watcherCaptor.getDownstreamWatchers()).hasSize(1);
import static com.google.common.truth.Truth.assertThat;
 *
    clientSslContextProviderFactory =
@RunWith(JUnit4.class)
  public void createNewCertProviderClientSslContextProvider_withSans() {
    UpstreamTlsContext upstreamTlsContext =
  @Test
    assertThat(watcherCaptor).isNotNull();
                    certProviderClientSslContextProviderFactory);
    clientSslContextProviderFactory =
    createAndRegisterProviderProvider(
  static CommonTlsContext.Builder addFilenames(
            .setPrivateKey(DataSource.newBuilder().setFilename(privateKey))
        CommonTlsContextTestsUtil.buildNewUpstreamTlsContextForCertProviderInstance(
}
import io.grpc.xds.internal.security.certprovider.IgnoreUpdatesWatcher;
 * Unless required by applicable law or agreed to in writing, software
        .setDefaultValidationContext(certContext);
import io.grpc.xds.internal.security.certprovider.TestCertificateProvider;

    verifyWatcher(sslContextProvider, watcherCaptor[0], true);
    Bootstrapper.BootstrapInfo bootstrapInfo = CommonBootstrapperTestUtils.getTestBootstrapInfo();
    @SuppressWarnings("deprecation")
    Bootstrapper.BootstrapInfo bootstrapInfo = CommonBootstrapperTestUtils.getTestBootstrapInfo();
        "CertProviderClientSslContextProvider");
    SslContextProvider sslContextProvider =
    CertificateValidationContext staticCertValidationContext =
    assertThat(sslContextProvider.getClass().getSimpleName()).isEqualTo(
            new ClientSslContextProviderFactory(
  @Test
  public void createCertProviderClientSslContextProvider_withStaticContext()
    Bootstrapper.BootstrapInfo bootstrapInfo = CommonBootstrapperTestUtils.getTestBootstrapInfo();
  static void createAndRegisterProviderProvider(
  public void bothPresent_expectCertProviderClientSslContextProvider()
    createAndRegisterProviderProvider(certificateProviderRegistry, watcherCaptor, "testca", 0);
/*
                    /* certInstanceName= */ null,

                    /* staticCertValidationContext= */ null);

    verifyWatcher(sslContextProvider, watcherCaptor[0], true);
    } else {
  public void createNewCertProviderClientSslContextProvider_onlyRootCert() {
              }
    certificateProviderStore = new CertificateProviderStore(certificateProviderRegistry);
    SslContextProvider sslContextProvider =
            .setTrustedCa(DataSource.newBuilder().setFilename(trustCa))
  }
  @Test
        "CertProviderClientSslContextProvider");
    SslContextProvider sslContextProvider =
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.TlsCertificate;
    CertificateValidationContext staticCertValidationContext =
                    StringMatcher.newBuilder().setExact("bar").build()))
    SslContextProvider sslContextProvider =
            "file_provider",
              @Override
                    "gcp_id",
                watcherCaptor[i] = watcher;
            new CertificateProvider.DistributorWatcher[1];
    certificateProviderRegistry = new CertificateProviderRegistry();
    CertificateValidationContext staticCertValidationContext =
import org.junit.Before;

            bootstrapInfo, certProviderClientSslContextProviderFactory);
        "CertProviderClientSslContextProvider");
    verifyWatcher(sslContextProvider, watcherCaptor[1], true);
    @SuppressWarnings("deprecation")
        clientSslContextProviderFactory.create(upstreamTlsContext);

import com.google.common.collect.ImmutableSet;
            "root-default",
    final CertificateProviderProvider mockProviderProviderTestCa =
                CertificateProvider.DistributorWatcher watcher =
                    bootstrapInfo, certProviderClientSslContextProviderFactory);
                    watcher, true, args[0], mockProviderProviderTestCa, false);

  }
                ImmutableSet.of(
            "gcp_id",
    builder = addFilenames(builder, "foo.pem", "foo.key", "root.pem");
      throws XdsInitializationException {
        "CertProviderClientSslContextProvider");

            /* certInstanceName= */ null,
import static org.mockito.ArgumentMatchers.any;
    SslContextProvider sslContextProvider =
    final CertificateProvider.DistributorWatcher[] watcherCaptor =
    verifyWatcher(sslContextProvider, watcherCaptor[0], true);
        clientSslContextProviderFactory.create(upstreamTlsContext);
        TlsCertificate.newBuilder()
/** Unit tests for {@link ClientSslContextProviderFactory}. */
    upstreamTlsContext = new UpstreamTlsContext(builder.build());
            "gcp_id",

            /* alpnProtocols= */ null,
    clientSslContextProviderFactory =

  CertificateProviderRegistry certificateProviderRegistry;
    assertThat(sslContextProvider.getClass().getSimpleName()).isEqualTo(
                    StringMatcher.newBuilder().setExact("bar").build()))
            "gcp_id",
        "CertProviderClientSslContextProvider");

        certificateProviderRegistry, watcherCaptor, "file_watcher", 1);
  ClientSslContextProviderFactory clientSslContextProviderFactory;
    assertThat(sslContextProvider.getClass().getSimpleName()).isEqualTo(
import static org.mockito.Mockito.mock;
 * See the License for the specific language governing permissions and
            "gcp_id",
            "cert-default",
    CertificateValidationContext certContext =
            "gcp_id",

  }
        .setCombinedValidationContext(combinedBuilder.build());
            new ClientSslContextProviderFactory(
    SslContextProvider sslContextProvider =
    final CertificateProvider.DistributorWatcher[] watcherCaptor =

import io.envoyproxy.envoy.type.matcher.v3.StringMatcher;
        clientSslContextProviderFactory.create(upstreamTlsContext);
            "root-default",

    UpstreamTlsContext upstreamTlsContext =
  public void createCertProviderClientSslContextProvider() throws XdsInitializationException {
            .build();
    createAndRegisterProviderProvider(certificateProviderRegistry, watcherCaptor, "testca", 0);
        new CertificateProvider.DistributorWatcher[1];
    UpstreamTlsContext upstreamTlsContext =
            .build();
    sslContextProvider =
            .setCertificateChain(DataSource.newBuilder().setFilename(certChain))
                    staticCertValidationContext);
    clientSslContextProviderFactory =
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
                    bootstrapInfo, certProviderClientSslContextProviderFactory);
  }
            "gcp_id",
    clientSslContextProviderFactory =
 * distributed under the License is distributed on an "AS IS" BASIS,
            "root-default",

 * Licensed under the Apache License, Version 2.0 (the "License");
        CertificateValidationContext.newBuilder()
            /* staticCertValidationContext= */ null);
import io.grpc.xds.EnvoyServerProtoData.UpstreamTlsContext;
import io.envoyproxy.envoy.config.core.v3.DataSource;
    createAndRegisterProviderProvider(certificateProviderRegistry, watcherCaptor, "testca", 0);
        .addTlsCertificates(tlsCert)
        CommonTlsContextTestsUtil.buildNewUpstreamTlsContextForCertProviderInstance(
    createAndRegisterProviderProvider(certificateProviderRegistry, watcherCaptor, "testca", 0);
  }
            CommonTlsContextTestsUtil.buildUpstreamTlsContextForCertProviderInstance(
import io.grpc.xds.client.Bootstrapper;

 *
    final CertificateProvider.DistributorWatcher[] watcherCaptor =
            staticCertValidationContext);
                    /* alpnProtocols= */ null,
  @Before
  static void verifyWatcher(
  @Test
    when(mockProviderProviderTestCa.createCertificateProvider(
            .addAllMatchSubjectAltNames(
    createAndRegisterProviderProvider(certificateProviderRegistry, watcherCaptor, "testca", 0);
                    /* certInstanceName= */ null,
import io.grpc.xds.internal.security.certprovider.CertificateProviderStore;
            .addAllMatchSubjectAltNames(

      final int i) {
        CommonTlsContextTestsUtil.buildUpstreamTlsContextForCertProviderInstance(
    assertThat(sslContextProvider.getClass().getSimpleName()).isEqualTo(
                    StringMatcher.newBuilder().setExact("foo").build(),
        new ClientSslContextProviderFactory(
public class ClientSslContextProviderFactoryTest {
    UpstreamTlsContext upstreamTlsContext =
            bootstrapInfo, certProviderClientSslContextProviderFactory);

import io.grpc.xds.internal.security.certprovider.CertificateProvider;
                    StringMatcher.newBuilder().setExact("foo").build(),
    UpstreamTlsContext upstreamTlsContext =
            "cert-default",
            "gcp_id",
        clientSslContextProviderFactory.create(upstreamTlsContext);
        CertificateValidationContext.newBuilder()
  }
    verifyWatcher(sslContextProvider, watcherCaptor[0], true);
      String testca,
package io.grpc.xds.internal.security;
 * You may obtain a copy of the License at
    final CertificateProvider.DistributorWatcher[] watcherCaptor =
    Bootstrapper.BootstrapInfo bootstrapInfo = CommonBootstrapperTestUtils.getTestBootstrapInfo();
        new CertificateProvider.DistributorWatcher[1];
        CommonTlsContextTestsUtil.buildUpstreamTlsContextForCertProviderInstance(

              public CertificateProvider answer(InvocationOnMock invocation) throws Throwable {
  }
                    bootstrapInfo, certProviderClientSslContextProviderFactory);
    final CertificateProvider.DistributorWatcher[] watcherCaptor =
    verifyWatcher(sslContextProvider, watcherCaptor[1], true);
            .build();
          .isSameInstanceAs(sslContextProvider);
            });
            /* alpnProtocols= */ null,
    combinedBuilder
 * Copyright 2019 The gRPC Authors
        clientSslContextProviderFactory.create(upstreamTlsContext);
        new CertificateProvider.DistributorWatcher[1];
      throws XdsInitializationException {
        "CertProviderClientSslContextProvider");
 */
        CommonTlsContext.CombinedCertificateValidationContext.newBuilder();
                    bootstrapInfo, certProviderClientSslContextProviderFactory);
    when(mockProviderProviderTestCa.getName()).thenReturn(testca);

            CommonTlsContextTestsUtil.buildUpstreamTlsContextForCertProviderInstance(
                    "root-default",
  CertificateProviderStore certificateProviderStore;
    verifyWatcher(sslContextProvider, watcherCaptor[0], true);
    Bootstrapper.BootstrapInfo bootstrapInfo = CommonBootstrapperTestUtils.getTestBootstrapInfo();
    UpstreamTlsContext upstreamTlsContext =
            "file_provider",
        clientSslContextProviderFactory.create(upstreamTlsContext);
    CommonTlsContext.CombinedCertificateValidationContext.Builder combinedBuilder =
            staticCertValidationContext);
    certProviderClientSslContextProviderFactory =
          .isSameInstanceAs(sslContextProvider);
      assertThat(((IgnoreUpdatesWatcher) watcherCaptor.getDownstreamWatchers().iterator().next())
        new CertificateProvider.DistributorWatcher[2];
    Bootstrapper.BootstrapInfo bootstrapInfo = CommonBootstrapperTestUtils.getTestBootstrapInfo();
    verifyWatcher(sslContextProvider, watcherCaptor[0], false);
  CertProviderClientSslContextProviderFactory certProviderClientSslContextProviderFactory;
      SslContextProvider sslContextProvider, CertificateProvider.DistributorWatcher watcherCaptor,
        CertificateValidationContext.newBuilder()
  }
    // verify that bootstrapInfo is cached...
        new ClientSslContextProviderFactory(
            /* alpnProtocols= */ null,

            "cert-default",
            .build();
    }
            new Answer<CertificateProvider>() {
            new ClientSslContextProviderFactory(

        new CertificateProvider.DistributorWatcher[2];
        "CertProviderClientSslContextProvider");
      throws XdsInitializationException {
        .thenAnswer(
    final CertificateProvider.DistributorWatcher[] watcherCaptor =
    return builder
                    StringMatcher.newBuilder().setExact("foo").build(),
  public void createCertProviderClientSslContextProvider_2providers()
            /* certName= */ null,
import io.grpc.xds.internal.security.certprovider.CertificateProviderProvider;
import org.mockito.stubbing.Answer;
            any(Object.class), any(CertificateProvider.DistributorWatcher.class), eq(true)))
                    "gcp_id",
