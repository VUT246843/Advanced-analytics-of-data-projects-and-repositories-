      String lbAddrAuthority = lbAddr.getAttributes().get(GrpclbConstants.ATTR_LB_ADDR_AUTHORITY);
    if (newLbAddresses == null) {
    }
import static com.google.common.base.Preconditions.checkNotNull;
import com.google.common.annotations.VisibleForTesting;
  @Override
        newBackendServers);
import com.google.common.base.Stopwatch;
      Status unavailableStatus = Status.UNAVAILABLE.withDescription(
      Helper helper,
  }
  @Override
    }

 * See the License for the specific language governing permissions and
  @Override
      grpclbState = null;
 *
      Context context,

    return Status.OK;

    List<EquivalentAddressGroup> overrideAuthorityLbAddresses =
  }
    resetStates();
import io.grpc.Attributes;
 * You may obtain a copy of the License at
      grpclbState.requestConnection();
    this.backoffPolicyProvider = checkNotNull(backoffPolicyProvider, "backoffPolicyProvider");
      Attributes attrs = lbAddr.getAttributes().toBuilder()
        throw new AssertionError(
  }
    }
  @Override
 *     http://www.apache.org/licenses/LICENSE-2.0
import javax.annotation.Nullable;
  public void handleNameResolutionError(Status error) {

  private final BackoffPolicy.Provider backoffPolicyProvider;
 * Copyright 2016 The gRPC Authors
import java.util.Collections;
      config = newConfig;
  @Nullable
  private final Stopwatch stopwatch;
  GrpclbLoadBalancer(
          "No backend or balancer addresses found");
      grpclbState.shutdown();
    recreateStates();

        Collections.unmodifiableList(resolvedAddresses.getAddresses());
 * you may not use this file except in compliance with the License.
      Stopwatch stopwatch,
  private void recreateStates() {

      return unavailableStatus;
import io.grpc.Context;
  }
  private final Helper helper;
    if (grpclbState != null) {
import io.grpc.grpclb.GrpclbState.Mode;
  public void requestConnection() {
    List<EquivalentAddressGroup> newBackendServers =
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    this.stopwatch = checkNotNull(stopwatch, "stopwatch");
    checkNotNull(grpclbState, "grpclbState");
class GrpclbLoadBalancer extends LoadBalancer {
      handleNameResolutionError(unavailableStatus);
import static com.google.common.base.Preconditions.checkState;
 */
      }
    return true;
  private final Context context;
import io.grpc.LoadBalancer;
    Attributes attributes = resolvedAddresses.getAttributes();
    if (grpclbState != null) {
import io.grpc.internal.BackoffPolicy;
 */
    }
 * A {@link LoadBalancer} that uses the GRPCLB protocol.
  GrpclbState getGrpclbState() {
    this.helper = checkNotNull(helper, "helper");
  @Override
      newConfig = DEFAULT_CONFIG;
  }
 *
import io.grpc.EquivalentAddressGroup;
    }
    }

            config, helper, context, subchannelPool, time, stopwatch, backoffPolicyProvider);
  private GrpclbConfig config = DEFAULT_CONFIG;
package io.grpc.grpclb;
  }
  @VisibleForTesting

import io.grpc.Status;
          .build();
 * distributed under the License is distributed on an "AS IS" BASIS,
    resetStates();
/*
    for (EquivalentAddressGroup lbAddr : newLbAddresses) {
 *
      newLbAddresses = Collections.emptyList();
    this.subchannelPool = checkNotNull(subchannelPool, "subchannelPool");
 * Licensed under the Apache License, Version 2.0 (the "License");
      grpclbState.propagateError(error);
import java.util.List;

      BackoffPolicy.Provider backoffPolicyProvider) {
      if (lbAddrAuthority == null) {
  public void shutdown() {

  public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
  private final TimeProvider time;

          .set(EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE, lbAddrAuthority)
  private static final GrpclbConfig DEFAULT_CONFIG = GrpclbConfig.create(Mode.ROUND_ROBIN);
        new GrpclbState(

            "This is a bug: LB address " + lbAddr + " does not have an authority.");
import io.grpc.internal.TimeProvider;

        new ArrayList<>(newLbAddresses.size());
  private void resetStates() {
 * limitations under the License.
 * Unless required by applicable law or agreed to in writing, software
    if (grpclbState != null) {

    if (!config.equals(newConfig)) {

      overrideAuthorityLbAddresses.add(new EquivalentAddressGroup(lbAddr.getAddresses(), attrs));
/**
    GrpclbConfig newConfig = (GrpclbConfig) resolvedAddresses.getLoadBalancingPolicyConfig();
    if (newConfig == null) {
 * or round-robin balancer.
      SubchannelPool subchannelPool,
  private final SubchannelPool subchannelPool;
 *
    return grpclbState;
    }
  }
    }

    List<EquivalentAddressGroup> newLbAddresses = attributes.get(GrpclbConstants.ATTR_LB_ADDRS);
    grpclbState =
    grpclbState.handleAddresses(Collections.unmodifiableList(overrideAuthorityLbAddresses),

}
import io.grpc.ChannelLogger.ChannelLogLevel;
  }
  private GrpclbState grpclbState;
      TimeProvider time,
    checkState(grpclbState == null, "Should've been cleared");
    this.context = checkNotNull(context, "context");
    this.time = checkNotNull(time, "time provider");
  // All mutable states in this class are mutated ONLY from Channel Executor
      recreateStates();

  @Nullable
    if (newLbAddresses.isEmpty() && resolvedAddresses.getAddresses().isEmpty()) {
import java.util.ArrayList;
 * <p>Optionally, when requested by the naming system, will delegate the work to a local pick-first
  public boolean canHandleEmptyAddressListFromNameResolution() {
  }

      helper.getChannelLogger().log(ChannelLogLevel.INFO, "Config: " + newConfig);
