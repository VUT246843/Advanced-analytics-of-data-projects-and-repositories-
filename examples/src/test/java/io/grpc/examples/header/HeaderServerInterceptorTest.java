          @Override
import io.grpc.Channel;
import static org.mockito.Mockito.verify;
    String serverName = InProcessServerBuilder.generateName();

          }
            spyListener = responseListener =
import org.mockito.ArgumentCaptor;
      }

 * {@link io.grpc.examples.helloworld.HelloWorldServerTest}.
import io.grpc.CallOptions;
        "customRespondValue",
@RunWith(JUnit4.class)
    }
    class SpyingClientInterceptor implements ClientInterceptor {
        metadataCaptor.getValue().get(HeaderServerInterceptor.CUSTOM_HEADER_KEY));
   */
package io.grpc.examples.header;
 *

        .build().start());
 */
 * You may obtain a copy of the License at
    // Create a client channel and register for automatic graceful shutdown.
import io.grpc.MethodDescriptor;
import io.grpc.ClientCall;
            super.start(responseListener, headers);
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Copyright 2016 The gRPC Authors
    assertNotNull(clientInterceptor.spyListener);
          public void start(Listener<RespT> responseListener, Metadata headers) {

/*

  @Before
   * This rule manages automatic graceful shutdown for the registered servers and channels at the
import org.junit.runners.JUnit4;
  @Rule
    assertEquals(
          public void sayHello(HelloRequest request, StreamObserver<HelloReply> responseObserver) {
import static org.mockito.Mockito.mock;
            responseObserver.onCompleted();
          }
 *
import io.grpc.ServerInterceptors;
 * <p>For basic unit test examples see {@link io.grpc.examples.helloworld.HelloWorldClientTest} and
        .addService(ServerInterceptors.intercept(greeterImplBase, new HeaderServerInterceptor()))
  }
import io.grpc.examples.helloworld.HelloRequest;
  private Channel channel;
            responseObserver.onNext(HelloReply.getDefaultInstance());
  public final GrpcCleanupRule grpcCleanup = new GrpcCleanupRule();
import io.grpc.examples.helloworld.HelloReply;
 *     http://www.apache.org/licenses/LICENSE-2.0
        };
}
import io.grpc.ForwardingClientCall.SimpleForwardingClientCall;
        .withInterceptors(clientInterceptor);
import io.grpc.Metadata;
  public void setUp() throws Exception {
 * Not intended to provide a high code coverage or to test every major usecase.

import io.grpc.inprocess.InProcessChannelBuilder;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
  /**
        return new SimpleForwardingClientCall<ReqT, RespT>(next.newCall(method, callOptions)) {
        new GreeterImplBase() {
import io.grpc.examples.helloworld.GreeterGrpc.GreeterBlockingStub;

        grpcCleanup.register(InProcessChannelBuilder.forName(serverName).directExecutor().build());
      @Override
 * Unit tests for {@link HeaderClientInterceptor}.
      ClientCall.Listener<?> spyListener;
import org.junit.Test;
import io.grpc.examples.helloworld.GreeterGrpc.GreeterImplBase;
    // Create a server, add service, start, and register for automatic graceful shutdown.
import org.junit.Before;
import org.junit.runner.RunWith;
      public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
 * limitations under the License.
 * Unless required by applicable law or agreed to in writing, software
 * Licensed under the Apache License, Version 2.0 (the "License");

import static org.junit.Assert.assertEquals;
 *
    // Generate a unique in-process server name.
    grpcCleanup.register(InProcessServerBuilder.forName(serverName).directExecutor()
                mock(ClientCall.Listener.class, delegatesTo(responseListener));
  @Test
          @Override
import io.grpc.ClientInterceptor;
    channel =
  public void serverHeaderDeliveredToClient() {
 * For demonstrating how to write gRPC unit test only.
    SpyingClientInterceptor clientInterceptor = new SpyingClientInterceptor();
import io.grpc.inprocess.InProcessServerBuilder;

import org.junit.Rule;
import static org.mockito.AdditionalAnswers.delegatesTo;
/**
    GreeterBlockingStub blockingStub = GreeterGrpc.newBlockingStub(channel)
   * end of test.
        };

 * you may not use this file except in compliance with the License.
import io.grpc.testing.GrpcCleanupRule;
 *
    blockingStub.sayHello(HelloRequest.getDefaultInstance());
public class HeaderServerInterceptorTest {
 */
 * See the License for the specific language governing permissions and
    GreeterImplBase greeterImplBase =
    verify(clientInterceptor.spyListener).onHeaders(metadataCaptor.capture());
    ArgumentCaptor<Metadata> metadataCaptor = ArgumentCaptor.forClass(Metadata.class);
import io.grpc.stub.StreamObserver;
          MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {

import static org.junit.Assert.assertNotNull;
import io.grpc.examples.helloworld.GreeterGrpc;
