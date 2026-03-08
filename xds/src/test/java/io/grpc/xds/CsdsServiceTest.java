      }
import javax.annotation.Nullable;
        String target, BootstrapInfo bootstrapInfo, MetricRecorder metricRecorder) {
      requestObserver.onNext(REQUEST_INVALID);
              new IllegalArgumentException("IllegalArgumentException"));

    /** Status.INVALID_ARGUMENT on unexpected request fields. */
    /** Unexpected exceptions translated to Status.Code.INTERNAL. */
      // is propagated to the correct resource types.
                return super.get(target);
    private static final String LDS_RESOURCE = "listener.googleapis.com";
      verifyResponse(responses.get(0));
    private static final Any RAW_CLUSTER =
      StreamObserver<ClientStatusRequest> requestObserver =
    }
      };
      };
import io.envoyproxy.envoy.type.matcher.v3.NodeMatcher;

  private static class FakeXdsClientPoolFactory implements XdsClientPoolFactory {
      requestObserver.onNext(REQUEST);
      assertThat(responses).hasSize(1);

      assertThat(genericXdsConfigEds.getClientStatus()).isEqualTo(ClientResourceStatus.ACKED);

      int xdsConfigCount = clientConfig.getGenericXdsConfigsCount();
      // Empty response on XdsClient not ready.
    public void setUp() {
        // Cause is not propagated.
    private static final ResourceMetadata METADATA_ACKED_LDS = ResourceMetadata
                return null;

      StreamRecorder<ClientStatusResponse> responseObserver = StreamRecorder.create();
 *
    private Collection<String> verifyMultiResponse(ClientStatusResponse response, int numExpected) {
    private static final ClientStatusRequest REQUEST_INVALID =
    private void verifyRequestInvalidResponseStatus(Status status) {
        .newResourceMetadataAcked(RAW_CLUSTER, VERSION_ACK_CDS, NANOS_LAST_UPDATE);
    // Raw resources.
  /**
   * Assuming {@link EnvoyProtoDataTest#convertNode} passes, perform a minimal check,
      grpcServerRule.getServiceRegistry().addService(CSDS_SERVICE_MINIMAL);
      assertThat(genericXdsConfigRds.getXdsConfig()).isEqualTo(RAW_ROUTE_CONFIGURATION);
    @Test

      assertThat(responses).hasSize(1);
    @Nullable
      return ImmutableMap.of();
        Any.pack(RouteConfiguration.newBuilder().setName(RDS_RESOURCE).build());
    private static final String CDS_RESOURCE = "cluster.googleapis.com";
      assertThat(genericXdsConfigLds.getXdsConfig()).isEqualTo(RAW_LISTENER);
        assertThat(e.getStatus().getDescription()).isEqualTo("Unexpected internal error");
          .isEqualTo(ClientResourceStatus.ACKED);
import io.grpc.stub.StreamObserver;
        public XdsClient returnObject(Object object) {
      assertThat(genericXdsConfigCds.getXdsConfig()).isEqualTo(RAW_CLUSTER);

    }
  private static final BootstrapInfo BOOTSTRAP_INFO = BootstrapInfo.builder()


    private static final ClientStatusRequest REQUEST = ClientStatusRequest.getDefaultInstance();
    }
        clientScopes.add(clientConfig.getClientScope());
      assertThat(clientConfig.getClientScope()).isEmpty();
  private static final XdsResourceType<?> CDS = XdsClusterResource.getInstance();
    }
          .isEqualTo(ClientResourceStatus.REQUESTED);
          csdsAsyncStub.streamClientStatus(responseObserver);
      requestObserver.onCompleted();
   */
        @Override
import com.google.common.collect.ImmutableMap;
      StreamRecorder<ClientStatusResponse> responseObserver = StreamRecorder.create();

      verifyClientConfigNode(clientConfig);
      assertThat(CsdsService.metadataStatusToClientStatus(ResourceMetadataStatus.DOES_NOT_EXIST))

import io.grpc.xds.client.XdsResourceType;
      XdsClient throwingXdsClient = new FakeXdsClient() {

import org.junit.Test;
}
      }
      requestObserver.onError(new StatusRuntimeException(Status.DATA_LOSS));

    @Test
/** Unit tests for {@link CsdsService}. */
import io.grpc.internal.testing.StreamRecorder;
            Thread.currentThread().interrupt();

      List<ClientStatusResponse> responses = responseObserver.getValues();
      verifyClientConfigNode(clientConfig);
 * you may not use this file except in compliance with the License.

      return BOOTSTRAP_INFO;
      assertThat(genericXdsConfigRds.getClientStatus()).isEqualTo(ClientResourceStatus.ACKED);
import com.google.common.util.concurrent.Futures;
            return null;
    private static final ResourceMetadata METADATA_ACKED_CDS = ResourceMetadata
    }
  private static Map<String, GenericXdsConfig> mapConfigDumps(ClientConfig config) {
      csdsStub = ClientStatusDiscoveryServiceGrpc
        @Override
    public void multipleXdsClients() {
      grpcServerRule.getServiceRegistry().addService(CSDS_SERVICE_MINIMAL);
        Any.pack(Cluster.newBuilder().setName(CDS_RESOURCE).build());
          .newBlockingStub(grpcServerRule.getChannel())

      verifyResponse(csdsStub.fetchClientStatus(REQUEST));
      assertThat(CsdsService.metadataStatusToClientStatus(ResourceMetadataStatus.REQUESTED))
      CsdsService csdsService =
    public void fetchClientConfig_unexpectedException() {
 */
      verifyClientConfigNode(clientConfig);
import io.grpc.InsecureChannelCredentials;
 * Unless required by applicable law or agreed to in writing, software

          return new ImmutableMap.Builder<XdsResourceType<?>, Map<String, ResourceMetadata>>()
    public ObjectPool<XdsClient> get(String target) {
      assertThat(response.getConfigCount()).isEqualTo(1);
import com.google.common.util.concurrent.MoreExecutors;
    /** Until XdsClient successfully initialized, expect response to be empty. */
import io.envoyproxy.envoy.config.route.v3.RouteConfiguration;
  private static final String SERVER_URI = "trafficdirector.googleapis.com";

      StreamObserver<ClientStatusRequest> requestObserver =


      assertThat(responseObserver.getError()).isNotNull();
              getSubscribedResourcesMetadataSnapshot() {
      // The deadline is needed to prevent CsdsService#handleRequest mutation tests from hanging,
      assertThat(responses).hasSize(1);
          return null;
      assertThat(status.getDescription()).isEqualTo("node_matchers not supported");
  @RunWith(JUnit4.class)
      StreamObserver<ClientStatusRequest> requestObserver =
      assertThat(targets).containsExactly("target1", "target2");
      .build();
              if (!calledOnce) {
    public void streamClientStatus_onClientError() {
      xdsConfigMap.put(genericXdsConfig.getTypeUrl(), genericXdsConfig);
        assertThat(e.getStatus().getCode()).isEqualTo(Code.INTERNAL);
        Any.pack(Listener.newBuilder().setName(LDS_RESOURCE).build());
      // RDS.
      verifyRequestInvalidResponseStatus(Status.fromThrowable(responseObserver.getError()));
 * limitations under the License.
          }, MoreExecutors.directExecutor());
      assertThat(response).isEqualTo(ClientStatusResponse.getDefaultInstance());
  public static class MetadataToProtoTests {
      ClientConfig clientConfig = response.getConfig(0);
      } catch (StatusRuntimeException e) {
import org.junit.Before;
      FakeXdsClient xdsClient2 = new FakeXdsClient();
  private static final XdsResourceType<?> LDS = XdsListenerResource.getInstance();
      if (xdsClient != null) {
        fail("Should've failed, got response: " + response);
      assertThat(genericXdsConfigEds.getVersionInfo()).isEqualTo(VERSION_ACK_EDS);

 * See the License for the specific language governing permissions and
          .isEqualTo(ClientResourceStatus.DOES_NOT_EXIST);
    }
      verifyResponse(responses.get(2));
        verifyRequestInvalidResponseStatus(e.getStatus());

      List<String> clientScopes = new ArrayList<>();
    }
    @Rule public final GrpcServerRule grpcServerRule = new GrpcServerRule().directExecutor();
      FakeXdsClientPoolFactory factory = new FakeXdsClientPoolFactory(clientMap);

import io.envoyproxy.envoy.service.status.v3.ClientStatusRequest;
    List<GenericXdsConfig> xdsConfigList = config.getGenericXdsConfigsList();
    assertThat(node).isEqualTo(BOOTSTRAP_NODE.toEnvoyProtoNode());

      clientMap.put("target1", xdsClient1);

            getSubscribedResourcesMetadata() {
              .put(EDS, ImmutableMap.of("subscribedResourceName.EDS", METADATA_ACKED_EDS))
    private static final String VERSION_ACK_LDS = "42";
      EnvoyProtoData.Node.newBuilder().setId(NODE_ID).build();
    return xdsConfigMap;
    /** ClientStatusResponse contains valid ClientConfig with the correct shape. */
    @Override

  @RunWith(JUnit4.class)
        assertThat(e.getStatus().getDescription()).isEqualTo("Thread interrupted");
      }
    private static final String EDS_RESOURCE = "cluster-load-assignment.googleapis.com";
      this.xdsClientMap.putAll(xdsClientMap);
      List<ClientStatusResponse> responses = responseObserver.getValues();
      GenericXdsConfig genericXdsConfigRds = configDumps.get(RDS.typeUrl());

        }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.envoyproxy.envoy.admin.v3.ClientResourceStatus;
        fail("Should've failed, got response: " + response);
            public ObjectPool<XdsClient> get(String target) {
    private void verifyResponse(ClientStatusResponse response) {
    }
          .isEqualTo(ClientResourceStatus.TIMEOUT);

import io.grpc.xds.client.Bootstrapper.ServerInfo;
import java.util.Map;

        public ListenableFuture<Map<XdsResourceType<?>, Map<String, ResourceMetadata>>>

    @Test
      XdsClient throwingXdsClient = new FakeXdsClient() {
      isOldStyle = false;
    }
        xdsClientMap.put("", xdsClient);
    }
                calledOnce = true;
        assertThat(clientConfig.getGenericXdsConfigsList()).isEmpty();
    }

        ClientStatusResponse response = csdsStub.fetchClientStatus(REQUEST);

  private static class FakeXdsClient extends XdsClient {
    /** Interrupted exceptions translated to Status.Code.ABORTED. */
    }
      assertThat(responses.get(0)).isEqualTo(ClientStatusResponse.getDefaultInstance());
    public void fetchClientConfig_happyPath() {
        .newResourceMetadataAcked(RAW_ROUTE_CONFIGURATION, VERSION_ACK_RDS, NANOS_LAST_UPDATE);
        new CsdsService(new FakeXdsClientPoolFactory(XDS_CLIENT_NO_RESOURCES));
    }
      requestObserver.onCompleted();
      // because true->false return mutation prevents fetchClientStatus from completing the request.
import io.grpc.xds.client.XdsClient.ResourceMetadata.ResourceMetadataStatus;

 *
              .put(RDS, ImmutableMap.of("subscribedResourceName.RDS", METADATA_ACKED_RDS))
    }
    private static final String VERSION_ACK_RDS = "38";
        throws InterruptedException {
            @Nullable
import com.google.protobuf.Any;
    public void fetchClientConfig_xdsClientPoolNotInitialized() {
import org.junit.experimental.runners.Enclosed;
    }
      GenericXdsConfig genericXdsConfigCds = configDumps.get(CDS.typeUrl());
      assertThat(genericXdsConfigCds.getClientStatus()).isEqualTo(ClientResourceStatus.ACKED);
      }
        public XdsClient getObject() {
  }
/*
          csdsAsyncStub.streamClientStatus(responseObserver);
      throw new UnsupportedOperationException("Should not be called");
    }
    }
    @Test
import io.grpc.internal.ObjectPool;
        Any.pack(ClusterLoadAssignment.newBuilder().setClusterName(EDS_RESOURCE).build());
              // xDS client not ready on the first call, then becomes ready.
    private FakeXdsClientPoolFactory(Map<String,XdsClient> xdsClientMap) {
    public void streamClientStatus_happyPath() {
            getSubscribedResourcesMetadataSnapshot() {
    @Test
      GenericXdsConfig genericXdsConfigLds = configDumps.get(LDS.typeUrl());
    @Override
              .put(LDS, ImmutableMap.of("subscribedResourceName.LDS", METADATA_ACKED_LDS))
    public BootstrapInfo getBootstrapInfo() {
  }
      // Minimal verification to confirm that the data/metadata XdsClient provides,
 * You may obtain a copy of the License at
          CsdsService.getClientConfigForXdsClient(XDS_CLIENT_NO_RESOURCES, FAKE_CLIENT_SCOPE);
      assertThat(CsdsService.metadataStatusToClientStatus(ResourceMetadataStatus.ACKED))
      assertThat(CsdsService.metadataStatusToClientStatus(ResourceMetadataStatus.NACKED))

        }
  private static final XdsResourceType<?> RDS = XdsRouteConfigureResource.getInstance();
      Map<String, XdsClient> clientMap = new HashMap<>();

import java.util.List;
        verifyClientConfigNode(clientConfig);
        @Override
import io.grpc.xds.client.XdsClient.ResourceMetadata;
      } catch (StatusRuntimeException e) {
      isOldStyle = true;
      try {
    protected Map<XdsResourceType<?>, Map<String, ResourceMetadata>>
      // LDS.
    private static final Any RAW_CLUSTER_LOAD_ASSIGNMENT =
      Collection<String> targets = verifyMultiResponse(responses.get(0), 2);
import io.envoyproxy.envoy.config.listener.v3.Listener;
  private static final XdsResourceType<?> EDS = XdsEndpointResource.getInstance();
import org.junit.Rule;
          .addService(new CsdsService(new FakeXdsClientPoolFactory(throwingXdsClient)));
import java.util.Collection;
      assertThat(genericXdsConfigLds.getClientStatus()).isEqualTo(ClientResourceStatus.ACKED);
import io.grpc.StatusRuntimeException;


    private static final Any RAW_LISTENER =
    public void fetchClientConfig_interruptedException() {

import com.google.common.util.concurrent.ListenableFuture;

      grpcServerRule.getServiceRegistry().addService(CsdsService.newInstance());
import org.junit.runners.JUnit4;
    }
      assertThat(xdsConfigMap).doesNotContainKey(genericXdsConfig.getTypeUrl());
    @Override
      ClientStatusResponse response = csdsStub.fetchClientStatus(REQUEST);
          .addService(new CsdsService(new FakeXdsClientPoolFactory(throwingXdsClient)));
      assertThat(clientConfig.getGenericXdsConfigsList()).isEmpty();
      return clientScopes;

      GenericXdsConfig genericXdsConfigEds = configDumps.get(EDS.typeUrl());
        }
import io.grpc.xds.client.XdsClient;
          csdsAsyncStub.streamClientStatus(responseObserver);
      return Futures.immediateFuture(getSubscribedResourcesMetadata());
      grpcServerRule.getServiceRegistry().addService(CSDS_SERVICE_MINIMAL);

import java.util.HashMap;
    public List<String> getTargets() {
import java.util.ArrayList;
        .newResourceMetadataAcked(RAW_LISTENER, VERSION_ACK_LDS, NANOS_LAST_UPDATE);
import io.envoyproxy.envoy.service.status.v3.ClientConfig;
      return new ObjectPool<XdsClient>() {
    }

import org.junit.runner.RunWith;
import io.grpc.Deadline;
    private FakeXdsClientPoolFactory(@Nullable XdsClient xdsClient) {
    public ObjectPool<XdsClient> getOrCreate(
      assertThat(clientConfig.getGenericXdsConfigsList()).isEmpty();
      assertThat(status.getCode()).isEqualTo(Code.INVALID_ARGUMENT);
              .buildOrThrow();
        assertThat(Thread.interrupted()).isEqualTo(true);
    public ListenableFuture<Map<XdsResourceType<?>, Map<String, ResourceMetadata>>>
    private boolean isOldStyle;
    }
      StreamRecorder<ClientStatusResponse> responseObserver = StreamRecorder.create();
          return xdsClientMap.get(targetToUse);
              .put(CDS, ImmutableMap.of("subscribedResourceName.CDS", METADATA_ACKED_CDS))
              }
          .withDeadline(Deadline.after(30, TimeUnit.SECONDS));
      assertThat(configDumps.keySet())
        assertThat(e.getStatus().getCode()).isEqualTo(Code.ABORTED);
        // Clean the test thread interrupt.
        fail("Should've failed, got response: " + response);
      StreamObserver<ClientStatusRequest> requestObserver =

    }
        getSubscribedResourcesMetadataSnapshot() {

      assertThat(clientConfig.getClientScope()).isEqualTo(FAKE_CLIENT_SCOPE);
  }
      requestObserver.onNext(REQUEST);
          .isEqualTo(ClientResourceStatus.NACKED);
              } else {
        ClientStatusResponse response = csdsStub.fetchClientStatus(REQUEST_INVALID);
      try {
    for (GenericXdsConfig genericXdsConfig : xdsConfigList) {
    public void getClientConfigForXdsClient_noSubscribedResources() throws InterruptedException {
    private static final ResourceMetadata METADATA_ACKED_EDS = ResourceMetadata
      assertThat(genericXdsConfigCds.getVersionInfo()).isEqualTo(VERSION_ACK_CDS);
import io.grpc.MetricRecorder;
        @Override
import java.util.concurrent.TimeUnit;
      FakeXdsClient fakeXdsClient = new FakeXdsClient() {
    assertThat(node.getId()).isEqualTo(NODE_ID);
import io.grpc.xds.client.EnvoyProtoDataTest;
    Map<String, GenericXdsConfig> xdsConfigMap = new HashMap<>();
      requestObserver.onNext(REQUEST);
      clientMap.put("target2", xdsClient2);

import io.grpc.testing.GrpcServerRule;
      };
      grpcServerRule.getServiceRegistry().addService(CSDS_SERVICE_MINIMAL);
    private ClientStatusDiscoveryServiceGrpc.ClientStatusDiscoveryServiceBlockingStub csdsStub;
    private static final String VERSION_ACK_CDS = "51";
      // CDS.
import io.grpc.xds.client.Bootstrapper.BootstrapInfo;
      try {
import io.grpc.xds.client.EnvoyProtoData;


package io.grpc.xds;
      "projects/42/networks/default/nodes/5c85b298-6f5b-4722-b74a-f7d1f0ccf5ad";
    public void fetchClientConfig_invalidArgument() {
  private static final EnvoyProtoData.Node BOOTSTRAP_NODE =
      assertThat(responseObserver.getError()).isNull();
  private static final FakeXdsClient XDS_CLIENT_NO_RESOURCES = new FakeXdsClient();
      ClientConfig clientConfig =
import io.envoyproxy.envoy.service.status.v3.ClientConfig.GenericXdsConfig;
    public void getClientConfigForXdsClient_subscribedResourcesToGenericXdsConfig()
        @Override
        ClientStatusRequest.newBuilder().addNodeMatchers(NodeMatcher.getDefaultInstance()).build();
    }
        }

    }
  }
        ClientStatusResponse response = csdsStub.fetchClientStatus(REQUEST);

    @Override
      .node(BOOTSTRAP_NODE)

      verifyResponse(responses.get(0));
      Map<String, GenericXdsConfig> configDumps = mapConfigDumps(clientConfig);
      assertThat(genericXdsConfigRds.getVersionInfo()).isEqualTo(VERSION_ACK_RDS);
      grpcServerRule.getServiceRegistry().addService(csdsService);
import io.envoyproxy.envoy.config.cluster.v3.Cluster;
      responseObserver.onCompleted();
        getSubscribedResourcesMetadata() {
          });
    private static final String VERSION_ACK_EDS = "29";
    public void streamClientStatus_requestInvalid() {
      assertThat(genericXdsConfigLds.getVersionInfo()).isEqualTo(VERSION_ACK_LDS);
      // RDS.
    private static final ResourceMetadata METADATA_ACKED_RDS = ResourceMetadata
      verifyResponse(responses.get(1));
      } catch (StatusRuntimeException e) {
    private ClientStatusDiscoveryServiceGrpc.ClientStatusDiscoveryServiceStub csdsAsyncStub;
    @Before
import io.envoyproxy.envoy.config.core.v3.Node;
      requestObserver.onNext(REQUEST);
    @Test
        }
            @Override
  private static void verifyClientConfigNode(ClientConfig clientConfig) {
    @Test
    private static final String RDS_RESOURCE = "route-configuration.googleapis.com";
        ClientConfig clientConfig = response.getConfig(i);
      csdsAsyncStub = ClientStatusDiscoveryServiceGrpc.newStub(grpcServerRule.getChannel());
 * Licensed under the Apache License, Version 2.0 (the "License");
      assertThat(genericXdsConfigLds.getName()).isEqualTo("subscribedResourceName.LDS");
          return Futures.submit(() -> {
    private final Map<String, XdsClient> xdsClientMap = new HashMap<>();
      .servers(ImmutableList.of(
        public ListenableFuture<Map<XdsResourceType<?>, Map<String, ResourceMetadata>>>
      assertThat(CsdsService.metadataStatusToClientStatus(ResourceMetadataStatus.UNKNOWN))



import static org.junit.Assert.fail;
public class CsdsServiceTest {
    @Test
          new CsdsService(new FakeXdsClientPoolFactory(XDS_CLIENT_NO_RESOURCES) {
      grpcServerRule.getServiceRegistry()
   * just verify the node itself is the one we expect.
      }
          csdsAsyncStub.streamClientStatus(responseObserver);
      grpcServerRule.getServiceRegistry()
    private static final long NANOS_LAST_UPDATE = 1577923199_606042047L;
    }
    private static final CsdsService CSDS_SERVICE_MINIMAL =
      String targetToUse = isOldStyle ? "" : target;
  public static final String FAKE_CLIENT_SCOPE = "fake";
 * distributed under the License is distributed on an "AS IS" BASIS,
      assertThat(responses).hasSize(3);
        .newResourceMetadataAcked(RAW_CLUSTER_LOAD_ASSIGNMENT, VERSION_ACK_EDS, NANOS_LAST_UPDATE);
        protected Map<XdsResourceType<?>, Map<String, ResourceMetadata>>
      // Hack to prevent the interrupted exception from propagating through to the client stub.
      CsdsService csdsService = new CsdsService(factory);
    Node node = clientConfig.getNode();

          return Futures.immediateFailedFuture(
      List<ClientStatusResponse> responses = responseObserver.getValues();

            }
    @Test
  public static class ServiceTests {
      assertThat(CsdsService.metadataStatusToClientStatus(ResourceMetadataStatus.TIMEOUT))
import com.google.common.collect.ImmutableList;
          .isEqualTo(ClientResourceStatus.UNKNOWN);
    public void metadataStatusToClientStatus() {
      // The following calls return ClientConfig's successfully.
    @Test
    private static final Any RAW_ROUTE_CONFIGURATION =

import io.grpc.Status.Code;

    @Override
          FAKE_CLIENT_SCOPE);
      requestObserver.onNext(REQUEST);
      FakeXdsClient xdsClient1 = new FakeXdsClient();
      grpcServerRule.getServiceRegistry().addService(csdsService);
import static com.google.common.truth.Truth.assertThat;

      };
      assertThat(xdsConfigCount).isEqualTo(4);
import io.envoyproxy.envoy.config.endpoint.v3.ClusterLoadAssignment;
      assertThat(clientConfig.getClientScope()).isEqualTo(FAKE_CLIENT_SCOPE);
    @Test
 *
import io.envoyproxy.envoy.service.status.v3.ClientStatusDiscoveryServiceGrpc;
      StreamRecorder<ClientStatusResponse> responseObserver = StreamRecorder.create();
      // Server quietly closes its side.
      List<ClientStatusResponse> responses = responseObserver.getValues();
      grpcServerRule.getChannel().getState(true);
      requestObserver.onNext(REQUEST);
  }
import io.grpc.Status;
  private static final String NODE_ID =
          .containsExactly(LDS.typeUrl(), RDS.typeUrl(), CDS.typeUrl(), EDS.typeUrl());

import io.envoyproxy.envoy.service.status.v3.ClientStatusResponse;
      for (int i = 0; i < numExpected; i++) {
    @Test

@RunWith(Enclosed.class)

    // Test metadata: resource acknowledged state, per resource type.


          ServerInfo.create(SERVER_URI, InsecureChannelCredentials.create())))
      ClientConfig clientConfig = CsdsService.getClientConfigForXdsClient(fakeXdsClient,
      assertThat(genericXdsConfigEds.getXdsConfig()).isEqualTo(RAW_CLUSTER_LOAD_ASSIGNMENT);
      return new ArrayList<>(xdsClientMap.keySet());
            boolean calledOnce;
 * Copyright 2021 The gRPC Authors
      assertThat(response.getConfigCount()).isEqualTo(numExpected);
      requestObserver.onNext(REQUEST);
 *     http://www.apache.org/licenses/LICENSE-2.0
      requestObserver.onCompleted();
  }
    }
