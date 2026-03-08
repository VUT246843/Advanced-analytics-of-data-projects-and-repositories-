  private final GreeterGrpc.GreeterBlockingStub blockingStub;
      host = args[0]; // Use the arg as the server host if provided
import java.util.logging.Logger;
    if (args.length > 1) {
            .sayHello(request);
package io.grpc.examples.jwtauth;
    if (args.length > 3) {
   * Construct client for accessing GreeterGrpc server using the existing channel.
   * @return the message in the HelloReply from the server
    this(
   * @param name name to set in HelloRequest
    this.callCredentials = callCredentials;
 *
import io.grpc.examples.helloworld.HelloReply;



 *
import io.grpc.examples.helloworld.HelloRequest;
 * Copyright 2019 The gRPC Authors
    if (args.length > 0) {
    String clientId = "default-client";
 *     http://www.apache.org/licenses/LICENSE-2.0
import java.util.concurrent.TimeUnit;
   */
    logger.info("Greeting: " + response.getMessage());
import io.grpc.Grpc;

        callCredentials,
 * See the License for the specific language governing permissions and
  private final ManagedChannel channel;
   */
   * Greet server. If provided, the first element of {@code args} is the name to use in the greeting

 */
      user = args[2]; // Use the the third argument as the name to greet if provided
  /**
      client.shutdown();
    channel.shutdown().awaitTermination(5, TimeUnit.SECONDS);

 * An authenticating client that requests a greeting from the {@link AuthServer}.

import io.grpc.CallCredentials;

    this.channel = channel;
/*
  AuthClient(CallCredentials callCredentials, String host, int port) {
   */
  }
import io.grpc.ManagedChannel;

 * distributed under the License is distributed on an "AS IS" BASIS,
  public String greet(String name) {
public class AuthClient {
            .build());
   * and the second is the client identifier to set in JWT
   * Construct client for accessing GreeterGrpc server.
    logger.info("Will try to greet " + name + " ...");
        // For this example we use plaintext to avoid needing certificates, but it is
 * You may obtain a copy of the License at

        Grpc.newChannelBuilderForAddress(host, port, InsecureChannelCredentials.create())
    CallCredentials credentials = new JwtCredential(clientId);
    }
        // recommended to use TlsChannelCredentials.
  public void shutdown() throws InterruptedException {
    }

    AuthClient client = new AuthClient(credentials, host, port);
   */
            .withCallCredentials(callCredentials)
 * you may not use this file except in compliance with the License.

  private static final Logger logger = Logger.getLogger(AuthClient.class.getName());
  }
    }
      clientId = args[3]; // Use the fourth argument as the client identifier if provided
  private final CallCredentials callCredentials;
  public static void main(String[] args) throws Exception {
    String host = "localhost";
    String user = "world";
import io.grpc.InsecureChannelCredentials;
    }
    try {
    } finally {
/**
    // Use a stub with the given call credentials applied to invoke the RPC.
 *
    HelloReply response =
    }
}

   *
    return response.getMessage();
   * Say hello to server.
    if (args.length > 2) {
  }
 */
  }
  /**


    int port = 50051;
 * limitations under the License.
 * Unless required by applicable law or agreed to in writing, software
  /**
  AuthClient(CallCredentials callCredentials, ManagedChannel channel) {

 * Licensed under the Apache License, Version 2.0 (the "License");
      client.greet(user);
import io.grpc.examples.helloworld.GreeterGrpc;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      port = Integer.parseInt(args[1]); // Use the second argument as the server port if provided
  /**
  }
    this.blockingStub = GreeterGrpc.newBlockingStub(channel);
    HelloRequest request = HelloRequest.newBuilder().setName(name).build();
        blockingStub
