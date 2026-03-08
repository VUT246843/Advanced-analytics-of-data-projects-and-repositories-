    List<InternalInstrumented<SocketStats>> stats = ns.getListenSocketStatsList();
    InetSocketAddress addr1 = new InetSocketAddress(0);
        return Utils.HTTP;
        new WriteBufferWaterMark(originalLowWaterMark, originalHighWaterMark));
import static org.junit.Assert.assertTrue;
            new FixedObjectPool<>(eventLoop),
        .set(Attributes.Key.create("foo"), "bar")
import io.grpc.Attributes;
    }
import java.net.Socket;
import io.netty.channel.ChannelHandler;
        shutdownCompleted.set(null);
    ChannelFuture future = mock(ChannelFuture.class);
    final SettableFuture<Void> shutdownCompleted = SettableFuture.create();
      return attributes;
      }
import com.google.common.collect.ImmutableMap;
 * distributed under the License is distributed on an "AS IS" BASIS,
      @Override
            1, // ignore
      public void serverShutdown() {
            1, // ignore
    eventLoop.submit(new Runnable() {
import org.junit.Before;
      public ServerTransportListener transportCreated(ServerTransport transport) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
            1, // ignore
      @Override public AsciiString scheme() {
    allPortsConnectedCountDown.await();
    NettyServer ns =
      public ServerTransportListener transportCreated(ServerTransport transport) {
        new NettyServer(
        WriteBufferWaterMark writeBufferWaterMark = channel.config()
import static org.mockito.ArgumentMatchers.any;
            new ReflectiveChannelFactory<>(NioServerSocketChannel.class),
            1, // ignore
            new FixedObjectPool<>(eventLoop),
            0, // ignore
  public void connectionSettingsPropagated() throws Exception {
  @Mock
    when(mockEventLoopGroup.next()).thenReturn(mockEventLoop);
        0,
            Attributes.EMPTY,
import io.netty.channel.ChannelHandlerContext;
            1, // ignore
            0, // ignore
            1, // ignore
  @Test
      @Override public ChannelHandler newHandler(GrpcHttp2ConnectionHandler handler) {
    when(future.isSuccess()).thenReturn(false);
      @Override public void close() {
            new HashMap<ChannelOption<?>, Object>(),
            1,
    });
            1, // ignore
    for (int i = 0; i < 2; i++) {
  @Test(timeout = 60000)
    ns.start(new ServerListener() {
import java.util.concurrent.Callable;
            new HashMap<ChannelOption<?>, Object>(),
    assertThat(((InetSocketAddress) ns.getListenSocketAddress()).getPort()).isGreaterThan(0);
  }
 * Copyright 2016 The gRPC Authors
            channelz);
            1,
            Collections.<ServerStreamTracer.Factory>emptyList(),
  public void getPort_notStarted() {
    });
            0, // ignore
        0, // ignore
  @Before

    serverShutdownCalled.get(1, TimeUnit.SECONDS);
            addresses,
import static com.google.common.truth.Truth.assertThat;
      public void run() {}
            true,

      public void run() {}
    });
  }
  private final InternalChannelz channelz = new InternalChannelz();
        public void serverShutdown() {
            1, // ignore

            1, // ignore
      }
            0, // ignore
    final int originalHighWaterMark = 2097211;
            new FixedObjectPool<>(eventLoop),
            false, // ignore
    NettyServer ns =
          return new NoopServerTransportListener();
            false,
            1,
import io.netty.channel.ChannelOption;
import io.netty.channel.WriteBufferWaterMark;
      assertTrue(ns.getListenSocketStatsList().isEmpty());
        public ServerTransportListener transportCreated(ServerTransport transport) {

    ns.start(new ServerListener() {
import io.netty.channel.ChannelFuture;

    // ns.start() complete. So submit a noop task and await until it's drained.
            new ReflectiveChannelFactory<>(NioServerSocketChannel.class),
  }

            0,
            0,
            0, // ignore
    eventLoop.submit(new Runnable() {
            new ReflectiveChannelFactory<>(NioServerSocketChannel.class),
            Arrays.asList(addr),

            TransportTracer.getDefaultFactory(),
            1, // ignore

            Attributes.EMPTY,
    NettyServer ns =
@RunWith(JUnit4.class)
      new ReflectiveChannelFactory<>(NioServerSocketChannel.class);
    // Cleanup
            true,
    }
      socket.close();
            1, // ignore

    TestProtocolNegotiator protocolNegotiator = new TestProtocolNegotiator();

        0, // ignore

    // ns.start() complete. So submit a noop task and await until it's drained.
            new HashMap<ChannelOption<?>, Object>(),
        return new NoopServerTransportListener();
        return channelHandler;
            Attributes.EMPTY,
import org.mockito.junit.MockitoRule;
        }
        serverShutdownCalled.set(null);
            1,

import io.netty.channel.ChannelFactory;
            Collections.<ServerStreamTracer.Factory>emptyList(),
            new FixedObjectPool<>(eventLoop),
        eagAttributes = handler.getEagAttributes();
    eventLoop.awaitTermination(5, TimeUnit.SECONDS);
            channelz);
        lowWaterMark = writeBufferWaterMark.low();
import java.util.concurrent.TimeUnit;
            ProtocolNegotiators.plaintext(),
      }
            true,
    assertEquals(2, ns.getListenSocketAddresses().size());
  }
        .build();
            1,
      assertTrue(expectedException.isInstance(ex));

import io.netty.channel.Channel;
        ProtocolNegotiators.plaintext(),

            1, // ignore
            channelz);
      @Override
            ProtocolNegotiators.plaintext(),
        new NettyServer(
            true,
  @SuppressWarnings("unchecked")
            Collections.<ServerStreamTracer.Factory>emptyList(),
  public void tearDown() throws Exception {
      // very basic sanity check of the contents
        1, // ignore
      }
    // listen socket is removed
        countDownLatch.countDown();
        return new NoopServerTransportListener();
  public void startStop() throws Exception {
import java.util.HashMap;
    Future<Void> mockFuture = (Future<Void>) mock(Future.class);
    NettyServer ns =
    }
    ns.shutdown();
      }
            Attributes.EMPTY,
            1, // ignore
    socket.connect(ns.getListenSocketAddress(), /* timeout= */ 8000);
        Channel channel = ctx.channel();
import io.netty.channel.ChannelHandlerAdapter;

    SocketStats socketStats = listenSocket.getStats().get();
import io.netty.channel.EventLoop;

import java.net.SocketAddress;
            0, // ignore
      public ServerTransportListener transportCreated(ServerTransport transport) {

    fail();
        @Override
            .getOption(ChannelOption.WRITE_BUFFER_WATER_MARK);
import static org.junit.Assert.assertNull;
        new FixedObjectPool<>(ev),
            1,
    SocketAddress addr = new InetSocketAddress(0);
            1,
      }
    // very basic sanity check of the contents
    assertThat(channelHandler.lowWaterMark).isEqualTo(originalLowWaterMark);

            1, // ignore
            1, // ignore
    }
    class TestChannelHandler extends ChannelHandlerAdapter {
            channelz);
    ns.shutdown();
            1, // ignore
        1, // ignore
      }
 *
            1, // ignore

      }
            ProtocolNegotiators.plaintext(),
    class NoHandlerProtocolNegotiator implements ProtocolNegotiator {
        channelz);
            TransportTracer.getDefaultFactory(),

    when(bindFuture.isSuccess()).thenReturn(false);

      @Override public AsciiString scheme() {
    // serverShutdown() signals that resources are freed
            Collections.<ServerStreamTracer.Factory>emptyList(),
import io.grpc.internal.ServerTransportListener;
  }
            1, // ignore
