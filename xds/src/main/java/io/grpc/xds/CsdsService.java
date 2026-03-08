      }
      ClientStatusRequest request, StreamObserver<ClientStatusResponse> responseObserver) {
      case TIMEOUT:
  private CsdsService() {
          error = Status.INTERNAL.withDescription("Unexpected internal error").withCause(e)
      }

    ObjectPool<XdsClient> xdsClientPool = xdsClientPoolFactory.get(target);
        xdsClientPool.returnObject(xdsClient);
        .setLastUpdateAttempt(Timestamps.fromNanos(errorState.getFailedUpdateTimeNanos()))
        if (metadata.getStatus() == ResourceMetadataStatus.NACKED) {
      case NACKED:
          logger.log(Level.FINE, "Server interrupted while building CSDS config dump", e);
  private static io.envoyproxy.envoy.admin.v3.UpdateFailureState metadataUpdateFailureStateToProto(
      extends ClientStatusDiscoveryServiceGrpc.ClientStatusDiscoveryServiceImplBase {
import io.grpc.Status;
      };
      //   that responseObserver.onCompleted() isn't erroneously called on error.
        .setDetails(errorState.getFailedDetails())
    for (Map.Entry<XdsResourceType<?>, Map<String, ResourceMetadata>> metadataByTypeEntry

    }

import java.util.concurrent.TimeUnit;
    this(SharedXdsClientPoolProvider.getDefaultProvider());
  private ClientStatusResponse getStatusResponse(List<ClientConfig> clientConfigs) {
        return ClientResourceStatus.DOES_NOT_EXIST;
        } catch (InterruptedException e) {
  /** Creates an instance. */
 * Client Status Discovery Service</a> is a service that exposes xDS config of a given client. See
 *
      List<String> targets = xdsClientPoolFactory.getTargets();
      // For CSDS' purposes, the exact reason why metadata not loaded isn't important.
 */
    try {
 * The CSDS service provides information about the status of a running xDS client.

        error = Status.INTERNAL.withDescription("Unexpected internal error").withCause(e)
    }
      }
        @Override
      case UNKNOWN:
    responseObserver.onError(error);
    @Override
      List<ClientConfig> clientConfigs = new ArrayList<>(targets.size());

      throws InterruptedException {
  }
        awaitSubscribedResourcesMetadata(xdsClient.getSubscribedResourcesMetadataSnapshot());
      }
  }
  @VisibleForTesting
    @Override
        }
    return io.envoyproxy.envoy.admin.v3.UpdateFailureState.newBuilder()
        try {
    StatusException error = null;
        : metadataByType.entrySet()) {


  private final class CsdsServiceInternal
  }
import io.envoyproxy.envoy.service.status.v3.ClientConfig;

import java.util.concurrent.TimeoutException;
      Map<String, ResourceMetadata> metadataByResourceName = metadataByTypeEntry.getValue();
        ResourceMetadata metadata = metadataEntry.getValue();
  private static final Logger logger = Logger.getLogger(CsdsService.class.getName());
    return false;
        } catch (RuntimeException e) {

import java.util.concurrent.ExecutionException;
  }
 *
