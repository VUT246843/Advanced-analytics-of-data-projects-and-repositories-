import io.opencensus.contrib.grpc.metrics.RpcMeasureConstants;
    assertEquals(method.getFullMethodName(), methodTag.asString());
import io.grpc.ClientInterceptors;
    headers.put(censusTracing.tracingHeader, fakeAttemptSpanContext);
    // Completion record
    CensusStatsModule localCensusStats = new CensusStatsModule(
            .build());
        1,
  @Test
            DeprecatedCensusConstants.RPC_CLIENT_UNCOMPRESSED_REQUEST_BYTES));
          public Long apply(LastValueDataDouble arg) {
  @Test
        censusTracing.getServerTracerFactory().newServerStreamTracer(
    Metadata headers = new Metadata();
            .setSampleToLocalSpanStore(false)

      TagValue methodTag = record.tags.get(RpcMeasureConstants.GRPC_CLIENT_METHOD);
  }
  // ClientCallTracer.callEnded().
      TagValue methodTag = record.tags.get(RpcMeasureConstants.GRPC_CLIENT_METHOD);
      new FakeTagContextBinarySerializer();
  }

    assertNull(statsRecorder.pollRecord());
      return;
        EndSpanOptions.builder()
    record = statsRecorder.pollRecord();


        @Nullable String authority) {
    serverStreamTracer.outboundMessageSent(0, 882, -1);
    tracer.streamClosed(Status.UNAVAILABLE);

      StatsTestUtils.MetricsRecord serverRecord = statsRecorder.pollRecord();
    Context serverContext = serverTracer.filterContext(Context.ROOT);
  }
                  call.close(
              ImmutableList.of(
            return null;
            .setStatus(io.opencensus.trace.Status.OK)
      // passed to the InProcess server and consumed by MARSHALLER.parse().
    callAttemptsTracerFactory.callEnded(Status.OK);

        RpcMeasureConstants.GRPC_SERVER_SENT_BYTES_PER_METHOD, 1028, recordRealTime, false);
        1028, record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_SENT_BYTES_PER_RPC));
  }
        .getAggregationMap()
    Metadata headers = new Metadata();
  @Test
          }
        new CensusStatsModule.CallAttemptsTracerFactory(
import java.util.List;
        1, record.getMetricAsLongOrFail(DeprecatedCensusConstants.RPC_CLIENT_FINISHED_COUNT));
    verify(spyClientSpan, never()).end(any(EndSpanOptions.class));
          record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_SERVER_RECEIVED_BYTES_PER_RPC));

            localCensusStats, tagger.empty(), method.getFullMethodName());

        RpcMeasureConstants.GRPC_CLIENT_SENT_MESSAGES_PER_METHOD, 1, recordRealTime, true);
