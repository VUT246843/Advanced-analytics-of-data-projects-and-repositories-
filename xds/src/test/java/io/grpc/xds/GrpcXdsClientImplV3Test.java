      builder.setPolicy(policyBuilder);
        LrsRpcCall call = new LrsRpcCallV3(requestObserver, responseObserver);
      }
 * limitations under the License.
          status = HealthStatus.DRAINING;
      if (maxActiveFaults != null) {
    private final List<String> expected;
      LoadStatsResponse response =
    @Override
    };
          .addDomains("do not care")
import io.envoyproxy.envoy.config.endpoint.v3.LocalityLbEndpoints;
      LeastRequestLbConfig.Builder builder = LeastRequestLbConfig.newBuilder();
                  : TransportSocket.newBuilder()
  }
import java.util.List;
      this.errorMessages = errorMessages != null ? errorMessages : ImmutableList.<String>of();
    protected void sendResponse(
              .setVersionInfo(versionInfo)
                  .setNumerator(dropPerMillion)
      builder.setPriority(priority);
      for (int i = 0; i < num; i++) {
import io.envoyproxy.envoy.config.cluster.v3.Cluster;
import io.envoyproxy.envoy.config.route.v3.VirtualHost;
    private final StreamObserver<LoadStatsRequest> requestObserver;
    }
 */
    @Override
    @Override
    @Override
        filterChainsArray[i] = (FilterChain) filterChains[i];
        builder.setLeastRequestLbConfig((LeastRequestLbConfig) leastRequestLbConfig);
          StreamObserver<LoadStatsResponse> responseObserver) {
 *
              .setPriority(-1)
    public void onError(Throwable t) {
        @SuppressWarnings("unchecked")
    protected Message buildClusterLoadAssignmentInvalid(String cluster) {
  /**
    @Override
      // Ignore
import static org.mockito.Mockito.mock;
      .setResource(originalResource)
    protected FilterChain buildFilterChain(
      builder.setEdsClusterConfig(edsClusterConfigBuilder);
    protected Any buildWrappedResource(Any originalResource) {
    }
      builder.setLoadAssignment(
    protected Message buildListenerWithApiListenerInvalid(String name) {
        }
        } else {
/*
          node.toEnvoyProtoNode(), versionInfo, resources, type.typeUrl(), nonce,
import io.envoyproxy.envoy.config.core.v3.AggregatedConfigSource;
    }
                      Endpoint.newBuilder().setAddress(
      if (typedConfig != null) {
        delayBuilder.setPercentage(
          .setAddress(Address.getDefaultInstance())
                  .setPriority(RoutingPriority.HIGH)
        @Nullable Integer httpCode, @Nullable Integer abortRate) {
                  LbEndpoint.newBuilder().setEndpoint(
      // Ignore
      Collections.sort(expected);
    @Override
    protected Any buildHttpFaultTypedConfig(
  }
        loadReportCalls.offer(call);
import io.envoyproxy.envoy.config.core.v3.RoutingPriority;
import io.envoyproxy.envoy.service.load_stats.v3.LoadStatsResponse;
import io.envoyproxy.envoy.config.listener.v3.Filter;
                          HttpFilter.newBuilder()
          clusterName, lbPolicy, ringHashLbConfig, leastRequestLbConfig,
import io.envoyproxy.envoy.config.cluster.v3.CircuitBreakers;
          delayBuilder.setFixedDelay(Durations.fromNanos(delayNanos));
          .setName(name)
      }
          clusterName, lbPolicy, ringHashLbConfig, leastRequestLbConfig,
import io.grpc.Context;
    }
    private final String typeUrl;
        @Nullable Long delayNanos, @Nullable Integer delayRate, String upstreamCluster,
        @Nullable Message upstreamTlsContext, @Nullable Message circuitBreakers) {
        virtualHosts.add(virtualHost);
                .build();
import io.grpc.xds.client.EnvoyProtoData;


    }
                  .setHostname(endpointHostname))
  @Parameter
        int lbWeight, String endpointHostname) {

          break;
    @Override
   * Matches a {@link DiscoveryRequest} with the same node metadata, versionInfo, typeUrl,
      responseObserver.onCompleted();
                  Address.newBuilder().setSocketAddress(
            TransportSocket.newBuilder()
                lrsEnded.set(true);
          .setClusterName(cluster)
        builder.setAbort(abortBuilder);
    @Override
      return Listener.newBuilder()
          .setName("terminal")
import io.envoyproxy.envoy.config.listener.v3.Listener;
 * Tests for {@link XdsClientImpl} with protocol version v3.
      }
      return UpstreamTlsContext.newBuilder()
        StreamObserver<DiscoveryResponse> responseObserver) {
      this.responseObserver = responseObserver;
import io.envoyproxy.envoy.extensions.filters.network.http_connection_manager.v3.HttpConnectionManager;
      return Listener.newBuilder()
    public boolean matches(DiscoveryRequest argument) {
              @Override
    @Override
                        .setRoute(RouteAction.newBuilder().setCluster("do not care"))
    }
          .build());
      if (instanceName != null && certName != null) {
                      .addHttpFilters(

  protected MessageFactory createMessageFactory() {
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.UpstreamTlsContext;
                  .setMaxRequests(UInt32Value.newBuilder().setValue(highPriorityMaxRequests)))

    protected Message buildLbEndpoint(String address, int port, String healthStatus,
          .build();
import com.google.protobuf.util.Durations;
      return buildListenerWithApiListener(name, routeConfiguration, Arrays.asList(
    @Override
      return Listener.newBuilder()

            }, MoreExecutors.directExecutor());
      } else if (lbPolicy.equals("least_request_experimental")) {
    protected Message buildRouteConfigurationInvalid(String name) {
import org.junit.runners.Parameterized.Parameters;
import io.grpc.BindableService;
      ClusterConfig clusterConfig = ClusterConfig.newBuilder().addAllClusters(clusters).build();
    }
        assertThat(lrsEnded.get()).isTrue();
      this.versionInfo = versionInfo;
 */
              VirtualHost.newBuilder()
        expected.add(pair[0] + ":" + (pair[1] == null ? "" : pair[1]));
      return Any.pack(Resource.newBuilder()
import io.envoyproxy.envoy.config.cluster.v3.Cluster.DiscoveryType;

import io.envoyproxy.envoy.config.core.v3.SocketAddress;
        Route route =
      // Negative priority LocalityLbEndpoint.
      EdsClusterConfig.Builder edsClusterConfigBuilder = EdsClusterConfig.newBuilder();
      List<String> actual = new ArrayList<>();
      builder.setChoiceCount(UInt32Value.newBuilder().setValue(choiceCount));
    }
        builder.addLbEndpoints((LbEndpoint) lbEndpoint);
    protected Message buildUpstreamTlsContext(String instanceName, String certName) {
      return builder.build();
                  .setCaCertificateProviderInstance(CertificateProviderPluginInstance.newBuilder()
      return builder.build();
      }
        String typeUrl, String responseNonce, @Nullable Integer errorCode,
    @Nullable private final Integer errorCode;
    }
  }
import io.grpc.xds.client.XdsResourceType;
              .build();
    @Override
    protected void sendError(Throwable t) {
import io.envoyproxy.envoy.config.core.v3.Address;
    return new MessageFactoryV3();
      HttpConnectionManager.Builder hcmBuilder = HttpConnectionManager.newBuilder();
    @Override
                      .setName(transportSocketName)
      }
      if (!versionInfo.equals(argument.getVersionInfo())) {
      } else {
      return DropOverload.newBuilder()
      }
      Cluster.Builder builder = Cluster.newBuilder();
  }
        StreamObserver<DiscoveryRequest> requestObserver =
          .build();
        @Nullable Message upstreamTlsContext, String transportSocketName,
  @Override
        builder.setLbPolicy(LbPolicy.ROUND_ROBIN);
import io.envoyproxy.envoy.config.endpoint.v3.ClusterStats;

    private final String versionInfo;


    private final Set<String> resources;

          .setTypedConfig(
      this.errorCode = errorCode;
        XdsResourceType<?> type, List<Any> resources, String versionInfo, String nonce) {
          DiscoveryResponse.newBuilder()
              public void cancelled(Context context) {

import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CertificateProviderPluginInstance;
          .addAllRoutes((List<Route>) routes)
        builder.setLrsServer(
                .setName(transportSocketName)
      for (Message virtualHost : virtualHostList) {
      return builder.build();
   * response nonce and collection of resource names regardless of order.
    @Override

        adsEnded.set(false);
      if (errorCode != null
          .setLoadBalancingWeight(UInt32Value.of(lbWeight))
import io.grpc.Context.CancellationListener;
            VirtualHost.newBuilder()
    protected Message buildEdsCluster(String clusterName, @Nullable String edsServiceName,

    }
      return CircuitBreakers.newBuilder()
        builder.setLeastRequestLbConfig((LeastRequestLbConfig) leastRequestLbConfig);
          .build();
      } else {
import static org.mockito.Mockito.verify;
      for (Message localityLbEndpoints : localityLbEndpointsList) {
          .build();
                CertificateProviderPluginInstance.newBuilder().setInstanceName(instanceName)
      List<Route> routes = new ArrayList<>(num);
      return builder.build();
            mock(StreamObserver.class, delegatesTo(new MockStreamObserver()));
      for (Message dropOverload : dropOverloadList) {
import io.grpc.Status;
    protected List<Message> buildOpaqueVirtualHosts(int num) {
import java.util.Set;
          status = HealthStatus.UNRECOGNIZED;
      }
          .setTypedConfig(Any.pack(Router.newBuilder().build())).build();
    protected void sendCompleted() {

import java.util.ArrayList;
import org.junit.runners.Parameterized.Parameter;
                .setConfigSource(
  @Parameters(name = "ignoreResourceDeletion={0}")
          enableLrs, upstreamTlsContext, transportSocketName, circuitBreakers, outlierDetection);
                .setNumerator(delayRate).setDenominator(DenominatorType.MILLION));
          .setApiListener(ApiListener.newBuilder().setApiListener(FAILING_ANY))

import io.envoyproxy.envoy.extensions.filters.common.fault.v3.FaultDelay;
        Context.current().addListener(
        EnvoyProtoData.Node node, List<String> errorMessages) {
    protected Message buildTerminalFilter() {
  private static class LrsRpcCallV3 extends LrsRpcCall {
          .build();

import io.envoyproxy.envoy.config.core.v3.SelfConfigSource;
 * Licensed under the Apache License, Version 2.0 (the "License");
                               .setTypedConfig(Any.pack(Router.newBuilder().build())))
    protected Message buildCircuitBreakers(int highPriorityMaxRequests,
  }
    }
    protected Message buildLeastRequestLbConfig(int choiceCount) {
        builder.setHashFunction(HashFunction.XX_HASH);
          .putAllTypedPerFilterConfig(typedConfigMap)
    return new LoadReportingServiceImplBase() {
              ApiListener.newBuilder().setApiListener(Any.pack(
    @Override
import com.google.common.util.concurrent.MoreExecutors;
              Thresholds.newBuilder()
      return ClusterLoadAssignment.newBuilder()
          .addAllFilterChains(Arrays.asList(filterChainsArray))
import com.google.protobuf.Any;
      }
    private final Node node;
import io.envoyproxy.envoy.config.cluster.v3.Cluster.CustomClusterType;
    @Override
      return builder.build();
import static org.mockito.AdditionalAnswers.delegatesTo;
import io.envoyproxy.envoy.type.matcher.v3.RegexMatcher;
        Node node, String versionInfo, List<String> resources,
        return false;
  protected BindableService createLrsService() {
          .setAddress(Address.getDefaultInstance())
      builder.setMinimumRingSize(UInt64Value.newBuilder().setValue(minRingSize).build());

            new CancellationListener() {
      Collections.sort(actual);
      switch (healthStatus) {
import io.envoyproxy.envoy.extensions.filters.http.fault.v3.FaultAbort;
    @Override
      public StreamObserver<DiscoveryRequest> streamAggregatedResources(
    }
          abortBuilder.setHttpStatus(httpCode);
      return ((ServerCallStreamObserver)responseObserver).isReady();
    protected Message buildRouteConfiguration(String name, List<Message> virtualHostList) {
        List<String> downstreamNodes, @Nullable Integer maxActiveFaults, @Nullable Status status,
      DiscoveryResponse response =
    }
        builder.setRingHashLbConfig((RingHashLbConfig) ringHashLbConfig);
          FilterChainMatch.newBuilder().addAllApplicationProtocols(alpn).build();
      return VirtualHost.newBuilder()
      // when attempting to process SAFE_REGEX RouteMatch malformed safe regex pattern.
      if (routeConfig != null) {
import io.envoyproxy.envoy.extensions.filters.network.http_connection_manager.v3.Rds;
    private DiscoveryRpcCallV3(StreamObserver<DiscoveryRequest> requestObserver,
        builder.addVirtualHosts((VirtualHost) virtualHost);
        actual.add(clusterStats.getClusterName() + ":" + clusterStats.getClusterServiceName());
    @Override
              Endpoint.newBuilder().setAddress(
import io.envoyproxy.envoy.config.listener.v3.FilterChainMatch;

      }
      }
import static org.mockito.Mockito.verifyNoMoreInteractions;
      }
        @Nullable List<String> errorMessages) {
    @Override
                    Route.newBuilder()

    protected Listener buildListenerWithFilterChain(
    }
      this.resources = new HashSet<>(resources);
                .setSelf(SelfConfigSource.getDefaultInstance()));
      verify(requestObserver, Mockito.timeout(2000)).onNext(argThat(new DiscoveryRequestMatcher(
        case "draining":
    public void onCompleted() {
        return requestObserver;
          status = HealthStatus.DEGRADED;
    public String toString() {
import com.google.common.collect.ImmutableList;


      HttpFilter.Builder builder = HttpFilter.newBuilder().setName(name).setIsOptional(isOptional);
      builder.addAllDownstreamNodes(downstreamNodes);
              .setNonce(nonce)
    protected Message buildClusterInvalid(String name) {
      return Cluster.newBuilder().setName(name).build();
        edsClusterConfigBuilder.setServiceName(edsServiceName);
      responseObserver.onNext(response);
          .setName("do not care")
          .setApiListener(
      }
        Context.current().addListener(
            FractionalPercent.newBuilder()
        assertThat(adsEnded.get()).isTrue();  // ensure previous call was ended
      for (String[] pair : clusterNames) {
      builder.setType(DiscoveryType.LOGICAL_DNS);
      if (lbPolicy.equals("round_robin")) {
          .setApiListener(
        XdsResourceType<?> type, List<String> resources, String versionInfo, String nonce,
            Rds.newBuilder()
      } else if (lbPolicy.equals("ring_hash_experimental")) {

              Thresholds.newBuilder()
      return UpstreamTlsContext.newBuilder()
        List<? extends Message> routes, Map<String, Any> typedConfigMap) {
        @Nullable Message circuitBreakers, @Nullable Message outlierDetection) {
import io.envoyproxy.envoy.extensions.filters.http.router.v3.Router;
import io.grpc.stub.ServerCallStreamObserver;
        }
 * You may obtain a copy of the License at
    }
        return false;
    }
        @Nullable Message leastRequestLbConfig, boolean enableLrs,
                        .setAds(AggregatedConfigSource.getDefaultInstance())));
    private Cluster.Builder initClusterBuilder(String clusterName, String lbPolicy,
                .addDomains("do not care")
    }
    @Override
        hcmBuilder.setRds(
        hcmBuilder.setRouteConfig((RouteConfiguration) routeConfig);
      }
    protected Message buildRingHashLbConfig(String hashFunction, long minRingSize,

          final StreamObserver<DiscoveryResponse> responseObserver) {
          .setFilterChainMatch(filterChainMatch)
          + '}';

        builder.setRingHashLbConfig((RingHashLbConfig) ringHashLbConfig);
        if (status != null) {
          Code.INVALID_ARGUMENT_VALUE, errorMessages)));
import io.envoyproxy.envoy.type.v3.FractionalPercent;
    @Override
                  .setDenominator(DenominatorType.MILLION))
      for (int i = 0; i < filterChains.length; i++) {
      }
import io.envoyproxy.envoy.service.discovery.v3.DiscoveryRequest;
    @Override
import com.google.rpc.Code;
      if (edsServiceName != null) {
      }
        @Nullable Message ringHashLbConfig, @Nullable Message leastRequestLbConfig,
      // Invalid Path matcher: Pattern.compile() will throw PatternSyntaxException
  private static class DiscoveryRequestMatcher implements ArgumentMatcher<DiscoveryRequest> {
          .setTrafficDirection(TrafficDirection.INBOUND)
  private static class LrsRequestMatcher implements ArgumentMatcher<LoadStatsRequest> {
        builder.setLbPolicy(LbPolicy.LEAST_REQUEST);

    }
          .addAllFilters(Arrays.asList(filterArray))
              tlsContext == null
          node.toEnvoyProtoNode(), versionInfo, resources, type.typeUrl(), nonce, null, null)));
      return node.equals(argument.getNode());
      Cluster.Builder builder = initClusterBuilder(
    protected Message buildLocalityLbEndpoints(String region, String zone, String subZone,

    StreamObserver<DiscoveryRequest> requestObserver;
          .addEndpoints(LocalityLbEndpoints.newBuilder()
                .setTypedConfig(Any.pack(upstreamTlsContext)));
                .addRoutes(
      }
    }
  @Override
          break;
import org.mockito.InOrder;
          break;
          .setName(name)
    @Override
    @Override
   */
                  HttpConnectionManager.newBuilder()
        return false;
        @Nullable Message circuitBreakers, @Nullable Message outlierDetection) {
        int dnsHostPort, String lbPolicy, @Nullable Message ringHashLbConfig,
        if (delayNanos != null) {
      builder.setName(clusterName);
    @Override
import io.envoyproxy.envoy.extensions.filters.network.http_connection_manager.v3.HttpFilter;
      }
      if (upstreamTlsContext != null) {
}
      for (ClusterStats clusterStats : argument.getClusterStatsList()) {

      responseObserver.onNext(response);
      }
import org.mockito.verification.VerificationMode;
        commonTlsContextBuilder.setCombinedValidationContext(combined);
      for (int i = 0; i < filters.length; i++) {
  /** Parameterized test cases. */

          .build();
    };
      if (instanceName != null && certName != null) {
      return routes;

                  .setMaxRequests(UInt32Value.newBuilder().setValue(defaultPriorityMaxRequests)))

              .build();
      FilterChain[] filterChainsArray = new FilterChain[filterChains.length];

        builder.addEndpoints((LocalityLbEndpoints) localityLbEndpoints);
                      .setTypedConfig(Any.pack(Router.newBuilder().build())).build()
        resourceDiscoveryCalls.offer(call);
      edsClusterConfigBuilder.setEdsConfig(
      @Override
        builder.setTypedConfig(typedConfig);
      this.responseObserver = responseObserver;
                      .build())))
          + ", versionInfo='" + versionInfo + '\''
      }
      builder.setLoadBalancingWeight(UInt32Value.of(loadBalancingWeight));
                              .setConfigSource(
    @Override
        EnvoyProtoData.Node node, VerificationMode verificationMode) {
          abortBuilder.setHeaderAbort(HeaderAbort.newBuilder());
  private static class DiscoveryRpcCallV3 extends DiscoveryRpcCall {
import io.envoyproxy.envoy.config.endpoint.v3.Endpoint;
    }
        @Nullable String rdsName, @Nullable Message routeConfig, List<Message> httpFilters) {
    }
              .build();
        return false;
    return ignoreResourceDeletion;
  }
          CustomClusterType.newBuilder()
import io.envoyproxy.envoy.config.cluster.v3.Cluster.LbPolicy;
      return Listener.newBuilder()
                              .setRouteConfigName(rdsResourceName)

    @Override
  @Override
      ));

      if (!resources.equals(new HashSet<>(argument.getResourceNamesList()))) {
import io.envoyproxy.envoy.config.route.v3.RouteConfiguration;
    protected Message buildHttpFilter(String name, @Nullable Any typedConfig, boolean isOptional) {
import io.envoyproxy.envoy.config.cluster.v3.Cluster.RingHashLbConfig.HashFunction;
public class GrpcXdsClientImplV3Test extends GrpcXdsClientImplTestBase {
          .addFilterChains(FilterChain.getDefaultInstance())
                          .setMatch(RouteMatch.newBuilder()
      return builder.build();
          .build();
        abortBuilder.setPercentage(

    @Override
import io.grpc.xds.client.XdsClientImpl;
                  .setPriority(RoutingPriority.DEFAULT)
      List<Message> virtualHosts = new ArrayList<>(num);
      return Any.pack(Resource.newBuilder()
          .addFilterChains(FilterChain.getDefaultInstance())
    @Override
        String name, Message routeConfiguration, List<? extends Message> httpFilters) {
    @Override
import static org.mockito.ArgumentMatchers.argThat;
      }
                      .setName("terminal")
                                  .setAddress(dnsHostAddr).setPortValue(dnsHostPort)))))).build());
        FaultDelay.Builder delayBuilder = FaultDelay.newBuilder();
    }
    protected Message buildDropOverload(String category, int dropPerMillion) {
import io.envoyproxy.envoy.extensions.filters.common.fault.v3.FaultDelay.HeaderDelay;
        StreamObserver<LoadStatsResponse> responseObserver) {
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CertificateValidationContext;
          .addVirtualHosts(
        boolean enableLrs, @Nullable Message upstreamTlsContext, String transportSocketName,
    protected Message buildHttpConnectionManagerFilter(
      }
          ClusterLoadAssignment.newBuilder().addEndpoints(
    }
                      .addAllHttpFilters((List<HttpFilter>) httpFilters)
                              .setSafeRegex(RegexMatcher.newBuilder().setRegex("[z-a]")))))
import io.envoyproxy.envoy.config.route.v3.Route;

              .addAllResources(resources)
    protected Message buildNewUpstreamTlsContext(String instanceName, String certName) {
          .build();
            new CancellationListener() {
import io.envoyproxy.envoy.config.core.v3.Node;

import org.mockito.ArgumentMatcher;
import static org.mockito.Mockito.inOrder;
      return RouteConfiguration.newBuilder()
import io.envoyproxy.envoy.service.discovery.v3.Resource;
      return builder.build();
import io.envoyproxy.envoy.config.route.v3.RouteAction;
              .build();
    }
          .build();
      RingHashLbConfig.Builder builder = RingHashLbConfig.newBuilder();
    @Override
        List<String> alpn, Message tlsContext, String transportSocketName,
                      .build())))
  }
        @SuppressWarnings("unchecked")
            }, MoreExecutors.directExecutor());
import io.envoyproxy.envoy.config.endpoint.v3.ClusterLoadAssignment.Policy;
            Route.newBuilder()
          enableLrs, upstreamTlsContext, "envoy.transport_sockets.tls", circuitBreakers, null);

      CommonTlsContext.Builder commonTlsContextBuilder = CommonTlsContext.newBuilder();
                          Address.newBuilder().setSocketAddress(

      io.envoyproxy.envoy.config.core.v3.Address listenerAddress =
   * the same list of clusterName:clusterServiceName pair.
    protected void verifyRequest(
import io.envoyproxy.envoy.config.cluster.v3.CircuitBreakers.Thresholds;
import io.envoyproxy.envoy.config.core.v3.Locality;
      CustomClusterType type =
      HTTPFault.Builder builder = HTTPFault.newBuilder();
                  HttpConnectionManager.newBuilder()
          .build();
                  ? TransportSocket.getDefaultInstance()
    public boolean matches(LoadStatsRequest argument) {
    }
        builder.setDelay(delayBuilder);
        policyBuilder.addDropOverloads((DropOverload) dropOverload);
      responseObserver.onError(t);
   */
              LocalityLbEndpoints.newBuilder().addLbEndpoints(
          .setEndpoint(
                          .setRoute(RouteAction.newBuilder().setCluster("do not care"))
      return virtualHosts;
import io.envoyproxy.envoy.config.core.v3.TrafficDirection;
    private final StreamObserver<LoadStatsResponse> responseObserver;
    }
                      Route.newBuilder()
  public static Iterable<? extends Boolean> data() {
    @Override
        return false;
    @Override
      Cluster.Builder builder = initClusterBuilder(
import io.envoyproxy.envoy.service.load_stats.v3.LoadStatsRequest;
    private LrsRequestMatcher(List<String[]> clusterNames) {
              Any.pack(hcmBuilder.build(), "type.googleapis.com"))
        throw new AssertionError("Invalid hash function");
        case "healthy":
      }
    }
      }
    }
 *
      expected = new ArrayList<>();
          status = HealthStatus.UNHEALTHY;
    protected Message buildAggregateCluster(String clusterName, String lbPolicy,
    protected Message buildVirtualHost(
      if (!typeUrl.equals(argument.getTypeUrl())) {
    @Override
        case "degraded":
import static com.google.common.truth.Truth.assertThat;
    protected boolean isReady() {
import io.grpc.stub.StreamObserver;
    }
          .setTransportSocket(
              @Override
    protected void verifyNoMoreRequest() {
      }
  protected boolean ignoreResourceDeletion() {


                  .addDomains("do not care")
    private final String responseNonce;
    @Override
          status = HealthStatus.UNKNOWN;
      RouteConfiguration.Builder builder = RouteConfiguration.newBuilder();
            ConfigSource.newBuilder()
      return LbEndpoint.newBuilder()
      @Override
      CommonTlsContext.Builder commonTlsContextBuilder = CommonTlsContext.newBuilder();
    @Override
          .setCommonTlsContext(commonTlsContextBuilder)
              .setLoadBalancingWeight(UInt32Value.newBuilder().setValue(1)))
import java.util.Map;
        Message... filters) {
          .setName("envoy.http_connection_manager")
    protected  Any buildWrappedResourceWithName(Any originalResource, String name) {
      } else if (hashFunction.equals("murmur_hash_2")) {
          && !matchErrorDetail(argument.getErrorDetail(), errorCode, errorMessages)) {
    @Override
          io.envoyproxy.envoy.config.core.v3.Address.newBuilder()
                adsEnded.set(true);
          LoadStatsResponse.newBuilder()
import io.envoyproxy.envoy.config.core.v3.ConfigSource;
            CommonTlsContext.CombinedCertificateValidationContext.newBuilder()
          abortBuilder.setGrpcStatus(status.getCode().value());

  @Override
import io.envoyproxy.envoy.config.cluster.v3.Cluster.EdsClusterConfig;
        @Nullable Message ringHashLbConfig, @Nullable Message leastRequestLbConfig,
      }
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.envoyproxy.envoy.extensions.filters.http.fault.v3.FaultAbort.HeaderAbort;
                                      .setAds(AggregatedConfigSource.getDefaultInstance())))
  public boolean ignoreResourceDeletion;
   * Matches a {@link LoadStatsRequest} containing a collection of {@link ClusterStats} with
        VirtualHost virtualHost =
          + ", responseNonce='" + responseNonce + '\''
    @Override
          status = HealthStatus.HEALTHY;
import java.util.Arrays;
          Locality.newBuilder().setRegion(region).setZone(zone).setSubZone(subZone));
        XdsResourceType<?> type, List<String> resources, String versionInfo, String nonce,
      if (lbPolicy.equals("round_robin")) {
      this.responseNonce = responseNonce;
                    .setInstanceName(instanceName)
  }
        filterArray[i] = (Filter) filters[i];
          break;

              .setLoadReportingInterval(Durations.fromNanos(loadReportIntervalNano))
    }
                  .setName("do not care")
      FilterChainMatch filterChainMatch =
    @SuppressWarnings("unchecked")
        int defaultPriorityMaxRequests) {
        builder.setLbPolicy(LbPolicy.RING_HASH);
                               .setName("terminal")
      for (int i = 0; i < num; i++) {
    private final List<DiscoveryRequest> requests = new ArrayList<>();
import io.envoyproxy.envoy.config.listener.v3.FilterChain;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      // I wish there was a simpler way.
            FractionalPercent.newBuilder()
import io.envoyproxy.envoy.extensions.filters.http.fault.v3.HTTPFault;
        lrsEnded.set(false);
    @Override
    }
          .setDropPercentage(
        builder.setTransportSocket(
import io.envoyproxy.envoy.config.endpoint.v3.ClusterLoadAssignment.Policy.DropOverload;
  private static class MessageFactoryV3 extends MessageFactory {

import java.util.HashSet;


/**
      if (circuitBreakers != null) {
      builder.setType(DiscoveryType.EDS);

      builder.setUpstreamCluster(upstreamCluster);
                    .setCertificateName(certName)))
      .setName(name)
import io.envoyproxy.envoy.config.cluster.v3.OutlierDetection;
          .setAddress(listenerAddress)
          .build();
      LocalityLbEndpoints.Builder builder = LocalityLbEndpoints.newBuilder();
      return builder.build();
    }
    }
      if (outlierDetection != null) {
          + "node=" + node
          .setName(name)
    }
    @SuppressWarnings("unchecked")
        } else if (httpCode != null) {
 * distributed under the License is distributed on an "AS IS" BASIS,
    }
          + ", resources=" + resources
        @Nullable Message leastRequestLbConfig, boolean enableLrs,
        case "timeout":
import io.envoyproxy.envoy.config.cluster.v3.Cluster.LeastRequestLbConfig;
      builder.setName(name);
      return "DiscoveryRequestMatcher{"

      }
                    .setCertificateName(certName).build()));
    }
      Policy.Builder policyBuilder = Policy.newBuilder();
        DiscoveryRpcCall call = new DiscoveryRpcCallV3(requestObserver, responseObserver);
                      SocketAddress.newBuilder().setAddress(address).setPortValue(port)))
import io.envoyproxy.envoy.config.endpoint.v3.LbEndpoint;
    }
        builder.setCircuitBreakers((CircuitBreakers) circuitBreakers);
        default:
    @Override
    @Override
          .setHealthStatus(status)
    StreamObserver<DiscoveryResponse> responseObserver;
  /**
              public void cancelled(Context context) {

      }
      for (Message lbEndpoint : lbEndpointList) {
import io.envoyproxy.envoy.config.cluster.v3.Cluster.RingHashLbConfig;
import io.envoyproxy.envoy.type.v3.FractionalPercent.DenominatorType;
        List<Message> localityLbEndpointsList, List<Message> dropOverloadList) {
                  .addRoutes(
import org.junit.runners.Parameterized;
import io.envoyproxy.envoy.config.listener.v3.ApiListener;
import io.envoyproxy.envoy.config.route.v3.RouteMatch;
        hcmBuilder.addHttpFilters((HttpFilter) httpFilter);
    protected List<? extends Message> buildOpaqueRoutes(int num) {
    @Override
              }
    public void onNext(DiscoveryRequest value) {
      if (abortRate != null) {
        builder.setMaxActiveFaults(UInt32Value.of(maxActiveFaults));
      // Unspecified cluster discovery type
    }
          .setCommonTlsContext(commonTlsContextBuilder)
      Cluster.Builder builder = Cluster.newBuilder().setName(clusterName).setClusterType(type);
              .setName(XdsClusterResource.AGGREGATE_CLUSTER_TYPE_NAME)
      } else if (lbPolicy.equals("least_request_experimental")) {
              FractionalPercent.newBuilder()
      return FilterChain.newBuilder()
          .setAddress(Address.getDefaultInstance())
          .setResource(originalResource)
                    ConfigSource.newBuilder()
      Filter[] filterArray = new Filter[filters.length];
        String name, int portValue, String address, Message... filterChains) {
              .setTypedConfig(Any.pack(clusterConfig))
      builder.setClusterName(cluster);
              HttpFilter.newBuilder()
      builder.setLocality(
        List<Message> lbEndpointList, int loadBalancingWeight, int priority) {
        routes.add(route);
      }
        FaultAbort.Builder abortBuilder = FaultAbort.newBuilder();
        throw new AssertionError("Invalid LB policy");
    }
    }
    }
    }
      } else {
      return builder.build();
        return false;
    }
    @Override
    }
          ConfigSource.newBuilder().setAds(AggregatedConfigSource.getDefaultInstance()));  // ADS
      requests.add(value);
    }

      this.requestObserver = requestObserver;
          + ", errorMessages=" + errorMessages
    }
        return requestObserver;
      inOrder = inOrder(requestObserver);
      this.node = node;

              }
        long maxRingSize) {
        String lbPolicy, @Nullable Message ringHashLbConfig,
          + ", errorCode=" + errorCode
          + ", typeUrl='" + typeUrl + '\''
    private DiscoveryRequestMatcher(
                .setMatch(RouteMatch.newBuilder().setPrefix("do not care"))
              .setTypeUrl(type.typeUrl())
    protected Message buildClusterLoadAssignment(String cluster,
      if (enableLrs) {
      ClusterLoadAssignment.Builder builder = ClusterLoadAssignment.newBuilder();
        commonTlsContextBuilder.setValidationContext(CertificateValidationContext.newBuilder()
    protected Message buildLogicalDnsCluster(String clusterName, String dnsHostAddr,
          .setName(name)

      verify(requestObserver, verificationMode).onNext(argThat(new DiscoveryRequestMatcher(
      public StreamObserver<LoadStatsRequest> streamLoadStats(
          break;
      }
package io.grpc.xds;
      this.requestObserver = requestObserver;
    protected Message buildListenerWithApiListenerForRds(String name, String rdsResourceName) {
                .setRouteConfigName(rdsName)
                      .setRouteConfig((RouteConfiguration) routeConfiguration)

  }
      return Any.pack(builder.build());
    }
              .addAllClusters(clusters)
    }
                      .setTypedConfig(Any.pack(tlsContext))
 * Unless required by applicable law or agreed to in writing, software
      for (Message httpFilter : httpFilters) {
      if (rdsName != null) {
    private final InOrder inOrder;
                .setName(num + ": do not care")
 *
                  SocketAddress.newBuilder().setPortValue(portValue).setAddress(address))
      if (hashFunction.equals("xx_hash")) {
      verifyNoMoreInteractions(requestObserver);
        StreamObserver<LoadStatsRequest> requestObserver = mock(StreamObserver.class);
import io.envoyproxy.envoy.service.discovery.v3.AggregatedDiscoveryServiceGrpc.AggregatedDiscoveryServiceImplBase;
      }
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CommonTlsContext;
  }

        builder.setLbPolicy(LbPolicy.ROUND_ROBIN);
          break;

    protected void verifyRequestNack(
      } else if (lbPolicy.equals("ring_hash_experimental")) {
import io.envoyproxy.envoy.service.discovery.v3.DiscoveryResponse;
      HealthStatus status;
import com.google.protobuf.Message;
          .addThresholds(
    @Override
                      .build())
          .build();

            .setCaCertificateProviderInstance(
              ApiListener.newBuilder().setApiListener(Any.pack(
        builder.setLbPolicy(LbPolicy.LEAST_REQUEST);
          .build();
    protected Message buildListenerWithApiListener(String name, Message routeConfiguration) {
    }
import io.envoyproxy.envoy.extensions.clusters.aggregate.v3.ClusterConfig;
        throw new AssertionError("Invalid LB policy");
                .build();

          .addThresholds(
    }
        builder.setLbPolicy(LbPolicy.RING_HASH);
          .build();
    }

      .build());
 * Copyright 2020 The gRPC Authors
import org.mockito.Mockito;
      }

                        .setMatch(RouteMatch.newBuilder().setPrefix("do not care")))
    private LrsRpcCallV3(StreamObserver<LoadStatsRequest> requestObserver,
      this.typeUrl = typeUrl;
import io.envoyproxy.envoy.config.core.v3.HealthStatus;
                .setRoute(RouteAction.newBuilder().setCluster("do not care"))
      }
      builder.setMaximumRingSize(UInt64Value.newBuilder().setValue(maxRingSize).build());
          .setCategory(category)

      if (!responseNonce.equals(argument.getResponseNonce())) {
      return builder;
    protected void verifyNextReportClusters(List<String[]> clusters) {
      }
      }
      return Filter.newBuilder()

    return new AggregatedDiscoveryServiceImplBase() {

        List<String> clusters) {
 * you may not use this file except in compliance with the License.
              .setSocketAddress(

      if (errorCode == null && argument.hasErrorDetail()) {
import javax.annotation.Nullable;
        CommonTlsContext.CombinedCertificateValidationContext combined =
        } else {
                      .setRds(
          status = HealthStatus.TIMEOUT;


import com.google.protobuf.UInt64Value;
    @Override
import com.google.protobuf.UInt32Value;
      if (delayRate != null) {
      }
import io.envoyproxy.envoy.config.endpoint.v3.ClusterLoadAssignment;
                .setNumerator(abortRate).setDenominator(DenominatorType.MILLION));
@RunWith(Parameterized.class)
    @Override
    protected void sendResponse(List<String> clusters, long loadReportIntervalNano) {
 * See the License for the specific language governing permissions and
    private final List<String> errorMessages;

    protected Message buildListenerWithApiListener(
          .setName(name)
import java.util.Collections;
import org.junit.runner.RunWith;
                .setDefaultValidationContext(CertificateValidationContext.newBuilder()
  protected BindableService createAdsService() {
        builder.setOutlierDetection((OutlierDetection) outlierDetection);
        builder.setHashFunction(HashFunction.MURMUR_HASH_2);
                .build();
                                  ConfigSource.newBuilder()
    return ImmutableList.of(false, true);
        case "unknown":
                              SocketAddress.newBuilder()
import io.envoyproxy.envoy.service.load_stats.v3.LoadReportingServiceGrpc.LoadReportingServiceImplBase;
          delayBuilder.setHeaderDelay(HeaderDelay.newBuilder());

      return HttpFilter.newBuilder()
  private static class MockStreamObserver implements StreamObserver<DiscoveryRequest> {
    @Override
                          Rds.newBuilder()
import io.envoyproxy.envoy.config.core.v3.TransportSocket;
      }
      return actual.equals(expected);
        case "unhealthy":
  }
      inOrder.verify(requestObserver).onNext(argThat(new LrsRequestMatcher(clusters)));
