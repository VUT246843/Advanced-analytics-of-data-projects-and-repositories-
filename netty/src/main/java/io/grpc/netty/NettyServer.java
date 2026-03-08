      int maxStreamsPerConnection,
        }
    } else {
  private final int softLimitHeaderListSize;
    }
  private final int maxStreamsPerConnection;
    this.maxRstPeriodNanos = maxRstPeriodNanos;
        /* Releases the event loop if the channel is "done", possibly due to the channel closing. */
      int softLimitHeaderListSize,
  private final long permitKeepAliveTimeInNanos;
    b.channelFactory(channelFactory);
              new Runnable() {

    this.maxConnectionIdleInNanos = maxConnectionIdleInNanos;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          @Override
        // This is to order callbacks on the listener, not to guard access to channel.


import io.netty.channel.ServerChannel;
import io.grpc.internal.TransportTracer;
                ChannelFuture future = b.bind(address);
  private final List<? extends ServerStreamTracer.Factory> streamTracerFactories;
    b.option(ALLOCATOR, Utils.getByteBufAllocator(forceHeapBuffer));
    this.maxConnectionAgeGraceInNanos = maxConnectionAgeGraceInNanos;
  private final InternalLogId logId;
  private volatile List<InternalInstrumented<SocketStats>> listenSocketStatsList =
      public void initChannel(Channel ch) {
      socketStats.add(listenSocketStats);
    this.channelOptions = new HashMap<ChannelOption<?>, Object>(channelOptions);
                }
          // `channel` shutdown can race with `ch` initialization, so this is only safe to increment

                bindFutures.put(future, address);
import java.util.Map;
            /*data=*/ null,
          bossGroupPool.returnObject(bossGroup);
    this.channelGroup = new DefaultChannelGroup(this.bossExecutor);
      int maxRstCount, long maxRstPeriodNanos,
    @Override
            Map<ChannelFuture, SocketAddress> bindFutures = new HashMap<>();

                }

            return bindFutures;
      // We'd love to observe interruption, but if interrupted we will need to close the channel,
      listenSocketAddresses.addAll(addresses);
      for (Map.Entry<ChannelOption<?>, ?> entry : childChannelOptions.entrySet()) {

    this.streamTracerFactories = checkNotNull(streamTracerFactories, "streamTracerFactories");
          // apply a random jitter of +/-10% to max connection age
          }
      Attributes eagAttributes, InternalChannelz channelz) {
import io.grpc.InternalInstrumented;
  @Override
            }
import static io.netty.channel.ChannelOption.SO_KEEPALIVE;

  private final boolean permitKeepAliveWithoutCalls;
   * A class that can answer channelz queries about the server listen sockets.
                  if (!future.isSuccess()) {
                new NettyServerTransport(
            @Override
                public void run() {
      int maxHeaderListSize,
          maxConnectionAgeInNanos =
        ServerTransportListener transportListener;
 * See the License for the specific language governing permissions and
  private final long maxConnectionAgeInNanos;
      List<? extends ServerStreamTracer.Factory> streamTracerFactories,
      return it.next().localAddress();
    listenSocketStatsList = Collections.unmodifiableList(socketStats);
import io.netty.util.concurrent.GenericFutureListener;
import com.google.common.base.Preconditions;
        }
  private final ChannelFactory<? extends ServerChannel> channelFactory;
      }
            }
import io.grpc.internal.ObjectPool;
        .addListener(new ChannelGroupFutureListener() {

      TransportTracer.Factory transportTracerFactory,
                      Utils.getSocketOptions(ch),
    final ServerBootstrap b = new ServerBootstrap();
          .add("channel", ch)
import io.netty.channel.ChannelPromise;
      final InternalInstrumented<SocketStats> listenSocketStats =
  public List<SocketAddress> getListenSocketAddresses() {
  @Override
        }
      }
    this.maxRstCount = maxRstCount;
 * Copyright 2014 The gRPC Authors
    } catch (InterruptedException e) {
        return ret;
              }
  @Override
      return ret;
                @Override
    final List<InternalInstrumented<SocketStats>> socketStats = new ArrayList<>();
      long keepAliveTimeoutInNanos,
    this.childChannelOptions = new HashMap<ChannelOption<?>, Object>(childChannelOptions);
                    maxStreamsPerConnection,
          .add("logId", id.getId())
    List<InternalInstrumented<SocketStats>> savedListenSocketStatsList = listenSocketStatsList;
    this.maxHeaderListSize = maxHeaderListSize;
import io.netty.bootstrap.ServerBootstrap;
import io.grpc.internal.InternalServer;

 */
          @Override
            return;
                  }

 * limitations under the License.
    this.autoFlowControl = autoFlowControl;
