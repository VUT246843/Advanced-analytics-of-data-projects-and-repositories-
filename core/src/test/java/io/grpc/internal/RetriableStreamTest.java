
    inOrder.verify(mockStream1).flush(); // Memory leak workaround
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
    ClientStream mockStream2 = mock(ClientStream.class);
    inOrder.verify(masterListener).closed(
    inOrder.verify(mockStream3).setCompressor(COMPRESSOR);
    assertEquals(Status.CANCELLED.getCode(), statusCaptor.getValue().getCode());
    retriableStream.cancel(Status.CANCELLED);
    RetriableStream.setRandom(

  }
    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);
    assertEquals(Status.CANCELLED.getCode(), statusCaptor.getValue().getCode());
import io.grpc.StringMarshaller;
  }
        mockStream1, mockStream2, mockStream3, mockStream4, mockStream5, mockStream6, mockStream7);
    fakeClock.forwardTime(calculateMaxBackoff() - 1L, TimeUnit.SECONDS);
        Status.fromCode(RETRIABLE_STATUS_CODE_1), PROCESSED, headers);
    RetriableStream<String> retriableStream = newThrottledRetriableStream(throttle);
    inOrder.verify(mockStream2).start(sublistenerCaptor2.capture());
import static io.grpc.internal.ClientStreamListener.RpcProgress.DROPPED;
                    return true;
    // drain pending retry
    verify(retriableStreamRecorder).postCommit();
    retriableStream.start(masterListener);
    Status status = Status.fromCode(RETRIABLE_STATUS_CODE_1);
      doAnswer(new Answer<Void>() {
    inOrder.verify(masterListener).closed(
    assertEquals(0, fakeClock.numPendingTasks());
    inOrder.verify(mockStream2).cancel(statusCaptor.capture());
    return RetriableStream.intervalWithJitter(MAX_BACKOFF_IN_SECONDS);
        statusCaptor.capture(), any(RpcProgress.class), any(Metadata.class));
import org.mockito.stubbing.Answer;
    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);
        .closed(Status.CANCELLED, REFUSED, new Metadata());


    inOrder.verify(mockStream3).cancel(statusCaptor.capture());
    }
    InOrder inOrder = inOrder(retriableStreamRecorder, mockStream1, mockStream2, masterListener);
      } else {
    inOrder.verify(mockStream1).cancel(statusCaptor.capture());
    inOrder.verify(mockStream3).start(sublistenerCaptor3.capture());
                  @Override
    retriableStream.sendMessage("msg2 during backoff1");
  private static final long HEDGING_DELAY_IN_SECONDS = 100;

    ClientStream mockStream4 = mock(ClientStream.class);
    verify(mockStream1).isReady();
    verify(mockStream1).cancel(statusCaptor.capture());
                      retriableStream.request(100);
    inOrder.verify(mockStream4).setDecompressorRegistry(DECOMPRESSOR_REGISTRY);
    verify(retriableStreamRecorder).newSubstream(4);
    // retry5
  }
    verify(retriableStreamRecorder).postCommit();


    assertEquals(1, fakeClock.numPendingTasks());
    @Nullable
    inOrder.verify(retriableStreamRecorder).postCommit();
    Status prestart();
    // can not retry any more
    // cancel while backoff
    sublistenerCaptor2.getValue().closed(

    assertEquals(CANCELLED_BECAUSE_COMMITTED, statusCaptor.getValue().getDescription());
        mockStream1, mockStream2, mockStream3, mockStream4);
  @Test
    ClientStream mockStream1 = mock(ClientStream.class);
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor2 =
    inOrder.verify(mockStream5).isReady();
    retriableStream.sendMessage("msg1 during backoff2");
    inOrder.verifyNoMoreInteractions();
    inOrder.verifyNoMoreInteractions();

    verify(masterListener, times(1)).closed(any(), any(), any());
    verify(mockStream1).isReady();
    // retry2
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor =
    inOrder.verify(mockStream3).setAuthority(AUTHORITY);
    inOrder.verify(mockStream1).start(sublistenerCaptor1.capture());
        ClientStreamTracer.Factory tracerFactory,
    assertEquals(1, fakeClock.numPendingTasks());
    inOrder.verifyNoMoreInteractions();
    ClientStream mockStream = mock(ClientStream.class);
        ArgumentCaptor.forClass(ClientStreamListener.class);
    inOrder.verify(mockStream3).setAuthority(AUTHORITY);
        ChannelBufferMeter channelBufferUsed, long perRpcBufferLimit, long channelBufferLimit,

        ArgumentCaptor.forClass(ClientStreamListener.class);

    verify(masterListener).closed(any(Status.class), any(RpcProgress.class), any(Metadata.class));
        ArgumentCaptor.forClass(ClientStreamListener.class);

    inOrder.verify(mockStream2).writeMessage(any(InputStream.class));
import java.util.concurrent.Executor;
    verify(retriableStreamRecorder, never()).newSubstream(1);
        ArgumentCaptor.forClass(ClientStreamListener.class);


    inOrder.verify(mockStream2).flush(); // Memory leak workaround
    inOrder.verify(retriableStreamRecorder, never()).postCommit();
    inOrder.verify(mockStream3).start(sublistenerCaptor3.capture());
    listener.messagesAvailable(messageProducer);

        .thenReturn(mockStream1, mockStream2, mockStream3);
    assertEquals(0, fakeClock.numPendingTasks());
    ClientStream mockStream2 = mock(ClientStream.class);

    fakeClock.forwardTime(HEDGING_DELAY_IN_SECONDS, TimeUnit.SECONDS);
        Status.fromCode(RETRIABLE_STATUS_CODE_1), PROCESSED, new Metadata());
    insight = new InsightBuilder();
    verifyNoMoreInteractions(mockStream1);
  @Test
    inOrder.verify(mockStream3).flush(); // Memory leak workaround
    bufferSizeTracer.outboundWireSize(PER_RPC_BUFFER_LIMIT - 1);
        Status.fromCode(RETRIABLE_STATUS_CODE_1), PROCESSED, headers);

  @Test
  }
    doReturn(mockStream2).when(retriableStreamRecorder).newSubstream(1);
    // cancel
    assertEquals(1, fakeClock.numPendingTasks());
    ClientStream mockStream2 =

    inOrder.verify(mockStream1).writeMessage(any(InputStream.class));

    ArgumentCaptor<ClientStreamListener> sublistenerCaptor2 =
import java.io.InputStream;
    inOrder.verify(retriableStreamRecorder).newSubstream(1);

    assertTrue(throttle.isAboveThreshold()); // count = 3
    verify(masterListener, never()).messagesAvailable(any(MessageProducer.class));
    assertEquals(CANCELLED_BECAUSE_COMMITTED, statusCaptor.getValue().getDescription());
    // commit
        Status.fromCode(NON_RETRIABLE_STATUS_CODE), MISCARRIED, new Metadata());


    inOrder.verify(mockStream4).isReady();
    assertThat(statusCaptor.getValue().getDescription()).isEqualTo("cancelled while retry start");
    hedgingStream.setFullStreamDecompression(true);
  }
    inOrder.verify(mockStream1).isReady();
   * Used to stub a retriable stream as well as to record methods of the retriable stream being

                    listener.headersRead(new Metadata());
                  }
        Status.fromCode(RETRIABLE_STATUS_CODE_1), PROCESSED, new Metadata());
                    if (numMessages > 1) {
    doReturn(mockStream2).when(retriableStreamRecorder).newSubstream(1);
import java.util.concurrent.locks.ReentrantLock;
  }
    retriableStream.start(masterListener);
        }).when(mockStreams[i]).appendTimeoutInsight(any(InsightBuilder.class));
  }
          }
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor3 =
        mock(
  @Test
    doReturn(mockStream2).when(retriableStreamRecorder).newSubstream(1);
    headers = new Metadata();
  }
    retriableStream.start(masterListener);


    Metadata headers = retriableStream.updateHeaders(originalHeaders, 0);
        retriableStreamRecorder, masterListener);
    // "substream2 request 1" will never be sent
        ArgumentCaptor.forClass(ClientStreamListener.class);

    retriableStream.request(3);
  public void hedging_perRpcBufferLimitExceeded() {
  }

            return FAKE_RANDOM;
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor3 =
        ArgumentCaptor.forClass(ClientStreamListener.class);
  }
    verify(masterListener).headersRead(metadataCaptor.capture());
  @Test
    inOrder.verifyNoMoreInteractions();
    sublistenerCaptor3.getValue().closed(
    assertTrue(throttle.isAboveThreshold());
    // closed even with retriable status

    ClientStream mockStream1 = mock(ClientStream.class);
    // can not retry any more even pushback is positive
    retriableStream.cancel(Status.CANCELLED);
    return new RecordedRetriableStream(
        ArgumentCaptor.forClass(ClientStreamListener.class);
    when(retriableStreamRecorder.newSubstream(anyInt()))
      }
        new AtomicReference<>();
    ClientStream mockStream2 = mock(ClientStream.class);
    ClientStream mockStream2 = mock(ClientStream.class);
  public void hedging_throttledByHedgingStreams() {


        try {

              .closed(Status.fromCode(NON_FATAL_STATUS_CODE_1), REFUSED, new Metadata());
    inOrder.verify(retriableStreamRecorder).postCommit();
    assertEquals(0, fakeClock.numPendingTasks());
    inOrder.verify(retriableStreamRecorder).newSubstream(1);

    verify(retriableStreamRecorder).newSubstream(3);
    inOrder.verify(mockStream3).setMaxInboundMessageSize(MAX_INBOUND_MESSAGE_SIZE);
    inOrder.verify(retriableStreamRecorder).newSubstream(3);
    sublistenerCaptor1.getValue().closed(
        int previousAttempts,
    inOrder.verify(mockStream1).start(sublistenerCaptor1.capture());
    retriableStream.sendMessage("msg2");
    bufferSizeTracer2.outboundWireSize(101);
    ClientStream mockStream1 = mock(ClientStream.class);
    InOrder inOrder = inOrder(
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
        Status.fromCode(NON_FATAL_STATUS_CODE_1), PROCESSED, new Metadata());
        transport2Lock.unlock();
    ClientStream mockStream2 = mock(ClientStream.class);

    inOrder.verify(mockStream3).setMessageCompression(false);
    verify(retriableStreamRecorder).postCommit();
  // It is believed that retry does not have the issue because streams are created sequentially.
    // mimic some other call in the channel triggers a throttle countdown
        verify(mockStream).start(sublistenerCaptor.capture());
        new AtomicReference<>();
    sublistenerCaptor1.getValue().closed(
        mockStream1, mockStream2, mockStream3);
    inOrder.verify(mockStream3).isReady();
  @Test
    // cancel
        Status.fromCode(RETRIABLE_STATUS_CODE_2), PROCESSED, new Metadata());
    assertFalse(throttle.isAboveThreshold()); // count = 2
        ArgumentCaptor.forClass(ClientStreamListener.class);
    ClientStream mockStream1 = mock(ClientStream.class);

          insight.appendKeyValue("remote_addr", "2.2.2.2:443");
    ClientStream mockStream1 =
    inOrder.verify(mockStream4).start(sublistenerCaptor4.capture());
    sublistenerCaptor1.getValue().closed(
    assertFalse(throttle.isAboveThreshold()); // count = 2
    }
    retriableStream.request(456);
    inOrder.verify(retriableStreamRecorder, never()).postCommit();
    inOrder.verify(mockStream1).isReady();
    inOrder.verify(mockStream3).setFullStreamDecompression(true);
        mockStream1, mockStream2, mockStream3);
    drainer.runDueTasks();
        ArgumentCaptor.forClass(ClientStreamListener.class);
                  }
      doReturn(mockStreams[i]).when(retriableStreamRecorder).newSubstream(i);
      int actualPreviousRpcAttemptsInHeader = metadata.get(GRPC_PREVIOUS_RPC_ATTEMPTS) == null
        mockStream1, mockStream2, mockStream3, mockStream4, mockStream5, mockStream6, mockStream7);
    sublistenerCaptor.getValue().closed(

            + "committed=[remote_addr=2.2.2.2:81]]");
        NON_FATAL_STATUS_CODE_1.toStatus(), PROCESSED, new Metadata());
    when(retriableStreamRecorder.newSubstream(anyInt())).thenReturn(
    inOrder.verify(mockStream2).setCompressor(COMPRESSOR);
    inOrder.verify(mockStream1).setFullStreamDecompression(false);
    fakeClock.forwardTime(HEDGING_DELAY_IN_SECONDS, TimeUnit.SECONDS);
    ClientStream mockStream2 = mock(ClientStream.class);
import io.grpc.internal.StreamListener.MessageProducer;
            ClientStream.class,
    inOrder.verify(retriableStreamRecorder, never()).postCommit();
    inOrder.verify(mockStream2).writeMessage(any(InputStream.class));
    retriableStream.start(masterListener);
      }
    verify(retriableStreamRecorder).newSubstream(0);
import java.util.Random;
    assertFalse(throttle.isAboveThreshold());  // count = 1.8
    verify(mockStream2).start(sublistenerCaptor2.capture());
            ArgumentCaptor.forClass(ClientStreamListener.class);

    inOrder.verify(mockStream2).start(sublistenerCaptor2.get());
    inOrder.verify(mockStream2).isReady();
    inOrder.verify(mockStream1).start(sublistenerCaptor1.capture());
    Metadata headers = new Metadata();
    verify(mockStream1).start(sublistenerCaptor1.capture());

  }
    verify(mockStream1).cancel(statusCaptor.capture());
          .build();
    inOrder.verify(mockStream3).writeMessage(any(InputStream.class));
    InOrder inOrder = inOrder(retriableStreamRecorder, mockStream1, mockStream2);
          null,
        .thenReturn(mockStream1, mockStream2, mockStream3);
    unretriableStream.start(masterListener);
                  }
