        Grpc.newChannelBuilder(
        tlsContextManager);
        return new FakeNameResolverFactory(expectedUri);
import io.grpc.xds.EnvoyServerProtoData.DownstreamTlsContext;
    }
  }
    xdsClient.deliverLdsUpdate(LdsUpdate.forTcpListener(listener));
    }
            downstreamTlsContext,
    return trustStoreFile.toPath();
              CLIENT_PEM_FILE, true, SNI_IN_UTC, false, "", false, false);
            new ArrayList<NamedFilterConfig>());

  /** mTLS with Spiffe Trust Bundle - client auth enabled - using {@link XdsChannelCredentials}
  private FakeXdsClient xdsClient = new FakeXdsClient();
          setBootstrapInfoAndBuildDownstreamTlsContext(SERVER_1_PEM_FILE, null, null, null, null,
    String fullPath = "/" + SimpleServiceGrpc.SERVICE_NAME + "/" + "UnaryRpc";
   * certs based on the system properties. But updating the cache is not thread-safe and can cause a
  public void tearDown() throws IOException {
 * See the License for the specific language governing permissions and
        getBlockingStub(/* upstreamTlsContext= */ null,
      UpstreamTlsContext upstreamTlsContext =
    bootstrapInfoForServer = CommonBootstrapperTestUtils
    } finally {
   * Use system root ca cert for TLS channel - no mTLS.
import io.grpc.testing.protobuf.SimpleResponse;
        Throwable t = settableFuture.get();

            BAD_SERVER_KEY_FILE, BAD_SERVER_PEM_FILE, CA_PEM_FILE);
      }
      @Override
  public void tlsClientServer_autoSniValidation_noSniApplicable_usesMatcherFromCmnVdnCtx()

      assertThat(e.getCause().getCause().getMessage()).isEqualTo(
  private FakeXdsClientPoolFactory fakePoolFactory = new FakeXdsClientPoolFactory(xdsClient);
    return CommonTlsContextTestsUtil
          settableFuture.set(null);
      assertThat(e.getCause()).isInstanceOf(SSLHandshakeException.class);

      boolean useCombinedValidationContext,
    public NameResolver newNameResolver(final URI targetUri, NameResolver.Args args) {
    }
    Path trustStoreFilePath = getCacertFilePathForTestCa();
    UpstreamTlsContext upstreamTlsContext = setBootstrapInfoAndBuildUpstreamTlsContext(
import io.grpc.ManagedChannelBuilder;
            Arrays.asList(Route.forAction(routeMatch, null,
    try {

      assertThat(sre).hasCauseThat().isInstanceOf(NotSslRecordException.class);
      setTrustStoreSystemProperties(trustStoreFilePath.toAbsolutePath().toString());
      fail("exception expected");
        .buildUpstreamTlsContext("google_cloud_private_spiffe-client", hasIdentityCert);
import io.grpc.xds.internal.security.CommonTlsContextTestsUtil;
      throws Exception {
  private void setTrustStoreSystemProperties(String trustStoreFilePath) throws Exception {
  }
    SimpleServiceGrpc.SimpleServiceBlockingStub blockingStub =
      clearTrustStoreSystemProperties();
import io.grpc.xds.internal.security.TlsContextManagerImpl;
  }
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.BAD_SERVER_KEY_FILE;
              "server1.test.google.in",
import javax.net.ssl.TrustManagerFactory;
    DownstreamTlsContext downstreamTlsContext =
        new InetSocketAddress(Inet4Address.getLoopbackAddress(), port);
              CLIENT_PEM_FILE, true,
      clearTrustStoreSystemProperties();
      assertThat(unaryRpc(/* requestMessage= */ "buddy", blockingStub)).isEqualTo("Hello buddy");
    if (overrideAuthority != null) {
      void resolved() {
    }
              false,
      if (settableFuture.isDone()) {

    cleanupRule.register(xdsServer);

      assertThat(sre).hasCauseThat().hasMessageThat().isEqualTo("General OpenSslEngine problem");
      clearTrustStoreSystemProperties();

    factory.init((KeyStore) null);
      }
      assertThat(unaryRpc("buddy", blockingStub)).isEqualTo("Hello buddy");
      throws Exception {
            ImmutableMap.<String, FilterConfig>of());
              null, false, false);
        "filter-chain-foo", filterChainMatch, httpConnectionManager, tlsContext,

      public String getServiceAuthority() {
      unaryRpc(/* requestMessage= */ "buddy", blockingStub);
  @Test
  }
    UpstreamTlsContext upstreamTlsContext = setBootstrapInfoAndBuildUpstreamTlsContext(
      }
import io.grpc.xds.internal.security.certprovider.FileWatcherCertificateProviderProvider;
            CA_PEM_FILE, null, null, null, null, null);
    } finally {
      this.expectedUri = expectedUri;

  }
import java.security.KeyStore;
      return true;
              null, false, true);
            ConnectionSourceType.ANY,

    final class FakeNameResolver extends NameResolver {
    } catch (StatusRuntimeException sre) {
            .addService(new SimpleServiceImpl());
      assertThat(sre.getCause().getCause().getMessage())
      DownstreamTlsContext downstreamTlsContext)

import org.junit.runners.Parameterized.Parameters;
    SimpleServiceGrpc.SimpleServiceBlockingStub blockingStub =
  }

        sslContextProviderSupplier.close();
      return CommonTlsContextTestsUtil.buildUpstreamTlsContextForCertProviderInstance(
      UpstreamTlsContext upstreamTlsContext =
      assertThat(unaryRpc(/* requestMessage= */ "buddy", blockingStub)).isEqualTo("Hello buddy");
  @Test

    buildServerWithTlsContext(downstreamTlsContext);
      fail("exception expected");
  private void buildServer(
    // for TLS, client only uses trustCa
    protected int priority() {
                  StringMatcher.newBuilder()

    // for TLS, client only needs trustCa, so BAD certs don't matter
  }
  @Test
        CLIENT_KEY_FILE, CLIENT_PEM_FILE, null, false);
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.BAD_CLIENT_PEM_FILE;
    }
import org.junit.After;
  @Test
    SimpleServiceGrpc.SimpleServiceBlockingStub blockingStub =
          getBlockingStub(upstreamTlsContext, /* overrideAuthority= */ OVERRIDE_AUTHORITY);
      responseObserver.onCompleted();
    static final class Builder {
    try {
  private int port;


      UpstreamTlsContext upstreamTlsContext =
    // for TLS, client only needs trustCa

      setTrustStoreSystemProperties(trustStoreFilePath.toAbsolutePath().toString());
        getBlockingStub(/* upstreamTlsContext= */ null, /* overrideAuthority= */ null);
  @Test
  @Test
  }
              CLIENT_PEM_FILE, true, SNI_IN_UTC, true, "", false, false);
  public void tlsClientServer_autoSniValidation_sniFromHostname()
    EnvoyServerProtoData.Listener listener = EnvoyServerProtoData.Listener.create(
import java.net.Inet4Address;
                CertificateValidationContext.SystemRootCerts.newBuilder().build())
      SimpleServiceGrpc.SimpleServiceBlockingStub blockingStub =
import io.grpc.xds.XdsListenerResource.LdsUpdate;
    try {
  // passed for SNI. foo.test.google.fr is used for virtual host matching via authority but it
          isMtls ? "ROOT" : null, null,
      DownstreamTlsContext downstreamTlsContext, ServerCredentials fallbackCredentials)
    }
    try {
        EnvoyServerProtoData.FilterChainMatch.create(
    Path trustStoreFilePath = getCacertFilePathForTestCa();
      DownstreamTlsContext downstreamTlsContext =
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
    buildServerWithTlsContext(downstreamTlsContext);
import io.grpc.Attributes;
              null, false, false);
  }
   * Uses common_tls_context.combined_validation_context in upstream_tls_context.
    } catch (StatusRuntimeException e) {
  @Test
    Path trustStoreFilePath = getCacertFilePathForTestCa();
    FileWatcherCertificateProviderProvider.enableSpiffe = enableSpiffe;
              "",
            tlsContextManagerForServer);
        getBlockingStub(upstreamTlsContext, /* overrideAuthority= */ OVERRIDE_AUTHORITY);

            null, false, false);
      } else {
        .buildBootstrapInfo("google_cloud_private_spiffe-client", clientKeyFile, clientPemFile,
    }
      Files.deleteIfExists(trustStoreFilePath.toAbsolutePath());
    UpstreamTlsContext upstreamTlsContext = setBootstrapInfoAndBuildUpstreamTlsContext(
    DownstreamTlsContext downstreamTlsContext =
import org.junit.runners.Parameterized.Parameter;
      DownstreamTlsContext downstreamTlsContext =
import java.util.List;
    } catch (NullPointerException npe) {
  public void setUp() throws IOException {
    return listener;
      TlsContextManager tlsContextManager) {
    }
import io.grpc.testing.GrpcCleanupRule;
            .xdsClientPoolFactory(fakePoolFactory)
 
      setTrustStoreSystemProperties(trustStoreFilePath.toAbsolutePath().toString());
      // https://github.com/grpc/grpc-java/pull/12345 is done
    return CommonTlsContextTestsUtil.buildNewUpstreamTlsContextForCertProviderInstance(
    buildServerWithTlsContext(downstreamTlsContext);
import io.grpc.StatusOr;
    } catch (StatusRuntimeException sre) {
            ImmutableList.of(),
      setTrustStoreSystemProperties(trustStoreFilePath.toAbsolutePath().toString());
    final ArrayList<FakeNameResolver> resolvers = new ArrayList<>();
              false,
              // SAN matcher in CommonValidationContext. Will be overridden by autoSniSanValidation
 *
import io.netty.handler.ssl.NotSslRecordException;
        resolved();
    @Override
      DownstreamTlsContext downstreamTlsContext =
/*
    SimpleRequest request = SimpleRequest.newBuilder().setRequestMessage(requestMessage).build();
        ResolutionResult.Builder builder = ResolutionResult.newBuilder()
      XdsServerBuilder builder,
    performMtlsTestAndGetListenerWatcher(upstreamTlsContext, null, null, null, null);
              CLIENT_PEM_FILE, true,
      buildServerWithTlsContext(downstreamTlsContext);
    return getBlockingStub(upstreamTlsContext, overrideAuthority, overrideAuthority);
    System.clearProperty("javax.net.ssl.trustStoreType");
import io.grpc.InsecureServerCredentials;
            null, null, false, false);
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CertificateValidationContext;
import io.grpc.xds.VirtualHost.Route.RouteMatch;
              SNI_IN_UTC,
  @Test
      final URI expectedUri;
      ServerCredentials fallbackCredentials,
        CLIENT_KEY_FILE, CLIENT_PEM_FILE, null, false);
            .setSystemRootCerts(

    SimpleServiceGrpc.SimpleServiceBlockingStub blockingStub =
        CLIENT_KEY_FILE, CLIENT_PEM_FILE, null, true);
        setBootstrapInfoAndBuildDownstreamTlsContext(SERVER_1_PEM_FILE, null, null, null, null,
      unaryRpc("buddy", blockingStub);
import io.grpc.xds.internal.security.SecurityProtocolNegotiators;
        setBootstrapInfoAndBuildDownstreamTlsContext(SERVER_1_PEM_FILE, certInstanceName2,
    DownstreamTlsContext downstreamTlsContext =
  @Test
    UpstreamTlsContext upstreamTlsContext = setBootstrapInfoAndBuildUpstreamTlsContext(
    KeyStore keystore = KeyStore.getInstance(KeyStore.getDefaultType());
    UpstreamTlsContext upstreamTlsContext = setBootstrapInfoAndBuildUpstreamTlsContext(
    buildServerWithTlsContext(downstreamTlsContext);
        setBootstrapInfoAndBuildDownstreamTlsContext(SERVER_1_SPIFFE_PEM_FILE, null, null, null,
    } finally {
    } catch (StatusRuntimeException sre) {
import com.google.common.collect.ImmutableMap;
  public Boolean enableSpiffe;
  }
  }
    InetSocketAddress socketAddress =
  public void tlsClientServer_autoSniValidation_sniInUtc()
    try {

    }
      unaryRpc("buddy", blockingStub);
        return null;
            downstreamTlsContext, tlsContextManagerForServer);
  // can't be used for SNI in this testcase because foo.test.google.fr needs wildcard matching to
      assertThat(unaryRpc(/* requestMessage= */ "buddy", blockingStub)).isEqualTo("Hello buddy");

          getBlockingStub(upstreamTlsContext, /* overrideAuthority= */ OVERRIDE_AUTHORITY);
    saveEnvironment();
  @Test
      public String toString() {
  /**
      return;
   * race to update it. See https://github.com/grpc/grpc-java/issues/11678.
    tlsContextManagerForClient = new TlsContextManagerImpl(bootstrapInfoForClient);
      Files.deleteIfExists(trustStoreFilePath);
      String cert2, String trustCa2, String spiffeFile,

    System.clearProperty("javax.net.ssl.trustStorePassword");
      throws Exception {
      unaryRpc(/* requestMessage= */ "buddy", blockingStub);
  private Bootstrapper.BootstrapInfo bootstrapInfoForServer = null;
import io.grpc.xds.internal.security.SslContextProviderSupplier;
      String sanToMatch,
    UpstreamTlsContext upstreamTlsContext = setBootstrapInfoAndBuildUpstreamTlsContext(
      Files.deleteIfExists(trustStoreFilePath);
    SimpleServiceGrpc.SimpleServiceBlockingStub blockingStub =
        .generateCertificate(caCertStream));
        CLIENT_KEY_FILE, CLIENT_SPIFFE_PEM_FILE, SPIFFE_TRUST_MAP_1_FILE, true);
      assertThat(npe).hasMessageThat().isEqualTo("fallback");
    FileOutputStream out = new FileOutputStream(trustStoreFile);
