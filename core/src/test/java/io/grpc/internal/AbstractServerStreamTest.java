  }
                closedFuture.set(status);
import static org.mockito.ArgumentMatchers.anyInt;
      @Override
    // Queue a partial message in the deframer
    stream.close(Status.INTERNAL, trailers);
          streamListenerMessageQueue.add(message);


import java.util.concurrent.TimeUnit;

    @Override

      @Override
      @Override
          streamListenerMessageQueue.add(message);
    // Close the deframer
    stream.transportState().messageRead(new ByteArrayInputStream(new byte[]{}));
      return sink;
        while ((message = producer.next()) != null) {
  public void setUp() {
    protected AbstractServerStream.TransportState transportState() {
      @Override

   */
      }
  private AbstractServerStream.Sink sink = mock(AbstractServerStream.Sink.class);
  public void writeMessage_ignoreIfFramerClosed() {
    stream
import org.junit.Before;
    verify(streamListener).onReady();
    verify(sink).writeHeaders(same(headers), eq(true));
import static org.junit.Assert.assertNull;
      protected TransportState(int maxMessageSize, TransportTracer transportTracer) {
    ReadableBuffer buffer = mock(ReadableBuffer.class);
              public void closed(Status status) {
              public void closed(Status status) {
  }
    stream.transportState().inboundDataReceived(buffer, true);
    stream.transportState().onStreamAllocated();
    stream = new AbstractServerStreamBase(
  }
import com.google.common.util.concurrent.SettableFuture;

    verify(sink, never()).writeFrame(any(WritableBuffer.class), anyBoolean(), anyInt());
    }
        r.run();

  public void setListener_setOnlyOnce() {

 * limitations under the License.
    public void onReady() {}
    trailers.put(InternalStatus.MESSAGE_KEY, "Everything's super.");
  @Test
        }
      return state;
    // Make sure it wasn't called twice
 *
              @Override
            new ServerStreamListenerBase() {
    Status cancel = Status.CANCELLED.withDescription("DEADLINE EXCEEDED");
    // Normally called by a deframe event.
import static org.mockito.ArgumentMatchers.eq;
  @Test
 * Unless required by applicable law or agreed to in writing, software
          throw new StatusRuntimeException(Status.INTERNAL.withDescription(
    final SettableFuture<Status> closedFuture = SettableFuture.create();
    stream.close(Status.OK, new Metadata());
  /**
  public void writeHeaders_failsOnNullHeaders() {
      while ((message = producer.next()) != null) {

    stream.writeHeaders(new Metadata(), true);
    stream.transportState().transportReportStatus(cancel);
  @Test
    stream.transportState().inboundDataReceived(ReadableBuffers.wrap(new byte[] {1}), false);
    // Queue bytes in deframer
  public void writeMessage() {

  public void messageRead_listenerCalled() {
    verify(sink).writeHeaders(any(Metadata.class), eq(true));
            });
    assertThrows(IllegalStateException.class, state::onStreamAllocated);
    stream.transportState().setListener(new ServerStreamListenerBase());
  }
        if (streamListenerMessageQueue.isEmpty()) {
    ServerStreamListenerBase listener2 = new ServerStreamListenerBase();
      public void messagesAvailable(MessageProducer producer) {
          streamListenerMessageQueue.add(message);
        .transportState()
    final SettableFuture<Status> closedFuture = SettableFuture.create();
    stream.transportState().onStreamAllocated();
      }

   */
    public void closed(Status status) {}
              }
import java.util.Queue;
    TransportState state = stream.transportState();
              }

  private static final int MAX_MESSAGE_SIZE = 100;
  }
  private final ArgumentCaptor<Metadata> metadataCaptor = ArgumentCaptor.forClass(Metadata.class);

    // Frame received after deframer closed, should be ignored and not trigger an exception
    assertThrows(NullPointerException.class, () -> stream.writeHeaders(null, true));
    stream.writeMessage(input);

  @Test
    reset(sink);
  @Test
    stream.transportState().complete();
    Metadata headers = new Metadata();
        super(maxMessageSize, StatsTraceContext.NOOP, transportTracer);
    @Override
        sink,

    // stream actually mutates trailers, so we can't check that the fields here are the same as
  @Test
        } catch (IOException e) {
    }
import static org.mockito.ArgumentMatchers.anyBoolean;
    Metadata trailers = new Metadata();
public class AbstractServerStreamTest {
  }
 * distributed under the License is distributed on an "AS IS" BASIS,


import static org.mockito.Mockito.when;
    public WritableBuffer allocate(int capacityHint) {
    ReadableBuffer buffer = mock(ReadableBuffer.class);
        InputStream message;
    Metadata trailers = new Metadata();

   * Test for issue https://github.com/grpc/grpc-java/issues/1795 .
  public void queuedBytesInDeframerShouldNotBlockComplete() throws Exception {
      }



    stream
    });
        }
   * Test for issue https://github.com/grpc/grpc-java/issues/615 .
    public void messagesAvailable(MessageProducer producer) {
      public void messagesAvailable(StreamListener.MessageProducer producer) {
        .transportState()
      public void runOnTransportThread(Runnable r) {
 * you may not use this file except in compliance with the License.
    assertEquals("bad", metadataCaptor.getValue().get(InternalStatus.MESSAGE_KEY));
 *

    TransportState state = stream.transportState();
    stream.close(closeStatus, trailers);
    assertEquals(Status.CANCELLED, closedFuture.get(TIMEOUT_MS, TimeUnit.MILLISECONDS));
  private static class AbstractServerStreamBase extends AbstractServerStream {
          message.close();
        Status.Code.INTERNAL, metadataCaptor.getValue().get(InternalStatus.CODE_KEY).getCode());
    @Override
}
  @Test
import io.grpc.Status;
import org.junit.runner.RunWith;
      }
    state.setListener(new ServerStreamListenerBase());
      }
 * See the License for the specific language governing permissions and

    verify(sink).writeTrailers(metadataCaptor.capture(), eq(false), eq(closeStatus));
    final Queue<InputStream> streamListenerMessageQueue = new LinkedList<>();
  }

  // TODO(ericgribkoff) This test is only valid if deframeInTransportThread=true, as otherwise the
  }
    });
    stream.flush();
  @Test

              }
      public void closed(Status status) {
import static org.mockito.Mockito.reset;
  }
        .transportState()
      public void deframeFailed(Throwable cause) {

      return -1;
  }

    assertEquals(Status.OK, closedFuture.get(TIMEOUT_MS, TimeUnit.MILLISECONDS));

