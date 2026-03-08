    ProtocolNegotiators.HostPort hostPort = ProtocolNegotiators.parseAuthority("authority:1234");
  }
    assertThat(e).hasMessageThat()
    // just check that the classes are the same, and that negotiator is not null.
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,


  private final SslContext noSslContext = null;

  }
    NettyChannelBuilder builder = NettyChannelBuilder.forAddress(
    NettyChannelBuilder builder = NettyChannelBuilder.forTarget("fakeTarget");

import io.grpc.netty.NettyTestUtil.TrackingObjectPoolForTest;
    NettyChannelBuilder builder = NettyChannelBuilder.forAddress("original", 1234);
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
package io.grpc.netty;
import io.grpc.ChannelCredentials;
  @Test
    IllegalStateException e = assertThrows(IllegalStateException.class,

    InetSocketAddress address = new InetSocketAddress("invalid_authority", 1234);

  @Test
import io.grpc.ManagedChannel;
  public void sslContextCanBeNull() {
    NettyChannelBuilder builder = new NettyChannelBuilder(getTestSocketAddress());
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

        () -> builder.sslContext(sslContext));
import io.grpc.netty.ProtocolNegotiators.PlaintextProtocolNegotiatorClientFactory;
 * You may obtain a copy of the License at
import static org.junit.Assert.assertTrue;
        builder::assertEventLoopAndChannelType);
import org.junit.Test;
import io.grpc.InsecureChannelCredentials;
  @Test
 *

    } finally {
  }
  @Test
import io.netty.channel.EventLoopGroup;
  public void createProtocolNegotiatorByType_tlsWithClientContext() throws SSLException {
import io.netty.channel.ChannelFactory;
    assertThat(e).hasMessageThat().isEqualTo("Invalid authority: [invalidauthority");
        .isEqualTo("Server SSL context can not be used for client channel");
import io.netty.channel.local.LocalAddress;
    return new InetSocketAddress("1.1.1.1", 80);
  }
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
import io.netty.channel.Channel;
  @Test
        .isEqualTo("Both EventLoopGroup and ChannelType should be provided or neither should be");
  public void createProtocolNegotiatorByType_tlsWithNoContext() {
    SslContext localSslContext = GrpcSslContexts.forClient().build();
    ProtocolNegotiator negotiator = NettyChannelBuilder.createProtocolNegotiatorByType(


    IllegalStateException e = assertThrows(IllegalStateException.class,
            NegotiationType.TLS, noSslContext, null));
 *
        NegotiationType.PLAINTEXT,

    NettyChannelBuilder builder = NettyChannelBuilder.forTarget("fakeTarget");
    TrackingObjectPoolForTest executorPool = new TrackingObjectPoolForTest();
  }
  public void assertEventLoopAndChannelType_usingDefault() {
public class NettyChannelBuilderTest {
  public void createProtocolNegotiatorByType_tlsWithExecutor() throws Exception {
import org.junit.runners.JUnit4;
import javax.net.ssl.SSLException;
  private void overrideAuthorityIsReadableHelper(NettyChannelBuilder builder,
@RunWith(JUnit4.class)
  public void assertEventLoopAndChannelType_onlyTypeProvided() {
    assertThat(e).hasMessageThat().isEqualTo("Invalid authority: [invalidauthority");
    assertThat(e).hasMessageThat()

    overrideAuthorityIsReadableHelper(builder, "override:5678");


    overrideAuthorityIsReadableHelper(builder, "override:5678");
  public void createProtocolNegotiatorByType_plaintextUpgrade() {
    builder.eventLoopGroup(mock(EventLoopGroup.class));
 *

      assertEquals("original:1234", b.authority());
    InternalNettyChannelBuilder.useNioTransport(builder);
  @Test


  }
        NegotiationType.TLS,
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,


    assertThat(e).hasMessageThat()
  @Test

        () -> builder.keepAliveTime(-1L, TimeUnit.HOURS));
      String overrideAuthority) throws Exception {
    assertThat(result).isNull();

  public void authorityIsReadable() throws Exception {
    assertThat(e).hasMessageThat().isEqualTo("keepalive timeout must be positive");
    NettyChannelBuilder builder = NettyChannelBuilder.forTarget(
    ManagedChannel b = builder.build();
    builder.eventLoopGroup(mock(EventLoopGroup.class));
        () -> builder.negotiationType(NegotiationType.TLS));
      @Override

    assertEquals("bad_authority", hostPort.host);
  }
        () -> builder.overrideAuthority("[invalidauthority"));

    assertEquals(1234, hostPort.port);
    SwapChannelCredentialsResult result = transportFactory.swapChannelCredentials(
  }
  @Test
        () -> NettyChannelBuilder.forAddress(address));

import java.net.InetSocketAddress;
    NettyChannelBuilder builder = NettyChannelBuilder.forTarget("fakeTarget");
  @Test
import static org.mockito.Mockito.mock;
        noSslContext, null);
    builder.assertEventLoopAndChannelType();
import java.util.concurrent.TimeUnit;
        .isEqualTo("Both EventLoopGroup and ChannelType should be provided or neither should be");
    NettyChannelBuilder builder = NettyChannelBuilder.forTarget("fakeTarget");


 * Unless required by applicable law or agreed to in writing, software
    NettyChannelBuilder builder = new NettyChannelBuilder(getTestSocketAddress())
    ProtocolNegotiator negotiator = NettyChannelBuilder.createProtocolNegotiatorByType(
      }
  }
        builder::assertEventLoopAndChannelType);
  }

  @Test
  private static SocketAddress getTestSocketAddress() {
    SslContext sslContext = mock(SslContext.class);
        getTestSocketAddress());
  }
}
    negotiator.close();
  @Test
 * limitations under the License.
  public void createProtocolNegotiatorByType_tlsWithAuthorityFallback() throws SSLException {
  }
  public void enableCheckAuthorityFailOverrideInvalidAuthority() {
        .disableCheckAuthority()
    builder.sslContext(null);
    NettyChannelBuilder builder = new NettyChannelBuilder(getTestSocketAddress());
  public void overrideAuthorityIsReadableForTarget() throws Exception {
  }
    negotiator.close();
  }
