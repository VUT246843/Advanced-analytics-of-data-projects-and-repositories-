    requestObserver2.onNext(request);
            .setValidHost(TEST_HOST)
import io.grpc.inprocess.InProcessChannelBuilder;
    StreamObserver<ServerReflectionRequest> requestObserver2 =
        new ArrayList<>();
    requestObserver.onNext(request);
    assertEquals(
    requestObserver3.onNext(request);
  }

  private static class FlowControlClientResponseObserver
                        DynamicReflectionTestDepthTwoProto.getDescriptor().toProto().toByteString())
    assertEquals(goldenResponse, extensionNumberResponseSet);
                    .build(),

    ServerReflectionRequest request =

            .setHost(TEST_HOST)
            .setFileDescriptorResponse(
        stub2.serverReflectionInfo(responseObserver);
            .fallbackHandlerRegistry(handlerRegistry)
        ServerReflectionResponse.newBuilder()
          .setValidHost(TEST_HOST)
    handlerRegistry.addService(anotherDynamicService);
                FileDescriptorResponse.newBuilder()
            .setHost(TEST_HOST)
    requestObserver.onCompleted();
 * you may not use this file except in compliance with the License.

    assertEquals(goldenResponse, responseObserver.firstValue().get());
import org.junit.Before;
  }
    requestObserver.onCompleted();
                    .build())
        stub.serverReflectionInfo(responseObserver);

import io.grpc.stub.ClientResponseObserver;
      onCompleteCalled = true;
            ReflectionTestDepthThreeProto.getDescriptor().toProto().toByteString());
    StreamRecorder<ServerReflectionResponse> responseObserver = StreamRecorder.create();
            .build();
                ServiceResponse.newBuilder()
  }
import static org.junit.Assert.assertEquals;
        ServerReflectionResponse.MessageResponseCase.ERROR_RESPONSE,
        .directExecutor()
                    .build(),
    assertEquals(goldenResponse, new HashSet<>(response));
                    .build())
                    .setExtensionNumber(200)
