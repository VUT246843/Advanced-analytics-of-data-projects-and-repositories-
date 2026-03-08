    static String getContent(InputStream message) {
    frameHandler().windowUpdate(0, initialOutboundWindowSize);
    // Increase initial window size
    assertEquals(1, callback.invocationCount);
  @Test
    final LinkedBlockingQueue<Result> nextResults = new LinkedBlockingQueue<>();
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
    public FakeSocketFactory(Socket socket) {

        NO_PROXY,
    // Stream 2 receives a message

    logger.setLevel(Level.ALL);
    assertEquals(75535, settings.getValue().get(7));
import org.junit.Rule;
  public void receiveDataWithoutHeaderAndTrailer() throws Exception {

    ClientStream stream =
  }
    String data = log.getMessage();
    initTransport();
    }
    shutdownAndVerify();
            clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);


    initTransport();
import okio.BufferedSource;
    ClientStream stream1 =
import static org.mockito.Mockito.mock;
    stream.flush();
  public void outboundFlowControl_smallWindowSize() throws Exception {
    assertEquals(1, activeStreamCount());
import java.util.Queue;
    frameHandler().windowUpdate(3, 20);
    verify(transportListener).transportShutdown(isA(Status.class),
import okio.Buffer;
    verify(frameWriter, timeout(TIME_OUT_MS))

    ClientStream stream2 =
  @Test
    ClientStream stream =
    clientTransport.proxySocketTimeout = 10;
    frameHandler().headers(false, false, 3, 0, grpcResponseHeaders(), HeadersMode.HTTP_20_HEADERS);

    assertEquals(Status.UNAVAILABLE.getCode(), listener3.status.getCode());
    verify(frameWriter, timeout(TIME_OUT_MS))
import org.junit.After;
      public void publish(LogRecord record) {
    enum Result {



    TransportStats stats = getTransportStats(clientTransport);
    shutdownAndVerify();
  @Test
      @Override
    verify(frameWriter, timeout(TIME_OUT_MS))
import io.grpc.InternalStatus;
    frameHandler().windowUpdate(0, 10);
   */
    assertEquals(12, input.available());

      BufferedReader br = new BufferedReader(new InputStreamReader(message, UTF_8));

    frameReader.assertClosed();
    assertThat(log.getLevel()).isEqualTo(Level.FINE);
    stream.start(listener);
    verify(transportListener, timeout(TIME_OUT_MS)).transportTerminated();
import io.grpc.InternalChannelz.TransportStats;
    MockStreamListener listener = new MockStreamListener();
import java.util.concurrent.CountDownLatch;
    }
    public void setEnableSessionCreation(boolean flag) {

    }
      THROW_ERROR
      return new String[0];
    String s = clientTransport.toString();

      verify(frameWriter, timeout(TIME_OUT_MS)).close();
        true, true, 3, 0, grpcResponseHeaders(), HeadersMode.HTTP_20_HEADERS);
        eq(SimpleDisconnectError.SUBCHANNEL_SHUTDOWN));
   * Outbound flow control where the initial window size is reduced before a stream is started.
    shutdownAndVerify();
    verify(frameWriter, timeout(TIME_OUT_MS))
    verify(frameWriter, timeout(TIME_OUT_MS)).rstStream(eq(5), eq(ErrorCode.CANCEL));
        Thread.currentThread().interrupt();

            clientTransport.newStream(method, new Metadata(),
    verify(transportListener, timeout(TIME_OUT_MS)).transportShutdown(isA(Status.class),
    frameHandler().data(false, 3, buffer, messageFrameLength, messageFrameLength);
import java.net.InetAddress;
    ClientStream stream =
    public void close() throws IOException {
    stream.writeMessage(input);
                              boolean waitingForConnected, String userAgent,
    assertEquals(1, activeStreamCount());
        }
      return Integer.MAX_VALUE;
    log = logs.remove(0);
    // Get more credit so the rest of the data should be sent out.
    MockStreamListener listener = new MockStreamListener();
    }
            false);
    verify(frameWriter, timeout(TIME_OUT_MS)).settings(settings.capture());

    stream3.start(listener3);
        case THROW_EXCEPTION:
    frameHandler().settings(false, new Settings());
    buffer.write(message);
  private void setInitialWindowSize(int size) throws Exception {
import static org.mockito.ArgumentMatchers.anyBoolean;
    MockStreamListener listener = new MockStreamListener();
      switch (result) {
        .start(streamListener);

    int invocationCount;
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
    MockStreamListener() {
    frameHandler().headers(
 * Licensed under the Apache License, Version 2.0 (the "License");
    int messageLength = INITIAL_WINDOW_SIZE / 2 + 1;
    InputStream input = new ByteArrayInputStream(message.getBytes(UTF_8));
    }
        NO_PROXY,
  }
        new Header(":status", "200"),
    shutdownAndVerify();
    ClientStream stream1 =
          return false;
    ArgumentCaptor<Settings> settings = ArgumentCaptor.forClass(Settings.class);
    stream.cancel(Status.CANCELLED);

    assertEquals(Status.CANCELLED.getCode(), listener2.status.getCode());
    verify(frameWriter, timeout(TIME_OUT_MS)).rstStream(eq(3), eq(ErrorCode.CANCEL));
      return false;
    MockStreamListener listener = new MockStreamListener();
    listener.waitUntilStreamClosed();

    stream.request(1);
  }
      while ((inputStream = producer.next()) != null) {
    List<Header> expectedHeaders = Arrays.asList(HTTP_SCHEME_HEADER, METHOD_HEADER,
    stream.cancel(Status.CANCELLED);
    for (int i = 0; i < numMessages; i++) {
    verify(frameWriter, timeout(TIME_OUT_MS))
      public void run() {
  @Test

      .scheduledExecutorService(new FakeClock().getScheduledExecutorService()) // Executor unused

    assertTrue(listener.isOnReadyCalled());
  }
    shutdownAndVerify();
    ClientStream stream2 =
        createMessageFrame(new String(new char[1000])), 1000, 1000);
    initTransport();
    verify(frameWriter, timeout(TIME_OUT_MS))
  @Test

    assertEquals(3, activeStreamCount());

    frameHandler().windowUpdate(3, HEADER_LENGTH + messageLength);
    verify(transportListener).transportShutdown(isA(Status.class),
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
    Header userAgentHeader = new Header(GrpcUtil.USER_AGENT_KEY.name(),
        NO_PROXY,
  private ClientFrameHandler frameHandler() throws Exception {
import java.net.ServerSocket;
    // ping failed on channel shutdown
            DEFAULT_START_STREAM_ID, null, true, null,
    // The second stream should be active now, and the pending data should be sent out.
  public void goAway_streamListenerRpcProgress() throws Exception {
  }
  }
    assertEquals("CONNECT theservice:80 HTTP/1.1", reader.readLine());
        new Header(":status", "200"),

    listener3.waitUntilStreamClosed();
    }
    public FakeVariant(FrameReader frameReader, FrameWriter frameWriter) {
        "authority",
  @Test
import com.google.common.util.concurrent.MoreExecutors;
    public void windowUpdate(int streamId, long windowSizeIncrement) throws IOException {}
  private static final Status SHUTDOWN_REASON = Status.UNAVAILABLE.withDescription("for test");

    ClientStream stream2 =
    frameHandler().windowUpdate(3, initialOutboundWindowSize);

    ClientStream clientStream =

    frameHandler().data(false, 3, buffer, (int) buffer.size(),
      this.headers = headers;
    clientTransport.finishStream(pendingStream.transportState().id(), Status.OK, PROCESSED,

    verify(transportListener, timeout(TIME_OUT_MS)).transportShutdown(isA(Status.class),
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
        tooManyPingsRunnable,
    shutdownAndVerify();

    input = new ByteArrayInputStream(new byte[messageLength]);

    }
    sock.shutdownOutput();

  }
    verify(frameWriter, timeout(TIME_OUT_MS)).data(
    stream.start(listener);
        any(DisconnectError.class));
        .windowUpdate(eq(0), eq((long) 2 * messageFrameLength));
    Buffer buffer = createMessageFrame(
    }

    // now that handler is in terminal state, all future pings fail immediately
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
    verify(frameWriter, timeout(TIME_OUT_MS).atLeastOnce())
    stream1.cancel(Status.CANCELLED);
    initTransport();

    initTransport();
    SocketFactory socketFactory = new RuntimeExceptionThrowingSocketFactory(exception);
    // callback not invoked until we see acknowledgement
    public OutputStream getOutputStream() {


        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);

        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
    private RuntimeExceptionThrowingSocketFactory(RuntimeException exception) {


  private final FrameWriter frameWriter = mock(FrameWriter.class, AdditionalAnswers.delegatesTo(
    assertEquals(expected, clientTransport.getPendingStreamSize());
    shutdownAndVerify();
      this.exception = exception;
    method = method.toBuilder().setType(MethodType.SERVER_STREAMING).build();
    ClientStream stream =
    startTransport(
  private MethodDescriptor<Void, Void> method = TestMethodDescriptors.voidMethod();
    void waitUntilStreamClosed() throws InterruptedException {
    BufferedReader reader = new BufferedReader(new InputStreamReader(sock.getInputStream(), UTF_8));
    }

      frameHandler().data(false, 3, buffer, (int) buffer.size(),
  private static TransportStats getTransportStats(InternalInstrumented<SocketStats> obj)

    listener.waitUntilStreamClosed();
    public Socket createSocket(String s, int i, InetAddress inetAddress, int i1) {
        DEFAULT_START_STREAM_ID,
        HeadersMode.HTTP_20_HEADERS);
    MockStreamListener listener = new MockStreamListener();
  @Test
        case RETURN_FALSE:
        eq(false), eq(3), any(Buffer.class),
    buffer = createMessageFrame(

    @Override
    MockStreamListener listener2 = new MockStreamListener();
  private List<Header> grpcResponseHeaders() {
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
  }
        tooManyPingsRunnable,

    // New stream should be failed.

  private OkHttpClientStream getStream(int streamId) {
    clientTransport.ping(callback, MoreExecutors.directExecutor());
    frameHandler().data(false, 3, buffer, (int) buffer.size(),
    ClientStream stream =
    byte[] fakeMessage = new byte[messageLength];
import io.grpc.okhttp.internal.framed.ErrorCode;
        EAG_ATTRS,
    InOrder inOrder = inOrder(frameWriter);
    getStream(DEFAULT_START_STREAM_ID + 4).cancel(Status.CANCELLED);
        connectedFuture,
    MockStreamListener listener = new MockStreamListener();
  public void readMessages() throws Exception {
      capture.write(source, byteCount);
import static org.junit.Assert.assertTrue;
    // Now finish stream1, stream2 should be started and exhaust the id,
    assertEquals("PRI * HTTP/2.0", reader.readLine());
    ClientStream stream =
    MockStreamListener listener = new MockStreamListener();
    verify(frameWriter, timeout(TIME_OUT_MS)).rstStream(eq(3), eq(ErrorCode.CANCEL));
    assertThat(log.getLevel()).isEqualTo(Level.FINE);
    verify(transportListener, timeout(TIME_OUT_MS)).transportShutdown(statusCaptor.capture(),
    }

    assertTrue(listener.status.isOk());
    // exactly one byte below the threshold
  /**
    }
    stream.writeMessage(input);


    Buffer buffer = createMessageFrame(message);
    stream1.start(listener1);
    buffer = createMessageFrame(fakeMessage);
    Settings settings = new Settings();

    assertContainStream(3);
  /**
        new InetSocketAddress("localhost", 1234),
    ClientStream stream1 =
    final String receivedMessage = "No, you are fine.";
  public void perRpcAuthoritySpecified_hostnameVerification_ignoredForNonSslSocket()
  }
    waitForStreamPending(1);
        .data(eq(false), eq(3), any(Buffer.class), eq(22 + HEADER_LENGTH));
    assertFalse(stream.isReady());
    frameHandler().headers(false, false, 3, 0, Arrays.asList(new Header("random", "4")),
    assertNull(callback1.failureCause);
        new Header(Header.TARGET_PATH, "/" + method.getFullMethodName()),
            .setProxyAddress(new InetSocketAddress("localhost", serverSocket.getLocalPort()))
import java.io.ByteArrayInputStream;
  private void assertNewStreamFail() throws Exception {
    frameReader.throwIoExceptionForNextFrame();
        0, 0, 0, 8, 0x7, 0,
  public void testToString() throws Exception {
import io.grpc.okhttp.internal.framed.Variant;
      connectedFuture.get(TIME_OUT_MS, TimeUnit.MILLISECONDS);

    assertEquals("CONNECT theservice:80 HTTP/1.1", reader.readLine());
import java.util.concurrent.LinkedBlockingQueue;
            method, new Metadata(), CallOptions.DEFAULT, tracers);
        status.getDescription().contains("OH NO"));
  /** A FrameWriter to mock with CALL_REAL_METHODS option. */
    }
    @Override
  /**
    MockStreamListener listener = new MockStreamListener();
        any(DisconnectError.class));
    clientTransport = new OkHttpClientTransport(
          throws Exception {
    assertEquals(0, clientTransport.getPendingStreamSize());
    assertEquals(INITIAL_WINDOW_SIZE / 2, after.remoteFlowControlWindow);
    }
      return frameReader;
    Status status = statusCaptor.getValue();
        new Header(GrpcUtil.USER_AGENT_KEY.name(),
        "userAgent",
    verify(frameWriter, timeout(TIME_OUT_MS)).settings(settings.capture());
    }
   * Test logging is functioning correctly for client received Http/2 frames. Not intended to test

    return obj.getStats().get().data;
    Status status = statusCaptor.getValue();
        eq(false), eq(3), any(Buffer.class), eq(messageLength + HEADER_LENGTH));
  private OkHttpChannelBuilder channelBuilder = OkHttpChannelBuilder.forAddress("127.0.0.1", 1234)
    clientTransport = new OkHttpClientTransport(
    assertEquals(OkHttpClientTransport.toGrpcStatus(ErrorCode.CANCEL).getCode(),
  public void addDefaultUserAgent() throws Exception {
    stream.writeMessage(input);
  @Test


          messages.add(msg);
  public void invalidAuthorityPropagates() {
    @Override
    stream2 = getStream(startId + 2);
  public void nextFrameThrowIoException() throws Exception {
    ManagedClientTransport.Listener listener = mock(ManagedClientTransport.Listener.class);
    // Transport should be in STOPPING state.
import static org.junit.Assert.assertFalse;
    int initialOutboundWindowSize = 65535;
  }
    assertEquals(0, clientTransport.getPendingStreamSize());
    stream.cancel(Status.UNKNOWN);
        eq(new GoAwayDisconnectError(GrpcUtil.Http2Error.INTERNAL_ERROR)));
    verify(transportListener).transportShutdown(isA(Status.class),
    stream1.cancel(Status.CANCELLED);
    @Override
    assertContainStream(DEFAULT_START_STREAM_ID);
    frameHandler().data(false, 3, buffer, (int) buffer.size(),
  @Test
    ClientStream stream =
        "userAgent",
    InetSocketAddress targetAddress = InetSocketAddress.createUnresolved("theservice", 80);
    assertEquals(10101, callback1.roundTripTime);
  @Test
import java.io.PipedInputStream;
    assertEquals("invalid_authority", host);
  @Test

    listener1.waitUntilStreamClosed();
    sock.getOutputStream().flush();
  @Test
        channelBuilder.buildTransportFactory(),
    frameHandler().goAway(99, ErrorCode.CANCEL, ByteString.EMPTY);
    stream.flush();
  }
  }
        EAG_ATTRS,
        status.getDescription().contains("500"));

    stream1.start(listener1);
import static io.grpc.okhttp.Headers.CONTENT_TYPE_HEADER;
    ClientStream stream =
    listener2.waitUntilStreamClosed();
    startTransport(
      socket.close();
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
    clientTransport.ping(callback, MoreExecutors.directExecutor());

  @Test
    assertEquals(0, callback1.invocationCount);
  public void outboundFlowControl() throws Exception {
    inOrder.verify(frameWriter).ackSettings(any(Settings.class));
  private ManagedClientTransport.Listener transportListener;
    assertTrue(listener.status.getDescription().startsWith("headers not received before payload"));
    assertEquals(2, activeStreamCount());
  public void tearDown() {
    public void pushPromise(int streamId, int promisedStreamId, List<Header> requestHeaders)

    log = logs.remove(0);
    initTransport();
    InputStream input = new ByteArrayInputStream(new byte[messageLength]);
  }

    };
    listener1.waitUntilStreamClosed();
  public void nextFrameReturnFalse() throws Exception {
    public String[] getEnabledCipherSuites() {
    assertEquals(INITIAL_WINDOW_SIZE / 2, stats.remoteFlowControlWindow); // Lower bound
        status.getDescription().contains("proxy"));
    };
    InputStream input = new ByteArrayInputStream(new byte[messageLength]);


    verify(listener, timeout(TIME_OUT_MS)).transportShutdown(statusCaptor.capture(),
    shutdownAndVerify();
        HttpConnectProxiedSocketAddress.newBuilder()


    stream.start(listener);
    sock.getOutputStream().write(new byte[] {0, 0, 0, 0, 0x4, 0});
    assertEquals(1, callback2.invocationCount);
    // The first message should be sent out.
    assertEquals(0, activeStreamCount());
    PingCallbackImpl callback = new PingCallbackImpl();
    stream.start(listener);
    assertThat(log.getMessage()).startsWith(Direction.INBOUND + " DATA: streamId=" + 3);
    stream.start(listener);

    assertEquals(0, listener.messages.size());
    List<Header> expectedHeaders = Arrays.asList(HTTP_SCHEME_HEADER, METHOD_HEADER,
  }
    initTransport();
    MockStreamListener listener2 = new MockStreamListener();
    streamListener.waitUntilStreamClosed();
  private static final String ERROR_MESSAGE = "simulated error";

  @Test
        + "The transport executor pool may have run out of threads",
import io.grpc.internal.FakeClock;
  private static final Attributes EAG_ATTRS = Attributes.EMPTY;


    assertEquals(Status.Code.OK, listener.status.getCode());
    }
import io.grpc.okhttp.internal.framed.Settings;
    // We return the bytes for the stream window as we read the message.
   */
    }

 * distributed under the License is distributed on an "AS IS" BASIS,
        null);

    assertEquals(Status.INTERNAL.getCode(), listener.status.getCode());
    // part of the message can be sent.
    assertThat(log.getMessage()).startsWith(Direction.OUTBOUND + " RST_STREAM");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        (int) buffer.size());
    delayed.set(null);
    @Override
    frameHandler().headers(false, false, 3, 0, grpcResponseHeaders(), HeadersMode.HTTP_20_HEADERS);
    Handler handler = new Handler() {
    verify(transportListener, timeout(200)).transportShutdown(any(Status.class),

    public void setEnabledProtocols(String[] protocols) {
            .build(),
  public void shutdownDuringConnecting() throws Exception {
      return createSocket();
import static io.grpc.internal.ClientStreamListener.RpcProgress.MISCARRIED;
    shutdownAndVerify();

    assertNull(listener1.rpcProgress);
  }
      return value;

   */

    assertEquals(Status.INTERNAL.getCode(), listener.status.getCode());
    private Socket delegate;
    tooManyPingsRunnable = new Runnable() {
    // Now wait to receive 1000 bytes of data so we can have a better error message before
    serverSocket.close();
    assertThat(logs).hasSize(1);
    MockStreamListener listener = new MockStreamListener();
import io.grpc.Attributes;
    @Override
    }
    verify(frameWriter, timeout(TIME_OUT_MS)).rstStream(eq(3), eq(ErrorCode.CANCEL));
    stream.start(listener);
    shutdownAndVerify();
    assertTrue("Unexpected: " + s, s.contains("OkHttpClientTransport"));
            eq(false), eq(3), any(Buffer.class), eq(messageLength + HEADER_LENGTH));
    setInitialWindowSize(HEADER_LENGTH + 20);
  @After
import java.io.BufferedReader;
    sock.getOutputStream().write(new byte[] {
  private Runnable tooManyPingsRunnable = new Runnable() {
    stream.request(1);
    shutdownAndVerify();
    stream1.start(listener1);
    }
    waitForStreamPending(1);
    stream.flush();
import static com.google.common.truth.Truth.assertThat;
    assertNotNull(clientTransport.getStream(streamId));

import io.grpc.internal.ClientTransport;
    TransportStats before = getTransportStats(clientTransport);
      public void flush() {
    shutdownAndVerify();

    stream.start(listener);
  public void receiveLongEnoughDataWithoutHeaderAndTrailer() throws Exception {
    ClientStream stream =
  private final Queue<Buffer> capturedBuffer = new ArrayDeque<>();
    }
    // part of the message can be sent.
    shutdownAndVerify();
    BufferedReader reader = new BufferedReader(new InputStreamReader(sock.getInputStream(), UTF_8));
    public boolean getWantClientAuth() {
        address,
  // The gRPC header length, which includes 1 byte compression flag and 4 bytes message length.
  public void perRpcAuthoritySpecified_verificationSkippedInPlainTextConnection()
    initTransport();
        CONTENT_TYPE_HEADER);
    assertEquals("SM", reader.readLine());
        any(DisconnectError.class));
    // cancelling the streaam.
        messageFrameLength);

    assertEquals(createMessageFrame(message), sentFrame);
    assertEquals(2, activeStreamCount());
    // Stream 2 receives another message
import static org.junit.Assert.assertNull;
    stream2.start(listener2);
    listener.waitUntilStreamClosed();
          fail("Failed waiting frame reader to be closed.");
    public void setNeedClientAuth(boolean need) {
    clientTransport.onException(new IOException());
      // simulate the side effect, and captures to internal queue.
        CONTENT_TYPE_HEADER);
    ClientStream stream2 =
      return false;
    MockStreamListener listener = new MockStreamListener();
    @Override
    frameHandler().headers(false, false, 3, 0, grpcResponseHeaders(), HeadersMode.HTTP_20_HEADERS);
    public InputStream getInputStream() {
    buffer.writeInt(message.length);
    ClientStream stream =
    @Override
    initTransport();
        null);
    tooManyPingsRunnable = new Runnable() {
    setMaxConcurrentStreams(1);

    assertEquals(0, listener.messages.size());
    frameHandler().windowUpdate(3, HEADER_LENGTH + 20);
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
    // Finish the first stream
    int initialOutboundWindowSize = 100;
    stream.flush();

            .setProxyAddress(new InetSocketAddress("localhost", serverSocket.getLocalPort()))
            (hostname, session) -> false, false);
  }
        Status.UNAVAILABLE.getCode(), status.getCode());
    assertEquals(NETWORK_ISSUE_MESSAGE, listener1.status.getCause().getMessage());
    verify(frameWriter, timeout(TIME_OUT_MS))

    // reading the proper response should complete the future
    assertThat(listener.status.getCode()).isEqualTo(Code.INTERNAL);
      throw exception;
        idCaptor.capture(), eq(messageFrameLength));

    setMaxConcurrentStreams(2);
    input = new ByteArrayInputStream(new byte[messageLength]);
        .goAway(eq(0), eq(ErrorCode.PROTOCOL_ERROR), any(byte[].class));
    assertEquals(receivedMessage, listener1.messages.get(0));

    assertEquals(INITIAL_WINDOW_SIZE + 1000, after.localFlowControlWindow);
    int messageFrameLength = (int) buffer.size();


    ClientStream stream =

    shutdownAndVerify();
    assertNull(listener.headers);
        /*userAgent=*/ null,
    @Override
    frameHandler().data(false, 3, createMessageFrame(new String(new char[1000])),
  private static final ClientStreamTracer[] tracers = new ClientStreamTracer[] {
    listener.waitUntilStreamClosed();
    private final Queue<Buffer> capturedBuffer;
  public void proxy_200() throws Exception {
    initTransport();
    shutdownAndVerify();
          throw new Error(ERROR_MESSAGE);
    @Override
   */
    stream.start(listener);
    verify(frameWriter, timeout(TIME_OUT_MS)).data(
            eq(false), eq(3), any(Buffer.class),
    assertNull(listener.headers);
    assertEquals(createMessageFrame(message), sentFrame);

    }
    // Stream 2 should be closed.
  public void nextFrameThrowsError() throws Exception {
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
    initTransport();
  @Test

    assertNotNull(listener.headers);
    stream1.start(listener1);

    clientTransport.ping(callback2, MoreExecutors.directExecutor());
    } else {
      @Override
    shutdownAndVerify();

            .setProxyAddress(new InetSocketAddress("localhost", serverSocket.getLocalPort()))
    // This should kill the connection, since we never created stream 5.
    stream1.request(2);
   * Test that even if an Error is thrown from the reading loop of the transport,
        connectingCallback,
    final CountDownLatch closed = new CountDownLatch(1);
    return ImmutableList.of(
    int messageLength = INITIAL_WINDOW_SIZE + 1;
    logger.removeHandler(handler);
    stream2.start(listener2);
    }

    assertTrue(status.getCause().toString(), status.getCause() instanceof IOException);
    input = new ByteArrayInputStream(new byte[messageLength]);
    final MockStreamListener listener = new MockStreamListener();
    frameReader.nextFrameAtEndOfStream();
    executor.shutdownNow();


  }
        tooManyPingsRunnable,
        EAG_ATTRS,
    // A PING ACK frame is sent out after receiving PING frame.
  }
  private static class MockSocket extends Socket {
    messageFrameLength = (int) buffer.size();
    ClientStream stream =
  public void pendingStreamSucceed() throws Exception {
    ServerSocket serverSocket = new ServerSocket(0);
  @Test
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
import org.mockito.AdditionalAnswers;
  }
      Socket socket = this.socket;
      clientTransport.setNextStreamId(startId);
        .synStream(eq(false), eq(false), eq(3), eq(0), eq(expectedHeaders));

    MockStreamListener listener2 = new MockStreamListener();
    return clientTransport.getHandler();

    ClientStream stream =

            eq(false), eq(3), any(Buffer.class),
    verify(frameWriter, timeout(TIME_OUT_MS))
    initTransport();
import io.grpc.internal.DisconnectError;
  public void receivedHeadersForInvalidStreamShouldKillConnection() throws Exception {

    waitForStreamPending(1);

    MockStreamListener listener = new MockStreamListener();
  public void reset_streamListenerRpcProgress() throws Exception {
    frameHandler().windowUpdate(3, initialOutboundWindowSize);

    listener.waitUntilStreamClosed();
  private static final int HEADER_LENGTH = 5;
    assertEquals(INITIAL_WINDOW_SIZE / 2, before.remoteFlowControlWindow); // Lower bound
    ClientStream stream =
      this.failureCause = cause;
  }
    sock.getOutputStream().write("HTTP/1.1 200 OK\r\nServer: test\r\n\r\n".getBytes(UTF_8));
    }

        any(DisconnectError.class));
import java.io.OutputStream;
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
    assertEquals(ERROR_MESSAGE, listener.status.getCause().getMessage());

import static org.mockito.Mockito.timeout;
    // so stream3 should be failed.
      return null;
    assertEquals(1, getTransportStats(clientTransport).keepAlivesSent);
    Status capturedStatus = statusCaptor.getValue();
    verify(transportListener, timeout(TIME_OUT_MS)).transportTerminated();
    while (!"".equals(reader.readLine())) {}
    }
            clientTransport.newStream(method, new Metadata(),
  }
    Buffer buffer = createMessageFrame(fakeMessage);
    return clientTransport.getStream(streamId);
    }
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
    final MockStreamListener listener = new MockStreamListener();
    @SuppressWarnings("Finally") // We don't care about suppressed exceptions in the test
    shouldHeadersBeFlushed(false);
        any(DisconnectError.class));
      FrameReader frameReader = this.frameReader;
    initTransport();
import io.grpc.okhttp.OkHttpFrameLogger.Direction;

    shutdownAndVerify();
    frameHandler().headers(false, false, 3, 0, new ArrayList<Header>(),

    clientTransport =

            eq(false), eq(3), any(Buffer.class), eq(messageLength + HEADER_LENGTH));
    stream.flush();
import io.grpc.internal.ClientStreamListener;
        (int) buffer.size());
    listener1.waitUntilStreamClosed();
    initTransport();
            (hostname, session) -> false, true);

    // At most 64 bytes of data frame will be logged.
      this.trailers = trailers;
    @Override
    MockStreamListener listener2 = new MockStreamListener();

    assertEquals(1, callback.invocationCount);
    @Override

import com.google.common.util.concurrent.Futures;
        // Only one line message is used in this test.
  @Test
  public void cancelStream() throws Exception {
  public void outboundFlowControlWithInitialWindowSizeChangeInMiddleOfStream() throws Exception {
    assertSame(SHUTDOWN_REASON, callback.failureCause);
    // Stream 1 receives another message
        }
    public void flush() throws IOException {}
  public void outboundFlowControlWithInitialWindowSizeChange() throws Exception {

      boolean value = onReadyCalled;
        0, 0, 0, 0, // last stream id
      nextResults.add(Result.THROW_EXCEPTION);
    public SocketAddress getLocalSocketAddress() {
  public void finishedStreamRemovedFromInUseState() throws Exception {
          throws Exception {
    listener2.waitUntilStreamClosed();
    initTransport();
    assertEquals(createMessageFrame(sentMessage), sentFrame);
    }
      verify(frameWriter, timeout(TIME_OUT_MS).times(0)).flush();
        eq(new GoAwayDisconnectError(GrpcUtil.Http2Error.INTERNAL_ERROR)));
    public int maxDataLength() {
  public void goAway_notUtf8() throws Exception {
  @Test
      }
    initTransport();
    // Increase initial window size
  public void notifyOnReady() throws Exception {
  @Rule public final Timeout globalTimeout = Timeout.seconds(10);
  public void receiveDataWithoutHeader() throws Exception {
    // operation not complete because ack was wrong
  @Test
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
import javax.net.ssl.HandshakeCompletedListener;
    @Override

    MockStreamListener listener = new MockStreamListener();
    clientTransport.ping(callback1, MoreExecutors.directExecutor());
    stream.writeMessage(input);
    // callback2 piggy-backed on same operation
    setMaxConcurrentStreams(1);
    assertEquals(0, (int)idCaptor.getValue());
    ClientStream stream =
        result = nextResults.take();
import static org.mockito.Mockito.verifyNoInteractions;
    assertThat(log.getMessage()).startsWith(Direction.OUTBOUND + " SETTINGS: ack=false");
        HeadersMode.HTTP_20_HEADERS);
  public void unaryHeadersShouldNotBeFlushed() throws Exception {
    // As server push is not supported, a RST_STREAM is sent out after receiving PUSH_PROMISE frame.
    MockStreamListener listener = new MockStreamListener();
            GrpcUtil.getGrpcUserAgent("okhttp", "fakeUserAgent")),
    initTransport();

    stream.request(numMessages);
  public void receivingWindowExceeded() throws Exception {
    // now that previous ping is done, next request returns a different future
    assertThat(log.getMessage()).startsWith(Direction.INBOUND + " HEADERS: streamId=" + 3);
import static org.mockito.ArgumentMatchers.isA;


    stream.start(listener);

  @Test

    clientTransport = new OkHttpClientTransport(
    initTransport();
    // Let the first message out.
    @Override public Protocol getProtocol() {
    startTransport(
    ManagedClientTransport.Listener listener = mock(ManagedClientTransport.Listener.class);
            .build(),
    assertEquals("4", listener.trailers

    verify(frameWriter, timeout(TIME_OUT_MS))
    clientTransport = new OkHttpClientTransport(
    clientTransport.ping(callback1, MoreExecutors.directExecutor());
    stream.start(listener);

    initTransport();
    final Ticker ticker = new Ticker() {
  private static class MockSslSocket extends SSLSocket {
    frameHandler().windowUpdate(3, initialOutboundWindowSize);
    int port = clientTransport.getOverridenPort();
        EAG_ATTRS,
  private SettableFuture<Void> connectedFuture;
import static io.grpc.internal.ClientStreamListener.RpcProgress.REFUSED;
    assertContainStream(DEFAULT_START_STREAM_ID + 2);
    ClientStream stream =

    log = logs.remove(0);

    verify(transportListener, timeout(TIME_OUT_MS)).transportTerminated();
    public SSLSession getSession() {
    }


    public boolean getUseClientMode() {
    MockStreamListener listener = new MockStreamListener();
    stream.cancel(Status.CANCELLED);
      return Protocol.HTTP_2;
    stream.flush();
    stream.writeMessage(input);
    channelBuilder.flowControlWindow(75535); // 65535 + 10000
  @Test
   * by the channel.
    stream.start(listener);
    input = new ByteArrayInputStream(new byte[messageLength]);
    assertContainStream(DEFAULT_START_STREAM_ID + 4);
    stream2.cancel(Status.CANCELLED);
    shutdownAndVerify();
    verify(transportListener, timeout(TIME_OUT_MS)).transportTerminated();

    assertThat(logs).hasSize(2);
    assertEquals(PROCESSED, listener1.rpcProgress);
    InputStream input = new ByteArrayInputStream(new byte[messageLength]);
        targetAddress,
        .data(eq(false), eq(3), any(Buffer.class), eq(HEADER_LENGTH + 10));
import java.io.InputStreamReader;
    int initialOutboundWindowSize = 131070; // 65535 * 2
    assertThat(logs).hasSize(2);
  @Test
    verify(transportListener).transportShutdown(isA(Status.class),
  private void startTransport(int startId, @Nullable Runnable connectingCallback,
        throws IOException {
  @Test
    frameHandler().headers(false, false, 3, 0, grpcResponseHeaders(), HeadersMode.HTTP_20_HEADERS);
        new byte[INITIAL_WINDOW_SIZE / 2 + 1]);
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
            NO_PROXY,
 * Unless required by applicable law or agreed to in writing, software
    verify(frameWriter, timeout(TIME_OUT_MS)).windowUpdate(0, 10000);
    }
    frameHandler().windowUpdate(0, 1000);
    stream1 = getStream(3);
    listener2.waitUntilStreamClosed();
    assertEquals(0, clientTransport.getPendingStreamSize());
    public String[] getSupportedProtocols() {
    MockStreamListener listener1 = new MockStreamListener();
      // not used.
      }
    listener1.waitUntilStreamClosed();
    shutdownAndVerify();
        (int) buffer.size());
  private int activeStreamCount() {
    while (sock.getInputStream().read() != -1) {}
    assertNull(listener3.rpcProgress);
    frameHandler().rstStream(3, ErrorCode.NO_ERROR);
      }
import com.google.common.base.Ticker;
    assertThat(listener.status.getDescription()).contains("Rst Stream");
  }
    return createMessageFrame(message,0);
    initTransport();
    stream.start(listener);
    verify(frameWriter, timeout(TIME_OUT_MS)).rstStream(eq(3), eq(ErrorCode.FLOW_CONTROL_ERROR));

    stream.start(listener);
    // The second message should be partially sent out.
        .data(eq(false), eq(3), any(Buffer.class), eq(HEADER_LENGTH + 10));
  public void cancelStreamForDeadlineExceeded() throws Exception {


    // But stream 1 should be able to send.
    listener.waitUntilStreamClosed();

import java.util.logging.LogRecord;
import javax.net.ssl.HostnameVerifier;
    stream.writeMessage(input);

    assertEquals(Status.INTERNAL.getCode(), listener1.status.getCode());
  }
    assertEquals("Received data size exceeded our receiving window size",
    public void data(boolean outFinished, int streamId, Buffer source, int byteCount)
  @Test
    ClientStream unused =
    frameHandler().headers(false, false, 3, 0, grpcResponseHeaders(), HeadersMode.HTTP_20_HEADERS);
  void assertContainStream(int streamId) {
    boolean onReadyCalled;
    final String errorText = "text describing error";
    }
    frameHandler().data(true, 3, buffer, (int) buffer.size(),
    @Override
  public void transportTracer_windowSize_remote() throws Exception {
    assertEquals(0, callback.invocationCount);
  @Test
    assertEquals(1, callback1.invocationCount);
  }
    stream.writeMessage(input);
  private long nanoTime; // backs a ticker, for testing ping round-trip time measurement
    getStream(DEFAULT_START_STREAM_ID).cancel(Status.CANCELLED);

  public void unreachableServer() throws Exception {
    frameHandler().headers(false, false, 3, 0, grpcResponseHeaders(), HeadersMode.HTTP_20_HEADERS);
        eq(false), eq(false), eq(3), eq(0), ArgumentMatchers.<Header>anyList());
    listener2.waitUntilStreamClosed();
    stream1.start(listener1);
    stream.flush();
    listener.waitUntilStreamClosed();
    MockStreamListener listener3 = new MockStreamListener();
    assertEquals(1, getTransportStats(clientTransport).keepAlivesSent);
import java.util.logging.Handler;
      InputStream inputStream;
      }
    shutdownAndVerify();
    initTransport();

    shutdownAndVerify();
  public void clientStreamingHeadersShouldBeFlushed() throws Exception {
    assertEquals("", reader.readLine());
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);

    shutdownAndVerify();
    // getting a bad ack won't complete the future
  }
    initTransport();

    @Override
    verify(transportListener).transportInUse(true);
    shutdownAndVerify();
    @Override
  }
    Socket sock = serverSocket.accept();
import static org.mockito.Mockito.inOrder;
        targetAddress,
    if (startId != DEFAULT_START_STREAM_ID) {
    assertEquals(10101, callback2.roundTripTime);
    serverSocket.close();
    assertContainStream(DEFAULT_START_STREAM_ID);
        EAG_ATTRS,

    }
  }
    // The second cancel should be an no-op.
    setInitialWindowSize(HEADER_LENGTH);
    assertThat(log.getMessage()).startsWith(Direction.INBOUND + " PUSH_PROMISE");
    public void setUseClientMode(boolean mode) {
            clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
    ArgumentCaptor<Integer> captor1 = ArgumentCaptor.forClass(int.class);
    stream.start(listener);
  }
  }
import java.util.Arrays;
    stream1.request(1);
      new MockFrameWriter(socket, capturedBuffer)));
  }
    stream.start(listener);
    ServerSocket serverSocket = new ServerSocket(0);
        logs.add(record);
    }
    MockStreamListener listener = new MockStreamListener();
      delegate.close();
 *
            "userAgent",

    clientTransport.finishStream(stream.transportState().id(), Status.OK, PROCESSED,


    frameHandler().data(false, 5, buffer, (int) buffer.size(),
    initTransport();
    assertContainStream(3);
    buffer.write(new byte[paddingLength]);
    }
    ArgumentCaptor<Integer> idCaptor = ArgumentCaptor.forClass(Integer.class);
    stream2.request(1);
    assertThat(log.getMessage()).startsWith(Direction.INBOUND + " GO_AWAY");
    stream.request(1);
   * it can still clean up and call transportShutdown() and transportTerminated() as expected
        DEFAULT_START_STREAM_ID, null, true, null, null);
    // Empty SETTINGS
        .data(eq(true), eq(5), any(Buffer.class), eq(5 + HEADER_LENGTH));
      }
  @Test
    // The wait is safe; nextFrame is called in a loop and can have spurious wakeups
    assertNotNull(listener.trailers);
    frameHandler().headers(false, false, 5, 0, grpcResponseHeaders(), HeadersMode.HTTP_20_HEADERS);
  private static class MockStreamListener implements ClientStreamListener {
        .synStream(anyBoolean(), anyBoolean(), eq(3), anyInt(), anyListHeader());

    private final PipedOutputStream inputStreamSource = new PipedOutputStream();

    clientTransport.start(listener);
    initTransport();
    assertEquals(0, clientTransport.getPendingStreamSize());
    public void readConnectionPreface() throws IOException {
    assertEquals(0, activeStreamCount());
      return false;
    verify(transportListener, never()).transportTerminated();
import java.util.concurrent.atomic.AtomicBoolean;

    ClientStream stream =

      return outputStream;
import io.grpc.internal.AbstractStream;


      FrameWriter frameWriter = this.frameWriter;
    // Get 20 tokens back, still can't send any data.
    final List<LogRecord> logs = new ArrayList<>();
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
      @Override
    public void closed(Status status, RpcProgress rpcProgress, Metadata trailers) {
    ClientStream stream =
    assertFalse(listener.status.isOk());
            method, new Metadata(), CallOptions.DEFAULT, tracers);
    MockStreamListener listener = new MockStreamListener();

      delegate = socket;
    @Override
        null, null);
  private static final int DEFAULT_START_STREAM_ID = 3;
    RpcProgress rpcProgress;
    return any();
import java.util.concurrent.Executors;
        listener.status.getCode());


        throws IOException {}
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
    @Override
  public void receiveReset() throws Exception {
    frameHandler().windowUpdate(3, HEADER_LENGTH + messageLength);
    @Override
    stream.request(1);
    assertThat(log.getLevel()).isEqualTo(Level.FINE);
    initTransport(startId);
    final MockStreamListener listener2 = new MockStreamListener();

  private static Buffer createMessageFrame(byte[] message, int paddingLength) {
    shutdownAndVerify();
    InputStream input = new ByteArrayInputStream(message.getBytes(UTF_8));
  }
    frameHandler().headers(true, true, 3, 0, grpcResponseTrailers(), HeadersMode.HTTP_20_HEADERS);
    MockStreamListener listener = new MockStreamListener();
import io.grpc.okhttp.internal.framed.HeadersMode;
        EAG_ATTRS,
    shutdownAndVerify();
    stream.start(listener);

        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
            new FakeSocketFactory(useSslSocket ? new MockSslSocket(socket) : socket));
  public void proxy_500() throws Exception {
    assertEquals(1, idCaptor.getAllValues().size());
    callback1 = new PingCallbackImpl();
    assertTrue("Unexpected: " + s, s.contains(address.toString()));
        "authority",
    verify(frameWriter, timeout(TIME_OUT_MS))
    while (!"".equals(reader.readLine())) {}
            new InetSocketAddress("localhost", 0),
        outputStreamSink.connect(outputStream);
    int messageLength = initialOutboundWindowSize / 2 + 1;
    // The second stream should be pending.
    } catch (IOException e) {
    int messageLength = INITIAL_WINDOW_SIZE / 4;
  public void duplexStreamingHeadersShouldNotBeFlushed() throws Exception {
    ClientStream stream3 =
import static org.mockito.ArgumentMatchers.any;
    // The second and third stream should be pending.
    InetSocketAddress address = InetSocketAddress.createUnresolved("hostname", 31415);
        run.set(true);
  @Test
    frameHandler().windowUpdate(0, HEADER_LENGTH + 10);
  public void customSocketFactory() throws Exception {
  @Test

    frameHandler().windowUpdate(5, 73);
  }
      invocationCount++;
      throws ExecutionException, InterruptedException {

    assertEquals(createMessageFrame(sentMessage), sentFrame);
    stream.cancel(Status.CANCELLED);
    ClientStream stream =
    verify(transportListener).transportShutdown(isA(Status.class),
      } catch (InterruptedException e) {
    stream.cancel(Status.CANCELLED);

    }
        address,
      try {
    ClientStream unused =
  static class FakeVariant implements Variant {
    buffer = createMessageFrame(message);
  @Test
    initTransport();
    assertEquals(OkHttpClientTransport.toGrpcStatus(ErrorCode.CANCEL).getCode(),
    // Trigger the failure by a data frame.
    frameHandler().data(false, startId, buffer, (int) buffer.size(), (int) buffer.size());
   * flow control value).

    shutdownAndVerify();
  @Test
    MockStreamListener listener = new MockStreamListener();
    initTransport();
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
        any(DisconnectError.class));
    stream2.halfClose();

    frameHandler().data(false, 3, buffer, (int) buffer.size(),

import io.grpc.testing.TestMethodDescriptors;
    assertFalse(stream.isReady());
      return delegate.getInputStream();
        HttpConnectProxiedSocketAddress.newBuilder()
        .data(eq(false), eq(3), any(Buffer.class), eq(partiallySentSize));
    @Override
  }
    MockStreamListener listener1 = new MockStreamListener();
    stream.flush();
    ClientStream stream1 =
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);

      @Override
    stream.start(listener);

    getStream(startId).cancel(Status.CANCELLED);
    Buffer buffer = createMessageFrame(message);

    assertEquals(0, callback1.invocationCount);
      this.socket = socket;

    assertThat(clientStream).isInstanceOf(OkHttpClientStream.class);
  public void testTransportExecutorWithTooFewThreads() throws Exception {
  }

      Preconditions.checkNotNull(this.frameWriter, "frameWriter");

    // out HEADER_LENGTH + 20 bytes data, the window size should be -20 now.
    assertTrue(stream.isReady());
        new OkHttpClientTransport(
      assertEquals(message + i, listener.messages.get(i));

    }
    assertThat(logs).hasSize(1);
    initTransport();
    MockStreamListener listener = new MockStreamListener();
    @Override
    }
  }
  private void startTransport(int startId, @Nullable Runnable connectingCallback,
    assertThat(log.getMessage()).startsWith(Direction.OUTBOUND + " PING: ack=true");
    stream2.flush();
        null);
    int messageLength = 75;
    ClientStream stream =
        connectingCallback,


        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);

  @Test

    stream2.start(listener2);
    verify(transportListener, timeout(TIME_OUT_MS)).transportTerminated();
                              HostnameVerifier hostnameVerifier, boolean useSslSocket)
import io.grpc.Metadata;
    frameHandler().data(false, 5, buffer, messageFrameLength, messageFrameLength);
    listener.waitUntilStreamClosed();


            userAgentHeader, CONTENT_TYPE_HEADER, TE_HEADER);
  }

  }
    @Override public Socket createSocket(
    }

    listener2.waitUntilStreamClosed();
            new Header(Header.TARGET_PATH, "/" + method.getFullMethodName()),
  public void includeInitialWindowSizeInFirstSettings_largeWindowSize() throws Exception {
    public OutputStream getOutputStream() throws IOException {
  @Test
      }
  public void perRpcAuthoritySpecified_hostnameVerification_SslSocket_successCase()
import static org.mockito.Mockito.never;
    stream2.cancel(Status.CANCELLED);
    Buffer buffer = createMessageFrame(new byte[1]);
  }
import org.mockito.Mock;
    MockStreamListener listener = new MockStreamListener();

  public void outboundFlowControl_bigWindowSize() throws Exception {
    assertThat(logs).hasSize(2);
    assertEquals("Host: theservice:80", reader.readLine());
    assertEquals(OkHttpClientTransport.toGrpcStatus(ErrorCode.CANCEL).getCode(),
    Buffer sentFrame = capturedBuffer.poll();
    // This should be ignored.
      public void close() throws SecurityException {
    public void setWantClientAuth(boolean want) {
    assertEquals(numMessages, listener.messages.size());

    sock.close();
    for (int i = 0; i < 10; i++) {
        null);
    String sentMessage = "hello";
    frameHandler().headers(false, false, 3, 0, grpcResponseHeaders(), HeadersMode.HTTP_20_HEADERS);
    getStream(3).cancel(Status.CANCELLED);
    @Override


  public void overrideDefaultUserAgent() throws Exception {

    assertTrue("Status didn't contain error code: " + statusCaptor.getValue(),
        channelBuilder.buildTransportFactory(),
 * You may obtain a copy of the License at
    assertEquals(0, callback2.invocationCount);
  }

    frameHandler().headers(

  public void goAway_notTooManyPings() throws Exception {
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
    assertThat(log.getLevel()).isEqualTo(Level.FINE);
    shutdownAndVerify();
    verify(frameWriter, timeout(TIME_OUT_MS)).data(eq(false), eq(3), any(Buffer.class), eq(10));
    assertTrue(listener.isOnReadyCalled());


        messageFrameLength);
    assertContainStream(3);
    assertThat(log.getLevel()).isEqualTo(Level.FINE);
    assertEquals(1, callback.invocationCount);
import static java.nio.charset.StandardCharsets.UTF_8;
    int messageFrameLength = (int) buffer.size();
  private final Socket socket = new MockSocket(frameReader);
    sock.close();
    ServerSocket serverSocket = new ServerSocket(0);
    if (shouldBeFlushed) {
import okio.BufferedSink;

  @Test
    final String message = "Hello Client";
  }
  }
    assertEquals(Status.UNAVAILABLE.getCode(), status.getCode());
    @Override public FrameWriter newWriter(BufferedSink sink, boolean client) {
        "hostname",
import io.grpc.InternalChannelz.SocketStats;
  }
    final AtomicBoolean run = new AtomicBoolean();

    Buffer buffer = new Buffer();

    startTransport(startId, connectingCallback, waitingForConnected, userAgent, hostnameVerifier,
            .data(eq(false), eq(3), any(Buffer.class), eq(12 + HEADER_LENGTH));
    private Socket socket;
    assertNewStreamFail();
        "userAgent",
    MockStreamListener listener1 = new MockStreamListener();
    serverSocket.close();

      Result result;
    // The alive stream should be functional, receives a message.
  @Test
    BufferedReader reader = new BufferedReader(new InputStreamReader(sock.getInputStream(), UTF_8));
    assertThat(data).endsWith("...");

    connectedFuture = SettableFuture.create();
    }
@RunWith(JUnit4.class)
    shutdownAndVerify();
import static org.mockito.ArgumentMatchers.same;
    stream2.cancel(Status.CANCELLED);
        "userAgent",

    assertEquals(2, activeStreamCount());
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);

    // Headers block without correct content type or status
    @Override
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
    assertThat(log.getMessage()).startsWith(Direction.INBOUND + " PING: ack=false");
    @Override
        eq(new GoAwayDisconnectError(GrpcUtil.Http2Error.INTERNAL_ERROR)));
    initTransport();
      onReadyCalled = false;
        listener.status.getCode());
    getStream(3).cancel(Status.CANCELLED);
    }
    log = logs.remove(0);
                    CallOptions.DEFAULT.withAuthority("some-authority"), tracers);
      return InetSocketAddress.createUnresolved("localhost", 4000);
            clientTransport.newStream(method, new Metadata(),
    initTransport(startId);

 * See the License for the specific language governing permissions and
    verify(frameWriter, timeout(TIME_OUT_MS)).data(
        capturedStatus.getDescription());
      Thread.sleep(duration);
  @Test

    verify(frameWriter, timeout(TIME_OUT_MS)).data(
    stream.request(1);
    stream2.start(listener2);
        HttpConnectProxiedSocketAddress.newBuilder()
/**
    MockStreamListener listener2 = new MockStreamListener();
    assertTrue(listener.status.getDescription().startsWith("headers not received before payload"));
        HeadersMode.HTTP_20_HEADERS);

    stream.start(listener);
    assertEquals(Status.INTERNAL.getCode(), listener.status.getCode());
          message.close();

    assertEquals(0, listener.messages.size());
        (int) messageFrameLength);
        userAgent,
      closed.countDown();
        .goAway(eq(0), eq(ErrorCode.PROTOCOL_ERROR), any(byte[].class));
  }
    ClientStream stream3 =
        tooManyPingsRunnable,
    assertThat(logs).hasSize(2);
    assertEquals(1, getTransportStats(clientTransport).keepAlivesSent);
    listener.waitUntilStreamClosed();

    assertEquals(5, input.available());
        .data(eq(false), eq(3), any(Buffer.class), eq(10));

        NO_PROXY,
    assertFalse(listener.isOnReadyCalled());
    stream2.writeMessage(input);

public class OkHttpClientTransportTest {
import static org.junit.Assert.assertEquals;
    assertEquals("Host: theservice:80", reader.readLine());

    }
import java.util.concurrent.TimeUnit;
      this.rpcProgress = rpcProgress;
    frameReader.throwErrorForNextFrame();
    frameHandler().windowUpdate(0, 65535);
        .get(Metadata.Key.of("random", Metadata.ASCII_STRING_MARSHALLER)));
    OkHttpClientStream pendingStream = clientTransport.newStream(
    @Override
import static org.junit.Assert.assertNotNull;
      this.frameWriter = null;
        return Stopwatch.createUnstarted(ticker);
    stream2.start(listener2);
    assertEquals(2, activeStreamCount());

  }
  @Test
        null);
    stream.start(listener);
            .data(eq(false), eq(3), any(Buffer.class), eq(partiallySentSize));

    buffer = createMessageFrame(fakeMessage, paddingLength);
  }
import io.grpc.MethodDescriptor;
    // Be notified at the beginning.
import static io.grpc.internal.ClientStreamListener.RpcProgress.PROCESSED;
    log = logs.remove(0);
import io.grpc.internal.SimpleDisconnectError;
import io.grpc.internal.GoAwayDisconnectError;
    @Override
    initTransport();
    setMaxConcurrentStreams(1);
      throw exception;
    frameHandler().rstStream(DEFAULT_START_STREAM_ID, ErrorCode.CANCEL);
        0, 0, 0, 0, // error code
    assertThat(log.getLevel()).isEqualTo(Level.FINE);
    frameHandler().goAway(
        .get(Metadata.Key.of("random", Metadata.ASCII_STRING_MARSHALLER)));
    assertTrue("Status didn't contain proxy: " + statusCaptor.getValue(),

  }
    log = logs.remove(0);
    Buffer sentFrame = capturedBuffer.poll();
        default:
    if (hostnameVerifier != null) {

  }
    assertEquals(Status.INTERNAL.getCode(), listener2.status.getCode());


  }
  public void pendingStreamCancelled() throws Exception {
    stream.cancel(Status.CANCELLED);
    stream.start(listener);
    clientTransport = new OkHttpClientTransport(
  public void pendingStreamFailedByIdExhausted() throws Exception {
    clientTransport = new OkHttpClientTransport(
    setInitialWindowSize(HEADER_LENGTH + 10);
    verify(transportListener).transportShutdown(same(SHUTDOWN_REASON),
      frameReader.nextFrameAtEndOfStream();
    // Outbound window always starts at 65535 until changed by Settings.INITIAL_WINDOW_SIZE
    shouldHeadersBeFlushed(true);
import io.grpc.ClientStreamTracer;
    private FrameWriter frameWriter;
    input = new ByteArrayInputStream(new byte[messageLength]);
      Buffer capture = new Buffer();
    @Override
    initTransport();
      try {
    sock.getOutputStream().write("HTTP/1.1 500 OH NO\r\n\r\n".getBytes(UTF_8));
    assertEquals(0, callback.invocationCount);
      try {
    verify(frameWriter, timeout(TIME_OUT_MS))
    stream.writeMessage(input);
  }
                    CallOptions.DEFAULT.withAuthority("some-authority"), tracers);
    final String message = "Hello Client";

import org.mockito.InOrder;
    setInitialWindowSize(HEADER_LENGTH + 20);
    MockStreamListener listener3 = new MockStreamListener();
  public void receivedDataForInvalidStreamShouldKillConnection() throws Exception {
        (int) buffer.size());
import io.grpc.MethodDescriptor.MethodType;
    stream.request(1);
    getStream(3).cancel(Status.CANCELLED);

    stream.flush();
        .goAway(DEFAULT_START_STREAM_ID, ErrorCode.CANCEL, ByteString.encodeUtf8("blablabla"));
    stream.start(listener);
    listener.waitUntilStreamClosed();
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
      return createSocket();

    stream.cancel(Status.CANCELLED);
    clientTransport.ping(callback, MoreExecutors.directExecutor());

    initTransport();


   */
        channelBuilder.buildTransportFactory(),
    stream.writeMessage(input);
    assertSame(SHUTDOWN_REASON, callback.failureCause);
        listener2.status.getCode());
import java.net.SocketAddress;
    assertNotNull(listener.headers);
        .windowUpdate(eq(5), eq((long) 2 * messageFrameLength + paddingLength));
import org.junit.rules.Timeout;
 * you may not use this file except in compliance with the License.

        }
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
    stream1.start(listener1);
    String host = clientTransport.getOverridenHost();
    shutdownAndVerify();
    frameHandler().ping(false, 0, 0);
    Buffer buffer = createMessageFrame(new byte[1000]);
      return inputStream;
    stream.cancel(Status.CANCELLED);

    // Avoid connection flow control.
    // Should only have the first message delivered.
  @Test
    verify(frameWriter, timeout(TIME_OUT_MS))
    assertNotNull(listener.trailers);
    assertEquals(22, input.available());
   */
    verify(frameWriter, timeout(TIME_OUT_MS)).rstStream(eq(3), eq(ErrorCode.CANCEL));
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
        targetAddress,
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
    @Override
    assertContainStream(5);

import io.grpc.okhttp.OkHttpClientTransport.ClientFrameHandler;
        null,
    buffer = createMessageFrame(new byte[1]);
   * Outbound flow control where the initial window size is increased before a stream is started.
          (int) buffer.size());
    MockStreamListener listener = new MockStreamListener();

  /**
  }

    Status status;
    InetSocketAddress targetAddress = InetSocketAddress.createUnresolved("theservice", 80);
    sock.getOutputStream().flush();
      return new String[0];
    listener2.waitUntilStreamClosed();
  @Test
    ClientStream stream3 =
    public Socket createSocket(InetAddress inetAddress, int i) {
    int paddingLength = 2;
                              boolean waitingForConnected, String userAgent,
  }
    PingCallbackImpl callback1 = new PingCallbackImpl();
    @Override
    // rest of methods are unimplemented

    public void synStream(boolean outFinished, boolean inFinished, int streamId,
    verify(transportListener, timeout(TIME_OUT_MS)).transportTerminated();

    }
import com.google.common.util.concurrent.SettableFuture;
    stream.request(1);
    shutdownAndVerify();
    initTransport();
        .data(eq(false), eq(3), any(Buffer.class), eq(HEADER_LENGTH + 20));
  @Test

  public void pendingStreamSucceedAfterShutdown() throws Exception {
  @Test
  };
  }
   * A "large" window size is anything over 65535 (the starting size for any connection-level
  public void invalidInboundTrailersPropagateToMetadata() throws Exception {
  private void initTransport(int startId) throws Exception {
  }
    assertEquals(1, activeStreamCount());

    // The second message should be partially sent out.
      THROW_EXCEPTION,
    assertTrue(stream.isReady());
            .build(),
    // GOAWAY
    // A SETTINGS ACK frame is sent out after receiving SETTINGS frame.
    public InputStream getInputStream() throws IOException {
      this.socket = Preconditions.checkNotNull(socket, "socket");
    Socket sock = serverSocket.accept();
 * limitations under the License.
    shutdownAndVerify();
  @Test
    shutdownAndVerify();
    channelBuilder.maxInboundMessageSize(1);
    frameHandler().windowUpdate(0, HEADER_LENGTH + messageLength);
    ClientStream stream =
    shutdownAndVerify();
      this.capturedBuffer = capturedBuffer;
        throws IOException {}
      this.roundTripTime = roundTripTimeNanos;
        any(DisconnectError.class));
  }
    initTransport();
    assertEquals(2, getTransportStats(clientTransport).keepAlivesSent);
    initTransport();
        new byte[INITIAL_WINDOW_SIZE / 2 + 1]);
    stream1.cancel(Status.CANCELLED);
    initTransport();
    frameHandler()
    shutdownAndVerify();

import static org.mockito.Mockito.verify;
    assertEquals(INITIAL_WINDOW_SIZE, before.localFlowControlWindow);
    ClientStream stream =
        channelBuilder.buildTransportFactory(),

  }
    // Outbound GO_AWAY is responded after receiving inbound GO_AWAY frame.


      @Override
    Status failureCause;
    };
    setMaxConcurrentStreams(0);
    }
  }
import static io.grpc.okhttp.Headers.TE_HEADER;
      @Override
    clientTransport = new OkHttpClientTransport(
    public void addHandshakeCompletedListener(HandshakeCompletedListener listener) {
    stream1.request(1);
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
import java.util.concurrent.ExecutionException;

   * When nextFrame throws IOException, the transport should be aborted.
import com.google.common.base.Stopwatch;
    }
        Status.UNAVAILABLE.getCode(), status.getCode());
    assertEquals(0, callback1.invocationCount);
  public void shouldBeInitiallyReady() throws Exception {
    MockStreamListener listener = new MockStreamListener();
        "userAgent",
    frameHandler().goAway(0, ErrorCode.ENHANCE_YOUR_CALM, ByteString.encodeUtf8("not_many_pings"));
        any(DisconnectError.class));

    public void removeHandshakeCompletedListener(HandshakeCompletedListener listener) {
    stream2 = getStream(5);
        AbstractStream.TransportState.DEFAULT_ONREADY_THRESHOLD - HEADER_LENGTH - 1;
    shutdownAndVerify();
    assertEquals(Status.INTERNAL.getCode(), listener.status.getCode());
 * Copyright 2014 The gRPC Authors

import javax.net.ssl.SSLSocket;
    @Override public Socket createSocket(
import java.util.List;
  @Test
      }
    ClientStream stream =
    setMaxConcurrentStreams(0);
    assertEquals(1, callback.invocationCount);
    }
    // Headers block with EOS without correct content type or status
        tooManyPingsRunnable);
    stream.start(listener);

    assertEquals(OkHttpClientTransport.toGrpcStatus(ErrorCode.CANCEL).getCode(),
    shutdownAndVerify();
    @Override

    stream2.start(listener2);
    frameHandler().data(false, startId, buffer, (int) buffer.size(), (int) buffer.size());
        Thread.currentThread().interrupt();
    nanoTime += 10101;

    assertEquals(1, getTransportStats(clientTransport).keepAlivesSent);

    return createMessageFrame(message.getBytes(UTF_8));
        EAG_ATTRS,
 *     http://www.apache.org/licenses/LICENSE-2.0
  public void invalidInboundHeadersCancelStream() throws Exception {
      if (clientTransport.getPendingStreamSize() == expected) {
import io.grpc.okhttp.internal.framed.Header;
      }

      return new String[0];

      this.status = status;
  }
    stream.cancel(Status.CANCELLED);
    int startId = Integer.MAX_VALUE - 2;
        1000, 1000);
      .flowControlWindow(INITIAL_WINDOW_SIZE);
    assertNull(listener3.rpcProgress);
 */
    stream.start(listener);
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
      public Stopwatch get() {
    listener.waitUntilStreamClosed();
    // The second stream should be pending.

    public boolean getEnableSessionCreation() {
    frameHandler().rstStream(3, ErrorCode.PROTOCOL_ERROR);
        case THROW_ERROR:
    void assertClosed() {
    int messageLength = 20;
    Metadata trailers;
    ClientStream stream1 =
      }
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);

        targetAddress,


    }
    verify(transportListener, timeout(TIME_OUT_MS)).transportTerminated();
    Buffer buffer = createMessageFrame("a message");

    }
    ClientStream stream =
    assertEquals(1, activeStreamCount());
  }
    int startId = Integer.MAX_VALUE - 4;
    // The first message should be sent out.
    String message = "hello";
    stream.start(listener);
    MockStreamListener streamListener = new MockStreamListener();

        .windowUpdate(eq(0), eq((long) 2 * messageFrameLength));
    stream1.start(listener1);
    final MockStreamListener listener1 = new MockStreamListener();
    Buffer buffer = createMessageFrame(message);
    assertEquals(Status.CANCELLED.getCode(), listener.status.getCode());
    stream1.start(listener1);
    method = method.toBuilder().setType(MethodType.BIDI_STREAMING).build();
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
  static class FakeSocketFactory extends SocketFactory {
    assertEquals(2, activeStreamCount());
        throw new AssertionError(ex);
  public void perRpcAuthoritySpecified_hostnameVerification_SslSocket_flagDisabled()
    }
    sock.close();
      .executor(new FakeClock().getScheduledExecutorService()) // Executor unused
    assertEquals(1, activeStreamCount());
    frameHandler().headers(true, true, 3, 0, Arrays.asList(new Header("random", "4")),
    verify(frameWriter, timeout(TIME_OUT_MS)).goAway(eq(0), eq(ErrorCode.NO_ERROR), (byte[]) any());
    @Override
  @Test
    }
  }
  private void shouldHeadersBeFlushed(boolean shouldBeFlushed) throws Exception {
    // The transport should be stopped after all active streams finished.
  private static List<Header> anyListHeader() {
    assertEquals(PROCESSED, listener3.rpcProgress);
    listener.waitUntilStreamClosed();
  }
    ClientStream stream2 =
  public void receiveDataForUnknownStreamUpdateConnectionWindow() throws Exception {
    ClientStream stream2 =
    byte[] fakeMessage = new byte[messageLength];
    public void headers(int streamId, List<Header> headerBlock) throws IOException {}
      nextResults.add(Result.RETURN_FALSE);
    // active stream should not be affected.
    listener.waitUntilStreamClosed();
    assertTrue(stream.isReady());
      invocationCount++;

    assertThat(logs).hasSize(1);
import io.grpc.okhttp.internal.framed.FrameReader;
    verify(frameWriter, timeout(TIME_OUT_MS))

    frameHandler().headers(true, true, 3, 0, grpcResponseTrailers(), HeadersMode.HTTP_20_HEADERS);
    initTransport();
    stream.cancel(Status.CANCELLED);
   * actual frame content being logged.
    getStream(3).cancel(Status.CANCELLED);
      Preconditions.checkNotNull(this.socket, "socket");
  }
    private final PipedInputStream outputStreamSink = new PipedInputStream();
            "authority",
        CONTENT_TYPE_HEADER, TE_HEADER);
    frameHandler().data(false, 3, createMessageFrame(new String(new char[1000])),
    @Override

    frameHandler().data(false, 3, buffer, (int) buffer.size(),
  }
    InputStream input = new ByteArrayInputStream(sentMessage.getBytes(UTF_8));
import static org.mockito.ArgumentMatchers.eq;
    @Override
    assertEquals("", reader.readLine());

    void throwErrorForNextFrame() {
    }
    while (!"".equals(reader.readLine())) {}
    verify(frameWriter, timeout(TIME_OUT_MS))
    int partiallySentSize = initialOutboundWindowSize - messageLength - HEADER_LENGTH;
        inputStream.connect(inputStreamSource);
        new Header(InternalStatus.CODE_KEY.name(), "0"),
  }
    listener.waitUntilStreamClosed();
  @Test
    assertNotNull(listener.trailers);
    initTransport();
    public void setEnabledCipherSuites(String[] suites) {
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
    @Override
    };
import static org.junit.Assert.fail;
import static org.mockito.ArgumentMatchers.anyInt;
        tooManyPingsRunnable,
    stream2.start(listener2);

        .goAway(eq(0), eq(ErrorCode.PROTOCOL_ERROR), any(byte[].class));

    sock.getOutputStream().write(errorText.getBytes(UTF_8));
  }
  public void stopNormally() throws Exception {
    // now that handler is in terminal state, all future pings fail immediately
    final MockStreamListener listener3 = new MockStreamListener();

  @Test
    stream.flush();
    stream.writeMessage(input);
    assertEquals(Status.CANCELLED.getCode(), listener1.status.getCode());
import java.util.logging.Level;
    assertEquals(1, activeStreamCount());
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
    stream2.request(1);
  public void proxy_immediateServerClose() throws Exception {
    sock.close();
    verify(frameWriter, timeout(TIME_OUT_MS))
    listener3.waitUntilStreamClosed();
    clientTransport.start(transportListener);
        new FakeVariant(frameReader, frameWriter),
    @Override
    assertEquals(MISCARRIED, listener3.rpcProgress);
        eq(new GoAwayDisconnectError(GrpcUtil.Http2Error.INTERNAL_ERROR)));
    // The first message should be sent out.
    shutdownAndVerify();
    };
    buffer.writeByte(0 /* UNCOMPRESSED */);
      return delegate.getLocalSocketAddress();
    stream3.start(listener3);
    ClientStream stream =
    verify(frameWriter, timeout(TIME_OUT_MS))


    serverSocket.close();
            eq(messageLength + HEADER_LENGTH - partiallySentSize));
    verify(listener, timeout(TIME_OUT_MS)).transportShutdown(statusCaptor.capture(),
    Buffer buffer = createMessageFrame(new byte[1]);
        (int) buffer.size());
    InetSocketAddress targetAddress = InetSocketAddress.createUnresolved("theservice", 80);
    initTransport();
            GrpcUtil.getGrpcUserAgent("okhttp", null));
    assertEquals(1234, port);
  public void ping_failsIfTransportFails() throws Exception {
        .windowUpdate(eq(3), eq((long) 2 * messageFrameLength + paddingLength));

    assertContainStream(3);
    shutdownAndVerify();
  @Test
    ClientStream stream =

    public Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress1, int i1) {
    @Override
  @Test

    ClientStream stream =
      closed.countDown();
    // Write a message that will not exceed the notification threshold and queue it.
import io.grpc.okhttp.internal.Protocol;
    pendingStream.start(listener);
    frameHandler().pushPromise(3, 3, grpcResponseHeaders());
    assertEquals(1, activeStreamCount());
    int partiallySentSize = initialOutboundWindowSize - messageLength - HEADER_LENGTH;
    inOrder.verify(frameWriter).data(eq(false), eq(3), any(Buffer.class), eq(10));
    assertNull(callback2.failureCause);
    stream.flush();
    waitForStreamPending(1);
    getStream(3).cancel(Status.CANCELLED);
   * Outbound flow control where the initial flow control window stays at the default size of 65535.

    listener.waitUntilStreamClosed();
    assertThat(log.getMessage()).startsWith(Direction.OUTBOUND + " GO_AWAY");
    ClientStream stream1 =
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
      if (!closed.await(TIME_OUT_MS, TimeUnit.MILLISECONDS)) {
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
          // Ignore
    ClientStream stream =
    log = logs.remove(0);

    stream3.start(listener3);
    stream.writeMessage(input);
    assertFalse(run.get());

        String msg = getContent(inputStream);
    frameHandler().windowUpdate(0, HEADER_LENGTH + messageLength);
      capturedBuffer.add(capture);
    assertEquals(Status.INTERNAL.getCode(), listener.status.getCode());
    initTransport();
    assertThat(log.getMessage()).startsWith(Direction.INBOUND + " SETTINGS: ack=false");
    }
    OkHttpSettingsUtil.set(settings, OkHttpSettingsUtil.MAX_CONCURRENT_STREAMS, num);
    MockStreamListener listener1 = new MockStreamListener();
  }

  @Test
    @Override
    assertEquals(1, getTransportStats(clientTransport).keepAlivesSent);

    stream.request(1);
        tooManyPingsRunnable,
    assertEquals(Status.CANCELLED.getCode(), listener2.status.getCode());
    MockStreamListener listener1 = new MockStreamListener();
      } catch (IOException e) {
import io.grpc.internal.GrpcUtil;
import org.mockito.junit.MockitoRule;
import java.util.logging.Logger;
    stream1.start(listener1);
            .build(),
    public void close() throws IOException {

    buffer = createMessageFrame(fakeMessage);
    clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers)
    Supplier<Stopwatch> stopwatchSupplier = new Supplier<Stopwatch>() {
import static io.grpc.okhttp.Headers.METHOD_HEADER;
        eq(new GoAwayDisconnectError(GrpcUtil.Http2Error.INTERNAL_ERROR)));
    stream1.cancel(Status.CANCELLED);
      throw exception;
import java.net.Socket;
    assertEquals("Host: theservice:80", reader.readLine());

    ClientStream stream2 =
    }
      this.frameReader = frameReader;
    listener1.waitUntilStreamClosed();
            channelBuilder.socketFactory(socketFactory).buildTransportFactory(),

    verify(transportListener, timeout(TIME_OUT_MS)).transportShutdown(statusCaptor.capture(),
    // start 2 streams.

import javax.annotation.Nullable;
    public void startHandshake() throws IOException {
        channelBuilder.buildTransportFactory(),
  @Test
    }
  }
    assertContainStream(DEFAULT_START_STREAM_ID);
            DEFAULT_START_STREAM_ID, null, true, null,
    assertEquals(-1, sock.getInputStream().read());
    setInitialWindowSize(initialOutboundWindowSize);
  }
    ClientStream stream = getStream(3);
    public SocketAddress getLocalSocketAddress() {
    callback = new PingCallbackImpl();

    MockStreamListener listener1 = new MockStreamListener();
    // The second stream should be pending.
    listener3.waitUntilStreamClosed();

        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
            .setTargetAddress(targetAddress)
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);

    verify(transportListener).transportInUse(false);
    LogRecord log = logs.remove(0);
      } catch (InterruptedException e) {
    frameHandler().windowUpdate(3, 73);
    assertEquals("Timed out waiting for second handshake thread. "
            new Header(Header.TARGET_AUTHORITY, "notarealauthority:80"),
        channelBuilder.buildTransportFactory(),
    shutdownAndVerify();
          throw new UnsupportedOperationException("unimplemented: " + result);
    ClientStream stream =
            EAG_ATTRS,
          throws Exception {
    ClientStream stream1 =
    stream.cancel(Status.CANCELLED);
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);


        return;
    public synchronized void close() {
    verify(transportListener, timeout(TIME_OUT_MS)).transportTerminated();
    // Only the previous two write operations happened.
/*
  @Test
  public void goAway_tooManyPings() throws Exception {
  }
    @Override
    public void connectionPreface() throws IOException {}
    assertEquals(2, activeStreamCount());
    Settings settings = new Settings();
    listener.waitUntilStreamClosed();
      } finally {
  private final MockFrameReader frameReader = new MockFrameReader();
    assertContainStream(3);
  public void receiveWindowUpdateForUnknownStream() throws Exception {
    }
        new Header(Header.TARGET_AUTHORITY, "notarealauthority:80"),
    assertFalse(stream.isReady());
    Socket sock = serverSocket.accept();

    assertEquals(0, activeStreamCount());
    frameHandler().windowUpdate(3, 32);
        "authority",
      return createSocket();
    @Override
    ClientStream stream1 =
    // The second message should be partially sent out.
        0, ErrorCode.ENHANCE_YOUR_CALM, ByteString.of((byte) 0xFF, (byte) 0xF0, (byte) 0x0a));
    assertEquals(0, callback2.invocationCount);
    try {
        new InetSocketAddress("localhost", 0),

  @Test
      channelBuilder = channelBuilder.hostnameVerifier(hostnameVerifier);
  }
    shutdownAndVerify();
    verify(transportListener, timeout(TIME_OUT_MS)).transportTerminated();


    byte[] fakeMessage = new byte[messageLength];
    shutdownAndVerify();

    int messageLength = 20;
import org.mockito.ArgumentMatchers;
    stream3.start(listener3);
        EAG_ATTRS,
    }
  @Test
    // to make the ack "bad", we modify the payload so it doesn't match
            .setTargetAddress(targetAddress)

    stream.start(listener);
          throws Exception {
    // Receives GO_AWAY.
    assertEquals(Status.Code.UNAVAILABLE, callback.failureCause.getCode());

    assertEquals("Not UNAVAILABLE: " + statusCaptor.getValue(),
    clientTransport.ping(callback, MoreExecutors.directExecutor());
        "invalid_authority",
    initTransport();
    private final PipedInputStream inputStream = new PipedInputStream();
    public void goAway(int lastGoodStreamId, ErrorCode errorCode, byte[] debugData)
  private void initTransport() throws Exception {

  }
    assertContainStream(3);
    assertTrue(listener.status.getDescription().startsWith("headers not received before payload"));
        (int) buffer.size());
import static org.junit.Assert.assertSame;


    stream.flush();
      throw exception;
  /**
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
    verify(frameWriter, timeout(TIME_OUT_MS)).ping(eq(false), captor1.capture(), captor2.capture());
    frameHandler().headers(true, true, 3, 0, grpcResponseTrailers(), HeadersMode.HTTP_20_HEADERS);
    assertEquals(1, activeStreamCount());
    assertThat(log.getMessage()).startsWith(Direction.INBOUND + " WINDOW_UPDATE");
import java.io.IOException;

    Buffer buffer = createMessageFrame(fakeMessage);
import io.grpc.Status;
    assertEquals(2, activeStreamCount());
    public Socket createSocket(String s, int i) {

    Runnable connectingCallback = () -> Futures.getUnchecked(delayed);
    assertEquals(NETWORK_ISSUE_MESSAGE, listener2.status.getCause().getMessage());
    stream.request(1);
    frameHandler().data(false, 5, buffer, messageFrameLength - paddingLength,
    assertThat(log.getLevel()).isEqualTo(Level.FINE);

import io.grpc.internal.ClientStream;
    verify(transportListener, timeout(TIME_OUT_MS)).transportTerminated();
  @Test
        tooManyPingsRunnable,
import static org.mockito.Mockito.reset;
  @Test
      return createSocket();
    ClientStream stream2 =
    ClientStream stream2 =
  }
    stream1.start(listener1);
        null);

    initTransport();
  }
    public void rstStream(int streamId, ErrorCode errorCode) throws IOException {}

    // Get more credit so the rest of the data should be sent out.
  }
    MockStreamListener listener = new MockStreamListener();
      }
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
    stream.request(1);
  /**
  public void pendingStreamFailedByGoAway() throws Exception {
            .setTargetAddress(targetAddress)
  }

        .goAway(eq(0), eq(ErrorCode.PROTOCOL_ERROR), any(byte[].class));
    stream.writeMessage(input);
    stream.cancel(Status.CANCELLED);
    assertThat(logs).hasSize(1);
    assertEquals(1, activeStreamCount());
import javax.net.SocketFactory;
    frameHandler().data(false, 3, buffer, (int) buffer.size(),
    // wait until pending frames sent (inOrder doesn't support timeout)
      }
import org.junit.runners.JUnit4;


    shouldHeadersBeFlushed(true);
    }
    frameHandler().settings(false, new Settings());
    assertThat(log.getLevel()).isEqualTo(Level.FINE);
    OkHttpSettingsUtil.set(settings, OkHttpSettingsUtil.INITIAL_WINDOW_SIZE, size);
    frameHandler().data(false, 3,
    verify(transportListener, timeout(TIME_OUT_MS)).transportShutdown(statusCaptor.capture(),
    stream.start(listener);
    // Should still update the connection window even stream 3 is gone.
    ClientStream stream =
  }
    ClientStream stream =


    assertEquals(PROCESSED, listener1.rpcProgress);


    initTransport();
    assertEquals(Status.UNAVAILABLE.getCode(), streamListener.status.getCode());
    verify(transportListener, timeout(TIME_OUT_MS)).transportShutdown(isA(Status.class),
    });

    assertEquals(PROCESSED, listener1.rpcProgress);
        tooManyPingsRunnable,
    assertEquals(65535, settings.getValue().get(7));
  @Test
    frameHandler().data(false, 3, buffer, messageFrameLength - paddingLength,


    @Override
    ExecutorService fixedPoolExecutor = Executors.newFixedThreadPool(1);
    verify(transportListener, timeout(TIME_OUT_MS)).transportTerminated();
    clientTransport.start(listener);
      onReadyCalled = true;

    ClientStream stream3 =
    assertContainStream(3);
import java.net.InetSocketAddress;
    assertEquals(REFUSED, listener2.rpcProgress);
    listener.waitUntilStreamClosed();
    int partiallySentSize = initialOutboundWindowSize - messageLength - HEADER_LENGTH;

    // Receive the message.
        channelBuilder.buildTransportFactory(),
import java.util.ArrayDeque;
    stream.start(listener);
  private void waitForStreamPending(int expected) throws Exception {
import io.grpc.Status.Code;
    log = logs.remove(0);
    frameHandler().data(false, 3, buffer, (int) buffer.size(),
    stream.writeMessage(input);
    InetSocketAddress targetAddress = InetSocketAddress.createUnresolved("theservice", 80);
    final String message = "Hello Server";
  }

    // Decrease initial window size to HEADER_LENGTH, since we've already sent
    channelBuilder.socketFactory(
    clientTransport.start(transportListener);
    public void onSuccess(long roundTripTimeNanos) {
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
    stream.start(listener);

    }
    SettableFuture<Void> delayed = SettableFuture.create();

    assertEquals(REFUSED, listener2.rpcProgress);
    sock.getOutputStream().flush();
    // Empty headers block without correct content type or status
    clientTransport.start(transportListener);
  }
    ClientStream stream2 =
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
    // Receive goAway, max good id is 3.

  public void windowUpdateWithInboundFlowControl() throws Exception {
        "authority",
        if (msg != null) {
      Buffer buffer = createMessageFrame(message + i);
    listener.waitUntilStreamClosed();
    shutdownAndVerify();
    }


    assertEquals(Status.OK, listener.status);

    setMaxConcurrentStreams(1);
    }
  @Test
    shutdownAndVerify();
  private OkHttpClientTransport clientTransport;
    verify(frameWriter, timeout(TIME_OUT_MS)).data(
    assertEquals(Status.INTERNAL.getCode(), listener.status.getCode());
    initTransport();
    int payload1 = captor1.getValue();
    assertEquals(PROCESSED, listener2.rpcProgress);
      .transportExecutor(executor)
    assertThat(logs).hasSize(1);

  public void receiveGoAway() throws Exception {
    private FrameReader frameReader;
    stream.start(listener);
    clientTransport.shutdown(SHUTDOWN_REASON);
        fail("Interrupted while waiting for frame reader to be closed.");
      }
    startTransport(startId, null, true, null, null);
            eq(messageLength + HEADER_LENGTH - partiallySentSize));
    stream.request(1);
  /**
    @Override public void run() {

    initTransport();
    startTransport(
  }
    RuntimeException exception = new RuntimeException("thrown by socket factory");
    frameHandler().data(false, 3, buffer, (int) messageFrameLength,
    stream2.start(listener2);
    InputStream input = new ByteArrayInputStream(new byte[messageLength]);
    @Override
    final AtomicBoolean run = new AtomicBoolean();
    stream.cancel(Status.CANCELLED);
    OkHttpClientStream stream = clientTransport.newStream(

        HEADER_LENGTH + INITIAL_WINDOW_SIZE / 2 + 1);
    Metadata headers;
    listener.waitUntilStreamClosed();
  }

    // And read.
   */
  public void proxy_serverHangs() throws Exception {
    // The rest data should be sent.
  @Test
    }
    MockSocket(MockFrameReader frameReader) {
      return false;
    stream.request(1);
  public void ping() throws Exception {

    verify(transportListener).transportShutdown(isA(Status.class),
    listener.waitUntilStreamClosed();

      verify(frameWriter, timeout(TIME_OUT_MS)).flush();
        listener1.status.getCode());
  }
        null);
  public void transportReady() throws Exception {

    @Override public Socket createSocket() {
    shutdownAndVerify();
    assertNotNull(listener.headers);
    shutdownAndVerify();
    initTransport();

  }
  static class PingCallbackImpl implements ClientTransport.PingCallback {
    assertTrue(run.get());
    TransportStats after = getTransportStats(clientTransport);
    MockStreamListener listener = new MockStreamListener();
    MockStreamListener listener3 = new MockStreamListener();
    ClientStream stream1 =
    assertEquals("4", listener.trailers
          throw new IOException(NETWORK_ISSUE_MESSAGE);
    Buffer sentFrame = capturedBuffer.poll();
        throw new IOException(e);
    }
    assertThat(log.getLevel()).isEqualTo(Level.FINE);
    // By default the method is a Unary call
            tooManyPingsRunnable,

    MockStreamListener listener = new MockStreamListener();
    // Get enough tokens to send the pending message.
        return null;
        InetAddress host, int port, InetAddress localAddress, int localPort) {
    @Override
    stream.writeMessage(input);
    @Override
    frameHandler().goAway(3, ErrorCode.CANCEL, ByteString.EMPTY);
    // 0xFF is never permitted in UTF-8. 0xF0 should have 3 continuations following, and 0x0a isn't
    stream2.cancel(Status.CANCELLED);
    verify(frameWriter, timeout(TIME_OUT_MS)).windowUpdate(0,
    assertThat(log.getMessage()).startsWith(Direction.INBOUND + " RST_STREAM");
    return buffer;
    @Override
    assertEquals(12, input.available());
    // Once we receive enough detail, we cancel the stream. so we should have sent cancel.
import java.util.concurrent.ExecutorService;
    initTransport();
    assertEquals(Status.INTERNAL.getCode(), listener.status.getCode());
    shutdownAndVerify();
    initTransport();
    verify(transportListener).transportReady();
  }
      throw new AssertionError();
    clientTransport.shutdown(SHUTDOWN_REASON);
            clientTransport.newStream(method, new Metadata(),
  @Test
  }
    waitForStreamPending(1);
    waitForStreamPending(1);

    }
    shutdownAndVerify();
    assertContainStream(DEFAULT_START_STREAM_ID + 2);
        "userAgent",

    @Override
  }
    MockStreamListener listener = new MockStreamListener();

  public void shutdownNow_streamListenerRpcProgress() throws Exception {
}
    assertFalse(stream.isReady());
    MockStreamListener listener = new MockStreamListener();
      return delegate.getOutputStream();
    if (waitingForConnected) {
    assertTrue(listener.isOnReadyCalled());


  public void readStatus() throws Exception {
                    CallOptions.DEFAULT.withAuthority("some-authority"), tracers);
                    CallOptions.DEFAULT.withAuthority("some-authority"), tracers);
import org.mockito.ArgumentCaptor;
    assertEquals(1, activeStreamCount());
    shutdownAndVerify();
  }
    setMaxConcurrentStreams(2);
  }

package io.grpc.okhttp;
    assertTrue("Status didn't contain error text: " + statusCaptor.getValue(),
    verifyNoInteractions(transportListener);
  @Test
    initTransport();
    @Override
    @SuppressWarnings("WaitNotInLoop")
      public void run() {
    }
    int messageLength =
import com.google.common.base.Preconditions;
    initTransport();
        any(DisconnectError.class));
    MockStreamListener listener2 = new MockStreamListener();
  @Test
    ServerSocket serverSocket = new ServerSocket(0);
    @Override
    shouldHeadersBeFlushed(false);
    public void messagesAvailable(MessageProducer producer) {
  private static final String NETWORK_ISSUE_MESSAGE = "network issue";
    final int numMessages = 10;
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);

    // Get more credit so the rest of the data should be sent out.
import java.util.ArrayList;
    clientTransport.start(transportListener);
    shutdownAndVerify();
    assertThat(log.getLevel()).isEqualTo(Level.FINE);
        false, null, null);
    listener.waitUntilStreamClosed();
    frameHandler().goAway(3, ErrorCode.CANCEL, ByteString.EMPTY);
    verify(transportListener, timeout(TIME_OUT_MS)).transportTerminated();
    stream2.start(listener2);

    @Override
      }
    CountDownLatch closed = new CountDownLatch(1);
  }
            .data(eq(false), eq(3), any(Buffer.class), eq(partiallySentSize));
        return br.readLine();
      new ClientStreamTracer() {}

    public void synReply(boolean outFinished, int streamId, List<Header> headerBlock)
