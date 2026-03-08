    }
          numReady++;
    }
      overallState = READY;
        default:
          break forloop;

  @SuppressWarnings("ReferenceEquality")
    for (ChildLbState child : getChildLbStates()) {
      } else {
import com.google.common.collect.HashMultiset;
      } while (mid < ring.size() && low <= high);
          int index = (targetIndex + i) % ring.size();
        handleNameResolutionError(unavailableStatus);
        case CONNECTING:
      boolean hasConnectingState = false;
    return Status.OK;
import static com.google.common.base.Preconditions.checkArgument;
 * You may obtain a copy of the License at

            String.format("Ring hash lb error: EDS resolution was successful, but returned a weight"
          }
import static com.google.common.base.Preconditions.checkState;
    Set<SocketAddress> addresses = new HashSet<>();
   * for each provided host) the better the request distribution will reflect the desired weights.
  static final class RingHashConfig {
import static io.grpc.ConnectivityState.READY;

import io.grpc.Status;
      new LazyLoadBalancer.Factory(pickFirstLbProvider);
    final String requestHashHeader;

      this.minRingSize = minRingSize;
          ChildLbState childLbState = subchannelView.childLbState;
      Status unavailableStatus = Status.UNAVAILABLE.withDescription(
          && this.maxRingSize == that.maxRingSize
    RingHashConfig(long minRingSize, long maxRingSize, String requestHashHeader) {
              + "resolution was successful, but there were duplicate addresses: " + dupAddrString);
   *   <li>If there is at least one subchannel in CONNECTING state, overall state is
      }
    this(helper, ThreadSafeRandomImpl.instance);
      overallState = TRANSIENT_FAILURE;
    private SubchannelView(ChildLbState childLbState, ConnectivityState state) {
        }
    getHelper().updateBalancingState(overallState, picker);
    private final long hash;
    if (!dups.isEmpty()) {
            String.format("Ring hash lb error: EDS resolution was successful, but returned a "
    checkState(!getChildLbStates().isEmpty(), "no subchannel has been created");
  @VisibleForTesting
      EquivalentAddressGroup addrKey = stripAttrs(eag);

            ? null
      if (weight > UnsignedInteger.MAX_VALUE.longValue()) {
    }
      long requestHash;
   * An unmodifiable view of a subchannel with state not subject to its real connectivity

  }
      this.syncContext = syncContext;
      targetHashes += scale * normalizedWeight;
            syncContext.execute(() -> {
 * distributed under the License is distributed on an "AS IS" BASIS,
    @Override
          if (!requestedConnection && subchannelView.connectivityState == IDLE) {
          .map((dup) ->
    }
    } else if (numTF == 1 && getChildLbStates().size() > 1) {
  private static final class RingHashPicker extends SubchannelPicker {


import com.google.common.primitives.UnsignedInteger;
      }
    logger.log(XdsLogLevel.INFO, "Created");
    } else if (numTF >= 2) {
      return;
import io.grpc.InternalLogId;
        Collection<ChildLbState> children, Metadata.Key<String> requestHashHeaderKey,
    double scale = Math.min(
    }
  }
    int numTF = 0;
}
    final long minRingSize;
        // Set by the xDS config selector.
        }
        long midVal = ring.get(mid).hash;
import javax.annotation.Nullable;
   */
import java.util.HashSet;
                + " too large to fit in an unsigned int for %s.", stripAttrs(eag)));
      return Objects.hash(minRingSize, maxRingSize, requestHashHeader);
