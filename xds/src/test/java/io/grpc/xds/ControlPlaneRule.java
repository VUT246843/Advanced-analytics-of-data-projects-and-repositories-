  private static final String HTTP_CONNECTION_MANAGER_TYPE_URL =
            .setName(rdsName)
   */
  }
        .build();
  }

   */
    setRdsConfig(RDS_NAME, routeConfiguration);
    FilterChain filterChain = FilterChain.newBuilder()
    } catch (Exception e) {
                .build()).build();
  /**
                .setNonForwardingAction(NonForwardingAction.newBuilder().build())
import io.grpc.InsecureServerCredentials;
    serverHostName = "test-server";
  void setEdsConfig(ClusterLoadAssignment clusterLoadAssignment) {
        .build();
  static ClusterLoadAssignment buildClusterLoadAssignment(
    this.serverHostName = serverHostName;
      } catch (InterruptedException e) {
        .setLoadBalancingWeight(UInt32Value.of(10))
  /**
    return ImmutableMap.of(
    }
  void setRdsConfig(RouteConfiguration routeConfiguration) {
      controlPlaneService = new XdsTestControlPlaneService();
        .build();
                Route.newBuilder()
    return controlPlaneService;
  @Override protected void starting(Description description) {
  private static final String RDS_NAME = "route-config.googleapis.com";
import io.envoyproxy.envoy.config.route.v3.VirtualHost;
                                                    String clusterName) {
        ImmutableMap.<String, Message>of(edsName, clusterLoadAssignment));

 */
  }
  }
  static Listener buildServerListener() {
   * Builds a new client listener.
 * Starts a control plane server and sets up the test to use it. Initialized with a default
                .setMatch(
import java.io.IOException;
   */


import java.util.logging.Level;
        .addFilterChains(filterChain)
import io.envoyproxy.envoy.config.route.v3.RouteMatch;
  private XdsTestLoadReportingService loadReportingService;
            .addRoutes(
        .addService(controlPlaneService)
  private static final String SERVER_LISTENER_TEMPLATE_NO_REPLACEMENT =
import static io.grpc.xds.XdsTestControlPlaneService.ADS_TYPE_URL_EDS;
 * Licensed under the Apache License, Version 2.0 (the "License");
      getServer().shutdownNow();
import io.envoyproxy.envoy.config.core.v3.HealthStatus;
  void setCdsConfig(Cluster cluster) {
  private Server server;

        .addDomains("*")
  }
    io.envoyproxy.envoy.config.listener.v3.Filter filter = Filter.newBuilder()

            Any.pack(Router.newBuilder().build()))
  static RouteConfiguration buildRouteConfiguration(String authority, String rdsName,
  }
                    .build())).build();
      createAndStartXdsServer();
  }

                        serverHostName, clientListener));
