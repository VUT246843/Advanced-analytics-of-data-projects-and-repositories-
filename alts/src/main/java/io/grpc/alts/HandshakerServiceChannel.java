      long quietPeriodSeconds = terminated ? 0 : 1;
      return new EventLoopHoldingChannel(channel, eventGroup);
      return DEFAULT_TARGET;
  static String getHandshakerTarget(String envValue) {
import io.grpc.ClientCall;
      } catch (InterruptedException ex) {
  private static final String DEFAULT_TARGET = "metadata.google.internal.:8080";
    @Override
    int portIndex = host.lastIndexOf(':');
 * SharedResourceHolder. The channel to the handshaker service is local and is over plaintext. Each
      return delegate().authority();
      this.delegate = delegate;
 * application will have at most one connection to the handshaker service.
import io.grpc.Channel;
      /* Use its own event loop thread pool to avoid blocking. */
import io.netty.channel.nio.NioEventLoopGroup;
        channelBuilder.keepAliveTime(10, TimeUnit.MINUTES).keepAliveTimeout(10, TimeUnit.SECONDS);

import java.net.InetSocketAddress;
      host = host.substring(0, portIndex); // Discard port if specified
 * You may obtain a copy of the License at


  private static final boolean EXPERIMENTAL_ALTS_HANDSHAKER_KEEPALIVE_PARAMS =
      return "grpc-alts-handshaker-service-channel";
 * Class for creating a single shared gRPC channel to the ALTS Handshaker Service using
import io.grpc.CallOptions;
    public void close(Channel instanceChannel) {
}
 * Unless required by applicable law or agreed to in writing, software
  }
      this.eventLoopGroup = eventLoopGroup;
 *
  private static final int ALTS_PORT = 8080;
   */
      EventLoopGroup eventGroup =
      try {
      return delegate;
    }
    public EventLoopHoldingChannel(ManagedChannel delegate, EventLoopGroup eventLoopGroup) {
    if (portIndex != -1) {
final class HandshakerServiceChannel {

    }
      NettyChannelBuilder channelBuilder =
      }

   * Returns handshaker target. When GCE_METADATA_HOST is provided, it might contain port which we
  static Resource<Channel> getHandshakerChannelForTesting(String handshakerAddress) {
      eventLoopGroup.shutdownGracefully(quietPeriodSeconds, 10, TimeUnit.SECONDS);


      // This method will generally be run on the ResourceHolder's ScheduledExecutorService thread
      return delegate().newCall(methodDescriptor, options);
  // Port 8080 is necessary for ALTS handshake.
          NettyChannelBuilder.forTarget(target)
      // Try hard to shutdown abruptly so any bug is more likely to be noticed during testing.
      }
/*
    }

 * distributed under the License is distributed on an "AS IS" BASIS,
  }
import io.grpc.internal.GrpcUtil;
import io.netty.channel.socket.nio.NioSocketChannel;
      boolean terminated = false;
 *
/**
    public Channel create() {
 * you may not use this file except in compliance with the License.
          new NioEventLoopGroup(1, new DefaultThreadFactory("handshaker pool", true));

  private abstract static class ForwardingChannel extends Channel {
          .eventLoopGroup(eventGroup)
      new ChannelResource(getHandshakerTarget(System.getenv("GCE_METADATA_HOST")));
          .usePlaintext();
    public void close() {


  
    private final String target;
        // terminated will be false

        terminated = delegate.awaitTermination(2, TimeUnit.SECONDS);
    public ChannelResource(String target) {
import io.netty.util.concurrent.DefaultThreadFactory;
    public String authority() {
import io.grpc.netty.NettyChannelBuilder;
    }
 *     http://www.apache.org/licenses/LICENSE-2.0
    return host + ":" + ALTS_PORT; // Utilize ALTS port in all cases
  /**
          .directExecutor()
  /** Returns a resource of handshaker service channel for testing only. */
    @Override
    }

    public String toString() {
    }
import io.grpc.MethodDescriptor;

          .channelType(NioSocketChannel.class, InetSocketAddress.class)
 * limitations under the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    }
    @Override
    }
  }
 */

    return new ChannelResource(handshakerAddress);
 * Copyright 2018 The gRPC Authors
      delegate.shutdownNow();
    if (envValue == null || envValue.isEmpty()) {
    @Override
import io.netty.channel.EventLoopGroup;
        MethodDescriptor<ReqT, RespT> methodDescriptor, CallOptions options) {
    @Override

import java.util.concurrent.TimeUnit;
    @Override
  }
   * will discard and use ALTS_PORT instead.
  }
    @SuppressWarnings("FutureReturnValueIgnored") // netty ChannelFuture
      if (EXPERIMENTAL_ALTS_HANDSHAKER_KEEPALIVE_PARAMS) {
package io.grpc.alts;
  private static class ChannelResource implements Resource<Channel> {
    }
      this.target = target;
    }

    protected abstract Channel delegate();
      ManagedChannel channel = channelBuilder.build();
    }
  
    String host = envValue;
 */
 * Licensed under the Apache License, Version 2.0 (the "License");
  static final Resource<Channel> SHARED_HANDSHAKER_CHANNEL =
 * See the License for the specific language governing permissions and
      ((EventLoopHoldingChannel) instanceChannel).close();
  private static class EventLoopHoldingChannel extends ForwardingChannel {
      GrpcUtil.getFlag("GRPC_EXPERIMENTAL_ALTS_HANDSHAKER_KEEPALIVE_PARAMS", false);
import io.grpc.internal.SharedResourceHolder.Resource;
import io.grpc.ManagedChannel;
    public <ReqT, RespT> ClientCall<ReqT, RespT> newCall(
 *
    protected Channel delegate() {
    private final EventLoopGroup eventLoopGroup;
    private final ManagedChannel delegate;