import com.google.protobuf.ByteString;
            .setFileContainingSymbol("grpc.reflection.testing.NestedTypeOuter.Middle.Inner")

                    .addFileDescriptorProto(
    List<ServiceResponse> response =
            .setFileDescriptorResponse(
    assertEquals(new HashSet<>(goldenResponse), new HashSet<>(response));
    ServerReflectionResponse goldenResponse =
                    .build(),
        new HashSet<>(
          .build();
        stub.serverReflectionInfo(responseObserver3);
        stub.serverReflectionInfo(responseObserver);
    }
            .setFileContainingExtension(
                    .addFileDescriptorProto(
    assertEquals(0, clientResponseObserver.getResponses().size());
            .setFileDescriptorResponse(
        stub.serverReflectionInfo(responseObserver2);
            .setFileContainingSymbol("grpc.reflection.testing.DynamicRequest")
import io.grpc.ManagedChannel;
    List<ByteString> goldenResponse =
  }
    requestObserver2.onCompleted();
                    .addExtensionNumber(200)
            .start();
            .setOriginalRequest(request)

        ServerReflectionRequest.newBuilder()
            .setOriginalRequest(request)
        new FlowControlClientResponseObserver();
            Arrays.asList(
    requestObserver3.onNext(request);
            ReflectionTestDepthTwoProto.getDescriptor().toProto().toByteString(),

    String type = "grpc.reflection.testing.TypeWithExtensions";


            .setOriginalRequest(request)
    StreamRecorder<ServerReflectionResponse> responseObserver = StreamRecorder.create();
    FlowControlClientResponseObserver clientResponseObserver =
    public void beforeStart(final ClientCallStreamObserver<ServerReflectionRequest> requestStream) {
    requestObserver2.onNext(request);
    requestObserver3.onCompleted();
        stub.serverReflectionInfo(responseObserver);
    StreamRecorder<ServerReflectionResponse> responseObserver2 = StreamRecorder.create();
    ServerReflectionRequest request =
                  .addFileDescriptorProto(
                ServiceResponse.newBuilder()
import static org.junit.Assert.assertFalse;
    requestObserver.onNext(flowControlRequest);
@RunWith(JUnit4.class)
        stub.serverReflectionInfo(responseObserver);
            stub.serverReflectionInfo(clientResponseObserver);
    StreamRecorder<ServerReflectionResponse> responseObserver = StreamRecorder.create();
        responseObserver.firstValue().get().getMessageResponseCase());
    private final List<ServerReflectionResponse> responses =
    }

        new HashSet<>(response));
    requestObserver.onNext(flowControlRequest);
                    .setName("grpc.reflection.testing.AnotherDynamicService")

        .addService(new AnotherReflectableServiceGrpc.AnotherReflectableServiceImplBase() {})
    FlowControlClientResponseObserver clientResponseObserver =
import java.util.Set;

    StreamRecorder<ServerReflectionResponse> responseObserver = StreamRecorder.create();
  }
    List<ByteString> response =


      requestStream.disableAutoRequestWithInitial(0);
                .setName("grpc.reflection.testing.AnotherReflectableService")
            .build();
    handlerRegistry.addService(dynamicService);
    ManagedChannel channel =
            .setValidHost(TEST_HOST)
                FileDescriptorResponse.newBuilder()
    StreamObserver<ServerReflectionRequest> requestObserver =
                    .setContainingType("grpc.reflection.testing.TypeWithExtensions")
import org.junit.Rule;
    assertEquals(1, clientResponseObserver.getResponses().size());
    public void onNext(ServerReflectionResponse value) {
            .setValidHost(TEST_HOST)
            ReflectionTestDepthTwoProto.getDescriptor().toProto().toByteString(),

            .setOriginalRequest(request)
        ServerReflectionRequest.newBuilder()
    requestObserver.onCompleted();
package io.grpc.protobuf.services;
  public void allExtensionNumbersOfTypeForMutableServices() throws Exception {
    requestObserver.onCompleted();
                    .build())
        stub.serverReflectionInfo(responseObserver);
                    .build())
  private ServerReflectionGrpc.ServerReflectionStub stub;
    requestObserver.onNext(request);
        new HashSet<>(
            .build();
        ServerReflectionRequest.newBuilder()
  @Test
    ServerReflectionRequest request =
    requestObserver.onCompleted();
            .setHost(TEST_HOST)
                    .build())
        ServerReflectionRequest.newBuilder()
    handlerRegistry.removeService(dynamicService);
                ExtensionNumberResponse.newBuilder()
            .build();
  public GrpcCleanupRule grpcCleanupRule = new GrpcCleanupRule();
    ServerReflectionRequest request =
            .build();
    stub = ServerReflectionGrpc.newStub(channel);
import org.junit.Test;
    ServerReflectionRequest request =
  public void flowControlOnCompleteWithPendingRequest() throws Exception {
import io.grpc.internal.testing.StreamRecorder;
import java.io.IOException;
import io.grpc.reflection.v1.ServerReflectionResponse;
import io.grpc.reflection.v1.ServerReflectionRequest;
                    .build()));
    assertEquals(goldenResponse.size(), response.size());
            .setValidHost(TEST_HOST)
        ServerReflectionRequest.newBuilder()
            .getFileDescriptorProtoList();
                    .build(),
                    .addFileDescriptorProto(
  @Test
        ServerReflectionResponse.MessageResponseCase.ERROR_RESPONSE,
import io.grpc.ServerServiceDefinition;

        responseObserver.firstValue().get().getListServicesResponse().getServiceList();
            Arrays.asList(
        ServerReflectionResponse.MessageResponseCase.ERROR_RESPONSE,
                    .setContainingType("grpc.reflection.testing.ThirdLevelType")
        stub.serverReflectionInfo(responseObserver3);
            .build()
    assertEquals(1, clientResponseObserver.getResponses().size());
        (ClientCallStreamObserver<ServerReflectionRequest>)
    requestObserver.onNext(request);
    requestObserver2.onCompleted();
    requestObserver.onNext(request);

                    .addFileDescriptorProto(
  @Test
                  .build())

import io.grpc.reflection.v1.ExtensionNumberResponse;
            .setHost(TEST_HOST)
    StreamRecorder<ServerReflectionResponse> responseObserver = StreamRecorder.create();
        ServerReflectionResponse.newBuilder()
            .build();
    assertEquals(
                    .setContainingType("grpc.reflection.testing.ThirdLevelType")

            .setFileByFilename("io/grpc/reflection/testing/reflection_test_depth_three.proto")
    handlerRegistry.removeService(dynamicService);
  @Rule
  }
    ServerReflectionRequest request =
import java.util.HashSet;
  public void flowControl() throws Exception {
        InProcessChannelBuilder.forName("proto-reflection-test-2").directExecutor().build());
            ReflectionTestProto.getDescriptor().toProto().toByteString(),
                ServiceResponse.newBuilder()
    public List<ServerReflectionResponse> getResponses() {

    assertEquals(
 * limitations under the License.
            .setHost(TEST_HOST)
  }
                        ReflectionTestDepthThreeProto.getDescriptor().toProto().toByteString())
    List<ByteString> goldenResponse =
    StreamRecorder<ServerReflectionResponse> responseObserver2 = StreamRecorder.create();

    assertEquals(
                    .build())));
  @Test

            ReflectionTestProto.getDescriptor().toProto().toByteString(),
    assertEquals(1, clientResponseObserver.getResponses().size());
    grpcCleanupRule.register(anotherServer);
        stub.serverReflectionInfo(responseObserver);
        Arrays.asList(
        stub.serverReflectionInfo(responseObserver2);
    requestObserver.onNext(request);
                      ReflectionTestDepthThreeProto.getDescriptor().toProto().toByteString())

    ServerReflectionResponse goldenResponse =
  @Test
    requestObserver2.onCompleted();
                        ReflectionTestDepthThreeProto.getDescriptor().toProto().toByteString())
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    StreamRecorder<ServerReflectionResponse> responseObserver3 = StreamRecorder.create();
  public void fileContainingSymbol() throws Exception {
    grpcCleanupRule.register(server);
    @Override
import io.grpc.testing.GrpcCleanupRule;


    requestObserver.request(1);
        stub.serverReflectionInfo(responseObserver3);
            InProcessChannelBuilder.forName("proto-reflection-test").directExecutor().build());
                    .addFileDescriptorProto(
            .get()
    requestObserver.onNext(request);
    requestObserver3.onCompleted();
    assertEquals(new HashSet<>(goldenResponse), new HashSet<>(response));
    Server anotherServer = InProcessServerBuilder.forName("proto-reflection-test-2")
      implements ClientResponseObserver<ServerReflectionRequest, ServerReflectionResponse> {
    assertServiceResponseEquals(originalServices);
                    .setName("grpc.reflection.testing.ReflectableService")
                    .build())));
    ServerReflectionResponse goldenResponse =

    assertEquals(goldenResponse, responseObserver2.firstValue().get());
          .build();
    assertEquals(
    requestObserver.onNext(request);
    assertEquals(flowControlGoldenResponse, clientResponseObserver.getResponses().get(0));
import io.grpc.reflection.testing.DynamicReflectionTestDepthTwoProto;
    assertEquals(
                ServiceResponse.newBuilder()
    requestObserver.onNext(flowControlRequest);
            .setHost(TEST_HOST)
    StreamRecorder<ServerReflectionResponse> responseObserver2 = StreamRecorder.create();
                ServiceResponse.newBuilder()
        InProcessServerBuilder.forName("proto-reflection-test")
            .setFileContainingSymbol("grpc.reflection.testing.ReflectableService.Method")
  }
            .build();
        new FlowControlClientResponseObserver();
                    .build())
 */
            .setFileDescriptorResponse(
                        ReflectionTestDepthThreeProto.getDescriptor().toProto().toByteString())

      fail("onError called");
            .get()
    ServerReflectionRequest request =
            .setValidHost(TEST_HOST)
    StreamObserver<ServerReflectionRequest> requestObserver =
        stub.serverReflectionInfo(responseObserver2);
                .get()
    handlerRegistry.addService(dynamicService);
    assertEquals(goldenResponse.size(), response.size());
            .build();
 * You may obtain a copy of the License at
        new HashSet<>(

    StreamRecorder<ServerReflectionResponse> responseObserver = StreamRecorder.create();
            .build();
    StreamRecorder<ServerReflectionResponse> responseObserver3 = StreamRecorder.create();
            .build();
                .getExtensionNumberList());
        ServerReflectionRequest.newBuilder()
 *     http://www.apache.org/licenses/LICENSE-2.0
        responseObserver.firstValue().get().getMessageResponseCase());
      responses.add(value);
