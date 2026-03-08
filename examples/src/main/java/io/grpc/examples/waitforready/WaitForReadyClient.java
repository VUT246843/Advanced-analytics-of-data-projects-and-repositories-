import io.grpc.Deadline;
 * where there is no need to fail fast.

      target = args[1];
  public static void main(String[] args) throws Exception {
    if (args.length > 1) {
import io.grpc.Grpc;
    ManagedChannel channel = Grpc.newChannelBuilder(target, InsecureChannelCredentials.create())
   * greeting. The second argument is the target server.
    blockingStub = GreeterGrpc.newBlockingStub(channel).withWaitForReady().withDeadline(deadline);
      channel.shutdownNow().awaitTermination(5, TimeUnit.SECONDS);


   *  Construct a client for accessing HelloWorld server using the existing channel which will
  public void greet(String name) {
    HelloRequest request = HelloRequest.newBuilder().setName(name).build();
 *   2. start the server - client rpc should complete
 * This is an example of using waitForReady.  This is a feature which can be used on a stub
      // ManagedChannels use resources like threads and TCP connections. To prevent leaking these

 * Unless required by applicable law or agreed to in writing, software
package io.grpc.examples.waitforready;
      logger.log(Level.WARNING, "RPC failed: {0}", e.getStatus());
}
 *
      client.greet(user);
public class WaitForReadyClient {
import io.grpc.StatusRuntimeException;
 *   1. run this client without a server running - client rpc should hang
      WaitForReadyClient clientWithTimeout =
    logger.info("Will try to greet " + name + " ...");
    //
import java.util.logging.Level;
/**
    // them until the application shuts down.
   * Greet server. If provided, the first element of {@code args} is the name to use in the
import java.util.logging.Logger;
    // Allow passing in the user and target strings as command line arguments
        System.err.println("  target  The server to connect to. Defaults to " + target);

   *  wait for the server to become ready, however long that may take, before sending the request.
 * distributed under the License is distributed on an "AS IS" BASIS,

  }
    } catch (StatusRuntimeException e) {
   */
        System.exit(1);

 * {@link io.grpc.examples.helloworld.HelloWorldServer} and defines waitForReady on the stub.
   *  if the deadline is exceeded before the server becomes ready, then the rpc call will fail with
   *  wait for the server to become ready, up to the specified deadline, before sending the request.
/*
 * you may not use this file except in compliance with the License.
    blockingStub = GreeterGrpc.newBlockingStub(channel).withWaitForReady();
    }
 * Licensed under the Apache License, Version 2.0 (the "License");
  public WaitForReadyClient(Channel channel) {
      // If server isn't running, this will fail after 5 seconds.  Will also fail if the server is
import io.grpc.examples.helloworld.GreeterGrpc;
        System.err.println("Usage: [name [target]]");
      // resources the channel should be shut down when it will no longer be used. If it may be used
  /**
      // This will wait forever until the server becomes ready
import java.util.concurrent.TimeUnit;
      // again leave it running.
  private final GreeterGrpc.GreeterBlockingStub blockingStub;
  /**
      response = blockingStub.sayHello(request);
import io.grpc.ManagedChannel;

        System.err.println();

 * See the License for the specific language governing permissions and
 * You may obtain a copy of the License at
 * To test,
    String target = "localhost:50051";
 *
  private static final Logger logger = Logger.getLogger(WaitForReadyClient.class.getName());
          new WaitForReadyClient(channel, Deadline.after(5, TimeUnit.SECONDS));
  }
 *
    // Create a communication channel to the server, known as a Channel. Channels are thread-safe
    // use TLS, use TlsChannelCredentials instead.
      // running particularly slowly and takes more than 5 minutes to respond.

      return;
    }
    try {
      }
 * Below is a simple client that requests a greeting from the
    try {
    // This is the only difference from the simple HelloWorld example
  }
   */
        System.err.println("  name    The name you wish to be greeted by. Defaults to " + user);
    logger.info("Greeting: " + response.getMessage());
 * server to become available before sending the request.  This is useful for batch workflows
 * Copyright 2023 The gRPC Authors
   *  a Status of DEADLINE_EXCEEDED without the request being sent.
import io.grpc.InsecureChannelCredentials;
 *   3. run this client again - client rpc should complete nearly immediately
   *  Construct client for accessing HelloWorld server using the existing channel which will
 * which will cause the rpcs to wait (until optional deadline is exceeded) for the
    HelloReply response;
 *
 */
  public WaitForReadyClient(Channel channel, Deadline deadline) {
import io.grpc.Channel;
    } finally {
    // For the example we use plaintext insecure credentials to avoid needing TLS certificates. To
 * limitations under the License.
import io.grpc.examples.helloworld.HelloRequest;
 *     http://www.apache.org/licenses/LICENSE-2.0
    // and reusable. It is common to create channels at the beginning of your application and reuse
 */
  /**
    String user = "world";
        .build();
  }

      clientWithTimeout.greet(user);
import io.grpc.examples.helloworld.HelloReply;
      user = args[0];
   */
  /** Say hello to server. */
    }
      if ("--help".equals(args[0])) {
    // Access a service running on the local machine on port 50051
    }
    if (args.length > 0) {
      WaitForReadyClient client = new WaitForReadyClient(channel);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
