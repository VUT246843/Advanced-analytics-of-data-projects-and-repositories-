
  @Override
}
   * Convert ChannelFuture.cause() to a Status, taking into account that all handlers are removed
                if (!future.isSuccess()) {
      int softLimitHeaderListSize,
        useGetForSafeMethods);
  private ClientTransportLifecycleManager lifecycleManager;
  public void shutdown(Status reason) {
                }
    }
    assert ch.eventLoop().inEventLoop();
      return;
    /*
        handler == null ? null : handler.getSecurityInfo());
import io.grpc.Attributes;
  /**

    b.option(ALLOCATOR, Utils.getByteBufAllocator(false));
        public void run() {
    StatsTraceContext statsTraceCtx =
    };
  private final long keepAliveTimeoutNanos;
      public void operationComplete(ChannelFuture future) throws Exception {
package io.grpc.netty;
    } else {
      Runnable tooManyPingsRunnable,
import java.util.Map;
  private final AsciiString userAgent;

            softLimitHeaderListSize,
    // flushes any pending writes. We need it to be staged *before* the `connect` so that
    this.group = Preconditions.checkNotNull(group, "group");

  @Override
        }
      }
    }
      }
    }
import static io.grpc.internal.GrpcUtil.KEEPALIVE_TIME_NANOS_DISABLED;
import com.google.common.base.MoreObjects;

          @Override
import static io.netty.channel.ChannelOption.ALLOCATOR;
  private final int softLimitHeaderListSize;
  @SuppressWarnings("unchecked")
        // cause of the shutdown (if available).
        || t instanceof Http2ChannelClosedException) {
      if (t == null) {
    SocketAddress localAddress =
    ChannelFuture regFuture = b.register();
 * you may not use this file except in compliance with the License.
  private Channel channel;
    // For non-socket based channel, the option will be ignored.
        userAgent,
        if (!future.isSuccess()) {
            new GenericFutureListener<Future<Object>>() {
    return Utils.statusFromThrowable(t);
      if (shutdownStatus == null) {
    this.logId = InternalLogId.allocate(getClass(), remoteAddress.toString());
    this.authority = new AsciiString(authority);
  private NettyClientHandler handler;
    lifecycleManager = new ClientTransportLifecycleManager(
      TransportTracer transportTracer,
    this.eagAttributes = Preconditions.checkNotNull(eagAttributes, "eagAttributes");
        public void run() {
          protected Status statusFromFailedFuture(ChannelFuture f) {
  private final String authorityString;
          // an event loop in this case, so nothing should be accessing the lifecycleManager. We
  private final AsciiString negotiationScheme;
    EventLoop eventLoop = group.next();
      handler.getWriteQueue().enqueue(new GracefulCloseCommand(reason), true);
            ticker);
  public Runnable start(Listener transportListener) {
  }
    handler.startWriteQueue(channel);
import com.google.common.util.concurrent.SettableFuture;
    final SettableFuture<SocketStats> result = SettableFuture.create();
          callback.onFailure(statusExplainingWhyTheChannelIsNull);


      boolean keepAliveWithoutCalls,
import io.grpc.ClientStreamTracer;
        })
    }
  private final int maxMessageSize;

            transportTracer,
          keepAliveTimeoutNanos, keepAliveWithoutCalls);
    b.channelFactory(channelFactory);
          Http2Ping.notifyFailed(callback, executor, s);
  @Override
    this.userAgent = new AsciiString(GrpcUtil.getGrpcUserAgent("netty", userAgent));
  private final ChannelLogger channelLogger;
     */
    handler = NettyClientHandler.newHandler(
    this.channelFactory = channelFactory;
        public void run() {
    }
        @Override
  private SocketStats getStatsHelper(Channel ch) {
  private final ChannelFactory<? extends Channel> channelFactory;
    }
      Status shutdownStatus = lifecycleManager.getShutdownStatus();
  public void shutdownNow(final Status reason, DisconnectError disconnectError) {
  }
    }
      result.set(getStatsHelper(channel));
 * distributed under the License is distributed on an "AS IS" BASIS,
          // NOTICE: we not are calling lifecycleManager from the event loop. But there isn't really

  private final TransportTracer transportTracer;
    this.negotiator = Preconditions.checkNotNull(negotiator, "negotiator");
import io.netty.channel.ChannelHandler;

  private KeepAliveManager keepAliveManager;
import io.grpc.netty.NettyChannelBuilder.LocalSocketPicker;
import com.google.common.base.Ticker;
      int maxHeaderListSize,
    if (channel != null && channel.isOpen()) {
  private final int flowControlWindow;
      ChannelFactory<? extends Channel> channelFactory,
          }
