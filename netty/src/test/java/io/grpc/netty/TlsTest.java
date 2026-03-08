      // Thus, reliably detecting the underlying cause is not feasible.
    File clientPrivateKeyFile = TestUtils.loadCert("client.key");
   * from a client that has an untrusted certificate.
    // Create a client.
 * you may not use this file except in compliance with the License.
    // trusts both test CAs, so we can be sure that the handshake failure is due to the server
    clientContextBuilder = SslContextBuilder.forClient();
    if (sslProvider == SslProvider.JDK) {
import io.grpc.testing.protobuf.SimpleResponse;
    // attempt). Even so, CONNECTING is a strong indicator that the handshake failed; otherwise we'd

        .keyManager(clientCertChainFile, clientPrivateKeyFile)
    channel = clientChannel(server.getPort(), clientContextBuilder
      TestUtils.loadX509Cert("ca.pem")
  /**
   */
 * Licensed under the Apache License, Version 2.0 (the "License");
        .sslContext(sslContextBuilder.build());

    // attempt). Even so, CONNECTING is a strong indicator that the handshake failed; otherwise we'd

    assertThat(channel.getState(false))
      fail("TLS handshake should have failed, but didn't; received RPC response");
  }
    // rejecting the client's cert, not the client rejecting the server's cert.

    client.unaryRpc(SimpleRequest.getDefaultInstance());
   * Tests that a server configured to require client authentication refuses to accept connections
    };
@RunWith(Parameterized.class)
        try {
  private ServerBuilder<?> serverBuilder(int port, File serverCertChainFile,
        jdkProvider = Security.getProvider("SunJSSE");
  @Test
import org.junit.BeforeClass;
    } catch (StatusRuntimeException e) {
      client.unaryRpc(SimpleRequest.getDefaultInstance());
        sslProvider = SslProvider.JDK;
        Assume.assumeNotNull(jdkProvider);
  }
import static org.junit.Assert.fail;
  private Provider jdkProvider;
        .isAnyOf(ConnectivityState.TRANSIENT_FAILURE, ConnectivityState.CONNECTING);
        TestUtils.loadX509Cert("ca.pem")
 * Integration tests for Netty's TLS support.
    });
    // may be exceeded by the time the failure happens (since it counts from the start of the
    // expect READY or IDLE.
          Status.Code.UNAVAILABLE, e.getStatus().getCode());

    // Create & start a server.
    TestUtils.installConscryptIfAvailable();
  public void clientRejectedMismatchedHostname() throws Exception {
      TestUtils.loadX509Cert("ca.pem")
      TestUtils.loadX509Cert("ca.pem")
import java.security.NoSuchAlgorithmException;
    File serverPrivateKeyFile = TestUtils.loadCert("server1.key");
    server = serverBuilder(0, serverCertFile, serverPrivateKeyFile, serverTrustedCaCerts)
      assertEquals(
        .keyManager(clientCertChainFile, clientPrivateKeyFile)
        Assume.assumeTrue(OpenSsl.isAvailable());
import io.netty.handler.ssl.SslContextBuilder;
   */
    // Create & start a server.
    X509Certificate[] serverTrustedCaCerts = {
            .build()
      // GRPC reports this situation by throwing a StatusRuntimeException that wraps either a
import com.google.common.base.Throwables;
   * Tests that a client and a server configured using GrpcSslContexts can successfully
   * listed in an otherwise valid certificate.
    // Create a client.
        .trustManager(clientTrustedCaCerts)
          Status.Code.UNAVAILABLE, e.getStatus().getCode());
import io.grpc.testing.protobuf.SimpleRequest;
    X509Certificate[] clientTrustedCaCerts = {
      GrpcSslContexts.configure(sslContextBuilder, jdkProvider);

    File serverPrivateKeyFile = TestUtils.loadCert("badserver.key");
 */

 * You may obtain a copy of the License at
    } catch (StatusRuntimeException e) {

      case TCNATIVE:
import org.junit.runners.Parameterized.Parameter;
      GrpcSslContexts.configure(sslContextBuilder, sslProvider);
      TestUtils.loadX509Cert("ca.pem")
        .build()
    // Create & start a server.
    };
        = SslContextBuilder.forServer(serverCertChainFile, serverPrivateKeyFile);
          Class.forName("java.lang.Runtime$Version");
    server = serverBuilder(0, serverCertFile, serverPrivateKeyFile, serverTrustedCaCerts)
      case CONSCRYPT:
    }
          }
    // Create a client.
        throw new AssertionError();
 * distributed under the License is distributed on an "AS IS" BASIS,
    X509Certificate[] serverTrustedCaCerts = {
          Throwables.getStackTraceAsString(e),
import io.grpc.Status;
      File serverPrivateKeyFile, X509Certificate[] serverTrustedCaCerts) throws IOException {
          e.getStatus().getCode());
 * Copyright 2015 The gRPC Authors
  /**
        }
    }
        .addService(new SimpleServiceImpl())
      assertEquals(
    // We really want to see TRANSIENT_FAILURE here, but if the test runs slowly the 1s backoff
  }
    } catch (StatusRuntimeException e) {
    // may be exceeded by the time the failure happens (since it counts from the start of the
      // GRPC reports this situation by throwing a StatusRuntimeException that wraps either a
import io.grpc.Server;
    // Send an actual request, via the full GRPC & network stack, and check that a proper
        .start();
    } catch (StatusRuntimeException e) {
      // javax.net.ssl.SSLHandshakeException or a java.nio.channels.ClosedChannelException.
            Assume.assumeNoException("Not Java 9+ and Jetty ALPN does not seem available", ex);
    assertThat(channel.getState(false))
import io.grpc.internal.testing.TestUtils;
    switch (tlsImpl) {
  /**
    File clientPrivateKeyFile = TestUtils.loadCert("client.key");
        )
      // feasible.
    return NettyServerBuilder.forPort(port)
        .keyManager(clientCertChainFile, clientPrivateKeyFile)

        .build()
    }
   * Tests that a client configured using GrpcSslContexts refuses to talk to a server that has an
   * authentication.
   */
        .start();
    }
