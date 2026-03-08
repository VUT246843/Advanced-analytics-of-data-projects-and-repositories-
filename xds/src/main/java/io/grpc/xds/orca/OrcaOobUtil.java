        return retryTimer != null && retryTimer.isPending();
   *       }
                       OrcaReportingConfig config) {
      this.stopwatchSupplier = checkNotNull(stopwatchSupplier, "stopwatchSupplier");
                  .setReportInterval(Durations.fromNanos(overallConfig.getReportIntervalNanos()))

        orcaState = new OrcaReportingState(syncContext, delegate().getScheduledExecutorService());
      OrcaReportingState(
    @VisibleForTesting
   *                 Subchannel subchannel = super.createSubchannel(args);
        public String toString() {
      // True if server returned UNIMPLEMENTED.
              checkNotNull(channel, "channel")
import io.grpc.SynchronizationContext;
   *     </pre>
      return new SubchannelImpl(subchannel, orcaState);
        void handleStreamClosed(Status status) {
  /**
              status,
          this.stopwatch = checkNotNull(stopwatch, "stopwatch");
   * When an ORCA report is received, that object's {@code onLoadReport} method is invoked.
      @Override
        this.syncContext = checkNotNull(syncContext, "syncContext");
          }
        BackoffPolicy.Provider backoffPolicyProvider,
              configs.put(listener, config);
  @VisibleForTesting
          if (!callHasResponded) {

          }
      this.backoffPolicyProvider = checkNotNull(backoffPolicyProvider, "backoffPolicyProvider");
  public static LoadBalancer.Helper newOrcaReportingHelper(LoadBalancer.Helper delegate) {
        boolean reconfigured = false;
   * <p>If multiple load balancing policies configure reporting with different intervals, reports
import io.grpc.ChannelLogger;
    }
   */
import java.util.HashMap;
     * delegated helper, implementations should not block.
        stateListener.onSubchannelState(newState);
    /**
import io.grpc.LoadBalancer.CreateSubchannelArgs;

      void startRpc() {

        if (configs.isEmpty()) {
        public void onMessage(final OrcaLoadReport response) {
            .toString();

      /** Creates a new {@link OrcaReportingConfig} object. */
          MetricReport metricReport = OrcaPerRequestUtil.fromOrcaLoadReport(response);
     * Invoked when an out-of-band ORCA report is received.
      void setListener(SubchannelImpl orcaSubchannel, OrcaOobReportListener listener,
      private boolean disabled;
          }
 * you may not use this file except in compliance with the License.
      syncContext = checkNotNull(delegate.getSynchronizationContext(), "syncContext");
    }
        orcaState = orcaSubchannel.orcaState;
 * Unless required by applicable law or agreed to in writing, software
      @Nullable private Subchannel subchannel;
  public static void setListener(Subchannel subchannel, OrcaOobReportListener listener,
            }
              minInterval = c.getReportIntervalNanos();
                    orcaRpc = null;
      private boolean started;

          }
   *
        // Only the first load balancing policy requesting ORCA reports instantiates an
   *              subchannel,
          }
    Attributes attributes = subchannel.getAttributes();
                public void run() {
          @Override
      private final ScheduledExecutorService timeService;
        if (orcaRpc != null) {
          } else {
   *              listener,
import io.grpc.ConnectivityState;
    void onLoadReport(MetricReport report);
            }
        @Override
        }
   *       {@code
     * <p>Note this callback will be invoked from the {@link SynchronizationContext} of the

      private void setReportingConfig(OrcaReportingConfig config) {
        checkState(orcaRpc == null, "previous orca reporting RPC has not been cleaned up");

      }
      if (!orcaState.started) {
   *              OrcaRerportingConfig.newBuilder().setReportInterval(30, SECOND).build());
            reconfigured = true;
import java.util.Map;
                    handleStreamClosed(status);
    private final long reportIntervalNanos;
        state = newState;
    }
      OrcaOobPicker(SubchannelPicker delegate) {
import io.grpc.ChannelLogger.ChannelLogLevel;
            orcaSubchannel.reportListener = listener;

     * An {@link OrcaReportingState} is a client of ORCA service running on a single backend.
      delegate.updateBalancingState(newState, new OrcaOobPicker(newPicker));
   *       {@code
import io.grpc.LoadBalancer.SubchannelStateListener;
import io.grpc.Metadata;
                ChannelLogLevel.ERROR,
          if (overallConfig.getReportIntervalNanos() != minInterval) {
    }
    SubchannelImpl(Subchannel delegate, OrcaReportingHelper.OrcaReportingState orcaState) {
      private long reportIntervalNanos;
                  if (orcaRpc == OrcaReportingStream.this) {
       * @param unit time unit of {@code reportInterval} value.
              new Runnable() {

                .setReportInterval(minInterval, TimeUnit.NANOSECONDS).build();
        void cancel(String msg) {
            }

                    handleResponse(response);
   * <p>Each load balancing policy must call this method to configure the backend load reporting.
    }
      } else {

   * </ul>
          overallConfig = config.toBuilder().build();
   * @param config the configuration to be set. It has no effect when listener is null.
        }
      private final Map<OrcaOobReportListener, OrcaReportingConfig> configs = new HashMap<>();
            }
          }
import io.grpc.CallOptions;
            OrcaOobReportListener oldListener = orcaSubchannel.reportListener;
      @Nullable
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        orcaRpc.start();
  /**
          (attributes == null) ? null : attributes.get(ORCA_REPORTING_STATE_KEY);
            .add("orcaRpc", orcaRpc)
          .toString();
import java.util.concurrent.TimeUnit;
  public interface OrcaOobReportListener {
   *         private final Helper originHelper;  // the original Helper
   *               }
  /**
      this.reportIntervalNanos = reportIntervalNanos;
     *
            if (c.getReportIntervalNanos() < minInterval) {
import com.google.common.base.Objects;
   *           OrcaOobUtil.setListener(
     *
              .add("callStarted", call != null)
package io.grpc.xds.orca;
   * come with the minimum of those intervals.
    public long getReportIntervalNanos() {
          if (Objects.equal(status.getCode(), Code.UNIMPLEMENTED)) {
import io.grpc.SynchronizationContext.ScheduledHandle;
        // OrcaReportingState.
   *         }
        reportIntervalNanos = unit.toNanos(reportInterval);
import io.grpc.LoadBalancer.PickSubchannelArgs;
 * Copyright 2019 The gRPC Authors
import io.grpc.util.ForwardingSubchannel;
      void init(Subchannel subchannel, SubchannelStateListener stateListener) {
       * @param reportInterval the maximum expected interval of receiving periodical ORCA reports.
   * <p>This method needs to be called from the SynchronizationContext returned by the wrapped
   *
        delegate,
   * with that class is registered with a component, using methods in {@link OrcaPerRequestUtil}.
        this.subchannel = checkNotNull(subchannel, "subchannel");
   *   <li> Delegating policy doing per-child-policy aggregation

        }
   *     <pre>
        // Real reporting interval is the minimum of intervals requested by all participating
  }
   *         public XdsLoadBalancer(LoadBalancer.Helper helper) {
import static com.google.common.base.Preconditions.checkState;


   * to receive callback when an out-of-band ORCA report is received.
        } else if (overallConfig == null) {

   *           ...

            public void run() {
      LoadBalancer.Helper delegate,
                  }
   *         }

   *     backends.

          // Backoff only when no response has been received.
          call.cancel(msg, null);
        subchannelLogger.log(
   *             Locality locality, LoadBalancerProvider childPolicyProvider) {
        orcaRpc = new OrcaReportingStream(subchannel.asChannel(), stopwatchSupplier.get());
import io.grpc.ClientCall;
      }
 */
    @Override
/*
  @VisibleForTesting
        if (retryTimer != null) {
    private final SynchronizationContext syncContext;
    public static Builder newBuilder() {
      return super.getAttributes().toBuilder().set(ORCA_REPORTING_STATE_KEY, this).build();
          call.start(this, new Metadata());

import com.github.xds.service.orca.v3.OrcaLoadReportRequest;
    public Subchannel createSubchannel(CreateSubchannelArgs args) {
   * <p>Example usages:
   *  such as the interval of receiving reports. Set listener to null to remove listener, and the
        OrcaReportingStream(Channel channel, Stopwatch stopwatch) {
      }
      private class OrcaReportingStream extends ClientCall.Listener<OrcaLoadReport> {
                syncContext.schedule(retryTask, delayNanos, TimeUnit.NANOSECONDS, timeService);
 * distributed under the License is distributed on an "AS IS" BASIS,
              });
    public String toString() {
    }
          subchannelLogger.log(
          reconfigured = true;


            .add("disabled", disabled)
      return delegate;

        PickResult result = delegate.pickSubchannel(args);
        private boolean callHasResponded;
   * interested in processing backend cost metrics implements this interface, and the object created
        new ExponentialBackoffPolicy.Provider(),
  /**
    /** Returns the configured maximum interval of receiving out-of-band ORCA reports. */
 * Utility class that provides method for {@link LoadBalancer} to install listeners to receive
          return MoreObjects.toStringHelper(this)
      return reportIntervalNanos;
                                 OrcaReportingConfig config) {
        if (subchannel instanceof SubchannelImpl) {
      private SubchannelStateListener stateListener;
      @Override
      private ConnectivityStateInfo state = ConnectivityStateInfo.forNonError(IDLE);
import io.grpc.internal.ExponentialBackoffPolicy;
   *
import io.grpc.ExperimentalApi;

                  .build());
      if (orcaSubchannel == null) {
        }
        (attributes == null) ? null : attributes.get(ORCA_REPORTING_STATE_KEY);
  }
          orcaRpc.cancel(msg);
            delayNanos = backoffPolicy.nextBackoffNanos() - stopwatch.elapsed(TimeUnit.NANOSECONDS);
    }
        return result;
        }
        }
      private final SynchronizationContext syncContext;
        void handleResponse(OrcaLoadReport response) {
          public void run() {
   *               orcaHelper.createSubchannel(CreateSubchannelArgs.newBuilder()...);


                @Override
          callHasResponded = true;
  static final Attributes.Key<SubchannelImpl> ORCA_REPORTING_STATE_KEY =

            .add("reportingConfig", overallConfig)
    if (orcaSubchannel == null) {
   *               public Subchannel createSubchannel(CreateSubchannelArgs args) {
          stopRpc("ORCA reporting reconfigured");
        }

   */
public final class OrcaOobUtil {


      void stopRpc(String msg) {
   * Creates a new {@link io.grpc.LoadBalancer.Helper} with provided
        });
    public Builder toBuilder() {

}
          stopRpc("Client stops ORCA reporting");
   *       class XdsLoadBalancer extends LoadBalancer {
   * The listener interface for receiving out-of-band ORCA reports from backends. The class that is
      }

        started = true;
            listener.onLoadReport(metricReport);
import javax.annotation.Nullable;
   *         }

        @Override
          backoffPolicy = null;
          if (orcaRpc == null && !isRetryTimerPending()) {
            return;
       */
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/9129")
        Subchannel subchannel = result.getSubchannel();
   *
 *
          }
   *
   *           // Each Locality has a child policy, and the parent does per-locality aggregation by
    @Override

            if (listener != null) {
import com.google.common.base.Supplier;
   *           OrcaReportingHelper orcaHelper =
          retryTimer.cancel();
     */
   *                 return subchannel;
 * See the License for the specific language governing permissions and
      public OrcaReportingConfig build() {
    private final class OrcaReportingState implements SubchannelStateListener {
    @Override
      return MoreObjects.toStringHelper(this)
      syncContext.throwIfNotInThisSynchronizationContext();
      }
              delayNanos <= 0 ? 0 : delayNanos);
import io.grpc.ConnectivityStateInfo;
        super.start(orcaState);
      Attributes.Key.create("internal-orca-reporting-state");
import io.grpc.internal.BackoffPolicy;
   * <ul>
   *           Subchannel subchannel =
import io.grpc.Status;
      }
  }
       * Sets the maximum expected interval of receiving out-of-band ORCA report. The actual

    return newOrcaReportingHelper(
import io.grpc.LoadBalancer.Subchannel;
      @Nullable private ChannelLogger subchannelLogger;

    OrcaReportingHelper(
          long minInterval = Long.MAX_VALUE;
    private final Supplier<Stopwatch> stopwatchSupplier;
        Supplier<Stopwatch> stopwatchSupplier) {
    public Attributes getAttributes() {
                }
    return new OrcaReportingHelper(delegate, backoffPolicyProvider, stopwatchSupplier);
   *  config will have no effect.
        return new OrcaReportingConfig(reportIntervalNanos);
   *   </li>
        super.start(listener);
            if (backoffPolicy == null) {
   *     </pre>
  static final class OrcaReportingHelper extends ForwardingLoadBalancerHelper {
                @Override
      private final Runnable retryTask =
        public void onClose(final Status status, Metadata trailers) {
   *           this.orcaHelper = OrcaUtil.newOrcaReportingHelper(helper);
                "Backend {0} OpenRcaService is disabled. Server returned: {1}",

      public Builder setReportInterval(long reportInterval, TimeUnit unit) {
          new Runnable() {
            overallConfig = overallConfig.toBuilder()
      Builder() {}
      }
          disabled = false;
      Supplier<Stopwatch> stopwatchSupplier) {
          for (OrcaOobReportListener listener : configs.keySet()) {
                }
   *                 return orcaHelper;
 * You may obtain a copy of the License at
    private final Subchannel delegate;
              });
          // may be available on the new connection.

    private final OrcaReportingHelper.OrcaReportingState orcaState;
import io.grpc.internal.GrpcUtil;
  }
 *
import com.github.xds.data.orca.v3.OrcaLoadReport;
                  .newCall(OpenRcaServiceGrpc.getStreamCoreMetricsMethod(), CallOptions.DEFAULT);
   *               }
    }
      return new Builder();
  }
    /** Creates a new builder. */
   *
import io.grpc.LoadBalancer.Helper;

    protected Subchannel delegate() {
      public void onSubchannelState(ConnectivityStateInfo newState) {
   *           // Create an OrcaReportingHelperWrapper for each Locality.
import java.util.concurrent.ScheduledExecutorService;
import io.grpc.util.ForwardingLoadBalancerHelper;
          retryTimer = null;
          if (delayNanos <= 0) {
      }
   * {@link OrcaOobReportListener} installed
        private final Stopwatch stopwatch;
      this.delegate = checkNotNull(delegate, "delegate");

   *       }
        }
              ChannelLogLevel.DEBUG,
import static io.grpc.ConnectivityState.IDLE;
        }
     * <p>All methods are run from {@code syncContext}.
                public void run() {
    @Override
        private final ClientCall<OrcaLoadReportRequest, OrcaLoadReport> call;
   *             new ForwardingLoadBalancerHelper() {
        // Propagate subchannel state update to downstream listeners.
import com.google.common.annotations.VisibleForTesting;
   *           // summing everything up.
   *  particular subchannel connection, and set the configuration of receiving ORCA reports,
    protected Helper delegate() {
            startRpc();


    }
 * limitations under the License.
    }
              configs.remove(oldListener);
            checkState(!isRetryTimerPending(), "Retry double scheduled");
          };