import java.util.Collection;
package io.grpc.xds;
 * limitations under the License.

        for (int i = 0; i < ring.size(); i++) {
            syncContext.execute(() -> {
    }
        weight = 1L;
   */
      Map<EquivalentAddressGroup, Long> serverWeights, long totalWeight, double scale) {
      int low = 0;
    private final ThreadSafeRandom random;
  }
        if (!addresses.add(address)) {
          && Objects.equals(this.requestHashHeader, that.requestHashHeader);
  private static final class SubchannelView {
    @Override
    String dupAddrString = validateNoDuplicateAddresses(addrList);
      if (child.getCurrentState() == ConnectivityState.IDLE) {
      if (weight < 0) {
            return PickResult.withNoResult(); // Indicates that this should be retried after backoff
            return PickResult.withNoResult();
      this.childLbState = childLbState;
  }
        currentHashes++;
    // freeze picker's view of subchannel's connectivity state.
      }
          return PickResult.withNoResult();
        return unavailableStatus;
          hasConnectingState = true;
        // Using a random hash. Find and use the first READY ring entry, triggering at most one
      checkArgument(maxRingSize > 0, "maxRingSize <= 0");
      double normalizedWeight = (double) entry.getValue() / totalWeight;
    private final ChildLbState childLbState;
      boolean usingRandomHash = false;
    logger.log(XdsLogLevel.DEBUG, "Received resolution result: {0}", resolvedAddresses);

    public int hashCode() {
    if (dupAddrString != null) {
        ThreadSafeRandom random) {
    }
        long hash = hashFunc.hashAsciiString(sb.toString());
          requestHash = random.nextLong();
    this.random = checkNotNull(random, "random");

          if (subchannelView.connectivityState == IDLE) {
  }
 * Copyright 2021 The gRPC Authors
  protected ChildLbState createChildLbState(Object key) {
      }
        return;
   * Configures the ring property. The larger the ring is (that is, the more hashes there are

        if (midVal < requestHash) {
        requestHash = rpcHashFromCallOptions;
          numTF++;
      }
      ChildLbState originalSubchannel =
                        + "negative weight for %s.", stripAttrs(eag)));
import com.google.common.base.MoreObjects;
      this.ring = ring;
  private final LoadBalancer.Factory lazyLbFactory =
import com.google.common.collect.Multiset;

          }
        long midValL = mid == 0 ? 0 : ring.get(mid - 1).hash;
        } else {
    } else if (numIdle > 0) {
      ConnectivityState state = childLbState.getCurrentState();
    @Override
          break;
    }
          }
/**
    @Nullable private final Metadata.Key<String> requestHashHeaderKey;
                  + " large to fit in an unsigned int (%d).", totalWeight));
    ring = buildRing(serverWeights, totalWeight, scale);


    } else {
  private static final XxHash64 hashFunc = XxHash64.INSTANCE;
      checkNotNull(requestHashHeader);
    int numConnecting = 0;

      // each occurrence of the address will be counted a weight value of one.
final class RingHashLoadBalancer extends MultiChildLoadBalancer {
    // there are no endpoints in CONNECTING state, the ring_hash policy will choose one of
        child.getLb().requestConnection();
    // number of hashes on the the ring. Other hosts might not end up with whole numbers, and
      if (!(o instanceof RingHashConfig)) {
        Long rpcHashFromCallOptions = args.getCallOptions().getOption(XdsNameResolver.RPC_HASH_KEY);
      // Determine request hash.
    // Calculate the current overall state to report
import java.util.List;
    for (EquivalentAddressGroup eag : addrList) {

  protected void updateOverallBalancingState() {
 * the nearest corresponding host clockwise around the ring. Each host is placed on the ring some
 *
      if (weight == null) {
   */
        serverWeights.put(addrKey, serverWeights.get(addrKey) + weight);
    private RingHashPicker(
    }
      while (currentHashes < targetHashes) {
              String.format("Address: %s, count: %d", dup.getElement(), dup.getCount() + 1))
    for (EquivalentAddressGroup eag : addrList) {
  private Status validateAddrList(List<EquivalentAddressGroup> addrList) {
        sb.setLength(lengthWithoutCounter);
 * addition or removal of one host from a set of N hosts will affect only 1/N requests.
          .add("minRingSize", minRingSize)
  }

      return dups.entrySet().stream()
        // all TF subchannels and find the first ring entry in READY, CONNECTING or IDLE.  If

        return 0;
  }
import io.grpc.Metadata;
        } else {
      for (SocketAddress address : eag.getAddresses()) {
      this.random = random;
        case TRANSIENT_FAILURE:
  @Nullable private Metadata.Key<String> requestHashHeaderKey;
      int targetIndex = getTargetIndex(requestHash);
 *
        }
            });
