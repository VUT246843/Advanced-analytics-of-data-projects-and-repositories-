                    any(ChannelPromise.class));
    // first GO_AWAY sent
import io.netty.handler.codec.http2.Http2Error;
    verify(spyKeepAliveManager, never()).onTransportTermination();
        .path(new AsciiString("/foo/bar"));
  @Rule
    return stream;
  public void keepAliveEnforcer_noticesActive() throws Exception {
 * You may obtain a copy of the License at
import static io.grpc.netty.Utils.TE_HEADER;
    verifyWrite().writeGoAway(

    fakeClock().forwardNanos(maxConnectionAgeInNanos);
        isA(ByteBuf.class), any(ChannelPromise.class));

            eq(responseHeaders),
    RuntimeException e = new RuntimeException("Fake Exception");
  @Test
    // ping sent
        streamId += 2;
    channelRead(grpcDataFrame(STREAM_ID, false, contentAsArray()));
    channelRead(pingFrame(/*ack=*/ true , NettyServerHandler.GRACEFUL_SHUTDOWN_PING));
            eq(STREAM_ID),
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Test
    // channel closed

    ArgumentCaptor<NettyServerStream> streamCaptor =
  public void headersWithErrAndEndStreamReturnErrorButNotThrowNpe() throws Exception {
  public void maxConnectionAge_goAwaySent_pingTimeout() throws Exception {


  @Test
  }
    maxConnectionIdleInNanos = TimeUnit.MINUTES.toNanos(30L);
    verifyWrite().writePing(

            public Void answer(InvocationOnMock invocation) throws Throwable {
import org.junit.rules.DisableOnDebug;

    Http2Headers responseHeaders = new DefaultHttp2Headers()
    manualSetUp();
  }
    ArgumentCaptor<NettyServerStream> streamCaptor =
        .set(CONTENT_TYPE_HEADER, CONTENT_TYPE_GRPC)
    maxRstCount = 10;
    channelRead(Http2CodecUtil.connectionPrefaceBuf());
    assertEquals("my custom description", actualHeaders.get(InternalStatus.MESSAGE_KEY.name()));
    assertFalse(channel().isOpen());
    assertTrue(channel().isOpen());
  }
    // ping sent
    // channel not closed yet
/*
    manualSetUp();
  }
    verifyWrite(never()).writeGoAway(
    createStream();

        eq(ctx()), eq(false), eq(0x97ACEF001L), any(ChannelPromise.class));
  private static final AsciiString HTTP_FAKE_METHOD = AsciiString.of("FAKE");
    channelRead(pingFrame(true /* isAck */, 0x97ACEF001L));

    maxHeaderListSize = 123;
        eq(ctx()), eq(false), eq(0x97ACEF001L), any(ChannelPromise.class));
  private ServerStreamTracer.Factory streamTracerFactory;
    // first GO_AWAY sent
        .set(InternalStatus.MESSAGE_KEY.name(), "Expected path to start with /: foo/bar")
    assertTrue(channel().isOpen());
  }
    verify(streamListener).closed(captor.capture());
        .method(HTTP_METHOD)
    for (int i = 0; i < KeepAliveEnforcer.MAX_PING_STRIKES + 1; i++) {
  @Test
        .set(TE_HEADER, TE_TRAILERS)

              StreamListener.MessageProducer producer =
        .method(HTTP_METHOD)
    channelRead(headersFrame);
import java.nio.channels.ClosedChannelException;
        eq(ctx()), eq(false), eq(0x97ACEF001L), any(ChannelPromise.class));
        any(ChannelPromise.class));
  public final MockitoRule mocks = MockitoJUnit.rule();
  public void noGoAwaySentBeforeMaxConnectionIdleReached() throws Exception {
        eq(ctx()), eq(Integer.MAX_VALUE), eq(Http2Error.NO_ERROR.code()), any(ByteBuf.class),
import io.netty.handler.codec.http2.DefaultHttp2Headers;
import io.netty.buffer.ByteBuf;

  }
    verifyWrite().writeGoAway(eq(ctx()), eq(0), eq(Http2Error.NO_ERROR.code()),
    createStream();
        softLimitHeaderListSize,
    fakeClock().forwardNanos(TimeUnit.SECONDS.toNanos(10));
import static org.mockito.ArgumentMatchers.isA;


    verify(streamListener).halfClosed();
import java.util.List;
  public void secondGracefulCloseIsSafe() throws Exception {
        eq(ctx()), eq(STREAM_ID), eq(Http2Error.NO_ERROR.code()), any(ByteBuf.class),
    fakeClock().forwardTime(20, TimeUnit.MINUTES);

        eq(false),
      fakeClock().forwardNanos(maxRstPeriodNanos - rpcTimeNanos * burstSize + 1);
    verifyWrite(never()).writeGoAway(eq(ctx()), eq(STREAM_ID),
  private long permitKeepAliveTimeInNanos = 0;
import static io.grpc.internal.GrpcUtil.DEFAULT_SERVER_KEEPALIVE_TIMEOUT_NANOS;
  }
    verifyWrite().writeGoAway(

        maxConnectionIdleInNanos,
        .messagesAvailable(any(StreamListener.MessageProducer.class));
        eq(ctx()), eq(0), eq(Http2Error.NO_ERROR.code()), any(ByteBuf.class),
    manualSetUp();
        any(Metadata.class));
  public void inboundDataShouldForwardToStreamListener() throws Exception {
        .set(InternalStatus.CODE_KEY.name(), String.valueOf(Code.UNIMPLEMENTED.value()))
    keepAliveTimeoutInNanos = 456L /* nanoseconds */;
    }
    verifyWrite().writePing(
    for (int i = 0; i < KeepAliveEnforcer.MAX_PING_STRIKES + 1; i++) {
    verifyWrite(never()).writeGoAway(eq(ctx()), eq(STREAM_ID),
    }
import io.grpc.StreamTracer;
            @Override
        .set(InternalStatus.MESSAGE_KEY.name(), "Content-Type is missing from the request")
        .thenAnswer((args) -> new TestServerStreamTracer());
  public void clientHalfCloseShouldForwardToStreamListener() throws Exception {

  public void maxConnectionIdle_goAwaySent_pingAck() throws Exception {
import static io.grpc.netty.NettyServerBuilder.MAX_RST_COUNT_DISABLED;
import static org.junit.Assert.assertTrue;
import java.util.Arrays;
    permitKeepAliveWithoutCalls = false;


  @Test
    verify(transportListener, never()).transportReady(any(Attributes.class));
    channel().releaseOutbound();
    fakeClock().forwardTime(10, TimeUnit.SECONDS);

        .set(InternalStatus.CODE_KEY.name(), String.valueOf(Code.INTERNAL.value()))
    if (stream == null) {
        any(ChannelPromise.class));
        maxConnectionAgeGraceInNanos,
    verifyWrite(never()).writeGoAway(
            eq(STREAM_ID),
  public void keepAliveEnforcer_noticesInactive() throws Exception {
        eq(ctx()), eq(0), eq(Http2Error.NO_ERROR.code()), any(ByteBuf.class),
    channelRead(pingFrame(true /* isAck */, 0xDEADL)); // irrelevant ping Ack
    verify(spyKeepAliveManager, times(3)).onDataReceived();
    channelRead(rstStreamFrame(STREAM_ID, (int) Http2Error.CANCEL.code()));
    // Verify the stream was closed.
    ByteBuf serializedSettings = serializeSettings(new Http2Settings());
    verifyWrite().writePing(
    channelRead(emptyGrpcFrame(STREAM_ID, true));
    keepAliveTimeInNanos = 123L /* nanoseconds */;
 *
            eq(STREAM_ID),
            eq(false),
    keepAliveTimeoutInNanos = TimeUnit.MINUTES.toNanos(30L);
        eq(ctx()), eq(Integer.MAX_VALUE), eq(Http2Error.NO_ERROR.code()), any(ByteBuf.class),
    assertTrue(channel().isOpen());
import static io.grpc.internal.GrpcUtil.DEFAULT_MAX_MESSAGE_SIZE;
    // second GO_AWAY sent
        .set(CONTENT_TYPE_HEADER, CONTENT_TYPE_GRPC);
    verifyWrite(never())
    manualSetUp();
    @Override

    }
    manualSetUp();
  }
            eq(ctx()),
    fakeClock().forwardTime(2, TimeUnit.MILLISECONDS);
    assertTrue(channel().isOpen());
  public void headersWithConnectionHeaderShouldFail() throws Exception {

  protected void makeStream() throws Exception {
        .writeHeaders(
        .path(new AsciiString("/foo/bar"));
  private int maxConcurrentStreams = Integer.MAX_VALUE;
    verify(spyKeepAliveManager).onDataReceived();
import io.grpc.internal.GrpcUtil;
        .set(TE_HEADER, TE_TRAILERS)
  @Test
  @Test
            eq(0),
  public void streamTracerCreated() throws Exception {
  }
            eq(responseHeaders),
    verifyWrite().writeGoAway(

  @Test

    // Send a frame and verify that it was written.
import org.junit.runner.RunWith;
    channelRead(rstStreamFrame(STREAM_ID, (int) Http2Error.CANCEL.code()));
    for (int period = 0; period < 3; period++) {
    maxConnectionAgeGraceInNanos = TimeUnit.MINUTES.toNanos(30L);
    verifyNoMoreInteractions(streamListener);
import static org.mockito.Mockito.when;
    // ping sent
  @Test
            eq(0),
        any(ChannelPromise.class));
    manualSetUp();

        .thenAnswer((args) -> new TestServerStreamTracer());

    channelRead(headersFrame);
    when(streamTracerFactory.newServerStreamTracer(anyString(), any(Metadata.class)))

        isA(ChannelPromise.class));
    Truth.assertThat(streamCaptor.getValue().getAuthority()).isEqualTo("example.com");
  public void headersWithInvalidMethodShouldFail() throws Exception {
    for (int i = 0; i < 10; i++) {
import static org.mockito.ArgumentMatchers.anyString;
  private NettyServerStream stream;
    }
  }
  public void cancelWithNotify_shouldSendHeaders() throws Exception {
    for (int i = 0; i < 10; i++) {
  @Mock
    ByteBuf headersFrame = headersFrame(STREAM_ID, headers);
            any(ChannelHandlerContext.class),
        maxHeaderListSize,
  @Rule
import io.netty.handler.codec.http2.Http2Headers;
  @Test
        channelRead(headersFrame(streamId, headers));
        .set(CONTENT_TYPE_HEADER, "text/plain; charset=utf-8")
        any(ChannelPromise.class));
        .set(CONTENT_TYPE_HEADER, CONTENT_TYPE_GRPC)
import java.util.Map;
    }
import io.grpc.internal.KeepAliveManager;
  private void createStream() throws Exception {
  @Test
        .set(InternalStatus.MESSAGE_KEY.name(), "Method 'FAKE' is not supported")

        eq(ctx()), eq(false), eq(0x97ACEF001L), any(ChannelPromise.class));
    verifyWrite().writeGoAway(
            Status.RESOURCE_EXHAUSTED.withDescription("my custom description")

@RunWith(JUnit4.class)
        fakeClock().getTicker());
    fakeClock().forwardNanos(keepAliveTimeInNanos);
    assertFalse(channel().isActive());
            eq(false),
        .method(HTTP_METHOD)
  }
      channelRead(pingFrame(false /* isAck */, 1L));
    channelRead(serializeSettings(new Http2Settings()));
  public void keepAliveManagerOnDataReceived_dataRead() throws Exception {
    verifyWrite().writePing(
    initChannel(new GrpcHttp2ServerHeadersDecoder(GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE));
        eq(ctx()), eq(STREAM_ID), eq(Http2Error.NO_ERROR.code()), any(ByteBuf.class),
import static org.mockito.ArgumentMatchers.anyInt;
    maxConcurrentStreams = 314;
    verifyWrite().writeGoAway(eq(ctx()), eq(Integer.MAX_VALUE), eq(Http2Error.NO_ERROR.code()),
 * Copyright 2014 The gRPC Authors
    future.get();
  public void headersWithMissingPathShouldFail() throws Exception {
  @Test
    manualSetUp();
    verifyWrite().writeGoAway(
    channelRead(pingFrame(true /* isAck */, 0x97ACEF001L));
    assertEquals(1, tracers.size());

    // first GO_AWAY sent
            eq(STREAM_ID),
    maxConnectionAgeGraceInNanos = TimeUnit.MINUTES.toNanos(30L); // greater than ping timeout
    verifyWrite().writeData(eq(ctx()), eq(STREAM_ID), same(content), eq(0), eq(false),
            anyInt(),

    for (int period = 0; period < 3; period++) {
  }
  public void exceptionCaughtShouldCloseConnection() throws Exception {
 */

    assertTrue(channel().isOpen());

      while (channel().readOutbound() != null) {}
    verify(transportListener).streamCreated(streamCaptor.capture(), methodCaptor.capture(),
        eq(ctx()),
    channelRead(emptyGrpcFrame(STREAM_ID, true));
import static org.mockito.ArgumentMatchers.eq;
  private long keepAliveTimeInNanos = DEFAULT_SERVER_KEEPALIVE_TIME_NANOS;
import static io.grpc.netty.Utils.CONTENT_TYPE_GRPC;
    // second GO_AWAY sent
  @Test
    verifyWrite()
    // Simulate receipt of the connection preface
  }

import static org.junit.Assert.assertArrayEquals;
    // so exceptionCaught() will not close streams properly in this test.

    return handler().getWriteQueue();
  }
    verify(transportListener).streamCreated(streamCaptor.capture(), methodCaptor.capture(),
import static org.mockito.ArgumentMatchers.any;
    Http2Headers responseHeaders = new DefaultHttp2Headers()
              }
        .set(TE_HEADER, TE_TRAILERS)
    ));
        autoFlowControl,
import org.junit.rules.Timeout;

            any(ChannelPromise.class));
        eq(ctx()), eq(Integer.MAX_VALUE), eq(Http2Error.NO_ERROR.code()), any(ByteBuf.class),

import io.grpc.ServerStreamTracer;
    manualSetUp();
        .path(new AsciiString("/foo/bar"));
        isA(ByteBuf.class), any(ChannelPromise.class));
  @Test
    verify(streamTracerFactory).newServerStreamTracer(eq("foo/bar"), any(Metadata.class));
    spyKeepAliveManager =
    verify(spyKeepAliveManager, never()).onTransportTermination();

import io.netty.channel.ChannelHandlerContext;
    verify(spyKeepAliveManager).onTransportTermination();
    assertEquals(1, transportTracer.getStats().keepAlivesSent);
    assertFalse(channel().isOpen());
            eq(responseHeaders),
    manualSetUp();

        any(ChannelPromise.class));
  private final TestServerStreamTracer streamTracer = new TestServerStreamTracer();
        any(ChannelPromise.class));
    Truth.assertThat(statusCap.getValue().getDescription()).contains("RST_STREAM");

        .add(AsciiString.of("host"), AsciiString.of("bad.com"))
            any(ChannelPromise.class));
    ByteBuf headersFrame = headersFrame(STREAM_ID, headers);
    Http2Headers responseHeaders = new DefaultHttp2Headers()

            eq(false),
    manualSetUp();
  public final TestRule globalTimeout = new DisableOnDebug(Timeout.seconds(10));

    createStream();
    assertNull("no messages expected", streamListenerMessageQueue.poll());
import org.junit.runners.JUnit4;
        eq(ctx()), eq(STREAM_ID), eq(Http2Error.NO_ERROR.code()), any(ByteBuf.class),
import io.grpc.internal.StreamListener;

    StatsTraceContext statsTraceCtx = stream.statsTraceContext();
    verifyWrite(never()).writeGoAway(
  @Override
            eq(ctx()),
    Map<String, String> actualHeaders = new HashMap<>();
        eq(ctx()), eq(Integer.MAX_VALUE), eq(Http2Error.NO_ERROR.code()), any(ByteBuf.class),
  protected NettyServerHandler newHandler() {



      channelRead(pingFrame(false /* isAck */, 1L));
        eq(ctx()), eq(STREAM_ID), eq(Http2Error.NO_ERROR.code()), any(ByteBuf.class),
        streamId += 2;
    maxConnectionAgeInNanos = TimeUnit.MILLISECONDS.toNanos(10L);
  @Test
    manualSetUp();
            anyLong(),
import static io.grpc.netty.Utils.TE_TRAILERS;
    assertTrue(channel().isOpen());
    verifyWrite().writeGoAway(
import io.grpc.InternalStatus;
    manualSetUp();

        .method(HTTP_METHOD)
    fakeClock().forwardTime(10, TimeUnit.SECONDS);

    assertFalse(channel().isActive());
import static io.grpc.netty.Utils.CONTENT_TYPE_HEADER;
  public void keepAliveManagerOnDataReceived_rstStreamRead() throws Exception {
  }
  @Override
        .add(AsciiString.of("host"), AsciiString.of("bad.com"))
    ByteBuf headersFrame = headersFrame(STREAM_ID, headers);

 * Unless required by applicable law or agreed to in writing, software
  @Test
        any(ChannelPromise.class));
            eq(STREAM_ID),
  }
    createStream();
        any(ChannelPromise.class));
    maxConnectionIdleInNanos = TimeUnit.MILLISECONDS.toNanos(10L);

    verifyWrite(never())
            any(ChannelPromise.class));
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
        eq(ctx()), eq(0), eq(Http2Error.NO_ERROR.code()), any(ByteBuf.class),
    Http2Headers responseHeaders = new DefaultHttp2Headers()
        any(ChannelPromise.class));
  private final ServerTransportListener transportListener =
    for (int i = 0; i < KeepAliveEnforcer.MAX_PING_STRIKES + 1; i++) {
        keepAliveTimeoutInNanos,
    Truth.assertThat(metadataCaptor.getValue().get(hostKey)).isNull();
    manualSetUp();
        metadataCaptor.capture());
  private boolean permitKeepAliveWithoutCalls = true;
    verifyWrite(never()).writeGoAway(
  private ByteBuf emptyGrpcFrame(int streamId, boolean endStream) throws Exception {
    assertTrue(channel().isOpen());
  public void headersWithInvalidContentTypeShouldFail() throws Exception {
  @Test
        eq(ctx()), eq(Integer.MAX_VALUE), eq(Http2Error.NO_ERROR.code()), any(ByteBuf.class),


    fakeClock().forwardNanos(maxConnectionAgeGraceInNanos - 2);
    Http2Headers headers = new DefaultHttp2Headers()
        any(ChannelPromise.class));

        eq(ctx()), eq(0), eq(Http2Error.NO_ERROR.code()), any(ByteBuf.class),

                streamListenerMessageQueue.add(message);
import org.mockito.junit.MockitoJUnit;
    assertTrue(channel().isOpen());
    // channel closed
        any(ChannelPromise.class));
        isA(ChannelPromise.class));
import java.util.concurrent.TimeUnit;

  @Test
  private void rapidReset(int burstSize) throws Exception {
    Http2Headers responseHeaders = new DefaultHttp2Headers()
    handler()
  @Test

    int actualWindowSize = localFlowController.windowSize(connectionStream);

            anyInt(),
  }
  }
    channelRead(rstStreamFrame(STREAM_ID, (int) Http2Error.CANCEL.code()));
        .set(CONTENT_TYPE_HEADER, CONTENT_TYPE_GRPC)
    // Create a data frame and then trigger the handler to read it.
                    eq(STREAM_ID),
  @Test
    verifyWrite().writeGoAway(
  public void shouldAdvertiseMaxHeaderListSize() throws Exception {
  @Test
        maxRstCount,
  }
    assertFalse(channel().isActive());
import io.grpc.Status;
import io.netty.handler.codec.http2.Http2CodecUtil;
        .set(CONTENT_TYPE_HEADER, new AsciiString("application/grpc+json", UTF_8))
    }
        any(ChannelPromise.class));
    maxConnectionAgeGraceInNanos = TimeUnit.MINUTES.toNanos(30L); // greater than ping timeout
  @Test
    verifyWrite().writeGoAway(
            any(ChannelPromise.class));
  }
    createStream();
    verify(spyKeepAliveManager, never()).onTransportTermination();
    verify(spyKeepAliveManager).onDataReceived(); // received headers
    assertFalse(channel().isOpen());
    Metadata.Key<String> hostKey = Metadata.Key.of("host", Metadata.ASCII_STRING_MARSHALLER);
        eq(Http2Error.CANCEL.code()), any(ChannelPromise.class));
    verify(spyKeepAliveManager, never()).onTransportTermination();
    // For arcane reasons, the specific implementation of Http2Headers here doesn't actually support
    // first GO_AWAY sent
  }

        .status("" + 400)
            eq(0),
  private int maxRstCount = MAX_RST_COUNT_DISABLED;
    ByteBuf frame = grpcDataFrame(STREAM_ID, endStream, contentAsArray());
        new SendGrpcFrameCommand(stream.transportState(), content, false));


