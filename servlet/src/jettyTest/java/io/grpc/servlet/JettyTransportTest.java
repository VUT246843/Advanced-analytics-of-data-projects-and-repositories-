
        context.setContextPath(MYAPP);
  @Test
  private static void setDelayDispatchUntilContent(HttpConfiguration httpConfiguration) {
        } catch (Exception e) {
  @Ignore("Skip the test, server lifecycle is managed by the container")
      }
  @Ignore("Server side sockets are managed by the servlet container")
  }
  @Ignore("Skip the test, server lifecycle is managed by the container")
  @Test
      }
import org.eclipse.jetty.servlet.ServletContextHandler;
    return fakeClock.getTicker().read();
  @Ignore("https://github.com/jetty/jetty.project/issues/11822")
import io.grpc.netty.NegotiationType;
import io.grpc.internal.ServerTransportListener;
        }
        ScheduledExecutorService scheduler = fakeClock.getScheduledExecutorService();
  public void serverCancel() {
 * you may not use this file except in compliance with the License.

        return delegate.getListenSocketAddress();

  @SuppressWarnings("removal")
                        Integer.MAX_VALUE);
 * distributed under the License is distributed on an "AS IS" BASIS,
  public void clientStartAndStopOnceConnected() {
        ServletAdapter adapter =
import io.grpc.internal.InternalServer;
  @Ignore("Jetty is broken on client RST_STREAM")
import io.grpc.internal.ClientTransportFactory;
 * See the License for the specific language governing permissions and

                listener.transportCreated(new ServletServerBuilder.ServerTransportImpl(scheduler));
            new ClientTransportFactory.ClientTransportOptions()
      }

  private Server jettyServer;
      }
      public SocketAddress getListenSocketAddress() {
    fakeClock.forwardTime(offset, unit);

            .setTransportTracerFactory(nettyChannelBuilder, fakeClockTransportTracer);
  @Override
        GrpcServlet grpcServlet = new GrpcServlet(adapter);
            .negotiationType(NegotiationType.PLAINTEXT);
        sc.addConnectionFactory(factory);
        return delegate.getListenSocketAddresses();
    return clientFactory.newClientTransport(
    // content arrives.
  }
  @Override

  }
  @Ignore("listeners.poll() doesn't apply")
        return delegate.getListenSocketStatsList();
                    .setAuthority(testAuthority(server))
  @Ignore("This doesn't apply: Ensure that for a closed ServerStream, interactions are noops")
 *

import io.grpc.internal.ManagedClientTransport;
 *
  @Ignore("Servlet flow control not implemented yet")
import org.eclipse.jetty.server.HttpConfiguration;
import io.grpc.internal.FakeClock;
  @Override
  @Ignore("regression since bumping grpc v1.46 to v1.53")
      @Override
      @Override
            .forAddress("localhost", 0)
  }
        ServerTransportListener serverTransportListener =
import io.grpc.ServerStreamTracer;
          jettyServer.start();
  }
  }
  }
        jettyServer.setHandler(context);
import io.grpc.internal.AbstractTransportTest;
        try {
  }
  @Override
  @Override
      }
      public List<? extends SocketAddress> getListenSocketAddresses() {

  @Test

    InternalNettyChannelBuilder
    ClientTransportFactory clientFactory =

  // The future default appears to be false as people are supposed to be migrate to
  @Test
      @Override
import io.grpc.InternalChannelz;

  @Ignore("Servlet flow control not implemented yet")
  }
  @Test
  public void serverNotListening() {
  @Override
        ServerConnector sc = (ServerConnector) jettyServer.getConnectors()[0];
import io.grpc.internal.ServerListener;
import io.grpc.InternalInstrumented;
  }
  }
  protected InternalServer newServer(List<ServerStreamTracer.Factory> streamTracerFactories) {
          throw new AssertionError(e);
  @Ignore("Skip the test, server lifecycle is managed by the container")
    NettyChannelBuilder nettyChannelBuilder = NettyChannelBuilder
    httpConfiguration.setDelayDispatchUntilContent(false);

        });
        port = sc.getLocalPort();
                        ServletAdapter.DEFAULT_METHOD_NAME_RESOLVER,


import java.io.IOException;
  @Override

import org.eclipse.jetty.servlet.ServletHolder;
      @Override
