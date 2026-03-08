    assertEquals(readySubchannel, pickResult2.getSubchannel());
import static io.grpc.LoadBalancerMatchers.pickerReturns;
    if (PickFirstLoadBalancerProvider.isEnabledNewPickFirst()) {

    assertThat(getList(picker)).containsExactly(removedSubchannel, oldSubchannel);
    Status error = Status.NOT_FOUND.withDescription("nameResolutionError");
import com.google.common.collect.Lists;
  private void deliverSubchannelState(Subchannel subchannel, ConnectivityStateInfo newState) {
    LoadBalancer.PickResult pickResult = pickerCaptor.getValue().pickSubchannel(mockArgs);
    ChildLbState child1 = iterator.next();
      verify(sc, times(2)).requestConnection();

            .build());
 *

    FakeSocketAddress removedAddr = new FakeSocketAddress("removed");
    inOrder.verify(helper).updateBalancingState(eq(READY), isA(ReadyPicker.class));
  @Captor
    verify(sc2, times(2)).requestConnection();
import java.util.Iterator;
    loadBalancer.setResolvingAddresses(false);
  }
  public void nameResolutionErrorWithActiveChannels() throws Exception {
    AbstractTestHelper.verifyNoMoreMeaningfulInteractions(helper);
    }
    // is to tell all of the children that there was a nameResolutionError.  This seems to me to
    // At this point it should use a ReadyPicker with newConfig
  }
import org.junit.Rule;
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
    assertEquals(readySubchannel, pickResult.getSubchannel());
  @Test
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(Attributes.EMPTY)

  public void nameResolutionErrorWithNoChannels() throws Exception {
  public void setUp() {

    verifyNoMoreInteractions(mockArgs);
      deliverSubchannelState(sc, ConnectivityStateInfo.forNonError(SHUTDOWN));
import static org.junit.Assert.assertEquals;
import io.grpc.xds.LeastRequestLoadBalancer.ReadyPicker;
    SubchannelStateListener removedListener =
  @After
    assertEquals(READY, stateIterator.next());
  }

            .build());
    int choiceCount = 2;
            .build());
        ResolvedAddresses.newBuilder()
            .build());
import io.grpc.LoadBalancer.Helper;
    EquivalentAddressGroup oldEag1 = new EquivalentAddressGroup(oldAddr);
    assertThat(pickResult2.getSubchannel()).isEqualTo(getSubchannel(servers.get(2)));
      verify(subchannel).requestConnection();
    verify(helper, times(2))

            .build()).isOk())
import io.grpc.LoadBalancer.Subchannel;
    verify(helper, times(2))
    }


      Status error = Status.UNKNOWN.withDescription("connection broken");

    pickerCaptor.getValue().pickSubchannel(mockArgs);
    deliverSubchannelState(subchannel, ConnectivityStateInfo.forNonError(READY));
import java.util.Collections;
    Status status = picker.pickSubchannel(mockArgs).getStatus();
        .updateBalancingState(stateCaptor.capture(), pickerCaptor.capture());
    final LeastRequestConfig newConfig = new LeastRequestConfig(6);
    deliverSubchannelState(sc1, ConnectivityStateInfo.forNonError(READY));
      assertThat(childLbState.getCurrentState()).isEqualTo(TRANSIENT_FAILURE);
  }
  @Test
    ClientStreamTracer streamTracer1 =
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
      return subchannels;


  }
          .updateBalancingState(eq(CONNECTING), pickerReturns(PickResult.withNoResult()));
        .updateBalancingState(stateCaptor.capture(), pickerCaptor.capture());

    Iterator<Subchannel> subchannelIterator = subchannels.values().iterator();
  @Test
    assertEquals(3, loadBalancer.getChildLbStates().size());
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(Attributes.EMPTY)
    assertThat(getStatusString(pickerCaptor.getValue()))
@RunWith(JUnit4.class)
    ReadyPicker ready6 = new ReadyPicker(Arrays.asList(child2, child1), 8, mockRandom);
    EquivalentAddressGroup newEag = new EquivalentAddressGroup(
    }
