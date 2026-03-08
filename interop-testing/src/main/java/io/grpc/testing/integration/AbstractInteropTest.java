    assertThat(retryRecord.getMetric(RETRY_DELAY_PER_CALL)).isEqualTo(0D);
    }
          .withDeadlineAfter(-10, TimeUnit.SECONDS)


    if (metricsExpected()) {
  @Test
      fail();
          @Override
        SimpleRequest.newBuilder()
      requestStream.onNext(request);

import java.util.logging.Logger;
    assertNotNull("record is not null", record);
   */
  public void serverStreaming() throws Exception {
    assertSuccess(recorder);
                .emptyBuilder()
      clientStatsRecorder.pollRecord(5, TimeUnit.SECONDS);
  private static void checkEndTags(
    StreamObserver<StreamingInputCallRequest> requestObserver =
    final SimpleRequest expectUncompressedRequest =
  private void assertClientStatsTrace(String method, Status.Code status) {
  @Test
    final List<StreamingOutputCallResponse> goldenResponses = Arrays.asList(
   */
    }
import io.grpc.testing.integration.Messages.SimpleResponse;
        .withDeadlineAfter(30, TimeUnit.MILLISECONDS)
   * {@link ServerCall#getAttributes()}

  public void veryLargeRequest() throws Exception {
        StreamingInputCallRequest.newBuilder()
  }
                .build());
    // warm up the channel
    }


        .withInterceptors(recordClientCallInterceptor(clientCallCapture))
    final StreamingInputCallResponse goldenResponse =
        .build();

    try {
      @Override
            .setPayload(Payload.newBuilder().setBody(ByteString.copyFrom(new byte[45904])))
            .addResponseParameters(ResponseParameters.newBuilder()
      if (requests != null && responses != null) {
    asyncStub.streamingOutputCall(request, recorder);
        .build();
            .build());
        = asyncStub.fullDuplexCall(responseObserver);
   * A marshaller that record input and output sizes.
        true, true, true, false /* real-time metrics */);


        }
import io.opencensus.trace.Span;
    assertStatsTrace("grpc.testing.TestService/UnaryCall", Status.Code.OK,
                .setBody(ByteString.copyFrom(new byte[4])))
   * Constructor for tests.
            .setPayload(Payload.newBuilder()
    // deadline is exceeded before the call is created. Therefore we don't check the tracer stats.
            .addResponseParameters(
        .setResponseSize(314159)
  @Test

      clientStatsRecorder.pollRecord(5, TimeUnit.SECONDS);
      return;
    final InteropServerStreamTracer tracer;
            .build());
    assertStatsTrace("grpc.testing.TestService/FullDuplexCall", Status.Code.CANCELLED);
    tracerInfo = serverStreamTracers.poll();
      // Send a non-compressed message with expectCompress=true. Servers supporting this test case
  public void serverCompressedUnary() throws Exception {
    assertStatsTrace("grpc.testing.TestService/UnaryCall", Status.Code.UNKNOWN);
          MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {
    // 10MiB.
      try {

        .addResponseParameters(ResponseParameters.newBuilder().setSize(1))

    // Start a new stream
          || desc.startsWith("ClientCall was cancelled at or after deadline."));
import io.grpc.ManagedChannelBuilder;
      // Do not check server-side metrics, because the status on the server side is undetermined.
        new ArrayList<>(numRequests);
      // Do not check server-side metrics, because the status on the server side is undetermined.
      } catch (InterruptedException ie) {
        .addResponseParameters(ResponseParameters.newBuilder().setSize(1))
    recorder.awaitCompletion();
      server.shutdownNow();
import org.junit.Rule;
        return next.startCall(call, requestHeaders);
  }
        InternalCensusStatsAccessor
    AtomicReference<Metadata> trailersCapture = new AtomicReference<>();
  private static ClientInterceptor recordClientCallInterceptor(

    final List<StreamingOutputCallResponse> goldenResponses = Arrays.asList(
      certificates = Arrays.asList(sslSession.getPeerCertificates());
    @SuppressWarnings("unchecked")
        if (tag.getKey().equals(StatsTestUtils.EXTRA_TAG)) {
  private void maybeStartHandshakerServer() {
    fixedHeaders.put(Util.METADATA_KEY, metadataValue);
        .setPayload(Payload.newBuilder()
  protected boolean customCensusModulePresent() {
            .setPayload(Payload.newBuilder().setBody(ByteString.copyFrom(new byte[271828])))
import io.grpc.stub.ClientCallStreamObserver;
        .setMessage(errorMessage)
            .setPayload(Payload.newBuilder()

      MetricsRecord clientStartRecord = clientStatsRecorder.pollRecord(5, TimeUnit.SECONDS);
  /**
    try {
    } catch (InterruptedException e) {
      channel.shutdownNow();

            .setResponseCompressed(BoolValue.newBuilder().setValue(true))
        blockingStub.withDeadlineAfter(configuredTimeoutMinutes, TimeUnit.MINUTES);
      server = builder.build().start();
   */
import io.opencensus.trace.Tracing;

import io.grpc.internal.testing.StatsTestUtils.FakeTagger;
        .setPayload(Payload.newBuilder()
    assertStatsTrace("grpc.testing.TestService/FullDuplexCall", Status.Code.OK,
  private static void assertCodeEquals(Status.Code expected, Status actual) {
    List<Integer> responseSizes = Arrays.asList(50, 100, 150, 200);
      // in this test, thus we will not check that.
   */
    ServerStreamTracerInfo tracerInfo;
            .build(),
    Assume.assumeTrue("can not capture request headers on server side", server != null);
          .withDeadlineAfter(-10, TimeUnit.SECONDS)
    requestHeadersCapture.set(null);
          (FakeTagContext) io.opencensus.tags.unsafe.ContextUtils.getValue(serverCtx);
    assertSuccess(recorder);
    StreamRecorder<StreamingOutputCallResponse> recorder = StreamRecorder.create();
  }
import io.grpc.testing.integration.Messages.StreamingOutputCallResponse;
    assertEquals(tlsInfo, x509cert.getSubjectX500Principal().toString());
    } catch (StatusRuntimeException ex) {
    }, new Metadata());
    StreamRecorder<StreamingOutputCallResponse> recorder = StreamRecorder.create();
    StreamingOutputCallRequest streamingRequest = StreamingOutputCallRequest.newBuilder()
                allInterceptors))
      // Server is not in the same process.  We can't check server-side stats.
              DeprecatedCensusConstants.RPC_SERVER_UNCOMPRESSED_REQUEST_BYTES));
    assertEquals("method names match", methodName, methodNameTag.asString());
      assertEquals("comparison failed at index " + ix, expectedSize, length);
import io.grpc.StatusRuntimeException;

    final ArrayBlockingQueue<StreamingOutputCallResponse> responses =
        MetadataUtils.newAttachHeadersInterceptor(fixedHeaders),
    builder
          "grpc.io/client/retries_per_call", "Number of retries per call", "1");
            .setSize(2653))
    Messages.StreamingOutputCallRequest.Builder streamingOutputBuilder =
    }
  @Test(timeout = 10000)
    StreamObserver<Messages.StreamingOutputCallRequest> requestStream =
    } catch (StatusRuntimeException e) {
      new LinkedBlockingQueue<>();
        StreamingOutputCallRequest.newBuilder()

    MethodDescriptor<StreamingOutputCallRequest, StreamingOutputCallResponse> md =
   * Check information recorded by Census.
            .setPayload(Payload.newBuilder()
   */
        .build();
        .build();
  /**
  /**

          }
        .setPayload(Payload.newBuilder()
        .add(TestUtils.recordRequestHeadersInterceptor(requestHeadersCapture))
  }

  @Test
      }
    assertResponse(goldenStreamingResponse, recorder.firstValue().get());
   * Use a small flow control to help detect flow control bugs. Don't use 64KiB to test
      assertThat(Throwables.getStackTraceAsString(ex)).contains("exceeds maximum");
    recorder.awaitCompletion();

  public void deadlineNotExceeded() {
    return null;
    // The previous ping-pong could have raced with the shutdown, but this one certainly shouldn't.
      @Override
  private static final FakeTagContextBinarySerializer tagContextBinarySerializer =
        .next();
   * responses have the requested compression, but this is not supported by the API. Given a
  @Test
  private static void checkStartTags(MetricsRecord record, String methodName, boolean clientSide) {
      assertNotNull(statsCtx);


        MetadataUtils.newCaptureMetadataInterceptor(headersCapture, trailersCapture));
      MetricsRecord clientStartRecord = clientStatsRecorder.pollRecord(5, TimeUnit.SECONDS);
      // recorded.  The tracer stats rely on the stream being created, which is not always the case
import io.grpc.Context;
        StreamingOutputCallResponse.newBuilder()
    final ArrayBlockingQueue<Object> queue = new ArrayBlockingQueue<>(10);
                .setBody(ByteString.copyFrom(new byte[100000]))).build(),
  }
            .setResponseSize(314159)

        MetadataUtils.newCaptureMetadataInterceptor(headersCapture, trailersCapture));
  public void fullDuplexCallShouldSucceed() throws Exception {

    // Compare non deprecated fields in Payload, to make this test forward compatible.
                new TestServiceImpl(testServiceExecutor),
    testServiceExecutor = Executors.newScheduledThreadPool(2);
            .setBody(ByteString.copyFrom(new byte[responseSize])))
    }
import io.grpc.ServerInterceptor;
    final String fullMethodName;
    metadata.put(Util.ECHO_TRAILING_METADATA_KEY, trailingBytes);
      assertNotNull(serverCtx);

    }
            .setPayload(Payload.newBuilder()
import java.io.IOException;
    final SimpleResponse goldenResponse =
            .setBody(ByteString.copyFrom(new byte[unaryPayloadLength()])))
    } catch (StatusRuntimeException ex) {
    Assert.assertEquals(metadataValue, trailersCapture.get().get(Util.METADATA_KEY));
  /** Helper for getting local address from {@link io.grpc.ServerCall#getAttributes()}. */
      boolean tagFound = false;
    StreamingOutputCallRequest request = StreamingOutputCallRequest.newBuilder()
        goldenResponses.get(1), responses.poll(operationTimeoutMillis(), TimeUnit.MILLISECONDS));
      MetricsRecord clientStartRecord = clientStatsRecorder.pollRecord();
        .addResponseParameters(ResponseParameters.newBuilder().setSize(100001))
        StreamingOutputCallResponse.newBuilder()
    assertEquals(goldenResponse, responseObserver.firstValue().get());
  /**
        .addResponseParameters(ResponseParameters.newBuilder().setSize(responseSize))
    blockingStub.emptyCall(Empty.getDefaultInstance());
        asyncStub.withDeadlineAfter(1, TimeUnit.MILLISECONDS);
    assertResponse(goldenResponse, response);
    try {
            .setPayload(Payload.newBuilder()
   */
                .setBody(ByteString.copyFrom(new byte[31415])))

            .setResponseSize(314159)
        Status.Code.OK,
 * distributed under the License is distributed on an "AS IS" BASIS,
    final SimpleRequest request = SimpleRequest.newBuilder()
        .addResponseParameters(ResponseParameters.newBuilder().setSize(100000))

      throw new AssertionError(e);
    StreamingOutputCallRequest request = StreamingOutputCallRequest.newBuilder()
import org.junit.Assume;
  private void configBuilder(@Nullable ServerBuilder<?> builder) {
          ServerCall<ReqT, RespT> call,
            .build(),

  @Test
        recorder.getValues());
    channel.shutdown();
    assertEquals("method names match", methodName, methodNameTag.asString());
    }
      Context serverCtx = contextCapture.get();
    }

    for (int ix = numRequests; ix > 0; --ix) {
        SimpleResponse.newBuilder()
import io.grpc.stub.MetadataUtils;
      Span span = io.opencensus.trace.unsafe.ContextUtils.getValue(serverCtx);
    final StreamingInputCallRequest expectCompressedRequest =
    // Initiate graceful shutdown.
            .build());
        .build();
    final Messages.StreamingOutputCallRequest request = streamingOutputBuilder.build();
    }
                tagger, tagContextBinarySerializer, clientStatsRecorder,

              DeprecatedCensusConstants.RPC_CLIENT_UNCOMPRESSED_REQUEST_BYTES));

        }

  public void unimplementedMethod() {
            .setResponseCompressed(BoolValue.newBuilder().setValue(false))
        goldenResponse, blockingStub.withCompression("gzip").unaryCall(expectCompressedRequest));
  protected static void assumeEnoughMemory() {
            ServerInterceptors.intercept(
      Collection<? extends MessageLite> requests, Collection<? extends MessageLite> responses) {
    try {
      // should return INVALID_ARGUMENT.
        GrpcUtil.STOPWATCH_SUPPLIER,
  public void assertResponse(SimpleResponse expected, SimpleResponse actual) {
      @Override
    // Send a metadata proto
import io.grpc.internal.testing.TestServerStreamTracer;
    return 10485760;
import io.grpc.census.internal.DeprecatedCensusConstants;
        headersCapture.get().get(Util.ECHO_INITIAL_METADATA_KEY));
      SpanContext spanContext = span.getContext();
      // check if they are recorded.
        .build();
  }
        StreamingOutputCallRequest.newBuilder()
    for (int ix = numRequests; ix > 0; --ix) {
    long actuallyFreeMemory = r.maxMemory() - usedMem;
      MetricsRecord serverEndRecord;
    // Build the request.
        .setResponseSize(10)
      throw new RuntimeException(ex);
    assertTrue(responseObserver.awaitCompletion(operationTimeoutMillis(), TimeUnit.MILLISECONDS));
        goldenResponses.get(2), responses.poll(operationTimeoutMillis(), TimeUnit.MILLISECONDS));
  }
   * responses have the requested compression, but this is not supported by the API. Given a
        Arrays.asList(
          record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_SERVER_SENT_MESSAGES_PER_RPC));
      fail();
          clientEndRecord, "grpc.testing.TestService/EmptyCall",
