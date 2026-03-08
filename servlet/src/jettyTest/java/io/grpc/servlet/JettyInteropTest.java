  protected ManagedChannelBuilder<?> createChannelBuilder() {
    try {
public class JettyInteropTest extends AbstractInteropTest {
import org.eclipse.jetty.server.Server;
    server.setHandler(context);

    sc.addConnectionFactory(factory);
    return builder;
/*
  private static final String MYAPP = "/grpc.testing.TestService";
    try {
import io.grpc.ServerBuilder;
    }
import org.eclipse.jetty.servlet.ServletContextHandler;

  private static final String HOST = "localhost";
package io.grpc.servlet;
    super.tearDown();
 * You may obtain a copy of the License at
 * Licensed under the Apache License, Version 2.0 (the "License");
  @After

 */
                                  .usePlaintext()

 * Unless required by applicable law or agreed to in writing, software

    } catch (Exception e) {
    InternalNettyChannelBuilder.setStatsEnabled(builder, false);
import org.eclipse.jetty.server.HttpConfiguration;
 * See the License for the specific language governing permissions and
    ServletContextHandler context =
import io.grpc.netty.InternalNettyChannelBuilder;
  }
  @Override
  @Override
        new GrpcServlet(((ServletServerBuilder) builer).buildServletAdapter());
  }
 * limitations under the License.
  @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * distributed under the License is distributed on an "AS IS" BASIS,
    server = new Server(0);
 *
      throw new AssertionError(e);
  private Server server;
 *
    builder.intercept(createCensusStatsClientInterceptor());
}
import io.grpc.netty.NettyChannelBuilder;
import org.eclipse.jetty.http2.server.HTTP2CServerConnectionFactory;
    GrpcServlet grpcServlet =

 * you may not use this file except in compliance with the License.
 * Copyright 2019 The gRPC Authors
                                  .maxInboundMessageSize(AbstractInteropTest.MAX_MESSAGE_SIZE);

    }
  @Override
  private int port;
import org.eclipse.jetty.http2.parser.RateControl;
        new ServletContextHandler(ServletContextHandler.SESSIONS);
      throw new AssertionError(e);
            new HTTP2CServerConnectionFactory(new HttpConfiguration());
 *     http://www.apache.org/licenses/LICENSE-2.0

  }
      server.stop();

    factory.setRateControlFactory(new RateControl.Factory() {});
 *

  protected void startServer(ServerBuilder<?> builer) {
import org.junit.After;
    context.setContextPath(MYAPP);
    context.addServlet(new ServletHolder(grpcServlet), "/*");
import org.eclipse.jetty.servlet.ServletHolder;
    // Explicitly disable safeguards against malicious clients, as some unit tests trigger this
      server.start();
    NettyChannelBuilder builder = NettyChannelBuilder.forAddress(HOST, port)
  }
import io.grpc.testing.integration.AbstractInteropTest;
    return new ServletServerBuilder().maxInboundMessageSize(AbstractInteropTest.MAX_MESSAGE_SIZE);
  protected ServerBuilder<?> getServerBuilder() {
import io.grpc.ManagedChannelBuilder;
    HTTP2CServerConnectionFactory factory =

    port = sc.getLocalPort();
import org.eclipse.jetty.server.ServerConnector;
    } catch (Exception e) {
  public void tearDown() {

    ServerConnector sc = (ServerConnector)server.getConnectors()[0];
