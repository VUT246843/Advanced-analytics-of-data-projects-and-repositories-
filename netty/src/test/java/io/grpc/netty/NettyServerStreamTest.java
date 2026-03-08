    return commands.get(0);


        .containsExactlyEntriesIn(expectedHeaders);
  protected ServerStreamListener serverListener;
    stream().close(Status.OK, trailers);
    stream.flush();
    assertThat(ImmutableListMultimap.copyOf(sendHeaders.headers()))
    ArgumentCaptor<SendResponseHeadersCommand> cmdCap =
    stream.flush();
 * You may obtain a copy of the License at
    assertThat(cancelReason.getCause()).isEqualTo(h2Error);
  @Test
    stream.writeMessage(new ByteArrayInputStream(smallMessage()));
        ArgumentCaptor.forClass(SendResponseHeadersCommand.class);
              InputStream message;
  @Test
    ArgumentCaptor<SendResponseHeadersCommand> sendHeadersCap =
 * Copyright 2014 The gRPC Authors
  @Override
  @Mock
import org.mockito.InOrder;
    verify(channel, never()).writeAndFlush(any(SendResponseHeadersCommand.class));
        ArgumentCaptor.forClass(SendResponseHeadersCommand.class);
    ListMultimap<CharSequence, CharSequence> expectedHeaders =
    stream().close(Status.OK, new Metadata());
    Metadata headers3 = new Metadata();
    assertThat(cmd.endOfStream()).isTrue();
        eq(new SendGrpcFrameCommand(stream.transportState(), messageFrame(MESSAGE), false)),
              && invocation.getArgument(0) instanceof CancelServerStreamCommand),


 */
import org.mockito.ArgumentMatchers;
  private Metadata trailers = new Metadata();
    // Verify that failed SendGrpcFrameCommand results in immediate CancelServerStreamCommand.
import com.google.common.collect.Lists;
    headers3.put(Metadata.Key.of("writeHeaders", Metadata.ASCII_STRING_MARSHALLER), "3");
        ImmutableListMultimap.copyOf(new DefaultHttp2Headers()
        ArgumentCaptor.forClass(SendResponseHeadersCommand.class);
import io.netty.handler.codec.http2.Http2Exception;
  @Test
  }

    verify(writeQueue).enqueue(cancelCmdCap.capture(), eq(true));
        ArgumentCaptor.forClass(SendResponseHeadersCommand.class);

  protected ServerStreamListener listener() {
  }
import org.junit.runners.JUnit4;

  @Override
  @Override
import static org.mockito.Mockito.verifyNoInteractions;
import io.grpc.internal.StreamListener;
import org.mockito.Mockito;
    assertThat(actualCmd.wantsHeaders()).isTrue();
            ArgumentCaptor.forClass(CancelServerStreamCommand.class);

    ArgumentCaptor<SendResponseHeadersCommand> sendHeadersCap =
    ListMultimap<CharSequence, CharSequence> expectedHeaders =

    ArgumentCaptor<CancelServerStreamCommand> cancelCmdCap =
    stream().transportState().complete();
    assertThat(cancelReason.getCode()).isEqualTo(Status.INTERNAL.getCode());
 *
    ListMultimap<CharSequence, CharSequence> expectedHeaders =
    stream.flush();

    reset(listener());
  }
import static io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR;
    ListMultimap<CharSequence, CharSequence> expectedHeaders =
import static org.mockito.Mockito.verify;
    stream().close(Status.OK, new Metadata());
    verify(serverListener).closed(same(status));
    assertThat(cmd.stream()).isSameInstanceAs(stream.transportState());
    verifyWriteFutureFailure(h2Error);
