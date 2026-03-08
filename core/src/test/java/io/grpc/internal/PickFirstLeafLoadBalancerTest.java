    // Accept same resolved addresses to update
        Lists.newArrayList(servers.get(0), servers.get(1), servers.get(2));
    // If obsolete subchannel becomes ready, the state should not be affected
    healthListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(Status.CANCELLED));
    List<EquivalentAddressGroup> oldServers = Lists.newArrayList(servers.get(0), servers.get(1));
    forwardTimeByConnectionDelay();


import java.util.ArrayList;
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    InOrder inOrder = inOrder(mockHelper, mockSubchannel1, mockSubchannel2);
    inOrder.verify(mockSubchannel2Attempt).start(stateListenerCaptor.capture());
        new FakeSocketAddress("server3"), Attributes.newBuilder().set(ATTR_WEIGHT, 1L).build());

    assertThat(index.getCurrentAddress()).isSameInstanceAs(addr1_4);
    assertEquals(TRANSIENT_FAILURE, loadBalancer.getConcludedConnectivityState());
  @Test
    List<EquivalentAddressGroup> addrs =


    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());

    inOrder.verify(mockHelper).updateBalancingState(eq(IDLE), pickerCaptor.capture());
    verifyNoMoreInteractions(mockHelper);
    stateListener2.onSubchannelState(ConnectivityStateInfo.forTransientFailure(CONNECTION_ERROR));
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));
    }
    // Starting first connection attempt
    List<EquivalentAddressGroup> oldServers = Lists.newArrayList(servers.get(0), servers.get(1));
  public void updateAddresses_intersecting_transient_failure() {
    // subchannel 3 still attempts a connection even though we stay in transient failure
  private FakeSubchannel mockSubchannel3n2;
    stateListener2.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));
    // Second subchannel gets TF, no UpdateBalancingState called
    // This tests the case where after an address update, the last address escapes a backoff