import com.google.common.collect.Maps;


  }
  }


        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(Attributes.EMPTY)
      // ready picker list must be non-empty
    }
        .updateBalancingState(stateCaptor.capture(), pickerCaptor.capture());
    Status addressesAcceptanceStatus = loadBalancer.acceptResolvedAddresses(
        childLbStates.stream().map(ChildLbState::getCurrentPicker).toArray());
    Status addressesAcceptanceStatus = loadBalancer.acceptResolvedAddresses(
    assertFalse(ready5.equals(ready6));
import io.grpc.xds.LeastRequestLoadBalancer.LeastRequestLbState;
import static org.mockito.Mockito.times;
}
    verify(helper, times(2))
      new ReadyPicker(Collections.emptyList(), 2, mockRandom);
    inOrder.verify(helper)
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
      deliverSubchannelState(sc, ConnectivityStateInfo.forNonError(CONNECTING));
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(Attributes.EMPTY)
      return ((ReadyPicker) picker).getChildPickers().stream()
  }
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
    InOrder inOrder = inOrder(helper);
    Iterator<SubchannelPicker> pickers = pickerCaptor.getAllValues().iterator();
    if (status == null) {
    // This simulates sending the actual RPC on the picked channel
            .build());
    }
package io.grpc.xds;
    // This time with Attributes
import java.util.ArrayList;
 * You may obtain a copy of the License at
    assertThat(getList(pickers.next())).containsExactly(sc1, sc2, sc3);
    inOrder.verify(helper).updateBalancingState(eq(READY), pickerCaptor.capture());
    return subchannels.get(Collections.singletonList(removedEag));

    loadBalancer.setResolvingAddresses(true);
        .updateBalancingState(eq(CONNECTING), pickerReturns(PickResult.withNoResult()));

    // make more sense, just ignore a bad update.
 * See the License for the specific language governing permissions and
