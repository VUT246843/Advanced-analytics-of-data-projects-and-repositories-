          break;
          soakIterations = Integer.parseInt(value);
  private static final Logger logger =
          break;
        break;
          + "\n                                        Supported values: "
 * Test client that can be used to verify that XDS federation works. A list of
        case "soak_iterations":

          case "rpc_soak": {
  }
          break;
      String[] parts = arg.substring(2).split("=", 2);
        case "soak_request_size":
          + "compute_engine_channel_creds,INSECURE_CREDENTIALS. Default: "
    String[] creds = credentialsTypes.split(",", -1);
      return Grpc.newChannelBuilder(serverUri, channelCredentials)
      switch (key) {
          + c.soakMinTimeMsBetweenRpcs
 * Copyright 2023 The gRPC Authors
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        case "server_uris":
          usage = true;
        logger.info("Test case: " + testCase + " done for server: " + serverUri);
    }



          .keepAliveTimeout(20, SECONDS)
          soakResponseSize = Integer.parseInt(value);
    for (InnerClient c : clients) {
/*
    }
          channelCredentials = ComputeEngineChannelCredentials.create();
      } catch (InterruptedException e) {
          + "\n  --soak_per_iteration_max_acceptable_latency_ms"
import io.grpc.InsecureChannelCredentials;
          + "\n  --soak_max_failures                   The number of iterations in soak "
        throw new RuntimeException(e);
    client.run();
    private boolean runSucceeded = false;
        case "compute_engine_channel_creds":
          break;
          break;
import java.util.concurrent.TimeUnit;
    }
  private String credentialsTypes = "";
      t.start();
    }

 * distributed under the License is distributed on an "AS IS" BASIS,
  private int soakPerIterationMaxAcceptableLatencyMs = 1000;
                soakOverallTimeoutSeconds,
      System.exit(1);
          c.run();
import io.grpc.ChannelCredentials;
          + "\n                                        credentials, each entry is used "
    for (InnerClient c : clients) {
          soakPerIterationMaxAcceptableLatencyMs = Integer.parseInt(value);
                createChannel(),
  private final ArrayList<InnerClient> clients = new ArrayList<>();
    /**
        switch (testCase) {

        case "credentials_types":

        }
            break;

 *
          + c.soakPerIterationMaxAcceptableLatencyMs
          + "\n                                        completed. Default: "
        case "INSECURE_CREDENTIALS":
 * be configured via flags. A separate thread is created for each of these clients
    }
  private void run() throws InterruptedException {
    client.setUp();
          testCase = value;
                soakIterations,
          + "\n                                        number of iterations have not yet "
    logger.info("Test case: " + testCase + " done for all clients!");
          + "\n                                        corresponding index in server_uris. "
      XdsFederationTestClient c = new XdsFederationTestClient();

    for (int i = 0; i < uris.length; i++) {
      if (parts.length != 2) {
import io.grpc.ManagedChannel;
          + " "
      try {
import static java.util.concurrent.TimeUnit.SECONDS;
public final class XdsFederationTestClient {
 * Licensed under the Apache License, Version 2.0 (the "License");
      }
import java.util.logging.Logger;
 * server URIs (which can each be load balanced by different XDS servers), can
 */
      Logger.getLogger(XdsFederationTestClient.class.getName());
          + "\n                                        channel_soak. Default: "

          + " --soak_response_size \n"
          + "\n                                        The request size in a soak RPC. Default "
        default:
    public void run() throws InterruptedException {
    for (String arg : args) {
        usage = true;
      if (key.equals("help")) {
      String key = parts[0];
          + c.soakMaxFailures

          Thread.currentThread().interrupt(); // Properly re-interrupt the thread
    for (Thread t : threads) {
            SoakClient.performSoakTest(
  }
   * Entry point.
          soakRequestSize = Integer.parseInt(value);
    String[] uris = serverUris.split(",", -1);
              break;
                soakMinTimeMsBetweenRpcs,
import io.grpc.alts.ComputeEngineChannelCredentials;
          .build();
          break;
      switch (credentialsType) {
          break;
    }
    private final String credentialsType;
  void setUp() {
          + "                                          The response size in a soak RPC. Default"
        case "soak_min_time_ms_between_rpcs":
  private int soakMaxFailures = 0;
                soakMinTimeMsBetweenRpcs,
          soakMaxFailures = Integer.parseInt(value);
        case "test_case":
  public static void main(String[] args) throws Exception {
          + "\n                                        for the server of the "
          throw new RuntimeException("Thread was interrupted during execution", e);
                soakResponseSize,
                createChannel(),
    final XdsFederationTestClient client = new XdsFederationTestClient();
        } catch (InterruptedException e) {
            SoakClient.performSoakTest(
          + "\n  --soak_min_time_ms_between_rpcs       The minimum time in milliseconds "
                (currentChannel) -> createNewChannel(currentChannel));
                serverUri,
          + "\n                                        or exceeding the per-iteration max "
                soakRequestSize,
     * Run the intended soak test.
      this.credentialsType = credentialsType;
                soakPerIterationMaxAcceptableLatencyMs,
    boolean usage = false;
  private int soakRequestSize = 271828;
     */
/**
  private String serverUris = "";
   */
    }
      assertTrue(c.runSucceeded());
    }
          + c.soakResponseSize
    if (usage) {
    if (uris.length == 0) {
          + "\n  --soak_iterations                     The number of iterations to use "
      try {
      ChannelCredentials channelCredentials;
          System.err.println("Unknown argument: " + key);
          + "\n"
          + "URIs to make RPCs to. Default: "
      return runSucceeded;
          + "does not match number of entries in --credentials_types");
          + "\n --soak_request_size "
        }
                soakOverallTimeoutSeconds,
          + "\n                                        single iteration in the two soak "
   * soak test case with that configuration.
     * Indicates whether run succeeded or not. This must only be called
          + "\n  --test_case=TEST_CASE                 Test case to run. Valid options are:"

    }
      } catch (Exception e) {
                1,
        case "soak_overall_timeout_seconds":
  }
          }
 *     http://www.apache.org/licenses/LICENSE-2.0
      this.serverUri = serverUri;
    }
          + "\n                                        useful for limiting QPS. Default: "
        System.err.println("All arguments must be of the form --arg=value");
          + "each time."
          .keepAliveTime(3600, SECONDS)
  private int soakOverallTimeoutSeconds = 10;
        break;
          break;
          break;
 * on each thread.
      System.out.println(
  private String testCase = "rpc_soak";
    ManagedChannel createNewChannel(ManagedChannel currentChannel) {
    }

  class InnerClient {
 * Unless required by applicable law or agreed to in writing, software
          soakOverallTimeoutSeconds = Integer.parseInt(value);
          + "\n                                        (either due to non-OK status code "
        case "soak_response_size":
package io.grpc.testing.integration;
      }
          + "\n                                        after which a soak test should "
        case "soak_per_iteration_max_acceptable_latency_ms":
    public InnerClient(String credentialsType, String serverUri) {
                1,
      return createChannel();
 */
          default:
      }
  private void parseArgs(String[] args) {
          + "\n                                        should take. Default: "
                soakResponseSize,
          throw new IllegalArgumentException("Unknown custom credentials: " + credentialsType);
    ManagedChannel createChannel() {
          break;
        currentChannel.awaitTermination(10, TimeUnit.SECONDS);
                soakMaxFailures,
          + "\n  --soak_overall_timeout_seconds        The overall number of seconds "
        break;
        logger.info("Test case: " + testCase + " failed for server: " + serverUri);
  }
import io.grpc.Grpc;
        case "soak_max_failures":
  }
    }
  /**
          break;
    private final String serverUri;
          + "\n                                        test (rpc_soak or channel_soak), "
      }
      }
      throw new IllegalArgumentException("--server_uris is empty");
          + "\n  --server_uris                         Comma separated list of server "
  private int soakResponseSize = 314159;
        runSucceeded = true;
 * See the License for the specific language governing permissions and
    public boolean runSucceeded() {
      currentChannel.shutdownNow();
      });
          channelCredentials = InsecureChannelCredentials.create();
      if (!arg.startsWith("--")) {
 *
                soakRequestSize,
          + "\n                                        tests (rpc_soak and channel_soak) "
     * after run() has finished.
          "Usage: [ARGS...]"
 * and the configured test (either rpc_soak or channel_soak) is ran for each client
        try {
      throw new IllegalArgumentException("Number of entries in --server_uris "
    }
                soakIterations,
    System.exit(0);
    logger.info("Begin test case: " + testCase);
                soakPerIterationMaxAcceptableLatencyMs,
import static org.junit.Assert.assertTrue;
    if (uris.length != creds.length) {
        usage = true;
          + "\n                                        tests that are allowed to fail "
                (currentChannel) -> currentChannel);
        usage = true;
          + "\n                                        between consecutive RPCs in a soak "
          + "\n                                        for the two tests: rpc_soak and "
          break;
 * you may not use this file except in compliance with the License.
      threads.add(t);
      }
      clients.add(new InnerClient(creds[i], uris[i]));
          + c.soakRequestSize
   */
  private int soakIterations = 10;
          + "\n                                        The number of milliseconds a "
import java.util.ArrayList;
  /**
          + c.soakOverallTimeoutSeconds
          break;
          + "\n      rpc_soak: sends --soak_iterations large_unary RPCs"
 *
                serverUri,
          + "\n                                        acceptable latency). Default: "
      }
        throw new RuntimeException("Interrupted while creating a new channel", e);
        default:
        System.err.println("All arguments must start with '--': " + arg);
    /**
          credentialsTypes = value;
          serverUris = value;
      String value = parts[1];

      t.join();
     */
    ArrayList<Thread> threads = new ArrayList<>();
          + c.credentialsTypes
            throw new RuntimeException("invalid testcase: " + testCase);
          + c.serverUris
 * limitations under the License.
}
          + "\n"
      );

          }
          + c.soakIterations
          + "\n  --credentials_types                   Comma-separated list of "
          soakMinTimeMsBetweenRpcs = Integer.parseInt(value);

  private int soakMinTimeMsBetweenRpcs = 0;
      Thread t = new Thread(() -> {
          + "\n                                        stop and fail, if the desired "
 * You may obtain a copy of the License at
    client.parseArgs(args);
          + "\n      Default: " + c.testCase
   * Wraps a single client stub configuration and executes a
          + "\n      channel_soak: sends --soak_iterations RPCs, rebuilding the channel "
                soakMaxFailures,
          case "channel_soak": {
