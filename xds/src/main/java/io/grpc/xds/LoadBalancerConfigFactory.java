     * Creates a new ring_hash service config JSON object based on the old {@link RingHashLbConfig}
          convertToServiceConfig(wrrLocality.getEndpointPickingPolicy(), recursionDepth + 1));
   * @throws ResourceInvalidException If the {@link Cluster} has an invalid LB configuration.
    /**
      // configuration for later validation.
  private static ImmutableMap<String, ?> buildRingHashConfig(Long minRingSize, Long maxRingSize) {
        customConfigTypeName = customConfigTypeName.substring(
    return ImmutableMap.of(RING_HASH_FIELD_NAME, configBuilder.buildOrThrow());
   */
          lbConfig.hasChoiceCount() ? (Integer) lbConfig.getChoiceCount().getValue() : null);

  /**
      // If we could not find a Policy that we could both convert as well as find a provider for

    }
      // The hash function needs to be validated here as it is not exposed in the returned

   * The lb_policy field is used to select the policy and configuration is extracted from various
  static final String MIN_RING_SIZE_FIELD_NAME = "minRingSize";
          if (typedConfig.is(RingHash.class)) {
import java.io.IOException;
  static final String PICK_FIRST_FIELD_NAME = "pick_first";
   */
import io.envoyproxy.envoy.config.cluster.v3.LoadBalancingPolicy;


 * You may obtain a copy of the License at
      Object rawJsonConfig = null;
  /**
   */
                                                        String weightExpirationPeriod,
    if (enableOobLoadReport != null) {
class LoadBalancerConfigFactory {
  static final String LEAST_REQUEST_FIELD_NAME = "least_request_experimental";
import io.grpc.LoadBalancerRegistry;
 * distributed under the License is distributed on an "AS IS" BASIS,
import com.google.protobuf.Any;
          }
      throw new ResourceInvalidException("Invalid LoadBalancingPolicy: " + loadBalancingPolicy);
        com.github.udpa.udpa.type.v1.TypedStruct configTypedStruct)
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          return serviceConfig;
        return buildWrrConfig(
     * Converts a {@link LoadBalancingPolicy} object to a service config JSON object.
    private static Object parseCustomConfigJson(Struct configStruct)
  private static ImmutableMap<String, ?> buildRoundRobinConfig() {
   * the given config values.
     * Converts a least_request {@link Any} configuration to service config format.
import io.envoyproxy.envoy.config.cluster.v3.Cluster;
import com.google.protobuf.util.Durations;
    }
    private static ImmutableMap<String, ?> convertWeightedRoundRobinConfig(
import java.util.Map;
      try {
      }
    private static ImmutableMap<String, ?> convertRingHashConfig(Cluster cluster)
            serviceConfig = convertRingHashConfig(typedConfig.unpack(RingHash.class));
    private static ImmutableMap<String, ?> convertLeastRequestConfig(Cluster cluster) {
          break;

import io.envoyproxy.envoy.config.cluster.v3.Cluster.RingHashLbConfig;

import io.envoyproxy.envoy.extensions.load_balancing_policies.round_robin.v3.RoundRobin;
        // The service config is expected to have a single root entry, where the name of that entry
      switch (cluster.getLbPolicy()) {
    }

  /**
     * Converts a custom TypedStruct LB config to service config format.
      return buildLeastRequestConfig(
      configBuilder.put(BLACK_OUT_PERIOD, blackoutPeriod);


      RingHashLbConfig lbConfig = cluster.getRingHashLbConfig();
     * "Converts" a round_robin configuration to service config format.
  static class LegacyLoadBalancingPolicyConverter {
      configBuilder.put(CHOICE_COUNT_FIELD_NAME, choiceCount.doubleValue());
    private static ImmutableMap<String, ?> convertRoundRobinConfig() {
     *
    ImmutableMap.Builder<String, Object> configBuilder = ImmutableMap.builder();
      }
            serviceConfig = convertCustomConfig(
    static class MaxRecursionReachedException extends Exception {
     */
   * Builds a service config JSON object for the weighted_round_robin load balancer config based on
        throws ResourceInvalidException {
    }
      configBuilder.put(MIN_RING_SIZE_FIELD_NAME, minRingSize.doubleValue());
    }
    /**
 * the legacy approach. The new configuration approach is explained in detail in the <a href="
        } catch (InvalidProtocolBufferException e) {
   */
      throws ResourceInvalidException {

import com.google.protobuf.Struct;
    if (oobReportingPeriod != null) {
     * Converts a custom UDPA (legacy) TypedStruct LB config to service config format.
            serviceConfig = convertPickFirstConfig(typedConfig.unpack(PickFirst.class));
    }
 * Copyright 2022 The gRPC Authors
    }
  private static ImmutableMap<String, ?> buildWrrConfig(String blackoutPeriod,
          if (enableLeastRequest) {

   * Builds a service config JSON object for the pick_first load balancer config based on the
          logger.log(XdsLogLevel.WARNING, "Policy {0} not found in the LB registry, skipping",
  /**
 *
    if (maxRingSize != null) {
 * Licensed under the Apache License, Version 2.0 (the "License");
import com.google.common.collect.ImmutableList;
      }
 *
      }
    }
        LoadBalancingPolicy loadBalancingPolicy, int recursionDepth)
            wrr.hasBlackoutPeriod() ? Durations.toString(wrr.getBlackoutPeriod()) : null,
        throws ResourceInvalidException {
     * config message.
import io.grpc.xds.client.XdsLogger.XdsLogLevel;
   * given config values.

    }
        throws ResourceInvalidException {
    private static ImmutableMap<String, ?> convertToServiceConfig(
  static class LoadBalancingPolicyConverter {
    @SuppressWarnings("unchecked")
      if (customConfigTypeName.contains("/")) {
          } else if (typedConfig.is(WrrLocality.class)) {
 * https://github.com/grpc/proposal/blob/master/A52-xds-custom-lb-policies.md">Custom LB Policies
    }
import io.envoyproxy.envoy.config.cluster.v3.LoadBalancingPolicy.Policy;
  }
        rawJsonConfig = JsonParser.parse(JsonFormat.printer().print(configStruct));
    private static ImmutableMap<String, ?> convertCustomConfig(
    ImmutableMap.Builder<String, Object> configBuilder = ImmutableMap.builder();
      } catch (IllegalArgumentException ex) {
   */
                                                        Float errorUtilizationPenalty) {
                recursionDepth);
import io.grpc.xds.client.XdsLogger;
    /**
import com.google.common.collect.ImmutableMap;
    /**
      LeastRequestLbConfig lbConfig = cluster.getLeastRequestLbConfig();
    return ImmutableMap.of(ROUND_ROBIN_FIELD_NAME, ImmutableMap.of());
      return buildRoundRobinConfig();
        default:
          } else if (typedConfig.is(com.github.udpa.udpa.type.v1.TypedStruct.class)) {
        if (serviceConfig == null || LoadBalancerRegistry.getDefaultRegistry()
  static final String ENABLE_OOB_LOAD_REPORT = "enableOobLoadReport";
    static ImmutableMap<String, ?> convertToServiceConfig(Cluster cluster,
    }
import io.envoyproxy.envoy.extensions.load_balancing_policies.ring_hash.v3.RingHash;
          ringHash.hasMinimumRingSize() ? ringHash.getMinimumRingSize().getValue() : null,

    return ImmutableMap.<String, Object>builder().put(WRR_LOCALITY_FIELD_NAME,
      configBuilder.put(WEIGHT_EXPIRATION_PERIOD, weightExpirationPeriod);
 */
import com.google.common.collect.Iterables;
      return ImmutableMap.of(parseCustomConfigTypeName(configTypedStruct.getTypeUrl()),
      for (Policy policy : loadBalancingPolicy.getPoliciesList()) {
   * Builds a service config JSON object for the ring_hash load balancer config based on the given
 *
      ImmutableMap<String, ?> serviceConfig = null;
          }

    if (weightExpirationPeriod != null) {

          leastRequest.hasChoiceCount() ? leastRequest.getChoiceCount().getValue() : null);
     */
          } else if (typedConfig.is(LeastRequest.class)) {
            wrr.hasEnableOobLoadReport() ? wrr.getEnableOobLoadReport().getValue() : null,
    }
            customConfigTypeName.lastIndexOf("/") + 1);

      // configuration for later validation.
            serviceConfig = convertLeastRequestConfig(typedConfig.unpack(LeastRequest.class));
      configBuilder.put(ENABLE_OOB_LOAD_REPORT, enableOobLoadReport);
 * is also supported. Note that if this field is used, it will override any configuration set using
        throws ResourceInvalidException, MaxRecursionReachedException {
  }

                                                        String weightUpdatePeriod,
import io.grpc.xds.client.XdsResourceType.ResourceInvalidException;
        throw new ResourceInvalidException("Maximum LB config recursion depth reached", e);
        configBuilder.buildOrThrow());
   * config values.
      } catch (IOException e) {
        case RING_HASH:
          return buildWrrLocalityConfig(buildRoundRobinConfig());
    }
              typedConfig.getTypeUrl());
     */
}
        com.github.xds.type.v3.TypedStruct configTypedStruct)
