    verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
import io.grpc.LoadBalancer.SubchannelStateListener;
    final Queue<FakeSubchannel> subchannels = new ArrayDeque<>();
    }

    loadBalancer.acceptResolvedAddresses(
  @Mock // This LoadBalancer doesn't use any of the arg fields, as verified in tearDown().
    Status error = Status.NOT_FOUND.withDescription("nameResolutionError");
  private class BaseHelper extends Helper {
    loadBalancer.requestConnection();
    assertThat(counts[1]).isWithin(7).of(33);
    assertThat(args.getAddresses().get(1)).isEqualTo(servers.get(0));
import java.net.SocketAddress;

import io.grpc.SynchronizationContext;
  }


  }
  @Test
  private PickFirstLoadBalancer loadBalancer;
    inOrder.verify(mockHelper).updateBalancingState(eq(CONNECTING), any(SubchannelPicker.class));
    InOrder inOrder = inOrder(mockHelper);
    CreateSubchannelArgs args = createArgsCaptor.getValue();
        eq(TRANSIENT_FAILURE), any(SubchannelPicker.class));
 */
  public void pickAfterStateChangeAfterResolution() throws Exception {
    // Calling pickSubchannel() twice gave the same result
    // We should still see the same set of addresses.
  }
    verify(mockSubchannel).requestConnection();
import static org.mockito.Mockito.verifyNoMoreInteractions;
    public Subchannel createSubchannel(CreateSubchannelArgs args) {


    assertThat(args.getAddresses()).isEqualTo(servers);
    assertEquals(error, pickerCaptor.getValue().pickSubchannel(mockArgs).getStatus());
    public String toString() {
    assertEquals(error, pickResult.getStatus());
            .setLoadBalancingPolicyConfig(
      counts[eags.indexOf(subchannel.getAllAddresses().get(0))]++;
    }

import static org.mockito.ArgumentMatchers.eq;
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity)

  }
import static com.google.common.truth.Truth.assertThat;
    InOrder inOrder = inOrder(mockHelper, mockSubchannel);
    inOrder.verify(mockHelper).createSubchannel(createArgsCaptor.capture());

  public void pickAfterResolvedAndChanged() throws Exception {
    // Transition from TRANSIENT_ERROR to CONNECTING should also be ignored.
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity).build());
    InOrder inOrder = inOrder(mockHelper);

    verify(mockSubchannel).requestConnection();
    InOrder inOrder = inOrder(mockHelper);
      this.listener = listener;
  @Test
    inOrder.verify(mockHelper).refreshNameResolution();

    PickResult pickResult = pickerCaptor.getValue().pickSubchannel(mockArgs);
  @Captor
            .setLoadBalancingPolicyConfig(new PickFirstLoadBalancerConfig(false)).build());
  @Test

          .isSameInstanceAs(Status.OK);
    verify(mockSubchannel).start(any(SubchannelStateListener.class));
    loadBalancer.acceptResolvedAddresses(
  @Rule

    assertThat(counts[2]).isWithin(7).of(33);


import org.mockito.ArgumentCaptor;

    assertThat(args.getAddresses()).isEqualTo(servers);
  @Test
    private final Attributes attributes;
    verify(mockHelper).updateBalancingState(eq(IDLE), any(SubchannelPicker.class));
      servers.add(new EquivalentAddressGroup(addr));
    CreateSubchannelArgs args = createArgsCaptor.getValue();
    ConnectivityState state;
    pickResult = pickerCaptor.getValue().pickSubchannel(mockArgs);


    inOrder.verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    inOrder.verify(mockHelper).updateBalancingState(eq(IDLE), any(SubchannelPicker.class));
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    int[] counts = countAddressSelections(99, Arrays.asList(eag1, eag2, eag3));

      return null;

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        new FakeSocketAddress("server3"), Attributes.newBuilder().set(ATTR_WEIGHT, 1L).build());
    assertEquals(pickerCaptor.getValue().pickSubchannel(mockArgs),
  }
    PickFirstLeafLoadBalancer.weightedShuffling = !PickFirstLeafLoadBalancer.weightedShuffling;
