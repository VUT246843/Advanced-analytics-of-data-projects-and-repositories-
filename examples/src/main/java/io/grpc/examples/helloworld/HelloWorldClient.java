 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    } catch (StatusRuntimeException e) {
        System.exit(1);
      response = blockingStub.sayHello(request);
    // shut it down.
 * A simple client that requests a greeting from the {@link HelloWorldServer}.
 * Unless required by applicable law or agreed to in writing, software
  }
  }
import io.grpc.Channel;
 * Copyright 2015 The gRPC Authors
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
    // For the example we use plaintext insecure credentials to avoid needing TLS certificates. To
 */
    // Create a communication channel to the server, known as a Channel. Channels are thread-safe
    }
    String user = "world";
        System.err.println("");
        System.err.println("  target  The server to connect to. Defaults to " + target);
        .build();
    }


import io.grpc.Grpc;
   * Greet server. If provided, the first element of {@code args} is the name to use in the
    if (args.length > 1) {
 * See the License for the specific language governing permissions and
   * greeting. The second argument is the target server.
 * You may obtain a copy of the License at
    // them until the application shuts down.
        System.err.println("Usage: [name [target]]");
    // and reusable. It is common to create channels at the beginning of your application and reuse
    blockingStub = GreeterGrpc.newBlockingStub(channel);
        System.err.println("  name    The name you wish to be greeted by. Defaults to " + user);
public class HelloWorldClient {

    String target = "localhost:50051";

 */
    logger.info("Greeting: " + response.getMessage());
      return;
 * distributed under the License is distributed on an "AS IS" BASIS,
    ManagedChannel channel = Grpc.newChannelBuilder(target, InsecureChannelCredentials.create())
  }
    logger.info("Will try to greet " + name + " ...");
  public void greet(String name) {
    // Allow passing in the user and target strings as command line arguments
      // resources the channel should be shut down when it will no longer be used. If it may be used
  /** Say hello to server. */
    // Passing Channels to code makes code easier to test and makes it easier to reuse Channels.
      logger.log(Level.WARNING, "RPC failed: {0}", e.getStatus());
 *
  /**
      client.greet(user);
import java.util.logging.Logger;
import java.util.logging.Level;
package io.grpc.examples.helloworld;
      target = args[1];
/**
      // again leave it running.
 * limitations under the License.
    // 'channel' here is a Channel, not a ManagedChannel, so it is not this code's responsibility to
import io.grpc.StatusRuntimeException;
import java.util.concurrent.TimeUnit;
  private final GreeterGrpc.GreeterBlockingStub blockingStub;

import io.grpc.ManagedChannel;
    } finally {
    HelloReply response;
import io.grpc.InsecureChannelCredentials;
    // use TLS, use TlsChannelCredentials instead.
 * you may not use this file except in compliance with the License.
  private static final Logger logger = Logger.getLogger(HelloWorldClient.class.getName());
    }
 *
      if ("--help".equals(args[0])) {
    }


  public HelloWorldClient(Channel channel) {
    // Access a service running on the local machine on port 50051
      channel.shutdownNow().awaitTermination(5, TimeUnit.SECONDS);
      user = args[0];
    if (args.length > 0) {
      HelloWorldClient client = new HelloWorldClient(channel);

/*
   */
    //
 * Licensed under the Apache License, Version 2.0 (the "License");
    try {
    HelloRequest request = HelloRequest.newBuilder().setName(name).build();
}
      }
      // ManagedChannels use resources like threads and TCP connections. To prevent leaking these
    try {

  /** Construct client for accessing HelloWorld server using the existing channel. */
  public static void main(String[] args) throws Exception {
