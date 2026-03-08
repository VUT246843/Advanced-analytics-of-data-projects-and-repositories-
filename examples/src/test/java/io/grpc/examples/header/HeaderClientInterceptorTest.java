import io.grpc.ServerCall;

import org.junit.Test;
        ClientInterceptors.intercept(channel, new HeaderClientInterceptor()));
import org.mockito.ArgumentMatchers;
import org.junit.Rule;
  @Rule

import io.grpc.examples.helloworld.GreeterGrpc.GreeterImplBase;
    String serverName = InProcessServerBuilder.generateName();
    verify(mockServerInterceptor).interceptCall(
/**
import io.grpc.testing.GrpcCleanupRule;
    // Create a client channel and register for automatic graceful shutdown.
import org.mockito.ArgumentCaptor;
import io.grpc.inprocess.InProcessChannelBuilder;
        .build().start());
import org.junit.runner.RunWith;
      blockingStub.sayHello(HelloRequest.getDefaultInstance());
        .addService(ServerInterceptors.intercept(new GreeterImplBase() {}, mockServerInterceptor))
    // Create a server, add service, start, and register for automatic graceful shutdown.
  @Test
    }
 * {@link io.grpc.examples.helloworld.HelloWorldServerTest}.
      fail();
 * limitations under the License.
        metadataCaptor.capture(),

/*
import io.grpc.examples.helloworld.GreeterGrpc.GreeterBlockingStub;
import io.grpc.ClientInterceptors;
      new ServerInterceptor() {
 * <p>For basic unit test examples see {@link io.grpc.examples.helloworld.HelloWorldClientTest} and
import static org.mockito.Mockito.verify;
import io.grpc.examples.helloworld.HelloRequest;
 */
  public final GrpcCleanupRule grpcCleanup = new GrpcCleanupRule();
  }
        ArgumentMatchers.<ServerCallHandler<HelloRequest, HelloReply>>any());
 *     http://www.apache.org/licenses/LICENSE-2.0

import io.grpc.ServerInterceptor;

import io.grpc.Metadata;

 *
import io.grpc.inprocess.InProcessServerBuilder;
import io.grpc.examples.helloworld.GreeterGrpc;
   * This rule manages automatic graceful shutdown for the registered servers and channels at the
 * Unit tests for {@link HeaderClientInterceptor}.
        }
  /**
import org.junit.runners.JUnit4;
      // expected because the method is not implemented at server side
import static org.mockito.Mockito.mock;
import static org.junit.Assert.fail;
        @Override
 * For demonstrating how to write gRPC unit test only.
    GreeterBlockingStub blockingStub = GreeterGrpc.newBlockingStub(
        metadataCaptor.getValue().get(HeaderClientInterceptor.CUSTOM_HEADER_KEY));
    ArgumentCaptor<Metadata> metadataCaptor = ArgumentCaptor.forClass(Metadata.class);
 * distributed under the License is distributed on an "AS IS" BASIS,
@RunWith(JUnit4.class)
 * See the License for the specific language governing permissions and
        public <ReqT, RespT> Listener<ReqT> interceptCall(
            ServerCall<ReqT, RespT> call, Metadata headers, ServerCallHandler<ReqT, RespT> next) {
        ArgumentMatchers.<ServerCall<HelloRequest, HelloReply>>any(),
 * You may obtain a copy of the License at
    ManagedChannel channel = grpcCleanup.register(
 *
    // Generate a unique in-process server name.
 *
    } catch (StatusRuntimeException expected) {
import io.grpc.ServerCallHandler;
import io.grpc.ManagedChannel;
   */
import io.grpc.ServerCall.Listener;
package io.grpc.examples.header;
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
public class HeaderClientInterceptorTest {

import io.grpc.StatusRuntimeException;
import io.grpc.examples.helloworld.HelloReply;
        InProcessChannelBuilder.forName(serverName).directExecutor().build());
 * Copyright 2016 The gRPC Authors
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    try {
import static org.mockito.AdditionalAnswers.delegatesTo;

import io.grpc.ServerInterceptors;
  public void clientHeaderDeliveredToServer() throws Exception {
 * Not intended to provide a high code coverage or to test every major usecase.
import static org.junit.Assert.assertEquals;
          return next.startCall(call, headers);
        "customRequestValue",
 * Unless required by applicable law or agreed to in writing, software
      }));
    grpcCleanup.register(InProcessServerBuilder.forName(serverName).directExecutor()
}
  private final ServerInterceptor mockServerInterceptor = mock(ServerInterceptor.class, delegatesTo(
 * you may not use this file except in compliance with the License.
   * end of test.
    assertEquals(
 */
