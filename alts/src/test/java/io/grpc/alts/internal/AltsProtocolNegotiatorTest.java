      throw new RuntimeException(caughtException);
import java.util.concurrent.LinkedBlockingQueue;
    byte[] receivedBytes = new byte[receivedLen1];

        @Override
import io.grpc.netty.NettyChannelBuilder;
                      if (!future.isSuccess()) {
    public boolean isInProgress() {
        serverHandshaker.createFrameProtector(serverFrameSize, channel.alloc());

  public void setup() throws Exception {

    ByteBuf unprotectedData = unprotectedAll.slice(settingsFrameLength, message.length());
    doHandshake();
  private CapturingGrpcHttp2ConnectionHandler capturingGrpcHandler() {
  }
    channel.flush();
    LazyChannel lazyFakeChannel = new LazyChannel(fakeChannelPool);
import io.grpc.SecurityLevel;

  @Test
    assertEquals(0, protector.flushes.get());
      Future<?> possiblyIgnoredError = channel.close();
        .isEqualTo("embedded");

  private final CapturingGrpcHttp2ConnectionHandler grpcHandler = capturingGrpcHandler();

    @Override
    @Override
      // If we are added to the pipeline, we need to remove ourselves.  The HTTP2 handler
  }
  private Throwable caughtException;
      this.next = checkNotNull(next, "next");
      flushes.incrementAndGet();
import io.netty.buffer.Unpooled;
    ChannelHandler uncaughtExceptionHandler =
        };
              public TsiPeer extractPeer() throws GeneralSecurityException {
 *     http://www.apache.org/licenses/LICENSE-2.0

import static org.junit.Assert.assertEquals;

      this.attrs = attrs;
      ctx.pipeline().replace(ctx.name(), /*newName= */ null, next);
    assertEquals(1, channel.outboundMessages().size());
                return mockedAltsContext;
import java.util.Collections;
                  new ChannelFutureListener() {
    done.get(5, TimeUnit.SECONDS);
        .isEqualTo(SecurityLevel.PRIVACY_AND_INTEGRITY);
    Http2Connection connection = new DefaultHttp2Connection(true);
    TsiHandshakerFactory handshakerFactory =
    int receivedLen1 = receivedData1.readableBytes();
import io.netty.handler.codec.http2.DefaultHttp2FrameReader;
import io.grpc.internal.GrpcAttributes;
  private final List<ReferenceCounted> references = new ArrayList<>();
    serverFrame = channel.alloc().buffer();


            };

    assertTrue(serverHandshaker.processBytesFromPeer(clientFrame));
 * Copyright 2018 The gRPC Authors
import io.grpc.Attributes;
        handshakerFactory, lazyFakeChannel)
    }
              .write(in)
          }
  @SuppressWarnings("unchecked") // List cast
    assertThat(AltsProtocolNegotiator.getAltsMaxConcurrentHandshakes(null))
  }
              public void write(ChannelHandlerContext ctx, Object msg, ChannelPromise promise)
      return delegate.isInProgress();
    assertFalse(serverHandshaker.isInProgress());
    serverHandshaker.getBytesToSendToPeer(serverFrame);
    @Override
    assertThat(grpcHandler.attrs.get(Grpc.TRANSPORT_ATTR_LOCAL_ADDR).toString())
  }

      delegate.getBytesToSendToPeer(bytes);
    unprotectedData.writerIndex(unprotectedBytes.length);
    assertEquals(message, unprotectedData.toString(UTF_8));
    assertThat(unprotectedBytes.length).isEqualTo(receivedBytes.length);
    int settingsFrameLength = 9;
  }
        .isEqualTo(AltsProtocolNegotiator.DEFAULT_ALTS_MAX_CONCURRENT_HANDSHAKES);
            new ChannelDuplexHandler() {
                    @Override
      protectors.add(protector);
    doHandshake();
                  });
    assertEquals(message.length(), writeCount.get());
import io.grpc.InternalChannelz;
        List<ByteBuf> unprotectedBufs, Consumer<ByteBuf> ctxWrite, ByteBufAllocator alloc)
      };
 *

        .pipeline()

import io.netty.channel.ChannelInboundHandlerAdapter;

import org.junit.runner.RunWith;
    // This should fit into one frame.
  }
    assertEquals(message, channel.<ByteBuf>readInbound().toString(UTF_8));
    ByteBuf receivedData1 = channel.readInbound();
    String message = "hello";
  }
      this.delegate = delegate;
