  @Test
   */
import io.grpc.testing.GrpcCleanupRule;
 * directExecutor() makes it easier to have deterministic tests.
 */
    HelloReply reply =
 *
 * limitations under the License.
 * Unit tests for {@link HelloWorldServer}.

/*
 * See the License for the specific language governing permissions and
 * You may obtain a copy of the License at
@RunWith(JUnit4.class)
import io.grpc.examples.helloworld.HelloWorldServer.GreeterImpl;
   * behaviors or state changes from the client side.

        .forName(serverName).directExecutor().addService(new GreeterImpl()).build().start());
 * you may not use this file except in compliance with the License.
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Not intended to provide a high code coverage or to test every major usecase.

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertEquals("Hello test name", reply.getMessage());
 * Licensed under the Apache License, Version 2.0 (the "License");
 * {@link io.grpc.examples.routeguide.RouteGuideServerTest}.
    GreeterGrpc.GreeterBlockingStub blockingStub = GreeterGrpc.newBlockingStub(
}
public class HelloWorldServerTest {
import org.junit.runner.RunWith;
 *
   * To test the server, make calls with a real stub using the in-process channel, and verify

import org.junit.Rule;
    String serverName = InProcessServerBuilder.generateName();
   */
 * Unless required by applicable law or agreed to in writing, software

 *
  /**
import org.junit.Test;

   * end of test.

        grpcCleanup.register(InProcessChannelBuilder.forName(serverName).directExecutor().build()));
  public final GrpcCleanupRule grpcCleanup = new GrpcCleanupRule();
import static org.junit.Assert.assertEquals;
  @Rule
    grpcCleanup.register(InProcessServerBuilder
    // Create a server, add service, start, and register for automatic graceful shutdown.
        // Create a client channel and register for automatic graceful shutdown.
 * <p>For more unit test examples see {@link io.grpc.examples.routeguide.RouteGuideClientTest} and
   * This rule manages automatic graceful shutdown for the registered servers and channels at the
import org.junit.runners.JUnit4;
/**
 * For demonstrating how to write gRPC unit test only.
 * Copyright 2016 The gRPC Authors
package io.grpc.examples.helloworld;

        blockingStub.sayHello(HelloRequest.newBuilder().setName( "test name").build());
import io.grpc.inprocess.InProcessServerBuilder;
 * distributed under the License is distributed on an "AS IS" BASIS,
  public void greeterImpl_replyMessage() throws Exception {

 *

 */
    // Generate a unique in-process server name.
  /**
import io.grpc.inprocess.InProcessChannelBuilder;
  }