/*
    assertThat(index.getCurrentEagAttributes()).isSameInstanceAs(attrs1);

    when(mockSubchannel2.getAllAddresses()).thenReturn(Lists.newArrayList(servers.get(0)));
  private FakeSubchannel mockSubchannel5;

    loadBalancer.acceptResolvedAddresses(

    inOrder.verify(mockHelper).getScheduledExecutorService();
    // second subchannel connection attempt
    SubchannelPicker picker = pickerCaptor.getValue();
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    if (enableHappyEyeballs) {
  public void ready_then_transient_failure_again() {
    pickAfterResolved_shuffleImplicitUniform();
    inOrder.verify(mockSubchannel1).start(stateListenerCaptor.capture());
    assertEquals(PickResult.withNoResult(), picker.pickSubchannel(mockArgs));
    inOrder.verify(mockHelper).refreshNameResolution();
    originalHappyEyeballsEnabledValue =
    when(mockSubchannel1.getAllAddresses()).thenReturn(Lists.newArrayList(servers.get(0)));

    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(READY));


    SubchannelPicker picker = pickerCaptor.getValue();
   * This is currently only used for mocks, but could be used in a real test.
    // Creating first set of endpoints/addresses
    assertEquals(error, pickerCaptor.getValue().pickSubchannel(mockArgs).getStatus());
import io.grpc.ConnectivityState;
    // Accept Addresses and verify proper connection flow
    List<EquivalentAddressGroup> newServers =
  // For scheduled executor
      stateListener2 = stateListenerCaptor.getValue();
    inOrder.verify(mockSubchannel2).requestConnection();
    List<EquivalentAddressGroup> newServers = Lists.newArrayList(servers.get(0));
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));
    // verify that picker returns correct subchannel
    inOrder.verify(mockSubchannel1, never()).requestConnection();
    assertThat(index.isValid()).isTrue();
      verify(mockSubchannel2, times(1)).start(any());
    inOrder.verify(mockHelper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());


    inOrder.verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    // obsolete subchannels have no impact
    inOrder.verify(mockHelper, never()).refreshNameResolution();
        ConnectivityStateInfo.forTransientFailure(error));
    inOrder.verify(subchannels[0], never()).requestConnection(); // should wait for backoff delay
    verify(mockSubchannel1, times(1)).requestConnection();
      stateListener3 = stateListenerCaptor.getValue();


    // Sending TF state to one subchannel pushes index past end, but shouldn't do anything
    inOrder.verify(mockSubchannel3).shutdown();

  }
    loadBalancer.acceptResolvedAddresses(
  @Test
    inOrder.verify(mockHelper, times(0)).updateBalancingState(any(), any());
        ResolvedAddresses.newBuilder().setAddresses(oldServers).setAttributes(affinity).build());
  private final Attributes affinity = Attributes.newBuilder().set(FOO, "bar").build();
    InOrder inOrder = inOrder(mockHelper);
  private int[] countAddressSelections(int trials, List<EquivalentAddressGroup> eags) {
    when(mockSubchannel1.getAttributes()).thenReturn(
      stateListener2.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    verify(mockSubchannel3).shutdown();
  public boolean serializeRetries;
    // Failing second connection attempt
    List<EquivalentAddressGroup> oldServers = Lists.newArrayList(servers.get(0), servers.get(1));
import io.grpc.LoadBalancer.Subchannel;
    }
        new FakeSocketAddress("server1"), Attributes.newBuilder().set(ATTR_WEIGHT, 12L).build());
    inOrder.verify(mockSubchannel1).start(stateListenerCaptor.capture());
    // Creating second set of endpoints/addresses
import io.grpc.LoadBalancer.SubchannelStateListener;
    assertEquals(PickResult.withSubchannel(mockSubchannel1), picker.pickSubchannel(mockArgs));
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    InOrder inOrder = inOrder(mockHelper);
    verify(mockHelper, atLeast(0)).getScheduledExecutorService();
        Lists.newArrayList(servers.get(0), servers.get(1));
    // Failing second connection attempt
    inOrder.verify(mockSubchannel1).shutdown();

    List<EquivalentAddressGroup> eags = Collections.singletonList(null);
    verify(mockSubchannel1).requestConnection();
    SubchannelStateListener stateListener2 = stateListenerCaptor.getValue();

    stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(Status.INTERNAL));
    loadBalancer.acceptResolvedAddresses(
    forwardTimeByConnectionDelay(2);
    assertThat(counts[1]).isWithin(7).of(19); // 100*3/16
import io.grpc.LoadBalancer;
    // Seek to an address
      inOrder.verify(mockSubchannel2).shutdown();
    inOrder.verify(mockSubchannel2).start(stateListenerCaptor.capture());
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());
        eq(TRANSIENT_FAILURE), any(SubchannelPicker.class));
    List<EquivalentAddressGroup> addrs =
    assertThat(pickerCaptor.getValue().pickSubchannel(mockArgs)
      forwardTimeByConnectionDelay();
    verify(mockHelper).createSubchannel(createArgsCaptor.capture());

    fakeClock.forwardTime(backoffMillis, TimeUnit.MILLISECONDS);
    verify(mockHelper, atLeast(0)).getScheduledExecutorService();
    assertEquals(READY, loadBalancer.getConcludedConnectivityState());
        List<EquivalentAddressGroup> addrs = subchannel.getAllAddresses();

    verify(mockSubchannel5, never()).start(stateListenerCaptor.capture());
    InOrder inOrder = inOrder(mockHelper, mockSubchannel1, mockSubchannel2,
      stateListeners[2].onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
import org.mockito.junit.MockitoRule;

    InOrder inOrder = inOrder(mockHelper, mockSubchannel1, mockSubchannel2, mockSubchannel3,

  }
    inOrder.verify(mockHelper).updateBalancingState(eq(IDLE), pickerCaptor.capture());
    InOrder inOrder = inOrder(mockHelper, mockSubchannel1, mockSubchannel2,
    SocketAddress addr1 = new FakeSocketAddress("addr1");
    // Initial subchannel gets TF, LB is still in CONNECTING
    inOrder.verify(mockSubchannel1).start(stateListenerCaptor.capture());
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());
      this.name = name;
    assertEquals(PickResult.withNoResult(), pickResult);
    verify(mockSubchannel1, times(1)).requestConnection();
    if (enableHappyEyeballs) {
    verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    stateListener3.onSubchannelState(ConnectivityStateInfo.forTransientFailure(CONNECTION_ERROR));

    int[] counts = countAddressSelections(100, Arrays.asList(eag1, eag2, eag3));
    loadBalancer.acceptResolvedAddresses(
 * you may not use this file except in compliance with the License.
    assumeTrue(enableHappyEyeballs); // This test is only for happy eyeballs
    SubchannelPicker picker = pickerCaptor.getValue();
    EquivalentAddressGroup eag3 = new EquivalentAddressGroup(new FakeSocketAddress("server3"));
    // calling requestConnection() only starts next subchannel when it is in TF
    inOrder.verify(mockSubchannel1n2).requestConnection();
    Status error = Status.NOT_FOUND.withDescription("nameResolutionError");
        ResolvedAddresses.newBuilder().setAddresses(newServers).setAttributes(affinity).build());

    loadBalancer.requestConnection(); // should be handled without throwing exception
    verify(mockSubchannel2, times(1)).requestConnection();
    verify(mockHelper, atLeast(0)).getSynchronizationContext();
    assertEquals(error2, pickResult.getStatus());
    InOrder inOrder = inOrder(mockHelper, mockSubchannel1);
    inOrder.verify(mockSubchannel1n2).requestConnection();
    assertEquals(TRANSIENT_FAILURE, loadBalancer.getConcludedConnectivityState());
  public void updateAddresses_identical_transient_failure() {
    reset(mockHelper);
        new FakeSocketAddress("server1"),
    healthListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(Status.INTERNAL));
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());
    // callback from internal subchannel
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());

    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    // Creating second set of endpoints/addresses
    // Simulate first connection attempt coming out of backoff
    InetSocketAddress addr1_6 = new InetSocketAddress("f38:1:1", 1234);


    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));

      pickResult = requestingPicker2.pickSubchannel(mockArgs);
    List<EquivalentAddressGroup> addrs = Lists.newArrayList(servers.get(0), servers.get(1));
    assertEquals(Status.OK, pickerCaptor.getValue().pickSubchannel(mockArgs).getStatus());
    assertEquals(PickResult.withSubchannel(mockSubchannel2), picker.pickSubchannel(mockArgs));
    // attempts, in which case we should not report TRANSIENT_FAILURE.
    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());
    verify(mockSubchannel1).requestConnection();
      stateListeners[0].onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));

    // Going into IDLE state
    inOrder.verify(mockSubchannel3).requestConnection();
    List<EquivalentAddressGroup> oldServers = Lists.newArrayList(servers.get(0), servers.get(1));
    assertEquals(pick1, pick2);
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(IDLE));
    SubchannelStateListener stateListener3 = stateListenerCaptor.getValue();
    inOrder.verify(mockSubchannel2, never()).start(any());
    // Verify that started over and found a noop on connecting for first subchannel
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    stateListener2.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
    stateListener1.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    // The picker should only call requestConnection() once
  @Test
}
    verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
  public void updateAddresses_intersecting_idle() {
        mockSubchannel2n2, mockSubchannel3n2);
    inOrder.verify(mockHelper, never()).refreshNameResolution();
    inOrder.verify(mockHelper).createSubchannel(createArgsCaptor.capture());
      assertThat(index.getCurrentAddress()).isSameInstanceAs(addr4_6);
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    SubchannelPicker picker = pickerCaptor.getValue();
  @Test

    loadBalancer.acceptResolvedAddresses(
    stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(Status.UNAVAILABLE));
    InOrder inOrder = inOrder(mockHelper, mockSubchannel1, mockSubchannel2,
    @Override
    assertEquals(TRANSIENT_FAILURE, loadBalancer.getConcludedConnectivityState());

import java.util.concurrent.ScheduledExecutorService;
    inOrder.verify(mockSubchannel1).start(stateListenerCaptor.capture());
    inOrder.verify(mockSubchannel2).start(stateListenerCaptor.capture());
    stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(CONNECTION_ERROR));
  public void tearDown() {
        mockSubchannel2, mockSubchannel2n2,
    inOrder.verify(mockSubchannel1).start(stateListenerCaptor.capture());
    inOrder.verify(mockHelper, never()).createSubchannel(any());
    PickResult pick2 = pickerCaptor.getValue().pickSubchannel(mockArgs);
    index.increment();
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    } else {
    // Put the LB into TF
    // Verify that picker still returns correct subchannel
    inOrder.verify(mockHelper, never()).refreshNameResolution();
        ResolvedAddresses.newBuilder().setAddresses(oldServers).setAttributes(affinity).build());
    InOrder inOrder = inOrder(mockHelper);

    if (!enableHappyEyeballs) {
package io.grpc.internal;
      stateListener2 = stateListenerCaptor.getValue();
      forwardTimeByConnectionDelay();
  @Test
    assertNull(pickerCaptor.getValue().pickSubchannel(mockArgs).getSubchannel());
    PickFirstLeafLoadBalancer.Index index = new PickFirstLeafLoadBalancer.Index(Arrays.asList(
    // Creating first set of endpoints/addresses
    verify(mockHelper, times(expectedScs)).createSubchannel(createArgsCaptor.capture());
    EquivalentAddressGroup eag3 = new EquivalentAddressGroup(
    inOrder.verify(mockSubchannel1).shutdown();
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    inOrder.verify(mockHelper).createSubchannel(any());
    stateListener1.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
    stateListener2.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
    Status error = Status.UNAUTHENTICATED.withDescription("simulated failure");
    // third subchannel connection attempt fails
    // No new connections are requested, subchannels responsible for completing their own backoff
    // Creating second set of disjoint endpoints/addresses
    verifyNoMoreInteractions(mockHelper);
    loadBalancer.acceptResolvedAddresses(
    assertThat(index.seekTo(addr3)).isTrue();


  private ArgumentCaptor<ConnectivityState> connectivityStateCaptor;
  @Test
    Attributes attrs3 = Attributes.newBuilder().build();
  }
    // Failing second connection attempt
    assertEquals(PickResult.withNoResult(), pickResult);
    inOrder.verify(mockSubchannel2).requestConnection();
  public void happy_eyeballs_connection_results_happen_after_get_to_end() {
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity)
    stateListener2.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    SubchannelPicker picker = pickerCaptor.getValue();
      verify(mockSubchannel2).shutdown();
    // Mimic backoff for second address
    // Accept Addresses and verify proper connection flow
      inOrder.verify(mockSubchannel4).start(stateListenerCaptor.capture());
    InOrder inOrder = inOrder(mockHelper, mockSubchannel1, mockSubchannel2,
    // Verify that pickSubchannel() returns correct subchannel
    verify(mockSubchannel1, times(1)).start(stateListenerCaptor.capture());
import io.grpc.ManagedChannel;
    List<EquivalentAddressGroup> newServers = Lists.newArrayList(servers.get(2), servers.get(1));

    InOrder inOrder = inOrder(mockHelper, mockSubchannel1, mockSubchannel2,
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
    inOrder.verify(mockSubchannel1n2).start(stateListenerCaptor.capture());
    PickFirstLeafLoadBalancer.weightedShuffling = !PickFirstLeafLoadBalancer.weightedShuffling;

    // Verify that picker returns correct subchannel

      assertThat(argsList.get(2).getAddresses().get(0)).isEqualTo(servers.get(2));
        return false;

    // Creating second set of endpoints/addresses
    loadBalancer.acceptResolvedAddresses(
      stateListener4 = stateListenerCaptor.getValue();
  private static final Attributes.Key<String> FOO = Attributes.Key.create("foo");

    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    verify(mockHelper, atLeast(0)).getScheduledExecutorService();
import org.junit.Test;
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));
    verify(mockSubchannel2, never()).start(any());
    assertThat(argsList.get(0).getAddresses().get(0)).isEqualTo(servers.get(1));
import static org.mockito.Mockito.verify;
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    inOrder.verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
        ResolvedAddresses.newBuilder().setAddresses(oldServers).setAttributes(affinity).build());
      assertEquals(i, loadBalancer.getIndexLocation());
    inOrder.verify(mockSubchannel1).start(stateListenerCaptor.capture());
    List<EquivalentAddressGroup> newServers = Lists.newArrayList(servers.get(2), servers.get(3));
    inOrder.verify(mockSubchannel2Attempt).requestConnection();
    inOrder.verify(mockSubchannel2, never()).requestConnection();
        ResolvedAddresses.newBuilder().setAddresses(oldServers).setAttributes(affinity).build());
    loadBalancer.acceptResolvedAddresses(

  @Test
    inOrder.verify(mockSubchannel2).start(stateListenerCaptor.capture());
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    // Picking a subchannel returns subchannel 3
      System.clearProperty(PickFirstLoadBalancerProvider.GRPC_PF_USE_HAPPY_EYEBALLS);
    assertThat(index.isAtBeginning()).isTrue();
    verify(mockSubchannel1).start(stateListenerCaptor.capture());
        ResolvedAddresses.newBuilder().setAddresses(oldServers).setAttributes(affinity).build());
      inOrder.verify(subchannels[i]).start(stateListenerCaptor.capture());
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());
    assertThat(index.getCurrentAddress()).isSameInstanceAs(addr4_4);
  }
import io.grpc.Status;
        new FakeSubchannel(Arrays.asList(servers.get(1)), Attributes.EMPTY)));


    // before the other addresses have a chance to complete their connection attempts

    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());
    stateListener2.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));

    }

import static org.mockito.Mockito.when;
    verifyNoMoreInteractions(mockHelper);
      inOrder.verify(mockSubchannel2).start(stateListenerCaptor.capture());
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    assertThat(argsList.get(0).getAddresses().size()).isEqualTo(1);


    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());

    verify(mockSubchannel2).shutdown();
    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());

    // Second connection attempt is unsuccessful
    loadBalancer.acceptResolvedAddresses(


    inOrder.verify(mockHelper, never()).updateBalancingState(any(), any());
    loadBalancer.acceptResolvedAddresses(
    mockSubchannel2n2 = mock(FakeSubchannel.class, delegatesTo(
        mockSubchannel3, mockSubchannel4);
    SubchannelStateListener stateListener2 = stateListenerCaptor.getValue();

    stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(CONNECTION_ERROR));
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());
    inOrder.verify(mockHelper).refreshNameResolution();

  }
    PickResult pickResult = requestingPicker.pickSubchannel(mockArgs);
    verifyNoMoreInteractions(mockArgs);
    inOrder.verify(mockHelper).refreshNameResolution();
      inOrder.verify(mockSubchannel2).start(stateListenerCaptor.capture());
    loadBalancer.acceptResolvedAddresses(ResolvedAddresses.newBuilder().setAddresses(oneServer)
    // Creating first set of endpoints/addresses
    loadBalancer.acceptResolvedAddresses(ResolvedAddresses.newBuilder().setAddresses(oneServer)
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
    assertThat(index.increment()).isTrue();
    loadBalancer.acceptResolvedAddresses(
  private PickSubchannelArgs mockArgs;
        ResolvedAddresses.newBuilder().setAddresses(newServers).setAttributes(affinity).build());
    // subchannel 3 still attempts a connection even though we stay in transient failure
        Lists.newArrayList(servers.get(0), servers.get(1));
    SocketAddress addr5 = new FakeSocketAddress("addr5");
      verify(mockSubchannel2, times(0)).start(any());
      forwardTimeByConnectionDelay();
    assertThat(index.getCurrentAddress()).isSameInstanceAs(addr3);
  public void serialized_retries_two_passes() {
  public void updateAddresses_disjoint_connecting() {
        ResolvedAddresses.newBuilder().setAddresses(newServers).setAttributes(affinity).build());
    inOrder.verify(mockHelper, never()).createSubchannel(createArgsCaptor.capture());
    }

    SubchannelPicker picker = pickerCaptor.getValue();
    healthListener.onSubchannelState(ConnectivityStateInfo.forNonError(READY));

    assertEquals(READY, loadBalancer.getConcludedConnectivityState());
    System.setProperty(GRPC_SERIALIZE_RETRIES, Boolean.toString(serializeRetries));
    // Failing connection attempt to first address
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
    assertNull(pickerCaptor.getValue().pickSubchannel(mockArgs).getSubchannel());

      inOrder.verify(mockHelper).createSubchannel(any());
        .setAttributes(Attributes.EMPTY).build());
    SubchannelStateListener stateListener2 = stateListenerCaptor.getValue();
    // Starting first connection attempt
    inOrder.verify(mockHelper, never()).refreshNameResolution();

    stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));

    for (int i = 0; i < subchannels.length; i++) {
    // But the picker calls requestConnection() only once
    // This time, after 1 ms, no connection attempt occurs
    verify(mockSubchannel1).start(stateListenerCaptor.capture());
    SubchannelStateListener stateListener3 = stateListenerCaptor.getValue();
    } else {
  public void pickAfterResolved_shuffleExplicitUniform() {
    loadBalancer.acceptResolvedAddresses(
    listeners[0].onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    originalSerializeRetriesValue = System.getProperty(GRPC_SERIALIZE_RETRIES);
    InOrder inOrder = inOrder(mockHelper);
        stateListeners[i].onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
  private final List<EquivalentAddressGroup> servers = Lists.newArrayList();
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    // Initialize with one server loadbalancer and both health and state listeners
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();

    assertThat(index.getCurrentAddress()).isSameInstanceAs(addr4);
  @Test
        ResolvedAddresses.newBuilder().setAddresses(addrs).setAttributes(affinity).build());
    stateListener2.onSubchannelState(ConnectivityStateInfo.forTransientFailure(CONNECTION_ERROR));
    loadBalancer.acceptResolvedAddresses(


        ResolvedAddresses.newBuilder().setAddresses(newServers).setAttributes(affinity).build());
    PickFirstLeafLoadBalancer.weightedShuffling = !PickFirstLeafLoadBalancer.weightedShuffling;
import io.grpc.ConnectivityStateInfo;
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));

    }
    verifyNoMoreInteractions(mockHelper);

    assertEquals(READY, loadBalancer.getConcludedConnectivityState());
    inOrder.verify(mockSubchannel2).start(stateListenerCaptor.capture());
    SubchannelStateListener stateListener2 = null;
    // Second address connection attempt is unsuccessful, so since at end, but don't have all
    inOrder.verify(mockSubchannel2).requestConnection();
    List<EquivalentAddressGroup> oldServers =
    loadBalancer.acceptResolvedAddresses(
    inOrder.verify(mockSubchannel1).requestConnection();

    // verify that picker returns correct subchannel
    stateListener3.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    index.increment();
    stateListener2.onSubchannelState(ConnectivityStateInfo.forTransientFailure(CONNECTION_ERROR));
    verify(mockSubchannel2).start(stateListenerCaptor.capture());
    assertThat(index.isValid()).isTrue();

    listeners[2].onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
      assertThat(argsList.get(1).getAddresses().get(0)).isEqualTo(servers.get(0));

    PickResult pick3 = pickerCaptor.getValue().pickSubchannel(mockArgs);
            .setLoadBalancingPolicyConfig(new PickFirstLeafLoadBalancerConfig(false)).build());
  @Test
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
  }
        {false, true},

    assertEquals(PickResult.withNoResult(), picker.pickSubchannel(mockArgs));
    assertEquals(READY, loadBalancer.getConcludedConnectivityState());

        new FakeSocketAddress("server1"), Attributes.newBuilder().set(ATTR_WEIGHT, 12L).build());
      verify(mockSubchannel3).shutdown();
    backoffMillis = TimeUnit.SECONDS.toMillis(1);

      inOrder.verify(mockSubchannel4).start(stateListenerCaptor.capture());
    inOrder.verify(mockSubchannel2, never()).requestConnection();

    int expectedSubchannelsCreated = enableHappyEyeballs ? servers.size() : 1;

        Lists.newArrayList(servers.get(0), servers.get(1), servers.get(2));
        mockSubchannel3, mockSubchannel4);
    int expectedScs = enableHappyEyeballs ? servers.size() : 1;


    assertThat(index.getCurrentAddress()).isSameInstanceAs(addr5);
    stateListener2.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));

      inOrder.verify(mockSubchannel4).requestConnection();
    assertThat(index.isAtBeginning()).isFalse();
  public boolean enableHappyEyeballs;
                new PickFirstLeafLoadBalancerConfig(true, random.nextLong()))
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(READY));

    }
    SubchannelPicker picker = pickerCaptor.getValue();
  public void pickAfterResolved_shuffleExplicitUniform_oppositeWeightedShuffling() {
    assertEquals(mockSubchannel1, pickerCaptor.getValue().pickSubchannel(mockArgs).getSubchannel());
    assertEquals(PickResult.withSubchannel(mockSubchannel1), picker.pickSubchannel(mockArgs));

    verify(mockHelper, atLeast(0)).getSynchronizationContext();
 * Unless required by applicable law or agreed to in writing, software

    inOrder.verify(mockSubchannel2).start(stateListenerCaptor.capture());
    assertEquals(TRANSIENT_FAILURE, loadBalancer.getConcludedConnectivityState());
        return subchannel;



    //ignore health update on non-ready subchannel
  }
      System.clearProperty(GRPC_SERIALIZE_RETRIES);
    picker = pickerCaptor.getValue();
    }
    } else {
import static io.grpc.InternalEquivalentAddressGroup.ATTR_WEIGHT;
    index.increment();

    loadBalancer.acceptResolvedAddresses(
    SubchannelStateListener stateListener1 = stateListenerCaptor.getValue();
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    assertEquals(pickerCaptor.getValue().pickSubchannel(mockArgs),

    List<EquivalentAddressGroup> oldServers =
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());
    // Mimic backoff for second address
      // ignore
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));
        new EquivalentAddressGroup(Arrays.asList(addr1, addr2), attr1),
    index.reset();
    @Override
    stateListener3.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
    // verify that picker returns correct subchannel
  private FakeSubchannel mockSubchannel2n2;

    assertThat(index.isAtBeginning()).isTrue();
    private List<EquivalentAddressGroup> eags;

    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
    inOrder.verify(mockSubchannel1n2).shutdown();
    EquivalentAddressGroup eag3 = new EquivalentAddressGroup(
    inOrder.verify(mockHelper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
import static io.grpc.ConnectivityState.READY;
import static io.grpc.ConnectivityState.CONNECTING;
 *     http://www.apache.org/licenses/LICENSE-2.0
      verify(mockSubchannel4).shutdown();
    inOrder.verify(mockSubchannel1).start(stateListenerCaptor.capture());

    Status error = Status.UNAVAILABLE.withDescription("boom!");
    assertEquals(READY, loadBalancer.getConcludedConnectivityState());
  private ArgumentCaptor<CreateSubchannelArgs> createArgsCaptor;
        ResolvedAddresses.newBuilder().setAddresses(oldServers).setAttributes(affinity).build());
      stateListener2.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
  @Parameterized.Parameter(value = 0)
    SubchannelStateListener stateListener2 = null;
      assertThat(argsList.get(2).getAddresses().size()).isEqualTo(1);
    // Calling pickSubchannel() requests a connection.
    InOrder inOrder = inOrder(mockHelper, mockSubchannel1, mockSubchannel2,
  @Test
    // Succeed connection attempt to fourth address
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(IDLE));
    InOrder inOrder = inOrder(mockHelper, mockSubchannel1,
    inOrder.verify(mockSubchannel1).start(stateListenerCaptor.capture());
    // verify that picker returns no subchannel
    assertEquals(TRANSIENT_FAILURE, loadBalancer.getConcludedConnectivityState());


    // Try pushing after end with just picks
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity).build());
import java.util.ArrayDeque;
        new FakeSubchannel(Arrays.asList(servers.get(2)), Attributes.EMPTY)));
import static io.grpc.LoadBalancer.HAS_HEALTH_PRODUCER_LISTENER_KEY;
    inOrder.verify(mockSubchannel2).start(stateListenerCaptor.capture());
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
    Attributes attr2 = Attributes.newBuilder().set(key, "2").build();
    // Now that we have refreshed, the count should have been reset
    verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());

    inOrder.verify(mockHelper).createSubchannel(createArgsCaptor.capture());
          ConnectivityStateInfo.forNonError(READY));
    final String name;
  @Test
    }
    SocketAddress socketAddr2 = new FakeSocketAddress("server2");
    // subchannel1 | CONNECTING| CONNECTING
import org.mockito.junit.MockitoJUnit;


    // Verify that picker returns correct subchannel

    SubchannelPicker picker = pickerCaptor.getValue();


    // We create new channels and remove old ones, keeping intersecting ones
    verify(mockHelper, atLeast(0)).getScheduledExecutorService();
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(IDLE));

    // Move to last entry
    assertEquals(READY, loadBalancer.getConcludedConnectivityState());
  public void backoff_faster_than_serial_connection() {
    stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(CONNECTION_ERROR));
      if (!(o instanceof FakeSocketAddress)) {
    inOrder.verify(mockSubchannel1).requestConnection();
    verify(mockHelper, times(1)).createSubchannel(createArgsCaptor.capture());
    }

      inOrder.verify(mockSubchannel4).start(stateListenerCaptor.capture());
    List<EquivalentAddressGroup> oldServers =
    inOrder.verify(mockHelper, never()).updateBalancingState(any(), any());


    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
      System.setProperty(GRPC_SERIALIZE_RETRIES, originalSerializeRetriesValue);
    if (enableHappyEyeballs) {
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    // Failing first connection attempt
  }
    PickFirstLeafLoadBalancer.Index index = new PickFirstLeafLoadBalancer.Index(Arrays.asList(
      this.listener = checkNotNull(listener, "listener");
    assertEquals(READY, loadBalancer.getConcludedConnectivityState());
        Lists.newArrayList(new EquivalentAddressGroup(socketAddr1));
        pickerCaptor.getValue().pickSubchannel(mockArgs));

    // Creating first set of endpoints/addresses
    }
  }
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());
  @Test
  public void pickAfterResolved_shuffleImplicitUniform_oppositeWeightedShuffling() {
    loadBalancer.acceptResolvedAddresses(
    loadBalancer.acceptResolvedAddresses(
    inOrder.verify(mockSubchannel2).requestConnection();

    // Because we use a fixed seed, the addresses should always be shuffled in this order.
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
    FakeSubchannel mockSubchannel2Attempt =
        ResolvedAddresses.newBuilder().setAddresses(newServers).setAttributes(affinity).build());
    inOrder.verify(mockSubchannel1).start(stateListenerCaptor.capture());
    assertEquals(READY, loadBalancer.getConcludedConnectivityState());
    inOrder.verify(mockHelper).createSubchannel(createArgsCaptor.capture());
  private String originalSerializeRetriesValue;
    // accept resolved addresses
    // Verify starting connection attempt to fourth address
    stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
    inOrder.verify(mockSubchannel1).start(stateListenerCaptor.capture());
    inOrder.verify(mockSubchannel2).requestConnection();
    if (enableHappyEyeballs) {
  public void nameResolutionAfterSufficientTFs_singleEag() {


import org.junit.runner.RunWith;

    // second subchannel connection attempt succeeds
    inOrder.verify(mockSubchannel1).start(stateListenerCaptor.capture());
    // keep intersecting ones kept and start over so nothing should try to connect

    if (enableHappyEyeballs) {

    stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(CONNECTION_ERROR));
    // first subchannel connection attempt fails
    inOrder.verify(mockSubchannel4).requestConnection();
    stateListener3.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    inOrder.verify(mockSubchannel1n2).requestConnection();
        pickerCaptor.getValue().pickSubchannel(mockArgs).getSubchannel());
    }
    @Override

    stateListener2.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    // subchannel1 | READY     | CONNECTING
    verify(mockHelper, atLeast(0)).getSynchronizationContext();
    assertThat(counts[2]).isWithin(7).of(6); // 100*1/16
    inOrder.verify(mockHelper, never()).updateBalancingState(any(), any(SubchannelPicker.class));
    healthListener.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    }
    inOrder.verify(mockHelper).getSynchronizationContext();
 * You may obtain a copy of the License at
    InOrder inOrder = inOrder(mockHelper, mockSubchannel1, mockSubchannel2, mockSubchannel3);
    }
        mockSubchannel3, mockSubchannel4);

    assertThat(index.isValid()).isTrue();
    SubchannelStateListener stateListener4 = stateListenerCaptor.getValue();
    assertThat(index.isValid()).isTrue();
    assertEquals(error, pickerCaptor.getValue().pickSubchannel(mockArgs).getStatus());
    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());
    SubchannelPicker picker = pickerCaptor.getValue();
    }

    // First connection attempt is successful
        ResolvedAddresses.newBuilder().setAddresses(addrs).setAttributes(affinity).build());
    inOrder.verify(mockSubchannel1).shutdown();
    verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    assertEquals(PickResult.withSubchannel(mockSubchannel1), picker.pickSubchannel(mockArgs));
  public void multiple_backoffs() {
    // Starting first connection attempt
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());

        ResolvedAddresses.newBuilder().setAddresses(Arrays.asList(eag)).build());
    assertEquals(TRANSIENT_FAILURE, loadBalancer.getConcludedConnectivityState());
      inOrder.verify(mockSubchannel4).start(stateListenerCaptor.capture());
  }
    // subchannel  |  state    |   health
    inOrder.verify(mockHelper, never()).updateBalancingState(any(), any());
import static org.junit.Assert.assertThrows;
    }
  }
    assertThat(counts[0]).isWithin(7).of(33);
    inOrder.verify(mockHelper).updateBalancingState(eq(IDLE), pickerCaptor.capture());
  @Mock // This LoadBalancer doesn't use any of the arg fields, as verified in tearDown().
    List<EquivalentAddressGroup> addrs =
        ResolvedAddresses.newBuilder().setAddresses(newServers).setAttributes(affinity).build());
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());
    @Override
    int[] counts = countAddressSelections(100, Arrays.asList(eag1, eag2, eag3));
    SubchannelStateListener stateListener2 = stateListenerCaptor.getValue();

  }
    mockSubchannel1 = mock(FakeSubchannel.class, delegatesTo(
    // Starting connection attempt to address 2
    InetSocketAddress addr4_4 = new InetSocketAddress("10.1.1.4", 1234);
    stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
    inOrder.verify(mockHelper).refreshNameResolution();
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
    assertEquals(picker.pickSubchannel(mockArgs), picker.pickSubchannel(mockArgs));

    private final List<Subchannel> subchannels;

@RunWith(Parameterized.class)

    assertEquals(TRANSIENT_FAILURE, loadBalancer.getConcludedConnectivityState());
        enableHappyEyeballs ? mockSubchannel2n2 : mockSubchannel2;
  }
    stateListener2.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
    assertEquals(error, pickerCaptor.getValue().pickSubchannel(mockArgs).getStatus());
import static com.google.common.base.Preconditions.checkNotNull;
    // Accept same resolved addresses to update
    loadBalancer.acceptResolvedAddresses(

    assertEquals(TRANSIENT_FAILURE, loadBalancer.getConcludedConnectivityState());
        Lists.newArrayList(servers.get(0), servers.get(1));
    // Verify that picker still returns correct subchannel
    inOrder.verify(mockHelper).refreshNameResolution();
    // Accept new resolved addresses to update
  public void happy_eyeballs_pick_pushes_index_over_end() {

    List<CreateSubchannelArgs> argsList = createArgsCaptor.getAllValues();
    loadBalancer.acceptResolvedAddresses(
    stateListener2.onSubchannelState(ConnectivityStateInfo.forNonError(READY));

    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());

    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    for (int i = 0; i < subchannels.length; i++) {
    List<EquivalentAddressGroup> addrs =
    assertThat(index.isAtBeginning()).isFalse();
  private FakeSubchannel mockSubchannel4;
    loadBalancer.acceptResolvedAddresses(
    assertEquals(PickResult.withSubchannel(mockSubchannel2), picker.pickSubchannel(mockArgs));
    }
    stateListeners[0].onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));
    }
    InOrder inOrder = inOrder(mockHelper);
    verify(mockHelper).createSubchannel(createArgsCaptor.capture());
    verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());
    inOrder.verify(mockHelper).createSubchannel(createArgsCaptor.capture());
    }
import java.net.SocketAddress;

    inOrder.verify(mockHelper).updateBalancingState(eq(CONNECTING), any(SubchannelPicker.class));
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());

        mockSubchannel3, mockSubchannel4);
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
      inOrder.verify(mockSubchannel4).shutdown();
    loadBalancer.acceptResolvedAddresses(
    verify(mockHelper).updateBalancingState(connectivityStateCaptor.capture(),
  }
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity).build());
    assertEquals(READY, loadBalancer.getConcludedConnectivityState());
    SubchannelStateListener stateListener4 = null;
    stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));

    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());


    assertEquals(PickResult.withSubchannel(mockSubchannel3), picker.pickSubchannel(mockArgs));
    if (enableHappyEyeballs) {
    stateListener3.onSubchannelState(ConnectivityStateInfo.forTransientFailure(CONNECTION_ERROR));
    assertEquals(TRANSIENT_FAILURE, loadBalancer.getConcludedConnectivityState());
      return subchannel;
    // Accept same resolved addresses to update
  private boolean originalWeightedShuffling;
    assertThat(index.getCurrentAddress()).isSameInstanceAs(addr2);
      inOrder.verify(mockSubchannel2).start(stateListenerCaptor.capture());

    loadBalancer.acceptResolvedAddresses(
    // If first address is successful, nothing happens. Verify by checking mock helper
    pickResult = pickerCaptor.getValue().pickSubchannel(mockArgs);
    stateListener2.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));

    // accept resolved addresses which starts connection attempt to first address

    assertNull(pickResult.getSubchannel());
    inOrder.verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    inOrder.verify(mockSubchannel1).shutdown();
      stateListeners[1] = stateListenerCaptor.getValue();
    // Failing first connection attempt
    if (!enableHappyEyeballs) {
    inOrder.verify(mockHelper, never()).createSubchannel(any());
    loadBalancer.acceptResolvedAddresses(


    assertThat(index.isValid()).isFalse();
    forwardTimeByBackoffDelay(); // should trigger retry
        new EquivalentAddressGroup(Arrays.asList(addr1)),
  public void pickAfterResolved_shuffleWeighted_noWeightedShuffling() {
  }
    inOrder.verify(mockSubchannel2).requestConnection();

  @Test
      inOrder.verify(mockSubchannel3).start(stateListenerCaptor.capture());


    Status error = Status.UNAUTHENTICATED.withDescription("simulated failure");
    // subchannel2 | IDLE      | IDLE
        inOrder(mockHelper, mockSubchannel1, mockSubchannel2, mockSubchannel3, mockSubchannel4);
    SubchannelPicker picker = pickerCaptor.getValue();
    stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
    @Override
    inOrder.verify(mockHelper).updateBalancingState(eq(CONNECTING), any(SubchannelPicker.class));

      newServers.add(servers.get(i));
    verify(mockSubchannel1, never()).requestConnection();
    verify(mockHelper, atLeast(0)).getSynchronizationContext();
    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());
      inOrder.verify(subchannels[i]).requestConnection();

  @Rule
    assertEquals(picker.pickSubchannel(mockArgs), picker.pickSubchannel(mockArgs));
    stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(CONNECTION_ERROR));
      stateListener2.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    healthListener.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));
    // Until we hit the connection delay interval threshold, nothing should happen
    public boolean equals(Object o) {


    // Mimic backoff for first address
      inOrder.verify(mockSubchannel2).start(stateListenerCaptor.capture());
    verify(mockSubchannel1).start(stateListenerCaptor.capture());
  @Test
    verify(mockSubchannel3).start(stateListenerCaptor.capture());

    assertThat(index.isValid()).isTrue();

    inOrder.verify(mockSubchannel2).start(stateListenerCaptor.capture());
    stateListener2.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    assertNull(pickerCaptor.getValue().pickSubchannel(mockArgs).getSubchannel());
        new FakeSocketAddress("server1"), Attributes.newBuilder().set(ATTR_WEIGHT, 111L).build());

  @Test
      stateListener3 = stateListenerCaptor.getValue();

  @Parameterized.Parameter(value = 1)
    List<EquivalentAddressGroup> oldServers =
import io.grpc.LoadBalancer.PickResult;
    inOrder.verify(mockSubchannel1).requestConnection();
    inOrder.verify(mockSubchannel3).start(stateListenerCaptor.capture());
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity).build());
    // Successful connection attempt shuts down other subchannels
    SocketAddress addr2 = new FakeSocketAddress("addr2");
    assertEquals(READY, loadBalancer.getConcludedConnectivityState());
    InetSocketAddress addr1_4 = new InetSocketAddress("10.1.1.1", 1234);





    assertThat(index.getCurrentAddress()).isSameInstanceAs(addr5);
        mockSubchannel1, mockSubchannel2, mockSubchannel3, mockSubchannel4};
  @Test

    }


    inOrder.verify(mockHelper).refreshNameResolution();
      });
    stateListener2.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));
    assertEquals(pickerCaptor.getValue().pickSubchannel(mockArgs),
    SubchannelStateListener stateListener1 = stateListenerCaptor.getValue();
    forwardTimeByConnectionDelay(2);
        new EquivalentAddressGroup(Arrays.asList(addr2_4), attrs2),
        ResolvedAddresses.newBuilder().setAddresses(oldServers).setAttributes(affinity).build());
    SubchannelStateListener stateListener2 = null;

        ResolvedAddresses.newBuilder().setAddresses(newServers).setAttributes(affinity).build());
      forwardTimeByConnectionDelay();
    if (originalHappyEyeballsEnabledValue == null) {
    assertEquals(PickResult.withNoResult(), pickerCaptor.getValue().pickSubchannel(mockArgs));
    // subchannel2 | TF      | IDLE
    FakeSocketAddress(String name) {
    SubchannelPicker picker = pickerCaptor.getValue();
    stateListeners[0].onSubchannelState(ConnectivityStateInfo.forNonError(IDLE));
  public void updateAddresses_intersecting_connecting() {

    forwardTimeByConnectionDelay(servers.size() - 1);
    assertEquals(TRANSIENT_FAILURE, loadBalancer.getConcludedConnectivityState());
  @Test
  @Test
    assertThat(index.getCurrentAddress()).isSameInstanceAs(addr1_4);
    inOrder.verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    loadBalancer.acceptResolvedAddresses(
    }

    stateListener2.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    // subchannel2 | TF      | IDLE
    // Failing first connection attempt
import org.mockito.InOrder;
    verify(mockSubchannel1).start(stateListenerCaptor.capture());
    stateListener2.onSubchannelState(ConnectivityStateInfo.forTransientFailure(CONNECTION_ERROR));
    inOrder.verify(mockSubchannel1).start(stateListenerCaptor.capture());
        mockSubchannel3, mockSubchannel4);
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());

    // But the picker calls requestConnection() only once
    // accept resolved addresses

        .getOption(HEALTH_CONSUMER_LISTENER_ARG_KEY);
    stateListener2.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
  }
    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());
    InOrder inOrder = inOrder(mockHelper, mockSubchannel1, mockSubchannel2, mockSubchannel3);
    SubchannelStateListener stateListener2 = stateListenerCaptor.getValue();

    // Calling pickSubchannel() twice gave the same result
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
  }
    assertNull(pickerCaptor.getValue().pickSubchannel(mockArgs).getSubchannel());

    loadBalancer.acceptResolvedAddresses(
    inOrder.verify(mockHelper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
    inOrder.verify(mockSubchannel1).requestConnection();
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(IDLE));
    verify(mockSubchannel1).start(stateListenerCaptor.capture());
    inOrder.verify(mockSubchannel3).requestConnection();
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    SubchannelPicker picker = pickerCaptor.getValue();
    inOrder.verify(mockHelper, never()).updateBalancingState(any(), any());
    assertThat(pickResult.getSubchannel()).isNull();
  }
 */
        subchannels.remove(i);
    assertEquals(READY, loadBalancer.getConcludedConnectivityState());
    InOrder inOrder = inOrder(mockHelper, mockSubchannel1);
    // Creating second set of intersecting endpoints/addresses

        new FakeSocketAddress("server2"), Attributes.newBuilder().set(ATTR_WEIGHT, 111L).build());
    assertEquals(PickResult.withSubchannel(mockSubchannel1), picker.pickSubchannel(mockArgs));
        @Override
    verify(mockSubchannel2, times(1)).requestConnection();
    inOrder.verify(mockSubchannel1).requestConnection();
        ResolvedAddresses.newBuilder().setAddresses(newServers).setAttributes(affinity).build());
    // backoff for first address
    inOrder.verify(mockSubchannel3).start(stateListenerCaptor.capture());
      // noop
    loadBalancer.requestConnection();
    // Set up
    EquivalentAddressGroup eag = new EquivalentAddressGroup(Arrays.asList(
        ResolvedAddresses.newBuilder().setAddresses(newServers).setAttributes(affinity).build());




  }
  public void nameResolutionErrorWithStateChanges() {
    inOrder.verify(mockHelper,never()).updateBalancingState(any(), any());
    stateListener3.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
    // Failing first connection attempt
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
      stateListeners[3].onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
      assertThat(index.getCurrentAddress()).isSameInstanceAs(addr4_6);
    if (enableHappyEyeballs) {
    inOrder.verify(mockSubchannel1).start(stateListenerCaptor.capture());
  @Test
    assertEquals(pick3, pick4);
  }
    verify(mockSubchannel1, never()).requestConnection();
    assertEquals(PickResult.withNoResult(), picker.pickSubchannel(mockArgs));
    inOrder.verify(mockHelper).updateBalancingState(eq(IDLE), pickerCaptor.capture());

    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    index.increment();
      counts[eags.indexOf(subchannel.getAddresses())]++;
    inOrder.verify(mockHelper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
  }

    SocketAddress addr1 = new FakeSocketAddress("addr1");
      assertThat(index.getCurrentAddress()).isSameInstanceAs(addr3_4);
    stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(CONNECTION_ERROR));

    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());


        Attributes.newBuilder().set(HAS_HEALTH_PRODUCER_LISTENER_KEY, true).build());

    // Verify that no new subchannels were created or started
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));
    verify(mockSubchannel1).start(stateListenerCaptor.capture());

    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
