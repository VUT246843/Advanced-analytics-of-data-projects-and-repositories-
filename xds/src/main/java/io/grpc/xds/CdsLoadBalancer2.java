import io.grpc.xds.XdsConfig.XdsClusterConfig.AggregateConfig;
            if (pickFirstWeightedShuffling) {
      boolean isEds = discovery.clusterType() == ClusterType.EDS;

        if (!prioritizedLocalityWeights.containsKey(priorityName)) {
        priorityChildPolicy = GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(
        StatusOr<EdsUpdate> updateOr) {
            }
              for (SocketAddress addr : endpoint.eag().getAddresses()) {
          if (localityPriorityNames.containsKey(locality)
      clusterSubscription.close();
    return "CdsLb for " + clusterName + ": ";
  private static OutlierDetectionLoadBalancerConfig buildOutlierDetectionLbConfig(
 * distributed under the License is distributed on an "AS IS" BASIS,
    } else {

      }
import static io.grpc.xds.XdsLbPolicies.CDS_POLICY_NAME;
        failurePercentageConfigBuilder.setMinimumHosts(failurePercentage.minimumHosts());
   * The ordering is undefined for priorities in different clusters.
      if (discovery.outlierDetection() != null) {
            .withDescription("No usable endpoint from cluster: " + clusterName);
              long endpointWeight = fractionToFixedPoint(
        }
      EdsUpdate update = updateOr.getValue();
        successRateConfigBuilder.setRequestVolume(successRate.requestVolume());
   * OutlierDetectionLoadBalancerConfig} that the {@link io.grpc.util.OutlierDetectionLoadBalancer}
    }
              && usedNames.add(localityPriorityNames.get(locality))) {
  static boolean pickFirstWeightedShuffling =
        }
      for (Integer priority: todo.keySet()) {
        Status status = Status.UNAVAILABLE
        successRateConfigBuilder.setMinimumHosts(successRate.minimumHosts());
import io.grpc.InternalLogId;
        failurePercentageConfigBuilder.setEnforcementPercentage(
   * Generates configs to be used in the priority LB policy for priorities in a cluster.
    // List of priority names ordered in descending priorities.
              Collections.unmodifiableMap(priorityChildConfigs), leafClusters));
      ClusterImplConfig clusterImplConfig =
      configs.put(priority, priorityChildConfig);
    if (!clusterConfigOr.hasValue()) {
      }
      return StatusOr.fromStatus(clusterConfig.getStatus());

  private static String priorityName(String cluster, int priority) {
        priorityLocalityWeightSums = new HashMap<>(sortedPriorityNames.size() * 2);
      List<String> sortedPriorityNames =
      if (prioritizedLocalityWeights.isEmpty()) {
        if (discard) {
          lbRegistry.getProvider(PRIORITY_POLICY_NAME),
          Long sum = priorityLocalityWeightSums.get(priorityName);
      List<DropOverload> dropOverloads) {
    }
              errorPrefix() + "Unexpected cluster children type: "
  }
                    .set(io.grpc.xds.XdsAttributes.ATTR_LOCALITY, locality)
      }
import java.util.Map;
      }
    private SocketAddress rewriteAddress(SocketAddress addr,
        (XdsClusterConfig.EndpointConfig) clusterConfig.getValue().getChildren();

        ImmutableMap<String, Object> endpointMetadata,
      Map<String, Map<Locality, Integer>> prioritizedLocalityWeights,
              "envoy.http11_proxy_transport_socket.proxy_address");
  private static long fixedPointMultiply(long a, long b) {
        CdsUpdate discovery,
    }
          edsUpdate);
    return configBuilder.build();
        }
        }
import java.util.List;
      }

      Object gracefulConfig = GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    }
 * Unless required by applicable law or agreed to in writing, software
            long weight;

      OutlierDetectionLoadBalancerConfig.SuccessRateEjection.Builder