import java.util.List;

  private List<SocketAddress> socketAddresses = Lists.newArrayList();

  @Captor
    inOrder.verify(mockHelper).refreshNameResolution();
    verify(mockSubchannel).requestConnection();
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity).build());
    }
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(READY));
import org.mockito.Mock;
    verify(mockSubchannel).requestConnection();
    inOrder.verify(mockHelper).createSubchannel(createArgsCaptor.capture());
import io.grpc.internal.PickFirstLoadBalancer.PickFirstLoadBalancerConfig;
    }
  }
    stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
  @Test
 *
import org.junit.Test;
    verifyNoMoreInteractions(mockArgs);
import io.grpc.Status;
import org.junit.Before;
    for (int i = 0; i < trials; i++) {
  private ArgumentCaptor<SubchannelStateListener> stateListenerCaptor;

    @Override
    verifyNoMoreInteractions(mockHelper);
    verify(mockSubchannel).start(stateListenerCaptor.capture());
  }

  }

          throw new AssertionError(e);
  @Captor
    @Override

    verifyNoMoreInteractions(mockHelper);
        public void uncaughtException(Thread t, Throwable e) {
    inOrder.verify(mockHelper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());

  @Mock
    loadBalancer.acceptResolvedAddresses(
import org.junit.Rule;
    public void shutdown() {
    EquivalentAddressGroup eag3 = new EquivalentAddressGroup(
  @After
  @Test
    loadBalancer.acceptResolvedAddresses(
    pickAfterResolved_shuffleImplicitUniform();
import io.grpc.Attributes;
      this.eags = Collections.unmodifiableList(eags);
    when(mockHelper.getSynchronizationContext()).thenReturn(syncContext);
      this.name = name;
      return attributes;
    EquivalentAddressGroup eag1 = new EquivalentAddressGroup(


    EquivalentAddressGroup eag2 = new EquivalentAddressGroup(
  private int[] countAddressSelections(int trials, List<EquivalentAddressGroup> eags) {
    assertEquals(null, pickResult.getSubchannel());
import org.mockito.junit.MockitoRule;
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity).build());
        Lists.newArrayList(new EquivalentAddressGroup(socketAddr));
    inOrder.verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
import static io.grpc.InternalEquivalentAddressGroup.ATTR_WEIGHT;

    assertThat(args.getAddresses()).isEqualTo(servers);
    PickFirstLeafLoadBalancer.weightedShuffling = !PickFirstLeafLoadBalancer.weightedShuffling;
      SocketAddress addr = new FakeSocketAddress("server" + i);
import static io.grpc.ConnectivityState.READY;
    }
  }
    assertEquals(pickerCaptor.getValue().pickSubchannel(mockArgs),
    verify(mockSubchannel).requestConnection();
    return counts;
    int[] counts = countAddressSelections(100, Arrays.asList(eag1, eag2, eag3));

      return "FakeSubchannel@" + hashCode() + "(" + eags + ")";
import java.util.ArrayDeque;
            .setLoadBalancingPolicyConfig(new PickFirstLoadBalancerConfig(true, 123L)).build());
      subchannels.add(subchannel);
  }
    int[] counts = new int[eags.size()];
    for (int i = 0; i < 3; i++) {
    assertNull(pickerCaptor.getValue().pickSubchannel(mockArgs).getSubchannel());
import static io.grpc.ConnectivityState.CONNECTING;
    public Attributes getAttributes() {
    EquivalentAddressGroup eag3 = new EquivalentAddressGroup(
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
    assertEquals(error, pickResult.getStatus());
  }

import static org.mockito.Mockito.never;
  private ArgumentCaptor<CreateSubchannelArgs> createArgsCaptor;

  private PickSubchannelArgs mockArgs;
        new FakeSocketAddress("server1"), Attributes.newBuilder().set(ATTR_WEIGHT, 12L).build());
      listener.onSubchannelState(ConnectivityStateInfo.forNonError(ConnectivityState.SHUTDOWN));
  @Test
    assertEquals(error2, pickResult.getStatus());
    when(mockHelper.getSynchronizationContext()).thenReturn(syncContext);

  private static class FakeSocketAddress extends SocketAddress {
      this.attributes = attributes;

import io.grpc.ConnectivityState;
    public SynchronizationContext getSynchronizationContext() {
    verifyNoMoreInteractions(mockHelper);

    assertEquals(pickerCaptor.getValue().pickSubchannel(mockArgs),
  @Before
    assertEquals(picker.pickSubchannel(mockArgs), picker.pickSubchannel(mockArgs));
    public String toString() {
  public void pickAfterResolutionAfterTransientValue() throws Exception {
    loadBalancer = new PickFirstLoadBalancer(mockHelper);

    EquivalentAddressGroup eag2 = new EquivalentAddressGroup(
    }
    @Override
  public void pickAfterResolved() throws Exception {
      this.state = newState;
        pickerCaptor.getValue().pickSubchannel(mockArgs));
    assertEquals(pickerCaptor.getValue().pickSubchannel(mockArgs),
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity).build());

import static org.mockito.Mockito.inOrder;

    inOrder.verify(mockHelper).createSubchannel(createArgsCaptor.capture());

  public void pickAfterResolved_shuffleImplicitUniform_oppositeWeightedShuffling() {
    }
import static org.junit.Assert.assertNull;
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity).build());
    verify(mockHelper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
    loadBalancer.acceptResolvedAddresses(
    verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
            .setAttributes(affinity)
  public void pickAfterResolvedAndUnchanged() throws Exception {
import static org.junit.Assert.assertSame;
    EquivalentAddressGroup eag2 = new EquivalentAddressGroup(new FakeSocketAddress("server2"));

    assertEquals(mockSubchannel, pickerCaptor.getValue().pickSubchannel(mockArgs).getSubchannel());
 * You may obtain a copy of the License at
  private static class FakeSubchannel extends Subchannel {
    EquivalentAddressGroup eag1 = new EquivalentAddressGroup(new FakeSocketAddress("server1"));
    // Calling pickSubchannel() twice gave the same result
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
    when(mockHelper.createSubchannel(any(CreateSubchannelArgs.class))).thenReturn(mockSubchannel);
    inOrder.verify(mockHelper).updateBalancingState(eq(IDLE), pickerCaptor.capture());
      return null;
    inOrder.verify(mockHelper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
            .build()))
    InOrder inOrder = inOrder(mockHelper, mockSubchannel);

    inOrder.verify(mockHelper).refreshNameResolution();
/*


    assertThat(counts[2]).isWithin(7).of(33);
    inOrder.verify(mockHelper).createSubchannel(createArgsCaptor.capture());
    verifyNoMoreInteractions(mockHelper);
    loadBalancer.acceptResolvedAddresses(
        new FakeSocketAddress("server1"), Attributes.newBuilder().set(ATTR_WEIGHT, 111L).build());
      return eags;
  @Test
    @Override
    verify(mockSubchannel, times(2)).requestConnection();
    loadBalancer.handleNameResolutionError(error2);
    public List<EquivalentAddressGroup> getAllAddresses() {
import org.junit.After;
    assertThat(args.getAddresses()).isEqualTo(servers);
    verify(mockSubchannel).start(stateListenerCaptor.capture());
    loadBalancer.acceptResolvedAddresses(
    // Updating the subchannel addresses is unnecessary, but doesn't hurt anything
import io.grpc.EquivalentAddressGroup;
        new FakeSocketAddress("server1"), Attributes.newBuilder().set(ATTR_WEIGHT, 12L).build());
    SocketAddress socketAddr = new FakeSocketAddress("newserver");
import java.util.Random;
  private static final Attributes.Key<String> FOO = Attributes.Key.create("foo");
    verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    public void updateBalancingState(ConnectivityState newState, SubchannelPicker newPicker) {
    @Override

    inOrder.verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
import org.junit.runner.RunWith;


    final String name;
    verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
  }
    verify(mockHelper).createSubchannel(createArgsCaptor.capture());
  public void pickAfterResolved_shuffleWeighted_noWeightedShuffling() {
      assertThat(helper.state).isEqualTo(READY);
    inOrder.verify(mockSubchannel).requestConnection();
    assertThat(counts[2]).isWithin(7).of(33);


import io.grpc.LoadBalancer.CreateSubchannelArgs;
import io.grpc.ManagedChannel;
    CreateSubchannelArgs args = createArgsCaptor.getValue();
    }

    loadBalancer.acceptResolvedAddresses(
  }
  private ArgumentCaptor<SubchannelPicker> pickerCaptor;
    @Override
    assertSame(mockSubchannel, pickerCaptor.getValue().pickSubchannel(mockArgs).getSubchannel());

    Status error = Status.UNAVAILABLE.withDescription("boom!");

    @Override
    assertThat(createArgsCaptor.getValue()).isNotNull();

import java.util.Queue;
      socketAddresses.add(addr);

      });
  public void tearDown() throws Exception {
    }
    assertEquals(null, pickResult.getSubchannel());
    assertThat(args.getAddresses()).isEqualTo(servers);
    public void refreshNameResolution() {
    // Because we use a fixed seed, the addresses should always be shuffled in this order.
    pickAfterResolved_shuffleExplicitUniform();
  public void nameResolutionError_emptyAddressList() throws Exception {
  }
  @Test
/** Unit test for {@link PickFirstLoadBalancer}. */
      new Thread.UncaughtExceptionHandler() {
    assertEquals(null, pickResult.getSubchannel());
      PickFirstLoadBalancer lb = new PickFirstLoadBalancer(helper);

    verify(mockSubchannel, never()).requestConnection();
            .setAddresses(eags)
    verifyNoMoreInteractions(mockHelper);
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(IDLE));

    inOrder.verify(mockHelper).updateBalancingState(eq(CONNECTING), any(SubchannelPicker.class));
  @Test
 *     http://www.apache.org/licenses/LICENSE-2.0

        ResolvedAddresses.newBuilder().setAddresses(newServers).setAttributes(affinity).build());
    inOrder.verify(mockHelper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity).build());
  public void pickAfterResolved_shuffleWeighted_weightedShuffling() {
  private Subchannel mockSubchannel;
    // Calling pickSubchannel() twice gave the same result
    assertThat(counts[2]).isWithin(7).of(6); // 100*1/16
  public void refreshNameResolutionAfterSubchannelConnectionBroken() {
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Captor
      this.picker = newPicker;
    assertThat(args.getAddresses().get(0)).isEqualTo(servers.get(1));
    assertThat(pickResult.getStatus().getDescription()).contains("returned no usable address");
    assertThat(args.getAddresses().get(2)).isEqualTo(servers.get(2));
    // But a subsequent IDLE update should be ignored and the LB state not updated. Additionally,
  @Test
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity).build());
  }
import com.google.common.collect.Lists;
      Subchannel subchannel = helper.picker.pickSubchannel(mockArgs).getSubchannel();
  public void requestConnection() {
    assertThat(pickerCaptor.getValue().pickSubchannel(mockArgs).hasResult()).isFalse();
      FakeSubchannel subchannel = new FakeSubchannel(args.getAddresses(), args.getAttributes());
    verify(mockSubchannel, never()).requestConnection();
    @Override
    @Override
    assertThat(args.getAddresses()).isEqualTo(servers);
  }
    CreateSubchannelArgs args = createArgsCaptor.getValue();
  @Test
    verify(mockSubchannel, times(2)).requestConnection();
  }
    verifyNoMoreInteractions(mockHelper);
    inOrder.verify(mockSubchannel).start(stateListenerCaptor.capture());
    verify(mockSubchannel).start(any(SubchannelStateListener.class));
 * distributed under the License is distributed on an "AS IS" BASIS,
    }
    reset(mockHelper);
    inOrder.verify(mockHelper)
    assertThat(pickResult.getStatus().getCode()).isEqualTo(Code.UNAVAILABLE);
    public void updateBalancingState(ConnectivityState newState, SubchannelPicker newPicker) {
  public void requestConnectionPicker() throws Exception {
    verify(mockHelper).updateBalancingState(connectivityStateCaptor.capture(),
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
    assertThat(pickerCaptor.getValue().pickSubchannel(mockArgs).hasResult()).isFalse();
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
  }
    verify(mockSubchannel).requestConnection();

    }
    assertThat(counts[1]).isWithin(7).of(19); // 100*3/16
    verify(mockSubchannel).updateAddresses(ArgumentMatchers.<EquivalentAddressGroup>anyList());
    verify(mockSubchannel, never()).requestConnection();
 * Unless required by applicable law or agreed to in writing, software
        pickerCaptor.getValue().pickSubchannel(mockArgs));
    assertEquals(error, pickerCaptor.getValue().pickSubchannel(mockArgs).getStatus());
    private SubchannelStateListener listener;
      return subchannel;
    assertThat(args.getAddresses()).isEqualTo(servers);
    @Override
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));
    }
                new PickFirstLoadBalancerConfig(true, random.nextLong()))
    verify(mockSubchannel).start(stateListenerCaptor.capture());
    int[] counts = countAddressSelections(99, Arrays.asList(eag1, eag2, eag3));
        new FakeSocketAddress("server2"), Attributes.newBuilder().set(ATTR_WEIGHT, 3L).build());

    inOrder.verify(mockHelper).refreshNameResolution();

      RecordingHelper helper = new RecordingHelper();
        pickerCaptor.capture());
    verifyNoMoreInteractions(mockSubchannel);
  }
    inOrder.verify(mockHelper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
import static org.mockito.ArgumentMatchers.isA;
    }
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
    Status error2 = Status.NOT_FOUND.withDescription("nameResolutionError2");

  private final SynchronizationContext syncContext = new SynchronizationContext(
    // An error has happened.
    public FakeSubchannel(List<EquivalentAddressGroup> eags, Attributes attributes) {
    verifyNoMoreInteractions(mockHelper);

    stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(Status.UNAVAILABLE));
  }

        new FakeSocketAddress("server3"), Attributes.newBuilder().set(ATTR_WEIGHT, 1L).build());
  public void pickAfterResolved_shuffleExplicitUniform_oppositeWeightedShuffling() {
  public final MockitoRule mocks = MockitoJUnit.rule();

  @Mock
    PickFirstLeafLoadBalancer.weightedShuffling = true;
    @Override
    private List<EquivalentAddressGroup> eags;
  public void setUp() {
}
    assertThat(counts[0]).isWithin(7).of(75); // 100*12/16
import io.grpc.LoadBalancer.Helper;

  public void pickAfterResolved_noShuffle() throws Exception {
import java.util.Arrays;
    CreateSubchannelArgs args = createArgsCaptor.getValue();

    verifyNoMoreInteractions(mockHelper);
    EquivalentAddressGroup eag3 = new EquivalentAddressGroup(

    Status error = Status.UNAVAILABLE.withDescription("boom!");



import static org.junit.Assert.assertEquals;
 * you may not use this file except in compliance with the License.

    verifyNoMoreInteractions(mockHelper);
    stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
    loadBalancer.handleNameResolutionError(error);
    pickAfterResolved_shuffle();
    inOrder.verify(mockHelper).updateBalancingState(
    inOrder.verify(mockHelper).createSubchannel(createArgsCaptor.capture());
  public void nameResolutionErrorWithStateChanges() throws Exception {
  private ArgumentCaptor<ConnectivityState> connectivityStateCaptor;
    List<EquivalentAddressGroup> newServers =
  @Test

    inOrder.verify(mockSubchannel).requestConnection();
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity).build());
import io.grpc.LoadBalancer.PickResult;
    verifyNoMoreInteractions(mockHelper);
    assertThat(args.getAddresses()).isEqualTo(servers);
  }
      helper.subchannels.remove().listener.onSubchannelState(
      assertThat(lb.acceptResolvedAddresses(ResolvedAddresses.newBuilder()


  }
  private boolean originalWeightedShuffling;
    loadBalancer.acceptResolvedAddresses(
import static org.mockito.Mockito.when;
    verify(mockSubchannel).requestConnection();
      return syncContext;
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity).build());

import static io.grpc.ConnectivityState.TRANSIENT_FAILURE;
    verify(mockSubchannel, never()).requestConnection();
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(IDLE));

    inOrder.verify(mockSubchannel).requestConnection();
    assertEquals(error, pickerCaptor.getValue().pickSubchannel(mockArgs).getStatus());
  class RecordingHelper extends BaseHelper {

    inOrder.verify(mockSubchannel).start(stateListenerCaptor.capture());
import static io.grpc.ConnectivityState.IDLE;


    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(CONNECTING));

import org.mockito.Captor;
import io.grpc.LoadBalancer.ResolvedAddresses;
    loadBalancer.handleNameResolutionError(Status.NOT_FOUND.withDescription("nameResolutionError"));

    int[] counts = countAddressSelections(100, Arrays.asList(eag1, eag2, eag3));



  }
import org.junit.runners.JUnit4;
      // noop
    public void requestConnection() {
    public String getAuthority() {
    assertThat(pickResult.getSubchannel()).isNull();
  }

      lb.shutdown();
    inOrder.verify(mockHelper).updateBalancingState(eq(IDLE), pickerCaptor.capture());
    verifyNoMoreInteractions(mockHelper);
    InOrder inOrder = inOrder(mockHelper, mockSubchannel);
    verify(mockHelper).createSubchannel(any(CreateSubchannelArgs.class));
    verify(mockHelper, atLeast(0)).getSynchronizationContext();  // Don't care
    assertThat(counts[0]).isWithin(7).of(33);
    verify(mockHelper).createSubchannel(createArgsCaptor.capture());

    when(mockHelper.getSynchronizationContext()).thenReturn(syncContext);
    CreateSubchannelArgs args = createArgsCaptor.getValue();
    servers.clear();
    verify(mockHelper).createSubchannel(createArgsCaptor.capture());
    SubchannelStateListener stateListener = stateListenerCaptor.getValue();
    EquivalentAddressGroup eag1 = new EquivalentAddressGroup(
    assertThat(pickerCaptor.getValue().pickSubchannel(mockArgs).hasResult()).isFalse();
    }
  @Test
  @Test
  public void pickAfterResolved_shuffle_oppositeWeightedShuffling() throws Exception {
    verify(mockSubchannel).updateAddresses(eq(servers));
        new FakeSocketAddress("server3"), Attributes.newBuilder().set(ATTR_WEIGHT, 111L).build());
    PickResult pickResult = pickerCaptor.getValue().pickSubchannel(mockArgs);
    assertThat(counts[0]).isWithin(7).of(33);
    when(mockSubchannel.getAllAddresses()).thenThrow(new UnsupportedOperationException());
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(IDLE));
    Random random = new Random(1);
    loadBalancer.handleNameResolutionError(error);
          ConnectivityStateInfo.forNonError(READY));
  @Test
        new FakeSocketAddress("server2"), Attributes.newBuilder().set(ATTR_WEIGHT, 111L).build());
