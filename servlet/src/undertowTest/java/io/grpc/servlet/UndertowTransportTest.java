


  public void interactionsAfterServerStreamCloseAreNoops() {}
  }
                        .addMapping("/*")
  }
import io.undertow.servlet.api.DeploymentInfo;
import io.grpc.InternalInstrumented;
 * you may not use this file except in compliance with the License.
import io.undertow.Undertow;
  private DeploymentManager manager;
      }

}
                .setDeploymentName("UndertowTransportTest.war")
                .setServerOption(UndertowOptions.SHUTDOWN_TIMEOUT, 5000 /* 5 sec */)
        delegate.start(listener);
                .build();
  }
import javax.servlet.Servlet;
    NettyChannelBuilder nettyChannelBuilder = NettyChannelBuilder
        .flowControlWindow(65 * 1024)

  @Test
  @Override

 *
 * Copyright 2018 The gRPC Authors
  @Ignore("Servlet flow control not implemented yet")
  public void serverChecksInboundMetadataSize() {}
  @Ignore("This doesn't apply: Ensure that for a closed ServerStream, interactions are noops")
  @Test
import java.util.List;
  @Override
        try {
    super.tearDown();
  private int port;
        port = ((InetSocketAddress) undertowServer.getListenerInfo().get(0).getAddress()).getPort();
      public List<? extends SocketAddress> getListenSocketAddresses() {

            () -> new ImmediateInstanceHandle<>(grpcServlet);
import java.util.concurrent.ScheduledExecutorService;
import static io.undertow.servlet.Servlets.defaultContainer;
    return new InternalServer() {
  public void serverAlreadyListening() {}
import java.io.IOException;
  // FIXME: https://github.com/grpc/grpc-java/issues/8925
      }
  public void shutdownNowKillsClientStream() {}
import static io.undertow.servlet.Servlets.deployment;
import javax.servlet.ServletException;
        manager = defaultContainer().addDeployment(servletBuilder);
                .addHttpListener(0, HOST)

  @Override
  @Override
import io.grpc.internal.ClientTransportFactory;
import io.grpc.internal.AbstractTransportTest;
  protected long fakeCurrentTimeNanos() {
        return delegate.getListenSocketAddresses();
    return newServer(streamTracerFactories);
  @Test
public class UndertowTransportTest extends AbstractTransportTest {
                    servlet("TransportTestServlet", GrpcServlet.class, instanceFactory)
  @Test
 * Licensed under the Apache License, Version 2.0 (the "License");

    fakeClock.forwardNanos(unit.toNanos(offset));
import io.undertow.Handlers;
        return delegate.getListenSocketStatsList();
            .setAuthority(testAuthority(server))
  @Ignore("regression since bumping grpc v1.46 to v1.53")
  @Override
        .setTransportTracerFactory(nettyChannelBuilder, fakeClockTransportTracer);
        undertowServer =
                .addPrefixPath("/", servletHandler); // for unimplementedService test

  @Ignore("Skip the test, server lifecycle is managed by the container")
import javax.annotation.Nullable;

  @Override
        ServerTransportListener serverTransportListener =
            Handlers.path(Handlers.redirect(MYAPP))
      public void shutdown() {
 * Transport test for Undertow server and Netty client.
import io.grpc.internal.FakeClock;
  @Override
import io.grpc.internal.InternalServer;
  @Override

      }
    InternalNettyChannelBuilder
  public void tearDown() throws InterruptedException {
                .setContextPath(MYAPP)
 * Unless required by applicable law or agreed to in writing, software
  public void openStreamPreventsTermination() {}

  protected InternalServer newServer(int port,
  @Test
      }
          throw new RuntimeException(e);


  @Override

  @Ignore("Skip the test, server lifecycle is managed by the container")
  @Override
  public void flowControlDoesNotDeadlockLargeMessage() {
        manager.stop();
  @Test

  // FIXME
  @Override
        PathHandler path =
    };

    }
  @Test
import io.grpc.internal.ServerTransportListener;

import org.junit.After;
  }
        manager.deploy();
  @Test
    if (manager != null) {
  @Override
      }
 * limitations under the License.
  private static final String HOST = "localhost";
  @Ignore("Undertow is broken on client GOAWAY")
  @Override
        .negotiationType(NegotiationType.PLAINTEXT);
 * You may obtain a copy of the License at
 */
import io.undertow.server.HttpHandler;
      @Override
  }
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public void ping_duringShutdown() {}
 *     http://www.apache.org/licenses/LICENSE-2.0
        new ClientTransportFactory.ClientTransportOptions()
/*

import io.grpc.internal.ManagedClientTransport;
  protected ManagedClientTransport newClientTransport(InternalServer server) {
        .forAddress("localhost", 0)
  public void interactionsAfterClientStreamCancelAreNoops() {}
 */
import org.junit.Test;
    return "localhost:" + port;
        InternalNettyChannelBuilder.buildTransportFactory(nettyChannelBuilder);
        new InetSocketAddress("localhost", port),
package io.grpc.servlet;
  @Ignore("serverTransportListener will not terminate")
  @Override
  @Override
import java.util.concurrent.TimeUnit;
        return delegate.getListenSocketStats();
  public void clientCancelFromWithinMessageRead() {}
          servletHandler = manager.start();

  private Undertow undertowServer;
import io.undertow.servlet.api.DeploymentManager;
  protected String testAuthority(InternalServer server) {
  @Override
        HttpHandler servletHandler;
        ServletAdapter adapter =

  public void shutdownNowKillsServerStream() {}
  public void serverNotListening() {}
import org.junit.Ignore;
  public void flowControlPushBack() {}

  @Ignore("assertNull(serverStatus.getCause()) isn't true")
            deployment()
  @Override

 * distributed under the License is distributed on an "AS IS" BASIS,
      @Override
            new ServletAdapter(serverTransportListener, streamTracerFactories,

    }

        }
      List<ServerStreamTracer.Factory> streamTracerFactories) {
                .setHandler(path)
import io.undertow.UndertowOptions;
import io.grpc.internal.ServerListener;
      undertowServer.stop();
  @Ignore("Undertow is broken on client RST_STREAM")
  @Ignore("clientStreamTracer1.getInboundTrailers() is not null; listeners.poll() doesn't apply")
        } catch (ServletException e) {
      @Override
                                                               streamTracerFactories) {
  @Ignore("Skip the test, server lifecycle is managed by the container")
      public InternalInstrumented<SocketStats> getListenSocketStats() {
  @After
  @Ignore("Server side sockets are managed by the servlet container")
        GrpcServlet grpcServlet = new GrpcServlet(adapter);

      }
      try {


        throw new AssertionError("failed to stop container", e);
        // Although specified here, address is ignored because we never call build.
import io.grpc.servlet.ServletServerBuilder.ServerTransportImpl;
  // FIXME
  public void newStream_duringShutdown() {}
        DeploymentInfo servletBuilder =
  @Ignore("listeners.poll() doesn't apply")
  @Test

  @Override
  @Override

import io.grpc.netty.InternalNettyChannelBuilder;
    return clientFactory.newClientTransport(
  @Test
        InstanceFactory<? extends Servlet> instanceFactory =
  // FIXME
  @Test
  public void serverCancel() {}
import java.net.SocketAddress;
  @Ignore("Undertow is broken on client GOAWAY")
            Undertow.builder()

  @Override
  // FIXME
 * See the License for the specific language governing permissions and

        delegate.shutdown();
import java.net.InetSocketAddress;
  @Ignore("Servlet flow control not implemented yet")
import io.grpc.netty.NettyChannelBuilder;

  @Test
      } catch (ServletException e) {
  @Test
  @Test
      }
  @Test
  // FIXME
                ServletAdapter.DEFAULT_METHOD_NAME_RESOLVER,
  }
  protected void advanceClock(long offset, TimeUnit unit) {

                .setServerOption(UndertowOptions.ENABLE_HTTP2, true)
  @Override
        return delegate.getListenSocketAddress();

import io.grpc.netty.NegotiationType;
import static io.undertow.servlet.Servlets.servlet;


  public void clientCancel() {}
          new ServletServerBuilder().buildTransportServers(streamTracerFactories);
  @Ignore("flaky")
    ClientTransportFactory clientFactory =
import io.undertow.servlet.util.ImmediateInstanceHandle;
  @Override
  @Ignore("Undertow is broken on client RST_STREAM")
        transportLogger());
    if (undertowServer != null) {
import io.grpc.ServerStreamTracer;
      @Nullable
import io.undertow.server.handlers.PathHandler;

  @Override
            listener.transportCreated(new ServerTransportImpl(scheduler));
  @Override
  public void clientStartAndStopOnceConnected() {}

  private static final String MYAPP = "/service";
  }
  @Ignore("Skip the test, can not set HTTP/2 SETTINGS_MAX_HEADER_LIST_SIZE")
                .setClassLoader(UndertowInteropTest.class.getClassLoader())
      public void start(ServerListener listener) throws IOException {
                Integer.MAX_VALUE);
  public void messageProducerOnlyProducesRequestedMessages() {}
import io.undertow.servlet.api.InstanceFactory;
            .setEagAttributes(eagAttrs()),
  @Test
      @Override
  }
  public void socketStats() {}
/**
  @Override

  // FIXME
                .addServlets(
                        .setAsyncSupported(true));
      final InternalServer delegate =
    return fakeClock.getTicker().read();
  public void frameAfterRstStreamShouldNotBreakClientChannel() {}
import io.grpc.InternalChannelz.SocketStats;
  @Ignore("Skip the test, server lifecycle is managed by the container")
  protected InternalServer newServer(List<ServerStreamTracer.Factory>
  @Test
  @Override
      @Override
  @Test
      public List<InternalInstrumented<SocketStats>> getListenSocketStatsList() {
      @Override
  private final FakeClock fakeClock = new FakeClock();
 *
        ScheduledExecutorService scheduler = fakeClock.getScheduledExecutorService();
        undertowServer.start();
      public SocketAddress getListenSocketAddress() {

  @Test
