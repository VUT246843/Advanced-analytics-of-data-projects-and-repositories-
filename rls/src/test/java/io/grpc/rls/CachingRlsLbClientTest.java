 * distributed under the License is distributed on an "AS IS" BASIS,
        RlsProtoData.RouteLookupRequestKey.create(ImmutableMap.<String, String>of());
import io.grpc.Status;
                  }
    List<ChildPolicyWrapper> policyWrappers = new ArrayList<>();

            CallOptions.DEFAULT,
    InOrder inOrder = inOrder(helper);
      this.scheduledExecutorService =
        CachingRlsLbClient.newBuilder()
import io.grpc.ChannelLogger;


    return pickerCaptor.getValue().pickSubchannel(

        }
      }
    gaugeBatchCallback.accept(mockBatchRecorder);
          .start();
    // try to get invalid
      Metadata headers) {
    assertThat(pickResult.getStatus().isOk()).isTrue();
    assertSame(policyWrappers.get(2), childPolicy);
                ExtraKeys.create("server", "service-key", "method-key"),
            .setResolvedAddressesFactory(resolvedAddressFactory)
                "header-rls-data-value")));

        .recordLongGauge(argThat(new LongGaugeInstrumentArgumentMatcher("grpc.lb.rls.cache_size")),

    assertThat(rlsServerImpl.routeLookupReason).isEqualTo(
    public int getPriority() {
    RlsProtoData.RouteLookupRequestKey routeLookupRequestKey =
    // valid channel



    public void routeLookup(final io.grpc.lookup.v1.RouteLookupRequest request,
    }
        "server", "bigtable.googleapis.com", "service-key", "foo", "method-key", "bar"));
import io.grpc.rls.RlsProtoData.GrpcKeyBuilder.Name;
    private boolean nextResult = false;

    assertThat(pickResult.getSubchannel().toString())
            CallOptions.DEFAULT,
                ImmutableList.of("primary.cloudbigtable.googleapis.com", "target2", "target3"),
    fakeBackoffProvider.nextPolicy = createBackoffPolicy(100, TimeUnit.MILLISECONDS);
    }
            RouteLookupResponse.create(ImmutableList.of("target"), "header2")));
import static org.junit.Assert.assertNotNull;
    assertThat(pickResult3.getSubchannel().toString())
            TestMethodDescriptors.voidMethod().toBuilder()
    try {

      policyWrappers.add(resp.getChildPolicyWrapper(target));
    }
            headers,
      return nextResult;
                "bar"));


  public void setUpMockMetricRecorder() {
    assertThat(rlsChannelServiceConfig).isEqualTo(routeLookupChannelServiceConfig);
            "On client shut down, RlsLoadBalancer must shut down with all its child loadbalancers.")
  private final FakeThrottler fakeThrottler = new FakeThrottler();
    synchronized (channelStateListener) {
    InOrder inOrder = inOrder(evictionListener);
        CachingRlsLbClient.newBuilder()
        .verify(evictionListener)
    setUpRlsLbClient();
    // entries. RLS control plane state transitioning to READY should reset both back-offs but
    assertSame(policyWrappers.get(0), childPolicy);
        .isEqualTo(pickResult.getSubchannel().toString());
import static org.mockito.ArgumentMatchers.argThat;
      final InProcessChannelBuilder builder =
    assertThat(resp.isPending()).isTrue();

    verify(mockMetricRecorder).registerBatchCallback(gaugeBatchCallbackCaptor.capture(),
  private static RouteLookupConfig getRouteLookupConfig() {
        argThat(new LongGaugeInstrumentArgumentMatcher("grpc.lb.rls.cache_entries")), eq(0L),
    CachedRouteLookupResponse errorResp = getInSyncContext(invalidRouteLookupRequestKey);
    this.rlsLbClient =
        }
    fakeThrottler.nextResult = true;
  private final FakeBackoffProvider fakeBackoffProvider = new FakeBackoffProvider();
    RlsProtoData.RouteLookupRequestKey routeLookupRequestKey =
      // In test we don't do any authentication.
            routeLookupRequestKey2,
    resp = getInSyncContext(invalidRouteLookupRequestKey);
            GrpcKeyBuilder.create(
            routeLookupRequestKey,
  }
    }
    resp = getInSyncContext(routeLookupRequestKey);

    fakeBackoffProvider.nextPolicy = createBackoffPolicy(20, TimeUnit.MILLISECONDS);

    // existing cache expired
        .updateBalancingState(eq(ConnectivityState.READY), pickerCaptor.capture());
        fakeHelper.server.shutdownNow(); // Forceful shutdown if graceful timeout expires
    // move backoff further back to only test error behavior
            "server", "bigtable.googleapis.com", "service-key", "service1",
      assertThat(pickResult.getStatus().getDescription()).isEqualTo("fallback not available");
    fakeClock.forwardTime(SERVER_LATENCY_MILLIS, TimeUnit.MILLISECONDS);

                  } else {
        ImmutableMap.of(
                "header-rls-data-value")));
              ConnectivityState.CONNECTING, ConnectivityState.CONNECTING);
            .setThrottler(fakeThrottler)
    assertThat(pickResult3.getSubchannel()).isNotNull();
    }
    assertThat(stateCaptor.getAllValues())


    ChildPolicyWrapper childPolicy = resp.getChildPolicyWrapper();
    assertThat(new HashSet<>(pickerCaptor.getAllValues())).hasSize(1);
  }
        }
