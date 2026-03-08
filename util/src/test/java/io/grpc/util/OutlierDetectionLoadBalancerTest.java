            new SuccessRateEjection.Builder()
  /**
        new Answer<Subchannel>() {
        {true}, {false}
    // tracer the underlying LB/picker is using.
  @Test

import org.mockito.stubbing.Answer;
  /**
  @Test
    assertThat(s).isEqualTo(readySubchannel);
    // With no delegate tracers factory a call to the OD tracer should still work

  /**
  public void successRateOneOutlier_unejected() {
    // The subchannel gets updated with two new addresses
        newSubchannelList.add(newSubchannel);
    deliverSubchannelState(subchannel1, ConnectivityStateInfo.forNonError(READY));
                healthListeners.get(constructedEag));
                .setRequestVolume(1)
  public void successRateOneOutlier_enforcementPercentage() {
import io.grpc.internal.TestUtils.StandardLoadBalancerProvider;
    ImmutableList<EquivalentAddressGroup> addressUpdate
    // Make sure that we can pick the single READY subchannel.

    // New config sets enforcement percentage to 0.
    // The underlying fake LB provider is configured with a factory that returns a mock stream
    generateLoad(ImmutableMap.of(subchannel1, Status.DEADLINE_EXCEEDED), 7);
    EndpointTracker newAddressTracker = loadBalancer.endpointTrackerMap.get(
    clientStreamTracer.inboundHeaders();
    subchannel2 = subchannelIterator.next();
              ? maxCallsMap.get(subchannel) : Integer.MAX_VALUE;


        .setChildConfig(newChildConfig(fakeLbProvider, null)).build();
                .setRequestVolume(10).build())
  @Test
   * The success rate algorithm leaves a healthy set of addresses alone.
        errorPickerCaptor.capture());
    }


  public void successRateOneOutlier_notEnoughVolume() {
                .setMinimumHosts(3)
            new SuccessRateEjection.Builder()
    }
  public void acceptResolvedAddresses_intervalUpdate() {
  }
   * The success rate algorithm leaves a healthy set of addresses alone.
        servers.get(0).getAddresses().get(0), servers.get(1).getAddresses().get(0))));
import java.util.ArrayList;

import io.grpc.LoadBalancer;
    forwardTime(config);
    PickResult pickResult = picker.pickSubchannel(mock(PickSubchannelArgs.class));
                .setMinimumHosts(3)


    assertThat(oldAddressTracker.activeVolume()).isEqualTo(0);
            .setSuccessRateEjection(new SuccessRateEjection.Builder().build())
      verify(healthListener).onSubchannelState(ConnectivityStateInfo.forNonError(READY));
  @Test
    public LoadBalancer newLoadBalancer(Helper helper) {
   */
  private Subchannel subchannel2;

    // Move forward in time to a point where the detection timer has fired.
  @Mock
    EndpointTracker oldAddressTracker = loadBalancer.endpointTrackerMap.get(
        .setChildConfig(newChildConfig(roundRobinLbProvider, null)).build();
              }
  @Test
    assertThat(task.dueTimeNanos).isEqualTo(config.intervalNanos);
    FakeLoadBalancer(Helper helper) {
    OutlierDetectionLoadBalancerConfig config = new OutlierDetectionLoadBalancerConfig.Builder()
  public void failurePercentageNoOutliers() {
  }
                .setRequestVolume(10).build())
    deliverSubchannelState(readySubchannel, ConnectivityStateInfo.forNonError(READY));
    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(config, servers));
        .setFailurePercentageEjection(
    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(config, servers));

          CreateSubchannelArgs.Builder args = CreateSubchannelArgs.newBuilder()
    EquivalentAddressGroup singleAddressEndpoint = new EquivalentAddressGroup(Arrays.asList(
      // ...and then to TRANSIENT_FAILURE as outlier detection ejected it.
      verify(healthListeners.get(servers.get(0)), times(2)).onSubchannelState(csiCaptor.capture());
        .setChildConfig(newChildConfig(mockChildLbProvider, null)).build();
  }
                .setMinimumHosts(3)
        .setMaxEjectionPercent(50)
import io.grpc.util.OutlierDetectionLoadBalancer.EndpointTracker;
                .setRequestVolume(10)
  }
    assertEjectedSubchannels(ImmutableSet.of(ImmutableSet.copyOf(servers.get(0).getAddresses())));
            new SuccessRateEjection.Builder()
        .setChildConfig(newChildConfig(roundRobinLbProvider, null)).build();
        .setFailurePercentageEjection(

    assertEjectedSubchannels(ImmutableSet.of(ImmutableSet.copyOf(servers.get(0).getAddresses())));
    OutlierDetectionLoadBalancerConfig config = new OutlierDetectionLoadBalancerConfig.Builder()
  /** Both algorithms configured, but no outliers. */

        }
    assertEjectedSubchannels(ImmutableSet.of(
                .setRequestVolume(10)
  public void mathChecksOut() {
    forwardTime(config);
        buildResolvedAddress(config, new EquivalentAddressGroup(mockSocketAddress)));
      for (Subchannel subchannel : subchannelList) {
      Subchannel sc = mock(Subchannel.class);
    when(mockHelper.getSynchronizationContext()).thenReturn(syncContext);



  }


            new FailurePercentageEjection.Builder()
@RunWith(Parameterized.class)
  private final Map<EquivalentAddressGroup, SubchannelStateListener> healthListeners =
    // Move forward in time to a point where the detection timer has fired.
   * Outlier detection first enabled, then removed.
package io.grpc.util;
    public void shutdown() {
        resolvedAddresses.toBuilder().setLoadBalancingPolicyConfig(childConfig).build());
            new SuccessRateEjection.Builder()
  @Test
    // interval.
    OutlierDetectionLoadBalancerConfig config = new OutlierDetectionLoadBalancerConfig.Builder()
      int maxCalls =

  /**
                .setRequestVolume(10).build())
    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(config, servers));

    assertEjectedSubchannels(ImmutableSet.of());
        .setChildConfig(newChildConfig(roundRobinLbProvider, null)).build();
 * Unless required by applicable law or agreed to in writing, software
        .setChildConfig(newChildConfig(roundRobinLbProvider, null)).build();
    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(config, servers));
        .setChildConfig(newChildConfig(fakeLbProvider, null)).build();
        buildResolvedAddress(config, new EquivalentAddressGroup(mockSocketAddress)));
    }
   */
import static io.grpc.ConnectivityState.READY;
  public boolean hasHealthConsumer;

        ImmutableMap.of(subchannel3, 1), 7);
  /** Success rate detects two outliers and error percentage three. */
  private Subchannel subchannel1;

        .setMaxEjectionPercent(50)



   */
        = ImmutableList.of(newAddressGroup1, newAddressGroup2);
                .setRequestVolume(20).build())
  public void handleNameResolutionError_noChildLb() {
        .setMaxEjectionPercent(50)
      }


    SubchannelPicker picker = pickerCaptor.getAllValues()

    // Move forward in time to a point where the detection timer has fired.
    int totalEjected = 0;
    // The ejected subchannel gets updated with another address in the map that is not ejected
    ScheduledTask task = fakeClock.getPendingTasks().iterator().next();
  private ArgumentCaptor<SubchannelPicker> pickerCaptor;
          Subchannel subchannel = helper.createSubchannel(args.build());

    final Subchannel readySubchannel = subchannels.values().iterator().next();
                .setRequestVolume(10)
    FakeSocketAddress(String name) {
    OutlierDetectionLoadBalancerConfig config = new OutlierDetectionLoadBalancerConfig.Builder()
        manyAddEndpoint, manyAddEndpoint2, singleAddressEndpoint);

  }
        ImmutableMap.of(subchannel1, Status.DEADLINE_EXCEEDED),
    addressUpdate = ImmutableList.of(newAddressGroup1);

          @Override
                .setMinimumHosts(3)
    // Move forward in time to a point where the detection timer has fired.
            subchannel2, Status.DEADLINE_EXCEEDED,
    assertThat(oldAddressTracker.getSubchannels()).doesNotContain(subchannel);
 * limitations under the License.
      assertThat(connectivityStateInfos.get(1).getStatus().getCode()).isEqualTo(Code.UNAVAILABLE);
            args.addOption(HEALTH_CONSUMER_LISTENER_ARG_KEY,
import org.junit.runners.Parameterized;
      verify(healthListeners.get(servers.get(0)), times(2)).onSubchannelState(csiCaptor.capture());
  @Test

    // Move forward in time to a point where the detection timer has fired.
    OutlierDetectionSubchannel subchannel = oldAddressTracker.getSubchannels()
  }
  }
  }
                .setMinimumHosts(3)


    OutlierDetectionLoadBalancerConfig config = new OutlierDetectionLoadBalancerConfig.Builder()