import io.grpc.netty.InternalProtocolNegotiationEvent;
    assertTrue(serverHandshaker.processBytesFromPeer(clientFrame));
import io.netty.handler.codec.http2.DefaultHttp2FrameWriter;
 * you may not use this file except in compliance with the License.
      ByteBuf in = Unpooled.copiedBuffer(message, ix, 1, UTF_8);

    }
import io.netty.handler.codec.http2.Http2ConnectionDecoder;
    assertThat(AltsProtocolNegotiator.getAltsMaxConcurrentHandshakes("-10"))
  @Test
    @Override
    @Override
    @Override
    private TsiHandshakerFactory delegate;

import org.junit.After;
import io.netty.buffer.ByteBufAllocator;
  @Test
    ObjectPool<Channel> fakeChannelPool = new FixedObjectPool<Channel>(fakeChannel);
        .isEqualTo(AltsProtocolNegotiator.DEFAULT_ALTS_MAX_CONCURRENT_HANDSHAKES);
    }
    for (int ix = 0; ix < message.length(); ++ix) {
          return mockedTsiPeer;
    channel = new EmbeddedChannel(uncaughtExceptionHandler, handler);
    ChannelHandler handler = new KickNegotiationHandler(altsServerHandler);
    @Override
import java.util.ArrayList;
    ByteBuf serverFrame = channel.alloc().buffer();

      @SuppressWarnings("unused") // go/futurereturn-lsc

          }

      return delegate.extractPeer();
    Http2FrameWriter frameWriter = new DefaultHttp2FrameWriter();
        .newHandler(grpcHandler);
    ByteBuf clientFrame = channel.readOutbound();
    public TsiFrameProtector createFrameProtector(int maxFrameSize, ByteBufAllocator alloc) {
    private Attributes attrs;
  }
    // Protect the same message at the server.
    // We try our best to remove the HTTP2 handler as soon as possible, but just by constructing it
      return delegate.newHandshaker(authority, logger);
        };
