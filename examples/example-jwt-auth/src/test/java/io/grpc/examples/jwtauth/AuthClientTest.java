import io.grpc.examples.helloworld.HelloReply;
    ManagedChannel channel = InProcessChannelBuilder.forName(serverName).directExecutor().build();
                    .setMessage("AuthClientTest user=" + request.getName()).build();
                  HelloRequest request, StreamObserver<HelloReply> responseObserver) {

  @Test

import io.grpc.ManagedChannel;
            new GreeterGrpc.GreeterImplBase() {
              }
import io.grpc.examples.helloworld.GreeterGrpc;
    String retVal = client.greet("John");

        metadataCaptor.capture(),
    ArgumentCaptor<Metadata> metadataCaptor = ArgumentCaptor.forClass(Metadata.class);
 *
import io.grpc.inprocess.InProcessServerBuilder;
        ArgumentMatchers.<ServerCall<HelloRequest, HelloReply>>any(),
package io.grpc.examples.jwtauth;
                responseObserver.onCompleted();
        ArgumentMatchers.<ServerCallHandler<HelloRequest, HelloReply>>any());
import io.grpc.CallCredentials;

  public void setUp() throws IOException {

import org.junit.runners.JUnit4;
import io.grpc.inprocess.InProcessChannelBuilder;
                HelloReply reply = HelloReply.newBuilder()
import io.grpc.ServerCall;
    assertEquals("AuthClientTest user=John", retVal);
 * distributed under the License is distributed on an "AS IS" BASIS,
      new ServerInterceptor() {
  @Before

        }
 *
 *
import static org.mockito.Mockito.verify;
        @Override
   */
        .addService(ServerInterceptors.intercept(
import io.grpc.testing.GrpcCleanupRule;
import io.grpc.ServerCall.Listener;
/*
 *
    verify(mockServerInterceptor).interceptCall(
@RunWith(JUnit4.class)
import static org.junit.Assert.assertEquals;
  @Rule
              @Override
        public <ReqT, RespT> Listener<ReqT> interceptCall(
            },
import org.junit.runner.RunWith;
    CallCredentials credentials = new JwtCredential("test-client");
import static org.mockito.AdditionalAnswers.delegatesTo;
      }));

import io.grpc.ServerCallHandler;
import io.grpc.ServerInterceptors;
  public void greet() {
 * You may obtain a copy of the License at
  }
import static org.junit.Assert.assertTrue;
   * end of test.
  private AuthClient client;
/**
   * This rule manages automatic graceful shutdown for the registered servers and channels at the
            mockServerInterceptor))
 * limitations under the License.
 * Licensed under the Apache License, Version 2.0 (the "License");
            ServerCall<ReqT, RespT> call, Metadata headers, ServerCallHandler<ReqT, RespT> next) {
        .build().start());
    // Create a server, add service, start, and register for automatic graceful shutdown.

 *     http://www.apache.org/licenses/LICENSE-2.0
    String serverName = InProcessServerBuilder.generateName();
import org.mockito.ArgumentCaptor;
 * Unless required by applicable law or agreed to in writing, software
 */
import java.io.IOException;
    client = new AuthClient(credentials, channel);
import org.junit.Rule;
 * you may not use this file except in compliance with the License.
import io.grpc.examples.helloworld.HelloRequest;
    grpcCleanup.register(InProcessServerBuilder.forName(serverName).directExecutor()


    // Generate a unique in-process server name.
    assertNotNull(token);
 * See the License for the specific language governing permissions and
 *
import org.mockito.ArgumentMatchers;
  public final GrpcCleanupRule grpcCleanup = new GrpcCleanupRule();
public class AuthClientTest {
  }
 * Unit tests for {@link AuthClient} testing the default and non-default tokens
              public void sayHello(
import static org.mockito.Mockito.mock;
import static org.junit.Assert.assertNotNull;
                responseObserver.onNext(reply);
    assertTrue(token.startsWith("Bearer"));
import io.grpc.ServerInterceptor;
import org.junit.Test;
import io.grpc.Metadata;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Copyright 2019 The gRPC Authors
}

          return next.startCall(call, headers);
    String token = metadataCaptor.getValue().get(Constant.AUTHORIZATION_METADATA_KEY);

  /**


  private final ServerInterceptor mockServerInterceptor = mock(ServerInterceptor.class, delegatesTo(
import io.grpc.stub.StreamObserver;
import org.junit.Before;
 */
