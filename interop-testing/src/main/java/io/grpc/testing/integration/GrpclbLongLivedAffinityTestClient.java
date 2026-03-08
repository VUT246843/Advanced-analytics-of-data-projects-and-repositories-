      }
        String serverId = response.getServerId();
  }
        usage = true;
  }
  private void run() throws Exception {
      Thread.sleep(rpcIntermissionMillis);
        rpcErrorBudget = Math.min(20, rpcErrorBudget + 1);
        rpcErrorBudget--;
  private void parseArgs(String[] args) {
        logger.info("rpcErrorBudget after refresh: " + rpcErrorBudget);
    });
    }
        rpcIntermissionSeconds = Long.parseLong(value);
        TimeUnit.MINUTES.toMillis(rpcErrorBudgetIncreaseMinutes);
        break;

  private void shutdown() {
    blockingStub = TestServiceGrpc.newBlockingStub(channel);
          + "\n  --target=TARGET          Server target.             Default " + c.target
 *

        try {
      if (!arg.startsWith("--")) {
/*
 * you may not use this file except in compliance with the License.
import io.grpc.ManagedChannel;
      @SuppressWarnings("CatchAndPrintStackTrace")

      Logger.getLogger(GrpclbLongLivedAffinityTestClient.class.getName());
        break;
        logger.info("Received response");
 *
    long lastRpcErrorBudgetIncreaseTimeMillis = startTimeMillis;
      if (nowMillis > endTimeMillis) {
        logger.log(Level.WARNING, "RPC error. rpcErrorBudget=" + rpcErrorBudget, e);
    final GrpclbLongLivedAffinityTestClient client = new GrpclbLongLivedAffinityTestClient();
    logger.info("Test passed.");
    long rpcErrorBudget = 1;
 * Unless required by applicable law or agreed to in writing, software
          + c.totalTestSeconds
    if (usage) {
          "Usage: [ARGS...]"
            blockingStub.withDeadlineAfter(1, TimeUnit.MINUTES).unaryCall(request);
    channel = createChannel();
        logger.info("Sending request");
  private void setUp() {
        lastRpcErrorBudgetIncreaseTimeMillis = nowMillis;
        .setResponseSize(314159)
        rpcErrorBudgetIncreaseMinutes = Long.parseLong(value);
        System.err.println("Unknown argument: " + key);
      }
      if (channel != null) {
    } catch (Exception ex) {
          + affinityBreakageBudgetIncreasePeriodMillis) {
      } else {
      @Override
        break;
        } catch (Exception e) {
  }
import io.grpc.alts.ComputeEngineChannelBuilder;
          + "\n  --rpc_error_budget_increase_minutes=MINUTES         Default "
  private String target = "directpath-grpclb-with-pick-first-test.googleapis.com";
    }
  }
      try {
import java.util.logging.Level;
          + c.rpcIntermissionSeconds
        usage = true;
      String[] parts = arg.substring(2).split("=", 2);
        break;

      } else if ("affinity_breakage_budget_increase_minutes".equals(key)) {
        target = value;
          + "\n  --total_test_seconds=SECONDS                        Default "
    String lastServerId = null;
    }
      }
            .setBody(ByteString.copyFrom(new byte[271828])))
      client.run();
          }
  /**
          if (affinityBreakageBudget < 0) {
    client.parseArgs(args);
      String key = parts[0];
          + c.affinityBreakageBudgetIncreaseMinutes
        }
    final long rpcIntermissionMillis = TimeUnit.SECONDS.toMillis(rpcIntermissionSeconds);
        .setFillServerId(true)
          + "\n"
      if (nowMillis > lastAffinityBreakageBudgetIncreaseTimeMillis
    client.setUp();
  private long affinityBreakageBudgetIncreaseMinutes = 90;
      long nowMillis = System.currentTimeMillis();
public final class GrpclbLongLivedAffinityTestClient {
      public void run() {
    try {
import io.grpc.StatusRuntimeException;
      }
          e.printStackTrace();
        affinityBreakageBudget = Math.min(3, affinityBreakageBudget + 1);
      client.shutdown();
      System.out.println(

      if (parts.length != 2) {
          + c.rpcErrorBudgetIncreaseMinutes
      }
      }
    final long affinityBreakageBudgetIncreasePeriodMillis =
    final long startTimeMillis = System.currentTimeMillis();
        logger.info("Time is up");
          logger.warning(msg + ". affinityBreakageBudget=" + affinityBreakageBudget);
 * Test client that verifies all requests are sent to the same server even running for an extended
  }
      if ("target".equals(key)) {
        }
          + "\n  --rpc_intermission_seconds=SECONDS                  Default "
        lastAffinityBreakageBudgetIncreaseTimeMillis = nowMillis;
import java.util.concurrent.TimeUnit;
        break;
        if (lastServerId != null && !lastServerId.equals(serverId)) {
      }
    final long rpcErrorBudgetIncreasePeriodMillis =
          affinityBreakageBudget--;

  private long rpcErrorBudgetIncreaseMinutes = 2;
        TimeUnit.MINUTES.toMillis(affinityBreakageBudgetIncreaseMinutes);
package io.grpc.testing.integration;

    }
      } else if ("rpc_error_budget_increase_minutes".equals(key)) {
      }
  private static final Logger logger =
      throw new RuntimeException(ex);
 */
 * See the License for the specific language governing permissions and
          // At this moment logger may have stopped working
          + "\n  --affinity_breakage_budget_increase_minutes=MINUTES Default "
    final SimpleRequest request = SimpleRequest.newBuilder()
 * Licensed under the Apache License, Version 2.0 (the "License");
  TestServiceGrpc.TestServiceBlockingStub blockingStub;
    } finally {
  }
        }
      );
 * time, while allowing for occasionally switching server.  This is intended for testing the GRPCLB
