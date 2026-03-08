    assertThat(cancelReason.getCode()).isEqualTo(Status.INTERNAL.getCode());
    Http2Headers headers = new DefaultHttp2Headers().status(STATUS_OK).set(CONTENT_TYPE_HEADER,
    stream.flush();
import com.google.common.io.BaseEncoding;
    stream().transportState().setId(STREAM_ID);
    super.inboundMessageShouldCallListener();
import java.io.ByteArrayInputStream;
  public void closeShouldSucceed() {

  private Http2Headers grpcResponseHeaders() {
        new Metadata(),
    stream().transportState().transportHeadersReceived(grpcResponseHeaders(), false);
          StatsTraceContext.NOOP,
  @Test
    stream().transportState().transportReportStatus(errorStatus, true, new Metadata());
  }
    stream().transportState().setId(STREAM_ID);
  public void inboundStatusShouldSetStatus() throws Exception {
import static org.mockito.Mockito.verifyNoMoreInteractions;
    stream().transportState().transportHeadersReceived(headers, false);
    stream = new NettyClientStream(
import static org.junit.Assert.assertEquals;

        AsciiString.of("localhost"),
            public Void answer(InvocationOnMock invocation) throws Throwable {
    inOrder.verify(writeQueue).enqueue(any(CreateStreamCommand.class), eq(false));
    verify(channel, never()).writeAndFlush(any(CancelClientStreamCommand.class));
import com.google.common.collect.ImmutableListMultimap;
        .forClass(CancelClientStreamCommand.class);
  // Must be initialized before @Before, because it is used by createStream()
    assertEquals(Status.INTERNAL.getCode(), captor.getValue().getCode());
import io.grpc.Status;
    verify(channel, never()).writeAndFlush(any(CancelClientStreamCommand.class));

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    inOrder.verifyNoMoreInteractions();
    // Now set the error status.
    Status errorStatus = Status.INTERNAL;
    // Verify that any other failures do not produce another CancelClientStreamCommand in the queue.
  @Override
import static org.mockito.ArgumentMatchers.same;
    verify(writeQueue).enqueue(cmdCap.capture(), eq(false));
        channel,
    verify(listener).closed(captor.capture(), same(PROCESSED), any(Metadata.class));
  }
  @Test
    // of them to fail, which allows us to assert that only a single cancel is sent, and the stream

  }
    verify(listener).headersRead(any(Metadata.class));
        .containsEntry(
    verify(listener).closed(eq(errorStatus), same(PROCESSED), any(Metadata.class));
    // cancellation.
    stream().transportState().setId(STREAM_ID);
    stream().transportState().transportHeadersReceived(trailers, true);
  @Test
 * you may not use this file except in compliance with the License.
    stream().transportState().setId(STREAM_ID);


  private NettyClientStream stream() {

  }
          channel.eventLoop(),
        Status.fromThrowable(new RuntimeException("fake")), true, new Metadata());
  }
    return listenerMessageQueue;
    assertEquals(Status.Code.UNKNOWN, status.getCode());
  private Http2Headers grpcResponseTrailers(Status status) {
    // Receive headers first so that it's a valid GRPC response.
import org.mockito.Mock;
          // Get enqueue() innovations only
    stream().transportState().setId(STREAM_ID);

  @SuppressWarnings("unchecked")
    // Receive headers first so that it's a valid GRPC response.
  }
import io.grpc.Metadata;

        .get(Metadata.Key.of("random", Metadata.ASCII_STRING_MARSHALLER)));
import io.grpc.internal.ClientStreamListener.RpcProgress;

    stream.start(listener);
/*
    return stream;
    // Verify that failed SendGrpcFrameCommand results in immediate CancelClientStreamCommand.
  public void deframedDataAfterCancelShouldBeIgnored() throws Exception {
    Metadata trailers = new Metadata();
        Iterables.filter(

import org.mockito.Mockito;
 * Licensed under the Apache License, Version 2.0 (the "License");
    // sent
              InputStream message;
import static io.grpc.internal.GrpcUtil.DEFAULT_MAX_MESSAGE_SIZE;

    assertNull("no additional message expected", listenerMessageQueue.poll());
import static org.mockito.Mockito.reset;
            stream.transportState(), messageFrame(MESSAGE).slice(5, 11), false)),
    stream().transportState().transportDataReceived(Unpooled.copiedBuffer(MESSAGE, UTF_8), true);
              }
  private ByteBuf simpleGrpcFrame() {

        StatsTraceContext.NOOP,
    // frame write failure, cancel).
    // Only allow the first to be delivered.
    // Creating a GET method
    // Two writes occur, one for the GRPC frame header and the second with the payload
        .setRequestMarshaller(marshaller)
        CallOptions.DEFAULT,
    listener = mock(ClientStreamListener.class);
    return stream;
    public TransportStateImpl(NettyClientHandler handler, int maxMessageSize) {
    inOrder.verify(writeQueue).enqueue(any(SendGrpcFrameCommand.class), eq(false));
    Status errorStatus = Status.INTERNAL;
  }
    Http2Headers trailers = new DefaultHttp2Headers()
    assertNotNull("message expected", listenerMessageQueue.poll());
@RunWith(JUnit4.class)
    verify(writeQueue, never()).enqueue(isA(CancelClientStreamCommand.class), eq(true));
    stream().halfClose();
              StreamListener.MessageProducer producer =
  public void writeFrameFutureFailedShouldCancelRpc() {
import java.util.LinkedList;
    assertThat(ImmutableListMultimap.copyOf(cmdCap.getValue().headers()))
    return Unpooled.wrappedBuffer(new byte[] {0, 0, 0, 0, 2, 3, 14});
  @Override
    inOrder.verify(writeQueue).enqueue(any(SendGrpcFrameCommand.class), eq(true));
    stream().cancel(Status.CANCELLED);
import java.io.InputStream;
    stream().transportState().setId(STREAM_ID);
        .messagesAvailable(ArgumentMatchers.<StreamListener.MessageProducer>any());
  @Test

import java.util.Queue;
        // Get the third invocation of enqueue()

        any(Status.class), any(RpcProgress.class), any(Metadata.class));
  }
    Http2Headers headers = grpcResponseHeaders();
        .containsEntry(Utils.USER_AGENT, AsciiString.of("good agent"));
 * Copyright 2014 The gRPC Authors
    stream().transportState().setId(STREAM_ID);
        .setSuccess();
    assertTrue(status.getDescription().contains("content-type"));
import io.netty.handler.codec.http2.Http2Headers;
  }
    // Verify listener closed.
    // We are now waiting for 100 bytes of error context on the stream, cancel has not yet been
            @Override
    verify(writeQueue).enqueue(isA(CancelClientStreamCommand.class), eq(true));
    ImmutableListMultimap<CharSequence, CharSequence> headers =
    // only one CancelClientStreamCommand enqueued, and is the third enqueued command (create,
    assertEquals(commandCaptor.getValue().reason(), Status.DEADLINE_EXCEEDED);
import org.junit.runners.JUnit4;
import static com.google.common.truth.Truth.assertThat;
        false);
import static io.netty.util.CharsetUtil.UTF_8;
 *
        CallOptions.DEFAULT,
    verify(listener).onReady();
    verify(writeQueue).enqueue(cmdCap.capture(), eq(true));
    assertNull("no additional message expected", listenerMessageQueue.poll());
    assertFalse(stream.isReady());
    stream().cancel(Status.DEADLINE_EXCEEDED);

    MethodDescriptor<?, ?> descriptor = MethodDescriptor.<Void, Void>newBuilder()
    ArgumentCaptor<CancelClientStreamCommand> commandCaptor =
        eq(new SendGrpcFrameCommand(stream.transportState(), messageFrame(MESSAGE), false)),
    verify(listener).closed(captor.capture(), same(PROCESSED), any(Metadata.class));
  protected ClientStreamListener listener;
  protected void sendHeadersIfServer() {}
  public void invalidInboundHeadersCancelStream() throws Exception {
import io.grpc.MethodDescriptor;
    stream().transportState().setId(STREAM_ID);
        CallOptions.DEFAULT,
    stream().transportState().transportDataReceived(simpleGrpcFrame(), false);
          CallOptions.DEFAULT);
        AsciiString.of("good agent"),
  private final Queue<InputStream> listenerMessageQueue = new LinkedList<>();
      .build();

  @Test
    ArgumentCaptor<CreateStreamCommand> cmdCap = ArgumentCaptor.forClass(CreateStreamCommand.class);

    // Fail all SendGrpcFrameCommands command sent to the queue.
import static org.mockito.ArgumentMatchers.anyBoolean;
        false);
            eq(false));
    verify(listener).closed(same(Status.OK), same(PROCESSED), any(Metadata.class));
import io.grpc.internal.StatsTraceContext;
    assertTrue(stream.isReady());

  public void invalidInboundContentTypeShouldCancelStream() {
    verify(listener).closed(captor.capture(), same(PROCESSED), metadataCaptor.capture());

    stream().transportState().transportReportStatus(Status.CANCELLED, true, trailers);
    stream().transportState().transportDataReceived(simpleGrpcFrame(), false);



        new TransportStateImpl(handler, DEFAULT_MAX_MESSAGE_SIZE),
    stream.flush();
    stream().transportState().transportHeadersReceived(grpcResponseTrailers(Status.INTERNAL), true);
  private class TransportStateImpl extends NettyClientStream.TransportState {
import static org.mockito.ArgumentMatchers.isA;
    stream().transportState().transportHeadersReceived(grpcResponseHeaders(), false);
import io.netty.channel.ChannelFuture;
    headers.remove(CONTENT_TYPE_HEADER);
    stream().transportState().transportDataReceived(Unpooled.buffer(1000).writeZero(1000), false);
              while ((message = producer.next()) != null) {
    stream().request(1);
    assertNull(captor.getValue().reason());
    Http2Headers headers = grpcResponseHeaders();
      .setType(MethodDescriptor.MethodType.UNARY)
    when(handler.getWriteQueue()).thenReturn(writeQueue);
        .setSafe(true)
          new Answer<Void>() {

      super(
    assertEquals(commandCaptor.getValue().reason(), Status.CANCELLED);
  @Test
  }
    verify(writeQueue).enqueue(captor.capture(), eq(true));
        new TransportStateImpl(handler, DEFAULT_MAX_MESSAGE_SIZE),
import org.mockito.ArgumentCaptor;
    stream.start(listener);
    assertEquals(Status.Code.INTERNAL, captor.getValue().getCode());
    stream().transportState().transportHeadersReceived(grpcResponseTrailers(Status.OK), true);
        AsciiString.of("agent"),

            new AsciiString("application/bad", UTF_8));
    stream().transportState().setId(STREAM_ID);
    assertThat(cancelReason.getCause()).isEqualTo(h2Error);
    headers.status(new AsciiString("500"));
  public void inboundTrailersBeforeHalfCloseSendsRstStream() {
public class NettyClientStreamTest extends NettyStreamTestBase<NettyClientStream> {
 * distributed under the License is distributed on an "AS IS" BASIS,
        false);
import static org.mockito.Mockito.when;
    stream().transportState().transportHeadersReceived(headers, false);
    verifyNoMoreInteractions(listener);
 * Unless required by applicable law or agreed to in writing, software
        channel,


  @Mock
    // Remove once b/16290036 is fixed.
          maxMessageSize,
    // Force stream creation.
  @Test
    stream().transportState().transportHeadersReceived(grpcResponseHeaders(), false);
        .setFullMethodName("testService/test")
  }
 */
  @Test
  public void setUp() {
import io.grpc.internal.TransportTracer;
  @Override
import static org.junit.Assert.assertNotNull;
        methodDescriptor,

 * See the License for the specific language governing permissions and
import java.io.BufferedInputStream;
  }
  }
        .setIdempotent(true)

        transportTracer,
  @Before
    Status status = captor.getValue();
