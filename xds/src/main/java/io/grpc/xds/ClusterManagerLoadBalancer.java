              TimeUnit.MINUTES,
    }
      }
  @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

      logger.log(XdsLogLevel.DEBUG, "Child balancer {0} reactivated", getKey());
      childAddresses.put(childPolicy.getKey(), addresses);
   * Using the state of all children will calculate the current connectivity state,
  @VisibleForTesting
      ResolvedAddresses addresses = resolvedAddresses.toBuilder()
  // 15 minutes is long enough for a reboot and the services to restart while not so long that
  }
    }
          return;
    return childAddresses;
          TRANSIENT_FAILURE, new FixedResultPicker(PickResult.withError(error)));
    }
import io.grpc.Status;
import java.util.HashMap;


   * and removes the child from the petiole policy when it is triggered.

      ClusterManagerLbState state = (ClusterManagerLbState) rawState;
    this.timeService = checkNotNull(helper.getScheduledExecutorService(), "timeService");
        if (getCurrentState() == ConnectivityState.SHUTDOWN) {
  }
}
      @Override
          state.deactivateChild();
        }
  /**
              PickResult.withError(
    for (ChildLbState childLbState : getChildLbStates()) {

        if (state.deletionTimer == null) {
    }
    void deactivateChild() {
    }
          state.reactivateChild();
        @Override
    }
 * Copyright 2020 The gRPC Authors
      if (deletionTimer != null) {

        SubchannelPicker childPicker = childPickers.get(clusterName);
    public ClusterManagerLbState(Object key, LoadBalancer.Factory policyFactory) {

      }

      getHelper().updateBalancingState(
  // many children are waiting for cleanup.

    ConnectivityState overallState = null;
  }
    for (ChildLbState rawState : getChildLbStates()) {
   * {@link Helper#updateBalancingState(ConnectivityState, SubchannelPicker)}.
        "Received cluster_manager lb config: child names={0}", config.childPolicies.keySet());
      super.shutdown();
  protected Map<Object, ResolvedAddresses> createChildAddressesMap(
        if (deletionTimer == null && !resolvingAddresses) {
import static com.google.common.base.Preconditions.checkNotNull;
            args.getCallOptions().getOption(XdsNameResolver.CLUSTER_SELECTION_KEY);
    for (Map.Entry<String, Object> childPolicy : config.childPolicies.entrySet()) {
   */
        InternalLogId.allocate("cluster_manager-lb", helper.getAuthority()));
      logger.log(XdsLogLevel.DEBUG, "Child balancer {0} deactivated", getKey());
      deletionTimer = null;
                  Status.UNAVAILABLE.withDescription("CDS encountered error: unable to find "
  protected ChildLbState createChildLbState(Object key) {
 *
  protected SubchannelPicker getSubchannelPicker(Map<Object, SubchannelPicker> childPickers) {
 *     http://www.apache.org/licenses/LICENSE-2.0
        // Inactive child
  static final class GracefulSwitchLoadBalancerFactory extends LoadBalancer.Factory {
import java.util.concurrent.ScheduledExecutorService;
  public void handleNameResolutionError(Status error) {
import io.grpc.xds.client.XdsLogger.XdsLogLevel;
        state.getLb().handleNameResolutionError(error);
        }
    if (overallState != null) {
 *
      getHelper().updateBalancingState(overallState, getSubchannelPicker(childPickers));
        if (state.deletionTimer != null) {

  private final XdsLogger logger;
          syncContext.schedule(
class ClusterManagerLoadBalancer extends MultiChildLoadBalancer {
    }
import static io.grpc.ConnectivityState.TRANSIENT_FAILURE;

 * distributed under the License is distributed on an "AS IS" BASIS,
 * limitations under the License.
/*

      }
      @Override
        // when the child instance exits deactivated state.
        deletionTimer.cancel();
   * This differs from the base class in the use of the deletion timer.  When it is deactivated,
 */
    logger.log(XdsLogLevel.WARNING, "Received name resolution error: {0}", error);
              new DeletionTask(),
      } else {
  }
import io.grpc.util.MultiChildLoadBalancer;
        }
        return childPicker.pickSubchannel(args);
   * rather than immediately calling shutdown it starts a timer.  If shutdown or reactivate
        }
    Map<Object, ResolvedAddresses> childAddresses = new HashMap<>();

          acceptResolvedAddresses(lastResolvedAddresses);
          .setLoadBalancingPolicyConfig(childPolicy.getValue())
 */
      }
    static final LoadBalancer.Factory INSTANCE = new GracefulSwitchLoadBalancerFactory();
  }
              timeService);
        }
