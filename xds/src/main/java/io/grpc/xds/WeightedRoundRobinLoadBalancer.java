    return picker;
    // to pick a high weight subchannel in such corner cases.
            ConnectivityState.TRANSIENT_FAILURE, createReadyPicker(getChildLbStates()));
      return Integer.toUnsignedLong(sequence.getAndIncrement());
          notYetUsableEndpoints);
      int pick = scheduler.pick();
                weightUpdatePeriodNanos, errorUtilizationPenalty);
        if (!resolvingAddresses && newState == ConnectivityState.IDLE) {
          .addLongCounter(ENDPOINT_WEIGHT_STALE_COUNTER, staleEndpoints.get(),
      // We compute weightLowerBound and clamp it to 1 from below so that in the
      this.enableOobLoadReport = enableOobLoadReport;
import io.grpc.xds.orca.OrcaPerRequestUtil;
        unscaledMeanWeight = sumWeight / numWeightedChannels;
        return true;
      }
      return usesRoundRobin;
import java.util.logging.Level;
    // Assuming the mean of all known weights is M, StaticStrideScheduler will clamp
      } else {
 *  Users may also configure through xDS control plane via custom lb policy. But that is much more
          break;
      long weightUpdatePeriodNanos = 1_000_000_000L; // 1s
            (WeightedRoundRobinLoadBalancerConfig) resolvedAddresses.getLoadBalancingPolicyConfig();

        "{update}",
      if (orcaReportListener != null
    AtomicInteger notYetUsableEndpoints = new AtomicInteger();
      while (true) {
    }
      checkNotNull(children, "children");
    }
      // the lists cannot contain duplicate subchannels
        Lists.newArrayList("grpc.lb.locality", "grpc.lb.backend_service"),
      if (!(o instanceof WeightedRoundRobinPicker)) {
    Helper helper = getHelper();
    } else {
    for (ChildLbState child : getChildLbStates()) {
    }
  private static final DoubleHistogramMetricInstrument ENDPOINT_WEIGHTS_HISTOGRAM;
          nonEmptySince = ticker.nanoTime();

import com.google.common.base.MoreObjects;
        double utilization =
     * this index should be picked now. If false, the counter is incremented again,
   */
    return new WeightedChildLbState(key, pickFirstLbProvider);
          }
    final class OrcaReportListener implements OrcaPerRequestReportListener, OrcaOobReportListener {
                      + ", attrs=" + resolvedAddresses.getAttributes());
    RR_FALLBACK_COUNTER = metricInstrumentRegistry.registerLongCounter(
        }
        // the weights aren't 1, so it doesn't go through this path.
    public static Builder newBuilder() {
    public boolean equals(Object o) {

        if (state == ConnectivityState.CONNECTING || state == ConnectivityState.IDLE) {
      }
 *       String wrrConfig = "{\"loadBalancingConfig\":" +
        "EXPERIMENTAL. Number of scheduler updates in which there were not enough endpoints "
      }
import io.grpc.SynchronizationContext;
 * To use WRR, users may configure through channel serviceConfig. Example config:

        return false;
 *            .defaultServiceConfig(serviceConfig)
      Status unavailableStatus = Status.UNAVAILABLE.withDescription(
            report.getApplicationUtilization() > 0 ? report.getApplicationUtilization()
        "{endpoint}",
    }
    if (resolvedAddresses.getLoadBalancingPolicyConfig() == null) {
    /*
 *
      int numWeightedChannels = 0;

  }
          weightUpdatePeriodNanos,
    StaticStrideScheduler(float[] weights, AtomicInteger sequence) {

      this.weightUpdatePeriodNanos = weightUpdatePeriodNanos;
import io.grpc.util.MultiChildLoadBalancer;
    // This is done as a performance optimization by limiting the number of rounds for picks
      Preconditions.checkArgument(!children.isEmpty(), "empty child list");
      }

import static com.google.common.base.Preconditions.checkNotNull;
    // weights bigger than M*kMaxRatio and weights smaller than M*kMinRatio.
    ENDPOINT_WEIGHT_NOT_YET_USEABLE_COUNTER = metricInstrumentRegistry.registerLongCounter(
    if (notYetUsableEndpoints.get() > 0) {
              "NameResolver returned no WeightedRoundRobinLoadBalancerConfig. addrs="
  }
    }
      float errorUtilizationPenalty = 1.0F;
    final float errorUtilizationPenalty;
     * generations based on W(backend).

  @VisibleForTesting
      @Override
          }
import io.grpc.NameResolver;
import io.grpc.LongCounterMetricInstrument;
    }
          if (newState.getState().equals(ConnectivityState.READY)) {
     * If we have the same three backends with weights:
      long blackoutPeriodNanos = 10_000_000_000L; // 10s
          int weight = (int) Math.round(scalingFactor * Math.min(weights[i], unscaledMaxWeight));
    }
        this.blackoutPeriodNanos = blackoutPeriodNanos;
   * go/static-stride-scheduler
      double scalingFactor = K_MAX_WEIGHT / unscaledMaxWeight;
      owner.removeSubchannel(this);
          .recordDoubleHistogram(ENDPOINT_WEIGHTS_HISTOGRAM, newWeight,
        return this;
    if (backendService != null) {
      helper.getMetricRecorder()
        if (utilization > 0 && report.getQps() > 0) {

    // Without properly weighted channels, we do plain vanilla round_robin.
    }
          TimeUnit.NANOSECONDS, timeService);
    }
        }
    config =

      orcaReportListener = new OrcaReportListener(errorUtilizationPenalty);
  private final Ticker ticker;
        return new WrrSubchannel(super.createSubchannel(args), WeightedChildLbState.this);
      }
        if ((weight * generation + offset) % K_MAX_WEIGHT < K_MAX_WEIGHT - weight) {
      return hashCode;
      List<SubchannelPicker> pickers = new ArrayList<>(children.size());
      // Adjust max value s.t. ratio does not exceed K_MAX_RATIO. This should
        long generation = sequence / scaledWeights.length;
          return;
      Builder setOobReportingPeriodNanos(long oobReportingPeriodNanos) {
        int backendIndex = (int) (sequence % scaledWeights.length);
    WeightedRoundRobinPicker(List<ChildLbState> children, boolean enableOobLoadReport,
                                                 float errorUtilizationPenalty) {
    if (weightUpdateTimer != null) {
    final long weightUpdatePeriodNanos;
        sum += picker.hashCode();
      subchannels.add(wrrSubchannel);
        Lists.newArrayList("grpc.lb.locality", "grpc.lb.backend_service"),
        Lists.newArrayList("grpc.lb.locality", "grpc.lb.backend_service"),
      boolean enableOobLoadReport = false;
      if (currentPicker != null && currentPicker instanceof WeightedRoundRobinPicker) {
     * and the new element is checked. An atomically incremented counter keeps track of our
   * The Static Stride Scheduler is more performant than other implementations of the EDF
        long sequence = this.nextSequence();
        false);
      int numChannels = weights.length;
     * X(backend,generation) = (W(backend) * generation) % kMaxWeight >= kMaxWeight - W(backend)
  private static final LongCounterMetricInstrument ENDPOINT_WEIGHT_NOT_YET_USEABLE_COUNTER;
      PickResult pickResult = pickers.get(pick).pickSubchannel(args);
    this.infTime = ticker.nanoTime() + Long.MAX_VALUE;
        updateBalancingState(
    private OrcaReportListener orcaReportListener;
      this.scaledWeights = scaledWeights;
  private void updateWeight(WeightedRoundRobinPicker picker) {
    }
        "{endpoint}",
          && this.enableOobLoadReport == that.enableOobLoadReport
          && pickers.size() == other.pickers.size()
    private final Subchannel delegate;
        config.enableOobLoadReport, config.errorUtilizationPenalty, sequence);
            + "older than the expiration period",
      weightUpdateTimer = syncContext.schedule(this, config.weightUpdatePeriodNanos,
        nonEmptySince = infTime;
      } else if (now - nonEmptySince < config.blackoutPeriodNanos
        this.weightUpdatePeriodNanos = weightUpdatePeriodNanos;
     * F     F     T
      return new Builder();
import io.grpc.xds.orca.OrcaOobUtil;
   * Scheduler, as it removes the need for a priority queue (and thus mutex locks).
  }
          enableOobLoadReport,
        if (weights[i] <= 0) {
    private long nextSequence() {
        Lists.newArrayList("grpc.target"),
   * Updates picker with the list of active subchannels (state == READY).
      Builder setWeightUpdatePeriodNanos(long weightUpdatePeriodNanos) {
    // But, it also makes WeightedRoundRobin to send slightly more requests to
      weightUpdateTimer.cancel();
     * <p>
  @Override
      }
      WeightedRoundRobinLoadBalancerConfig that = (WeightedRoundRobinLoadBalancerConfig) o;
    // for edge cases where channels have large differences in subchannel weights.


    // This is not necessarily a downside, though. Perhaps this is not a problem at
          blackoutPeriodNanos,
      subchannels.remove(wrrSubchannel);
    Status status = super.acceptResolvedAddresses(resolvedAddresses);
        } else {
              ImmutableList.of(locality, backendService));
  }
    this.updateWeightTask = new UpdateWeightTask();
      }

    }
      this.scheduler = new StaticStrideScheduler(newWeights, sequence);
    public PickResult pickSubchannel(PickSubchannelArgs args) {
        if (weight > 0) {
            .copyWithStreamTracerFactory(
      }
          && config.blackoutPeriodNanos > 0) {
import java.util.Set;

      }
        Lists.newArrayList("grpc.target"),
                weightExpirationPeriodNanos, enableOobLoadReport, oobReportingPeriodNanos,

    }
  private SubchannelPicker createReadyPicker(Collection<ChildLbState> activeList) {
        }
    if (!weightsEffective) {
      @Override
      // MultiChildLB will request connection immediately on subchannel IDLE.
  @VisibleForTesting
        updateWeight((WeightedRoundRobinPicker) currentPicker);
     * Modular arithmetic allows us to evenly distribute picks and skips between
    }
    }
      }
    }
    }

    AtomicInteger staleEndpoints = new AtomicInteger();
import com.google.common.annotations.VisibleForTesting;
      return !this.scheduler.usesRoundRobin();
        return false;
      // We need at least two weights for WRR to be distinguishable from round_robin.
    final long blackoutPeriodNanos;
        if (newWeight == 0) {
          .add("errorUtilizationPenalty", errorUtilizationPenalty)
import java.util.logging.Logger;
      helper.getMetricRecorder()
      for (float weight : weights) {


    private static final double K_MAX_RATIO = 10;
      this.backendService = "";
        }

      public Subchannel createSubchannel(CreateSubchannelArgs args) {
      @Override
          numWeightedChannels++;
      helper.getMetricRecorder()
     * backend and generation through modular arithmetic within the pick() method.
 * you may not use this file except in compliance with the License.
          continue;
    private final Set<WrrSubchannel> subchannels = new HashSet<>();
    @Override

            + "with valid weight, which caused the WRR policy to fall back to RR behavior",
    private static final int K_MAX_WEIGHT = 0xFFFF;

  static final class StaticStrideScheduler {
        updateBalancingState(
 * Copyright 2023 The gRPC Authors
import java.util.HashSet;
      checkArgument(weights.length >= 1, "Couldn't build scheduler: requires at least one weight");
    if (locality != null) {
      weightUpdateTimer.cancel();
                                                 long weightExpirationPeriodNanos,
     * T     F     T
      Builder setEnableOobLoadReport(boolean enableOobLoadReport) {
        return backendIndex;
      this.sequence = checkNotNull(sequence, "sequence");

    }
  }
    // Parallel lists (column-based storage instead of normal row-based storage of List<Struct>).
      for (ChildLbState child : children) {
  }
   *
    @Override
    }
 *   - customPolicy:
      for (ChildLbState childLbState : getChildLbStates()) {
    if (activeList.isEmpty()) {
          && this.weightUpdatePeriodNanos == that.weightUpdatePeriodNanos
      return delegate;

import java.util.concurrent.ScheduledExecutorService;
    float[] newWeights = new float[picker.children.size()];
    createAndApplyOrcaListeners();
 * You may obtain a copy of the License at
        return this;
      subchannel = ((WrrSubchannel) subchannel).delegate();


      Subchannel subchannel = pickResult.getSubchannel();
                                                 long oobReportingPeriodNanos,
          if (report.getEps() > 0 && errorUtilizationPenalty > 0) {
      if (!enableOobLoadReport) {
      this.reportListeners = reportListeners;
        if (nonEmptySince == infTime) {
        "grpc.lb.wrr.endpoint_weight_stale",
import io.grpc.DoubleHistogramMetricInstrument;
                      + resolvedAddresses.getAddresses()
      int weightLowerBound = (int) Math.ceil(scalingFactor * unscaledMeanWeight * K_MIN_RATIO);
  private static final LongCounterMetricInstrument ENDPOINT_WEIGHT_STALE_COUNTER;
    private WeightedRoundRobinLoadBalancerConfig(long blackoutPeriodNanos,
        return this;
        }
    private volatile long lastUpdated;
 *        channel = ManagedChannelBuilder.forTarget("test:///lb.test.grpc.io")
        pickers.add(wChild.getCurrentPicker());
    final long oobReportingPeriodNanos;
    }
      }

          && this.weightExpirationPeriodNanos == that.weightExpirationPeriodNanos

        @Override
                                                 long weightUpdatePeriodNanos,
      // No READY subchannels
              wChild.getOrCreateOrcaListener(config.errorUtilizationPenalty),
      long weightExpirationPeriodNanos = 180_000_000_000L; //3min
        super.updateBalancingState(newState, newPicker);

        }
    private final boolean enableOobLoadReport;
        notYetUsableEndpoints.incrementAndGet();
  @Override
    this.ticker = checkNotNull(ticker, "ticker");
            owner.nonEmptySince = infTime;


    private double getWeight(AtomicInteger staleEndpoints, AtomicInteger notYetUsableEndpoints) {
        }
 *       data: '{ "enableOobLoadReport": true }'
      WeightedRoundRobinLoadBalancerConfig build() {
      this.locality = "";
      }

    }
        unscaledMeanWeight = 1;
          && Float.compare(this.errorUtilizationPenalty, that.errorUtilizationPenalty) == 0;
      } else {

      }
      WeightedRoundRobinLoadBalancer.class.getName());
    private final AtomicInteger sequence;

    // frequently traverse through the entire subchannel list within the pick method.
    List<ChildLbState> activeList = getReadyChildren();
    }
import io.grpc.ConnectivityState;
     * Selects index of next backend server.

/**
import io.grpc.services.MetricReport;
 *           "\"weightUpdatePeriod\":\"1s\"}}]}";
        "grpc.lb.wrr.endpoint_weight_not_yet_usable",
    private volatile long nonEmptySince;
  @Override
      helper.getMetricRecorder()
        reportListeners.add(wChild.getOrCreateOrcaListener(errorUtilizationPenalty));
          && enableOobLoadReport == other.enableOobLoadReport

    }
 *        serviceConfig = (Map<String, ?>) JsonParser.parse(wrrConfig);
      this.delegate = checkNotNull(delegate, "delegate");
   * The Static Stride Scheduler works by iterating through the list of subchannel weights
  private static final LongCounterMetricInstrument RR_FALLBACK_COUNTER;
import java.util.Objects;
          getLb().requestConnection();
      Builder setErrorUtilizationPenalty(float errorUtilizationPenalty) {
        int weight = Short.toUnsignedInt(scaledWeights[backendIndex]);
     * The sequence of picked backend indices is given by
    super.shutdown();
  private final Runnable updateWeightTask;
  }
    private boolean updateWeight(float[] newWeights) {
      this.children = children;
      // ensure that we on average do at most K_MAX_RATIO rounds for picks.
        if (config.enableOobLoadReport) {
          .addLongCounter(RR_FALLBACK_COUNTER, 1, ImmutableList.of(helper.getChannelTarget()),
        ConnectivityState state = childLbState.getCurrentState();
  static {
  final class WeightedChildLbState extends ChildLbState {
    @Override
     * T     T     T
    updateWeight(picker);
        // numWeightedChannels == 1 also behaves like RR because the weights are all the same, but
     * Each element in the conceptual array is a boolean indicating whether the backend at
      this.sequence = sequence;
     * F     T     T
final class WeightedRoundRobinLoadBalancer extends MultiChildLoadBalancer {
 */
 *  <pre>
        }

      private Builder() {
    // The current values of 10 and 0.1 were chosen without any experimenting. It should
          .toString();

    final boolean enableOobLoadReport;
      } else {
          scaledWeights[i] = (short) Math.round(scalingFactor * unscaledMeanWeight);
      super.shutdown();

      });
  }
                OrcaPerRequestUtil.getInstance().newOrcaClientStreamTracerFactory(
          && this.oobReportingPeriodNanos == that.oobReportingPeriodNanos
          // Float.compare considers NaNs equal

import com.google.common.base.Preconditions;
                  .build());
 * limitations under the License.
      public void onLoadReport(MetricReport report) {
        "grpc.lb.wrr.endpoint_weights",
    private final boolean usesRoundRobin;
import java.util.List;
    }
  private String backendService = "";
        return 0;
   * <ul>
   * The way in which this is implemented is through a static stride scheduler. 
        false);
        }
