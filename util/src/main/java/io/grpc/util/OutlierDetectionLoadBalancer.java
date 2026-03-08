
      return "EndpointTracker{"
import io.grpc.EquivalentAddressGroup;
          checkArgument(enforcementPercentage >= 0 && enforcementPercentage <= 100);
        endpointTrackerMap.resetCallCounters();
    /**
        resolvedAddresses.toBuilder().setLoadBalancingPolicyConfig(config.childConfig).build());

    OutlierDetectionPicker(SubchannelPicker delegate) {
      // Outlier detection is not configured, but we have a lingering timer. Let's cancel it and
      for (EndpointTracker tracker : trackerMap.values()) {
      public Builder setBaseEjectionTimeNanos(long baseEjectionTimeNanos) {

      // The multiplier should not go negative.
          addressMap.get(address).addSubchannel(this);
        return this;
/*
      }
        int requestVolume = 50;
      = Attributes.Key.create("endpointTrackerKey");
      int maxEjectionPercent = 10;
  public void handleNameResolutionError(Status error) {

    OutlierDetectionLoadBalancerConfig config;
      }
  /**
        if (tracker.inactiveVolume() < config.failurePercentageEjection.requestVolume) {
      FailurePercentageEjection(Builder builder) {
          config.failurePercentageEjection.requestVolume);
    public String toString() {
          tracker.unejectSubchannels();
    private final Subchannel delegate;
    }
    }
      FailurePercentageEjection failurePercentageEjection;
  private Long detectionTimerStartNanos;

     * to reset the ejection time multiplier.
      for (EndpointTracker tracker : trackersWithVolume) {
    }
              + '}';
        this.intervalNanos = intervalNanos;
      return trackerMap;
      public Builder setSuccessRateEjection(

    public void updateAddresses(List<EquivalentAddressGroup> addressGroups) {
import static java.util.concurrent.TimeUnit.NANOSECONDS;

        if (tracker.subchannelsEjected()) {
    }
    public final FailurePercentageEjection failurePercentageEjection;


      }
    private SubchannelStateListener subchannelStateListener;

      if (endpointTracker != null) {
      this.logger = logger;
        return false;
        // has an entry for the new address, we associate this subchannel with it.
  /**
    return switchLb.acceptResolvedAddresses(
          this.minimumHosts = minimumHosts;
   */
      long maxEjectionTimeNanos =

   * rates of all of the addresses.
      addressCount += addressGroup.getAddresses().size();
      this.logger = logger;
    }
        return;
        return this;
    }
    private OutlierDetectionLoadBalancerConfig config;
      }
