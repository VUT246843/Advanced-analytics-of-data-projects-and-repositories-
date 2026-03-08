import static org.mockito.AdditionalAnswers.delegatesTo;
    OrcaOobUtil.setListener(created, mockOrcaListener0, SHORT_INTERVAL_CONFIG);
                }
    assertThat(subchannels[0].logs).isEmpty();
    verifyNoMoreInteractions(origHelper);
    verify(mockStateListeners[0]).onSubchannelState(eq(ConnectivityStateInfo.forNonError(READY)));
      inOrder
        .onSubchannelState(eq(ConnectivityStateInfo.forNonError(READY)));
    assertThat(orcaServiceImps[0].calls.peek().request)
    assertThat(childReportCaptor.getValue()).isSameInstanceAs(parentReportCaptor.getValue());
          }
        "DEBUG: ORCA reporting stream closed with " + Status.OK + ", backoff in 11"
      checkState(index >= 0, "addrs " + args.getAddresses() + " not found");
    @Override

      assertThat(createArgsCaptor.getValue().getAttributes().get(SUBCHANNEL_ATTR_KEY))
    verifyNoInteractions(backoffPolicyProvider);
      SubchannelStateListener mockStateListener = mockStateListeners[i];
import io.grpc.Context;

      SubchannelStateListener mockStateListener = mockStateListeners[i];
      assertThat(createArgsCaptor.getValue().getAddresses()).isEqualTo(eagLists[i]);
      return fakeClock.getScheduledExecutorService();
  public void updateReportingIntervalWhenRpcPendingRetry() {
  @Rule public final GrpcCleanupRule cleanupRule = new GrpcCleanupRule();
    ServerSideCall serverCall = orcaServiceImp.calls.poll();
    verifyNoInteractions(backoffPolicyProvider);

    final Subchannel created = createSubchannel(orcaHelper, 0, Attributes.EMPTY);
            origHelper,
                    CreateSubchannelArgs.newBuilder()
    // Only parent helper's listener receives the report.
        "DEBUG: ORCA reporting stream closed with " + Status.OK + ", backoff in 11" + " ns");
    Subchannel childSubchannel = createSubchannel(childHelper, 0, Attributes.EMPTY);
    } catch (IllegalArgumentException ex) {
      ServerSideCall serverCall = orcaServiceImps[i].calls.peek();
    // Sets report interval before creating a Subchannel, reporting starts right after suchannel
      List<EquivalentAddressGroup> eagList = Arrays.asList(eag);
import com.google.protobuf.util.Durations;
package io.grpc.xds.orca;
    }

      }

  public void policiesReceiveSameReportIndependently() {


      eagLists[i] = eagList;
      ManagedChannel channel =
        "DEBUG: Starting ORCA reporting for " + subchannels[0].getAllAddresses());
  @SuppressWarnings({"rawtypes", "unchecked"})
                public void cancelled(Context ctx) {
    inOrder.verify(backoffPolicy1).nextBackoffNanos();
      final ServerSideCall call = new ServerSideCall(request, responseObserver);
  private static OrcaLoadReportRequest buildOrcaRequestFromConfig(
    final Channel channel;
    @Override
  private static final OrcaReportingConfig MEDIUM_INTERVAL_CONFIG =


  private final ManagedChannel[] channels = new ManagedChannel[NUM_SUBCHANNELS];

  }
    assertThat(orcaServiceImps[0].calls).hasSize(1);
    assertLog(subchannel.logs,
          protected Helper delegate() {
import static org.mockito.Mockito.verifyNoMoreInteractions;
  }
        "DEBUG: Starting ORCA reporting for " + subchannels[0].getAllAddresses());
        "DEBUG: Starting ORCA reporting for " + subchannel.getAllAddresses());
          .isEqualTo(subchannelAttrValue);
  }
      OrcaReportingConfig.newBuilder().setReportInterval(1232L, TimeUnit.MILLISECONDS).build();
