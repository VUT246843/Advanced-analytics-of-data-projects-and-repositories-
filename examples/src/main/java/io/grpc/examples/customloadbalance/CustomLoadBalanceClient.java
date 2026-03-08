 *

public class CustomLoadBalanceClient {
 */
    }
import io.grpc.examples.loadbalance.ExampleNameResolverProvider;

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      CustomLoadBalanceClient client = new CustomLoadBalanceClient(channel);
    Map<String, ?> serviceConfig = new Gson().fromJson(
 * Licensed under the Apache License, Version 2.0 (the "License");
    try {
 * example.
import io.grpc.InsecureChannelCredentials;
        .build();

  }
import io.grpc.examples.helloworld.HelloReply;
import java.util.logging.Level;
    logger.info("Change to custom shuffling_pick_first policy with a configured random seed");
        "    [ { \"grpc.examples.customloadbalance.ShufflingPickFirst\": { \"randomSeed\": 123 } } ]" +
      }
  public CustomLoadBalanceClient(Channel channel) {

      channel.shutdownNow().awaitTermination(5, TimeUnit.SECONDS);
package io.grpc.examples.customloadbalance;
      logger.log(Level.WARNING, "RPC failed: {0}", e.getStatus());
    }
 * Copyright 2023 The gRPC Authors
        Map.class);
      channel.shutdownNow().awaitTermination(5, TimeUnit.SECONDS);
    channel = ManagedChannelBuilder.forTarget(target)


    } finally {
        .usePlaintext()
import com.google.gson.Gson;
 * This client is intended for connecting with the {@code LoadBalanceServer} in the "loadbalance"
 *

    }
 * you may not use this file except in compliance with the License.
      }
    // The load balancer name in the config needs to match what getPolicyName() in the provider
  private static final Logger logger = Logger.getLogger(CustomLoadBalanceClient.class.getName());
}
    } finally {
import java.util.concurrent.TimeUnit;
  private final GreeterGrpc.GreeterBlockingStub blockingStub;
    try {

    } catch (StatusRuntimeException e) {
      CustomLoadBalanceClient client = new CustomLoadBalanceClient(channel);
import io.grpc.NameResolverRegistry;
import io.grpc.StatusRuntimeException;
        "}",
 * limitations under the License.
 *
      response = blockingStub.sayHello(request);
import io.grpc.Channel;
        client.greet("request" + i);

import io.grpc.examples.helloworld.HelloRequest;
import io.grpc.Grpc;
  }
    logger.info("Use default first_pick load balance policy");

 * You may obtain a copy of the License at
import io.grpc.ManagedChannelBuilder;
/*
    blockingStub = GreeterGrpc.newBlockingStub(channel);
      return;
        .build();
import io.grpc.examples.helloworld.GreeterGrpc;
    ManagedChannel channel = Grpc.newChannelBuilder(target, InsecureChannelCredentials.create())
    // parseLoadBalancingPolicyConfig() gets called.
    HelloReply response;
 * distributed under the License is distributed on an "AS IS" BASIS,
    LoadBalancerRegistry.getDefaultRegistry()
 * Unless required by applicable law or agreed to in writing, software
  }
import java.util.Map;
        client.greet("request" + i);
      for (int i = 0; i < 5; i++) {

import java.util.logging.Logger;
    NameResolverRegistry.getDefaultRegistry().register(new ExampleNameResolverProvider());
    HelloRequest request = HelloRequest.newBuilder().setName(name).build();
    String target = "example:///lb.example.grpc.io";
import io.grpc.ManagedChannel;
    // We need to register the provider of our custom load balancer implementation
/**
  public void greet(String name) {
        "{ \"loadBalancingConfig\": " +
    try {
  public static void main(String[] args) throws Exception {

 */
      for (int i = 0; i < 5; i++) {
        .defaultServiceConfig(serviceConfig)
import io.grpc.LoadBalancerRegistry;
        .register(new ShufflingPickFirstLoadBalancerProvider());

 * See the License for the specific language governing permissions and
    logger.info("Greeting: " + response.getMessage());
 *     http://www.apache.org/licenses/LICENSE-2.0
    // returns. The randomSeed field we are using also needs to be understood by the provider when