package io.grpc.util;


          @Nullable ClientStreamTracer.Factory delegateFactory) {
        }

    for (Map.Entry<SocketAddress, Set<SocketAddress>> e : addressEndpointMap.entrySet()) {
  public void shutdown() {
    void cancelTracking() {
import io.grpc.Status;
    /** Calculates the mean of the given values. */
      return subchannels.add(subchannel);
      /** Builds a new instance of {@link OutlierDetectionLoadBalancerConfig}. */
 */
    switchLb = new GracefulSwitchLoadBalancer(childHelper);
    void resetEjectionTimeMultiplier() {

        initialDelayNanos = config.intervalNanos;
    /**
        // We go from a single address to having multiple, making this subchannel uneligible for
          ClientStreamTracer delegateTracer = delegateFactory.newClientStreamTracer(info, headers);
        /** The minimum amount of hosts needed for success rate ejection. */
  /**
      if (subchannelsEjected() && !subchannel.isEjected()) {
  }
        }



          && addressMap.containsKey(addressGroups.get(0).getAddresses().get(0))) {
          return;
   * Implementations provide different ways of ejecting outlier addresses..
          tracker.resetCallCounters();
      ImmutableList.Builder<OutlierEjectionAlgorithm> algoListBuilder = ImmutableList.builder();
          subchannel.eject();
    boolean isEjected() {
      // Make sure that the subchannel is in the same ejection state as the new tracker it is
    final class OutlierDetectionSubchannelStateListener implements SubchannelStateListener {
        return this;
        return delegate.getAttributes().toBuilder().set(ENDPOINT_TRACKER_KEY, endpointTracker)
              tracker.incrementCallCount(status.isOk());

  final EndpointTrackerMap endpointTrackerMap;
        }
      detectionTimerHandle = syncContext.scheduleWithFixedDelay(new DetectionTimer(config, logger),
      this.config = config;
          this.threshold = threshold;
      return inactiveCallCounter.successCount.get() + inactiveCallCounter.failureCount.get();
        // We go from, previously uneligble, multiple address mode to a single address. If the map
     * Wraps the actual listener so that state changes from the actual one can be intercepted.

    endpointTrackerMap.keySet().retainAll(endpoints);
    @VisibleForTesting
 * <p>This implements the outlier detection gRFC:


     * updated to match the tracker's if needed.
  final Map<SocketAddress, EndpointTracker> addressMap = new HashMap<>();
      int totalEndpoints = 0;
        }
    }
import java.util.HashSet;

      return successRateEjection != null || failurePercentageEjection != null;
      if (config.successRateEjection == null && config.failurePercentageEjection == null) {
          if (new Random().nextInt(100) < config.successRateEjection.enforcementPercentage) {
      this.delegate = new HealthProducerHelper(delegate);
        // If success rate is below the threshold, eject the address.
      }

      for (EndpointTracker tracker: trackerMap.values()) {

  private ScheduledHandle detectionTimerHandle;
        }
    /** Builds a new {@link OutlierDetectionLoadBalancerConfig}. */
    }
   */
        this.delegate = helper.createSubchannel(args);
    }

        }
  private final SynchronizationContext syncContext;
      for (EndpointTracker tracker : trackerMap.values()) {
              maxEjectionDurationSecs);
    /** Tracks both successful and failed call counts. */
      }
    @Override
    }

    }
    this.ticker = ticker;
        this.stdevFactor = builder.stdevFactor;

  }
      ejected = true;
    // If outlier detection is actually configured, start a timer that will periodically try to
    public void ejectOutliers(EndpointTrackerMap trackerMap, long ejectionTimeNanos) {
    FailurePercentageOutlierEjectionAlgorithm(OutlierDetectionLoadBalancerConfig config,
    private EndpointTracker endpointTracker;
        this.minimumHosts = builder.minimumHosts;
import com.google.common.collect.ForwardingMap;
    /**
    private static final class CallCounter {
   */
        this.enforcementPercentage = builder.enforcementPercentage;
    }

        this.delegate = delegate;
        double maxFailureRate = ((double)config.failurePercentageEjection.threshold) / 100;
 * Endpoint e2 : [a3] is tracked with EndpointTracker t2
          // ...but only enforce this based on the enforcement percentage.

    void ejectSubchannels(long ejectionTimeNanos) {
   * This picker delegates the actual picking logic to a wrapped delegate, but associates a {@link
      public Builder setMaxEjectionTimeNanos(long maxEjectionTimeNanos) {
  private final Helper childHelper;
        }
import java.util.concurrent.atomic.AtomicLong;
          delegate.onSubchannelState(newState);

    @Override
                                                          int volume) {
      public static class Builder {
            public void streamClosed(Status status) {
        if (tracker.ejectionTimeNanos != null) {
          return this;
     * If the {@link Subchannel} is considered for outlier detection the associated {@link
      // for a fresh start.
      }
    /**
    private final Map<Set<SocketAddress>, EndpointTracker> trackerMap;
      } else {
      // If a timer has been previously created we need to cancel it and reset all the call counters
import io.grpc.SynchronizationContext.ScheduledHandle;
    // In the new pick first: created at construction, delegates to health consumer listener;
import java.util.concurrent.ScheduledExecutorService;
    }
        return;


          return new ForwardingClientStreamTracer() {


        this.minimumHosts = builder.minimumHosts;
import io.grpc.ChannelLogger.ChannelLogLevel;
      for (Set<SocketAddress> endpoint : endpoints) {
      double mean = mean(successRates);
      } else if (hasSingleAddress(getAllAddresses()) && !hasSingleAddress(addressGroups)) {
      public static final class Builder {
              + "addresses=" + delegate.getAllAddresses()
        int enforcementPercentage = 100;
  @Override
  public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
      }
  private static boolean hasSingleAddress(List<EquivalentAddressGroup> addressGroups) {
          return;
    private Helper delegate;
        /**
  final class OutlierDetectionSubchannel extends ForwardingSubchannel {
          EndpointTracker tracker = addressMap.get(address);
import java.util.HashMap;
      endpointTrackerMap.cancelTracking();
   * This timer will be invoked periodically, according to configuration, and it will look for any
      this.intervalNanos = builder.intervalNanos;
      delegate.updateAddresses(addressGroups);
          logger.log(ChannelLogLevel.WARNING,
      logger.log(ChannelLogLevel.INFO, "Subchannel ejected: {0}", this);
     * <p>Note that this method is not thread safe as the swap is not done atomically. This is

      if (tracker.inactiveVolume() >= volume) {
    }
      AtomicLong failureCount = new AtomicLong();
    this.timeService = checkNotNull(helper.getScheduledExecutorService(), "timeService");
    /** Builds a list of algorithms that are enabled in the given config. */
      addressMap.put(e.getKey(), endpointTrackerMap.get(e.getValue()));
    }
        subchannel.eject();
    @Override
      }
      return subchannel;
import java.util.Set;
      return activeCallCounter.successCount.get() + activeCallCounter.failureCount.get();
      activeCallCounter = inactiveCallCounter;
      }
        }
      this.logger = delegate.getChannelLogger();
        // allow the total ejections to go one above the max, but at the same time it assures at
        this.successRateEjection = successRateEjection;
        this.requestVolume = builder.requestVolume;
        }
          this.minimumHosts = minimumHosts;
      }
 *     http://www.apache.org/licenses/LICENSE-2.0
      public Builder setIntervalNanos(long intervalNanos) {

      }
        algoListBuilder.add(new SuccessRateOutlierEjectionAlgorithm(config, logger));
        if (tracker.successRate() < requiredSuccessRate) {
    boolean outlierDetectionEnabled() {
        }
      }
  @VisibleForTesting
    if (config.outlierDetectionEnabled()) {
      // We could also have multiple addressGroups and get an update for multiple new ones. This is
   * Maintains a mapping from endpoint (a set of addresses) to their trackers.
    boolean removeSubchannel(OutlierDetectionSubchannel subchannel) {
      } else {
  public static final class OutlierDetectionLoadBalancerConfig {
      this.maxEjectionTimeNanos = builder.maxEjectionTimeNanos;
 * First, addressMap maps from socket address -> endpoint tracker : [a1 -> t1, a2 -> t1, a3 -> t2]
      this.config = config;
              return delegateTracer;
          continue;
      return ImmutableSet.copyOf(subchannels);
    EndpointTracker(OutlierDetectionLoadBalancerConfig config) {
    /**
    }
        this.childConfig = childConfig;
    private ConnectivityStateInfo lastSubchannelState;
    @Nullable

            .copyWithStreamTracerFactory(new ResultCountingClientStreamTracerFactory(
    void clearEndpointTracker() {
    private final ChannelLogger logger;
   * required rate is not fixed, but is based on the mean and standard deviation of the success
        totalValue += value;
    void decrementEjectionTimeMultiplier() {
        // If a timer has started earlier we cancel it and use the difference between the start
          mean - stdev * (config.successRateEjection.stdevFactor / 1000f);
      int ejectedEndpoints = 0;
        tracker.resetEjectionTimeMultiplier();
       */


    }
          return this;
          tracker.addSubchannel(this);
    // Add any new ones.
          endpointTracker.removeSubchannel(this);
    @Override

      // Only consider addresses that have the minimum request volume specified in the config.
      for (OutlierEjectionAlgorithm algo : OutlierEjectionAlgorithm.forConfig(config, logger)) {
      detectionTimerStartNanos = null;
        int enforcementPercentage = 100;
        this.baseEjectionTimeNanos = baseEjectionTimeNanos;
            @Override
 * <p>The implementation maintains two maps. Each endpoint status is tracked using an
      // Outlier detection only supports subchannels with a single address, but the list of
      public final int requestVolume;
          subchannel = ((OutlierDetectionSubchannel) subchannel).delegate();
        this.subchannelStateListener = healthConsumerListener;
  final class OutlierDetectionPicker extends SubchannelPicker {
    void incrementCallCount(boolean success) {
        /** The product of this and the standard deviation of success rates determine the ejection


     *
      this.failurePercentageEjection = builder.failurePercentageEjection;
    private CallCounter inactiveCallCounter = new CallCounter();
      /** The longest time an address can be ejected. */
      }
import com.google.common.base.Ticker;
    @Override
      @Override
import javax.annotation.Nullable;
      }
      } else {
        algo.ejectOutliers(endpointTrackerMap, detectionTimerStartNanos);
    }



      }

    }
     */
 * The two maps are:

      endpointTrackerMap.swapCounters();

        double difference = value - mean;

        super.start(listener);
    // In th old pick first: created at subchannel.start(), delegates to subchannel state listener.
      PickResult pickResult = delegate.pickSubchannel(args);
      double stdev = standardDeviation(successRates, mean);
        // If the map has an entry for the new address, we associate this subchannel with it.



      private final ClientStreamTracer.Factory delegateFactory;
 */
    SuccessRateOutlierEjectionAlgorithm(OutlierDetectionLoadBalancerConfig config,
        // Remove the current subchannel from the old address it is associated with in the map.
    long inactiveVolume() {
      public final int enforcementPercentage;
      double squaredDifferenceSum = 0;

      subchannel.setEndpointTracker(this);
     * How many percent of the addresses have been ejected.
    @Override
      delegate.updateBalancingState(newState, new OutlierDetectionPicker(newPicker));
    /** The configuration for failure percentage ejection. */
          ejectedEndpoints++;

    return trackersWithVolume;


  private final ChannelLogger logger;
        // allow the total ejections to go one above the max, but at the same time it assures at

      // If we don't have enough endpoints with significant volume then there's nothing to do.
     * Uneject a currently ejected address.
      /** The interval between outlier detection sweeps. */
    }

/**
    @Override
      }
      if (trackerMap.isEmpty()) {
                pickResult.getStreamTracerFactory()));
        tracker.setConfig(config);
        }
      }
      } else if (!subchannelsEjected() && subchannel.isEjected()) {
                                                    ChannelLogger logger) {
      /** The algorithm agnostic maximum percentage of addresses that can be ejected. */

          checkArgument(requestVolume >= 0);
    endpointTrackerMap.updateTrackerConfigs(config);
        // If this address has already been ejected, we need to immediately eject this Subchannel.

 * Wraps a child {@code LoadBalancer} while monitoring for outlier backends and removing them from
      this.config = config;
     * When OD gets disabled we need to uneject any subchannels that may have been ejected and
      this.maxEjectionPercent = builder.maxEjectionPercent;
    private final OutlierDetectionLoadBalancerConfig config;
      // associated with.
  private final ScheduledExecutorService timeService;
      ejected = false;
      subchannel.clearEndpointTracker();
 * the use of the child LB.
      this.config = config;
        initialDelayNanos = Math.max(0L,
          = Math.max(config.baseEjectionTimeNanos, config.maxEjectionTimeNanos);
      }
    private volatile CallCounter activeCallCounter = new CallCounter();
    /**
 * EndpointTracker has reference to all the subchannels of the corresponding endpoint.
    final class ResultCountingClientStreamTracerFactory extends ClientStreamTracer.Factory {
        this.enforcementPercentage = builder.enforcementPercentage;
      }
      double requiredSuccessRate =
    }
    }

        SubchannelStateListener upstreamListener =
      CallCounter tempCounter = activeCallCounter;
    void swapCounters() {
        }
      List<EndpointTracker> trackersWithVolume = trackersWithVolume(trackerMap,
      checkState(ejectionTimeNanos != null, "not currently ejected");

  }
    public static final class Builder {
          checkArgument(minimumHosts >= 0);
    private Long ejectionTimeNanos;
        }
    // Marked as volatile to assure that when the inactive counter is swapped in as the new active
    }
      OutlierDetectionSubchannel subchannel = new OutlierDetectionSubchannel(args, delegate);
  /**
      public final int stdevFactor;
import java.util.Random;

    void putNewTrackers(OutlierDetectionLoadBalancerConfig config,
    boolean addSubchannel(OutlierDetectionSubchannel subchannel) {
    public final long baseEjectionTimeNanos;
     * that don't have ejected subchannels and uneject ones that have spent the maximum ejection

 * Endpoint e1 : [a1, a2] is tracked with EndpointTracker t1
    void setConfig(OutlierDetectionLoadBalancerConfig config) {
      public final int minimumHosts;
import io.grpc.ConnectivityStateInfo;
        if (trackerMap.ejectionPercentage() >= config.maxEjectionPercent) {
    OutlierDetectionSubchannel(CreateSubchannelArgs args, Helper helper) {
      Object childConfig;
                                        ChannelLogger logger) {

        lastSubchannelState = newState;
    EndpointTrackerMap() {
import static com.google.common.base.Preconditions.checkState;
    childHelper = new ChildHelper(checkNotNull(helper, "helper"));
      private final EndpointTracker tracker;
import io.grpc.ChannelLogger;
      for (double value : values) {
 * limitations under the License.
    }
          // Only eject some endpoints based on the enforcement percentage.
      }
      this.endpointTracker = endpointTracker;
        if (!ejected) {
   * Creates a new instance of {@link OutlierDetectionLoadBalancer}.
          checkArgument(threshold >= 0 && threshold <= 100);
    /** Determine if any outlier detection algorithms are enabled in the config. */
      for (EndpointTracker tracker : trackersWithVolume) {

            }
        }
      long intervalNanos = 10_000_000_000L; // 10s

        SocketAddress address = addressGroups.get(0).getAddresses().get(0);
    @VisibleForTesting
          };
    @Override