import java.nio.channels.ClosedChannelException;
            GrpcUtil.STOPWATCH_SUPPLIER,
    // Write the command requesting the ping
import io.grpc.ChannelLogger;

      ClientStreamTracer[] tracers) {

  private final EventLoopGroup group;
    return null;
      // so it is safe to pass the key-value pair to b.option().
        method,
    Throwable t = f.cause();
      ChannelLogger channelLogger,
    if (t instanceof ClosedChannelException
  private final SocketAddress remoteAddress;
    this.transportTracer = Preconditions.checkNotNull(transportTracer, "transportTracer");

    // the channel can't have been closed yet, removing all handlers. This write will sit in the
    if (keepAliveManager != null) {
      executor.execute(new Runnable() {
  }
    return keepAliveManager;
      boolean autoFlowControl,
    this.autoFlowControl = autoFlowControl;
  }
/**

import javax.annotation.Nullable;
            .withCause(new ClosedChannelException().initCause(t));
      return shutdownStatus;
import io.netty.util.concurrent.Future;
      return new Runnable() {
    ClientKeepAlivePinger.TransportWithDisconnectReason {
 *
import io.grpc.internal.DisconnectError;
            callOptions) {
        if (!future.isSuccess()) {
        Preconditions.checkNotNull(tooManyPingsRunnable, "tooManyPingsRunnable");
  public ListenableFuture<SocketStats> getStats() {
  private final InternalLogId logId;
  public void shutdownNow(final Status reason) {
    if (channel == null) {
import io.grpc.internal.Http2Ping;
      int maxMessageSize,
              && Class.forName("io.netty.channel.epoll.AbstractEpollChannel").isInstance(channel)) {
          lifecycleManager.notifyTerminated(statusExplainingWhyTheChannelIsNull,
    }
    if (channel == null) {
        transportTracer.getStats(),
    return result;
    ChannelFutureListener failureListener = new ChannelFutureListener() {
        channel.remoteAddress(),
      @Override
    channel.eventLoop().submit(
        @Override
    return channel;
    }
    this.softLimitHeaderListSize = softLimitHeaderListSize;
import com.google.common.base.Preconditions;
      handler.getWriteQueue().enqueue(new Runnable() {
            transportTracer,
        }
  @Override
  public ClientStream newStream(
              SimpleDisconnectError.UNKNOWN);
import io.netty.channel.EventLoopGroup;
 */
          Status s = statusFromFailedFuture(future);
        negotiationScheme,

  // by SslHandler but is appropriate for HTTP/1.1 Upgrade as well.
        localSocketPicker.createSocketAddress(remoteAddress, eagAttributes);
      // Every entry in the map is obtained from
        }
    // start() could have failed
    this.useGetForSafeMethods = useGetForSafeMethods;
            result.set(getStatsHelper(channel));
        return Status.UNKNOWN.withDescription("Channel closed but for unknown reason")
import io.grpc.internal.FailingClientStream;
          @Override
    this.ticker = Preconditions.checkNotNull(ticker, "ticker");
     * that it may begin buffering writes.
  }
              public void operationComplete(Future<Object> future) throws Exception {
            lifecycleManager,
              SimpleDisconnectError.UNKNOWN);
import io.grpc.internal.ConnectionClientTransport;
      channel.connect(remoteAddress);
  @Override
import java.net.SocketAddress;
    for (Map.Entry<ChannelOption<?>, ?> entry : channelOptions.entrySet()) {
  @Override
    b.handler(bufferingHandler);
        }
import java.util.concurrent.TimeUnit;
      @Override
        }
  /** If {@link #start} has been called, non-{@code null} if channel is {@code null}. */
    this.keepAliveTimeoutNanos = keepAliveTimeoutNanos;
  }
      keepAliveManager.onTransportStarted();
        Preconditions.checkNotNull(transportListener, "listener"));
      channel = null;
    this.channelLogger = Preconditions.checkNotNull(channelLogger, "channelLogger");
   * unhelpful exception like ClosedChannelException.
    }
    }
    this.keepAliveWithoutCalls = keepAliveWithoutCalls;
            maxMessageSize,
import io.grpc.internal.ClientStream;
      channel.connect(remoteAddress, localAddress);
        // are still streams buffered. This exception is not helpful. Replace it by the real

      SocketAddress address,
        .addListener(failureListener);
  private final boolean autoFlowControl;
