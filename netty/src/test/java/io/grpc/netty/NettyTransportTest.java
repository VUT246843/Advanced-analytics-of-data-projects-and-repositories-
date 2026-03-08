      .buildTransportFactory();
  @Test
  // Avoid LocalChannel for testing because LocalChannel can fail with
        .flowControlWindow(AbstractTransportTest.TEST_FLOW_CONTROL_WINDOW)
import static com.google.common.truth.Truth.assertThat;


import io.grpc.internal.ClientTransportFactory;
      }
        new ClientTransportFactory.ClientTransportOptions()
      @Override
        future.setException(t);
        return attributes;
  @org.junit.Test
import io.grpc.internal.ManagedClientTransport;
 */
        Throwable t = new Throwable("transport should have failed and shutdown but didnt");
    Runnable runnable = transport.start(new ManagedClientTransport.Listener() {
import io.grpc.Attributes;

      @Override

  }
import org.junit.After;


      @Override
      @Override
import org.junit.Test;

import static org.junit.Assert.assertEquals;
      transport.shutdown(Status.UNAVAILABLE.withDescription("test shutdown"));
            .setEagAttributes(eagAttrs()),
  public void channelHasUnresolvedHostname() throws Exception {
      assertEquals(Status.Code.UNAVAILABLE, status.getCode());
 *     http://www.apache.org/licenses/LICENSE-2.0
    fakeClock.forwardNanos(unit.toNanos(offset));
    return NettyServerBuilder
      .flowControlWindow(AbstractTransportTest.TEST_FLOW_CONTROL_WINDOW)
    }
    ManagedClientTransport transport = clientFactory.newClientTransport(
      public Attributes filterTransport(Attributes attributes) {
        future.setException(t);
        server.getListenSocketAddress(),
import java.net.InetSocketAddress;
    // Server-side is flaky due to https://github.com/netty/netty/pull/8332
  // serverNotListening test.
import io.grpc.ChannelLogger;

      public void transportInUse(boolean inUse) {
  @Override
 * distributed under the License is distributed on an "AS IS" BASIS,
            .setChannelLogger(logger), logger);
@RunWith(JUnit4.class)
      assertEquals("unresolved address", status.getDescription());
    return clientFactory.newClientTransport(
public class NettyTransportTest extends AbstractTransportTest {
  @Override
import org.junit.runner.RunWith;
import io.grpc.internal.FakeClock;
      }
    });
      }
    return true;
import io.grpc.internal.DisconnectError;
package io.grpc.netty;
  @Override
        future.set(s);
import io.grpc.internal.AbstractTransportTest;
        new ClientTransportFactory.ClientTransportOptions()
      assertThat(status.getCause()).isInstanceOf(UnresolvedAddressException.class);
      .forAddress("localhost", 0)
  public void clientChecksInboundMetadataSize_trailer() throws Exception {
  protected long fakeCurrentTimeNanos() {
    } finally {
  @After
      public void transportTerminated() {}

 * Copyright 2016 The gRPC Authors
  @org.junit.Ignore
  }
  }
      public void transportShutdown(Status s, DisconnectError e) {
import io.grpc.internal.InternalServer;
 *
    clientFactory.close();
  private final ClientTransportFactory clientFactory = NettyChannelBuilder
      public void transportReady() {
  protected void advanceClock(long offset, TimeUnit unit) {
            .setAuthority(testAuthority(server))
      List<ServerStreamTracer.Factory> streamTracerFactories) {
  }
 * See the License for the specific language governing permissions and
    try {
      // Although specified here, address is ignored because we never call build.


  protected InternalServer newServer(
 *
  protected String testAuthority(InternalServer server) {
  }
 * limitations under the License.
 * you may not use this file except in compliance with the License.
  }
 * Unless required by applicable law or agreed to in writing, software
      .negotiationType(NegotiationType.PLAINTEXT)
  protected ManagedClientTransport newClientTransport(InternalServer server) {
 * You may obtain a copy of the License at
    return NettyServerBuilder
/*
        InetSocketAddress.createUnresolved("invalid", 1234),
  public void releaseClientFactory() {
import org.junit.runners.JUnit4;
}
      Status status = future.get();

  }
    }
 * Licensed under the Apache License, Version 2.0 (the "License");
        .setTransportTracerFactory(fakeClockTransportTracer)
  protected InternalServer newServer(
 *
import java.util.concurrent.TimeUnit;
        transportLogger());
import java.util.List;
    final SettableFuture<Status> future = SettableFuture.create();
import io.grpc.Status;
      runnable.run();
    server = null;
  }
import com.google.common.util.concurrent.SettableFuture;
  @Override
    if (runnable != null) {
    return "localhost:" + server.getListenSocketAddress();
        .buildTransportServers(streamTracerFactories);
        Throwable t = new Throwable("transport should have failed and shutdown but didnt");
  @Override
    return fakeClock.getTicker().read();
  @Override
  @Override
  // io.netty.channel.ChannelException instead of java.net.ConnectException which breaks
import io.grpc.ServerStreamTracer;
/** Unit tests for Netty transport. */
        .setTransportTracerFactory(fakeClockTransportTracer)
        .flowControlWindow(AbstractTransportTest.TEST_FLOW_CONTROL_WINDOW)
  @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        .buildTransportServers(streamTracerFactories);

  }
      }
        .forAddress(new InetSocketAddress("localhost", 0))
      @Override

      int port, List<ServerStreamTracer.Factory> streamTracerFactories) {
  }


    ChannelLogger logger = transportLogger();

  protected boolean haveTransportTracer() {
import java.nio.channels.UnresolvedAddressException;
        .forAddress(new InetSocketAddress("localhost", port))
  private final FakeClock fakeClock = new FakeClock();

      .setTransportTracerFactory(fakeClockTransportTracer)