import java.util.HashSet;
    record = statsRecorder.pollRecord();
    if (recordFinishes) {
    assertEquals(
import io.grpc.ServerStreamTracer.ServerCallInfo;
  }

        .streamCreated(Attributes.EMPTY, headers);
    fakeClock.forwardTime(3000, MILLISECONDS);
    assertEquals(

        record.getMetricAsLongOrFail(
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.CallOptions;

  }
import com.google.common.collect.ImmutableList;
    assertNull(record.getMetric(RpcMeasureConstants.GRPC_CLIENT_SENT_MESSAGES_PER_RPC));
    subtestClientBasicStatsDefaultContext(false, false, false);

  }
    streamTracer.streamCreated(Attributes.EMPTY, headers);
    assertEquals(
            return arg.getCount();
    }
    @Override
        1028, record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_SENT_BYTES_PER_RPC));
      this.methodDescriptor = methodDescriptor;

          record.getMetricAsLongOrFail(
    reset(spyAttemptSpanBuilder);
    }
        .get(dimension);
  private final FakeTagger tagger = new FakeTagger();
            censusStats, tagger.empty(), method.getFullMethodName());
          public Long apply(AggregationData arg) {
    fakeClock.forwardTime(1000, MILLISECONDS);

      assertEquals(
        RpcMeasureConstants.GRPC_CLIENT_SENT_BYTES_PER_METHOD, 1028, recordRealTime, true);
import io.opencensus.trace.propagation.BinaryFormat;
          1128 + 865,
    assertEquals(

    assertEquals(
      StatsTestUtils.MetricsRecord record = statsRecorder.pollRecord();
  private static final CallOptions CALL_OPTIONS =
    assertEquals(method.getFullMethodName(), methodTag.asString());
          33 + 154,
      assertNull(record.tags.get(StatsTestUtils.EXTRA_TAG));
    fakeClock.forwardTime(100, MILLISECONDS);
/**
    tracer.inboundMessage(0);
        RpcMeasureConstants.GRPC_CLIENT_RECEIVED_MESSAGES_PER_METHOD, 1, recordRealTime, true);
    assertRealTimeMetric(

  public void clientInterceptorNoCustomTag() {
    }
    assertRealTimeMetric(
            .build());
        }
    streamTracer.streamClosed(status);
      assertFalse(headers.containsKey(census.statsHeader));
      throw new UnsupportedOperationException("Should not be called");
                  .putLocal(StatsTestUtils.EXTRA_TAG, TagValue.create("extra value"))
    tracer.streamClosed(Status.NOT_FOUND);
  @Test

    record = statsRecorder.pollRecord();

    assertTrue(capturedCallOptions.get().getOption(CLIENT_TRACE_SPAN_CONTEXT_KEY).isValid());
        new Function<SumDataDouble, Long>() {
    aggregationData.match(
                io.opencensus.trace.Status.DEADLINE_EXCEEDED
    assertThat(record.getMetric(TRANSPARENT_RETRIES_PER_CALL)).isEqualTo(0);
    tracer.outboundWireSize(99);
  }
            .setSampleToLocalSpanStore(false)
          }
    verify(spyServerSpan, never()).end(any(EndSpanOptions.class));
    assertNull(record.getMetric(RpcMeasureConstants.GRPC_CLIENT_SERVER_LATENCY));

    Metadata headers = new Metadata();
  public void setUp() throws Exception {
          io.opencensus.tags.unsafe.ContextUtils.withValue(
              }).build());
    serverStreamTracer.filterContext(Context.ROOT);
  private final SpanBuilder spyClientSpanBuilder = spy(new MockableSpan.Builder());
      assertNull(statsRecorder.pollRecord());
    testClientInterceptors(true);
            .setStatus(io.opencensus.trace.Status.CANCELLED)
    assertEquals(1, record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_STARTED_RPCS));
  public void clientBasicStatsDefaultContext_noStarts_finishes_noRealTime() {
    assertNull(record.getMetric(RpcMeasureConstants.GRPC_CLIENT_RECEIVED_BYTES_PER_RPC));
        public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
          eq("Sent.package1.service2.method3"), same(fakeClientParentSpan));
  }
        50.0, 1, 0.0,
    StatsComponent localStats = new StatsComponentImpl();
    subtestServerBasicStatsNoHeaders(true, true, true);
            localCensusStats, tagger.empty(), method.getFullMethodName());
        MessageEvent.builder(MessageEvent.Type.SENT, 0).setCompressedMessageSize(882).build(),
    TagValue methodTag = record.tags.get(RpcMeasureConstants.GRPC_CLIENT_METHOD);
 *
    assertEquals(1, record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_STARTED_RPCS));
                .of(sumOfSquaredDeviations);
      assertEquals(method.getFullMethodName(), serverMethodTag.asString());
import org.junit.Before;
  private void subtestClientBasicStatsDefaultContext(
    tracer.outboundHeaders();
  }
    when(spyAttemptSpanBuilder.startSpan()).thenReturn(BlankSpan.INSTANCE);
  private final SpanBuilder spyAttemptSpanBuilder = spy(new MockableSpan.Builder());
    ServerStreamTracer serverStreamTracer =
    tracer.outboundUncompressedSize(865);
    assertEquals(1, record.tags.size());
import org.mockito.junit.MockitoJUnit;
import static org.junit.Assert.assertSame;
    tracer.inboundWireSize(34);

      List<Long> expectedBucketCounts) {
    assertEquals(
      assertNoClientContent(record);
import static org.mockito.Mockito.verifyNoMoreInteractions;
      ClientStreamTracer.StreamInfo.newBuilder()
    assertTrue(headers.containsKey(censusTracing.tracingHeader));
    verifyNoInteractions(mockTracingPropagationHandler);
      StatsTestUtils.MetricsRecord record = statsRecorder.pollRecord();
    assertEquals(1, record.tags.size());
            .setStatus(
        "Recv.io.grpc.Bar", CensusTracingModule.generateTraceSpanName(true, "io.grpc/Bar"));
    methodTag = record.tags.get(RpcMeasureConstants.GRPC_CLIENT_METHOD);
      TagValue statusTag = record.tags.get(RpcMeasureConstants.GRPC_CLIENT_STATUS);
    verify(spyClientSpan, never()).end();
    ServerStreamTracer.Factory tracerFactory = censusTracing.getServerTracerFactory();
    methodTag = record.tags.get(RpcMeasureConstants.GRPC_CLIENT_METHOD);
    assertRealTimeMetric(


    ServerStreamTracer serverTracer =
    tracer.outboundMessage(1);
        },
        public InputStream stream(String value) {
    serverStreamTracer.inboundMessage(0);
    assertThat(annotationAttributesCaptor.getValue().get("type"))

            .setStatus(io.opencensus.trace.Status.CANCELLED)


      assertEquals(
          }
    fakeClock.forwardTime(10, MILLISECONDS);
    if (!recordRealTimeMetrics) {
    assertNull(record.getMetric(RpcMeasureConstants.GRPC_SERVER_SENT_BYTES_PER_RPC));

  @Before
    List<MessageEvent> events = messageEventCaptor.getAllValues();
    assertNull(headers.get(censusStats.statsHeader));
        100 ,
        1128,
    assertThat(record.getMetric(DeprecatedCensusConstants.RPC_CLIENT_ERROR_COUNT)).isNull();
        Metadata.Key.of("never-used-key-bin", Metadata.BINARY_BYTE_MARSHALLER),
    Status status = Status.OK.withDescription("Success");
import org.junit.runner.RunWith;
    ClientStreamTracer tracer =
    ClientStreamTracer streamTracer =
    verify(spyClientSpan).end(
            .build());
        Metadata.Key.of("grpc-tags-bin", Metadata.BINARY_BYTE_MARSHALLER);
    subtestServerBasicStatsNoHeaders(false, false, false);
        new CensusStatsModule(
        new CensusStatsModule(
import io.grpc.ClientInterceptor;
    }
      assertNotNull(record);
  private void assertPerCallMetrics(double expectedLatencyValue) {
      }
        tagger
  @Test
    assertNull(record.getMetric(DeprecatedCensusConstants.RPC_SERVER_ERROR_COUNT));
    assertEquals(
        RpcMeasureConstants.GRPC_SERVER_RECEIVED_BYTES_PER_METHOD, 154, recordRealTime, false);
  private final SpanBuilder spyServerSpanBuilder = spy(new MockableSpan.Builder());
      assertEquals(
  @SuppressWarnings("deprecation")
    tracer.streamClosed(Status.UNAVAILABLE);
    verify(tracer).spanBuilderWithRemoteParent(
    assertTrue(
    }
        MessageEvent.builder(MessageEvent.Type.SENT, 1).setUncompressedMessageSize(27).build(),
          .build();
        RpcMeasureConstants.GRPC_SERVER_SENT_BYTES_PER_METHOD, 99, recordRealTime, false);
      assertNull(record.getMetric(DeprecatedCensusConstants.RPC_CLIENT_ERROR_COUNT));
import org.mockito.InOrder;
  private ArgumentCaptor<Map<String, AttributeValue>> annotationAttributesCaptor;
        censusTracing.newClientCallTracer(spyClientSpan, sampledMethod);
    assertEquals(
    }
    assertWithMessage("New error count view had unexpected count")
                RpcMeasureConstants.GRPC_SERVER_METHOD,
        Functions.</*@Nullable*/ Void>throwAssertionError(),
            localCensusStats, tagger.empty(), method.getFullMethodName());
  @Mock
    fakeClock.forwardTime(16, MILLISECONDS);
  private ArgumentCaptor<MessageEvent> messageEventCaptor;
  private static final ClientStreamTracer.StreamInfo STREAM_INFO =
/*
    assertRealTimeMetric(
  @Rule
    TagValue methodTag = record.tags.get(RpcMeasureConstants.GRPC_CLIENT_METHOD);
    tracer = callAttemptsTracerFactory.newClientStreamTracer(STREAM_INFO, new Metadata());
  private void subtestStatsHeadersPropagateTags(boolean propagate, boolean recordStats) {
    assertNull(record.getMetric(DeprecatedCensusConstants.RPC_CLIENT_ERROR_COUNT));
        .getView(view.getName())
    censusStats =
      assertNull(statsRecorder.pollRecord());
    statsRecorder.rolloverRecords();
  @Test

    tracer.outboundWireSize(1028);
        RpcMeasureConstants.GRPC_SERVER_RECEIVED_BYTES_PER_METHOD, 34, recordRealTime, false);
import org.mockito.Mock;
        33,
          io.opencensus.tags.unsafe.ContextUtils.getValue(Context.ROOT),
    private final Attributes attributes;
    } else {
        1128,
            assertThat(arg.getSumOfSquaredDeviations())
import io.grpc.census.internal.DeprecatedCensusConstants;
          eq("Sent.package1.service2.method3"), ArgumentMatchers.<Span>isNotNull());
        record.getMetricAsLongOrFail(
  private final Span spyServerSpan = spy(MockableSpan.generateRandomSpan(random));
                public ServerCall.Listener<String> startCall(
  @Test
  @Deprecated
        record.getMetricAsLongOrFail(
        record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_ROUNDTRIP_LATENCY));
            DeprecatedCensusConstants.RPC_CLIENT_UNCOMPRESSED_REQUEST_BYTES));
        @Override
  }
          }
    verifyNoMoreInteractions(spyServerSpan);
      TagValue clientPropagatedTag = clientRecord.tags.get(StatsTestUtils.EXTRA_TAG);
import static org.junit.Assert.assertEquals;
    assertSame(SpanContext.INVALID, headers.get(censusTracing.tracingHeader));
          .setResponseMarshaller(MARSHALLER)
    if (nonDefaultContext) {

    ClientStreamTracer streamTracer = callTracer.newClientStreamTracer(STREAM_INFO, headers);
    public String getAuthority() {
      assertTrue(headers.containsKey(census.statsHeader));
    when(spyClientSpanBuilder.startSpan()).thenReturn(BlankSpan.INSTANCE);
    }
  public void recordRetryStats() {
      io.opencensus.trace.Status tracingStatus =
        capturedCallOptions.get().getStreamTracerFactories().get(1)
            DeprecatedCensusConstants.RPC_CLIENT_UNCOMPRESSED_RESPONSE_BYTES));
    assertEquals(1, record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_STARTED_RPCS));
      assertNoServerContent(clientRecord);

            censusStats.getClientInterceptor(), censusTracing.getClientInterceptor());
    tracer.streamCreated(Attributes.EMPTY, headers);
          @Override
      assertEquals(method.getFullMethodName(), serverMethodTag.asString());
    Set<String> originalHeaderKeys = new HashSet<>(headers.keys());
        StatsTestUtils.EXTRA_TAG, TagValue.create("extra-tag-value-897")).build();
  }
  public void clientBasicStatsDefaultContext_starts_finishes_realTime() {
        },
  public void callLatencyView() throws InterruptedException {
  }
        2, record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_SENT_MESSAGES_PER_RPC));
    inOrder.verify(spyAttemptSpan).end(


            tagger, tagCtxSerializer, statsRecorder, fakeClock.getStopwatchSupplier(),
      TagValue extraTag = record.tags.get(StatsTestUtils.EXTRA_TAG);
    ClientInterceptor callOptionsCaptureInterceptor = new ClientInterceptor() {
  }
        1, record.getMetricAsLongOrFail(DeprecatedCensusConstants.RPC_CLIENT_FINISHED_COUNT));
    assertSame(tagger.empty(), headers.get(censusStats.statsHeader));
              Context.ROOT,
    inOrder.verifyNoMoreInteractions();
    // A null Span is used as the parent in this case
          1, record.getMetricAsLongOrFail(DeprecatedCensusConstants.RPC_CLIENT_FINISHED_COUNT));
      assertEquals(method.getFullMethodName(), clientMethodTag.asString());
    tracer.inboundUncompressedSize(552);
    assertEquals(
  @Test
    inOrder.verify(spyAttemptSpan, times(2)).addMessageEvent(messageEventCaptor.capture());
    // fake another transparent retry
    StatsTestUtils.MetricsRecord record = statsRecorder.pollRecord();
    } else {
      assertEquals(grpcStatus.getDescription(), tracingStatus.getDescription());
      assertNull(serverRecord.getMetric(DeprecatedCensusConstants.RPC_SERVER_ERROR_COUNT));
  public void traceHeaders_propagateSpanContext() throws Exception {
    fakeClock.forwardTime(30, MILLISECONDS);
  public void serverBasicStatsNoHeaders_starts_noFinishes_noRealTime() {
          1028 + 99,
        }
import static io.grpc.ClientStreamTracer.NAME_RESOLUTION_DELAYED;
              DeprecatedCensusConstants.RPC_CLIENT_UNCOMPRESSED_REQUEST_BYTES));
      TagValue clientMethodTag = clientRecord.tags.get(RpcMeasureConstants.GRPC_CLIENT_METHOD);
    verify(tracer).spanBuilderWithExplicitParent(
        .addAnnotation(stringCaptor.capture(), annotationAttributesCaptor.capture());
    verify(spyClientSpan, never()).end(any(EndSpanOptions.class));

    assertNoServerContent(record);
import io.opencensus.stats.View;
      assertNotNull(record);
            .build());

    assertRealTimeMetric(
        1, record.getMetricAsLongOrFail(DeprecatedCensusConstants.RPC_CLIENT_FINISHED_COUNT));
  public void clientBasicStatsDefaultContext_noStarts_noFinishes_noRealTime() {
      assertNotNull(record);
      TagValue statusTag = record.tags.get(RpcMeasureConstants.GRPC_SERVER_STATUS);
        /* p3= */ new Function<AggregationData.DistributionData, Void>() {
import java.util.Map;
import io.opencensus.tags.TagValue;
    when(spyAttemptSpanBuilder.startSpan()).thenReturn(BlankSpan.INSTANCE);
    }
        .thenReturn(spyAttemptSpanBuilder);
        tagger, tagCtxSerializer, localStats.getStatsRecorder(), fakeClock.getStopwatchSupplier(),
    StatsTestUtils.MetricsRecord record = statsRecorder.pollRecord();
  }
            tagger,
  }
    methodTag = record.tags.get(RpcMeasureConstants.GRPC_CLIENT_METHOD);
      this.authority = authority;
