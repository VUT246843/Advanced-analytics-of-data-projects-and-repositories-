import io.grpc.LoadBalancer.PickDetailsConsumer;
        + "        }\n"
  private final RlsLoadBalancerProvider provider = new RlsLoadBalancerProvider();
        eq(Lists.newArrayList()));
    }
 * Unless required by applicable law or agreed to in writing, software
            call.sendMessage(null);
    public void updateBalancingState(
    inOrder.verify(helper).getMetricRecorder();
import org.mockito.junit.MockitoJUnit;
  }
        + "      ],\n"
    private final Attributes attributes;
    deliverResolvedAddresses();
import io.grpc.MethodDescriptor.MethodType;
    fakeClock.forwardTime(2, TimeUnit.SECONDS); // Expires backoff cache entries

        grpcCleanupRule.register(
    inOrder.verify(helper).getMetricRecorder();
      this.eags = Collections.unmodifiableList(addrs);
    }

    Status serverStatus = CachingRlsLbClient.convertRlsServerStatus(aborted, "conv.test");

    });
    searchSubchannel.updateState(ConnectivityStateInfo.forNonError(ConnectivityState.READY));
    res = picker.pickSubchannel(searchSubchannelArgs);
    inOrder.verify(helper).createSubchannel(any(CreateSubchannelArgs.class));
        .directExecutor()
        + "          \"key\": \"permit\","
    }
 * Licensed under the Apache License, Version 2.0 (the "License");
        "complete");
        "complete");
import io.grpc.LoadBalancer.ResolvedAddresses;
    assertThat(res.getStatus().isOk()).isFalse();
  // This one is for verifying the failed_pick metric specifically.

                "method-key", "Search"),
    verifyLongCounterAdd("grpc.lb.rls.target_picks", 1, 1, "civilization", "complete");
      } catch (Exception e) {
    inOrder.verify(helper)
import org.junit.runners.JUnit4;
        eq(Lists.newArrayList()));
      return mock(ChannelLogger.class);
          throw new RuntimeException(e);
    }
    inOrder.verify(helper).createSubchannel(any(CreateSubchannelArgs.class));
    assertThat(subchannelIsReady(res.getSubchannel())).isFalse();
    inOrder.verify(helper, atLeast(1))
    assertThat(recorder.awaitCompletion(10, TimeUnit.SECONDS)).isTrue();
    });
    helper.getSynchronizationContext().execute(() -> {
    inOrder.verify(helper)
    public ManagedChannelBuilder<?> createResolvingOobChannelBuilder(
    ManagedChannel channel = grpcCleanupRule.register(
      }
      return mockMetricRecorder;
        String target, ChannelCredentials creds) {
 */
import org.mockito.Mock;
  private final FakeHelper helperDelegate = new FakeHelper();

    assertThat(subchannels).hasSize(2); // includes fallback sub-channel
          return grpcCleanupRule.register(super.build());
    return "{\n"
  @Mock
    PickResult res = picker.pickSubchannel(searchSubchannelArgs);
import io.grpc.LoadBalancer.CreateSubchannelArgs;
    searchSubchannel.updateState(ConnectivityStateInfo.forTransientFailure(Status.NOT_FOUND));
            .setThrottler(fakeThrottler)
  }
import io.grpc.MetricSink;
    rlsLb.cachingRlsLbClientBuilderProvider = new CachingRlsLbClientBuilderProvider() {
    assertThat(subchannelIsReady(rescueSubchannel)).isFalse();
    assertThat(subchannel).isSameInstanceAs(fallbackSubchannel);

            return new ServerCall.Listener<Void>() {};
    assertThat(res.getStatus().getCode()).isEqualTo(Status.Code.OK);

    // Cache is warm, but still unconnected
        + "        \"service\": \"service-key\",\n"
    @Override

        + "  \"cacheSizeBytes\": \"1000\",\n"
  private RlsLoadBalancer rlsLb;
      }
        + "  \"staleAge\": \"240s\",\n"
  private void verifyFailedPicksCounterAdd(int times, long value) {
    PickSubchannelArgs fakeSearchMethodArgs = newPickSubchannelArgs(fakeSearchMethod);

import io.grpc.EquivalentAddressGroup;
    assertThat(res.getStatus().isOk()).isTrue();
    assertThat(res.getStatus().getCode()).isEqualTo(Code.UNAVAILABLE);
    when(mockMetricRecorder.registerBatchCallback(any(), any())).thenReturn(mockGaugeRegistration);

    @SuppressWarnings("FutureReturnValueIgnored")
    assertThat(res.getStatus().isOk()).isFalse();
  }
    private volatile boolean isReady;
 * limitations under the License.
    @Override

    assertThat(subchannel).isSameInstanceAs(fallbackSubchannel);
import org.junit.After;
import java.util.Deque;
    SubchannelPicker picker = pickerCaptor.getValue();
        .updateBalancingState(eq(ConnectivityState.CONNECTING), pickerCaptor.capture());

        + "      \"headers\": [\n"
    public SynchronizationContext getSynchronizationContext() {
            .setResponseMarshaller(TestMethodDescriptors.voidMarshaller())
    }
    fakeRescueMethod =
    res = picker.pickSubchannel(rescueSubchannelArgs);
    inOrder.verify(helper).getMetricRecorder();
    public List<EquivalentAddressGroup> getAllAddresses() {
    verifyLongCounterAdd("grpc.lb.rls.target_picks", 1, 1, "wilderness", "complete");
  }
    @Override
            call.sendHeaders(new Metadata());
import javax.annotation.Nonnull;
import io.grpc.Attributes;
    @Override
    assertThat(rescueSubchannel).isNotSameInstanceAs(searchSubchannel);
      } catch (Exception e) {
    FakeSubchannel rescueSubchannel = subchannels.getLast();


        "defaultTarget", "complete");

    verifyLongCounterAdd("grpc.lb.rls.target_picks", 1, 1, "wilderness", "complete");
    return (Map<String, Object>) JsonParser.parse(json);
            .setResponseMarshaller(TestMethodDescriptors.voidMarshaller())
        .updateBalancingState(eq(ConnectivityState.CONNECTING), any(SubchannelPicker.class));
  public void metricsWithRealChannel() throws Exception {
import java.util.Arrays;
import io.grpc.internal.JsonParser;
  @Rule
        + "          \"service\": \"com.google\",\n"
        + "  ],\n"
    rlsLb = (RlsLoadBalancer) provider.newLoadBalancer(helper);
  @SuppressWarnings("TypeParameterUnusedInFormals")

      } else {
    // Ensure happy path is unaffected
  public void fallbackWithDelay_succeeds() throws Exception {
    @Override
  }
    assertThat(serverStatus.getDescription()).endsWith("ABORTED: base desc");
    }
      try {
    verify(mockMetricRecorder, times(times)).addLongCounter(
        channel.newCall(fakeSearchMethod, CallOptions.DEFAULT), recorder);
        .updateBalancingState(eq(ConnectivityState.CONNECTING), pickerCaptor.capture());
      return subchannel;
      }
    defaultTarget = "";
    inOrder.verify(helper).getMetricRecorder();
import io.grpc.rls.RlsProtoData.RouteLookupRequest;
  private String getRlsConfigJsonStr() {
        + "      \"names\": [\n"
          .build())

                "server", "fake-bigtable.googleapis.com",
                "service-key", "com.google",
  @Test

    private boolean nextResult = false;
        throw new RuntimeException(e);
        MethodDescriptor.<Void, Void>newBuilder()
            RouteLookupResponse.create(ImmutableList.of("wilderness"), "where are you?"),
    verifyLongCounterAdd("grpc.lb.rls.default_target_picks", times, 1,
    assertThat(rescueSubchannel).isNotNull();
import com.google.common.collect.ImmutableMap;
import java.lang.Thread.UncaughtExceptionHandler;
        .addService(fakeRlsServerImpl)
    FakeSubchannel searchSubchannel = subchannels.getLast();
  }
    assertThat(res.getStatus().isOk()).isTrue();
      }
    inOrder.verifyNoMoreInteractions();
    assertThat(subchannelIsReady(subchannel)).isTrue();
        .updateBalancingState(eq(ConnectivityState.CONNECTING), pickerCaptor.capture());
    @Override
    public void shutdown() {
        @Nonnull ConnectivityState newState, @Nonnull SubchannelPicker newPicker) {


    assertThat(res.getStatus().getCode()).isEqualTo(Status.Code.UNAVAILABLE);
        .addService(ServerServiceDefinition.builder("com.google")
  }
    deliverResolvedAddresses();
    });