import io.grpc.LoadBalancer.SubchannelPicker;
        new FakeSocketAddress("server2"), Attributes.newBuilder().set(ATTR_WEIGHT, 3L).build());
  /** Returns int[index_of_eag] array with number of times each eag was selected. */

import static org.mockito.Mockito.times;
    loadBalancer.acceptResolvedAddresses(
import io.grpc.LoadBalancer.PickSubchannelArgs;
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(IDLE));
    verify(mockHelper)
    @Override
import static org.mockito.Mockito.reset;
import java.util.Collections;
  @Test

    // Simulate receiving go-away so the subchannel transit to IDLE.

        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity).build());
        }
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity).build());
    loadBalancer.acceptResolvedAddresses(
import io.grpc.LoadBalancer.Subchannel;
    loadBalancer.acceptResolvedAddresses(
import static org.mockito.Mockito.atLeast;
  }
  private List<EquivalentAddressGroup> servers = Lists.newArrayList();
    verify(mockHelper).createSubchannel(createArgsCaptor.capture());
import static org.mockito.Mockito.verify;
      return "FakeSocketAddress-" + name;
    SubchannelPicker picker;
  }
    EquivalentAddressGroup eag1 = new EquivalentAddressGroup(
    assertEquals(error, pickerCaptor.getValue().pickSubchannel(mockArgs).getStatus());
    inOrder.verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());
    loadBalancer.acceptResolvedAddresses(
    loadBalancer.acceptResolvedAddresses(
  @Test
  }
    assertEquals(Status.OK, pickerCaptor.getValue().pickSubchannel(mockArgs).getStatus());
    verify(mockHelper).createSubchannel(createArgsCaptor.capture());
 *
    inOrder.verify(mockHelper).refreshNameResolution();
package io.grpc.internal;
    verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
        pickerCaptor.getValue().pickSubchannel(mockArgs));
    @Override
    }

    verifyNoMoreInteractions(mockSubchannel);