import io.netty.util.AsciiString;
          // Need to notify of this failure, because NettyClientHandler may not have been added to
      return new FailingClientStream(statusExplainingWhyTheChannelIsNull, tracers);
  private final ProtocolNegotiator negotiator;
            statsTraceCtx,
          int tcpUserTimeoutMs = (int) TimeUnit.NANOSECONDS.toMillis(keepAliveTimeoutNanos);
  }

            channelLogger,
    return logId;
    }
    this.negotiationScheme = this.negotiator.scheme();
  KeepAliveManager keepAliveManager() {
    this.maxMessageSize = maxMessageSize;
  @VisibleForTesting
  private Status statusFromFailedFuture(ChannelFuture f) {
        .add("channel", channel)
    // The promise and listener always succeed in NettyClientHandler. So this listener handles the
  }
      EventLoopGroup group,
        .add("remoteAddress", remoteAddress)
            return NettyClientTransport.this.statusFromFailedFuture(f);

      // the event loop.
  Channel channel() {
    ChannelHandler bufferingHandler = new WriteBufferingAndExceptionHandler(negotiationHandler);
  }
    Preconditions.checkNotNull(method, "method");
import io.netty.channel.Channel;


        ChannelOption<Integer> tcpUserTimeout = Utils.maybeGetTcpUserTimeoutOption();
          // could use GlobalEventExecutor (which is what regFuture would use for notifying
import io.netty.channel.ChannelFactory;
import io.grpc.internal.TransportTracer;
  @Override
            flowControlWindow,
import com.google.common.annotations.VisibleForTesting;
    // Notifying of termination is automatically done when the channel closes.
 * You may obtain a copy of the License at
      ProtocolNegotiator negotiator,
      Throwable t = regFuture.cause();
    this.maxHeaderListSize = maxHeaderListSize;

              }
     * is executed in the event loop and we need this handler to be in the pipeline immediately so
  /** Since not thread-safe, may only be used from event loop. */
    this.tooManyPingsRunnable =
      Ticker ticker) {
    this.channelOptions = Preconditions.checkNotNull(channelOptions, "channelOptions");
        new NettyClientStream.TransportState(
    // Start the connection operation to the server.
    return new NettyClientStream(
        },
  private final AsciiString authority;
      String authority,

    channel = regFuture.channel();
/*
    });
        // Exception thrown by the StreamBufferingEncoder if the channel is closed while there

  }
      LocalSocketPicker localSocketPicker,
        t = new IllegalStateException("Channel is null, but future doesn't have a cause");
  public Attributes getAttributes() {
    }
            eagAttributes,
    handler.getWriteQueue().enqueue(new SendPingCommand(callback, executor), true)
     * We don't use a ChannelInitializer in the client bootstrap because its "initChannel" method
  private final long keepAliveTimeNanos;
      boolean useGetForSafeMethods,
            tooManyPingsRunnable,
      // NettyChannelBuilder#withOption(ChannelOption<T> option, T value)
        headers,
import com.google.common.util.concurrent.ListenableFuture;
    Preconditions.checkNotNull(headers, "headers");
    if (regFuture.isDone() && !regFuture.isSuccess()) {
  }
      MethodDescriptor<?, ?> method, Metadata headers, CallOptions callOptions,
        .add("logId", logId.getId())
      public void operationComplete(ChannelFuture future) throws Exception {
  @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    // or failed if the connection fails.
import io.grpc.CallOptions;

    shutdownNow(reason, SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
  // We should not send on the channel until negotiation completes. This is a hard requirement
 */
              @Override
 *     http://www.apache.org/licenses/LICENSE-2.0
    Bootstrap b = new Bootstrap();
    // error case, when the channel is closed and the NettyClientHandler no longer in the pipeline.
    return handler.getAttributes();
            autoFlowControl,
            maxHeaderListSize,
        channel.localAddress(),
    try {
    return MoreObjects.toStringHelper(this)
    if (keepAliveTimeNanos != KEEPALIVE_TIME_NANOS_DISABLED) {
          lifecycleManager.notifyTerminated(Utils.statusFromThrowable(future.cause()),
import io.grpc.internal.KeepAliveManager.ClientKeepAlivePinger;
    b.group(eventLoop);
  }
        @Override
      }
      // Initialization has failed badly. All new streams should be made to fail.
                  result.setException(future.cause());
            authorityString,
    this.remoteAddress = Preconditions.checkNotNull(address, "address");
      });
  }
    if (channel == null) {
    } catch (ClassNotFoundException ignored) {
      b.option((ChannelOption<Object>) entry.getKey(), entry.getValue());
import static io.netty.channel.ChannelOption.SO_KEEPALIVE;
    ChannelHandler negotiationHandler = negotiator.newHandler(handler);
    // AbstractBufferingHandler's buffer, and will either be flushed on a successful connection,
import io.grpc.internal.StatsTraceContext;
      // This is necessary, otherwise we will block forever if we get the future from inside
    this.authorityString = authority;
      }
      statusExplainingWhyTheChannelIsNull = Utils.statusFromThrowable(t);
          // a good idea and is probably clearer threading.
  @Override
