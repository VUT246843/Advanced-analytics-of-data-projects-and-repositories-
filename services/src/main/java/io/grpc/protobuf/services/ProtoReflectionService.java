 * limitations under the License.
 *     http://www.apache.org/licenses/LICENSE-2.0
    return ServerServiceDefinition.builder(serviceDescriptorV1Alpha)
        io.grpc.reflection.v1alpha.ServerReflectionGrpc.getServerReflectionInfoMethod();
  @Deprecated
            .setFullMethodName(methodDescriptorV1AlphaGenerated.getFullMethodName())
}
        .bindService();
    ServiceDescriptor serviceDescriptorV1Alpha =
            .build();
import io.grpc.reflection.v1.ServerReflectionRequest;
 * Copyright 2016 The gRPC Authors
            .setSchemaDescriptor(methodDescriptorV1AlphaGenerated.getSchemaDescriptor())
 * You may obtain a copy of the License at
  public ServerServiceDefinition bindService() {
 */
 * Provides a reflection service for Protobuf services (including the reflection service itself).

public final class ProtoReflectionService implements BindableService {
    // service descriptor to v1alpha.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    // Retain the v1 server call handler but change the service name schema descriptor in the
  public static BindableService newInstance() {
 */
      ServerServiceDefinition serverServiceDefinition) {
 * services contains multiple Protobuf files with declarations of the same service, method, type, or
  }
            .setSchemaDescriptor(serviceDescriptorV1AlphaGenerated.getSchemaDescriptor())
import io.grpc.ServerCallHandler;
      createServerCallHandler(

        ServerReflectionGrpc.getServerReflectionInfoMethod();
    // Retain the v1 proto marshallers but change the method name and schema descriptor to v1alpha.
    ServiceDescriptor serviceDescriptorV1AlphaGenerated =
    return new ProtoReflectionService();
        io.grpc.reflection.v1alpha.ServerReflectionGrpc.getServiceDescriptor();

  @SuppressWarnings("unchecked")
  private ProtoReflectionService() {
 * See the License for the specific language governing permissions and
 * Uses the deprecated v1alpha proto. New users should use {@link ProtoReflectionServiceV1} instead.

        .getServerCallHandler();
  }
        serverServiceDefinition.getMethod(
    ServerServiceDefinition serverServiceDefinitionV1 = ProtoReflectionServiceV1.newInstance()
import io.grpc.reflection.v1.ServerReflectionGrpc;
package io.grpc.protobuf.services;
        .build();
import io.grpc.reflection.v1.ServerReflectionResponse;
 *
 * extension.
 *
            ServerReflectionGrpc.getServerReflectionInfoMethod().getFullMethodName())
  @Override
 *
        ServiceDescriptor.newBuilder(serviceDescriptorV1AlphaGenerated.getName())

 * distributed under the License is distributed on an "AS IS" BASIS,
        io.grpc.reflection.v1alpha.ServerReflectionResponse> methodDescriptorV1AlphaGenerated =
 * <p>Separately tracks mutable and immutable services. Throws an exception if either group of
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
/*
    return (ServerCallHandler<ServerReflectionRequest, ServerReflectionResponse>)
/**
            .build();
import io.grpc.ServiceDescriptor;
        .addMethod(methodDescriptorV1Alpha, createServerCallHandler(serverServiceDefinitionV1))
  @SuppressWarnings("deprecation")

  private ServerCallHandler<ServerReflectionRequest, ServerReflectionResponse>
    MethodDescriptor<ServerReflectionRequest, ServerReflectionResponse> methodDescriptorV1 =
import io.grpc.BindableService;
import io.grpc.MethodDescriptor;
  }
import io.grpc.ServerServiceDefinition;
    MethodDescriptor<io.grpc.reflection.v1alpha.ServerReflectionRequest,
 *
import io.grpc.ExperimentalApi;
        methodDescriptorV1.toBuilder()
 * Unless required by applicable law or agreed to in writing, software
    MethodDescriptor<ServerReflectionRequest, ServerReflectionResponse> methodDescriptorV1Alpha =
 * you may not use this file except in compliance with the License.

            .addMethod(methodDescriptorV1Alpha)
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/2222")
