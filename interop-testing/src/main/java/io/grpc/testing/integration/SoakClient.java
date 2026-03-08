import com.google.protobuf.ByteString;
              maybeCreateChannel);
import io.grpc.Grpc;
/**
      }
import io.grpc.Status;
              .setPayload(
    };
      } else if (result.getLatencyMs() > maxAcceptablePerIterationLatencyMs) {
  private static ClientInterceptor recordClientCallInterceptor(
      ThreadResults threadResults,
        ClientCall<ReqT, RespT> clientCall = next.newCall(method,callOptions);
    }

      currentChannel = maybeCreateChannel.apply(currentChannel);
              Locale.US,
  }
   * and channel creation behavior.
        logStr.append(" succeeded");
    }
    }
  private static SoakIterationResult performOneSoakIteration(
    // Compare non deprecated fields in Payload, to make this test forward compatible.
  }

  private static void assertPayload(Payload expected, Payload actual) {
      throws InterruptedException {
              soakResponseSize,
      status = e.getStatus();
    }
    sharedChannel.awaitTermination(10, TimeUnit.SECONDS);
   */
          Thread.currentThread().interrupt();
import java.util.logging.Logger;
            Locale.US,
  /**
              soakRequestSize,
                + "only having ran %d out of desired %d iterations.",
    public SoakIterationResult(long latencyMs, Status status) {
      final AtomicReference<ClientCall<?, ?>> clientCallCapture) {
    private long latencyMs = -1;
        String.format(
      int soakRequestSize,
    }
   * Captures the ClientCall. Useful for testing {@link ClientCall#getAttributes()}
      if (!result.getStatus().equals(Status.OK)) {
        logStr.append(
        logger.warning(logStr.toString());
      return iterationsDone;
      latencies.add(threadResult.getLatencies());
      ManagedChannel sharedChannel,

      final SimpleResponse goldenResponse =
import io.grpc.testing.integration.Messages.SimpleRequest;
            overallTimeoutSeconds,
              sharedChannel,
 * limitations under the License.
    assertEquals(expected.getOauthScope(), actual.getOauthScope());
          String.format(
      assertEquals(expected.getBody(), actual.getBody());
                  Payload.newBuilder().setBody(ByteString.copyFrom(new byte[soakRequestSize])))
  }
      iterationsDone += threadResult.getIterationsDone();
              minTimeMsBetweenRpcs,
      SoakIterationResult result = performOneSoakIteration(currentStub,
        } catch (InterruptedException e) {
  }
    }
    } catch (StatusRuntimeException e) {
import static org.junit.Assert.assertEquals;
              startNs,
          MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {
    public Histogram getLatencies() {
  private static final Logger logger = Logger.getLogger(SoakClient.class.getName());
    public int getThreadFailures() {
    }
        logStr.append(String.format(" failed: %s", result.getStatus()));
      throws InterruptedException {
      threadResults.getLatencies().recordValue(result.getLatencyMs());
      long startNs,
    return new SoakIterationResult(TimeUnit.NANOSECONDS.toMillis(elapsedNs), status);
  public static void performSoakTest(
      Function<ManagedChannel, ManagedChannel> maybeCreateChannel) throws InterruptedException {
 * See the License for the specific language governing permissions and
 * Copyright 2025 The gRPC Authors
                + "p50: %d ms, p90: %d ms, p100: %d ms",
    long startNs = System.nanoTime();
    Thread[] threads = new Thread[numThreads];
  /**
      this.latencyMs = latencyMs;
              "thread id: %d soak iteration: %d elapsed_ms: %d peer: %s server_uri: %s",
      });
    }
      threads[threadInd].start();
      int soakRequestSize,
      String serverUri,
    int soakIterationsPerThread = soakIterations / numThreads;
    if (soakIterations % numThreads != 0) {
    logger.info(
            Locale.US,
              .build();

    } else {
   */

      return status;
 * distributed under the License is distributed on an "AS IS" BASIS,
        }
                + "threshold: %d.",
          + TimeUnit.MILLISECONDS.toNanos(minTimeMsBetweenRpcs);
    }
    // check if we timed out
    }
      return threadFailures;
