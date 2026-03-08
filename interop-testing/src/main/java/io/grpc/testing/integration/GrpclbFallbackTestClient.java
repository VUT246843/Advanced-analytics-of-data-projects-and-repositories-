    final Deadline fallbackDeadline = Deadline.after(
 * Test client that verifies that grpclb failover into fallback mode works under
        serverUri = value;
    assertEquals(
  private void waitForFallbackAndDoRpcs(Deadline fallbackDeadline) throws Exception {
        doRpcAndGetPath(blockingStub, Deadline.after(20, TimeUnit.SECONDS)));
        usage = true;
 *
          "Usage: [ARGS...]"
    logger.info("Begin test case: " + testCase);
          .unaryCall(request);
    for (String arg : args) {
      GrpclbRouteType grpclbRouteType = doRpcAndGetPath(
          + "\n  --fallback_deadline_seconds           Number of seconds to wait "
    final GrpclbFallbackTestClient client = new GrpclbFallbackTestClient();
  }
          + "\n      fallback_after_startup : fallback after startup e.g. due to "
        channel.awaitTermination(1, TimeUnit.SECONDS);
 *     http://www.apache.org/licenses/LICENSE-2.0
        testCase = value;
        break;
          doRpcAndGetPath(blockingStub, Deadline.after(20, TimeUnit.SECONDS)));
    }
    }
          .withDeadline(deadline)
        System.err.println("All arguments must start with '--': " + arg);
  /**

      }
      throw new RuntimeException(ex);
          + "\n      fallback_before_startup : fallback before startup e.g. due to "
          + "\n  --num_warmup_rpcs                     Number of RPCs to perform "
    try {
        System.err.println("Unknown argument: " + key);
          + "making LB and/or backend addresses unroutable or black holed. Default: "
      logger.warning("doRpcAndGetPath failed. Status: " + ex);
    waitForFallbackAndDoRpcs(fallbackDeadline);
import static org.junit.Assert.assertEquals;
      }
    logger.info("Begin warmup, performing " + numWarmupRpcs + " RPCs on the warmup channel");
      if (channel != null) {
    runShellCmd(induceFallbackCmd);
    } catch (Exception ex) {
    return result;
        logger.info("Made one successful RPC to a fallback. Now expect the "
            + "same for the rest.");
      throw new AssertionError(
    initStub();
    int exitCode = process.waitFor();
    });
      client.run();
    try {
    }
  private String customCredentialsType;
      } else {
  private String serverUri;

  }
    }
    int fallbackRetryCount = 0;
      throw new RuntimeException("invalid testcase: " + testCase);
  private Boolean skipNetCmd = false;
      }
        && result != GrpclbRouteType.GRPCLB_ROUTE_TYPE_BACKEND) {
    } finally {
          + "shell command to allow setting the net config outside of the test "
      throw new AssertionError("Didn't fall back within deadline");
      } else if ("test_case".equals(key)) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      assertEquals(
 * Licensed under the Apache License, Version 2.0 (the "License");
    }
 * you may not use this file except in compliance with the License.
          + "\n"

    }
        try {
        System.out.println("Shutting down");
      throw new RuntimeException(ex);

  private String induceFallbackCmd = "exit 1";
 * in an internal doc titled "DirectPath Cloud-to-Prod End-to-End Test Cases",
 * Copyright 2019 The gRPC Authors

    while (!fallbackDeadline.isExpired()) {
    // Do not use bash -c here as bash may not exist in a container
        break;
    builder.keepAliveTimeout(20, TimeUnit.SECONDS);
  // actual test cases, so that we don't affect the states of LB policies in the channel
          + c.induceFallbackCmd
  }
      String value = parts[1];
  }
        + CharStreams.toString(
      return GrpclbRouteType.GRPCLB_ROUTE_TYPE_UNKNOWN;
 * service, but is particularly meant to implement a set of test cases described
 * section "gRPC DirectPath-to-CFE fallback".
  }
    pb.redirectErrorStream(true);
        numWarmupRpcs = Integer.valueOf(value);
      }
      client.tearDown();
  }
    assertEquals(0, exitCode);
import io.grpc.testing.integration.Messages.SimpleResponse;
        induceFallbackCmd = value;
        .setFillGrpclbRouteType(true)
      @SuppressWarnings("CatchAndPrintStackTrace")
import io.grpc.alts.ComputeEngineChannelBuilder;
  private void run() throws Exception {
          + "\n      Default: " + c.testCase
        usage = true;
  private ManagedChannel channel;
        logger.info("Retryable RPC failure on iteration: " + fallbackRetryCount);
    System.exit(0);
import io.grpc.Deadline;
  void initStub() {
      String[] parts = arg.substring(2).split("=", 2);
  // The purpose of this warmup method is to get potentially expensive one-per-process
  private int numWarmupRpcs;

      }
        } catch (Exception e) {

          blockingStub, Deadline.after(1, TimeUnit.SECONDS));
 *
  private void runFallbackBeforeStartup() throws Exception {
  private GrpclbRouteType doRpcAndGetPath(
  // of the actual test case.
          + "client. Default: "
    runShellCmd(induceFallbackCmd);
    boolean fallBack = false;
        fallBack = true;
    ComputeEngineChannelBuilder builder = ComputeEngineChannelBuilder.forTarget(serverUri);
        customCredentialsType = value;
      channel.awaitTermination(1, TimeUnit.SECONDS);
    TestServiceGrpc.TestServiceBlockingStub stub = TestServiceGrpc.newBlockingStub(channel);
import io.grpc.ManagedChannel;
          + "for fallback to occur after inducing fallback. Default: "

      }
        skipNetCmd = Boolean.valueOf(value);
          + "LB/backend addresses becoming unreachable"
  // test cases. Note that the warmup phase is done using a separate channel from the
      SimpleResponse response = stub
          e.printStackTrace();

    blockingStub = TestServiceGrpc.newBlockingStub(channel);
   * Entry point.
            new InputStreamReader(process.getInputStream(), UTF_8)));
  }

          + "\n  --skip_net_cmd                        Skip unroute and blackhole "
    logger.info("Shell command merged stdout and stderr: "
    ManagedChannel channel = createChannel();
            + "supposed to be unreachable, so this test is broken");
          client.tearDown();
  private String testCase;
    final Deadline fallbackDeadline = Deadline.after(
    Runtime.getRuntime().addShutdownHook(new Thread() {
    initStub();
        }
      if (parts.length != 2) {
      String key = parts[0];
    client.parseArgs(args);
  }
          + "\n  --server_uri                          Server target. Default: "
        fallbackDeadlineSeconds, TimeUnit.SECONDS);
      if ("server_uri".equals(key)) {
  private ManagedChannel createChannel() {

      }
      System.exit(1);
        fallbackDeadlineSeconds = Integer.valueOf(value);
 */