import io.grpc.Metadata;

  }
        retriableStreamRecorder,
    InOrder inOrder = inOrder(
    inOrder.verify(mockStream1).writeMessage(any(InputStream.class)); // msg "substream1 request 1"
    assertEquals(Status.CANCELLED.getCode(), statusCaptor.getValue().getCode());
    inOrder.verify(mockStream2).writeMessage(any(InputStream.class));
    assertEquals(0, fakeClock.numPendingTasks());
    assertEquals(1, fakeClock.numPendingTasks());
                    retriableStream.cancel(
    verifyNoMoreInteractions(mockStream2);
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor2 =
    inOrder.verifyNoMoreInteractions();
    assertFalse(throttle.onQualifiedFailureThenCheckIsAboveThreshold()); // token = 0
    retriableStream.start(masterListener);
    // verify channel buffer is adjusted
    sublistenerCaptor6.getValue().closed(
    ClientStream mockStream2 = mock(ClientStream.class);
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
    inOrder.verifyNoMoreInteractions();
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor2 =
import io.grpc.MethodDescriptor.MethodType;
    return RetriableStream.intervalWithJitter(delay);
    assertEquals(0, fakeClock.numPendingTasks());
    inOrder.verify(mockStream1).request(345);


    assertFalse(retriableStream.isReady());
    readiness.add(retriableStream.isReady()); // expected false b/c in backoff
    inOrder.verify(mockStream3).start(sublistenerCaptor3.capture());

  public void hedging_throttledByOtherCall() {


  public void perRpcBufferLimitExceededDuringBackoff() {
    verify(mockStream2).start(sublistenerCaptor2.capture());
    verify(retriableStreamRecorder).newSubstream(0);
    assertEquals(1, fakeClock.numPendingTasks());
    retriableStream.start(masterListener);

    retriableStream.cancel(Status.CANCELLED);
    retriableStream.start(masterListener);
    // closed
    inOrder.verifyNoMoreInteractions();
  public void updateHeaders() {
        Status.fromCode(RETRIABLE_STATUS_CODE_2), PROCESSED, headers);

    verify(mockStream1, times(2)).isReady();

    inOrder.verify(mockStream2).request(456);

  public void closedWhileDraining() {
  private RetriableStream<String> newThrottledRetriableStream(Throttle throttle) {
    Metadata metadata = new Metadata();
            ClientStream.class,
        ArgumentCaptor.forClass(ClientStreamListener.class);
    ArgumentCaptor<Metadata> metadataCaptor =
    bufferSizeTracer.outboundWireSize(100 + 1);
    inOrder.verify(mockStream2).isReady();
 * distributed under the License is distributed on an "AS IS" BASIS,

    ClientStream mockStream3 = mock(ClientStream.class); //on transport2
    verify(mockStream2).isReady();

    ArgumentCaptor<ClientStreamListener> sublistenerCaptor4 =
        any(Status.class), any(RpcProgress.class), any(Metadata.class));
    verifyNoMoreInteractions(mockStream2);
    assertEquals(1, fakeClock.numPendingTasks());
        retriableStreamRecorder, masterListener);
    inOrder.verify(mockStream2).setDecompressorRegistry(DECOMPRESSOR_REGISTRY);
  private static final int MAX_ATTEMPTS = 6;
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor2 =

    verify(retriableStreamRecorder, never()).postCommit();
    inOrder.verifyNoMoreInteractions();
  @Test
    inOrder.verify(mockStream2).setMaxOutboundMessageSize(MAX_OUTBOUND_MESSAGE_SIZE);
        ArgumentCaptor.forClass(ClientStreamListener.class);
        ArgumentCaptor.forClass(ClientStreamListener.class);
        .closed(Status.fromCode(FATAL_STATUS_CODE), REFUSED, new Metadata());

  private static long calculateBackoffWithRetries(int retryCount) {
    inOrder.verify(mockStream1).isReady();
    inOrder.verify(mockStream1).setDecompressorRegistry(DECOMPRESSOR_REGISTRY);
    // send requests during backoff
    inOrder.verify(mockStream2).writeMessage(any(InputStream.class));
          public Void answer(InvocationOnMock in) {
    inOrder.verify(mockStream2).request(2);
  public void operationsAfterImmediateCommit() {
    InOrder inOrder = inOrder(
import java.util.Iterator;
                  @Override

@RunWith(JUnit4.class)
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor4 =
        ArgumentCaptor.forClass(ClientStreamListener.class);
    sublistenerCaptor2.getValue().headersRead(new Metadata());

        ArgumentCaptor.forClass(ClientStreamListener.class);
    inOrder.verify(retriableStreamRecorder).prestart();
  }
    verify(mockStream2).start(any(ClientStreamListener.class));
    ClientStream mockStream1 = mock(ClientStream.class);

  public void cancel_closed() {

  @Test

    inOrder.verify(mockStream2).cancel(statusCaptor.capture());
    retriableStream.start(masterListener);
    inOrder.verify(mockStream2).setFullStreamDecompression(false);
  @Test
    Status status = Status.fromCode(FATAL_STATUS_CODE);
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
    verify(retriableStreamRecorder).newSubstream(0);
    doReturn(mockStream2).when(retriableStreamRecorder).newSubstream(1);
    inOrder.verify(mockStream1).isReady();
    inOrder.verify(mockStream4).setCompressor(COMPRESSOR);
    assertTrue(retriableStream.isReady());
        NON_FATAL_STATUS_CODE_2.toStatus(), PROCESSED, new Metadata());
    sublistenerCaptor1.getValue().closed(status, DROPPED, new Metadata());
    inOrder.verify(mockStream3).start(sublistenerCaptor3.capture());
    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);

    fakeClock.forwardTime(calculateBackoffWithRetries(0), TimeUnit.SECONDS);
/** Unit tests for {@link RetriableStream}. */


    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor2 =
import java.util.Arrays;
          .setType(MethodType.BIDI_STREAMING)
        retriableStreamRecorder, masterListener);
    inOrder.verify(retriableStreamRecorder).newSubstream(0);
    verifyNoMoreInteractions(mockStream1);
    inOrder.verifyNoMoreInteractions();
        } finally {
    inOrder.verify(mockStream2).isReady();
        ArgumentCaptor.forClass(ClientStreamListener.class);
    inOrder.verify(mockStream1).flush(); // Memory leak workaround

        @Nullable Throttle throttle) {
        "[closed=[UNAVAILABLE, INTERNAL, CANCELLED, CANCELLED], "
        .closed(Status.fromCode(NON_RETRIABLE_STATUS_CODE), MISCARRIED, new Metadata());
        ArgumentCaptor.forClass(ClientStreamListener.class);
    assertThat(insight.toString()).isEqualTo(

    inOrder.verify(mockStream2).start(sublistenerCaptor2.capture());
        ArgumentCaptor.forClass(ClientStreamListener.class);
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor5 =
        Status.fromCode(RETRIABLE_STATUS_CODE_2), PROCESSED, new Metadata());
    inOrder.verify(retriableStreamRecorder).postCommit();
  @Test
                  public void start(ClientStreamListener listener) {
    inOrder.verify(masterListener).headersRead(headers);
    verify(mockStream).start(sublistenerCaptor.capture());
        Status.fromCode(RETRIABLE_STATUS_CODE_2), PROCESSED, new Metadata());
    sublistenerCaptor3.getValue().closed(status, REFUSED, metadata);
    RetriableStream<String> retriableStream = newThrottledRetriableStream(throttle);


        mock(
 * you may not use this file except in compliance with the License.
    @SuppressWarnings("DirectInvocationOnMock")
  private RetriableStream<String> newThrottledHedgingStream(Throttle throttle, Executor executor) {
  private static final Compressor COMPRESSOR = Codec.Identity.NONE;

    sublistenerCaptor1.getValue()
        ArgumentCaptor.forClass(ClientStreamListener.class);
    //master listener close should wait until all substreams are closed

    // cancel
    // retry
    verify(mockStream2, never()).request(anyInt());
    inOrder.verify(mockStream2).flush(); // Memory leak workaround


    ClientStream mockStream1 =
    sublistenerCaptor2.getValue().closed(Status.CANCELLED, PROCESSED, new Metadata());
    public InputStream next() {
    hedgingStream.start(masterListener);
  // Stream2 subListener gets headersRead() and then try to commit and cancel all other drained
    inOrder.verify(mockStream3).setDecompressorRegistry(DECOMPRESSOR_REGISTRY);
        Status.fromCode(RETRIABLE_STATUS_CODE_1), PROCESSED, headers);
    // retry
    assertEquals(0, fakeClock.numPendingTasks());
  @Test
  @Test
    headers.put(RetriableStream.GRPC_RETRY_PUSHBACK_MS, "" + pushbackInMillis);
    inOrder.verify(masterListener, never()).onReady();
    assertEquals(1, fakeClock.numPendingTasks());
        ArgumentCaptor.forClass(ClientStreamListener.class);
          ImmutableSet.of(NON_FATAL_STATUS_CODE_1, NON_FATAL_STATUS_CODE_2));

        ArgumentCaptor.forClass(ClientStreamListener.class);
                  }
    // cancel
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
  @Test
        .isEqualTo("Stream thrown away because RetriableStream committed");
        NON_FATAL_STATUS_CODE_2.toStatus(), PROCESSED, new Metadata());
    retriableStream.request(3);

    retriableStream.setDecompressorRegistry(DECOMPRESSOR_REGISTRY);
    assertEquals(1, fakeClock.numPendingTasks());
  private static final long MAX_BACKOFF_IN_SECONDS = 700;
        Status.fromCode(RETRIABLE_STATUS_CODE_1), PROCESSED, new Metadata());


    ClientStream mockStream3 = mock(ClientStream.class);
        ArgumentCaptor.forClass(ClientStreamListener.class);
        ArgumentCaptor.forClass(ClientStreamListener.class);
                  @Override

    inOrder.verifyNoMoreInteractions();
  }
    retriableStream.start(masterListener);
    Throttle throttle = new Throttle(4f, 0.8f);

    inOrder.verify(mockStream2).start(sublistenerCaptor2.capture());
        Status.fromCode(RETRIABLE_STATUS_CODE_2), PROCESSED, new Metadata());
          }
  }
    inOrder.verify(mockStream2).writeMessage(any(InputStream.class));
        Status.fromCode(RETRIABLE_STATUS_CODE_1), PROCESSED, new Metadata());

    verify(mockStream1).start(sublistenerCaptor1.capture());
    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);
            return null;
    verify(mockStream3).start(sublistenerCaptor3.capture());

          TimeUnit.SECONDS.toNanos(HEDGING_DELAY_IN_SECONDS),
        .thenReturn(mockStream3)
    inOrder.verifyNoMoreInteractions();
    ClientStream mockStream1 = mock(ClientStream.class);
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor6 =
    Throttle throttle = new Throttle(4f, 0.8f);
    assertEquals(CANCELLED_BECAUSE_COMMITTED, statusCaptor.getValue().getDescription());

    inOrder.verify(mockStream1).writeMessage(any(InputStream.class)); // msg "substream1 request 2"
    inOrder.verify(mockStream4).isReady();
        }
    inOrder.verify(mockStream2).isReady();
    inOrder.verify(mockStream2).setFullStreamDecompression(true);
    fakeClock.forwardTime(calculateBackoffWithRetries(1) - 1L, TimeUnit.SECONDS);
    assertFalse(throttle.onQualifiedFailureThenCheckIsAboveThreshold()); // token = 2
    sublistenerCaptor2.getValue()