import java.net.SocketAddress;
  }
    for (Map.Entry<ChannelFuture, SocketAddress> entry: channelFutures.entrySet()) {
        });
    }
import java.util.logging.Logger;
      long maxConnectionAgeInNanos, long maxConnectionAgeGraceInNanos,
                log.log(Level.WARNING, "Error closing server channel group", future.cause());
 * You may obtain a copy of the License at
        @Override
                @Override
    b.group(bossExecutor, workerGroup);
/*
              listenSocketStatsList = Collections.emptyList();
    this.keepAliveTimeoutInNanos = keepAliveTimeoutInNanos;
              done = true;
                    ch,

                  ret.set(new SocketStats(
    this.permitKeepAliveWithoutCalls = permitKeepAliveWithoutCalls;
    ListenSocket(Channel ch) {
      List<? extends SocketAddress> addresses,
import java.util.concurrent.Callable;
    if (it.hasNext()) {
  /**
import io.netty.channel.ChannelFactory;
    this.flowControlWindow = flowControlWindow;
  }
      ObjectPool<? extends EventLoopGroup> bossGroupPool,
  public void shutdown() {
import java.util.ArrayList;
      }
package io.grpc.netty;
    if (listenSocketAddresses.isEmpty())  {
  private final InternalChannelz channelz;
    }
  private EventLoopGroup bossGroup;
        public void operationComplete(ChannelFuture future) throws Exception {
        ChannelFutureListener loopReleaser = new LoopReleaser();
import io.grpc.InternalWithLogId;
    public ListenableFuture<SocketStats> getStats() {
    });
      Map<ChannelOption<?>, ?> channelOptions,
  private static final Logger log = Logger.getLogger(InternalServer.class.getName());
    this.channelFactory = checkNotNull(channelFactory, "channelFactory");
import io.netty.channel.ChannelFuture;
                    maxRstPeriodNanos,
    this.protocolNegotiator = checkNotNull(protocolNegotiator, "protocolNegotiator");
  private final EventLoop bossExecutor;
import static io.netty.channel.ChannelOption.ALLOCATOR;
                terminated = true;
    this.maxStreamsPerConnection = maxStreamsPerConnection;
          public void operationComplete(ChannelFuture future) throws Exception {
                    maxConnectionAgeGraceInNanos,
 *
                    keepAliveTimeoutInNanos,
              protocolNegotiator.close();
  }
import io.netty.util.ReferenceCounted;
    }
    }
 * Unless required by applicable law or agreed to in writing, software

                    permitKeepAliveTimeInNanos,
      if (!future.awaitUninterruptibly().isSuccess()) {
      for (Map.Entry<ChannelOption<?>, ?> entry : channelOptions.entrySet()) {

      }
        try {
  private final ReferenceCounted sharedResourceReferenceCounter =
            NettyServerTransport transport =
class NettyServer implements InternalServer, InternalWithLogId {
        bossGroup = null;
    this.workerGroupPool = checkNotNull(workerGroupPool, "workerGroupPool");
                    maxHeaderListSize,
      groupFuture.await();
      new SharedResourceReferenceCounter();
  }

  private final ChannelGroup channelGroup;

/**
              sharedResourceReferenceCounter.release();
              sharedResourceReferenceCounter.release();
        transport.start(transportListener);
    if (childChannelOptions != null) {
      });
  private volatile boolean terminated;
    this.logId = InternalLogId.allocate(getClass(), addresses.isEmpty() ? "No address" :
    // server is not listening/bound yet, just return the original ports.
    this.bossGroup = bossGroupPool.getObject();
  @Override
                    softLimitHeaderListSize,
    }
          .submit(
import io.netty.channel.group.ChannelGroup;
        channelGroup.close().awaitUninterruptibly();
  private final boolean autoFlowControl;
import io.grpc.InternalChannelz.SocketStats;
import com.google.common.base.MoreObjects;
        } finally {
    protected void deallocate() {
    public ReferenceCounted touch(Object hint) {
                      ch.localAddress(),
                    maxRstCount,
                    transportTracerFactory.create(),
        // the event loop.
      return this;
import io.netty.channel.ChannelOption;
        .add("logId", logId.getId())
    }
    if (!bindCallFuture.isSuccess()) {
    b.childOption(SO_KEEPALIVE, true);
  private final int flowControlWindow;
      Collections.emptyList();
        @SuppressWarnings("unchecked")
      int flowControlWindow,
 *
  public InternalLogId getLogId() {
        .add("addresses", addresses)
  class SharedResourceReferenceCounter extends AbstractReferenceCounted {
      Thread.currentThread().interrupt();
        @SuppressWarnings("unchecked")
    b.childOption(ALLOCATOR, Utils.getByteBufAllocator(forceHeapBuffer));
import io.grpc.internal.ServerTransportListener;
      boolean autoFlowControl,
        }
          .addListener(
import java.util.Iterator;

            Utils.getSocketOptions(ch),
    this.maxConnectionAgeInNanos = maxConnectionAgeInNanos;
      future.channel().closeFuture().addListener(new ChannelFutureListener() {
 * Licensed under the Apache License, Version 2.0 (the "License");
        if (maxConnectionAgeInNanos != MAX_CONNECTION_AGE_NANOS_DISABLED) {
        bossExecutor.submit(
      @Override
                    streamTracerFactories,
  private final ProtocolNegotiator protocolNegotiator;
  @Override
import io.grpc.InternalChannelz;

                listener.serverShutdown();
                public void operationComplete(Future<Object> future) throws Exception {
  private final long keepAliveTimeInNanos;
                    protocolNegotiator,
  public List<InternalInstrumented<SocketStats>> getListenSocketStatsList() {
    }
                      /*remote=*/ null,
    }
    if (terminated) {
        ret.set(new SocketStats(
      } finally {
          }
          }
            for (SocketAddress address: addresses) {
      throw new IOException(String.format("Failed to bind to addresses %s",
      // server is not listening/bound yet, just return the original port.
              (long) ((.9D + Math.random() * .2D) * maxConnectionAgeInNanos);
        }
                    ret.setException(future.cause());
import io.netty.channel.ChannelInitializer;
    this.softLimitHeaderListSize = softLimitHeaderListSize;
          sharedResourceReferenceCounter.retain();
    this.maxMessageSize = maxMessageSize;
import io.grpc.ServerStreamTracer;

              })
    checkNotNull(channelOptions, "channelOptions");
        long maxConnectionAgeInNanos = NettyServer.this.maxConnectionAgeInNanos;
import java.util.List;
  private final TransportTracer.Factory transportTracerFactory;
      }
    Future<Map<ChannelFuture, SocketAddress>> bindCallFuture =
            ch.localAddress(),
        ch.closeFuture().addListener(loopReleaser);
