 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Override

}
            .setAsyncSupported(true);

  public void newStream_duringShutdown() {}
import org.apache.catalina.startup.Tomcat;
  @Override
  @Override
      int port, List<ServerStreamTracer.Factory> streamTracerFactories) {
    }

  @Ignore("Tomcat is broken on client RST_STREAM")

  @Ignore("listeners.poll() doesn't apply")
  @Override
  @Override
        Tomcat.addServlet(ctx, "TomcatTransportTest", grpcServlet)
/**
        .flowControlWindow(65 * 1024)
  @Override

    return clientFactory.newClientTransport(
                Integer.MAX_VALUE);
  // FIXME

        tomcatServer.setPort(0);
        tomcatServer.getConnector().setDiscardFacades(false);
      final InternalServer delegate =
  // FIXME
  public void earlyServerClose_serverFailure() {}
  @Ignore("Tomcat does not support trailers only")

      @Override

 *
      }
    InternalNettyChannelBuilder
      @Override
      }
      tomcatServer.stop();
  public void flowControlPushBack() {}
  public void openStreamPreventsTermination() {}
        tomcatServer = new Tomcat();
  @Override
  @Test
        transportLogger());
import io.grpc.internal.ManagedClientTransport;
  public void frameAfterRstStreamShouldNotBreakClientChannel() {}
 *     http://www.apache.org/licenses/LICENSE-2.0

  public void tearDown() throws InterruptedException {
import io.grpc.netty.NegotiationType;
  // FIXME
  protected InternalServer newServer(
  @Override
  @Test

  @Test
      @Override
  @Ignore("Skip the test, server lifecycle is managed by the container")
            .setEagAttributes(eagAttrs()),
  private Tomcat tomcatServer;
  @Test
  protected InternalServer newServer(List<ServerStreamTracer.Factory> streamTracerFactories) {
      }
  public void serverNotListening() {}
      public void start(ServerListener listener) throws IOException {
      public List<InternalInstrumented<SocketStats>> getListenSocketStatsList() {
  @Override
  @Ignore("serverTransportListener will not terminate")
      }
  @Ignore("assertNull(serverStatus.getCause()) isn't true")
import java.io.IOException;
  @Override

  public void clientStartAndStopOnceConnected() {}
  @Override
  @Ignore("Tomcat is broken on client GOAWAY")
          tomcatServer.start();

        new ClientTransportFactory.ClientTransportOptions()
      @Override
        .setTransportTracerFactory(nettyChannelBuilder, fakeClockTransportTracer);
  protected long fakeCurrentTimeNanos() {
  private final FakeClock fakeClock = new FakeClock();
import io.grpc.InternalChannelz.SocketStats;
import io.grpc.InternalInstrumented;
import io.grpc.internal.ServerTransportListener;
public class TomcatTransportTest extends AbstractTransportTest {
      @Override
 * you may not use this file except in compliance with the License.
      }

 */

import io.grpc.netty.NettyChannelBuilder;
  @Ignore("clientStreamTracer1.getInboundTrailers() is not null; listeners.poll() doesn't apply")
      public SocketAddress getListenSocketAddress() {

  @Ignore("Tomcat is broken on client GOAWAY")
  public void interactionsAfterClientStreamCancelAreNoops() {}
  @Ignore("This doesn't apply: Ensure that for a closed ServerStream, interactions are noops")
        // This should be revisited once the root cause is fixed.
  @Test
        ServletAdapter adapter =
 */
        delegate.shutdown();
    };
                ServletAdapter.DEFAULT_METHOD_NAME_RESOLVER,
  public void ping_duringShutdown() {}
  @Override
  @Override
 *

      public InternalInstrumented<SocketStats> getListenSocketStats() {
  // FIXME

  }
import java.util.concurrent.ScheduledExecutorService;
    super.tearDown();
  }
        tomcatServer.getConnector().addUpgradeProtocol(new Http2Protocol());
 * You may obtain a copy of the License at
  public void shutdownNowKillsClientStream() {}
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Ignore("Skip the test, server lifecycle is managed by the container")
  @Test
  @Ignore("Tomcat does not support trailers only")
    ClientTransportFactory clientFactory =
  private int port;
        new InetSocketAddress("localhost", port),
        port = tomcatServer.getConnector().getLocalPort();
        Context ctx = tomcatServer.addContext(MYAPP, new File("build/tmp").getAbsolutePath());
  public void clientCancel() {}
  public void serverAlreadyListening() {}
