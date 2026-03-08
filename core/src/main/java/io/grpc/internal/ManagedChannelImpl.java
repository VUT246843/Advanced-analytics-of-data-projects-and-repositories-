import io.grpc.Channel;
          // createResolvingOobChannelBuilder(String target) will be deleted soon.
          .executor(executor)
        .toString();
      return delegate.isShutdown();
  @Override
    }
      this.callOptions = callOptions.withExecutor(callExecutor);
        public void run() {
    @Override
      @Override
        }
      public void run() {
      }
   * Make the channel exit idle mode, if it's in it.

  private boolean nameResolverStarted;
      ClientInterceptor interceptor = result.getInterceptor();
        } else if (defaultServiceConfig != null) {
import io.grpc.ProxyDetector;
    @Override
  }
   */
   * backoff.
      return delegate.invokeAll(tasks, timeout, unit);
  public void notifyWhenStateChanged(final ConnectivityState source, final Runnable callback) {
          exitIdleMode();
      @Override
  private final CallTracer.Factory callTracerFactory;
  private final ClientTransportFactory transportFactory;
        @Override
    // Reference must be set() from syncContext
              target,
        void onNotInUse(InternalSubchannel is) {
  private final String target;
    return terminatedLatch.await(timeout, unit);

      addressGroups = addrs;
import static io.grpc.ClientStreamTracer.NAME_RESOLUTION_DELAYED;
            .setSynchronizationContext(syncContext)
      }
    if (!lookUpServiceConfig) {
    this.nameResolverProvider = checkNotNull(nameResolverProvider, "nameResolverProvider");
      }

    @Override
        return;
  };
      public void run() {
      terminating = true;
            eag.getAttributes().toBuilder().discard(ATTR_AUTHORITY_OVERRIDE).build());
    }
        return;
    }
      onShutdown(reason);
   * A client call for a given channel that applies a given config selector when it starts.

    void onShutdownNow(Status reason) {
    @Override
  }
    syncContext.throwIfNotInThisSynchronizationContext();
        @Override
      InternalConfigSelector selector = configSelector.get();
          .setTimestampNanos(timeProvider.currentTimeNanos())
      exitIdleMode();
  //   1b delayedTransport.shutdown()
        public void run() {
      }
              }
    @Override
  /**
    this.lbHelper = lbHelper;
        new AtomicReference<>(INITIAL_PENDING_SELECTOR);

          }
      checkState(started, "not started");
    public void cancel(@Nullable String message, @Nullable Throwable cause) {
      });
      channelz.removeRootChannel(this);
        lastResolutionState = ResolutionState.SUCCESS;
  public String toString() {
    try {

import io.grpc.ManagedChannelBuilder;
      return addressGroups;
    public SynchronizationContext getSynchronizationContext() {
  private final long perRpcBufferLimit;

import java.util.concurrent.CountDownLatch;
        uncommittedRetriableStreams.remove(retriableStream);
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> tasks)
    public Attributes filterTransport(Attributes attributes) {
      syncContext.throwIfNotInThisSynchronizationContext();
      if (!lookUpServiceConfig) {
      if (newState != SHUTDOWN) {
            null)
        channelCallTracer.updateBuilder(builder);
  }
  //   2d nameResolver.shutdown()

        enterIdleMode();
    if (terminated) {
          if (pendingCalls != null) {
                hedgingPolicy,
      return delegate.submit(task);

  }
  private final int maxTraceEvents;
              re);
            for (RealChannel.PendingCall<?, ?> pendingCall : pendingCalls) {
    public ScheduledFuture<?> scheduleAtFixedRate(
            /* isHedging= */false);

    }
        children.addAll(subchannels);
        final ConnectivityState newState, final SubchannelPicker newPicker) {
    private ClientCall<ReqT, RespT> delegate;
    }
  public boolean isTerminated() {
    // TODO(zdapeng): get rid of this class and let all ChannelBuilders always provide a non-null
      this.callExecutor =
      return subchannel.getConnectedAddressAttributes();
        }
      return authority;

    if (inUseStateAggregator.anyObjectInUse(pendingCallsInUseObject, delayedTransport)) {
     * Registers a RetriableStream and return null if not shutdown, otherwise just returns the
    }
    }
      return nameResolverRegistry;
    }
      shutdownNameResolverAndLoadBalancer(false);
              "Initial Name Resolution error, using default service config");
            .setAddresses(serversOrError.getValue())
          // was scheduled.  Now since terminating == true, We should expedite the shutdown.

      this.idleTimeoutMillis = builder.idleTimeoutMillis;
  private ManagedChannelServiceConfig lastServiceConfig = EMPTY_SERVICE_CONFIG;
      }
      callExecutor.execute(new CloseInContext());
  public InternalLogId getLogId() {
              .nameResolverRegistry(nameResolverRegistry);
  // Must only be mutated from syncContext
            getCallExecutor(callOptions),
    @Override
    }
    delayedTransport.reprocess(newPicker);


      if (prevConfig == INITIAL_PENDING_SELECTOR && pendingCalls != null) {
    /**
  enum ResolutionState {
  private final RestrictedScheduledExecutor scheduledExecutor;

  private final ManagedChannelServiceConfig defaultServiceConfig;
  // switch to a ConcurrentHashMap.
  // Temporary false flag that can skip the retry code path.
  // Must be mutated and read from syncContext
      synchronized (lock) {
/*
        stopwatchSupplier.get());
  private final boolean lookUpServiceConfig;
              if (shutdown.get()) {

        channelStateManager.gotoState(SHUTDOWN);
  }
            subchannel.shutdown(SUBCHANNEL_SHUTDOWN_STATUS);


    }
        if (nameResolverStarted) {
}
      return subchannelLogger;
import io.grpc.NameResolver;
    return new ForwardingNameResolver(usedNameResolver) {

import io.grpc.SynchronizationContext;

          // shutdown() was previously called when terminating == false, thus a delayed shutdown()
    }
    @Override
            transportFactory.getScheduledExecutorService());

        ChannelStats.Builder builder = new InternalChannelz.ChannelStats.Builder();
            panic(e);
              inUseStateAggregator.updateObjectInUse(pendingCallsInUseObject, true);
      if (shutdown) {
  private final ChannelTracer channelTracer;

import io.grpc.LoadBalancerProvider;
  private final CompressorRegistry compressorRegistry;
    }
          resolutionResult.getAttributes().get(InternalConfigSelector.KEY);
      }
    @Override
  }
      return delegate.submit(task);
      //

import io.grpc.ConnectivityState;


      checkArgument(!error.isOk(), "the error status must not be OK");
              callCredentials,
  /**
import com.google.common.util.concurrent.SettableFuture;
      final class PendingCallRemoval implements Runnable {
      checkState(
            .setFullStreamDecompression(fullStreamDecompression)
                ChannelLogLevel.INFO,


    InternalSubchannel subchannel;
   * Must be accessed from syncContext.
      configSelector.set(config);
            }
              "Service config changed{0}",
import io.grpc.NameResolver.ConfigOrError;

            .setMetricRecorder(this.metricRecorder)
      }
      ManagedChannelServiceConfig config = (ManagedChannelServiceConfig) result.getConfig();
          context.detach(origContext);

        final class RetryStream<ReqT> extends RetriableStream<ReqT> {
          new ManagedInternalSubchannelCallback(),
    // subchannels and oobchannels can only be accessed from syncContext
 *     http://www.apache.org/licenses/LICENSE-2.0
      UriWrapper targetUri,
 * Licensed under the Apache License, Version 2.0 (the "License");

        ClientCall<ReqT, RespT> realCall;

        if (shutdownStatus != null) {
            if (configSelector.get() == INITIAL_PENDING_SELECTOR) {
        @Override
    final class Shutdown implements Runnable {
      nameResolverStarted = false;
/** A communication channel for making outgoing RPCs. */
    final ScheduledExecutorService delegate;
      }
      // (https://github.com/grpc/grpc-java/issues/2562).
