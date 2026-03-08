              .method(HTTP_METHOD)
    // Stream creation can race with the transport shutting down, with the create command already
    PingCallbackImpl callback1 = new PingCallbackImpl();
  public void exhaustedStreamsShouldFail() throws Exception {
    Http2Headers headers = new DefaultHttp2Headers().status(STATUS_OK)
        .set(CONTENT_TYPE_HEADER, CONTENT_TYPE_GRPC);
    Http2Headers headers = new DefaultHttp2Headers().status(STATUS_OK)


      }
            .add(as("auth"), as("sometoken"))
        while ((message = producer.next()) != null) {
        captor.getValue().getDescription());
    PingCallbackImpl callback = new PingCallbackImpl();
    future = enqueue(newCreateStreamCommand(grpcHeaders, newStreamTransportState));
        ArgumentMatchers.<Metadata>notNull());

  @SuppressWarnings("InlineMeInliner")
    streamId = Integer.MAX_VALUE;
 * distributed under the License is distributed on an "AS IS" BASIS,
  @Test
          CallOptions.DEFAULT,
          false);
    Status status = Status.fromThrowable(future.cause());
      lifecycleManager = new ClientTransportLifecycleManager(listener);
    ChannelFuture future = enqueue(newCreateStreamCommand(grpcHeaders, streamTransportState));
    public void onSuccess(long roundTripTimeNanos) {
  private KeepAliveManager mockKeepAliveManager = null;
  public void receivedGoAwayShouldFailNewStreams() throws Exception {
    // TODO(nmittler): EmbeddedChannel does not currently invoke the channelInactive processing,
    cancelStream(Status.DEADLINE_EXCEEDED);
    verifyWrite(times(1)).writePing(eq(ctx()), eq(false), eq(1234L), any(ChannelPromise.class));
    initChannel(new GrpcHttp2ClientHeadersDecoder(GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE));
    if (setKeepaliveManagerFor.contains(testNameRule.getMethodName())) {

          eventLoop,
    channelRead(goAwayFrame(streamId));
  private int maxHeaderListSize = Integer.MAX_VALUE;
    initChannel(new GrpcHttp2ClientHeadersDecoder(GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE));
    // Simulate receipt of initial remote settings.
    ArgumentCaptor<Metadata> captor = ArgumentCaptor.forClass(Metadata.class);
import static org.mockito.ArgumentMatchers.any;
        return Stopwatch.createUnstarted(ticker);
  @Test


          CallOptions.DEFAULT);
      NettyClientHandler.enablePerRpcAuthorityCheck = false;
        "At MAX_CONCURRENT_STREAMS limit");
   * Although nobody is listening to an exception should it occur during cancel(), we don't want an

  @Test
    channelRead(dataFrame(STREAM_ID, false, content()));
  @Override
        "GOAWAY shut down transport. HTTP/2 error code: CANCEL, "
  };
  private ClientTransportLifecycleManager lifecycleManager;
  }
import io.netty.handler.codec.http2.Http2Exception;
    channel().releaseOutbound();
  public void receivedAbruptGoAwayShouldFailRacingQueuedStreamid() throws Exception {
  }
    assertTrue(future1.isSuccess());
    return NettyClientHandler.newHandler(
import io.netty.buffer.ByteBufUtil;
    verifyWrite().writeRstStream(any(ChannelHandlerContext.class), eq(STREAM_ID),
  private final Queue<InputStream> streamListenerMessageQueue = new LinkedList<>();
  @Test
  @Test
            }
  public void channelClosureShouldFailBufferedStreams() throws Exception {
      mockKeepAliveManager = mock(KeepAliveManager.class);
        .method(HTTP_METHOD)
    // Read a GOAWAY that indicates our stream was never processed by the server.
    ChannelFuture future = cancelStream(Status.CANCELLED);
import org.mockito.invocation.InvocationOnMock;

  }
        ArgumentMatchers.<Metadata>notNull());
      }
    // _received_.
    manualSetUp();
    assertEquals(flowControlWindow, actualWindowSize);
      doAnswer(new Answer<Void>() {
          + "debug data: this is a test",
public class NettyClientHandlerTest extends NettyHandlerTestBase<NettyClientHandler> {
   * exception to be thrown because it would negatively impact performance, and we don't want our

            .method(HTTP_METHOD)
  }
    ChannelFuture future
        ArgumentMatchers.<Metadata>notNull());
          + "debug data: this is a test",
import io.netty.util.AsciiString;
      if (setKeepaliveManagerFor.contains(testNameRule.getMethodName())) {
    channelRead(goAwayFrame(0, 8 /* Cancel */, Unpooled.copiedBuffer("this is a test", UTF_8)));

    ByteBuf content = content();
    channelRead(serializedSettings);
      channelRead(serializedSettings);
          .when(listener)
    verify(streamListener, never())
        .method(HTTP_METHOD)
  @Test
  // propagate exceptions during the onGoAwayReceived callback.
    // gRPC servers limit PINGs based on what they _send_. Some servers limit PINGs based on what is
    handler().channelInactive(ctx());
    assertTrue(future.isDone());
    @Override
        EventLoop eventLoop,
    assertNull("no additional message expected", streamListenerMessageQueue.poll());
    enqueue(newCreateStreamCommand(grpcHeaders, streamTransportState));
    long badPingPayload = pingPayload - 1;
    assertNull(callback1.failureCause);
    verifyWrite(times(1)).writePing(eq(ctx()), eq(false), eq(1234L), any(ChannelPromise.class));
  @Test
    // onHeadersRead, onDataRead, onPingAckRead
 */
  }
        DEFAULT_MAX_MESSAGE_SIZE,

  }
import org.mockito.junit.MockitoRule;

    assertFalse(future.isSuccess());
    streamTransportState1.setListener(mock(ClientStreamListener.class));
  public void receivedGoAway_enhanceYourCalmWithTooManyPings() throws Exception {
    // Force the stream to be buffered.

    } finally {
        .set(CONTENT_TYPE_HEADER, CONTENT_TYPE_GRPC)
  @Test
    ChannelFuture future = enqueue(newCreateStreamCommand(grpcHeaders, streamTransportState));
  @Test

  @Before
        .when(streamListener)
              .add(TE_HEADER, TE_TRAILERS);
  }