import io.grpc.testing.GrpcCleanupRule;
      new Thread.UncaughtExceptionHandler() {
  public void updateReportingIntervalBeforeSubchannelReady() {
import io.grpc.LoadBalancer;
          .isEqualTo(subchannelAttrValue);
      verifyNoMoreInteractions(mockStateListener);
    for (int i = 0; i < NUM_SUBCHANNELS; i++) {
                        .build());
  private void setOrcaReportConfig(
    OrcaReportingConfig rebuildedConfig = config.toBuilder().build();
    syncContext.execute(
 * you may not use this file except in compliance with the License.
  }
      verify(origHelper, times(i + 1)).createSubchannel(createArgsCaptor.capture());
    assertThat(fakeClock.getPendingTasks()).isEmpty();
          @Override
      if (subchannels[i] != null) {
      cleanupRule.register(
      Context.current()
  private final OpenRcaServiceImp[] orcaServiceImps = new OpenRcaServiceImp[NUM_SUBCHANNELS];
    OrcaOobUtil.setListener(childSubchannel, mockOrcaListener2, SHORT_INTERVAL_CONFIG);

      serverCall.responseObserver.onNext(report);

    public void shutdown() {
      inOrder
    assertThat(subchannel.logs).containsExactly(
      assertThat(orcaServiceImp.calls).hasSize(1);
    verifyRetryAfterNanos(inOrder, orcaServiceImp, 12);
    public SynchronizationContext getSynchronizationContext() {
          + "stream enabled. Try to use a subchannel created by OrcaOobUtil.OrcaHelper.");

      OpenRcaServiceImp orcaServiceImp = orcaServiceImps[i];
    public ScheduledExecutorService getScheduledExecutorService() {
        };
      deliverSubchannelState(i, ConnectivityStateInfo.forNonError(CONNECTING));
        public void uncaughtException(Thread t, Throwable e) {

 * limitations under the License.
    verify(origHelper, atLeast(0)).getSynchronizationContext();
    verifyNoMoreInteractions(mockOrcaListener0);
            s.start(mockStateListeners[index]);
    assertThat(orcaServiceImps[0].calls).hasSize(1);

    for (int i = 0; i < NUM_SUBCHANNELS; i++) {
    OrcaOobUtil.setListener(created, null, SHORT_INTERVAL_CONFIG);
    assertThat(unwrap(created)).isSameInstanceAs(subchannels[0]);
        "DEBUG: Starting ORCA reporting for " + subchannels[0].getAllAddresses());
    @Override
      long nanos) {
        "DEBUG: Starting ORCA reporting for " + subchannel.getAllAddresses());
          .verify(mockStateListener)
import org.mockito.ArgumentCaptor;
    deliverSubchannelState(0, ConnectivityStateInfo.forNonError(IDLE));
    assertThat(orcaServiceImps[0].calls).hasSize(1);
import io.grpc.util.ForwardingLoadBalancerHelper;
    try {
    @Override
  }
    // Both helper receives the same report instance.
      calls.add(call);
      return subchannel;
import com.github.xds.service.orca.v3.OrcaLoadReportRequest;
          public void log(ChannelLogLevel level, String template, Object... args) {
import io.grpc.internal.FakeClock;
      this.stateListener = listener;
      assertThat(subchannel.logs).isEmpty();
import io.grpc.LoadBalancer.Subchannel;

  @Mock
        .isEqualTo(buildOrcaRequestFromConfig(SHORT_INTERVAL_CONFIG));
    assertThat(orcaServiceImp.calls).hasSize(0);

    ArgumentCaptor<CreateSubchannelArgs> createArgsCaptor =
    verify(mockStateListeners[0]).onSubchannelState(eq(ConnectivityStateInfo.forNonError(READY)));
          Attributes.newBuilder().set(SUBCHANNEL_ATTR_KEY, subchannelAttrValue).build();
import org.junit.runners.JUnit4;
            return subchannel;
      verifyNoMoreInteractions(mockStateListener);
      inOrder.verify(mockStateListener)
            fakeClock.getStopwatchSupplier());
        OrcaOobUtil.newOrcaReportingHelper(
import java.util.concurrent.TimeUnit;
      return syncContext;
    OrcaOobUtil.setListener(created, mockOrcaListener0, SHORT_INTERVAL_CONFIG);
import java.util.Random;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          }
    // Retry task will be canceled and restarts new RPC immediately.
    @Override
          @Override

      assertThat(serverCall.request).isEqualTo(buildOrcaRequestFromConfig(SHORT_INTERVAL_CONFIG));
  private static FakeSubchannel unwrap(Subchannel s) {
      OrcaLoadReport report = OrcaLoadReport.getDefaultInstance();
    assertLog(subchannels[0].logs, "DEBUG: Received an ORCA report: " + report);
import io.grpc.inprocess.InProcessServerBuilder;
        .isEqualTo(buildOrcaRequestFromConfig(SHORT_INTERVAL_CONFIG));
    SubchannelStateListener mockStateListener = mockStateListeners[0];
    assertThat(orcaServiceImps[0].calls.peek().request)
    assertLog(subchannels[0].logs,
          @Override
        "DEBUG: Starting ORCA reporting for " + subchannel.getAllAddresses());
      verifyNoMoreInteractions(mockOrcaListener1);
    public void start(SubchannelStateListener listener) {
    assertThat(orcaServiceImps[0].calls.poll().cancelled).isTrue();
          new EquivalentAddressGroup(new FakeSocketAddress("address-" + i));
  }

      assertThat(unwrap(((SubchannelImpl) created).delegate())).isSameInstanceAs(subchannels[i]);

  public void updateReportingIntervalBeforeCreatingSubchannel() {
      OrcaReportingConfig.newBuilder().setReportInterval(5L, TimeUnit.NANOSECONDS).build();

            .build();
    // ORCA reporting does not start until underlying Subchannel is READY.
      assertLog(subchannel.logs, "DEBUG: Received an ORCA report: " + report);
    }
    }
        "DEBUG: Starting ORCA reporting for " + subchannels[0].getAllAddresses());
        .isEqualTo(SHORT_INTERVAL_CONFIG.getReportIntervalNanos());

import io.grpc.EquivalentAddressGroup;
      this.name = name;
      return eagList;

        };
    Subchannel created = createSubchannel(orcaHelper, 0, Attributes.EMPTY);
          "DEBUG: Starting ORCA reporting for " + subchannel.getAllAddresses());
          public void log(ChannelLogLevel level, String msg) {
        .isEqualTo(buildOrcaRequestFromConfig(MEDIUM_INTERVAL_CONFIG));
    assertThat(orcaServiceImps[0].calls.peek().cancelled).isFalse();
    assertThat(orcaServiceImps[0].calls).hasSize(1);
  }
      assertThat(serverCall.cancelled).isFalse();
    }
                        .setAttributes(attrs)
        .isEqualTo(buildOrcaRequestFromConfig(SHORT_INTERVAL_CONFIG));
      deliverSubchannelState(i, ConnectivityStateInfo.forNonError(CONNECTING));

    // Server closes the ORCA reporting RPC after a response, will restart immediately.

    OrcaReportingConfig config =
    when(backoffPolicy1.nextBackoffNanos()).thenReturn(11L, 21L);
      fail("Update orca listener on non-orca subchannel should fail");
import static io.grpc.ConnectivityState.IDLE;
    // Parent helper wants reporting to be more frequent than its current setting while it is still
    public ChannelLogger getChannelLogger() {
            newSubchannel.set(s);
    assertLog(subchannels[0].logs,
      // Simulate an ORCA service response. Registered listener will receive an ORCA report for
    assertThat(subchannels[0].logs).isEmpty();
 * You may obtain a copy of the License at
    ServerSideCall(OrcaLoadReportRequest request, StreamObserver<OrcaLoadReport> responseObserver) {
    FakeSubchannel subchannel = subchannels[0];
          }
    assertLog(subchannels[0].logs,
      String subchannelAttrValue = "eag attr " + i;
        "DEBUG: Starting ORCA reporting for " + subchannels[0].getAllAddresses());

            + " ns");
      for (int i = 0; i < NUM_SUBCHANNELS; i++) {
    }
    OrcaOobUtil.setListener(created, mockOrcaListener0, SHORT_INTERVAL_CONFIG);
    @Override

    ArgumentCaptor<MetricReport> parentReportCaptor = ArgumentCaptor.forClass(MetricReport.class);
    }
    inOrder.verify(backoffPolicy2).nextBackoffNanos();
import io.grpc.SynchronizationContext;
    verify(mockStateListeners[0]).onSubchannelState(eq(ConnectivityStateInfo.forNonError(READY)));

      InOrder inOrder = inOrder(mockStateListener);
    @Override
    for (int i = 0; i < NUM_SUBCHANNELS; i++) {
    public void updateBalancingState(ConnectivityState newState, SubchannelPicker newPicker) {
    return newSubchannel.get();

/**
      FakeSubchannel subchannel = subchannels[i];
        subchannels[i].shutdown();
    assertLog(subchannel.logs, "DEBUG: Received an ORCA report: " + report);
    assertThat(fakeClock.getPendingTasks()).isEmpty();
      deliverSubchannelState(i, ConnectivityStateInfo.forNonError(READY));
  public void tearDown() {

    String str = config.toString();
      ServerSideCall serverCall = orcaServiceImp.calls.peek();
    // ORCA reporting RPC restarts and the the real report interval is adjusted.
import static io.grpc.ConnectivityState.READY;
      FakeSubchannel subchannel = new FakeSubchannel(index, args, channels[index]);


      throw new AssertionError("Should not be called");
    final int index;

    // Configuring with the same report interval again does not restart ORCA RPC.
        OrcaReportingConfig.newBuilder()
  }
  @Mock private BackoffPolicy backoffPolicy2;
    @Override

    // Calling createSubchannel() on child helper correctly passes augmented CreateSubchannelArgs
    public List<EquivalentAddressGroup> getAllAddresses() {
      OrcaOobUtil.setListener(created, mockOrcaListener1, SHORT_INTERVAL_CONFIG);
    public void requestConnection() {
import org.junit.Rule;
  private final class FakeHelper extends Helper {
    assertLog(subchannels[0].logs,
    }
    }
import org.mockito.InOrder;
      final OrcaReportingConfig config) {
    final String name;
      channels[i] = channel;
    Subchannel created = createSubchannel(childHelper, 0, Attributes.EMPTY);
  @Test


      checkState(subchannels[index] == null, "subchannels[" + index + "] already created");
    when(backoffPolicy2.nextBackoffNanos()).thenReturn(12L, 22L);
  private LoadBalancer.Helper parentHelper;
}
          }
    // Make reporting less frequent.
    final Attributes attrs;
        "DEBUG: Starting ORCA reporting for " + subchannel.getAllAddresses());
  @Test
    assertLog(subchannel.logs,
        OrcaLoadReportRequest request, StreamObserver<OrcaLoadReport> responseObserver) {
      new SubchannelStateListener[NUM_SUBCHANNELS];
    // less frequent than parent helper. Nothing should happen on existing RPC.

      verify(mockStateListener).onSubchannelState(eq(ConnectivityStateInfo.forNonError(READY)));
    // to origHelper.
              InProcessChannelBuilder.forName("orca-reporting-test-" + i).directExecutor().build());
import static com.google.common.base.Preconditions.checkNotNull;
import io.grpc.LoadBalancer.SubchannelPicker;
          .verify(mockStateListener).onSubchannelState(eq(ConnectivityStateInfo.forNonError(IDLE)));
  private Subchannel createSubchannel(final Helper helper, final int index,
import io.grpc.ChannelLogger;
        "DEBUG: Starting ORCA reporting for " + subchannels[0].getAllAddresses());
    inOrder.verifyNoMoreInteractions();
      String subchannelAttrValue = "eag attr " + i;
        MEDIUM_INTERVAL_CONFIG);
    public ManagedChannel createOobChannel(EquivalentAddressGroup eag, String authority) {
    verifyNoMoreInteractions(mockOrcaListener0);

  private static void assertLog(List<String> logs, String expectedLog) {
  private final SynchronizationContext syncContext = new SynchronizationContext(
    deliverSubchannelState(0, ConnectivityStateInfo.forNonError(READY));
    FakeSubchannel(int index, CreateSubchannelArgs args, Channel channel) {
  @Test
      this.eagList = args.getAddresses();
              .addService(orcaServiceImps[i])
  }
import static org.mockito.ArgumentMatchers.eq;
    assertThat(orcaServiceImps[0].calls.poll().request)
      checkState(this.stateListener == null);
            logs.add(level + ": " + msg);
        "ERROR: OpenRcaService disabled: " + Status.UNIMPLEMENTED);
import io.grpc.inprocess.InProcessChannelBuilder;
 * Unless required by applicable law or agreed to in writing, software
    deliverSubchannelState(0, ConnectivityStateInfo.forNonError(READY));
  private static final int NUM_SUBCHANNELS = 2;
    assertThat(logs).contains(expectedLog);
    verify(mockStateListeners[0]).onSubchannelState(eq(ConnectivityStateInfo.forNonError(READY)));
        "DEBUG: Starting ORCA reporting for " + subchannel.getAllAddresses());
    assertLog(subchannels[0].logs,

  public void singlePolicyTypicalWorkflow() {
import io.grpc.LoadBalancer.Helper;
              OrcaPerRequestUtil.fromOrcaLoadReport(report))));
      inOrder.verify(mockStateListener)
    int interval = new Random().nextInt(Integer.MAX_VALUE);
    // Server closes the ORCA reporting RPC with an error, will start backoff sequence 2 (12ns).
    InOrder inOrder = inOrder(mockStateListener, mockOrcaListener0, backoffPolicyProvider,
    OrcaOobUtil.setListener(savedParentSubchannel, mockOrcaListener1, SHORT_INTERVAL_CONFIG);
    ArgumentCaptor<CreateSubchannelArgs> createArgsCaptor =
        .onLoadReport(parentReportCaptor.capture());
          .onSubchannelState(eq(ConnectivityStateInfo.forNonError(IDLE)));
  private static final Attributes.Key<String> SUBCHANNEL_ATTR_KEY =
          .onSubchannelState(eq(ConnectivityStateInfo.forNonError(CONNECTING)));
    final OrcaLoadReportRequest request;
        "DEBUG: Starting ORCA reporting for " + subchannels[0].getAllAddresses());
    verify(mockStateListeners[0]).onSubchannelState(eq(ConnectivityStateInfo.forNonError(READY)));
            parentHelper,
import static org.mockito.ArgumentMatchers.argThat;
          index = i;
      ServerSideCall serverCall = orcaServiceImp.calls.peek();
    inOrder.verify(mockOrcaListener0).onLoadReport(
        backoffPolicy1, backoffPolicy2);
    verifyNoMoreInteractions(mockStateListener, mockOrcaListener0, backoffPolicyProvider,
      throw new AssertionError("Should not be called");
          }
    verify(mockOrcaListener2)
    // The real report interval to be requested is the minimum of intervals requested by helpers.
    assertThat(orcaServiceImps[0].calls).isEmpty();
    deliverSubchannelState(0, ConnectivityStateInfo.forNonError(READY));
public class OrcaOobUtilTest {
import java.util.ArrayDeque;
  private FakeSubchannel[] subchannels = new FakeSubchannel[NUM_SUBCHANNELS];
    }
import java.util.Queue;
        "DEBUG: ORCA reporting stream closed with " + Status.UNAVAILABLE + ", backoff in 12"
    assertThat(orcaServiceImps[0].calls).isEmpty();
      orcaServiceImps[i] = new OpenRcaServiceImp();
    assertThat(orcaServiceImps[0].calls.poll().cancelled).isTrue();
      SubchannelStateListener mockStateListener = mockStateListeners[i];
    assertThat(orcaServiceImps[0].calls).isEmpty();
      verify(mockOrcaListener0, times(i + 1)).onLoadReport(
    OrcaOobUtil.setListener(created, mockOrcaListener0, SHORT_INTERVAL_CONFIG);
      OrcaLoadReport report = OrcaLoadReport.getDefaultInstance();

      OrcaReportingConfig config) {
import com.github.xds.data.orca.v3.OrcaLoadReport;
    SubchannelStateListener stateListener;
import static org.junit.Assert.fail;
import io.grpc.Attributes;
      // each backend.
      subchannel.shutdown();
        argThat(new OrcaPerRequestUtilTest.MetricsReportMatcher(
  private OrcaOobReportListener mockOrcaListener1;
    assertThat(OrcaPerRequestUtilTest.reportEqual(parentReportCaptor.getValue(),
  }
  }
      verifyNoMoreInteractions(mockStateListener);
        new ChannelLogger() {
 * Copyright 2019 The gRPC Authors

    verifyNoInteractions(backoffPolicyProvider);
    // Parent helper wants reporting to be less frequent.
    deliverSubchannelState(0, ConnectivityStateInfo.forNonError(READY));
  public void reportingNotStartedUntilConfigured() {
import io.grpc.ConnectivityStateInfo;
    for (int i = 0; i < NUM_SUBCHANNELS; i++) {
import io.grpc.internal.BackoffPolicy;
  private static final OrcaReportingConfig LONG_INTERVAL_CONFIG =
  @Test
      deliverSubchannelState(i, ConnectivityStateInfo.forTransientFailure(Status.UNAVAILABLE));
                  call.cancelled = true;
    assertThat(orcaServiceImps[0].calls).hasSize(1);
import io.grpc.LoadBalancer.CreateSubchannelArgs;
  public void orcReportingDisabledWhenServiceNotImplemented() {
    OrcaOobUtil.setListener(created, mockOrcaListener0, LONG_INTERVAL_CONFIG);
                helper.createSubchannel(
    }
    subchannel.logs.clear();
    assertLog(subchannels[0].logs,
      subchannel.shutdown();
    fakeClock.forwardNanos(nanos - 1);

 *     http://www.apache.org/licenses/LICENSE-2.0
            .isEqualTo(buildOrcaRequestFromConfig(SHORT_INTERVAL_CONFIG));
  }
      InOrder inOrder = inOrder(mockStateListener);
    deliverSubchannelState(0, ConnectivityStateInfo.forNonError(READY));
    verifyNoMoreInteractions(mockOrcaListener2);
            backoffPolicyProvider,
      verifyNoMoreInteractions(mockOrcaListener0);
      return attrs;
    private final ChannelLogger logger =
    assertThat(fakeClock.getPendingTasks()).hasSize(1);

      assertThat(serverCall.request).isEqualTo(buildOrcaRequestFromConfig(SHORT_INTERVAL_CONFIG));
    assertThat(fakeClock.getPendingTasks()).isEmpty();
    public String getAuthority() {

    return (FakeSubchannel) ((SubchannelImpl) s).delegate();

        .verify(mockStateListener).onSubchannelState(eq(ConnectivityStateInfo.forNonError(READY)));
  @Test
    OrcaOobUtil.setListener(savedParentSubchannel, mockOrcaListener0, MEDIUM_INTERVAL_CONFIG);
      Attributes.Key.create("subchannel-attr-for-test");
    verify(mockStateListeners[0])
      this.request = request;
  }
          break;
    @Override
    assertLog(subchannel.logs,
        .isEqualTo(MEDIUM_INTERVAL_CONFIG.getReportIntervalNanos());
 */
    verify(mockStateListeners[0])
      this.channel = checkNotNull(channel);
    assertThat(orcaServiceImps[0].calls.peek().request)
        .onLoadReport(childReportCaptor.capture());
      throw new AssertionError("Should not be called");

    assertLog(subchannels[0].logs,
      assertThat(orcaServiceImp.calls).hasSize(1);
    final StreamObserver<OrcaLoadReport> responseObserver;
          argThat(new OrcaPerRequestUtilTest.MetricsReportMatcher(
    assertThat(config.getReportIntervalNanos()).isEqualTo(TimeUnit.MICROSECONDS.toNanos(interval));
    boolean cancelled;
  }
      verify(mockOrcaListener1, times(i + 1)).onLoadReport(
    assertThat(orcaServiceImp.calls).hasSize(1);
  }
 *

import java.util.Arrays;


    }



    assertThat(orcaServiceImps[0].calls.poll().request)
          .onSubchannelState(eq(ConnectivityStateInfo.forNonError(CONNECTING)));
    verify(mockOrcaListener1).onLoadReport(parentReportCaptor.capture());
            Subchannel s =
    assertThat(orcaServiceImp.calls).isEmpty();
    OrcaOobUtil.setListener(subchannel, listener, config);
    verify(mockOrcaListener0).onLoadReport(
    // Server closes the ORCA reporting RPC with an error, will continue backoff sequence 1 (21ns).
    @Override
    assertThat(unwrap(created)).isSameInstanceAs(subchannels[0]);
import com.google.common.util.concurrent.MoreExecutors;

      deliverSubchannelState(i, ConnectivityStateInfo.forNonError(IDLE));
      // each backend.
    OrcaOobUtil.setListener(created, mockOrcaListener0, SHORT_INTERVAL_CONFIG);
    parentHelper =
import org.mockito.Mock;
            OrcaPerRequestUtil.fromOrcaLoadReport(report))));
    assertThat(orcaServiceImps[0].calls.poll().cancelled).isTrue();
    serverCall.responseObserver.onNext(report);
    assertLog(subchannels[0].logs,
    deliverSubchannelState(0, ConnectivityStateInfo.forNonError(READY));
import io.grpc.stub.StreamObserver;

  @Before
  public void setUp() throws Exception {
      verifyNoMoreInteractions(mockOrcaListener0);
          @Override
    }
import org.mockito.junit.MockitoRule;
        "DEBUG: Starting ORCA reporting for " + subchannel.getAllAddresses());
  private LoadBalancer.Helper orcaHelper;
    when(backoffPolicyProvider.get()).thenReturn(backoffPolicy1, backoffPolicy2);
    assertThat(subchannels[0].logs).isEmpty();
    assertLog(subchannel.logs,
    deliverSubchannelState(0, ConnectivityStateInfo.forNonError(READY));
    inOrder.verify(backoffPolicy1).nextBackoffNanos();
    }
      assertLog(subchannel.logs,

    verifyRetryAfterNanos(inOrder, orcaServiceImp, 11);
  @Mock
      });
  private final FakeClock fakeClock = new FakeClock();
        }
  public void updateListenerThrows() {
    // Re-connecting on Subchannel will reset the "disabled" flag and restart ORCA reporting.
        backoffPolicy1, backoffPolicy2);
      serverCall.responseObserver.onNext(report);
    }
          .onSubchannelState(eq(ConnectivityStateInfo.forTransientFailure(Status.UNAVAILABLE)));
    assertThat(orcaServiceImps[0].calls.peek().request)
import static com.google.common.base.Preconditions.checkState;
    }
    // Server closes the RPC without response, client will retry with backoff.
      final OrcaOobReportListener listener,
    // ORCA reporting does not start until underlying Subchannel is READY.
    assertThat(Durations.toNanos(orcaServiceImps[0].calls.poll().request.getReportInterval()))
    assertThat(serverCall.request).isEqualTo(buildOrcaRequestFromConfig(SHORT_INTERVAL_CONFIG));
    assertLog(subchannel.logs, "DEBUG: Received an ORCA report: " + report);
    assertThat(subchannels[0].logs).isEmpty();
    OrcaOobUtil.setListener(created, mockOrcaListener0, SHORT_INTERVAL_CONFIG);
    }
      throw new AssertionError("Should not be called");
    subchannel.logs.clear();

        "DEBUG: Starting ORCA reporting for " + subchannels[0].getAllAddresses());
    assertLog(subchannels[0].logs,
      }



