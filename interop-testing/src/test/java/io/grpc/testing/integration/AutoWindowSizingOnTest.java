  }
 * Unless required by applicable law or agreed to in writing, software
    NettyChannelBuilder builder = NettyChannelBuilder.forAddress(getListenAddress())
import io.grpc.netty.NegotiationType;


 * Copyright 2016 The gRPC Authors
    // Disable the default census stats tracer, use testing tracer instead.
import io.grpc.netty.InternalNettyServerBuilder;

}

import io.grpc.InsecureServerCredentials;
public class AutoWindowSizingOnTest extends AbstractInteropTest {
  protected NettyChannelBuilder createChannelBuilder() {
        .negotiationType(NegotiationType.PLAINTEXT)

 * Licensed under the Apache License, Version 2.0 (the "License");
 */
    NettyServerBuilder builder = NettyServerBuilder.forPort(0, InsecureServerCredentials.create())
    return builder.addStreamTracerFactory(createCustomCensusTracerFactory());
 * limitations under the License.
        .maxInboundMessageSize(AbstractInteropTest.MAX_MESSAGE_SIZE);
    // Disable the default census stats interceptor, use testing interceptor instead.
 *
  }
import io.grpc.netty.NettyServerBuilder;
import io.grpc.ServerBuilder;
  @Override
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
        .maxInboundMessageSize(AbstractInteropTest.MAX_MESSAGE_SIZE)
 * See the License for the specific language governing permissions and
  @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    return builder.intercept(createCensusStatsClientInterceptor());
package io.grpc.testing.integration;
    InternalNettyServerBuilder.setStatsEnabled(builder, false);
        .initialFlowControlWindow(NettyChannelBuilder.DEFAULT_FLOW_CONTROL_WINDOW);
import io.grpc.netty.InternalNettyChannelBuilder;
import io.grpc.netty.NettyChannelBuilder;
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
  protected ServerBuilder<?> getServerBuilder() {
import org.junit.runners.JUnit4;
    InternalNettyChannelBuilder.setStatsEnabled(builder, false);
/*
import org.junit.runner.RunWith;
@RunWith(JUnit4.class)