import io.grpc.SynchronizationContext.ScheduledHandle;

    }
 * You may obtain a copy of the License at

 * you may not use this file except in compliance with the License.
    final Map<Object, SubchannelPicker> childPickers = new HashMap<>();
      childPickers.put(childLbState.getKey(), childLbState.getCurrentPicker());
    logger.log(XdsLogLevel.INFO, "Created");
      }
 * <p>Note that this LB does not automatically reconnect children who go into IDLE status
    }
  @Override
  @Override
    }
        }
                                       final SubchannelPicker newPicker) {
        if (state.deletionTimer.isPending()) {
        public void run() {
  private ResolvedAddresses lastResolvedAddresses;
      deletionTimer.cancel();
      public PickResult pickSubchannel(PickSubchannelArgs args) {
 * The top-level load balancing policy for use in XDS.
        XdsLogLevel.INFO,
      return new ClusterManagerChildHelper();
    // Reactivate children with config; deactivate children without config

        if (childPicker == null) {
import java.util.Map;
  protected final SynchronizationContext syncContext;
    this.syncContext = checkNotNull(helper.getSynchronizationContext(), "syncContext");
    void reactivateChild() {
import java.util.Map.Entry;
  ClusterManagerLoadBalancer(Helper helper) {
        deletionTimer = null;
import io.grpc.util.GracefulSwitchLoadBalancer;
    @Override
import io.grpc.LoadBalancer;
    if (gotoTransientFailure) {
/**
  }
      overallState = aggregateState(overallState, childLbState.getCurrentState());
      super(key, policyFactory);
      }

                      + "available subchannel for cluster " + clusterName));
          return
      assert deletionTimer == null;
  protected void updateOverallBalancingState() {
import io.grpc.ConnectivityState;
          .build();
        resolvedAddresses.getLoadBalancingPolicyConfig();
        // Active child

        // will be updated at the end of it, and we don't need to trigger that update here.
 * Unless required by applicable law or agreed to in writing, software
              DELAYED_CHILD_DELETION_TIME_MINUTES,

    super(helper);
import com.google.common.annotations.VisibleForTesting;
    };

import io.grpc.xds.client.XdsLogger;
    }
import com.google.common.base.MoreObjects;
  }
 * This policy does not immediately delete its children.  Instead, it marks them deactivated
    boolean gotoTransientFailure = true;
      public void updateBalancingState(final ConnectivityState newState,
        continue;
        String clusterName =
    for (ChildLbState state : getChildLbStates()) {
   */
    }
    public LoadBalancer newLoadBalancer(LoadBalancer.Helper helper) {
 * See the License for the specific language governing permissions and
          childAddresses.put(state.getKey(), null); // Preserve child, without config update

    return new SubchannelPicker() {
  }
        setCurrentState(newState);
 * Licensed under the Apache License, Version 2.0 (the "License");
    logger = XdsLogger.withLogId(
  private final ScheduledExecutorService timeService;
  public static final int DELAYED_CHILD_DELETION_TIME_MINUTES = 15;
 *
        setCurrentPicker(newPicker);
        gotoTransientFailure = false;
      if (((ClusterManagerLbState) childLbState).deletionTimer != null) {
    lastResolvedAddresses = resolvedAddresses;
    @Override
    protected ChildLbStateHelper createChildHelper() {

    return new ClusterManagerLbState(key, GracefulSwitchLoadBalancerFactory.INSTANCE);
 *
        return MoreObjects.toStringHelper(this).add("pickers", childPickers).toString();
      class DeletionTask implements Runnable {
  /**
 * and starts a timer for deletion.  If a subsequent address update restores the child, then it is
      }
  private class ClusterManagerLbState extends ChildLbState {
import java.util.concurrent.TimeUnit;
      assert deletionTimer != null;

    private class ClusterManagerChildHelper extends ChildLbStateHelper {
        }
 * remove and then add back a server as machines are rebooted or repurposed for load management.
      }
    ClusterManagerConfig config = (ClusterManagerConfig)

    @Nullable
    ScheduledHandle deletionTimer;
        // If we are already in the process of resolving addresses, the overall balancing state



package io.grpc.xds;
  @Override
   * are called before the timer fires, the timer is canceled.  Otherwise, time timer calls shutdown

      deletionTimer =
import io.grpc.InternalLogId;
        // Subchannel picker and state are saved, but will only be propagated to the channel
      public String toString() {
      return new GracefulSwitchLoadBalancer(helper);
   * update currentConnectivityState, generate a picker and then call
      @Override
      if (config.childPolicies.containsKey(state.getKey())) {
      if (((ClusterManagerLbState) state).deletionTimer == null) {
    protected void shutdown() {
import javax.annotation.Nullable;
          updateOverallBalancingState();
    @Override
    }
import io.grpc.SynchronizationContext;


      currentConnectivityState = overallState;
    logger.log(
 * simply reactivated instead of built from scratch.  This is necessary because XDS can frequently
import io.grpc.xds.ClusterManagerLoadBalancerProvider.ClusterManagerConfig;
      ResolvedAddresses resolvedAddresses) {