import java.util.concurrent.ScheduledExecutorService;
    private void setLookupTable(Map<RlsProtoData.RouteLookupRequestKey,
    public StaticFixedDelayRlsServerImpl(
                  public PickResult pickSubchannel(PickSubchannelArgs args) {
                    ImmutableList.of(ImmutableMap.of("pick_first", ImmutableMap.of())),
            .setEvictionListener(evictionListener)
    rlsLbClient =
import io.grpc.LoadBalancer.PickDetailsConsumer;
    CachedRouteLookupResponse resp = getInSyncContext(routeLookupRequestKey);
    CachedRouteLookupResponse resp = getInSyncContext(routeLookupRequestKey);

    @Override
        new PickSubchannelArgsImpl(
      extends RouteLookupServiceGrpc.RouteLookupServiceImplBase {
        .containsExactly(ConnectivityState.TRANSIENT_FAILURE, ConnectivityState.CONNECTING,
          ArgumentCaptor.forClass(ConnectivityState.class);
    RlsProtoData.RouteLookupRequestKey routeLookupRequestKey =
    resp = getInSyncContext(routeLookupRequestKey);
    assertThat(pickResult.getSubchannel()).isNotNull();
  }
    PickResult pickResult2 = getPickResultForCreate(pickerCaptor, headers);
    inOrder.verify(helper)
        ImmutableMap.of();

        RlsProtoData.RouteLookupRequestKey.create(
import static org.mockito.Mockito.when;
        .updateBalancingState(eq(ConnectivityState.READY), pickerCaptor.capture());
import io.grpc.Server;
    @Override
            RouteLookupResponse.create(
    PickResult pickResult = getPickResultForCreate(pickerCaptor, headers);
    assertThat(stateCaptor.getAllValues())
  @Test
    setUpRlsLbClient();
    @Override
                    return PickResult.withError(

      new SynchronizationContext(new UncaughtExceptionHandler() {


    RlsProtoData.RouteLookupRequestKey routeLookupRequestKey =
import java.util.concurrent.ExecutionException;
  @Before
  private final Helper helper =
    rlsServerImpl.setLookupTable(
    // move backoff further back to only test error behavior
                public void run() {
import io.grpc.rls.LruCache.EvictionListener;
                });
    assertThat(resp.isPending()).isTrue();
  public final GrpcCleanupRule grpcCleanupRule = new GrpcCleanupRule();
                    "childPolicy",
import java.util.concurrent.atomic.AtomicBoolean;

    InOrder inOrder = inOrder(helper);
        RlsProtoData.RouteLookupRequestKey.create(
    // valid channel
    inOrder.verify(helper, times(3))
    setState(policyWrappers.get(1), ConnectivityState.READY);
    ChildPolicyWrapper childPolicyWrapper = resp.getChildPolicyWrapper();

  @Test
            .setHelper(helper)

      this.responseDelayNano = responseDelayNano;
    setUpRlsLbClient();
  public final MockitoRule mocks = MockitoJUnit.rule();
        public void uncaughtException(Thread t, Throwable e) {
import java.util.concurrent.ExecutorService;
    // Gets error again and backed off again
import io.grpc.internal.FakeClock;

import io.grpc.rls.RlsProtoData.ExtraKeys;
    CachedRouteLookupResponse resp = getInSyncContext(routeLookupRequestKey);
    assertThat(isSuccess.get()).isTrue();
    private final long responseDelayNano;
    // valid channel
@RunWith(JUnit4.class)
        ImmutableMap.of(
    rlsServerImpl.setLookupTable(

    @Override
                        mock(Subchannel.class, config.get("target").toString()));
      numUnthrottled = 0;
      return nextPolicy;
   * A load balancer that immediately goes to READY when using the rls response target and
    assertThat(rlsChannelOverriddenAuthority).isEqualTo("bigtable.googleapis.com:443");
  /**
                    responseObserver.onNext(RESPONSE_CONVERTER.convert(response));
      loadBalancers.add(loadBalancer);
    private final String instrumentName;
    inOrder.verify(mockBatchRecorder).recordLongGauge(

import io.grpc.internal.GrpcUtil;
        @Override
    }
import io.grpc.rls.CachingRlsLbClient.CachedRouteLookupResponse;
    assertThat(resp.hasData()).isTrue();
    inOrder.verifyNoMoreInteractions();
        new PickSubchannelArgsImpl(
    fakeBackoffProvider.nextPolicy = createBackoffPolicy(20, TimeUnit.MILLISECONDS);
    childPolicy = resp.getChildPolicyWrapper();
    setState(policyWrappers.get(1), ConnectivityState.CONNECTING);
import io.grpc.rls.LruCache.EvictionType;
    final ObjectPool<? extends Executor> defaultExecutorPool =

    public BackoffPolicy get() {
import com.google.common.util.concurrent.SettableFuture;
import io.grpc.testing.TestMethodDescriptors;
      throws ExecutionException, InterruptedException, TimeoutException {
  private void setState(ChildPolicyWrapper policyWrapper, ConnectivityState newState) {

    fakeClock.forwardTime(SERVER_LATENCY_MILLIS, TimeUnit.MILLISECONDS);
import java.io.IOException;

    // request2 has same target, it should reuse childPolicyWrapper
          .addService(rlsServerImpl)
    assertSame(policyWrappers.get(0), childPolicy);

    // Backoff time expiry
        RlsProtoData.RouteLookupRequestKey.create(
      @Override
    assertThat(errorResp.isPending()).isTrue();
      return true;
      return "channelTarget";
      }
  private Map<String, ?> rlsChannelServiceConfig;
import java.util.List;
        @Override
  public void tearDown() throws Exception {
  }

    assertThat(pickResult.getSubchannel()).isNotNull();
import org.junit.runner.RunWith;
  public void get_throttledTwice_usesSameBackoffpolicy() throws Exception {


    ManagedChannel oobChannel;
            routeLookupRequestKey,
    public ConfigOrError parseLoadBalancingPolicyConfig(
      assertThat(new HashSet<>(pickerCaptor.getAllValues())).hasSize(1);
    inOrder.verify(helper, times(3))
import org.junit.Test;
    rlsServerImpl.setLookupTable(

            ImmutableMap.of(
import java.util.Set;
  }

    fakeClock.forwardTime(5, TimeUnit.MINUTES);
    RlsProtoData.RouteLookupRequestKey invalidRouteLookupRequestKey =
  private EvictionListener<RlsProtoData.RouteLookupRequestKey, CacheEntry> evictionListener;
    resp = getInSyncContext(routeLookupRequestKey);
                ImmutableList.of("primary.cloudbigtable.googleapis.com"),
import io.grpc.rls.LbPolicyConfiguration.ChildLoadBalancingPolicy;
    fakeClock.forwardTime(ROUTE_LOOKUP_CONFIG.maxAgeInNanos(), TimeUnit.NANOSECONDS);
      public void run() {
                    return PickResult.withSubchannel(
    public int getNumThrottled() {
    // Set to states: TRANSIENT_FAILURE, CONNECTING, READY



        RlsProtoData.RouteLookupRequestKey.create(

    // Set to states: null, READY, null

    // Channel goes to IDLE state from the shutdown listener handling.
import static org.mockito.Mockito.mock;
    inOrder
import io.grpc.Metadata;
    assertThat(childPolicyWrapper.getTarget()).isEqualTo("target");
    assertThat(resp.hasData()).isTrue();
    assertThat(resp.isPending()).isTrue();

        .updateBalancingState(stateCaptor.capture(), pickerCaptor.capture());
    assertThat(resp2.getHeaderData()).isEqualTo("header2");
            helper.updateBalancingState(
                .build(),
    // Set to states: TRANSIENT_FAILURE, TRANSIENT_FAILURE, READY
        .grpcKeybuilders(ImmutableList.of(
import io.grpc.EquivalentAddressGroup;

import org.mockito.ArgumentCaptor;

    }
  private final FakeHelper fakeHelper = new FakeHelper();
public class CachingRlsLbClientTest {
      throw new UnsupportedOperationException();
      };
            .setFullMethodName("doesn/exists")
    assertThat(adaptiveThrottler.requestStat.get(time)).isEqualTo(2L);

    childPolicy = resp.getChildPolicyWrapper();
          return builder;
  }
    long time = fakeClock.getTicker().read();

import io.grpc.ConnectivityState;
        }
  private static final class TestLoadBalancerProvider extends LoadBalancerProvider {
    setUpRlsLbClient();
            .setEvictionListener(evictionListener)
                  if (response == null) {
            .setHelper(helper)
        RESPONSE_CONVERTER = new RouteLookupResponseConverter().reverse();
      }
  @Test
      LoadBalancer loadBalancer = new LoadBalancer() {
            "server", "bigtable.googleapis.com", "service-key", "foo", "method-key", "bar"));
        ImmutableMap.of(
import io.grpc.testing.GrpcCleanupRule;
  public void get_updatesLbState() throws Exception {
    assertThat(resp.hasData()).isTrue();
          }
    // Method /doesn/exists will use fallback child balancer and fail immediately.
                "header-rls-data-value")));
import com.google.common.collect.ImmutableList;
    assertThat(resp.hasError()).isTrue();
          rlsChannelServiceConfig = serviceConfig;
                "grpclb",
    public void updateBalancingState(
    fakeClock.forwardTime(SERVER_LATENCY_MILLIS, TimeUnit.MILLISECONDS);
    assertThat(rlsChannelState[0]).isEqualTo(ConnectivityState.TRANSIENT_FAILURE);
      } else {
    // Channel is still READY because the subchannel for method /service1/create is still READY.
import io.grpc.rls.RlsProtoConverters.RouteLookupResponseConverter;

import org.junit.runners.JUnit4;

            .setLbPolicyConfig(lbPolicyConfiguration)

    public void resetCounts() {
  public void get_withAdaptiveThrottler() throws Exception {
    return responseSettableFuture.get(5, TimeUnit.SECONDS);
import static org.mockito.AdditionalAnswers.delegatesTo;
    childPolicy = resp.getChildPolicyWrapper();
    ArgumentCaptor<ConnectivityState> stateCaptor =
            "server", "bigtable.googleapis.com", "service-key", "service1",
    }
              new Runnable() {
    public MetricRecorder getMetricRecorder() {
    PickSubchannelArgsImpl invalidArgs = getInvalidArgs(headers);
    assertThat(resp.hasData()).isTrue();
import java.util.HashSet;
import io.grpc.Attributes;
        rlsChannelState[0] = fakeHelper.oobChannel.getState(false);

   * immediately fails when using the fallback target.

        Map<String, ?> rawLoadBalancingPolicyConfig) {

        any(), any());
    assertThat(errorResp.hasError()).isTrue();
                ImmutableList.of("primary.cloudbigtable.googleapis.com"),
    fakeClock.forwardTime(10, TimeUnit.MILLISECONDS);

    assertSame(policyWrappers.get(0), childPolicy);
            ImmutableMap.of(
            "server", "bigtable.googleapis.com", "service-key", "foo", "method-key", "bar"));
  @Rule
    };
  }
      if (throttled) {
  public void get_noError_lifeCycle() throws Exception {
    fakeThrottler.nextResult = false;
          return this;
                  }
import io.grpc.MetricRecorder.BatchRecorder;
    setState(policyWrappers.get(0), ConnectivityState.READY);
        .lookupService("service1")
        RlsProtoData.RouteLookupRequestKey.create(ImmutableMap.of());
            routeLookupRequestKey,
  }
                    "service1"))));
    assertThat(getInSyncContext(routeLookupRequestKey3).isPending()).isTrue();
        @Override
  private static class LongGaugeInstrumentArgumentMatcher implements
      Metadata headers = new Metadata();

  public void get_errorResponseTwice_usesSameBackoffPolicy() throws Exception {
                              REQUEST_CONVERTER.convert(request).keyMap()));
                });

    // Make a request that will populate the cache with an entry
        io.grpc.lookup.v1.RouteLookupRequest.Reason.REASON_MISS);
  public void rls_withCustomRlsChannelServiceConfig() throws Exception {
        @Override
    // Set to states: null, CONNECTING, READY
          Map<?, ?> config = (Map<?, ?>) resolvedAddresses.getLoadBalancingPolicyConfig();

    ArgumentCaptor<SubchannelPicker> pickerCaptor = ArgumentCaptor.forClass(SubchannelPicker.class);
          @Override
                ImmutableList.of(Name.create("service1", "create")),
      return syncContext;
            ImmutableList.of(ImmutableMap.of(
    assertThat(rlsChannelState[0]).isEqualTo(ConnectivityState.READY);
      rlsLbClient.close();
    fakeClock.forwardTime(10, TimeUnit.MILLISECONDS);
      new LbPolicyConfiguration(ROUTE_LOOKUP_CONFIG, null, childLbPolicy);
    CachedRouteLookupResponse resp = getInSyncContext(routeLookupRequestKey);
    // server response
  private static BackoffPolicy createBackoffPolicy(final long delay, final TimeUnit unit) {
  private static final RouteLookupConfig ROUTE_LOOKUP_CONFIG = getRouteLookupConfig();
    rlsServerImpl.setLookupTable(
    // Verify the correct cache gauge values when requested at this point.
        ImmutableMap.of(
import io.grpc.rls.LbPolicyConfiguration.ChildPolicyWrapper;

    assertThat(resp.isPending()).isTrue();
import io.grpc.LoadBalancer;


        "server", "bigtable.googleapis.com", "service-key", "foo2", "method-key", "bar"));
    public ChannelLogger getChannelLogger() {


    PickResult pickResult3 = getPickResultForCreate(pickerCaptor, headers);
    resp = getInSyncContext(routeLookupRequestKey);
          .updateBalancingState(stateCaptor.capture(), pickerCaptor.capture());
    @Override
                          RlsProtoData.RouteLookupRequestKey.create(
    private BackoffPolicy nextPolicy = createBackoffPolicy(100, TimeUnit.MILLISECONDS);
    assertThat(resp.hasData()).isFalse();
  }
    assertSame(policyWrappers.get(1), childPolicy);
    syncContext.execute(new Runnable() {
    }

    }
    public ScheduledExecutorService getScheduledExecutorService() {
    if (rlsLbClient != null) {
    assertThat(resp.hasError()).isTrue();
    fakeClock.forwardTime(SERVER_LATENCY_MILLIS, TimeUnit.MILLISECONDS);
      isSuccess.set(true);
      @Override
    assertThat(resp.isPending()).isTrue();
    }
    rlsServerImpl.routeLookupReason = null;
          delegate().defaultServiceConfig(serviceConfig);
    PickResult pickResult = getPickResultForCreate(pickerCaptor, headers);
 * Copyright 2020 The gRPC Authors
    public boolean isAvailable() {
import io.grpc.ManagedChannelBuilder;

    fakeBackoffProvider.nextPolicy = createBackoffPolicy(10, TimeUnit.MILLISECONDS);

    fakeHelper.createServerAndRegister("service1");


        new BackoffPolicy() {

            ImmutableMap.of("server", "bigtable.googleapis.com", "service-key", "foo", "method-key",

  }
        @Override

    }
            "server", "bigtable.googleapis.com", "service-key", "foo", "method-key", "bar"));
    childPolicy = resp.getChildPolicyWrapper();
            RouteLookupResponse.create(
import static org.junit.Assert.assertSame;
      this.instrumentName = instrumentName;
      assertThat(stateCaptor.getAllValues())
    fakeClock.forwardTime(SERVER_LATENCY_MILLIS, TimeUnit.MILLISECONDS);
    verify(helper, times(5)).updateBalancingState(stateCaptor.capture(), pickerCaptor.capture());
 *     http://www.apache.org/licenses/LICENSE-2.0
import static org.mockito.ArgumentMatchers.eq;
                "method-key", "create"));
                "server", "bigtable.googleapis.com", "service-key", "foo", "method-key", "bar"));
        ImmutableMap.of(
                    responseObserver.onError(new RuntimeException("not found"));
    assertThat(rlsServerImpl.routeLookupReason).isEqualTo(
    rlsServerImpl.routeLookupReason = null;

        numThrottled++;

      PickResult pickResult = getPickResultForCreate(pickerCaptor, headers);
    @Override
  @Mock
          TimeUnit.MILLISECONDS.toNanos(SERVER_LATENCY_MILLIS),
      ScheduledFuture<?> unused =
  @Test
    inOrder.verify(helper)
          ArgumentCaptor.forClass(SubchannelPicker.class);
      }
import io.grpc.SynchronizationContext;
            TestMethodDescriptors.voidMethod().toBuilder().setFullMethodName("service1/create")
            ImmutableMap.of(
    // initial request
    assertThat(resp.hasError()).isTrue();
  private static final class FakeBackoffProvider implements BackoffPolicy.Provider {
    private static final Converter<io.grpc.lookup.v1.RouteLookupRequest, RouteLookupRequest>
  }
    assertSame(policyWrappers.get(0), childPolicy);
    RlsProtoData.RouteLookupRequestKey routeLookupRequestKey =
    assertThat(pickResult.getStatus().getCode()).isEqualTo(Code.UNAVAILABLE);
    assertThat(resp.hasData()).isTrue();
    assertThat(pickResult.getStatus().getCode()).isEqualTo(Status.Code.UNAVAILABLE);
          .containsExactly(ConnectivityState.TRANSIENT_FAILURE, ConnectivityState.CONNECTING,

    assertThat(resp.isPending()).isTrue();
            .setBackoffProvider(fakeBackoffProvider)
      try {
import java.util.concurrent.TimeoutException;
    fakeThrottler.nextResult = false;
  @Test
        REQUEST_CONVERTER = new RlsProtoConverters.RouteLookupRequestConverter();

        SettableFuture.create();
    PickSubchannelArgsImpl invalidArgs = new PickSubchannelArgsImpl(
import io.grpc.NameResolver.ConfigOrError;
        .containsExactly(ConnectivityState.TRANSIENT_FAILURE, ConnectivityState.CONNECTING,
      return new ChannelCredentials() {
            .setBackoffProvider(fakeBackoffProvider)
    }
        .maxAgeInNanos(TimeUnit.SECONDS.toNanos(300))
    }
      }
                  RouteLookupResponse response =

  private SocketAddress socketAddress;
            ImmutableMap.of(
            "server", "bigtable.googleapis.com", "service-key", "foo", "method-key", "bar"));
    resp = getInSyncContext(routeLookupRequestKey3);
    errorResp = getInSyncContext(invalidRouteLookupRequestKey);

        RouteLookupResponse.create(ImmutableList.of("target"), "header")));
    assertThat(resp2.hasData()).isTrue();
    }

      return mock(ChannelLogger.class);
    fakeBackoffProvider.nextPolicy = createBackoffPolicy(10, TimeUnit.MILLISECONDS);
    // The below provider should not get used, so the back off time will still be set to 10ms.
      return 0;
    });
        .defaultTarget(DEFAULT_TARGET)
    @Override
    CachedRouteLookupResponse resp = getInSyncContext(routeLookupRequestKey);
            ImmutableMap.of(
      this.lookupTable = checkNotNull(lookupTable, "lookupTable");
      return null;
        CachingRlsLbClient.newBuilder()
    policyWrapper.getHelper().updateBalancingState(newState, policyWrapper.getPicker());
    resp = getInSyncContext(routeLookupRequestKey);
    assertThat(headers.get(RLS_DATA_KEY)).isEqualTo("header-rls-data-value");
            routeLookupRequestKey,
import io.grpc.internal.SharedResourcePool;
    ArgumentCaptor<SubchannelPicker> pickerCaptor = ArgumentCaptor.forClass(SubchannelPicker.class);
    rlsLbClient.close();
                    NameMatcher.create("user", ImmutableList.of("User", "Parent")),
package io.grpc.rls;
    return RouteLookupConfig.builder()
    InOrder inOrder = inOrder(helper);
        channelStateListener);
import io.grpc.rls.CachingRlsLbClient.CacheEntry;
    assertWithMessage(
    final SettableFuture<CachedRouteLookupResponse> responseSettableFuture =


            "server", "bigtable.googleapis.com", "service-key", "foo3", "method-key", "bar"));
    assertThat(resp.hasData()).isTrue();
        .staleAgeInNanos(TimeUnit.SECONDS.toNanos(240))
            .setRequestsPadding(1)
        ImmutableMap.of(
                    "serviceName",
            .build();
    verify(mockGaugeRegistration).close();
              }, responseDelayNano, TimeUnit.NANOSECONDS);
        public ChannelCredentials withoutBearerTokens() {
    // Assert that Rls LB policy picker was updated which picks the fallback target
        RlsProtoData.RouteLookupRequestKey.create(
            eq(0L), any(), any());
    checkArgument(delay > 0, "delay should be positive");
          if (DEFAULT_TARGET.equals(config.get("target"))) {
import org.mockito.junit.MockitoRule;
 * See the License for the specific language governing permissions and
import io.grpc.CallOptions;
import org.mockito.Captor;
            RouteLookupResponse.create(ImmutableList.of("target"), "header"),
          notify();
    setState(policyWrappers.get(2), ConnectivityState.READY);


        numUnthrottled++;
                    NameMatcher.create("id", ImmutableList.of("X-Google-Id"))),
import org.junit.Before;
    public ChannelCredentials getUnsafeChannelCredentials() {
    @Override
            .setThrottler(adaptiveThrottler)
    // server responses
    }
  @Test
      mock(Helper.class, delegatesTo(fakeHelper));


    }
    assertThat(resp.isPending()).isTrue();
    private static final Converter<RouteLookupResponse, io.grpc.lookup.v1.RouteLookupResponse>
  public void backoffTimerEnd_updatesPicker() throws Exception {
        RlsProtoData.RouteLookupRequestKey.create(
    ArgumentCaptor<ConnectivityState> stateCaptor =
    assertThat(pickResult.getStatus().getDescription()).contains("fallback not available");

    ArgumentCaptor<SubchannelPicker> pickerCaptor = ArgumentCaptor.forClass(SubchannelPicker.class);
import io.grpc.stub.StreamObserver;
    assertThat(fakeThrottler.getNumThrottled()).isEqualTo(0);

    assertThat(resp2.isPending()).isTrue();
            RouteLookupResponse.create(
                            Status.UNAVAILABLE.withDescription("fallback not available"));
    // Set to states: null, CONNECTING, null
        RlsProtoData.RouteLookupRequestKey.create(ImmutableMap.of(
 * you may not use this file except in compliance with the License.
    setState(policyWrappers.get(2), ConnectivityState.READY);
            .build();
  private final ResolvedAddressFactory resolvedAddressFactory =
    resp = getInSyncContext(routeLookupRequestKey);

        public CleaningChannelBuilder overrideAuthority(String authority) {
    InOrder inOrder = inOrder(mockBatchRecorder);
        headers,
import io.grpc.Status.Code;
import static com.google.common.base.Preconditions.checkNotNull;
      grpcCleanupRule.register(server);
  public void metricGauges() throws ExecutionException, InterruptedException, TimeoutException {

            .setTicker(fakeClock.getTicker())
    // Backoff time expiry
    // try to get invalid
    // Method /doesn/exists will use fallback child balancer and fail immediately.

          public long nextBackoffNanos() {
    CachedRouteLookupResponse resp = getInSyncContext(routeLookupRequestKey);
        RlsProtoData.RouteLookupRequestKey.create(ImmutableMap.<String, String>of());
    rlsServerImpl.setLookupTable(
    inOrder.verify(helper, times(3))
          oobChannel = super.build();
    fakeClock.forwardTime(SERVER_LATENCY_MILLIS, TimeUnit.MILLISECONDS);
    assertThat(resp.hasError()).isTrue();

import io.grpc.rls.RlsProtoData.RouteLookupRequest;
    when(mockMetricRecorder.registerBatchCallback(any(), any())).thenReturn(mockGaugeRegistration);
    // server responses
        io.grpc.lookup.v1.RouteLookupRequest.Reason.REASON_STALE);
        io.grpc.lookup.v1.RouteLookupRequest.Reason.REASON_MISS);
    inOrder.verifyNoMoreInteractions();

        public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
            .setLbPolicyConfig(lbPolicyConfiguration)
    RlsProtoData.RouteLookupRequestKey routeLookupRequestKey3 =
    assertThat(adaptiveThrottler.throttledStat.get(time)).isEqualTo(1L);

    fakeClock.forwardTime(SERVER_LATENCY_MILLIS, TimeUnit.MILLISECONDS);
  @Captor
    assertThat(pickResult.getStatus().getCode()).isEqualTo(Code.UNAVAILABLE);
    CachedRouteLookupResponse resp = getInSyncContext(routeLookupRequestKey);

  private static final class FakeThrottler implements Throttler {
    gaugeBatchCallback.accept(mockBatchRecorder);
    setState(policyWrappers.get(0), ConnectivityState.TRANSIENT_FAILURE);
  }
    assertThat(childPolicyWrapper.getPicker()).isNotInstanceOf(RlsPicker.class);
import com.google.common.base.Converter;
    fakeClock.forwardTime(10, TimeUnit.MILLISECONDS);
  }
    private final ScheduledExecutorService scheduledExecutorService;
  private static PickResult getPickResultForCreate(ArgumentCaptor<SubchannelPicker> pickerCaptor,
  @Mock
        SharedResourcePool.forResource(GrpcUtil.SHARED_CHANNEL_EXECUTOR);
    }
    fakeThrottler.resetCounts();
    assertThat(resp.isPending()).isTrue();
            ImmutableMap.of(
            routeLookupRequestKey,
    assertThat(pickResult.getStatus().getDescription()).contains("fallback not available");
      });
            .setTicker(fakeClock.getTicker())
            ConnectivityState.CONNECTING);
    @Override
    assertThat(pickResult.getStatus().isOk()).isTrue();
    assertThat(resp2.getChildPolicyWrapper()).isEqualTo(resp.getChildPolicyWrapper());
                  }
  @Mock
  }
      ArgumentCaptor<SubchannelPicker> pickerCaptor =

/*

            .setTicker(fakeClock.getTicker())
    checkNotNull(unit, "unit");
            .setThrottler(fakeThrottler)

    AtomicBoolean isSuccess = new AtomicBoolean(false);
          loadBalancers.remove(this);
                ConnectivityState.TRANSIENT_FAILURE,
        @Override
    // cache hit for staled entry
    }
    }
        String target, ChannelCredentials creds) {

          } else {
        throw new RuntimeException("cannot create server: " + target, e);
          }
            RouteLookupResponse.create(ImmutableList.of("target"), "header")));
            .setHistorySeconds(1)
import static org.mockito.Mockito.times;
        long responseDelayNano, ScheduledExecutorService scheduledExecutorService) {
    @Override

                      lookupTable.get(
    public int getNumUnthrottled() {
    rlsServerImpl.setLookupTable(
    CachedRouteLookupResponse resp = getInSyncContext(routeLookupRequestKey);
          return this;
        .verify(evictionListener)


            helper.updateBalancingState(

    setUpRlsLbClient();
  }
    fakeClock.forwardTime(SERVER_LATENCY_MILLIS, TimeUnit.MILLISECONDS);
                  @Override
    }

    assertThat(rlsServerImpl.routeLookupReason).isEqualTo(
    public LoadBalancer newLoadBalancer(final Helper helper) {
import java.util.concurrent.Executor;
  @Test
            .setResolvedAddressesFactory(resolvedAddressFactory)

    resp = getInSyncContext(routeLookupRequestKey);
    rlsServerImpl.setLookupTable(ImmutableMap.of(routeLookupRequestKey,
            headers,
    // async refresh finishes
    }
      numThrottled = 0;
    RlsProtoData.RouteLookupRequestKey invalidRouteLookupRequestKey =
            "loadBalancingConfig",
            .build();
        }
    Metadata headers = new Metadata();
import io.grpc.LoadBalancerProvider;
  }
        RlsProtoData.RouteLookupRequestKey.create(

    }
    }
        .updateBalancingState(stateCaptor.capture(), pickerCaptor.capture());
import org.mockito.InOrder;
import java.util.concurrent.ScheduledFuture;
  private static final int SERVER_LATENCY_MILLIS = 10;
    // Backoff entry's backoff timer has gone off, so next rpc should not be backed off.
  private final FakeClock fakeClock = new FakeClock();

import io.grpc.internal.BackoffPolicy;
                .build(),


    assertThat(getInSyncContext(routeLookupRequestKey2).isPending()).isTrue();
            new PickDetailsConsumer() {}));
  private String rlsChannelOverriddenAuthority;
  private BatchRecorder mockBatchRecorder;
        public ManagedChannel build() {
import static io.grpc.rls.CachingRlsLbClient.RLS_DATA_KEY;
 *
import java.util.Map;
    assertThat(resp.isPending()).isTrue();
      checkArgument(responseDelayNano > 0, "delay must be positive");
        .build();
    }).get();
    setUpRlsLbClient();

        TestMethodDescriptors.voidMethod().toBuilder()
    public String getAuthority() {


    }
    inOrder.verify(mockBatchRecorder)
        .recordLongGauge(argThat(new LongGaugeInstrumentArgumentMatcher("grpc.lb.rls.cache_size")),
    assertThat(resp.hasData()).isTrue();
        protected ManagedChannelBuilder<?> delegate() {
    assertThat(resp.hasError()).isTrue();
    assertThat(fakeThrottler.getNumThrottled()).isEqualTo(1);

    setUpRlsLbClient();
import io.grpc.ForwardingChannelBuilder2;
import io.grpc.MetricRecorder;
      } catch (IOException e) {
      return numUnthrottled;
import java.util.concurrent.TimeUnit;
                ImmutableList.of(
    // Gauge values should reflect the new cache entry.
    fakeThrottler.nextResult = true;

import io.grpc.internal.PickSubchannelArgsImpl;
          rlsChannelOverriddenAuthority = authority;

      };

  @Test
        };
 * You may obtain a copy of the License at
    RlsProtoData.RouteLookupRequestKey routeLookupRequestKey =
    public String getPolicyName() {
    assertThat(resp.hasError()).isTrue();
    fakeClock.forwardTime(SERVER_LATENCY_MILLIS, TimeUnit.MILLISECONDS);
  @Test
    fakeClock.forwardTime(SERVER_LATENCY_MILLIS, TimeUnit.MILLISECONDS);
    Server server;
import io.grpc.inprocess.InProcessChannelBuilder;
    // initial request
        ImmutableMap.of(
      channelStateListener.wait(2000);
    final Set<LoadBalancer> loadBalancers = new HashSet<>();
          return Status.OK;
    fakeClock.forwardTime(10, TimeUnit.MILLISECONDS);
      return fakeClock.getScheduledExecutorService();
                new SubchannelPicker() {
    public String getChannelTarget() {
            .setHelper(helper)
        ArgumentCaptor.forClass(ConnectivityState.class);
        RlsProtoData.RouteLookupRequestKey.create(ImmutableMap.of(
    private Map<RlsProtoData.RouteLookupRequestKey, RouteLookupResponse> lookupTable =

    setUpRlsLbClient();
    RlsProtoData.RouteLookupRequestKey routeLookupRequestKey =
      ArgumentMatcher<LongGaugeMetricInstrument> {
    assertThat(resp.getHeaderData()).isEqualTo("header");
    void createServerAndRegister(String target) throws IOException {
    public LongGaugeInstrumentArgumentMatcher(String instrumentName) {

    resp = getInSyncContext(invalidRouteLookupRequestKey);
  public void get_childPolicyWrapper_reusedForSameTarget() throws Exception {
    Metadata headers = new Metadata();
    @Override
    fakeBackoffProvider.nextPolicy = createBackoffPolicy(10, TimeUnit.MILLISECONDS);
        ImmutableMap.of(
import io.grpc.LoadBalancer.SubchannelPicker;
        }
  public void timeout_not_changing_picked_subchannel() throws Exception {
    fakeClock.forwardTime(SERVER_LATENCY_MILLIS, TimeUnit.MILLISECONDS);
  private MetricRecorder mockMetricRecorder;
    @Override
  @Mock
    // Set to states: TRANSIENT_FAILURE, TRANSIENT_FAILURE, TRANSIENT_FAILURE
  @Test
        RlsProtoData.RouteLookupRequestKey.create(
            ImmutableMap.of(
import com.google.common.collect.ImmutableMap;

    rlsServerImpl.setLookupTable(
                ConnectivityState.READY,
        @Override
                }
    assertThat(fakeThrottler.getNumUnthrottled()).isEqualTo(1);
    assertThat(pickResult2.getSubchannel()).isNull();

            RouteLookupResponse.create(
import org.junit.Rule;
            .setLbPolicyConfig(lbPolicyConfiguration)
        .onEviction(eq(routeLookupRequestKey), any(CacheEntry.class), eq(EvictionType.EXPIRED));
    // Wait for Rls control plane channel back-off expiry and its moving to READY
            ImmutableMap.of(
  }
    setUpRlsLbClient();
    // Set to states: READY, CONNECTING, READY
    @Override
        .lookupServiceTimeoutInNanos(TimeUnit.SECONDS.toNanos(10))

    BatchCallback gaugeBatchCallback = gaugeBatchCallbackCaptor.getValue();
      final RlsProtoData.RouteLookupRequestKey routeLookupRequestKey)
  }
    AdaptiveThrottler adaptiveThrottler =

    ArgumentCaptor<ConnectivityState> stateCaptor =
        fakeHelper.oobChannel.notifyWhenStateChanged(rlsChannelState[0], this);
   */

    fakeClock.forwardTime(ROUTE_LOOKUP_CONFIG.staleAgeInNanos(), TimeUnit.NANOSECONDS);
    assertThat(errorResp.isPending()).isTrue();
            RouteLookupResponse.create(ImmutableList.of("target"), "header")));
  private Registration mockGaugeRegistration;
import static org.mockito.Mockito.inOrder;
    ArgumentCaptor<SubchannelPicker> pickerCaptor = ArgumentCaptor.forClass(SubchannelPicker.class);
    errorResp = getInSyncContext(invalidRouteLookupRequestKey);
        io.grpc.lookup.v1.RouteLookupRequest.Reason.REASON_MISS);
      }
                "method-key", "create"));
            "server", "bigtable.googleapis.com", "service-key", "service1",
    assertThat(fakeThrottler.getNumUnthrottled()).isEqualTo(1);
    RlsProtoData.RouteLookupRequestKey invalidRouteLookupRequestKey =
                  @Override
    assertThat(resp.hasData()).isTrue();
    assertSame(policyWrappers.get(0), childPolicy);

    // Shutdown
import java.net.SocketAddress;
            ImmutableMap.of(
    RlsProtoData.RouteLookupRequestKey routeLookupRequestKey =
    rlsLbClient = null;
    RlsProtoData.RouteLookupRequestKey routeLookupRequestKey2 =
import org.junit.After;

    assertThat(errorResp.hasError()).isTrue();
        .that(lbProvider.loadBalancers).isEmpty();

  public void get_childPolicyWrapper_multiTarget() throws Exception {
        .cacheSizeBytes(1000)
    resp = getInSyncContext(invalidRouteLookupRequestKey);
import io.grpc.ChannelCredentials;

    inOrder
      new StaticFixedDelayRlsServerImpl(
    io.grpc.lookup.v1.RouteLookupRequest.Reason routeLookupReason;
        any(), any());
          helper.updateBalancingState(
    resp = getInSyncContext(invalidRouteLookupRequestKey);
      return numThrottled;
    // Rpcs are not backed off now.


    RlsProtoData.RouteLookupRequestKey routeLookupRequestKey2 =
    RlsProtoData.RouteLookupRequestKey routeLookupRequestKey =
      throws Exception {
  @Rule
        ArgumentCaptor.forClass(ConnectivityState.class);
                ImmutableMap.<String, String>of())))


        new AdaptiveThrottler.Builder()

    @Override
  }
            new PickDetailsConsumer() {}));
    }
    inOrder.verify(mockBatchRecorder)
                new SubchannelPicker() {
          delegate().overrideAuthority(authority);
    fakeBackoffProvider.nextPolicy = createBackoffPolicy(10, TimeUnit.MILLISECONDS);
        @Override


    return
              ConnectivityState.TRANSIENT_FAILURE,

  private void setUpRlsLbClient() {
            .setTicker(fakeClock.getTicker())
    public boolean shouldThrottle() {
      public void run() {
    int numThrottled;

    CachedRouteLookupResponse resp = getInSyncContext(routeLookupRequestKey);

    setUpRlsLbClient();
import io.grpc.LongGaugeMetricInstrument;
          checkNotNull(scheduledExecutorService, "scheduledExecutorService");
    for (int i = 1; i <= 3; i++) {

      // Assert that Rls LB policy picker was updated which picks the fallback target
    } catch (InterruptedException e) {
import io.grpc.LoadBalancer.PickResult;
    }
 * Unless required by applicable law or agreed to in writing, software
    public ManagedChannelBuilder<?> createResolvingOobChannelBuilder(
import java.util.Collections;
 * limitations under the License.
  private final LbPolicyConfiguration lbPolicyConfiguration =
      ArgumentCaptor<ConnectivityState> stateCaptor =
    rlsServerImpl.setLookupTable(
        .onEviction(eq(routeLookupRequestKey), any(CacheEntry.class), eq(EvictionType.REPLACED));
    fakeClock.forwardTime(SERVER_LATENCY_MILLIS, TimeUnit.MILLISECONDS);
    @Override
  private static final String DEFAULT_TARGET = "fallback.cloudbigtable.googleapis.com";
  }
            .setResolvedAddressesFactory(resolvedAddressFactory)
        RlsProtoData.RouteLookupRequestKey.create(
            return TimeUnit.NANOSECONDS.convert(delay, unit);
import io.grpc.LoadBalancer.Helper;
        }
    assertThat(new HashSet<>(pickerCaptor.getAllValues())).hasSize(1);
    public SynchronizationContext getSynchronizationContext() {
        argThat(new LongGaugeInstrumentArgumentMatcher("grpc.lb.rls.cache_entries")), eq(1L),
    @Override
            RouteLookupResponse.create(ImmutableList.of("target"), "header")));
import io.grpc.rls.RlsProtoData.RouteLookupResponse;
import javax.annotation.Nonnull;
    CachedRouteLookupResponse resp = getInSyncContext(routeLookupRequestKey);
    inOrder.verify(mockBatchRecorder).recordLongGauge(
  }
    Metadata headers = new Metadata();
        responseSettableFuture.set(rlsLbClient.get(routeLookupRequestKey));
 */
    rlsServerImpl.routeLookupReason = null;
    assertThat(rlsServerImpl.routeLookupReason).isEqualTo(
    resp = getInSyncContext(routeLookupRequestKey);
            .setEvictionListener(evictionListener)
          ImmutableList.of(new EquivalentAddressGroup(socketAddress)), Attributes.EMPTY);
      return mockMetricRecorder;
        }
            RouteLookupResponse.create(ImmutableList.of("target"), "header")));

        public void handleNameResolutionError(final Status error) {
    InOrder inOrder = inOrder(helper);
  private ArgumentCaptor<BatchCallback> gaugeBatchCallbackCaptor;
      new ChildLbResolvedAddressFactory(
  @After
    // update picker only once.
import io.grpc.internal.ObjectPool;
        ArgumentCaptor.forClass(ConnectivityState.class);
    assertThat(resp.isPending()).isTrue();
        .isEqualTo("primary.cloudbigtable.googleapis.com");

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        RouteLookupResponse> lookupTable) {
    @Override
    final ConnectivityState[] rlsChannelState = new ConnectivityState[1];
    assertThat(headers.get(RLS_DATA_KEY)).isEqualTo("header-rls-data-value");
                ImmutableList.of("target1", "target2", "target3"),
  private final ChildLoadBalancingPolicy childLbPolicy =
        createServerAndRegister(target);
          return this;


      return loadBalancer;
        ArgumentCaptor.forClass(ConnectivityState.class);
  private PickSubchannelArgsImpl getInvalidArgs(Metadata headers) {
import io.grpc.rls.RlsProtoData.GrpcKeyBuilder;
      fakeHelper.server.shutdownNow();
  private final SynchronizationContext syncContext =
      return "bigtable.googleapis.com:443";
        .updateBalancingState(stateCaptor.capture(), pickerCaptor.capture());
    CachedRouteLookupResponse resp2 = getInSyncContext(routeLookupRequestKey2);
    fakeClock.forwardTime(SERVER_LATENCY_MILLIS, TimeUnit.MILLISECONDS);
    int numUnthrottled;
import io.grpc.MetricRecorder.BatchCallback;

 * Licensed under the Apache License, Version 2.0 (the "License");
        any());
  private CachingRlsLbClient rlsLbClient;
      new ChildLoadBalancingPolicy("target", Collections.<String, Object>emptyMap(), lbProvider);
 *
          .directExecutor()
import java.util.ArrayList;
      server = InProcessServerBuilder.forName(target)

    public boolean matches(LongGaugeMetricInstrument instrument) {

                "method-key", "create"));
    fakeClock.forwardTime(10, TimeUnit.MILLISECONDS);
import org.mockito.Mock;
        new PickDetailsConsumer() {});
import static com.google.common.truth.Truth.assertThat;
        synchronized (this) {
    CachedRouteLookupResponse resp = getInSyncContext(invalidRouteLookupRequestKey);
    fakeClock.forwardTime(SERVER_LATENCY_MILLIS, TimeUnit.MILLISECONDS);

    }

    // TRANSIENT_FAILURE is because the test setup pretends fallback is not available.
    resp = getInSyncContext(routeLookupRequestKey);
      class CleaningChannelBuilder extends ForwardingChannelBuilder2<CleaningChannelBuilder> {
    }
    RlsProtoData.RouteLookupRequestKey routeLookupRequestKey =
    Map<String, ?> routeLookupChannelServiceConfig =
          return grpcCleanupRule.register(oobChannel);
  }
          throw new RuntimeException(e);
    rlsServerImpl.setLookupTable(
    pickResult = pickerCaptor.getValue().pickSubchannel(
    // Channel is still READY because the subchannel for method /service1/create is still READY.
    ArgumentCaptor<ConnectivityState> stateCaptor =

        RlsProtoData.RouteLookupRequestKey.create(
      return ConfigOrError.fromConfig(rawLoadBalancingPolicyConfig);

          InProcessChannelBuilder.forName(target).directExecutor();
    childPolicy = resp.getChildPolicyWrapper();
                @Override
import org.mockito.junit.MockitoJUnit;
  private final class FakeHelper extends Helper {
        RlsProtoData.RouteLookupRequestKey.create(ImmutableMap.of(

import io.grpc.rls.CachingRlsLbClient.RlsPicker;
            ImmutableMap.of(
            .setRatioForAccepts(1.0f)
import io.grpc.inprocess.InProcessServerBuilder;

  }
    Metadata headers = new Metadata();
  }
  @Mock
                  public PickResult pickSubchannel(PickSubchannelArgs args) {
    fakeClock.forwardTime(SERVER_LATENCY_MILLIS, TimeUnit.MILLISECONDS);
            "server", "bigtable.googleapis.com", "service-key", "foo", "method-key", "baz"));

    assertThat(pickResult.getStatus().getDescription()).isEqualTo("fallback not available");
    assertThat(resp.hasData()).isTrue();
    childPolicy = resp.getChildPolicyWrapper();
    PickResult pickResult = getPickResultForCreate(pickerCaptor, headers);
  public void controlPlaneTransientToReady_backOffEntriesRemovedAndPickerUpdated()
  }
    // Rls channel will go to TRANSIENT_FAILURE (connection back-off).
    @Override
  @Test
import org.mockito.ArgumentMatcher;
    // Cause two cache misses by using new request keys. This will create back-off Rls cache
            .setBackoffProvider(fakeBackoffProvider)
    Runnable channelStateListener = new Runnable() {
            eq(260L), any(), any());
          scheduledExecutorService.schedule(
import static org.mockito.ArgumentMatchers.any;
  }

    CachedRouteLookupResponse errorResp = getInSyncContext(invalidRouteLookupRequestKey);
    PickResult pickResult = getPickResultForCreate(pickerCaptor, headers);
  private static final class StaticFixedDelayRlsServerImpl
        io.grpc.lookup.v1.RouteLookupRequest.Reason.REASON_MISS);
    resp2 = getInSyncContext(routeLookupRequestKey2);
    @Override

    fakeThrottler.nextResult = true;
        }
import io.grpc.lookup.v1.RouteLookupServiceGrpc;
                  routeLookupReason = request.getReason();
    }
          .build()
    // server response
            .build(),
    setState(policyWrappers.get(2), ConnectivityState.TRANSIENT_FAILURE);

    resp = getInSyncContext(routeLookupRequestKey2);
      return new CleaningChannelBuilder();
    @Override
          fakeClock.getScheduledExecutorService());
    assertThat(resp.isPending()).isTrue();

    // Throttle the next rpc call.
    return invalidArgs;
        public CleaningChannelBuilder defaultServiceConfig(Map<String, ?> serviceConfig) {
    resp = getInSyncContext(routeLookupRequestKey);
    }
            routeLookupRequestKey,
    getInSyncContext(routeLookupRequestKey);
import static com.google.common.base.Preconditions.checkArgument;
    fakeHelper.oobChannel.notifyWhenStateChanged(fakeHelper.oobChannel.getState(false),
      String target = "target" + i;
    fakeBackoffProvider.nextPolicy = createBackoffPolicy(100, TimeUnit.MILLISECONDS);
import io.grpc.rls.RlsProtoData.RouteLookupConfig;

                ImmutableMap.of(

        ImmutableMap.of(
      return instrument.getName().equals(instrumentName);

  @Test
        ImmutableMap.of(
import io.grpc.MetricRecorder.Registration;
    public void registerBackendResponse(boolean throttled) {
    assertThat(rlsServerImpl.routeLookupReason).isEqualTo(
import io.grpc.rls.RlsProtoData.NameMatcher;
    resp = getInSyncContext(routeLookupRequestKey);
    RlsProtoData.RouteLookupRequestKey routeLookupRequestKey =
}
  private final TestLoadBalancerProvider lbProvider = new TestLoadBalancerProvider();
    fakeHelper.server.shutdown();
                "header")));
            routeLookupRequestKey,
    LbPolicyConfiguration lbPolicyConfiguration = new LbPolicyConfiguration(
        RlsProtoData.RouteLookupRequestKey.create(
    assertThat(resp.hasError()).isTrue();

import java.lang.Thread.UncaughtExceptionHandler;

      assertThat(pickResult.getStatus().getCode()).isEqualTo(Status.Code.UNAVAILABLE);
    assertNotNull(childPolicyWrapper);
    fakeClock.forwardTime(SERVER_LATENCY_MILLIS, TimeUnit.MILLISECONDS);
    rlsLbClient =
            routeLookupRequestKey,
  private final StaticFixedDelayRlsServerImpl rlsServerImpl =
    rlsServerImpl.routeLookupReason = null;
    // Assert that the same backoff policy is still in effect for the cache entry.
    public ManagedChannel createOobChannel(EquivalentAddressGroup eag, String authority) {

      if (!fakeHelper.server.awaitTermination(10, TimeUnit.SECONDS)) {
        CallOptions.DEFAULT,

            "server", "bigtable.googleapis.com", "service-key", "foo", "method-key", "bar"));
import static com.google.common.truth.Truth.assertWithMessage;
 *
    assertThat(resp.isPending()).isTrue();
    fakeClock.forwardTime(SERVER_LATENCY_MILLIS, TimeUnit.MILLISECONDS);
            routeLookupRequestKey,
            ConnectivityState.READY);
                    responseObserver.onCompleted();
        ROUTE_LOOKUP_CONFIG, routeLookupChannelServiceConfig, childLbPolicy);
    resp = getInSyncContext(routeLookupRequestKey);
import static org.mockito.Mockito.verify;
  private CachedRouteLookupResponse getInSyncContext(
        }
    // Assert that the same backoff policy is still in effect for the cache entry.
        final StreamObserver<io.grpc.lookup.v1.RouteLookupResponse> responseObserver) {
        @Nonnull ConnectivityState newState, @Nonnull SubchannelPicker newPicker) {
    pickResult = pickerCaptor.getValue().pickSubchannel(invalidArgs);

    setState(policyWrappers.get(1), ConnectivityState.TRANSIENT_FAILURE);
  }
import io.grpc.ManagedChannel;
      inOrder.verify(helper, times(4))
                .setFullMethodName("doesn/exists")
        @Override
            .build();
    // let it be throttled again
        public void shutdown() {
              new FixedResultPicker(PickResult.withError(error)));
    // The below provider should not get used, so the back off time will still be set to 10ms.
    ((ExecutorService) defaultExecutorPool.getObject()).submit(() -> {