/**
 */
 *
    while (true) {
    long lastAffinityBreakageBudgetIncreaseTimeMillis = startTimeMillis;
 * limitations under the License.
}
    }
        logger.info("affinityBreakageBudget after refresh: " + affinityBreakageBudget);
   */
        affinityBreakageBudgetIncreaseMinutes = Long.parseLong(value);
          String msg = "Expected serverId " + lastServerId + ", but got " + serverId;

  public static void main(String[] args) throws Exception {
    return ComputeEngineChannelBuilder.forTarget(target).build();
      System.exit(1);
  private long rpcIntermissionSeconds = 1;
        System.err.println("All arguments must start with '--': " + arg);
    final long endTimeMillis = startTimeMillis + TimeUnit.SECONDS.toMillis(totalTestSeconds);
    Runtime.getRuntime().addShutdownHook(new Thread() {
import io.grpc.testing.integration.Messages.Payload;
import io.grpc.testing.integration.Messages.SimpleRequest;
        usage = true;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.testing.integration.Messages.SimpleResponse;
 * Copyright 2019 The gRPC Authors
        totalTestSeconds = Long.parseLong(value);
 *     http://www.apache.org/licenses/LICENSE-2.0

      }
      String value = parts[1];
          client.shutdown();

      GrpclbLongLivedAffinityTestClient c = new GrpclbLongLivedAffinityTestClient();

        .setPayload(Payload.newBuilder()

            throw new AssertionError(msg);
      if ("help".equals(key)) {
      } else if ("total_test_seconds".equals(key)) {
        channel.awaitTermination(1, TimeUnit.SECONDS);

        usage = true;
 * distributed under the License is distributed on an "AS IS" BASIS,
      if (nowMillis > lastRpcErrorBudgetIncreaseTimeMillis + rpcErrorBudgetIncreasePeriodMillis) {
          throw e;

        .build();
import com.google.protobuf.ByteString;
   * Entry point.
        System.err.println("All arguments must be of the form --arg=value");

    for (String arg : args) {
 * You may obtain a copy of the License at
  ManagedChannel channel;

  private ManagedChannel createChannel() {
import java.util.logging.Logger;
    try {
      } catch (StatusRuntimeException e) {
  private long totalTestSeconds = 60;

      }
    logger.info("Test started");
        if (rpcErrorBudget < 0) {
 * pick_first mode in GCE.
    boolean usage = false;
    long affinityBreakageBudget = 1;
        SimpleResponse response =
      } else if ("rpc_intermission_seconds".equals(key)) {
        channel.shutdownNow();