import static org.mockito.Mockito.verifyNoInteractions;
        subchannel3, Status.DEADLINE_EXCEEDED), 7);
                .setMinimumHosts(3)
    // The replaced address should no longer have the subchannel associated with it.
    }
    forwardTime(config);

    generateLoad(ImmutableMap.of(
  }
  public void acceptResolvedAddresses() {
  public void failurePercentageOneOutlier_notEnoughAddressesWithVolume() {
  }

 * Copyright 2022 The gRPC Authors
    loadBalancer.handleNameResolutionError(Status.DEADLINE_EXCEEDED);

                .setStdevFactor(1).build())
  private final LoadBalancerProvider roundRobinLbProvider = new StandardLoadBalancerProvider(

   */
    });
            new SuccessRateEjection.Builder()
      = Maps.newLinkedHashMap();


        .setMaxEjectionPercent(50)
import java.util.Set;
  public void acceptResolvedAddresses_outlierDetectionDisabled() {
                .setMinimumHosts(3)
    EquivalentAddressGroup manyAddEndpoint = new EquivalentAddressGroup(Arrays.asList(

    OutlierDetectionLoadBalancerConfig config = new OutlierDetectionLoadBalancerConfig.Builder()
  /**
    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(
      when(sc.getInternalSubchannel()).thenReturn(sc);
import io.grpc.EquivalentAddressGroup;
          }
    loadBalancer.acceptResolvedAddresses(
        .setFailurePercentageEjection(
    generateLoad(ImmutableMap.of(subchannel1, Status.DEADLINE_EXCEEDED), 7);
  private OutlierDetectionLoadBalancer loadBalancer;
    EquivalentAddressGroup oldAddressGroup = servers.get(0);
 */
    OutlierDetectionLoadBalancerConfig config = new OutlierDetectionLoadBalancerConfig.Builder()
    OutlierDetectionSubchannel trackedSubchannel
            new FailurePercentageEjection.Builder()
            new FailurePercentageEjection.Builder()
    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(config, servers));
    assertEjectedSubchannels(ImmutableSet.of());
                .setRequestVolume(10)
    OutlierDetectionLoadBalancerConfig config = new OutlierDetectionLoadBalancerConfig.Builder()
    OutlierDetectionLoadBalancerConfig config = new OutlierDetectionLoadBalancerConfig.Builder()
      deliverSubchannelState(READY);

    assertThat(fakeClock.getPendingTasks()).isEmpty();

            when(subchannel.getAllAddresses()).thenReturn(args.getAddresses());
    assertThat(oldAddressTracker.getSubchannels()).doesNotContain(subchannel);
  public void successRateThreeOutliers_maxEjectionPercentage() {
                .setMinimumHosts(3)
        .setMaxEjectionPercent(50)
                subchannelStateListeners.put(subchannel,
            new SuccessRateEjection.Builder()
  @Captor

      ArgumentCaptor<ConnectivityStateInfo> csiCaptor = ArgumentCaptor.forClass(
    // Since we brought enforcement percentage to 0, no additional ejection should have happened.
            new SuccessRateEjection.Builder()

    fakeClock.forwardTime(config.maxEjectionTimeNanos + 1, TimeUnit.NANOSECONDS);

    for (EquivalentAddressGroup addressGroup: servers) {
  /**
    OutlierDetectionLoadBalancerConfig config = new OutlierDetectionLoadBalancerConfig.Builder()
      return Status.OK;
    ResolvedAddresses resolvedAddresses = buildResolvedAddress(config,
        callCountMap.put(subchannel, ++calls);
    forwardTime(config);
            new FailurePercentageEjection.Builder()
    // No subchannels should have been ejected.
  private ResolvedAddresses buildResolvedAddress(OutlierDetectionLoadBalancerConfig config,


    forwardTime(config);
    EquivalentAddressGroup newAddress2 = servers.get(2);
    // Move forward in time to a point where the detection timer has fired.
        .iterator().next();
          loadBalancer.endpointTrackerMap.get(
    for (Entry<Set<SocketAddress>, EndpointTracker> entry :
      if (hasHealthConsumer) {
  @Captor
  }
    assertThat(task.getDelay(TimeUnit.NANOSECONDS)).isEqualTo(config.intervalNanos);
        .setChildConfig(newChildConfig(fakeLbProvider, null)).build();
   * A subchannel with multiple addresses will again become eligible for outlier detection if it
          ConnectivityStateInfo.class);
  }
  }
  private static class FakeSocketAddress extends SocketAddress {
    subchannelStateListeners.get(subchannel).onSubchannelState(newState);
      ClientStreamTracer clientStreamTracer = pickResult.getStreamTracerFactory()
  @Captor
      verifyNoInteractions(healthListener);
    // The one subchannel that was returning errors should be ejected.
        .setMaxEjectionPercent(50)
 * Licensed under the Apache License, Version 2.0 (the "License");

    }
    // Move forward in time to a point where the detection timer has fired.
    assertThat(subchannel.isEjected()).isFalse();
   */
        .get(pickerCaptor.getAllValues().size() - 1);
    // Move forward in time to a point where the detection timer has fired.
    // The one subchannel that was returning errors should be ejected.
        ImmutableMap.of(subchannel1, Status.DEADLINE_EXCEEDED),


    when(mockHelper.getScheduledExecutorService()).thenReturn(
  }
        .setMaxEjectionPercent(50)
    }
                .setMinimumHosts(3)
import static org.mockito.Mockito.doAnswer;
    forwardTime(config);
  }
        servers.get(2).getAddresses().get(0), servers.get(3).getAddresses().get(0)));


    OutlierDetectionLoadBalancerConfig config = new OutlierDetectionLoadBalancerConfig.Builder()
  /**


   */

        .iterator().next();
   * The failure percentage algorithm does not apply if we don't have enough addresses that have the
import java.util.Arrays;
    // Handling of resolved addresses is delegated
   * Any ClientStreamTracer.Factory set by the delegate picker should still get used.
  public void delegatePickTracerFactoryPreserved() {
            new SuccessRateEjection.Builder()

        .setChildConfig(newChildConfig(roundRobinLbProvider, null)).build();
    assertEjectedSubchannels(ImmutableSet.of(ImmutableSet.copyOf(servers.get(0).getAddresses())));
  @Test
                .build())
                .setRequestVolume(10).build())
            CreateSubchannelArgs args = (CreateSubchannelArgs) invocation.getArguments()[0];
      servers.add(eag);
    private final Helper helper;
  public void successRateOneOutlier_notEnoughAddressesWithVolume() {
    // Pending task should be gone since OD is disabled.
    verify(mockChildLb).acceptResolvedAddresses(
    // The old tracker should also have its call counters cleared.
    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(config, servers.get(0)));
   */
        .setFailurePercentageEjection(

        });

    // not changing in the config, the next task due time should remain unchanged.
    // tracer.
    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(config, servers));
      SubchannelPicker picker = new SubchannelPicker() {
    assertThat(addressTracker.getSubchannels()).doesNotContain(trackedSubchannel);

  private ArgumentCaptor<ConnectivityState> connectivityStateCaptor;
  public void delegatePick() throws Exception {

        new EquivalentAddressGroup(mockSocketAddress)));
    subchannel3 = subchannelIterator.next();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    // We set the mock factory to null to indicate that the delegate does not have its own tracer.
        .setFailurePercentageEjection(
                .setRequestVolume(10)
    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(config, servers));
      Map<Subchannel, Integer> maxCallsMap, int expectedStateChanges) {
        }
        .setFailurePercentageEjection(
        .setChildConfig(newChildConfig(fakeLbProvider, null)).build();
        .setSuccessRateEjection(
    HashMap<Subchannel, Integer> callCountMap = new HashMap<>();
        ImmutableSet.of(oldAddressGroup.getAddresses().get(0)));
    EndpointTracker newAddressTracker1 = loadBalancer.endpointTrackerMap.get(

    Iterator<Subchannel> subchannelIterator = subchannels.values().iterator();
    deliverSubchannelState(subchannel4, ConnectivityStateInfo.forNonError(READY));
    OutlierDetectionLoadBalancerConfig config = new OutlierDetectionLoadBalancerConfig.Builder()
      // The subchannel went through two state transitions...
    // The one subchannel that was returning errors should be ejected.
        .newClientStreamTracer(ClientStreamTracer.StreamInfo.newBuilder().build(), new Metadata());
   * required volume.
    generateLoad(
            new SuccessRateEjection.Builder()
import com.google.common.collect.Lists;
                .setMinimumHosts(3)
            new FailurePercentageEjection.Builder()
        for (SocketAddress address : eag.getAddresses()) {
    loadBalancer.acceptResolvedAddresses(resolvedAddresses);
    verify(mockStreamTracer).inboundHeaders();
  public final MockitoRule mockitoRule = MockitoJUnit.rule();
    forwardTime(config);
      if (fakeChildLb == null) {
    generateLoad(
        .setIntervalNanos(config.intervalNanos * 2)
              ImmutableSet.of(addressGroup.getAddresses().get(0))).subchannelsEjected() ? 1 : 0;
                .setEnforcementPercentage(0).build()) // Configured, but not enforcing.
      subchannelList = newSubchannelList;


  };
    forwardTime(config);
 *
    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(config, servers));
  public void failurePercentageOneOutlier() {
          public Subchannel answer(InvocationOnMock invocation) throws Throwable {

  @Test
                .setStdevFactor(1).build())
        // subchannel2 has only 19 calls which results in failure percentage not triggering.
  }
    assertThat(task.getDelay(TimeUnit.NANOSECONDS)).isEqualTo(config.intervalNanos);
  @Test
import com.google.common.collect.Maps;


    assertThat(newAddressTracker1.getSubchannels()).contains(subchannel);
        .setMaxEjectionPercent(50)
            }).when(subchannel).start(any(SubchannelStateListener.class));

          .newClientStreamTracer(null, null);
    fakeClock.forwardTime(15, TimeUnit.SECONDS);
        .setChildConfig(newChildConfig(roundRobinLbProvider, null)).build();
      // ...and then to TRANSIENT_FAILURE as outlier detection ejected it.
    assertThat(fakeClock.getPendingTasks()).hasSize(1);
        .setMaxEjectionPercent(50)
    // configured with a 0 tolerance threshold.
    // Some time passes and a second update comes down, but now the timer has had a chance to run,


      }

            new SuccessRateEjection.Builder()
        .setChildConfig(newChildConfig(mockChildLbProvider, null)).build();
        .setSuccessRateEjection(
      }
          subchannel.start(mock(SubchannelStateListener.class));
  private final LoadBalancerProvider fakeLbProvider = new StandardLoadBalancerProvider(
  private ClientStreamTracer.Factory mockStreamTracerFactory;

  public void successRateOneOutlier_configChange() {
      subchannels.put(Arrays.asList(eag), sc);
    subchannel.updateAddresses(addressUpdate);
import io.grpc.SynchronizationContext;
  private SocketAddress mockSocketAddress;

  private Helper mockHelper;
  }
   * The child LB might recreate subchannels leaving the ones we are tracking
          .that(entry.getValue().subchannelsEjected())
                .setRequestVolume(10)

    fakeClock.forwardTime(4, TimeUnit.SECONDS);

    @Override
          deliverSubchannelState(READY);
   */


    OutlierDetectionLoadBalancerConfig config = new OutlierDetectionLoadBalancerConfig.Builder()

                .setMinimumHosts(3)
    // No subchannels should have been ejected.
    deliverSubchannelState(subchannel2, ConnectivityStateInfo.forNonError(READY));
                .setMinimumHosts(3)
        .setChildConfig(newChildConfig(fakeLbProvider, null)).build();
   */

    assertThat(oldAddressTracker.inactiveVolume()).isEqualTo(0);
        new EquivalentAddressGroup(mockSocketAddress));
        .setMaxEjectionPercent(50)
    // Move forward in time to a point where the detection timer has fired.

    clientStreamTracer.inboundHeaders();
    // Simulates a situation where a load balancer might recreate some of the subchannels it is

    OutlierDetectionLoadBalancerConfig config = new OutlierDetectionLoadBalancerConfig.Builder()
        .setChildConfig(newChildConfig(fakeLbProvider, null)).build();
    // Three subchannels with problems, but one only has a single call that failed.

        .setMaxEjectionPercent(50)

   * The enforcementPercentage configuration should be honored.
      for (EquivalentAddressGroup eag: resolvedAddresses.getAddresses()) {
import java.util.List;
    @Override
    assertThat(loadBalancer.endpointTrackerMap.size()).isEqualTo(3);


        subchannel1, Status.DEADLINE_EXCEEDED,
    verifyNoInteractions(mockStreamTracer);

   * orphaned in the address tracker. Make sure subchannels that are shut down get

                .setRequestVolume(10).build())
  @Test
    assertThat(fakeClock.getPendingTasks()).hasSize(1);
        public PickResult pickSubchannel(PickSubchannelArgs args) {
    assertEjectedSubchannels(ImmutableSet.of());

            new FailurePercentageEjection.Builder()
    assertThat(connectivityStateCaptor.getValue()).isEqualTo(ConnectivityState.TRANSIENT_FAILURE);

            .createSubchannel(
        ImmutableSet.of(oldAddressGroup.getAddresses().get(0)));
        servers.get(0).getAddresses().get(0), servers.get(1).getAddresses().get(0)));
      return mockChildLb;
  /**
    // There is one outlier, but because enforcementPercentage is 0, nothing should be ejected.
            new FailurePercentageEjection.Builder()
    subchannel.updateAddresses(addressUpdate);
    verify(mockHelper, times(2)).updateBalancingState(stateCaptor.capture(),
                return null;
        subchannel.shutdown();
    // No outliers, no ejections.
import io.grpc.internal.FakeClock;

    assertThat(subchannel.isEjected()).isFalse();
  @Test
                .setMinimumHosts(3)
  @Test
    verify(mockHelper, times(2)).updateBalancingState(stateCaptor.capture(),
    if (hasHealthConsumer) {
    @Override
import static org.mockito.Mockito.mock;
  }
  public void failurePercentageOneOutlier_notEnoughVolume() {
    assertEjectedSubchannels(ImmutableSet.of());
        .setMaxEjectionPercent(50)
        .setSuccessRateEjection(
    ClientStreamTracer clientStreamTracer = pickResult.getStreamTracerFactory()

    assertEjectedSubchannels(ImmutableSet.of());
    }
    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(config, servers));
    // Sanity check to make sure the delegate tracer does not get called.

    assertEjectedSubchannels(ImmutableSet.of(

  private LoadBalancer mockChildLb;


      Maps.newLinkedHashMap();

    assertThat(oldAddressTracker.getSubchannels()).doesNotContain(subchannel);
import java.util.Map.Entry;
  // Generates 100 calls, 20 each across the subchannels. Default status is OK.
        public void uncaughtException(Thread t, Throwable e) {
    EquivalentAddressGroup newAddress1 = servers.get(1);
  public void multipleAddressesEndpoint() {

   * Tests different scenarios when the timer interval in the config changes.
    OutlierDetectionLoadBalancerConfig config = new OutlierDetectionLoadBalancerConfig.Builder()
    EquivalentAddressGroup newAddressGroup1 = servers.get(1);
        .setFailurePercentageEjection(
    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(config, servers));
        .setSuccessRateEjection(new SuccessRateEjection.Builder().build())
            when(subchannel.getAttributes()).thenReturn(args.getAttributes());
    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(config, servers));
    forwardTime(config);
import java.util.Iterator;



    return Arrays.asList(new Object[][] {
    loadBalancer.handleNameResolutionError(Status.DEADLINE_EXCEEDED);
        .setSuccessRateEjection(
  private Subchannel subchannel4;
            new SuccessRateEjection.Builder()
    }
        .setFailurePercentageEjection(
    config = new OutlierDetectionLoadBalancerConfig.Builder()
    deliverSubchannelState(subchannel3, ConnectivityStateInfo.forNonError(READY));
import java.util.Collection;
      return fakeChildLb;
    verify(mockHelper, times(expectedStateChanges)).updateBalancingState(stateCaptor.capture(),
    // The one subchannel that was returning errors should be ejected.
        .setChildConfig(newChildConfig(mockChildLbProvider, null)).build();
    OutlierDetectionLoadBalancerConfig config = new OutlierDetectionLoadBalancerConfig.Builder()
    // The task is scheduled to run after a delay set in the config.
        ImmutableMap.of(
    // Should see thee ejected, success rate cathes the first two, error percentage the
    forwardTime(config);
    loadBalancer.acceptResolvedAddresses(resolvedAddresses);
            .setChildConfig(newChildConfig(mockChildLbProvider, null)).build(),
    assertThat(fakeClock.getPendingTasks()).hasSize(1);
    forwardTime(config);

    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(config, servers));

    // There is a single pending task to run the outlier detection algorithm
    generateLoad(statusMap, null, expectedStateChanges);
    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(config, servers));
   */
    generateLoad(ImmutableMap.of(subchannel1, Status.DEADLINE_EXCEEDED), 6);


        7);