import org.junit.runner.RunWith;
import static org.mockito.Mockito.atLeastOnce;
  private CancelServerStreamCommand findCancelServerStreamCommand() {

    assertNull("no message expected", listenerMessageQueue.poll());
    super.setUp();
    Metadata headers = new Metadata();
    stream.request(1);
    Status status = Status.INTERNAL.withCause(new Throwable());
        Iterables.transform(
  private void verifyWriteFutureFailure(Http2Exception h2Error) {
        ArgumentCaptor.forClass(SendResponseHeadersCommand.class);
    verifyNoInteractions(serverListener);
    stream.writeMessage(new ByteArrayInputStream(msg));
import java.io.InputStream;
    verify(serverListener, atLeastOnce()).onReady();
    // Check the error that caused the future write failure propagated via Status.
@RunWith(JUnit4.class)
        .containsExactlyEntriesIn(expectedHeaders);
        ImmutableListMultimap.copyOf(new DefaultHttp2Headers()
    assertNull("no message expected", listenerMessageQueue.poll());
    verify(writeQueue).enqueue(sendHeadersCap.capture(), eq(true));
    verify(serverListener).closed(Status.OK);
  public void emptyFramerShouldSendNoPayload() {
    verify(writeQueue).enqueue(

            .status(new AsciiString("200"))
  }

    when(writeQueue.enqueue(any(SendResponseHeadersCommand.class), eq(true))).thenReturn(
import static org.mockito.Mockito.never;
    // Verify CancelServerStreamCommand enqueued once, right after first SendGrpcFrameCommand.
        .containsExactlyEntriesIn(expectedHeaders);
              // Find the cancel commands.
  @Override
            .set(new AsciiString("content-type"), new AsciiString("application/grpc"))
          invocation -> invocation.getArgument(0, CancelServerStreamCommand.class)));
  @Test
import io.grpc.internal.ServerStreamListener;
  public void writeHeadersShouldSendHeaders() throws Exception {
    verify(serverListener).closed(same(cancelReason));
  @Before
/** Unit tests for {@link NettyServerStream}. */
  @Test
        ImmutableListMultimap.copyOf(new DefaultHttp2Headers()
 * Unless required by applicable law or agreed to in writing, software
        .containsExactlyEntriesIn(expectedHeaders);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    Status status = Status.RESOURCE_EXHAUSTED
import com.google.common.collect.ImmutableListMultimap;
    stream.transportState().setListener(serverListener);

import java.io.ByteArrayInputStream;
    assertNull("no message expected", listenerMessageQueue.poll());
import com.google.common.base.Strings;
    ArgumentCaptor<SendResponseHeadersCommand> sendHeadersCap =
  @Test
  }


        ImmutableListMultimap.copyOf(new DefaultHttp2Headers()
    stream().close(Status.OK, trailers);
    stream().transportState().complete();
    // Ensure there's no CancelServerStreamCommand enqueued with flush=false.
    // Client half-closes. Listener gets halfClosed()
    verify(serverListener).closed(Status.OK);
import org.mockito.stubbing.Answer;
    stream().writeHeaders(headers, true);
  public void setUp() {

import com.google.common.collect.ListMultimap;
import static org.mockito.Mockito.atLeast;
    inOrder.verify(writeQueue).enqueue(any(headersCommandClass), anyBoolean());
  @SuppressWarnings("DirectInvocationOnMock")
import static org.mockito.ArgumentMatchers.any;
  public void writeFrameFutureFailedShouldCancelRpc() {
    NettyServerStream stream = new NettyServerStream(channel, state, Attributes.EMPTY,

            .set(new AsciiString("grpc-status"), new AsciiString("0")));
    inOrder.verify(writeQueue).enqueue(any(SendGrpcFrameCommand.class), eq(false));
  @Test
    InOrder inOrder = Mockito.inOrder(writeQueue);

  }
    NettyServerStream.TransportState state = new NettyServerStream.TransportState(
    Metadata headers1 = new Metadata();

    SendResponseHeadersCommand sendHeaders = sendHeadersCap.getValue();
    verify(writeQueue).enqueue(sendHeadersCap.capture(), eq(true));
import io.netty.buffer.EmptyByteBuf;

    assertThat(sendHeaders.endOfStream()).isTrue();
import com.google.common.collect.Iterables;
  private NettyServerHandler handler;
 *
import static com.google.common.truth.Truth.assertThat;
        new DefaultChannelPromise(channel).setFailure(h2Error));


  }
    assertThat(cmd.stream()).isSameInstanceAs(stream.transportState());
    stream().transportState().complete();

    inOrder.verify(writeQueue, atLeast(1)).enqueue(any(headersCommandClass), anyBoolean());

    stream().close(Status.ABORTED, new Metadata());
    // Note writeHeaders flush argument shouldn't matter for this test.
  }
    SendResponseHeadersCommand sendHeaders = sendHeadersCap.getValue();
            .status(new AsciiString("200"))
    assertNull("no message expected", listenerMessageQueue.poll());
                  (StreamListener.MessageProducer) invocation.getArguments()[0];
    inOrder.verify(writeQueue).enqueue(any(CancelServerStreamCommand.class), eq(true));
        "test-authority", statsTraceCtx);
    verify(writeQueue).enqueue(cmdCap.capture(), eq(true));
    // Write multiple messages to ensure multiple SendGrpcFrameCommand are enqueued. We set up all
    assertThat(sendHeaders.endOfStream()).isFalse();
    stream().transportState()
    assertThat(sendHeaders.stream()).isSameInstanceAs(stream.transportState());
  }
    inOrder.verifyNoMoreInteractions();
import io.netty.handler.codec.http2.DefaultHttp2Headers;


    verifyWriteFutureFailure(h2Error);
    headers2.put(Metadata.Key.of("writeHeaders", Metadata.ASCII_STRING_MARSHALLER), "2");
    Http2Exception h2Error = connectionError(PROTOCOL_ERROR, "Stream does not exist %d", STREAM_ID);
    when(writeQueue.enqueue(any(SendGrpcFrameCommand.class), anyBoolean())).thenReturn(
    when(writeQueue.enqueue(any(headersCommandClass), anyBoolean())).thenReturn(
    verify(channel, never()).writeAndFlush(any(SendGrpcFrameCommand.class));
    verify(listener()).onReady();

        .when(serverListener)
    // Sending and receiving complete. Listener gets closed()
            invocation -> invocation.getMethod().getName().equals("enqueue")
    TransportTracer transportTracer = new TransportTracer();
    assertThat(ImmutableListMultimap.copyOf(sendHeaders.headers()))

import static org.mockito.ArgumentMatchers.eq;
    verify(writeQueue).enqueue(sendHeadersCap.capture(), eq(true));
public class NettyServerStreamTest extends NettyStreamTestBase<NettyServerStream> {
        ImmutableListMultimap.copyOf(new DefaultHttp2Headers()
            .withDescription("gRPC message exceeds maximum size 128: 129");

    state.onStreamAllocated();
            .set(new AsciiString("grpc-status"), new AsciiString("0")));
          })

 *
              while ((message = producer.next()) != null) {
          Iterables.filter(

  }

        ImmutableListMultimap.copyOf(Utils.convertServerHeaders(headers));

            .status(new AsciiString("200"))
    return stream;
 * limitations under the License.
    Class<SendResponseHeadersCommand> headersCommandClass = SendResponseHeadersCommand.class;
    @SuppressWarnings("InlineMeInliner") // Requires Java 11
    // Error is sent on wire and ends the stream
    // Verify CancelServerStreamCommand enqueued once, right after first SendResponseHeadersCommand.
        new DefaultChannelPromise(channel).setFailure(h2Error));
            .set(new AsciiString("content-type"), new AsciiString("application/grpc"))
  }
  }
    InOrder inOrder = Mockito.inOrder(writeQueue);
    assertWithMessage("Expected exactly one CancelClientStreamCommand").that(commands).hasSize(1);
 * distributed under the License is distributed on an "AS IS" BASIS,
    headers1.put(Metadata.Key.of("writeHeaders", Metadata.ASCII_STRING_MARSHALLER), "1");
  }

  }
    assertThat(ImmutableListMultimap.copyOf(sendHeaders.headers()))
