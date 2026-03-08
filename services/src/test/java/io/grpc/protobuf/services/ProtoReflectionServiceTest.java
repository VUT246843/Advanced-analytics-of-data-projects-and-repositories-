    requestObserver.onNext(flowControlRequest);
        Arrays.asList(
        stub.serverReflectionInfo(responseObserver2);
        responseObserver
      new DynamicServiceGrpc.DynamicServiceImplBase() {}.bindService();
    List<ServiceResponse> response =
    List<ByteString> goldenResponse =
    assertEquals(new HashSet<>(
    StreamObserver<ServerReflectionRequest> requestObserver =
        new ArrayList<>();
        ServerReflectionRequest.newBuilder()
    ServerReflectionResponse goldenResponse =
import io.grpc.reflection.testing.ReflectionTestDepthTwoAlternateProto;
    assertEquals(goldenResponse.size(), response.size());
            .setFileDescriptorResponse(
import org.junit.Before;
    ServerReflectionRequest request =
                    .addFileDescriptorProto(
import io.grpc.util.MutableHandlerRegistry;
                    .build(),
                ServiceResponse.newBuilder()
 *
    requestObserver2.onCompleted();
    handlerRegistry.removeService(dynamicService);
                ServiceResponse.newBuilder()
    StreamObserver<ServerReflectionRequest> requestObserver =
                    .build())
    requestObserver.request(1);
                    .build())));
                .getAllExtensionNumbersResponse()
                .getExtensionNumberList());

  }
            .addService(reflectionService)
  @Test
    assertEquals(goldenResponse, new HashSet<>(response));

            .build();
  }

    requestObserver3.onCompleted();
            .start();
    StreamObserver<ServerReflectionRequest> requestObserver =
            .setOriginalRequest(request)
    StreamRecorder<ServerReflectionResponse> responseObserver3 = StreamRecorder.create();
        responseObserver3.firstValue().get().getMessageResponseCase());
    handlerRegistry.removeService(dynamicService);
    public void beforeStart(final ClientCallStreamObserver<ServerReflectionRequest> requestStream) {
import java.util.List;
                  .addFileDescriptorProto(
            .setHost(TEST_HOST)
  public GrpcCleanupRule grpcCleanupRule = new GrpcCleanupRule();
                    .build(),
        stub.serverReflectionInfo(responseObserver3);

    private final List<ServerReflectionResponse> responses =
    requestObserver.onNext(request);
    StreamRecorder<ServerReflectionResponse> responseObserver = StreamRecorder.create();

  @Test
  @Test

import static org.junit.Assert.assertTrue;
import io.grpc.Server;
            responseObserver
import org.junit.Rule;
  @Test
  }
    }
    assertEquals(flowControlGoldenResponse, clientResponseObserver.getResponses().get(0));
        stub.serverReflectionInfo(responseObserver);
                    .setContainingType("grpc.reflection.testing.TypeWithExtensions")
 * limitations under the License.
    StreamRecorder<ServerReflectionResponse> responseObserver2 = StreamRecorder.create();
                        ReflectionTestDepthThreeProto.getDescriptor().toProto().toByteString())
    handlerRegistry.removeService(dynamicService);
    assertEquals(goldenResponse, extensionNumberResponseSet);
    handlerRegistry.addService(anotherDynamicService);
      ServerReflectionRequest.newBuilder()
                    .setExtensionNumber(200)
    requestObserver.onCompleted();
    stub = ServerReflectionGrpc.newStub(channel);
  private BindableService reflectionService = ProtoReflectionService.newInstance();
import java.io.IOException;
        stub.serverReflectionInfo(responseObserver);
    StreamRecorder<ServerReflectionResponse> responseObserver = StreamRecorder.create();
