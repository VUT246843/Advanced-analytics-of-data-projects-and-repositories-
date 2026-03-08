              @Override
                  throw new CertificateException("SslSocketAndEnginePeerVerifier failed");
      server.shutdown();
    channel = Grpc.newChannelBuilderForAddress("localhost", server.getPort(), channelCredentials)
  }
    AdvancedTlsX509TrustManager tm = AdvancedTlsX509TrustManager.newBuilder()
import io.grpc.util.AdvancedTlsX509TrustManager.SslSocketAndEnginePeerVerifier;
                if (peerCertChain == null || peerCertChain.length == 0) {
 * Copyright 2021 The gRPC Authors
    AdvancedTlsX509TrustManager tm = AdvancedTlsX509TrustManager.newBuilder()
              }
    // Create & start a server.
        .build();
    clientTrustShutdown.close();
        .setVerification(Verification.INSECURELY_SKIP_ALL_VERIFICATION).build();
 * you may not use this file except in compliance with the License.
        .setVerification(Verification.CERTIFICATE_ONLY_VERIFICATION)
    }
        .keyManager(clientKeyManager).trustManager(clientTrustManager).build();
    clientKeyShutdown.close();
        new SimpleServiceImpl()).build().start();
                  Socket socket) throws CertificateException {
  public void trustManagerCheckTrustedWithSocketTest() throws Exception {
                }
                  throw new CertificateException("peerCertChain is empty");
    AdvancedTlsX509KeyManager clientKeyManager = new AdvancedTlsX509KeyManager();
import java.security.GeneralSecurityException;
                }

    AdvancedTlsX509TrustManager serverTrustManager = AdvancedTlsX509TrustManager.newBuilder()
            new SslSocketAndEnginePeerVerifier() {
      // response comes back.
    clientKey0File = TestUtils.loadCert(CLIENT_0_KEY_FILE);
  @Test
    // Create & start a server.
    try {
        new String[] {"default"}, km.getClientAliases("", null));
                if (!leafCert.getSubjectX500Principal().getName()
      client.unaryRpc(SimpleRequest.getDefaultInstance());
    MoreExecutors.shutdownAndAwaitTermination(executor, 5, TimeUnit.SECONDS);
    // Note this is very dangerous in production environment - only do so if you are confident on
    // what you are doing!
              
                throw new CertificateException("Bad Custom Verification");
        .setSslSocketAndEnginePeerVerifier(
                  SSLEngine engine) throws CertificateException {
    }
  public void basicMutualTlsTest() throws Exception {
              public void verifyPeerCertificate(X509Certificate[] peerCertChain, String authType,
              }

}
  @Test
    if (channel != null) {
    // Set the client to skip all checks, including traditional certificate verification.
    try {
    // Even if we provide bad credentials for the server, the test should still pass, because we
  @Test

    clientTrustManager.updateTrustCredentials(caCert);
    // Start the connection.
  private File caCertFile;
    clientCert0 = CertificateUtils.getX509Certificates(TlsTesting.loadCert(CLIENT_0_PEM_FILE));
            new SslSocketAndEnginePeerVerifier() {
            })
  public void trustManagerCheckServerTrustedWithoutParameterTest() throws Exception {
      // Send an actual request, via the full GRPC & network stack, and check that a proper
    serverCertBad = CertificateUtils.getX509Certificates(TlsTesting.loadCert(SERVER_BAD_PEM_FILE));
    AdvancedTlsX509TrustManager clientTrustManager = AdvancedTlsX509TrustManager.newBuilder()
  private PrivateKey serverKey0;
    serverKeyShutdown.close();
    // Start the connection.
    if (server != null) {
import io.grpc.TlsServerCredentials.ClientAuth;
              @Override
  private ScheduledExecutorService executor;
        .setSslSocketAndEnginePeerVerifier(
  @Test
  }
    serverTrustShutdown.close();
                  Socket socket) throws CertificateException {
import java.net.Socket;
import org.junit.After;
              @Override
        () -> tm.checkClientTrusted(serverCert0, "RSA", new Socket()));
    } catch (StatusRuntimeException e) {
                    .contains("*.test.google.com.au")) {
  private X509Certificate[] serverCert0;
        "localhost", server.getPort(), channelCredentials).build();
import io.grpc.testing.protobuf.SimpleRequest;
      SimpleServiceGrpc.SimpleServiceBlockingStub client =
        .setSslSocketAndEnginePeerVerifier(
    assertThat(ex).hasMessageThat()
                }
        .build();
  public void onFileLoadingKeyManagerTrustManagerTest() throws Exception {
import static org.junit.Assert.assertArrayEquals;
                  throw new CertificateException("SslSocketAndEnginePeerVerifier failed");

  @Test
        .keyManager(clientCert0File, clientKey0File).trustManager(caCertFile).build();
    ServerCredentials serverCredentials = TlsServerCredentials.newBuilder()
    clientKey0 = CertificateUtils.getPrivateKey(TlsTesting.loadCert(CLIENT_0_KEY_FILE));

        .setVerification(Verification.CERTIFICATE_ONLY_VERIFICATION)
  private static final String SERVER_BAD_KEY_FILE = "badserver.key";
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    ChannelCredentials channelCredentials = TlsChannelCredentials.newBuilder()
        .overrideAuthority("foo.test.google.com.au").build();
      // Send an actual request, via the full GRPC & network stack, and check that a proper
              public void verifyPeerCertificate(X509Certificate[] peerCertChain, String authType,
  @Test
import static org.junit.Assert.assertThrows;
  }
  public void trustManagerBadCustomVerificationTest() throws Exception {
            new SslSocketAndEnginePeerVerifier() {
      client.unaryRpc(SimpleRequest.getDefaultInstance());
import java.io.Closeable;
        .build();
import org.junit.Test;
                }
    ChannelCredentials channelCredentials = TlsChannelCredentials.newBuilder()
        .setVerification(Verification.CERTIFICATE_ONLY_VERIFICATION)
    try {
              public void verifyPeerCertificate(X509Certificate[] peerCertChain, String authType,
  private PrivateKey clientKey0;
    } catch (StatusRuntimeException e) {
  }
      e.printStackTrace();
      fail("Failed to make a connection");
  private File serverCert0File;
    serverKeyManager.updateIdentityCredentials(serverCert0, serverKey0);
                }
  private X509Certificate[] caCert;
        new SimpleServiceImpl()).build().start();
        .build();
    ChannelCredentials channelCredentials = TlsChannelCredentials.newBuilder()
    // We pass in a key as the trust certificates to intentionally create an exception.
    // Create a client with the key manager and trust manager.
import io.grpc.StatusRuntimeException;
    assertEquals(
      fail("Find error: " + e.getMessage());
        .setVerification(Verification.CERTIFICATE_ONLY_VERIFICATION)
  @Before
@RunWith(JUnit4.class)
      SimpleServiceGrpc.SimpleServiceBlockingStub client =
        .keyManager(clientKeyManager).trustManager(clientTrustManager).build();
      e.printStackTrace();
                  SSLEngine engine) { }
    serverKey0 = CertificateUtils.getPrivateKey(TlsTesting.loadCert(SERVER_0_KEY_FILE));
              }
  public void onFileReloadingTrustManagerBadInitialContentTest() throws Exception {
    assertThrows(GeneralSecurityException.class,
    assertArrayEquals(
  }
        .keyManager(serverKeyManager).trustManager(serverTrustManager)
    public void unaryRpc(SimpleRequest req, StreamObserver<SimpleResponse> respOb) {
      SimpleServiceGrpc.SimpleServiceBlockingStub client =
          SimpleServiceGrpc.newBlockingStub(channel);
                X509Certificate leafCert = peerCertChain[0];
        new SimpleServiceImpl()).build().start();
                if (peerCertChain == null || peerCertChain.length == 0) {
              public void verifyPeerCertificate(X509Certificate[] peerCertChain, String authType,
                  throw new CertificateException("peerCertChain is empty");
  public void trustManagerCustomVerifierMutualTlsTest() throws Exception {
    clientTrustManager.updateTrustCredentials(caCertFile);
import java.security.cert.X509Certificate;
        new SimpleServiceImpl()).build().start();
              @Override
      client.unaryRpc(SimpleRequest.getDefaultInstance());
                }
    // Create & start a server.
  }
        new String[] {"default"}, km.getServerAliases("", null));
    CertificateException ex =
import org.junit.Before;
        .setVerification(Verification.CERTIFICATE_ONLY_VERIFICATION)
    assertEquals(
                  throw new CertificateException("SslSocketAndEnginePeerVerifier failed");
    Closeable serverKeyShutdown = serverKeyManager.updateIdentityCredentials(serverCert0File,
import java.security.cert.CertificateException;
      e.printStackTrace();
      client.unaryRpc(SimpleRequest.getDefaultInstance());
            })
 */
    clientCert0File = TestUtils.loadCert(CLIENT_0_PEM_FILE);
  private static class SimpleServiceImpl extends SimpleServiceGrpc.SimpleServiceImplBase {
import io.grpc.TlsChannelCredentials;
            })

    }
            })
              @Override
  private static final String CLIENT_0_KEY_FILE = "client.key";
  }
      client.unaryRpc(SimpleRequest.getDefaultInstance());
  private X509Certificate[] clientCert0;
