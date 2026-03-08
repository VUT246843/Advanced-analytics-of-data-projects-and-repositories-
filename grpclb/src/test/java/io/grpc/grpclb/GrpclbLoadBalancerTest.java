    Metadata headers4 = new Metadata();
        new ServerEntry("127.0.0.1", 2010, "TOKEN2"));
        new ServerEntry("127.0.0.1", 2010, "token0002"));
        createResolvedBalancerAddresses(1));

    inOrder.verify(helper).createSubchannel(createSubchannelArgsCaptor.capture());
        grpclbBalancerList,
        grpclbBalancerList,
        .returnSubchannel(same(subchannel2), eq(ConnectivityStateInfo.forNonError(IDLE)));

            "WARNING: [grpclb-<api.google.com>] "
    inOrder.verify(lbRequestObserver).onNext(
    InOrder inOrder =
      // RPC error status includes message of balancer RPC timeout
        }
import com.google.protobuf.ByteString;
    // RPC error status includes message of fallback requested by balancer
        .updateBalancingState(any(ConnectivityState.class), any(SubchannelPicker.class));
        @Override
    balancer.requestConnection();
    for (Subchannel subchannel : mockSubchannels) {
    // Create balancer and backend addresses
    // Recycle all subchannels
    PickResult pick2 = picker.pickSubchannel(args);
    deliverSubchannelState(subchannel1, ConnectivityStateInfo.forNonError(READY));
    assertEquals(1, fakeClock.numPendingTasks(LB_RPC_RETRY_TASK_FILTER));
    deliverResolvedAddresses(backendList, grpclbBalancerList);
    helperInOrder.verify(helper, atLeast(1))
    Subchannel subchannel1 = mockSubchannels.poll();
        .updateBalancingState(any(ConnectivityState.class), any(SubchannelPicker.class));
      assertThat(result.getStatus().getCode())
  @Test
    Metadata headers2 = new Metadata();
      @Override
import io.grpc.grpclb.GrpclbState.ChildLbPickerEntry;
    // Name resolver sends new resolution results with new backend addr but no balancer addr
        assertTrue(channel + " is shutdown", channel.isShutdown());
    assertThat(picker0.dropList).containsExactly(null, null);
        fakeClock.getTimeProvider(),
    logs.clear();
    syncContext.execute(new Runnable() {

    verify(subchannel).requestConnection();
        Iterables.getOnlyElement(fakeClock.getPendingTasks(LOAD_REPORTING_TASK_FILTER));
                ClientStats.newBuilder(expectedReport)
    assertThat(mockSubchannels).hasSize(1);
    inOrder.verify(helper, never()).createSubchannel(any(CreateSubchannelArgs.class));
        public boolean shouldAccept(Runnable command) {
    lbResponseObserver.onNext(buildLbResponse(backends1));

        .createOobChannel(ArgumentMatchers.<EquivalentAddressGroup>anyList(), anyString());
    PickResult result = picker.pickSubchannel(mock(PickSubchannelArgs.class));
    // 3rd report includes pick3's upstart

            InitialLoadBalanceRequest.newBuilder().setName(SERVICE_AUTHORITY).build())
  }
    lbResponseObserver.onNext(buildLbResponse(backends1));
        ClientStats.newBuilder().build());
    inOrder.verify(helper, atLeast(1)).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());


        null, new DropEntry(getLoadRecorder(), "token0003"), null);
        eq(new EquivalentAddressGroup(backends1.get(0).addr, LB_BACKEND_ATTRS)),
    StreamObserver<LoadBalanceResponse> lbResponseObserver = lbResponseObserverCaptor.getValue();
        .takeOrCreateSubchannel(any(EquivalentAddressGroup.class), any(Attributes.class));
      fallbackTestVerifyUseOfFallbackBackendLists(
  private ArgumentCaptor<SubchannelPicker> pickerCaptor;

  public void grpclbWorking() {
      // A new stream is created
    // pick3 has sent out headers
    deliverSubchannelState(subchannel, ConnectivityStateInfo.forNonError(READY));
import io.grpc.lb.v1.LoadBalanceRequest;
    verifyNoMoreInteractions(args);

import java.util.concurrent.ScheduledExecutorService;
        grpclbBalancerList,
    subtestGrpclbFallbackTimeout(false, 12345);
    IdleSubchannelEntry entry = new IdleSubchannelEntry(subchannel, syncContext);
    StreamObserver<LoadBalanceResponse> lbResponseObserver = lbResponseObserverCaptor.getValue();
public class GrpclbLoadBalancerTest {
        eq(LoadBalanceRequest.newBuilder().setInitialRequest(
    // Child pick_first eagerly connects, so initial state is CONNECTING (not IDLE)
      oobAddr.add(new EquivalentAddressGroup(lb.getAddresses(), attrs));
    subtestGrpclbFallbackConnectionLost(false, true);
    assertSame(subchannel1, pick1.getSubchannel());
  }
    verify(subchannelPool).returnSubchannel(same(subchannel1), same(errorState1));
    // ROUND_ROBIN: create one subchannel per server
    logs.clear();
            ));
      if (fakeLbServer != null) {
                    .build())
import io.grpc.ChannelLogger;
  @Test
    fallbackTestVerifyUseOfFallbackBackendLists(inOrder, backendList);
    assertThat(oobChannel.isShutdown()).isTrue();

      deliverSubchannelState(subchannel, ConnectivityStateInfo.forNonError(READY));
    long loadReportIntervalMillis = 1983;
    verify(helper).createOobChannel(eq(xattr(grpclbBalancerList)),
    inOrder.verify(lbRequestObserver).onNext(
    inOrder.verify(helper, atLeast(1))
        eq(LoadBalanceRequest.newBuilder().setInitialRequest(
  }
    verify(mockLbService).balanceLoad(lbResponseObserverCaptor.capture());
        new ServerEntry("127.0.0.1", 2000, "token0001"),
    verify(subchannel, times(2)).requestConnection();
        eq(new EquivalentAddressGroup(backends1.get(0).addr, LB_BACKEND_ATTRS)),
        readyEntry.getChildPicker().pickSubchannel(mock(PickSubchannelArgs.class));
  }
    PickSubchannelArgs args = mock(PickSubchannelArgs.class);
    StreamObserver<LoadBalanceResponse> lbResponseObserver = lbResponseObserverCaptor.getValue();

    StreamObserver<LoadBalanceRequest> lbRequestObserver = lbRequestObservers.poll();

        "DEBUG: [grpclb-<api.google.com>] Got an LB response: " + buildLbResponse(backends2))
    verify(helper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
    verify(lbRequestObserver, never()).onCompleted();
    assertThat(errorPicker.pickList)
            new EquivalentAddressGroup(
  public void grpclbFallback_timeout_serverListReceivedBeforeTimerExpires() {
    assertEquals(1, fakeClock.numPendingTasks(LOAD_REPORTING_TASK_FILTER));
      cancellableContext.detach(prevContext);
  @Test
    }
    verify(subchannelPool, never())
    assertThat(logs)
    assertEquals(1, fakeOobChannels.size());
            .setNumCallsFinished(2)
    inOrder.verify(helper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
    assertEquals(1, lbRequestObservers.size());
      this.token = token;
    ChildLbPickerEntry readyEntry = (ChildLbPickerEntry) picker2.pickList.get(0);

      list.add(new EquivalentAddressGroup(addr, lbAttributes(lbAuthority(i))));
    RoundRobinPicker picker4 = (RoundRobinPicker) pickerCaptor.getValue();
        updatedEntry.getChildPicker().pickSubchannel(mock(PickSubchannelArgs.class));
          new ServerEntry("127.0.0.1", 2011, "token0004"));
    assertThat(

import java.util.concurrent.TimeUnit;
              .build()));
    // Then breaks the RPC
import io.grpc.lb.v1.FallbackResponse;
    tracer5.outboundHeaders();
    List<ServerEntry> serverList = Arrays.asList(
    }
      @Override
        .returnSubchannel(any(Subchannel.class), any(ConnectivityStateInfo.class));
  private void deliverResolvedAddresses(
import static io.grpc.ConnectivityState.IDLE;

    // Will reset the retry sequence and retry immediately, because balancer has responded.
  @Test
        new BackendEntry(subchannel2, getLoadRecorder(), "token0002"));



  public void grpclbUpdatedAddresses_reconnectOnAuthorityChange() {
    assertThat(result.getStatus().getCode()).isEqualTo(Code.UNAVAILABLE);
  public void roundRobinPickerNoDrop() {
        .containsExactly(
        .updateBalancingState(any(ConnectivityState.class), any(SubchannelPicker.class));
    assertThat(picker2.dropList).containsExactly(null, null);
        eq(LoadBalanceRequest.newBuilder().setInitialRequest(

        Collections.<EquivalentAddressGroup>emptyList());
    // PICK_FIRST doesn't use subchannelPool
    // Simulate a race condition where the task has just started when it's cancelled
        .returnSubchannel(same(subchannel2), eq(ConnectivityStateInfo.forNonError(READY)));
    assertEquals(1, fakeOobChannels.size());

  private List<Subchannel> fallbackTestVerifyUseOfBalancerBackendLists(
    // Fail the retry after spending 4ns
import static org.junit.Assert.assertEquals;
              };
                    .set(GrpclbConstants.ATTR_LB_ADDR_AUTHORITY, "fake-authority-1")
    List<ServerEntry> backends1 = Arrays.asList(
    verify(helper, times(4)).refreshNameResolution();
    List<EquivalentAddressGroup> backendList = createResolvedBackendAddresses(2);
    StreamObserver<LoadBalanceRequest> lbRequestObserver = lbRequestObservers.poll();
    assertEquals(1, lbRequestObservers.size());
  private static class ServerEntry {

      public void run() {
    inOrder.verify(helper).updateBalancingState(eq(READY), pickerCaptor.capture());
        grpclbBalancerList, GrpclbConfig.create(Mode.PICK_FIRST));
    PickSubchannelArgs args3 = mock(PickSubchannelArgs.class);
    assertEquals(0, fakeClock.numPendingTasks(LB_RPC_RETRY_TASK_FILTER));
        subchannel3.getAddresses());
        new GrpclbClientLoadRecorder(fakeClock.getTimeProvider());
  }
        any(Attributes.class));
    @Override
    Subchannel subchannel2 = mockSubchannels.poll();
      inOrder.verify(helper, never())
    verify(subchannelPool, never())
      }
    deliverSubchannelState(subchannel1, ConnectivityStateInfo.forNonError(IDLE));
    return oobAddr;
    final InetSocketAddress addr;
    PickResult pick1 = picker.pickSubchannel(args);

    // subchannel2 becomes READY and makes it into the list
  private static LoadBalanceResponse buildLbFallbackResponse() {
        .returnSubchannel(same(subchannel3), any(ConnectivityStateInfo.class));

  @Test
    List<EquivalentAddressGroup> grpclbBalancerList = createResolvedBalancerAddresses(1);
    inOrder.verifyNoMoreInteractions();
    assertThat(picker0.pickList.get(0)).isInstanceOf(ChildLbPickerEntry.class);
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
    assertThat(picker4.pickList).containsExactly(BUFFER_ENTRY);
    for (Subchannel subchannel : subchannels) {
          }
        LoadBalanceRequest.newBuilder()
        eq(LoadBalanceRequest.newBuilder().setInitialRequest(
    balancer.shutdown();
                InitialLoadBalanceRequest.newBuilder().setName(SERVICE_AUTHORITY).build())
    RoundRobinPicker picker0 = (RoundRobinPicker) pickerCaptor.getValue();
/*
    assertThat(logs).contains("INFO: [grpclb-<api.google.com>] Using fallback backends");
    assertThat(logs).containsExactly(
    inOrder.verify(helper, atLeast(1)).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
 * you may not use this file except in compliance with the License.
    @Override
      for (ManagedChannel channel : oobChannelTracker) {
    lbResponseObserver.onNext(buildLbResponse(backends1));
    fakeClock.forwardTime(timeout, TimeUnit.MILLISECONDS);
  }
        .setInitialResponse(

      verify(lbRequestObserver).onNext(
              FakeSubchannel.class,
    List<EquivalentAddressGroup> grpclbBalancerList = createResolvedBalancerAddresses(1);

    InOrder inOrder = inOrder(helper);
      BackendEntry backend;
    // GrpclbState will be shutdown, and a new one will be created
        eq(new EquivalentAddressGroup(backends1.get(1).addr, LB_BACKEND_ATTRS)),

  @Test

    assertThat(headers1.getAll(GrpclbConstants.TOKEN_METADATA_KEY)).containsExactly("LBTOKEN0001");
    verify(subchannelPool)
import static com.google.common.base.Preconditions.checkNotNull;
    public void updateBalancingState(
    assertThat(picker0.pickList).containsExactly(BUFFER_ENTRY);
        backendList, grpclbBalancerList, GrpclbConfig.create(Mode.PICK_FIRST, null, timeout));

    StreamObserver<LoadBalanceResponse> lbResponseObserver = lbResponseObserverCaptor.getValue();
  }

    inOrder.verify(subchannelPool).takeOrCreateSubchannel(

      }

        any(Attributes.class));

    // The child LB policy internally calls updateAddresses on the subchannel
          @SuppressWarnings("unchecked")
    deliverSubchannelState(subchannel4, ConnectivityStateInfo.forNonError(READY));

    // The pick from the new stream will be included in the report
import java.util.Arrays;
package io.grpc.grpclb;
    // No fallback timer would be started as we already started to use fallback backends.


    assertEquals(1, fakeClock.numPendingTasks(FALLBACK_MODE_TASK_FILTER));
    assertThat(picker0.pickList).containsExactly(BUFFER_ENTRY);
            .setNumCallsStarted(1)  // pick4
      // Going into fallback
    lbResponseObserver.onError(Status.UNAVAILABLE.asException());
        fakeLbServer.shutdownNow();
                .setClientStatsReportInterval(Durations.fromMillis(loadReportIntervalMillis)))
    lbResponseObserver.onNext(buildLbResponse(backends1));
    when(args3.getHeaders()).thenReturn(headers3);
    for (int i = 0; i < n; i++) {
    // Simulate receiving LB response
    assertThat(picker10.dropList).isEmpty();
    // that picker is associated with the previous stream.
        .returnSubchannel(same(subchannel1), eq(ConnectivityStateInfo.forNonError(IDLE)));
    InOrder inOrder = inOrder(helper);
import io.grpc.LoadBalancer.PickSubchannelArgs;
    for (EquivalentAddressGroup lb : lbAddr) {
    inOrder.verify(helper).updateBalancingState(eq(IDLE), pickerCaptor.capture());

    assertEquals(1, fakeOobChannels.size());
    deliverResolvedAddresses(Collections.<EquivalentAddressGroup>emptyList(), grpclbBalancerList);
    assertThat(picker7.dropList).containsExactly(
import org.mockito.junit.MockitoJUnit;
            .addCallsFinishedWithDrop(
    inOrder.verify(helper).createOobChannel(eq(xattr(grpclbBalancerList)),
    assertEquals(

    verify(helper).updateOobChannelAddresses(eq(oobChannel), eq(xattr(grpclbBalancerList2)));
  public void grpclbFallback_noBalancerAddress() {
    deliverSubchannelState(subchannel3, ConnectivityStateInfo.forNonError(READY));
              balancer.shutdown();
    Subchannel subchannel2 = mockSubchannels.poll();
    InOrder inOrder = inOrder(lbRequestObserver);
    inOrder.verify(mockLbService).balanceLoad(any(StreamObserver.class));
    PickSubchannelArgs args4 = mock(PickSubchannelArgs.class);
        GrpclbConfig.create(Mode.ROUND_ROBIN));

    verify(helper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());

    PickSubchannelArgs args1 = mock(PickSubchannelArgs.class);
    inOrder.verify(subchannelPool).takeOrCreateSubchannel(
    }
        .returnSubchannel(same(subchannel1), eq(ConnectivityStateInfo.forNonError(IDLE)));
        .startsWith(GrpclbState.NO_FALLBACK_BACKENDS_STATUS.getDescription());
  public void grpclbFallback_timeout_timerExpires() {
    deliverNameResolutionError(error);
      Attributes.newBuilder().set(GrpclbConstants.ATTR_LB_PROVIDED_BACKEND, true).build();
    verify(subchannel).requestConnection();


  }
    inOrder.verifyNoMoreInteractions();
    inOrder.verify(helper).updateBalancingState(eq(READY), pickerCaptor.capture());
    InOrder inOrder = inOrder(mockLbService, backoffPolicyProvider, backoffPolicy1);
    verify(subchannel, times(1)).requestConnection();
        new BackendEntry(subchannel2, getLoadRecorder(), "token0002"))
    PickSubchannelArgs args = mock(PickSubchannelArgs.class);
    }
    assertThat(picker10.pickList)
    fakeClock.forwardTime(timeout - 1, TimeUnit.MILLISECONDS);
    // Let subchannels be connected
    return Attributes.newBuilder()
import static org.mockito.ArgumentMatchers.same;
import org.mockito.junit.MockitoRule;
                mock(StreamObserver.class);
  @Test
  @Test

    verify(backoffPolicy1, times(2)).nextBackoffNanos();
    deliverSubchannelState(subchannel3, ConnectivityStateInfo.forNonError(READY));
    if (timerExpires) {
    Metadata headers = new Metadata();
  public void grpclbFallback_noTimerWhenAlreadyInFallback() {
        new ServerEntry("127.0.0.1", 2010, "token0002"));

    assertEquals(1, lbRequestObservers.size());
    }
        new BackendEntry(subchannel3, getLoadRecorder(), "token0003"),
        .updateBalancingState(any(ConnectivityState.class), any(SubchannelPicker.class));
  public void grpclbFallback_allLost() {

    assertThat(picker0.pickList).hasSize(1);

        .setFallbackResponse(FallbackResponse.newBuilder().build())
    // TODO(ejona): Support varying authorities
          new ServerEntry("127.0.0.1", 2001, "token0003"),
    assertThat(pick.getSubchannel()).isNull(); // BUFFERing while IDLE
      InOrder inOrder, List<ServerEntry> servers) {
    lbResponseObserver.onNext(buildLbResponse(backends));
    assertEquals(1, lbRequestObservers.size());
        eq(LoadBalanceRequest.newBuilder().setInitialRequest(
    verify(lbRequestObserver).onNext(

    assertEquals(
  // The tasks are wrapped by SynchronizationContext, so we can't compare the types
            new FakeSocketAddress("fake-address-3"),


        GrpclbConfig.create(Mode.ROUND_ROBIN, null, timeout));
    verify(subchannelPool).takeOrCreateSubchannel(
        inOrder.verify(helper).refreshNameResolution();
    assertSame(DROP_PICK_RESULT, pick6);

    // Switch subchannel1 to IDLE, then to CONNECTING, which are ignored since the previous
    verify(helper, never())
        new BackendEntry(subchannel1, getLoadRecorder(), "token0001"),
    RoundRobinPicker picker1 = (RoundRobinPicker) pickerCaptor.getValue();
    assertEquals(1983, scheduledTask.getDelay(TimeUnit.MILLISECONDS));
    deliverSubchannelState(subchannel3, ConnectivityStateInfo.forNonError(CONNECTING));
        .returnSubchannel(same(subchannel2), eq(ConnectivityStateInfo.forNonError(IDLE)));
    assertEquals(0, fakeClock.forwardTime(loadReportIntervalMillis - 1, TimeUnit.MILLISECONDS));
      inOrder.verify(subchannelPool).takeOrCreateSubchannel(eq(addr), any(Attributes.class));

  }
    balancer.shutdown();
    // Switch to PICK_FIRST
            .build()));

    assertThat(picker2.dropList).containsExactly(null, null);
    inOrder.verify(helper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
    lbResponseObserver.onNext(buildInitialResponse());
    PickResult failureResult =
    fakeClock.forwardNanos(100 - 1);
    RoundRobinPicker picker0 = (RoundRobinPicker) pickerCaptor.getValue();
    // Initially we only get backend addresses without any LB ones. This should get us to use
        failureEntry.getChildPicker().pickSubchannel(mock(PickSubchannelArgs.class));
        new ServerEntry("127.0.0.1", 2000, "token0001"),
        eq(new EquivalentAddressGroup(backends1.get(1).addr, LB_BACKEND_ATTRS)),
  @Test
        .returnSubchannel(same(subchannel3), eq(ConnectivityStateInfo.forNonError(READY)));
            InitialLoadBalanceRequest.newBuilder().setName(SERVICE_AUTHORITY).build())
        .takeOrCreateSubchannel(any(EquivalentAddressGroup.class), any(Attributes.class));
    return fallbackTestVerifyUseOfBackendLists(inOrder, addrs, null);
    inOrder.verify(helper).createSubchannel(createSubchannelArgsCaptor.capture());
    assertEquals(1, lbRequestObservers.size());
    lbResponseObserver.onNext(buildInitialResponse(loadReportIntervalMillis));
      }
    inOrder.verify(helper, atLeast(0)).getScheduledExecutorService();
    PickSubchannelArgs args3 = mock(PickSubchannelArgs.class);
 * Licensed under the Apache License, Version 2.0 (the "License");
    List<EquivalentAddressGroup> oobAddr = new ArrayList<>(lbAddr.size());
    // Load reporting task is scheduled
    ClientStreamTracer tracer5 =
  public void pickFirstMode_defaultTimeout_fallback() throws Exception {
    public void updateOobChannelAddresses(ManagedChannel channel, EquivalentAddressGroup eag) {
    RoundRobinPicker picker1 = (RoundRobinPicker) pickerCaptor.getValue();
  }
            new EquivalentAddressGroup(backends1.get(0).addr, eagAttrsWithToken("token0001")),
    inOrder.verify(helper, atLeast(0)).getScheduledExecutorService();
            "DEBUG: [grpclb-<api.google.com>] Got an LB response: " + buildLbResponse(backends1))
  public void grpclbFallback_allLost_failToFallback() {
    inOrder.verify(helper, atLeast(1)).updateBalancingState(eq(READY), pickerCaptor.capture());
    deliverResolvedAddresses(backendList, grpclbBalancerList);
    /////////////////////////////////
import io.grpc.SynchronizationContext;
    verify(subchannel3).requestConnection();
    assertThat(logs).containsExactly(
    List<DropEntry> dropList = Arrays.asList(null, d);
    public void updateOobChannelAddresses(ManagedChannel channel,
      @Nullable List<String> tokens) {
    verify(args5).getHeaders();
    assertThat(result.getStatus().getCode()).isEqualTo(Code.UNAVAILABLE);
  // Fallback outside of the initial timeout, where all connections are lost.
    Subchannel subchannel2 = mockSubchannels.poll();
    assertEquals(1, fakeClock.numPendingTasks(FALLBACK_MODE_TASK_FILTER));
    inOrder.verify(mockLbService).balanceLoad(lbResponseObserverCaptor.capture());


        eq(new EquivalentAddressGroup(backend1a.addr, LB_BACKEND_ATTRS)),
    PickSubchannelArgs args = mock(PickSubchannelArgs.class);
      // Exit fallback mode or cancel fallback timer when receiving a new server list from balancer
    lbRequestObserver = lbRequestObservers.poll();

    // RPC error status includes error of balancer stream
    fakeClock.forwardNanos(9);
  }
    verify(mockLbService).balanceLoad(lbResponseObserverCaptor.capture());
    tracer5.streamClosed(Status.OK);
    public Subchannel createSubchannel(CreateSubchannelArgs args) {
  }
    fakeLbServer = InProcessServerBuilder.forName("fakeLb")
    assertEquals(1, fakeOobChannels.size());

    verify(subchannel).updateAddresses(
        .build();
    deliverResolvedAddresses(backendList, Collections.<EquivalentAddressGroup>emptyList());
      ManagedChannel channel =
            new EquivalentAddressGroup(
    Status error = Status.UNAVAILABLE.withDescription("error");
    lbRequestObserver = lbRequestObservers.poll();
    deliverSubchannelState(subchannel1, errorState1);
                    .set(EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE, "fake-authority-1")

    inOrder.verify(helper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
    // child pick_first eagerly connects, so initial state is CONNECTING

    // 1 out of 2 requests are to be dropped
    verify(lbRequestObserver).onNext(
    List<ServerEntry> backends2 = Arrays.asList(
        new BackendEntry(subchannel2, getLoadRecorder(), "token0002"));
    assertEquals(1, fakeClock.forwardTime(1, TimeUnit.MILLISECONDS));
  public void grpclbWorking_pickFirstMode_lbSendsEmptyAddress() throws Exception {
    assertEquals(1, fakeOobChannels.size());
    return fallbackTestVerifyUseOfBackendLists(inOrder, addrs, tokens);
    assertThat(picker2.dropList).containsExactly(null, null);
    verify(subchannel3).requestConnection();
    lbRequestObserver = lbRequestObservers.poll();
  }
      lbResponseObserver.onNext(buildInitialResponse());
    ////////////////////////////////////////////////
            .setDrop(true)
    assertThat(picker.dropList).containsExactlyElementsIn(Collections.nCopies(addrs.size(), null));

    inOrder.verifyNoMoreInteractions();
    deliverResolvedAddresses(
        grpclbBalancerList,
        new BackendEntry(subchannel3, getLoadRecorder(), "token1001"));
      public void log(ChannelLogLevel level, String msg) {
        inOrder, lbRequestObserver, loadReportIntervalMillis,
    verify(lbRequestObserver, never()).onError(any(Throwable.class));
    assertThat(picker1.pickList).containsExactly(
import io.grpc.Status.Code;
    logs.clear();
    assertEquals(0, fakeClock.numPendingTasks(FALLBACK_MODE_TASK_FILTER));
    // subchannel2 is still IDLE, thus not in the active list
            .build()));
    assertThat(picker2.pickList).containsExactly(
      lbRequestObserver = lbRequestObservers.poll();
import io.grpc.grpclb.GrpclbState.DropEntry;
    // It doesn't affect load-reporting at all
    public void updateAddresses(List<EquivalentAddressGroup> addrs) {
    verify(backoffPolicy2, times(1)).nextBackoffNanos();
    verify(subchannelPool, never())
    lbRequestObserver = lbRequestObservers.poll();
    /////////////////////////////////////////////////////////////////////////////////////////
    fakeOobChannels.poll();
    assertThat(mockSubchannels).isEmpty();
    assertThat(lbRequestObservers).hasSize(1);
    verify(subchannelPool).takeOrCreateSubchannel(
      verify(subchannelPool, never()).takeOrCreateSubchannel(
      subchannels = fallbackTestVerifyUseOfFallbackBackendLists(

    StreamObserver<LoadBalanceRequest> lbRequestObserver = lbRequestObservers.poll();

                ClientStatsPerToken.newBuilder()

    if (balancerBroken && allSubchannelsBroken) {
        eq(lbAuthority(0) + NO_USE_AUTHORITY_SUFFIX));
    assertEquals(1, fakeClock.numPendingTasks(LB_RPC_RETRY_TASK_FILTER));
    verify(helper).updateOobChannelAddresses(eq(oobChannel), eq(xattr(grpclbBalancerList2)));
            InitialLoadBalanceRequest.newBuilder().setName(SERVICE_AUTHORITY).build())
    // No fallback timeout timer scheduled.
    verify(lbRequestObserver).onNext(
    assertSame(getLoadRecorder(), pick1.getStreamTracerFactory());
    verify(mockLbService, times(2)).balanceLoad(lbResponseObserverCaptor.capture());
    @Override
        inOrder, Arrays.asList(backendList.get(0), backendList.get(1)));
    inOrder.verify(helper, never())
        new EquivalentAddressGroup(
    @Override

    assertThat(picker3.dropList).containsExactly(
        new BackendEntry(subchannel2, getLoadRecorder(), "token0004"),
    assertEquals(
        backendList, grpclbBalancerList, GrpclbConfig.create(Mode.ROUND_ROBIN, null, timeout));
import static org.mockito.ArgumentMatchers.any;
        .updateBalancingState(eq(TRANSIENT_FAILURE), any(SubchannelPicker.class));
    assertThat(picker0.dropList).containsExactly(null, null);
    assertEquals(1, fakeOobChannels.size());
    RoundRobinPicker errorPicker = (RoundRobinPicker) pickerCaptor.getValue();
    @SuppressWarnings("unused")


      return createOobChannel(Collections.singletonList(eag), authority);
    try {
    // Finally, an LB response arrives, which brings us out of fallback
                    .build()),
    List<EquivalentAddressGroup> grpclbBalancerList = createResolvedBalancerAddresses(1);


    verify(mockLbService).balanceLoad(lbResponseObserverCaptor.capture());
    logs.clear();
      @Override
    deliverResolvedAddresses(

      final GrpclbConfig grpclbConfig) {
    verify(subchannel, times(3)).requestConnection();
    public void updateState(ConnectivityStateInfo newState) {

    assertSame(getLoadRecorder(), pick5.getStreamTracerFactory());
    inOrder.verify(helper, atLeast(1)).updateBalancingState(eq(READY), pickerCaptor.capture());
        .inOrder();
    fakeClock.forwardNanos(1);
    PickSubchannelArgs args5 = mock(PickSubchannelArgs.class);
        eq(LoadBalanceRequest.newBuilder().setInitialRequest(
    assertThat(picker.pickSubchannel(args)).isSameInstanceAs(PickResult.withNoResult());
        ConnectivityStateInfo.forTransientFailure(
    // Switch all subchannels to TRANSIENT_FAILURE, making the general state TRANSIENT_FAILURE too.
          inOrder, Arrays.asList(backendList.get(0), backendList.get(1)));
    // GrpclbState will be shutdown, and a new one will be created
  private List<Subchannel> fallbackTestVerifyUseOfBackendLists(
    // With delegation, the child pick_first creates the subchannel
    // Fallback timer is started as soon as address is resolved.
      assertThat(picker.pickList).containsExactlyElementsIn(pickList);
  private void pickFirstModeFallback(long timeout) throws Exception {

    // Name resolver sends new resolution results with backend addrs
    // New stream got the list update
    assertEquals(1, fakeClock.numPendingTasks(FALLBACK_MODE_TASK_FILTER));
    helperInOrder.verify(helper, never())
        null,

    tracer3.outboundHeaders();
    inOrder.verify(helper, atLeast(0)).getSynchronizationContext();
    assertThat(picker0.dropList).containsExactly(null, null);
    verify(lbRequestObserver).onNext(eq(expectedInitialRequest));
                eagAttrsWithToken("token0002")))));
import io.grpc.lb.v1.ServerList;
import java.text.MessageFormat;
          mock(
import org.mockito.Captor;
            .build()));
  }
  @Test
    lbResponseObserver.onNext(buildLbResponse(serverList));

    lbResponseObserver = lbResponseObserverCaptor.getValue();

    deliverResolvedAddresses(createResolvedBalancerAddresses(1),

          .build();
  public void grpclbUpdatedAddresses_avoidsReconnect() {
        inOrder, lbRequestObserver, loadReportIntervalMillis,
    List<EquivalentAddressGroup> grpclbBalancerList2 = createResolvedBalancerAddresses(2);
  public void raceBetweenHandleAddressesAndLbStreamClosure() {

    InOrder inOrder = inOrder(helper, mockLbService, subchannelPool);
            .build());
    // Child pick_first eagerly connects, so we start in CONNECTING
    assertEquals(10L, retryTask.getDelay(TimeUnit.NANOSECONDS));
      verify(mockLbService).balanceLoad(lbResponseObserverCaptor.capture());
        syncContext.execute(new Runnable() {
        .returnSubchannel(same(subchannel2), eq(ConnectivityStateInfo.forNonError(IDLE)));

    assertEquals(1, lbRequestObservers.size()); // No additional RPC
    verify(subchannel).requestConnection();
    // us to using fallback backends when we already are using them.
              .directExecutor()
        GrpclbConfig.create(Mode.PICK_FIRST));
        .containsExactly(new ErrorEntry(GrpclbState.NO_AVAILABLE_BACKENDS_STATUS));


          .inOrder();
        @Override

    PickSubchannelArgs args = mock(PickSubchannelArgs.class);

                .set(GrpclbConstants.TOKEN_ATTRIBUTE_KEY, "value").build()
    verify(mockLbService, times(2)).balanceLoad(lbResponseObserverCaptor.capture());
    RoundRobinPicker pickerFinal = (RoundRobinPicker) pickerCaptor.getValue();
        Collections.<EquivalentAddressGroup>emptyList(),
        .setServerList(serverListBuilder.build())
    RoundRobinPicker picker8 = (RoundRobinPicker) pickerCaptor.getValue();
      for (Subchannel subchannel : mockSubchannels) {
    verify(lbRequestObserver, never()).onCompleted();
    Subchannel subchannel2 = mockSubchannels.poll();
    verify(lbRequestObserver).onNext(eq(expectedInitialRequest));
  private static Attributes lbAttributes(String authority) {
    helperInOrder.verify(helper).updateBalancingState(eq(READY), pickerCaptor.capture());
              .overrideAuthority(authority)
    if (timerExpires) {


    assertEquals(2, mockSubchannels.size());
    return list;
    // Start a new LoadBalance RPC
    // But the new RoundRobinEntries have a new loadRecorder, thus considered different from
    inOrder.verify(helper, atLeast(1)).updateBalancingState(eq(READY), pickerCaptor.capture());
              InitialLoadBalanceRequest.newBuilder().setName(SERVICE_AUTHORITY).build())
    private final Attributes attributes;
    StreamObserver<LoadBalanceResponse> lbResponseObserver = lbResponseObserverCaptor.getValue();
        new DropEntry(getLoadRecorder(), "token0001"),
    lbResponseObserver.onError(Status.UNAVAILABLE.asException());

    inOrder.verify(helper, atLeast(1)).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    assertEquals(
      assertEquals(0, fakeClock.numPendingTasks(LB_RPC_RETRY_TASK_FILTER));

        backendList, grpclbBalancerList, GrpclbConfig.create(Mode.ROUND_ROBIN, null, timeout));
            "DEBUG: [grpclb-<api.google.com>] Error: " + error)
        .returnSubchannel(any(Subchannel.class), any(ConnectivityStateInfo.class));
    // Close lbStream
  }
    lbResponseObserver.onNext(buildInitialResponse());
import static org.mockito.Mockito.verifyNoMoreInteractions;
      this.listener = checkNotNull(listener, "listener");
    List<ServerEntry> backends = Arrays.asList(
    assertThat(headers3.getAll(GrpclbConstants.TOKEN_METADATA_KEY)).containsExactly("LBTOKEN0001");
        .containsExactly(new ErrorEntry(GrpclbState.NO_AVAILABLE_BACKENDS_STATUS));
    inOrder.verify(helper, never())
    verify(args, atLeast(0)).getHeaders();
        .containsExactly(
        deliverSubchannelState(subchannel, ConnectivityStateInfo.forNonError(IDLE));
                ClientStatsPerToken.newBuilder()
  }
    }
    assertThat(logs).containsExactly(
    String serviceName = "foo.google.com";
    deliverResolvedAddresses(backendList2, grpclbBalancerList2);
                }
            lbAttributes("fake-authority-1").toBuilder()
    assertThat(headers3.getAll(GrpclbConstants.TOKEN_METADATA_KEY)).containsExactly("LBTOKEN0002");
    subtestGrpclbFallbackTimeout(true, GrpclbState.FALLBACK_TIMEOUT_MS);
      this.eags = Collections.unmodifiableList(eags);
        Collections.<EquivalentAddressGroup>emptyList());
    // Test recover from new LB response with addresses
    inOrder.verify(helper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    verify(mockLbService, times(2)).balanceLoad(lbResponseObserverCaptor.capture());
    for (ServerEntry server : servers) {
    subtestGrpclbFallbackConnectionLost(true, false);

    Subchannel subchannel2 = mockSubchannels.poll();
          .returnSubchannel(eq(subchannel), any(ConnectivityStateInfo.class));
            new EquivalentAddressGroup(backends2.get(0).addr, eagAttrsWithToken("token0001")),
    RoundRobinPicker picker = (RoundRobinPicker) currentPicker;
  private void deliverNameResolutionError(final Status error) {
    inOrder.verify(helper).updateBalancingState(eq(READY), pickerCaptor.capture());
  private final ArgumentCaptor<CreateSubchannelArgs> createSubchannelArgsCaptor =
    // Load reporting was not requested, thus never scheduled
    assertEquals(2, mockSubchannels.size());
    inOrder.verify(backoffPolicyProvider).get();
    Subchannel subchannel = mock(Subchannel.class);
  private final ArrayList<ManagedChannel> oobChannelTracker = new ArrayList<>();
    assertThat(createSubchannelArgs.getAddresses())

    @Override

          .startsWith(GrpclbState.NO_FALLBACK_BACKENDS_STATUS.getDescription());
    List<EquivalentAddressGroup> backendList = backends.subList(0, 2);
    List<EquivalentAddressGroup> grpclbBalancerList = createResolvedBalancerAddresses(1);

    RoundRobinPicker picker =
import static org.mockito.Mockito.mock;
        .returnSubchannel(eq(subchannel1), eq(ConnectivityStateInfo.forNonError(READY)));
    // PICK_FIRST doesn't use subchannelPool
        any(EquivalentAddressGroup.class), any(Attributes.class));
    inOrder.verify(helper, never())
        eq(new EquivalentAddressGroup(backends1.get(1).addr, LB_BACKEND_ATTRS)),
    // Attempted to connect to balancer
    }
    inOrder.verify(helper, never())
        inOrder, lbRequestObserver, loadReportIntervalMillis,

            InitialLoadBalanceRequest.newBuilder().setName(SERVICE_AUTHORITY).build())
      assertThat(fakeClock.getPendingTasks()).isEmpty();
    verify(subchannel1).requestConnection();
  }
        subchannel2.getAddresses());

            InitialLoadBalanceRequest.newBuilder().setName(SERVICE_AUTHORITY).build())
  }
    // Report includes upstart of pick1 and the drop of pick2
    when(backoffPolicy1.nextBackoffNanos()).thenReturn(10L, 100L);

    PickResult pick4 = picker.pickSubchannel(args);

        .isEqualTo(subchannel);
    assertThat(picker2.pickList).containsExactly(
  private final ArrayDeque<StreamObserver<LoadBalanceRequest>> lbRequestObservers =
    assertEquals(0, fakeClock.numPendingTasks(FALLBACK_MODE_TASK_FILTER));
    deliverSubchannelState(subchannel1, errorOnCachedSubchannel1);
        new DropEntry(getLoadRecorder(), "token0006")).inOrder();
    assertEquals(1, fakeOobChannels.size());
    ////////////////////////////////////////////////////////////////
    assertThat(picker6.pickList).containsExactly(BUFFER_ENTRY);

        any(Attributes.class));

        grpclbBalancerList,
import org.mockito.ArgumentCaptor;
    lbResponseObserver.onError(streamError.asException());

    for (Subchannel subchannel : subchannels) {
    // No fallback timeout timer scheduled.
    // First balancer RPC

    }

  }
    verifyNoMoreInteractions(mockLbService);
    inOrder.verify(helper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    Metadata headers1 = new Metadata();
    inOrder.verifyNoMoreInteractions();
            new EquivalentAddressGroup(

    List<EquivalentAddressGroup> grpclbBalancerList = createResolvedBalancerAddresses(2);
import io.grpc.Context;
    // Retry task scheduled
  @Test
    lbRequestObserver = lbRequestObservers.poll();
    verify(subchannelPool)
        ClientStats.newBuilder()
    assertEquals(1, lbRequestObservers.size());
    lbResponseObserver = lbResponseObserverCaptor.getValue();
    inOrder.verify(helper).createOobChannel(eq(xattr(grpclbBalancerList)),
    // 5th report includes pick3's end and pick5's upstart
    PickSubchannelArgs args2 = mock(PickSubchannelArgs.class);
        .inOrder();
  }
                  return null;
        new GrpclbClientLoadRecorder(fakeClock.getTimeProvider());
                public Void answer(InvocationOnMock invocation) {
import static io.grpc.ConnectivityState.CONNECTING;

    InOrder inOrder = inOrder(helper);
            public void run() {
        null,
        new BackendEntry(subchannel3, getLoadRecorder(), "token0005")).inOrder();

    public void start(SubchannelStateListener listener) {
            .build()));
    assertThat(oobChannel.isShutdown()).isTrue();
    // Break the LB stream after the timer expires
                .setAttributes(attrs)
      verify(subchannelPool).returnSubchannel(eq(subchannel), any(ConnectivityStateInfo.class));
    inOrder.verify(helper).refreshNameResolution();
    inOrder.verify(mockLbService).balanceLoad(lbResponseObserverCaptor.capture());
    deliverSubchannelState(subchannel2, ConnectivityStateInfo.forNonError(CONNECTING));
    StreamObserver<LoadBalanceResponse> lbResponseObserver = lbResponseObserverCaptor.getValue();
      assertEquals(addrs.size(), tokens.size());

    deliverResolvedAddresses(

    assertEquals(1983, scheduledTask.getDelay(TimeUnit.MILLISECONDS));
    assertThat(result.getStatus().getDescription())
  public void grpclbFallback_initialTimeout_timerExpires() {
            .build()));

    inOrder.verify(helper).refreshNameResolution();
    for (Subchannel subchannel : mockSubchannels) {
        Collections.<EquivalentAddressGroup>emptyList(),
    lbResponseObserver = lbResponseObserverCaptor.getValue();
    assertEquals(1, fakeClock.numPendingTasks(LB_RPC_RETRY_TASK_FILTER));

    // Verify connection is NOT eagerly requested again yet (still only the 1st request from start)
    // Create 5 distinct backends
    assertNull(pick6.getSubchannel());

    backendList = createResolvedBackendAddresses(2);
    InOrder inOrder = inOrder(helper);
    // Let subchannels be connected
    grpclbBalancerList = createResolvedBalancerAddresses(1);
    lbResponseObserver.onNext(buildLbResponse(backends2));
      assertThat(result.getStatus().getDescription())
          eq(lbAuthority(0) + NO_USE_AUTHORITY_SUFFIX));
    inOrder.verify(helper, never())
    lbResponseObserver.onCompleted();
        assertTrue(channel + " is terminated", channel.isTerminated());
    lbResponseObserver.onNext(buildInitialResponse(1983));
        public boolean shouldAccept(Runnable command) {
  }
  }
    when(args.getHeaders()).thenReturn(new Metadata());
  }
import com.google.common.collect.Iterables;
        createResolvedBalancerAddresses(1));
    assertSame(DROP_PICK_RESULT, picker.pickSubchannel(args4));
    // If a fallback timer is started it will eventually throw an exception when it tries to switch
import static io.grpc.ConnectivityState.SHUTDOWN;
import org.mockito.invocation.InvocationOnMock;
    deliverResolvedAddresses(
        .inOrder();
  @Test
        .containsExactly(new ErrorEntry(error));
    // Switch subchannel1 to READY, which will affect the general state
    verify(subchannelPool, never())
            new ServerEntry("token0003"),  // drop
            .build()));
    // Update backends, with no entry
    // Balancer closes it immediately (erroneously)
        ClientStats.newBuilder()
        eq(LoadBalanceRequest.newBuilder().setInitialRequest(
                    .set(GrpclbConstants.ATTR_LB_ADDR_AUTHORITY, "fake-authority-2")
    Subchannel subchannel1 = mockSubchannels.poll();
    assertThat(createSubchannelArgs.getAddresses())
  private SubchannelPicker currentPicker;
 *
    RoundRobinPicker picker3 = (RoundRobinPicker) pickerCaptor.getValue();
    PickResult pick1p = picker.pickSubchannel(args);
    assertEquals(1, mockSubchannels.size());
  private static final Attributes LB_BACKEND_ATTRS =

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        ClientStats.newBuilder()
  }
    assertEquals(2, mockSubchannels.size());
    assertThat(result.getStatus().getDescription())
      }
    lbResponseObserver.onNext(buildLbResponse(Collections.<ServerEntry>emptyList()));

  @Test
        new EquivalentAddressGroup(backend2b.addr, LB_BACKEND_ATTRS),
    lbResponseObserver.onNext(buildInitialResponse());
  }
import org.junit.Rule;
        new EquivalentAddressGroup(backends2.get(0).addr, LB_BACKEND_ATTRS),
        Collections.<EquivalentAddressGroup>emptyList(),


    deliverResolvedAddresses(Collections.<EquivalentAddressGroup>emptyList(), grpclbBalancerList);
        .directExecutor().addService(mockLbService).build().start();
    /////////////////////////////////////////////


import io.grpc.Status;
    }
    inOrder.verify(subchannelPool).takeOrCreateSubchannel(
    }
        .returnSubchannel(same(subchannel2), any(ConnectivityStateInfo.class));
import static io.grpc.grpclb.GrpclbState.DROP_PICK_RESULT;
    verify(subchannelPool)
    // Initial eager connection request
            InitialLoadBalanceRequest.newBuilder().setName(serviceName).build())
        .updateBalancingState(any(ConnectivityState.class), any(SubchannelPicker.class));
import io.grpc.grpclb.GrpclbState.RoundRobinPicker;
import com.google.protobuf.util.Durations;
    RoundRobinPicker pickerReady = (RoundRobinPicker) pickerCaptor.getValue();
            .build()));
    assertNextReport(
    PickResult pick6 = picker.pickSubchannel(args);
      new FakeClock.TaskFilter() {
    // Name resolver sends new resolution results without any backend addr
        eq(LoadBalanceRequest.newBuilder().setInitialRequest(
    deliverSubchannelState(subchannel2, ConnectivityStateInfo.forNonError(CONNECTING));
        @Override
                eagAttrsWithToken("token0004")))));

        .updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
                    .set(EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE, "fake-authority-2")
    verify(lbRequestObserver).onNext(
    return LB_BACKEND_ATTRS.toBuilder().set(GrpclbConstants.TOKEN_ATTRIBUTE_KEY, token).build();
    public FakeSubchannel(List<EquivalentAddressGroup> eags, Attributes attributes) {
    backendList = backends.subList(2, 5);
            .build()));

    assertEquals(2, mockSubchannels.size());
      List<EquivalentAddressGroup> grpclbBalancerList = createResolvedBalancerAddresses(2);
      Attributes attrs = lb.getAttributes().toBuilder()
    // Balancer sends initial response.
        "DEBUG: [grpclb-<api.google.com>] Error: Status{code=UNAVAILABLE, "

    // Drop entry
    // Still in fallback logic, except that the backend list is empty
  private BackoffPolicy.Provider backoffPolicyProvider;
    assertEquals(1, lbRequestObservers.size());
    verify(subchannel).requestConnection();

        createResolvedBalancerAddresses(1));
    RoundRobinPicker picker1 = (RoundRobinPicker) pickerCaptor.getValue();
        new BackendEntry(subchannel3, getLoadRecorder(), "token1001"),

    inOrder.verify(helper, atLeast(0)).getScheduledExecutorService();
    assertNextReport(
    Status streamError = Status.UNAVAILABLE.withDescription("OOB stream broken");
    // Child pick_first eagerly connects, so state is CONNECTING (not IDLE)
    subtestShutdownWithoutSubchannel(GrpclbConfig.create(Mode.PICK_FIRST));
      };
    BackendEntry b1 = new BackendEntry(subchannel, loadRecorder, "LBTOKEN0001");
    lbResponseObserver.onNext(buildInitialResponse(loadReportIntervalMillis));
  public void switchMode() throws Exception {
  private void subtestGrpclbFallbackConnectionLost(
  private final ArrayDeque<Subchannel> mockSubchannels = new ArrayDeque<>();
    // We don't care if these methods have been run.
    InOrder inOrder = inOrder(helper, subchannelPool);

    for (int i = 0; i < addrs.size(); i++) {
    // Break connections
    // Subchannel goes IDLE, grpclb follows
    assertThat(picker.dropList).containsExactly(
import static org.junit.Assert.assertFalse;
                new FakeSocketAddress("fake-address-2"),
    inOrder.verify(backoffPolicy1).nextBackoffNanos();
    Subchannel subchannel = mock(Subchannel.class);
  }
        .updateBalancingState(any(ConnectivityState.class), any(SubchannelPicker.class));
    List<EquivalentAddressGroup> grpclbBalancerList = createResolvedBalancerAddresses(1);
      assertThat(result.getStatus().getDescription())
  }
    ArrayList<EquivalentAddressGroup> addrs = new ArrayList<>();
        new BackendEntry(subchannel2, getLoadRecorder(), "token0002")).inOrder();
  private static final ClientStreamTracer.StreamInfo STREAM_INFO =
    deliverSubchannelState(subchannel, ConnectivityStateInfo.forNonError(READY));
    RoundRobinPicker pickerIdle = (RoundRobinPicker) pickerCaptor.getValue();
    inOrder.verify(helper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    inOrder.verify(helper).updateOobChannelAddresses(

      List<EquivalentAddressGroup> balancerAddrs,
    // Fast-forward to a moment before the retry
    // Simulate receiving LB response


        GrpclbConfig.create(Mode.ROUND_ROBIN, serviceName, GrpclbState.FALLBACK_TIMEOUT_MS));
  private static final FakeClock.TaskFilter FALLBACK_MODE_TASK_FILTER =
import io.grpc.LoadBalancer.SubchannelStateListener;
  public void raceBetweenLoadReportingAndLbStreamClosure() {
    verify(mockLbService, times(2)).balanceLoad(lbResponseObserverCaptor.capture());

    // We don't care if these methods have been run.
    assertThat(headers5.getAll(GrpclbConstants.TOKEN_METADATA_KEY)).containsExactly("LBTOKEN0001");
    deliverResolvedAddresses(
    });
          inOrder, Arrays.asList(backendList.get(0), backendList.get(1)));
      new FakeClock.TaskFilter() {
  private final ArrayList<String> logs = new ArrayList<>();
    List<ServerEntry> backends = Arrays.asList(
    lbResponseObserver.onNext(buildLbResponse(backends));
    deliverSubchannelState(
        eq(lbAuthority(0) + NO_USE_AUTHORITY_SUFFIX));
    verify(mockLbService, times(2)).balanceLoad(lbResponseObserverCaptor.capture());
    lbResponseObserver.onNext(buildLbResponse(backends1));

    assertThat(picker4.pickList).containsExactly(
      }
    deliverResolvedAddresses(Collections.<EquivalentAddressGroup>emptyList(), grpclbBalancerList);
    // The child LB internally calls updateAddresses on the existing subchannel

    assertThat(picker7.pickList).containsExactly(BUFFER_ENTRY);
        List<EquivalentAddressGroup> eag) {
  public void grpclbWorking_lbSendsFallbackMessage() {
    IdleSubchannelEntry entry = new IdleSubchannelEntry(subchannel, syncContext);
    // Shift to use updated backends

    // Child pick_first eagerly connects, so initial state is CONNECTING
    // Load reporting is also requested
    logs.clear();
    PickSubchannelArgs args2 = mock(PickSubchannelArgs.class);
      final Subchannel subchannel, final ConnectivityStateInfo newState) {
    verify(lbRequestObserver).onNext(eq(expectedInitialRequest));
    // Simulate receiving LB response
      // No timer should linger after shutdown

  public void grpclbBalancerStreamClosedAndRetried() throws Exception {
        eq(LoadBalanceRequest.newBuilder().setInitialRequest(
    lbResponseObserver.onError(Status.UNAVAILABLE.asException());
    lbResponseObserver.onCompleted();
import org.mockito.Mock;
    Subchannel subchannel = mock(Subchannel.class);

    assertThat(picker3.dropList).containsExactly(null, null);
        .containsExactly(backendList.get(0), backendList.get(1));
    lbResponseObserver.onError(Status.UNAVAILABLE.asException());

          InProcessChannelBuilder
    // Attempted to connect to balancer
    public List<EquivalentAddressGroup> getAllAddresses() {
        new GrpclbClientLoadRecorder(fakeClock.getTimeProvider());
    verify(mockLbService).balanceLoad(lbResponseObserverCaptor.capture());
        .containsExactly(
    }
import io.grpc.grpclb.GrpclbState.ErrorEntry;
    assertThat(Status.fromThrowable(throwableCaptor.getValue()).getCode())
        subchannel1.getAddresses());
    lbResponseObserver = lbResponseObserverCaptor.getValue();
            new EquivalentAddressGroup(backends1.get(0).addr, eagAttrsWithToken("token0001")),

        backoffPolicyProvider);
    lbResponseObserver.onNext(buildInitialResponse());
    // Let new subchannels be connected

        backend = new BackendEntry(subchannel, getLoadRecorder(), tokens.get(i));
    // State updates on obsolete subchannel1 will only be passed to the pool
    // Simulate LB initial response
    assertThat(picker3.dropList).containsExactly(null, null);
    verify(subchannel, times(1)).requestConnection();
                new FakeSocketAddress("fake-address-3"),
    ((FakeSubchannel) subchannel).updateState(newState);
    verify(lbRequestObserver).onNext(
  private BackoffPolicy backoffPolicy1;

    assertThat(headers2.getAll(GrpclbConstants.TOKEN_METADATA_KEY)).containsExactly("LBTOKEN0002");
      lbResponseObserver.onError(streamError.asException());
 * limitations under the License.


  @Test
      this.addr = new InetSocketAddress(host, port);
    List<EquivalentAddressGroup> grpclbBalancerList = createResolvedBalancerAddresses(1);

      lbResponseObserver = lbResponseObserverCaptor.getValue();
    inOrder.verify(helper, never())
    // Simulate receiving LB response
    public Attributes getAttributes() {
        }
    // Will continue the backoff sequence 1 (100ns)


    /////////////////////////////////////////////////////////////////////////////////////////
    inOrder.verify(lbRequestObserver).onNext(
        any(Attributes.class));
    ChildLbPickerEntry finalEntry = (ChildLbPickerEntry) pickerFinal.pickList.get(0);
            .setInitialRequest(
  }

    List<EquivalentAddressGroup> backendList = createResolvedBackendAddresses(2);
            .build()));
    assertEquals(1, fakeOobChannels.size());
    }
    // Fall back to the backends from resolver
    lbResponseObserver.onNext(buildInitialResponse());
    inOrder.verify(helper, never()).createSubchannel(any(CreateSubchannelArgs.class));
    }
import static org.mockito.Mockito.doAnswer;
    verify(lbRequestObserver).onNext(
            StreamObserver<LoadBalanceRequest> requestObserver =


import java.util.ArrayList;



            .build());

    }
    assertThat(logs)
        new EquivalentAddressGroup(backend1b.addr, LB_BACKEND_ATTRS),
  }
        new ServerEntry("127.0.0.1", 2000, "token0001"),

    when(args2.getHeaders()).thenReturn(headers2);
      ArgumentCaptor.forClass(CreateSubchannelArgs.class);
        any(Attributes.class));
    assertEquals(0, lbRequestObservers.size());

        new ServerEntry("127.0.0.1", 2010, "token0002"));
        new ServerEntry("127.0.0.1", 2010, "token0002"));
        new ServerEntry("127.0.0.1", 2000, "token0001"),
    assertThat(
                    .set(EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE, "fake-authority-1")
    lbRequestObserver = lbRequestObservers.poll();
        null,
  // directly.
    PickSubchannelArgs args = mock(PickSubchannelArgs.class);
    // us to fallback mode.
        new ServerEntry("127.0.0.1", 2000, "token0001"),
        new BackendEntry(subchannel3, getLoadRecorder(), "token0003"),
        "INFO: [grpclb-<api.google.com>] Got an LB initial response: " + buildInitialResponse());
    ManagedChannel oobChannel = fakeOobChannels.poll();
  private void deliverSubchannelState(
    List<EquivalentAddressGroup> backends = createResolvedBackendAddresses(5);
  private List<EquivalentAddressGroup> xattr(List<EquivalentAddressGroup> lbAddr) {
    return buildInitialResponse(0);
    verify(requestObserver, never()).onCompleted();
        null,
            new EquivalentAddressGroup(backends1.get(1).addr,
import static io.grpc.grpclb.GrpclbState.NO_USE_AUTHORITY_SUFFIX;

    assertEquals(1, lbRequestObservers.size());
      final List<EquivalentAddressGroup> backendAddrs,
        new ServerEntry("127.0.0.1", 2000, "token0001"),
    // pick5 ends
    inOrder.verify(helper, atLeast(1)).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    // New backend addresses from resolver outside of fallback mode
    ///////////////////////////////////////////////////////////////////////////////////////
    // Merely the pick will not be recorded as upstart.
import io.grpc.LoadBalancer.SubchannelPicker;
            InitialLoadBalanceRequest.newBuilder().setName(SERVICE_AUTHORITY).build())
    deliverResolvedAddresses(
    assertEquals(0, fakeClock.numPendingTasks(LOAD_REPORTING_TASK_FILTER));
        any(Attributes.class));
      PickResult result = pickerCaptor.getValue().pickSubchannel(mock(PickSubchannelArgs.class));
            .setNumCallsFinished(1)  // pick3
    List<EquivalentAddressGroup> backendList2 = createResolvedBackendAddresses(1);

import io.grpc.inprocess.InProcessChannelBuilder;
    inOrder.verify(helper).updateBalancingState(eq(CONNECTING), any(SubchannelPicker.class));
import io.grpc.LoadBalancer.CreateSubchannelArgs;
        eq(new EquivalentAddressGroup(backends1.get(1).addr, LB_BACKEND_ATTRS)),
          return command.toString().contains(GrpclbState.FallbackModeTask.class.getSimpleName());
    verify(subchannelPool).clear();
    verify(subchannel).requestConnection();
    public void shutdown() {

    // Same backends, thus no new subchannels
    private SubchannelStateListener listener;
        .contains(GrpclbState.BALANCER_REQUESTED_FALLBACK_STATUS.getDescription());
    when(backoffPolicyProvider.get()).thenReturn(backoffPolicy1, backoffPolicy2);
            InitialLoadBalanceRequest.newBuilder().setName(SERVICE_AUTHORITY).build())
    balancer.requestConnection();


            .setNumCallsFinished(1)
import java.util.Collections;
import static io.grpc.grpclb.GrpclbState.BUFFER_ENTRY;
  }
    inOrder.verify(helper).updateBalancingState(eq(READY), pickerCaptor.capture());

    List<ServerEntry> backends1 = Arrays.asList(backend1a, backend1b);
      deliverResolvedAddresses(backendList, grpclbBalancerList);
        .inOrder();
    // Simulate receiving LB response (Initial default mode: ROUND_ROBIN)
  @Test
  }
    helperInOrder.verify(subchannelPool, never()).takeOrCreateSubchannel(
 * You may obtain a copy of the License at





import io.grpc.ConnectivityStateInfo;
    lbResponseObserver.onNext(buildInitialResponse());

    if (timerExpires) {
      long loadReportIntervalMillis, ClientStats expectedReport) {
  }

    // We don't care if these methods have been run.
            .build();
    List<EquivalentAddressGroup> list = new ArrayList<>();
    inOrder.verify(helper).refreshNameResolution();


    when(args.getHeaders()).thenReturn(headers);
    assertThat(picker.dropList).isEmpty();
        inOrder(mockLbService, backoffPolicyProvider, backoffPolicy1, backoffPolicy2, helper);
      assertFalse(oobChannel.isShutdown());
    // Wrapping up
    List<ServerEntry> backends2 = Arrays.asList(backend2a, backend2b);
    assertThat(picker.dropList).isEmpty();
    RoundRobinPicker picker6 = (RoundRobinPicker) pickerCaptor.getValue();
        .returnSubchannel(eq(subchannel2), eq(ConnectivityStateInfo.forNonError(READY)));

            "DEBUG: [grpclb-<api.google.com>] Got an LB response: " + buildLbResponse(backends2))
      // Still in fallback logic, except that the backend list is empty
    }
    // PICK_FIRST Subchannel: with delegation, child LB creates the subchannel
    List<Subchannel> subchannels = fallbackTestVerifyUseOfBalancerBackendLists(inOrder, serverList);
    StreamObserver<LoadBalanceRequest> lbRequestObserver = lbRequestObservers.poll();
    // pick3 ended without receiving response headers

import org.junit.After;
        .containsExactly(new BackendEntry(subchannel1, getLoadRecorder(), "token0001"));
        .returnSubchannel(same(subchannel1), any(ConnectivityStateInfo.class));

    verify(mockLbService).balanceLoad(lbResponseObserverCaptor.capture());
    DropEntry d = new DropEntry(loadRecorder, "LBTOKEN0003");
    // Update backends, with a drop entry
  }
    assertEquals(0, fakeClock.numPendingTasks(FALLBACK_MODE_TASK_FILTER));
      new Thread.UncaughtExceptionHandler() {
    List<EquivalentAddressGroup> backendList = createResolvedBackendAddresses(1);

    }
  public void useIndependentRpcContext() {
    return "lb.google.com";
  private static LoadBalanceResponse buildLbResponse(List<ServerEntry> servers) {
                .setAddresses(backendAddrs)
    assertSame(subchannel2, pick3.getSubchannel());
        .containsExactly(
    }
    lbResponseObserver.onNext(buildInitialResponse(loadReportIntervalMillis));
    assertEquals(2, mockSubchannels.size());
    FakeClock.ScheduledTask scheduledTask =
  @Test
    inOrder.verify(mockLbService).balanceLoad(lbResponseObserverCaptor.capture());

            InitialLoadBalanceRequest.newBuilder().setName(serviceName).build())

  private ArgumentCaptor<StreamObserver<LoadBalanceResponse>> lbResponseObserverCaptor;
    }

        // A READY subchannel transits to IDLE when receiving a go-away


    assertEquals(1, lbRequestObservers.size());

        .updateBalancingState(any(ConnectivityState.class), any(SubchannelPicker.class));

    pickFirstModeFallback(GrpclbState.FALLBACK_TIMEOUT_MS);
      addrs.add(new EquivalentAddressGroup(server.addr, LB_BACKEND_ATTRS));
    assertEquals(
    deliverSubchannelState(subchannel1, ConnectivityStateInfo.forNonError(READY));

            .build());
    assertEquals(0, fakeClock.numPendingTasks(FALLBACK_MODE_TASK_FILTER));
    assertThat(result.getStatus().getDescription()).isEqualTo(error.getDescription());
    RoundRobinPicker picker0 = (RoundRobinPicker) pickerCaptor.getValue();
    assertThat(logs).contains("INFO: [grpclb-<api.google.com>] Using fallback backends");
    fakeOobChannels.poll();
    assertEquals(0, fakeClock.numPendingTasks());
    @Override
    Subchannel subchannel3 = mockSubchannels.poll();

    assertThat(mockSubchannels).hasSize(1);
    assertThat(fakeOobChannels).hasSize(1);
    inOrder.verify(helper).createOobChannel(eq(xattr(grpclbBalancerList)),
    inOrder.verify(helper, atLeast(1)).updateBalancingState(eq(READY), pickerCaptor.capture());
      boolean balancerBroken, boolean allSubchannelsBroken) {



        newGrpclbResolutionList,
    verify(subchannel).requestConnection();

        .updateBalancingState(eq(READY), pickerCaptor.capture());
    assertEquals(1983, scheduledTask.getDelay(TimeUnit.MILLISECONDS));
        eq(LoadBalanceRequest.newBuilder().setInitialRequest(
        grpclbBalancerList,
    CreateSubchannelArgs createSubchannelArgs = createSubchannelArgsCaptor.getValue();
  @Test
    lbResponseObserver.onNext(buildInitialResponse());
    }
    assertEquals(0, fakeClock.numPendingTasks(FALLBACK_MODE_TASK_FILTER));
            new EquivalentAddressGroup(backends1.get(0).addr, eagAttrsWithToken("token0001")),
    // Fast-forward to a moment before the retry
    assertThat(picker1.dropList).containsExactly(null, null);
        new BackendEntry(subchannel1, getLoadRecorder(), "token0001"),
    assertEquals(1, fakeClock.numPendingTasks(FALLBACK_MODE_TASK_FILTER));
    /////////////////////////////////
    // Empty addresses from LB - child LB is shutdown
    FakeClock.ScheduledTask retryTask =
    final Attributes attrs =
  /**
        deliverSubchannelState(subchannel, ConnectivityStateInfo.forNonError(IDLE));

        .updateBalancingState(any(ConnectivityState.class), any(SubchannelPicker.class));
    Status error = Status.NOT_FOUND.withDescription("www.google.com not found");
  private static LoadBalanceResponse buildInitialResponse() {
    deliverSubchannelState(subchannel, ConnectivityStateInfo.forTransientFailure(error));
    RoundRobinPicker picker = (RoundRobinPicker) pickerCaptor.getValue();
        new ServerEntry("token0003"),  // drop
          eq(backendList.get(1)), any(Attributes.class));
    }
    assertEquals(1, lbRequestObservers.size());
  public void roundRobinPickerWithIdleEntry_andDrop() {
    // Simulate receiving LB response
    lbResponseObserver.onNext(buildInitialResponse(9097));
    verify(subchannelPool, never()).clear();
    Subchannel subchannel4 = mockSubchannels.poll();
    inOrder.verify(helper, never())
    lbResponseObserver.onNext(buildInitialResponse());


    inOrder.verify(helper, never())
    //////////////////////////////////
  private static final FakeClock.TaskFilter LOAD_REPORTING_TASK_FILTER =
          .set(EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE, authority)
    // Balancer forces entering fallback mode
    });
  private static LoadBalanceResponse buildInitialResponse(long loadReportIntervalMillis) {
    assertThat(((RoundRobinPicker) pickerCaptor.getValue()).pickList)
    List<EquivalentAddressGroup> backendList = Collections.singletonList(
    verify(args2, never()).getHeaders();
    fakeClock.forwardNanos(1);
  @Test

    BackendEntry b2 = new BackendEntry(subchannel, loadRecorder, "LBTOKEN0002");
  private final Helper helper = mock(Helper.class, delegatesTo(new FakeHelper()));
  }
    // Keep using existing fallback addresses without interruption
            lbRequestObservers.add(requestObserver);

        .updateBalancingState(any(ConnectivityState.class), any(SubchannelPicker.class));
    verify(lbRequestObserver).onNext(
    Context prevContext = cancellableContext.attach();
    verify(subchannel).requestConnection();
    // We don't care if these methods have been run.
        new ServerEntry("127.0.0.1", 2010, "token0002"));


        eq(LoadBalanceRequest.newBuilder()
    assertEquals(1, lbRequestObservers.size());
  @Test
    assertThat(result.getStatus().getCode()).isEqualTo(Code.UNAVAILABLE);
    inOrder.verify(helper).refreshNameResolution();
import java.util.List;
    verify(args3).getHeaders();
    }
    verify(mockLbService).balanceLoad(lbResponseObserverCaptor.capture());
      for (Subchannel subchannel : subchannels) {
    verify(mockLbService).balanceLoad(lbResponseObserverCaptor.capture());
    CreateSubchannelArgs createSubchannelArgs = createSubchannelArgsCaptor.getValue();
    lbResponseObserver.onNext(buildInitialResponse());
    // Make a new pick on that picker.  It will not show up on the report of the new stream, because
    // Balancer returns a server list
    RoundRobinPicker picker2 = (RoundRobinPicker) pickerCaptor.getValue();
  @After
      this.eags = Collections.unmodifiableList(addrs);
        verify(subchannelPool).returnSubchannel(eq(subchannel), any(ConnectivityStateInfo.class));

    deliverResolvedAddresses(backendList, grpclbBalancerList);
    assertSame(getLoadRecorder(), pick1p.getStreamTracerFactory());
        new DropEntry(getLoadRecorder(), "token0006")).inOrder();
    assertNextReport(
    verifyNoMoreInteractions(mockLbService);
        new ServerEntry("127.0.0.1", 2010, "token0002"));
                    .setLoadBalanceToken("token0001")
    assertThat(logs).containsExactly(
    // Break connections
    assertSame(DROP_PICK_RESULT, picker.pickSubchannel(args2));
    public void refreshNameResolution() {
    ServerEntry backend2b = new ServerEntry("127.0.0.1", 8010, "token1002");


        Collections.<EquivalentAddressGroup>emptyList(),

  @Test
                    .build())
    verify(lbRequestObserver).onNext(
    assertThat(picker4.dropList).containsExactly(null, null);
    // Go to GRPCLB first
    verify(mockLbService).balanceLoad(lbResponseObserverCaptor.capture());
        new ServerEntry("127.0.0.1", 2010, "token0002"),
    // fallback backends from the start as we won't be able to even talk to the load balancer.
import static org.mockito.AdditionalAnswers.delegatesTo;
import io.grpc.Context.CancellableContext;
            lbAttributes("fake-authority-1")),
    // As long as there is at least one READY subchannel, round robin will work.
    tracer3.streamClosed(Status.DEADLINE_EXCEEDED);
    verify(subchannel).shutdown();
      verify(lbRequestObserver, never()).onCompleted();
        any(Attributes.class));
    inOrder.verify(helper).refreshNameResolution();
    // A new LB stream is created

    // New addresses are updated to the OobChannel

    List<EquivalentAddressGroup> grpclbBalancerList = createResolvedBalancerAddresses(1);
    assertSame(b1.result, picker.pickSubchannel(args5));
                    .build())
    List<ServerEntry> backends1 = Arrays.asList(

  }
              .build()));
import io.grpc.lb.v1.LoadBalanceResponse;
    assertThat(pickerFinal.dropList).containsExactly(
    PickSubchannelArgs args1 = mock(PickSubchannelArgs.class);
    // Name resolver sends new resolution results without any backend addr

    StreamObserver<LoadBalanceResponse> lbResponseObserver = lbResponseObserverCaptor.getValue();
    List<ServerEntry> backends1 = Arrays.asList(
    verify(helper).createOobChannel(eq(xattr(grpclbBalancerList)),
  @Captor

    deliverSubchannelState(subchannel1, ConnectivityStateInfo.forNonError(IDLE));
    assertFalse(oobChannel.isShutdown());

    StreamObserver<LoadBalanceResponse> lbResponseObserver = lbResponseObserverCaptor.getValue();


    assertEquals(1, lbRequestObservers.size());
  private LoadBalancerGrpc.LoadBalancerImplBase mockLbService;
    assertEquals(1, lbRequestObservers.size());


          throw new AssertionError(e);
    // If no subchannel is READY, some with error and the others are IDLE, will report CONNECTING
    // Balancer returns a server list
    assertNull(pick2.getSubchannel());
    deliverResolvedAddresses(
    assertEquals(1, fakeClock.numPendingTasks(FALLBACK_MODE_TASK_FILTER));
    assertNextReport(
  public void tearDown() {
    assertEquals(1, lbRequestObservers.size());
    inOrder.verify(helper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());
    verify(subchannel2).requestConnection();
    // Verify subchannel is still the same via delegated picker
        eq(new EquivalentAddressGroup(backend2b.addr, LB_BACKEND_ATTRS)),
    Metadata headers3 = new Metadata();
        GrpclbConfig.create(Mode.PICK_FIRST));
    verify(subchannelPool, never())
    }

    grpclbBalancerList = createResolvedBalancerAddresses(2);
    // Still in fallback logic, except that the backend list is empty
        null,
            .build()));
    RoundRobinPicker picker = new RoundRobinPicker(dropList, pickList);
        inOrder, lbRequestObserver, loadReportIntervalMillis,
            ResolvedAddresses.newBuilder()

    fallbackTestVerifyUseOfFallbackBackendLists(
  public void shutdownWithoutSubchannel_pickFirst() throws Exception {
    deliverResolvedAddresses(Collections.<EquivalentAddressGroup>emptyList(),
    PickResult result = picker.pickSubchannel(mock(PickSubchannelArgs.class));
  }
        Collections.<EquivalentAddressGroup>emptyList(),
        eq(lbAuthority(0) + NO_USE_AUTHORITY_SUFFIX));
    //////////////////////////////////////////////////////////////////////
    Metadata headers2 = new Metadata();
    assertThat(picker9.dropList).containsExactly(
    deliverResolvedAddresses(Collections.<EquivalentAddressGroup>emptyList(), grpclbBalancerList);
    deliverResolvedAddresses(
    ArrayList<BackendEntry> pickList = new ArrayList<>();
    headers1.put(GrpclbConstants.TOKEN_METADATA_KEY, "LBTOKEN__OLD");
      }
        any(Attributes.class));
 */
import io.grpc.LoadBalancer.Subchannel;
        new ServerEntry("127.0.0.1", 2010, "token0002"));
    PickSubchannelArgs args = mock(PickSubchannelArgs.class);
    List<EquivalentAddressGroup> list = new ArrayList<>();
            .setLoadBalanceToken(server.token)
    assertEquals(1, fakeOobChannels.size());
    deliverSubchannelState(subchannel1, ConnectivityStateInfo.forNonError(READY));

        .containsExactly(scheduledTask);
    logs.clear();
                new FakeSocketAddress("somethingNew"), lbAttributes(newAuthority)));
        null,
    verify(lbRequestObserver).onNext(
            .setNumCallsFinishedKnownReceived(1)
    final String newAuthority = "some-new-authority";
    RoundRobinPicker picker = new RoundRobinPicker(dropList, Collections.singletonList(entry));
    // Balancer closes it with an error.
    verify(helper, times(1)).createSubchannel(any(CreateSubchannelArgs.class));
      } else {

    } finally {
        any(Attributes.class));

        eq(LoadBalanceRequest.newBuilder().setInitialRequest(

    // Will be on the first retry (10ns) of backoff sequence 2.
        new DropEntry(getLoadRecorder(), "token0003"),

    for (EquivalentAddressGroup addr : addrs) {
                new FakeSocketAddress("fake-address-1"),
    deliverResolvedAddresses(Collections.<EquivalentAddressGroup>emptyList(),

    when(args1.getHeaders()).thenReturn(headers1);
    // Simulate receiving LB response for PICK_FIRST
    assertEquals(1, lbRequestObservers.size());
        new ServerEntry("127.0.0.1", 2010, "token0002"));
          return command.toString().contains(GrpclbState.LbRpcRetryTask.class.getSimpleName());
    deliverSubchannelState(subchannel1, ConnectivityStateInfo.forNonError(READY));
  }
    inOrder.verify(helper, never())
    lbResponseObserver.onNext(buildLbResponse(backends2));
    lbResponseObserver = lbResponseObserverCaptor.getValue();
        eq(new EquivalentAddressGroup(backends.get(0).addr, LB_BACKEND_ATTRS)),
        new ServerEntry("127.0.0.1", 2020, "token0004"));


    StreamObserver<LoadBalanceRequest> lbRequestObserver = lbRequestObservers.poll();
            Status.UNAVAILABLE.withDescription("You can get this error even if you are cached"));
    verify(helper).createOobChannel(eq(xattr(grpclbBalancerList)),
    // Attempted to connect to balancer
      return subchannel;
    deliverSubchannelState(subchannel, ConnectivityStateInfo.forNonError(IDLE));
  private void deliverResolvedAddresses(
    tracer5.inboundHeaders();
  public void roundRobinMode_subchannelStayTransientFailureUntilReady() {

import org.mockito.stubbing.Answer;
        eq(lbAuthority(0) + NO_USE_AUTHORITY_SUFFIX));

    // Simulate receiving LB response

    // Child pick_first eagerly calls requestConnection()
    inOrder.verify(helper).updateBalancingState(eq(READY), pickerCaptor.capture());
  }
  private BackoffPolicy backoffPolicy2;
    InOrder inOrder = inOrder(helper);
import io.grpc.inprocess.InProcessServerBuilder;
    // Fast-forward to a moment before the retry, the time spent in the last try is deducted.
      new FakeClock.TaskFilter() {

      @Override
    // not in backends2, closed
    // Create balancer and backend addresses
    subtestShutdownWithoutSubchannel(GrpclbConfig.create(Mode.ROUND_ROBIN));
                    .setLoadBalanceToken("token0003")
      inOrder.verify(mockLbService).balanceLoad(lbResponseObserverCaptor.capture());
        verify(subchannel).shutdown();
        eq(LoadBalanceRequest.newBuilder().setInitialRequest(
    inOrder.verify(helper).updateBalancingState(eq(READY), pickerCaptor.capture());
    // Load reporting task is scheduled
    // The child pick_first creates the first subchannel

    assertThat(result.getStatus().getDescription()).isEqualTo(error.getDescription());
    lbResponseObserver.onNext(buildLbResponse(backends2));
    lbRequestObserver = lbRequestObservers.poll();
    Metadata headers1 = new Metadata();

  }

        eq(lbAuthority(0) + NO_USE_AUTHORITY_SUFFIX));
      }
            .build());
    // dropList[0], pickList[1]
    ManagedChannel oobChannel = fakeOobChannels.poll();
  @Test
    inOrder.verify(helper, atLeast(0)).getSynchronizationContext();
      verify(subchannelPool).returnSubchannel(eq(subchannel), any(ConnectivityStateInfo.class));
import static org.junit.Assert.assertTrue;
import io.grpc.EquivalentAddressGroup;
    Subchannel subchannel1 = mockSubchannels.poll();
    List<EquivalentAddressGroup> goldenOobEagList =
        readyEntry.getChildPicker().pickSubchannel(mock(PickSubchannelArgs.class)).getSubchannel())
                Attributes.newBuilder()
    // ROUND_ROBIN: create one subchannel per server
        eq("fake-authority-1" + NO_USE_AUTHORITY_SUFFIX));
    assertThat(
      // A new stream to LB is created
    List<EquivalentAddressGroup> grpclbBalancerList = createResolvedBalancerAddresses(1);
  private static String lbAuthority(int unused) {
    public void requestConnection() {
    // createSubchannel() has ever been called only once

    assertThat(picker.dropList).isEmpty();

    assertEquals(1, fakeOobChannels.size());
        same(oobChannel), eq(xattr(grpclbBalancerList)));
            .build()));
    inOrder.verify(helper).refreshNameResolution();
      String authority = lb.getAttributes().get(GrpclbConstants.ATTR_LB_ADDR_AUTHORITY);
    serviceName = "bar.google.com";


    RoundRobinPicker picker = (RoundRobinPicker) pickerCaptor.getValue();
      assertThat(picker.dropList)
      return eags;
      unpooledSubchannelTracker.add(subchannel);
      inOrder.verify(helper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
        null,
                    .set(GrpclbConstants.ATTR_LB_ADDR_AUTHORITY, "fake-authority-1")
    assertThat(result.getStatus().getCode()).isEqualTo(Code.UNAVAILABLE);
        any(Attributes.class));
    deliverResolvedAddresses(Collections.<EquivalentAddressGroup>emptyList(), grpclbBalancerList);
            new FakeSocketAddress("fake-address-1"),
    @Override
import org.junit.runner.RunWith;
    // Verify child LB is updated with new addresses, NOT recreated
    // READY transition in fallback
    fallbackTestVerifyUseOfFallbackBackendLists(inOrder, backendList);
        subchannelPool,

    ConnectivityStateInfo errorOnCachedSubchannel1 =

          eq(LoadBalanceRequest.newBuilder().setInitialRequest(
    verify(subchannel, never()).requestConnection();
        subchannel1, ConnectivityStateInfo.forTransientFailure(Status.UNAVAILABLE));
    inOrder.verify(helper).updateBalancingState(eq(READY), pickerCaptor.capture());
        new ServerEntry("token0003"));  // drop




              .forName("fakeLb")

                + "Ignoring unexpected response type: INITIAL_RESPONSE")
    RoundRobinPicker picker1 = (RoundRobinPicker) pickerCaptor.getValue();
        serverListBuilder.addServers(Server.newBuilder()
    lbResponseObserver.onNext(buildLbResponse(Collections.<ServerEntry>emptyList()));
        new EquivalentAddressGroup(backends1.get(0).addr, LB_BACKEND_ATTRS),
    assertSame(subchannel1, pick1.getSubchannel());
        new EquivalentAddressGroup(

  }
    verify(subchannel, never()).getAttributes();
        }
    assertEquals(1, lbRequestObservers.size());
      for (Subchannel subchannel : unpooledSubchannelTracker) {
  private class FakeHelper extends Helper {
    subchannelPool.clear();


        .inOrder();
        .updateBalancingState(eq(CONNECTING), any(SubchannelPicker.class));

import java.util.ArrayDeque;
    verify(helper).createOobChannel(eq(xattr(grpclbBalancerList)),
          .contains(GrpclbState.BALANCER_TIMEOUT_STATUS.getDescription());

    // Child pick_first picker returns withNoResult() when IDLE and requests connection
        .returnSubchannel(any(Subchannel.class), any(ConnectivityStateInfo.class));
    inOrder.verify(subchannelPool).takeOrCreateSubchannel(
    RoundRobinPicker picker10 = (RoundRobinPicker) pickerCaptor.getValue();
    assertEquals(1, lbRequestObservers.size());
    List<EquivalentAddressGroup> newGrpclbResolutionList = createResolvedBalancerAddresses(1);
import org.mockito.ArgumentMatchers;
      Status streamError = Status.UNAVAILABLE.withDescription("OOB stream broken");
    inOrder.verify(helper, never())


    CreateSubchannelArgs createSubchannelArgs = createSubchannelArgsCaptor.getValue();
      return channel;
/** Unit tests for {@link GrpclbLoadBalancer}. */
    deliverSubchannelState(subchannel1, ConnectivityStateInfo.forNonError(CONNECTING));
    // Only the first pick triggers requestConnection()
    deliverSubchannelState(subchannel2, ConnectivityStateInfo.forTransientFailure(error));
  @Test
    @Override
    verify(subchannel).updateAddresses(

    assertNextReport(
    deliverSubchannelState(subchannel1, ConnectivityStateInfo.forTransientFailure(error));
import org.junit.Before;
      List<EquivalentAddressGroup> balancerAddrs) {
    // Fallback timer expires (or not)
    // exit fall back by providing two new backends
    }
    List<EquivalentAddressGroup> grpclbBalancerList = createResolvedBalancerAddresses(1);
            InitialLoadBalanceRequest.newBuilder().setName(SERVICE_AUTHORITY).build())
      }
    deliverSubchannelState(subchannel1, ConnectivityStateInfo.forNonError(CONNECTING));
        Collections.<EquivalentAddressGroup>emptyList(),
    assertThat(picker.pickSubchannel(args)).isSameInstanceAs(PickResult.withNoResult());

import io.grpc.ManagedChannel;
    // Simulate receiving LB response
    assertEquals(1, fakeClock.numPendingTasks());

      if (server.addr != null) {
    // subchannel state is TRANSIENT_FAILURE. General state is unchanged.
    List<ServerEntry> serverList = Arrays.asList(
    lbResponseObserver.onNext(buildLbFallbackResponse());
    verify(subchannelPool)

        Collections.singletonList(
    tracer3.streamCreated(Attributes.EMPTY, new Metadata());
    verifyNoMoreInteractions(mockLbService);
    }
    // TRANSIENT_FAILURE

    PickResult updatedResult =
 *     http://www.apache.org/licenses/LICENSE-2.0
    }
import io.grpc.lb.v1.InitialLoadBalanceResponse;
        @Override
import io.grpc.LoadBalancer.ResolvedAddresses;
    logs.clear();
    List<EquivalentAddressGroup> grpclbBalancerList2 =
    deliverSubchannelState(subchannel1, ConnectivityStateInfo.forNonError(CONNECTING));
      if (tokens == null) {

    lbResponseObserver.onNext(buildInitialResponse(loadReportIntervalMillis));
@RunWith(JUnit4.class)

    // Verify the subchannel in the delegated picker
import org.junit.Test;
    verify(subchannel, never()).requestConnection();
    deliverResolvedAddresses(backendList, grpclbBalancerList);
        eq(LoadBalanceRequest.newBuilder().setInitialRequest(
      pickList.add(backend);
    // Subchannel goes IDLE, grpclb state should follow
    StreamObserver<LoadBalanceResponse> lbResponseObserver = lbResponseObserverCaptor.getValue();
    assertEquals(1, lbRequestObservers.size());
        grpclbBalancerList,
      });
    inOrder.verify(helper, never())
    // 1 out of 2 requests are to be dropped
    verify(subchannelPool)
        new BackendEntry(subchannel4, getLoadRecorder(), "token1002"))
    lbResponseObserver.onNext(buildInitialResponse());
    deliverResolvedAddresses(Collections.<EquivalentAddressGroup>emptyList(),
  public void nameResolutionFailsThenRecover() {


        "INFO: [grpclb-<api.google.com>] Got an LB initial response: " + buildInitialResponse());
  private final SynchronizationContext syncContext = new SynchronizationContext(
      List<EquivalentAddressGroup> backendList = createResolvedBackendAddresses(2);


    deliverResolvedAddresses(backendList2, grpclbBalancerList2);
        eq(new EquivalentAddressGroup(backend2a.addr, LB_BACKEND_ATTRS)),
        same(oobChannel), eq(xattr(grpclbBalancerList)));
    // No subchannel to fallback backends should have been created if no fallback happened

    StreamObserver<LoadBalanceRequest> lbRequestObserver = lbRequestObservers.poll();
            .build()));
    deliverSubchannelState(subchannel2, ConnectivityStateInfo.forNonError(CONNECTING));
    fakeClock.forwardNanos(10 - 4 - 1);

    verify(subchannelPool).takeOrCreateSubchannel(
        .updateBalancingState(any(ConnectivityState.class), any(SubchannelPicker.class));
    deliverResolvedAddresses(Collections.<EquivalentAddressGroup>emptyList(), grpclbBalancerList);

      final List<EquivalentAddressGroup> backendAddrs,
    assertThat(mockSubchannels).isEmpty();
  }
    // Name resolver sends new resolution results without any backend addr
        Collections.<EquivalentAddressGroup>emptyList(),
    }
    ServerEntry backend2a = new ServerEntry("127.0.0.1", 8000, "token1001");
    headers1.put(GrpclbConstants.TOKEN_METADATA_KEY, "LBTOKEN__OLD");
    PickResult result = pickerCaptor.getValue().pickSubchannel(mock(PickSubchannelArgs.class));
    assertNull(pick4.getSubchannel());
    InOrder inOrder = inOrder(helper, mockLbService, subchannelPool);
    inOrder.verify(helper).createSubchannel(createSubchannelArgsCaptor.capture());
    // dropList[1]: drop
        log(level, MessageFormat.format(template, args));
        Collections.<EquivalentAddressGroup>emptyList());
    List<ServerEntry> backends2 = Arrays.asList(
    public SynchronizationContext getSynchronizationContext() {
  @Test

    StreamObserver<LoadBalanceRequest> lbRequestObserver = lbRequestObservers.poll();
      assertEquals(1, lbRequestObservers.size());
                .build());
  @Test
    // subchannel should be updated, NOT recreated
        new ServerEntry("token0001"),  // drop


    lbRequestObserver = lbRequestObservers.poll();
        Arrays.asList(
    RoundRobinPicker picker = (RoundRobinPicker) pickerCaptor.getValue();
        new ServerEntry("127.0.0.1", 2010, "token0002"));
        new RoundRobinPicker(Collections.<DropEntry>emptyList(), Collections.singletonList(entry));
    @Override
    inOrder.verifyNoMoreInteractions();
    lbResponseObserver.onNext(buildLbResponse(backends2));
    assertEquals(1, lbRequestObservers.size());

    ManagedChannel oobChannel = fakeOobChannels.poll();
import io.grpc.internal.FakeClock;
            InitialLoadBalanceRequest.newBuilder().setName(SERVICE_AUTHORITY).build())

    CreateSubchannelArgs createSubchannelArgs = createSubchannelArgsCaptor.getValue();
    deliverSubchannelState(subchannel1, ConnectivityStateInfo.forNonError(CONNECTING));
    lbResponseObserver.onNext(buildInitialResponse());
        public boolean shouldAccept(Runnable command) {



    // New server list with drops
    deliverNameResolutionError(error);
    inOrder.verify(lbRequestObserver, never()).onNext(any(LoadBalanceRequest.class));
      assertEquals(1, lbRequestObservers.size());
    // GrpclbState will be shutdown, and a new one will be created
    assertSame(DROP_PICK_RESULT, pick2);
            .getSubchannel())
    RoundRobinPicker picker4 = (RoundRobinPicker) pickerCaptor.getValue();

    assertThat(picker.pickSubchannel(args)).isSameInstanceAs(PickResult.withNoResult());
    assertThat(createSubchannelArgs.getAddresses())
        pick1.getStreamTracerFactory().newClientStreamTracer(STREAM_INFO, new Metadata());
    // verify fallback
    deliverResolvedAddresses(
    inOrder.verify(helper).updateBalancingState(eq(CONNECTING), pickerCaptor.capture());

    assertThat(picker6.dropList).containsExactly(null, null);
      }
      // Fall back to the backends from resolver
    }
    // Switch to PICK_FIRST
    deliverResolvedAddresses(Collections.<EquivalentAddressGroup>emptyList(), grpclbBalancerList);
    Subchannel subchannel1 = mockSubchannels.poll();
    List<BackendEntry> pickList = Arrays.asList(b1, b2);
    for (ServerEntry server : servers) {
    Subchannel subchannel1 = mockSubchannels.poll();
    inOrder.verifyNoMoreInteractions();
        new ServerEntry("127.0.0.1", 2000, "token0001"),
    PickResult pick = pickerIdle.pickSubchannel(args);
    // This incident is logged
    inOrder.verify(helper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());

          .updateBalancingState(any(ConnectivityState.class), any(SubchannelPicker.class));
  }
    @Override
  }
            .build());
   * A test for a situation where we first only get backend addresses resolved and then in a
        Iterables.getOnlyElement(fakeClock.getPendingTasks(LOAD_REPORTING_TASK_FILTER));
  private List<Subchannel> fallbackTestVerifyUseOfFallbackBackendLists(
    deliverSubchannelState(subchannel2, ConnectivityStateInfo.forNonError(IDLE));

              final StreamObserver<LoadBalanceResponse> responseObserver) {
          @Override
    deliverSubchannelState(subchannel2, ConnectivityStateInfo.forNonError(READY));
    // Verify subchannel creation by child LB
    Subchannel subchannel1 = mockSubchannels.poll();
        .containsExactly(
    assertEquals(0, fakeClock.numPendingTasks(LOAD_REPORTING_TASK_FILTER));
    // Subchannel became READY
import io.grpc.lb.v1.Server;
  }

    // A NEW child LB and NEW subchannel are created upon recovery
    // Picking while IDLE triggers a new connection request


    public ScheduledExecutorService getScheduledExecutorService() {
    // Attempted to connect to balancer

    assertEquals(1, fakeClock.numPendingTasks(LOAD_REPORTING_TASK_FILTER));

    assertThat(picker1.pickList).containsExactly(
  }


        finalEntry.getChildPicker().pickSubchannel(mock(PickSubchannelArgs.class)).getSubchannel())
            .setPort(server.addr.getPort())

    inOrder.verify(helper, atLeast(0)).getSynchronizationContext();
import com.google.protobuf.util.Timestamps;
  @Test
    assertThat(failureResult.getStatus()).isEqualTo(error);
    lbResponseObserver = lbResponseObserverCaptor.getValue();
import javax.annotation.Nullable;
  @Test
  @Test

      lbRequestObserver = lbRequestObservers.poll();
        eq(new EquivalentAddressGroup(backends2.get(2).addr, LB_BACKEND_ATTRS)),
    InOrder inOrder = inOrder(helper, subchannelPool);
    ////////////////////////////////////////////////////////////////
    Subchannel subchannel2 = mockSubchannels.poll();

    ArrayList<Subchannel> subchannels = new ArrayList<>(mockSubchannels);
        .updateBalancingState(eq(CONNECTING), any(SubchannelPicker.class));
    ManagedChannel oobChannel = fakeOobChannels.poll();
    lbResponseObserver.onNext(buildLbResponse(backends1));
  public void pickFirstMode_serviceConfigTimeout_fallback() throws Exception {

    List<ServerEntry> backends2 =

        new ServerEntry("127.0.0.1", 2010, "token0002"));
        .inOrder();
    verify(backoffPolicyProvider, times(2)).get();
      logs.clear();
  }
    assertThat(picker1.dropList).containsExactly(null, null);
            new EquivalentAddressGroup(backends1.get(1).addr, eagAttrsWithToken("token0002")));
    assertThat(((RoundRobinPicker) pickerCaptor.getValue()).pickList)
  public void switchMode_nullLbPolicy() throws Exception {

    verify(helper).createOobChannel(eq(goldenOobEagList),

        backendList, grpclbBalancerList, GrpclbConfig.create(Mode.ROUND_ROBIN, null, timeout));
    assertThat(picker1.dropList).containsExactly(null, null);
    lbResponseObserver.onNext(buildLbResponse(Collections.<ServerEntry>emptyList()));
  @Test
      inOrder.verify(helper, never())
        "DEBUG: [grpclb-<api.google.com>] Got an LB response: " + buildLbResponse(backends1))
        new ServerEntry("127.0.0.1", 2000, "token0001"),
  private static final FakeClock.TaskFilter LB_RPC_RETRY_TASK_FILTER =
    assertEquals(0, fakeClock.numPendingTasks(LB_RPC_RETRY_TASK_FILTER));
  private static List<EquivalentAddressGroup> createResolvedBalancerAddresses(int n) {
import static org.mockito.Mockito.inOrder;

  }
    // are already operating with fallback backends a fallback timer should not be started to move

    assertThat(oobChannel.isShutdown()).isTrue();
        null,
      StreamObserver<LoadBalanceResponse> lbResponseObserver = lbResponseObserverCaptor.getValue();

   */
    verify(subchannelPool).takeOrCreateSubchannel(
            InitialLoadBalanceRequest.newBuilder().setName(SERVICE_AUTHORITY).build())
  }
            new EquivalentAddressGroup(
            new ServerEntry("127.0.0.1", 2030, "token0005"),  // New address appearing second time

        new DropEntry(getLoadRecorder(), "token0003")).inOrder();
        new EquivalentAddressGroup(backend1a.addr, LB_BACKEND_ATTRS),
    inOrder = inOrder(lbRequestObserver);
        balancer.acceptResolvedAddresses(

    assertEquals(1, lbRequestObservers.size());
    verify(subchannel1).requestConnection();
    PickResult result = pickerCaptor.getValue().pickSubchannel(mock(PickSubchannelArgs.class));
      fakeClock.forwardTime(1, TimeUnit.MILLISECONDS);
            new ServerEntry("127.0.0.1", 2030, "token0003"),  // New address
    assertEquals(1, fakeOobChannels.size());
                    .set(GrpclbConstants.TOKEN_ATTRIBUTE_KEY, "value")
    verify(mockLbService).balanceLoad(lbResponseObserverCaptor.capture());


  private static Attributes eagAttrsWithToken(String token) {

    assertThat(logs)
    // Balancer returns a server list
    deliverResolvedAddresses(
    when(args5.getHeaders()).thenReturn(headers5);

    //////////////////////////////////////////////////////////////////////
 * distributed under the License is distributed on an "AS IS" BASIS,
    InOrder helperInOrder = inOrder(helper, subchannelPool);
    // existing subchannels must be returned immediately to gracefully shutdown.
    //////////////////////////////////

        .inOrder();
              AdditionalAnswers

            .setNumCallsFinished(1)  // pick2
    ChildLbPickerEntry updatedEntry = (ChildLbPickerEntry) picker3.pickList.get(0);
    // New LB address is updated to the OobChannel
    fallbackTestVerifyUseOfFallbackBackendLists(inOrder, backendList);
    scheduledTask.command.run();
  private GrpclbLoadBalancer balancer;
    inOrder.verify(backoffPolicyProvider).get();
    assertEquals(0, fakeClock.numPendingTasks(LOAD_REPORTING_TASK_FILTER));
    inOrder.verifyNoMoreInteractions();
    assertEquals(2, mockSubchannels.size());
    inOrder.verify(backoffPolicy2).nextBackoffNanos();
    tracer5.streamCreated(Attributes.EMPTY, new Metadata());
    // Only one subchannel is created by the child LB
  }
        }));
        }
    assertThat(logs).containsExactly(
    verify(subchannel, times(2)).requestConnection();
      List<ServerEntry> serverList2 = Arrays.asList(

        .build();
        .inOrder();
    List<EquivalentAddressGroup> grpclbBalancerList = createResolvedBalancerAddresses(1);

    DropEntry d = new DropEntry(loadRecorder, "LBTOKEN0003");
    verify(subchannel, never()).getAttributes();
    fakeClock.forwardNanos(4);
      mockSubchannels.add(subchannel);

import static org.mockito.Mockito.times;
      InOrder inOrder, List<EquivalentAddressGroup> addrs,
    inOrder.verify(helper, atLeast(1))
  @Test
  @Mock
    assertThat(logs).containsExactly(
    ArgumentCaptor<Throwable> throwableCaptor = ArgumentCaptor.forClass(Throwable.class);
    assertEquals(1, fakeOobChannels.size());

    logs.clear();
    verify(subchannel4).requestConnection();
        eq(new EquivalentAddressGroup(backends1.get(0).addr, LB_BACKEND_ATTRS)),
    verify(subchannelPool).takeOrCreateSubchannel(
    // dropList[1]: drop
    GrpclbClientLoadRecorder loadRecorder =
    assertThat(picker.pickSubchannel(args)).isSameInstanceAs(DROP_PICK_RESULT);
    verify(mockLbService).balanceLoad(lbResponseObserverCaptor.capture());

          eq(backendList.get(0)), any(Attributes.class));
    assertSame(b1.result, picker.pickSubchannel(args1));
    lbResponseObserver.onNext(buildLbResponse(backends1));
      new ArrayDeque<>();
  private void assertNextReport(
import static org.junit.Assert.assertSame;
    backendList = createResolvedBackendAddresses(1);
  public void grpclbWorking_pickFirstMode() throws Exception {
import io.grpc.Metadata;
            .setNumCallsFinishedWithClientFailedToSend(1)   // pick1
    List<EquivalentAddressGroup> grpclbBalancerList = createResolvedBalancerAddresses(1);
  public void grpclbFallback_balancerLost() {
    deliverResolvedAddresses(Collections.<EquivalentAddressGroup>emptyList(), grpclbBalancerList);
    assertThat(result.getStatus().getDescription()).contains(streamError.getDescription());

        .updateBalancingState(eq(CONNECTING), any(SubchannelPicker.class));
    inOrder.verify(helper).updateBalancingState(eq(READY), pickerCaptor.capture());
    // 4th report includes end of pick1 and drop of pick4
import io.grpc.LoadBalancer.PickResult;
}

    verify(mockLbService).balanceLoad(lbResponseObserverCaptor.capture());
    assertThat(pick.getSubchannel()).isNull();

        eq(LoadBalanceRequest.newBuilder().setInitialRequest(
    // backends2[2], will be kept
    ManagedChannel oobChannel = fakeOobChannels.poll();
        .returnSubchannel(any(Subchannel.class), any(ConnectivityStateInfo.class));
        inOrder, lbRequestObserver, loadReportIntervalMillis,
  public void switchServiceName() throws Exception {
        new EquivalentAddressGroup(backends1.get(1).addr, LB_BACKEND_ATTRS),
    deliverSubchannelState(subchannel1, ConnectivityStateInfo.forNonError(SHUTDOWN));
    logs.clear();
    // Will not affect the round robin list at all
                @Override
    inOrder.verify(helper, atLeast(1))
        eq(Arrays.asList(
            "INFO: [grpclb-<api.google.com>] Created",

    assertThat(mockSubchannels).hasSize(1);
        any(Attributes.class));
      // The inbound RPC finishes and closes its context. The outbound RPC's control plane RPC
    long loadReportIntervalMillis = 1983;
  @Test
    verify(mockLbService).balanceLoad(lbResponseObserverCaptor.capture());
    assertThat(picker3.pickList).containsExactly(
      inOrder.verify(helper).updateBalancingState(eq(READY), pickerCaptor.capture());
    RoundRobinPicker picker0 = (RoundRobinPicker) pickerCaptor.getValue();
        any(Attributes.class));
    lbResponseObserver.onNext(buildInitialResponse());
    // The child LB will notify our helper, which updates grpclb state
            .setIpAddress(ByteString.copyFrom(server.addr.getAddress().getAddress()))
      fallbackTestVerifyUseOfBalancerBackendLists(inOrder, serverList2);
        new ServerEntry("token0003"),  // drop
            .build()));
  }
    lbResponseObserver.onNext(buildLbResponse(serverList));

    verify(mockLbService).balanceLoad(lbResponseObserverCaptor.capture());
  @Captor
    ClientStreamTracer tracer3 =
import javax.annotation.Nonnull;
    // Retry task cancelled
import io.grpc.Attributes;
    verify(subchannelPool, never())
        Collections.<EquivalentAddressGroup>emptyList(),
  private GrpclbClientLoadRecorder getLoadRecorder() {
    assertEquals(0, fakeClock.numPendingTasks(LB_RPC_RETRY_TASK_FILTER));
    lbResponseObserver.onNext(buildLbResponse(backends1));
import io.grpc.grpclb.GrpclbState.IdleSubchannelEntry;
    RoundRobinPicker picker4 = (RoundRobinPicker) pickerCaptor.getValue();
    ManagedChannel oobChannel = fakeOobChannels.poll();
    verify(args3).getHeaders();

        .updateBalancingState(any(ConnectivityState.class), any(SubchannelPicker.class));
    //////////////////////////////////////////////////////////////////////
    // Break all subchannel connections
  public void roundRobinPickerWithIdleEntry_noDrop() {
    // Balancer closes the stream, scheduled reporting task cancelled
    // the previous list, thus a new picker is created
    deliverSubchannelState(subchannel2, ConnectivityStateInfo.forNonError(READY));
    assertThat(picker8.pickList).containsExactly(
    inOrder.verifyNoMoreInteractions();
        ClientStats.newBuilder()
    assertEquals(1, fakeOobChannels.size());
      fakeOobChannels.add(channel);
    inOrder.verify(helper, never())
    // Switch to different serviceName

        subchannel1.getAddresses());
    verify(subchannel).requestConnection();
        new ServerEntry("127.0.0.1", 2020, "token0004"));
    PickResult result = pickerCaptor.getValue().pickSubchannel(mock(PickSubchannelArgs.class));
    StreamObserver<LoadBalanceRequest> lbRequestObserver = lbRequestObservers.poll();
        Arrays.asList(
      verify(mockLbService, times(2)).balanceLoad(lbResponseObserverCaptor.capture());
    InOrder inOrder = inOrder(lbRequestObserver);
        .build();
    Subchannel subchannel = mockSubchannels.poll();
    assertEquals(1, lbRequestObservers.size());

    long loadReportIntervalMillis = 1983;
                    .build()
            new ServerEntry("token0006"));  // drop
      lbResponseObserver.onError(Status.UNAVAILABLE.asException());

    @Override
    inOrder.verify(helper).updateBalancingState(eq(READY), pickerCaptor.capture());
        public void uncaughtException(Thread t, Throwable e) {
    deliverSubchannelState(subchannel2, ConnectivityStateInfo.forNonError(CONNECTING));
    InOrder inOrder = inOrder(helper);
    long loadReportIntervalMillis = 1983;
    assertEquals(1, lbRequestObservers.size()); // No additional RPC
            new FakeSocketAddress("fake-address-2"),
 * See the License for the specific language governing permissions and
    assertEquals(1, fakeOobChannels.size());
        any(Attributes.class));
    }

    try {

    assertEquals(0, fakeClock.numPendingTasks(FALLBACK_MODE_TASK_FILTER));
    inOrder.verify(helper).updateBalancingState(eq(CONNECTING), any(SubchannelPicker.class));

    StreamObserver<LoadBalanceResponse> lbResponseObserver = lbResponseObserverCaptor.getValue();
  private static class FakeSubchannel extends Subchannel {
        eq(lbAuthority(0) + NO_USE_AUTHORITY_SUFFIX));

  }
    verify(subchannelPool, never())
  @Test
    List<EquivalentAddressGroup> grpclbBalancerList = createResolvedBalancerAddresses(1);
    verify(lbRequestObserver).onNext(
    ChildLbPickerEntry updatedEntry = (ChildLbPickerEntry) picker2.pickList.get(0);
    Subchannel subchannel3 = mockSubchannels.poll();
import io.grpc.lb.v1.InitialLoadBalanceRequest;
      deliverSubchannelState(subchannel, ConnectivityStateInfo.forTransientFailure(error));

    @Override
        subchannel2.getAddresses());

    assertEquals(1, lbRequestObservers.size());
   * are already in use.
    assertNextReport(
        eq(new EquivalentAddressGroup(backends2.get(0).addr, LB_BACKEND_ATTRS)),
        null,
            InitialLoadBalanceRequest.newBuilder().setName(SERVICE_AUTHORITY).build())
    inOrder.verifyNoMoreInteractions();

    GrpclbClientLoadRecorder loadRecorder =
    // Attempted to connect to balancer
    ////////////////////////////////////////////////
        inOrder, lbRequestObserver, loadReportIntervalMillis,
    assertEquals(1, fakeOobChannels.size());
    @Override
    // Balancer-provided server list now in effect
    ChildLbPickerEntry readyEntry = (ChildLbPickerEntry) pickerReady.pickList.get(0);
        new ServerEntry("127.0.0.1", 2010, "token0002"));
    FakeClock.ScheduledTask scheduledTask =
    RoundRobinPicker picker2 = (RoundRobinPicker) pickerCaptor.getValue();
    assertEquals(0, fakeClock.runDueTasks());
    // Then time for retry
  }
      picker = (RoundRobinPicker) pickerCaptor.getValue();
    ServerEntry(String host, int port, String token) {

    logs.clear();


        pick5.getStreamTracerFactory().newClientStreamTracer(STREAM_INFO, new Metadata());
    assertSame(b1.result, picker.pickSubchannel(args3));
          eq(LoadBalanceRequest.newBuilder()

            InitialLoadBalanceRequest.newBuilder().setName(SERVICE_AUTHORITY).build())
        .containsExactly(
        Iterables.getOnlyElement(fakeClock.getPendingTasks(LB_RPC_RETRY_TASK_FILTER));
    inOrder.verify(subchannelPool).takeOrCreateSubchannel(
    assertEquals(1, fakeClock.numPendingTasks(FALLBACK_MODE_TASK_FILTER));
        eq(new EquivalentAddressGroup(backend1b.addr, LB_BACKEND_ATTRS)),
    assertEquals(2, mockSubchannels.size());
    inOrder.verify(helper, atLeast(1))

import static org.mockito.Mockito.atLeast;
    verify(subchannelPool, never())
    inOrder.verify(backoffPolicyProvider).get();
    // READY
    private List<EquivalentAddressGroup> eags;
        helper,
    assertThat(picker0.pickList).hasSize(1);
      if (balancer != null) {
    return LoadBalanceResponse.newBuilder()
    // Name resolver gives the first two backend addresses
    }
    inOrder.verifyNoMoreInteractions();


    assertThat(result.getStatus().getDescription()).contains(error.getDescription());
    syncContext.execute(new Runnable() {
  }
    List<ServerEntry> backends1 = Arrays.asList(
    mockSubchannels.clear();

            .setLoadBalanceToken(server.token)
import org.mockito.AdditionalAnswers;
    deliverResolvedAddresses(backendList, grpclbBalancerList);
    deliverSubchannelState(subchannel, ConnectivityStateInfo.forNonError(READY));
        new ServerEntry("127.0.0.1", 2000, "token0001"),
        // balancer should have closed the LB stream, terminating the OOB channel.
    assertThat(picker3.pickList).containsExactly(
    ManagedChannel oobChannel = fakeOobChannels.poll();
      // should not be impacted (no retry).
        ClientStats.newBuilder()
      list.add(new EquivalentAddressGroup(addr));
    inOrder.verify(helper, atLeast(0)).getScheduledExecutorService();
      }

      ClientStreamTracer.StreamInfo.newBuilder().build();
        .build();
    subtestGrpclbFallbackTimeout(true, 12345);
    ConnectivityStateInfo errorState1 =
    List<ServerEntry> backends1 = Arrays.asList(
    deliverSubchannelState(subchannel2, ConnectivityStateInfo.forNonError(READY));

  public void grpclbThenNameResolutionFails() {
import static io.grpc.ConnectivityState.TRANSIENT_FAILURE;
    // Reporting task cancelled
        .isEqualTo(Code.CANCELLED);
        .returnSubchannel(any(Subchannel.class), any(ConnectivityStateInfo.class));
    }

    // pick1 ended without sending anything
    lbResponseObserver.onNext(buildInitialResponse(1983));
    tracer1.streamCreated(Attributes.EMPTY, new Metadata());

    }
    InOrder inOrder = inOrder(helper);


    inOrder.verify(helper).updateBalancingState(eq(READY), pickerCaptor.capture());
        new ServerEntry("127.0.0.1", 2000, "token0001"),
    logs.clear();



    }
    }
    assertEquals(2, mockSubchannels.size());
    return balancer.getGrpclbState().getLoadRecorder();
    // Receive the same Lb address again

        .startsWith(GrpclbState.NO_FALLBACK_BACKENDS_STATUS.getDescription());
    RoundRobinPicker picker7 = (RoundRobinPicker) pickerCaptor.getValue();
            .build()));
        GrpclbConfig.create(Mode.ROUND_ROBIN, serviceName, GrpclbState.FALLBACK_TIMEOUT_MS));
    StreamObserver<LoadBalanceRequest> lbRequestObserver = lbRequestObservers.poll();
    List<EquivalentAddressGroup> grpclbBalancerList = createResolvedBalancerAddresses(1);
        new ServerEntry("127.0.0.1", 2000, "token0001"),
    subtestGrpclbFallbackTimeout(false, GrpclbState.FALLBACK_TIMEOUT_MS);
            .setNumCallsStarted(1)  // pick5
    // Fallback timer is started as soon as the addresses are resolved.

    inOrder.verify(helper).refreshNameResolution();
    CreateSubchannelArgs createSubchannelArgs = createSubchannelArgsCaptor.getValue();
    PickResult pick = picker4.pickSubchannel(args);
    assertThat(picker.pickSubchannel(args)).isSameInstanceAs(PickResult.withNoResult());
        ClientStats.newBuilder().build());
        .updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
    verify(lbRequestObserver).onNext(
    assertSame(subchannel1, pick1p.getSubchannel());
        ClientStats.newBuilder()
    StreamObserver<LoadBalanceResponse> lbResponseObserver = lbResponseObserverCaptor.getValue();
    assertThat(lbRequestObservers).hasSize(1);
      return SERVICE_AUTHORITY;
    RoundRobinPicker picker3 = (RoundRobinPicker) pickerCaptor.getValue();
    Metadata headers3 = new Metadata();
    lbResponseObserver.onNext(buildLbResponse(backends));
import java.net.SocketAddress;
    StreamObserver<LoadBalanceRequest> lbRequestObserver = lbRequestObservers.poll();
    assertThat(picker9.pickList).containsExactly(
      }

import io.grpc.ConnectivityState;
    // Fall back to the backends from resolver
    }
    }
    assertThat(updatedResult.getSubchannel()).isEqualTo(subchannel);
    // Name resolver returns balancer and backend addresses
      return fakeClock.getScheduledExecutorService();
  public void abundantInitialResponse() {
    lbResponseObserver.onNext(buildInitialResponse(loadReportIntervalMillis));
    lbResponseObserver.onError(Status.UNAVAILABLE.asException());

    verify(mockLbService).balanceLoad(lbResponseObserverCaptor.capture());
    // Fallback timer is started as soon as the addresses are resolved.
    ///////////////////////////////////////////////////////////////////////////////////////
    final String token;
    assertThat(error.getCode()).isEqualTo(Code.UNAVAILABLE);
    assertThat(
    assertEquals(addrs.size(), mockSubchannels.size());
    List<EquivalentAddressGroup> grpclbBalancerList = createResolvedBalancerAddresses(1);
    // Let name resolution fail before round-robin list is ready
                    .build()),
    deliverResolvedAddresses(
    assertEquals(1, lbRequestObservers.size());
  }

            .build());
    StreamObserver<LoadBalanceResponse> lbResponseObserver = lbResponseObserverCaptor.getValue();
    for (Subchannel subchannel : mockSubchannels) {
  private final FakeClock fakeClock = new FakeClock();
            new EquivalentAddressGroup(backends1.get(0).addr, eagAttrsWithToken("token0001")),
        null,
    verify(subchannelPool, never())
import io.grpc.grpclb.GrpclbState.BackendEntry;
    ArrayList<String> tokens = new ArrayList<>();
                  responseObserver.onCompleted();
    assertThat(picker1.dropList).containsExactly(null, null);
      listener.onSubchannelState(newState);
    assertEquals(1, fakeOobChannels.size());
        inOrder, lbRequestObserver, loadReportIntervalMillis,
    assertSame(b2.result, picker.pickSubchannel(args2));
      }
    verify(subchannelPool)
            InitialLoadBalanceResponse.newBuilder()
    lbResponseObserver.onNext(buildLbResponse(backends1));
    assertThat(picker0.pickList.get(0)).isInstanceOf(ChildLbPickerEntry.class);
    // Simulate receiving LB response for PICK_FIRST
  private static final String SERVICE_AUTHORITY = "api.google.com";
    // Later a new name resolution call happens and we get both backend and LB addresses. Since we
        .updateBalancingState(any(ConnectivityState.class), any(SubchannelPicker.class));
    // 6th report includes pick5's end
    lbResponseObserver.onNext(buildLbResponse(serverList));
    }
    List<EquivalentAddressGroup> backendList = createResolvedBackendAddresses(2);
      verify(lbRequestObserver).onNext(
            InitialLoadBalanceRequest.newBuilder().setName(SERVICE_AUTHORITY).build())

          .updateBalancingState(any(ConnectivityState.class), any(SubchannelPicker.class));


                  InitialLoadBalanceRequest.newBuilder().setName(SERVICE_AUTHORITY).build())
        eq(LoadBalanceRequest.newBuilder().setInitialRequest(
  }
    assertEquals(1, lbRequestObservers.size());
    logs.clear();

      assertEquals(1, lbRequestObservers.size());
import io.grpc.lb.v1.LoadBalancerGrpc;

    inOrder.verify(helper).updateOobChannelAddresses(
    deliverResolvedAddresses(backendAddrs, balancerAddrs, GrpclbConfig.create(Mode.ROUND_ROBIN));
            return requestObserver;

    verify(subchannel, times(3)).requestConnection();
    inOrder.verify(helper, atLeast(1)).updateBalancingState(eq(READY), pickerCaptor.capture());
        new DropEntry(getLoadRecorder(), "token0006")).inOrder();
    // PICK_FIRST Subchannel: child LB creates it
    assertEquals(1, lbRequestObservers.size());
    inOrder.verify(subchannelPool).takeOrCreateSubchannel(
  @Test
          public StreamObserver<LoadBalanceRequest> balanceLoad(
        inOrder, lbRequestObserver, loadReportIntervalMillis,
    ServerList.Builder serverListBuilder = ServerList.newBuilder();
        logs.add(level + ": " + msg);
            .setClientStats(
    assertThat(error.getDescription()).isEqualTo("No backend or balancer addresses found");
    }

        Collections.<EquivalentAddressGroup>emptyList(),
    inOrder.verifyNoMoreInteractions();
      for (Subchannel subchannel : subchannels) {
    BackendEntry b1 = new BackendEntry(subchannel, loadRecorder, "LBTOKEN0001");
    List<ServerEntry> serverList = Arrays.asList(

    List<EquivalentAddressGroup> grpclbBalancerList = createResolvedBalancerAddresses(1);
    for (Subchannel subchannel : subchannels) {
    deliverSubchannelState(subchannel2, ConnectivityStateInfo.forNonError(READY));
      Subchannel subchannel = subchannels.get(i);

    deliverResolvedAddresses(
  }
    assertEquals(0, fakeClock.numPendingTasks(LB_RPC_RETRY_TASK_FILTER));
    verify(subchannelPool).takeOrCreateSubchannel(
          delegatesTo(new CachedSubchannelPool(helper)));
                Attributes.newBuilder()
    // RPC error status includes errors of subchannels to balancer-provided backends
    deliverSubchannelState(subchannel1, ConnectivityStateInfo.forNonError(CONNECTING));
    // No picker created because balancer is still using the results from the last stream
    when(backoffPolicy2.nextBackoffNanos()).thenReturn(10L, 100L);
      // connections are lost
      lbResponseObserver.onNext(buildInitialResponse());

    deliverResolvedAddresses(Collections.<EquivalentAddressGroup>emptyList(),
    public ChannelLogger getChannelLogger() {
      StreamObserver<LoadBalanceRequest> lbRequestObserver = lbRequestObservers.poll();
  @Before
        @Nonnull ConnectivityState newState, @Nonnull SubchannelPicker newPicker) {
    verify(mockLbService).balanceLoad(lbResponseObserverCaptor.capture());

      verify(helper).createOobChannel(eq(xattr(grpclbBalancerList)),

    // Simulate receiving LB response
    inOrder.verify(subchannelPool, never()).takeOrCreateSubchannel(
  }
    for (int i = 0; i < n; i++) {
   * later name resolution get both backend and load balancer addresses. The first instance
    InOrder inOrder = inOrder(helper, subchannelPool);
        new ServerEntry("127.0.0.1", 2000, "token0001"),
        new EquivalentAddressGroup(
  @Test

        backend = new BackendEntry(subchannel);
      currentPicker = newPicker;
    // Break the LB stream before timer expires
    deliverResolvedAddresses(Collections.<EquivalentAddressGroup>emptyList(), grpclbBalancerList);
    // pick5 sent and received headers
    assertEquals(1, fakeOobChannels.size());
 * Unless required by applicable law or agreed to in writing, software

            InitialLoadBalanceRequest.newBuilder().setName(SERVICE_AUTHORITY).build())
    inOrder.verify(helper).createSubchannel(createSubchannelArgsCaptor.capture());
        readyEntry.getChildPicker().pickSubchannel(mock(PickSubchannelArgs.class)).getSubchannel())
  private void subtestShutdownWithoutSubchannel(GrpclbConfig grpclbConfig) {
import io.grpc.grpclb.GrpclbState.Mode;
  @SuppressWarnings("unchecked")
  private final SubchannelPool subchannelPool =
      this.addr = null;
    List<ServerEntry> backends1 = Arrays.asList(
  public void grpclbFallback_initialTimeout_serverListReceivedBeforeTimerExpires() {
    inOrder.verify(mockLbService).balanceLoad(lbResponseObserverCaptor.capture());
    assertThat(picker0.dropList).containsExactly(null, null);
                  .delegatesTo(new FakeSubchannel(args.getAddresses(), args.getAttributes())));
            .build()));
    verify(mockLbService).balanceLoad(lbResponseObserverCaptor.capture());
        new BackendEntry(subchannel1, getLoadRecorder(), "token0001"),
    } finally {
    //////////////////////////////////////////////////////////////////////
        eq(new EquivalentAddressGroup(backends1.get(0).addr, LB_BACKEND_ATTRS)),
    lbResponseObserver.onNext(buildInitialResponse());
    RoundRobinPicker picker9 = (RoundRobinPicker) pickerCaptor.getValue();
    StreamObserver<LoadBalanceRequest> lbRequestObserver = lbRequestObservers.poll();
        new LoadBalancerGrpc.LoadBalancerImplBase() {
    // Entering fallback mode - child LB is created for fallback backends
  @Test
import io.grpc.internal.BackoffPolicy;
   * we do not start a fallback timer as it will fail when it triggers if the fallback backends
    verify(subchannelPool, never())
        subchannel4.getAddresses());

    assertEquals(1, lbRequestObservers.size());
            .build());
  }
  }
        Attributes.newBuilder().set(GrpclbConstants.ATTR_LB_ADDRS, balancerAddrs).build();
    StreamObserver<LoadBalanceRequest> lbRequestObserver = lbRequestObservers.poll();

      return syncContext;
    lbResponseObserver.onNext(buildInitialResponse());

    StreamObserver<LoadBalanceResponse> lbResponseObserver = lbResponseObserverCaptor.getValue();
    assertThat(picker2.dropList).containsExactly(null, null);
    if (balancerBroken) {

        any(Attributes.class));

import static org.mockito.ArgumentMatchers.eq;
    lbResponseObserver.onNext(buildLbResponse(backends1));
    @Override
    verify(mockLbService).balanceLoad(lbResponseObserverCaptor.capture());
        new BackendEntry(subchannel2, getLoadRecorder(), "token0002"))
    List<EquivalentAddressGroup> grpclbBalancerList = createResolvedBalancerAddresses(1);
    // RR Mode: Ensure no updates before initial response
    ManagedChannel oobChannel = fakeOobChannels.poll();
    //////////////////////////////////////////////////////////////////////
        any(Attributes.class));
    PickResult pick5 = picker.pickSubchannel(args);
        Context.ROOT,
    // Create balancer and (empty) backend addresses
  }
        null, new DropEntry(getLoadRecorder(), "token0003"), null);
    lbRequestObserver = lbRequestObservers.poll();
    inOrder.verify(helper, never()).createSubchannel(any(CreateSubchannelArgs.class));
    if (tokens != null) {
        new BackendEntry(subchannel3, getLoadRecorder(), "token0005")).inOrder();
    // Report, no data
  public void grpclbFallback_subchannelsLost() {

      public void run() {
        new DropEntry(getLoadRecorder(), "token0003"),
      // When in fallback mode, fallback timer should not be scheduled when all backend
    deliverResolvedAddresses(Collections.<EquivalentAddressGroup>emptyList(), grpclbBalancerList);
    long loadReportIntervalMillis = 1983;
    Subchannel subchannel = mockSubchannels.poll();

    verify(args4, never()).getHeaders();
      FakeSubchannel subchannel =
    inOrder.verify(helper).updateBalancingState(eq(CONNECTING), any(SubchannelPicker.class));
  public void receiveNoBackendAndBalancerAddress() {
      lbResponseObserver = lbResponseObserverCaptor.getValue();
  private final ArrayDeque<ManagedChannel> fakeOobChannels = new ArrayDeque<>();
    // No report sent. No new task scheduled
    when(args4.getHeaders()).thenReturn(headers4);
    // A new LB stream is created
    lbResponseObserver.onNext(buildInitialResponse());
    deliverSubchannelState(subchannel, ConnectivityStateInfo.forNonError(IDLE));
    ServerEntry(String token) {
        pick3.getStreamTracerFactory().newClientStreamTracer(STREAM_INFO, new Metadata());
    assertEquals(1, fakeOobChannels.size());
    inOrder.verify(subchannelPool).takeOrCreateSubchannel(


    assertSame(b2.result, picker.pickSubchannel(args3));
    deliverResolvedAddresses(backendList, grpclbBalancerList);
    assertThat(picker.pickList).containsExactly(GrpclbState.BUFFER_ENTRY);
    };

    assertSame(b1.result, picker.pickSubchannel(args1));
            .build()));
    verify(subchannelPool)
    assertNextReport(
    // Child LB is shutdown (which shuts down its subchannel)
    verify(lbRequestObserver).onNext(eq(expectedInitialRequest));
  }
    deliverSubchannelState(subchannel4, ConnectivityStateInfo.forNonError(CONNECTING));
    PickResult pick3 = picker.pickSubchannel(args);
    StreamObserver<LoadBalanceRequest> requestObserver = lbRequestObservers.poll();
    lbResponseObserver.onCompleted();

 * Copyright 2016 The gRPC Authors
  @Test

    verify(subchannelPool)
            .build()));
    inOrder.verify(helper, atLeast(0))
    deliverResolvedAddresses(backendList, Collections.<EquivalentAddressGroup>emptyList());
    verify(subchannelPool)
        ClientStats.newBuilder().build());
    // New server list with drops
      this.attributes = attributes;
            new EquivalentAddressGroup(backends1.get(1).addr, eagAttrsWithToken("token0002")));

                    .setNumCalls(1)          // pick2