import io.grpc.internal.ServerListener;
        .negotiationType(NegotiationType.PLAINTEXT);
  @Override
  @Override
  @Override
 * Copyright 2018 The gRPC Authors
  @Test
import java.io.File;
        } catch (LifecycleException e) {

import org.apache.catalina.LifecycleException;
  private static final String MYAPP = "/service";
  @Test
  @Test
    try {
import io.grpc.internal.AbstractTransportTest;
  public void interactionsAfterServerStreamCloseAreNoops() {}
import java.util.List;
  @Override
import io.grpc.internal.ClientTransportFactory;
/*
  @Test
import org.junit.After;

import org.apache.catalina.Context;
        ServerTransportListener serverTransportListener =
  // FIXME
  @Ignore("Tomcat does not support trailers only")

  public void socketStats() {}
      @Override
  }
import java.net.SocketAddress;
  // FIXME
      @Nullable
  @Test
        return delegate.getListenSocketStats();
import java.net.InetSocketAddress;


  @After
 * See the License for the specific language governing permissions and
    fakeClock.forwardNanos(unit.toNanos(offset));
            listener.transportCreated(new ServerTransportImpl(scheduler));
            .setAuthority(testAuthority(server))
    return newServer(streamTracerFactories);
      }
        }
  @Override
 * limitations under the License.
  }
  @Test
  }

        delegate.start(listener);
      public void shutdown() {
  @Override


  protected ManagedClientTransport newClientTransport(InternalServer server) {
 *
package io.grpc.servlet;
import javax.annotation.Nullable;


import io.grpc.ServerStreamTracer;
  @Ignore("Servlet flow control not implemented yet")
    return fakeClock.getTicker().read();
  protected void advanceClock(long offset, TimeUnit unit) {

    } catch (LifecycleException e) {
  @Test

        // Although specified here, address is ignored because we never call build.
          throw new RuntimeException(e);
        .forAddress("localhost", 0)
 * Unless required by applicable law or agreed to in writing, software
            new ServletAdapter(serverTransportListener, streamTracerFactories,
import io.grpc.servlet.ServletServerBuilder.ServerTransportImpl;

  @Ignore("Server side sockets are managed by the servlet container")
  @Override
  @Override
  @Ignore("Tomcat is broken on client RST_STREAM")
  @Override

  public void messageProducerOnlyProducesRequestedMessages() {}
      throw new AssertionError(e);

        return delegate.getListenSocketStatsList();
  @Test
  @Test
  @Override
        ScheduledExecutorService scheduler = fakeClock.getScheduledExecutorService();

        return delegate.getListenSocketAddresses();
        return delegate.getListenSocketAddress();
import io.grpc.internal.InternalServer;
  @Override
        try {
  public void earlyServerClose_noServerHeaders() {}

  }
  @Test
 * Transport test for Tomcat server and Netty client.

    return "localhost:" + port;
  public void serverCancel() {}
import io.grpc.netty.InternalNettyChannelBuilder;
        // Prevent premature OutputBuffer recycling by disabling facade recycling.
import org.apache.coyote.http2.Http2Protocol;
        ctx.addServletMappingDecoded("/*", "TomcatTransportTest");
          new ServletServerBuilder().buildTransportServers(streamTracerFactories);
        GrpcServlet grpcServlet = new GrpcServlet(adapter);
  @Override

  }

  @Override
  @Ignore("Skip the test, server lifecycle is managed by the container")
  @Ignore("regression since bumping grpc v1.46 to v1.53")

  @Test
  @Override
  @Ignore("Skip the test, server lifecycle is managed by the container")
      public List<? extends SocketAddress> getListenSocketAddresses() {
    return new InternalServer() {
  @Test
    NettyChannelBuilder nettyChannelBuilder = NettyChannelBuilder
  @Ignore("Servlet flow control not implemented yet")
  public void shutdownNowKillsServerStream() {}
  public void flowControlDoesNotDeadlockLargeMessage() {
import org.junit.Test;
  }
        // Workaround for https://github.com/grpc/grpc-java/issues/12540
import io.grpc.internal.FakeClock;
  @Test
import org.junit.Ignore;
        InternalNettyChannelBuilder.buildTransportFactory(nettyChannelBuilder);
import java.util.concurrent.TimeUnit;

  @Test
  protected String testAuthority(InternalServer server) {
 * distributed under the License is distributed on an "AS IS" BASIS,
  public void earlyServerClose_serverFailure_withClientCancelOnListenerClosed() {}

