  }
 * Unless required by applicable law or agreed to in writing, software
  public static void setStatsEnabled(NettyServerBuilder builder, boolean value) {
 * Licensed under the Apache License, Version 2.0 (the "License");
    builder.channelType(NioServerSocketChannel.class);
  }
  public static void eagAttributes(NettyServerBuilder builder, Attributes eagAttributes) {

 *
 * the gRPC team.  If you *really* think you need to use this, contact the gRPC team first.



    builder.eagAttributes(eagAttributes);
  }
  public static void setTracingEnabled(NettyServerBuilder builder, boolean value) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public static void setStatsRecordStartedRpcs(NettyServerBuilder builder, boolean value) {
    builder

  }
    builder.setStatsRecordStartedRpcs(value);
  /**
@Internal

   * benefit over using existing setters is gRPC will manage the life cycle of {@link
public final class InternalNettyServerBuilder {
  /** Sets the EAG attributes available to protocol negotiators. */
    builder.setStatsRecordRealTimeMetrics(value);
   */

  public static void setStatsRecordRealTimeMetrics(NettyServerBuilder builder, boolean value) {

  private InternalNettyServerBuilder() {}
 *
 * limitations under the License.
 * you may not use this file except in compliance with the License.
/*
 * Internal {@link NettyServerBuilder} accessor.  This is intended for usage internal to
            SharedResourcePool.forResource(Utils.NIO_WORKER_EVENT_LOOP_GROUP));
    builder.setTracingEnabled(value);
  public static void setForceHeapBuffer(NettyServerBuilder builder, boolean value) {
import io.grpc.internal.SharedResourcePool;
 */
 *
 * You may obtain a copy of the License at
  }
        .workerEventLoopGroupPool(
/**

 * Copyright 2016 The gRPC Authors
   * io.netty.channel.EventLoopGroup}s.
}
 * See the License for the specific language governing permissions and
   * Sets {@link io.grpc.Channel} and {@link io.netty.channel.EventLoopGroup}s to Nio. A major
  public static void useNioTransport(NettyServerBuilder builder) {
    builder.setStatsEnabled(value);
    builder.setForceHeapBuffer(value);
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
package io.grpc.netty;
        .bossEventLoopGroupPool(SharedResourcePool.forResource(Utils.NIO_BOSS_EVENT_LOOP_GROUP));
 */
import io.netty.channel.socket.nio.NioServerSocketChannel;
 * distributed under the License is distributed on an "AS IS" BASIS,

    builder
import io.grpc.Attributes;
  }
import io.grpc.Internal;
