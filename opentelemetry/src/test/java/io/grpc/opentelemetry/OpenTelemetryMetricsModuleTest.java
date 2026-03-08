                                        .hasBucketCounts(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            metric ->
    }
        METHOD_KEY, method.getFullMethodName(),
        METHOD_KEY, method.getFullMethodName());
    final String string;
    String target = "dns:///example.com";
                                            .hasValue(1))),
  private static final String CLIENT_ATTEMPT_SENT_TOTAL_COMPRESSED_MESSAGE_SIZE

                    .hasUnit("s")
                  ServerCall<String, String> call, Metadata headers) {
            metric ->
import java.util.List;
                        histogram ->
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
    callAttemptsTracerFactory.callEnded(Status.OK);
  private static final String CLIENT_CALL_TRANSPARENT_RETRIES =

    testMeter = openTelemetryTesting.getOpenTelemetry()
        .satisfiesExactlyInAnyOrder(
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.testing.protobuf.SimpleResponse;
                                        .hasCount(1)
        TARGET_KEY, target,
        contextCaptor.capture());

                        histogram -> histogram.hasPointsSatisfying(

                    .hasLongSumSatisfying(


                        histogram -> histogram.hasPointsSatisfying(
import java.io.IOException;
                            histogram
        CLIENT_CALL_RETRY_DELAY, true
            metric ->



                                    .hasCount(1)
        METHOD_KEY, method.getFullMethodName());
      return methodDescriptor;
                    .hasName(CLIENT_ATTEMPT_RECV_TOTAL_COMPRESSED_MESSAGE_SIZE)
            metric ->
    OpenTelemetryMetricsResource resource = GrpcOpenTelemetry.createMetricInstruments(testMeter,
                                point ->
        = io.opentelemetry.api.common.Attributes.of(
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
                                        point
                            histogram.hasPointsSatisfying(
    tracer.outboundWireSize(99);
    tracer.streamClosed(Status.OK);
                    .hasName(CLIENT_ATTEMPT_RECV_TOTAL_COMPRESSED_MESSAGE_SIZE)
    io.opentelemetry.api.common.Attributes serverAttributes
                    .hasHistogramSatisfying(
  @Rule
      responseObserver.onNext(SimpleResponse.getDefaultInstance());
    io.opentelemetry.api.common.Attributes attributes = io.opentelemetry.api.common.Attributes.of(
  static class CallInfo<ReqT, RespT> extends ServerCallInfo<ReqT, RespT> {
import io.grpc.stub.StreamObserver;
                        longSum -> longSum.hasPointsSatisfying(
                assertThat(metric)
                assertThat(metric)
    io.opentelemetry.context.Context capturedOtelContext = contextCaptor.getValue();
                    point -> point


import io.grpc.KnownLength;
                                            .hasSum(0 + 0)
    // RPC succeeded
  private final FakeClock fakeClock = new FakeClock();
    call.start(mockClientCallListener, headers);
        TARGET_KEY, target,
                                            .hasSum(33D)
    io.opentelemetry.api.common.Attributes attributes = io.opentelemetry.api.common.Attributes.of(
                                            .hasCount(1)
                                                0, 0))),
            metric ->
                    .hasHistogramSatisfying(
        = io.opentelemetry.api.common.Attributes.of(
                                    point
          0.025d, 0.03d,    0.04d,    0.05d,   0.065d,  0.08d,   0.1d,    0.13d,  0.16d,
                                        .hasSum(1028L)

        CLIENT_CALL_RETRY_DELAY, true
                                            .hasAttributes(attemptStartedAttributes))),
    fakeClock.forwardTime(24, MILLISECONDS);
                    .hasName(
                    .hasHistogramSatisfying(
    fakeClock.forwardTime(100, TimeUnit.MILLISECONDS);
                assertThat(metric)
                            longSum
                                            .hasCount(1)
    fakeClock.forwardTime(154, TimeUnit.MILLISECONDS);
import static org.mockito.ArgumentMatchers.anyDouble;
                                        .hasCount(2)
  @Test
      throw new UnsupportedOperationException("should not be called");
  private static final MethodDescriptor.Marshaller<String> MARSHALLER =
                                        .hasCount(1)
    io.opentelemetry.api.common.Attributes clientAttributesWithLocality
                        histogram -> histogram.hasPointsSatisfying(
    };
    // 3. Create Client Channel
    grpcServerRule.getServiceRegistry().addService(
                        SERVER_CALL_RECV_TOTAL_COMPRESSED_MESSAGE_SIZE)
    OpenTelemetryMetricsModule module = newOpenTelemetryMetricsModule(resource);
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
                assertThat(metric)
        TARGET_KEY, target,

        CLIENT_CALL_HEDGES, true,
                    .hasHistogramSatisfying(
        STATUS_KEY, Status.Code.OK.toString());
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))

    OpenTelemetryMetricsModule module = new OpenTelemetryMetricsModule(
                                        .hasBucketBoundaries(sizeBuckets),
    tracer.inboundMessage(0);

                    .hasUnit("By")
                        SERVER_CALL_SENT_TOTAL_COMPRESSED_MESSAGE_SIZE)
    OpenTelemetryMetricsResource resource = GrpcOpenTelemetry.createMetricInstruments(testMeter,
                            histogram
                        .hasCount(1)
                                    point
        .anySatisfy(
    ClientCall<String, String> call = interceptedChannel.newCall(method, CALL_OPTIONS);
                            point -> point.hasAttributes(clientAttributesWithLocality))),
                assertThat(metric)
                    .hasHistogramSatisfying(

                                        .hasSum(1028L)
  }
    callAttemptsTracerFactory.callEnded(Status.OK);
        new CallAttemptsTracerFactory(module, target, method.getFullMethodName(), emptyList());
        MethodDescriptor<ReqT, RespT> methodDescriptor,
import static io.grpc.opentelemetry.internal.OpenTelemetryConstants.LOCALITY_KEY;
    io.opentelemetry.api.common.Attributes clientAttributesWithBackendService
        METHOD_KEY, method.getFullMethodName(),
            metric -> assertThat(metric).hasName(CLIENT_ATTEMPT_SENT_TOTAL_COMPRESSED_MESSAGE_SIZE),
                    .hasName(
                                        .hasSum(1028L)
    // 1. Create Both Modules
  public void recordAttemptMetrics_withHedgedCalls() {
  public final MockitoRule mocks = MockitoJUnit.rule();
import java.io.InputStream;
        ClientInterceptors.intercept(
    }
    assertThat(openTelemetryTesting.getMetrics())
            metric -> assertThat(metric).hasName(CLIENT_CALL_DURATION),

                    .hasLongSumSatisfying(
                    .hasName(
                                            .hasAttributes(attributes)
    tracer.inboundWireSize(33);
                assertThat(metric)
                    .hasUnit("{attempt}")
import io.grpc.ServerStreamTracer.ServerCallInfo;
    String target = "target:///";

    // Initial attempt is cancelled because a hedge will succeed
  }
                                            .hasCount(1)
  private OpenTelemetryMetricsResource resource;

  public void recordAttemptMetrics_withRetryMetricsEnabled() {
                                            .hasBucketBoundaries(sizeBuckets))));
                assertThat(metric)
                        CLIENT_ATTEMPT_RECV_TOTAL_COMPRESSED_MESSAGE_SIZE)
        MetadataUtils.newAttachHeadersInterceptor(headers);
                    .hasHistogramSatisfying(
    Status status = Status.DEADLINE_EXCEEDED.withDescription("5 seconds");

                        histogram ->
                            longSum
                    .hasName(CLIENT_ATTEMPT_DURATION_INSTRUMENT_NAME)
                        .hasSum(1.02) // 1000ms + 10ms + 10ms
                                    .hasSum(0)
                                        .hasCount(1)
                                    point ->
  }
                                            .hasAttributes(clientAttributes2)
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
                                        point
  }
    tracer.addOptionalLabel("grpc.lb.foo", "unimportant");
        = io.opentelemetry.api.common.Attributes.of(
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
                            point -> point.hasAttributes(clientAttributes))));
      responseObserver.onCompleted();
                                .hasSum(0)
                                point ->
                            point -> point.hasAttributes(attributes))),
            .withInterceptors(headerAttachingInterceptor);
            metric ->
                                .hasPointsSatisfying(
    call.halfClose();
        STATUS_KEY, Status.Code.OK.toString());
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
                                .hasPointsSatisfying(
    channel = InProcessChannelBuilder.forName(serverName).directExecutor().build();
                                            0))),
            metric ->
        METHOD_KEY, method.getFullMethodName());
                                        .hasAttributes(clientAttributes2)
    tracer.inboundWireSize(33);
    fakeClock.forwardTime(1000, TimeUnit.MILLISECONDS);
                                    point
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
        enabledMetricsMap, disableDefaultMetrics);
                assertThat(metric)
import io.grpc.ClientInterceptor;
                assertThat(metric)
