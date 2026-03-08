      throw new UnsupportedOperationException("Should not be called");
    // Picking subchannel triggers connection.
import static org.mockito.Mockito.atLeastOnce;
import io.grpc.internal.PickFirstLoadBalancerProviderAccessor;
    addressesAcceptanceStatus = loadBalancer.acceptResolvedAddresses(
import io.grpc.internal.FakeClock;

    pickerCaptor.getValue().pickSubchannel(args);
  @Test
  }
  public void thirdSubchannelConnecting() {
    Status addressesAcceptanceStatus = loadBalancer.acceptResolvedAddresses(
            headers,


import com.google.common.primitives.UnsignedInteger;
    inOrder.verify(helper, never()).updateBalancingState(eq(state), any(SubchannelPicker.class));
  public void config_equalsTester() {
    RingHashConfig config = new RingHashConfig(10, 100, "");
    addressesAcceptanceStatus = loadBalancer.acceptResolvedAddresses(
    // Picking subchannel triggers connection on second address. RPC hash hits server0.

    assertThat(result.getStatus().isOk()).isTrue();  // succeed
    Status addressesAcceptanceStatus =
    InOrder inOrder = Mockito.inOrder(helper);
        return subchannel;
  private static final String CUSTOM_REQUEST_HASH_HEADER = "custom-request-hash-header";
        loadBalancer.acceptResolvedAddresses(
            .build());
    inOrder.verify(helper, never()).updateBalancingState(eq(state), any(SubchannelPicker.class));

    DO_NOT_VERIFY,
      return new RingHashTestSubchannel(args);
    verify(helper, times(2)).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    headers.put(CUSTOM_METADATA_KEY, "FakeSocketAddress-server1_0");
    assertThat(connectionRequestedQueue.poll()).isNull();
      for (int j = 0; j < weights[i]; j++) {
    for (Subchannel subchannel : subchannels.values()) {
      pickCounts.put(addr, pickCounts.get(addr) + 1);
  private final Helper helper = mock(Helper.class, delegatesTo(testHelperInst));
  @Test
    }
    // Picking subchannel triggers subchannel creation and connection.
    servers = createWeightedServerAddrs(Integer.MAX_VALUE, Integer.MAX_VALUE, 100); // MAX:MAX:100
    PickSubchannelArgs args = getDefaultPickSubchannelArgs(hashFunc.hashVoid());
    assertThat(loadBalancer.getChildLbStates().size()).isEqualTo(5);
        ResolvedAddresses.newBuilder()


    }
import io.grpc.Status;
  public void deterministicPickWithHostsPartiallyRemoved() {

import org.mockito.InOrder;
import io.grpc.util.MultiChildLoadBalancer.ChildLbState;
import org.mockito.Mockito;
    addressesAcceptanceStatus = loadBalancer.acceptResolvedAddresses(
    List<EquivalentAddressGroup> svs2 = createWeightedServerAddrs(1, 1);
    verifyConnection(1);
    assertThat(addressesAcceptanceStatus.isOk()).isFalse();
      deliverSubchannelState(subchannel, ConnectivityStateInfo.forNonError(READY));
        .updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    deliverSubchannelState(getSubchannel(servers, 2),
  private PickSubchannelArgs getDefaultPickSubchannelArgs(long rpcHash) {
    headers.put(CUSTOM_METADATA_KEY, "FakeSocketAddress-server0_0");
    //   "FakeSocketAddress-server0_0"
            CallOptions.DEFAULT,
      ++counter;
      switch (flag) {
          resetSubchannels = true;
    initializeLbSubchannels(config, servers, DO_NOT_VERIFY, DO_NOT_RESET_HELPER);
    for (int i = 0; i < times; i++) {
    long rpcHash = hashFunc.hashAsciiString("FakeSocketAddress-server1_0");
    result = pickerCaptor.getValue().pickSubchannel(args);
          doVerifies = false;
import java.util.HashMap;
    deliverSubchannelState(
    for (int i = 0; i < weights.length; i++) {
      }


  }
      return AUTHORITY;
    }
import com.google.common.testing.EqualsTester;
    List<Subchannel> subchannels1 = initializeLbSubchannels(config, svs1, STAY_IN_CONNECTING);
        case DO_NOT_RESET_HELPER:
    assertThat(result.getStatus().getCode())
    assertThat(result.getStatus().isOk()).isTrue();
    assertThat(subchannels.size()).isEqualTo(2);  // no excessive connection
    verifyConnection(1);
  private void refreshInvokedButNotUpdateBS(InOrder inOrder, ConnectivityState state) {
  @Test
    deliverNotFound(subChannelList, 3);
    verifyNoMoreInteractions(helper);
import static org.mockito.Mockito.mock;
  private boolean defaultNewPickFirst = PickFirstLoadBalancerProvider.isEnabledNewPickFirst();
      verifyConnection(servers.size());
    // Subchannel becomes ready, triggers pick again.
    // Picking subchannel triggers connection. RPC hash hits server0.
    verify(helper, never()).updateBalancingState(any(), any());
    RingHashConfig config = new RingHashConfig(3, 3, "");

    loadBalancer.getChildLbStates().iterator().next().getCurrentPicker()
    List<EquivalentAddressGroup> addrs = new ArrayList<>();
    SubchannelPicker picker = pickerCaptor.getValue();
    // ring:
    PickResult result = pickerCaptor.getValue().pickSubchannel(args);
  public void largeWeights() {
    }
    for (Subchannel subchannel : subchannels.values()) {

    public Map<List<EquivalentAddressGroup>, Subchannel> getSubchannelMap() {
    if (doVerifies) {

          picker.pickSubchannel(getDefaultPickSubchannelArgs(random.nextLong())).getSubchannel());
  public static final ConnectivityStateInfo CSI_READY = ConnectivityStateInfo.forNonError(READY);
    verifyConnection(2);
  public void removingAddressShutdownSubchannel() {
    // one in TRANSIENT_FAILURE, one in READY
          break;
    assertThat(result.getStatus().isOk()).isTrue();
 * Unless required by applicable law or agreed to in writing, software


import org.mockito.Captor;
    List<EquivalentAddressGroup> servers = createWeightedServerAddrs(1);  // one server
  @Rule
    @Override
import io.grpc.LoadBalancer.CreateSubchannelArgs;
 *     http://www.apache.org/licenses/LICENSE-2.0
    assertThat(result.getSubchannel()).isNull(); // buffer request

      inOrder.verify(helper).updateBalancingState(eq(READY), pickerCaptor.capture());
    }

public class RingHashLoadBalancerTest {
    public int nextInt(int bound) {
  public void aggregateSubchannelStates_connectingReadyIdleFailure() {
          .that(connectOnce).isNotNull();
    Subchannel idleSubchannel = getSubchannel(servers, 1);

        getSubchannel(servers, 0),


        super(args);
    PickSubchannelArgs args = getDefaultPickSubchannelArgs(hashFunc.hashVoid());
      deliverSubchannelState(subchannel, CSI_READY);

    verify(helper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
      deliverSubchannelState(subchannel, ConnectivityStateInfo.forTransientFailure(
        ConnectivityStateInfo.forTransientFailure(

  }
    }
  @Test
  public void secondSubchannelConnecting() {
    verifyNoMoreInteractions(helper);
    PickResult result = picker.pickSubchannel(args);
    if (!addressesAcceptanceStatus.isOk()) {
        return helper;
    RingHashConfig config = new RingHashConfig(10, 100, "");
    //   "FakeSocketAddress-server1_0"
            .setAddresses(servers).setLoadBalancingPolicyConfig(config).build());

    deliverSubchannelState(getSubChannel(servers.get(1)), CSI_CONNECTING);
    PickSubchannelArgs args = getDefaultPickSubchannelArgs(hashFunc.hashVoid());
    RingHashConfig config = new RingHashConfig(3, 3, "");
  public void ignoreShutdownSubchannelStateChange() {
        subChannelList.get(index),
import io.grpc.LoadBalancer.PickDetailsConsumer;
      if (counter % 2 == 0) {
        "Ring hash lb error: EDS resolution was successful, but there were duplicate addresses: ");

    verifyConnection(2);
    }
    }
      if (!(other instanceof FakeSocketAddress)) {

    assertThat(result.getStatus().isOk()).isFalse();  // fail the RPC
    // and choosing the first (at most one) IDLE subchannel along the way.
import org.junit.runner.RunWith;
 *
    assertThat(requested).isSameInstanceAs(idleSubchannel);
  @Test

    Subchannel subchannel = Iterables.getOnlyElement(subchannels.values());
  }
      deliverSubchannelState(subchannel, CSI_READY);
    List<Subchannel> subChannelList = initializeLbSubchannels(config, servers, STAY_IN_CONNECTING);
    result = picker.pickSubchannel(args);
    // Try an individual value larger than max unsigned int
        createWeightedServerAddrs(Integer.MAX_VALUE, 10, 100); // MAX:10:100
import org.junit.Test;
    assertThat(result.getStatus().getCode()).isEqualTo(Code.UNAVAILABLE);
    verify(helper, times(2)).updateBalancingState(eq(IDLE), pickerCaptor.capture());
    List<EquivalentAddressGroup> servers = createWeightedServerAddrs(1, 1, 1);
    assertThat(result.getStatus().isOk()).isTrue();

 * you may not use this file except in compliance with the License.
    initializeLbSubchannels(config, servers);

  private void verifyConnection(int times) {
    verify(helper, times(expectedCount)).updateBalancingState(eq(CONNECTING), any());
    InOrder inOrder = Mockito.inOrder(helper);
    verify(helper, atLeastOnce())
      inOrder.verify(helper).updateBalancingState(eq(READY), pickerCaptor.capture());
    // Picking subchannel triggers connection.
    // Pick subchannel 100 times with random hash.
    assertThat(result.getStatus().getCode())
    // Get a list of subchannels in the same order as servers
import java.util.ArrayList;
    assertThat(pickCounts.get(servers.get(1))).isEqualTo(50);
    List<EquivalentAddressGroup> servers = createRepeatedServerAddrs(1, 2, 3);
        ResolvedAddresses.newBuilder()
    RingHashConfig config = new RingHashConfig(3, 3, "");
    Subchannel firstSubchannel = getSubchannel(servers, 0);
    List<EquivalentAddressGroup> servers = createWeightedServerAddrs(1, 1, 1, 1, 1);
      SocketAddress addr = new FakeSocketAddress("server" + i);
      inOrder.verify(helper).updateBalancingState(eq(state), any());
    deliverSubchannelState(
  @Captor
        .isSameInstanceAs(subchannel);
    servers = createWeightedServerAddrs(maxUnsigned + 10, 10, 100); // uMAX+10:10:100
import static io.grpc.ConnectivityState.CONNECTING;
    boolean returnToIdle = true;
  }
import io.grpc.CallOptions;
    }
    inOrder.verify(helper).updateBalancingState(eq(READY), pickerCaptor.capture());


    verifyConnection(0); // TF has already started taking care of this, pick doesn't need to

  }
    Subchannel subchannel = subchannels.get(Collections.singletonList(servers.get(0)));
        .isEqualTo(Code.UNAVAILABLE);  // with error status for the original server hit by hash


    for (int i = 0; i < 10000; i++) {
    deliverSubchannelState(getSubchannel(servers, 0), CSI_CONNECTING);

    // Map each server address to exactly one ring entry.
    Status error = Status.UNAVAILABLE.withDescription("not reachable");

    // Bring down server0 and server2 to force trying server1.

    assertThat(connectionRequestedQueue.poll()).isNull();
    picks.clear();
    RingHashConfig config = new RingHashConfig(3, 3, "");

    // Pick subchannel with random hash does not trigger connection.
      this.name = name;
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
  public void firstSubchannelFailure() {
  }
import java.util.Deque;
    List<EquivalentAddressGroup> servers = createWeightedServerAddrs(1, 1);
            new RingHashConfig(1, 2, "headerA"))
  }
  private final XxHash64 hashFunc = XxHash64.INSTANCE;
    public String getAuthority() {
          Status.UNAVAILABLE.withDescription(
    loadBalancer.handleNameResolutionError(error);
    // verify kicked off connection to server2
    verify(helper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
  public void secondSubchannelFailure() {
    List<EquivalentAddressGroup> servers = createWeightedServerAddrs(1, 1, 1);
    deliverSubchannelState(readySubchannel, ConnectivityStateInfo.forNonError(READY));
  }

    //   "FakeSocketAddress-server2_0"
      deliverSubchannelState(subchannel, CSI_READY);
    return addrs;
    verify(getSubchannel(servers, 0), never()).requestConnection();
    deliverSubchannelState(subChannelList.get(2), CSI_CONNECTING);
  @Test
    PickResult result = picker.pickSubchannel(args);
  }
    // Subchannels go READY, but the LB waits for health
  @Test
                .setAddresses(servers).setLoadBalancingPolicyConfig(config).build());
    initializeLbSubchannels(config, servers);
    assertThat(ratio01).isWithin(0.03).of((double) 1 / 10);
    for (Subchannel subchannel : subchannels.values()) {
      return name.hashCode();
    // Should not have called updateBalancingState on the helper again because PickFirst is
      EquivalentAddressGroup addr = pickedSubchannel.getAddresses();
import java.net.SocketAddress;
    assertThat(result.getSubchannel()).isNull();  // buffer request

import static org.mockito.ArgumentMatchers.any;
    String description = result.getStatus().getDescription();
                            || !PickFirstLoadBalancerProvider.isEnabledNewPickFirst() ? 2 : 1;
    verify(subchannel, times(expectedTimes)).requestConnection();

    // Actual distribution: server0 = 104, server1 = 808, server2 = 9088
    SubchannelPicker picker = pickerCaptor.getValue();
          throw new IllegalArgumentException("Unrecognized flag: " + flag);
      public Subchannel createSubchannel(CreateSubchannelArgs args) {
    deliverSubchannelState(subchannel, ConnectivityStateInfo.forNonError(IDLE));
  public void aggregateSubchannelStates_allSubchannelsInTransientFailure() {
    // Bring all subchannels to READY so that next pick always succeeds.
      }
 * Copyright 2021 The gRPC Authors
  private void deliverSubchannelState(Subchannel subchannel, ConnectivityStateInfo state) {
    //   "FakeSocketAddress-server0_0"
    assertThat(subchannel.getAddresses()).isEqualTo(servers.get(1));
                            && !PickFirstLoadBalancerProvider.isEnabledHappyEyeballs() ? 1 : 2;
          throw new AssertionError(e);
    inOrder.verify(helper, times(0)).updateBalancingState(eq(READY), any(SubchannelPicker.class));
import io.grpc.xds.RingHashLoadBalancer.RingHashConfig;
import io.grpc.LoadBalancer.ResolvedAddresses;
    InOrder inOrder = Mockito.inOrder(helper);
  @Test
        ResolvedAddresses.newBuilder()
    initializeLbSubchannels(config, servers);
    //   "FakeSocketAddress-server0_0"
    deliverSubchannelUnreachable(getSubChannel(servers.get(0)));
          break;
 * distributed under the License is distributed on an "AS IS" BASIS,
    verify(helper, atLeastOnce())
    // Pick subchannel with random hash does trigger connection by walking the ring
import io.grpc.ConnectivityStateInfo;
    assertThat(result.getSubchannel()).isNull();  // buffer request
    verify(getSubChannel(servers.get(1)), times(expectedTimes)).requestConnection();
    PickSubchannelArgs args = getDefaultPickSubchannelArgs(rpcHash);

  @Test
    deliverSubchannelState(getSubchannel(servers, 2), CSI_CONNECTING);

    assertThat(result.getStatus().isOk()).isFalse();
        return XxHash64.INSTANCE.hashAsciiString("FakeSocketAddress-server1_0");

  @Test
    loadBalancer = new RingHashLoadBalancer(helper, new FakeRandom());
    pickerCaptor.getValue().pickSubchannel(args);
    deliverSubchannelUnreachable(firstSubchannel);
    int expectedTimes = PickFirstLoadBalancerProvider.isEnabledHappyEyeballs()

  protected void deliverSubchannelUnreachable(Subchannel subchannel) {
      });

    List<EquivalentAddressGroup> servers = createWeightedServerAddrs(1);  // one server

                            || !PickFirstLoadBalancerProvider.isEnabledNewPickFirst() ? 2 : 1;
  }
                .setAddresses(servers).setLoadBalancingPolicyConfig(config).build());
    initializeLbSubchannels(config, servers);

    assertThat(result.getStatus().isOk()).isTrue();

    PickSubchannelArgs args = getDefaultPickSubchannelArgs(hashFunc.hashVoid());
    loadBalancer.acceptResolvedAddresses(

import org.junit.Rule;
    deliverSubchannelUnreachable(tfSubchannel);

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    deliverSubchannelState(getSubchannel(servers, 1), CSI_READY);

    deliverSubchannelState(getSubchannel(servers, 1),
          .updateBalancingState(eq(CONNECTING), any(SubchannelPicker.class));
  public void stickyTransientFailure() {
            Status.PERMISSION_DENIED.withDescription("permission denied again")));
  private ArgumentCaptor<SubchannelPicker> pickerCaptor;
    inOrder.verify(helper).updateBalancingState(eq(READY), pickerCaptor.capture());
      return "FakeSocketAddress-" +  name;

    verifyConnection(2);


    List<EquivalentAddressGroup> servers = createWeightedServerAddrs(1, 1, 1);
            Status.UNKNOWN.withDescription("unknown failure")));
    RingHashConfig config = new RingHashConfig(3, 3, CUSTOM_REQUEST_HASH_HEADER);
    // Simulate rpc hash hits one ring entry exactly for server1.
            new PickDetailsConsumer() {});
        return XxHash64.INSTANCE.hashAsciiString("FakeSocketAddress-server0_0");

    }
    RingHashConfig config = new RingHashConfig(3, 3, "dummy-random-hash");
    // Picking subchannel triggers connection.
    verify(subchannelList.get(1)).requestConnection();
        EquivalentAddressGroup eag = new EquivalentAddressGroup(addr);
  private Subchannel getSubChannel(EquivalentAddressGroup eag) {
            headers,

    assertThat(result.getStatus().isOk()).isTrue();

  }
    deliverSubchannelState(subchannelList.get(0),
    // Map each server address to exactly one ring entry.
    assertThat(pickerCaptor.getValue().pickSubchannel(args).getSubchannel())
    initializeLbSubchannels(config, servers);
import java.util.List;

    SubchannelPicker picker = pickerCaptor.getValue();

    verify(helper, times(2)).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
  }
    assertThat(result.getSubchannel()).isNull();
  public void subchannelNotAutoReconnectAfterReenteringIdle() {
    // one in TRANSIENT_FAILURE, three in CONNECTING
    assertThat(result.getStatus().isOk()).isTrue();
    verify(subchannelList.get(2), never()).requestConnection(); // Not one of the first 2
  private static final class FakeRandom implements ThreadSafeRandom {
  private static final String AUTHORITY = "foo.googleapis.com";
    List<EquivalentAddressGroup> addrs = new ArrayList<>();
    // Unhealthy subchannel skipped
    verifyNoMoreInteractions(helper);
    @Override
    }
    verify(helper, never()).updateBalancingState(eq(READY), any(SubchannelPicker.class));

    List<Subchannel> subchannelList =

    deliverSubchannelUnreachable(tfSubchannel);
    //   "FakeSocketAddress-server1_0"
    // ring:
    for (Subchannel sc : subchannels.values()) {
              .build())
    PickFirstLoadBalancerProviderAccessor.setEnableNewPickFirst(true);
        .isEqualTo(Code.UNAVAILABLE);  // with error status for the original server hit by hash
    }
  }
    return getDefaultPickSubchannelArgs(rpcHash);
    Subchannel readySubchannel = getSubchannel(servers, 1);
    pickerCaptor.getValue().pickSubchannel(args);
    deliverSubchannelState(
      addrs.add(eag);
    Status addressesAcceptanceStatus = loadBalancer.acceptResolvedAddresses(
    PickResult result = pickerCaptor.getValue().pickSubchannel(args);
    List<EquivalentAddressGroup> servers = createWeightedServerAddrs(1, 1, 1);
    result = pickerCaptor.getValue().pickSubchannel(args);
    assertThat(picks).containsExactly(subchannel1);
    // Pick subchannel with custom request hash header where the rpc hash hits server1.

    List<EquivalentAddressGroup> servers = createWeightedServerAddrs(1, 1, 1);
    deliverSubchannelState(getSubchannel(servers, 0), CSI_CONNECTING);
import io.grpc.util.AbstractTestHelper;
    deliverSubchannelState(subchannel, CSI_READY);
    List<EquivalentAddressGroup> servers = createWeightedServerAddrs(1);
    @Override
    verify(getSubchannel(servers, 1)).requestConnection();

      Subchannel pickedSubchannel = picker.pickSubchannel(args).getSubchannel();

    assertThat(result.getStatus().isOk()).isTrue();
    inOrder.verify(helper).updateBalancingState(eq(READY), any(SubchannelPicker.class));
import static org.mockito.Mockito.verify;
        ConnectivityStateInfo.forTransientFailure(
  public void allSubchannelsInTransientFailure() {

    assertThat(pickCounts.get(servers.get(0))).isEqualTo(50);
      picks.add(
import io.grpc.SynchronizationContext;
    deliverSubchannelState(subChannelList.get(2), CSI_READY);
    List<EquivalentAddressGroup> servers = createWeightedServerAddrs(1, 1);
  public void deterministicPickWithRequestHashHeader_oneHeaderValue() {
            new PickDetailsConsumer() {});
    double ratio01 = (double) pickCounts.get(servers.get(0)) / pickCounts.get(servers.get(1));
    assertThat(result.getSubchannel().getAddresses()).isEqualTo(servers.get(1));
 *


    PickResult result = picker.pickSubchannel(args);
    //   "FakeSocketAddress-server1_0"
    inOrder.verify(subchannel, never()).requestConnection();
    List<EquivalentAddressGroup> servers = createWeightedServerAddrs(1, 1, 1);

    verify(helper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());

    InOrder inOrder = Mockito.inOrder(helper);
    // Picking subchannel triggers connection. RPC hash hits server0.
    List<EquivalentAddressGroup> updatedServers = new ArrayList<>();
    PickSubchannelArgs args = getDefaultPickSubchannelArgs(rpcHash);
        addrs.add(eag);
    // PickFirst does most of this work. If the test fails, check IS_PETIOLE_POLICY
    // Try value between max signed and max unsigned int

    assertThat(result.getStatus().getCode()).isEqualTo(Code.UNAVAILABLE);
    List<EquivalentAddressGroup> servers = createWeightedServerAddrs(1, 1, 1);
    DO_NOT_RESET_HELPER
      inOrder.verify(helper).updateBalancingState(eq(READY), pickerCaptor.capture());
    if (resetHelper) {
    @Override
              subchannel.getAddresses().getAddresses() + " unreachable")));

        .addEqualityGroup(new RingHashConfig(1, 1, "headerA"))
    verifyConnection(0);
    // Map each server address to exactly one ring entry.
      inOrder.verify(helper).updateBalancingState(eq(READY), pickerCaptor.capture());
      if (doVerifies) {
  public void setUp() {
        new PickSubchannelArgsImpl(
    }

    result = pickerCaptor.getValue().pickSubchannel(args);
    // one in CONNECTING, one in READY
        ConnectivityStateInfo.forTransientFailure(
    assertThat(description).contains("Address: FakeSocketAddress-server1, count: 2");
    InOrder inOrder = Mockito.inOrder(helper);
    }
    @Override
    // Bring all subchannels to READY.
    assertThat(description).startsWith(
  @Test
    List<EquivalentAddressGroup> servers = createWeightedServerAddrs(1, 1);  // server0 and server1

    SubchannelPicker picker = pickerCaptor.getValue();

    verifyConnection(0);
    PickSubchannelArgs args = getDefaultPickSubchannelArgs(hashFunc.hashVoid());
    inOrder.verify(helper).updateBalancingState(eq(CONNECTING), any(SubchannelPicker.class));
import io.grpc.internal.PickFirstLoadBalancerProvider;
    verifyConnection(1);
    deliverSubchannelState(getSubchannel(servers, 1), CSI_READY);
        .testEquals();
    InOrder inOrder = Mockito.inOrder(helper, subchannels1.get(2));
import static io.grpc.ConnectivityState.SHUTDOWN;
    double ratio12 = (double) pickCounts.get(servers.get(1)) / pickCounts.get(servers.get(2));
        ConnectivityStateInfo.forNonError(IDLE));
    }
    deliverSubchannelState(getSubchannel(servers, 1), CSI_CONNECTING);
    // Picking subchannel should not trigger connection per gRFC A61.
    verifyConnection(0);
  @Test
    }
import io.grpc.Metadata;
    Status addressesAcceptanceStatus =
    }

            .setAttributes(args.getAttributes().toBuilder()
 * Licensed under the Apache License, Version 2.0 (the "License");
import static org.mockito.ArgumentMatchers.eq;
  public void subchannelHealthObserved() throws Exception {

  public void hostSelectionProportionalToWeights() {
  }
    assertThat(result.getStatus().getDescription()).isEqualTo("not reachable");
    // Only the new PF policy observes the new separate listener for health
    Map<EquivalentAddressGroup, Integer> pickCounts = new HashMap<>();
  private PickSubchannelArgs getDefaultPickSubchannelArgsForServer(int serverid) {

    inOrder.verify(helper).updateBalancingState(eq(READY), pickerCaptor.capture());
    int expectedTimes = PickFirstLoadBalancerProvider.isEnabledHappyEyeballs()
    // As per gRFC A61, entering TF triggers a proactive connection attempt
  private final Deque<Subchannel> connectionRequestedQueue = new ArrayDeque<>();
  @Test
      deliverSubchannelState(sc, ConnectivityStateInfo.forNonError(SHUTDOWN));
    }
    }
    //   "FakeSocketAddress-server0_0"


    deliverSubchannelState(subchannel, CSI_CONNECTING);
    verifyConnection(1);
import static com.google.common.truth.Truth.assertWithMessage;
    deliverNotFound(subChannelList, 0);
        subChannelList.get(0), subChannelList.get(1), subChannelList.get(2), subChannelList.get(3));


  }
    RingHashConfig config = new RingHashConfig(3, 3, "");
      public void requestConnection() {
    initializeLbSubchannels(config, servers);
    for (int i = 0; i < weights.length; i++) {
            .setAddresses(servers).setLoadBalancingPolicyConfig(config).build());
  public void duplicateAddresses() {
    List<EquivalentAddressGroup> svs1 = createWeightedServerAddrs(1, 1, 1);
      SocketAddress addr = new FakeSocketAddress("server" + i);
        .addEqualityGroup(new RingHashConfig(1, 2, ""))
    RingHashConfig config = new RingHashConfig(10, 100, "");

    verify(getSubchannel(servers, 2), never()).requestConnection();
 *
    verify(helper).createSubchannel(any(CreateSubchannelArgs.class));
        .isEqualTo(Code.UNAVAILABLE);  // with error status for the original server hit by hash
    }
import java.util.Set;
      pickCounts.put(subchannel.getAddresses(), 0);
    // Map each server address to exactly one ring entry.

        new PickDetailsConsumer() {});
  }
    deliverSubchannelState(firstSubchannel, ConnectivityStateInfo.forNonError(IDLE));


    SubchannelPicker picker = pickerCaptor.getValue();
            .updateBalancingState(eq(CONNECTING), any(SubchannelPicker.class));
      }
    List<EquivalentAddressGroup> servers = createWeightedServerAddrs(1, 1, 1);
    initializeLbSubchannels(config, servers, DO_NOT_VERIFY, DO_NOT_RESET_HELPER);
    verifyConnection(2);
    // Create subchannel for the first address

    PickSubchannelArgs args = getDefaultPickSubchannelArgs(hashFunc.hashVoid());
    for (int i = 0; i < 10; i++) {
            Status.UNAVAILABLE.withDescription("unreachable")));
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
    assertThat(subchannels.size()).isEqualTo(0);
 * You may obtain a copy of the License at
  @Test
  }
          returnToIdle = false;
    //   "FakeSocketAddress-server0_0"
    Set<Subchannel> picks = new HashSet<>();
    verify(helper).getAuthority();
  public void tfWithoutConnectingChild_triggersIdleChildConnection() {
import org.junit.runners.JUnit4;
  }
    RingHashConfig config = new RingHashConfig(10, 100, "");
        ConnectivityStateInfo.forTransientFailure(
    // reset subchannel to CONNECTING - shouldn't change anything since PF hides the state change
import static org.mockito.Mockito.never;
import static io.grpc.ConnectivityState.READY;
    for (EquivalentAddressGroup server : servers) {
  @Test

    int expectedCount = PickFirstLoadBalancerProvider.isEnabledNewPickFirst() ? 1 : 2;
  }
  }
    //   "FakeSocketAddress-server2_0"
  public void pickWithRandomHash_allSubchannelsReady() {
            TestMethodDescriptors.voidMethod(),
    assertThat(result.getStatus().isOk()).isTrue();
    verifyConnection(0);
      }
    assertThat(result.getSubchannel()).isSameInstanceAs(subchannel);
            .setAddresses(updatedServers).setLoadBalancingPolicyConfig(config).build());
    Map<Subchannel, LoadBalancer.SubchannelStateListener> healthListeners = new HashMap<>();
    } else {
    // shielding the higher level from the state change.
    List<EquivalentAddressGroup> servers = createWeightedServerAddrs(1, 10, 100); // 1:10:100
    RingHashConfig config = new RingHashConfig(10000, 100000, "");  // large ring
    } else {
      // When the subchannel is being shut down, a SHUTDOWN connectivity state is delivered
    // Bring all subchannels to READY.
  @Before
    assertThat(result.getStatus().getCode())
      @Override
    RingHashConfig config = new RingHashConfig(10, 100, "");
    verifyConnection(PickFirstLoadBalancerProvider.isEnabledNewPickFirst() ? 0 : 1);
    for (Subchannel subchannel : subchannels.values()) {

    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
    }

        verify(helper, times(2)).updateBalancingState(eq(IDLE), any(SubchannelPicker.class));
    PickSubchannelArgs args = getDefaultPickSubchannelArgs(hashFunc.hashVoid());
    inOrder.verifyNoMoreInteractions();

  @Test
    refreshInvokedAndUpdateBS(inOrder, TRANSIENT_FAILURE);
    verifyConnection(1);

    RingHashConfig config = new RingHashConfig(3, 3, CUSTOM_REQUEST_HASH_HEADER);
    // Picking subchannel triggers connection.
    public long nextLong(long bound) {
    RingHashConfig config = new RingHashConfig(3, 3, "");
    SubchannelPicker picker = pickerCaptor.getValue();
  }
  @Test
      inOrder.verify(helper).refreshNameResolution();
      return realToMockSubChannelMap.get(realSubchannel);
    @Override


  private RingHashLoadBalancer loadBalancer;
  }
  }
  }
      reset(helper);
    // All 4 in TF switch to TF
    }

  private static final Attributes.Key<String> CUSTOM_KEY = Attributes.Key.create("custom-key");
  @Test
    // ring:

    // ring:

    // Map each server address to exactly one ring entry.
    verify(helper).updateBalancingState(eq(READY), pickerCaptor.capture());
    // two in CONNECTING
    // Health results lets subchannels go READY
    inOrder.verify(helper).updateBalancingState(eq(IDLE), pickerCaptor.capture());
    // the rpc hash hits server1.
      super(new FakeClock(), syncContext);
      deliverSubchannelState(subchannel, CSI_READY);
      new UncaughtExceptionHandler() {
      }
    verifyConnection(1);
    loadBalancer = new RingHashLoadBalancer(helper);
    servers = createWeightedServerAddrs(Integer.MAX_VALUE + 100L, 100); // (MAX+100):100
        .isEqualTo("[FakeSocketAddress-server0] unreachable");
    if (PickFirstLoadBalancerProvider.isEnabledNewPickFirst()) {
        loadBalancer.acceptResolvedAddresses(

import java.lang.Thread.UncaughtExceptionHandler;
  @Test
  public void skipFailingHosts_pickNextNonFailingHost() {
    public String toString() {
    initializeLbSubchannels(config, servers);

    int counter = 0;
    List<EquivalentAddressGroup> servers = createWeightedServerAddrs(1, 1, 1);
    }

    assertThat(result.getSubchannel()).isNull();

    assertThat(description).contains("Address: FakeSocketAddress-server2, count: 3");
    // ring:
    public boolean equals(Object other) {
    deliverSubchannelState(subchannel, CSI_READY);
    initializeLbSubchannels(config, servers);
  private void refreshInvokedAndUpdateBS(InOrder inOrder, ConnectivityState state) {
    SubchannelPicker picker = pickerCaptor.getValue();
    PickResult result = pickerCaptor.getValue().pickSubchannel(args);
  @Test
    assertThat(result.getSubchannel()).isNull(); // buffer request
        case RESET_SUBCHANNEL_MOCKS:
    assertThat(subchannels).isEmpty();

        .addEqualityGroup(new RingHashConfig(1, 2, "headerB"))
        Subchannel subchannel = super.createSubchannel(args.toBuilder()
    deliverSubchannelState(
    });
    // ring:


    inOrder.verify(helper).refreshNameResolution();
    if (!PickFirstLoadBalancerProvider.isEnabledNewPickFirst()) {
import org.mockito.ArgumentCaptor;
    if (doVerifies) {
    }
    assertThat(result.getStatus().isOk()).isTrue();
  }
    initializeLbSubchannels(config, servers);

    RingHashConfig config = new RingHashConfig(10, 100, "");
import static org.mockito.Mockito.reset;
    clearInvocations(helper);
    }
    assertThat(connectionRequestedQueue.poll()).isNull();
import static org.mockito.AdditionalAnswers.delegatesTo;
    assertThat(result.getStatus().isOk()).isTrue();
    // on an IDLE subchannel because no other subchannel is currently CONNECTING.
    // Picking subchannel when idle triggers connection.

    // Consume calls not relevant for tests that would otherwise fail verifyNoMoreInteractions
  }
import io.grpc.ConnectivityState;
    inOrder.verify(subchannel, times(expectedTimes)).requestConnection();
    }
  private static class FakeSocketAddress extends SocketAddress {
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
          resetHelper = false;
  @Test
    int expectedCount = PickFirstLoadBalancerProvider.isEnabledNewPickFirst() ? 0 : 1;
  }
    verifyConnection(1);

    PickResult result = pickerCaptor.getValue().pickSubchannel(args);
  }

    Subchannel firstSubchannel = getSubchannel(servers, 0);
    verify(helper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    }
    List<EquivalentAddressGroup> servers = createWeightedServerAddrs(1, 1, 1);
    // Bring down server0 to force trying server2.
    PickResult result = pickerCaptor.getValue().pickSubchannel(args);
    Subchannel subchannel1 = subchannels.get(Collections.singletonList(servers.get(1)));


        getSubchannel(servers, 1),
      inOrder.verify(helper).refreshNameResolution();

    //   "FakeSocketAddress-server2_0"
    List<Subchannel> subchannelList = new ArrayList<>();
      throw new UnsupportedOperationException("Should not be called");
      Metadata.Key.of(CUSTOM_REQUEST_HASH_HEADER, Metadata.ASCII_STRING_MARSHALLER);
    deliverSubchannelState(
    assertThat(subchannel.getAddresses()).isEqualTo(servers.get(1));
      if (resetSubchannels) {

        Iterables.getOnlyElement(subchannels.values()), CSI_READY);
  public void deterministicPickWithRequestHashHeader_multipleHeaderValues() {
        TestMethodDescriptors.voidMethod(), new Metadata(),
import static org.mockito.Mockito.atLeast;
    //   "FakeSocketAddress-server2_0"
  }
        healthListeners.put(
    inOrder.verify(helper).updateBalancingState(eq(READY), any(SubchannelPicker.class));
    PickFirstLoadBalancerProviderAccessor.setEnableNewPickFirst(defaultNewPickFirst);
  @Test
  private static List<EquivalentAddressGroup> createRepeatedServerAddrs(long... weights) {

    assertThat(addressesAcceptanceStatus.isOk()).isTrue();


  }
    refreshInvokedAndUpdateBS(inOrder, TRANSIENT_FAILURE);
import static io.grpc.xds.RingHashLoadBalancerTest.InitializationFlags.DO_NOT_VERIFY;
  public void deterministicPickWithNewHostsAdded() {
      deliverSubchannelState(subchannel, CSI_READY);
  @Test

  }
        .updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
    verify(helper, times(3)).updateBalancingState(eq(READY), pickerCaptor.capture());
    InOrder inOrder = Mockito.inOrder(helper, subchannel);
      inOrder.verify(helper).updateBalancingState(eq(READY), any());
import org.mockito.junit.MockitoJUnit;

    assertThat(result.getStatus().isOk()).isTrue();
            Status.UNAVAILABLE.withDescription("unreachable")));
    verify(subchannel0_old).updateAddresses(Collections.singletonList(updatedServers.get(0)));
        ConnectivityStateInfo.forTransientFailure(
    int expectedTimes = PickFirstLoadBalancerProvider.isEnabledNewPickFirst()
      verify(helper, times(servers.size())).createSubchannel(any(CreateSubchannelArgs.class));
    deliverSubchannelState(getSubChannel(servers.get(0)), CSI_CONNECTING);

      Subchannel connectOnce = connectionRequestedQueue.poll();

    RingHashConfig config = new RingHashConfig(3, 3, "");
      }
    InOrder inOrder = Mockito.inOrder(helper,

  }
    }
    List<EquivalentAddressGroup> servers = createWeightedServerAddrs(1, 1, 1);
    Metadata headers = new Metadata();
    RingHashConfig config = new RingHashConfig(3, 3, "");

    FakeSocketAddress(String name) {

          XdsAttributes.ATTR_SERVER_WEIGHT, weights[i]).build();
        .updateBalancingState(eq(TRANSIENT_FAILURE), any(SubchannelPicker.class));
    assertThat(result.getStatus().getDescription())
import java.util.ArrayDeque;
    // Map each server address to exactly one ring entry.
import org.junit.Before;
  }
      EquivalentAddressGroup eag = new EquivalentAddressGroup(addr, attr);
    assertThat(picker.pickSubchannel(getDefaultPickSubchannelArgsForServer(2))).isEqualTo(result);
  @Test
    loadBalancer.shutdown();
import static io.grpc.xds.RingHashLoadBalancerTest.InitializationFlags.STAY_IN_CONNECTING;
        .addEqualityGroup(
    pickerCaptor.getValue().pickSubchannel(args);
    picker = pickerCaptor.getValue();
    deliverSubchannelUnreachable(firstSubchannel);

    reset(helper);
    RingHashConfig config = new RingHashConfig(3, 3, "dummy-random-hash");
    verifyConnection(1);
  }
      ConnectivityStateInfo.forNonError(CONNECTING);

      Attributes attr = Attributes.newBuilder().set(
    List<EquivalentAddressGroup> servers = createWeightedServerAddrs(1, 1);
    refreshInvokedAndUpdateBS(inOrder, TRANSIENT_FAILURE);
              .set(LoadBalancer.HAS_HEALTH_PRODUCER_LISTENER_KEY, true)
  }
    connectionRequestedQueue.clear();
    verify(getSubchannel(servers, 1), never()).requestConnection();
  @Test
    RingHashConfig config = new RingHashConfig(10000, 100000, "");  // large ring
    for (int i = 0; i < 100; ++i) {
    refreshInvokedButNotUpdateBS(inOrder, TRANSIENT_FAILURE);
    inOrder.verify(subChannelList.get(2), never()).requestConnection();
    PickSubchannelArgs args = getDefaultPickSubchannelArgsForServer(0);
import java.util.Collections;
  @Test
 */
 * limitations under the License.
    PickSubchannelArgs args =
    verify(helper).updateBalancingState(eq(READY), pickerCaptor.capture());
@RunWith(JUnit4.class)
      pickCounts.put(addr, pickCounts.get(addr) + 1);
    }
    verify(helper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
      return new ArrayList<>();
  @Test
    for (Subchannel subchannel : subchannels.values()) {
    if (returnToIdle) {
    Status addressesAcceptanceStatus = loadBalancer.acceptResolvedAddresses(
    testHelperInst.deliverSubchannelState(subchannel, state);
    long rpcHash = hashFunc.hashAsciiString("FakeSocketAddress-server0_0");
  // Old PF and new PF reverse calling order of updateBlaancingState and refreshNameResolution

import io.grpc.LoadBalancer.SubchannelPicker;
    assertThat(result.getStatus().isOk()).isTrue();
        default:
    RingHashConfig config = new RingHashConfig(10, 100, "");

    healthListeners.get(subchannel1).onSubchannelState(ConnectivityStateInfo.forNonError(READY));
        ConnectivityStateInfo.forTransientFailure(
    Subchannel subchannel = result.getSubchannel();
    initializeLbSubchannels(config, servers);
import com.google.common.collect.Iterables;

    Subchannel firstSubchannel = getSubchannel(servers, 0);
    verify(helper).updateBalancingState(eq(CONNECTING), any(SubchannelPicker.class));
    verify(helper, times(2)).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
  @Test
      Subchannel pickedSubchannel = picker.pickSubchannel(args).getSubchannel();
        @Override
    verify(getSubchannel(servers, 2), never()).requestConnection();
    initializeLbSubchannels(config, servers);
  }

    PickSubchannelArgs args = getDefaultPickSubchannelArgs(hashFunc.hashVoid());
import io.grpc.util.ForwardingLoadBalancerHelper;
    verify(getSubchannel(servers, 1)).requestConnection();

    verify(helper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());

        ResolvedAddresses.newBuilder()
    verifyConnection(0);
    assertThat(picker.pickSubchannel(getDefaultPickSubchannelArgsForServer(0))).isEqualTo(result);

import io.grpc.LoadBalancer.PickResult;
    Subchannel tfSubchannel = getSubchannel(servers, 0);
    // Per GRFC A61 Picking subchannel should no longer request connections that were failing
    List<EquivalentAddressGroup> servers = createWeightedServerAddrs(1, 1, 1);
    // Map each server address to exactly one ring entry.
      }
  // Old PF and new PF reverse calling order of updateBlaancingState and refreshNameResolution

  }

  }
    if (PickFirstLoadBalancerProvider.isEnabledNewPickFirst()) {
  @After

    protected AbstractTestHelper.TestSubchannel createRealSubchannel(CreateSubchannelArgs args) {
    initializeLbSubchannels(config, servers, DO_NOT_VERIFY);
    PickResult result = pickerCaptor.getValue().pickSubchannel(args);

    inOrder.verify(subchannels1.get(2)).shutdown();
import static io.grpc.ConnectivityState.IDLE;
    assertThat(addressesAcceptanceStatus.isOk()).isFalse();

      updatedServers.add(new EquivalentAddressGroup(addr.getAddresses(), attr));
    initializeLbSubchannels(config, servers);
    }
  private static List<EquivalentAddressGroup> createWeightedServerAddrs(long... weights) {
    }
    reset(helper);
import static org.mockito.Mockito.verifyNoMoreInteractions;
    deliverSubchannelState(
    PickResult result = pickerCaptor.getValue().pickSubchannel(args);

    private final String name;
    RingHashConfig config = new RingHashConfig(10, 100, "");
    // two in TRANSIENT_FAILURE, two in CONNECTING
    initializeLbSubchannels(config, servers);

    deliverSubchannelState(getSubchannel(servers, 1), CSI_CONNECTING);
        case DO_NOT_VERIFY:
import static org.mockito.Mockito.clearInvocations;
    for (Subchannel subchannel : subchannels.values()) {
    new EqualsTester()
    pickerCaptor.getValue().pickSubchannel(args);
package io.grpc.xds;
        Status.UNAVAILABLE.withDescription("unreachable")));
  }
      picks.add(
    // Map each server address to exactly one ring entry.
    for (ChildLbState childLbState : loadBalancer.getChildLbStates()) {
  @Test
        ResolvedAddresses.newBuilder()
      // back to the subchannel state listener.
    // Bring all subchannels to READY.
  private final TestHelper testHelperInst = new TestHelper();
    deliverNotFound(subChannelList, 1);
    RingHashConfig config = new RingHashConfig(10, 100, "");
            TestMethodDescriptors.voidMethod(),
    List<EquivalentAddressGroup> servers = createWeightedServerAddrs(1, 1, 1);
    InOrder inOrder = Mockito.inOrder(helper);
        getSubchannel(servers, 0),
    inOrder.verify(helper, never())
    assertThat(result.getSubchannel().getAddresses()).isEqualTo(servers.get(1));
    inOrder.verify(helper).updateBalancingState(eq(CONNECTING), any(SubchannelPicker.class));
    // Map each server address to exactly one ring entry.
    PickSubchannelArgs args = getDefaultPickSubchannelArgs(rpcHash);
            ResolvedAddresses.newBuilder()
  private Subchannel getSubchannel(List<EquivalentAddressGroup> servers, int serverIndex) {
                subchannel.getAddresses().getAddresses() + "unreachable")));
    inOrder.verify(helper).refreshNameResolution();
    deliverSubchannelState(getSubChannel(servers.get(1)), CSI_READY);

import io.grpc.LoadBalancer.Subchannel;
        ConnectivityStateInfo.forTransientFailure(
    List<EquivalentAddressGroup> servers = createWeightedServerAddrs(1, 1);

/*
        getSubChannel(servers.get(0)),
    assertThat(addressesAcceptanceStatus.isOk()).isFalse();
  private final Map<List<EquivalentAddressGroup>, Subchannel> subchannels = new HashMap<>();
    inOrder.verify(helper).updateBalancingState(eq(CONNECTING), any());
        }
    deliverSubchannelState(subchannel,
    healthListeners.get(subchannel0).onSubchannelState(ConnectivityStateInfo.forNonError(READY));
  public void subchannelLazyConnectUntilPicked() {
    PickResult result = pickerCaptor.getValue().pickSubchannel(args); // activate last subchannel
    return subchannelList;
    PickSubchannelArgs args = getDefaultPickSubchannelArgs(hashFunc.hashVoid());
    assertThat(result.getStatus().isOk()).isFalse();  // fail the RPC
      inOrder.verify(helper).updateBalancingState(eq(READY), any());

import io.grpc.EquivalentAddressGroup;
    PickSubchannelArgs args = getDefaultPickSubchannelArgs(rpcHash);
        ConnectivityStateInfo.forTransientFailure(
  @Test
import java.util.Map;
    headers.put(CUSTOM_METADATA_KEY, "FakeSocketAddress-server1_0");
            CallOptions.DEFAULT,

    // Map each server address to exactly one ring entry.
    // Try a sum of values larger than max unsigned int
    // Map each server address to exactly one ring entry.
    Subchannel subchannel0 = subchannels.get(Collections.singletonList(servers.get(0)));
    RingHashConfig config = new RingHashConfig(3, 3, "");
            Status.PERMISSION_DENIED.withDescription("permission denied")));
      inOrder.verify(helper).updateBalancingState(eq(CONNECTING), any());
    verifyNoMoreInteractions(helper);
    assertThat(addressesAcceptanceStatus.isOk()).isTrue();
  @Test
    }
    assertThat(result.getStatus().getDescription()).isEqualTo("unreachable");

    long rpcHash = hashFunc.hashAsciiString("FakeSocketAddress-server" + serverid + "_0");
    STAY_IN_CONNECTING,
  public void tearDown() {
      }
    }
    verify(helper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
      }
            .setAddresses(servers).setLoadBalancingPolicyConfig(config).build());
import java.util.HashSet;
      Attributes attr = addr.getAttributes().toBuilder().set(CUSTOM_KEY, "custom value").build();
      verify(sc).shutdown();
    verifyConnection(1);
    assertThat(result.getStatus().isOk()).isFalse();  // fail the RPC

  }
          break;
    deliverSubchannelState(getSubchannel(servers, 1), CSI_CONNECTING);
  }
    if (PickFirstLoadBalancerProvider.isEnabledNewPickFirst()) {
    // Map each server address to exactly one ring entry.
    initializeLbSubchannels(config, servers);
        verify(helper, times(2 * servers.size() - 1))
    Subchannel requested = connectionRequestedQueue.poll();

    RingHashConfig config = new RingHashConfig(3, 3, "");
      RingHashTestSubchannel(CreateSubchannelArgs args) {
    result = pickerCaptor.getValue().pickSubchannel(args);
import io.grpc.internal.PickSubchannelArgsImpl;
      for (Subchannel subchannel : subchannels.values()) {
      assertWithMessage("Expected %s new connections, but found %s", times, i)
        return false;
  private static final Metadata.Key<String> CUSTOM_METADATA_KEY =
    verifyConnection(1);
import static com.google.common.truth.Truth.assertThat;
    servers = createWeightedServerAddrs(10, -20, 100); // 10:-20:100
        ConnectivityStateInfo.forNonError(IDLE));
    // Pick subchannel with custom request hash header with multiple values for the same key where
  public void skipFailingHosts_firstTwoHostsFailed_pickNextFirstReady() {

            subchannel, args.getOption(LoadBalancer.HEALTH_CONSUMER_LISTENER_ARG_KEY));
        public void uncaughtException(Thread t, Throwable e) {
  private List<Subchannel> initializeLbSubchannels(RingHashConfig config,

      subchannelList.add(subchannel);
    verify(helper).updateBalancingState(eq(READY), pickerCaptor.capture());
    verify(helper).updateBalancingState(eq(IDLE), pickerCaptor.capture());
    for (Subchannel subchannel : subchannels.values()) {
    // Simulate rpc hash hits one ring entry exactly for server1.
    PickSubchannelArgs args = getDefaultPickSubchannelArgs(hashFunc.hashVoid());
      inOrder.verify(helper).updateBalancingState(eq(state), any());
      verify(helper).updateBalancingState(eq(IDLE), any(SubchannelPicker.class));
        .addEqualityGroup(new RingHashConfig(2, 2, "headerA"))
    // Try a negative value
  }
    assertThat(ratio12).isWithin(0.03).of((double) 10 / 100);
      verify(helper, times(servers.size()))
    List<EquivalentAddressGroup> servers =
    SubchannelPicker picker = pickerCaptor.getValue();
    }

      List<EquivalentAddressGroup> singletonList = Collections.singletonList(server);
    verifyConnection(expectedCount);
    long maxUnsigned = UnsignedInteger.MAX_VALUE.longValue();
    assertThat(pickerCaptor.getValue().pickSubchannel(args).getSubchannel())
    PickResult result = pickerCaptor.getValue().pickSubchannel(args);
    //   "FakeSocketAddress-server1_0"
      protected Helper delegate() {
  public void pickWithRandomHash_atLeastOneSubchannelConnecting() {
    // one in TRANSIENT_FAILURE, one in IDLE
      }
import io.grpc.LoadBalancer.Helper;
    Random random = new Random(1);
    Status addressesAcceptanceStatus = loadBalancer.acceptResolvedAddresses(

import static io.grpc.xds.RingHashLoadBalancerTest.InitializationFlags.RESET_SUBCHANNEL_MOCKS;
        ResolvedAddresses.newBuilder()
    // Map each server address to exactly one ring entry.
    }
  public void nameResolutionErrorWithActiveSubchannels() {
    deliverSubchannelUnreachable(getSubchannel(servers, 2));
    reset(helper);
    initializeLbSubchannels(config, servers);


      inOrder.verify(helper).updateBalancingState(eq(CONNECTING), any());
      inOrder.verify(helper).updateBalancingState(eq(READY), pickerCaptor.capture());
    inOrder.verify(helper).updateBalancingState(eq(READY), any(SubchannelPicker.class));
    for (Subchannel subchannel : subchannels.values()) {
        CallOptions.DEFAULT.withOption(XdsNameResolver.RPC_HASH_KEY, rpcHash),
    deliverSubchannelUnreachable(firstSubchannel);
  }
        case STAY_IN_CONNECTING:
    public long nextLong() {
        getSubchannel(servers, 1),
    loadBalancer.shutdown();

            .setAddresses(svs2).setLoadBalancingPolicyConfig(config).build());
          break;

    private class RingHashTestSubchannel extends AbstractTestHelper.TestSubchannel {
    // send LB the missing address
    random.setSeed(1);
    RingHashConfig config = new RingHashConfig(3, 3, "");
    for (int i = 0; i < 10; i++) {
    healthListeners.get(subchannel0).onSubchannelState(
    verifyConnection(1);
      long hash = hashFunc.hashInt(i);
    // one in CONNECTING, one in IDLE

    InOrder inOrder = Mockito.inOrder(helper);
    PickResult result = pickerCaptor.getValue().pickSubchannel(args);
    PickResult result = pickerCaptor.getValue().pickSubchannel(args);

        .updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
 * See the License for the specific language governing permissions and
  }
    }
    for (EquivalentAddressGroup addr : servers.subList(0, 2)) {  // only server0 and server1 left
    private Subchannel getMockSubchannel(Subchannel realSubchannel) {
    assertThat(result.getStatus().isOk()).isTrue();
    // Bring one subchannel to TRANSIENT_FAILURE.
      PickSubchannelArgs args = getDefaultPickSubchannelArgs(hash);
    public int hashCode() {
        .pickSubchannel(getDefaultPickSubchannelArgs(hashFunc.hashVoid()));
    verify(helper).updateBalancingState(eq(IDLE), pickerCaptor.capture());
        connectionRequestedQueue.offer(getMockSubchannel(this));

    result = pickerCaptor.getValue().pickSubchannel(args);
    PickResult result = pickerCaptor.getValue().pickSubchannel(args);
    AbstractTestHelper.verifyNoMoreMeaningfulInteractions(helper);

        reset(subchannel);

    // Bring one subchannel to CONNECTING.
    loadBalancer.handleNameResolutionError(Status.NOT_FOUND.withDescription("target not found"));

  @Test
        ResolvedAddresses.newBuilder()
    @Override
    // three in TRANSIENT_FAILURE, one in READY
            .setAddresses(servers).setLoadBalancingPolicyConfig(config).build());

        .isSameInstanceAs(subchannel);
    //   "FakeSocketAddress-server1_0"
            Status.UNAVAILABLE.withDescription("unreachable")));
    Metadata headers = new Metadata();



  public void firstSubchannelConnecting() {

    deliverSubchannelUnreachable(firstSubchannel);
    //   "FakeSocketAddress-server2_0"
    // reset inOrder to include all the childLBs now that they have been created
  }

  }
    initializeLbSubchannels(config, servers);

    assertThat(result.getSubchannel().getAddresses()).isEqualTo(servers.get(1));
      assertThat(addressesAcceptanceStatus.isOk()).isTrue();
    assertThat(result.getStatus().isOk()).isTrue();
  private class TestHelper extends AbstractTestHelper {
    return addrs;
    deliverNotFound(subChannelList, 2);

    boolean resetHelper = true;
    PickResult result = pickerCaptor.getValue().pickSubchannel(mock(PickSubchannelArgs.class));
            .setAddresses(servers).setLoadBalancingPolicyConfig(config).build());

    // Activate them all to create the child LB and subchannel

    PickSubchannelArgs args = getDefaultPickSubchannelArgs(hashFunc.hashVoid());


    deliverSubchannelState(
    Status addressesAcceptanceStatus = loadBalancer.acceptResolvedAddresses(
    for (InitializationFlags flag : initFlags) {
    PickResult result = picker.pickSubchannel(args);
    Subchannel firstSubchannel = getSubchannel(servers, 0);

    }
            ResolvedAddresses.newBuilder()
  public void nameResolutionErrorWithNoActiveSubchannels() {

      deliverSubchannelState(subchannel, CSI_READY);
        ConnectivityStateInfo.forTransientFailure(


    verifyConnection(1);
import io.grpc.Attributes;
    verifyConnection(0);
    return subchannels.get(Collections.singletonList(servers.get(serverIndex)));
}
    boolean doVerifies = true;
      List<EquivalentAddressGroup> servers, InitializationFlags... initFlags) {
    assertThat(result.getStatus().isOk()).isTrue();
    //   "FakeSocketAddress-server1_0"
    assertThat(result.getSubchannel().getAddresses()).isEqualTo(servers.get(1));  // with server1
    // Bring one subchannel to TRANSIENT_FAILURE.

    List<EquivalentAddressGroup> servers = createWeightedServerAddrs(1, 1, 1);
    deliverSubchannelUnreachable(getSubchannel(servers, 2));
        initializeLbSubchannels(config, servers, RESET_SUBCHANNEL_MOCKS);


    PickResult result = pickerCaptor.getValue().pickSubchannel(args);
            new RingHashConfig(1, 2, "headerA"),
        ConnectivityStateInfo.forTransientFailure(Status.UNAVAILABLE.withDescription("oh no")));
    }
    verify(subchannel1_old).updateAddresses(Collections.singletonList(updatedServers.get(1)));

    inOrder.verify(subChannelList.get(2), never()).requestConnection();
    //   "FakeSocketAddress-server2_0"

import org.junit.After;
          .pickSubchannel(getDefaultPickSubchannelArgs(hashFunc.hashVoid()));
    assertThat(result.getSubchannel()).isNull();

  private void deliverNotFound(List<Subchannel> subChannelList, int index) {
      childLbState.getCurrentPicker()
    loadBalancer = new RingHashLoadBalancer(new ForwardingLoadBalancerHelper() {
    Map<EquivalentAddressGroup, Integer> pickCounts = new HashMap<>();
    }
    verify(helper, atLeast(1))

    long rpcHash = hashFunc.hashAsciiString("FakeSocketAddress-server1_0");


    verify(helper).createSubchannel(any(CreateSubchannelArgs.class));
            Status.UNAVAILABLE.withDescription("also not found")));
    // Bring all subchannels to READY so that next pick always succeeds.
    }
    public TestHelper() {
    verify(helper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    @Override
  }
    Subchannel tfSubchannel = getSubchannel(servers, 0);
  }
    // Verify the distribution is uniform where server0 and server1 are exactly picked 50 times.
    return new PickSubchannelArgsImpl(
  public void pickWithRandomHash_firstSubchannelInTransientFailure_remainingSubchannelsIdle() {
    inOrder.verify(helper, times(2)).updateBalancingState(eq(READY), pickerCaptor.capture());


      Subchannel subchannel = subchannels.get(singletonList);

      clearInvocations(connectOnce);
    // Map each server address to exactly one ring entry.

    PickSubchannelArgs args = getDefaultPickSubchannelArgs(hashFunc.hashVoid());
    // Map each server address to exactly one ring entry.
    PickSubchannelArgs args = getDefaultPickSubchannelArgs(hashFunc.hashVoid());
import static io.grpc.xds.RingHashLoadBalancerTest.InitializationFlags.DO_NOT_RESET_HELPER;
    SubchannelPicker picker1 = pickerCaptor.getValue();
    boolean resetSubchannels = false;
            .setAddresses(servers).setLoadBalancingPolicyConfig(config).build());
  public void tfWithReadyChild_doesNotTriggerIdleChildConnection() {
import io.grpc.LoadBalancer.PickSubchannelArgs;
  private static final ConnectivityStateInfo CSI_CONNECTING =

    initializeLbSubchannels(new RingHashConfig(10, 100, ""), servers);
    long rpcHash = hashFunc.hashAsciiString("FakeSocketAddress-server1_0");

      return name.equals(((FakeSocketAddress) other).name);
    assertThat(result.getStatus().isOk()).isTrue();
import org.mockito.junit.MockitoRule;
  public void firstSubchannelIdle() {
    verify(helper).getSynchronizationContext();
        new PickSubchannelArgsImpl(
    verify(helper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
    Subchannel subchannel1_old = getSubchannel(servers, 1);
      pickCounts.put(subchannel.getAddresses(), 0);
            Status.UNAVAILABLE.withDescription(

    // Bring all subchannels to TRANSIENT_FAILURE.
    //   "FakeSocketAddress-server0_0"
    RingHashConfig config = new RingHashConfig(10, 100, "");
    deliverSubchannelState(getSubchannel(servers, 1), CSI_CONNECTING);
  public final MockitoRule mocks = MockitoJUnit.rule();
    // Bring all subchannels to READY.
    // Map each server address to exactly one ring entry.

  }
    assertThat(picks).containsExactly(subchannel0, subchannel1);

    }
    for (Subchannel subchannel : subchannels.values()) {
          picker.pickSubchannel(getDefaultPickSubchannelArgs(random.nextLong())).getSubchannel());
    RESET_SUBCHANNEL_MOCKS,

      @Override
    }
  enum InitializationFlags {
    List<EquivalentAddressGroup> servers = createWeightedServerAddrs(1, 1, 1);
      EquivalentAddressGroup addr = pickedSubchannel.getAddresses();
      } else {
    initializeLbSubchannels(config, servers);

    verifyConnection(0);
    Subchannel subchannel = result.getSubchannel();
    @Override
import static io.grpc.ConnectivityState.TRANSIENT_FAILURE;
    List<EquivalentAddressGroup> servers = createWeightedServerAddrs(1, 1, 1, 1);
    // Picking again triggers reconnection.
            .setAddresses(servers).setLoadBalancingPolicyConfig(config).build());
    initializeLbSubchannels(config, servers);
    Subchannel subchannel0_old = getSubchannel(servers, 0);
  }
  private final SynchronizationContext syncContext = new SynchronizationContext(
    assertThat(result.getStatus().getDescription()).isEqualTo("unreachable");
        ResolvedAddresses.newBuilder()
    verify(helper, atLeastOnce()).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());

    PickSubchannelArgs args =
        ResolvedAddresses.newBuilder()
    RingHashConfig config = new RingHashConfig(10, 100, "");
import io.grpc.Status.Code;
/** Unit test for {@link io.grpc.LoadBalancer}. */
        deliverSubchannelState(subchannel, ConnectivityStateInfo.forNonError(IDLE));
      @Override
        getSubchannel(servers, 2),
      }
import io.grpc.testing.TestMethodDescriptors;
    }
import static org.mockito.Mockito.times;
    List<EquivalentAddressGroup> servers = createWeightedServerAddrs(1, 1, 1);
    // Simulate server1 becomes READY.
    servers = createWeightedServerAddrs(1, 1, 1, 1, 1);  // server2, server3, server4 added
      return subchannels;
      verify(subchannel).shutdown();


import io.grpc.LoadBalancer;
    deliverSubchannelState(
    PickSubchannelArgs args = getDefaultPickSubchannelArgs(hashFunc.hashVoid());
    reset(helper);
    return subchannels.get(Collections.singletonList(eag));
    RingHashConfig config = new RingHashConfig(2, 2, "dummy-random-hash");
    initializeLbSubchannels(config, servers);

    initializeLbSubchannels(config, servers);
    // Now connecting to server1.

    verify(helper).updateBalancingState(eq(READY), any(SubchannelPicker.class));
    inOrder.verify(subchannel).requestConnection();

import java.util.Random;
    PickResult result = picker1.pickSubchannel(args);
    verify(subchannelList.get(0), never()).requestConnection(); // In TF
