package io.grpc.servlet;
    HttpClient httpClient = new HttpClient();
      assertThat(response.getContentAsString()).contains("GET method not supported");
 * limitations under the License.
 * Licensed under the Apache License, Version 2.0 (the "License");

            .setPayload(Payload.newBuilder().setBody(ByteString.copyFromUtf8("hello foo")))

import org.junit.Before;
 *
    Channel channel = cleanupRule.register(
 * you may not use this file except in compliance with the License.
import io.grpc.testing.integration.Messages.SimpleRequest;

import org.eclipse.jetty.http2.parser.RateControl;



 *

      server.start();
    context.addServlet(new ServletHolder(grpcServlet), "/*");
import static com.google.common.truth.Truth.assertThat;
 * Unless required by applicable law or agreed to in writing, software
import org.eclipse.jetty.servlet.ServletHolder;

    }
import org.eclipse.jetty.servlet.ServletContextHandler;
  private final ScheduledExecutorService scheduledExecutorService =
import org.eclipse.jetty.server.ServerConnector;
        SimpleRequest.newBuilder()
import io.grpc.BindableService;
            .build());
      httpClient.stop();
      assertThat(response.getStatus()).isEqualTo(405);
    try {
        new ServletContextHandler(ServletContextHandler.SESSIONS);
    context.setContextPath(MYAPP);
    SimpleResponse response = TestServiceGrpc.newBlockingStub(channel).unaryCall(
    server = new Server(0);
import com.google.protobuf.ByteString;
  private static final String MYAPP = "/grpc.testing.TestService";
  @Test
    HTTP2CServerConnectionFactory factory =
      throw new AssertionError(e);
    server.setHandler(context);
  }
      ContentResponse response =
 */
    port = sc.getLocalPort();
  }
      server.stop();
/*
    sc.addConnectionFactory(factory);
    } finally {
  private int port;
        ManagedChannelBuilder.forAddress(HOST, port).usePlaintext().build());
  }
    // Explicitly disable safeguards against malicious clients, as some unit tests trigger this

import io.grpc.Channel;
import org.eclipse.jetty.http2.server.HTTP2CServerConnectionFactory;
import org.junit.Rule;
    try {
}
  @Test
import org.eclipse.jetty.client.HttpClient;

  private static final String HOST = "localhost";
    scheduledExecutorService.shutdown();
import io.grpc.testing.integration.TestServiceImpl;
          httpClient.GET("http://" + HOST + ":" + port + MYAPP + "/UnaryCall");
import com.google.common.collect.ImmutableList;
    factory.setRateControlFactory(new RateControl.Factory() {});
import org.junit.runners.JUnit4;
    }
    }

 * distributed under the License is distributed on an "AS IS" BASIS,
    BindableService service = new TestServiceImpl(scheduledExecutorService);
import org.junit.After;
public class GrpcServletSmokeTest {
import java.util.concurrent.Executors;
 * You may obtain a copy of the License at

@RunWith(JUnit4.class)
    } catch (Exception e) {
  public void startServer() {
  @After
import io.grpc.testing.GrpcCleanupRule;
    try {
    ServerConnector sc = (ServerConnector)server.getConnectors()[0];
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Copyright 2022 The gRPC Authors
        new HTTP2CServerConnectionFactory(new HttpConfiguration());
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
    GrpcServlet grpcServlet = new GrpcServlet(ImmutableList.of(service));
    } catch (Exception e) {
import io.grpc.testing.integration.Messages.Payload;
    assertThat(response.getPayload().getBody().size()).isEqualTo(1234);
import io.grpc.testing.integration.TestServiceGrpc;
  private Server server;
import io.grpc.ManagedChannelBuilder;
      throw new AssertionError(e);
  @Before
import org.eclipse.jetty.server.HttpConfiguration;
 * See the License for the specific language governing permissions and
      httpClient.start();
    ServletContextHandler context =
  public void unaryCall() {

            .setResponseSize(1234)
import org.eclipse.jetty.server.Server;
import org.junit.runner.RunWith;
import io.grpc.testing.integration.Messages.SimpleResponse;
import java.util.concurrent.ScheduledExecutorService;
  public void tearDown() {
      Executors.newSingleThreadScheduledExecutor();
  public void httpGetRequest() throws Exception {
import org.junit.Test;
  public final GrpcCleanupRule cleanupRule = new GrpcCleanupRule();
  @Rule
/** Smoke test for {@link GrpcServlet}. */
import org.eclipse.jetty.client.api.ContentResponse;