import io.grpc.stub.StreamObserver;
    inOrder.verify(helper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
        eq(lbAuthority(0) + NO_USE_AUTHORITY_SUFFIX));
  private static List<EquivalentAddressGroup> createResolvedBackendAddresses(int n) {
      mock(
    assertNextReport(
    assertTrue(DROP_PICK_RESULT.isDrop());
            .build()));

        new DropEntry(getLoadRecorder(), "token0003"),
    List<EquivalentAddressGroup> backendList = createResolvedBackendAddresses(2);

        .updateBalancingState(any(ConnectivityState.class), any(SubchannelPicker.class));
    inOrder.verify(helper).createSubchannel(any(CreateSubchannelArgs.class));
  }
    Status error = Status.UNAVAILABLE.withDescription("Simulated connection error");
    verify(subchannel1, times(2)).requestConnection();

    StreamObserver<LoadBalanceResponse> lbResponseObserver = lbResponseObserverCaptor.getValue();
    RoundRobinPicker picker3 = (RoundRobinPicker) pickerCaptor.getValue();
    return subchannels;

  public void setUp() throws Exception {
    assertEquals(0, fakeClock.numPendingTasks(LB_RPC_RETRY_TASK_FILTER));
      oobChannelTracker.add(channel);
        .inOrder();
import static org.mockito.ArgumentMatchers.anyString;
    assertEquals(0, fakeClock.numPendingTasks(LOAD_REPORTING_TASK_FILTER));
            .setNumCallsStarted(2)
    inOrder.verify(mockLbService).balanceLoad(lbResponseObserverCaptor.capture());
    return LoadBalanceResponse.newBuilder()
import static org.mockito.Mockito.when;
    // Only the first pick triggers requestConnection()
    verify(requestObserver).onError(throwableCaptor.capture());
        .returnSubchannel(same(subchannel1), eq(ConnectivityStateInfo.forNonError(IDLE)));
import io.grpc.lb.v1.ClientStats;

    assertSame(getLoadRecorder(), pick3.getStreamTracerFactory());
    }
        new ServerEntry("127.0.0.1", 2000, "token0001"),
    verify(lbRequestObserver).onNext(eq(expectedInitialRequest));
    List<EquivalentAddressGroup> grpclbBalancerList = createResolvedBalancerAddresses(1);
    Subchannel subchannel2 = mockSubchannels.poll();
    public ManagedChannel createOobChannel(EquivalentAddressGroup eag, String authority) {
    inOrder.verify(backoffPolicy1).nextBackoffNanos();
            .build()));

    inOrder.verify(helper).refreshNameResolution();
          SubchannelPool.class,
            .build());
        Collections.<EquivalentAddressGroup>emptyList(),
    ChildLbPickerEntry readyEntry = (ChildLbPickerEntry) picker1.pickList.get(0);

      // The error will NOT propagate to picker because fallback list is in use.
      this.token = token;
      verifyNoMoreInteractions(mockLbService);
    assertThat(mockSubchannels).isEmpty();


        balancer.handleNameResolutionError(error);
    List<EquivalentAddressGroup> backendList = createResolvedBackendAddresses(1);
        .updateBalancingState(any(ConnectivityState.class), any(SubchannelPicker.class));
    retryTask.command.run();
    }
    verify(args1).getHeaders();
    assertThat(result.getStatus().getDescription())
            new EquivalentAddressGroup(backends1.get(1).addr, eagAttrsWithToken("token0002")));

    inOrder.verify(helper).updateBalancingState(eq(IDLE), pickerCaptor.capture());
    assertThat(picker.pickList).containsExactly(
    inOrder.verify(subchannelPool).takeOrCreateSubchannel(
    picker = (RoundRobinPicker) pickerCaptor.getValue();
    InOrder inOrder = inOrder(helper, subchannelPool);
        eq(LoadBalanceRequest.newBuilder().setInitialRequest(
      verify(subchannelPool, never())
    Metadata headers5 = new Metadata();
    Subchannel subchannel = mockSubchannels.poll();
    StreamObserver<LoadBalanceRequest> lbRequestObserver = lbRequestObservers.poll();

    inOrder.verify(subchannelPool).takeOrCreateSubchannel(
    deliverResolvedAddresses(
    assertEquals(1, fakeOobChannels.size());
        new ServerEntry("127.0.0.1", 2000, "TOKEN1"),
import io.grpc.ClientStreamTracer;
            lbAttributes("fake-authority-2")),
    RoundRobinPicker picker = (RoundRobinPicker) pickerCaptor.getValue();

import static io.grpc.ConnectivityState.READY;
    List<DropEntry> dropList = Arrays.asList(null, d);
    // dropList[0], pickList[0]

    // READY
    ChildLbPickerEntry failureEntry = (ChildLbPickerEntry) picker1.pickList.get(0);
  private final ChannelLogger channelLogger = new ChannelLogger() {
    inOrder.verify(mockLbService).balanceLoad(lbResponseObserverCaptor.capture());
    // Then time for retry
    List<EquivalentAddressGroup> grpclbBalancerList = Arrays.asList(

    inOrder.verify(helper).updateBalancingState(eq(TRANSIENT_FAILURE), pickerCaptor.capture());
    // Child pick_first eagerly calls requestConnection()
    public String getAuthority() {
    assertThat(result.getStatus().getCode()).isEqualTo(Code.UNAVAILABLE);
import io.grpc.LoadBalancer.Helper;
    mockLbService = mock(LoadBalancerGrpc.LoadBalancerImplBase.class, delegatesTo(
    when(args3.getHeaders()).thenReturn(headers3);
      return channelLogger;
    // A new stream to LB is created
  @Test
    assertThat(mockSubchannels).hasSize(1);
  }
    }


    List<BackendEntry> pickList = Arrays.asList(b1, b2);
      } else {

    StreamObserver<LoadBalanceResponse> lbResponseObserver = lbResponseObserverCaptor.getValue();
    Status error = Iterables.getOnlyElement(picker.pickList).picked(args).getStatus();
    assertEquals(1, lbRequestObservers.size());

    // Simulate receiving LB response

        .isEqualTo(subchannel2);
    List<ServerEntry> backends1 = Arrays.asList(
    RoundRobinPicker picker2 = (RoundRobinPicker) pickerCaptor.getValue();
    @Override
        grpclbConfig);

    LoadBalanceRequest expectedInitialRequest =
    deliverResolvedAddresses(
        new EquivalentAddressGroup(new FakeSocketAddress("not-a-lb-address")));

    assertThat(picker4.dropList).containsExactly(null, null);
    Status error = Status.UNAUTHENTICATED.withDescription("Permission denied");

              .build();
      return attributes;
  @Mock
import java.net.InetSocketAddress;
    assertEquals(
        serverListBuilder.addServers(Server.newBuilder()
    deliverResolvedAddresses(

    lbResponseObserver.onNext(buildLbResponse(backends1));
  // Fallback or not within the period of the initial timeout.
    verifyNoMoreInteractions(backoffPolicyProvider);


    // Simulate receiving LB response
    verify(lbRequestObserver).onNext(
            + "description=No backend or balancer addresses found, cause=null}");
    // dropList[0], pickList[0]
    GrpclbClientLoadRecorder loadRecorder =
      // New backend addresses are used for fallback
      tokens.add(server.token);
    assertEquals(0, fakeClock.numPendingTasks(LOAD_REPORTING_TASK_FILTER));
        ConnectivityStateInfo.forTransientFailure(Status.UNAVAILABLE.withDescription("error1"));
      verify(subchannelPool).returnSubchannel(eq(subchannel), any(ConnectivityStateInfo.class));
        new ServerEntry("127.0.0.1", 2000, "token0001"),
          .containsExactly("INFO: [grpclb-<api.google.com>] Using fallback backends")
    List<ServerEntry> backends1 = Arrays.asList(
    inOrder.verify(helper, never())

    ///////////////////////////////////////////////////////////////

    Subchannel subchannel = mock(Subchannel.class);
    inOrder.verify(helper, never())

            doAnswer(closeRpc).when(requestObserver).onCompleted();
    pickFirstModeFallback(12345);
    }
    deliverSubchannelState(subchannel1, ConnectivityStateInfo.forNonError(CONNECTING));
    // No new connection request should have happened yet (beyond the first eager one)
              .setInitialRequest(
    assertThat(result.getStatus().getDescription())
    // Fallback time has been short-circuited
    //////////////////////////////////////////////////////////////////////
    verify(lbRequestObserver).onNext(
  public void shutdownWithoutSubchannel_roundRobin() throws Exception {
    // Simulate a race condition where the task has just started when its cancelled
    ManagedChannel oobChannel = fakeOobChannels.poll();
  @Mock

  }
        eq(lbAuthority(0) + NO_USE_AUTHORITY_SUFFIX));
    deliverSubchannelState(subchannel2, ConnectivityStateInfo.forNonError(READY));


    assertEquals(1, fakeClock.numPendingTasks(LB_RPC_RETRY_TASK_FILTER));
    inOrder.verify(helper).updateBalancingState(eq(CONNECTING), any(SubchannelPicker.class));
    @Override

      cancellableContext.close();
                    .setTimestamp(Timestamps.fromNanos(fakeClock.getTicker().read()))
            .build()));
    deliverResolvedAddresses(Collections.<EquivalentAddressGroup>emptyList(), grpclbBalancerList);
    assertThat(fakeClock.getPendingTasks(LOAD_REPORTING_TASK_FILTER))
        eq(LoadBalanceRequest.newBuilder().setInitialRequest(
    inOrder.verify(mockLbService).balanceLoad(lbResponseObserverCaptor.capture());
    verify(subchannel2).requestConnection();
        new EquivalentAddressGroup(backend2a.addr, LB_BACKEND_ATTRS),
            }
    assertFalse(oobChannel.isShutdown());
    List<Subchannel> subchannels = fallbackTestVerifyUseOfBalancerBackendLists(inOrder, serverList);

    }
    assertSame(DROP_PICK_RESULT, pick4);
    }
    /////////////////////////////////////////////
    PickResult readyResult =
            .setInitialRequest(

    verify(subchannel1).requestConnection();

  public void loadReporting() {
import org.junit.runners.JUnit4;
import static org.junit.Assert.assertNull;
    CancellableContext cancellableContext = Context.current().withCancellation();
    inOrder.verifyNoMoreInteractions();
      assertThat(logs)
    lbRequestObserver = lbRequestObservers.poll();
    inOrder.verify(mockLbService).balanceLoad(lbResponseObserverCaptor.capture());
            "DEBUG: [grpclb-<api.google.com>] Got an LB response: " + buildInitialResponse(9097),
    grpclbBalancerList = createResolvedBalancerAddresses(1);
    // prevents the cached subchannel to be used
        grpclbBalancerList);
    inOrder.verify(mockLbService).balanceLoad(lbResponseObserverCaptor.capture());
                InitialLoadBalanceRequest.newBuilder().setName(SERVICE_AUTHORITY).build())
    ServerEntry backend1a = new ServerEntry("127.0.0.1", 2000, "token0001");
      assertEquals(0, fakeClock.numPendingTasks(FALLBACK_MODE_TASK_FILTER));
    verify(helper).createOobChannel(eq(xattr(grpclbBalancerList)),
    assertFalse(oobChannel.isShutdown());
        eq(lbAuthority(0) + NO_USE_AUTHORITY_SUFFIX));
            InitialLoadBalanceRequest.newBuilder().setName(SERVICE_AUTHORITY).build())
      fallbackTestVerifyUseOfFallbackBackendLists(inOrder, backendList);
      lbResponseObserver.onNext(buildLbResponse(serverList2));
    assertEquals(
    inOrder.verify(helper, never())
    lbResponseObserver.onNext(buildInitialResponse(loadReportIntervalMillis));
    // A new stream is created
    ///////////////////////////////////////////////////////////////
    // Fallback timer expires with no response
    // RPC error status includes message of no backends provided by balancer
    @Override
      };
    if (timerExpires) {
    inOrder.verify(helper).createSubchannel(createSubchannelArgsCaptor.capture());
    verify(lbRequestObserver).onNext(
    InOrder inOrder = inOrder(helper, subchannelPool);
    List<EquivalentAddressGroup> backendList2 = createResolvedBackendAddresses(1);
    return list;
    // Simulates making RPCs within the context of an inbound RPC.
    deliverSubchannelState(subchannel1, ConnectivityStateInfo.forNonError(READY));

        .startsWith(GrpclbState.NO_FALLBACK_BACKENDS_STATUS.getDescription());
    Status error = Status.NOT_FOUND.withDescription("www.google.com not found");
    RoundRobinPicker picker0 = (RoundRobinPicker) pickerCaptor.getValue();
    assertThat(picker8.dropList).containsExactly(
    verify(lbRequestObserver).onNext(

    fakeClock.forwardNanos(1);
import io.grpc.lb.v1.ClientStatsPerToken;
    inOrder.verifyNoMoreInteractions();
  public void grpclbFallback_breakLbStreamBeforeFallbackTimerExpires() {
    assertEquals(1, fakeOobChannels.size());
          return command.toString().contains(GrpclbState.LoadReportingTask.class.getSimpleName());
    List<EquivalentAddressGroup> grpclbBalancerList = createResolvedBalancerAddresses(1);
    if (!(balancerBroken && allSubchannelsBroken)) {
        eq(LoadBalanceRequest.newBuilder()
        eq(LoadBalanceRequest.newBuilder().setInitialRequest(
    inOrder.verify(helper, atLeast(0)).getSynchronizationContext();
    assertThat(createSubchannelArgs.getAddresses())
    List<EquivalentAddressGroup> grpclbBalancerList = createResolvedBalancerAddresses(1);
  @Test

    StreamObserver<LoadBalanceRequest> lbRequestObserver = lbRequestObservers.poll();
import static org.mockito.Mockito.verify;
      }
   * will switch us to using fallback backends and it is important that in the second instance
      inOrder.verify(helper).refreshNameResolution();
  @Test
    List<EquivalentAddressGroup> backendList = createResolvedBackendAddresses(2);
      InOrder inOrder, List<EquivalentAddressGroup> addrs) {
    // Name resolver sends new resolution results without any backend addr or balancer addr
    inOrder.verify(helper, atLeast(1)).updateBalancingState(eq(READY), pickerCaptor.capture());
    balancer = new GrpclbLoadBalancer(
    verify(subchannel2, times(2)).requestConnection();
    verify(lbRequestObserver).onNext(

      verify(subchannelPool, never()).takeOrCreateSubchannel(
        .isEqualTo(subchannel);
 *
      SocketAddress addr = new FakeSocketAddress("fake-address-" + i);
            .addCallsFinishedWithDrop(

    RoundRobinPicker picker2 = (RoundRobinPicker) pickerCaptor.getValue();
                .setLoadBalancingPolicyConfig(grpclbConfig)
            InitialLoadBalanceRequest.newBuilder().setName(SERVICE_AUTHORITY).build())

        .updateBalancingState(any(ConnectivityState.class), any(SubchannelPicker.class));
    tracer1.streamClosed(Status.CANCELLED);
    inOrder.verify(helper).refreshNameResolution();
    verify(lbRequestObserver).onNext(
    // The existing token on the headers will be replaced
    Subchannel subchannel1 = mockSubchannels.poll();
    // Then time for retry
    public ManagedChannel createOobChannel(List<EquivalentAddressGroup> eag, String authority) {
        eq(lbAuthority(0) + NO_USE_AUTHORITY_SUFFIX));

    verify(subchannelPool)
            @Override


    // Reuse the existing OOB channel
            .setNumCallsStarted(1)
    // Load reporting task is scheduled
    return LoadBalanceResponse.newBuilder()
    lbResponseObserver.onNext(buildInitialResponse());
        updatedEntry.getChildPicker().pickSubchannel(mock(PickSubchannelArgs.class))
    fallbackTestVerifyUseOfBalancerBackendLists(inOrder, serverList);
          .isEqualTo(Code.UNAVAILABLE);
    StreamObserver<LoadBalanceResponse> lbResponseObserver = lbResponseObserverCaptor.getValue();
    assertEquals(1, fakeOobChannels.size());
    ClientStreamTracer tracer1 =
        inOrder.verify(helper).refreshNameResolution();
    // Name resolver then gives the last three backends
    verify(helper).createOobChannel(eq(xattr(grpclbBalancerList)),
            new ServerEntry("127.0.0.1", 2010, "token0004"),  // Existing address with token changed
    // Will start backoff sequence 1 (10ns)

  }
            ));
        inOrder, lbRequestObserver, loadReportIntervalMillis,

    inOrder.verify(helper).createOobChannel(eq(xattr(grpclbBalancerList)),
    // Disconnected subchannels

    BackendEntry b2 = new BackendEntry(subchannel, loadRecorder, "LBTOKEN0002");
                    .setNumCalls(1)   // pick4
      public void log(ChannelLogLevel level, String template, Object... args) {
    assertThat(createSubchannelArgs.getAddresses())
        GrpclbConfig.create(Mode.PICK_FIRST));

        subchannel3.getAddresses());
        .updateBalancingState(any(ConnectivityState.class), any(SubchannelPicker.class));

  public void roundRobinPickerWithDrop() {
    InOrder inOrder = inOrder(helper, subchannelPool);

            InitialLoadBalanceRequest.newBuilder().setName(SERVICE_AUTHORITY).build())
    StreamObserver<LoadBalanceResponse> lbResponseObserver = lbResponseObserverCaptor.getValue();
            .build()));
        .containsExactly(
      SocketAddress addr = new FakeSocketAddress("fake-address-" + i);
    // Recover with a subsequent success
    // New stream created
      InOrder inOrder, StreamObserver<LoadBalanceRequest> lbRequestObserver,
    StreamObserver<LoadBalanceResponse> lbResponseObserver = lbResponseObserverCaptor.getValue();
            new EquivalentAddressGroup(backends1.get(0).addr, eagAttrsWithToken("token0001")),
  private io.grpc.Server fakeLbServer;
    if (allSubchannelsBroken) {
import org.mockito.InOrder;
            .setNumCallsStarted(1)
    assertNextReport(
        any(Attributes.class));
    ManagedChannel oobChannel = fakeOobChannels.poll();
        eq(new EquivalentAddressGroup(backends.get(1).addr, LB_BACKEND_ATTRS)),
    logs.clear();
    StreamObserver<LoadBalanceResponse> lbResponseObserver = lbResponseObserverCaptor.getValue();

  public void grpclbMultipleAuthorities() throws Exception {
        .updateBalancingState(any(ConnectivityState.class), any(SubchannelPicker.class));
    // Create balancer and backend addresses
    assertEquals(1, lbRequestObservers.size());
        fakeClock.getStopwatchSupplier().get(),
    // Close lbStream
    verify(args1).getHeaders();

    verify(subchannel2).requestConnection();
      deliverSubchannelState(subchannel, ConnectivityStateInfo.forNonError(CONNECTING));
    assertEquals(1, fakeClock.numPendingTasks());
            new EquivalentAddressGroup(backends2.get(2).addr,

    when(args1.getHeaders()).thenReturn(headers1);
    final List<EquivalentAddressGroup> grpclbBalancerList = createResolvedBalancerAddresses(1);
    }
    }
import static com.google.common.truth.Truth.assertThat;
                Attributes.newBuilder()
      };
          .containsExactlyElementsIn(Collections.nCopies(addrs.size(), null));
    assertThat(readyResult.getSubchannel()).isEqualTo(subchannel);
        .isEqualTo(subchannel);
 *
    RoundRobinPicker picker = new RoundRobinPicker(Collections.<DropEntry>emptyList(), pickList);
  private final ArrayList<Subchannel> unpooledSubchannelTracker = new ArrayList<>();


    Subchannel subchannel2 = mockSubchannels.poll();
    ServerEntry backend1b = new ServerEntry("127.0.0.1", 2010, "token0002");
    // ROUND_ROBIN: create one subchannel per server
        .set(GrpclbConstants.ATTR_LB_ADDR_AUTHORITY, authority)
        null,
            new EquivalentAddressGroup(backends1.get(1).addr, eagAttrsWithToken("token0002")));
    verify(helper, never())
            Answer<Void> closeRpc = new Answer<Void>() {
  }
        eq(Arrays.asList(

          });
        new BackendEntry(subchannel2, getLoadRecorder(), "token0002"));
        eq(LoadBalanceRequest.newBuilder().setInitialRequest(
    List<EquivalentAddressGroup> grpclbBalancerList = createResolvedBalancerAddresses(1);
        Collections.<EquivalentAddressGroup>emptyList(),
    verify(args2).getHeaders();
    subtestGrpclbFallbackConnectionLost(true, true);
  @Test
import static org.mockito.Mockito.never;

    inOrder.verify(helper, never())

    // Simulate an abundant LB initial response, with a different report interval
    assertEquals(1, fakeClock.numPendingTasks(LOAD_REPORTING_TASK_FILTER));
    assertThat(picker0.pickList.get(0)).isInstanceOf(ChildLbPickerEntry.class);
    StreamObserver<LoadBalanceRequest> lbRequestObserver = lbRequestObservers.poll();
    pick1p.getStreamTracerFactory().newClientStreamTracer(STREAM_INFO, new Metadata());
    inOrder.verify(lbRequestObserver).onNext(

    assertEquals(0, fakeClock.numPendingTasks(LOAD_REPORTING_TASK_FILTER));
    inOrder.verify(backoffPolicy1).nextBackoffNanos();

  }
    when(args2.getHeaders()).thenReturn(headers2);
    assertThat(headers1.getAll(GrpclbConstants.TOKEN_METADATA_KEY)).containsExactly("LBTOKEN0001");
  private void subtestGrpclbFallbackTimeout(boolean timerExpires, long timeout) {
