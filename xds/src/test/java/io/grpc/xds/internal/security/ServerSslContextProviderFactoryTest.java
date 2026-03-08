            "gcp_id",
    downstreamTlsContext =
            "root-default",
    DownstreamTlsContext downstreamTlsContext =
            /* requireClientCert= */ true);

    SslContextProvider sslContextProvider =
            new CertificateProvider.DistributorWatcher[1];
            /* alpnProtocols= */ null,
    CertificateValidationContext staticCertValidationContext =
    Bootstrapper.BootstrapInfo bootstrapInfo = CommonBootstrapperTestUtils.getTestBootstrapInfo();
 * distributed under the License is distributed on an "AS IS" BASIS,
            "file_provider",
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CommonTlsContext;
        new CertificateProvider.DistributorWatcher[1];

            new ServerSslContextProviderFactory(
import org.junit.Before;
            "cert-default",
        new EnvoyServerProtoData.DownstreamTlsContext(
@RunWith(JUnit4.class)
    certProviderServerSslContextProviderFactory =
    DownstreamTlsContext downstreamTlsContext =
    assertThat(sslContextProvider.getClass().getSimpleName()).isEqualTo(
  @Test
      throws XdsInitializationException {
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CertificateValidationContext;
        serverSslContextProviderFactory.create(downstreamTlsContext);
import io.grpc.xds.internal.security.certprovider.CertificateProviderRegistry;
    certificateProviderStore = new CertificateProviderStore(certificateProviderRegistry);
    serverSslContextProviderFactory =
import io.grpc.xds.internal.security.certprovider.CertProviderServerSslContextProviderFactory;
                    "root-default",
        "CertProviderServerSslContextProvider");
        ClientSslContextProviderFactoryTest.addFilenames(builder, "foo.pem", "foo.key", "root.pem");
    createAndRegisterProviderProvider(certificateProviderRegistry, watcherCaptor, "testca", 0);
        "CertProviderServerSslContextProvider");
            "root-default",
  @Test
                    "gcp_id",
import io.grpc.xds.client.Bootstrapper;
  public void createCertProviderServerSslContextProvider_onlyCertInstance()
    verifyWatcher(sslContextProvider, watcherCaptor[0], true);
            .addAllMatchSubjectAltNames(
  CertificateProviderRegistry certificateProviderRegistry;
      throws XdsInitializationException {
  public void createNewCertProviderServerSslContextProvider_withSans()
                    /* rootCertName= */ null,
  @Test

import com.google.common.collect.ImmutableSet;
import static io.grpc.xds.internal.security.ClientSslContextProviderFactoryTest.createAndRegisterProviderProvider;
    Bootstrapper.BootstrapInfo bootstrapInfo = CommonBootstrapperTestUtils.getTestBootstrapInfo();
  public void createCertProviderServerSslContextProvider_withStaticContext()
    createAndRegisterProviderProvider(
 * See the License for the specific language governing permissions and
                ImmutableSet.of(
    createAndRegisterProviderProvider(certificateProviderRegistry, watcherCaptor, "testca", 0);
    SslContextProvider sslContextProvider =
            "file_provider",
package io.grpc.xds.internal.security;
 */
    certificateProviderRegistry = new CertificateProviderRegistry();
import org.junit.runner.RunWith;
                    /* alpnProtocols= */ null,
import static io.grpc.xds.internal.security.ClientSslContextProviderFactoryTest.verifyWatcher;
            new CertificateProvider.DistributorWatcher[1];
                    /* requireClientCert= */ true);
    createAndRegisterProviderProvider(certificateProviderRegistry, watcherCaptor, "testca", 0);
    assertThat(sslContextProvider.getClass().getSimpleName()).isEqualTo(
        CommonTlsContextTestsUtil.buildDownstreamTlsContextForCertProviderInstance(
/** Unit tests for {@link ServerSslContextProviderFactory}. */
            /* requireClientCert= */ true);
        "CertProviderServerSslContextProvider");
        new CertificateProvider.DistributorWatcher[2];
import static com.google.common.truth.Truth.assertThat;
import io.grpc.xds.internal.security.certprovider.CertificateProvider;
}
 *
            /* alpnProtocols= */ null,
            "gcp_id",
            "cert-default",
                    StringMatcher.newBuilder().setExact("bar").build()))
            /* alpnProtocols= */ null,
    final CertificateProvider.DistributorWatcher[] watcherCaptor =

                    "gcp_id",
    SslContextProvider sslContextProvider =
    verifyWatcher(sslContextProvider, watcherCaptor[0], false);
                    bootstrapInfo, certProviderServerSslContextProviderFactory);
    Bootstrapper.BootstrapInfo bootstrapInfo = CommonBootstrapperTestUtils.getTestBootstrapInfo();
            /* requireClientCert= */ true);

                    staticCertValidationContext,
                            ImmutableSet.of(
 * limitations under the License.

            "gcp_id",
    DownstreamTlsContext downstreamTlsContext =
            serverSslContextProviderFactory.create(downstreamTlsContext);
                    bootstrapInfo, certProviderServerSslContextProviderFactory);
  CertProviderServerSslContextProviderFactory certProviderServerSslContextProviderFactory;
            staticCertValidationContext,