import java.util.ArrayList;
    }
    // Scale up the number of hashes per host such that the least-weighted host gets a whole
    public PickResult pickSubchannel(PickSubchannelArgs args) {
    // number of hashes. In the case where this number exceeds the max_ring_size, it's scaled
    int numIdle = 0;
    return new EquivalentAddressGroup(eag.getAddresses());
    ConnectivityState overallState;
 */
      // Support two ways of server weighing: either multiple instances of the same address
        }
              }
          low = mid + 1;
    for (Map.Entry<EquivalentAddressGroup, Long> entry : serverWeights.entrySet()) {
        if (rpcHashFromCallOptions == null) {
                childLbState.getLb().requestConnection();
   *   <li>Otherwise, overall state is TRANSIENT_FAILURE</li>
    double targetHashes = 0.0;
  @Override
      return unavailableStatus;
      this.hash = hash;
        case IDLE:
      checkArgument(minRingSize > 0, "minRingSize <= 0");
        ring.add(new RingEntry(hash, endpoint));
    return super.acceptResolvedAddresses(resolvedAddresses);
    }
 * number of times proportional to its weight. With the ring partitioned appropriately, the
import java.net.SocketAddress;
  private void triggerIdleChildConnection() {
      if (ring.size() <= 1) {
          .add("maxRingSize", maxRingSize)
        Iterable<String> headerValues = args.getHeaders().getAll(requestHashHeaderKey);
      overallState = CONNECTING;
      sb.append('_');


      StringBuilder sb = new StringBuilder(entry.getKey().getAddresses().get(0).toString());
        if (requestedConnection) {
    }
    // Build the ring
      handleNameResolutionError(unavailableStatus);
  private static List<RingEntry> buildRing(
  @Override
   * Updates the overall balancing state by aggregating the connectivity states of all subchannels.
        // CONNECTING or IDLE we return a pick with no results.  Additionally, if that entry is in
import io.grpc.xds.client.XdsLogger.XdsLogLevel;
        config.requestHashHeader.isEmpty()
      return addressValidityStatus;
    if (eag.getAttributes() == Attributes.EMPTY) {
    public int compareTo(RingEntry entry) {
    forloop:
    @Override
    //  IdentityHashMap<Subchannel, ConnectivityStateInfo> and RingEntry contains Subchannel.
      }
  }
  private final XdsLogger logger;
 * A {@link LoadBalancer} that provides consistent hashing based load balancing to upstream hosts.
          break;
        }
 * See the License for the specific language governing permissions and

    if (numReady > 0) {
        }
          // are failed unless there is a READY connection.

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

    requestHashHeaderKey =
    // Calculate scale
  }
    public String toString() {
import io.grpc.xds.ThreadSafeRandom.ThreadSafeRandomImpl;
    }
      long i = 0L;
    super(helper);
      return Long.compare(hash, entry.hash);
  }
    return Collections.unmodifiableList(ring);


  public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {

          ChildLbState childLbState = subchannelView.childLbState;
   *    more than one subchannel, report CONNECTING </li>
          }
          requestHash = hashFunc.hashAsciiString(Joiner.on(",").join(headerValues));
      throw new IllegalArgumentException("Missing RingHash configuration");
      }
      overallState = IDLE;
            requestedConnection = true;
            });

      } else {
    private RingEntry(long hash, Endpoint addrKey) {
        return unavailableStatus;
import java.util.Collections;
                childLbState.getLb().requestConnection();
      }
          int index = (targetIndex + i) % ring.size();
      } else {
   *   CONNECTING</li>
        return false;
      }
      checkArgument(minRingSize <= maxRingSize, "minRingSize > maxRingSize");
      triggerIdleChildConnection();
    }
        // IDLE, we initiate a connection.
            new SubchannelView(childLbState, childLbState.getCurrentState()));

