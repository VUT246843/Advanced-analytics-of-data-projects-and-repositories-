/**
            shutdownDueToUpdateTask = null;

    ClientTransportFactory.ClientTransportOptions options =
                    "InternalSubchannel closed transport early due to address change"));
        gotoNonErrorState(SHUTDOWN);
  }
        }
  // All methods are called in syncContext
    public void transportTerminated() {
 *
import java.util.List;
  }
  @Override
        int j = group.getAddresses().indexOf(needle);
      reconnectTask = null;
        public void start(final ClientStreamListener listener) {

   * both are null.
   */
    transports.add(transport);
          super.start(new ForwardingClientStreamListener() {
      channelLogger.log(
    Runnable runnable = transport.start(new TransportListener(transport));
  }
  private void cancelReconnectTask() {
import io.grpc.InternalChannelz.ChannelStats;
    /**
            .get(EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE);
  /**
        this.groupIndex = i;
    }
import java.util.Collection;
            // Continue to reconnect if there are still addresses to try.
      buffer.append("[").append(status.getCause()).append("]");
    private final CallTracer callTracer;
import io.grpc.ChannelLogger;
        @Override
        @Override
     */
          shutdownDueToUpdateTask = syncContext.schedule(
  private final SynchronizationContext syncContext;
      }
    }
            subchannelMetrics.recordConnectionAttemptSucceeded(/* target= */ target,
    if (status.getDescription() != null) {
      }
      new InUseStateAggregator<ConnectionClientTransport>() {
      switch (securityLevel) {
      }
    private final ConnectionClientTransport delegate;
                     Supplier<Stopwatch> stopwatchSupplier, SynchronizationContext syncContext,
    public Attributes filterTransport(Attributes attributes) {
      public void run() {
        }
  private ScheduledHandle shutdownDueToUpdateTask;
              },
          ChannelLogLevel.INFO, "{0} SHUTDOWN with {1}", transport.getLogId(), printShortStatus(s));
    this.authority = authority;
    @Override
import io.grpc.ConnectivityStateInfo;
  private static void checkListHasNoNulls(List<?> list, String msg) {
    this.connectingTimer = stopwatchSupplier.get();
   * unnecessary volatile reads while it delivers clearer intention of why .
          .setAuthority(eagChannelAuthority != null ? eagChannelAuthority : authority)
        case PRIVACY_AND_INTEGRITY:
    // Changed just after construction to break a cyclic dependency.
    return MoreObjects.toStringHelper(this)
          }
import io.grpc.ClientTransportFilter;
              addressIndex.reset();
        MethodDescriptor<?, ?> method, Metadata headers, CallOptions callOptions,

import io.grpc.SynchronizationContext.ScheduledHandle;
    this.channelLogger = Preconditions.checkNotNull(channelLogger, "channelLogger");
          continue;
import io.grpc.SynchronizationContext;
    }
        this.addressIndex = j;
   *
    checkListHasNoNulls(newAddressGroups, "newAddressGroups contains null entry");
                     String target,
        }
     * Called when the subchannel's connectivity state has changed.
import io.grpc.ChannelLogger.ChannelLogLevel;
        startNewTransport();
    void onTerminated(InternalSubchannel is) { }
    if (runnable != null) {
          transport.shutdownNow(reason);
          }
        if (savedActiveTransport != null) {
    public void updateGroups(List<EquivalentAddressGroup> newGroups) {
          }
  private ManagedClientTransport shutdownDueToUpdateTransport;
                    EquivalentAddressGroup.ATTR_LOCALITY_NAME),

      return groupIndex == 0 && addressIndex == 0;

              addressIndex.reset();
  private volatile ManagedClientTransport activeTransport;
              pendingTransport = null;
      if (securityLevel == null) {
        reconnectPolicy.nextBackoffNanos() - connectingTimer.elapsed(TimeUnit.NANOSECONDS);
    final SettableFuture<ChannelStats> channelStatsFuture = SettableFuture.create();
        List<InternalWithLogId> transportsSnapshot = new ArrayList<InternalWithLogId>(transports);
              super.closed(status, rpcProgress, trailers);
      callback.onStateChange(InternalSubchannel.this, newState);
    }
  }
        cancelReconnectTask();

      channelLogger.log(ChannelLogLevel.INFO, "READY");
    private CallTracingTransport(ConnectionClientTransport delegate, CallTracer callTracer) {
        default:
    Preconditions.checkNotNull(newAddressGroups, "newAddressGroups");
          return;
   * All field must be mutated in the syncContext.
                }
   */
      public void run() {
    }
            if (!addressIndex.isValid()) {
  void resetConnectBackoff() {
                     Callback callback, InternalChannelz channelz, CallTracer callsTracer,
import java.net.SocketAddress;
  private void gotoNonErrorState(final ConnectivityState newState) {

    @ForOverride
        ChannelStats.Builder builder = new ChannelStats.Builder();
    });
    syncContext.execute(new Runnable() {

 * you may not use this file except in compliance with the License.
            activeTransport = transport;
        startNewTransport();
        builder.setTarget(addressGroupsSnapshot.toString()).setState(getState());
  @VisibleForTesting
      return value == null ? "" : value;
      @Override
  private final List<ClientTransportFilter> transportFilters;

                Status.UNAVAILABLE.withDescription(
    this.subchannelMetrics = new SubchannelMetrics(metricRecorder);
import com.google.common.util.concurrent.SettableFuture;
        protected void handleNotInUse() {
      return attributes;
      for (ClientTransportFilter filter : transportFilters) {
import com.google.common.base.MoreObjects;

            addressIndex.reset();
    }
    /**
   * The to-be active transport, which is not ready yet.
      shutdownInitiated = true;

      }
  public Attributes getConnectedAddressAttributes() {

                /* backendService= */ getAttributeOrDefault(

    return channelLogger;
     */
          } else if (pendingTransport == transport) {
  ChannelLogger getChannelLogger() {
            Preconditions.checkState(state.getState() == CONNECTING,
   */
        activeTransport = null;
              gotoNonErrorState(IDLE);
  /** Listener for real transports. */
   * in the {@link #syncContext}. Ideally {@link Index#getAddressGroups()} can be volatile, so we
        if (state.getState() == IDLE) {
        }
import javax.annotation.concurrent.ThreadSafe;
            Preconditions.checkState(activeTransport == null,
      ChannelLoggerImpl.logOnly(logId, level, messageFormat, args);
    private String getAttributeOrDefault(Attributes attributes, Attributes.Key<String> key) {
        channelLogger.log(ChannelLogLevel.INFO, "CONNECTING; backoff interrupted");
    return addressGroups;
    @ForOverride
    @ForOverride
                     ScheduledExecutorService scheduledExecutor,
          shutdownDueToUpdateTask = null;
import javax.annotation.Nullable;
        SocketAddress previousAddress = addressIndex.getCurrentAddress();
    });
        shutdownReason = reason;
        gotoNonErrorState(CONNECTING);
    }
    /**
    TransportListener(ConnectionClientTransport transport) {
    this.userAgent = userAgent;

        List<EquivalentAddressGroup> addressGroupsSnapshot = addressIndex.getGroups();
              savedTransport = activeTransport;
                  transport.shutdown(
        @Override
     */
  void shutdownNow(final Status reason) {
    }
    syncContext.execute(new Runnable() {
    this.reconnectDisabled = args.getOption(LoadBalancer.DISABLE_SUBCHANNEL_RECONNECT_KEY);
            gotoNonErrorState(READY);
  private final ScheduledExecutorService scheduledExecutor;
      connectingTimer.reset().start();

    public void reset() {

import io.grpc.CallOptions;
      proxiedAddr = (HttpConnectProxiedSocketAddress) address;
          if (shutdownDueToUpdateTask != null) {
      }
        if (j == -1) {
  /**

      public void run() {
  private void handleTermination() {
   * scheduled.
      EquivalentAddressGroup group = addressGroups.get(groupIndex);
    }
   */
    });

      Preconditions.checkNotNull(item, msg);
                "Expected state is CONNECTING, actual state is %s", state.getState());
    }
  }
    if (savedTransport != null) {
            handleTermination();

    public void increment() {

      reset();
  }
        if (savedPendingTransport != null) {
    boolean shutdownInitiated = false;
}
      public void run() {
    public void transportReady() {
        if (state.getState() == SHUTDOWN) {

      return false;
      return new ForwardingClientStream() {
      addressGroups = newGroups;
   * also be present.
            public void closed(
  /**
            shutdownDueToUpdateTransport = null;
        Collections.unmodifiableList(new ArrayList<>(addressGroups));
    }
    private String extractSecurityLevel(SecurityLevel securityLevel) {
      Preconditions.checkState(state.getState() != SHUTDOWN,
    Preconditions.checkNotNull(addressGroups, "addressGroups");
        @Override
          startNewTransport();
          } else if (pendingTransport == transport) {
        groupIndex++;
    return state.getState();
            return;
        return true;
    syncContext.throwIfNotInThisSynchronizationContext();
          });
        ChannelLogLevel.INFO,
  @Nullable
  /**
      }
    @Override
        addressIndex.reset();
    ConnectionClientTransport transport =
import io.grpc.InternalChannelz;
    }
    });
                /* backendService= */ getAttributeOrDefault(addressIndex.getCurrentEagAttributes(),
                    EquivalentAddressGroup.ATTR_LOCALITY_NAME));

    }
      String value = attributes.get(key);
    Preconditions.checkState(reconnectTask == null, "Should have no reconnectTask scheduled");
   */
  /**
            gotoNonErrorState(IDLE);
  }
          reconnectPolicy = null;
    }
      @Override
  InternalSubchannel(LoadBalancer.CreateSubchannelArgs args, String authority, String userAgent,
    this.logId = Preconditions.checkNotNull(logId, "logId");
    return logId;
  private final ChannelTracer channelTracer;
      reconnectTask.cancel();
 * Unless required by applicable law or agreed to in writing, software
          if (shutdownReason != null) {
   */
  private volatile Attributes connectedAddressAttributes;
import io.grpc.InternalInstrumented;

    void onInUse(InternalSubchannel is) { }
        addressGroups = newImmutableAddressGroups;
import com.google.common.annotations.VisibleForTesting;
                /* backendService= */getAttributeOrDefault(addressIndex.getCurrentEagAttributes(),

            if (state.getState() == READY) {
  @Nullable
    @Override
        }
   * will be present, but previously used transports that still have streams or are stopping may

          savedPendingTransport.shutdown(reason);
            subchannelMetrics.recordDisconnection(/* target= */ target,
     * transport is in use.
            shutdownDueToUpdateTransport.shutdown(
    this.addressIndex = new Index(unmodifiableAddressGroups);
    @Override

  private void handleTransportInUseState(
            // necessary. This transport has probably already had plenty of time.
  static final class CallTracingTransport extends ForwardingConnectionClientTransport {
              pendingTransport = null;
      syncContext.executeLater(runnable);
  private void startNewTransport() {
  }
        attributes = Preconditions.checkNotNull(filter.transportReady(attributes),
              callTracer.reportCallEnded(status.isOk());
  List<EquivalentAddressGroup> getAddressGroups() {
  }
          .setEagAttributes(currentEagAttributes)
    }
            "Filter %s returned null", filter);

      syncContext.execute(new Runnable() {

  }
        .add("addressGroups", addressGroups)
  /**
   * Returns a READY transport if there is any, without trying to connect.
  }
          // Avoid needless RPC failures by delaying the shutdown. See
      groupIndex = 0;
import io.grpc.InternalLogId;
        }  // else: the callback will be run once all transports have been terminated
      channelz.removeClientSocket(transport);
              addressIndex.reset();
    for (Object item : list) {
    });
      } else {
      }
  private final Callback callback;
      ChannelLoggerImpl.logOnly(logId, level, message);
  }
        .add("logId", logId.getId())
  }
    return authority;
    protected ConnectionClientTransport delegate() {
                     ChannelLogger channelLogger, List<ClientTransportFilter> transportFilters,
    public Attributes getCurrentEagAttributes() {
  private class TransportListener implements ManagedClientTransport.Listener {
        }
          }
    return null;
  private String printShortStatus(Status status) {
      }
  /**
      }
          if (state.getState() == SHUTDOWN && transports.isEmpty()) {
    }
import io.grpc.NameResolver;
              // Transition to TRANSIENT_FAILURE
    syncContext.execute(new Runnable() {
  @Nullable

      channelLogger.log(ChannelLogLevel.INFO, "{0} Terminated", transport.getLogId());
  }
          "Cannot transition out of SHUTDOWN to %s", newState.getState());

        Collections.unmodifiableList(new ArrayList<>(newAddressGroups));
          savedActiveTransport.shutdown(reason);
 * distributed under the License is distributed on an "AS IS" BASIS,
      reconnectPolicy = backoffPolicyProvider.get();
    StringBuilder buffer = new StringBuilder();
    channelLogger.log(ChannelLogLevel.INFO, "Started transport {0}", transportLogger.logId);
    String eagChannelAuthority = currentEagAttributes
        }
        if (shutdownDueToUpdateTask != null) {
import io.grpc.LoadBalancer;
    return connectedAddressAttributes;

                Status status, RpcProgress rpcProgress, Metadata trailers) {
 * You may obtain a copy of the License at
      public void run() {
    List<EquivalentAddressGroup> addressGroups = args.getAddresses();

    gotoState(ConnectivityStateInfo.forNonError(newState));

    }
          throw new IllegalArgumentException("Unknown SecurityLevel: " + securityLevel);
      handleTransportInUseState(transport, false);
    public List<EquivalentAddressGroup> getGroups() {
    return buffer.toString();
    private int groupIndex;
  private final Stopwatch connectingTimer;

              startNewTransport();
    this.addressGroups = unmodifiableAddressGroups;

            pendingTransport = null;
      final ClientStream streamDelegate = super.newStream(method, headers, callOptions, tracers);
    // addressGroupsCopy being a little stale is fine, just avoid calling toString with the lock
  }
   * don't need to maintain this volatile accessor. Although, having this accessor can reduce
    @Override
        }
    syncContext.execute(new Runnable() {
            transportFactory
      }
    }
     * Called when the subchannel is terminated, which means it's shut down and all transports
              startNewTransport();
 *     http://www.apache.org/licenses/LICENSE-2.0
              activeTransport = null;
  }
        builder.setSockets(transportsSnapshot);

          if (activeTransport == transport) {
    this.channelTracer = Preconditions.checkNotNull(channelTracer, "channelTracer");

    @Override
  private final Collection<ConnectionClientTransport> transports = new ArrayList<>();
import io.grpc.Metadata;
            new ArrayList<ManagedClientTransport>(transports);
      addressIndex++;
    if (status.getCause() != null) {
        }
    }
            connectedAddressAttributes = addressIndex.getCurrentEagAttributes();
  ConnectivityState getState() {
        @Override
    }
      }
          gotoNonErrorState(CONNECTING);

import io.grpc.Status;
        filter.transportTerminated(transport.getAttributes());

    Attributes currentEagAttributes = addressIndex.getCurrentEagAttributes();
    public Index(List<EquivalentAddressGroup> groups) {

                /* disconnectError= */ disconnectError.toErrorString(),
    class EndOfCurrentBackoff implements Runnable {
                          "InternalSubchannel closed transport due to address change"));
        }
    }
   * Timer monitoring duration since entering CONNECTING state.
          }
        }
    }
          if (!addressIndex.seekTo(previousAddress)) {

 */
import java.util.concurrent.ScheduledExecutorService;
  public void updateAddresses(final List<EquivalentAddressGroup> newAddressGroups) {
      }
    }
    /** Returns false if the needle was not found and the current index was left unchanged. */
    if (reconnectTask != null) {
                  Status.UNAVAILABLE.withDescription(

package io.grpc.internal;
  private final InternalLogId logId;
    gotoState(ConnectivityStateInfo.forTransientFailure(status));
            @Override

import io.grpc.ClientStreamTracer;
    syncContext.throwIfNotInThisSynchronizationContext();
    }
              scheduleBackoff(s);
          return "integrity_only";
            protected ClientStreamListener delegate() {
        ConnectionClientTransport savedPendingTransport;
                    addressIndex.getCurrentEagAttributes(), NameResolver.ATTR_BACKEND_SERVICE),
    transportLogger.logId = getLogId();
  private final String userAgent;
    @Override
    Preconditions.checkState(reconnectTask == null, "previous reconnectTask is not done");
        for (ManagedClientTransport transport : transportsCopy) {
        public void run() {
      @Override
        }
      });
  private ScheduledHandle reconnectTask;
    }
      address = proxiedAddr.getTargetAddress();

    }
import io.grpc.SecurityLevel;
    public boolean isAtBeginning() {
    public void transportShutdown(final Status s, final DisconnectError disconnectError) {
      this.delegate = delegate;
    shutdown(reason);

import java.util.concurrent.TimeUnit;
  static final class Index {
      };
        addressIndex.updateGroups(newImmutableAddressGroups);
        if (state.getState() != TRANSIENT_FAILURE) {
  /**
  }
        cancelReconnectTask();
              scheduledExecutor);
  @Nullable
  private final ClientTransportFactory transportFactory;
          callback.onInUse(InternalSubchannel.this);
            transport.shutdown(shutdownReason);

          channelLogger.log(ChannelLogLevel.INFO, "CONNECTING as requested");
  }
  /**
      }
    syncContext.execute(new Runnable() {

      buffer.append("(").append(status.getDescription()).append(")");
    }

   */
  private final ChannelLogger channelLogger;

        savedPendingTransport = pendingTransport;
                  ManagedClientTransport transport = shutdownDueToUpdateTransport;
                    .get(GrpcAttributes.ATTR_SECURITY_LEVEL)));
    if (address instanceof HttpConnectProxiedSocketAddress) {
              TimeUnit.SECONDS,


    }
    return activeTransport;
import com.google.errorprone.annotations.ForOverride;
 * limitations under the License.

        channelTracer.updateBuilder(builder);

        "TRANSIENT_FAILURE ({0}). Will reconnect after {1} ns",
            addressIndex.increment();
            // activeTransport should have already been set to null by shutdown(). We keep it null.
            activeTransport = null;

          shutdownInitiated, "transportShutdown() must be called before transportTerminated().");
      return addressGroups.get(groupIndex).getAddresses().get(addressIndex);

     * have been terminated.

  }
              new Runnable() {
  }
  public ClientTransport obtainActiveTransport() {
                .newClientTransport(address, options, transportLogger), callsTracer);
            } else {
   */
        channelLogger.log(ChannelLogLevel.INFO, "CONNECTING after backoff");
        pendingTransport = null;
    void onNotInUse(InternalSubchannel is) { }
      if (reconnectDisabled && newState.getState() == TRANSIENT_FAILURE) {
            }
              pendingTransport.shutdown(
          .setUserAgent(userAgent)
                     ChannelTracer channelTracer, InternalLogId logId,
import io.grpc.HttpConnectProxiedSocketAddress;
          shutdownDueToUpdateTransport = null;

    HttpConnectProxiedSocketAddress proxiedAddr = null;
        new ClientTransportFactory.ClientTransportOptions()
  }
    public ClientStream newStream(
        reconnectTask = null;
import static io.grpc.ConnectivityState.SHUTDOWN;
import java.util.Collections;
import com.google.common.base.Stopwatch;
      syncContext.execute(new Runnable() {
                /* securityLevel= */ extractSecurityLevel(addressIndex.getCurrentEagAttributes()
                      Status.UNAVAILABLE.withDescription(
        public void run() {
    buffer.append(status.getCode());
        }
      for (int i = 0; i < addressGroups.size(); i++) {
   * Immediately attempt to reconnect if the current state is TRANSIENT_FAILURE. Otherwise, this
import com.google.common.base.Supplier;
      @Override
        new CallTracingTransport(
        ManagedClientTransport savedActiveTransport;
  /**
    public void log(ChannelLogLevel level, String message) {


import io.grpc.ConnectivityState;
        TimeUnit.NANOSECONDS,
    return channelStatsFuture;
   */
          return "none";
  static final class TransportLogger extends ChannelLogger {
        case INTEGRITY:
import static io.grpc.ConnectivityState.TRANSIENT_FAILURE;


    this.callsTracer = callsTracer;
  @VisibleForTesting
                  shutdownDueToUpdateTask = null;
        }
import io.grpc.EquivalentAddressGroup;
              ManagedChannelImpl.SUBCHANNEL_SHUTDOWN_DELAY_SECONDS,
        ManagedClientTransport savedTransport = null;
      return;
  /**


        .toString();
      for (ClientTransportFilter filter : transportFilters) {
     */
      public void run() {
    /**
    long delayNanos =
          shutdownDueToUpdateTransport.shutdown(reason);
    }
    });

  }
    syncContext.execute(new Runnable() {
          if (state.getState() == SHUTDOWN) {
        }
  private final boolean reconnectDisabled;
  @Override
      @Override
    }
   * The index of the address corresponding to pendingTransport/activeTransport, or at beginning if
        protected ClientStream delegate() {
    // In case the transport logs in the constructor, use the subchannel logId
                "Unexpected non-null activeTransport");
  private Status shutdownReason;
    syncContext.throwIfNotInThisSynchronizationContext();
   * Return attributes for server address connected by sub channel.


    this.callback = callback;
    reconnectTask = syncContext.schedule(
    TransportLogger transportLogger = new TransportLogger();
    @Override
        delayNanos,
  private final BackoffPolicy.Provider backoffPolicyProvider;
 * Copyright 2015 The gRPC Authors
    }
  /** Replaces the existing addresses, avoiding unnecessary reconnects. */
    }
          shutdownDueToUpdateTransport = savedTransport;
import io.grpc.Attributes;

      if (addressIndex >= group.getAddresses().size()) {
    public boolean seekTo(SocketAddress needle) {
   * The policy to control back off between reconnects. Non-{@code null} when a reconnect task is
    @Override

      this.addressGroups = groups;
            shutdownDueToUpdateTask.cancel();
      this.callTracer = callTracer;
final class InternalSubchannel implements InternalInstrumented<ChannelStats>, TransportProvider {
    @ForOverride
   * <p>Note: any {@link Index#updateAddresses(List)} should also update {@link #addressGroups}.
    InternalLogId logId;
 *
    syncContext.execute(new Runnable() {

        savedActiveTransport = activeTransport;
/*
        return "none";
  // Must only be used from syncContext
  String getAuthority() {
    void onStateChange(InternalSubchannel is, ConnectivityStateInfo newState) { }
    ClientTransport savedTransport = activeTransport;
      });
import static io.grpc.ConnectivityState.CONNECTING;
    channelLogger.log(
  /**
  }
   */
      return addressGroups.get(groupIndex).getAttributes();
        if (savedTransport != null) {
              // Initiate backoff
 */
    List<EquivalentAddressGroup> unmodifiableAddressGroups =
  private final String authority;


 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  private final Index addressIndex;

    }
      @Override
        state = newState;
              return listener;
    public void transportInUse(boolean inUse) {
        printShortStatus(status), delayNanos);
    if (reconnectDisabled) {

   * A volatile accessor to {@link Index#getAddressGroups()}. There are few methods ({@link
    this.backoffPolicyProvider = backoffPolicyProvider;
                     BackoffPolicy.Provider backoffPolicyProvider,
        gotoNonErrorState(CONNECTING);
        callsTracer.updateBuilder(builder);
  /** Index as in 'i', the pointer to an entry. Not a "search index." */
                     MetricRecorder metricRecorder) {
  }
  private final CallTracer callsTracer;
   */
        Collection<ManagedClientTransport> transportsCopy =

   */
import static io.grpc.ConnectivityState.IDLE;
    this.transportFactory = transportFactory;
   * The transport for new outgoing requests. Non-null only in READY state.
  @VisibleForTesting
      handleTransportInUseState(transport, inUse);
                     ClientTransportFactory transportFactory,
          return;
        if (state.getState() == READY || state.getState() == CONNECTING) {
  @Nullable
    transportLogger.logId = transport.getLogId();
@ThreadSafe
  }
   * All transports that are not terminated. At the very least the value of {@link #activeTransport}
    Preconditions.checkArgument(!addressGroups.isEmpty(), "addressGroups is empty");

                @Override public void run() {
      @Override
          }
        ClientStreamTracer[] tracers) {
      @Override

          handleTermination();
  ClientTransport getTransport() {
        inUseStateAggregator.updateObjectInUse(transport, inUse);
            // Forced to drop the connection
    channelz.addClientSocket(transport);
   * @param status the causal status when the channel begins transition to
      return addressGroups;

    Preconditions.checkArgument(!newAddressGroups.isEmpty(), "newAddressGroups is empty");
      this.transport = transport;
        EquivalentAddressGroup group = addressGroups.get(i);

    public SocketAddress getCurrentAddress() {
                /* securityLevel= */ extractSecurityLevel(addressIndex.getCurrentEagAttributes()
        if (transports.isEmpty()) {
            }
        @Override
    this.transportFilters = transportFilters;

      public void run() {
   * method has no effect.
    this.target = target;
    });
  @Nullable
                    EquivalentAddressGroup.ATTR_LOCALITY_NAME),
            subchannelMetrics.recordConnectionAttemptFailed(/* target= */ target,
      return savedTransport;
      reconnectPolicy = null;
                /* locality= */ getAttributeOrDefault(addressIndex.getCurrentEagAttributes(),
                    NameResolver.ATTR_BACKEND_SERVICE),
    syncContext.execute(new Runnable() {
        }
      return delegate;
  abstract static class Callback {
    SocketAddress address = addressIndex.getCurrentAddress();
                  shutdownDueToUpdateTransport = null;
    /** Update to new groups, resetting the current index. */
        addressIndex = 0;
      syncContext.execute(new Runnable() {
import io.grpc.MethodDescriptor;
        state = ConnectivityStateInfo.forNonError(IDLE);

  public InternalLogId getLogId() {
                /* locality= */ getAttributeOrDefault(addressIndex.getCurrentEagAttributes(),
        scheduledExecutor);
   */
      }

  public ListenableFuture<ChannelStats> getStats() {

    syncContext.throwIfNotInThisSynchronizationContext();
            @Override
    this.channelz = channelz;
        }
      };
   * #getAddressGroups()} and {@link #toString()} access this value where they supposed to access
        @Override
      public void run() {

          callTracer.reportCallStarted();
import com.google.common.util.concurrent.ListenableFuture;
  private final InternalChannelz channelz;
        public void run() {

        protected void handleInUse() {
          callback.onNotInUse(InternalSubchannel.this);
  private volatile List<EquivalentAddressGroup> addressGroups;
      });

   * Only called after all addresses attempted and failed (TRANSIENT_FAILURE).
      // addressIndex will never be invalid

      return groupIndex < addressGroups.size();
          transports.remove(transport);
  private final SubchannelMetrics subchannelMetrics;
   *     TRANSIENT_FAILURE.
 * Licensed under the Apache License, Version 2.0 (the "License");
  /**
  private final String target;
      }
          // https://github.com/grpc/grpc-java/issues/2562
  }
        callback.onTerminated(InternalSubchannel.this);

        channelStatsFuture.set(builder.build());
    public boolean isValid() {
        channelLogger.log(ChannelLogLevel.INFO, "Terminated");
      @Override
    }
 * See the License for the specific language governing permissions and
    public void log(ChannelLogLevel level, String messageFormat, Object... args) {
            }
          return streamDelegate;
  private void scheduleBackoff(final Status status) {
      final ConnectionClientTransport transport, final boolean inUse) {
        new EndOfCurrentBackoff(),
        case NONE:
      public void run() {
          .setHttpConnectProxiedSocketAddress(proxiedAddr);
    checkListHasNoNulls(addressGroups, "addressGroups contains null entry");
    if (reconnectPolicy == null) {
  @Override
import io.grpc.InternalWithLogId;
     * Called when the subchannel's in-use state has changed to true, which means at least one
    final List<EquivalentAddressGroup> newImmutableAddressGroups =
            }
                    NameResolver.ATTR_BACKEND_SERVICE),
  private final InUseStateAggregator<ConnectionClientTransport> inUseStateAggregator =
import io.grpc.MetricRecorder;
      Preconditions.checkState(
    this.scheduledExecutor = scheduledExecutor;

    pendingTransport = transport;
  }
import java.util.ArrayList;
   * Returns the authority string associated with this Subchannel.
     * Called when the subchannel's in-use state has changed to false, which means no transport is
  private void gotoState(final ConnectivityStateInfo newState) {

     * in use.
          shutdownDueToUpdateTask.cancel();
    final ConnectionClientTransport transport;
import static io.grpc.ConnectivityState.READY;
            // Keeping track of multiple shutdown tasks adds complexity, and shouldn't generally be
    // since there may be many addresses.
 * Transports for a single {@link SocketAddress}.
      }
                /* locality= */ getAttributeOrDefault(addressIndex.getCurrentEagAttributes(),
      addressIndex = 0;
 *

    if (state.getState() != newState.getState()) {
  private ConnectionClientTransport pendingTransport;
          return "privacy_and_integrity";

  public void shutdown(final Status reason) {
  @Override
  }
import com.google.common.base.Preconditions;
  private volatile ConnectivityStateInfo state = ConnectivityStateInfo.forNonError(IDLE);
  }
    });
    private List<EquivalentAddressGroup> addressGroups;
    if (addressIndex.isAtBeginning()) {
    syncContext.throwIfNotInThisSynchronizationContext();
                    "InternalSubchannel closed pending transport due to address change"));
            } else {
                    .get(GrpcAttributes.ATTR_SECURITY_LEVEL)));
  private BackoffPolicy reconnectPolicy;
    this.syncContext = syncContext;
  public String toString() {
    private int addressIndex;
    }