/** Tests for {@link ProtoReflectionServiceV1}. */
    assertEquals(new HashSet<>(
    ServerReflectionRequest request =
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Test

        stub.serverReflectionInfo(responseObserver);
  @Test
        stub.serverReflectionInfo(responseObserver);

    assertEquals(2, clientResponseObserver.getResponses().size());
    StreamObserver<ServerReflectionRequest> requestObserver =
import io.grpc.BindableService;
    assertEquals(goldenResponse, responseObserver2.firstValue().get());
  public void allExtensionNumbersOfType() throws Exception {
    ServerReflectionResponse goldenResponse =
  }
                        DynamicReflectionTestDepthTwoProto.getDescriptor().toProto().toByteString())
  @Test
        ServerReflectionRequest.newBuilder()
        responseObserver


                FileDescriptorResponse.newBuilder()
    StreamRecorder<ServerReflectionResponse> responseObserver = StreamRecorder.create();
        .start();
    StreamObserver<ServerReflectionRequest> requestObserver3 =
                .setName("grpc.reflection.v1.ServerReflection")
        ServerReflectionRequest.newBuilder()
    StreamRecorder<ServerReflectionResponse> responseObserver = StreamRecorder.create();

 * Copyright 2016 The gRPC Authors
            .build();
import io.grpc.reflection.testing.ReflectionTestDepthTwoProto;
                    .setName("grpc.reflection.testing.ReflectableService")
            ReflectionTestDepthTwoAlternateProto.getDescriptor().toProto().toByteString(),
                FileDescriptorResponse.newBuilder()
    assertEquals(flowControlGoldenResponse, clientResponseObserver.getResponses().get(0));
    }
    requestObserver.onCompleted();
  public void listServices() throws Exception {
        ServerReflectionRequest.newBuilder()
        grpcCleanupRule.register(
  }
      ServerReflectionResponse.newBuilder()
        .addService(reflectionService)
    public boolean onCompleteCalled() {
    requestObserver.request(1);
  public void fileByFilenameConsistentForMutableServices() throws Exception {
                FileDescriptorResponse.newBuilder()
                ServiceResponse.newBuilder()
    handlerRegistry.addService(dynamicService);

            .build();
    StreamObserver<ServerReflectionRequest> requestObserver =
            .setFileContainingExtension(
    StreamObserver<ServerReflectionRequest> requestObserver2 =
    StreamObserver<ServerReflectionRequest> requestObserver2 =
    StreamRecorder<ServerReflectionResponse> responseObserver = StreamRecorder.create();
import java.util.Arrays;
      new DynamicServiceGrpc.DynamicServiceImplBase() {}.bindService();
    ManagedChannel anotherChannel = grpcCleanupRule.register(
/*
                ServiceResponse.newBuilder()
  private final ServerReflectionRequest flowControlRequest =
                ServiceResponse.newBuilder()
        responseObserver3.firstValue().get().getMessageResponseCase());
import static org.junit.Assert.assertTrue;
    private boolean onCompleteCalled = false;
  }
                .firstValue()
        ServerReflectionRequest.newBuilder()
                        DynamicReflectionTestDepthTwoProto.getDescriptor().toProto().toByteString())
    handlerRegistry.removeService(dynamicService);
  }
                ExtensionRequest.newBuilder()
                    .setName("grpc.reflection.testing.AnotherDynamicService")
        responseObserver.firstValue().get().getListServicesResponse().getServiceList();
import org.junit.runner.RunWith;
                    .build())
                .build())),
  public void fileByFilename() throws Exception {

    ServerReflectionRequest request =
                    .setName("grpc.reflection.testing.ReflectableService")
                ServiceResponse.newBuilder()
 * See the License for the specific language governing permissions and
  @Test
    StreamObserver<ServerReflectionRequest> requestObserver2 =
    handlerRegistry.removeService(dynamicService);
        responseObserver3.firstValue().get().getMessageResponseCase());
    requestObserver3.onNext(request);

            .setFileDescriptorResponse(
                    .build(),
                    .setName("grpc.reflection.v1.ServerReflection")
    StreamRecorder<ServerReflectionResponse> responseObserver = StreamRecorder.create();
        ServerReflectionResponse.MessageResponseCase.ERROR_RESPONSE,
  }
        stub.serverReflectionInfo(responseObserver);
    handlerRegistry.addService(dynamicService);

            ServiceResponse.newBuilder()

  private ServerServiceDefinition anotherDynamicService =
  public void fileContainingSymbolForMutableServices() throws Exception {
  @Test
    ServerReflectionResponse goldenResponse =
          .setHost(TEST_HOST)
        ServerReflectionResponse.MessageResponseCase.ERROR_RESPONSE,

            .setAllExtensionNumbersOfType(type)
  }
  @Test
            .build();
  @Before
    StreamObserver<ServerReflectionRequest> requestObserver =
import io.grpc.inprocess.InProcessServerBuilder;
  @Test
public class ProtoReflectionServiceV1Test {
  private ServerServiceDefinition dynamicService =
        responseObserver3.firstValue().get().getMessageResponseCase());
import io.grpc.reflection.v1.ServerReflectionGrpc;
    public void onError(Throwable t) {
    }

        stub.serverReflectionInfo(responseObserver);
    StreamObserver<ServerReflectionRequest> requestObserver3 =
            .setAllExtensionNumbersOfType("grpc.reflection.testing.ThirdLevelType")
  public void fileContainingExtension() throws Exception {

        responseObserver3.firstValue().get().getMessageResponseCase());
                    .setName("grpc.reflection.testing.DynamicService")
    handlerRegistry.removeService(anotherDynamicService);
            Arrays.asList(
    }
    assertEquals(flowControlGoldenResponse, clientResponseObserver.getResponses().get(1));
        stub.serverReflectionInfo(responseObserver);
    StreamRecorder<ServerReflectionResponse> responseObserver3 = StreamRecorder.create();

    handlerRegistry.addService(dynamicService);
    ServerReflectionResponse goldenResponse =
    StreamObserver<ServerReflectionRequest> requestObserver =
 *
 *

    ServerReflectionRequest request =
            stub.serverReflectionInfo(clientResponseObserver);

 * Unless required by applicable law or agreed to in writing, software

import org.junit.runners.JUnit4;
    ServerReflectionRequest request =
                    .setName("grpc.reflection.testing.ReflectableService")
import io.grpc.reflection.v1.FileDescriptorResponse;
  public void sharedServiceBetweenServers()
  @Test
        .build()
    requestObserver.onNext(request);
    @Override
                ServiceResponse.newBuilder()
  private void assertServiceResponseEquals(Set<ServiceResponse> goldenResponse) throws Exception {
    assertEquals(goldenResponse, responseObserver.firstValue().get());
    ClientCallStreamObserver<ServerReflectionRequest> requestObserver =
    ClientCallStreamObserver<ServerReflectionRequest> requestObserver =
    assertServiceResponseEquals(
    // Verify we don't receive an additional response until we request it.
import io.grpc.stub.ClientCallStreamObserver;
                ExtensionRequest.newBuilder()
import io.grpc.reflection.testing.AnotherDynamicServiceGrpc;
    StreamRecorder<ServerReflectionResponse> responseObserver = StreamRecorder.create();
        responseObserver.firstValue().get().getMessageResponseCase());
    ServerReflectionResponse goldenResponse =
    requestObserver.onCompleted();

  public void setUp() throws Exception {
    assertServiceResponseEquals(originalServices);
            .getFileDescriptorProtoList();

    ServerReflectionRequest request =
                    .build())
        new HashSet<>(
            .setFileContainingExtension(
    @Override


                ExtensionRequest.newBuilder()
    StreamRecorder<ServerReflectionResponse> responseObserver = StreamRecorder.create();
    reflectionService = ProtoReflectionServiceV1.newInstance();
    public void onCompleted() {
    assertEquals(goldenResponse, responseObserver2.firstValue().get());
    requestObserver.onNext(request);
            .setHost(TEST_HOST)
    StreamObserver<ServerReflectionRequest> requestObserver =
    @Override
                    .setName("grpc.reflection.testing.DynamicService")
    StreamRecorder<ServerReflectionResponse> responseObserver3 = StreamRecorder.create();
import java.util.List;
    assertFalse(clientResponseObserver.onCompleteCalled());
            .directExecutor()
    StreamObserver<ServerReflectionRequest> requestObserver =
  private MutableHandlerRegistry handlerRegistry = new MutableHandlerRegistry();
      return responses;
            .build();
import io.grpc.reflection.testing.ReflectionTestDepthThreeProto;
            .setOriginalRequest(request)
  public void fileContainingNestedExtension() throws Exception {
  }
import io.grpc.reflection.testing.AnotherReflectableServiceGrpc;
    requestObserver.onNext(request);
import io.grpc.reflection.v1.ExtensionRequest;
            .setValidHost(TEST_HOST)
    StreamObserver<ServerReflectionRequest> requestObserver3 =
        ServerReflectionResponse.newBuilder()
  public void fileContainingNestedSymbol() throws Exception {
    assertEquals(goldenResponse.size(), response.size());
    assertTrue(clientResponseObserver.onCompleteCalled());
            .build();
          .setFileByFilename("io/grpc/reflection/testing/reflection_test_depth_three.proto")
        ServerReflectionResponse.newBuilder()
        ServerReflectionResponse.MessageResponseCase.ERROR_RESPONSE,
 * distributed under the License is distributed on an "AS IS" BASIS,
  private final ServerReflectionResponse flowControlGoldenResponse =
        ServerReflectionResponse.newBuilder()
            .firstValue()

    assertEquals(
        responseObserver
                ServiceResponse.newBuilder()
            .setHost(TEST_HOST)
        ServerReflectionResponse.newBuilder()
    requestObserver.request(1);
        new HashSet<>(
      new AnotherDynamicServiceGrpc.AnotherDynamicServiceImplBase() {}.bindService();
        stub.serverReflectionInfo(responseObserver3);

import io.grpc.reflection.testing.ReflectionTestProto;
                    .addFileDescriptorProto(
    requestObserver.onCompleted();
                    .setExtensionNumber(101)
            .setAllExtensionNumbersResponse(
            .setOriginalRequest(request)
  @Test
                    .build(),
                    .setName("grpc.reflection.v1.ServerReflection")
    requestObserver.onCompleted();
    requestObserver.onCompleted();
    requestObserver2.onCompleted();
    requestObserver.onCompleted();
    requestObserver2.onNext(request);
    requestObserver3.onNext(request);
                .getAllExtensionNumbersResponse()
        Arrays.asList(
import io.grpc.reflection.testing.ReflectionTestDepthTwoAlternateProto;
                        ReflectionTestDepthTwoProto.getDescriptor().toProto().toByteString())
          .setOriginalRequest(flowControlRequest)

        ServerReflectionResponse.MessageResponseCase.ERROR_RESPONSE,
                    .setName("grpc.reflection.v1.ServerReflection")
            .setOriginalRequest(request)
                    .build())

            .setFileByFilename("io/grpc/reflection/testing/dynamic_reflection_test_depth_two.proto")
    assertEquals(
    requestObserver.onNext(request);
                    .addFileDescriptorProto(
    Set<ServiceResponse> originalServices =

                    .setBaseTypeName(type)
        responseObserver.firstValue().get().getMessageResponseCase());
            .setValidHost(TEST_HOST)

        ServerReflectionResponse.newBuilder()
    handlerRegistry.removeService(dynamicService);
    requestObserver3.onCompleted();
    StreamObserver<ServerReflectionRequest> requestObserver3 =
                .build(),
    StreamObserver<ServerReflectionRequest> requestObserver =
    Set<Integer> extensionNumberResponseSet =
        ServerReflectionRequest.newBuilder().setHost(TEST_HOST).setListServices("services").build();

            .firstValue()
import java.util.concurrent.ExecutionException;
    assertEquals(goldenResponse, responseObserver2.firstValue().get());
            .setHost(TEST_HOST)
    StreamObserver<ServerReflectionRequest> requestObserver =

            Arrays.asList(
                    .build())
    Set<Integer> goldenResponse = new HashSet<>(Arrays.asList(100, 101));
    assertEquals(goldenResponse, responseObserver.firstValue().get());
    Server server =
 *
import io.grpc.stub.StreamObserver;
  }
                    .build(),
          .setFileDescriptorResponse(
      throws IOException, ExecutionException, InterruptedException {
    requestObserver.onCompleted();
}
            .getFileDescriptorResponse()
            .setHost(TEST_HOST)
    requestObserver2.onNext(request);
      ServerReflectionRequest.newBuilder()
import io.grpc.reflection.v1.ServiceResponse;
  }
        Arrays.asList(
    List<ByteString> response =
            .setFileDescriptorResponse(
    List<ServiceResponse> response =
import io.grpc.Server;
    StreamRecorder<ServerReflectionResponse> responseObserver2 = StreamRecorder.create();
    }


                    .setExtensionNumber(100)
    assertEquals(0, clientResponseObserver.getResponses().size());
import io.grpc.reflection.testing.ReflectableServiceGrpc;
import io.grpc.util.MutableHandlerRegistry;
            .addService(reflectionService)
        ServerReflectionRequest.newBuilder().setHost(TEST_HOST).setListServices("services").build();
  private static final String TEST_HOST = "localhost";
                    .build(),

            ServiceResponse.newBuilder()
        (ClientCallStreamObserver<ServerReflectionRequest>)
            ReflectionTestDepthTwoAlternateProto.getDescriptor().toProto().toByteString(),
import java.util.ArrayList;
  public void fileContainingExtensionForMutableServices() throws Exception {
                ServiceResponse.newBuilder()
import io.grpc.reflection.testing.DynamicServiceGrpc;
            .getFileDescriptorResponse()
    ServerReflectionGrpc.ServerReflectionStub stub2 = ServerReflectionGrpc.newStub(anotherChannel);
                FileDescriptorResponse.newBuilder()
    assertServiceResponseEquals(
            responseObserver
    requestObserver3.onCompleted();
    assertTrue(clientResponseObserver.onCompleteCalled());
      return onCompleteCalled;
                    .setName("grpc.reflection.v1.ServerReflection")
    // Verify we don't receive a response until we request it.
import static org.junit.Assert.fail;
    requestObserver.onNext(request);
            .build();
            .build();
  private BindableService reflectionService;
    StreamObserver<ServerReflectionRequest> requestObserver =
    requestObserver.onCompleted();
            ReflectionTestDepthThreeProto.getDescriptor().toProto().toByteString());
    StreamObserver<ServerReflectionRequest> requestObserver =

    assertServiceResponseEquals(


                    .build())));
        stub.serverReflectionInfo(responseObserver2);
    requestObserver.onCompleted();
              FileDescriptorResponse.newBuilder()
        ServerReflectionResponse.MessageResponseCase.ERROR_RESPONSE,
            .addService(new ReflectableServiceGrpc.ReflectableServiceImplBase() {})
