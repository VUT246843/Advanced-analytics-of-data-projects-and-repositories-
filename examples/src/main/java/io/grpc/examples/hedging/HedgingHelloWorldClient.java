
 * See the License for the specific language governing permissions and
        latency50 = latency;
      logger.log(
 * You may obtain a copy of the License at
            + "95% latency: {4}ms\n"
    for (int i = 0; i < rpcCount; i++) {
    }
    client.printSummary();
 *
    executor.awaitQuiescence(100, TimeUnit.SECONDS);
    if (statusRuntimeException == null) {
      Map<String, ?> hedgingServiceConfig =

 *
            + "50% latency: {2}ms\n"
  public void greet(String name) {
        latency95 = latency;

            + "99.9% latency: {6}ms\n"
import java.util.concurrent.ForkJoinPool;
  private final PriorityBlockingQueue<Long> latencies = new PriorityBlockingQueue<>();
            public void run() {
      }
    } catch (StatusRuntimeException e) {
import com.google.gson.stream.JsonReader;
                  Map.class);
      logger.log(
        latencyMax = latency;
              .fromJson(
    executor.shutdown();
            + "90% latency: {3}ms\n"

import io.grpc.examples.helloworld.GreeterGrpc;
        latency90 = latency;
    for (int i = 0; i < 2000; i++) {
          new Object[] {statusRuntimeException.getStatus(), latencyMills});
    long latency999 = 0L;
      }
          new Object[] {response.getMessage(), latencyMills});
import io.grpc.Grpc;
      }
    final HedgingHelloWorldClient client = new HedgingHelloWorldClient("localhost", 50051, hedging);
  /** Construct client connecting to HelloWorld server at {@code host:port}. */
import java.io.InputStreamReader;
              client.greet(userId);
 * you may not use this file except in compliance with the License.
import io.grpc.ManagedChannelBuilder;


import java.util.logging.Level;
    long latencyMills = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - startTime);

  public HedgingHelloWorldClient(String host, int port, boolean hedging) {
            @Override
    blockingStub = GreeterGrpc.newBlockingStub(channel);
      if (i == rpcCount - 1) {
    long latency95 = 0L;
  static final String ENV_DISABLE_HEDGING = "DISABLE_HEDGING_IN_HEDGING_EXAMPLE";
  private final AtomicInteger failedRpcs = new AtomicInteger();
 */

  /** Say hello to server. */
            + "========================\n",
            + (hedging ? "[Hedging enabled]\n" : "[Hedging disabled]\n")

          Level.INFO,
public class HedgingHelloWorldClient {
      logger.log(
  public void shutdown() throws InterruptedException {
      if (i == rpcCount * 999 / 1000 - 1) {
            + "========================\n"
          Level.INFO,

 * Licensed under the Apache License, Version 2.0 (the "License");
        Level.INFO,
    this.hedging = hedging;

    HelloReply response = null;
import java.util.Map;
    channel = channelBuilder.build();
import java.util.concurrent.atomic.AtomicInteger;
      executor.execute(
  public static void main(String[] args) throws Exception {
    ManagedChannelBuilder<?> channelBuilder

            latency50, latency90, latency95, latency99, latency999, latencyMax});
        latency99 = latency;
    long latency90 = 0L;
            rpcCount, failedRpcs.get(),
import io.grpc.examples.helloworld.HelloReply;
import io.grpc.InsecureChannelCredentials;
    }


      }
        latency999 = latency;
          });
          new Runnable() {
    long latencyMax = 0L;
import java.util.concurrent.TimeUnit;
 */
  private final ManagedChannel channel;
    }
          "RPC failed: {0}. Latency: {1}ms",
    }
import static java.nio.charset.StandardCharsets.UTF_8;
    ForkJoinPool executor = new ForkJoinPool();
 * limitations under the License.
        = Grpc.newChannelBuilderForAddress(host, port, InsecureChannelCredentials.create());
    } else {
    logger.log(
    HelloRequest request = HelloRequest.newBuilder().setName(name).build();
          Level.INFO,
      statusRuntimeException = e;
  }
            + "Max latency: {7}ms\n"
    client.shutdown();
package io.grpc.examples.hedging;
    }
      final String userId = "user" + i;
  }
          new Gson()
      if (i == rpcCount * 50 / 100 - 1) {
import io.grpc.StatusRuntimeException;
  private final GreeterGrpc.GreeterBlockingStub blockingStub;
      }
/*
                  new JsonReader(
      }
import com.google.gson.Gson;
      if (i == rpcCount * 95 / 100 - 1) {
    channel.shutdown().awaitTermination(5, TimeUnit.SECONDS);
    try {
  }
      if (i == rpcCount * 90 / 100 - 1) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    boolean hedging = !Boolean.parseBoolean(System.getenv(ENV_DISABLE_HEDGING));
      if (i == rpcCount * 99 / 100 - 1) {
import java.util.logging.Logger;
/**
 *     http://www.apache.org/licenses/LICENSE-2.0
    }
      channelBuilder.defaultServiceConfig(hedgingServiceConfig).enableRetry();
    long latency50 = 0L;
                          HedgingHelloWorldClient.class.getResourceAsStream(
  private final boolean hedging;
import io.grpc.ManagedChannel;
    long startTime = System.nanoTime();
                          UTF_8)),
  private static final Logger logger = Logger.getLogger(HedgingHelloWorldClient.class.getName());
    } else {
          ENV_DISABLE_HEDGING);
  }
      logger.log(
          "Greeting: {0}. Latency: {1}ms",
    if (hedging) {
 * Unless required by applicable law or agreed to in writing, software
      failedRpcs.incrementAndGet();
      response = blockingStub.sayHello(request);
          ENV_DISABLE_HEDGING);
          "To disable hedging, run the client with environment variable {0}=true.",
}
            }
                      new InputStreamReader(
 * A client that requests a greeting from the {@link HedgingHelloWorldServer} with a hedging policy.
        "\n\nTotal RPCs sent: {0}. Total RPCs failed: {1}\n"

          "To enable hedging, unset environment variable {0} and then run the client.",
        new Object[]{

    long latency99 = 0L;
      long latency = latencies.poll();
 *
            + "99% latency: {5}ms\n"
  void printSummary() {
import java.util.concurrent.PriorityBlockingQueue;
          Level.INFO,
    StatusRuntimeException statusRuntimeException = null;
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
 * Copyright 2019 The gRPC Authors
                              "hedging_service_config.json"),
    int rpcCount = latencies.size();
    if (hedging) {
import io.grpc.examples.helloworld.HelloRequest;
    latencies.offer(latencyMills);
