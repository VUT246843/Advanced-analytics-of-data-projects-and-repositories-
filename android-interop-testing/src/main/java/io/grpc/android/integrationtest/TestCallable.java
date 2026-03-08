public class TestCallable implements Callable<String> {
      }
      return SUCCESS_MESSAGE;
 * you may not use this file except in compliance with the License.
    } else if ("deadline_exceeded".equals(testCase)) {
    } else if ("very_large_response".equals(testCase)) {
      tester.deadlineNotExceeded();
 */
    this.channel = channel;
import java.util.concurrent.Callable;
        throw new RuntimeException(ex);
    } catch (Throwable t) {
        // This test case requires more memory than most Android devices have available
        // This test case requires more memory than most Android devices have available
    } else if ("graceful_shutdown".equals(testCase)) {
      tester.emptyUnary();
      tester.emptyStream();
        Log.w(LOG_TAG, "Skipping " + testCase + " due to assumption violation", e);
        tester.veryLargeResponse();
      t.printStackTrace();
    tester.setUp();
    @Override
      tester.unimplementedMethod();


    } else if ("empty_stream".equals(testCase)) {
import io.grpc.ManagedChannel;
    } else if ("server_streaming_should_be_flow_controlled".equals(testCase)) {
    } else if ("unimplemented_method".equals(testCase)) {

      tester.gracefulShutdown();
import org.junit.AssumptionViolatedException;
    }
    }
 * You may obtain a copy of the License at
    } finally {
      } catch (RuntimeException ex) {

    } else if ("client_streaming".equals(testCase)) {
      // Print the stack trace to logcat.
    } else if ("timeout_on_sleeping_server".equals(testCase)) {
      try {
    Tester tester = new Tester(channel);
    } else if ("large_unary".equals(testCase)) {
import io.grpc.testing.integration.AbstractInteropTest;
      tester.halfDuplexCallShouldSucceed();

 * See the License for the specific language governing permissions and
    this.testCase = testCase;
    }
      tester.cancelAfterFirstResponse();
  @Override
    } else if ("half_duplex_call_should_succeed".equals(testCase)) {
    protected ManagedChannel createChannel() {
      // Then print to the error message.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    if ("empty_unary".equals(testCase)) {
    } else if ("very_large_request".equals(testCase)) {
    } else if ("deadline_not_exceeded".equals(testCase)) {
      tester.serverStreamingShouldBeFlowControlled();
 * Copyright 2023 The gRPC Authors
    @Override
      } catch (AssumptionViolatedException e) {
 */
    protected boolean metricsExpected() {
    } else if ("full_duplex_call_should_succeed".equals(testCase)) {
      StringWriter sw = new StringWriter();
  private static final String LOG_TAG = "GrpcInteropTask";


    } else {
      } catch (AssumptionViolatedException e) {
      return channel;
      tester.serverStreaming();
    } else if ("cancel_after_begin".equals(testCase)) {
        throw ex;
    @Override
import android.util.Log;
        Log.w(LOG_TAG, "Skipping " + testCase + " due to assumption violation", e);
    private Tester(ManagedChannel channel) {

      try {
  static final String SUCCESS_MESSAGE = "Success!";
    } else if ("deadline_exceeded_server_streaming".equals(testCase)) {
  private static class Tester extends AbstractInteropTest {
import io.grpc.ManagedChannelBuilder;
        Log.w(LOG_TAG, "Skipping " + testCase + " due to assumption violation", e);
    Log.i(LOG_TAG, "Running test case: " + testCase);
      }
  private final String testCase;
}
      tester.deadlineExceededServerStreaming();
      this.channel = channel;
/*
 *     http://www.apache.org/licenses/LICENSE-2.0
      return "Failed... : " + t.getMessage() + "\n" + sw;
    }

      tester.clientStreaming();
/**
import java.io.PrintWriter;
      } catch (AssumptionViolatedException e) {
      throw new UnsupportedOperationException();
 *
      tester.pingPong();
        tester.tearDown();
      tester.deadlineExceeded();
    } else if ("cancel_after_first_response".equals(testCase)) {
      throw new IllegalArgumentException("Unimplemented/Unknown test case: " + testCase);
      tester.fullDuplexCallShouldSucceed();
      runTest(tester, testCase);
    try {
        // This test case requires more memory than most Android devices have available
        tester.veryLargeRequest();
    protected ManagedChannelBuilder<?> createChannelBuilder() {

 * Used to run a single test case against a channel in a separate thread.
      tester.timeoutOnSleepingServer();
        tester.largeUnary();
      }
  }
 * Unless required by applicable law or agreed to in writing, software
      try {
      try {
  }
  public String call() {
 *
      } catch (Exception ex) {
import java.io.StringWriter;
    }
  }

      tester.cancelAfterBegin();
 * limitations under the License.
      }
  private final ManagedChannel channel;
 * Licensed under the Apache License, Version 2.0 (the "License");
 *

package io.grpc.android.integrationtest;
  private void runTest(Tester tester, String testCase) throws Exception {
 * distributed under the License is distributed on an "AS IS" BASIS,
  public TestCallable(ManagedChannel channel, String testCase) {
      return false;
    } else if ("ping_pong".equals(testCase)) {
    } else if ("server_streaming".equals(testCase)) {
    }
  }
      t.printStackTrace(new PrintWriter(sw));
