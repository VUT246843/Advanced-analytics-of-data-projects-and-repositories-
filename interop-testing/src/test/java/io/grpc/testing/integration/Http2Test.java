    } catch (Exception ex) {
      {Transport.NETTY, Transport.NETTY},
    if (serverType == Transport.NETTY) {
  public void localAddr() throws Exception {
      throw new RuntimeException(ex);
          .forAddress("localhost", port, channelCreds)
      // Disable the default census stats interceptor, use testing interceptor instead.
import static org.junit.Assert.assertNotEquals;
  /** Parameterized test cases. */
  public Http2Test(Transport clientType, Transport serverType) {
      OkHttpChannelBuilder okHttpBuilder = OkHttpChannelBuilder
import io.grpc.ChannelCredentials;
      channelCreds = TlsChannelCredentials.newBuilder()
  @Parameters(name = "client={0},server={1}")
        .maxInboundMessageSize(AbstractInteropTest.MAX_MESSAGE_SIZE)
    });
import io.grpc.netty.InternalNettyServerBuilder;

 */
 * Licensed under the Apache License, Version 2.0 (the "License");
 * limitations under the License.
    ChannelCredentials channelCreds;
      // Disable the default census stats tracer, use testing tracer instead.
  @Test
  protected ManagedChannelBuilder<?> createChannelBuilder() {
import io.grpc.testing.TlsTesting;
    // It should not be the same as the server
 *
    this.clientType = clientType;
 *     http://www.apache.org/licenses/LICENSE-2.0
import java.util.Arrays;
    } else {


import org.junit.runner.RunWith;
    int port = ((InetSocketAddress) getListenAddress()).getPort();
          .trustManager(TlsTesting.loadCert("ca.pem"))
    // call uncommon methods on our custom headers implementation.
      InternalOkHttpChannelBuilder.setStatsEnabled(okHttpBuilder, false);
import io.grpc.internal.testing.TestUtils;
import org.junit.runners.Parameterized.Parameters;
import io.grpc.okhttp.OkHttpServerBuilder;
import io.grpc.okhttp.OkHttpChannelBuilder;
    }
    blockingStub
  @Test
  public void contentLengthPermitted() throws Exception {
      {Transport.OKHTTP, Transport.OKHTTP},
        .addStreamTracerFactory(createCustomCensusTracerFactory());
    InetSocketAddress isa = (InetSocketAddress) obtainRemoteClientAddr();
          .flowControlWindow(AbstractInteropTest.TEST_FLOW_CONTROL_WINDOW);
      builder = nettyBuilder;

@RunWith(Parameterized.class)
      throw new RuntimeException(ex);
    Metadata contentLength = new Metadata();
      builder = okHttpBuilder;
import static org.junit.Assert.assertTrue;
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.TlsChannelCredentials;
import java.net.InetSocketAddress;
    this.serverType = serverType;
      InternalNettyServerBuilder.setStatsEnabled(nettyBuilder, false);
    try {
    } else {
import io.grpc.stub.MetadataUtils;
/**
  }
import io.grpc.netty.NettyServerBuilder;
import io.grpc.TlsServerCredentials;
  }
    return builder
    if (clientType == Transport.NETTY) {
      builder = nettyBuilder;
import io.grpc.Metadata;
/*
import org.junit.runners.Parameterized;
      InternalNettyChannelBuilder.setStatsEnabled(nettyBuilder, false);
      serverCreds = TlsServerCredentials.create(
      OkHttpServerBuilder okHttpBuilder = OkHttpServerBuilder.forPort(0, serverCreds)
 * distributed under the License is distributed on an "AS IS" BASIS,
  private final Transport clientType;
      NettyServerBuilder nettyBuilder = NettyServerBuilder.forPort(0, serverCreds)
    assertTrue(isa.getAddress().isLoopbackAddress());


import org.junit.Test;
import static org.junit.Assert.assertEquals;
          .flowControlWindow(AbstractInteropTest.TEST_FLOW_CONTROL_WINDOW);
    assertNotEquals(((InetSocketAddress) getListenAddress()).getPort(), isa.getPort());
  }
    ManagedChannelBuilder<?> builder;
 * You may obtain a copy of the License at
    try {
  }
      NettyChannelBuilder nettyBuilder = NettyChannelBuilder
 *
  public void remoteAddr() {
    return Arrays.asList(new Object[][] {
  @Override
 * Integration tests for GRPC over the various HTTP2 transports.
  }
        .withInterceptors(MetadataUtils.newAttachHeadersInterceptor(contentLength))
import io.grpc.okhttp.InternalOkHttpServerBuilder;
        .intercept(createCensusStatsClientInterceptor());
package io.grpc.testing.integration;
import io.grpc.ServerCredentials;
    return builder
    } catch (IOException ex) {

          .forAddress("localhost", port, channelCreds)
      // Disable the default census stats tracer, use testing tracer instead.
      {Transport.NETTY, Transport.OKHTTP},
      // Disable the default census stats interceptor, use testing interceptor instead.
  private final Transport serverType;
import io.grpc.okhttp.InternalOkHttpChannelBuilder;
 * Copyright 2022 The gRPC Authors
  enum Transport {
 * See the License for the specific language governing permissions and
          .build();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    ServerBuilder<?> builder;
        .overrideAuthority(TestUtils.TEST_SERVER_HOST)
    assertEquals(((InetSocketAddress) getListenAddress()).getPort(), isa.getPort());

    NETTY, OKHTTP;
  @Test
      {Transport.OKHTTP, Transport.NETTY},
  @Override
    contentLength.put(Metadata.Key.of("content-length", Metadata.ASCII_STRING_MARSHALLER), "5");
import io.grpc.ServerBuilder;
  }
    // code starting in Netty 4.1.60.Final has special-cased handling of Content-Length, and may
 */
  public static Iterable<Object[]> data() {
  }
import io.grpc.netty.NettyChannelBuilder;
          TlsTesting.loadCert("server1.pem"), TlsTesting.loadCert("server1.key"));
    // Starts the server with HTTPS.
    }
    }
          .flowControlWindow(AbstractInteropTest.TEST_FLOW_CONTROL_WINDOW);

    assertTrue(isa.getAddress().isLoopbackAddress());
        .maxInboundMessageSize(AbstractInteropTest.MAX_MESSAGE_SIZE)
    // Some third-party gRPC implementations (e.g., ServiceTalk) include Content-Length. The HTTP/2
  }
public class Http2Test extends AbstractInteropTest {
 *
import io.grpc.ManagedChannelBuilder;
    InetSocketAddress isa = (InetSocketAddress) obtainLocalServerAddr();
          .flowControlWindow(AbstractInteropTest.TEST_FLOW_CONTROL_WINDOW);
    // https://github.com/grpc/grpc-java/issues/7953
        .emptyCall(EMPTY);
}
    ServerCredentials serverCreds;

  protected ServerBuilder<?> getServerBuilder() {
import java.io.IOException;
 * you may not use this file except in compliance with the License.

      builder = okHttpBuilder;
import io.grpc.netty.InternalNettyChannelBuilder;

      InternalOkHttpServerBuilder.setStatsEnabled(okHttpBuilder, false);
    }
