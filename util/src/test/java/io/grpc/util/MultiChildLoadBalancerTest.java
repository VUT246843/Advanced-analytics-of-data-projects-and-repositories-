      Map<Object, SubchannelPicker> childPickerMap;
import io.grpc.LoadBalancer;
import org.mockito.InOrder;
import io.grpc.Status;
          return subchannel;
import org.junit.runners.JUnit4;
  public void offsetIterable_empty() {
        newAddr, Attributes.newBuilder().set(key, "newattr").build());
      List<Subchannel>  getReadySubchannels() {
  private Endpoint createEndpoint(Attributes attr, String... names) {
  private String addressesOnlyString(EquivalentAddressGroup eag) {
            Subchannel s = childPickerMap.get(cur.getKey()).pickSubchannel(null).getSubchannel();
              "addr7", "addr8", "addr9", "addr11"))
        }
  }
    List<SocketAddress> addressList1 = new ArrayList<>();
      public PickResult pickSubchannel(PickSubchannelArgs args) {
    LoadBalancer.Subchannel newSubchannel = getSubchannel(newEag);
    }
import static io.grpc.ConnectivityState.READY;
            createEndpoint(affinity, "addr1", "addr2"))
  }

  private ArgumentCaptor<ConnectivityState> stateCaptor;
  }
        .updateBalancingState(stateCaptor.capture(), pickerCaptor.capture());
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();

    InOrder inOrder = inOrder(mockHelper);
  private final Attributes affinity = Attributes.newBuilder().set(FOO, "bar").build();
    List<EquivalentAddressGroup> currentServers = Lists.newArrayList(removedEag, oldEag1);
    assertThat(pickerCaptor.getValue()).isInstanceOf(TestLb.TestSubchannelPicker.class);
      }
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
      final Map<Object, SubchannelPicker> childPickers = new HashMap<>();
import org.mockito.Captor;
      return subchannels.get(Collections.singletonList(eag));
 * Copyright 2023 The gRPC Authors
    List<EquivalentAddressGroup> multiGroups = Arrays.asList(eag1, eag2);
  @Test
    EquivalentAddressGroup oldEag2 = new EquivalentAddressGroup(
            createEndpoint(Attributes.EMPTY, "addr2", "addr1"),

    EquivalentAddressGroup eag = new EquivalentAddressGroup(buildAddressList(names), attr);

        LoadBalancer.Subchannel subchannel = subchannels.get(
    deliverSubchannelState(oldSubchannel, ConnectivityStateInfo.forNonError(READY));
import io.grpc.ConnectivityState;
      Map<Object, ConnectivityState> childStates = new HashMap<>();
import com.google.common.collect.Lists;
 *

        if (subchannel != null) {
    final LoadBalancer.Subchannel readySubchannel = subchannels.values().iterator().next();
  }
        .addEqualityGroup(
          ((TestLb.TestSubchannelPicker)picker).childPickerMap.values()) {
        .inOrder();
    return new EquivalentAddressGroup(addresses, Attributes.EMPTY);
        }
  }
  }
    Attributes.Key<String> key = Attributes.Key.create("check-that-it-is-propagated");

    LoadBalancer.SubchannelStateListener removedListener =
    for (String name : names) {

        this.childPickerMap = childPickers;
            createEndpoint(Attributes.EMPTY, "addr1", "addr2"),
    LoadBalancer.SubchannelPicker picker = pickerCaptor.getValue();
              "addr7", "addr8", "addr9", "addr10"))

import org.junit.Test;
      mock(LoadBalancer.Helper.class, delegatesTo(testHelperInst));
    Endpoint multi = new Endpoint(eagMulti);
    verify(mockHelper, times(3)).createSubchannel(createArgsCaptor.capture());

      }

 * Unless required by applicable law or agreed to in writing, software

        .containsExactly(1, 2, 3)
    assertThat(getList(picker)).containsExactly(removedSubchannel, oldSubchannel);
import static org.mockito.Mockito.never;
    FakeSocketAddress newAddr = new FakeSocketAddress("new");
    for (LoadBalancer.CreateSubchannelArgs arg : createArgsCaptor.getAllValues()) {
    assertThat(MultiChildLoadBalancer.offsetIterable(Arrays.asList(), -1))
import java.net.SocketAddress;
    protected void updateOverallBalancingState() {
    deliverSubchannelState(readySubchannel, ConnectivityStateInfo.forNonError(READY));
    for (LoadBalancer.Subchannel subchannel : subchannels.values()) {
      }
 */
    @Override
        oldAddr, Attributes.newBuilder().set(key, "oldattr").build());

            overallState, new TestSubchannelPicker(childPickers, childConnStates));

        LoadBalancer.ResolvedAddresses.newBuilder().setAddresses(currentServers).build());
    EquivalentAddressGroup oldEag1 = new EquivalentAddressGroup(oldAddr);

    EquivalentAddressGroup eagSimple = servers.get(0);
    assertThat(MultiChildLoadBalancer.offsetIterable(Arrays.asList(1, 2, 3), 0))
