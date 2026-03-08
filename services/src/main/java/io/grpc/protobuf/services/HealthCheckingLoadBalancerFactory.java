          delayNanos = backoffPolicy.nextBackoffNanos() - stopwatch.elapsed(TimeUnit.NANOSECONDS);
    void setHealthCheckedService(@Nullable String service) {
          logger.log(
          startRpc();
      // waiting for the health check to respond.
  private static final Logger logger =
        // Abandon this RPC.  We are not interested in anything from this RPC any more.
      Map<String, ?> healthCheckingConfig =
    @Override
              ChannelLogLevel.DEBUG, "Will retry health-check after {0} ns", delayNanos);
    private SubchannelStateListener stateListener;
      this.timerService = checkNotNull(timerService, "timerService");
    // Start or stop health check according to the current states.
        call.request(1);

import io.grpc.health.v1.HealthCheckResponse;
    final HelperImpl helper;
  private final class HealthCheckState implements SubchannelStateListener {
            }
    private class HcStream extends ClientCall.Listener<HealthCheckResponse> {
    void init(SubchannelStateListener listener) {
        return;
          .add("concludedState", concludedState)
        if (activeRpc == null && !isRetryTimerPending()) {
 * Unless required by applicable law or agreed to in writing, software
        running = false;

          }
          String errorDescription =  "Health-check service responded "
        return result;
        @Nullable SubchannelStateListener healthListener) {
 * distributed under the License is distributed on an "AS IS" BASIS,
      } else {
    }
      }
        stopRpc("Client stops health check");
              + status + " for '" + callServiceName + "'";
    }
    // The service name that should be used for health checking

          disabled = true;
  public HealthCheckingLoadBalancerFactory(
        LoadBalancer.Subchannel subchannel = result.getSubchannel();
  @Override
      this.syncContext = checkNotNull(syncContext, "syncContext");
        }
      void cancel(String msg) {
          startRpc();
        LoadBalancer.PickResult result = delegate.pickSubchannel(args);
        syncContext.execute(new Runnable() {
            public void run() {
        delegate().start(hcState);
        // A connection was lost.  We will reset disabled flag because health check
      }
                handleStreamClosed(status);
        }
    protected Helper delegate() {
              if (activeRpc == HcStream.this) {

      hcState.setSubchannel(delegate);
      }
      private boolean callHasResponded;
      return MoreObjects.toStringHelper(this).add("delegate", delegate()).toString();

import io.grpc.util.ForwardingLoadBalancer;
      return MoreObjects.toStringHelper(this).add("delegate", delegate()).toString();
    @Nullable
            + status + " for '" + callServiceName + "'";
        backoffPolicy = null;
        subchannelLogger.log(
import static io.grpc.LoadBalancer.HEALTH_CONSUMER_LISTENER_ARG_KEY;
        @Override
      return MoreObjects.toStringHelper(this)
 * Copyright 2018 The gRPC Authors
    LoadBalancer delegateBalancer = delegateFactory.newLoadBalancer(wrappedHelper);
      // checking RPC, either because health check is just enabled or has switched to a new service
      // a new call will be made with the new name.
    }
import io.grpc.health.v1.HealthCheckResponse.ServingStatus;
    private ConnectivityStateInfo rawState = ConnectivityStateInfo.forNonError(IDLE);

          subchannelLogger.log(

          : "Switching to new service name: " + newServiceName;
      private final LoadBalancer.SubchannelPicker delegate;
      checkState(subchannel != null, "init() not called");
      }

    private void adjustHealthCheck() {
        call.sendMessage(HealthCheckRequest.newBuilder().setService(serviceName).build());
    private Subchannel subchannel;

    public String toString() {
      }
import io.grpc.health.v1.HealthCheckRequest;
    }
 * <p>Note the original LoadBalancer must call {@code Helper.createSubchannel()} from the
        // Prerequisites for health checking not met.
    @Override
        disabled = false;
    private boolean isRetryTimerPending() {

import java.util.concurrent.TimeUnit;

              .get(LoadBalancer.ATTR_HEALTH_CHECKING_CONFIG);
    this.backoffPolicyProvider = checkNotNull(backoffPolicyProvider, "backoffPolicyProvider");
        // may be available on the new connection.
    private boolean disabled;
      checkState(activeRpc == null, "previous health-checking RPC has not been cleaned up");
    protected Subchannel delegate() {

    }
    @Override
            @Override
  }
    }
          return result.copyWithSubchannel(((SubchannelImpl) subchannel).delegate());
        call.cancel(msg, null);
      this.delegate = new HealthProducerHelper(checkNotNull(delegate, "delegate"));
  private final Supplier<Stopwatch> stopwatchSupplier;
        callServiceName = serviceName;

    }
 * limitations under the License.
import io.grpc.Metadata;
import io.grpc.LoadBalancer.CreateSubchannelArgs;
    protected LoadBalancer delegate() {
import com.google.common.base.Objects;

  private final LoadBalancer.Factory delegateFactory;
      this.rawState = rawState;
    }
      return retryTimer != null && retryTimer.isPending();


      }
      adjustHealthCheck();
      HealthCheckPicker(LoadBalancer.SubchannelPicker delegate) {
        }
      this.stateListener = healthListener;
      checkState(this.stateListener == null, "init() already called");
    @Override
          resolvedAddresses
    HelperImpl(Helper delegate) {
      LoadBalancer.Factory delegateFactory, BackoffPolicy.Provider backoffPolicyProvider,
import io.grpc.SynchronizationContext;
              }
