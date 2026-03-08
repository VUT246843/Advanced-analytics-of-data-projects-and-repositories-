        channel);
    SimpleRequest request = SimpleRequest.getDefaultInstance();
import org.junit.runners.JUnit4;
            .build())
      @Override
import io.grpc.ManagedChannel;
 * you may not use this file except in compliance with the License.
    SimpleRequest request = SimpleRequest.getDefaultInstance();
   */
  public DataPlaneRule dataPlane = new DataPlaneRule(controlPlane);
          Metadata.Key.of("foo", Metadata.ASCII_STRING_MARSHALLER))).isEqualTo("bar");

import io.envoyproxy.envoy.config.route.v3.RouteConfiguration;
          channel);
          .addDomains("test-server")
        public void start(ClientCall.Listener<RespT> responseListener, Metadata headers) {
      assertEquals(goldenResponse, blockingStub.unaryRpc(request));
              edsInetSocketAddress.getHostName(), "", edsInetSocketAddress.getPort(),
 * see {@link DataPlaneRule}.
    // Check for errors when swapping route to cluster1
      SimpleResponse goldenResponse = SimpleResponse.newBuilder()
/*
import org.junit.runner.RunWith;
      controlPlane.setCdsConfig(
              LoadBalancingPolicy.newBuilder()
 * Copyright 2021 The gRPC Authors
            @Override
import io.envoyproxy.envoy.config.core.v3.Address;
import io.grpc.CallOptions;
      // Make sure we got back the header we configured the LB with.
                  .addPolicies(wrrLocalityPolicy)).build());
    };
        ImmutableMap.of(
 * Licensed under the Apache License, Version 2.0 (the "License");
            .build())
                              LbEndpoint.newBuilder().setEndpoint(
      SimpleRequest request = SimpleRequest.getDefaultInstance();
 * limitations under the License.
      InetSocketAddress serverAddress =
          .setResponseMessage("Hi, xDS! Authority= localhost:" + serverAddress.getPort())

import io.envoyproxy.envoy.config.endpoint.v3.ClusterLoadAssignment;
    // Start with route to cluster0
              "eds-service-0"),

      }
        channel);
      SimpleResponse goldenResponse = SimpleResponse.newBuilder()
  }
      System.clearProperty("GRPC_EXPERIMENTAL_XDS_AUTHORITY_REWRITE");
          }, headers);
              TypedStruct.newBuilder().setTypeUrl("type.googleapis.com/test.MetadataLoadBalancer")
        .build());
    for (int j = 0; j < 10; j++) {
      }
import com.github.xds.type.v3.TypedStruct;
 *
    SimpleResponse goldenResponse = SimpleResponse.newBuilder()
    class ClusterClientStreamTracer extends ClientStreamTracer {
    assertThat(tracer.usedCluster1).isFalse();
import io.envoyproxy.envoy.config.endpoint.v3.LbEndpoint;
import io.envoyproxy.envoy.config.cluster.v3.Cluster.LbPolicy;
 */
        .withInterceptors(tracerInterceptor);
                      .putFields("metadataValue", Value.newBuilder().setStringValue("bar").build()))
                                          SocketAddress.newBuilder()
 * be initialized in a certain order:
        .build();
import io.grpc.ClientStreamTracer;
      // Use the LoadBalancingPolicy to configure a custom LB that adds a header to server calls.
 * from the Data Plane, see {@link ControlPlaneRule}.
 * You may obtain a copy of the License at
    ManagedChannel channel = dataPlane.getManagedChannel();
