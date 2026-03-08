import java.util.HashMap;
    call.sendMessage(message);

  private TestListener testCallListener = new TestListener();
    call.start(mockCallListener, new Metadata());
  private long bufferLimit = 1L << 20; // 1M
    serverCall.request(2);
        .put("retryableStatusCodes", Arrays.<Object>asList("UNAVAILABLE"))
    assertOutboundWireSizeRecorded(message.length());
            record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_RECEIVED_BYTES_PER_METHOD))
    };
    ServerCall<String, Integer> serverCall = serverCalls.poll(5, SECONDS);
    assertRetryStatsRecorded(1, 0, 0);

        if (originalAttemptFailed.get()) {
    MetricsRecord record = clientStatsRecorder.pollRecord(5, SECONDS);
    private CountDownLatch closeLatch = new CountDownLatch(1);
  @Test
  private void assertOutboundMessageRecorded() throws Exception {
  private ManagedChannel channel;
import io.grpc.ClientStreamTracer.StreamInfo;
  }
 * you may not use this file except in compliance with the License.

import io.opencensus.contrib.grpc.metrics.RpcMeasureConstants;
        break;
        clientStreamingMethod, CallOptions.DEFAULT.withStreamTracerFactory(streamTracerFactory));
        .put("maxBackoff", "10s")
          delay,
    retryPolicy = ImmutableMap.<String, Object>builder()
import io.grpc.netty.NettyChannelBuilder;
import io.grpc.Status.Code;
  public void tearDown() {
import io.grpc.internal.testing.StatsTestUtils.FakeTagger;
          .build();
            .perRpcBufferLimit(bufferLimit)
    assertRpcStartedRecorded();
      @Override
import io.grpc.MethodDescriptor.MethodType;
    serverCall = serverCalls.poll(5, SECONDS);
  @Test
  }
import io.grpc.IntegerMarshaller;
      assertThat(record.getMetricAsLongOrFail(DeprecatedCensusConstants.RPC_CLIENT_FINISHED_COUNT))
    @Override
import io.grpc.ClientInterceptor;
        }
    serverCall = serverCalls.poll(5, SECONDS);
            .enableRetry()
    @Override
 *     http://www.apache.org/licenses/LICENSE-2.0
        .put("maxBackoff", "10s")
    assertRpcStatusRecorded(Status.Code.OK, 14000, 2);
      InternalCensusStatsAccessor.getClientInterceptor(
        .withWaitForReady()
          .setType(MethodType.CLIENT_STREAMING)
        .put("maxAttempts", 4D)

        NettyChannelBuilder.forAddress(localAddress)
            }
  private final ClientInterceptor statsInterceptor =
              }
    ServerCall<String, Integer> serverCall = serverCalls.poll(5, SECONDS);