import javax.net.ssl.SSLSession;

        .synStream(eq(false), eq(false), eq(3), eq(0), eq(expectedHeaders));
    final String sentMessage = "Should I also go away?";
    verify(frameWriter, timeout(TIME_OUT_MS)).data(
    // New stream should be failed.
    // Trigger the failure by a trailer.
    Status status = statusCaptor.getValue();
    InputStream input = new ByteArrayInputStream(new byte[messageLength]);
    logger.addHandler(handler);
    assertThat(data.substring(data.indexOf("bytes="), data.indexOf("..."))).hasLength(64 * 2 + 6);
    getStream(3).cancel(Status.DEADLINE_EXCEEDED);
    public boolean getNeedClientAuth() {
    Status status = statusCaptor.getValue();
  private static class RuntimeExceptionThrowingSocketFactory extends SocketFactory {
    frameHandler().ping(true, payload1, payload2 - 1);

    Buffer sentFrame = capturedBuffer.poll();
        false, null, null);

    InputStream input = new ByteArrayInputStream(new byte[messageLength]);



    verify(frameWriter, timeout(TIME_OUT_MS)).windowUpdate(eq(3), eq(messageFrameLength));
    assertContainStream(DEFAULT_START_STREAM_ID);
  public void ping_failsWhenTransportShutdown() throws Exception {
  }
    clientTransport.shutdownNow(Status.INTERNAL);
    frameHandler().data(false, 3, buffer, (int) buffer.size(),
    final MockFrameReader frameReader;
    channelBuilder.flowControlWindow(65535);
    verify(frameWriter, timeout(TIME_OUT_MS)).synStream(
    final MockStreamListener listener1 = new MockStreamListener();

        fail("Failed waiting stream to be closed.");

      // which will eventually close the socket.
                              HostnameVerifier hostnameVerifier) throws Exception {


      nextResults.add(Result.THROW_ERROR);

    shutdownAndVerify();
    verify(frameWriter, timeout(TIME_OUT_MS).times(2))

        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
    assertNewStreamFail();
    frameHandler().ping(true, payload1, payload2);


        try {
import org.junit.runner.RunWith;
  @Test
    InetSocketAddress address = InetSocketAddress.createUnresolved("hostname", 31415);
    }
    int duration = TIME_OUT_MS / 10;
import org.junit.Test;
    RuntimeException exception;
    final MockStreamListener listener2 = new MockStreamListener();
    final String message = "Hello Client";
    initTransport();
    int payload2 = captor2.getValue();
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
  }
    }
    int messageLength = 100000;

        return nanoTime;
  @Test
            (hostname, session) -> true, true);
    @Override
    clientTransport.shutdown(SHUTDOWN_REASON);
    shutdownAndVerify();
  @Test
      this.frameReader = frameReader;
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
    // ping failed on error
    @Override public FrameReader newReader(BufferedSource source, boolean client) {
    initTransport();
 *
    }
    verify(frameWriter, timeout(TIME_OUT_MS)).rstStream(eq(3), eq(ErrorCode.CANCEL));
    MockStreamListener listener = new MockStreamListener();
  private static class MockFrameReader implements FrameReader {
        false, false, startId, 0, grpcResponseHeaders(), HeadersMode.HTTP_20_HEADERS);
  @Test
    assertThat(log.getLevel()).isEqualTo(Level.FINE);
    assertThat(log.getLevel()).isEqualTo(Level.FINE);
    assertTrue("Status didn't contain error description: " + statusCaptor.getValue(),
    boolean isOnReadyCalled() {

    return ImmutableList.of(
    @Override public Socket createSocket(String host, int port) {
    MockStreamListener listener = new MockStreamListener();
  @Test

    ArgumentCaptor<Settings> settings = ArgumentCaptor.forClass(Settings.class);

  public void maxMessageSizeShouldBeEnforced() throws Exception {

        String host, int port, InetAddress localHost, int localPort) {
    stream.start(listener);
      try {
    assertEquals(INITIAL_WINDOW_SIZE, stats.localFlowControlWindow);
    // a continuation.
  public void receiveResetNoError() throws Exception {
      return new String[0];

        if (!closed.await(TIME_OUT_MS, TimeUnit.MILLISECONDS)) {
    frameHandler().headers(false, false, 3, 0, grpcResponseHeaders(), HeadersMode.HTTP_20_HEADERS);
    assertContainStream(3);

    assertSame(exception, status.getCause());
  public void transportTracer_windowSizeDefault() throws Exception {
    reset(frameWriter);
    }
    setInitialWindowSize(initialOutboundWindowSize);
        HttpConnectProxiedSocketAddress.newBuilder()
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
      this.frameWriter = frameWriter;
  @Test
    ArrayList<String> messages = new ArrayList<>();
    listener1.waitUntilStreamClosed();
  }
    private Socket socket;

  public void serverStreamingHeadersShouldNotBeFlushed() throws Exception {
        "hostname",
  private ExecutorService executor = Executors.newCachedThreadPool();
    public void ping(boolean ack, int payload1, int payload2) throws IOException {}
    @Override
import okio.ByteString;
  @Test
    public String[] getSupportedCipherSuites() {
    MockSslSocket(Socket socket) {
    callback = new PingCallbackImpl();
          throws Exception {
    assertThat(log.getLevel()).isEqualTo(Level.FINE);
    initTransport();
import io.grpc.HttpConnectProxiedSocketAddress;
  private static class MockFrameWriter implements FrameWriter {

        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
 */
import io.grpc.internal.ManagedClientTransport;
  }
        channelBuilder.buildTransportFactory(),
      }
    public void headersRead(Metadata headers) {
    frameHandler().settings(false, settings);
  }
    waitForStreamPending(1);
        false,
    }


    frameHandler().data(false, 3, buffer, messageFrameLength, messageFrameLength);
    stream.start(listener);
  }
    frameHandler().headers(true, true, 3, 0, grpcResponseTrailers(), HeadersMode.HTTP_20_HEADERS);
    @Override
    // Avoid connection flow control.
    public void settings(Settings okHttpSettings) throws IOException {}


            .setTargetAddress(targetAddress)
        (int) buffer.size());
        "authority",
    // Let the second message out.
    verify(frameWriter, timeout(TIME_OUT_MS)).rstStream(eq(startId), eq(ErrorCode.CANCEL));

    initTransport();
  }
    public void onReady() {
  private static Buffer createMessageFrame(String message) {
        run.set(true);
    log = logs.remove(0);
        (int) buffer.size());
    startTransport(3, null, true, "fakeUserAgent", null);
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
    frameHandler().goAway(0, ErrorCode.ENHANCE_YOUR_CALM, ByteString.encodeUtf8("too_many_pings"));
    MockStreamListener listener = new MockStreamListener();
  }
    assertNull(listener1.rpcProgress);
    final MockStreamListener listener1 = new MockStreamListener();
    public String[] getEnabledProtocols() {
    void throwIoExceptionForNextFrame() {

    long messageFrameLength = buffer.size();


    assertEquals(Status.UNAVAILABLE.getCode(), status.getCode());
        status.getDescription().contains(errorText));
    shutdownAndVerify();
      }
      public long read() {


    assertTrue(stream.isReady());
    shutdownAndVerify();
    }
    stream.writeMessage(input);
        1000, 1000);
    frameHandler().rstStream(3, ErrorCode.CANCEL);
    }
    verify(transportListener, timeout(TIME_OUT_MS)).transportShutdown(isA(Status.class),
    // Write another two messages, still be queued.
      this.frameReader = null;
  @Mock
import io.grpc.CallOptions;
      // Sets a socket to close. Some tests assumes that FrameWriter will close underlying sink
        null);
    stream.start(listener);
        } catch (IOException e) {
    }
    stream.request(1);
    setInitialWindowSize(HEADER_LENGTH + 10);
      } catch (IOException ex) {
import com.google.common.collect.ImmutableList;


    verify(frameWriter, timeout(TIME_OUT_MS))
    @Override
    }
    MockStreamListener listener = new MockStreamListener();
      .usePlaintext()
        throws IOException {}


      this.socket = null;

    // Stream 1 receives a message
    PingCallbackImpl callback = new PingCallbackImpl();
    stream.start(listener);

  }
import static io.grpc.okhttp.Headers.HTTP_SCHEME_HEADER;
    verify(frameWriter, timeout(TIME_OUT_MS))
    MockStreamListener listener = new MockStreamListener();
 * Tests for {@link OkHttpClientTransport}.
    ClientStream stream =
    listener3.waitUntilStreamClosed();
    stream.flush();
    }
    assertThat(logs).hasSize(1);
    frameHandler().windowUpdate(0, HEADER_LENGTH + 20);
    }
    ClientStream stream =

        eq(messageLength + HEADER_LENGTH - partiallySentSize));

        .data(eq(false), eq(3), any(Buffer.class), eq(12 + HEADER_LENGTH));
    // This should kill the connection, since we never created stream 5.
    shutdownAndVerify();
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
  @Test
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
      throw new RuntimeException(e);
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
  }

    MockStreamListener listener1 = new MockStreamListener();

    PingCallbackImpl callback2 = new PingCallbackImpl();
    clientTransport.shutdown(SHUTDOWN_REASON);
    waitForStreamPending(2);
    log = logs.remove(0);
    clientTransport.start(transportListener);
    clientTransport.shutdown(SHUTDOWN_REASON);