import static com.google.common.base.Preconditions.checkNotNull;
          if (resolvedConfigSelector != null) {
    }
            targetUri, authorityOverride, nameResolverProvider, nameResolverArgs);


        shutdownNowed = true;
          .build());
      final MethodDescriptor<ReqT, RespT> method;
        return;
          if (configSelector.get() == INITIAL_PENDING_SELECTOR) {

                headers,
      }
      public void run() {
          userAgent,
        if (uncommittedRetriableStreams.isEmpty()) {
      extends ForwardingClientCall<ReqT, RespT> {
import java.util.logging.Logger;
      if (defaultServiceConfig != null) {
    return shutdown.get();
import io.grpc.LoadBalancer.SubchannelPicker;
        InternalConfigSelector configSelector, Channel channel, Executor channelExecutor,
    channelStateManager.gotoState(CONNECTING);
      CallOptions callOptions) {
 * You may obtain a copy of the License at
            channelCallTracer,
        // resolution result is immediately available at this point. Otherwise, some users'
          shutdownStatusCopy = shutdownStatus;
      nameResolver.refresh();
  @Override
                originalTransportFactory.swapChannelCredentials(channelCreds);
  private void rescheduleIdleTimer() {
              configSelector.set(null);
    @Override
            // GrpcUtil.getTransportFromPickResult().
    }
          servers,
      if (!status.isOk()) {
          channelLogger.log(
            effectiveServiceConfig.getHealthCheckingConfig();

   * return {@code false} immediately after this method returns.
    private List<EquivalentAddressGroup> stripOverrideAuthorityAttributes(


        }
      this.helper = checkNotNull(helperImpl, "helperImpl");
    }

   */
              channelLogger.log(

import io.grpc.InternalLogId;

   */

import io.grpc.ChannelLogger.ChannelLogLevel;
      updateSubchannelPicker(newPicker);
  //   2a terminating <- true
    public Future<?> submit(Runnable task) {
        // tests might observe slight behavior difference from earlier grpc versions.
      // Preserve the first panic information
      return delegate.awaitTermination(timeout, unit);
      ClientTransportFactory clientTransportFactory,
      // Release the transport factory so that it can deallocate any resources.
      if (shutdown.get()) {
        }
@ThreadSafe

      rescheduleIdleTimer();
    public void start(final SubchannelStateListener listener) {
              new FixedPortProvider(nameResolverArgs.getDefaultPort()))

      private final long callCreationTime;
    final InternalLogId subchannelLogId;
  // Must be run from syncContext
    }
            configSelector.set(null);
  private final CountDownLatch terminatedLatch = new CountDownLatch(1);
    }
    return MoreObjects.toStringHelper(this)
   * forceful, the shutdown process is still not instantaneous; {@link #isTerminated()} will likely
              : null;
        target = new URI("oob", "", "/" + authority, null, null).toString();
        if (healthCheckingConfig != null) {
  private final Executor executor;
      if (lbHelper == null) {
    public boolean isTerminated() {
    final Object lock = new Object();
      public String authority() {
     */
     * shutdown Status.
        }
  final InUseStateAggregator<Object> inUseStateAggregator = new IdleModeStateAggregator();

      channelLogger.log(ChannelLogLevel.ERROR, "PANIC! Entering TRANSIENT_FAILURE");
    }
      // mode). If (2) wins, the app will see a spurious error. We work around this by delaying
    private final class PendingCall<ReqT, RespT> extends DelayedClientCall<ReqT, RespT> {
      synchronized (lock) {
      /** Called when it's ready to create a real call and reprocess the pending call. */
      BackoffPolicy.Provider backoffPolicyProvider,
  ManagedChannelImpl(


          parsedDefaultServiceConfig.getError());
        try {

import io.grpc.DecompressorRegistry;
      ManagedChannel delegate = createResolvingOobChannelBuilder(
      @Override
      OobNameResolverProvider resolverProvider =
  @VisibleForTesting
      subchannels.add(internalSubchannel);
        executeCloseObserverInContext(observer,
  private final boolean retryEnabled;
          .setSubchannelRef(internalSubchannel)
      // Don't care

    this.loadBalancerFactory = new AutoConfiguredLoadBalancerFactory(builder.defaultLbPolicy);

          (ManagedChannelServiceConfig) parsedDefaultServiceConfig.getConfig();
    SUCCESS,
            onError(configOrError.getError());
import io.grpc.LoadBalancer.SubchannelStateListener;

    if (idleTimeoutMillis == IDLE_TIMEOUT_MILLIS_DISABLE) {
        CallOptions callOptions) {
    public void execute(Runnable command) {
      }
      rescheduleIdleTimer();
        final Metadata headers,
    }
import io.grpc.CompressorRegistry;
  }
    private final InternalConfigSelector configSelector;

    @Override
   * from syncContext.
      new Thread.UncaughtExceptionHandler() {
   * Lazily request for Executor from an executor pool.
      checkState(started, "not started");
    syncContext.execute(new ShutdownNow());

    }
    }
    final SettableFuture<ChannelStats> ret = SettableFuture.create();
    }
      // an explicit enterIdleMode() by the user. Protecting here as other locations are a bit too
              pendingCalls = new LinkedHashSet<>();
    channelz.addRootChannel(this);
    @Override
      return targetUri.toString();
          channelz,
        channelLogger.log(ChannelLogLevel.INFO, "Entering SHUTDOWN state");
    }
        lastResolutionState = ResolutionState.ERROR;
    private final Channel clientCallImplChannel = new Channel() {
  private final class UncommittedRetriableStreamsRegistry {
    }
      Status.UNAVAILABLE.withDescription("Channel shutdown invoked");
  private final ClientTransportFactory originalTransportFactory;
  private final Channel interceptorChannel;
        Context origContext = context.attach();
      realChannel.onConfigError();
  @Override

      // No new subchannel should be created after load balancer has been shutdown.
      }
    @Override
    return ret;
    }
import static io.grpc.ConnectivityState.CONNECTING;
          @Override public void sendMessage(ReqT message) {}
        ResolvingOobChannelBuilder() {
          resolutionResult.getAddressesOrError();
            return configOrError.getError();
  }
    @Override
import java.util.concurrent.Executor;
    private Executor executor;
    }
                throttle);
  // 3. All subchannels and OOB channels terminated: Channel considered terminated
      if (shutdownStatusCopy != null) {
    }
   */
  private final class SubchannelImpl extends AbstractSubchannel {
    channelLogger.log(ChannelLogLevel.DEBUG, "shutdownNow() called");
    @Override
    synchronized void release() {
      class CloseInContext extends ContextRunnable {

    @Override
    @GuardedBy("lock")
        new RestrictedScheduledExecutor(transportFactory.getScheduledExecutorService());
        super(getCallExecutor(callOptions), scheduledExecutor, callOptions.getDeadline());
        return addressAcceptanceStatus;
  @VisibleForTesting
    syncContext.execute(new PrepareToLoseNetworkRunnable());
   * Terminate the channel if termination conditions are met.
  // Only null after channel is terminated. Must be assigned from the syncContext.
    syncContext.execute(new StatsFetcher());
      List<EquivalentAddressGroup> eagsWithoutOverrideAttr = new ArrayList<>();
          lastServiceConfig = effectiveServiceConfig;
  // Run from syncContext
    // Must run in SynchronizationContext.
    @Override
      this.method = method;
    this.originalChannelCreds = builder.channelCredentials;
        }

        syncContext,



        channelLogger.log(ChannelLogLevel.INFO, "Address resolved: {0}",

    private final String authority;
        return new DefaultChannelCreds();
      // shutdown of Subchannel for a few seconds here.
import com.google.common.annotations.VisibleForTesting;
    private final ObjectPool<? extends Executor> pool;
  @Override
  private final Deadline.Ticker ticker = Deadline.getSystemTicker();
        throws InterruptedException {
  }
    public ChannelLogger getChannelLogger() {
            ChannelLogLevel.INFO, "Service config look-up disabled, using default service config");
    }
        MethodDescriptor<ReqT, RespT> method, CallOptions callOptions) {
        super.callCancelled();
          super(context);
          } catch (Throwable anotherT) {
      if (authorityOverride != null) {
    Collection<ClientStream> uncommittedRetriableStreams = new HashSet<>();
  }
    this.authorityOverride = builder.authorityOverride;
    if (!shutdown.compareAndSet(false, true)) {
  private Executor getCallExecutor(CallOptions callOptions) {
import io.grpc.Deadline;
      return channelLogger;
      if (methodInfo != null) {
          "Resolved address: {0}, config={1}",
  static final Logger logger = Logger.getLogger(ManagedChannelImpl.class.getName());
  private boolean serviceConfigUpdated = false;

              channelCreds,
  /**
          @Override public void cancel(@Nullable String message, @Nullable Throwable cause) {}
      syncContext.execute(new LoadBalancerRefreshNameResolution());
    @GuardedBy("lock")
    /**
  }
              "[" + getLogId() + "] Uncaught exception in the SynchronizationContext. Panic!",
      } else {

  // Called from syncContext
              ChannelLogLevel.INFO,
    // Always returns {@code false}, since this is only used when the startup of the call fails.
    public ManagedChannel createOobChannel(List<EquivalentAddressGroup> addressGroup,
    }
          inUseStateAggregator.updateObjectInUse(is, false);
        exitIdleMode();
    public void transportShutdown(Status s, DisconnectError e) {
          "Subchannel for " + args.getAddresses());
  static final class OobChannel extends ForwardingManagedChannel {
import io.grpc.internal.ManagedChannelImplBuilder.FixedPortProvider;
          }
    @Override
      maybeShutdownNowSubchannels();
    final class ResetConnectBackoff implements Runnable {

    }
  @Override
  private LbHelperImpl lbHelper;
          } else {
      return delegate.invokeAll(tasks);
    }
    if (lbHelper != null) {
import io.grpc.InternalChannelz;
        this.callCreationTime = ticker.nanoTime();
    } else {
      ResolvingOobChannelBuilder builder = new ResolvingOobChannelBuilder();
    @Override
  // Must be called from syncContext
        if (shutdownNowed) {
            .setCompressorRegistry(compressorRegistry);

  }
            }
    return this;
import io.grpc.MetricRecorder;
          new PickSubchannelArgsImpl(method, headers, callOptions, NOOP_PICK_DETAILS_CONSUMER);
        return;
            // through to client code using gRPC. We let them flow through here to the LB as

          @Override public void request(int numMessages) {}
        }
  // If any monitoring hook to be added later needs to get a snapshot of this Set, we could
  static final long IDLE_TIMEOUT_MILLIS_DISABLE = -1;
    idleTimer = new Rescheduler(
    }
            ClientStreamTracer[] tracers = GrpcUtil.getClientStreamTracers(
  //   1a shutdown <- true
      return false;
    }
          // TODO(zdapeng): executors should not outlive the parent channel.
      }
        return;
  private void refreshNameResolution() {
      if (executor != null) {
    public ChannelLogger getChannelLogger() {
          // TODO(creamsoup): when `serversOrError` is empty and lastResolutionStateCopy == SUCCESS
    public <T> Future<T> submit(Runnable task, T result) {
        try {
      final TimeProvider timeProvider) {
    // Reference to null if no config selector is available from resolution result
      final class RealChannelShutdown implements Runnable {
  }
      shutdownNameResolverAndLoadBalancer(false);
      @Override
            ChannelLogLevel.INFO, "Entering {0} state with picker: {1}", newState, newPicker);
        "Channel for '" + target + "'");
            GrpcUtil.replaceInappropriateControlPlaneStatus(status));
        @Override
      }

        // Any special characters in the path will be percent encoded. So this should be impossible.
  private final InternalLogId logId;
  /**
    shutdown();
        public void run() {
import io.grpc.LoadBalancer;
      this.subchannel = internalSubchannel;


      if (inUse) {
          void postCommit() {


    @Override
    this.targetUri = checkNotNull(targetUri, "targetUri");
    }
              pendingCalls = null;
    if (shutdown.get() && subchannels.isEmpty()) {
import java.util.Map;
  private final DecompressorRegistry decompressorRegistry;

        channelStateManager.gotoState(newState);

    @Override
        syncContext.execute(new PendingCallRemoval());
      return createResolvingOobChannelBuilder(target, new DefaultChannelCreds())
import java.util.concurrent.atomic.AtomicReference;
            channelLogger.log(
import com.google.common.util.concurrent.ListenableFuture;
  InternalConfigSelector getConfigSelector() {
      channelTracer.reportEvent(new ChannelTrace.Event.Builder()
import java.util.concurrent.TimeUnit;
    public <T> T invokeAny(Collection<? extends Callable<T>> tasks, long timeout, TimeUnit unit)
      final class ResolvingOobChannelBuilder
    this.metricRecorder = new MetricRecorderImpl(builder.metricSinks,
  private final ChannelStreamProvider transportProvider = new ChannelStreamProvider();
        final String target, final ChannelCredentials channelCreds,
  private void updateSubchannelPicker(SubchannelPicker newPicker) {
          syncContext.execute(new PendingCallRemoval());
          Status.INTERNAL.withDescription("Panic! This is a bug!").withCause(t))));
      for (InternalSubchannel subchannel : subchannels) {
            .setDefaultPort(builder.getDefaultPort())
            .setServiceConfigParser(serviceConfigParser)
  // Must be mutated and read from constructor or syncContext
  // a flag for doing channel tracing when flipped
import java.util.List;

            new LogExceptionRunnable(new ShutdownSubchannel()),

      ConfigOrError parsedDefaultServiceConfig =
  private final UncommittedRetriableStreamsRegistry uncommittedRetriableStreamsRegistry
            }
      resolverProvider.updateAddresses(eags);
        }
      throw new UnsupportedOperationException("Restricted: shutdownNow() is not allowed");
          "channel must have been returned from createOobChannel");
    InternalInstrumented<ChannelStats> getInstrumentedInternalSubchannel() {
    }
        return new ClientCall<ReqT, RespT>() {
          if (channelCreds instanceof DefaultChannelCreds) {
  /**
      lbHelper = null;
    syncContext.execute(new CancelIdleTimer());
              return;
      }
          lastServiceConfig = defaultServiceConfig;
          stopwatchSupplier,
      }
      });
      if (selector instanceof ServiceConfigConvertedSelector) {


  public ListenableFuture<ChannelStats> getStats() {
    }
            uncommittedRetriableStreamsRegistry.onShutdown(SHUTDOWN_STATUS);
      }
          transportFactory,


    }
            defaultServiceConfig == null ? EMPTY_SERVICE_CONFIG : defaultServiceConfig;
      syncContext.execute(new RealChannelShutdownNow());
    private final MethodDescriptor<ReqT, RespT> method;
            public void run() {
import io.grpc.NameResolverRegistry;
     * A placeholder for channel creds if user did not specify channel creds for the channel.
      if (NameResolverListener.this.helper == ManagedChannelImpl.this.lbHelper) {
      return scheduledExecutor;
        // use.
    protected void handleNotInUse() {
    @Override
      syncContext.throwIfNotInThisSynchronizationContext();
  @Override
          });
      final class ManagedInternalSubchannelCallback extends InternalSubchannel.Callback {
    @Override
      // Until LoadBalancer is shutdown, it may still create new subchannels.  We catch them
      }
        nameResolver = getNameResolver(
    this.transportFactory = new CallCredentialsApplyingTransportFactory(

          } else {
    }
import io.grpc.LoadBalancer.PickResult;
    public AbstractSubchannel createSubchannel(CreateSubchannelArgs args) {
  private final LoadBalancerProvider loadBalancerFactory;
          "invalid idleTimeoutMillis %s", builder.idleTimeoutMillis);

      getExecutor().execute(command);
  }
      if (authorityOverride != null) {
    }
          return delayedTransport.newStream(method, headers, callOptions, tracers);
      subchannelTracer = new ChannelTracer(
    public NameResolver.Args getNameResolverArgs() {
import io.grpc.ManagedChannel;
        // All callbacks are run in syncContext
          RetryStream() {
    }
    @Override
   * Also act as an Executor directly to simply run a cmd
  // Must be accessed from syncContext
      return delegate.submit(task, result);
        }
import io.grpc.ChannelCredentials;
            pendingCalls.add(pendingCall);
    }
          return;
  }
          try {

    public String toString() {
    syncContext.throwIfNotInThisSynchronizationContext();
      cancelIdleTimer(false);
  private class RealChannel extends Channel {
  }

            .setOverrideAuthority(this.authorityOverride)
        } else {
    }
    }
  private final ConnectivityStateManager channelStateManager = new ConnectivityStateManager();
  private final NameResolverRegistry nameResolverRegistry;
        }
    @Override
          CallOptions delayResolutionOption = callOptions.withOption(NAME_RESOLUTION_DELAYED,
    NameResolver resolver = targetUri.newNameResolver(provider, nameResolverArgs);
          subchannelLogId, maxTraceEvents, timeProvider.currentTimeNanos(),
import io.grpc.ClientStreamTracer;
    // same target, the new instance must have the same value.
            .setChannelLogger(channelLogger)
import io.grpc.internal.RetriableStream.Throttle;
          } else {
  private static final class RestrictedScheduledExecutor implements ScheduledExecutorService {
      @Override
          ClientTransportFactoryBuilder transportFactoryBuilder =
          if (pendingCalls == null) {
  private final ChannelLogger channelLogger;
      syncContext.throwIfNotInThisSynchronizationContext();
            @Override
      }
    }
      // channel.
          new OobNameResolverProvider(authority, addressGroup, syncContext);

import static com.google.common.base.Preconditions.checkArgument;
          return shutdownStatus;

      }
import java.util.concurrent.ScheduledExecutorService;
            if (effectiveServiceConfig.getDefaultConfigSelector() != null) {
import io.grpc.InternalWithLogId;

      }
          getCallExecutor(callOptions).execute(new Runnable() {
      delegate.execute(command);
      // when the caller of exitIdleMode() is about to use the returned loadBalancer.
    }
        checkNotNull(balancerRpcExecutorPool, "balancerRpcExecutorPool"));
                retryPolicy,
          if (configSelector.get() == INITIAL_PENDING_SELECTOR) {
            SUBCHANNEL_SHUTDOWN_DELAY_SECONDS, TimeUnit.SECONDS,
        shutdown = true;
    channelStateManager.gotoState(IDLE);
      return delegate.invokeAny(tasks);
    return realChannel.configSelector.get();
  }
      checkState(!terminating, "Channel is being terminated");

    this.originalTransportFactory = clientTransportFactory;
          .overrideAuthority(getAuthority());
        List<EquivalentAddressGroup> eags) {
        @Override
        new ExecutorHolder(checkNotNull(builder.offloadExecutorPool, "offloadExecutorPool"));
import io.grpc.ForwardingChannelBuilder2;
import io.grpc.Grpc;
   * cancelled.
      return Status.OK;
          // Override authority to keep the old behavior.
  }
    @Override
    public String getChannelTarget() {
    // nameResolver and loadBalancer are guaranteed to be non-null.  If any of them were null,

  // Must be accessed from the syncContext
        } else {
import io.grpc.internal.ClientCallImpl.ClientStreamProvider;
        }
    }
  }
        shutdownStatus = reason;
    }
        } catch (RuntimeException re) {
        void onStateChange(InternalSubchannel is, ConnectivityStateInfo newState) {
  private final Rescheduler idleTimer;
            if (swapResult == null) {
      return delegate.isTerminated();
  @VisibleForTesting
      return executor;

    @Override
  private final ChannelBufferMeter channelBufferUsed = new ChannelBufferMeter();
          backoffPolicyProvider,

  @VisibleForTesting

      }

      try {
      UriWrapper targetUri, @Nullable final String overrideAuthority,
            Context origContext = context.attach();
      }
import javax.annotation.Nullable;

  }

      logger.log(Level.WARNING, "[{0}] Failed to resolve name. status={1}",
  // Must only be mutated and read from syncContext
        } else if (serviceConfigError != null) {

        throw new AssertionError(ex);
  /**
    public boolean isReady() {
            callCredentials = null;
    public void updateOobChannelAddresses(ManagedChannel channel, EquivalentAddressGroup eag) {
    @Override
      });
  /**
      if (configSelector.get() != INITIAL_PENDING_SELECTOR) {
    final class CancelIdleTimer implements Runnable {
        ret.set(builder.build());

      enterIdleMode();
      syncContext.throwIfNotInThisSynchronizationContext();
    } else {
          logger.log(
          inUseStateAggregator.updateObjectInUse(is, true);

          pendingCall.reprocess();
            } else {
    final class ShutdownNow implements Runnable {
        targetUri, authorityOverride, nameResolverProvider, nameResolverArgs);
      // Cancel the timer now, so that a racing due timer will not put Channel on idleness
    final LbHelperImpl helper;
    if (shutdown.get() || panicMode) {
    public Status onResult2(final ResolutionResult resolutionResult) {
    public void execute(Runnable command) {
  private final String authorityOverride;
    }


    ScheduledHandle delayedShutdownTask;
    }
      final InternalSubchannel internalSubchannel = new InternalSubchannel(

    this.interceptorChannel = ClientInterceptors.intercept(channel, interceptors);

   */
      final class NameResolverErrorHandler implements Runnable {
    List<EquivalentAddressGroup> addressGroups;
        Map<String, ?> healthCheckingConfig =
    this.delayedTransport.start(delayedTransportListener);

   * {@link RealChannel}.
      if (shouldShutdownDelayedTransport) {
    if (resolver == null) {
      this.defaultServiceConfig = null;
    }
      }

  // Must be mutated from syncContext
      final PendingCall<ReqT, RespT> pendingCall = new PendingCall<>(context, method, callOptions);


  }
                public ClientTransportFactory buildClientTransportFactory() {
    }
          } else {
    @Override
import io.grpc.internal.ManagedChannelServiceConfig.ServiceConfigConvertedSelector;
        MethodDescriptor<ReqT, RespT> method, CallOptions callOptions) {
      InternalConfigSelector resolvedConfigSelector =
        }
  @Override
      }

      return;
        // start() was not successful
      Status.UNAVAILABLE.withDescription("Channel shutdownNow invoked");
      inUseStateAggregator.updateObjectInUse(delayedTransport, inUse);
    }
      if (!terminating) {
      PendingCall(
        }
import io.grpc.Attributes;
  @Override
  private static final InternalConfigSelector INITIAL_PENDING_SELECTOR =
          // TODO(zdapeng): executors should not outlive the parent channel.
      return originalChannelCreds;
            CallOptions newOptions = callOptions.withStreamTracerFactory(factory);
      lbHelper.lb.shutdown();
          callOptions.getExecutor() == null ? channelExecutor : callOptions.getExecutor();
    }
    NameResolver usedNameResolver = RetryingNameResolver.wrap(resolver, nameResolverArgs);
        delayedShutdownTask = syncContext.schedule(
        return clientCallImplChannel.newCall(method, callOptions);
        throws InterruptedException {
              syncContext.execute(new PendingCallRemoval());
          target, new DefaultChannelCreds(), nameResolverRegistry)
      final class RealChannelShutdownNow implements Runnable {
  }
    // Set when the NameResolver is initially created. When we create a new NameResolver for the
    public MetricRecorder getMetricRecorder() {
  private final Object pendingCallsInUseObject = new Object();
          public void run() {
 */
      return delegate.invokeAny(tasks, timeout, unit);
      return syncContext;
   *
    // may throw. We don't want to confuse our state, even if we enter panic mode.
    public void start(Listener<RespT> observer, Metadata headers) {
          delayedShutdownTask.cancel();
  private final InternalChannelz channelz;
        @Override
          new Object[] {getLogId(), error});
      NameResolverProvider provider, NameResolver.Args nameResolverArgs) {
    public ChannelCredentials getUnsafeChannelCredentials() {
          .build();
        for (RealChannel.PendingCall<?, ?> pendingCall : pendingCalls) {
              ticker.nanoTime() - callCreationTime);
import io.grpc.CallCredentials;
      // desirable to shutdown timely.
  static final class ConfigSelectingClientCall<ReqT, RespT>
    }
      if (lastResolutionState != ResolutionState.ERROR) {
    this.timeProvider = checkNotNull(timeProvider, "timeProvider");

      if (NameResolverListener.this.helper != ManagedChannelImpl.this.lbHelper) {
  boolean hasThrottle() {
    public Attributes getAttributes() {
    this.offloadExecutorHolder =
  private void maybeShutdownNowSubchannels() {
 *
      subchannel.updateAddresses(addrs);
    public void updateOobChannelAddresses(ManagedChannel channel,
import io.grpc.Status;
      }

      public String getServiceAuthority() {

    if (nameResolverStarted) {
        }

   */
  @VisibleForTesting
      // Ignore the case of newState == SHUTDOWN for now.
                  ChannelLogLevel.DEBUG,
      syncContext.execute(new NameResolverErrorHandler());
          }
  private final List<ClientTransportFilter> transportFilters;
      }
              inUseStateAggregator.updateObjectInUse(pendingCallsInUseObject, false);
  //   2e nameResolver <- null
      }
    final ChannelLoggerImpl subchannelLogger;
        if (terminating && delayedShutdownTask != null) {
    private final OobNameResolverProvider resolverProvider;
      }
      syncContext.execute(new RequestConnection());
      // Call LB only if it's not shutdown.  If LB is shutdown, lbHelper won't match.
        public void run() {
   */
  private boolean shutdownNowed;
    syncContext.execute(new Shutdown());
      this.delegate = checkNotNull(delegate, "delegate");

import static io.grpc.ConnectivityState.TRANSIENT_FAILURE;
    @Override
      return new OobChannel(delegate, resolverProvider);

      }
                  "Method configs in service config will be discarded due to presence of"
    maxTraceEvents = builder.maxTraceEvents;
        @Override
        }

import io.grpc.LoadBalancer.PickSubchannelArgs;
            }
          .maxTraceEvents(maxTraceEvents)

        // Otherwise, try to use the default config if available
    this.target = checkNotNull(builder.target, "target");
      ObjectPool<? extends Executor> balancerRpcExecutorPool,

      for (EquivalentAddressGroup eag : eags) {
    this.balancerRpcExecutorHolder = new ExecutorHolder(
    }
    }
        channelLogger.log(ChannelLogLevel.WARNING, "Failed to resolve name: {0}", error);

      exitIdleMode();
            builder.maxHedgedAttempts,
              "Config selector from name resolver discarded by channel settings");
            loadBalancerFactory);
        logId, builder.maxTraceEvents, timeProvider.currentTimeNanos(),
            ((ServiceConfigConvertedSelector) selector).config.getMethodConfig(method);
      }
import java.util.Collections;
      if (configSelector.get() != INITIAL_PENDING_SELECTOR) {
    public OobChannel(ManagedChannel delegate, OobNameResolverProvider resolverProvider) {
   */
              ? (ManagedChannelServiceConfig) configOrError.getConfig()
  private NameResolver nameResolver;
        @Override
        streams = new ArrayList<>(uncommittedRetriableStreams);
  public boolean awaitTermination(long timeout, TimeUnit unit) throws InterruptedException {
    protected ClientCall<ReqT, RespT> delegate() {
      return usedNameResolver;
      return;
    @Override
      @Override
      // because of address change, or because LoadBalancer is shutdown by Channel entering idle
    return this.transportProvider.throttle != null;
            if (pendingCalls.isEmpty()) {
          delegate = new ManagedChannelImplBuilder(
    this.fullStreamDecompression = builder.fullStreamDecompression;
        } else {
    NameResolverListener(LbHelperImpl helperImpl, NameResolver resolver) {
  @VisibleForTesting
            eag.getAddresses(),
    }

        stream.cancel(reason);

        delegate = interceptor.interceptCall(method, callOptions, channel);
          updateConfigSelector(null);
          refreshNameResolution();

      started = true;

    public void onResult(final ResolutionResult resolutionResult) {
    private final Executor callExecutor;
      channelStateManager.gotoState(TRANSIENT_FAILURE);
                perRpcBufferLimit,
        final Listener<RespT> observer, final Status status) {
              "Received no service config, using default service config");
    public String getAuthority() {
    }
    @Override
          transportProvider.throttle = effectiveServiceConfig.getRetryThrottling();
    public void transportReady() {

        handleErrorInSyncContext(serversOrError.getStatus());
            // This error could be an "inappropriate" control plane error that should not bleed
  private boolean terminating;

    // which are bugs.
   * Initiates a forceful shutdown in which preexisting and new calls are cancelled. Although
      return;
    @Override
          transportFactory.getScheduledExecutorService(),

      public void run() {
        protected ManagedChannelBuilder<?> delegate() {
    void shutdown() {
          observer.onClose(status, new Metadata());
  private void maybeTerminateChannel() {
          args,
  static final Status SHUTDOWN_STATUS =
        .add("target", target)
    if (lbHelper != null) {
    if (inUseStateAggregator.isInUse()) {
          ManagedChannelImpl.this.refreshNameResolution();
  static final Status SUBCHANNEL_SHUTDOWN_STATUS =
    final class DefaultChannelCreds extends ChannelCredentials {
      }
      return delegate.schedule(cmd, delay, unit);
    }
    this.userAgent = builder.userAgent;
        }
      new DelayedTransportListener();
import static io.grpc.EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE;
    NameResolverListener listener = new NameResolverListener(lbHelper, nameResolver);
        } finally {

          attrBuilder

  //   2b loadBalancer.shutdown()
  @VisibleForTesting
      return;
        if (validServiceConfig != null) {
      this.configSelector = configSelector;
    syncContext.execute(new ResetConnectBackoff());
  void exitIdleMode() {
      }
    }
    @Override
    }
      return new SubchannelChannel(
  }
        if (shutdown.get() || lbHelper == null) {
          @SuppressWarnings("unchecked")
      this.context = Context.current();
          extends ForwardingChannelBuilder2<ResolvingOobChannelBuilder> {
          channelLogger.log(
            pendingCall.reprocess();
        public Result selectConfig(PickSubchannelArgs args) {
    @Override
import io.grpc.InternalConfigSelector;
    // Must run in SynchronizationContext.
    } else {
    public <T> T invokeAny(Collection<? extends Callable<T>> tasks)
      }
  @Override
    };
    public void halfClose() {}
 *
  private ResolutionState lastResolutionState = ResolutionState.NO_RESOLUTION;
        return new ClientCallImpl<>(

  private final CallTracer channelCallTracer;
      if (channelIsActive) {
          uncommittedRetriableStreamsRegistry.onShutdownNow(SHUTDOWN_NOW_STATUS);
      }
        throws InterruptedException {
          serviceConfigParser.parseServiceConfig(builder.defaultServiceConfig);
  public ManagedChannelImpl shutdownNow() {
  private static final LoadBalancer.PickDetailsConsumer NOOP_PICK_DETAILS_CONSUMER =
   */
 * you may not use this file except in compliance with the License.
      List<EquivalentAddressGroup> servers = serversOrError.getValue();
    NO_RESOLUTION,

        maybeShutdownNowSubchannels();
      }
  }
        void onTerminated(InternalSubchannel is) {
    syncContext.throwIfNotInThisSynchronizationContext();
    public void updateAddresses(List<EquivalentAddressGroup> addrs) {
import java.util.Collection;
        }
    }
    public NameResolverRegistry getNameResolverRegistry() {
        nameResolver = null;
              transportFactory = swapResult.transportFactory;
      // Workaround timer scheduled while in idle mode. This can happen from handleNotInUse() after
  @VisibleForTesting
    @Override
      Context context = Context.current();
          realChannel.updateConfigSelector(effectiveServiceConfig.getDefaultConfigSelector());
      }
          }
      // TODO(zhangkun83): consider a better approach

        transportFactory.getScheduledExecutorService(),
        }
            stripOverrideAuthorityAttributes(args.getAddresses());

    }

      return new SubchannelImpl(args);
          delayedShutdownTask = null;
    this.retryEnabled = builder.retryEnabled;
  }
      transportFactory.close();

    this.backoffPolicyProvider = backoffPolicyProvider;
    @Override
          //  lbNeedAddress is not deterministic
          resolutionResult.getAttributes());
import java.util.Set;
            realChannel.updateConfigSelector(effectiveServiceConfig.getDefaultConfigSelector());
    ScParser serviceConfigParser =

    }
import io.grpc.MethodDescriptor;
    }

    public Object getInternalSubchannel() {
  private final Set<InternalSubchannel> subchannels = new HashSet<>(16, .75f);
        return newClientCall(method, callOptions);
    public ScheduledFuture<?> schedule(Runnable cmd, long delay, TimeUnit unit) {
            .setLoadBalancingPolicyConfig(effectiveServiceConfig.getLoadBalancingConfig());
 * limitations under the License.
  private final ManagedClientTransport.Listener delayedTransportListener =
            .setAttributes(attributes)
      executor = this.executor;
    if (shutdownNowed) {
    private <ReqT, RespT> ClientCall<ReqT, RespT> newClientCall(
  static final Status SHUTDOWN_NOW_STATUS =
            method,
          }
      return subchannel;
    public void transportInUse(final boolean inUse) {
      Supplier<Stopwatch> stopwatchSupplier,
  private final long idleTimeoutMillis;
    @Override
          serviceConfigUpdated = true;
        delayedTransport.shutdown(reason);
    private final Channel channel;
   * Initiates an orderly shutdown in which preexisting calls continue but new calls are immediately

import io.grpc.ConnectivityStateInfo;

      return args.getAttributes();
      if (configSelector.get() == INITIAL_PENDING_SELECTOR) {
import com.google.common.base.Stopwatch;
  private final class DelayedTransportListener implements ManagedClientTransport.Listener {
    final class StatsFetcher implements Runnable {
                uncommittedRetriableStreamsRegistry.onShutdown(SHUTDOWN_STATUS);
    } finally {
      }
final class ManagedChannelImpl extends ManagedChannel implements

        return Status.OK;
    public void start(Listener<Object> responseListener, Metadata headers) {}
        new ScParser(
        return;
        @Override
 * Unless required by applicable law or agreed to in writing, software
      return delegate.schedule(callable, delay, unit);
  @Nullable
    }
              .build();
      boolean shouldShutdownDelayedTransport = false;
        }
    @Override
    syncContext.execute(new NotifyStateChanged());
    }
    }
      @Override
        public void run() {
            .setDecompressorRegistry(decompressorRegistry)
    if (builder.defaultServiceConfig != null) {
    Status add(RetriableStream<?> retriableStream) {
          effectiveServiceConfig = defaultServiceConfig;
        delegate = (ClientCall<ReqT, RespT>) NOOP_CALL;


  public String authority() {
    delayedTransport.reprocess(null);
        return;

    // TODO(creamsoup) prevent main channel to shutdown if oob channel is not terminated
        for (InternalSubchannel subchannel : subchannels) {
    this.nameResolver = getNameResolver(
    }
      if (delegate != null) {
    public ManagedChannelBuilder<?> createResolvingOobChannelBuilder(String target) {
      }
    @Override
    public <V> ScheduledFuture<V> schedule(Callable<V> callable, long delay, TimeUnit unit) {
    synchronized Executor getExecutor() {
      Status status = result.getStatus();
        final CallOptions callOptions,
  //

            pendingCalls.remove(PendingCall.this);
      channel = builder.binlog.wrapChannel(channel);
  }
    }
    ERROR
        ResolvedAddresses.Builder resolvedAddresses = ResolvedAddresses.newBuilder()
   * <p>Must be called from syncContext
        .add("logId", logId.getId())
            servers);
    }
  // reprocess() must be run from syncContext
      }
  void panic(final Throwable t) {
      if (subchannel == null) {
              "[" + getLogId() + "] Unexpected exception from parsing service config",
    return interceptorChannel.authority();
    }
    public <ReqT, RespT> ClientCall<ReqT, RespT> newCall(
        @Override
          @Override public void halfClose() {}
      @Override
        final class ShutdownSubchannel implements Runnable {
        cancelIdleTimer(/* permanent= */ true);

    return interceptorChannel.newCall(method, callOptions);
        }
        final HedgingPolicy hedgingPolicy = methodInfo == null ? null : methodInfo.hedgingPolicy;
      terminated = true;
    private RestrictedScheduledExecutor(ScheduledExecutorService delegate) {
    @Deprecated
            transportProvider,
    if (builder.binlog != null) {
import io.grpc.StatusOr;
      channelz.addSubchannel(internalSubchannel);
              e);
      }
    }

          callTracerFactory.create(),
      }
      // subtle to change rapidly to resolve the channel panic. See #8714
        public void run() {


      // here.
  @Override
          maybeTerminateChannel();

    this.decompressorRegistry = checkNotNull(builder.decompressorRegistry, "decompressorRegistry");
   * We delegate to this channel, so that we can have interceptors as necessary. If there aren't
  // Called from syncContext
        return serversOrError.getStatus();
    builder.copyAllNameResolverCustomArgsTo(nameResolverArgsBuilder);
  private final class LbHelperImpl extends LoadBalancer.Helper {
            terminated ? null : transportFactory.getScheduledExecutorService(),
    channelLogger = new ChannelLoggerImpl(channelTracer, timeProvider);
    boolean started;
    }

    public ClientStream newStream(
      checkState(started, "not started");
    void updateConfigSelector(@Nullable InternalConfigSelector config) {
      balancerRpcExecutorHolder.release();
    this.lookUpServiceConfig = builder.lookUpServiceConfig;
            .setProxyDetector(proxyDetector)
          .setDescription("Child Subchannel started")
  // used for channel tracing when value changed
  private boolean panicMode;
        if (shutdown.get()) {
          checkState(listener != null, "listener is null");
    }
        List<EquivalentAddressGroup> eag) {

  private final BackoffPolicy.Provider backoffPolicyProvider;
        shutdown = true;
   * A registry that prevents channel shutdown from killing existing retry attempts that are in

      InternalConfigSelector prevConfig = configSelector.get();
            }
  @VisibleForTesting
import com.google.errorprone.annotations.concurrent.GuardedBy;

  }
import io.grpc.internal.RetriableStream.ChannelBufferMeter;
    }
    }
    }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
            effectiveAttrs.toBuilder().discard(InternalConfigSelector.KEY);
    return savedChannelState;
  private void cancelIdleTimer(boolean permanent) {
                }
    final class ChannelCallTracerFactory implements CallTracer.Factory {
                channelBufferLimit,
  @VisibleForTesting

    // transport to be holding some we need to exit idle mode to give these calls a chance to
          .offloadExecutor(offloadExecutorHolder.getExecutor())
          }

      return subchannel;
      if (executor == null) {
          updateConfigSelector(defaultServiceConfig.getDefaultConfigSelector());
          new AtomicReference<InternalConfigSelector>(null));

                newOptions, newHeaders, previousAttempts, isTransparentRetry, isHedgedStream);

    //     channel creds.
        builder.setSubchannels(children);
    this.channelz = checkNotNull(builder.channelz);
      return this;
  private final ExecutorHolder offloadExecutorHolder;
    @Override
      InternalConfigSelector.Result result = configSelector.selectConfig(args);
        public void run() {
    private CallOptions callOptions;
            try {
          listener.onSubchannelState(newState);
      // Call LB only if it's not shutdown.  If LB is shutdown, lbHelper won't match.


          subchannel.resetConnectBackoff();
      // newStream() being called on it, and 2) its Subchannel is shut down by LoadBalancer (e.g.,
    // be processed.
import io.grpc.ClientInterceptors;
    channelCallTracer = callTracerFactory.create();
      if (selector == null) {
        // started RPCs.
          @Override
      }
        EquivalentAddressGroup eagWithoutOverrideAttr = new EquivalentAddressGroup(
          callTracerFactory.create(),
      if (ManagedChannelImpl.this.nameResolver != resolver) {
        return null;

        throws InterruptedException, ExecutionException, TimeoutException {


      checkState(!started, "already started");

        throws InterruptedException, ExecutionException {

        effectiveServiceConfig =
            transportFactory = originalTransportFactory;
  private final class ChannelStreamProvider implements ClientStreamProvider {
      if (LbHelperImpl.this != lbHelper || panicMode) {
    }
      @Override
    Status shutdownStatus;

    this.delayedTransport = new DelayedClientTransport(this.executor, this.syncContext);

      this.args = args;
    public Channel asChannel() {
    }
        // retriable streams, which may be in backoff and not using any transport, are already
    // did not cancel idleModeTimer, or enterIdle() ran while shutdown or in idle, all of
    this.logId = InternalLogId.allocate("Channel", target);
            retryEnabled,
    public ManagedChannel createOobChannel(EquivalentAddressGroup addressGroup, String authority) {
   */
        Attributes.Builder attrBuilder =
  }

    @SuppressWarnings("ReferenceEquality")
            logger.log(
    shutdownNameResolverAndLoadBalancer(true);
        }
      checkState(!shutdown, "already shutdown");

          final ClientTransportFactory transportFactory;
      syncContext.throwIfNotInThisSynchronizationContext();
      checkState(nameResolverStarted, "nameResolver is not started");
        }

              ChannelLogLevel.INFO,
      // exitIdleMode() may be called outside of inUseStateAggregator.handleNotInUse() while
        this.method = method;
        }
      public void run() {

    }
        channelLogger.log(
  /**
      // It's not appropriate to report SHUTDOWN state from lb.
        @Override
        }
      ConfigOrError configOrError = resolutionResult.getServiceConfig();
                @Override
import io.grpc.CallOptions;
    @Override
      serviceConfigUpdated = true;
        List<InternalWithLogId> children = new ArrayList<>();
      // Add a delay to shutdown to deal with the race between 1) a transport being picked and
package io.grpc.internal;
    this.nameResolverArgs = nameResolverArgsBuilder.build();
    channelTracer = new ChannelTracer(
            effectiveServiceConfig = lastServiceConfig;
      this.resolver = checkNotNull(resolver, "resolver");
          }
      this.idleTimeoutMillis = builder.idleTimeoutMillis;

  private final RealChannel realChannel;
import io.grpc.InternalChannelz.ChannelStats;

          MethodDescriptor<RequestT, ResponseT> method, CallOptions callOptions) {
    }
        if (defaultServiceConfig != null) {
                Level.SEVERE, "[" + getLogId() + "] Uncaught exception while panicking", anotherT);
      }
      // isInUse() == false, in which case we still need to schedule the timer.
  @VisibleForTesting
      }
    channelLogger.log(ChannelLogLevel.DEBUG, "shutdown() called");
      MethodInfo methodInfo = config.getMethodConfig(method);
            builder.maxRetryAttempts,

        if (shutdownStatus != null) {
      checkArgument(
    }
          if (pendingCalls != null) {
          callOptions = callOptions.withOption(MethodInfo.KEY, methodInfo);
import io.grpc.ClientCall;

      }
    // either the idleModeTimer ran twice without exiting the idle mode, or the task in shutdown()

import io.grpc.ChannelLogger;

      }

        @Override
    realChannel.shutdown();
   */
            responseListener.onClose(SHUTDOWN_STATUS, new Metadata());
        }
      checkNotNull(newState, "newState");
import java.util.concurrent.ExecutionException;
   * Called from syncContext.
    public List<Runnable> shutdownNow() {
            .setScheduledExecutorService(scheduledExecutor)
    // If the inUseStateAggregator still considers pending calls to be queued up or the delayed
      addressGroups = args.getAddresses();
          ClientStream newSubstream(
          subchannelTracer,
    }
          }
              >= ManagedChannelImplBuilder.IDLE_MODE_MIN_TIMEOUT_MILLIS,
  }
      void reprocess() {
        uncommittedRetriableStreams.add(retriableStream);
    // it's worthwhile to look for a lock-free approach.
import io.grpc.internal.ManagedChannelServiceConfig.MethodInfo;
        } finally {
      // There is no need to reschedule the idle timer here. If the channel isn't shut down, either
          @Override
    }
    @Override
  }
      syncContext.execute(new Runnable() {
      synchronized (lock) {
    public void updateBalancingState(
              ChannelLogLevel.INFO,
    }
      ManagedChannelServiceConfig effectiveServiceConfig;
          subchannelLogId,
 * distributed under the License is distributed on an "AS IS" BASIS,
        List<EquivalentAddressGroup> eagsWithoutOverrideAttr =
  // Must be called from syncContext
      ManagedChannelServiceConfig validServiceConfig =
        new IdleModeTimer(),
    private void handleErrorInSyncContext(Status error) {
    return logId;
          CallCredentials callCredentials;
        return newClientCall(method, callOptions);
    }
    // Delay setting lbHelper until fully initialized, since loadBalancerFactory is user code and
      terminatedLatch.countDown();
      public void run() {
      throw new IllegalArgumentException("cannot create a NameResolver for " + targetUri);
          transportFactory.getScheduledExecutorService(),
import com.google.common.base.Supplier;
      channelLogger.log(ChannelLogLevel.INFO, "Terminated");
          lbHelper.getMetricRecorder());
        cancelIdleTimer(/* permanent= */ false);
      @Override
import io.grpc.ForwardingClientCall;

    public void shutdown() {
    @Override

import java.util.logging.Level;
      channelLogger.log(
    final class NotifyStateChanged implements Runnable {
  private final MetricRecorder metricRecorder;
          subchannels.remove(is);
import io.grpc.Metadata;
    }
    public boolean isShutdown() {
    @Override
    realChannel.shutdownNow();
      }
  //     * LoadBalancer will shutdown subchannels and OOB channels
      if (originalChannelCreds == null) {
      final Context context;
    }
        Runnable command, long initialDelay, long delay, TimeUnit unit) {
      return attributes;
          .disableRetry()
    this.stopwatchSupplier = checkNotNull(stopwatchSupplier, "stopwatchSupplier");
        final Context context) {
    void onConfigError() {
          .userAgent(userAgent);
    }
    return executor;
    return this;
  private final ObjectPool<? extends Executor> executorPool;
        String authority) {
      this.resolverProvider = checkNotNull(resolverProvider, "resolverProvider");
import java.util.HashSet;
  // null when channel is in idle mode.  Must be assigned from syncContext.
    public void run() {
        }
    ConfigSelectingClientCall(
          logger.log(

  // Shutdown states.
   * A ResolutionState indicates the status of last name resolution.

      checkNotNull(channelCreds, "channelCreds");
  private final ChannelCredentials originalChannelCreds;
      if (interceptor != null) {
    }

    if (nameResolver != null) {
    panicMode = true;
      Status shutdownStatusCopy = null;
      executorPool.returnObject(executor);
        Runnable toRun = setCall(realCall);
      } else {
            SwapChannelCredentialsResult swapResult =
  /**
        builder.setTarget(target).setState(channelStateManager.getState());
          }
  @Nullable
  public ManagedChannelImpl shutdown() {
      checkNotNull(args, "args");
      checkState(shutdown.get(), "Channel must have been shut down");
  boolean isInPanicMode() {
    }
          public void start(Listener<RespT> responseListener, Metadata headers) {

import io.grpc.internal.ManagedChannelImplBuilder.ClientTransportFactoryBuilder;
    }
      helper.lb.handleNameResolutionError(error);
      return createResolvingOobChannelBuilder(target, channelCreds, nameResolverRegistry);
    }
            // we later check for these error codes when investigating pick results in
                getCallExecutor(callOptions),
  // Called from syncContext
      this.authority =  checkNotNull(authority, "authority");
    };
  }

        // Apply Default Service Config if initial name resolution fails.
        executor = checkNotNull(pool.getObject(), "%s.getObject()", executor);
          "Default config is invalid: %s",
import java.util.LinkedHashSet;
          realCall = newClientCall(method, delayResolutionOption);
  private final Supplier<Stopwatch> stopwatchSupplier;
   */

  private class IdleModeTimer implements Runnable {
    if (panicMode) {

      }
        callOptions = callOptions.withOption(MethodInfo.KEY, methodInfo);
        @Override
  private void shutdownNameResolverAndLoadBalancer(boolean channelIsActive) {
      checkState(!terminated, "Channel is terminated");
  }

        final String target, final ChannelCredentials channelCreds) {
      }

      return delegate;
  public boolean isShutdown() {
   * Creates a new outgoing call on the channel.
          }
    }
      final class LoadBalancerRefreshNameResolution implements Runnable {
    @Override
        public void uncaughtException(Thread t, Throwable e) {
    @Nullable
    idleTimer.reschedule(idleTimeoutMillis, TimeUnit.MILLISECONDS);
        };
      }
import io.grpc.EquivalentAddressGroup;
                "Fallback to error due to invalid first service config without default config");
            return uncommittedRetriableStreamsRegistry.add(this);
    }
    }
          context.detach(previous);
        delayedTransport.shutdown(shutdownStatusCopy);

  private final ExecutorHolder balancerRpcExecutorHolder;
      nameResolver.shutdown();
      }
      }


                channelBufferUsed,
      @Override
          // Because retriable transport is long-lived, we take this opportunity to down-size the
    @Override
  @Nullable
  // Must be accessed from the syncContext.
      throw new UnsupportedOperationException("Restricted: shutdown() is not allowed");


    }
          return;
    if (requestConnection && savedChannelState == IDLE) {
  private static final ManagedChannelServiceConfig EMPTY_SERVICE_CONFIG =

        }
      // the delayed transport or a real transport will go in-use and cancel the idle timer.
      cancelIdleTimer(/* permanent= */ true);
    private final AtomicReference<InternalConfigSelector> configSelector =
        // Try to use config if returned from name resolver
      }


        delegate.cancel(message, cause);
  // Must be accessed from syncContext
    }
        }
      checkNotNull(newPicker, "newPicker");
    @Override
   * Force name resolution refresh to happen immediately. Must be run
  private void enterIdleMode() {

          selector, clientCallImplChannel, executor, method, callOptions);
            if (pendingCalls == null) {
        if (methodInfo != null) {
            .setNameResolverRegistry(builder.nameResolverRegistry);
    //       RetryingNameResolver directly and this step can be removed.
      ManagedChannelServiceConfig.empty();
  public ConnectivityState getState(boolean requestConnection) {
    this.callTracerFactory = new ChannelCallTracerFactory();
        }
          ChannelLogLevel.DEBUG,
            }
              toRun.run();
  private final UriWrapper targetUri;
  }
    this.nameResolverRegistry = builder.nameResolverRegistry;
  // Must be run from syncContext
    this.executorPool = checkNotNull(builder.executorPool, "executorPool");
    @Override
        try {

    @Override
   * any interceptors and the {@link io.grpc.BinaryLog} is {@code null} then this will just be a
    @Override
      } else {
      return;
    }
 * See the License for the specific language governing permissions and
              .set(LoadBalancer.ATTR_HEALTH_CHECKING_CONFIG, healthCheckingConfig)
            uncommittedRetriableStreamsRegistry.remove(this);


import java.net.URI;
      // However, that would make debugging less clear, as we use the target to identify the
      } else {
    }

  }
          }
        @Override
          .setSeverity(ChannelTrace.Event.Severity.CT_INFO)
              transportFactoryBuilder,
        MetricInstrumentRegistry.getDefaultRegistry());
    return panicMode;
        @Override
        }
    @Override

    @Override

  public void resetConnectBackoff() {
  }
    idleTimer.cancel(permanent);
 *
    public void transportTerminated() {
      if (shutdown) {
    this.compressorRegistry = checkNotNull(builder.compressorRegistry, "compressorRegistry");


        final MethodDescriptor<?, ?> method,
        }
  private final NameResolver.Args nameResolverArgs;
    @Override
      return metricRecorder;
  @Override
  // Always run from syncContext
        return this;
          configOrError != null && configOrError.getConfig() != null
    }
      }
        if (!effectiveServiceConfig.equals(lastServiceConfig)) {
    @Override
          .proxyDetector(nameResolverArgs.getProxyDetector())
          }
    this.scheduledExecutor =
    }
  private static final ClientCall<Object, Object> NOOP_CALL = new ClientCall<Object, Object>() {
import io.grpc.LoadBalancer.ResolvedAddresses;
      updateSubchannelPicker(new LoadBalancer.FixedResultPicker(PickResult.withDrop(
              boolean isTransparentRetry, boolean isHedgedStream) {
            super(
    @Override
        NameResolverRegistry nameResolverRegistry) {
            }
          }
          Status prestart() {
      return createOobChannel(Collections.singletonList(addressGroup), authority);
    realChannel = new RealChannel(nameResolver.getServiceAuthority());
  }

          //  and lbNeedAddress, it shouldn't call the handleServiceConfigUpdate. But,
    boolean shutdown;
        }
  }
              pendingCall.cancel("Channel is forcefully shutdown", null);
  private final NameResolverProvider nameResolverProvider;
          return;

          builder.idleTimeoutMillis
        delegate = channel.newCall(method, callOptions);

        MethodInfo methodInfo =
        final ManagedChannelBuilder<?> delegate;
              Metadata newHeaders, ClientStreamTracer.Factory factory, int previousAttempts,
import io.grpc.ClientInterceptor;
          shouldShutdownDelayedTransport = true;
      updateOobChannelAddresses(channel, Collections.singletonList(eag));
        }
      subchannelLogId = InternalLogId.allocate("Subchannel", /*details=*/ authority());
      public CallTracer create() {
import io.grpc.MetricInstrumentRegistry;
      }
      syncContext.throwIfNotInThisSynchronizationContext();
    public List<EquivalentAddressGroup> getAllAddresses() {
      Status serviceConfigError = configOrError != null ? configOrError.getError() : null;
      realChannel.updateConfigSelector(null);
                      + "config-selector");
      };
      public ChannelCredentials withoutBearerTokens() {
            lbHelper.lb.requestConnection();
  // Must be mutated from syncContext

      // We could use a hard-coded target, as the name resolver won't actually use this string.
    public Attributes getConnectedAddressAttributes() {

    channelLogger.log(ChannelLogLevel.INFO, "Entering IDLE state");
    private ManagedChannelBuilder<?> createResolvingOobChannelBuilder(
              Level.WARNING,
    if (channelIsActive) {
      }

    public void sendMessage(Object message) {}
          syncContext,
    }
        return overrideAuthority;
        // It's possible to be in idle mode while inUseStateAggregator is in-use, if one of the
  /** The timeout before entering idle mode. */
    @Override
    // TODO(zdapeng) register the channel as a subchannel of the parent channel in channelz.

    }
    @Override
    public void cancel(String message, Throwable cause) {}
          }
        @Override
    volatile Throttle throttle;
      nameResolverRegistry.register(resolverProvider);
    lbHelper.lb = loadBalancerFactory.newLoadBalancer(lbHelper);
    @Override
        channelTracer.updateBuilder(builder);
import javax.annotation.concurrent.ThreadSafe;
                (MethodDescriptor<ReqT, ?>) method,

      }
    if (builder.idleTimeoutMillis == IDLE_TIMEOUT_MILLIS_DISABLE) {
        }
        }
      super(delegate);
        ClientStreamTracer[] tracers = GrpcUtil.getClientStreamTracers(
        }
        Status addressAcceptanceStatus = helper.lb.acceptResolvedAddresses(
  //   2c loadBalancer <- null
              Level.SEVERE,
      this.transportProvider.throttle = this.defaultServiceConfig.getRetryThrottling();
      StatusOr<List<EquivalentAddressGroup>> serversOrError =
      final CallOptions callOptions;
        return;
      List<ClientInterceptor> interceptors,
          if (lbHelper != null) {

import io.grpc.InternalChannelz.ChannelTrace;
        channelStateManager.notifyWhenStateChanged(callback, executor, source);
      } else {
              effectiveServiceConfig == EMPTY_SERVICE_CONFIG ? " to empty" : "");
    @Override
        }
      subchannelLogger = new ChannelLoggerImpl(subchannelTracer, timeProvider);
  @VisibleForTesting
import com.google.common.base.MoreObjects;
    }
      new InternalConfigSelector() {
    Executor executor = callOptions.getExecutor();
import io.grpc.InternalInstrumented;
      @Override
    public void requestConnection() {

  /**
        // Keep the delayedTransport open until there is no more uncommitted streams, b/c those
    @SuppressWarnings("unchecked")
      syncContext.throwIfNotInThisSynchronizationContext();
    this.perRpcBufferLimit = builder.perRpcBufferLimit;
    public ScheduledExecutorService getScheduledExecutorService() {
      }
    return terminated;
      NameResolverProvider nameResolverProvider,
      checkState(!terminating, "Channel is being terminated");
      if (!retryEnabled) {
        }
    public void shutdown() {

          }


    }
        if (toRun == null) {
  @Nullable private final String userAgent;
  static final long SUBCHANNEL_SHUTDOWN_DELAY_SECONDS = 5;
  @Nullable
      }
  // Must be mutated and read from constructor or syncContext
    void remove(RetriableStream<?> retriableStream) {
        return new CallTracer(timeProvider);
      checkState(shutdown.get(), "Channel must have been shut down");

        Collection<? extends Callable<T>> tasks, long timeout, TimeUnit unit)
              ChannelLogLevel.INFO,
        if (uncommittedRetriableStreams.isEmpty()) {
  @Nullable
        public void run() {
          transportFilters, target,
  }
          effectiveServiceConfig = validServiceConfig;
  private Collection<RealChannel.PendingCall<?, ?>> pendingCalls;
    final NameResolver resolver;

    ConnectivityState savedChannelState = channelStateManager.getState();
  }

      // When terminating == true, no more real streams will be created. It's safe and also
    }
import io.grpc.NameResolverProvider;
  @Override
  @Override
      final class RequestConnection implements Runnable {
      syncContext.execute(() -> onResult2(resolutionResult));
        this.context = context;
        }
import io.grpc.LoadBalancer.CreateSubchannelArgs;
          if (!serviceConfigUpdated) {
    public ManagedChannelBuilder<?> createResolvingOobChannelBuilder(
        // subchannels is in use. But we should never be in idle mode when delayed transport is in
      String target;
    final ChannelTracer subchannelTracer;
      NameResolverRegistry nameResolverRegistry = new NameResolverRegistry();
  private final class IdleModeStateAggregator extends InUseStateAggregator<Object> {
          channelLogger.log(
      return subchannelLogId.toString();
    // TODO: After a transition period, all NameResolver implementations that need retry should use
        MethodDescriptor<ReqT, RespT> method,
      }

    }
    }
      public <RequestT, ResponseT> ClientCall<RequestT, ResponseT> newCall(
      public void run() {
          effectiveServiceConfig = EMPTY_SERVICE_CONFIG;
        addrs = stripOverrideAuthorityAttributes(addrs);
      subchannel.shutdown(SHUTDOWN_STATUS);

              new ClientTransportFactoryBuilder() {
      }
        eagsWithoutOverrideAttr.add(eagWithoutOverrideAttr);
    @Override
      for (ClientStream stream : streams) {

          exitIdleMode();

import static com.google.common.base.Preconditions.checkState;


        realChannel.updateConfigSelector(effectiveServiceConfig.getDefaultConfigSelector());
    }
  }
      subchannel.obtainActiveTransport();
      syncContext.throwIfNotInThisSynchronizationContext();
        return clientCallImplChannel.newCall(method, callOptions);
      }
      // No need to call channelStateManager since we are already in SHUTDOWN state.
    @Override
      Collection<ClientStream> streams;
        }



    public boolean awaitTermination(long timeout, TimeUnit unit)
      return nameResolverArgs;
    public <T> List<Future<T>> invokeAll(
    nameResolver.start(listener);
      }
      return ManagedChannelImpl.this.authority();
      PickSubchannelArgs args =
        subchannel.shutdownNow(SHUTDOWN_NOW_STATUS);
    if (executor == null) {
    }
              "Service config from name resolver discarded by channel settings");
          throw new IllegalStateException("Resolution is pending");
      syncContext.throwIfNotInThisSynchronizationContext();
  private final DelayedClientTransport delayedTransport;
      checkState(started, "Subchannel is not started");
    ExecutorHolder(ObjectPool<? extends Executor> executorPool) {
        clientTransportFactory, builder.callCredentials, this.offloadExecutorHolder);
    void shutdownNow() {
    void onShutdown(Status reason) {
  public void enterIdle() {
     */
    }
    this.channelBufferLimit = builder.retryBufferSize;
    public void refreshNameResolution() {
        return new RetryStream<>();
  final SynchronizationContext syncContext = new SynchronizationContext(
    }
          channelz.removeSubchannel(is);
      }
          return;
            callOptions, headers, 0, /* isTransparentRetry= */ false,
    @Override
    // TODO(zdapeng): This means we would acquire a lock for each new retry-able stream,

    public ScheduledFuture<?> scheduleWithFixedDelay(

      checkState(started, "not started");
    private final Context context;
          uncommittedRetriableStreams = new HashSet<>();
      Attributes effectiveAttrs = resolutionResult.getAttributes();
      synchronized (lock) {
      syncContext.execute(new Runnable() {
import io.grpc.SynchronizationContext.ScheduledHandle;
                transportFactory.getScheduledExecutorService(),
              context.detach(origContext);
          .idleTimeout(Integer.MAX_VALUE, TimeUnit.SECONDS)
      new LoadBalancer.PickDetailsConsumer() {};
import io.grpc.internal.ClientTransportFactory.SwapChannelCredentialsResult;
    this.executor = checkNotNull(executorPool.getObject(), "executor");
      protected void callCancelled() {
        Runnable command, long initialDelay, long period, TimeUnit unit) {

      @Override
          channelLogger.log(ChannelLogLevel.ERROR,
      syncContext.execute(new RealChannelShutdown());
import java.util.ArrayList;

  // Must be run from syncContext
    final CreateSubchannelArgs args;
  }
    }
    }
          realChannel.updateConfigSelector(null);
    protected void handleInUse() {

      if (!serversOrError.hasValue()) {
    public void request(int numMessages) {}
    public String authority() {

import io.grpc.NameResolver.ResolutionResult;
  // 1. shutdown(): stop accepting new calls from applications
  final class NameResolverListener extends NameResolver.Listener2 {
          // Will fall through to the subchannel.shutdown() at the end.

        args = args.toBuilder().setAddresses(eagsWithoutOverrideAttr).build();
          authority(),
    @Override
      ManagedChannelImplBuilder builder,
        void onInUse(InternalSubchannel is) {
    private RealChannel(String authority) {
        final RetryPolicy retryPolicy = methodInfo == null ? null : methodInfo.retryPolicy;
    }
    ProxyDetector proxyDetector =
  private final TimeProvider timeProvider;
  @Override
  private final long channelBufferLimit;
    @Override
      return builder
    SubchannelImpl(CreateSubchannelArgs args) {
      delayedTransport.shutdownNow(reason);
import static io.grpc.ConnectivityState.SHUTDOWN;
          parsedDefaultServiceConfig.getError() == null,
  
import static io.grpc.ConnectivityState.IDLE;
      Status.UNAVAILABLE.withDescription("Subchannel shutdown invoked");
  static NameResolver getNameResolver(
  // One instance per channel.
import java.util.concurrent.Future;
    public <T> Future<T> submit(Callable<T> task) {
  static final class ExecutorHolder implements Executor {
      if (lastResolutionState != ResolutionState.SUCCESS) {
            callOptions,
import java.util.concurrent.Callable;
import io.grpc.Context;
  /*
    @Override
  private volatile boolean terminated;
          @Override
import java.util.concurrent.TimeoutException;
          Context context, MethodDescriptor<ReqT, RespT> method, CallOptions callOptions) {
        channelLogger.log(
  }
    }
              };
      offloadExecutorHolder.release();
        }
          subchannelLogger,

          @Override
    private void executeCloseObserverInContext(
  // Channel's shutdown process:
import java.util.concurrent.ScheduledFuture;
        executor = pool.returnObject(executor);

    @Override
      return pendingCall;
          .executor(balancerRpcExecutorHolder.getExecutor())
    }
        MethodInfo methodInfo = callOptions.getOption(MethodInfo.KEY);
              delegate = Grpc.newChannelBuilder(target, channelCreds);
      return Collections.unmodifiableList(eagsWithoutOverrideAttr);
      }
    InternalInstrumented<ChannelStats> {
          channelLogger.log(
    LoadBalancer lb;
      if (shutdown.get()) {
  }
      maybeTerminateChannel();
      }
      }
        return authority;
    public void updateAddresses(List<EquivalentAddressGroup> eags) {
        // Return a failing ClientCall.
          subchannel, balancerRpcExecutorHolder.getExecutor(),
      } catch (URISyntaxException ex) {
          handleErrorInSyncContext(error);
              return delayedTransport.newStream(method, newHeaders, newOptions, tracers);
  }

        if (resolvedConfigSelector != null) {
      return delegate.scheduleAtFixedRate(command, initialDelay, period, unit);
 * Copyright 2016 The gRPC Authors
    final class PrepareToLoseNetworkRunnable implements Runnable {
        this.callOptions = callOptions;
      = new UncommittedRetriableStreamsRegistry();
    @Override

    }

  private boolean fullStreamDecompression;
        Attributes attributes = attrBuilder.build();
    @Override
    @Override
        if (validServiceConfig != null) {
                  return transportFactory;
  public <ReqT, RespT> ClientCall<ReqT, RespT> newCall(MethodDescriptor<ReqT, RespT> method,
            realChannel.updateConfigSelector(resolvedConfigSelector);
            }
  // 2. delayedTransport terminated: stop stream-creation functionality
  /**
      checkArgument(channel instanceof OobChannel,
    LbHelperImpl lbHelper = new LbHelperImpl();
      }
   */
        public void runInContext() {
    nameResolverStarted = true;
              callCredentials = swapResult.callCredentials;
      this.pool = checkNotNull(executorPool, "executorPool");

      }
          }
    this.transportFilters = new ArrayList<>(builder.transportFilters);

        Context previous = context.attach();
            // First DNS lookup has invalid service config, and cannot fall back to default
      return delegate.scheduleWithFixedDelay(command, initialDelay, delay, unit);
  /**

        builder.proxyDetector != null ? builder.proxyDetector : GrpcUtil.DEFAULT_PROXY_DETECTOR;
import java.net.URISyntaxException;

      ((OobChannel) channel).updateAddresses(eag);
        // This is an optimization for the case (typically with InProcessTransport) when name
    public void onError(final Status error) {
            } finally {
    }
          return delegate;
import java.util.concurrent.atomic.AtomicBoolean;

      checkState(lbHelper != null, "lbHelper is null");
          return;

      this.channel = channel;
        }
  private final AtomicBoolean shutdown = new AtomicBoolean(false);
      return new ConfigSelectingClientCall<>(
    NameResolver.Args.Builder nameResolverArgsBuilder = NameResolver.Args.newBuilder()
      delegate.start(observer, headers);
      this.defaultServiceConfig =
          // hashmap.
    @Override
    if (overrideAuthority == null) {
        CloseInContext() {
    channelLogger.log(ChannelLogLevel.INFO, "Exiting idle mode");
          @Override
    @Override
  @VisibleForTesting
            .setOffloadExecutor(this.offloadExecutorHolder)
            resolvedAddresses.build());
import io.grpc.ClientTransportFilter;
    // We wrap the name resolver in a RetryingNameResolver to give it the ability to retry failures.
    Channel channel = realChannel;
    }
        } else {