import static org.mockito.Mockito.verifyNoMoreInteractions;
    SendResponseHeadersCommand cmd = cmdCap.getValue();
  protected Queue<InputStream> listenerMessageQueue() {

import io.netty.channel.DefaultChannelPromise;
    stream.writeMessage(new ByteArrayInputStream(largeMessage()));
  public void writeMessageShouldSendResponse() throws Exception {
    assertThat(actualCmd.reason().getDescription()).isEqualTo(status.getDescription());
    assertThat(ImmutableListMultimap.copyOf(cmd.headers()))
    // of them to fail, which allows us to assert that only a single cancel is sent, and the stream
    stream.transportState().inboundDataReceived(messageFrame(oversizedMsg), false);
    // Verify onReady notification and then reset it.
  }
    // Prepare different headers to make it easier to distinguish in the error message.

  }
import static org.mockito.ArgumentMatchers.anyBoolean;
        true);
            public Void answer(InvocationOnMock invocation) throws Throwable {

    byte[] msg = smallMessage();
    assertNull("no message expected", listenerMessageQueue.poll());
  }
    verify(writeQueue).enqueue(
    verify(writeQueue).enqueue(cmdCap.capture(), eq(true));
        new DefaultChannelPromise(channel).setFailure(h2Error));
    when(handler.getWriteQueue()).thenReturn(writeQueue);

  public void writeTrailersFutureFailedShouldCancelRpc() {
    assertThat(sendHeaders.stream()).isSameInstanceAs(stream.transportState());

package io.grpc.netty;
    verifyWriteFutureFailure(h2Error);
    ArgumentCaptor<SendResponseHeadersCommand> sendHeadersCap =
    assertThat(sendHeaders.stream()).isSameInstanceAs(stream.transportState());
    verify(serverListener).closed(same(status));
  private final Queue<InputStream> listenerMessageQueue = new LinkedList<>();
  @Test
    inOrder.verify(writeQueue).enqueue(any(SendGrpcFrameCommand.class), eq(true));
  public void closeBeforeClientHalfCloseShouldSucceed() throws Exception {
  @Test
  }
            @Override
            .set(new AsciiString("grpc-status"), new AsciiString("0")));
            .set(Utils.CONTENT_TYPE_HEADER, Utils.CONTENT_TYPE_GRPC));

