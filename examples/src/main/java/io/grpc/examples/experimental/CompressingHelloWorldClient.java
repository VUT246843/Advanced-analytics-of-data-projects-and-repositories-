 * <p>This class should act a drop in replacement for
    blockingStub = GreeterGrpc.newBlockingStub(channel);
public class CompressingHelloWorldClient {
  private final ManagedChannel channel;
import io.grpc.Grpc;
    logger.info("Will try to greet " + name + " ...");
  private final GreeterGrpc.GreeterBlockingStub blockingStub;
    try {
    channel = Grpc.newChannelBuilderForAddress(host, port, InsecureChannelCredentials.create())
import io.grpc.ManagedChannel;
  }
  private static final Logger logger =
/**
 *      {@link io.grpc.examples.helloworld.HelloWorldClient}.
      // Use the arg as the name to greet if provided

 *
import java.util.logging.Level;
  public static void main(String[] args) throws Exception {
 * A simple client that requests a greeting from the
      }
 * you may not use this file except in compliance with the License.
  public CompressingHelloWorldClient(String host, int port) {
    } catch (StatusRuntimeException e) {
      // This enables compression for requests. Independent of this setting, servers choose whether
import java.util.logging.Logger;
  public void shutdown() throws InterruptedException {
    channel.shutdown().awaitTermination(5, TimeUnit.SECONDS);
 *     http://www.apache.org/licenses/LICENSE-2.0
  /**
    } finally {
   * Greet server. If provided, the first element of {@code args} is the name to use in the

 */
 * You may obtain a copy of the License at
  /** Say hello to server. */

    HelloRequest request = HelloRequest.newBuilder().setName(name).build();
    }
 *
      return;
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.examples.helloworld.HelloRequest;
    logger.info("Greeting: " + response.getMessage());
      Logger.getLogger(CompressingHelloWorldClient.class.getName());
 * limitations under the License.
    CompressingHelloWorldClient client = new CompressingHelloWorldClient("localhost", 50051);
  public void greet(String name) {
import io.grpc.InsecureChannelCredentials;
import io.grpc.StatusRuntimeException;
      logger.log(Level.WARNING, "RPC failed: {0}", e.getStatus());
   */
        user = args[0];
package io.grpc.examples.experimental;
 * Copyright 2015 The gRPC Authors
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
 *      {@link io.grpc.examples.helloworld.HelloWorldServer}.

    // Access a service running on the local machine on port 50051

      client.greet(user);
      String user = "world";
 */
      if (args.length > 0) {
      response = blockingStub.withCompression("gzip").sayHello(request);

 * distributed under the License is distributed on an "AS IS" BASIS,
      client.shutdown();
 * See the License for the specific language governing permissions and
  }


    try {
  /** Construct client connecting to HelloWorld server at {@code host:port}. */
 *
  }
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.examples.helloworld.HelloReply;
}
   * greeting.
        .build();
import io.grpc.examples.helloworld.GreeterGrpc;
    HelloReply response;
      // to compress responses.
    }
/*
import java.util.concurrent.TimeUnit;
