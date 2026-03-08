    assertThat(defaultBossGroup.getClass().getName())
  }
import com.google.common.base.MoreObjects;
    assertEquals(userAgent, headers.get(GrpcUtil.USER_AGENT_KEY.name()).toString());
 * See the License for the specific language governing permissions and
    Status s = Status.CANCELLED.withDescription("msg");

import io.netty.channel.ChannelFactory;
        .isEqualTo("io.netty.channel.epoll.EpollSocketChannel");

        Utils.convertClientHeaders(
  }
    t = new Exception("msg");
  }
import io.netty.channel.embedded.EmbeddedChannel;
import io.grpc.Metadata;
    System.setProperty("io.netty.allocator.type", "pooled");

import io.grpc.InternalChannelz.SocketOptions;
import io.grpc.InternalChannelz;
    assertEquals(250, (int) socketOptions.soTimeoutMillis);
  @Test
  @SuppressWarnings("UndefinedEquals") // AsciiString.equals
    Class<? extends Channel> clientChannelType = Utils.DEFAULT_CLIENT_CHANNEL_TYPE;
    ByteBufAllocator unpooled2 = Utils.getByteBufAllocator(false);
    assertEquals("true", socketOptions.others.get("SO_KEEPALIVE"));
 * Copyright 2015 The gRPC Authors
  private static InternalChannelz.SocketOptions setAndValidateGeneric(Channel channel) {
    // 7 reserved headers, 1 user header
  public void channelOptionsTest_oio() {
import io.netty.handler.codec.http2.Http2Error;
    assertEquals(2 + 1, headers.size());
import static org.junit.Assert.assertNotEquals;
    EventLoopGroup defaultBossGroup = Utils.DEFAULT_BOSS_EVENT_LOOP_GROUP.create();
    Channel channel = new io.netty.channel.socket.oio.OioSocketChannel();
    assertNull(socketOptions.lingerSeconds);
    // Intentionally being explicit here rather than relying on any pre-defined lists of headers,
  @Test
    }
    assume().that(Utils.isEpollAvailable()).isTrue();
    // Test some arbitrarily chosen options with a non numeric values
            new AsciiString(userAgent));
 * Licensed under the Apache License, Version 2.0 (the "License");
      headers.add(entry.getKey(), entry.getValue());
 *
  }
    metaData.put(GrpcUtil.USER_AGENT_KEY, "to-be-removed");

import io.netty.buffer.ByteBufAllocator;

import java.nio.channels.UnresolvedAddressException;
    metaData.put(GrpcUtil.CONTENT_TYPE_KEY, "to-be-removed");

    defaultBossGroup.shutdownGracefully();
    assertEquals(7 + 1, headers.size());

    assertEquals(GrpcUtil.TE_TRAILERS, headers.get(GrpcUtil.TE_HEADER.name()).toString());
import io.netty.channel.socket.nio.NioSocketChannel;
    assume().that(Utils.isEpollAvailable()).isTrue();
    assertThat(channelFactory.toString())
import io.netty.handler.codec.http2.Http2Exception;
import io.netty.channel.EventLoopGroup;
    assertThat(clientChannelType.getName())
    assertEquals(userValue, headers.get(userKey.name()).toString());
    String method = "POST";
  public void channelOptionsTest_nio() {
 * You may obtain a copy of the License at
  }


        socketOptions.others.get(ChannelOption.WRITE_BUFFER_WATER_MARK.toString()));
    WriteBufferWaterMark writeBufWaterMark = new WriteBufferWaterMark(10, 20);
    InternalChannelz.SocketOptions socketOptions = Utils.getSocketOptions(channel);
import static com.google.common.truth.Truth.assertThat;
import io.netty.channel.WriteBufferWaterMark;
    channel.config().setOption(ChannelOption.WRITE_BUFFER_WATER_MARK, writeBufWaterMark);
    for (Map.Entry<CharSequence, CharSequence> entry : output) {
    assertEquals(Utils.CONTENT_TYPE_GRPC, headers.get(GrpcUtil.CONTENT_TYPE_KEY.name()));
    assertEquals(3, (int) socketOptions.lingerSeconds);
  @Test
    Channel channel = new EmbeddedChannel();
  @Test

  }
      headers.add(entry.getKey(), entry.getValue());
            new AsciiString(method),


            new AsciiString(authority),
    // 2 reserved headers, 1 user header
    ChannelFactory<? extends ServerChannel> channelFactory = Utils.DEFAULT_SERVER_CHANNEL_FACTORY;
    t = new ConnectTimeoutException("msg");

    DefaultHttp2Headers headers = new DefaultHttp2Headers();
  @Test
  public void maybeGetTcpUserTimeoutOption() {
  @Test
 */
    String scheme = "https";
  public void convertClientHeaders_sanitizes() {

  private final Metadata.Key<String> userKey =
    Throwable t;
    ByteBufAllocator heapAllocator = Utils.getByteBufAllocator(true);
}
        headers.get(GrpcUtil.CONTENT_TYPE_KEY.name()).toString());
  @Test
    assertThat(MoreObjects.firstNonNull(actual.getDescription(), ""))

  public void testStatusFromThrowable() {
    assertThat(defaultWorkerGroup.getClass().getName())
    DefaultHttp2Headers headers = new DefaultHttp2Headers();
import static org.junit.Assert.assertEquals;
    metaData.put(GrpcUtil.USER_AGENT_KEY, "to-be-removed");
    assertNotEquals(heapAllocator, directAllocator);
package io.grpc.netty;
    channel.config().setOption(ChannelOption.SO_LINGER, 3);
  }



            new AsciiString(scheme),
    metaData.put(userKey, userValue);

  public void channelOptionsTest_noLinger() {
    t = new UnresolvedAddressException();
    assertSame(s, Utils.statusFromThrowable(new Exception(s.asException())));
import io.netty.handler.codec.http2.DefaultHttp2Headers;
  public void defaultClientChannelType_whenEpollIsAvailable() {
    metaData.put(GrpcUtil.TE_HEADER, "to-be-removed");
import io.grpc.internal.GrpcUtil;
    assertThat(unpooled1.getClass().getName()).isNotEqualTo("UnpooledByteBufAllocator");

  }
import org.junit.Test;
import static org.junit.Assert.assertNull;
  }