import io.envoyproxy.envoy.config.endpoint.v3.LocalityLbEndpoints;
                .setEdsConfig(
 *
 *
   * Returns the test control plane service interface.
                ),
    }
        .setTrafficDirection(TrafficDirection.INBOUND)

  private XdsTestControlPlaneService controlPlaneService;
      }
    return buildClusterLoadAssignment(hostAddress, endpointHostname, port, EDS_NAME);
        .setClusterName(edsName)
    return buildRouteConfiguration(authority, RDS_NAME, CLUSTER_NAME);
   * Then creates a new server in the same way as {@link #starting(Description)} and starts it.
 * You may obtain a copy of the License at
    if (getServer() != null && !getServer().isTerminated()) {
  private XdsNameResolverProvider nameResolverProvider;
      try {
    HttpFilter routerFilter = HttpFilter.newBuilder()
            .setRds(
import io.envoyproxy.envoy.config.listener.v3.FilterChainMatch;
  /**
import com.google.protobuf.Message;

    try {
    return Listener.newBuilder()

            .addAllHttpFilters(Collections.singletonList(httpFilter))

  void setEdsConfig(String edsName, ClusterLoadAssignment clusterLoadAssignment) {
      } catch (InterruptedException e) {
                            .setAutoHostRewrite(BoolValue.newBuilder().setValue(true).build())
import io.envoyproxy.envoy.extensions.filters.network.http_connection_manager.v3.Rds;

    nameResolverProvider = XdsNameResolverProvider.createForTest(SCHEME,
      port = server.getPort();
                Rds.newBuilder()
import io.envoyproxy.envoy.config.route.v3.RouteAction;
  }
import com.google.common.collect.Lists;
        .addService(loadReportingService)
  }
import io.envoyproxy.envoy.config.core.v3.SocketAddress;

                        .build())
    Address address = Address.newBuilder()
    return ClusterLoadAssignment.newBuilder()
            Route.newBuilder()

        defaultBootstrapOverride());
        .setName(SERVER_LISTENER_TEMPLATE_NO_REPLACEMENT)
            )
                    RouteMatch.newBuilder().setPrefix("/").build())
/*
   */
    HttpFilter httpFilter = HttpFilter.newBuilder()
        .setName("virtual-host-0")
import com.google.protobuf.Any;
import io.envoyproxy.envoy.config.route.v3.RouteConfiguration;
        .setName(clusterName)
    this.port = 0;
import io.envoyproxy.envoy.extensions.filters.http.router.v3.Router;
   */
    getService().setXdsConfig(ADS_TYPE_URL_LDS,
                        .setAddress(address).setHostname(endpointHostname).build())
                "server_features", Lists.newArrayList("xds_v3", "trusted_xds_server")
import org.junit.rules.TestWatcher;
    getService().setXdsConfig(ADS_TYPE_URL_RDS, ImmutableMap.of(rdsName, routeConfiguration));

import static io.grpc.xds.XdsTestControlPlaneService.ADS_TYPE_URL_CDS;
    io.envoyproxy.envoy.config.route.v3.VirtualHost virtualHost = vhBuilder.build();
  static ClusterLoadAssignment buildClusterLoadAssignment(
import io.envoyproxy.envoy.config.listener.v3.Listener;

            Any.pack(
                "channel_creds", Collections.singletonList(
   * Builds a new default RDS configuration.
            LbEndpoint.newBuilder()

        if (!server.awaitTermination(5, TimeUnit.SECONDS)) {
            "cluster", "cluster0"),
    );

    }
                "server_uri", "localhost:" + server.getPort(),
    setCdsConfig(CLUSTER_NAME, cluster);
        .addFilters(filter)
  }

        "xds_servers", Collections.singletonList(
    getService().setXdsConfig(ADS_TYPE_URL_CDS,
  static Listener buildClientListener(String name, String rdsName) {

        .setIsOptional(true)
import java.util.concurrent.TimeUnit;
          logger.log(Level.SEVERE, "Timed out waiting for server shutdown");

                    .addAllHttpFilters(Collections.singletonList(routerFilter))
          String hostAddress, String endpointHostname, int port, String edsName) {
        if (!getServer().awaitTermination(5, TimeUnit.SECONDS)) {
        }
import io.envoyproxy.envoy.config.cluster.v3.Cluster;
  /**
/**
  }
  static Cluster buildCluster() {
        HTTP_CONNECTION_MANAGER_TYPE_URL)).build();
        .setSocketAddress(
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.NameResolverRegistry;
        .build();
    server = Grpc.newServerBuilderForPort(port, InsecureServerCredentials.create())
    if (server != null) {
   */
                            .setAds(AggregatedConfigSource.getDefaultInstance())))

 * Unless required by applicable law or agreed to in writing, software
        .setApiListener(apiListener).build();
import static io.grpc.xds.XdsTestControlPlaneService.ADS_TYPE_URL_LDS;
  public void restartXdsServer() {
  public ControlPlaneRule setServerHostName(String serverHostName) {
        ),
        io.envoyproxy.envoy.config.route.v3.VirtualHost.newBuilder()
   */
          logger.log(Level.SEVERE, "Timed out waiting for server shutdown");
    // Start the control plane server.
import java.util.UUID;
        .build();
        "node", ImmutableMap.of(
        .addRoutes(
}
import io.envoyproxy.envoy.config.core.v3.TrafficDirection;
  /**
   * Builds a new default EDS configuration.
import io.envoyproxy.envoy.config.listener.v3.ApiListener;
  /**
            SocketAddress.newBuilder().setAddress(hostAddress).setPortValue(port).build()).build();
        .start();
  public void setRdsConfig(String rdsName, RouteConfiguration routeConfiguration) {
  }
 * configuration, but also provides methods for updating the configuration.
  @Override protected void finished(Description description) {
  public ControlPlaneRule() {
  }
        .setName("terminal-filter")
  private static final String CLUSTER_NAME = "cluster0";
                    ConfigSource.newBuilder()
  }
        .setType(Cluster.DiscoveryType.EDS)
 * Copyright 2022 The gRPC Authors
      server.shutdownNow();
  void setLdsConfig(Listener serverListener, Listener clientListener) {
        .setName("network-filter-0")
    return buildClientListener(name, RDS_NAME);
            ImmutableMap.of(
import io.envoyproxy.envoy.config.core.v3.AggregatedConfigSource;
    // Configure and register an xDS name resolver so that gRPC knows how to connect to the server.
                .setEndpoint(
        .setEdsClusterConfig(
import java.util.logging.Logger;
                    .setMatch(
        .addLbEndpoints(
                        RouteAction.newBuilder().setCluster(clusterName)
    io.envoyproxy.envoy.config.route.v3.VirtualHost.Builder vhBuilder =
  private void createAndStartXdsServer() throws IOException {
    FilterChainMatch filterChainMatch = FilterChainMatch.newBuilder()

    RouteConfiguration routeConfig = RouteConfiguration.newBuilder()

package io.grpc.xds;
import io.envoyproxy.envoy.config.endpoint.v3.LbEndpoint;
        .setSocketAddress(SocketAddress.newBuilder().setAddress("0.0.0.0").setPortValue(0))
    VirtualHost virtualHost = io.envoyproxy.envoy.config.route.v3.VirtualHost.newBuilder()
    ApiListener apiListener = ApiListener.newBuilder().setApiListener(Any.pack(
        .setTypedConfig(
    return RouteConfiguration.newBuilder().setName(rdsName).addVirtualHosts(virtualHost).build();

                    .setRouteConfigName(rdsName)
public class ControlPlaneRule extends TestWatcher {
  }
        ImmutableMap.of(SERVER_LISTENER_TEMPLATE_NO_REPLACEMENT, serverListener,
   */
  }
    Address address = Address.newBuilder()
  }

   * Will shutdown existing server if needed.
 *
        "server_listener_resource_name_template", SERVER_LISTENER_TEMPLATE_NO_REPLACEMENT
   */
import java.util.Collections;
        .build();
    return buildCluster(CLUSTER_NAME, EDS_NAME);
    LocalityLbEndpoints endpoints = LocalityLbEndpoints.newBuilder()
  static RouteConfiguration buildRouteConfiguration(String authority) {
  public Map<String, ?> defaultBootstrapOverride() {
import io.envoyproxy.envoy.config.route.v3.Route;
  public Server getServer() {
import java.util.Map;
    getService().setXdsConfig(ADS_TYPE_URL_EDS,
        .build();
   * Builds a new default CDS configuration.
            Cluster.EdsClusterConfig.newBuilder()
        .addEndpoints(endpoints)
    }
        .build();
  public XdsTestControlPlaneService getService() {
        .setIsOptional(true)

    setEdsConfig(EDS_NAME, clusterLoadAssignment);
      "grpc/server?udpa.resource.listening_address=";
    return server;

                HttpConnectionManager.newBuilder()
import io.envoyproxy.envoy.config.listener.v3.FilterChain;
            .HttpConnectionManager.newBuilder()

  private static final Logger logger = Logger.getLogger(ControlPlaneRule.class.getName());
        .build();
                        ConfigSource.newBuilder()
 * limitations under the License.
        .setName("filter-chain-0")
  }
      createAndStartXdsServer();
    return Listener.newBuilder()
        .setTypedConfig(
    return Cluster.newBuilder()
import io.envoyproxy.envoy.config.core.v3.ConfigSource;
        io.envoyproxy.envoy.extensions.filters.network.http_connection_manager.v3
        ImmutableMap.<String, Message>of(clusterName, cluster));
    return this;
import io.envoyproxy.envoy.config.endpoint.v3.Endpoint;
  /**
import io.envoyproxy.envoy.config.endpoint.v3.ClusterLoadAssignment;
   * For test purpose, use boostrapOverride to programmatically provide bootstrap info.

    } catch (Exception e) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
      "type.googleapis.com/envoy.extensions.filters.network.http_connection_manager.v3"
import io.envoyproxy.envoy.config.route.v3.NonForwardingAction;

  /**
      loadReportingService = new XdsTestLoadReportingService();

import com.google.protobuf.BoolValue;
                    .setConfigSource(
      throw new AssertionError("unable to start the control plane server", e);
        .setFilterChainMatch(filterChainMatch)
          String hostAddress, String endpointHostname, int port) {
  private static final String SCHEME = "test-xds";

                        RouteMatch.newBuilder().setPrefix("/").build())
    }
        .setSourceType(FilterChainMatch.ConnectionSourceType.ANY)
        .setName("terminal-filter")
                        .setAds(AggregatedConfigSource.newBuilder().build())
        .addVirtualHosts(virtualHost)
                .build())
 * See the License for the specific language governing permissions and
                    .setRouteConfig(routeConfig)
      throw new AssertionError("unable to restart the control plane server", e);
 */
    if (port == 0) {
  private static final String EDS_NAME = "eds-service-0";
    try {
import com.google.common.collect.ImmutableMap;
                            .build()));
 *     http://www.apache.org/licenses/LICENSE-2.0
        .setAddress(address)
import io.envoyproxy.envoy.config.listener.v3.Filter;
 * you may not use this file except in compliance with the License.
                    .setRoute(
                    ImmutableMap.of("type", "insecure")
import static io.grpc.xds.XdsTestControlPlaneService.ADS_TYPE_URL_RDS;
   * Builds a new server listener.
        .setPriority(0)
        throw new AssertionError("unable to shut down control plane server", e);
import com.google.protobuf.UInt32Value;
  }
  }
        throw new AssertionError("unable to shut down control plane server", e);
import org.junit.runner.Description;
  private String serverHostName;
      try {
                .setHealthStatus(HealthStatus.HEALTHY)
    NameResolverRegistry.getDefaultRegistry().register(nameResolverProvider);

        .setLbPolicy(Cluster.LbPolicy.ROUND_ROBIN)
import io.envoyproxy.envoy.extensions.filters.network.http_connection_manager.v3.HttpFilter;
          + ".HttpConnectionManager";
            "id", UUID.randomUUID().toString(),
  }
import io.envoyproxy.envoy.config.core.v3.Address;
  void setCdsConfig(String clusterName, Cluster cluster) {
        .build()


  private int port; // Only change from 0 to actual port used in the server.
import io.envoyproxy.envoy.extensions.filters.network.http_connection_manager.v3.HttpConnectionManager;
                .build()).build();
  }
  /**
  }
import io.grpc.Grpc;
            .addDomains(authority)
   * Returns the server instance.
  static Listener buildClientListener(String name) {
  }
        }
      }
        .setTypedConfig(Any.pack(Router.newBuilder().build()))
  static Cluster buildCluster(String clusterName, String edsName) {
    NameResolverRegistry.getDefaultRegistry().deregister(nameResolverProvider);
            .build(),

        .setName(name)
import io.grpc.Server;
                    Endpoint.newBuilder()
                .setServiceName(edsName)