import org.mockito.Mock;
  @Test
  public void closeShouldGracefullyCloseChannel() throws Exception {

        any(ChannelPromise.class));
            any(ChannelHandlerContext.class),
        .set(TE_HEADER, TE_TRAILERS)
  }
    verifyWrite().writeGoAway(eq(ctx()), eq(Integer.MAX_VALUE), eq(Http2Error.NO_ERROR.code()),

    ByteBuf headersFrame = headersFrame(STREAM_ID, headers);
    verifyWrite()
import org.junit.rules.TestRule;
        any(ChannelPromise.class));
    manualSetUp();
    stream.request(1);
    assertTrue(channel().isOpen());
import static org.junit.Assert.assertNull;
        eq(Http2Error.ENHANCE_YOUR_CALM.code()), any(ByteBuf.class), any(ChannelPromise.class));
    Http2Headers headers = new DefaultHttp2Headers()
    doThrow(e).when(streamListener).messagesAvailable(any(StreamListener.MessageProducer.class));
  @Test
            any(ChannelPromise.class));
  @Test
    channel().checkException();
import java.util.Queue;
  public void connectionWindowShouldBeOverridden() throws Exception {
        transportTracer,
            eq(ctx()),
        .path(new AsciiString("/foo/bar"));
    fakeClock().forwardNanos(maxConnectionIdleInNanos);
    @Override
        .writeGoAway(
    // Verify that the channel was NOT closed.
  public void keepAliveManagerOnDataReceived_headersRead() throws Exception {
        metadataCaptor.capture());
  final Queue<InputStream> streamListenerMessageQueue = new LinkedList<>();

    Metadata.Key<String> hostKey = Metadata.Key.of("host", Metadata.ASCII_STRING_MARSHALLER);

    InputStream message = streamListenerMessageQueue.poll();
  public void maxConnectionIdle_goAwaySent_pingTimeout() throws Exception {
import static org.junit.Assert.assertSame;
  public void maxConnectionIdle_activeThenRst_pingAck() throws Exception {
 * Unit tests for {@link NettyServerHandler}.
  }
    assertEquals(Code.UNKNOWN, captor.getValue().getCode());
    assertTrue(channel().isOpen());
    long rpcTimeNanos = maxRstPeriodNanos / 2 / burstSize;
import io.grpc.internal.ServerStream;
  }
    verifyWrite().writeGoAway(
    channelRead(Http2CodecUtil.connectionPrefaceBuf());
    fakeClock().forwardNanos(maxConnectionAgeInNanos);
    }
        eq(ctx()), eq(false), eq(0x97ACEF001L), any(ChannelPromise.class));
    assertEquals("8", actualHeaders.get(InternalStatus.CODE_KEY.name()));
    verifyWrite().writeGoAway(any(ChannelHandlerContext.class), any(Integer.class), any(Long.class),
        SendResponseHeadersCommand.createHeaders(stream.transportState(), headers));
    // Read a DATA frame to trigger the exception.
        .set(CONTENT_TYPE_HEADER, CONTENT_TYPE_GRPC)
import static org.mockito.Mockito.doThrow;
            eq(responseHeaders),
    manualSetUp();
  public void keepAliveEnforcer_sendingDataResetsCounters() throws Exception {
    manualSetUp();
    }
  public void noGoAwaySentBeforeMaxConnectionAgeReached() throws Exception {
    public Attributes transportReady(Attributes attributes) {
    assertFalse(channel().isOpen());
        eq(ctx()), eq(STREAM_ID), eq(Http2Error.NO_ERROR.code()), any(ByteBuf.class),
    List<StreamTracer> tracers = statsTraceCtx.getTracersForTest();
      while (channel().readOutbound() != null) {}
        .method(HTTP_METHOD)
    assertEquals(0, transportTracer.getStats().keepAlivesSent);

      makeStream();
        any(ChannelHandlerContext.class), captor.capture(), any(ChannelPromise.class));
    Http2Headers headers = new DefaultHttp2Headers()
        .status("" + 405)
    assertTrue(channel().isOpen());
        .method(HTTP_METHOD)
    assertEquals(Code.CANCELLED, statusCap.getValue().getCode());
    assertTrue(channel().isOpen());

        keepAliveTimeInNanos,
  }
        eq(ctx()),
        .path(new AsciiString("/foo/bar"));
    Http2Headers headers = Utils.convertServerHeaders(new Metadata());
    verifyWrite(never()).writeGoAway(
        .writeGoAway(


  public void maxRstCount_withinLimit_succeeds() throws Exception {
  @Test
  @Test
    assertNull("no additional message expected", streamListenerMessageQueue.poll());
        .when(streamListener)
    manualSetUp();
import org.junit.Test;
    verify(spyKeepAliveManager, times(2)).onDataReceived();
    // Simulate receipt of the connection preface
    createStream();
  @Test
    Http2Headers headers = new DefaultHttp2Headers()
import static org.mockito.Mockito.atLeastOnce;
    channelRead(headersFrame);
    fakeClock().forwardNanos(keepAliveTimeInNanos);
    maxConnectionAgeInNanos = TimeUnit.MILLISECONDS.toNanos(10L);
  }
        .status("" + 404)
    channelRead(serializedSettings);
    spyKeepAliveManager.onDataReceived();

  private long maxConnectionAgeInNanos = MAX_CONNECTION_AGE_NANOS_DISABLED;

 * Licensed under the Apache License, Version 2.0 (the "License");
        permitKeepAliveWithoutCalls,
        any(ChannelPromise.class));
    ByteBuf headersFrame = headersFrame(STREAM_ID, headers);

    manualSetUp();
  private ServerStreamListener streamListener;
  }
    createStream();
  @Test
        .set(InternalStatus.MESSAGE_KEY.name(), "Multiple host headers")
    public void streamCreated(ServerStream stream, String method, Metadata headers) {

        any(ChannelPromise.class));
    ByteBuf headersFrame = headersFrame(STREAM_ID, headers);
import io.netty.handler.codec.http.HttpHeaderNames;
        Attributes.EMPTY,

            anyLong(),
  }