import java.util.Arrays;
      return subchannels;
    verify(newSubchannel, times(1)).requestConnection();
      SocketAddress addr = new FakeSocketAddress("server" + i);

      for (SocketAddress addr : eag.getAddresses()) {
        .inOrder();
    
    }
    EquivalentAddressGroup eag2 = new EquivalentAddressGroup(addressList2, Attributes.EMPTY);
    addressesAcceptanceStatus = loadBalancer.acceptResolvedAddresses(

            createEndpoint(Attributes.EMPTY, "addr1", "addr2", "addr3", "addr4", "addr5", "addr6",
    List<SocketAddress> addresses = buildAddressList(names);
        .containsExactly(5, 1, 2, 3, 4)
      }
  @Test

      new Endpoint(null);
  @Test
  public void pickFromMultiAddressEags() {
      fail("No exception thrown for null");
      if (overallState != null) {
        this.childStates = childStates;

        .inOrder();

    LoadBalancer.Subchannel evens = getSubchannel(eag1);
        addressList1.add(new FakeSocketAddress("multi_" + i));
import com.google.common.testing.EqualsTester;
    } catch (NullPointerException e) {
  public void pickAfterResolvedUpdatedHosts() {
 *
import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.eq;
  }
package io.grpc.util;
        .addEqualityGroup(
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
  }

  }
    EquivalentAddressGroup eag1 = new EquivalentAddressGroup(addressList1, Attributes.EMPTY);

      return null;
import java.util.Map;
@RunWith(JUnit4.class)
    }
    EquivalentAddressGroup removedEag = new EquivalentAddressGroup(removedAddr);
    assertThat(((TestLb.TestSubchannelPicker)pickerCaptor.getValue()).childPickerMap).hasSize(2);
        currentConnectivityState = overallState;
        .isEmpty();
  private final TestHelper testHelperInst = new TestHelper();
    }

  private final Map<List<EquivalentAddressGroup>, LoadBalancer.Subchannel> subchannels =
  @Test
import static io.grpc.ConnectivityState.SHUTDOWN;
    EquivalentAddressGroup newEag = new EquivalentAddressGroup(
        overallState = aggregateState(overallState, childLbState.getCurrentState());
        .testEquals();

      assertThat(e.getMessage()).contains("eag");
    deliverSubchannelState(newSubchannel, ConnectivityStateInfo.forNonError(READY));


          Map<Object, SubchannelPicker> childPickers, Map<Object, ConnectivityState> childStates) {

  }

    loadBalancer = new TestLb(mockHelper);

