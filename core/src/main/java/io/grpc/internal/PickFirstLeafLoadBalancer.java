
    }
      if (!addrs.isEmpty()) {
    }
      private final Attributes attributes;

  }

  private SocketAddress getAddress(Subchannel subchannel) {
        subchannelData.getSubchannel().shutdown();
            v6Entries.add(new UnwrappedEag(eag.getAttributes(), addr));
    final double weight;
    } else if (concludedState != TRANSIENT_FAILURE) {
import io.grpc.InternalEquivalentAddressGroup;
      // the beginning.
        updateHealthCheckedState(subchannelData);
 * You may obtain a copy of the License at
    return true;
  public void shutdown() {
              // beginning
    public int compareTo(WeightEntry entry) {
        subchannelData.getSubchannel().updateAddresses(addressIndex.getCurrentEagAsList());
    if (weightedShuffling) {
      return Status.FAILED_PRECONDITION.withDescription("Already shut down");
        }
    reconnectTask = helper.getSynchronizationContext().schedule(
 * Licensed under the Apache License, Version 2.0 (the "License");
      return activeElement < orderedAddresses.size();
    List<EquivalentAddressGroup> newGroups = new ArrayList<>();
import static io.grpc.ConnectivityState.SHUTDOWN;
      return firstIsV6 != null && firstIsV6
      ImmutableList<EquivalentAddressGroup> newImmutableAddressGroups) {
    public boolean increment() {
      this.weight = weight;
        TimeUnit.NANOSECONDS,
        return false;
      public void run() {
            subchannelData.subchannel.requestConnection();
    if (subchannelData == null) {
  @VisibleForTesting
  }
                + resolvedAddresses.getAddresses() + ", attrs="
        CONNECTION_DELAY_INTERVAL_MS,

  private final class HealthListener implements SubchannelStateListener {
    }
          requestConnection();
  public void requestConnection() {
        return false;
      return;
      // keep this connection and don't create new subchannels. Happy Eyeballs is excluded when
    }

    if (!enableHappyEyeballs
            } else {
        helper.getScheduledExecutorService());
          && subchannelData == subchannels.get(addressIndex.getCurrentAddress())) {
import io.grpc.Status;
      }
    }
      if (!sc.isCompletedConnectivityAttempt() ) {
    reconnectPolicy = null;
        subchannels.remove(oldAddr).getSubchannel().shutdown();
    }
      updateBalancingState(TRANSIENT_FAILURE, new FixedResultPicker(PickResult.withError(
    }
    return newGroups;

  private void shutdownRemaining(SubchannelData activeSubchannelData) {

    return addressIndex.isValid();
            if (subchannels.size() >= addressIndex.size()) {
    this.notAPetiolePolicy = isPetiolePolicy == null || !isPetiolePolicy;
    }
    }

    private List<UnwrappedEag> interleave(List<UnwrappedEag> firstFamily,
import java.util.Set;

    return subchannelData;
      public void run() {
    public List<EquivalentAddressGroup> getCurrentEagAsList() {
  @Override
  }
      cancelScheduleTask();
    subchannelData.updateState(newState);
    @Nullable
    firstPass = true;
    Set<SocketAddress> seenAddresses = new HashSet<>();
      return;
          this.activeElement = i;
  static boolean isSerializingRetries() {
    }

      return this.subchannel;
  @Override
    }
    }
    }

    // No old addresses means first time through, so we will do an explicit move to CONNECTING
        // If we are looking at current channel, request a connection if possible
    // transition and still keep the LB in TRANSIENT_FAILURE state. This is referred to as "sticky
      return Collections.singletonList(getCurrentEag());
    // addresses in the updated list.
    } else {
  }
    subchannels.clear();
    SocketAddress currentAddress = addressIndex.getCurrentAddress();
      }
        }
            if (firstIsV6 == null) {
      requestConnection();
    if (rawConnectivityState == READY
    if (subchannelData.state != READY) {
        EquivalentAddressGroup eag = newGroups.get(g);
    }
        addressIndex.reset();

    for (SocketAddress oldAddr : oldAddrs) {
        scheduleNextConnection();
  }
  static final int CONNECTION_DELAY_INTERVAL_MS = 250;

import java.net.Inet4Address;
        if (seenAddresses.add(addr)) {
    }
  public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
      log.warning("Was not able to create subchannel for " + addr);
      scheduleConnectionTask.cancel();
    public void reset() {
    return subchannel.getAddresses().getAddresses().get(0);
    // Just allow the previous one to trigger when ready if we're already in backoff

        new StartNextConnection(),
    RequestConnectionPicker(PickFirstLeafLoadBalancer pickFirstLeafLoadBalancer) {
  static List<EquivalentAddressGroup> shuffle(List<EquivalentAddressGroup> eags, Random random) {
      checkNotNull(needle, "needle");
    // To prevent pickers from returning these obsolete subchannels, this logic
                                          List<UnwrappedEag> secondFamily) {
        if (addressIndex.increment()) {
 */
      reconnectTask.cancel();
    addressIndex.updateGroups(ImmutableList.of());
        // each subchannel is responsible for its own backoff
      weight = 1L;
    private int activeElement = 0;
      return unavailableStatus;

    public WeightEntry(EquivalentAddressGroup eag, double weight) {
      Collections.sort(weightedEntries, Collections.reverseOrder() /* descending */);
      for (int i = 0; i < orderedAddresses.size(); i++) {
  private void scheduleBackoff() {
    }

 * you may not use this file except in compliance with the License.
import java.util.HashSet;
    public int size() {
    if (newState == SHUTDOWN) {
  /**

import io.grpc.LoadBalancer;
          subchannelData.healthStateInfo.getStatus())));
   */
      return healthStateInfo.getState();
    if (servers.isEmpty()) {
 *

    PickFirstLeafLoadBalancerConfig(@Nullable Boolean shuffleAddressList,
      orderedAddresses = enableHappyEyeballs
      }
            subchannelData.updateState(CONNECTING);
import static com.google.common.base.Preconditions.checkNotNull;
    for (EquivalentAddressGroup endpoint : newImmutableAddressGroups) {
            firstPass = false;
    }
     * @return false if went off end of the list, otherwise true
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
    // an optimization: de-dup IDLE or CONNECTING notification.
          boolean isIpV4 = addr instanceof InetSocketAddress
    // transient failure". Only a subchannel state change to READY will get the LB out of
        Status unavailableStatus = Status.UNAVAILABLE.withDescription(
        if (addressIndex.isValid()


      private final SocketAddress address;
    Set<SocketAddress> newAddrs = new HashSet<>();
    }

          ? interleave(v6Entries, v4Entries)
    /**
    long delayNanos = reconnectPolicy.nextBackoffNanos();
    for (EquivalentAddressGroup group : groups) {
    }
   */

    }
    public ConnectivityState getState() {
    }

          if (!addressIndex.isValid()) {
      }
    cancelScheduleTask();
import static io.grpc.ConnectivityState.CONNECTING;

      if (newState == READY || newState == TRANSIENT_FAILURE) {
      addressIndex.updateGroups(newImmutableAddressGroups);
          SocketAddress addr = eag.getAddresses().get(a);
    }
      Status unavailableStatus = Status.UNAVAILABLE.withDescription(
        break;
    if (weight == null) {
      }
          }
      return false;
    private static final class UnwrappedEag {
    // the load.
    return addressIndex.activeElement;
    return Math.pow(random.nextDouble(), 1.0 / weight);
        reconnectTask = null;
      }
    public boolean isAtBeginning() {

     * Move to next address in group.  If last address in group move to first address of next group.

      addressIndex.updateGroups(newImmutableAddressGroups);
    final ImmutableList<EquivalentAddressGroup> newImmutableAddressGroups =
  }
            "Ignoring health status {0} for subchannel {1} as this is not under a petiole policy",
    }
 * limitations under the License.
    private EquivalentAddressGroup getCurrentEag() {

          updateBalancingState(TRANSIENT_FAILURE,
    }
    @Nullable
import java.util.HashMap;
    if (resolvedAddresses.getLoadBalancingPolicyConfig()
      if (!newAddrs.contains(oldAddr)) {

      updateGroups(groups);


      List<WeightEntry> weightedEntries = new ArrayList<>(eags.size());
      List<UnwrappedEag> v4Entries = new ArrayList<>();
        cleanServers = shuffle(

      activeElement++;
    // which is what we implicitly started with
  }
      return false;
        updateBalancingState(IDLE, new RequestConnectionPicker(this));
      && PickFirstLoadBalancerProvider.isEnabledHappyEyeballs();
        weightedEntries.add(new WeightEntry(eag, eagToWeight(eag, random)));
  */

    public Attributes getCurrentEagAttributes() {
    rawConnectivityState = SHUTDOWN;
    if (notAPetiolePolicy || scAttrs.get(LoadBalancer.HAS_HEALTH_PRODUCER_LISTENER_KEY) == null) {
    // Check whether this is a petiole policy, which is based off of an address attribute
      return orderedAddresses.get(activeElement).address;
   * Picker that requests connection during the first pick, and returns noResult.
    for (SubchannelData sc : subchannels.values()) {
  }


        addressIndex.seekTo(getAddress(subchannelData.subchannel));
      // connect from beginning when prompted
      case TRANSIENT_FAILURE:
import java.util.Map;

final class PickFirstLeafLoadBalancer extends LoadBalancer {
  }
  }
          addrs.add(addr);
    }
      return orderedAddresses.size();
import java.util.logging.Level;
 *     http://www.apache.org/licenses/LICENSE-2.0
  private static final Logger log = Logger.getLogger(PickFirstLeafLoadBalancer.class.getName());
     * Update to new groups, resetting the current index.
      this.shuffleAddressList = shuffleAddressList;
    switch (subchannelState) {
  @Override
    public PickResult pickSubchannel(PickSubchannelArgs args) {
   * made into subchannels and then shutdown the matching subchannels.
      List<EquivalentAddressGroup> eagsCopy = new ArrayList<>(eags);
        new EndOfCurrentBackoff(),
    }
    // For testing purposes only, not meant to be parsed from a real config.
        requestConnection();
    }
    reconnectPolicy = null;
  }
    }


    }
      this.randomSeed = randomSeed;
        throw new IllegalStateException("Index is past the end of the address group list");
      // Previous ready subchannel not in the new list of addresses

      public UnwrappedEag(Attributes attributes, SocketAddress address) {
  }
            v4Entries.add(new UnwrappedEag(eag.getAttributes(), addr));
          } else {
  private boolean firstPass = true;
import java.util.logging.Logger;
    }
      }
      PickFirstLeafLoadBalancerConfig config
  /**

import java.util.List;
      }
    }
    subchannels.clear();
import io.grpc.ConnectivityState;


            scheduleBackoff();

    ConnectivityState subchannelState = subchannelData.getState();

   * return null.
    class EndOfCurrentBackoff implements Runnable {
                             ? updateGroupsHE(newGroups)

    // on a per-address basis. Thus, iterative requests for connections will not be requested

        }
import java.util.concurrent.TimeUnit;
          } else {

        throw new IllegalStateException("Index is past the end of the address group list");
    // With the new pick first implementation, individual subchannels will have their own backoff
      if (connectionRequested.compareAndSet(false, true)) {
  }
      updateBalancingState(READY,
    for (SubchannelData subchannelData : subchannels.values()) {
/*

          rawConnectivityState = TRANSIENT_FAILURE;
    }
    }
        }
import java.net.SocketAddress;
  public static final class PickFirstLeafLoadBalancerConfig {
      if (eag == null) {
  private static List<EquivalentAddressGroup> deDupAddresses(List<EquivalentAddressGroup> groups) {
      Boolean firstIsV6 = null;
      @Override
        shutdownRemaining(subchannelData);
  }
  private boolean shutdownRemovedAddresses(
  @VisibleForTesting
  }
            new Object[]{newState, subchannelData.subchannel});
      if (addressIndex.isValid()

      handleNameResolutionError(unavailableStatus);
        "Shutting down, currently have {} subchannels created", subchannels.size());
        // Wait for current subchannel to change state
        break;
          entries.add(new UnwrappedEag(eag.getAttributes(), addr));
          new FixedResultPicker(PickResult.withNoResult()));
  private final Map<SocketAddress, SubchannelData> subchannels = new HashMap<>();
    } else if (subchannelData.getHealthState() == TRANSIENT_FAILURE) {
import com.google.common.collect.ImmutableList;
        handleNameResolutionError(unavailableStatus);
  boolean isIndexValid() {


      for (int i = 0; i < Math.max(firstFamily.size(), secondFamily.size()); i++) {
        throw new IllegalStateException("Index is off the end of the address group list");

          } else {
    class StartNextConnection implements Runnable {
    Boolean isPetiolePolicy = resolvedAddresses.getAttributes().get(IS_PETIOLE_POLICY);
          && (!enableHappyEyeballs || addressIndex.isValid()))) {
 * list and sticking to the first that works.
  private BackoffPolicy reconnectPolicy;
      }
    private final Subchannel subchannel;
    }
import java.util.Random;
        }
    for (SubchannelData subchannelData : subchannels.values()) {
        || (rawConnectivityState == CONNECTING
        log.log(Level.WARNING,
      List<SocketAddress> addrs = new ArrayList<>();
                new EquivalentAddressGroup(addr, attrs)))
    hcListener.subchannelData = subchannelData;
    if (rawConnectivityState == TRANSIENT_FAILURE || concludedState == TRANSIENT_FAILURE)  {
 */
  */
      reconnectPolicy = bkoffPolProvider.get();

 * Copyright 2023 The gRPC Authors

        }
        }

      }
      this.subchannel = subchannel;

              new FixedResultPicker(PickResult.withError(stateInfo.getStatus())));
   * Schedules a connection to next address in list as well.
   * All updates should be done in a synchronization context.
      subchannelData = createNewSubchannel(currentAddress, addressIndex.getCurrentEagAttributes());
    }
    }

        completedConnectivityAttempt = false;
     */
    }
    public boolean isCompletedConnectivityAttempt() {
      for (int g = 0; g < newGroups.size(); g++) {
  }

    }
      if (newState == CONNECTING) {
    HealthListener hcListener = new HealthListener();
    Attributes scAttrs = subchannel.getAttributes();
      GrpcUtil.getFlag("GRPC_EXPERIMENTAL_PF_WEIGHTED_SHUFFLING", true);
  @Nullable
      // connecting, because it allows multiple attempts simultaneously, thus is fine to start at

        helper.getScheduledExecutorService());
    }
  private void updateBalancingState(ConnectivityState state, SubchannelPicker picker) {
    log.log(Level.FINE,



        }

    public boolean seekTo(SocketAddress needle) {
    if (reconnectPolicy == null) {
    }
              addressIndex.reset();
      return Lists.transform(weightedEntries, entry -> entry.eag);
    activeSubchannelData.updateState(READY);
    if (reconnectTask != null) {
    if (rawConnectivityState == SHUTDOWN) {

  private final class RequestConnectionPicker extends SubchannelPicker {

  * Happy Eyeballs

      this.state = state;
            numTf = 0;
    }
  /**
    }
    @Override
      subchannelData.getSubchannel().shutdown();

        return Status.OK;
        return;
      }
    public final Boolean shuffleAddressList;
        if (!serializingRetries) {

    }
          result.add(firstFamily.get(i));
  private ConnectivityState rawConnectivityState = IDLE;

      for (int g = 0; g <  newGroups.size(); g++) {



    subchannels.clear();
        return;
      if (notAPetiolePolicy) {
    updateBalancingState(TRANSIENT_FAILURE, new FixedResultPicker(PickResult.withError(error)));
    @Override
import static io.grpc.ConnectivityState.TRANSIENT_FAILURE;
    }
        SubchannelData subchannelData = subchannels.get(previousAddress);
      }
  }
  private void scheduleNextConnection() {
import io.grpc.SynchronizationContext.ScheduledHandle;
    }
      // Make tests happy; they don't properly assume starting in CONNECTING
    this.helper = checkNotNull(helper, "helper");
  private SubchannelData createNewSubchannel(SocketAddress addr, Attributes attrs) {
      case IDLE:
      return entries;
   * Only called after all addresses attempted and failed (TRANSIENT_FAILURE).
    if (reconnectTask != null) {
import com.google.common.collect.Lists;
          if (isIpV4) {

    SubchannelData subchannelData = subchannels.get(currentAddress);
            cleanServers, config.randomSeed != null ? new Random(config.randomSeed) : new Random());
      return;
      reconnectTask = null;
            helper.refreshNameResolution();
      default:

      List<UnwrappedEag> entries = new ArrayList<>();
  }
  private final boolean enableHappyEyeballs = !isSerializingRetries()
  }
    subchannels.put(getAddress(activeSubchannelData.subchannel), activeSubchannelData);
     */
    private void updateState(ConnectivityState newState) {
        this.attributes = attributes;
          // Refresh Name Resolution, but only when all 3 conditions are met
        for (int a = 0; a < eag.getAddresses().size(); a++) {
    // However, every time there is an address update, we will perform a pass through for the new

  PickFirstLeafLoadBalancer(Helper helper) {
    final Subchannel subchannel = helper.createSubchannel(
    return Status.OK;
        return firstFamily;
import static io.grpc.ConnectivityState.IDLE;
    }
      return eagsCopy;
    }
        CreateSubchannelArgs.newBuilder()
        subchannelData.updateState(CONNECTING);
        rawConnectivityState = CONNECTING;
    List<EquivalentAddressGroup> servers = resolvedAddresses.getAddresses();
    Long weight = eag.getAttributes().get(InternalEquivalentAddressGroup.ATTR_WEIGHT);

          //    * Have had enough TF reported since we completed first pass
                + resolvedAddresses.getAttributes());
      case CONNECTING:
    if (newState == IDLE && subchannelData.state == READY) {
      if (!isValid()) {
  @VisibleForTesting
    // once the first pass through is complete.
    // Shutdown channels/previously relevant subchannels can still callback with state updates.
      if (secondFamily.isEmpty()) {
        if (orderedAddresses.get(i).address.equals(needle)) {
    private final PickFirstLeafLoadBalancer pickFirstLeafLoadBalancer;
    }
          // * have had status reported for all subchannels.
        shutdownRemovedAddresses(newImmutableAddressGroups);
          }
    }
    private SubchannelData subchannelData;
import java.util.concurrent.atomic.AtomicBoolean;
      subchannelData.healthStateInfo = newState;
  }
import com.google.common.annotations.VisibleForTesting;
import com.google.errorprone.annotations.CheckReturnValue;
  private final BackoffPolicy.Provider bkoffPolProvider = new ExponentialBackoffPolicy.Provider();
              firstIsV6 = true;
      this.pickFirstLeafLoadBalancer =
            if (firstIsV6 == null) {
    }
        @Nullable Long randomSeed) {
        scheduleConnectionTask = null;
    /**
import static io.grpc.ConnectivityState.READY;
    // We can optionally be configured to shuffle the address list. This can help better distribute

     */
      this.eag = eag;
  }
              scheduleBackoff();
  private boolean notAPetiolePolicy = true; // means not under a petiole policy
    public SubchannelData(Subchannel subchannel, ConnectivityState state) {
        } else {
      if (!subchannelData.getSubchannel().equals(activeSubchannelData.subchannel)) {
}
      }
    for (EquivalentAddressGroup eag : servers) {

      case CONNECTING:
  int getIndexLocation() {
            .build());

    public boolean isValid() {
    private ConnectivityStateInfo healthStateInfo = ConnectivityStateInfo.forNonError(IDLE);
  @VisibleForTesting
      List<UnwrappedEag> result = new ArrayList<>(firstFamily.size() + secondFamily.size());
      reconnectTask.cancel();
package io.grpc.internal;
    }
      return;
        updateHealthCheckedState(subchannelData);
  * that all other subchannels must be shutdown.
              firstIsV6 = false;
      }
  private ScheduledHandle scheduleConnectionTask = null;
    // Flatten the new EAGs addresses
      }
      }
        rawConnectivityState = READY;
    }
        this.address = address;
        requestConnection();
              // We must have done a seek to the middle of the list lets start over from the
     * Returns false if the needle was not found and the current index was left unchanged.
      }
      private EquivalentAddressGroup asEag() {
      checkNotNull(newGroups, "newGroups");
          new Object[]{newState, subchannelData.subchannel});
      if (firstFamily.isEmpty()) {
    if (subchannel == null) {
      return PickResult.withNoResult();
  private static double eagToWeight(EquivalentAddressGroup eag, Random random) {

    public SocketAddress getCurrentAddress() {
          checkNotNull(pickFirstLeafLoadBalancer, "pickFirstLeafLoadBalancer");
      scheduleConnectionTask = null;
  private static final class WeightEntry implements Comparable<WeightEntry> {
    }
        return new EquivalentAddressGroup(address, attributes);
    // If we are transitioning from a TRANSIENT_FAILURE to CONNECTING or IDLE we ignore this state
    }
    private List<UnwrappedEag> updateGroupsNonHE(List<EquivalentAddressGroup> newGroups) {
    concludedState = state;
        if (i < secondFamily.size()) {

import java.net.InetSocketAddress;
import io.grpc.ConnectivityStateInfo;
        helper.getSynchronizationContext().execute(pickFirstLeafLoadBalancer::requestConnection);
      updateBalancingState(subchannelData.getHealthState(),
    // is included to check if the current list of active subchannels includes this subchannel.

  }

    if (scheduleConnectionTask != null) {
        scheduleNextConnection();
  /**
    }
  }
 * A {@link LoadBalancer} that provides no load-balancing over the addresses from the {@link
    }
  }


      rawConnectivityState = CONNECTING;
    // keep retrying for a connection.
        if (isPassComplete()) {
      }


  private void updateHealthCheckedState(SubchannelData subchannelData) {

      reconnectTask = null;

      // If the previous ready (or connecting) subchannel exists in new address list,
            }
    @Override

      } else if (newState == IDLE) {
      if (!isValid()) {
  ConnectivityState getConcludedConnectivityState() {
        rawConnectivityState = IDLE;
          result.add(secondFamily.get(i));
   * Requests a connection to the next applicable address' subchannel, creating one if necessary.
    scheduleConnectionTask = helper.getSynchronizationContext().schedule(
    } else {
        for (int a = 0; a < eag.getAddresses().size(); a++) {
  private int numTf = 0;
        return secondFamily;
          : interleave(v4Entries, v6Entries);


    cancelScheduleTask();
      if (addressIndex.seekTo(previousAddress)) {

      updateBalancingState(CONNECTING, new FixedResultPicker(PickResult.withNoResult()));

            "NameResolver returned address list with null endpoint. addrs="
      return this.state;
            requestConnection(); // is recursive so might hit the end of the addresses
      }
  * Shuts down remaining subchannels. Called when a subchannel becomes ready, which means
                      + ", attrs=" + resolvedAddresses.getAttributes());
  /**
      SocketAddress previousAddress = addressIndex.getCurrentAddress();
      for (SocketAddress addr : group.getAddresses()) {
        TimeUnit.MILLISECONDS,

    }
    List<EquivalentAddressGroup> cleanServers = deDupAddresses(servers);
    }
    }
      List<UnwrappedEag> v6Entries = new ArrayList<>();
        addressIndex.reset();
    if (rawConnectivityState == READY) {
  @VisibleForTesting
  public void handleNameResolutionError(Status error) {

        }
        }
      return orderedAddresses.get(activeElement).attributes;
      if (!isValid()) {
      return isValid();
    }
      return;
          // * And one of the following conditions:
    if (rawConnectivityState == SHUTDOWN) {
 * See the License for the specific language governing permissions and
    }
 *
    final Long randomSeed;
            .setAddresses(Lists.newArrayList(
    if (reconnectTask != null) {
  @Override
      return Double.compare(this.weight, entry.weight);
        updateBalancingState(CONNECTING, new FixedResultPicker(PickResult.withNoResult()));
          new FixedResultPicker(PickResult.withSubchannel(subchannelData.subchannel)));
        newGroups.add(new EquivalentAddressGroup(addrs, group.getAttributes()));
      default:
      case TRANSIENT_FAILURE:
    boolean noOldAddrs = shutdownRemovedAddresses(newImmutableAddressGroups);
    private List<UnwrappedEag> orderedAddresses;
    subchannel.start(stateInfo -> processSubchannelState(subchannelData, stateInfo));
      throw new IllegalStateException("Can't create subchannel");
    }

import java.util.Collections;
          SocketAddress addr = eag.getAddresses().get(a);



      }

      activeElement = 0;
        // Shutdown when ready: connect from beginning when prompted
      } else if (newState == IDLE) {
 * distributed under the License is distributed on an "AS IS" BASIS,
    } else if (rawConnectivityState == CONNECTING || rawConnectivityState == TRANSIENT_FAILURE) {
  private final Index addressIndex = new Index(ImmutableList.of(), this.enableHappyEyeballs);
   * to the next address/subchannel in our list.  We assume that createNewSubchannel will never
      }
            .addOption(LoadBalancer.DISABLE_SUBCHANNEL_RECONNECT_KEY, serializingRetries)
    concludedState = SHUTDOWN;
    helper.updateBalancingState(state, picker);
  static final class Index {
 *
   * This contains both an ordered list of addresses and a pointer(i.e. index) to the current entry.
    /**
        delayNanos,
      return;
      return;
    Index(List<EquivalentAddressGroup> groups, boolean enableHappyEyeballs) {
  * Schedules connection attempt to happen after a delay to the next available address.
    }
   * @return true if there were no old addresses
            }
  private ConnectivityState concludedState = IDLE;
      for (EquivalentAddressGroup eag : eags) {
    ConnectivityState newState = stateInfo.getState();
      subchannelData.healthStateInfo = ConnectivityStateInfo.forNonError(READY);

        break;

          }
    private boolean enableHappyEyeballs;
    private ConnectivityState state;

  }
    return GrpcUtil.getFlag("GRPC_SERIALIZE_RETRIES", false);
    rawConnectivityState = TRANSIENT_FAILURE;

    Set<SocketAddress> oldAddrs = new HashSet<>(subchannels.keySet());
        if (i < firstFamily.size()) {

  }
    // Validate the address list
        return unavailableStatus;
        return;
import io.grpc.Attributes;
    subchannels.put(addr, subchannelData);
    }
/**
    }
      return result;
      // start connection attempt at first address
            .addOption(HEALTH_CONSUMER_LISTENER_ARG_KEY, hcListener)
          if (addressIndex.increment()) {

    if (subchannelData != subchannels.get(getAddress(subchannelData.subchannel))) {
          addressIndex.increment();
      }
      helper.refreshNameResolution();
   */
      }
              && ((InetSocketAddress) addr).getAddress() instanceof Inet4Address;
      return activeElement == 0;
      return;
    }
        break;
      this(shuffleAddressList, null);
    private List<UnwrappedEag> updateGroupsHE(List<EquivalentAddressGroup> newGroups) {
            && subchannels.get(addressIndex.getCurrentAddress()) == subchannelData) {
          = (PickFirstLeafLoadBalancerConfig) resolvedAddresses.getLoadBalancingPolicyConfig();
import io.grpc.EquivalentAddressGroup;
          }
  /**
    final EquivalentAddressGroup eag;
    if (subchannels.size() < addressIndex.size()) {
    // Since we have a new set of addresses, we are again at first pass
    if (state == concludedState && (state == IDLE || state == CONNECTING)) {
              "NameResolver returned no usable address. addrs=" + resolvedAddresses.getAddresses()


    public PickFirstLeafLoadBalancerConfig(@Nullable Boolean shuffleAddressList) {
  @CheckReturnValue
    }

      reset();
      }
    public Subchannel getSubchannel() {
      case READY:
  private final boolean serializingRetries = isSerializingRetries();
   * Compute the difference between the flattened new addresses and the old addresses that had been
    return this.concludedState;

      if (!isValid()) {
    if (notAPetiolePolicy || subchannelData.getHealthState() == READY) {
  // Also used by PickFirstLoadBalancer
      }
    public void updateGroups(List<EquivalentAddressGroup> newGroups) {
              requestConnection();
    for (SubchannelData subchannelData : subchannels.values()) {
      updateBalancingState(IDLE, new RequestConnectionPicker(this));
  private final Helper helper;
          // * We are at the end of addressIndex
        subchannelData.subchannel.requestConnection();
      @Override
import java.util.ArrayList;

    if (!addressIndex.isValid() || rawConnectivityState == SHUTDOWN) {
          requestConnection();
            cancelScheduleTask();


            }
      Collections.shuffle(eagsCopy, random);
    private final AtomicBoolean connectionRequested = new AtomicBoolean(false);
                             : updateGroupsNonHE(newGroups);
    // TRANSIENT_FAILURE. If the state is IDLE we additionally request a new connection so that we
          return true;
    if (!serializingRetries) {
          if (++numTf >= addressIndex.size() || firstPass) {
        completedConnectivityAttempt = true;
      subchannelData.getSubchannel().shutdown();
    private ConnectivityState getHealthState() {
      return orderedAddresses.get(activeElement).asEag();
      }
  @Nullable
  private ScheduledHandle reconnectTask = null;
        break;
  }
   * If the current channel has already attempted a connection, we attempt a connection
      log.log(Level.FINE, "Received health status {0} for subchannel {1}",
      newAddrs.addAll(endpoint.getAddresses());
      }
 * Unless required by applicable law or agreed to in writing, software

  }
      rawConnectivityState = IDLE;
  private static final class SubchannelData {
  private boolean isPassComplete() {
      case IDLE:
    }
        instanceof PickFirstLeafLoadBalancerConfig) {
    // Shut them down and remove them
      this.state = newState;
        EquivalentAddressGroup eag = newGroups.get(g);
        break;
        throw new IllegalArgumentException("Unsupported state:" + newState);
    }
        break;

    public void onSubchannelState(ConnectivityStateInfo newState) {
import javax.annotation.Nullable;
    switch (newState) {
  private void cancelScheduleTask() {
    private boolean completedConnectivityAttempt = false;
   */
      }
      return;
      this.enableHappyEyeballs = enableHappyEyeballs;
      if (config.shuffleAddressList != null && config.shuffleAddressList) {
   */
 * io.grpc.NameResolver}. The channel's default behavior is used, which is walking down the address
        || (scheduleConnectionTask != null && scheduleConnectionTask.isPending())) {
    if (noOldAddrs) {
      return completedConnectivityAttempt;
          //    * Just completed the first pass
  /**
  static boolean weightedShuffling =
        ImmutableList.copyOf(cleanServers);
    SubchannelData subchannelData = new SubchannelData(subchannel, IDLE);
  void processSubchannelState(SubchannelData subchannelData, ConnectivityStateInfo stateInfo) {

    return oldAddrs.isEmpty();