import org.mockito.stubbing.Answer;
  }
    verifyWrite()
    ArgumentCaptor<String> methodCaptor = ArgumentCaptor.forClass(String.class);

    // When a DATA frame is read, throw an exception. It will be converted into an
    verifyWrite().writeGoAway(eq(ctx()), eq(0),
    Http2Headers headers = new DefaultHttp2Headers()
    manualSetUp();
        .method(HTTP_FAKE_METHOD)
import static org.mockito.Mockito.verifyNoMoreInteractions;
        eq(ctx()), eq(0), eq(Http2Error.NO_ERROR.code()), any(ByteBuf.class),
    assertTrue(channel().isOpen());
import static org.mockito.Mockito.never;
    ArgumentCaptor<Status> captor = ArgumentCaptor.forClass(Status.class);
 * limitations under the License.
      mock(ServerTransportListener.class, delegatesTo(new ServerTransportListenerImpl()));
import static io.grpc.netty.Utils.HTTP_METHOD;
    handler().handleProtocolNegotiationCompleted(Attributes.EMPTY, /*securityInfo=*/ null);
  @Test
    // first GO_AWAY sent
    assertFalse(channel().isOpen());
        maxConnectionAgeInNanos,
  @Test

  public void keepAliveManagerOnDataReceived_pingActRead() throws Exception {
        .add(AsciiString.of("host"), AsciiString.of("example.com"))

import io.grpc.internal.ServerStreamListener;
            any(ByteBuf.class),
    // GO_AWAY not sent when active
        any(ChannelPromise.class));

    // ping sent
    fakeClock().forwardNanos(maxConnectionIdleInNanos);
import io.grpc.internal.ServerTransportListener;
    ChannelFuture future = enqueue(
    Http2LocalFlowController localFlowController = connection().local().flowController();
    // Once https://github.com/netty/netty/issues/4316 is resolved, we should also verify that
  }

      future.get();
            anyLong(),
    assertFalse(channel().isOpen());
    manualSetUp();
    channelRead(pingFrame(true /* isAck */, 0x97ACEF001L));
        any(ChannelPromise.class));
  public void keepAliveManagerOnDataReceived_pingRead() throws Exception {
    // methods like `get(...)`, so we have to manually convert it into a map.
  public void maxConnectionAgeGrace_channelClosedAfterGracePeriod_withPingAck()
    verify(spyKeepAliveManager, never()).onTransportTermination();
    manualSetUp();
    initChannel(new GrpcHttp2ServerHeadersDecoder(GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE));
    createStream();
    channelRead(headersFrame);
    manualSetUp();
    verify(streamListener, atLeastOnce()).onReady();
    verifyWrite(never()).writeGoAway(
    ArgumentCaptor<Metadata> metadataCaptor = ArgumentCaptor.forClass(Metadata.class);
        .writeGoAway(
    permitKeepAliveWithoutCalls = false;
    createStream();
    verifyWrite().writeSettings(
    inboundDataShouldForwardToStreamListener(true);
        isA(ByteBuf.class), any(ChannelPromise.class));
    maxConnectionAgeInNanos = TimeUnit.MILLISECONDS.toNanos(10L);
  }
              InputStream message;
        .authority("example.com")
    manualSetUp();
    maxRstCount = 10;
                    eq(0),
    Http2Headers headers = new DefaultHttp2Headers()
  }
  @Test
      throws Exception {

        fakeClock().forwardNanos(rpcTimeNanos);
    channelRead(emptyGrpcFrame(STREAM_ID, true));
  }
    permitKeepAliveTimeInNanos = 0;
    }
    assertTrue(channel().isOpen());
  public void headersWithMultipleHostsShouldFail() throws Exception {
        .set(CONTENT_TYPE_HEADER, CONTENT_TYPE_GRPC)
        isA(ByteBuf.class), any(ChannelPromise.class));
    // second GO_AWAY sent
        DEFAULT_MAX_MESSAGE_SIZE,
        .method(HTTP_METHOD)

    assertNull("no additional message expected", streamListenerMessageQueue.poll());

    maxConnectionIdleInNanos = TimeUnit.MILLISECONDS.toNanos(10L);
        .writeHeaders(
      }
    Http2Headers headers = new DefaultHttp2Headers()
        any(ChannelPromise.class));
    verifyWrite(never()).writeGoAway(
    // first GO_AWAY sent
    message.close();

    maxConnectionIdleInNanos = TimeUnit.MILLISECONDS.toNanos(10L);
    doAnswer(
    // Verify that the channel was closed.
  private KeepAliveManager spyKeepAliveManager;
        eq(ctx()), eq(Integer.MAX_VALUE), eq(Http2Error.NO_ERROR.code()), any(ByteBuf.class),
      for (int i = 0; i < burstSize; i++) {
    ArgumentCaptor<String> methodCaptor = ArgumentCaptor.forClass(String.class);
        .writeHeaders(
    manualSetUp();
  }
            anyInt(),

  public void sendFrameShouldSucceed() throws Exception {
  private long maxConnectionAgeGraceInNanos = MAX_CONNECTION_AGE_GRACE_NANOS_INFINITE;

        .status("" + 415)
        .method(HTTP_METHOD)
    verifyWrite().writePing(

}
  public void inboundDataWithEndStreamShouldForwardToStreamListener() throws Exception {
    ByteBuf headersFrame = headersFrame(STREAM_ID, headers);
    // GO_AWAY not sent when active
    manualSetUp();
            any(ChannelPromise.class));

        .messagesAvailable(any(StreamListener.MessageProducer.class));
            any(ChannelPromise.class));

    assertTrue(channel().isOpen());
    maxRstCount = 10;
    handler().write(ctx(), new GracefulServerCloseCommand("test"), newPromise());

    manualSetUp();
  public void cancelShouldSendRstStream() throws Exception {
  }
    int streamId = 1;

    ArgumentCaptor<Http2Settings> captor = ArgumentCaptor.forClass(Http2Settings.class);


    enqueue(CancelServerStreamCommand.withReason(
        .path(new AsciiString("foo/bar"));
  public void setUp() {
    assertTrue(channel().isOpen());
  public void maxConnectionAge_goAwaySent_pingAck() throws Exception {
import static java.nio.charset.StandardCharsets.UTF_8;
    verifyWrite().writeGoAway(


        .writeHeaders(
    ByteBuf content = content();
  }
        .set(CONTENT_TYPE_HEADER, CONTENT_TYPE_GRPC)
    verifyWrite().writeGoAway(eq(ctx()), eq(0), eq(Http2Error.NO_ERROR.code()),
        any(ChannelPromise.class));
    flowControlWindow = 1048576; // 1MiB
        .path(new AsciiString("/foo/bar"));
    fakeClock().forwardNanos(maxConnectionIdleInNanos);

    verify(streamListener, atLeastOnce()).onReady();
        .set(CONTENT_TYPE_HEADER, CONTENT_TYPE_GRPC)

    permitKeepAliveWithoutCalls = false;
    channelRead(headersFrame);
        .messagesAvailable(any(StreamListener.MessageProducer.class));
    verifyWrite()
    assertFalse(channel().isOpen());

    stream.request(1);
    maxRstPeriodNanos = TimeUnit.MILLISECONDS.toNanos(100);
    createStream();
    manualSetUp();
        .thenReturn(streamTracer);
        .writePing(eq(ctx()), eq(false), eq(0xDEADL), any(ChannelPromise.class));
            eq(responseHeaders),
  public void transportReadyDelayedUntilConnectionPreface() throws Exception {
    verifyWrite().writeGoAway(


    channelRead(pingFrame(true /* isAck */, 0xDEADL)); // irrelevant ping Ack
  public void clientCancelShouldForwardToStreamListener() throws Exception {
  protected WriteQueue initWriteQueue() {
    verify(transportListener).streamCreated(streamCaptor.capture(), eq("foo/bar"),
          new SendGrpcFrameCommand(stream.transportState(), content(), false));
    assertThrows(ClosedChannelException.class, () -> madeYouReset(maxRstCount + 1));
        .method(HTTP_METHOD)
 *
  public void keepAliveEnforcer_enforcesPings() throws Exception {
            anyInt(),
    // any open streams are closed properly.
  public void maxConnectionAgeGrace_channelStillOpenDuringGracePeriod() throws Exception {
    // first GO_AWAY sent
            any(ByteBuf.class),
        .set(CONTENT_TYPE_HEADER, new AsciiString("application/grpc", UTF_8))
import java.util.HashMap;
        mock(KeepAliveManager.class, delegatesTo(handler().getKeepAliveManagerForTest()));
    assertTrue(channel().isOpen());
    maxConnectionIdleInNanos = TimeUnit.MILLISECONDS.toNanos(10L);
    ByteBuf headersFrame = headersFrame(STREAM_ID, new DefaultHttp2Headers());

        any(ChannelPromise.class));

 */
import io.grpc.Metadata;
import org.mockito.junit.MockitoRule;
        any(Metadata.class));
    channelRead(headersFrame);
import static org.junit.Assert.assertFalse;
    handler().exceptionCaught(ctx(), new RuntimeException("fake exception"));
    fakeClock().forwardTime(20, TimeUnit.MINUTES);
  private void inboundDataShouldForwardToStreamListener(boolean endStream) throws Exception {


        any(ChannelPromise.class));
    channelRead(headersFrame);
    ArgumentCaptor<Http2Headers> captor = ArgumentCaptor.forClass(Http2Headers.class);



    verifyWrite().writeGoAway(
    // Verify that the channel was closed.
    maxRstPeriodNanos = TimeUnit.MILLISECONDS.toNanos(100);
    // channel closed
      verify(streamListener).halfClosed();
    assertFalse(channel().isOpen());

    assertTrue(channel().isOpen());

        channelRead(headersFrame(streamId, headers));
    manualSetUp();
  @Test
  @Test
    handler().channelInactive(handler().ctx());
  @Test


  public void maxConnectionIdle_activeThenRst_pingTimeoutk() throws Exception {
    stream = streamCaptor.getValue();
        eq(ctx()), eq(STREAM_ID), eq(Http2Error.NO_ERROR.code()), any(ByteBuf.class),
import static org.junit.Assert.assertEquals;
        .method(HTTP_METHOD)
    fakeClock().forwardNanos(maxConnectionIdleInNanos);

    permitKeepAliveWithoutCalls = false;
  @Test
  }
  @Override
    Http2Stream connectionStream = connection().connectionStream();
        .writeHeaders(
    assertEquals(maxConcurrentStreams, captor.getValue().maxConcurrentStreams().longValue());
    manualSetUp();
    verifyWrite().writeGoAway(eq(ctx()), eq(STREAM_ID),
      for (int i = 0; i < burstSize; i++) {
    long rpcTimeNanos = maxRstPeriodNanos / 2 / burstSize;
              return null;
  }
  }
        .add(AsciiString.of("host"), AsciiString.of("example.com"))
        .set(CONTENT_TYPE_HEADER, new AsciiString("application/bad", UTF_8))


        eq(ctx()), eq(0), eq(Http2Error.NO_ERROR.code()), any(ByteBuf.class),


      fakeClock().forwardNanos(maxRstPeriodNanos - rpcTimeNanos * burstSize + 1);
    createStream();
        .set(CONTENT_TYPE_HEADER, "text/plain; charset=utf-8");
        eq(ctx()), eq(Integer.MAX_VALUE), eq(Http2Error.NO_ERROR.code()), any(ByteBuf.class),

        eq(ctx()), eq(Integer.MAX_VALUE), eq(Http2Error.NO_ERROR.code()), any(ByteBuf.class),
    stream = streamCaptor.getValue();

    fakeClock().forwardNanos(maxConnectionAgeInNanos);
            eq(responseHeaders),

    assertSame(streamTracer, tracers.get(0));
    Http2Headers headers = new DefaultHttp2Headers()

    assertArrayEquals(contentAsArray(), ByteStreams.toByteArray(message));
    maxConnectionAgeInNanos = TimeUnit.MILLISECONDS.toNanos(10L);

  }
    maxConnectionAgeInNanos = TimeUnit.MILLISECONDS.toNanos(10L);
        eq(ctx()), eq(false), eq(0x97ACEF001L), any(ChannelPromise.class));
    assertFalse(channel().isOpen());

    // channel closed
    // ping sent

    assertFalse(channel().isOpen());
        any(ChannelPromise.class));
    verify(streamListener, atLeastOnce()).onReady();
import static io.grpc.netty.NettyServerBuilder.MAX_CONNECTION_AGE_NANOS_DISABLED;
            any(ChannelHandlerContext.class),

    when(streamTracerFactory.newServerStreamTracer(anyString(), any(Metadata.class)))
  @Test
    ByteBuf headersFrame = headersFrame(STREAM_ID, headers);
    public void transportTerminated() {
    fakeClock().forwardNanos(keepAliveTimeoutInNanos);
    createStream();
        .set(HttpHeaderNames.ALLOW, HTTP_METHOD);

        .set(InternalStatus.CODE_KEY.name(), String.valueOf(Code.INTERNAL.value()))
    Http2Headers headers = new DefaultHttp2Headers()
import com.google.common.io.ByteStreams;

import static org.mockito.Mockito.verify;
        ArgumentCaptor.forClass(NettyServerStream.class);
    // second GO_AWAY sent
    verify(streamListener).closed(statusCap.capture());
        isA(ByteBuf.class), any(ChannelPromise.class));
        eq(ctx()), eq(STREAM_ID), eq(Http2Error.NO_ERROR.code()), any(ByteBuf.class),
    channelRead(headersFrame);
    assertEquals(flowControlWindow, actualInitialWindowSize);
  protected AbstractStream stream() throws Exception {

    ArgumentCaptor<Http2Settings> captor = ArgumentCaptor.forClass(Http2Settings.class);
import java.io.InputStream;
  }
    manualSetUp();


      channelRead(pingFrame(false /* isAck */, 1L));
        channelRead(rstStreamFrame(streamId, (int) Http2Error.CANCEL.code()));
    @Override
import static org.mockito.AdditionalAnswers.delegatesTo;
  @Test

    verifyWrite(never()).writeGoAway(

            eq(Http2Error.PROTOCOL_ERROR.code()),
    maxRstPeriodNanos = TimeUnit.MILLISECONDS.toNanos(100);

    fakeClock().forwardTime(2, TimeUnit.MILLISECONDS);
  }
        eq(ctx()), eq(STREAM_ID), eq(Http2Error.NO_ERROR.code()), any(ByteBuf.class),
            any(ChannelPromise.class));
  }
    verifyWrite(times(2))
    InputStream message = streamListenerMessageQueue.poll();
    manualSetUp();

        eq(ctx()), eq(0), eq(Http2Error.NO_ERROR.code()), any(ByteBuf.class),
    handler().handleProtocolNegotiationCompleted(Attributes.EMPTY, /*securityInfo=*/ null);
        .status("" + 415)
  public void maxConnectionAgeGrace_channelClosedAfterGracePeriod_withPingTimeout()
    verifyWrite().writeGoAway(

  }
import static io.grpc.netty.NettyServerBuilder.MAX_CONNECTION_AGE_GRACE_NANOS_INFINITE;
    // second GO_AWAY sent
  @Test
import java.util.LinkedList;
        fakeClock().forwardNanos(rpcTimeNanos);

    Http2Headers headers = new DefaultHttp2Headers()
  }
    manualSetUp();
  private long maxRstPeriodNanos;
  @Test
      channelRead(pingFrame(false /* isAck */, 1L));
    verifyWrite().writeGoAway(
  public void maxRstCountSent_exceedsLimit_fails() throws Exception {



    channelRead(headersFrame);
        .set(InternalStatus.MESSAGE_KEY.name(), "Expected path but is missing")
    // second GO_AWAY sent
    // No additional GOAWAYs.
    fakeClock().forwardTime(10, TimeUnit.SECONDS);

      actualHeaders.put(entry.getKey().toString(), entry.getValue().toString());
    handler().write(ctx(), new GracefulServerCloseCommand("test2"), newPromise());
    assertTrue(channel().isOpen());
    assertArrayEquals(new byte[0], ByteStreams.toByteArray(message));
  @Test
  }
import static org.mockito.Mockito.doAnswer;
    verifyWrite().writeSettings(
    channelRead(headersFrame);
        eq(NettyServerHandler.GRACEFUL_SHUTDOWN_PING),
    permitKeepAliveWithoutCalls = false;
        .set(InternalStatus.CODE_KEY.name(), String.valueOf(Code.UNIMPLEMENTED.value()))
        .method(HTTP_METHOD)
import io.grpc.internal.KeepAliveEnforcer;

        .path(new AsciiString("/foo/bar"));

                    captor.capture(),
        eq(ctx()), eq(0), eq(Http2Error.NO_ERROR.code()), any(ByteBuf.class),
  }

    }
    Http2Headers responseHeaders = new DefaultHttp2Headers()
        .write(ctx(), new GracefulServerCloseCommand("test", 1, TimeUnit.MINUTES), newPromise());
        any(ByteBuf.class), any(ChannelPromise.class));
            any(ChannelPromise.class));
  public void headersSupportExtensionContentType() throws Exception {

    verifyWrite().writeGoAway(eq(ctx()), eq(Integer.MAX_VALUE), eq(Http2Error.NO_ERROR.code()),

  }
    inboundDataShouldForwardToStreamListener(false);
            eq(STREAM_ID),
    ArgumentCaptor<Status> captor = ArgumentCaptor.forClass(Status.class);
    channelRead(headersFrame);
        channelRead(windowUpdate(streamId, 0));
    manualSetUp();


        .method(HTTP_METHOD)
    channelRead(rstStreamFrame(STREAM_ID, (int) Http2Error.CANCEL.code()));
    manualSetUp();
    manualSetUp();
  @Override
        eq(Http2Error.ENHANCE_YOUR_CALM.code()), any(ByteBuf.class), any(ChannelPromise.class));
    assertTrue(channel().isOpen());
  }
            any(ByteBuf.class),
  }
    verifyWrite().writeGoAway(
    assertEquals(e, captor.getValue().asException().getCause());
  @Test
    verifyWrite()
    verifyNoMoreInteractions(streamListener);
  public void shouldAdvertiseMaxConcurrentStreams() throws Exception {
    int actualInitialWindowSize = localFlowController.initialWindowSize(connectionStream);
  @Test
    fakeClock().forwardNanos(maxConnectionIdleInNanos);
    verifyWrite().writePing(


  private int maxHeaderListSize = Integer.MAX_VALUE;
  @Test
  @Test
  public void channelInactiveShouldCloseStreams() throws Exception {
    channel().runPendingTasks();
package io.grpc.netty;
public class NettyServerHandlerTest extends NettyHandlerTestBase<NettyServerHandler> {
            anyLong(),
        any(ChannelPromise.class));
        eq(ctx()), eq(false), eq(0x97ACEF001L), any(ChannelPromise.class));
    maxRstCount = 10;
  }

    // channel closed
    verifyWrite(never())
        transportListener,
    manualSetUp();
    // Http2StreamException.
    // channel closed
            eq(0),


    manualSetUp();
    createStream();

        .set(InternalStatus.MESSAGE_KEY.name(), "Content-Type 'application/bad' is not supported")

    createStream();
    verifyWrite()
    manualSetUp();
import io.grpc.internal.testing.TestServerStreamTracer;
        .writeGoAway(

        Arrays.asList(streamTracerFactory),
  }
  }
    channelRead(headersFrame);
    manualSetUp();
    return NettyServerHandler.newHandler(


        any(ChannelPromise.class));
        any(ChannelPromise.class));
    fakeClock().forwardTime(pingRoundTripMillis, TimeUnit.MILLISECONDS);
        .set(CONTENT_TYPE_HEADER, new AsciiString("application/grpc", UTF_8))
    // No authority header
    verify(spyKeepAliveManager, times(2)).onDataReceived();
    manualSetUp();
            eq(0),

import org.mockito.invocation.InvocationOnMock;
import org.junit.Before;
  }
      return Attributes.EMPTY;

    assertTrue(channel().isOpen());
    channelRead(rstStreamFrame(STREAM_ID, (int) Http2Error.CANCEL.code()));
        ArgumentCaptor.forClass(NettyServerStream.class);

            }
        eq(NettyServerHandler.GRACEFUL_SHUTDOWN_PING),
    // Simulate receipt of initial remote settings.
    assertFalse(channel().isOpen());

    }

    Http2Headers headers = new DefaultHttp2Headers()
    stream.request(1);
  }
        any(ChannelPromise.class));
                    eq(ctx()),
    manualSetUp();
  }