import static com.google.common.truth.Truth.assertWithMessage;
            census, clientCtx, method.getFullMethodName());

    @Override
      assertNull(statsRecorder.pollRecord());
        16 + 24 ,
    assertEquals(
    assertEquals(
  }
  public void serverBasicStatsNoHeaders_noStarts_noFinishes_noRealTime() {
      tagCtxSerializer.fromByteArray(statsHeaderValue);
      } finally {
    callTracer.callEnded(Status.OK);
  @Test
            .setStatus(io.opencensus.trace.Status.OK)
    when(tracer.spanBuilderWithExplicitParent(
      assertEquals("extra-tag-value-897", clientPropagatedTag.asString());
 * See the License for the specific language governing permissions and

  @Test
    serverTracer.streamClosed(Status.OK);
    TagValue statusTag = record.tags.get(RpcMeasureConstants.GRPC_CLIENT_STATUS);
  private static final MethodDescriptor.Marshaller<String> MARSHALLER =
            DeprecatedCensusConstants.RPC_CLIENT_UNCOMPRESSED_RESPONSE_BYTES));
  @Test
import io.opencensus.trace.SpanBuilder;
  public void serverTracingNotSampledToLocalSpanStore_whenServerCallNotCreated() {
import org.junit.runners.JUnit4;
    verify(tracer).spanBuilderWithExplicitParent(
                    .withDescription("3 seconds"))
    verify(mockClientCallListener).onClose(statusCaptor.capture(), any(Metadata.class));
      assertEquals(
    private final MethodDescriptor<ReqT, RespT> methodDescriptor;
    localStats.getViewManager().registerView(RpcViewConstants.RPC_CLIENT_ERROR_COUNT_VIEW);
    }

              localStats,

  @Captor
import static org.mockito.ArgumentMatchers.any;
        1128,

    inOrder.verify(spyAttemptSpan)
        30 + 100 + 24,
        .thenReturn(fakeAttemptSpanContext);
        EndSpanOptions.builder()
        },
            assertThat(arg.getCount()).isEqualTo(count);
    callAttemptsTracerFactory.callEnded(Status.OK);
    verifyNoMoreInteractions(tracer);
    assertEquals(
        RpcMeasureConstants.GRPC_CLIENT_SENT_BYTES_PER_METHOD, 1028, true, true);
    assertEquals(
    // Make the call
      // Client upstart record
        MessageEvent.builder(MessageEvent.Type.SENT, 0).setCompressedMessageSize(882).build(),

import static com.google.common.truth.Truth.assertThat;
      assertNoServerContent(record);
    call.request(1);

            .build());
            .build());
        record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_ROUNDTRIP_LATENCY));
    }
      assertEquals(method.getFullMethodName(), methodTag.asString());
            localCensusStats, tagger.empty(), method.getFullMethodName());
      assertEquals(Status.Code.OK.toString(), statusTag.asString());
import io.opencensus.stats.StatsComponent;
      assertNotNull(clientRecord);
        Functions.</*@Nullable*/ Void>throwAssertionError(),
    streamTracer.streamCreated(Attributes.EMPTY, headers);
        censusTracing.newClientCallTracer(fakeClientParentSpan, method);
            .setSampleToLocalSpanStore(false)
    assertNotNull(record);
      Context origCtx = ctx.attach();
    assertEquals(method.getFullMethodName(), methodTag.asString());
        tracerFactory.newServerStreamTracer(method.getFullMethodName(), new Metadata());
    fakeClock.forwardTime(30, MILLISECONDS);
      assertNoClientContent(record);

        events.get(0));
        }
  }
    StatsTestUtils.MetricsRecord record = statsRecorder.pollRecord();
    // Construct a malformed header and make sure parsing it will throw