import io.grpc.internal.testing.StatsTestUtils.FakeStatsRecorder;
    channel = cleanupRule.register(
  private void createNewChannel() {
          .setResponseMarshaller(new IntegerMarshaller())
    serverCall.request(2);

import io.grpc.CallOptions;
        Status.UNAVAILABLE.withDescription("original attempt failed"),
      fakeClock.getScheduledExecutorService().schedule(
  @SuppressWarnings("FutureReturnValueIgnored")
        .put("initialBackoff", "10s")
              try {
              } catch (InterruptedException e) {

        .isEqualTo(length);
        originalAttemptFailed.set(false);
          "grpc.io/client/transparent_retries_per_call", "Transparent retries per call", "1");
    serverCall.request(2);
    fakeClock.forwardTime(2, SECONDS);
    createNewChannel();
    assertRpcStartedRecorded();
import io.grpc.ServerCall.Listener;
    ClientCall<String, Integer> call = channel.newCall(clientStreamingMethod, CallOptions.DEFAULT);
import io.opencensus.stats.Measure;
    assertOutboundWireSizeRecorded(message.length());
 * See the License for the specific language governing permissions and
        .withStreamTracerFactory(new TransparentRetryTracerFactory());
    assertRpcStartedRecorded();
    MetricsRecord record = clientStatsRecorder.pollRecord(5, SECONDS);
        .workerEventLoopGroup(serverGroup)
    elapseBackoff(12, SECONDS);
import io.grpc.ClientCall;
    TagValue statusTag = record.tags.get(RpcMeasureConstants.GRPC_CLIENT_STATUS);
        assertThat(statusTag.asString()).isEqualTo(Code.UNKNOWN.toString());
    class CloseDelayedTracer extends ClientStreamTracer {
import io.grpc.MethodDescriptor;

}
import io.netty.channel.local.LocalAddress;
    // The call listener is closed.
            new Ticker() {
        return new CloseDelayedTracer();
    assertRetryStatsRecorded(0, 1, 0);
        // In the latter case, we rerun the test. We can also call localServer.shutdown() to trigger
    call.sendMessage(message);
    assertThat(
    // Let the netty substream listener be closed.
    // send one more message, should exceed buffer limit
  private Server localServer;
        assertRetryStatsRecorded(0, 0, 0);
import static org.mockito.Mockito.never;
import static org.mockito.ArgumentMatchers.any;
    fakeClock.forwardTime(5, SECONDS);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @SuppressWarnings("unchecked")
    String message = "String of length 20.";
  }
            record.getMetricAsLongOrFail(
        try {
    }
          throw new AssertionError("local server can not be restarted", e);
import java.util.concurrent.atomic.AtomicBoolean;
    name.put("service", "service");

        return new ClientStreamTracer() {
        .withDeadline(Deadline.after(
import io.netty.util.concurrent.ScheduledFuture;
  private static final MeasureDouble RETRY_DELAY_PER_CALL =
    streamClosedLatch.countDown();
  private void assertRpcStartedRecorded() throws Exception {
    }
import static org.mockito.AdditionalAnswers.delegatesTo;
    // let attempt fail
    assertInboundWireSizeRecorded(1);
        new Metadata());
  }
  }
      new LinkedBlockingQueue<>();
    assertThat(record.getMetricAsLongOrFail(TRANSPARENT_RETRIES_PER_CALL))
      public ClientStreamTracer newClientStreamTracer(StreamInfo info, Metadata headers) {
import static org.mockito.Mockito.verify;
    serverCall.close(
            .intercept(statsInterceptor)
 * distributed under the License is distributed on an "AS IS" BASIS,
      public ClientStreamTracer newClientStreamTracer(StreamInfo info, Metadata headers) {
        .channelType(LocalServerChannel.class)
            .usePlaintext()
    assertThat(record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_ROUNDTRIP_LATENCY))
            record.getMetricAsLongOrFail(
  private final MethodDescriptor<String, Integer> clientStreamingMethod =
              public long nanoTime() {
  }
import java.util.Arrays;
import io.grpc.Metadata;
import io.grpc.ServerCall;
                return fakeClock.getTicker().read();
    MetricsRecord record = clientStatsRecorder.pollRecord(5, SECONDS);
import java.util.concurrent.TimeUnit;
              }
        new Metadata());
import io.grpc.Deadline;
      }

        return new TransparentRetryTriggeringTracer();
          0,
    startNewServer();
      closeLatch = new CountDownLatch(1);
      Measure.MeasureLong.create(
import static org.mockito.Mockito.timeout;
            public Listener<String> startCall(ServerCall<String, Integer> call, Metadata headers) {
  @Test
import io.grpc.internal.testing.StatsTestUtils.FakeTagContextBinarySerializer;
          .build();
  }

        new Metadata());
            if (status.getCode().equals(Code.CANCELLED)) {
    assertThat(backoffLatch.await(5, SECONDS)).isTrue();
      TagValue statusTag = record.tags.get(RpcMeasureConstants.GRPC_CLIENT_STATUS);
        .buildOrThrow();
    serverCall.close(Status.OK, new Metadata());
    }
import io.grpc.ServerCallHandler;

    message = "new message";
  private void assertInboundMessageRecorded() throws Exception {
          return;
import io.grpc.Deadline.Ticker;
import io.grpc.testing.GrpcCleanupRule;
            .build());
    createNewChannel();

              @Override
        .isEqualTo(outboundMessages);
        return super.schedule(command, delay, unit);
    fakeClock.forwardTime(time, unit);
      @Override
            SECONDS,
    Map<String, Object> methodConfig = new HashMap<>();
                streamClosedLatch.await();
      Measure.MeasureLong.create(
    ClientStreamTracer.Factory streamTracerFactory = new ClientStreamTracer.Factory() {
    }
import io.grpc.internal.testing.StatsTestUtils.MetricsRecord;
        .buildOrThrow();
    serverCall.close(
        .addService(serviceDefinition)
        };
import java.util.Map;
    assertRpcStatusRecorded(Code.CANCELLED, 19_000, 1);
import org.junit.Rule;
    assertOutboundWireSizeRecorded(message.length());
  private final ServerServiceDefinition serviceDefinition =
    void verifyDescription(String description, long timeoutMs) throws InterruptedException {
        // Send GOAWAY from server. The client may either receive GOAWAY or create the underlying

        // netty stream and write headers first, even we await server termination as below.
    elapseBackoff(12, SECONDS);
    serverGroup.shutdownGracefully();
      } else {

      methodConfig.put("retryPolicy", retryPolicy);
  private void assertRetryStatsRecorded(
    Status status = null;
          new Runnable() {
    retryPolicy = ImmutableMap.<String, Object>builder()
import org.junit.runner.RunWith;
        .put("maxAttempts", 4D)
    // no more retry
  }
      call.start(mockCallListener, new Metadata());
    call.request(1);
    public ScheduledFuture<?> schedule(
      public void streamCreated(Attributes transportAttrs, Metadata metadata) {
            .channelType(LocalChannel.class, LocalAddress.class)
    call.sendMessage(message);
  }
    serverCall.close(Status.CANCELLED, new Metadata());

    while (true) {
          startNewServer();
    serverCall.request(2);
    serverCall.request(2);
  @Rule
 * Unless required by applicable law or agreed to in writing, software
            @Override
        }
    serverCall.request(2);
    final AtomicBoolean originalAttemptFailed = new AtomicBoolean();
  private static final MeasureLong TRANSPARENT_RETRIES_PER_CALL =
    ClientCall<String, Integer> call = channel.newCall(clientStreamingMethod, callOptions);
    localServer = cleanupRule.register(NettyServerBuilder.forAddress(localAddress)
      }
      mock(ClientCall.Listener.class, delegatesTo(testCallListener));
    MetricsRecord record = clientStatsRecorder.pollRecord(5, SECONDS);
    assertOutboundMessageRecorded();
import static java.util.concurrent.TimeUnit.SECONDS;
package io.grpc.testing.integration;
  }
                throw new AssertionError("streamClosedLatch interrupted", e);
      closeLatch.countDown();
      }
    assertRpcStatusRecorded(Code.INVALID_ARGUMENT, 0, 0);
        }
    // trigger retry
    class CloseDelayedTracerFactory extends ClientStreamTracer.Factory {
    assertThat(record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_SENT_MESSAGES_PER_RPC))
          return;

        .put("maxAttempts", 4D)
  private void assertOutboundWireSizeRecorded(long length) throws Exception {
    call.start(mockCallListener, new Metadata());
import io.grpc.Status;
            }))
  public final GrpcCleanupRule cleanupRule = new GrpcCleanupRule();
      MetricsRecord record = clientStatsRecorder.pollRecord(5, SECONDS);
        .build());
import io.grpc.Server;
        }
      @Override
    assertOutboundWireSizeRecorded(message.length());
            @Override
          .addMethod(methodDefinition)
import org.junit.runners.JUnit4;
    assertRpcStatusRecorded(Code.UNAVAILABLE, 5000, 1);
    assertOutboundMessageRecorded();
import io.netty.channel.local.LocalServerChannel;
    MetricsRecord record = clientStatsRecorder.pollRecord(5, SECONDS);
              serverCalls.offer(call);
  @After
    CallOptions callOptions = CallOptions.DEFAULT
    assertThat(statusTag.asString()).isEqualTo(code.toString());
      }
import io.grpc.census.internal.DeprecatedCensusConstants;
 *
    ClientCall<String, Integer> call = channel.newCall(clientStreamingMethod, CallOptions.DEFAULT);
      }
  private void elapseBackoff(long time, TimeUnit unit) throws Exception {
  }
          /* recordRealTimeMetrics= */ true, /* recordRetryMetrics= */ true);
  private static final FakeTagContextBinarySerializer tagContextBinarySerializer =
          new Runnable() {
 * Licensed under the Apache License, Version 2.0 (the "License");
    }
    ServerCall<String, Integer> serverCall = serverCalls.poll(5, SECONDS);

    Map<String, Object> name = new HashMap<>();
    assertRpcStartedRecorded(); // retry attempt
      int numRetries, int numTransparentRetries, long retryDelayMs) throws Exception {
  };
          .isEqualTo(1);
      public ClientStreamTracer newClientStreamTracer(StreamInfo info, Metadata headers) {
      backoffLatch.countDown();
    assertThat(record.getMetricAsLongOrFail(RETRY_DELAY_PER_CALL)).isEqualTo(retryDelayMs);
    serverCall.sendHeaders(new Metadata());
  }
  public void transparentRetryStatsRecorded() throws Exception {
    Map<String, Object> rawServiceConfig = new HashMap<>();

        // Due to race condition, GOAWAY is not received/processed before the stream is closed due
      public void streamClosed(Status status) {
    retryPolicy = ImmutableMap.<String, Object>builder()
          "grpc.io/client/retries_per_call", "Number of retries per call", "1");
      closeLatch.await(timeoutMs, TimeUnit.MILLISECONDS);
  private final ServerMethodDefinition<String, Integer> methodDefinition =

  private void assertInboundWireSizeRecorded(long length) throws Exception {
    assertThat(record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_SENT_BYTES_PER_METHOD))
    serverCall.close(Status.INVALID_ARGUMENT, new Metadata());
            public void run() {
import io.opencensus.tags.TagValue;
          public void streamClosed(Status status) {
          },
    localServer.start();
    // retry attempt latency
        .isEqualTo(1);
        .put("initialBackoff", "10s")

import io.opencensus.stats.Measure.MeasureDouble;
import static org.mockito.Mockito.mock;
        // GOAWAY, but it takes a lot longer time to gracefully shut down.
import java.util.concurrent.CountDownLatch;
          fakeClock.getStopwatchSupplier(), true, true, true,
import org.junit.Test;
    clientGroup.shutdownGracefully();
        fakeClock.forwardTime(10, SECONDS);
import io.netty.channel.local.LocalChannel;

    assertOutboundMessageRecorded();
import io.grpc.Attributes;
        Status.UNAVAILABLE.withDescription("original attempt failed"),
    assertOutboundMessageRecorded();
    call.start(mockCallListener, new Metadata());
                RpcMeasureConstants.GRPC_CLIENT_SENT_MESSAGES_PER_METHOD))
              return new Listener<String>() {};
      Status.Code code, long roundtripLatencyMs, long outboundMessages) throws Exception {

        } catch (Exception e) {
    // A noop substream will commit. But call is not yet closed.
          "grpc.io/client/retry_delay_per_call", "Retry delay per call", "ms");
    class TransparentRetryTriggeringTracer extends ClientStreamTracer {
    assertThat(record.getMetricAsLongOrFail(RETRIES_PER_CALL)).isEqualTo(numRetries);

  );
          throw new AssertionError(e);
        try {
import static org.junit.Assert.assertNotNull;
  private final EventLoopGroup clientGroup = new DefaultEventLoopGroup(1) {
    serverCall.close(
        .put("backoffMultiplier", 1D)
    }
            public void run() {} // no-op
    createNewChannel();
  private void assertRpcStatusRecorded(

import io.grpc.ServerServiceDefinition;
    String message = "String of length 20.";
        .put("maxBackoff", "10s")
          clientStreamingMethod,
    bufferLimit = message.length() * 2L - 1; // Can buffer no more than 1 message.
    public void onClose(Status status, Metadata trailers) {
        localServer.shutdownNow();
    @SuppressWarnings("FutureReturnValueIgnored")
    call.start(mockCallListener, new Metadata());
          Thread.currentThread().interrupt();
        .withStreamTracerFactory(new CloseDelayedTracerFactory());

  }
  private static final FakeTagger tagger = new FakeTagger();
        .isEqualTo(roundtripLatencyMs);
            10,
  private final FakeClock fakeClock = new FakeClock();
  @Test
  @Rule
          }
      new FakeTagContextBinarySerializer();
          }
    }