import io.grpc.util.OutlierDetectionLoadBalancer.OutlierDetectionLoadBalancerConfig.SuccessRateEjection;
                .setMinimumHosts(3)
    when(subchannel1.getAllAddresses()).thenReturn(addressUpdate);
import org.mockito.invocation.InvocationOnMock;
 */
        .setSuccessRateEjection(new SuccessRateEjection.Builder().build())

      }
  void assertEjectedSubchannels(Collection<Set<SocketAddress>> addresses) {
                .setMinimumHosts(3)
        ImmutableMap.of(subchannel1, Status.DEADLINE_EXCEEDED),

    loadBalancer.acceptResolvedAddresses(
      assertThat(connectivityStateInfos.get(1).getStatus().getDescription()).isEqualTo(
    // Calls to a stream tracer created with the factory in the result should make it to a stream

      "fake_policy") {
  /**
        subchannel2, Status.DEADLINE_EXCEEDED), 7);

        .setSuccessRateEjection(
  /**
   */

            new SuccessRateEjection.Builder().setMinimumHosts(3).setRequestVolume(10).build())
        .setMaxEjectionPercent(50)
    // The one subchannel that was returning errors should be ejected.
    verify(mockChildLb).handleNameResolutionError(Status.DEADLINE_EXCEEDED);
        pickerCaptor.capture());
   * Three outliers, second one ejected even if ejecting it goes above the max ejection percentage,

  private Subchannel subchannel3;
 * See the License for the specific language governing permissions and
  /**
            new FailurePercentageEjection.Builder()
          "The subchannel has been ejected by outlier detection");
      new Thread.UncaughtExceptionHandler() {
import org.mockito.ArgumentCaptor;
        ImmutableSet.of(servers.get(0).getAddresses().get(0)),
    PickResult pickResult = picker.pickSubchannel(mock(PickSubchannelArgs.class));
    forwardTime(config);
                    (SubchannelStateListener) invocation.getArguments()[0]);

    assertThat(oldAddressTracker.inactiveVolume()).isEqualTo(0);
    Subchannel s = pickResult.getSubchannel();


    final Subchannel readySubchannel = subchannels.values().iterator().next();
   */
                .setEnforcementPercentage(0).build())
    }

        fakeClock.getScheduledExecutorService());
            new FailurePercentageEjection.Builder()
  public void setUp() {
public class OutlierDetectionLoadBalancerTest {
  @Captor
  // Forwards time past the moment when the timer will fire.
    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(config, servers));
        .setMaxEjectionPercent(50)
        .setChildConfig(newChildConfig(roundRobinLbProvider, null)).build();
    generateLoad(
    // The one subchannel that was returning errors should be ejected.
import io.grpc.Status.Code;
              public Void answer(InvocationOnMock invocation) throws Throwable {

    assertEjectedSubchannels(ImmutableSet.of(ImmutableSet.of(
    List<EquivalentAddressGroup> manyAddEndpointServer = ImmutableList.of(manyAddEndpoint);
        .setChildConfig(newChildConfig(roundRobinLbProvider, null)).build();
        .setMaxEjectionPercent(100)
   */
        .setFailurePercentageEjection(
import com.google.common.collect.ImmutableList;
    assertThat(addressTracker).isNotNull();
      "foo_policy") {
    // There is a single pending task to run the outlier detection algorithm
    assertEjectedSubchannels(ImmutableSet.of());

        .setSuccessRateEjection(new SuccessRateEjection.Builder().build())
      return "FakeSocketAddress-" + name;
      assertThat(connectivityStateInfos.get(0).getState()).isEqualTo(READY);
    EquivalentAddressGroup manyAddEndpoint2 = new EquivalentAddressGroup(Arrays.asList(
  @Test
        .setChildConfig(newChildConfig(roundRobinLbProvider, null)).build();
    assertThat(totalEjected).isEqualTo(2);
    // Move forward in time to a point where the detection timer has fired.
                .setRequestVolume(10)
    }
        .setSuccessRateEjection(
    deliverSubchannelState(readySubchannel, ConnectivityStateInfo.forNonError(READY));
   */
    subchannel5 = subchannelIterator.next();
  }

    if (hasHealthConsumer) {

import static org.mockito.Mockito.when;
        ImmutableSet.of(servers.get(1).getAddresses().get(0))));
    assertEjectedSubchannels(ImmutableSet.of(ImmutableSet.copyOf(servers.get(0).getAddresses())));
    // Move forward in time to a point where the detection timer has fired.
      EquivalentAddressGroup... servers) {
        .setChildConfig(newChildConfig(roundRobinLbProvider, null)).build();
            lastPickIndex = 0;
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.internal.FakeClock.ScheduledTask;
      // ...it first went to the READY state...
    verify(mockChildLb).shutdown();
                .build())
        = ImmutableList.of(newAddress1, newAddress2);
  private void generateLoad(Map<Subchannel, Status> statusMap, int expectedStateChanges) {
import com.google.common.collect.ImmutableMap;
        @Override
    // If the timer has not run yet the task is just rescheduled to run after the new delay.

    @Override
    assertEjectedSubchannels(ImmutableSet.of(ImmutableSet.copyOf(servers.get(0).getAddresses())));


        .setLoadBalancingPolicyConfig(config).build();

    }
                .setEnforcementPercentage(0)
    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(
    subchannel4 = subchannelIterator.next();
   */
   */
    ImmutableList<Double> values = ImmutableList.of(600d, 470d, 170d, 430d, 300d);
                .setRequestVolume(20).build())

    // become unejected.
   * Assure the tracer works even when the underlying LB does not have a tracer to delegate to.
  @Test
                .setRequestVolume(10).build())
      EquivalentAddressGroup eag = new EquivalentAddressGroup(addr);
        .setSuccessRateEjection(new SuccessRateEjection.Builder().build())
 * Unit tests for {@link OutlierDetectionLoadBalancer}.
    }
        .setFailurePercentageEjection(
        .setSuccessRateEjection(
  public void successRateAndFailurePercentage_errorPercentageOutlier() {
    OutlierDetectionLoadBalancerConfig config = new OutlierDetectionLoadBalancerConfig.Builder()
import org.mockito.junit.MockitoJUnit;

   * The success rate algorithm ejects the outlier.
    forwardTime(config);
            new SuccessRateEjection.Builder()
            new SuccessRateEjection.Builder()

        ImmutableSet.of(oldAddressGroup.getAddresses().get(0)));
    // Move forward in time to a point where the detection timer has fired.
      };
  public void successRateTwoOutliers() {
import java.util.concurrent.TimeUnit;
    SubchannelPicker picker = pickerCaptor.getAllValues().get(1);
import java.util.Map;

    // The address should not have been ejected.
    ImmutableList<EquivalentAddressGroup> addressUpdate


          subchannelList.add(subchannel);
        ImmutableMap.of(subchannel2, 19),
    when(mockHelper.getChannelLogger()).thenReturn(channelLogger);
                .setRequestVolume(10)
        ImmutableSet.of(oldAddressGroup.getAddresses().get(0))));

 * You may obtain a copy of the License at

        .setMaxEjectionPercent(30)
                .setRequestVolume(10)
      List<ConnectivityStateInfo> connectivityStateInfos = csiCaptor.getAllValues();
    fakeClock.forwardTime(config.intervalNanos + 1, TimeUnit.NANOSECONDS);
      assertThat(connectivityStateInfos.get(1).getStatus().getDescription()).isEqualTo(
        .setChildConfig(newChildConfig(roundRobinLbProvider, null)).build();

                .setMinimumHosts(3)
    // The new interval time has passed. The next task due time should have been pushed back another
    // Now we produce more load, but the subchannel has started working and is no longer an outlier.
   */
  private void generateLoad(Map<Subchannel, Status> statusMap,
      List<ConnectivityStateInfo> connectivityStateInfos = csiCaptor.getAllValues();
 *

        subchannel2, Status.DEADLINE_EXCEEDED,
        .setMaxEjectionPercent(50)

    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(config, servers));
    // Move forward in time to a point where the detection timer has fired.
    PickResult pickResult = picker.pickSubchannel(mock(PickSubchannelArgs.class));
  private void forwardTime(OutlierDetectionLoadBalancerConfig config) {


        .setFailurePercentageEjection(

  }
import io.grpc.ConnectivityStateInfo;
      assertThat(connectivityStateInfos.get(0).getState()).isEqualTo(READY);
  }

        .setSuccessRateEjection(

import io.grpc.LoadBalancer.CreateSubchannelArgs;
    when(mockHelper.createSubchannel(any(CreateSubchannelArgs.class))).then(
  private final List<EquivalentAddressGroup> servers = Lists.newArrayList();
                .setRequestVolume(10).build())

                .setEnforcementPercentage(0)

        fakeChildLb = new FakeLoadBalancer(helper);
        .setChildConfig(newChildConfig(mockChildLbProvider, childConfig)).build();
    EquivalentAddressGroup oldAddressGroup = servers.get(0);
        newChildConfig(mockChildLbProvider, null)).build();
    generateLoad(ImmutableMap.of(subchannel1, Status.DEADLINE_EXCEEDED), 7);
    assertEjectedSubchannels(ImmutableSet.of(ImmutableSet.copyOf(servers.get(0).getAddresses())));

    int lastPickIndex = -1;
    generateLoad(
        .setChildConfig(newChildConfig(roundRobinLbProvider, null)).build();
                .setRequestVolume(10).build())
    // We should see no ejections.
  }
    // There is one outlier, but because enforcementPercentage is 0, nothing should be ejected.
    void recreateSubchannels() {
import org.mockito.Captor;
      "round_robin") {
import io.grpc.util.OutlierDetectionLoadBalancer.SuccessRateOutlierEjectionAlgorithm;
   */

    EquivalentAddressGroup newAddressGroup2 = servers.get(2);
    assertThat(task.dueTimeNanos).isEqualTo(config.intervalNanos + config.intervalNanos + 1);
  @Test
    // No outliers, no ejections.
    assertThat(loadBalancer.addressMap.size()).isEqualTo(5);
                .setMinimumHosts(3)
    generateLoad(ImmutableMap.of(subchannel1, Status.DEADLINE_EXCEEDED), 6);
   * Confirm basic picking works by delegating to round_robin.
   * If a single address gets replaced by multiple, the subchannel becomes uneligible for outlier
      int calls = callCountMap.containsKey(subchannel) ? callCountMap.get(subchannel) : 0;
    OutlierDetectionLoadBalancerConfig config = new OutlierDetectionLoadBalancerConfig.Builder()
    }
    }
    public void handleNameResolutionError(Status error) {
    public LoadBalancer newLoadBalancer(Helper helper) {
    forwardTime(config);
    @Override
    OutlierDetectionLoadBalancerConfig config = new OutlierDetectionLoadBalancerConfig.Builder()
    }

        .setMaxEjectionPercent(50)
        servers.get(4).getAddresses().get(0)));
    for (SubchannelStateListener healthListener : healthListeners.values()) {
                .setRequestVolume(10).build())
    for (int i = 0; i < 5; i++) {

    OutlierDetectionLoadBalancerConfig config = new OutlierDetectionLoadBalancerConfig.Builder()

  /**
  /**

    task = fakeClock.getPendingTasks().iterator().next();
    // eject the first endpoint: (address0, address1)
    // the new delay to timer start should consider when the timer last ran and if the interval is


    assertEjectedSubchannels(ImmutableSet.of(ImmutableSet.of(servers.get(0).getAddresses().get(0)),
  public void subchannelUpdateAddress_singleReplaced() {
  @Before
    OutlierDetectionLoadBalancerConfig config = new OutlierDetectionLoadBalancerConfig.Builder()
   * if it stops being an outlier..
import static com.google.common.truth.Truth.assertThat;
import org.junit.Test;
    subchannel.updateAddresses(addressUpdate);
    // Before and after dual stack
   * detection.

    // The replaced address should no longer be tracked.
        ImmutableSet.of(newAddressGroup1.getAddresses().get(0)));

    EndpointTracker oldAddressTracker = loadBalancer.endpointTrackerMap.get(

    mockStreamTracerFactory = null;
            new FailurePercentageEjection.Builder()
        .newClientStreamTracer(ClientStreamTracer.StreamInfo.newBuilder().build(), new Metadata());
    subchannel1 = subchannelIterator.next();
 * you may not use this file except in compliance with the License.
import org.mockito.Mock;
   * The success rate algorithm ejects the outlier but after some time it should get unejected
      this.helper = helper;
import io.grpc.LoadBalancerProvider;

        pickerCaptor.capture());
        .setChildConfig(newChildConfig(roundRobinLbProvider, null)).build();
   * removed from the tracker.
    generateLoad(ImmutableMap.of(subchannel1, Status.DEADLINE_EXCEEDED), 7);
        .setMaxEjectionPercent(50)
  }

    generateLoad(ImmutableMap.of(subchannel1, Status.DEADLINE_EXCEEDED), 7);
    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(config, servers));
        // subchannel2 has only 19 calls which results in success rate not triggering.
import java.util.HashMap;
import org.junit.Before;
                .setMinimumHosts(3)
    assertEjectedSubchannels(ImmutableSet.of(ImmutableSet.copyOf(servers.get(0).getAddresses())));
  @Parameterized.Parameter


        ImmutableSet.of(servers.get(1).getAddresses().get(0)),
                .setMinimumHosts(3)
    // Move forward in time to a point where the detection timer has fired.
    // Another update takes the subchannel back to a single address.
    void deliverSubchannelState(ConnectivityState state) {
    config = new OutlierDetectionLoadBalancerConfig.Builder().setChildConfig(
        .setSuccessRateEjection(new SuccessRateEjection.Builder().build())
  /**
    }
  @Mock
  /**
import static com.google.common.truth.Truth.assertWithMessage;
      assertThat(connectivityStateInfos.get(1).getStatus().getCode()).isEqualTo(Code.UNAVAILABLE);
  @Test
  }
  }
          .pickSubchannel(mock(PickSubchannelArgs.class));
            subchannel3, Status.DEADLINE_EXCEEDED),

                .setRequestVolume(10).build()) // Configured, but not enforcing.
    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(config, manyAddEndpointServer));
    deliverSubchannelState(subchannel5, ConnectivityStateInfo.forNonError(READY));
        new EquivalentAddressGroup(mockSocketAddress)));

  }

    OutlierDetectionSubchannel subchannel = oldAddressTracker.getSubchannels()
  /**
   * The failure percentage algorithm ignores addresses without enough volume..
   * receives an update with a single address.
   */
        newSubchannel.start(mock(SubchannelStateListener.class));
   * The success rate algorithm ignores addresses without enough volume.
        .setLoadBalancingPolicyConfig(config).build();
                .setStdevFactor(1).build())
      assertThat(connectivityStateInfos.get(1).getState()).isEqualTo(TRANSIENT_FAILURE);
        .setSuccessRateEjection(new SuccessRateEjection.Builder().build())

            new FailurePercentageEjection.Builder()
              mockStreamTracerFactory);
  private final class FakeLoadBalancer extends LoadBalancer {
    // Make one of the subchannels READY.
        .setChildConfig(newChildConfig(roundRobinLbProvider, null)).build();
                .build())
  @Parameterized.Parameters(name = "{0}")
    assertEjectedSubchannels(ImmutableSet.of());
        new EquivalentAddressGroup(mockSocketAddress));

        .setChildConfig(newChildConfig(roundRobinLbProvider, null)).build();
  /**
   * Two outliers get ejected.
   * Base case for accepting new resolved addresses.
    assertEjectedSubchannels(ImmutableSet.of(
  private final LoadBalancerProvider mockChildLbProvider = new StandardLoadBalancerProvider(
  @Test
  // Asserts that the given addresses are ejected and the rest are not.
  public void shutdown() {
   * When the address a subchannel is associated with changes it should get tracked under the new
        .setSuccessRateEjection(
    }
                .setMinimumHosts(3)
      helper.updateBalancingState(state, picker);
  private Object newChildConfig(LoadBalancerProvider provider, Object config) {

  }
    // We produce an outlier, but don't give it enough calls to reach the minimum volume.

        ImmutableSet.of(oldAddressGroup.getAddresses().get(0))));
        .setMaxEjectionPercent(50)

        ImmutableSet.of(servers.get(2).getAddresses().get(0))));
  }
    // Make one of the subchannels READY.

  /**
    generateLoad(ImmutableMap.of(subchannel1, Status.DEADLINE_EXCEEDED), 7);
  public void childLbRecreatesSubchannels() {
        ImmutableMap.of(subchannel1, 19), 7);
  private FakeLoadBalancer fakeChildLb;
    generateLoad(ImmutableMap.of(subchannel2, Status.DEADLINE_EXCEEDED), 8);
  public void successRateAndFailurePercentage_noOutliers() {

    if (s instanceof HealthProducerHelper.HealthProducerSubchannel) {
  public void failurePercentageOneOutlier_enforcementPercentage() {
  };
    public String toString() {

        .setChildConfig(newChildConfig(roundRobinLbProvider, null)).build();
            final Subchannel subchannel = subchannels.get(args.getAddresses());

   */
                .setMinimumHosts(5)