import java.io.PipedOutputStream;
    assertEquals(1, listener1.messages.size());
    assertContainStream(DEFAULT_START_STREAM_ID + 2);
import com.google.common.base.Supplier;
    stream.flush();
    frameHandler().windowUpdate(0, initialOutboundWindowSize);
    frameHandler().settings(false, settings);
  @Test
      @Override
  private static Buffer createMessageFrame(byte[] message) {
    MockStreamListener listener = new MockStreamListener();
    clientTransport.start(transportListener);
  public void streamIdExhausted() throws Exception {
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
    // Should only send window update for the connection.
    listener1.waitUntilStreamClosed();
    ClientStream stream =
    listener2.waitUntilStreamClosed();
  }
    final MockStreamListener listener2 = new MockStreamListener();
    listener1.waitUntilStreamClosed();
            null);
        (int) buffer.size());
    public MockFrameWriter(Socket socket, Queue<Buffer> capturedBuffer) {
  }
        any(DisconnectError.class));
      return frameWriter;
    stream2.request(2);

    assertThat(log.getMessage()).startsWith(Direction.OUTBOUND + " SETTINGS: ack=true");
    log = logs.remove(0);
    verify(frameWriter, timeout(TIME_OUT_MS))
    assertEquals(1, getTransportStats(clientTransport).keepAlivesSent);
    assertEquals(Status.CANCELLED.getCode(), listener2.status.getCode());
    Socket sock = serverSocket.accept();

        // Adding Content-Type and :status for testing responses with only a single HEADERS frame.
    public void onFailure(Status cause) {
  @Test
            DEFAULT_START_STREAM_ID, null, true, null,
    public void ackSettings(Settings peerSettings) throws IOException {}
    assertEquals(Status.UNAVAILABLE.getCode(), listener.status.getCode());
    return clientTransport.getActiveStreams().length;
    log = logs.remove(0);
    }
    listener.waitUntilStreamClosed();
  private List<Header> grpcResponseTrailers() {
  }
    }
    verify(frameWriter, timeout(TIME_OUT_MS))
    assertEquals(0, activeStreamCount());
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
    clientTransport = new OkHttpClientTransport(
    @Override
      RETURN_FALSE,
    @Override public Socket createSocket(InetAddress host, int port) {
    stream.flush();

    setMaxConcurrentStreams(1);
  public void testClientHandlerFrameLogger() throws Exception {
    Buffer buffer = createMessageFrame(fakeMessage, paddingLength);
  private void setMaxConcurrentStreams(int num) throws Exception {
    channelBuilder.transportExecutor(fixedPoolExecutor);
    MockStreamListener listener2 = new MockStreamListener();
    verify(transportListener, timeout(TIME_OUT_MS)).transportTerminated();
    verify(frameWriter, timeout(TIME_OUT_MS)).rstStream(eq(3), eq(ErrorCode.CANCEL));
  private static final Logger logger = Logger.getLogger(OkHttpClientTransport.class.getName());
  private void shutdownAndVerify() {
import org.mockito.junit.MockitoJUnit;

    for (int i = 0; i < numMessages; i++) {
  private static final int INITIAL_WINDOW_SIZE = 65535;
import java.io.InputStream;
  }
    stream.start(listener);
import io.grpc.InternalInstrumented;
  }

      return socket;
    assertEquals("CONNECT theservice:80 HTTP/1.1", reader.readLine());

        listener.status.getDescription());
  }
    shutdownAndVerify();
    // Receives the second message after be cancelled.
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
    startTransport(
    input = new ByteArrayInputStream(new byte[messageLength]);
    setInitialWindowSize(0);

    shutdownAndVerify();
    listener.waitUntilStreamClosed();
        channelBuilder.buildTransportFactory(),
    verify(frameWriter, timeout(TIME_OUT_MS)).windowUpdate(
  }
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();

        stopwatchSupplier,

  @Test
    verify(frameWriter, timeout(TIME_OUT_MS))
    method = method.toBuilder().setType(MethodType.CLIENT_STREAMING).build();

        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);

        any(DisconnectError.class));
    log = logs.remove(0);
        (int) buffer.size());

    public synchronized void close() throws IOException {
    frameHandler().rstStream(DEFAULT_START_STREAM_ID + 2, ErrorCode.REFUSED_STREAM);

  }
  public void includeInitialWindowSizeInFirstSettings() throws Exception {
    @Override
    void nextFrameAtEndOfStream() {
    private final PipedOutputStream outputStream = new PipedOutputStream();
    listener2.waitUntilStreamClosed();
    long roundTripTime;
    shutdownAndVerify();
    assertEquals("Not UNAVAILABLE: " + statusCaptor.getValue(),
    listener1.waitUntilStreamClosed();
    final String message = "Hello Server";
      Preconditions.checkNotNull(this.frameReader, "frameReader");
  public void writeMessage() throws Exception {
    // It should ack the settings, then send remaining message.

        int associatedStreamId, List<Header> headerBlock) throws IOException {}
    stream.start(listener);
    Buffer buffer = createMessageFrame(receivedMessage);
  private static final int TIME_OUT_MS = 2000;
    stream.start(listener);
    }

    verify(transportListener, timeout(TIME_OUT_MS)).transportTerminated();
  @Test
    ClientStream stream1 =
    InputStream input = new ByteArrayInputStream(sentMessage.getBytes(UTF_8));
    stream.cancel(Status.CANCELLED);
import io.grpc.okhttp.internal.framed.FrameWriter;
 *
  @Test
  @Test
  };
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
    clientTransport = new OkHttpClientTransport(
    stream2.start(listener2);
    assertContainStream(3);
    assertEquals(message, listener.messages.get(0));
    public boolean nextFrame(FrameReader.Handler handler) throws IOException {
    shutdownAndVerify();
            .setProxyAddress(new InetSocketAddress("localhost", serverSocket.getLocalPort()))
    // add'l ping will be added as listener to outstanding operation
  public void windowUpdate() throws Exception {
    assertEquals(Status.Code.UNAVAILABLE, callback.failureCause.getCode());
    MockStreamListener listener = new MockStreamListener();
    initTransport();
    ClientStream stream =
        clientTransport.newStream(method, new Metadata(), CallOptions.DEFAULT, tracers);
    assertEquals(Code.RESOURCE_EXHAUSTED, listener.status.getCode());
    assertEquals(MISCARRIED, listener3.rpcProgress);
  private static final HttpConnectProxiedSocketAddress NO_PROXY = null;
    initTransport();
        .data(anyBoolean(), anyInt(), any(Buffer.class), anyInt());
    ArgumentCaptor<Integer> captor2 = ArgumentCaptor.forClass(int.class);