import java.util.List;
  }
                listenerMessageQueue.add(message);
    assertNull("no message expected", listenerMessageQueue.poll());
            }
    stream().writeHeaders(headers1, false);
    // Sending complete. Listener gets closed()
    StatsTraceContext statsTraceCtx = StatsTraceContext.NOOP;
    doAnswer(
    CancelServerStreamCommand actualCmd = cancelCmdCap.getValue();
    inOrder.verify(writeQueue, atLeast(0)).enqueue(any(SendGrpcFrameCommand.class), eq(false));
    return serverListener;
    // Sending complete. Listener gets closed()

    stream().close(Status.CANCELLED, trailers);

  public void cancelStreamShouldSucceed() {
    assertThat(ImmutableListMultimap.copyOf(sendHeaders.headers()))
import static io.netty.handler.codec.http2.Http2Exception.connectionError;

    // Verify the listener has closed.
  @Test

  }
    Http2Exception h2Error = connectionError(PROTOCOL_ERROR, "Stream does not exist %d", STREAM_ID);
    // Abort from the transport layer
        ArgumentCaptor.forClass(SendResponseHeadersCommand.class);
    stream().cancel(Status.DEADLINE_EXCEEDED);
  @Test
    // isn't spammed with multiple RST_STREAM.

  @Override
import org.mockito.Mock;
            .status(Utils.STATUS_OK)
  protected NettyServerStream createStream() {
            // Get enqueue() innovations only
  @Test
 *     http://www.apache.org/licenses/LICENSE-2.0
    verify(serverListener).halfClosed();
import static com.google.common.truth.Truth.assertWithMessage;
import static org.mockito.ArgumentMatchers.same;
    SendResponseHeadersCommand sendHeaders = sendHeadersCap.getValue();
    SendResponseHeadersCommand cmd = cmdCap.getValue();
    verifyNoMoreInteractions(serverListener);
  public void writeHeadersFutureFailedShouldCancelRpc() {
  }
import org.junit.Test;
    ListMultimap<CharSequence, CharSequence> expectedHeaders =
    stream().transportState().inboundDataReceived(
    String oversizedMsg = Strings.repeat("a", TEST_MAX_MESSAGE_SIZE + 1);
        .messagesAvailable(ArgumentMatchers.<StreamListener.MessageProducer>any());
import io.grpc.Attributes;
    // Server closes. Status sent
import static org.mockito.Mockito.reset;
    return stream;
  @Mock
    assertThat(sendHeaders.stream()).isSameInstanceAs(stream.transportState());

  private static final int TEST_MAX_MESSAGE_SIZE = 128;
        handler, channel.eventLoop(), http2Stream, TEST_MAX_MESSAGE_SIZE, statsTraceCtx,
    assertThat(actualCmd.reason().getCode()).isEqualTo(status.getCode());
          new Answer<Void>() {
    verify(writeQueue).enqueue(any(CancelServerStreamCommand.class), eq(true));
  protected void closeStream() {
    ArgumentCaptor<SendResponseHeadersCommand> cmdCap =
  private NettyServerStream stream() {
/*
import io.grpc.Status;
              }
    verify(serverListener).halfClosed();

import org.mockito.ArgumentCaptor;
    List<CancelServerStreamCommand> commands = Lists.newArrayList(
            Mockito.mockingDetails(writeQueue).getInvocations(),
  @Test
        transportTracer, "method");
    verify(writeQueue).enqueue(sendHeadersCap.capture(), eq(true));

  public void oversizedMessagesResultInResourceExhaustedTrailers() throws Exception {
import io.netty.buffer.UnpooledByteBufAllocator;
    ListMultimap<CharSequence, CharSequence> expectedHeaders =
import io.grpc.internal.TransportTracer;
              return null;
import io.grpc.Metadata;
    stream().writeHeaders(headers3, true);
    verify(serverListener).closed(Status.OK);
    stream().transportState().transportReportStatus(status);
import io.grpc.internal.StatsTraceContext;



  protected void sendHeadersIfServer() {
    inOrder.verifyNoMoreInteractions();
import static org.mockito.Mockito.when;
    inOrder.verify(writeQueue).enqueue(any(CancelServerStreamCommand.class), eq(true));

    stream.writeHeaders(new Metadata(), true);

import java.util.Queue;

    return listenerMessageQueue;
  public void abortStreamAfterClientHalfCloseShouldCallClose() {
    stream().writeHeaders(headers2, false);
  public void closeWithErrorBeforeClientHalfCloseShouldSucceed() throws Exception {
import org.junit.Before;

import static org.mockito.Mockito.doAnswer;
    stream.writeHeaders(new Metadata(), true);
        eq(true));
        new EmptyByteBuf(UnpooledByteBufAllocator.DEFAULT), true);
import static io.grpc.netty.NettyTestUtil.messageFrame;
    assertNull("message should have caused a deframer error", listenerMessageQueue().poll());
    assertThat(sendHeaders.endOfStream()).isFalse();
    stream().transportState().transportReportStatus(status);
import java.util.LinkedList;
    verifyNoInteractions(serverListener);

    assertThat(cmd.endOfStream()).isTrue();
    assertThat(ImmutableListMultimap.copyOf(cmd.headers()))
            .status(new AsciiString("200"))
        .inboundDataReceived(new EmptyByteBuf(UnpooledByteBufAllocator.DEFAULT), true);
            .set(new AsciiString("grpc-status"), new AsciiString("1")));
import io.netty.util.AsciiString;
        .containsExactlyEntriesIn(expectedHeaders);
        .containsExactlyEntriesIn(expectedHeaders);
}
  public void abortStreamAndNotSendStatus() throws Exception {
 * See the License for the specific language governing permissions and

    Http2Exception h2Error = connectionError(PROTOCOL_ERROR, "Stream does not exist %d", STREAM_ID);
  public void closeAfterClientHalfCloseShouldSucceed() throws Exception {
  }


    Status cancelReason = findCancelServerStreamCommand().reason();
        CancelServerStreamCommand.withReset(stream().transportState(), Status.DEADLINE_EXCEEDED),

            .set(new AsciiString("content-type"), new AsciiString("application/grpc"))
    verify(writeQueue, never()).enqueue(any(CancelServerStreamCommand.class), eq(false));
 * you may not use this file except in compliance with the License.
    // Client half-closes. Listener gets halfClosed()
import static org.junit.Assert.assertNull;
    Status status = Status.INTERNAL.withCause(new Throwable());
import org.mockito.invocation.InvocationOnMock;
            .set(new AsciiString("content-type"), new AsciiString("application/grpc"))
              StreamListener.MessageProducer producer =
    SendResponseHeadersCommand sendHeaders = sendHeadersCap.getValue();
    Metadata headers2 = new Metadata();

    assertThat(sendHeaders.endOfStream()).isTrue();
    // Verify that any other failures do not produce another CancelServerStreamCommand in the queue.

  @Override
 * Licensed under the Apache License, Version 2.0 (the "License");