import static org.mockito.Mockito.verifyNoInteractions;
            true, true, true, true, true);
      ctx =  io.opencensus.trace.unsafe.ContextUtils.withValue(ctx, fakeClientParentSpan);

    if (nonDefaultContext) {
          @Override
          public Void apply(AggregationData.DistributionData arg) {
    CensusStatsModule localCensusStats =
  public void clientInterceptorCustomTag() {
    assertRealTimeMetric(
      assertEquals(method.getFullMethodName(), methodTag.asString());
    assertFalse(headers.containsKey(censusStats.statsHeader));
    fakeClock.forwardTime(16, MILLISECONDS);
    verify(spyServerSpan).end(
    ServerStreamTracer serverStreamTracer =
                .inOrder();
    inOrder.verify(spyClientSpan).end(
    assertEquals(
import io.grpc.internal.testing.StatsTestUtils.FakeStatsRecorder;
    ClientStreamTracer tracer =
        RpcMeasureConstants.GRPC_SERVER_RECEIVED_MESSAGES_PER_METHOD, 1, recordRealTime, false);
    Thread.sleep(100);
import static org.junit.Assert.assertNotNull;
        eq("Attempt.package1.service2.method3"), eq(spyClientSpan));
    tracer.outboundMessage(0);
    assertEquals(

import org.junit.Test;
    assertEquals(1, record.getMetricAsLongOrFail(DeprecatedCensusConstants.RPC_CLIENT_ERROR_COUNT));
import io.opencensus.trace.EndSpanOptions;
    assertEquals(expectedValue, record.getMetricAsLongOrFail(measure));

    CensusStatsModule.CallAttemptsTracerFactory callAttemptsTracerFactory =

      // Server completion record
    assertNull(record.getMetric(RpcMeasureConstants.GRPC_SERVER_RECEIVED_BYTES_PER_RPC));
    } else {
        .getViewManager()

  private final Span spyAttemptSpan = spy(MockableSpan.generateRandomSpan(random));
    assertEquals(method.getFullMethodName(), methodTag.asString());
    AggregationData aggregationData = localStats.getViewManager()
    assertEquals(
    assertEquals(

  // This test is only unit-testing the stat recording logic. The retry behavior is faked.
        new CensusStatsModule.CallAttemptsTracerFactory(
              RpcViewConstants.GRPC_CLIENT_COMPLETED_RPC_VIEW,
    ClientStreamTracer clientStreamTracer = callTracer.newClientStreamTracer(STREAM_INFO, headers);
    assertNull(record.getMetric(DeprecatedCensusConstants.RPC_CLIENT_UNCOMPRESSED_REQUEST_BYTES));
    call.start(mockClientCallListener, headers);
    assertEquals(Status.Code.OK.toString(), statusTag.asString());
    }

    assertRealTimeMetric(
    tracer.outboundHeaders();
        new CensusStatsModule.CallAttemptsTracerFactory(
    // The intercepting listener calls callEnded() on ClientCallTracer, which records to Census.
import static org.mockito.ArgumentMatchers.eq;
    // End the call

      assertEquals("extra-tag-value-897", clientPropagatedTag.asString());
      boolean recordStarts, boolean recordFinishes, boolean recordRealTime) {
    clientStreamTracer.outboundMessageSent(0, 882, -1);
    tracer.inboundWireSize(154);

  @Rule
    if (recordStats) {
    assertSame(spyServerSpan, io.opencensus.trace.unsafe.ContextUtils.getValue(filteredContext));
  }
        0, record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_SENT_BYTES_PER_RPC));
      serverPropagatedTag = serverRecord.tags.get(StatsTestUtils.EXTRA_TAG);
        0, record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_RECEIVED_MESSAGES_PER_RPC));
          CensusTracingModule.convertStatus(grpcStatus);
    Metadata headers = new Metadata();
            tagger, tagCtxSerializer, statsRecorder, fakeClock.getStopwatchSupplier(),
    }

    tracer.inboundMessage(0);
import static java.util.concurrent.TimeUnit.MILLISECONDS;
  }
  @Test
    serverStreamTracer.serverCallStarted(
  @Test
    when(spyAttemptSpanBuilder.startSpan()).thenReturn(spyAttemptSpan);
      verify(tracer).spanBuilderWithExplicitParent(
    if (propagate) {

        events.get(0));
    clientStreamTracer.streamCreated(Attributes.EMPTY, headers);
      Status grpcStatus = Status.fromCode(grpcCode);
import static org.mockito.Mockito.when;
    assertNull(record.getMetric(RpcMeasureConstants.GRPC_CLIENT_RECEIVED_MESSAGES_PER_RPC));

    CensusStatsModule localCensusStats =
    assertEquals(Status.Code.UNAVAILABLE.toString(), statusTag.asString());
        Functions.<Long>throwAssertionError(),
  private final SpanContext fakeAttemptSpanContext = spyAttemptSpan.getContext();
    callAttemptsTracerFactory.callEnded(status);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      assertEquals(
import io.opencensus.stats.AggregationData.SumDataDouble;
    assertEquals(
import io.opencensus.trace.AttributeValue;
        .that(
    CallAttemptsTracerFactory callTracer =
    subtestServerBasicStatsNoHeaders(true, true, false);
    assertEquals("customvalue", capturedCallOptions.get().getOption(CUSTOM_OPTION));
        method.getFullMethodName(), headers);
    } catch (Exception e) {
              DeprecatedCensusConstants.RPC_SERVER_UNCOMPRESSED_REQUEST_BYTES));
    TagValue methodTag = record.tags.get(RpcMeasureConstants.GRPC_CLIENT_METHOD);
          return ((StringInputStream) stream).string;
    }

    }
import io.opencensus.stats.AggregationData.LastValueDataDouble;
    } else {
    record = statsRecorder.pollRecord();
    }
  private final FakeTagContextBinarySerializer tagCtxSerializer =
        tagger, tagCtxSerializer, localStats.getStatsRecorder(), fakeClock.getStopwatchSupplier(),
        new CensusStatsModule(
    return aggregationData.match(

            .putLocal(
        callAttemptsTracerFactory.newClientStreamTracer(STREAM_INFO, headers);
    assertSame(spyServerSpan, io.opencensus.trace.unsafe.ContextUtils.getValue(filteredContext));
    AggregationData aggregationData = localStats.getViewManager()
  }
    assertEquals(
        RpcMeasureConstants.GRPC_SERVER_RECEIVED_MESSAGES_PER_METHOD, 1, recordRealTime, false);
    ClientCall<String, String> call;
          io.opencensus.tags.unsafe.ContextUtils.getValue(Context.current()));
    StatsTestUtils.MetricsRecord record = statsRecorder.pollRecord();
    assertNoServerContent(record);
    record = statsRecorder.pollRecord();
  @Test

    assertRealTimeMetric(
  public void serverBasicStatsNoHeaders_starts_finishes_realTime() {
            assertThat(arg.getBucketCounts())
      assertEquals(
        RpcMeasureConstants.GRPC_CLIENT_RECEIVED_MESSAGES_PER_METHOD, 1, true, true);
      assertNoClientContent(record);
      assertEquals(
          getAggregationValueAsLong(
    }
    CensusStatsModule.CallAttemptsTracerFactory callAttemptsTracerFactory =
    verify(spyAttemptSpan, never()).end(any(EndSpanOptions.class));
 * you may not use this file except in compliance with the License.
  @Test
    public int read() {

    inOrder.verify(spyServerSpan, times(1))
import java.util.concurrent.atomic.AtomicReference;
    Metadata headers = new Metadata();
    assertThat(record.getMetric(RETRIES_PER_CALL)).isEqualTo(1);

    }
        EndSpanOptions.builder()
      assertEquals(grpcCode.toString(), tracingStatus.getCanonicalCode().toString());
    // Verifies that the server tracer records the status with the propagated tag
    assertEquals(method.getFullMethodName(), methodTag.asString());
    CallAttemptsTracerFactory callTracer =
    assertThat(record.getMetric(RETRIES_PER_CALL)).isEqualTo(0);
    Metadata headers = new Metadata();
      assertEquals("extra-tag-value-897", serverPropagatedTag.asString());
          34 + 154,
          record.getMetricAsLongOrFail(
    methodTag = record.tags.get(RpcMeasureConstants.GRPC_CLIENT_METHOD);
    assertNotNull(record);

  }
      method.toBuilder().setSampledToLocalTracing(true).build();
            return (long) arg.getSum();
    tracer.outboundMessage(0);
    when(mockTracingPropagationHandler.fromByteArray(any(byte[].class)))
          2, record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_SENT_MESSAGES_PER_RPC));
  private final FakeStatsRecorder statsRecorder = new FakeStatsRecorder();
        .get(dimension);
    public Attributes getAttributes() {
    verify(mockTracingPropagationHandler).fromByteArray(same(binarySpanContext));
 * distributed under the License is distributed on an "AS IS" BASIS,

import io.opencensus.stats.Measure;
    assertRealTimeMetric(
  @Test
    Metadata headers = new Metadata();
      assertEquals(
  @Test
              ImmutableList.of(
    subtestClientBasicStatsDefaultContext(false, true, false);

      this.string = string;
    TagValue statusTag = record.tags.get(RpcMeasureConstants.GRPC_CLIENT_STATUS);
    // This propagates clientCtx to headers if propagates==true
        .that(
      TagValue methodTag = record.tags.get(RpcMeasureConstants.GRPC_SERVER_METHOD);
          }

      assertEquals("extra-tag-value-897", serverPropagatedTag.asString());
  private void subtestServerBasicStatsNoHeaders(
        new CensusStatsModule(
    for (Status.Code grpcCode : Status.Code.values()) {
    headers.put(
      io.opencensus.trace.Status tracingStatus =
    fakeClock.forwardTime(100, MILLISECONDS);
    streamTracer.streamCreated(Attributes.EMPTY, headers);
        0,
      assertEquals(2, serverRecord.tags.size());
    subtestClientBasicStatsDefaultContext(true, true, false);
    if (recordFinishes) {
    verify(spyServerSpan).end(

        censusTracing.newClientCallTracer(spyClientSpan, method);
    // But the header key will return a default context for it
  private void assertDistributionData(StatsComponent localStats, View view,
      TagValue methodTag = record.tags.get(RpcMeasureConstants.GRPC_CLIENT_METHOD);
    assertEquals(method.getFullMethodName(), methodTag.asString());
    assertEquals(
        new CensusStatsModule.CallAttemptsTracerFactory(

    CallAttemptsTracerFactory callTracer =

        67,
import org.junit.After;
    assertEquals(

    assertEquals(0,
                  call.sendHeaders(new Metadata());
      assertEquals(Status.Code.OK.toString(), clientStatusTag.asString());
    tracer.outboundUncompressedSize(1128);
        .addAnnotation(stringCaptor.capture(), annotationAttributesCaptor.capture());
  @Captor

        eq("Attempt.package1.service2.method3"), same(spyClientSpan));
    assertNull(record.getMetric(RpcMeasureConstants.GRPC_SERVER_SERVER_LATENCY));
    assertWithMessage("Legacy error count view had unexpected count")
    Metadata headers = new Metadata();
      throws Exception {

    when(tracer.spanBuilderWithRemoteParent(anyString(), ArgumentMatchers.<SpanContext>any()))
    when(spyClientSpanBuilder.startSpan()).thenReturn(spyClientSpan);
    assertRealTimeMetric(
      Context ctx =
    tracer.streamClosed(Status.OK);
    assertNotSame(spyClientSpan.getContext(), SpanContext.INVALID);
  }
  public final MockitoRule mocks = MockitoJUnit.rule();
    assertEquals(
    assertEquals(
          record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_SERVER_RECEIVED_MESSAGES_PER_RPC));

    ServerStreamTracer.Factory tracerFactory = censusTracing.getServerTracerFactory();
        RpcMeasureConstants.GRPC_CLIENT_SENT_BYTES_PER_METHOD, 1028, true, true);
    // Give OpenCensus a chance to update the views asynchronously.

import java.io.IOException;
    if (clientSide) {
  private ClientCall.Listener<String> mockClientCallListener;
    StatsComponent localStats = new StatsComponentImpl();
      assertEquals(1, record.tags.size());
        Attributes attributes,
    subtestServerBasicStatsNoHeaders(false, true, false);
    assertEquals(
                  TagValue.create(method.getFullMethodName()))))
import io.opencensus.stats.AggregationData.LastValueDataLong;
  public void statsHeadersNotPropagateDefaultContext() {
        record.getMetricAsLongOrFail(DeprecatedCensusConstants.RPC_CLIENT_ERROR_COUNT));
        ctx.detach(origCtx);
  @Test
      TagValue clientStatusTag = clientRecord.tags.get(RpcMeasureConstants.GRPC_CLIENT_STATUS);
      MethodDescriptor.<String, String>newBuilder()
    subtestStatsHeadersPropagateTags(true, false);
  @Test
import static org.mockito.Mockito.verify;

      fail("Should have thrown");
 * limitations under the License.
import io.grpc.internal.testing.StatsTestUtils.FakeTagContextBinarySerializer;
  @Test
      assertEquals(grpcCode.toString(), tracingStatus.getCanonicalCode().toString());
  }
    callTracer.newClientStreamTracer(STREAM_INFO, headers).streamCreated(Attributes.EMPTY, headers);
      // Expected
    assertEquals(Status.Code.OK.toString(), statusTag.asString());
        ImmutableList.of(TagValue.create(method.getFullMethodName()), TagValue.create("OK")),
  private static void assertNoClientContent(StatsTestUtils.MetricsRecord record) {
    TagValue methodTag = record.tags.get(RpcMeasureConstants.GRPC_CLIENT_METHOD);
        new byte[] {});
    tracer.inboundUncompressedSize(67);
    assertEquals(method.getFullMethodName(), methodTag.asString());
    clientStreamTracer.outboundMessage(0);
      return attributes;
    tracer.inboundWireSize(33);
        STREAM_INFO.toBuilder().setIsTransparentRetry(true).build(), new Metadata());
        },
    when(mockTracingPropagationHandler.toByteArray(any(SpanContext.class)))
        RpcMeasureConstants.GRPC_CLIENT_RECEIVED_BYTES_PER_METHOD, 154, recordRealTime, true);
    assertRealTimeMetric(
    tracer.outboundWireSize(1028);
    if (recordStats) {

        });
 */
import io.grpc.Attributes;
    assertEquals(1, record.getMetricAsLongOrFail(DeprecatedCensusConstants.RPC_CLIENT_ERROR_COUNT));
    Status status = statusCaptor.getValue();
    fakeClock.forwardTime(24, MILLISECONDS);
        ClientInterceptors.intercept(
 *

import static org.mockito.Mockito.spy;
    // propagated tags.
      CallOptions.DEFAULT.withOption(CUSTOM_OPTION, "customvalue");
    assertEquals("↘ 255 bytes received", stringCaptor.getValue());
    subtestServerBasicStatsNoHeaders(true, false, false);
}
    InOrder inOrder = inOrder(spyClientSpan, spyAttemptSpan);
                  .emptyBuilder()
      verify(spyClientSpanBuilder).setRecordEvents(eq(true));
        tracerFactory.newServerStreamTracer(method.getFullMethodName(), new Metadata());
    assertEquals(Status.Code.NOT_FOUND.toString(), statusTag.asString());
  @Test
        call = interceptedChannel.newCall(method, CALL_OPTIONS);
  public void clientBasicStatsDefaultContext_starts_finishes_noRealTime() {
      // InProcessTransport doesn't actually read bytes from the InputStream.  The InputStream is
        ImmutableList.of(
    record = statsRecorder.pollRecord();
                .containsExactlyElementsIn(expectedBucketCounts)
  @Captor
    }
    CensusStatsModule localCensusStats =
          record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_SENT_BYTES_PER_RPC));
  private final FakeClock fakeClock = new FakeClock();
    }
    assertEquals(
    List<MessageEvent> events = messageEventCaptor.getAllValues();
    assertEquals(

            .setStatus(io.opencensus.trace.Status.OK)
        RpcMeasureConstants.GRPC_CLIENT_SENT_MESSAGES_PER_METHOD, 1, true, true);
      };
        RpcMeasureConstants.GRPC_CLIENT_SENT_MESSAGES_PER_METHOD, 1, true, true);
    assertTrue(capturedCallOptions.get().getOption(CLIENT_TRACE_SPAN_CONTEXT_KEY) != null);
            censusStats, tagger.empty(), method.getFullMethodName());
    streamTracer.streamClosed(Status.OK);
  @Test
    clientStreamTracer.createPendingStream();
  private static void assertNoServerContent(StatsTestUtils.MetricsRecord record) {
    subtestClientBasicStatsDefaultContext(true, false, false);
      assertEquals("extra value", extraTag.asString());
            .putLocal(
    tracer = callAttemptsTracerFactory.newClientStreamTracer(
      StatsTestUtils.MetricsRecord clientRecord = statsRecorder.pollRecord();
import static org.junit.Assert.assertFalse;

            return null;
  }

import java.io.InputStream;
        RpcMeasureConstants.GRPC_CLIENT_RECEIVED_BYTES_PER_METHOD, 33, true, true);
    assertRealTimeMetric(
import org.mockito.Captor;
    } else {
        tagger.toBuilder(clientCtx)
import static org.mockito.Mockito.times;
        io.opencensus.tags.unsafe.ContextUtils.getValue(serverContext));
                .isWithin(TOLERANCE)
    if (!recordStats) {
    grpcServerRule.getServiceRegistry().addService(
            .setSampleToLocalSpanStore(false)
    fakeClock.forwardTime(100, MILLISECONDS);
  }
          record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_SERVER_SERVER_LATENCY));
        censusTracing.newClientCallTracer(BlankSpan.INSTANCE, method);
      // Client completion record

    CensusStatsModule.CallAttemptsTracerFactory callAttemptsTracerFactory =
      assertNull(statsRecorder.pollRecord());
    if (nonDefaultContext) {
          67 + 552,
    inOrder.verify(spyServerSpan, times(2)).addMessageEvent(messageEventCaptor.capture());
    tracer.outboundUncompressedSize(1128);
    ServerStreamTracer tracer =
          record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_SERVER_SENT_BYTES_PER_RPC));
    // faking retry
        .getAggregationMap()
  @Test
          capturedCallOptions.set(callOptions);
    Metadata headers = new Metadata();
            .setStatus(io.opencensus.trace.Status.CANCELLED)
  @Test
    assertEquals(1, record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_STARTED_RPCS));
          BlankSpan.INSTANCE);
        new CensusStatsModule(
      assertNull(tracingStatus.getDescription());
    tracer.outboundMessage(0);
            return ((AggregationData.MeanData) arg).getCount();
    CensusStatsModule.CallAttemptsTracerFactory callAttemptsTracerFactory =
        .registerView(ObservabilityCensusConstants.GRPC_CLIENT_API_LATENCY_VIEW);
    tracer.inboundWireSize(33);
 */
  public void clientStreamNeverCreatedStillRecordTracing() {
            .setStatus(
          1, record.getMetricAsLongOrFail(DeprecatedCensusConstants.RPC_SERVER_ERROR_COUNT));
    ServerStreamTracer.Factory tracerFactory = censusTracing.getServerTracerFactory();
                  .build());
    assertEquals(method.getFullMethodName(), methodTag.asString());
      assertEquals(
import io.opencensus.stats.AggregationData.CountData;
import io.grpc.internal.testing.StatsTestUtils;
    serverStreamTracer.outboundMessage(1);
                io.opencensus.trace.Status.PERMISSION_DENIED
            .build(),

    clientStreamTracer.inboundMessage(0);
        Functions.<Long>throwAssertionError(),
    record = statsRecorder.pollRecord();

    serverStreamTracer.inboundMessageRead(0, 255, 90);
        public String parse(InputStream stream) {
  @Test
    assertNull(record.getMetric(RpcMeasureConstants.GRPC_CLIENT_ROUNDTRIP_LATENCY));
    ServerStreamTracer serverStreamTracer =
 * You may obtain a copy of the License at
    assertRealTimeMetric(
    tracer.outboundMessage(1);
    ClientStreamTracer streamTracer =
      // Server upstart record
  // Test that Census ClientInterceptors uses the TagContext and Span out of the current Context
          @Override
import io.opencensus.contrib.grpc.metrics.RpcViewConstants;
    verify(spyServerSpanBuilder).setRecordEvents(eq(true));

      new MethodDescriptor.Marshaller<String>() {
import io.grpc.ServerServiceDefinition;
    assertRealTimeMetric(
    tracer.streamClosed(Status.OK);
            .emptyBuilder()
        STREAM_INFO.toBuilder().setIsTransparentRetry(true).build(), new Metadata());
    tracer = callAttemptsTracerFactory.newClientStreamTracer(
        record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_ROUNDTRIP_LATENCY));
    assertRealTimeMetric(
      return string == null ? 0 : string.length();

    assertPerCallMetrics(3000D);
        RpcMeasureConstants.GRPC_SERVER_SENT_MESSAGES_PER_METHOD, 1, recordRealTime, false);
        RpcMeasureConstants.GRPC_CLIENT_SENT_BYTES_PER_METHOD, 1028, true, true);

  private final Span spyClientSpan = spy(MockableSpan.generateRandomSpan(random));
    assertEquals("No you don't", status.getDescription());
    tracer.inboundMessage(1);
      assertEquals(Status.Code.OK.toString(), serverStatusTag.asString());
  public void statsHeadersNotPropagateTags_record() {

    fakeClock.forwardTime(16, MILLISECONDS);
  private void testClientInterceptors(boolean nonDefaultContext) {

    assertEquals(method.getFullMethodName(), methodTag.asString());
  @Mock
    // EXTRA_TAG is propagated by the FakeStatsContextFactory. Note that not all tags are
    assertSame(spyAttemptSpan.getContext(), headers.get(censusTracing.tracingHeader));
import io.grpc.KnownLength;
        tracerFactory.newServerStreamTracer(sampledMethod.getFullMethodName(), new Metadata());

    if (recordStarts) {
import org.mockito.ArgumentMatchers;

    assertNull(record.getMetric(DeprecatedCensusConstants.RPC_CLIENT_UNCOMPRESSED_RESPONSE_BYTES));
  public void traceHeadersPropagateSpanContext() throws Exception {
    ServerStreamTracer serverTracer =
import static io.grpc.census.CensusStatsModule.CallAttemptsTracerFactory.TRANSPARENT_RETRIES_PER_CALL;
    TagContext statsCtx = io.opencensus.tags.unsafe.ContextUtils.getValue(filteredContext);
    tracer.inboundMessage(0);

    assertEquals(
      };
                }
  public void clientTracingSampledToLocalSpanStore() {
        RpcMeasureConstants.GRPC_CLIENT_RECEIVED_MESSAGES_PER_METHOD, 1, recordRealTime, true);
            true, true, true, false /* real-time */, true);
        .isEqualTo(AttributeValue.stringAttributeValue("compressed"));
    Metadata headers = new Metadata();
      assertEquals(1, record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_SERVER_STARTED_RPCS));
    fakeClock.forwardTime(24, MILLISECONDS);
    // Without description
import static org.mockito.ArgumentMatchers.same;

        "Sent.io.grpc.Foo", CensusTracingModule.generateTraceSpanName(false, "io.grpc/Foo"));
    tracer.inboundWireSize(154);

    serverStreamTracer.serverCallStarted(
    // propagated.  The StatsContextFactory decides which tags are to propagated.  gRPC facilitates

    callAttemptsTracerFactory.callEnded(Status.OK);
                @Override

    try {
    fakeClock.forwardTime(24, MILLISECONDS);
    // record stats.
      assertEquals(Status.Code.CANCELLED.toString(), statusTag.asString());
    CensusStatsModule.CallAttemptsTracerFactory callAttemptsTracerFactory =
        0, record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_SENT_MESSAGES_PER_RPC));
    tracer.outboundMessage(0);
  public void newTagsPopulateOldViews() throws InterruptedException {
import io.opencensus.trace.Tracer;
          record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_RECEIVED_MESSAGES_PER_RPC));

        0, record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_RECEIVED_BYTES_PER_RPC));
    methodTag = record.tags.get(RpcMeasureConstants.GRPC_CLIENT_METHOD);


    // the propagation by putting them in the headers.
    // Clear recorded stats to satisfy the assertions in wrapUp()
            return (long) arg.getLastValue();


  @Test
  private final MethodDescriptor<String, String> method =
    callAttemptsTracerFactory.callEnded(status);
  public void generateTraceSpanName() {
    StatsTestUtils.MetricsRecord record = statsRecorder.pollRecord();
    public MethodDescriptor<ReqT, RespT> getMethodDescriptor() {
    if (nonDefaultContext) {
    inOrder.verify(spyServerSpan).end(

    assertEquals(
              RpcViewConstants.RPC_CLIENT_ERROR_COUNT_VIEW,
            .build());
    assertThat(record.getMetric(RETRY_DELAY_PER_CALL)).isEqualTo(0D);
 *
      TagValue extraTag = record.tags.get(StatsTestUtils.EXTRA_TAG);
    assertRealTimeMetric(
  }
  }
 * Copyright 2017 The gRPC Authors
        RpcMeasureConstants.GRPC_CLIENT_RECEIVED_BYTES_PER_METHOD, 33, recordRealTime, true);
    Context filteredContext = tracer.filterContext(Context.ROOT);
      assertEquals(2, record.tags.size());
    fakeClock.forwardTime(30, MILLISECONDS);
    @Nullable
      assertNull(record);
  public void statsHeadersPropagateTags_record() {
        callAttemptsTracerFactory.newClientStreamTracer(STREAM_INFO, new Metadata());
          return next.newCall(method, callOptions);
import io.opencensus.common.Function;
    tracer.outboundUncompressedSize(1128);
    }
    statusTag = record.tags.get(RpcMeasureConstants.GRPC_CLIENT_STATUS);
    } else {
      StatsTestUtils.MetricsRecord record = statsRecorder.pollRecord();
    // Make BinaryPropagationHandler always throw when parsing the header

                  TagValue.create(method.getFullMethodName()),
    ClientStreamTracer streamTracer = callTracer.newClientStreamTracer(STREAM_INFO, headers);
      return methodDescriptor;
    @Override
        new Function<LastValueDataLong, Long>() {
        false, false, true, false /* real-time */, true);
        new CallInfo<>(sampledMethod, Attributes.EMPTY, null));
        1,
    // mockTracingPropagationHandler was stubbed to always return fakeServerParentSpanContext
      assertEquals(2, clientRecord.tags.size());

          }
import io.opencensus.trace.SpanContext;


    clientStreamTracer.outboundMessage(1);
    testClientInterceptors(false);
        .thenReturn(spyClientSpanBuilder);
    Metadata headers = new Metadata();
      assertEquals(1, record.tags.size());
  private final MethodDescriptor<String, String> sampledMethod =
      assertNotNull(record);

  }
      assertEquals(30 + 100 + 16 + 24,
    // fake transparent retry
    assertEquals(Status.Code.PERMISSION_DENIED.toString(), statusTag.asString());
          @Override
    tracer.outboundUncompressedSize(865);
    verify(spyClientSpan).end(
                  return mockServerCallListener;
  private long getAggregationValueAsLong(StatsComponent localStats, View view,
        eq("Recv.package1.service2.method3"), ArgumentMatchers.<SpanContext>isNull());

    assertEquals(Status.Code.PERMISSION_DENIED, status.getCode());
    reset(spyClientSpanBuilder);
        RpcMeasureConstants.GRPC_CLIENT_SENT_MESSAGES_PER_METHOD, 1, true, true);
    clientStreamTracer.inboundMessageRead(0, 255, 90);
      assertEquals(method.getFullMethodName(), methodTag.asString());
    assertRealTimeMetric(
    when(mockTracingPropagationHandler.fromByteArray(any(byte[].class)))
    assertNull(record.getMetric(RpcMeasureConstants.GRPC_SERVER_RECEIVED_MESSAGES_PER_RPC));

        record.getMetricAsLongOrFail(

        eq("Recv.package1.service2.method3"), same(spyAttemptSpan.getContext()));
            .setSampleToLocalSpanStore(true)
        1028, record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_SENT_BYTES_PER_RPC));
    statusTag = record.tags.get(RpcMeasureConstants.GRPC_CLIENT_STATUS);
            true, recordStarts, recordFinishes, recordRealTime, true);
    assertNull(record.getMetric(RpcMeasureConstants.GRPC_SERVER_SENT_MESSAGES_PER_RPC));
    assertRealTimeMetric(
    assertEquals(2, capturedCallOptions.get().getStreamTracerFactories().size());
  }
    CensusStatsModule.CallAttemptsTracerFactory callAttemptsTracerFactory =
        Functions.</*@Nullable*/ Void>throwAssertionError(),

          2,
            eq("Attempt.package1.service2.method3"), ArgumentMatchers.<Span>any()))

    CallAttemptsTracerFactory callTracer =
            grpcServerRule.getChannel(), callOptionsCaptureInterceptor,
        statsCtx);
    StringInputStream(String string) {

      this.attributes = attributes;
        new Function<AggregationData, Long>() {
    tracer.inboundUncompressedSize(552);
  }
        events.get(1));

      assertNoClientContent(serverRecord);
    if (recordStarts) {
    serverStreamTracer.outboundMessageSent(1, -1, 27);
  private final byte[] binarySpanContext = new byte[]{3, 1, 5};

    assertDistributionData(
            true, recordStarts, recordFinishes, recordRealTime, true);
          1128 + 865,
  @SuppressWarnings("deprecation")
          public Long apply(LastValueDataLong arg) {
    verifyNoMoreInteractions(tracer);
      assertEquals(
  }
    }

    assertEquals(

  private static class StringInputStream extends InputStream implements KnownLength {
        eq("Recv.package1.service2.method3"), ArgumentMatchers.<SpanContext>isNull());
import io.grpc.Metadata;
        EndSpanOptions.builder()
    private final String authority;


      TagValue serverPropagatedTag = serverRecord.tags.get(StatsTestUtils.EXTRA_TAG);
    assertEquals(Status.Code.DEADLINE_EXCEEDED.toString(), statusTag.asString());
      assertNull(statsRecorder.pollRecord());
 * Licensed under the Apache License, Version 2.0 (the "License");
      assertEquals(100 + 16 + 24,
    verifyNoMoreInteractions(spyClientSpan);
import org.mockito.junit.MockitoRule;
  private static final CallOptions.Key<String> CUSTOM_OPTION =
    assertRealTimeMetric(
package io.grpc.census;

    byte[] statsHeaderValue = new byte[]{1};
  @SuppressWarnings("deprecation")
  private static final double TOLERANCE = 1e-6;

    callTracer.callEnded(Status.DEADLINE_EXCEEDED.withDescription("3 seconds"));
    tracer.inboundUncompressedSize(67);
    // Verifies that the client tracer factory uses clientCtx, which includes the custom tags, to
        new CensusStatsModule.CallAttemptsTracerFactory(
            tagger, tagCtxSerializer, statsRecorder, fakeClock.getStopwatchSupplier(),
    ClientStreamTracer tracer =
    tracer.outboundUncompressedSize(1128);
        2, record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_SENT_MESSAGES_PER_RPC));


        callAttemptsTracerFactory.newClientStreamTracer(STREAM_INFO, headers);
    CallAttemptsTracerFactory callTracer =
    } else {
    fakeClock.forwardTime(24, MILLISECONDS);
    record = statsRecorder.pollRecord();
      assertNull(record.tags.get(StatsTestUtils.EXTRA_TAG));
    assertNull(record.getMetric(RpcMeasureConstants.GRPC_CLIENT_SENT_BYTES_PER_RPC));
        tracerFactory.newServerStreamTracer(sampledMethod.getFullMethodName(), new Metadata());
      assertNoServerContent(clientRecord);
  private void assertRealTimeMetric(
    headers.put(censusTracing.tracingHeader, fakeAttemptSpanContext);
            .setSampleToLocalSpanStore(true)
    assertRealTimeMetric(
          .setCallOptions(CallOptions.DEFAULT.withOption(NAME_RESOLUTION_DELAYED, 10L)).build();
      assertNoClientContent(serverRecord);
  }
    assertRealTimeMetric(
    assertRealTimeMetric(
      assertNotNull(serverRecord);
import io.grpc.ClientStreamTracer;
    // RPC succeeded
  }
        MethodDescriptor<ReqT, RespT> methodDescriptor,


        EndSpanOptions.builder()
    assertEquals("↘ 255 bytes received", stringCaptor.getValue());
        0, record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_SENT_MESSAGES_PER_RPC));
            0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 1L,

            assertThat(arg.getMean()).isWithin(TOLERANCE).of(mean);
    serverStreamTracer.streamClosed(Status.CANCELLED);
  }
    assertEquals(
  @Test
        record.getMetricAsLongOrFail(
    assertEquals(method.getFullMethodName(), methodTag.asString());
    assertEquals(1, record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_STARTED_RPCS));
      assertEquals("extra value", extraTag.asString());
      assertEquals(io.opencensus.trace.unsafe.ContextUtils.getValue(Context.current()),

    Context filteredContext = serverStreamTracer.filterContext(Context.ROOT);
  }
import io.grpc.internal.FakeClock;

        callAttemptsTracerFactory.newClientStreamTracer(STREAM_INFO,  new Metadata());
                    .withDescription("No you don't"))
    } else {
  }
import io.grpc.census.CensusTracingModule.CallAttemptsTracerFactory;
    subtestStatsHeadersPropagateTags(false, true);

    ArgumentCaptor<String> stringCaptor = ArgumentCaptor.forClass(String.class);
import io.opencensus.trace.BlankSpan;
import io.grpc.internal.testing.StatsTestUtils.MockableSpan;
import org.junit.Rule;
      verify(tracer).spanBuilderWithExplicitParent(
        new CensusStatsModule.CallAttemptsTracerFactory(
        RpcMeasureConstants.GRPC_CLIENT_SENT_MESSAGES_PER_METHOD, 1, true, true);

    CensusStatsModule localCensusStats = new CensusStatsModule(
        .putAttribute("transparent-retry", AttributeValue.booleanAttributeValue(false));
    final AtomicReference<CallOptions> capturedCallOptions = new AtomicReference<>();
    verify(tracer).spanBuilderWithRemoteParent(
          record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_ROUNDTRIP_LATENCY));
    assertEquals(
        .isEqualTo(1);
        0, record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_SENT_BYTES_PER_RPC));
    Metadata headers = new Metadata();
    tracer.outboundHeaders();
  @Test
          1, record.getMetricAsLongOrFail(DeprecatedCensusConstants.RPC_SERVER_FINISHED_COUNT));
import io.opencensus.trace.Span;
    methodTag = record.tags.get(RpcMeasureConstants.GRPC_CLIENT_METHOD);

    assertThat(annotationAttributesCaptor.getValue().get("id"))
import static io.grpc.census.internal.ObservabilityCensusConstants.API_LATENCY_PER_CALL;
      List<TagValue> dimension, double mean, long count, double sumOfSquaredDeviations,
      CallOptions.Key.createWithDefault("option1", "default");
    reset(spyAttemptSpanBuilder);
                    ServerCall<String, String> call, Metadata headers) {
      TagValue methodTag = record.tags.get(RpcMeasureConstants.GRPC_SERVER_METHOD);
    Metadata.Key<byte[]> arbitraryStatsHeader =
    assertRealTimeMetric(
        @Override
              localStats,

  }
    tracer.outboundMessage(1);
  public void traceHeaders_missingCensusImpl_notPropagateSpanContext()
      assertNull(clientRecord.getMetric(DeprecatedCensusConstants.RPC_CLIENT_ERROR_COUNT));
        instanceof CallAttemptsTracerFactory);
            MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {
import io.grpc.ClientCall;
      assertEquals(1, record.tags.size());
    for (Status.Code grpcCode : Status.Code.values()) {
        .isEqualTo(1);

      boolean recordStarts, boolean recordFinishes, boolean recordRealTime) {
        .isEqualTo(AttributeValue.longAttributeValue(0));
import io.grpc.ServerStreamTracer;
            fakeClock.getStopwatchSupplier(),
          public Long apply(CountData arg) {
        });
    tracer.outboundMessage(1);
import io.opencensus.impl.stats.StatsComponentImpl;
    Metadata headers = new Metadata();
    when(spyServerSpanBuilder.startSpan()).thenReturn(spyServerSpan);
          CensusTracingModule.convertStatus(grpcStatus);
  private CensusTracingModule censusTracing;
    serverStreamTracer.streamClosed(Status.CANCELLED);
      TagValue clientPropagatedTag = clientRecord.tags.get(StatsTestUtils.EXTRA_TAG);
    tracer.outboundWireSize(99);
    assertEquals(Status.Code.UNAVAILABLE.toString(), statusTag.asString());
import java.util.Set;
        EndSpanOptions.builder()
  public void statsHeadersPropagateTags_notRecord() {
import io.opencensus.common.Functions;
    fakeClock.forwardTime(50, MILLISECONDS);
    }
      List<TagValue> dimension) {
            DeprecatedCensusConstants.RPC_CLIENT_UNCOMPRESSED_REQUEST_BYTES));
    subtestStatsHeadersPropagateTags(true, true);


    subtestClientBasicStatsDefaultContext(true, true, true);
      verify(spyClientSpanBuilder).setRecordEvents(eq(true));
    tracer.outboundWireSize(1028);

        events.get(1));
    tracer.inboundUncompressedSize(67);
        .isEqualTo(AttributeValue.longAttributeValue(0));
    assertThat(record.getMetric(RETRY_DELAY_PER_CALL)).isEqualTo(1000D + 10 + 10);
                RpcMeasureConstants.GRPC_SERVER_METHOD,
  }
    CallAttemptsTracerFactory callTracer =
        },
          2,
  public void traceHeaderMalformed() throws Exception {
import io.grpc.ServerCallHandler;
import io.grpc.Status;
      assertEquals(
            0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L));
      TagValue methodTag = record.tags.get(RpcMeasureConstants.GRPC_SERVER_METHOD);
    Status status = Status.PERMISSION_DENIED.withDescription("No you don't");
        MessageEvent.builder(MessageEvent.Type.SENT, 1).setUncompressedMessageSize(27).build(),
    // Server tracer deserializes clientCtx from the headers, so that it records stats with the
      assertPerCallMetrics(30D + 100 + 16 + 24);
        EndSpanOptions.builder()
          record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_RECEIVED_BYTES_PER_RPC));
        false, false, true, false /* real-time */, true);
    Status status = Status.DEADLINE_EXCEEDED.withDescription("3 seconds");
