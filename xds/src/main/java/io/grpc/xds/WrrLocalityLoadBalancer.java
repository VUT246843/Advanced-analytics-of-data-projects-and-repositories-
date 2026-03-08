 * {@link io.grpc.LoadBalancer.ResolvedAddresses}.
      return MoreObjects.toStringHelper(this).add("childConfig", childConfig).toString();

  private final XdsLogger logger;
  public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
        resolvedAddresses.toBuilder()
        = (WrrLocalityConfig) resolvedAddresses.getLoadBalancingPolicyConfig();
    }
      this.childConfig = childConfig;
 * you may not use this file except in compliance with the License.
    }
  /**
      } else if (!localityWeights.get(locality).equals(localityWeight)) {
    @Override

            .setLoadBalancingPolicyConfig(switchConfig)
 * it with a child policy in its configuration and locality weights it gets from an attribute in
      if (locality == null) {
        helper.updateBalancingState(TRANSIENT_FAILURE,
    switchLb = new GracefulSwitchLoadBalancer(helper);

      if (this == o) {
import java.util.Objects;
    final Object childConfig;
 * distributed under the License is distributed on an "AS IS" BASIS,
 * This load balancer acts as a parent for the {@link WeightedTargetLoadBalancer} and configures
        logger.log(XdsLogLevel.WARNING,
      }
import io.grpc.LoadBalancer;
    // The configuration with the child policy is combined with the locality weights
      WrrLocalityConfig that = (WrrLocalityConfig) o;
  WrrLocalityLoadBalancer(Helper helper, LoadBalancerRegistry lbRegistry) {
      }
        localityWeights.put(locality, localityWeight);
        Status unavailableStatus = Status.UNAVAILABLE.withDescription(
 *     http://www.apache.org/licenses/LICENSE-2.0
        return unavailableStatus;
  }
    logger.log(XdsLogLevel.INFO, "Created");
    switchLb.handleNameResolutionError(error);
 *
import io.grpc.InternalLogId;
 * Unless required by applicable law or agreed to in writing, software
      weightedPolicySelections.put(locality,
    Map<String, WeightedPolicySelection> weightedPolicySelections = new HashMap<>();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    logger = XdsLogger.withLogId(
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
            localityWeights.get(locality), localityWeight);
    // Weighted target LB expects a WeightedPolicySelection for each locality as it will create a
  private final LoadBalancerRegistry lbRegistry;
package io.grpc.xds;
    }
    // child LB for each.
import static io.grpc.xds.XdsLbPolicies.WEIGHTED_TARGET_POLICY_NAME;

    @Override
        new WeightedTargetConfig(weightedPolicySelections));

    }
        Status unavailableStatus = Status.UNAVAILABLE.withDescription(
import io.grpc.EquivalentAddressGroup;
    this.helper = checkNotNull(helper, "helper");
  }
    @Override
    this.lbRegistry = lbRegistry;
          new WeightedPolicySelection(localityWeights.get(locality),
 */
              wrrLocalityConfig.childConfig));
import static com.google.common.base.Preconditions.checkNotNull;
    }
        InternalLogId.allocate("xds-wrr-locality-lb", helper.getAuthority()));

            new FixedResultPicker(PickResult.withError(unavailableStatus)));
  @Override
import io.grpc.LoadBalancerRegistry;
    Map<String, Integer> localityWeights = new HashMap<>();
/*
import java.util.Map;
 * limitations under the License.

 *
        return false;
    return switchLb.acceptResolvedAddresses(
import static io.grpc.ConnectivityState.TRANSIENT_FAILURE;

    public int hashCode() {
    this(helper, LoadBalancerRegistry.getDefaultRegistry());
        return unavailableStatus;
      }
    Object switchConfig = GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(
      }
}

    logger.log(XdsLogLevel.WARNING, "Received name resolution error: {0}", error);
    WrrLocalityConfig wrrLocalityConfig

      if (!localityWeights.containsKey(locality)) {
      if (localityWeight == null) {
import com.google.common.base.MoreObjects;
import io.grpc.xds.WeightedTargetLoadBalancerProvider.WeightedTargetConfig;
    // A map of locality weights is built up from the locality weight attributes in each address.
      if (o == null || getClass() != o.getClass()) {
  public void handleNameResolutionError(Status error) {
import io.grpc.Status;

      }
  }

      Integer localityWeight = eagAttrs.get(XdsAttributes.ATTR_LOCALITY_WEIGHT);
 * You may obtain a copy of the License at
    switchLb.shutdown();
 *
    logger.log(XdsLogLevel.DEBUG, "Received resolution result: {0}", resolvedAddresses);
 * See the License for the specific language governing permissions and
  }
  @Override

    for (EquivalentAddressGroup eag : resolvedAddresses.getAddresses()) {

  }

  @Override
  WrrLocalityLoadBalancer(Helper helper) {



        lbRegistry.getProvider(WEIGHTED_TARGET_POLICY_NAME),
  static final class WrrLocalityConfig {
  private final GracefulSwitchLoadBalancer switchLb;
import io.grpc.util.GracefulSwitchLoadBalancer;

import io.grpc.xds.client.XdsLogger.XdsLogLevel;
                "wrr_locality error: no weight provided for locality " + locality);
  private final Helper helper;
    public boolean equals(Object o) {

    }


import java.util.HashMap;
            .build());
import io.grpc.xds.client.XdsLogger;
    for (String locality : localityWeights.keySet()) {
            "wrr_locality error: no locality provided");
      return Objects.hashCode(childConfig);
      Attributes eagAttrs = eag.getAttributes();
 * Copyright 2022 The gRPC Authors
    WrrLocalityConfig(Object childConfig) {
        return true;
        helper.updateBalancingState(TRANSIENT_FAILURE,
      return Objects.equals(childConfig, that.childConfig);
import io.grpc.xds.WeightedTargetLoadBalancerProvider.WeightedPolicySelection;
import io.grpc.Attributes;
   */
            "Locality {0} has both weights {1} and {2}, using weight {1}", locality,
   * The LB config for {@link WrrLocalityLoadBalancer}.
            new FixedResultPicker(PickResult.withError(unavailableStatus)));
final class WrrLocalityLoadBalancer extends LoadBalancer {
    public String toString() {
/**
      String locality = eagAttrs.get(EquivalentAddressGroup.ATTR_LOCALITY_NAME);
  public void shutdown() {
 */
    // to produce the weighted target LB config.