import static org.mockito.Mockito.never;
    inOrder.verify(mockSubchannel3).start(stateListenerCaptor.capture());
    // subchannel reports connecting when pick subchannel is called
    verify(mockSubchannel3, never()).start(stateListenerCaptor.capture());
    pickResult = requestingPicker.pickSubchannel(mockArgs);
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
  private FakeSubchannel mockSubchannel1n2;
      listeners[i] = stateListenerCaptor.getValue();
    inOrder.verify(mockHelper,never()).createSubchannel(any());
  public void pickAfterResolved_shuffleImplicitUniform() {
    loadBalancer.acceptResolvedAddresses(
    pickAfterResolved_shuffle();
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    assertThat(index.isValid()).isFalse();

    Status error = Status.UNAVAILABLE.withDescription("boom!");
    stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
        mockSubchannel3, mockSubchannel4, mockSubchannel1n2); // captor: captures



    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());
    mockSubchannel5 = mock(FakeSubchannel.class, delegatesTo(
        ResolvedAddresses.newBuilder().setAddresses(newServers).setAttributes(affinity).build());
    verify(mockHelper).createSubchannel(createArgsCaptor.capture());
    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());
    SubchannelStateListener stateListener3 = stateListenerCaptor.getValue();
    assertEquals(error, pickResult.getStatus());


    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    inOrder.verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
  @Test
    inOrder.verify(mockHelper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
import static io.grpc.ConnectivityState.TRANSIENT_FAILURE;
    }
    public void start(SubchannelStateListener listener) {
    // Accept new resolved addresses to update
      forwardTimeByConnectionDelay();
    inOrder.verify(mockHelper).createSubchannel(any());
      forwardTimeByConnectionDelay(2);
    assertEquals(Status.OK, pickerCaptor.getValue().pickSubchannel(mockArgs).getStatus());

    servers.remove(3);
  public void success_from_transient_failure() {
  }

    assertThat(pickerCaptor.getValue().pickSubchannel(mockArgs)
    // Third subchannel gets TF, LB goes into TRANSIENT_FAILURE and does a refreshNameResolution


import com.google.common.collect.Lists;
    verify(mockSubchannel2).start(stateListenerCaptor.capture());

    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    inOrder.verify(mockSubchannel1).start(stateListenerCaptor.capture());

            .setAttributes(affinity)
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    inOrder.verify(mockHelper, never()).refreshNameResolution();
    loadBalancer.acceptResolvedAddresses(
    // Successful second connection attempt
    loadBalancer.acceptResolvedAddresses(
    } else {
  private final SynchronizationContext syncContext = new SynchronizationContext(

    pickResult = requestingPicker.pickSubchannel(mockArgs);

    assertNull(pickResult.getSubchannel());
    stateListener2.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
  }

import static org.mockito.ArgumentMatchers.eq;
    inOrder.verify(mockHelper, never()).updateBalancingState(any(), any());
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
        new FakeSubchannel(Arrays.asList(servers.get(4)), Attributes.EMPTY)));
    // Initial subchannel gets TF, LB is still in CONNECTING
    listeners[0].onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
    inOrder.verify(mockHelper, never()).updateBalancingState(any(), any());
    // Second subchannel gets TF, no UpdateBalancingState called
    inOrder.verify(mockSubchannel1n2).start(stateListenerCaptor.capture());
        .setAttributes(Attributes.newBuilder().set(IS_PETIOLE_POLICY, true).build()).build());
    stateListener3.onSubchannelState(ConnectivityStateInfo.forTransientFailure(CONNECTION_ERROR));


    loadBalancer.acceptResolvedAddresses(
    // second connection attempt fails
        .updateBalancingState(any(ConnectivityState.class), any(SubchannelPicker.class));
    verify(mockHelper)
    loadBalancer.acceptResolvedAddresses(
    assertEquals(mockSubchannel1, picker.pickSubchannel(mockArgs).getSubchannel());
  }
  }
    // re-request a connection, we should start and create a new subchannel for the first
    assertEquals(TRANSIENT_FAILURE, loadBalancer.getConcludedConnectivityState());
    loadBalancer.acceptResolvedAddresses(
        ResolvedAddresses.newBuilder().setAddresses(oldServers).setAttributes(affinity).build());
    // Second subchannel connection attempt is now successful
        ResolvedAddresses.newBuilder().setAddresses(oldServers).setAttributes(affinity).build());
        ResolvedAddresses.newBuilder().setAddresses(newServers).setAttributes(affinity).build());
    // Second connection attempt is successful
    assertEquals(TRANSIENT_FAILURE, loadBalancer.getConcludedConnectivityState());
    private final Attributes attributes;

    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    stateListener2 = stateListenerCaptor.getValue();
    // Calling pickSubchannel() twice gave the same result
    if (enableHappyEyeballs) {
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));
    // after an address update occurs, verify that the client properly tries all
  @Test
    // Picking a subchannel returns subchannel 1 through multiple calls
    assertEquals(READY, loadBalancer.getConcludedConnectivityState());

    }
    SubchannelStateListener stateListener2 = stateListenerCaptor.getValue();
  @Test
    verify(mockHelper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
    // Third subchannel connection attempt is unsuccessful
    assertThat(index.increment()).isFalse();
        mockSubchannel3, mockSubchannel4);
    inOrder.verify(mockSubchannel1).requestConnection();
    // Second subchannel is successful
    // Verify that picker returns correct subchannel
    public void updateBalancingState(ConnectivityState newState, SubchannelPicker newPicker) {
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
    healthListener2.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    // Accept new resolved addresses to update
 * limitations under the License.
    }
  }
  public void updateAddresses_identical_connecting() {
  }
    stateListenerCaptor.getValue().onSubchannelState(
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());