import com.google.common.base.Stopwatch;
    }
        retryTimer = null;
 *
  }
          subchannelLogger.log(ChannelLogLevel.INFO, "{0} (no health-check)", rawState);
      this.delegate = checkNotNull(delegate, "delegate");
      @Override
            backoffPolicy = backoffPolicyProvider.get();
    }
      this.syncContext = checkNotNull(delegate.getSynchronizationContext(), "syncContext");
        // Use backoff only when server has not responded for the previous call
    private final Helper delegate;
    SubchannelImpl(Subchannel delegate, HealthCheckState hcState) {
            .add("serviceName", callServiceName)
 * Subchannel received by the states wrapped LoadBalancer will be determined by health-checking.
import io.grpc.Status;
  }
  }

import static io.grpc.ConnectivityState.READY;
          retryTimer = syncContext.schedule(
    // Only called in old pick first. Can be removed after migration.
import static io.grpc.ConnectivityState.CONNECTING;
          args.getOption(HEALTH_CONSUMER_LISTENER_ARG_KEY);
      void handleStreamClosed(Status status) {
    private void stopRpc(String msg) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        public void run() {
        HelperImpl helperImpl, SynchronizationContext syncContext,
        return MoreObjects.toStringHelper(this)
    @Nullable String healthCheckedService;
        ServingStatus status = response.getStatus();
    @Override
    }
    @Override
                handleResponse(response);
      };
      String cancelMsg =
import java.util.HashSet;
        }
      public void onMessage(final HealthCheckResponse response) {
    this.stopwatchSupplier = checkNotNull(stopwatchSupplier, "stopwatchSupplier");
        subchannelLogger.log(
      // Optimization suggested by @markroth: if we are already READY and starting the health
        this.delegate = delegate;

      delegate.handleResolvedAddresses(resolvedAddresses);
        }
 * See the License for the specific language governing permissions and
              retryTask, delayNanos, TimeUnit.NANOSECONDS, timerService);
      helper.setHealthCheckedService(serviceName);
  public LoadBalancer newLoadBalancer(Helper helper) {

import java.util.Map;
    private HcStream activeRpc;
        args = args.toBuilder().addOption(HEALTH_CONSUMER_LISTENER_ARG_KEY, hcState).build();
        call.halfClose();
      if (retryTimer != null) {
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.util.ForwardingLoadBalancerHelper;

            .add("hasResponded", callHasResponded)
      LoadBalancer.SubchannelStateListener healthConsumerListener =
          return;
import io.grpc.LoadBalancer.Subchannel;
    public Subchannel createSubchannel(CreateSubchannelArgs args) {
          .add("rawState", rawState)
        io.grpc.ConnectivityState newState, LoadBalancer.SubchannelPicker newPicker) {
import io.grpc.util.ForwardingSubchannel;
  private final BackoffPolicy.Provider backoffPolicyProvider;
      // name, we don't go to CONNECTING, otherwise there will be artificial delays on RPCs
      void start() {
      }
        String errorDescription = "Health-check stream unexpectedly closed with "
      }
                activeRpc = null;
    private BackoffPolicy backoffPolicy;
        if (!callHasResponded) {
      }
      activeRpc.start();
            ChannelLogLevel.INFO, "TRANSIENT_FAILURE: health-check stream closed with {0}", status);
 * Wraps a {@link LoadBalancer} and implements the client-side health-checking
              new Object[] {subchannel.getAllAddresses(), status});
import io.grpc.LoadBalancer;
      this.hcState = checkNotNull(hcState, "hcState");
      if (activeRpc != null) {
import com.google.common.base.MoreObjects;
        hcState.setServiceName(service);
 *
      }
          gotoState(ConnectivityStateInfo.forNonError(READY));
