import io.grpc.examples.helloworld.GreeterGrpc;
import java.util.logging.Logger;
 * each with 2 addresses.
         */
 *
        NameResolverRegistry.getDefaultRegistry()
            channel.shutdownNow().awaitTermination(5, TimeUnit.SECONDS);

import io.grpc.examples.helloworld.HelloRequest;
 * Then it sends 10 requests using the example nameresolver and round robin load balancer.  These
        try {
 */

import io.grpc.StatusRuntimeException;
            DualStackClient client = new DualStackClient(channel);
        HelloReply response;
        logger.info("\n **** Use default DNS resolver ****");
                client.greet("request:" + i);
        channel = ManagedChannelBuilder.forTarget(channelTarget)
public class DualStackClient {

        } finally {
        } catch (StatusRuntimeException e) {
 * limitations under the License.
 * requests are evenly distributed among the 3 servers rather than favoring the server listening
import java.util.logging.Level;
            .register(new ExampleDualStackNameResolverProvider());
        logger.info("Greeting: " + response.getMessage());
            response = blockingStub.sayHello(request);
 * Licensed under the Apache License, Version 2.0 (the "License");
 * You may obtain a copy of the License at
import io.grpc.ManagedChannel;
        } finally {
                .usePlaintext()
/**
        /*
 * distributed under the License is distributed on an "AS IS" BASIS,
            }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.examples.helloworld.HelloReply;
                client.greet("request:" + i);
        blockingStub = GreeterGrpc.newBlockingStub(channel);
 * See the License for the specific language governing permissions and
            return;
            for (int i = 0; i < 5; i++) {

 */
            }
        }
        logger.info("\n  **** Change to use example name resolver ****");
import io.grpc.ManagedChannelBuilder;
 * on both addresses because the ExampleDualStackNameResolver groups the 3 servers as 3 endpoints
    }
 * Copyright 2024 The gRPC Authors
/*
}
 *     http://www.apache.org/licenses/LICENSE-2.0
            for (int i = 0; i < 10; i++) {
import io.grpc.NameResolverRegistry;
        try {
            .defaultLoadBalancingPolicy("round_robin")
            channel.shutdownNow().awaitTermination(5, TimeUnit.SECONDS);
    }
package io.grpc.examples.dualstack;
 *
        try {
            DualStackClient client = new DualStackClient(channel);
            .usePlaintext()
            logger.log(Level.WARNING, "RPC failed: {0}", e.getStatus());
        }
 *

import io.grpc.Channel;
          Dial to "example:///resolver.example.grpc.io", use {@link ExampleNameResolver} to create connection
 * First it sends 5 requests using the default nameresolver and load balancer.
 * Unless required by applicable law or agreed to in writing, software
 * you may not use this file except in compliance with the License.
    public void greet(String name) {
        }

    public DualStackClient(Channel channel) {
        HelloRequest request = HelloRequest.newBuilder().setName(name).build();
    public static void main(String[] args) throws Exception {
        ManagedChannel channel = ManagedChannelBuilder.forTarget("localhost:50051")

    public static final String channelTarget = "example:///lb.example.grpc.io";

    private final GreeterGrpc.GreeterBlockingStub blockingStub;
 * A client that requests greetings from the {@link DualStackServer}.
import java.util.concurrent.TimeUnit;
                .build();
            .build();
    private static final Logger logger = Logger.getLogger(DualStackClient.class.getName());
    }
          "resolver.example.grpc.io" is converted to {@link java.net.URI.path}