import io.grpc.ServerCallHandler;
  public void clientBackendServiceMetrics_present() {
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
            metric ->
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
        callAttemptsTracerFactory.newClientStreamTracer(STREAM_INFO, new Metadata());
        new CallInfo<>(method, Attributes.EMPTY, null));
    // 7. Assert on the captured Context
        enabledMetricsMap, disableDefaultMetrics);
                                        .hasBucketBoundaries(latencyBuckets),
                    .hasName(CLIENT_ATTEMPT_SENT_TOTAL_COMPRESSED_MESSAGE_SIZE)
        callAttemptsTracerFactory.newClientStreamTracer(STREAM_INFO, new Metadata());
  }
   * A simple service implementation for the E2E test.
                    .hasHistogramSatisfying(
                                point ->
      tracer.streamClosed(Status.OK);
                                    point
                        .hasCount(1)

    if (channel != null) {
                    .hasHistogramSatisfying(
                    .hasLongSumSatisfying(
            metric -> assertThat(metric).hasName(CLIENT_ATTEMPT_RECV_TOTAL_COMPRESSED_MESSAGE_SIZE),
                    .hasUnit("By")
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
 * Test for {@link OpenTelemetryMetricsModule}.
  public void serverBaggagePropagation_EndToEnd() throws Exception {
    tracer.streamClosed(Status.NOT_FOUND);
    // --- The overall call ends ---
    OpenTelemetryMetricsResource resource = GrpcOpenTelemetry.createMetricInstruments(testMeter,
            metric -> assertThat(metric).hasName(CLIENT_ATTEMPT_COUNT_INSTRUMENT_NAME),

      CallOptions.Key.createWithDefault("option1", "default");
  @Test
    tracer.outboundWireSize(1028);
                                            .hasValue(1))));
                    .hasName(CLIENT_ATTEMPT_COUNT_INSTRUMENT_NAME)
                                    point ->
                        .hasAttributes(finalAttributes))),
                        histogram ->
                        histogram -> histogram.hasPointsSatisfying(
import io.grpc.testing.protobuf.SimpleRequest;
    OpenTelemetryMetricsModule module = new OpenTelemetryMetricsModule(
        callAttemptsTracerFactory.newClientStreamTracer(STREAM_INFO, new Metadata());
    Baggage testBaggage = Baggage.builder()
  }
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
    ClientStreamTracer tracer =
                assertThat(metric)

                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
                                        .hasCount(1)
        STATUS_KEY, Status.Code.OK.toString());
                                        .hasBucketCounts(0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
          .setRequestMarshaller(MARSHALLER)

    OpenTelemetryMetricsResource resource = GrpcOpenTelemetry.createMetricInstruments(testMeter,
        STREAM_INFO.toBuilder().setIsTransparentRetry(true).build(), new Metadata());
                                        .hasBucketBoundaries(sizeBuckets),
        .satisfiesExactlyInAnyOrder(
        TARGET_KEY, target,

                                            .hasAttributes(clientAttributes1)
    resource = OpenTelemetryMetricsResource.builder()
    callAttemptsTracerFactory.callEnded(Status.OK);
                                            .hasValue(1))),
    assertThat(openTelemetryTesting.getMetrics())
                    .hasLongSumSatisfying(
            metric ->
        CLIENT_CALL_HEDGES);
    fakeClock.forwardTime(24, MILLISECONDS);
    Map<String, Boolean> enabledMetrics = ImmutableMap.of(
                                    point
  @Mock

                                    point ->
                    .hasName(
                                    point ->
      return attributes;
                        longSum ->
                                    point
    fakeClock.forwardTime(30, TimeUnit.MILLISECONDS);
        callAttemptsTracerFactory.newClientStreamTracer(hedgedStreamInfo, new Metadata());
                assertThat(metric)
            grpcServerRule.getChannel(), module.getClientInterceptor(target));
                    .hasHistogramSatisfying(
    // Define attributes for assertions
            metric ->

                                point ->
    // Test that when no filter is set, the original target is used


    call.start(mockClientCallListener, headers);
          return new StringInputStream(value);
    }
            metric ->
        enabledMetricsMap, disableDefaultMetrics);
                    .hasName(CLIENT_ATTEMPT_COUNT_INSTRUMENT_NAME)
                    .hasHistogramSatisfying(
import java.util.Optional;
                    .hasName(CLIENT_ATTEMPT_SENT_TOTAL_COMPRESSED_MESSAGE_SIZE)
    call = interceptedChannel.newCall(method, CALL_OPTIONS);
                        histogram ->


                                point ->
                    .hasHistogramSatisfying(
                        histogram -> histogram.hasPointsSatisfying(
                        histogram ->
  private static final CallOptions CALL_OPTIONS =
import io.grpc.testing.protobuf.SimpleServiceGrpc;
                                        .hasSum(1028L + 0)
                        histogram.hasPointsSatisfying(
                    .hasHistogramSatisfying(
                                .hasPointsSatisfying(
                    .hasName(CLIENT_ATTEMPT_DURATION_INSTRUMENT_NAME)
                                        .hasAttributes(clientAttributes)
                                            .hasAttributes(attributes)
                                            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0,
                    .hasUnit("{attempt}")
        .put("user-id", "67")
            metric -> assertThat(metric).hasName(CLIENT_ATTEMPT_DURATION_INSTRUMENT_NAME),
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(

    tracer.outboundMessage(1);
 */
import io.opentelemetry.sdk.metrics.data.MetricData;

    call.request(1);
            metric -> assertThat(metric)
        TARGET_KEY, target,
        .satisfiesExactlyInAnyOrder(
  @Test
    // FINAL ASSERTION BLOCK
                    .hasHistogramSatisfying(
                        histogram -> histogram.hasPointsSatisfying(
    OpenTelemetryTracingModule tracingModule = new OpenTelemetryTracingModule(otel);
            metric ->
    tracer.addOptionalLabel("grpc.lb.locality", "the-moon");
    fakeClock.forwardTime(50, TimeUnit.MILLISECONDS);
                    histogram.hasPointsSatisfying(
  }

            metric ->
                assertThat(metric)
                                        .hasAttributes(clientAttributes)
    final ClientStreamTracer.StreamInfo hedgedStreamInfo =

        }
        METHOD_KEY, method.getFullMethodName());
        enabledMetrics, disableDefaultMetrics);
                    .hasName(SERVER_CALL_COUNT)

                    .hasHistogramSatisfying(
                                        point
                                        .hasAttributes(clientAttributes)
        METHOD_KEY, method.getFullMethodName());
                    .hasLongSumSatisfying(
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
    public Attributes getAttributes() {
                            point -> point.hasAttributes(attributes))),
                                .hasPointsSatisfying(
            metric -> assertThat(metric)
    tracer = callAttemptsTracerFactory.newClientStreamTracer(
                    .hasHistogramSatisfying(
    );
        enabledMetricsMap, disableDefaultMetrics);
    // Test that when filter allows the target, the original target is used
                assertThat(metric)
                        CLIENT_ATTEMPT_RECV_TOTAL_COMPRESSED_MESSAGE_SIZE)
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
                    .hasName(
    }
      this.attributes = attributes;
            metric ->
                                            .hasCount(1)

                                            .hasCount(1)
                                        .hasAttributes(serverAttributes)
    Map<String, Boolean> enabledMetrics = ImmutableMap.of(
                                        point
    tracer.outboundHeaders();
    OpenTelemetryMetricsModule module = newOpenTelemetryMetricsModule(resource);
  private DoubleHistogram mockServerCallDurationHistogram;
                    .hasUnit("s")
                                        point
    // Use the imported SimpleRequest
                                            .hasCount(2)
            metric ->
                        .hasSum(2)

                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
                    .hasUnit("By")
  public void targetAttributeFilter_notSet_usesOriginalTarget() {
      this.authority = authority;
                                .hasPointsSatisfying(
    assertThat(openTelemetryTesting.getMetrics())
 * Unless required by applicable law or agreed to in writing, software
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
    OpenTelemetryMetricsModule.CallAttemptsTracerFactory callAttemptsTracerFactory =
                                        point
    io.grpc.Context previousContext = grpcContext.attach();

    // 5. Make the gRPC call with these headers
  private io.grpc.ManagedChannel channel;
    OpenTelemetryMetricsModule.CallAttemptsTracerFactory callAttemptsTracerFactory =
                                        .hasSum(1028L)
    io.grpc.Context grpcContext = io.grpc.Context.current()

                                    point
    public void unaryRpc(SimpleRequest request, StreamObserver<SimpleResponse> responseObserver) {

        = clientAttributes.toBuilder()
        METHOD_KEY, method.getFullMethodName());
                                        .hasBucketCounts(0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
 *
          return ((StringInputStream) stream).string;
                    .hasLongSumSatisfying(
  }
import javax.annotation.Nullable;
                call.sendMessage("Hello");
                                .hasPointsSatisfying(
                            point -> point.hasAttributes(clientAttributesWithBackendService))),
                        point ->
                        CLIENT_ATTEMPT_SENT_TOTAL_COMPRESSED_MESSAGE_SIZE)
                        histogram -> histogram.hasPointsSatisfying(
        STREAM_INFO.toBuilder().setIsTransparentRetry(true).build(), new Metadata());
                                    point
                assertThat(metric)

                    .hasUnit("By")
                                            .hasValue(2)
                                    point ->
                                .hasPointsSatisfying(
    // This simulates the context that the Tracing module would have created
            metric ->

                        longSum ->
    OpenTelemetryMetricsModule module = newOpenTelemetryMetricsModule(resource);
        TARGET_KEY, target,
            metric ->
    Channel interceptedChannel =
                assertThat(metric)
import io.grpc.testing.GrpcServerRule;
    // --- First attempt starts ---
                            point ->
                        histogram ->
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
                                            .hasSum(0 + 0)
    io.opentelemetry.api.common.Attributes attributes = io.opentelemetry.api.common.Attributes.of(
                                        .hasCount(1)
        .build();
                        CLIENT_ATTEMPT_RECV_TOTAL_COMPRESSED_MESSAGE_SIZE)
                                point ->
        .put(LOCALITY_KEY, "the-moon")
                                            .hasValue(4)
            metric ->
  private final MethodDescriptor<String, String> method =

    assertThat(openTelemetryTesting.getMetrics())
import org.junit.runners.JUnit4;
            metric ->
                                .hasPointsSatisfying(
                        histogram ->
                        CLIENT_ATTEMPT_SENT_TOTAL_COMPRESSED_MESSAGE_SIZE)
                .hasHistogramSatisfying(
    public int read() {
import com.google.common.collect.ImmutableMap;
            metric ->
                                    point
    assertThat(openTelemetryTesting.getMetrics())
    assertTrue(
    // Histograms are cumulative by default.
    fakeClock.forwardTime(100, TimeUnit.MILLISECONDS);
                    .hasUnit("By")
  public void clientBasicMetrics_withRetryMetricsEnabled_shouldRecordZeroOrBeAbsent() {
                                            0, 0, 0, 0, 0, 0, 0, 0, 0))),
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
                    .hasName(
                .hasUnit("{retry}")
    assertThat(openTelemetryTesting.getMetrics())
    // 6. Verify the Mock
import org.mockito.junit.MockitoJUnit;
        METHOD_KEY, method.getFullMethodName());
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
                        histogram ->
    // Define attributes for assertions
                                            .hasAttributes(attributes)
                assertThat(metric)
      { 0L, 1024L, 2048L, 4096L, 16384L, 65536L, 262144L, 1048576L, 4194304L, 16777216L,
                            histogram.hasPointsSatisfying(
        public String parse(InputStream stream) {
                                            .hasAttributes(attributes))),

                                            .hasAttributes(attributes))));
                                        .hasCount(1)
                                            .hasAttributes(attributes))));
    // 2. Define the test baggage and gRPC context
  @Captor
                                .hasAttributes(finalAttributes)));
                assertThat(metric)
      }
                .hasHistogramSatisfying(histogram -> histogram.hasPointsSatisfying(
import io.grpc.Status;
                    .hasUnit("{attempt}")
                        .hasAttributes(finalAttributes))),
    assertEquals("No you don't", status.getDescription());

    call.start(mockClientCallListener, headers);
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
                                point ->
                            histogram
 */
    // FINAL ASSERTION BLOCK
    OpenTelemetryMetricsModule.CallAttemptsTracerFactory callAttemptsTracerFactory =
      = "grpc.client.attempt.rcvd_total_compressed_message_size";
    // --- The overall call ends ---
                        histogram ->
    ServerStreamTracer tracer =
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
  public void clientLocalityMetrics_missing() {
    ClientStreamTracer tracer =
                assertThat(metric)
  private static final String SERVER_CALL_COUNT = "grpc.server.call.started";
            metric -> assertThat(metric).hasName(CLIENT_ATTEMPT_RECV_TOTAL_COMPRESSED_MESSAGE_SIZE),
                                point ->

                histogram ->
    // fake transparent retry
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
  @Test
                                            .hasAttributes(clientAttributes1)
                                        point
                                        .hasAttributes(clientAttributes)
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
                    .hasName(CLIENT_CALL_DURATION)
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
  private io.grpc.Server server;
    stub.unaryRpc(SimpleRequest.getDefaultInstance());
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
import io.grpc.ServerStreamTracer;
    OpenTelemetryMetricsModule.CallAttemptsTracerFactory callAttemptsTracerFactory =
                assertThat(metric)
                                        .hasSum(1028L + 0)
 * limitations under the License.
  @Test
                    .hasHistogramSatisfying(
        capturedCallOptions.set(callOptions);
                assertThat(metric)
                assertThat(metric)
        .satisfiesExactlyInAnyOrder(

import static io.grpc.opentelemetry.internal.OpenTelemetryConstants.METHOD_KEY;
        new OpenTelemetryMetricsModule.CallAttemptsTracerFactory(module, target,
    OpenTelemetryMetricsResource resource = GrpcOpenTelemetry.createMetricInstruments(testMeter,
  public void setUp() throws Exception {
                                        .hasSum(1028L + 99)
    tracer = callAttemptsTracerFactory.newClientStreamTracer(STREAM_INFO, new Metadata());
            metric -> assertThat(metric)
    // Make the call
                                    point
    tracer.outboundMessage(1);
                                            .hasBucketBoundaries(sizeBuckets))));
            metric ->
        .put(AttributeKey.stringKey("grpc.lb.backend_service"), "")
                                    point
  }
                        histogram ->

        t -> t.contains("allowed.com"));
                        longSum ->
                .hasName(CLIENT_CALL_TRANSPARENT_RETRIES)
      = "grpc.server.call.rcvd_total_compressed_message_size";
                    .hasName(CLIENT_ATTEMPT_COUNT_INSTRUMENT_NAME)
    tracer.addOptionalLabel("grpc.lb.backend_service", "the-moon");
                                    point
                assertThat(metric)
  private static final String CLIENT_CALL_RETRY_DELAY = "grpc.client.call.retry_delay";
                                        .hasAttributes(clientAttributes)
            metric ->
                    .hasName(CLIENT_ATTEMPT_DURATION_INSTRUMENT_NAME)
                                        .hasSum(0.03 + 0.1 + 0.024 + 1 + 0.1 + 0.01 + 0.032 + 0.01
                    .hasName(CLIENT_ATTEMPT_DURATION_INSTRUMENT_NAME)
    private final String authority;
    final AtomicReference<CallOptions> capturedCallOptions = new AtomicReference<>();
    assertThat(openTelemetryTesting.getMetrics())
        .doesNotContain(
    // 4. Verify the record call and capture the OTel Context
                    .hasName(CLIENT_ATTEMPT_COUNT_INSTRUMENT_NAME)
        ClientInterceptors.intercept(
    fakeClock.forwardTime(16, TimeUnit.MILLISECONDS);
        CLIENT_CALL_TRANSPARENT_RETRIES, true,
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
                            point -> point.hasAttributes(clientAttributesWithLocality))),
    io.opentelemetry.api.common.Attributes clientAttributes
public class OpenTelemetryMetricsModuleTest {

                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))

    tracer.outboundWireSize(1028);
                                point ->
                assertThat(metric)
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
                            longSum
    OpenTelemetryMetricsResource resource = GrpcOpenTelemetry.createMetricInstruments(testMeter,
                                .isCumulative()
        ServerServiceDefinition.builder("package1.service2").addMethod(
    tracer.streamClosed(Status.OK);
      = "grpc.client.attempt.duration";
            instanceof OpenTelemetryMetricsModule.CallAttemptsTracerFactory);
  @Test
    tracer.addOptionalLabel("grpc.lb.backend_service", "should-be-overwritten");
    tracer.outboundMessage(1);
    Map<String, Boolean> enabledMetrics = ImmutableMap.of(
                                .hasPointsSatisfying(
    tracer.inboundMessage(0);
            metric ->
    OpenTelemetryMetricsModule module = new OpenTelemetryMetricsModule(
                .hasHistogramSatisfying(histogram -> histogram.hasPointsSatisfying(
        = io.opentelemetry.api.common.Attributes.of(

    io.opentelemetry.api.common.Attributes attributes = io.opentelemetry.api.common.Attributes.of(
                    .hasUnit("By")
    String target = "target:///";

            metric -> assertThat(metric)
  private OpenTelemetryMetricsModule newOpenTelemetryMetricsModule(
      MethodDescriptor.<String, String>newBuilder()
                    histogram ->
                    .hasName(CLIENT_CALL_DURATION)
  private static final double[] sizeBuckets =
    List<String> optionalMetricNames = Arrays.asList(
          5d,     10d,      20d,      50d,     100d };

  private static final String CLIENT_ATTEMPT_RECV_TOTAL_COMPRESSED_MESSAGE_SIZE
    assertThat(openTelemetryTesting.getMetrics())
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
                    .hasLongSumSatisfying(

                        histogram ->
                                    point ->
    io.opentelemetry.api.common.Attributes clientAttributes

    io.opentelemetry.api.common.Attributes attributes = io.opentelemetry.api.common.Attributes.of(
                            histogram.hasPointsSatisfying(
                            point -> point.hasAttributes(clientAttributesWithLocality))),
                                point ->
                    .hasLongSumSatisfying(
    String target = "target:///";
                                        point
                    .hasName(CLIENT_ATTEMPT_COUNT_INSTRUMENT_NAME)
        callAttemptsTracerFactory.newClientStreamTracer(STREAM_INFO, new Metadata());
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
import java.util.concurrent.atomic.AtomicReference;
                                        .hasSum(0.1)
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
    tracer.streamClosed(Status.OK); // RPC succeeded
        TARGET_KEY, target,
                            histogram.hasPointsSatisfying(
                    histogram ->
                                        .hasSum(0.154 + 0.032)
                        histogram.hasPointsSatisfying(
            metric ->
                    .hasLongSumSatisfying(
                                        .hasAttributes(clientAttributes1)
    io.opentelemetry.api.common.Attributes clientAttributes2
  public void serverBasicMetrics() {
                assertThat(metric)
                                    point
                assertThat(metric)
  public void clientLocalityMetrics_present() {
                assertThat(metric)
                    .hasName(
            metric -> assertThat(metric).hasName(CLIENT_ATTEMPT_SENT_TOTAL_COMPRESSED_MESSAGE_SIZE),
  }
    call.request(1);
                            point -> point.hasAttributes(clientAttributesWithBackendService))),
    public String getAuthority() {
                                        .hasBucketBoundaries(latencyBuckets),
                                        .hasAttributes(clientAttributes1)
        .serverCallDurationCounter(mockServerCallDurationHistogram)
                    .hasHistogramSatisfying(
                                        .hasBucketBoundaries(latencyBuckets))),
    headers.put(Metadata.Key.of("baggage", Metadata.ASCII_STRING_MARSHALLER),
  public void recordAttemptMetrics() {
                                            .hasValue(1))));
            metric ->
                                .hasPointsSatisfying(
                        histogram ->
  public void testClientInterceptors() {
                                point ->
                            longSum
                        histogram -> histogram.hasPointsSatisfying(
      return string == null ? 0 : string.length();
        );
    fakeClock.forwardTime(16, MILLISECONDS);
                        longSum -> longSum.hasPointsSatisfying(
                                        .hasSum(0.1)
                .hasUnit("{transparent_retry}")

    tracer.addOptionalLabel("grpc.lb.foo", "thats-no-moon");
        METHOD_KEY, method.getFullMethodName());
    Metadata headers = new Metadata();
  private ArgumentCaptor<io.opentelemetry.context.Context> contextCaptor;
    fakeClock.forwardTime(20, TimeUnit.MILLISECONDS); // Another hedging delay
                                    point ->
    tracer.outboundHeaders();
    io.opentelemetry.api.common.Attributes attributes = io.opentelemetry.api.common.Attributes.of(

                            histogram
                assertThat(metric)
      return authority;
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
      = "grpc.server.call.sent_total_compressed_message_size";
 *

                                    point
                        .hasCount(1)
    callAttemptsTracerFactory.callEnded(Status.OK);
        new CallAttemptsTracerFactory(module, target, method.getFullMethodName(), emptyList());
                                        point
                                            + 0.024)
                    .hasHistogramSatisfying(
    io.opentelemetry.api.common.Attributes clientAttributes
                    .hasHistogramSatisfying(
                    .hasHistogramSatisfying(
  @Mock
                return mockServerCallListener;
    Channel interceptedChannel =
        CLIENT_CALL_TRANSPARENT_RETRIES, true,
    tracer.outboundHeaders();
                            point -> point.hasAttributes(clientAttributesWithLocality))),
                                        point

            grpcServerRule.getChannel(), module.getClientInterceptor(target));
        ClientInterceptors.intercept(
                                        .hasBucketBoundaries(sizeBuckets)
    // 4. Manually create baggage headers
  @Test
                            longSum
                    .hasUnit("By")
                            longSum
                        histogram ->
                                        .hasSum(0.03 + 0.1 + 0.024)
    }
                                        .hasBucketBoundaries(sizeBuckets))));
    // --- Faking a second hedged attempt ---
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
    tracer.inboundMessage(1);
                                            0, 0, 0, 0, 0, 0, 0, 0, 0))),


                    .hasName(CLIENT_ATTEMPT_COUNT_INSTRUMENT_NAME)
                                .hasPointsSatisfying(

                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
        = io.opentelemetry.api.common.Attributes.of(
                                        .hasBucketBoundaries(latencyBuckets)
        TARGET_KEY, "other",
        METHOD_KEY, method.getFullMethodName(),
    fakeClock.forwardTime(10, TimeUnit.MILLISECONDS);
    tracer.inboundWireSize(154);
    @Override

                        histogram -> histogram.hasPointsSatisfying(
        TARGET_KEY, target,
                                            .hasAttributes(attributes))),
    if (server != null) {
                        longSum -> longSum.hasPointsSatisfying(
        CLIENT_CALL_HEDGES, true,
        enabledMetricsMap, disableDefaultMetrics);

                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
import static java.util.Collections.emptyList;


                        histogram -> histogram.hasPointsSatisfying(
                                            .hasAttributes(attributes)
    // End the call
                                .hasCount(1)
          .findFirst();
                                            .hasBucketBoundaries(sizeBuckets))),
        TARGET_KEY, target,
                        longSum ->
                                        .hasCount(1)
                                        .hasAttributes(clientAttributes1)
        new OpenTelemetryMetricsModule.CallAttemptsTracerFactory(module, target,
                                        .hasBucketBoundaries(latencyBuckets)
                call.close(
                        histogram ->
    OpenTelemetryMetricsModule module = newOpenTelemetryMetricsModule(resource);
        CLIENT_CALL_RETRIES, true,
        TARGET_KEY, target,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        .satisfiesExactly(
                                        .hasAttributes(clientAttributes)
          0.2d,   0.25d,    0.3d,     0.4d,    0.5d,    0.65d,   0.8d,    1d,     2d,
import io.grpc.opentelemetry.GrpcOpenTelemetry.TargetFilter;
        = io.opentelemetry.api.common.Attributes.of(
  private static final ClientStreamTracer.StreamInfo STREAM_INFO =
                                    point
/*
        enabledMetrics, disableDefaultMetrics);
            metric -> assertThat(metric)
    tracer.streamClosed(Status.OK);
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
        METHOD_KEY, method.getFullMethodName(),
                                point
    tracer.outboundMessage(0);
                                        .hasBucketBoundaries(sizeBuckets))));
import io.grpc.inprocess.InProcessServerBuilder;
    ClientCall<String, String> call;
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
        return next.newCall(method, callOptions);

                    .hasUnit("By")
        @Override

                                            .hasBucketBoundaries(sizeBuckets),
    // End the call
                                    point ->
            // Default metrics
    tracer = callAttemptsTracerFactory.newClientStreamTracer(STREAM_INFO, new Metadata());
    tracer.outboundHeaders();
import static io.grpc.ClientStreamTracer.NAME_RESOLUTION_DELAYED;
        = io.opentelemetry.api.common.Attributes.of(
                                    point
    fakeClock.forwardTime(3000, MILLISECONDS);
    OpenTelemetryMetricsModule.CallAttemptsTracerFactory callAttemptsTracerFactory =
  @Test
                    .hasHistogramSatisfying(
                                point ->
    @Override
  private static final double[] latencyBuckets =
                        histogram -> histogram.hasPointsSatisfying(
        STATUS_KEY, Code.UNAVAILABLE.toString());
                assertThat(metric)
                                            .hasAttributes(clientAttributes)
                .hasUnit("{hedge}")
                                        .hasAttributes(clientAttributes1)
  private OpenTelemetryMetricsModule newOpenTelemetryMetricsModule(
    assertEquals("customvalue", capturedCallOptions.get().getOption(CUSTOM_OPTION));
    ServerStreamTracer.Factory tracerFactory = module.getServerTracerFactory();
                            point -> point.hasAttributes(clientAttributesWithBackendService))),
                        histogram -> histogram.hasPointsSatisfying(
    tracer.outboundMessage(1);
        enabledMetricsMap, disableDefaultMetrics);

    fakeClock.forwardTime(10, MILLISECONDS);

        .addStreamTracerFactory(metricsModule.getServerTracerFactory())
    fakeClock.forwardTime(100, MILLISECONDS);
                                                0, 0))));
            metric ->
                            longSum
                                        .hasBucketBoundaries(latencyBuckets))),
                assertThat(metric)
    io.opentelemetry.api.common.Attributes clientAttributesWithLocality
                                    .hasAttributes(finalAttributes)))
    ClientStreamTracer tracer =
                            point -> point.hasAttributes(clientAttributesWithLocality))),
        any(io.opentelemetry.api.common.Attributes.class),

        = io.opentelemetry.api.common.Attributes.of(

        = io.opentelemetry.api.common.Attributes.of(
import io.opentelemetry.api.common.AttributeKey;
    // Test that when filter rejects the target, it is mapped to "other"

        .getMeter(OpenTelemetryConstants.INSTRUMENTATION_SCOPE);
                        longSum -> longSum.hasPointsSatisfying(
                                            .hasSum(0)
    io.opentelemetry.api.common.Attributes clientAttributes1
import org.junit.Test;
                            histogram.hasPointsSatisfying(
 * Licensed under the Apache License, Version 2.0 (the "License");
        STREAM_INFO.toBuilder().setIsTransparentRetry(true).build(), new Metadata());
    private final Attributes attributes;
  private static final String SERVER_CALL_SENT_TOTAL_COMPRESSED_MESSAGE_SIZE
  @Test
  private final String serverName = "E2ETestServer-" + Math.random();
                            longSum
                    .hasName(
                                        .hasBucketBoundaries(latencyBuckets))),
        callAttemptsTracerFactory.newClientStreamTracer(STREAM_INFO, new Metadata());
        Attributes attributes,
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
        @Override
                                        .hasAttributes(clientAttributes2)
    OpenTelemetryMetricsResource resource = GrpcOpenTelemetry.createMetricInstruments(testMeter,
                                        .hasCount(2)
                    .hasHistogramSatisfying(
    // End the call
    call.request(1);
                                        .hasCount(1)

      CallOptions.DEFAULT.withOption(CUSTOM_OPTION, "customvalue");
    ClientStreamTracer tracer =
        anyDouble(),
            metric ->
                                        .hasBucketBoundaries(sizeBuckets)
    tracer.inboundMessage(33);
                                        point
        .anySatisfy(
                                        .hasBucketBoundaries(sizeBuckets),
            metric ->
                    .hasUnit("{attempt}")
        enabledMetricsMap, disableDefaultMetrics);
                            point -> point.hasAttributes(clientAttributes))));
                                        .hasCount(2)
import io.opentelemetry.api.OpenTelemetry;
    SimpleServiceGrpc.SimpleServiceBlockingStub stub =
              @Override
    tracer.addOptionalLabel("grpc.lb.foo", "thats-no-moon");
        contextCaptor.capture());
        STATUS_KEY,
                        CLIENT_ATTEMPT_RECV_TOTAL_COMPRESSED_MESSAGE_SIZE)

                                    point
    String target = "dns:///example.com";
        .satisfiesExactly(
    tracer.streamClosed(Status.OK);
        .satisfiesExactlyInAnyOrder(
    String target = "dns:///example.com";
    tracer = callAttemptsTracerFactory.newClientStreamTracer(
    String target = "target:///";
                                point ->

  private ClientCall.Listener<String> mockClientCallListener;

    }

    Channel interceptedChannel =
    tracer.outboundMessage(1);
                                            .hasAttributes(attributes)
                                        .hasAttributes(clientAttributes1)
                        histogram ->
      public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
                                            .hasCount(1)
        new CallAttemptsTracerFactory(module, target, method.getFullMethodName(), emptyList());
                                    point ->
                    .hasName(CLIENT_ATTEMPT_COUNT_INSTRUMENT_NAME)
                            point ->
    }
  }
    tracer.streamClosed(Status.CANCELLED);

        CLIENT_CALL_TRANSPARENT_RETRIES, true,
                                        .hasSum(0.024)

                                        .hasCount(1)
                    .hasLongSumSatisfying(
    tracer.inboundWireSize(34);
    OpenTelemetryMetricsModule module = new OpenTelemetryMetricsModule(
    // We expect 7 metrics: 5 default + hedges + retry_delay.
                                            .hasSum(154)
                    .hasName(CLIENT_ATTEMPT_DURATION_INSTRUMENT_NAME)
import io.grpc.ClientStreamTracer;
                                .hasPointsSatisfying(
        METHOD_KEY, method.getFullMethodName(),

                    .hasUnit("{attempt}")
  }
    }
                    .hasName(CLIENT_ATTEMPT_COUNT_INSTRUMENT_NAME)
                        .hasAttributes(finalAttributes)))
                    .hasHistogramSatisfying(
                            histogram
                    .hasName(CLIENT_ATTEMPT_DURATION_INSTRUMENT_NAME)
                    .hasUnit("{attempt}")
                                point ->
  public void targetAttributeFilter_rejectsTarget_mapsToOther() {
      = "grpc.client.attempt.sent_total_compressed_message_size";
  }

            metric -> assertThat(metric).hasName(CLIENT_ATTEMPT_DURATION_INSTRUMENT_NAME),
import io.grpc.Status.Code;
                                point ->
    assertEquals(1, capturedCallOptions.get().getStreamTracerFactories().size());
                    .hasUnit("{call}")
                .hasUnit("s")
        callAttemptsTracerFactory.newClientStreamTracer(hedgedStreamInfo, new Metadata());
                            histogram.hasPointsSatisfying(

    ClientStreamTracer hedgeTracer1 =
    // 5. Assert on the captured OTel Context
                                    point ->
        = clientAttributes.toBuilder()
  @Test
                assertThat(metric)
    tracer.outboundWireSize(1028);
        fakeClock.getStopwatchSupplier(), resource, emptyList(), emptyList());
    OpenTelemetryMetricsModule.CallAttemptsTracerFactory callAttemptsTracerFactory =
  private final boolean disableDefaultMetrics = false;
                        longSum ->
                                            .hasAttributes(attributes))),
        enabledMetricsMap, disableDefaultMetrics);
                    .hasLongSumSatisfying(
                                point ->
                .hasUnit("s")
            metric ->
import io.opentelemetry.api.baggage.Baggage;
                assertThat(metric)
                                    point
                                        .hasAttributes(clientAttributes)
                    .hasUnit("s")
                    .hasName(CLIENT_CALL_DURATION)
                    .hasName(CLIENT_CALL_DURATION)
                                        .hasBucketCounts(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
        .put(LOCALITY_KEY, "")
                    .hasUnit("By")
            // Default metrics

  @Test
                assertThat(metric)
                    .hasLongSumSatisfying(
    // 2. Create Server with *both* tracer factories
                                    point
                                    point ->
                                        .hasCount(1)

                    .hasLongSumSatisfying(
            metric ->
        METHOD_KEY, method.getFullMethodName());
                                .hasPointsSatisfying(
                        CLIENT_ATTEMPT_SENT_TOTAL_COMPRESSED_MESSAGE_SIZE)
        tracerFactory.newServerStreamTracer(method.getFullMethodName(), new Metadata());
        TARGET_KEY, target,


    tracer.outboundMessage(0);

                                    point ->
  @Test
        .withValue(OpenTelemetryConstants.BAGGAGE_KEY, testBaggage);

    assertThat(openTelemetryTesting.getMetrics())
    tracer.serverCallStarted(
        CLIENT_CALL_HEDGES, true,
import io.grpc.Channel;
                    .hasHistogramSatisfying(
          .filter(m -> m.getName().equals(metricName))
          .setResponseMarshaller(MARSHALLER)
                                        .hasBucketBoundaries(latencyBuckets)
                                    point ->
  public void targetAttributeFilter_allowsTarget_usesOriginalTarget() {
                                    point
            metric -> assertThat(metric).hasName(CLIENT_ATTEMPT_COUNT_INSTRUMENT_NAME),

                                        .hasBucketBoundaries(latencyBuckets))),
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
            metric ->
import static io.grpc.opentelemetry.internal.OpenTelemetryConstants.TARGET_KEY;
    fakeClock.forwardTime(24, MILLISECONDS);


                    .hasUnit("{attempt}")
  public void clientStreamNeverCreatedStillRecordMetrics() {
                                        .hasBucketBoundaries(sizeBuckets))),
  public void clientBackendServiceMetrics_missing() {
        @Nullable String authority) {

    ClientCall<String, String> call = interceptedChannel.newCall(method, CALL_OPTIONS);
    // Enable the retry metrics, including hedges

                                        .hasAttributes(clientAttributes)
                                point ->
    OpenTelemetryMetricsModule.CallAttemptsTracerFactory callAttemptsTracerFactory =
    assertThat(openTelemetryTesting.getMetrics())
    } finally {
                                            .hasCount(2)
    assertThat(openTelemetryTesting.getMetrics())
                        histogram ->
    public int available() throws IOException {
                                        .hasBucketBoundaries(latencyBuckets))),
    // Now, create the stub and apply that interceptor
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
        fakeClock.getStopwatchSupplier(), resource, emptyList(), emptyList());
        = io.opentelemetry.api.common.Attributes.of(

    Baggage capturedBaggage = Baggage.fromContext(capturedOtelContext);
            metric ->
                                            .hasBucketBoundaries(sizeBuckets))));
  }

    @Override
    // Make the call
                                .hasPointsSatisfying(
        METHOD_KEY, method.getFullMethodName(),
            CLIENT_CALL_RETRIES,

    call.request(1);
            metric ->
    // 3. Attach the gRPC context, trigger metric recording, and detach
                    .hasHistogramSatisfying(
        .satisfiesExactlyInAnyOrder(
                assertThat(metric)
import java.util.Arrays;
                            histogram.hasPointsSatisfying(
    @Override
                        .hasCount(1)
        CLIENT_CALL_RETRIES, true,
    ClientStreamTracer tracer =
    assertEquals("red_pill_or_blue_pill", capturedBaggage.getEntryValue("choice"));
                                .hasPointsSatisfying(
        CLIENT_CALL_TRANSPARENT_RETRIES,
    fakeClock.forwardTime(32, MILLISECONDS);
import static org.mockito.ArgumentMatchers.any;
                                        point
    assertThat(openTelemetryTesting.getMetrics())
        STATUS_KEY, Status.Code.OK.toString());
                                        .hasCount(1)
            metric ->

                .hasName(CLIENT_CALL_RETRY_DELAY)
    OpenTelemetryMetricsModule.CallAttemptsTracerFactory callAttemptsTracerFactory =
      ClientStreamTracer.StreamInfo.newBuilder()
            metric ->
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
                                        .hasCount(1)
          0.003d, 0.004d,   0.005d,   0.006d,  0.008d,  0.01d,   0.013d,  0.016d, 0.02d,
    String target = "target:///";
                                        point
                                            .hasSum(0)
            metric ->
        .satisfiesExactlyInAnyOrder(
                            point -> point.hasAttributes(clientAttributes))));
        METHOD_KEY, method.getFullMethodName(),
                                    point ->

        any(io.opentelemetry.api.common.Attributes.class),
            .hasHistogramSatisfying(
                    .hasLongSumSatisfying(
    io.opentelemetry.api.common.Attributes clientAttributes
                .hasName(CLIENT_CALL_RETRY_DELAY)
                                        .hasSum(0.154 + 0.032)
    Channel interceptedChannel =
            metric -> assertThat(metric)
                                        .hasAttributes(clientAttributes2)
        enabledMetricsMap, disableDefaultMetrics);
                    .hasUnit("By")
        STATUS_KEY, Code.CANCELLED.toString());
        new CallAttemptsTracerFactory(module, target, method.getFullMethodName(), emptyList());
        anyDouble(),
                        CLIENT_ATTEMPT_SENT_TOTAL_COMPRESSED_MESSAGE_SIZE)
                                        .hasCount(1)
    call.halfClose();
  @Mock
                        longSum ->
        emptyList());
                                            .hasCount(1)
                                        .hasBucketBoundaries(sizeBuckets))),
    ClientStreamTracer hedgeTracer2 =
    }
    @Nullable
    fakeClock.forwardTime(100, TimeUnit.MILLISECONDS);
                                        .hasAttributes(clientAttributes)

    io.opentelemetry.api.common.Attributes attributes = io.opentelemetry.api.common.Attributes.of(

    Metadata headers = new Metadata();
                                        .hasCount(1)
    fakeClock.forwardTime(32, MILLISECONDS);
    hedgeTracer2.streamClosed(Status.OK); // Second hedge succeeds
        callAttemptsTracerFactory.newClientStreamTracer(STREAM_INFO, new Metadata());
                                        point
                    .hasName(CLIENT_ATTEMPT_DURATION_INSTRUMENT_NAME)
 * Copyright 2023 The gRPC Authors
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
    verify(mockServerCallDurationHistogram).record(
                    .hasName(SERVER_CALL_COUNT)
import io.opentelemetry.sdk.common.InstrumentationScopeInfo;
  }
        TARGET_KEY, target,

    @Override
                assertThat(metric)
                            histogram
    verify(mockClientCallListener).onClose(statusCaptor.capture(), any(Metadata.class));

                assertThat(metric)
                assertThat(metric)
    io.opentelemetry.api.common.Attributes clientAttributesWithBackendService
  /**
                assertThat(metric)
            }).build());
    OpenTelemetryMetricsModule module = newOpenTelemetryMetricsModule(resource);
                    .hasName(CLIENT_ATTEMPT_COUNT_INSTRUMENT_NAME)
            metric ->
  private static final class StringInputStream extends InputStream implements KnownLength {
                    Status.PERMISSION_DENIED.withDescription("No you don't"), new Metadata());
          .setType(MethodDescriptor.MethodType.UNKNOWN)
        METHOD_KEY, method.getFullMethodName());
    OpenTelemetryMetricsModule module = newOpenTelemetryMetricsModule(resource,
@RunWith(JUnit4.class)
    OpenTelemetryMetricsResource resource = GrpcOpenTelemetry.createMetricInstruments(testMeter,
  @Test
        );

    ServerStreamTracer tracer =

        METHOD_KEY, method.getFullMethodName());

                    .hasUnit("s")
                assertThat(metric)
  private Meter testMeter;
            metric ->
                                        .hasAttributes(clientAttributes)
                                        .hasAttributes(clientAttributes)
                                .hasPointsSatisfying(
    fakeClock.forwardTime(30, TimeUnit.MILLISECONDS);
      this.string = string;
            CLIENT_CALL_HEDGES,
                            point -> point.hasAttributes(clientAttributesWithBackendService))),
                                        point
                    .hasName(SERVER_CALL_DURATION)
import org.junit.Before;
        TARGET_KEY, target,
                                .isCumulative()
        = clientAttributes.toBuilder()
                    .hasHistogramSatisfying(
        .satisfiesExactly(
        .build();
                                        .hasSum(0.154)

              public ServerCall.Listener<String> startCall(
                    .hasName(CLIENT_ATTEMPT_SENT_TOTAL_COMPRESSED_MESSAGE_SIZE)
                            histogram.hasPointsSatisfying(
          .setCallOptions(CallOptions.DEFAULT.withOption(NAME_RESOLUTION_DELAYED, 10L)).build();
      this.methodDescriptor = methodDescriptor;
            method.getFullMethodName(), emptyList());
            metric ->
    fakeClock.forwardTime(1000, TimeUnit.MILLISECONDS);
                    .hasHistogramSatisfying(
        fakeClock.getStopwatchSupplier(), resource, Arrays.asList("grpc.lb.locality"), emptyList());
            metric -> assertThat(metric).hasName(CLIENT_ATTEMPT_RECV_TOTAL_COMPRESSED_MESSAGE_SIZE),
                    .hasName(
                assertThat(metric)
                                            .hasBucketBoundaries(sizeBuckets),
                assertThat(metric)
  public final OpenTelemetryRule openTelemetryTesting = OpenTelemetryRule.create();
 * See the License for the specific language governing permissions and
            metric -> assertThat(metric).hasName(CLIENT_ATTEMPT_COUNT_INSTRUMENT_NAME),
                                        .hasCount(1)
                    .hasUnit("By")
                assertThat(metric)
                                .hasPointsSatisfying(
                                        point
            metric ->
        .put(AttributeKey.stringKey("grpc.lb.backend_service"), "the-moon")
            metric ->
    fakeClock.forwardTime(100, TimeUnit.MILLISECONDS);
        .extracting("name")
        new OpenTelemetryMetricsModule.CallAttemptsTracerFactory(module, target,
    assertThat(openTelemetryTesting.getMetrics())
    assertEquals(Status.Code.PERMISSION_DENIED, status.getCode());
                                        .hasSum(3D)
package io.grpc.opentelemetry;
                                point ->
                    .hasName(CLIENT_ATTEMPT_COUNT_INSTRUMENT_NAME)
        CLIENT_CALL_RETRIES, true,
  }
    Status status = statusCaptor.getValue();
    ClientCall<String, String> call = interceptedChannel.newCall(method, CALL_OPTIONS);
import io.grpc.internal.FakeClock;
import io.grpc.opentelemetry.internal.OpenTelemetryConstants;
                                point ->
        fakeClock.getStopwatchSupplier(), resource, Arrays.asList("grpc.lb.locality"), emptyList());
                                        .hasBucketCounts(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
import io.grpc.inprocess.InProcessChannelBuilder;
    String target = "dns:///example.com";
                    .hasName(CLIENT_ATTEMPT_COUNT_INSTRUMENT_NAME)
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
                                        .hasBucketBoundaries(latencyBuckets),
                    .hasHistogramSatisfying(
    tracer.inboundMessage(1);
            metric ->
                                            0))),
      Optional<MetricData> metric = openTelemetryTesting.getMetrics().stream()
                        histogram -> histogram.hasPointsSatisfying(
        = clientAttributes.toBuilder()
                                            .hasCount(1)
        CLIENT_CALL_RETRIES,
                        .hasSum(2) // We faked two transparent retries
            metric ->

 * you may not use this file except in compliance with the License.
        .satisfiesExactlyInAnyOrder(
                                            .hasSum(0)
        assertThat(metric.get())
}
import io.opentelemetry.api.metrics.DoubleHistogram;
  @Rule
                                            .hasAttributes(attributes)
                    .hasUnit("By")
    fakeClock.forwardTime(24, TimeUnit.MILLISECONDS);
  private static final String CLIENT_CALL_DURATION = "grpc.client.call.duration";
    tracer = callAttemptsTracerFactory.newClientStreamTracer(
 * You may obtain a copy of the License at
                                            .hasBucketCounts(0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
  @Before
    String target = "dns:///foo.example.com";
        .satisfiesExactlyInAnyOrder(
                                        .hasAttributes(clientAttributes)
                                point ->
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
    io.opentelemetry.api.common.Attributes attributes = io.opentelemetry.api.common.Attributes.of(
        TARGET_KEY, target,

    OpenTelemetryMetricsModule module = newOpenTelemetryMetricsModule(resource);
import io.grpc.MethodDescriptor;
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
    io.opentelemetry.api.common.Attributes clientAttributes
import io.grpc.Metadata;
import org.mockito.Captor;
                                            .hasSum(0)
  }
import io.opentelemetry.api.metrics.Meter;
                                        .hasAttributes(serverAttributes)
  private static final CallOptions.Key<String> CUSTOM_OPTION =
    OpenTelemetryMetricsModule.CallAttemptsTracerFactory callAttemptsTracerFactory =
        METHOD_KEY, method.getFullMethodName(),
                .hasName(CLIENT_CALL_RETRIES)

                                        .hasSum(0.03 + 0.1 + 0.016 + 0.024)
    // faking retry
                .hasHistogramSatisfying(histogram -> histogram.hasPointsSatisfying(
                            point -> point.hasAttributes(clientAttributes))));
                                point ->
        );

                assertThat(metric)
                                    point ->
    tracer.addOptionalLabel("grpc.lb.locality", "should-be-overwritten");
import java.util.Map;
                                            .hasSum(0)
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))

                                    point ->
    ClientStreamTracer tracer =
  private static final String SERVER_CALL_RECV_TOTAL_COMPRESSED_MESSAGE_SIZE
                            histogram.hasPointsSatisfying(
    OpenTelemetryMetricsResource resource = GrpcOpenTelemetry.createMetricInstruments(testMeter,

                                            .hasCount(1)
                                point ->
    tracer.addOptionalLabel("grpc.lb.foo", "unimportant");

    callAttemptsTracerFactory.callEnded(Status.OK);
    assertThat(openTelemetryTesting.getMetrics())
                                            .hasAttributes(clientAttributes)
                                            .hasAttributes(clientAttributes)
        TARGET_KEY, target,
                        histogram ->
          .setSampledToLocalTracing(true)
  private static final String CLIENT_CALL_RETRIES = "grpc.client.call.retries";
    // End the call

                                        .hasSum(1028L)
        TARGET_KEY, target,
                                .isCumulative()
                        histogram ->
    ClientStreamTracer tracer =
      "grpc.client.call.transparent_retries";
    }
    callAttemptsTracerFactory.callEnded(Status.OK);
    io.opentelemetry.context.Context capturedOtelContext = contextCaptor.getValue();
                                    point ->


    ClientInterceptor callOptionsCaptureInterceptor = new ClientInterceptor() {
    tracer.outboundHeaders();
                    .hasUnit("{attempt}")
                                    .hasSum(0)
                                point ->
            metric ->
                                        .hasSum(1028L)
                                            .hasValue(1))),
    // --- Faking a hedged attempt ---
        .satisfiesExactlyInAnyOrder(
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
    // Histograms are cumulative by default.
import org.mockito.ArgumentCaptor;
      };
        .addStreamTracerFactory(tracingModule.getServerTracerFactory())
                    .hasName(
        enabledMetricsMap, disableDefaultMetrics);
            metric ->
    for (String metricName : optionalMetricNames) {
    tracer = callAttemptsTracerFactory.newClientStreamTracer(
  private static class SimpleServiceImpl extends SimpleServiceGrpc.SimpleServiceImplBase {
    fakeClock.forwardTime(10, TimeUnit.MILLISECONDS);
        fakeClock.getStopwatchSupplier(), resource, emptyList(), emptyList(), filter);
            metric -> assertThat(metric).hasName(CLIENT_CALL_DURATION),
                                        .hasBucketBoundaries(latencyBuckets))),
        TARGET_KEY, target,

                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
        METHOD_KEY, method.getFullMethodName());
                        CLIENT_ATTEMPT_RECV_TOTAL_COMPRESSED_MESSAGE_SIZE)
                            histogram
                            point
                                        .hasSum(0.100)
    callAttemptsTracerFactory.callEnded(Status.OK);
                                        point

                            point -> point.hasAttributes(attributes))),
            metric -> assertThat(metric).hasName(CLIENT_CALL_DURATION),
  @Test
                assertThat(metric)
  }
                assertThat(metric)
                                    point ->
                        .hasAttributes(finalAttributes))),
        enabledMetricsMap, disableDefaultMetrics);
    call.halfClose();
                                .isCumulative()
  }
                    .hasUnit("s")
                    .hasName(
        = io.opentelemetry.api.common.Attributes.of(
                                            .hasBucketCounts(0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
    tracer.streamClosed(Status.OK);
  private ArgumentCaptor<Status> statusCaptor;
    tracer.streamClosed(Status.CANCELLED);
                            point -> point.hasAttributes(clientAttributesWithBackendService))),

            method, new ServerCallHandler<String, String>() {
import org.junit.After;
  private static final String SERVER_CALL_DURATION = "grpc.server.call.duration";
                    .hasName(
   */
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
    Metadata headers = new Metadata();
    assertThat(openTelemetryTesting.getMetrics())
                        CLIENT_ATTEMPT_SENT_TOTAL_COMPRESSED_MESSAGE_SIZE)
                    .hasHistogramSatisfying(
                    .hasName(
                            histogram.hasPointsSatisfying(
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
                                            .hasAttributes(clientAttributes)
        new CallAttemptsTracerFactory(module, target, method.getFullMethodName(), emptyList());
                                        point
    assertThat(openTelemetryTesting.getMetrics())
    tracer.outboundMessage(0);
        .anySatisfy(
import static org.mockito.Mockito.verify;
    StringInputStream(String string) {
          .setFullMethodName("package1.service2/method3")
  @Rule
                                        .hasCount(1)
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
                    .hasName(CLIENT_ATTEMPT_DURATION_INSTRUMENT_NAME)
                    .hasHistogramSatisfying(
  @Captor
    tracer.outboundMessage(0);
    callAttemptsTracerFactory.callEnded(Status.OK);
                assertThat(metric)
    OpenTelemetryMetricsModule module = new OpenTelemetryMetricsModule(
        METHOD_KEY, method.getFullMethodName());

    Metadata headers = new Metadata();
                                        point
                                        .hasCount(2)


        enabledMetricsMap, disableDefaultMetrics);
    assertThat(openTelemetryTesting.getMetrics())
import org.junit.runner.RunWith;
                    .hasUnit("s")
    return new OpenTelemetryMetricsModule(
                                        .hasSum(0)
        new OpenTelemetryMetricsModule.CallAttemptsTracerFactory(module, target,
                            histogram.hasPointsSatisfying(
                assertThat(metric)
        TARGET_KEY, target,

        callAttemptsTracerFactory.newClientStreamTracer(STREAM_INFO, new Metadata());
                            longSum
    String target = "dns:///example.com";
        .build()
                    .hasHistogramSatisfying(
                                    .hasAttributes(finalAttributes)))
                                            .hasAttributes(clientAttributes)
                    .hasHistogramSatisfying(
                                        point
import static org.junit.Assert.assertTrue;
                    .hasName(CLIENT_ATTEMPT_DURATION_INSTRUMENT_NAME)
    OpenTelemetryMetricsModule module = newOpenTelemetryMetricsModule(resource);
                                        .hasCount(1)
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
            // --- Assertions for the NEW metrics ---

                assertThat(metric)

    fakeClock.forwardTime(30, TimeUnit.MILLISECONDS);

                    .hasUnit("s")
                                            .hasBucketBoundaries(sizeBuckets))),

    server = InProcessServerBuilder.forName(serverName)
                                        point
    tracer.outboundWireSize(1028);
    // Explicitly enable the retry metrics
                            histogram.hasPointsSatisfying(
                    .hasHistogramSatisfying(
                        longSum ->
                                            .hasValue(1))));
                                        .hasCount(1)

  private ServerCall.Listener<String> mockServerCallListener;
    tracer.addOptionalLabel("grpc.lb.locality", "should-be-ignored");
                    .hasHistogramSatisfying(
    io.opentelemetry.api.common.Attributes clientAttributes
import io.grpc.ServerCall;
                                point
        = io.opentelemetry.api.common.Attributes.of(
        .satisfiesExactlyInAnyOrder(
    call.halfClose();
                assertThat(metric)



            metric ->
            metric ->
        METHOD_KEY, method.getFullMethodName(),
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
                                            .hasAttributes(attributes))));
        STATUS_KEY, Code.NOT_FOUND.toString());
    fakeClock.forwardTime(10, TimeUnit.MILLISECONDS); // Hedging delay
                                point ->
                        histogram ->
                                        .hasBucketBoundaries(latencyBuckets),
                                .hasPointsSatisfying(
                        histogram -> histogram.hasPointsSatisfying(
                            point -> point.hasAttributes(clientAttributesWithLocality))),
                    .hasHistogramSatisfying(
                    .hasHistogramSatisfying(

                                        .hasCount(1)
    tracer.outboundWireSize(99);
                    .hasUnit("s")
    Metadata headers = new Metadata();
                    .hasName(CLIENT_ATTEMPT_DURATION_INSTRUMENT_NAME)
                                            .hasValue(3)
    OpenTelemetry otel = openTelemetryTesting.getOpenTelemetry();
    tracer.outboundWireSize(1028);

    tracer.streamClosed(Status.UNAVAILABLE);
                    .hasHistogramSatisfying(
        STREAM_INFO.toBuilder().setIsTransparentRetry(true).build(), new Metadata());
        emptyList());
                    point -> point
/**
                        longSum ->
                assertThat(metric)
        STREAM_INFO.toBuilder().setIsHedging(true).build();
import org.mockito.Mock;
            method.getFullMethodName(), emptyList());

                        longSum ->
                        histogram ->
                        CLIENT_ATTEMPT_SENT_TOTAL_COMPRESSED_MESSAGE_SIZE)
    call.start(mockClientCallListener, headers);
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
                assertThat(metric)
        Code.DEADLINE_EXCEEDED.toString());
    @Override
                    .hasLongSumSatisfying(
        STATUS_KEY, Code.OK.toString());
        .satisfiesExactlyInAnyOrder(
                                            .hasSum(0)
    io.opentelemetry.api.common.Attributes attemptStartedAttributes
    );
    assertThat(openTelemetryTesting.getMetrics())
                    .hasName(CLIENT_CALL_DURATION)
    // Create a StreamInfo specifically for hedged attempts
                .hasName(CLIENT_CALL_RETRY_DELAY)

                                    point ->
        METHOD_KEY, method.getFullMethodName(),
                    .hasName(
    OpenTelemetryMetricsModule module = newOpenTelemetryMetricsModule(resource);
                    .hasLongSumSatisfying(
  }
            module.getClientInterceptor("target:///"));
                                        .hasSum(0)
                        histogram -> histogram.hasPointsSatisfying(
    tracer.streamClosed(Status.UNAVAILABLE);
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
    tracer.streamClosed(Status.OK);
                                point ->
                                    point ->
        callAttemptsTracerFactory.newClientStreamTracer(STREAM_INFO, new Metadata());
  }
    // 1. Create module and tracer factory using the mock resource
    Baggage capturedBaggage = Baggage.fromContext(capturedOtelContext);
import static io.opentelemetry.sdk.testing.assertj.OpenTelemetryAssertions.assertThat;
                    .hasName(CLIENT_ATTEMPT_RECV_TOTAL_COMPRESSED_MESSAGE_SIZE)
                                        .hasCount(1)
  // This test is only unit-testing the metrics recording logic. The retry behavior is faked.
                            histogram.hasPointsSatisfying(
    // Make the call
            metric -> assertThat(metric).hasName(CLIENT_ATTEMPT_SENT_TOTAL_COMPRESSED_MESSAGE_SIZE),
        ClientInterceptors.intercept(
                                    point
        new CallAttemptsTracerFactory(module, target, method.getFullMethodName(), emptyList());
    OpenTelemetryMetricsResource resource = GrpcOpenTelemetry.createMetricInstruments(testMeter,
                            histogram.hasPointsSatisfying(
                                        .hasBucketBoundaries(latencyBuckets))),
    fakeClock.forwardTime(10, MILLISECONDS);
            metric ->
                    .hasName(CLIENT_ATTEMPT_SENT_TOTAL_COMPRESSED_MESSAGE_SIZE)
      grpcContext.detach(previousContext);
        capturedCallOptions.get().getStreamTracerFactories().get(0)
    // Make the call
    tracer.inboundWireSize(154);
    fakeClock.forwardTime(24, TimeUnit.MILLISECONDS);
                                            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0,
  }
                assertThat(metric)
                                    point
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
    OpenTelemetryMetricsResource resource = GrpcOpenTelemetry.createMetricInstruments(testMeter,
        .satisfiesExactlyInAnyOrder(
                assertThat(metric)
                                            .hasAttributes(clientAttributes1)

import io.grpc.CallOptions;
                                            .hasSum(34L + 154)
      OpenTelemetryMetricsResource resource) {
    CallInfo(
                        .hasSum(1) // We faked one standard retry
    tracer.streamClosed(Status.UNAVAILABLE);
    OpenTelemetryMetricsModule metricsModule = new OpenTelemetryMetricsModule(
  @Test
        = io.opentelemetry.api.common.Attributes.of(
  private static final String CLIENT_ATTEMPT_COUNT_INSTRUMENT_NAME = "grpc.client.attempt.started";
                                    point ->

    assertThat(openTelemetryTesting.getMetrics())
                assertThat(metric)
                    .hasName(CLIENT_ATTEMPT_COUNT_INSTRUMENT_NAME)
                    .hasUnit("By")
                                    point ->
    OpenTelemetryMetricsModule module = newOpenTelemetryMetricsModule(resource,
                assertThat(metric)
        .build();
        callAttemptsTracerFactory.newClientStreamTracer(STREAM_INFO, headers);
                        histogram ->
                assertThat(metric)
  public final GrpcServerRule grpcServerRule = new GrpcServerRule().directExecutor();

                                .isCumulative()
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
    private final MethodDescriptor<ReqT, RespT> methodDescriptor;
    OpenTelemetryMetricsModule.CallAttemptsTracerFactory callAttemptsTracerFactory =
        CLIENT_CALL_RETRY_DELAY, true
        TARGET_KEY, target,
            method.getFullMethodName(), emptyList());
    public MethodDescriptor<ReqT, RespT> getMethodDescriptor() {
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
                    .hasUnit("{attempt}")
    callAttemptsTracerFactory.callEnded(status);
        fakeClock.getStopwatchSupplier(), resource, emptyList(), emptyList());
    verify(mockServerCallDurationHistogram).record(

                                        .hasAttributes(clientAttributes)
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
  }
                    .hasName(CLIENT_ATTEMPT_COUNT_INSTRUMENT_NAME)
    io.opentelemetry.api.common.Attributes finalAttributes

            grpcServerRule.getChannel(), callOptionsCaptureInterceptor,
    io.opentelemetry.api.common.Attributes attributes = io.opentelemetry.api.common.Attributes.of(
            metric ->
            // --- Assertions for the retry metrics ---
    ClientStreamTracer tracer =
                        histogram ->
                            histogram.hasPointsSatisfying(
import org.junit.Rule;
                    .hasUnit("{attempt}")
                    .hasUnit("s")
                    .hasUnit("s")
                            longSum
                    point -> point
import io.grpc.ClientCall;
                            histogram.hasPointsSatisfying(

 *

    tracer.streamClosed(Status.OK);
                                        .hasBucketBoundaries(sizeBuckets))),
        .build();
                                            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0,
                                            .hasAttributes(serverAttributes)
                            point -> point.hasAttributes(clientAttributesWithBackendService))),
                                .hasPointsSatisfying(
  public void clientBasicMetrics() {
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
      new MethodDescriptor.Marshaller<String>() {
        .build();
        SimpleServiceGrpc.newBlockingStub(channel)
                    .hasUnit("{attempt}")
    OpenTelemetryMetricsResource resource = GrpcOpenTelemetry.createMetricInstruments(testMeter,
    ClientInterceptor headerAttachingInterceptor =
                                            .hasBucketBoundaries(sizeBuckets),
            metric ->
    ClientStreamTracer tracer =
    fakeClock.forwardTime(30, TimeUnit.MILLISECONDS);
                                            0, 0, 0, 0, 0, 0, 0, 0, 0))));
                        longSum ->

                        histogram ->

      @Override
    OpenTelemetryMetricsResource resource = GrpcOpenTelemetry.createMetricInstruments(testMeter,
                                        .hasBucketBoundaries(sizeBuckets),
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
                call.sendHeaders(new Metadata());

                    .hasName(CLIENT_ATTEMPT_RECV_TOTAL_COMPRESSED_MESSAGE_SIZE)
  @Test
                        longSum ->
                    .hasName(CLIENT_ATTEMPT_COUNT_INSTRUMENT_NAME)

                assertThat(metric)

    tracer.streamClosed(Status.UNAVAILABLE);
  }
        t -> t.contains("example.com"));
  @After

                                        .hasSum(0.03 + 0.1 + 0.016 + 0.024)
                                    point ->
      channel.shutdownNow();
                                            .hasBucketBoundaries(sizeBuckets),
import io.grpc.ServerServiceDefinition;
      67108864L, 268435456L, 1073741824L, 4294967296L };
                                            .hasValue(1)
import io.opentelemetry.sdk.testing.junit4.OpenTelemetryRule;


                                        point
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
 *     http://www.apache.org/licenses/LICENSE-2.0
    // --- Let the attempts resolve ---
                        CLIENT_ATTEMPT_RECV_TOTAL_COMPRESSED_MESSAGE_SIZE)
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(
                            longSum
            metric ->
            metric ->
        tracerFactory.newServerStreamTracer(method.getFullMethodName(), new Metadata());
    String target = "dns:///example.com";
        enabledMetrics, disableDefaultMetrics);
    tracer.streamClosed(Status.NOT_FOUND);
        .satisfiesExactlyInAnyOrder(

                                        .hasAttributes(clientAttributes)
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
        = io.opentelemetry.api.common.Attributes.of(
                        histogram ->

      if (metric.isPresent()) {
                    .hasName(CLIENT_CALL_DURATION)
            metric ->
                    .hasInstrumentationScope(InstrumentationScopeInfo.create(

                                .hasPointsSatisfying(
                            histogram.hasPointsSatisfying(
                    .hasName(CLIENT_ATTEMPT_COUNT_INSTRUMENT_NAME)
              }
    }
    OpenTelemetryMetricsResource resource = GrpcOpenTelemetry.createMetricInstruments(testMeter,
import io.grpc.stub.MetadataUtils;
                    .hasHistogramSatisfying(
                    .hasHistogramSatisfying(
    assertThat(openTelemetryTesting.getMetrics())
import org.mockito.junit.MockitoRule;
  private final Map<String, Boolean> enabledMetricsMap = ImmutableMap.of();
                                .isCumulative()
        }
    tracer.outboundMessage(0);
    assertEquals("67", capturedBaggage.getEntryValue("user-id"));
            metric -> assertThat(metric).hasName(CLIENT_ATTEMPT_DURATION_INSTRUMENT_NAME),
    return new OpenTelemetryMetricsModule(
        METHOD_KEY, method.getFullMethodName());
    }
            CLIENT_CALL_RETRY_DELAY);
  @Test
                                        .hasSum(0.1 + 0.016 + 0.024)
    io.opentelemetry.api.common.Attributes attributes = io.opentelemetry.api.common.Attributes.of(
                        longSum ->
    fakeClock.forwardTime(100, TimeUnit.MILLISECONDS);
    ServerStreamTracer.Factory tracerFactory = module.getServerTracerFactory();
                                .isCumulative()
        TARGET_KEY, target,
                    .hasHistogramSatisfying(
                                            .hasBucketBoundaries(sizeBuckets)
    assertThat(openTelemetryTesting.getMetrics())

                            longSum
                                    .hasCount(1)
        TARGET_KEY, target,
        fakeClock.getStopwatchSupplier(), resource, Arrays.asList("grpc.lb.backend_service"),
    );
                .hasName(CLIENT_CALL_HEDGES)
      }
                                    point ->
            metric ->
                                    point
                .hasHistogramSatisfying(
        public InputStream stream(String value) {
                    .hasUnit("By")
  private static final String CLIENT_ATTEMPT_DURATION_INSTRUMENT_NAME

    OpenTelemetryMetricsModule module = newOpenTelemetryMetricsModule(resource);

    io.opentelemetry.api.common.Attributes finalAttributes
    io.opentelemetry.api.common.Attributes clientAttributes
                                        point
                    point -> point
    Metadata headers = new Metadata();
    tracer.inboundMessage(0);
import io.grpc.ClientInterceptors;
                                    point
                    .hasLongSumSatisfying(
                assertThat(metric)
import static org.junit.Assert.assertEquals;
                    .hasUnit("{call}")

        .addService(new SimpleServiceImpl()) // <-- Uses the helper class below
        fakeClock.getStopwatchSupplier(), resource, Arrays.asList("grpc.lb.backend_service"),
                    .hasName(CLIENT_CALL_DURATION)
                                        .hasAttributes(clientAttributes1)

                                            .hasAttributes(clientAttributes)
          MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {
    OpenTelemetryMetricsResource resource = GrpcOpenTelemetry.createMetricInstruments(testMeter,
                                    point
        STATUS_KEY, Status.Code.OK.toString());
import io.grpc.opentelemetry.OpenTelemetryMetricsModule.CallAttemptsTracerFactory;
                                        point
                .hasHistogramSatisfying(histogram -> histogram.hasPointsSatisfying(
        .start();
            metric ->
                        histogram -> histogram.hasPointsSatisfying(
    String target = "target:///";
            CLIENT_CALL_TRANSPARENT_RETRIES,
    hedgeTracer1.streamClosed(Status.UNAVAILABLE); // First hedge fails
import io.grpc.Attributes;
      {   0d,     0.00001d, 0.00005d, 0.0001d, 0.0003d, 0.0006d, 0.0008d, 0.001d, 0.002d,
          .build();
    try {
import static java.util.concurrent.TimeUnit.MILLISECONDS;
                                        .hasCount(1)
                                        .hasSum(1028L + 99)
            metric ->

    tracer.outboundMessage(0);
    callAttemptsTracerFactory.callEnded(Status.OK);
        "choice=red_pill_or_blue_pill");

        .build();
                        longSum ->
                            point -> point.hasAttributes(attributes))),
            grpcServerRule.getChannel(), module.getClientInterceptor(target));
            method.getFullMethodName(), emptyList());
    io.opentelemetry.api.common.Attributes finalAttributes
import static io.grpc.opentelemetry.internal.OpenTelemetryConstants.STATUS_KEY;
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
      server.shutdownNow();
    // Retries and transparent_retries are 0 and will not be reported.
            metric ->
import java.util.concurrent.TimeUnit;
  private static final String CLIENT_CALL_HEDGES = "grpc.client.call.hedges";
    // fake another transparent retry
  public void tearDown() {
  public void serverBaggagePropagationToMetrics() {
                        OpenTelemetryConstants.INSTRUMENTATION_SCOPE))
                            longSum
      OpenTelemetryMetricsResource resource, TargetFilter filter) {