import java.util.concurrent.ScheduledExecutorService;
    public void start(final SubchannelStateListener listener) {
import io.grpc.Status.Code;
        if (Objects.equal(status.getCode(), Code.UNIMPLEMENTED)) {
    }
              if (activeRpc == HcStream.this) {

          .add("running", running)
      this.stateListener = checkNotNull(listener, "listener");
    private final class HealthCheckPicker extends LoadBalancer.SubchannelPicker {
      // HealthCheckState is not thread-safe, we are requiring the original LoadBalancer calls
    private void startRpc() {
      Subchannel subchannel = new SubchannelImpl(delegate, hcState);
      this.helperImpl = checkNotNull(helperImpl, "helperImpl");
              Level.SEVERE, "Health-check with {0} is disabled. Server returned: {1}",
import javax.annotation.Nullable;
package io.grpc.protobuf.services;
import io.grpc.util.HealthProducerHelper;

    private void gotoState(ConnectivityStateInfo newState) {
      return subchannel;
      }
    }
            Status.UNAVAILABLE.withDescription(errorDescription)));

      Map<String, ?> healthCheckingConfig =
              }
      HcStream() {
      if (healthConsumerListener != null) {
        }
import io.grpc.ChannelLogger.ChannelLogLevel;
        gotoState(rawState);
    }
      syncContext.throwIfNotInThisSynchronizationContext();
    return new HealthCheckingLoadBalancer(wrappedHelper, delegateBalancer);
import static com.google.common.base.Preconditions.checkState;

    private ChannelLogger subchannelLogger;
      }
        stopwatch = stopwatchSupplier.get().start();

      public String toString() {
      stopRpc(cancelMsg);

        concludedState = newState;



  }

        backoffPolicy = null;
    private final ScheduledExecutorService timerService;
        syncContext.execute(new Runnable() {
      }
 * SynchronizationContext, or it will throw.
import io.grpc.CallOptions;
    final HashSet<HealthCheckState> hcStates = new HashSet<>();
    final Subchannel delegate;
    void setSubchannel(Subchannel subchannel) {
    }
    // Set when RPC started. Cleared when the RPC has closed or abandoned.
    // In dual stack new pick first, this becomes health listener from create subchannel args.
}
      HealthCheckState hcState = new HealthCheckState(
import io.grpc.LoadBalancer.SubchannelStateListener;
  static final class SubchannelImpl extends ForwardingSubchannel {
            .toString();
        // Make sure it's stopped.
      }
        ScheduledExecutorService timerService,
    private final SynchronizationContext syncContext;
import com.google.common.annotations.VisibleForTesting;
          resolvedAddresses
    public String toString() {
      }

    }
    public void onSubchannelState(ConnectivityStateInfo rawState) {
      return delegate.acceptResolvedAddresses(resolvedAddresses);
 * You may obtain a copy of the License at
        running = true;
      checkState(subchannel != null, "init() not called");
          if (backoffPolicy == null) {
          gotoState(rawState);
      if (Objects.equal(this.rawState.getState(), READY)


      @Override
            .add("callStarted", call != null)
      @Override
          .add("activeRpc", activeRpc)
            }
              Status.UNAVAILABLE.withDescription(errorDescription)));
    }