import java.net.InetSocketAddress;


    SubchannelStateListener stateListener2 = stateListenerCaptor.getValue();
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
      inOrder.verify(mockSubchannel2).start(stateListenerCaptor.capture());
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    SubchannelStateListener stateListener2 = stateListenerCaptor.getValue();

    stateListener2.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    inOrder.verify(mockSubchannel1).requestConnection();
      subchannels.add(subchannel);
      assertThat(argsList.get(2).getAddresses().get(0)).isEqualTo(servers.get(2));
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    // Mimic backoff for second address

    SubchannelPicker picker = pickerCaptor.getValue();
    // Third address connection attempt is unsuccessful, now we enter TF, do name resolution
    forwardTimeByConnectionDelay(2);
    stateListener2.onSubchannelState(ConnectivityStateInfo.forTransientFailure(CONNECTION_ERROR));
    inOrder.verify(mockSubchannel2).start(stateListenerCaptor.capture());
  }
    inOrder.verify(mockHelper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());


  }
    assertEquals(TRANSIENT_FAILURE, loadBalancer.getConcludedConnectivityState());
      stateListener4 = stateListenerCaptor.getValue();
    SubchannelPicker requestingPicker2 = pickerCaptor.getValue();
    InOrder inOrder = inOrder(mockHelper, mockSubchannel1, mockSubchannel2,
    reset(mockHelper);
    stateListener1.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
    // If obsolete subchannel becomes ready, the state should not be affected
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));
    assertEquals(PickResult.withNoResult(), pickerCaptor.getValue().pickSubchannel(mockArgs));

    @Override
  @Test
    }
      }
    InOrder inOrder = inOrder(mockHelper, mockSubchannel1, mockSubchannel1n2);
    SubchannelStateListener healthListener = createArgsCaptor.getValue()
    assertEquals(PickResult.withSubchannel(mockSubchannel2), picker.pickSubchannel(mockArgs));
    stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(CONNECTION_ERROR));
      return null;
    assertThat(index.isAtBeginning()).isFalse();
        servers.get(2));


    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());
    List<EquivalentAddressGroup> newServers = Lists.newArrayList(servers.get(2), servers.get(3));
    // Accept new resolved addresses to update
    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());
    SubchannelPicker picker = pickerCaptor.getValue();
    inOrder.verify(mockSubchannel1, times(1)).requestConnection();
    InOrder inOrder = inOrder(mockHelper, mockSubchannel1, mockSubchannel2,
    assertThat(index.getCurrentEagAttributes()).isSameInstanceAs(attr3);
  public void pickAfterResolvedAndChanged() {

        ResolvedAddresses.newBuilder().setAddresses(oldServers).setAttributes(affinity).build());
    // Mimic backoff for first address
    InetSocketAddress addr3_4 = new InetSocketAddress("10.1.1.3", 1234);
    stateListener2.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    InOrder inOrder = inOrder(mockHelper, mockSubchannel1, mockSubchannel2,
  @Parameterized.Parameters(name = "{0}-{1}")

    InOrder inOrder = inOrder(mockHelper, mockSubchannel1, mockSubchannel2,
        ResolvedAddresses.newBuilder().setAddresses(oldServers).setAttributes(affinity).build());
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
    inOrder.verify(mockSubchannel1).requestConnection();
        ResolvedAddresses.newBuilder().setAddresses(oldServers).setAttributes(affinity).build());
import org.mockito.Mock;
    assumeTrue(serializeRetries); // This test is only for serialized retries
    // Transition from CONNECTING to READY .
    inOrder.verify(mockHelper).refreshNameResolution();
    inOrder.verify(mockHelper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
import io.grpc.LoadBalancer.SubchannelPicker;

    SubchannelPicker picker = pickerCaptor.getValue();

    // verify that picker returns correct subchannel
    forwardTimeByConnectionDelay();

    SubchannelStateListener stateListener2 = null;
      verify(mockSubchannel2).start(any());
    // Fourth subchannel connection attempt is successful

    forwardTimeByConnectionDelay();

    } else {
  @Test
  }
    stateListener3.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
    Status error = Status.UNAVAILABLE.withDescription("boom!");
import static io.grpc.internal.PickFirstLeafLoadBalancer.CONNECTION_DELAY_INTERVAL_MS;
    inOrder.verify(mockHelper).updateBalancingState(eq(CONNECTING), any(SubchannelPicker.class));
    inOrder.verify(mockHelper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
    assertThat(pickResult.getStatus().getDescription()).contains("no usable address");
    picker = pickerCaptor.getValue();
  }
    inOrder.verify(mockHelper, times(0)).updateBalancingState(any(), any());
  @Test
    assertThat(pick1.getSubchannel()).isNull();


        new EquivalentAddressGroup(Arrays.asList(addr1, addr2)),
import org.junit.Before;
    }
    stateListener2.onSubchannelState(ConnectivityStateInfo.forNonError(IDLE));
    // This can be verified by checking the mock helper actions after setting it READY.

    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    verify(mockSubchannel1).start(stateListenerCaptor.capture());
    reset(mockHelper);
          originalHappyEyeballsEnabledValue);
    List<EquivalentAddressGroup> newServers = Lists.newArrayList(servers.get(2), servers.get(3));
  @Test
    inOrder.verify(mockHelper, never()).refreshNameResolution();
    // Trigger connection creation

        mockSubchannel3, mockSubchannel4); // captor: captures
  @Test
    stateListener2.onSubchannelState(ConnectivityStateInfo.forTransientFailure(CONNECTION_ERROR));
    // Second address update
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());
    // calling requestConnection is now a no-op
    assertThat(index.isValid()).isTrue();
    InOrder inOrder = inOrder(mockHelper, mockSubchannel1, mockSubchannel2,
        ResolvedAddresses.newBuilder().setAddresses(newServers).setAttributes(affinity).build());
    verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
  private PickFirstLeafLoadBalancer loadBalancer;
        .getOption(HEALTH_CONSUMER_LISTENER_ARG_KEY);
  private FakeSubchannel mockSubchannel3;
    // Accept same resolved addresses to update
    List<EquivalentAddressGroup> newServers =
    forwardTimeByConnectionDelay(2);
    assertThat(index.getCurrentAddress()).isSameInstanceAs(addr1);

        Lists.newArrayList(servers.get(0), servers.get(1), servers.get(2));
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
    // callback from internal subchannel
    assertEquals(READY, loadBalancer.getConcludedConnectivityState());

      stateListeners[0].onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));

    assertThat(pick3.getSubchannel()).isEqualTo(mockSubchannel2);
    assertEquals(SHUTDOWN, loadBalancer.getConcludedConnectivityState());

    fakeClock.forwardTime(CONNECTION_DELAY_INTERVAL_MS - 1, TimeUnit.MILLISECONDS);
      inOrder.verify(subchannels[i]).requestConnection();
    SubchannelStateListener stateListener3 = stateListenerCaptor.getValue();
        mockSubchannel3, mockSubchannel4);
    public MockHelperImpl(List<? extends Subchannel> subchannels) {

  public void index_updateGroups_resets() {
    }
    loadBalancer.handleNameResolutionError(error);
    InOrder inOrder = inOrder(mockHelper, mockSubchannel1, mockSubchannel2,
    loadBalancer.acceptResolvedAddresses(
    // Failing first connection attempt
    mockHelper = mock(Helper.class, delegatesTo(new MockHelperImpl(Arrays.asList(



    forwardTimeByConnectionDelay(servers.size() - 1);
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());

    inOrder.verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    PickFirstLeafLoadBalancer.weightedShuffling = !PickFirstLeafLoadBalancer.weightedShuffling;
    inOrder.verify(mockHelper).refreshNameResolution();
    assertThat(index.isValid()).isTrue();
  }
    fakeClock.forwardTime(CONNECTION_DELAY_INTERVAL_MS - 1, TimeUnit.MILLISECONDS);
    verify(mockSubchannel1).shutdown();
    // Creating second set of endpoints/addresses
    inOrder.verify(mockHelper).updateBalancingState(

      LoadBalancer lb = new PickFirstLeafLoadBalancer(helper);
      assertThat(argsList.get(3).getAddresses().get(0)).isEqualTo(servers.get(3));
    inOrder.verify(mockSubchannel3).start(stateListenerCaptor.capture());
  }
    index.increment();
    // Calling pickSubchannel() twice gave the same result and doesn't interact with mockHelper
    // Creating first set of endpoints/addresses
  @Test
    // Creating first set of endpoints/addresses
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));
        PickResult.withSubchannel(mockSubchannel2Attempt), picker.pickSubchannel(mockArgs));
  }
    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());
  /** Returns int[index_of_eag] array with number of times each eag was selected. */
    verify(mockSubchannel2, never()).shutdown();
 * distributed under the License is distributed on an "AS IS" BASIS,
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();

    verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());
  public void pickAfterResolved() {
  @Test
      return name.hashCode();
    verifyNoMoreInteractions(mockSubchannel2);
        ResolvedAddresses.newBuilder().setAddresses(addrs).setAttributes(affinity).build());

    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
    List<EquivalentAddressGroup> oldServers =
    verify(mockSubchannel1).shutdown();
    assertThat(counts[2]).isWithin(7).of(33);

    forwardTimeByConnectionDelay(3);



    loadBalancer.acceptResolvedAddresses(

            .build()))
      inOrder.verify(mockSubchannel2).start(stateListenerCaptor.capture());

    inOrder.verify(mockHelper).updateBalancingState(eq(IDLE), pickerCaptor.capture());
    // Creating first set of endpoints/addresses
  }

    // Verify that no new subchannels were created or started
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity).build());

      stateListeners[2] = stateListenerCaptor.getValue();
    }

  class RecordingHelper extends BaseHelper {
    loadBalancer.acceptResolvedAddresses(
    }

    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
  }
