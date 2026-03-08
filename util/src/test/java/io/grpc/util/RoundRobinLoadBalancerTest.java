import java.util.List;
    Attributes.Key<String> key = Attributes.Key.create("check-that-it-is-propagated");
import static org.junit.Assert.assertEquals;
    Subchannel sc1 = subchannelIterator.next();


@RunWith(JUnit4.class)
  public void tearDown() throws Exception {
import static org.mockito.AdditionalAnswers.delegatesTo;
    Status addressesAcceptanceStatus = acceptAddresses(currentServers, affinity);
    deliverSubchannelState(sc2, ConnectivityStateInfo.forNonError(IDLE));

      deliverSubchannelState(sc, ConnectivityStateInfo.forNonError(READY));

    Iterator<Subchannel> subchannelIterator = subchannels.values().iterator();

    for (Subchannel sc : savedSubchannels) {

    SubchannelPicker empty2 = new FixedResultPicker(PickResult.withNoResult());
    Status error = Status.NOT_FOUND.withDescription("nameResolutionError");
    assertEquals(error, pickResult.getStatus());
    assertEquals(CONNECTING, stateIterator.next());
import io.grpc.internal.PickFirstLoadBalancerProviderAccessor;
import io.grpc.LoadBalancer.PickResult;
  @Captor
    SubchannelPicker sc1 = TestUtils.pickerOf(subchannelIterator.next());
    inOrder.verify(mockHelper).updateBalancingState(eq(TRANSIENT_FAILURE), isA(ReadyPicker.class));
      deliverSubchannelState(sc, ConnectivityStateInfo.forTransientFailure(error));
    SubchannelPicker empty1 = new FixedResultPicker(PickResult.withNoResult());
    assertEquals(READY, stateIterator.next());
    assertThat(getList(pickers.next())).containsExactly(sc1);
import io.grpc.LoadBalancer.Subchannel;
  public void setUp() {
import java.util.Collections;
import org.mockito.junit.MockitoRule;

  }
    assertEquals(subchannel, picker.pickSubchannel(mockArgs).getSubchannel());
    List<List<EquivalentAddressGroup>> capturedAddrs = new ArrayList<>();
    List<Subchannel> picks = Arrays.asList(
import static org.junit.Assert.fail;
    Subchannel subchannel2 = subchannels.get(Arrays.asList(servers.get(2)));
    InOrder inOrder = inOrder(mockHelper);
  @Before

      // When the subchannel is being shut down, a SHUTDOWN connectivity state is delivered
    loadBalancer.shutdown();
import io.grpc.util.RoundRobinLoadBalancer.ReadyPicker;
    for (CreateSubchannelArgs arg : createArgsCaptor.getAllValues()) {
    inOrder.verifyNoMoreInteractions();
    Subchannel sc2 = subchannelIterator.next();
      new FixedResultPicker(PickResult.withNoResult());

    inOrder.verify(mockHelper).updateBalancingState(eq(CONNECTING), any());
    InOrder inOrder = inOrder(mockHelper);

    addressesAcceptanceStatus = loadBalancer.acceptResolvedAddresses(
import io.grpc.LoadBalancer;
  private void deliverSubchannelState(Subchannel subchannel, ConnectivityStateInfo newState) {
    loadBalancer.handleNameResolutionError(Status.NOT_FOUND.withDescription("nameResolutionError"));
    assertThat(getList(pickers.next())).containsExactly(sc1, sc2);
    FakeSocketAddress(String name) {

  private Helper mockHelper = mock(Helper.class, delegatesTo(testHelperInst));
      Status error = Status.UNKNOWN.withDescription("connection broken");
  }
    picker = pickerCaptor.getValue();
      EquivalentAddressGroup eag = new EquivalentAddressGroup(addr);
    try {

            .build()).isOk()).isFalse();
  @Test

  @Test

import org.mockito.Mockito;
import io.grpc.ConnectivityStateInfo;
    assertThat(loadBalancer.acceptResolvedAddresses(
import io.grpc.internal.TestUtils;
    assertThat(getList(picker)).containsExactly(removedSubchannel, oldSubchannel);
    LoadBalancer.PickResult pickResult2 = pickerCaptor.getValue().pickSubchannel(mockArgs);
    AbstractTestHelper.refreshInvokedAndUpdateBS(
  public void nameResolutionErrorWithNoChannels() throws Exception {
 * distributed under the License is distributed on an "AS IS" BASIS,

    assertThat(picks).containsExactly(subchannel1, subchannel2, subchannel1, subchannel2);
import org.junit.Test;
    inOrder.verify(mockHelper).updateBalancingState(eq(CONNECTING), eq(EMPTY_PICKER));
    deliverSubchannelState(sc3, ConnectivityStateInfo.forNonError(READY));
    return loadBalancer.acceptResolvedAddresses(

        ConnectivityStateInfo.forTransientFailure(Status.UNAVAILABLE.withDescription("oh no")));
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Mock // This LoadBalancer doesn't use any of the arg fields, as verified in tearDown().
    SubchannelPicker picker = pickerCaptor.getValue();

package io.grpc.util;
  }
    assertThat(pickerCaptor.getValue()).isInstanceOf(ReadyPicker.class);
      }
    InOrder inOrder = inOrder(mockHelper);
    Subchannel sc3 = subchannelIterator.next();

      deliverSubchannelState(
 * Copyright 2016 The gRPC Authors

              .build())
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
    verify(mockHelper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
    // send LB only the first 2 addresses
    AbstractTestHelper.verifyNoMoreMeaningfulInteractions(mockHelper);
  public void pickerRoundRobin() throws Exception {

    // The picker is incrementally updated as subchannels become READY
import java.util.Iterator;
    verify(mockHelper, times(6)).createSubchannel(any(CreateSubchannelArgs.class));
      }
    assertEquals(subchannel, picker.pickSubchannel(mockArgs).getSubchannel());
    LoadBalancer.PickResult pickResult = pickerCaptor.getValue().pickSubchannel(mockArgs);
    for (int i = 0; i < 3; i++) {

import io.grpc.EquivalentAddressGroup;
    assertThat(pickerCaptor.getValue().pickSubchannel(mockArgs).getStatus()).isEqualTo(error);
  @Test
  }
        return subchannel;
 * you may not use this file except in compliance with the License.
    FakeSocketAddress newAddr = new FakeSocketAddress("new");
      inOrder.verify(mockHelper).updateBalancingState(eq(CONNECTING), eq(EMPTY_PICKER));
        picker.pickSubchannel(mockArgs).getSubchannel());
    verify(sc1, times(1)).requestConnection();
      inOrder.verify(mockHelper).refreshNameResolution();
    SubchannelPicker ready4 = new ReadyPicker(Arrays.asList(sc1, sc2), seq);


    assertThat(pickers.next()).isEqualTo(EMPTY_PICKER);
  @Test
import com.google.common.collect.Lists;


    if (picker instanceof ReadyPicker) {
    assertEquals(subchannel, picker.pickSubchannel(mockArgs).getSubchannel());
      return subchannels;
        .setAddresses(removedEag).build());
 * Unless required by applicable law or agreed to in writing, software
 *
  public void pickAfterResolved() throws Exception {
        picker.pickSubchannel(mockArgs).getSubchannel(),
import io.grpc.LoadBalancer.SubchannelPicker;
    assertEquals(subchannel1, picker.pickSubchannel(mockArgs).getSubchannel());
    // Subchannels go READY, but the LB waits for health

    }
    Status addressesAcceptanceStatus =
    InOrder inOrder = inOrder(mockHelper);
    InOrder inOrder = inOrder(mockHelper);
    EquivalentAddressGroup oldEag1 = new EquivalentAddressGroup(oldAddr);
import static io.grpc.ConnectivityState.CONNECTING;
    inOrder.verify(mockHelper).refreshNameResolution();
  private ArgumentCaptor<ConnectivityState> stateCaptor;
    Subchannel newSubchannel = mockHelper.createSubchannel(CreateSubchannelArgs.newBuilder()
import java.util.ArrayList;
      verify(subchannel).requestConnection();
    PickFirstLoadBalancerProviderAccessor.setEnableNewPickFirst(true);
  private ArgumentCaptor<CreateSubchannelArgs> createArgsCaptor;
        ResolvedAddresses.newBuilder().setAddresses(eagList).setAttributes(attrs).build());
    public Map<List<EquivalentAddressGroup>, Subchannel> getSubchannelMap() {
  public void ignoreShutdownSubchannelStateChange() {
        .setAddresses(oldEag1).build());

import java.util.Map;
        .setAddresses(newEag).build());

    inOrder.verify(mockHelper).updateBalancingState(eq(CONNECTING), eq(EMPTY_PICKER));
}
      verify(sc).shutdown();
    verify(newSubchannel, times(1)).requestConnection();
      deliverSubchannelState(sc, ConnectivityStateInfo.forNonError(CONNECTING));

    assertThat(ready1).isNotEqualTo(ready2);
          ConnectivityStateInfo.forTransientFailure(error));
        .updateBalancingState(stateCaptor.capture(), pickerCaptor.capture());
    LoadBalancer.PickResult pickResult = pickerCaptor.getValue().pickSubchannel(mockArgs);
    InOrder inOrder = inOrder(mockHelper);
  @Test
        .updateBalancingState(stateCaptor.capture(), pickerCaptor.capture());
  @Test
    assertEquals(READY, stateIterator.next());
    // Simulate state transitions for each subchannel individually.
    healthListeners.get(subchannel2).onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    inOrder.verify(mockHelper, times(2)).updateBalancingState(eq(READY), pickerCaptor.capture());
    EquivalentAddressGroup oldEag2 = new EquivalentAddressGroup(
    }
        Subchannel subchannel = super.createSubchannel(args.toBuilder()
    loadBalancer = new RoundRobinLoadBalancer(mockHelper);
    AtomicInteger seq = new AtomicInteger(0);
  @Test
    Iterator<ConnectivityState> stateIterator = stateCaptor.getAllValues().iterator();
            .setAttributes(args.getAttributes().toBuilder()
  }
    verify(sc3, times(1)).requestConnection();
      verify(subchannel, never()).shutdown();
        ConnectivityStateInfo.forTransientFailure(error));
  private static final Attributes.Key<String> MAJOR_KEY = Attributes.Key.create("major-key");
      return subchannelList;
  private final List<EquivalentAddressGroup> servers = Lists.newArrayList();
    SubchannelPicker ready1 = new ReadyPicker(Arrays.asList(sc1, sc2), seq);

    Map<Subchannel, LoadBalancer.SubchannelStateListener> healthListeners = new HashMap<>();
  @Captor

      new ConcurrentHashMap<>();
    loadBalancer.resolvingAddresses = true;
import static io.grpc.ConnectivityState.IDLE;
    inOrder.verify(mockHelper, times(0))
    SubchannelPicker ready2 = new ReadyPicker(Arrays.asList(sc1), seq);

      inOrder.verify(mockHelper).refreshNameResolution();
    inOrder.verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
          sc,
    assertThat(getList(pickers.next())).containsExactly(sc1, sc2, sc3);
    verify(removedSubchannel, times(1)).requestConnection();

import org.mockito.InOrder;
    assertThat(ready4).isNotEqualTo(ready5);
import static org.mockito.Mockito.atLeastOnce;
    // The IDLE subchannel is dropped from the picker, but a reconnection is requested
      for (SubchannelPicker childPicker : ((ReadyPicker) picker).getSubchannelPickers()) {
    inOrder.verify(mockHelper).updateBalancingState(eq(CONNECTING), eq(EMPTY_PICKER));

    assertEquals(readySubchannel, pickResult2.getSubchannel());
import org.mockito.junit.MockitoJUnit;
      public Subchannel createSubchannel(CreateSubchannelArgs args) {
              .set(LoadBalancer.HAS_HEALTH_PRODUCER_LISTENER_KEY, true)
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.verify;
  }
        subchannelList.add(childPicker.pickSubchannel(mockArgs).getSubchannel());

    assertNull(pickResult.getSubchannel());
    Subchannel subchannel0 = subchannels.get(Arrays.asList(servers.get(0)));
import io.grpc.Status;
    Status addressesAcceptanceStatus = acceptAddresses(servers, Attributes.EMPTY);
    acceptAddresses(servers, affinity);
    }
    deliverSubchannelState(readySubchannel, ConnectivityStateInfo.forNonError(READY));
    AtomicInteger seq = new AtomicInteger(0);
import static org.mockito.Mockito.never;
            .build());
    acceptAddresses(svs2, affinity);
  public void internalPickerComparisons() {
    Subchannel subchannel1 = subchannels.get(Arrays.asList(servers.get(1)));
  @Test

  }

    inOrder.verify(mockHelper).updateBalancingState(eq(CONNECTING), eq(EMPTY_PICKER));
      // Simulate receiving go-away so READY subchannels transit to IDLE.
    List<EquivalentAddressGroup> svs2 = Arrays.asList(servers.get(0), servers.get(1));
      SocketAddress addr = new FakeSocketAddress("server" + i);
    loadBalancer.handleNameResolutionError(error);
    Status addressesAcceptanceStatus = acceptAddresses(servers, Attributes.EMPTY);
    deliverSubchannelState(subchannel, ConnectivityStateInfo.forNonError(READY));
      return new ArrayList<>();

    assertEquals(subchannel1, picker.pickSubchannel(mockArgs).getSubchannel());
public class RoundRobinLoadBalancerTest {

    // Simulate state transitions for each subchannel individually.
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
      servers.add(eag);

    }
    loadBalancer.resolvingAddresses = false;
    Iterator<SubchannelPicker> pickers = pickerCaptor.getAllValues().iterator();
    }
        .updateBalancingState(eq(TRANSIENT_FAILURE), any(SubchannelPicker.class));
    EquivalentAddressGroup removedEag = new EquivalentAddressGroup(removedAddr);
    verify(mockHelper, times(3)).createSubchannel(any(CreateSubchannelArgs.class));

    verify(sc2, times(1)).requestConnection();
  }

        oldAddr, Attributes.newBuilder().set(key, "oldattr").build());
 * Licensed under the Apache License, Version 2.0 (the "License");
    inOrder.verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());
      @Override
    assertThat(subchannels).hasSize(1);
            subchannel, args.getOption(LoadBalancer.HEALTH_CONSUMER_LISTENER_ARG_KEY));
  @Test
    Status addressesAcceptanceStatus = acceptAddresses(servers, Attributes.EMPTY);
            .setAttributes(affinity)

