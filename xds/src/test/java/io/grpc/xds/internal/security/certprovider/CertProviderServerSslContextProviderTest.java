
  public void testProviderForServer_tls() throws Exception {
 */
            CommonBootstrapperTestUtils.getTestBootstrapInfo(),
        CommonCertProviderTestUtils.getPrivateKey(SERVER_1_KEY_FILE),
 * limitations under the License.
    }
                    "gcp_id",
            staticCertValidationContext,
    watcherCaptor[0].updateCertificate(
    // now generate cert update
    assertThat(provider.savedCertChain).isNull();
            downstreamTlsContext,
import java.util.Arrays;
    TestCertificateProvider.createAndRegisterProviderProvider(
    watcherCaptor[0].updateCertificate(
import org.junit.runner.RunWith;
        new CertificateProvider.DistributorWatcher[1];
            new CertificateProvider.DistributorWatcher[1];
  /** Helper method to build CertProviderServerSslContextProvider. */
    return (CertProviderServerSslContextProvider)
                    /* certInstanceName= */ "gcp_id",



    assertThat(provider.savedTrustedRoots).isNotNull();
package io.grpc.xds.internal.security.certprovider;
    // now generate root cert update
    assertThat(provider.savedKey).isNull();
            ImmutableList.of(getCertFromResourceName(SERVER_1_PEM_FILE)));
          /* staticCertValidationContext= */ null,
    TestCallback testCallback =

        .hasMessageThat()
            "gcp_id",
        getSslContextProvider(
                    CommonBootstrapperTestUtils.getTestBootstrapInfo(),
    final CertificateProvider.DistributorWatcher[] watcherCaptor =
    // now generate cert update
      CertificateValidationContext staticCertValidationContext,
    assertThat(testCallback.updatedThrowable).isNotNull();

    assertThat(provider.savedKey).isNull();
    assertThat(provider.savedCertChain).isNull();
                    "cert-default",
        CommonTlsContextTestsUtil.getValueThruCallback(provider);
    queuedExecutor.drain();
  private CertProviderServerSslContextProvider getNewSslContextProvider(
    assertThat(provider.savedCertChain).isNull();

            /* requireClientCert= */ false);
    TestCertificateProvider.createAndRegisterProviderProvider(
import io.grpc.xds.EnvoyServerProtoData;
          /* rootInstanceName= */ null,
                    .build();
 * You may obtain a copy of the License at
  CertificateProviderStore certificateProviderStore;
  }


  }
  @Test

  CertificateProviderRegistry certificateProviderRegistry;
  public void testProviderForServer_mtls() throws Exception {
    assertThat(queuedExecutor.runQueue).isEmpty(); // still empty
import io.grpc.xds.client.CommonBootstrapperTestUtils;
            CommonCertProviderTestUtils.getPrivateKey(SERVER_1_KEY_FILE),
    TestCallback testCallback =
            ImmutableList.of(getCertFromResourceName(SERVER_0_PEM_FILE)));
      fail("exception expected");
    assertThat(provider.getSslContextAndTrustManager()).isNull();
    TestCallback testCallback1 =
    assertThat(provider.savedCertChain).isNull();
    assertThat(provider.savedCertChain).isNull();
            CommonCertProviderTestUtils.getPrivateKey(SERVER_0_KEY_FILE),
    watcherCaptor[0].updateCertificate(
  }
            getNewSslContextProvider(

        getSslContextProvider(
        CommonTlsContextTestsUtil.getValueThruCallback(provider, queuedExecutor);
    assertThat(testCallback.updatedThrowable)
    // just do root cert update: sslContext should still be the same
    }
            CommonTlsContextTestsUtil.getValueThruCallback(provider);
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.doChecksOnSslContext;
  public void testProviderForServer_sslContextException_onError() throws Exception {
 *
    assertThat(provider.savedCertChain).isNotNull();
            ImmutableList.of(getCertFromResourceName(CLIENT_PEM_FILE)));
import io.envoyproxy.envoy.config.core.v3.DataSource;
          /* certInstanceName= */ null,
                    alpnProtocols,
    TestCallback testCallback1 =
                StringMatcher.newBuilder().setExact("bar.com").build())).build();
 * Copyright 2020 The gRPC Authors

  public void testProviderForServer_queueExecutor() throws Exception {
public class CertProviderServerSslContextProviderTest {
      boolean requireClientCert) {
      String certInstanceName,
            .asList(StringMatcher.newBuilder().setExact("foo.com").build(),
    certProviderServerSslContextProviderFactory =
    } catch (NullPointerException expected) {
    assertThat(provider.savedKey).isNotNull();
    assertThat(provider.savedCertChain).isNull();
    return (CertProviderServerSslContextProvider)
            /* rootInstanceName= */ null,
        CommonTlsContextTestsUtil.buildDownstreamTlsContextForCertProviderInstance(
    testCallback1 = CommonTlsContextTestsUtil.getValueThruCallback(provider);
          /* alpnProtocols= */ null,
    assertThat(queuedExecutor.runQueue).isEmpty();
import org.junit.runners.JUnit4;
        new CertificateProvider.DistributorWatcher[1];
        ImmutableList.of(getCertFromResourceName(SERVER_0_PEM_FILE)));
    CertProviderServerSslContextProvider provider =

import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.CA_PEM_FILE;
                    "gcp_id",

        .hasCauseThat()

            downstreamTlsContext,
    TestCertificateProvider.createAndRegisterProviderProvider(
    assertThat(provider.savedTrustedRoots).isNull();
            /* alpnProtocols= */ null,
          CommonBootstrapperTestUtils.getTestBootstrapInfo(),

    assertThat(provider.savedTrustedRoots).isNull();
    assertThat(provider.savedTrustedRoots).isNull();
                    /* alpnProtocols= */ null,
        certificateProviderRegistry, watcherCaptor, "testca", 0);
    watcherCaptor[0].updateCertificate(
            CommonTlsContextTestsUtil.buildNewDownstreamTlsContextForCertProviderInstance(

import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CertificateValidationContext;
    final CertificateProvider.DistributorWatcher[] watcherCaptor =
    TestCallback testCallback =
    assertThat(provider.getSslContextAndTrustManager()).isNotNull();
    assertThat(provider.getSslContextAndTrustManager()).isNotNull();
          .hasMessageThat()
    assertThat(provider.getSslContextAndTrustManager()).isNull();
    assertThat(testCallback1.updatedSslContext).isSameInstanceAs(testCallback.updatedSslContext);
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.SERVER_1_PEM_FILE;
import io.grpc.xds.internal.security.CommonTlsContextTestsUtil;
/*
          .contains("only static certificateValidationContext expected");
    assertThat(provider.savedKey).isNull();
  @Test
    watcherCaptor[0].updateTrustedRoots(ImmutableList.of(getCertFromResourceName(CA_PEM_FILE)));
            rootInstanceName,
        certificateProviderRegistry, watcherCaptor, "testca", 0);

    assertThat(provider.savedKey).isNull();
    watcherCaptor[0].updateCertificate(
import com.google.common.util.concurrent.MoreExecutors;
    try {
    TestCertificateProvider.createAndRegisterProviderProvider(
    // just do root cert update: sslContext should still be the same
            "cert-default",
    assertThat(provider.savedKey).isNotNull();
      assertThat(expected).hasMessageThat().contains("Server SSL requires certInstance");
  }
    assertThat(queuedExecutor.runQueue).hasSize(1);
    final CertificateProvider.DistributorWatcher[] watcherCaptor =
    CertificateValidationContext staticCertValidationContext =
 * you may not use this file except in compliance with the License.
    EnvoyServerProtoData.DownstreamTlsContext downstreamTlsContext =
    doChecksOnSslContext(true, testCallback.updatedSslContext, /* expectedApnProtos= */ null);

import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.SERVER_0_KEY_FILE;
  public void testProviderForServer_certInstanceNull_expectError() throws Exception {
import static org.junit.Assert.fail;
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.SERVER_0_PEM_FILE;
                    /* rootInstanceName= */ "gcp_id",
    assertThat(provider.savedCertChain).isNull();
    // now generate cert update
    TestCallback testCallback =
@RunWith(JUnit4.class)
import io.grpc.xds.client.Bootstrapper;
            certificateProviderRegistry, watcherCaptor, "testca", 0);
                    /* alpnProtocols= */null,
  }
    testCallback1 = CommonTlsContextTestsUtil.getValueThruCallback(provider);
  private CertProviderServerSslContextProviderFactory certProviderServerSslContextProviderFactory;
    assertThat(testCallback1.updatedSslContext).isSameInstanceAs(testCallback.updatedSslContext);
    testCallback1 = CommonTlsContextTestsUtil.getValueThruCallback(provider);
            /* requireClientCert= */ true);
        CommonTlsContextTestsUtil.getValueThruCallback(provider);
            /* staticCertValidationContext= */ null,

            CommonTlsContextTestsUtil.getValueThruCallback(provider);
  @Before
        new CertificateProvider.DistributorWatcher[1];

  @Test
    assertThat(provider.savedKey).isNull();
            certInstanceName,
 *
      watcherCaptor[0].updateTrustedRoots(ImmutableList.of(getCertFromResourceName(CA_PEM_FILE)));
    watcherCaptor[0].updateTrustedRoots(ImmutableList.of(getCertFromResourceName(CA_PEM_FILE)));
  @Test
    final CertificateProvider.DistributorWatcher[] watcherCaptor =
 * Unless required by applicable law or agreed to in writing, software
        certProviderServerSslContextProviderFactory.getProvider(

    assertThat(provider.getSslContextAndTrustManager()).isNull();
                    "root-default",
        CommonCertProviderTestUtils.getPrivateKey(SERVER_0_KEY_FILE),
                    rootInstanceName,
    assertThat(testCallback1.updatedSslContext).isSameInstanceAs(testCallback.updatedSslContext);

    assertThat(provider.savedCertChain).isNull();
    TestCertificateProvider.createAndRegisterProviderProvider(
import static com.google.common.truth.Truth.assertThat;
    certificateProviderRegistry = new CertificateProviderRegistry();
    CertProviderServerSslContextProvider provider =
  }


    CertProviderServerSslContextProvider provider =
    assertThat(provider.getSslContextAndTrustManager()).isNull();

                    requireClientCert);
      Bootstrapper.BootstrapInfo bootstrapInfo,
    // now generate cert update
          boolean requireClientCert) {
            /* staticCertValidationContext= */ null,
      fail("exception expected");

 * distributed under the License is distributed on an "AS IS" BASIS,
    testCallback1 = CommonTlsContextTestsUtil.getValueThruCallback(provider);

    @SuppressWarnings("deprecation")
    watcherCaptor[0].updateTrustedRoots(
    // now update id cert: sslContext should be updated i.e.different from the previous one
  private CertProviderServerSslContextProvider getSslContextProvider(
import org.junit.Test;
          Iterable<String> alpnProtocols,
    assertThat(provider.savedKey).isNull();
    try {
            CertificateValidationContext.newBuilder()
    // now generate cert update

                    staticCertValidationContext,
    assertThat(provider.savedKey).isNull();
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.SERVER_1_KEY_FILE;

    EnvoyServerProtoData.DownstreamTlsContext downstreamTlsContext =
                    CommonBootstrapperTestUtils.getTestBootstrapInfo(),
        CommonTlsContextTestsUtil.getValueThruCallback(provider);
    assertThat(provider.savedTrustedRoots).isNull();
            "gcp_id",
  public void testProviderForServer_mtls_newXds() throws Exception {
    assertThat(provider.savedTrustedRoots).isNotNull();
            CommonCertProviderTestUtils.getPrivateKey(SERVER_0_KEY_FILE),
          String certInstanceName,
    watcherCaptor[0].updateCertificate(
    watcherCaptor[0].updateTrustedRoots(ImmutableList.of(getCertFromResourceName(CA_PEM_FILE)));
import com.google.common.collect.ImmutableList;
 * Licensed under the Apache License, Version 2.0 (the "License");
    // now generate root cert update
    assertThat(provider.savedTrustedRoots).isNull();
    CertProviderServerSslContextProvider provider =

        ImmutableList.of(getCertFromResourceName(SERVER_1_PEM_FILE)));
    // now generate root cert update
            "gcp_id",
          String rootInstanceName,
    TestCertificateProvider.createAndRegisterProviderProvider(
            "root-default",
}
                    /* requireClientCert= */ true);
  }
            new CertificateProvider.DistributorWatcher[1];

      getSslContextProvider(

    assertThat(testCallback1.updatedSslContext).isNotSameInstanceAs(testCallback.updatedSslContext);
  }
    assertThat(provider.savedTrustedRoots).isNull();
    CertProviderServerSslContextProvider provider =
    QueuedExecutor queuedExecutor = new QueuedExecutor();
 *     http://www.apache.org/licenses/LICENSE-2.0
          Bootstrapper.BootstrapInfo bootstrapInfo,
            ImmutableList.of(getCertFromResourceName(SERVER_0_PEM_FILE)));
            ImmutableList.of(getCertFromResourceName(SERVER_0_PEM_FILE)));
    doChecksOnSslContext(true, testCallback.updatedSslContext, /* expectedApnProtos= */ null);
            "gcp_id",
    provider.addCallback(testCallback);
            bootstrapInfo.node().toEnvoyProtoNode(),
    assertThat(provider.getSslContextAndTrustManager()).isNotNull();
      assertThat(expected)
    CertificateValidationContext staticCertValidationContext =
            /* alpnProtocols= */ null,
                    staticCertValidationContext,
    assertThat(provider.savedTrustedRoots).isNull();
            "gcp_id",
        getSslContextProvider(
      Iterable<String> alpnProtocols,
          /* requireClientCert= */ false);
  }
import static io.grpc.xds.internal.security.certprovider.CommonCertProviderTestUtils.getCertFromResourceName;

    assertThat(provider.savedKey).isNull();
            bootstrapInfo.certProviders());
    certificateProviderStore = new CertificateProviderStore(certificateProviderRegistry);
    assertThat(provider.getSslContextAndTrustManager()).isNull();

  public void setUp() throws Exception {
  @Test
        new CertProviderServerSslContextProviderFactory(certificateProviderStore);
        ImmutableList.of(getCertFromResourceName(SERVER_0_PEM_FILE)));
            requireClientCert);
            CommonCertProviderTestUtils.getPrivateKey(SERVER_0_KEY_FILE),
      String rootInstanceName,
            /* requireClientCert= */ true);
            CommonBootstrapperTestUtils.getTestBootstrapInfo(),
    assertThat(provider.savedKey).isNull();
            /* staticCertValidationContext= */ null,
    assertThat(testCallback1.updatedSslContext).isNotSameInstanceAs(testCallback.updatedSslContext);
        certificateProviderRegistry, watcherCaptor, "testca", 0);
  /** Helper method to build CertProviderServerSslContextProvider. */
    doChecksOnSslContext(true, testCallback.updatedSslContext, /* expectedApnProtos= */ null);