/*

    RingHashPicker picker =
      this.connectivityState = state;
import static io.grpc.ConnectivityState.SHUTDOWN;
import io.grpc.LoadBalancer;
            return childLbState.getCurrentPicker().pickSubchannel(args);
    }
    return new ChildLbState(key, lazyLbFactory);
   *   <li>If there is at least one subchannel in IDLE state, overall state is IDLE</li>
 * It implements the "Ketama" hashing that maps hosts onto a circle (the "ring") by hashing its
      handleNameResolutionError(unavailableStatus);

      }
        if (requestHash <= midVal && requestHash > midValL) {
      // Ignore changes that happen after shutdown is called
          .toString();
          if (subchannelView.connectivityState == CONNECTING) {
      int mid = (low + high) / 2;

 *
      overallState = TRANSIENT_FAILURE;
          numConnecting++;
  private static final class RingEntry implements Comparable<RingEntry> {
              + "resolution was successful, but returned server addresses are empty.");
import static io.grpc.ConnectivityState.TRANSIENT_FAILURE;
  /**
      int lengthWithoutCounter = sb.length();
          dups.add(address.toString());
import static io.grpc.ConnectivityState.CONNECTING;

        SynchronizationContext syncContext, List<RingEntry> ring,
    if (addrList.isEmpty()) {
    private int getTargetIndex(long requestHash) {
  public static EquivalentAddressGroup stripAttrs(EquivalentAddressGroup eag) {
          .add("requestHashHeader", requestHashHeader)
        pickableSubchannels.put((Endpoint)childLbState.getKey(),
      }
    long minWeight = Collections.min(serverWeights.values());
   *
    @Override

              if (childLbState.getCurrentState() == IDLE) {
   * Triggers a connection attempt for the first IDLE child load balancer.
  @Nullable
  private final ThreadSafeRandom random;
 * addresses. Each request is routed to a host by hashing some property of the request and finding
      for (ChildLbState childLbState : children) {
          SubchannelView subchannelView = pickableSubchannels.get(ring.get(index).addrKey);
    int numReady = 0;
          + " config selector always generates a hash.");
          usingRandomHash = true;
    private final boolean hasEndpointInConnectingState;
        new RingHashPicker(syncContext, ring, getChildLbStates(), requestHashHeaderKey, random);
  private String validateNoDuplicateAddresses(List<EquivalentAddressGroup> addrList) {
  RingHashLoadBalancer(Helper helper, ThreadSafeRandom random) {
        case READY:

import java.util.HashMap;
    RingHashConfig config = (RingHashConfig) resolvedAddresses.getLoadBalancingPolicyConfig();
        // Per gRFC A61, because of sticky-TF with PickFirst's auto reconnect on TF, we ignore
      }
  private static final Status RPC_HASH_NOT_FOUND =
          .collect(Collectors.joining("; "));
        Math.ceil(normalizedMinWeight * config.minRingSize) / normalizedMinWeight,
    private final List<RingEntry> ring;
          // RPCs can be buffered if the next subchannel is pending (per A62). Otherwise, RPCs
        }
    }
    // implementation's behavior: when weights aren't provided, all hosts should get an equal
import java.util.Objects;
      if (!usingRandomHash) {
    // Avoid synchronization between pickSubchannel and subchannel's connectivity state change,
      totalWeight += weight;
      Endpoint endpoint = new Endpoint(entry.getKey());
          SubchannelView subchannelView = pickableSubchannels.get(ring.get(index).addrKey);
    }
      this.addrKey = addrKey;
import io.grpc.Attributes;

        i++;


        handleNameResolutionError(unavailableStatus);
    long totalWeight = 0L;

      return MoreObjects.toStringHelper(this)
  /**
          break;
import io.grpc.util.MultiChildLoadBalancer;
 * Licensed under the Apache License, Version 2.0 (the "License");
    private final ConnectivityState connectivityState;
    // the endpoints in IDLE state (if any) to trigger a connection attempt on
      this.maxRingSize = maxRingSize;
    if (!addressValidityStatus.isOk()) {
  private List<RingEntry> ring;
  private final SynchronizationContext syncContext;
  }
import com.google.common.base.Joiner;
          if (subchannelView.connectivityState == READY) {
          pickableSubchannels.get(ring.get(targetIndex).addrKey).childLbState;
        }
    // Now do the ringhash specific logic with weights and building the ring
    for (ChildLbState childLbState : getChildLbStates()) {
      return originalSubchannel.getCurrentPicker().pickSubchannel(args);
  }
        // entry to attempt connection.
    logger = XdsLogger.withLogId(InternalLogId.allocate("ring_hash_lb", helper.getAuthority()));
        Status unavailableStatus = Status.UNAVAILABLE.withDescription(
      RingHashConfig that = (RingHashConfig) o;
    }
      overallState = CONNECTING;
        weight = 1L;
        if (childLbState.getCurrentState() == CONNECTING) {
    private final SynchronizationContext syncContext;
    Multiset<String> dups = HashMultiset.create();
    }
    if (totalWeight > UnsignedInteger.MAX_VALUE.longValue()) {
      Long weight = eag.getAttributes().get(XdsAttributes.ATTR_SERVER_WEIGHT);
    for (EquivalentAddressGroup eag : addrList) {
import java.util.Set;
    }
    if (numReady == 0 && numTF > 0 && numConnecting == 0 && numIdle > 0) {
        mid = (low + high) / 2;
import io.grpc.SynchronizationContext;

    // gRFC A61: if the aggregated connectivity state is TRANSIENT_FAILURE or CONNECTING and
    this.currentConnectivityState = overallState;

      Status.INTERNAL.withDescription("RPC hash not found. Probably a bug because xds resolver"
 * you may not use this file except in compliance with the License.
      return unavailableStatus;
          numIdle++;

  RingHashLoadBalancer(Helper helper) {
          break;
      }
        serverWeights.put(addrKey, weight);
   *   <li> If there is one subchannel in TRANSIENT_FAILURE state and there is
    List<EquivalentAddressGroup> addrList = resolvedAddresses.getAddresses();
    }
import java.util.stream.Collectors;
    List<RingEntry> ring = new ArrayList<>();
   * <p>Aggregation rules (in order of dominance):
   * </ol>
      if (serverWeights.containsKey(addrKey)) {
      if (requestHashHeaderKey == null) {
  }
    // TODO(chengyuanzhang): can be more performance-friendly with
    }

      return mid;

    if (config == null) {
import static com.google.common.base.Preconditions.checkNotNull;
        (double) config.maxRingSize);
import java.util.Map;
    Map<EquivalentAddressGroup, Long> serverWeights = new HashMap<>();
    final long maxRingSize;
 *     http://www.apache.org/licenses/LICENSE-2.0
    } else if (numConnecting > 0) {
      logger.log(XdsLogLevel.DEBUG, "UpdateOverallBalancingState called after shutdown");

              }
              if (childLbState.getCurrentState() == IDLE) {
      this.requestHashHeader = requestHashHeader;

      this.requestHashHeaderKey = requestHashHeaderKey;

      totalWeight += weight;
    Status addressValidityStatus = validateAddrList(addrList);
      Status unavailableStatus = Status.UNAVAILABLE.withDescription("Ring hash lb error: EDS "
    if (this.currentConnectivityState == SHUTDOWN) {
    long totalWeight = 0;
      pickableSubchannels = new HashMap<>(children.size());
   *   <li>If there are <em>2 or more</em> subchannels in TRANSIENT_FAILURE, overall state is
      Long weight = eag.getAttributes().get(XdsAttributes.ATTR_SERVER_WEIGHT);
            return childLbState.getCurrentPicker().pickSubchannel(args);
      int high = ring.size() - 1;
      // or each address contains a per-address weight attribute. If a weight is not provided,
        for (int i = 0; i < ring.size(); i++) {
   */

   * <ol>
        }
          return PickResult.withError(RPC_HASH_NOT_FOUND);

      this.hasEndpointInConnectingState = hasConnectingState;
    public boolean equals(Object o) {
          high =  mid - 1;

  /**
      return eag;
    double normalizedMinWeight = (double) minWeight / totalWeight;
import static io.grpc.ConnectivityState.IDLE;
        if (headerValues != null) {
      switch (state) {
      do {
          if (subchannelView.connectivityState  == READY) {
      return this.minRingSize == that.minRingSize
  /**
        Status unavailableStatus = Status.UNAVAILABLE.withDescription(
import io.grpc.EquivalentAddressGroup;
      handleNameResolutionError(unavailableStatus);
      Status unavailableStatus = Status.UNAVAILABLE.withDescription("Ring hash lb error: EDS "
import io.grpc.xds.client.XdsLogger;
            : Metadata.Key.of(config.requestHashHeader, Metadata.ASCII_STRING_MARSHALLER);
        sb.append(i);
    // that's fine (the ring-building algorithm can handle this). This preserves the original
 * Unless required by applicable law or agreed to in writing, software
  @Override
              "Ring hash lb error: EDS resolution was successful, but returned a sum of weights too"
        boolean requestedConnection = hasEndpointInConnectingState;

      return unavailableStatus;
      // Per GRFC A61 use the first address for the hash
    }
    syncContext = checkNotNull(helper.getSynchronizationContext(), "syncContext");
 */
    double currentHashes = 0.0;

   *   <li>If there is at least one subchannel in READY state, overall state is READY</li>
    Collections.sort(ring);
      }
    return null;


import com.google.common.annotations.VisibleForTesting;
   * state changes.
   *   TRANSIENT_FAILURE (to allow timely failover to another policy)</li>
    private final Endpoint addrKey;

    }
          }
    // back down to fit.
    }
  }
          String.format(

    // Find the ring entry with hash next to (clockwise) the RPC's hash (binary search).
    }
      // return the pick from the original subchannel hit by hash, which is probably an error
          // ignore it
import io.grpc.ConnectivityState;
    private final Map<Endpoint, SubchannelView> pickableSubchannels;  // read-only
      if (weight == null) {