import io.grpc.netty.WriteQueue.QueuedCommand;

  }
    verify(writeQueue).enqueue(commandCaptor.capture(), eq(true));
  @Test
  public void setStatusWithOkShouldCloseStream() {
    stream().request(1);
        AsciiString.of("localhost"),
    NettyClientStream stream = new NettyClientStream(
 *     http://www.apache.org/licenses/LICENSE-2.0
    when(writeQueue.enqueue(any(QueuedCommand.class), anyBoolean())).thenReturn(completedPromise);
    return Utils.convertTrailers(trailers, true);
        new Metadata(),
    stream.start(listener);
import static io.grpc.netty.NettyTestUtil.messageFrame;
    // Receive headers first so that it's a valid GRPC response.


    // Force stream creation.
    metadata.put(GrpcUtil.USER_AGENT_KEY, "bad agent");
  protected void closeStream() {
    // Normal stream create and write frame.
        AsciiString.of("agent"),
  @Override
  @Test
    ArgumentCaptor<Status> captor = ArgumentCaptor.forClass(Status.class);

    stream.transportState().setHttp2Stream(http2Stream);
    stream().transportState().transportHeadersReceived(grpcResponseHeaders(), false);
  public void cancelShouldStillSendCommandIfStreamNotCreatedToCancelCreation() {
        true);
    // Receive headers first so that it's a valid GRPC response.
    assertEquals(Status.Code.INTERNAL, captor.getValue().getCode());
    // Set stream id to indicate it has been created

  public void inboundHeadersShouldCallListenerHeadersRead() throws Exception {
  private final TransportTracer transportTracer = new TransportTracer();
    ArgumentCaptor<CreateStreamCommand> cmdCap = ArgumentCaptor.forClass(CreateStreamCommand.class);
  @Test
    }
    // Receive error trailers. The server status will not be processed until after all of the
        transportTracer,

    stream().request(1);
  @Test
  public void cancelShouldSendCommand() {
  }
    // Write multiple messages to ensure multiple SendGrpcFrameCommand are enqueued. We set up all
    stream().transportState().transportHeadersReceived(grpcResponseTrailers(Status.INTERNAL), true);
        .setType(MethodDescriptor.MethodType.UNARY)
    }
        AsciiString.of("agent"),

import static io.netty.handler.codec.http2.Http2Exception.connectionError;
          transportTracer,
    byte[] msg = smallMessage();
    return listener;
        StatsTraceContext.NOOP,
        eq(new SendGrpcFrameCommand(
  @Mock
        .setResponseMarshaller(marshaller)
      .setResponseMarshaller(marshaller)
  }
  }
 * You may obtain a copy of the License at
  public void setStatusWithOkShouldNotOverrideError() {
    stream.halfClose();
    stream().transportState().transportHeadersReceived(grpcResponseHeaders(), false);
        AsciiString.of("http"),
    stream.writeMessage(new ByteArrayInputStream(smallMessage()));
        StatsTraceContext.NOOP,
  }
    ArgumentCaptor<Metadata> metadataCaptor = ArgumentCaptor.forClass(Metadata.class);
                stream.transportState(), messageFrame(MESSAGE).slice(0, 5), false)),
        channel,

  }
        transportTracer,
            AsciiString.of(":path"),
          })