import static org.mockito.Mockito.inOrder;


      return "FakeSocketAddress-" + name;
    assertThat(empty1).isNotEqualTo(ready1);
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();


    AbstractTestHelper.verifyNoMoreMeaningfulInteractions(mockHelper);
      Status error = Status.UNKNOWN.withDescription("connection broken");
    Iterator<ConnectivityState> stateIterator = stateCaptor.getAllValues().iterator();



    verify(sc3, times(1)).requestConnection();
    testHelperInst.deliverSubchannelState(subchannel, newState);
import io.grpc.LoadBalancer.PickSubchannelArgs;

    subchannels.put(Collections.singletonList(newEag), newSubchannel);
    // Only the new PF policy observes the new separate listener for health
/*
  private class TestHelper extends AbstractTestHelper {
    // Health results lets subchannels go READY
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
import static org.mockito.Mockito.verifyNoMoreInteractions;
    assertThat(capturedAddrs).containsAtLeastElementsIn(subchannels.keySet());
        picker.pickSubchannel(mockArgs).getSubchannel(),
  }
    inOrder.verify(mockHelper).createSubchannel(any(CreateSubchannelArgs.class));
  private final Attributes affinity =
    deliverSubchannelState(sc1, ConnectivityStateInfo.forNonError(READY));
import io.grpc.internal.PickFirstLoadBalancerProvider;
    assertThat(ready1).isNotEqualTo(empty1);
        ResolvedAddresses.newBuilder().setAddresses(latestServers).setAttributes(affinity).build());
    @Override
import io.grpc.LoadBalancer.FixedResultPicker;
  @Test
    assertEquals(READY, stateIterator.next());
    final Subchannel readySubchannel = subchannels.values().iterator().next();
import org.junit.runner.RunWith;
      new ReadyPicker(Collections.emptyList(), new AtomicInteger(0));
 * limitations under the License.
    // This time with Attributes
      Attributes.newBuilder().set(MAJOR_KEY, "I got the keys").build();
    SubchannelPicker picker = pickerCaptor.getValue();

 * You may obtain a copy of the License at
    } catch (IllegalArgumentException expected) {
    for (Subchannel subchannel : subchannels.values()) {
  @Test
        newAddr, Attributes.newBuilder().set(key, "newattr").build());
    }
import org.junit.Before;
      List<Subchannel> subchannelList = new ArrayList<>();
    // ready picker list must be non-empty

import java.util.Arrays;

    final String name;
    verifyNoMoreInteractions(mockHelper);
    verify(mockHelper, times(2))
    AbstractTestHelper.verifyNoMoreMeaningfulInteractions(mockHelper);
  }
  public void pickAfterStateChange() throws Exception {
import java.net.SocketAddress;
      protected Helper delegate() {
  public void subchannelHealthObserved() throws Exception {
    assertEquals(CONNECTING, stateIterator.next());
    inOrder.verify(mockHelper, atLeast(0)).refreshNameResolution();
    assertThat(stateIterator.hasNext()).isFalse();
        picker.pickSubchannel(mockArgs).getSubchannel(),
    inOrder.verifyNoMoreInteractions();
  }
    FakeSocketAddress oldAddr = new FakeSocketAddress("old");
import io.grpc.ConnectivityState;
    verify(subchannel, atLeastOnce()).requestConnection();
          sc,

import io.grpc.LoadBalancer.Helper;




    verify(sc2, times(2)).requestConnection();

    PickFirstLoadBalancerProviderAccessor.setEnableNewPickFirst(defaultNewPickFirst);
  private boolean defaultNewPickFirst = PickFirstLoadBalancerProvider.isEnabledNewPickFirst();
    } else {
      fail();

  }

import static org.mockito.ArgumentMatchers.any;
        ResolvedAddresses.newBuilder()

    assertEquals(subchannel2, picker.pickSubchannel(mockArgs).getSubchannel());
import org.mockito.Mock;
    List<EquivalentAddressGroup> currentServers = Lists.newArrayList(removedEag, oldEag1);
    assertThat(getList(pickers.next())).containsExactly(sc1, sc3);
  public void readyPicker_emptyList() {
    SubchannelPicker ready5 = new ReadyPicker(Arrays.asList(sc2, sc1), new AtomicInteger(0));
    verify(mockHelper, times(3)).createSubchannel(any(CreateSubchannelArgs.class));

 *     http://www.apache.org/licenses/LICENSE-2.0
  public void emptyAddresses() {
    assertEquals(Status.OK.getCode(), pickResult.getStatus().getCode());
    assertEquals(readySubchannel, pickResult.getSubchannel());
  }
    verify(mockHelper, times(3)).createSubchannel(createArgsCaptor.capture());
    ReadyPicker picker = new ReadyPicker(Collections.unmodifiableList(pickers), seq);
  @Captor


  private PickSubchannelArgs mockArgs;
  private RoundRobinLoadBalancer loadBalancer;
    deliverSubchannelState(newSubchannel, ConnectivityStateInfo.forNonError(READY));
import org.mockito.ArgumentCaptor;
    Status addressesAcceptanceStatus = acceptAddresses(servers, affinity);
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
        TestUtils.pickerOf(subchannel), TestUtils.pickerOf(subchannel1),
  public void stayTransientFailureUntilReady() {
      deliverSubchannelState(
    Subchannel subchannel = subchannels.values().iterator().next();
          ConnectivityStateInfo.forNonError(CONNECTING));
 */
        acceptAddresses(Arrays.asList(servers.get(0)), Attributes.EMPTY);
    deliverSubchannelState(sc3, ConnectivityStateInfo.forTransientFailure(Status.UNAVAILABLE));
    // PickFirst does most of this work. If the test fails, check IS_PETIOLE_POLICY
    Subchannel subchannel1 = mock(Subchannel.class);
    SubchannelPicker ready3 = new ReadyPicker(Arrays.asList(sc2, sc1), seq);
    inOrder.verify(mockHelper, atLeast(0)).refreshNameResolution();
    deliverSubchannelState(subchannel, ConnectivityStateInfo.forNonError(IDLE));
  private static class FakeSocketAddress extends SocketAddress {
    assertThat(pickers.hasNext()).isFalse();
/** Unit test for {@link RoundRobinLoadBalancer}. */
import static org.mockito.Mockito.mock;
    }
    assertEquals(subchannel2, picker.pickSubchannel(mockArgs).getSubchannel());
      capturedAddrs.add(arg.getAddresses());
    verifyNoMoreInteractions(mockArgs);
    AbstractTestHelper.verifyNoMoreMeaningfulInteractions(mockHelper);
  @Test
    Status addressesAcceptanceStatus = acceptAddresses(servers, affinity);
    verify(mockHelper, times(2))
    assertThat(ready1).isEqualTo(ready3);