import java.util.List;
  public void readyPicker_emptyList() {
    when(mockRandom.nextInt(childLbStates.size())).thenReturn(0, 2);

      // back to the subchannel state listener.

    assertThat(childLbState.getCurrentState()).isEqualTo(TRANSIENT_FAILURE);
    loadBalancer.acceptResolvedAddresses(
    assertEquals(Status.OK.getCode(), pickResult.getStatus().getCode());
    verify(mockRandom, times(choiceCount * 3)).nextInt(childLbStates.size());
    addressesAcceptanceStatus = loadBalancer.acceptResolvedAddresses(

    when(mockRandom.nextInt(childLbStates.size())).thenReturn(1, 1);
import io.grpc.LoadBalancer.SubchannelStateListener;

import io.grpc.ConnectivityState;

    deliverSubchannelState(oldSubchannel, ConnectivityStateInfo.forNonError(READY));


  private String getStatusString(SubchannelPicker picker) {
  }
    assertEquals(CONNECTING, stateCaptor.getAllValues().get(0));
import static org.mockito.AdditionalAnswers.delegatesTo;
    assertThat(getList(pickerCaptor.getValue())).containsExactly(readySubchannel);
import org.junit.Before;
    // Capture the active ReadyPicker once all subchannels are READY
        .isEqualTo(PickResult.withNoResult());

import org.junit.runner.RunWith;



    // Make random return 0, then 2 for the sample indexes.
            .newClientStreamTracer(StreamInfo.newBuilder().build(), new Metadata());
  }
      verify(sc).shutdown();
    pickerCaptor.getValue().pickSubchannel(mockArgs);
  private static final Attributes.Key<String> MAJOR_KEY = Attributes.Key.create("major-key");
    inOrder.verifyNoMoreInteractions();
        .updateBalancingState(eq(CONNECTING), pickerReturns(PickResult.withNoResult()));
    inOrder.verify(helper)
      if (childPickers == null || childPickers.isEmpty()) {
    verify(helper, times(3)).createSubchannel(any(CreateSubchannelArgs.class));
    deliverSubchannelState(readySubchannel, ConnectivityStateInfo.forNonError(READY));
    verify(mockRandom, times(choiceCount * 2)).nextInt(1);
    final String name;

import io.grpc.ClientStreamTracer;
    removedListener.onSubchannelState(ConnectivityStateInfo.forNonError(SHUTDOWN));
  public void ignoreShutdownSubchannelStateChange() {
    assertThat(pickers.hasNext()).isFalse();
      inOrder.verify(helper)
    deliverSubchannelState(subchannel, ConnectivityStateInfo.forNonError(IDLE));
    verify(helper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
      inOrder.verify(helper).refreshNameResolution();
    inOrder.verify(helper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
      Subchannel sc = getSubchannel(servers.get(i));
import static org.mockito.Mockito.never;
      return "FakeSocketAddress-" + name;

  @Test
  @Test

        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity)
        .updateBalancingState(any(ConnectivityState.class), pickerCaptor.capture());
    PickResult pickResult2 = picker.pickSubchannel(mockArgs);
      return "";
  public void stayTransientFailureUntilReady() {
import io.grpc.LoadBalancer.CreateSubchannelArgs;
    Status error = Status.UNKNOWN.withDescription("¯\\_(ツ)_//¯");

          .collect(Collectors.toList());
import java.util.stream.Collectors;
    }
    verify(removedSubchannel, times(1)).requestConnection();
    // At this point it should use a ReadyPicker with oldConfig and 1 ready subchannel
import io.grpc.LoadBalancer.PickResult;

    loadBalancer = new LeastRequestLoadBalancer(helper, mockRandom);
    for (Subchannel sc : subchannels.values()) {

    verify(helper, times(4))
import io.grpc.ConnectivityStateInfo;
  private Subchannel getSubchannel(EquivalentAddressGroup removedEag) {

    List<ChildLbState> childLbStates = Lists.newArrayList(loadBalancer.getChildLbStates());

  @Test

    verify(helper, times(3)).createSubchannel(any(CreateSubchannelArgs.class));
  @Captor
    Status addressesAcceptanceStatus = loadBalancer.acceptResolvedAddresses(
import io.grpc.LoadBalancer.FixedResultPicker;
        .isEqualTo(PickResult.withNoResult());
  public void emptyAddresses() {
  @Test
    deliverSubchannelState(removedSubchannel, ConnectivityStateInfo.forNonError(READY));
    streamTracer1.streamCreated(Attributes.EMPTY, new Metadata());
      inOrder.verify(helper).updateBalancingState(eq(READY), isA(ReadyPicker.class));
import org.junit.Test;
import static org.junit.Assert.assertNull;
import java.net.SocketAddress;
  }
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(Attributes.EMPTY)
        .updateBalancingState(any(ConnectivityState.class), pickerCaptor.capture());
    verify(mockRandom, times(choiceCount)).nextInt(1);
    assertThat(childLbState.getCurrentState()).isEqualTo(TRANSIENT_FAILURE);
import static org.mockito.Mockito.when;
  // Old PF and new PF reverse calling order of updateBlaancingState and refreshNameResolution
            .setLoadBalancingPolicyConfig(new LeastRequestConfig(choiceCount))

    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
    }
    assertThat(getList(pickerCaptor.getValue())).containsExactly(oldSubchannel, newSubchannel);
    try {
/** Unit test for {@link LeastRequestLoadBalancer}. */
      verify(subchannel, never()).shutdown();
    }
  private final List<EquivalentAddressGroup> servers = Lists.newArrayList();
    Attributes.Key<String> key = Attributes.Key.create("check-that-it-is-propagated");
    if (picker == null) {
      inOrder.verify(helper).refreshNameResolution();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    Status addressesAcceptanceStatus = loadBalancer.acceptResolvedAddresses(
    }
    inOrder.verifyNoMoreInteractions();
import java.util.Arrays;

import static io.grpc.ConnectivityState.TRANSIENT_FAILURE;
    return status.toString();
    }
    assertNull(pickResult.getSubchannel());
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
    assertEquals(READY, stateCaptor.getAllValues().get(1));
      this.name = name;
    verify(newSubchannel, times(1)).requestConnection();
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
    Iterator<ConnectivityState> stateIterator = stateCaptor.getAllValues().iterator();

      // Simulate receiving go-away so READY subchannels transit to IDLE.
    assertEquals(CONNECTING, stateIterator.next());

    assertThat(pickers.next().pickSubchannel(mockArgs))
    List<EquivalentAddressGroup> latestServers = Lists.newArrayList(oldEag2, newEag);
  }


    AbstractTestHelper.verifyNoMoreMeaningfulInteractions(helper);
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
      deliverSubchannelState(sc, ConnectivityStateInfo.forNonError(IDLE));
import static org.junit.Assert.assertTrue;
  }
    assertEquals(READY, stateIterator.next());

 * limitations under the License.
import static com.google.common.truth.Truth.assertThat;

      verify(sc).requestConnection();
  @Test
    inOrder.verify(helper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
    inOrder.verify(helper)
import static org.mockito.Mockito.atLeast;
    AbstractTestHelper.verifyNoMoreMeaningfulInteractions(helper);
  public void pickAfterResolvedUpdatedHosts() throws Exception {
import java.util.Map;
    assertEquals(READY, stateIterator.next());
  private ArgumentCaptor<SubchannelPicker> pickerCaptor;
    Status addressesAcceptanceStatus = loadBalancer.acceptResolvedAddresses(

        pickResult1.getStreamTracerFactory()
    InOrder inOrder = inOrder(helper);

    assertEquals(READY, stateIterator.next());
    verifyNoMoreInteractions(helper);
    deliverSubchannelState(readySubchannel, ConnectivityStateInfo.forNonError(READY));
    InOrder inOrder = inOrder(helper);
import org.mockito.ArgumentCaptor;
    PickResult pickResult3 = picker.pickSubchannel(mockArgs);
    Status addressesAcceptanceStatus = loadBalancer.acceptResolvedAddresses(
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
    }
    ReadyPicker ready1 = new ReadyPicker(Arrays.asList(child1, child2), 2, mockRandom);
    @Override
  @Before
    inOrder.verify(helper, atLeast(0)).refreshNameResolution();
import org.mockito.Captor;
    assertEquals(READY, stateIterator.next());
            .setLoadBalancingPolicyConfig(newConfig).build());
    final Subchannel readySubchannel = subchannels.values().iterator().next();
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(Attributes.EMPTY)
    verify(sc1, times(1)).requestConnection();
    InOrder inOrder = inOrder(helper);

import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.junit.Assert.assertFalse;
    InOrder inOrder = inOrder(helper);

    for (Subchannel sc : savedSubchannels) {
    // Simulate state transitions for each subchannel individually.
            .build());
import io.grpc.util.MultiChildLoadBalancer.ChildLbState;
import static io.grpc.ConnectivityState.IDLE;
    for (Subchannel subchannel : subchannels.values()) {
    Status addressesAcceptanceStatus = loadBalancer.acceptResolvedAddresses(
      return "";
    verify(mockRandom, times(oldConfig.choiceCount + newConfig.choiceCount)).nextInt(1);
    assertThat(getList(pickers.next())).containsExactly(sc1);
    loadBalancer.shutdown();

            .build());
    // Make sure all inFlight counters have started at 0
  public void refreshNameResolutionWhenSubchannelConnectionBroken() {
    // For the second pick it should pick the one with lower inFlight.
    when(mockRandom.nextInt(childLbStates.size())).thenReturn(0, 2);
import org.mockito.Mock;
  private final Map<List<EquivalentAddressGroup>, Subchannel> subchannels = Maps.newLinkedHashMap();
  public void pickAfterConfigChange() {

    assertThat(pickResult1.getSubchannel()).isEqualTo(getSubchannel(servers.get(0)));
  private LeastRequestLoadBalancer loadBalancer;

    deliverSubchannelState(readySubchannel, ConnectivityStateInfo.forNonError(READY));
    refreshInvokedAndUpdateBS(inOrder, CONNECTING);

import org.junit.After;
    // TODO This test assumes that existing subchannels are left unchanged while the logic we have
  private static class FakeSocketAddress extends SocketAddress {
      SocketAddress addr = new FakeSocketAddress("server" + i);
  @Captor

    // The IDLE subchannel is dropped from the picker, but a reconnection is requested
    for (int i = 0; i < 3; i++) {
    streamTracer1.streamClosed(Status.OK);
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity).build());
    verify(helper, times(6))
    assertThat(childLbState.getCurrentPicker().toString()).contains(error.toString());
  }
    verify(oldSubchannel, times(1)).updateAddresses(Arrays.asList(oldEag2));
    inOrder.verify(helper, times(2)).updateBalancingState(eq(READY), pickerCaptor.capture());
    } catch (IllegalArgumentException expected) {
        oldAddr, Attributes.newBuilder().set(key, "oldattr").build());
import io.grpc.internal.PickFirstLoadBalancerProvider;
      fail();
    assertThat(pickerCaptor.getValue()).isInstanceOf(ReadyPicker.class);
    assertEquals(error, pickResult.getStatus());
    assertEquals(1, ((LeastRequestLbState) childLbStates.get(0)).getActiveRequests());
    FixedResultPicker empty1 = new FixedResultPicker(PickResult.withNoResult());
    if (picker instanceof ReadyPicker) {
    }
    assertFalse(ready1.equals(empty1));
    verify(helper, times(3)).createSubchannel(any(CreateSubchannelArgs.class));
    assertTrue(empty1.equals(empty2));
import io.grpc.xds.LeastRequestLoadBalancer.LeastRequestConfig;
 * you may not use this file except in compliance with the License.


      deliverSubchannelState(sc, ConnectivityStateInfo.forNonError(CONNECTING));
import org.mockito.junit.MockitoJUnit;
    }
    deliverSubchannelState(subchannel, ConnectivityStateInfo.forNonError(READY));
    assertThat(capturedAddrs).containsAtLeastElementsIn(subchannels.keySet());
      picker = childPickers.get(0);
    verify(mockRandom, times(choiceCount * 2)).nextInt(childLbStates.size());
      capturedAddrs.add(arg.getAddresses());


    assertTrue(ready4.equals(ready5));
      ChildLbState childLbState = children.get(i);

import static org.mockito.Mockito.mock;

    verify(mockRandom, times(oldConfig.choiceCount)).nextInt(1);
  public void pickAfterStateChange() throws Exception {
    Subchannel subchannel = getSubchannel(servers.get(0));
    assertThat(pickerCaptor.getValue()).isInstanceOf(ReadyPicker.class);
    ChildLbState child2 = iterator.next();
    addressesAcceptanceStatus = loadBalancer.acceptResolvedAddresses(
          ((LeastRequestLbState) childLbStates.get(i)).getActiveRequests());
    Subchannel sc3 = subchannelIterator.next();
    verify(helper, atLeast(loadBalancer.getChildLbStates().size())).refreshNameResolution();
    Subchannel newSubchannel = getSubchannel(newEag);
    Status addressesAcceptanceStatus = loadBalancer.acceptResolvedAddresses(
    final Subchannel readySubchannel = subchannels.values().iterator().next();
    Status addressesAcceptanceStatus = loadBalancer.acceptResolvedAddresses(
  public void tearDown() throws Exception {

    @Override
    loadBalancer.setResolvingAddresses(false);
    assertThat(getList(pickers.next())).containsExactly(sc1, sc3);
    List<EquivalentAddressGroup> currentServers = Lists.newArrayList(removedEag, oldEag1);
    AbstractTestHelper.verifyNoMoreMeaningfulInteractions(helper);

    List<Subchannel> savedSubchannels = new ArrayList<>(subchannels.values());
      assertEquals("counter for child " + i, 0,
    AbstractTestHelper.verifyNoMoreMeaningfulInteractions(helper);
    inOrder.verify(helper).refreshNameResolution();
  private void refreshInvokedAndUpdateBS(InOrder inOrder, ConnectivityState state) {

    }
    assertThat(loadBalancer.acceptResolvedAddresses(
import org.junit.runners.JUnit4;
    // For the third pick we unavoidably pick subchannel with index 1.
  public void pickerLeastRequest() throws Exception {
    assertThat(pickResult3.getSubchannel()).isEqualTo(getSubchannel(servers.get(1)));

import io.grpc.LoadBalancer;

    Subchannel sc2 = subchannelIterator.next();
    AbstractTestHelper.verifyNoMoreMeaningfulInteractions(helper);
    assertThat(picker.getChildPickers()).containsExactlyElementsIn(

    deliverSubchannelState(newSubchannel, ConnectivityStateInfo.forNonError(READY));
        ResolvedAddresses.newBuilder().setAddresses(currentServers).setAttributes(affinity)
    // The picker is incrementally updated as subchannels become READY
        .contains("Status{code=UNKNOWN, description=connection broken");
  }
import static io.grpc.ConnectivityState.READY;

  private final Attributes affinity =
  }
    assertThat(getList(pickers.next())).containsExactly(sc1, sc2);
import org.mockito.junit.MockitoRule;
        .updateBalancingState(any(ConnectivityState.class), pickerCaptor.capture());

public class LeastRequestLoadBalancerTest {

      servers.add(eag);
  public void subchannelStateIsolation() throws Exception {
 * Licensed under the Apache License, Version 2.0 (the "License");
import static org.mockito.Mockito.inOrder;
      Attributes.newBuilder().set(MAJOR_KEY, "I got the keys").build();
    Subchannel sc1 = subchannelIterator.next();
    ReadyPicker ready4 = new ReadyPicker(Arrays.asList(child1, child2), 2, mockRandom);
import io.grpc.LoadBalancer.SubchannelPicker;
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
    // The failing subchannel is dropped from the picker, with no requested reconnect
      deliverSubchannelState(sc, ConnectivityStateInfo.forTransientFailure(error));
  @Test
    deliverSubchannelState(sc2, ConnectivityStateInfo.forNonError(IDLE));
 *
 * Copyright 2021 The gRPC Authors
    verify(sc3, times(1)).requestConnection();
    deliverSubchannelState(subchannel, ConnectivityStateInfo.forTransientFailure(error));
  @Test
    for (int i = 0; i < children.size(); i++) {
            .setLoadBalancingPolicyConfig(new LeastRequestConfig(choiceCount))
    assertEquals(CONNECTING, stateIterator.next());

        .updateBalancingState(eq(CONNECTING), pickerReturns(PickResult.withNoResult()));
import io.grpc.LoadBalancer.PickSubchannelArgs;
  @Mock

    assertThat(pickerCaptor.getValue().pickSubchannel(mockArgs))
        testHelperInstance.getSubchannelStateListener(removedSubchannel);
  }
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity).build());

        .updateBalancingState(eq(CONNECTING), pickerReturns(PickResult.withNoResult()));
    ReadyPicker picker = (ReadyPicker) pickerCaptor.getValue();

    verify(helper, times(3)).createSubchannel(any(CreateSubchannelArgs.class));
    deliverSubchannelState(sc2, ConnectivityStateInfo.forNonError(READY));
    LoadBalancer.PickResult pickResult = pickerCaptor.getValue().pickSubchannel(mockArgs);
    FixedResultPicker empty2 = new FixedResultPicker(PickResult.withNoResult());
    inOrder.verify(helper).refreshNameResolution();
    final LeastRequestConfig oldConfig = new LeastRequestConfig(4);
import static org.mockito.Mockito.verify;

    loadBalancer.setResolvingAddresses(true);
    testHelperInstance.deliverSubchannelState(subchannel, newState);
  private ArgumentCaptor<ConnectivityState> stateCaptor;
    PickResult pickResult1 = picker.pickSubchannel(mockArgs);

    Status addressesAcceptanceStatus = loadBalancer.acceptResolvedAddresses(

        newAddr, Attributes.newBuilder().set(key, "newattr").build());
import io.grpc.Metadata;
    // Simulate state transitions for each subchannel individually.

    // This should add inFlight counters to all subchannels.
    int choiceCount = 8;

  private final Helper helper = mock(Helper.class, delegatesTo(testHelperInstance));
    List<ChildLbState> children = new ArrayList<>(loadBalancer.getChildLbStates());
      inOrder.verify(helper).updateBalancingState(eq(state), pickerCaptor.capture());
    } else {
 */
    assertThat(stateIterator.hasNext()).isFalse();
  }
        ResolvedAddresses.newBuilder().setAddresses(latestServers).setAttributes(affinity).build());
  @Test

    assertThat(childLbState.getCurrentState()).isEqualTo(READY);
    FakeSocketAddress newAddr = new FakeSocketAddress("new");
import io.grpc.EquivalentAddressGroup;
  }
    int expectedCount = PickFirstLoadBalancerProvider.isEnabledNewPickFirst() ? 1 : 2;
    loadBalancer.handleNameResolutionError(Status.NOT_FOUND.withDescription("nameResolutionError"));

    // Finally ensure a finished RPC decreases inFlight
      List<SubchannelPicker> childPickers = ((ReadyPicker)picker).getChildPickers();
    FakeSocketAddress oldAddr = new FakeSocketAddress("old");
    assertTrue(ready3.equals(ready4));
  private ThreadSafeRandom mockRandom;
    public Map<List<EquivalentAddressGroup>, Subchannel> getSubchannelMap() {
    assertThat(childLbState.getCurrentState()).isEqualTo(CONNECTING);
            .setLoadBalancingPolicyConfig(oldConfig).build());
    verify(helper, times(3)).createSubchannel(any(CreateSubchannelArgs.class));
  private ArgumentCaptor<CreateSubchannelArgs> createArgsCaptor;
    verify(helper, times(3)).createSubchannel(any(CreateSubchannelArgs.class));
        return "";
 * Unless required by applicable law or agreed to in writing, software
    ChildLbState childLbState = loadBalancer.getChildLbStates().iterator().next();
    }
        .isFalse();
    LoadBalancer.PickResult pickResult2 = pickerCaptor.getValue().pickSubchannel(mockArgs);

    SubchannelPicker picker = pickerCaptor.getValue();
    inOrder.verify(helper)
    assertThat(childLbState.getCurrentPicker().toString()).contains(error.toString());
    loadBalancer.handleNameResolutionError(error);
  private List<Subchannel> getList(SubchannelPicker picker) {

    EquivalentAddressGroup removedEag = new EquivalentAddressGroup(removedAddr);
    assertFalse(ready1.equals(ready2));
    Subchannel oldSubchannel = getSubchannel(oldEag1);
    Iterator<ConnectivityState> stateIterator = stateCaptor.getAllValues().iterator();
      }
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
    verifyNoMoreInteractions(mockRandom);
    if (!PickFirstLoadBalancerProvider.isEnabledNewPickFirst()) {

      deliverSubchannelState(sc, ConnectivityStateInfo.forNonError(READY));

    public String toString() {



    verify(helper, times(3)).createSubchannel(createArgsCaptor.capture());

      return Collections.emptyList();
    for (CreateSubchannelArgs arg : createArgsCaptor.getAllValues()) {
  @Test
import static io.grpc.ConnectivityState.CONNECTING;

    FakeSocketAddress(String name) {
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
import org.mockito.InOrder;
    Iterator<ChildLbState> iterator = loadBalancer.getChildLbStates().iterator();
            .setAttributes(affinity)

    if (picker instanceof ReadyPicker) {
  public void pickAfterResolved() throws Exception {
import io.grpc.ClientStreamTracer.StreamInfo;
    inOrder.verify(helper, times(2)).updateBalancingState(eq(READY), pickerCaptor.capture());
    deliverSubchannelState(sc3, ConnectivityStateInfo.forTransientFailure(Status.UNAVAILABLE));

    Subchannel subchannel = getSubchannel(servers.get(0));
      // When the subchannel is being shut down, a SHUTDOWN connectivity state is delivered
    EquivalentAddressGroup oldEag2 = new EquivalentAddressGroup(
    verify(sc2, times(1)).requestConnection();
    for (int i = 0; i < 3; i++) {
      Status error = Status.UNKNOWN.withDescription("connection broken");
    verify(sc3, times(1)).requestConnection();

  @Test
    assertThat(childLbState.getCurrentState()).isEqualTo(READY);
  }
    deliverSubchannelState(sc3, ConnectivityStateInfo.forNonError(READY));

    assertFalse(empty1.equals(ready1));
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
    assertEquals(0, ((LeastRequestLbState) childLbStates.get(0)).getActiveRequests());
            .setAddresses(Collections.<EquivalentAddressGroup>emptyList())
import io.grpc.Attributes;
  public void internalPickerComparisons() {
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
          .map((p) -> p.pickSubchannel(mockArgs).getSubchannel())
    AbstractTestHelper.verifyNoMoreMeaningfulInteractions(helper);
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
    // Since this is the second pick we expect the total random samples to be choiceCount * 2

            .setAddresses(servers).setAttributes(affinity).build());
import io.grpc.Status;
    verify(helper, times(3))
  @Test
      EquivalentAddressGroup eag = new EquivalentAddressGroup(addr);
    final Subchannel readySubchannel = subchannels.values().iterator().next();


  @Mock // This LoadBalancer doesn't use any of the arg fields, as verified in tearDown().
    ReadyPicker ready3 = new ReadyPicker(Arrays.asList(child2, child1), 2, mockRandom);
    assertTrue(ready1.equals(ready3));
    for (Subchannel sc : subchannels.values()) {
        ResolvedAddresses.newBuilder().setAddresses(servers).setAttributes(affinity)
  }

import io.grpc.LoadBalancer.ResolvedAddresses;
import static io.grpc.ConnectivityState.SHUTDOWN;

  private class TestHelper extends AbstractTestHelper {
    verify(mockRandom, times(choiceCount)).nextInt(childLbStates.size());
import io.grpc.util.AbstractTestHelper;
    assertEquals(READY, stateIterator.next());
import static org.mockito.ArgumentMatchers.eq;
  private final TestHelper testHelperInstance = new TestHelper();
    assertThat(getList(pickers.next())).containsExactly(sc1);

  private PickSubchannelArgs mockArgs;
      deliverSubchannelState(sc, ConnectivityStateInfo.forTransientFailure(error));
    Subchannel removedSubchannel = getSubchannel(removedEag);
import static org.mockito.ArgumentMatchers.any;
    verify(subchannel, times(expectedCount)).requestConnection();
    }
    }
import static org.junit.Assert.fail;
 *
import static org.mockito.ArgumentMatchers.isA;
        ResolvedAddresses.newBuilder()
    ChildLbState childLbState = loadBalancer.getChildLbStates().iterator().next();
    List<List<EquivalentAddressGroup>> capturedAddrs = new ArrayList<>();
    verify(removedSubchannel, times(1)).shutdown();
/*
    ReadyPicker ready2 = new ReadyPicker(Arrays.asList(child1), 2, mockRandom);
      inOrder.verify(helper).updateBalancingState(eq(state), pickerCaptor.capture());
    ReadyPicker ready5 = new ReadyPicker(Arrays.asList(child2, child1), 2, mockRandom);
    }
      deliverSubchannelState(sc, ConnectivityStateInfo.forNonError(READY));
    verify(oldSubchannel, times(1)).requestConnection();