/** Unit tests for {@link Utils}. */
  private static void assertStatusEquals(Status expected, Status actual) {

    assertStatusEquals(Status.UNAVAILABLE.withCause(t), Utils.statusFromThrowable(t));
    assertEquals(GrpcUtil.CONTENT_TYPE_GRPC,
    assertNull(channel.config().getOption(ChannelOption.SO_LINGER));
    SocketOptions socketOptions = setAndValidateGeneric(channel);

    assertThat(Utils.maybeGetTcpUserTimeoutOption()).isNotNull();

import static com.google.common.truth.TruthJUnit.assume;

    assertEquals(directAllocator, unpooled2);
  private final String userValue =  "user-value";
    // only applicable for OIO channels:
 *
    // Intentionally being explicit here rather than relying on any pre-defined lists of headers,
@RunWith(JUnit4.class)
import io.netty.channel.ChannelOption;
    Http2Headers output =
    String userAgent = "user-agent";
    String path = "//testService/test";
    ByteBufAllocator directAllocator = Utils.getByteBufAllocator(false);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    // Check the 3 reserved headers that are non pseudo
            metaData,
  public void testGetBufferAllocator() {
  @Test
    ByteBufAllocator unpooled1 = Utils.getByteBufAllocator(false);
  @Test

            new AsciiString(path),
    assume().that(Utils.isEpollAvailable()).isTrue();
import io.netty.channel.ServerChannel;
    System.setProperty("io.netty.allocator.type", "unpooled");
    for (Map.Entry<CharSequence, CharSequence> entry : output) {
    String authority = "authority";

  }
/*
import io.netty.channel.Channel;

import io.netty.channel.ConnectTimeoutException;
    assertStatusEquals(Status.INTERNAL.withCause(t), Utils.statusFromThrowable(t));
    metaData.put(userKey, userValue);
  @Test
        writeBufWaterMark.toString(),
import java.util.Map;
import io.netty.handler.codec.http2.Http2Headers;
    assertStatusEquals(Status.UNAVAILABLE.withCause(t), Utils.statusFromThrowable(t));
import org.junit.runner.RunWith;
    assertNull(socketOptions.soTimeoutMillis);
    // since the goal of this test is to validate the correctness of such lists in the first place.
    // Users can not create pseudo headers keys so no need to check for them here
        .isEqualTo("ReflectiveChannelFactory(EpollServerSocketChannel.class)");
  public void convertServerHeaders_sanitizes() {
  @SuppressWarnings("deprecation")
 * limitations under the License.
        .isEqualTo("io.netty.channel.epoll.EpollEventLoopGroup");
    Metadata metaData = new Metadata();
    InternalChannelz.SocketOptions socketOptions = Utils.getSocketOptions(channel);

import io.grpc.Status;

        .isEqualTo("io.netty.channel.epoll.EpollEventLoopGroup");
    // since the goal of this test is to validate the correctness of such lists in the first place.
import static org.junit.Assert.assertSame;
 * you may not use this file except in compliance with the License.
    metaData.put(GrpcUtil.CONTENT_TYPE_KEY, "to-be-removed");

      Metadata.Key.of("user-key", Metadata.ASCII_STRING_MARSHALLER);
  public void defaultServerChannelFactory_whenEpollIsAvailable() {
    // Check the user header is in tact
    SocketOptions socketOptions = setAndValidateGeneric(channel);
    channel.config().setOption(ChannelOption.SO_KEEPALIVE, true);

  }
 * distributed under the License is distributed on an "AS IS" BASIS,

        .contains(MoreObjects.firstNonNull(expected.getDescription(), ""));
    Http2Headers output = Utils.convertServerHeaders(metaData);
    assume().that(Utils.isEpollAvailable()).isTrue();
    }

  }
 *     http://www.apache.org/licenses/LICENSE-2.0
    return socketOptions;
import io.netty.util.AsciiString;
    assertEquals(expected.getCause(), actual.getCause());
    defaultWorkerGroup.shutdownGracefully();
    Metadata metaData = new Metadata();
    t = new Http2Exception(Http2Error.INTERNAL_ERROR, "msg");
public class UtilsTest {
 * Unless required by applicable law or agreed to in writing, software
  public void defaultEventLoopGroup_whenEpollIsAvailable() {
    assertEquals(
    channel.config().setOption(ChannelOption.SO_TIMEOUT, 250);
 *
  }
    assertStatusEquals(Status.UNKNOWN.withCause(t), Utils.statusFromThrowable(t));
  @Test
    metaData.put(GrpcUtil.TE_HEADER, "to-be-removed");
    EventLoopGroup defaultWorkerGroup = Utils.DEFAULT_WORKER_EVENT_LOOP_GROUP.create();
    assertEquals(expected.getCode(), actual.getCode());

import org.junit.runners.JUnit4;
    Channel channel = new NioSocketChannel();
