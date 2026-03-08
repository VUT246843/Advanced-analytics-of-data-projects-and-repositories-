      if (args.length > 0) {

 *     http://www.apache.org/licenses/LICENSE-2.0
   */
    } catch (StatusRuntimeException e) {
    try {
import io.grpc.Channel;
  private void greet(String name) {
  /**
      // Use the arg as the name to greet if provided
 */
   */
    HelloReply response;
 * you may not use this file except in compliance with the License.
    blockingStub = GreeterGrpc.newBlockingStub(channel);
 * See the License for the specific language governing permissions and
   * Main start the client from the command line.
import io.grpc.ClientInterceptor;
   */
    ClientInterceptor interceptor = new HeaderClientInterceptor();
 * Copyright 2015 The gRPC Authors
    // Access a service running on the local machine on port 50051
import io.grpc.Grpc;
 *
import io.grpc.ManagedChannel;
import io.grpc.ClientInterceptors;
 * This client can help you create custom headers.
    } finally {
      }
    }
      logger.log(Level.WARNING, "RPC failed: {0}", e.getStatus());
import io.grpc.InsecureChannelCredentials;
package io.grpc.examples.header;
  private static final Logger logger = Logger.getLogger(CustomHeaderClient.class.getName());
  }
        user = args[0]; 
 * A simple client that like {@link io.grpc.examples.helloworld.HelloWorldClient}.


    originChannel = Grpc

  /**
}
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * limitations under the License.
 * You may obtain a copy of the License at
import io.grpc.examples.helloworld.GreeterGrpc;
      client.greet(user);
  private void shutdown() throws InterruptedException {
 *

      response = blockingStub.sayHello(request);
   * A custom client.
    logger.info("Greeting: " + response.getMessage());
  private CustomHeaderClient(String host, int port) {
 * Licensed under the Apache License, Version 2.0 (the "License");
    Channel channel = ClientInterceptors.intercept(originChannel, interceptor);
    logger.info("Will try to greet " + name + " ...");
  }
    originChannel.shutdown().awaitTermination(5, TimeUnit.SECONDS);
        .build();
 * Unless required by applicable law or agreed to in writing, software
    try {
      client.shutdown();
      return;
import java.util.logging.Logger;
 */

  /**

 * distributed under the License is distributed on an "AS IS" BASIS,
/**
    CustomHeaderClient client = new CustomHeaderClient("localhost", 50051);
      String user = "world";
  private final GreeterGrpc.GreeterBlockingStub blockingStub;
  public static void main(String[] args) throws Exception {
    HelloRequest request = HelloRequest.newBuilder().setName(name).build();
/*
public class CustomHeaderClient {
import io.grpc.examples.helloworld.HelloReply;
import io.grpc.examples.helloworld.HelloRequest;
import java.util.logging.Level;
import io.grpc.StatusRuntimeException;
  private final ManagedChannel originChannel;
  }
 *
   * A simple client method that like {@link io.grpc.examples.helloworld.HelloWorldClient}.

    }
import java.util.concurrent.TimeUnit;
        .newChannelBuilderForAddress(host, port, InsecureChannelCredentials.create())