/*
    final CertificateProvider.DistributorWatcher[] watcherCaptor =
        CommonTlsContextTestsUtil.buildDownstreamTlsContextForCertProviderInstance(
    assertThat(sslContextProvider.getClass().getSimpleName()).isEqualTo(
    SslContextProvider sslContextProvider =
        "CertProviderServerSslContextProvider");
    sslContextProvider =
        new CertProviderServerSslContextProviderFactory(certificateProviderStore);
    createAndRegisterProviderProvider(certificateProviderRegistry, watcherCaptor, "testca", 0);

        "CertProviderServerSslContextProvider");
    serverSslContextProviderFactory =
  public void setUp() {
    CommonTlsContext.Builder builder = downstreamTlsContext.getCommonTlsContext().toBuilder();
    assertThat(sslContextProvider.getClass().getSimpleName()).isEqualTo(
            "gcp_id",
                    /* staticCertValidationContext= */ null,
                    .addAllMatchSubjectAltNames(

        serverSslContextProviderFactory.create(downstreamTlsContext);
    SslContextProvider sslContextProvider =
    SslContextProvider sslContextProvider =
        new CertificateProvider.DistributorWatcher[1];
            .build();
        CommonTlsContextTestsUtil.buildNewDownstreamTlsContextForCertProviderInstance(
    serverSslContextProviderFactory =
            "cert-default",
  }
    CertificateValidationContext staticCertValidationContext =
                    "gcp_id",

        serverSslContextProviderFactory.create(downstreamTlsContext);
    serverSslContextProviderFactory =
  @Test
  }
                    StringMatcher.newBuilder().setExact("foo").build(),
    serverSslContextProviderFactory =
        CommonTlsContextTestsUtil.buildDownstreamTlsContextForCertProviderInstance(
 * Licensed under the Apache License, Version 2.0 (the "License");
    createAndRegisterProviderProvider(
    Bootstrapper.BootstrapInfo bootstrapInfo = CommonBootstrapperTestUtils.getTestBootstrapInfo();
    @SuppressWarnings("deprecation")
    verifyWatcher(sslContextProvider, watcherCaptor[1], true);
    final CertificateProvider.DistributorWatcher[] watcherCaptor =
  public void bothPresent_expectCertProviderServerSslContextProvider()
                                    StringMatcher.newBuilder().setExact("foo").build(),
                    "cert-default",
 * Copyright 2019 The gRPC Authors
import io.grpc.xds.EnvoyServerProtoData.DownstreamTlsContext;
 * Unless required by applicable law or agreed to in writing, software
            "cert-default",
            "root-default",
  public void createCertProviderServerSslContextProvider_2providers()

    verifyWatcher(sslContextProvider, watcherCaptor[0], true);
            /* staticCertValidationContext= */ null,
 *
            "root-default",
import org.junit.Test;

 * You may obtain a copy of the License at
    Bootstrapper.BootstrapInfo bootstrapInfo = CommonBootstrapperTestUtils.getTestBootstrapInfo();


            new ServerSslContextProviderFactory(
        serverSslContextProviderFactory.create(downstreamTlsContext);
 *     http://www.apache.org/licenses/LICENSE-2.0
                    bootstrapInfo, certProviderServerSslContextProviderFactory);
    DownstreamTlsContext downstreamTlsContext =

    createAndRegisterProviderProvider(certificateProviderRegistry, watcherCaptor, "testca", 0);
  }
                    bootstrapInfo, certProviderServerSslContextProviderFactory);
