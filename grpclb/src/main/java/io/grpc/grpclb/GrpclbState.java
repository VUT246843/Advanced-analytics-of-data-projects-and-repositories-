        }
    } else {
  private SubchannelPicker pickFirstLbPicker = new FixedResultPicker(PickResult.withNoResult());
      this.dropList = checkNotNull(dropList, "dropList");
      return result.getStatus().toString();
      }
      lbRequestWriter = stub.withWaitForReady().balanceLoad(this);
  // A backend entry from the robin-robin list becomes a null here.
        currentPickFirstLoadRecorder = loadRecorder;
      // mode. If there is no successful backend connection, it enters fallback mode immediately.
            ResolvedAddresses.newBuilder()
      if (typeCase == LoadBalanceResponseTypeCase.FALLBACK_RESPONSE) {
        logger.log(ChannelLogLevel.DEBUG, "[grpclb-<{0}>] Got an LB response", serviceName);

      subchannel.requestConnection();
      pickFirstLbPicker = newPicker;
    @Override
      lbStream.close(Status.CANCELLED.withDescription("balancer shutdown").asException());
      if (loadReportIntervalMillis > 0) {
  private void startLbRpc() {

import static io.grpc.ConnectivityState.TRANSIENT_FAILURE;

      }
          }
   */
        startLbRpc();
      return null;
      return Objects.hashCode(childPicker, tracerFactory);
        requestConnectionPending = false;
    private final Subchannel subchannel;
      cleanUp();
          newDropList.add(null);
      this.stub = checkNotNull(stub, "stub");
  private final BackoffPolicy.Provider backoffPolicyProvider;
            pickFirstLb = null;
        // Pass addresses to child LB.
    /**
              handleSubchannelState(subchannel, newState);
    logger.log(
      Status.UNAVAILABLE.withDescription("No balancer address found");
    LbStream(LoadBalancerGrpc.LoadBalancerStub stub) {
          if (stateInfo.getState() == READY) {
  /**
  private LoadBalancer pickFirstLb;
            NO_FALLBACK_BACKENDS_STATUS
    }
final class GrpclbState {
import java.util.Map;
    @Override
        useFallbackBackends();
  private final SynchronizationContext syncContext;
    // Balancer RPC should have either been broken or timed out.
    final PickResult result;
      this.childPicker = checkNotNull(childPicker, "childPicker");
      // might be different from other languages (e.g., existing balancer connection is not
        maybeUseFallbackBackends();
    this.config = checkNotNull(config, "config");
      return Objects.equal(result, that.result) && Objects.equal(token, that.token);

            ChannelLogLevel.DEBUG, "[grpclb-<{0}>] Got an LB response: {1}", serviceName, response);
        : !backendList.isEmpty();
   * Handle new addresses of the balancer and backends from the resolver, and create connection if
        LoadBalancerRegistry.getDefaultRegistry().getProvider("pick_first"),
import java.net.UnknownHostException;
    }
    }
        logger.log(
  // True if the current balancer has returned a serverlist.  Will be reset to false when lost
    // If all RR servers are unhealthy, it's possible that at least one connection is CONNECTING at
          List<EquivalentAddressGroup> eagAsList = Collections.singletonList(eag);

    if (usingFallbackBackends) {
      propagateError(error);

      this.reason = reason;
          EquivalentAddressGroup origEag = bag.getAddresses();
        newBackendServers);
    if (state.equals(currentState)
      }
      result = PickResult.withError(status);
    if (balancerWorking || usingFallbackBackends) {
import static com.google.common.base.Preconditions.checkState;
      }
      // TODO(zhangkun83): handle delegate from initialResponse
        for (BackendAddressGroup backendAddr : newBackendAddrList) {
  @VisibleForTesting
  private final ScheduledExecutorService timerService;
import com.google.common.base.Objects;
        close(e);
  private ManagedChannel lbCommChannel;
  }
    }
 * You may obtain a copy of the License at
        logger.log(
 * The states of a GRPCLB working session of {@link GrpclbLoadBalancer}.  Created when

    shutdownLbComm();
        pickList = Collections.singletonList(BUFFER_ENTRY);
 *
      // Wrap the pick result to attach tokens via the tracer factory.
import com.google.protobuf.util.Durations;
      public PickResult picked(PickSubchannelArgs args) {
          && Objects.equal(syncContext, that.syncContext);
    ChildLbPickerEntry(SubchannelPicker childPicker, TokenAttachingTracerFactory tracerFactory) {
    private void handleResponse(LoadBalanceResponse response) {
          overrideAuthorityEags);
  }
import io.grpc.LoadBalancer.PickResult;
    if (lbRpcRetryTimer != null) {

            ChannelLogLevel.WARNING,
/**
            continue;
    public void run() {
    }
  @VisibleForTesting
    logger.log(
        // We close the subchannels through subchannelPool instead of helper just for convenience of
    @Override
      }

  // Child LoadBalancer and state for PICK_FIRST mode delegation.

          } else {
      List<DropEntry> newDropList = new ArrayList<>();
import io.grpc.LoadBalancer.Helper;
      // Avoid creating a new RPC just because the addresses were updated, as it can cause a
 *
      if (!usingFallbackBackends) {
          PickResult.withSubchannel(subchannel, checkNotNull(tracerFactory, "tracerFactory"));

    cancelFallbackTimer();
        ConnectivityStateInfo stateInfo = subchannel.getAttributes().get(STATE_INFO).get();
      Status.UNAVAILABLE.withDescription("Timeout waiting for remote balancer");
        serviceName,
  private final Helper helper;
        List<EquivalentAddressGroup> eagList = new ArrayList<>();
      return Objects.hashCode(subchannel, syncContext);

    }
  private void maybeUseFallbackBackends() {
          ConnectivityStateInfo stateInfo = attrs.get(STATE_INFO).get();
        // Reset the backoff sequence if balancer has sent the initial response, or backoff sequence
            .toString();
  class FallbackModeTask implements Runnable {
  }
          }
import io.grpc.Context;
import io.grpc.LoadBalancerRegistry;
      lbRequestWriter.onError(error);
        if (stateInfo.getState() == READY) {
          } else {
      List<BackendAddressGroup> newBackendAddrList = new ArrayList<>();
  private final long fallbackTimeoutMs;
        loadReportTimer = syncContext.schedule(
    final PickResult result;
      helper.refreshNameResolution();
  // A drop entry from the round-robin list becomes a DropEntry here.

    for (RoundRobinEntry entry : currentPicker.pickList) {
        for (BackendEntry entry : backendList) {
      fallbackTimer.cancel();
   * Helper for the child pick_first LB in PICK_FIRST mode. Intercepts updateBalancingState()
      maybeUpdatePicker();
        if (typeCase != LoadBalanceResponseTypeCase.INITIAL_RESPONSE) {

    @Override
      }
  }

    } else {
   */
        lbRpcRetryTimer =
      }
    };
    void close(Exception error) {
     * For PICK_FIRST: creates a BackendEntry that includes all addresses.

      // Populate the new fallback backends to round-robin list.
    }
          newBackendList.add(entry);
          @Override
      // Stats data only valid for current LbStream.  We do not carry over data from previous
            new ChildLbPickerEntry(pickFirstLbPicker, tracerFactory));
    this.backoffPolicyProvider = checkNotNull(backoffPolicyProvider, "backoffPolicyProvider");

      this.syncContext = checkNotNull(syncContext, "syncContext");
    private final AtomicBoolean connectionRequested = new AtomicBoolean(false);
   */
        return false;
      // This is printed in logs.  Only include useful information.
            hasPending = true;
        ? pickFirstLb != null

      if (newState == TRANSIENT_FAILURE || newState == IDLE) {
        }
      // This is printed in logs.  Only give out useful information.
    private FallbackModeTask(Status reason) {
  }
            public void onSubchannelState(
    }
  private final TimeProvider time;
    }
        }
  }
      loadRecorder.recordDroppedRequest(token);
  @VisibleForTesting
    }
   * Entry that wraps a child LB's picker for PICK_FIRST mode delegation.

      startLbRpc();
      return Objects.equal(childPicker, that.childPicker)
    }
    SubchannelPicker getChildPicker() {
    this.syncContext = checkNotNull(helper.getSynchronizationContext(), "syncContext");
  @Nullable
    }
      // stampeding herd. The current RPC may be on a connection to an address not present in
    dropList = Collections.unmodifiableList(newDropList);
    private final String token;

          if (bag.getToken() != null) {
            handleStreamClosed(
                    .withDescription("Invalid backend address: " + server)
          }
          pickFirstLb = null;
  static final Status BALANCER_REQUESTED_FALLBACK_STATUS =
                .build());

            "[grpclb-<{0}>] Got an LB initial response: {1}", serviceName, response);
  private ConnectivityState currentState = ConnectivityState.CONNECTING;
            .add("pickList", pickList)
    }
  /**
      } else if (typeCase != LoadBalanceResponseTypeCase.SERVER_LIST) {
        return;
      // Trigger name resolution refresh on TRANSIENT_FAILURE or IDLE, similar to ROUND_ROBIN.
    }
    }
            pickList.add(new ErrorEntry(error));
import io.grpc.SynchronizationContext;
  private class LbStream implements StreamObserver<LoadBalanceResponse> {
      long delayNanos = 0;
      List<DropEntry> newDropList, List<BackendAddressGroup> newBackendAddrList,
        }
    helper.updateBalancingState(state, picker);
    @VisibleForTesting
        RoundRobinEntry pick = pickList.get(pickIndex);
import io.grpc.Attributes;
      }
      List<EquivalentAddressGroup> newLbAddressGroups,


    public PickResult picked(PickSubchannelArgs args) {

      case PICK_FIRST:
    try {
    }
    /**

          return;
      if (lbStream == null) {
      startLbComm(newLbAddressGroups);
  private ConnectivityState pickFirstLbState = CONNECTING;
                .set(GrpclbConstants.TOKEN_ATTRIBUTE_KEY, bag.getToken()).build();
  private RoundRobinPicker currentPicker =
    }
      } else {
    }
      try {
  @VisibleForTesting
    List<DropEntry> newDropList = new ArrayList<>();
     * For ROUND_ROBIN/PICK_FIRST: creates a BackendEntry whose usage will not be reported.
        pickList =
      return;
          requestConnectionPending = false;
  }
    }
      return;
                timerService);
        if (stateInfo.getState() == TRANSIENT_FAILURE) {
        throw new AssertionError("Missing case for " + config.getMode());

      }
  // Has the same size as the round-robin list from the balancer.
    public PickResult picked(PickSubchannelArgs args) {
    public boolean equals(Object other) {
    @Override
      maybeUpdatePicker();
          dropIndex++;
        }
      return helper;
  private final Stopwatch stopwatch;
    private final SubchannelPicker childPicker;
      // stream.
    }
      }
    switch (config.getMode()) {

        }
    logger.log(ChannelLogLevel.INFO, "[grpclb-<{0}>] Using fallback backends", serviceName);
  private static final Attributes.Key<AtomicReference<ConnectivityStateInfo>> STATE_INFO =

          try {
    @Override
import static com.google.common.base.Preconditions.checkArgument;
        && picker.pickList.equals(currentPicker.pickList)) {

      return Objects.hashCode(loadRecorder, token);
        scheduleNextLoadReport();
    this.logger = checkNotNull(helper.getChannelLogger(), "logger");
      requestConnectionPending = false;
        && stateInfoRef.get().getState() == TRANSIENT_FAILURE
        // No subchannel (e.g., buffer, error), return as-is.
  private final Context context;
    ROUND_ROBIN,
      pickFirstLb.requestConnection();
        break;
    public int hashCode() {
        }
            serviceName,
    }
      for (Server server : serverList.getServersList()) {
            newSubchannelMap.put(eagAsList, subchannel);
        return false;
  @Nullable
      lbCommChannel = helper.createOobChannel(overrideAuthorityEags, doNotUseAuthority);
          InetSocketAddress address;
          Attributes eagAttrs = origEag.getAttributes();
 * distributed under the License is distributed on an "AS IS" BASIS,
    currentState = state;

    if (!hasBackends) {
}
      // closed in C-core), but we aren't changing it at this time.

      helper.refreshNameResolution();
        String token = server.getLoadBalanceToken();
 *     http://www.apache.org/licenses/LICENSE-2.0
    public boolean equals(Object other) {
          if (subchannel == null) {
          returnSubchannelToPool(subchannel);
  }
    if (newState.getState() == SHUTDOWN || !subchannels.containsValue(subchannel)) {
    protected Helper delegate() {
package io.grpc.grpclb;

        if (server.getDrop()) {
          break;
    this.time = checkNotNull(time, "time provider");
          Attributes attrs = subchannel.getAttributes();
          }
    try {
    public String toString() {
      this.serviceName = config.getServiceName();

            @Override
    public String toString() {
            public void run() {
      closed = true;
            new LoadReportingTask(this), loadReportIntervalMillis, TimeUnit.MILLISECONDS,
    subchannelPool.returnSubchannel(subchannel, subchannel.getAttributes().get(STATE_INFO).get());
        }
        InitialLoadBalanceResponse initialResponse = response.getInitialResponse();
                InetAddress.getByAddress(server.getIpAddress().toByteArray()), server.getPort());
    public int hashCode() {
            pickFirstLb.shutdown();
        newLbAddressGroups,
  // addresses found" should be directly handled as a name resolution error. So in cases of no
      return childPicker;
    @Override public void onNext(final LoadBalanceResponse response) {
  @VisibleForTesting
        return false;
    RoundRobinPicker(List<DropEntry> dropList, List<? extends RoundRobinEntry> pickList) {
      if (closed) {
      // TODO(zhangkun83): flow control?
      if (pickFirstLb != null && pickFirstLbState == READY) {
      return PickResult.withSubchannel(
    final GrpclbClientLoadRecorder loadRecorder;
     */

        if (pickIndex == pickList.size()) {
      LoadBalanceResponseTypeCase typeCase = response.getLoadBalanceResponseTypeCase();
    }
      lbCommChannel = null;

    if (lbStream == null) {
  private final String serviceName;
        ChannelLogLevel.DEBUG,
      return result;
                .setAddresses(eagList)
      // Otherwise, fallback does not happen until backend connections are lost. This behavior
import io.grpc.LoadBalancer.SubchannelPicker;
    @Override
          public void run() {

        cancelFallbackTimer();
  interface RoundRobinEntry {

        return;
    private int dropIndex;
        }
    assert !overrideAuthorityEags.isEmpty();
import io.grpc.LoadBalancer.Subchannel;
    LoadBalanceRequest initRequest = LoadBalanceRequest.newBuilder()
        loadReportIntervalMillis =
        state = TRANSIENT_FAILURE;


      checkArgument(!error.isOk(), "unexpected OK status");
      this.token = checkNotNull(token, "token");
      PickResult childResult = childPicker.pickSubchannel(args);
        && picker.dropList.equals(currentPicker.dropList)
  class LbRpcRetryTask implements Runnable {
      syncContext.execute(new Runnable() {
    // Discard the new picker if we are sure it won't make any difference, in order to save
      // This is printed in logs.  Only give out useful information.
      this.subchannel = checkNotNull(subchannel, "subchannel");
        .build();
    public void run() {
      if (childResult.getSubchannel() == null) {
      lbCommChannel.shutdownNow();
      } else {
                .augmentDescription(fallbackReason.getDescription());
    public int hashCode() {
      fallbackReason = null;
   * to store state and trigger the grpclb picker update with drops and token attachment.
    if (config.getMode() == Mode.ROUND_ROBIN && newState.getState() == IDLE) {
    private int pickIndex;
      if (!(other instanceof DropEntry)) {
      if (!initialResponseReceived) {
            handleStreamClosed(Status.fromThrowable(error)
        // Store the load recorder for token attachment.
      if (token != null) {

      }
    // pickList must not be empty.
      PickResult.withDrop(Status.UNAVAILABLE.withDescription("Dropped as requested by balancer"));
      this.token = checkNotNull(token, "token");
      Boolean.parseBoolean(System.getProperty("io.grpc.grpclb.LogServerLists", "true"));
        // testing.
      return "(idle)[" + subchannel.getAllAddresses().toString() + "]";
            dropIndex = 0;
    boolean keepState =
          if (!newSubchannelMap.containsKey(eagList)) {

import io.grpc.util.ForwardingLoadBalancerHelper;

          DropEntry drop = dropList.get(dropIndex);

    final LoadBalancerGrpc.LoadBalancerStub stub;
        startLbRpc();

  private void shutdownLbComm() {
    return Attributes.newBuilder()
        return false;
  static final long FALLBACK_TIMEOUT_MS = TimeUnit.SECONDS.toMillis(10);
      }
  @VisibleForTesting
    public boolean equals(Object other) {
              new EquivalentAddressGroup(address, LB_PROVIDED_BACKEND_ATTRS);
                ConnectivityStateInfo.forNonError(IDLE)))
      default:
    IdleSubchannelEntry(Subchannel subchannel, SynchronizationContext syncContext) {
import io.grpc.lb.v1.LoadBalancerGrpc;
import java.net.InetSocketAddress;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

    }
      SubchannelPool subchannelPool,
      this.token = null;
          }
      }
    }

          @Override
      return;
  @VisibleForTesting
      // outdated backend, we could choose to re-create the RPC.
        throw new AssertionError("Missing case for " + config.getMode());
import static com.google.common.base.Preconditions.checkNotNull;
  void shutdown() {

      this.result =
  }

    @VisibleForTesting
              subchannel.requestConnection();

  void requestConnection() {
      this.pickList = checkNotNull(pickList, "pickList");
  static final class IdleSubchannelEntry implements RoundRobinEntry {
    }
    final Subchannel subchannel;
            return drop.picked();
    requestConnectionPending = true;
      }
import io.grpc.ConnectivityState;
          } else if (stateInfo.getState() == TRANSIENT_FAILURE) {
  @Nullable
  private final GrpclbConfig config;
  }
    }
        Status error =
        maybeUpdatePicker();
    }
      stateInfoRef.set(newState);
          pickFirstLb.requestConnection();
import io.grpc.LoadBalancerProvider;
      @Override
    public String toString() {

import io.grpc.lb.v1.ClientStats;


    private void scheduleNextLoadReport() {

import static io.grpc.ConnectivityState.CONNECTING;
    }
              subchannel = subchannelPool.takeOrCreateSubchannel(eag, createSubchannelAttrs());
      maybeUpdatePicker();
            lbRpcRetryPolicy.nextBackoffNanos() - stopwatch.elapsed(TimeUnit.NANOSECONDS);
        return;
      }
      Status.UNAVAILABLE.withDescription("Unable to fallback, no fallback addresses found");
   */
    // dropList can be empty, which means no drop.
  // Temporary workaround to reduce log spam for a grpclb server that incessantly sends updates
      return Objects.equal(subchannel, that.subchannel)
  // Scheduled only once.  Never reset.
  }
  private boolean requestConnectionPending;
                new FallbackModeTask(BALANCER_TIMEOUT_STATUS),
  GrpclbState(
        syncContext.execute(new Runnable() {
import io.grpc.lb.v1.Server;
    }
              "[grpclb-<{0}>] Received a response without initial response",
  @VisibleForTesting

    final List<DropEntry> dropList;
          }
              serviceName);
      closed = true;
    }
    }
      subchannelPool.registerListener(
      }
                timerService);
  enum Mode {
        state = TRANSIENT_FAILURE;
import java.util.Arrays;
      Context context,
import io.grpc.lb.v1.LoadBalanceResponse.LoadBalanceResponseTypeCase;
      }
      maybeUseFallbackBackends();
    useFallbackBackends();
        // the balancer, while only backends from pickList are selected for the non-drop cases.
      return "ChildLbPickerEntry(" + childPicker + ")";
  }
    private final TokenAttachingTracerFactory tracerFactory;
      return;
  }
        });
          }
    private void sendLoadReport() {

      stream.loadReportTimer = null;
  // Reason to fallback, will be used as RPC's error message if fail to fallback (e.g., no
  }
 * Copyright 2017 The gRPC Authors
      }
      // Backoff only when balancer wasn't working previously.
        && (newState.getState() == CONNECTING || newState.getState() == IDLE);

    if (lbCommChannel != null) {
    DropEntry(GrpclbClientLoadRecorder loadRecorder, String token) {
import io.grpc.lb.v1.ServerList;
    maybeUpdatePicker();
            entry = new BackendEntry(subchannel);

      Stopwatch stopwatch,
import io.grpc.lb.v1.InitialLoadBalanceResponse;
      case PICK_FIRST:
  // Tracked by b/198440401
        break;
        // Use child LB's state and picker. Wrap the picker for token attachment.
      if (delayNanos <= 0) {
        .setInitialRequest(InitialLoadBalanceRequest.newBuilder()
            state = TRANSIENT_FAILURE;
  @Nullable
                fallbackTimeoutMs,
          List<EquivalentAddressGroup> eagList = entry.getKey();
    long loadReportIntervalMillis = -1;
        });
                .withCause(fallbackReason.getCause())
      }
    } else {
  private void startLbComm(List<EquivalentAddressGroup> overrideAuthorityEags) {
      this.subchannel = checkNotNull(subchannel, "subchannel");
 * switches away from GRPCLB mode.
import com.google.common.base.MoreObjects;
    @Override
                .augmentDescription("Stream to GRPCLB LoadBalancer had an error"));
      this.subchannel = checkNotNull(subchannel, "subchannel");
      }
      return MoreObjects.toStringHelper(RoundRobinPicker.class).toString();

    }
  @VisibleForTesting
      // Start the fallback timer if it's never started and we are not already using fallback
      public String toString() {
  static final class RoundRobinPicker extends SubchannelPicker {
        // Shutdown the child pick_first LB which manages its own subchannels.
    } else {
        for (BackendAddressGroup bag : newBackendAddrList) {
          && Objects.equal(tracerFactory, that.tracerFactory);
        // Shutdown existing child LB if addresses become empty.
  /**
   * Populate backend servers to be used from the fallback backends.
      Attributes.Key.create("io.grpc.grpclb.GrpclbLoadBalancer.stateInfo");
    }
            new TokenAttachingTracerFactory(currentPickFirstLoadRecorder);
          PickResult.withSubchannel(subchannel, checkNotNull(loadRecorder, "loadRecorder"));
  GrpclbClientLoadRecorder getLoadRecorder() {
  private void maybeUpdatePicker() {
  }
  }
    private void handleStreamClosed(Status error) {
      }
  @Nullable
            }
          }
import io.grpc.stub.StreamObserver;
          state = READY;
      fallbackReason = error;
        // actual delay may be smaller than the value from the back-off policy, or even negative,
          logger.log(
        return;
      GrpclbConfig config,
  static final PickResult DROP_PICK_RESULT =

          newDropList.add(new DropEntry(loadRecorder, token));
 * GrpclbLoadBalancer switches to GRPCLB mode.  Closed and discarded when GrpclbLoadBalancer
import io.grpc.internal.BackoffPolicy;
import io.grpc.LoadBalancer.ResolvedAddresses;
  private Status fallbackReason;
      fallbackReason = reason;
      maybeUpdatePicker(
  @Nullable
import static io.grpc.ConnectivityState.SHUTDOWN;
        break;
        if (!dropList.isEmpty()) {
        }
import io.grpc.lb.v1.LoadBalanceResponse;
  }
import java.util.concurrent.ScheduledExecutorService;
    subchannels = Collections.emptyMap();
      Status.UNAVAILABLE.withDescription("LoadBalancer responded without any backends");
    if (config.getServiceName() != null) {
    public PickResult picked(PickSubchannelArgs args) {
          pickIndex = 0;
        fallbackTimer =
    updateServerList(newDropList, newBackendAddrList, null);
            syncContext.schedule(new LbRpcRetryTask(), delayNanos, TimeUnit.NANOSECONDS,
      maybeUseFallbackBackends();
    private final String token;
      Status.UNAVAILABLE.withDescription("Fallback requested by balancer");
          if (hasPending) {
    String doNotUseAuthority = overrideAuthorityEags.get(0).getAttributes()


      balancerWorking = false;
        // The back-off policy determines the interval between consecutive RPC upstarts, thus the
    List<BackendEntry> newBackendList = new ArrayList<>();
        .build();
  private List<EquivalentAddressGroup> fallbackBackendList = Collections.emptyList();
      this.token = null;
    usingFallbackBackends = true;
    backendList = Collections.unmodifiableList(newBackendList);
        .set(STATE_INFO,
    ScheduledHandle loadReportTimer;
      maybeUseFallbackBackends();
      @Override
  }
import io.grpc.Status;
      // The channel should have no RPCs at this point
  // Contains only non-drop, i.e., backends from the round-robin list from the balancer.

          });
          @Override
      TimeProvider time,
            ChannelLogLevel.INFO,
            typeCase);

      this.result =
      return Objects.hashCode(result);
      }
          });
          public void run() {
   * Make and use a picker out of the current lists and the states of subchannels if they have
    public int hashCode() {
  static final boolean SHOULD_LOG_SERVER_LISTS =
        loadReportTimer = null;
  static final class ChildLbPickerEntry implements RoundRobinEntry {

          eagList.add(new EquivalentAddressGroup(origEag.getAddresses(), eagAttrs));
    if (lbCommChannel == null) {
      if (SHOULD_LOG_SERVER_LISTS) {
        if (pickFirstLb == null) {
      case ROUND_ROBIN:

      case ROUND_ROBIN:
      lbStream.close(e);
    HashMap<List<EquivalentAddressGroup>, Subchannel> newSubchannelMap =
      maybeUseFallbackBackends();
    @Override public void onCompleted() {
    fallbackBackendList = newBackendServers;
            new AtomicReference<>(
  }
  }
      lbStream.start();
    switch (config.getMode()) {
        return false;
        "[grpclb-<{0}>] Sent initial grpclb request {1}", serviceName, initRequest);
          }
import com.google.common.annotations.VisibleForTesting;
  @VisibleForTesting
  private void useFallbackBackends() {
import java.util.concurrent.atomic.AtomicBoolean;
      return result;
      newBackendAddrList.add(new BackendAddressGroup(eag, null));
  private List<DropEntry> dropList = Collections.emptyList();
    }
  private void maybeUpdatePicker(ConnectivityState state, RoundRobinPicker picker) {
    }
        return;
      return Objects.hashCode(result, token);
      }
        lbStream = null;
        new HashMap<>();

  @Nullable

        helper.refreshNameResolution();
    @Override
   */
        break;
      case ROUND_ROBIN:
      if (usingFallbackBackends) {
    }
      // Timer should have been cancelled if entered fallback early.
            pickList.add(entry);
          newBackendAddrList.add(new BackendAddressGroup(eag, token));
    this.pickFirstLbProvider = checkNotNull(
          fallbackReason = stateInfo.getStatus();
    }
      return "[" + subchannel.getAllAddresses().toString() + "(" + token + ")]";
    PickResult picked() {
    lbStream = new LbStream(stub);
import io.grpc.Metadata;
 * you may not use this file except in compliance with the License.
    @Override

        for (Map.Entry<List<EquivalentAddressGroup>, Subchannel> entry : subchannels.entrySet()) {
    }
      }
      if (connectionRequested.compareAndSet(false, true)) {
    // state in that case so that fail-fast RPCs can fail fast.
          "[grpclb-<{0}>] Created grpclb channel: EAG={1}",
    @Override
      shutdownLbComm();
        // Attach tokens to EAG attributes for TokenAttachingTracerFactory to retrieve.

        return;

      checkState(!usingFallbackBackends, "already in fallback");

    }
        fallbackReason = NO_LB_ADDRESS_PROVIDED_STATUS;
            Collections.<RoundRobinEntry>singletonList(
          if (dropIndex == dropList.size()) {
      ChildLbPickerEntry that = (ChildLbPickerEntry) other;
    @Nullable
        TokenAttachingTracerFactory tracerFactory =
    }
      }
     */
        }
  static final Status NO_AVAILABLE_BACKENDS_STATUS =
    this.fallbackTimeoutMs = config.getFallbackTimeoutMs();
    }
      this.loadRecorder = checkNotNull(loadRecorder, "loadRecorder");
    }
      // Exit fallback as soon as a new server list is received from the balancer.


            @Override
    }
        return "BUFFER_ENTRY";
   * changed since the last picker created.