import java.security.cert.X509Certificate;
      TestUtils.loadX509Cert("ca.pem")
        TestUtils.loadX509Cert("ca.pem")


          try {
            GrpcSslContexts.configure(SslContextBuilder.forClient(), jdkProvider);
    return Arrays.asList(new Object[][] {
import io.grpc.ServerBuilder;
    File clientPrivateKeyFile = TestUtils.loadCert("badclient.key");
    server = serverBuilder(0, serverCertFile, serverPrivateKeyFile, serverTrustedCaCerts)
      // Thus, reliably detecting the underlying cause is not feasible.
    SimpleServiceGrpc.SimpleServiceBlockingStub client = SimpleServiceGrpc.newBlockingStub(channel);
import io.grpc.ConnectivityState;
  }
    File serverPrivateKeyFile = TestUtils.loadCert("server1.key");
    TCNATIVE, JDK, CONSCRYPT;
    // Create a client. Its credentials come from a CA that the server does not trust. The client
    // response comes back.

import java.util.Arrays;
      fail("TLS handshake should have failed, but didn't; received RPC response");
  }

  @Before
  public void basicClientServerIntegrationTest() throws Exception {
  private static ManagedChannel clientChannel(int port, SslContext sslContext) throws IOException {
      assertEquals(Throwables.getStackTraceAsString(e), Status.Code.UNAVAILABLE,
        break;
    }
import io.grpc.ManagedChannel;
    };
        } catch (ClassNotFoundException ignored) {
    } else {
  public static void loadConscrypt() {
  @BeforeClass
    // Check that the TLS handshake fails.
    }
    // Create & start a server. It requires client authentication and trusts only the test CA.
        .trustManager(clientTrustedCaCerts)
  }
    try {
  @Test
import javax.net.ssl.SSLContext;
 * See the License for the specific language governing permissions and
    channel = NettyChannelBuilder.forAddress("localhost", server.getPort())

  public TlsImpl tlsImpl;
    SimpleServiceGrpc.SimpleServiceBlockingStub client = SimpleServiceGrpc.newBlockingStub(channel);
          Status.Code.UNAVAILABLE, e.getStatus().getCode());
import io.netty.handler.ssl.OpenSsl;
    // response comes back.
import static com.google.common.truth.Truth.assertThat;
    SslContextBuilder sslContextBuilder
  @Test
   */
    };
    File clientCertChainFile = TestUtils.loadCert("client.pem");
            SSLContext.getDefault().getSupportedSSLParameters().getCipherSuites())
  }
    };
  @After
   * Test that a client fails to send requests over TLS to a server with an unexpected hostname

