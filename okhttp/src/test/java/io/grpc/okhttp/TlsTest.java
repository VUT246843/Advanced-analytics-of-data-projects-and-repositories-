    try {
import io.grpc.okhttp.internal.Platform;
    ChannelCredentials channelCreds;
      serverCreds = TlsServerCredentials.newBuilder()
    }
      ClientCalls.blockingUnaryCall(channel, SimpleServiceGrpc.getUnaryRpcMethod(),

      ks.setCertificateEntry(principal.getName("RFC2253"), cert);

    }
    }
                (X509TrustManager) getX509ExtendedTrustManager(caCert).get();
    // attempt). Even so, CONNECTING is a strong indicator that the handshake failed; otherwise we'd
          .build();
  private static Optional<TrustManager> getX509ExtendedTrustManager(InputStream rootCerts)
    try (InputStream caCert = TlsTesting.loadCert("ca.pem")) {
@IgnoreJRERequirement
      ServerCredentials serverCreds;
    public void checkClientTrusted(X509Certificate[] chain, String authType, Socket socket)
    ServerCredentials serverCreds;
  }
      }
        .build());
      ManagedChannel channel = grpcCleanupRule.register(clientChannel(server, channelCreds));
  public void untrustedServer_fails() throws Exception {
  @Test

    }
          .build();
        serverCreds = TlsServerCredentials.newBuilder()
        assertThat(ex.getCause().getCause()).isInstanceOf(CertificateException.class);
  }
    try (InputStream serverCert = TlsTesting.loadCert("server1.pem");
    try (InputStream clientCertChain = TlsTesting.loadCert("badclient.pem");
    try (InputStream serverCert = TlsTesting.loadCert("server1.pem");
   * real trust manager for the connection handshake to happen. When the TrustManager is not an
          .keyManager(serverCert, serverPrivateKey)
import java.io.InputStream;
        .addService(new SimpleServiceImpl())
 * See the License for the specific language governing permissions and

 *

    public HostnameCheckingX509ExtendedTrustManager(X509ExtendedTrustManager tm) {

    } finally {
    ServerCredentials serverCreds;
            throws CertificateException {
    SSLEngine engine = context.createSSLEngine();
            CallOptions.DEFAULT.withAuthority("bad.test.google.fr"),
      ChannelCredentials channelCreds;
    @Override
         InputStream serverPrivateKey = TlsTesting.loadCert("server1.key")) {
        throw new CertificateException("Peer verification failed.");
    Server server = grpcCleanupRule.register(server(serverCreds));
                "HostNameVerifier verification failed for authority 'disallowed.name.com'");
import io.grpc.stub.ClientCalls;
        assertThat(ex.getStatus().getCode()).isEqualTo(Status.Code.UNAVAILABLE);
          throws Exception {
    } catch (IOException ex) {
    }
    context.init(null, null, null);
          .sslSocketFactory(sslSocketFactory)
         InputStream clientPrivateKey = TlsTesting.loadCert("badclient.key");
 * You may obtain a copy of the License at
         InputStream serverPrivateKey = TlsTesting.loadCert("server1.key")) {
  }
      try {
    public void checkClientTrusted(X509Certificate[] chain, String authType, SSLEngine engine)


import javax.net.ssl.SSLContext;
                .trustManager(new HostnameCheckingX509ExtendedTrustManager(regularTrustManager))
  /**
          throws Exception {
    @Override

    private ForwardingX509ExtendedTrustManager(X509ExtendedTrustManager delegate) {
  public void mtls_succeeds() throws Exception {
        serverCreds = TlsServerCredentials.newBuilder()
      respOb.onNext(SimpleResponse.getDefaultInstance());
      ManagedChannel channel = grpcCleanupRule.register(clientChannel(server, channelCreds));
    } finally {
          .keyManager(serverCert, serverPrivateKey)
      }
      delegate.checkClientTrusted(x509Certificates, s);
              (X509TrustManager) getX509ExtendedTrustManager(caCert).get();
              Platform.get().getProvider(), TestUtils.loadCert("ca.pem"));
/*

    try {
  }
      throws Exception {
    try (InputStream serverCert = TlsTesting.loadCert("server1.pem");
    public void checkServerTrusted(X509Certificate[] chain, String authType, SSLEngine engine)
      channelCreds = TlsChannelCredentials.newBuilder()
import java.net.Socket;
    assertRpcFails(channel);
        channelCreds = TlsChannelCredentials.newBuilder()
                .build();
          .build();
      } catch (StatusRuntimeException ex) {
  public void perRpcAuthorityOverride_hostnameVerifier_badAuthority_fails()
  public void basicTls_succeeds() throws Exception {
      OkHttpClientTransport.enablePerRpcAuthorityCheck = false;
        X509TrustManager x509ExtendedTrustManager =
  @Test
          .keyManager(serverCert, serverPrivateKey)
    ManagedChannel channel = grpcCleanupRule.register(clientChannel(server, channelCreds));
    // CI is on too old of a JDK for us to assume this is available.
         InputStream serverPrivateKey = TlsTesting.loadCert("server1.key");
            CallOptions.DEFAULT.withAuthority("bar.test.google.fr"),
                .keyManager(serverCert, serverPrivateKey)
      throw new GeneralSecurityException(ex);
import static org.junit.Assert.fail;
    ManagedChannel channel = grpcCleanupRule.register(clientChannel(server, channelCreds));
      serverCreds = TlsServerCredentials.newBuilder()
      assertWithMessage(Throwables.getStackTraceAsString(e))
    @Override

          .trustManager(caCert)

    SimpleServiceGrpc.newBlockingStub(channel).unaryRpc(SimpleRequest.getDefaultInstance());
          .directExecutor()
    return OkHttpServerBuilder.forPort(0, creds)
      return delegate.getAcceptedIssuers();
    OkHttpClientTransport.enablePerRpcAuthorityCheck = true;
    assertRpcFails(channel);
                "Could not verify authority 'bar.test.google.fr' for the rpc with no "
                        + "X509TrustManager available");
/** Verify OkHttp's TLS integration. */
         InputStream serverPrivateKey = TlsTesting.loadCert("server1.key")) {
          .that(e.getStatus().getCode()).isEqualTo(Status.Code.UNAVAILABLE);
    public void checkClientTrusted(X509Certificate[] x509Certificates, String s)
    SimpleServiceGrpc.newBlockingStub(channel).unaryRpc(SimpleRequest.getDefaultInstance());
    ManagedChannel channel = grpcCleanupRule.register(clientChannel(server, channelCreds));
      channelCreds = TlsChannelCredentials.newBuilder()
         InputStream caCert = TlsTesting.loadCert("ca.pem")) {
  public void perRpcAuthorityOverride_hostnameVerifier_goodAuthority_succeeds() throws Exception {
    return OkHttpChannelBuilder.forAddress("localhost", server.getPort(), creds)
    try (InputStream serverCert = TlsTesting.loadCert("server1.pem");
      serverCreds = TlsServerCredentials.newBuilder()
        fail("Expected exception for authority verification failure.");
              .keyManager(serverCert, serverPrivateKey)
    Server server = grpcCleanupRule.register(server(serverCreds));
      OkHttpClientTransport.enablePerRpcAuthorityCheck = false;
import org.junit.runner.RunWith;
    public void checkServerTrusted(X509Certificate[] x509Certificates, String s)
        ClientCalls.blockingUnaryCall(channel, SimpleServiceGrpc.getUnaryRpcMethod(),
    ChannelCredentials channelCreds;
import java.util.Optional;
  }
      Server server = grpcCleanupRule.register(server(serverCreds));
  }
    }
    TrustManagerFactory trustManagerFactory =
      ServerCredentials serverCreds;
    }
          throws Exception {
        X509ExtendedTrustManager regularTrustManager =
    try {
      serverCreds = TlsServerCredentials.newBuilder()
                .build();
    X509Certificate[] certs = CertificateUtils.getX509Certificates(rootCerts);
          .keyManager(serverCert, serverPrivateKey)
  @Test
          .build();
import org.junit.Before;
                (X509TrustManager) getX509ExtendedTrustManager(caCert).get();
  private static class ForwardingX509ExtendedTrustManager extends X509ExtendedTrustManager {
         InputStream caCert = TlsTesting.loadCert("ca.pem")) {
           InputStream serverPrivateKey = TlsTesting.loadCert("server1.key")) {
          .hostnameVerifier((hostname, session) -> false)
            throws CertificateException {
          .keyManager(clientCertChain, clientPrivateKey)
      delegate.checkClientTrusted(chain, authType);
                .build();
          .build();
      serverCreds = TlsServerCredentials.newBuilder()
    ChannelCredentials channelCreds;
            throws CertificateException {
   * test user-provided trust managers that may have their own behavior.
  }
  public void perRpcAuthorityOverride_noTlsCredentialsUsedToBuildChannel_fails() throws Exception {
  }
    }
    try {
import io.grpc.testing.protobuf.SimpleServiceGrpc;
          .trustManager(caCert)
      channelCreds = TlsChannelCredentials.newBuilder()
        channelCreds = TlsChannelCredentials.newBuilder()
      try {
    ServerCredentials serverCreds;
      try (InputStream serverCert = TlsTesting.loadCert("server1.pem");
          .trustManager(caCert)
                .keyManager(serverCert, serverPrivateKey)
      delegate.checkClientTrusted(chain, authType, engine);
import io.grpc.testing.protobuf.SimpleResponse;
        serverCreds = TlsServerCredentials.newBuilder()
    SSLContext context = SSLContext.getInstance("TLS");
                .build();
              .build();
  }
    Server server = grpcCleanupRule.register(server(serverCreds));

    SSLSocketFactory sslSocketFactory = TestUtils.newSslSocketFactoryForCa(
import javax.security.auth.x500.X500Principal;
      OkHttpClientTransport.enablePerRpcAuthorityCheck = false;
      channelCreds = TlsChannelCredentials.newBuilder()
import io.grpc.CallOptions;
         InputStream caCert = TlsTesting.loadCert("ca.pem")) {
      channelCreds = TlsChannelCredentials.newBuilder()
   */


    ChannelCredentials channelCreds;
      delegate.checkServerTrusted(x509Certificates, s);
      ManagedChannel channel = grpcCleanupRule.register(clientChannel(server, channelCreds));
  }
import javax.net.ssl.X509ExtendedTrustManager;

    }
        assertThat(ex.getStatus().getDescription()).isEqualTo(

  @Test
    Status status = null;
          .build();
          .keyManager(serverCert, serverPrivateKey)
         InputStream serverPrivateKey = TlsTesting.loadCert("server1.key");
  }
      respOb.onCompleted();
    try (InputStream serverCert = TlsTesting.loadCert("server1.pem");
    OkHttpClientTransport.enablePerRpcAuthorityCheck = true;
      try {
import com.google.common.base.Throwables;
          .build();
    }
    @Override
      ChannelCredentials channelCreds;
    ServerCredentials serverCreds;
    }

        .build()
   * HostnameVerifier is still used, so only valid authorities are permitted.
  public void missingOptionalClientCert_succeeds() throws Exception {
        .directExecutor()
      }
            CallOptions.DEFAULT.withAuthority("disallowed.name.com"),
                .build();
          throws GeneralSecurityException {
  public void perRpcAuthorityOverride_trustManager_denied_fails() throws Exception {
  @Test
        assertThat(ex.getStatus().getDescription())
      }
    Server server = grpcCleanupRule.register(server(serverCreds));
      }

          .build());
  }
         InputStream serverPrivateKey = TlsTesting.loadCert("server1.key");
        ClientCalls.blockingUnaryCall(channel, SimpleServiceGrpc.getUnaryRpcMethod(),
  public final GrpcCleanupRule grpcCleanupRule = new GrpcCleanupRule();

import io.grpc.TlsServerCredentials;
    }
        OkHttpChannelBuilder.forAddress("localhost", server.getPort())

    } finally {
              CallOptions.DEFAULT.withAuthority("good.test.google.fr"),

      }
    try (InputStream serverCert = TlsTesting.loadCert("server1.pem");
import io.grpc.ConnectivityState;
 *     http://www.apache.org/licenses/LICENSE-2.0
            SimpleRequest.getDefaultInstance());
   * unset so the default trust manager will not fail based on the hostname. This class is used to
  }
 *
      serverCreds = TlsServerCredentials.newBuilder()
import io.grpc.ChannelCredentials;

                CallOptions.DEFAULT.withAuthority("bad.test.google.fr"),
      Server server = grpcCleanupRule.register(server(serverCreds));
            SimpleRequest.getDefaultInstance());
    try {
    ServerCredentials serverCreds;
    }
    SimpleServiceGrpc.SimpleServiceBlockingStub stub = SimpleServiceGrpc.newBlockingStub(channel);

      channelCreds = TlsChannelCredentials.newBuilder()
    try (InputStream caCert = TlsTesting.loadCert("ca.pem")) {
      try (InputStream serverCert = TlsTesting.loadCert("server1.pem");
import static com.google.common.truth.Truth.assertThat;
    SimpleServiceGrpc.newBlockingStub(channel).unaryRpc(SimpleRequest.getDefaultInstance());
   * This test simulates the absence of X509ExtendedTrustManager while still using the
import io.grpc.testing.protobuf.SimpleRequest;
    return clientChannelBuilder(server, creds).build();

      ManagedChannel channel = grpcCleanupRule.register(clientChannel(server, channelCreds));
    try (InputStream serverCert = TlsTesting.loadCert("server1.pem");
package io.grpc.okhttp;
import io.grpc.testing.GrpcCleanupRule;
 *
import java.security.GeneralSecurityException;
 * Unless required by applicable law or agreed to in writing, software
    Server server = grpcCleanupRule.register(server(serverCreds));
            SimpleRequest.getDefaultInstance());
   * X509ExtendedTrustManager, the per-rpc check ignores the trust manager. However, the
              .trustManager(new HostnameCheckingX509ExtendedTrustManager(regularTrustManager))
    ManagedChannel channel = grpcCleanupRule.register(clientChannel(server, channelCreds));
                .trustManager(new FakeTrustManager(x509ExtendedTrustManager))
    try {
  @Test
    public FakeTrustManager(X509TrustManager x509ExtendedTrustManager) {
                .build();

      delegate.checkServerTrusted(chain, authType, engine);
    SimpleServiceGrpc.newBlockingStub(channel).unaryRpc(SimpleRequest.getDefaultInstance());
         InputStream caCert = TlsTesting.loadCert("ca.pem")) {
                .keyManager(serverCert, serverPrivateKey)
    return status;
  }
 * Copyright 2015 The gRPC Authors
          .sslSocketFactory(sslSocketFactory)
import org.junit.Rule;

import io.grpc.util.CertificateUtils;

      OkHttpClientTransport.enablePerRpcAuthorityCheck = false;
    ChannelCredentials channelCreds;
      super(tm);

                .keyManager(serverCert, serverPrivateKey)
    ServerCredentials serverCreds;

    Server server = grpcCleanupRule.register(server(serverCreds));

      try {
    try {
import io.grpc.Server;
    @Override
          .build();
    try (InputStream serverCert = TlsTesting.loadCert("server1.pem");
                CallOptions.DEFAULT.withAuthority("disallowed.name.com"),
  }
        fail("Expected exception for hostname verifier failure.");
    ServerCredentials serverCreds;
          .directExecutor()
      SSLEngine.class.getMethod("getApplicationProtocol").invoke(engine);
import io.grpc.ServerCredentials;
import java.security.cert.X509Certificate;
    }

    try (InputStream serverCert = TlsTesting.loadCert("server1.pem");

      serverCreds = TlsServerCredentials.newBuilder()
              .build();


        fail("Expected exception for authority verification failure.");
      }
  @Test
    ManagedChannel channel = grpcCleanupRule.register(clientChannel(server, channelCreds));
      try (InputStream caCert = TlsTesting.loadCert("ca.pem")) {
            throws CertificateException {
    try (InputStream caCert = TlsTesting.loadCert("ca.pem")) {
          .overrideAuthority(TestUtils.TEST_SERVER_HOST)
    }

  }
      ServerCredentials serverCreds;
    try (InputStream serverCert = TlsTesting.loadCert("server1.pem");
    ChannelCredentials channelCreds;
          .overrideAuthority("notgonnamatch.example.com")
              OkHttpChannelBuilder.forAddress("localhost", server.getPort())

          .hostnameVerifier((hostname, session) -> true)
      try (InputStream caCert = TlsTesting.loadCert("ca.pem")) {
    OkHttpClientTransport.enablePerRpcAuthorityCheck = true;
import java.util.Arrays;
  }
    }
          .trustManager(caCert)
    ServerCredentials serverCreds;
    ManagedChannel channel = grpcCleanupRule.register(clientChannel(server, channelCreds));
          .trustManager(caCert)
      ClientCalls.blockingUnaryCall(channel, SimpleServiceGrpc.getUnaryRpcMethod(),
import java.io.IOException;
          .clientAuth(TlsServerCredentials.ClientAuth.OPTIONAL)
    } finally {
    Server server = grpcCleanupRule.register(server(serverCreds));
      try (InputStream caCert = TlsTesting.loadCert("ca.pem")) {
 * you may not use this file except in compliance with the License.
            TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
          .build();

import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
              CallOptions.DEFAULT.withAuthority("disallowed.name.com"),

           InputStream serverPrivateKey = TlsTesting.loadCert("server1.key")) {
    Server server = grpcCleanupRule.register(server(serverCreds));
import io.grpc.Status;
  @Test
      String peer = ((SSLSocket) socket).getHandshakeSession().getPeerHost();
    public void checkServerTrusted(X509Certificate[] chain, String authType)
    try (InputStream clientCertChain = TlsTesting.loadCert("client.pem");
    private final X509TrustManager delegate;
      Assume.assumeNoException(ex);
  }
      Server server = grpcCleanupRule.register(server(serverCreds));
  private static Server server(ServerCredentials creds) throws IOException {
        Platform.get().getProvider(), TestUtils.loadCert("ca.pem"));
  @Test
          .clientAuth(TlsServerCredentials.ClientAuth.REQUIRE)
      return delegate.getAcceptedIssuers();
    try (InputStream caCert = TlsTesting.loadCert("ca.pem")) {
    ClientCalls.blockingUnaryCall(channel, SimpleServiceGrpc.getUnaryRpcMethod(),

    KeyStore ks = KeyStore.getInstance(KeyStore.getDefaultType());
 * Licensed under the Apache License, Version 2.0 (the "License");

        .directExecutor()
        X509TrustManager x509ExtendedTrustManager =
      }
import io.grpc.ManagedChannel;
import javax.net.ssl.X509TrustManager;
      }
   * Checks against a limited set of hostnames. In production, EndpointIdentificationAlgorithm is
      Server server = grpcCleanupRule.register(server(serverCreds));
    @Override
    @Override


    ManagedChannel channel = grpcCleanupRule.register(
    ServerCredentials serverCreds;
      ManagedChannel channel = grpcCleanupRule.register(clientChannel(server, channelCreds));
    try (InputStream caCert = TlsTesting.loadCert("ca.pem")) {
                .keyManager(serverCert, serverPrivateKey)
    try (InputStream serverCert = TlsTesting.loadCert("server1.pem");
import org.junit.runners.JUnit4;
      delegate.checkClientTrusted(chain, authType, socket);
      throws Exception {
  }
    assertRpcFails(channel);
              SimpleRequest.getDefaultInstance());
    @Override
  public void untrustedClient_fails() throws Exception {
      ChannelCredentials channelCreds;
      SSLSocketFactory sslSocketFactory = TestUtils.newSslSocketFactoryForCa(
              SimpleRequest.getDefaultInstance());
      }
            .trustManager(caCert)
              CallOptions.DEFAULT.withAuthority("foo.test.google.fr"),
          .build();
                SimpleRequest.getDefaultInstance());
                SimpleRequest.getDefaultInstance());
        .start();
    Server server = grpcCleanupRule.register(server(serverCreds));
  @Test
      OkHttpClientTransport.enablePerRpcAuthorityCheck = false;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          .trustManager(caCert)

  private static class HostnameCheckingX509ExtendedTrustManager
        ClientCalls.blockingUnaryCall(channel, SimpleServiceGrpc.getUnaryRpcMethod(),
    ServerCredentials serverCreds;
  @Test
        .overrideAuthority(TestUtils.TEST_SERVER_HOST);
            throws CertificateException {
    public X509Certificate[] getAcceptedIssuers() {
      ClientCalls.blockingUnaryCall(channel, SimpleServiceGrpc.getUnaryRpcMethod(),
  @Test
      ManagedChannel channel = grpcCleanupRule.register(clientChannel(server, channelCreds));
  private static ManagedChannel clientChannel(Server server, ChannelCredentials creds) {
    }
        assertThat(ex.getStatus().getDescription()).isEqualTo(
import io.grpc.testing.TlsTesting;
           InputStream serverPrivateKey = TlsTesting.loadCert("server1.key")) {
        serverCreds = TlsServerCredentials.newBuilder()
  @Before
         InputStream clientPrivateKey = TlsTesting.loadCert("client.key");

      Server server = grpcCleanupRule.register(server(serverCreds));
 * distributed under the License is distributed on an "AS IS" BASIS,
          throws Exception {

      ServerCredentials serverCreds;

      ks.load(null, null);
        channelCreds = TlsChannelCredentials.newBuilder()
  @Test
              .trustManager(new FakeTrustManager(x509ExtendedTrustManager))
  @Rule
           InputStream serverPrivateKey = TlsTesting.loadCert("server1.key")) {
        serverCreds = TlsServerCredentials.newBuilder()
            SimpleRequest.getDefaultInstance());
            throws CertificateException {
    SSLSocketFactory sslSocketFactory = TestUtils.newSslSocketFactoryForCa(
          .trustManager(caCert)
      } catch (StatusRuntimeException ex) {
    ChannelCredentials channelCreds;
    } finally {

        ClientCalls.blockingUnaryCall(channel, SimpleServiceGrpc.getUnaryRpcMethod(),
          .keyManager(serverCert, serverPrivateKey)

    }
              SimpleRequest.getDefaultInstance());
         InputStream serverPrivateKey = TlsTesting.loadCert("server1.key")) {
         InputStream serverPrivateKey = TlsTesting.loadCert("server1.key")) {
  public void hostnameVerifierFails_fails()
    assertRpcFails(channel);
    return Arrays.stream(trustManagerFactory.getTrustManagers())
      serverCreds = TlsServerCredentials.newBuilder()
      }
import org.junit.Test;
          .keyManager(serverCert, serverPrivateKey)
    // expect READY or IDLE.
      stub.unaryRpc(SimpleRequest.getDefaultInstance());
    ManagedChannel channel = grpcCleanupRule.register(clientChannelBuilder(server, channelCreds)
      Server server, ChannelCredentials creds) {
  private static Status assertRpcFails(ManagedChannel channel) {
                      .directExecutor()
    Status status = assertRpcFails(channel);
         InputStream serverPrivateKey = TlsTesting.loadCert("server1.key")) {
    }
      X509ExtendedTrustManager regularTrustManager =
    ManagedChannel channel = grpcCleanupRule.register(clientChannel(server, channelCreds));
          .build();
    ChannelCredentials channelCreds;
          .build();
  }

    }
      }
           InputStream serverPrivateKey = TlsTesting.loadCert("server1.key")) {
          .trustManager(caCert)
      perRpcAuthorityOverride_notX509ExtendedTrustManager_badAuthority_flagDisabled_succeeds()
  public void missingRequiredClientCert_fails() throws Exception {
              .keyManager(serverCert, serverPrivateKey)
  }

                .trustManager(new HostnameCheckingX509ExtendedTrustManager(regularTrustManager))
                      .build());
    assertThat(status.getCause()).isInstanceOf(SSLPeerUnverifiedException.class);
           InputStream serverPrivateKey = TlsTesting.loadCert("server1.key")) {
    ClientCalls.blockingUnaryCall(channel, SimpleServiceGrpc.getUnaryRpcMethod(),
    Server server = grpcCleanupRule.register(server(serverCreds));
        channelCreds = TlsChannelCredentials.newBuilder()
      channelCreds = TlsChannelCredentials.newBuilder()
    }
              .keyManager(serverCert, serverPrivateKey)
  public void perRpcAuthorityOverride_notX509ExtendedTrustManager_badAuthority_fails()
  public void perRpcAuthorityOverride_trustManager_denied_flagDisabled_succeeds()
                .keyManager(serverCert, serverPrivateKey)

    }
      channelCreds = TlsChannelCredentials.newBuilder()
        serverCreds = TlsServerCredentials.newBuilder()
              SimpleRequest.getDefaultInstance());
        OkHttpChannelBuilder.forAddress("localhost", server.getPort())
    }
    ChannelCredentials channelCreds;
    try {
      assertWithMessage("TLS handshake should have failed, but didn't; received RPC response")
      this.delegate = delegate;

    }
      throws Exception {
import java.security.KeyStore;
      }
    }
    // This checks for the "Java 9 ALPN API" which was backported to Java 8u252. The Kokoro Windows
      } catch (StatusRuntimeException ex) {
import javax.net.ssl.SSLSocket;
    public void checkServerTrusted(X509Certificate[] chain, String authType, Socket socket)
              .build();
    ManagedChannel channel = grpcCleanupRule.register(clientChannel(server, channelCreds));
    }
  public void hostnameVerifierTrusts_succeeds()
    try (InputStream serverCert = TlsTesting.loadCert("server1.pem");
      try (InputStream caCert = TlsTesting.loadCert("ca.pem")) {
    try (InputStream caCert = TlsTesting.loadCert("ca.pem")) {
      ServerCredentials serverCreds;
}
      }
                .build();
    ServerCredentials serverCreds;
        assertThat(ex.getStatus().getCode()).isEqualTo(Status.Code.UNAVAILABLE);
    } catch (StatusRuntimeException e) {
          .fail();
    ClientCalls.blockingUnaryCall(channel, SimpleServiceGrpc.getUnaryRpcMethod(),
      delegate.checkServerTrusted(chain, authType, socket);
  }
    }
  public void perRpcAuthorityOverride_hostnameVerifier_badAuthority_flagDisabled_succeeds()
          .build();
  }

      // Shouldn't really happen, as we're not loading any data.

              .build();
        .overrideAuthority("notgonnamatch.example.com")
    }

          .trustManager(caCert)
    } finally {
import io.grpc.ManagedChannelBuilder;
      super.checkServerTrusted(chain, authType, socket);
  }
        Platform.get().getProvider(), TestUtils.loadCert("ca.pem"));
            .filter(trustManager -> trustManager instanceof X509ExtendedTrustManager).findFirst();
import javax.net.ssl.TrustManager;
  @IgnoreJRERequirement
  @Test
         InputStream serverPrivateKey = TlsTesting.loadCert("server1.key");
    Server server = grpcCleanupRule.register(server(serverCreds));
        channelCreds = TlsChannelCredentials.newBuilder()

    }
  private static class FakeTrustManager implements X509TrustManager {
      Server server = grpcCleanupRule.register(server(serverCreds));
    public void unaryRpc(SimpleRequest req, StreamObserver<SimpleResponse> respOb) {

  }
    try (InputStream caCert = TlsTesting.loadCert("ca.pem")) {
   */
    try {
      }
              .build();
@RunWith(JUnit4.class)
          .build();
          throws Exception {
    }
           InputStream serverPrivateKey = TlsTesting.loadCert("server1.key")) {
      } catch (StatusRuntimeException ex) {
import io.grpc.TlsChannelCredentials;
      ChannelCredentials channelCreds;
      ChannelCredentials channelCreds;
      try (InputStream serverCert = TlsTesting.loadCert("server1.pem");
          .keyManager(clientCertChain, clientPrivateKey)
    ServerCredentials serverCreds;
 * limitations under the License.
    }
  }
                .build();
                (X509ExtendedTrustManager) getX509ExtendedTrustManager(caCert).get();
  public void perRpcAuthorityOverride_trustManager_permitted_succeeds() throws Exception {
              CallOptions.DEFAULT.withAuthority("good.test.google.fr"),
    }
      status = e.getStatus();
    }
    trustManagerFactory.init(ks);
    public void checkServerTrusted(X509Certificate[] chain, String authType, Socket socket)
      Server server = grpcCleanupRule.register(server(serverCreds));
  /** Used to simulate the case of X509ExtendedTrustManager not present. */
            .build();
        .isAnyOf(ConnectivityState.TRANSIENT_FAILURE, ConnectivityState.CONNECTING);
      channelCreds = TlsChannelCredentials.newBuilder()
    ManagedChannel channel = grpcCleanupRule.register(clientChannel(server, channelCreds));
      ServerCredentials serverCreds;
    }
            CallOptions.DEFAULT.withAuthority("disallowed.name.com"),
      OkHttpClientTransport.enablePerRpcAuthorityCheck = false;

    }