import com.google.common.collect.Lists;
      }
    }
        = MetricInstrumentRegistry.getDefaultRegistry();

      WeightedChildLbState wChild = (WeightedChildLbState) child;
   *  <li>pick() - O(n)
import java.util.concurrent.TimeUnit;
    // potentially very bad tasks (that would have near-zero weights) than zero.
      if (isConnecting) {
    private final List<SubchannelPicker> pickers;
    ENDPOINT_WEIGHTS_HISTOGRAM = metricInstrumentRegistry.registerDoubleHistogram(
 *  localityLbPolicies:

    }
      public void updateBalancingState(ConnectivityState newState, SubchannelPicker newPicker) {
  final class WrrSubchannel extends ForwardingSubchannel {
import java.util.Collection;

   * and using modular arithmetic to proportionally distribute picks, favoring entries 
      this.backendService = backendService;
    @Override
            penalty = report.getEps() / report.getQps() * errorUtilizationPenalty;
      if (config == null) {
          isConnecting = true;
  }
        return pickResult.copyWithSubchannel(subchannel)
      Builder setBlackoutPeriodNanos(long blackoutPeriodNanos) {
              OrcaOobUtil.OrcaReportingConfig.newBuilder()
    public void run() {

        } else {
        staleEndpoints.incrementAndGet();
      double sumWeight = 0;
      } else {
        return new WeightedRoundRobinLoadBalancerConfig(blackoutPeriodNanos,

    final long weightExpirationPeriodNanos;
   * <p>

import com.google.common.collect.ImmutableList;

    this.timeService = checkNotNull(helper.getScheduledExecutorService(), "timeService");
      @SuppressWarnings("UnusedReturnValue")
          && sequence == other.sequence
    /** Returns {@code true} if weights are different than round_robin. */

      }

     * Returns the next sequence number and atomically increases sequence with wraparound.
      }
    }
      }
    // updateWeight(float[]).
     * walking across and down: {0,1,2,2,1,2,0,2,1,2,2}.
    } else {
    // The ith element of children corresponds to the ith element of pickers, listeners, and even
            + "weight information",
  private ScheduledHandle weightUpdateTimer;


   * The Static Stride Scheduler is an implementation of an earliest deadline first (EDF) scheduler
import io.grpc.xds.orca.OrcaPerRequestUtil.OrcaPerRequestReportListener;
      long oobReportingPeriodNanos = 10_000_000_000L; // 10s
      this.enableOobLoadReport = enableOobLoadReport;
  private final class UpdateWeightTask implements Runnable {
              ImmutableList.of(locality, backendService));
          && new HashSet<>(pickers).containsAll(other.pickers);
        double newWeight = 0;
    // all, and we can increase this value if needed to save CPU cycles.
  static final class WeightedRoundRobinLoadBalancerConfig {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          ^ Boolean.hashCode(enableOobLoadReport)
    private final List<OrcaPerRequestReportListener> reportListeners;
    static final class Builder {
        weight = newWeight;
    public WeightedChildLbState(Object key, LoadBalancerProvider policyProvider) {
  @Override
        this.errorUtilizationPenalty = errorUtilizationPenalty;
 */
    @Override
    @Override
      short[] scaledWeights = new short[numChannels];
      return this.blackoutPeriodNanos == that.blackoutPeriodNanos

     * F     F     T
      }

    // In this case, without these clips, it would potentially require the scheduler to
              ImmutableList.of(helper.getChannelTarget()),
      if (now - lastUpdated >= config.weightExpirationPeriodNanos) {
        public void onSubchannelState(ConnectivityStateInfo newState) {
      getHelper().updateBalancingState(state, picker);
     * To reduce the variance and spread the wasted work among different picks,
 *           "\"weightExpirationPeriod\":\"180s\"," +
          newWeight = report.getQps() / (utilization + penalty);

    boolean usesRoundRobin() {
        this.errorUtilizationPenalty = errorUtilizationPenalty;

  // The metric instruments are only registered once and shared by all instances of this LB.
      newWeights[i] = newWeight > 0 ? (float) newWeight : 0.0f;
   * <p>
    updateWeightTask.run();

    private volatile StaticStrideScheduler scheduler;

 *  </pre>
import static com.google.common.base.Preconditions.checkArgument;
      private final float errorUtilizationPenalty;
    }
    boolean weightsEffective = picker.updateWeight(newWeights);
        return this;

              ImmutableList.of(helper.getChannelTarget()),
      return hashCode == other.hashCode
  /**
          .add("enableOobLoadReport", enableOobLoadReport)
    public void addSubchannel(WrrSubchannel wrrSubchannel) {
    private final List<ChildLbState> children; // May only be accessed from sync context
                    reportListeners.get(pick)));
      float unscaledMaxWeight = 0;
  }
        this.weightExpirationPeriodNanos = weightExpirationPeriodNanos;
import io.grpc.EquivalentAddressGroup;
    String backendService
      this.errorUtilizationPenalty = errorUtilizationPenalty;
        = resolvedAddresses.getAttributes().get(NameResolver.ATTR_BACKEND_SERVICE);
  private final SynchronizationContext syncContext;
 * distributed under the License is distributed on an "AS IS" BASIS,
  static final class WeightedRoundRobinPicker extends SubchannelPicker {
        return weight;
        return pickResult.copyWithSubchannel(subchannel);
     * A 2D array is compactly represented as a function of W(backend), where the row
import io.grpc.LoadBalancer;
      if (numWeightedChannels > 0) {
import io.grpc.xds.orca.OrcaOobUtil.OrcaOobReportListener;
      this.errorUtilizationPenalty = errorUtilizationPenalty;
          && Float.compare(errorUtilizationPenalty, other.errorUtilizationPenalty) == 0
        unscaledMaxWeight = Math.min(unscaledMaxWeight, (float) (K_MAX_RATIO * unscaledMeanWeight));
  private final ScheduledExecutorService timeService;
    private final WeightedChildLbState owner;
  private WeightedRoundRobinLoadBalancerConfig config;
        this.oobReportingPeriodNanos = oobReportingPeriodNanos;
 *           "\"oobReportingPeriod\":\"10s\"," +
 *  </pre>
      this.locality = locality;
            ConnectivityState.CONNECTING, new FixedResultPicker(PickResult.withNoResult()));
  public void shutdown() {
        return 0;
          .add("pickers", pickers)
      for (WrrSubchannel weightedSubchannel : wChild.subchannels) {
    private final float errorUtilizationPenalty;
  protected ChildLbState createChildLbState(Object key) {
      return orcaReportListener;
    }
        "{weight}",
  WeightedRoundRobinLoadBalancer(Helper helper, Ticker ticker, Random random) {
  }
      }
        return this;
    }
     * X(backend,generation) | generation ∈ [0,kMaxWeight).
    /**
    private final AtomicInteger sequence;
      usesRoundRobin = numWeightedChannels < 2;
    // decrease the amount of sequences that the scheduler must traverse through in order
import io.grpc.util.ForwardingSubchannel;
          oobReportingPeriodNanos,
 *           "[{\"weighted_round_robin\":{\"enableOobLoadReport\":true, " +
import java.util.Random;
    }
  }
        "EXPERIMENTAL. Number of endpoints from each scheduler update that don't yet have usable "
        false);
  @VisibleForTesting
    }
    }
      if (subchannel == null) {
          unscaledMaxWeight = Math.max(weight, unscaledMaxWeight);
        "EXPERIMENTAL. The histogram buckets will be endpoint weight ranges.",
 *  }
    }
      // Note that, since we cap the weights to stay within K_MAX_RATIO, meanWeight might not
     * <p>
    public void shutdown() {
  private void updateBalancingState(ConnectivityState state, SubchannelPicker picker) {

      this.oobReportingPeriodNanos = oobReportingPeriodNanos;
          && orcaReportListener.errorUtilizationPenalty == errorUtilizationPenalty) {
/*
    public int hashCode() {
    }
  }
      return MoreObjects.toStringHelper(WeightedRoundRobinPicker.class)

  private final long infTime;
     */
 * <pre> {@code
              ImmutableList.of(helper.getChannelTarget()),
      
        }
  }
    @Override

  private final AtomicInteger sequence;
 * Unless required by applicable law or agreed to in writing, software
                  .setReportInterval(config.oobReportingPeriodNanos, TimeUnit.NANOSECONDS)

      double newWeight = ((WeightedChildLbState) picker.children.get(i)).getWeight(staleEndpoints,
        Lists.newArrayList("grpc.target"),
    for (int i = 0; i < picker.children.size(); i++) {
                                                 boolean enableOobLoadReport,
import java.util.concurrent.atomic.AtomicInteger;
        "grpc.lb.wrr.rr_fallback",
   *  <li>nextSequence() - O(1)

      super(key, policyProvider);
  private static final Logger log = Logger.getLogger(
      return Objects.hash(

      handleNameResolutionError(unavailableStatus);
      if (other == this) {
      }
import io.grpc.LoadBalancerProvider;
    //
 * A {@link LoadBalancer} that provides weighted-round-robin load-balancing over the
                : report.getCpuUtilization();
    }
     * <p>
    }
    log.log(Level.FINE, "weighted_round_robin LB created");
  @VisibleForTesting
 *           "\"blackoutPeriod\":\"10s\"," +
    this.syncContext = checkNotNull(helper.getSynchronizationContext(), "syncContext");
      double unscaledMeanWeight;
    public String toString() {

    WeightedRoundRobinPicker picker = new WeightedRoundRobinPicker(ImmutableList.copyOf(activeList),
  public WeightedRoundRobinLoadBalancer(Helper helper, Ticker ticker) {

        // Prefer application utilization and fallback to CPU utilization if unset.
          double penalty = 0;
     * W(backend) = {2,3,6} scaled to max(W(backend)) = 6, then X(backend,generation) is:
      // match the actual mean of the values that end up in the scheduler.
   * <p>
          listener.onSubchannelState(newState);
      this.weightExpirationPeriodNanos = weightExpirationPeriodNanos;
  private SubchannelPicker currentPicker = new FixedResultPicker(PickResult.withNoResult());
    @Override
      owner.addSubchannel(this);
      currentPicker = picker;
    private static final double K_MIN_RATIO = 0.1;
        Lists.newArrayList("grpc.lb.locality", "grpc.lb.backend_service"),
      }
        // Fall back to round robin if all values are non-positives. Note that
      this.pickers = pickers;
    this(helper, ticker, new Random());
 * {@link EquivalentAddressGroup}s from the {@link NameResolver}. The subchannel weights are
     * an offset that varies per backend index is also included to the calculation.
      // worst case, we represent tiny weights as 1.
      boolean isConnecting = false;
    return status;
    super(OrcaOobUtil.newOrcaReportingHelper(helper));
        "EXPERIMENTAL. Number of endpoints from each scheduler update whose latest weight is "

    }
        long offset = (long) K_MAX_WEIGHT / 2 * backendIndex;
   * from an EDF scheduler is a periodic one that can be achieved through modular arithmetic. 
      // For equality we treat pickers as a set; use hash code as defined by Set
     * <p>
      WeightedRoundRobinPicker other = (WeightedRoundRobinPicker) o;
          errorUtilizationPenalty);
      List<OrcaPerRequestReportListener> reportListeners = new ArrayList<>(children.size());
              ImmutableList.of(locality, backendService));

    public OrcaReportListener getOrCreateOrcaListener(float errorUtilizationPenalty) {
        lastUpdated = ticker.nanoTime();
      }
      }
          scaledWeights[i] = (short) Math.max(weight, weightLowerBound);
      return new WrrChildLbStateHelper();
  }
  @VisibleForTesting
      long now = ticker.nanoTime();
   * with higher weights. It is based on the observation that the intended sequence generated 
 *       name: weighted_round_robin
      this.hashCode = sum
          ^ Float.hashCode(errorUtilizationPenalty);
      currentConnectivityState = state;
 * determined by backend metrics using ORCA.
      }
        return pickResult;
    }
      return children;
import io.grpc.MetricInstrumentRegistry;
    public void start(SubchannelStateListener listener) {
          sumWeight += weight;
      Builder setWeightExpirationPeriodNanos(long weightExpirationPeriodNanos) {
    WrrSubchannel(Subchannel delegate, WeightedChildLbState owner) {
import io.grpc.ConnectivityStateInfo;
    MetricInstrumentRegistry metricInstrumentRegistry
    if (staleEndpoints.get() > 0) {
        Lists.newArrayList(),
        Lists.newArrayList("grpc.target"),
import io.grpc.Status;
      }
 * See the License for the specific language governing permissions and
              ImmutableList.of(locality, backendService));
      return unavailableStatus;
      this.blackoutPeriodNanos = blackoutPeriodNanos;
          OrcaOobUtil.setListener(weightedSubchannel, null, null);
    final class WrrChildLbStateHelper extends ChildLbStateHelper {
        return this;
     * F     T     T
 *
  private String locality = "";
 *  complex to set up. Example config:
      }
    }
          weightExpirationPeriodNanos,
 * Licensed under the Apache License, Version 2.0 (the "License");
      @SuppressWarnings("UnusedReturnValue")
import io.grpc.SynchronizationContext.ScheduledHandle;
    @VisibleForTesting
    @Override
package io.grpc.xds;
        return orcaReportListener;

  }
      }
      delegate().start(new SubchannelStateListener() {
    if (state != currentConnectivityState || !picker.equals(currentPicker)) {
      this.owner = checkNotNull(owner, "owner");
    protected Subchannel delegate() {
    @Override
    this.sequence = new AtomicInteger(random.nextInt());
        this.enableOobLoadReport = enableOobLoadReport;
        WeightedChildLbState wChild = (WeightedChildLbState) child;
      for (int i = 0; i < numChannels; i++) {
     */
    String locality = resolvedAddresses.getAttributes().get(WeightedTargetLoadBalancer.CHILD_NAME);
    public boolean equals(Object o) {
          .addLongCounter(ENDPOINT_WEIGHT_NOT_YET_USEABLE_COUNTER, notYetUsableEndpoints.get(),
      updateBalancingState(ConnectivityState.READY, createReadyPicker(activeList));
    @Override
      for (SubchannelPicker picker : pickers) {
      OrcaReportListener(float errorUtilizationPenalty) {
      // Scales weights s.t. max(weights) == K_MAX_WEIGHT, meanWeight is scaled accordingly.
        return 0;

      }
 *

}

    int pick() {
  public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
      if (!(o instanceof WeightedRoundRobinLoadBalancerConfig)) {
        false);
    public int hashCode() {

 *     http://www.apache.org/licenses/LICENSE-2.0
  private void createAndApplyOrcaListeners() {
 *            .build();
 *           "\"errorUtilizationPenalty\":\"1.0\"," +
      int sum = 0;
    public void removeSubchannel(WrrSubchannel wrrSubchannel) {
 *  See related documentation: https://cloud.google.com/service-mesh/legacy/load-balancing-apis/proxyless-configure-advanced-traffic-management#custom-lb-config
     * represents the generation and the column represents the backend index:
     * B0    B1    B2
          OrcaOobUtil.setListener(weightedSubchannel,
    private volatile double weight = 0;
  }
  protected void updateOverallBalancingState() {
    }
        unscaledMaxWeight = 1;
    private final short[] scaledWeights;
        float errorUtilizationPenalty, AtomicInteger sequence) {
  /*
    } else {
    List<ChildLbState> getChildren() {


import io.grpc.Deadline.Ticker;
import java.util.ArrayList;
    ENDPOINT_WEIGHT_STALE_COUNTER = metricInstrumentRegistry.registerLongCounter(
   */

    }
    //
    protected ChildLbStateHelper createChildHelper() {
      }

    if (weightUpdateTimer != null && weightUpdateTimer.isPending()) {
    private final int hashCode;
      }
   * in which each object's deadline is the multiplicative inverse of the object's weight.
