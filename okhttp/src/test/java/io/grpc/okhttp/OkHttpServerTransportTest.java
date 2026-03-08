      metadata.put(
    clientFrameWriter.flush();
    responseHeaders.addAll(extraHeaders);
    sink.writeByte((length >>> 16 ) & 0xff);
        eq((int) responseDataFrame.size()));
        }
    pingPong();
    assertThat(streamListener.headers.get(
    Buffer requestMessageFrame = createMessageFrame("Hello server");
    verifyHttpError(streamId, httpCode, grpcCode, errorDescription, Collections.emptyList());
  }

    clientFrameWriter.flush();
    clientFrameWriter.flush();
    assertThat(stats.data.messagesSent).isEqualTo(1);
  }
    List<Header> headers = Arrays.asList(
    verify(clientDataFrames).data(false, 1, responseDataFrame);
    public void halfClosed() {
  }
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isFalse();
  private static final int INITIAL_WINDOW_SIZE = 65535;
      try {
        HTTP_SCHEME_HEADER,
        METHOD_HEADER,
    pingPong();
    shutdownAndTerminate(/*lastStreamId=*/ 1);
    initTransport();
    Deque<MockStreamListener> newStreams = new ArrayDeque<>();
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isFalse();

    return metadata;
    assertThat(streamListener.method).isEqualTo("com.example/SimpleService.doit");

 * limitations under the License.
    clientFrameWriter.connectionPreface();
import io.grpc.okhttp.internal.framed.FrameReader;
        METHOD_HEADER,
        METHOD_HEADER,
    clientFrameWriter.flush();

    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
    clientFrameWriter.ping(true, 0, 0x1111);
        CONTENT_TYPE_HEADER,
    clientFrameWriter.headers(1, Arrays.asList(
        HTTP_SCHEME_HEADER,
        new Header(Header.TARGET_AUTHORITY, "example.com:80"),
        HTTP_SCHEME_HEADER,
      .scheduledExecutorService(fakeClock.getScheduledExecutorService())
        METHOD_HEADER,
        @Override public void execute(Runnable runnable) {
    verify(clientFramesRead).rstStream(eq(1), eq(ErrorCode.FLOW_CONTROL_ERROR));
    pingPong();
    clientFrameWriter.headers(1, Arrays.asList(
  @Test
import org.junit.rules.Timeout;
        new Header("host", "example.com:80")));
    handshake();
    serverTransport.shutdown();
    verifyGracefulShutdown(lastStreamId);
        TE_HEADER));
        new Header(Header.TARGET_AUTHORITY, "example.com:80"),
    shutdownAndTerminate(/*lastStreamId=*/ 1);
    shutdownAndTerminate(/*lastStreamId=*/ 1);
                                 int paddingLength) throws IOException {
    verify(clientFramesRead).goAway(
  @Test
    pingPong();
        CONTENT_TYPE_HEADER,

        new Header(Header.TARGET_AUTHORITY, "example.com:80"),

        throw new RuntimeException(ex);
    initTransport();
      assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
    sink.writeByte((length >>> 8 ) & 0xff);
        new Header(Header.TARGET_PATH, "/com.example/SimpleService.doit"),
  @Test
    verifyHttpError(1, 415, Status.Code.INTERNAL, "Content-Type is missing or duplicated");
import java.util.concurrent.TimeUnit;
    clientFrameWriter.ackSettings(settingsCaptor.getValue());
    pingPong();
    initTransport();
    initTransport();

    List<Header> responseHeaders = Arrays.asList(
    handshake();
  public void closeDuringHttp2Preface() throws Exception {
        extraHeaders);
import org.mockito.ArgumentCaptor;
    verify(clientFramesRead).windowUpdate(1, expectedConsumed * 2 + 10);
  private void shutdownAndTerminate(int lastStreamId) throws IOException {
    assertThat(streamListener.messages.pop()).isEqualTo("Hello server");
    serverTransport.shutdown();
  public void maxConcurrentCallsPerConnection_failsWithRst() throws Exception {
    }
    serverTransport.shutdown();
        new Header(Header.TARGET_PATH, "/com.example/SimpleService.doit"),

    verify(clientFramesRead).goAway(
      stream.setListener(streamListener);
    handshake();

        HTTP_SCHEME_HEADER,
        new Header(Header.TARGET_AUTHORITY, "example.com:80"),
    initTransport();
        HTTP_SCHEME_HEADER,
        new Header(Header.TARGET_AUTHORITY, "example.com:80"),
  private void verifyHttpError(
  @Test

      largeString.append(
    pingPong();
    verify(transportListener, timeout(TIME_OUT_MS)).transportTerminated();
  @Test
    handshake();
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
  }
        TE_HEADER);

    initTransport();
  @Test
        CONTENT_TYPE_HEADER,
          Socket server = serverFuture.get();
  public void keepAliveEnforcer_noticesActive() throws Exception {
    pingPong();
    }
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
        eq(ByteString.encodeString("too_many_pings", GrpcUtil.US_ASCII)));
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isFalse();
    public void closed(Status status) {
    clientFrameWriter.headers(1, Arrays.asList(
    handshake();

    }
    clientFrameWriter.data(false, 1, requestMessageFrame, (int) requestMessageFrame.size());
        CONTENT_TYPE_HEADER,
    initTransport();
    int maxConcurrentCallsPerConnection = 1;
    verify(clientFramesRead).windowUpdate(0, expectedConsumed * 2 + 10);
  }
    clientFrameWriter.flush();
      })
  public void pushPromise_failsWithGoAway() throws Exception {

        new Header("content-type", "text/plain; charset=utf-8"),
    ArgumentCaptor<Settings> settingsCaptor = ArgumentCaptor.forClass(Settings.class);

  public void connectionHeader_failsWithRst() throws Exception {

        CONTENT_TYPE_HEADER,
    int bufferLengthWithPadding = (int) buffer.size();

    List<Header> responseTrailers = Arrays.asList(
    verify(clientFramesRead)
    verify(clientFramesRead).ping(false, 0, 0x1111);
    verify(clientDataFrames).data(true, 1, responseDataFrame);
          throw new RuntimeException(ex);
    verifyHttpError(1, 405, Status.Code.INTERNAL, "HTTP Method is not supported: GET",
  @Test
        CONTENT_TYPE_HEADER,
    handshake();
    List<Header> responseHeaders = Arrays.asList(
    clientFrameWriter.headers(1, Arrays.asList(
  private final FrameReader.Handler clientFramesRead = mock(FrameReader.Handler.class);
    assertThat(streamListener.status).isNotNull();
        TE_HEADER));
        CONTENT_TYPE_HEADER,
    serverTransport = new OkHttpServerTransport(
    pingPong();
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
          String msg = getContent(inputStream);
      } catch (IOException ex) {
  @Test
    clientFrameWriter.rstStream(3, ErrorCode.CANCEL);
    handshake();
  public void invalidPseudoHeader_failsWithRst() throws Exception {
        HTTP_SCHEME_HEADER,
  }
        new Header(Header.TARGET_PATH, "/com.example/SimpleService.doit"),
      while ((inputStream = producer.next()) != null) {
import static org.mockito.Mockito.doAnswer;
        new Header(Header.TARGET_AUTHORITY, "example.com:80"),

        TE_HEADER,
        CONTENT_TYPE_HEADER,

  private final BufferedSink clientWriterSink = Okio.buffer(
        new Header("user-data", "best data"));
  @Test
    serverBuilder.permitKeepAliveTime(1, TimeUnit.HOURS)
  @Test
    try {

  }
    verify(clientDataFrames).data(false, 1, responseMessageFrame);
    Buffer requestMessageFrame = createMessageFrame("Nope");
    initTransport();
    }).when(handshakerSocketFactory).handshake(any(Socket.class), any(Attributes.class));
    handshake();
      MockStreamListener streamListener = new MockStreamListener(stream, method, headers);
    initTransport();

    initTransport();
        new Header("allow", "POST"));
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
        new Header(Header.TARGET_PATH, "/com.example/SimpleService.doit"),
  }
    for (int i = 0; i < 10; i++) {
  private ServerTransportListener transportListener
        TE_HEADER));
    clientFrameWriter.headers(1, new ArrayList<>(headers));
        0, ErrorCode.INTERNAL_ERROR,

 * Copyright 2022 The gRPC Authors
import java.util.Collections;
        .headers(false, false, 1, -1, responseHeaders, HeadersMode.HTTP_20_HEADERS);
    clientFrameWriter.flush();

    verify(clientFramesRead).goAway(
    streamListener.stream.close(Status.OK, new Metadata());

        new OkHttpServerTransport.Config(serverBuilder, Arrays.asList()),

    List<Header> responseHeaders = Arrays.asList(

        METHOD_HEADER,
    clientFrameWriter.data(true, 0, requestMessageFrame, (int) requestMessageFrame.size());
import java.util.Deque;
  }
        HTTP_SCHEME_HEADER,
        CONTENT_TYPE_HEADER,
    initTransport();
    shutdownAndTerminate(/*lastStreamId=*/ 1);
    verify(clientFramesRead).data(
    public void messagesAvailable(MessageProducer producer) {
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
        new Header("some-client-sent-trailer", "trailer-value")));
  private static class MockStreamListener implements ServerStreamListener {
    clientFrameWriter.headers(1, Arrays.asList(
        CONTENT_TYPE_HEADER,
    assertThat(streamListener.stream.getAuthority()).isEqualTo("example.com:80");
    verify(transportListener, never()).transportReady(any(Attributes.class));
    streamListener.stream.writeMessage(new ByteArrayInputStream("Howdy client".getBytes(UTF_8)));
  }
    assertThat(stats.data.streamsStarted).isEqualTo(0);
      try {
  private final ExecutorService threadPool = Executors.newCachedThreadPool();
    assertThat(streamListener.status.getCode()).isNotEqualTo(Status.Code.OK);
    assertThat(streamListener.messages.pop()).isEqualTo("Hello server");
    pingPong();

    @Override
  public void missingSchemeHeader_failsWithRst() throws Exception {
  public void authorityAndHost_usesAuthority() throws Exception {
    clientFrameWriter.synStream(true, false, 1, -1, Arrays.asList(
    handshake();
    initTransport();
    verify(transportListener, never()).transportReady(any(Attributes.class));
  @Test
    verify(clientFramesRead).rstStream(1, ErrorCode.PROTOCOL_ERROR);
      throws IOException {
    initTransport();
    serverBuilder.flowControlWindow(100);
    pingPong();
  public void dataForStream0_failsWithGoAway() throws Exception {
    verifyGracefulShutdown(1);
    clientFrameWriter.headers(1, Arrays.asList(
import okio.ByteString;
    initTransport();

        METHOD_HEADER,

    clientFrameWriter.headers(1, Arrays.asList(
    verify(transportListener, never()).transportReady(any(Attributes.class));
  }
  public void windowUpdate() throws Exception {
 *
    clientFrameWriter.flush();
    clientFrameWriter.data(true, 1, requestMessageFrame, (int) requestMessageFrame.size());
    shutdownAndTerminate(/*lastStreamId=*/ 1);
  @Test
    verify(transportListener, timeout(TIME_OUT_MS)).transportTerminated();
        anyInt());
import static org.mockito.ArgumentMatchers.any;

    assertThat(streamListener.stream.getAuthority()).isEqualTo("example.com:80");
  private final DataFrameHandler clientDataFrames = mock(DataFrameHandler.class);
    } finally {
        TE_HEADER,
    shutdownAndTerminate(/*lastStreamId=*/ 1);
        new Header("grpc-status", "" + Status.Code.INTERNAL.value()),
  @Test
        HTTP_SCHEME_HEADER,
      return attributes;
      }
  public void startThenClientDisconnect() throws Exception {
        .permitKeepAliveWithoutCalls(false);
  public void tearDown() throws Exception {

    List<Header> responseTrailers = Arrays.asList(
  }
        TE_HEADER));
        new Header(Header.TARGET_AUTHORITY, "example.com:80"),

  private Metadata metadata(String... keysAndValues) {
    clientFrameWriter.flush();

  private void pingPong() throws IOException {
  @Test
    shutdownAndTerminate(0);

    clientFrameWriter.flush();
import io.grpc.internal.GrpcUtil;

        CONTENT_TYPE_HEADER,
    shutdownAndTerminate(/*lastStreamId=*/ 1);

  public void noSettingsDuringHttp2Handshake() throws Exception {
    verify(transportListener, timeout(TIME_OUT_MS)).transportTerminated();


    verify(clientFramesRead).rstStream(1, ErrorCode.PROTOCOL_ERROR);
        new Header(Header.TARGET_AUTHORITY, "example.com:80"),

          Socket client = new Socket();

    handshake();
  private int pingPongId = 0;

  }

    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isFalse();
  private final SocketPair socketPair = SocketPair.create(threadPool);
      Okio.sink(socketPair.getClientOutputStream()));
    }).when(handshakerSocketFactory).handshake(any(Socket.class), any(Attributes.class));
    assertThat(streamListener.status.getCode()).isNotEqualTo(Status.Code.OK);
  public void nonAbsolutePath_failsWith404() throws Exception {
    shutdownAndTerminate(/*lastStreamId=*/ 1);
    fakeClock.forwardNanos(TimeUnit.SECONDS.toNanos(6)); // > 1.1 * 5
          if (runnable instanceof OkHttpServerTransport.FrameHandler) {

  }


import com.google.common.collect.Lists;
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
    MockStreamListener streamListener = mockTransportListener.newStreams.pop();
import java.util.concurrent.Future;
    initTransport();

        TE_HEADER));
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();

      }
        return client.getInputStream();
        new Header("host", "example2.com:8080"),
    verify(transportListener, timeout(TIME_OUT_MS)).transportTerminated();
    verify(transportListener, timeout(TIME_OUT_MS)).transportTerminated();


        }
          }
  }
  }
        new Header(Header.TARGET_AUTHORITY, "example.com:80"),
    pingPong();
    verify(transportListener, timeout(TIME_OUT_MS)).transportTerminated();
      bufferLengthWithPadding += paddingLength;
    clientFrameWriter.headers(1, Arrays.asList(

    serverBuilder.permitKeepAliveTime(0, TimeUnit.SECONDS)
    Metadata metadata = new Metadata();
    initTransport();
    serverBuilder.maxConnectionAge(5, TimeUnit.SECONDS)
    initTransport();
    }
    String message = "Hello Server Pad Me!"; // length = 20, add buffer length = 5
      clientFrameWriter.ping(true, serverPingId, 0);
 *
    clientFrameWriter.flush();
    public SocketPair(Socket client, Socket server) {
    clientFrameWriter.headers(1, Arrays.asList(

    pingPong();
    MockStreamListener streamListener = mockTransportListener.newStreams.pop();
    clientFrameWriter.headers(1, Arrays.asList(
        new Header(Header.TARGET_PATH, "/com.example/SimpleService.doit"),
    verify(clientFramesRead).rstStream(1, ErrorCode.PROTOCOL_ERROR);
        0, ErrorCode.PROTOCOL_ERROR,
        Metadata.Key.of("Some-Metadata", Metadata.ASCII_STRING_MARSHALLER)))
    clientFrameWriter.headers(1, Arrays.asList(
    verifyHttpError(

    verify(clientFramesRead)
    sink.writeByte(flag & 0xff);
        new Header("host", "example.com:80")));

            // Writing is buffered in the PipeSocket, so AsyncSinc can be executed immediately
  }
        ByteString.encodeString("too_many_pings", GrpcUtil.US_ASCII));
import io.grpc.okhttp.internal.framed.ErrorCode;
    initTransport();
  public void headersInMiddleOfRequest_failsWithRst() throws Exception {
  @Test
  @Test
      socketPair.server.close();
}
    List<Header> responseHeaders = Lists.newArrayList(
      int streamId, int httpCode, Status.Code grpcCode, String errorDescription) throws Exception {
    streamListener.stream.writeMessage(new ByteArrayInputStream("Howdy client".getBytes(UTF_8)));
    verify(clientFramesRead).goAway(0, ErrorCode.ENHANCE_YOUR_CALM,
  }
        HTTP_SCHEME_HEADER,
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
import org.junit.After;
        METHOD_HEADER,
    shutdownAndTerminate(/*lastStreamId=*/ 1);

    verify(clientFramesRead).goAway(0, ErrorCode.ENHANCE_YOUR_CALM,
import org.junit.runners.JUnit4;

    handshake();

    verify(clientFramesRead).windowUpdate(0, expectedConsumed  + 40);
import static io.grpc.okhttp.Headers.CONTENT_TYPE_HEADER;
    verify(clientFramesRead).rstStream(1, ErrorCode.PROTOCOL_ERROR);
  @Test
        CONTENT_TYPE_HEADER));
import java.net.ServerSocket;
    clientFrameWriter.rstStream(1, ErrorCode.CANCEL);
        new Header(Header.TARGET_PATH, "/com.example/SimpleService.doit"),
        new Header(Header.TARGET_PATH, "/com.example/SimpleService.doit"),
  @Test
import com.google.common.io.ByteStreams;
    serverBuilder.permitKeepAliveTime(1, TimeUnit.HOURS)
        1, 400, Status.Code.INTERNAL, "Multiple host headers disallowed. RFC7230 section 5.4");
import java.util.Arrays;
    shutdownAndTerminate(/*lastStreamId=*/ 1);
    assertThat(streamListener.method).isEqualTo("com.example/SimpleService.doit");
        new Header("connection", "content-type"),
    handshake();
      Buffer buf = new Buffer();
  public void clientCloseDuringHandshake() throws Exception {
    clientFrameWriter.headers(1, Arrays.asList(

        TE_HEADER));
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
    verify(transportListener, never()).transportTerminated();
      streamListener.stream.flush();
  public void activeRpc_delaysShutdownTermination() throws Exception {

    handshake();
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
    assertThat(streamListener.stream.getAuthority()).isEqualTo("example.com:80");
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
        new Header(Header.TARGET_AUTHORITY, "example.com:80"),
        new Header("end-metadata", "bye"),
    initTransport();
      .maxConnectionIdle(MAX_CONNECTION_IDLE, TimeUnit.NANOSECONDS)
        new Header(Header.TARGET_AUTHORITY, "example.com:80"),
      char[] value = new char[paddingLength - 1];

    shutdownAndTerminate(/*lastStreamId=*/ 1);
    shutdownAndTerminate(/*lastStreamId=*/ 1);
    handshake();
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
    for (int i = 0; i < 100; i++) {
        ByteString.encodeString("too_many_pings", GrpcUtil.US_ASCII));
    handshake();

import okio.BufferedSink;
    clientFrameWriter.flush();
    buffer.writeInt(message.length);



    assertThat(stats.data.streamsFailed).isEqualTo(0);
      this.server = server;
@RunWith(JUnit4.class)
  }

        TE_HEADER));

  }
    clientFrameWriter.rstStream(1, ErrorCode.CANCEL);
        ByteString.encodeUtf8("Clients cannot open even numbered streams. RFC7540 section 5.1.1"));
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
    verify(clientFramesRead).goAway(0, ErrorCode.ENHANCE_YOUR_CALM,
    assertThat(streamListener.halfClosedCalled).isTrue();

 * you may not use this file except in compliance with the License.
  }
    clientFrameWriter.flush();
    verify(clientDataFrames).data(true, streamId, responseDataFrame);
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
    handshake();
    handshake();
  public void channelzStats() throws Exception {
  }
  @Test

  }
  @Test
        CONTENT_TYPE_HEADER,

    initTransport();
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
  public void dataForEvenStream_failsWithGoAway() throws Exception {
        CONTENT_TYPE_HEADER,
    writeDataDirectly(clientWriterSink, FLAG_PADDED | FLAG_END_STREAM, 3, message, 40);
import io.grpc.internal.ServerStream;
  public void httpGet_failsWith405() throws Exception {
        new Header(Header.TARGET_PATH, "/com.example/SimpleService.doit"),
          return new SocketPair(client, server);
      int serverPingId = 0xDEAD + i;
import static org.mockito.ArgumentMatchers.eq;
    clientFrameWriter.headers(1, Arrays.asList(
  }
    assertThat(serverTransport.getActiveStreams().length).isEqualTo(1);
        TE_HEADER,
    final List<Header> headers = Arrays.asList(

  private static class MockServerTransportListener implements ServerTransportListener {
import io.grpc.InternalChannelz.SocketStats;
      = new OkHttpServerBuilder(new InetSocketAddress(1234), handshakerSocketFactory)
    initTransport();
        ByteString.encodeString("too_many_pings", GrpcUtil.US_ASCII));
      halfClosedCalled = true;
      = mock(HandshakerSocketFactory.class, delegatesTo(new PlaintextHandshakerSocketFactory()));
        .headers(false, true, 1, -1, responseHeaders, HeadersMode.HTTP_20_HEADERS);
  private static final byte FLAG_NONE = 0x0;
      pingPong();
    verify(transportListener, timeout(TIME_OUT_MS)).transportTerminated();
  @Test
import io.grpc.okhttp.internal.framed.Settings;

  }
import java.util.ArrayDeque;
    for (int i = 0; i < 10; i++) {
  }
    clientFrameWriter.headers(1, Arrays.asList(
        eq((int) responseDataFrame.size()));
        TE_HEADER));
        new Header(Header.TARGET_AUTHORITY, "example.com:80"),
            "PUSH_PROMISE only allowed on peer-initiated streams. RFC7540 section 6.6"));
    assertThat(streamListener.status.getCode()).isNotEqualTo(Status.Code.OK);
        new Header(":status", "200"),
        CONTENT_TYPE_HEADER,
        new Header(Header.TARGET_PATH, "/com.example/SimpleService.doit"),
    final String method;
  private static final long MAX_CONNECTION_IDLE = TimeUnit.SECONDS.toNanos(1);
    MockStreamListener streamListener = mockTransportListener.newStreams.pop();

    public OutputStream getClientOutputStream() {
    serverBuilder.transportExecutor(threadPool);
    serverBuilder.maxConnectionAge(5, TimeUnit.SECONDS)
  }

    pingPongId++;
  }

      closed.countDown();
    initTransport();
    assertThat(stats.data.messagesReceived).isEqualTo(0);
        CONTENT_TYPE_HEADER,


        .data(eq(false), eq(1), any(BufferedSource.class), eq((int) responseMessageFrame.size()),
          "Row, row, row your boat, gently down the stream. Merrily, merrily, merrily, merrily, "
        CONTENT_TYPE_HEADER,
    socketPair.client.close();
  }
        new Header("grpc-status", "0"));
  @Test
    pingPong();
  /** Send a ping and wait for the ping ack. */
    assertThat(OkHttpSettingsUtil.get(settings, OkHttpSettingsUtil.MAX_CONCURRENT_STREAMS))
    }

      = new Http2().newReader(Okio.buffer(Okio.source(socketPair.getClientInputStream())), true);
  public void trailers_endStream() throws Exception {
    initTransport();
        throw new RuntimeException(ex);
      this.headers = headers;
      throw new IOException("handshake purposefully failed");
  @Test
  @Test

        new Header("grpc-message", "Expected header TE: trailers, but <missing> is received. "

      InputStream inputStream;
    clientFrameWriter.headers(3, headers);
    assertThat(streamListener.halfClosedCalled).isTrue();
          Metadata.Key.of(keysAndValues[i], Metadata.ASCII_STRING_MARSHALLER),
import static org.mockito.Mockito.never;
  }
        METHOD_HEADER,
    verify(clientFramesRead).goAway(

        new Header("grpc-status", "0"));
        TE_HEADER);
  @Test


        eq(true), eq(1), any(BufferedSource.class), eq((int) responseDataFrame.size()),
import java.util.concurrent.Executor;
    doAnswer(invocation -> {
        CONTENT_TYPE_HEADER,
    final Settings settings = settingsCaptor.getValue();
    assertThat(stats.data.streamsStarted).isEqualTo(1);
    public void onReady() {
    doAnswer(invocation -> {

  }
        return client.getOutputStream();
        TE_HEADER));
      throw new IOException("handshake purposefully failed");
        new Header(Header.TARGET_PATH, "/com.example/SimpleService.doit"),
    clientFrameWriter.flush();
        new Header("some-client-sent-trailer", "trailer-value")));
  }
import static io.grpc.okhttp.Headers.HTTP_SCHEME_HEADER;
    threadPool.shutdownNow();
    shutdownAndTerminate(/*lastStreamId=*/ 3);
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();

      .permitKeepAliveTime(0, TimeUnit.SECONDS);

    pingPongId++;
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
    writeDataDirectly(clientWriterSink, FLAG_PADDED | FLAG_END_STREAM, 1, message, 100);
      sink.writeByte((short)(paddingLength - 1));
    streamListener.stream.flush();
    streamListener.stream.close(Status.OK, new Metadata());
    clientFrameWriter.flush();

        new Header("some-metadata", "this could be anything")));
import java.io.ByteArrayInputStream;
    handshake();
    clientFrameWriter.headers(1, Arrays.asList(
import java.net.Socket;
    verify(clientFramesRead)
  private OkHttpServerBuilder serverBuilder
    MockStreamListener streamListener = mockTransportListener.newStreams.pop();

    assertThat(stats.data.remoteFlowControlWindow).isEqualTo(30000); // Lower bound
    handshake();
      .executor(new FakeClock().getScheduledExecutorService()) // Executor unused


  @Test
        message.close();
      .permitKeepAliveWithoutCalls(true)
    public static SocketPair create(ExecutorService threadPool) {
        new Header("content-type", "text/plain; charset=utf-8"),
import static io.grpc.okhttp.Headers.METHOD_HEADER;
    clientFrameWriter.headers(1, Arrays.asList(
        new Header("grpc-status", "0"));
    pingPong();
    }
        METHOD_HEADER,
    verify(clientFramesRead).data(

        new Header("grpc-status", "0"));
        HTTP_SCHEME_HEADER,
        .headers(false, true, 1, -1, responseTrailers, HeadersMode.HTTP_20_HEADERS);
      pingPong();
        TE_HEADER));
    Settings settings = new Settings();
    handshake();
            runnable.run();
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();

        new Header(Header.TARGET_AUTHORITY, "example.com:80"),

    streamListener.stream.writeHeaders(metadata("User-Data", "best data"), false);
    assertThat(streamListener.messages.pop()).isEqualTo("Hello server");
        HTTP_SCHEME_HEADER,

    clientFrameWriter.headers(1, Arrays.asList(

    handshake();
      } catch (Exception ex) {

    assertThat(serverTransport.getActiveStreams().length).isEqualTo(0);
    pingPong();
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
    assertThat(fakeClock.numPendingTasks()).isEqualTo(0);
    initTransport();
        CONTENT_TYPE_HEADER,
        new Header(":status", "405"),
    assertThat(streamListener.stream.getAuthority()).isNull();
    List<Header> extraHeaders = Lists.newArrayList(new Header("allow", "POST"));
        new Header(Header.TARGET_PATH, "/com.example/SimpleService.doit"),
    }
    buffer.writeByte(0 /* UNCOMPRESSED */);
    void data(boolean inFinished, int streamId, Buffer payload);
        .isEqualTo("this could be anything");
    clientFrameWriter.synStream(true, false, 1, -1, headers);
  @Test
    verify(clientFramesRead).settings(eq(false), settingsCaptor.capture());
    verifyHttpError(1, 415, Status.Code.INTERNAL, "Content-Type is not supported: text/plain");
    assertThat(streamListener.messages.peek()).isNull();

    initTransport();
        METHOD_HEADER,
    responseDataFrame = new Buffer().writeUtf8(errorDescription.substring(1));
    StringBuilder largeString = new StringBuilder();
        new Header(Header.TARGET_PATH, "/com.example/SimpleService.doit"),
        CONTENT_TYPE_HEADER,
import okio.BufferedSource;


    assertThat(streamListener.stream.getAuthority()).isEqualTo("example.com:80");
        new Header(Header.TARGET_AUTHORITY, "example.com:80"),
    clientFrameWriter.flush();

    Buffer responseMessageFrame = createMessageFrame("Howdy client");
import io.grpc.internal.KeepAliveEnforcer;
        new Header("host", "example.com:80"),
        METHOD_HEADER,
  private void verifyHttpError(
      ((Socket) invocation.getArguments()[0]).getInputStream().read();
    socketPair.client.close();

    serverBuilder.flowControlWindow(60000);
  public void keepAliveEnforcer_enforcesPings() throws Exception {
      clientFrameWriter.flush();
    handshake();

    clientFrameWriter.flush();
    initTransport();
    handshake();
import okio.Buffer;
        new Header(":status", "200"),
      }
        new Header("some-metadata", "this could be anything")));
        TE_HEADER));
        .maxConnectionAgeGrace(3, TimeUnit.SECONDS);
    clientFrameWriter.flush();
    clientFrameWriter.synStream(true, false, 1, -1, headers);

    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isFalse();
  }
    shutdownAndTerminate(/*lastStreamId=*/ 1);
  }

    initTransport();
    shutdownAndTerminate(/*lastStreamId=*/ 1);
        0, ErrorCode.PROTOCOL_ERROR,
 *
    streamListener.stream.request(1);

  @Test
        METHOD_HEADER,
    verifyGracefulShutdown(1);
    pingPong();
import java.io.OutputStream;
  }
        CONTENT_TYPE_HEADER,
    verify(clientFramesRead).goAway(
    clientFrameWriter.headers(1, headers);
  @Test

        HTTP_SCHEME_HEADER,
    }
    clientFrameWriter.data(true, 1, requestMessageFrame, (int) requestMessageFrame.size());

  @Test
            .permitKeepAliveWithoutCalls(false);
    verify(clientFramesRead, never()).goAway(anyInt(), eq(ErrorCode.ENHANCE_YOUR_CALM),

    boolean halfClosedCalled;
            threadPool.execute(runnable);
  }

  public void noSettingsDuringHttp2HandshakeSettings() throws Exception {
    initTransport();
  }

    initTransport();
        METHOD_HEADER,

  @Test
        HTTP_SCHEME_HEADER,
    pingPong();
    clientFrameWriter.flush();
    clientFrameWriter.data(true, 1, requestMessageFrame, (int) requestMessageFrame.size());

    MockStreamListener streamListener = mockTransportListener.newStreams.pop();
      ((Socket) invocation.getArguments()[0]).getInputStream().read();
    initTransport();
        TE_HEADER,
      try {
        METHOD_HEADER,
        new Header("some-metadata", "this could be anything")));

  public void pseudoHeaderAfterRegularHeader_failsWithRst() throws Exception {
    List<Header> headers = Arrays.asList(
    Status status;
    initTransport();
      List<Header> extraHeaders) throws Exception {

  public void setUp() throws Exception {
    OkHttpSettingsUtil.set(settings, OkHttpSettingsUtil.INITIAL_WINDOW_SIZE, 1);
  private OkHttpServerTransport serverTransport;
        HTTP_SCHEME_HEADER,
        new Header(Header.TARGET_AUTHORITY, "example.com:80"),
    sink.writeByte(TYPE_DATA);
        eq(true), eq(streamId), any(BufferedSource.class),
        new Header(":method", "GET"),
  @Test

  public void headersTooLarge_failsWith431() throws Exception {
import java.util.List;
    doAnswer(invocation -> {
    MockStreamListener(ServerStream stream, String method, Metadata headers) {

    initTransport();
    assertThat(streamListener.status).isNotNull();
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();

        METHOD_HEADER,
    clientFrameWriter.headers(1, Arrays.asList(

    verifyHttpError(
    verify(clientFramesRead).rstStream(1, ErrorCode.STREAM_CLOSED);
    String errorDescription = "HTTP Method is not supported: GET";
        HTTP_SCHEME_HEADER,

        .headers(false, false, streamId, -1, responseHeaders, HeadersMode.HTTP_20_HEADERS);
import static org.mockito.Mockito.timeout;
      pingPong();
    initTransport();
    clientFrameWriter.headers(1, Arrays.asList(
        .permitKeepAliveWithoutCalls(false);
    handshake();
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
        .permitKeepAliveWithoutCalls(true);
    clientFrameWriter.headers(1, Arrays.asList(
    verify(clientFramesRead).rstStream(1, ErrorCode.PROTOCOL_ERROR);
    initTransport();
    List<Header> responseTrailers = Arrays.asList(
import java.io.IOException;
    @Override
import org.junit.Test;

        TE_HEADER));

  public void multipleAuthorityHeaders_failsWithRst() throws Exception {
        .maxConnectionAgeGrace(3, TimeUnit.SECONDS);
    serverBuilder.maxConcurrentCallsPerConnection(maxConcurrentCallsPerConnection);
    verify(transportListener, never()).transportReady(any(Attributes.class));
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
    sink.writeByte(length & 0xff);
    clientFrameWriter.headers(1, headers);
    streamListener.stream.writeHeaders(metadata("User-Data", "best data"), false);
    final Metadata headers;
      streamListener.stream.writeMessage(new ByteArrayInputStream("Howdy client".getBytes(UTF_8)));
    handshake();
    for (int i = 0; i < KeepAliveEnforcer.MAX_PING_STRIKES; i++) {
      .transportExecutor(new Executor() {
    verify(clientFramesRead).rstStream(streamId, ErrorCode.NO_ERROR);
    writeDataDirectly(clientWriterSink, FLAG_PADDED, 1, message, 10);
  private void handshake() throws Exception {
    clientFrameWriter.headers(3, new ArrayList<>(headers));
        TE_HEADER));
      }
    pingPong();
    initTransport();
  @Test
    clientFrameWriter.flush();
    sink.write(buffer, buffer.size());
    verifyHttpError(1, 415, Status.Code.INTERNAL, "Content-Type is missing or duplicated");
        METHOD_HEADER,
    List<Header> responseHeaders = Arrays.asList(
    verify(clientFramesRead).settings(eq(false), settingsCaptor.capture());

  }
    clientFrameWriter.pushPromise(2, 3, Arrays.asList());
  private void writeDataDirectly(BufferedSink sink, int flag, int streamId, String message,
    clientFrameWriter.flush();
    verify(transportListener, timeout(TIME_OUT_MS)).transportTerminated();
        new Header(Header.TARGET_PATH, "/com.example/SimpleService.doit"),
import io.grpc.okhttp.internal.framed.Http2;
import static org.mockito.Mockito.mock;
    verify(clientFramesRead).rstStream(1, ErrorCode.NO_ERROR);
    verify(transportListener, never()).transportReady(any(Attributes.class));
import static org.mockito.Mockito.verify;
import java.util.concurrent.Executors;
    Buffer buffer = createMessageFrame(message);
        ByteString.encodeUtf8(
    streamListener.stream.writeMessage(new ByteArrayInputStream("Howdy client".getBytes(UTF_8)));

    }
    assertThat(streamListener.messages.peek()).isNull();
 *     http://www.apache.org/licenses/LICENSE-2.0
  }

    verify(clientFramesRead).windowUpdate(3, expectedConsumed + 40);
    buffer.write(message);


            eq((int) responseMessageFrame.size()));
        HTTP_SCHEME_HEADER,
  public void startThenShutdown() throws Exception {
        new Header(Header.TARGET_AUTHORITY, "example.com:80"),

        TE_HEADER));
  }
    shutdownAndTerminate(/*lastStreamId=*/ 1);
  }

        new Header("grpc-message", errorDescription),
import io.grpc.internal.ServerStreamListener;
        HTTP_SCHEME_HEADER,
  }


    handshake();
        METHOD_HEADER,
    initTransport();
    assertThat(stats.remote).isEqualTo(socketPair.server.getRemoteSocketAddress());
          keysAndValues[i + 1]);
        HTTP_SCHEME_HEADER,
import java.util.ArrayList;
    handshake(new Settings());
  }
        CONTENT_TYPE_HEADER,
    handshake();
    pingPong();
  public void basicRpc_succeeds() throws Exception {
  @Test

    verify(clientFramesRead).goAway(lastStreamId, ErrorCode.NO_ERROR, ByteString.EMPTY);
    verify(transportListener, timeout(TIME_OUT_MS)).transportTerminated();
      this.stream = stream;
    initTransport();
    clientFrameWriter.flush();
import io.grpc.Status;
        METHOD_HEADER,
  @Test
    MockStreamListener streamListener = mockTransportListener.newStreams.pop();
        new Header(":status", "200"),
  public void shutdownDuringHandshake() throws Exception {
        HTTP_SCHEME_HEADER,
  public void hostWithoutAuthority_usesHost() throws Exception {
    initTransport();
    handshake();
      this.status = status;
      ((Socket) invocation.getArguments()[0]).getInputStream().read();
      newStreams.add(streamListener);
          Metadata.Key.of("Some-Metadata", Metadata.ASCII_STRING_MARSHALLER)))


    verifyHttpError(
    handshake();
    initTransport();
        new Header("grpc-status", "" + grpcCode.value()),
  public void missingTeTrailers_failsWithInternal() throws Exception {
    verify(clientFramesRead)
import static com.google.common.truth.Truth.assertThat;
    initTransport();

  @Test
        CONTENT_TYPE_HEADER,
        new Header(Header.TARGET_PATH, "/com.example/SimpleService.doit"),
          }

    public final Socket server;
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();

    clientFrameWriter.flush();
        new Header(":status", "999"), // Invalid for requests
        new Header(Header.TARGET_PATH, "/com.example/SimpleService.doit"),
    handshake();
  private static final int TIME_OUT_MS = 2000;
    verify(clientFramesRead).ackSettings();

    streamListener.stream.writeHeaders(metadata("User-Data", "best data"), false);
        .headers(false, false, 1, -1, responseHeaders, HeadersMode.HTTP_20_HEADERS);
        TE_HEADER);
    return buffer;
        TE_HEADER,
    clientFrameWriter.flush();
  @Test
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
    writeLength(sink, bufferLengthWithPadding);
          } else {

 */
  }
import io.grpc.internal.ServerTransportListener;
        new Header(Header.TARGET_PATH, "/com.example/SimpleService.doit"),
        new Header(Header.TARGET_AUTHORITY, "example.com:80"),
    clientFrameWriter.windowUpdate(1, 1000);
      } catch (IOException ex) {
  }
  @Rule public final Timeout globalTimeout = Timeout.seconds(10);
  private final FakeClock fakeClock = new FakeClock();
        new Header("grpc-message", errorDescription));
  private static class SocketPair {
    clientFrameWriter.flush();

    shutdownAndTerminate(/*lastStreamId=*/ 1);
    }
import org.junit.Rule;
    clientFrameWriter.headers(1, headers);
 * See the License for the specific language governing permissions and
        HTTP_SCHEME_HEADER,
        new Header("grpc-status", "" + Status.Code.INTERNAL.value()),
        new Header("content-type", "application/grpc"),
    verify(transportListener, timeout(TIME_OUT_MS)).transportTerminated();
    clientFrameWriter.windowUpdate(0, 1000); // connection stream id

    initTransport();
        try {
        .isEqualTo(maxConcurrentCallsPerConnection);
    CountDownLatch closed = new CountDownLatch(1);
    clientFrameWriter.flush();
    assertThat(stats.data.streamsFailed).isEqualTo(0);
    @Override public void streamCreated(ServerStream stream, String method, Metadata headers) {
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
    verify(transportListener, timeout(TIME_OUT_MS)).transportTerminated();
    streamListener.stream.request(1);
    pingPong();
    verify(clientFramesRead).goAway(2147483647, ErrorCode.NO_ERROR, ByteString.EMPTY);
    clientFrameWriter.settings(settings);
        TE_HEADER,
  public void keepAliveEnforcer_doesNotEnforcePingAcks() throws Exception {
  }

      } finally {
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();

        new Header(":status", "" + httpCode),
        new Header(Header.TARGET_AUTHORITY, "example.com:80"),

    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
    clientFrameWriter.ping(false, pingPongId, 0);
        METHOD_HEADER,
        new Header("user-data", "best data"));
      int streamId, int httpCode, Status.Code grpcCode, String errorDescription,
        new Header(Header.TARGET_PATH, "/com.example/SimpleService.doit"),
        new Header(Header.TARGET_AUTHORITY, "example.com:80"),
    }
      socketPair.client.close();
        new Header(Header.TARGET_PATH, "/com.example/SimpleService.doit"),
    clientFrameWriter.headers(1, Arrays.asList(
    clientFrameWriter.flush();
        socketPair.server);
  }

        ByteString.encodeUtf8("Error in frame decoder"));

    shutdownAndTerminate(/*lastStreamId=*/ 1);

        CONTENT_TYPE_HEADER,
  }

  }
/**

        METHOD_HEADER,
    handshake(settings);
    handshake();
public class OkHttpServerTransportTest {
    serverBuilder.transportExecutor(threadPool);
    serverBuilder.transportExecutor(threadPool);

    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
        new Header(Header.TARGET_PATH, "/com.example/SimpleService.doit"),

  private final FrameWriter clientFrameWriter = new Http2().newWriter(clientWriterSink, true);
        new Header(Header.TARGET_PATH, "/com.example/SimpleService.doit"),
    MockStreamListener streamListener = mockTransportListener.newStreams.pop();
    initTransport();
    fakeClock.forwardNanos(MAX_CONNECTION_IDLE);
    MockStreamListener streamListener = mockTransportListener.newStreams.pop();
 */

        new Header(Header.TARGET_PATH, "https://example.com/"),
    clientFrameWriter.flush();
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isFalse();
    MockStreamListener streamListener = mockTransportListener.newStreams.pop();

  public void headersForEvenStream_failsWithGoAway() throws Exception {

  private static final byte FLAG_PADDED = 0x8;

        new Header(":status", "200"),

        METHOD_HEADER,
  public void startThenShutdownTwice() throws Exception {
    })).when(clientFramesRead).data(anyBoolean(), anyInt(), any(BufferedSource.class), anyInt(),
    serverBuilder.permitKeepAliveTime(1, TimeUnit.HOURS)
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
    }).when(handshakerSocketFactory).handshake(any(Socket.class), any(Attributes.class));
    verify(clientFramesRead).data(
    }

            messages.add(msg);
        CONTENT_TYPE_HEADER,

  private void handshake(Settings settings) throws Exception {
  public void httpErrorsAdhereToFlowControl() throws Exception {

        1, 404, Status.Code.UNIMPLEMENTED, "Expected path to start with /: https://example.com/");

        1, 400, Status.Code.INTERNAL, "Multiple host headers disallowed. RFC7230 section 5.4");
        new Header(Header.TARGET_PATH, "/com.example/SimpleService/doit"),

    streamListener.stream.close(Status.OK, new Metadata());
        new Header(Header.TARGET_PATH, "/com.example/SimpleService.doit"),

  public void missingContentType_failsWith415() throws Exception {
import java.io.InputStream;
    verifyHttpError(1, 404, Status.Code.UNIMPLEMENTED, "Expected path to start with /: ");
  public void trailersAfterEndStream_failsWithRst() throws Exception {

  private final FrameReader clientFrameReader
    assertThat(streamListener.status).isNotNull();
 * Unless required by applicable law or agreed to in writing, software
        METHOD_HEADER,
    assertThat(streamListener.halfClosedCalled).isTrue();
  public void keepAliveEnforcer_sendingDataResetsCounters() throws Exception {
        new Header(Header.TARGET_AUTHORITY, "example.com:80"),

  private MockServerTransportListener mockTransportListener = new MockServerTransportListener();
    handshake();
        new Header(Header.TARGET_PATH, "/com.example/SimpleService.doit"),
    verify(clientFramesRead)
    for (int i = 0; i < KeepAliveEnforcer.MAX_PING_STRIKES; i++) {
import static java.nio.charset.StandardCharsets.UTF_8;
    shutdownAndTerminate(/*lastStreamId=*/ 1);
  @Test
    clientFrameWriter.flush();
    clientFrameWriter.headers(1, Arrays.asList(
    requestMessageFrame = createMessageFrame("oh, I forgot");
    initTransport();

import static org.mockito.AdditionalAnswers.answerVoid;
        new Header(Header.TARGET_AUTHORITY, "example.com:80"),
    }

import static org.mockito.ArgumentMatchers.anyInt;
import org.junit.Before;
    List<Header> headers = Arrays.asList(
    verify(clientFramesRead).rstStream(1, ErrorCode.STREAM_CLOSED);

    handshake();
  }
        CONTENT_TYPE_HEADER,
  }

    handshake();
        CONTENT_TYPE_HEADER,
      throw new IOException("handshake purposefully failed");
    assertThat(keysAndValues.length % 2).isEqualTo(0);
        .headers(false, true, 1, -1, responseTrailers, HeadersMode.HTTP_20_HEADERS);

    assertThat(streamListener.halfClosedCalled).isTrue();
  @Test
    verifyGracefulShutdown(1);
    Buffer requestMessageFrame = createMessageFrame("Hello server");
        CONTENT_TYPE_HEADER,
    MockStreamListener streamListener = mockTransportListener.newStreams.pop();
    static String getContent(InputStream message) throws IOException {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.okhttp.internal.framed.HeadersMode;
          }
        new Header("some-metadata", "this could be anything")));

        HTTP_SCHEME_HEADER,

        new Header(Header.TARGET_PATH, "/com.example/SimpleService.doit"),
    fakeClock.forwardNanos(TimeUnit.SECONDS.toNanos(3));

    verify(clientFramesRead)
    }
    clientFrameReader.readConnectionPreface();
    fakeClock.forwardNanos(MAX_CONNECTION_IDLE);
        .headers(false, false, 1, -1, responseHeaders, HeadersMode.HTTP_20_HEADERS);
        METHOD_HEADER,
        TE_HEADER));
    for (int i = 0; i < KeepAliveEnforcer.MAX_PING_STRIKES; i++) {
import java.net.InetSocketAddress;
        new Header("host", "example.com:80"),
      in.require(length);
        METHOD_HEADER,
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();

    }
        TE_HEADER,
      pingPong();
    handshake();

    Deque<String> messages = new ArrayDeque<>();
        METHOD_HEADER,
  public void shutdownNowDuringHandshake() throws Exception {

    initTransport();
    clientFrameWriter.headers(0, Arrays.asList(
      this.method = method;

import java.util.concurrent.CountDownLatch;
        CONTENT_TYPE_HEADER,
    handshake();
  }
  public void dataAfterHalfClose_failsWithRst() throws Exception {


    initTransport();
import okio.Okio;


        new Header(Header.TARGET_AUTHORITY, "example.com:80"),
    verify(clientFramesRead)

        CONTENT_TYPE_HEADER);
    @Override public Attributes transportReady(Attributes attributes) {
    handshake();
        HTTP_SCHEME_HEADER,
          if (msg != null) {
 * You may obtain a copy of the License at
        .headers(false, true, 1, -1, responseTrailers, HeadersMode.HTTP_20_HEADERS);
        CONTENT_TYPE_HEADER,
      }
  @Test
    clientFrameWriter.flush();
import static io.grpc.okhttp.Headers.TE_HEADER;
    handshake();
        HTTP_SCHEME_HEADER,
    clientFrameWriter.ping(false, pingPongId, 0);
    clientFrameWriter.data(true, 2, requestMessageFrame, (int) requestMessageFrame.size());
    }
    for (int i = 0; i < keysAndValues.length; i += 2) {
    verify(transportListener, timeout(TIME_OUT_MS)).transportTerminated();

    clientFrameWriter.flush();
        new Header(Header.TARGET_AUTHORITY, "example.com:80"),
  public void maxConnectionIdleTimer() throws Exception {
import java.util.concurrent.ExecutorService;
    byte[] message = stringMessage.getBytes(UTF_8);
        0, ErrorCode.PROTOCOL_ERROR,
    }

    pingPong();
        new Header(Header.TARGET_PATH, "/com.example/SimpleService.doit"),
    List<Header> responseTrailers = Arrays.asList(
    assertThat(serverTransport.getActiveStreams().length).isEqualTo(0);
    ArgumentCaptor<Settings> settingsCaptor = ArgumentCaptor.forClass(Settings.class);
 * distributed under the License is distributed on an "AS IS" BASIS,
  @Test
        METHOD_HEADER,
        HTTP_SCHEME_HEADER,

        try (ServerSocket serverSocket = new ServerSocket(0)) {
    public InputStream getClientInputStream() {
  @Test
        new Header(Header.TARGET_PATH, "/com.example/SimpleService.doit"),
  public void repeatedContentType_failsWith415() throws Exception {
  }
        eq(false), eq(1), any(BufferedSource.class), eq((int) responseDataFrame.size()),
  public void emptyPath_failsWith404() throws Exception {
import io.grpc.okhttp.internal.framed.Header;
    shutdownAndTerminate(/*lastStreamId=*/ 1);

    initTransport();
        new Header(":method", "GET"), // Invalid
        HTTP_SCHEME_HEADER,
  @Test
  }
        HTTP_SCHEME_HEADER,
          Future<Socket> serverFuture = threadPool.submit(() -> serverSocket.accept());
        new Header(Header.TARGET_AUTHORITY, "example.com:80"),
        new Header(Header.TARGET_PATH, "/com.example/SimpleService.doit"),
          client.connect(serverSocket.getLocalSocketAddress());
  private void writeLength(BufferedSink sink, int length) throws IOException {
  @Test
  private static final byte TYPE_DATA = 0x0;
        new Header(":status", "200"),

  }
        throw new RuntimeException(ex);
    verify(clientFramesRead)
        CONTENT_TYPE_HEADER,
    }
    MockStreamListener streamListener = mockTransportListener.newStreams.pop();
    handshake();
    assertThat(stats.data.messagesReceived).isEqualTo(1);
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();

    shutdownAndTerminate(/*lastStreamId=*/ 1);
    verify(clientFramesRead).rstStream(1, ErrorCode.PROTOCOL_ERROR);
    clientFrameWriter.headers(2, Arrays.asList(
 * Tests for {@link OkHttpServerTransport}.
    final ServerStream stream;
        CONTENT_TYPE_HEADER,
          + "life is but a dream. ");
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
        }
    if ((flag & FLAG_PADDED) != 0) {
        HTTP_SCHEME_HEADER,

  public void maxConnectionAge() throws Exception {
    clientFrameWriter.synStream(true, false, 1, -1, Arrays.asList(
    clientFrameWriter.data(true, 1, requestMessageFrame, (int) requestMessageFrame.size());
  @Test
    assertThat(socketPair.server.isClosed()).isTrue();
    }
    streamListener.stream.request(2);
  private interface DataFrameHandler {

    if ((flag & FLAG_PADDED) != 0) {

    serverTransport.shutdownNow(Status.UNAVAILABLE.withDescription("shutdown now"));

        .headers(false, false, 1, -1, responseHeaders, HeadersMode.HTTP_20_HEADERS);
            eq((int) responseMessageFrame.size()));
      clientDataFrames.data(outDone, streamId, buf);

    initTransport();
        new Header(Header.TARGET_AUTHORITY, "example.com:80"),
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();

    verify(transportListener, never()).transportTerminated();
        new Header(Header.TARGET_AUTHORITY, "example.com:80"),
/*
        new Header(Header.TARGET_PATH, "/com.example/SimpleService.doit"),
    streamListener.stream.request(1);


    streamListener.stream.request(1);

        HTTP_SCHEME_HEADER,
    clientFrameWriter.headers(1, Arrays.asList(
          while ((inputStream = producer.next()) != null) {
      this.client = client;
import static org.mockito.AdditionalAnswers.delegatesTo;
  }
      try {
        return new String(ByteStreams.toByteArray(message), UTF_8);
    initTransport();
    List<Header> responseHeaders = Arrays.asList(
      buffer.write(new String(value).getBytes(UTF_8));

    for (int i = 0; i < KeepAliveEnforcer.MAX_PING_STRIKES + 2; i++) {
    handshake();
    assertThat(stats.local).isEqualTo(socketPair.server.getLocalSocketAddress());
  public void missingAuthorityAndHost_hasNullAuthority() throws Exception {
    verify(clientFramesRead).rstStream(1, ErrorCode.NO_ERROR);
    pingPongId++;
  public void textContentType_failsWith415() throws Exception {

    assertThat(stats.data.localFlowControlWindow).isEqualTo(66535);
    socketPair.client.close();
    Buffer requestMessageFrame = createMessageFrame("Nope");

  @Test
    initTransport();
        new Header(Header.TARGET_AUTHORITY, "example.com:80"),
    clientFrameWriter.flush();
  @Test
    handshake();
    verify(clientFramesRead)
import org.junit.runner.RunWith;
  private static Buffer createMessageFrame(String stringMessage) {
    verify(clientFramesRead).rstStream(3, ErrorCode.REFUSED_STREAM);
    pingPongId++;
    serverTransport.shutdown();
  }

import io.grpc.okhttp.internal.framed.FrameWriter;
  }
  @SuppressWarnings("DirectInvocationOnMock")
    @Override
    verify(clientFramesRead)
    writeDataDirectly(clientWriterSink, FLAG_NONE, 1, message, 0);

    verifyHttpError(

    clientFrameWriter.flush();

    shutdownAndTerminate(/*lastStreamId=*/ 1);

    clientFrameWriter.ping(false, pingPongId, 0);
  @Test
        new Header("host", "example.com:80"),
    shutdownAndTerminate(/*lastStreamId=*/ 1);
        new Header("too-large", largeString.toString())));
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
        METHOD_HEADER,
        HTTP_SCHEME_HEADER,

    clientFrameWriter.ping(false, pingPongId, 0);
    socketPair.client.close();
    verify(clientFramesRead)
    fakeClock.forwardNanos(MAX_CONNECTION_IDLE);
  @Test
            GrpcUtil.closeQuietly(inputStream);
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();

        new Header(":status", "200"),
        new Header(Header.TARGET_PATH, "/com.example/SimpleService.doit"),
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
  public void headersForStream0_failsWithGoAway() throws Exception {
        TE_HEADER,

        .isEqualTo("this could be anything");
    clientFrameWriter.flush();
      pingPong();
    @Override public void transportTerminated() {}
  private static final byte FLAG_END_STREAM = 0x1;
        new Header("some-metadata", "this could be anything")));
        new Header(Header.TARGET_PATH, ""),
        CONTENT_TYPE_HEADER,
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
        new Header(Header.TARGET_PATH, "/com.example/SimpleService.doit"),
  public void maxConnectionAge_shutdown() throws Exception {
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();

        } catch (IOException ex) {


package io.grpc.okhttp;
        HTTP_SCHEME_HEADER,

        eq((int) responseDataFrame.size()), eq((int) responseDataFrame.size()));
    fakeClock.forwardNanos(MAX_CONNECTION_IDLE);
        new Header(Header.TARGET_AUTHORITY, "example.com:80"),
    clientFrameWriter.connectionPreface();
    verify(transportListener, timeout(TIME_OUT_MS)).transportTerminated();
    verify(transportListener, timeout(TIME_OUT_MS)).transportTerminated();

          + "Some intermediate proxy may not support trailers"));
      = mock(ServerTransportListener.class, delegatesTo(mockTransportListener));
  private void initTransport() throws Exception {
  public void multipleHostHeaders_failsWith400() throws Exception {
    }
  private void verifyGracefulShutdown(int lastStreamId)

        CONTENT_TYPE_HEADER,
  }
        1, 431, Status.Code.RESOURCE_EXHAUSTED, "Request metadata larger than 8192: 10953");
  private HandshakerSocketFactory handshakerSocketFactory
    shutdownAndTerminate(/*lastStreamId=*/ 0);
    Buffer requestMessageFrame = createMessageFrame("Hello server");

    streamListener.stream.writeHeaders(new Metadata(), false);
    }
    streamListener.stream.writeMessage(new ByteArrayInputStream("Howdy client".getBytes(UTF_8)));
  @Before

    verify(transportListener, timeout(TIME_OUT_MS)).transportReady(any(Attributes.class));

    Buffer buffer = new Buffer();
    pingPong();
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
        TE_HEADER));
    clientFrameWriter.flush();
    MockStreamListener streamListener = mockTransportListener.newStreams.pop();
    verifyGracefulShutdown(1);
    assertThat(stats.data.streamsSucceeded).isEqualTo(1);
    verify(clientDataFrames).data(false, 1, responseMessageFrame);
    clientFrameWriter.headers(1, Arrays.asList(
        TE_HEADER,
        METHOD_HEADER,

    SocketStats stats = serverTransport.getStats().get();
        new Header(Header.TARGET_AUTHORITY, "example.com:80"),
  }
import static org.mockito.ArgumentMatchers.anyBoolean;
      Arrays.fill(value, '!');
 * Licensed under the Apache License, Version 2.0 (the "License");
    verify(clientFramesRead)
        .headers(false, true, 1, -1, responseTrailers, HeadersMode.HTTP_20_HEADERS);
  public void maxConnectionIdleTimer_respondWithError() throws Exception {
    clientFrameWriter.headers(1, Arrays.asList(

    @Override
    clientFrameWriter.rstStream(1, ErrorCode.CANCEL);
    SocketStats stats = serverTransport.getStats().get();
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();


      buf.write(in.getBuffer(), length);


    clientFrameWriter.synStream(true, false, 1, -1, Arrays.asList(
    clientFrameWriter.headers(1, Arrays.asList(

        HTTP_SCHEME_HEADER,
        CONTENT_TYPE_HEADER,
    streamListener.stream.close(Status.OK, metadata("End-Metadata", "bye"));
  @After
    doAnswer(answerVoid((Boolean outDone, Integer streamId, BufferedSource in, Integer length) -> {
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
    shutdownAndTerminate(/*lastStreamId=*/ 1);
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
    serverTransport.start(transportListener);
    handshake();

        .permitKeepAliveWithoutCalls(false);
        TE_HEADER));
  public void keepAliveEnforcer_initialIdle() throws Exception {
  }
    shutdownAndTerminate(/*lastStreamId=*/ 0);
    streamListener.stream.flush();
    }
  }
        METHOD_HEADER,
        TE_HEADER));
  }
        new Header(Header.TARGET_AUTHORITY, "example.com:8080"),
    assertThat(stats.data.messagesSent).isEqualTo(0);
        new Header("content-type", "text/plain"),

    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();

    handshake();
    verify(transportListener, never()).transportReady(any(Attributes.class));
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();
  }
    sink.writeInt(streamId & 0x7fffffff);
    clientFrameWriter.connectionPreface();
    assertThat(streamListener.headers.get(
  @Test
        METHOD_HEADER,
import io.grpc.Attributes;
    clientFrameWriter.headers(1, Arrays.asList(
    Buffer responseMessageFrame = createMessageFrame("Howdy client");
    initTransport();
        METHOD_HEADER,
    Buffer responseDataFrame = new Buffer().writeUtf8(errorDescription);
  }
    Buffer responseDataFrame = new Buffer().writeUtf8(errorDescription.substring(0, 1));
    clientFrameWriter.flush();
    assertThat(clientFrameReader.nextFrame(clientFramesRead)).isTrue();

        new Header(Header.TARGET_PATH, "/com.example/SimpleService.doit"),
        HTTP_SCHEME_HEADER,
        new Header("some-metadata", "this could be anything"));


        ByteString.encodeUtf8("Stream 0 is reserved for control messages. RFC7540 section 5.1.1"));
        .data(eq(false), eq(1), any(BufferedSource.class), eq((int) responseMessageFrame.size()),
    clientFrameWriter.flush();
  }
    assertThat(stats.data.streamsSucceeded).isEqualTo(0);
    clientFrameWriter.flush();
    int expectedConsumed = message.length() + 5;
        TE_HEADER));
  }
      .flowControlWindow(INITIAL_WINDOW_SIZE)
    streamListener2.stream.request(1);
    MockStreamListener streamListener2 = mockTransportListener.newStreams.pop();
    Buffer requestMessageFrame = createMessageFrame("Hello server");
    verify(clientFramesRead).ping(true, pingPongId, 0);
        CONTENT_TYPE_HEADER,
    public final Socket client;
        0, ErrorCode.PROTOCOL_ERROR,
        new Header("some-client-sent-trailer", "trailer-value")));
import io.grpc.internal.FakeClock;
    clientFrameWriter.ping(false, 0, 0x1234);
    assertThat(streamListener.messages.pop()).isEqualTo("Hello Server Pad Me!");
        TE_HEADER));
  }
        ByteString.encodeUtf8("Clients cannot open even numbered streams. RFC7540 section 5.1.1"));
    serverBuilder.permitKeepAliveTime(0, TimeUnit.SECONDS)
    }
import io.grpc.Metadata;
