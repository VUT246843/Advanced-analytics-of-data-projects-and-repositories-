    public void unaryRpc(SimpleRequest request, StreamObserver<SimpleResponse> observer) {
    SSLSessionContext sslSessionContext = sslServerContext.sessionContext();
    } finally {
@RunWith(JUnit4.class)
  }
import io.grpc.ManagedChannel;
  }
    InputStream rootCert = classLoader.getResourceAsStream("root_cert.pem");
import org.junit.Test;
    int s2aPort = s2aServer.getPort();
    assertThat(doUnaryRpc(channel)).isTrue();
 *     http://www.apache.org/licenses/LICENSE-2.0
  private static SslContext buildSslContext() throws SSLException {
    assertThat(stub.isClosed()).isTrue();
  public static boolean doUnaryRpc(ManagedChannel channel) throws InterruptedException {
  }
  public void clientCommunicateUsingS2ACredentialsSucceeds_verifyStreamToS2AClosed()
          .setLocalSpiffeId("test-spiffe-id")
    ObjectPool<Channel> s2aChannelPool =
    if (!(sslSessionContext instanceof OpenSslSessionContext)) {
  private Server s2aServer;
    ServerCredentials s2aCreds =

            .setLocalSpiffeId("test-spiffe-id").setStub(stub).build();
    InputStream s2aCert = classLoader.getResourceAsStream("server_cert.pem");
        return true;
    logger.info("S2A service listening on localhost:" + s2aPort);
    InputStream s2aKey = classLoader.getResourceAsStream("server_key.pem");
    new Thread(rpc).start();
    InputStream privateKey = classLoader.getResourceAsStream("leaf_key_ec.pem");
            "Received unexpected message from the Simple Service: " + resp.getResponseMessage());
    InputStream trustBundle = classLoader.getResourceAsStream("root_cert.pem");
    ChannelCredentials credentials =
import io.grpc.internal.SharedResourcePool;
    mtlsS2AServer.shutdown();
 *
        S2AChannelCredentials.newBuilder(mtlsS2AAddress, s2aChannelCredentials)
public final class IntegrationTest {
  public void clientCommunicateUsingS2ACredentials_s2AdelayStart_succeeds() throws Exception {
    Thread.sleep(2000);
        GrpcSslContexts.configure(sslServerContextBuilder, SslProvider.OPENSSL)
import io.grpc.s2a.internal.handshaker.S2AStub;
  private Server s2aDelayServer;
    ManagedChannel channel = Grpc.newChannelBuilder(serverAddress, credentials).build();
    return sslServerContext;
  }
          .build();

        InsecureChannelCredentials.create()).build();
 * you may not use this file except in compliance with the License.
import io.grpc.ServerBuilder;
    server.shutdown();
    assertThat(doUnaryRpc(channel)).isTrue();
    }
import io.grpc.TlsServerCredentials;
    s2aServer.awaitTermination(10, SECONDS);
    int mtlsS2APort = mtlsS2AServer.getPort();
    ManagedChannel channel = Grpc.newChannelBuilder(serverAddress, credentials).build();
        logger.info(
    ClassLoader classLoader = IntegrationTest.class.getClassLoader();
 * Licensed under the Apache License, Version 2.0 (the "License");
    s2aDelayServer.shutdown();
    openSslSessionContext.setTicketKeys();
        TlsServerCredentials.newBuilder()
    s2aChannelPool.returnObject(ch);
    s2aDelayServer.start();
import io.grpc.InsecureChannelCredentials;
            .start();
import io.grpc.Grpc;
 * distributed under the License is distributed on an "AS IS" BASIS,
 *

    s2aDelayServer = ServerBuilder.forPort(s2aDelayPort).addService(new FakeS2AServer()).build();
package io.grpc.s2a;
import io.grpc.benchmarks.Utils;
  public static class SimpleServiceImpl extends SimpleServiceGrpc.SimpleServiceImplBase {
import io.netty.handler.ssl.SslContext;
            .protocols("TLSv1.3", "TLSv1.2")
  @Test
import org.junit.runners.JUnit4;
              InsecureChannelCredentials.create()));
  @After
import io.grpc.Server;
import io.grpc.s2a.internal.handshaker.FakeS2AServer;
import org.junit.Before;

    // handle the generation of the resumption master secret.
    s2aDelayServer.awaitTermination(10, SECONDS);
