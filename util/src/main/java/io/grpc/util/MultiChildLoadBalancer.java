    }
    protected final void setCurrentState(ConnectivityState newState) {
        Status unavailableStatus = Status.UNAVAILABLE.withDescription(
      @Nullable ConnectivityState overallState, ConnectivityState childState) {
  }
}
      return childState;
      return key;
    protected final void setCurrentPicker(SubchannelPicker newPicker) {
    Map<Object, ChildLbState> oldStatesMap =
 * you may not use this file except in compliance with the License.
      ChildLbState childLbState = oldStatesMap.remove(entry.getKey());
  @Override
  }
  public void handleNameResolutionError(Status error) {
   * Override this if keys are not Endpoints or if child policies have configuration. Null map
        if (!resolvingAddresses) {
  protected final List<ChildLbState> getReadyChildren() {
    for (EquivalentAddressGroup eag : resolvedAddresses.getAddresses()) {

    @VisibleForTesting

          return;
        // This is expected to be very unlikely in practice
import com.google.common.collect.Iterables;
    try {

    public ChildLbState(Object key, LoadBalancer.Factory policyFactory) {
     * ChildLbStateHelper is the glue between ChildLbState and the helpers associated with the
          updateOverallBalancingState();
import io.grpc.internal.PickFirstLoadBalancerProvider;
    }
      }
        Status newStatus = childLbState.lb.acceptResolvedAddresses(addresses);
      if (childLbState == null) {
    public final ConnectivityState getCurrentState() {
    }

      return lb;
    // The network will often add noise to the creation order, but this avoids giving earlier
        childLbState = createChildLbState(entry.getKey());
          final SubchannelPicker newPicker) {
    }

      logger.log(Level.FINE, "Child balancer {0} deleted", key);
        Iterables.limit(c, pos));
    @Override
      }
  // Set to true if currently in the process of handling resolved addresses.
    return overallState;
   */
      }
    private final Object key;
   * this class.
 * ClusterManager or the petiole policies.  For internal use only.
       * Update current state and picker for this child and then use


      }
  }
      }
      return CONNECTING;

        if (currentState == SHUTDOWN) {
    }
  /**
    @Override
  public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
    logger.log(Level.FINE, "Received resolution result: {0}", resolvedAddresses);
      }
   *
 *     http://www.apache.org/licenses/LICENSE-2.0
    return childAddresses;
    public Endpoint(EquivalentAddressGroup eag) {
   */
    return Iterables.concat(
      if (eag.getAddresses().size() < 10) {
import io.grpc.ConnectivityState;
 *
    // Remaining entries in map are orphaned
      state.shutdown();
  private Status updateChildrenWithResolvedAddresses(
import io.grpc.EquivalentAddressGroup;
  protected static ConnectivityState aggregateState(
    @Override
package io.grpc.util;
    List<ChildLbState> activeChildren = new ArrayList<>();
import java.util.Random;
      return currentPicker;
import com.google.common.collect.Maps;
import java.util.logging.Level;
     *
    Map<Object, ResolvedAddresses> childAddresses =

      pos = UnsignedInts.remainder(seed, c.size());
   * petiole policy above and the PickFirstLoadBalancer's helper below.
  @VisibleForTesting
    // Create a map with the old values
   * values preserve the child without delivering the child an update.
        // If we are already in the process of resolving addresses, the overall balancing state
      } else {
  @Nullable
import java.util.Collection;
    /**
   * (ClusterManagerLB uses a String).
    @Override
    return helper;
      checkNotNull(eag, "eag");

      return addrs.toString();
     * Override for unique behavior such as delayed shutdowns of subchannels.
@Internal
  }
   */
    public boolean equals(Object other) {
    if (c.isEmpty()) {
      childAddresses.put(new Endpoint(eag), addresses);
    logger.log(Level.FINE, "Shutdown");
        handleNameResolutionError(unavailableStatus);

/**
    }
    }
   */
   * {@link Helper#updateBalancingState(ConnectivityState, SubchannelPicker)}.
          + ", lb: " + lb;
      int sum = 0;
  /**
    } else {
     * <p>The ChildLbState updates happen during updateBalancingState.  Otherwise, it is doing
import io.grpc.Attributes;
    public int hashCode() {
   * This represents the state of load balancer children.  Each endpoint (represented by an
    @VisibleForTesting

    private final LoadBalancer lb;
    protected class ChildLbStateHelper extends ForwardingLoadBalancerHelper {
   *   Override to completely replace the default logic or to do additional activities.
      childLbState.shutdown();
import java.util.List;
  protected final Helper getHelper() {
      resolvingAddresses = false;
import static io.grpc.ConnectivityState.CONNECTING;
    }
     * petiole policy above and the PickFirstLoadBalancer's helper below.
import static io.grpc.ConnectivityState.SHUTDOWN;

  @Override
    }
 * Copyright 2023 The gRPC Authors
    }
  }
     * simple forwarding.
    protected void shutdown() {
          .setLoadBalancingPolicyConfig(null)
  }
 * limitations under the License.
    Status status = Status.OK;
import static io.grpc.ConnectivityState.IDLE;
import io.grpc.LoadBalancer;
    for (ChildLbState childLbState : offsetIterable(newChildLbStates, OFFSET_SEED)) {
        }
      Map<Object, ResolvedAddresses> newChildAddresses = createChildAddressesMap(resolvedAddresses);
    return status;
      protected Helper delegate() {
    // Update the picker and our connectivity state
    // Use a random start position for child updates to weakly "shuffle" connection creation order.
import java.util.logging.Logger;
    }
import java.net.SocketAddress;
    }
   * Handle the name resolution error.

  @VisibleForTesting
    for (Map.Entry<Object, ResolvedAddresses> entry : newChildAddresses.entrySet()) {
          status = newStatus;
import static io.grpc.ConnectivityState.TRANSIENT_FAILURE;
      ResolvedAddresses addresses = newChildAddresses.get(childLbState.getKey());
   * <p>If you wish to store additional state information related to each subchannel, then extend
    }
    childLbStates = newChildLbStates;
      for (SocketAddress address : eag.getAddresses()) {
import java.util.Map;
   */
        }
        Iterables.skip(c, pos),
    return activeChildren;
    private ConnectivityState currentState;

   * Endpoint is an optimization to quickly lookup and compare EquivalentAddressGroup address sets.
      oldStatesMap.put(state.getKey(), state);
import com.google.common.annotations.VisibleForTesting;
    for (ChildLbState child : getChildLbStates()) {
        Maps.newLinkedHashMapWithExpectedSize(resolvedAddresses.getAddresses().size());

        return unavailableStatus;
   *
  public class ChildLbState {
          + ", picker type: " + currentPicker.getClass()
       */
    }
    public final LoadBalancer getLb() {
   * It ignores the attributes. Is used as a key for ChildLbState for most load balancers
        return false;
    public String toString() {
      return hashCode;

      this.currentState = SHUTDOWN;
  public void shutdown() {
      if (newChildAddresses.isEmpty()) {
public abstract class MultiChildLoadBalancer extends LoadBalancer {
          .build();
    return new ChildLbState(key, pickFirstLbProvider);

      lb.shutdown();

    /**
   * update fields, generate a picker and then call
 */
        // will be updated at the end of it, and we don't need to trigger that update here.
import com.google.common.primitives.UnsignedInts;
          + ", state = " + currentState
      resolvingAddresses = true;
    @SuppressWarnings("this-escape")
    if (overallState == null) {
        }
      pos = 0;
 * Unless required by applicable law or agreed to in writing, software
  protected boolean resolvingAddresses;
  /**


    }
      /**
      this.lb = policyFactory.newLoadBalancer(createChildHelper());
    logger.log(Level.FINE, "Created");
   */
    }
  protected static class Endpoint {

    for (ChildLbState childLbState : oldStatesMap.values()) {
    }
    if (currentConnectivityState != READY)  {
      if (this == other) {

     */
    }
  }
      return updateChildrenWithResolvedAddresses(newChildAddresses);
    }
      return currentState;
import java.util.ArrayList;

 * Licensed under the Apache License, Version 2.0 (the "License");
        addrs = eag.getAddresses();
/*
    private SubchannelPicker currentPicker = new FixedResultPicker(PickResult.withNoResult());
  protected ChildLbState createChildLbState(Object key) {

    List<ChildLbState> newChildLbStates = new ArrayList<>(newChildAddresses.size());
      // Handle error case
            "NameResolver returned no usable address. " + resolvedAddresses);

    }
      if (child.getCurrentState() == READY) {
    // Move ChildLbStates from the map to a new list (preserving the new map's order)
  private final Helper helper;
      }
  }
        Maps.newLinkedHashMapWithExpectedSize(childLbStates.size());
      helper.updateBalancingState(
      }
      if (!(other instanceof Endpoint)) {
  /**
    // TODO(okshiva): Fix 'this-escape' from the constructor before making the API public.
        currentPicker = newPicker;
      public void updateBalancingState(final ConnectivityState newState,
      if (addresses != null) {
  @Override
    public final SubchannelPicker getCurrentPicker() {
        currentState = newState;
      if (o.hashCode != hashCode || o.addrs.size() != addrs.size()) {

 *

 * distributed under the License is distributed on an "AS IS" BASIS,
      return "Address = " + key

   *
 * A base load balancing policy for those policies which has multiple children such as

  protected ConnectivityState currentConnectivityState;
  protected Map<Object, ResolvedAddresses> createChildAddressesMap(

   * <p/>Override if you need special handling.
  }
 * You may obtain a copy of the License at
   * have a single child LoadBalancer created from the provided factory.
    childLbStates.clear();
import io.grpc.LoadBalancerProvider;

  private static final Logger logger = Logger.getLogger(MultiChildLoadBalancer.class.getName());
      Map<Object, ResolvedAddresses> newChildAddresses) {

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    if (overallState == IDLE || childState == IDLE) {

      }
      newChildLbStates.add(childLbState);
    }
      this.key = key;

  public final Collection<ChildLbState> getChildLbStates() {
    }
      @Override
   * EquivalentAddressGroup or EDS string) will have a separate ChildLbState which in turn will
   * Override to create an instance of a subclass.
  }

      }

import java.util.HashSet;
    }
  /**
      @Override
        return helper;
  // Modify by replacing the list to release memory when no longer used.
          TRANSIENT_FAILURE, new FixedResultPicker(PickResult.withError(error)));
    return childLbStates;
        return false;

          .setAttributes(Attributes.newBuilder().set(IS_PETIOLE_POLICY, true).build())
      this.currentState = CONNECTING;
  static <T> Iterable<T> offsetIterable(Collection<T> c, int seed) {
    if (overallState == READY || childState == READY) {
      return IDLE;
      ResolvedAddresses resolvedAddresses) {
  }
        activeChildren.add(child);
   */

    }
      hashCode = sum;
      ResolvedAddresses addresses = resolvedAddresses.toBuilder()
  /**
       * {@link #updateOverallBalancingState()} for the parent LB.
import io.grpc.Internal;
    public final Object getKey() {
 */

      Endpoint o = (Endpoint) other;
    }
  }
 * See the License for the specific language governing permissions and
        if (!newStatus.isOk()) {

import io.grpc.Status;
import javax.annotation.Nullable;
    }
      // process resolvedAddresses to update children
   * Override to utilize parsing of the policy configuration or alternative helper/lb generation.
        return true;

      return READY;
    }

  }
        sum += address.hashCode();
    int pos;
  protected abstract void updateOverallBalancingState();
import static com.google.common.base.Preconditions.checkNotNull;
        addrs = new HashSet<>(eag.getAddresses());
    // children a consistent head start.
  protected final LoadBalancerProvider pickFirstLbProvider = new PickFirstLoadBalancerProvider();


    for (ChildLbState state : childLbStates) {
   */


    final int hashCode;
      currentPicker = newPicker;
      currentState = newState;
  private List<ChildLbState> childLbStates = new ArrayList<>(0);
        // update child LB
 *
    }
    if (overallState == CONNECTING || childState == CONNECTING) {
    public String toString() {

      return new ChildLbStateHelper();
import java.util.Collections;
  /**
   * <p>A ChildLbStateHelper is the glue between ChildLbState and the helpers associated with the
  protected MultiChildLoadBalancer(Helper helper) {
    for (ChildLbState state : childLbStates) {
    protected ChildLbStateHelper createChildHelper() {
      }
  }
  /**
      return o.addrs.containsAll(addrs);
    } finally {
   * Using the state of all children will calculate the current connectivity state,
          .setAddresses(Collections.singletonList(eag))

  private static final int OFFSET_SEED = new Random().nextInt();
import static io.grpc.ConnectivityState.READY;
     */
    this.helper = checkNotNull(helper, "helper");
    }
    updateOverallBalancingState();

    final Collection<SocketAddress> addrs;
   * Filters out non-ready child load balancers (subchannels).
