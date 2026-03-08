
 */
        () -> builder.overrideAuthority("[invalidauthority"));
    socket.close();
          public ChannelCredentials withoutBearerTokens() {
    assertThat(result.factory).isNull();

        (SSLServerSocket) serverContext.getServerSocketFactory().createServerSocket(0);
        clientTransportFactory.getScheduledExecutorService());
    OkHttpChannelBuilder builder = OkHttpChannelBuilder.forAddress("good", 1234)
    try (InputStream ca = TlsTesting.loadCert("ca.pem")) {

import io.grpc.ChannelLogger;
        .keyManager(keyManagers)
    sslContext.init(null, null, null);
import static org.junit.Assert.assertNull;
    assertThat(result.factory).isNull();
            @Override

    assertEquals(overrideAuthority, channel.authority());
        OkHttpChannelBuilder.forTarget("foo").socketFactory(socketFactory);
    assertSame(scheduledExecutorService, clientTransportFactory.getScheduledExecutorService());
      creds = TlsChannelCredentials.newBuilder()
  }
    ChannelCredentials creds;
  public void allowUsingTlsConnectionSpec() {
  public void sslSocketFactoryFrom_okHttp() throws Exception {
import io.grpc.TlsChannelCredentials;
  public void disableCheckAuthorityAllowsInvalidAuthority() {
import io.grpc.CallCredentials;
          new ChannelCredentials() {
    OkHttpChannelBuilder.SslSocketFactoryResult result =

    try (InputStream server1Chain = TlsTesting.loadCert("server1.pem");
  public void enableCheckAuthorityFailOverrideInvalidAuthority() {
    OkHttpChannelBuilder.SslSocketFactoryResult result = OkHttpChannelBuilder.sslSocketFactoryFrom(
    OkHttpChannelBuilder.forAddress("host", 1234).connectionSpec(ConnectionSpec.MODERN_TLS);
import static org.junit.Assert.assertSame;
        (SSLSocket) result.factory.createSocket("localhost", serverListenSocket.getLocalPort());
    socket.close();
                new ClientTransportFactory.ClientTransportOptions(),
            transportFactory.newClientTransport(

  public void authorityIsReadable() {
  public void sslSocketFactoryFrom_tls_mtls() throws Exception {
    assertThat(e.getMessage()).isEqualTo("Invalid host or port: invalid_authority 1234");
    ClientTransportFactory transportFactory = builder.buildTransportFactory();
 * distributed under the License is distributed on an "AS IS" BASIS,
              throw new UnsupportedOperationException();
  }
  public void scheduledExecutorService_custom() {

  @Test
          OkHttpChannelBuilder.createKeyManager(server1Chain, server1Key),
            transportFactory.newClientTransport(
  private static final class FakeChannelLogger extends ChannelLogger {
  }
        .keyManager(
import java.net.InetSocketAddress;
    TrustManager[] trustManagers;
  }
 * limitations under the License.
          TlsChannelCredentials.create(),
          serverSocket.setException(t);
    assertSame(SocketFactory.getDefault(), transport.getSocketFactory());

        new FakeClock().getScheduledExecutorService();
          .keyManager(server1Chain, server1Key)
    OkHttpClientTransport transport =
        (OkHttpClientTransport)
  @Test
import java.net.Socket;
    serverListenSocket.setNeedClientAuth(true);
          TlsChannelCredentials.create()));
 *
  }
  }
          serverListenSocket.close();
  @Test
          socket.getSession(); // Force handshake
  public void overrideAuthorityIsReadableForAddress() {
    try (InputStream ca = TlsTesting.loadCert("ca.pem")) {
          public Socket createSocket(String s, int i, InetAddress inetAddress, int i1) {
        OkHttpChannelBuilder.sslSocketFactoryFrom(CompositeChannelCredentials.create(

  public void sslSocketFactoryFrom_tls_mtls_passwordUnsupported() throws Exception {
  }
    OkHttpChannelBuilder builder = OkHttpChannelBuilder.forAddress("host", 1234).usePlaintext();
        OkHttpChannelBuilder.sslSocketFactoryFrom(ChoiceChannelCredentials.create(
    }).start();
                new ClientTransportFactory.ClientTransportOptions(),
        .build();
    }
import org.junit.runners.JUnit4;

  public void scheduledExecutorService_default() {
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
        .trustManager(ca)
    assertThat(result).isNotNull();
  @Test
          new ChannelCredentials() {

    @Override
        mock(ChannelCredentials.class));
  public void failForUsingClearTextSpecDirectly() {
  @Test
        .disableCheckAuthority();
    final SSLServerSocket serverListenSocket =
          public Socket createSocket(InetAddress inetAddress, int i) {
              throw new UnsupportedOperationException();
          public Socket createSocket(String s, int i) {


        OkHttpChannelBuilder.sslSocketFactoryFrom(creds);

    OkHttpChannelBuilder builder = OkHttpChannelBuilder.forAddress("host", 1234);
    assertThat(result.callCredentials).isNull();
    OkHttpChannelBuilder.SslSocketFactoryResult result =
  @Test
    assertThat(result.error).isNull();
        } catch (Throwable t) {
          .build();
          }));
    OkHttpChannelBuilder builder = OkHttpChannelBuilder.forAddress("host", 1234);
    assertThat(result.error).contains("FAKE");
import io.grpc.testing.GrpcCleanupRule;
    final SettableFuture<SSLSocket> serverSocket = SettableFuture.create();
        () -> builder.connectionSpec(ConnectionSpec.CLEARTEXT));
import javax.net.ssl.SSLSocket;
import javax.security.auth.x500.X500Principal;
import io.grpc.ManagedChannel;
    SSLContext sslContext = SSLContext.getInstance("TLS");
    SocketFactory socketFactory =
import javax.net.ssl.KeyManager;

import static org.junit.Assert.assertNotNull;

          serverSocket.set(socket);
  @Test
  }
    ClientTransportFactory transportFactory = builder.buildTransportFactory();
  @Test
    serverSocket.get().close();
  public void socketFactory_default() {

            return null;
    SSLSocket socket =
        () -> builder.overrideAuthority("[invalidauthority"));
         InputStream ca = TlsTesting.loadCert("ca.pem")) {
            }
  @Test
          InsecureChannelCredentials.create(),
 * Copyright 2015 The gRPC Authors
        OkHttpChannelBuilder.sslSocketFactoryFrom(ChoiceChannelCredentials.create(
    assertThat(result.factory).isNull();
            return null;
    OkHttpChannelBuilder builder1 = builder.scheduledExecutorService(scheduledExecutorService);
import org.junit.runner.RunWith;
import static org.junit.Assert.assertEquals;
import io.grpc.internal.CertificateUtils;

import static org.mockito.Mockito.mock;


        .trustManager(trustManagers)
        (OkHttpClientTransport)

          serverSocket.set(socket);

    serverListenSocket.setNeedClientAuth(true);
      @Override public void run() {
          socket.getSession(); // Force handshake
    }
    OkHttpChannelBuilder.SslSocketFactoryResult result =
      String overrideAuthority) {
    ClientTransportFactory transportFactory = builder.buildTransportFactory();
    try (InputStream server1Chain = TlsTesting.loadCert("server1.pem");
import javax.net.ssl.SSLContext;

  public void transportFactorySupportsOkHttpChannelCreds() {
import io.grpc.internal.GrpcUtil;

    assertThat(result.error).isNotNull();
    result = OkHttpChannelBuilder.sslSocketFactoryFrom(ChoiceChannelCredentials.create(
    SSLContext serverContext = SSLContext.getInstance("TLS");
  }
  public void sslSocketFactoryFrom_choice() {
  }
          serverSocket.set(socket);
              throw new UnsupportedOperationException();
          @Override
  public void usePlaintext_newClientTransportAllowed() {
    OkHttpChannelBuilder builder = OkHttpChannelBuilder.forAddress("good", 1234);
  }
    OkHttpChannelBuilder builder = OkHttpChannelBuilder.forTarget("original:1234");
    SSLContext serverContext = SSLContext.getInstance("TLS");
    }
        new InetSocketAddress(5678),
        }
import io.grpc.internal.FakeClock;
  }
import io.grpc.ChannelCredentials;
    assertThat(result.callCredentials).isNull();
 * Tests for {@link OkHttpChannelBuilder}.

      }
    result = transportFactory.swapChannelCredentials(
  }
import javax.net.SocketFactory;
  public void socketFactory_custom() {
  public void usePlaintextDefaultPort() {
 */
import org.junit.Test;
  public void overrideAuthorityIsReadableForTarget() {
  }
        SslSocketFactoryChannelCredentials.create(sslSocketFactory));
  }
  @Test
          }
      serverContext.init(

  @Test
          OkHttpChannelBuilder.createKeyManager(server1Chain, server1Key), null, null);
import javax.net.ssl.TrustManager;
    assertThat(result.error).isNull();
  @Test
          serverListenSocket.close();
    clientTransportFactory.close();
    new Thread(new Runnable() {
  public void sslSocketFactoryFrom_tls() {
import io.grpc.testing.TlsTesting;

  public void sslSocketFactoryFrom_composite() {
  public void sslSocketFactoryFrom_unsupportedTls() {
            }
         InputStream ca = TlsTesting.loadCert("ca.pem")) {
          }
import io.grpc.internal.SharedResourceHolder;
    assertEquals("original:1234", channel.authority());
        }
    assertThat(result.error).isNull();

    assertThat(result.callCredentials).isNull();
    socket.getSession(); // Force handshake
    }

        });
  public void usePlaintextCreatesNullSocketFactory() {
    final SettableFuture<SSLSocket> serverSocket = SettableFuture.create();
    ChannelCredentials creds = TlsChannelCredentials.newBuilder()
          public Socket createSocket(
      }
  public void sslSocketFactoryFrom_tls_mtls_keyFile() throws Exception {


  }
    assertSame(builder, builder1);
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
  @Rule public final GrpcCleanupRule grpcCleanupRule = new GrpcCleanupRule();
import static com.google.common.truth.Truth.assertThat;
    }
    transportFactory.close();
      }
  @Test
 * See the License for the specific language governing permissions and
          new ChannelCredentials() {
    }
  }
import static io.grpc.internal.GrpcUtil.TIMER_SERVICE;
            public ChannelCredentials withoutBearerTokens() {
import javax.net.ssl.SSLSocketFactory;
        (SSLSocket) result.factory.createSocket("localhost", serverListenSocket.getLocalPort());
import javax.net.ssl.SSLServerSocket;
    ClientTransportFactory clientTransportFactory = builder1.buildTransportFactory();
    assertSame(socketFactory, transport.getSocketFactory());
      serverContext.init(
  public void failInvalidAuthority() {


}
    OkHttpChannelBuilder.SslSocketFactoryResult result =
 * You may obtain a copy of the License at
          SSLSocket socket = (SSLSocket) serverListenSocket.accept();
          SSLSocket socket = (SSLSocket) serverListenSocket.accept();
public class OkHttpChannelBuilderTest {
    OkHttpChannelBuilder builder = OkHttpChannelBuilder.forAddress("original", 1234);
import com.squareup.okhttp.ConnectionSpec;
          TlsChannelCredentials.create(), callCredentials));

          },
        } catch (Throwable t) {
import io.grpc.CompositeChannelCredentials;
        OkHttpChannelBuilder.sslSocketFactoryFrom(creds);
          },
            TlsTesting.loadCert("server1.pem"), TlsTesting.loadCert("server1.key"), "password")
    assertNotNull(builder.createSslSocketFactory());
  @Test
    assertThat(result.error).isNull();

    final SettableFuture<SSLSocket> serverSocket = SettableFuture.create();
    OkHttpChannelBuilder builder = OkHttpChannelBuilder.forTarget("foo");
 *

        .disableCheckAuthority()
        .enableCheckAuthority();
          SSLSocket socket = (SSLSocket) serverListenSocket.accept();
  @Test
    assertThat(e).hasMessageThat().isEqualTo("Invalid authority: [invalidauthority");
import java.util.concurrent.ScheduledExecutorService;
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.ChoiceChannelCredentials;
          @Override
    assertThat(result.factory).isNotNull();
                new FakeChannelLogger());
        }
  }
        (SSLServerSocket) serverContext.getServerSocketFactory().createServerSocket(0);

          }
    socket.getSession(); // Force handshake
          serverSocket.setException(t);
                new FakeChannelLogger());
  @Test
         InputStream server1Key = TlsTesting.loadCert("server1.key")) {
    OkHttpChannelBuilder.SslSocketFactoryResult result =
  @Test
            return null;
              InetAddress inetAddress, int i, InetAddress inetAddress1, int i1) {
import io.grpc.InsecureChannelCredentials;
      keyManagers = OkHttpChannelBuilder.createKeyManager(server1Chain, server1Key);
    OkHttpChannelBuilder builder = OkHttpChannelBuilder.forTarget("foo");
    assertThat(e).hasMessageThat().isEqualTo("plaintext ConnectionSpec is not accepted");
    builder.usePlaintext();
    builder.overrideAuthority(overrideAuthority);
import org.junit.Rule;
        SharedResourceHolder.get(TIMER_SERVICE),

          socket.getSession(); // Force handshake
    overrideAuthorityIsReadableHelper(builder, "override:5678");
    SharedResourceHolder.release(
        new ClientTransportFactory.ClientTransportOptions(), new FakeChannelLogger());
/*
            @Override
          }
            return null;
         InputStream server1Key = TlsTesting.loadCert("server1.key");
      trustManagers = CertificateUtils.createTrustManager(ca);
    OkHttpChannelBuilder.SslSocketFactoryResult result =
    assertThat(result.error).isNotNull();
    SwapChannelCredentialsResult result = transportFactory.swapChannelCredentials(

    socket.getSession(); // Force handshake
    assertEquals(GrpcUtil.DEFAULT_PORT_PLAINTEXT, builder.getDefaultPort());
    assertThat(result.callCredentials).isSameInstanceAs(callCredentials);
            }
    assertThat(((X500Principal) serverSocket.get().getSession().getPeerPrincipal()).getName())
    @Override

    assertThat(result.factory).isNull();
    serverSocket.get().close();
  @Test
  }
    assertThat(result.callCredentials).isNull();
import static org.junit.Assert.assertThrows;
  }

import com.google.common.util.concurrent.SettableFuture;
    serverContext.init(keyManagers, trustManagers, null);
  }
    final SSLServerSocket serverListenSocket =
    OkHttpChannelBuilder builder = OkHttpChannelBuilder.forTarget("foo");
  @Test
    public void log(ChannelLogLevel level, String message) {
  @Test
  public void sslSocketFactoryFrom_tls_customRoots() throws Exception {
/**
    assertThat(result.factory).isNull();
    builder.buildTransportFactory().newClientTransport(
        .isEqualTo("CN=*.test.google.com,O=Example\\, Co.,L=Chicago,ST=Illinois,C=US");

  @Test
    assertThat(((X500Principal) serverSocket.get().getSession().getPeerPrincipal()).getName())
    assertThat(result.factory).isNull();
    }
        TlsChannelCredentials.newBuilder().requireFakeFeature().build());
    ScheduledExecutorService scheduledExecutorService =
                new InetSocketAddress(5678),
    result = OkHttpChannelBuilder.sslSocketFactoryFrom(CompositeChannelCredentials.create(
    assertThat(result.factory).isNotNull();
    assertThat(result.factory).isSameInstanceAs(sslSocketFactory);

        try {
    clientTransportFactory.close();
    final SSLServerSocket serverListenSocket =
    CallCredentials callCredentials = mock(CallCredentials.class);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertThat(result.error).isNull();
import io.grpc.internal.ClientTransportFactory;
          @Override
    new Thread(new Runnable() {
    SSLSocket socket =
          @Override
    public void log(ChannelLogLevel level, String messageFormat, Object... args) {
  @Test
  @Test
    try (InputStream server1Chain = TlsTesting.loadCert("server1.pem");
         InputStream server1Key = TlsTesting.loadCert("server1.key")) {
          InsecureChannelCredentials.create()));
import java.net.InetAddress;
    }).start();

    OkHttpChannelBuilder.SslSocketFactoryResult result = OkHttpChannelBuilder.sslSocketFactoryFrom(



    assertThat(result.callCredentials).isNull();
    serverSocket.get().close();
    KeyManager[] keyManagers;
  @Test
  @Test
          InsecureChannelCredentials.create(), callCredentials));
    assertThat(result.error).contains("unsupported");
         InputStream server1Key = TlsTesting.loadCert("server1.key");
  @Test
    assertThat(result.factory).isNull();
  }
    OkHttpChannelBuilder builder = OkHttpChannelBuilder.forAddress("original", 1234);
package io.grpc.okhttp;

    assertThat(result.callCredentials).isNull();
    overrideAuthorityIsReadableHelper(builder, "override:5678");

    OkHttpChannelBuilder.SslSocketFactoryResult result =


    ClientTransportFactory clientTransportFactory = builder.buildTransportFactory();
            @Override
 *     http://www.apache.org/licenses/LICENSE-2.0
  private void overrideAuthorityIsReadableHelper(OkHttpChannelBuilder builder,
        .build();
  }
@RunWith(JUnit4.class)
import java.io.InputStream;
    ManagedChannel channel = grpcCleanupRule.register(builder.build());
  public void failOverrideInvalidAuthority() {

        OkHttpChannelBuilder.sslSocketFactoryFrom(creds);
          CertificateUtils.createTrustManager(ca),

        TIMER_SERVICE, clientTransportFactory.getScheduledExecutorService());

    ManagedChannel channel = grpcCleanupRule.register(builder.build());
 *
            public ChannelCredentials withoutBearerTokens() {

  public void sslSocketFactoryFrom_insecure() {
    try (InputStream server1Chain = TlsTesting.loadCert("server1.pem");
            throw new UnsupportedOperationException();
        .build();

  }
  }
  @Test
    SSLSocketFactory sslSocketFactory = sslContext.getSocketFactory();
    assertThat(result.callCredentials).isNull();
    assertThat(result.factory).isNotNull();
    OkHttpChannelBuilder builder = OkHttpChannelBuilder.forAddress("host", 1234).usePlaintext();
 * Licensed under the Apache License, Version 2.0 (the "License");
    ChannelCredentials creds;
          .trustManager(ca)
    builder.overrideAuthority("[invalidauthority").usePlaintext().buildTransportFactory();
import io.grpc.internal.ClientTransportFactory.SwapChannelCredentialsResult;
    ChannelCredentials creds = TlsChannelCredentials.newBuilder()
          }
          null);
    SSLSocket socket =
        OkHttpChannelBuilder.sslSocketFactoryFrom(TlsChannelCredentials.create());
    assertNull(builder.createSslSocketFactory());

 * you may not use this file except in compliance with the License.
    OkHttpClientTransport transport =
    assertThat(result.callCredentials).isSameInstanceAs(callCredentials);
    transportFactory.close();
        try {

    OkHttpChannelBuilder builder = OkHttpChannelBuilder.forTarget("foo");
    assertThat(e).hasMessageThat().isEqualTo("Invalid authority: [invalidauthority");
    new Thread(new Runnable() {
        OkHttpChannelBuilder.sslSocketFactoryFrom(creds);
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
        OkHttpChannelBuilder.sslSocketFactoryFrom(InsecureChannelCredentials.create());
        } catch (Throwable t) {
    OkHttpChannelBuilder builder = OkHttpChannelBuilder.forAddress("good", 1234)
    }).start();
          serverListenSocket.close();
  public void sslSocketFactoryFrom_choice_unknown() {
  }
    assertThat(result.callCredentials).isNull();
        SslSocketFactoryChannelCredentials.create(mock(SSLSocketFactory.class)));
          @Override
        OkHttpChannelBuilder.sslSocketFactoryFrom(new ChannelCredentials() {
  }
    }
  @Test
    socket.close();
  }
    assertThat(result).isNull();
      @Override public void run() {
  public void sslSocketFactoryFrom_unknown() {
                new InetSocketAddress(5678),
      @Override public void run() {

    assertThat(result.callCredentials).isNull();
          serverSocket.setException(t);
        new SocketFactory() {
            public ChannelCredentials withoutBearerTokens() {
        () -> OkHttpChannelBuilder.forAddress("invalid_authority", 1234));
  }
    OkHttpChannelBuilder builder =
    assertThat(result.error).isNull();
  }
        .isEqualTo("CN=*.test.google.com,O=Example\\, Co.,L=Chicago,ST=Illinois,C=US");
        (SSLServerSocket) serverContext.getServerSocketFactory().createServerSocket(0);
        };
    assertThat(result.error).isNull();
      creds = TlsChannelCredentials.newBuilder()
    SSLContext serverContext = SSLContext.getInstance("TLS");
  }
  @Test


    OkHttpChannelBuilder.SslSocketFactoryResult result =
    OkHttpChannelBuilder.SslSocketFactoryResult result =
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
    OkHttpChannelBuilder.SslSocketFactoryResult result =

        try {

        (SSLSocket) result.factory.createSocket("localhost", serverListenSocket.getLocalPort());
    assertSame(