import java.util.Collections;
    stateListener3.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
    Status error2 = Status.NOT_FOUND.withDescription("nameResolutionError2");
    assertThat(index.getCurrentAddress()).isSameInstanceAs(addr1);
    inOrder.verify(mockSubchannel3).getAttributes();
    // If obsolete subchannel becomes ready, the state should not be affected


    // and reports transient failure before all addresses have failed connection
    List<EquivalentAddressGroup> oldServers = Lists.newArrayList(servers.get(0), servers.get(1));
    SubchannelStateListener stateListener2 = stateListenerCaptor.getValue();
    // Accept Addresses and verify proper connection flow
      stateListeners[3] = stateListenerCaptor.getValue();
    if (enableHappyEyeballs) {
    // Second connection attempt is successful

    assertEquals(

    loadBalancer.acceptResolvedAddresses(
    assertEquals(READY, loadBalancer.getConcludedConnectivityState());
    SubchannelStateListener stateListener3 = stateListenerCaptor.getValue();
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(IDLE));
import static org.mockito.Mockito.verifyNoMoreInteractions;

    assertEquals(picker.pickSubchannel(mockArgs), picker.pickSubchannel(mockArgs));

    assertFalse(loadBalancer.acceptResolvedAddresses(

      helper.subchannels.remove().listener.onSubchannelState(
    EquivalentAddressGroup eag2 = new EquivalentAddressGroup(
    Subchannel[] subchannels = new Subchannel[] {
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));
    inOrder.verify(mockSubchannel3).requestConnection();

      forwardTimeByConnectionDelay();
        .getSubchannel()).isSameInstanceAs(mockSubchannel1);

    picker = pickerCaptor.getValue();
    stateListener2.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
  @Test
    index.increment();
    SubchannelStateListener stateListener2 = stateListenerCaptor.getValue();
    // First connection attempt is successful
  @Test
            .setAddresses(Collections.emptyList()).setAttributes(affinity).build()).isOk());
    mockSubchannel2 = mock(FakeSubchannel.class, delegatesTo(

    servers.remove(4);
    // If first subchannel is ready before it completes shutdown, we still choose subchannel 2
      // Successful connection shuts down other subchannel
    // Creating second set of endpoints/addresses
    inOrder.verify(mockSubchannel2).requestConnection();

    }
    // Accepting resolved addresses
    when(mockSubchannel1.getAllAddresses()).thenReturn(Lists.newArrayList(servers.get(0)));
    final Queue<FakeSubchannel> subchannels = new ArrayDeque<>();
        .getStatus()).isEqualTo(Status.CANCELLED);
    // Only after we have TFs reported for # of subchannels do we call refreshNameResolution
        new FakeSocketAddress("server3")));
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    Attributes attrs2 = Attributes.newBuilder().build();

    if (enableHappyEyeballs) {

    inOrder.verify(mockSubchannel1).requestConnection();
    assertEquals(TRANSIENT_FAILURE, loadBalancer.getConcludedConnectivityState());
    PickFirstLeafLoadBalancer.Index index = new PickFirstLeafLoadBalancer.Index(Arrays.asList(
    loadBalancer.acceptResolvedAddresses(
    // Connection attempt to second address is now successful

    when(mockSubchannel2.getAllAddresses()).thenReturn(Lists.newArrayList(servers.get(1)));
      inOrder.verify(mockSubchannel3).start(stateListenerCaptor.capture());
    stateListeners[0].onSubchannelState(ConnectivityStateInfo.forNonError(READY));
      this.eags = Collections.unmodifiableList(eags);
    // We start connection attempt to the first address in the list
    assertThat(counts[1]).isWithin(7).of(33);
    verify(mockHelper, atLeast(0)).getScheduledExecutorService();
    picker = pickerCaptor.getValue();
      assertThat(index.getCurrentAddress()).isSameInstanceAs(addr4_4);

      verify(mockSubchannel2).shutdown();
 *

    List<EquivalentAddressGroup> newServers = Lists.newArrayList(servers.get(0), servers.get(1));
    loadBalancer.acceptResolvedAddresses(
    verify(mockHelper, atLeast(0)).getSynchronizationContext();
  public void requestConnection() {
  }
      stateListener4.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    // Happy Eyeballs, once transient failure is reported, no longer schedules connections.
    assertEquals(error, pickerCaptor.getValue().pickSubchannel(mockArgs).getStatus());
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    verify(mockHelper).createSubchannel(createArgsCaptor.capture());
    // Creating first set of endpoints/addresses
    @Override
import static org.junit.Assert.assertEquals;
    // First connection attempt is successful
    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());
    // We initialize and start first subchannel

    SubchannelStateListener healthListener = createArgsCaptor.getValue()
        ResolvedAddresses.newBuilder().setAddresses(newServers).setAttributes(affinity).build());
    // Until we hit the connection delay interval threshold, no connections should be requested

    // Starting second connection attempt
    stateListener2.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
    loadBalancer.acceptResolvedAddresses(

      forwardTimeByConnectionDelay();

import org.mockito.ArgumentCaptor;
  public void index_seekTo() {
    // Accepting resolved addresses starts all subchannels

    verify(mockSubchannel1).start(stateListenerCaptor.capture());
    stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(CONNECTION_ERROR));
  public void updateAddresses_disjoint_ready_twice() {

      forwardTimeByConnectionDelay();

        new FakeSocketAddress("server2"),
      assertThat(argsList.get(3).getAddresses().size()).isEqualTo(1);

    public ScheduledExecutorService getScheduledExecutorService() {
  }
      return null;
  public void pickAfterResolved_shuffleWeighted_weightedShuffling() {
      this.state = newState;
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());
    assertThat(counts[1]).isWithin(7).of(33);
import static org.mockito.ArgumentMatchers.any;
        ResolvedAddresses.newBuilder().setAddresses(newServers).setAttributes(affinity).build());
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());
        mockSubchannel3, mockSubchannel4, mockSubchannel1n2); // captor: captures
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    inOrder.verify(mockSubchannel1).requestConnection();
    verify(mockHelper, atLeast(0)).getSynchronizationContext();  // Don't care
    forwardTimeByConnectionDelay();
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    verify(mockSubchannel1, times(1)).start(stateListenerCaptor.capture());
    SubchannelStateListener stateListener2 = stateListenerCaptor.getValue();

    inOrder.verify(mockSubchannel3n2).start(stateListenerCaptor.capture());
    assertThat(index.getCurrentAddress()).isSameInstanceAs(addr2_4);
    // If a connection fails, the next scheduled connection is reset to happen 250 ms later

        mockSubchannel3, mockSubchannel4);
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());

      this.picker = newPicker;
  private static class FakeSubchannel extends Subchannel {
    InOrder inOrder = inOrder(mockHelper, mockSubchannel1, mockSubchannel2, mockSubchannel3);
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    inOrder.verify(mockSubchannel3).requestConnection();
    // First connection attempt is unsuccessful
    assertEquals(TRANSIENT_FAILURE, loadBalancer.getConcludedConnectivityState());
    assertThat(index.seekTo(addr2)).isTrue();
    loadBalancer.acceptResolvedAddresses(
    PickResult pick1 = pickerCaptor.getValue().pickSubchannel(mockArgs);
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();

    index.increment();

      verify(mockSubchannel1).requestConnection();
    public Subchannel createSubchannel(CreateSubchannelArgs args) {
    SubchannelStateListener stateListener3 = stateListenerCaptor.getValue();
    SubchannelPicker picker = pickerCaptor.getValue();
    if (!enableHappyEyeballs) {
    picker = pickerCaptor.getValue();
import static org.mockito.Mockito.times;
    stateListener2.onSubchannelState(ConnectivityStateInfo.forTransientFailure(Status.UNAVAILABLE));
    // Accept Addresses and verify proper connection flow
    if (enableHappyEyeballs) {
    List<EquivalentAddressGroup> newServers = Lists.newArrayList(servers.get(0), servers.get(2));

    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
        stateListeners[i] = stateListenerCaptor.getValue();
    stateListener2.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    // An error has happened.
    inOrder.verify(mockHelper, never()).updateBalancingState(any(), any());
      throw new IllegalArgumentException("Unexpected addresses: " + args.getAddresses());
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
    public Attributes getAttributes() {
    assertEquals(TRANSIENT_FAILURE, loadBalancer.getConcludedConnectivityState());
    // Verify that picker returns correct subchannel
    Random random = new Random(1);
  @Test
    assertEquals(mockSubchannel1n2,
    verifyNoMoreInteractions(mockHelper);

    EquivalentAddressGroup eag1 = new EquivalentAddressGroup(
    assertFalse(pickResultTF.getStatus().isOk());
    // Accept new resolved addresses to update
    // Refail the first one, after third time should refreshNameResolution
    SubchannelPicker picker;
    // First connection attempt is successful
  @Test
    inOrder.verify(mockHelper).refreshNameResolution();
    assertEquals(TRANSIENT_FAILURE, loadBalancer.getConcludedConnectivityState());

    public void shutdown() {
  @Test
    verifyNoMoreInteractions(mockHelper);
      RecordingHelper helper = new RecordingHelper();
        mockSubchannel3, mockSubchannel4);

    healthListener.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    List<EquivalentAddressGroup> addrs =


    // Verify that picker returns correct subchannel
  @Test

    // subchannel1 | READY     | READY
    }
  public void setUp() {

    assertThat(index.isAtBeginning()).isTrue();
    inOrder.verify(mockHelper).refreshNameResolution();

    listeners[1].onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
    stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
    //sticky tf

    // First connection attempt is successful
    SubchannelStateListener[] listeners = new SubchannelStateListener[subchannels.length];
    stateListener4.onSubchannelState(ConnectivityStateInfo.forNonError(READY));


    SubchannelPicker picker = pickerCaptor.getValue();
    PickResult pickResult = pickerCaptor.getValue().pickSubchannel(mockArgs);
    if (!enableHappyEyeballs) {
    loadBalancer.acceptResolvedAddresses(
    stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(CONNECTION_ERROR));
    }
    forwardTimeByConnectionDelay();
    SubchannelPicker picker = pickerCaptor.getValue();
        ResolvedAddresses.newBuilder().setAddresses(newServers).setAttributes(affinity).build());
  }
import java.util.Arrays;
    verify(mockHelper).createSubchannel(createArgsCaptor.capture());
    Status error = Status.UNAVAILABLE.withDescription("boom!");
    List<EquivalentAddressGroup> oldServers = Lists.newArrayList(servers.get(0), servers.get(1));
import static org.junit.Assume.assumeTrue;
    } else {
    assertThat(index.getCurrentAddress()).isSameInstanceAs(addr3);

    picker = pickerCaptor.getValue();
    // Creating third set of endpoints/addresses
    }
    // address in our list.
    loadBalancer.acceptResolvedAddresses(
    assertEquals(PickResult.withSubchannel(mockSubchannel1), picker.pickSubchannel(mockArgs));
  public void pickAfterResolved_shuffle() {
  @Test
    // updating the subchannel addresses is unnecessary, but doesn't hurt anything
    InOrder inOrder = inOrder(mockHelper, mockSubchannel1, mockSubchannel2,

import static io.grpc.internal.PickFirstLeafLoadBalancer.isSerializingRetries;
        {true, false}});
    // Third subchannel gets TF, LB goes into TRANSIENT_FAILURE and does a refreshNameResolution
    verifyNoMoreInteractions(mockHelper);
        ResolvedAddresses.newBuilder().setAddresses(newestServers).setAttributes(affinity).build());
    assumeTrue(enableHappyEyeballs); // This test is only for happy eyeballs
    // Reset
    inOrder.verify(mockHelper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());

    for (int i = 0; i < subchannels.length; i++) {
    // Successful second connection attempt
    assertEquals(Status.OK, pickerCaptor.getValue().pickSubchannel(mockArgs).getStatus());

        }
  public void index_interleaving() {
      assertThat(argsList.get(1).getAddresses().get(0)).isEqualTo(servers.get(1));
          throw new AssertionError(e);
  public void lastAddressFailingNotTransientFailure() {
/** Unit test for {@link PickFirstLeafLoadBalancer}. */
    // obsolete subchannels should not affect us
  public void updateAddresses_intersecting_enter_transient_failure() {
    @Override

    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    inOrder.verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
  }
    // Creating first set of endpoints/addresses
    @Keep
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity).build());
    if (enableHappyEyeballs) {
      }
    // After 250 ms, second connection attempt starts

    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    inOrder.verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    @Override
    stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
    @Override
    verify(mockHelper, times(expectedCreates)).createSubchannel(createArgsCaptor.capture());
        ResolvedAddresses.newBuilder().setAddresses(oldServers).setAttributes(affinity).build());
    loadBalancer.acceptResolvedAddresses(
        Lists.newArrayList(servers.get(0), servers.get(2), servers.get(3));
    inOrder.verify(mockHelper).refreshNameResolution();
      // Successful connection shuts down other subchannel
    inOrder.verify(mockSubchannel2n2).start(stateListenerCaptor.capture());
        ResolvedAddresses.newBuilder().setAddresses(eags).setAttributes(affinity).build()).isOk());
    // First connection attempt is successful
    inOrder.verify(mockSubchannel1, never()).requestConnection();

    }
  private String originalHappyEyeballsEnabledValue;
    listeners[0].onSubchannelState(ConnectivityStateInfo.forNonError(IDLE));
    inOrder.verify(mockHelper).createSubchannel(createArgsCaptor.capture());
    } else {


    stateListener2.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    // Failing first connection attempt
    // verify that picker returns correct subchannel

    verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
      stateListener2 = stateListenerCaptor.getValue();
  public void nameResolutionAfterSufficientTFs_multipleEags() {

    // Starting second connection attempt
    // If obsolete subchannel becomes ready, the state should not be affected
    // Calling pickSubchannel() twice gives the same result and doesn't interact with mockHelper
    assumeTrue(enableHappyEyeballs); // This test is only for happy eyeballs
import static org.mockito.AdditionalAnswers.delegatesTo;

    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());
    } else {

    fakeClock.forwardTime(1, TimeUnit.MILLISECONDS);
    assertThat(index.getCurrentEagAttributes()).isSameInstanceAs(attr1);
  public void nameResolutionError() {
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());
    // Verify that picker returns correct subchannel
      listeners[i].onSubchannelState(ConnectivityStateInfo.forTransientFailure(error)); // cascade
        new FakeSubchannel(Arrays.asList(servers.get(0)), Attributes.EMPTY)));
  }
    picker = pickerCaptor.getValue();
import static org.mockito.Mockito.mock;
    picker = pickerCaptor.getValue();
   */
    inOrder.verify(mockHelper).refreshNameResolution();
    PickResult pickResult = pickerCaptor.getValue().pickSubchannel(mockArgs);
    InOrder inOrder = inOrder(mockHelper);
    verifyNoMoreInteractions(mockSubchannel3);
    public String toString() {
    inOrder.verify(mockSubchannel2).requestConnection();
    // Failing first connection attempt

import java.util.Random;


  public final MockitoRule mocks = MockitoJUnit.rule();
    // Calling pickSubchannel() requests a connection, gives the same result when called twice.
  public void updateAddresses_disjoint_transient_failure() {


    stateListener4.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    assertEquals(PickResult.withSubchannel(mockSubchannel2), picker.pickSubchannel(mockArgs));

    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    InOrder inOrder = inOrder(mockHelper);

    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    picker = pickerCaptor.getValue();
  public static final Status CONNECTION_ERROR =
    // Connection attempt to second address is now successful

    EquivalentAddressGroup badEag = new EquivalentAddressGroup(
    inOrder.verify(mockSubchannel2).requestConnection();
    // Creating first set of endpoints/addresses

        System.getProperty(PickFirstLoadBalancerProvider.GRPC_PF_USE_HAPPY_EYEBALLS);
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity).build());

    public void updateAddresses(List<EquivalentAddressGroup> addrs) {
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    InOrder inOrder = inOrder(mockHelper, mockSubchannel1, mockSubchannel2);
    inOrder.verify(mockSubchannel1).requestConnection();

    pickAfterResolved_shuffleExplicitUniform();
    }
public class PickFirstLeafLoadBalancerTest {
    if (enableHappyEyeballs) {
import static org.junit.Assert.assertNull;
  }
  public void updateAddresses_identical_ready() {
    // addresses and only then enters transient failure.

    inOrder.verify(mockSubchannel3).start(stateListenerCaptor.capture());
    // first connection attempt fails
        pickerCaptor.capture());
    assertEquals(error, pickerCaptor.getValue().pickSubchannel(mockArgs).getStatus());
    List<EquivalentAddressGroup> addrs = Lists.newArrayList(servers.get(0), servers.get(1));
    // Calling pickSubchannel() creates the subchannel and starts a connection
    if (enableHappyEyeballs) {
    stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(CONNECTION_ERROR));
    loadBalancer.acceptResolvedAddresses(
      assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
        new EquivalentAddressGroup(Arrays.asList(addr2, addr3))));
  }
  @Test
      servers.add(new EquivalentAddressGroup(addr));
        new EquivalentAddressGroup(Arrays.asList(addr1_4, addr1_6), attrs1),
      inOrder.verify(subchannels[i]).start(stateListenerCaptor.capture());
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    verify(mockSubchannel2).shutdown();
        new FakeSocketAddress("server3"), Attributes.newBuilder().set(ATTR_WEIGHT, 111L).build());
    assertThat(index.getCurrentEagAttributes()).isSameInstanceAs(attr2);
      Subchannel subchannel = helper.picker.pickSubchannel(mockArgs).getSubchannel();
import java.util.Queue;

        new EquivalentAddressGroup(Arrays.asList(addr4, addr5), attr3)), enableHappyEyeballs);
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity)
    List<EquivalentAddressGroup> newServers = Lists.newArrayList(servers.get(0), servers.get(0));
    }
    List<EquivalentAddressGroup> newServers =
import io.grpc.SynchronizationContext;
    inOrder.verify(mockSubchannel2).requestConnection();
    inOrder.verify(mockSubchannel1).requestConnection();

    assertThat(index.getCurrentEagAttributes()).isSameInstanceAs(attrs1);
        mockSubchannel3, mockSubchannel4);
    // Picking a subchannel returns subchannel 3
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
    inOrder.verify(mockHelper).refreshNameResolution();
  }
    // this tests the case where a subchannel completes its backoff and readies a connection
    // Take the case where the latter subchannel is readied. If we then go to an IDLE state and

      assertThat(helper.state).isEqualTo(READY);
    }


  private static class FakeSocketAddress extends SocketAddress {

    stateListener3.onSubchannelState(ConnectivityStateInfo.forTransientFailure(CONNECTION_ERROR));
  }
    assertThat(index.getCurrentEagAttributes()).isSameInstanceAs(attrs2);
    // Calling pickSubchannel() twice gave the same result

    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    List<EquivalentAddressGroup> newServers = new ArrayList<>();
    EquivalentAddressGroup eag1 = new EquivalentAddressGroup(new FakeSocketAddress("server1"));

    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());
  private void forwardTimeByConnectionDelay() {
    stateListener2.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());

    InOrder inOrder = inOrder(mockHelper, mockSubchannel1, mockSubchannel2,
    verifyNoMoreInteractions(mockHelper);
    InOrder inOrder = inOrder(mockHelper, mockSubchannel1);
    assertEquals(mockSubchannel1, pickerCaptor.getValue().pickSubchannel(mockArgs).getSubchannel());
    assertThat(index.getCurrentEagAttributes()).isSameInstanceAs(attr3);
    assertEquals(TRANSIENT_FAILURE, loadBalancer.getConcludedConnectivityState());
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity).build());
        public void uncaughtException(Thread t, Throwable e) {
  }
  public void updateAddresses_identical_idle() {
        Lists.newArrayList(socketAddress, socketAddress));

    index.updateGroups(ImmutableList.of(
    inOrder.verify(mockHelper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
    verify(mockSubchannel1).start(stateListenerCaptor.capture());

    SubchannelStateListener stateListener3 = null;


    inOrder.verify(mockSubchannel1, never()).start(any());
  @Test
    stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(CONNECTION_ERROR));
  }
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    int expectedCreates = enableHappyEyeballs ? 4 : 1;
import static org.mockito.Mockito.reset;

    // After 250 ms, second connection attempt starts
    assertEquals(READY, loadBalancer.getConcludedConnectivityState());
    @Override
    // First connection attempt is successful

      forwardTimeByConnectionDelay();
      forwardTimeByConnectionDelay();
    stateListener2.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
  @Captor
    inOrder.verify(mockHelper).updateBalancingState(eq(IDLE), pickerCaptor.capture());
        Lists.newArrayList(servers.get(0), servers.get(1));
  @Captor

    inOrder.verify(mockHelper).updateBalancingState(eq(READY), any(SubchannelPicker.class));
    inOrder.verify(mockSubchannel1).requestConnection();
    verify(mockHelper, atLeast(0)).getScheduledExecutorService();
    // Verify that no new subchannels were created or started
        Lists.newArrayList(servers.get(0), servers.get(1), servers.get(2));

    loadBalancer.handleNameResolutionError(error);
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());
    Status error = Status.UNAVAILABLE.withDescription("boom!");
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(IDLE));
    }
    assertEquals(CONNECTION_ERROR, pickerCaptor.getValue().pickSubchannel(mockArgs).getStatus());

  }
    // Transition from TRANSIENT_ERROR to CONNECTING should also be ignored.
        Lists.newArrayList(servers.get(0), servers.get(1), servers.get(2));
    loadBalancer.acceptResolvedAddresses(
      inOrder.verify(mockSubchannel2).start(stateListenerCaptor.capture());
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    inOrder.verify(mockHelper).refreshNameResolution();
import static org.mockito.Mockito.inOrder;
    inOrder.verify(mockSubchannel1).requestConnection();
  public void updateAddresses_identicalSingleAddress_connecting() {
  }
    // Starting second connection attempt
      inOrder.verify(mockSubchannel3).start(stateListenerCaptor.capture());
    verify(mockSubchannel1, times(2)).requestConnection();
    assertThat(argsList.get(0).getAddresses().get(0)).isEqualTo(servers.get(0));



    stateListener2.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
    loadBalancer.handleNameResolutionError(
      System.setProperty(PickFirstLoadBalancerProvider.GRPC_PF_USE_HAPPY_EYEBALLS,
    // Transition from TRANSIENT_ERROR to CONNECTING should also be ignored.
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));
    // verify that picker returns correct subchannel

        ResolvedAddresses.newBuilder().setAddresses(oldServers).setAttributes(affinity).build());
    InOrder inOrder = inOrder(mockHelper, mockSubchannel1, mockSubchannel2,
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());


    index.increment();
    }
    assertEquals(PickResult.withSubchannel(mockSubchannel2), picker.pickSubchannel(mockArgs));
    // Creating first set of endpoints/addresses
    verify(mockSubchannel1).start(stateListenerCaptor.capture());
    loadBalancer.acceptResolvedAddresses(
    verify(mockSubchannel1, times(1)).requestConnection();
    // Verify that picker returns correct subchannel
        Status.UNAVAILABLE.withDescription("nameResolutionError"));
    SubchannelStateListener stateListener2 = stateListenerCaptor.getValue();
        ResolvedAddresses.newBuilder().setAddresses(addrs).setAttributes(affinity).build());
    SubchannelStateListener stateListener3 = stateListenerCaptor.getValue();
    // Creating first set of endpoints/addresses
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity).build());
        ResolvedAddresses.newBuilder().setAddresses(oldServers).setAttributes(affinity).build());
    stateListener2.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));
        new EquivalentAddressGroup(Arrays.asList(addr1)),
    loadBalancer.acceptResolvedAddresses(
    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());
    Attributes attrs4 = Attributes.newBuilder().build();

    if (enableHappyEyeballs) {
    // This test case mimics a backoff without implementing one

    assertEquals(PickResult.withSubchannel(mockSubchannel4), picker.pickSubchannel(mockArgs));

    PickFirstLeafLoadBalancer.Index index = new PickFirstLeafLoadBalancer.Index(Arrays.asList(
      FakeSocketAddress that = (FakeSocketAddress) o;
        new FakeSubchannel(Arrays.asList(servers.get(2)), Attributes.EMPTY)));
    index.increment();
    if (enableHappyEyeballs) {
    verifyNoMoreInteractions(mockHelper);
  private FakeSubchannel mockSubchannel2;
    // Go to IDLE
    inOrder.verify(mockSubchannel1).requestConnection();

  }
    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());
    index.seekTo(new FakeSocketAddress("addr4"));
  @Test

    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));
    loadBalancer.acceptResolvedAddresses(
    }
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));
    @Override
    forwardTimeByConnectionDelay(2);
    verify(mockSubchannel2, times(0)).requestConnection();
        verify(subchannel, atLeast(1)).getAllAddresses(); // ignore the interaction
    @Override
    Attributes attr1 = Attributes.newBuilder().set(key, "1").build();


    inOrder.verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    SubchannelStateListener stateListener2 = stateListenerCaptor.getValue();
      forwardTimeByConnectionDelay();
    assertEquals(error, pickerCaptor.getValue().pickSubchannel(mockArgs).getStatus());