import io.grpc.ChannelLogger;
            assertThat(healthListeners.get(constructedEag)).isNotNull();
            when(subchannel.getChannelLogger()).thenReturn(channelLogger);

  @Mock
  private final Map<List<EquivalentAddressGroup>, Subchannel> subchannels = Maps.newLinkedHashMap();
  /**
    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(config, servers));
  public void successRateNoOutliers() {
    }

    return ResolvedAddresses.newBuilder().setAddresses(ImmutableList.copyOf(servers))
      // ...it first went to the READY state...

  /**
        .setSuccessRateEjection(
    loadBalancer = new OutlierDetectionLoadBalancer(mockHelper, fakeClock.getTicker());
  }
    // Move forward in time to a point where the detection timer has fired.

    forwardTime(config);
  @Test
    // The new address should instead have the subchannel.
    when(subchannel1.getAllAddresses()).thenReturn(addressUpdate);
    manyAddEndpoint = new EquivalentAddressGroup(Arrays.asList(
    assertThat(loadBalancer.endpointTrackerMap.size()).isEqualTo(1);
    // Config update has doubled the interval
    generateLoad(ImmutableMap.of(), 8);
                .setRequestVolume(100).build()) // We won't produce this much volume...
  }
    generateLoad(ImmutableMap.of(
        .setMaxEjectionPercent(50)
  private final Map<Subchannel, SubchannelStateListener> subchannelStateListeners

import io.grpc.util.OutlierDetectionLoadBalancer.OutlierDetectionSubchannel;
    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(config, servers));
    fakeClock.forwardTime(config.intervalNanos + 1, TimeUnit.NANOSECONDS);
    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(config, servers.get(0)));
    assertThat(oldAddressTracker.activeVolume()).isEqualTo(0);
                .setThreshold(0)
                .setRequestVolume(20).build())
    OutlierDetectionLoadBalancerConfig config = new OutlierDetectionLoadBalancerConfig.Builder()
      });

  /** Both algorithms configured, error percentage detects an outlier. */
    // The one subchannel that was returning errors should be ejected.
  @Rule
            new SuccessRateEjection.Builder()
    forwardTime(config);
    assertThat(newAddressTracker.getSubchannels()).contains(subchannel);

  /**
  @Test
import io.grpc.util.OutlierDetectionLoadBalancer.OutlierDetectionLoadBalancerConfig;
   * required volume.
    // Move forward in time to a point where the detection timer has fired.
 * distributed under the License is distributed on an "AS IS" BASIS,
            return subchannel;

    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(config, servers));



          maxCallsMap != null && maxCallsMap.containsKey(subchannel)
                .setMinimumHosts(3)
    public Status acceptResolvedAddresses(ResolvedAddresses resolvedAddresses) {
        any())).thenReturn(mockStreamTracer);
          return PickResult.withSubchannel(subchannelList.get(lastPickIndex++),
                .setEnforcementPercentage(0).build())
import io.grpc.Status;
    EquivalentAddressGroup oldAddressGroup = servers.get(0);
        .setChildConfig(newChildConfig(roundRobinLbProvider, null)).build();
        .setSuccessRateEjection(
    // The one subchannel that was returning errors should be ejected.
    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(config, servers));
        .setMaxEjectionPercent(50)
    Object childConfig = "theConfig";


    forwardTime(config);
          EquivalentAddressGroup constructedEag = new EquivalentAddressGroup(address);
    }
        pickerCaptor.capture());
    assertEjectedSubchannels(ImmutableSet.of());
    when(mockStreamTracerFactory.newClientStreamTracer(any(),
import static org.mockito.Mockito.verify;
  public void successRateAndFailurePercentageThreeOutliers() {
        .setFailurePercentageEjection(
        .setMaxEjectionPercent(50)
    OutlierDetectionLoadBalancerConfig config = new OutlierDetectionLoadBalancerConfig.Builder()
        .setFailurePercentageEjection(
    EndpointTracker addressTracker =
        .setSuccessRateEjection(
    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(config, servers));
    }
      }

  @Test
                .setMinimumHosts(3)
    // Since the new address is not ejected, the ejected subchannel moving over to it should also
      List<EquivalentAddressGroup> servers) {
   * address and its ejection state should match what the address has.
    assertEjectedSubchannels(ImmutableSet.of());
    EndpointTracker oldAddressTracker = loadBalancer.endpointTrackerMap.get(
    verify(mockHelper).updateBalancingState(connectivityStateCaptor.capture(),
    @Override
    // tracking even if acceptResolvedAddresses() has not been called.
  }
    for (SubchannelStateListener healthListener : healthListeners.values()) {
        subchannel2, Status.DEADLINE_EXCEEDED), 13);
    generateLoad(ImmutableMap.of(subchannel1, Status.DEADLINE_EXCEEDED), 6);

  }
  public void successRateOneOutlier() {

   * as this matches Envoy behavior. The third one should not get ejected.
    }
    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(config, manyAddEndpointServer));
   */
      assertThat(connectivityStateInfos).hasSize(2);
  /**

   * {@code shutdown()} is simply delegated.
   * The success rate algorithm does not apply if we don't have enough addresses that have the
  };

    OutlierDetectionLoadBalancerConfig config = new OutlierDetectionLoadBalancerConfig.Builder()
    OutlierDetectionLoadBalancerConfig config = new OutlierDetectionLoadBalancerConfig.Builder()
  /**
        Subchannel newSubchannel = helper
                .setRequestVolume(10).build())

  }

    SubchannelPicker picker = pickerCaptor.getAllValues().get(2);
  public void successRateAndFailurePercentage_successRateOutlier_() { // with health listener
    assertThat(fakeClock.getPendingTasks()).hasSize(1);
          }
    // Make sure that we can pick the single READY subchannel.
        clientStreamTracer.streamClosed(
    double stdev = SuccessRateOutlierEjectionAlgorithm.standardDeviation(values, mean);
  }
                .setMinimumHosts(3)
                .setMinimumHosts(3)
    // unejected address.
                .setRequestVolume(10).build())
        .setSuccessRateEjection(
        loadBalancer.endpointTrackerMap.entrySet()) {
    ClientStreamTracer clientStreamTracer = pickResult.getStreamTracerFactory()
    final String name;
      assertWithMessage("not ejected: " + entry.getKey())
          }
    ResolvedAddresses resolvedAddresses = buildResolvedAddress(config,
  @Test
                .setMinimumHosts(3)


  /**
        .setChildConfig(newChildConfig(roundRobinLbProvider, null)).build();
  }
  @Test
  @Test
    for (int i = 0; i < 100; i++) {
import io.grpc.ClientStreamTracer;
  private void deliverSubchannelState(Subchannel subchannel, ConnectivityStateInfo newState) {
    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(config, servers));
  @Test
                .setRequestVolume(10).build())
      SubchannelStateListener healthListener = healthListeners.get(servers.get(0));
import io.grpc.LoadBalancer.SubchannelStateListener;
        .setMaxEjectionPercent(50)
    forwardTime(config);
    ChannelLogger channelLogger = mock(ChannelLogger.class);
  public void successRateAndFailurePercentage_errorPercentageOutlier_() { // with health listener
    // Make sure that we can pick the single READY subchannel.
import static org.mockito.Mockito.times;
    public LoadBalancer newLoadBalancer(Helper helper) {

    // The one subchannel that was returning errors should be ejected.
        new OutlierDetectionLoadBalancerConfig.Builder()
        .iterator().next();
  @Test


import org.junit.runner.RunWith;
    // Move forward in time to a point where the detection timer has fired.


  @Test
      return new RoundRobinLoadBalancer(helper);
        pickerCaptor.capture());
            new FailurePercentageEjection.Builder()
      SocketAddress addr = new FakeSocketAddress("server" + i);


    OutlierDetectionLoadBalancerConfig config = new OutlierDetectionLoadBalancerConfig.Builder()
        .setChildConfig(newChildConfig(roundRobinLbProvider, null)).build();
import com.google.common.collect.ImmutableSet;
    // Move forward in time to a point where the detection timer has fired.
    // The previously ejected subchannel should become unejected as it is now associated with an
        7);
   */
    // Move forward in time to a point where the detection timer has fired.
    // Move forward in time to a point where the detection timer has fired.

  public void successRateAndFailurePercentage_successRateOutlier() {
  private ArgumentCaptor<ConnectivityState> stateCaptor;
    // The subchannel is now associated with the single new address.
  }
   */

    generateLoad(ImmutableMap.of(), 7);

  /**

      s = ((HealthProducerHelper.HealthProducerSubchannel) s).delegate();
  @Test
  @Test
import io.grpc.LoadBalancer.Subchannel;
    // Move forward in time to a point where the detection timer has fired.
                .setMinimumHosts(5)
  }

      assertThat(connectivityStateInfos.get(1).getState()).isEqualTo(TRANSIENT_FAILURE);
        .setSuccessRateEjection(new SuccessRateEjection.Builder().build())

    generateLoad(ImmutableMap.of(subchannel1, Status.DEADLINE_EXCEEDED), 7);
    // Move forward in time to a point where the detection timer has fired.
    assertEjectedSubchannels(ImmutableSet.of(ImmutableSet.copyOf(servers.get(0).getAddresses())));
    // Make one of the subchannels READY.
    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(config, servers));
    generateLoad(ImmutableMap.of(), 7);
  private ArgumentCaptor<SubchannelPicker> errorPickerCaptor;



  @Test

    OutlierDetectionLoadBalancerConfig config = new OutlierDetectionLoadBalancerConfig.Builder()
import io.grpc.LoadBalancer.PickSubchannelArgs;
          if (hasHealthConsumer) {
    assertEjectedSubchannels(ImmutableSet.of(ImmutableSet.copyOf(servers.get(0).getAddresses())));
   */
  private final FakeClock fakeClock = new FakeClock();

  private Subchannel subchannel5;
    forwardTime(config);