import org.junit.Test;
    }
    }


          @Override
    done.get(5, TimeUnit.SECONDS);
    assertEquals(1, channel.inboundMessages().size());
          @Override
        }
    int serverFrameSize = 4096 * 2;

          channel

          @Override
  }
              }
          new InterceptingProtector(delegate.createFrameProtector(alloc));
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
        new ChannelDuplexHandler() {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  private final TsiHandshaker mockHandshaker =
  private void doHandshake() throws Exception {
    CompositeByteBuf unprotectedAll =
    public TsiFrameProtector createFrameProtector(ByteBufAllocator alloc) {
    // and not interfere with the handshake.
        },
                  new ChannelFutureListener() {

    serverHandshaker.getBytesToSendToPeer(serverFrame);
          }
 * You may obtain a copy of the License at
import static org.junit.Assert.assertFalse;
    @Override
 * Unless required by applicable law or agreed to in writing, software
    }

    assertEquals(message.length(), failures.get());
    doHandshake();
              .setPeerRpcVersions(RpcProtocolVersionsUtil.getRpcProtocolVersions())
import io.netty.util.ReferenceCountUtil;
  private final class CapturingGrpcHttp2ConnectionHandler extends GrpcHttp2ConnectionHandler {
import io.netty.channel.ChannelFutureListener;
          public void accept(ByteBuf buf) {
                  });
/*
      @SuppressWarnings("unused") // go/futurereturn-lsc
import io.grpc.ManagedChannel;
    assertThat(unprotectedBytes).isEqualTo(receivedBytes);
              @Override
import io.netty.handler.codec.http2.Http2ConnectionEncoder;

import io.netty.handler.codec.http2.DefaultHttp2Connection;
        Http2ConnectionDecoder decoder,
import java.util.concurrent.TimeUnit;

import io.grpc.alts.internal.AltsProtocolNegotiator.ServerAltsProtocolNegotiator;
          public void accept(ByteBuf buf) {
      ByteBuf in = Unpooled.copiedBuffer(message, ix, 1, UTF_8);
    // Capture the protected data written to the wire.
    channel.flush();
  @Test

          @Override
    }
    }

import java.nio.ByteBuffer;
import io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder;
        .isEqualTo("embedded");
    receivedData1.readBytes(receivedBytes, 0, receivedLen1);
        new Consumer<ByteBuf>() {
        Attributes attrs,
                      if (future.isSuccess()) {
    // Get the server response handshake frames.
            return new DelegatingTsiHandshaker(super.newHandshaker(authority, logger)) {
    }

  private EmbeddedChannel channel;


      @SuppressWarnings("unused") // go/futurereturn-lsc
    }
    TsiFrameProtector serverProtector =
        new DefaultHttp2ConnectionEncoder(connection, frameWriter);
  @After
import io.grpc.alts.internal.TsiPeer.Property;

    }
import io.netty.handler.codec.http2.Http2Settings;

      ReferenceCountUtil.safeRelease(reference);
      return protector;
  public void protectShouldRoundtrip() throws Exception {
              }
      return protector;
import io.grpc.internal.ObjectPool;
                    }
      channel.pipeline().remove(this);
    assertThat(grpcHandler.attrs.get(Grpc.TRANSPORT_ATTR_REMOTE_ADDR).toString())
    // Netty Boilerplate.  We don't really need any of this, but there is a tight coupling
  }
 * See the License for the specific language governing permissions and
    Future<?> done = channel.write(in);
    private CapturingGrpcHttp2ConnectionHandler(
    }
  private static final class KickNegotiationHandler extends ChannelInboundHandlerAdapter {
  /** Kicks off negotiation of the server. */

    // Ensure that both sides have confirmed that the handshake has completed.
    }
    @Override
      Future<?> possiblyIgnoredError =
          new InterceptingProtector(delegate.createFrameProtector(maxFrameSize, alloc));
    // Write the message 1 character at a time. The message should be buffered
      delegate.close();
        @SuppressWarnings("UnusedVariable") InternalChannelz.Security securityInfo) {
        new DelegatingTsiHandshakerFactory(FakeTsiHandshaker.clientHandshakerFactory()) {
  private static class DelegatingTsiHandshakerFactory implements TsiHandshakerFactory {
    private final ChannelHandler next;
    // between an Http2ConnectionHandler and its dependencies.
              }
import static org.junit.Assert.assertNotNull;
                        writeCount.incrementAndGet();
import java.util.List;
              @Override
import io.netty.util.ReferenceCounted;
    }
  private class DelegatingTsiHandshaker implements TsiHandshaker {
    done = channel.write(Unpooled.EMPTY_BUFFER);
    final AtomicReference<ByteBuf> newlyProtectedData = new AtomicReference<>();

        Http2ConnectionEncoder encoder,
    Arrays.fill(unprotectedBytes, (byte) 7);
    private final TsiFrameProtector delegate;
    public TsiHandshaker newHandshaker(String authority, ChannelLogger logger) {
import java.security.GeneralSecurityException;

      InterceptingProtector protector =


import io.netty.buffer.ByteBuf;

    channel.writeInbound(newlyProtectedData.get());
        public Object extractPeerObject() {

import io.netty.handler.codec.http2.Http2FrameReader;
    if (caughtException != null) {
    @Override
        new CompositeByteBuf(channel.alloc(), false, unprotected.size() + 1, unprotected);

  public void getAltsMaxConcurrentHandshakes_envVariableNegative() throws Exception {
package io.grpc.alts.internal;
import java.util.concurrent.atomic.AtomicReference;
    }

              .addListener(
 * distributed under the License is distributed on an "AS IS" BASIS,
    DelegatingTsiHandshakerFactory(TsiHandshakerFactory delegate) {
              @Override
import io.grpc.alts.internal.AltsProtocolNegotiator.LazyChannel;
  private final LinkedBlockingQueue<InterceptingProtector> protectors = new LinkedBlockingQueue<>();
import io.grpc.internal.FixedObjectPool;

  @Before
        },
    channel.flushInbound();
import io.netty.channel.ChannelDuplexHandler;
                      }
    @Override
import io.netty.handler.codec.http2.Http2Connection;

        new Consumer<ByteBuf>() {
import static com.google.common.truth.Truth.assertThat;
      return delegate.extractPeerObject();

import io.grpc.netty.GrpcHttp2ConnectionHandler;
import java.util.concurrent.atomic.AtomicInteger;
    // a settings frame is written (and an HTTP2 preface).  This is hard coded into Netty, so we
  private TsiPeer mockedTsiPeer = new TsiPeer(Collections.<Property<?>>emptyList());
    }
  }
        throws GeneralSecurityException {
                    @Override
    @Override

      new AltsInternalContext(
        Collections.singletonList(unprotectedData),
  }

    }
import org.junit.runners.JUnit4;

    return new CapturingGrpcHttp2ConnectionHandler(decoder, encoder, new Http2Settings());
      delegate.unprotect(in, out, alloc);
    InterceptingProtector(TsiFrameProtector delegate) {
        Collections.singletonList(unprotectedData),
    // Perform handshake.
    doHandshake();
    assertEquals(1, channel.inboundMessages().size());
    // Read the protected message at the client and verify that it matches the original message.
    assertThat(AltsProtocolNegotiator.getAltsMaxConcurrentHandshakes("10")).isEqualTo(10);
import io.netty.channel.ChannelFuture;
import static com.google.common.base.Preconditions.checkNotNull;

    public boolean processBytesFromPeer(ByteBuffer bytes) throws GeneralSecurityException {
    public Object extractPeerObject() throws GeneralSecurityException {
import io.grpc.Channel;
import java.util.Arrays;
    // have to remove it here.  See {@code Http2ConnectionHandler.PrefaceDecode.sendPreface}.
    public TsiPeer extractPeer() throws GeneralSecurityException {

    channel
  public void handshakeShouldBeSuccessful() throws Exception {
      delegate.destroy();
    String message = "hello";
import io.grpc.alts.internal.TsiFrameProtector.Consumer;
  @Test
    Http2FrameReader frameReader = new DefaultHttp2FrameReader(false);
    assertThat(AltsProtocolNegotiator.getAltsMaxConcurrentHandshakes("not-a-number"))

}
        .isEqualTo(mockedAltsContext);

        throws GeneralSecurityException {
      protectors.add(protector);

import io.grpc.internal.TestUtils.NoopChannelLogger;
  @Test
    if (channel != null) {

    }
  }
    doHandshake();
    final AtomicInteger flushes = new AtomicInteger();
    }
    doHandshake();
    TsiFrameProtector serverProtector = serverHandshaker.createFrameProtector(channel.alloc());
    assertEquals(1, channel.outboundMessages().size());
  private static class InterceptingProtector implements TsiFrameProtector {
    KickNegotiationHandler(ChannelHandler next) {
    public void close() {
    assertThat(grpcHandler.attrs.get(AltsProtocolNegotiator.TSI_PEER_KEY)).isEqualTo(mockedTsiPeer);

  public void doNotFlushEmptyBuffer() throws Exception {
    public void destroy() {
    assertEquals(1, channel.outboundMessages().size());
              .build());


  }

    ByteBuf unprotectedData = Unpooled.wrappedBuffer(unprotectedBytes);
import io.netty.channel.ChannelPromise;
    // On real server, WBAEH fires default ProtocolNegotiationEvent. KickNH provides this behavior.
    // Capture the client frame and add to the server.
import io.netty.channel.embedded.EmbeddedChannel;

    DefaultHttp2ConnectionEncoder encoder =
            caughtException = cause;
        new DefaultHttp2ConnectionDecoder(connection, encoder, frameReader);

      this.delegate = delegate;

                      }
    }
    @Override
    assertEquals(1, protector.flushes.get());
        channel.alloc());
    clientFrame = channel.readOutbound();
  private AltsInternalContext mockedAltsContext =
          public TsiHandshaker newHandshaker(String authority, ChannelLogger logger) {
import java.util.concurrent.Future;
    List<ByteBuf> unprotected = new ArrayList<>();


        .addFirst(
  }
    DefaultHttp2ConnectionDecoder decoder =
/** Tests for {@link AltsProtocolNegotiator}. */

    @Override
    // Capture the next client frame and add to the server.
    }
  @Test
    // Write the message 1 character at a time.
                throw new Exception("Fake exception");
        public TsiPeer extractPeer() {
        channel.alloc());
  public void getAltsMaxConcurrentHandshakes_envVariableNotANumber() throws Exception {
    InterceptingProtector protector = protectors.poll();
    public void getBytesToSendToPeer(ByteBuffer bytes) throws GeneralSecurityException {
    DelegatingTsiHandshaker(TsiHandshaker delegate) {

import io.netty.handler.codec.http2.Http2FrameWriter;
          channel
                    public void operationComplete(ChannelFuture future) throws Exception {
    ManagedChannel fakeChannel = NettyChannelBuilder.forTarget("localhost:8080").build();
    // We use a server frameprotector with twice the standard frame size.
          public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception {

          return mockedAltsContext;
import static java.nio.charset.StandardCharsets.UTF_8;
    final AtomicInteger failures = new AtomicInteger();
    // Get the server response handshake frames.
  @Test

      delegate.protectFlush(unprotectedBufs, ctxWrite, alloc);
 *
    public void handleProtocolNegotiationCompleted(
  }
      Future<?> possiblyIgnoredError =
            super.exceptionCaught(ctx, cause);

import io.grpc.ChannelLogger;
      InterceptingProtector protector =
                  throws Exception {
  public void teardown() throws Exception {
    ChannelHandler altsServerHandler = new ServerAltsProtocolNegotiator(
                        failures.incrementAndGet();
    }
        }
    }
    assertEquals(1, protector.flushes.get());
    assertNotNull(grpcHandler.attrs);
import io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder;
      ctx.pipeline().fireUserEventTriggered(InternalProtocolNegotiationEvent.getDefault());
  public void peerPropagated() throws Exception {
    public void protectFlush(

      return delegate.processBytesFromPeer(bytes);

    String message = "hello";
  private final NettyTsiHandshaker serverHandshaker = new NettyTsiHandshaker(mockHandshaker);
  }
            newlyProtectedData.set(buf);
    // Protect the message on the server.

    final AtomicInteger writeCount = new AtomicInteger();
          }
            channel.writeInbound(buf);
  public void flushShouldFailAllPromises() throws Exception {
    private final TsiHandshaker delegate;
    }
import io.netty.channel.ChannelHandlerContext;
    channel.writeInbound(serverFrame);
    serverProtector.unprotect(protectedData, (List<Object>) (List<?>) unprotected, channel.alloc());
 * limitations under the License.
    ByteBuf in = Unpooled.copiedBuffer(message, UTF_8);
import io.netty.channel.ChannelHandler;
import io.grpc.Grpc;
      super.handlerAdded(ctx);
                return mockedTsiPeer;

    serverProtector.protectFlush(
    // Read the protected message at the client and verify that it matches the original message.
    ByteBuf protectedData = channel.readOutbound();
  }
    // Verify that the promises fail.
      this.delegate = delegate;
    public void handlerAdded(ChannelHandlerContext ctx) throws Exception {

    channel.flush();

 */
                    public void operationComplete(ChannelFuture future) throws Exception {
          HandshakerResult.newBuilder()
              public Object extractPeerObject() throws GeneralSecurityException {

        .isEqualTo(AltsProtocolNegotiator.DEFAULT_ALTS_MAX_CONCURRENT_HANDSHAKES);
@SuppressWarnings("FutureReturnValueIgnored")
    serverProtector.protectFlush(
  public void getAltsMaxConcurrentHandshakes_success() throws Exception {

@RunWith(JUnit4.class)
    assertEquals(1, protectors.size());

  public void getAltsMaxConcurrentHandshakes_envVariableNotSet() throws Exception {
            ctx.close();
              .write(in)
import static org.junit.Assert.assertTrue;

  @Test
    for (int ix = 0; ix < message.length(); ++ix) {
              .addListener(
      new DelegatingTsiHandshaker(FakeTsiHandshaker.newFakeHandshakerServer()) {
        @Override
  }
      super(null, decoder, encoder, initialSettings, new NoopChannelLogger());
    byte[] unprotectedBytes = new byte[serverFrameSize - 500];
import io.netty.buffer.CompositeByteBuf;
        Http2Settings initialSettings) {
                    }
    public void unprotect(ByteBuf in, List<Object> out, ByteBufAllocator alloc)
    channel.writeInbound(serverFrame);
            });
  @Test
    assertThat(grpcHandler.attrs.get(AltsProtocolNegotiator.AUTH_CONTEXT_KEY))
    for (ReferenceCounted reference : references) {
    channel.flush();
import org.junit.Before;
public class AltsProtocolNegotiatorTest {
    // Read the protected message at the server and verify it matches the original message.
    assertThat(grpcHandler.attrs.get(GrpcAttributes.ATTR_SECURITY_LEVEL))
  public void unprotectLargeIncomingFrame() throws Exception {