/*
    sublistenerCaptor3.getValue().headersRead(heders);
    ReentrantLock transport1Lock = new ReentrantLock();
        try {


    ClientStream mockStream1 = mock(ClientStream.class);
import org.junit.runner.RunWith;
    assertEquals(1, fakeClock.numPendingTasks());
      inOrder.verify(mockStream4).writeMessage(any(InputStream.class));
    verify(mockStream3).request(3);
    assertEquals(1, fakeClock.numPendingTasks());

    verify(mockStream).start(sublistenerCaptor.capture());
  public void throttledStream_FailWithRetriableStatusCode_WithoutPushback() {
    inOrder.verify(mockStream1).writeMessage(any(InputStream.class));
    // retry3
    inOrder.verify(mockStream2).flush(); // Memory leak workaround
    inOrder.verifyNoMoreInteractions();

    assertThat(statusCaptor.getValue().getDescription()).isEqualTo("cancelled while drained");
    fakeClock.forwardTime(HEDGING_DELAY_IN_SECONDS, TimeUnit.SECONDS);
    verify(retriableStreamRecorder, never()).postCommit();
    inOrder.verify(mockStream3).setFullStreamDecompression(false);

    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);
    verify(mockStream1).start(sublistenerCaptor1.capture());

    assertEquals(1, fakeClock.numPendingTasks());
  private RetriableStream<String> retriableStream =

  }
  }
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
    assertEquals(0, fakeClock.numPendingTasks());
    inOrder.verify(mockStream3).setMaxInboundMessageSize(MAX_INBOUND_MESSAGE_SIZE);
        any(Status.class), any(RpcProgress.class), any(Metadata.class));
    doReturn(mockStream2).when(retriableStreamRecorder).newSubstream(1);

    when(retriableStreamRecorder.newSubstream(anyInt()))
    assertFalse(throttle.isAboveThreshold());
    assertEquals(0, fakeClock.numPendingTasks());
    inOrder.verify(mockStream3).flush(); // Memory leak workaround
    inOrder.verify(mockStream4).setAuthority(AUTHORITY);
import static com.google.common.truth.Truth.assertThat;
        ArgumentCaptor.forClass(ClientStreamListener.class);
    assertEquals(1, fakeClock.numPendingTasks());
    inOrder.verify(mockStream2).isReady();
    inOrder.verify(mockStream3).setFullStreamDecompression(true);
        ArgumentCaptor.forClass(ClientStreamListener.class);
    // retry5

    inOrder.verify(mockStream1).start(sublistenerCaptor1.capture());
  }
        ArgumentCaptor.forClass(ClientStreamListener.class);
    assertEquals("1", iterable.iterator().next());
    sublistenerCaptor2.getValue().closed(

    transport1Activity.start();
      MethodDescriptor.<String, String>newBuilder()

    ClientStream mockStream2 = mock(ClientStream.class);
    inOrder.verify(mockStream1).setAuthority(AUTHORITY);
    inOrder.verify(mockStream3).isReady();
    assertEquals(CANCELLED_BECAUSE_COMMITTED, statusCaptor.getValue().getDescription());
    inOrder.verifyNoMoreInteractions();
    sublistenerCaptor4.getValue().closed(
    hedgingStream.appendTimeoutInsight(insight);

    retriableStream.request(789);
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
    ClientStream newSubstream(
    // hedge3 starts
                  }
    RetriableStream<String> retriableStream = newThrottledRetriableStream(throttle);
    ClientStream mockStream2 = mock(ClientStream.class);
    assertEquals(1, fakeClock.numPendingTasks());
    assertEquals(1, fakeClock.numPendingTasks());
        drainer, fakeClock.getScheduledExecutorService(), RETRY_POLICY, null, throttle);
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor2 =
          return null;
    hedgingStream.request(456);
    verify(retriableStreamRecorder, never()).postCommit();
    inOrder.verify(mockStream2).start(sublistenerCaptor2.capture());
  // particularly for OkHttp:
    assertThat(insight.toString()).isEqualTo(

  }

    ArgumentCaptor<ClientStreamListener> sublistenerCaptor2 =
    assertEquals(CANCELLED_BECAUSE_COMMITTED, statusCaptor.getValue().getDescription());
        ArgumentCaptor.forClass(ClientStreamListener.class);
        ArgumentCaptor.forClass(ClientStreamListener.class);
        ArgumentCaptor.forClass(ClientStreamListener.class);
    verifyNoInteractions(mockStream3);
    InOrder inOrder = inOrder(retriableStreamRecorder, mockStream1, mockStream2);

    fakeClock.forwardTime(HEDGING_DELAY_IN_SECONDS - 1, TimeUnit.SECONDS);
        Status.fromCode(RETRIABLE_STATUS_CODE_2), PROCESSED, new Metadata());
import com.google.common.collect.Iterables;
    ClientStreamTracer bufferSizeTracer1 = bufferSizeTracer;

        ArgumentCaptor.forClass(ClientStreamListener.class);
    inOrder.verify(mockStream3).setMaxOutboundMessageSize(MAX_OUTBOUND_MESSAGE_SIZE);
        ArgumentCaptor.forClass(ClientStreamListener.class);
        new Random() {
        Status.fromCode(NON_RETRIABLE_STATUS_CODE), PROCESSED, headers);
    verify(mockStream1).cancel(statusCaptor.capture());
                }));
    Metadata metadata = new Metadata();

    // mockStream1 is closed so it is not in the drainedSubstreams
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor2 =


    fakeClock.forwardTime(calculateBackoffWithRetries(0), TimeUnit.SECONDS);
    inOrder.verify(mockStream3).flush(); // Memory leak workaround
    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);
  public void pushback_noRetry() {
    bufferSizeTracer.outboundWireSize(100);
    InOrder inOrder =
        Status.fromCode(RETRIABLE_STATUS_CODE_1), PROCESSED, new Metadata());
  public void throttleStream_Succeed() {
    inOrder.verify(retriableStreamRecorder).postCommit();

                new NoopClientStream() {
    inOrder.verify(mockStream1).setFullStreamDecompression(true);
  }
    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);
    readiness.add(retriableStream.isReady()); // expected true
    Status fatal = FATAL_STATUS_CODE.toStatus();

  }
    inOrder.verify(retriableStreamRecorder).newSubstream(1);
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor6 =
        ArgumentCaptor.forClass(ClientStreamListener.class);
import io.grpc.Status;

    inOrder.verify(mockStream1).request(1);
  public void expBackoff_maxBackoff_maxRetryAttempts() {
    inOrder.verify(mockStream1).writeMessage(any(InputStream.class));
          scheduledExecutorService,
        method, new Metadata(), channelBufferUsed, PER_RPC_BUFFER_LIMIT, CHANNEL_BUFFER_LIMIT,
    fakeClock.forwardTime(HEDGING_DELAY_IN_SECONDS, TimeUnit.SECONDS);


    assertEquals(1, fakeClock.numPendingTasks());
  @Test
    // commit
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor4 =
    verify(mockStream2).cancel(statusCaptor.capture());
    inOrder.verify(mockStream4, times(2)).flush();

    inOrder.verify(retriableStreamRecorder).newSubstream(0);
    hedgingStream.start(masterListener);
    verify(retriableStreamRecorder).newSubstream(2);
    ClientStream mockStream2 = mock(ClientStream.class);
    headers.put(RetriableStream.GRPC_RETRY_PUSHBACK_MS, "" + pushbackInMillis);
    inOrder.verify(mockStream1).isReady();
 * Licensed under the Apache License, Version 2.0 (the "License");
    inOrder.verify(mockStream1).isReady();
    InOrder inOrder = inOrder(retriableStreamRecorder);
    inOrder.verifyNoMoreInteractions();

    fakeClock.forwardTime(1L, TimeUnit.SECONDS);
    void postCommit() {
    ClientStream mockStream1 = mock(ClientStream.class);
  @Test
  }
  public void normalRetry_thenNoTransparentRetry_andNoMoreRetry() {
      return retriableStreamRecorder.newSubstream(actualPreviousRpcAttemptsInHeader);
    InsightBuilder insight = new InsightBuilder();
  public void hedging_pushback_positive() {
    ClientStream mockStream1 = mock(ClientStream.class);
    retriableStream.start(masterListener);
}

    assertTrue(throttle.isAboveThreshold()); // count = 3
    ClientStream mockStream2 = mock(ClientStream.class); //on transport2
          method, headers, channelBufferUsed, perRpcBufferLimit, channelBufferLimit, callExecutor,
                  }

    inOrder.verify(mockStream2).flush(); // Memory leak workaround
    Throttle throttle = new Throttle(4f, 0.8f);
    inOrder.verify(mockStream1).start(sublistenerCaptor1.capture());
  }
    assertTrue(throttle.isAboveThreshold()); // count = 3
    hedgingStream.cancel(status);
    // start
    inOrder.verify(mockStream3).flush(); // Memory leak workaround
    ClientStream mockStream2 = mock(ClientStream.class);

        ArgumentCaptor.forClass(ClientStreamListener.class);
    verify(mockStream2).start(sublistenerCaptor2.capture());
    inOrder.verify(mockStream1).flush(); // Memory leak workaround
    ClientStreamListener listener1 = sublistenerCaptor1.getValue();
    inOrder.verify(mockStream3).flush(); // Memory leak workaround
    // transparent retry
      new HedgingPolicy(
                new NoopClientStream() {
import java.util.concurrent.TimeUnit;
    inOrder.verify(mockStream1).isReady();
    hedgingStream.sendMessage("msg1 after hedge3 fails");
      newThrottledHedgingStream(null /* throttle */);
    inOrder.verify(mockStream4).writeMessage(any(InputStream.class));
    readiness.add(retriableStream.isReady()); // expected true
    throttle.onSuccess(); // token = 4
    sublistenerCaptor2.getValue().closed(statusCaptor.getValue(), PROCESSED, new Metadata());
        ArgumentCaptor.forClass(ClientStreamListener.class);
    // cancel
    inOrder.verify(mockStream2).start(sublistenerCaptor2.capture());
    inOrder.verify(retriableStreamRecorder, never()).postCommit();
    fakeClock.forwardTime(HEDGING_DELAY_IN_SECONDS, TimeUnit.SECONDS);
    final ClientStream mockStream2 =
    verify(retriableStreamRecorder).postCommit();


    inOrder.verify(mockStream2).setDecompressorRegistry(DECOMPRESSOR_REGISTRY);
    }
            Status.fromCode(RETRIABLE_STATUS_CODE_1), PROCESSED, new Metadata());
    Metadata heders = new Metadata();
        retriableStreamRecorder,
  @Test
    inOrder.verify(mockStream2).setFullStreamDecompression(false);

    sublistenerCaptor1.getValue().closed(
    InOrder inOrder = inOrder(retriableStreamRecorder, mockStream1);
    fakeClock.forwardTime(calculateBackoffWithRetries(1), TimeUnit.SECONDS);

  }
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor2 =
          ImmutableSet.of(RETRIABLE_STATUS_CODE_1, RETRIABLE_STATUS_CODE_2));
    // mimic some other call in the channel triggers a throttle countdown
    fakeClock.forwardTime(HEDGING_DELAY_IN_SECONDS, TimeUnit.SECONDS);
    // no more transparent retry
    inOrder.verify(mockStream1).request(456);
    inOrder.verify(mockStream3).flush(); // Memory leak workaround

    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);
  }
                new NoopClientStream() {
          .setRequestMarshaller(new StringMarshaller())
  }
    inOrder.verify(mockStream1).flush(); // Memory leak workaround
    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);
    inOrder.verify(mockStream1).start(sublistenerCaptor1.capture());
                  @Override
    fakeClock.forwardTime(1L, TimeUnit.SECONDS);
        .thenReturn(mockStream1, mockStream2);
    ClientStream mockStream2 = mock(ClientStream.class);
  public void commitAndCancelWhileDraining() {

    Metadata headers = new Metadata();
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor = sublistenerCaptor3;
      ClientStream mockStream = mock(ClientStream.class);

    assertEquals(CANCELLED_BECAUSE_COMMITTED, statusCaptor.getValue().getDescription());
        .closed(status, REFUSED, metadata);

    inOrder.verify(mockStream1).writeMessage(any(InputStream.class));
      inOrder.verify(mockStream3).writeMessage(any(InputStream.class));
    inOrder.verifyNoMoreInteractions();
  @Test


    listener1.closed(
    retriableStream.start(masterListener);
    inOrder.verify(mockStream3).writeMessage(any(InputStream.class));
  }
    verify(retriableStreamRecorder).postCommit();
    Throttle throttle = new Throttle(4f, 0.8f);
    RetriableStream<String> hedgingStream = newThrottledHedgingStream(throttle);
        null, HEDGING_POLICY, throttle);
    when(retriableStreamRecorder.newSubstream(anyInt())).thenReturn(

    inOrder.verify(mockStream1, times(2)).flush();

        Status.fromCode(RETRIABLE_STATUS_CODE_1), PROCESSED, new Metadata());
    verify(mockStream1).start(sublistenerCaptor1.capture());
    }
  private static final Code NON_FATAL_STATUS_CODE_1 = Code.UNAVAILABLE;
    // retry
    sublistenerCaptor3.getValue().closed(
    inOrder.verifyNoMoreInteractions();

    verify(retriableStreamRecorder).newSubstream(1);
    verify(mockStream2).cancel(statusCaptor.capture());
        + "open=[[remote_addr=2.2.2.2:80], [remote_addr=2.2.2.2:81], [remote_addr=2.2.2.2:83]]]");
    assertEquals(0, fakeClock.numPendingTasks());
    fakeClock.forwardTime(HEDGING_DELAY_IN_SECONDS, TimeUnit.SECONDS);

            ClientStream.class,
    doAnswer(new Answer<Void>() {
import static org.junit.Assert.assertEquals;
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor =
      if (i == 998) {
    verify(retriableStreamRecorder, never()).postCommit();
        ArgumentCaptor.forClass(ClientStreamListener.class);


    inOrder.verify(retriableStreamRecorder).postCommit();
    inOrder.verify(mockStream1).start(sublistenerCaptor1.capture());
    fakeClock.forwardTime(HEDGING_DELAY_IN_SECONDS, TimeUnit.SECONDS);
    inOrder.verify(mockStream2).flush(); // Memory leak workaround
        boolean isTransparentRetry,
    inOrder.verify(mockStream2).writeMessage(any(InputStream.class));
    when(retriableStreamRecorder.newSubstream(anyInt())).thenReturn(mockStream1, mockStream2);
    assertEquals(Status.CANCELLED.getCode(), statusCaptor.getValue().getCode());
    doReturn(mockStream).when(retriableStreamRecorder).newSubstream(anyInt());
    // retry
        transport2Lock.unlock();
    inOrder.verifyNoMoreInteractions();
    verify(retriableStreamRecorder).newSubstream(1);
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor3 =
  private static final Code NON_FATAL_STATUS_CODE_2 = Code.DATA_LOSS;
    // commit

    retriableStream.cancel(Status.CANCELLED);
    verify(mockStream2).isReady();
    inOrder.verify(retriableStreamRecorder, never()).postCommit();
  }
    verify(mockStream2).isReady();
      sublistenerCaptor.getValue()
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
    inOrder.verifyNoMoreInteractions();
    verify(retriableStreamRecorder).postCommit();
  public void hedging_channelBufferLimitExceeded() {
    verify(retriableStreamRecorder, never()).postCommit();
import static io.grpc.internal.ClientStreamListener.RpcProgress.MISCARRIED;
    fakeClock.forwardTime(1L, TimeUnit.SECONDS);
    verify(mockStream1).start(sublistenerCaptor1.capture());
    fakeClock.forwardTime(calculateBackoffWithRetries(0), TimeUnit.SECONDS);
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
    inOrder.verify(retriableStreamRecorder).newSubstream(2);
    inOrder.verify(mockStream1).writeMessage(any(InputStream.class));
    verify(retriableStreamRecorder, never()).postCommit();
    assertEquals(1, fakeClock.numPendingTasks());
    inOrder.verify(mockStream1).start(sublistenerCaptor1.capture());


  @Test

import io.grpc.DecompressorRegistry;
    assertEquals(Status.CANCELLED.getCode(), statusCaptor.getValue().getCode());
        mockStream1, mockStream2, mockStream3, mockStream4, mockStream5, mockStream6, mockStream7);
  public void hedging_cancelled() {

          TimeUnit.SECONDS.toNanos(MAX_BACKOFF_IN_SECONDS),
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor =
      mock(RetriableStreamRecorder.class);
    assertEquals(1, fakeClock.numPendingTasks());

    ReentrantLock transport2Lock = new ReentrantLock();
    final Status cancelStatus = Status.CANCELLED.withDescription("c");
    sublistenerCaptor4.getValue().closed(
    inOrder.verifyNoMoreInteractions();
    return new RecordedRetriableStream(
        });
    insight = new InsightBuilder();
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor2 =
    // cancel
      super(
        Metadata metadata,
                  }
                      retriableStream.request(--numMessages);
  }
    // retry
    assertEquals(0, fakeClock.numPendingTasks());
    verify(retriableStreamRecorder).newSubstream(5);
    sublistenerCaptor1.getValue().closed(

    hedgingStream.setMaxOutboundMessageSize(MAX_OUTBOUND_MESSAGE_SIZE);
    ClientStream mockStream1 = mock(ClientStream.class);
    inOrder.verify(mockStream2).flush(); // Memory leak workaround
  public void retry_cancelWhileBackoff() {
        ArgumentCaptor.forClass(ClientStreamListener.class);
    inOrder.verify(mockStream3).flush(); // Memory leak workaround
    ClientStream mockStream2 =
        Status.fromCode(NON_RETRIABLE_STATUS_CODE), PROCESSED, new Metadata());



    ClientStream mockStream1 = mock(ClientStream.class);
    inOrder.verify(retriableStreamRecorder).postCommit();
    inOrder.verifyNoMoreInteractions();
                  @Override
    inOrder.verifyNoMoreInteractions();
  @Test
                }));
    hedgingStream.sendMessage("msg1 after commit");
        .closed(Status.fromCode(RETRIABLE_STATUS_CODE_1), REFUSED, new Metadata());
          @Override

    fakeClock.forwardTime(calculateBackoffWithRetries(0), TimeUnit.SECONDS);
    inOrder.verifyNoMoreInteractions();

    retriableStream.cancel(Status.CANCELLED);

    assertEquals(0, fakeClock.numPendingTasks());
        ArgumentCaptor.forClass(ClientStreamListener.class);
    doReturn(mockStream3).when(retriableStreamRecorder).newSubstream(1);
    verify(mockStream1).isReady();

    inOrder.verify(mockStream1).start(sublistenerCaptor1.capture());
    inOrder.verify(mockStream2).flush(); // Memory leak workaround
    throttle.onSuccess(); // token = 4
    doReturn(mockStream3).when(retriableStreamRecorder).newSubstream(2);
    RetriableStream<String> retriableStream = newThrottledRetriableStream(throttle);

    inOrder.verifyNoMoreInteractions();
    inOrder.verify(mockStream5).isReady();
    sublistenerCaptor.getValue().closed(
    inOrder.verify(retriableStreamRecorder).newSubstream(0);
                    listener.closed(
    sublistenerCaptor1.getValue().closed(
    verifyNoMoreInteractions(mockStream1);
    doReturn(mockStream2).when(retriableStreamRecorder).newSubstream(0);
    inOrder.verify(mockStream1).flush(); // Memory leak workaround
    verify(mockStream3).start(any(ClientStreamListener.class));
        ArgumentCaptor.forClass(ClientStreamListener.class);
    ClientStream mockStream4 = mock(ClientStream.class);
    retriableStream.start(masterListener);
    verify(mockStream2).start(sublistenerCaptor2.capture());
        ArgumentCaptor.forClass(ClientStreamListener.class);
    ClientStream mockStream1 = mock(ClientStream.class);
    assertTrue(throttle.onQualifiedFailureThenCheckIsAboveThreshold()); // count = 3
    ClientStream mockStream1 = mock(ClientStream.class);
                }));
        ArgumentCaptor.forClass(ClientStreamListener.class);
    assertFalse(throttle.isAboveThreshold());
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor4 =
                  public boolean isReady() {
        ArgumentCaptor.forClass(ClientStreamListener.class);

    verify(retriableStreamRecorder, never()).postCommit();
    bufferSizeTracer1.outboundWireSize(100);


    // closed even with retriable status


    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
    // a random one of the hedges receives headers
      "Stream thrown away because RetriableStream committed";
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor2 =
    sublistenerCaptor1.getValue().headersRead(new Metadata());
    inOrder.verify(mockStream4).start(sublistenerCaptor4.capture());
    ClientStream mockStream6 = mock(ClientStream.class);




    ClientStream mockStream2 = mock(ClientStream.class);
    retriableStream.start(masterListener);
    fakeClock.forwardTime(HEDGING_DELAY_IN_SECONDS, TimeUnit.SECONDS);
                  public void request(int numMessages) {
    inOrder.verify(mockStream2).isReady();
    assertEquals(PER_RPC_BUFFER_LIMIT, channelBufferUsed.addAndGet(0));
    inOrder.verify(mockStream1).request(3);
    ClientStream mockStream2 = mock(ClientStream.class);
        ArgumentCaptor.forClass(ClientStreamListener.class);
      public void run() {
    assertEquals(Status.CANCELLED.getCode(), statusCaptor.getValue().getCode());
    retriableStream.start(masterListener);
    sublistenerCaptor2.getValue().closed(

    retriableStream.sendMessage("msg2 after retry1");
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
import io.grpc.Codec;
    retriableStream.start(masterListener);
    inOrder.verifyNoMoreInteractions();

    fakeClock.forwardTime(1L, TimeUnit.SECONDS);

    inOrder.verify(mockStream3).setMessageCompression(true);
            delegatesTo(
 * Unless required by applicable law or agreed to in writing, software
  }
    }
  }
  public void retry_headersRead_closed() {

  @Test

    ClientStream mockStream2 = mock(ClientStream.class);
                      retriableStream.cancel(cancelStatus);
    // send more messages
    inOrder.verify(mockStream4).start(sublistenerCaptor4.capture());
    verify(masterListener).closed(status, PROCESSED, metadata);
                  @Override
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor3 =
    Status status = Status.fromCode(NON_RETRIABLE_STATUS_CODE);
    RetriableStream<String> unretriableStream = new RecordedRetriableStream(
    fakeClock.forwardTime(1, TimeUnit.SECONDS);
import static org.mockito.Mockito.verify;
    assertThat(insight.toString()).isEqualTo(
    sublistenerCaptor4.getValue().closed(
    ClientStream mockStream2 = mock(ClientStream.class);
    inOrder.verify(mockStream2).writeMessage(any(InputStream.class));

    headers.put(RetriableStream.GRPC_RETRY_PUSHBACK_MS, "" + pushbackInMillis);
    ClientStream mockStream3 = mock(ClientStream.class);
    throttle.onSuccess(); // token = 4
        new ClientStream[]{mockStream1, mockStream2, mockStream3, mockStream4};
    assertNull(originalHeaders.get(GRPC_PREVIOUS_RPC_ATTEMPTS));
    long delay = (long) (INITIAL_BACKOFF_IN_SECONDS * exponent);
        ArgumentCaptor.forClass(ClientStreamListener.class);
  }
    retriableStream.appendTimeoutInsight(insight);
        ArgumentCaptor.forClass(ClientStreamListener.class);

        null, null, null);
  }
    inOrder.verify(mockStream3, times(2)).flush();
    inOrder.verifyNoMoreInteractions();
    verify(mockStream).start(sublistenerCaptor.capture());
    ArgumentCaptor<Metadata> metadataCaptor = ArgumentCaptor.forClass(Metadata.class);
    // send more requests during backoff
    sublistenerCaptor1.getValue().closed(
      return retriableStreamRecorder.prestart();
    verify(retriableStreamRecorder).newSubstream(2);
    }).when(mockStream3).cancel(any(Status.class));
  }

    verify(mockStream2).start(sublistenerCaptor2.capture());
    inOrder.verify(mockStream2).request(3);
    ClientStream mockStream3 = mock(ClientStream.class);
            ClientStream.class,
import static org.mockito.Mockito.times;

                  @Override
    sublistenerCaptor2.getValue().headersRead(headers);
    sublistenerCaptor4.getValue().closed(fatal, PROCESSED, metadata);
import org.mockito.ArgumentCaptor;

        statusCaptor.capture(), any(RpcProgress.class), any(Metadata.class));
    hedgingStream.start(masterListener);
    inOrder.verifyNoMoreInteractions();

  @Test
    Metadata metadata = new Metadata();
    inOrder.verify(mockStream1).writeMessage(any(InputStream.class));
  private static final HedgingPolicy HEDGING_POLICY =

    fakeClock.forwardTime(HEDGING_DELAY_IN_SECONDS, TimeUnit.SECONDS);
          InsightBuilder insight = (InsightBuilder) in.getArguments()[0];
          hedgingPolicy,

    assertEquals(1, fakeClock.numPendingTasks());
    Status status = Status.fromCode(FATAL_STATUS_CODE);
    pushbackInMillis = 4567 * 1000;
    // normal retry
