    // gets capped from below to 50*0.1 = 5.
    }
    public int pick() {
    Random random = new Random(0);
    @Override

  public void removingAddressShutsdownSubchannel() {
  @Test(expected = NullPointerException.class)
        .isAtMost(0.0002);
import java.util.HashMap;
    VerifyingScheduler sss = new VerifyingScheduler(weights, new AtomicInteger(0));
  private void verifyLongCounterRecord(String name, int times, long value) {
            ProtoUtils.metadataMarshaller(OrcaLoadReport.getDefaultInstance()));
    for (int i = 0; i < 1000; i++) {
    }
    // weight) also gets picked. The math is: mean value of elements is ~50, so
            .forNonError(ConnectivityState.READY));
import com.google.protobuf.Duration;
  }
 * Copyright 2023 The gRPC Authors
            any(CreateSubchannelArgs.class));
        .setAddresses(servers).setLoadBalancingPolicyConfig(weightedConfig)
    verifyLongCounterRecord("grpc.lb.wrr.endpoint_weight_not_yet_usable", 1, 1);
import org.mockito.junit.MockitoJUnit;
            0.1, 0, 0.1, 1, 0, new HashMap<>(), new HashMap<>(), new HashMap<>()));
      subchannels.put(Arrays.asList(eag), sc);
    weightedChild1.new OrcaReportListener(weightedConfig.errorUtilizationPenalty).onLoadReport(
import org.junit.Test;
    }
            0.2, 0, 0.1, 1, 0, new HashMap<>(), new HashMap<>(), new HashMap<>()));
    Random random = new Random(0);
        eq(Lists.newArrayList(channelTarget)),