package io.grpc.internal;
import static org.mockito.Mockito.verify;
  }
    verify(buffer).close();

  public void writeMessage_dontWriteDuplicateHeaders() {
      @Override
  @Test
  @Test

    }
  public void close_sendTrailersClearsReservedFields() {
    stream.transportState().setListener(new ServerStreamListenerBase());

    verify(sink).writeTrailers(any(Metadata.class), eq(false), eq(Status.INTERNAL));


import static org.mockito.ArgumentMatchers.any;
    verify(input).close();
  public void close_failsOnNullMetadata() {

        InputStream message;
@RunWith(JUnit4.class)
    @Override
    assertNull("no message expected", streamListenerMessageQueue.poll());

    stream.transportState().inboundDataReceived(ReadableBuffers.wrap(new byte[] {1}), false);
    Metadata trailers = new Metadata();
  private static class ServerStreamListenerBase implements ServerStreamListener {
      InputStream message;
        }
import org.junit.runners.JUnit4;
  };
  private static final int TIMEOUT_MS = 1000;
    @Override
import java.io.InputStream;
  }

  @Test
import io.grpc.internal.MessageFramerTest.ByteWritableBuffer;

 * Tests for {@link AbstractServerStream}.
import static org.junit.Assert.assertEquals;
  /**

    });
    static class TransportState extends AbstractServerStream.TransportState {
      @Override
      }
    final SettableFuture<Status> closedFuture = SettableFuture.create();
import static org.mockito.ArgumentMatchers.same;
    assertThrows(NullPointerException.class, () -> stream.close(Status.INTERNAL, null));
 * Licensed under the Apache License, Version 2.0 (the "License");
import java.io.IOException;
/*
  public void frameShouldBeIgnoredAfterDeframerClosed() {
  public void writeMessage_closesStream() throws Exception {

 *     http://www.apache.org/licenses/LICENSE-2.0
            });
 */
    private final Sink sink;
        .setListener(
      super(bufferAllocator, StatsTraceContext.NOOP);
  // message is queued.
    @Override


    stream.setListener(new ServerStreamListenerBase());
  private AbstractServerStreamBase stream;
import org.mockito.ArgumentCaptor;
  @Test
    final Queue<InputStream> streamListenerMessageQueue = new LinkedList<>();


            new ServerStreamListenerBase() {
    stream.close(Status.OK, new Metadata());

    protected Sink abstractServerStreamSink() {
    stream
    stream.close(Status.OK, new Metadata());
 * Copyright 2015 The gRPC Authors
      @Override
              @Override
    public int streamId() {
        .setListener(
    transportTracer = new TransportTracer();
  }
    private final AbstractServerStream.TransportState state;
import static org.junit.Assert.assertTrue;
    stream.transportState().setListener(new ServerStreamListenerBase() {

  }
        transportReportStatus(status);


    assertThrows(NullPointerException.class, () -> state.setListener(null));
    final SettableFuture<Status> closedFuture = SettableFuture.create();
  @Test
import static org.mockito.Mockito.mock;
import static org.mockito.AdditionalAnswers.delegatesTo;
    stream.transportState().inboundDataReceived(ReadableBuffers.wrap(new byte[] {1}), true);
    assertEquals(
    stream.transportState().complete();
      }
  public void queuedBytesInDeframerShouldNotBlockTransportReportStatus() throws Exception {
  /*
  public void changeOnReadyThreshold() {
    assertEquals(cancel, closedFuture.get(TIMEOUT_MS, TimeUnit.MILLISECONDS));
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertEquals(Status.INTERNAL.getCode(), status.getCode());
import static org.junit.Assert.assertThrows;
  @Test
    Status status = closedFuture.get(TIMEOUT_MS, TimeUnit.MILLISECONDS);
  }
        }
  }
  }
  public void partialMessageAtEndOfStreamShouldFail() throws Exception {
  public void listenerReady_readyCalled() {

                closedFuture.set(status);
    stream.transportState().complete();
    stream.writeMessage(new ByteArrayInputStream(new byte[]{}));
      return new ByteWritableBuffer(capacityHint);
  }

    stream.setOnReadyThreshold(Integer.MAX_VALUE);
  }
    verify(buffer).close();
    @Override
    }
    stream.transportState().setListener(new ServerStreamListenerBase() {

    public void halfClosed() {}
    TransportState state = stream.transportState();
    }
  public void writeHeaders() {
    stream.transportState().inboundDataReceived(buffer, true);
  @Test
import java.io.ByteArrayInputStream;
            new ServerStreamListenerBase() {


    stream.writeMessage(new ByteArrayInputStream(new byte[]{}));
            });
    Status closeStatus = Status.INTERNAL.withDescription("bad");


  }
        .setListener(
    verify(sink).writeFrame(any(WritableBuffer.class), eq(true), eq(1));

      }
  @Test
import java.util.LinkedList;
  public void completeWithoutClose() {
              public void closed(Status status) {
    }
              "Half close without request"));
    assertThrows(NullPointerException.class, () -> stream.close(null, trailers));
  @Before
    // the captured ones.
  }
    assertEquals("Encountered end-of-stream mid-frame", status.getDescription());
        }
    stream.writeMessage(new ByteArrayInputStream(new byte[]{}));
import io.grpc.internal.AbstractServerStream.TransportState;

  }
              @Override
    assertTrue(stream.isReady());
    stream.transportState().setListener(new ServerStreamListenerBase() {
    stream.onSendingBytes(Integer.MAX_VALUE - 1);
/**
import io.grpc.InternalStatus;
    trailers.put(InternalStatus.CODE_KEY, Status.OK);
  private final WritableBufferAllocator allocator = new WritableBufferAllocator() {
  }
  @Test
  */
  @Test
    @Override
        while ((message = producer.next()) != null) {
    when(buffer.readableBytes()).thenReturn(1);

  private TransportTracer transportTracer;
      this.state = state;
        Status status = Status.fromThrowable(cause);
    assertNotNull(streamListenerMessageQueue.poll());
      public void halfClosed() {
  @Test
      }



  public void noHalfCloseListenerOnCancellation() throws Exception {
          // Continue to close other messages
      @Override
  @Test
    final Queue<InputStream> streamListenerMessageQueue = new LinkedList<InputStream>();
        AbstractServerStream.TransportState state) {
    stream.request(1);
    // Test that it doesn't throw an exception


        while ((message = producer.next()) != null) {
  @Test
        try {
import io.grpc.StatusRuntimeException;
 * You may obtain a copy of the License at

    stream.endOfMessages();
        allocator,
    stream.transportState().setListener(streamListener);
    stream.writeHeaders(new Metadata(), true);
  @Test
    protected AbstractServerStreamBase(WritableBufferAllocator bufferAllocator, Sink sink,
 *
    stream.transportState().onStreamAllocated();
    }
    // Queue bytes in deframer
      this.sink = sink;
        new AbstractServerStreamBase.TransportState(MAX_MESSAGE_SIZE, transportTracer));
      public void bytesRead(int processedBytes) {}
        closedFuture.set(status);
        InputStream message;
 */
    stream.transportState().transportReportStatus(Status.CANCELLED);
                closedFuture.set(status);
    stream.writeHeaders(new Metadata(), true);
  }

    InputStream input = mock(InputStream.class, delegatesTo(new ByteArrayInputStream(new byte[1])));
      public void messagesAvailable(MessageProducer producer) {
    stream.writeHeaders(new Metadata(), true);
    ServerStreamListener streamListener = mock(ServerStreamListener.class);
    stream.writeHeaders(headers, true);
import io.grpc.Metadata;

  public void close_failsOnNullStatus() {

  }
  public void listenerReady_onlyOnce() {
  public void setListener_failsOnNull() {

import org.junit.Test;
import static org.mockito.Mockito.never;
  public void close_sendsTrailers() {
    assertThrows(IllegalStateException.class, () -> state.setListener(listener2));