/*
        break;
import io.grpc.StatusRuntimeException;
        break;
  private void warmup() throws Exception {
      channel.shutdownNow();
    if (result != GrpclbRouteType.GRPCLB_ROUTE_TYPE_FALLBACK
    logger.info("doRpcAndGetPath. GrpclbRouteType result: " + result);
package io.grpc.testing.integration;

      } else if ("skip_net_cmd".equals(key)) {
      GrpclbFallbackTestClient c = new GrpclbFallbackTestClient();
    ProcessBuilder pb = new ProcessBuilder(cmd.split(" "));
        .build();
        break;
      if (grpclbRouteType == GrpclbRouteType.GRPCLB_ROUTE_TYPE_FALLBACK) {
        fallbackDeadlineSeconds, TimeUnit.SECONDS);
  }
      } else if ("induce_fallback_cmd".equals(key)) {
import com.google.common.io.CharStreams;
    if (skipNetCmd) {
  // initialization out of the way, so that we can use aggressive timeouts in the actual
      public void run() {
          + c.numWarmupRpcs
  private void parseArgs(String[] args) {
 * different failure modes.
  private TestServiceGrpc.TestServiceBlockingStub blockingStub;
          + "\n  --custom_credentials_type             Name of Credentials to use. "
    waitForFallbackAndDoRpcs(fallbackDeadline);
        channel.shutdownNow();
    }
  private void tearDown() {
import java.util.concurrent.TimeUnit;
    } catch (StatusRuntimeException ex) {
import io.grpc.testing.integration.Messages.SimpleRequest;
    }
          + c.fallbackDeadlineSeconds
      runFallbackAfterStartup();
    for (int i = 0; i < 30; i++) {
      } else if ("custom_credentials_type".equals(key)) {
      } else {
 * See the License for the specific language governing permissions and
        GrpclbRouteType.GRPCLB_ROUTE_TYPE_BACKEND,
    try {
    for (int i = 0; i < numWarmupRpcs; i++) {
    } catch (Exception ex) {
    logger.info("doRpcAndGetPath deadline: " + deadline);
    if (!fallBack) {
    channel = createChannel();
          + "TODO: add support for other types.");
      TestServiceGrpc.TestServiceBlockingStub stub, Deadline deadline) {
    Process process = pb.start();
    }
      doRpcAndGetPath(stub, Deadline.after(1, TimeUnit.SECONDS));
      Thread.sleep(1000);
      if (!arg.startsWith("--")) {
          "This test currently only supports "
          + "RPC uses a 1 second deadline). Default: "
import static java.nio.charset.StandardCharsets.UTF_8;
          + "\n  --test_case=TEST_CASE        Test case to run. Valid options are:"
 * This client is suitable for testing fallback with any "grpclb" load-balanced

    GrpclbRouteType result = GrpclbRouteType.GRPCLB_ROUTE_TYPE_UNKNOWN;
  }
          + "LB/backend addresses being unreachable"
import io.grpc.testing.integration.Messages.GrpclbRouteType;

      @Override
    logger.info("Run shell command: " + cmd);

      throw new AssertionError("Received invalid LB route type. This suggests "
  private void runShellCmd(String cmd) throws Exception {
          + c.skipNetCmd
  private void runFallbackAfterStartup() throws Exception {
    boolean usage = false;
      }
    }
        usage = true;
import java.util.logging.Logger;
 * Unless required by applicable law or agreed to in writing, software
    }

      fallbackRetryCount++;
          + "\n  --induce_fallback_cmd Shell command to induce fallback, e.g. by "
      return;
   */
      } else if ("fallback_deadline_seconds".equals(key)) {
    } else if (testCase.equals("fallback_after_startup")) {
 *
          + "on a separate warmup channel before the actual test runs (each warmup "
      logger.info("Skip net cmd because --skip_net_cmd is set to true");
        throw new AssertionError("Got grpclb route type backend. Backends are "
      Logger.getLogger(GrpclbFallbackTestClient.class.getName());

          + "--custom_credentials_type=compute_engine_channel_creds. "
  private static final Logger logger =
    logger.info("Shell command exit code: " + exitCode);
          + "Default: " + c.customCredentialsType
      System.out.println(
    }
      );
    return builder.build();
 * distributed under the License is distributed on an "AS IS" BASIS,
    logger.info("Test case: " + testCase + " done!");
public final class GrpclbFallbackTestClient {
      if (grpclbRouteType == GrpclbRouteType.GRPCLB_ROUTE_TYPE_BACKEND) {
    final SimpleRequest request = SimpleRequest.newBuilder()
        System.err.println("All arguments must be of the form --arg=value");
    builder.keepAliveTime(3600, TimeUnit.SECONDS);
          GrpclbRouteType.GRPCLB_ROUTE_TYPE_FALLBACK,
import java.io.InputStreamReader;
    } else {
  }
}
  }
      result = response.getGrpclbRouteType();
    if (usage) {
        usage = true;
      if ("help".equals(key)) {
      runFallbackBeforeStartup();
    }
          + "that the server hasn't implemented this test correctly.");
      } else if ("num_warmup_rpcs".equals(key)) {
    if (!customCredentialsType.equals("compute_engine_channel_creds")) {
  public static void main(String[] args) throws Exception {
    if (testCase.equals("fallback_before_startup")) {
 * You may obtain a copy of the License at
          + c.serverUri
  private int fallbackDeadlineSeconds = 1;
    try {
    warmup();
 * limitations under the License.
/**
 */
    }