import static org.mockito.Mockito.times;
            createEndpoint(Attributes.EMPTY, "addr1"))

  }
        for ( Map.Entry<Object, ConnectivityState> cur : childStates.entrySet()) {
  }
    }
        List<Subchannel> readySubchannels = new ArrayList<>();
      servers.add(eag);
    assertEquals(addressesOnlyString(eagSimple), simple.toString());
        .addEqualityGroup(
import java.util.concurrent.ConcurrentHashMap;
  public void pickAfterResolved() {
    verify(removedSubchannel, times(1)).shutdown();
        .containsExactly(1)
      for (LoadBalancer.SubchannelPicker childPicker :

    }
    // Simple eag
    if (eag == null) {
  public void setUp() {
    return new Endpoint(eag);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.Attributes;
      @Override
    testHelperInst.deliverSubchannelState(subchannel, newState);
    }

    inOrder.verify(mockHelper, times(2)).updateBalancingState(eq(READY), pickerCaptor.capture());
    }
    }
      final Map<Object, ConnectivityState> childConnStates = new HashMap<>();
  public void testEndpoint_toString() {

    private class TestSubchannelPicker extends SubchannelPicker {
    TestLb.TestSubchannelPicker subchannelPicker =
            createEndpoint(Attributes.EMPTY, "addr1", "addr2", "addr3", "addr4", "addr5", "addr6",
    new EqualsTester()
    public Map<List<EquivalentAddressGroup>, LoadBalancer.Subchannel> getSubchannelMap() {
      return subchannelsInPicker;
  public void offsetIterable_negative() {
      } else {
  private final LoadBalancer.Helper mockHelper =


  private static List<SocketAddress> buildAddressList(String... names) {
    inOrder.verify(mockHelper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());

    AbstractTestHelper.verifyNoMoreMeaningfulInteractions(mockHelper);
    for (int i = 0; i < 3; i++) {


        LoadBalancer.ResolvedAddresses.newBuilder().setAddresses(servers).build());
    LoadBalancer.Subchannel oldSubchannel = getSubchannel(oldEag1);
  }
      if (i % 2 == 0) {
import io.grpc.internal.PickFirstLoadBalancerProvider;
        LoadBalancer.ResolvedAddresses.newBuilder().setAddresses(multiGroups).build());
      }
import org.mockito.ArgumentCaptor;

import static com.google.common.truth.Truth.assertThat;
    assertThat(MultiChildLoadBalancer.offsetIterable(Arrays.asList(1), 123))
    verify(mockHelper, times(2))
      }
        LoadBalancer.ResolvedAddresses.newBuilder().setAddresses(latestServers).build());
import org.mockito.junit.MockitoRule;
import org.junit.Before;
import static io.grpc.ConnectivityState.CONNECTING;
  private ArgumentCaptor<LoadBalancer.SubchannelPicker> pickerCaptor;
  @Test
        .addEqualityGroup(
import static org.mockito.Mockito.verify;
    return null;
        addressList2.add(new FakeSocketAddress("multi_" + i));
  public void testEndpoint_equals() {
    try {
/*
    assertThat(MultiChildLoadBalancer.offsetIterable(Arrays.asList(), 0))
        .inOrder();
    assertTrue(addressesAcceptanceStatus.isOk());

  @Before
  }
  @Rule
    } else {
    List<EquivalentAddressGroup> latestServers = Lists.newArrayList(oldEag2, newEag);

    @Override
    return addresses;
    verify(oldSubchannel, times(1)).updateAddresses(Arrays.asList(oldEag2));
      }
import static org.mockito.Mockito.mock;
    deliverSubchannelState(removedSubchannel, ConnectivityStateInfo.forNonError(READY));
        testHelperInst.getSubchannelStateListener(removedSubchannel);
          if (cur.getValue() == READY) {
        getHelper().updateBalancingState(
  private TestLb loadBalancer;
import org.junit.Rule;

import io.grpc.EquivalentAddressGroup;
      super(mockHelper);
    inOrder.verify(mockHelper, times(2)).updateBalancingState(eq(READY), pickerCaptor.capture());
  private class TestHelper extends AbstractTestHelper {
            createEndpoint(Attributes.EMPTY, "addr1"),
import org.mockito.junit.MockitoJUnit;
import static org.junit.Assert.fail;
  }
            createEndpoint(Attributes.EMPTY, "addr1", "addr2", "addr3", "addr4", "addr5", "addr6",
      for (ChildLbState childLbState : getChildLbStates()) {
  }
  private EquivalentAddressGroup createEag(String... names) {
      ConnectivityState overallState = null;

    }
    removedListener.onSubchannelState(ConnectivityStateInfo.forNonError(SHUTDOWN));
    return "[" + withoutAttrs.replaceAll("[\\[\\]]", "") + "]";

import org.junit.runner.RunWith;

import static org.mockito.AdditionalAnswers.delegatesTo;
      }
  public void offsetIterable_positive() {
      capturedAddrs.add(arg.getAddresses());
    }
import java.util.List;
    }
  private List<LoadBalancer.Subchannel> getList(LoadBalancer.SubchannelPicker picker) {
    AbstractTestHelper.verifyNoMoreMeaningfulInteractions(mockHelper);
    Status addressesAcceptanceStatus = loadBalancer.acceptResolvedAddresses(
    
    EquivalentAddressGroup eagMulti = createEag("addr1", "addr2");
  @Captor
import static org.mockito.ArgumentMatchers.any;
    assertThat(MultiChildLoadBalancer.offsetIterable(Arrays.asList(1, 2, 3, 4), 9))
  @Test
  @Test
    }
  private final List<EquivalentAddressGroup> servers = Lists.newArrayList();
      verify(subchannel).requestConnection();
  private static final Attributes.Key<String> FOO = Attributes.Key.create("foo");
        return readySubchannels;
      verify(subchannel, never()).shutdown();
import io.grpc.util.MultiChildLoadBalancer.Endpoint;
                                      ConnectivityStateInfo newState) {
  @Test
              "addr7", "addr8", "addr9", "addr10", "addr11"))
  }
    picker = pickerCaptor.getValue();
    if (picker instanceof TestLb.TestSubchannelPicker) {
            readySubchannels.add(s);

    assertThat(subchannelPicker.getReadySubchannels()).containsExactly(readySubchannel);
import io.grpc.ConnectivityStateInfo;

        .addEqualityGroup(
  @SuppressWarnings("MixedMutabilityReturnType")
        return childPickerMap.values().iterator().next().pickSubchannel(args); // Always use the 1st

    Status addressesAcceptanceStatus = loadBalancer.acceptResolvedAddresses(
        .containsExactly(1, 2, 3)
          }
  @Captor
        .isEmpty();
    if (picker instanceof LoadBalancer.FixedResultPicker) {
    protected TestLb(Helper mockHelper) {

      TestSubchannelPicker(

            createEndpoint(Attributes.EMPTY, "addr1", "addr3"))
 * you may not use this file except in compliance with the License.
import static org.mockito.Mockito.inOrder;
      return subchannel != null ? Collections.singletonList(subchannel) : Collections.emptyList();
 * See the License for the specific language governing permissions and
}
import io.grpc.util.AbstractTestHelper.FakeSocketAddress;
    FakeSocketAddress removedAddr = new FakeSocketAddress("removed");
      EquivalentAddressGroup eag = new EquivalentAddressGroup(addr);
              "addr7", "addr8", "addr9", "addr10"),
  @Captor
    assertEquals(addressesOnlyString(eagMulti), multi.toString());
        .addEqualityGroup(
    // This time with Attributes
  private class TestLb extends MultiChildLoadBalancer {

    verify(removedSubchannel, times(1)).requestConnection();


    // Multiple address eag

        .inOrder();
    Endpoint simple = new Endpoint(eagSimple);
            Arrays.asList(new EquivalentAddressGroup(addr, eag.getAttributes())));
    }

    assertThat(MultiChildLoadBalancer.offsetIterable(Arrays.asList(1, 2, 3, 4), -1))
import java.util.HashMap;
    verify(oldSubchannel, times(1)).requestConnection();
    assertEquals(READY, stateCaptor.getAllValues().get(1));
    String withoutAttrs = eag.toString().replaceAll("\\/\\{\\}","");
      new ConcurrentHashMap<>();
 * limitations under the License.
            createEndpoint(Attributes.EMPTY, "addr2", "addr1", "addr3", "addr4", "addr5", "addr6",
  }
    List<SocketAddress> addressList2 = new ArrayList<>();
        .isEmpty();
    for (int i = 0; i < 3; i++) {
 * Licensed under the Apache License, Version 2.0 (the "License");
import static org.junit.Assert.assertTrue;
    assertThat(capturedAddrs).containsAtLeastElementsIn(subchannels.keySet());
  
    assertEquals(CONNECTING, stateCaptor.getAllValues().get(0));
    return Collections.emptyList();
    assertThat(getList(picker)).containsExactly(oldSubchannel, newSubchannel);
    verify(mockHelper, times(3)).createSubchannel(any(LoadBalancer.CreateSubchannelArgs.class));
import java.util.Collections;
import java.util.ArrayList;
    assertThat(MultiChildLoadBalancer.offsetIterable(Arrays.asList(), 1))
  private void deliverSubchannelState(LoadBalancer.Subchannel subchannel,
 * You may obtain a copy of the License at
  public final MockitoRule mocks = MockitoJUnit.rule();
    LoadBalancer.Subchannel removedSubchannel = getSubchannel(removedEag);
    FakeSocketAddress oldAddr = new FakeSocketAddress("old");
    assertThat(MultiChildLoadBalancer.offsetIterable(Arrays.asList(1, 2, 3, 4, 5), 9))
      List<LoadBalancer.Subchannel> subchannelsInPicker = new ArrayList<>();
    deliverSubchannelState(evens, ConnectivityStateInfo.forNonError(READY));

        (TestLb.TestSubchannelPicker) pickerCaptor.getValue();
  private LoadBalancer.Subchannel getSubchannel(EquivalentAddressGroup eag) {
        childConnStates.put(childLbState.getKey(), childLbState.getCurrentState());
        .containsExactly(2, 3, 4, 1)

 * distributed under the License is distributed on an "AS IS" BASIS,
      addresses.add(new FakeSocketAddress(name));
    if (PickFirstLoadBalancerProvider.isEnabledNewPickFirst()) {
    List<SocketAddress> addresses = new ArrayList<>();
      LoadBalancer.Subchannel subchannel = picker.pickSubchannel(null).getSubchannel();
 *     http://www.apache.org/licenses/LICENSE-2.0
    verify(mockHelper).updateBalancingState(eq(READY), pickerCaptor.capture());

        .inOrder();

    assertThat(MultiChildLoadBalancer.offsetIterable(Arrays.asList(1, 2, 3), 3))
public class MultiChildLoadBalancerTest {
import io.grpc.util.MultiChildLoadBalancer.ChildLbState;
    Status addressesAcceptanceStatus = loadBalancer.acceptResolvedAddresses(
  private ArgumentCaptor<LoadBalancer.CreateSubchannelArgs> createArgsCaptor;
        subchannelsInPicker.add(childPicker.pickSubchannel(null).getSubchannel());
 *
        .containsExactly(4, 1, 2, 3)
        childPickers.put(childLbState.getKey(), childLbState.getCurrentPicker());

    List<List<EquivalentAddressGroup>> capturedAddrs = new ArrayList<>();
