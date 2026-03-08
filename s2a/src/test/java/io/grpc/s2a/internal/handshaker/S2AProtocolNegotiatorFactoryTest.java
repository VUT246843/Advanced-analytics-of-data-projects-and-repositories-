        @Override
  @Test
        Http2ConnectionDecoder decoder,

    assertThat(S2AProtocolNegotiatorFactory.S2AProtocolNegotiator.getHostNameFromAuthority(null))
        new S2AProtocolNegotiatorFactory.BufferReadsHandler();
 * limitations under the License.
  private ObjectPool<Channel> channelPool;
    ObjectPool<Channel> pool =
  @Test
    clientNegotiator.close();
 * you may not use this file except in compliance with the License.
 *     http://www.apache.org/licenses/LICENSE-2.0

          } catch (IOException e) {
  private static class FakeChannelPool implements ObjectPool<Channel> {
    public Channel returnObject(Object object) {
 * distributed under the License is distributed on an "AS IS" BASIS,
 * You may obtain a copy of the License at
  /** A {@code GrpcHttp2ConnectionHandler} that does nothing. */
import io.grpc.ServerBuilder;
    private final Channel mockChannel = mock(Channel.class);
  private String authority;
      throws Exception {
    assertThat(

  }
      return new StreamObserver<SessionReq>() {
    }
      if (cachedChannel == null) {

    }
  public void handlerRemoved_success() throws Exception {

    private FakeConnectionHandler(
    channelPool = new FakeChannelPool();
        }
  /** An S2A server that handles GetTlsConfiguration request. */
                    "localhost:8080", InsecureChannelCredentials.create()));
            .setDefault(Optional.class, Optional.empty());
    private @Nullable Channel cachedChannel = null;
        public void onNext(SessionReq req) {
  public void createProtocolNegotiator_nullArgument() throws Exception {
    }
import io.netty.handler.codec.http2.Http2Settings;
import static com.google.common.truth.Truth.assertThat;
      }
import org.junit.runner.RunWith;
  private GrpcHttp2ConnectionHandler fakeConnectionHandler;
  public void closeProtocolNegotiator_verifyProtocolNegotiatorIsClosedOnClientSide()
  private static final S2AIdentity LOCAL_IDENTITY = S2AIdentity.fromSpiffeId("local identity");
      return null;
      cachedChannel = null;
    channel.writeInbound("message3");
public class S2AProtocolNegotiatorFactoryTest {
import io.grpc.s2a.internal.handshaker.S2AIdentity;
    private static final Http2ConnectionDecoder DECODER = mock(Http2ConnectionDecoder.class);

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

  public void s2aProtocolNegotiator_getHostNameOnNull_returnsNull() throws Exception {
  @Before
  }

  private Server fakeS2AServer;
      return authority;
import org.junit.runners.JUnit4;
    assertThat(handler2.getReads()).hasSize(3);
          try {
    private final String authority;
/** Unit tests for {@link S2AProtocolNegotiatorFactory}. */
    InternalProtocolNegotiator.ClientFactory clientFactory =
      return cachedChannel;

        S2AProtocolNegotiatorFactory.createClientFactory(LOCAL_IDENTITY, channelPool, null);
    assertThat(clientNegotiator).isInstanceOf(S2AProtocolNegotiator.class);

 * Licensed under the Apache License, Version 2.0 (the "License");
 *
import io.netty.handler.codec.http2.Http2ConnectionDecoder;
import io.grpc.netty.InternalProtocolNegotiator;
import io.netty.handler.codec.http2.Http2ConnectionEncoder;
  @Test
    assertThat(clientFactory.getDefaultPort()).isEqualTo(S2AProtocolNegotiatorFactory.DEFAULT_PORT);
            S2AProtocolNegotiatorFactory.S2AProtocolNegotiator.getHostNameFromAuthority(
        S2AProtocolNegotiatorFactory.createClientFactory(LOCAL_IDENTITY, channelPool, null);
      assertThat(object).isSameInstanceAs(mockChannel);
  @Test



package io.grpc.s2a.internal.handshaker;

          }

  private static class S2AServiceImpl extends S2AServiceGrpc.S2AServiceImplBase {
    public String getAuthority() {
import io.grpc.s2a.internal.handshaker.S2AProtocolNegotiatorFactory.S2AProtocolNegotiator;
import com.google.s2a.proto.v2.SessionReq;
import io.grpc.netty.InternalProtocolNegotiator.ProtocolNegotiator;
    NullPointerTester tester =
    ((ChannelDuplexHandler) channelHandler).userEventTriggered(mockChannelHandlerContext, "event");
    private static final Http2ConnectionEncoder ENCODER = mock(Http2ConnectionEncoder.class);
        String authority) {
    @Override
        @Override
import com.google.s2a.proto.v2.SessionResp;
      throws Exception {
      return (cachedChannel != null);
  private static class FakeConnectionHandler extends GrpcHttp2ConnectionHandler {
import org.junit.Test;
  public void createChannelHandler_addHandlerToMockContext() throws Exception {
    EmbeddedChannel channel = new EmbeddedChannel(handler1, handler2);
        new S2AProtocolNegotiatorFactory.BufferReadsHandler();
import java.io.IOException;
        .isEqualTo("hostname");
import io.netty.channel.ChannelHandlerContext;
    private static final Http2Settings SETTINGS = new Http2Settings();
      super(channelUnused, decoder, encoder, initialSettings, new NoopChannelLogger());
      throws Exception {
    S2AProtocolNegotiatorFactory.BufferReadsHandler handler1 =

import io.netty.util.AsciiString;

  }
      this.authority = authority;
/*
import io.grpc.internal.TestUtils.NoopChannelLogger;
            .setDefault(ObjectPool.class, pool)
    assertThat(((FakeChannelPool) channelPool).isChannelCached()).isFalse();
import io.grpc.benchmarks.Utils;
  @Test
  public void createProtocolNegotiatorFactory_nullArgument() throws Exception {
 * See the License for the specific language governing permissions and
  }
        cachedChannel = mockChannel;
    tester.testStaticMethods(S2AProtocolNegotiator.class, Visibility.PACKAGE);
    NullPointerTester tester = new NullPointerTester().setDefault(Optional.class, Optional.empty());
    ProtocolNegotiator clientNegotiator = clientFactory.newNegotiator();
        public void onError(Throwable t) {}

    port = Utils.pickUnusedPort();
  }
    ProtocolNegotiator clientNegotiator =
  public void tearDown() {


      };
    assertThat(handler2.getReads()).isEmpty();
                S2AHandshakerServiceChannel.getChannelResource(
            SharedResourcePool.forResource(
}    fakeS2AServer.shutdown();


import io.netty.channel.ChannelHandler;
    channel.writeInbound("message1");
  }

        @Override
import com.google.s2a.proto.v2.S2AServiceGrpc;
    InternalProtocolNegotiator.ClientFactory clientFactory =
        S2AProtocolNegotiatorFactory.S2AProtocolNegotiator.createForClient(
    static FakeConnectionHandler create(String authority) {
    }
        new NullPointerTester()

  @After
import java.util.Optional;
    assertThat(clientNegotiator.scheme()).isEqualTo(AsciiString.of("https"));
        S2AProtocolNegotiatorFactory.createClientFactory(LOCAL_IDENTITY, channelPool, null);
 * Copyright 2024 The gRPC Authors
                "hostname:80"))
  @Test
import io.netty.channel.ChannelDuplexHandler;
    assertThat(handler1.getReads()).hasSize(3);
  }
 *

import io.netty.channel.ChannelPromise;
import com.google.common.testing.NullPointerTester;
  @Test
import io.grpc.InsecureChannelCredentials;
  }
    @Override
import io.grpc.internal.ObjectPool;
import static org.mockito.Mockito.verify;
    public boolean isChannelCached() {
  public void createProtocolNegotiatorFactory_buildsAnS2AProtocolNegotiatorOnClientSide_succeeds()
    public Channel getObject() {
import org.junit.Before;
import static org.mockito.Mockito.mock;

            responseObserver.onNext(writer.handleResponse(req));
  private final ChannelHandlerContext mockChannelHandlerContext = mock(ChannelHandlerContext.class);
  }
    authority = "localhost:" + port;
        Http2Settings initialSettings,


    public StreamObserver<SessionReq> setUpSession(StreamObserver<SessionResp> responseObserver) {

import io.grpc.Server;
        Http2ConnectionEncoder encoder,
    @Override
import io.netty.channel.embedded.EmbeddedChannel;


  }
@RunWith(JUnit4.class)

  public void setUp() throws Exception {
    S2AProtocolNegotiatorFactory.BufferReadsHandler handler2 =
  public void createProtocolNegotiatorFactory_getsDefaultPort_succeeds() throws Exception {
    channel.writeInbound("message2");

  public void s2aProtocolNegotiator_getHostNameOnValidAuthority_returnsValidHostname()
 *
    tester.testStaticMethods(S2AProtocolNegotiatorFactory.class, Visibility.PUBLIC);
  @Test

  }
    @Override
    static final FakeWriter writer = new FakeWriter();
import com.google.common.testing.NullPointerTester.Visibility;
    fakeS2AServer = ServerBuilder.forPort(port).addService(new S2AServiceImpl()).build();
    }
        .isNull();
  }
      return new FakeConnectionHandler(null, DECODER, ENCODER, SETTINGS, authority);
    ProtocolNegotiator clientNegotiator = clientFactory.newNegotiator();
    fakeS2AServer.start();
        ChannelPromise channelUnused,
import io.grpc.stub.StreamObserver;
    fakeConnectionHandler = FakeConnectionHandler.create(authority);
            responseObserver.onError(e);
import org.checkerframework.checker.nullness.qual.Nullable;
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.s2a.internal.channel.S2AHandshakerServiceChannel;
  }
    }
import io.grpc.internal.SharedResourcePool;

    channel.pipeline().remove(handler1);
            channelPool, LOCAL_IDENTITY, null);
    }
import io.grpc.Channel;
 */
  private int port;
    InternalProtocolNegotiator.ClientFactory clientFactory =
  @Test

    ChannelHandler channelHandler = clientNegotiator.newHandler(fakeConnectionHandler);
import org.junit.After;
        public void onCompleted() {}

import io.grpc.netty.GrpcHttp2ConnectionHandler;
    verify(mockChannelHandlerContext).fireUserEventTriggered("event");
  }