import com.google.common.base.Stopwatch;
    }
 * Licensed under the Apache License, Version 2.0 (the "License");
        }
   * @param delegate the delegate helper that provides essentials for establishing subchannels to
  }
            subchannelLogger.log(ChannelLogLevel.ERROR, "OpenRcaService disabled: {0}", status);
   */
   * @param listener the callback upon receiving backend metrics from the Out-Of-Band stream.
        }
          long delayNanos = 0;
          stopwatch.reset().start();
          + " Try to use a subchannel created by OrcaOobUtil.OrcaHelper.");

        return MoreObjects.toStringHelper(this)
   *               public LoadBalancer.Helper delegate() {
            @Override
     * @param report load report in the format of grpc {@link MetricReport}.
            disabled = true;
   *
            ChannelLogLevel.DEBUG, "Starting ORCA reporting for {0}", subchannel.getAllAddresses());
import io.grpc.Channel;
                  if (orcaRpc == OrcaReportingStream.this) {
 */
    }
    /** Returns a builder with the same initial values as this object. */
import com.github.xds.service.orca.v3.OpenRcaServiceGrpc;
          adjustOrcaReporting();
import static com.google.common.base.Preconditions.checkNotNull;
       * reporting interval might be smaller if there are other load balancing policies requesting

          ScheduledExecutorService timeService) {
      SubchannelImpl orcaSubchannel =

      @Nullable private BackoffPolicy backoffPolicy;
              OrcaLoadReportRequest.newBuilder()
            subchannelLogger.log(
   *  Update {@link OrcaOobReportListener} to receive Out-of-Band metrics report for the
              .add("callHasResponded", callHasResponded)
            }
        this.subchannelLogger = checkNotNull(subchannel.getChannelLogger(), "subchannelLogger");
import io.grpc.Attributes;
        }
   *           // listener implements the logic for locality-level backend metric aggregation.
              "ORCA reporting stream closed with {0}, backoff in {1} ns",
    static final class OrcaOobPicker extends SubchannelPicker {
import io.grpc.services.MetricReport;
    private final LoadBalancer.Helper delegate;
       *
      }
              startRpc();
   * An {@link OrcaReportingHelper} wraps a delegated {@link LoadBalancer.Helper} with additional
    orcaSubchannel.orcaState.setListener(orcaSubchannel, listener, config);
 * out-of-band backend metrics in the format of Open Request Cost Aggregation (ORCA).
      /**
            setReportingConfig(config);
      OrcaReportingState orcaState;
        LoadBalancer.Helper delegate,
   *             });

      this.orcaState = checkNotNull(orcaState, "orcaState");
import static io.grpc.ConnectivityState.READY;

          }
   *               OrcaOobUtil.newOrcaReportingHelper(originHelper);
   *           // listener implements the logic for WRR's usage of backend metrics.
       * for more frequent cost metric report.
      }

  /** Configuration for out-of-band ORCA reporting service RPC. */
        this.stateListener = checkNotNull(stateListener, "stateListener");
      return newBuilder().setReportInterval(reportIntervalNanos, TimeUnit.NANOSECONDS);
  }
    }
        @Override
   *                 OrcaOobUtil.setListener(subchannel, listener,
              .toString();
        return this;
            startRpc();
          call.request(1);
        if (Objects.equal(state.getState(), READY) && !Objects.equal(newState.getState(), READY)) {
            retryTimer =
/**
    public void updateBalancingState(ConnectivityState newState, SubchannelPicker newPicker) {
    }
   *
import io.grpc.LoadBalancer;

    @Override
    @Override
        this.timeService = checkNotNull(timeService, "timeService");
   *   <li> Leaf policy (e.g., WRR policy)
      Attributes attributes = subchannel.getAttributes();
        this.delegate = delegate;
        } else {
          .add("reportIntervalNanos", reportIntervalNanos)
              backoffPolicy = backoffPolicyProvider.get();
  static final class SubchannelImpl extends ForwardingSubchannel {

   *     <pre>
        } else {
      }
          syncContext.execute(
        orcaState.init(this, listener);
          orcaRpc = null;
      this.delegate = checkNotNull(delegate, "delegate");
    }
          reconfigured = true;
    }
    private OrcaReportingConfig(long reportIntervalNanos) {
        adjustOrcaReporting();
      }
 *     http://www.apache.org/licenses/LICENSE-2.0
          return result.copyWithSubchannel(((SubchannelImpl) subchannel).delegate());
   *       class WrrLoadbalancer extends LoadBalancer {
   *
          for (OrcaReportingConfig c : configs.values()) {
   * helper's {@link Helper#getSynchronizationContext()}.
  private OrcaOobUtil() {}

                new Object[] {subchannel.getAllAddresses(), status});
    public static final class Builder {
      boolean isRetryTimerPending() {
          call.request(1);
   *         private final Helper orcaHelper;  // the original Helper
          call =
   *
import com.google.common.base.MoreObjects;
      @Override
   * Otherwise, it will not receive ORCA reports.
   * supports it.
      } else {
          call.halfClose();
     */
      }
   *
        }

      @Nullable private OrcaReportingStream orcaRpc;
              new Runnable() {
    }
   * @param subchannel the server connected by this subchannel to receive the metrics.
                  }
      }
      final SubchannelPicker delegate;
    @Override
      public PickResult pickSubchannel(PickSubchannelArgs args) {
   *                 OrcaReportingConfig.newBuilder().setReportInterval(30, SECOND).build());
          subchannelLogger.log(ChannelLogLevel.DEBUG, "Received an ORCA report: {0}", response);
      BackoffPolicy.Provider backoffPolicyProvider,
        GrpcUtil.STOPWATCH_SUPPLIER);
      Subchannel subchannel = super.createSubchannel(args);
        if (!disabled && overallConfig != null && Objects.equal(state.getState(), READY)) {

   *       }
    SubchannelImpl orcaSubchannel =
        }
          backoffPolicy = null;
    @Nullable private OrcaOobReportListener reportListener;
     *

          syncContext.execute(
        checkState(this.subchannel == null, "init() already called");
      }
      @Nullable private ScheduledHandle retryTimer;