import java.util.concurrent.FutureTask;
  }
    ChannelCredentials credentials = S2AChannelCredentials.newBuilder(s2aDelayAddress,

    InputStream rootCert = classLoader.getResourceAsStream("root_cert_ec.pem");

    try {
            "We received this message from the Simple Service: " + resp.getResponseMessage());
    assertThat(rpc.get()).isTrue();
                      .setResponseMessage("Hello, " + request.getRequestMessage() + "!")
    serverAddress = "localhost:" + serverPort;
import io.grpc.testing.protobuf.SimpleResponse;
  private String s2aDelayAddress;

import javax.net.ssl.SSLSessionContext;
 * You may obtain a copy of the License at
import io.netty.handler.ssl.SslContextBuilder;
import io.grpc.internal.ObjectPool;
 * Copyright 2024 The gRPC Authors
    server =


      channel.shutdown();

      if (!resp.getResponseMessage().equals("Hello, S2A team!")) {
    @Override
  private Server mtlsS2AServer;
  @Test
import javax.net.ssl.SSLException;
  @Test
            .build();
 * limitations under the License.
import org.junit.runner.RunWith;
            .sslContext(buildSslContext())
            .keyManager(s2aCert, s2aKey)


import static java.util.concurrent.TimeUnit.SECONDS;
    // Calling {@code setTicketKeys} without specifying any keys means that the SSL libraries will

  }
  public void setUp() throws Exception {

    // Enable TLS resumption. This requires using the OpenSSL provider, since the JDK provider does
    ClassLoader classLoader = IntegrationTest.class.getClassLoader();
          SslContextBuilder.forServer(certChain, privateKey);
  }
    // not allow a server to send session tickets.
    mtlsS2AServer.start();
    s2aDelayAddress = "localhost:" + s2aDelayPort;
  private String s2aAddress;
import io.grpc.netty.NettyServerBuilder;

 * Unless required by applicable law or agreed to in writing, software

  private String mtlsS2AAddress;
    ChannelCredentials credentials = S2AChannelCredentials.newBuilder(s2aAddress,
      throw new SSLException("sslSessionContext does not use OpenSSL.");
  public void clientCommunicateUsingMtlsToS2ACredentials_succeeds() throws Exception {
      SimpleResponse resp = stub.unaryRpc(SimpleRequest.newBuilder()
  @Test

    mtlsS2AServer = NettyServerBuilder.forPort(0, s2aCreds).addService(new FakeS2AServer()).build();
        InsecureChannelCredentials.create()).build();

 */
import java.io.InputStream;
    InputStream privateKey = classLoader.getResourceAsStream("client_key.pem");
import org.junit.After;
  @Before
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.testing.protobuf.SimpleRequest;
import io.grpc.s2a.S2AChannelCredentials;
          SharedResourcePool.forResource(

                                                       .build());
import io.grpc.Channel;
            .trustManager(rootCert)

import com.google.s2a.proto.v2.S2AServiceGrpc;
    ChannelCredentials credentials =
    }
            .addService(new SimpleServiceImpl())
    server.awaitTermination(10, SECONDS);
  private Server server;
    OpenSslSessionContext openSslSessionContext = (OpenSslSessionContext) sslSessionContext;
import io.netty.handler.ssl.ClientAuth;
  }
      }
    ChannelCredentials s2aChannelCredentials =
            .clientAuth(ClientAuth.REQUIRE)
    ManagedChannel channel = Grpc.newChannelBuilder(serverAddress, credentials).build();
    s2aServer.shutdown();
      observer.onCompleted();
    int serverPort = server.getPort();
import io.netty.handler.ssl.SslProvider;
    assertThat(doUnaryRpc(channel)).isTrue();
import io.netty.handler.ssl.OpenSslSessionContext;
import io.grpc.TlsChannelCredentials;
import io.grpc.ChannelCredentials;
        NettyServerBuilder.forPort(0)

    s2aServer = ServerBuilder.forPort(0).addService(new FakeS2AServer()).build().start();
  private String serverAddress;

    assertThat(doUnaryRpc(channel)).isTrue();
            .build()
          .build();
            .setLocalSpiffeId("test-spiffe-id").build();
import java.util.logging.Logger;
import io.grpc.ServerCredentials;
}
        System.out.println(
  @Test
 *
    ClassLoader classLoader = IntegrationTest.class.getClassLoader();
        S2AChannelCredentials.newBuilder(s2aAddress, InsecureChannelCredentials.create())
    mtlsS2AServer.awaitTermination(10, SECONDS);

    s2aAddress = "localhost:" + s2aPort;
      SimpleServiceGrpc.SimpleServiceBlockingStub stub =
    InputStream certChain = classLoader.getResourceAsStream("cert_chain_ec.pem");
import static com.google.common.truth.Truth.assertThat;
    logger.info("mTLS S2A service listening on localhost:" + mtlsS2APort);
      channel.awaitTermination(1, SECONDS);
import io.grpc.netty.GrpcSslContexts;
          SimpleResponse.newBuilder()
    mtlsS2AAddress = "localhost:" + mtlsS2APort;
    FutureTask<Boolean> rpc = new FutureTask<>(() -> doUnaryRpc(channel));
    Channel ch = s2aChannelPool.getObject();
import io.grpc.s2a.internal.channel.S2AHandshakerServiceChannel;
    ManagedChannel channel = Grpc.newChannelBuilder(serverAddress, credentials).build();
  }

    int s2aDelayPort = Utils.pickUnusedPort();
  private static final Logger logger = Logger.getLogger(FakeS2AServer.class.getName());
 * See the License for the specific language governing permissions and
                      .build());
              S2AHandshakerServiceChannel.getChannelResource(s2aAddress,
            .trustManager(rootCert)
          SimpleServiceGrpc.newBlockingStub(channel);
        TlsChannelCredentials.newBuilder()
import io.grpc.stub.StreamObserver;
  }
    ChannelCredentials credentials =
import io.grpc.testing.protobuf.SimpleServiceGrpc;
    logger.info("Simple Service listening on localhost:" + serverPort);
          .trustManager(trustBundle)
      } else {
  public void clientCommunicateUsingS2ACredentialsNoLocalIdentity_succeeds() throws Exception {
    SslContext sslServerContext =
            .build();
    SslContextBuilder sslServerContextBuilder =
          .keyManager(certChain, privateKey)
        S2AChannelCredentials.newBuilder(s2aAddress, InsecureChannelCredentials.create())
                                                       .setRequestMessage("S2A team")
      observer.onNext(
            .clientAuth(TlsServerCredentials.ClientAuth.REQUIRE)
    InputStream certChain = classLoader.getResourceAsStream("client_cert.pem");
  public void clientCommunicateUsingS2ACredentials_succeeds() throws Exception {
    }
      throws Exception {

/*
    ManagedChannel channel = Grpc.newChannelBuilder(serverAddress, credentials).build();
    S2AStub stub = S2AStub.newInstance(S2AServiceGrpc.newStub(ch));
  public void tearDown() throws Exception {
        throw new RuntimeException();