import java.util.concurrent.ScheduledExecutorService;
    inOrder.verify(retriableStreamRecorder).postCommit();
    verify(mockStream2).cancel(statusCaptor.capture());
    ClientStream mockStream3 = mock(ClientStream.class);
        transport2Lock.lock();
    // a random one of the hedges receives a negative pushback
        ArgumentCaptor.forClass(ClientStreamListener.class);
    verifyNoMoreInteractions(mockStream2);
    sublistenerCaptor1.getValue().headersRead(new Metadata());
                    return true;
    fakeClock.forwardTime(pushbackInMillis - 1, TimeUnit.MILLISECONDS);
    throttle.onSuccess(); // token = 3.2
    assertEquals(0, channelBufferUsed.addAndGet(0));
    verify(mockStream1).start(sublistenerCaptor1.capture());

    ArgumentCaptor<ClientStreamListener> sublistenerCaptor3 =
    // retry4
    inOrder.verify(mockStream3).setCompressor(COMPRESSOR);
    inOrder.verify(mockStream3).isReady();
    inOrder.verify(mockStream3).isReady();
    inOrder.verify(mockStream1).setMessageCompression(false);
  private static final String AUTHORITY = "fakeAuthority";
  public void pushback() {
    inOrder.verify(mockStream2).start(sublistenerCaptor2.capture());
    inOrder.verify(mockStream2).request(3);
    Status status = Status.fromCode(NON_RETRIABLE_STATUS_CODE);
import static org.mockito.Mockito.mock;

    fakeClock.forwardTime(calculateBackoffWithRetries(0) - 1L, TimeUnit.SECONDS);
        ArgumentCaptor.forClass(ClientStreamListener.class);
                    sublistenerCaptor2.set(listener);

        ArgumentCaptor.forClass(ClientStreamListener.class);
  public void hedging_maxAttempts() {
    ClientStream mockStream2 =
    inOrder.verify(retriableStreamRecorder, never()).postCommit();
    assertEquals(1, fakeClock.numPendingTasks());
    // all but one of the hedges fail

    inOrder.verify(mockStream2, times(2)).flush();
    inOrder.verify(mockStream3).isReady();
      @Override
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
            delegatesTo(
    ClientStream mockStream1 = mock(ClientStream.class);
  @Test
    fakeClock.forwardTime(1L, TimeUnit.SECONDS);
    bufferSizeTracer.outboundWireSize(2);
        boolean isHedgedStream) {
    assertEquals(1, fakeClock.numPendingTasks());
          public double nextDouble() {
          retryPolicy,
        NON_FATAL_STATUS_CODE_1.toStatus(), PROCESSED, new Metadata());
import org.junit.Test;
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =

    when(retriableStreamRecorder.newSubstream(anyInt()))


                    return true;
    RecordedRetriableStream(MethodDescriptor<String, ?> method, Metadata headers,


    doReturn(mockStream2).when(retriableStreamRecorder).newSubstream(1);

    inOrder.verify(mockStream6).isReady();
    Throttle throttle = new Throttle(4f, 0.8f);
      public Void answer(InvocationOnMock invocation) throws Throwable {

    when(retriableStreamRecorder.newSubstream(anyInt()))
    fakeClock.forwardTime(1L, TimeUnit.SECONDS);
    fakeClock.forwardTime(HEDGING_DELAY_IN_SECONDS, TimeUnit.SECONDS);

    assertFalse(throttle.isAboveThreshold()); // count = 2
    inOrder.verify(mockStream2).setMaxOutboundMessageSize(MAX_OUTBOUND_MESSAGE_SIZE);
    return newThrottledHedgingStream(throttle, MoreExecutors.directExecutor());
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor =
    Thread transport1Activity = new Thread(new Runnable() {

    assertTrue(throttle.onQualifiedFailureThenCheckIsAboveThreshold()); // token = 3
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor2 =
    assertFalse(throttle.isAboveThreshold()); // count = 2
    assertEquals(1, fakeClock.numPendingTasks());
        @Override
        verify(masterListener)
    inOrder.verify(mockStream2).isReady();

    verify(mockStream1).start(sublistenerCaptor1.capture());
    sublistenerCaptor1.getValue()
    fakeClock.runDueTasks();

    ArgumentCaptor<ClientStreamListener> sublistenerCaptor3 =
    ClientStream mockStream3 = mock(ClientStream.class);
  // Deadlock could also happen when two streams both gets headerRead() at the same time.
            transport1Lock.lock();
    assertFalse(throttle.onQualifiedFailureThenCheckIsAboveThreshold()); // count = 2
    inOrder.verifyNoMoreInteractions();
    ClientStream mockStream1 = mock(ClientStream.class);
    assertEquals(0, fakeClock.numPendingTasks());
    // hedge3 receives nonFatalStatus
  public void isReady_whenDrained() {
    inOrder.verify(mockStream4).flush(); // Memory leak workaround
    inOrder.verify(mockStream2).start(sublistenerCaptor2.capture());
                    retriableStream.cancel(

    verify(mockStream1).isReady();
  @Test
          sublistenerCaptor1.getValue().headersRead(new Metadata());
    inOrder.verify(mockStream1).setMaxOutboundMessageSize(MAX_OUTBOUND_MESSAGE_SIZE);
    inOrder.verify(mockStream1).setMaxOutboundMessageSize(MAX_OUTBOUND_MESSAGE_SIZE);
    ClientStream mockStream1 = mock(ClientStream.class);
    inOrder.verify(mockStream2).start(sublistenerCaptor2.capture());
    return newThrottledRetriableStream(throttle, MoreExecutors.directExecutor());
    sublistenerCaptor1.getValue().closed(
    // msg "substream2 request 3"
  // while waiting for transport1 (cancel stream requires lock). Thus deadlock.
    inOrder.verifyNoMoreInteractions();
    assertEquals(Status.CANCELLED.getCode(), statusCaptor.getValue().getCode());
    inOrder.verifyNoMoreInteractions();
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
            ClientStream.class,
      public void run() {
    Status status = Status.fromCode(RETRIABLE_STATUS_CODE_1);
  @Test

    ClientStream mockStream = mock(ClientStream.class);
    inOrder.verifyNoMoreInteractions();
 * limitations under the License.

    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);
        ArgumentCaptor.forClass(ClientStreamListener.class);
    sublistenerCaptor2.getValue()
  private static final RetryPolicy RETRY_POLICY =
            ArgumentCaptor.forClass(Metadata.class);
    ClientStream mockStream1 = mock(ClientStream.class);
    hedgingStream = newThrottledHedgingStream(null, fakeClock.getScheduledExecutorService());
    // retry, but don't drain
    inOrder.verify(mockStream4).setMessageCompression(false);
    assertEquals(CANCELLED_BECAUSE_COMMITTED, statusCaptor.getValue().getDescription());
    // start
    hedgingStream.setAuthority(AUTHORITY);
    @SuppressWarnings("DirectInvocationOnMock")
    ClientStream mockStream1 = mock(ClientStream.class);
    doReturn(mockStream2).when(retriableStreamRecorder).newSubstream(1);
    assertEquals(0, fakeClock.numPendingTasks());
        mock(
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor2 =
    ClientStreamListener listener = sublistenerCaptor1.getValue();
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
    verify(mockStream1).start(sublistenerCaptor1.capture());
    inOrder.verify(mockStream1).flush(); // Memory leak workaround
    ClientStream mockStream1 = mock(ClientStream.class);
      @Override
    assertEquals(1, fakeClock.numPendingTasks());

    ClientStream mockStream2 = mock(ClientStream.class);
    inOrder.verify(mockStream1).setMessageCompression(false);

                    }
  private final ChannelBufferMeter channelBufferUsed = new ChannelBufferMeter();
    ClientStream mockStream = mock(ClientStream.class);
      DecompressorRegistry.getDefaultInstance();
    fakeClock.forwardTime(calculateBackoffWithRetries(0) - 1L, TimeUnit.SECONDS);
      final int fakePort = 80 + i;
    for (int i = 0; i < 7; i++) {
    ClientStream mockStream1 = mock(ClientStream.class);
    inOrder.verify(mockStream2).request(345);

  }

        ArgumentCaptor.forClass(ClientStreamListener.class);
  }
    doReturn(mockStream2).when(retriableStreamRecorder).newSubstream(1);
    assertEquals(CANCELLED_BECAUSE_COMMITTED, statusCaptor.getValue().getDescription());

    inOrder.verifyNoMoreInteractions();
  private final FakeClock fakeClock = new FakeClock();

  }
    Metadata metadata = new Metadata();
    fakeClock.forwardTime(calculateBackoffWithRetries(0), TimeUnit.SECONDS);
    fakeClock.forwardTime(calculateBackoffWithRetries(0), TimeUnit.SECONDS);
    sublistenerCaptor2.getValue().closed(status, PROCESSED, metadata);

    doReturn(mockStream2).when(retriableStreamRecorder).newSubstream(0);
    inOrder.verifyNoMoreInteractions();
    doReturn(mockStream2).when(retriableStreamRecorder).newSubstream(1);
        } finally {
        public Void answer(InvocationOnMock in) {
    inOrder.verify(mockStream2).setMessageCompression(true);
      this.iterator = Arrays.asList(iss).iterator();

    assertEquals(1, fakeClock.numPendingTasks());
    headers = retriableStream.updateHeaders(originalHeaders, 345);
    doReturn(mockStream).when(retriableStreamRecorder).newSubstream(anyInt());
    inOrder.verify(retriableStreamRecorder).postCommit();
    sublistenerCaptor2.getValue()
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
        mock(

  @Test
        ArgumentCaptor.forClass(ClientStreamListener.class);
    sublistenerCaptor.getValue().headersRead(new Metadata());
    inOrder.verify(mockStream4).writeMessage(any(InputStream.class));
    fakeClock.forwardTime(calculateBackoffWithRetries(1) - 1L, TimeUnit.SECONDS);
    inOrder.verify(mockStream1).writeMessage(any(InputStream.class));
    Status status = Status.fromCode(RETRIABLE_STATUS_CODE_1);
    inOrder.verifyNoMoreInteractions();
    inOrder.verify(mockStream1).setCompressor(COMPRESSOR);
          .setResponseMarshaller(new StringMarshaller())
    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);
package io.grpc.internal;

        verify(retriableStreamRecorder).postCommit();
    inOrder.verify(mockStream1).cancel(statusCaptor.capture());
    assertEquals(Status.CANCELLED.getCode(), statusCaptor.getValue().getCode());


    inOrder.verify(mockStream2).isReady();
        ArgumentCaptor.forClass(ClientStreamListener.class);

    assertEquals(1, fakeClock.numPendingTasks());
        "[closed=[DATA_LOSS, UNAVAILABLE], open=[[remote_addr=2.2.2.2:443]]]");
        ArgumentCaptor.forClass(ClientStreamListener.class);
    ClientStream mockStream5 = mock(ClientStream.class);
            ClientStream.class,
        ArgumentCaptor.forClass(ClientStreamListener.class);
                  public void start(ClientStreamListener listener) {
    inOrder.verify(retriableStreamRecorder, never()).postCommit();
    assertEquals(0, fakeClock.numPendingTasks());
  @Test
    bufferSizeTracer2.outboundWireSize(100);
    retriableStream.start(masterListener);
    hedgingStream.setFullStreamDecompression(false);

    verifyNoMoreInteractions(mockStream1);
    listener.headersRead(new Metadata());
  }
    assertEquals(0, fakeClock.numPendingTasks());
  public void hedging_deadlock() throws Exception {

                    sublistenerCaptor1.getValue().onReady();
  }

    ClientStream mockStream6 = mock(ClientStream.class);

    fakeClock.forwardTime(HEDGING_DELAY_IN_SECONDS, TimeUnit.SECONDS);
    verify(mockStream).start(sublistenerCaptor.capture());
    // mimic some other call in the channel triggers a throttle countdown
    inOrder.verifyNoMoreInteractions();

    fakeClock.forwardTime(calculateBackoffWithRetries(0), TimeUnit.SECONDS);
    assertEquals(1, fakeClock.numPendingTasks());
    sublistenerCaptor2.getValue().closed(
import static org.mockito.Mockito.verifyNoInteractions;
    fakeClock.forwardTime(HEDGING_DELAY_IN_SECONDS, TimeUnit.SECONDS);
    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);


  // transport1 thread lock is held while waiting for transport2 lock for creating a new stream.
    verify(is).close();
    inOrder.verify(retriableStreamRecorder, never()).postCommit();
    assertTrue(throttle.onQualifiedFailureThenCheckIsAboveThreshold()); // count = 3
    ClientStream mockStream2 = mock(ClientStream.class);
                    if (numMessages == 3) {
    retriableStream.start(masterListener);
    retriableStream.start(masterListener);
import static org.junit.Assert.assertNull;
    inOrder.verify(mockStream2).isReady();
                      sublistenerCaptor2.get().headersRead(new Metadata());
 *
    fakeClock.forwardTime(calculateMaxBackoff() - 1L, TimeUnit.SECONDS);
            return mockStream4;

    inOrder.verify(mockStream3).start(sublistenerCaptor3.capture());
    hedgingStream.flush();

        executor, fakeClock.getScheduledExecutorService(),
        ArgumentCaptor.forClass(ClientStreamListener.class);
    verify(retriableStreamRecorder, never()).postCommit();
    inOrder.verify(mockStream2).setMessageCompression(false);
    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);
    retriableStream.start(masterListener);


        .thenReturn(mockStream1, mockStream2, mockStream3, mockStream4);
    assertEquals(0, fakeClock.numPendingTasks());
    inOrder.verify(mockStream2).isReady();
    verify(masterListener).closed(status, REFUSED, metadata);
    doReturn(mockStream2).when(retriableStreamRecorder).newSubstream(0);
        ArgumentCaptor.forClass(ClientStreamListener.class);


    fakeClock.forwardTime(1L, TimeUnit.SECONDS);
        ArgumentCaptor.forClass(ClientStreamListener.class);
  @After
import java.util.concurrent.CountDownLatch;

    hedgingStream.request(345);
    // mimic some other call in the channel triggers a throttle countdown
  public void headersRead_closed() {

    ClientStream mockStream3 = mock(ClientStream.class);
        .closed(Status.fromCode(NON_RETRIABLE_STATUS_CODE), REFUSED, new Metadata());
    doReturn(mockStream2).when(retriableStreamRecorder).newSubstream(1);
                new NoopClientStream() {
  @Test

  private static final double BACKOFF_MULTIPLIER = 2D;
        .thenReturn(mockStream1, mockStream2, mockStream3);
    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);
                  public boolean isReady() {
  @Test
    verify(retriableStreamRecorder, never()).postCommit();
    inOrder.verify(mockStream2).request(345);
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
        ArgumentCaptor.forClass(ClientStreamListener.class);
    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
    ClientStream mockStream7 = mock(ClientStream.class);
    InOrder inOrder = inOrder(retriableStreamRecorder);
    sublistenerCaptor1.getValue().closed(Status.CANCELLED, PROCESSED, metadata);
    latch.await();

    inOrder.verify(mockStream2).flush(); // Memory leak workaround

    doReturn(mockStream).when(retriableStreamRecorder).newSubstream(anyInt());
  }
    assertTrue(throttle.isAboveThreshold());
    fakeClock.forwardTime(calculateBackoffWithRetries(0), TimeUnit.SECONDS);
    fakeClock.forwardTime(calculateBackoffWithRetries(0) - 1L, TimeUnit.SECONDS);
    verify(mockStream1).cancel(statusCaptor.capture());
    inOrder.verifyNoMoreInteractions();
  }
    assertEquals(0, fakeClock.numPendingTasks());
            InsightBuilder insight = (InsightBuilder) in.getArguments()[0];
    sublistenerCaptor1.getValue().closed(status, PROCESSED, metadata);
    retriableStream.start(masterListener);
  }
        ArgumentCaptor.forClass(ClientStreamListener.class);
        Status.fromCode(RETRIABLE_STATUS_CODE_1), PROCESSED, headers);
    final ClientStream mockStream3 = mock(ClientStream.class);
                new NoopClientStream() {
    ClientStream mockStream1 = mock(ClientStream.class);
    verify(mockStream1, times(2)).isReady();
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
    inOrder.verify(mockStream5).start(sublistenerCaptor5.capture());
  }
          transport1Lock.unlock();
    assertThat(statusCaptor.getValue().getDescription()).isEqualTo("cancelled while requesting");
        Executor callExecutor,

    retriableStream.cancel(Status.CANCELLED.withDescription("on purpose"));
    verify(retriableStreamRecorder, never()).postCommit();
    Metadata metadata = new Metadata();

    InOrder inOrder = inOrder(
import java.util.ArrayList;

    inOrder.verify(mockStream2).flush(); // Memory leak workaround
                    readiness.add(retriableStream.isReady()); // expected false b/c in draining
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor2 =
import io.grpc.MethodDescriptor;
    headers.put(GRPC_PREVIOUS_RPC_ATTEMPTS, "3");
    assertEquals(CANCELLED_BECAUSE_COMMITTED, statusCaptor.getValue().getDescription());
    inOrder.verifyNoMoreInteractions();
    Metadata headers = new Metadata();
    verify(mockStream).start(sublistenerCaptor.capture());
    verify(mockStream1).start(sublistenerCaptor1.capture());
        transport2Lock.lock();
  @Test
    assertEquals(1, fakeClock.numPendingTasks());
    ClientStreamTracer bufferSizeTracer1 = bufferSizeTracer;
    sublistenerCaptor5.getValue().closed(
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
    assertThat(statusCaptor.getValue().getCode()).isEqualTo(Code.CANCELLED);

    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);
          BACKOFF_MULTIPLIER,

        ArgumentCaptor.forClass(ClientStreamListener.class);
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor3 =
        sublistenerCaptor = ArgumentCaptor.forClass(ClientStreamListener.class);
    sublistenerCaptor2.getValue().closed(Status.CANCELLED, PROCESSED, new Metadata());
    fakeClock.forwardTime(1L, TimeUnit.SECONDS);
    inOrder.verifyNoMoreInteractions();
        ArgumentCaptor.forClass(ClientStreamListener.class);

    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
    assertTrue(throttle.onQualifiedFailureThenCheckIsAboveThreshold()); // count = 3
    inOrder.verify(mockStream1).start(sublistenerCaptor1.capture());
    assertEquals(1, fakeClock.numPendingTasks());
  private static final String CANCELLED_BECAUSE_COMMITTED =
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
    headers.put(RetriableStream.GRPC_RETRY_PUSHBACK_MS, "");
    sublistenerCaptor.getValue().headersRead(new Metadata());

  @Test
                    // closed while draning

    headers.put(RetriableStream.GRPC_RETRY_PUSHBACK_MS, "" + pushbackInMillis);

    doReturn(mockStream).when(retriableStreamRecorder).newSubstream(anyInt());

    inOrder.verify(mockStream2).writeMessage(any(InputStream.class));
    inOrder.verify(retriableStreamRecorder).newSubstream(2);
    // the hedge mockStream4 starts

                  @Override
  public void hedging_receiveHeaders() {
    retriableStream.start(masterListener);
    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);
    retriableStream.setMessageCompression(false);
    final List<Boolean> readiness = new ArrayList<>();

  private static final Code NON_RETRIABLE_STATUS_CODE = Code.INTERNAL;
    when(retriableStreamRecorder.newSubstream(anyInt()))
  }

    assertEquals(Status.CANCELLED.getCode(), statusCaptor.getValue().getCode());
        ArgumentCaptor.forClass(ClientStreamListener.class);
 * See the License for the specific language governing permissions and
    verify(mockStream3).request(1);
    InOrder inOrder = inOrder(retriableStreamRecorder);
    assertEquals(Status.CANCELLED.getCode(), statusCaptor.getValue().getCode());
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor =
    hedgingStream.sendMessage("msg2 after hedge2 starts");
        method, new Metadata(), channelBufferUsed, PER_RPC_BUFFER_LIMIT, CHANNEL_BUFFER_LIMIT,
    hedgingStream.sendMessage("msg1 after hedge2 starts");
    sublistenerCaptor2.getValue()
    assertThat(statusCaptor.getValue().getCode()).isEqualTo(Code.CANCELLED);
    inOrder.verify(retriableStreamRecorder).newSubstream(0);

    final ClientStream mockStream2 =
    inOrder.verify(mockStream2).setMaxInboundMessageSize(MAX_INBOUND_MESSAGE_SIZE);

    ClientStream mockStream4 = mock(ClientStream.class);
    retriableStream.request(3);
    inOrder.verify(retriableStreamRecorder).postCommit();
    inOrder.verify(mockStream2).writeMessage(any(InputStream.class));
    inOrder.verify(mockStream3).isReady();
    retriableStream.start(masterListener);

    inOrder.verifyNoMoreInteractions();
    inOrder.verify(mockStream3).request(345);
    inOrder.verify(mockStream5).isReady();
        retriableStreamRecorder,
    assertEquals(100, channelBufferUsed.addAndGet(0));


  public void cancelWhileDraining() {
        Status.fromCode(RETRIABLE_STATUS_CODE_1), PROCESSED, new Metadata());
    assertTrue(throttle.isAboveThreshold()); // count = 3
  }
    inOrder.verify(mockStream2).request(100);
  public void operationsWhileDraining() {
    hedgingStream.setMaxInboundMessageSize(MAX_INBOUND_MESSAGE_SIZE);
        "[closed=[DATA_LOSS, UNAVAILABLE, INTERNAL], committed=[remote_addr=2.2.2.2:443]]");
      }
    ClientStream mockStream2 = mock(ClientStream.class);

    fakeClock.forwardTime(HEDGING_DELAY_IN_SECONDS, TimeUnit.SECONDS);
    inOrder.verify(mockStream1).start(sublistenerCaptor1.capture());

        mockStream1, mockStream2, mockStream3,
    int pushbackInMillis = 123;
        ArgumentCaptor.forClass(ClientStreamListener.class);
    assertFalse(throttle.onQualifiedFailureThenCheckIsAboveThreshold()); // token = 0
                        Status.CANCELLED.withDescription("cancelled while drained"));
    assertEquals(0, fakeClock.numPendingTasks());
  public void channelBufferLimitExceeded() {
    retriableStream = newThrottledRetriableStream(null, drainer.getScheduledExecutorService());
    retriableStream.sendMessage("msg2 during backoff2");
  public void transparentRetry_onlyOnceOnRefused() {
      new RetryPolicy(
  @Test
    doAnswer(new Answer<Void>() {
    assertEquals(Status.CANCELLED.getCode(), statusCaptor.getValue().getCode());
        mockStream1, mockStream2, mockStream3, mockStream4,
    sublistenerCaptor1.getValue().closed(
        Status.fromCode(RETRIABLE_STATUS_CODE_2), PROCESSED, new Metadata());
  @Test
    // retry2
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor6 =
        ArgumentCaptor.forClass(ClientStreamListener.class);
  @Test
  private RetriableStream<String> newThrottledRetriableStream(Throttle throttle, Executor drainer) {

    assertEquals(1, fakeClock.numPendingTasks());
    inOrder.verify(retriableStreamRecorder).newSubstream(0);
    inOrder.verifyNoMoreInteractions();

    inOrder.verify(mockStream3).flush(); // Memory leak workaround
    // start
                        Status.CANCELLED.withDescription("cancelled while retry start"));

    verify(retriableStreamRecorder, never()).postCommit();
        Status.fromCode(RETRIABLE_STATUS_CODE_1), PROCESSED, headers);
                  public void start(ClientStreamListener listener) {

  @Test
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
    ClientStream mockStream1 = mock(ClientStream.class);
    verify(masterListener).closed(same(status), any(RpcProgress.class), any(Metadata.class));
    fakeClock.forwardTime(calculateBackoffWithRetries(0), TimeUnit.SECONDS);
  public void normalRetry_thenNoTransparentRetry_butNormalRetry() {
    // verify channel buffer is adjusted
    inOrder.verify(mockStream4).setMessageCompression(true);

        Status.CANCELLED, PROCESSED, new Metadata());
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor2 =
    inOrder.verify(mockStream2).request(789);
      retriableStreamRecorder.postCommit();

    inOrder.verify(mockStream2).writeMessage(any(InputStream.class));

  public void retry_everythingDrained() {
import static org.junit.Assert.assertFalse;
        }
    inOrder.verify(mockStream3).writeMessage(any(InputStream.class));
    inOrder.verify(mockStream3).writeMessage(any(InputStream.class));
    hedgingStream.setMessageCompression(false);
        inOrder(retriableStreamRecorder, masterListener, mockStream1, mockStream2, mockStream3);
    verify(mockStream4).cancel(statusCaptor.capture());
        ArgumentCaptor.forClass(ClientStreamListener.class);
    assertThat(insight.toString()).isEqualTo(
    verify(mockStream2).start(sublistenerCaptor2.capture());
    inOrder.verify(mockStream2).isReady();
    ClientStream mockStream3 = mock(ClientStream.class);
    fakeClock.forwardTime(calculateBackoffWithRetries(0), TimeUnit.SECONDS);
            ClientStream.class,
    inOrder.verifyNoMoreInteractions();
                        Status.CANCELLED.withDescription("cancelled while requesting"));
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor2 =
  private static long calculateMaxBackoff() {

    verify(masterListener).closed(status, PROCESSED, metadata);
                  public boolean isReady() {
                    if (numMessages == 2) {
import static org.junit.Assert.assertTrue;
          sublistenerCaptor2.getValue()

    inOrder.verify(mockStream2).start(sublistenerCaptor2.capture());
    assertEquals(null, metadataCaptor.getValue().get(GRPC_PREVIOUS_RPC_ATTEMPTS));
    inOrder.verify(retriableStreamRecorder).newSubstream(0);
    inOrder.verify(mockStream3).request(345);
    inOrder.verify(retriableStreamRecorder, never()).postCommit();
    ClientStream mockStream1 = mock(ClientStream.class);
        NON_FATAL_STATUS_CODE_1.toStatus(), PROCESSED, new Metadata());
        ArgumentCaptor.forClass(ClientStreamListener.class);
    inOrder.verify(mockStream2).setMessageCompression(true);

  public void perRpcBufferLimitExceeded() {
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
    // retry3
    assertTrue(throttle.isAboveThreshold());
    retriableStream.start(masterListener);
    doReturn(mockStream3).when(retriableStreamRecorder).newSubstream(2);
  }
  public void hedging_pushback_negative() {
        mockStream1, mockStream2, mockStream3);

    InOrder inOrder = inOrder(retriableStreamRecorder);

  }

    ClientStream mockStream1 = mock(ClientStream.class);
          MAX_ATTEMPTS,
    inOrder.verify(mockStream4).flush(); // Memory leak workaround
        Status.fromCode(NON_RETRIABLE_STATUS_CODE), PROCESSED, headers);
    ClientStream mockStream1 = mock(ClientStream.class);
    verify(mockStream).start(sublistenerCaptor.capture());
    assertEquals(1, fakeClock.numPendingTasks());
                    sublistenerCaptor2.get().onReady();
    inOrder.verify(mockStream3).setMessageCompression(false);
        masterListener,
    sublistenerCaptor2.getValue().closed(
    verify(mockStream2).start(any(ClientStreamListener.class));
    inOrder.verifyNoMoreInteractions();
    Metadata originalHeaders = new Metadata();
        Status.CANCELLED, PROCESSED, new Metadata());
    Metadata metadata = new Metadata();
    retriableStream.start(masterListener);
                  }
        @Nullable RetryPolicy retryPolicy,
    double exponent = retryCount > 0 ? Math.pow(BACKOFF_MULTIPLIER, retryCount) : 1;
    // no more transparent retry
        ArgumentCaptor.forClass(ClientStreamListener.class);
    // transparent retry for hedge2
        ArgumentCaptor.forClass(ClientStreamListener.class);
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
        ArgumentCaptor.forClass(ClientStreamListener.class);


    assertFalse(throttle.onQualifiedFailureThenCheckIsAboveThreshold()); // count = 2


    inOrder.verify(mockStream1).isReady();
    inOrder.verify(mockStream2).start(sublistenerCaptor2.capture());
                    readiness.add(retriableStream.isReady()); // expected false b/c in draining
        ArgumentCaptor.forClass(ClientStreamListener.class);
    ClientStream mockStream2 = mock(ClientStream.class);
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =

        @Nullable HedgingPolicy hedgingPolicy,
            .closed(any(Status.class), any(RpcProgress.class), any(Metadata.class));
    fakeClock.forwardTime(calculateBackoffWithRetries(2) - 1L, TimeUnit.SECONDS);
    inOrder.verify(mockStream2).isReady();
    when(retriableStreamRecorder.newSubstream(anyInt())).thenReturn(

    ClientStream mockStream1 = mock(ClientStream.class);
    verify(mockStream1).start(sublistenerCaptor1.capture());
        // not random
    // headersRead
    Thread transport2Activity = new Thread(new Runnable() {
    inOrder.verify(mockStream1).isReady();
    inOrder.verify(mockStream1).start(sublistenerCaptor1.capture());
    inOrder.verify(mockStream1).isReady();
    public FakeMessageProducer(InputStream... iss) {
    verify(mockStream1).start(sublistenerCaptor1.capture());
    channelBufferUsed.addAndGet(CHANNEL_BUFFER_LIMIT - 200);
    assertEquals(1, fakeClock.numPendingTasks());
    ClientStream mockStream = mock(ClientStream.class);
    inOrder.verify(mockStream1).setFullStreamDecompression(true);

    inOrder.verify(mockStream3).start(sublistenerCaptor3.capture());
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =


    sublistenerCaptor1.getValue()
    inOrder.verifyNoMoreInteractions();
    verify(retriableStreamRecorder).postCommit();
    assertThat(statusCaptor.getValue().getCode()).isEqualTo(Code.CANCELLED);

    hedgingStream.start(masterListener);
    verify(mockStream2).start(sublistenerCaptor2.capture());


    ClientStream mockStream1 = mock(ClientStream.class);
        mockStream1, mockStream2, mockStream3, mockStream4, mockStream5, mockStream6, mockStream7);
    ClientStream mockStream3 = mock(ClientStream.class);
    fakeClock.forwardTime(HEDGING_DELAY_IN_SECONDS, TimeUnit.SECONDS);
    inOrder.verify(mockStream1).request(2);
    // closed

    sublistenerCaptor2.getValue().closed(status, PROCESSED, metadata);
    inOrder.verify(mockStream2).cancel(statusCaptor.capture());
        mockStream1, mockStream2, mockStream3);
    verify(mockStream2).start(any(ClientStreamListener.class));
    headers = new Metadata();
    inOrder.verify(mockStream2).writeMessage(any(InputStream.class));
                    retriableStream.sendMessage("substream1 request " + numMessages);
                  }
    verify(mockStream1).start(sublistenerCaptor1.capture());
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor2 =

  }

    inOrder.verify(mockStream4).start(sublistenerCaptor4.capture());
        ArgumentCaptor.forClass(ClientStreamListener.class);
    inOrder.verifyNoMoreInteractions();
        ArgumentCaptor.forClass(ClientStreamListener.class);
import org.mockito.invocation.InvocationOnMock;
        ArgumentCaptor.forClass(ClientStreamListener.class);
    assertEquals(Status.CANCELLED.getCode(), statusCaptor.getValue().getCode());
    ClientStream mockStream2 = mock(ClientStream.class);
  @Test
    doReturn(mockStream3).when(retriableStreamRecorder).newSubstream(0);
    fakeClock.forwardTime(HEDGING_DELAY_IN_SECONDS, TimeUnit.SECONDS);
    InOrder inOrder = inOrder(retriableStreamRecorder, mockStream1, mockStream2);

    inOrder.verify(mockStream3).isReady();
  @Test
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor3 =
import io.grpc.ClientStreamTracer;
    retriableStream.request(789);
    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(anyInt());
    // drain transparent retry
    assertEquals(1, fakeClock.numPendingTasks());

    // a random one of the hedges fails

    }, "Thread-transport2");
    doReturn(mockStream).when(retriableStreamRecorder).newSubstream(anyInt());
                  @Override
    // start
    inOrder.verify(mockStream3).flush(); // Memory leak workaround
    inOrder.verifyNoMoreInteractions();
        ArgumentCaptor.forClass(ClientStreamListener.class);
            delegatesTo(
    fakeClock.forwardTime(1L, TimeUnit.MILLISECONDS);
    inOrder.verify(retriableStreamRecorder).postCommit();
    inOrder.verify(mockStream2).flush(); // Memory leak workaround
          latch.countDown();

    // retry

  @Test
    assertThat(statusCaptor.getValue().getCode()).isEqualTo(Code.CANCELLED);
    assertEquals(1, fakeClock.numPendingTasks());
    Metadata headers = new Metadata();
    assertTrue(throttle.onQualifiedFailureThenCheckIsAboveThreshold()); // count = 3
    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);
        .thenReturn(mockStream2)
import static org.mockito.ArgumentMatchers.any;


    ArgumentCaptor<ClientStreamListener> sublistenerCaptor2 =
  }
  public void throttledStream_FailWithNonRetriableStatusCode_WithoutPushback() {

    retriableStream.request(1);
    fakeClock.forwardTime(calculateBackoffWithRetries(1), TimeUnit.SECONDS);
    }
                }));
        ArgumentCaptor.forClass(ClientStreamListener.class);


    assertEquals(1, fakeClock.numPendingTasks());


    inOrder.verify(retriableStreamRecorder).postCommit();
import io.grpc.internal.RetriableStream.Throttle;
        Status.fromCode(NON_FATAL_STATUS_CODE_1), PROCESSED, headers);
    InOrder inOrder = inOrder(
    inOrder.verify(mockStream4).setFullStreamDecompression(true);
        .closed(Status.fromCode(RETRIABLE_STATUS_CODE_1), REFUSED, new Metadata());
        Status.fromCode(NON_FATAL_STATUS_CODE_1), PROCESSED, headers);

    retriableStream.sendMessage("msg1");
        mockStream1, mockStream2, mockStream3, mockStream4,
    assertEquals(0, fakeClock.numPendingTasks());
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
                  public void start(ClientStreamListener listener) {
    Throttle throttle = new Throttle(4f, 0.8f);
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
        Status.fromCode(NON_FATAL_STATUS_CODE_1), PROCESSED, new Metadata());
    verify(retriableStreamRecorder).postCommit();
    assertEquals(1, fakeClock.numPendingTasks());
                new NoopClientStream() {

    retriableStream.sendMessage("msg1 during backoff1");
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor2 =
    doReturn(mockStream).when(retriableStreamRecorder).newSubstream(anyInt());
  }
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
          ? 0 : Integer.valueOf(metadata.get(GRPC_PREVIOUS_RPC_ATTEMPTS));
                  public boolean isReady() {
      }
    fakeClock.forwardTime(HEDGING_DELAY_IN_SECONDS, TimeUnit.SECONDS);
  @Test
    inOrder.verify(mockStream2).start(sublistenerCaptor2.capture());
    assertTrue(throttle.isAboveThreshold());
  @Test
    assertEquals("345", headers.get(GRPC_PREVIOUS_RPC_ATTEMPTS));
    sublistenerCaptor.getValue().closed(
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
    verify(mockStream1).start(sublistenerCaptor1.capture());
    inOrder.verifyNoMoreInteractions();
    inOrder.verify(mockStream4).isReady();

    ArgumentCaptor<ClientStreamListener> sublistenerCaptor2 =
    // send more messages

    inOrder.verify(mockStream1).writeMessage(any(InputStream.class));
  }
    int pushbackInMillis = 123;
    verify(retriableStreamRecorder).newSubstream(5);
    Metadata metadata = new Metadata();
        ArgumentCaptor.forClass(ClientStreamListener.class);
    retriableStream.setMessageCompression(true);
    ClientStream mockStream = mock(ClientStream.class);
    sublistenerCaptor5.getValue().closed(
    when(retriableStreamRecorder.newSubstream(anyInt())).thenReturn(
import com.google.common.collect.ImmutableSet;
    retriableStream.sendMessage("msg3 during backoff2");
    channelBufferUsed.addAndGet(CHANNEL_BUFFER_LIMIT - 200);
  @Test

                  public void start(ClientStreamListener listener) {
    final AtomicReference<ClientStreamListener> sublistenerCaptor2 =
    retriableStream.start(masterListener);
    inOrder.verify(mockStream3).setMessageCompression(true);
    retriableStream.start(masterListener);

    inOrder.verify(mockStream1).request(3);

    assertEquals(1, fakeClock.numPendingTasks());
    inOrder.verify(mockStream3).isReady();

    assertEquals(CANCELLED_BECAUSE_COMMITTED, statusCaptor.getValue().getDescription());
        ArgumentCaptor.forClass(ClientStreamListener.class);
    verifyNoMoreInteractions(mockStream1);
    transport2Activity.start();
        .closed(Status.fromCode(RETRIABLE_STATUS_CODE_1), PROCESSED, new Metadata());
  private static final long CHANNEL_BUFFER_LIMIT = 2000;
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
    assertFalse(throttle.onQualifiedFailureThenCheckIsAboveThreshold()); // count = 2
    inOrder.verify(mockStream5).start(sublistenerCaptor5.capture());
    inOrder.verifyNoMoreInteractions();
  @Test
  public void transparentRetry_unlimitedTimesOnMiscarried() {
  }
  }
    ClientStream mockStream3 = mock(ClientStream.class);
    ClientStream mockStream4 = mock(ClientStream.class); //on transport1

   */


        method, new Metadata(), channelBufferUsed, PER_RPC_BUFFER_LIMIT, CHANNEL_BUFFER_LIMIT,
    doReturn(mockStream).when(retriableStreamRecorder).newSubstream(anyInt());
    verify(retriableStreamRecorder).newSubstream(0);
    verify(retriableStreamRecorder).newSubstream(4);
    // stream settings before start
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
        ArgumentCaptor.forClass(ClientStreamListener.class);

    assertEquals(0, fakeClock.numPendingTasks());

    final ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
    inOrder.verify(retriableStreamRecorder).newSubstream(0);


    verify(mockStream1).start(sublistenerCaptor1.capture());
  }
  @Test
    ClientStream mockStream1 = mock(ClientStream.class);
    verify(retriableStreamRecorder, never()).postCommit();
    verify(retriableStreamRecorder).postCommit();
    hedgingStream.start(masterListener);


    ArgumentCaptor<ClientStreamListener> sublistenerCaptor4 =
        mockStream1, mockStream2, mockStream3, mockStream4, mockStream5, mockStream6, mockStream7);
    assertEquals(1, fakeClock.numPendingTasks());
    assertFalse(throttle.isAboveThreshold()); // count = 2


        .closed(Status.fromCode(NON_RETRIABLE_STATUS_CODE), MISCARRIED, new Metadata());
    inOrder.verify(mockStream2).setFullStreamDecompression(true);
        });
    sublistenerCaptor2.getValue().closed(
    inOrder.verifyNoMoreInteractions();
    // hedge2 receives a pushback for HEDGING_DELAY_IN_SECONDS - 1 second
    inOrder.verifyNoMoreInteractions();
    inOrder.verify(mockStream1).isReady();
    assertEquals(1, fakeClock.numPendingTasks());
    // mimic some other call in the channel triggers a throttle countdown
    inOrder.verify(mockStream2).flush(); // Memory leak workaround

    ClientStream mockStream1 = mock(ClientStream.class);
    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);
  @Test