import org.junit.Rule;
    try {
      String clientPemFile,
    SimpleServiceGrpc.SimpleServiceBlockingStub blockingStub =
          setBootstrapInfoAndBuildDownstreamTlsContext(SERVER_1_PEM_FILE, null, null, null, null,
import java.net.InetSocketAddress;

      assertThat(e.getCause().getCause()).isInstanceOf(CertificateException.class);
                      .setExact(sanToMatch))
        getBlockingStub(upstreamTlsContext, /* overrideAuthority= */ OVERRIDE_AUTHORITY);
    buildServerWithTlsContext(downstreamTlsContext);
    @Override
            null, true, true);
      UpstreamTlsContext upstreamTlsContext =
        assertThat(sre).hasCauseThat().isInstanceOf(SSLHandshakeException.class);
              null, false, false);
              .build(), sniInUpstreamTlsContext, autoHostSni, autoSniSanValidation);
 * you may not use this file except in compliance with the License.
        .buildBootstrapInfo("google_cloud_private_spiffe-server", SERVER_1_KEY_FILE,
  public void tlsClientServer_noClientAuthentication() throws Exception {


    UpstreamTlsContext upstreamTlsContext = setBootstrapInfoAndBuildUpstreamTlsContext(
        : Attributes.newBuilder();
import java.io.File;
    public void unaryRpc(SimpleRequest req, StreamObserver<SimpleResponse> responseObserver) {
  public void nullFallbackCredentials_expectException() throws Exception {
        getBlockingStub(upstreamTlsContext, /* overrideAuthority= */ OVERRIDE_AUTHORITY);
          xdsServer.start();
      this.servers = servers;
      DownstreamTlsContext downstreamTlsContext =

        return expectedUri.getAuthority();
      }
      buildServerWithTlsContext(downstreamTlsContext);
import java.io.InputStream;
        BAD_CLIENT_KEY_FILE, BAD_CLIENT_PEM_FILE, null, true);
        getBlockingStub(upstreamTlsContext, /* overrideAuthority= */ OVERRIDE_AUTHORITY);
              "server1.test.google.in",

      String addrNameAttribute) {
              false, true);
      }
  private FakeNameResolverFactory fakeNameResolverFactory;
      clearTrustStoreSystemProperties();
          setBootstrapInfoAndBuildUpstreamTlsContextForUsingSystemRootCerts(CLIENT_KEY_FILE,
  private void createDefaultTrustManager() throws Exception {
      UpstreamTlsContext upstreamTlsContext =
      String clientKeyFile,
      return resolver;
      @Override
  }
        setBootstrapInfoAndBuildDownstreamTlsContext(SERVER_1_PEM_FILE, null, null, null, null,
  // match against *.test.google.fr in the certificate SNI, which isn't implemented yet
    DownstreamTlsContext downstreamTlsContext =
        // Client cert verification is after handshake in TLSv1.3
          setBootstrapInfoAndBuildDownstreamTlsContext(SERVER_1_PEM_FILE, null, null, null, null,
 * modes.
import io.grpc.xds.Filter.NamedFilterConfig;
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.SPIFFE_TRUST_MAP_1_FILE;
      String privateKey2, String cert2, String trustCa2)
  private UpstreamTlsContext setBootstrapInfoAndBuildUpstreamTlsContext(String clientKeyFile,
      if (!expectedUri.equals(targetUri)) {

    EnvoyServerProtoData.Listener listener = buildListener("listener1", "0.0.0.0:0",
      public void run() {
    UpstreamTlsContext upstreamTlsContext = setBootstrapInfoAndBuildUpstreamTlsContext(
    createDefaultTrustManager();
  @Test
    System.clearProperty("javax.net.ssl.trustStore");
    DownstreamTlsContext downstreamTlsContext =
        getBlockingStub(upstreamTlsContext, /* overrideAuthority= */ OVERRIDE_AUTHORITY);
      throws Exception {
      fail("exception expected");
  }
          CertificateValidationContext.newBuilder()
    }
        getBlockingStub(upstreamTlsContext, /* overrideAuthority= */ OVERRIDE_AUTHORITY);
  }
  private SettableFuture<Throwable> startServerAsync(final Server xdsServer) throws Exception {
    port = xdsServer.getPort();
import io.grpc.xds.Filter.FilterConfig;
  private Bootstrapper.BootstrapInfo bootstrapInfoForClient = null;
            null, false, false);
          getBlockingStub(upstreamTlsContext, /* overrideAuthority= */ OVERRIDE_AUTHORITY);
import io.grpc.ServerCredentials;
        BAD_CLIENT_KEY_FILE, BAD_CLIENT_PEM_FILE, SPIFFE_TRUST_MAP_FILE, false);
  @Parameter

  public void tlsServer_plaintextClient_expectException() throws Exception {
  private static String unaryRpc(
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.SERVER_1_SPIFFE_PEM_FILE;
  private DownstreamTlsContext setBootstrapInfoAndBuildDownstreamTlsContext(
        BAD_CLIENT_KEY_FILE, BAD_CLIENT_PEM_FILE, null, true);
      unaryRpc(/* requestMessage= */ "buddy", blockingStub);
      throws Exception {
  }
            ImmutableList.of(),


  public static Collection<Boolean> data() {
        return "FakeNameResolver";
            CA_PEM_FILE, null, null, null, null, spiffeFile);
            "sectest://localhost:" + port,
  }

import io.grpc.stub.StreamObserver;
@RunWith(Parameterized.class)
    try {
        this.expectedUri = expectedUri;
            .setAddressesOrError(StatusOr.fromValue(servers));
  public void mtls_badClientCert_expectException() throws Exception {
  @SuppressWarnings("deprecation") // gRFC A29 predates match_typed_subject_alt_names
    UpstreamTlsContext upstreamTlsContext = setBootstrapInfoAndBuildUpstreamTlsContext(
    EnvoyServerProtoData.FilterChain defaultFilterChain = EnvoyServerProtoData.FilterChain.create(
      // TODO: Change this to foo.test.gooogle.fr that needs wildcard matching after
    xdsClient.deliverLdsUpdate(listenerUpdate);


    } finally {
    }
  private void clearTrustStoreSystemProperties() throws Exception {
    }
  }

    HttpConnectionManager httpConnectionManager = HttpConnectionManager.forVirtualHosts(
    buildServerWithTlsContext(/* downstreamTlsContext= */ null);
      SimpleServiceGrpc.SimpleServiceBlockingStub blockingStub =
    InputStream caCertStream = getClass().getResource("/certs/ca.pem").openStream();
          setBootstrapInfoAndBuildUpstreamTlsContextForUsingSystemRootCerts(CLIENT_KEY_FILE,
    assertThat(unaryRpc(/* requestMessage= */ "buddy", blockingStub)).isEqualTo("Hello buddy");
            privateKey2, cert2, trustCa2, null, true, false);
            "virtual-host", Collections.singletonList(OVERRIDE_AUTHORITY),
    SimpleServiceGrpc.SimpleServiceBlockingStub blockingStub =
                upstreamTlsContext, tlsContextManagerForClient))
import java.io.FileOutputStream;
    }
      boolean isMtls,
          getBlockingStub(upstreamTlsContext, OVERRIDE_AUTHORITY);
    } finally {

          settableFuture.set(e);
  }
    buildServerWithTlsContext(downstreamTlsContext);
      setTrustStoreSystemProperties(trustStoreFilePath.toAbsolutePath().toString());
import com.google.common.util.concurrent.SettableFuture;
import io.grpc.xds.internal.XdsInternalAttributes;
        CLIENT_KEY_FILE, BAD_CLIENT_PEM_FILE, SPIFFE_TRUST_MAP_1_FILE, true);
        .buildBootstrapInfo("google_cloud_private_spiffe-client", clientKeyFile, clientPemFile,
  public void plaintextServer_tlsClient_expectException() throws Exception {
    return settableFuture;
    } catch (StatusRuntimeException sre) {
        getBlockingStub(upstreamTlsContext, /* overrideAuthority= */ OVERRIDE_AUTHORITY);
  }
import io.grpc.Status;

import java.nio.file.Path;
        assertThat(sre).hasCauseThat().hasCauseThat().isInstanceOf(SSLException.class);
    if (!enableSpiffe) {
          setBootstrapInfoAndBuildUpstreamTlsContextForUsingSystemRootCerts(CLIENT_KEY_FILE,
            "cert-instance-name2", true, true);
      DownstreamTlsContext downstreamTlsContext =
      throws Exception {
    Path trustStoreFilePath = getCacertFilePathForTestCa();
            0,
      unaryRpc("buddy", blockingStub);
  public void tlsClientServer_useSystemRootCerts_requireClientAuth() throws Exception {
 *     http://www.apache.org/licenses/LICENSE-2.0
    Path trustStoreFilePath = getCacertFilePathForTestCa().toAbsolutePath();
      }
    try {
              false, true);
  }
        assertThat(sre).hasCauseThat().hasMessageThat().contains("CERTIFICATE_REQUIRED");
      UpstreamTlsContext upstreamTlsContext =
        ImmutableList.of(new EquivalentAddressGroup(socketAddress, sslContextAttributes)));
    sslContextAttributes = sslContextAttributesBuilder.build();
          setBootstrapInfoAndBuildUpstreamTlsContextForUsingSystemRootCerts(CLIENT_KEY_FILE,
import io.grpc.xds.EnvoyServerProtoData.ConnectionSourceType;
    Attributes.Builder sslContextAttributesBuilder = (upstreamTlsContext != null)
import org.junit.runners.Parameterized;
      assertThat(sre).hasCauseThat().hasMessageThat().contains("not an SSL/TLS record");
            null, SPIFFE_TRUST_MAP_1_FILE, true, true);
          setBootstrapInfoAndBuildDownstreamTlsContext(SERVER_1_PEM_FILE, null, null, null, null,
      buildServerWithTlsContext(downstreamTlsContext);
  }
      FakeNameResolver resolver = new FakeNameResolver();
      throws Exception {

              SecurityProtocolNegotiators.ATTR_SSL_CONTEXT_PROVIDER_SUPPLIER);
  }
            .build());
        setBootstrapInfoAndBuildDownstreamTlsContext(SERVER_1_PEM_FILE, null, null, null, null,
      setTrustStoreSystemProperties(trustStoreFilePath.toAbsolutePath().toString());
  public void mtlsClientServer_changeServerContext_expectException()
   * Workaround the JDK's TrustManagerStore race. TrustManagerStore has a cache for the default
    } finally {
  private Path getCacertFilePathForTestCa()
        BAD_CLIENT_KEY_FILE, BAD_CLIENT_PEM_FILE, SPIFFE_TRUST_MAP_FILE, false);
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.CLIENT_KEY_FILE;
  /** Say hello to server. */
      FakeNameResolverFactory build() {
import io.grpc.xds.internal.Matchers.HeaderMatcher;
    originalEnableSpiffe = FileWatcherCertificateProviderProvider.enableSpiffe;
   */

  public void plaintextClientServer() throws Exception {
        getBlockingStub(upstreamTlsContext, /* overrideAuthority= */ OVERRIDE_AUTHORITY);
   * Use system root ca cert for TLS channel - mTLS.

   * fixes the cache while no other threads are running and thus the client and server threads won't
      responseObserver.onNext(response);
    }
    }
import io.grpc.StatusRuntimeException;
  public void mtlsClientServer_Spiffe_badClientCert_expectException()
import io.grpc.NameResolverRegistry;
import io.grpc.xds.XdsServerTestHelper.FakeXdsClient;
  // test tlsClientServer_useSystemRootCerts_sni_san_validation_from_hostname that uses hostname
    }
      UpstreamTlsContext upstreamTlsContext =
    bootstrapInfoForClient = CommonBootstrapperTestUtils
          setBootstrapInfoAndBuildDownstreamTlsContext(SERVER_1_PEM_FILE, null, null, null, null,

    Path trustStoreFilePath = getCacertFilePathForTestCa().toAbsolutePath();
      Builder(URI expectedUri) {
            .overrideBootstrapForTest(XdsServerTestHelper.RAW_BOOTSTRAP)
    } catch (StatusRuntimeException sre) {
      Files.deleteIfExists(trustStoreFilePath);
   * Use system root ca cert for TLS channel - no mTLS.
  }
    VirtualHost virtualHost = VirtualHost.create(
    Path trustStoreFilePath = getCacertFilePathForTestCa();
      assertThat(sre.getMessage()).contains("ssl exception");
  }
    Executors.newSingleThreadExecutor().execute(new Runnable() {
import io.grpc.xds.XdsServerTestHelper.FakeXdsClientPoolFactory;
    assertThat(unaryRpc(/* requestMessage= */ "buddy", blockingStub)).isEqualTo("Hello buddy");
  @Test
      @Override
 * Unless required by applicable law or agreed to in writing, software
    System.setProperty("javax.net.ssl.trustStorePassword", "changeit");
    DownstreamTlsContext downstreamTlsContext =
      throws Exception {
          "Peer certificate SAN check failed");
              true, true);
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.BAD_CLIENT_KEY_FILE;
}
      Listener2 listener;
  private Attributes sslContextAttributes;
      @Override
        assertThat(sre).hasCauseThat().hasMessageThat().contains("HANDSHAKE_FAILURE");
          null, null,

      buildServerWithTlsContext(downstreamTlsContext);
      SimpleResponse response =
              "",
      final UpstreamTlsContext upstreamTlsContext, String overrideAuthority) {
import java.util.ArrayList;
import javax.net.ssl.SSLException;
              .addMatchSubjectAltNames(

  }


              CLIENT_PEM_FILE, true,
      sslContextAttributes = null;
      SimpleServiceGrpc.SimpleServiceBlockingStub blockingStub =
      SimpleServiceGrpc.SimpleServiceBlockingStub blockingStub =
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.BAD_SERVER_PEM_FILE;

import io.grpc.testing.protobuf.SimpleRequest;
            ImmutableList.of(),
    File trustStoreFile = File.createTempFile("testca-truststore", "jks");
        if (t != null) {
import io.grpc.testing.protobuf.SimpleServiceGrpc;
      @Override
import java.util.Collection;
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.CLIENT_PEM_FILE;
import java.io.IOException;
  public void noClientAuth_sendBadClientCert_passes() throws Exception {
    buildServerWithTlsContext(/* downstreamTlsContext= */ null);
  private void performMtlsTestAndGetListenerWatcher(
        resolved();
      public void shutdown() {
  private void saveEnvironment() {
    SimpleServiceGrpc.SimpleServiceBlockingStub blockingStub =
      buildServerWithTlsContext(downstreamTlsContext);
  private void buildServerWithTlsContext(
      sslContextAttributesBuilder.set(XdsInternalAttributes.ATTR_ADDRESS_NAME, addrNameAttribute);
        try {

  private static final class FakeNameResolverFactory extends NameResolverProvider {
          setBootstrapInfoAndBuildDownstreamTlsContext(SERVER_1_PEM_FILE, null, null, null, null,
          isMtls ? "google_cloud_private_spiffe-client" : null,
      public void start(Listener2 listener) {
    }
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.CA_PEM_FILE;
    } catch (StatusRuntimeException sre) {
      return 5;
    }

          setBootstrapInfoAndBuildUpstreamTlsContextForUsingSystemRootCerts(CLIENT_KEY_FILE,
        } catch (Throwable e) {
      resolvers.add(resolver);
    XdsServerBuilder builder = XdsServerBuilder.forPort(0, xdsCredentials)
      }
  }
    }
      SimpleServiceGrpc.SimpleServiceBlockingStub blockingStub =
    DownstreamTlsContext downstreamTlsContext =
      throws Exception {
              // This is what will get used for the SAN validation since no SNI was used
    return SimpleServiceGrpc.newBlockingStub(cleanupRule.register(channelBuilder.build()));
    ServerCredentials xdsCredentials = XdsServerCredentials.create(fallbackCredentials);

      unaryRpc(/* requestMessage= */ "buddy", blockingStub);

 * You may obtain a copy of the License at

      boolean autoHostSni, boolean autoSniSanValidation) {
    System.setProperty("javax.net.ssl.trustStore", trustStoreFilePath);
      public void refresh() {
    try {
    assertThat(unaryRpc(/* requestMessage= */ "buddy", blockingStub)).isEqualTo("Hello buddy");

import static org.junit.Assert.fail;
  static EnvoyServerProtoData.Listener buildListener(
    } catch (Exception ex) {
      xdsClient.ldsResource.get(8000, TimeUnit.MILLISECONDS);
      }

      } else {
    try {
    buildServerWithFallbackServerCredentials(fallbackCredentials, downstreamTlsContext);
  }
              "waterzooi.test.google.be",
    buildServerWithTlsContext(downstreamTlsContext);
import io.grpc.NameResolverProvider;

  }
  }
    System.setProperty("javax.net.ssl.trustStoreType", "JKS");
  public void mtlsClientServer_withClientAuthentication_withXdsChannelCreds()
import java.util.Arrays;
      fail("exception expected");
  @Parameters(name = "enableSpiffe={0}")

  @Test

    fakeNameResolverFactory = new FakeNameResolverFactory.Builder(expectedUri).build();
      assertThat(sre).hasCauseThat().isInstanceOf(SSLHandshakeException.class);
import io.grpc.xds.EnvoyServerProtoData.UpstreamTlsContext;
      String sniInUpstreamTlsContext,
    TrustManagerFactory factory =

    keystore.setCertificateEntry("testca", CertificateFactory.getInstance("X.509")
import java.nio.file.Files;
      throws Exception {
          setBootstrapInfoAndBuildUpstreamTlsContextForUsingSystemRootCerts(CLIENT_KEY_FILE,
  /**
      }
      buildServerWithTlsContext(downstreamTlsContext);
import static com.google.common.truth.Truth.assertThat;
  /**
    DownstreamTlsContext downstreamTlsContext =
      assertThat(sre.getStatus().getCode()).isEqualTo(Status.UNAVAILABLE.getCode());
    // for TLS, client only needs trustCa
    try {
        assertThat(sre).hasCauseThat().hasCauseThat().isInstanceOf(SSLException.class);
import io.grpc.Grpc;
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.SERVER_1_PEM_FILE;
      setTrustStoreSystemProperties(trustStoreFilePath.toAbsolutePath().toString());
  }
          getBlockingStub(upstreamTlsContext, /* overrideAuthority= */ OVERRIDE_AUTHORITY,
    DownstreamTlsContext downstreamTlsContext =
    if (addrNameAttribute != null) {
          setBootstrapInfoAndBuildDownstreamTlsContext(SERVER_1_PEM_FILE, null, null, null, null,
    try {
              null, false, false);
      buildServerWithTlsContext(downstreamTlsContext);
   * Uses common_tls_context.validation_context in upstream_tls_context.
                    Collections.<HeaderMatcher>emptyList(), null);
    UpstreamTlsContext upstreamTlsContext = setBootstrapInfoAndBuildUpstreamTlsContext(
  private UpstreamTlsContext setBootstrapInfoAndBuildUpstreamTlsContextForUsingSystemRootCerts(
      DownstreamTlsContext downstreamTlsContext =
          getBlockingStub(upstreamTlsContext, /* overrideAuthority= */ OVERRIDE_AUTHORITY);

        assertThat(sre).hasCauseThat().hasMessageThat().contains("HANDSHAKE_FAILURE");
 * distributed under the License is distributed on an "AS IS" BASIS,
          setBootstrapInfoAndBuildUpstreamTlsContextForUsingSystemRootCerts(CLIENT_KEY_FILE,
   */
    } catch (StatusRuntimeException sre) {
              // SAN matcher in CommonValidationContext. Will be overridden by autoSniSanValidation
      SimpleServiceGrpc.SimpleServiceBlockingStub blockingStub =
    }
      setTrustStoreSystemProperties(trustStoreFilePath.toAbsolutePath().toString());
import io.grpc.EquivalentAddressGroup;
    RouteMatch routeMatch =
      DownstreamTlsContext downstreamTlsContext =
import io.envoyproxy.envoy.type.matcher.v3.StringMatcher;
    fakeNameResolverFactory.setServers(
        listener.onResult(builder.build());


  @Test
      String cert1, String certInstanceName2, String privateKey2,
        setBootstrapInfoAndBuildDownstreamTlsContext(SERVER_1_PEM_FILE, null, null, null, null,
          SimpleResponse.newBuilder()
  /** TLS channel - no mTLS. */
        ? Attributes.newBuilder()
 *
  }
  }

    return CommonTlsContextTestsUtil.buildDownstreamTlsContext(
import java.util.Collections;
import java.net.URI;
                /* overrideAuthority= */ OVERRIDE_AUTHORITY);
        CLIENT_KEY_FILE, CLIENT_PEM_FILE, null, false);
          getBlockingStub(upstreamTlsContext, /* overrideAuthority= */ OVERRIDE_AUTHORITY);
    assertThat(unaryRpc("buddy", blockingStub)).isEqualTo("Hello buddy");
    buildServerWithTlsContext(downstreamTlsContext);
  @Test
  private static class SimpleServiceImpl extends SimpleServiceGrpc.SimpleServiceImplBase {

        TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
  @Test
              .setSystemRootCerts(
      buildServerWithTlsContext(downstreamTlsContext);
        .set(SecurityProtocolNegotiators.ATTR_SSL_CONTEXT_PROVIDER_SUPPLIER,
      boolean hasRootCert, boolean requireClientCertificate) {
  @Before
    EnvoyServerProtoData.Listener listener = buildListener("listener1", "0.0.0.0:0",
  private SimpleServiceGrpc.SimpleServiceBlockingStub getBlockingStub(
            new SslContextProviderSupplier(
                  CertificateValidationContext.SystemRootCerts.newBuilder().build())
        "google_cloud_private_spiffe-server", hasRootCert, requireClientCertificate);

  public void tlsClientServer_Spiffe_noClientAuthentication_wrongServerCert() throws Exception {
    keystore.load(null, null);
    }
      UpstreamTlsContext upstreamTlsContext =
    ManagedChannelBuilder<?> channelBuilder =


        }
        name, address, ImmutableList.of(defaultFilterChain), null, Protocol.TCP);
      clearTrustStoreSystemProperties();
    buildServer(builder, downstreamTlsContext);
  // (https://github.com/grpc/grpc-java/pull/12345 implements it)
            0L, Collections.singletonList(virtualHost),
            "");
  @Test
    URI expectedUri = new URI("sectest://localhost:" + port);
   * API. */
   */
        assertThat(sre).hasCauseThat().isInstanceOf(SSLHandshakeException.class);
  @Test
 * Copyright 2019 The gRPC Authors
        this.listener = listener;
    List<EquivalentAddressGroup> servers = ImmutableList.of();
    SettableFuture<Throwable> startFuture = startServerAsync(xdsServer);
      assertThat(unaryRpc(/* requestMessage= */ "buddy", blockingStub)).isEqualTo("Hello buddy");
    // for TLS, client only needs trustCa, so BAD certs don't matter
    buildServerWithFallbackServerCredentials(
  @Test
  private TlsContextManagerImpl tlsContextManagerForClient;
    SimpleResponse response = blockingStub.unaryRpc(request);
  private static final String SNI_IN_UTC = "waterzooi.test.google.be";
      buildServerWithTlsContext(/* downstreamTlsContext= */ null, /* fallbackCredentials= */ null);
      }
    caCertStream.close();

      assertThat(unaryRpc(/* requestMessage= */ "buddy", blockingStub)).isEqualTo("Hello buddy");
      String name, String address, DownstreamTlsContext tlsContext,

import io.grpc.Server;
import io.grpc.NameResolver;
    }
              null, false, false);

      fail("exception expected");
    final SettableFuture<Throwable> settableFuture = SettableFuture.create();

    @Override
        setBootstrapInfoAndBuildDownstreamTlsContext(SERVER_1_PEM_FILE, null, null, null, null,


      assertThat(sre.getStatus().getCode()).isEqualTo(Status.UNAVAILABLE.getCode());
  }
      assertThat(sre.getStatus().getDescription()).contains("Network closed");
    startFuture.get(10, TimeUnit.SECONDS);
    }
          getBlockingStub(upstreamTlsContext, /* overrideAuthority= */ OVERRIDE_AUTHORITY);
    try {

import java.security.cert.CertificateFactory;
      fail("exception expected");
 *
package io.grpc.xds;

 */
    tlsContextManagerForServer = new TlsContextManagerImpl(bootstrapInfoForServer);
    performMtlsTestAndGetListenerWatcher(upstreamTlsContext, "cert-instance-name2",
 * Unit tests for {@link XdsChannelCredentials} and {@link XdsServerBuilder} for plaintext/TLS/mTLS

    if (useCombinedValidationContext) {



  public void tlsClientServer_useSystemRootCerts_mtls() throws Exception {
            null, SPIFFE_TRUST_MAP_1_FILE, true, true);
      channelBuilder = channelBuilder.overrideAuthority(overrideAuthority);

            cert1, CA_PEM_FILE, certInstanceName2, privateKey2, cert2, trustCa2, spiffeFile);
    buildServerWithTlsContext(downstreamTlsContext, InsecureServerCredentials.create());

 */
              null, false, true);
      Files.deleteIfExists(trustStoreFilePath.toAbsolutePath());
    void setServers(List<EquivalentAddressGroup> servers) {
            null, false, false);
  }
  }
    assertThat(unaryRpc("buddy", blockingStub)).isEqualTo("Hello buddy");
            null, false, false);
import io.grpc.xds.client.CommonBootstrapperTestUtils;

    return ImmutableList.of(true, false);
  }
      throws Exception {
  }
      return "sectest";
  // Two separate parameters for overrideAuthority and addrAttribute is for the SAN SNI validation
  }
    try {
    EnvoyServerProtoData.FilterChainMatch filterChainMatch =
    protected boolean isAvailable() {
      assertThat(sre.getStatus().getCode()).isEqualTo(Status.UNAVAILABLE.getCode());
import java.util.concurrent.Executors;
      clearTrustStoreSystemProperties();
    if (sslContextAttributes != null) {
              CLIENT_PEM_FILE, true, "server1.test.google.in", false, "", false, false);
            getBlockingStub(upstreamTlsContext, OVERRIDE_AUTHORITY);
      SimpleServiceGrpc.SimpleServiceBlockingStub blockingStub =

  }
        CLIENT_KEY_FILE, CLIENT_PEM_FILE, null, true);
      throws Exception {
import org.junit.runner.RunWith;
    final URI expectedUri;

    }
      throws Exception {
    Path trustStoreFilePath = getCacertFilePathForTestCa();

   * half-updated cache to appear fully-updated. When both the client and server initialize their

  public void tlsClientServer_noAutoSniValidation_failureToMatchSubjAltNames()
      // start() probably failed, so throw its exception
      fail("exception expected");

import com.google.common.collect.ImmutableList;
    LdsUpdate listenerUpdate = LdsUpdate.forTcpListener(listener);
      throw ex;
import io.grpc.xds.VirtualHost.Route;
  // so use an exact match SAN such as waterzooi.test.google.be for SNI for this testcase.
      }
import javax.net.ssl.SSLHandshakeException;
    } finally {

    createDefaultTrustManager();
                    ImmutableMap.<String, FilterConfig>of())),
      DownstreamTlsContext downstreamTlsContext =
        null, null, CertificateValidationContext.newBuilder()
import java.util.concurrent.TimeUnit;
  @Test
          setBootstrapInfoAndBuildUpstreamTlsContextForUsingSystemRootCerts(CLIENT_KEY_FILE,
      }
import org.junit.Before;
    XdsServerWrapper xdsServer = (XdsServerWrapper) builder.build();
  private void buildServerWithFallbackServerCredentials(



      Files.deleteIfExists(trustStoreFilePath);
    return response.getResponseMessage();
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.SPIFFE_TRUST_MAP_FILE;
   */
        setBootstrapInfoAndBuildDownstreamTlsContext(SERVER_1_SPIFFE_PEM_FILE, null, null, null,
  public void tlsClientServer_useSystemRootCerts_noMtls_validationContext() throws Exception {

      String clientPemFile, String spiffeFile, boolean hasIdentityCert) {
  public void tlsClientServer_useSystemRootCerts_noMtls_useCombinedValidationContext()

            InsecureServerCredentials.create(), downstreamTlsContext);
    FileWatcherCertificateProviderProvider.enableSpiffe = originalEnableSpiffe;
              "waterzooi.test.google.be");
    SimpleServiceGrpc.SimpleServiceBlockingStub blockingStub =
    try {
        }
    }

    try {
          throw new Exception(t);
    }
    } finally {
        CommonTlsContextTestsUtil.buildDownstreamTlsContext(
    public String getDefaultScheme() {
    });
 * Licensed under the Apache License, Version 2.0 (the "License");
    try {
    }

  private TlsContextManagerImpl tlsContextManagerForServer;
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.SERVER_1_KEY_FILE;
              .build();
          .contains("Failed to extract SPIFFE ID from peer leaf certificate");
      }
      @Override
    NameResolverRegistry.getDefaultRegistry().register(fakeNameResolverFactory);
      SimpleServiceGrpc.SimpleServiceBlockingStub blockingStub =
      SimpleServiceGrpc.SimpleServiceBlockingStub blockingStub =
import io.grpc.xds.VirtualHost.Route.RouteMatch.PathMatcher;
          setBootstrapInfoAndBuildDownstreamTlsContext(SERVER_1_PEM_FILE, null, null, null, null,

    }
import java.security.cert.CertificateException;
      unaryRpc(/* requestMessage= */ "buddy", blockingStub);

      fail("Expected handshake failure exception");

  /**
      NameResolverRegistry.getDefaultRegistry().deregister(fakeNameResolverFactory);
                    PathMatcher.fromPath(fullPath, true),
  @After
        "google_cloud_private_spiffe-client", "ROOT", null,
  private void buildServerWithTlsContext(DownstreamTlsContext downstreamTlsContext)
import io.envoyproxy.envoy.config.core.v3.SocketAddress.Protocol;
      final UpstreamTlsContext upstreamTlsContext, String overrideAuthority,
        setBootstrapInfoAndBuildDownstreamTlsContext(SERVER_1_SPIFFE_PEM_FILE, null, null, null,

    SimpleServiceGrpc.SimpleServiceBlockingStub blockingStub =

  }
      Files.deleteIfExists(trustStoreFilePath);
        assertThat(sre).hasCauseThat().hasMessageThat().contains("CERTIFICATE_REQUIRED");
import io.grpc.InsecureChannelCredentials;
  private static final String OVERRIDE_AUTHORITY = "foo.test.google.fr";

    keystore.store(out, "changeit".toCharArray());
   * trust store simultaneously, one can see a half-updated value. Creating the trust manager here
              null, false, false);
  private Boolean originalEnableSpiffe;
      Files.deleteIfExists(trustStoreFilePath);
    @Override
              false,
  public void requireClientAuth_noClientCert_expectException()
    }
    DownstreamTlsContext downstreamTlsContext =
  }
  private SimpleServiceGrpc.SimpleServiceBlockingStub getBlockingStub(
  public void tlsClientServer_Spiffe_noClientAuthentication() throws Exception {
public class XdsSecurityClientServerTest {
      clearTrustStoreSystemProperties();
    @Override
      UpstreamTlsContext upstreamTlsContext, String certInstanceName2,
 * limitations under the License.
      if (sslContextProviderSupplier != null) {
      DownstreamTlsContext downstreamTlsContext)
              CLIENT_PEM_FILE, true, SNI_IN_UTC, false, "", false, false);
      throws Exception {
    bootstrapInfoForClient = CommonBootstrapperTestUtils
  }
            ImmutableList.of(),
            ImmutableList.of(),
    }
import org.junit.Test;
            RouteMatch.create(
          getBlockingStub(upstreamTlsContext, /* overrideAuthority= */ OVERRIDE_AUTHORITY);
        // Client cert verification is after handshake in TLSv1.3
    assertThat(unaryRpc("buddy", blockingStub)).isEqualTo("Hello buddy");
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.CLIENT_SPIFFE_PEM_FILE;
      performMtlsTestAndGetListenerWatcher(upstreamTlsContext, null, null, null, null);
  /** mTLS - client auth enabled then update server certs to untrusted. */
              .setResponseMessage("Hello " + req.getRequestMessage())
      throws IOException, KeyStoreException, CertificateException, NoSuchAlgorithmException {
  @Rule public final GrpcCleanupRule cleanupRule = new GrpcCleanupRule();
  @Test
  @Test
  }
  }
              CLIENT_PEM_FILE, false, SNI_IN_UTC, false, null, false, false);
    FakeNameResolverFactory(URI expectedUri) {
    }
    }
      fail("exception expected");
    out.close();
    UpstreamTlsContext upstreamTlsContext = setBootstrapInfoAndBuildUpstreamTlsContext(
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      throws Exception {
    if (fakeNameResolverFactory != null) {
      }
      SslContextProviderSupplier sslContextProviderSupplier = sslContextAttributes.get(
      if (sre.getCause() instanceof SSLHandshakeException) {
/**
import io.grpc.xds.client.Bootstrapper;
      if (sre.getCause() instanceof SSLHandshakeException) {


            XdsChannelCredentials.create(InsecureChannelCredentials.create()));

      clearTrustStoreSystemProperties();
  public void mtlsClientServer_Spiffe_withClientAuthentication_withXdsChannelCreds()

      String requestMessage, SimpleServiceGrpc.SimpleServiceBlockingStub blockingStub) {
    SimpleServiceGrpc.SimpleServiceBlockingStub blockingStub =

  }
