package io.grpc.examples.preserialized;
    }
    logger.info("Greeting: " + response.getMessage());
    if (args.length > 1) {
   * toBuilder() you can choose which of the request and response are bytes.
   * Greet server. If provided, the first element of {@code args} is the name to use in the
  public void greet(String name) {
import io.grpc.InsecureChannelCredentials;
    try {
    String user = "world";
      target = args[1];
import java.util.logging.Logger;
  public static void main(String[] args) throws Exception {
  /** Construct client for accessing hello-world server using the existing channel. */
 * A client that requests a greeting from a hello-world server, but using a pre-serialized request.
   * Modified sayHello() descriptor with bytes as the request, instead of HelloRequest. By adjusting
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      // the same as a normal stub.
import io.grpc.Grpc;
 * you may not use this file except in compliance with the License.

   * greeting. The second argument is the target server.


import io.grpc.examples.helloworld.HelloReply;
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.ManagedChannel;
 * This adjustment is client-side only; the server is unable to detect the difference, so this
        System.err.println("  name    The name you wish to be greeted by. Defaults to " + user);
  }

    }
    }
}
import io.grpc.stub.ClientCalls;
 * You may obtain a copy of the License at
      // Stubs use ClientCalls to send RPCs. Since the generated stub won't have byte[] in its
 * distributed under the License is distributed on an "AS IS" BASIS,
      response = ClientCalls.blockingUnaryCall(channel, SAY_HELLO, CallOptions.DEFAULT, request);
   */
import io.grpc.CallOptions;
import java.util.concurrent.TimeUnit;
import io.grpc.examples.helloworld.GreeterGrpc;
    byte[] request = HelloRequest.newBuilder().setName(name).build().toByteArray();
 * many servers. The same approach can avoid deserializing responses, to be stored in a database.
      client.greet(user);
import io.grpc.examples.helloworld.HelloRequest;
    this.channel = channel;
  private static final Logger logger = Logger.getLogger(PreSerializedClient.class.getName());
 * client is fully-compatible with the normal {@link HelloWorldServer}.
  private static final MethodDescriptor<byte[], HelloReply> SAY_HELLO
      user = args[0];
 * Copyright 2023 The gRPC Authors
 */
 */
    } catch (StatusRuntimeException e) {
        System.err.println("");
    } finally {
    try {
 *
  }
      = GreeterGrpc.getSayHelloMethod()
    if (args.length > 0) {
import java.util.logging.Level;
      .toBuilder(new ByteArrayMarshaller(), GreeterGrpc.getSayHelloMethod().getResponseMarshaller())
      // method signature, this uses ClientCalls directly. It isn't as convenient, but it behaves
      return;

  /**

import io.grpc.StatusRuntimeException;
 * This is a performance optimization that can be useful if you read the request from on-disk or a
      if ("--help".equals(args[0])) {
  }
/**
    HelloReply response;
public class PreSerializedClient {

 *
      }
        System.exit(1);
    ManagedChannel channel = Grpc.newChannelBuilder(target, InsecureChannelCredentials.create())
  public PreSerializedClient(Channel channel) {
        System.err.println("Usage: [name [target]]");
      PreSerializedClient client = new PreSerializedClient(channel);
import io.grpc.Channel;
import io.grpc.MethodDescriptor;
        System.err.println("  target  The server to connect to. Defaults to " + target);
 *

  /** Say hello to server. */
  private final Channel channel;

    String target = "localhost:50051";
  /**
 * See the License for the specific language governing permissions and
/*
 * limitations under the License.
      .build();
    }
    logger.info("Will try to greet " + name + " ...");
 * Unless required by applicable law or agreed to in writing, software
 * database where it is already serialized, or if you need to send the same complicated message to
        .build();
 * Licensed under the Apache License, Version 2.0 (the "License");
      channel.shutdownNow().awaitTermination(5, TimeUnit.SECONDS);
      logger.log(Level.WARNING, "RPC failed: {0}", e.getStatus());
   */
