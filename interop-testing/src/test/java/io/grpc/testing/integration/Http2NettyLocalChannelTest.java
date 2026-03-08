 * Licensed under the Apache License, Version 2.0 (the "License");
 *
  protected NettyChannelBuilder createChannelBuilder() {
 * Unless required by applicable law or agreed to in writing, software
 */
        .forAddress(new LocalAddress("in-process-1"))
        .flowControlWindow(AbstractInteropTest.TEST_FLOW_CONTROL_WINDOW)
  public void tearDown() {

  @Override
    return builder.addStreamTracerFactory(createCustomCensusTracerFactory());
 * limitations under the License.
        .forAddress(new LocalAddress("in-process-1"))
import io.grpc.netty.NettyServerBuilder;
/**
  }

        .workerEventLoopGroup(eventLoopGroup)
import org.junit.After;
  @SuppressWarnings("FutureReturnValueIgnored")
 * You may obtain a copy of the License at
 * See the License for the specific language governing permissions and
 *
    return builder.intercept(createCensusStatsClientInterceptor());
import io.netty.channel.local.LocalServerChannel;
 * you may not use this file except in compliance with the License.
    InternalNettyServerBuilder.setStatsEnabled(builder, false);
@RunWith(JUnit4.class)
    InternalNettyChannelBuilder.setStatsEnabled(builder, false);
        .flowControlWindow(AbstractInteropTest.TEST_FLOW_CONTROL_WINDOW)
 */
import org.junit.runner.RunWith;
    NettyServerBuilder builder = NettyServerBuilder
import io.netty.channel.local.LocalChannel;
 * distributed under the License is distributed on an "AS IS" BASIS,
        .negotiationType(NegotiationType.PLAINTEXT)
 *
    super.tearDown();
package io.grpc.testing.integration;
  @Override
  private DefaultEventLoopGroup eventLoopGroup = new DefaultEventLoopGroup();
import io.grpc.ServerBuilder;
/*
 * Copyright 2014 The gRPC Authors

  protected ServerBuilder<?> getServerBuilder() {
  @After
        .maxInboundMessageSize(AbstractInteropTest.MAX_MESSAGE_SIZE);
    // Disable the default census stats interceptor, use testing interceptor instead.
  }
        .maxInboundMessageSize(AbstractInteropTest.MAX_MESSAGE_SIZE)
import org.junit.runners.JUnit4;

import io.grpc.netty.NettyChannelBuilder;
import io.grpc.netty.InternalNettyChannelBuilder;
import io.netty.channel.local.LocalAddress;
    eventLoopGroup.shutdownGracefully();
 * Run transport tests over the Netty in-process channel.


import io.grpc.netty.InternalNettyServerBuilder;
  }
        .channelType(LocalServerChannel.class)
        .channelType(LocalChannel.class, LocalAddress.class)
public class Http2NettyLocalChannelTest extends AbstractInteropTest {
import io.grpc.netty.NegotiationType;
        .eventLoopGroup(eventLoopGroup)
import io.netty.channel.DefaultEventLoopGroup;
 *     http://www.apache.org/licenses/LICENSE-2.0
        .bossEventLoopGroup(eventLoopGroup);
}
  @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

    NettyChannelBuilder builder = NettyChannelBuilder
    // Disable the default census stats tracer, use testing tracer instead.
