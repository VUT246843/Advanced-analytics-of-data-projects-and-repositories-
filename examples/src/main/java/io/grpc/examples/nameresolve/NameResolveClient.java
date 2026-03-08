 * you may not use this file except in compliance with the License.

        HelloRequest request = HelloRequest.newBuilder().setName(name).build();
    }

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.examples.helloworld.HelloRequest;
            }
    public static final String channelTarget = "example:///lb.example.grpc.io";
            response = blockingStub.sayHello(request);
        }

            channel.shutdownNow().awaitTermination(5, TimeUnit.SECONDS);
        ManagedChannel channel = ManagedChannelBuilder.forTarget("localhost:50051")
            NameResolveClient client = new NameResolveClient(channel);
}
        } catch (StatusRuntimeException e) {
            NameResolveClient client = new NameResolveClient(channel);
 *
    }
        try {
import java.util.logging.Logger;
          "resolver.example.grpc.io" is converted to {@link java.net.URI.path}
 * Copyright 2022 The gRPC Authors
            .build();

        } finally {
 *
public class NameResolveClient {
/*
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
        logger.info("Change to use example name resolver");
         */
        logger.info("Use default DNS resolver");
            .defaultLoadBalancingPolicy("round_robin")
package io.grpc.examples.nameresolve;
                client.greet("request" + i);
import java.util.concurrent.TimeUnit;
            .usePlaintext()
 */

            channel.shutdownNow().awaitTermination(5, TimeUnit.SECONDS);
        try {
    private final GreeterGrpc.GreeterBlockingStub blockingStub;
        blockingStub = GreeterGrpc.newBlockingStub(channel);
 * Licensed under the Apache License, Version 2.0 (the "License");
            for (int i = 0; i < 5; i++) {
                .usePlaintext()
    public static void main(String[] args) throws Exception {

    private static final Logger logger = Logger.getLogger(NameResolveClient.class.getName());
        }
        NameResolverRegistry.getDefaultRegistry().register(new ExampleNameResolverProvider());
        HelloReply response;


import io.grpc.examples.helloworld.GreeterGrpc;
 * You may obtain a copy of the License at
    public NameResolveClient(Channel channel) {
            logger.log(Level.WARNING, "RPC failed: {0}", e.getStatus());
    }
 * distributed under the License is distributed on an "AS IS" BASIS,
 * limitations under the License.
                .build();
        logger.info("Greeting: " + response.getMessage());
 * See the License for the specific language governing permissions and
    public void greet(String name) {
        } finally {
        }
        try {

import io.grpc.*;
            for (int i = 0; i < 5; i++) {
import java.util.logging.Level;
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.examples.helloworld.HelloReply;
        /*
        channel = ManagedChannelBuilder.forTarget(channelTarget)
                client.greet("request" + i);
            }
          Dial to "example:///resolver.example.grpc.io", use {@link ExampleNameResolver} to create connection
            return;