import static org.mockito.ArgumentMatchers.eq;
        transportTracer,
 *

        new TransportStateImpl(handler, DEFAULT_MAX_MESSAGE_SIZE),
    stream.writeMessage(new BufferedInputStream(new ByteArrayInputStream(msg)));
    stream().transportState().transportHeadersReceived(grpcResponseTrailers(Status.OK), true);
import io.grpc.CallOptions;

  }
        methodDescriptor,
    // Force stream creation.
    listener = mock(ClientStreamListener.class);
    @SuppressWarnings("DirectInvocationOnMock")

    return new DefaultHttp2Headers()
    InOrder inOrder = Mockito.inOrder(writeQueue);


  @Test
import org.mockito.InOrder;
  @Test
  public void setStatusWithErrorShouldNotOverridePreviousError() {
    verify(writeQueue).enqueue(commandCaptor.capture(), eq(true));
    // The framer reports the message count when the payload is completely written
    verify(writeQueue).enqueue(
    byte[] msg = smallMessage();
import io.grpc.internal.ClientStreamListener;
  @Test
          invocation -> invocation.getMethod().getName().equals("enqueue")),
import static io.grpc.netty.Utils.CONTENT_TYPE_GRPC;
import static org.mockito.Mockito.doAnswer;
    stream().cancel(Status.CANCELLED);
  public void setHttp2StreamShouldNotifyReady() {
import static io.grpc.internal.ClientStreamListener.RpcProgress.PROCESSED;
    assertThat(headers)
    // data frames have been processed. Since cancellation will interrupt message delivery,
    stream().transportState().setId(STREAM_ID);

    stream.halfClose();
import io.netty.handler.codec.http2.Http2Exception;
import static org.mockito.Mockito.never;

    // Verify a cancel stream with reason=null is sent to the handler.
        .build();

    verify(listener).closed(captor.capture(), same(PROCESSED), metadataCaptor.capture());
          Mockito.mockingDetails(writeQueue).getInvocations(),
    Metadata metadata = new Metadata();
  }
    stream().transportState().setId(STREAM_ID);
    stream.flush();
        // Get the first argument (QueuedCommand command)
    assertEquals("application/bad", metadataCaptor.getValue()


  private MethodDescriptor<?, ?> methodDescriptor = MethodDescriptor.<Void, Void>newBuilder()
    assertThat(headers).containsEntry(AsciiString.of(":method"), Utils.HTTP_GET_METHOD);
    verify(listener, never()).onReady();
  @Test
import static org.junit.Assert.assertTrue;
import io.netty.channel.DefaultChannelPromise;
    inOrder.verify(writeQueue).enqueue(any(CancelClientStreamCommand.class), eq(true));
  @Override
  @Test

        new DefaultChannelPromise(channel).setFailure(h2Error));
    stream().transportState().transportHeadersReceived(grpcResponseTrailers(Status.OK), true);
      return Utils.statusFromThrowable(f.cause());
        AsciiString.of("http"),

  }
          "methodName",

    stream().transportState().transportReportStatus(Status.OK, true, new Metadata());
  }
    NettyClientStream stream = new NettyClientStream(
        ArgumentCaptor.forClass(CancelClientStreamCommand.class);
    stream.writeMessage(new ByteArrayInputStream(msg));
    ArgumentCaptor<CancelClientStreamCommand> captor = ArgumentCaptor
  public void inboundMessageShouldCallListener() throws Exception {
  @Test

    stream.transportState().setId(STREAM_ID);
 * Tests for {@link NettyClientStream}.

    // Verify that the first was delivered.
    stream().transportState().transportReportStatus(
        descriptor,

  public void inboundTrailersClosesCall() throws Exception {
    // Verify that the message was delivered.
            eq(new SendGrpcFrameCommand(
            AsciiString.of("/testService/test?" + BaseEncoding.base64().encode(msg)));
  public void inboundTrailersAfterHalfCloseDoesNotSendRstStream() {

  public void writeMessageShouldSendRequestUnknownLength() throws Exception {
                listenerMessageQueue.add(message);
import io.grpc.InternalStatus;
        .get(Metadata.Key.of("Content-Type", Metadata.ASCII_STRING_MARSHALLER)));
        new Metadata(),
  protected Queue<InputStream> listenerMessageQueue() {
    inOrder.verify(writeQueue, atLeast(0)).enqueue(any(SendGrpcFrameCommand.class), eq(false));
  /** Set up for test. */
    doAnswer(

import static org.junit.Assert.assertNull;
              return null;
    stream.transportState().setHttp2Stream(http2Stream);
    Status errorStatus = Status.INTERNAL;
  @Test
    verify(listener).closed(same(cancelReason), eq(PROCESSED), any(Metadata.class));
    stream.start(listener);
    // Receive a DATA frame with EOS set.
    // Verify that the listener was only notified of the first message, not the second.
    stream.writeMessage(new ByteArrayInputStream(msg));
    CancelClientStreamCommand cancelCommand = Iterables.get(
import org.junit.Before;
    ArgumentCaptor<CancelClientStreamCommand> commandCaptor =
    stream().transportState().setId(STREAM_ID);
                  (StreamListener.MessageProducer) invocation.getArguments()[0];
    // isn't spammed with multiple RST_STREAM.
/**
import io.netty.buffer.Unpooled;
    Mockito.reset(writeQueue);
    headers.set("random", "4");
    stream = new NettyClientStream(new TransportStateImpl(handler, DEFAULT_MAX_MESSAGE_SIZE),
  }
    stream().cancel(Status.CANCELLED);
  @Test

  @Test
        2)

    stream.writeMessage(new ByteArrayInputStream(largeMessage()));
    stream.flush();
    verify(listener).closed(eq(Status.CANCELLED), same(PROCESSED), eq(trailers));
    ArgumentCaptor<Status> captor = ArgumentCaptor.forClass(Status.class);
    verify(listener, never()).closed(
        methodDescriptor,
    protected Status statusFromFailedFuture(ChannelFuture f) {
  protected ClientStreamListener listener() {
        .when(listener)
    verify(writeQueue).enqueue(isA(CancelClientStreamCommand.class), eq(true));
package io.grpc.netty;
import static io.grpc.netty.Utils.CONTENT_TYPE_HEADER;
    assertEquals("4", metadataCaptor.getValue()
  public void deadlineExceededCancelShouldSendCommand() {

import static org.mockito.Mockito.atLeast;
  protected NettyClientStream createStream() {
    // Now verify that cancel is sent and an error is reported to the listener
 */
import static org.mockito.Mockito.mock;
    verify(writeQueue).enqueue(
  }
        .getArgument(0);

    stream().transportState().setId(STREAM_ID);
        .set(CONTENT_TYPE_HEADER, CONTENT_TYPE_GRPC);
        .set(new AsciiString("grpc-status", UTF_8), new AsciiString("0", UTF_8));
    Metadata trailers = Utils.convertTrailers(grpcResponseTrailers(Status.CANCELLED));
import static org.mockito.ArgumentMatchers.any;

  }
    assertNull("no additional message expected", listenerMessageQueue.poll());
        .status(STATUS_OK)
import static org.mockito.Mockito.verify;
import io.grpc.internal.GrpcUtil;

 * limitations under the License.
  @Override
  }
    reset(listener);
import io.netty.util.AsciiString;
  }
import org.junit.runner.RunWith;
    verify(listener).closed(any(Status.class), same(PROCESSED), any(Metadata.class));
    stream().transportState().transportHeadersReceived(headers, false);
            }
    stream().transportState().transportReportStatus(Status.OK, true, new Metadata());
    assertNotNull("message expected", listenerMessageQueue.poll());
    // Receive 2 consecutive empty frames. Only one is delivered at a time to the listener.
import org.junit.Test;
        ImmutableListMultimap.copyOf(cmdCap.getValue().headers());
  }
  @Test
import org.mockito.ArgumentMatchers;
    stream().transportState().transportReportStatus(errorStatus, true, new Metadata());
    assertEquals(Status.UNKNOWN.getCode(), captor.getValue().getCode());
    stream().transportState().setId(STREAM_ID);
import io.netty.handler.codec.http2.DefaultHttp2Headers;
    ArgumentCaptor<Status> captor = ArgumentCaptor.forClass(Status.class);
    // Now allow the delivery of the second.
import io.netty.channel.ChannelPromise;
  public void nonGrpcResponseShouldSetStatus() throws Exception {
    @Override
        new Metadata(),
  @Test
    stream().transportState().setId(STREAM_ID);
    when(writeQueue.enqueue(any(SendGrpcFrameCommand.class), anyBoolean())).thenReturn(
        AsciiString.of("http"),
  @Test
  }
    ChannelPromise completedPromise = new DefaultChannelPromise(channel)
  public void writeMessageShouldSendRequest() throws Exception {
          handler,
        ArgumentCaptor.forClass(CancelClientStreamCommand.class);

  }

  protected NettyClientHandler handler;
    stream().transportState().transportHeadersReceived(grpcResponseHeaders(), false);
    stream().transportState().transportDataReceived(Unpooled.buffer(100).writeZero(100), false);
import static org.junit.Assert.assertFalse;
    super.setUp();
    Http2Exception h2Error = connectionError(PROTOCOL_ERROR, "Stream does not exist %d", STREAM_ID);
  @Override
    // Set stream id to indicate it has been created

        CallOptions.DEFAULT,
      .setFullMethodName("testService/test")
    // this status will never be processed and the listener will instead only see the

  }
        channel,
        AsciiString.of("localhost"),
    Status cancelReason = cancelCommand.reason();
import static io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR;
    stream().transportState().setHttp2Stream(http2Stream);
  public void dataFrameWithEosShouldDeframeAndThenFail() {

        AsciiString.of("localhost"),
    byte[] msg = smallMessage();
import org.mockito.stubbing.Answer;
        AsciiString.of("http"),

import com.google.common.collect.Iterables;
    trailers.put(InternalStatus.CODE_KEY, status);
  public void getRequestSentThroughHeader() {
  public void setStatusWithErrorShouldCloseStream() {
    stream().transportState().setId(STREAM_ID);
    verify(listener).closed(captor.capture(), same(PROCESSED), any(Metadata.class));
    stream().transportState().transportDataReceived(simpleGrpcFrame(), true);
    ArgumentCaptor<Metadata> metadataCaptor = ArgumentCaptor.forClass(Metadata.class);
        StatsTraceContext.NOOP,
    verify(listener).closed(any(Status.class), same(PROCESSED), any(Metadata.class));
    stream().transportState().setId(STREAM_ID);
import io.grpc.internal.StreamListener;

 *
        eq(true));


  private MethodDescriptor.Marshaller<Void> marshaller = mock(MethodDescriptor.Marshaller.class);
      .setRequestMarshaller(marshaller)
import org.mockito.invocation.InvocationOnMock;
    stream().transportState().transportHeadersReceived(grpcResponseHeaders(), false);

import static io.grpc.netty.Utils.STATUS_OK;
    stream().transportState().transportReportStatus(errorStatus, true, new Metadata());
    ArgumentCaptor<Status> captor = ArgumentCaptor.forClass(Status.class);
  }
    stream().transportState().setId(STREAM_ID);
    // Set stream id to indicate it has been created
        eq(true));
  }
    // Get the CancelClientStreamCommand written to the queue. Above we verified that there is
  @Test
  public void removeUserAgentFromApplicationHeaders() {
    ArgumentCaptor<Status> captor = ArgumentCaptor.forClass(Status.class);
import io.netty.buffer.ByteBuf;
  }
}
    super.inboundMessageShouldCallListener();
    verify(writeQueue).enqueue(