import static org.mockito.Mockito.atLeast;
  private static final class FakeSubchannel extends Subchannel {
        eq(Lists.newArrayList(channelTarget, "localhost:8972")),
        .build());
  public void lb_working_withDefaultTarget_rlsResponding() throws Exception {
import io.grpc.ServerCall;
    }
    assertThat(res.getSubchannel().getAttributes()).isEqualTo(searchSubchannel.getAttributes());
      subchannels.add(subchannel);
    inOrder.verifyNoMoreInteractions();

            .setFullMethodName("com.google/Rescue")
    inOrder.verify(helper)

  private static final class FakeRlsServerImpl

import com.google.common.base.Converter;

    assertThat(serverStatus.getDescription()).contains("RLS server conv.test");

      Runnable sendResponse = () -> sendResponse(response, responseObserver);
        .updateBalancingState(eq(ConnectivityState.READY), pickerCaptor.capture());

    assertThat(recorder.getError()).isNull();
            .setType(MethodType.CLIENT_STREAMING)
        }
    // Warm-up pick; will be queued
    FakeSubchannel searchSubchannel =
    inOrder.verify(helper).createSubchannel(any(CreateSubchannelArgs.class));
    assertThat(res.getStatus().isOk()).isTrue();


            .setTicker(fakeClock.getTicker());

      // no-op
      try {
    StreamObserver<Void> requestObserver = ClientCalls.asyncClientStreamingCall(
    searchSubchannel.updateState(ConnectivityStateInfo.forNonError(ConnectivityState.READY));
import io.grpc.ConnectivityState;
    assertThat(res.getSubchannel()).isNull();
          .addMethod(fakeSearchMethod, (call, headers) -> {
        InternalManagedChannelBuilder.addMetricSink(
                RouteLookupRequest.Reason.REASON_MISS),
    public FakeRlsServerImpl(ScheduledExecutorService scheduler) {
        .updateBalancingState(eq(ConnectivityState.READY), pickerCaptor.capture());
    @Override

    private long delay;
    assertThat(searchSubchannel).isNotSameInstanceAs(fallbackSubchannel);
        .updateBalancingState(eq(ConnectivityState.READY), pickerCaptor.capture());
  }

    verify(mockMetricRecorder, times(times)).addLongCounter(
        .defaultServiceConfig(parseJson(getServiceConfigJsonStr()))
                "server", "fake-bigtable.googleapis.com",
import io.grpc.internal.FakeClock;
  @Before
    // other rls picker itself is ready due to first channel.
    InOrder inOrder = inOrder(helper);

  private PickSubchannelArgs rescueSubchannelArgs;


    InOrder inOrder = inOrder(helper);
      try {
        throw new RuntimeException("cannot create server: " + target, e);
      return eags;
    inOrder.verify(helper, atLeast(0)).getScheduledExecutorService();
        + "    }\n"
        StreamObserver<io.grpc.lookup.v1.RouteLookupResponse> responseObserver) {

      new SynchronizationContext(new UncaughtExceptionHandler() {
        + "  \"childPolicyConfigTargetFieldName\": \"serviceName\""
    @Override
    inOrder.verify(helper, atLeast(0)).getChannelTarget();
    picker.pickSubchannel(fakeSearchMethodArgs); // Will create the subchannel
  @Captor
    }

import io.grpc.LoadBalancer.SubchannelStateListener;
    public ScheduledExecutorService getScheduledExecutorService() {
import io.grpc.ManagedChannel;
    assertThat(recorder.getError()).isNull();
    @Override
      final InProcessChannelBuilder builder =
        + "  \"grpcKeybuilders\": [\n"
import java.util.concurrent.TimeUnit;
    rlsLb.shutdown();
        StreamObserver<io.grpc.lookup.v1.RouteLookupResponse> responseObserver) {
import java.util.List;
  @Mock
            RouteLookupRequest.create(
import io.grpc.rls.RlsProtoConverters.RouteLookupResponseConverter;
        + "        \"method\": \"method-key\"\n"
    assertThat(subchannelIsReady(res.getSubchannel())).isTrue();
        eqMetricInstrumentName(name), eq(value),
    helper.getSynchronizationContext().execute(() -> {
    inOrder.verify(helper, atLeast(0)).getMetricRecorder();
        @Override

    inOrder.verify(helper, atLeast(0)).getSynchronizationContext();

 * See the License for the specific language governing permissions and
    verifyLongCounterAdd("grpc.lb.rls.target_picks", 1, 1, "wilderness", "complete");
import io.grpc.internal.PickSubchannelArgsImpl;

import static org.mockito.ArgumentMatchers.argThat;
    grpcCleanupRule.register(
  }

  }
  private static boolean subchannelIsReady(Subchannel subchannel) {

import io.grpc.lookup.v1.RouteLookupServiceGrpc;
    searchSubchannel.updateState(ConnectivityStateInfo.forTransientFailure(Status.UNAVAILABLE));
    // other rls picker itself is ready due to first channel.
            RouteLookupResponse.create(ImmutableList.of("civilization"), "you are safe")));


 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.ConnectivityStateInfo;
    inOrder.verify(helper).createSubchannel(any(CreateSubchannelArgs.class));
    SubchannelPicker picker = pickerCaptor.getValue();
        RESPONSE_CONVERTER = new RouteLookupResponseConverter().reverse();
    res = picker2.pickSubchannel(newPickSubchannelArgs(fakeSearchMethod));
    return argThat(new ArgumentMatcher<T>() {
      this.scheduler = scheduler;


    rescueSubchannel.updateState(ConnectivityStateInfo.forTransientFailure(Status.NOT_FOUND));
import static org.mockito.Mockito.when;
    res = picker.pickSubchannel(newPickSubchannelArgs(fakeSearchMethod));
    assertThat(subchannelIsReady(searchSubchannel)).isTrue();
        method, new Metadata(), CallOptions.DEFAULT, new PickDetailsConsumer() {});
    PickResult pickResult = pickerCaptor.getValue().pickSubchannel(pickSubchannelArgs);
 *
      return new ChannelCredentials() {
        .start());
    assertThat(res.getSubchannel().getAddresses()).isEqualTo(searchSubchannel.getAddresses());
    inOrder.verify(helper)
public class RlsLoadBalancerTest {
    fakeThrottler.nextResult = true;
    InOrder inOrder = inOrder(helper);
  private final Deque<FakeSubchannel> subchannels = new LinkedList<>();
        sendResponse.run();
    FakeSubchannel rescueSubchannel =
    assertThat(fallbackSubchannel).isNotNull();
    }
    inOrder.verifyNoMoreInteractions();
        }
    grpcCleanupRule.register(
      return new CleaningChannelBuilder();
    public String getAuthority() {
    // search subchannel is down, rescue subchannel is still connecting
  }
    fakeThrottler.nextResult = false;
import io.grpc.inprocess.InProcessChannelBuilder;
      } catch (IOException e) {
    assertThat(rescueSubchannel).isNotSameInstanceAs(fallbackSubchannel);
            .setFullMethodName("com.google/Search")
        .addService(fakeRlsServerImpl)
    }
  @Rule
  public void setUp() {
  @Test
    @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    FakeSubchannel fallbackSubchannel =
import io.grpc.inprocess.InProcessServerBuilder;

    };
  private PickSubchannelArgs newPickSubchannelArgs(MethodDescriptor<?, ?> method) {
        searchSubchannelArgs);
  public void lb_working_withDefaultTarget_noRlsResponse() throws Exception {
  public final GrpcCleanupRule grpcCleanupRule = new GrpcCleanupRule();
    @Override
    }
      isReady = newState.getState().equals(ConnectivityState.READY);
import static org.mockito.Mockito.inOrder;
import static org.mockito.ArgumentMatchers.anyString;
    assertThat(subchannels).hasSize(2);
    public ChannelLogger getChannelLogger() {
  private MethodDescriptor<Void, Void> fakeSearchMethod;
      return "fake-bigtable.googleapis.com";
    // Search that when the RLS server doesn't respond, that fallback is used
  private void verifyLongCounterAdd(String name, int times, long value,
        .updateBalancingState(eq(ConnectivityState.CONNECTING), pickerCaptor.capture());
    Throwable cause = new Throwable("cause");
                                               PickSubchannelArgs pickSubchannelArgs) {
    }
        throw new RuntimeException(e);
  }
  }
  @Test

        }

                ImmutableMap.of(
                .build()
      FakeSubchannel subchannel = new FakeSubchannel(args.getAddresses(), args.getAttributes());
      });
      }
        return CachingRlsLbClient.newBuilder()

    inOrder.verify(helper)
    @Override
import static org.mockito.Mockito.mock;
    return subchannel instanceof FakeSubchannel && ((FakeSubchannel) subchannel).isReady;
        + "  \"loadBalancingConfig\": [{"
    private final ScheduledExecutorService scheduler;
    }
        .updateBalancingState(eq(ConnectivityState.CONNECTING), pickerCaptor.capture());
            call.sendMessage(null);

        .updateBalancingState(eq(ConnectivityState.READY), pickerCaptor.capture());
        eq(Arrays.asList()));

    inOrder.verify(helper).createSubchannel(any(CreateSubchannelArgs.class));
import com.google.common.collect.ImmutableList;
                .directExecutor()
  private final FakeThrottler fakeThrottler = new FakeThrottler();
      // In test we don't do any authentication.
      // no-op
  private PickSubchannelArgs searchSubchannelArgs;
    assertThat(subchannels).hasSize(1);
import io.grpc.stub.ClientCalls;
        InProcessServerBuilder.forName("fake-bigtable.googleapis.com")
import io.grpc.MetricRecorder;
    verifyLongCounterAdd("grpc.lb.rls.target_picks", 1, 1, "wilderness", "fail");
    public String getChannelTarget() {
    @Override
  }
import java.util.concurrent.ScheduledExecutorService;
        public void uncaughtException(Thread t, Throwable e) {

    });
    inOrder.verify(helper)


        + "    \"rls_experimental\": " + getLbConfigJsonStr()
        return instrument.getName().equals(name);
    inOrder.verify(helper).getChannelTarget();
    }
    @Override
    InOrder inOrder = inOrder(helper);
    public MetricRecorder getMetricRecorder() {
    inOrder.verifyNoMoreInteractions();
  private String defaultTarget = "defaultTarget";
  // given metric name, the given number of times
    public void routeLookup(io.grpc.lookup.v1.RouteLookupRequest request,
    assertThat(res.getSubchannel().getAttributes()).isEqualTo(rescueSubchannel.getAttributes());
      } else {
    SubchannelPicker picker2 = pickerCaptor.getValue();
        + "  \"requestProcessingStrategy\": \"SYNC_LOOKUP_DEFAULT_TARGET_ON_ERROR\"\n"

import static com.google.common.base.Preconditions.checkNotNull;
    }
import java.util.LinkedList;
    }
        eq(Arrays.asList("directaddress:///fake-bigtable.googleapis.com", "localhost:8972",
import io.grpc.testing.GrpcCleanupRule;
    picker = pickerCaptor.getValue();
    PickResult res = picker.pickSubchannel(newPickSubchannelArgs(fakeSearchMethod));
            .build();
  @Test
  }
        + "          \"names\": [\"PermitId\"],\n"
    }
          return this;
  }
          })
        responseObserver.onNext(RESPONSE_CONVERTER.convert(response));
        + "      \"extraKeys\": {\n"

            call.sendHeaders(new Metadata());

        .build());
    fakeRlsServerImpl.setResponseDelay(100, TimeUnit.MILLISECONDS);
      public CachingRlsLbClient.Builder get() {
    @Override
  @Test
    // Check on conversion
import io.grpc.CallOptions;
    // verify success. Subchannel is wrapped, so checking attributes.
      RouteLookupResponse response =
            .defaultServiceConfig(parseJson(getServiceConfigJsonStr()))
        + "  \"childPolicy\": [{\"pick_first\": {}}],"


    PickResult res = picker.pickSubchannel(searchSubchannelArgs);
            RouteLookupRequest.create(
    }
        @Override
    helper.getSynchronizationContext().execute(() -> {
    verifyLongCounterAdd("grpc.lb.rls.target_picks", 1, 1, "wilderness", "fail");
    return pickResult;
      this.eags = Collections.unmodifiableList(eags);

    }
  }
    public ManagedChannel createOobChannel(EquivalentAddressGroup eag, String authority) {
      listener.onSubchannelState(newState);
    assertThat(subchannelIsReady(searchSubchannel)).isFalse();
        throw new RuntimeException(e);
import static org.mockito.Mockito.verify;
  private Registration mockGaugeRegistration;
      class CleaningChannelBuilder extends ForwardingChannelBuilder2<CleaningChannelBuilder> {

      try {
        + "    {\n"
    rlsLb.handleNameResolutionError(Status.UNAVAILABLE);
        .updateBalancingState(eq(ConnectivityState.CONNECTING), any(SubchannelPicker.class));
            InProcessChannelBuilder.forName("fake-bigtable.googleapis.com")
    inOrder.verify(helper, atLeast(0)).getSynchronizationContext();
      this.attributes = attributes;

                "method-key", "Rescue"),
  private void deliverResolvedAddresses() throws Exception {

    inOrder.verify(helper)
    fakeSearchMethod =
    res = picker.pickSubchannel(searchSubchannelArgs);
        eqMetricInstrumentName("grpc.lb.rls.failed_picks"), eq(value),
    FakeSubchannel searchSubchannel =
    assertThat(res.getSubchannel().getAddresses()).isEqualTo(rescueSubchannel.getAddresses());
import org.mockito.ArgumentCaptor;

import static org.mockito.Mockito.times;
    private void setLookupTable(Map<RouteLookupRequest, RouteLookupResponse> lookupTable) {
import org.junit.Before;
    @Override
        ImmutableMap.of(

  // Verifies that the MetricRecorder has been called to record a long counter value of 1 for the
    verifyLongCounterAdd("grpc.lb.rls.default_target_picks", ++times, 1, "defaultTarget",
          InProcessChannelBuilder.forName(target).directExecutor();
import io.grpc.Status;
                RouteLookupRequest.Reason.REASON_MISS),
    assertThat(subchannelIsReady(res.getSubchannel())).isTrue();
    }


    inOrder.verify(helper)
    // Warm-up pick; will be queued
    res = picker.pickSubchannel(searchSubchannelArgs);

    }
import java.util.Collections;
          return builder;
import org.mockito.Captor;
package io.grpc.rls;
        .updateBalancingState(eq(ConnectivityState.CONNECTING), pickerCaptor.capture());
    verifyFailedPicksCounterAdd(1, 1);
    SubchannelPicker picker = pickerCaptor.getValue();
    verifyLongCounterAdd("grpc.lb.rls.target_picks", 1, 1, "civilization", "complete");
      extends RouteLookupServiceGrpc.RouteLookupServiceImplBase {
    res = picker.pickSubchannel(newPickSubchannelArgs(fakeRescueMethod));
  private final String channelTarget = "channelTarget";
      this.delay = delay;
 * distributed under the License is distributed on an "AS IS" BASIS,
        .setAddresses(ImmutableList.of(new EquivalentAddressGroup(mock(SocketAddress.class))))

        (FakeSubchannel) markReadyAndGetPickResult(inOrder, searchSubchannelArgs).getSubchannel();
    // Cache is warm, but still unconnected

  }
        .directExecutor()
    }
        + "  \"defaultTarget\": \"" + defaultTarget + "\",\n"
    // all channels are failed
    public Subchannel createSubchannel(CreateSubchannelArgs args) {
            .setRequestMarshaller(TestMethodDescriptors.voidMarshaller())
      };

    verify(helper)
import static org.mockito.AdditionalAnswers.delegatesTo;
    res = picker.pickSubchannel(fakeSearchMethodArgs);
    picker = pickerCaptor.getValue();
import io.grpc.MetricRecorder.Registration;
    public boolean shouldThrottle() {
    inOrder.verify(helper, atLeast(0)).getScheduledExecutorService();
import static com.google.common.truth.Truth.assertThat;
  }
    assertThat(res.getSubchannel()).isNull();
    assertThat(subchannels.getLast()).isSameInstanceAs(searchSubchannel);

import io.grpc.LoadBalancer.Subchannel;
    res = picker.pickSubchannel(rescueSubchannelArgs);

      mock(Helper.class, AdditionalAnswers.delegatesTo(helperDelegate));
      }
    verifyLongCounterAdd("grpc.lb.rls.target_picks", 1, 1, "wilderness", "complete");
      try {

                ImmutableMap.of(
        + "}";
      this.lookupTable = checkNotNull(lookupTable, "lookupTable");
    private static final Converter<RouteLookupResponse, io.grpc.lookup.v1.RouteLookupResponse>
          })
        deliverResolvedAddresses();
        + "          \"optional\": true\n"
  private final Helper helper =
    assertThat(subchannels).hasSize(2); // includes fallback sub-channel
import io.grpc.Status.Code;
        + "        }\n"
                .start());
    StreamRecorder<Void> recorder = StreamRecorder.create();
    inOrder.verify(helper)
    inOrder.verifyNoMoreInteractions();
        (FakeSubchannel) markReadyAndGetPickResult(inOrder, searchSubchannelArgs).getSubchannel();

        + "      ],\n"
  private <T extends MetricInstrument> T eqMetricInstrumentName(String name) {
    // Make sure that when RLS starts communicating that default stops being used
    inOrder.verify(helper, atLeast(0)).getChannelLogger();
    inOrder.verify(helper, atLeast(0)).refreshNameResolution();
        public ChannelCredentials withoutBearerTokens() {
  private String getServiceConfigJsonStr() {
            .setType(MethodType.UNARY)
    public void refreshNameResolution() {
        MethodDescriptor.<Void, Void>newBuilder()
      return nextResult;
        deliverResolvedAddresses();
    assertThat(subchannelIsReady(res.getSubchannel())).isFalse();
import java.io.IOException;
        InProcessChannelBuilder.forName("fake-bigtable.googleapis.com")
      this.listener = checkNotNull(listener, "listener");
    });
        }
    assertThat(res.getStatus().isOk()).isTrue();
            return new ServerCall.Listener<Void>() {};
    // With no RLS response and no fallback, we should see a failure
    verifyLongCounterAdd("grpc.lb.rls.target_picks", 1, 1, "wilderness", "fail");
        // using fake throttler to allow enablement of throttler
        + "          \"method\": \"*\"\n"
    return "{"
          lookupTable.get(REQUEST_CONVERTER.convert(request));

import static org.mockito.ArgumentMatchers.any;
    inOrder.verify(helper)
import io.grpc.LoadBalancer.SubchannelPicker;
import static org.mockito.ArgumentMatchers.eq;
    return "{"
    public void updateState(ConnectivityStateInfo newState) {
import io.grpc.ChannelCredentials;

    assertThat(res.getStatus().isOk()).isTrue();
        @Override
    public FakeSubchannel(List<EquivalentAddressGroup> eags, Attributes attributes) {
    inOrder.verify(helper, atLeast(0))
    defaultTarget = "";
}
    void setResponseDelay(long delay, TimeUnit unit) {
    inOrder.verifyNoMoreInteractions();
        .build()
    }
        .build()
  private final FakeRlsServerImpl fakeRlsServerImpl = new FakeRlsServerImpl(

  public void lb_working_withoutDefaultTarget_noRlsResponse() throws Exception {
        InProcessServerBuilder.forName("fake-bigtable.googleapis.com")
      @Override
        @Override

    ManagedChannel channel = grpcCleanupRule.register(
    rescueSubchannelArgs = newPickSubchannelArgs(fakeRescueMethod);
    assertThat(subchannelIsReady(res.getSubchannel())).isFalse();
  }
  public void lb_nameResolutionFailed() throws Exception {
    // search subchannel is down, rescue subchannel is connecting
        .setLoadBalancingPolicyConfig(parsedConfigOrError.getConfig())
        REQUEST_CONVERTER = new RlsProtoConverters.RouteLookupRequestConverter();
    subchannel = picker.pickSubchannel(searchSubchannelArgs).getSubchannel();
    // Cache is warm, but still unconnected
    fallbackSubchannel.updateState(ConnectivityStateInfo.forTransientFailure(Status.UNAVAILABLE));
    rescueSubchannel.updateState(ConnectivityStateInfo.forNonError(ConnectivityState.READY));
    // search method will fail because there is no fallback target.
import io.grpc.NoopMetricSink;
    picker.pickSubchannel(rescueSubchannelArgs);
    assertThat(serverStatus.getCause()).isEqualTo(cause);
    // subchannel is in failure mode
import io.grpc.MetricInstrument;
    inOrder.verify(helper)
import io.grpc.stub.StreamObserver;
    // create rescue subchannel
    @Override
    rescueSubchannel.updateState(ConnectivityStateInfo.forTransientFailure(Status.UNAVAILABLE));
    public void registerBackendResponse(boolean throttled) {
import org.junit.Test;
        + "  \"routeLookupConfig\": " + getRlsConfigJsonStr() + ", "
    @Override
        metrics)
    // rescue should be pending status although the overall channel state is READY
    assertThat(res.getStatus().isOk()).isTrue();
      public boolean matches(T instrument) {

 * You may obtain a copy of the License at
  private String getLbConfigJsonStr() {
      // no-op
import io.grpc.rls.RlsLoadBalancer.CachingRlsLbClientBuilderProvider;
    // search again, verify that it doesn't use fallback, since RLS server responded, even though
    res = picker.pickSubchannel(searchSubchannelArgs);
    res = picker.pickSubchannel(
      String dataPlaneTargetLabel, String pickResult) {
    assertThat(subchannels).hasSize(3); // includes fallback sub-channel
    private static final Converter<io.grpc.lookup.v1.RouteLookupRequest, RouteLookupRequest>
    Subchannel subchannel = picker.pickSubchannel(searchSubchannelArgs).getSubchannel();
import java.util.Map;
    assertThat(subchannelIsReady(res.getSubchannel())).isFalse();

            .setRequestMarshaller(TestMethodDescriptors.voidMarshaller())
        (FakeSubchannel) markReadyAndGetPickResult(inOrder, searchSubchannelArgs).getSubchannel();

import org.mockito.InOrder;
        + "  }]"
      @Override
    searchSubchannel.updateState(ConnectivityStateInfo.forTransientFailure(Status.UNAVAILABLE));
    }

    inOrder.verify(helper, atLeast(0))
import io.grpc.LoadBalancer.Helper;

    fakeRlsServerImpl.setLookupTable(
    return new PickSubchannelArgsImpl(
    private Map<RouteLookupRequest, RouteLookupResponse> lookupTable = ImmutableMap.of();
import org.mockito.ArgumentMatcher;
    private void sendResponse(RouteLookupResponse response,
    Status aborted = Status.ABORTED.withCause(cause).withDescription("base desc");
    FakeSubchannel searchSubchannel = subchannels.getLast();
    }
import io.grpc.ManagedChannelBuilder;
      throw new UnsupportedOperationException();
    inOrder.verify(helper).getChannelTarget();
    @Override
    public void updateAddresses(List<EquivalentAddressGroup> addrs) {
import io.grpc.LoadBalancer.PickResult;
    inOrder.verify(helper, atLeast(0)).getMetricRecorder();
      if (response == null) {
    @Override
import io.grpc.ForwardingChannelBuilder2;
        protected ManagedChannelBuilder<?> delegate() {
      return channelTarget;
                "service-key", "com.google",
      } catch (Exception e) {
          .addMethod(fakeSearchMethod, (call, headers) -> {
        .updateBalancingState(eq(ConnectivityState.TRANSIENT_FAILURE), pickerCaptor.capture());

    // TODO: support the "grpc.target" label once available.
    FakeSubchannel subchannel = subchannels.peek();
    assertThat(res.getStatus().getCode()).isEqualTo(Status.Code.OK);
    }



    StreamObserver<Void> requestObserver = ClientCalls.asyncClientStreamingCall(
        responseObserver.onCompleted();
    public void start(SubchannelStateListener listener) {
    InOrder inOrder = inOrder(helper);

    requestObserver.onCompleted();
    private List<EquivalentAddressGroup> eags;
        throw new RuntimeException(e);
    assertThat(res.getSubchannel()).isNull();
  private MetricRecorder mockMetricRecorder;
import io.grpc.ChannelLogger;
    helper.getSynchronizationContext().execute(() -> {
      return fakeClock.getScheduledExecutorService();
    StreamRecorder<Void> recorder = StreamRecorder.create();
      }
            .build();
        + "}";
            InProcessServerBuilder.forName(target)
import org.junit.runner.RunWith;
      this.delayUnit = unit;
    requestObserver.onCompleted();
    MetricSink metrics = mock(MetricSink.class, delegatesTo(new NoopMetricSink()));
    FakeSubchannel rescueSubchannel = subchannels.getLast();
    subchannels.getLast().updateState(ConnectivityStateInfo.forNonError(ConnectivityState.READY));
      } catch (Exception e) {

  private static final class FakeThrottler implements Throttler {
                .addService(fakeRlsServerImpl)
/*
        + "}";
    assertThat(picker2).isEqualTo(picker);
        .updateBalancingState(eq(ConnectivityState.TRANSIENT_FAILURE), pickerCaptor.capture());
import io.grpc.LoadBalancer.PickSubchannelArgs;
  @Test
        + "  \"lookupService\": \"localhost:8972\",\n"
    PickResult res = picker.pickSubchannel(searchSubchannelArgs); // create subchannel
  @SuppressWarnings("unchecked")
import io.grpc.testing.TestMethodDescriptors;
    SubchannelPicker failedPicker = pickerCaptor.getValue();
    @Override
        .updateBalancingState(eq(ConnectivityState.CONNECTING), pickerCaptor.capture());

        + "        {\n"
        eq(Lists.newArrayList(channelTarget, "localhost:8972", dataPlaneTargetLabel, pickResult)),

        eq(1L),
        .addService(ServerServiceDefinition.builder("com.google")
  private ArgumentCaptor<SubchannelPicker> pickerCaptor;

    // rescue should be pending status although the overall channel state is READY
    assertThat(parsedConfigOrError.getConfig()).isNotNull();
    assertThat(subchannels.poll()).isNotNull(); // default target


        provider.parseLoadBalancingPolicyConfig(parseJson(getLbConfigJsonStr()));
  private Map<String, Object> parseJson(String json) throws IOException {
    fakeClock.forwardTime(100, TimeUnit.MILLISECONDS);
        + "        {\n"
        .updateBalancingState(eq(ConnectivityState.CONNECTING), pickerCaptor.capture());
import com.google.common.collect.Lists;
  private PickResult markReadyAndGetPickResult(InOrder inOrder,
        public ManagedChannel build() {
    private TimeUnit delayUnit;
      }
  @After
import org.junit.Rule;

import io.grpc.SynchronizationContext;

        + "      }\n"
        + "  \"lookupServiceTimeout\": \"2s\",\n"
        scheduler.schedule(sendResponse, delay, delayUnit);
    searchSubchannelArgs = newPickSubchannelArgs(fakeSearchMethod);
        (FakeSubchannel) markReadyAndGetPickResult(inOrder, rescueSubchannelArgs).getSubchannel();
    SubchannelPicker picker = pickerCaptor.getValue();
        + "  \"validTargets\": [\"localhost:9001\", \"localhost:9002\"],"

    assertThat(subchannelIsReady(res.getSubchannel())).isFalse();
    inOrder.verify(helper).getChannelTarget();
 * you may not use this file except in compliance with the License.
    assertThat(searchSubchannel).isNotNull();
    private SubchannelStateListener listener;
    PickResult res = picker.pickSubchannel(searchSubchannelArgs); // create subchannel
    inOrder.verify(helper, atLeast(0)).getChannelTarget();

    assertThat(recorder.awaitCompletion(10, TimeUnit.SECONDS)).isTrue();
    verifyLongCounterAdd("grpc.lb.rls.default_target_picks", ++times, 1, "defaultTarget",

import io.grpc.MethodDescriptor;
import io.grpc.Metadata;
    // Warm-up pick; will be queued
import io.grpc.rls.RlsProtoData.RouteLookupResponse;
    // TODO: support the "grpc.target" label once available.
    verify(metrics).addLongCounter(
            .directExecutor(),
        deliverResolvedAddresses();
    inOrder.verify(helper)
import io.grpc.NameResolver.ConfigOrError;
  @Test
        channel.newCall(fakeSearchMethod, CallOptions.DEFAULT), recorder);
    assertThat(res.getSubchannel()).isSameInstanceAs(searchSubchannel);
    assertThat(serverStatus.getDescription()).contains("RLS server returned: ");
    picker.pickSubchannel(searchSubchannelArgs);// Create search subchannel
            "defaultTarget", "complete")),
    SubchannelPicker picker = pickerCaptor.getValue();
    fakeThrottler.nextResult = true;
    subchannel.updateState(ConnectivityStateInfo.forNonError(ConnectivityState.READY));
            call.close(Status.OK, new Metadata());
  public final MockitoRule mocks = MockitoJUnit.rule();
  public void lb_serverStatusCodeConversion() throws Exception {
@RunWith(JUnit4.class)
    assertThat(subchannelIsReady(res.getSubchannel())).isTrue();
        + "        \"host\": \"server\",\n"
        + "  \"maxAge\": \"300s\",\n"
    res = failedPicker.pickSubchannel(newPickSubchannelArgs(fakeSearchMethod));
        deliverResolvedAddresses();
    assertThat(subchannelIsReady(fallbackSubchannel)).isTrue();
    public ChannelCredentials getUnsafeChannelCredentials() {
    rlsLb.acceptResolvedAddresses(ResolvedAddresses.newBuilder()
    assertThat(res.getStatus().isOk()).isTrue();

  private final SynchronizationContext syncContext =
 * Copyright 2020 The gRPC Authors

import java.net.SocketAddress;
 *
      return attributes;

        .updateBalancingState(eq(ConnectivityState.READY), pickerCaptor.capture());
    inOrder.verify(helper).getChannelTarget();
    assertThat(res.getSubchannel()).isNull();
    assertThat(res.getStatus().isOk()).isTrue();
  @Test
  }
import io.grpc.InternalManagedChannelBuilder;
    SubchannelPicker picker = pickerCaptor.getValue();
      return syncContext;
      fakeClock.getScheduledExecutorService());
    public Attributes getAttributes() {
    assertThat(serverStatus.getCode()).isEqualTo(Status.Code.UNAVAILABLE);
    PickResult res = picker.pickSubchannel(fakeSearchMethodArgs);
    assertThat(subchannels.poll()).isNull();
  private MethodDescriptor<Void, Void> fakeRescueMethod;
  }
  private final FakeClock fakeClock = new FakeClock();
            call.close(Status.OK, new Metadata());
        .directExecutor()

      }
      if (delay != 0) {
    inOrder.verify(helper)
  }
          .build())
  }
import io.grpc.internal.testing.StreamRecorder;
    }
    verifyLongCounterAdd("grpc.lb.rls.target_picks", 1, 1, "wilderness", "complete");
    verify(helper).createResolvingOobChannelBuilder(anyString(), any(ChannelCredentials.class));
import org.mockito.junit.MockitoRule;
 *
    assertThat(subchannelIsReady(subchannel)).isTrue();
        responseObserver.onError(new RuntimeException("not found"));

      }
    assertThat(subchannel).isNotNull();
    ConfigOrError parsedConfigOrError =
  }
    InOrder inOrder = inOrder(helper);
import org.mockito.AdditionalAnswers;
  public void lb_working_withoutDefaultTarget() throws Exception {
    // all channels are failed
    inOrder.verifyNoMoreInteractions();
  public void tearDown() {
import io.grpc.ServerServiceDefinition;
    assertThat(res.getStatus().getCode()).isEqualTo(Status.Code.UNAVAILABLE);
        eqMetricInstrumentName("grpc.lb.rls.default_target_picks"),
    public void requestConnection() {
        .start());
        .build());
  private final class FakeHelper extends Helper {
    rescueSubchannel.updateState(ConnectivityStateInfo.forNonError(ConnectivityState.READY));
    int times = 1;
    inOrder.verifyNoMoreInteractions();