import static com.google.common.base.Preconditions.checkNotNull;
    // For non-socket based channel, the option will be ignored.
    this.workerGroup = workerGroupPool.getObject();
    List<SocketAddress> listenSocketAddresses = new ArrayList<>();
      }
  private final boolean forceHeapBuffer;
    }
    this.addresses = checkNotNull(addresses, "addresses");
            if (!done) {
        if (bossGroup != null) {
      ch.eventLoop()
import java.io.IOException;
            /*security=*/ null));
import com.google.common.util.concurrent.ListenableFuture;
          channelz.removeListenSocket(listenSocketStats);
    );
      boolean forceHeapBuffer,
                    permitKeepAliveWithoutCalls,
    }
      Map<ChannelOption<?>, ?> childChannelOptions,
import io.netty.util.concurrent.Future;
    Iterator<Channel> it = channelGroup.iterator();
import io.grpc.internal.ServerListener;
  }

              synchronized (NettyServer.this) {
import io.grpc.InternalLogId;
    @Override
  @Override

  private final long keepAliveTimeoutInNanos;

        ChannelOption<Object> key = (ChannelOption<Object>) entry.getKey();
    private final InternalLogId id;
import io.netty.channel.group.DefaultChannelGroup;
            }
import java.util.HashMap;
  public SocketAddress getListenSocketAddress() {

import java.util.Collections;
            ch.close();
                    eagAttributes);
    @Override
      // which itself would need an await() to guarantee the port is not used when the method
          if (terminated) {
import io.grpc.Attributes;
      final ChannelFuture future = entry.getKey();
  private final ObjectPool<? extends EventLoopGroup> bossGroupPool;
  private static final class ListenSocket implements InternalInstrumented<SocketStats> {

  private final Map<ChannelOption<?>, ?> channelOptions;
  }
  public void start(ServerListener serverListener) throws IOException {
          addresses), bindCallFuture.cause());
  private final int maxRstCount;
  public InternalInstrumented<SocketStats> getListenSocketStats() {
          new ListenSocket(future.channel());
  }
    this.eagAttributes = checkNotNull(eagAttributes, "eagAttributes");
        }
            workerGroupPool.returnObject(workerGroup);
                    keepAliveTimeInNanos,
      ChannelFactory<? extends ServerChannel> channelFactory,
        final class LoopReleaser implements ChannelFutureListener {
        bindCallFuture.awaitUninterruptibly().getNow();
          }
      this.id = InternalLogId.allocate(getClass(), String.valueOf(ch.localAddress()));
  private final long maxRstPeriodNanos;
          .toString();
        channelDone.addListener(loopReleaser);
        // This is necessary, otherwise we will block forever if we get the future from inside
                    maxConnectionAgeInNanos,
    b.childHandler(new ChannelInitializer<Channel>() {
    try {
    @Override
  @Override
  }
      ObjectPool<? extends EventLoopGroup> workerGroupPool,

    }
      boolean permitKeepAliveWithoutCalls, long permitKeepAliveTimeInNanos,
 * distributed under the License is distributed on an "AS IS" BASIS,

        ChannelPromise channelDone = ch.newPromise();
      try {
  private final int maxMessageSize;
import io.netty.channel.Channel;
          transportListener = listener.transportCreated(transport);
    Map<ChannelFuture, SocketAddress> channelFutures =
            /*remote=*/ null,
                    flowControlWindow,
   */
  private ServerListener listener;
 * you may not use this file except in compliance with the License.
            public void operationComplete(ChannelGroupFuture future) throws Exception {
    public String toString() {

      int maxMessageSize,
  }
      return id;
            // Server already terminated.
    this.keepAliveTimeInNanos = keepAliveTimeInNanos;
    this.bossGroupPool = checkNotNull(bossGroupPool, "bossGroupPool");
          // inside the lock.
          if (workerGroup != null) {
import static io.grpc.netty.NettyServerBuilder.MAX_CONNECTION_AGE_NANOS_DISABLED;
      return MoreObjects.toStringHelper(this)
        synchronized (NettyServer.this) {
            entry.getValue()), future.cause());
    checkNotNull(childChannelOptions, "childChannelOptions");
          private boolean done;
    this.channelz = Preconditions.checkNotNull(channelz);
import io.netty.channel.EventLoopGroup;
      return;
    listener = checkNotNull(serverListener, "serverListener");
  public String toString() {
}
    ChannelGroupFuture groupFuture = channelGroup.close()
  private final List<? extends SocketAddress> addresses;
              if (!future.isSuccess()) {
      if (ch.eventLoop().inEventLoop()) {
import io.netty.channel.ChannelFutureListener;
                      /*data=*/ null,
    this.bossExecutor = bossGroup.next();
    return savedListenSocketStatsList.isEmpty() ? null : savedListenSocketStatsList.get(0);
import io.netty.util.AbstractReferenceCounted;
  }

    }
        b.childOption(key, entry.getValue());
  private EventLoopGroup workerGroup;
        b.option(key, entry.getValue());
    private final Channel ch;
    this.permitKeepAliveTimeInNanos = permitKeepAliveTimeInNanos;
      ProtocolNegotiator protocolNegotiator,
    this.transportTracerFactory = transportTracerFactory;
  private final int maxHeaderListSize;
 * Netty-based server implementation.

              });

  private final long maxConnectionAgeGraceInNanos;
      log.log(Level.FINE, "Interrupted while shutting down", e);
 *     http://www.apache.org/licenses/LICENSE-2.0
                    maxMessageSize,
      channelGroup.close().awaitUninterruptibly();
            new Callable<Map<ChannelFuture, SocketAddress>>() {
      long keepAliveTimeInNanos,
    if (channelOptions != null) {
                channelGroup.add(future.channel());
    return logId;
 */
  }
                    maxConnectionIdleInNanos,

      channelz.addListenSocket(listenSocketStats);
  private final Attributes eagAttributes;
      listenSocketAddresses.add(c.localAddress());
      this.ch = ch;
      return addresses.isEmpty() ? null : addresses.get(0);
                      /*security=*/ null));
        String.valueOf(addresses));
              }
    this.forceHeapBuffer = forceHeapBuffer;
import io.netty.channel.group.ChannelGroupFuture;
import java.util.logging.Level;
  NettyServer(
    return listenSocketAddresses;
    public InternalLogId getLogId() {
                    autoFlowControl,
    @Override
                    channelDone,
  private final ObjectPool<? extends EventLoopGroup> workerGroupPool;
import com.google.common.util.concurrent.SettableFuture;
        ChannelOption<Object> key = (ChannelOption<Object>) entry.getKey();
    return MoreObjects.toStringHelper(this)
    return listenSocketStatsList;
      long maxConnectionIdleInNanos,
        }
        throw new IOException(String.format("Failed to bind to address %s",
import io.netty.channel.EventLoop;
  private final long maxConnectionIdleInNanos;
 *
  private final Map<ChannelOption<?>, ?> childChannelOptions;

          public Map<ChannelFuture, SocketAddress> call() {
        .toString();
              new GenericFutureListener<Future<Object>>() {
    for (Channel c: channelGroup) {
    }
          workerGroup = null;
  @Override
import io.netty.channel.group.ChannelGroupFutureListener;
    }
      // returns. See #6850
      final SettableFuture<SocketStats> ret = SettableFuture.create();