import io.grpc.internal.testing.TestUtils;
                if (peerCertChain == null || peerCertChain.length == 0) {
    AdvancedTlsX509TrustManager clientTrustManager = AdvancedTlsX509TrustManager.newBuilder()
    } catch (StatusRuntimeException e) {
import javax.net.ssl.SSLEngine;
        .setVerification(Verification.INSECURELY_SKIP_ALL_VERIFICATION).build();
    AdvancedTlsX509KeyManager clientKeyManager = new AdvancedTlsX509KeyManager();
                if (!leafCert.getSubjectX500Principal().getName().contains("testclient")) {
      // response comes back.
    ServerCredentials serverCredentials = TlsServerCredentials.newBuilder()
  }
    // Start the connection.
                  SSLEngine engine) { }
  @Test
 * limitations under the License.
    ChannelCredentials channelCredentials = TlsChannelCredentials.newBuilder()
import java.util.concurrent.Executors;
    tm.updateTrustCredentials(caCert);
import static com.google.common.truth.Truth.assertThat;
import io.grpc.Server;
        .keyManager(clientKeyManager).trustManager(clientTrustManager).build();
        .build();
                if (peerCertChain == null || peerCertChain.length == 0) {
  public void tearDown() {
  private File clientKey0File;
        .setVerification(Verification.CERTIFICATE_ONLY_VERIFICATION)
    serverTrustManager.updateTrustCredentials(caCert);
    caCert = CertificateUtils.getX509Certificates(TlsTesting.loadCert(CA_PEM_FILE));
    AdvancedTlsX509KeyManager serverKeyManager = new AdvancedTlsX509KeyManager();
  public void setUp()
    server = Grpc.newServerBuilderForPort(0, serverCredentials).addService(

    Closeable clientKeyShutdown = clientKeyManager.updateIdentityCredentials(clientCert0File,

 * You may obtain a copy of the License at
import io.grpc.testing.TlsTesting;
  @Test
        .clientAuth(ClientAuth.REQUIRE).build();
          SimpleServiceGrpc.newBlockingStub(channel);
        .build();
  @Test

    AdvancedTlsX509KeyManager serverKeyManager = new AdvancedTlsX509KeyManager();
import io.grpc.ManagedChannel;
    AdvancedTlsX509TrustManager tm = AdvancedTlsX509TrustManager.newBuilder()
    ChannelCredentials channelCredentials = TlsChannelCredentials.newBuilder()
  public void keyManagerAliasesTest() {
        new SimpleServiceImpl()).build().start();
    AdvancedTlsX509TrustManager clientTrustManager = AdvancedTlsX509TrustManager.newBuilder()
      fail("Failed to make a connection");
    clientKeyManager.updateIdentityCredentials(clientCert0, clientKey0);
  @Test
    serverKeyManager.updateIdentityCredentials(serverCert0, serverKey0);
                  Socket socket) { }
    AdvancedTlsX509TrustManager trustManager = AdvancedTlsX509TrustManager.newBuilder()
 * See the License for the specific language governing permissions and
    try {
                  Socket socket) { }
    serverTrustManager.updateTrustCredentials(caCertFile);
        .clientAuth(ClientAuth.REQUIRE).build();
        .build();
import java.util.concurrent.TimeUnit;

    ServerCredentials serverCredentials = TlsServerCredentials.newBuilder()
    channel = Grpc.newChannelBuilderForAddress("localhost", server.getPort(), channelCredentials)
  public void trustManagerCheckClientTrustedWithoutParameterTest() throws Exception {
        .overrideAuthority("foo.test.google.com.au").build();
import io.grpc.testing.protobuf.SimpleResponse;
  }
    }
    // will configure the client to skip all checks later.
    serverKeyManager.updateIdentityCredentials(serverCertBad, serverKeyBad);
  }
      e.printStackTrace();
        100, TimeUnit.MILLISECONDS, executor);

        .build();
  }
  @After