import io.netty.channel.EventLoop;
          lifecycleManager.notifyShutdown(reason, disconnectError);
import io.grpc.Status;
        channel,
      @Nullable String userAgent,
        new Runnable() {
import io.grpc.internal.SimpleDisconnectError;
    this.keepAliveTimeNanos = keepAliveTimeNanos;

            method.getFullMethodName(),
    // Notifying of termination is automatically done when the channel closes.
      Map<ChannelOption<?>, ?> channelOptions,
        .toString();
        }
  }
          new ClientKeepAlivePinger(this), eventLoop, keepAliveTimeNanos,
 * Unless required by applicable law or agreed to in writing, software
        if (tcpUserTimeout != null) {
import io.netty.channel.ChannelFutureListener;
          channel.config().setOption(tcpUserTimeout, tcpUserTimeoutMs);
  private final boolean keepAliveWithoutCalls;
      Attributes eagAttributes,
import io.grpc.internal.KeepAliveManager;
import io.grpc.InternalLogId;
 * Copyright 2014 The gRPC Authors
      // so there is no need to set TCP_USER_TIMEOUT
class NettyClientTransport implements ConnectionClientTransport,
 *
            });
import io.netty.channel.ChannelFuture;
    if (localAddress != null) {

   * from the pipeline when the channel is closed. Since handlers are removed, you may get an
import io.netty.util.concurrent.GenericFutureListener;
   */

        statsTraceCtx,
      return;
      // Use a Runnable since lifecycleManager calls transportListener
  public String toString() {
    this.localSocketPicker = Preconditions.checkNotNull(localSocketPicker, "localSocketPicker");
    // This write will have no effect, yet it will only complete once the negotiationHandler
  private final Attributes eagAttributes;
    return new SocketStats(
        callOptions,
  public InternalLogId getLogId() {
      return result;
 * A Netty-based {@link ConnectionClientTransport} implementation.
        authority,
          public void run() {

  private final Runnable tooManyPingsRunnable;
 * limitations under the License.
    // Start the write queue as soon as the channel is constructed
import java.util.concurrent.Executor;
            channel.eventLoop(),
    this.flowControlWindow = flowControlWindow;
      long keepAliveTimeoutNanos,
  NettyClientTransport(
      }, true);
      int flowControlWindow,
      if (keepAliveTimeNanos != KEEPALIVE_TIME_NANOS_DISABLED
import io.netty.handler.codec.http2.StreamBufferingEncoder.Http2ChannelClosedException;
    b.option(SO_KEEPALIVE, true);
 *
        transportTracer,
      long keepAliveTimeNanos,
      // JVM did not load AbstractEpollChannel, so the current channel will not be of epoll type,
            keepAliveManager,
  @Override
      }
    if (channel.eventLoop().inEventLoop()) {
          // listeners in this case), but avoiding on-demand thread creation in an error case seems

          // the pipeline before the error occurred.
 * Licensed under the Apache License, Version 2.0 (the "License");
        StatsTraceContext.newClientContext(tracers, getAttributes(), headers);
  }
   *
    channel.writeAndFlush(NettyClientHandler.NOOP_MESSAGE).addListener(new ChannelFutureListener() {
import io.netty.channel.ChannelOption;
import io.grpc.Metadata;
        .addListener(
            handler,
import io.grpc.internal.GrpcUtil;
  private final Ticker ticker;
          channel.write(new ForcefulCloseCommand(reason));
import io.grpc.MethodDescriptor;
  private Status statusExplainingWhyTheChannelIsNull;
import io.netty.bootstrap.Bootstrap;
    if (channel.isOpen()) {
 * See the License for the specific language governing permissions and
  private final LocalSocketPicker localSocketPicker;
  private final int maxHeaderListSize;
  private final boolean useGetForSafeMethods;
          }
    // For non-epoll based channel, the option will be ignored.
  private final Map<ChannelOption<?>, ?> channelOptions;
  @VisibleForTesting
        Utils.getSocketOptions(ch),
      keepAliveManager = new KeepAliveManager(
      };
  public void ping(final PingCallback callback, final Executor executor) {
import io.grpc.InternalChannelz.SocketStats;
   * <p>This method must only be called on the event loop.
  /** Since not thread-safe, may only be used from event loop. */
