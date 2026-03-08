    assertEquals(1, tracer.getOutboundUncompressedSize());

        sink,
    stream.start(mockListener);
    stream.start(mockListener);
  public void setDeadline_thePastBecomesPositive() {
    AbstractClientStream stream =
    stream.transportState().inboundHeadersReceived(headers);

    assertThat(headers.get(GrpcUtil.TIMEOUT_KEY).longValue())
    stream.start(listener);

  private final StatsTraceContext statsTraceCtx = StatsTraceContext.NOOP;
    // Simulate a flush and verify ready now.
 * Copyright 2015 The gRPC Authors
        new BaseAbstractClientStream(allocator, statsTraceCtx, transportTracer);
  }
  public void getRequest() {
    // writeHeaders will be delayed since we're sending a GET request.
    assertSame(Status.Code.INTERNAL, statusCaptor.getValue().getCode());

  public void inboundHeadersReceived_acceptsIdentityMessageEncoding() {
        boolean useGet) {
    public BaseAbstractClientStream(
  public void cantCallStartTwice() {

    stream.request(1);
  }
    AbstractClientStream stream =
        statsTraceCtx,
    stream.setFullStreamDecompression(true);
      return new ByteWritableBuffer(capacityHint);
    // halfClose will trigger writeHeaders.
  }
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
      }
            (StreamListener.MessageProducer) invocation.getArguments()[0];
  };
      return sink;
        Status.fromThrowable(t)

    // Queue some bytes above the custom threshold and check that the stream is not ready.
    Metadata headers = new Metadata();


        allocator, new BaseTransportState(statsTraceCtx, transportTracer), sink, statsTraceCtx,
    Status status = Status.INTERNAL.withDescription("rst___stream");
        WritableBufferAllocator allocator,
    assertThrows(NullPointerException.class, () -> stream.start(null));
    assertThrows(IllegalStateException.class, () -> stream.start(mockListener));
        StatsTraceContext statsTraceCtx,
import io.grpc.Metadata;
        new BaseTransportState(statsTraceCtx, transportTracer),
import io.grpc.CallOptions;
import org.mockito.stubbing.Answer;
import static org.mockito.Mockito.mock;
  @Test
      public String toString() {
    }
  @Test
        .isGreaterThan(TimeUnit.MILLISECONDS.toNanos(600));
    Metadata headers = new Metadata();
    private final TransportState state;
  @Test
    stream.halfClose();
import org.junit.Rule;
    stream.start(listener);
import static org.mockito.Mockito.never;
    }
    @Override
    assertThrows(NullPointerException.class, () -> stream.cancel(null));
    }
    stream.setFullStreamDecompression(true);
    headers.put(GrpcUtil.CONTENT_ENCODING_KEY, "gzip");
    assertFalse(stream.isReady());
    stream.request(1);
    verify(mockListener).closed(any(Status.class), same(PROCESSED), any(Metadata.class));
 * Test for {@link AbstractClientStream}.  This class tries to test functionality in
