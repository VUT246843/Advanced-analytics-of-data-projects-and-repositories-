        "All of BossEventLoopGroup, WorkerEventLoopGroup and ChannelType should be provided "

  }
  public void assertEventLoopsAndChannelType_onlyWorkerGroupProvided() {
 */

  }
    SslContext sslContext = mock(SslContext.class);
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,

import java.net.InetSocketAddress;
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
        () -> builder.maxInboundMetadataSize(0, 100));
        () -> builder.permitKeepAliveTime(-1, TimeUnit.HOURS));
  public void failIfMaxInboundMetadataSizeNonPositive() {
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
import io.grpc.ServerStreamTracer;


    assertThat(e).hasMessageThat().isEqualTo("keepalive time must be positive：-10");

  public void failIfSoftInboundMetadataSizeNonPositive() {
 * distributed under the License is distributed on an "AS IS" BASIS,

  @Test
import org.junit.runners.JUnit4;
  public void failIfSslContextIsNotServer() {
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
  }
        "All of BossEventLoopGroup, WorkerEventLoopGroup and ChannelType should be provided "
    assertThat(e).hasMessageThat().isEqualTo("Client SSL context can not be used for server");

  }
  @Test
 *
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
  @Test
  }

  public void failIfKeepAliveTimeNegative() {

  }
    builder.addListenAddress(new InetSocketAddress(8081));
}

    assertThat(e).hasMessageThat().isEqualTo(
    IllegalStateException e = assertThrows(IllegalStateException.class,
  public void assertEventLoopsAndChannelType_allProvided() {
    EventLoopGroup mockEventLoopGroup = mock(EventLoopGroup.class);
    EventLoopGroup mockEventLoopGroup = mock(EventLoopGroup.class);
    builder.workerEventLoopGroup(mockEventLoopGroup);
  @Test
 *
    assertThat(e).hasMessageThat().isEqualTo(
 * limitations under the License.
import static org.mockito.Mockito.mock;
        () -> builder.keepAliveTimeout(-10L, TimeUnit.HOURS));

  @Test
import static org.mockito.Mockito.when;
        () -> builder.keepAliveTime(-10L, TimeUnit.HOURS));
 * See the License for the specific language governing permissions and
@RunWith(JUnit4.class)
  public void failIfMaxConnectionIdleNegative() {
  }
  @Test
  }
    when(sslContext.isClient()).thenReturn(true);
    assertThat(e).hasMessageThat().isEqualTo(


    InternalNettyServerBuilder.useNioTransport(builder);
  @Test
    assertThat(e).hasMessageThat().isEqualTo("max connection age must be positive: -1");
 */
    assertThat(e).hasMessageThat().isEqualTo("maxInboundMetadataSize must be positive: 0");

  }
  }
        () -> builder.maxConcurrentCallsPerConnection(0));

        builder::assertEventLoopsAndChannelType);
  @Test
  @Test
  }
        () -> builder.maxConnectionAgeGrace(-1, TimeUnit.HOURS));
    builder.bossEventLoopGroup(mockEventLoopGroup);
import java.util.concurrent.TimeUnit;
    assertThat(e).hasMessageThat().isEqualTo("max must be positive: 0");

  }
  @Test
    NettyServer server =
  @Test
  @Test
  @Test
  public void assertEventLoopsAndChannelType_usingDefault() {
            + "or neither should be");
  }
import io.netty.channel.EventLoopGroup;
  @Test
        builder::assertEventLoopsAndChannelType);
            + "or neither should be");
    IllegalStateException e = assertThrows(IllegalStateException.class,
  }
public class NettyServerBuilderTest {
    builder.assertEventLoopsAndChannelType();

  }
  }
  public void failIfMaxConnectionAgeGraceNegative() {
    builder.sslContext(null);
    EventLoopGroup mockEventLoopGroup = mock(EventLoopGroup.class);


/**
  @Test
    assertThat(e).hasMessageThat().isEqualTo("keepalive timeout must be positive: -10");
    assertThat(e).hasMessageThat().isEqualTo("max connection age grace must be non-negative: -1");
    IllegalArgumentException e = assertThrows(


  @Test
        "All of BossEventLoopGroup, WorkerEventLoopGroup and ChannelType should be provided "
import io.netty.channel.local.LocalServerChannel;

  public void useNioTransport_shouldNotThrow() {
  private NettyServerBuilder builder = NettyServerBuilder.forPort(8080);
  public void failIfMaxInboundMetadataSizeSmallerThanSoft() {
    builder.channelType(LocalServerChannel.class);
  public void addMultipleListenAddresses() {

    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
package io.grpc.netty;
 * You may obtain a copy of the License at
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
        () -> builder.maxConnectionAge(-1, TimeUnit.HOURS));
import io.netty.handler.ssl.SslContext;
  public void failIfPermitKeepAliveTimeNegative() {
/*
        builder.buildTransportServers(ImmutableList.<ServerStreamTracer.Factory>of());
  public void failIfMaxConcurrentCallsPerConnectionNegative() {
        () -> builder.maxInboundMetadataSize(100, 80));

    builder.channelType(LocalServerChannel.class);
  public void assertEventLoopsAndChannelType_onlyTypeProvided() {
        () -> builder.maxInboundMetadataSize(0));
import org.junit.Test;
    assertThat(e).hasMessageThat().isEqualTo("permit keepalive time must be non-negative: -1");
 * Unless required by applicable law or agreed to in writing, software
    builder.assertEventLoopsAndChannelType();
  public void assertEventLoopsAndChannelType_onlyBossGroupProvided() {
    assertThat(e).hasMessageThat().isEqualTo("maxInboundMetadataSize: 80 "
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
    assertThat(server.getListenSocketAddresses()).hasSize(2);
 *     http://www.apache.org/licenses/LICENSE-2.0
  public void failIfMaxConnectionAgeNegative() {
            + "or neither should be");
import static org.junit.Assert.assertThrows;
  }
    IllegalStateException e = assertThrows(IllegalStateException.class,
    assertThat(e).hasMessageThat().isEqualTo("max connection idle must be positive: -1");
  public void sslContextCanBeNull() {

 * Unit tests for {@link NettyServerBuilder}.
import org.junit.runner.RunWith;
  }
  @Test
    assertThat(e).hasMessageThat().isEqualTo("softLimitHeaderListSize must be positive: 0");

  public void failIfKeepAliveTimeoutNegative() {
 *
 * Copyright 2016 The gRPC Authors
  @Test

 * you may not use this file except in compliance with the License.
        () -> builder.maxConnectionIdle(-1, TimeUnit.HOURS));
  @Test
        IllegalArgumentException.class, () -> builder.sslContext(sslContext));

import com.google.common.collect.ImmutableList;
 * Licensed under the Apache License, Version 2.0 (the "License");
        builder::assertEventLoopsAndChannelType);
import static com.google.common.truth.Truth.assertThat;
        + "must be greater than softLimitHeaderListSize: 100");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    builder.workerEventLoopGroup(mockEventLoopGroup);
    builder.assertEventLoopsAndChannelType();
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
    builder.bossEventLoopGroup(mockEventLoopGroup);
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
  }