import io.grpc.LoadBalancer.SubchannelPicker;
            .setChildConfig(newChildConfig(mockChildLbProvider, null)).build(),
  }
  public void subchannelUpdateAddress_multipleReplacedWithSingle() {

  @Test
  @Test
    // The old tracker should also have its call counters cleared.
    List<Subchannel> subchannelList;

  private ClientStreamTracer mockStreamTracer;
    // The one subchannel that was returning errors should be ejected.
    ResolvedAddresses resolvedAddresses = buildResolvedAddress(config,

            new SuccessRateEjection.Builder()
   * behavior no longer gets ejected.
import io.grpc.LoadBalancer.Helper;
    // The replaced address should no longer be tracked.
    manyAddEndpointServer = ImmutableList.of(
    loadBalancer.acceptResolvedAddresses(
  }
                CreateSubchannelArgs.newBuilder().setAddresses(subchannel.getAddresses()).build());
    generateLoad(ImmutableMap.of(subchannel1, Status.DEADLINE_EXCEEDED), 7);
          if (lastPickIndex < 0 || lastPickIndex > subchannelList.size() - 1) {


        = (OutlierDetectionSubchannel) addressTracker.getSubchannels().toArray()[0];

    double mean = SuccessRateOutlierEjectionAlgorithm.mean(values);
    // By default all calls will return OK.

    OutlierDetectionSubchannel subchannel = oldAddressTracker.getSubchannels()



              .setAddresses(constructedEag);

  @Test
  @Test
  }
    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(config, servers));

    // Move forward in time to a point where the detection timer has fired.

    forwardTime(config);
import io.grpc.LoadBalancer.PickResult;
    fakeChildLb.recreateSubchannels();
    OutlierDetectionLoadBalancerConfig config = new OutlierDetectionLoadBalancerConfig.Builder()
  }
        (EndpointTracker) loadBalancer.endpointTrackerMap.values().toArray()[0];

 *