import static org.junit.Assert.assertEquals;

  public static enum TlsImpl {
package io.grpc.netty;
    File serverCertFile = TestUtils.loadCert("server1.pem");
            .keyManager(clientCertChainFile, clientPrivateKeyFile)
import org.junit.Test;
      case JDK:
    File serverCertFile = TestUtils.loadCert("badserver.pem");
        .build());
  private SslProvider sslProvider;
    server = serverBuilder(0, serverCertFile, serverPrivateKeyFile, serverTrustedCaCerts)
    return NettyChannelBuilder.forAddress("localhost", port)
        .sslContext(clientContextBuilder
   */
import java.io.IOException;
            .trustManager(clientTrustedCaCerts)
    MoreExecutors.shutdownAndAwaitTermination(executor, 5, TimeUnit.SECONDS);
    // Send an actual request, via the full GRPC & network stack, and check that a proper
 *     http://www.apache.org/licenses/LICENSE-2.0
  /**
/*

  private ManagedChannel channel;
      // GRPC reports this situation by throwing a StatusRuntimeException that wraps either a
    X509Certificate[] clientTrustedCaCerts = {
        .clientAuth(ClientAuth.REQUIRE);

    executor = Executors.newSingleThreadScheduledExecutor();
        .build());

    SimpleServiceGrpc.SimpleServiceBlockingStub client = SimpleServiceGrpc.newBlockingStub(channel);
          // Check for presence of an (ironic) class added in Java 9
      client.unaryRpc(SimpleRequest.getDefaultInstance());
import org.junit.runners.Parameterized.Parameters;
    // We really want to see TRANSIENT_FAILURE here, but if the test runs slowly the 1s backoff
  private ScheduledExecutorService executor;
    };
   * an untrusted certificate.
  }
        .sslContext(sslContext)
import java.util.concurrent.TimeUnit;
    SimpleServiceGrpc.SimpleServiceBlockingStub client = SimpleServiceGrpc.newBlockingStub(channel);
  public static Iterable<Object[]> data() {
        .isAnyOf(ConnectivityState.TRANSIENT_FAILURE, ConnectivityState.CONNECTING);
        .build();

    @Override
      TestUtils.loadX509Cert("ca.pem")
    // Create & start a server.
    File serverCertFile = TestUtils.loadCert("server1.pem");
        .trustManager(clientTrustedCaCerts)
import io.netty.handler.ssl.ClientAuth;
    // Check that the TLS handshake fails.
      // Thus, reliably detecting the underlying cause is not feasible.
          Throwables.getStackTraceAsString(e),
import java.util.concurrent.Executors;
        break;
        break;
        .trustManager(clientTrustedCaCerts)
    };
   * Tests that a server configured to require client authentication actually does require client
        .build()
  public void serverRejectsUntrustedClientCert() throws Exception {
      // number of SSLHandshakeExceptions. Thus, reliably detecting the underlying cause is not
    File clientCertChainFile = TestUtils.loadCert("badclient.pem");
    File clientCertChainFile = TestUtils.loadCert("client.pem");
import io.netty.handler.ssl.SslContext;
    File serverCertFile = TestUtils.loadCert("server1.pem");
        sslProvider = SslProvider.JDK;
    File clientPrivateKeyFile = TestUtils.loadCert("client.key");
      TestUtils.loadX509Cert("ca.pem")
import io.grpc.testing.protobuf.SimpleServiceGrpc;
        jdkProvider = Security.getProvider("Conscrypt");
  }
    X509Certificate[] serverTrustedCaCerts = {
        .isAnyOf(ConnectivityState.TRANSIENT_FAILURE, ConnectivityState.CONNECTING);
            .contains("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256"));
 *
    }
  private SslContextBuilder clientContextBuilder;
      client.unaryRpc(SimpleRequest.getDefaultInstance());

      // javax.net.ssl.SSLHandshakeException or a java.nio.channels.ClosedChannelException.
    if (channel != null) {
import org.junit.runner.RunWith;
  }
        .start();

import io.grpc.StatusRuntimeException;
import org.junit.runners.Parameterized;
 */

  @Parameter(value = 0)
    X509Certificate[] clientTrustedCaCerts = {
    File serverPrivateKeyFile = TestUtils.loadCert("server1.key");
        .negotiationType(NegotiationType.TLS)
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      GrpcSslContexts.configure(clientContextBuilder, sslProvider);
        .build();
    };
        sslProvider = SslProvider.OPENSSL;
  /**
    }
    }
    try {
   * Iterable of various configurations to use for tests.
import java.util.concurrent.ScheduledExecutorService;
}
        Assume.assumeTrue(Arrays.asList(
      default:
    };

      // TODO(carl-mastrangelo): eventually replace this with a hamcrest matcher.
        .addService(new SimpleServiceImpl())

  @Parameters(name = "{0}")

   * communicate with each other.
      fail("TLS handshake should have failed, but didn't; received RPC response");
      server.shutdown();
import io.grpc.stub.StreamObserver;
    File serverPrivateKeyFile = TestUtils.loadCert("server1.key");
    channel = clientChannel(server.getPort(), clientContextBuilder
          Throwables.getStackTraceAsString(e),
    assertThat(channel.getState(false))
import org.junit.Before;
        .start();
    if (sslProvider == SslProvider.JDK) {
      fail("TLS handshake should have failed, but didn't; received RPC response");
  public void tearDown() {
      TestUtils.loadX509Cert("ca.pem")
    // Create a client. It has no credentials.
    // We really want to see TRANSIENT_FAILURE here, but if the test runs slowly the 1s backoff
        .overrideAuthority(TestUtils.TEST_SERVER_HOST)
    File clientCertChainFile = TestUtils.loadCert("client.pem");
  }
import java.security.Security;
      assertEquals(

  @Test
      client.unaryRpc(SimpleRequest.getDefaultInstance());
    // Override authority on the client to trigger a hostname verification failure
        .overrideAuthority("i.am.a.bad.hostname")
      // The root of the failure should be a CertificateException, but it is wrapped by a varying
    // attempt). Even so, CONNECTING is a strong indicator that the handshake failed; otherwise we'd
    X509Certificate[] clientTrustedCaCerts = {
   */
    X509Certificate[] serverTrustedCaCerts = {

public class TlsTest {
import org.junit.After;
  private Server server;
 *
import java.security.Provider;
    sslContextBuilder.trustManager(serverTrustedCaCerts)
 * Unless required by applicable law or agreed to in writing, software
    SimpleServiceGrpc.SimpleServiceBlockingStub client = SimpleServiceGrpc.newBlockingStub(channel);
      channel.shutdown();
 * limitations under the License.
      {TlsImpl.TCNATIVE}, {TlsImpl.JDK}, {TlsImpl.CONSCRYPT},
  /**
        .addService(new SimpleServiceImpl())

      respOb.onCompleted();
        .addService(new SimpleServiceImpl())
          // Before Java 9
    channel = clientChannel(server.getPort(), clientContextBuilder
          } catch (IllegalArgumentException ex) {
  public void setUp() throws NoSuchAlgorithmException {
        .build()

    try {
    }
  }
          // Java 9+
        .build()

        .negotiationType(NegotiationType.TLS)
/**
 *
      respOb.onNext(SimpleResponse.getDefaultInstance());
  private static class SimpleServiceImpl extends SimpleServiceGrpc.SimpleServiceImplBase {

    if (server != null) {

    channel = clientChannel(server.getPort(), clientContextBuilder
  public void clientRejectsUntrustedServerCert() throws Exception {
import org.junit.Assume;

import io.netty.handler.ssl.SslProvider;
    try {
    // Check that the TLS handshake fails.
    // may be exceeded by the time the failure happens (since it counts from the start of the
        .build());
    X509Certificate[] clientTrustedCaCerts = {
        Assume.assumeNotNull(jdkProvider);
    File serverCertFile = TestUtils.loadCert("server1.pem");
        .start();
        .build());
    };
      // javax.net.ssl.SSLHandshakeException or a java.nio.channels.ClosedChannelException.
  public void noClientAuthFailure() throws Exception {
import javax.net.ssl.SSLHandshakeException;
  @Test
    server = serverBuilder(0, serverCertFile, serverPrivateKeyFile, serverTrustedCaCerts)


import java.io.File;
  }
    } else {
      assertThat(e.getCause()).isInstanceOf(SSLHandshakeException.class);

    public void unaryRpc(SimpleRequest req, StreamObserver<SimpleResponse> respOb) {
      GrpcSslContexts.configure(clientContextBuilder, jdkProvider);
        .addService(new SimpleServiceImpl())
import com.google.common.util.concurrent.MoreExecutors;
    X509Certificate[] serverTrustedCaCerts = {