import static com.google.common.truth.Truth.assertThat;
    inOrder.verify(backoffPolicyProvider).get();
  }
import io.grpc.xds.orca.OrcaOobUtil.OrcaReportingConfig;
      assertThat(subchannel.logs).isEmpty();
    for (int i = 0; i < NUM_SUBCHANNELS; i++) {
    assertThat(Durations.toNanos(orcaServiceImps[0].calls.peek().request.getReportInterval()))
  public void twoLevelPoliciesTypicalWorkflow() {
        "DEBUG: Starting ORCA reporting for " + subchannels[0].getAllAddresses());
      FakeSubchannel subchannel = subchannels[i];
import io.grpc.LoadBalancer.SubchannelStateListener;
  }



  private static final class FakeSocketAddress extends SocketAddress {
    verify(mockStateListener).onSubchannelState(eq(ConnectivityStateInfo.forNonError(READY)));

  private final class FakeSubchannel extends Subchannel {
        .isEqualTo(buildOrcaRequestFromConfig(LONG_INTERVAL_CONFIG));
      assertThat(orcaServiceImps[i].calls).hasSize(1);
import static org.mockito.Mockito.inOrder;
    }

  @Test
      this.responseObserver = responseObserver;
  private void deliverSubchannelState(final int index, final ConnectivityStateInfo newState) {
        .isEqualTo(buildOrcaRequestFromConfig(LONG_INTERVAL_CONFIG));
        OrcaPerRequestUtil.fromOrcaLoadReport(report))).isTrue();
    assertLog(subchannel.logs,

import com.github.xds.service.orca.v3.OpenRcaServiceGrpc;
    Subchannel created = createSubchannel(orcaHelper, 0, Attributes.EMPTY);
    assertThat(orcaServiceImps[0].calls).hasSize(1);
    public Attributes getAttributes() {
      this.index = index;
    orcaServiceImp.calls.peek().responseObserver.onNext(report);
      FakeSubchannel subchannel = subchannels[i];
            .onSubchannelState(eq(ConnectivityStateInfo.forNonError(READY)));
    verify(mockStateListeners[0]).onSubchannelState(eq(ConnectivityStateInfo.forNonError(READY)));
    OrcaOobUtil.setListener(created, mockOrcaListener0,
          argThat(new OrcaPerRequestUtilTest.MetricsReportMatcher(
    assertThat(orcaServiceImp.calls).hasSize(1);
            fakeClock.getStopwatchSupplier());
  @Test
    childHelper =
    assertThat(str).contains("reportIntervalNanos=");
      return logger;
      mockStateListeners[i] = mock(SubchannelStateListener.class);
          cleanupRule.register(
  private OrcaOobReportListener mockOrcaListener2;
    orcaServiceImp.calls.poll().responseObserver.onError(Status.UNAVAILABLE.asException());
        .isEqualTo(buildOrcaRequestFromConfig(SHORT_INTERVAL_CONFIG));
        "DEBUG: Starting ORCA reporting for " + subchannels[0].getAllAddresses());
 */
  }
    orcaServiceImps[0].calls.peek().responseObserver.onNext(report);
  private final List<EquivalentAddressGroup>[] eagLists = new List[NUM_SUBCHANNELS];
            "DEBUG: Starting ORCA reporting for " + subchannels[0].getAllAddresses());

 * See the License for the specific language governing permissions and
          throw new AssertionError(e);
    }
            + " ns");
            savedParentSubchannel = subchannel;
  private static final class OpenRcaServiceImp extends OpenRcaServiceGrpc.OpenRcaServiceImplBase {
  private void verifyRetryAfterNanos(InOrder inOrder, OpenRcaServiceImp orcaServiceImp,
import io.grpc.Channel;
          }
    OrcaOobUtil.setListener(created, mockOrcaListener0, LONG_INTERVAL_CONFIG);
    verifyNoInteractions(backoffPolicyProvider);
    logs.clear();
    Subchannel created = createSubchannel(orcaHelper, 0, Attributes.EMPTY);
    // Now child helper also wants to receive reports.
    assertLog(subchannels[0].logs,


    Subchannel created = createSubchannel(orcaHelper, 0, Attributes.EMPTY);
        .isEqualTo(TimeUnit.MICROSECONDS.toNanos(interval));
    verify(mockOrcaListener1, times(2))
  }
      assertThat(createArgsCaptor.getValue().getAddresses()).isEqualTo(eagLists[i]);
    // Make reporting more frequent.
import static org.mockito.Mockito.verify;
      ServerSideCall serverCall = orcaServiceImps[i].calls.peek();
    orcaServiceImp.calls.poll().responseObserver.onCompleted();
      // Simulate an ORCA service response. Registered listener will receive an ORCA report for
    verify(mockStateListeners[0])
    final AtomicReference<Subchannel> newSubchannel = new AtomicReference<>();

        OrcaOobUtil.newOrcaReportingHelper(

    }
      verifyNoMoreInteractions(mockStateListener);
    }