import static org.junit.Assert.assertEquals;
        }
        .setName("route-config.googleapis.com")
          .addRoutes(Route.newBuilder()
  public void pingPong_metadataLoadBalancer() throws Exception {
        .addVirtualHosts(VirtualHost.newBuilder()
    SimpleServiceGrpc.SimpleServiceBlockingStub blockingStub = SimpleServiceGrpc.newBlockingStub(
 * 2) Set LDS and RDS config at the Control Plane. Get the bootstrap file from the Control
            .setMatch(RouteMatch.newBuilder().setPrefix("/").build())
 */
import com.google.protobuf.Any;
import org.junit.Test;
      }
          ControlPlaneRule.buildCluster().toBuilder().setLoadBalancingPolicy(
          (InetSocketAddress) dataPlane.getServer().getListenSockets().get(0);
          .addDomains("test-server")
import static io.grpc.xds.XdsTestControlPlaneService.ADS_TYPE_URL_EDS;
 *
          ControlPlaneRule.buildClusterLoadAssignment(
              .setLoadAssignment(
            @Override
  }
          .setTypedExtensionConfig(TypedExtensionConfig.newBuilder().setTypedConfig(
            }

      SimpleResponse goldenResponse = SimpleResponse.newBuilder()
          .build())
                  .build()))).build();
      SimpleServiceGrpc.SimpleServiceBlockingStub blockingStub = SimpleServiceGrpc.newBlockingStub(
import static io.grpc.xds.DataPlaneRule.ENDPOINT_HOST_NAME;
      ManagedChannel channel = dataPlane.getManagedChannel();

                  ClusterLoadAssignment.newBuilder().addEndpoints(
        .setResponseMessage("Hi, xDS! Authority= test-server")
              .setType(Cluster.DiscoveryType.LOGICAL_DNS)
              .build());
    } finally {


    System.setProperty("GRPC_EXPERIMENTAL_XDS_AUTHORITY_REWRITE", "true");
import io.envoyproxy.envoy.config.core.v3.SocketAddress;
import com.google.common.collect.ImmutableMap;
    assertEquals(goldenResponse, blockingStub.unaryRpc(request));
      SimpleServiceGrpc.SimpleServiceBlockingStub blockingStub = SimpleServiceGrpc.newBlockingStub(
 * 2) A test xDS server {@link XdsServerWrapper}, see {@link DataPlaneRule}.
          .build();
  @Test
                          LocalityLbEndpoints.newBuilder().addLbEndpoints(
  }
 * 1) Start the Control Plane server {@link XdsTestControlPlaneService}. After start the bootstrap
                  LoadBalancingPolicy.newBuilder().addPolicies(metadataLbPolicy)).build())))
            .setLbPolicy(LbPolicy.RING_HASH).build());
                                              .setAddress("localhost")
                                  Endpoint.newBuilder().setAddress(
          usedCluster1 = "cluster1".equals(value);
  private static class ResponseHeaderClientInterceptor implements ClientInterceptor {
  }
import io.envoyproxy.envoy.config.route.v3.Route;
          .build();
                      .build())
            "cluster1",
    InetSocketAddress edsInetSocketAddress