import static io.grpc.internal.ClientStreamListener.RpcProgress.REFUSED;
    fakeClock.forwardTime(HEDGING_DELAY_IN_SECONDS, TimeUnit.SECONDS);
    verify(retriableStreamRecorder, never()).postCommit();

    ClientStream mockStream1 = mock(ClientStream.class);
    ClientStreamTracer bufferSizeTracer2 = bufferSizeTracer;
    headers.put(RetriableStream.GRPC_RETRY_PUSHBACK_MS, "99000");

    throttle.onSuccess(); // token = 1.6
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
    inOrder.verifyNoMoreInteractions();
    inOrder.verify(mockStream2).isReady();
    inOrder.verifyNoMoreInteractions();
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
          throttle);
            delegatesTo(
    // retry1
        Status.fromCode(FATAL_STATUS_CODE), PROCESSED, new Metadata());
    doReturn(mockStream2).when(retriableStreamRecorder).newSubstream(1);
    inOrder.verify(retriableStreamRecorder).newSubstream(1);
    inOrder.verify(retriableStreamRecorder, never()).postCommit();
      inOrder.verify(mockStream3).flush(); // Memory leak workaround

    inOrder.verify(mockStream2).start(sublistenerCaptor2.capture());
    sublistenerCaptor4.getValue().closed(
    ClientStream mockStream1 = mock(ClientStream.class);
import static org.junit.Assert.assertNotSame;

    verify(mockStream1).isReady();
    inOrder.verify(retriableStreamRecorder).newSubstream(2);
      inOrder.verify(mockStream4).flush(); // Memory leak workaround

    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);
    inOrder.verify(retriableStreamRecorder, never()).postCommit();
        ArgumentCaptor.forClass(ClientStreamListener.class);
    inOrder.verifyNoMoreInteractions();
    inOrder.verify(retriableStreamRecorder).postCommit();
    retriableStream.start(masterListener);
    retriableStream.setMaxInboundMessageSize(MAX_INBOUND_MESSAGE_SIZE);
    verifyNoMoreInteractions(mockStream1, mockStream2);

    ClientStream[] mockStreams =
    inOrder.verify(mockStream3).request(456);
    for (int i = 0; i < mockStreams.length; i++) {
    verify(retriableStreamRecorder, never()).postCommit();
    inOrder.verify(mockStream1, times(2)).flush();
    retriableStream.start(masterListener);
import static org.mockito.ArgumentMatchers.anyInt;
    RetriableStream<String> retriableStream = newThrottledRetriableStream(throttle);
        retriableStreamRecorder, masterListener);
  @Test
    assertNull(headers.get(GRPC_PREVIOUS_RPC_ATTEMPTS));
    inOrder.verify(mockStream2).setAuthority(AUTHORITY);