import io.grpc.xds.XdsConfig.Subscription;
      }

          .build();
            EquivalentAddressGroup eag;
      StatusOr<EdsUpdate> edsUpdate = getEdsUpdate(xdsConfig, clusterName);
   */
                  UnsignedInts.toLong(localityLbInfo.localityWeight()), localityWeightSum);
                      lbRegistry);

  }
            sum = 0L;
                    .set(EquivalentAddressGroup.ATTR_LOCALITY_NAME, localityName)
      Object endpointLbConfig,
            .get(XdsAttributes.XDS_CLUSTER_SUBSCRIPT_REGISTRY)
    private final List<EquivalentAddressGroup> addresses;
        Object lbConfig,
      } catch (ClassCastException e) {
        }
 * Load balancer for cds_experimental LB policy. One instance per top-level cluster.
                weight *= endpoint.loadBalancingWeight();
              // Combine locality and endpoint weights as defined by gRFC A113
  }
      OutlierDetectionLoadBalancerConfig.FailurePercentageEjection.Builder
        delegate.handleNameResolutionError(status);
        for (Locality locality : todo.get(priority)) {
      }
      StatusOr<ClusterResolutionResult> statusOrResult = clusterState.edsUpdateToResult(
    if (clusterConfig.getChildren() instanceof EndpointConfig) {
  @Override

      if (proxyAddress == null) {
            buildOutlierDetectionLbConfig(discovery.outlierDetection(), priorityChildPolicy));
              discovery.maxConcurrentRequests(), dropOverloads, endpointLbConfig,
        }
                                lbRegistry.getProvider(CDS_POLICY_NAME),
   * special case a single item, and so that we can round up very low values without risking uint32
          resolvedAddresses.toBuilder()
  }
                endpoint.eag().getAttributes().toBuilder()
  private Status fail(Status error) {
                        false));
          generatePriorityChildConfigs(

    if (failurePercentage != null) {
      }
          String priorityName = localityPriorityNames.get(locality);
    if (successRate != null) {
            Attributes attr =
                        GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(
          new ClusterImplConfig(
   * overflow of the sum of weights.
              eag = new EquivalentAddressGroup(rewrittenAddresses, attr);
 * you may not use this file except in compliance with the License.
    NameResolver.ConfigOrError configOrError;
      }
    delegate.shutdown();
import java.net.SocketAddress;
      return HttpConnectProxiedSocketAddress.newBuilder()
        Map<Locality, LocalityLbEndpoints> localityLbEndpoints) {
import io.grpc.xds.client.XdsLogger;
   */
          logger.log(XdsLogLevel.INFO,
import io.grpc.LoadBalancer;
    StatusOr<XdsClusterConfig> clusterConfigOr = xdsConfig.getClusters().get(clusterName);
  public void handleNameResolutionError(Status error) {
      configBuilder.setMaxEjectionPercent(outlierDetection.maxEjectionPercent());
      Map<String, PriorityChildConfig> priorityChildConfigs =

      helper.updateBalancingState(
      Object priorityChildPolicy = GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(
    this.lbRegistry = checkNotNull(lbRegistry, "lbRegistry");
    this.delegate = new GracefulSwitchLoadBalancer(helper);
import io.grpc.xds.XdsConfig.XdsClusterConfig.EndpointConfig;
          localityWeightSum = priorityLocalityWeightSums.get(priorityName);
        TRANSIENT_FAILURE, new FixedResultPicker(PickResult.withError(error)));
import io.grpc.xds.internal.XdsInternalAttributes;
    StatusOr<ClusterResolutionResult> edsUpdateToResult(

          update.localityLbEndpointsMap;
            addresses.add(eag);
      if (successRate.enforcementPercentage() != null) {


      if (failurePercentage.enforcementPercentage() != null) {

   * -> round_robin / least_request_experimental (one per locality)) / ring_hash_experimental
      if (failurePercentage.threshold() != null) {
        logger.log(XdsLogLevel.INFO, "Cluster {0}: {1} localities, {2} drop categories",
      List<String> leafClusters = ((AggregateConfig) clusterConfig.getChildren()).getLeafNames();
      if (clusterSubscription == null) {
          .withDescription("BUG: cluster resolver cluster with children of unknown type"));
import io.grpc.xds.EnvoyServerProtoData.SuccessRateEjection;
    configBuilder.setChildConfig(childConfig);
   * 100% of traffic). We reserve at least one bit for the whole number so that we don't need to
import io.grpc.util.GracefulSwitchLoadBalancer;
      }
import io.grpc.xds.XdsClusterResource.CdsUpdate.ClusterType;
    // Endpoint addresses.
 * Copyright 2020 The gRPC Authors
          lbRegistry.getProvider(XdsLbPolicies.CLUSTER_IMPL_POLICY_NAME);
        clusterSubscription = resolvedAddresses.getAttributes()
            failurePercentage.enforcementPercentage());
import com.google.common.primitives.UnsignedInts;
      if (pickFirstWeightedShuffling) {
              discovery.upstreamTlsContext(), discovery.filterMetadata(),
    }
        return status;
            foundName = localityPriorityNames.get(locality);
import io.grpc.xds.client.Locality;
  }

      }
        for (Locality locality : todo.get(priority)) {
              "Discard locality {0} with 0 healthy endpoints", locality);
      this.addresses = addresses;
      return fail(Status.INTERNAL.withDescription(
  // Following fields are effectively final.
    private final Map<String, PriorityChildConfig> priorityChildConfigs;
      if (successRate.stdevFactor() != null) {
   * to a fixed-point number between 0 and 1, representing that item's proportion of traffic (1 ==
      }
            } else {
        if (!todo.containsKey(priority)) {
      }
        proxyAddress = (SocketAddress) endpointMetadata.get(
              }
      }
      if (!updateOr.hasValue()) {
            if (endpoint.isHealthy()) {
import io.grpc.xds.ClusterImplLoadBalancerProvider.ClusterImplConfig;
      // load balancer.
      return Status.OK;
  private final XdsLogger logger;
                    .build();
import io.grpc.xds.XdsEndpointResource.EdsUpdate;

    if (delegate != null) {
            break;
        }
    XdsClusterConfig clusterConfig = clusterConfigOr.getValue();

import java.util.ArrayList;
 * See the License for the specific language governing permissions and
  }
        = new OutlierDetectionLoadBalancerConfig.Builder();
          resolvedAddresses.toBuilder().setLoadBalancingPolicyConfig(gracefulConfig).build());
  private final ClusterState clusterState = new ClusterState();
        // Will still update the result, as if the cluster resource is revoked.
      localityPriorityNames = newNames;
          }
      if (failurePercentage.minimumHosts() != null) {
  /**
import io.grpc.EquivalentAddressGroup;
  @Override
      return StatusOr.fromStatus(Status.INTERNAL
      }
            .setLoadBalancingPolicyConfig(gracefulConfig)
    logger = XdsLogger.withLogId(InternalLogId.allocate("cds-lb", helper.getAuthority()));
                    .set(io.grpc.xds.XdsAttributes.ATTR_SERVER_WEIGHT, weight)
        prioritizedLocalityWeights.get(priorityName).put(
      Set<String> usedNames = new HashSet<>();
    }
  @CheckReturnValue // don't forget to return up the stack after the fail call
  }
      // The LB policy config is provided in service_config.proto/JSON format.
      if (config.isDynamic) {
                    .set(io.grpc.xds.XdsAttributes.ATTR_LOCALITY_WEIGHT,
      logger.log(XdsLogLevel.INFO, "Config: {0}", config);
      GrpcUtil.getFlag("GRPC_EXPERIMENTAL_PF_WEIGHTED_SHUFFLING", true);
      this.priorityChildConfigs = configs;

    if (!clusterConfig.hasValue()) {

   * Converts {@link OutlierDetection} that represents the xDS configuration to {@link
        delegate.handleNameResolutionError(status);
    }
 *     http://www.apache.org/licenses/LICENSE-2.0
            }
  private Subscription clusterSubscription;
              weight = fixedPointMultiply(localityWeight, endpointWeight);
          continue;

        priorityChildConfigs.put(childCluster,
    int priorityNameGenId = 1;
import io.grpc.LoadBalancerRegistry;
import io.grpc.Attributes;
          for (LbEndpoint endpoint : localityLbInfo.endpoints()) {

      try {
package io.grpc.xds;
    return configs;
      LoadBalancerRegistry lbRegistry,
      Map<String, Long> priorityLocalityWeightSums;
          newNames.put(locality, foundName);
 * by a group of sub-clusters in a tree hierarchy.
      CdsConfig config = (CdsConfig) resolvedAddresses.getLoadBalancingPolicyConfig();
  private static class ClusterResolutionResult {
      }
    long one = 1L << FIXED_POINT_FRACTIONAL_BITS;

    StatusOr<XdsClusterConfig> clusterConfig = xdsConfig.getClusters().get(cluster);

                weight = 1;
      }
              clusterName, discovery, lbConfig, lbRegistry,
      if (!statusOrResult.hasValue()) {
      return delegate.acceptResolvedAddresses(
    XdsClusterConfig.EndpointConfig endpointConfig =
  /**
            .build());
    for (String priority : prioritizedLocalityWeights.keySet()) {
              endpointWeightSum += UnsignedInts.toLong(endpoint.loadBalancingWeight());
/*

        return status;
  }
          todo.put(priority, new ArrayList<>());
  }
        if (proxyAddress == null) {
import java.util.Collections;

        long localityWeightSum = 0;
        + "\", zone=\"" + locality.zone()
                    addr, endpoint.endpointMetadata(), localityLbInfo.localityMetadata()));
  private final class ClusterState {
      Map<Locality, LocalityLbEndpoints> localityLbEndpoints =
      }
      Map<Locality, String> newNames = new HashMap<>();
      delegate.handleNameResolutionError(error);
    return cluster + "[child" + priority + "]";
    }
import java.net.InetSocketAddress;
            "outlier_detection_experimental");
          .withDescription("BUG: cluster resolver could not find cluster in xdsConfig"));
            outlierDetectionProvider,
          .setProxyAddress(proxyAddress)
                      + clusterConfig.getChildren().getClass()));
      clusterSubscription = null;
          long weight = UnsignedInts.toLong(localityLbInfo.localityWeight());
      List<String> ret = new ArrayList<>();
        return addr;
    XdsConfig xdsConfig = resolvedAddresses.getAttributes().get(XdsAttributes.XDS_CONFIG);
          priorityLocalityWeightSums.put(priorityName, sum + weight);
      configBuilder.setBaseEjectionTimeNanos(outlierDetection.baseEjectionTimeNanos());
                  UnsignedInts.toLong(endpoint.loadBalancingWeight()), endpointWeightSum);
    logger.log(XdsLogLevel.DEBUG, "Received resolution result: {0}", resolvedAddresses);
        for (Locality locality : localityLbEndpoints.keySet()) {
    this.helper = checkNotNull(helper, "helper");
        }
        // Should be impossible, because XdsDependencyManager wouldn't have generated this
  }
import com.google.errorprone.annotations.CheckReturnValue;
            update.dropPolicies.size());
    logger.log(XdsLogLevel.WARNING, "Received name resolution error: {0}", error);
            "Cluster {0} has no usable priority/locality/endpoint", clusterName);
  /** Multiply two uint32 fixed-point numbers, returning a uint32 fixed-point. */
            errorPrefix() + "Unable to find non-dynamic cluster"));
          .setTargetAddress((InetSocketAddress) addr)
          prioritizedLocalityWeights.put(priorityName, new HashMap<Locality, Integer>());
              GracefulSwitchLoadBalancer.parseLoadBalancingPolicyConfig(
          }
      if (configOrError.getError() != null) {
      Map<String, Map<Locality, Integer>> prioritizedLocalityWeights = new HashMap<>();
  }
    Map<String, PriorityChildConfig> configs = new HashMap<>();
          if (endpoint.isHealthy()) {
    if (outlierDetection.maxEjectionTimeNanos() != null) {
    private final List<String> priorities;
      configBuilder.setSuccessRateEjection(successRateConfigBuilder.build());
      Object gracefulConfig = GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(
            "envoy.http11_proxy_transport_socket.proxy_address");
              Collections.unmodifiableList(result.priorities)));
import io.grpc.HttpConnectProxiedSocketAddress;
                    .set(XdsInternalAttributes.ATTR_ADDRESS_NAME, endpoint.hostname())
              discovery.backendMetricPropagation());
                      Arrays.asList(clusterConfig.getClusterResource().lbPolicyConfig()),
      CdsUpdate discovery,
        // Should be impossible, because XdsClusterResource validated this
  /**
import io.grpc.xds.Endpoints.DropOverload;
          clusterImplLbProvider, clusterImplConfig);
    if (outlierDetection.baseEjectionTimeNanos() != null) {
   * understands.
    return (a * b) >> FIXED_POINT_FRACTIONAL_BITS;
    FailurePercentageEjection failurePercentage = outlierDetection.failurePercentageEjection();
                        localityLbInfo.localityWeight())
    if (outlierDetection.intervalNanos() != null) {
            if (discovery.isHttp11ProxyAvailable()) {
              clusterName, discovery.edsServiceName(), discovery.lrsServerInfo(),
  private static StatusOr<EdsUpdate> getEdsUpdate(XdsConfig xdsConfig, String cluster) {
              List<SocketAddress> rewrittenAddresses = new ArrayList<>();
                rewrittenAddresses.add(rewriteAddress(
        ImmutableMap<String, Object> localityMetadata) {
      sortedPriorityNames.retainAll(prioritizedLocalityWeights.keySet());
    }
    }
        + "\", sub_zone=\"" + locality.subZone()
    helper.updateBalancingState(
          if (sum == null) {
      return StatusOr.fromStatus(Status.INTERNAL
  }
      }
              }
      OutlierDetection outlierDetection, Object childConfig) {
      }
  private final LoadBalancerRegistry lbRegistry;
        // These sums _should_ fit in uint32, but XdsEndpointResource isn't actually verifying that
import io.grpc.xds.PriorityLoadBalancerProvider.PriorityLbConfig.PriorityChildConfig;
    }
      } else {
import io.grpc.xds.client.XdsLogger.XdsLogLevel;
    }
            String localityName = localityName(locality);
 * limitations under the License.
      return ret;
      for (Locality locality : localityLbEndpoints.keySet()) {

  private GracefulSwitchLoadBalancer delegate;
import io.grpc.NameResolver;
      TreeMap<Integer, List<Locality>> todo = new TreeMap<>();
    }
              weight = localityLbInfo.localityWeight();
            .subscribeToCluster(config.name);
    } else {
        ret.add(foundName);
          foundName = priorityName(name, priorityNameGenId++);
          }
          TRANSIENT_FAILURE, new FixedResultPicker(PickResult.withError(error)));
        Status status = Status.UNAVAILABLE
    if (!(clusterConfig.getValue().getChildren() instanceof XdsClusterConfig.EndpointConfig)) {
 * Licensed under the Apache License, Version 2.0 (the "License");
      configBuilder.setFailurePercentageEjection(failurePercentageConfigBuilder.build());
    return "{region=\"" + locality.region()
    OutlierDetectionLoadBalancerConfig.Builder configBuilder
        Map<String, PriorityChildConfig> configs, List<String> priorities) {
              if (weight == 0) {
  }
        LocalityLbEndpoints localityLbInfo = localityLbEndpoints.get(locality);
          proxyAddress = (SocketAddress) localityMetadata.get(
      }
        priorityLocalityWeightSums = null;
  private String clusterName;
   * Generates a string that represents the locality in the LB policy config. The string is unique

 *
import io.grpc.xds.Endpoints.LbEndpoint;
    if (clusterConfigOr == null) {
    if (outlierDetection.maxEjectionPercent() != null) {
    // Config (include load balancing policy/config) for each priority in the cluster.
   */
            discard = false;
          LocalityLbEndpoints localityLbInfo = localityLbEndpoints.get(locality);
      configOrError =
  @Override
      configBuilder.setMaxEjectionTimeNanos(outlierDetection.maxEjectionTimeNanos());
    logger.log(XdsLogLevel.INFO, "Created");
      for (String childCluster: leafClusters) {
  private String errorPrefix() {
import io.grpc.xds.Endpoints.LocalityLbEndpoints;
      List<DropOverload> dropOverloads = update.dropPolicies;
        long endpointWeightSum = 0;
            .withCause(statusOrResult.getStatus().getCause());
        + "\"}";
        // still work if it turns out the sums exceed uint32.
  }

import io.grpc.xds.EnvoyServerProtoData.FailurePercentageEjection;
      }

 */
            .setAddresses(Collections.unmodifiableList(addresses))
  private final Helper helper;
import io.grpc.util.OutlierDetectionLoadBalancer.OutlierDetectionLoadBalancerConfig;
   *
            .withDescription(statusOrResult.getStatus().getDescription())
      List<EquivalentAddressGroup> addresses = new ArrayList<>();
        return addr;
    }
import java.util.Arrays;
          clusterName,
        String priorityName = localityPriorityNames.get(locality);
      this.clusterName = config.name;
import com.google.common.collect.ImmutableMap;
   * <p>priority LB -> cluster_impl LB (one per priority) -> (weighted_target LB

   */
        todo.get(priority).add(locality);
              Collections.unmodifiableMap(result.priorityChildConfigs),
  public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
    }
   * Generates a string that represents the priority in the LB policy config. The string is unique
          }
        failurePercentageConfigBuilder.setThreshold(failurePercentage.threshold());

        if (pickFirstWeightedShuffling) {
      if (successRate.minimumHosts() != null) {
          sortedPriorityNames));
import java.util.HashMap;
      LoadBalancerProvider clusterImplLbProvider =
      for (Locality locality : localityLbEndpoints.keySet()) {
        for (LbEndpoint endpoint : localityLbInfo.endpoints()) {
   * across priorities in all clusters and priorityName(c, p1) < priorityName(c, p2) iff p1 < p2.
            eag = AddressFilter.setPathFilter(eag, Arrays.asList(priorityName, localityName));
          generatePriorityNames(clusterName, localityLbEndpoints);
      if (logger.isLoggable(XdsLogLevel.INFO)) {
    return numerator * one / denominator;
          lbRegistry.getProvider(PRIORITY_POLICY_NAME),
  }
  CdsLoadBalancer2(Helper helper, LoadBalancerRegistry lbRegistry) {

        boolean discard = true;
      Map<String, PriorityChildConfig> priorityChildConfigs = new HashMap<>();
 * You may obtain a copy of the License at

            locality, localityLbInfo.localityWeight());
 *
 * The top-level cluster may be a plain EDS/logical-DNS cluster or an aggregate cluster formed
import java.util.Set;
 */
    }
import io.grpc.xds.XdsClusterResource.CdsUpdate;
          failurePercentageConfigBuilder = new OutlierDetectionLoadBalancerConfig
    return endpointConfig.getEndpoint();
            } else {
            }
    if (this.clusterName == null) {
      if (!(addr instanceof InetSocketAddress)) {
      return delegate.acceptResolvedAddresses(
        LoadBalancerProvider outlierDetectionProvider = lbRegistry.getProvider(
  /** Divide two uint32s and produce a fixed-point uint32 result. */
    if (clusterConfig == null) {
        if ("".equals(foundName)) {
          .SuccessRateEjection.Builder();
      ClusterResolutionResult result = statusOrResult.getValue();

      logger.log(XdsLogLevel.DEBUG, "Received endpoint update {0}", update);
              eag = new EquivalentAddressGroup(endpoint.eag().getAddresses(), attr);
      this.priorities = priorities;
          clusterConfig.getClusterResource(),
}
        successRateConfigBuilder.setEnforcementPercentage(successRate.enforcementPercentage());
    }
 *
  /**
          new PriorityLbConfig(

        return StatusOr.fromStatus(updateOr.getStatus());
              }
        return fail(Status.INTERNAL.withDescription(
        String clusterName,
  private static final int FIXED_POINT_FRACTIONAL_BITS = 31;
                errorPrefix() + "Unable to parse the LB config: " + configOrError.getError()));

      if (addresses.isEmpty()) {

import java.util.TreeMap;

                                new CdsConfig(childCluster)),
      PriorityChildConfig priorityChildConfig =
  private static long fractionToFixedPoint(long numerator, long denominator) {
  public void shutdown() {
              if (endpoint.loadBalancingWeight() != 0) {
                new PriorityChildConfig(
      List<EquivalentAddressGroup> addresses = result.addresses;
    delegate = new GracefulSwitchLoadBalancer(helper);
   */
   * across all localities in all clusters.
            clusterName, update.localityLbEndpointsMap.size(),
    }
    if (clusterSubscription != null) {
      configBuilder.setIntervalNanos(outlierDetection.intervalNanos());
    return Status.OK; // XdsNameResolver isn't a polling NR, so this value doesn't matter

    } else if (clusterConfig.getChildren() instanceof AggregateConfig) {
import io.grpc.StatusOr;
final class CdsLoadBalancer2 extends LoadBalancer {
    SuccessRateEjection successRate = outlierDetection.successRateEjection();
        String foundName = "";
import static io.grpc.ConnectivityState.TRANSIENT_FAILURE;
          configOrError.getConfig(),
        // is true today. Since we are using long to avoid signedness trouble, the math happens to
        int priority = localityLbEndpoints.get(locality).priority();
/**
import io.grpc.Status;
import io.grpc.xds.XdsConfig.XdsClusterConfig;
        }
  private static String localityName(Locality locality) {

import static io.grpc.xds.XdsLbPolicies.PRIORITY_POLICY_NAME;
    }
        }
      return StatusOr.fromValue(new ClusterResolutionResult(addresses, priorityChildConfigs,
import java.util.HashSet;
      }
      String clusterName,
  private static Map<String, PriorityChildConfig> generatePriorityChildConfigs(
import io.grpc.xds.EnvoyServerProtoData.OutlierDetection;
          new PriorityChildConfig(priorityChildPolicy, isEds /* ignoreReresolution */);
import io.grpc.LoadBalancerProvider;
import static com.google.common.base.Preconditions.checkNotNull;
      if (successRate.requestVolume() != null) {
        failurePercentageConfigBuilder.setRequestVolume(failurePercentage.requestVolume());

    ClusterResolutionResult(List<EquivalentAddressGroup> addresses,
      // The dynamic cluster must not have loaded yet
    }
      SocketAddress proxyAddress;
          successRateConfigBuilder = new OutlierDetectionLoadBalancerConfig

              prioritizedLocalityWeights, dropOverloads);
      }
      }
    private List<String> generatePriorityNames(String name,
      // If outlier detection has been configured we wrap the child policy in the outlier detection
      if (failurePercentage.requestVolume() != null) {
import io.grpc.xds.PriorityLoadBalancerProvider.PriorityLbConfig;
  /**
    delegate.shutdown();
   * The number of bits assigned to the fractional part of fixed-point values. We normalize weights
    logger.log(XdsLogLevel.INFO, "Shutdown");
import io.grpc.xds.CdsLoadBalancerProvider.CdsConfig;
import io.grpc.internal.GrpcUtil;
        return fail(Status.INTERNAL.withDescription(
        return addr;
        logger.log(XdsLogLevel.INFO,
          new PriorityLoadBalancerProvider.PriorityLbConfig(
          .FailurePercentageEjection.Builder();
      return fail(clusterConfigOr.getStatus());
        successRateConfigBuilder.setStdevFactor(successRate.stdevFactor());
    private Map<Locality, String> localityPriorityNames = Collections.emptyMap();
              long localityWeight = fractionToFixedPoint(