import com.google.common.collect.ImmutableList;
    tooManyPingsRunnable = new Runnable() {
    verifyWrite(times(1)).writePing(eq(ctx()), eq(false), eq(1234L), any(ChannelPromise.class));
    assertEquals(10101, callback2.roundTripTime);
  @Override
      ChannelFuture channelFuture = createStream();
    assertThat(Status.fromThrowable(future1.cause()).getCode()).isEqualTo(status.getCode());
  public void cancelWhileBufferedShouldSucceed() throws Exception {
        .authority(as("www.fake.com"))
    enqueue(newCreateStreamCommand(grpcHeaders, streamTransportState));
  }
  }
    assertEquals(

import io.netty.channel.ChannelHandlerContext;
        transportTracer);

import static com.google.common.truth.Truth.assertThat;
    manualSetUp();
    ChannelFuture future = writeQueue().enqueue(
    }
 *

            channel().eventLoop(),
  @Test
    assertEquals(1, handler().flowControlPing().getPingReturn());
    receiveMaxConcurrentStreams(0);
  private static class PingCallbackImpl implements ClientTransport.PingCallback {
      @Override
              .add(as("auth"), as("sometoken"))
    grpcHeaders = new DefaultHttp2Headers()
  public void receivedGoAwayShouldFailBufferedStreams() throws Exception {

    ByteBuf serializedSettings = serializeSettings(new Http2Settings());
  @Override
        mockKeepAliveManager,
        channel().eventLoop(),
    int invocationCount;
    channelRead(headersFrame(STREAM_ID, headers));

    ByteBuf serializedSettings = serializeSettings(new Http2Settings().maxConcurrentStreams(max));
    ChannelFuture future = enqueue(newCreateStreamCommand(grpcHeaders, streamTransportState));
  }
    channelRead(headersFrame(STREAM_ID, headers));

import io.grpc.internal.GrpcAttributes;
    verify(streamListener).closed(statusArgumentCaptor.capture(), eq(PROCESSED),
        .set(CONTENT_TYPE_HEADER, CONTENT_TYPE_GRPC);

  public void ping_failsWhenChannelCloses() throws Exception {

        .messagesAvailable(ArgumentMatchers.<StreamListener.MessageProducer>any());
              handler(),
    channelRead(pingFrame(true, payload));
    verify(streamListener).closed(captor.capture(), same(MISCARRIED),

  }
    Http2LocalFlowController localFlowController = connection().local().flowController();
import static org.mockito.ArgumentMatchers.same;
    assertEquals(1, callback1.invocationCount);
              InputStream message;
    // This command has not actually been executed yet
    ChannelFuture future = enqueue(newCreateStreamCommand(grpcHeaders, streamTransportState));
import io.grpc.Status;
    // Force the stream to be buffered.
    assertFalse(future.isSuccess());
        captor.getValue().getDescription());


    // Read a GOAWAY that indicates our stream can't be sent
    @Override public void run() {}
          channel(),
    }
            DEFAULT_MAX_MESSAGE_SIZE,
  }
  }
      "sendFrameShouldSucceed", "channelShutdownShouldCancelBufferedStreams",
    // Read a GOAWAY that indicates our stream was never processed by the server.
      enqueue(newCreateStreamCommand(grpcHeaders, streamTransportState));
    assertEquals(0, transportTracer.getStats().keepAlivesSent);
        .when(listener)
        eq(false), any(ChannelPromise.class));

    // Read a headers frame first.
  @Test
        }
            .add(TE_HEADER, TE_TRAILERS);

  }
 * Copyright 2014 The gRPC Authors
      NettyClientHandler.enablePerRpcAuthorityCheck = false;
import io.grpc.internal.AbstractStream;
  public void missingAuthorityHeader_streamCreationShouldFail() throws Exception {
        frameReader(),
        newCreateStreamCommand(grpcHeaders, streamTransportState));
        newCreateStreamCommand(grpcHeaders, streamTransportState1), true);
  @Test
    assertEquals(Status.UNAVAILABLE.getCode(), captor.getValue().getCode());
    assertTrue(future2.isDone());
  public void sendFrameShouldSucceed() throws Exception {
    sendPing(callback2);
  }
    assertEquals(0, transportTracer.getStats().keepAlivesSent);
    assertThat(statusArgumentCaptor.getValue().getDescription()).contains(
        assertThat(e.getMessage()).isEqualTo("io.grpc.InternalStatusRuntimeException: UNAVAILABLE");

 * See the License for the specific language governing permissions and
            streamListenerMessageQueue.add(message);
    // A failed ping is still counted
  public void receivedGoAway_enhanceYourCalmWithoutTooManyPings() throws Exception {
  }
        transportTracer);
    ChannelFuture createFuture = createStream();
import static io.grpc.netty.Utils.HTTP_METHOD;
  }

        false,
    // getting a bad ack won't cause the callback to be invoked
        channel().eventLoop(),
  }