import static io.grpc.ConnectivityState.TRANSIENT_FAILURE;
      deliverSubchannelState(subchannel, ConnectivityStateInfo.forNonError(READY));

  @After
import org.junit.runners.JUnit4;
import org.junit.Rule;
import org.junit.After;
    deliverSubchannelState(subchannel,
import java.util.concurrent.ConcurrentHashMap;
  private ArgumentCaptor<SubchannelPicker> pickerCaptor;
import org.mockito.Captor;


  public void nameResolutionErrorWithActiveChannels() throws Exception {

    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
    verify(mockHelper, times(6))
  }
    assertEquals(READY, stateIterator.next());
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
    ArrayList<SubchannelPicker> pickers = Lists.newArrayList(

    subchannels.put(Collections.singletonList(oldEag1), oldSubchannel);
    List<EquivalentAddressGroup> latestServers = Lists.newArrayList(oldEag2, newEag);
    inOrder.verify(mockHelper).updateBalancingState(eq(READY), isA(ReadyPicker.class));
 *
        .updateBalancingState(stateCaptor.capture(), pickerCaptor.capture());
    final Subchannel readySubchannel = subchannels.values().iterator().next();
  private static final SubchannelPicker EMPTY_PICKER =
    healthListeners.get(subchannel1).onSubchannelState(ConnectivityStateInfo.forNonError(READY));
    deliverSubchannelState(readySubchannel, ConnectivityStateInfo.forNonError(READY));
    EquivalentAddressGroup newEag = new EquivalentAddressGroup(
    }
    @Override
    Subchannel removedSubchannel = mockHelper.createSubchannel(CreateSubchannelArgs.newBuilder()
  }
    assertEquals(subchannel, picker.pickSubchannel(mockArgs).getSubchannel());
    assertThat(getList(pickers.next())).containsExactly(sc1);
import io.grpc.LoadBalancer.ResolvedAddresses;
    for (Subchannel sc : subchannels.values()) {

      this.name = name;
  }
    deliverSubchannelState(removedSubchannel, ConnectivityStateInfo.forNonError(READY));
    Subchannel subchannel = subchannels.values().iterator().next();
    Status addressesAcceptanceStatus = acceptAddresses(servers, Attributes.EMPTY);
      verify(sc).requestConnection();
import java.util.concurrent.atomic.AtomicInteger;
    List<Subchannel> savedSubchannels = new ArrayList<>(subchannels.values());
    SubchannelPicker sc2 = TestUtils.pickerOf(subchannelIterator.next());
    assertEquals(READY, stateIterator.next());

    Iterator<Subchannel> subchannelIterator = subchannels.values().iterator();
    inOrder.verify(mockHelper, never())
  @Test
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
  }
        .updateBalancingState(eq(READY), any(SubchannelPicker.class));
    final Subchannel subchannel2 = subchannels.get(Collections.singletonList(servers.get(2)));
import static org.mockito.Mockito.atLeast;
    deliverSubchannelState(sc2, ConnectivityStateInfo.forNonError(READY));

    Status addressesAcceptanceStatus = acceptAddresses(servers, Attributes.EMPTY);
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();

    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
    InOrder inOrder = Mockito.inOrder(mockHelper, subchannel2);
import static io.grpc.ConnectivityState.READY;
    verify(oldSubchannel, times(1)).updateAddresses(Arrays.asList(oldEag2));
    FakeSocketAddress removedAddr = new FakeSocketAddress("removed");

  private final Map<List<EquivalentAddressGroup>, Subchannel> subchannels =
    assertEquals(READY, stateCaptor.getAllValues().get(1));
    assertEquals(CONNECTING, stateCaptor.getAllValues().get(0));
    inOrder.verifyNoMoreInteractions();
import static com.google.common.truth.Truth.assertThat;

    }
      @Override
    // TODO figure out if this method testing the right things
  }
  public void pickAfterResolvedUpdatedHosts() throws Exception {
  }

    verify(removedSubchannel, times(1)).shutdown();
      // back to the subchannel state listener.
  private TestHelper testHelperInst = new TestHelper();

    verify(oldSubchannel, times(1)).requestConnection();
 *
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
      inOrder.verify(mockHelper).updateBalancingState(eq(READY), isA(ReadyPicker.class));
        return mockHelper;

  public void subchannelStateIsolation() throws Exception {
    }
  }