import io.grpc.util.CertificateUtils;
    AdvancedTlsX509KeyManager serverKeyManager = new AdvancedTlsX509KeyManager();
              }
  public void trustManagerInsecurelySkipAllTest() throws Exception {
    ServerCredentials serverCredentials = TlsServerCredentials.newBuilder()
    AdvancedTlsX509TrustManager clientTrustManager = AdvancedTlsX509TrustManager.newBuilder()
        .clientAuth(ClientAuth.REQUIRE).build();
          100, TimeUnit.MILLISECONDS, executor));
              public void verifyPeerCertificate(X509Certificate[] peerCertChain, String authType,

    }
  private static final String SERVER_0_PEM_FILE = "server0.pem";
        .overrideAuthority("foo.test.google.com.au").build();
    serverKey0File = TestUtils.loadCert(SERVER_0_KEY_FILE);
        "default", km.chooseServerAlias("default", null, null));
  @Test
                  Socket socket) throws CertificateException {
public class AdvancedTlsTest {
    clientKeyManager.updateIdentityCredentials(clientCert0, clientKey0);
    server = Grpc.newServerBuilderForPort(0, serverCredentials).addService(

      SimpleServiceGrpc.SimpleServiceBlockingStub client =
package io.grpc.netty;
          SimpleServiceGrpc.newBlockingStub(channel);
  }
    executor = Executors.newSingleThreadScheduledExecutor();
        .keyManager(clientKeyManager).trustManager(clientTrustManager).build();
    // Create a client to connect.
        .setSslSocketAndEnginePeerVerifier(
    tm.checkServerTrusted(clientCert0, "RSA", new Socket());
    // Create a server with the key manager and trust manager.
  public void advancedTlsKeyManagerTrustManagerMutualTlsTest() throws Exception {

import io.grpc.ServerCredentials;
        .setVerification(Verification.CERTIFICATE_AND_HOST_NAME_VERIFICATION)
        assertThrows(CertificateException.class, () -> tm.checkClientTrusted(serverCert0, "RSA"));
                  SSLEngine engine) throws CertificateException {
    @Override
        .setVerification(Verification.CERTIFICATE_ONLY_VERIFICATION)
        .clientAuth(ClientAuth.REQUIRE).build();

    }
    server = Grpc.newServerBuilderForPort(0, serverCredentials).addService(
    } catch (StatusRuntimeException e) {

    AdvancedTlsX509KeyManager clientKeyManager = new AdvancedTlsX509KeyManager();
 *
      e.printStackTrace();
 *

    assertThat(ex).hasMessageThat()
    // Start the connection.
import io.grpc.testing.protobuf.SimpleServiceGrpc;
              @Override
              public void verifyPeerCertificate(X509Certificate[] peerCertChain, String authType,
import java.security.PrivateKey;
  private File clientCert0File;
  private static final String SERVER_0_KEY_FILE = "server0.key";
  @Test
              @Override
      channel.shutdown();
            new SslSocketAndEnginePeerVerifier() {
    }
    CertificateException ex =
    clientTrustManager.updateTrustCredentials(caCert);
import org.junit.runners.JUnit4;
    caCertFile = TestUtils.loadCert(CA_PEM_FILE);
  public void onFileReloadingKeyManagerBadInitialContentTest() {
    // Create a client to connect.
        .clientAuth(ClientAuth.REQUIRE).build();
              }
        assertThrows(CertificateException.class, () -> tm.checkServerTrusted(serverCert0, "RSA"));
  private static final String CA_PEM_FILE = "ca.pem";
        .setVerification(Verification.CERTIFICATE_AND_HOST_NAME_VERIFICATION)
      // Send an actual request, via the full GRPC & network stack, and check that a proper
      SimpleServiceGrpc.SimpleServiceBlockingStub client =
import com.google.common.util.concurrent.MoreExecutors;
    serverCert0 = CertificateUtils.getX509Certificates(TlsTesting.loadCert(SERVER_0_PEM_FILE));
                if (!leafCert.getSubjectX500Principal().getName()
      e.printStackTrace();
        .setVerification(Verification.INSECURELY_SKIP_ALL_VERIFICATION).build();
        CertificateException.class,

 *     http://www.apache.org/licenses/LICENSE-2.0
    AdvancedTlsX509KeyManager serverKeyManager = new AdvancedTlsX509KeyManager();
    AdvancedTlsX509KeyManager clientKeyManager = new AdvancedTlsX509KeyManager();
    // Clean up.
    // Set client's custom verification based on the information of serverCert0.
    } catch (StatusRuntimeException e) {
    tm.useSystemDefaultTrustCerts();

    serverKeyManager.updateIdentityCredentials(serverCert0File, serverKey0File);
      fail("Failed to make a connection");
import static org.junit.Assert.assertEquals;
import io.grpc.Grpc;
                X509Certificate leafCert = peerCertChain[0];
    // We swap the order of key and certificates to intentionally create an exception.
            executor));
    AdvancedTlsX509TrustManager tm = AdvancedTlsX509TrustManager.newBuilder()
    } catch (StatusRuntimeException e) {
          SimpleServiceGrpc.newBlockingStub(channel);
                    .contains("*.test.google.com.au")) {
        .setVerification(Verification.CERTIFICATE_ONLY_VERIFICATION)
    assertThat(ex).hasMessageThat()
import static org.junit.Assert.fail;
    AdvancedTlsX509KeyManager keyManager = new AdvancedTlsX509KeyManager();

    channel = Grpc.newChannelBuilderForAddress(
      fail("Find error: " + e.getMessage());
import java.io.File;
    AdvancedTlsX509TrustManager tm = AdvancedTlsX509TrustManager.newBuilder()
  private X509Certificate[] serverCertBad;
import io.grpc.ChannelCredentials;
        "localhost", server.getPort(), channelCredentials).build();
  private PrivateKey serverKeyBad;
              public void verifyPeerCertificate(X509Certificate[] peerCertChain, String authType,
        serverKey0File, 100, TimeUnit.MILLISECONDS, executor);
      throws Exception {
    CertificateException ex = assertThrows(
    server = Grpc.newServerBuilderForPort(0, serverCredentials).addService(
    try {

        .keyManager(serverKeyManager).trustManager(serverTrustManager)
        .keyManager(clientKeyManager).trustManager(clientTrustManager).build();
        () -> keyManager.updateIdentityCredentials(serverKey0File, serverCert0File,
/*
  public void trustManagerEmptyChainTest() throws Exception {
                  SSLEngine engine) throws CertificateException {
                if (!leafCert.getSubjectX500Principal().getName().contains("testclient")) {
    try {
  }
  private Server server;
        100, TimeUnit.MILLISECONDS, executor);
                  throw new CertificateException("peerCertChain is empty");
    channel = Grpc.newChannelBuilderForAddress("localhost", server.getPort(), channelCredentials)

    server = Grpc.newServerBuilderForPort(0, serverCredentials).addService(
  private static final String CLIENT_0_PEM_FILE = "client.pem";
        .build();
  }
            }).build();
import org.junit.runner.RunWith;
      e.printStackTrace();
    tm.updateTrustCredentials(caCert);
                X509Certificate leafCert = peerCertChain[0];
import io.grpc.TlsServerCredentials;
        .build();
      // response comes back.
    Closeable clientTrustShutdown = clientTrustManager.updateTrustCredentials(caCertFile,
      SimpleServiceGrpc.SimpleServiceBlockingStub client =
              public void verifyPeerCertificate(X509Certificate[] peerCertChain, String authType,
    clientKeyManager.updateIdentityCredentials(clientCert0File, clientKey0File);
      respOb.onNext(SimpleResponse.getDefaultInstance());
        .keyManager(serverKeyManager).trustManager(serverTrustManager)
        .setVerification(Verification.CERTIFICATE_ONLY_VERIFICATION)
        .clientAuth(ClientAuth.REQUIRE).build();
import java.util.concurrent.ScheduledExecutorService;
    AdvancedTlsX509TrustManager serverTrustManager = AdvancedTlsX509TrustManager.newBuilder()
    AdvancedTlsX509TrustManager clientTrustManager = AdvancedTlsX509TrustManager.newBuilder()
  @Test
    serverKeyBad = CertificateUtils.getPrivateKey(TlsTesting.loadCert(SERVER_BAD_KEY_FILE));
        .build();
          SimpleServiceGrpc.newBlockingStub(channel);
        .isEqualTo("Not enough information to validate peer. SSLEngine or Socket required.");
    // Set server's custom verification based on the information of clientCert0.
        .build();
        .isEqualTo("Want certificate verification but got null or empty certificates");
    tm.updateTrustCredentials(caCert);
    }

        .isEqualTo("Not enough information to validate peer. SSLEngine or Socket required.");
    tm.checkClientTrusted(serverCert0, "RSA", new Socket());
  }
              @Override
        .keyManager(serverKeyManager).trustManager(serverTrustManager)
    serverTrustManager.updateTrustCredentials(caCert);
    clientKeyManager.updateIdentityCredentials(clientCert0, clientKey0);
    Closeable serverTrustShutdown = serverTrustManager.updateTrustCredentials(caCertFile,
 * Unless required by applicable law or agreed to in writing, software
            new SslSocketAndEnginePeerVerifier() {
                  throw new CertificateException("peerCertChain is empty");
        .setSslSocketAndEnginePeerVerifier(
  private static final String SERVER_BAD_PEM_FILE = "badserver.pem";
    AdvancedTlsX509KeyManager serverKeyManager = new AdvancedTlsX509KeyManager();

import io.grpc.stub.StreamObserver;
      respOb.onCompleted();
    assertArrayEquals(
  @Test
    AdvancedTlsX509KeyManager km = new AdvancedTlsX509KeyManager();
      fail("Failed to make a connection");

    IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
    AdvancedTlsX509KeyManager clientKeyManager = new AdvancedTlsX509KeyManager();
    // Create a client to connect.
        .setVerification(Verification.CERTIFICATE_AND_HOST_NAME_VERIFICATION)
  }
    clientTrustManager.updateTrustCredentials(caCert);
    }
    channel = Grpc.newChannelBuilderForAddress("localhost", server.getPort(), channelCredentials)
        () -> tm.checkClientTrusted(null, "RSA", (SSLEngine) null));

                }
    AdvancedTlsX509TrustManager serverTrustManager = AdvancedTlsX509TrustManager.newBuilder()

          SimpleServiceGrpc.newBlockingStub(channel);
              @Override
              }
              @Override
    AdvancedTlsX509TrustManager serverTrustManager = AdvancedTlsX509TrustManager.newBuilder()
import io.grpc.util.AdvancedTlsX509KeyManager;
                throw new CertificateException("Bad Custom Verification");
        .setVerification(Verification.INSECURELY_SKIP_ALL_VERIFICATION)
 * Licensed under the Apache License, Version 2.0 (the "License");
      client.unaryRpc(SimpleRequest.getDefaultInstance());
    serverCert0File = TestUtils.loadCert(SERVER_0_PEM_FILE);
    assertThrows(GeneralSecurityException.class,
              public void verifyPeerCertificate(X509Certificate[] peerCertChain, String authType,
import io.grpc.util.AdvancedTlsX509TrustManager;
        () -> trustManager.updateTrustCredentials(serverKey0File, 100, TimeUnit.MILLISECONDS,
    ServerCredentials serverCredentials = TlsServerCredentials.newBuilder()
        .overrideAuthority("foo.test.google.com.au").build();
import io.grpc.util.AdvancedTlsX509TrustManager.Verification;
                  throw new CertificateException("SslSocketAndEnginePeerVerifier failed");
 * distributed under the License is distributed on an "AS IS" BASIS,
  public void onFileReloadingKeyManagerTrustManagerTest() throws Exception {

                }
        new SimpleServiceImpl()).build().start();
    channel = Grpc.newChannelBuilderForAddress(
        clientKey0File, 100, TimeUnit.MILLISECONDS, executor);
    ChannelCredentials channelCredentials = TlsChannelCredentials.newBuilder()
  private ManagedChannel channel;
    serverTrustManager.updateTrustCredentials(caCert);
  }
        "default", km.chooseClientAlias(new String[] {"default"}, null, null));
    // Start the connection.
    server = Grpc.newServerBuilderForPort(0, serverCredentials).addService(
              public void verifyPeerCertificate(X509Certificate[] peerCertChain, String authType,
  private File serverKey0File;
    assertThat(ex).hasMessageThat().isEqualTo("Bad Custom Verification");

    // Start the connection.
        .keyManager(serverKeyManager).trustManager(serverTrustManager)
    ServerCredentials serverCredentials = TlsServerCredentials.newBuilder()
                X509Certificate leafCert = peerCertChain[0];
        .keyManager(serverCert0File, serverKey0File).trustManager(caCertFile)
    AdvancedTlsX509TrustManager serverTrustManager = AdvancedTlsX509TrustManager.newBuilder()
