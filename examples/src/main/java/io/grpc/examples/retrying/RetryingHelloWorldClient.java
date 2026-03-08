      statusRuntimeException = e;
  }
    blockingStub = GreeterGrpc.newBlockingStub(channel);
import io.grpc.examples.helloworld.HelloReply;
            }
            new JsonReader(

      Map<String, ?> serviceConfig = getRetryingServiceConfig();
   */
          });
              client.greet(userId);
          "Retrying enabled. To disable retries, run the client with environment variable {0}=true.",
import java.util.concurrent.TimeUnit;
public class RetryingHelloWorldClient {
    ForkJoinPool executor = new ForkJoinPool();
import java.util.logging.Logger;
import io.grpc.Grpc;

/**
    boolean enableRetries = !Boolean.parseBoolean(System.getenv(ENV_DISABLE_RETRYING));
    } catch (StatusRuntimeException e) {

        = Grpc.newChannelBuilderForAddress(host, port, InsecureChannelCredentials.create());
      channelBuilder.defaultServiceConfig(serviceConfig).enableRetry();
 * Licensed under the Apache License, Version 2.0 (the "License");
}
   */
    final RetryingHelloWorldClient client = new RetryingHelloWorldClient("localhost", 50051, enableRetries);
  /**
  }
  }
    }
    HelloReply response = null;
 *
    executor.awaitQuiescence(100, TimeUnit.SECONDS);
import java.io.InputStreamReader;
  private final GreeterGrpc.GreeterBlockingStub blockingStub;
package io.grpc.examples.retrying;

  private static final Logger logger = Logger.getLogger(RetryingHelloWorldClient.class.getName());
    HelloRequest request = HelloRequest.newBuilder().setName(name).build();
 * you may not use this file except in compliance with the License.
      final String userId = "user" + i;
 * A client that requests a greeting from the {@link RetryingHelloWorldServer} with a retrying policy.
 */

                        "retrying_service_config.json"),

          Level.INFO,
      failedRpcs.incrementAndGet();
    return new Gson()
import io.grpc.ManagedChannel;
          Level.INFO,
  static final String ENV_DISABLE_RETRYING = "DISABLE_RETRYING_IN_RETRYING_EXAMPLE";

    if (enableRetries) {
    StatusRuntimeException statusRuntimeException = null;
  public static void main(String[] args) throws Exception {
 * Unless required by applicable law or agreed to in writing, software
 * You may obtain a copy of the License at
    channel.shutdown().awaitTermination(60, TimeUnit.SECONDS);

    if (enableRetries) {
    } else {
    }

      executor.execute(
  }
  /**
  public void greet(String name) {
import java.util.logging.Level;
 * See the License for the specific language governing permissions and
        "\n\nTotal RPCs sent: {0}. Total RPCs failed: {1}\n",
import java.util.concurrent.ForkJoinPool;
import static java.nio.charset.StandardCharsets.UTF_8;
            @Override
    for (int i = 0; i < 50; i++) {
 * Copyright 2020 The gRPC Authors
  public RetryingHelloWorldClient(String host, int port, boolean enableRetries) {
    client.shutdown();
      logger.log(
    }
 *
      logger.log(Level.INFO,"RPC failed: {0}", new Object[]{statusRuntimeException.getStatus()});
    ManagedChannelBuilder<?> channelBuilder


import io.grpc.examples.helloworld.GreeterGrpc;
  private final AtomicInteger failedRpcs = new AtomicInteger();
   * Say hello to server in a blocking unary call.
    try {
            public void run() {
                    RetryingHelloWorldClient.class.getResourceAsStream(

import io.grpc.StatusRuntimeException;

 */
    if (statusRuntimeException == null) {
 * limitations under the License.
    executor.shutdown();
            Map.class);
  protected Map<String, ?> getRetryingServiceConfig() {
        Level.INFO,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
            totalRpcs.get(), failedRpcs.get()});
  private final boolean enableRetries;

                new InputStreamReader(
    }



          "Retrying disabled. To enable retries, unset environment variable {0} and then run the client.",
    this.enableRetries = enableRetries;
      logger.log(
import io.grpc.ManagedChannelBuilder;
import java.util.Map;
    channel = channelBuilder.build();
 *
        .fromJson(
  private void printSummary() {
 *     http://www.apache.org/licenses/LICENSE-2.0
 * distributed under the License is distributed on an "AS IS" BASIS,
import com.google.gson.Gson;
          ENV_DISABLE_RETRYING);
    }
  }
import io.grpc.InsecureChannelCredentials;
          new Runnable() {
   * Construct client connecting to HelloWorld server at {@code host:port}.
import io.grpc.examples.helloworld.HelloRequest;
    client.printSummary();
          ENV_DISABLE_RETRYING);
                    UTF_8)),
/*
    logger.log(
      response = blockingStub.sayHello(request);
        new Object[]{
    } else {
  public void shutdown() throws InterruptedException {
      logger.log(Level.INFO,"Greeting: {0}", new Object[]{response.getMessage()});
    totalRpcs.incrementAndGet();
import java.util.concurrent.atomic.AtomicInteger;
  }
      logger.info("Client started with retrying configuration: " + serviceConfig);
  private final AtomicInteger totalRpcs = new AtomicInteger();
  private final ManagedChannel channel;
import com.google.gson.stream.JsonReader;