import com.google.common.base.Ticker;
          .contains("Debug data: this is a test"));
          + "debug data: this is a test",
    doAnswer((attributes) -> Attributes.newBuilder().set(
    assertEquals(10101, callback1.roundTripTime);
      "createIncrementsIdsForActualAndBufferdStreams", "dataPingAckIsRecognized");
    assertFalse(future.isSuccess());
    assertEquals(1, transportTracer.getStats().keepAlivesSent);
    Http2Headers headers = new DefaultHttp2Headers()
      ChannelFuture channelFuture = createStream();
  public void channelShutdownShouldCancelBufferedStreams() throws Exception {
    setUp();
    receiveMaxConcurrentStreams(0);
/**
        DEFAULT_MAX_MESSAGE_SIZE,
    ChannelFuture future1 = writeQueue().enqueue(

  @Test
            .path(as("/fakemethod"))
        fail("Expected stream creation failure");

    assertTrue(future.isDone());
        public Void answer(InvocationOnMock invocation) throws Throwable {
          + "debug data: this is a test\nstream id: 3, GOAWAY Last-Stream-ID:0",
 * Licensed under the Apache License, Version 2.0 (the "License");
    channel().pipeline().fireChannelInactive();
 * limitations under the License.
  }
    assertEquals(
    // any open streams are closed properly.
import static java.nio.charset.StandardCharsets.UTF_8;
import io.netty.handler.codec.http2.DefaultHttp2Connection;
import static org.mockito.Mockito.mock;

                  (StreamListener.MessageProducer) invocation.getArguments()[0];
    verifyWrite().writePing(eq(ctx()), eq(false), eq(1234L), any(ChannelPromise.class));
    assertTrue(future.isSuccess());
    tooManyPingsRunnable = new Runnable() {
    assertThat(future2.cause().getMessage()).contains(
    ChannelFuture future = channel().write(
import io.grpc.internal.StreamListener;
    assertEquals(Status.UNAVAILABLE.getCode(), captor.getValue().getCode());

import org.mockito.ArgumentCaptor;
    // EmbeddedChannel doesn't support flow control, so this is the next closest approximation.


import java.util.logging.LogRecord;
            handler(),
   * Set up for test.
  public void cancelTwiceDifferentReasons() throws Exception {
    verify(streamListener).closed(any(Status.class), eq(REFUSED), any(Metadata.class));
  private AsciiString as(String string) {
    ChannelFuture future = enqueue(newCreateStreamCommand(grpcHeaders, streamTransportState));
      try {
            (authority) -> Status.OK).build())
      super(
import io.grpc.internal.ClientStreamListener.RpcProgress;
        channelFuture.get();
  public TestName testNameRule = new TestName();
  @Test
 * Unless required by applicable law or agreed to in writing, software
    // GOAWAY
    } catch (ExecutionException e) {
        TransportTracer transportTracer) {
    assertTrue(future.isSuccess());
    stream.close();
import static io.grpc.netty.Utils.TE_HEADER;
  }
    verifyNoMoreInteractions(mockKeepAliveManager);
              while ((message = producer.next()) != null) {
        any(ChannelPromise.class));

    // This mocks the keepalive manager only for there's in which we verify it. For other tests
  public void receivedGoAway_enhanceYourCalmShouldLogDebugData() throws Exception {
    verify(streamListener).closed(eq(Status.CANCELLED), same(PROCESSED), any(Metadata.class));
  }
  public void cancelShouldSucceed() throws Exception {
      @Override

    channelRead(
  }
              StreamListener.MessageProducer producer =
}
    assertEquals(1, transportTracer.getStats().keepAlivesSent);
    }
   */
  protected void makeStream() throws Exception {

        newCreateStreamCommand(grpcHeaders, streamTransportState), true);

import java.util.LinkedList;
        DEFAULT_MAX_MESSAGE_SIZE,
  }
  // This test is not as useful as it looks, because the HTTP/2 Netty code catches and doesn't
    assertTrue(future.isDone());

      public Void answer(InvocationOnMock invocation) throws Throwable {
        any(ChannelPromise.class));

    channelRead(pingFrame(true, 1234));
        frameWriter(),
  @CanIgnoreReturnValue
  }
    handler().setAutoTuneFlowControl(true);

    sendPing(callback);
      assertNotNull(logRef.get());
    }
            transportTracer);
    future2.sync();
      }
  @Test
      }
import static io.grpc.netty.Utils.CONTENT_TYPE_HEADER;

          while ((message = producer.next()) != null) {
    Http2Stream stream = connection.local().createStream(streamId - 2, true);
      streamTransportState = new TransportStateImpl(
        channel().eventLoop(),
    // operation not complete because ack was wrong
  }
        eq(Http2Error.CANCEL.code()), any(ChannelPromise.class));
import io.netty.channel.EventLoop;
      logger.removeHandler(handler);
    try {
import io.grpc.internal.ManagedClientTransport;
  }
    channelRead(rstStreamFrame(streamId, (int) Http2Error.REFUSED_STREAM.code() ));
    verify(streamListener).closed(captor.capture(), same(REFUSED),
    receiveMaxConcurrentStreams(0);
    ArgumentCaptor<Long> captor = ArgumentCaptor.forClass(long.class);

      mockKeepAliveManager = mock(KeepAliveManager.class);
import com.google.common.util.concurrent.MoreExecutors;
          return null;
    verify(streamListener).closed(captor.capture(), same(PROCESSED),
    assertTrue(future.isDone());
  public void cancelTwiceShouldSucceed() throws Exception {
  public void receivedGoAwayShouldNotAffectEarlyStreamId() throws Exception {
  @Override
import io.netty.handler.codec.http2.Http2Settings;
    };
  }
    }
  }
