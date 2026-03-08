
    private final FileDescriptorIndex mutableServicesIndex;
      String typeName = type.getFullName();
  }
      final StreamObserver<ServerReflectionResponse> responseObserver) {
      Queue<FileDescriptor> fileDescriptorsToProcess = new ArrayDeque<>();


/*
    private boolean closeAfterSend = false;
   * Retrieves the index for services of the server that dispatches the current call. Computes
              !serviceNames.contains(serviceName), "Service already defined: %s", serviceName);
    FileDescriptorIndex(List<ServerServiceDefinition> services) {
        sendErrorResponse(request, Status.Code.NOT_FOUND, "Type not found.");
 * Unless required by applicable law or agreed to in writing, software
      }


      ServerReflectionResponse response =
    serverCallStreamObserver.request(1);
          checkState(
      return mutableServicesIndex;
      checkState(this.request == null);
    private FileDescriptor getFileDescriptorByExtensionAndNumber(String type, int extension) {
 * Provides a reflection service for Protobuf services (including the reflection service itself).

            ServerReflectionResponse.newBuilder()
 * See the License for the specific language governing permissions and
          case LIST_SERVICES:
    private void getFileByName(ServerReflectionRequest request) {
    @Nullable
      if (fd != null) {
      for (String serviceName : serverReflectionIndex.getServiceNames()) {
          "Service already defined: %s",
 * extension.
      for (FieldDescriptor extension : type.getExtensions()) {
            methodName);
      }
    }
          String serviceName = serviceDescriptor.getName();

            getFileByName(request);
      for (Descriptor type : fd.getMessageTypes()) {
    /**
        sendErrorResponse(request, Status.Code.NOT_FOUND, "Extension not found.");
 * Licensed under the Apache License, Version 2.0 (the "License");
        extensionNumbers = mutableServicesIndex.getExtensionNumbersOfType(type);
import io.grpc.Server;
    }
    private final ServerReflectionIndex serverReflectionIndex;

      for (ServerServiceDefinition mutableService : serverMutableServices) {
          serviceNames.add(serviceName);
      fileDescriptorsByName.put(fdName, fd);
        fd = mutableServicesIndex.getFileDescriptorByName(name);

  }

    }
 *     http://www.apache.org/licenses/LICENSE-2.0

        ServerReflectionRequest request, FileDescriptor fd) {
      if (index == null) {
      Set<String> serviceNames =
 *
      FileDescriptor fd = serverReflectionIndex.getFileDescriptorBySymbol(symbol);
     * Returns the file descriptors for the indexed services, but not their dependencies. This is
    ProtoReflectionStreamObserver(
      return index;
          ServerReflectionResponse.newBuilder()
              .setErrorResponse(
      return fd;
      }
import io.grpc.ExperimentalApi;
    public void onCompleted() {
import io.grpc.Status;

      } else {
    private void getAllExtensions(ServerReflectionRequest request) {
      }
    private FileDescriptor getFileDescriptorBySymbol(String symbol) {
              .build();
      checkState(
      if (fileDescriptorsByExtensionAndNumber.containsKey(type)) {
        fdRBuilder.addFileDescriptorProto(nextFd.toProto().toByteString());
 * limitations under the License.
    }
    private final Map<String, FileDescriptor> fileDescriptorsByName =
import java.util.List;
      int extensionNumber = extension.getNumber();
          immutableServicesIndex.getFileDescriptorByExtensionAndNumber(type, extension);

    }
        ServerReflectionRequest request, Status.Code code, String message) {

        if (serviceDescriptor.getSchemaDescriptor() instanceof ProtoFileDescriptorSupplier) {
            fileDescriptorsToProcess.add(fileDescriptor);
    }
        for (FileDescriptor dependencyFd : currentFd.getDependencies()) {
          case FILE_CONTAINING_SYMBOL:
                request,
    }
      serviceNames.addAll(immutableServiceNames);

                .setBaseTypeName(type)
    public void run() {
      handleReflectionRequest();
        FileDescriptor nextFd = frontier.remove();
      fileDescriptorsBySymbol.put(serviceName, fd);
  @Override
      }
import java.util.Queue;
  private ServerReflectionIndex getRefreshedIndex() {
      String fdName = fd.getName();
      return serviceNames;
      ListServiceResponse.Builder builder = ListServiceResponse.newBuilder();
      if (extensionNumbers == null) {
    public void onNext(ServerReflectionRequest request) {
      Set<String> seenFiles = new HashSet<>();
            seenFiles.add(dependencyFd.getName());
      Set<String> immutableServiceNames = immutableServicesIndex.getServiceNames();
    private ServerReflectionResponse createServerReflectionResponse(
      ServerReflectionIndex index = serverReflectionIndexes.get(server);
import static com.google.common.base.Preconditions.checkNotNull;
      return fd;
      }
      if (fileDescriptorsByExtensionAndNumber.containsKey(type)) {
  /**
   * in the immutable service index are the mutable services checked.
   * detected. A change is any addition or removal in the set of file descriptors attached to the
      }
        }
      }
      return null;
            break;
      Set<FileDescriptor> serverFileDescriptors = new HashSet<>();
    }
import com.google.protobuf.Descriptors.ServiceDescriptor;
      return null;
        serverCallStreamObserver.onCompleted();
import io.grpc.reflection.v1.ExtensionRequest;
    }
          !fileDescriptorsByExtensionAndNumber.get(extensionName).containsKey(extensionNumber),
    private final Map<String, Map<Integer, FileDescriptor>> fileDescriptorsByExtensionAndNumber =
                Status.Code.UNIMPLEMENTED,
    private final ServerCallStreamObserver<ServerReflectionResponse> serverCallStreamObserver;
    private final FileDescriptorIndex immutableServicesIndex;
      }
 *
    private ServerReflectionRequest request;
        (ServerCallStreamObserver<ServerReflectionResponse>) responseObserver;
    final ServerCallStreamObserver<ServerReflectionResponse> serverCallStreamObserver =
    private void processType(Descriptor type, FileDescriptor fd) {
  public StreamObserver<ServerReflectionRequest> serverReflectionInfo(
import java.util.Collections;
      }
        checkState(
              .setValidHost(request.getHost())
      mutableServicesIndex = new FileDescriptorIndex(mutableServices);


        }
          ServerReflectionResponse.newBuilder()
      }
        index =
    }
      if (serverCallStreamObserver.isReady()) {
    @Nullable
            ExtensionNumberResponse.newBuilder()
      return fd;
          .build();
              .setListServicesResponse(builder)
      serverCallStreamObserver.onError(cause);
    private FileDescriptor getFileDescriptorByExtensionAndNumber(String type, int number) {
            frontier.add(dependencyFd);
          serverCallStreamObserver.onCompleted();
    @Nullable
    private void processExtension(FieldDescriptor extension, FileDescriptor fd) {
    }
      if (fd != null) {
    ProtoReflectionStreamObserver requestObserver =
          !fileDescriptorsBySymbol.containsKey(serviceName),
      String extensionName = extension.getContainingType().getFullName();
      immutableServicesIndex = new FileDescriptorIndex(immutableServices);
    @Nullable
    }
      // services.
    serverCallStreamObserver.setOnReadyHandler(requestObserver);

      this.serverReflectionIndex = serverReflectionIndex;
    public void onError(Throwable cause) {
import java.util.Set;
                "not implemented " + request.getMessageRequestCase());
     * used to check if the server's mutable services have changed.
                  ErrorResponse.newBuilder()
      }
   */



          case FILE_BY_FILENAME:
      return Collections.unmodifiableSet(serviceNames);
    @Nullable
import com.google.protobuf.Descriptors.FileDescriptor;
                .setValidHost(request.getHost())
        serverCallStreamObserver.onNext(createServerReflectionResponse(request, fd));
    private void processFileDescriptor(FileDescriptor fd) {
   * Indexes the server's services and allows lookups of file descriptors by filename, symbol, type,
        processExtension(extension, fd);
        io.grpc.ServiceDescriptor serviceDescriptor = mutableService.getServiceDescriptor();
          FileDescriptor fileDescriptor =
      return fileDescriptorsBySymbol.get(symbol);
  }
public final class ProtoReflectionServiceV1 extends ServerReflectionGrpc.ServerReflectionImplBase {
import io.grpc.reflection.v1.ExtensionNumberResponse;
   * and extension number.
      Set<String> serverServiceNames = new HashSet<>();
  private static final class FileDescriptorIndex {
      FileDescriptor fd = immutableServicesIndex.getFileDescriptorBySymbol(symbol);
        FileDescriptor currentFd = fileDescriptorsToProcess.remove();
    private Set<FileDescriptor> getServiceFileDescriptors() {
    private FileDescriptor getFileDescriptorByName(String name) {
      FileDescriptor fd =
              .setOriginalRequest(request)
 * distributed under the License is distributed on an "AS IS" BASIS,
    }
    }
 * <p>Separately tracks mutable and immutable services. Throws an exception if either group of
          extensionName,
import io.grpc.InternalServer;
      String name = request.getFileByFilename();
   */
  private ProtoReflectionServiceV1() {}
  }

    }
          default:
   * <p>Internally, this stores separate indices for the immutable and mutable services. When
        index =
        return Collections.unmodifiableSet(fileDescriptorsByExtensionAndNumber.get(type).keySet());
      fileDescriptorsByExtensionAndNumber.get(extensionName).put(extensionNumber, fd);
/**
      for (ServerServiceDefinition service : services) {
   * queried, the immutable service index is checked for a matching value. Only if there is no match
            getFileByExtension(request);

            "Method already defined: %s",
        processExtension(extension, fd);
    @Nullable
      }
                .setAllExtensionNumbersResponse(builder)
          !fileDescriptorsBySymbol.containsKey(typeName), "Type already defined: %s", typeName);
    private FileDescriptor getFileDescriptorByName(String name) {
    @Nullable
        builder.addService(ServiceResponse.newBuilder().setName(serviceName));
    }
    private Set<String> getServiceNames() {
                .setOriginalRequest(request)
    }
      FileDescriptor fd = immutableServicesIndex.getFileDescriptorByName(name);
      if (!mutableServicesIndex.getServiceFileDescriptors().equals(serverFileDescriptors)
            break;
    }
   * a set of services. Used by {@link ServerReflectionIndex} to separately index immutable and
package io.grpc.protobuf.services;
      checkState(
      serverCallStreamObserver.onNext(response);
      FileDescriptorResponse.Builder fdRBuilder = FileDescriptorResponse.newBuilder();
        new ProtoReflectionStreamObserver(getRefreshedIndex(), serverCallStreamObserver);
              .setOriginalRequest(request)
    @Override
        processType(nestedType, fd);
      String type = extensionRequest.getContainingType();
 * you may not use this file except in compliance with the License.
import com.google.protobuf.Descriptors.MethodDescriptor;
      } else {
import io.grpc.ServerServiceDefinition;
    private void handleReflectionRequest() {
import java.util.ArrayDeque;
              ((ProtoFileDescriptorSupplier) serviceDescriptor.getSchemaDescriptor())
        ServerCallStreamObserver<ServerReflectionResponse> serverCallStreamObserver) {
        return fileDescriptorsByExtensionAndNumber.get(type).get(number);

    serverCallStreamObserver.disableAutoRequest();
        List<ServerServiceDefinition> immutableServices,
      if (request != null) {
            listServices(request);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
                  .getFileDescriptor();
  private static final class ServerReflectionIndex {

      // Replace the index if the underlying mutable services have changed. Check both the file
            break;
import io.grpc.stub.ServerCallStreamObserver;

      return ServerReflectionResponse.newBuilder()
     */
import io.grpc.BindableService;

      String type = request.getAllExtensionNumbersOfType();
      for (FieldDescriptor extension : fd.getExtensions()) {
          if (!seenFiles.contains(dependencyFd.getName())) {
 * services contains multiple Protobuf files with declarations of the same service, method, type, or
        fileDescriptorsByExtensionAndNumber.put(
import static com.google.common.base.Preconditions.checkState;
import java.util.Map;
        new HashMap<>();
import io.grpc.stub.StreamObserver;
      checkState(
import io.grpc.reflection.v1.ServerReflectionGrpc;

      } else {
      }
  /**
    }


          if (!seenFiles.contains(fileDescriptor.getName())) {
import com.google.protobuf.Descriptors.Descriptor;
    }
    @Nullable
      }
    synchronized (lock) {
          case FILE_CONTAINING_EXTENSION:
    }
        serverReflectionIndexes.put(server, index);
 *
   * Creates a instance of {@link ProtoReflectionServiceV1}.
          "Extension name and number already defined: %s, %s",
      }
            extensionName, new HashMap<Integer, FileDescriptor>());
        new HashMap<>();
              ((ProtoFileDescriptorSupplier) serviceDescriptor.getSchemaDescriptor())
          serverServiceNames.add(serviceName);
            break;

   */

    public ServerReflectionIndex(
    }
        List<ServerServiceDefinition> mutableServices) {
          }
import io.grpc.reflection.v1.ListServiceResponse;
import io.grpc.reflection.v1.ServerReflectionResponse;
import com.google.errorprone.annotations.concurrent.GuardedBy;
 */
      List<ServerServiceDefinition> serverMutableServices = server.getMutableServices();
      } else {
      if (fd == null) {
      for (Descriptor nestedType : type.getNestedTypes()) {
import io.grpc.protobuf.ProtoFileDescriptorSupplier;
    return new ProtoReflectionServiceV1();
  /**
        sendErrorResponse(request, Status.Code.NOT_FOUND, "Symbol not found.");
            fileDescriptorsToProcess.add(dependencyFd);
            seenFiles.add(fileDescriptor.getName());
        handleReflectionRequest();
import java.util.WeakHashMap;

            sendErrorResponse(
    private void processService(ServiceDescriptor service, FileDescriptor fd) {
      }
   * mutable services.
          || !mutableServicesIndex.getServiceNames().equals(serverServiceNames)) {
import io.grpc.reflection.v1.FileDescriptorResponse;
      this.serverCallStreamObserver = checkNotNull(serverCallStreamObserver, "observer");
    private void getFileByExtension(ServerReflectionRequest request) {
    }
    }
    }
    private Set<Integer> getExtensionNumbersOfType(String type) {
        serverReflectionIndexes.put(server, index);
                  .getFileDescriptor();
    private void getFileContainingSymbol(ServerReflectionRequest request) {
      Set<String> seenFiles = new HashSet<>();
            !fileDescriptorsBySymbol.containsKey(methodName),

      frontier.add(fd);
      if (extensions != null) {
    }
    }
                      .setErrorMessage(message))
          serverCallStreamObserver.request(1);
      Set<Integer> extensions = serverReflectionIndex.getExtensionNumbersOfType(type);
      if (request != null) {
import java.util.HashMap;
      this.request = checkNotNull(request);
   * mutable services or a change in the service names.
import io.grpc.reflection.v1.ServerReflectionRequest;
  private static class ProtoReflectionStreamObserver
      }
      return fileDescriptorsByName.get(name);
      FileDescriptor fd = serverReflectionIndex.getFileDescriptorByName(name);
    @Override
      Set<String> mutableServiceNames = mutableServicesIndex.getServiceNames();
          case ALL_EXTENSION_NUMBERS_OF_TYPE:
        fd = mutableServicesIndex.getFileDescriptorBySymbol(symbol);
      if (fd != null) {
        }

}
      Queue<FileDescriptor> frontier = new ArrayDeque<>();
    }

    private final Map<String, FileDescriptor> fileDescriptorsBySymbol =
          serviceFileDescriptors.add(fileDescriptor);
            break;
        String methodName = method.getFullName();
              .setValidHost(request.getHost())
    return requestObserver;
        }
          String serviceName = serviceDescriptor.getName();
        new HashMap<>();

      }
    @Override
   * Provides a set of methods for answering reflection queries for the file descriptors underlying
import io.grpc.reflection.v1.ServiceResponse;
  }
          serverFileDescriptors.add(fileDescriptor);
      }

      }
        return index;
      return extensionNumbers;
import com.google.protobuf.Descriptors.FieldDescriptor;
      fileDescriptorsBySymbol.put(typeName, fd);
    private Set<Integer> getExtensionNumbersOfType(String type) {
              .build());
          .setFileDescriptorResponse(fdRBuilder)
        serverCallStreamObserver.onNext(createServerReflectionResponse(request, fd));

      if (!fileDescriptorsByExtensionAndNumber.containsKey(extensionName)) {
    @Override
        serverCallStreamObserver.onNext(
      }
          .setOriginalRequest(request)
      String symbol = request.getFileContainingSymbol();
        }
          extensionNumber);

      for (ServiceDescriptor service : fd.getServices()) {
      // descriptors and the service names, because one file descriptor can define multiple
    private void sendErrorResponse(
            getAllExtensions(request);
            new ServerReflectionIndex(server.getImmutableServices(), server.getMutableServices());
        if (closeAfterSend) {
      Set<Integer> extensionNumbers = immutableServicesIndex.getExtensionNumbersOfType(type);
          if (!seenFiles.contains(dependencyFd.getName())) {
      if (fd == null) {
  private final Object lock = new Object();
          serviceName);
      implements Runnable, StreamObserver<ServerReflectionRequest> {
                .addAllExtensionNumber(extensions);
                .build());
        io.grpc.ServiceDescriptor serviceDescriptor = service.getServiceDescriptor();

      return Collections.unmodifiableSet(serviceFileDescriptors);

        processService(service, fd);
    private FileDescriptorIndex getMutableServicesIndex() {
import io.grpc.reflection.v1.ErrorResponse;
        } else {
        processType(type, fd);
        fileDescriptorsBySymbol.put(methodName, fd);
      }
      serverCallStreamObserver.onNext(
  @GuardedBy("lock")
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/2222")
        fd = mutableServicesIndex.getFileDescriptorByExtensionAndNumber(type, extension);

    private void listServices(ServerReflectionRequest request) {

   *
      if (fd == null) {
    }
    private final Set<FileDescriptor> serviceFileDescriptors = new HashSet<>();
        }
      int extension = extensionRequest.getExtensionNumber();
          }
    }
 * You may obtain a copy of the License at
  private final Map<Server, ServerReflectionIndex> serverReflectionIndexes = new WeakHashMap<>();
          serverReflectionIndex.getFileDescriptorByExtensionAndNumber(type, extension);
      serviceNames.addAll(mutableServiceNames);
      }
                      .setErrorCode(code.value())
      FileDescriptorIndex mutableServicesIndex = index.getMutableServicesIndex();
      checkState(!fileDescriptorsByName.containsKey(fdName), "File name already used: %s", fdName);
 *

 * Copyright 2016 The gRPC Authors
        ExtensionNumberResponse.Builder builder =
      while (!fileDescriptorsToProcess.isEmpty()) {

   */
 */
            getFileContainingSymbol(request);

    }
      }
        for (FileDescriptor dependencyFd : nextFd.getDependencies()) {
      ExtensionRequest extensionRequest = request.getFileContainingExtension();
      String serviceName = service.getFullName();
      }
        closeAfterSend = true;
      }

          new HashSet<>(immutableServiceNames.size() + mutableServiceNames.size());
        processFileDescriptor(currentFd);
  /**
    }
          .setValidHost(request.getHost())
      FileDescriptor fd =
      } else {
    private Set<String> getServiceNames() {
    private FileDescriptor getFileDescriptorBySymbol(String symbol) {
        if (serviceDescriptor.getSchemaDescriptor() instanceof ProtoFileDescriptorSupplier) {
  public static BindableService newInstance() {
      for (MethodDescriptor method : service.getMethods()) {
            seenFiles.add(dependencyFd.getName());
      seenFiles.add(fd.getName());
    private final Set<String> serviceNames = new HashSet<>();
        serverCallStreamObserver.onNext(createServerReflectionResponse(request, fd));
          }
          FileDescriptor fileDescriptor =
  }

      Server server = InternalServer.SERVER_CONTEXT_KEY.get();
import javax.annotation.Nullable;

        switch (request.getMessageRequestCase()) {
        request = null;
      while (!frontier.isEmpty()) {
   * one if not exist. The index is updated if any changes to the server's mutable services are
            new ServerReflectionIndex(server.getImmutableServices(), serverMutableServices);
        sendErrorResponse(request, Status.Code.NOT_FOUND, "File not found.");
        ServerReflectionIndex serverReflectionIndex,
import java.util.HashSet;