import io.grpc.LoadBalancer.SubchannelPicker;
      return delegate;
        void start() {
          call.sendMessage(
import io.grpc.LoadBalancer.PickResult;
      public String toString() {
        syncContext.execute(new Runnable() {
   *
      throw new IllegalArgumentException("Subchannel does not have orca Out-Of-Band stream enabled."
import io.grpc.Status.Code;
          overallConfig = null;
  public static final class OrcaReportingConfig {

    /**
   */
   * connection to. Subchannels created through it will retrieve ORCA load reports if the server
        if (reconfigured) {
   *   </li>

            if (oldListener != null) {
   *       }
      @Nullable private OrcaReportingConfig overallConfig;
   *                 Setting to null to removes the listener from the subchannel.
   *           LoadBalancer childLb = childPolicyProvider.newLoadBalancer(
   * functionality to manage RPCs for out-of-band ORCA reporting for each backend it establishes
   *         private void createChildPolicy(

          // A connection was lost.  We will reset disabled flag because ORCA service
    private final BackoffPolicy.Provider backoffPolicyProvider;
        }
            .add("connectivityState", state)
  static LoadBalancer.Helper newOrcaReportingHelper(
          SynchronizationContext syncContext,
      }
        // helpers.
        checkState(subchannel != null, "init() not called");
   *         public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
    public void start(SubchannelStateListener listener) {
   *
import com.google.protobuf.util.Durations;

      void adjustOrcaReporting() {
 *
      }
