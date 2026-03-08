    }
 * https://groups.google.com/forum/#!forum/grpc-io
  }
      // Use the arg as the name to greet if provided
 *
      return blockingUnaryCall(
    protected HelloJsonStub(Channel channel, CallOptions callOptions) {
   * greeting.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.examples.helloworld.HelloRequest;
    @Override
    // Access a service running on the local machine on port 50051

    channel = Grpc.newChannelBuilderForAddress(host, port, InsecureChannelCredentials.create())

  }
import io.grpc.Grpc;
  public static void main(String[] args) throws Exception {
    logger.info("Greeting: " + response.getMessage());
 * See the License for the specific language governing permissions and
    }
import io.grpc.stub.AbstractStub;
  static final class HelloJsonStub extends AbstractStub<HelloJsonStub> {
      logger.log(Level.WARNING, "RPC failed: {0}", e.getStatus());
import static io.grpc.stub.ClientCalls.blockingUnaryCall;
    channel.shutdown().awaitTermination(5, TimeUnit.SECONDS);
public final class HelloJsonClient {
}
    }

  private final HelloJsonStub blockingStub;
import io.grpc.examples.helloworld.HelloReply;
    public HelloReply sayHello(HelloRequest request) {
    HelloJsonClient client = new HelloJsonClient("localhost", 50051);
    }


      super(channel, callOptions);
import io.grpc.StatusRuntimeException;

    protected HelloJsonStub(Channel channel) {
        GreeterGrpc.getSayHelloMethod()
  public HelloJsonClient(String host, int port) {
 * Copyright 2016 The gRPC Authors
    HelloReply response;
   * Greet server. If provided, the first element of {@code args} is the name to use in the

      client.greet(user);
import java.util.logging.Level;
    protected HelloJsonStub build(Channel channel, CallOptions callOptions) {

      client.shutdown();
      if (args.length > 0) {
 *
  public void shutdown() throws InterruptedException {
                JsonMarshaller.jsonMarshaller(HelloReply.getDefaultInstance()))
import io.grpc.examples.helloworld.GreeterGrpc;
      return;
/**
 * is slow.  Additionally, JSON serialization as implemented may be not resilient to malicious
                JsonMarshaller.jsonMarshaller(HelloRequest.getDefaultInstance()),
    try {
 * You may obtain a copy of the License at
    try {

  /** Say hello to server. */
      String user = "world";
/*
 */
      response = blockingStub.sayHello(request);
    HelloRequest request = HelloRequest.newBuilder().setName(name).build();
  private static final Logger logger = Logger.getLogger(HelloJsonClient.class.getName());
    }
      }
    } catch (StatusRuntimeException e) {

  }
import io.grpc.InsecureChannelCredentials;
 * this.  This code is not intended to be a production-ready implementation, since JSON encoding
import io.grpc.Channel;
 * input.

import io.grpc.CallOptions;
            .toBuilder(
      return new HelloJsonStub(channel, callOptions);
 * you may not use this file except in compliance with the License.


    } finally {
import java.util.logging.Logger;
import java.util.concurrent.TimeUnit;
  /** Construct client connecting to HelloWorld server at {@code host:port}. */
  }

      super(channel);
 * <p>If you are considering implementing your own serialization logic, contact the grpc team at
  }
    blockingStub = new HelloJsonStub(channel);
 */
 *
  public void greet(String name) {
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Unless required by applicable law or agreed to in writing, software
  private final ManagedChannel channel;

   */
          getChannel(), METHOD_SAY_HELLO, getCallOptions(), request);
 * distributed under the License is distributed on an "AS IS" BASIS,
    static final MethodDescriptor<HelloRequest, HelloReply> METHOD_SAY_HELLO =
import io.grpc.MethodDescriptor;
import io.grpc.ManagedChannel;
package io.grpc.examples.advanced;
 * Advanced example of how to swap out the serialization logic.  Normal users do not need to do
        user = args[0];

 *
 * Licensed under the Apache License, Version 2.0 (the "License");
        .build();
            .build();
    logger.info("Will try to greet " + name + " ...");
 * limitations under the License.
  /**
    }