import io.grpc.ConnectivityStateInfo;

    assertThat(counts[1]).isWithin(7).of(33);
    SubchannelPicker picker = pickerCaptor.getValue();
        pickerCaptor.getValue().pickSubchannel(mockArgs));

      // ignore
    FakeSocketAddress(String name) {
    @Override

    inOrder.verify(mockSubchannel).updateAddresses(eq(newServers));
    PickResult pickResult = pickerCaptor.getValue().pickSubchannel(mockArgs);
    PickFirstLeafLoadBalancer.weightedShuffling = originalWeightedShuffling;
    CreateSubchannelArgs args = createArgsCaptor.getValue();
  @Test
import io.grpc.Status.Code;

        .updateBalancingState(any(ConnectivityState.class), any(SubchannelPicker.class));
    verify(mockSubchannel).requestConnection();
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity).build());
  private Attributes affinity = Attributes.newBuilder().set(FOO, "bar").build();
    CreateSubchannelArgs args = createArgsCaptor.getValue();
    inOrder.verify(mockHelper).refreshNameResolution();
    loadBalancer.requestConnection();
public class PickFirstLoadBalancerTest {
    EquivalentAddressGroup eag2 = new EquivalentAddressGroup(
    verifyNoMoreInteractions(mockHelper, mockSubchannel);


    public ManagedChannel createOobChannel(EquivalentAddressGroup eag, String authority) {
  public void pickAfterResolved_shuffleExplicitUniform() {
 *

    // But the picker calls requestConnection() only once
    }
    assertThat(pickerCaptor.getValue().pickSubchannel(mockArgs).hasResult()).isFalse();
        .updateBalancingState(isA(ConnectivityState.class), isA(SubchannelPicker.class));
    verify(mockSubchannel, times(2)).requestConnection();
 * Copyright 2016 The gRPC Authors

  @Test
    inOrder.verify(mockHelper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
  public void nameResolutionSuccessAfterError() throws Exception {

    stateListener.onSubchannelState(ConnectivityStateInfo.forTransientFailure(error));
    CreateSubchannelArgs args = createArgsCaptor.getValue();
    inOrder.verify(mockHelper).refreshNameResolution();

  @Test

    verify(mockSubchannel).requestConnection();
import org.mockito.junit.MockitoJUnit;
  public void nameResolutionError() throws Exception {
        @Override
    verifyNoMoreInteractions(mockHelper);
    assertEquals(error, pickerCaptor.getValue().pickSubchannel(mockArgs).getStatus());
import org.mockito.ArgumentMatchers;
    assertThat(args.getAttributes()).isEqualTo(Attributes.EMPTY);
import org.mockito.InOrder;
  private Helper mockHelper;
  public void pickAfterResolved_shuffleImplicitUniform() {

    verify(mockSubchannel).start(stateListenerCaptor.capture());
  }
 * limitations under the License.
    stateListener.onSubchannelState(ConnectivityStateInfo.forNonError(IDLE));
@RunWith(JUnit4.class)
    }
    PickFirstLeafLoadBalancer.weightedShuffling = !PickFirstLeafLoadBalancer.weightedShuffling;


    EquivalentAddressGroup eag3 = new EquivalentAddressGroup(new FakeSocketAddress("server3"));
    originalWeightedShuffling = PickFirstLeafLoadBalancer.weightedShuffling;
    reset(mockHelper);


    }

    assertThat(args.getAddresses()).containsExactlyElementsIn(servers);
    InOrder inOrder = inOrder(mockHelper);

    public void start(SubchannelStateListener listener) {
    public void updateAddresses(List<EquivalentAddressGroup> addrs) {
    // a request for a new connection should be made keep the subchannel trying to connect.
import static org.mockito.ArgumentMatchers.any;
    // Calling pickSubchannel() twice gave the same result


    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());
 * See the License for the specific language governing permissions and
    Status error = Status.UNAUTHENTICATED.withDescription("permission denied");
    Status error = Status.NOT_FOUND.withDescription("nameResolutionError");
  public void pickAfterResolved_shuffle() throws Exception {
    @Override
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity)
      this.eags = Collections.unmodifiableList(addrs);
    PickFirstLeafLoadBalancer.weightedShuffling = false;

    assertThat(counts[1]).isWithin(7).of(33);
    loadBalancer.acceptResolvedAddresses(
    assertThat(counts[0]).isWithin(7).of(33);
    }