import io.grpc.Status;
    for (int i = 0; i < NUM_SUBCHANNELS; i++) {
    assertThat(fakeClock.getPendingTasks()).isEmpty();
    assertThat(orcaServiceImps[0].calls.peek().cancelled).isFalse();
    public Subchannel createSubchannel(CreateSubchannelArgs args) {
    // No helper sets ORCA reporting interval, so load reporting is not started.
    deliverSubchannelState(0, ConnectivityStateInfo.forNonError(READY));
        .build();
    assertThat(orcaServiceImp.calls).hasSize(1);
    orcaServiceImps[0].calls.poll().responseObserver.onCompleted();
  public void orcaReportingConfig_construct() {
    // Server closes the ORCA reporting RPC without any response, will start backoff
      assertThat(ex.getMessage()).isEqualTo("Subchannel does not have orca Out-Of-Band "
            subchannels[index].stateListener.onSubchannelState(newState);
  }
    // Make reporting less frequent.
    OrcaOobUtil.setListener(created, mockOrcaListener1, SHORT_INTERVAL_CONFIG);
          public Subchannel createSubchannel(CreateSubchannelArgs args) {
  @After
    deliverSubchannelState(0, ConnectivityStateInfo.forNonError(READY));

    assertThat(orcaServiceImps[0].calls.poll().request)
    return OrcaLoadReportRequest.newBuilder()
    OrcaLoadReport report = OrcaLoadReport.getDefaultInstance();

    OrcaOobUtil.setListener(created, mockOrcaListener0, LONG_INTERVAL_CONFIG);
import java.util.List;
    assertThat(orcaServiceImps[0].calls).hasSize(1);
    @Override
                @Override
import java.util.concurrent.atomic.AtomicReference;
    }
    serverCall = orcaServiceImp.calls.poll();
      verify(mockStateListener).onSubchannelState(eq(ConnectivityStateInfo.forNonError(SHUTDOWN)));
        argThat(new OrcaPerRequestUtilTest.MetricsReportMatcher(
import static org.mockito.Mockito.when;
    assertThat(orcaServiceImps[0].calls).hasSize(1);
  @Test
  private Subchannel savedParentSubchannel;
    assertLog(subchannels[0].logs, "DEBUG: Received an ORCA report: " + report);
  }
    verifyRetryAfterNanos(inOrder, orcaServiceImp, 21);
    }
    assertThat(orcaServiceImps[0].calls.poll().cancelled).isTrue();
      // Shutting down the subchannel will cancel the ORCA reporting RPC.
import java.net.SocketAddress;
import io.grpc.Context.CancellationListener;
    @Override
    assertLog(subchannel.logs,
import static org.mockito.Mockito.times;
  @Mock
import io.grpc.xds.orca.OrcaOobUtil.OrcaOobReportListener;
      assertThat(unwrap(created)).isSameInstanceAs(subchannels[i]);



    assertThat(orcaServiceImps[0].calls).hasSize(1);

    verify(origHelper, atLeast(0)).getSynchronizationContext();
    assertThat(orcaServiceImps[0].calls).isEmpty();

    @Override
  @Test
      assertThat(subchannel.logs).isEmpty();
import io.grpc.xds.orca.OrcaOobUtil.SubchannelImpl;
      assertThat(createArgsCaptor.getValue().getAttributes().get(SUBCHANNEL_ATTR_KEY))
    final List<EquivalentAddressGroup> eagList;

import static org.mockito.Mockito.mock;
    inOrder.verify(backoffPolicyProvider).get();
        .isEqualTo(buildOrcaRequestFromConfig(SHORT_INTERVAL_CONFIG));
    for (int i = 0; i < NUM_SUBCHANNELS; i++) {
    orcaServiceImp.calls.poll().responseObserver.onError(Status.UNAVAILABLE.asException());
@RunWith(JUnit4.class)
        ArgumentCaptor.forClass(CreateSubchannelArgs.class);
    assertLog(subchannels[0].logs,
      Subchannel created = createSubchannel(childHelper, i, attrs);
  private OrcaOobReportListener mockOrcaListener0;
      EquivalentAddressGroup eag =

    final Queue<ServerSideCall> calls = new ArrayDeque<>();

          Attributes.newBuilder().set(SUBCHANNEL_ATTR_KEY, subchannelAttrValue).build();
  }
        });
              .start());
    // Parent helper requests ORCA reports with a certain interval, load reporting starts.
  public void removeListener() {
    OrcaLoadReport report = OrcaLoadReport.getDefaultInstance();
    fakeClock.forwardNanos(1);
            OrcaPerRequestUtil.fromOrcaLoadReport(report))));
