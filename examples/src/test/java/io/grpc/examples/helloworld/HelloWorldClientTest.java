 * Unless required by applicable law or agreed to in writing, software
 *

import io.grpc.inprocess.InProcessChannelBuilder;
package io.grpc.examples.helloworld;
 * {@link io.grpc.examples.routeguide.RouteGuideServerTest}.
 * For demonstrating how to write gRPC unit test only.
import static org.junit.Assert.assertEquals;
        InProcessChannelBuilder.forName(serverName).directExecutor().build());
  }
          //   respObserver.onNext(HelloReply.getDefaultInstance());
  @Rule
import org.junit.Rule;
    grpcCleanup.register(InProcessServerBuilder

    client.greet("test name");
          // You might need to implement necessary behaviors for your test here, like this:
 *
 * See the License for the specific language governing permissions and
  @Before
import org.mockito.ArgumentMatchers;
 *


 *
  public void greet_messageDeliveredToServer() {
    // Create a client channel and register for automatic graceful shutdown.
   * changes from the server side.
  private HelloWorldClient client;

/*

    // Create a server, add service, start, and register for automatic graceful shutdown.
 * limitations under the License.
  @Test
import org.junit.Before;
public class HelloWorldClientTest {
   * This rule manages automatic graceful shutdown for the registered servers and channels at the
    // Generate a unique in-process server name.
      mock(GreeterGrpc.GreeterImplBase.class, delegatesTo(

import static org.mockito.Mockito.mock;


 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.testing.GrpcCleanupRule;
          }));
    client = new HelloWorldClient(channel);

   */
import org.junit.runner.RunWith;
 */
 * Not intended to provide a high code coverage or to test every major usecase.
 */
   * end of test.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
import io.grpc.stub.StreamObserver;
          //
import static org.mockito.AdditionalAnswers.delegatesTo;
    ManagedChannel channel = grpcCleanup.register(
 *     http://www.apache.org/licenses/LICENSE-2.0


        .forName(serverName).directExecutor().addService(serviceImpl).build().start());
          // By default the client will receive Status.UNIMPLEMENTED for all RPCs.
 * directExecutor() makes it easier to have deterministic tests.
    String serverName = InProcessServerBuilder.generateName();

  /**
    assertEquals("test name", requestCaptor.getValue().getName());
          // }
        .sayHello(requestCaptor.capture(), ArgumentMatchers.<StreamObserver<HelloReply>>any());
  public final GrpcCleanupRule grpcCleanup = new GrpcCleanupRule();
/**
}
 * You may obtain a copy of the License at
  public void setUp() throws Exception {
    // Create a HelloWorldClient using the in-process channel;
 * Unit tests for {@link HelloWorldClient}.
import org.mockito.ArgumentCaptor;
          // @Override
 * you may not use this file except in compliance with the License.
          //   respObserver.onCompleted();
    verify(serviceImpl)
  /**
@RunWith(JUnit4.class)
 * Licensed under the Apache License, Version 2.0 (the "License");
import org.junit.runners.JUnit4;
import static org.mockito.Mockito.verify;
import io.grpc.ManagedChannel;
          new GreeterGrpc.GreeterImplBase() {
 *
    ArgumentCaptor<HelloRequest> requestCaptor = ArgumentCaptor.forClass(HelloRequest.class);
   * To test the client, call from the client against the fake server, and verify behaviors or state
import org.junit.Test;
  private final GreeterGrpc.GreeterImplBase serviceImpl =
   */
import io.grpc.inprocess.InProcessServerBuilder;
          // public void sayHello(HelloRequest request, StreamObserver<HelloReply> respObserver) {
 * Copyright 2015 The gRPC Authors
 * <p>For more unit test examples see {@link io.grpc.examples.routeguide.RouteGuideClientTest} and