import io.grpc.internal.RetriableStream.ChannelBufferMeter;
    inOrder.verify(mockStream2).isReady();
    sublistenerCaptor6.getValue().closed(
    inOrder.verify(mockStream1).setMaxInboundMessageSize(MAX_INBOUND_MESSAGE_SIZE);
    doReturn(mockStream2).when(retriableStreamRecorder).newSubstream(1);

    assertEquals(1, fakeClock.numPendingTasks());
    retriableStream.sendMessage("msg2");

    assertEquals(1, fakeClock.numPendingTasks());

    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =


    verify(mockStream1, never()).request(anyInt());
                }));
    InputStream is = mock(InputStream.class);
    retriableStream.sendMessage("msg1");
                    if (numMessages == 100) {
  }
    inOrder.verify(mockStream3).writeMessage(any(InputStream.class));
    // transparent retry

        mockStream1, mockStream2, mockStream3, mockStream4, mockStream5, mockStream6, mockStream7,
    bufferSizeTracer.outboundWireSize(2);
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor2 =
    @SuppressWarnings("DirectInvocationOnMock")
      public Void answer(InvocationOnMock invocation) throws Throwable {
    inOrder.verifyNoMoreInteractions();
    ClientStream mockStream2 = mock(ClientStream.class);
        return null;

    // mimic some other call in the channel triggers a throttle countdown
    // no more retry
  }
        Status.fromCode(RETRIABLE_STATUS_CODE_1), PROCESSED, new Metadata());



    assertFalse(throttle.isAboveThreshold());
    Metadata headers = new Metadata();
    // retry
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
    verify(masterListener).closed(status, PROCESSED, metadata);
        MoreExecutors.directExecutor(), fakeClock.getScheduledExecutorService(),
    sublistenerCaptor3.getValue().closed(



        ArgumentCaptor.forClass(ClientStreamListener.class);
    inOrder.verify(mockStream3).isReady();
  private RetriableStream<String> hedgingStream =
      newThrottledRetriableStream(null /* throttle */);
    inOrder.verify(mockStream2).flush(); // Memory leak workaround
    verify(mockStream2).start(any(ClientStreamListener.class));
            insight.appendKeyValue("remote_addr", "2.2.2.2:" + fakePort);
        NON_FATAL_STATUS_CODE_2.toStatus(), PROCESSED, new Metadata());
    // send one more message
    inOrder.verifyNoMoreInteractions();
    // normal retry
    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);
    inOrder.verify(mockStream1).flush(); // Memory leak workaround