import io.netty.channel.ChannelPromise;
  private static class TransportStateImpl extends NettyClientStream.TransportState {
  public void ping() throws Exception {
 * You may obtain a copy of the License at
      // This mocks the keepalive manager only for there's in which we verify it. For other tests
  public void dataPingAckIsRecognized() throws Exception {
      public Stopwatch get() {
              }
  }
    long pingData = handler().flowControlPing().payload();

   * users working around around such performance issues.
import static org.mockito.ArgumentMatchers.eq;

  protected WriteQueue initWriteQueue() {
  }
            .authority(as("www.fake.com"))
    assertFalse(future.isSuccess());
    channelRead(goAwayFrame(streamId - 1));
    assertFalse(future.isSuccess());
    // abruptGoAwayStatusConservative in NettyClientHandler
  private NettyClientStream stream;

  }
  public void exceptionCaughtShouldCloseConnection() throws Exception {
    assertEquals(
      channelFuture.get();
        StreamListener.MessageProducer producer =
import java.text.MessageFormat;
 */
  protected void manualSetUp() throws Exception {
        DEFAULT_MAX_MESSAGE_SIZE,
    assertTrue(b.get());
          new Answer<Void>() {
  public void createStreamShouldSucceed() throws Exception {
              .add(CONTENT_TYPE_HEADER, CONTENT_TYPE_GRPC)
    assertTrue(future.isSuccess());
  }
        status.getDescription());
      invocationCount++;
          InputStream message;
      // it'll be null which will be testing if we behave correctly when it's not present.
          .when(listener)
    ChannelFuture future = createStream();
  /**
          new Metadata(),
    flowControlWindow = 1048576; // 1MiB
    // The tests in NettyServerHandlerTest expect the header to already be read, since they work on
  }
    channelRead(serializedSettings);
  }
    assertEquals(Status.Code.UNAVAILABLE, callback.failureCause.getCode());
  public void setUp() throws Exception {
  public void cancelStreamShouldCreateAndThenFailBufferedStream() throws Exception {
            .add(CONTENT_TYPE_HEADER, CONTENT_TYPE_GRPC)
    public TransportStateImpl(
                streamListenerMessageQueue.add(message);
    channelRead(goAwayFrame(0, 11 /* ENHANCE_YOUR_CALM */,
      ByteBuf serializedSettings = serializeSettings(new Http2Settings());
    ByteBuf frame = grpcDataFrame(STREAM_ID, false, contentAsArray());
import io.grpc.CallOptions;
    ArgumentCaptor<Status> captor = ArgumentCaptor.forClass(Status.class);
    channelRead(goAwayFrame(0, 8 /* Cancel */, Unpooled.copiedBuffer("this is a test", UTF_8)));
          TestMethodDescriptors.voidMethod(),
  @Test

        .filterTransport(ArgumentMatchers.any(Attributes.class));
  @Mock

    assertTrue(future.isDone());
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          Unpooled.copiedBuffer(new byte[] {(byte) 0xFF, (byte) 0xF0, (byte) 0x0a})));

    setUp();
    streamTransportState = new TransportStateImpl(
    public void onFailure(Status cause) {
    assertEquals("value",
    lifecycleManager = new ClientTransportLifecycleManager(listener);
    message.close();
    } catch (ExecutionException e) {
    channelRead(grpcDataFrame(STREAM_ID, false, contentAsArray()));

          + "debug data: this is a test",
 * you may not use this file except in compliance with the License.
    channelRead(dataFrame(STREAM_ID, false, content()));

  @Test
import org.mockito.ArgumentMatchers;
      channelFuture.get();
        .add(TE_HEADER, TE_TRAILERS);
    assertEquals(flowControlWindow, actualInitialWindowSize);
    streamTransportState.setListener(streamListener);
    ChannelFuture future2 = writeQueue().enqueue(
  private Runnable tooManyPingsRunnable = new Runnable() {
    assertEquals(0, callback2.invocationCount);
    assertTrue(future.isSuccess());
            .scheme(HTTPS)
  @Mock
    channelRead(headersFrame);
    enqueue(newCreateStreamCommand(grpcHeaders, streamTransportState));

    ChannelFuture channelFuture = enqueue(newCreateStreamCommand(
  @Test
    createStream();
    receiveMaxConcurrentStreams(2);
package io.grpc.netty;

  public final MockitoRule mocks = MockitoJUnit.rule();
    try {

    assertNull(lifecycleManager.getShutdownStatus());
  @Test
import io.netty.buffer.Unpooled;
          GrpcAttributes.ATTR_AUTHORITY_VERIFIER,
import static org.mockito.Mockito.doAnswer;
    handler().exceptionCaught(ctx(), new RuntimeException("fake exception"));
    return enqueue(new CancelClientStreamCommand(streamTransportState, status));
        channel().eventLoop(),
    // enqueued.
import static io.grpc.internal.ClientStreamListener.RpcProgress.MISCARRIED;
import java.security.cert.CertificateException;
    lifecycleManager = new ClientTransportLifecycleManager(listener);
    // This _should_ be REFUSED, but we purposefully use PROCESSED. See comment for
          Unpooled.copiedBuffer("not_many_pings", UTF_8)));


    assertEquals(5, streamTransportState.id());
    // both client- and server-side.

    assertFalse(future.isSuccess());

        "someauthority",
import static org.junit.Assert.assertTrue;
  }
  public void receivedGoAway_notUtf8() throws Exception {
      fail("Expected stream creation failure");
    // Force a stream to get added to the pending queue.
    // it'll be null which will be testing if we behave correctly when it's not present.
    verifyWrite().writePing(eq(ctx()), eq(false), captor.capture(), any(ChannelPromise.class));
import static io.grpc.internal.ClientStreamListener.RpcProgress.REFUSED;
        InputStream message;
import static org.mockito.Mockito.times;
    assertTrue(future.isDone());
    // 0xFF is never permitted in UTF-8. 0xF0 should have 3 continuations following, and 0x0a isn't


        transportTracer);
    ChannelFuture future = enqueue(newCreateStreamCommand(grpcHeaders, streamTransportState));
    // This header has 5999/6000 chance to be rejected.

    // reading the proper response should complete the future
    // Send a frame and verify that it was written.
    }


    // Once https://github.com/netty/netty/issues/4316 is resolved, we should also verify that
    ArgumentCaptor<Long> captor = ArgumentCaptor.forClass(long.class);
    ArgumentCaptor<Status> captor = ArgumentCaptor.forClass(Status.class);
        .when(streamListener)
import static io.grpc.netty.Utils.STATUS_OK;

import io.netty.handler.codec.http2.Http2LocalFlowController;
import java.util.List;
    streamTransportState.setListener(streamListener);
    channelRead(headersFrame);
import static org.mockito.Mockito.verifyNoMoreInteractions;
    NettyClientStream.TransportState streamTransportState1 = new TransportStateImpl(
    Status status = Status.INTERNAL.withDescription("zz");
    assertTrue(future.isDone());
    verify(mockKeepAliveManager, times(1)).onTransportActive(); // onStreamActive
    } finally {
    receiveMaxConcurrentStreams(0);
    enqueue(newCreateStreamCommand(grpcHeaders, streamTransportState));
        .messagesAvailable(ArgumentMatchers.<StreamListener.MessageProducer>any());

import io.netty.channel.ChannelFuture;
          streamListenerMessageQueue.add(message);
  public void connectionWindowShouldBeOverridden() throws Exception {
    cancelStream(Status.DEADLINE_EXCEEDED);
      })
        .add(as("auth"), as("sometoken"))
import io.grpc.internal.TransportTracer;
  }
import static org.junit.Assert.assertArrayEquals;
        "GOAWAY closed buffered stream. HTTP/2 error code: CANCEL, "
import static io.grpc.netty.Utils.HTTPS;
              channel().eventLoop(),
    assertFalse(b.get());
  public void createIncrementsIdsForActualAndBufferdStreams() throws Exception {
  @Test
    channelRead(goAwayFrame(0, 8 /* Cancel */, Unpooled.copiedBuffer("this is a test", UTF_8)));

      @Override
    streamTransportState.setListener(streamListener);
    createStream();
        status.getDescription());
import com.google.common.base.Strings;

      }
    NettyClientHandler.enablePerRpcAuthorityCheck = true;

import java.util.logging.Handler;
    ByteBuf headersFrame = headersFrame(STREAM_ID, headers);
        fakeClock().getTicker());
  }
import org.junit.Test;
        logRef.set(record);
    sendPing(callback1);
  @Test
      doAnswer((attributes) -> Attributes.newBuilder().set(
    channelRead(dataFrame(STREAM_ID, false, content()));
    }
    assertTrue(future.isSuccess());
    ChannelFuture future = enqueue(newCreateStreamCommand(grpcHeaders, streamTransportState));

    // Create and close a stream previous to the nextStreamId.
/*
  @Test
        "Abrupt GOAWAY closed unsent stream. HTTP/2 error code: NO_ERROR");
  @CanIgnoreReturnValue
    createStream();
    // a continuation.

      this.failureCause = cause;
            public Void answer(InvocationOnMock invocation) throws Throwable {
    // Cancel the stream.
  public void receivedGoAwayShouldNotAffectRacingQueuedStreamId() throws Exception {
      logger.addHandler(handler);
  }
    ChannelFuture future = writeQueue().enqueue(

    verify(mockKeepAliveManager, times(1)).onTransportIdle(); // onStreamClosed
    Status status = lifecycleManager.getShutdownStatus();
              .scheme(HTTPS)
    };
        .add(CONTENT_TYPE_HEADER, CONTENT_TYPE_GRPC)
    assertFalse(createFuture.isSuccess());

        handler(),
          AsciiString.of("http"),
    assertEquals(0, callback.invocationCount);

        "exceeded Metadata size soft limit");

    channelRead(pingFrame(true, 1234));
    Http2Headers headers = new DefaultHttp2Headers().status(STATUS_OK)

import io.grpc.internal.KeepAliveManager;
    ArgumentCaptor<Status> captor = ArgumentCaptor.forClass(Status.class);
    PingCallbackImpl callback2 = new PingCallbackImpl();
 * Tests for {@link NettyClientHandler}.
    verifyNoMoreInteractions(mockKeepAliveManager);
  public void sendForUnknownStreamShouldFail() throws Exception {
  }
    assertTrue(future.isDone());

        .set(as("magic"), as("value"));
    receiveMaxConcurrentStreams(1);
        "Abrupt GOAWAY closed sent stream. HTTP/2 error code: NO_ERROR, "
    channelRead(dataFrame(STREAM_ID, false, content()));

        newCreateStreamCommand(grpcHeaders, streamTransportState2), true);
    verifyWrite().writePing(eq(ctx()), eq(false), captor.capture(),
    verifyWrite(times(1)).writePing(eq(ctx()), eq(false), eq(1234L), any(ChannelPromise.class));
  private void receiveMaxConcurrentStreams(int max) throws Exception {

    verify(mockKeepAliveManager, times(3)).onDataReceived();

import org.mockito.stubbing.Answer;
    }
          StreamListener.MessageProducer producer =
    verifyNoMoreInteractions(mockKeepAliveManager);
    assertEquals(
  }
          }
    // Create the MAX_INT stream.
    assertEquals(
    // This mocks the keepalive manager only for there's in which we verify it. For other tests
      public void publish(LogRecord record) {
    // Create a new stream with id 3.
    verify(streamListener, never())
      @Override
import static org.junit.Assert.assertEquals;
        flowControlWindow,
  }
            GrpcAttributes.ATTR_AUTHORITY_VERIFIER,
    flowControlWindow = 64 * 1024;
    assertEquals(1, handler().flowControlPing().getPingReturn());
    // No ping was sent
    createStream();
  public void receivedGoAway_shouldFailBufferedStreamsExceedingMaxConcurrentStreams()
  public void receivedAbruptGoAwayShouldFailRacingQueuedIoStreamid() throws Exception {
    assertEquals(STREAM_ID, streamTransportState.id());
    verifyWrite().writeData(eq(ctx()), eq(STREAM_ID), same(content), eq(0), eq(true),
    NettyClientStream.TransportState streamTransportState2 = new TransportStateImpl(
    cancelStream(Status.CANCELLED);
    }
    @Override
        return null;
  private int streamId = STREAM_ID;
    channelRead(pingFrame(true, 1234));
  protected AbstractStream stream() throws Exception {
    return future;

    // Create a data frame and then trigger the handler to read it.
    verifyNoMoreInteractions(mockKeepAliveManager);
    verify(streamListener).closed(any(Status.class), eq(PROCESSED), any(Metadata.class));
    channelRead(pingFrame(true, pingPayload));

      channelFuture.get();
    assertEquals(2, transportTracer.getStats().keepAlivesSent);
  @Test
    cancelStream(Status.CANCELLED);
    streamTransportState = new TransportStateImpl(
            .add(CONTENT_TYPE_HEADER, CONTENT_TYPE_GRPC)
import io.grpc.internal.ClientStreamListener;
    verify(mockKeepAliveManager, times(1)).onTransportTermination(); // channelInactive
    if (setKeepaliveManagerFor.contains(testNameRule.getMethodName())) {
        .set(CONTENT_TYPE_HEADER, CONTENT_TYPE_GRPC);
    verify(streamListener).headersRead(captor.capture());
            .scheme(HTTPS)
  @Rule
import static io.grpc.netty.Utils.CONTENT_TYPE_GRPC;
  }
import org.mockito.Mock;

  }
          StatsTraceContext.NOOP,
    @Override
    receiveMaxConcurrentStreams(0);
    assertEquals(1, transportTracer.getStats().keepAlivesSent);
    createStream();
      streamTransportState.setListener(streamListener);

  @Test
  }
import io.grpc.internal.GrpcUtil;
    Logger logger = Logger.getLogger(NettyClientHandler.class.getName());
      this.roundTripTime = roundTripTimeNanos;
    Status failureCause;

        = enqueue(new SendGrpcFrameCommand(streamTransportState, content, false));
    verify(mockKeepAliveManager, times(1)).onTransportActive(); // onStreamActive
    try {
    assertFalse(channel().isOpen());
  @Test
    ChannelFuture cancelFuture = cancelStream(Status.CANCELLED);

    assertEquals(7, streamTransportState.id());
        tooManyPingsRunnable,
    // now that previous ping is done, next request starts a new operation
  @Test
import io.netty.handler.codec.http2.DefaultHttp2Headers;

          })
    assertNotNull(future1.cause());
        status.getDescription().contains("exhausted"));
      }
        .authority(as("www.fake.com"))
  public void receivedResetWithRefuseCode() throws Exception {
    // This should fail - out of stream IDs.
      public void run() {
        any(ChannelPromise.class));
    assertEquals(STREAM_ID, streamTransportState.id());

    setUp();
    } finally {
    nanoTime += 10101;
    assertEquals(0, callback1.invocationCount);
    channelRead(windowUpdate(0, 2024));
  protected NettyClientHandler newHandler() throws Http2Exception {
    })
    verifyNoMoreInteractions(mockKeepAliveManager);
    doAnswer(
    assertEquals(1, callback2.invocationCount);
    assertEquals(Status.CANCELLED.getCode(), captor.getValue().getCode());
  }
    try {
import static org.junit.Assert.assertFalse;
    if (stream == null) {
        handler(),
          (authority) -> Status.UNAVAILABLE.withCause(
    assertThat(future2.cause().getMessage()).contains(
    Handler handler = new Handler() {
    verify(streamListener).closed(any(Status.class), eq(REFUSED), any(Metadata.class));
    createStream();
  @Test
    channelRead(serializedSettings);
    };

    // Simulate receipt of initial remote settings.
    cancelStream(Status.CANCELLED);
    return handler().getWriteQueue();
        any(Metadata.class));
          AsciiString.of("localhost"),

        goAwayFrame(streamId - 1, (int) Http2Error.PROTOCOL_ERROR.code(), Unpooled.EMPTY_BUFFER));
    createStream();
  @Test
    ArgumentCaptor<Status> captor = ArgumentCaptor.forClass(Status.class);

      }
    };
    handler().channelInactive(ctx());
    // so exceptionCaught() will not close streams properly in this test.
    assertNotNull(status);
    createStream();
    softLimitHeaderListSize = 2000;
    createStream();
import io.grpc.testing.TestMethodDescriptors;
  }
    ChannelFuture future
      public void run() {
  public void authorityVerificationSuccess_streamCreationSucceeds() throws Exception {
            .add(TE_HEADER, TE_TRAILERS);
    // Read a GOAWAY that indicates our stream can't be sent
  @Test
    Http2Stream connectionStream = connection().connectionStream();


  public void sendLargerThanSoftLimitHeaderMayFail() throws Exception {
    // Now try to create a stream.
          handler,
    createStream();

        Attributes.EMPTY,
    // This command has not actually been executed yet
    streamTransportState.requestMessagesFromDeframerForTesting(1);
    assertEquals(1, callback.invocationCount);
    assertFalse(createFuture.isSuccess());
        ArgumentMatchers.<Metadata>notNull());
    setUp();
          Unpooled.copiedBuffer("this is a test", UTF_8)));
  }
    }
      } catch (ExecutionException e) {
    final Ticker ticker = new Ticker() {
    assertTrue(future.isDone());
        @Override

import io.grpc.internal.SimpleDisconnectError;
        softLimitHeaderListSize,
      initChannel(new GrpcHttp2ClientHeadersDecoder(GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE));
    streamTransportState2.setListener(mock(ClientStreamListener.class));
  public void receivedGoAwayNoErrorShouldRefuseLaterStreamId() throws Exception {
    createStream();

  @Test
    Http2Connection connection = new DefaultHttp2Connection(false);
          "methodName",
    Status status = Status.fromThrowable(future.cause());
  @Test
    assertEquals(Status.UNAVAILABLE.getCode(), status.getCode());

  private int softLimitHeaderListSize = Integer.MAX_VALUE;
  @Test
  private ClientStreamListener streamListener;
import io.grpc.internal.ClientTransport.PingCallback;
    assertEquals(1, transportTracer.getStats().keepAlivesSent);
    super.dataPingAckIsRecognized();
    return new CreateStreamCommand(headers, stream, true, false);
import java.util.concurrent.atomic.AtomicBoolean;
        DEFAULT_MAX_MESSAGE_SIZE,
    };
    doAnswer((attributes) -> Attributes.EMPTY)
    channelRead(goAwayFrame(Integer.MAX_VALUE));
      public void flush() {
    ChannelFuture future = enqueue(newCreateStreamCommand(grpcHeaders, streamTransportState));
    protected Status statusFromFailedFuture(ChannelFuture f) {
    verifyWrite().writePing(eq(ctx()), eq(false), eq(1234L), any(ChannelPromise.class));
   */
    // it'll be null which will be testing if we behave correctly when it's not present.
  @Test
    ArgumentCaptor<Status> statusArgumentCaptor = ArgumentCaptor.forClass(Status.class);
          AsciiString.of("agent"),
    assertTrue(future.isDone());
    verify(streamListener).closed(captor.capture(), same(PROCESSED),
      channelRead(goAwayFrame(0, 11 /* Enhance your calm */,
    sendPing(callback1);
        mockKeepAliveManager = mock(KeepAliveManager.class);

          .filterTransport(ArgumentMatchers.any(Attributes.class));
          transportTracer,
    final AtomicBoolean b = new AtomicBoolean();
    // Read a GOAWAY that indicates our stream was never processed by the server.
    // _received_.
        any(ChannelPromise.class));
        handler(),
    verify(streamListener).closed(any(Status.class), eq(PROCESSED), any(Metadata.class));
  @Test
    assertEquals(1, callback.invocationCount);
    createStream();
import io.netty.buffer.ByteBuf;
        .add(as("auth"), as("sometoken"))
    channelRead(pingFrame(true, pingData));
    verify(streamListener).closed(captor.capture(), same(MISCARRIED), ArgumentMatchers.notNull());
 *
    // gRPC servers limit PINGs based on what they _send_. Some servers limit PINGs based on what is
    channelRead(goAwayFrame(0, 8 /* Cancel */, Unpooled.copiedBuffer("this is a test", UTF_8)));
        .scheme(HTTPS)
    verify(mockKeepAliveManager, times(1)).onTransportActive(); // onStreamActive
import org.mockito.junit.MockitoJUnit;
    final AtomicBoolean b = new AtomicBoolean();
    channelRead(headersFrame);
    ByteBuf headersFrame = headersFrame(STREAM_ID, headers);
    future1.await();
    PingCallbackImpl callback = new PingCallbackImpl();
    callback1 = new PingCallbackImpl();
      @Override

            .method(HTTP_METHOD)

import io.netty.handler.codec.http2.Http2Headers;
            .path(as("/fakemethod"))
          .when(streamListener)
      @Override
    assertNull(callback2.failureCause);
    long pingPayload = captor.getValue();
import org.junit.rules.TestName;
  private long nanoTime; // backs a ticker, for testing ping round-trip time measurement
    setUp();
  public void channelShutdownShouldFailInFlightStreams() throws Exception {

    InputStream message = streamListenerMessageQueue.poll();


        }
    assertFalse(future.isDone()); // flow control limits send
        .add("large-field", Strings.repeat("a", 7620)); // String.repeat() requires Java 11
      }

    verify(mockKeepAliveManager, times(1)).onTransportActive(); // onStreamActive
    assertTrue(cancelFuture.isSuccess());
  @Override
    assertTrue(future.isDone());

        b.set(true);

        any(ChannelPromise.class));
          transportTracer,
        maxHeaderListSize,
    channelRead(dataFrame(STREAM_ID, false, content()));

      channel().releaseOutbound();
      fail("Expected stream creation failure");
        handler(),
  @Test
    assertEquals(Status.UNAVAILABLE.getCode(), status.getCode());

  public void cancelBufferedStreamShouldChangeClientStreamStatus() throws Exception {
  private ChannelFuture createStream() throws Exception {
          .messagesAvailable(ArgumentMatchers.<StreamListener.MessageProducer>any());
  @Test
    ChannelFuture channelFuture = createStream();
    ChannelFuture future = enqueue(newCreateStreamCommand(grpcHeaders, streamTransportState));
  }
    return enqueue(new SendPingCommand(callback, MoreExecutors.directExecutor()));
    enqueue(newCreateStreamCommand(grpcHeaders, streamTransportState));
              return null;
  private ChannelFuture sendPing(PingCallback callback) {

    int actualWindowSize = localFlowController.windowSize(connectionStream);
    }
        handler(),
    streamTransportState = new TransportStateImpl(


  }
  @Override
              .path(as("/fakemethod"))
    // add'l ping will be added as listener to outstanding operation
import io.netty.handler.codec.http2.Http2Error;
              "UNAVAILABLE: Authority verifier not found to verify authority");
    ChannelFuture future1 = createStream();
    try {
    assertEquals(0, callback1.invocationCount);
      @Override
import static io.grpc.internal.ClientStreamListener.RpcProgress.PROCESSED;
      throws Exception {
        .path(as("/fakemethod"))
        .add(TE_HEADER, TE_TRAILERS)
    streamTransportState = new TransportStateImpl(
    // Purposefully avoid flush(), since we want the write to not actually complete.
    assertTrue(createFuture.isDone());

    ByteBuf content = Unpooled.buffer(64 * 1024 + 1024);
              transportTracer);
        transportTracer);
              DEFAULT_MAX_MESSAGE_SIZE,
        channel().eventLoop(),
    assertTrue(future.isDone());
        channel().eventLoop(),

        stopwatchSupplier,

        "Abrupt GOAWAY closed unsent stream. HTTP/2 error code: CANCEL, "

    channelRead(goAwayFrame(0, 0 /* NO_ERROR */, Unpooled.copiedBuffer("this is a test", UTF_8)));
  public void cancelDeadlineExceededShouldSucceed() throws Exception {
    ChannelFuture future = enqueue(newCreateStreamCommand(grpcHeaders, streamTransportState));
      return Utils.statusFromThrowable(f.cause());
@RunWith(JUnit4.class)
import java.util.concurrent.ExecutionException;
    assertTrue(future.isDone());

  private static CreateStreamCommand newCreateStreamCommand(
  private List<String> setKeepaliveManagerFor = ImmutableList.of("cancelShouldSucceed",
    ByteBuf headersFrame = headersFrame(STREAM_ID, headers);
  private ChannelFuture cancelStream(Status status) throws Exception {
import java.io.InputStream;
        newCreateStreamCommand(grpcHeaders, streamTransportState), true);
        return nanoTime;
    ChannelFuture future
    verifyWrite().writeRstStream(eq(ctx()), eq(STREAM_ID), eq(Http2Error.CANCEL.code()),
import io.netty.handler.codec.http2.Http2Stream;
    sendPing(callback);
  @Test

    grpcHeaders = new DefaultHttp2Headers()
    long payload = captor.getValue();
    channelRead(windowUpdate(STREAM_ID, 2024));
  public void missingAuthorityVerifierInAttributes_streamCreationShouldFail() throws Exception {
  public void receivedGoAwayErrorShouldRefuseLaterStreamId() throws Exception {
    createStream();
    // ping failed on channel going inactive

  }
import static io.grpc.internal.GrpcUtil.DEFAULT_MAX_MESSAGE_SIZE;
  }
    assertEquals(Status.UNAVAILABLE.getCode(), captor.getValue().getCode());
  /**
    assertTrue("status does not reference 'exhausted': " + status,


  }
        b.set(true);
    channelRead(pingFrame(true, badPingPayload));
import org.junit.Rule;
 *
  @CanIgnoreReturnValue
        = enqueue(new SendGrpcFrameCommand(streamTransportState, content, true));
        "Abrupt GOAWAY closed sent stream. HTTP/2 error code: CANCEL, "
  @Test
    // to compute bad payload, read the good payload and subtract one
import org.junit.runners.JUnit4;
      public void close() throws SecurityException {
import org.junit.runner.RunWith;
    assertEquals(1, transportTracer.getStats().keepAlivesSent);
import static org.junit.Assert.fail;

  @Test
        .closed(any(Status.class), any(RpcProgress.class), any(Metadata.class));
      grpcHeaders = new DefaultHttp2Headers()
    channelRead(goAwayFrame(0, 11 /* ENHANCE_YOUR_CALM */,
    assertTrue(future.isDone());
    ChannelFuture createFuture = enqueue(
    verifyWrite().writeRstStream(eq(ctx()), eq(STREAM_ID), eq(Http2Error.CANCEL.code()),
    doAnswer(new Answer<Void>() {
      // Simulate receipt of initial remote settings.
    verifyWrite().writeHeaders(eq(ctx()), eq(STREAM_ID), eq(grpcHeaders), eq(0),

          maxMessageSize,
              .authority(as("www.fake.com"))
        handler(),



    verifyWrite(times(1)).writePing(eq(ctx()), eq(false), eq(1234L), any(ChannelPromise.class));
    channel().releaseOutbound();

  public void inboundShouldForwardToStream() throws Exception {
import static org.junit.Assert.assertNull;

  @Test

        int maxMessageSize,
import io.netty.handler.codec.http2.Http2Connection;
    assertEquals(1, transportTracer.getStats().keepAlivesSent);
  public void oustandingUserPingShouldNotInteractWithDataPing() throws Exception {
    // See comment for abruptGoAwayStatusConservative in NettyClientHandler
import static org.mockito.Mockito.verify;
import com.google.common.io.ByteStreams;
      assertThat(e.getCause().getMessage()).isEqualTo(
    channelRead(dataFrame(STREAM_ID, false, content()));
        = enqueue(new SendGrpcFrameCommand(streamTransportState, content(), true));
    verifyWrite().writeRstStream(eq(ctx()), eq(STREAM_ID), eq(Http2Error.CANCEL.code()),
    }
  }
    ArgumentCaptor<Status> captor = ArgumentCaptor.forClass(Status.class);
    assertEquals(1048576, actualWindowSize);
  }
        transportTracer,
        captor.getValue().get(Metadata.Key.of("magic", Metadata.ASCII_STRING_MARSHALLER)));


          Unpooled.copiedBuffer("too_many_pings", UTF_8)));
    lifecycleManager.notifyShutdown(status, SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    handler().channelInactive(ctx());
    ChannelFuture future2 = enqueue(new CancelClientStreamCommand(streamTransportState, status));
    cancelStream(Status.CANCELLED);
  @Test
    ChannelFuture future = cancelStream(Status.CANCELLED);
      }
    streamTransportState.setListener(streamListener);
    // But now one is sent
    channelRead(pingFrame(true, 1234));
        captor.getValue().getDescription());
      assertTrue(MessageFormat.format(logRef.get().getMessage(), logRef.get().getParameters())
        transportTracer);
  public void bdpPingAllowedAfterSendingData() throws Exception {
        lifecycleManager,
      public long read() {

      Http2Headers headers, NettyClientStream.TransportState stream) {
import io.grpc.internal.StatsTraceContext;

    channelRead(goAwayFrame(streamId));
  }
  public void bdpPingAvoidsTooManyPingsOnSpecialServers() throws Exception {

import com.google.common.base.Stopwatch;
        .add(CONTENT_TYPE_HEADER, CONTENT_TYPE_GRPC)
    int actualInitialWindowSize = localFlowController.initialWindowSize(connectionStream);

    maxHeaderListSize = 8000;
        .scheme(HTTPS)
    assertEquals(STREAM_ID, streamTransportState.id());
import java.util.Queue;
    TransportStateImpl newStreamTransportState = new TransportStateImpl(
            @Override

import static io.grpc.netty.Utils.TE_TRAILERS;
      invocationCount++;
  @Test
    ByteBuf serializedSettings = serializeSettings(new Http2Settings());
import static org.mockito.Mockito.never;
      @Override
 *     http://www.apache.org/licenses/LICENSE-2.0
        newCreateStreamCommand(grpcHeaders, streamTransportState));
  private ManagedClientTransport.Listener listener;
                  new CertificateException("Peer verification failed"))).build())
  @Test

          StatsTraceContext.NOOP,
  public void receivedResetWithCanceCode() throws Exception {
    assertThat(Status.fromThrowable(future2.cause()).getCode()).isEqualTo(Status.Code.UNAVAILABLE);
    final AtomicReference<LogRecord> logRef = new AtomicReference<>();
                  (StreamListener.MessageProducer) invocation.getArguments()[0];
    // callback2 piggy-backed on same operation
  public void nonExistentStream() throws Exception {
  }
import com.google.errorprone.annotations.CanIgnoreReturnValue;

        null,
    Http2Headers grpcHeadersWithoutAuthority = new DefaultHttp2Headers()
            .add(as("auth"), as("sometoken"))
  }
    NettyClientHandler.enablePerRpcAuthorityCheck = true;

    assertTrue(future.isDone());
      assertThat(e.getCause().getMessage()).isEqualTo("UNAVAILABLE: Missing authority header");
            grpcHeadersWithoutAuthority, streamTransportState));
    channelRead(rstStreamFrame(streamId, (int) Http2Error.CANCEL.code()));
    channelRead(dataFrame(STREAM_ID, false, content()));
    channelRead(goAwayFrame(0, 11 /* ENHANCE_YOUR_CALM */,
import io.grpc.Metadata;
    return stream;
import io.grpc.netty.GrpcHttp2HeadersUtils.GrpcHttp2ClientHeadersDecoder;
                (StreamListener.MessageProducer) invocation.getArguments()[0];
  private NettyClientStream.TransportState streamTransportState;
    content.writerIndex(content.capacity());
    // total head size of 7999, soft limit = 2000 and max = 8000.
  public void authorityVerificationFailure_streamCreationFails() throws Exception {
  }
        .closed(any(Status.class), any(RpcProgress.class), any(Metadata.class));
    long roundTripTime;
  @Test

        DEFAULT_MAX_MESSAGE_SIZE,
    return new AsciiString(string);
    handler().setAutoTuneFlowControl(true);
    assertEquals(Status.UNAVAILABLE.getCode(), captor.getValue().getCode());
  }

  private Http2Headers grpcHeaders;
import java.util.logging.Logger;
    assertArrayEquals(ByteBufUtil.getBytes(content()), ByteStreams.toByteArray(message));
    receiveMaxConcurrentStreams(0);
import com.google.common.base.Supplier;
import static org.junit.Assert.assertNotNull;
    // No ping was sent

    assertFalse(createFuture.isDone());
    handler().setAutoTuneFlowControl(true);
  @Test
    assertThat(statusArgumentCaptor.getValue().getCode()).isEqualTo(Status.Code.RESOURCE_EXHAUSTED);
  public void receivedGoAwayShouldFailUnknownStreams() throws Exception {
import io.grpc.internal.ClientTransport;

    channelRead(frame);
    handler().startWriteQueue(channel());
    verify(streamListener).closed(eq(Status.CANCELLED), same(PROCESSED), any(Metadata.class));
      stream = new NettyClientStream(streamTransportState,
        NettyClientHandler handler,

import io.grpc.Attributes;
    assertEquals(0, callback.invocationCount);
    Http2Headers headers = new DefaultHttp2Headers().status(STATUS_OK)

  }
          .filterTransport(ArgumentMatchers.any(Attributes.class));
      }
        transportTracer);
    Supplier<Stopwatch> stopwatchSupplier = new Supplier<Stopwatch>() {
  @Rule
import java.util.concurrent.atomic.AtomicReference;
import org.junit.Before;

        connection,
        .path(as("/fakemethod"))