/*
  @Test
  public void useNioTransport_shouldNotFallBack() {
  }
  public void failInvalidAuthority() {
  @Test
  @Test
    ManagedChannel channel = builder.build();
  }

    Object unused = builder.overrideAuthority("[invalidauthority")
  }
  public void negativeKeepAliveTimeout() {
  }
  public void failOverrideInvalidAuthority() {
    NettyChannelBuilder builder = new NettyChannelBuilder(getTestSocketAddress());
  public void negativeKeepAliveTime() {
    NettyChannelBuilder builder = NettyChannelBuilder.forTarget("foo");
  @Test
  }

  @Test
    ProtocolNegotiator negotiator = NettyChannelBuilder.createProtocolNegotiatorByType(

    assertNotNull(negotiator);
    try {
import io.grpc.internal.ClientTransportFactory;
        .isEqualTo("Both EventLoopGroup and ChannelType should be provided or neither should be");
 * you may not use this file except in compliance with the License.
        .negotiationType(NegotiationType.PLAINTEXT)
        .enableCheckAuthority();
  }

    negotiator.close();
    IllegalStateException e = assertThrows(IllegalStateException.class,
    assertThat(result).isNotNull();
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
  public void disableCheckAuthorityAllowsInvalidAuthority() {
    assertEquals(false, executorPool.isInUse());
        .disableCheckAuthority();

    assertThat(e).hasMessageThat()

        mock(ChannelCredentials.class));
import org.junit.runner.RunWith;
  }

        () -> builder.negotiationType(NegotiationType.TLS));
    NettyChannelBuilder builder = NettyChannelBuilder.forTarget("fakeTarget");
 *     http://www.apache.org/licenses/LICENSE-2.0
        NegotiationType.PLAINTEXT_UPGRADE,

        return null;
        noSslContext, null);
 * distributed under the License is distributed on an "AS IS" BASIS,
    assertThrows(NullPointerException.class,
  @Test
    mc.shutdownNow();
  @Test
 * Copyright 2015 The gRPC Authors
  public void createProtocolNegotiatorByType_plaintext() {
    NettyChannelBuilder builder = NettyChannelBuilder.forAddress("original", 1234);
  @Test
      shutdown(b);


    assertEquals(true, executorPool.isInUse());
        getTestSocketAddress(), InsecureChannelCredentials.create());
    assertThat(e).hasMessageThat()
  @Test
  @Test
  @Test

  private void shutdown(ManagedChannel mc) throws Exception {
 */
  }
  public void failNegotiationTypeWithChannelCredentials_target() {
import java.net.SocketAddress;
    assertEquals(false, executorPool.isInUse());
        "fakeTarget", InsecureChannelCredentials.create());