import java.util.concurrent.atomic.AtomicReference;
    ManagedChannel currentChannel = sharedChannel;
              maxAcceptablePerIterationLatencyMs,
    for (ThreadResults threadResult :threadResultsList) {
              .withInterceptors(recordClientCallInterceptor(soakThreadClientCallCapture));
    Histogram latencies = new Histogram(4);
    private Histogram latencies = new Histogram(4);
    long startNs = System.nanoTime();
 * you may not use this file except in compliance with the License.
    try {
 * test patterns of AbstractInteropTest.

 * Licensed under the Apache License, Version 2.0 (the "License");
      if (System.nanoTime() - startNs >= TimeUnit.SECONDS.toNanos(overallTimeoutSeconds)) {
    for (int i = 0; i < soakIterationsPerThread; i++) {
      return latencyMs;
      // recordClientCallInterceptor takes an AtomicReference.
 */
      public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
      }
  }
      assertEquals(expected, actual);
              soakIterationsPerThread,
    public long getLatencyMs() {
    public Status getStatus() {

            "(server_uri: %s) soak test consumed all %d seconds of time and quit early, "
      String serverUri,
        String.format(
            latencies.getValueAtPercentile(50),
    }

      throw new IllegalArgumentException("soakIterations must be evenly divisible by numThreads.");
              Thread.currentThread().getId(),
              serverUri,
          SimpleRequest.newBuilder()
    }
        threadResults.threadFailures++;
import io.grpc.ManagedChannel;
            latencies.getValueAtPercentile(100)));
import java.util.ArrayList;
import java.util.List;
      final SimpleRequest request =

    for (int threadInd = 0; threadInd < numThreads; threadInd++) {
      StringBuilder logStr = new StringBuilder(
import java.util.Locale;
 *
      assertResponse(goldenResponse, soakStub.unaryCall(request));
package io.grpc.testing.integration;
            " exceeds max acceptable latency: " + maxAcceptablePerIterationLatencyMs);
    }
            serverUri, totalFailures, maxFailures);
    int totalFailures = 0;
          .get().getAttributes().get(Grpc.TRANSPORT_ATTR_REMOTE_ADDR);
      int soakResponseSize,
}
        clientCallCapture.set(clientCall);
      int overallTimeoutSeconds,
 * https://github.com/grpc/grpc/blob/master/doc/interop-test-descriptions.md#rpc_soak

 * You may obtain a copy of the License at
  private static void executeSoakTestInThread(
        String.format(
      } else {
      Function<ManagedChannel, ManagedChannel> maybeCreateChannel)
    if (expected == null || actual == null) {
            iterationsDone,
          executeSoakTestInThread(

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      threadResults.iterationsDone++;
   * Runs large unary RPCs in a loop with configurable failure thresholds
      if (remainingNs > 0) {
    }
              overallTimeoutSeconds,
import static org.junit.Assert.assertTrue;
              threadResultsList.get(currentThreadInd),
      int overallTimeoutSeconds,
      final int currentThreadInd = threadInd;
  }
import io.grpc.testing.integration.Messages.SimpleResponse;
            soakIterations);
 * these "test cases" are only intended to be run from the command line. They don't fit the regular
import io.grpc.ClientInterceptor;
    // check if we had too many failures
                  Payload.newBuilder().setBody(ByteString.copyFrom(new byte[soakResponseSize])))
        threadResults.threadFailures++;
        try {
              .setPayload(
final class SoakClient {
  private static class ThreadResults {
      }
import java.util.concurrent.TimeUnit;
            totalFailures,
      TestServiceGrpc.TestServiceBlockingStub currentStub = TestServiceGrpc
            soakIterations,
      AtomicReference<ClientCall<?, ?>> soakThreadClientCallCapture = new AtomicReference<>();
      }

import io.grpc.Channel;
      int soakIterationsPerThread,

    public int getIterationsDone() {
      int numThreads,
        TimeUnit.NANOSECONDS.sleep(remainingNs);
    assertPayload(expected.getPayload(), actual.getPayload());
    assertTrue(tooManyFailuresErrorMessage, totalFailures <= maxFailures);
    String timeoutErrorMessage =
            "(server_uri: %s) soak test total failures: %d exceeds max failures "
    assertEquals(expected.getUsername(), actual.getUsername());
import io.grpc.StatusRuntimeException;

              .build();
      long remainingNs = earliestNextStartNs - System.nanoTime();

      threads[threadInd] = new Thread(() -> {
        break;
 */
 *
/*
      int maxAcceptablePerIterationLatencyMs,

        logger.warning(logStr.toString());
import io.grpc.testing.integration.Messages.Payload;
      int minTimeMsBetweenRpcs,
  }
  private static class SoakIterationResult {
    private int iterationsDone = 0;
import io.grpc.MethodDescriptor;
  }
      @Override
    private Status status = Status.OK;
import com.google.common.base.Function;
          throw new RuntimeException("Thread interrupted: " + e.getMessage(), e);

      this.status = status;
 * Shared implementation for rpc_soak and channel_soak. Unlike the tests in AbstractInteropTest,
      long earliestNextStartNs = System.nanoTime()
    Status status = Status.OK;
            serverUri,
            serverUri,
    assertEquals(timeoutErrorMessage, iterationsDone, soakIterations);
      thread.join();
        return clientCall;
    int iterationsDone = 0;
            "(server_uri: %s) soak test ran: %d / %d iterations. total failures: %d. "


      int maxAcceptablePerIterationLatencyMs,
      SocketAddress peer = soakThreadClientCallCapture
    private int threadFailures = 0;
      threadResultsList.add(new ThreadResults());
        logger.info(logStr.toString());
      int soakResponseSize,
      ManagedChannel sharedChannel,
import org.HdrHistogram.Histogram;
  private static void assertResponse(SimpleResponse expected, SimpleResponse actual) {
              i, result.getLatencyMs(), peer != null ? peer.toString() : "null", serverUri));
            latencies.getValueAtPercentile(90),
import io.grpc.CallOptions;
      totalFailures += threadResult.getThreadFailures();
      int maxFailures,
          soakRequestSize, soakResponseSize);
    for (int i = 0; i < numThreads; i++) {
 * Unless required by applicable law or agreed to in writing, software
      int soakIterations,
      int minTimeMsBetweenRpcs,
          .newBlockingStub(currentChannel)
    List<ThreadResults> threadResultsList = new ArrayList<>(numThreads);
 *     http://www.apache.org/licenses/LICENSE-2.0
              .setResponseSize(soakResponseSize)

 *
      return latencies;
    long elapsedNs = System.nanoTime() - startNs;
    return new ClientInterceptor() {
            Locale.US,
    sharedChannel.shutdownNow();
import java.net.SocketAddress;
            iterationsDone,
    for (Thread thread : threads) {
import io.grpc.ClientCall;
    String tooManyFailuresErrorMessage =
          SimpleResponse.newBuilder()
      TestServiceGrpc.TestServiceBlockingStub soakStub, int soakRequestSize, int soakResponseSize)