import javax.net.ssl.SSLEngine;
  }
      OkHttpClientTransport.enablePerRpcAuthorityCheck = false;
import java.security.cert.CertificateException;
        assertThat(ex.getStatus().getCode()).isEqualTo(Status.Code.UNAVAILABLE);
            throws CertificateException {
    }
      delegate.checkServerTrusted(chain, authType);
    } finally {
      try (InputStream caCert = TlsTesting.loadCert("ca.pem")) {
    }
import javax.net.ssl.TrustManagerFactory;
    }

          .build());
    }
import io.grpc.internal.testing.TestUtils;
          .clientAuth(TlsServerCredentials.ClientAuth.REQUIRE)
    }
  @Test
      if (!"foo.test.google.fr".equals(peer) && !"good.test.google.fr".equals(peer)) {
    } catch (NoSuchMethodException | UnsupportedOperationException ex) {
      }
  }
import javax.net.ssl.SSLSocketFactory;
    private final X509ExtendedTrustManager delegate;
    }
  @Test
  public void perRpcAuthorityOverride_notX509ExtendedTrustManager_goodAuthority_succeeds()
         InputStream serverPrivateKey = TlsTesting.loadCert("server1.key")) {
                      .overrideAuthority(TestUtils.TEST_SERVER_HOST)
                      .sslSocketFactory(sslSocketFactory)
import org.junit.Assume;
    @Override
                .keyManager(serverCert, serverPrivateKey)
            .isEqualTo("HostNameVerifier verification failed for authority 'disallowed.name.com'");
        X509ExtendedTrustManager regularTrustManager =
      }

    }

    }
                .build();
  public void unmatchedServerSubjectAlternativeNames_fails() throws Exception {
                .build();
    OkHttpClientTransport.enablePerRpcAuthorityCheck = true;
      serverCreds = TlsServerCredentials.newBuilder()
        fail("Expected exception for authority verification failure.");
          .keyManager(serverCert, serverPrivateKey)
            .trustManager(caCert)

      try (InputStream serverCert = TlsTesting.loadCert("server1.pem");
    public X509Certificate[] getAcceptedIssuers() {
          .trustManager(caCert)
          .keyManager(serverCert, serverPrivateKey)
         InputStream caCert = TlsTesting.loadCert("ca.pem")) {

  private static final class SimpleServiceImpl extends SimpleServiceGrpc.SimpleServiceImplBase {
            throws CertificateException {
    for (X509Certificate cert : certs) {
import static com.google.common.truth.Truth.assertWithMessage;
    OkHttpClientTransport.enablePerRpcAuthorityCheck = true;
import io.grpc.stub.StreamObserver;
      try (InputStream serverCert = TlsTesting.loadCert("server1.pem");
      X500Principal principal = cert.getSubjectX500Principal();
  public void checkForAlpnApi() throws Exception {
                .trustManager(new FakeTrustManager(x509ExtendedTrustManager))
public class TlsTest {
  private static ManagedChannelBuilder<?> clientChannelBuilder(
         InputStream caCert = TlsTesting.loadCert("ca.pem")) {
    Server server = grpcCleanupRule.register(server(serverCreds));
                .build();
      try (InputStream serverCert = TlsTesting.loadCert("server1.pem");
      serverCreds = TlsServerCredentials.newBuilder()
    OkHttpClientTransport.enablePerRpcAuthorityCheck = true;
      try (InputStream serverCert = TlsTesting.loadCert("server1.pem");
      serverCreds = TlsServerCredentials.newBuilder()
      X509TrustManager x509ExtendedTrustManager =
    try {
  public void
    // We really want to see TRANSIENT_FAILURE here, but if the test runs slowly the 1s backoff
    }
import javax.net.ssl.SSLPeerUnverifiedException;
      ChannelCredentials channelCreds;
          .build();
         InputStream serverPrivateKey = TlsTesting.loadCert("server1.key")) {
          .clientAuth(TlsServerCredentials.ClientAuth.REQUIRE)
    ManagedChannel channel = grpcCleanupRule.register(
      extends ForwardingX509ExtendedTrustManager {
    assertThat(channel.getState(false))

        assertThat(ex.getStatus().getCode()).isEqualTo(Status.Code.UNAVAILABLE);
  @Test
    ChannelCredentials channelCreds = TlsChannelCredentials.create();
          .trustManager(caCert)
        serverCreds = TlsServerCredentials.newBuilder()
    @Override
    // may be exceeded by the time the failure happens (since it counts from the start of the
        channelCreds = TlsChannelCredentials.newBuilder()
              (X509ExtendedTrustManager) getX509ExtendedTrustManager(caCert).get();
 */
        throws CertificateException {
  @Test
    }
  }
    @Override
    public void checkClientTrusted(X509Certificate[] chain, String authType)
    }

  /**
      ManagedChannel channel = grpcCleanupRule.register(
            .build();
    @Override
      try (InputStream caCert = TlsTesting.loadCert("ca.pem")) {
    }
  @Test
import io.grpc.StatusRuntimeException;
      ServerCredentials serverCreds;
    OkHttpClientTransport.enablePerRpcAuthorityCheck = true;
      }
                (X509ExtendedTrustManager) getX509ExtendedTrustManager(caCert).get();
      serverCreds = TlsServerCredentials.newBuilder()
          .build();

      this.delegate = x509ExtendedTrustManager;
