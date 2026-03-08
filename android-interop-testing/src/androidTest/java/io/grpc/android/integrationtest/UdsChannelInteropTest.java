 * distributed under the License is distributed on an "AS IS" BASIS,
      runTest("server_streaming");
      runTest("empty_stream");
      runTest("unimplemented_method");
    } else {
                      .maxInboundMessageSize(16 * 1024 * 1024)
      runTest("large_unary");

    String result = null;
  }
  private String testCase;
import java.util.concurrent.ExecutionException;
      runTest("full_duplex_call_should_succeed");
  }

    endpointConnector.shutDown();
 */
      runTest("empty_unary");

    endpointConnector = new UdsTcpEndpointConnector(UDS_PATH, "0.0.0.0", server.getPort());
import io.grpc.Server;
      runTest("graceful_shutdown");
import org.junit.runner.RunWith;
import static org.junit.Assert.assertEquals;
  }
import io.grpc.InsecureServerCredentials;
    server.shutdownNow();
      new ActivityTestRule<TesterActivity>(TesterActivity.class);

      runTest("deadline_exceeded");
    testCase = InstrumentationRegistry.getArguments().getString("test_case", "all");
import java.util.concurrent.ScheduledExecutorService;
      runTest("client_streaming");
/**
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * limitations under the License.

  private ScheduledExecutorService serverExecutor = Executors.newScheduledThreadPool(2);
  // AsyncTask throws an exception.
      runTest("timeout_on_sleeping_server");
      runTest("very_large_request");
  public void teardown() {
              testCase)).get(TIMEOUT_SECONDS, TimeUnit.SECONDS);
public class UdsChannelInteropTest {
            .maxInboundMessageSize(16 * 1024 * 1024)
 * set up to expose a UDS endpoint.
  @Rule
      runTest("deadline_not_exceeded");
  private UdsTcpEndpointConnector endpointConnector;
  // Ensures Looper is initialized for tests running on API level 15. Otherwise instantiating an
  private ExecutorService testExecutor = Executors.newSingleThreadExecutor();
 * Licensed under the Apache License, Version 2.0 (the "License");
      result = e.getMessage();
 *
import org.junit.Rule;
 * You may obtain a copy of the License at
 * you may not use this file except in compliance with the License.
import org.junit.After;
import androidx.test.ext.junit.runners.AndroidJUnit4;
@RunWith(AndroidJUnit4.class)
  @Test
  public ActivityTestRule<TesterActivity> activityRule =

import org.junit.Before;
  private Server server;

  private static final String UDS_PATH = "udspath";
  @Before
 *     http://www.apache.org/licenses/LICENSE-2.0
      runTest("ping_pong");
  }
    server =
import java.util.concurrent.Executors;
            .addService(new TestServiceImpl(serverExecutor))
import androidx.test.InstrumentationRegistry;
      runTest("very_large_response");
 *
    } catch (ExecutionException | InterruptedException e) {
    // Connect uds endpoint to server's endpoint.

 * Unless required by applicable law or agreed to in writing, software
  private static final int TIMEOUT_SECONDS = 150;
import io.grpc.Grpc;
    server.start();


  public void interopTests() throws Exception {
            .build();
import android.net.LocalSocketAddress.Namespace;
 */
import org.junit.Test;
/*
import java.util.concurrent.ExecutorService;
 * Tests for channels created with {@link UdsChannelBuilder}. The UDS Channel is only meant to talk
      runTest("cancel_after_first_response");
      runTest("deadline_exceeded_server_streaming");
import java.io.IOException;
        Grpc.newServerBuilderForPort(0, InsecureServerCredentials.create())
      runTest("cancel_after_begin");
    // Start local server.
      result = testExecutor.submit(new TestCallable(
              UdsChannelBuilder.forPath(UDS_PATH, Namespace.ABSTRACT)
    }
    endpointConnector.start();

  @After
 *
}
 * Copyright 2021 The gRPC Authors
import androidx.test.rule.ActivityTestRule;

import io.grpc.android.UdsChannelBuilder;

import io.grpc.testing.integration.TestServiceImpl;
      runTest("half_duplex_call_should_succeed");
import java.util.concurrent.TimeUnit;
  private void runTest(String testCase) throws Exception {
 * See the License for the specific language governing permissions and
  public void setUp() throws IOException {
    }
    try {
      runTest(testCase);
package io.grpc.android.integrationtest;
      assertEquals(testCase + " failed", TestCallable.SUCCESS_MESSAGE, result);
    if (testCase.equals("all")) {
 * to Unix Domain Socket endpoints on servers that are on-device, so a {@link LocalTestServer} is
                      .build(),
      runTest("server_streaming_should_be_flow_controlled");