import org.junit.runner.RunWith;
      assertThat(subchannel.logs).isEmpty();

            return orcaHelper;
import org.junit.Before;
              MoreExecutors.directExecutor());
    for (int i = 0; i < NUM_SUBCHANNELS; i++) {
  @Test
    assertThat(orcaServiceImps[0].calls.peek().request)
      deliverSubchannelState(i, ConnectivityStateInfo.forNonError(IDLE));
    @Override
  @Mock private BackoffPolicy.Provider backoffPolicyProvider;
    ArgumentCaptor<MetricReport> childReportCaptor = ArgumentCaptor.forClass(MetricReport.class);
    orcaServiceImps[0].calls.peek().responseObserver.onNext(report);
    }
  public void reportWithMostFrequentIntervalRequested() {
      assertThat(serverCall.cancelled).isTrue();
    assertThat(rebuildedConfig.getReportIntervalNanos())
        .onSubchannelState(eq(ConnectivityStateInfo.forNonError(READY)));
      assertThat(orcaServiceImp.calls).isEmpty();
            backoffPolicyProvider,
    OpenRcaServiceImp orcaServiceImp = orcaServiceImps[0];
      verify(mockStateListener).onSubchannelState(eq(ConnectivityStateInfo.forNonError(SHUTDOWN)));
  private final SubchannelStateListener[] mockStateListeners =
import static org.mockito.Mockito.verifyNoInteractions;
      return channel;
        "DEBUG: ORCA reporting stream closed with " + Status.OK + ", backoff in 0" + " ns",
/*
    serverCall.responseObserver.onError(Status.UNIMPLEMENTED.asException());
      // Shutting down the subchannel will cancel the ORCA reporting RPC.
import java.util.concurrent.ScheduledExecutorService;
      assertLog(subchannel.logs,

    }
      OrcaOobUtil.setListener(subchannels[0], mockOrcaListener1, MEDIUM_INTERVAL_CONFIG);
              .directExecutor()
      verifyNoMoreInteractions(mockOrcaListener1, mockOrcaListener2);
    inOrder

    assertThat(orcaServiceImps[0].calls).hasSize(1);
        "DEBUG: Starting ORCA reporting for " + subchannels[0].getAllAddresses());
  private LoadBalancer.Helper childHelper;

      assertThat(serverCall.cancelled).isTrue();
    }
      this.attrs = args.getAttributes();
    OrcaOobUtil.setListener(created, mockOrcaListener1, MEDIUM_INTERVAL_CONFIG);
      int index = -1;
      verifyNoMoreInteractions(mockOrcaListener2);
    // Calling createSubchannel() on orcaHelper correctly passes augmented CreateSubchannelArgs
    OpenRcaServiceImp orcaServiceImp = orcaServiceImps[0];
    assertThat(subchannels[0].logs).isEmpty();

import org.junit.Test;
        .isEqualTo(buildOrcaRequestFromConfig(SHORT_INTERVAL_CONFIG));
  }
    assertLog(subchannel.logs,
      SubchannelStateListener mockStateListener = mockStateListeners[i];
    assertThat(orcaServiceImps[0].calls).hasSize(1);
    assertThat(orcaServiceImps[0].calls).hasSize(1);
        new Runnable() {
    assertLog(subchannels[0].logs,
      final Attributes attrs) {
  public void updateReportingIntervalWhenRpcActive() {
        new Runnable() {
  }
          .addListener(
    public void streamCoreMetrics(
    assertLog(subchannels[0].logs,
    assertLog(subchannel.logs,

  @Test
      deliverSubchannelState(index, ConnectivityStateInfo.forNonError(SHUTDOWN));
    Subchannel created = createSubchannel(orcaHelper, 0, Attributes.EMPTY);

    for (int i = 0; i < NUM_SUBCHANNELS; i++) {
    // sequence 1 (11ns).
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
          InProcessServerBuilder.forName("orca-reporting-test-" + i)
            log(level, MessageFormat.format(template, args));
import static io.grpc.ConnectivityState.SHUTDOWN;
    deliverSubchannelState(0, ConnectivityStateInfo.forNonError(READY));
 * Unit tests for {@link OrcaOobUtil} class.


  public void orcaReportingStreamClosedAndRetried() {
        .setReportInterval(Durations.fromNanos(config.getReportIntervalNanos()))
    assertThat(orcaServiceImps[0].calls.peek().request)
      assertThat(orcaServiceImps[i].calls).hasSize(1);
    OrcaOobUtil.setListener(created, null, null);
  private static final OrcaReportingConfig SHORT_INTERVAL_CONFIG =
      OpenRcaServiceImp orcaServiceImp = orcaServiceImps[i];
        "DEBUG: Starting ORCA reporting for " + subchannels[0].getAllAddresses());
    FakeSocketAddress(String name) {
    Subchannel created = createSubchannel(orcaHelper, 0, Attributes.EMPTY);
        ArgumentCaptor.forClass(CreateSubchannelArgs.class);
    Subchannel created = createSubchannel(orcaHelper, 0, Attributes.EMPTY);
import static io.grpc.ConnectivityState.CONNECTING;
        if (eagLists[i].equals(args.getAddresses())) {
              .build()
      assertLog(subchannel.logs, "DEBUG: Received an ORCA report: " + report);
  private static final class ServerSideCall {
        new ForwardingLoadBalancerHelper() {

        }


import io.grpc.services.MetricReport;
    assertThat(orcaServiceImp.calls).isEmpty();
    assertThat(fakeClock.getPendingTasks()).hasSize(1);

    assertLog(subchannel.logs,
      verify(mockStateListener).onSubchannelState(eq(ConnectivityStateInfo.forNonError(READY)));
    assertThat(orcaServiceImps[0].calls).hasSize(1);
    assertThat(orcaServiceImps[0].calls.peek().request)
    orcaHelper =

    assertLog(subchannels[0].logs,
              },

    }
    assertThat(orcaServiceImps[0].calls).isEmpty();

import org.mockito.junit.MockitoJUnit;
    }
          @Override
    verifyNoMoreInteractions(origHelper);
import static org.mockito.Mockito.atLeast;
      deliverSubchannelState(i, ConnectivityStateInfo.forNonError(READY));
    FakeSubchannel subchannel = subchannels[0];
  }
    syncContext.execute(
    // Backoff policy is set to sequence 2 in previous retry.
        });
      final Subchannel subchannel,
          .verify(mockStateListener)
    OrcaLoadReport report = OrcaLoadReport.getDefaultInstance();
          public void run() {
 *
    OrcaOobUtil.setListener(created, mockOrcaListener0, SHORT_INTERVAL_CONFIG);
    OrcaOobUtil.setListener(created, mockOrcaListener0,
      return name;
    // state becomes READY.
          "DEBUG: Starting ORCA reporting for " + subchannel.getAllAddresses());
    OrcaOobUtil.setListener(created, mockOrcaListener0, SHORT_INTERVAL_CONFIG);

  @Test

import io.grpc.ConnectivityState;
  }
    assertThat(subchannels[0].logs).isEmpty();
      Attributes attrs =

    public String toString() {
import io.grpc.ManagedChannel;
      subchannels[index] = subchannel;
          .onSubchannelState(eq(ConnectivityStateInfo.forTransientFailure(Status.UNAVAILABLE)));
      OrcaReportingConfig.newBuilder().setReportInterval(543L, TimeUnit.MICROSECONDS).build();
    for (int i = 0; i < NUM_SUBCHANNELS; i++) {
    deliverSubchannelState(0, ConnectivityStateInfo.forNonError(READY));
  private final Helper origHelper = mock(Helper.class, delegatesTo(new FakeHelper()));

    public Channel asChannel() {
      FakeSubchannel subchannel = subchannels[i];

    OrcaOobUtil.setListener(created, mockOrcaListener0, LONG_INTERVAL_CONFIG);
  @Test
            Subchannel subchannel = super.createSubchannel(args);
    }

            + " ns");
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
    orcaServiceImp.calls.poll().responseObserver.onCompleted();
    }
                        .setAddresses(eagLists[index])
    assertThat(orcaServiceImps[0].calls).hasSize(1);
    final Subchannel created = createSubchannel(orcaHelper, 0, Attributes.EMPTY);

      setOrcaReportConfig(created, mockOrcaListener0, SHORT_INTERVAL_CONFIG);
      deliverSubchannelState(i, ConnectivityStateInfo.forTransientFailure(Status.UNAVAILABLE));
import org.junit.After;
    SubchannelStateListener mockStateListener = mockStateListeners[0];
    // Server responds normally.
  @Test
            .setReportInterval(interval, TimeUnit.MICROSECONDS)
      inOrder
      assertThat(orcaServiceImp.calls).isEmpty();
import java.text.MessageFormat;
      Attributes attrs =
          @Override

    deliverSubchannelState(0, ConnectivityStateInfo.forNonError(READY));
        @Override
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
        "DEBUG: ORCA reporting stream closed with " + Status.UNAVAILABLE + ", backoff in 21"
              OrcaPerRequestUtil.fromOrcaLoadReport(report))));
    final List<String> logs = new ArrayList<>();
      inOrder.verify(mockStateListener)
      Subchannel created = createSubchannel(orcaHelper, i, attrs);
      verify(origHelper, times(i + 1)).createSubchannel(createArgsCaptor.capture());
        SHORT_INTERVAL_CONFIG);
      assertThat(serverCall.cancelled).isFalse();
    // to origHelper.
  @Mock private BackoffPolicy backoffPolicy1;
          public void run() {

              new CancellationListener() {
import java.util.ArrayList;
    @Override
 *