import static org.mockito.Mockito.atLeast;
import io.grpc.Status.Code;
import static io.grpc.LoadBalancer.HEALTH_CONSUMER_LISTENER_ARG_KEY;
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());
    picker = pickerCaptor.getValue();
  @Test
  }
    SocketAddress addr4 = new FakeSocketAddress("addr4");
    for (int i = 0; i <= subchannels.length; i++) {
    assertThat(index.getCurrentAddress()).isSameInstanceAs(addr1);


    // Old subchannels should shut down (in no particular order) and request a connection
    loadBalancer.acceptResolvedAddresses(
    stateListener2.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    inOrder.verify(mockSubchannel1).start(stateListenerCaptor.capture());
import static org.junit.Assert.assertFalse;

  }
        Lists.newArrayList(servers.get(0), servers.get(1), servers.get(3), servers.get(4));
    assertThrows(IllegalStateException.class, index::getCurrentAddress);
    assertThat(counts[0]).isWithin(7).of(33);
  @Test

    index.reset();
  private long backoffMillis;
        ResolvedAddresses.newBuilder().setAddresses(oldServers).setAttributes(affinity).build());
    loadBalancer.acceptResolvedAddresses(
    verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    Status error = Status.UNAUTHENTICATED.withDescription("simulated failure");
        ResolvedAddresses.newBuilder().setAddresses(servers).build());
          continue;
    // Starting first connection attempt
    @Override
    // Accept new resolved addresses to update
    verify(mockSubchannel2, times(0)).requestConnection();
    }
    inOrder.verify(mockSubchannel1n2).shutdown();
    }
    // First connection attempt is unsuccessful
    loadBalancer.acceptResolvedAddresses(
    List<CreateSubchannelArgs> argsList = createArgsCaptor.getAllValues();
    SubchannelStateListener stateListener2 = stateListenerCaptor.getValue();
    assertEquals(Status.OK, pickerCaptor.getValue().pickSubchannel(mockArgs).getStatus());
    // verify that picker hasn't changed via checking mock helper's interactions
      inOrder.verify(mockSubchannel2).start(stateListenerCaptor.capture());
    verify(mockHelper, times(2)).createSubchannel(createArgsCaptor.capture());
    for (int i = 0; i < trials; i++) {
    SubchannelPicker picker = pickerCaptor.getValue();

    inOrder.verify(mockHelper, never()).refreshNameResolution();

    verify(mockSubchannel2).start(stateListenerCaptor.capture());
    // Starting second connection attempt
    assertEquals(PickResult.withSubchannel(mockSubchannel1), picker.pickSubchannel(mockArgs));
    assertEquals(READY, loadBalancer.getConcludedConnectivityState());
    }
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());

      return syncContext;
    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());
    loadBalancer.acceptResolvedAddresses(
    InetSocketAddress addr2_4 = new InetSocketAddress("10.1.1.2", 1234);
    loadBalancer = new PickFirstLeafLoadBalancer(mockHelper);

      stateListener4 = stateListenerCaptor.getValue();
  private FakeSubchannel mockSubchannel1;
    Attributes attrs1 = Attributes.newBuilder().build();
    assertEquals(TRANSIENT_FAILURE, loadBalancer.getConcludedConnectivityState());
    loadBalancer.handleNameResolutionError(error2);
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity).build());
      listeners[i] = stateListenerCaptor.getValue();
    // indicates scheduling a connection
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());

    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
  public void healthCheck_nonPetiolePolicy() {
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
      this.eags = Collections.unmodifiableList(addrs);
  public void advance_index_then_request_connection() {
        ResolvedAddresses.newBuilder().setAddresses(addrs).build());

    inOrder.verify(mockSubchannel1).start(stateListenerCaptor.capture());
    int[] counts = countAddressSelections(99, Arrays.asList(eag1, eag2, eag3));
    SubchannelStateListener stateListener2 = stateListenerCaptor.getValue();
import io.grpc.LoadBalancer.CreateSubchannelArgs;

        ResolvedAddresses.newBuilder().setAddresses(newServers).setAttributes(affinity).build());
    SubchannelStateListener stateListener1 = stateListenerCaptor.getValue();
    stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(CONNECTION_ERROR));
    inOrder.verify(mockHelper, never()).updateBalancingState(eq(TRANSIENT_FAILURE), any());
    // verify that picker returns correct subchannel
    for (int i = 1; i <= 5; i++) {
  @Test
    // But the picker calls requestConnection() only once for a total of two connection requests.
  public void nameResolutionTemporaryError() {
    verify(mockHelper, atLeast(0)).getSynchronizationContext();

    inOrder.verify(mockSubchannel1).start(stateListenerCaptor.capture());
    // Connection attempt to first address is now successful
    assertEquals(READY, loadBalancer.getConcludedConnectivityState());
    inOrder.verify(mockSubchannel1).shutdown();
    PickResult pick4 = pickerCaptor.getValue().pickSubchannel(mockArgs);
      new Thread.UncaughtExceptionHandler() {
    List<EquivalentAddressGroup> newestServers = Lists.newArrayList(servers.get(0), servers.get(1));
    loadBalancer.requestConnection();
    if (enableHappyEyeballs) {

    verifyNoMoreInteractions(mockHelper);
    }
    // Simulate receiving go-away so the subchannel transit to IDLE.
import io.grpc.EquivalentAddressGroup;
      this.subchannels = new ArrayList<Subchannel>(subchannels);
    // Accept Addresses and verify proper connection flow
    inOrder.verify(mockSubchannel1, never()).requestConnection();

        ResolvedAddresses.newBuilder().setAddresses(oldServers).setAttributes(affinity).build());
    // We want to make sure both groupIndex and addressIndex are reset
    }
    verify(mockHelper, times(2)).createSubchannel(createArgsCaptor.capture());
  private final FakeClock fakeClock = new FakeClock();
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity).build());
    verifyNoMoreInteractions(mockHelper);
    // Only after we have TFs reported for # of subchannels do we call refreshNameResolution
  }
      inOrder.verify(mockSubchannel2).shutdown();
  public static List<Object[]> data() {
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    assertThat(index.isAtBeginning()).isFalse();
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());
    public SynchronizationContext getSynchronizationContext() {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        ResolvedAddresses.newBuilder().setAddresses(addrs).setAttributes(affinity).build());
  public void pickAfterResolved_noShuffle() {
    stateListeners[0].onSubchannelState(ConnectivityStateInfo.forNonError(READY));

    // Accept Addresses and verify proper connection flow
    InOrder inOrder = inOrder(mockHelper, mockSubchannel1, mockSubchannel2, mockSubchannel3,
    inOrder.verify(mockHelper, never()).updateBalancingState(eq(CONNECTING), any());

    inOrder.verify(mockSubchannel2).start(stateListenerCaptor.capture());
    assertEquals(READY, loadBalancer.getConcludedConnectivityState());

    Status error = Status.UNAVAILABLE.withDescription("boom!");
    }
    private SubchannelStateListener listener;
    inOrder.verify(mockSubchannel3).shutdown();
    verify(mockSubchannel3, times(0)).requestConnection();
    inOrder.verify(mockSubchannel3).shutdown();
    SubchannelPicker requestingPicker = pickerCaptor.getValue();
    inOrder.verify(mockSubchannel2).requestConnection();
        new FakeSubchannel(Arrays.asList(servers.get(3)), Attributes.EMPTY)));
  }
    assertEquals(PickResult.withNoResult(), picker.pickSubchannel(mockArgs));

    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    // Creating first set of endpoints/addresses
    assertThat(index.isAtBeginning()).isFalse();
    EquivalentAddressGroup eag3 = new EquivalentAddressGroup(
      FakeSubchannel subchannel = new FakeSubchannel(args.getAddresses(), args.getAttributes());
    Attributes attr3 = Attributes.newBuilder().set(key, "3").build();
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());


    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    inOrder.verify(mockHelper).refreshNameResolution();
    inOrder.verify(mockSubchannel1).start(stateListenerCaptor.capture());
    EquivalentAddressGroup eag2 = new EquivalentAddressGroup(new FakeSocketAddress("server2"));
        mockSubchannel2, mockSubchannel3, mockSubchannel4);
    if (enableHappyEyeballs) {
    public String toString() {
        Attributes.newBuilder().set(HAS_HEALTH_PRODUCER_LISTENER_KEY, true).build());
    inOrder.verify(mockSubchannel1n2).start(stateListenerCaptor.capture());
    fakeClock.forwardTime(CONNECTION_DELAY_INTERVAL_MS, TimeUnit.MILLISECONDS);
    }

    int[] counts = new int[eags.size()];
import io.grpc.LoadBalancer.PickSubchannelArgs;

    assumeTrue(!serializeRetries || !enableHappyEyeballs); // they are not compatible
    }
    assertThat(counts[2]).isWithin(7).of(33);
    inOrder.verify(mockHelper, never()).refreshNameResolution();
    InOrder inOrder =

    PickFirstLeafLoadBalancer.weightedShuffling = false;
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
  @Test

    inOrder.verify(mockHelper, never()).refreshNameResolution();
    loadBalancer.requestConnection(); // should be handled without throwing exception
    return counts;
    loadBalancer.acceptResolvedAddresses(
    SocketAddress addr2 = new FakeSocketAddress("addr2");


    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
        ResolvedAddresses.newBuilder().setAddresses(newServers).setAttributes(affinity).build());
