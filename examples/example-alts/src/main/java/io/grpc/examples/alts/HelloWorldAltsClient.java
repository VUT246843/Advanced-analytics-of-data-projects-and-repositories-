      }
        System.err.println("All arguments must start with '--': " + arg);
  private String serverAddress = "localhost:10001";
    new HelloWorldAltsClient().run(args);
import java.util.concurrent.ExecutorService;

 *     http://www.apache.org/licenses/LICENSE-2.0
 * limitations under the License.
    }
 */
      }
      String value = parts[1];
 */
  private void parseArgs(String[] args) {
        usage = true;
      HelloReply resp = stub.sayHello(HelloRequest.newBuilder().setName("Waldo").build());
  }

        .executor(executor).build();
 *
      if (!arg.startsWith("--")) {
 * Unless required by applicable law or agreed to in writing, software

        break;
import java.util.logging.Logger;
      // shutdown.
      } else {
public final class HelloWorldAltsClient {
        usage = true;
        System.err.println("Unknown argument: " + key);
    boolean usage = false;
 * See the License for the specific language governing permissions and
import io.grpc.Grpc;
      executor.shutdown();
import io.grpc.examples.helloworld.GreeterGrpc;
 * Licensed under the Apache License, Version 2.0 (the "License");

      }
 * An example gRPC client that uses ALTS. Shows how to do a Unary RPC. This example can only be run
      if (parts.length != 2) {
      System.out.println(
      // Wait until the channel has terminated, since tasks can be queued after the channel is
    ExecutorService executor = Executors.newFixedThreadPool(1);
      if ("server".equals(key)) {
import java.util.concurrent.TimeUnit;
      System.exit(1);
        serverAddress = value;
  }
    }
 * You may obtain a copy of the License at
    ManagedChannel channel = Grpc.newChannelBuilder(serverAddress, AltsChannelCredentials.create())
 *
              + c.serverAddress);
import java.util.logging.Level;
}
import io.grpc.examples.helloworld.HelloRequest;
    for (String arg : args) {

      logger.log(Level.INFO, "Got {0}", resp);
        break;
      String key = parts[0];
  }
import io.grpc.alts.AltsChannelCredentials;
package io.grpc.examples.alts;
        break;
        usage = true;
      channel.awaitTermination(1, TimeUnit.SECONDS);
/**
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  private void run(String[] args) throws InterruptedException {
        break;
    parseArgs(args);
    try {
  private static final Logger logger = Logger.getLogger(HelloWorldAltsClient.class.getName());
    }
 * on Google Cloud Platform.
 * distributed under the License is distributed on an "AS IS" BASIS,
        usage = true;
import java.util.concurrent.Executors;
 *

      }
import io.grpc.ManagedChannel;
      if ("help".equals(key)) {

  public static void main(String[] args) throws InterruptedException {
          "Usage: [ARGS...]"
      HelloWorldAltsClient c = new HelloWorldAltsClient();
              + "\n  --server=SERVER_ADDRESS        Server address to connect to. Default "
      GreeterGrpc.GreeterBlockingStub stub = GreeterGrpc.newBlockingStub(channel);
    } finally {
 * Copyright 2018 The gRPC Authors
      channel.shutdown();
 * you may not use this file except in compliance with the License.
              + "\n"
/*
        System.err.println("All arguments must be of the form --arg=value");
    if (usage) {
      String[] parts = arg.substring(2).split("=", 2);
import io.grpc.examples.helloworld.HelloReply;
