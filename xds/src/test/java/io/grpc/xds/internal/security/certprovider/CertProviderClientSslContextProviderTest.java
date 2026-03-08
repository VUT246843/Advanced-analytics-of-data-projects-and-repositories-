        new CertificateProvider.DistributorWatcher[1];
    assertThat(provider.savedCertChain).isNotNull();
            getNewSslContextProvider(
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.CLIENT_KEY_FILE;
    doChecksOnSslContext(false, testCallback.updatedSslContext, /* expectedApnProtos= */ null);
                      "cert-default",
    assertThat(provider.getSslContextAndTrustManager()).isNull();
    doChecksOnSslContext(false, testCallback.updatedSslContext, /* expectedApnProtos= */ null);
    CertProviderClientSslContextProvider provider =
        certificateProviderRegistry, watcherCaptor, "testca", 0);
            CertificateValidationContext.newBuilder()
    TestCallback testCallback =
import com.google.common.util.concurrent.MoreExecutors;
    } else {
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.SERVER_1_PEM_FILE;
                "gcp_id",
    testCallback1 = CommonTlsContextTestsUtil.getValueThruCallback(provider);

    

                    .setTrustedCa(DataSource.newBuilder().setInlineString("foo"))
    CertProviderClientSslContextProvider provider =
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.SERVER_0_PEM_FILE;
        new CertificateProvider.DistributorWatcher[1];
    watcherCaptor[0].updateTrustedRoots(ImmutableList.of(getCertFromResourceName(CA_PEM_FILE)));
    final CertificateProvider.DistributorWatcher[] watcherCaptor =


  private CertProviderClientSslContextProviderFactory certProviderClientSslContextProviderFactory;
    doChecksOnSslContext(false, testCallback.updatedSslContext, /* expectedApnProtos= */ null);

/*
        /* alpnProtocols= */ null,

        getSslContextProvider(
    assertThat(testCallback1.updatedSslContext).isSameInstanceAs(testCallback.updatedSslContext);
    assertThat(provider.savedTrustedRoots).isNotNull();
            bootstrapInfo.node().toEnvoyProtoNode(),
import com.google.common.annotations.VisibleForTesting;
    TestCertificateProvider.createAndRegisterProviderProvider(
        certificateProviderRegistry, watcherCaptor, "testca", 0);
    assertThat(provider.savedTrustedRoots).isNotNull();
        /* rootInstanceName= */ null,
    EnvoyServerProtoData.UpstreamTlsContext upstreamTlsContext =
    assertThat(provider.savedCertChain).isNull();
      assertThat(expected)
    assertThat(provider.savedKey).isNull();


  @Test
    assertThat(provider.savedCertChain).isNull();
                        CertificateValidationContext.SystemRootCerts.getDefaultInstance())
  @Before
            upstreamTlsContext,
        CommonTlsContextTestsUtil.getValueThruCallback(provider, queuedExecutor);

              CommonTlsContextTestsUtil.buildNewUpstreamTlsContextForCertProviderInstance(

        new CertProviderClientSslContextProviderFactory(certificateProviderStore);
import java.util.concurrent.ConcurrentLinkedQueue;
        true);

            /* alpnProtocols= */ null,
          CertificateValidationContext staticCertValidationContext) {
  @Test
    @Override
            certProviderClientSslContextProviderFactory.getProvider(

                upstreamTlsContext,
    assertThat(provider.getSslContextAndTrustManager()).isNull();
    assertThat(provider.savedCertChain).isNull();
    
                    CertificateValidationContext.SystemRootCerts.getDefaultInstance())
                "cert-default",

            /* alpnProtocols= */ null,
    TestCertificateProvider.createAndRegisterProviderProvider(

 *
    assertThat(queuedExecutor.runQueue).isEmpty(); // still empty
            /* alpnProtocols= */ null,

          /* certInstanceName= */ null,
    assertThat(provider.savedTrustedRoots).isNull();
                .build(),
            ImmutableList.of(getCertFromResourceName(SERVER_0_PEM_FILE)));
    } catch (UnsupportedOperationException expected) {
    assertThat(provider.savedCertChain).isNull();
              CommonTlsContextTestsUtil.buildUpstreamTlsContextForCertProviderInstance(
  }
        certProviderClientSslContextProviderFactory.getProvider(
      getSslContextProvider(
    doChecksOnSslContext(false, testCallback.updatedSslContext, /* expectedApnProtos= */ null);
    watcherCaptor[0].updateTrustedRoots(ImmutableList.of(getCertFromResourceName(CA_PEM_FILE)));
    assertThat(provider.getSslContextAndTrustManager()).isNotNull();
    // now generate root cert update

    assertThat(provider.savedTrustedRoots).isNull();
    certificateProviderStore = new CertificateProviderStore(certificateProviderRegistry);
    assertThat(provider.getSslContextAndTrustManager()).isNull();
      throws Exception {

import com.google.common.collect.ImmutableList;
 * Licensed under the Apache License, Version 2.0 (the "License");
            CertificateValidationContext.newBuilder()
            /* staticCertValidationContext= */ null, false);
    final CertificateProvider.DistributorWatcher[] watcherCaptor =
    assertThat(provider.savedKey).isNull();
    assertThat(provider.savedTrustedRoots).isNotNull();
          String certInstanceName,
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.SERVER_1_KEY_FILE;
            /* alpnProtocols= */ null,
        CommonTlsContextTestsUtil.getValueThruCallback(provider);
    watcherCaptor[0].updateCertificate(
                    "root-default",
    assertThat(provider.getSslContextAndTrustManager()).isNotNull();
        CommonBootstrapperTestUtils.getTestBootstrapInfo(),
      String rootInstanceName,
                    "gcp_id",
    final CertificateProvider.DistributorWatcher[] watcherCaptor =
    TestCertificateProvider.createAndRegisterProviderProvider(
    assertThat(provider.savedCertChain).isNull();
                      alpnProtocols,
        ImmutableList.of(getCertFromResourceName(CLIENT_PEM_FILE)));
    // now update id cert: sslContext should be updated i.e.different from the previous one
        CommonCertProviderTestUtils.getPrivateKey(CLIENT_KEY_FILE),
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.CA_PEM_FILE;
  private CertProviderClientSslContextProvider getNewSslContextProvider(
    // now generate cert update
            CommonCertProviderTestUtils.getPrivateKey(SERVER_1_KEY_FILE),
      assertThat(expected).hasMessageThat().contains("Unsupported configurations in "

      while ((r = runQueue.poll()) != null) {
    final CertificateProvider.DistributorWatcher[] watcherCaptor =

            "gcp_id",
    TestCertificateProvider.createAndRegisterProviderProvider(
    assertThat(provider.getSslContextAndTrustManager()).isNull();
                bootstrapInfo.certProviders());
        new CertificateProvider.DistributorWatcher[1];
          r.run();

    assertThat(provider.getSslContextAndTrustManager()).isNotNull();
    watcherCaptor[0].updateTrustedRoots(ImmutableList.of(getCertFromResourceName(CA_PEM_FILE)));
    TestCallback testCallback1 =
    assertThat(provider.savedCertChain).isNull();
  }
                    alpnProtocols,
            "gcp_id",
    certificateProviderRegistry = new CertificateProviderRegistry();
                .setSystemRootCerts(

    assertThat(provider.savedCertChain).isNull();
 * you may not use this file except in compliance with the License.
    }

    assertThat(provider.savedTrustedRoots).isNotNull();
    assertThat(provider.savedKey).isNotNull();
}
 * Unless required by applicable law or agreed to in writing, software
                      staticCertValidationContext);
      Logger.getLogger(CertProviderClientSslContextProviderTest.class.getName());
    TestCallback testCallback =
          logger.log(Level.SEVERE, "Exception while executing runnable " + r, e);
      watcherCaptor[0].updateTrustedRoots(ImmutableList.of(getCertFromResourceName(CA_PEM_FILE)));
            "gcp_id",
        .hasCauseThat()
    watcherCaptor[0].updateCertificate(

    // now generate root cert update
            getSslContextProvider(
    assertThat(provider.savedTrustedRoots).isNull();
    assertThat(testCallback.updatedThrowable)
    // Generate cert update
                    rootInstanceName,
        ImmutableList.of(getCertFromResourceName(SERVER_1_PEM_FILE)));
        new CertificateProvider.DistributorWatcher[1];
    // just do root cert update: sslContext should still be the same
          /* alpnProtocols= */ null,

    }
    assertThat(provider.getSslContextAndTrustManager()).isNull();
    assertThat(testCallback1.updatedSslContext).isNotSameInstanceAs(testCallback.updatedSslContext);
 *
    assertThat(queuedExecutor.runQueue).isEmpty();

    }
  }
          Iterable<String> alpnProtocols,

    CertProviderClientSslContextProvider provider =
    @VisibleForTesting final Queue<Runnable> runQueue = new ConcurrentLinkedQueue<>();
    assertThat(provider.savedKey).isNull();
  public void testProviderForClient_systemRootCerts_regularTls() {
@RunWith(JUnit4.class)
  public void testProviderForClient_queueExecutor() throws Exception {
import static io.grpc.xds.internal.security.certprovider.CommonCertProviderTestUtils.getCertFromResourceName;
        new CertificateProvider.DistributorWatcher[1];
    assertThat(provider.savedKey).isNull();
      upstreamTlsContext =
    assertThat(provider.getSslContextAndTrustManager()).isNotNull();
    try {
import java.util.concurrent.Executor;
            new CertificateProvider.DistributorWatcher[1];
          .hasMessageThat()

            CommonTlsContextTestsUtil.buildNewUpstreamTlsContextForCertProviderInstance(
        CommonTlsContextTestsUtil.getValueThruCallback(provider);
            certificateProviderRegistry, watcherCaptor, "testca", 0);
  }
        getSslContextProvider(

                      staticCertValidationContext);
    CertProviderClientSslContextProvider provider =
        new CertificateProvider.DistributorWatcher[1];
    testCallback1 = CommonTlsContextTestsUtil.getValueThruCallback(provider);

            ImmutableList.of(getCertFromResourceName(CLIENT_PEM_FILE)));
                      "root-default",

                      "cert-default",
                    staticCertValidationContext);
    assertThat(provider.savedCertChain).isNull();
    TestCertificateProvider.createAndRegisterProviderProvider(
        } catch (RuntimeException e) {
      throws Exception {
            CommonBootstrapperTestUtils.getTestBootstrapInfo(),
            bootstrapInfo.certProviders());
        CommonCertProviderTestUtils.getPrivateKey(CLIENT_KEY_FILE),
            CommonCertProviderTestUtils.getPrivateKey(CLIENT_KEY_FILE),
    assertThat(provider.savedKey).isNull();
import org.junit.runner.RunWith;

      Iterable<String> alpnProtocols,
    assertThat(provider.savedCertChain).isNull();
    TestCallback testCallback =
    assertThat(testCallback1.updatedSslContext).isSameInstanceAs(testCallback.updatedSslContext);
            null,
            true);
    assertThat(provider.savedKey).isNull();
    watcherCaptor[0].updateCertificate(
    watcherCaptor[0].updateCertificate(
    doChecksOnSslContext(false, testCallback.updatedSslContext, /* expectedApnProtos= */ null);
    watcherCaptor[0].updateTrustedRoots(

            CommonBootstrapperTestUtils.getTestBootstrapInfo(),
  }

        ImmutableList.of(getCertFromResourceName(SERVER_1_PEM_FILE)));
            CommonTlsContextTestsUtil.getValueThruCallback(provider);

    watcherCaptor[0].updateTrustedRoots(ImmutableList.of(getCertFromResourceName(CA_PEM_FILE)));
  }
    public synchronized void drain() {
    assertThat(testCallback1.updatedSslContext).isNotSameInstanceAs(testCallback.updatedSslContext);
  @Test
    try {
    TestCallback testCallback =
    TestCallback testCallback =
    assertThat(provider.savedKey).isNull();
    assertThat(provider.savedKey).isNull();
  }
    // Generate root cert update
    TestCallback testCallback = new TestCallback(MoreExecutors.directExecutor());
        CommonTlsContextTestsUtil.getValueThruCallback(provider);
            CommonBootstrapperTestUtils.getTestBootstrapInfo(),
    TestCertificateProvider.createAndRegisterProviderProvider(
    assertThat(provider.savedTrustedRoots).isNull();
 *     http://www.apache.org/licenses/LICENSE-2.0
      CertificateValidationContext staticCertValidationContext,
      runQueue.add(checkNotNull(r, "'r' must not be null."));
  public void testProviderForClient_systemRootCerts_mtls() throws Exception {
    assertThat(provider.getSslContextAndTrustManager()).isNotNull();
  @Test
          CommonBootstrapperTestUtils.getTestBootstrapInfo(),
          String rootInstanceName,
  public void testProviderForClient_mtls_newXds() throws Exception {
  }
          + "UpstreamTlsContext!");
            "gcp_id",
            CommonBootstrapperTestUtils.getTestBootstrapInfo(),
            CommonTlsContextTestsUtil.buildCommonTlsContextWithDeprecatedCertProviderInstance(
package io.grpc.xds.internal.security.certprovider;
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.CLIENT_PEM_FILE;
    assertThat(provider.savedKey).isNotNull();
 * You may obtain a copy of the License at
    final CertificateProvider.DistributorWatcher[] watcherCaptor =
  }
    watcherCaptor[0].updateCertificate(
public class CertProviderClientSslContextProviderTest {
          // Log it and keep going.
    assertThat(provider.savedTrustedRoots).isNull();
    // now generate cert update
                    .build();
import io.grpc.xds.client.Bootstrapper;
import io.envoyproxy.envoy.config.core.v3.DataSource;
    assertThat(provider.getSslContextAndTrustManager()).isNull();
    assertThat(provider.savedTrustedRoots).isNull();

    assertThat(provider.savedKey).isNull();
            "gcp_id",
        CertificateValidationContext.newBuilder()
        certificateProviderRegistry, watcherCaptor, "testca", 0);
    } catch (RuntimeException expected) {
    testCallback1 = CommonTlsContextTestsUtil.getValueThruCallback(provider);
  /** Helper method to build CertProviderClientSslContextProvider. */
    // just do root cert update: sslContext should still be the same
/** Unit tests for {@link CertProviderClientSslContextProvider}. */
                    /* alpnProtocols= */null,
        .hasMessageThat()
    doChecksOnSslContext(false, testCallback.updatedSslContext, /* expectedApnProtos= */ null);
    assertThat(provider.getSslContextAndTrustManager()).isNull();
        CommonCertProviderTestUtils.getPrivateKey(SERVER_1_KEY_FILE),
import io.grpc.xds.EnvoyServerProtoData;
        certificateProviderRegistry, watcherCaptor, "testca", 0);
  CertificateProviderRegistry certificateProviderRegistry;
            /* staticCertValidationContext= */ null, false);
        CommonTlsContextTestsUtil.getValueThruCallback(provider);
  public void testProviderForClient_tls() throws Exception {
                null,
                CertificateValidationContext.SystemRootCerts.newBuilder().build())
    CertProviderClientSslContextProvider provider =
    CertProviderClientSslContextProvider provider =
  private static final Logger logger =
import org.junit.Before;
        certificateProviderRegistry, watcherCaptor, "testca", 0);
    assertThat(provider.savedKey).isNull();
    assertThat(watcherCaptor[0]).isNull();
  public void testProviderForClient_deprecatedCertProviderField() throws Exception {
      fail("exception expected");
    CertProviderClientSslContextProvider provider =

            /* alpnProtocols= */ null,
    assertThat(provider.savedKey).isNull();
        try {
    assertThat(provider.savedKey).isNull();
                    "gcp_id",
    // now update id cert: sslContext should be updated i.e.different from the previous one
    TestCallback testCallback =
    final CertificateProvider.DistributorWatcher[] watcherCaptor =
                bootstrapInfo.node().toEnvoyProtoNode(),
      }
        certificateProviderRegistry, watcherCaptor, "testca", 0);
  @Test
    TestCallback testCallback1 =
    assertThat(provider.getSslContextAndTrustManager()).isNotNull();
        certificateProviderRegistry, watcherCaptor, "testca", 0);
            upstreamTlsContext,
    assertThat(provider.getSslContextAndTrustManager()).isNotNull();
    assertThat(provider.savedCertChain).isNotNull();
            ImmutableList.of(getCertFromResourceName(SERVER_1_PEM_FILE)));

    assertThat(provider.savedCertChain).isNull();