import java.util.HashMap;
      if (!(other instanceof IdleSubchannelEntry)) {
    if (!keepState) {
  static final class BackendEntry implements RoundRobinEntry {
  }
      if (closed) {
import java.util.Collections;
          childResult.getSubchannel(), tracerFactory, childResult.getAuthorityOverride());
        }
      }
  void propagateError(Status status) {
        if (requestConnectionPending) {
    }
  }
    if (newLbAddressGroups.isEmpty()) {


            returnSubchannelToPool(entry.getValue());
        if (newBackendAddrList.isEmpty()) {
        break;
  @Nullable
import java.net.InetAddress;

          new PooledSubchannelStateListener() {

      BackoffPolicy.Provider backoffPolicyProvider) {
      } else {  // still waiting for balancer
    boolean closed;
          pickFirstLb = pickFirstLbProvider.newLoadBalancer(new PickFirstLbHelper());
        ChannelLogLevel.DEBUG,
      if (loadReportTimer != null) {
        }
        scheduleNextLoadReport();
  void handleSubchannelState(Subchannel subchannel, ConnectivityStateInfo newState) {
            propagateError(
        // If we do have balancer-provided backends, use one of its error in the error message if
    @Override
      maybeUpdatePicker();
      // lbStream will be set to null in LbStream.cleanup()
    } else {
      ClientStats stats = loadRecorder.generateLoadReport();
        // Close Subchannels whose addresses have been delisted
      this.subchannel = checkNotNull(subchannel, "subchannel");
          }
      lbRpcRetryTimer.cancel();
    }
    this.stopwatch = checkNotNull(stopwatch, "stopwatch");
  /**
  static final class ErrorEntry implements RoundRobinEntry {
            state = CONNECTING;
    switch (config.getMode()) {
      maybeUpdatePicker();

import java.util.concurrent.atomic.AtomicReference;
      updateServerList(newDropList, newBackendAddrList, loadRecorder);
      return Objects.equal(result, ((ErrorEntry) other).result);
  private final SubchannelPool subchannelPool;

 *
      this.tracerFactory = checkNotNull(tracerFactory, "tracerFactory");

      }
          } catch (UnknownHostException e) {

  private void shutdownLbRpc() {

    public boolean equals(Object other) {
    }
    // Following methods must be run in helper.runSerialized()
        if (pickFirstLb != null) {
    // re-processing pending streams, and avoid unnecessary resetting of the pointer in
    }
 */
          }
      // No balancer address: close existing balancer connection and prepare to enter fallback
      Attributes.newBuilder().set(GrpclbConstants.ATTR_LB_PROVIDED_BACKEND, true).build();
  static final String NO_USE_AUTHORITY_SUFFIX = "-notIntendedToBeUsed";
        pickList = new ArrayList<>(backendList.size());
      if (!(other instanceof ErrorEntry)) {
    // RoundRobinPicker.
        lbRpcRetryPolicy = backoffPolicyProvider.get();
    @Override
      default:
      cleanUp();
    }
        break;
  private boolean usingFallbackBackends;
  private final class PickFirstLbHelper extends ForwardingLoadBalancerHelper {
          Subchannel subchannel = entry.subchannel;
    @Override
      syncContext.execute(new Runnable() {
    void start() {
/*
      return;
      case PICK_FIRST: {
    public boolean equals(Object other) {
  }

import java.util.concurrent.TimeUnit;
        return pick.picked(args);
    @Override
                TimeUnit.MILLISECONDS,
      if (SHOULD_LOG_SERVER_LISTS) {
            }
        subchannel.getAttributes().get(STATE_INFO);
    }

    }
  }
      if (!(other instanceof ChildLbPickerEntry)) {
    if (config.getMode() == Mode.PICK_FIRST && pickFirstLb != null) {
    }
      cancelFallbackTimer();
      } catch (Exception e) {
    public PickResult picked(PickSubchannelArgs args) {
    stopwatch.reset().start();
    }
          if (pickFirstLb != null) {
      return PickResult.withNoResult();
  // fallback addresses found).
    logger.log(ChannelLogLevel.DEBUG, "[grpclb-<{0}>] Error: {1}", serviceName, status);
      default:
            .setName(serviceName).build())
    @Override
          // TLS, with Netty.

          ChannelLogLevel.DEBUG,
    boolean initialResponseReceived;
  @VisibleForTesting
    this.context = checkNotNull(context, "context");
      DropEntry that = (DropEntry) other;
        fallbackReason = BALANCER_REQUESTED_FALLBACK_STATUS;
import static io.grpc.ConnectivityState.IDLE;
            .add("dropList", dropList)
    }
    }
import io.grpc.LoadBalancer.PickSubchannelArgs;
  @Nullable
            Durations.toMillis(initialResponse.getClientStatsReportInterval());
        cancelLbRpcRetryTimer();
    }
        for (Subchannel subchannel : subchannels.values()) {
              ChannelLogLevel.WARNING,
  }
      logger.log(
      // This is printed in logs.  Only include useful information.
      if (fallbackTimer == null && !usingFallbackBackends) {
  private ScheduledHandle lbRpcRetryTimer;

      }
    currentPicker = picker;
import io.grpc.lb.v1.InitialLoadBalanceRequest;
      // newLbAddressGroups, but we're considering that "okay". If we detected the RPC is to an
    public String toString() {
      if (lbStream == this) {
   * Update the given picker to the helper if it's different from the current one.
    checkNotNull(overrideAuthorityEags, "overrideAuthorityEags");
      checkArgument(!pickList.isEmpty(), "pickList is empty");
      maybeUpdatePicker(state, new RoundRobinPicker(dropList, pickList));
    }
    public String toString() {
import io.grpc.ManagedChannel;
          Subchannel subchannel = newSubchannelMap.get(eagAsList);
          if (drop != null) {
            syncContext.schedule(
  private Map<List<EquivalentAddressGroup>, Subchannel> subchannels = Collections.emptyMap();
        } else {
  @VisibleForTesting
    @Override
        // Force entering fallback requested by balancer.
    public void updateBalancingState(ConnectivityState newState, SubchannelPicker newPicker) {

import static io.grpc.ConnectivityState.READY;
    private final SynchronizationContext syncContext;
    @Override
        throw new AssertionError("Missing case for " + config.getMode());
        Status error = null;
    }
              subchannel.requestConnection();

  @VisibleForTesting
      Status error =
        // fail to fallback.
    /**
  }

 * Unless required by applicable law or agreed to in writing, software
    @Override
        // depending how much time was spent in the previous RPC.
    LoadReportingTask(LbStream stream) {
  static final Status BALANCER_TIMEOUT_STATUS =
      // Construct the new collections. Create new Subchannels when necessary.
    if (fallbackTimer != null) {

  // connection to a balancer.
      loadRecorder = new GrpclbClientLoadRecorder(time);
    // Fallback conditions met
        "[grpclb-<{0}>] Resolved addresses: lb addresses {1}, backends: {2}",
    cancelLbRpcRetryTimer();
    return lbStream.loadRecorder;
    final List<? extends RoundRobinEntry> pickList;
        pickList = Collections.<RoundRobinEntry>singletonList(


  }
          TRANSIENT_FAILURE, new RoundRobinPicker(dropList, Arrays.asList(new ErrorEntry(error))));
            }
    }
            timerService);
      this.serviceName = checkNotNull(helper.getAuthority(), "helper returns null authority");
   */
    if (config.getMode() == Mode.PICK_FIRST) {
          // Only picks with tokens are reported to LoadRecorder
      context.detach(prevContext);
    if (newState.getState() == TRANSIENT_FAILURE || newState.getState() == IDLE) {
      Metadata headers = args.getHeaders();
      cancelFallbackTimer();
    BackendEntry(Subchannel subchannel) {
        return;

  // This error status should never be propagated to RPC failures, as "no backend or balancer
        initialResponseReceived = true;
      return DROP_PICK_RESULT;
 */
        state = pickFirstLbState;
    @VisibleForTesting

  private void cancelLbRpcRetryTimer() {
     */
   * not yet connected.
        // Delegate to child pick_first LB for address management.
    this.timerService = checkNotNull(helper.getScheduledExecutorService(), "timerService");
      }
          // ALTS code can use the presence of ATTR_LB_PROVIDED_BACKEND to select ALTS instead of
        pickList = Collections.<RoundRobinEntry>singletonList(new ErrorEntry(error));
        }
            subchannel = subchannels.get(eagAsList);
    @Override
      new RoundRobinPicker(Collections.<DropEntry>emptyList(), Arrays.asList(BUFFER_ENTRY));
      this.result = PickResult.withSubchannel(subchannel);
  @VisibleForTesting
    }
        // dropped at the same proportion as the drop entries appear on the round-robin list from
        } else {
        }
          EquivalentAddressGroup eag = backendAddr.getAddresses();

  private static Attributes createSubchannelAttrs() {
  private final LoadBalancerProvider pickFirstLbProvider;
    // These fields are only accessed from helper.runSerialized()

      if (!(other instanceof BackendEntry)) {
  private void cancelFallbackTimer() {
      return "drop(" + token + ")";
          pickFirstLb.shutdown();
  static final Status NO_FALLBACK_BACKENDS_STATUS =
        // First round-robin on dropList. If a drop entry is selected, request will be dropped.  If
        logger.log(
  private static final Status NO_LB_ADDRESS_PROVIDED_STATUS =
  @VisibleForTesting
      // For PICK_FIRST, we don't have individual subchannel states to use as fallback reason.
    PickResult picked(PickSubchannelArgs args);
import io.grpc.lb.v1.LoadBalanceRequest;
    Context prevContext = context.attach();
    }
        // a non-drop entry is selected, then round-robin on pickList.  This makes sure requests are
  private ScheduledHandle fallbackTimer;
  private GrpclbClientLoadRecorder currentPickFirstLoadRecorder;
import io.grpc.LoadBalancer.FixedResultPicker;
    @Override
    BackendEntry(Subchannel subchannel, TokenAttachingTracerFactory tracerFactory) {
      pickFirstLbState = newState;
      }
        boolean hasPending = false;
    public PickResult pickSubchannel(PickSubchannelArgs args) {
  /**

      IdleSubchannelEntry that = (IdleSubchannelEntry) other;
    private void cleanUp() {
          EquivalentAddressGroup eag =
  @VisibleForTesting
import io.grpc.internal.TimeProvider;
    LoadBalancerGrpc.LoadBalancerStub stub = LoadBalancerGrpc.newStub(lbCommChannel);
          serviceName,
            if (subchannel == null) {
      // fail. So we should check if currently in fallback first.
      ServerList serverList = response.getServerList();
      }
            error = stateInfo.getStatus();
    }
    BackendEntry(Subchannel subchannel, GrpclbClientLoadRecorder loadRecorder, String token) {
        return PickResult.withNoResult();
    }
      lbRpcRetryTimer = null;
  @VisibleForTesting

import io.grpc.SynchronizationContext.ScheduledHandle;
    @Override
    StreamObserver<LoadBalanceRequest> lbRequestWriter;
      List<EquivalentAddressGroup> newBackendServers) {
      synchronized (pickList) {
     * For ROUND_ROBIN: creates a BackendEntry whose usage will be reported to load recorder.
    @Override
    shutdownLbRpc();
      balancerWorking = true;
  private LbStream lbStream;
    @Override public void onError(final Throwable error) {
      if (closed) {
  }
        loadReportTimer.cancel();
        // Two-level round-robin.
    }
    }
    }
    for (EquivalentAddressGroup eag : fallbackBackendList) {
                new ErrorEntry(NO_AVAILABLE_BACKENDS_STATUS));
        headers.put(GrpclbConstants.TOKEN_METADATA_KEY, token);

    PICK_FIRST,
    private final GrpclbClientLoadRecorder loadRecorder;

        subchannels = Collections.unmodifiableMap(newSubchannelMap);
  void handleAddresses(
import com.google.common.base.Stopwatch;
            handleResponse(response);
    }
import javax.annotation.Nullable;
    logger.log(ChannelLogLevel.INFO, "[grpclb-<{0}>] Shutdown", serviceName);
    }
            entry = new BackendEntry(subchannel, loadRecorder, backendAddr.getToken());
        ((IdleSubchannelEntry) entry).subchannel.requestConnection();
  }
  /**
  static final class DropEntry {
  }

    @Override
        config.getMode() == Mode.ROUND_ROBIN

    public int hashCode() {
    checkState(fallbackReason != null, "no reason to fallback");
    @Override
    }
import io.grpc.EquivalentAddressGroup;
        delayNanos =
    }
    ErrorEntry(Status status) {
    }
    }
          if (backendAddr.getToken() == null) {
            pickList.add(BUFFER_ENTRY);
 * Licensed under the Apache License, Version 2.0 (the "License");
            "[grpclb-<{0}>] Ignoring unexpected response type: {1}",
        return MoreObjects.toStringHelper(RoundRobinPicker.class)
      for (Subchannel subchannel : subchannels.values()) {
    }


    if (backendList.isEmpty()) {
   * Attaches TokenAttachingTracerFactory to the pick result for token propagation.
import io.grpc.LoadBalancer;
  private void updateServerList(
@NotThreadSafe
    List<BackendAddressGroup> newBackendAddrList = new ArrayList<>();
          Status.UNAVAILABLE.withCause(status.getCause()).withDescription(status.getDescription());
    checkState(lbStream == null, "previous lbStream has not been cleared yet");

          }
      }
  /**
        lbRequestWriter.onNext(LoadBalanceRequest.newBuilder().setClientStats(stats).build());
    maybeUpdatePicker(state, new RoundRobinPicker(dropList, pickList));
import io.grpc.ChannelLogger.ChannelLogLevel;
      if (closed) {
                Status.UNAVAILABLE.withDescription("Stream to GRPCLB LoadBalancer was closed"));
    logger.log(ChannelLogLevel.INFO, "[grpclb-<{0}>] Created", serviceName);
  }
                Subchannel subchannel, ConnectivityStateInfo newState) {
import java.util.List;
    ConnectivityState state;
    @Override
        subchannelPool.clear();
import javax.annotation.concurrent.NotThreadSafe;
    public void run() {
    boolean hasBackends = config.getMode() == Mode.PICK_FIRST
   * Populate backend servers to be used based on the given list of addresses.
          return;
          BackendEntry entry;
  private boolean balancerWorking;
        "pick_first balancer not available");
      BackendEntry that = (BackendEntry) other;
  private static final Attributes LB_PROVIDED_BACKEND_ATTRS =
  static class LoadReportingTask implements Runnable {
    // For PICK_FIRST mode with delegation, forward to the child LB.
            address = new InetSocketAddress(
import java.util.ArrayList;
  private final ChannelLogger logger;

    if (config.getMode() == Mode.ROUND_ROBIN) {
 * limitations under the License.
  }
        pickIndex++;
            eagAttrs = eagAttrs.toBuilder()
    @VisibleForTesting
      Helper helper,
      }
    }
      return Objects.equal(loadRecorder, that.loadRecorder) && Objects.equal(token, that.token);
      if (!initialResponseReceived) {
          public void run() {
  static final RoundRobinEntry BUFFER_ENTRY = new RoundRobinEntry() {

      usingFallbackBackends = false;
  @VisibleForTesting
  // balancer address, fallback should never fail.
      this.subchannelPool = null;

      stream.sendLoadReport();
    private final Status reason;
        if (pickList.isEmpty()) {
        return;
      newDropList.add(null);
      this.subchannelPool = checkNotNull(subchannelPool, "subchannelPool");
    List<RoundRobinEntry> pickList;
      useFallbackBackends();
    }
  private List<BackendEntry> backendList = Collections.emptyList();
    }
          }
      }
    } finally {
    } catch (Exception e) {
  @Nullable
    // For PICK_FIRST mode with delegation, check the child LB's state.
      if (initialResponseReceived || lbRpcRetryPolicy == null) {
          } else {
import io.grpc.ChannelLogger;
import io.grpc.ConnectivityStateInfo;
        });
    // every moment which causes RR to stay in CONNECTING. It's better to keep the TRANSIENT_FAILURE
      headers.discardAll(GrpclbConstants.TOKEN_METADATA_KEY);
      }
      syncContext.execute(new Runnable() {
      lbStream.lbRequestWriter.onNext(initRequest);
      @Nullable GrpclbClientLoadRecorder loadRecorder) {
    if (lbStream != null) {
        cancelFallbackTimer();
      helper.updateOobChannelAddresses(lbCommChannel, overrideAuthorityEags);
    }
 * See the License for the specific language governing permissions and
                Status.UNAVAILABLE
      // backends.
        state = CONNECTING;

                    .withCause(e));
      }
  }
        pickFirstLb.acceptResolvedAddresses(
    public String toString() {
   */

    private final LbStream stream;
        return childResult;
  private void returnSubchannelToPool(Subchannel subchannel) {
    // For PICK_FIRST mode with delegation, check if child LB exists instead of backendList.

        }
      this.stream = stream;
      if (entry instanceof IdleSubchannelEntry) {
        .get(EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE) + NO_USE_AUTHORITY_SUFFIX;
  private BackoffPolicy lbRpcRetryPolicy;


        // has never been initialized.
      // Note balancer (is working) may enforce using fallback backends, and that fallback may
    AtomicReference<ConnectivityStateInfo> stateInfoRef =
import io.grpc.grpclb.SubchannelPool.PooledSubchannelStateListener;
    this.helper = checkNotNull(helper, "helper");
      } else if (balancerWorking)  {