import io.opencensus.trace.MessageEvent;
  public void traceHeaders_clientMissingCensusImpl_preservingHeaders() throws Exception {
        ServerServiceDefinition.builder("package1.service2").addMethod(
            tagger, tagCtxSerializer, statsRecorder, fakeClock.getStopwatchSupplier(),
  public void serverTracingSampledToLocalSpanStore() {

      TagValue serverMethodTag = serverRecord.tags.get(RpcMeasureConstants.GRPC_SERVER_METHOD);

        .thenThrow(new SpanContextParseException("Malformed header"));
    @Override
    reset(spyClientSpanBuilder);
    assertNotNull(record);
          public Void apply(AggregationData arg) {

            .build());
      return;
  }


@RunWith(JUnit4.class)
        record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_ROUNDTRIP_LATENCY));
          record.getMetricAsLongOrFail(
              DeprecatedCensusConstants.RPC_CLIENT_UNCOMPRESSED_RESPONSE_BYTES));

    tracer.inboundMessage(1);
  @Test
      Status grpcStatus = Status.fromCode(grpcCode).withDescription("This is my description");
    record = statsRecorder.pollRecord();
    verify(spyServerSpanBuilder).setRecordEvents(eq(true));
      assertEquals(method.getFullMethodName(), methodTag.asString());
      TagValue serverStatusTag = serverRecord.tags.get(RpcMeasureConstants.GRPC_SERVER_STATUS);
      assertNoServerContent(record);
                TagValue.create(method.getFullMethodName()))
            .build(),
        RpcMeasureConstants.GRPC_SERVER_SENT_MESSAGES_PER_METHOD, 1, recordRealTime, false);
  public void statsHeaderMalformed() {
    clientStreamTracer.outboundMessageSent(1, -1, 27);
      assertEquals(
  @Test
    assertEquals(1, record.tags.size());
        @Override
        censusTracing.newClientCallTracer(BlankSpan.INSTANCE, method);
    tracer.outboundMessage(1);
      assertEquals(method.getFullMethodName(), methodTag.asString());
    assertNull(record.getMetric(DeprecatedCensusConstants.RPC_SERVER_SERVER_ELAPSED_TIME));


            .setSampleToLocalSpanStore(false)

import io.grpc.census.internal.ObservabilityCensusConstants;
    assertEquals(
  public void serverBasicStatsNoHeaders_starts_finishes_noRealTime() {
  private CensusStatsModule censusStats;

 * Unless required by applicable law or agreed to in writing, software
    tracer.outboundWireSize(1028);
          record.getMetricAsLongOrFail(
    assertNull(headers.get(censusTracing.tracingHeader));
        2, record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_SENT_MESSAGES_PER_RPC));
        3000,
        RpcMeasureConstants.GRPC_CLIENT_SENT_MESSAGES_PER_METHOD, 1, true, true);
    assertEquals(method.getFullMethodName(), methodTag.asString());

            method.getFullMethodName(), headers);

          @Override
    assertEquals(1, record.tags.size());
    serverStreamTracer.streamClosed(Status.CANCELLED);
          1028 + 99,
    tracer.streamClosed(status);
    assertEquals(
    assertNull(record.getMetric(RpcMeasureConstants.GRPC_CLIENT_SERVER_LATENCY));
      StatsTestUtils.MetricsRecord record = statsRecorder.pollRecord();
    // The interceptor adds tracer factory to CallOptions
  public void clientBasicTracingDefaultSpan() {
        record.getMetricAsLongOrFail(DeprecatedCensusConstants.RPC_CLIENT_FINISHED_COUNT));
        localStats,
        new CallInfo<>(method, Attributes.EMPTY, null));
      assertEquals(
    statusTag = record.tags.get(RpcMeasureConstants.GRPC_CLIENT_STATUS);

    TagContext clientCtx = tagger.emptyBuilder().putLocal(
    tracer.outboundWireSize(1028);
import static io.grpc.census.internal.ObservabilityCensusConstants.CLIENT_TRACE_SPAN_CONTEXT_KEY;
        new Function<CountData, Long>() {
  static class CallInfo<ReqT, RespT> extends ServerCallInfo<ReqT, RespT> {
      assertEquals(method.getFullMethodName(), methodTag.asString());
    fakeClock.forwardTime(10, MILLISECONDS);
            method, new ServerCallHandler<String, String>() {
        new Function<AggregationData, Void>() {
    assertThat(record.getMetric(TRANSPARENT_RETRIES_PER_CALL)).isEqualTo(2);
            return arg.getLastValue();
    verify(spyClientSpan).end(

import org.mockito.ArgumentCaptor;
        record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_RECEIVED_BYTES_PER_RPC));
    inOrder.verify(spyAttemptSpan, times(1))

    callAttemptsTracerFactory.callEnded(status);
import static org.junit.Assert.fail;
              DeprecatedCensusConstants.RPC_SERVER_UNCOMPRESSED_RESPONSE_BYTES));
          return new StringInputStream(value);
    assertEquals(
    CallAttemptsTracerFactory callTracer =

    localStats.getViewManager().registerView(RpcViewConstants.GRPC_CLIENT_COMPLETED_RPC_VIEW);
        1, record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_RECEIVED_MESSAGES_PER_RPC));
  @Test
  }
        RpcMeasureConstants.GRPC_CLIENT_SENT_MESSAGES_PER_METHOD, 1, recordRealTime, true);
    tracer.outboundUncompressedSize(1128);
        .putAttribute("previous-rpc-attempts", AttributeValue.longAttributeValue(0));

    assertTrue(
  private ServerCall.Listener<String> mockServerCallListener;
    TagValue statusTag = record.tags.get(RpcMeasureConstants.GRPC_CLIENT_STATUS);
  }
    callTracer.newClientStreamTracer(STREAM_INFO, headers).streamCreated(Attributes.EMPTY, headers);

    statusTag = record.tags.get(RpcMeasureConstants.GRPC_CLIENT_STATUS);
import java.util.Random;
  public void serverBasicTracingNoHeaders() {
import io.grpc.Context;
import io.grpc.internal.testing.StatsTestUtils.FakeTagger;


  private BinaryFormat mockTracingPropagationHandler;
          .setRequestMarshaller(MARSHALLER)


        .thenReturn(binarySpanContext);
    callAttemptsTracerFactory.newClientStreamTracer(STREAM_INFO, headers)
    // Give OpenCensus a chance to update the views asynchronously.
            eq("Sent.package1.service2.method3"), ArgumentMatchers.<Span>any()))
            statsRecorder,
  }

    public int available() throws IOException {

    serverStreamTracer.outboundMessage(0);
  @Test
    CallInfo(
          }

  @Test
    CensusStatsModule.CallAttemptsTracerFactory callAttemptsTracerFactory =
      TagValue clientMethodTag = clientRecord.tags.get(RpcMeasureConstants.GRPC_CLIENT_METHOD);
    tracer.streamClosed(status);
      assertNotNull(clientRecord);
  @Test
import io.opencensus.trace.propagation.SpanContextParseException;
import static io.grpc.census.CensusStatsModule.CallAttemptsTracerFactory.RETRY_DELAY_PER_CALL;
    final String string;
  private ArgumentCaptor<Status> statusCaptor;
  public void serverBasicStatsNoHeaders_noStarts_finishes_noRealTime() {

      Measure measure, long expectedValue, boolean recordRealTimeMetrics, boolean clientSide) {

    @Override
      call = interceptedChannel.newCall(method, CALL_OPTIONS);
                      Status.PERMISSION_DENIED.withDescription("No you don't"), new Metadata());


    assertEquals(
    call.halfClose();
    CensusStatsModule census =
    assertNull(record.getMetric(DeprecatedCensusConstants.RPC_SERVER_UNCOMPRESSED_REQUEST_BYTES));
        new CensusStatsModule.CallAttemptsTracerFactory(

    // As comparison, normal header parsing
    }
        Functions.</*@Nullable*/ Void>throwAssertionError(),
        .thenReturn(spyServerSpanBuilder);
      try {
        capturedCallOptions.get().getStreamTracerFactories().get(0)
    assertEquals(1, record.tags.size());
    record = statsRecorder.pollRecord();
    tracer.streamCreated(Attributes.EMPTY, headers);
    ServerStreamTracer.Factory tracerFactory = localCensusStats.getServerTracerFactory();
    clientStreamTracer.streamClosed(Status.OK);
        censusTracing.newClientCallTracer(spyClientSpan, method);
          getAggregationValueAsLong(

  @Mock
  }
  private final Random random = new Random(1234);
        RpcMeasureConstants.GRPC_CLIENT_SENT_BYTES_PER_METHOD, 99, recordRealTime, true);

    // Upstart record

        new Function<LastValueDataDouble, Long>() {
  }
      serverRecord = statsRecorder.pollRecord();
    assertThat(headers.keys()).isNotEmpty();
    verify(mockTracingPropagationHandler).toByteArray(same(fakeAttemptSpanContext));
    assertThat(record.getMetric(API_LATENCY_PER_CALL))
    assertNotNull(record);
  }
  public void clientStreamNeverCreatedStillRecordStats() {
  public void statsHeadersNotPropagateTags_notRecord() {
    inOrder.verify(spyAttemptSpan).addAnnotation("Delayed LB pick complete");
            propagate, recordStats, recordStats, recordStats, recordStats);
  @After
import static org.junit.Assert.assertTrue;
    tracer.streamClosed(Status.CANCELLED);


      serverMethodTag = serverRecord.tags.get(RpcMeasureConstants.GRPC_SERVER_METHOD);
import io.grpc.MethodDescriptor;
    verifyNoMoreInteractions(mockTracingPropagationHandler);
        instanceof CensusStatsModule.CallAttemptsTracerFactory);
              tagger
                  TagValue.create("PERMISSION_DENIED"))))
 * Test for {@link CensusStatsModule} and {@link CensusTracingModule}.
    assertEquals(1, record.getMetricAsLongOrFail(DeprecatedCensusConstants.RPC_CLIENT_ERROR_COUNT));

          .setType(MethodDescriptor.MethodType.UNKNOWN)

    when(spyClientSpanBuilder.startSpan()).thenReturn(BlankSpan.INSTANCE);
          .setFullMethodName("package1.service2/method3")
        callAttemptsTracerFactory.newClientStreamTracer(STREAM_INFO, headers);
                  call.sendMessage("Hello");
  public final GrpcServerRule grpcServerRule = new GrpcServerRule().directExecutor();

    assertThat(annotationAttributesCaptor.getValue().get("id"))


          2, record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_SERVER_SENT_MESSAGES_PER_RPC));
    callTracer.callEnded(Status.OK);
            DeprecatedCensusConstants.RPC_CLIENT_UNCOMPRESSED_REQUEST_BYTES));
    headers = new Metadata();
    InOrder inOrder = inOrder(spyServerSpan);
      assertEquals(
    censusTracing = new CensusTracingModule(tracer, mockTracingPropagationHandler);
        RpcMeasureConstants.GRPC_CLIENT_SENT_MESSAGES_PER_METHOD, 1, true, true);