import java.util.concurrent.LinkedBlockingQueue;
  }
    assertThat(
  private final LocalAddress localAddress = new LocalAddress(this.getClass().getName());
    fakeClock.forwardTime(1, SECONDS);
        .isEqualTo(1);
            @Override
          .setRequestMarshaller(new StringMarshaller())
    assertRetryStatsRecorded(1, 0, 0);
    assertRpcStatusRecorded(Code.DEADLINE_EXCEEDED, 10_000, 0);

    assertOutboundMessageRecorded();
      }
  private static final MeasureLong RETRIES_PER_CALL =
      if (statusTag.asString().equals(Code.UNAVAILABLE.toString())) {
    assertInboundMessageRecorded();
      ServerMethodDefinition.create(
    startNewServer();
        .isEqualTo(1);
      @Override
public class RetryTest {
                RpcMeasureConstants.GRPC_CLIENT_RECEIVED_MESSAGES_PER_METHOD))
 * limitations under the License.
import io.grpc.netty.NettyServerBuilder;
    assertRpcStatusRecorded(Status.Code.UNAVAILABLE, 1000, 1);
        Status.UNAVAILABLE.withDescription("original attempt failed"),
          .setFullMethodName("service/method")
    assertOutboundWireSizeRecorded(message.length());

    String message = "String of length 20.";
        .buildOrThrow();
  public void statsRecorded() throws Exception {
            }
        originalAttemptFailed.set(true);
  private final EventLoopGroup serverGroup = new DefaultEventLoopGroup(1);
      public void streamClosed(Status status) {
      }
import io.grpc.census.InternalCensusStatsAccessor;
    methodConfig.put("name", Arrays.<Object>asList(name));
    assertRetryStatsRecorded(0, 0, 0);

    assertThat(
        .put("initialBackoff", "10s")
    verify(mockCallListener, timeout(5000)).onClose(any(Status.class), any(Metadata.class));
  private Map<String, Object> retryPolicy = null;
    ClientCall<String, Integer> call = channel.newCall(
import com.google.common.collect.ImmutableMap;
    createNewChannel();
    startNewServer();
        .put("backoffMultiplier", 1D)
    final CountDownLatch streamClosedLatch = new CountDownLatch(1);
          tagger, tagContextBinarySerializer, clientStatsRecorder,
  @Test
 *
    verify(mockCallListener, never()).onClose(any(Status.class), any(Metadata.class));
  public void retryUntilBufferLimitExceeded() throws Exception {
    // We will have streamClosed return at a particular moment that we want.
    fakeClock.forwardTime(7, SECONDS);
        final Runnable command, final long delay, final TimeUnit unit) {
    assertNotNull(record);
        Status.UNAVAILABLE.withDescription("2nd attempt failed"),
          @Override
    // trigger retry
        .bossEventLoopGroup(serverGroup)
      @Override
import io.grpc.ServerMethodDefinition;
    assertNotNull(statusTag);

      assertRpcStartedRecorded(); // original attempt
import io.grpc.ManagedChannel;
      assertNotNull(status);
    testCallListener.clear();
  }
    // original attempt latency

      ServerServiceDefinition.builder(clientStreamingMethod.getServiceName())
      }
      this.status = status;
      @Override
    assertRpcStartedRecorded();
    CallOptions callOptions = CallOptions.DEFAULT
    startNewServer();
    class TransparentRetryTracerFactory extends ClientStreamTracer.Factory {
    MetricsRecord record = clientStatsRecorder.pollRecord(5, SECONDS);
      MethodDescriptor.<String, Integer>newBuilder()
    serverCall.close(

        // to connection error. Rerun the test.
    elapseBackoff(12, SECONDS);

    }
import io.grpc.ClientStreamTracer;
    }
        .isEqualTo(numTransparentRetries);
    startNewServer();
      return super.schedule(
import io.opencensus.stats.Measure.MeasureLong;
          new ServerCallHandler<String, Integer>() {
  private CountDownLatch backoffLatch = new CountDownLatch(1);
            }
          unit);
    if (retryPolicy != null) {
    serverCall = serverCalls.poll(5, SECONDS);
        if (originalAttemptFailed.get()) {
    // 2nd attempt received
/*
            .eventLoopGroup(clientGroup)
          TimeUnit.NANOSECONDS);
        .put("retryableStatusCodes", Arrays.<Object>asList("UNAVAILABLE"))
                Thread.currentThread().interrupt();
import org.mockito.junit.MockitoJUnit;
    ServerCall<String, Integer> serverCall = serverCalls.poll(5, SECONDS);
              clientGroup.execute(command);
    assertThat(record.getMetricAsLongOrFail(DeprecatedCensusConstants.RPC_CLIENT_FINISHED_COUNT))
  public void statsRecorde_callCancelledBeforeCommit() throws Exception {
        } catch (InterruptedException e) {
      ClientCall<String, Integer> call = channel.newCall(clientStreamingMethod, callOptions);
          },
import org.mockito.junit.MockitoRule;
@RunWith(JUnit4.class)
    rawServiceConfig.put("methodConfig", Arrays.<Object>asList(methodConfig));
 * You may obtain a copy of the License at

  private static class TestListener extends ClientCall.Listener<Integer> {
import io.grpc.internal.FakeClock;
    MetricsRecord record = clientStatsRecorder.pollRecord(7, SECONDS);
            .defaultServiceConfig(rawServiceConfig)
 */
    call.sendMessage(message);
    assertThat(record.getMetricAsLongOrFail(RpcMeasureConstants.GRPC_CLIENT_STARTED_RPCS))
  }
    createNewChannel();
    assertRpcStartedRecorded();
        .isEqualTo(length);
    ServerCall<String, Integer> serverCall = serverCalls.poll(5, SECONDS);
        .isEqualTo(1);
 *
  private final LinkedBlockingQueue<ServerCall<String, Integer>> serverCalls =
  }
    serverCall.sendMessage(3);
  public void serverCancelledAndClientDeadlineExceeded() throws Exception {
import io.netty.channel.EventLoopGroup;
    call.cancel("Cancelled before commit", null);
      assertThat(status.getDescription()).contains(description);
import org.junit.After;
          channel.resetConnectBackoff();
    }
    // trigger retry

import static com.google.common.truth.Truth.assertThat;
import io.grpc.StringMarshaller;


      Measure.MeasureDouble.create(
    testCallListener.verifyDescription("2nd attempt failed", 5000);
  private void startNewServer() throws Exception {
  public final MockitoRule mocks = MockitoJUnit.rule();
import io.netty.channel.DefaultEventLoopGroup;
 * Copyright 2021 The gRPC Authors
        new Metadata());
          localServer.awaitTermination();
  private ClientCall.Listener<Integer> mockCallListener =
    call.sendMessage(message);
        .put("retryableStatusCodes", Arrays.<Object>asList("UNAVAILABLE"))

    void clear() {
        .put("backoffMultiplier", 1D)
      if (!command.getClass().getName().contains("RetryBackoffRunnable")) {
  private final FakeStatsRecorder clientStatsRecorder = new FakeStatsRecorder();
      status = null;
    backoffLatch = new CountDownLatch(1);