import org.junit.rules.Timeout;

    // to at least 1ms.
    requestObserver.onNext(streamingRequest);
      Object actualResponse = queue.poll(operationTimeoutMillis(), TimeUnit.MILLISECONDS);
        throw new RuntimeException(e);
          TestServiceGrpc.newBlockingStub(channel).withInterceptors(tracerSetupInterceptor);
                .setSize(58979))
  }
    ByteSizeMarshaller(MethodDescriptor.Marshaller<T> delegate) {
  protected ServerBuilder<?> getHandshakerServerBuilder() {
import io.opencensus.stats.Measure.MeasureLong;
                .setBody(ByteString.copyFrom(new byte[1828])))
    final int numRequests = 10;
    // Assert that our side channel object is echoed back in both headers and trailers
        };
import org.junit.Assert;
          record.getMetricAsLongOrFail(
    assertTrue(response instanceof StreamingOutputCallResponse);
  public void customMetadata() throws Exception {
          clientEndRecord,
  public static final int TEST_FLOW_CONTROL_WINDOW = 65 * 1024;
    final SimpleRequest responseShouldBeUncompressed =
    globalTimeout = timeout;

  }
        StreamingOutputCallRequest.newBuilder();
            .build(),
              DeprecatedCensusConstants.RPC_SERVER_UNCOMPRESSED_RESPONSE_BYTES));
    StreamRecorder<StreamingInputCallResponse> responseObserver = StreamRecorder.create();
  }
    requestObserver.onCompleted();
    final int responseSize = 314159;
      assertEquals(uncompressedReceivedSize, tracer.getInboundUncompressedSize());
      ByteArrayOutputStream baos = new ByteArrayOutputStream();
    } else {
      Measure.MeasureDouble.create(
    if (handshakerServer != null) {
  public void serverStreamingShouldBeFlowControlled() throws Exception {

import static org.junit.Assert.assertNotNull;
    requestObserver.onCompleted();
      if (actualResponse instanceof Throwable) {



        .addResponseParameters(ResponseParameters.newBuilder()
    assertStatsTrace("grpc.testing.TestService/EmptyCall", Status.Code.OK);
  /**
  @Test
    assertSuccess(recorder);
import io.grpc.ServerStreamTracer;
            .setBody(ByteString.copyFrom(new byte[314159])))
                .setPayload(Payload.newBuilder().setBody(ByteString.copyFrom(new byte[31415])))
    headersCapture = new AtomicReference<>();
          .startsWith("ClientCall started after CallOptions deadline was exceeded");
  }
      fail();
    // CensusStreamTracerModule record final status in the interceptor, thus is guaranteed to be
          responses.size(),
    // warm up the channel and JVM
    if (metricsExpected()) {
      }
    seqNo = 0;
      asyncStub = asyncStub.withInterceptors(additionalInterceptors);
  }
    assumeEnoughMemory();
      stub.unimplementedCall(Empty.getDefaultInstance());
    assertResponses(goldenResponses, recorder.getValues());
    // until we are comfortable the next message isn't coming. We may have very low nanoTime
        StreamingOutputCallResponse.newBuilder()
    } catch (IOException ex) {
    int size = mar.lastInSize;
    return InternalCensusStatsAccessor.getServerStreamTracerFactory(
import io.grpc.ClientInterceptor;
    final SimpleRequest request = SimpleRequest.newBuilder()
    final SimpleResponse goldenResponse =
    final int numRequests = 10;
    }
    blockingStub.emptyCall(Empty.getDefaultInstance());
 * Unless required by applicable law or agreed to in writing, software

import io.grpc.census.InternalCensusStatsAccessor;
  /**
   * Must be called by the subclass setup method if overridden.
      assertThat(tracer.nextOutboundEvent()).matches(
      Measure.MeasureLong.create(
    responseObserver = StreamRecorder.create();
    }
    }
    final SettableFuture<Void> errorSeen = SettableFuture.create();
    recorder.awaitCompletion();
        .build();
    if (isServer) {
        .build();
    recorder.awaitCompletion();
import io.grpc.ServerInterceptors;
    List<StreamingOutputCallRequest> requests =
    }
      assertEquals(
  public void maxOutboundSize_exact() {
      TestStreamTracer tracer,
    // Send a metadata proto
    assumeEnoughMemory();
    UnimplementedServiceGrpc.UnimplementedServiceBlockingStub stub =
    // .. and expect it to be echoed back in trailers
    assertResponses(goldenResponses, recorder.getValues());
        .setPayload(Payload.newBuilder()
    assertNotNull(tracerInfo);
import io.grpc.ManagedChannel;
import com.google.protobuf.MessageLite;
    responseObserver.awaitCompletion();
  @Test
  }
            .build(),

      assertEquals(errorMessage, e.getStatus().getDescription());
    channel = createChannelBuilder().enableRetry().build();
    }
  private void checkCensus(MetricsRecord record, boolean isServer,
    long uncompressedSentSize = 0;

        .setPayload(Payload.newBuilder().setBody(ByteString.copyFrom(new byte[requestSize])))
          @Override
    assertTrue(tracer.getOutboundHeaders());
        Collections.singleton(expectUncompressedRequest),
        StreamingOutputCallResponse.newBuilder()
      blockingStub =
  private static final class ByteSizeMarshaller<T> implements MethodDescriptor.Marshaller<T> {
        fail("expected INVALID_ARGUMENT");

    final List<StreamingOutputCallRequest> requests = Arrays.asList(
        StreamingOutputCallRequest.newBuilder()
                ResponseParameters.newBuilder()
    metadata = new Metadata();
            .setPayload(Payload.newBuilder().setBody(ByteString.copyFrom(new byte[271828])))
    final StreamingOutputCallRequest request = streamingOutputBuilder.build();

            && configuredTimeoutMinutes - transferredTimeoutMinutes <= 1);
          // message
        .addResponseParameters(responseParameters)
    if (probe) {
  }

    assertStatsTrace(method, status, null, null);
  }
          record.getMetricAsLongOrFail(
    assertNull(queue.poll(Math.max(firstCallDuration * 4, 1 * 1000 * 1000), TimeUnit.NANOSECONDS));
    for (MessageLite response : responses) {
        throw new RuntimeException(ex);
    if (metricsExpected()) {
        .build();
import java.util.Collections;
      // CensusStreamTracerModule records final status in interceptor, which is guaranteed to be
          Pattern.matches("CallOptions deadline exceeded after .*s. \\[.*\\]", desc)
      throw new AssertionError(e);
    TagKey methodNameTagKey = clientSide
   */
      checkStartTags(
    }
        (ClientCallStreamObserver)
        .build();
        .streamingOutputCall(StreamingOutputCallRequest.newBuilder()
    responseObserver.awaitCompletion();
            errorSeen.set(null);
    if (probe) {
  }
    assertEquals(errorMessage, status.getDescription());
  /**
            .setPayload(Payload.newBuilder()
    stub.streamingOutputCall(request).next();
  /**
        new StreamObserver<StreamingOutputCallResponse>() {
    try {

                .setBody(ByteString.copyFrom(new byte[58979])))
    stub.unaryCall(SimpleRequest.getDefaultInstance());
    }
    // So we use a timeout.
 *
      this.tracer = tracer;

        TestServiceGrpc.getStreamingOutputCallMethod();
        .setPayload(Payload.newBuilder()
  }
    requestStream.onNext(streamingRequest);
                .setSize(2653))
    }
            .setBody(ByteString.copyFrom(new byte[27182])))
    }

    return new ServerInterceptor() {
        .build();
        assertCodeEquals(Status.Code.INVALID_ARGUMENT, e.getStatus());
            .build(),

    StreamRecorder<StreamingOutputCallResponse> recorder = StreamRecorder.create();
import com.google.common.annotations.VisibleForTesting;
    }

  @Nullable
      } catch (IOException ex) {

    } catch (StatusRuntimeException e) {
        md.toBuilder(mar, md.getResponseMarshaller()).build(),
    assertEquals(responseSizes.size() * (long) numRequests, recorder.getValues().size());
        TestServiceGrpc.getStreamingOutputCallMethod();
    requestStream.onCompleted();
      // It's impossible to get the expected wire sizes because it may be compressed, so we just
  }
                .setBody(ByteString.copyFrom(new byte[7])))
  }
    assertEquals(code, tracerInfo.tracer.getStatus().getCode());
        .addResponseParameters(ResponseParameters.newBuilder()

          Status.DEADLINE_EXCEEDED.getCode(), true);
          .startsWith("ClientCall started after CallOptions deadline was exceeded");
  @Test
    assertSuccess(recorder);
            .build());
    Metadata fixedHeaders = new Metadata();
    StreamRecorder<StreamingOutputCallResponse> recorder = StreamRecorder.create();
  private final AtomicReference<Context> contextCapture =
            .setPayload(Payload.newBuilder()
  protected SocketAddress obtainRemoteServerAddr() {
    assertNotNull(obtainRemoteServerAddr());
    Iterator<StreamingOutputCallResponse> actualIter = actual.iterator();
    StreamRecorder<StreamingOutputCallResponse> recorder = StreamRecorder.create();
    StreamObserver<StreamingInputCallRequest> requestObserver =
  @After
    assertNotNull(tracer);
    while (expectedIter.hasNext()) {

  public void gracefulShutdown() throws Exception {
            .setBody(ByteString.copyFrom(new byte[27182])))
    for (int ix = 0; ix < recorder.getValues().size(); ++ix) {
  }
    blockingStub
      assertEquals(uncompressedSentSize, tracer.getOutboundUncompressedSize());
        Status.Code.DEADLINE_EXCEEDED, Status.fromThrowable(responseObserver.getError()));
        configuredTimeoutMinutes - transferredTimeoutMinutes >= 0
        Collections.singleton(responseShouldBeCompressed),
    }
  private void assertResponse(
          ResponseParameters.newBuilder().setSize(size).setIntervalUs(0));
          Metadata requestHeaders,
      assertCodeEquals(Status.Code.UNKNOWN, e.getStatus());
    }
          record.getMetricAsLongOrFail(
        blockingStub.withDeadlineAfter(1, TimeUnit.SECONDS);
            Context.ROOT,
    }
      // Send a non-compressed message with expectCompress=true. Servers supporting this test case
   */
    try {
import io.grpc.testing.integration.EmptyProtos.Empty;
      assertCodeEquals(Status.Code.UNIMPLEMENTED, e.getStatus());
import java.util.logging.Level;
import static io.grpc.stub.ClientCalls.blockingServerStreamingCall;
        StreamingInputCallRequest.newBuilder()
import io.grpc.ServerBuilder;
          clientEndRecord, "grpc.testing.TestService/StreamingInputCall",
      new AtomicReference<>();
      new FakeTagContextBinarySerializer();
  private final FakeStatsRecorder serverStatsRecorder = new FakeStatsRecorder();
          // If server expires first, it'd reset the stream and client would generate a different
                GrpcUtil.STOPWATCH_SUPPLIER,
            .setPayload(Payload.newBuilder()
   * Override this when custom census module presence is different from {@link #metricsExpected()}.
      public void onClose(Status status, Metadata trailers) {
        .withDeadlineAfter(5, TimeUnit.SECONDS);
    final StreamingOutputCallRequest request =
        .build();
  private void assertStatsTrace(String method, Status.Code status) {

    }
      } catch (StatusRuntimeException e) {
      MetricsRecord clientStartRecord = clientStatsRecorder.pollRecord(5, TimeUnit.SECONDS);
            .build();
    StreamObserver<StreamingOutputCallRequest> requestStream =
        StreamingInputCallRequest.newBuilder()
    } else {
import static org.junit.Assert.assertTrue;
            .setPayload(Payload.newBuilder()

          ServerCall<ReqT, RespT> call,
import io.grpc.ServerCallHandler;
        checkCensus(clientEndRecord, false, requests, responses);
    asyncStub
            queue.add(t);
      assertTrue("tag not found", tagFound);
    final StreamingInputCallRequest expectUncompressedRequest =
    int uncompressedRequestsSize = 0;
      Map<TagKey, TagValue> tags = statsCtx.getTags();
    fixedHeaders.put(Util.METADATA_KEY, metadataValue);
            .build(),
    Status status = Status.fromThrowable(responseObserver.getError());
        .build();
      assertZeroRetryRecorded();
  private void assertResponses(
  }
            .addResponseParameters(ResponseParameters.newBuilder()
    assertResponse(goldenResponses.get(0), (StreamingOutputCallResponse) response);

        serverCallCapture.get().getAttributes().get(Grpc.TRANSPORT_ATTR_SSL_SESSION);
      this.fullMethodName = fullMethodName;
    final StreamingInputCallResponse goldenResponse = StreamingInputCallResponse.newBuilder()
        {(byte) 0xa, (byte) 0xb, (byte) 0xa, (byte) 0xb, (byte) 0xa, (byte) 0xb};
  protected static final Empty EMPTY = Empty.getDefaultInstance();
        asyncStub.streamingInputCall(responseObserver);
  private final LinkedBlockingQueue<ServerStreamTracerInfo> serverStreamTracers =
    maybeStartHandshakerServer();
        goldenResponses.get(0), responses.poll(operationTimeoutMillis(), TimeUnit.MILLISECONDS));
            .addResponseParameters(ResponseParameters.newBuilder()

  protected SocketAddress obtainLocalClientAddr() {
        Status.Code.OK,
import java.util.Map;
    final List<StreamingOutputCallResponse> goldenResponses =
  }
        .isTrue();
    StreamObserver<StreamingOutputCallRequest> requestObserver
            .build(),
        .build();
  public void tearDown() {
        "grpc.testing.TestService/UnaryCall",
    assertTrue(response instanceof StreamingOutputCallResponse);
  protected void startServer(@Nullable ServerBuilder<?> builder) {

    }
      final AtomicReference<ClientCall<?, ?>> clientCallCapture) {

  }
        .setIntervalUs(10000);
        SimpleResponse.newBuilder()
      Collection<? extends MessageLite> responses) {
    final StreamingOutputCallRequest request = StreamingOutputCallRequest.newBuilder()
    // Tracer-based stats
  private void assertStatsTrace(String method, Status.Code status,
import static org.junit.Assert.assertEquals;
      server = null;
      handshakerServer.shutdownNow();
      assertCodeEquals(Status.Code.DEADLINE_EXCEEDED, ex.getStatus());
    return createChannelBuilder().build();
    } catch (Throwable t) {
    stub.unaryCall(SimpleRequest.getDefaultInstance());
    if (testServiceExecutor != null) {
    for (StreamingInputCallRequest request : requests) {
    TestServiceGrpc.TestServiceBlockingStub stub =
  @Test
        .addStreamTracerFactory(serverStreamTracerFactory);
                .setPayload(Payload.newBuilder().setBody(ByteString.copyFrom(new byte[92653])))
  protected AbstractInteropTest() {
    StreamObserver<Messages.StreamingOutputCallRequest> requestStream =
  }
    int errorCode = 2;
      ByteArrayOutputStream baos = new ByteArrayOutputStream();
    final StreamingOutputCallRequest request = StreamingOutputCallRequest.newBuilder()
        blockingStub.withMaxInboundMessageSize(size - 1);
    Context origCtx = ctx.attach();
import static com.google.common.truth.Truth.assertWithMessage;
        Status.Code.UNIMPLEMENTED);
        .setResponseStatus(responseStatus)
    requestStream.onCompleted();
    requestStream.onCompleted();
  }

        blockingStub.getCallOptions(),
                .setBody(ByteString.copyFrom(new byte[9])))
    final List<StreamingOutputCallResponse> goldenResponses = Arrays.asList(
        ? RpcMeasureConstants.GRPC_CLIENT_METHOD
   * Poll the next metrics record and check it against the provided information, without checking
import io.grpc.Metadata;
import static org.junit.Assert.assertSame;
      uncompressedReceivedSize += msg.getSerializedSize();
  /**
            .build(),
      checkEndTags(
import java.util.ArrayList;
            .build();
   * it shouldn't start a server in the same process.
    Object response = queue.poll(operationTimeoutMillis(), TimeUnit.MILLISECONDS);
        .setPayload(Payload.newBuilder()
    if (handshakerServerBuilder != null) {
          Status.Code.DEADLINE_EXCEEDED, true);
      } catch (IOException e) {
    requestObserver.onCompleted();
    assertResponse(goldenResponse, responseObserver.firstValue().get());
          serverStreamTracers.add(new ServerStreamTracerInfo(fullMethodName, tracer));
      assertCodeEquals(Status.Code.CANCELLED, ex.getStatus());
  @Rule public final TestRule globalTimeout;
  }
      } catch (IOException e) {
      assertEquals(
      checkEndTags(
  @Test
      responseObserver.awaitCompletion(operationTimeoutMillis(), TimeUnit.MILLISECONDS);
        .setResponseStatus(responseStatus)

    StreamRecorder<StreamingOutputCallResponse> responseObserver = StreamRecorder.create();
import io.grpc.Status;
    MethodDescriptor<StreamingOutputCallRequest, StreamingOutputCallResponse> md =
      StreamingOutputCallResponse response = recorder.getValues().get(ix);
   * inspecting a message's compression level, so this is primarily intended to run against a gRPC
      // check if they are recorded.
        .build();
            .build();
    assertStatsTrace(
        contextCapture.set(Context.current());
    if (metricsExpected()) {
      int length = response.getPayload().getBody().size();

  @Test
      assertNotNull(span);
        blockingStub.withMaxOutboundMessageSize(size);
 *
          ResponseParameters.newBuilder().setSize(size).setIntervalUs(0));
      // done before application receives status.

    for (int ix = numRequests; ix > 0; --ix) {
            .setPayload(Payload.newBuilder()
          clientStartRecord, "grpc.testing.TestService/StreamingOutputCall", true);
    ClientCallStreamObserver<StreamingInputCallRequest> clientCallStreamObserver =
    if (enableClientStreamTracers) {
                .setIntervalUs(0))
          Status.Code.DEADLINE_EXCEEDED, true);
      // clientEndRecord
    requestObserver.onNext(request);
import java.util.List;
        .addResponseParameters(ResponseParameters.newBuilder()
    ByteSizeMarshaller<StreamingOutputCallRequest> mar =

            .build(),
    }
import static com.google.common.truth.Truth.assertThat;

import java.util.Iterator;
  }
                .setBody(ByteString.copyFrom(new byte[2653])))
      testServiceExecutor.shutdown();
          @Override
    assertResponse(goldenResponse, blockingStub.unaryCall(responseShouldBeCompressed));
                .setSize(4))

    try {
    TagValue methodNameTag = record.tags.get(methodNameTagKey);
      checkStartTags(clientStartRecord, "grpc.testing.TestService/FullDuplexCall", true);
    TestServiceGrpc.TestServiceBlockingStub blockingStub = this.blockingStub.withInterceptors(
  @Test
    }
      MetricsRecord clientStartRecord = clientStatsRecorder.pollRecord(5, TimeUnit.SECONDS);
                .setSize(1))
      // in this test.  Therefore we don't check the tracer stats.

    blockingServerStreamingCall(
    if (server != null) {
      assertThat(ex.getStatus().getDescription())
    completed.get(operationTimeoutMillis(), TimeUnit.MILLISECONDS);
    Metadata fixedHeaders = new Metadata();
  public void pingPong() throws Exception {
  }
import com.google.protobuf.ByteString;
          record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_SERVER_RECEIVED_MESSAGES_PER_RPC));
import io.grpc.internal.testing.StatsTestUtils.FakeTagContextBinarySerializer;

    TestServiceGrpc.TestServiceBlockingStub stub =
            asyncStub.withCompression("gzip").streamingInputCall(responseObserver);


    TagKey statusTagKey = clientSide

          clientEndRecord, "grpc.testing.TestService/EmptyCall",
    org.junit.Assert.assertEquals(
    } catch (SSLPeerUnverifiedException e) {
      Collection<? extends MessageLite> receivedMessages) {

      assertStatsTrace("grpc.testing.TestService/UnaryCall", Status.Code.INVALID_ARGUMENT);
        blockingStub.getChannel(),

            .setResponseSize(314159)
    StringValue metadataValue = StringValue.newBuilder().setValue("dog").build();
      assertEquals(
            .addResponseParameters(ResponseParameters.newBuilder()
        "grpc.testing.TestService/UnaryCall",
  @Nullable
import java.util.concurrent.LinkedBlockingQueue;
        new ByteSizeMarshaller<>(md.getRequestMarshaller());
    StreamRecorder<Messages.StreamingOutputCallResponse> recorder = StreamRecorder.create();
    final ArrayBlockingQueue<Object> queue = new ArrayBlockingQueue<>(5);
    assertResponse(goldenResponse, blockingStub.unaryCall(expectUncompressedRequest));
  @Test

import io.grpc.internal.testing.StatsTestUtils.FakeStatsRecorder;
          uncompressedRequestsSize,
      // stats.
      assertNotNull(record.getMetric(RpcMeasureConstants.GRPC_CLIENT_RECEIVED_BYTES_PER_RPC));
    StreamRecorder<StreamingOutputCallResponse> responseObserver = StreamRecorder.create();
            .build(),
          return next.newCall(
      requestObserver.onNext(requests.get(i));
        = asyncStub.fullDuplexCall(responseObserver);
    }
          @Override
      MetricsRecord clientEndRecord = clientStatsRecorder.pollRecord(5, TimeUnit.SECONDS);
   * the message sizes.
   */
    requestObserver.onNext(requests.get(0));
    }
            .setPayload(Payload.newBuilder()
    // warm up the channel and JVM
  public void maxOutboundSize_tooBig() {
  }
      assertTrue(desc,

          return tracer;
    // handling is instantaneous. In both cases, firstCallDuration may be 0, so round up sleep time
      blockingStub.unaryCall(simpleRequest);
      // Should never happen
  }
        = asyncStub.fullDuplexCall(responseObserver);
  protected TestServiceGrpc.TestServiceBlockingStub blockingStub;
          return tracer;
      assertResponse(goldenResponses.get(i), (StreamingOutputCallResponse) actualResponse);
  }
import java.util.concurrent.ArrayBlockingQueue;
      assertEquals(expected.getBody(), actual.getBody());
          "grpc.io/client/retry_delay_per_call", "Retry delay per call", "ms");
                /* recordRetryMetrics= */ true);
    }
      String desc = ex.getStatus().getDescription();
      requestObserver.onNext(expectCompressedRequest);
      }
  }
    EchoStatus responseStatus = EchoStatus.newBuilder()

      @Override
import java.util.concurrent.ScheduledExecutorService;
          uncompressedResponsesSize,
      checkEndTags(
      @Override
      requests.add(request);
    if (metricsExpected()) {

        responseSizes.size() * (long) numRequests, recorder.getValues().size());
 * See the License for the specific language governing permissions and
      // CensusStreamTracerModule record final status in the interceptor, thus is guaranteed to be
      assertThat(Throwables.getStackTraceAsString(ex)).contains("message too large");
import io.grpc.internal.testing.StatsTestUtils;
  @Test
  public void clientCompressedStreaming(boolean probe) throws Exception {
  private static Logger logger = Logger.getLogger(AbstractInteropTest.class.getName());
      }
    }
   * message sizes.
      assertNotNull(record.getMetric(RpcMeasureConstants.GRPC_SERVER_RECEIVED_BYTES_PER_RPC));
    Context ctx =
        .addResponseParameters(ResponseParameters.newBuilder().setSize(1))
        }
        .next();
    // Assert that our side channel object is echoed back in both headers and trailers
    SimpleRequest simpleRequest = SimpleRequest.newBuilder()
      public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
      private volatile Context contextCapture;
    recorder.awaitCompletion();

        StreamingOutputCallResponse.newBuilder()
    Runtime r = Runtime.getRuntime();

    response = queue.poll(operationTimeoutMillis(), TimeUnit.MILLISECONDS);
  @Test
    assertTrue("Expected an empty stream", responseObserver.getValues().isEmpty());
      requestObserver.onNext(request);
    } finally {


    for (Integer size : responseSizes) {
      blockingStub.unaryCall(SimpleRequest.getDefaultInstance());
      checkStartTags(clientStartRecord, "grpc.testing.TestService/EmptyCall", true);
        // On the server, the stats is finalized in ServerStreamListener.closed(), which can be


            .build(),

        MetadataUtils.newAttachHeadersInterceptor(metadata),
  private static final MeasureLong RETRIES_PER_CALL =
        throw new RuntimeException(e);
    }
                .setBody(ByteString.copyFrom(new byte[8])))
  public void maxInboundSize_exact() {
            .setPayload(Payload.newBuilder()
  }
}
public abstract class AbstractInteropTest {
    int errorCode = 2;
   * compliant server, this test will exercise the code path for receiving a compressed response but

  /** Clean up. */
  @Test
    assertEquals(expected.getOauthScope(), actual.getOauthScope());
      blockingStub
          String.format(Locale.US, "outboundMessageSent\\(%d, -?[0-9]+, -?[0-9]+\\)", seqNo));

    assertSuccess(responseObserver);
  // fields (PayloadType).
      assertZeroRetryRecorded();
        StreamingOutputCallResponse.newBuilder()
 *
    for (int i = 0; i < requests.size(); i++) {
        blockingStub.getCallOptions(),
   * cannot itself verify that the response was compressed.
        SimpleRequest.newBuilder()
      checkEndTags(serverEndRecord, method, code, false);
            .setCode(errorCode)
    assertThat(retryRecord.getMetric(TRANSPARENT_RETRIES_PER_CALL)).isEqualTo(0);
        .addResponseParameters(responseParameters)
    responseObserver.awaitCompletion(operationTimeoutMillis(), TimeUnit.MILLISECONDS);
    final SimpleRequest expectCompressedRequest =
        .build();
    SSLSession sslSession =
import io.grpc.CallOptions;
   */
          clientEndRecord,
  private void assertClientStatsTrace(String method, Status.Code code,
    metadata.put(Util.ECHO_INITIAL_METADATA_KEY, "test_initial_metadata_value");
          "grpc.io/client/transparent_retries_per_call", "Transparent retries per call", "1");
    // Time how long it takes to get the first response.
    for (Integer size : responseSizes) {
    assertResponse(
      // Do not check server-side metrics, because the status on the server side is undetermined.
      }
   */
      checkEndTags(
      asyncStub = TestServiceGrpc.newStub(channel);
    }
    StreamObserver<StreamingInputCallRequest> requestObserver =
    try {
        Status.Code.UNIMPLEMENTED);
  public void exchangeMetadataUnaryCall() throws Exception {
import java.io.ByteArrayInputStream;
  public void statusCodeAndMessage() throws Exception {
    return 7000;
        .setSize(1)
          ServerCallHandler<ReqT, RespT> next) {
        blockingStub.unaryCall(expectCompressedRequest);
      new AtomicReference<>();
    Assume.assumeTrue(
        Messages.StreamingOutputCallRequest.newBuilder();
        .setCode(errorCode)
    assertCodeEquals(Status.Code.DEADLINE_EXCEEDED, Status.fromThrowable(recorder.getError()));
    ServerStreamTracerInfo(String fullMethodName, InteropServerStreamTracer tracer) {
        MetadataUtils.newAttachHeadersInterceptor(fixedHeaders),
      fail("Should have thrown");
            .build(),
        .build();

                .setBody(ByteString.copyFrom(new byte[3])))
        public ServerStreamTracer newServerStreamTracer(String fullMethodName, Metadata headers) {

    X509Certificate x509cert = (X509Certificate) certificates.get(0);
  public void emptyStream() throws Exception {
      assertThat(ex.getStatus().getDescription())

  }
    }
  public void setUp() {
      }
                .setBody(ByteString.copyFrom(new byte[8])))
    final SimpleRequest responseShouldBeCompressed =
    @Override
    channel = createChannel();
        .build();
  }
  public void exchangeMetadataStreamingCall() throws Exception {
        .addResponseParameters(responseParameters)
    final StreamingOutputCallResponse goldenStreamingResponse =
            queue.add("Completed");
      return delegate.parse(new ByteArrayInputStream(baos.toByteArray()));
  }
        : RpcMeasureConstants.GRPC_SERVER_STATUS;

            .setExpectCompressed(BoolValue.newBuilder().setValue(false))
  public void timeoutOnSleepingServer() throws Exception {

import com.google.protobuf.StringValue;

import io.grpc.testing.integration.Messages.StreamingInputCallRequest;
        SimpleRequest.newBuilder()
          public void onNext(StreamingOutputCallResponse value) {
      @Override
    assertNull(tracer.nextOutboundEvent());
import org.junit.rules.DisableOnDebug;
      checkStartTags(clientStartRecord, "grpc.testing.TestService/StreamingInputCall", true);
  }
import static org.junit.Assert.assertNull;
        .addResponseParameters(responseParameters)
    clientCallStreamObserver.onNext(expectUncompressedRequest);
        stub.fullDuplexCall(recorder);
      assertNotNull(serverEndRecord);
            .setPayload(Payload.newBuilder()
    requestObserver.onCompleted();
      assertEquals(expected, actual);
      Measure.MeasureLong.create(
      blockingStub = blockingStub.withInterceptors(additionalInterceptors);
    List<Integer> responseSizes = Arrays.asList(50, 100, 150, 200);
          @Override
          @Override
                .setBody(ByteString.copyFrom(new byte[2])))
  private static final FakeTagger tagger = new FakeTagger();
    long usedMem = r.totalMemory() - r.freeMemory();
  protected int operationTimeoutMillis() {
    } catch (StatusRuntimeException ex) {
  /** Start a fullDuplexCall which the server will not respond, and verify the deadline expires. */
        logger.log(Level.FINE, "Interrupted while waiting for channel termination", ie);
import io.grpc.testing.integration.Messages.StreamingOutputCallRequest;
  }
   * Attributes via ClientInterceptor.
    call.sendMessage(request);
  /**
      MetricsRecord clientEndRecord = clientStatsRecorder.pollRecord();
        .add(recordServerCallInterceptor(serverCallCapture))


    // resolution (like on Windows) or be using a testing, in-process transport where message
      try {
  }
    configBuilder(serverBuilder);
 * Licensed under the Apache License, Version 2.0 (the "License");
  /**
                .setBody(ByteString.copyFrom(new byte[45904])))
  }
      };
      public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
        Status.Code.OK,
  }
    call.halfClose();
import io.grpc.internal.testing.TestStreamTracer;
    stopServer();
      }
 * Copyright 2014 The gRPC Authors
        lastOutSize = (int) ByteStreams.copy(is, baos);
        .addResponseParameters(ResponseParameters.newBuilder()
        StreamingOutputCallResponse.newBuilder()
    @Override
    TestServiceGrpc.TestServiceBlockingStub stub =
        @Override
        serverStartRecord = serverStatsRecorder.pollRecord(5, TimeUnit.SECONDS);
    }
      assertCodeEquals(Status.Code.DEADLINE_EXCEEDED, ex.getStatus());
    StreamRecorder<StreamingOutputCallResponse> responseObserver = StreamRecorder.create();
        "grpc.testing.TestService/UnaryCall",
      new AtomicReference<>();
    TestRule timeout = Timeout.seconds(90);
  private static final class ServerStreamTracerInfo {
    }
        .setPayload(Payload.newBuilder()
  @Test
   * Tests server per-message compression in a streaming response. Ideally we would assert that the
    assertServerStatsTrace(method, status, requests, responses);
        stub.fullDuplexCall(recorder);
      MetricsRecord clientStartRecord = clientStatsRecorder.pollRecord(5, TimeUnit.SECONDS);

    call.start(new ClientCall.Listener<StreamingOutputCallResponse>() {
        .withDeadlineAfter(5, TimeUnit.SECONDS);
    requestObserver.onError(new RuntimeException());
  protected boolean metricsExpected() {
  public void clientCompressedUnary(boolean probe) throws Exception {
  }
            .setExpectCompressed(BoolValue.newBuilder().setValue(true))
    assertNotNull("method name tagged", methodNameTag);
    return new ServerInterceptor() {
        .build());
      checkTracers(tracer, requests, responses);
   */
        .build();
      requestStream.onNext(request);
    final SimpleResponse goldenResponse = SimpleResponse.newBuilder()
   * Captures the request attributes. Useful for testing ClientCalls.
      assertNull(queue.peek());

          }
                    .setCompressed(BoolValue.newBuilder().setValue(false))
                .setBody(ByteString.copyFrom(new byte[1])))
      // Stream may not have been created when deadline is exceeded, thus we don't check tracer
        blockingStub.withDeadlineAfter(5, TimeUnit.SECONDS);
import java.net.SocketAddress;


   * chosen as a maximum amount of memory a large test would need.
    } else {
    blockingStub.emptyCall(Empty.getDefaultInstance());
    } else {
        request)
                .setBody(ByteString.copyFrom(new byte[100001]))).build());
      assertEquals(
    trailersCapture = new AtomicReference<>();
  }

   */
                .setSize(3))
    StreamObserver<StreamingOutputCallRequest> requestObserver
            .build());
  public void maxInboundSize_tooBig() {
    blockingServerStreamingCall(
  /** Helper for getting local address from {@link io.grpc.ClientCall#getAttributes()}. */

  protected TestServiceGrpc.TestServiceStub asyncStub;
      checkEndTags(
        .addResponseParameters(ResponseParameters.newBuilder()
  private final AtomicReference<Metadata> requestHeadersCapture =
      assertNotNull(serverStartRecord);
  }
    assumeEnoughMemory();
      assertPayload(expected.getPayload(), actual.getPayload());
    }
    assertResponse(
   */
        StreamingOutputCallResponse.newBuilder()

  private boolean enableClientStreamTracers = true;
            .setPayload(Payload.newBuilder()
    return
  }
    TestServiceGrpc.TestServiceBlockingStub stub = blockingStub
        MetadataUtils.newAttachHeadersInterceptor(metadata),
    AtomicReference<Metadata> headersCapture = new AtomicReference<>();
        headersCapture.get().get(Util.ECHO_INITIAL_METADATA_KEY));
    assertResponse(goldenResponse, blockingStub.unaryCall(request));

    clientCallStreamObserver.setMessageCompression(true);
    }
        new ByteSizeMarshaller<>(md.getRequestMarshaller());

          ServerStreamTracerInfo.InteropServerStreamTracer tracer

  }
    requestObserver.onNext(requests.get(2));
          clientStartRecord, "grpc.testing.TestService/StreamingOutputCall", true);
    } catch (StatusRuntimeException ex) {
      @Override
  }
    }
          public void onError(Throwable t) {

    } catch (StatusRuntimeException ex) {
  protected final ClientInterceptor createCensusStatsClientInterceptor() {
        StreamingOutputCallRequest.newBuilder()
  }
      MetricsRecord clientEndRecord = clientStatsRecorder.pollRecord(5, TimeUnit.SECONDS);
    assertClientStatsTrace(method, status, null, null);
    blockingServerStreamingCall(
import io.opencensus.stats.Measure;
      return;
        blockingStub.getChannel(),

    StreamRecorder<StreamingInputCallResponse> responseObserver = StreamRecorder.create();
  @Test
        .streamingOutputCall(request, recorder);
      public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(

          // If client expires first, it'd generate this message
          // There is a race between client and server-side deadline expiration.
        SimpleRequest.newBuilder()
import io.grpc.ClientStreamTracer;
          requests.size(),
      checkEndTags(clientEndRecord, method, code, true);
          record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_SENT_MESSAGES_PER_RPC));
    responseObserver.awaitCompletion(operationTimeoutMillis(), TimeUnit.MILLISECONDS);
  private void checkTracers(
      InputStream is = delegate.stream(value);

  /** Sends an rpc to an unimplemented method within TestService. */
    assertEquals("test_initial_metadata_value",
  protected ManagedChannel createChannel() {
    final StreamingOutputCallRequest request = streamingOutputBuilder.build();
    }
      // This can happen on Android, which lacks some standard Java class.

    };
      assertEquals(
  @Test
import io.grpc.internal.testing.StatsTestUtils.FakeTagContext;
  protected int unaryPayloadLength() {
   * Check information recorded by tracers.


    final int numRequests = 10;
        Collections.singleton(request), Collections.singleton(goldenResponse));
    if (expected == null || actual == null) {
    final int requestSize = 271828;

            .setBody(ByteString.copyFrom(new byte[31415])))
            ClientStreamTracer.StreamInfo info, Metadata headers) {
          ServerCallHandler<ReqT, RespT> next) {
    assertStatsTrace("grpc.testing.TestService/UnaryCall", Status.Code.UNKNOWN);
    }
import io.grpc.testing.integration.Messages.StreamingInputCallResponse;
    responseObserver.awaitCompletion();
    final SimpleRequest request = SimpleRequest.newBuilder()
    try {
import com.google.common.io.ByteStreams;
    assertResponse(
   */

                /* recordRealTimeMetrics= */ false,
import io.grpc.testing.integration.Messages.BoolValue;
    StreamObserver<StreamingOutputCallRequest> requestObserver
      fail();

    // Test FullDuplexCall
  public void largeUnary() throws Exception {
  protected void assertX500SubjectDn(String tlsInfo) {

        : RpcMeasureConstants.GRPC_SERVER_METHOD;
    if (expected == null || actual == null) {

import io.grpc.testing.integration.Messages.Payload;
              DeprecatedCensusConstants.RPC_CLIENT_UNCOMPRESSED_RESPONSE_BYTES));
        Collections.singleton(goldenResponse));
    final List<StreamingOutputCallResponse> goldenResponses = Arrays.asList(
  public void halfDuplexCallShouldSucceed() throws Exception {
  }
    TagValue statusTag = record.tags.get(statusTagKey);
      // Seen at https://github.com/grpc/grpc-java/pull/5832#issuecomment-499698086
    assertThat(responseObserver.getError()).isNotNull();

      // recorded.  The tracer stats rely on the stream being created, which is not always the case
  public void deadlineExceeded() throws Exception {
  public void specialStatusMessage() throws Exception {
        ClientCall<ReqT, RespT> clientCall = next.newCall(method,callOptions);

            .build();
    try {

    // Test UnaryCall

                .setBody(ByteString.copyFrom(new byte[27182])))
            .build();
    StreamingOutputCallRequest.Builder streamingOutputBuilder =
            .build();
            .setExpectCompressed(BoolValue.newBuilder().setValue(false))
  private Server server;
        checkCensus(serverEndRecord, true, requests, responses);
    requestObserver.onNext(requests.get(1));
    assertFalse(errorSeen.isDone());
    StreamRecorder<StreamingInputCallResponse> responseObserver = StreamRecorder.create();
            .setPayload(Payload.newBuilder().setBody(ByteString.copyFrom(new byte[271828])))
        request)
            .setPayload(Payload.newBuilder()
        "configuredTimeoutMinutes=" + configuredTimeoutMinutes

  /**
        actuallyFreeMemory + " is not sufficient to run this test",
    requestObserver.onNext(StreamingOutputCallRequest.newBuilder()
        = asyncStub.fullDuplexCall(new StreamObserver<StreamingOutputCallResponse>() {
    for (MessageLite msg : sentMessages) {
    // assertClientStatsTrace() is called right after application receives status,
      // stats.
      assertNotNull(record.getMetric(RpcMeasureConstants.GRPC_SERVER_SERVER_LATENCY));

import java.util.regex.Pattern;
        requestHeadersCapture.get().get(GrpcUtil.TIMEOUT_KEY));
  public void deadlineInPast() throws Exception {
  /** Sends an rpc to an unimplemented service on the server. */

    startServer(serverBuilder);
import io.opencensus.tags.TagValue;
    channel.shutdown();
      new AtomicReference<>();
    assertClientStatsTrace("grpc.testing.TestService/UnimplementedCall",
                .build()).next();
        Collections.singleton(goldenResponse));
            responses.add(value);
    // Test UnaryCall
      MetricsRecord clientEndRecord = clientStatsRecorder.pollRecord(5, TimeUnit.SECONDS);
    assertCodeEquals(Status.Code.CANCELLED, Status.fromThrowable(responseObserver.getError()));
    volatile int lastOutSize;
  public void deadlineExceededServerStreaming() throws Exception {
        queue.add(status);
        blockingStub.getCallOptions(),

  }

  public void serverCompressedStreaming() throws Exception {
          Status.CANCELLED.getCode(), true);
    assertResponse(goldenResponses.get(1), (StreamingOutputCallResponse) response);
    assertThat(responseObserver.getValues()).hasSize(1);
  @SuppressWarnings("AssertionFailureIgnored") // Failure is checked in the end by the passed flag.
   * Tests client per-message compression for streaming calls. The Java API does not support
        StreamingOutputCallResponse.newBuilder()

        // Best effort. If there is an interruption, we want to continue cleaning up, but quickly
    ByteSizeMarshaller<StreamingOutputCallResponse> mar =
    AtomicReference<Metadata> trailersCapture = new AtomicReference<>();
  }
    // A valid ID is guaranteed to be unique, so we can verify it is actually propagated.
    }
   * C++ server.


          }
            completed.set(null);
  }
          Status.DEADLINE_EXCEEDED.getCode(), true);
    call.request(1);
    // Make sure that everything still completes.
import java.io.ByteArrayOutputStream;
      checkTracers(tracerInfo.tracer, responses, requests);
              method, callOptions.withStreamTracerFactory(clientStreamTracerFactory));
      assertNotNull(record.getMetric(RpcMeasureConstants.GRPC_CLIENT_SENT_BYTES_PER_RPC));
    // Capture the metadata exchange
    return new ClientInterceptor() {
    int seqNo = 0;
    long uncompressedReceivedSize = 0;

    assertThat(responseObserver.awaitCompletion(operationTimeoutMillis(), TimeUnit.MILLISECONDS))
          responses.size(),
import com.google.common.base.Throwables;
  protected ClientInterceptor[] getAdditionalInterceptors() {
    // Test FullDuplexCall
      Collection<? extends MessageLite> requests,
        handshakerServer = handshakerServerBuilder.build().start();
      fail("Should have thrown");

  @Nullable


      try {
  @Test
    StreamRecorder<Messages.StreamingOutputCallResponse> recorder = StreamRecorder.create();
                .build());
      fail();
            .setIntervalUs((int) TimeUnit.SECONDS.toMicros(20)))

          .isEqualTo(String.format(Locale.US, "outboundMessage(%d)", seqNo));
    assertSuccess(recorder);
    StreamObserver<StreamingOutputCallRequest> requestObserver
    StreamObserver<StreamingOutputCallRequest> requestObserver
      final AtomicReference<ServerCall<?, ?>> serverCallCapture) {
          public void onNext(StreamingOutputCallResponse response) {
        = asyncStub.fullDuplexCall(responseObserver);
   * Verifies remote server address and local client address are available from ClientCall
        lastInSize = (int) ByteStreams.copy(stream, baos);
                .setBody(ByteString.copyFrom(new byte[45904])))
    stub.unaryCall(SimpleRequest.getDefaultInstance());
    StringValue metadataValue = StringValue.newBuilder().setValue("dog").build();
  }
    assertResponse(
        actuallyFreeMemory >= 64 * 1024 * 1024);
    if (t != null) {
  }
import com.google.common.collect.ImmutableList;
  private void assertServerStatsTrace(String method, Status.Code code,

        .addAll(TestServiceImpl.interceptors())

    TestServiceGrpc.TestServiceStub stub = asyncStub.withInterceptors(

    SimpleResponse response = blockingStub.unaryCall(request);

    long transferredTimeoutMinutes = TimeUnit.NANOSECONDS.toMinutes(
      }
      MetricsRecord record, String methodName, Status.Code status, boolean clientSide) {
  }

        .next();
    private static final class InteropServerStreamTracer extends TestServerStreamTracer {
    Assert.assertEquals(metadataValue, headersCapture.get().get(Util.METADATA_KEY));
  }
  protected final ServerStreamTracer.Factory createCustomCensusTracerFactory() {
      public Context filterContext(Context context) {
      if (requests != null && responses != null) {
      }
    assertNotNull(obtainLocalClientAddr());
  @Test
  @Test
 */
    final StreamingOutputCallRequest request = StreamingOutputCallRequest.newBuilder()
        @Override
        .addService(
      Collection<? extends MessageLite> requests, Collection<? extends MessageLite> responses) {
      final AtomicReference<Context> contextCapture) {
 *
      checkStartTags(
    if (metricsExpected()) {
          requests.size(),
    StreamingOutputCallRequest request = StreamingOutputCallRequest.newBuilder()
          clientStreamTracers.add(tracer);
          uncompressedRequestsSize,
    assertSuccess(responseObserver);
  public void sendsTimeoutHeader() {
            .addResponseParameters(ResponseParameters.newBuilder()
        StreamingOutputCallResponse.newBuilder()
      this.delegate = delegate;
import com.google.common.util.concurrent.SettableFuture;
    TestServiceGrpc.TestServiceBlockingStub stub =
    assertCodeEquals(Status.Code.CANCELLED, Status.fromThrowable(responseObserver.getError()));
        Thread.currentThread().interrupt();
    MetricsRecord retryRecord = clientStatsRecorder.pollRecord();
    final SettableFuture<Void> completed = SettableFuture.create();
  private final ServerStreamTracer.Factory serverStreamTracerFactory =
        TestServiceGrpc.getStreamingOutputCallMethod();
                .setSize(31415))
      checkStartTags(clientStartRecord, method, true);
    }
      streamingOutputBuilder.addResponseParameters(
import org.junit.After;
  public void emptyUnary() throws Exception {
      stub.streamingOutputCall(request).next();
            .getClientInterceptor(
    assertEquals("Completed", queue.poll(operationTimeoutMillis(), TimeUnit.MILLISECONDS));
        Arrays.equals(trailingBytes, trailersCapture.get().get(Util.ECHO_TRAILING_METADATA_KEY)));
  /** Helper for getting remote address from {@link io.grpc.ClientCall#getAttributes()}. */
  }
 */
    SimpleRequest simpleRequest = SimpleRequest.newBuilder()
    }
        .setResponseSize(unaryPayloadLength())
    }
    return clientCallCapture.get().getAttributes().get(Grpc.TRANSPORT_ATTR_LOCAL_ADDR);
          record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_RECEIVED_MESSAGES_PER_RPC));
          public void onError(Throwable t) {
import org.junit.rules.TestRule;
      logger.log(Level.FINE, "Debugging not disabled.", t);
    assertResponse(goldenResponse, blockingStub.unaryCall(request));

    String errorMessage = "test status message";
  private static void assertSuccess(StreamRecorder<?> recorder) {
import java.security.cert.Certificate;
      blockingStub.unaryCall(simpleRequest);
      }
      assertResponse(expectedIter.next(), actualIter.next());
      try {
import javax.annotation.Nullable;
  public void getServerAddressAndLocalAddressFromClient() {
    try {
    if (metricsExpected()) {
import io.grpc.Server;
                .setBody(ByteString.copyFrom(new byte[58979])))
    requestStream.onCompleted();

      MetricsRecord clientEndRecord = clientStatsRecorder.pollRecord(5, TimeUnit.SECONDS);
    } catch (InterruptedException e) {
   */
            .setExpectCompressed(BoolValue.newBuilder().setValue(true))
import io.grpc.internal.GrpcUtil;
    int size = mar.lastOutSize;

      checkEndTags(
      asyncStub = TestServiceGrpc.newStub(channel).withInterceptors(tracerSetupInterceptor);
    TestServiceGrpc.TestServiceBlockingStub stub =
            .build();
   * Return true if exact metric values should be checked.
    // On the server, streamClosed() may be called after the client receives the final status.
  @Test
        .build();
  private void assertPayload(Payload expected, Payload actual) {
   */
        .build();
      assertNotNull(record.getMetric(RpcMeasureConstants.GRPC_CLIENT_ROUNDTRIP_LATENCY));

    assertEquals(Arrays.<StreamingInputCallResponse>asList(), responseObserver.getValues());

            .setPayload(Payload.newBuilder()
    assertSame(expected.size(), actual.size());
    ByteSizeMarshaller<StreamingOutputCallRequest> mar =
  @SuppressWarnings("deprecation")
      assertCodeEquals(Status.Code.UNIMPLEMENTED, e.getStatus());
    if (recorder.getError() != null) {
import io.grpc.internal.testing.StatsTestUtils.MetricsRecord;
    // Build the request.
    assertStatsTrace("grpc.testing.TestService/FullDuplexCall", Status.Code.UNKNOWN);
    // recorded.  The tracer stats rely on the stream being created, which is not the case if
    }
        StreamingInputCallRequest.newBuilder()
      seqNo++;
    assertResponse(goldenResponse, blockingStub.unaryCall(request));

        });
import static org.junit.Assert.fail;
  /**
            MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {
      throw new AssertionError(t);
    assertThat(retryRecord.getMetric(RETRIES_PER_CALL)).isEqualTo(0);
      ctx.detach(origCtx);
        Arrays.equals(trailingBytes, trailersCapture.get().get(Util.ECHO_TRAILING_METADATA_KEY)));
    }
  }
    }
            .setPayload(Payload.newBuilder()
      streamingOutputBuilder.addResponseParameters(
    return serverCallCapture.get().getAttributes().get(Grpc.TRANSPORT_ATTR_LOCAL_ADDR);
      checkStartTags(serverStartRecord, method, false);
    Assert.assertTrue(
  public void veryLargeResponse() throws Exception {
    // set at least one field to ensure the size is non-zero.
      fail();
  @Test
  final SocketAddress getListenAddress() {
        Collections.singleton(streamingRequest), Collections.singleton(goldenStreamingResponse));
          "grpc.testing.TestService/FullDuplexCall",
        return next.startCall(call, requestHeaders);
      // clientStartRecord
    if (additionalInterceptors != null) {

    requestObserver.onCompleted();
  }
   * Returns the server builder used to create server for each test run.  Return {@code null} if
        StreamingOutputCallRequest.newBuilder()
          ResponseParameters.newBuilder().setSize(size).setIntervalUs(0));

    assertEquals(responseSizes.size() * (long) numRequests, recorder.getValues().size());
            .setPayload(Payload.newBuilder()
          Status.DEADLINE_EXCEEDED.getCode(), true);
    return server.getListenSockets().iterator().next();
        .build();

   */

  /**
    assertEquals(EMPTY, blockingStub.emptyCall(EMPTY));
    TestServiceGrpc.TestServiceBlockingStub stub =


        StreamingInputCallRequest.newBuilder()
        UnimplementedServiceGrpc.newBlockingStub(channel).withInterceptors(tracerSetupInterceptor);
   * Tests client per-message compression for unary calls. The Java API does not support inspecting
    assertSuccess(recorder);
    return true;
      // should return INVALID_ARGUMENT.
        StreamingInputCallRequest.newBuilder()
    assertStatsTrace("grpc.testing.TestService/FullDuplexCall", Status.Code.OK, requests,
    stub.unaryCall(SimpleRequest.getDefaultInstance());

 * You may obtain a copy of the License at
        .withDeadlineAfter(10, TimeUnit.SECONDS)
      MetricsRecord clientStartRecord = clientStatsRecorder.pollRecord(5, TimeUnit.SECONDS);
        .setAggregatedPayloadSize(74922)
      assertEquals(
    stub.emptyCall(EMPTY);

    AtomicReference<Metadata> headersCapture = new AtomicReference<>();
    assertEquals(1, certificates.size());
    TagKey methodNameTagKey = clientSide
    ResponseParameters.Builder responseParameters = ResponseParameters.newBuilder()
        blockingStub.getChannel(),
      checkStartTags(clientStartRecord, "grpc.testing.TestService/EmptyCall", true);
            .build(),
/*
      assertEquals(expected, actual);
          record.getMetricAsLongOrFail(
        asyncStub.streamingInputCall(responseObserver);
    requestObserver.onError(new RuntimeException());
  public void cancelAfterBegin() throws Exception {
  @Test
                .setBody(ByteString.copyFrom(new byte[2653])))

 *     http://www.apache.org/licenses/LICENSE-2.0
    TestServiceGrpc.TestServiceStub stub =
import javax.net.ssl.SSLPeerUnverifiedException;
        blockingStub.withMaxInboundMessageSize(size);
  }
  @Test
import java.io.InputStream;
    assertEquals(goldenResponse, responseObserver.firstValue().get());
        asyncStub.fullDuplexCall(recorder);
    assertStatsTrace("grpc.testing.TestService/EmptyCall", Status.Code.OK);

      Collection<StreamingOutputCallResponse> actual) {
  }
    assertNotNull(tracerInfo.tracer.contextCapture);
            .build());
      assertZeroRetryRecorded();
    StreamObserver<StreamingOutputCallRequest> requestObserver
  }
            StreamingOutputCallResponse.newBuilder()
                .putLocal(StatsTestUtils.EXTRA_TAG, TagValue.create("extra value"))
                    .setSize(31415))
    TestServiceGrpc.TestServiceBlockingStub stub =
    clientCallStreamObserver.onNext(expectCompressedRequest);
  @Test
        Collections.singleton(responseShouldBeUncompressed),
        serverCallCapture.set(call);
            .setPayload(Payload.newBuilder()
import java.security.cert.X509Certificate;
  }
        Collections.singleton(goldenResponse));
   * Captures the request attributes. Useful for testing ServerCalls.
    List<Certificate> certificates;
      requestStream.onNext(request);
/**

    assertNotNull("status tagged", statusTag);
            .setBody(ByteString.copyFrom(new byte[responseSize])))
    }
    }
        StreamingOutputCallResponse.newBuilder()
  @Test
    assertNotNull("method name tagged", methodNameTag);
      Collection<? extends MessageLite> sentMessages,
import io.grpc.internal.testing.StreamRecorder;
      public void onMessage(final StreamingOutputCallResponse message) {
        throw new RuntimeException(e);
      }
        .build();
              = new ServerStreamTracerInfo.InteropServerStreamTracer();
            .addResponseParameters(
      uncompressedRequestsSize += request.getSerializedSize();
  @Before
    assertNotNull(stub.emptyCall(EMPTY));
                ResponseParameters.newBuilder()

import io.grpc.internal.testing.TestClientStreamTracer;
    assertPayload(expected.getPayload(), actual.getPayload());
  private static final MeasureDouble RETRY_DELAY_PER_CALL =
        tagger, tagContextBinarySerializer, serverStatsRecorder,
import java.util.concurrent.atomic.AtomicReference;
    try {
        public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
import io.grpc.testing.integration.Messages.SimpleRequest;
    return clientCallCapture.get().getAttributes().get(Grpc.TRANSPORT_ATTR_REMOTE_ADDR);
    }
        request)
    clientCallStreamObserver.setMessageCompression(false);
    MethodDescriptor<StreamingOutputCallRequest, StreamingOutputCallResponse> md =
        blockingStub.getCallOptions(),
      assertEquals(
    if (channel != null) {
    clientCallStreamObserver.onCompleted();
      assertEquals(errorMessage, e.getStatus().getDescription());
      // CensusStreamTracerModule record final status in the interceptor, thus is guaranteed to be
      new LinkedBlockingQueue<>();
    assertClientStatsTrace(method, status, requests, responses);
        throw new AssertionError(actualResponse);
      assertEquals("comparison failed at index " + ix, expectedSize, length);
    assertTrue(
  /**
import io.grpc.testing.integration.Messages.EchoStatus;
      int length = response.getPayload().getBody().size();
    Assert.assertEquals(metadataValue, headersCapture.get().get(Util.METADATA_KEY));
      for (Map.Entry<TagKey, TagValue> tag : tags.entrySet()) {
    assertCodeEquals(Status.Code.UNKNOWN, status);
    public InputStream stream(T value) {
        .setPayload(Payload.newBuilder()
      MetricsRecord serverStartRecord;
      assertZeroRetryRecorded();

            .addResponseParameters(ResponseParameters.newBuilder()

                .build(),
    blockingStub.emptyCall(Empty.getDefaultInstance());
        StreamingOutputCallRequest.newBuilder();
                true, true, true,
    assertEquals(0, responseObserver.getValues().size());

            .setBody(ByteString.copyFrom(new byte[271828])))
        .addResponseParameters(ResponseParameters.newBuilder().setSize(1))
  private final ClientInterceptor tracerSetupInterceptor = new ClientInterceptor() {



      assertThat(tracer.nextOutboundEvent())
        StreamingOutputCallResponse.newBuilder()
  // Helper methods for responses containing Payload since proto equals does not ignore deprecated
        ? RpcMeasureConstants.GRPC_CLIENT_STATUS
  private static ServerInterceptor recordServerCallInterceptor(
    assertEquals(1, responseObserver.getValues().size());
        blockingStub.withDeadlineAfter(10, TimeUnit.SECONDS);
  }
    stub.streamingOutputCall(request).next();
    }
      Collection<? extends MessageLite> requests, Collection<? extends MessageLite> responses) {
package io.grpc.testing.integration;



  }
        new ByteSizeMarshaller<>(md.getResponseMarshaller());
        md.toBuilder(mar, md.getResponseMarshaller()).build(),
    assertFalse(completed.isDone());
    StreamRecorder<StreamingOutputCallResponse> responseObserver = StreamRecorder.create();

      MetricsRecord clientEndRecord = clientStatsRecorder.pollRecord(5, TimeUnit.SECONDS);
    final SimpleRequest request = SimpleRequest.newBuilder()
      new ClientStreamTracer.Factory() {
      assertNotNull("expected INVALID_ARGUMENT", e);
      int expectedSize = responseSizes.get(ix % responseSizes.size());
                .setBody(ByteString.copyFrom(new byte[9])))
        channel.awaitTermination(1, TimeUnit.SECONDS);
  /** Must be at least {@link #unaryPayloadLength()}, plus some to account for encoding overhead. */
                .setBody(ByteString.copyFrom(new byte[1])))
      fail("Expected deadline to be exceeded");
    ClientCall<StreamingOutputCallRequest, StreamingOutputCallResponse> call =
        MetadataUtils.newCaptureMetadataInterceptor(headersCapture, trailersCapture));
      assertCodeEquals(Status.Code.INVALID_ARGUMENT, Status.fromThrowable(e));

    TestClientStreamTracer tracer = clientStreamTracers.poll();
      StreamingOutputCallResponse expected, StreamingOutputCallResponse actual) {
          .emptyCall(Empty.getDefaultInstance());
    assumeEnoughMemory();
    String errorMessage = "\t\ntest with whitespace\r\nand Unicode BMP ☺ and non-BMP 😈\t\n";
    }
      timeout = new DisableOnDebug(timeout);
   * compliant server, this test will exercise the code path for receiving a compressed response but

  }
import io.opencensus.contrib.grpc.metrics.RpcMeasureConstants;
        TestServiceGrpc.getStreamingOutputCallMethod();
        "grpc.testing.TestService/UnaryCall",
      }

        blockingStub.withMaxOutboundMessageSize(mar.lastOutSize - 1);
            .setMessage(errorMessage)
    if (metricsExpected()) {
    TestServiceGrpc.TestServiceBlockingStub stub = blockingStub.withInterceptors(
    }
  }

    assertNotNull("record is not null", record);
    if (metricsExpected()) {
  }
    StreamObserver<StreamingOutputCallRequest> requestStream = asyncStub.halfDuplexCall(recorder);


      Throwable e = responseObserver.getError();
  private final AtomicReference<ClientCall<?, ?>> clientCallCapture =
            .build();
    ClientInterceptor[] additionalInterceptors = getAdditionalInterceptors();
    volatile int lastInSize;
        ? RpcMeasureConstants.GRPC_CLIENT_METHOD
        io.opencensus.tags.unsafe.ContextUtils.withValue(
   * Tests if the server can send a compressed unary response. Ideally we would assert that the

    Span clientParentSpan = Tracing.getTracer().spanBuilder("Test.interopTest").startSpan();
      // Stream may not have been created before deadline is exceeded, thus we don't test the tracer
                .setBody(ByteString.copyFrom(new byte[27182])))

      assertCodeEquals(Status.Code.UNKNOWN, e.getStatus());
    final byte[] trailingBytes =


  @Test
        .setPayload(Payload.newBuilder()
      assertTrue(tracer.await(5, TimeUnit.SECONDS));
import io.grpc.ServerCall;
            .build(),
    StreamingOutputCallRequest request = StreamingOutputCallRequest.newBuilder()
  }
  }
    TestServiceGrpc.TestServiceStub stub = asyncStub.withInterceptors(
    };
  private void assertZeroRetryRecorded() {
      assertEquals(
  protected ManagedChannel channel;
      assertCodeEquals(Status.Code.RESOURCE_EXHAUSTED, ex.getStatus());
  }
    assertEquals(Status.OK, queue.poll(operationTimeoutMillis(), TimeUnit.MILLISECONDS));
   */

  public static final int MAX_MESSAGE_SIZE = 16 * 1024 * 1024;

      throw new AssertionError(recorder.getError());

    blockingServerStreamingCall(
    // but streamClosed() may be called slightly later than that.  So we need a timeout.
  public void cancelAfterFirstResponse() throws Exception {
import org.junit.Before;
    }
    long start = System.nanoTime();
    AtomicReference<Metadata> headersCapture = new AtomicReference<>();
    stub.unaryCall(SimpleRequest.getDefaultInstance());
      try {
        .build();
      }
  @Test
    MethodDescriptor<StreamingOutputCallRequest, StreamingOutputCallResponse> md =
    public T parse(InputStream stream) {
  }
            .setPayload(Payload.newBuilder()
    TestServiceGrpc.TestServiceBlockingStub stub =
          clientEndRecord,
import java.util.concurrent.TimeUnit;
          public void onCompleted() {
    int size = mar.lastOutSize;
          }
  @Test
    // Capture the metadata exchange
            .setPayload(Payload.newBuilder().setBody(ByteString.copyFrom(new byte[314159])))

    Metadata metadata = new Metadata();
          TestClientStreamTracer tracer = new TestClientStreamTracer();
    if (requests != null && responses != null) {
    }
    assertStatsTrace(
import io.opencensus.trace.SpanContext;
   * SETTINGS/WINDOW_UPDATE exchange.
 * limitations under the License.

            .build(),
          tagFound = true;
            .setBody(ByteString.copyFrom(new byte[10])))
      blockingStub = TestServiceGrpc.newBlockingStub(channel);
          assertEquals(TagValue.create("extra value"), tag.getValue());
    if (requests != null && responses != null) {
    if (builder == null) {
    assertStatsTrace(
    ByteSizeMarshaller<StreamingOutputCallRequest> mar =
  }


      uncompressedSentSize += msg.getSerializedSize();
   * a message's compression level, so this is primarily intended to run against a gRPC C++ server.
    final List<StreamingInputCallRequest> requests = Arrays.asList(
        .setResponseStatus(EchoStatus.newBuilder()
  /**
        asyncStub.streamingInputCall(responseObserver);
        return clientCall;
    List<ServerInterceptor> allInterceptors = ImmutableList.<ServerInterceptor>builder()

  private final ClientStreamTracer.Factory clientStreamTracerFactory =
    // Without giving additional flow control, make sure that we don't get another response. We wait
          "grpc.testing.TestService/StreamingOutputCall",

    StreamObserver<StreamingOutputCallResponse> responseObserver =
        request)
  @Test
            .setSize(58979))
      }
    List<Integer> responseSizes = Arrays.asList(50, 100, 150, 200);
    }
    assertResponse(goldenResponse, blockingStub.unaryCall(responseShouldBeUncompressed));
    assertTrue(
      };
   * Some tests run on memory constrained environments.  Rather than OOM, just give up.  64 is
            .build())
    StreamingOutputCallRequest.Builder streamingOutputBuilder =
        StreamingOutputCallRequest.newBuilder()
  private static ServerInterceptor recordContextInterceptor(
    try {
import io.opencensus.stats.Measure.MeasureDouble;
    if (metricsExpected()) {

      FakeTagContext statsCtx =
      }
        blockingStub.getChannel(),
      assertThat(tracer.nextInboundEvent())
  private Server handshakerServer;
    AtomicReference<Metadata> trailersCapture = new AtomicReference<>();
  /**

        StreamingOutputCallRequest.newBuilder()
    if (server == null) {
import java.util.Arrays;
      assertTrue(tracerInfo.tracer.await(1, TimeUnit.SECONDS));
    assertEquals(status.toString(), statusTag.asString());
  }

        .addResponseParameters(ResponseParameters.newBuilder()
  public void emptyUnaryWithRetriableStream() throws Exception {

    assertCodeEquals(
            .setPayload(Payload.newBuilder()
  void setEnableClientStreamTracers(boolean enableClientStreamTracers) {

        Status.Code.OK,
            .setResponseSize(314159)
    long configuredTimeoutMinutes = 100;
            StreamingOutputCallResponse.newBuilder()
        }
  }
        StreamingOutputCallResponse.newBuilder()
    asyncStub.streamingOutputCall(request, recorder);
        channel.newCall(TestServiceGrpc.getStreamingOutputCallMethod(), CallOptions.DEFAULT);
    assertEquals("test_initial_metadata_value",
        Collections.singleton(request), Collections.singleton(goldenResponse));
    Assume.assumeTrue("Skip the test because server is not in the same process.", server != null);
  public void censusContextsPropagated() {
        new ArrayBlockingQueue<>(3);
  }
      Collection<StreamingOutputCallResponse> expected,
    for (Integer size : responseSizes) {
import io.grpc.ClientCall;
      int expectedSize = responseSizes.get(ix % responseSizes.size());
        Collections.singleton(goldenResponse));
            .build();
                .setSize(9))

    return null;
    };
      assertEquals(clientParentSpan.getContext().getTraceId(), spanContext.getTraceId());
        // run after the client receives the final status.  So we use a timeout.
    long firstCallDuration = System.nanoTime() - start;
            .setSize(9))
        md.toBuilder(md.getRequestMarshaller(), mar).build(),
  /**

import io.grpc.Channel;
   * cannot itself verify that the response was compressed.
        StreamingInputCallResponse.newBuilder().setAggregatedPayloadSize(73086).build();
                .setBody(ByteString.copyFrom(new byte[31415])))
        StreamingOutputCallResponse.newBuilder()
    TagValue methodNameTag = record.tags.get(methodNameTagKey);
            .setPayload(Payload.newBuilder().setBody(ByteString.copyFrom(new byte[314159])))
      // It's impossible to get the expected wire sizes because it may be compressed, so we just
      blockingStub.unimplementedCall(Empty.getDefaultInstance());
    StreamingOutputCallRequest request = StreamingOutputCallRequest.newBuilder()
    recorder.awaitCompletion();
    } catch (StatusRuntimeException e) {
      try {
    metadata.put(Util.ECHO_INITIAL_METADATA_KEY, "test_initial_metadata_value");
import io.grpc.MethodDescriptor;
import java.util.Locale;
        .withInterceptors(recordClientCallInterceptor(clientCallCapture))
      }
      return;
   * {@link ClientCall#getAttributes()}
    }
      assertCodeEquals(Status.Code.DEADLINE_EXCEEDED, ex.getStatus());

  protected SocketAddress obtainRemoteClientAddr() {
    assertTrue(clientParentSpan.getContext().getTraceId().isValid());
        new ByteSizeMarshaller<>(md.getRequestMarshaller());
   * Poll the next metrics record and check it against the provided information, including the

import io.grpc.Grpc;
        clientCallCapture.set(clientCall);
    final StreamingOutputCallRequest streamingRequest = StreamingOutputCallRequest.newBuilder()
    }
  /**
  private ScheduledExecutorService testServiceExecutor;

          .isEqualTo(String.format(Locale.US, "inboundMessage(%d)", seqNo));

  }
  }
  public void unimplementedService() {
                    .setSize(92653))
  protected SocketAddress obtainLocalServerAddr() {
    ctx = io.opencensus.trace.unsafe.ContextUtils.withValue(ctx, clientParentSpan);
    }
    StreamingOutputCallRequest request = StreamingOutputCallRequest.newBuilder()
    final SimpleResponse goldenResponse = SimpleResponse.newBuilder()
    ServerBuilder<?> handshakerServerBuilder = getHandshakerServerBuilder();
    assertStatsTrace("grpc.testing.TestService/UnaryCall", Status.Code.OK,
    } catch (StatusRuntimeException e) {
  /** Helper for getting remote address from {@link io.grpc.ServerCall#getAttributes()}. */
        .next();
 * you may not use this file except in compliance with the License.
import org.junit.Test;
      };
    private final MethodDescriptor.Marshaller<T> delegate;
      } catch (InterruptedException e) {
    assertNull(tracer.nextInboundEvent());
    recorder.awaitCompletion();
  private final FakeStatsRecorder clientStatsRecorder = new FakeStatsRecorder();
    int uncompressedResponsesSize = 0;
    assertWithMessage("Unexpected status: %s", actual).that(actual.getCode()).isEqualTo(expected);
      assertNotNull(record.getMetric(RpcMeasureConstants.GRPC_SERVER_SENT_BYTES_PER_RPC));
        : RpcMeasureConstants.GRPC_SERVER_METHOD;
  }
    Assert.assertEquals(metadataValue, trailersCapture.get().get(Util.METADATA_KEY));


  @Test
  protected abstract ManagedChannelBuilder<?> createChannelBuilder();
import static org.junit.Assert.assertFalse;
            .setPayload(Payload.newBuilder().setBody(ByteString.copyFrom(new byte[271828])))
    for (MessageLite request : requests) {
    return null;
        .add(recordContextInterceptor(contextCapture))
      streamingOutputBuilder.addResponseParameters(
    }
        public ClientStreamTracer newClientStreamTracer(
          .emptyCall(Empty.getDefaultInstance());
                    .setCompressed(BoolValue.newBuilder().setValue(true))
            .addResponseParameters(ResponseParameters.newBuilder()
    Assume.assumeTrue(customCensusModulePresent());
            .setBody(ByteString.copyFrom(new byte[unaryPayloadLength()])))
            tagger
    Iterator<StreamingOutputCallResponse> expectedIter = expected.iterator();
  }
    assertStatsTrace(
    final SimpleResponse goldenResponse = SimpleResponse.newBuilder()
  }

          }
        contextCapture = context;
            .setBody(ByteString.copyFrom(new byte[requestSize])))
      throw new AssertionError(e);
    assertEquals(EMPTY, TestServiceGrpc.newBlockingStub(channel).emptyCall(EMPTY));
            .setSize(31415))


    }
import io.grpc.testing.TestUtils;
        .build();
    final StreamingOutputCallResponse goldenResponse = StreamingOutputCallResponse.newBuilder()
  private void stopServer() {

import java.util.Collection;
    final List<StreamingOutputCallRequest> requests = Arrays.asList(
    // warm up the channel and JVM
    call.request(1);
            .setPayload(Payload.newBuilder()
      stub.streamingOutputCall(request).next();
        = stub.fullDuplexCall(responseObserver);
    for (int ix = 0; ix < recorder.getValues().size(); ++ix) {
  private final LinkedBlockingQueue<TestClientStreamTracer> clientStreamTracers =
        Collections.singleton(expectCompressedRequest),
        @Override

    assertEquals(code, tracer.getStatus().getCode());
  protected ServerBuilder<?> getServerBuilder() {
      MetricsRecord clientEndRecord = clientStatsRecorder.pollRecord(5, TimeUnit.SECONDS);
  /** Helper for asserting TLS info in SSLSession {@link io.grpc.ServerCall#getAttributes()}. */
import io.opencensus.tags.TagKey;
        blockingStub.withDeadlineAfter(5, TimeUnit.SECONDS);
    }
      assertNotNull("Timed out waiting for response", actualResponse);
        .setPayload(Payload.newBuilder()
        return super.filterContext(context);

            .setPayload(Payload.newBuilder()
            .setPayload(Payload.newBuilder().setBody(ByteString.copyFrom(new byte[27182])))
    TestServiceGrpc.TestServiceBlockingStub stub = blockingStub
    assertStatsTrace("grpc.testing.UnimplementedService/UnimplementedCall",

    metadata.put(Util.ECHO_TRAILING_METADATA_KEY, trailingBytes);
        StreamingOutputCallRequest.newBuilder()
            + ", transferredTimeoutMinutes=" + transferredTimeoutMinutes,
    return metricsExpected();
  }
      uncompressedResponsesSize += response.getSerializedSize();
    Throwable t = responseObserver.getError();
    }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Abstract base class for all GRPC transport tests.
      blockingStub
          uncompressedResponsesSize,
      return new ByteArrayInputStream(baos.toByteArray());
            .setPayload(Payload.newBuilder()
        MetadataUtils.newCaptureMetadataInterceptor(headersCapture, trailersCapture));
        .setResponseSize(responseSize)


      assertThat(tracer.nextInboundEvent()).matches(
import io.grpc.stub.StreamObserver;

        serverEndRecord = serverStatsRecorder.pollRecord(5, TimeUnit.SECONDS);
        .build();
        queue.add(message);
            .build(),
      stub.streamingOutputCall(request).next();

    assertEquals(method, tracerInfo.fullMethodName);
import java.util.concurrent.Executors;
      new ServerStreamTracer.Factory() {

    try {
    final SimpleResponse goldenResponse = SimpleResponse.newBuilder()
  public void clientStreaming() throws Exception {
          Metadata requestHeaders,
    try {
    assumeEnoughMemory();
    return serverCallCapture.get().getAttributes().get(Grpc.TRANSPORT_ATTR_REMOTE_ADDR);
  }
          public void onCompleted() {

    assertEquals(expected.getUsername(), actual.getUsername());
import io.grpc.testing.integration.Messages.ResponseParameters;
  private static final MeasureLong TRANSPARENT_RETRIES_PER_CALL =
 * <p>New tests should avoid using Mockito to support running on AppEngine.
            .setSize(31415))
            queue.add(response);
  @VisibleForTesting
      StreamingOutputCallResponse response = recorder.getValues().get(ix);
  }
    TestServiceGrpc.TestServiceBlockingStub stub =
    ServerBuilder<?> serverBuilder = getServerBuilder();
          }
      public void onHeaders(Metadata headers) {}
    if (builder == null) {
        md.toBuilder(mar, md.getResponseMarshaller()).build(),
                .setBody(ByteString.copyFrom(new byte[1828])))
          "grpc.testing.TestService/StreamingOutputCall",
    // .. and expect it to be echoed back in trailers
  private final AtomicReference<ServerCall<?, ?>> serverCallCapture =
      seqNo++;
    this.enableClientStreamTracers = enableClientStreamTracers;
    // Test once with idle channel and once with active channel

import javax.net.ssl.SSLSession;
            .addResponseParameters(ResponseParameters.newBuilder()
            .setPayload(Payload.newBuilder()

          String.format(Locale.US, "inboundMessageRead\\(%d, -?[0-9]+, -?[0-9]+\\)", seqNo));
    for (MessageLite msg : receivedMessages) {
    }