import org.junit.Rule;

    handler().close(ctx(), newPromise());

    ArgumentCaptor<NettyServerStream> streamCaptor =
    for (Map.Entry<CharSequence, CharSequence> entry : captor.getValue()) {

    assertTrue(future.isSuccess());
  @Override
    manualSetUp();
    assertEquals(flowControlWindow, actualWindowSize);
  @Mock
    manualSetUp();
 * See the License for the specific language governing permissions and

    ArgumentCaptor<Status> statusCap = ArgumentCaptor.forClass(Status.class);

      throws Exception {
            eq(ctx()),
    // GO_AWAY not sent yet
  public void keepAliveManagerOnTransportTermination() throws Exception {
 *     http://www.apache.org/licenses/LICENSE-2.0

            any(ChannelPromise.class));
        eq(ctx()), eq(0), eq(Http2Error.NO_ERROR.code()), any(ByteBuf.class),

    channelRead(pingFrame(true /* isAck */, 1234L));
import static org.mockito.Mockito.mock;
    verifyWrite().writePing(eq(ctx()), eq(false), eq(0xDEADL), any(ChannelPromise.class));
            eq(STREAM_ID),

    int streamId = 1;

    // second GO_AWAY sent
import static io.grpc.netty.NettyServerBuilder.MAX_CONNECTION_IDLE_NANOS_DISABLED;
        .add(AsciiString.of("host"), AsciiString.of("example.com"))
  public void headersWithAuthorityAndHostUsesAuthority() throws Exception {

            eq(ctx()),
    createStream();
  public void headersWithOnlyHostBecomesAuthority() throws Exception {
        .status("" + 404)
        eq(false),
        eq(Http2Error.ENHANCE_YOUR_CALM.code()), any(ByteBuf.class), any(ChannelPromise.class));
    verifyWrite(never()).writeGoAway(
  }
    }
import io.netty.channel.ChannelPromise;
    fakeClock().forwardNanos(maxConnectionAgeInNanos);
      channelRead(pingFrame(false /* isAck */, 1L));
    verifyWrite().writeGoAway(

        .path(new AsciiString("/foo/bar"));
  @Test
    manualSetUp();
        frameWriter(),
        maxRstPeriodNanos,
  }


import io.netty.channel.ChannelFuture;
  }
import io.grpc.Attributes;



    verifyWrite().writePing(
        .path(new AsciiString("/foo/bar"));
    verify(streamListener).closed(captor.capture());
    maxRstPeriodNanos = TimeUnit.MILLISECONDS.toNanos(100);


import com.google.common.truth.Truth;
    verifyWrite()
    ArgumentCaptor<NettyServerStream> streamCaptor =
    channelRead(pingFrame(false /* isAck */, 1234L));
        eq(ctx()), eq(false), eq(0x97ACEF001L), any(ChannelPromise.class));
        isA(ByteBuf.class), any(ChannelPromise.class));

            any(ChannelHandlerContext.class),
        any(ByteBuf.class), any(ChannelPromise.class));
    enqueue(CancelServerStreamCommand.withReset(stream.transportState(), Status.DEADLINE_EXCEEDED));

    ByteBuf headersFrame = headersFrame(STREAM_ID, headers);
  }
    verifyWrite().writeRstStream(eq(ctx()), eq(stream.transportState().id()),

        eq(ctx()), eq(STREAM_ID), eq(Http2Error.NO_ERROR.code()), any(ByteBuf.class),
    ByteBuf headersFrame = headersFrame(STREAM_ID, headers);
import org.mockito.ArgumentCaptor;
  public void keepAliveManager_pingTimeout() throws Exception {
    // ping sent
    createStream();
    verify(transportListener).streamCreated(streamCaptor.capture(), eq("foo/bar"),
        maxConcurrentStreams,
import static org.mockito.Mockito.times;
            stream.transportState(),
  private class ServerTransportListenerImpl implements ServerTransportListener {
  @Test
 *
        .path(new AsciiString("/foo/bar"));
    createStream();
    ChannelFuture future = enqueue(

    channelRead(grpcDataFrame(STREAM_ID, false, contentAsArray()));
    verify(transportListener).transportReady(any(Attributes.class));

          })
    fakeClock().forwardNanos(maxConnectionIdleInNanos);
    verifyWrite(never())
    }
        .set(CONTENT_TYPE_HEADER, "text/plain; charset=utf-8");
    fakeClock().forwardTime(10L, TimeUnit.MILLISECONDS);
  @Test
  public void maxRstCountSent_withinLimit_succeeds() throws Exception {
        eq(ctx()), eq(0), eq(Http2Error.NO_ERROR.code()), any(ByteBuf.class),
import io.netty.handler.codec.http2.Http2LocalFlowController;
    verifyWrite()
  private void madeYouReset(int burstSize) throws Exception {
    createStream();
  @Test
    verifyWrite().writePing(
    channel().releaseOutbound();
        .set(AsciiString.of("connection"), CONTENT_TYPE_GRPC)
import io.grpc.netty.GrpcHttp2HeadersUtils.GrpcHttp2ServerHeadersDecoder;
  }
    // first GO_AWAY sent
    manualSetUp();

    manualSetUp();
    verifyWrite(never()).writeGoAway(

  @Before
  }
  @Test
        eq(ctx()), eq(STREAM_ID), eq(Http2Error.NO_ERROR.code()), any(ByteBuf.class),
    assertFalse(channel().isOpen());
  public void streamErrorShouldNotCloseChannel() throws Exception {
    manualSetUp();

import io.grpc.internal.StatsTraceContext;

        /* channelUnused= */ channel().newPromise(),
    return dataFrame(streamId, endStream, buf);
            any(ByteBuf.class),
            eq(false),
    Http2Headers headers = new DefaultHttp2Headers()

        any(ChannelHandlerContext.class), captor.capture(), any(ChannelPromise.class));
    manualSetUp();
    // TODO(nmittler): EmbeddedChannel does not currently invoke the channelInactive processing,

  private long keepAliveTimeoutInNanos = DEFAULT_SERVER_KEEPALIVE_TIMEOUT_NANOS;
/**
import static io.grpc.internal.GrpcUtil.DEFAULT_SERVER_KEEPALIVE_TIME_NANOS;
    verifyWrite().writePing(
    ByteBuf headersFrame = headersFrame(STREAM_ID, headers);


    // second GO_AWAY sent
import static org.mockito.ArgumentMatchers.anyLong;

    handler().setKeepAliveManagerForTest(spyKeepAliveManager);
import io.netty.handler.codec.http2.Http2Stream;
    ByteBuf buf = NettyTestUtil.messageFrame("");
        ArgumentCaptor.forClass(NettyServerStream.class);
        eq(ctx()), eq(false), eq(0x97ACEF001L), any(ChannelPromise.class));

        frameReader(),

    manualSetUp();
    // replace the keepAliveManager with spyKeepAliveManager
    manualSetUp();
    verifyWrite().writePing(
  private long maxConnectionIdleInNanos = MAX_CONNECTION_IDLE_NANOS_DISABLED;
    // channel closed
    assertFalse(channel().isOpen());
  public void maxRstCount_exceedsLimit_fails() throws Exception {
        .set(CONTENT_TYPE_HEADER, "text/plain; charset=utf-8");
    verify(spyKeepAliveManager).onDataReceived(); // received headers
    permitKeepAliveTimeInNanos = TimeUnit.HOURS.toNanos(1);
        .writeRstStream(


    // ping sent
            eq(ctx()),
            eq(0),
        any(ChannelPromise.class));
    manualSetUp();
        .set(CONTENT_TYPE_HEADER, "text/plain; charset=utf-8");

    assertFalse(captor.getValue().isOk());
        eq(ctx()), eq(Integer.MAX_VALUE), eq(Http2Error.NO_ERROR.code()), any(ByteBuf.class),
            eq(ctx()),

  @Test
    assertThrows(ClosedChannelException.class, () -> rapidReset(maxRstCount + 1));
  @Test
    assertTrue(channel().isOpen());
    fakeClock().forwardNanos(maxConnectionAgeGraceInNanos - TimeUnit.MILLISECONDS.toNanos(2));
  }
    verifyWrite().writeGoAway(
    verifyWrite().writePing(
    channelRead(pingFrame(true /* isAck */, 0x97ACEF001L));
      channel().releaseOutbound();
      future = enqueue(

        flowControlWindow,
  @Test
  @Test
    when(streamTracerFactory.newServerStreamTracer(anyString(), any(Metadata.class)))
        .set(InternalStatus.CODE_KEY.name(), String.valueOf(Code.INTERNAL.value()))
  }

    manualSetUp();
    assertFalse(channel().isOpen());
        any(ChannelPromise.class));
  protected void manualSetUp() throws Exception {
        eq(Http2Error.ENHANCE_YOUR_CALM.code()), any(ByteBuf.class), any(ChannelPromise.class));
        eq(NettyServerHandler.GRACEFUL_SHUTDOWN_PING),
import static org.junit.Assert.assertThrows;
  public void gracefulCloseShouldGracefullyCloseChannel() throws Exception {
      stream.setListener(streamListener);
    // ping sent
import static org.mockito.ArgumentMatchers.same;
    assertNull("manualSetUp should not run more than once", handler());
  public void keepAliveManager_pingSent() throws Exception {
      }


    verify(spyKeepAliveManager).onDataReceived();

        .set(TE_HEADER, TE_TRAILERS)
  private int softLimitHeaderListSize = Integer.MAX_VALUE;

    maxConnectionAgeInNanos = TimeUnit.MINUTES.toNanos(30L);
    fakeClock().forwardTime(20, TimeUnit.MINUTES);


    channelRead(pingFrame(/*ack=*/ true , NettyServerHandler.GRACEFUL_SHUTDOWN_PING));
  @Test
            eq(false),
    createStream();

import io.netty.util.AsciiString;
    // second GO_AWAY sent
            any(ChannelPromise.class));

        .writeHeaders(
          new Answer<Void>() {
    rapidReset(maxRstCount);
    // ping sent
    assertEquals(maxHeaderListSize, captor.getValue().maxHeaderListSize().longValue());
    verify(streamListener, atLeastOnce())
    verifyWrite().writePing(
    madeYouReset(maxRstCount);
    verify(spyKeepAliveManager).onDataReceived();
    ArgumentCaptor<Metadata> metadataCaptor = ArgumentCaptor.forClass(Metadata.class);
    Truth.assertThat(streamCaptor.getValue().getAuthority()).isEqualTo("example.com");
            eq(false),
    verifyWrite().writeGoAway(eq(ctx()), eq(0), eq(Http2Error.ENHANCE_YOUR_CALM.code()),
    // channel closed
        permitKeepAliveTimeInNanos,
    manualSetUp();
    createStream();
    long pingRoundTripMillis = 100;  // less than ping timeout
    channelRead(frame);
        any(ChannelPromise.class));
    assertFalse(channel().isOpen());
    verify(streamListener, atLeastOnce())
        eq(ctx()),
    // first GO_AWAY sent

  }
    manualSetUp();
    permitKeepAliveTimeInNanos = TimeUnit.HOURS.toNanos(1);

        eq(false),
  public void headersWithInvalidPathShouldFail() throws Exception {
            .writeHeaders(

        .path(new AsciiString("/foo/bar"));

import io.grpc.internal.AbstractStream;
    assertTrue(channel().isOpen());
    keepAliveTimeInNanos = TimeUnit.MILLISECONDS.toNanos(10L);
  }
        ArgumentCaptor.forClass(NettyServerStream.class);

    channelRead(pingFrame(/*ack=*/ true , NettyServerHandler.GRACEFUL_SHUTDOWN_PING));
    permitKeepAliveTimeInNanos = 0;

                    eq(true),
    Truth.assertThat(metadataCaptor.getValue().get(hostKey)).isNull();
        .set(CONTENT_TYPE_HEADER, "text/plain; charset=utf-8");
    if (endStream) {
    verifyWrite().writeGoAway(
    verifyWrite().writeGoAway(eq(ctx()), eq(0), eq(Http2Error.NO_ERROR.code()),
    permitKeepAliveTimeInNanos = 0;
  }
import io.grpc.Status.Code;
        isA(ChannelPromise.class));
    fakeClock().forwardNanos(maxConnectionAgeInNanos);
    Http2Headers headers = new DefaultHttp2Headers()
    handler().channelInactive(ctx());
import io.netty.handler.codec.http2.Http2Settings;
                  (StreamListener.MessageProducer) invocation.getArguments()[0];
              while ((message = producer.next()) != null) {
    verifyWrite(never()).writeGoAway(
 * you may not use this file except in compliance with the License.

  @Test
        .set(InternalStatus.CODE_KEY.name(), String.valueOf(Code.INTERNAL.value()))
    manualSetUp();
  public void keepAliveEnforcer_initialIdle() throws Exception {

    // GO_AWAY not sent yet
