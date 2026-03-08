import io.grpc.ServerCallHandler;

      List<ServerStreamTracer.Factory> streamTracerFactories) {
  @Rule
    MockServerTransportListener serverTransportListener
import io.grpc.internal.testing.TestStreamTracer;



 * you may not use this file except in compliance with the License.
public class InProcessTransportTest extends AbstractTransportTest {
import io.grpc.Server;
  protected ManagedClientTransport newClientTransport(InternalServer server) {
                return null;
          public ServerCall.Listener<Void> startCall(
            .forName("nocall-service")
                    .setFullMethodName("Waiter/serve")
    serverStream.flush();
        .start();
      Assert.assertEquals(TEST_MESSAGE_LENGTH, streamTracerReceiver.getInboundWireSize());
  @Test
import io.grpc.internal.MockServerTransportListener;
import io.grpc.internal.MockServerTransportListener.StreamCreation;
@RunWith(JUnit4.class)
            .addService(definition)
  private ManagedClientTransport newClientTransportWithAssumedMessageSize(InternalServer server) {
          @Override
            .forName("nocall-service")
            .addMethod(TestMethodDescriptors.voidMethod(), new ServerCallHandler<Void, Void>() {
  @Override
              @Override
        .build()
  private static final long TEST_MESSAGE_LENGTH = 100;
    }
      // When propagateCauseWithStatus is true, the cause should be sent forward
import io.grpc.stub.ClientCalls;
        .forName(TRANSPORT_NAME)
    serverStream.writeMessage(methodDescriptor.streamResponse("Hi from server"));
    } catch (StatusRuntimeException e) {
            .build()
  @Override
            })
    InputStream message =
    // Set up client stream
    ClientStreamListenerBase clientStreamListener = new ClientStreamListenerBase();
            .directExecutor()
    InProcessServerBuilder builder = InProcessServerBuilder
 *     http://www.apache.org/licenses/LICENSE-2.0
    StreamCreation serverStreamCreation
 * limitations under the License.

  protected static final String USER_AGENT = "a-testing-user-agent";
    server = null;
    message.close();
  @Ignore
import io.grpc.internal.ServerStream;
import io.grpc.ServerCall;
          }
    grpcCleanupRule.register(failingServer);
import org.junit.Ignore;
        new InProcessSocketAddress(TRANSPORT_NAME), GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE,
  protected InternalServer newServer(
      Assert.assertEquals(TEST_MESSAGE_LENGTH, streamTracerSender.getOutboundWireSize());
 * Copyright 2016 The gRPC Authors
    // test does not apply to in-process
    assertEquals("Hi from server", methodDescriptor.parseResponse(message));
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
                    .setResponseMarshaller(TestMethodDescriptors.voidMarshaller())
import org.junit.Rule;
    String failingServerName = "server_foo";
  private static final String TRANSPORT_NAME = "perfect-for-testing";
    ServerStreamListenerBase serverStreamListener = serverStreamCreation.listener;


        .maxInboundMetadataSize(GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE);
    }
      Assert.assertEquals(TEST_MESSAGE_LENGTH, streamTracerSender.getOutboundUncompressedSize());
    if (isEnabledSupportTracingMessageSizes()) {
    server = new InProcessServer(builder, Arrays.asList(serverStreamTracerFactory));
    assertAssumedMessageSize(serverStreamTracer1, clientStreamTracer1);
 * Unless required by applicable law or agreed to in writing, software
  public void causeShouldBePropagatedWithStatus() throws Exception {
import io.grpc.internal.ClientStream;
    Server failingServer = InProcessServerBuilder
    serverTransport = serverTransportListener.transport;
import java.io.InputStream;
    ManagedChannel channel = InProcessChannelBuilder
        testAuthority(server), USER_AGENT, eagAttrs(), false, -1);
            .build();
  }
        = serverTransportListener.takeStreamOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
      ClientCalls.blockingUnaryCall(channel, TestMethodDescriptors.voidMethod(),
  }
    // Verify server received the message and check its size


import java.util.concurrent.TimeUnit;
 *
      assertEquals(s.getCause(), e.getCause());
package io.grpc.inprocess;
      ClientCalls.futureUnaryCall(call, null).get(TIMEOUT_MS, TimeUnit.MILLISECONDS);
import org.junit.Test;
              ServerCall<Void, Void> call, Metadata headers) {
            .propagateCauseWithStatus(true)
  }
        = serverListener.takeListenerOrFail(TIMEOUT_MS, TimeUnit.MILLISECONDS);
  }
  @Override
        .forName(failingServerName)
    assertTrue(clientStream.isReady());
import io.grpc.Status.Code;
    // Send message from client to server
    Status status = Status.OK.withDescription("That was normal");
    Server failingServer = InProcessServerBuilder
import io.grpc.ServerStreamTracer;
        .maxInboundMetadataSize(GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE);
import io.grpc.ManagedChannel;
    clientStream.start(clientStreamListener);
/*
        serverStreamListener.messageQueue.poll(TIMEOUT_MS, TimeUnit.MILLISECONDS);
 * Licensed under the Apache License, Version 2.0 (the "License");
        .build();
    } catch (ExecutionException ex) {
    return new InProcessServer(builder, streamTracerFactories);
    ServerServiceDefinition definition = ServerServiceDefinition.builder(serviceFoo)
    grpcCleanupRule.register(channel);
        testAuthority(server), USER_AGENT, eagAttrs(), false, TEST_MESSAGE_LENGTH);
    message = clientStreamListener.messageQueue.poll(TIMEOUT_MS, TimeUnit.MILLISECONDS);
import org.junit.Assert;
      fail("exception should have been thrown");
                    .setRequestMarshaller(TestMethodDescriptors.voidMarshaller())
import io.grpc.internal.AbstractTransportTest;
    startTransport(client, mockClientTransportListener);
    assertTrue(serverStream.isReady());
/** Unit tests for {@link InProcessTransport}. */
    server = null;
  @Override
    ManagedChannel channel = InProcessChannelBuilder
import io.grpc.StatusRuntimeException;
    serverStream.request(1);

    clientStream.request(1);
}
          CallOptions.DEFAULT, null);
  }
    try {
    return new InProcessTransport(
import java.util.List;
import java.util.concurrent.ExecutionException;
      assertEquals(Code.UNIMPLEMENTED, s.getStatus().getCode());
import static org.junit.Assert.fail;
 *
  @Test
  @Test
    assertAssumedMessageSize(clientStreamTracer1, serverStreamTracer1);

    grpcCleanupRule.register(failingServer);
  public final GrpcCleanupRule grpcCleanupRule = new GrpcCleanupRule();
import io.grpc.internal.ServerStreamListenerBase;
import static org.junit.Assert.assertEquals;
    ServerStream serverStream = serverStreamCreation.stream;
      fail("Call should fail.");
    InProcessServerBuilder builder = InProcessServerBuilder
    ClientCall<Void,Void> call = channel.newCall(nonMatchMethod, CallOptions.DEFAULT);
  protected String testAuthority(InternalServer server) {
                    .build();
import io.grpc.internal.ManagedClientTransport;
  public void basicStreamInProcess() throws Exception {
import io.grpc.internal.InternalServer;
    ClientStream clientStream = client.newStream(
              }
import org.junit.runners.JUnit4;
import org.junit.runner.RunWith;
  }
  public void methodNotFound() throws Exception {
        .addMethod(TestMethodDescriptors.voidMethod(), new ServerCallHandler<Void, Void>() {
  }
        .build();
import io.grpc.MethodDescriptor;

        .addService(definition)
  }
            return new ServerCall.Listener<Void>() {};
    ServerServiceDefinition definition = ServerServiceDefinition.builder("service_foo")
 * See the License for the specific language governing permissions and
    clientStream.writeMessage(methodDescriptor.streamRequest("Hello from client"));
                    .setType(MethodDescriptor.MethodType.UNKNOWN)
    clientStream.flush();
 * You may obtain a copy of the License at
import io.grpc.internal.ClientStreamListenerBase;
    try {

 */
        })
    return AUTHORITY;
import io.grpc.ServerCall.Listener;
        methodDescriptor, new Metadata(), CallOptions.DEFAULT, tracers);
  public void socketStats() throws Exception {
import java.util.Arrays;

import io.grpc.testing.GrpcCleanupRule;
      Assert.assertEquals(TEST_MESSAGE_LENGTH, streamTracerReceiver.getInboundUncompressedSize());
import io.grpc.testing.TestMethodDescriptors;
    message.close();
  private static final int TIMEOUT_MS = 5000;
    server.start(serverListener);
    return newServer(streamTracerFactories);
    client = newClientTransportWithAssumedMessageSize(server);
import io.grpc.Metadata;
    }
    MethodDescriptor<Void, Void> nonMatchMethod =
  private static final String AUTHORITY = "a-testing-authority";
            .build();
import io.grpc.internal.GrpcUtil;

    clientStream.halfClose();
      StatusRuntimeException s = (StatusRuntimeException)ex.getCause();
import io.grpc.Status;
    assertEquals("Hello from client", methodDescriptor.parseRequest(message));
    serverStream.close(status, new Metadata());
        new InProcessSocketAddress(TRANSPORT_NAME), GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE,
            MethodDescriptor.<Void, Void>newBuilder()
import io.grpc.CallOptions;
  private void assertAssumedMessageSize(
      TestStreamTracer streamTracerSender, TestStreamTracer streamTracerReceiver) {
import static org.junit.Assert.assertTrue;
        .forName(failingServerName)
        .forName(TRANSPORT_NAME)
            .start();
      int port, List<ServerStreamTracer.Factory> streamTracerFactories) {
            call.close(s, new Metadata());
              public Listener<Void> startCall(ServerCall<Void, Void> call, Metadata headers) {
import io.grpc.ServerServiceDefinition;
 * distributed under the License is distributed on an "AS IS" BASIS,
    final Status s = Status.INTERNAL.withCause(new Throwable("failing server exception"));
  }
  @Override
    grpcCleanupRule.register(channel);
  protected InternalServer newServer(
    return new InProcessTransport(
    String serviceFoo = "service_foo";
        .propagateCauseWithStatus(true)
        .directExecutor()
  @Test

 *
import io.grpc.ClientCall;
