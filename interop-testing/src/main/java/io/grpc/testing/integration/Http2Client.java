    }
      public void run() {
  private void runTest(Http2TestCases testCase) throws Exception {
    } catch (Exception ex) {
import io.grpc.Status;
   */
      builder.append("\n      ")
    }
      }
 *     http://www.apache.org/licenses/LICENSE-2.0
        .setPayload(Payload.newBuilder()


  private String serverHost = "localhost";
      int threadNum;
      assertRstStreamReceived(Status.fromThrowable(responseObserver.getError()));
  }
              + "\n  --server_port=PORT          Port to connect to. Default " + c.serverPort
    } catch (Exception ex) {
      if (responseObserver.getResponses().size() != 0) {
    logger.info("Test completed.");
      }
      case RST_DURING_DATA:
      System.out.println(

  private ListeningExecutorService threadpool;
      String value = parts[1];
      if ("server_host".equals(key)) {
    try {
  }

      RstStreamObserver responseObserver = new RstStreamObserver();
      client.shutdown();
 */
    }
    try {
 * of HTTP/2 interop tests. The tests are designed to simulate incorrect behavior on the part of the
    client.setUp();
        }
          client.shutdown();
import com.google.common.util.concurrent.ListenableFuture;
      assertResponseEquals(blockingStub.unaryCall(simpleRequest), goldenResponse);
import java.util.ArrayList;
/*
        return error;

        break;
    private final int payloadSize = 271828;

        Thread.currentThread().setName("thread:" + threadNum);
public final class Http2Client {
    }
      case RST_AFTER_HEADER:
import io.grpc.stub.StreamObserver;
      }
  private Tester tester = new Tester();
    private final SimpleRequest simpleRequest = SimpleRequest.newBuilder()
      @Override
      case RST_AFTER_DATA:
        blockingStub.unaryCall(simpleRequest);
      }

      for (int i = 0; i < numThreads; i++) {
      }
        return latch.await(timeout, unit);
      // Use async stub to verify data is received.

        this.threadNum = threadNum;
    private void rstAfterHeader() throws Exception {

      } else {

 *
  private void parseArgs(String[] args) {

  }
      private final List<SimpleResponse> responses = new ArrayList<>();
    }
 * client code.
        tester.rstDuringData();
        .setResponseSize(responseSize)

      String http2ErrorPrefix = "HTTP/2 error code: NO_ERROR";
    }
          TestServiceGrpc.TestServiceBlockingStub blockingStub =
              TestServiceGrpc.newBlockingStub(channel);
    final SimpleResponse goldenResponse = SimpleResponse.newBuilder()

import com.google.protobuf.ByteString;
              + "\n  --server_host=HOST          Server to connect to. Default " + c.serverHost
      TimeUnit.SECONDS.sleep(1);

      if ("help".equals(key)) {
    channel = createChannel();
      }
      assertResponseEquals(blockingStub.unaryCall(simpleRequest), goldenResponse);
      List<ListenableFuture<?>> workerFutures = new ArrayList<>();
        try {
  private int serverPort = 8080;
    }
    logger.info("Running test " + testCase);
        } catch (Exception e) {
    }
  private static final Logger logger = Logger.getLogger(Http2Client.class.getName());
import io.grpc.testing.integration.Messages.SimpleResponse;
    } catch (RuntimeException ex) {
            .setBody(ByteString.copyFrom(new byte[responseSize])))
        throw new AssertionError("Wrong status code. Expected: " + Status.Code.UNAVAILABLE
import io.grpc.InsecureChannelCredentials;
 * Copyright 2016 The gRPC Authors
    client.parseArgs(args);
    blockingStub = TestServiceGrpc.newBlockingStub(channel);
      );
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.testing.integration.Messages.Payload;
        break;
      asyncStub.unaryCall(simpleRequest, responseObserver);
 * limitations under the License.
 * See the License for the specific language governing permissions and
import java.util.concurrent.CountDownLatch;
          .append(strTestcase)
        try {
    boolean usage = false;
        break;
package io.grpc.testing.integration;
      f.get(timeoutSeconds, TimeUnit.SECONDS);
              + "\n    Valid options:"

      }
    private final int responseSize = 314159;
      @Override
        threadpool.shutdownNow();
      }
      assertResponseEquals(blockingStub.unaryCall(simpleRequest), goldenResponse);
      public boolean awaitCompletion(long timeout, TimeUnit unit) throws Exception {
        return responses;
        break;
    }
  }
    private void maxStreams() throws Exception {
      // Preliminary call to ensure MAX_STREAMS setting is received by the client.
      if (responseObserver.getResponses().size() != 1) {

        usage = true;
    private void assertResponseEquals(SimpleResponse response, SimpleResponse goldenResponse) {
      }
      } catch (StatusRuntimeException ex) {
 *
      @Override
        break;
      }
        break;
      }
  }
        tester.goAway();

    private void rstAfterData() throws Exception {
      }

              + "\n"
      }
        error = t;
import io.grpc.ManagedChannel;
    ChannelCredentials creds = InsecureChannelCredentials.create();
 * Licensed under the Apache License, Version 2.0 (the "License");
        usage = true;
        responses.add(value);
 */
      }
      @Override
import io.grpc.netty.NettyChannelBuilder;
      } else if ("server_port".equals(key)) {

        throw new AssertionError("Operation timed out");
      String key = parts[0];
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import java.util.concurrent.TimeUnit;
        throw new AssertionError("Expected zero responses");
import static java.util.concurrent.Executors.newFixedThreadPool;
      assertRstStreamReceived(Status.fromThrowable(responseObserver.getError()));
      MaxStreamsWorker(int threadNum) {
/**
      public void onCompleted() {
      asyncStub.unaryCall(simpleRequest, responseObserver);
    } finally {
import com.google.common.util.concurrent.Futures;
      if (!response.equals(goldenResponse)) {
  private void run() {
      case MAX_STREAMS:
    }
import java.util.logging.Logger;
        throw new AssertionError("Expected call to fail");
          throw new RuntimeException(e);
      }
        throw new IllegalArgumentException("Unknown test case: " + testCase);
      private Throwable error;
      }
  ManagedChannel channel;

      ListenableFuture<?> f = Futures.allAsList(workerFutures);
import java.util.logging.Level;
      case PING:
  }

 * server. Some of the test cases require server-side checks and do not have assertions within the
      String strTestcase = testCase.name().toLowerCase(Locale.ROOT);
      }
  TestServiceGrpc.TestServiceStub asyncStub;
      }
        break;
        testCase = value;
      RstStreamObserver responseObserver = new RstStreamObserver();
              + "\n  --test_case=TESTCASE        Test case to run. Default " + c.testCase
        tester.rstAfterHeader();
        System.err.println("All arguments must start with '--': " + arg);

      }
  private String testCase = Http2TestCases.RST_AFTER_DATA.name();
      }

        channel.shutdownNow();
      Http2Client c = new Http2Client();
      }
    Runtime.getRuntime().addShutdownHook(new Thread() {

        break;
      throw new RuntimeException(ex);
 * Unless required by applicable law or agreed to in writing, software
        System.err.println("All arguments must be of the form --arg=value");
        latch.countDown();
    }
    }
    asyncStub = TestServiceGrpc.newStub(channel);
import com.google.common.util.concurrent.MoreExecutors;
      public List<SimpleResponse> getResponses() {
      if (status.getDescription() == null
    }
            + " Received: " + status.getDescription());
        assertRstStreamReceived(ex.getStatus());
        serverHost = value;
          .append(": ")

        .build();
    final Http2Client client = new Http2Client();
      if (responseObserver.getError() == null) {
        }

      }
    }
          assertResponseEquals(blockingStub.unaryCall(simpleRequest), goldenResponse);
            + " Received: " + status.getCode());
      // Use async stub to verify no data is received.
        throw new AssertionError("Incorrect response received");

  /**
        tester.maxStreams();
 * Client application for the {@link TestServiceGrpc.TestServiceImplBase} that runs through a series
 *
    for (String arg : args) {
        break;
    try {
        usage = true;
    private void ping() throws Exception {

      } else if ("test_case".equals(key)) {
      }
  private void setUp() {
      if (!status.getCode().equals(Status.Code.UNAVAILABLE)) {
    private void assertRstStreamReceived(Status status) {
        throw new AssertionError("Expected one response");

    }
          || !status.getDescription().startsWith(http2ErrorPrefix)) {
      runTest(Http2TestCases.fromString(testCase));


    }
import io.grpc.testing.integration.Messages.SimpleRequest;
      assertResponseEquals(blockingStub.unaryCall(simpleRequest), goldenResponse);
      if (!responseObserver.awaitCompletion(timeoutSeconds, TimeUnit.SECONDS)) {
        break;
      if (parts.length != 2) {
          "Usage: [ARGS...]"
        tester.rstAfterData();
}
import java.util.List;

      client.run();
    try {
      throw new RuntimeException(ex);
  private static String validTestCasesHelpText() {
        throw new AssertionError("Operation timed out");
import com.google.common.util.concurrent.ListeningExecutorService;
        tester.ping();
  private class Tester {
      if (!arg.startsWith("--")) {
    private final int timeoutSeconds = 180;
    switch (testCase) {
 * you may not use this file except in compliance with the License.
      case GOAWAY:
        usage = true;
      public void onError(Throwable t) {
          .append(testCase.description());
import io.grpc.ChannelCredentials;
      }
        throw new AssertionError("Expected call to fail");
        } catch (Exception e) {
import io.grpc.StatusRuntimeException;
      System.exit(1);
      public void run() {
   * The main application allowing this client to be launched from the command line.
    return builder.toString();
  public static void main(String[] args) throws Exception {
        System.err.println("Unknown argument: " + key);
  TestServiceGrpc.TestServiceBlockingStub blockingStub;

      if (!responseObserver.awaitCompletion(timeoutSeconds, TimeUnit.SECONDS)) {

    }
      final int numThreads = 10;
    });
        throw new AssertionError("Expected call to fail");

      public void onNext(SimpleResponse value) {
  }
    return NettyChannelBuilder.forAddress(serverHost, serverPort, creds).build();
      }

      public Throwable getError() {
import java.util.Locale;
    private class MaxStreamsWorker implements Runnable {
    StringBuilder builder = new StringBuilder();
      default:

  }
    private void rstDuringData() throws Exception {
        channel.awaitTermination(1, TimeUnit.SECONDS);
    for (Http2TestCases testCase : Http2TestCases.values()) {
    }
      String[] parts = arg.substring(2).split("=", 2);
    private void goAway() throws Exception {
        serverPort = Integer.parseInt(value);
        .build();

    if (usage) {

      try {
      if (channel != null) {
        .setPayload(Payload.newBuilder().setBody(ByteString.copyFrom(new byte[payloadSize])))
        throw new AssertionError("Wrong HTTP/2 error code. Expected: " + http2ErrorPrefix
          logger.log(Level.SEVERE, e.getMessage(), e);
      threadpool = MoreExecutors.listeningDecorator(newFixedThreadPool(numThreads));
 * You may obtain a copy of the License at
      @Override
      }
  private ManagedChannel createChannel() {
      private final CountDownLatch latch = new CountDownLatch(1);
      throw new RuntimeException(ex);
  }
        workerFutures.add(threadpool.submit(new MaxStreamsWorker(i)));

      if (threadpool != null) {
        latch.countDown();
    } catch (Exception ex) {
              + validTestCasesHelpText()

      if (responseObserver.getError() == null) {
      throw ex;
    private class RstStreamObserver implements StreamObserver<SimpleResponse> {
  private void shutdown() {