import static com.google.common.truth.Truth.assertThat;
        () -> builder.overrideAuthority("[invalidauthority"));

        .buildTransportFactory();
  public void overrideAuthorityIsReadableForAddress() throws Exception {
    assertThat(e).hasMessageThat().isEqualTo("keepalive time must be positive");
  @Test
    NettyChannelBuilder builder = NettyChannelBuilder.forTarget("fakeTarget");
  }
    ClientTransportFactory transportFactory = builder.buildTransportFactory();

        () -> builder.keepAliveTimeout(-1L, TimeUnit.HOURS));
    assertTrue(mc.awaitTermination(1, TimeUnit.SECONDS));
  @Test
        NettyChannelCredentials.create(new PlaintextProtocolNegotiatorClientFactory()));
    overrideAuthorityIsReadableHelper(builder, "override:5678");
    @SuppressWarnings("AddressSelection") // We actually expect zero addresses!

    assertEquals(-1, hostPort.port);
        localSslContext, executorPool);
    builder.channelFactory(new ChannelFactory<Channel>() {
  public void overrideAuthorityIsReadableForSocketAddress() throws Exception {
    builder.channelType(LocalChannel.class, LocalAddress.class);
    NettyChannelBuilder builder = NettyChannelBuilder.forTarget("fakeTarget");
    }

        .isEqualTo("Cannot change security when using ChannelCredentials");
    assertTrue(negotiator instanceof ProtocolNegotiators.PlaintextProtocolNegotiator);
  @Test
    builder.assertEventLoopAndChannelType();
  }
  public void failIfSslContextIsNotClient() {
import io.netty.channel.local.LocalChannel;
  }
    builder.assertEventLoopAndChannelType();


    });
    builder.channelType(LocalChannel.class, LocalAddress.class);
    }
import static org.junit.Assert.assertEquals;
  public void assertEventLoopAndChannelType_onlyGroupProvided() {
    NettyChannelBuilder builder = new NettyChannelBuilder(getTestSocketAddress())
    // just check that the classes are the same, and that negotiator is not null.

import io.grpc.internal.ClientTransportFactory.SwapChannelCredentialsResult;
        .isEqualTo("Cannot change security when using ChannelCredentials");
import io.netty.handler.ssl.SslContext;


      shutdown(channel);
    } finally {
  }
import static org.junit.Assert.assertThrows;
    result = transportFactory.swapChannelCredentials(
  public void assertEventLoopAndChannelType_onlyFactoryProvided() {

    builder.overrideAuthority(overrideAuthority);
  }
  @Test
    NettyChannelBuilder builder = NettyChannelBuilder.forTarget("fakeTarget");
        builder::assertEventLoopAndChannelType);
  public void failNegotiationTypeWithChannelCredentials_socketAddress() {
      public Channel newChannel() {
    NettyChannelBuilder builder = NettyChannelBuilder.forAddress(
import static org.junit.Assert.assertNotNull;

    assertTrue(negotiator instanceof ProtocolNegotiators.PlaintextUpgradeProtocolNegotiator);
 * See the License for the specific language governing permissions and

    assertEquals("authority", hostPort.host);
    IllegalStateException e = assertThrows(IllegalStateException.class,
    assertThat(e).hasMessageThat()
  }
    assertThat(e).hasMessageThat().isEqualTo("Invalid host or port: invalid_authority 1234");
    NettyChannelBuilder builder = NettyChannelBuilder.forTarget("original:1234");



    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
    try {
  }
      assertEquals(overrideAuthority, channel.authority());
  @Test
  public void transportFactorySupportsNettyChannelCreds() {
        () -> NettyChannelBuilder.createProtocolNegotiatorByType(
  }
    IllegalStateException e = assertThrows(IllegalStateException.class,
 * Licensed under the Apache License, Version 2.0 (the "License");
  public void assertEventLoopAndChannelType_bothProvided() {
    ProtocolNegotiators.HostPort hostPort = ProtocolNegotiators.parseAuthority("bad_authority");
