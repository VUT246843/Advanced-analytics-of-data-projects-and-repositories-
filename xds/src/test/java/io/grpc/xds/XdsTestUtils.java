  }
        ApiListener.newBuilder().setApiListener(Any.pack(
        "127.0.0.11", ENDPOINT_PORT, 0, true, ENDPOINT_HOSTNAME, ImmutableMap.of());
        .setName("terminal-filter")
        ENDPOINT_PORT);
              .addAllClusters(clusters)
    XdsRouteConfigureResource.RdsUpdate rdsUpdate =
            HTTP_CONNECTION_MANAGER_TYPE_URL));
  static Cluster buildAggCluster(String name, List<String> childNames) {
    LbEndpoint lbEndpoint = LbEndpoint.create(
    Map<String, Message> clusterMap = new HashMap<>();
    RouteConfiguration routeConfiguration =
  public static XdsClient createXdsClient(
        ImmutableMap.of(SERVER_LISTENER, serverListener, serverName, clientListener));
      Collections.sort(actual);
    private LrsRequestMatcher(List<String[]> clusterNames) {
import com.google.common.base.Splitter;
        buildRouteConfiguration(serverName, rdsName, clusterName);
    Cluster.Builder builder = Cluster.newBuilder().setName(rootName).setClusterType(type);

    // Need to create endpoints to create locality endpoints map to create edsUpdate
import io.envoyproxy.envoy.config.endpoint.v3.ClusterLoadAssignment;
                .build(),
  }
        0L, RDS_NAME, Collections.singletonList(routerFilterConfig));
    };

      clusterMap.put(clusterName, cluster);
    ClusterLoadAssignment clusterLoadAssignment = ControlPlaneRule.buildClusterLoadAssignment(
      expected = new ArrayList<>();
    }
  }
    @Override
    Listener clientListener = ControlPlaneRule.buildClientListener(serverName, rdsName);
            new CancellationListener() {
    Cluster cluster = builder.build();
package io.grpc.xds;
              public void cancelled(Context context) {
import static org.mockito.Mockito.inOrder;
import io.grpc.StatusOr;
    builder.setLbPolicy(Cluster.LbPolicy.ROUND_ROBIN);
    if (clusterMap.containsKey(rootName)) {
/*
      XdsClientMetricReporter xdsClientMetricReporter) {
import io.envoyproxy.envoy.config.endpoint.v3.ClusterStats;
    return Listener.newBuilder()
    Cluster.Builder builder = Cluster.newBuilder().setName(clusterName).setClusterType(type);
  static Map<Locality, LocalityLbEndpoints> createMinimalLbEndpointsMap(String serverAddress) {
      }
      }
                                          Queue<LrsRpcCall> loadReportCalls) {
    // Need to create EdsUpdate to create CdsUpdate to create XdsClusterConfig for builder
                           int endpointPort) {
      for (String[] pair : clusterNames) {
import io.grpc.xds.client.Bootstrapper;
    }
      XdsTransportFactory xdsTransportFactory,
            .setName(XdsClusterResource.AGGREGATE_CLUSTER_TYPE_NAME)
    return builder.build();
    ClusterConfig rootConfig = ClusterConfig.newBuilder().addAllClusters(children).build();
import java.io.IOException;
    return CommonBootstrapperTestUtils.createXdsClient(
 * See the License for the specific language governing permissions and
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.envoyproxy.envoy.extensions.filters.network.http_connection_manager.v3.HttpFilter;
    service.setXdsConfig(ADS_TYPE_URL_EDS,
    private final List<String> expected;
      List<String> serverUris,
    XdsConfig.XdsConfigBuilder builder = new XdsConfig.XdsConfigBuilder();
                lrsEnded.set(true);
    if (errors.size() != expectedMessages.size()) {
      clusterMap.put(child, childCluster);
    return createXdsClient(
        Context.current().addListener(
 *
import io.envoyproxy.envoy.service.load_stats.v3.LoadReportingServiceGrpc;
      edsMap.put(edsName, clusterLoadAssignment);
        @SuppressWarnings("unchecked")

      this.requestObserver = requestObserver;
    for (int i = 0; i < errors.size(); i++) {
}

  static final String EDS_NAME = "eds-service-0";

        buildRouteConfiguration(serverHostName, RDS_NAME, CLUSTER_NAME);
    }
            .build();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Copyright 2024 The gRPC Authors

              }
import io.envoyproxy.envoy.service.load_stats.v3.LoadStatsResponse;
    XdsClusterResource.CdsUpdate cdsUpdate = XdsClusterResource.CdsUpdate.forEds(
 *
      FakeClock fakeClock) {
    List<String> errors = Splitter.on('\n').splitToList(errorDetail.getMessage());
                                                    String clusterName) {

    builder.setLbPolicy(Cluster.LbPolicy.ROUND_ROBIN);
  static RouteConfiguration buildRouteConfiguration(String authority, String rdsName,
        Cluster.CustomClusterType.newBuilder()

    Map<Locality, LocalityLbEndpoints> lbEndpointsMap = new HashMap<>();
      return actual.equals(expected);
    // Take advantage of knowing that there is only 1 virtual host in the route configuration
  static void setAdsConfig(XdsTestControlPlaneService service, String serverName) {
        ImmutableMap.<String, Message>of(edsName, clusterLoadAssignment));

import org.mockito.InOrder;
    Filter.NamedFilterConfig routerFilterConfig = new Filter.NamedFilterConfig(
                             String... clusterNames) {
        new XdsClientMetricReporter() {});
import io.grpc.xds.client.CommonBootstrapperTestUtils;
    for (String clusterName : clusterNames) {
    service.setXdsConfig(ADS_TYPE_URL_CDS, clusterMap);
            io.envoyproxy.envoy.extensions.filters.network.http_connection_manager.v3
  public static XdsClient createXdsClient(
import com.google.common.collect.ImmutableMap;

              .build();
    XdsConfig.XdsClusterConfig clusterConfig = new XdsConfig.XdsClusterConfig(
import java.util.Map;
          StreamObserver<LoadStatsResponse> responseObserver) {
    VirtualHost virtualHost = rdsUpdate.virtualHosts.get(0);
    }
        .setRoute(rdsUpdate)

      }
   */
import io.grpc.internal.ExponentialBackoffPolicy;
      }
                           String clusterName, String edsName, String endpointHostname,
    for (String child : children) {
        LrsRpcCall call = new LrsRpcCall(requestObserver, responseObserver);
    HttpConnectionManager httpConnectionManager = HttpConnectionManager.forRdsName(
      Collections.sort(expected);

    Map<Locality, LocalityLbEndpoints> lbEndpointsMap = new HashMap<>();
                .setRouteConfig(
import static io.grpc.xds.XdsTestControlPlaneService.ADS_TYPE_URL_CDS;

      String edsName = getEdsNameForCluster(clusterName);
    }
      responseObserver.onNext(response);
        .setVirtualHost(virtualHost)

              @Override
      edsMap.put(getEdsNameForCluster(child), clusterLoadAssignment);
  @SuppressWarnings("unchecked")
    }

  }

import static com.google.common.truth.Truth.assertThat;
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.stub.StreamObserver;
    Cluster.Builder builder =
import com.google.common.collect.ImmutableList;
        EDS_NAME, lbEndpointsMap, Collections.emptyList());
    setAdsConfig(service, serverName, RDS_NAME, CLUSTER_NAME, EDS_NAME, ENDPOINT_HOSTNAME,
  }
        CommonBootstrapperTestUtils.buildBootStrap(serverUris),
    service.setXdsConfig(ADS_TYPE_URL_CDS, ImmutableMap.<String, Message>of(clusterName, cluster));
    return lbEndpointsMap;
          new ExponentialBackoffPolicy.Provider(),
      inOrder = inOrder(requestObserver);
      ClusterLoadAssignment clusterLoadAssignment = ControlPlaneRule.buildClusterLoadAssignment(
      "type.googleapis.com/envoy.extensions.filters.network.http_connection_manager.v3"
  static void addAggregateToExistingConfig(XdsTestControlPlaneService service, String rootName,
      "td.googleapis.com", InsecureChannelCredentials.create(), false, true, false, false);
import io.envoyproxy.envoy.config.listener.v3.ApiListener;
      return false;

  static void addEdsClusters(Map<String, Message> clusterMap, Map<String, Message> edsMap,
    for (String child : children) {
        .addCluster(CLUSTER_NAME, StatusOr.fromValue(clusterConfig));

  public static final int ENDPOINT_PORT = 1234;
  static boolean matchErrorDetail(
            .setName(XdsClusterResource.AGGREGATE_CLUSTER_TYPE_NAME)
      Bootstrapper.BootstrapInfo bootstrapInfo,
  static final String SERVER_LISTENER = "grpc/server?udpa.resource.listening_address=";


                    buildRouteConfiguration(serverName, rdsName, clusterName))
    if (expectedCode != errorDetail.getCode()) {
    HttpFilter
      Cluster cluster = ControlPlaneRule.buildCluster(clusterName, edsName);
            }, MoreExecutors.directExecutor());
  static class LrsRequestMatcher implements ArgumentMatcher<LoadStatsRequest> {
    lbEndpointsMap.put(
 *
          "127.0.0.16", ENDPOINT_HOSTNAME, ENDPOINT_PORT, getEdsNameForCluster(child));
      return false;
      Cluster childCluster = ControlPlaneRule.buildCluster(child, getEdsNameForCluster(child));
    for (String child : children) {
            .setName(XdsClusterResource.AGGREGATE_CLUSTER_TYPE_NAME)
        .build();
import io.envoyproxy.envoy.extensions.filters.http.router.v3.Router;

   * Matches a {@link LoadStatsRequest} containing a collection of {@link ClusterStats} with
import io.grpc.internal.JsonParser;
    return true;
      }
        + "{ \"childPolicy\" : [{\"round_robin\" : {}}]}}";
    ClusterConfig rootConfig = ClusterConfig.newBuilder().addAllClusters(childNames).build();
                .HttpConnectionManager.newBuilder()

    return ControlPlaneRule.buildRouteConfiguration(authority, rdsName, clusterName);
import java.util.List;
            .setTypedConfig(Any.pack(rootConfig))

      ClusterLoadAssignment clusterLoadAssignment = ControlPlaneRule.buildClusterLoadAssignment(

              .setLoadReportingInterval(Durations.fromNanos(loadReportIntervalNano))
    XdsResourceType.Args args = new XdsResourceType.Args(
        EMPTY_BOOTSTRAPPER_SERVER_INFO, "0", "0", null, null, null);
    service.setXdsConfig(ADS_TYPE_URL_LDS,
        .setApiListener(clientListenerBuilder.build()).build();
          "127.0.0.15", ENDPOINT_HOSTNAME, ENDPOINT_PORT, getEdsNameForCluster(child));
 * limitations under the License.
          bootstrapInfo,
import com.google.protobuf.Message;
    Cluster cluster = builder.build();
    ApiListener.Builder clientListenerBuilder =
  static final String CLUSTER_NAME = "cluster0";
  static final String RDS_NAME = "route-config.googleapis.com";
    return new LoadReportingServiceGrpc.LoadReportingServiceImplBase() {
    public boolean matches(LoadStatsRequest argument) {

 * you may not use this file except in compliance with the License.
        assertThat(lrsEnded.get()).isTrue();
      public StreamObserver<LoadStatsRequest> streamLoadStats(
        LocalityLbEndpoints.create(ImmutableList.of(lbEndpoint), 10, 0, ImmutableMap.of()));
    private final InOrder inOrder;
            .build();
import io.envoyproxy.envoy.service.load_stats.v3.LoadStatsRequest;

  }
  static XdsConfig getDefaultXdsConfig(String serverHostName)
  static ImmutableMap<String, ?> getWrrLbConfigAsMap() throws IOException {
  private static final Logger log = Logger.getLogger(XdsTestUtils.class.getName());

import java.util.Queue;
  static String getEdsNameForCluster(String clusterName) {
    }

        .setListener(ldsUpdate)
      clusterMap.put(child, childCluster);
      XdsTransportFactory xdsTransportFactory,
    LbEndpoint lbEndpoint = LbEndpoint.create(
import io.grpc.Context.CancellationListener;
                .addAllHttpFilters(Collections.singletonList(httpFilter))
import static io.grpc.xds.XdsTestControlPlaneService.ADS_TYPE_URL_RDS;
 * Unless required by applicable law or agreed to in writing, software
    private final StreamObserver<LoadStatsRequest> requestObserver;
import static io.grpc.xds.XdsTestControlPlaneService.ADS_TYPE_URL_EDS;
  static void setAdsConfig(XdsTestControlPlaneService service, String serverName, String rdsName,
  /**
    ClusterConfig rootConfig = ClusterConfig.newBuilder().addAllClusters(children).build();
        .setName(serverName)
        CLUSTER_NAME, cdsUpdate, new EndpointConfig(StatusOr.fromValue(edsUpdate)));
import static io.grpc.xds.XdsTestControlPlaneService.ADS_TYPE_URL_LDS;

  }
import com.google.protobuf.util.Durations;
 */
    }
      throw new IllegalArgumentException("Root cluster " + rootName + " already exists");

import static org.mockito.Mockito.mock;
    protected void sendResponse(List<String> clusters, long loadReportIntervalNano) {
        XdsListenerResource.LdsUpdate.forApiListener(httpConnectionManager);
        serverName, endpointHostname, endpointPort));
    private LrsRpcCall(StreamObserver<LoadStatsRequest> requestObserver,
      Cluster childCluster = ControlPlaneRule.buildCluster(child, getEdsNameForCluster(child));
    Map<String, Message> clusterMap = new HashMap<>(service.getCurrentConfig(ADS_TYPE_URL_CDS));
        Cluster.CustomClusterType.newBuilder()
      ClusterLoadAssignment clusterLoadAssignment = ControlPlaneRule.buildClusterLoadAssignment(

  static class LrsRpcCall  {

    RouteConfiguration routeConfig =
                         StreamObserver<LoadStatsResponse> responseObserver) {
import java.util.Collections;
import com.google.common.util.concurrent.MoreExecutors;
        serverAddress, ENDPOINT_PORT, 0, true, ENDPOINT_HOSTNAME, ImmutableMap.of());
    XdsEndpointResource.EdsUpdate edsUpdate = new XdsEndpointResource.EdsUpdate(

import io.grpc.internal.FakeClock;
import java.util.concurrent.atomic.AtomicBoolean;


            .setTypedConfig(Any.pack(rootConfig))
        .lbPolicyConfig(getWrrLbConfigAsMap()).build();
        .setTypedConfig(Any.pack(Router.newBuilder().build()))
import io.grpc.BindableService;
 * You may obtain a copy of the License at
    protected void verifyNextReportClusters(List<String[]> clusters) {
        return requestObserver;
    }
import io.grpc.InsecureChannelCredentials;
import io.grpc.xds.Endpoints.LbEndpoint;
import java.util.logging.Level;
    clusterMap.put(clusterName, cluster);
import io.grpc.xds.client.XdsTransportFactory;
import com.google.protobuf.Any;
        Cluster.CustomClusterType.newBuilder()
    service.setXdsConfig(ADS_TYPE_URL_RDS, ImmutableMap.of(rdsName, routeConfig));;
        lrsEnded.set(false);
    private final StreamObserver<LoadStatsResponse> responseObserver;
      Bootstrapper.ServerInfo.create(

  static final String HTTP_CONNECTION_MANAGER_TYPE_URL =
          "127.0.0.13", ENDPOINT_HOSTNAME, ENDPOINT_PORT, edsName);
          xdsClientMetricReporter);
import org.mockito.ArgumentMatcher;
  }
    String lbConfigStr = "{\"wrr_locality_experimental\" : "
    assertThat(rdsUpdate.virtualHosts).hasSize(1);
  }

    XdsListenerResource.LdsUpdate ldsUpdate =
import io.grpc.xds.XdsConfig.XdsClusterConfig.EndpointConfig;
    }

  }
    Cluster.CustomClusterType type =
  }
    clusterMap.put(rootName, cluster);
import io.envoyproxy.envoy.config.listener.v3.Listener;
      if (clusterMap.containsKey(child)) {
import java.util.HashMap;
    service.setXdsConfig(ADS_TYPE_URL_CDS, clusterMap);
          MessagePrinter.INSTANCE,
  public static final String ENDPOINT_HOSTNAME = "data-host";
    Cluster cluster = builder.build();
  static final Bootstrapper.ServerInfo EMPTY_BOOTSTRAPPER_SERVER_INFO =
  }

    Listener serverListener = ControlPlaneRule.buildServerListener();
      FakeClock fakeClock,
   * the same list of clusterName:clusterServiceName pair.
import java.util.logging.Logger;
      com.google.rpc.Status errorDetail, int expectedCode, List<String> expectedMessages) {
import io.grpc.xds.client.XdsResourceType;
      if (edsMap.containsKey(getEdsNameForCluster(child))) {

                                           List<String> children) {
        httpFilter = HttpFilter.newBuilder()
    builder.setLbPolicy(Cluster.LbPolicy.ROUND_ROBIN);
    return "eds_" + clusterName;
        Cluster.newBuilder().setName(name).setClusterType(type);
      edsMap.put(getEdsNameForCluster(child), clusterLoadAssignment);
        XdsRouteConfigureResource.getInstance().doParse(args, routeConfiguration);
          fakeClock,
          LoadStatsResponse.newBuilder()
        .setIsOptional(true)
import io.grpc.Context;
        fakeClock,

        continue;
  }
        continue;
    Cluster.CustomClusterType type =
  static BindableService createLrsService(AtomicBoolean lrsEnded,
        StreamObserver<LoadStatsRequest> requestObserver = mock(StreamObserver.class);
        loadReportCalls.offer(call);
        expected.add(pair[0] + ":" + (pair[1] == null ? "" : pair[1]));
      inOrder.verify(requestObserver).onNext(argThat(new LrsRequestMatcher(clusters)));
        LocalityLbEndpoints.create(ImmutableList.of(lbEndpoint), 10, 0, ImmutableMap.of()));
      this.responseObserver = responseObserver;

        xdsTransportFactory,
        Locality.create("", "", ""),
import io.grpc.xds.client.XdsClient;

  static void setAggregateCdsConfig(XdsTestControlPlaneService service, String serverName,
  }
public class XdsTestUtils {
      if (!errors.get(i).startsWith(expectedMessages.get(i))) {
        CLUSTER_NAME, EDS_NAME, null, null, null, null, false, null)
    return cluster;
    log.log(Level.FINE, String.format("Set ADS config for %s with address %s:%d",
    Map<String, Message> edsMap = new HashMap<>();

import io.grpc.xds.client.XdsClientMetricReporter;
    service.setXdsConfig(ADS_TYPE_URL_EDS, edsMap);
    service.setXdsConfig(ADS_TYPE_URL_EDS, edsMap);
            .setTypedConfig(Any.pack(rootConfig))
import io.envoyproxy.envoy.extensions.clusters.aggregate.v3.ClusterConfig;

    builder
        "127.0.0.11", endpointHostname, endpointPort, edsName);
    Cluster cluster = ControlPlaneRule.buildCluster(clusterName, edsName);
import io.grpc.xds.Endpoints.LocalityLbEndpoints;
    for (String child : children) {
 * Licensed under the Apache License, Version 2.0 (the "License");
      List<String> actual = new ArrayList<>();
      throws XdsResourceType.ResourceInvalidException, IOException {
    }
        Locality.create("", "", ""),
  }
      @Override
    lbEndpointsMap.put(
      for (ClusterStats clusterStats : argument.getClusterStatsList()) {
import io.envoyproxy.envoy.config.route.v3.RouteConfiguration;
        "terminal-filter", RouterFilter.ROUTER_CONFIG);
    }
  static Listener buildInlineClientListener(String rdsName, String clusterName, String serverName) {
  }
      }
  }
    Map<String, Message> edsMap = new HashMap<>(service.getCurrentConfig(ADS_TYPE_URL_EDS));
import static org.mockito.ArgumentMatchers.argThat;
      LoadStatsResponse response =

        return false;
import java.util.ArrayList;
    }
  }
  /** Calls {@link CommonBootstrapperTestUtils#createXdsClient} with gRPC-specific values. */

        actual.add(clusterStats.getClusterName() + ":" + clusterStats.getClusterServiceName());

          xdsTransportFactory,
                                    String clusterName, List<String> children) {

import io.envoyproxy.envoy.config.cluster.v3.Cluster;
    }
          + ".HttpConnectionManager";
            .build();

import io.grpc.xds.client.Locality;
    return ImmutableMap.copyOf((Map<String, ?>) JsonParser.parse(lbConfigStr));
    Cluster.CustomClusterType type =