import io.grpc.Internal;
        EndpointTracker tracker = addressMap.get(addressGroups.get(0).getAddresses().get(0));
        // If we are above or equal to the max ejection percentage, don't eject any more. This will

        return this;
      // The instant in time beyond which the address should no longer be ejected. Also making sure
      ejectionTimeMultiplier = 0;
import java.util.ArrayList;
      trackerMap = new HashMap<>();
      }
    }
          tracker.unejectSubchannels();
        endpointTracker.removeSubchannel(this);
      return pickResult;
      activeCallCounter.reset();
                tracker,
      return subchannels.remove(subchannel);
    public static final class SuccessRateEjection {
      this.successRateEjection = builder.successRateEjection;
      }
      }
  /**

        }
      }

      inactiveCallCounter.reset();
      }
 * Copyright 2022 The gRPC Authors
    /** Resets the call counters for all the trackers in the map. */
    }
        }
      for (double value : values) {
    }
        public Builder setEnforcementPercentage(int enforcementPercentage) {
      /** Set to enable success rate ejection. */
      if (config.failurePercentageEjection != null) {
      ejectionTimeMultiplier = ejectionTimeMultiplier == 0 ? 0 : ejectionTimeMultiplier - 1;
   */
  }
import io.grpc.ClientStreamTracer;
 *

          checkArgument(enforcementPercentage >= 0 && enforcementPercentage <= 100);
      private final SubchannelStateListener delegate;
      public void onSubchannelState(ConnectivityStateInfo newState) {
   * Tracks additional information about the endpoint needed for outlier detection.
      /** For building new {@link FailurePercentageEjection} instances. */
     * EndpointTracker} should be set.
        public Builder setEnforcementPercentage(int enforcementPercentage) {
        /** The failure percentage that will result in an address being considered an outlier. */
    /** Swaps the active and inactive counters for each tracker. */
      SuccessRateEjection successRateEjection;
          config.successRateEjection.requestVolume);

    }
    void updateTrackerConfigs(OutlierDetectionLoadBalancerConfig config) {
    }
      /**
       * Sets the graceful child switch config the {@link OutlierDetectionLoadBalancer} delegates

        subchannelStateListener = listener;
  }
    double ejectionPercentage() {
        = (OutlierDetectionLoadBalancerConfig) resolvedAddresses.getLoadBalancingPolicyConfig();
      Subchannel subchannel = pickResult.getSubchannel();
        algoListBuilder.add(new FailurePercentageOutlierEjectionAlgorithm(config, logger));

      // No change in address plurality, we replace the single one with a new one.
  }
        tracker.addSubchannel(subchannel);
  /** Returns only the trackers that have the minimum configured volume to be considered. */
      // Only consider endpoints that have the minimum request volume specified in the config.
        // does.
    }

  }
        this.tracker = tracker;
      inactiveCallCounter = tempCounter;
        if (addressMap.containsKey(getAddresses().getAddresses().get(0))) {
    }
         */
    public final SuccessRateEjection successRateEjection;

    static double standardDeviation(Collection<Double> values, double mean) {
          || trackersWithVolume.size() == 0) {


      // a no-op as we will just continue to ignore multiple address subchannels.
      if (hasSingleAddress(getAllAddresses()) && hasSingleAddress(addressGroups)) {
      return ((double) inactiveCallCounter.successCount.get()) / inactiveVolume();
      }
     * time allowed.
public final class OutlierDetectionLoadBalancer extends LoadBalancer {
      this.baseEjectionTimeNanos = builder.baseEjectionTimeNanos;
        }

        }
      if (hasSingleAddress(addressGroups)

    public PickResult pickSubchannel(PickSubchannelArgs args) {
    }
        subchannel.uneject();
 *
        this.delegateFactory = delegateFactory;

            }
