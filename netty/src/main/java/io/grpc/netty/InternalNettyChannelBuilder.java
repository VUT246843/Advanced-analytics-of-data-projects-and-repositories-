    builder.protocolNegotiatorFactory(protocolNegotiator);
 * you may not use this file except in compliance with the License.
  public static void useNioTransport(NettyChannelBuilder builder) {
  }
 * limitations under the License.

import io.grpc.Internal;
 * Licensed under the Apache License, Version 2.0 (the "License");
    builder.setStatsRecordFinishedRpcs(value);
  /**
    builder.setTransportTracerFactory(factory);
  }
        return GrpcUtil.DEFAULT_PORT_SSL;
  public static void setStatsRecordRealTimeMetrics(NettyChannelBuilder builder, boolean value) {
  public static void setStatsRecordFinishedRpcs(NettyChannelBuilder builder, boolean value) {
  public static void setTransportTracerFactory(



import io.grpc.internal.SharedResourcePool;
  public static void disableCheckAuthority(NettyChannelBuilder builder) {
  public static void setStatsRecordRetryMetrics(NettyChannelBuilder builder, boolean value) {
        .eventLoopGroupPool(SharedResourcePool.forResource(Utils.NIO_WORKER_EVENT_LOOP_GROUP));
 * Unless required by applicable law or agreed to in writing, software
 *
  public static void setProtocolNegotiatorFactory(
   * and {@code SslContext}.
  public static ClientTransportFactory buildTransportFactory(NettyChannelBuilder builder) {
    builder.protocolNegotiatorFactory(new ProtocolNegotiator.ClientFactory() {
    });
public final class InternalNettyChannelBuilder {

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    builder.setTracingEnabled(value);
   * benefit over using setters is gRPC will manage the life cycle of {@link
    builder.setStatsRecordStartedRpcs(value);
  }
   * io.netty.channel.EventLoopGroup}.
      NettyChannelBuilder builder, InternalProtocolNegotiator.ClientFactory protocolNegotiator) {
    builder.enableCheckAuthority();
    builder.setStatsRecordRealTimeMetrics(value);
import java.net.InetSocketAddress;
        return protocolNegotiator.buildProtocolNegotiator();
      @Override public ProtocolNegotiator newNegotiator() {
      }
  }
  }
  }
  }
 *
 * You may obtain a copy of the License at
  private InternalNettyChannelBuilder() {}

  }
  public static void setStatsEnabled(NettyChannelBuilder builder, boolean value) {
   * Sets {@link io.grpc.Channel} and {@link io.netty.channel.EventLoopGroup} to Nio. A major
import io.grpc.internal.TransportTracer;
  /**
    builder.channelType(NioSocketChannel.class, InetSocketAddress.class);

 * distributed under the License is distributed on an "AS IS" BASIS,

  }
   * Sets the {@link ProtocolNegotiatorFactory} to be used. Overrides any specified negotiation type

    builder.disableCheckAuthority();

 * team.  If you *really* think you need to use this, contact the gRPC team first.

 *     http://www.apache.org/licenses/LICENSE-2.0
    builder.setStatsEnabled(value);
@Internal
import io.grpc.internal.GrpcUtil;
/*
  /** A class that provides a Netty handler to control protocol negotiation. */
  public static void setTracingEnabled(NettyChannelBuilder builder, boolean value) {
  }

import com.google.common.annotations.VisibleForTesting;

 *

  public static void setProtocolNegotiatorFactory(
  /**
  public interface ProtocolNegotiatorFactory {
import io.grpc.internal.ClientTransportFactory;
    builder
  public static void setStatsRecordStartedRpcs(NettyChannelBuilder builder, boolean value) {
   */
package io.grpc.netty;

  }
 * See the License for the specific language governing permissions and
      NettyChannelBuilder builder, TransportTracer.Factory factory) {

      NettyChannelBuilder builder, final ProtocolNegotiatorFactory protocolNegotiator) {
 * Internal {@link NettyChannelBuilder} accessor.  This is intended for usage internal to the gRPC
 */
    InternalProtocolNegotiator.ProtocolNegotiator buildProtocolNegotiator();
  public static void enableCheckAuthority(NettyChannelBuilder builder) {
  }
   */
   * and {@code SslContext}.
   * Sets the {@link ProtocolNegotiatorFactory} to be used. Overrides any specified negotiation type
   */
    return builder.buildTransportFactory();
      }

  }
    builder.setStatsRecordRetryMetrics(value);
  @VisibleForTesting
 */
      @Override public int getDefaultPort() {
 * Copyright 2016 The gRPC Authors
}
  }

/**
import io.netty.channel.socket.nio.NioSocketChannel;

