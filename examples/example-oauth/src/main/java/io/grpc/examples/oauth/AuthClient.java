  /**
      client.greet(user);
    if (args.length > 3) {
    CallCredentials credentials = getOauthCred(clientId);


    this.blockingStub = GreeterGrpc.newBlockingStub(channel);
  private static final Logger logger = Logger.getLogger(AuthClient.class.getName());
  public static void main(String[] args) throws Exception {
/*
    }
 * Licensed under the Apache License, Version 2.0 (the "License");
package io.grpc.examples.oauth;
 *     http://www.apache.org/licenses/LICENSE-2.0
    }
      client.shutdown();

  public void shutdown() throws InterruptedException {
    String clientId = "default-client";
   * @param name name to set in HelloRequest
 *
   * and the second is the client identifier to set in JWT
    }
   * Construct client for accessing GreeterGrpc server.

  }
   */

    String user = "world";
 * limitations under the License.
   */
  /**
import io.grpc.examples.helloworld.HelloReply;
import io.grpc.Grpc;

    if (args.length > 1) {
  private final ManagedChannel channel;
    } finally {
  }

 * distributed under the License is distributed on an "AS IS" BASIS,
    this(
            .sayHello(request);
import io.grpc.examples.helloworld.GreeterGrpc;
    if (args.length > 2) {
  }
/**
            .build());
  /**
    try {
    // Use a stub with the given call credentials applied to invoke the RPC.
    }
    channel.shutdown().awaitTermination(5, TimeUnit.SECONDS);
 */
 * you may not use this file except in compliance with the License.
import java.util.concurrent.TimeUnit;
   * @return the message in the HelloReply from the server
    int port = 50051;

  private final CallCredentials callCredentials;

      port = Integer.parseInt(args[1]); // Use the second argument as the server port if provided
    AuthClient client = new AuthClient(credentials, host, port);

 *
  }
   * Say hello to server.
  private final GreeterGrpc.GreeterBlockingStub blockingStub;
import java.util.logging.Logger;
    this.channel = channel;
            .withCallCredentials(callCredentials)  //   callCredentials
import io.grpc.examples.helloworld.HelloRequest;
   * Greet server. If provided, the first element of {@code args} is the name to use in the greeting
    return response.getMessage();
  public String greet(String name) {
 *

}

        Grpc.newChannelBuilderForAddress(host, port, InsecureChannelCredentials.create())
    }
public class AuthClient {


    String host = "localhost";
    return MoreCallCredentials.from(oAuth2Credentials);
   */
        callCredentials,

 * Copyright 2023 The gRPC Authors
  /**
    if (args.length > 0) {
      clientId = args[3]; // Use the fourth argument as the client identifier if provided
import io.grpc.InsecureChannelCredentials;
 * See the License for the specific language governing permissions and
      host = args[0]; // Use the arg as the server host if provided
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * You may obtain a copy of the License at
   */

        // For this example we use plaintext to avoid needing certificates, but it is
    HelloReply response =
 */
 * Unless required by applicable law or agreed to in writing, software
 * An authenticating client that requests a greeting from the {@link AuthServer}.
   *
  AuthClient(CallCredentials callCredentials, ManagedChannel channel) {
import io.grpc.auth.MoreCallCredentials;
import io.grpc.CallCredentials;
        blockingStub
  }
  }
    this.callCredentials = callCredentials;
    logger.info("Greeting: " + response.getMessage());
        // recommended to use TlsChannelCredentials.
  private static CallCredentials getOauthCred(String clientId) {
      user = args[2]; // Use the the third argument as the name to greet if provided
    ExampleOAuth2Credentials oAuth2Credentials = new ExampleOAuth2Credentials(clientId);

    HelloRequest request = HelloRequest.newBuilder().setName(name).build();
   * Construct a client for accessing GreeterGrpc server using an existing channel.
    logger.info("Will try to greet " + name + " ...");
  AuthClient(CallCredentials callCredentials, String host, int port) {
import io.grpc.ManagedChannel;