import com.google.common.collect.ImmutableList;
          return this;
        this.maxEjectionTimeNanos = maxEjectionTimeNanos;
   * The configuration for {@link OutlierDetectionLoadBalancer}.
    @Override
    private final SubchannelPicker delegate;
      long baseEjectionTimeNanos = 30_000_000_000L; // 30s
        this.delegate = helper.createSubchannel(args.toBuilder()
    // The map should only retain entries for endpoints in this latest update.
  /**


      if (trackersWithVolume.size() < config.failurePercentageEjection.minimumHosts
 * See the License for the specific language governing permissions and

  /** Counts how many addresses are in a given address group. */
    void resetCallCounters() {

    static List<OutlierEjectionAlgorithm> forConfig(OutlierDetectionLoadBalancerConfig config,
    }
    }
        return this;
     */
            tracker.ejectSubchannels(ejectionTimeNanos);
    /**
      return ejectionTimeNanos != null;
    void uneject() {
    public Subchannel createSubchannel(CreateSubchannelArgs args) {

        /** Only eject this percentage of outliers. */
      this.childConfig = builder.childConfig;
      }
        } else {
      /** Builds new instances of {@link SuccessRateEjection}. */
        return;
                          + "Parameters: successRate={1}, mean={2}, stdev={3}, "
      // If this endpoint does not have enough volume to be considered, skip to the next one.
        successRates.add(tracker.successRate());
   * ClientStreamTracer} with each pick to track the results of each subchannel stream.

  }

              tracker.incrementCallCount(status.isOk());