import io.grpc.LoadBalancer.ResolvedAddresses;
                .setRequestVolume(10).build())
  }

            new FailurePercentageEjection.Builder()
            statusMap.containsKey(subchannel) ? statusMap.get(subchannel) : Status.OK);


            subchannel1, Status.DEADLINE_EXCEEDED,
    return GracefulSwitchLoadBalancer.createLoadBalancingPolicyConfig(provider, config);
   */

        servers.get(0).getAddresses().get(0), servers.get(1).getAddresses().get(0)));
    EquivalentAddressGroup newAddressGroup = servers.get(1);
    assertThat(loadBalancer.endpointTrackerMap).hasSize(1);
    subchannel.updateAddresses(ImmutableList.of(newAddressGroup));
            doAnswer(new Answer<Void>() {
    task = fakeClock.getPendingTasks().iterator().next();
        .setChildConfig(newChildConfig(fakeLbProvider, null)).build();
          throw new AssertionError(e);
    when(subchannel1.getAllAddresses()).thenReturn(addressUpdate);
    // No subchannels should remain ejected.
            .setSuccessRateEjection(new SuccessRateEjection.Builder().build())
        new OutlierDetectionLoadBalancerConfig.Builder()
    return ResolvedAddresses.newBuilder().setAddresses(ImmutableList.copyOf(servers))
import static org.mockito.ArgumentMatchers.any;

          ConnectivityStateInfo.class);
  @Mock

        .setSuccessRateEjection(
  public void subchannelUpdateAddress_singleReplacedWithMultiple() {

    if (hasHealthConsumer) {
    OutlierDetectionLoadBalancerConfig config = new OutlierDetectionLoadBalancerConfig.Builder()

    generateLoad(ImmutableMap.of(), 7);
        .setChildConfig(newChildConfig(roundRobinLbProvider, null)).build();
    // The subchannel gets updated with two new addresses
        buildResolvedAddress(config, new EquivalentAddressGroup(mockSocketAddress)));
                .setMinimumHosts(3)
        .setChildConfig(newChildConfig(roundRobinLbProvider, null)).build();
  }
        ImmutableSet.of(newAddressGroup.getAddresses().get(0)));

      subchannelList = new ArrayList<>();

import io.grpc.util.OutlierDetectionLoadBalancer.OutlierDetectionLoadBalancerConfig.FailurePercentageEjection;
import io.grpc.ConnectivityState;
   * The success rate algorithm ejects the outlier.
    // Move forward in time to a point where the detection timer has fired.
                .setMinimumHosts(3)
        .setFailurePercentageEjection(
          .isEqualTo(addresses.contains(entry.getKey()));
                .setEnforcementPercentage(0).build())
        }
  }
   * The success rate algorithm ejects the outlier, but then the config changes so that similar
  }
        .setSuccessRateEjection(new SuccessRateEjection.Builder().build())
  @Mock
      if (calls < maxCalls) {
/*
      this.name = name;
    assertThat(loadBalancer.addressMap.size()).isEqualTo(2);
}
    loadBalancer.acceptResolvedAddresses(resolvedAddresses);
  public void delegatePickTracerFactoryNotSet() throws Exception {
    // No outliers, no ejections.
            new FailurePercentageEjection.Builder()
    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(config, servers));
        .setMaxEjectionPercent(50)
    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(config, servers.get(0)));
  /** Round robin like fake load balancer. */
      assertThat(connectivityStateInfos).hasSize(2);


    forwardTime(config);


                .setRequestVolume(10).build()) // Configured, but not enforcing.
    config = new OutlierDetectionLoadBalancerConfig.Builder()
  public void handleNameResolutionError_withChildLb() {
            new FailurePercentageEjection.Builder()
    // same two plus the subchannel with the single failure.
import static io.grpc.ConnectivityState.TRANSIENT_FAILURE;
import io.grpc.Metadata;
    SubchannelPicker picker = pickerCaptor.getAllValues().get(1);
    OutlierDetectionLoadBalancerConfig config = new OutlierDetectionLoadBalancerConfig.Builder()
    verify(mockHelper, times(3)).updateBalancingState(stateCaptor.capture(),
    assertThat(task.dueTimeNanos).isEqualTo(config.intervalNanos + config.intervalNanos + 1);
      List<Subchannel> newSubchannelList = new ArrayList<>(subchannelList.size());

    generateLoad(ImmutableMap.of(subchannel1, Status.DEADLINE_EXCEEDED,
        new EquivalentAddressGroup(mockSocketAddress));
        .setSuccessRateEjection(

      totalEjected +=

  /** Both algorithms configured, success rate detects an outlier. */
                .setRequestVolume(10)
import org.mockito.junit.MockitoRule;
      verifyNoInteractions(healthListener);
import org.junit.Rule;
        .setFailurePercentageEjection(
    forwardTime(config);
   * The enforcementPercentage configuration should be honored.
      Subchannel subchannel = (Subchannel) pickResult.getSubchannel().getInternalSubchannel();
        ImmutableMap.of(subchannel2, 19),


        subchannel1, Status.DEADLINE_EXCEEDED,
  @Test
  private final SynchronizationContext syncContext = new SynchronizationContext(
                .setEnforcementPercentage(0).build()) // Configured, but not enforcing.
    assertThat(stdev).isEqualTo(147.32277488562318);
        @Override
      PickResult pickResult = picker
      ArgumentCaptor<ConnectivityStateInfo> csiCaptor = ArgumentCaptor.forClass(
        healthListeners.put(eag, mock(SubchannelStateListener.class));
    OutlierDetectionLoadBalancerConfig config = new OutlierDetectionLoadBalancerConfig.Builder()

    assertEjectedSubchannels(ImmutableSet.of());
    final Subchannel readySubchannel = subchannels.values().iterator().next();
  private ResolvedAddresses buildResolvedAddress(OutlierDetectionLoadBalancerConfig config,
        .setChildConfig(newChildConfig(roundRobinLbProvider, null)).build();
        .setSuccessRateEjection(
      // The subchannel went through two state transitions...

    // Move forward in time to a point where the detection timer has fired.
                .setMinimumHosts(3)
    forwardTime(config);
    forwardTime(config);
    @Override
    generateLoad(ImmutableMap.of(), 7);
    ScheduledTask task = fakeClock.getPendingTasks().iterator().next();
    loadBalancer.shutdown();
    deliverSubchannelState(readySubchannel, ConnectivityStateInfo.forNonError(READY));
              @Override
/**
    generateLoad(ImmutableMap.of(subchannel1, Status.DEADLINE_EXCEEDED), 7);
    // The old subchannel was returning errors and should be ejected.
    // This is not enough for success rate to catch, but failure percentage is
    assertThat(mean).isEqualTo(394);
  }
    generateLoad(ImmutableMap.of(subchannel1, Status.DEADLINE_EXCEEDED), 7);
    loadBalancer.acceptResolvedAddresses(buildResolvedAddress(config, servers.get(0)));
import java.net.SocketAddress;

  public static Iterable<Object[]> data() {
          "The subchannel has been ejected by outlier detection");
    forwardTime(config);