/** Unit tests for {@link CertProviderServerSslContextProvider}. */
            certificateProviderRegistry, watcherCaptor, "testca", 0);


    assertThat(provider.getSslContextAndTrustManager()).isNotNull();
    } catch (RuntimeException expected) {
            /* alpnProtocols= */ null,
    assertThat(provider.getSslContextAndTrustManager()).isNotNull();
                    .setTrustedCa(DataSource.newBuilder().setInlineString("foo"))
    // now update id cert: sslContext should be updated i.e.different from the previous one
                    /* requireClientCert= */ true);
            getSslContextProvider(
                    certInstanceName,

    assertThat(provider.savedKey).isNull();
          CertificateValidationContext staticCertValidationContext,
    final CertificateProvider.DistributorWatcher[] watcherCaptor =
        certProviderServerSslContextProviderFactory.getProvider(
    watcherCaptor[0].updateTrustedRoots(

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        certificateProviderRegistry, watcherCaptor, "testca", 0);
            alpnProtocols,
        CommonCertProviderTestUtils.getPrivateKey(SERVER_0_KEY_FILE),
            bootstrapInfo.certProviders());
    assertThat(provider.savedCertChain).isNull();
            bootstrapInfo.node().toEnvoyProtoNode(),
import io.grpc.xds.internal.security.CommonTlsContextTestsUtil.TestCallback;
    doChecksOnSslContext(true, testCallback.updatedSslContext, /* expectedApnProtos= */ null);
                    staticCertValidationContext,
    assertThat(testCallback1.updatedSslContext).isSameInstanceAs(testCallback.updatedSslContext);
import org.junit.Before;
        new CertificateProvider.DistributorWatcher[1];
    assertThat(provider.savedCertChain).isNotNull();
    assertThat(provider.savedCertChain).isNull();
 *
    watcherCaptor[0].updateCertificate(
    TestCallback testCallback = new TestCallback(MoreExecutors.directExecutor());
            CommonBootstrapperTestUtils.getTestBootstrapInfo(),
  @Test
import io.grpc.xds.internal.security.certprovider.CertProviderClientSslContextProviderTest.QueuedExecutor;
 * See the License for the specific language governing permissions and

    assertThat(provider.savedTrustedRoots).isNull();
        ImmutableList.of(getCertFromResourceName(CLIENT_PEM_FILE)));
import io.envoyproxy.envoy.type.matcher.v3.StringMatcher;
    final CertificateProvider.DistributorWatcher[] watcherCaptor =

import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.CLIENT_PEM_FILE;
        CertificateValidationContext.newBuilder().addAllMatchSubjectAltNames(Arrays
        .contains("only static certificateValidationContext expected");
