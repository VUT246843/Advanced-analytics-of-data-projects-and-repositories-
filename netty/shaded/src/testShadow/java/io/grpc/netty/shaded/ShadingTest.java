
}
        .build();
    assertThat(SimpleResponse.getDefaultInstance())
  @Test(expected = ClassNotFoundException.class)
      obs.onCompleted();
    @Override public void unaryRpc(SimpleRequest req, StreamObserver<SimpleResponse> obs) {
        .build();
import io.grpc.InsecureServerCredentials;
    }

 * you may not use this file except in compliance with the License.
    }

        .isInstanceOf(NettyServerBuilder.class);
import io.grpc.testing.protobuf.SimpleRequest;
    server = Grpc.newServerBuilderForPort(0, InsecureServerCredentials.create())
    SimpleServiceBlockingStub stub = SimpleServiceGrpc.newBlockingStub(channel);
            .trustManager(TlsTesting.loadCert("ca.pem")).build());

/*
        .build().start();
import java.util.concurrent.TimeUnit;
 * limitations under the License.
import java.util.Scanner;


 * distributed under the License is distributed on an "AS IS" BASIS,
    channel = Grpc.newChannelBuilder("localhost:" + server.getPort(), creds)
      channel.awaitTermination(1, TimeUnit.SECONDS);
      channel.shutdownNow();

import static com.google.common.truth.Truth.assertThat;
  }
 *
import io.grpc.ChannelCredentials;
import io.grpc.netty.shaded.io.grpc.netty.GrpcSslContexts;
  }
import io.grpc.netty.shaded.io.netty.handler.ssl.SslProvider;
    if (server != null) {
      server.shutdownNow();
  public void tearDown() throws Exception {
  @Test
import io.grpc.testing.protobuf.SimpleServiceGrpc;
import java.io.InputStream;
    if (channel != null) {
  public void tcnative() throws Exception {
import io.grpc.stub.StreamObserver;
import io.grpc.netty.shaded.io.grpc.netty.NettySslContextChannelCredentials;
import io.grpc.netty.shaded.io.netty.handler.ssl.SslContextBuilder;
import io.grpc.Grpc;
    InputStream inputStream = NettyChannelBuilder.class.getClassLoader()
    ServerCredentials serverCreds = TlsServerCredentials.create(
 * See the License for the specific language governing permissions and
 * Licensed under the Apache License, Version 2.0 (the "License");

import org.junit.runners.JUnit4;
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.netty.shaded.io.grpc.netty.NettyChannelBuilder;
        .addService(new SimpleServiceImpl())
        GrpcSslContexts.configure(SslContextBuilder.forClient(), SslProvider.OPENSSL)
import io.grpc.testing.protobuf.SimpleResponse;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    }
      obs.onNext(SimpleResponse.getDefaultInstance());
    assertThat(Grpc.newServerBuilderForPort(0, InsecureServerCredentials.create()))
import io.grpc.InsecureChannelCredentials;
import io.grpc.Server;
  @Test
    Class.forName("io.grpc.netty.NettyServerBuilder");
 *
        .getResourceAsStream(
        .isEqualTo(stub.unaryRpc(SimpleRequest.getDefaultInstance()));
  public void basic() throws Exception {
 * Copyright 2017 The gRPC Authors
  }
import io.grpc.netty.shaded.io.grpc.netty.NettyServerBuilder;
import java.io.IOException;
            "META-INF/native-image/io.grpc.netty.shaded.io.netty/netty-transport/"
        .isInstanceOf(NettyChannelBuilder.class);
import org.junit.Test;
import io.grpc.testing.protobuf.SimpleServiceGrpc.SimpleServiceImplBase;
        .build().start();
  @After
      server.awaitTermination(1, TimeUnit.SECONDS);
    String reflectionConfig = s.hasNext() ? s.next() : "";
public final class ShadingTest {
import io.grpc.ServerCredentials;
import org.junit.After;
          "localhost:" + server.getPort(), InsecureChannelCredentials.create())
  /** Verify that resources under META-INF/native-image reference shaded class names. */
  public void nettyResourcesUpdated() throws IOException {
    assertThat(SimpleResponse.getDefaultInstance())
import org.junit.runner.RunWith;
import java.nio.charset.StandardCharsets;
/** Unit tests for shaded gRPC Netty. */
import io.grpc.ManagedChannel;
  }
  }
        .addService(new SimpleServiceImpl())
                + "reflect-config.json");
package io.grpc.netty.shaded;
  private static class SimpleServiceImpl extends SimpleServiceImplBase {
  public void noNormalNetty() throws Exception {
import io.grpc.testing.protobuf.SimpleServiceGrpc.SimpleServiceBlockingStub;
import io.grpc.testing.TlsTesting;

 */
  @Test
 * You may obtain a copy of the License at
  }
    assertThat(reflectionConfig).contains("io.grpc.netty.shaded.io.netty");

    channel = Grpc.newChannelBuilder(
    server = Grpc.newServerBuilderForPort(0, serverCreds)


import io.grpc.TlsServerCredentials;
 *
        TlsTesting.loadCert("server1.pem"), TlsTesting.loadCert("server1.key"));
    Scanner s = new Scanner(inputStream, StandardCharsets.UTF_8.name()).useDelimiter("\\A");
        .isEqualTo(stub.unaryRpc(SimpleRequest.getDefaultInstance()));
    assertThat(Grpc.newChannelBuilder("localhost:1234", InsecureChannelCredentials.create()))
    assertThat(inputStream).isNotNull();
  public void serviceLoaderFindsNetty() throws Exception {
  private Server server;
    SimpleServiceBlockingStub stub = SimpleServiceGrpc.newBlockingStub(channel);
  @Test
        .overrideAuthority("foo.test.google.fr")
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
  /** Verify that normal Netty didn't leak into the test runtime. */
    ChannelCredentials creds = NettySslContextChannelCredentials.create(
@RunWith(JUnit4.class)
  private ManagedChannel channel;