import java.util.logging.Logger;
        CommonTlsContextTestsUtil.getValueThruCallback(provider);
    assertThat(provider.savedKey).isNull();
        CommonTlsContextTestsUtil.getValueThruCallback(provider);
    watcherCaptor[0].updateCertificate(
 * Copyright 2020 The gRPC Authors
            CommonBootstrapperTestUtils.getTestBootstrapInfo(),
    assertThat(queuedExecutor.runQueue).hasSize(1);
    final CertificateProvider.DistributorWatcher[] watcherCaptor =
    testCallback1 = CommonTlsContextTestsUtil.getValueThruCallback(provider);
    CertificateValidationContext staticCertValidationContext =
    watcherCaptor[0].updateTrustedRoots(ImmutableList.of(getCertFromResourceName(CA_PEM_FILE)));
    queuedExecutor.drain();

                .build(),
    public synchronized void execute(Runnable r) {
    assertThat(provider.savedTrustedRoots).isNull();
    assertThat(provider.savedCertChain).isNull();
    watcherCaptor[0].updateCertificate(

    // now generate root cert update
                    /* staticCertValidationContext= */ null);
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CertificateValidationContext;
    }
    return (CertProviderClientSslContextProvider)
      Bootstrapper.BootstrapInfo bootstrapInfo,
    assertThat(testCallback1.updatedSslContext).isSameInstanceAs(testCallback.updatedSslContext);
  @Test
        getSslContextProvider(
    assertThat(provider.savedKey).isNull();
                      certInstanceName,
    QueuedExecutor queuedExecutor = new QueuedExecutor();
  private CertProviderClientSslContextProvider getSslContextProvider(
import io.grpc.xds.internal.security.CommonTlsContextTestsUtil;
            new CertificateProvider.DistributorWatcher[1];
    assertThat(provider.savedCertChain).isNull();
                      rootInstanceName,
    TestCertificateProvider.createAndRegisterProviderProvider(
    assertThat(testCallback.updatedThrowable).isNotNull();
      boolean useSystemRootCerts) {
import org.junit.Test;
        ImmutableList.of(getCertFromResourceName(CLIENT_PEM_FILE)));
  @Test
  public void testProviderForClient_sslContextException_onError() throws Exception {
    TestCertificateProvider.createAndRegisterProviderProvider(
        ImmutableList.of(getCertFromResourceName(SERVER_0_PEM_FILE)));

    assertThat(provider.savedCertChain).isNull();
    // now generate cert update
  }
    assertThat(provider.savedCertChain).isNull();
    return (CertProviderClientSslContextProvider)
  public void testProviderForClient_mtls() throws Exception {
    assertThat(provider.savedCertChain).isNull();
            /* certInstanceName= */ null,
    assertThat(testCallback1.updatedSslContext).isSameInstanceAs(testCallback.updatedSslContext);
  public void setUp() throws Exception {
          Bootstrapper.BootstrapInfo bootstrapInfo,
    assertThat(provider.savedTrustedRoots).isNull();
    }
  }
            certificateProviderRegistry, watcherCaptor, "testca", 0);
import org.junit.runners.JUnit4;
    assertThat(provider.savedKey).isNull();
    assertThat(provider.savedCertChain).isNotNull();

import io.grpc.xds.client.CommonBootstrapperTestUtils;
 */
            CertificateValidationContext.newBuilder()
        CommonTlsContextTestsUtil.getValueThruCallback(provider);

          /* rootInstanceName= */ null,


            .build(), false);
    assertThat(provider.savedCertChain).isNull();
    testCallback1 = CommonTlsContextTestsUtil.getValueThruCallback(provider);
        }
        .contains("only static certificateValidationContext expected");
        getSslContextProvider(

          /* staticCertValidationContext= */ null, false);
    assertThat(testCallback.updatedSslContext).isEqualTo(provider.getSslContextAndTrustManager());
                    staticCertValidationContext, false);
                    CommonBootstrapperTestUtils.getTestBootstrapInfo(),
        new EnvoyServerProtoData.UpstreamTlsContext(

            bootstrapInfo.node().toEnvoyProtoNode(),
    if (useSystemRootCerts) {
 * limitations under the License.
    certProviderClientSslContextProviderFactory =
                      alpnProtocols,
    assertThat(provider.savedKey).isNull();
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.doChecksOnSslContext;



    assertThat(provider.getSslContextAndTrustManager()).isNull();
import java.util.logging.Level;
        ImmutableList.of(getCertFromResourceName(CLIENT_PEM_FILE)));
  static class QueuedExecutor implements Executor {
            CommonTlsContextTestsUtil.getValueThruCallback(provider);

 * See the License for the specific language governing permissions and
import static com.google.common.base.Preconditions.checkNotNull;
    // Build UpstreamTlsContext using deprecated field
    // now generate cert update
        getSslContextProvider(

            "gcp_id",
    Bootstrapper.BootstrapInfo bootstrapInfo = CommonBootstrapperTestUtils.getTestBootstrapInfo();
  public void testProviderForClient_rootInstanceNull_but_isUsingSystemRootCerts_valid()
    final CertificateProvider.DistributorWatcher[] watcherCaptor =

    assertThat(provider.savedTrustedRoots).isNull();
  @Test
    watcherCaptor[0].updateTrustedRoots(
    TestCallback testCallback1 =
    EnvoyServerProtoData.UpstreamTlsContext upstreamTlsContext =
    getSslContextProvider(
    EnvoyServerProtoData.UpstreamTlsContext upstreamTlsContext;
                    CommonBootstrapperTestUtils.getTestBootstrapInfo(),
    assertThat(provider.savedTrustedRoots).isNull();
            .setSystemRootCerts(
    /** A list of Runnables to be run in order. */
                /* alpnProtocols= */ null,

                      certInstanceName,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
                "gcp_id",
    TestCertificateProvider.createAndRegisterProviderProvider(
        ImmutableList.of(getCertFromResourceName(CLIENT_PEM_FILE)));
        certProviderClientSslContextProviderFactory.getProvider(
            certificateProviderRegistry, watcherCaptor, "testca", 0);
  public void testProviderForClient_rootInstanceNull_and_notUsingSystemRootCerts_expectError()
        CommonCertProviderTestUtils.getPrivateKey(SERVER_1_KEY_FILE),
  }
import java.util.Queue;
                    /* alpnProtocols= */ null,
            bootstrapInfo.certProviders());
            /* staticCertValidationContext= */ null, false);
    assertThat(provider.getSslContextAndTrustManager()).isNotNull();
    assertThat(testCallback1.updatedSslContext).isNotSameInstanceAs(testCallback.updatedSslContext);
import io.grpc.xds.internal.security.CommonTlsContextTestsUtil.TestCallback;
                /* staticCertValidationContext= */ null));
    final CertificateProvider.DistributorWatcher[] watcherCaptor =
  CertificateProviderStore certificateProviderStore;
  @Test
 *
  @Test
    TestCertificateProvider.createAndRegisterProviderProvider(
    assertThat(provider.savedKey).isNotNull();
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
                "root-default",
            new CertificateProvider.DistributorWatcher[1];
    // now generate root cert update
                    /* certInstanceName= */ null,
                      "root-default",
    assertThat(provider.getSslContextAndTrustManager()).isNotNull();
      Runnable r;
    watcherCaptor[0].updateCertificate(
                    "cert-default",
    CertProviderClientSslContextProvider provider =
                    "gcp_id",
      String certInstanceName,
        new CertificateProvider.DistributorWatcher[1];

      upstreamTlsContext =
        CommonCertProviderTestUtils.getPrivateKey(CLIENT_KEY_FILE),
    assertThat(provider.savedTrustedRoots).isNotNull();
          .contains("only static certificateValidationContext expected");

                null,
                      rootInstanceName,

    assertThat(provider.savedTrustedRoots).isNotNull();
    final CertificateProvider.DistributorWatcher[] watcherCaptor =
  /** Helper method to build CertProviderClientSslContextProvider. */
import static com.google.common.truth.Truth.assertThat;

        CommonCertProviderTestUtils.getPrivateKey(CLIENT_KEY_FILE),
      fail("exception expected");
                .setSystemRootCerts(
import static org.junit.Assert.fail;
        (CertProviderClientSslContextProvider)

    provider.addCallback(testCallback);
                    certInstanceName,
        /* certInstanceName= */ null,
    // now update id cert: sslContext should be updated i.e. different from the previous one
    TestCallback testCallback =
    assertThat(testCallback1.updatedSslContext).isSameInstanceAs(testCallback.updatedSslContext);
  }