import static io.grpc.internal.GrpcUtil.DEFAULT_MAX_MESSAGE_SIZE;
    stream.start(mockListener);
        new BaseAbstractClientStream(allocator, statsTraceCtx, transportTracer);
    AbstractClientStream.Sink sink = mock(AbstractClientStream.Sink.class);
    stream.transportState().inboundHeadersReceived(headers);
    }
    ArgumentCaptor<Metadata> headersCaptor = ArgumentCaptor.forClass(Metadata.class);

        .closed(statusCaptor.capture(), any(RpcProgress.class), any(Metadata.class));
        StatsTraceContext statsTraceCtx,
    stream.transportState().deframe(ReadableBuffers.wrap(new byte[] {0, 0, 0, 0, 1, 1}));
        .isLessThan(TimeUnit.SECONDS.toNanos(1));
  private static class BaseTransportState extends AbstractClientStream.TransportState {
    stream.transportState().inboundTrailersReceived(new Metadata(), Status.OK);
        TransportState state,
        state,

  private final WritableBufferAllocator allocator = new WritableBufferAllocator() {
  public void appendTimeoutInsight() {
    stream.transportState().deframe(ReadableBuffers.wrap(new byte[] {0, 0, 0, 0, 2, 1}));
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
  }
          new BaseSink(),
    // Stream should be ready. 0 bytes are queued.

 * limitations under the License.
  }
          fail();
    private Throwable getDeframeFailedCause() {
    stream.start(mockListener);
      this(allocator, state, sink, statsTraceCtx, transportTracer, false);

  @Test
    }
      AbstractClientStream stream =
  @Before
        transportTracer,
  public void setUp() {
    verify(mockListener).headersRead(headers);

  public void inboundHeadersReceived_contentEncodingIsCaseInsensitive() {
  public void trailerOkWithTruncatedMessage() {
    assertEquals("data___loss", statusCaptor.getValue().getDescription());
        // Cancel should eventually result in a transportReportStatus on the transport thread
    verify(mockListener).headersRead(headers);
    // Send first byte of 2 byte message
        WritableBuffer frame, boolean endOfStream, boolean flush, int numMessages) {}
 * See the License for the specific language governing permissions and
        while (producer.next() != null) {}
      return Attributes.newBuilder().set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, SERVER_ADDR).build();

  @Test

        new BaseAbstractClientStream(allocator, statsTraceCtx, transportTracer);
public class AbstractClientStreamTest {
        boolean useGet) {

import static org.junit.Assert.assertNull;
import org.mockito.junit.MockitoRule;
    stream.transportState().deframe(ReadableBuffers.wrap(new byte[] {0, 0, 0, 0, 2, 1}));
    ClientStreamListener listener = new NoopClientStreamListener();
      this(allocator, state, sink, statsTraceCtx, transportTracer, CallOptions.DEFAULT, useGet);
    stream.onSendingBytes(100);
    assertNull(options.clearOnReadyThreshold().getOnReadyThreshold());
    AbstractClientStream stream =
        Status.fromThrowable(t)

      assertNull("deframeFailed already called", deframeFailedCause);
 * You may obtain a copy of the License at




    verify(sink, never()).writeHeaders(any(Metadata.class), any(byte[].class));
    Metadata headers = new Metadata();
  @Test
    stream.setDeadline(Deadline.after(-1, TimeUnit.NANOSECONDS));
import org.mockito.ArgumentCaptor;
    verify(sink).writeHeaders(headersCaptor.capture(), ArgumentMatchers.<byte[]>any());
    assertThat(insight.toString()).isEqualTo("[remote_addr=fake_server_addr]");
        new BaseAbstractClientStream(allocator, statsTraceCtx, transportTracer);
    AbstractClientStream stream =
        } catch (IllegalArgumentException e) {
    stream.transportState().onSentBytes(91);
        CallOptions callOptions,
  @Test
        true);
    AbstractClientStream.Sink sink = mock(AbstractClientStream.Sink.class);
 * you may not use this file except in compliance with the License.
      @Override
    stream.start(mockListener);
        new BaseAbstractClientStream(allocator, statsTraceCtx, transportTracer);
      r.run();
 */
        WritableBufferAllocator allocator,
        CallOptions.DEFAULT.withOnReadyThreshold(10),
import java.net.SocketAddress;
  private static class BaseAbstractClientStream extends AbstractClientStream {
      public void cancel(Status errorStatus) {
      public Void answer(InvocationOnMock invocation) throws Throwable {
    state.onStreamAllocated();
  private static class BaseSink implements AbstractClientStream.Sink {
  public void cancel_failsOnNull() {
  public void inboundHeadersReceived_failsOnUnrecognizedMessageEncoding() {
    verify(mockListener)
    AbstractClientStream stream =
  // https://tools.ietf.org/html/rfc7231#section-3.1.2.1


  @Test
    Metadata headers = headersCaptor.getValue();
import static org.junit.Assert.assertEquals;

  }
  public void resetOnReadyThreshold() {
    verifyNoMoreInteractions(mockListener);
import static org.mockito.Mockito.doAnswer;
  }
    headers.put(GrpcUtil.MESSAGE_ENCODING_KEY, new Codec.Gzip().getMessageEncoding());
    stream.start(mockListener);
    headers.put(GrpcUtil.CONTENT_ENCODING_KEY, "gzip");
import static org.junit.Assert.assertTrue;

        statsTraceCtx,
import java.io.InputStream;
    @Override
    stream.request(1);

/*
  }
  }
    stream.start(mockListener);
import org.mockito.invocation.InvocationOnMock;
    }
        WritableBufferAllocator allocator,
    ClientStream stream = new BaseAbstractClientStream(
        transportTracer,
          // ignore

    ClientStream stream = new BaseAbstractClientStream(

        new BaseAbstractClientStream(allocator, statsTraceCtx, transportTracer);
            .equals("Full stream and gRPC message encoding cannot both be set"));
  }

        new BaseAbstractClientStream(allocator, statsTraceCtx, transportTracer);
  @Test
    }

    verifyNoMoreInteractions(mockListener);
    protected Sink abstractClientStreamSink() {
import static org.junit.Assert.assertSame;
    stream.start(mockListener);
    public BaseAbstractClientStream(

        new BaseTransportState(statsTraceCtx, transportTracer),
    }



        TransportTracer transportTracer) {
 * AbstractClientStream, but not in any super classes.

package io.grpc.internal;
        allocator, new BaseTransportState(statsTraceCtx, transportTracer), sink, statsTraceCtx,

    };
    stream.start(mockListener);
    Metadata headers = new Metadata();
 *
            .startsWith("Can't find full stream decompressor for"));
        stream.cancel(Status.fromCodeValue(code.value()));
  }
        .isEqualTo("1n");


    AbstractClientStream stream = new BaseAbstractClientStream(
    assertSame(Status.Code.DATA_LOSS, statusCaptor.getValue().getCode());
  public void inboundHeadersReceived_failsIfStatusReported() {
    stream.start(mockListener);
        new BaseAbstractClientStream(allocator, statsTraceCtx, transportTracer);
    assertEquals(Status.INTERNAL.getCode(), Status.fromThrowable(t).getCode());
    }
}
        new BaseAbstractClientStream(allocator, statsTraceCtx, transportTracer);
    stream.transportState().transportReportStatus(status, false /*stop delivery*/, new Metadata());
    stream.setDeadline(Deadline.after(1, TimeUnit.SECONDS));
        sink,
          new BaseTransportState(statsTraceCtx, transportTracer),

    verify(mockListener).headersRead(headers);
        "unexpected deframe failed description",
    stream.setFullStreamDecompression(true);
          allocator,
  }

  /**

    final TestClientStreamTracer tracer = new TestClientStreamTracer();
    stream.transportState().transportReportStatus(status, false /*stop delivery*/, new Metadata());
import java.io.ByteArrayInputStream;
    assertThat(tracer.nextOutboundEvent()).matches("outboundMessageSent\\(0, [0-9]+, [0-9]+\\)");

/**
    TransportState state = stream.transportState();
    final BaseTransportState state = new BaseTransportState(statsTraceCtx, transportTracer);
    @Override
        statsTraceCtx,
    AbstractClientStream stream =
    public WritableBuffer allocate(int capacityHint) {
    @Override
    verify(mockListener)
      }
    stream.transportState().transportReportStatus(Status.CANCELLED, false, new Metadata());
 * Licensed under the Apache License, Version 2.0 (the "License");
    verify(mockListener).headersRead(headers);

      }
    stream.transportState().inboundHeadersReceived(headers);
        .writeFrame(any(WritableBuffer.class), anyBoolean(), anyBoolean(), anyInt());

      return state;
    stream.start(mockListener);
import static com.google.common.truth.Truth.assertThat;

  }
    Metadata headers = new Metadata();
    InputStream input = mock(InputStream.class, delegatesTo(new ByteArrayInputStream(new byte[1])));


  public void deadlineTimeoutPopulatedToHeaders() {
    stream.transportState().inboundHeadersReceived(headers);
        new BaseAbstractClientStream(allocator, statsTraceCtx, transportTracer);
    public Attributes getAttributes() {
  @Test
        Sink sink,
    stream.start(mockListener);
import io.grpc.Grpc;
    Metadata headers = new Metadata();
            .getDescription()
    BaseTransportState state = new BaseTransportState(statsTraceCtx, transportTracer);
    stream.transportState().inboundTrailersReceived(new Metadata(), Status.OK);
import static org.mockito.Mockito.verify;
    ArgumentCaptor<byte[]> payloadCaptor = ArgumentCaptor.forClass(byte[].class);
    AbstractClientStream stream =
    }).when(mockListener).messagesAvailable(ArgumentMatchers.<StreamListener.MessageProducer>any());
      this(
        new BaseAbstractClientStream(allocator, statsTraceCtx, transportTracer);
        StatsTraceContext statsTraceCtx,
    stream.cancel(Status.DEADLINE_EXCEEDED);
          stream.cancel(Status.fromCodeValue(code.value()));
import static org.mockito.ArgumentMatchers.any;
    AbstractClientStream stream = new BaseAbstractClientStream(
import org.junit.Test;
    public void cancel(Status reason) {}
    }
    assertNull(tracer.nextInboundEvent());
    verify(mockListener)

  public void inboundHeadersReceived_notifiesListener() {
    stream.writeMessage(new ByteArrayInputStream(new byte[1]));
    @Override
    assertEquals("rst___stream", statusCaptor.getValue().getDescription());

        new BaseAbstractClientStream(allocator, statsTraceCtx, transportTracer);
    // Simulate getting a reset
        .closed(statusCaptor.capture(), any(RpcProgress.class), any(Metadata.class));
  @Test
   */
      @Override
    public void writeFrame(
    AbstractClientStream stream =
    }
import io.grpc.Status;
  public void inboundDataReceived_failsOnNullFrame() {
    stream.request(1);
        return null;
import io.grpc.StreamTracer;
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
    @Override
 */
    AbstractClientStream.Sink sink = mock(AbstractClientStream.Sink.class);
    verify(sink).writeHeaders(headersCaptor.capture(), ArgumentMatchers.<byte[]>any());
        TransportTracer transportTracer,

  public void statusOkFollowedByRstStreamNoError() {
          new BaseAbstractClientStream(allocator, statsTraceCtx, transportTracer);
      } else {
      if (callOptions.getOnReadyThreshold() != null) {
        StatsTraceContext statsTraceCtx,
    AbstractClientStream stream =
    stream.setFullStreamDecompression(true);
    AbstractClientStream stream = new BaseAbstractClientStream(
    headers.put(GrpcUtil.MESSAGE_ENCODING_KEY, "not-a-real-compression-method");
  @Test
import static org.mockito.AdditionalAnswers.delegatesTo;
    stream.cancel(Status.DEADLINE_EXCEEDED);

      ClientStreamListener listener = new NoopClientStreamListener();
    stream.start(listener);
import static org.mockito.ArgumentMatchers.anyBoolean;
    stream.transportState().deframe(ReadableBuffers.wrap(new byte[] {0, 0, 0, 0, 2, 1}));
    TransportState state = stream.transportState();
  public void inboundHeadersReceived_acceptsGzipContentEncoding() {

        allocator,

 * Unless required by applicable law or agreed to in writing, software
    for (Code code : Code.values()) {
  }
@RunWith(JUnit4.class)
import static org.junit.Assert.assertThrows;
    verify(sink, never())
  @Test

    @Override
    ArgumentCaptor<Metadata> headersCaptor = ArgumentCaptor.forClass(Metadata.class);
    @Override
    headers.put(GrpcUtil.MESSAGE_ENCODING_KEY, new Codec.Gzip().getMessageEncoding());
          statsTraceCtx,
    public void runOnTransportThread(Runnable r) {
import io.grpc.internal.testing.TestClientStreamTracer;
        transportTracer);
    assertTrue(
    stream.transportState().inboundHeadersReceived(headers);
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
        new BaseAbstractClientStream(allocator, statsTraceCtx, transportTracer);
  }
import org.junit.runner.RunWith;
      @Override
    public void setMaxOutboundMessageSize(int maxSize) {}
    public void setMaxInboundMessageSize(int maxSize) {}
    verify(sink).writeHeaders(any(Metadata.class), payloadCaptor.capture());
    headers.put(GrpcUtil.MESSAGE_ENCODING_KEY, Codec.Identity.NONE.getMessageEncoding());
      if (code != Code.OK) {
    Metadata headers = headersCaptor.getValue();
    AbstractClientStream.Sink sink = mock(AbstractClientStream.Sink.class);
  @Test
  public void overrideOnReadyThreshold() {
    public BaseAbstractClientStream(

import java.io.IOException;
    assertThat(tracer.nextOutboundEvent()).isEqualTo("outboundMessage(0)");
    AbstractClientStream stream =
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
  public void inboundHeadersReceived_failsOnUnrecognizedContentEncoding() {
    Throwable t = ((BaseTransportState) stream.transportState()).getDeframeFailedCause();
        }

      super(DEFAULT_MAX_MESSAGE_SIZE, statsTraceCtx, transportTracer, CallOptions.DEFAULT);

import io.grpc.Codec;
    @Override
        sink,


import static org.mockito.ArgumentMatchers.same;
          transportTracer);
        transportTracer,
  public void inboundHeadersReceived_acceptsGzipMessageEncoding() {
    AbstractClientStream stream =


      stream.start(listener);
      }
import io.grpc.Status.Code;
    AbstractClientStream stream =
    Metadata headers = new Metadata();
  }

        WritableBufferAllocator allocator,
import io.grpc.internal.ClientStreamListener.RpcProgress;
    assertThrows(IllegalStateException.class, () -> state.inboundHeadersReceived(headers));
  }
   * No-op base class for testing.
    StatsTraceContext statsTraceCtx = new StatsTraceContext(new StreamTracer[] {tracer});
    stream.writeMessage(input);
    AbstractClientStream.Sink sink = mock(AbstractClientStream.Sink.class);
        "unexpected deframe failed description",

    verify(mockListener)
    assertTrue(stream.isReady());
    assertThat(headers.get(GrpcUtil.TIMEOUT_KEY).longValue())

    // Simulate getting a reset
import org.mockito.ArgumentMatchers;
        StreamListener.MessageProducer producer =
  @Test
  }
import org.junit.Before;
        Sink sink,
        true);
  }
        true);
        Status.fromThrowable(t).getDescription().startsWith("Can't find decompressor for"));
    // GET requests don't have BODY.

    final TestClientStreamTracer tracer = new TestClientStreamTracer();
        new BaseAbstractClientStream(allocator, statsTraceCtx, transportTracer);
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
    stream.start(mockListener);
    CallOptions options = CallOptions.DEFAULT.withOnReadyThreshold(10);
    AbstractClientStream stream =

import static org.mockito.Mockito.verifyNoMoreInteractions;
import io.grpc.Attributes;
    InsightBuilder insight = new InsightBuilder();
  }
        TransportTracer transportTracer,

  public void startFailsOnNullListener() {
  public void inboundHeadersReceived_disallowsContentAndMessageEncoding() {
    headers.put(GrpcUtil.CONTENT_ENCODING_KEY, "gZIp");
  public void trailerNotOkWithTruncatedMessage() {
  public void rstStreamClosesStream() {
        TransportState state,
    AbstractClientStream stream =
    ClientStreamListener listener = new NoopClientStreamListener();
    stream.transportState().inboundHeadersReceived(headers);
  }
    assertTrue(stream.isReady());
  @Test
    public TransportState transportState() {
  @Test
  }
        "unexpected deframe failed description",
  @Test

    Metadata headers = new Metadata();
    }
    public BaseTransportState(StatsTraceContext statsTraceCtx, TransportTracer transportTracer) {
        new BaseAbstractClientStream(allocator, statsTraceCtx, transportTracer);
    stream.transportState().inboundHeadersReceived(headers);
    Throwable t = ((BaseTransportState) stream.transportState()).getDeframeFailedCause();
        return "fake_server_addr";
  private static final SocketAddress SERVER_ADDR = new SocketAddress() {
import org.junit.runners.JUnit4;
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

    AbstractClientStream stream =
    verify(mockListener).headersRead(headers);
import io.grpc.internal.AbstractClientStream.TransportState;
    assertSame(Status.Code.INTERNAL, statusCaptor.getValue().getCode());


    doAnswer(new Answer<Void>() {
    }, statsTraceCtx, transportTracer);
    @Override
import static org.junit.Assert.fail;
    stream.start(mockListener);
    public void bytesRead(int processedBytes) {}
import io.grpc.internal.MessageFramerTest.ByteWritableBuffer;
  public void cancel_doNotAcceptOk() {
    Metadata headers = new Metadata();

  public void writeMessage_closesStream() throws IOException {
    @Override
  }
    public BaseAbstractClientStream(
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();

    assertNull(tracer.nextOutboundEvent());
    Status status = Status.INTERNAL.withDescription("rst___stream");
    assertEquals(Integer.valueOf(10), options.getOnReadyThreshold());

    stream.start(mockListener);
    assertThrows(NullPointerException.class, () -> state.inboundDataReceived(null));
import io.grpc.Deadline;
      deframeFailedCause = cause;
import java.util.concurrent.TimeUnit;

        TransportState state,
    AbstractClientStream stream =
    verify(input).close();
    stream.transportState().inboundTrailersReceived(
  private final TransportTracer transportTracer = new TransportTracer();
    // The application will call request when waiting for a message
  @Test
  @Test
        Sink sink,
    @Override
    AbstractClientStream stream =
import static io.grpc.internal.ClientStreamListener.RpcProgress.PROCESSED;
        new BaseAbstractClientStream(allocator, statsTraceCtx, transportTracer);
import static org.mockito.ArgumentMatchers.anyInt;
    stream.transportState().inboundHeadersReceived(headers);
      return deframeFailedCause;

      this.state = state;
  public void cancel_notifiesOnlyOnce() {

    assertEquals(Status.INTERNAL.getCode(), Status.fromThrowable(t).getCode());
            .getDescription()
      this.sink = sink;
  @Mock private ClientStreamListener mockListener;
    @Override
        try {
    stream.start(mockListener);
    ClientStreamListener listener = new NoopClientStreamListener();
        .closed(statusCaptor.capture(), any(RpcProgress.class), any(Metadata.class));
    verifyNoMoreInteractions(mockListener);
        .closed(statusCaptor.capture(), any(RpcProgress.class), any(Metadata.class));
    stream.start(mockListener);
import static org.junit.Assert.assertFalse;
        new Metadata(), Status.DATA_LOSS.withDescription("data___loss"));
  }


    AbstractClientStream stream = new BaseAbstractClientStream(allocator, state, new BaseSink() {
  @Test
    assertEquals(Status.INTERNAL.getCode(), Status.fromThrowable(t).getCode());
    stream.start(mockListener);
    assertThat(headers.get(Metadata.Key.of("grpc-timeout", Metadata.ASCII_STRING_MARSHALLER)))
  @Test

    assertTrue(payloadCaptor.getValue() != null);

        allocator,
    AbstractClientStream stream =
    assertTrue(headers.containsKey(GrpcUtil.TIMEOUT_KEY));
    assertTrue(




    StatsTraceContext statsTraceCtx = new StatsTraceContext(new StreamTracer[]{tracer});
    private final Sink sink;
  }
    stream.start(mockListener);
    assertTrue(statusCaptor.getValue().isOk());
        this.transportState().setOnReadyThreshold(callOptions.getOnReadyThreshold());
  @Test
        transportTracer);
  }
    public void deframeFailed(Throwable cause) {

    headers.put(GrpcUtil.CONTENT_ENCODING_KEY, "not-a-real-compression-method");
  @Test
  @Test
    assertTrue(
        allocator,
    assertEquals("Encountered end-of-stream mid-frame", statusCaptor.getValue().getDescription());
  }
      }
 *
    public void setAuthority(String authority) {}

    stream.appendTimeoutInsight(insight);
        new BaseAbstractClientStream(allocator, statsTraceCtx, transportTracer);
    private Throwable deframeFailedCause;
      super(allocator, statsTraceCtx, transportTracer, new Metadata(), callOptions, useGet);
        state.transportReportStatus(errorStatus, true/*stop delivery*/, new Metadata());
    Throwable t = ((BaseTransportState) stream.transportState()).getDeframeFailedCause();
import org.mockito.junit.MockitoJUnit;

    public void writeHeaders(Metadata headers, byte[] payload) {}

  }
    assertEquals(1, tracer.getOutboundWireSize());
import org.mockito.Mock;

  @Test
        new BaseAbstractClientStream(allocator, statsTraceCtx, transportTracer);
        TransportTracer transportTracer) {
    }