import static org.mockito.Mockito.doReturn;
    assertEquals(1, fakeClock.numPendingTasks());
    inOrder.verifyNoMoreInteractions();
          @Override
    hedgingStream.setMessageCompression(true);
    inOrder.verify(mockStream3).writeMessage(any(InputStream.class));
  private RetriableStream<String> newThrottledHedgingStream(Throttle throttle) {
import static org.mockito.Mockito.never;
    inOrder.verify(mockStream2, times(2)).writeMessage(any(InputStream.class));
    inOrder.verify(mockStream1).start(sublistenerCaptor1.capture());
    fakeClock.forwardTime(pushbackInMillis, TimeUnit.MILLISECONDS);
                    // cancel while draining
          .closed(Status.fromCode(NON_RETRIABLE_STATUS_CODE), MISCARRIED, new Metadata());
    fakeClock.forwardTime(calculateBackoffWithRetries(0), TimeUnit.SECONDS);

  // e.g. stream1 subListener gets closed() and in turn creates another stream. This ends up with
    final ClientStream mockStream2 =
    inOrder.verify(mockStream1).start(sublistenerCaptor1.capture());


    ClientStream mockStream3 = mock(ClientStream.class);

    inOrder.verifyNoMoreInteractions();
    assertEquals(Status.CANCELLED.getCode(), statusCaptor.getValue().getCode());
    inOrder.verify(mockStream2).writeMessage(any(InputStream.class));
    // retry


   * called.
  public void transparentRetry_cancel_race() {
    headers.put(RetriableStream.GRPC_RETRY_PUSHBACK_MS, "");
    assertFalse(throttle.onQualifiedFailureThenCheckIsAboveThreshold()); // token = 2
  // This is for hedging deadlock when multiple in-flight streams races when transports call back,
    verify(retriableStreamRecorder).postCommit();
    inOrder.verify(mockStream1).isReady();
    inOrder.verify(mockStream2).writeMessage(any(InputStream.class));
        ArgumentCaptor.forClass(ClientStreamListener.class);
      @SuppressWarnings("LockNotBeforeTry")

    retriableStream.start(masterListener);
    inOrder.verifyNoMoreInteractions();

    doAnswer(new Answer<Void>() {
        ArgumentCaptor.forClass(ClientStreamListener.class);
    inOrder.verify(mockStream1).isReady();
                new NoopClientStream() {
    assertTrue(throttle.onQualifiedFailureThenCheckIsAboveThreshold()); // count = 3
    Metadata headers = new Metadata();

    inOrder.verify(mockStream2).start(sublistenerCaptor2.capture());
  private static final double FAKE_RANDOM = .5D;
    sublistenerCaptor1.getValue().closed(
  public void inboundMessagesClosedOnCancel() throws Exception {
    ClientStream mockStream6 = mock(ClientStream.class);
  @Test


    ArgumentCaptor<ClientStreamListener> sublistenerCaptor3 =
    inOrder.verifyNoMoreInteractions();
        Status.fromCode(RETRIABLE_STATUS_CODE_1), PROCESSED, new Metadata());
        mockStream1, mockStream2,
    inOrder.verify(mockStream3, times(2)).flush();

    verify(mockStream1).start(sublistenerCaptor1.capture());
    fakeClock.forwardTime(1, TimeUnit.SECONDS);
    assertEquals(0, fakeClock.numPendingTasks());

    hedgingStream.start(masterListener);
    inOrder.verify(mockStream3).writeMessage(any(InputStream.class));
    inOrder.verify(mockStream1).start(sublistenerCaptor1.capture());
    retriableStream.flush();
    sublistenerCaptor2.getValue().closed(
    headers.put(RetriableStream.GRPC_RETRY_PUSHBACK_MS, "101000");


    assertFalse(throttle.onQualifiedFailureThenCheckIsAboveThreshold()); // token = 0
    verify(mockStream2).start(sublistenerCaptor2.capture());
    inOrder.verify(mockStream6).isReady();
    inOrder.verify(mockStream2).cancel(cancelStatus);
    ClientStream mockStream1 = mock(ClientStream.class); //on transport1
import static org.mockito.AdditionalAnswers.delegatesTo;
    inOrder.verify(mockStream3).start(sublistenerCaptor3.capture());

      @Override
    when(retriableStreamRecorder.newSubstream(anyInt()))
    }
    RetriableStream<String> retriableStream = newThrottledRetriableStream(throttle);

    verify(retriableStreamRecorder).postCommit();
    listener.messagesAvailable(new FakeMessageProducer(is));
    doReturn(false).when(mockStream1).isReady(); // mockStream1 closed, so isReady false
    sublistenerCaptor1.getValue().closed(
    inOrder.verify(retriableStreamRecorder).newSubstream(0);
    Metadata metadata = new Metadata();
    assertFalse(throttle.onQualifiedFailureThenCheckIsAboveThreshold()); // count = 1
    retriableStream.request(3);
        return null;
    retriableStream.sendMessage("msg3");
    sublistenerCaptor1.getValue().closed(Status.CANCELLED, PROCESSED, new Metadata());
  @Test
    bufferSizeTracer1.outboundWireSize(PER_RPC_BUFFER_LIMIT - 1);
    private final Iterator<InputStream> iterator;
    fakeClock.forwardTime(1L, TimeUnit.SECONDS);
                    // commit while draining

    sublistenerCaptor3.getValue()
 *     http://www.apache.org/licenses/LICENSE-2.0
    inOrder.verifyNoMoreInteractions();

    retriableStream.appendTimeoutInsight(insight);
    Metadata headers = new Metadata();
        ArgumentCaptor.forClass(ClientStreamListener.class);
    verify(retriableStreamRecorder).postCommit();
import javax.annotation.Nullable;
    fakeClock.forwardTime(calculateBackoffWithRetries(0), TimeUnit.SECONDS);
    // transparent retry
    @Override
    inOrder.verify(retriableStreamRecorder).prestart();

    hedgingStream.sendMessage("msg3");
    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);
  public void droppedShouldNeverRetry() {
  @Test
    retriableStream.sendMessage("msg 1");
    assertEquals(Status.CANCELLED.getCode(), statusCaptor.getValue().getCode());
    retriableStream.setFullStreamDecompression(false);
        ArgumentCaptor.forClass(ClientStreamListener.class);
    verify(mockStream3).start(sublistenerCaptor3.capture());

    ClientStream mockStream1 = mock(ClientStream.class);
    retriableStream.setFullStreamDecompression(true);
    fakeClock.forwardTime(HEDGING_DELAY_IN_SECONDS, TimeUnit.SECONDS);
    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);
    hedgingStream.sendMessage("msg1");
  public void noRetry_transparentRetry_noEarlyCommit() {
        .closed(Status.fromCode(RETRIABLE_STATUS_CODE_1), PROCESSED, new Metadata());
import io.grpc.Compressor;
    Status status = Status.fromCode(RETRIABLE_STATUS_CODE_1);
    inOrder.verify(mockStream1).setMessageCompression(true);
    InOrder inOrder = inOrder(retriableStreamRecorder);
    assertEquals(1, fakeClock.numPendingTasks());
        mockStream1, mockStream2, mockStream3);
    inOrder.verifyNoMoreInteractions();
    verify(masterListener).closed(status, PROCESSED, metadata);
    verify(masterListener).closed(status, REFUSED, metadata);
    ClientStream mockStream4 = mock(ClientStream.class);
    assertTrue(throttle.onQualifiedFailureThenCheckIsAboveThreshold()); // count = 3
    inOrder.verify(mockStream4).request(345);
    fakeClock.forwardTime(HEDGING_DELAY_IN_SECONDS, TimeUnit.SECONDS);
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
    // more transparent retry
        ArgumentCaptor.forClass(ClientStreamListener.class);
                  @Override
    verify(masterListener).closed(
    fakeClock.forwardTime(HEDGING_DELAY_IN_SECONDS, TimeUnit.SECONDS);
    retriableStream.start(masterListener);

    assertTrue(throttle.isAboveThreshold()); // count = 3
    inOrder.verify(mockStream2).flush(); // Memory leak workaround

    verify(mockStream2).isReady();
    inOrder.verify(mockStream1).start(sublistenerCaptor1.capture());
    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);
  private static final Code RETRIABLE_STATUS_CODE_2 = Code.DATA_LOSS;
    hedgingStream.start(masterListener);

    inOrder.verify(retriableStreamRecorder).newSubstream(anyInt());
                  }
    inOrder.verify(mockStream4).flush(); // Memory leak workaround
    assertTrue(throttle.isAboveThreshold());
                }));
    // mimic some other call in the channel triggers a throttle countdown
        retriableStreamRecorder,
 * You may obtain a copy of the License at
    sublistenerCaptor1.getValue().closed(status, PROCESSED, metadata);

    verify(retriableStreamRecorder).postCommit();
    hedgingStream.start(masterListener);
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor3 =

      @SuppressWarnings("LockNotBeforeTry")
    @Override
    inOrder.verify(mockStream6).start(sublistenerCaptor6.capture());
    fakeClock.forwardTime(HEDGING_DELAY_IN_SECONDS, TimeUnit.SECONDS);
    Metadata headers = new Metadata();
    inOrder.verify(mockStream3).setMaxOutboundMessageSize(MAX_OUTBOUND_MESSAGE_SIZE);
    verify(mockStream1).start(sublistenerCaptor1.capture());

    InOrder inOrder = inOrder(

    InOrder inOrder = inOrder(retriableStreamRecorder);
        mock(
                    retriableStream.sendMessage("substream2 request " + numMessages);

    ClientStream mockStream3 = mock(ClientStream.class);
 * Copyright 2017 The gRPC Authors
    assertEquals(1, fakeClock.numPendingTasks());
        verify(retriableStreamRecorder, never()).postCommit();
    Throttle throttle = new Throttle(4f, 0.8f);
    retriableStream.setMaxOutboundMessageSize(MAX_OUTBOUND_MESSAGE_SIZE);
    assertTrue(throttle.isAboveThreshold());

    verify(masterListener).headersRead(metadataCaptor.capture());
    retriableStream.cancel(Status.CANCELLED);

    // verify channel buffer is adjusted
    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);
    Iterable<String> iterable = metadataCaptor.getValue().getAll(GRPC_PREVIOUS_RPC_ATTEMPTS);
        ArgumentCaptor.forClass(ClientStreamListener.class);
    // start
    ClientStream mockStream1 = mock(ClientStream.class);
      @Override
import org.junit.runners.JUnit4;
  @Test
    verify(retriableStreamRecorder).newSubstream(3);
    inOrder.verify(mockStream1).isReady();
        ArgumentCaptor.forClass(ClientStreamListener.class);
    Status status = Status.CANCELLED.withDescription("cancelled");
        ArgumentCaptor.forClass(ClientStreamListener.class);
    retriableStream.start(masterListener);
    verify(retriableStreamRecorder).postCommit();
  }
    retriableStream.setCompressor(COMPRESSOR);

                }));
    fakeClock.forwardTime(HEDGING_DELAY_IN_SECONDS, TimeUnit.SECONDS);
    fakeClock.forwardTime(HEDGING_DELAY_IN_SECONDS, TimeUnit.SECONDS);
                    sublistenerCaptor1.set(listener);
    inOrder.verify(mockStream3).request(456);
  public void throttledStream_FailWithNonRetriableStatusCode_WithNonRetriablePushback() {
  @Test
    hedgingStream.flush();
    inOrder.verify(masterListener).headersRead(heders);

    assertThat(readiness).containsExactly(false, true, false, false, true).inOrder();
    // Calculate the exponential backoff delay with jitter
    inOrder.verifyNoMoreInteractions();
    when(retriableStreamRecorder.newSubstream(anyInt())).thenReturn(

                new NoopClientStream() {
    sublistenerCaptor1.getValue().closed(
    inOrder.verifyNoMoreInteractions();
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor3 =
    sublistenerCaptor1.getValue()
                  public void start(ClientStreamListener listener) {
    inOrder.verify(mockStream2).isReady();
    ClientStream mockStream3 = mock(ClientStream.class);
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor3 =


    sublistenerCaptor4.getValue().closed(Status.CANCELLED, PROCESSED, metadata);

    assertEquals(1, fakeClock.numPendingTasks());
  public void headersRead_cancel() {
    assertTrue(throttle.onQualifiedFailureThenCheckIsAboveThreshold()); // token = 3

    inOrder.verify(mockStream2, times(2)).flush();
    inOrder.verify(mockStream1).request(345);
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =

    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =

    inOrder.verifyNoMoreInteractions();
    inOrder.verify(retriableStreamRecorder).newSubstream(1);
    verify(mockStream2).start(sublistenerCaptor2.capture());
  private static final int MAX_OUTBOUND_MESSAGE_SIZE = 5678;
  public void throttledStream_FailWithRetriableStatusCode_WithNonRetriablePushback() {
        ArgumentCaptor.forClass(ClientStreamListener.class);
    inOrder.verify(retriableStreamRecorder).postCommit();
    InsightBuilder insight = new InsightBuilder();
    inOrder.verify(mockStream3).isReady();
 *
        mockStream1, mockStream2, mockStream3,

    inOrder.verify(mockStream2).setMessageCompression(false);


    retriableStream.start(masterListener);
    verify(retriableStreamRecorder, never()).postCommit();
                }));

    verify(mockStream1).start(sublistenerCaptor1.capture());
    verify(mockStream1).start(sublistenerCaptor1.capture());
    }
    assertEquals(1, fakeClock.numPendingTasks());

  @Test
        Status.fromCode(RETRIABLE_STATUS_CODE_1), PROCESSED, new Metadata());
    assertEquals(CANCELLED_BECAUSE_COMMITTED, statusCaptor.getValue().getDescription());
    inOrder.verify(mockStream4).setFullStreamDecompression(false);
  @Test(timeout = 15000)
    inOrder.verify(mockStream2).start(sublistenerCaptor2.capture());
    inOrder.verify(mockStream1).isReady();
    assertEquals(CANCELLED_BECAUSE_COMMITTED, statusCaptor.getValue().getDescription());
    inOrder.verify(mockStream1).isReady();
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
    inOrder.verifyNoMoreInteractions();
        retriableStreamRecorder, masterListener);
          tracerFactory.newClientStreamTracer(STREAM_INFO, metadata);
    inOrder.verify(mockStream2).start(sublistenerCaptor2.capture());
    inOrder.verify(mockStream1).start(sublistenerCaptor1.capture());
    retriableStream.start(masterListener);
    assertEquals(1, fakeClock.numPendingTasks());

            delegatesTo(
    hedgingStream.setDecompressorRegistry(DECOMPRESSOR_REGISTRY);
    verify(retriableStreamRecorder).postCommit();
    }, "Thread-transport1");

    inOrder.verifyNoMoreInteractions();
    inOrder.verify(mockStream3).setFullStreamDecompression(false);
    inOrder.verify(mockStream6).start(sublistenerCaptor6.capture());
                    }
    throttle.onSuccess();
        Status.fromCode(RETRIABLE_STATUS_CODE_1), PROCESSED, new Metadata());
    ClientStream mockStream1 = mock(ClientStream.class);
    inOrder.verifyNoMoreInteractions();
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor2 =

    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
  @Test

    Metadata headers = new Metadata();
    retriableStream.setAuthority(AUTHORITY);
    transport1Activity.join();

    ArgumentCaptor<ClientStreamListener> sublistenerCaptor2 =

    inOrder.verify(mockStream1).setDecompressorRegistry(DECOMPRESSOR_REGISTRY);
    }

    sublistenerCaptor5.getValue().closed(

    ClientStream mockStream1 = mock(ClientStream.class);
                  public void request(int numMessages) {
    inOrder.verify(retriableStreamRecorder).newSubstream(0);
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor2 =
    // retry1

    hedgingStream.start(masterListener);

    inOrder.verify(mockStream2).writeMessage(any(InputStream.class)); // msg "substream1 request 3"
    inOrder.verify(mockStream1).start(sublistenerCaptor1.capture());
        any(Status.class), any(RpcProgress.class), any(Metadata.class));
    // drop and verify no retry

    InOrder inOrder = inOrder(
    Throttle throttle = new Throttle(4f, 0.8f);
    assertFalse(throttle.onQualifiedFailureThenCheckIsAboveThreshold()); // count = 2
    headers.put(RetriableStream.GRPC_RETRY_PUSHBACK_MS, "-1");

    ClientStream newSubstream(int previousAttempts);
  private static final long INITIAL_BACKOFF_IN_SECONDS = 100;
    inOrder.verify(mockStream1).setMessageCompression(true);

    assertEquals(0, fakeClock.numPendingTasks());

    verify(mockStream1).start(sublistenerCaptor1.capture());

    inOrder.verifyNoMoreInteractions();
    ClientStreamTracer bufferSizeTracer2 = bufferSizeTracer;
  public void hedging_transparentRetryNotAllowed() {
  @Test
          .setFullMethodName(MethodDescriptor.generateFullMethodName("service_foo", "method_bar"))
 *

    assertTrue(throttle.isAboveThreshold());
    verify(masterListener).closed(same(Status.CANCELLED), same(PROCESSED), any(Metadata.class));

    assertEquals(CHANNEL_BUFFER_LIMIT - 200, channelBufferUsed.addAndGet(0));
    // retry
    pushbackInMillis = 4567 * 1000;
    // msg "substream1 request 1"
    inOrder.verify(mockStream1).writeMessage(any(InputStream.class)); // msg "substream1 request 3"
    inOrder.verify(mockStream1).writeMessage(any(InputStream.class));
    inOrder.verify(mockStream2).setMaxInboundMessageSize(MAX_INBOUND_MESSAGE_SIZE);
    inOrder.verify(retriableStreamRecorder).postCommit();
    assertThat(statusCaptor.getValue().getCode()).isEqualTo(Code.CANCELLED);
    // no more transparent retry
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor3 =
    ClientStream mockStream2 = mock(ClientStream.class);
    listener.headersRead(new Metadata());
    inOrder.verify(mockStream2).isReady();
        Status.fromCode(RETRIABLE_STATUS_CODE_1), PROCESSED, new Metadata());
    assertEquals(0, fakeClock.numPendingTasks());
    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);
    assertThat(statusCaptor.getValue().getDescription())

    // all but one of the hedges get cancelled
    assertEquals(1, fakeClock.numPendingTasks());
    inOrder.verifyNoMoreInteractions();
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
    sublistenerCaptor2.getValue()
        Status.fromCode(RETRIABLE_STATUS_CODE_1), PROCESSED, new Metadata());
    InOrder inOrder = inOrder(
    assertEquals(1, fakeClock.numPendingTasks());
    inOrder.verify(mockStream1).writeMessage(any(InputStream.class));
            ArgumentCaptor.forClass(ClientStreamListener.class);
    // mimic some other call in the channel triggers a success
    verify(mockStream1).start(sublistenerCaptor.capture());
    retriableStream.cancel(Status.CANCELLED);
    doReturn(mockStream2).when(retriableStreamRecorder).newSubstream(1);
    fakeClock.forwardTime(HEDGING_DELAY_IN_SECONDS, TimeUnit.SECONDS);
  public void retry_headersRead_cancel() {
    // retry4
        transport2Lock.lock();
  public void unretriableClosed_cancel() {
    retriableStream.start(masterListener);
                  public void request(int numMessages) {
    // msg "substream2 request 2"
import static org.mockito.ArgumentMatchers.same;
  public void hedging_everythingDrained_oneHedgeReceivesNonFatal_oneHedgeReceivesFatalStatus() {
    // retry
    assertEquals(1, fakeClock.numPendingTasks());
          transport1Lock.unlock();

    ClientStream mockStream3 = mock(ClientStream.class);
        .closed(Status.fromCode(NON_RETRIABLE_STATUS_CODE), REFUSED, new Metadata());
        Status.fromCode(RETRIABLE_STATUS_CODE_1), PROCESSED, new Metadata());
import static org.mockito.Mockito.when;
  @Test
    @Override
    inOrder.verify(masterListener).closed(fatal, PROCESSED, metadata);
    inOrder.verify(mockStream3).writeMessage(any(InputStream.class));
    retriableStream.request(1);

    ClientStreamListener listener1 = sublistenerCaptor1.getValue();
    doReturn(mockStream2).when(retriableStreamRecorder).newSubstream(1);

  @Test
public class RetriableStreamTest {
    // drained
    assertEquals(0, fakeClock.numPendingTasks());
    retriableStream.start(masterListener);
    assertEquals(1, fakeClock.numPendingTasks());
    inOrder.verify(mockStream1).flush(); // Memory leak workaround

    Throttle throttle = new Throttle(4f, 0.8f);
    inOrder.verify(mockStream4).setMaxOutboundMessageSize(MAX_OUTBOUND_MESSAGE_SIZE);

    assertFalse(throttle.onQualifiedFailureThenCheckIsAboveThreshold()); // token = 1
    sublistenerCaptor6.getValue().closed(
        ArgumentCaptor.forClass(ClientStreamListener.class);
    sublistenerCaptor1.getValue().closed(
    retriableStream.start(masterListener);
    transport2Activity.join();
    sublistenerCaptor.getValue().closed(
  }
    inOrder.verify(mockStream1).cancel(statusCaptor.capture());
  private final class RecordedRetriableStream extends RetriableStream<String> {
        ArgumentCaptor.forClass(ClientStreamListener.class);
    // closed

    inOrder.verify(mockStream1).isReady();

    assertEquals(1, fakeClock.numPendingTasks());
    ClientStream mockStream3 = mock(ClientStream.class);
    InOrder inOrder = inOrder(retriableStreamRecorder);
    InOrder inOrder = inOrder(retriableStreamRecorder);

    retriableStream.flush();
                  }
    int pushbackInMillis = 123;
    inOrder.verify(mockStream3).start(sublistenerCaptor3.capture());


    bufferSizeTracer.outboundWireSize(PER_RPC_BUFFER_LIMIT);
    // hedge2 starts
    // start
  @Test

    // headersRead
    fakeClock.forwardTime(1L, TimeUnit.MILLISECONDS);
  // streams, including the ones that is on transport1. This causes transport2 thread lock held
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor5 =
    retriableStream.start(masterListener);
    sublistenerCaptor2.getValue().headersRead(headers);
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor =

import java.util.List;
        .closed(Status.fromCode(NON_FATAL_STATUS_CODE_1), PROCESSED, new Metadata());

    assertEquals(1, Iterables.size(iterable));
    retriableStream.start(masterListener);

    fakeClock.forwardTime(calculateBackoffWithRetries(1) - 1L, TimeUnit.SECONDS);
        ArgumentCaptor.forClass(ClientStreamListener.class);
    // start
        }
    ClientStream mockStream5 = mock(ClientStream.class);
            ArgumentCaptor.forClass(ClientStreamListener.class);
    sublistenerCaptor.getValue().closed(
  public void throttle() {

    // send more requests during backoff
    inOrder.verify(mockStream1).isReady();
                  @Override
    retriableStream.cancel(Status.CANCELLED);
                    }
        return iterator.next();
    hedgingStream.setCompressor(COMPRESSOR);
    verify(mockStream4).start(sublistenerCaptor4.capture());
import org.mockito.InOrder;
import org.junit.After;
    ClientStream mockStream1 = mock(ClientStream.class);
    sublistenerCaptor2.getValue().closed(
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
    inOrder.verify(mockStream4).request(456);
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
    ClientStream mockStream5 = mock(ClientStream.class);
      }
    verify(retriableStreamRecorder, never()).postCommit();
      }).when(mockStream3).appendTimeoutInsight(any(InsightBuilder.class));
      bufferSizeTracer =

      } else {
    // hedge1 receives a pushback for HEDGING_DELAY_IN_SECONDS + 1 second

    inOrder.verifyNoMoreInteractions();
    ClientStream mockStream = mock(ClientStream.class);
    InOrder inOrder = inOrder(
    ClientStream mockStream1 = mock(ClientStream.class);

    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
        Status.fromCode(RETRIABLE_STATUS_CODE_1), PROCESSED, new Metadata());
    fakeClock.forwardTime(calculateBackoffWithRetries(2) - 1L, TimeUnit.SECONDS);
    ClientStream mockStream2 = mock(ClientStream.class);
    // stream settings before start
    inOrder.verify(mockStream2).start(sublistenerCaptor2.capture());
        retriableStreamRecorder,
        Status.fromCode(NON_FATAL_STATUS_CODE_1), PROCESSED, new Metadata());
    inOrder.verify(mockStream1).flush(); // Memory leak workaround
        ArgumentCaptor.forClass(ClientStreamListener.class);
    inOrder.verify(mockStream4).isReady();
import java.util.concurrent.atomic.AtomicReference;
    inOrder.verify(mockStream4).cancel(statusCaptor.capture());

    inOrder.verify(masterListener).onReady();

    verify(mockStream2).start(sublistenerCaptor2.capture());

    inOrder.verify(mockStream1).request(3);

import com.google.common.util.concurrent.MoreExecutors;
  private static final Code FATAL_STATUS_CODE = Code.INTERNAL;
    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);
    inOrder.verify(mockStream1).flush(); // Memory leak workaround
        ArgumentCaptor.forClass(ClientStreamListener.class);
    inOrder.verifyNoMoreInteractions();
    assertFalse(throttle.isAboveThreshold());
                  }
    doReturn(mockStream2).when(retriableStreamRecorder).newSubstream(1);
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
  }
    inOrder.verifyNoMoreInteractions();
    inOrder.verify(mockStream1).isReady();
    ClientStream mockStream4 = mock(ClientStream.class);
    inOrder.verify(mockStream2).setCompressor(COMPRESSOR);
    inOrder.verifyNoMoreInteractions();
  }

    assertTrue(throttle.isAboveThreshold());
        ArgumentCaptor.forClass(ClientStreamListener.class);
    inOrder.verify(retriableStreamRecorder, never()).postCommit();
  private static final ClientStreamTracer.StreamInfo STREAM_INFO =
    hedgingStream.start(masterListener);
            delegatesTo(

    sublistenerCaptor1.getValue().closed(
          transport2Lock.unlock();
    bufferSizeTracer2.outboundWireSize(PER_RPC_BUFFER_LIMIT - 1);
    when(retriableStreamRecorder.newSubstream(anyInt()))
    ClientStream mockStream3 = mock(ClientStream.class);

    ArgumentCaptor<ClientStreamListener> sublistenerCaptor5 =
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);

    inOrder.verify(mockStream1).setCompressor(COMPRESSOR);
    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);
    assertEquals(1, fakeClock.numPendingTasks());
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor =
        ArgumentCaptor.forClass(ClientStreamListener.class);
    verify(mockStream1).cancel(statusCaptor.capture());
  private ClientStreamTracer bufferSizeTracer;
        mock(

    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
    headers = new Metadata();
    sublistenerCaptor2.getValue().closed(status, PROCESSED, metadata);
    inOrder.verify(retriableStreamRecorder).postCommit();
    inOrder.verify(mockStream2).writeMessage(any(InputStream.class));
    FakeClock drainer = new FakeClock();
  }

    inOrder.verify(mockStream3).start(sublistenerCaptor3.capture());
        mock(

    ArgumentCaptor<ClientStreamListener> sublistenerCaptor =
    sublistenerCaptor1.getValue().closed(
  private final MethodDescriptor<String, String> method =

    ClientStreamListener listener = sublistenerCaptor1.getValue();
    inOrder.verify(mockStream1).setMaxInboundMessageSize(MAX_INBOUND_MESSAGE_SIZE);

    verify(retriableStreamRecorder).postCommit();
    // bufferLimitExceeded
    sublistenerCaptor1.getValue().closed(
    inOrder.verify(mockStream5).start(sublistenerCaptor5.capture());

import static org.mockito.Mockito.inOrder;
        Status.fromCode(NON_RETRIABLE_STATUS_CODE), PROCESSED, new Metadata());
    ClientStream mockStream1 = mock(ClientStream.class);

    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =

    inOrder.verify(mockStream2).request(456);
    ClientStream mockStream4 = mock(ClientStream.class);
    hedgingStream.appendTimeoutInsight(insight);
    inOrder.verify(retriableStreamRecorder).postCommit();
    fakeClock.forwardTime(calculateBackoffWithRetries(0), TimeUnit.SECONDS);
    bufferSizeTracer.outboundWireSize(PER_RPC_BUFFER_LIMIT - 1);
    sublistenerCaptor1.getValue().closed(status, PROCESSED, metadata);
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor3 =
    inOrder.verify(mockStream2, never()).writeMessage(any(InputStream.class));
                    return true;
    fakeClock.forwardTime(HEDGING_DELAY_IN_SECONDS, TimeUnit.SECONDS);

    assertEquals(1, fakeClock.numPendingTasks());
        Status.fromCode(NON_FATAL_STATUS_CODE_1), PROCESSED, headers);
    ClientStream mockStream1 = mock(ClientStream.class);

    inOrder.verify(mockStream1).setFullStreamDecompression(false);
    assertEquals(1, fakeClock.numPendingTasks());
    inOrder.verify(mockStream6).isReady();
    fakeClock.forwardTime(calculateBackoffWithRetries(0), TimeUnit.SECONDS);
    listener1.closed(



        return null;
    inOrder.verify(mockStream4).writeMessage(any(InputStream.class));
        transport1Lock.lock();
  static {
    inOrder.verify(mockStream3).isReady();

  @Test

    inOrder.verify(mockStream2).start(sublistenerCaptor2.capture());
    verify(retriableStreamRecorder).postCommit();
    Metadata metadata = new Metadata();
    // send more messages during backoff
    inOrder.verify(retriableStreamRecorder).postCommit();
    bufferSizeTracer2.outboundWireSize(2);
        mockStream1, mockStream2, mockStream3, mockStream4);
          public ClientStream answer(InvocationOnMock invocation) throws Throwable {
    verify(mockStream).start(sublistenerCaptor.capture());
        ArgumentCaptor.forClass(ClientStreamListener.class);

    verify(retriableStreamRecorder, never()).postCommit();
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    verify(retriableStreamRecorder).postCommit();
    verify(mockStream2).start(sublistenerCaptor2.capture());
    InOrder inOrder = inOrder(
    assertThat(statusCaptor.getValue().getDescription())
    doReturn(mockStream2).when(retriableStreamRecorder).newSubstream(1);
    doReturn(true).when(mockStream1).isReady();
    assertEquals(0, fakeClock.numPendingTasks());
import static org.mockito.Mockito.doAnswer;
        mockStream1, mockStream2, mockStream3, mockStream4);
  private final RetriableStreamRecorder retriableStreamRecorder =
    verify(masterListener).messagesAvailable(messageProducer);
    inOrder.verifyNoMoreInteractions();
    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);
    assertEquals(Status.CANCELLED.getCode(), statusCaptor.getValue().getCode());
        Status.fromCode(RETRIABLE_STATUS_CODE_1), PROCESSED, new Metadata());
  public void hedging_transparentRetry() {
        .thenReturn(mockStream1, mockStream2, mockStream3);
        ArgumentCaptor.forClass(ClientStreamListener.class);
        Status.fromCode(RETRIABLE_STATUS_CODE_1), PROCESSED, new Metadata());
    ClientStream mockStream1 = mock(ClientStream.class);
    assertEquals(CANCELLED_BECAUSE_COMMITTED, statusCaptor.getValue().getDescription());
    inOrder.verify(mockStream3).setDecompressorRegistry(DECOMPRESSOR_REGISTRY);

                        Status.fromCode(RETRIABLE_STATUS_CODE_1), PROCESSED, new Metadata());
    inOrder.verify(mockStream2).writeMessage(any(InputStream.class)); // msg "substream1 request 2"
    verify(retriableStreamRecorder).postCommit();

    inOrder.verifyNoMoreInteractions();
    throttle.onSuccess(); // token = 0.8
    Throttle throttle = new Throttle(4f, 0.8f);
    sublistenerCaptor2.getValue().headersRead(new Metadata());
  private interface RetriableStreamRecorder {
    assertEquals(1, fakeClock.numPendingTasks());
    hedgingStream.sendMessage("msg1 after hedge3 starts");
    assertEquals(1, fakeClock.numPendingTasks());
  }
  }
    inOrder.verify(mockStream1).request(456);
    inOrder.verify(mockStream1).start(sublistenerCaptor1.capture());
    hedgingStream.start(masterListener);

    RetriableStream<String> retriableStream = newThrottledRetriableStream(throttle);
    // send more messages during backoff
    inOrder.verify(mockStream3).writeMessage(any(InputStream.class));
    inOrder.verify(mockStream1).writeMessage(any(InputStream.class));
    assertFalse(throttle.isAboveThreshold());
      if (iterator.hasNext()) {
    ClientStream mockStream2 = mock(ClientStream.class);
    inOrder.verify(mockStream3).writeMessage(any(InputStream.class));
    // retry
    verifyNoMoreInteractions(mockStream2);
    doReturn(mockStream2).when(retriableStreamRecorder).newSubstream(0);
    sublistenerCaptor2.getValue().closed(Status.CANCELLED, PROCESSED, new Metadata());
        ArgumentCaptor.forClass(ClientStreamListener.class);
    inOrder.verify(mockStream3).start(sublistenerCaptor3.capture());
    inOrder.verify(mockStream3).cancel(statusCaptor.capture());
  public void addPrevRetryAttemptsToRespHeaders() {
    //  channel bufferLimitExceeded
    // send one more message
  public void tearDown() {
    assertEquals(1, fakeClock.numPendingTasks());
    for (int i = 0; i < 999; i++) {
        ArgumentCaptor.forClass(ClientStreamListener.class);
    verify(mockStream1).start(sublistenerCaptor1.capture());
    ClientStream mockStream7 = mock(ClientStream.class);
    retriableStream.sendMessage("msg1 after retry1");
    verify(retriableStreamRecorder, never()).postCommit();
    InOrder inOrder = inOrder(
        .thenAnswer(new Answer<ClientStream>() {
        ScheduledExecutorService scheduledExecutorService,
        ArgumentCaptor.forClass(ClientStreamListener.class);
  private static final int MAX_INBOUND_MESSAGE_SIZE = 1234;
        .closed(Status.fromCode(NON_RETRIABLE_STATUS_CODE), REFUSED, new Metadata());
  }
    InOrder inOrder = inOrder(
                  @Override

        mock(
  public void retry_unretriableClosed_cancel() {
    sublistenerCaptor1.getValue().closed(
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
    inOrder.verify(mockStream2).flush(); // Memory leak workaround
import static io.grpc.internal.RetriableStream.GRPC_PREVIOUS_RPC_ATTEMPTS;
    Status status = Status.fromCode(NON_RETRIABLE_STATUS_CODE);
    sublistenerCaptor.getValue().closed(
        ArgumentCaptor.forClass(ClientStreamListener.class);
    // retry1
    fakeClock.forwardTime(HEDGING_DELAY_IN_SECONDS - 1, TimeUnit.SECONDS);
import io.grpc.Status.Code;
    retriableStream.start(masterListener);

    // retry
    inOrder.verify(mockStream2).isReady();
    inOrder.verify(mockStream4).isReady();
    inOrder.verify(retriableStreamRecorder).newSubstream(0);
import static io.grpc.internal.ClientStreamListener.RpcProgress.PROCESSED;



    sublistenerCaptor1.getValue()

    sublistenerCaptor1.get().closed(
      }
    assertEquals(CHANNEL_BUFFER_LIMIT - 200, channelBufferUsed.addAndGet(0));
    assertTrue(throttle.isAboveThreshold()); // count = 2.6
    inOrder.verify(mockStream3).flush(); // Memory leak workaround
        .isEqualTo("Stream thrown away because RetriableStream committed");

    ClientStream mockStream3 = mock(ClientStream.class);
    CountDownLatch latch = new CountDownLatch(1);
    assertEquals(1, fakeClock.numPendingTasks());
    // bufferLimitExceeded
    doReturn(mockStream3).when(retriableStreamRecorder).newSubstream(2);
  private static final Code RETRIABLE_STATUS_CODE_1 = Code.UNAVAILABLE;
    doReturn(mockStream1).when(retriableStreamRecorder).newSubstream(0);
    inOrder.verify(mockStream3).start(sublistenerCaptor3.capture());
                    }
    sublistenerCaptor1.getValue().closed(
    ClientStream mockStream1 = mock(ClientStream.class);
  public void messageAvailable() {
    ClientStream mockStream2 = mock(ClientStream.class);
    hedgingStream.sendMessage("msg2");
    ClientStream mockStream1 = mock(ClientStream.class);
    retriableStream.start(masterListener);
    retriableStream.start(masterListener);
  }
    inOrder.verify(mockStream2).setAuthority(AUTHORITY);
  public void notAdd0PrevRetryAttemptsToRespHeaders() {
    when(retriableStreamRecorder.newSubstream(anyInt())).thenReturn(

    fakeClock.forwardTime(1L, TimeUnit.SECONDS);
 */
    headers.put(RetriableStream.GRPC_RETRY_PUSHBACK_MS, "");

    inOrder.verify(mockStream6).start(sublistenerCaptor6.capture());
                  }


    // no more transparent retry
        ArgumentCaptor.forClass(ClientStreamListener.class);
    fakeClock.forwardTime(calculateBackoffWithRetries(0), TimeUnit.SECONDS);
        retriableStreamRecorder, masterListener);
            delegatesTo(
    inOrder.verify(mockStream3).isReady();
            delegatesTo(
    @Override
  public void throttledStream_FailWithRetriableStatusCode_WithRetriablePushback() {
    verify(mockStream1).start(sublistenerCaptor1.get());
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor2 =

        ArgumentCaptor.forClass(ClientStreamListener.class);
    ClientStream mockStream7 = mock(ClientStream.class);


    assertTrue(throttle.onQualifiedFailureThenCheckIsAboveThreshold()); // count = 3
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor2 =
                  @Override
    ClientStream mockStream1 = mock(ClientStream.class);
    }
    assertNotSame(originalHeaders, headers);
          @Override
  public void retry_cancel_closed() {
    sublistenerCaptor1.getValue()
    ClientStream mockStream = mock(ClientStream.class);

    hedgingStream.start(masterListener);
        .thenReturn(mockStream1)
    // retry2
        Status.fromCode(RETRIABLE_STATUS_CODE_1), PROCESSED, new Metadata());
    ClientStream mockStream1 = mock(ClientStream.class);
  }


      ClientStreamTracer.StreamInfo.newBuilder().build();
          }
    sublistenerCaptor3.getValue().closed(Status.CANCELLED, PROCESSED, metadata);
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
  }
    ClientStream mockStream2 = mock(ClientStream.class);
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =
    inOrder.verifyNoMoreInteractions();

    assertEquals(1, fakeClock.numPendingTasks());
  /**
    verify(mockStream1).start(sublistenerCaptor1.capture());
    void postCommit();
    Status prestart() {
                    retriableStream.cancel(
    assertEquals(0, fakeClock.numPendingTasks());
    verify(mockStream1).start(sublistenerCaptor1.capture());
    for (int i = 0; i < 4; i++) {

    retriableStream.request(345);
    assertEquals(CANCELLED_BECAUSE_COMMITTED, statusCaptor.getValue().getDescription());
  private static final long PER_RPC_BUFFER_LIMIT = 1000;
    verify(masterListener, times(1)).closed(any(), any(), any());
    inOrder.verify(mockStream2).request(1);
    inOrder.verify(masterListener).closed(
import io.grpc.internal.ClientStreamListener.RpcProgress;
    inOrder.verify(mockStream3).start(sublistenerCaptor3.capture());
    // no more transparent retry
    sublistenerCaptor3.getValue().closed(
      doReturn(mockStream).when(retriableStreamRecorder).newSubstream(0);
        "[closed=[UNAVAILABLE], "
    inOrder.verify(mockStream2).writeMessage(any(InputStream.class));

    headers.put(RetriableStream.GRPC_RETRY_PUSHBACK_MS, "" + pushbackInMillis);
  public void cancelWhileRetryStart() {

    fakeClock.forwardTime(pushbackInMillis - 1, TimeUnit.MILLISECONDS);
    ClientStream mockStream2 = mock(ClientStream.class);
  private final ClientStreamListener masterListener = mock(ClientStreamListener.class);
          MAX_ATTEMPTS,
    verify(retriableStreamRecorder).postCommit();
    RetriableStream<String> hedgingStream = newThrottledHedgingStream(throttle);

    MessageProducer messageProducer = mock(MessageProducer.class);

    assertEquals(1, drainer.numPendingTasks());
    ClientStream mockStream4 = mock(ClientStream.class);
    inOrder.verify(retriableStreamRecorder).postCommit();
  private static final class FakeMessageProducer implements MessageProducer {
    // start
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor1 =

    hedgingStream.start(masterListener);

    InOrder inOrder = inOrder(
    // mimic some other calls in the channel trigger throttle countdowns
    }).when(mockStream2).cancel(any(Status.class));
    sublistenerCaptor2.getValue()
    verify(mockStream1).start(sublistenerCaptor1.capture());
    // pushback no retry

    assertEquals(1, fakeClock.numPendingTasks());
    sublistenerCaptor1.getValue().closed(
    // retry
    Metadata headers = new Metadata();
    ClientStream mockStream2 = mock(ClientStream.class);
    assertEquals(CANCELLED_BECAUSE_COMMITTED, statusCaptor.getValue().getDescription());
    inOrder.verify(retriableStreamRecorder).newSubstream(0);
    doReturn(mockStream2).when(retriableStreamRecorder).newSubstream(1);
            ClientStream.class,
    ClientStream mockStream1 = mock(ClientStream.class);
    final AtomicReference<ClientStreamListener> sublistenerCaptor1 =

    fakeClock.forwardTime(HEDGING_DELAY_IN_SECONDS, TimeUnit.SECONDS);
  public void isReady_whileDraining() {
    InOrder inOrder = inOrder(retriableStreamRecorder);
    inOrder.verifyNoMoreInteractions();

  public void throttledStream_FailWithNonRetriableStatusCode_WithRetriablePushback() {
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor2 =

    assertEquals(0, fakeClock.numPendingTasks());
  private static final DecompressorRegistry DECOMPRESSOR_REGISTRY =

    inOrder.verify(mockStream4).setMaxInboundMessageSize(MAX_INBOUND_MESSAGE_SIZE);

import static org.mockito.Mockito.verifyNoMoreInteractions;
    verify(masterListener).closed(
    sublistenerCaptor1.getValue().closed(
    inOrder.verify(mockStream1).setAuthority(AUTHORITY);
    verify(mockStream1).start(sublistenerCaptor1.capture());
          TimeUnit.SECONDS.toNanos(INITIAL_BACKOFF_IN_SECONDS),
    sublistenerCaptor1.getValue().headersRead(new Metadata());
    assertEquals(0, fakeClock.numPendingTasks());
    assertEquals(1, fakeClock.numPendingTasks());
    ArgumentCaptor<ClientStreamListener> sublistenerCaptor4 =

    inOrder.verify(mockStream4).start(sublistenerCaptor4.capture());