import static org.mockito.Mockito.inOrder;
        record.getMetricAsLongOrFail(
    assertEquals(
    subtestStatsHeadersPropagateTags(false, false);
    assertThat(headers.keys()).isEmpty();
    // The interceptor adds client SpanContext to CallOptions
    assertThat(headers.keys()).containsExactlyElementsIn(originalHeaderKeys);
      assertEquals(method.getFullMethodName(), clientMethodTag.asString());
  @Deprecated
    }
    censusTracing.getServerTracerFactory().newServerStreamTracer(
    } else {
    tracer.outboundHeaders();
    Thread.sleep(100);
        .isEqualTo(30D + 100 + 24 + 1000 + 100 + 10 + 10 + 16 + 24);
    }
        .getView(view.getName())
    methodTag = record.tags.get(RpcMeasureConstants.GRPC_CLIENT_METHOD);
  private final Span fakeClientParentSpan = MockableSpan.generateRandomSpan(random);
  @Mock
    } else {
import io.grpc.testing.GrpcServerRule;
  private Tracer tracer;
import static org.mockito.Mockito.reset;
          public Long apply(SumDataDouble arg) {

    // It also put clientCtx in the Context seen by the call handler
    headers.put(arbitraryStatsHeader, statsHeaderValue);

    verify(tracer).spanBuilderWithRemoteParent(
        Functions.</*@Nullable*/ Void>throwAssertionError(),
            tagCtxSerializer,
      assertEquals(1, record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_STARTED_RPCS));
    assertNull(record.getMetric(DeprecatedCensusConstants.RPC_SERVER_UNCOMPRESSED_RESPONSE_BYTES));
        1, record.getMetricAsLongOrFail(DeprecatedCensusConstants.RPC_CLIENT_FINISHED_COUNT));
    inOrder.verify(spyClientSpan).addAnnotation("Delayed name resolution complete");
    verify(spyServerSpanBuilder).setRecordEvents(eq(true));
  public void convertToTracingStatus() {
import static org.junit.Assert.assertNull;
    assertRealTimeMetric(
    assertNotNull(record);
      assertNoServerContent(record);
    tracer.outboundMessage(0);
                  TagValue.create("PERMISSION_DENIED"),
public class CensusModulesTest {
    assertRealTimeMetric(
    when(tracer.spanBuilderWithExplicitParent(
          @Override
  }
    inOrder.verify(spyAttemptSpan)
    assertEquals(
import io.opencensus.tags.TagContext;
  // to create the ClientCallTracer, and that it intercepts ClientCall.Listener.onClose() to call
        census.getServerTracerFactory().newServerStreamTracer(method.getFullMethodName(), headers);
    Channel interceptedChannel =
    assertPerCallMetrics(0D);


    assertRealTimeMetric(
    assertThat(annotationAttributesCaptor.getValue().get("type"))
            assertThat(((AggregationData.DistributionData) arg).getCount()).isEqualTo(count);
  }
    // With description
    assertThat(record.getMetric(API_LATENCY_PER_CALL)).isEqualTo(expectedLatencyValue);
      StatsTestUtils.MetricsRecord clientRecord = statsRecorder.pollRecord();
import javax.annotation.Nullable;
import io.grpc.ServerCall;
      return authority;

          @Override

import static org.mockito.ArgumentMatchers.anyString;
    if (recordStats) {
    Context filteredContext = serverTracer.filterContext(Context.ROOT);
      assertEquals(
            .setSampleToLocalSpanStore(false)
        .isEqualTo(AttributeValue.stringAttributeValue("compressed"));
    fakeClock.forwardTime(100, MILLISECONDS);
    localStats
  public void wrapUp() {
      assertPerCallMetrics(0D);

import static io.grpc.census.CensusStatsModule.CallAttemptsTracerFactory.RETRIES_PER_CALL;
import io.opencensus.stats.AggregationData;
    ClientStreamTracer tracer =
import static org.junit.Assert.assertNotSame;
        EndSpanOptions.builder()
import static org.mockito.Mockito.never;
        censusTracing.newClientCallTracer(spyClientSpan, method);
    assertRealTimeMetric(
  }
  @Test
      assertEquals(67 + 552,
    // Test views that contain both of the remap tags: method & status.
  public void clientBasicStatsDefaultContext_starts_noFinishes_noRealTime() {
        ObservabilityCensusConstants.GRPC_CLIENT_API_LATENCY_VIEW,
                TagValue.create(method.getFullMethodName()))

      assertNotNull(serverRecord);

        callAttemptsTracerFactory.newClientStreamTracer(STREAM_INFO, headers);
    ArgumentCaptor<String> stringCaptor = ArgumentCaptor.forClass(String.class);
import io.grpc.Channel;