import java.util.Set;
  public void allExtensionNumbersOfTypeForMutableServices() throws Exception {
    assertEquals(goldenResponse, responseObserver.firstValue().get());
            .getFileDescriptorResponse()
            .get()
import io.grpc.reflection.testing.ReflectionTestDepthThreeProto;
    assertServiceResponseEquals(originalServices);
    ServerReflectionRequest request =
                    .setName("grpc.reflection.v1alpha.ServerReflection")
        responseObserver3.firstValue().get().getMessageResponseCase());
    grpcCleanupRule.register(server);
  }

    requestObserver.onCompleted();
    String type = "grpc.reflection.testing.TypeWithExtensions";
    assertEquals(goldenResponse, responseObserver2.firstValue().get());
    StreamObserver<ServerReflectionRequest> requestObserver2 =
            .setValidHost(TEST_HOST)
            .setHost(TEST_HOST)
    StreamObserver<ServerReflectionRequest> requestObserver =
  }
            .setHost(TEST_HOST)
import com.google.protobuf.ByteString;
            .setFileDescriptorResponse(
  public void flowControl() throws Exception {
            Arrays.asList(
        new HashSet<>(
    ServerReflectionRequest request =
  }
    ServerReflectionResponse goldenResponse =
                    .build(),
    ManagedChannel anotherChannel = grpcCleanupRule.register(
        InProcessChannelBuilder.forName("proto-reflection-test-2").directExecutor().build());
                FileDescriptorResponse.newBuilder()
    requestObserver2.onCompleted();
  public void fileContainingSymbolForMutableServices() throws Exception {
    ServerReflectionResponse goldenResponse =
            .setHost(TEST_HOST)
                    .addExtensionNumber(200)
            .setValidHost(TEST_HOST)
    assertEquals(new HashSet<>(goldenResponse), new HashSet<>(response));
    @Override
    assertServiceResponseEquals(
                        ReflectionTestDepthThreeProto.getDescriptor().toProto().toByteString())

        ServerReflectionResponse.MessageResponseCase.ERROR_RESPONSE,
import io.grpc.stub.ClientResponseObserver;
  private ServerServiceDefinition dynamicService =
      onCompleteCalled = true;
    grpcCleanupRule.register(anotherServer);
  private ServerServiceDefinition anotherDynamicService =
    requestObserver.onNext(request);

                    .setName("grpc.reflection.testing.DynamicService")
    requestObserver.onCompleted();
        ServerReflectionResponse.MessageResponseCase.ERROR_RESPONSE,
import io.grpc.reflection.testing.AnotherDynamicServiceGrpc;
 * Unless required by applicable law or agreed to in writing, software
  }



    StreamObserver<ServerReflectionRequest> requestObserver2 =
    @Override
    StreamRecorder<ServerReflectionResponse> responseObserver = StreamRecorder.create();
        (ClientCallStreamObserver<ServerReflectionRequest>)
    StreamRecorder<ServerReflectionResponse> responseObserver2 = StreamRecorder.create();
    assertEquals(flowControlGoldenResponse, clientResponseObserver.getResponses().get(1));
            .setFileDescriptorResponse(
                    .build(),
            .setFileContainingSymbol("grpc.reflection.testing.ReflectableService.Method")
import io.grpc.inprocess.InProcessServerBuilder;
      ServerReflectionResponse.newBuilder()

import io.grpc.BindableService;
            stub.serverReflectionInfo(clientResponseObserver);
    ServerReflectionResponse goldenResponse =

    assertEquals(1, clientResponseObserver.getResponses().size());
    @Override
            .setFileContainingSymbol("grpc.reflection.testing.NestedTypeOuter.Middle.Inner")
                        ReflectionTestDepthThreeProto.getDescriptor().toProto().toByteString())
        new HashSet<>(
    assertEquals(goldenResponse.size(), response.size());
    requestObserver.request(1);
        .start();
        responseObserver.firstValue().get().getMessageResponseCase());
        .addService(new AnotherReflectableServiceGrpc.AnotherReflectableServiceImplBase() {})
    ServerReflectionRequest request =
  public void listServices() throws Exception {
import io.grpc.reflection.testing.ReflectableServiceGrpc;
    ServerReflectionRequest request =
    requestObserver.onCompleted();
 * you may not use this file except in compliance with the License.
    requestObserver.onNext(request);
    }
    ManagedChannel channel =

            .setAllExtensionNumbersResponse(
    StreamObserver<ServerReflectionRequest> requestObserver =
    requestObserver3.onCompleted();
            .build();
        stub2.serverReflectionInfo(responseObserver);
    requestObserver.onNext(request);
    handlerRegistry.addService(dynamicService);

                    .addFileDescriptorProto(
    assertEquals(1, clientResponseObserver.getResponses().size());
                    .build())
    requestObserver.onNext(request);
                    .setName("grpc.reflection.v1alpha.ServerReflection")

    requestObserver.onCompleted();
            .setFileContainingExtension(
import static org.junit.Assert.assertEquals;
            .addService(new ReflectableServiceGrpc.ReflectableServiceImplBase() {})
        ServerReflectionRequest.newBuilder()
            .setHost(TEST_HOST)
                    .build())
    public void onError(Throwable t) {
        .directExecutor()
                    .build(),
                .build(),
    requestObserver.onCompleted();
    assertEquals(1, clientResponseObserver.getResponses().size());
    requestObserver2.onCompleted();
            .setAllExtensionNumbersOfType("grpc.reflection.testing.ThirdLevelType")
    requestObserver3.onCompleted();
                    .setContainingType("grpc.reflection.testing.ThirdLevelType")
                    .setName("grpc.reflection.testing.ReflectableService")
    StreamObserver<ServerReflectionRequest> requestObserver3 =
    assertEquals(0, clientResponseObserver.getResponses().size());
                .build())),
    assertEquals(
            ServiceResponse.newBuilder()
      implements ClientResponseObserver<ServerReflectionRequest, ServerReflectionResponse> {
        stub.serverReflectionInfo(responseObserver2);
  private ServerReflectionGrpc.ServerReflectionStub stub;
  private final ServerReflectionRequest flowControlRequest =
            .setFileByFilename("io/grpc/reflection/testing/reflection_test_depth_three.proto")
    List<ByteString> goldenResponse =
        responseObserver.firstValue().get().getListServicesResponse().getServiceList();
import static org.junit.Assert.fail;
 * Copyright 2016 The gRPC Authors

                    .build()));
import java.util.ArrayList;
            .setFileContainingSymbol("grpc.reflection.testing.DynamicRequest")


 *
        stub.serverReflectionInfo(responseObserver);

        ServerReflectionRequest.newBuilder()
        ServerReflectionRequest.newBuilder()
          .setFileDescriptorResponse(

  public void fileByFilenameConsistentForMutableServices() throws Exception {
        new HashSet<>(
    StreamRecorder<ServerReflectionResponse> responseObserver2 = StreamRecorder.create();
                    .build())

    assertEquals(
    requestObserver.onNext(flowControlRequest);
          .setValidHost(TEST_HOST)
    requestObserver2.onNext(request);
        ServerReflectionResponse.MessageResponseCase.ERROR_RESPONSE,

  private MutableHandlerRegistry handlerRegistry = new MutableHandlerRegistry();
    requestObserver3.onNext(request);
    assertEquals(
                    .setName("grpc.reflection.testing.AnotherDynamicService")
          .setOriginalRequest(flowControlRequest)
    assertTrue(clientResponseObserver.onCompleteCalled());
 * See the License for the specific language governing permissions and
                ServiceResponse.newBuilder()
      requestStream.disableAutoRequestWithInitial(0);
                FileDescriptorResponse.newBuilder()
    assertEquals(goldenResponse, responseObserver2.firstValue().get());
    @Override
  @Test
                ServiceResponse.newBuilder()

import java.util.Arrays;
        ServerReflectionResponse.MessageResponseCase.ERROR_RESPONSE,
    ServerReflectionRequest request =
        new FlowControlClientResponseObserver();
                ServiceResponse.newBuilder()
  public void fileContainingExtension() throws Exception {
    handlerRegistry.addService(dynamicService);
 * distributed under the License is distributed on an "AS IS" BASIS,
  private static final String TEST_HOST = "localhost";

    StreamObserver<ServerReflectionRequest> requestObserver2 =
                ServiceResponse.newBuilder()
    assertEquals(goldenResponse, responseObserver2.firstValue().get());
  }
    ServerReflectionResponse goldenResponse =
    requestObserver.onCompleted();
    assertServiceResponseEquals(
        ServerReflectionResponse.newBuilder()
            .setFileContainingExtension(

            .setOriginalRequest(request)
    ServerReflectionResponse goldenResponse =
  @Test

            .directExecutor()
                    .setName("grpc.reflection.v1alpha.ServerReflection")
                    .build())
    assertEquals(
    assertEquals(goldenResponse, responseObserver.firstValue().get());
        ServerReflectionResponse.MessageResponseCase.ERROR_RESPONSE,
    FlowControlClientResponseObserver clientResponseObserver =
    requestObserver.onNext(request);
        new HashSet<>(response));
                ExtensionRequest.newBuilder()
            ReflectionTestDepthThreeProto.getDescriptor().toProto().toByteString());
            .setHost(TEST_HOST)
                FileDescriptorResponse.newBuilder()
            .build()
        new HashSet<>(
            .build();
  public void fileByFilename() throws Exception {

    requestObserver2.onNext(request);
import io.grpc.reflection.v1alpha.ExtensionRequest;
    ClientCallStreamObserver<ServerReflectionRequest> requestObserver =
    StreamRecorder<ServerReflectionResponse> responseObserver2 = StreamRecorder.create();
  @Test
            .setValidHost(TEST_HOST)
        stub.serverReflectionInfo(responseObserver);
                    .build())

    requestObserver.onNext(request);

            .build();
      throws IOException, ExecutionException, InterruptedException {
@RunWith(JUnit4.class)
    requestObserver.onNext(request);
 * You may obtain a copy of the License at
            ReflectionTestDepthTwoProto.getDescriptor().toProto().toByteString(),
    assertServiceResponseEquals(originalServices);
                .firstValue()
            .setOriginalRequest(request)
    requestObserver2.onNext(request);
        stub.serverReflectionInfo(responseObserver3);

        responseObserver.firstValue().get().getMessageResponseCase());
                    .setName("grpc.reflection.testing.ReflectableService")
        stub.serverReflectionInfo(responseObserver);
  }
 * Licensed under the Apache License, Version 2.0 (the "License");

  public void fileContainingSymbol() throws Exception {
    StreamRecorder<ServerReflectionResponse> responseObserver = StreamRecorder.create();
    StreamObserver<ServerReflectionRequest> requestObserver =

            .build();
  @Test
            ReflectionTestProto.getDescriptor().toProto().toByteString(),
import io.grpc.reflection.testing.ReflectionTestDepthTwoProto;
    Set<Integer> goldenResponse = new HashSet<>(Arrays.asList(100, 101));
        stub.serverReflectionInfo(responseObserver);
import io.grpc.reflection.v1alpha.ServerReflectionRequest;
                ExtensionNumberResponse.newBuilder()
        Arrays.asList(
        responseObserver.firstValue().get().getMessageResponseCase());
            .build();
                .setName("grpc.reflection.v1alpha.ServerReflection")

import org.junit.runner.RunWith;
    assertEquals(0, clientResponseObserver.getResponses().size());
            .setValidHost(TEST_HOST)
    StreamRecorder<ServerReflectionResponse> responseObserver = StreamRecorder.create();
                ExtensionRequest.newBuilder()

        .addService(reflectionService)
import java.util.concurrent.ExecutionException;
    requestObserver3.onCompleted();
    List<ByteString> response =
        ServerReflectionRequest.newBuilder()
    requestObserver3.onNext(request);
            .setValidHost(TEST_HOST)

    requestObserver.onCompleted();
    assertEquals(
  public void allExtensionNumbersOfType() throws Exception {
    requestObserver.onCompleted();
        stub.serverReflectionInfo(responseObserver);
          .build();
        ServerReflectionRequest.newBuilder()
    StreamRecorder<ServerReflectionResponse> responseObserver3 = StreamRecorder.create();
  public void fileContainingExtensionForMutableServices() throws Exception {
    private boolean onCompleteCalled = false;

            Arrays.asList(
                FileDescriptorResponse.newBuilder()
            .setOriginalRequest(request)
        ServerReflectionRequest.newBuilder()
    assertEquals(
  }
            .get()
                    .setContainingType("grpc.reflection.testing.ThirdLevelType")
  public void flowControlOnCompleteWithPendingRequest() throws Exception {
import org.junit.runners.JUnit4;
    assertEquals(
                .setName("grpc.reflection.testing.AnotherReflectableService")
            .setFileDescriptorResponse(
            .build();
            .build();
    ServerReflectionRequest request =

        stub.serverReflectionInfo(responseObserver3);
        stub.serverReflectionInfo(responseObserver);
        (ClientCallStreamObserver<ServerReflectionRequest>)
    requestObserver.onNext(request);
                    .build())
 *     http://www.apache.org/licenses/LICENSE-2.0

        ServerReflectionResponse.newBuilder()
            .setHost(TEST_HOST)
        new FlowControlClientResponseObserver();
            .setAllExtensionNumbersOfType(type)
                    .setName("grpc.reflection.v1alpha.ServerReflection")
                    .addFileDescriptorProto(
    requestObserver.onNext(flowControlRequest);
                    .addFileDescriptorProto(
    StreamRecorder<ServerReflectionResponse> responseObserver = StreamRecorder.create();
      responses.add(value);
              FileDescriptorResponse.newBuilder()
            .setFileContainingExtension(
            .build();
                    .setName("grpc.reflection.testing.AnotherDynamicService")
  public void fileContainingNestedExtension() throws Exception {
import io.grpc.reflection.v1alpha.FileDescriptorResponse;
/** Tests for {@link ProtoReflectionService}. */
        ServerReflectionResponse.MessageResponseCase.ERROR_RESPONSE,
            .getFileDescriptorProtoList();
  @Test
                    .setBaseTypeName(type)
    assertEquals(2, clientResponseObserver.getResponses().size());
    Set<ServiceResponse> originalServices =
            ReflectionTestDepthThreeProto.getDescriptor().toProto().toByteString());
            stub.serverReflectionInfo(clientResponseObserver);

                    .addFileDescriptorProto(
      new AnotherDynamicServiceGrpc.AnotherDynamicServiceImplBase() {}.bindService();
    FlowControlClientResponseObserver clientResponseObserver =

    }
  @Rule
  @Before
            .build();
        stub.serverReflectionInfo(responseObserver2);
                    .build())
    assertFalse(clientResponseObserver.onCompleteCalled());
    ClientCallStreamObserver<ServerReflectionRequest> requestObserver =
                      ReflectionTestDepthThreeProto.getDescriptor().toProto().toByteString())
    StreamRecorder<ServerReflectionResponse> responseObserver = StreamRecorder.create();
  }
    // Verify we don't receive a response until we request it.
    StreamRecorder<ServerReflectionResponse> responseObserver3 = StreamRecorder.create();
    handlerRegistry.removeService(dynamicService);
                FileDescriptorResponse.newBuilder()
        responseObserver.firstValue().get().getListServicesResponse().getServiceList();
    StreamObserver<ServerReflectionRequest> requestObserver =
        ServerReflectionResponse.newBuilder()
            ReflectionTestDepthTwoAlternateProto.getDescriptor().toProto().toByteString(),
            Arrays.asList(
        responseObserver3.firstValue().get().getMessageResponseCase());
        stub.serverReflectionInfo(responseObserver2);
            .setValidHost(TEST_HOST)

    assertEquals(
                    .setName("grpc.reflection.testing.ReflectableService")
        InProcessServerBuilder.forName("proto-reflection-test")
          .setHost(TEST_HOST)
                    .setName("grpc.reflection.testing.DynamicService")
                    .build(),
                FileDescriptorResponse.newBuilder()
    ServerReflectionRequest request =
    StreamObserver<ServerReflectionRequest> requestObserver =
      return responses;
                    .build())
import io.grpc.reflection.v1alpha.ServerReflectionResponse;
    Set<Integer> extensionNumberResponseSet =
    handlerRegistry.removeService(anotherDynamicService);
            Arrays.asList(
    StreamObserver<ServerReflectionRequest> requestObserver3 =
        stub.serverReflectionInfo(responseObserver);
  @Test
            .setFileDescriptorResponse(
                ServiceResponse.newBuilder()
                    .build())
        grpcCleanupRule.register(
            .firstValue()
            .build();
                    .build())));
                    .addFileDescriptorProto(
            InProcessChannelBuilder.forName("proto-reflection-test").directExecutor().build());
        ServerReflectionResponse.MessageResponseCase.ERROR_RESPONSE,
  public void fileContainingNestedSymbol() throws Exception {
  @SuppressWarnings("deprecation")
    ServerReflectionRequest request =
  @Test
  }
          .setFileByFilename("io/grpc/reflection/testing/reflection_test_depth_three.proto")
  @Test
                    .addFileDescriptorProto(
            .setFileByFilename("io/grpc/reflection/testing/dynamic_reflection_test_depth_two.proto")
          .build();
  private final ServerReflectionResponse flowControlGoldenResponse =

import io.grpc.stub.StreamObserver;
                        DynamicReflectionTestDepthTwoProto.getDescriptor().toProto().toByteString())
    requestObserver.onNext(request);
    assertServiceResponseEquals(
            .setHost(TEST_HOST)

  }
    handlerRegistry.addService(dynamicService);
    requestObserver.onNext(request);
                    .setExtensionNumber(101)
        ServerReflectionRequest.newBuilder()
    requestObserver.onCompleted();


    StreamObserver<ServerReflectionRequest> requestObserver =
import io.grpc.reflection.testing.DynamicServiceGrpc;
import static org.junit.Assert.assertFalse;

    public void onNext(ServerReflectionResponse value) {
        ServerReflectionRequest.newBuilder()
            .setHost(TEST_HOST)
        ServerReflectionResponse.newBuilder()
import io.grpc.stub.ClientCallStreamObserver;
                    .setName("grpc.reflection.testing.ReflectableService")
import io.grpc.reflection.v1alpha.ExtensionNumberResponse;
import io.grpc.reflection.v1alpha.ServerReflectionGrpc;
            ReflectionTestProto.getDescriptor().toProto().toByteString(),
                ServiceResponse.newBuilder()
/*
            .build();
            ReflectionTestDepthTwoAlternateProto.getDescriptor().toProto().toByteString(),
            ServiceResponse.newBuilder()

    }
        responseObserver3.firstValue().get().getMessageResponseCase());

    Server server =
    handlerRegistry.addService(dynamicService);
  private static class FlowControlClientResponseObserver
import io.grpc.testing.GrpcCleanupRule;

        responseObserver
            .build();
                    .build(),
                    .build(),

                ServiceResponse.newBuilder()
  @Test
            ReflectionTestDepthTwoProto.getDescriptor().toProto().toByteString(),
      return onCompleteCalled;
    public void onCompleted() {
import org.junit.Test;
import java.util.HashSet;

    requestObserver.request(1);
    public boolean onCompleteCalled() {
    assertEquals(flowControlGoldenResponse, clientResponseObserver.getResponses().get(0));
    StreamObserver<ServerReflectionRequest> requestObserver =
    StreamRecorder<ServerReflectionResponse> responseObserver = StreamRecorder.create();
        stub.serverReflectionInfo(responseObserver);
    assertEquals(goldenResponse, responseObserver2.firstValue().get());
    requestObserver3.onNext(request);
    StreamRecorder<ServerReflectionResponse> responseObserver = StreamRecorder.create();
                    .build())));
                .get()
 */
    StreamRecorder<ServerReflectionResponse> responseObserver3 = StreamRecorder.create();
import io.grpc.reflection.testing.AnotherReflectableServiceGrpc;
                ServiceResponse.newBuilder()
    requestObserver2.onCompleted();
import io.grpc.inprocess.InProcessChannelBuilder;
        ServerReflectionResponse.newBuilder()

 *
    List<ServiceResponse> response =
    requestObserver.onCompleted();
    Server anotherServer = InProcessServerBuilder.forName("proto-reflection-test-2")

            .setOriginalRequest(request)
            .firstValue()
            .setValidHost(TEST_HOST)
        responseObserver.firstValue().get().getMessageResponseCase());
                    .setExtensionNumber(100)
    ServerReflectionRequest request =
    StreamObserver<ServerReflectionRequest> requestObserver3 =
        stub.serverReflectionInfo(responseObserver3);
package io.grpc.protobuf.services;
                ExtensionRequest.newBuilder()

    requestObserver2.onNext(request);
import io.grpc.reflection.v1alpha.ServiceResponse;
        ServerReflectionResponse.MessageResponseCase.ERROR_RESPONSE,
    StreamRecorder<ServerReflectionResponse> responseObserver = StreamRecorder.create();
  }
            .getFileDescriptorProtoList();
    List<ByteString> response =
import io.grpc.reflection.testing.DynamicReflectionTestDepthTwoProto;

  }
                        DynamicReflectionTestDepthTwoProto.getDescriptor().toProto().toByteString())
        ServerReflectionResponse.newBuilder()
        ServerReflectionRequest.newBuilder()
        ServerReflectionResponse.newBuilder()
    }

    requestObserver.onCompleted();
            .setHost(TEST_HOST)

  }
    requestObserver3.onNext(request);
        stub.serverReflectionInfo(responseObserver);
    }
    StreamRecorder<ServerReflectionResponse> responseObserver = StreamRecorder.create();
        new HashSet<>(
            .getFileDescriptorResponse()
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
}

    StreamObserver<ServerReflectionRequest> requestObserver3 =
    requestObserver.onCompleted();
    public List<ServerReflectionResponse> getResponses() {
  public void setUp() throws Exception {
                  .build())
    handlerRegistry.removeService(dynamicService);
    assertEquals(goldenResponse, responseObserver.firstValue().get());
  }
    StreamObserver<ServerReflectionRequest> requestObserver =
  @Test
            .setOriginalRequest(request)
public class ProtoReflectionServiceTest {
                ServiceResponse.newBuilder()
    ServerReflectionRequest request =
    assertEquals(new HashSet<>(goldenResponse), new HashSet<>(response));
    assertTrue(clientResponseObserver.onCompleteCalled());
    requestObserver.onNext(request);
            .build();
    assertEquals(goldenResponse.size(), response.size());
    StreamRecorder<ServerReflectionResponse> responseObserver = StreamRecorder.create();
import io.grpc.ServerServiceDefinition;

    // Verify we don't receive an additional response until we request it.
        Arrays.asList(
  public void sharedServiceBetweenServers()
            .setFileDescriptorResponse(
    ServerReflectionGrpc.ServerReflectionStub stub2 = ServerReflectionGrpc.newStub(anotherChannel);
    handlerRegistry.addService(dynamicService);
    ServerReflectionRequest request =
  private void assertServiceResponseEquals(Set<ServiceResponse> goldenResponse) throws Exception {
import io.grpc.internal.testing.StreamRecorder;
        ServerReflectionRequest.newBuilder().setHost(TEST_HOST).setListServices("services").build();
            .build();
import io.grpc.ManagedChannel;
    StreamObserver<ServerReflectionRequest> requestObserver2 =
    ServerReflectionResponse goldenResponse =
            .fallbackHandlerRegistry(handlerRegistry)
import io.grpc.reflection.testing.ReflectionTestProto;
    requestObserver.onCompleted();
                        ReflectionTestDepthTwoProto.getDescriptor().toProto().toByteString())
            .build();
    StreamObserver<ServerReflectionRequest> requestObserver =

        .build()
                        DynamicReflectionTestDepthTwoProto.getDescriptor().toProto().toByteString())
        ServerReflectionRequest.newBuilder().setHost(TEST_HOST).setListServices("services").build();

            .setOriginalRequest(request)

            .build();
                ServiceResponse.newBuilder()
      fail("onError called");
