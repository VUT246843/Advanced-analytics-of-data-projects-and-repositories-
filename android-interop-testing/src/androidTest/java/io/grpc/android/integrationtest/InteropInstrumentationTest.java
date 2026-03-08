    } catch (ExecutionException | InterruptedException | TimeoutException e) {
      } catch (GooglePlayServicesRepairableException e) {
        // The provider is helpful, but it is possible to succeed without it.
    }
      runTest("server_streaming_should_be_flow_controlled");
    }
  private boolean useTestCa;

import org.junit.Before;
    String result = null;
      runTest("ping_pong");
 *
    port =
  private ExecutorService executor = Executors.newSingleThreadExecutor();
 *
import static org.junit.Assert.assertEquals;
      result = executor.submit(new TestCallable(
  }
import org.junit.runner.RunWith;
        Log.i(LOG_TAG, "Failed installing security provider", e);
        // The provider is helpful, but it is possible to succeed without it.
      runTest("deadline_exceeded_server_streaming");
        Boolean.parseBoolean(InstrumentationRegistry.getArguments().getString("use_tls", "true"));
import com.google.android.gms.security.ProviderInstaller;
        Log.i(LOG_TAG, "Failed installing security provider", e);
        Integer.parseInt(InstrumentationRegistry.getArguments().getString("server_port", "8080"));
      runTest("deadline_exceeded");
    } else {
      testCa = null;
    testCase = InstrumentationRegistry.getArguments().getString("test_case", "all");
    if (testCase.equals("all")) {
public class InteropInstrumentationTest {
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;

      runTest("server_streaming");
 *     http://www.apache.org/licenses/LICENSE-2.0
@RunWith(AndroidJUnit4.class)
  public void interopTests() throws Exception {

  private static final String LOG_TAG = "GrpcInteropInstrumentationTest";
      runTest("very_large_response");
    serverHostOverride = InstrumentationRegistry.getArguments().getString("server_host_override");
}

    assertEquals(testCase + " failed", TestCallable.SUCCESS_MESSAGE, result);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
 * Copyright 2017 The gRPC Authors
import androidx.test.core.app.ApplicationProvider;
      runTest("large_unary");
    }
      result = e.getMessage();
    host = InstrumentationRegistry.getArguments().getString("server_host", "10.0.2.2");
import com.google.android.gms.common.GooglePlayServicesRepairableException;
      runTest("full_duplex_call_should_succeed");
      runTest("graceful_shutdown");
import android.util.Log;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ExecutionException;

        Boolean.parseBoolean(
  private static final int TIMEOUT_SECONDS = 60;

    try {
      runTest("empty_stream");
            InstrumentationRegistry.getArguments().getString("use_test_ca", "false"));
    InputStream testCa;
  private String serverHostOverride;
        ProviderInstaller.installIfNeeded(ApplicationProvider.getApplicationContext());
              testCase)).get(TIMEOUT_SECONDS, TimeUnit.SECONDS);
import androidx.test.platform.app.InstrumentationRegistry;
      } catch (GooglePlayServicesNotAvailableException e) {
        // Hope that the system-provided libraries are new enough.
 * limitations under the License.
 */
  private int port;

  public void setUp() throws Exception {
package io.grpc.android.integrationtest;
import java.util.concurrent.TimeUnit;
      runTest("empty_unary");
import androidx.test.ext.junit.runners.AndroidJUnit4;
      runTest("half_duplex_call_should_succeed");
import java.util.concurrent.Executors;
 * See the License for the specific language governing permissions and
 * distributed under the License is distributed on an "AS IS" BASIS,
        // Hope that the system-provided libraries are new enough.
      runTest("client_streaming");
      }
  private boolean useTls;
 * You may obtain a copy of the License at
      Log.e(LOG_TAG, "Error while executing test case " + testCase, e);
  @Test

      testCa = ApplicationProvider.getApplicationContext().getResources().openRawResource(R.raw.ca);
    if (useTestCa) {
      runTest("timeout_on_sleeping_server");
import java.io.InputStream;
    useTestCa =

    if (useTls) {
  private String host;
 * Unless required by applicable law or agreed to in writing, software
/*
      try {
      runTest(testCase);
      runTest("unimplemented_method");
      runTest("deadline_not_exceeded");
  @Before
import java.util.concurrent.TimeoutException;

      runTest("cancel_after_first_response");
    }
  private String testCase;
 *
              TesterOkHttpChannelBuilder.build(host, port, serverHostOverride, useTls, testCa),
      runTest("cancel_after_begin");
 * you may not use this file except in compliance with the License.
 * Licensed under the Apache License, Version 2.0 (the "License");
      runTest("very_large_request");
  private void runTest(String testCase) throws Exception {
    useTls =
  }
    } else {
import org.junit.Test;