/*

  @Override
      public void start(ServerListener listener) throws IOException {
import org.eclipse.jetty.server.Server;
        ServletContextHandler context =


  }
  @Override
  public void shutdownNowKillsServerStream() {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        jettyServer = new Server(0);
  public void interactionsAfterClientStreamCancelAreNoops() {
  private int port;
        HTTP2CServerConnectionFactory factory =
  @Test
 */

              new ServletServerBuilder().buildTransportServers(streamTracerFactories);
 * Unless required by applicable law or agreed to in writing, software
        setDelayDispatchUntilContent(httpConfiguration);

import java.util.concurrent.ScheduledExecutorService;
  public void clientChecksInboundMetadataSize_trailer() {}
  }


 * Copyright 2021 The gRPC Authors
  }
  @Override
  }
                                     List<ServerStreamTracer.Factory> streamTracerFactories) {
import io.grpc.netty.InternalNettyChannelBuilder;

public class JettyTransportTest extends AbstractTransportTest {
  // FIXME
import org.junit.Test;
        HttpConfiguration httpConfiguration = new HttpConfiguration();
import java.net.SocketAddress;

  protected String testAuthority(InternalServer server) {

      }
  @Override


  }
      @Nullable
    return new InternalServer() {
  @Ignore("assertNull(serverStatus.getCause()) isn't true")
        return delegate.getListenSocketStats();
  @Test
      @Override
  @Ignore("serverTransportListener will not terminate")
 *
  // process here by not flipping the default.
  @Override
import javax.annotation.Nullable;
  public void flowControlPushBack() {


  protected void advanceClock(long offset, TimeUnit unit) {
      final InternalServer delegate =
  public void socketStats() {
  @Test
import org.junit.Ignore;
      @Override
  // EagerContentHandler, but the default is still true. Seems they messed up the migration

  private final FakeClock fakeClock = new FakeClock();
  protected InternalServer newServer(int port,
 * limitations under the License.
            transportLogger());
import org.eclipse.jetty.http2.server.HTTP2CServerConnectionFactory;
  @Override
  @Test
      public List<InternalInstrumented<InternalChannelz.SocketStats>> getListenSocketStatsList() {
 * You may obtain a copy of the License at
    // Must be set for several tests to pass, so that the request handling can begin before
  private static final String MYAPP = "/service";
package io.grpc.servlet;
            InternalNettyChannelBuilder.buildTransportFactory(nettyChannelBuilder);
import java.util.List;
        delegate.shutdown();
 * Licensed under the Apache License, Version 2.0 (the "License");
        factory.setRateControlFactory(new RateControl.Factory() {
  public void messageProducerOnlyProducesRequestedMessages() {}
                    .setEagAttributes(eagAttrs()),
  @Test
  @Ignore("Skip the test, server lifecycle is managed by the container")
                new HTTP2CServerConnectionFactory(httpConfiguration);
  }


  @Test
  protected long fakeCurrentTimeNanos() {
  }
import io.grpc.netty.NettyChannelBuilder;
    return newServer(streamTracerFactories);
  }
                new ServletContextHandler(ServletContextHandler.SESSIONS);
      public void shutdown() {
  public void shutdownNowKillsClientStream() {
  // FIXME
  @Override
  public void openStreamPreventsTermination() {

        context.addServlet(new ServletHolder(grpcServlet), "/*");
  @Override
  @Override
  public void clientChecksInboundMetadataSize_header() {}
        delegate.start(listener);
  @Override
  @Override
import org.eclipse.jetty.server.ServerConnector;
  @Test
  public void flowControlDoesNotDeadlockLargeMessage() {
  protected ManagedClientTransport newClientTransport(InternalServer server) {
  @Test
  @Test
    };

      public InternalInstrumented<InternalChannelz.SocketStats> getListenSocketStats() {
  @Override
  @Ignore("clientStreamTracer1.getInboundTrailers() is not null; listeners.poll() doesn't apply")
  @Test
  @Ignore("https://github.com/jetty/jetty.project/issues/11822")
 *     http://www.apache.org/licenses/LICENSE-2.0
  public void clientCancel() {
  @Test


  @Override
            new InetSocketAddress("localhost", port),
import org.eclipse.jetty.http2.parser.RateControl;
            // Although specified here, address is ignored because we never call build.
  @Override
  @Override
                new ServletAdapter(serverTransportListener, streamTracerFactories,
  }
import java.net.InetSocketAddress;
  public void serverAlreadyListening() {

import java.util.concurrent.TimeUnit;

    return "localhost:" + port;

  public void interactionsAfterServerStreamCloseAreNoops() {
}
            .flowControlWindow(65 * 1024)