import java.util.logging.Logger;
      }
  @VisibleForTesting
    // retry is pending.
    public void updateBalancingState(
/**
      String serviceName = ServiceConfigUtil.getHealthCheckedServiceName(healthCheckingConfig);
        long delayNanos = 0;

  // All methods are run from syncContext
      public LoadBalancer.PickResult pickSubchannel(LoadBalancer.PickSubchannelArgs args) {
          this, syncContext, delegate.getScheduledExecutorService(), healthConsumerListener);
      this.subchannel = checkNotNull(subchannel, "subchannel");

      hcStates.add(hcState);
        delegate().start(listener);

    HealthCheckingLoadBalancer(HelperImpl helper, LoadBalancer delegate) {
    public void handleResolvedAddresses(ResolvedAddresses resolvedAddresses) {
    }
    private final SynchronizationContext syncContext;
        stateListener.onSubchannelState(concludedState);
  private final class HelperImpl extends ForwardingLoadBalancerHelper {
    @Override

      delegate().updateBalancingState(newState, new HealthCheckPicker(newPicker));
      if (hcState.stateListener == null) {
      }
          .add("serviceName", serviceName)

import io.grpc.ChannelLogger;
      if (Objects.equal(newServiceName, serviceName)) {
        if (delayNanos <= 0) {
    }
      }
              ChannelLogLevel.INFO, "TRANSIENT_FAILURE: health-check responded {0}", status);
    private ConnectivityStateInfo concludedState = ConnectivityStateInfo.forNonError(IDLE);
      public void onClose(final Status status, Metadata trailers) {
        if (Objects.equal(status, ServingStatus.SERVING)) {
import java.util.logging.Level;
 */
    }
              .getAttributes()
      private final Stopwatch stopwatch;
        callHasResponded = true;
      if (!Objects.equal(concludedState.getState(), READY)) {
import io.grpc.LoadBalancer.Helper;
      this.helper = checkNotNull(helper, "helper");
      for (HealthCheckState hcState : hcStates) {
      }
    }
        activeRpc = null;
          checkState(!isRetryTimerPending(), "Retry double scheduled");
        } else {

      }

    private ScheduledHandle retryTimer;
      Subchannel delegate = super.createSubchannel(args);
          subchannelLogger.log(ChannelLogLevel.INFO, "READY: health-check responded SERVING");

    // The state concluded from health checking
          subchannelLogger.log(ChannelLogLevel.ERROR, "Health-check disabled: {0}", status);
      return delegate;
          serviceName == null ? "Health check disabled by service config"
    @Override
    @Override
          .add("disabled", disabled)
        gotoState(ConnectivityStateInfo.forNonError(CONNECTING));
      serviceName = newServiceName;
      Supplier<Stopwatch> stopwatchSupplier) {
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
          && !Objects.equal(rawState.getState(), READY)) {
    // true if server returned UNIMPLEMENTED
import com.google.common.base.Supplier;
      if (!Objects.equal(concludedState, newState)) {
  private static final class HealthCheckingLoadBalancer extends ForwardingLoadBalancer {
        hcState.init(listener);
 * (https://github.com/grpc/proposal/blob/master/A17-client-side-health-checking.md).  The
    }
            @Override
    private boolean running;


import static com.google.common.base.Preconditions.checkNotNull;
    private final HelperImpl helperImpl;
      if (!disabled && serviceName != null && Objects.equal(rawState.getState(), READY)) {
      return delegate;
    // true if a health check stream should be kept.  When true, either there is an active RPC, or a

      String serviceName = ServiceConfigUtil.getHealthCheckedServiceName(healthCheckingConfig);
      activeRpc = new HcStream();
        retryTimer.cancel();
    @Override
    }
    // The state from the underlying Subchannel

    final HealthCheckState hcState;
import io.grpc.ConnectivityStateInfo;
      private final ClientCall<HealthCheckRequest, HealthCheckResponse> call;
      this.subchannelLogger = checkNotNull(subchannel.getChannelLogger(), "subchannelLogger");
 * you may not use this file except in compliance with the License.
              .getAttributes()

      // If service name has changed while there is active RPC, cancel it so that

              .get(LoadBalancer.ATTR_HEALTH_CHECKING_CONFIG);
import io.grpc.ClientCall;
 *
        // running == true means the Subchannel's state (rawState) is READY
  
      private final String callServiceName;
    HelperImpl wrappedHelper = new HelperImpl(helper);
      healthCheckedService = service;
final class HealthCheckingLoadBalancerFactory extends LoadBalancer.Factory {
    }
        call.start(this, new Metadata());
            public void run() {
      }
 *
          });
import io.grpc.health.v1.HealthGrpc;
    final LoadBalancer delegate;
      // createSubchannel() from the SynchronizationContext.

    @Override
      Logger.getLogger(HealthCheckingLoadBalancerFactory.class.getName());
        helperImpl.hcStates.remove(this);
      void handleResponse(HealthCheckResponse response) {
import static io.grpc.ConnectivityState.IDLE;
/*
    private final Runnable retryTask = new Runnable() {
    public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
      return delegate;
    }
    private String serviceName;

        call = subchannel.asChannel().newCall(HealthGrpc.getWatchMethod(), CallOptions.DEFAULT);
        if (subchannel instanceof SubchannelImpl) {
 */
    }
import io.grpc.internal.ServiceConfigUtil;
import io.grpc.internal.BackoffPolicy;
      checkState(serviceName != null, "serviceName is null");

          subchannelLogger.log(
        activeRpc.cancel(msg);
      if (healthCheckedService != null) {
          .toString();
        }
        gotoState(ConnectivityStateInfo.forTransientFailure(
    public String toString() {
    }
    void setServiceName(@Nullable String newServiceName) {

        } else {
      adjustHealthCheck();
      }
        hcState.setServiceName(healthCheckedService);
import static io.grpc.ConnectivityState.SHUTDOWN;

            ChannelLogLevel.INFO, "CONNECTING: Starting health-check for \"{0}\"", serviceName);
    HealthCheckState(
      this.delegate = checkNotNull(delegate, "delegate");
          });

      @Override
          gotoState(ConnectivityStateInfo.forTransientFailure(
      if (Objects.equal(rawState.getState(), SHUTDOWN)) {
    @Override
      helper.setHealthCheckedService(serviceName);

      } else {
    this.delegateFactory = checkNotNull(delegateFactory, "delegateFactory");
import io.grpc.SynchronizationContext.ScheduledHandle;
          startRpc();
        call.request(1);