import io.grpc.xds.internal.security.certprovider.CertificateProviderStore;
            /* requireClientCert= */ true);
  }
  }

        new CertificateProvider.DistributorWatcher[2];
    @SuppressWarnings("deprecation")
        serverSslContextProviderFactory.create(downstreamTlsContext);
            builder.build(), downstreamTlsContext.isRequireClientCertificate());
        "CertProviderServerSslContextProvider");
            bootstrapInfo, certProviderServerSslContextProviderFactory);
  @Test
import io.grpc.xds.EnvoyServerProtoData;
            "gcp_id",

            /* staticCertValidationContext= */ null,

            new ServerSslContextProviderFactory(
public class ServerSslContextProviderFactoryTest {
            /* staticCertValidationContext= */ null,
    DownstreamTlsContext downstreamTlsContext =
  }
    verifyWatcher(sslContextProvider, watcherCaptor[0], true);
 * you may not use this file except in compliance with the License.
      throws XdsInitializationException {
      throws XdsInitializationException {
                    /* alpnProtocols= */ null,

            CommonTlsContextTestsUtil.buildDownstreamTlsContextForCertProviderInstance(
            new ServerSslContextProviderFactory(
        new ServerSslContextProviderFactory(
 *
  }
                    bootstrapInfo, certProviderServerSslContextProviderFactory);
import io.grpc.xds.client.XdsInitializationException;
                                    StringMatcher.newBuilder().setExact("bar").build()))
    final CertificateProvider.DistributorWatcher[] watcherCaptor =
        "CertProviderServerSslContextProvider");
    createAndRegisterProviderProvider(certificateProviderRegistry, watcherCaptor, "testca", 0);
  public void createCertProviderServerSslContextProvider() throws XdsInitializationException {

    final CertificateProvider.DistributorWatcher[] watcherCaptor =
import org.junit.runners.JUnit4;

            CertificateValidationContext.newBuilder()
  CertificateProviderStore certificateProviderStore;
    verifyWatcher(sslContextProvider, watcherCaptor[0], true);
            "gcp_id",
    final CertificateProvider.DistributorWatcher[] watcherCaptor =
                    /* requireClientCert= */ true);

import io.grpc.xds.client.CommonBootstrapperTestUtils;
    verifyWatcher(sslContextProvider, watcherCaptor[1], true);
    assertThat(sslContextProvider.getClass().getSimpleName()).isEqualTo(
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
            serverSslContextProviderFactory.create(downstreamTlsContext);
            CommonTlsContextTestsUtil.buildDownstreamTlsContextForCertProviderInstance(
        CertificateValidationContext.newBuilder()
  @Test
    serverSslContextProviderFactory =
                    "cert-default",
                    .build();
import io.envoyproxy.envoy.type.matcher.v3.StringMatcher;
            /* alpnProtocols= */ null,
                    /* rootInstanceName= */ null,
            new ServerSslContextProviderFactory(
    assertThat(sslContextProvider.getClass().getSimpleName()).isEqualTo(

    verifyWatcher(sslContextProvider, watcherCaptor[0], false);
    assertThat(sslContextProvider.getClass().getSimpleName()).isEqualTo(
    builder =
    // verify that bootstrapInfo is cached...
  ServerSslContextProviderFactory serverSslContextProviderFactory;
        certificateProviderRegistry, watcherCaptor, "file_watcher", 1);
  @Before
      throws XdsInitializationException {
    DownstreamTlsContext downstreamTlsContext =
        certificateProviderRegistry, watcherCaptor, "file_watcher", 1);
    Bootstrapper.BootstrapInfo bootstrapInfo = CommonBootstrapperTestUtils.getTestBootstrapInfo();