import io.grpc.MetricSink;
import io.grpc.testing.TestMethodDescriptors;
import static org.mockito.Mockito.when;
    getSubchannelStateListener(readySubchannel1).onSubchannelState(ConnectivityStateInfo

    Iterator<Subchannel> it = subchannels.values().iterator();
    pickByWeight(report1, report2, report3, weight1 / totalWeight, cappedMin / totalWeight,
import io.grpc.xds.WeightedRoundRobinLoadBalancer.StaticStrideScheduler;
    new EqualsTester()
              .setOobReportingPeriodNanos(5).build())
    MetricReport report1 = InternalCallMetricRecorder.createMetricReport(
    assertThat(Math.abs(pickCount.get(servers.get(0)) / 1000.0 - 2.0 / 3)).isAtMost(0.1);
  @Test
    private int nextInt;
    for (int i = 0; i < 1000; i++) {

    Map<Integer, Integer> pickCount = new HashMap<>();
import java.util.List;
import io.grpc.xds.WeightedRoundRobinLoadBalancer.WeightedRoundRobinLoadBalancerConfig;
  private static ChildLbState getChild(WeightedRoundRobinPicker picker, int index) {
    for (int i = 0; i < 10000; i++) {
      pickCount.merge(addresses, 1, Integer::sum);
          @Override
  @Test
import org.mockito.Mock;
    assertThat(getNumFilteredPendingTasks()).isEqualTo(1);
    WeightedChildLbState weightedChild1 = (WeightedChildLbState) getChild(weightedPicker, 0);
        0, 0, 0.1, 40, 0.998, new HashMap<>(), new HashMap<>(), new HashMap<>());
  public void pickByWeight_avgWeight_zeroCpuUtilization_withEps_customErrorUtilizationPenalty() {
        getWrrPicker(pickerCaptor.getAllValues().get(1));
    @Override public String toString() {
    assertThat(pickCount.size()).isEqualTo(2);

    Map<Integer, Integer> pickCount = new HashMap<>();
    // Now with valid weights we should have seen the value in the endpoint weights histogram.
    verify(helper).updateBalancingState(
    double weight1 = 22 / (0.12 + 19.7 / 22F * weightedConfig.errorUtilizationPenalty);
            .build();
            .setAddresses(servers).setLoadBalancingPolicyConfig(weightedConfig)
    assertThat(getAddressesFromPick(weightedPicker)).isEqualTo(servers.get(0));
    // Give WRR some valid addresses to work with.
        getWrrPicker(pickerCaptor.getAllValues().get(2));

    verifyLongCounterRecord("grpc.lb.wrr.endpoint_weight_not_yet_usable", 1, 3);
        eq(Arrays.asList("directaddress:///wrr-metrics")),
  @Test
    getSubchannelStateListener(readySubchannel3).onSubchannelState(ConnectivityStateInfo
        .set(WeightedTargetLoadBalancer.CHILD_NAME, locality)
    double cappedMin = meanWeight * 0.1; // min capped at minRatio * meanWeight

  @Test
    assertThat(sequence.get()).isEqualTo(3);
  private static class FakeRandom extends Random {
    verify(helper, times(2)).updateBalancingState(
    for (int i = 0; i < 5; i++) {
    syncContext.execute(() -> wrr.acceptResolvedAddresses(ResolvedAddresses.newBuilder()
    assertThat(fakeClock.getPendingTasks().size()).isEqualTo(1);

    // And after another second the other children have weights
  }
            @Override
    String serverName = "wrr-metrics";
      pickCount.merge(result.getAddresses(), 1, Integer::sum);
  @Captor
    syncContext.execute(() -> wrr.acceptResolvedAddresses(ResolvedAddresses.newBuilder()
   * Picks subchannel using mockArgs, gets its EAG, and then strips the Attrs to make a key.
import java.util.concurrent.CyclicBarrier;
          .setCpuUtilization(cpuUtilization)
  public void pickFromOtherThread() throws Exception {
        getWrrPicker(pickerCaptor.getAllValues().get(1));

  public final GrpcCleanupRule grpcCleanupRule = new GrpcCleanupRule();
  }
    Subchannel readySubchannel2  = it.next();
    double meanWeight = (999 / 0.1 + 2 / 0.9 + 100 / 0.86) / 3;
import static org.mockito.Mockito.never;
    getSubchannelStateListener(readySubchannel2).onSubchannelState(ConnectivityStateInfo
    );

 *     http://www.apache.org/licenses/LICENSE-2.0
            .forNonError(ConnectivityState.READY));
    // value increasing by one each time as all the endpoints come online.
        .addEqualityGroup(
    Subchannel readySubchannel2  = it.next();
            0.2, 0, 0.1, 1, 0, new HashMap<>(), new HashMap<>(), new HashMap<>()));
import static org.mockito.Mockito.atLeast;

    Subchannel readySubchannel2  = it.next();
  }
    }
    Subchannel readySubchannel1 = it.next();
      picks[sss.pick()] += 1;
    // Ping-pong to wait for channel to fully start
    Subchannel connectingSubchannel = it.next();
    private final StaticStrideScheduler delegate;
    InOrder inOrder = Mockito.inOrder(helper, subchannel2);
import io.grpc.ConnectivityState;
    assertThat(Math.abs(pickCount.get(servers.get(1)) / 10000.0 - 1.0 / 3)).isLessThan(0.002);
    MetricReport report1 = InternalCallMetricRecorder.createMetricReport(
    assertThat(fakeClock.forwardTime(5, TimeUnit.SECONDS)).isEqualTo(expectedCount);
  }
import io.grpc.services.InternalCallMetricRecorder;
import org.junit.Before;
    @Override
  private final Map<List<EquivalentAddressGroup>, Subchannel> subchannels = Maps.newLinkedHashMap();
    OrcaLoadReportRequest golden = OrcaLoadReportRequest.newBuilder().setReportInterval(
    fakeClock.forwardTime(1, TimeUnit.SECONDS);
      double qps,
import org.mockito.Mockito;
    assertThat(weightedPickerStr).contains("enableOobLoadReport=false");
    }
      when(channel.newCall(any(), any())).then(
    // have valid weights.

    assertThat(fakeClock.forwardTime(10, TimeUnit.SECONDS)).isEqualTo(1);
        ORCA_LOAD_METRICS_KEY,
    syncContext.execute(() -> wrr.shutdown());
    verify(helper, times(2)).updateBalancingState(

      EquivalentAddressGroup result = getAddresses(weightedPicker.pickSubchannel(mockArgs));
import io.grpc.LoadBalancer.PickResult;
    int[] expectedPicks = new int[] {2, 2, 2};
    StreamObserver<Void> requestObserver = ClientCalls.asyncClientStreamingCall(
    for (int i = 0; i < 1000; i++) {
    assertThat(Math.abs(pickCount.get(servers.get(1)) / 1000.0 - 2.0 / 9)).isLessThan(0.002);
    assertThat(getNumFilteredPendingTasks()).isEqualTo(1);
    Iterator<Subchannel> it = subchannels.values().iterator();
    Subchannel readySubchannel1 = it.next();
    // Let's reset the mock MetricsRecorder so that it's easier to verify what happened after the
    syncContext.execute(() -> wrr.acceptResolvedAddresses(ResolvedAddresses.newBuilder()
        .forNonError(ConnectivityState.READY));
        .setErrorUtilizationPenalty(1.75F).build();
        .addEqualityGroup(
import org.mockito.invocation.InvocationOnMock;
    assertThat(weightedPicker.getChildren().size()).isEqualTo(2);
import java.util.Map;
}

  @Test
import static org.mockito.AdditionalAnswers.delegatesTo;

            .setAddresses(servers).setLoadBalancingPolicyConfig(weightedConfig)
@RunWith(JUnit4.class)
    float[] weights = {1.0f, 1.0f, 1.0f};
    }
        .onSubchannelState(ConnectivityStateInfo.forNonError(ConnectivityState.READY));
  @Test(expected = IllegalArgumentException.class)
        getWrrPicker(pickerCaptor.getAllValues().get(1));
            WeightedRoundRobinLoadBalancerConfig.newBuilder()
    }
            .setAttributes(affinity).build()));
    return TestUtils.stripAttrs(pickResult.getSubchannel().getAddresses());
    public FakeRandom(int nextInt) {


      return mockMetricRecorder;
    assertThat(sequence.get()).isEqualTo(3);
    assertThat(sss.pick()).isEqualTo(0);
          public boolean matches(LongCounterMetricInstrument longCounterInstrument) {
      return subchannels;
    double weight1 = 999 / (0.1 + 13 / 999F * weightedConfig.errorUtilizationPenalty); // ~5609.899
            0.1, 0, 0.1, 1, 0, new HashMap<>(), new HashMap<>(), new HashMap<>()));
    for (int i = 0; i < 1000; i++) {
        weight3 / totalWeight);
    final SubchannelPicker picker = pickerCaptor.getValue();
            eq(ConnectivityState.READY), pickerCaptor.capture());
            call.sendHeaders(new Metadata());
    Subchannel readySubchannel1 = it.next();
            call.close(Status.OK, new Metadata());

            .forNonError(ConnectivityState.READY));
    Subchannel readySubchannel1 = it.next();
import org.junit.runners.JUnit4;
    verifyLongCounterRecord("grpc.lb.wrr.endpoint_weight_not_yet_usable", 1, 2);

  }

    // Identical to above except forwards time after each pick
    Random random = new Random(0);

  public void testPicksEqualsWeights() {
  @Mock
 * you may not use this file except in compliance with the License.
    assertThat(sequence.get()).isEqualTo(9);
        weight3 / totalWeight);
        try {
  public void testDeterministicPicks() {
    weightedPicker = getWrrPicker(pickerCaptor.getAllValues().get(1));
import io.grpc.internal.TestUtils;
      Channel channel = mock(Channel.class);
      int result = sss.pick();
import static org.mockito.Mockito.times;
    getSubchannelStateListener(readySubchannel2).onSubchannelState(ConnectivityStateInfo
import static org.mockito.Mockito.any;
        eq(Lists.newArrayList(locality, backendService)));
        any(CreateSubchannelArgs.class));
    assertThat(sequence.get()).isEqualTo(7);
    getSubchannelStateListener(connectingSubchannel).onSubchannelState(ConnectivityStateInfo


    assertThat(pickCount.size()).isEqualTo(3);
    assertThat(Math.abs(pickCount.get(servers.get(0)).get() / 2000.0 - 2.0 / 3)).isLessThan(0.002);

    // weights were updated
    weightedConfig = WeightedRoundRobinLoadBalancerConfig.newBuilder()
        .build();
    double totalWeight = 15;
    ClientStreamTracer childTracer = pickResult.getStreamTracerFactory()
    weightedChild3.new OrcaReportListener(weightedConfig.errorUtilizationPenalty).onLoadReport(r3);
    getSubchannelStateListener(readySubchannel1)
    assertThat(oobCalls.isEmpty()).isTrue();
        getWrrPicker(pickerCaptor.getAllValues().get(0));
    verifyDoubleHistogramRecord("grpc.lb.wrr.endpoint_weights", 6, 0);
            .defaultServiceConfig(Collections.singletonMap(
            .forNonError(ConnectivityState.READY));
    assertThat(Math.abs(pickCount.get(servers.get(0)) / 1000.0 - 2.0 / 3)).isLessThan(0.002);
        InternalCallMetricRecorder.createMetricReport(


    assertThat(fakeClock.forwardTime(500, TimeUnit.MILLISECONDS)).isEqualTo(expectedTasks);

      new Thread.UncaughtExceptionHandler() {
    // would get updated as the default update interval is 1s.
            0.1, 0, 0.1, 1, 0, new HashMap<>(), new HashMap<>(), new HashMap<>()));
    assertThat(getAddressesFromPick(weightedPicker)).isEqualTo(servers.get(0));
    syncContext.execute(() -> wrr.acceptResolvedAddresses(ResolvedAddresses.newBuilder()
        0.28, 0, 0.1, 40, 0, new HashMap<>(), new HashMap<>(), new HashMap<>());
    final String name;
    double totalWeight = 15;
   */
    assertThat(Math.abs(pickCount.get(servers.get(1)) / 1000.0 - 1.0 / 3)).isLessThan(0.002);
            }
            .setAddresses(servers).setLoadBalancingPolicyConfig(weightedConfig)
            WeightedRoundRobinLoadBalancerConfig.newBuilder()
    // the first channel keeps its weight of 100, but the second element's weight
        0.12, 0, 0.1, 22, 19.7, new HashMap<>(), new HashMap<>(), new HashMap<>());
            eq(ConnectivityState.READY), pickerCaptor.capture());
  @Test

    weightedConfig = WeightedRoundRobinLoadBalancerConfig.newBuilder()
  public void testManyWeights() {
  @Test
import java.util.concurrent.ConcurrentLinkedQueue;
            @SuppressWarnings("unchecked")
    float[] weights = {2.0f, 3.0f, 6.0f};
      EquivalentAddressGroup addresses = getAddresses(pickResult);
        avgSubchannelPickRatio);
            cappedMin / totalWeight);
            0.2, 0, 0.1, 1, 0, new HashMap<>(), new HashMap<>(), new HashMap<>()));
    assertThat(oobCalls.size()).isEqualTo(2);
  @Test
            .setAttributes(affinity).build()));
import io.grpc.ServerCall;
    weightedChild2.new OrcaReportListener(weightedConfig.errorUtilizationPenalty).onLoadReport(
  @Test
        .setAddresses(servers).setLoadBalancingPolicyConfig(weightedConfig)
      picks[sss.pick()] += 1;
    assertThat(getAddressesFromPick(weightedPicker)).isEqualTo(servers.get(0));
        .isEqualTo(PickResult.withNoResult());
    return picker.getChildren().get(index);
    public Map<List<EquivalentAddressGroup>, Subchannel> getSubchannelMap() {
import io.grpc.internal.PickFirstLoadBalancerProvider;
import io.grpc.xds.orca.OrcaOobUtilAccessor;
      reportLoadOnRpc(pickResult, 0.1, 0, 0.1, qpsByChannel.get(addresses), 0);
    double totalWeight = 999 / 0.1 + cappedMin + cappedMin; // min capped at minRatio * meanWeight
  }

        0.28, 0, 0.1, 40, 0.998, new HashMap<>(), new HashMap<>(), new HashMap<>());
    weightedChild2.new OrcaReportListener(weightedConfig.errorUtilizationPenalty).onLoadReport(
      reportLoadOnRpc(pickResult, 0.1, 0, 0.1, qpsByChannel.get(addresses), 0);
    for (int i = 0; i < 10000; i++) {
      pickCount.put(result, pickCount.getOrDefault(result, 0) + 1);
    assertThat(sequence.get()).isEqualTo(2);
          public void uncaughtException(Thread t, Throwable e) {
    pickCount = new HashMap<>();
    assertThat(pickCount.size()).isEqualTo(2);
  @Test
        .newClientStreamTracer(STREAM_INFO, new Metadata());

        InternalCallMetricRecorder.createMetricReport(0.1, 0, 0.1, 1, 0, new HashMap<>(),
            eq(ConnectivityState.READY), pickerCaptor.capture());
    syncContext.execute(() -> wrr.acceptResolvedAddresses(ResolvedAddresses.newBuilder()

        argThat(new ArgumentMatcher<LongCounterMetricInstrument>() {
        .setAddresses(servers).setLoadBalancingPolicyConfig(weightedConfig)
        0.12, 0, 0.1, 22, 19.7, new HashMap<>(), new HashMap<>(), new HashMap<>());
    Iterator<Subchannel> it = subchannels.values().iterator();
  }
    VerifyingScheduler sss = new VerifyingScheduler(weights, new AtomicInteger(random.nextInt()));
  public void pickByWeight_normalWeight() {
    WeightedRoundRobinPicker weightedPicker =
        .setAttributes(attributesWithLocality).build()));
    assertThat(weightedPicker.getChildren().size()).isEqualTo(2);
        .forTransientFailure(Status.UNAVAILABLE));
                            double subchannel1PickRatio, double subchannel2PickRatio,
  @Test

    // weight expired, fallback to simple round robin
import org.mockito.InOrder;
  }
    assertThat(Math.abs(pickCount.get(servers.get(0)) / 1000.0 - 0.5)).isLessThan(0.002);
          barrier.await();
import io.grpc.InternalManagedChannelBuilder;
            WeightedRoundRobinLoadBalancerConfig.newBuilder()
        0.86, 0, 0.1, 100, 3, new HashMap<>(), new HashMap<>(), new HashMap<>());
    MetricReport report1 = InternalCallMetricRecorder.createMetricReport(
    assertThat(fakeClock.forwardTime(11, TimeUnit.SECONDS)).isEqualTo(expectedTasks);
    getSubchannelStateListener(readySubchannel1).onSubchannelState(ConnectivityStateInfo
    for (int i = 0; i < 1000; i++) {
    for (int i = 0; i < 3; i++) {
import io.grpc.services.MetricReport;
    assertThat(Math.abs(pickCount.get(servers.get(0)) / 10000.0 - 2.0 / 3)).isLessThan(0.002);
            .setAttributes(affinity).build()));
    getSubchannelStateListener(readySubchannel1).onSubchannelState(ConnectivityStateInfo
  private WeightedRoundRobinLoadBalancerConfig weightedConfig =
    assertThat(pickCount.size()).isEqualTo(2);
    WeightedChildLbState weightedChild3 = (WeightedChildLbState) getChild(weightedPicker, 2);
        0.9, 0, 0.1, 2, 0, new HashMap<>(), new HashMap<>(), new HashMap<>());
    assertThat(fakeClock.getPendingTasks()).isEmpty();
    // we get metrics events for each endpoint.
  @Test
  @Test
    Iterator<Subchannel> it = subchannels.values().iterator();
  }
    MetricReport report2 = InternalCallMetricRecorder.createMetricReport(
    Subchannel readySubchannel2  = it.next();

    assertThat(Math.abs(pickCount.get(servers.get(1)) / 1000.0 - 1.0 / 2)).isAtMost(0.1);
  private final List<EquivalentAddressGroup> servers = Lists.newArrayList();
        .forNonError(CONNECTING));
import io.grpc.testing.GrpcCleanupRule;
    getSubchannelStateListener(readySubchannel2).onSubchannelState(ConnectivityStateInfo
    for (int i = 0; i < 1000; i++) {
    Subchannel readySubchannel1 = it.next();

    WeightedChildLbState weightedChild2 = (WeightedChildLbState) getChild(weightedPicker, 1);

    assertThat(getNumFilteredPendingTasks()).isEqualTo(1);
    double weight1 = 22 / (0.12 + 19.7 / 22F * weightedConfig.errorUtilizationPenalty);

    syncContext.execute(() -> wrr.acceptResolvedAddresses(ResolvedAddresses.newBuilder()
import static io.grpc.ConnectivityState.CONNECTING;
    }
        0.1, 0, 0.1, 999, 13, new HashMap<>(), new HashMap<>(), new HashMap<>());
    weightedChild1.new OrcaReportListener(weightedConfig.errorUtilizationPenalty).onLoadReport(
  @Test

    Map<EquivalentAddressGroup, AtomicInteger> pickCount = new ConcurrentHashMap<>();
            InProcessChannelBuilder.forName(serverName)
    assertThat(getAddresses(pickResult)).isEqualTo(servers.get(0));
        .setAddresses(servers).setLoadBalancingPolicyConfig(weightedConfig)
        0.86, 0, 0.1, 100, 3.14159, new HashMap<>(), new HashMap<>(), new HashMap<>());
    StreamRecorder<Void> recorder = StreamRecorder.create();

  public void testAllSameWeights() {
    // No further weights-not-useable events should occur, since we have received weights and
    Subchannel readySubchannel2  = it.next();
    pickByWeight(report1, report2, report3, 22 / 0.12 / totalWeight,
    // We should not yet be seeing any "endpoint_weight_stale" events since we don't even have
      PickResult pickResult = weightedPicker.pickSubchannel(mockArgs);
    // after blackout period
    assertThat(sss.pick()).isEqualTo(2);

 * Unless required by applicable law or agreed to in writing, software
        .isAtMost(0.0002);
  }
        InternalCallMetricRecorder.createMetricReport(0.1, 0, 0.1, 1, 0, new HashMap<>(),
  @Test
    MetricReport report3 = InternalCallMetricRecorder.createMetricReport(
        getWrrPicker(pickerCaptor.getAllValues().get(1));
    assertThat(fakeClock.forwardTime(300, TimeUnit.SECONDS)).isEqualTo(1);
    pickByWeight(report1, report2, report3, weight1 / totalWeight, weight2 / totalWeight,
    AtomicInteger sequence = new AtomicInteger(-1);
    float[] weights = {1.0f, 2.0f, 3.0f, 4.0f, 5.0f};
    VerifyingScheduler sss = new VerifyingScheduler(weights, new AtomicInteger(random.nextInt()));
          }
    String weightedPickerStr = weightedPicker.toString();
            .directExecutor(),
        .build());
        InternalCallMetricRecorder.createMetricReport(
import io.grpc.ClientCall;
  }
  public void wrrConfig_BooleanValueNonNull() {

import io.grpc.ServerServiceDefinition;
    assertThat(sss.pick()).isEqualTo(1);
            eq(ConnectivityState.READY), pickerCaptor.capture());
    WeightedRoundRobinPicker weightedPicker =
import java.util.concurrent.TimeUnit;
      int i = delegate.pick();
    inOrder.verify(subchannel2).shutdown();
    Iterator<Subchannel> it = subchannels.values().iterator();
            any(CreateSubchannelArgs.class));
            .setAddresses(servers).setLoadBalancingPolicyConfig(null)
            .forNonError(ConnectivityState.READY));
                            double subchannel3PickRatio) {
    assertThat(getNumFilteredPendingTasks()).isEqualTo(1);

    assertThat(sss.pick()).isEqualTo(2);
        .setAddresses(servers).setLoadBalancingPolicyConfig(weightedConfig)
        InternalCallMetricRecorder.createMetricReport(
  }
    // We should not see an increase to the earlier count of "endpoint_weight_not_yet_usable".
        0.86, 0, 0.1, 100, 3.14159, new HashMap<>(), new HashMap<>(), new HashMap<>());

    Random random = new Random(0);
  private class TestHelper extends AbstractTestHelper {
    MetricReport report3 = InternalCallMetricRecorder.createMetricReport(

              .setWeightUpdatePeriodNanos(5).build())
        .build();
    for (int i = 0; i < 1000; i++) {
          }
import io.grpc.DoubleHistogramMetricInstrument;
      EquivalentAddressGroup result = getAddressesFromPick(weightedPicker);
    fakeClock.forwardTime(1, TimeUnit.SECONDS);
      EquivalentAddressGroup result = getAddressesFromPick(weightedPicker);


import io.grpc.internal.testing.StreamRecorder;
    verifyDoubleHistogramRecord("grpc.lb.wrr.endpoint_weights", 3, 10);
    MetricReport report2 = InternalCallMetricRecorder.createMetricReport(
/*
  public void testDeterministicWraparound() {
    syncContext.execute(() -> wrr.acceptResolvedAddresses(ResolvedAddresses.newBuilder()
    MetricReport report2 = InternalCallMetricRecorder.createMetricReport(
import static org.mockito.ArgumentMatchers.argThat;

  }



  }
  public void config_equalsTester() {
import org.junit.Rule;
  }
    requestObserver.onCompleted();
    double weight3 = 100 / (0.86 + 3.14159 / 100F * weightedConfig.errorUtilizationPenalty);
        0.33, 0.86, 0.1, 100, 0, new HashMap<>(), new HashMap<>(), new HashMap<>());
    pickCount = new HashMap<>();
    Map<Integer, Integer> pickCount = new HashMap<>();
    // pick 50 + 19 times we should get all possible picks.

import java.util.Random;
  private boolean isEnabledHappyEyeballs() {
    int[] picks = new int[weights.length];
  public void updateWeightTimer() {
    getSubchannelStateListener(readySubchannel2).onSubchannelState(ConnectivityStateInfo
  public void testImmediateWraparound() {
          @Override
    WeightedChildLbState weightedChild1 = (WeightedChildLbState) getChild(weightedPicker, 0);

  private final FakeClock fakeClock = new FakeClock();
      EquivalentAddressGroup result = getAddressesFromPick(weightedPicker);
      EquivalentAddressGroup result = getAddressesFromPick(weightedPicker);
package io.grpc.xds;
            0.2, 0, 0.1, 1, 0, new HashMap<>(), new HashMap<>(), new HashMap<>()));
  @Test
    WeightedRoundRobinPicker weightedPicker =
  @Rule
    reset(mockMetricRecorder);
        0.99, 0.86, 0.1, 100, 0, new HashMap<>(), new HashMap<>(), new HashMap<>());
    grpcCleanupRule.register(
    Random random = new Random(0);
          }
    assertThat(Math.abs(pickCount.get(servers.get(1)) / 1000.0 - 0.5)).isLessThan(0.002);
  }
        .addEqualityGroup(
    assertThat(sss.pick()).isEqualTo(0);
    weightedConfig = WeightedRoundRobinLoadBalancerConfig.newBuilder().setEnableOobLoadReport(true)

 * limitations under the License.
  public void pickByWeight_normalWeight_withEps_defaultErrorUtilizationPenalty() {
  }
    Subchannel readySubchannel1 = it.next();
    // All metric events should be accounted for.

  /**
            .forNonError(ConnectivityState.READY));
  @Test
    verify(helper, times(3)).createSubchannel(any(CreateSubchannelArgs.class));
import static org.mockito.Mockito.verify;
    Subchannel readySubchannel3  = it.next();
            eq(ConnectivityState.READY), pickerCaptor.capture());
            .setAddresses(servers).setLoadBalancingPolicyConfig(weightedConfig)

    ((WeightedChildLbState)childLbStates.next()).new OrcaReportListener(
    WeightedRoundRobinPicker weightedPicker =
    CyclicBarrier barrier = new CyclicBarrier(2);
        1f, 1f, 1f, 1f, 1f, 1f, 1f, 1f, 1f, 1f, 1f, 1f};
    double totalWeight = weight1 + weight2 + weight3;
        cappedMin / totalWeight);

    int expectedCount = isEnabledHappyEyeballs() ? 2 : 1;

    Random random = new Random(0);
  private LoadBalancer.PickSubchannelArgs mockArgs;
            any(CreateSubchannelArgs.class));
            0.1, 0, 0.1, 1, 0, new HashMap<>(), new HashMap<>(), new HashMap<>()));
    return (WeightedRoundRobinPicker) OrcaOobUtilAccessor.getDelegate(picker);
import java.util.Iterator;
      assertThat(Math.abs(pickCount.getOrDefault(i, 0) / 1000.0 - weights[i] / totalWeight))
    verifyLongCounterRecord("grpc.lb.wrr.endpoint_weight_stale", 0, 1);
    SubchannelPicker rawPicker = pickerCaptor2.getAllValues().get(2);
    WeightedChildLbState weightedChild1 = (WeightedChildLbState) getChild(weightedPicker, 0);
    Map<EquivalentAddressGroup, Integer> qpsByChannel = ImmutableMap.of(servers.get(0), 2,
        getWrrPicker(pickerCaptor.getAllValues().get(2));
      }
    // send LB only the first 2 addresses
  public void testTwoWeights() {
            .setAddresses(servers).setLoadBalancingPolicyConfig(weightedConfig)
        InternalCallMetricRecorder.createMetricReport(
        InternalCallMetricRecorder.createMetricReport(
import static com.google.common.truth.Truth.assertThat;
    for (int i = 0; i < 6; i++) {
    weightedChild2.new OrcaReportListener(weightedConfig.errorUtilizationPenalty).onLoadReport(
      });
        .isAtMost(0.0002);
  }
      pickCount.put(result, pickCount.getOrDefault(result, 0) + 1);
  }
import io.grpc.Channel;
import java.util.concurrent.ConcurrentHashMap;
import io.grpc.inprocess.InProcessServerBuilder;
    verifyDoubleHistogramRecord("grpc.lb.wrr.endpoint_weights", 3, 0);
    int[] expectedPicks = new int[] {3, 2, 1};
import io.grpc.LoadBalancer;
import io.grpc.MetricRecorder;
    assertThat(picks).isEqualTo(expectedPicks);
    // No endpoints should have gotten stale yet either.
    // Since the weights are now stale the update should have triggered an additional rr_fallback
    assertThat(getNumFilteredPendingTasks()).isEqualTo(1);
    Metadata trailer = new Metadata();
    assertThat(getNumFilteredPendingTasks()).isEqualTo(1);


import io.grpc.EquivalentAddressGroup;
  @Test
              .setBlackoutPeriodNanos(defaults.blackoutPeriodNanos).build())
            return doubleHistogramInstrument.getName().equals(name);
    weightedChild1.new OrcaReportListener(weightedConfig.errorUtilizationPenalty).onLoadReport(r1);
    weightedConfig = WeightedRoundRobinLoadBalancerConfig.newBuilder()
    VerifyingScheduler sss = new VerifyingScheduler(weights, new AtomicInteger(random.nextInt()));
    verify(helper, times(3)).updateBalancingState(
      return i;
    );
 *
          .setRpsFractional(qps)
  @Test
    double weight2 = 40 / (0.28 + 0.998 / 40F * weightedConfig.errorUtilizationPenalty);
    verifyLongCounterRecord("grpc.lb.wrr.rr_fallback", 1, 1);
        InternalManagedChannelBuilder.addMetricSink(
    assertThat(sss.pick()).isEqualTo(2);
        .forNonError(ConnectivityState.READY));
  }
      double cpuUtilization,
    syncContext.execute(() -> wrr.acceptResolvedAddresses(ResolvedAddresses.newBuilder()
import static org.mockito.Mockito.verifyNoMoreInteractions;
    ((WeightedChildLbState)childLbStates.next()).new OrcaReportListener(
    assertThat(sss.pick()).isEqualTo(2);
    assertThat(sss.pick()).isEqualTo(2);

        weightedPicker.pickSubchannel(mockArgs).getSubchannel().getAddresses());
    weightedPicker = getWrrPicker(pickerCaptor.getAllValues().get(1));
    double weight2 = 40 / (0.28 + 0.998 / 40F * weightedConfig.errorUtilizationPenalty);
        }
    float[] weights = {-3.1f, -0.0f, 0.0f};

          .addMethod(TestMethodDescriptors.voidMethod(), (call, headers) -> {
    assertThat(fakeClock.forwardTime(11, TimeUnit.SECONDS)).isEqualTo( expectedCount);

        0.12, 0.9, 0.1, 2, 0, new HashMap<>(), new HashMap<>(), new HashMap<>());
    Subchannel readySubchannel3 = it.next();
    Channel channel = grpcCleanupRule.register(
      verify(subchannel).shutdown();
            "endpoint-load-metrics-bin",
  public void metricWithRealChannel() throws Exception {
  }
import io.grpc.ClientStreamTracer;
  public void testMaxClamped() {
  // Verifies that the MetricRecorder has been called to record a given double histogram value the
  }
        eq(value),
    }
      assertThat(sequence.get() - start).isAtMost(max);
            .setAttributes(affinity).build()));
  }
        .start());
    verify(helper, never()).createSubchannel(any(CreateSubchannelArgs.class));
        .onSubchannelState(ConnectivityStateInfo.forNonError(ConnectivityState.READY));
        any(CreateSubchannelArgs.class));
 * See the License for the specific language governing permissions and
    verify(helper, times(2)).updateBalancingState(
    WeightedChildLbState weightedChild1 = (WeightedChildLbState) getChild(weightedPicker, 0);
import io.grpc.LongCounterMetricInstrument;
    MetricReport report2 = InternalCallMetricRecorder.createMetricReport(
  public void wrrLifeCycle() {
import java.util.concurrent.atomic.AtomicInteger;
    getSubchannelStateListener(readySubchannel1).onSubchannelState(ConnectivityStateInfo
    // With the weights stale each three endpoints should report 0 weights.
import io.grpc.Attributes;
    weightedConfig = WeightedRoundRobinLoadBalancerConfig.newBuilder()
    weightedChild2.new OrcaReportListener(weightedConfig.errorUtilizationPenalty).onLoadReport(
    Subchannel readySubchannel1 = it.next();
        0.44, 0.1, 0.1, 999, 0, new HashMap<>(), new HashMap<>(), new HashMap<>());
        weightedConfig.errorUtilizationPenalty).onLoadReport(
        eq(ConnectivityState.READY), pickerCaptor.capture());
    }
    assertThat(sequence.get()).isEqualTo(2);
  private static final Attributes.Key<String> MAJOR_KEY = Attributes.Key.create("major-key");
    // Make sure at least one metric works. The other tests will make sure other metrics and the
        .setAttributes(affinity).build()));
    verifyLongCounterRecord("grpc.lb.wrr.endpoint_weight_not_yet_usable", 0, 1);
 *
    }
    Map<Integer, Integer> pickCount = new HashMap<>();
    weightedChild2.new OrcaReportListener(weightedConfig.errorUtilizationPenalty).onLoadReport(
  @Test
  }
        .directExecutor()
    int[] picks = new int[3];
        channel.newCall(TestMethodDescriptors.voidMethod(), CallOptions.DEFAULT), recorder);
    double cappedMin = meanWeight * 0.1;
    @Override

        .setWeightUpdatePeriodNanos(500_000_000L) //.5s
    return TestUtils.stripAttrs(
    verify(helper, times(2)).updateBalancingState(
            .forNonError(CONNECTING));
        .testEquals();
    WeightedChildLbState weightedChild2 = (WeightedChildLbState) getChild(weightedPicker, 1);
            TestMethodDescriptors.voidMethod().getServiceName())
    Map<EquivalentAddressGroup, Integer> pickCount = new HashMap<>();
  public void testAllZeroWeightsIsRoundRobin() {

    for (int i = 0; i < 5; i++) {
    assertThat(picks).isEqualTo(expectedPicks);
  @Mock
    for (int i = 0; i < 5; i++) {

  @Before
    Subchannel readySubchannel2  = it.next();
            public ClientCall<OrcaLoadReportRequest, OrcaLoadReport> answer(
    int[] expectedPicks = new int[] {1, 2, 3};
        .setErrorUtilizationPenalty(1.75F).build();
    int[] picks = new int[3];
        servers.get(1), 1);
    getSubchannelStateListener(readySubchannel1).onSubchannelState(ConnectivityStateInfo


    WeightedChildLbState weightedChild2 = (WeightedChildLbState) getChild(weightedPicker, 1);
    assertThat(picks).isEqualTo(expectedPicks);
              .setBlackoutPeriodNanos(5).build())
          @Override
    verify(oobCalls.poll()).sendMessage(eq(golden));
    for (int i = 0; i < 105; i++) {
          .build());
            new HashMap<>(), new HashMap<>()));
  private String locality = "locality";
    Iterator<Subchannel> it = subchannels.values().iterator();
import com.google.common.collect.ImmutableMap;
            .setAddresses(servers).setLoadBalancingPolicyConfig(weightedConfig)
    private final int max;
        0, 0, 0.1, 22, 19.7, new HashMap<>(), new HashMap<>(), new HashMap<>());
    VerifyingScheduler sss = new VerifyingScheduler(weights, new AtomicInteger(-500));
        .set(NameResolver.ATTR_BACKEND_SERVICE, backendService)
    }
  }
        eq(value),

  private void pickByWeight(MetricReport r1, MetricReport r2, MetricReport r3,
    weightedChild1.new OrcaReportListener(weightedConfig.errorUtilizationPenalty).onLoadReport(
    for (int i = 1; i < 70; i++) {
            0.1, 0, 0.1, 1, 0, new HashMap<>(), new HashMap<>(), new HashMap<>()));
    assertThat(Math.abs(pickCount.get(servers.get(0)) / 10000.0 - 0.5)).isLessThan(0.002);
    reset(helper);
        } catch (Exception ex) {
  }
 * You may obtain a copy of the License at
    float[] weights = {3.0f, 0.0f, 1.0f};
    float[] weights = {1.0f, 2.0f, 3.0f};
  @Test
        InternalCallMetricRecorder.createMetricReport(

  public void pickChildLbTF() throws Exception {
    double cappedMin = meanWeight * 0.1; // min capped at minRatio * meanWeight

    VerifyingScheduler sss = new VerifyingScheduler(weights, sequence);
            .forNonError(ConnectivityState.READY));

    Subchannel readySubchannel2  = it.next();
    pickByWeight(report1, report2, report3, 999 / 0.1 / totalWeight, cappedMin / totalWeight,

    }
        0.28, 0, 0.1, 40, 0.998, new HashMap<>(), new HashMap<>(), new HashMap<>());
    assertThat(picks).isEqualTo(expectedPicks);
        0, 0, 0.1, 100, 3.14159, new HashMap<>(), new HashMap<>(), new HashMap<>());
  private EquivalentAddressGroup getAddressesFromPick(WeightedRoundRobinPicker weightedPicker) {
  private final Helper helper;
    for (int i = 0; i < 6; i++) {
        metrics)
  public void testContainsZeroWeightUseMean() {
    pickCount.put(servers.get(1), new AtomicInteger(0));
    // Send one child LB state an ORCA update with some valid utilization/qps data so that weights
    expectedTasks = isEnabledHappyEyeballs() ? 2 : 1;
    assertThat(fakeClock.forwardTime(11, TimeUnit.SECONDS)).isEqualTo(expectedTasks);
    assertThat(sequence.get()).isEqualTo(8);
    }

      pickCount.put(result, pickCount.getOrDefault(result, 0) + 1);
          WeightedRoundRobinLoadBalancerConfig.newBuilder().build();
  public void testWraparound() {
        }),
            WeightedRoundRobinLoadBalancerConfig.newBuilder()
    int[] expectedPicks = new int[] {100, 5};
    // no weights yet, we should see three "endpoint_weight_not_yet_usable" metric events with the
            .forNonError(ConnectivityState.READY));
    MetricReport report1 = InternalCallMetricRecorder.createMetricReport(
    assertThat(sequence.get()).isEqualTo(6);
                    "weighted_round_robin", Collections.emptyMap()))))
    assertThat(getAddresses(pickResult)).isEqualTo(servers.get(0));
    MetricReport report2 = InternalCallMetricRecorder.createMetricReport(
      EquivalentAddressGroup addresses = getAddresses(pickResult);
    }
  @Test
      Subchannel result = weightedPicker.pickSubchannel(mockArgs).getSubchannel();
  }
import static org.mockito.Mockito.reset;
  }
      pickCount.put(result, pickCount.getOrDefault(result, 0) + 1);
import io.grpc.stub.ClientCalls;
          }
    syncContext.execute(() -> wrr.acceptResolvedAddresses(ResolvedAddresses.newBuilder()
    double totalWeight = 1.43 + 2.119;
                any(CreateSubchannelArgs.class));
    getSubchannelStateListener(readySubchannel2).onSubchannelState(ConnectivityStateInfo
        eq(ConnectivityState.TRANSIENT_FAILURE), pickerCaptor.capture());

        .setAttributes(affinity).build()));
  private SubchannelStateListener getSubchannelStateListener(Subchannel mockSubChannel) {
    MetricReport report3 = InternalCallMetricRecorder.createMetricReport(

    getSubchannelStateListener(readySubchannel2).onSubchannelState(ConnectivityStateInfo

    assertThat(sequence.get()).isEqualTo(7);
  public void pickByWeight_normalWeight_useApplicationUtilization() {
        .setAttributes(affinity).build()));
    assertThat(Math.abs(pickCount.get(servers.get(0)) / 1000.0 - 4.0 / 9)).isLessThan(0.002);
import org.mockito.junit.MockitoRule;
  }
    float[] weights = {};
    Random random = new Random(0);
            new HashMap<>(), new HashMap<>()));
  }
    assertThat(pickResult.getStreamTracerFactory()).isNull();
    verify(helper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    new Thread(new Runnable() {
  // given metric name, the given number of times
    assertThat(Math.abs(pickCount.get(servers.get(0)) / 10000.0 - subchannel1PickRatio))
    Attributes attributesWithLocality = Attributes.newBuilder()

            call.sendMessage(null);
  @Test
    assertThat(fakeClock.forwardTime(5, TimeUnit.SECONDS)).isEqualTo(1);
import com.google.common.testing.EqualsTester;
          barrier.await();
import java.util.Collections;
    getSubchannelStateListener(readySubchannel3).onSubchannelState(ConnectivityStateInfo
    reset(mockMetricRecorder);
      assertThat(Math.abs(pickCount.getOrDefault(i, 0) / 1000.0 - weights[i] / totalWeight))
    verifyNoMoreInteractions(mockMetricRecorder);
            any(CreateSubchannelArgs.class));
  }
            .setOobReportingPeriodNanos(20_030_000_000L)
import io.grpc.LoadBalancer.CreateSubchannelArgs;
          new Answer<ClientCall<OrcaLoadReportRequest, OrcaLoadReport>>() {
import io.grpc.LoadBalancer.ResolvedAddresses;
    Subchannel readySubchannel1 = it.next();
        .addEqualityGroup(
 */
import org.mockito.ArgumentCaptor;
      int result = sss.pick();
    WeightedRoundRobinPicker weightedPicker =
    ((WeightedChildLbState)childLbStates.next()).new OrcaReportListener(
        .setAttributes(affinity).build()));
    syncContext.execute(() -> wrr.acceptResolvedAddresses(ResolvedAddresses.newBuilder()
    float[] weights = {0.0f, 0.0f, 0.0f};
              return clientCall;
import io.grpc.Metadata;
    PickResult pickResult = weightedPicker.pickSubchannel(mockArgs);
import java.util.Arrays;

        .setAddresses(servers.subList(0, 1)).setLoadBalancingPolicyConfig(weightedConfig)
    VerifyingScheduler sss = new VerifyingScheduler(weights, new AtomicInteger(-1));
            return longCounterInstrument.getName().equals(name);
import org.mockito.stubbing.Answer;

  private static final class VerifyingScheduler {
    MetricReport report3 = InternalCallMetricRecorder.createMetricReport(
    assertThat(pickCount.size()).isEqualTo(2);
    verify(oobCalls.poll()).sendMessage(eq(golden));
    MetricReport report1 = InternalCallMetricRecorder.createMetricReport(
      this.name = name;
            throw new AssertionError(e);
    assertThat(sss.pick()).isEqualTo(1);
              .setEnableOobLoadReport(true).build())
    Random random = new Random(0);
    WeightedRoundRobinPicker weightedPicker =
  public void setup() {
        InProcessServerBuilder.forName(serverName)

    double weight3 = 100 / (0.86 + 3 / 100F * weightedConfig.errorUtilizationPenalty); // ~96.154
    assertThat(pickerCaptor.getAllValues().size()).isEqualTo(2);
      double memoryUtilization,
  private static class FakeSocketAddress extends SocketAddress {
  }

    assertThat(weightedPicker.getChildren().size()).isEqualTo(1);
  }
import org.junit.runner.RunWith;
  @Test
        InternalCallMetricRecorder.createMetricReport(
    return testHelperInstance.getSubchannelStateListener(mockSubChannel);
    double totalWeight = weight1 + cappedMin + cappedMin;


          new ConcurrentLinkedQueue<>();
        InternalCallMetricRecorder.createMetricReport(0.1, 0, 0.1, 1, 0, new HashMap<>(),
      pickCount.put(result, pickCount.getOrDefault(result, 0) + 1);
import java.net.SocketAddress;
            WeightedRoundRobinLoadBalancerConfig.newBuilder()
  public void pickByWeight_largeWeight_useApplicationUtilization() {
    MetricReport report3 = InternalCallMetricRecorder.createMetricReport(
    verify(helper).updateBalancingState(eq(ConnectivityState.TRANSIENT_FAILURE), any());
      PickResult pickResult,
    assertThat(pickCount.size()).isEqualTo(3);
    int expectedTasks = isEnabledHappyEyeballs() ? 2 : 1;

    WeightedRoundRobinPicker weightedPicker =
    verifyLongCounterRecord("grpc.lb.wrr.endpoint_weight_not_yet_usable", 0, 1);
    float[] weights = {2.0f, 3.0f, 6.0f};
        .build();
      picks[sss.pick()] += 1;
    }).start();
    List<EquivalentAddressGroup> svs2 = Arrays.asList(servers.get(0), servers.get(1));
    assertThat(wrr.acceptResolvedAddresses(ResolvedAddresses.newBuilder()
    assertThat(getNumFilteredPendingTasks()).isEqualTo(1);
            .forNonError(ConnectivityState.READY));
    weightedChild2.new OrcaReportListener(weightedConfig.errorUtilizationPenalty).onLoadReport(
    for (int i = 0; i < 6; i++) {
          .setEps(eps)
      Subchannel sc = helper.createSubchannel(CreateSubchannelArgs.newBuilder().setAddresses(eag)
    wrr = new WeightedRoundRobinLoadBalancer(helper, fakeClock.getDeadlineTicker(),

      fakeClock.forwardTime(50, TimeUnit.MILLISECONDS);
import java.util.Queue;

    weightedChild2.new OrcaReportListener(weightedConfig.errorUtilizationPenalty).onLoadReport(
    public VerifyingScheduler(float[] weights, AtomicInteger sequence) {

import com.github.xds.service.orca.v3.OrcaLoadReportRequest;

            Subchannel result = weightedPicker.pickSubchannel(mockArgs).getSubchannel();
import io.grpc.xds.WeightedRoundRobinLoadBalancer.WeightedRoundRobinPicker;
      pickCount.put(result, pickCount.getOrDefault(result, 0) + 1);
    int expectedTasks = isEnabledHappyEyeballs() ? 2 : 1;
    getSubchannelStateListener(readySubchannel3)
    Iterator<Subchannel> it = subchannels.values().iterator();
    assertThat(getNumFilteredPendingTasks()).isEqualTo(1);
      SocketAddress addr = new FakeSocketAddress("server" + i);
    verify(helper, times(3)).updateBalancingState(
  @Test
    fakeClock.forwardTime(9, TimeUnit.SECONDS);
    verify(helper, times(3)).createSubchannel(
      picks[sss.pick()] += 1;
  private String channelTarget = "channel-target";
    getSubchannelStateListener(readySubchannel2).onSubchannelState(ConnectivityStateInfo
    weightedChild1.new OrcaReportListener(weightedConfig.errorUtilizationPenalty).onLoadReport(
      assertThat(Math.abs(pickCount.getOrDefault(i, 0) / 1000.0 - weights[i] / totalWeight))
    for (int i = 0; i < 6; i++) {
import io.grpc.inprocess.InProcessChannelBuilder;
  }
          })
    for (int i = 0; i < 1000; i++) {
    WeightedRoundRobinLoadBalancerConfig.newBuilder().setBlackoutPeriodNanos((Long) null);
      pickCount.get(result).addAndGet(1);
      pickCount.put(result, pickCount.getOrDefault(result, 0) + 1);
        .setWeightUpdatePeriodNanos(500_000_000L) //.5s

  @Test
    // further rr_fallback metric entries.
          throw new AssertionError(ex);
    weightedChild1.new OrcaReportListener(weightedConfig.errorUtilizationPenalty).onLoadReport(
    WeightedRoundRobinLoadBalancerConfig.newBuilder().setEnableOobLoadReport((Boolean) null);
import com.google.common.collect.Maps;
    double meanWeight = (weight1 + weight2 + weight3) / 3;
    assertThat(weightedPicker.getChildren().size()).isEqualTo(1);
    float[] weights = {1.0f, 2.0f, 3.0f, 4.0f, 5.0f};
          .isLessThan(0.002);
    // can be calculated, but it's still essentially round_robin
import org.mockito.ArgumentMatcher;
        eq(Arrays.asList("", "")));
    int expectedTasks = isEnabledHappyEyeballs() ? 2 : 1;
    }
            0.9, 0, 0.1, 1, 0, new HashMap<>(), new HashMap<>(), new HashMap<>()));
      public void run() {
    private final AtomicInteger sequence;
    Iterator<ChildLbState> childLbStates = wrr.getChildLbStates().iterator();
    int expectedCount = isEnabledHappyEyeballs() ? servers.size() + 1 : 1;

        0.12, 0, 0.1, 22, 0, new HashMap<>(), new HashMap<>(), new HashMap<>());
    }
  

        .forNonError(ConnectivityState.READY));
  private final Attributes affinity =
    return PickFirstLoadBalancerProvider.isEnabledHappyEyeballs();
    assertThat(pickerCaptor.getAllValues().size()).isEqualTo(2);
    // valid weights yet.
    public String getChannelTarget() {
    verify(helper, times(3)).createSubchannel(
    assertThat(sequence.get()).isEqualTo(9);
    VerifyingScheduler sss = new VerifyingScheduler(weights, new AtomicInteger(random.nextInt()));
    assertThat(getAddressesFromPick(weightedPicker)).isEqualTo(servers.get(1));
          for (int i = 0; i < 1000; i++) {
  public void unknownWeightIsAvgWeight() {
  @Test
  }
    // Now send a second child LB state an ORCA update, so there's real weights
      EquivalentAddressGroup eag = new EquivalentAddressGroup(addr);
    assertThat(getNumFilteredPendingTasks()).isEqualTo(1);
      picks[sss.pick()] += 1;
    verify(mockMetricRecorder, times(times)).recordDoubleHistogram(
    Subchannel readySubchannel2  = it.next();
    assertThat(Math.abs(pickCount.get(servers.get(2)) / 1000.0 - 3.0 / 9)).isLessThan(0.002);
    Iterator<Subchannel> it = subchannels.values().iterator();
    Subchannel readySubchannel2  = it.next();
    weightedChild1.new OrcaReportListener(weightedConfig.errorUtilizationPenalty).onLoadReport(
          });
  @Test
          .isLessThan(0.002);
import static org.mockito.Mockito.eq;
    // Each time weights are updated, WRR will see if each subchannel weight is useable. As we have

    // Since we have weights on all the child LB states, the weight update should not result in
    // after blackout period
    assertThat(weightedPickerStr).contains("errorUtilizationPenalty=1.0");
        InternalCallMetricRecorder.createMetricReport(
            Attributes.newBuilder().set(MAJOR_KEY, "I got the keys").build();
  public void enableOobLoadReportConfig() {


    verify(helper, times(3)).createSubchannel(any(CreateSubchannelArgs.class));
  }
            eq(ConnectivityState.READY), pickerCaptor2.capture());
              .setWeightExpirationPeriodNanos(5).build())
    assertThat(picks).isEqualTo(expectedPicks);
  private ArgumentCaptor<SubchannelPicker> pickerCaptor2;
    assertThat(pickerCaptor.getValue().pickSubchannel(mockArgs))
        .forNonError(ConnectivityState.READY));
            WeightedRoundRobinLoadBalancerConfig.newBuilder()
import io.grpc.LoadBalancer.Subchannel;
    getSubchannelStateListener(readySubchannel1).onSubchannelState(ConnectivityStateInfo
    for (int i = 0; i < 6; i++) {
    assertThat(Math.abs(pickCount.get(servers.get(2)) / 10000.0 - subchannel3PickRatio ))
          .isLessThan(0.002);
        InternalCallMetricRecorder.createMetricReport(
        InternalCallMetricRecorder.createMetricReport(
    // max gets clamped to mean*maxRatio = 50 for this set of weights. So if we

    getSubchannelStateListener(readySubchannel1).onSubchannelState(ConnectivityStateInfo
        WeightedRoundRobinLoadBalancerConfig.newBuilder().build();
          .setApplicationUtilization(applicationUtilization)
    }
import static org.mockito.Mockito.mock;
    double weight3 = 100 / (0.86 + 3.14159 / 100F * weightedConfig.errorUtilizationPenalty);
        weightedConfig.errorUtilizationPenalty).onLoadReport(
        .addService(ServerServiceDefinition.builder(
    assertThat(sss.pick()).isEqualTo(1);

        .setAttributes(affinity).build()));
    // within blackout period, fallback to simple round robin

    // Flip the three subchannels to READY state to initiate the WRR logic
        InternalCallMetricRecorder.createMetricReport(
      return channelTarget;

    syncContext.execute(() -> wrr.acceptResolvedAddresses(ResolvedAddresses.newBuilder()
    MetricReport report3 = InternalCallMetricRecorder.createMetricReport(
import io.grpc.LoadBalancer.SubchannelStateListener;

        .forNonError(ConnectivityState.READY));
    @Override
    verify(mockMetricRecorder, times(times)).addLongCounter(
  @Test
  @Test(expected = NullPointerException.class)
    VerifyingScheduler sss = new VerifyingScheduler(weights, sequence);
  }
    assertThat(picks).isEqualTo(expectedPicks);
  }
        Metadata.Key.of(
          .isLessThan(0.002);
import io.grpc.stub.StreamObserver;
    Iterator<Subchannel> it = subchannels.values().iterator();
      assertThat(Math.abs(pickCount.getOrDefault(i, 0) / 1000.0 - weights[i] / totalWeight))
    verify(helper, times(3)).createSubchannel(
              oobCalls.add(clientCall);
  }
import io.grpc.ConnectivityStateInfo;
  }
    trailer.put(
    float[] weights = {1.43f, 2.119f};

    syncContext.execute(() -> wrr.acceptResolvedAddresses(ResolvedAddresses.newBuilder()
    assertThat(pickResult.getStreamTracerFactory()).isNotNull(); // verify per-request listener
    assertThat(sequence.get()).isEqualTo(6);

    Subchannel readySubchannel1 = it.next();
            .forNonError(ConnectivityState.READY));
      pickCount.put(result, pickCount.getOrDefault(result, 0) + 1);
    double totalWeight = 1.3 + 2.5 + 3.23 + 4.11 + 7.001;
    final Subchannel subchannel2 = subchannels.get(Collections.singletonList(servers.get(2)));
    for (int i = 0; i < 2; i++) {
        }),
    // are out of the blackout.
    int[] picks = new int[3];
      picks[sss.pick()] += 1;
    double totalWeight = 22 / 0.12 + 40 / 0.28 + 100 / 0.86;

            any(CreateSubchannelArgs.class)); // 3 from setup plus 3 from the execute
    }
    // subchannel3's weight is average of subchannel1 and subchannel2
        weightedConfig.errorUtilizationPenalty).onLoadReport(


    }
    pickByWeight(report1, report2, report3, 999 / 0.1 / totalWeight, cappedMin / totalWeight,
import io.grpc.util.AbstractTestHelper;
  }
  }
  // Verifies that the MetricRecorder has been called to record a long counter value of 1 for the
  }
            0.1, 0, 0.1, 1, 0, new HashMap<>(), new HashMap<>(), new HashMap<>()));
    // edge cases are working. Since this is racy, we just care it happened at least once.

      pickCount.put(result, pickCount.getOrDefault(result, 0) + 1);
            .forNonError(ConnectivityState.READY));
      pickCount.merge(addresses, 1, Integer::sum);
import io.grpc.LoadBalancer.Helper;
    WeightedChildLbState weightedChild2 = (WeightedChildLbState) getChild(weightedPicker, 1);
    getSubchannelStateListener(readySubchannel1).onSubchannelState(ConnectivityStateInfo
            .forNonError(ConnectivityState.READY));
    sss.pick();
    Subchannel connectingSubchannel = it.next();
  @Test
    // Weights become stale in three minutes. Let's move ahead in time by 3 minutes and make sure
            .setAddresses(servers).setLoadBalancingPolicyConfig(weightedConfig)
            0.1, 0, 0.1, 1, 0, new HashMap<>(), new HashMap<>(), new HashMap<>()));
    int expectedTasks = isEnabledHappyEyeballs() ? 2 : 1;
    assertThat(sequence.get()).isEqualTo(0);
    verify(helper, times(3)).createSubchannel(

    public int nextInt() {
    VerifyingScheduler sss = new VerifyingScheduler(weights, new AtomicInteger(random.nextInt()));
  }
    assertThat(pickCount.size()).isEqualTo(2);
  public WeightedRoundRobinLoadBalancerTest() {
  @Captor

  @Test
  private static WeightedRoundRobinPicker getWrrPicker(SubchannelPicker picker) {
    int expectedTasks = isEnabledHappyEyeballs() ? 2 : 1;
    int[] picks = new int[3];
    pickCount.put(servers.get(0), new AtomicInteger(0));
    verify(helper, times(2)).updateBalancingState(
  private WeightedRoundRobinLoadBalancer wrr;
    // We pick 201 elements and ensure that the second channel (with epsilon

    verify(metrics, atLeast(1)).addLongCounter(
import io.grpc.protobuf.ProtoUtils;
        .addEqualityGroup(
    int[] expectedPicks = new int[] {2, 2, 2};
    Random random = new Random(0);
    }
    getSubchannelStateListener(readySubchannel2).onSubchannelState(ConnectivityStateInfo
    assertThat(Math.abs(pickCount.get(servers.get(1)).get() / 2000.0 - 1.0 / 3)).isLessThan(0.002);
    int[] expectedPicks = new int[] {2, 2, 2};
    fakeClock.forwardTime(3, TimeUnit.MINUTES);
      double eps) {
            WeightedRoundRobinLoadBalancerConfig.newBuilder()
        .setAddresses(servers).setLoadBalancingPolicyConfig(weightedConfig)
    pickByWeight(report1, report2, report3, 22 / 0.12 / totalWeight,
  private MetricRecorder mockMetricRecorder;
    Iterator<Subchannel> it = subchannels.values().iterator();
    syncContext.execute(() -> wrr.acceptResolvedAddresses(ResolvedAddresses.newBuilder()
    double avgSubchannelPickRatio = 1.0 / 3;
    float[] weights = {81f, 1f, 1f, 1f, 1f, 1f, 1f, 1f,

    }
    testHelperInstance = new TestHelper();
    double meanWeight = (999 / 0.1 + 2 / 0.9 + 100 / 0.86) / 3;
  }
    verifyLongCounterRecord("grpc.lb.wrr.rr_fallback", 3, 1);
  public void testContainsNegativeWeightUseMean() {
  public void pickByWeight_largeWeight_withEps_defaultErrorUtilizationPenalty() {
    assertThat(picks).isEqualTo(expectedPicks);
    return AbstractTestHelper.getNumFilteredPendingTasks(fakeClock);
    WeightedRoundRobinLoadBalancerConfig defaults =

    for (Subchannel subchannel: subchannels.values()) {
        0.1, 0, 0.1, 999, 0, new HashMap<>(), new HashMap<>(), new HashMap<>());

    picker.pickSubchannel(mockArgs);
    assertThat(getNumFilteredPendingTasks()).isEqualTo(1);
            .forNonError(ConnectivityState.READY));
    WeightedChildLbState weightedChild2 = (WeightedChildLbState) getChild(weightedPicker, 1);
    assertThat(picks).isEqualTo(expectedPicks);
    assertThat(getNumFilteredPendingTasks()).isEqualTo(1);
    pickCount.clear();
import io.grpc.NoopMetricSink;
    // give us three "rr_fallback" metric events as we don't yet have any weights to do weighted
    weightedChild2.new OrcaReportListener(weightedConfig.errorUtilizationPenalty).onLoadReport(r2);
            WeightedRoundRobinLoadBalancerConfig.newBuilder().build(),
    int[] picks = new int[3];
  private String backendService = "the-backend-service";
    // event.
import io.grpc.internal.FakeClock;
  }
    weightedChild1.new OrcaReportListener(weightedConfig.errorUtilizationPenalty).onLoadReport(
    }
            .setAttributes(affinity).build()));
        InternalCallMetricRecorder.createMetricReport(
      servers.add(eag);
    double totalWeight = 22 / 0.12 + 40 / 0.28 + 100 / 0.86;
        InternalCallMetricRecorder.createMetricReport(
  @Rule
    WeightedChildLbState weightedChild1 = (WeightedChildLbState) getChild(weightedPicker, 0);
      @Override
    MetricReport report2 = InternalCallMetricRecorder.createMetricReport(
            0.1, 0, 0.1, 1, 0, new HashMap<>(), new HashMap<>(), new HashMap<>()));
    int[] expectedPicks = new int[] {3, 2, 1};
          weightedPicker.pickSubchannel(mockArgs);
    MetricReport report3 = InternalCallMetricRecorder.createMetricReport(
public class WeightedRoundRobinLoadBalancerTest {
            any(CreateSubchannelArgs.class));
  private static void reportLoadOnRpc(
      testHelperInstance.setChannel(sc, channel);
            return new ServerCall.Listener<Void>() {};
    double weight2 = 2 / (0.9 + 1.8 / 2F * weightedConfig.errorUtilizationPenalty); // ~0.317

  public void metrics() {

        argThat(new ArgumentMatcher<DoubleHistogramMetricInstrument>() {
    assertThat(sss.pick()).isEqualTo(1);
            Duration.newBuilder().setSeconds(20).setNanos(30000000).build()).build();
    VerifyingScheduler sss = new VerifyingScheduler(weights, new AtomicInteger(random.nextInt()));
    // round-robin.
    //timer fires, new weight updated
        InternalCallMetricRecorder.createMetricReport(
    verify(helper, times(2)).updateBalancingState(
    assertThat(Math.abs(pickCount.get(servers.get(1)) / 10000.0 - 0.5)).isLessThan(0.002);
            0.2, 0, 0.1, 1, 0, new HashMap<>(), new HashMap<>(), new HashMap<>()));

            .setAddresses(servers).setLoadBalancingPolicyConfig(weightedConfig)
    MetricReport report2 = InternalCallMetricRecorder.createMetricReport(
    MetricSink metrics = mock(MetricSink.class, delegatesTo(new NoopMetricSink()));
  }
    helper = mock(Helper.class, delegatesTo(testHelperInstance));
            .setAttributes(affinity).build()).isOk()).isFalse();
    assertThat(fakeClock.forwardTime(10, TimeUnit.SECONDS)).isEqualTo(expectedTasks);
    WeightedRoundRobinPicker weightedPicker =
            0.2, 0, 0.1, 1, 0, new HashMap<>(), new HashMap<>(), new HashMap<>()));

        argThat((instr) -> instr.getName().equals("grpc.lb.wrr.rr_fallback")),
    VerifyingScheduler sss = new VerifyingScheduler(weights, new AtomicInteger(random.nextInt()));

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

    getSubchannelStateListener(connectingSubchannel).onSubchannelState(ConnectivityStateInfo

    }
        eq(1L),
    assertThat(fakeClock.forwardTime(11, TimeUnit.SECONDS)).isEqualTo(1);
    }
  }
    int[] expectedPicks = new int[] {50, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1};
  // given amount of times.
    pickByWeight(report1, report2, report3, avgSubchannelPickRatio, avgSubchannelPickRatio,
    int[] picks = new int[3];
    childTracer.inboundTrailers(trailer);
    assertThat(getNumFilteredPendingTasks()).isEqualTo(0);
    }
  private final TestHelper testHelperInstance;
            eq(ConnectivityState.READY), pickerCaptor.capture());
      picks[sss.pick()] += 1;
        getWrrPicker(pickerCaptor.getAllValues().get(0));
    WeightedChildLbState weightedChild2 = (WeightedChildLbState) getChild(weightedPicker, 1);
  public void pickByWeight_normalWeight_withEps_customErrorUtilizationPenalty() {
            .setAttributes(affinity).build()));
    MetricReport report3 = InternalCallMetricRecorder.createMetricReport(
  private ArgumentCaptor<SubchannelPicker> pickerCaptor;
    }

    getSubchannelStateListener(readySubchannel2).onSubchannelState(ConnectivityStateInfo
        .addEqualityGroup(


        cappedMin / totalWeight);
      this.delegate = new StaticStrideScheduler(weights, sequence);
        0.86, 0, 0.1, 100, 0, new HashMap<>(), new HashMap<>(), new HashMap<>());
    Map<EquivalentAddressGroup, Integer> pickCount = new HashMap<>();
import io.grpc.CallOptions;
    WeightedChildLbState weightedChild1 = (WeightedChildLbState) getChild(weightedPicker, 0);
          public boolean matches(DoubleHistogramMetricInstrument doubleHistogramInstrument) {
            new HashMap<>(), new HashMap<>()));
    assertThat(recorder.getError()).isNull();
    verify(helper, times(3)).createSubchannel(
            40 / 0.28 / totalWeight, 100 / 0.86 / totalWeight
    // We should also see six records of endpoint weights. They should all be for 0 as we don't yet
    verify(helper, times(3)).createSubchannel(
                    InvocationOnMock invocation) throws Throwable {
        getWrrPicker(pickerCaptor.getAllValues().get(1));
    // WRR creates a picker that updates the weights for each of the child subchannels. This should
    assertThat(sequence.get()).isEqualTo(8);
    }
    MetricReport report2 = InternalCallMetricRecorder.createMetricReport(
      this.sequence = sequence;
        .setAttributes(affinity).build()));
  public void wrrConfig_TimeValueNonNull() {
      return "FakeSocketAddress-" + name;

      super(fakeClock, syncContext);
    Subchannel readySubchannel3  = it.next();
import io.grpc.LoadBalancer.SubchannelPicker;
        0.72, 0.12, 0.1, 22, 0, new HashMap<>(), new HashMap<>(), new HashMap<>());
      int start = sequence.get();
    Subchannel readySubchannel1 = it.next();
    syncContext.execute(() -> wrr.acceptResolvedAddresses(ResolvedAddresses.newBuilder()
    verifyLongCounterRecord("grpc.lb.wrr.rr_fallback", 0, 1);
    syncContext.execute(() -> wrr.acceptResolvedAddresses(ResolvedAddresses.newBuilder()
    assertThat(Math.abs(pickCount.get(servers.get(0)) / 1000.0 - 1.0 / 2)).isAtMost(0.1);
import io.grpc.Status;
      this.nextInt = nextInt;
    verify(helper, times(3)).createSubchannel(
      EquivalentAddressGroup result = getAddressesFromPick(weightedPicker);
import org.mockito.Captor;
    for (int i = 0; i < 1000; i++) {
    }
    getSubchannelStateListener(readySubchannel2)
        .setAttributes(affinity).build()));
 * Licensed under the Apache License, Version 2.0 (the "License");
    verify(helper, times(3)).createSubchannel(
    WeightedChildLbState weightedChild2 = (WeightedChildLbState) getChild(weightedPicker, 1);
        InternalCallMetricRecorder.createMetricReport(
            .setAttributes(affinity).build()));
    }
  public void testAllInvalidWeightsIsRoundRobin() {
        new FakeRandom(0));
              .setErrorUtilizationPenalty(Float.NaN).build())
    getSubchannelStateListener(readySubchannel1).onSubchannelState(ConnectivityStateInfo
import io.grpc.xds.WeightedRoundRobinLoadBalancer.WeightedChildLbState;
        .onSubchannelState(ConnectivityStateInfo.forNonError(ConnectivityState.READY));
  }
    FakeSocketAddress(String name) {
      int result = sss.pick();
      this.max = weights.length;

  public void weightExpired() {
      // return constant value to disable init deadline randomization in the scheduler
    reset(mockMetricRecorder);
    verifyLongCounterRecord("grpc.lb.wrr.rr_fallback", 1, 1);
    assertThat(fakeClock.forwardTime(11, TimeUnit.SECONDS)).isEqualTo(expectedTasks);
    assertThat(fakeClock.forwardTime(10, TimeUnit.SECONDS)).isEqualTo(expectedTasks);
    barrier.await();
    pickByWeight(report1, report2, report3, weight1 / totalWeight, weight2 / totalWeight,
        eq(ConnectivityState.READY), pickerCaptor.capture());
  public void pickByWeight_largeWeight() {
    }
    weightedChild1.new OrcaReportListener(weightedConfig.errorUtilizationPenalty).onLoadReport(
        .forNonError(ConnectivityState.READY));
            WeightedRoundRobinLoadBalancerConfig.newBuilder().build(),

    Map<EquivalentAddressGroup, Integer> pickCount = new HashMap<>();
    public TestHelper() {
    }

                .setAddresses(servers).setLoadBalancingPolicyConfig(weightedConfig)
  private final SynchronizationContext syncContext = new SynchronizationContext(
              .setErrorUtilizationPenalty(0.5F).build())

    AtomicInteger sequence = new AtomicInteger(0);
    MetricReport report1 = InternalCallMetricRecorder.createMetricReport(
  public void rrFallback() {
    assertThat(weightedPickerStr).contains("pickers=");
  }
import io.grpc.util.MultiChildLoadBalancer.ChildLbState;
      ClientStreamTracer.StreamInfo.newBuilder().build();
            eq(ConnectivityState.READY), pickerCaptor.capture());

    MetricReport report1 = InternalCallMetricRecorder.createMetricReport(
        InternalCallMetricRecorder.createMetricReport(
              ClientCall<OrcaLoadReportRequest, OrcaLoadReport> clientCall = mock(ClientCall.class);
      picks[sss.pick()] += 1;
    int expectedTasks = isEnabledHappyEyeballs() ? 2 : 1;
    Map<EquivalentAddressGroup, Integer> pickCount = new HashMap<>();
    WeightedChildLbState weightedChild2 = (WeightedChildLbState) getChild(weightedPicker, 1);
    assertThat(sss.pick()).isEqualTo(2);
    for (int i = 0; i < 10000; i++) {
  }
    verify(helper, times(3)).createSubchannel(
        .addEqualityGroup(

import com.github.xds.data.orca.v3.OrcaLoadReport;
        40 / 0.28 / totalWeight, 100 / 0.86 / totalWeight
      return nextInt;
    double totalWeight = 999 / 0.1 + cappedMin + cappedMin;
    MetricReport report1 = InternalCallMetricRecorder.createMetricReport(
        .directExecutor()
    verifyLongCounterRecord("grpc.lb.wrr.endpoint_weight_stale", 0, 1);
    weightedChild2.new OrcaReportListener(weightedConfig.errorUtilizationPenalty).onLoadReport(
        .addEqualityGroup(
    inOrder.verify(helper).updateBalancingState(eq(CONNECTING), any());
    assertThat(recorder.awaitCompletion(10, TimeUnit.SECONDS)).isTrue();
    verifyLongCounterRecord("grpc.lb.wrr.endpoint_weight_stale", 1, 3);
    // We go forward in time past the default 10s blackout period for the first child. The weights
  public void emptyWeights() {
  private static final ClientStreamTracer.StreamInfo STREAM_INFO =
        .forNonError(ConnectivityState.READY));
          .build())
    Iterator<Subchannel> it = subchannels.values().iterator();


    WeightedChildLbState weightedChild1 = (WeightedChildLbState) getChild(weightedPicker, 0);
    }
    Map<EquivalentAddressGroup, Integer> pickCount = new HashMap<>();
    int[] picks = new int[weights.length];
    assertThat(Math.abs(pickCount.get(servers.get(1)) / 1000.0 - 1.0 / 3)).isAtMost(0.1);
    }

    syncContext.execute(() -> wrr.acceptResolvedAddresses(ResolvedAddresses.newBuilder()
          .setMemUtilization(memoryUtilization)
    WeightedRoundRobinPicker weightedPicker =
        OrcaLoadReport.newBuilder()
    float[] weights = {3.0f, -1.0f, 1.0f};
        0.98, 0.28, 0.1, 40, 0, new HashMap<>(), new HashMap<>(), new HashMap<>());

      int result = sss.pick();
    Subchannel readySubchannel1 = it.next();
    VerifyingScheduler sss = new VerifyingScheduler(weights, new AtomicInteger(random.nextInt()));
          .build());
    }

    for (int i = 0; i < 1000; i++) {
import io.grpc.SynchronizationContext;
  }
    for (int i = 0; i < 6; i++) {
  @Test
    public MetricRecorder getMetricRecorder() {
  @Test
  public final MockitoRule mockito = MockitoJUnit.rule();
  private final Queue<ClientCall<OrcaLoadReportRequest, OrcaLoadReport>> oobCalls =
            0.2, 0, 0.1, 1, 0, new HashMap<>(), new HashMap<>(), new HashMap<>()));
    assertThat(fakeClock.forwardTime(10, TimeUnit.SECONDS)).isEqualTo(expectedTasks);
        0.9, 0, 0.1, 2, 1.8, new HashMap<>(), new HashMap<>(), new HashMap<>());

  private int getNumFilteredPendingTasks() {
  public void testMinClamped() {
    float[] weights = {100f, 1e-10f};
    }
import com.google.common.collect.Lists;
  private void verifyDoubleHistogramRecord(String name, int times, double value) {
  }
  }
        eq(Lists.newArrayList(locality, backendService)));
            .setAttributes(affinity).build()));
    getSubchannelStateListener(readySubchannel1).onSubchannelState(ConnectivityStateInfo

    barrier.await();
    VerifyingScheduler sss = new VerifyingScheduler(weights, new AtomicInteger(random.nextInt()));
        0.86, 0, 0.1, 100, 0, new HashMap<>(), new HashMap<>(), new HashMap<>());
  private static final Metadata.Key<OrcaLoadReport> ORCA_LOAD_METRICS_KEY =
    verify(helper, times(2)).updateBalancingState(

        .build()
  @Test
    VerifyingScheduler sss = new VerifyingScheduler(weights, new AtomicInteger(0));
    assertThat(sequence.get()).isEqualTo(-1);
    pickResult = rawPicker.pickSubchannel(mockArgs);
    float[] weights = {1.3f, 2.5f, 3.23f, 4.11f, 7.001f};
      PickResult pickResult = weightedPicker.pickSubchannel(mockArgs);
            WeightedRoundRobinLoadBalancerConfig.newBuilder()
 * distributed under the License is distributed on an "AS IS" BASIS,
    assertThat(pickCount.size()).isEqualTo(2);
  private static EquivalentAddressGroup getAddresses(PickResult pickResult) {
import io.grpc.NameResolver;
  }
    Subchannel readySubchannel2  = it.next();
    WeightedChildLbState weightedChild1 = (WeightedChildLbState) getChild(weightedPicker, 0);
  public void emptyConfig() {
                "loadBalancingConfig", Arrays.asList(Collections.singletonMap(
    syncContext.execute(() -> wrr.acceptResolvedAddresses(ResolvedAddresses.newBuilder()
  @Test
    assertThat(Math.abs(pickCount.get(servers.get(1)) / 10000.0 - subchannel2PickRatio ))
    verifyNoMoreInteractions(mockArgs);
    double totalWeight = weight1 + weight2 + weight3;
  public void blackoutPeriod() {
        eq(Lists.newArrayList(channelTarget)),
            .setAttributes(affinity).build()));
      double applicationUtilization,
  @Test
            pickCount.get(result.getAddresses()).addAndGet(1);
    verify(helper, times(3)).updateBalancingState(
 *
    }
        .setAddresses(svs2).setLoadBalancingPolicyConfig(weightedConfig)
