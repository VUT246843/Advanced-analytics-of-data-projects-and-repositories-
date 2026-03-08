 * you may not use this file except in compliance with the License.
 * Licensed under the Apache License, Version 2.0 (the "License");
    assertNotNull(token);
 */
        metadataCaptor.capture(),
        }
 *

import io.grpc.ServerCall.Listener;
import static org.junit.Assert.assertEquals;
import static org.mockito.AdditionalAnswers.delegatesTo;
import org.mockito.ArgumentCaptor;
import org.junit.Test;
 * Copyright 2023 The gRPC Authors
import io.grpc.inprocess.InProcessServerBuilder;
package io.grpc.examples.oauth;
import io.grpc.examples.helloworld.HelloRequest;
import static org.mockito.Mockito.mock;
import io.grpc.testing.GrpcCleanupRule;
  }

                  HelloRequest request, StreamObserver<HelloReply> responseObserver) {
import static org.mockito.Mockito.verify;
      }));
            new GreeterGrpc.GreeterImplBase() {
 * limitations under the License.
 * See the License for the specific language governing permissions and
    // Create a server, add service, start, and register for automatic graceful shutdown.
import io.grpc.ServerCall;
import io.grpc.stub.StreamObserver;
@RunWith(JUnit4.class)
                responseObserver.onCompleted();
 *
import io.grpc.examples.helloworld.HelloReply;
/**
        @Override
  public void greet() {
  }
import java.io.IOException;
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.ServerInterceptor;
  public final GrpcCleanupRule grpcCleanup = new GrpcCleanupRule();
import io.grpc.CallCredentials;
import io.grpc.Metadata;
import org.mockito.ArgumentMatchers;
import static org.junit.Assert.assertNotNull;
    grpcCleanup.register(InProcessServerBuilder.forName(serverName).directExecutor()
  public void setUp() throws IOException {
        .build().start());
   * end of test.
            },
import io.grpc.auth.MoreCallCredentials;
    ManagedChannel channel = InProcessChannelBuilder.forName(serverName).directExecutor().build();
                HelloReply reply = HelloReply.newBuilder()
    String token = metadataCaptor.getValue().get(Constant.AUTHORIZATION_METADATA_KEY);
        public <ReqT, RespT> Listener<ReqT> interceptCall(
    ArgumentCaptor<Metadata> metadataCaptor = ArgumentCaptor.forClass(Metadata.class);
  @Rule
        .addService(ServerInterceptors.intercept(
              public void sayHello(
        ArgumentMatchers.<ServerCallHandler<HelloRequest, HelloReply>>any());
import org.junit.Before;

 *
    CallCredentials credentials = MoreCallCredentials.from(
 * Unit tests for {@link AuthClient} testing the default and non-default tokens

}
    String retVal = client.greet("John");

import org.junit.Rule;
   * This rule manages automatic graceful shutdown for the registered servers and channels at the
 * distributed under the License is distributed on an "AS IS" BASIS,
 * You may obtain a copy of the License at
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.ServerCallHandler;

  private AuthClient client;
                responseObserver.onNext(reply);

  /**
      new ServerInterceptor() {
import io.grpc.ManagedChannel;
import org.junit.runners.JUnit4;

    String serverName = InProcessServerBuilder.generateName();

import io.grpc.ServerInterceptors;
public class AuthClientTest {
            mockServerInterceptor))


    assertTrue(token.startsWith("Bearer"));
  private final ServerInterceptor mockServerInterceptor = mock(ServerInterceptor.class, delegatesTo(
    // Generate a unique in-process server name.
    client = new AuthClient(credentials, channel);
          return next.startCall(call, headers);
    assertEquals("AuthClientTest user=John", retVal);
 */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    verify(mockServerInterceptor).interceptCall(
/*
            ServerCall<ReqT, RespT> call, Metadata headers, ServerCallHandler<ReqT, RespT> next) {
  @Test
import io.grpc.examples.helloworld.GreeterGrpc;
 *

import io.grpc.inprocess.InProcessChannelBuilder;
                    .setMessage("AuthClientTest user=" + request.getName()).build();
        ArgumentMatchers.<ServerCall<HelloRequest, HelloReply>>any(),
import org.junit.runner.RunWith;

              @Override
              }

 *
  @Before
import static org.junit.Assert.assertTrue;
   */
        new ExampleOAuth2Credentials("test-client"));
