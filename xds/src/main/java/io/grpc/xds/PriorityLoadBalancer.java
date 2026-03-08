 * See the License for the specific language governing permissions and
    if (!newStatus.isOk()) {
      return lb.acceptResolvedAddresses(
 *

      }

      }
      currentConnectivityState = state;
          failOverTimer.cancel();
 * You may obtain a copy of the License at
    updateOverallState(lastPriority, child.connectivityState, child.picker);
    logger.log(XdsLogLevel.INFO, "Created");
          return;
    logger.log(XdsLogLevel.DEBUG, "All priority failed");
     * already exists.
    }

        if (newState.equals(CONNECTING) && !oldState.equals(newState)) {
    /**
        return Status.OK; // Give priority i time to connect.
          if (!failOverTimer.isPending() && seenReadyOrIdleSinceTransientFailure) {
import static io.grpc.ConnectivityState.READY;
      if (child.connectivityState.equals(CONNECTING)) {
      }
          }
import java.util.concurrent.ScheduledExecutorService;
/*
import io.grpc.util.ForwardingLoadBalancerHelper;
    for (int i = 0; i < priorityNames.size(); i++) {
import java.util.Collection;
        return;
  private final Helper helper;
      }
     */
    Collection<ChildLbState> childValues = new ArrayList<>(children.values());
      if (deletionTimer != null && deletionTimer.isPending()) {
        children.put(priority, child);

      this.priority = priority;
              .setLoadBalancingPolicyConfig(config.childConfigs.get(priority).childConfig)
import java.util.HashSet;
        failOverTimer.cancel();
    final String priority;
    for (int i = 0; i < priorityNames.size(); i++) {
      if (!children.containsKey(priority)) {
        if (childLbState != null) {
          resolvedAddresses.toBuilder()
        updateOverallState(priority, child.connectivityState, child.picker);
    String lastPriority = priorityNames.get(priorityNames.size() - 1);
          childLbState.deactivate();
    }
 *     http://www.apache.org/licenses/LICENSE-2.0
    /**
      }
      lb = new GracefulSwitchLoadBalancer(childHelper);
          return;
}
            helper.refreshNameResolution();
/**
        connectivityState = newState;
        }
    }
  private List<String> priorityNames;

    // Timer to fail over to the next priority if not connected in 10 sec. Scheduled only once at
          tearDown();
          // The child is deactivated.
  // List of priority names in order.
        }
      PriorityLbConfig config =
    }
 * Unless required by applicable law or agreed to in writing, software
    handlingResolvedAddresses = false;
        || !picker.equals(currentPicker)) {
    for (String priority : childKeys) {
        ChildLbState childLbState = children.get(priority);
    void deactivate() {
import io.grpc.xds.PriorityLoadBalancerProvider.PriorityLbConfig.PriorityChildConfig;
          failOverTimer.cancel();
import io.grpc.ConnectivityState;
            children.get(p).deactivate();
        @Override
  @Override
    void tearDown() {
import java.util.ArrayList;
      public void updateBalancingState(final ConnectivityState newState,
    logger = XdsLogger.withLogId(logId);
      if (child.connectivityState.equals(READY) || child.connectivityState.equals(IDLE)) {
    }
  }
      if (priorityNames.contains(child.priority)) {

    priorityNames = config.priorities;
    syncContext = helper.getSynchronizationContext();
import io.grpc.SynchronizationContext.ScheduledHandle;
    }
    final ChildHelper childHelper;


    boolean seenReadyOrIdleSinceTransientFailure = false;
        }
      ChildLbState child = children.get(priority);
  // the map.  Therefore copy values before looping over them.
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.SynchronizationContext;
      currentPriority = priority;

 * you may not use this file except in compliance with the License.
  }
  }
        if (!status.isOk()) {
    ChildLbState child = children.get(lastPriority);
      }
          String p = priorityNames.get(j);
    /**
          return;

final class PriorityLoadBalancer extends LoadBalancer {
    logger.log(XdsLogLevel.INFO, "Shutdown");
        return Status.OK;
        } else if (newState.equals(READY) || newState.equals(IDLE)) {
    priorityConfigs = config.childConfigs;
          status = newStatus;
        gotoTransientFailure = false;
      private final boolean ignoreReresolution;
  private final class ChildLbState {
    PriorityLbConfig config = (PriorityLbConfig) resolvedAddresses.getLoadBalancingPolicyConfig();
    boolean gotoTransientFailure = true;

      failOverTimer = syncContext.schedule(new FailOverTask(), 10, TimeUnit.SECONDS, executor);
          final SubchannelPicker newPicker) {
  }
    handlingResolvedAddresses = true;
  private final XdsLogger logger;
      }
          }
            failOverTimer = syncContext.schedule(new FailOverTask(), 10, TimeUnit.SECONDS,
  private ResolvedAddresses resolvedAddresses;
      }
  private void updateOverallState(
    Status updateResolvedAddresses() {

     */

          helper.refreshNameResolution();

import java.util.List;
      }
     * {@code priorities} list, due to either config update or balancing state update.
    }
      }
    ConnectivityState connectivityState = CONNECTING;
      ChildHelper(boolean ignoreReresolution) {
    }
      }
        }
      }
        }

        Status newStatus = childLbState.updateResolvedAddresses();
      status = newStatus;
        } else if (newState.equals(TRANSIENT_FAILURE)) {
import io.grpc.Status;
      updateOverallState(
      lb.shutdown();

    logger.log(XdsLogLevel.DEBUG, "Received resolution result: {0}", resolvedAddresses);
      if (failOverTimer.isPending()) {
    if (!Objects.equals(priority, currentPriority) || !state.equals(currentConnectivityState)
      if (childLbState != null) {
        logger.log(XdsLogLevel.DEBUG, "Priority {0} failed over to next", priority);
    this.resolvedAddresses = resolvedAddresses;
        logger.log(XdsLogLevel.DEBUG, "Priority reactivated: {0}", priority);
        child.lb.handleNameResolutionError(error);

  // Set to true if currently in the process of handling resolved addresses.
     * Called either when the child is just created and in this case updated with the cached {@code
        updateOverallState(priority, child.connectivityState, child.picker);
          (PriorityLbConfig) resolvedAddresses.getLoadBalancingPolicyConfig();

        }
  }
      if (!prioritySet.contains(priority)) {
import static io.grpc.ConnectivityState.CONNECTING;
  private boolean handlingResolvedAddresses;
        deletionTimer.cancel();

          if (!status.isOk()) {
import io.grpc.xds.PriorityLoadBalancerProvider.PriorityLbConfig;

          delegate().refreshNameResolution();
        // Calling the child's updateResolvedAddresses() can result in tryNextPriority() being
      helper.updateBalancingState(state, picker);
        // If we are currently handling newly resolved addresses, let's not try to reconfigure as
              .setAddresses(AddressFilter.filter(resolvedAddresses.getAddresses(), priority))
     */


  // Config for each priority.
        if (deletionTimer != null && deletionTimer.isPending()) {
          null, TRANSIENT_FAILURE, new FixedResultPicker(PickResult.withError(error)));
    InternalLogId logId = InternalLogId.allocate("priority-lb", helper.getAuthority());
  // 0 up to the selected priority. An entry is only deleted 15 minutes after its deactivation.
      @Override
  private ConnectivityState currentConnectivityState;
     * Called when either the child is removed by config update, or a higher priority becomes READY.
        if (!children.containsKey(priority)) {
  // Includes all active and deactivated children. Mutable. New entries are only added from priority
      if (deletionTimer != null && deletionTimer.isPending()) {
    }
  @Override
      }
 * Licensed under the Apache License, Version 2.0 (the "License");
      if (deletionTimer != null && deletionTimer.isPending()) {
  private SubchannelPicker currentPicker;
      child.tearDown();
        updateOverallState(priority, child.connectivityState, child.picker);
 * limitations under the License.
        logger.log(XdsLogLevel.DEBUG, "Shifted to priority {0}", priority);

      public void run() {
          Status status = tryNextPriority();
        Status status = tryNextPriority();
  private Map<String, PriorityChildConfig> priorityConfigs;
        if (!handlingResolvedAddresses) {
    for (ChildLbState child : childValues) {
  @Override
    this.helper = checkNotNull(helper, "helper");
      @Override
        picker = newPicker;
    }
        if (!ignoreReresolution) {
          seenReadyOrIdleSinceTransientFailure = false;
  }
import java.util.concurrent.TimeUnit;

    Collection<ChildLbState> childValues = new ArrayList<>(children.values());
import java.util.Set;
  PriorityLoadBalancer(Helper helper) {
      }
import java.util.HashMap;
    executor = helper.getScheduledExecutorService();
          children.remove(priority);
        }
    // deactivated.
  public void shutdown() {
  }
     * Called when the child becomes a priority that is or appears before the first READY one in the
  private final Map<String, ChildLbState> children = new HashMap<>();
    final GracefulSwitchLoadBalancer lb;

  public void handleNameResolutionError(Status error) {

                executor);
        deletionTimer.cancel();
        ConnectivityState oldState = connectivityState;
      deletionTimer = syncContext.schedule(new DeletionTask(), 15, TimeUnit.MINUTES, executor);
      childHelper = new ChildHelper(ignoreReresolution);
      protected Helper delegate() {
import static io.grpc.ConnectivityState.TRANSIENT_FAILURE;
    }
 *
          seenReadyOrIdleSinceTransientFailure = true;
        return Status.OK;
    ArrayList<String> childKeys = new ArrayList<>(children.keySet());
      }
    logger.log(XdsLogLevel.WARNING, "Received name resolution error: {0}", error);
    children.clear();
        return helper;
  // Note that calling into a child can cause the child to call back into the LB policy and modify
      @Override
        }
      child.reactivate();
          }
 *
    return status;
        }
        for (int j = i + 1; j < priorityNames.size(); j++) {
 */
      @Nullable String priority, ConnectivityState state, SubchannelPicker picker) {
        }
    Status status = Status.OK;
  private final ScheduledExecutorService executor;
        public void run() {
    ScheduledHandle failOverTimer;
              .build());
        ChildLbState child =
      }
          if (children.containsKey(p)) {
  @Nullable private String currentPriority;
        }
import io.grpc.xds.client.XdsLogger;
 * Load balancer for priority policy. A <em>priority</em> represents a logical entity within a
    // child initialization.
            new ChildLbState(priority, priorityConfigs.get(priority).ignoreReresolution);
  private final SynchronizationContext syncContext;
    }

        // called recursively. We need to be sure to be done with processing here before it is
        if (deletionTimer != null && deletionTimer.isPending()) {
      public void refreshNameResolution() {
    }
    Set<String> prioritySet = new HashSet<>(config.priorities);
    }
import java.util.Map;
    }
    for (ChildLbState child : childValues) {
      }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    // Timer to delay shutdown and deletion of the priority. Scheduled whenever the child is
import io.grpc.util.GracefulSwitchLoadBalancer;
 * Copyright 2020 The gRPC Authors
    }
        // Child is created in CONNECTING with pending failOverTimer
        if (!newStatus.isOk()) {
    checkNotNull(config, "missing priority lb config");
        // called.
        return child.updateResolvedAddresses(); // Give priority i time to connect.
      if (child.failOverTimer.isPending()) {
      logger.log(XdsLogLevel.DEBUG, "Priority created: {0}", priority);
    return Status.OK;
package io.grpc.xds;
      currentPicker = picker;
        // the address handling process will take care of that to provide an atomic config update.
    final class FailOverTask implements Runnable {
  // Following fields are only null initially.
        updateOverallState(priority, child.connectivityState, child.picker);
    ChildLbState(final String priority, boolean ignoreReresolution) {
            // A child had a problem with the addresses/config. Request it to be refreshed
    void reactivate() {
    SubchannelPicker picker = new FixedResultPicker(PickResult.withNoResult());
     * resolvedAddresses}, or when priority lb receives a new resolved addresses while the child
      ChildLbState child = children.get(priority);
import io.grpc.InternalLogId;
    Status newStatus = tryNextPriority();
 * cluster for load balancing purposes.

    final class ChildHelper extends ForwardingLoadBalancerHelper {
      @Override
  private Status tryNextPriority() {
import static com.google.common.base.Preconditions.checkNotNull;
    if (gotoTransientFailure) {
import java.util.Objects;
    @Nullable ScheduledHandle deletionTimer;
      String priority = priorityNames.get(i);
      ChildLbState childLbState = children.get(priority);
import io.grpc.xds.client.XdsLogger.XdsLogLevel;
      logger.log(XdsLogLevel.DEBUG, "Priority deactivated: {0}", priority);
      class DeletionTask implements Runnable {
        this.ignoreReresolution = ignoreReresolution;
import static io.grpc.ConnectivityState.IDLE;
          // A child had a problem with the addresses/config. Request it to be refreshed
import io.grpc.LoadBalancer;
  public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
      String priority = priorityNames.get(i);
 */
      logger.log(XdsLogLevel.DEBUG, "Priority deleted: {0}", priority);
import javax.annotation.Nullable;
    for (String priority : priorityNames) {
