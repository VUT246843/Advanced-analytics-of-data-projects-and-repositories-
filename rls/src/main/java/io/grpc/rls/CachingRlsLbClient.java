  }
          "RLS channel service config: {0}",
  /** A Throttler never throttles. */
    abstract int getSizeBytes();
    }
    // Should only have 1 of following 3 cache entries
          .toString();
    }
    return CachedRouteLookupResponse.pendingResponse(
    Map<String, ?> routeLookupChannelServiceConfig =
  final class RlsPicker extends SubchannelPicker {
    periodicCleaner =
      extends LinkedHashLruCache<RouteLookupRequestKey, CacheEntry> {
    staleAgeNanos = rlsConfig.staleAgeInNanos();
  @CheckReturnValue
    void maybeRefresh() {

  private void pendingRpcComplete(PendingCacheEntry entry) {
import com.google.common.base.Ticker;
    }
        helper.triggerPendingRpcProcessing();
      synchronized (lock) { // Lock is already held, but ErrorProne can't tell
     * </pre>
 * See the License for the specific language governing permissions and
import com.google.common.util.concurrent.SettableFuture;


      rlsChannel.shutdownNow();
import io.grpc.ConnectivityState;
      try {
   * When any {@link CacheEntry} is evicted from {@link LruCache}, it performs {@link
import java.util.List;
    BackoffCacheEntry entry = new BackoffCacheEntry(routeLookupRequestKey, status, backoffPolicy,
              }
            }

  static final class PendingCacheEntry {
    protected Helper delegate() {
     * Refreshes cache entry by creating {@link PendingCacheEntry}. When the {@code
    public void registerBackendResponse(boolean throttled) {
        ticker.read() + delayNanos * 2);
    try {
    AutoCleaningEvictionListener(
      checkState(!response.targets().isEmpty(), "No targets returned by RLS");
              estimatedSizeBytes = linkedHashLruCache.estimatedSizeBytes();
        return PickResult.withError(
      }
import java.util.Arrays;
        createPendingEntry(routeLookupRequestKey, response, backoffPolicy));

      return this;
        }
    static CachedRouteLookupResponse pendingResponse(PendingCacheEntry pendingEntry) {
    String serverHost = null;

import io.grpc.MetricRecorder.BatchCallback;
package io.grpc.rls;
     * data still exists. Flow looks like following.
final class CachingRlsLbClient {

import com.google.common.base.Converter;
        RouteLookupRequestKey eldestKey, CacheEntry eldestValue, long now) {

              }
        createBackOffEntry(entry.routeLookupRequestKey, Status.fromThrowable(e),
        rlsChannel.notifyWhenStateChanged(currentState, this);
      gaugeRegistration.close();
  public static final int STRING_OVERHEAD_BYTES = 38;
        Collections.emptyList(), false);
      } else {
  abstract static class CacheEntry {

          wasInTransientFailure = false;
    }
      cacheEntry = linkedHashLruCache.read(routeLookupRequestKey);

    }
        if (childPolicyWrapper.getTarget().equals(target)) {
          ChannelLogLevel.DEBUG,
   */

      checkState((dataCacheEntry != null ^ pendingCacheEntry != null ^ backoffCacheEntry != null)
  static Status convertRlsServerStatus(Status status, String serverName) {
        new RefCountedChildPolicyWrapperFactory(
  }
    PendingCacheEntry(
        if (pendingCallCache.containsKey(routeLookupRequestKey)) {
    }
import io.grpc.rls.RlsProtoData.RouteLookupConfig;
  }
            long estimatedSizeBytes;
    BackoffCacheEntry(RouteLookupRequestKey routeLookupRequestKey, Status status,
      if (!hasData()) {
  @GuardedBy("lock")
   * changed after the return.
      return MoreObjects.toStringHelper(this)
          dataEntry.maybeRefresh();
import java.util.concurrent.TimeUnit;
      }

  // LRU cache based on access order (BACKOFF and actual data will be here)
            + "will be counted in this metric, not in grpc.rls.default_target_picks.", "{pick}",
    // GuardedBy CachingRlsLbClient.lock
     * <pre>
    childLbResolvedAddressFactory =
            rlsConfig.cacheSizeBytes(),
        headers.discardAll(RLS_DATA_KEY);

    return Status.UNAVAILABLE.withCause(status.getCause()).withDescription(
    @Override
        helper.getMetricRecorder().addLongCounter(DEFAULT_TARGET_PICKS_COUNTER, 1,

      }
  private static final class RlsLbHelper extends ForwardingLoadBalancerHelper {
  // any RPC on the fly will cached in this map
    final Helper helper;
    protected boolean isExpired(RouteLookupRequestKey key, CacheEntry value, long nowNanos) {
    }
  }
    // Beware that the listener can run immediately on the current thread
import io.grpc.LoadBalancer.PickSubchannelArgs;
    }
      return dataCacheEntry.getHeaderData();
 * distributed under the License is distributed on an "AS IS" BASIS,
    public String toString() {
    Runnable rlsServerConnectivityStateChangeHandler = new Runnable() {
  private static final class BackoffCacheEntry extends CacheEntry {
      ToStringHelper toStringHelper = MoreObjects.toStringHelper(this);
            helper);
  private BackoffCacheEntry createBackOffEntry(RouteLookupRequestKey routeLookupRequestKey,
    if (serverHost == null) {
        return "complete";
import io.grpc.Metadata;
        DataCacheEntry dataCacheEntry,
     * PendingCacheEntry} received data from RLS server, it will replace the data entry if valid
    @Override

    private final long staleTime;
  private final ResolvedAddressFactory childLbResolvedAddressFactory;
              if (value instanceof BackoffCacheEntry) {
    @Override
 * the server's decision. To reduce the performance penalty, {@link LruCache} is used.
      this.backoffPolicy = backoffPolicy;
                response.set(RESPONSE_CONVERTER.reverse().convert(value));
    }
    private final BackoffPolicy backoffPolicy;
        ListenableFuture<RouteLookupResponse> pendingCall,
    // called to impose the authority security restrictions.
    }

   * Implementation of {@link CacheEntry} contains error. This entry will transition to pending
          }

    }
    }
  private final long maxAgeNanos;
      }
              public void onNext(io.grpc.lookup.v1.RouteLookupResponse value) {
          synchronized (lock) {
      this.backoffPolicy = checkNotNull(backoffPolicy, "backoffPolicy");
    }
      staleTime = now + staleAgeNanos;
import java.util.UUID;
        if (childPolicyWrapper.getState() != ConnectivityState.TRANSIENT_FAILURE) {

          return useFallback(args);
    }
  private static final class AutoCleaningEvictionListener
  /** Performs any pending maintenance operations needed by the cache. */
 * You may obtain a copy of the License at
    @Override
    Builder setEvictionListener(
  private final BackoffPolicy.Provider backoffProvider;
        if (hasFallback) {
 */
    }
                lbPolicyConfig.getRouteLookupConfig().lookupService()));
  /** Implementation of {@link CacheEntry} contains valid data. */
      helper.getSynchronizationContext().execute(
      private boolean wasInTransientFailure;

}
            }
    RlsAsyncLruCache(long maxEstimatedSizeBytes,
  private final String metricsInstanceUuid = UUID.randomUUID().toString();
        @Nullable EvictionListener<RouteLookupRequestKey, CacheEntry> evictionListener) {


import io.grpc.LoadBalancer.Helper;
        }
    @Nullable

    }
            Arrays.asList(helper.getChannelTarget(), lookupService), Collections.emptyList());
    private BackoffPolicy.Provider backoffProvider = new ExponentialBackoffPolicy.Provider();

    ManagedChannelBuilder<?> rlsChannelBuilder = helper.createResolvingOobChannelBuilder(
  }
      checkState(state != null, "updateBalancingState hasn't yet been called");
import java.net.URISyntaxException;
    protected boolean isOldEnoughToBeEvicted(long now) {
    return entry;
    }
              // Cache updated. updateBalancingState() to reattempt picks
    /** Uses Subchannel connected to default target. */

      String defaultTarget = lbPolicyConfig.getRouteLookupConfig().defaultTarget();
      }
import io.grpc.MetricRecorder.BatchRecorder;
    private ConnectivityState state;
    @Override
      // Cache updated, but no need to call updateBalancingState because no RPCs were queued waiting
/*
                if (((BackoffCacheEntry) value).scheduledFuture.cancel(false)) {
  /** A header will be added when RLS server respond with additional header data. */
      if (!entry.scheduledFuture.cancel(false)) {

                  childPolicyWrapper.getTarget(), determineMetricsPickResult(pickResult)),
  /** Common cache entry data for {@link RlsAsyncLruCache}. */
                }
    @Nullable

    DataCacheEntry(RouteLookupRequestKey routeLookupRequestKey,
    }
      return value.isExpired(nowNanos);
    private final long expiryTimeNanos;
    io.grpc.lookup.v1.RouteLookupRequest routeLookupRequest = REQUEST_CONVERTER.convert(
          routeLookupRequestKey, Status.RESOURCE_EXHAUSTED.withDescription("RLS throttled"),
    Status getStatus() {
  private PendingCacheEntry createPendingEntry(
  private final RlsLbHelper helper;
                    "[RLS Entry {0}] RouteLookup failed: {1}", routeLookupRequestKey, t);
      linkedHashLruCache.close();
    private Throttler throttler = new HappyThrottler();
    }
  public static final int OBJ_OVERHEAD_B = 16;


    }
    logger.log(
      ListenableFuture<RouteLookupResponse> pendingCall,
        @Nullable EvictionListener<RouteLookupRequestKey, CacheEntry> evictionListener,
    }
    @Nullable
          .add("request", routeLookupRequestKey)
      return this.estimatedSizeBytes() > this.estimatedMaxSizeBytes();
    }
      return false;
      this.lbPolicyConfig = checkNotNull(lbPolicyConfig, "lbPolicyConfig");
      return toStringHelper.toString();
    }

    }
      fallbackChildPolicyWrapper = null;
      client.init();
   * CacheEntry#cleanup()} after original {@link EvictionListener} is finished.
      if (response.hasData()) {
        }, CACHE_ENTRIES_GAUGE, CACHE_SIZE_GAUGE);
    CachedRouteLookupResponse(
        PickResult pickResult = picker.pickSubchannel(args);
      logger.log(
        Ticker ticker, RlsLbHelper helper) {
            int estimatedSize;
import io.grpc.LongCounterMetricInstrument;
    linkedHashLruCache.cacheAndClean(routeLookupRequestKey, entry);
    private final long expireTime;
      int targetSize = 0;
              @Override
    /**
    boolean isPending() {
              }
    public PickResult pickSubchannel(PickSubchannelArgs args) {
          wasInTransientFailure = true;
import com.google.common.util.concurrent.MoreExecutors;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
            ? ((BackoffCacheEntry) cacheEntry).backoffPolicy : null,
import io.grpc.rls.RlsProtoData.RouteLookupResponse;

    }
    rlsStub.withDeadlineAfter(callTimeoutNanos, TimeUnit.NANOSECONDS)

          return PickResult.withNoResult();
      // on this result

      return MoreObjects.toStringHelper(this)
    @Nullable
        "EXPERIMENTAL. Number of entries in the RLS cache", "{entry}",

    @Override
  @GuardedBy("lock")
import io.grpc.LoadBalancer.PickResult;

  static Builder newBuilder() {
      fallbackChildPolicyWrapper = refCountedChildPolicyWrapperFactory.createOrGet(defaultTarget);
    // It is safe to use helper.getUnsafeChannelCredentials() because the client authenticates the
            "[RLS Entry {0}] Cache entry is stale, refreshing", routeLookupRequestKey);
    entry.scheduledFuture = scheduledExecutorService.schedule(
        return null;
    if (backoffPolicy == null) {
      rlsChannelBuilder.defaultServiceConfig(routeLookupChannelServiceConfig);
          .toString();
   * Viewer class for cached {@link RouteLookupResponse} and associated {@link ChildPolicyWrapper}.
      this.backoffProvider = checkNotNull(provider, "provider");
  final CachedRouteLookupResponse get(final RouteLookupRequestKey routeLookupRequestKey) {
    }
      return new CachedRouteLookupResponse(null, pendingEntry, null);
  @GuardedBy("lock")
      minEvictionTime = now + MIN_EVICTION_TIME_DELTA_NANOS;
    String defaultTarget = lbPolicyConfig.getRouteLookupConfig().defaultTarget();
import java.util.HashMap;
 *
        // Cache updated. updateBalancingState() to reattempt picks
    }

    int getSizeBytes() {
        routeLookupRequestKey, routeLookupResponse);
      if (cacheEntry == null
    private final RouteLookupResponse response;
          && !((BackoffCacheEntry) cacheEntry).isInBackoffPeriod())) {

  @GuardedBy("lock")
      return helper;
  private final RlsAsyncLruCache linkedHashLruCache;
    }
      synchronized (lock) { // Lock is already held, but ErrorProne can't tell
            boolean anyBackoffsCanceled = false;
    static CachedRouteLookupResponse backoffEntry(BackoffCacheEntry backoffEntry) {

    private final EvictionListener<RouteLookupRequestKey, CacheEntry> delegate;
        "EXPERIMENTAL. The current size of the RLS cache", "By",
    void triggerPendingRpcProcessing() {
            (childPolicyWrapper != null) ? childPolicyWrapper.getPicker() : null;
    public boolean shouldThrottle() {
  }
      long now = ticker.read();
     * Timeline                       | async refresh
      if (picker == null) {

      REQUEST_CONVERTER = new RlsProtoConverters.RouteLookupRequestConverter().reverse();
    @Override
    }

import io.grpc.ManagedChannelBuilder;
        headers.put(RLS_DATA_KEY, response.getHeaderData());
        DataCacheEntry dataEntry = ((DataCacheEntry) cacheEntry);
 *
            new AutoCleaningEvictionListener(builder.evictionListener),
import io.grpc.LoadBalancer.ResolvedAddresses;
    }
  @VisibleForTesting
    int getSizeBytes() {
import io.grpc.LongGaugeMetricInstrument;
      return dataCacheEntry.getChildPolicyWrapper();

    private final ListenableFuture<RouteLookupResponse> pendingCall;
      return true;
        }
    protected final RouteLookupRequestKey routeLookupRequestKey;
  static final class Builder {
      }
     *
        return null;
  static final class CachedRouteLookupResponse {
    // Assume UTF-16 (2 bytes) and overhead of a String object is 38 bytes
      final CacheEntry cacheEntry;
                + "RLS server returned: %s: %s",

    linkedHashLruCache.cacheAndClean(routeLookupRequestKey, entry);
          public void accept(BatchRecorder recorder) {
    @Override
    final SettableFuture<RouteLookupResponse> response = SettableFuture.create();
    refCountedChildPolicyWrapperFactory =
      // Cache updated. updateBalancingState() to reattempt picks
      return staleTime - now <= 0;
          return childPolicyWrapper;
    }

      }
    callTimeoutNanos = rlsConfig.lookupServiceTimeoutInNanos();
      if (pickResult.getStatus().isOk()) {
        final RouteLookupResponse response) {
      return new CachedRouteLookupResponse(null, null, backoffEntry);
      if (response.getHeaderData() != null && !response.getHeaderData().isEmpty()) {
        if (dataEntry.isStaled(ticker.read())) {
        if (currentState == ConnectivityState.TRANSIENT_FAILURE) {
              @Override
    @Override
    }
      }
  }
          // pending already requested
        backoffPolicy);
        PendingCacheEntry pendingEntry = pendingCallCache.get(routeLookupRequestKey);


    logger.log(ChannelLogLevel.DEBUG, "CachingRlsLbClient created");
    @Override
import io.grpc.rls.LbPolicyConfiguration.ChildPolicyWrapper;
     * entry2:                        | OV* | pending | hasValue | staled |
    }

    private final Status status;
          .add("status", status)
  @GuardedBy("lock")

    }

              estimatedSize = linkedHashLruCache.estimatedSize();
    // Constructor for DataCacheEntry causes updateBalancingState, but the picks can't happen until
    }
import com.google.errorprone.annotations.concurrent.GuardedBy;
    MetricInstrumentRegistry metricInstrumentRegistry
  public static final int BYTES_PER_CHAR = 2;
            serverName, status.getCode(), status.getDescription()));
   * cached, pending and backed-off due to error. The result remains same even if the status is
            synchronized (lock) {
    @VisibleForTesting
    synchronized (lock) {
  }
  }
      }
          ChannelLogLevel.DEBUG, "Can not get hostname from authority: {0}", helper.getAuthority());
    private final RlsLbHelper helper;
      this.lookupService = checkNotNull(lookupService, "rlsConfig");
        ChannelLogLevel.DEBUG,
    // Lock is held, so the task can't execute before the assignment
      // This checks whether the task has been cancelled and prevents a second execution.
import io.grpc.rls.LbPolicyConfiguration.RefCountedChildPolicyWrapperFactory;
    abstract boolean isExpired(long now);
        ConnectivityState currentState = rlsChannel.getState(false);
    private SubchannelPicker picker;

   */
      rlsPicker.close();


        rlsConfig.lookupService(), helper.getUnsafeChannelCredentials());
      return pendingCacheEntry != null;
            "grpc.lb.pick_result"), Collections.emptyList(),
      this.ticker = checkNotNull(ticker, "ticker");
    Builder setThrottler(Throttler throttler) {
            });
        return "fail";
              Collections.emptyList());
      return CachedRouteLookupResponse.backoffEntry(createBackOffEntry(
      for (ChildPolicyWrapper childPolicyWrapper : childPolicyWrappers) {
  /** Returns a Builder for {@link CachingRlsLbClient}. */
  private static final LongGaugeMetricInstrument CACHE_SIZE_GAUGE;
    }
      if (pendingCacheEntry != null) {
   */
      this.backoffCacheEntry = backoffCacheEntry;
      }
      this.dataCacheEntry = dataCacheEntry;
        return PickResult.withNoResult();
                    metricsInstanceUuid), Collections.emptyList());
          .add("staleTime", staleTime)

    lbPolicyConfig = checkNotNull(builder.lbPolicyConfig, "lbPolicyConfig");
    }
            }
      return dataCacheEntry != null;
            new StreamObserver<io.grpc.lookup.v1.RouteLookupResponse>() {
            entry.backoffPolicy);
    private Ticker ticker = Ticker.systemTicker();
  private final ManagedChannel rlsChannel;

    boolean isStaled(long now) {

        BackoffPolicy backoffPolicy, long expiryTimeNanos) {

          .add("request", routeLookupRequestKey)
  private CachingRlsLbClient(Builder builder) {
    synchronized (lock) {
    private final String lookupService;
  /**
 */
      return this;
    abstract void cleanup();

import io.grpc.rls.RlsProtoData.RouteLookupRequestKey;
          refCountedChildPolicyWrapperFactory.release(fallbackChildPolicyWrapper);
    void cleanup() {
        }
        return null;
          refCountedChildPolicyWrapperFactory
    scheduledExecutorService = helper.getScheduledExecutorService();
        RouteLookupRequest.create(routeLookupRequestKey.keyMap(), routeLookupReason));
 * Licensed under the Apache License, Version 2.0 (the "License");
        Arrays.asList("grpc.target", "grpc.lb.rls.server_target", "grpc.lb.rls.data_plane_target",
      this.helper = checkNotNull(helper, "helper");
    Builder setTicker(Ticker ticker) {
          helper.getMetricRecorder().addLongCounter(TARGET_PICKS_COUNTER, 1,

    @Nullable
      }
        lbPolicyConfig.getRouteLookupChannelServiceConfig();
  }
      return expireTime - now <= 0;
 * A CachingRlsLbClient is a core implementation of RLS loadbalancer supports dynamic request
      @Nullable BackoffPolicy backoffPolicy) {
import io.grpc.rls.LruCache.EvictionListener;
      for (String target : response.targets()) {
    }


    logger.log(ChannelLogLevel.DEBUG,

    }
      pendingCallCache.clear();
 *
              public void onCompleted() {
                    metricsInstanceUuid), Collections.emptyList());
      super.updateBalancingState(newState, newPicker);
        "EXPERIMENTAL. Number of LB picks sent to the default target", "{pick}",
    private final BackoffCacheEntry backoffCacheEntry;
    throttler = checkNotNull(builder.throttler, "throttler");
    }
 * Copyright 2020 The gRPC Authors
      return MoreObjects.toStringHelper(this)
        String.format("Unable to retrieve RLS targets from RLS server %s.  "
      return this;
  void requestConnection() {
        for (ChildPolicyWrapper policyWrapper : childPolicyWrappers) {
    logger.log(ChannelLogLevel.DEBUG, "CachingRlsLbClient closed");
    synchronized (lock) {
            convertRlsServerStatus(response.getStatus(),
      super(maxEstimatedSizeBytes, evictionListener, ticker);
        if (picker == null) {
        "[RLS Entry {0}] Transition to data cache: routeLookupResponse={1}",
          checkNotNull(resolvedAddressFactory, "resolvedAddressFactory");
        return pickResult;
      }
                logger.log(ChannelLogLevel.DEBUG,
    private EvictionListener<RouteLookupRequestKey, CacheEntry> evictionListener;

  }
      throw new RuntimeException("Target not found:" + target);
  private final ScheduledExecutorService scheduledExecutorService;
  }
   * @param serverName Used for error description
            + "target is also returned by the RLS server, RPCs sent to that target from the cache "
          "Expected only 1 cache entry value provided");

    String getHeaderData() {
    // entry from the map
    CacheEntry(RouteLookupRequestKey routeLookupRequestKey) {
      Status status, @Nullable BackoffPolicy backoffPolicy) {
   * @param status status as provided by server
        ConnectivityState.IDLE, rlsServerConnectivityStateChangeHandler);


import java.net.URI;
    @Override
          && !(dataCacheEntry != null && pendingCacheEntry != null && backoffCacheEntry != null),
      return nowNanos > expiryTimeNanos;
        "grpc.lb.rls.default_target_picks",
  private final Ticker ticker;
        .registerBatchCallback(new BatchCallback() {
        Arrays.asList("grpc.target", "grpc.lb.rls.server_target",
    synchronized (lock) {
      super(routeLookupRequestKey);
      }
        }
     */

import io.grpc.MetricRecorder.Registration;
    public String toString() {
      value.cleanup();
    void cleanup() {
      return client;
      state = newState;
     * OV: old value
            routeLookupRequest,
    }
      this.pendingCacheEntry = pendingCacheEntry;
      return response.getHeaderData();
    rlsChannel.getState(true);
import java.util.concurrent.ScheduledExecutorService;
    Builder setResolvedAddressesFactory(
      this.status = checkNotNull(status, "status");
   * Returns async response of the {@code request}. The returned value can be in 3 different states;
    String getHeaderData() {
        Arrays.asList("grpc.target", "grpc.lb.rls.server_target", "grpc.lb.rls.instance_uuid"),
      refCountedChildPolicyWrapperFactory.init();
      } else if (pickResult.isDrop()) {

    }
    }
    Status getStatus() {
          return;
    ChildPolicyWrapper getChildPolicyWrapper() {
        Arrays.asList("grpc.target", "grpc.lb.rls.server_target", "grpc.lb.rls.instance_uuid"),
    maxAgeNanos = rlsConfig.maxAgeInNanos();
  void close() {
        "EXPERIMENTAL. Number of LB picks sent to each RLS target. Note that if the default "
      this.routeLookupRequestKey = checkNotNull(routeLookupRequestKey, "request");
  }
    }
    }
    }
      this.routeLookupRequestKey = checkNotNull(routeLookupRequestKey, "request");

    } catch (URISyntaxException ignore) {
      logger.log(
      if (!hasData()) {
    }
      CacheEntry newEntry = cache(key, value);

    };

    DEFAULT_TARGET_PICKS_COUNTER = metricInstrumentRegistry.registerLongCounter(
              .createOrGet(response.targets());
        @Nullable EvictionListener<RouteLookupRequestKey, CacheEntry> delegate) {
        delegate.onEviction(key, value, cause);
      // handled by the following null check
      RouteLookupRequestKey routeLookupRequestKey, @Nullable BackoffPolicy backoffPolicy,
  private final Object lock = new Object();
        new RlsAsyncLruCache(
      } else if (response.hasError()) {
  }
import io.grpc.LoadBalancer.SubchannelPicker;
    private final List<ChildPolicyWrapper> childPolicyWrappers;
      // TODO(creamsoup) maybe cancel all pending requests
    @Override
                response.setException(t);
      }
      return CachedRouteLookupResponse.backoffEntry((BackoffCacheEntry) cacheEntry);
              public void onError(Throwable t) {
import io.grpc.stub.StreamObserver;
        asyncRlsCall(routeLookupRequestKey, /* backoffPolicy= */ null,
    }

        }
  private static final Converter<RouteLookupResponse, io.grpc.lookup.v1.RouteLookupResponse>
    long delayNanos = backoffPolicy.nextBackoffNanos();

  }
    protected boolean shouldInvalidateEldestEntry(
  /**
        Collections.emptyList(), false);
    }
        } else if (wasInTransientFailure && currentState == ConnectivityState.READY) {
      }
   */
      }
    }
        false);
            for (CacheEntry value : linkedHashLruCache.values()) {
    rlsChannel.notifyWhenStateChanged(
    }
      if (!hasError()) {
  private void periodicClean() {
    }
    if (defaultTarget != null && !defaultTarget.isEmpty()) {
        }
        helper.getMetricRecorder().addLongCounter(FAILED_PICKS_COUNTER, 1,
   * @return Transformed status
                throttler.registerBackendResponse(true);
    RlsPicker(RlsRequestFactory requestFactory, String lookupService) {
    Builder setLbPolicyConfig(LbPolicyConfiguration lbPolicyConfig) {
              }
        "EXPERIMENTAL. Number of LB picks failed due to either a failed RLS request or the "
      serverHost = helper.getAuthority();

    ChildPolicyWrapper getChildPolicyWrapper(String target) {

    helper = new RlsLbHelper(checkNotNull(builder.helper, "helper"));
    @Override
            lbPolicyConfig.getLoadBalancingPolicy(), childLbResolvedAddressFactory,
    public void updateBalancingState(ConnectivityState newState, SubchannelPicker newPicker) {
      this.expiryTimeNanos = expiryTimeNanos;
      childPolicyWrappers =
    boolean isExpired(long nowNanos) {
          .toString();

      }
    // RLS server using the same authority as the backends, even though the RLS server’s addresses
    CACHE_ENTRIES_GAUGE = metricInstrumentRegistry.registerLongGauge("grpc.lb.rls.cache_entries",
    private final BackoffPolicy backoffPolicy;
        @Nullable BackoffPolicy backoffPolicy) {

      serverHost = new URI(null, helper.getAuthority(), null, null, null).getHost();
      this.evictionListener = evictionListener;
      } else {
          .add("expireTime", expireTime)
      }
        () -> refreshBackoffEntry(entry), delayNanos, TimeUnit.NANOSECONDS);
    }
  static final Metadata.Key<String> RLS_DATA_KEY =
    RlsLbHelper(Helper helper) {
    backoffProvider = builder.backoffProvider;
    rlsPicker = new RlsPicker(requestFactory, rlsConfig.lookupService());
        ChildPolicyWrapper childPolicyWrapper = response.getChildPolicyWrapper();
        false);
    @Nullable
            "grpc.lb.rls.data_plane_target", "grpc.lb.pick_result"), Collections.emptyList(),

            Arrays.asList(helper.getChannelTarget(), lookupService,
    private Helper helper;
      if (!eldestValue.isOldEnoughToBeEvicted(now)) {

    }
    } else {
   * Convert the status to UNAVAILABLE and enhance the error message.
        Collections.emptyList(), false);
  }
    synchronized (lock) {
      final CachedRouteLookupResponse response = CachingRlsLbClient.this.get(lookupRequestKey);
    @Override
      RESPONSE_CONVERTER = new RouteLookupResponseConverter().reverse();
  private final long callTimeoutNanos;
    boolean hasData() {
   */

  private static final class HappyThrottler implements Throttler {
      return this;
        if (pendingEntry != null) {
      super(routeLookupRequestKey);


  private final RefCountedChildPolicyWrapperFactory refCountedChildPolicyWrapperFactory;
import javax.annotation.Nullable;
        }
import com.google.common.base.MoreObjects;

import io.grpc.util.ForwardingLoadBalancerHelper;
      return pickResult;
import io.grpc.internal.ExponentialBackoffPolicy;
import io.grpc.MetricInstrumentRegistry;
                Arrays.asList(helper.getChannelTarget(), rlsConfig.lookupService(),
import io.grpc.lookup.v1.RouteLookupServiceGrpc;
      // force cleanup if new entry pushed cache over max size (in bytes)
    Builder setHelper(Helper helper) {
    PendingCacheEntry entry = new PendingCacheEntry(routeLookupRequestKey, pendingCall,
    RlsRequestFactory requestFactory = new RlsRequestFactory(
      this.pendingCall = checkNotNull(pendingCall, "pendingCall");
    @Override
      synchronized (lock) {
  private final ChildPolicyWrapper fallbackChildPolicyWrapper;

import io.grpc.ChannelLogger;
      }
    }
      // performs cleanup after delegation
import io.grpc.rls.LruCache.EvictionType;
      if (!hasData()) {
  private final Registration gaugeRegistration;
      return target.length() * BYTES_PER_CHAR + STRING_OVERHEAD_BYTES;
      return this;
    public CacheEntry cacheAndClean(RouteLookupRequestKey key, CacheEntry value) {
    // Add the entry to the map before adding the Listener, because the listener removes the
/**
  private final ChannelLogger logger;
      return this;
        RouteLookupRequestKey routeLookupRequestKey,
    }

      RouteLookupRequest.Reason routeLookupReason) {

  private final LbPolicyConfiguration lbPolicyConfig;
import io.grpc.ManagedChannel;
        Arrays.asList("grpc.target", "grpc.lb.rls.server_target"),
  void init() {
    }
      RouteLookupRequestKey routeLookupRequestKey,
  /**
                logger.log(ChannelLogLevel.DEBUG,

    public String toString() {
    public void onEviction(RouteLookupRequestKey key, CacheEntry value, EvictionType cause) {
          @Override
        }
              Arrays.asList(helper.getChannelTarget(), lookupService,
    @Nullable
    }
          routeLookupRequestKey);
        lbPolicyConfig.getRouteLookupConfig(), serverHost);
        if (pickResult.hasResult()) {
    // will be looked up differently than the backends; overrideAuthority(helper.getAuthority()) is
        return PickResult.withNoResult();
  private final RouteLookupServiceStub rlsStub;
      CachingRlsLbClient client = new CachingRlsLbClient(this);

    private final DataCacheEntry dataCacheEntry;
  }
import com.google.common.base.MoreObjects.ToStringHelper;
    }
      return MoreObjects.toStringHelper(this)
  private final RlsPicker rlsPicker;
    CachingRlsLbClient build() {
        ChannelLogLevel.DEBUG,
      return !scheduledFuture.isDone();
    @Override
  private static final Converter<RouteLookupRequest, io.grpc.lookup.v1.RouteLookupRequest>
  }
    private Future<?> scheduledFuture;
      RlsProtoData.RouteLookupRequestKey lookupRequestKey =
      picker = newPicker;
    }
  }
        ResolvedAddressFactory resolvedAddressFactory) {
              helper.triggerPendingRpcProcessing();
  private static final LongCounterMetricInstrument DEFAULT_TARGET_PICKS_COUNTER;
        }
      boolean clientClosed = pendingCallCache.remove(entry.routeLookupRequestKey) == null;
          return childPolicyWrapper;

      return status;
    }
      } catch (Exception e) {
     */
  private final Future<?> periodicCleaner;
          routeLookupChannelServiceConfig);
  private static final LongCounterMetricInstrument TARGET_PICKS_COUNTER;
      this.requestFactory = checkNotNull(requestFactory, "requestFactory");
      @Override
      return targetSize + calcStringSize(response.getHeaderData()) + OBJ_OVERHEAD_B // response size
      return value.getSizeBytes();
      this.resolvedAddressFactory =
  Status acceptResolvedAddressFactory(ResolvedAddressFactory childLbResolvedAddressFactory) {
    @Override
      for (ChildPolicyWrapper childPolicyWrapper : childPolicyWrappers) {
  @GuardedBy("lock")
    gaugeRegistration = helper.getMetricRecorder()
    }
import io.grpc.rls.RlsProtoData.RouteLookupRequest;

    @Nullable
      this.response = checkNotNull(response, "response");
     *                                V put new cache (entry2)
    private ResolvedAddressFactory resolvedAddressFactory;
      logger.log(ChannelLogLevel.DEBUG, "[RLS Entry {0}] Throttled RouteLookup",
          .add("childPolicyWrappers", childPolicyWrappers)
        return CachedRouteLookupResponse.dataEntry((DataCacheEntry) cacheEntry);
    @Override
            RouteLookupRequest.Reason.REASON_MISS);
    boolean isExpired(long now) {

    @VisibleForTesting
      this.helper = checkNotNull(helper, "helper");

      if (pickResult.hasResult()) {
      return OBJ_OVERHEAD_B * 3 + Long.SIZE + 8; // 3 java objects, 1 long and a boolean
        return null;
      rlsChannelBuilder.disableServiceConfigLookUp();
  }
    private final RouteLookupRequestKey routeLookupRequestKey;
          backoffPolicy));
        createDataEntry(entry.routeLookupRequestKey, Futures.getDone(entry.pendingCall));
        return asyncRlsCall(routeLookupRequestKey, cacheEntry instanceof BackoffCacheEntry
  public static final long MIN_EVICTION_TIME_DELTA_NANOS = TimeUnit.SECONDS.toNanos(5);
    // GuardedBy CachingRlsLbClient.lock
    protected boolean isOldEnoughToBeEvicted(long now) {
        toStringHelper.add("dataCacheEntry", dataCacheEntry);
        // reattempt picks when the child LB is done connecting
          .add("target", lbPolicyConfig.getRouteLookupConfig().lookupService())
import com.google.common.util.concurrent.Futures;
        routeLookupRequestKey, status, delayNanos);
  /**
  /**
  }
      return minEvictionTime - now <= 0;

  private final Map<RouteLookupRequestKey, PendingCacheEntry> pendingCallCache = new HashMap<>();
      PickResult pickResult = picker.pickSubchannel(args);
            ticker,
  }
    }
      }
      Metadata.Key.of("X-Google-RLS-Data", Metadata.ASCII_STRING_MARSHALLER);
import java.util.Collections;
        BackoffCacheEntry backoffCacheEntry) {
      return new CachedRouteLookupResponse(dataEntry, null, null);
    private PickResult useFallback(PickSubchannelArgs args) {
        // Future was previously cancelled
  /** A pending cache entry when the async RouteLookup RPC is still on the fly. */
    logger.log(
    rlsChannel = rlsChannelBuilder.build();
    linkedHashLruCache =
      if (dataCacheEntry != null) {
      if (delegate != null) {
    }
    @Nullable
                throttler.registerBackendResponse(false);
          () -> super.updateBalancingState(state, picker));
import static com.google.common.base.Preconditions.checkNotNull;
    return entry;
          + Long.SIZE * 2 + OBJ_OVERHEAD_B; // Other fields
        }
  private static final class RlsAsyncLruCache
      return this;
        // Cache updated. DataCacheEntry constructor indirectly calls updateBalancingState() to
    }

import io.grpc.Status;
import java.util.Map;
  }
      // eldest entry should be evicted if size limit exceeded
    rlsChannelBuilder.overrideAuthority(helper.getAuthority());
    }
    private final RlsRequestFactory requestFactory;
    }
    CACHE_SIZE_GAUGE = metricInstrumentRegistry.registerLongGauge("grpc.lb.rls.cache_size",
      boolean hasFallback = defaultTarget != null && !defaultTarget.isEmpty();
          .toString();
    private LbPolicyConfiguration lbPolicyConfig;
  private final Throttler throttler;
  // All cache status changes (pending, backoff, success) must be under this lock
  private static final LongCounterMetricInstrument FAILED_PICKS_COUNTER;
  /** Minimum bytes for a Java Object. */
    ChildPolicyWrapper getChildPolicyWrapper(String target) {
            + "RLS channel being throttled", "{pick}",
  }
          .add("response", response)
    rlsStub = RouteLookupServiceGrpc.newStub(rlsChannel);
      SubchannelPicker picker = fallbackChildPolicyWrapper.getPicker();

 * limitations under the License.
    private String determineMetricsPickResult(PickResult pickResult) {
    int calcStringSize(String target) {
        scheduledExecutorService.scheduleAtFixedRate(this::periodicClean, 1, 1, TimeUnit.MINUTES);

import io.grpc.rls.RlsProtoConverters.RouteLookupResponseConverter;
            childLbHelperProvider);
    pendingCall.addListener(() -> pendingRpcComplete(entry), MoreExecutors.directExecutor());
    synchronized (lock) {
                    "[RLS Entry {0}] RouteLookup succeeded: {1}", routeLookupRequestKey, value);
      return childPolicyWrappers.get(0);
  /** A Builder for {@link CachingRlsLbClient}. */
      String methodName = args.getMethodDescriptor().getBareMethodName();
    void close() {
        helper.triggerPendingRpcProcessing();

        if (fallbackChildPolicyWrapper != null) {
      return backoffCacheEntry.getStatus();
      if (cacheEntry instanceof DataCacheEntry) {
            if (anyBackoffsCanceled) {
  @GuardedBy("lock")
      helper.triggerPendingRpcProcessing();
          }
      }

import javax.annotation.concurrent.ThreadSafe;

      implements EvictionListener<RouteLookupRequestKey, CacheEntry> {
    @Override
    }

    if (throttler.shouldThrottle()) {
    protected int estimateSizeOf(RouteLookupRequestKey key, CacheEntry value) {
      public void run() {
@ThreadSafe
    ChildPolicyWrapper getChildPolicyWrapper() {


        return;
        Metadata headers = args.getHeaders();
    if (routeLookupChannelServiceConfig != null) {
    DataCacheEntry entry = new DataCacheEntry(routeLookupRequestKey, routeLookupResponse);
    logger = helper.getChannelLogger();
     * entry1: Pending | hasValue | staled  |
    ChildLoadBalancerHelperProvider childLbHelperProvider =
        = MetricInstrumentRegistry.getDefaultRegistry();
import io.grpc.lookup.v1.RouteLookupServiceGrpc.RouteLookupServiceStub;
import static com.google.common.base.Preconditions.checkState;
    @Override
        // Happy path
          childLbResolvedAddressFactory);
    ticker = checkNotNull(builder.ticker, "ticker");
    }
    public String toString() {
    static CachedRouteLookupResponse dataEntry(DataCacheEntry dataEntry) {
    synchronized (lock) {
    Builder setBackoffProvider(BackoffPolicy.Provider provider) {
            Collections.emptyList());
        toStringHelper.add("pendingCacheEntry", pendingCacheEntry);
    private final PendingCacheEntry pendingCacheEntry;
 * Unless required by applicable law or agreed to in writing, software
    }
 * you may not use this file except in compliance with the License.
  private CachedRouteLookupResponse asyncRlsCall(
  private final long staleAgeNanos;

      }
    FAILED_PICKS_COUNTER = metricInstrumentRegistry.registerLongCounter("grpc.lb.rls.failed_picks",

      periodicCleaner.cancel(false);
      if (clientClosed) {
          requestFactory.create(serviceName, methodName, args.getHeaders());
import com.google.errorprone.annotations.CheckReturnValue;


    private final long minEvictionTime;
     *


  }
      }
            recorder.recordLongGauge(CACHE_SIZE_GAUGE, estimatedSizeBytes,
  }
      this.delegate = delegate;
        targetSize += calcStringSize(target);
 * routing by fetching the decision from route lookup server. Every single request is routed by
      // no-op
    // this cache update because the lock is held

  final class DataCacheEntry extends CacheEntry {


  /** Populates async cache entry for new request. */
  private static final LongGaugeMetricInstrument CACHE_ENTRIES_GAUGE;

      return dataCacheEntry.getChildPolicyWrapper(target);
      linkedHashLruCache.cleanupExpiredEntries();
        return "drop";
      scheduledFuture.cancel(false);
      if (backoffCacheEntry != null) {
    public String toString() {
      }
    boolean hasError() {
  }
        new ChildLoadBalancerHelperProvider(helper, new SubchannelStateManagerImpl(), rlsPicker);
import io.grpc.ChannelLogger.ChannelLogLevel;
      return backoffCacheEntry != null;
  private void refreshBackoffEntry(BackoffCacheEntry entry) {
          return CachedRouteLookupResponse.pendingResponse(pendingEntry);
        .routeLookup(

    pendingCallCache.put(routeLookupRequestKey, entry);

      this.helper = helper;
import java.util.concurrent.Future;
      }

    }
    return entry;
import io.grpc.rls.ChildLoadBalancerHelper.ChildLoadBalancerHelperProvider;
        toStringHelper.add("backoffCacheEntry", backoffCacheEntry);

    @Override
            recorder.recordLongGauge(CACHE_ENTRIES_GAUGE, estimatedSize,
                  anyBackoffsCanceled = true;
        PendingCacheEntry pendingCacheEntry,
        return;
        // cache hit, initiate async-refresh if entry is staled

      }
  private DataCacheEntry createDataEntry(

      backoffPolicy = backoffProvider.get();
        "[RLS Entry {0}] Transition to back off: status={1}, delayNanos={2}",
    }
        SubchannelPicker picker =
                Arrays.asList(helper.getChannelTarget(), rlsConfig.lookupService(),
        return false;
        logger.log(ChannelLogLevel.DEBUG,
  static {
   * status when the backoff time is expired.
import com.google.common.annotations.VisibleForTesting;
        "[RLS Entry {0}] Starting RouteLookup: {1}", routeLookupRequestKey, routeLookupRequest);

    return new Builder();
      this.throttler = checkNotNull(throttler, "throttler");
    boolean isInBackoffPeriod() {
    }
    RouteLookupConfig rlsConfig = lbPolicyConfig.getRouteLookupConfig();
      expireTime = now + maxAgeNanos;
 *     http://www.apache.org/licenses/LICENSE-2.0
      if (fitToLimit()) {
      }
      // all childPolicyWrapper will be returned via AutoCleaningEvictionListener

      RouteLookupRequestKey routeLookupRequestKey, RouteLookupResponse routeLookupResponse) {
  /** Implementation of {@link LinkedHashLruCache} for RLS. */
          refCountedChildPolicyWrapperFactory.release(policyWrapper);
    TARGET_PICKS_COUNTER = metricInstrumentRegistry.registerLongCounter("grpc.lb.rls.target_picks",

                fallbackChildPolicyWrapper.getTarget(), determineMetricsPickResult(pickResult)),

              @Override
    }
    }
import com.google.common.util.concurrent.ListenableFuture;
      return newEntry;
      String serviceName = args.getMethodDescriptor().getServiceName();

      return refCountedChildPolicyWrapperFactory.acceptResolvedAddressFactory(
          || (cacheEntry instanceof BackoffCacheEntry
            RouteLookupRequest.Reason.REASON_STALE);
          .add("routeLookupRequestKey", routeLookupRequestKey)
     * Sets a factory to create {@link ResolvedAddresses} for child load balancer.
        checkNotNull(builder.resolvedAddressFactory, "resolvedAddressFactory");
    /**
import io.grpc.internal.BackoffPolicy;
    // TODO(creamsoup) wait until lb is ready