import io.envoyproxy.envoy.extensions.load_balancing_policies.least_request.v3.LeastRequest;
import io.envoyproxy.envoy.extensions.load_balancing_policies.client_side_weighted_round_robin.v3.ClientSideWeightedRoundRobin;
     */
      return rawJsonConfig;
    // Used to signal that the LB config goes too deep.

        }
 * See the License for the specific language governing permissions and


  static final String CHOICE_COUNT_FIELD_NAME = "choiceCount";
      if (!(rawJsonConfig instanceof Map)) {
    }
    }
            wrr.hasErrorUtilizationPenalty() ? wrr.getErrorUtilizationPenalty().getValue() : null);


   * Builds a service config JSON wrr_locality by wrapping another policy config.
      return buildRingHashConfig(
     */
    ImmutableMap.Builder<String, Object> configBuilder = ImmutableMap.builder();
/*
import io.envoyproxy.envoy.extensions.load_balancing_policies.wrr_locality.v3.WrrLocality;
 * Supports both the "legacy" configuration style and the new, more advanced one that utilizes the
        } else {
   * given config values.
    if (cluster.hasLoadBalancingPolicy()) {
      try {
     */
     * Converts a ring_hash {@link Any} configuration to service config format.
        throw new ResourceInvalidException("Unable to parse custom LB config JSON", e);
  static final String MAX_RING_SIZE_FIELD_NAME = "maxRingSize";
            ClientSideWeightedRoundRobin wrr) throws ResourceInvalidException {
  /**
    }
          } else if (typedConfig.is(RoundRobin.class)) {
    // compatibility we will fall back to using the old lb_policy field if the new field is not set.
    /**
                                                        String oobReportingPeriod,
  static final String WEIGHT_EXPIRATION_PERIOD = "weightExpirationPeriod";
   * Responsible for converting from a {@code envoy.config.cluster.v3.LoadBalancingPolicy} proto
      return LegacyLoadBalancingPolicyConverter.convertToServiceConfig(cluster, enableLeastRequest);
      }
    /**
  static final String CHILD_POLICY_FIELD = "childPolicy";
      ImmutableMap<String, ?> childConfig) {

        throw new MaxRecursionReachedException();
      configBuilder.put(WEIGHT_UPDATE_PERIOD, weightUpdatePeriod);
  static final String SHUFFLE_ADDRESS_LIST_FIELD_NAME = "shuffleAddressList";
      // The hash function needs to be validated here as it is not exposed in the returned
        boolean enableLeastRequest) throws ResourceInvalidException {
            + ex.getMessage());
    private static ImmutableMap<String, ?> convertCustomConfig(
      static final long serialVersionUID = 1L;
    }
    if (weightUpdatePeriod != null) {
import io.grpc.internal.JsonParser;
      }
    if (blackoutPeriod != null) {

   */
          (Map<String, ?>) parseCustomConfigJson(configTypedStruct.getValue()));
    private static ImmutableMap<String, ?> convertWrrLocalityConfig(WrrLocality wrrLocality,
     * Print the config Struct into JSON and then parse that into our internal representation.
    // The new load_balancing_policy will always be used if it is set, but for backward
     * Creates a new least_request service config JSON object based on the old {@link

import io.envoyproxy.envoy.extensions.load_balancing_policies.pick_first.v3.PickFirst;
  }
    } else {
   */
 * <p>The new approach is to set the load_balancing_policy field that contains both the policy
    private static ImmutableMap<String, ?> convertLeastRequestConfig(LeastRequest leastRequest)
        return LoadBalancingPolicyConverter.convertToServiceConfig(cluster.getLoadBalancingPolicy(),
  }
    /**
        case LEAST_REQUEST:
  private static ImmutableMap<String, ?> buildPickFirstConfig(boolean shuffleAddressList) {


 *
            serviceConfig = convertWrrLocalityConfig(typedConfig.unpack(WrrLocality.class),

      return buildLeastRequestConfig(
    }
 * gRFC</a>
      throw new ResourceInvalidException(
   * Factory method for creating a new {link LoadBalancerConfigConverter} for a given xDS {@link
import io.grpc.xds.LoadBalancerConfigFactory.LoadBalancingPolicyConverter.MaxRecursionReachedException;
          } else if (typedConfig.is(com.github.xds.type.v3.TypedStruct.class)) {
  private static ImmutableMap<String, ?> buildWrrLocalityConfig(
     * @throws ResourceInvalidException If the {@link Cluster} has an invalid LB configuration.
   */
    configBuilder.put(SHUFFLE_ADDRESS_LIST_FIELD_NAME, shuffleAddressList);
   */
     * Converts a wrr_locality {@link Any} configuration to service config format.

      return ImmutableMap.of(parseCustomConfigTypeName(configTypedStruct.getTypeUrl()),

    /**
          lbConfig.hasMinimumRingSize() ? (Long) lbConfig.getMinimumRingSize().getValue() : null,
   * Builds a service config JSON object for the least_request load balancer config based on the
    /**
        throws ResourceInvalidException, MaxRecursionReachedException {

            return buildWrrLocalityConfig(convertLeastRequestConfig(cluster));
 * xDS "typed extension" mechanism.

  static final String BLACK_OUT_PERIOD = "blackoutPeriod";
          } else if (typedConfig.is(ClientSideWeightedRoundRobin.class)) {
          (Map<String, ?>) parseCustomConfigJson(configTypedStruct.getValue()));
    if (choiceCount != null) {
      } catch (MaxRecursionReachedException e) {

import com.google.protobuf.util.JsonFormat;
 * you may not use this file except in compliance with the License.
    return ImmutableMap.of(PICK_FIRST_FIELD_NAME, configBuilder.buildOrThrow());
  private static final XdsLogger logger = XdsLogger.withLogId(
/**
     * "Converts" a pick_first configuration to service config format.
     */
        Any typedConfig = policy.getTypedExtensionConfig().getTypedConfig();
  static final String ERROR_UTILIZATION_PENALTY = "errorUtilizationPenalty";
  }
      configBuilder.put(OOB_REPORTING_PERIOD, oobReportingPeriod);
   * Cluster}.
        throws ResourceInvalidException {
    /**

    }

     * Factory method for creating a new {link LoadBalancerConfigConverter} for a given xDS {@link
          } else if (typedConfig.is(PickFirst.class)) {
     */
      return customConfigTypeName;
  static final String WEIGHT_UPDATE_PERIOD = "weightUpdatePeriod";
  }
    return ImmutableMap.of(WeightedRoundRobinLoadBalancerProvider.SCHEME,
        throws ResourceInvalidException {
        ImmutableMap.of(CHILD_POLICY_FIELD, ImmutableList.of(childConfig))).buildOrThrow();
        case ROUND_ROBIN:
          return convertRingHashConfig(cluster);
      return buildRingHashConfig(
              "Unable to unpack typedConfig for: " + typedConfig.getTypeUrl(), e);
    private static ImmutableMap<String, ?> convertRingHashConfig(RingHash ringHash)
      }
        throw new ResourceInvalidException(
    private static String parseCustomConfigTypeName(String customConfigTypeName) {
package io.grpc.xds;
  static final String OOB_REPORTING_PERIOD = "oobReportingPeriod";
  /**
  }
     */
    if (minRingSize != null) {
import io.grpc.InternalLogId;
            serviceConfig = convertCustomConfig(
      try {
  /**

    }
   * Builds an empty service config JSON config object for round robin (it is not configurable).
      }
                typedConfig.unpack(ClientSideWeightedRoundRobin.class));
                typedConfig.unpack(com.github.xds.type.v3.TypedStruct.class));
    }
            .getProvider(Iterables.getOnlyElement(serviceConfig.keySet())) == null) {
    /**
  }
            wrr.hasOobReportingPeriod() ? Durations.toString(wrr.getOobReportingPeriod()) : null,
        int recursionDepth)

    private static ImmutableMap<String, ?> convertPickFirstConfig(PickFirst pickFirst) {
 * limitations under the License.

  static final String ROUND_ROBIN_FIELD_NAME = "round_robin";
    }
 *     http://www.apache.org/licenses/LICENSE-2.0
  static final String WRR_LOCALITY_FIELD_NAME = "wrr_locality_experimental";
   * message to a gRPC service config format.

          ringHash.hasMaximumRingSize() ? ringHash.getMaximumRingSize().getValue() : null);

    private static final int MAX_RECURSION = 16;
        throw new ResourceInvalidException(

      configBuilder.put(ERROR_UTILIZATION_PENALTY, errorUtilizationPenalty);

    @SuppressWarnings("unchecked")
        // is the name of the policy. A Load balancer with this name must exist in the registry.
import com.google.protobuf.InvalidProtocolBufferException;
      if (RingHash.HashFunction.XX_HASH != ringHash.getHashFunction()) {
  private static ImmutableMap<String, ?> buildLeastRequestConfig(Integer choiceCount) {
      return buildPickFirstConfig(pickFirst.getShuffleAddressList());
        try {
    /**
                typedConfig.unpack(com.github.udpa.udpa.type.v1.TypedStruct.class));
  static ImmutableMap<String, ?> newConfig(Cluster cluster, boolean enableLeastRequest)
                ? Durations.toString(wrr.getWeightExpirationPeriod()) : null,
      return buildWrrLocalityConfig(
 * Unless required by applicable law or agreed to in writing, software
import io.envoyproxy.envoy.config.cluster.v3.Cluster.LeastRequestLbConfig;
          throw new ResourceInvalidException(
    if (errorUtilizationPenalty != null) {
            "Cluster " + cluster.getName() + ": invalid ring hash function: " + lbConfig);

          continue;
    return ImmutableMap.of(LEAST_REQUEST_FIELD_NAME, configBuilder.buildOrThrow());
  }
 * <p>Legacy configuration is done by setting the lb_policy enum field and any supporting
          // TODO: support least_request once it is added to the envoy protos.
            0);

                                                        Boolean enableOobLoadReport,
    }
   * policy specific fields in Cluster.
        throw new ResourceInvalidException("Custom LB config does not contain a JSON object");
          lbConfig.hasMaximumRingSize() ? (Long) lbConfig.getMaximumRingSize().getValue() : null);
            "Invalid ring hash function: " + ringHash.getHashFunction());

     * Cluster}.
     */
        throw new ResourceInvalidException("Invalid duration in weighted round robin config: "
      InternalLogId.allocate("xds-client-lbconfig-factory", null));
        }
  /**
      }
      configBuilder.put(MAX_RING_SIZE_FIELD_NAME, maxRingSize.doubleValue());

      if (lbConfig.getHashFunction() != RingHashLbConfig.HashFunction.XX_HASH) {
      if (recursionDepth > MAX_RECURSION) {
     */
 * configuration fields needed by the particular policy.
            serviceConfig = convertRoundRobinConfig();
  static final String RING_HASH_FIELD_NAME = "ring_hash_experimental";
 * Creates service config JSON  load balancer config objects for a given xDS Cluster message.
     */
 *
   *
 * selection as well as any supporting configuration data. Providing a list of acceptable policies
          "Cluster " + cluster.getName() + ": unsupported lb policy: " + cluster.getLbPolicy());
    ImmutableMap.Builder<String, Object> configBuilder = ImmutableMap.builder();
            serviceConfig = convertWeightedRoundRobinConfig(

 */
      }
  /**
            wrr.hasWeightExpirationPeriod()
   * Builds a JSON LB configuration based on the old style of using the xDS Cluster proto message.
    }
            wrr.hasWeightUpdatePeriod() ? Durations.toString(wrr.getWeightUpdatePeriod()) : null,
        throws ResourceInvalidException {
    }
      // then we have an invalid LB policy configuration.
     * LeastRequestLbConfig} config message.