import org.junit.After;
    List<EquivalentAddressGroup> newServers = Lists.newArrayList(servers.get(0));
    stateListener2.onSubchannelState(ConnectivityStateInfo.forNonError(IDLE));

  public void pickWithDupEagsUpDownUp() {
            .setAddresses(Collections.emptyList()).setAttributes(affinity).build());
        mockSubchannel3, mockSubchannel4, mockSubchannel1n2, mockSubchannel2n2);
    int[] counts = countAddressSelections(99, Arrays.asList(eag1, eag2, eag3));
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    inOrder.verify(mockHelper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
    SubchannelStateListener stateListener3 = stateListenerCaptor.getValue();
    // Connection attempt to address 2 is successful

  @Test

    // Verify that no new subchannels were created or started
    // verify that picker returns correct subchannel

    loadBalancer.acceptResolvedAddresses(
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    inOrder.verify(mockSubchannel1).start(stateListenerCaptor.capture());
    // Verify that no new subchannels were created or started
    inOrder.verify(mockSubchannel1n2).shutdown();
    inOrder.verify(mockSubchannel3).shutdown();
  private ArgumentCaptor<SubchannelPicker> pickerCaptor;
    verify(mockHelper, atLeast(0)).getSynchronizationContext();  // Don't care
    verifyNoMoreInteractions(mockHelper);

  }
    assertFalse("Index should be at end", loadBalancer.isIndexValid());


    SocketAddress socketAddress = servers.get(0).getAddresses().get(0);
    forwardTimeByConnectionDelay();
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    List<EquivalentAddressGroup> oldServers = Lists.newArrayList(servers.get(0), servers.get(1));

    verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());
    inOrder.verify(mockHelper).updateBalancingState(eq(IDLE), pickerCaptor.capture());
  private void acceptXSubchannels(int num) {

    inOrder.verify(mockSubchannel2).requestConnection();
    if (enableHappyEyeballs) {
    forwardTimeByConnectionDelay();
    Status error = Status.NOT_FOUND.withDescription("nameResolutionError");

    stateListener2.onSubchannelState(ConnectivityStateInfo.forTransientFailure(CONNECTION_ERROR));

    stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(CONNECTION_ERROR));
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
import org.junit.runners.Parameterized;
    stateListener3.onSubchannelState(ConnectivityStateInfo.forTransientFailure(CONNECTION_ERROR));
    // Second acceptResolvedAddresses shouldn't do anything
    List<EquivalentAddressGroup> newServers = Lists.newArrayList(servers.get(2), servers.get(3));
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());

        mockSubchannel3, mockSubchannel3n2,

  public void pickAfterResolutionAfterTransientValue() {
  @Test
    inOrder.verify(mockHelper, never()).updateBalancingState(any(), any());
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    fakeClock.forwardTime(1, TimeUnit.MILLISECONDS);
      assertThat(index.getCurrentEagAttributes()).isSameInstanceAs(attrs3);
  private void forwardTimeByBackoffDelay() {
    // New channels not created until there is a request, remove old ones, keep intersecting ones

  public void recreate_shutdown_subchannel() {
    if (enableHappyEyeballs) {
    List<EquivalentAddressGroup> oneServer = Lists.newArrayList(servers.get(0));
  }
    verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    SocketAddress socketAddr1 = new FakeSocketAddress("server1");
  @Test
    // Second pick moves index to addr 3
    picker = pickerCaptor.getValue();
  }

    verify(mockSubchannel2).requestConnection();
    // Skip subchannel 2 and request to address 3
    assertThat(index.getCurrentAddress()).isSameInstanceAs(addr2);

    // We want to make sure both groupIndex and addressIndex are reset
        if (!args.getAddresses().equals(addrs)) {
    @Override
    inOrder.verify(mockHelper, never()).updateBalancingState(any(), any());
    forwardTimeByConnectionDelay(servers.size());
      assertThat(argsList.get(1).getAddresses().size()).isEqualTo(1);
        ResolvedAddresses.newBuilder().setAddresses(newServers).setAttributes(affinity).build());
import com.google.common.collect.ImmutableList;
    verify(mockSubchannel1).start(stateListenerCaptor.capture());
    InOrder inOrder = inOrder(mockHelper, mockSubchannel1, mockSubchannel2,
    loadBalancer.acceptResolvedAddresses(
    assertThat(index.seekTo(addr1)).isTrue();
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());
  }
    SubchannelStateListener stateListener4 = null;
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());
    inOrder.verify(mockHelper, times(expectedSubchannelsCreated)).createSubchannel(any());
    inOrder.verify(mockHelper).refreshNameResolution();
  }
    // subchannel2 | IDLE      | IDLE
    SubchannelPicker picker = pickerCaptor.getValue();
 * Licensed under the Apache License, Version 2.0 (the "License");
    // Failed seekTo doesn't change the index
    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());
    fakeClock.forwardTime(1, TimeUnit.MILLISECONDS);
    inOrder.verify(mockSubchannel1).start(stateListenerCaptor.capture());


    // subchannel  |  state    |   health
    inOrder.verify(mockSubchannel4).requestConnection();
    assertNull(pickResult.getSubchannel());
        ResolvedAddresses.newBuilder().setAddresses(oldServers).setAttributes(affinity).build());

    }
    }
    InOrder inOrder = inOrder(mockHelper, mockSubchannel1, mockSubchannel2, mockSubchannel3);

    // Only after we have TFs reported for # of subchannels do we call refreshNameResolution
    // Accept Addresses and verify proper connection flow
    // Accept Addresses and verify proper connection flow

    @Override
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());
    PickResult pickResultTF = pickerCaptor.getValue().pickSubchannel(mockArgs);
  }
    assertNull(pickerCaptor.getValue().pickSubchannel(mockArgs).getSubchannel());
    assertThat(counts[2]).isWithin(7).of(33);
    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());
        }
  }
      return "FakeSubchannel@" + hashCode() + "(" + eags + ")";
    index.reset();
    inOrder.verify(mockHelper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());

    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());
    // We should still see the same set of addresses.

  public void nameResolutionError_emptyAddressList() {
    index.increment();
    inOrder.verify(mockSubchannel1).shutdown();

  @Test
    SocketAddress addr2 = new FakeSocketAddress("addr2");
    inOrder.verify(mockSubchannel1).start(stateListenerCaptor.capture());
        mockSubchannel3, mockSubchannel4); // captor: captures
    // Creating second set of endpoints/addresses
    assertThat(index.isAtBeginning()).isFalse();
    if (enableHappyEyeballs) {
    // last subchannel's connection attempt fails
      inOrder.verify(mockSubchannel1, never()).requestConnection();
    verifyNoMoreInteractions(mockSubchannel2);
    SubchannelStateListener healthListener2 = createArgsCaptor.getValue()
    inOrder.verify(mockSubchannel1).requestConnection();
    // Ready subchannel 1
    // The state is still READY after update since we had an intersecting subchannel that was READY.

    assertThat(index.getCurrentEagAttributes()).isSameInstanceAs(attr1);
 *


    List<EquivalentAddressGroup> oneServer = Lists.newArrayList(servers.get(0), servers.get(1));
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
    loadBalancer.acceptResolvedAddresses(
  }
    PickFirstLeafLoadBalancer.weightedShuffling = originalWeightedShuffling;
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
  }
    stateListener3.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));


        {false, false},
    // Subchannel 2 should be reused since it was trying to connect and is present.
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(READY));

    // Picking a subchannel returns subchannel 3

  @Before
    }

    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));
  /**

    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
  public void twoAddressesSeriallyConnect() {
            .setLoadBalancingPolicyConfig(new PickFirstLeafLoadBalancerConfig(true, 123L)).build());
    List<EquivalentAddressGroup> newServers =
    picker = pickerCaptor.getValue();
    }
      lb.shutdown();
        new FakeSocketAddress("server2"), Attributes.newBuilder().set(ATTR_WEIGHT, 3L).build());
  @Test
  private class BaseHelper extends LoadBalancer.Helper {
    if (enableHappyEyeballs) {
    // Fail connection attempt to third address
        ResolvedAddresses.newBuilder().setAddresses(servers).build());
    verify(mockSubchannel3, never()).start(stateListenerCaptor.capture());
    SubchannelPicker picker = pickerCaptor.getValue();
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    when(mockSubchannel2.getAttributes()).thenReturn(
    loadBalancer.acceptResolvedAddresses(
        ResolvedAddresses.newBuilder().setAddresses(newServers).setAttributes(affinity).build());
    verify(mockHelper, atLeast(0)).getScheduledExecutorService();
    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());
    // Starting first connection attempt
    inOrder.verify(mockHelper).updateBalancingState(eq(IDLE), any(SubchannelPicker.class));
    assertEquals(error, pickerCaptor.getValue().pickSubchannel(mockArgs).getStatus());
  }
    List<EquivalentAddressGroup> newServers = Lists.newArrayList(servers.get(0));
    assertThat(index.getCurrentAddress()).isSameInstanceAs(addr2);
    // Trigger second subchannel to connect
        ResolvedAddresses.newBuilder().setAddresses(addrs).setAttributes(affinity).build());
  public void requestConnectionPicker() {
    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());


      inOrder.verify(mockSubchannel2).shutdown();
    loadBalancer.acceptResolvedAddresses(



    SubchannelStateListener stateListener2 = stateListenerCaptor.getValue();
    public String getAuthority() {
  public void healthCheckFlow() {
    if (enableHappyEyeballs) {
  public void happy_eyeballs_trigger_connection_delay() {
    assertEquals("RequestConnectionPicker", requestingPicker.getClass().getSimpleName());
    stateListener2.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
    SubchannelStateListener stateListener3 = stateListenerCaptor.getValue();
    for (int i = 0; i < subchannels.length; i++) {
    SubchannelPicker picker = pickerCaptor.getValue();
    // Going into IDLE state, nothing should happen unless requested
      assertThat(argsList.get(2).getAddresses().size()).isEqualTo(1);
    assertEquals(PickResult.withSubchannel(mockSubchannel2), picker.pickSubchannel(mockArgs));
    forwardTimeByBackoffDelay(); // should trigger retry again
    stateListener3.onSubchannelState(ConnectivityStateInfo.forTransientFailure(CONNECTION_ERROR));
    assertThat(pickResult.getStatus().getCode()).isEqualTo(Code.UNAVAILABLE);
    loadBalancer.acceptResolvedAddresses(

    inOrder.verify(mockHelper).refreshNameResolution();
    assertEquals(PickResult.withSubchannel(mockSubchannel2), picker.pickSubchannel(mockArgs));
        ConnectivityStateInfo.forTransientFailure(error));
    // Creating first set of endpoints/addresses
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
    // Move off the end of the list, but connections requests haven't been completed
import io.grpc.internal.PickFirstLeafLoadBalancer.PickFirstLeafLoadBalancerConfig;

    assertThat(index.isValid()).isTrue();
    stateListener2.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());

      assertThat(index.getCurrentEagAttributes()).isSameInstanceAs(attrs3);

  // For syncContext
  }

    mockSubchannel4 = mock(FakeSubchannel.class, delegatesTo(
    mockSubchannel3 = mock(FakeSubchannel.class, delegatesTo(


    stateListener1.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
    // Creating first set of endpoints/addresses
  public void pickWithDupAddressesUpDownUp() {
      return attributes;
    assertEquals(error, pickResult.getStatus());

      assertThat(lb.acceptResolvedAddresses(ResolvedAddresses.newBuilder()
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());

    List<EquivalentAddressGroup> addrs = Lists.newArrayList(servers.get(0),
    inOrder.verify(mockHelper).createSubchannel(createArgsCaptor.capture());
      listeners[i].onSubchannelState(ConnectivityStateInfo.forNonError(IDLE));

    verify(mockSubchannel1, times(1)).requestConnection();
    loadBalancer.acceptResolvedAddresses(
    SubchannelStateListener stateListener2 = stateListenerCaptor.getValue();
    loadBalancer.acceptResolvedAddresses(
    // Starting second connection attempt
    inOrder.verify(mockSubchannel2).start(stateListenerCaptor.capture());


        mockSubchannel3, mockSubchannel4);

    }
    loadBalancer.acceptResolvedAddresses(
    SocketAddress addr3 = new FakeSocketAddress("addr3");
    loadBalancer.acceptResolvedAddresses(
    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());

    assertThat(index.isValid()).isTrue();
    verify(mockSubchannel2, times(0)).start(stateListenerCaptor.capture());
  public void shutdown() {
    stateListener2.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
    // no other connections should be requested by LB, we should come out of backoff to request

    // Second connection attempt is connecting
    inOrder.verify(mockHelper, never()).refreshNameResolution();

    index.increment();
  }
    assertThat(index.getCurrentAddress()).isSameInstanceAs(addr1);
        Lists.newArrayList(servers.get(0), servers.get(1));
      assertThat(index.getCurrentAddress()).isSameInstanceAs(addr4_4);
    if (enableHappyEyeballs) {

  @Test
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    // Starting second connection attempt
    when(mockSubchannel1.getAttributes()).thenReturn(
    assertEquals(PickResult.withSubchannel(mockSubchannel1), picker.pickSubchannel(mockArgs));
    inOrder.verify(mockHelper).updateBalancingState(eq(IDLE), pickerCaptor.capture());
    // subchannels, schedule a backoff for the first address
      return eags;
    inOrder.verify(mockHelper, never()).refreshNameResolution();
          .isSameInstanceAs(Status.OK);


    assertThat(index.isAtBeginning()).isTrue();
    Subchannel[] subchannels = new Subchannel[]{mockSubchannel1, mockSubchannel2, mockSubchannel3};
import static org.junit.Assert.assertNotNull;
    inOrder.verify(mockSubchannel1).requestConnection();
    inOrder.verify(mockSubchannel1).requestConnection();
    verify(mockSubchannel3, times(1)).requestConnection();
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());
import static io.grpc.LoadBalancer.IS_PETIOLE_POLICY;
    stateListener3.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));
  public void refreshNameResolutionAfterSubchannelConnectionBroken() {
  @Test
        ResolvedAddresses.newBuilder().setAddresses(oldServers).setAttributes(affinity).build());
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
    List<EquivalentAddressGroup> oldServers = Lists.newArrayList(servers.get(0), servers.get(1));
    inOrder.verify(mockHelper, never()).refreshNameResolution();

    assertThat(argsList.get(0).getAddresses().size()).isEqualTo(1);
    inOrder.verify(mockHelper).refreshNameResolution();
    loadBalancer.acceptResolvedAddresses(
    // Successful connection shuts down other subchannel

  }
    verifyNoMoreInteractions(mockSubchannel3);
  @After

    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());
import io.grpc.LoadBalancer.Helper;
    // Calling pickSubchannel() twice gave the same result

    // If old subchannel becomes ready, the state should not be affected
    // Accept new resolved addresses to update

        new FakeSocketAddress("server2"), Attributes.newBuilder().set(ATTR_WEIGHT, 3L).build());

        new FakeSubchannel(Arrays.asList(servers.get(0)), Attributes.EMPTY)));


    inOrder.verify(mockHelper).updateBalancingState(eq(CONNECTING), any(SubchannelPicker.class));
    assumeTrue(!isSerializingRetries());
  @Test


    inOrder.verify(mockSubchannel2).start(stateListenerCaptor.capture());
    // Creating first set of endpoints/addresses
    assertEquals(PickResult.withSubchannel(mockSubchannel1), picker.pickSubchannel(mockArgs));
  }
    // Accepting resolved addresses starts first subchannel and cascades on failures
      stateListener2 = stateListenerCaptor.getValue();
      stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(CONNECTION_ERROR));

        ResolvedAddresses.newBuilder().setAddresses(addrs).setAttributes(affinity).build());

    inOrder.verify(mockHelper).refreshNameResolution();
    loadBalancer.acceptResolvedAddresses(
    // First connection attempt is unsuccessful

    assertEquals(READY, loadBalancer.getConcludedConnectivityState());
      for (int i = 1; i < stateListeners.length; i++) {
    inOrder.verify(mockSubchannel1).start(stateListenerCaptor.capture());
    if (enableHappyEyeballs) {
      Status.UNAVAILABLE.withDescription("Simulated connection error");

    reset(mockHelper);

    // Connection attempt to address 1 is unsuccessful
      listeners[i].onSubchannelState(ConnectivityStateInfo.forTransientFailure(error)); // cascade

    stateListener3.onSubchannelState(ConnectivityStateInfo.forNonError(READY));

    verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    loadBalancer.shutdown();
    List<EquivalentAddressGroup> oldServers = Lists.newArrayList(servers.get(0));
    inOrder.verify(mockHelper).refreshNameResolution();
    inOrder.verify(mockSubchannel1).start(stateListenerCaptor.capture());
    for (int i = 0; i < num; i++) {
    // Transition from CONNECTING to READY .
    // Subchannel 3 attempt starts but fails
    assertEquals(PickResult.withSubchannel(mockSubchannel4), picker.pickSubchannel(mockArgs));
    inOrder.verify(mockSubchannel1).start(stateListenerCaptor.capture());
import com.google.errorprone.annotations.Keep;
    inOrder.verify(mockHelper).updateBalancingState(eq(IDLE), pickerCaptor.capture());

    assertThat(index.getCurrentAddress()).isSameInstanceAs(addr1_6);
        new EquivalentAddressGroup(Arrays.asList(addr2, addr3))), enableHappyEyeballs);
      inOrder.verify(subchannels[i]).requestConnection();
    EquivalentAddressGroup eag2 = new EquivalentAddressGroup(


      assertThat(argsList.get(1).getAddresses().size()).isEqualTo(1);
    }

      inOrder.verify(mockSubchannel2).start(stateListenerCaptor.capture());
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());
    assertEquals(picker.pickSubchannel(mockArgs), picker.pickSubchannel(mockArgs));


  @Captor
  public void updateAddresses_eagListWithNull_returns_false() {
    if (enableHappyEyeballs) {
    inOrder.verify(mockHelper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
    originalWeightedShuffling = PickFirstLeafLoadBalancer.weightedShuffling;
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    healthListener.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));
    loadBalancer.shutdown();
    picker = pickerCaptor.getValue();
    // gives the same result when called twice
    // Starting second connection attempt
        new EquivalentAddressGroup(Arrays.asList(addr4_4, addr4_6), attrs4)), enableHappyEyeballs);
  @Test

    // Accept same resolved addresses to update - all were connecting, no updateBalancingState
    }
        Lists.newArrayList(new EquivalentAddressGroup(socketAddr2));
    stateListener1.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
    inOrder.verify(mockSubchannel2).start(stateListenerCaptor.capture());
    assertThat(index.getCurrentEagAttributes()).isSameInstanceAs(attr3);
    stateListener2.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
    // Verify that picker returns correct subchannel
    inOrder.verify(mockSubchannel3).requestConnection();
    assertThat(index.getCurrentAddress()).isSameInstanceAs(addr1);
    inOrder.verify(mockSubchannel4, never()).requestConnection();
    // Creating first set of endpoints/addresses
    List<EquivalentAddressGroup> newServers =
    loadBalancer.acceptResolvedAddresses(
    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());
    // Accept new resolved addresses to update
    inOrder.verify(mockHelper, never()).refreshNameResolution();
      stateListener2 = stateListenerCaptor.getValue();
  }

    verifyNoMoreInteractions(mockHelper);
        .getStatus()).isEqualTo(Status.UNAVAILABLE);
    inOrder.verify(mockSubchannel2).requestConnection();
        new EquivalentAddressGroup(Arrays.asList(addr3_4), attrs3),
    System.setProperty(PickFirstLoadBalancerProvider.GRPC_PF_USE_HAPPY_EYEBALLS,
    assertEquals(READY, loadBalancer.getConcludedConnectivityState());
    acceptXSubchannels(3);

    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    index.increment();
    verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    assertEquals(READY, loadBalancer.getConcludedConnectivityState());
    index.increment();
    stateListener2.onSubchannelState(ConnectivityStateInfo.forNonError(READY));

    inOrder.verify(mockSubchannel1).shutdown();

    assertEquals(READY, loadBalancer.getConcludedConnectivityState());
        mockSubchannel4, mockSubchannel5))));
import static io.grpc.ConnectivityState.SHUTDOWN;

    assertEquals(PickResult.withSubchannel(mockSubchannel1), picker.pickSubchannel(mockArgs));
    // verify that picker returns correct subchannel
    inOrder.verify(mockHelper).refreshNameResolution();
  public void index_looping() {
    assertEquals(TRANSIENT_FAILURE, loadBalancer.getConcludedConnectivityState());
      this.attributes = attributes;
  public void failChannelWhenSubchannelsFail() {
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    loadBalancer.requestConnection();
    }
    inOrder.verify(mockSubchannel1).requestConnection();
      inOrder.verify(mockSubchannel2).start(stateListenerCaptor.capture());

    assertThat(counts[0]).isWithin(7).of(33);
    assertEquals(error, pickerCaptor.getValue().pickSubchannel(mockArgs).getStatus());
    assertEquals(TRANSIENT_FAILURE, loadBalancer.getConcludedConnectivityState());
    assertEquals(TRANSIENT_FAILURE, loadBalancer.getConcludedConnectivityState());
      SocketAddress addr = new FakeSocketAddress("server" + i);
    inOrder.verify(mockSubchannel1).shutdown();

    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    inOrder.verify(mockHelper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
    public FakeSubchannel(List<EquivalentAddressGroup> eags, Attributes attributes) {
    verify(mockSubchannel1, never()).shutdown();
      listener.onSubchannelState(ConnectivityStateInfo.forNonError(SHUTDOWN));
 * Copyright 2023 The gRPC Authors

    stateListener3.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));
  @Test
    mockSubchannel3n2 = mock(FakeSubchannel.class, delegatesTo(


  private Helper mockHelper;
  }
    // First pick moves index to addr 2
  public void updateAddresses_disjoint_idle() {
    inOrder.verify(mockHelper).updateBalancingState(
  public static final String GRPC_SERIALIZE_RETRIES = "GRPC_SERIALIZE_RETRIES";
      assertEquals(PickResult.withNoResult(), pickResult);
    // Calling pickSubchannel() requests a connection, gives the same result when called twice.

    verify(mockSubchannel1, times(1)).start(any());
    public List<EquivalentAddressGroup> getAllAddresses() {
    }

    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
    SocketAddress addr3 = new FakeSocketAddress("addr3");
      for (int i = 0; i < subchannels.size(); i++) {
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    assertThat(counts[1]).isWithin(7).of(33);
    reset(mockHelper);
    assertEquals(READY, loadBalancer.getConcludedConnectivityState());

  @Test
    assertEquals(picker.pickSubchannel(mockArgs), picker.pickSubchannel(mockArgs));
    // Only after we have TFs reported for # of subchannels do we call refreshNameResolution
    // sticky transient failure

    // internal subchannel calls back and reports connecting
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());

    inOrder.verify(mockSubchannel4).start(stateListenerCaptor.capture());
    stateListener2.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity).build());
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
    stateListenerCaptor.getValue().onSubchannelState(

        mockSubchannel1, mockSubchannel1n2,

    assertEquals(PickResult.withSubchannel(mockSubchannel3), picker.pickSubchannel(mockArgs));
    // Creating first set of endpoints/addresses
    inOrder.verify(mockHelper, never()).updateBalancingState(any(), any());
    inOrder.verify(mockSubchannel3).start(stateListenerCaptor.capture());
    // Both subchannels racing, second connection attempt is successful

    servers.remove(4);
    verify(mockHelper, atLeast(0)).getScheduledExecutorService();
    assertEquals(mockSubchannel1, pickerCaptor.getValue().pickSubchannel(mockArgs).getSubchannel());
  public void updateAddresses_emptyEagList_returns_false() {
    stateListeners[0] = stateListenerCaptor.getValue();
    assertEquals(TRANSIENT_FAILURE, loadBalancer.getConcludedConnectivityState());
    }
    inOrder.verify(mockSubchannel1).start(stateListenerCaptor.capture());
    inOrder.verify(mockHelper).createSubchannel(createArgsCaptor.capture());
    assertEquals(TRANSIENT_FAILURE, loadBalancer.getConcludedConnectivityState());
    // First connection attempt is successful
        Attributes.newBuilder().set(HAS_HEALTH_PRODUCER_LISTENER_KEY, true).build());
      listeners[i].onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
  }
    EquivalentAddressGroup eag2 = new EquivalentAddressGroup(
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    //   sticky transient failure
    public void requestConnection() {
    assertEquals(READY, loadBalancer.getConcludedConnectivityState());
    inOrder.verify(mockSubchannel3, never()).start(stateListenerCaptor.capture());

    stateListener = stateListenerCaptor.getValue();
    // We create new channels and remove old ones, keeping intersecting ones
      forwardTimeByConnectionDelay();
      assertThat(index.getCurrentEagAttributes()).isSameInstanceAs(attrs4);
    List<EquivalentAddressGroup> newServers = Lists.newArrayList(servers.get(0), servers.get(1),

    SubchannelStateListener stateListener2 = null;
    SubchannelPicker picker = pickerCaptor.getValue();
    List<EquivalentAddressGroup> newServers = Lists.newArrayList(badEag);

    inOrder.verify(mockSubchannel2).requestConnection();
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    verify(mockSubchannel2,never()).start(any());
        .getOption(HEALTH_CONSUMER_LISTENER_ARG_KEY);
    verify(mockSubchannel3).start(stateListenerCaptor.capture());

    index.increment();
        mockSubchannel3, mockSubchannel4);
      verify(mockSubchannel2).shutdown();
    // second connection attempt fails again, but still haven't finished third subchannel
    inOrder.verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
        new EquivalentAddressGroup(Arrays.asList(addr3), attr2),
    PickResult pickResult = pickerCaptor.getValue().pickSubchannel(mockArgs);
    assumeTrue(enableHappyEyeballs); // This test is only for happy eyeballs
        Subchannel subchannel = subchannels.get(i);
        ResolvedAddresses.newBuilder().setAddresses(newServers).setAttributes(affinity).build());
    inOrder.verify(mockSubchannel1).shutdown();
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    // Transition from TRANSIENT_ERROR to CONNECTING should also be ignored.
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
        mockSubchannel3, mockSubchannel4);
  private class MockHelperImpl extends BaseHelper {
    inOrder.verify(mockSubchannel1).requestConnection();
  public void updateAddresses_intersecting_ready() {
import org.mockito.Captor;
    // Now that we have refreshed, the count should have been reset
import io.grpc.Attributes;

    index.increment();
    SubchannelStateListener stateListener3 = stateListenerCaptor.getValue();
    assertFalse(loadBalancer.acceptResolvedAddresses(
    assertEquals(PickResult.withSubchannel(mockSubchannel2), picker.pickSubchannel(mockArgs));
    inOrder.verify(mockSubchannel3).start(stateListenerCaptor.capture());
    verify(mockSubchannel1).shutdown();
      return "FakeSocketAddress(" + name + ")";
    // Going into IDLE state
        ResolvedAddresses.newBuilder()

    assertEquals(TRANSIENT_FAILURE, loadBalancer.getConcludedConnectivityState());
    inOrder.verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    // Mark first subchannel ready, verify state change
      stateListeners[1].onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));

    public void refreshNameResolution() {


  @Test
        servers.get(1));
    loadBalancer.acceptResolvedAddresses(
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());
    assertNotNull(pickerCaptor.getValue().pickSubchannel(mockArgs));
    // Verify that picker returns correct subchannel
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));
    if (enableHappyEyeballs) {
    // Accept Addresses and verify proper connection flow
    inOrder.verify(mockSubchannel2).shutdown();
    // Mimic backoff for first address
    assertThat(index.getCurrentEagAttributes()).isSameInstanceAs(attr1);
    // Creating second set of endpoints/addresses
    verify(mockSubchannel1, never()).requestConnection();
    }

    stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(CONNECTION_ERROR));

    // Accept new resolved addresses to update
  @Test
    verify(mockSubchannel4, never()).start(stateListenerCaptor.capture());
    SubchannelStateListener stateListener2 = stateListenerCaptor.getValue();
    // subchannel1 | READY     | READY
    // Accept Addresses and verify proper connection flow
        pickerCaptor.getValue().pickSubchannel(mockArgs));
    ConnectivityState state;
    public ManagedChannel createOobChannel(EquivalentAddressGroup eag, String authority) {
    assertEquals(READY, loadBalancer.getConcludedConnectivityState());
    loadBalancer.acceptResolvedAddresses(
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());
    // But the picker calls requestConnection() only once
    @Override

  @Test

import java.util.concurrent.TimeUnit;
    // Accept Addresses and verify proper connection flow
    // If we send the first subchannel into idle ...
    inOrder.verify(mockHelper).updateBalancingState(eq(READY), any()); // health listener ignored
    if (enableHappyEyeballs) {

    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
    picker = pickerCaptor.getValue();
    assertEquals(CONNECTION_ERROR, pickerCaptor.getValue().pickSubchannel(mockArgs).getStatus());
 * See the License for the specific language governing permissions and
    }
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
  @Test

    inOrder.verify(mockSubchannel1).start(stateListenerCaptor.capture());

    InOrder inOrder = inOrder(mockHelper, mockSubchannel1, mockSubchannel2, mockSubchannel3);
    inOrder.verify(mockSubchannel1).start(stateListenerCaptor.capture());

    // An error has happened.
        inOrder.verify(subchannels[i]).start(stateListenerCaptor.capture());
    stateListener2.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    InOrder inOrder = inOrder(mockHelper, mockSubchannel1, mockSubchannel2,

            .setLoadBalancingPolicyConfig(
    // sticky transient failure
    // subchannel  |  state    |   health
  @Test
    // subchannel1 | TF     | READY
    // Accept same resolved addresses to update
    stateListener3.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));

    // First connection attempt is successful
    // Starting second connection attempt
      forwardTimeByConnectionDelay();
  @Test
    // Verify that picker returns correct subchannel
    stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(CONNECTION_ERROR));
    verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());

import java.util.List;
    inOrder.verify(mockSubchannel2).requestConnection();
    // Failing second connection attempt
    // An error has happened.
    assertEquals(PickResult.withSubchannel(mockSubchannel1), picker.pickSubchannel(mockArgs));
    inOrder.verify(mockHelper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
    inOrder.verify(mockSubchannel1, never()).requestConnection();
    InOrder inOrder = inOrder(mockHelper, mockSubchannel1, mockSubchannel2,

    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());
    assertThat(pickerCaptor.getValue().pickSubchannel(mockArgs)
  public void pickAfterStateChangeAfterResolution() {
      assertThat(index.getCurrentAddress()).isSameInstanceAs(addr3_4);
import static io.grpc.ConnectivityState.IDLE;
        ResolvedAddresses.newBuilder().setAddresses(newServers).setAttributes(affinity).build());

    // Go to IDLE
    }



            .setAddresses(eags)
  }

      verify(mockSubchannel5).shutdown();
    listeners[0].onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
    inOrder.verify(mockSubchannel3).requestConnection();


        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity).build());
    loadBalancer.acceptResolvedAddresses(
    inOrder.verify(mockHelper, never()).refreshNameResolution();
    loadBalancer.acceptResolvedAddresses(
  public void nameResolutionSuccessAfterError() {
    verify(mockSubchannel1).shutdown();
    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());

    if (originalSerializeRetriesValue == null) {

        new FakeSubchannel(Arrays.asList(servers.get(1)), Attributes.EMPTY)));
    stateListener2.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
    // Accept Addresses and verify proper connection flow
    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());
    List<EquivalentAddressGroup> newServers = Lists.newArrayList(servers.get(0), servers.get(1));
    when(mockSubchannel3.getAllAddresses()).thenReturn(Lists.newArrayList(servers.get(0)));
    @Override
    verify(mockHelper, atLeast(0)).getScheduledExecutorService();
    assertEquals(PickResult.withSubchannel(mockSubchannel1), picker.pickSubchannel(mockArgs));
    // Failing first connection attempt
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
  }
    inOrder.verify(mockSubchannel2).start(stateListenerCaptor.capture());
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));
    List<EquivalentAddressGroup> oldServers = Lists.newArrayList(servers.get(0), servers.get(1));
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    PickFirstLeafLoadBalancer.weightedShuffling = true;
    inOrder.verify(mockSubchannel1).start(stateListenerCaptor.capture());
    assertEquals(PickResult.withNoResult(), pickResult);



  }
    mockSubchannel1n2 = mock(FakeSubchannel.class, delegatesTo(

    loadBalancer.acceptResolvedAddresses(
    stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(CONNECTION_ERROR));

      return this.name.equals(that.name);
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());
    SocketAddress addr1 = new FakeSocketAddress("addr1");
    // First connection attempt is successful
        Lists.newArrayList(servers.get(0), servers.get(1), servers.get(2));
    inOrder.verify(mockSubchannel1).start(stateListenerCaptor.capture());
    // Doing a pick on the old RequestConnectionPicker when past the index end
    assertThat(index.seekTo(addr4_4)).isTrue();
    }
    EquivalentAddressGroup eag1 = new EquivalentAddressGroup(
        ResolvedAddresses.newBuilder().setAddresses(oldServers).setAttributes(affinity).build());

    verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
  @Test
    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());
        mockSubchannel4, mockSubchannel5);
    inOrder.verify(mockHelper).refreshNameResolution();

        ResolvedAddresses.newBuilder().setAddresses(addrs).setAttributes(affinity).build());
    inOrder.verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
        new FakeSocketAddress("server3"), Attributes.newBuilder().set(ATTR_WEIGHT, 1L).build());
    assertEquals(PickResult.withSubchannel(mockSubchannel1), picker.pickSubchannel(mockArgs));
    reset(mockHelper);
      inOrder.verify(mockSubchannel2).start(stateListenerCaptor.capture());
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
  private void forwardTimeByConnectionDelay(int times) {
    // Starting first connection attempt

        eq(TRANSIENT_FAILURE), any(SubchannelPicker.class));

    picker.pickSubchannel(mockArgs);
 *
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
  @Captor
    assertEquals(READY, loadBalancer.getConcludedConnectivityState());
  public void pickAfterResolvedAndUnchanged() {
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    assertEquals(picker.pickSubchannel(mockArgs), picker.pickSubchannel(mockArgs));
    inOrder.verify(mockSubchannel1n2).start(stateListenerCaptor.capture());
    if (enableHappyEyeballs) {
    inOrder.verify(mockHelper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
    SubchannelStateListener[] listeners = new SubchannelStateListener[subchannels.length];
    }
    // Move off of the end
    InetSocketAddress addr4_6 = new InetSocketAddress("f38:1:4", 1234);


  @Test
    // Starting first connection attempt
    verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    // Accept Addresses and verify proper connection flow
    // First connection attempt is successful
      }
        ResolvedAddresses.newBuilder().setAddresses(addrs).setAttributes(affinity).build());
    assertEquals(picker.pickSubchannel(mockArgs), picker.pickSubchannel(mockArgs));
    // subchannel  |  state    |   health

    // Ready subchannel 3
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
    fakeClock.forwardTime(CONNECTION_DELAY_INTERVAL_MS - 1, TimeUnit.MILLISECONDS);
  }
    verify(mockSubchannel2, times(1)).start(stateListenerCaptor.capture());
    assertEquals(CONNECTING, loadBalancer.getConcludedConnectivityState());
    verifyNoMoreInteractions(mockHelper);
        Boolean.toString(enableHappyEyeballs));
    verify(mockHelper, atLeast(0)).getSynchronizationContext();
        ResolvedAddresses.newBuilder().setAddresses(oldServers).setAttributes(affinity).build());
    // subchannel  |  state    |   health
    List<EquivalentAddressGroup> oldServers = Lists.newArrayList(servers.get(0), servers.get(1));
    backoffMillis = (long) (backoffMillis * 1.8); // backoff factor default is 1.6 with Jitter .2
    loadBalancer.acceptResolvedAddresses(
    assertEquals(PickResult.withSubchannel(mockSubchannel1), picker.pickSubchannel(mockArgs));
        ResolvedAddresses.newBuilder().setAddresses(oldServers).setAttributes(affinity).build());
    assertEquals(TRANSIENT_FAILURE, loadBalancer.getConcludedConnectivityState());


    // Accept same resolved addresses to update
    reset(mockHelper);
    assertEquals(READY, loadBalancer.getConcludedConnectivityState());
    Attributes.Key<String> key = Attributes.Key.create("some-key");


      assertThat(index.getCurrentEagAttributes()).isSameInstanceAs(attrs4);
    fakeClock.forwardTime(CONNECTION_DELAY_INTERVAL_MS, TimeUnit.MILLISECONDS);
      return fakeClock.getScheduledExecutorService();
    assertEquals(READY, loadBalancer.getConcludedConnectivityState());
        ResolvedAddresses.newBuilder()
    inOrder.verify(mockHelper).updateBalancingState(eq(IDLE), pickerCaptor.capture());
    assertEquals(PickResult.withSubchannel(mockSubchannel2), picker.pickSubchannel(mockArgs));
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    assertEquals(READY, loadBalancer.getConcludedConnectivityState());
    public Subchannel createSubchannel(CreateSubchannelArgs args) {
    fakeClock.forwardTime(CONNECTION_DELAY_INTERVAL_MS, TimeUnit.MILLISECONDS);
    }
    verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    // Creating first set of endpoints/addresses
      stateListener2 = stateListenerCaptor.getValue();
    stateListener2.onSubchannelState(ConnectivityStateInfo.forTransientFailure(CONNECTION_ERROR));
    verify(mockSubchannel2, times(1)).requestConnection();

    verify(mockHelper).createSubchannel(createArgsCaptor.capture());

    // verify that picker hasn't changed via checking mock helper's interactions


    List<EquivalentAddressGroup> newServers = Lists.newArrayList(servers.get(0));
    public int hashCode() {
    @Override
    }

    SubchannelPicker picker = pickerCaptor.getValue();
  public void pickAfterResolved_shuffle_oppositeWeightedShuffling() {
    for (int i = 0; i < times; i++) {
    fakeClock.forwardTime(CONNECTION_DELAY_INTERVAL_MS, TimeUnit.MILLISECONDS);
  private ArgumentCaptor<SubchannelStateListener> stateListenerCaptor;
    stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(Status.UNAVAILABLE));
    loadBalancer.acceptResolvedAddresses(
    assertEquals(Status.OK, pickerCaptor.getValue().pickSubchannel(mockArgs).getStatus());
    inOrder.verify(mockHelper, never()).createSubchannel(any());


    // Ready subchannel 3
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());
import io.grpc.LoadBalancer.ResolvedAddresses;
import static com.google.common.truth.Truth.assertThat;
    assertEquals(READY, loadBalancer.getConcludedConnectivityState());
    Subchannel[] subchannels = new Subchannel[] {mockSubchannel1, mockSubchannel2, mockSubchannel3};
  }
    inOrder.verify(mockSubchannel3, never()).start(stateListenerCaptor.capture());
    fakeClock.forwardTime(1, TimeUnit.SECONDS);
    assumeTrue(!isSerializingRetries());
    loadBalancer.handleNameResolutionError(Status.NOT_FOUND.withDescription("nameResolutionError"));
    assertEquals(TRANSIENT_FAILURE, loadBalancer.getConcludedConnectivityState());
    // Verify that picker returns correct subchannel
    assertThat(index.getCurrentEagAttributes()).isSameInstanceAs(attr1);
    SubchannelStateListener[] stateListeners = new SubchannelStateListener[4];
    assertEquals(IDLE, loadBalancer.getConcludedConnectivityState());
      stateListener2 = stateListenerCaptor.getValue();
    return Arrays.asList(new Object[][] {
    assertThat(counts[0]).isWithin(7).of(75); // 100*12/16
    }
    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());
  @Test
    when(mockSubchannel1.getAllAddresses()).thenReturn(Lists.newArrayList(servers.get(0)));
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));
        new EquivalentAddressGroup(Arrays.asList(addr3))), enableHappyEyeballs);
    assertEquals(error, pickerCaptor.getValue().pickSubchannel(mockArgs).getStatus());
  public void happy_eyeballs_fail_then_trigger_connection_delay() {
    // Failing first connection attempt
    // Failing second connection attempt
    }
    // Creating first set of endpoints/addresses
    EquivalentAddressGroup eag1 = new EquivalentAddressGroup(
    public void updateBalancingState(ConnectivityState newState, SubchannelPicker newPicker) {
    inOrder.verify(mockHelper).updateBalancingState(eq(IDLE), pickerCaptor.capture());
    Status error = Status.UNAUTHENTICATED.withDescription("simulated failure");
import org.junit.Rule;
    inOrder.verify(mockSubchannel1).requestConnection();
    SocketAddress addr3 = new FakeSocketAddress("addr3");

