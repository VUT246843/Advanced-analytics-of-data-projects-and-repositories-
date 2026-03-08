      logger.info(
      client.greet("deadline client", 1000);
 * <p>This is based off the client in the helloworld example with some deadline logic added.
  /**

 *
 *
      // A smaller deadline will result in us getting a DEADLINE_EXCEEDED error.

      client.greet("deadline client [propagate]", 2000);
    logger.info("Greeting: " + response.getMessage());
import io.grpc.examples.helloworld.GreeterGrpc;
      // DEADLINE_EXCEEDED, and you should also see DEADLINE_EXCEEDED in the server output as it
    }
  public static void main(String[] args) throws Exception {
          "Calling server with an unrealistic (300ms) deadline, expecting a DEADLINE_EXCEEDED");
import io.grpc.examples.helloworld.HelloRequest;
      // to simulate a situation where a server needs to call another server to satisfy the original
  }
    HelloRequest request = HelloRequest.newBuilder().setName(name).build();
      return e.getStatus();
  }
    String target = "localhost:50051";
      // first server call and the propagated one to succeed. You should see the call fail with
   */
 *     http://www.apache.org/licenses/LICENSE-2.0
 */
 * you may not use this file except in compliance with the License.
import io.grpc.Channel;
      client.greet("deadline client", 300);
package io.grpc.examples.deadline;
import java.util.logging.Logger;
      logger.info("Calling server with propagation and a generous deadline, expected to work");
      // request. This will double the time it takes to respond to the client request, but with
 * Unless required by applicable law or agreed to in writing, software

import io.grpc.StatusRuntimeException;
          .sayHello(request);
 * Licensed under the Apache License, Version 2.0 (the "License");
    blockingStub = GreeterGrpc.newBlockingStub(channel);
      logger.log(Level.WARNING, "RPC failed: {0}", e.getStatus());
    return Status.OK;
public class DeadlineClient {
      // an increased deadline we should get a successful response.
    logger.info("Will try to greet " + name + " ...");
      logger.info(
    } finally {
  public DeadlineClient(Channel channel) {
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * limitations under the License.
 *
      // With this propagated call we reduce the deadline making it impossible for the both the



        "%1$tY-%1$tm-%1$td %1$tH:%1$tM:%1$tS %4$s %2$s %5$s%6$s%n");
      response = blockingStub.withDeadlineAfter(timeoutMillis, TimeUnit.MILLISECONDS)
import java.util.logging.ConsoleHandler;
import io.grpc.examples.helloworld.HelloReply;
  /** Construct client for accessing HelloWorld server using the existing channel. */
 * See the License for the specific language governing permissions and
import io.grpc.ManagedChannel;

 * You may obtain a copy of the License at
    HelloReply response;

 * distributed under the License is distributed on an "AS IS" BASIS,
      // runs out of time waiting for the propagated call to finish.
        .build();
 * A simple client that requests a greeting from the {@link HelloWorldServer}.
import io.grpc.Status;
}
  /** Say hello to server. */

      // The server takes 500ms to process the call, so setting a deadline further in the future we
      logger.info("Calling server with a generous deadline, expected to work");
    } catch (StatusRuntimeException e) {
    try {
      channel.shutdownNow().awaitTermination(5, TimeUnit.SECONDS);

    try {
      // should get a successful response.
import io.grpc.examples.helloworld.HelloWorldServer;
  private static final Logger logger = Logger.getLogger(DeadlineClient.class.getName());

import java.util.concurrent.TimeUnit;
   * Greet server. If provided, the first element of {@code args} is the name to use in the

      // Including the "propagate" magic string in the request will cause the server to call itself
  public Status greet(String name, long timeoutMillis) {
/*
  private final GreeterGrpc.GreeterBlockingStub blockingStub;
import java.util.logging.Level;
    System.setProperty("java.util.logging.SimpleFormatter.format",
    ManagedChannel channel = Grpc.newChannelBuilder(target, InsecureChannelCredentials.create())
    // Access a service running on the local machine on port 50051
import java.util.logging.SimpleFormatter;
      DeadlineClient client = new DeadlineClient(channel);

/**
import io.grpc.InsecureChannelCredentials;
          "Calling server with propagation and a generous deadline, expecting a DEADLINE_EXCEEDED");
 */
 * Copyright 2023 The gRPC Authors
   * greeting. The second argument is the target server.
  }
    }
import io.grpc.Grpc;
      client.greet("deadline client [propagate]", 1000);