import io.envoyproxy.envoy.config.route.v3.VirtualHost;
    controlPlane.setCdsConfig(
      ResponseHeaderClientInterceptor responseHeaderInterceptor
          .build();
      return new SimpleForwardingClientCall<ReqT, RespT>(next.newCall(method, callOptions)) {

  public void changeClusterForRoute() throws Exception {
      public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
            ControlPlaneRule.buildCluster("cluster0", "eds-service-0"),
          .build())
    try {
      LoadBalancerRegistry.getDefaultRegistry().register(metadataLbProvider);
import io.envoyproxy.envoy.config.endpoint.v3.Endpoint;


        = (InetSocketAddress) dataPlane.getServer().getListenSockets().get(0);
import io.grpc.MethodDescriptor;
          TypedExtensionConfig.newBuilder().setTypedConfig(Any.pack(
 * Plane. Then start the test xDS client (requires EDS to do xDS name resolution).
          "eds-service-0",
    }
    ClientInterceptor tracerInterceptor = new ClientInterceptor() {

      assertThat(responseHeaderInterceptor.reponseHeaders.get(

            ControlPlaneRule.buildCluster("cluster1", "eds-service-1")));
 *     http://www.apache.org/licenses/LICENSE-2.0
          ClientStreamTracer.StreamInfo info, Metadata headers) {
              Any.pack(WrrLocality.newBuilder().setEndpointPickingPolicy(
      System.clearProperty("GRPC_EXPERIMENTAL_XDS_AUTHORITY_REWRITE");
            .setMatch(RouteMatch.newBuilder().setPrefix("/").build())
  public ControlPlaneRule controlPlane = new ControlPlaneRule();

              edsInetSocketAddress.getHostName(), "", edsInetSocketAddress.getPort(),
      boolean usedCluster1;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.testing.protobuf.SimpleRequest;
  }
package io.grpc.xds;
 * XdsTestControlPlaneService}. Test cases can inject xds configs to the control plane for testing.
}
        .setResponseMessage("Hi, xDS! Authority= test-server")
import io.envoyproxy.envoy.config.cluster.v3.LoadBalancingPolicy;
    MetadataLoadBalancerProvider metadataLbProvider = new MetadataLoadBalancerProvider();
        .build();
 *
 * Plane from 1). And then start the test xDS server (requires LDS/RDS and bootstrap file to start).

  @Test
import io.grpc.ForwardingClientCall.SimpleForwardingClientCall;
        .addVirtualHosts(VirtualHost.newBuilder()
  }
                                      Address.newBuilder().setSocketAddress(
          "eds-service-1",
          .build();
      LoadBalancerRegistry.getDefaultRegistry().deregister(metadataLbProvider);
import io.envoyproxy.envoy.config.route.v3.RouteAction;
  // cluster cluster:cluster1" race, if XdsNameResolver updates its ConfigSelector before
    assertThat(tracer.usedCluster1).isTrue();
import io.envoyproxy.envoy.config.cluster.v3.LoadBalancingPolicy.Policy;

        break;
import io.envoyproxy.envoy.config.cluster.v3.Cluster;
public class FakeControlPlaneXdsIntegrationTest {
 *
          .setResponseMessage("Hi, xDS! Authority= " + ENDPOINT_HOST_NAME)
      Policy metadataLbPolicy = Policy.newBuilder().setTypedExtensionConfig(
import io.grpc.ClientInterceptor;
    @Override
          dataPlane.getManagedChannel()).withInterceptors(responseHeaderInterceptor);
        ADS_TYPE_URL_EDS,
    SimpleRequest request = SimpleRequest.getDefaultInstance();
      ManagedChannel channel = dataPlane.getManagedChannel();
    assertEquals(goldenResponse, blockingStub.unaryRpc(request));
    ClientStreamTracer.Factory tracerFactory = new ClientStreamTracer.Factory() {
      assertEquals(goldenResponse, blockingStub.unaryRpc(request));
      assertEquals(goldenResponse, blockingStub.unaryRpc(request));
 * 3) Construct EDS config w/ test server address from 2). Set CDS and EDS Config at the Control
 * 1) A Control Plane {@link XdsTestControlPlaneService} accepts xds requests from multiple clients
  @Test
  // Captures response headers from the server.
import io.grpc.LoadBalancerRegistry;
        .build();
    SimpleServiceGrpc.SimpleServiceBlockingStub stub = SimpleServiceGrpc
 * <p>Test components:
import com.google.protobuf.Value;
          ControlPlaneRule.buildCluster().toBuilder()

        .setResponseMessage("Hi, xDS! Authority= test-server")

              "eds-service-1")));
        if ("grpc.lb.backend_service".equals(key)) {
    assertThat(stub.unaryRpc(request)).isEqualTo(goldenResponse);
import io.envoyproxy.envoy.extensions.load_balancing_policies.wrr_locality.v3.WrrLocality;
    controlPlane.setRdsConfig(RouteConfiguration.newBuilder()
            }
import io.grpc.Channel;
import io.grpc.testing.protobuf.SimpleResponse;
   * Basic test to make sure RING_HASH configuration works.

          = new ResponseHeaderClientInterceptor();
        ImmutableMap.of(
      @Override
        .newBlockingStub(dataPlane.getManagedChannel())
    } finally {
import io.grpc.ForwardingClientCallListener;
      };

  public void pingPong_ringHash() {
  // Try to trigger "UNAVAILABLE: CDS encountered error: unable to find available subchannel for
    SimpleServiceGrpc.SimpleServiceBlockingStub blockingStub = SimpleServiceGrpc.newBlockingStub(
        return next.newCall(method, callOptions.withStreamTracerFactory(tracerFactory));
    };
import static com.google.common.truth.Truth.assertThat;
 * 3) A test xDS client that uses a testing scheme {@link XdsNameResolverProvider#createForTest},
    ClusterClientStreamTracer tracer = new ClusterClientStreamTracer();
import io.grpc.testing.protobuf.SimpleServiceGrpc;
    controlPlane.getService().setXdsConfig(
    public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(MethodDescriptor<ReqT, RespT> method,
      public ClientStreamTracer newClientStreamTracer(
      SimpleServiceGrpc.SimpleServiceBlockingStub blockingStub = SimpleServiceGrpc.newBlockingStub(
          .addRoutes(Route.newBuilder()
    }
            protected ClientCall.Listener<RespT> delegate() {
                      .putFields("metadataKey", Value.newBuilder().setStringValue("foo").build())
import java.net.InetSocketAddress;
    }
                  .setValue(Struct.newBuilder()
    }
import static io.grpc.xds.XdsTestControlPlaneService.ADS_TYPE_URL_CDS;
        ADS_TYPE_URL_CDS,
    controlPlane.getService().setXdsConfig(
  /**
    controlPlane.setRdsConfig(RouteConfiguration.newBuilder()
      stub.unaryRpc(request);
    SimpleResponse goldenResponse = SimpleResponse.newBuilder()
    } finally {

                                              .setPortValue(serverAddress.getPort()))))))
          MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {
    SimpleResponse goldenResponse = SimpleResponse.newBuilder()
    try {

      // We add an interceptor to catch the response headers from the server.

  @Rule(order = 1)
          super.start(new ForwardingClientCallListener<RespT>() {
    ManagedChannel channel = dataPlane.getManagedChannel();
              return responseListener;
  }
          ControlPlaneRule.buildClusterLoadAssignment(
import org.junit.Rule;
import io.envoyproxy.envoy.config.route.v3.RouteMatch;
import io.grpc.ClientCall;

      @Override
  public void pingPong_logicalDns_authorityOverride() {
        ControlPlaneRule.buildCluster().toBuilder()
 * Unless required by applicable law or agreed to in writing, software
      Policy wrrLocalityPolicy = Policy.newBuilder()
    }
          .setResponseMessage("Hi, xDS! Authority= test-server")
              reponseHeaders = headers;
        .setName("route-config.googleapis.com")
  public void pingPong() throws Exception {
      SimpleRequest request = SimpleRequest.getDefaultInstance();
            "cluster0",

 * distributed under the License is distributed on an "AS IS" BASIS,
        CallOptions callOptions, Channel next) {
        }
        .build());
  @Rule(order = 0)
  @Test
 * Xds integration tests using a local control plane, implemented in {@link
          channel);
            .setRoute(RouteAction.newBuilder().setCluster("cluster1").build())
            .setRoute(RouteAction.newBuilder().setCluster("cluster0").build())
  @Test

 * information (w/ Control Plane's address) can be constructed for the Data Plane to initialize.
    try {
import io.envoyproxy.envoy.config.endpoint.v3.LocalityLbEndpoints;
      public void addOptionalLabel(String key, String value) {
import io.envoyproxy.envoy.config.core.v3.TypedExtensionConfig;
    System.setProperty("GRPC_EXPERIMENTAL_XDS_AUTHORITY_REWRITE", "true");

  // cluster_manager config.
  @Test
      controlPlane.setCdsConfig(
 * <p>The configuration dependency and ephemeral port allocation requires the components to
  public void pingPong_edsEndpoint_authorityOverride() throws Exception {
    }
      SimpleRequest request = SimpleRequest.getDefaultInstance();
import com.google.protobuf.Struct;
            public void onHeaders(Metadata headers) {
      if (tracer.usedCluster1) {
@RunWith(JUnit4.class)
 *
    Metadata reponseHeaders;
 * See the License for the specific language governing permissions and
import io.grpc.Metadata;
/**
      }
        @Override

        return tracer;