/*
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      case REQUESTED:
  static ClientResourceStatus metadataStatusToClientStatus(ResourceMetadataStatus status) {
  CsdsService(XdsClientPoolFactory xdsClientPoolFactory) {
      ListenableFuture<Map<XdsResourceType<?>, Map<String, ResourceMetadata>>> future)
import com.google.common.annotations.VisibleForTesting;
 * limitations under the License.
            .setClientStatus(metadataStatusToClientStatus(metadata.getStatus()));
        return ClientResourceStatus.NACKED;
    public void fetchClientStatus(
          error = Status.ABORTED.withDescription("Thread interrupted").withCause(e).asException();
              .setLastUpdated(Timestamps.fromNanos(metadata.getUpdateTimeNanos()))
import java.util.ArrayList;
        }
import io.grpc.internal.ObjectPool;
import io.envoyproxy.envoy.admin.v3.ClientResourceStatus;
      }
      return new StreamObserver<ClientStatusRequest>() {
      for (Map.Entry<String, ResourceMetadata> metadataEntry : metadataByResourceName.entrySet()) {
import io.envoyproxy.envoy.service.status.v3.ClientStatusResponse;
        }
      awaitSubscribedResourcesMetadata(
              .asException();
import io.grpc.xds.client.XdsClient.ResourceMetadata.ResourceMetadataStatus;
      throws InterruptedException {
    try {
        public void onError(Throwable t) {

          ClientConfig clientConfig = getConfigForRequest(targets.get(i));
            clientConfigs.add(clientConfig);
              .setErrorState(metadataUpdateFailureStateToProto(metadata.getErrorState()));
  }
import io.grpc.xds.client.XdsClient;

    }
        final StreamObserver<ClientStatusResponse> responseObserver) {
    this.xdsClientPoolFactory = checkNotNull(xdsClientPoolFactory, "xdsClientPoolProvider");
 * Unless required by applicable law or agreed to in writing, software
      // TODO(sergiitk): Add a case covering mutating handleRequest return false to true - to verify
        return ClientResourceStatus.TIMEOUT;
 * Licensed under the Apache License, Version 2.0 (the "License");
        .setNode(xdsClient.getBootstrapInfo().node().toEnvoyProtoNode());
import io.grpc.xds.client.XdsClient.ResourceMetadata.UpdateFailureState;
          verifyNotNull(metadata.getErrorState(), "resource %s getErrorState", resourceName);
import com.google.common.util.concurrent.ListenableFuture;


import java.util.logging.Logger;
      XdsResourceType<?> type = metadataByTypeEntry.getKey();
      for (int i = 0; i < targets.size() && error == null; i++) {
import io.envoyproxy.envoy.service.status.v3.ClientStatusDiscoveryServiceGrpc;
      if (handleRequest(request, responseObserver)) {
    ClientConfig.Builder builder = ClientConfig.newBuilder()
        return ClientResourceStatus.ACKED;
  }
import java.util.Map;
        .setClientScope(target)
      if (xdsClient != null) {
    }
    return new CsdsService();
              .setVersionInfo(metadata.getVersion())
 *     http://www.apache.org/licenses/LICENSE-2.0
        return ClientResourceStatus.REQUESTED;
import io.grpc.StatusException;
import io.grpc.xds.client.XdsResourceType;
    }
import java.util.List;
    }
  private ClientConfig getConfigForRequest(String target) throws InterruptedException {
    }
 */
          responseObserver.onCompleted();

        logger.log(Level.WARNING, "Unexpected error while processing CSDS config dump", e);

    switch (status) {
  }
          logger.log(Level.WARNING, "Unexpected error while building CSDS config dump", e);
  @Override
      default:
 * gRFC A40: xDS Configuration Dump via Client Status Discovery Service in gRPC</a>.
        builder.addGenericXdsConfigs(genericXdsConfigBuilder);
      } catch (RuntimeException e) {
          if (clientConfig != null) {
      UpdateFailureState errorState) {
 * See the License for the specific language governing permissions and
 * <p><a href="https://github.com/envoyproxy/envoy/blob/main/api/envoy/service/status/v3/csds.proto">
import io.grpc.ServerServiceDefinition;
      case ACKED:
        ClientStatusRequest request, StreamObserver<ClientStatusResponse> responseObserver) {
      xdsClient = xdsClientPool.getObject();
 * the full design at <a href="https://github.com/grpc/proposal/blob/master/A40-csds-support.md">
 *
        responseObserver.onCompleted();
          Thread.currentThread().interrupt();
  static ClientConfig getClientConfigForXdsClient(XdsClient xdsClient, String target)
    return builder.build();
import static com.google.common.base.Verify.verifyNotNull;
      case DOES_NOT_EXIST:
 * you may not use this file except in compliance with the License.
            .setTypeUrl(type.typeUrl())
  @VisibleForTesting
    if (request.getNodeMatchersCount() > 0) {
 *

            .asException();
import io.grpc.BindableService;
    public StreamObserver<ClientStatusRequest> streamClientStatus(
    }
          genericXdsConfigBuilder
  /** Hide protobuf from being exposed via the API. */
            .setName(resourceName)
        @Override
import io.envoyproxy.envoy.service.status.v3.ClientStatusRequest;
        return ClientResourceStatus.UNKNOWN;
      // Normally this shouldn't take long, but add some slack for cases like a cold JVM.
  private final XdsClientPoolFactory xdsClientPoolFactory;
        public void onCompleted() {

      return future.get(20, TimeUnit.SECONDS);
import com.google.protobuf.util.Timestamps;
import io.envoyproxy.envoy.service.status.v3.ClientConfig.GenericXdsConfig;
import io.grpc.xds.client.XdsClient.ResourceMetadata;
    }
      return ClientStatusResponse.getDefaultInstance();
  }
    Map<XdsResourceType<?>, Map<String, ResourceMetadata>> metadataByType =

      error = new StatusException(

  }
  }
  @VisibleForTesting
          handleRequest(request, responseObserver);
 * distributed under the License is distributed on an "AS IS" BASIS,
  public ServerServiceDefinition bindService() {
      return getClientConfigForXdsClient(xdsClient, target);
        @Override
        .setVersionInfo(errorState.getFailedVersion())
 * @since 1.37.0

 * Copyright 2021 The gRPC Authors
        }
    return delegate.bindService();
}
  private final CsdsServiceInternal delegate = new CsdsServiceInternal();
      return true; // All clients reported without error
/**

        }
        throw new AssertionError("Unexpected ResourceMetadataStatus: " + status);
  public static CsdsService newInstance() {


    return ClientStatusResponse.newBuilder().addAllConfig(clientConfigs).build();
        responseObserver.onNext(getStatusResponse(clientConfigs));
  }
public final class CsdsService implements BindableService {
        String resourceName = metadataEntry.getKey();
          Status.INVALID_ARGUMENT.withDescription("node_matchers not supported"));

    } finally {
        if (metadata.getRawResource() != null) {
          genericXdsConfigBuilder

        .build();

  private boolean handleRequest(
    if (xdsClientPool == null) {
import static com.google.common.base.Preconditions.checkNotNull;
    } catch (ExecutionException | TimeoutException e) {
    }
          onCompleted();
      throw new RuntimeException(e);
import java.util.logging.Level;
        GenericXdsConfig.Builder genericXdsConfigBuilder = GenericXdsConfig.newBuilder()
        }
    if (clientConfigs.isEmpty()) {
              .setXdsConfig(metadata.getRawResource());
      try {
  }
  private static Map<XdsResourceType<?>, Map<String, ResourceMetadata>>
    XdsClient xdsClient = null;
package io.grpc.xds;
    if (error == null) {
    } else {
import io.grpc.stub.StreamObserver;
          }
 *
      return null;
        public void onNext(ClientStatusRequest request) {
 * You may obtain a copy of the License at