import java.util.List;
  static final class SuccessRateOutlierEjectionAlgorithm implements OutlierEjectionAlgorithm {
      for (OutlierDetectionSubchannel subchannel : subchannels) {
        // Remove the current subchannel from the old address it is associated with in the map.
      public Builder setChildConfig(Object childConfig) {
          tracker.removeSubchannel(this);
      }
        /** Builds a new instance of {@link SuccessRateEjection}. */
    void swapCounters() {
     * tracker for each closed stream.
        if (tracker.subchannelsEjected() && tracker.maxEjectionTimeElapsed(
                  tracker, tracker.successRate(),  mean, stdev, requiredSuccessRate);
        // outlier detection. Remove it from all trackers and reset the call counters of all the
    // one, all threads see the change and don't hold on to a reference to the now inactive counter.

      }

      return subchannels.contains(subchannel);
        subchannel.eject();
        // least one ejection, which the spec calls for. This behavior matches what Envoy proxy
    }



    public void updateBalancingState(ConnectivityState newState, SubchannelPicker newPicker) {
    void setEndpointTracker(EndpointTracker endpointTracker) {
      return Math.sqrt(variance);
    double successRate() {
    }
        public Builder setStdevFactor(int stdevFactor) {
    public boolean maxEjectionTimeElapsed(long currentTimeNanos) {
import com.google.common.annotations.VisibleForTesting;

          return new ClientStreamTracer() {
    addressMap.clear();
      public final int threshold;
    public final long intervalNanos;
     * At the end of a timer run we need to decrement the ejection time multiplier for trackers


        public Builder setThreshold(int threshold) {
    /** Adds a new tracker for every given address. */
        tracker.swapCounters();
      }

      }

        }
    }
 * Unless required by applicable law or agreed to in writing, software
      if (detectionTimerHandle != null) {
     */
 * distributed under the License is distributed on an "AS IS" BASIS,
          tracker.decrementEjectionTimeMultiplier();
 *
      }
    /** The configuration for success rate ejection. */
        if (delegateFactory != null) {
        totalEndpoints++;
 * EndpointTracker. E.g. for two endpoints with these address list and their tracker:
}
      AtomicLong successCount = new AtomicLong();
        squaredDifferenceSum += difference * difference;


  final class ChildHelper extends ForwardingLoadBalancerHelper {
      // changes in the address list plurality.
    @Override
    for (EquivalentAddressGroup addressGroup : resolvedAddresses.getAddresses()) {
      return currentTimeNanos - maxEjectionTimeNanos > 0;
    public void shutdown() {
      }
    public void run() {
      for (OutlierDetectionSubchannel subchannel : subchannels) {
          trackerMap.put(endpoint, new EndpointTracker(config));
      for (EndpointTracker tracker : trackerMap.values()) {
    }

        if (trackerMap.ejectionPercentage() >= config.maxEjectionPercent) {
      LoadBalancer.SubchannelStateListener healthConsumerListener =
    public final int maxEjectionPercent;
          return this;
      // the subchannel will be added to the map and be included in outlier detection.
      // we decide to eject the subchannel.
      // Subchannels are wrapped so that we can monitor call results and to trigger failures when
          checkArgument(requestVolume >= 0);
 * Updated upon address updates.
 *
     * expected to only be called from the timer that is scheduled at a fixed delay, assuring that
    /**

    boolean subchannelsEjected() {
    private boolean ejected;
        detectionTimerHandle.cancel();
    Set<OutlierDetectionSubchannel> getSubchannels() {
   * This child helper wraps the provided helper so that it can hand out wrapped {@link

                  "FailurePercentage algorithm detected outlier: {0}, failureRate={1}",
      checkArgument(config.successRateEjection != null, "success rate ejection config is null");

      ResultCountingClientStreamTracerFactory(EndpointTracker tracker,
        EndpointTracker tracker = subchannel.getAttributes().get(ENDPOINT_TRACKER_KEY);
   * This algorithm ejects addresses that don't maintain a required rate of successful calls. The

import java.util.Map;


     */
    /**
    protected Map<Set<SocketAddress>, EndpointTracker> delegate() {
        }

        public SuccessRateEjection build() {
  }


      public final int enforcementPercentage;
  @Override
      }
                  "SuccessRate algorithm detected outlier: {0}. "

import io.grpc.ClientStreamTracer.StreamInfo;
        }
      endpointTrackerMap.maybeUnejectOutliers(detectionTimerStartNanos);
            config.intervalNanos - (ticker.read() - detectionTimerStartNanos));
        int minimumHosts = 5;

    }
        /** Builds a new instance of {@link FailurePercentageEjection}. */
import io.grpc.ConnectivityState;
    // Update address -> tracker map.
              config.baseEjectionTimeNanos * ejectionTimeMultiplier,
        failureCount.set(0);
        successCount.set(0);
          return this;
            tracker.ejectSubchannels(ejectionTimeNanos);
      endpoints.add(endpoint);
      }


      }

    endpointTrackerMap.putNewTrackers(config, endpoints);
    boolean containsSubchannel(OutlierDetectionSubchannel subchannel) {
        return this;
    }
      Set<SocketAddress> endpoint = ImmutableSet.copyOf(addressGroup.getAddresses());

      if (endpointTracker != null) {
      double totalValue = 0;
          ejectionTimeNanos + Math.min(
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    public void start(SubchannelStateListener listener) {
    public Attributes getAttributes() {
      this.delegate = delegate;
      for (SocketAddress address : addressGroup.getAddresses()) {
    Set<Set<SocketAddress>> endpoints = new HashSet<>();
        super.start(new OutlierDetectionSubchannelStateListener(listener));

    long activeVolume() {
   */
      return totalValue / values.size();
      }
      long maxEjectionDurationSecs
          this.requestVolume = requestVolume;
             .addOption(HEALTH_CONSUMER_LISTENER_ARG_KEY, upstreamListener).build());
        addressEndpointMap.put(address, endpoint);
  /**

        public Builder setRequestVolume(int requestVolume) {
  static final class EndpointTracker {
      if (trackersWithVolume.size() < config.successRateEjection.minimumHosts
            detectionTimerStartNanos)) {
  /**
        if (subchannel instanceof OutlierDetectionSubchannel) {
                                              ChannelLogger logger) {
          return this;
    }
      @Nullable
      }
      return "OutlierDetectionSubchannel{"
     */
      }
    }
    int addressCount = 0;
      public Builder setFailurePercentageEjection(
    switchLb.shutdown();
        int stdevFactor = 1900;
      if (detectionTimerStartNanos == null) {
        this.maxEjectionPercent = maxEjectionPercent;
     * Builds instances of a {@link ClientStreamTracer} that increments the call count in the

          this.enforcementPercentage = enforcementPercentage;

   */
      super.shutdown();
    static double mean(Collection<Double> values) {
  private static final Attributes.Key<EndpointTracker> ENDPOINT_TRACKER_KEY
import io.grpc.SynchronizationContext;
        if (endpointTrackerMap.containsValue(endpointTracker)) {

  }
        // associated trackers.
        logger.log(ChannelLogLevel.INFO, "Subchannel unejected: {0}", this);

          return new SuccessRateEjection(this);
        Set<Set<SocketAddress>> endpoints) {
        /** The minimum address request volume to be considered for success rate ejection. */
    Map<SocketAddress, Set<SocketAddress>> addressEndpointMap = new HashMap<>();
 * You may obtain a copy of the License at
                          + "requiredSuccessRate={4}",

    }
    }
 * you may not use this file except in compliance with the License.
          }
      this.ejectionTimeNanos = ejectionTimeNanos;
          this.stdevFactor = stdevFactor;
          this.enforcementPercentage = enforcementPercentage;

          FailurePercentageEjection failurePercentageEjection) {
    List<EndpointTracker> trackersWithVolume = new ArrayList<>();
  static final class EndpointTrackerMap extends ForwardingMap<Set<SocketAddress>, EndpointTracker> {
        activeCallCounter.successCount.getAndIncrement();

      return ((double)inactiveCallCounter.failureCount.get()) / inactiveVolume();
    }
  }


      }
      if (healthConsumerListener != null) {
              + "subchannels=" + subchannels
import com.google.common.collect.ImmutableSet;
      this.logger = logger;
      public Builder setMaxEjectionPercent(int maxEjectionPercent) {
          if (new Random().nextInt(100) < config.failurePercentageEjection.enforcementPercentage) {

        return pickResult.copyWithSubchannel(subchannel)
        public Builder setMinimumHosts(int minimumHosts) {
      double variance = squaredDifferenceSum / values.size();
        }
      List<EndpointTracker> trackersWithVolume = trackersWithVolume(trackerMap,
    public final Object childConfig;
    }
      if (addressCount > 1) {
      void reset() {

          checkArgument(minimumHosts >= 0);
    void maybeUnejectOutliers(long detectionTimerStartNanos) {
  }
    }
@Internal
        // If we are above or equal to the max ejection percentage, don't eject any more. This will
        }
  }
    }

      /** The base time an address is ejected for. */
        this.failurePercentageEjection = failurePercentageEjection;

        }
        public Builder setMinimumHosts(int minimumHosts) {
   * OutlierDetectionSubchannel}s and manage the address info map.



    @Override
          return this;
  }
 * Licensed under the Apache License, Version 2.0 (the "License");
      // uneject any addresses we may have ejected.
          SuccessRateEjection successRateEjection) {
      List<EquivalentAddressGroup> addressGroups = args.getAddresses();
        tracker.resetCallCounters();

      SuccessRateEjection(Builder builder) {
      }
    ChannelLogger logger;
    private OutlierDetectionLoadBalancerConfig(Builder builder) {

        // does.
        int threshold = 85;
 * Second, trackerMap maps from unordered address set -> endpoint tracker.
    public final long maxEjectionTimeNanos;
        /** Only eject this percentage of outliers. */
    private final OutlierDetectionLoadBalancerConfig config;

        if (!trackerMap.containsKey(endpoint)) {
        }
  public OutlierDetectionLoadBalancer(Helper helper, Ticker ticker) {
      OutlierDetectionSubchannelStateListener(SubchannelStateListener delegate) {
  }
    DetectionTimer(OutlierDetectionLoadBalancerConfig config, ChannelLogger logger) {
    @Override

      public ClientStreamTracer newClientStreamTracer(StreamInfo info, Metadata headers) {
      // If neither algorithm is configured, no point in incrementing counters.
      return ejected;

    logger = helper.getChannelLogger();
    ChildHelper(Helper delegate) {
      detectionTimerStartNanos = ticker.read();
        }
 * https://github.com/grpc/proposal/blob/master/A50-xds-outlier-detection.md
      for (EndpointTracker tracker : trackersWithVolume) {
    protected Helper delegate() {
    }
       * to.
  }
        // least one ejection, which the spec calls for. This behavior matches what Envoy proxy
      ejectionTimeNanos = null;
  private Ticker ticker;
      } else if (!hasSingleAddress(getAllAddresses()) && hasSingleAddress(addressGroups)) {
    /** Eject any outlier addresses. */
    public static final class FailurePercentageEjection {
    } else if (detectionTimerHandle != null) {

         * threshold.
    private final ChannelLogger logger;
         * ejection.


     */
    }
    @Override
    }


  interface OutlierEjectionAlgorithm {
  /**
        /** The minimum amount of host for failure percentage ejection to be enabled. */
        // On the first go we use the configured interval.
    private int ejectionTimeMultiplier;
      }
      public final int requestVolume;
          Status.UNAVAILABLE.withDescription(
    return true;
              delegate().streamClosed(status);
  static final class FailurePercentageOutlierEjectionAlgorithm implements OutlierEjectionAlgorithm {
        if (!tracker.subchannelsEjected()) {
      } else {
      public OutlierDetectionLoadBalancerConfig build() {
      for (EndpointTracker tracker : trackerMap.values()) {
      }
              + '}';
      detectionTimerHandle.cancel();
          };
      if (subchannel != null) {
        this.requestVolume = builder.requestVolume;

              "The subchannel has been ejected by outlier detection")));
    endpointTrackerMap = new EndpointTrackerMap();
        subchannel.uneject();
import static com.google.common.base.Preconditions.checkNotNull;
    }
      }
    }
        // If the failure rate is above the threshold, we should eject...
   * outlier subchannels.
            @Override
     * Swaps the active and inactive counters.
    OutlierDetectionLoadBalancerConfig config
    }

    public String toString() {
          initialDelayNanos, config.intervalNanos, NANOSECONDS, timeService);
    double failureRate() {
    @VisibleForTesting
   */
    protected Subchannel delegate() {
    /** Calculates the standard deviation for the given values and their mean. */
  private static List<EndpointTracker> trackersWithVolume(EndpointTrackerMap trackerMap,
        if (tracker.subchannelsEjected()) {
        public Builder setRequestVolume(int requestVolume) {
            @Override

          args.getOption(HEALTH_CONSUMER_LISTENER_ARG_KEY);
      }
          return new FailurePercentageEjection(this);
        SocketAddress address = addressGroups.get(0).getAddresses().get(0);
     * only one timer is active at a time.
        }
      subchannelStateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(
      // we honor any maximum ejection time setting.
        return this;
    }
    void eject() {
        int requestVolume = 100;
    @Override
    @Override
        activeCallCounter.failureCount.getAndIncrement();
        }
  @VisibleForTesting
 *
    }
      /** Set to enable failure percentage ejection. */
      List<Double> successRates = new ArrayList<>();

    }
        if (tracker.failureRate() > maxFailureRate) {
    }
    }

    // detect outliers.

      return delegate;
    void resetCallCounters() {
    }

        if (addressMap.containsKey(address)) {
  final class DetectionTimer implements Runnable {
     */

      }
    private final Set<OutlierDetectionSubchannel> subchannels = new HashSet<>();
    }
    }
            new OutlierDetectionSubchannelStateListener(healthConsumerListener);

   */
      if (success) {
      }
            .build();


            public void streamClosed(Status status) {
     * Adds a subchannel to the tracker, while assuring that the subchannel ejection status is

    }
        public FailurePercentageEjection build() {
      if (subchannelStateListener != null) {
                  tracker, tracker.failureRate());
        return 0;
      ejectionTimeMultiplier++;
      return ((double)ejectedEndpoints / totalEndpoints) * 100;
    logger.log(ChannelLogLevel.DEBUG, "Received resolution result: {0}", resolvedAddresses);
          this.requestVolume = requestVolume;
          return this;
      }
     */
      return delegate;
  @Override
      return algoListBuilder.build();
      long initialDelayNanos;
   */
      }
      } else {
      if (lastSubchannelState != null) {
    for (EndpointTracker tracker : trackerMap.values()) {
        if (addressMap.containsKey(address)) {
    private final ChannelLogger logger;
              "Unexpected duplicated address {0} belongs to multiple endpoints", address);
  private final GracefulSwitchLoadBalancer switchLb;
          logger.log(ChannelLogLevel.DEBUG,
        // time and now as the interval.
    }
      // If we don't have enough endpoints with significant volume then there's nothing to do.
    void unejectSubchannels() {

        subchannelStateListener.onSubchannelState(lastSubchannelState);

      // Calculate mean and standard deviation of the fractions of successful calls.

      this.endpointTracker = null;
     */
          logger.log(ChannelLogLevel.DEBUG,

      if (config.successRateEjection != null) {
        return delegate.getAttributes();
    for (EquivalentAddressGroup addressGroup : addressGroups) {
        checkState(childConfig != null);
        checkState(childConfig != null);
          }
        int minimumHosts = 5;
      }

import io.grpc.LoadBalancer;

      public final int minimumHosts;

import io.grpc.Attributes;

      @Override
    this.syncContext = checkNotNull(helper.getSynchronizationContext(), "syncContext");
    }
import io.grpc.Metadata;
import java.util.Collection;
    }

      long maxEjectionTimeNanos = 300_000_000_000L; // 300s
    @VisibleForTesting

        this.threshold = builder.threshold;
         * The request volume required for an address to be considered for failure percentage
        }
            }
      }
    }
      for (EndpointTracker tracker : trackerMap.values()) {
        return new OutlierDetectionLoadBalancerConfig(this);

    }
    void ejectOutliers(EndpointTrackerMap trackerMap, long ejectionTimeNanos);
      // addressGroups associated with a subchannel can change at any time, so we need to react to

    switchLb.handleNameResolutionError(error);
      // If the subchannel is associated with a single address that is also already in the map
    public void ejectOutliers(EndpointTrackerMap trackerMap, long ejectionTimeNanos) {
        trackersWithVolume.add(tracker);
      }
import java.net.SocketAddress;
            protected ClientStreamTracer delegate() {
    logger.log(ChannelLogLevel.DEBUG, "OutlierDetection lb created.");
import static com.google.common.base.Preconditions.checkArgument;

          EndpointTracker tracker = addressMap.get(getAddresses().getAddresses().get(0));
    }
          || trackersWithVolume.size() == 0) {
      inactiveCallCounter.reset();
         */
        if (addressEndpointMap.containsKey(address)) {
      this.config = config;
