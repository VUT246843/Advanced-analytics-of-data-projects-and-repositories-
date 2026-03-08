      NettyChannelBuilder builder = NettyChannelBuilder
    }
 *
 * limitations under the License.
          .build();
      NettyServerBuilder builder = NettyServerBuilder.forPort(0, serverCreds)
          .keyManager(TlsTesting.loadCert("server1.pem"), TlsTesting.loadCert("server1.key"))
 *     http://www.apache.org/licenses/LICENSE-2.0
  protected ServerBuilder<?> getServerBuilder() {
package io.grpc.testing.integration;
  @Override
      InternalNettyServerBuilder.setStatsEnabled(builder, false);
import io.grpc.netty.InternalNettyServerBuilder;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Integration tests for GRPC over HTTP2 using the Netty framework.
import io.grpc.ServerCredentials;
      throw new RuntimeException(ex);
import org.junit.runners.JUnit4;
    assertX500SubjectDn("CN=testclient, O=Internet Widgits Pty Ltd, ST=Some-State, C=AU");
}
  @Test
@RunWith(JUnit4.class)
          .trustManager(TlsTesting.loadCert("ca.pem"))
import io.grpc.netty.NettyChannelBuilder;
      ChannelCredentials channelCreds = TlsChannelCredentials.newBuilder()
      // Disable the default census stats interceptor, use testing interceptor instead.
  protected NettyChannelBuilder createChannelBuilder() {
import io.grpc.testing.TlsTesting;
 */
          .forAddress("localhost", ((InetSocketAddress) getListenAddress()).getPort(), channelCreds)
    try {
      // Disable the default census stats tracer, use testing tracer instead.
          .trustManager(TlsTesting.loadCert("ca.pem"))
    try {
import java.io.IOException;
/**
 *
    }
          .flowControlWindow(AbstractInteropTest.TEST_FLOW_CONTROL_WINDOW)
          .keyManager(TlsTesting.loadCert("client.pem"), TlsTesting.loadCert("client.key"))

import io.grpc.internal.testing.TestUtils;
public class Http2NettyTest extends AbstractInteropTest {
  @Override
import io.grpc.netty.InternalNettyChannelBuilder;
 * Licensed under the Apache License, Version 2.0 (the "License");
    // Starts the server with HTTPS.
import io.grpc.TlsServerCredentials;
      return builder.intercept(createCensusStatsClientInterceptor());
 * See the License for the specific language governing permissions and
import io.grpc.netty.NettyServerBuilder;
          .flowControlWindow(AbstractInteropTest.TEST_FLOW_CONTROL_WINDOW)
    } catch (Exception ex) {

          .clientAuth(TlsServerCredentials.ClientAuth.REQUIRE)
      throw new RuntimeException(ex);
  public void tlsInfo() {
import org.junit.runner.RunWith;
 */

import java.net.InetSocketAddress;

 * you may not use this file except in compliance with the License.
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.TlsChannelCredentials;
          .maxInboundMessageSize(AbstractInteropTest.MAX_MESSAGE_SIZE);
  }
          .build();
 * Copyright 2014 The gRPC Authors
 * You may obtain a copy of the License at
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.ChannelCredentials;
import org.junit.Test;
          .maxInboundMessageSize(AbstractInteropTest.MAX_MESSAGE_SIZE);
          .overrideAuthority(TestUtils.TEST_SERVER_HOST)
      ServerCredentials serverCreds = TlsServerCredentials.newBuilder()

/*
import io.grpc.ServerBuilder;
    } catch (IOException ex) {
      InternalNettyChannelBuilder.setStatsEnabled(builder, false);

 *
      return builder.addStreamTracerFactory(createCustomCensusTracerFactory());
  }
  }
