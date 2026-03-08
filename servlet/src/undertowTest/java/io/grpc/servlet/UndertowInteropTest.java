        .addPrefixPath("/", servletHandler); // for unimplementedService test
    }
  private int port;
  // FIXME
  }
package io.grpc.servlet;
import io.grpc.ManagedChannelBuilder;
import io.grpc.ServerBuilder;
import io.undertow.servlet.api.InstanceFactory;
    }
import org.junit.Test;
    manager = defaultContainer().addDeployment(servletBuilder);
  }
            .usePlaintext()
      throw new RuntimeException(e);
  }
  @Override
 * See the License for the specific language governing permissions and
        new GrpcServlet(((ServletServerBuilder) builder).buildServletAdapter());

import org.junit.After;
  @Override
 *
      server.stop();
  protected void startServer(ServerBuilder<?> builder) {
    PathHandler path = Handlers.path(Handlers.redirect(MYAPP))
    DeploymentInfo servletBuilder =
  @Test
import static io.undertow.servlet.Servlets.defaultContainer;
  public void gracefulShutdown() {}
        .build();
    GrpcServlet grpcServlet =
public class UndertowInteropTest extends AbstractInteropTest {
  @Override
  protected ManagedChannelBuilder<?> createChannelBuilder() {
 * You may obtain a copy of the License at
            .maxInboundMessageSize(AbstractInteropTest.MAX_MESSAGE_SIZE);
    InternalNettyChannelBuilder.setStatsEnabled(builder, false);
        () -> new ImmediateInstanceHandle<>(grpcServlet);
  private Undertow server;
    return new ServletServerBuilder().maxInboundMessageSize(AbstractInteropTest.MAX_MESSAGE_SIZE);
  public void tearDown() {
    server = Undertow.builder()
 * limitations under the License.
import io.undertow.server.HttpHandler;
    NettyChannelBuilder builder = NettyChannelBuilder
    return builder;
import io.grpc.netty.InternalNettyChannelBuilder;
import io.undertow.servlet.api.DeploymentInfo;
import io.undertow.UndertowOptions;

  @After
  }
        deployment()
import io.undertow.servlet.api.DeploymentManager;
            .setDeploymentName("UndertowInteropTest.war")
      servletHandler = manager.start();
            .addServlets(
import io.undertow.Handlers;
        .setHandler(path)
    } catch (ServletException e) {
                    .addMapping("/*")
      }
 *
    if (manager != null) {
                    .setAsyncSupported(true));

/*
  @Ignore("Undertow is broken on client GOAWAY")
import io.undertow.servlet.util.ImmediateInstanceHandle;
                servlet("InteropTestServlet", GrpcServlet.class, instanceFactory)
    }
      } catch (ServletException e) {
import io.undertow.Undertow;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  private static final String MYAPP = "/grpc.testing.TestService";
import org.junit.Ignore;
import io.undertow.server.handlers.PathHandler;
  @Override

 * Copyright 2018 The gRPC Authors
    if (server != null) {
 */
    try {
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.netty.NettyChannelBuilder;
    server.start();

    HttpHandler servletHandler;

    manager.deploy();
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.testing.integration.AbstractInteropTest;
            .setClassLoader(UndertowInteropTest.class.getClassLoader())
        manager.stop();

    super.tearDown();
        .setServerOption(UndertowOptions.SHUTDOWN_TIMEOUT, 5000 /* 5 sec */)
 * Interop test for Undertow server and Netty client.
    InstanceFactory<? extends Servlet> instanceFactory =
        .addHttpListener(0, HOST)
        throw new AssertionError("failed to stop container", e);
import static io.undertow.servlet.Servlets.servlet;
import static io.undertow.servlet.Servlets.deployment;
  private static final String HOST = "localhost";
      try {
    port = ((InetSocketAddress) server.getListenerInfo().get(0).getAddress()).getPort();
import javax.servlet.ServletException;
  @Override

  protected ServletServerBuilder getServerBuilder() {
 *
}


            .forAddress(HOST, port)
    builder.intercept(createCensusStatsClientInterceptor());
  private DeploymentManager manager;
import javax.servlet.Servlet;
            .setContextPath(MYAPP)
 * Unless required by applicable law or agreed to in writing, software
/**
        .setServerOption(UndertowOptions.ENABLE_HTTP2, true)
 *     http://www.apache.org/licenses/LICENSE-2.0

import java.net.InetSocketAddress;
 */
 * you may not use this file except in compliance with the License.
