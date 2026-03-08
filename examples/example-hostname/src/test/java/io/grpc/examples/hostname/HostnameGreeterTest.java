
import io.grpc.inprocess.InProcessChannelBuilder;
import io.grpc.examples.hostname.HostnameGreeter;
  @Test
import org.junit.runners.JUnit4;
import static org.junit.Assert.assertEquals;
 * Unit tests for {@link HostnameGreeter}.
  private GreeterGrpc.GreeterBlockingStub blockingStub =

  }
  @Rule
 * <p>This is very similar to HelloWorldServerTest, so see it for more descriptions.
  public final GrpcCleanupRule grpcCleanup = new GrpcCleanupRule();
  public void sayHello_dynamicHostname() throws Exception {
    grpcCleanup.register(
 * limitations under the License.
import org.junit.runner.RunWith;
 * Unless required by applicable law or agreed to in writing, software
  public void sayHello_fixedHostname() throws Exception {
  @Test
 * distributed under the License is distributed on an "AS IS" BASIS,
    assertTrue(reply.getMessage(), reply.getMessage().startsWith("Hello anonymous, from "));


import org.junit.Test;
  }
 * Copyright 2020 The gRPC Authors
 *
          .directExecutor().addService(new HostnameGreeter("me")).build().start());
        GreeterGrpc.newBlockingStub(grpcCleanup.register(
import org.junit.Rule;
 *
import io.grpc.testing.GrpcCleanupRule;
import static org.junit.Assert.assertTrue;
import io.grpc.examples.helloworld.GreeterGrpc;
            InProcessChannelBuilder.forName("hostname").directExecutor().build()));
import io.grpc.inprocess.InProcessServerBuilder;
import io.grpc.examples.helloworld.HelloRequest;
    assertEquals("Hello you, from me", reply.getMessage());
 * You may obtain a copy of the License at
    HelloReply reply =

    grpcCleanup.register(
 *     http://www.apache.org/licenses/LICENSE-2.0
package io.grpc.examples.hostname;

        blockingStub.sayHello(HelloRequest.newBuilder().setName("you").build());
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.examples.helloworld.HelloReply;


    HelloReply reply =
        blockingStub.sayHello(HelloRequest.newBuilder().setName("anonymous").build());
 * See the License for the specific language governing permissions and
public class HostnameGreeterTest {
        InProcessServerBuilder.forName("hostname")
}
 * you may not use this file except in compliance with the License.
/*
 *
    // Just verifying the service doesn't crash
@RunWith(JUnit4.class)
        InProcessServerBuilder.forName("hostname")
 */
 *
          .directExecutor().addService(new HostnameGreeter(null)).build().start());

/**
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 */
