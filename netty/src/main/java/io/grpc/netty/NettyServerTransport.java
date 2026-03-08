        }
  public void start(ServerTransportListener listener) {
    final class TerminationNotifier implements ChannelFutureListener {
      terminated = true;
import java.util.concurrent.ScheduledExecutorService;
  @Override
    channel.eventLoop().submit(
    if (channel.eventLoop().inEventLoop()) {
        new Runnable() {
/*

            });

    return result;
import io.grpc.InternalLogId;
        permitKeepAliveWithoutCalls,
        maxConnectionIdleInNanos,

import com.google.common.base.MoreObjects;
    return channel.eventLoop();
      long maxConnectionIdleInNanos,
        autoFlowControl,
        channel.remoteAddress(),
  private final InternalLogId logId;
    }
        flowControlWindow,
    this.maxRstCount = maxRstCount;
    channelUnused.addListener(terminationNotifier);
 * Licensed under the Apache License, Version 2.0 (the "License");
      ProtocolNegotiator protocolNegotiator,
    }
  }
    this.logId = InternalLogId.allocate(getClass(), remote != null ? remote.toString() : null);
import io.netty.channel.ChannelFutureListener;


      listener.transportTerminated();
  // only accessed from channel event loop
 * Copyright 2014 The gRPC Authors
      boolean permitKeepAliveWithoutCalls,
  public ListenableFuture<SocketStats> getStats() {

    if (t != null) {
import java.util.logging.Logger;
        softLimitHeaderListSize,
    this.keepAliveTimeoutInNanos = keepAliveTimeoutInNanos;
      public void operationComplete(ChannelFuture future) throws Exception {
        .add("logId", logId.getId())
      long keepAliveTimeoutInNanos,
import com.google.common.base.Preconditions;
    this.streamTracerFactories =
      return result;
 *
    ChannelHandler negotiationHandler = protocolNegotiator.newHandler(grpcHandler);
  public InternalLogId getLogId() {
        eagAttributes);
              public void operationComplete(Future<Object> future) throws Exception {
 *
   * Accepts a throwable and returns the appropriate logging level. Uninteresting exceptions
        if (!done) {
    this.maxRstPeriodNanos = maxRstPeriodNanos;
    this.permitKeepAliveTimeInNanos = permitKeepAliveTimeInNanos;
        maxRstPeriodNanos,
      "NativeIoException" /* Netty exceptions */);
 * distributed under the License is distributed on an "AS IS" BASIS,
    ChannelFutureListener terminationNotifier = new TerminationNotifier();
import io.netty.channel.ChannelFuture;
  private final long keepAliveTimeoutInNanos;
    this.autoFlowControl = autoFlowControl;
    channel.closeFuture().addListener(terminationNotifier);
 * limitations under the License.
import io.grpc.internal.ServerTransportListener;

  private final List<? extends ServerStreamTracer.Factory> streamTracerFactories;
              @Override
  @Override

      // the event loop.
    return channel;
          public void run() {
    // Create the Netty handler for the pipeline.
  public ScheduledExecutorService getScheduledExecutorService() {
    SocketAddress remote = channel.remoteAddress();
 * The Netty-based server transport.
   * For testing purposes only.
  private final long maxConnectionAgeInNanos;
        || QUIET_EXCEPTIONS.contains(t.getClass().getSimpleName())) {

 * You may obtain a copy of the License at
  }
  private final boolean permitKeepAliveWithoutCalls;
import io.grpc.InternalChannelz.SocketStats;
import com.google.common.util.concurrent.ListenableFuture;
  private final int maxStreams;
      channel.close();
   */
  private final Attributes eagAttributes;
  private SocketStats getStatsHelper(Channel ch) {
 */
class NettyServerTransport implements ServerTransport {
  @Override
    this.flowControlWindow = flowControlWindow;
  Channel channel() {
      int maxMessageSize,
    this.permitKeepAliveWithoutCalls = permitKeepAliveWithoutCalls;

  }
      @Override
}
    this.transportTracer = Preconditions.checkNotNull(transportTracer, "transportTracer");
  }
    if (!terminated) {
    this.maxConnectionAgeInNanos = maxConnectionAgeInNanos;
        keepAliveTimeoutInNanos,
      TransportTracer transportTracer,
import java.net.SocketAddress;
    this.protocolNegotiator = Preconditions.checkNotNull(protocolNegotiator, "protocolNegotiator");
  private final int softLimitHeaderListSize;
      List<? extends ServerStreamTracer.Factory> streamTracerFactories,
        transportTracer,
    this.channelUnused = channelUnused;
        Utils.getSocketOptions(ch),
    }
    return logId;
  private final long keepAliveTimeInNanos;
 *     http://www.apache.org/licenses/LICENSE-2.0
  static Level getLogLevel(Throwable t) {
                }
  private void notifyTerminated(Throwable t) {

  private static final Logger connectionLog = Logger.getLogger(
    this.keepAliveTimeInNanos = keepAliveTimeInNanos;
 */
  private final boolean autoFlowControl;
    return NettyServerHandler.newHandler(
      int maxStreams,
  private final ProtocolNegotiator protocolNegotiator;
  private NettyServerHandler createHandler(
        maxMessageSize,


      int maxRstCount,

        keepAliveTimeInNanos,
      }
        Preconditions.checkNotNull(streamTracerFactories, "streamTracerFactories");
      long keepAliveTimeInNanos,
  }
  private final TransportTracer transportTracer;
import io.netty.channel.ChannelHandler;
    this.maxHeaderListSize = maxHeaderListSize;
  }
  private boolean terminated;
          done = true;
      boolean autoFlowControl,
  @Override
  private final int flowControlWindow;

                  result.setException(future.cause());

  public void shutdownNow(Status reason) {
  private final long maxConnectionAgeGraceInNanos;
 * See the License for the specific language governing permissions and
    this.listener = listener;
        channelUnused,
  }
    this.maxMessageSize = maxMessageSize;
import java.util.logging.Level;
    }
      boolean done;
    this.channel = Preconditions.checkNotNull(channel, "channel");
      return Level.FINE;
      ServerTransportListener transportListener, ChannelPromise channelUnused) {
        .toString();
import java.util.List;
  public String toString() {
                if (!future.isSuccess()) {
        })
    ChannelHandler bufferingHandler = new WriteBufferingAndExceptionHandler(negotiationHandler);
      Channel channel,
   * should not clutter the log.
        channel.localAddress(),
package io.grpc.netty;
      int softLimitHeaderListSize,
    }
  /**
  }
      result.set(getStatsHelper(channel));

    this.softLimitHeaderListSize = softLimitHeaderListSize;
        permitKeepAliveTimeInNanos,
import io.grpc.Attributes;
 * you may not use this file except in compliance with the License.
        maxHeaderListSize,
    // Notify when the channel closes.

  NettyServerTransport(
  private static final ImmutableList<String> QUIET_EXCEPTIONS = ImmutableList.of(
        || t.getClass().equals(SocketException.class)
    this.eagAttributes = Preconditions.checkNotNull(eagAttributes, "eagAttributes");
  }
    this.maxConnectionAgeGraceInNanos = maxConnectionAgeGraceInNanos;
  private final long permitKeepAliveTimeInNanos;
    }

import io.grpc.Status;
      ChannelPromise channelUnused,
import io.grpc.ServerStreamTracer;
        grpcHandler == null ? null : grpcHandler.getSecurityInfo());
    this.maxStreams = maxStreams;
    this.maxConnectionIdleInNanos = maxConnectionIdleInNanos;
  private final int maxRstCount;
      long maxConnectionAgeGraceInNanos,
  public void shutdown() {
import io.grpc.internal.ServerTransport;

  }
      long maxConnectionAgeInNanos,
      long maxRstPeriodNanos,
        .addListener(
  /**
  // connectionLog is for connection related messages only
  }
      int flowControlWindow,
        transportListener,
  private final ChannelPromise channelUnused;
   */
        maxConnectionAgeGraceInNanos,
 *
  /**
  private final Channel channel;

  private final long maxRstPeriodNanos;
    return new SocketStats(
  }
      Attributes eagAttributes) {
  private NettyServerHandler grpcHandler;
import io.netty.util.concurrent.Future;
    if (t.getClass().equals(IOException.class)
import com.google.common.util.concurrent.SettableFuture;
import java.net.SocketException;
  private final int maxMessageSize;
    channel.pipeline().addLast(bufferingHandler);
              }
      // This is necessary, otherwise we will block forever if we get the future from inside
  @Override
        maxConnectionAgeInNanos,
          notifyTerminated(grpcHandler.connectionError());
        transportTracer.getStats(),
          }
        streamTracerFactories,
    }
    grpcHandler = createHandler(listener, channelUnused);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
    Preconditions.checkState(ch.eventLoop().inEventLoop());

import io.netty.channel.Channel;
  private final long maxConnectionIdleInNanos;
            new GenericFutureListener<Future<Object>>() {
import java.io.IOException;
import com.google.common.annotations.VisibleForTesting;
      String.format("%s.connections", NettyServerTransport.class.getName()));
        maxRstCount,

      connectionLog.log(getLogLevel(t), "Transport failed", t);
      channel.writeAndFlush(new ForcefulCloseCommand(reason));
    if (channel.isOpen()) {
        maxStreams,
    return Level.INFO;
import com.google.common.collect.ImmutableList;
  @Override
  @VisibleForTesting
  private ServerTransportListener listener;
    return MoreObjects.toStringHelper(this)
/**
            result.set(getStatsHelper(channel));
      long permitKeepAliveTimeInNanos,
          @Override
    Preconditions.checkState(this.listener == null, "Handler already registered");
    final SettableFuture<SocketStats> result = SettableFuture.create();
   * Creates the Netty handler to be used in the channel pipeline.
 * Unless required by applicable law or agreed to in writing, software
  private final int maxHeaderListSize;

import io.netty.util.concurrent.GenericFutureListener;
      int maxHeaderListSize,
import io.grpc.internal.TransportTracer;
   */
        .add("channel", channel)
  // Some exceptions are not very useful and add too much noise to the log
    if (channel.isOpen()) {

import io.netty.channel.ChannelPromise;