import org.junit.Test;
  }
        false, // ignore

    assertThat(ns.getListenSocketAddresses()).isEqualTo(addresses);

  }
            1,
    final SettableFuture<Void> shutdownCompleted = SettableFuture.create();
            1, // ignore
  @Mock

  @Test
      int highWaterMark;
    Socket socket = new Socket();
import io.grpc.internal.ServerTransport;
            0, // ignore
            0,
import io.netty.channel.nio.NioEventLoopGroup;
    // Cleanup

    Attributes eagAttributes = Attributes.newBuilder()
      @Override
    assertThat(protocolNegotiator.eagAttributes).isSameInstanceAs(eagAttributes);
            new HashMap<ChannelOption<?>, Object>(),
    }).await(5, TimeUnit.SECONDS);
            new FixedObjectPool<>(eventLoop),

            new HashMap<ChannelOption<?>, Object>(),
        return new NoopServerTransportListener();
        .thenReturn(bindFuture);
        1, // ignore
      }
      return;
import java.util.Collections;
        highWaterMark = writeBufferWaterMark.high();
            true,
      @Override
        shutdownCompleted.set(null);

import org.junit.runners.JUnit4;
            0, // ignore

    // ns.start() complete. So submit a noop task and await until it's drained.
    ns.start(new ServerListener() {
    try {
      assertThat(ns.getListenSocketAddress()).isEqualTo(addr.get(0));
        IOException.class, "Failed to bind to addresses " + Arrays.asList(addr));
  }
    ns.start(new ServerListener() {

    // Cleanup
 * limitations under the License.
            0,
    // SocketStats won't be available until the event loop task of adding SocketStats created by
    InetSocketAddress addr = new InetSocketAddress(0);
    when(future.channel()).thenReturn(channel);
 */
import java.util.Map;
import org.mockito.Mock;
    assertThat(socketStats.socketOptions.others).isNotEmpty();
    when(bindFuture.getNow()).thenReturn(map);
  private final NioEventLoopGroup eventLoop = new NioEventLoopGroup(1);
      public void serverShutdown() {

            Arrays.asList(addr1, addr2),
      @Override public void close() {}
    eventLoop.shutdownGracefully(0, 0, TimeUnit.SECONDS);
      public ServerTransportListener transportCreated(ServerTransport transport) {
            new ReflectiveChannelFactory<>(NioServerSocketChannel.class),
            TransportTracer.getDefaultFactory(),
            1, // ignore
    SocketAddress add3 = new InetSocketAddress(2);
            1, // ignore
      ev.submit(new Runnable() {
        1, // ignore
        new FixedObjectPool<>(ev),
    ns.shutdown();
      @Override
package io.grpc.netty;
            TransportTracer.getDefaultFactory(),
 *

      @Override
 *     http://www.apache.org/licenses/LICENSE-2.0
        Collections.<ServerStreamTracer.Factory>emptyList(),
    channelHandler.countDownLatch.await();
            false, // ignore
    final int originalLowWaterMark = 2097169;
        closed = true;
      CountDownLatch countDownLatch = new CountDownLatch(1);
            1, // ignore
      assertThat(ex.getMessage()).isEqualTo(expectedMessage);
    assertNull(socketStats.remote);
      throws Exception {
            1, // ignore

      int lowWaterMark;
    @Override public void transportTerminated() {}
    verifyServerNotStart(Collections.singletonList(addr), mockEventLoopGroup,
 *
    when(bindFuture.awaitUninterruptibly()).thenReturn(bindFuture);

            protocolNegotiator,
import static org.junit.Assert.assertFalse;
        true,
import static org.mockito.Mockito.doReturn;
import java.util.concurrent.CountDownLatch;
            1,
  EventLoopGroup mockEventLoopGroup;
import io.netty.util.concurrent.Future;
            1, // ignore
    verifyServerNotStart(ImmutableList.of(add1, add2, add3), eventLoop,
    assertEquals(2, serverSockets.size());
 * you may not use this file except in compliance with the License.
            1, // ignore
            false,
import static org.mockito.Mockito.mock;
import io.grpc.InternalChannelz;
        new NettyServer(
            false, // ignore
    }

      // Listener tasks are executed on the event loop, so await until noop task is drained.
            TransportTracer.getDefaultFactory(),
        IOException.class, "Failed to bind to address " + add3);
      Attributes eagAttributes;
  }
import io.grpc.InternalInstrumented;
    assertThat(protocolNegotiator.closed).isTrue();
  public void channelzListenSocket() throws Exception {

            new HashMap<ChannelOption<?>, Object>(),
            new HashMap<ChannelOption<?>, Object>(),
    shutdownCompleted.get();
            1, // ignore
      assertThat(((InetSocketAddress) address).getPort()).isGreaterThan(0);
    final CountDownLatch allPortsConnectedCountDown = new CountDownLatch(2);
  public void testBindFailure() throws Exception {
    InternalInstrumented<SocketStats> listenSocket = ns.getListenSocketStats();
import org.junit.runner.RunWith;
import java.util.List;
            Attributes.EMPTY,
    doReturn(mockFuture).when(mockEventLoopGroup).submit(any(Runnable.class));
        Attributes.EMPTY,

import org.junit.Rule;
        1, // ignore
      }
import org.mockito.ArgumentMatchers;
            1, // ignore
            new FixedObjectPool<>(eventLoop),
    for (SocketAddress address: ns.getListenSocketAddresses()) {
      @Override
        1,
import static org.mockito.Mockito.when;
            false,
 * You may obtain a copy of the License at
            new FixedObjectPool<>(eventLoop),
            TransportTracer.getDefaultFactory(),
            1, // ignore
import java.util.Arrays;
import io.netty.channel.EventLoopGroup;
    return new NettyServer(
            1,

    SocketAddress add1 = new InetSocketAddress(0);

import io.grpc.internal.FixedObjectPool;
    assertEquals(ns.getListenSocketAddress(), socketStats.local);
  @Mock
  EventLoop mockEventLoop;
            new HashMap<ChannelOption<?>, Object>(),

  @Test
    assertEquals(2, ns.getListenSocketStatsList().size());
    when(bindFuture.getNow()).thenReturn(null);
    } catch (Exception ex) {
  @Test(timeout = 60000)
import io.grpc.internal.ServerListener;
    eventLoop.register(channel);
    socket.close();
            true,
    final SettableFuture<Void> serverShutdownCalled = SettableFuture.create();
            false,
  }
  @Test
            Arrays.asList(addr),
      @Override
      boolean closed;
  public void multiPortConnections() throws Exception {
        throw new UnsupportedOperationException();
            1,
  @SuppressWarnings("unchecked")
  private void verifyServerNotStart(List<SocketAddress> addr, EventLoopGroup ev,
      }).await(5, TimeUnit.SECONDS);
    Throwable mockCause = mock(Throwable.class);
    eventLoop.submit(new Runnable() {
            1, // ignore
import static org.junit.Assert.assertEquals;

      assertNull(channelz.getSocket(id(listenSocket)));
            false,
        1, // ignore
            1, // ignore
    InetSocketAddress addr = new InetSocketAddress(0);
 * Licensed under the Apache License, Version 2.0 (the "License");
    // Cleanup

  }
    final TestChannelHandler channelHandler = new TestChannelHandler();
import com.google.common.collect.ImmutableList;
            0, // ignore
    Channel channel = channelFactory.newChannel();
    assertSame(listenSocket, channelz.getSocket(id(listenSocket)));
            1, // ignore
      }
      ns.start(new ServerListener() {
            1, // ignore

            channelz);
            new FixedObjectPool<>(eventLoop),

    @Override public Attributes transportReady(Attributes attributes) {
    shutdownCompleted.get();
/*
import static org.junit.Assert.fail;
    SocketAddress add2 = new InetSocketAddress(2);
    InetSocketAddress addr = new InetSocketAddress(0);
      public void serverShutdown() {
      assertNull(ns.getListenSocketStats());
    // Check that we got an actual port.
      public void run() {}
    SocketAddress addr = new InetSocketAddress(0);
            new HashMap<ChannelOption<?>, Object>(),
            childChannelOptions,
      Socket socket = new Socket();
    when(future.cause()).thenReturn(mockCause);
      @Override public ChannelHandler newHandler(GrpcHttp2ConnectionHandler handler) {
    ns.shutdown();
        allPortsConnectedCountDown.countDown();
            new FixedObjectPool<>(eventLoop),
        }
 * See the License for the specific language governing permissions and
    for (InternalInstrumented<SocketStats> listenSocket : stats) {
            1, // ignore
            1, // ignore


      public void serverShutdown() {
    }).await(5, TimeUnit.SECONDS);
        new NettyServer(
    childChannelOptions.put(ChannelOption.WRITE_BUFFER_WATER_MARK,
    when(future.awaitUninterruptibly()).thenReturn(future);
    when(mockEventLoop
            1, // ignore
    }).await(5, TimeUnit.SECONDS);
    doReturn(mockFuture).when(mockEventLoopGroup).submit(any(Runnable.class));
            1, // ignore
    // SocketStats won't be available until the event loop task of adding SocketStats created by
    });
      assertFalse(addr.isEmpty());
      assertThat(ns.getListenSocketAddresses()).isEqualTo(addr);
      SocketStats socketStats = listenSocket.getStats().get();

      @Override
    InetSocketAddress addr = new InetSocketAddress(0);
    InetSocketAddress addr2 = new InetSocketAddress(0);
      @Override public void handlerAdded(ChannelHandlerContext ctx) {
            Arrays.asList(addr),
            1, // ignore
            false, // ignore
import java.net.InetSocketAddress;
    Map<ChannelFuture, SocketAddress> map = ImmutableMap.of(future, addr);

import io.grpc.internal.TransportTracer;
    ns.shutdown();
  Future<Map<ChannelFuture, SocketAddress>> bindFuture;
        new NettyServer(
  public void testBindPartialFailure() throws Exception {
        return new NoopServerTransportListener();
            new HashMap<ChannelOption<?>, Object>(),
    assertThat(channelHandler.highWaterMark).isEqualTo(originalHighWaterMark);
    for (InternalInstrumented<SocketStats> listenSocket : stats) {
  @After
      }
import io.netty.channel.ReflectiveChannelFactory;
            false, // ignore
        @Override
      @Override
      public ServerTransportListener transportCreated(ServerTransport transport) {
    assertThat(ns.getListenSocketAddress()).isEqualTo(addr);
        return Utils.HTTP;

            false,
import com.google.common.util.concurrent.SettableFuture;
        shutdownCompleted.set(null);
    }
            1, // ignore
import org.junit.After;
            new FixedObjectPool<>(eventLoop),
import io.grpc.InternalChannelz.SocketStats;
      public void serverShutdown() {}
            new HashMap<ChannelOption<?>, Object>(),
      assertThat(ns.getListenSocketAddresses()).contains(socketStats.local);
      assertSame(listenSocket, channelz.getSocket(id(listenSocket)));
    }
            1, // ignore
    // by default, there are some socket options set on the listen socket
            1, // ignore
    class TestProtocolNegotiator implements ProtocolNegotiator {
            0,
public class NettyServerTest {

            Collections.<ServerStreamTracer.Factory>emptyList(),
 * Unless required by applicable law or agreed to in writing, software
    }
      });
            1, // ignore
  @Test
    // listen socket is removed
    ns.start(new ServerListener() {
      socket.connect(serverSockets.get(i), /* timeout= */ 8000);
        return new NoopServerTransportListener();

            0,
            protocolNegotiator,
    verifyServerNotStart(Collections.singletonList(addr), mockEventLoopGroup,
    Future<Void> mockFuture = (Future<Void>) mock(Future.class);
        new HashMap<ChannelOption<?>, Object>(),
            1, // ignore


    List<SocketAddress> serverSockets = ns.getListenSocketAddresses();
    List<InetSocketAddress> addresses = Collections.singletonList(addr);
import io.grpc.internal.ServerStream;
  @Test
            Collections.<ServerStreamTracer.Factory>emptyList(),

    InetSocketAddress addr1 = new InetSocketAddress(0);
        1,
    Map<ChannelOption<?>, Object> childChannelOptions = new HashMap<>();
      @Override
            false, // ignore
      }
            1, // ignore
            1, // ignore
            eagAttributes,
            1, // ignore
        addr,
    NettyServer ns =
        IOException.class, "Failed to bind to address " + addr);
      assertNull(socketStats.remote);
  }
    NoHandlerProtocolNegotiator protocolNegotiator = new NoHandlerProtocolNegotiator();
    when(bindFuture.cause()).thenReturn(mockCause);
        false,
    @Override public void streamCreated(ServerStream stream, String method, Metadata headers) {}
    when(bindFuture.isSuccess()).thenReturn(true);
  public void multiPortStartStopGet() throws Exception {
import org.mockito.junit.MockitoJUnit;
  private static class NoopServerTransportListener implements ServerTransportListener {
    NettyServer ns =

    shutdownCompleted.get();
            0, // ignore
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
            ProtocolNegotiators.plaintext(),
  private NettyServer getServer(List<SocketAddress> addr, EventLoopGroup ev) {
            1, // ignore
    }
        new ReflectiveChannelFactory<>(NioServerSocketChannel.class),

    NettyServer ns = getServer(addr, ev);
      }
  public void testBindScheduleFailure() throws Exception {
            1, // ignore
  private final ChannelFactory<NioServerSocketChannel> channelFactory =
      Class<?> expectedException, String expectedMessage)
  }
import static io.grpc.InternalChannelz.id;

      }

    Throwable mockCause = mock(Throwable.class);
        @Override
  @Test
import io.netty.util.AsciiString;
        1, // ignore
            0, // ignore
            1, // ignore
  }
        TransportTracer.getDefaultFactory(),
    InetSocketAddress addr2 = new InetSocketAddress(0);
            new ReflectiveChannelFactory<>(NioServerSocketChannel.class),
    final SettableFuture<Void> shutdownCompleted = SettableFuture.create();
import io.netty.channel.socket.nio.NioServerSocketChannel;
      @Override
import io.grpc.Metadata;
            new FixedObjectPool<>(eventLoop),
import static org.junit.Assert.assertSame;
            0, // ignore

    // SocketStats won't be available until the event loop task of adding SocketStats created by
    assertNull(channelz.getSocket(id(listenSocket)));

        public void run() {}

            channelz);
            Arrays.asList(addr1, addr2),
import java.io.IOException;
      @Override
    });
  public void setup() throws Exception {
        new NettyServer(
}



        new HashMap<ChannelOption<?>, Object>(),
    when(bindFuture.awaitUninterruptibly()).thenReturn(bindFuture);
import io.grpc.ServerStreamTracer;
        .submit(ArgumentMatchers.<Callable<Map<ChannelFuture, SocketAddress>>>any()))
    assertThat(((InetSocketAddress) ns.getListenSocketAddress()).getPort()).isGreaterThan(0);


            new FixedObjectPool<>(eventLoop),
            new ReflectiveChannelFactory<>(NioServerSocketChannel.class),
        1, // ignore
            1,