import static io.grpc.ConnectivityState.SHUTDOWN;
  }
    }
    for (Subchannel subchannel : subchannels.values()) {
import io.grpc.Attributes;
 * See the License for the specific language governing permissions and
    assertThat(empty1).isEqualTo(empty2);
    deliverSubchannelState(oldSubchannel, ConnectivityStateInfo.forNonError(READY));
    assertEquals(subchannel1, picker.pickSubchannel(mockArgs).getSubchannel());
    assertThat(getList(pickerCaptor.getValue())).containsExactly(readySubchannel);

    seq.set(Integer.MAX_VALUE);
        healthListeners.put(
  public void refreshNameResolutionWhenSubchannelConnectionBroken() {
  private Status acceptAddresses(List<EquivalentAddressGroup> eagList, Attributes attrs) {

    acceptAddresses(servers, Attributes.EMPTY); // create subchannels
    loadBalancer = new RoundRobinLoadBalancer(new ForwardingLoadBalancerHelper() {


    Subchannel subchannel2 = mock(Subchannel.class);
    inOrder.verify(mockHelper, times(3)).createSubchannel(any(CreateSubchannelArgs.class));
  @Test
      }
        inOrder, TRANSIENT_FAILURE, mockHelper, pickerCaptor);
import io.grpc.LoadBalancer.CreateSubchannelArgs;
    assertEquals(READY, stateIterator.next());
  public void removingAddressShutsdownSubchannel() {
    assertThat(getList(picker)).containsExactly(oldSubchannel, newSubchannel);
    public String toString() {
            .setAddresses(Collections.emptyList())
import static org.junit.Assert.assertNull;
    inOrder.verify(subchannel2).shutdown();
import static org.mockito.ArgumentMatchers.eq;
    Subchannel oldSubchannel = mockHelper.createSubchannel(CreateSubchannelArgs.newBuilder()
    assertThat(ready3).isEqualTo(ready4);
    inOrder.verify(mockHelper, times(2)).updateBalancingState(eq(READY), pickerCaptor.capture());
      deliverSubchannelState(sc, ConnectivityStateInfo.forNonError(IDLE));
    // The failing subchannel is dropped from the picker, with no requested reconnect
    inOrder.verify(mockHelper, times(2)).updateBalancingState(eq(READY), pickerCaptor.capture());
import java.util.HashMap;


        TestUtils.pickerOf(subchannel2));
  }

    AbstractTestHelper.verifyNoMoreMeaningfulInteractions(mockHelper);
    }
    Status error = Status.UNKNOWN.withDescription("¯\\_(ツ)_//¯");


    deliverSubchannelState(subchannel, ConnectivityStateInfo.forNonError(READY));
      verify(sc, times(2)).requestConnection();

  private List<Subchannel> getList(SubchannelPicker picker) {
    healthListeners.get(subchannel0).onSubchannelState(
    });
    for (Subchannel sc : subchannels.values()) {
import static org.mockito.Mockito.times;
    Subchannel subchannel = mock(Subchannel.class);
  @Test
    subchannels.put(Collections.singletonList(removedEag), removedSubchannel);
      deliverSubchannelState(sc, ConnectivityStateInfo.forNonError(SHUTDOWN));

