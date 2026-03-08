    assertExactCallbackInvokes("onStateChange:" + UNAVAILABLE_STATE);

    // Fail this one too
import io.grpc.Status;
        "",

    assertEquals(TRANSIENT_FAILURE, internalSubchannel.getState());
    assertExactCallbackInvokes("onStateChange:READY");
  private static final String LOCALITY = "mars-olympus-mons-datacenter";
import static org.junit.Assert.assertTrue;
    assertExactCallbackInvokes("onStateChange:READY");
        LoadBalancer.CreateSubchannelArgs.newBuilder().setAddresses(addressGroups).build();
            isA(TransportLogger.class));
            isA(TransportLogger.class));
    transports.poll().listener.transportShutdown(Status.UNAVAILABLE,
    internalSubchannel = new InternalSubchannel(
    assertEquals(CONNECTING, internalSubchannel.getState());
    // Shut down InternalSubchannel before the transport is created.
        .newClientTransport(
        .set(NameResolver.ATTR_BACKEND_SERVICE, BACKEND_SERVICE)
    inOrder.verifyNoMoreInteractions();
  public void updateAddresses_emptyEagList_throws() {
  private static final String AUTHORITY = "fakeauthority";
import org.junit.Before;
import static org.junit.Assert.assertThrows;
    // Nothing happened on address update
        fakeClock.getStopwatchSupplier(), syncContext, mockInternalSubchannelCallback, channelz,
    transports.poll().listener.transportShutdown(Status.UNAVAILABLE,
        Arrays.asList(new EquivalentAddressGroup(Arrays.asList(addr), eagAttributes));
    assertNoCallbackInvoke();
    // 2. Setup Subchannel with attributes
    assertExactCallbackInvokes("onTerminated");
    assertExactCallbackInvokes("onNotInUse");
  }

            isA(TransportLogger.class));
    // No reconnect during TRANSIENT_FAILURE even when requested.
    assertExactCallbackInvokes("onStateChange:IDLE");

    verifyNoMoreInteractions(mockTransportFactory);
            isA(TransportLogger.class));
    createInternalSubchannel(mock(SocketAddress.class));
    fakeClock.forwardNanos(1);

    verify(mockBackoffPolicyProvider, times(++backoffReset)).get();
    verify(mockTransportFactory, times(2))
    LoadBalancer.CreateSubchannelArgs createSubchannelArgs = argBuilder.build();
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
  }
    // t0 is still in-use
    for (FakeClock.ScheduledTask task : fakeClock.getPendingTasks()) {
    assertThat(index.getCurrentEagAttributes()).isSameInstanceAs(attr2);
  @Test public void updateAddresses_intersecting_ready() {
    // --- Verification ---
    // Invocation counters

import io.grpc.MetricRecorder;
            isA(TransportLogger.class));
    SocketAddress addr = mock(SocketAddress.class);
        .newClientTransport(
            eq(addr2),
        eq(Arrays.asList(AUTHORITY)),
    assertNoCallbackInvoke();
        eq(Arrays.asList(AUTHORITY)),
    assertEquals(CONNECTING, internalSubchannel.getState());
    // First attempt after a successful connection. Old back-off policy should be ignored, but there
    // Update addresses
  }
        }
    );
    // First address fails
    transports.poll().listener.transportShutdown(Status.UNAVAILABLE,
    verify(secondTransport, never()).shutdown(any(Status.class));
    SocketAddress addr2 = mock(SocketAddress.class);
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    // Earlier transport is shutdown eagerly
/**

    fakeClock.runDueTasks(); // Process the successful connection
 * Copyright 2015 The gRPC Authors
        .newClientTransport(

            isA(TransportLogger.class));
    verify(mockBackoffPolicy1, times(++backoff1Consulted)).nextBackoffNanos();
        .newClientTransport(
    assertExactCallbackInvokes("onStateChange:CONNECTING");
          assertSame(internalSubchannel, is);
import static io.grpc.ConnectivityState.IDLE;

    verify(mockTransportFactory, times(++transportsCreated))
    // Let this one fail without success
    // First transport is created immediately
            eq(createClientTransportOptions()),
    assertExactCallbackInvokes("onStateChange:SHUTDOWN");
    verify(mockBackoffPolicy2, times(backoff2Consulted)).nextBackoffNanos();
}
    // Fail this one too
    verify(mockTransportFactory, times(transportsAddr1))
    SocketAddress addr4 = new FakeSocketAddress();
    assertNoCallbackInvoke();
    assertEquals(CONNECTING, internalSubchannel.getState());
    assertNoCallbackInvoke();
    when(mockBackoffPolicyProvider.get()).thenReturn(mockBackoffPolicy);
  @Test
    return argThat(instrument -> instrument.getName().equals(name));
 * You may obtain a copy of the License at
  @Test
        new EquivalentAddressGroup(Arrays.asList(addr3), attr2),
        protected void onTerminated(InternalSubchannel is) {
    // b. Fail the transport before it can signal `transportReady()`.
    verify(mockTransportFactory)
    assertSame(
    verify(mockTransportFactory)
    assertEquals(IDLE, internalSubchannel.getState());
    assertThat(index.getCurrentAddress()).isSameInstanceAs(addr2);
    // Final checks for consultations on back-off policies
    assertNull(internalSubchannel.obtainActiveTransport());
            isA(TransportLogger.class));
    MockClientTransportInfo transportInfo = transports.poll();
    // Save the reconnectTask before shutting down
  public void transportTerminateWithoutExitingInUse() {
    internalSubchannel.obtainActiveTransport();
    FakeClock.ScheduledTask reconnectTask = null;
    for (FakeClock.ScheduledTask task : fakeClock.getPendingTasks()) {
            isA(TransportLogger.class));
    SocketAddress addr1 = mock(SocketAddress.class);
    // Second attempt will start immediately. Still no back-off policy.
            eq(addr),
    assertNoCallbackInvoke();

        .newClientTransport(
    Index index = new Index(Arrays.asList(
  }
            eq(addr),

    fakeClock.forwardNanos(10); // Drain retry, but don't care about result
            eq(createClientTransportOptions()),
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    fakeClock.forwardNanos(10); // Drain retry, but don't care about result
  @Test public void index_looping() {
    createInternalSubchannel(addr1, addr2);
  }

import java.util.Arrays;
        .newClientTransport(
    internalSubchannel.obtainActiveTransport();
    Attributes attr = Attributes.newBuilder()
import static org.junit.Assert.assertFalse;
  }
        channelz, CallTracer.getDefaultFactory().create(),

    // Run out the back-off period
    // Second attempt will start immediately. Still no new back-off policy.
      new Thread.UncaughtExceptionHandler() {
    // invoking resetConnectBackoff()
    reconnectTask.command.run();
  public void connectedAddressAttributes_ready() {
    // --- Verification ---
        @Override
          assertSame(internalSubchannel, is);
    // First attempt
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    assertEquals(TRANSIENT_FAILURE, internalSubchannel.getState());
  public void resetConnectBackoff_noopOnIdleTransport() throws Exception {
    index.seekTo(new FakeSocketAddress());
  }
            isA(TransportLogger.class));
        .newClientTransport(

  @Test
    assertEquals(CONNECTING, internalSubchannel.getState());
    assertThat(index.getCurrentAddress()).isSameInstanceAs(addr5);
        new EquivalentAddressGroup(Arrays.asList(addr1, addr2)));
            isA(TransportLogger.class));
            eq(addr),
    assertNull(internalSubchannel.obtainActiveTransport());
        .newClientTransport(

  public void logId() {
            eq(addr1),
        .thenReturn(mockBackoffPolicy1, mockBackoffPolicy2, mockBackoffPolicy3);

    internalSubchannel.obtainActiveTransport();
    assertExactCallbackInvokes("onStateChange:IDLE");
    assertNull(internalSubchannel.obtainActiveTransport());
        reconnectTask = task;
  @Test

        .newClientTransport(
    assertThat(index.seekTo(addr1)).isTrue();
        Arrays.asList(new EquivalentAddressGroup(Arrays.asList(addr2))));
    MockClientTransportInfo t0 = transports.poll();
  private void assertExactCallbackInvokes(String ... expectedInvokes) {

    assertTrue("Nothing should have been scheduled 2", fakeClock.getPendingTasks().isEmpty());

    verify(mockTransportFactory, times(++transportsCreated))
        }
        eq(Arrays.asList("privacy_and_integrity", BACKEND_SERVICE, LOCALITY))
            eq(createClientTransportOptions()),
    transports.poll().listener.transportShutdown(Status.UNAVAILABLE,
    assertEquals(attr, internalSubchannel.getConnectedAddressAttributes());
    SocketAddress addr = mock(SocketAddress.class);
    fakeClock.forwardNanos(

    internalSubchannel.shutdown(SHUTDOWN_REASON);
            eq(addr),
            isA(TransportLogger.class));
    transports.poll().listener.transportShutdown(Status.UNAVAILABLE,
    // Second address connects
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    transportInfo.listener.transportTerminated();
    assertEquals(CONNECTING, internalSubchannel.getState());
    // We want to make sure both groupIndex and addressIndex are reset
    assertExactCallbackInvokes("onStateChange:CONNECTING");
    // Second address connecting
    when(mockBackoffPolicy2.nextBackoffNanos()).thenReturn(10L, 100L);
        eq(Arrays.asList("privacy_and_integrity", BACKEND_SERVICE, LOCALITY))
    // Let this one fail without success
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    index.increment();
    int transportsCreated = 0;
    assertNoCallbackInvoke();
  private void assertNoCallbackInvoke() {
            isA(TransportLogger.class));
        new EquivalentAddressGroup(Arrays.asList(addr2, addr3))));

    assertThat(index.isAtBeginning()).isTrue();
  }
      if (task.command.toString().contains("EndOfCurrentBackoff")) {
    // Address connects
import static io.grpc.ConnectivityState.READY;
    assertThat(index.getCurrentAddress()).isSameInstanceAs(addr1);
    assertExactCallbackInvokes("onStateChange:CONNECTING");
    assertTrue(channelz.containsClientSocket(t0.transport.getLogId()));
    assertEquals(READY, internalSubchannel.getState());
    assertExactCallbackInvokes("onStateChange:IDLE");

            eq(createClientTransportOptions()),
            eq(addr1),
  private static final ConnectivityStateInfo RESOURCE_EXHAUSTED_STATE =
    List<EquivalentAddressGroup> addressGroups =
import org.mockito.Mock;
      ConnectivityStateInfo.forTransientFailure(Status.UNAVAILABLE);
import static org.mockito.Mockito.inOrder;
import static org.mockito.ArgumentMatchers.eq;
    verify(mockTransportFactory, times(transportsCreated))
    internalSubchannel.obtainActiveTransport();
            eq(addr3),
    Attributes.Key<String> key = Attributes.Key.create("some-key");
    verify(mockTransportFactory, times(++transportsAddr1))

        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    verify(mockTransportFactory, times(++transportsCreated))

  }
    assertNotNull(transportInfo);
    SocketAddress addr = mock(SocketAddress.class);


        fakeClock.getTimeProvider().currentTimeNanos(), "Subchannel");
        .newClientTransport(
            eq(createClientTransportOptions()),
        .newClientTransport(

    internalSubchannel.obtainActiveTransport();
    assertEquals(IDLE, internalSubchannel.getState());
            isA(TransportLogger.class));
    SocketAddress addr1 = mock(SocketAddress.class);
    assertExactCallbackInvokes("onStateChange:IDLE");

            eq(createClientTransportOptions()),
  /** Create ClientTransportOptions. Should not be reused if it may be mutated. */
    assertNoCallbackInvoke();
    verifyNoMoreInteractions(mockTransportFactory);
  @Test public void updateAddresses_disjoint_readyTwice() {
    assertNull(internalSubchannel.obtainActiveTransport());
    // Backoff reset and using first back-off value interval

        logId,
    assertEquals(READY, internalSubchannel.getState());
    internalSubchannel.obtainActiveTransport();
    // But new address chosen when connecting
    List<EquivalentAddressGroup> eags = Arrays.asList((EquivalentAddressGroup) null);
        assertNull("There shouldn't be more than one reconnectTask", reconnectTask);
    SocketAddress addr3 = new FakeSocketAddress();
import io.grpc.LoadBalancer;

  private <T extends MetricInstrument> T eqMetricInstrumentName(String name) {
    // Update addresses
    // Should follow orders and create an active transport.
            isA(TransportLogger.class));


        new EquivalentAddressGroup(Arrays.asList(addr4, addr5), attr3)));


    fakeClock.forwardNanos(1);
    verify(mockBackoffPolicy2, times(++backoff2Consulted)).nextBackoffNanos();
    assertExactCallbackInvokes("onStateChange:" + UNAVAILABLE_STATE);
        fakeClock.getStopwatchSupplier(), syncContext, mockInternalSubchannelCallback,
    // First attempt
        eq(1L),
  @Rule
            eq(createClientTransportOptions()),
    transports.poll().listener.transportShutdown(Status.UNAVAILABLE,
  }
    Status status = Status.UNAVAILABLE.withDescription("Requested");
    when(mockBackoffPolicy3.nextBackoffNanos()).thenReturn(10L, 100L);
    List<EquivalentAddressGroup> addressGroups =
    assertThat(index.isAtBeginning()).isFalse();
    assertEquals(CONNECTING, internalSubchannel.getState());
    transports.poll().listener.transportShutdown(Status.UNAVAILABLE,
    verify(mockBackoffPolicyProvider, times(backoffReset)).get();
        Arrays.asList(new EquivalentAddressGroup(Arrays.asList(addr), eagAttributes));
    transports.poll().listener.transportShutdown(Status.UNAVAILABLE,
    assertNull(internalSubchannel.obtainActiveTransport());


  @After public void noMorePendingTasks() {
  }
    fakeClock.forwardNanos(1);
    assertEquals(CONNECTING, internalSubchannel.getState());
    assertEquals(CONNECTING, internalSubchannel.getState());
import java.util.concurrent.BlockingQueue;
            isA(TransportLogger.class));
    assertExactCallbackInvokes("onStateChange:CONNECTING");
    // Failed seekTo doesn't change the index
        createSubchannelArgs,
        .newClientTransport(
            eq(createClientTransportOptions()),
    // 1. Mock the backoff policy (needed for subchannel creation)
    assertEquals(CONNECTING, internalSubchannel.getState());
    createInternalSubchannel(addr);
    assertExactCallbackInvokes("onStateChange:READY");
            eq(addr2),
    SocketAddress addr = mock(SocketAddress.class);
import io.grpc.ConnectivityStateInfo;
        eq(1L),
            eq(createClientTransportOptions()),

    assertNoCallbackInvoke();
  }

        }
    t1.listener.transportInUse(true);
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    createInternalSubchannel(addr);

        isA(TransportLogger.class));
    // This should not lead to the creation of a new transport.

    verify(transports.peek().transport, never()).shutdownNow(any(Status.class));
    // No more transports will be created.
    t0.listener.transportInUse(false);
    assertEquals(TRANSIENT_FAILURE, internalSubchannel.getState());
    // Back-off reset and first back-off interval begins
    assertExactCallbackInvokes("onStateChange:IDLE");

    assertExactCallbackInvokes("onStateChange:CONNECTING", "onStateChange:READY");
    SocketAddress addr = new FakeSocketAddress();
    LoadBalancer.CreateSubchannelArgs createSubchannelArgs =
    verify(mockTransportFactory, times(++transportsAddr1))
    assertTrue("Nothing should have been scheduled", fakeClock.getPendingTasks().isEmpty());

        Collections.emptyList(),
  }
    index.updateGroups(Arrays.asList(
    verify(mockTransportFactory, times(transportsAddr1))
    transportInfo.listener.transportReady();
    transports.poll().listener.transportShutdown(Status.RESOURCE_EXHAUSTED,
    createInternalSubchannel(addr);
    assertEquals(TRANSIENT_FAILURE, internalSubchannel.getState());
    assertEquals(TRANSIENT_FAILURE, internalSubchannel.getState());
    assertEquals(CONNECTING, internalSubchannel.getState());
    assertThat(index.isValid()).isTrue();


    assertNoCallbackInvoke();

        .newClientTransport(

            eq(createClientTransportOptions()),
import static org.mockito.ArgumentMatchers.isA;
  public void subchannelStateChanges_triggersSuccessAndDisconnectMetrics() {
    SocketAddress addr2 = new FakeSocketAddress();
            eq(createClientTransportOptions()),
  }

    Attributes attr = Attributes.newBuilder().set(Attributes.Key.create("some-key"), "1").build();
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
        new ChannelLoggerImpl(subchannelTracer, fakeClock.getTimeProvider()),
    // Addresses exhausted, waiting for back-off.
    assertExactCallbackInvokes("onStateChange:CONNECTING");
    ConnectionClientTransport secondTransport = transports.peek().transport;
    assertEquals(TRANSIENT_FAILURE, internalSubchannel.getState());
    // b. Verify no other metrics were recorded. This confirms it wasn't incorrectly
  @Mock private BackoffPolicy mockBackoffPolicy1;
        .newClientTransport(
        new MetricRecorder() {
    assertEquals(IDLE, internalSubchannel.getState());
        LoadBalancer.CreateSubchannelArgs.newBuilder().setAddresses(addressGroups).build();
  }
    // Save the reconnectTask
    verify(mockBackoffPolicyProvider, times(1)).get();
        .setUserAgent(USER_AGENT);
    inOrder.verify(mockMetricRecorder).addLongUpDownCounter(
    ConnectionClientTransport firstTransport = transports.poll().transport;
import java.util.concurrent.atomic.AtomicInteger;
  }
  @Mock private BackoffPolicy.Provider mockBackoffPolicyProvider;
    assertNoCallbackInvoke();
    assertEquals(IDLE, internalSubchannel.getState());
import static org.junit.Assert.assertNotNull;
    createInternalSubchannel(true,
    InOrder inOrder = inOrder(mockMetricRecorder);
    transports.poll().listener.transportShutdown(Status.UNAVAILABLE,
    verify(mockBackoffPolicyProvider, times(0)).get();
    verify(mockTransportFactory, times(++transportsAddr2))

        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
  public void inUseState() {
    verify(mockTransportFactory, times(transportsCreated))
import io.grpc.InternalChannelz;

    index.increment();
    assertThat(index.seekTo(addr3)).isTrue();
        .newClientTransport(
    SocketAddress addr1 = new FakeSocketAddress();
            eq(addr1),
    // Shutdown the InternalSubchannel before the pending transport is ready
    verify(mockTransportFactory)
    t0.listener.transportShutdown(Status.RESOURCE_EXHAUSTED,

    assertNoCallbackInvoke();
    // Make this one proceed

  private void createInternalSubchannel(SocketAddress ... addrs) {
    assertNull(internalSubchannel.obtainActiveTransport());
    fakeClock.forwardNanos(10);
        .newClientTransport(
    verify(mockBackoffPolicyProvider, times(++backoffReset)).get();
    assertThat(index.getCurrentAddress()).isSameInstanceAs(addr1);
  @Test
    verify(mockTransportFactory, never())
    assertEquals(TRANSIENT_FAILURE, internalSubchannel.getState());
    MockClientTransportInfo t1 = transports.poll();
    transports.poll().listener.transportShutdown(Status.UNAVAILABLE,
    internalSubchannel.updateAddresses(
    // a. Verify that the "connection_attempts_failed" metric was recorded exactly once.
    transportInfo.listener.transportReady();
            eq(addr1),
          runnableInvokes.incrementAndGet();
    assertNull(internalSubchannel.obtainActiveTransport());
    createInternalSubchannel(addr);
  private void createInternalSubchannel(EquivalentAddressGroup ... addrs) {
    assertNull(internalSubchannel.obtainActiveTransport());

            eq(createClientTransportOptions()),
    transports.poll().listener.transportShutdown(Status.UNAVAILABLE,

    assertEquals(READY, internalSubchannel.getState());
  }
    fakeClock.forwardNanos(9);
    // Fifth attempt for the first address, thus controlled by the second back-off interval.
    assertEquals(READY, internalSubchannel.getState());
    SocketAddress addr1 = new FakeSocketAddress();
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
            eq(addr1),
  }
        reconnectTask = task;
            isA(TransportLogger.class));
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    assertExactCallbackInvokes("onStateChange:CONNECTING", "onStateChange:READY");
    assertEquals(CONNECTING, internalSubchannel.getState());
            eq(addr4),
  }
  @Test public void updateAddresses_intersecting_connecting() {
    if (reconnectDisabled) {
  public void channelzMembership() throws Exception {
    transports.peek().listener.transportReady();

  @Test
    assertEquals(0, fakeClock.numPendingTasks());
    assertExactCallbackInvokes("onStateChange:IDLE");
        createSubchannelArgs, AUTHORITY, USER_AGENT, mockBackoffPolicyProvider,

    int backoffReset = 0;
    assertEquals(TRANSIENT_FAILURE, internalSubchannel.getState());

                                        EquivalentAddressGroup ... addrs) {
    assertExactCallbackInvokes("onStateChange:CONNECTING", "onStateChange:READY");
    SocketAddress addr3 = mock(SocketAddress.class);
  }
    internalSubchannel.obtainActiveTransport();
    fakeClock.forwardNanos(99);
    assertEquals(0, fakeClock.numPendingTasks());
    t0.listener.transportTerminated();
  @Before public void setUp() {

    assertNoCallbackInvoke();
    internalSubchannel.obtainActiveTransport();
        eq(addr),
    assertExactCallbackInvokes("onStateChange:READY");
import static org.mockito.AdditionalAnswers.delegatesTo;
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    // Second attempt will start immediately. Still no back-off policy.
  @Test
    transports.peek().listener.transportReady();
    verify(mockTransportFactory)
import static io.grpc.ConnectivityState.CONNECTING;
            eq(createClientTransportOptions()),
    // And new addresses chosen when re-connecting
    createInternalSubchannel(addr);
    verifyNoMoreInteractions(mockMetricRecorder);
        isA(TransportLogger.class));
            isA(TransportLogger.class));
    assertExactCallbackInvokes("onStateChange:IDLE");
    transportInfo.listener.transportShutdown(Status.UNAVAILABLE.withDescription("unknown"),


    createInternalSubchannel(addr);
  private static final ConnectivityStateInfo UNAVAILABLE_STATE =
            eq(createClientTransportOptions()),
            isA(TransportLogger.class));

 */
            isA(TransportLogger.class));
    createInternalSubchannel(addr);
    int backoff3Consulted = 0;
    // 1. Setup: Standard subchannel initialization
    assertNoCallbackInvoke();
    // is not yet a need for a new one. Start from the first address.
    //    logged as a success, disconnection, or open connection.

    t1.listener.transportReady();
    // InternalSubchannel terminated promptly.
    createInternalSubchannel(addr1);
    assertEquals(CONNECTING, internalSubchannel.getState());
    assertEquals(IDLE, internalSubchannel.getState());

            isA(TransportLogger.class));
    inOrder.verify(mockMetricRecorder).addLongUpDownCounter(
        TimeUnit.SECONDS.toNanos(ManagedChannelImpl.SUBCHANNEL_SHUTDOWN_DELAY_SECONDS));
    // And new addresses chosen when re-connecting
    transports.poll().listener.transportShutdown(Status.UNAVAILABLE,
        mockBackoffPolicyProvider, mockTransportFactory, fakeClock.getScheduledExecutorService(),
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
            isA(TransportLogger.class));
            eq(addr3),
    // Verify disconnection metrics
    verify(mockTransportFactory)
package io.grpc.internal;
    assertNull(internalSubchannel.obtainActiveTransport());
    // Third attempt is the first address, thus controlled by the first back-off interval.
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
import static org.junit.Assert.assertNull;
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    verify(mockTransportFactory)
    assertNoCallbackInvoke();
            eq(createClientTransportOptions()),
        fakeClock.getTimeProvider().currentTimeNanos(), "Subchannel");
public class InternalSubchannelTest {
    return new ClientTransportFactory.ClientTransportOptions()
    SocketAddress addr1 = mock(SocketAddress.class);
    // This test doesn't care about scheduled InternalSubchannel callbacks.  Clear it up so that
        .newClientTransport(
        .newClientTransport(
    assertExactCallbackInvokes("onStateChange:CONNECTING");
  public void connectIsLazy() {
    verify(firstTransport).shutdown(any(Status.class));
    int backoff1Consulted = 0;
        public void uncaughtException(Thread t, Throwable e) {
    fakeClock.forwardNanos(9);
    t0.listener.transportShutdown(Status.UNAVAILABLE, SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    fakeClock.forwardNanos(1);
    assertExactCallbackInvokes("onStateChange:IDLE");
        Arrays.asList(new EquivalentAddressGroup(Arrays.asList(addr2, addr3))));
  }

            eq(createClientTransportOptions()),
    ChannelTracer subchannelTracer = new ChannelTracer(logId, 10,


            eq(createClientTransportOptions()),

  private final SynchronizationContext syncContext = new SynchronizationContext(
        @Override

    MockClientTransportInfo actualTransport = Iterables.getOnlyElement(transports);

    // Let this one succeed, will enter READY state.
    verify(transports.peek().transport).shutdown(any(Status.class));
            eq(addr),
    createInternalSubchannel(new EquivalentAddressGroup(Arrays.asList(addr), attr));

    assertExactCallbackInvokes("onStateChange:" + UNAVAILABLE_STATE);
import io.grpc.Attributes;
            isA(TransportLogger.class));
    transports.poll().listener.transportShutdown(Status.RESOURCE_EXHAUSTED,
    // Further call to obtainActiveTransport() is no-op.
    assertEquals(TRANSIENT_FAILURE, internalSubchannel.getState());
    assertNoCallbackInvoke();
import static org.mockito.Mockito.when;
        .newClientTransport(
        fakeClock.getTimeProvider().currentTimeNanos(), "Subchannel");
    t0.listener.transportInUse(true);
    internalSubchannel.updateAddresses(
    SocketAddress addr1 = mock(SocketAddress.class);
    t0.listener.transportReady();
    assertExactCallbackInvokes("onStateChange:READY");

import static com.google.common.truth.Truth.assertThat;
    t0.listener.transportShutdown(Status.UNAVAILABLE, SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    assertThat(index.getCurrentAddress()).isSameInstanceAs(addr2);
    // Still in CONNECTING
  public void transportStartReturnsRunnable() {
  }
        eq(Arrays.asList(AUTHORITY)),
    verifyNoMoreInteractions(mockTransportFactory);

            eq(createClientTransportOptions()),
            isA(TransportLogger.class));
        ((CallTracingTransport) internalSubchannel.obtainActiveTransport()).delegate());

    transports.poll().listener.transportShutdown(Status.UNAVAILABLE,
    verify(transportInfo.transport).shutdown(same(SHUTDOWN_REASON));
    createInternalSubchannel(addr);
    createInternalSubchannel(addr);
    InternalLogId logId = InternalLogId.allocate("Subchannel", /*details=*/ AUTHORITY);
    assertEquals(CONNECTING, internalSubchannel.getState());
    assertThat(index.getCurrentEagAttributes()).isSameInstanceAs(attr1);
    // Update addresses
    assertNull(internalSubchannel.obtainActiveTransport());
    verify(mockBackoffPolicy1, times(backoff1Consulted)).nextBackoffNanos();

    verify(mockBackoffPolicyProvider, times(backoffReset)).get();
    assertEquals(CONNECTING, internalSubchannel.getState());
            addr,
  @Test
    verifyNoMoreInteractions(mockTransportFactory);
    verifyNoMoreInteractions(mockTransportFactory);
    verify(mockTransportFactory, times(++transportsCreated))
    assertEquals(IDLE, internalSubchannel.getState());
    verify(mockBackoffPolicy1, times(++backoff1Consulted)).nextBackoffNanos();
    assertEquals(CONNECTING, internalSubchannel.getState());
            eq(createClientTransportOptions()),
  private static final String USER_AGENT = "mosaic";
            eq(addr1),
    createInternalSubchannel(addr);
        .build();
    assertThat(index.isAtBeginning()).isFalse();
            eq(createClientTransportOptions()),
    InternalLogId logId = InternalLogId.allocate("Subchannel", /*details=*/ AUTHORITY);
    createInternalSubchannel(false,
            eq(addr),
    assertThrows(IllegalArgumentException.class,
    assertNull(internalSubchannel.obtainActiveTransport());
            eq(addr),
    MockClientTransportInfo t2 = transports.poll();

    verify(t2.transport).shutdownNow(same(status));
            isA(TransportLogger.class));
        .newClientTransport(
    verify(mockTransportFactory)
        assertNull("There shouldn't be more than one reconnectTask", reconnectTask);
    assertExactCallbackInvokes("onTerminated");

    internalSubchannel.updateAddresses(
    assertEquals(CONNECTING, internalSubchannel.getState());

    InternalLogId logId = InternalLogId.allocate("Subchannel", /*details=*/ AUTHORITY);
    transports.poll().listener.transportShutdown(Status.UNAVAILABLE,
        .newClientTransport(
import static org.mockito.ArgumentMatchers.argThat;
    assertEquals(CONNECTING, internalSubchannel.getState());
    // Simulate a race between reconnectTask cancellation and execution -- the task runs anyway.
import static org.junit.Assert.assertSame;
    );
  }
    assertExactCallbackInvokes("onInUse");
    assertEquals(CONNECTING, internalSubchannel.getState());
    assertExactCallbackInvokes("onNotInUse");
    assertEquals(CONNECTING, internalSubchannel.getState());
import static org.mockito.ArgumentMatchers.same;
    assertEquals(0, fakeClock.numPendingTasks());
import static org.mockito.Mockito.verify;
            eq(addr2),
        = Iterables.getOnlyElement(internalSubchannel.getStats().get().sockets);
import io.grpc.internal.InternalSubchannel.Index;
    SocketAddress addr = new SocketAddress() {};
    transportInfo.listener.transportTerminated();
        LoadBalancer.CreateSubchannelArgs.newBuilder().setAddresses(addressGroups);
    MockClientTransportInfo t1 = transports.poll();
    assertNull(internalSubchannel.obtainActiveTransport());

    SocketAddress addr3 = new FakeSocketAddress();
            eq(createClientTransportOptions()),
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
  @Test public void singleAddressReconnect() {
  // For syncContext
        fakeClock.getStopwatchSupplier(), syncContext, mockInternalSubchannelCallback, channelz,



            eq(addr1),

    assertThat(transports).isEmpty();
    assertEquals(SHUTDOWN, internalSubchannel.getState());
    SocketAddress addr = mock(SocketAddress.class);
import io.grpc.EquivalentAddressGroup;
            eq(addr2),
    assertEquals(SHUTDOWN, internalSubchannel.getState());


    transportInfo.listener.transportShutdown(
    assertEquals(2, runnableInvokes.get());
    // a. Initiate the connection attempt. The subchannel is now CONNECTING.

            eq(createClientTransportOptions()),
            eq(addr),
        new ChannelLoggerImpl(subchannelTracer, fakeClock.getTimeProvider()),
    SocketAddress addr = mock(SocketAddress.class);

    createInternalSubchannel(new EquivalentAddressGroup[] {null});
        .newClientTransport(
import static org.mockito.Mockito.never;
    assertNull(internalSubchannel.obtainActiveTransport());
import io.grpc.InternalLogId;

        .newClientTransport(
    assertEquals(CONNECTING, internalSubchannel.getState());
    assertExactCallbackInvokes("onStateChange:IDLE");
    // Entering TRANSIENT_FAILURE, waiting for back-off
    assertNoCallbackInvoke();
    SocketAddress addr4 = mock(SocketAddress.class);

    // Fail this one too
    Index index = new Index(Arrays.asList(
        .newClientTransport(
    assertExactCallbackInvokes("onStateChange:CONNECTING");
            eq(createClientTransportOptions()),
    SocketAddress addr = mock(SocketAddress.class);
    assertEquals(actualTransport.transport.getLogId(), registeredTransport.getLogId());
    verify(secondTransport).shutdown(any(Status.class));
    // All addresses have failed again. Delayed transport will be in back-off interval.
    inOrder.verify(mockMetricRecorder).addLongCounter(

        assertFalse(task.isDone());
        new EquivalentAddressGroup(Arrays.asList(addr3))));
    SocketAddress addr = mock(SocketAddress.class);
    verify(mockTransportFactory, times(2))
            isA(TransportLogger.class));
    SocketAddress addr1 = new FakeSocketAddress();


    createInternalSubchannel(new EquivalentAddressGroup[0]);
    SocketAddress addr3 = mock(SocketAddress.class);
  public final MockitoRule mocks = MockitoJUnit.rule();
        eq(Arrays.asList(BACKEND_SERVICE, LOCALITY, "subchannel shutdown"))

    verify(mockTransportFactory).newClientTransport(


    SocketAddress addr = new FakeSocketAddress();
    transports.peek().listener.transportReady();
    assertEquals(0, runnableInvokes.get());
  }
  public void resetConnectBackoff() throws Exception {
            isA(TransportLogger.class));
        .newClientTransport(
    assertEquals(IDLE, internalSubchannel.getState());
    MockClientTransportInfo t0 = transports.poll();

    );
    // ... until it's requested.
        protected void onNotInUse(InternalSubchannel is) {
            eq(addr1),
    assertEquals(IDLE, internalSubchannel.getState());
  }
            eq(addr3),
    MockClientTransportInfo transportInfo = transports.poll();
    // Transport creation doesn't happen until time is due
            eq(createClientTransportOptions()),
    inOrder.verify(mockMetricRecorder).addLongCounter(
    assertThat(index.isValid()).isTrue();
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);

            isA(TransportLogger.class));
  @Test
    int transportsCreated = 0;


        public void run() {
/*
    verify(transports.peek().transport, never()).shutdown(any(Status.class));
    assertNull(internalSubchannel.obtainActiveTransport());
        eqMetricInstrumentName("grpc.subchannel.open_connections"),

    verify(mockTransportFactory, times(2))
    assertThat(index.isAtBeginning()).isFalse();
 * distributed under the License is distributed on an "AS IS" BASIS,
        eq(Arrays.asList(AUTHORITY)),

    t0.listener.transportShutdown(Status.UNAVAILABLE, SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    assertEquals(CONNECTING, internalSubchannel.getState());
    assertThat(index.isValid()).isTrue();
    createInternalSubchannel(addr);
  }
            eq(createClientTransportOptions()),
    fakeClock.forwardNanos(1);
    assertExactCallbackInvokes("onStateChange:CONNECTING");
    verify(mockBackoffPolicy1, never()).nextBackoffNanos();
    assertNoCallbackInvoke();
    // Back-off is reset, and the next attempt will happen immediately
    fakeClock.forwardNanos(10); // Drain retry, but don't care about result
  @Test
    SocketAddress addr = mock(SocketAddress.class);
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    fakeClock.forwardNanos(9);
    assertExactCallbackInvokes("onStateChange:CONNECTING", "onStateChange:READY");
    index.increment();
            isA(TransportLogger.class));
    internalSubchannel.resetConnectBackoff();
    assertNull(internalSubchannel.obtainActiveTransport());
    assertThat(index.isAtBeginning()).isTrue();
    // All addresses have failed. Delayed transport will be in back-off interval.
    assertThat(index.getCurrentAddress()).isSameInstanceAs(addr1);
    verify(mockBackoffPolicyProvider, times(2)).get();
    internalSubchannel.updateAddresses(
    verify(firstTransport, never()).shutdown(any(Status.class));
    while (fakeExecutor.runDueTasks() > 0) {}
    fakeClock.forwardNanos(10); // Drain retry, but don't care about result
    assertExactCallbackInvokes("onStateChange:" + UNAVAILABLE_STATE);
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
 *
        eqMetricInstrumentName("grpc.subchannel.disconnections"),
    assertEquals(SHUTDOWN, internalSubchannel.getState());
    assertEquals(0, callbackInvokes.size());
  @Test public void index_updateGroups_resets() {
  public void shutdownBeforeTransportCreated() throws Exception {
    // Simulate a race between cancel and the task scheduler. Should be a no-op.
            isA(TransportLogger.class));
    assertEquals(IDLE, internalSubchannel.getState());
    transports.poll().listener.transportShutdown(Status.UNAVAILABLE,

    // Update addresses
    transports.poll().listener.transportShutdown(Status.UNAVAILABLE,

    SocketAddress addr = new SocketAddress() {};
  public void shutdownBeforeTransportReady() throws Exception {

  }
    reconnectTask.command.run();
    assertNoCallbackInvoke();
    verify(mockTransportFactory, times(1))
        eqMetricInstrumentName("grpc.subchannel.open_connections"),
    assertEquals(CONNECTING, internalSubchannel.getState());
    t0.listener.transportInUse(true);



        CallTracer.getDefaultFactory().create(), subchannelTracer, logId,
    index.increment();
    verify(mockBackoffPolicyProvider, times(backoffReset)).get();
    verify(mockTransportFactory, times(++transportsCreated))
    SocketAddress addr1 = mock(SocketAddress.class);
    int backoffReset = 0;
    FakeClock.ScheduledTask reconnectTask = null;
    internalSubchannel.obtainActiveTransport();
        .newClientTransport(
import com.google.common.collect.Iterables;
    assertThat(index.getCurrentAddress()).isSameInstanceAs(addr5);
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    assertExactCallbackInvokes("onStateChange:" + UNAVAILABLE_STATE);
    verify(mockBackoffPolicy3, times(backoff3Consulted)).nextBackoffNanos();
    // We want to make sure both groupIndex and addressIndex are reset
        new EquivalentAddressGroup(Arrays.asList(addr1, addr2)),
 *     http://www.apache.org/licenses/LICENSE-2.0
    assertNull(internalSubchannel.obtainActiveTransport());
import static org.junit.Assert.assertEquals;
  @Test
    assertExactCallbackInvokes("onStateChange:" + UNAVAILABLE_STATE);
    assertEquals(READY, internalSubchannel.getState());
    assertEquals(CONNECTING, internalSubchannel.getState());
    // Fail the reconnect attempt to verify that a fresh reconnect policy is generated after
    t1.listener.transportReady();
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
            isA(TransportLogger.class));
      }
      if (task.command.toString().contains("EndOfCurrentBackoff")) {
    transportInfo.listener.transportTerminated();
            eq(addr1),
    assertEquals(CONNECTING, internalSubchannel.getState());
    index.reset();
    assertFalse(channelz.containsClientSocket(t0.transport.getLogId()));
    MockClientTransportInfo transportInfo = transports.poll();

    internalSubchannel.resetConnectBackoff();
  }
    index.increment();
    // And new addresses chosen immediately
    transports.poll().listener.transportShutdown(Status.UNAVAILABLE,
    internalSubchannel.shutdown(SHUTDOWN_REASON);
    index.increment();
        .newClientTransport(

    SocketAddress addr = mock(SocketAddress.class);
    internalSubchannel.obtainActiveTransport();
import io.grpc.internal.InternalSubchannel.CallTracingTransport;
    SocketAddress addr2 = mock(SocketAddress.class);
            eq(addr),
    // Second address connecting
    transports.poll().listener.transportShutdown(Status.UNAVAILABLE,
    ChannelTracer subchannelTracer = new ChannelTracer(logId, 10,
    assertNoCallbackInvoke();
    SocketAddress addr = mock(SocketAddress.class);
            eq(createClientTransportOptions()),
    transports.peek().listener.transportReady();
 */
    assertThat(index.getCurrentAddress()).isSameInstanceAs(addr3);
    assertEquals(TRANSIENT_FAILURE, internalSubchannel.getState());
    verify(mockBackoffPolicy1, times(++backoff1Consulted)).nextBackoffNanos();
    verify(mockBackoffPolicyProvider, times(backoffReset)).get();
        .newClientTransport(
            eq(createClientTransportOptions()),
    assertThat(index.getCurrentAddress()).isSameInstanceAs(addr1);
    transports.poll().listener.transportShutdown(Status.UNAVAILABLE,


    MockClientTransportInfo t1 = transports.poll();
    verifyNoMoreInteractions(mockTransportFactory);
    createInternalSubchannel(addr1);
    transports.poll().listener.transportShutdown(Status.UNAVAILABLE,
    // Third attempt is the first address, thus controlled by the first back-off interval.
    assertExactCallbackInvokes("onStateChange:IDLE");
    assertEquals(0, fakeClock.numPendingTasks());
    SocketAddress addr1 = mock(SocketAddress.class);

    SocketAddress addr2 = mock(SocketAddress.class);
  @Test
  }
        eq(Arrays.asList(BACKEND_SERVICE, LOCALITY))
    // Final checks on invocations on back-off policies
    SocketAddress addr3 = new FakeSocketAddress();
    assertTrue(reconnectTask.isCancelled());
            eq(addr2),
    Attributes attr1 = Attributes.newBuilder().set(key, "1").build();

    assertNull(internalSubchannel.obtainActiveTransport());
    assertExactCallbackInvokes("onStateChange:READY");
    // Still in CONNECTING
    index.increment();
    Attributes eagAttributes = Attributes.newBuilder()
    assertExactCallbackInvokes("onStateChange:" + UNAVAILABLE_STATE);
    int backoff2Consulted = 0;
    // An imperfect transport that terminates without going out of in-use. InternalSubchannel will
    assertEquals(CONNECTING, internalSubchannel.getState());
import io.grpc.NameResolver;

    assertNull(internalSubchannel.obtainActiveTransport());
    assertNotNull("There should be at least one reconnectTask", reconnectTask);
import java.util.concurrent.TimeUnit;
    assertThat(index.isValid()).isTrue();
    List<EquivalentAddressGroup> newAddressGroups = Collections.emptyList();
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
            eq(createClientTransportOptions()),
    assertEquals(IDLE, internalSubchannel.getState());
    // Second attempt
        .set(GrpcAttributes.ATTR_SECURITY_LEVEL, SECURITY_LEVEL)
  @Test public void updateAddresses_disjoint_connecting() {
    assertEquals(SHUTDOWN, internalSubchannel.getState());
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    assertExactCallbackInvokes("onStateChange:" + UNAVAILABLE_STATE);
    // First attempt
        .newClientTransport(

        .newClientTransport(
            eq(addr2),
    SocketAddress addr2 = mock(SocketAddress.class);
 * Unless required by applicable law or agreed to in writing, software
    assertExactCallbackInvokes("onStateChange:CONNECTING");
    transports.peek().listener.transportReady();
    verify(mockTransportFactory)
    // Verify successful connection metrics
    transports.poll().listener.transportShutdown(Status.UNAVAILABLE,
    when(mockBackoffPolicyProvider.get()).thenReturn(mockBackoffPolicy);


            eq(addr2),
            eq(addr1),

    createInternalSubchannel(new EquivalentAddressGroup(Arrays.asList(addrs)));
  }
        .newClientTransport(

        mockTransportFactory, fakeClock.getScheduledExecutorService(),
    verify(transports.peek().transport, never()).shutdown(any(Status.class));
import io.grpc.internal.TestUtils.MockClientTransportInfo;

  }
    verify(mockTransportFactory)
    LoadBalancer.CreateSubchannelArgs.Builder argBuilder =
import static org.mockito.ArgumentMatchers.any;
    assertEquals(CONNECTING, internalSubchannel.getState());

  @Test public void updateAddresses_disjoint_idle() {
    // Shouldn't have anything scheduled, so shouldn't do anything
  }
    assertNull(internalSubchannel.obtainActiveTransport());
    assertExactCallbackInvokes("onStateChange:CONNECTING");

    verifyNoMoreInteractions(mockTransportFactory);

    MockClientTransportInfo transportInfo = transports.poll();
    assertExactCallbackInvokes("onStateChange:CONNECTING");
        protected void onStateChange(InternalSubchannel is, ConnectivityStateInfo newState) {
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    t0.listener.transportReady();
    // the callback.
    SocketAddress addr2 = mock(SocketAddress.class);
    assertExactCallbackInvokes("onStateChange:READY");
            eq(addr2),
        eq(1L),
    assertEquals(TRANSIENT_FAILURE, internalSubchannel.getState());
        Arrays.asList(new EquivalentAddressGroup(Arrays.asList(addr2, addr3))));
    verify(mockBackoffPolicyProvider, times(backoffReset)).get();
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    // --- Action: Successful connection ---

    verify(mockTransportFactory)
    Attributes attr = Attributes.newBuilder().set(Attributes.Key.create("some-key"), "1").build();
    // And no other addresses attempted


    SocketAddress addr2 = new FakeSocketAddress();

    final AtomicInteger runnableInvokes = new AtomicInteger(0);
  }
    createInternalSubchannel(new EquivalentAddressGroup(addr));
import static io.grpc.ConnectivityState.SHUTDOWN;
            eq(addr2),

    assertExactCallbackInvokes("onStateChange:CONNECTING");
        Arrays.asList(new EquivalentAddressGroup(Arrays.asList(addr3, addr4))));
    assertExactCallbackInvokes("onStateChange:CONNECTING");
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    assertNull(internalSubchannel.obtainActiveTransport());

    );
    transports = TestUtils.captureTransports(mockTransportFactory);
    assertExactCallbackInvokes("onStateChange:CONNECTING");
    createInternalSubchannel(addr1, addr2);
  public void updateAddresses_eagListWithNull_throws() {
    assertNull(internalSubchannel.obtainActiveTransport());
    fakeClock.forwardNanos(10); // Drain retry, but don't care about result
    verify(mockTransportFactory).newClientTransport(
    transports.poll().listener.transportShutdown(Status.UNAVAILABLE,
        new EquivalentAddressGroup(Arrays.asList(addr1)),
    // All addresses have failed, but we aren't controlling retries.
  private final FakeClock fakeClock = new FakeClock();
            isA(TransportLogger.class));
    verify(mockTransportFactory, never())
    createInternalSubchannel(addr1, addr2);
    fakeClock.forwardNanos(10);
        .newClientTransport(
    assertEquals(IDLE, internalSubchannel.getState());
  public void constructor_eagListWithNull_throws() {
    assertNoCallbackInvoke();

    assertNoCallbackInvoke();
    verify(mockTransportFactory, times(++transportsAddr2))
    SocketAddress addr3 = mock(SocketAddress.class);
    verify(mockTransportFactory)
            eq(createClientTransportOptions()),
    assertExactCallbackInvokes("onStateChange:CONNECTING");


    assertNull(internalSubchannel.obtainActiveTransport());
    assertNoCallbackInvoke();

            eq(createClientTransportOptions()),
    verify(mockTransportFactory, times(++transportsCreated))
import io.grpc.internal.InternalSubchannel.TransportLogger;
    verify(mockMetricRecorder).addLongCounter(
    assertExactCallbackInvokes("onStateChange:SHUTDOWN", "onTerminated");
import java.util.List;
  private static class FakeSocketAddress extends SocketAddress {}
import java.util.Collections;
  @Test
    MockClientTransportInfo t0 = transports.poll();
    SocketAddress addr3 = mock(SocketAddress.class);
    t0.listener.transportInUse(false);
    verify(mockTransportFactory)
        new EquivalentAddressGroup(Arrays.asList(addr2, addr3))));
    verify(transportInfo.transport).shutdown(same(SHUTDOWN_REASON));
    }
import io.grpc.InternalWithLogId;

import static org.mockito.Mockito.verifyNoMoreInteractions;
    assertExactCallbackInvokes("onStateChange:CONNECTING");
import org.junit.Test;
    assertNotNull("A connection attempt should have been made", transportInfo);
    internalSubchannel.obtainActiveTransport();
import org.mockito.InOrder;
    assertEquals(0, fakeClock.numPendingTasks());
  @Mock private BackoffPolicy mockBackoffPolicy2;
            eq(addr),
    verify(mockTransportFactory, times(++transportsAddr1))
    assertThat(index.getCurrentAddress()).isSameInstanceAs(addr4);
        .set(EquivalentAddressGroup.ATTR_LOCALITY_NAME, LOCALITY)
    Attributes attr2 = Attributes.newBuilder().set(key, "2").build();
    LoadBalancer.CreateSubchannelArgs createSubchannelArgs =
          callbackInvokes.add("onNotInUse");
    assertExactCallbackInvokes("onStateChange:CONNECTING");
    createInternalSubchannel(new EquivalentAddressGroup(Arrays.asList(addr), attr));
        @Override
  @Test public void twoAddressesReconnect() {
    assertEquals(READY, internalSubchannel.getState());
import org.junit.Rule;
    // noMorePendingTasks() won't fail.
            internalSubchannel.getChannelLogger());
        eq(createClientTransportOptions().setAuthority(overriddenAuthority).setEagAttributes(attr)),
        .newClientTransport(
    assertNotNull(internalSubchannel.getLogId());
    transports.peek().listener.transportReady();
    assertNoCallbackInvoke();
 * See the License for the specific language governing permissions and
    assertNoCallbackInvoke();
        @Override
            eq(addr),
    t0.listener.transportTerminated();
    );
  }
    // Then close it.
          callbackInvokes.add("onStateChange:" + newState);
            eq(createClientTransportOptions()),
        @Override
    when(mockBackoffPolicy1.nextBackoffNanos()).thenReturn(10L, 100L);
        }
        new EquivalentAddressGroup(Arrays.asList(addr1, addr2)));
        mockTransportFactory, fakeClock.getScheduledExecutorService(),

    transports.poll().listener.transportShutdown(Status.UNAVAILABLE,

    assertNoCallbackInvoke();
      }
  @Test(expected = NullPointerException.class)
    verify(mockTransportFactory).newClientTransport(
    internalSubchannel.obtainActiveTransport();
        @Override
  private static final Status SHUTDOWN_REASON = Status.UNAVAILABLE.withDescription("for test");
    // Let it through

  public void shutdownNow() throws Exception {
  // For scheduled executor
    assertExactCallbackInvokes("onStateChange:CONNECTING");
            isA(TransportLogger.class));
            isA(TransportLogger.class));
            isA(TransportLogger.class));
    assertEquals(IDLE, internalSubchannel.getState());
    SocketAddress addr = mock(SocketAddress.class);
    String overriddenAuthority = "authority-override";
import static io.grpc.ConnectivityState.TRANSIENT_FAILURE;


    assertEquals(Arrays.asList(expectedInvokes), callbackInvokes);
        subchannelTracer,
    assertExactCallbackInvokes("onStateChange:SHUTDOWN");
            isA(TransportLogger.class));
    // Backoff reset and first back-off interval begins
          assertSame(internalSubchannel, is);
    assertNoCallbackInvoke();
    // Second back-off interval
    transports.poll().listener.transportShutdown(Status.UNAVAILABLE,
        .newClientTransport(

    // --- Action: Simulate the "connecting to failed" transition ---
import org.mockito.junit.MockitoRule;
    verify(transportInfo.transport, never()).shutdownNow(any(Status.class));
  @Test public void eagAttribute_propagatesToTransport() {
  }
  private final LinkedList<String> callbackInvokes = new LinkedList<>();
        .newClientTransport(
    assertNoCallbackInvoke();
            eq(createClientTransportOptions()),
        .newClientTransport(
    }
    createInternalSubchannel(addr1, addr2);
    SocketAddress addr4 = mock(SocketAddress.class);
        .set(EquivalentAddressGroup.ATTR_LOCALITY_NAME, LOCALITY)
    assertThat(index.isValid()).isTrue();
  }
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);

    assertEquals(SHUTDOWN, internalSubchannel.getState());
    verify(t1.transport).shutdownNow(same(status));
    // Fail this one
        eq(addr),
    // Fail the transport
        transports.peek().transport,

    index.increment();
  public void channelzStatContainsTransport() throws Exception {
    assertExactCallbackInvokes("onStateChange:READY");
        .newClientTransport(
        () -> internalSubchannel.updateAddresses(newAddressGroups));
        .newClientTransport(
            isA(TransportLogger.class));
            eq(addr2),
            eq(addr2),

      argBuilder.addOption(LoadBalancer.DISABLE_SUBCHANNEL_RECONNECT_KEY, reconnectDisabled);
    transports.poll().listener.transportShutdown(Status.UNAVAILABLE,
    when(mockBackoffPolicyProvider.get())
            eq(addr4),
    transports.poll().listener.transportShutdown(Status.UNAVAILABLE,
          assertSame(internalSubchannel, is);
import java.util.LinkedList;
    // Backoff reset and first back-off interval begins
    verify(transports.poll().transport).shutdown(any(Status.class));
        new ChannelLoggerImpl(subchannelTracer, fakeClock.getTimeProvider()),
    assertExactCallbackInvokes("onStateChange:READY");
    assertExactCallbackInvokes("onStateChange:" + RESOURCE_EXHAUSTED_STATE);
            eq(addr),

    assertEquals(CONNECTING, internalSubchannel.getState());
            eq(createClientTransportOptions()),
    index.increment();
import org.mockito.junit.MockitoJUnit;
    verify(mockTransportFactory, times(transportsAddr1))
    assertEquals(IDLE, internalSubchannel.getState());
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    assertEquals(CONNECTING, internalSubchannel.getState());
    // clear the in-use bit for it.
            isA(TransportLogger.class));
    // And new addresses chosen when re-connecting
    MockClientTransportInfo t0 = transports.poll();

  @Test public void twoAddressesReconnectDisabled() {
    transports.poll().listener.transportShutdown(Status.UNAVAILABLE,
        .newClientTransport(
    // Address connects
    verify(transports.peek().transport, never()).shutdownNow(any(Status.class));
            eq(addr1),
    SocketAddress addr2 = mock(SocketAddress.class);
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    ChannelTracer subchannelTracer = new ChannelTracer(logId, 10,
    SocketAddress addr3 = mock(SocketAddress.class);
    createInternalSubchannel(new EquivalentAddressGroup(Arrays.asList(addr), attr));

        .setAuthority(AUTHORITY)
    verify(mockTransportFactory)
  @Mock private ClientTransportFactory mockTransportFactory;
    internalSubchannel = new InternalSubchannel(
    assertNull(internalSubchannel.obtainActiveTransport());
    createInternalSubchannel(false, addrs);
    assertEquals(0, transports.size());
    // First attempt
            isA(TransportLogger.class));
    // Then go-away
            eq(addr1),
    internalSubchannel.shutdown(SHUTDOWN_REASON);
    assertEquals(0, fakeExecutor.numPendingTasks());
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);

    SocketAddress addr2 = new FakeSocketAddress();
    assertEquals(IDLE, internalSubchannel.getState());
            eq(createClientTransportOptions()),
    Index index = new Index(Arrays.asList(
  }
    verify(transports.peek().transport, never()).shutdown(any(Status.class));
    assertExactCallbackInvokes("onStateChange:CONNECTING");
    assertEquals(TRANSIENT_FAILURE, internalSubchannel.getState());
    transports.peek().listener.transportReady();
    verify(mockTransportFactory, times(++transportsAddr2))
            eq(createClientTransportOptions()),
    internalSubchannel.obtainActiveTransport();
    assertNoCallbackInvoke();
    assertTrue(reconnectTask.isCancelled());
    verify(mockTransportFactory)
    assertNull(internalSubchannel.getConnectedAddressAttributes());

    createInternalSubchannel(addr);
          callbackInvokes.add("onInUse");
    // Invocation counters
  private InternalSubchannel internalSubchannel;

 * you may not use this file except in compliance with the License.
    verify(mockTransportFactory)
        protected void onInUse(InternalSubchannel is) {
  public void subchannelStateChanges_triggersAttemptFailedMetric() {

        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    assertNull(internalSubchannel.obtainActiveTransport());
    // Fail this one too
    assertExactCallbackInvokes("onStateChange:IDLE");
    SocketAddress addr2 = mock(SocketAddress.class);
    assertThat(index.getCurrentAddress()).isSameInstanceAs(addr2);
    // Update addresses
    // No scheduled tasks that would ever try to reconnect ...
  private final FakeClock fakeExecutor = new FakeClock();
    assertExactCallbackInvokes("onInUse");
    assertExactCallbackInvokes("onStateChange:CONNECTING");
  }

    SocketAddress addr5 = new FakeSocketAddress();
    internalSubchannel.obtainActiveTransport();
      delegatesTo(new MetricRecorderImpl()));
    assertExactCallbackInvokes("onStateChange:" + RESOURCE_EXHAUSTED_STATE);

    );
    assertNoCallbackInvoke();
  }
    t1.listener.transportShutdown(Status.UNAVAILABLE, SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
            isA(TransportLogger.class));

        assertFalse(task.isDone());
    internalSubchannel.obtainActiveTransport();
    // Close the READY transport, will enter IDLE state.
    assertNoCallbackInvoke();
  @Mock private BackoffPolicy mockBackoffPolicy3;
    verify(mockBackoffPolicyProvider, times(backoffReset)).get();
        .set(NameResolver.ATTR_BACKEND_SERVICE, BACKEND_SERVICE)

    assertExactCallbackInvokes("onStateChange:CONNECTING");
    index.reset();
    // Update addresses

    createInternalSubchannel(addr1);
    int transportsAddr1 = 0;

  @Test public void index_seekTo() {
        .newClientTransport(
    SocketAddress addr1 = mock(SocketAddress.class);
            eq(createClientTransportOptions()),

        eqMetricInstrumentName("grpc.subchannel.connection_attempts_failed"),
    assertEquals(CONNECTING, internalSubchannel.getState());
    assertNull(internalSubchannel.obtainActiveTransport());
  public void obtainTransportAfterShutdown() throws Exception {

    internalSubchannel.shutdown(SHUTDOWN_REASON);
        eq(1L),
    );

        Collections.emptyList(), AUTHORITY, mockMetricRecorder

    // Fail this one
        new EquivalentAddressGroup(Arrays.asList(addr1)),
    assertThat(index.getCurrentAddress()).isSameInstanceAs(addr1);
    assertThat(index.getCurrentEagAttributes()).isSameInstanceAs(attr3);
        isA(TransportLogger.class));
    assertEquals(1, runnableInvokes.get());
    SocketAddress addr1 = mock(SocketAddress.class);
    internalSubchannel.updateAddresses(
    assertExactCallbackInvokes("onStateChange:CONNECTING");
    verify(mockBackoffPolicy2, times(backoff2Consulted)).nextBackoffNanos();
            isA(TransportLogger.class));
import io.grpc.SecurityLevel;
    assertThat(index.getCurrentAddress()).isSameInstanceAs(addr3);
    assertNoCallbackInvoke();
    // Second back-off interval begins
    assertThat(index.isAtBeginning()).isFalse();
    assertExactCallbackInvokes("onStateChange:" + UNAVAILABLE_STATE);
    internalSubchannel.obtainActiveTransport();
  @Mock private BackoffPolicy mockBackoffPolicy;
    assertEquals(IDLE, internalSubchannel.getState());
        eq(createClientTransportOptions().setEagAttributes(attr)),
            .set(EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE, overriddenAuthority).build();
    assertThrows(NullPointerException.class, () -> internalSubchannel.updateAddresses(eags));
    verify(mockBackoffPolicyProvider, times(++backoffReset)).get();
    verify(mockTransportFactory)
    assertNoCallbackInvoke();
    internalSubchannel.updateAddresses(Arrays.asList(new EquivalentAddressGroup(addr2)));
 * limitations under the License.
    SocketAddress addr2 = mock(SocketAddress.class);
    assertNull(internalSubchannel.obtainActiveTransport());
  @Test
    verify(mockTransportFactory, times(0))
  @Test public void eagAuthorityOverride_propagatesToTransport() {
  }
  }

        AUTHORITY, USER_AGENT,
        .build();
  @Test(expected = IllegalArgumentException.class)
      });
    // Fail this one too
    assertNull(internalSubchannel.obtainActiveTransport());
import io.grpc.SynchronizationContext;
        .set(GrpcAttributes.ATTR_SECURITY_LEVEL, SECURITY_LEVEL)
    createInternalSubchannel(addr);
    assertExactCallbackInvokes("onStateChange:SHUTDOWN");
    assertEquals(IDLE, internalSubchannel.getState());
    assertNoCallbackInvoke();
            eq(createClientTransportOptions()),
    SocketAddress addr1 = mock(SocketAddress.class);
            eq(createClientTransportOptions()),
        Status.INTERNAL.withDescription("Simulated connect failure"),
        eq(createClientTransportOptions().setEagAttributes(attr)),
    internalSubchannel.updateAddresses(
    assertNoCallbackInvoke();
  }
    assertExactCallbackInvokes("onStateChange:CONNECTING", "onStateChange:READY");
import static org.mockito.Mockito.times;
    assertThat(index.isAtBeginning()).isFalse();
    Attributes eagAttributes = Attributes.newBuilder()

    // First address fails
        }

    assertEquals(IDLE, internalSubchannel.getState());
    transports.poll().listener.transportShutdown(Status.UNAVAILABLE,
    // InternalSubchannel is already in-use, thus doesn't call the callback
        .newClientTransport(
    assertNoCallbackInvoke();
    // --- Action: Transport is shut down ---
    verify(mockTransportFactory).newClientTransport(eq(addr1), any(), any());
          callbackInvokes.add("onTerminated");

    assertExactCallbackInvokes("onStateChange:SHUTDOWN", "onTerminated");
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);

    SocketAddress addr = mock(SocketAddress.class);
    verify(mockTransportFactory)
  @Test
 * Unit tests for {@link InternalSubchannel}.
    verify(mockBackoffPolicyProvider, never()).get();
    internalSubchannel.obtainActiveTransport();
    t1.listener.transportInUse(false);
    // The transport should've been shut down even though it's not the active transport yet.
        eq(-1L),

            eq(createClientTransportOptions()),
          throw new AssertionError(e);
  private final InternalSubchannel.Callback mockInternalSubchannelCallback =
    assertSame(

    assertEquals(TRANSIENT_FAILURE, internalSubchannel.getState());
  private static final String BACKEND_SERVICE = "ice-cream-factory-service";
    internalSubchannel = new InternalSubchannel(
    assertEquals(CONNECTING, internalSubchannel.getState());
    t0.listener.transportReady();
    verify(mockTransportFactory)
        .newClientTransport(
    verify(mockBackoffPolicyProvider, times(backoffReset)).get();
    assertThat(index.isValid()).isTrue();
import org.junit.runners.JUnit4;
    assertExactCallbackInvokes("onStateChange:CONNECTING");
        createSubchannelArgs, AUTHORITY, USER_AGENT, mockBackoffPolicyProvider,

    transports = TestUtils.captureTransports(mockTransportFactory, startRunnable);
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
        new EquivalentAddressGroup(Arrays.asList(addr1, addr2), attr1),
        .newClientTransport(
            eq(addr),
    transports.peek().listener.transportReady();
      };
    verify(mockBackoffPolicy1, times(backoff1Consulted)).nextBackoffNanos();
    SocketAddress addr2 = mock(SocketAddress.class);
  private BlockingQueue<MockClientTransportInfo> transports;
    transports.peek().listener.transportReady();
import io.grpc.MetricInstrument;

    // Move into TRANSIENT_FAILURE to schedule reconnect
    t0.listener.transportInUse(true);

        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    // Will always reconnect after back-off
    // First address fails

            eq(createClientTransportOptions()),
        eq(Arrays.asList(BACKEND_SERVICE, LOCALITY))
    assertExactCallbackInvokes("onNotInUse");
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);

    assertThat(index.isValid()).isFalse();
    transportInfo.listener.transportShutdown(Status.UNAVAILABLE,

    index.increment();
  @Test public void updateAddresses_disjoint_ready() {

    assertEquals(1, runnableInvokes.get());
  private final InternalChannelz channelz = new InternalChannelz();
    verify(mockBackoffPolicy1, times(++backoff1Consulted)).nextBackoffNanos();
    // Transport creation doesn't happen until time is due
    List<EquivalentAddressGroup> addressGroups = Arrays.asList(addrs);

  }
        Arrays.asList(new EquivalentAddressGroup(Arrays.asList(addr3))));

    internalSubchannel.shutdownNow(status);
            isA(TransportLogger.class));
            eq(addr),
    verify(mockTransportFactory, times(2))
        eqMetricInstrumentName("grpc.subchannel.connection_attempts_succeeded"),
    t1.listener.transportShutdown(Status.UNAVAILABLE, SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);

            eq(createClientTransportOptions()),
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
    verify(mockTransportFactory)
    transports.poll().listener.transportShutdown(Status.UNAVAILABLE,
            isA(TransportLogger.class));
        .newClientTransport(
    int backoff1Consulted = 0;
    assertEquals(0, fakeExecutor.numPendingTasks());
    assertExactCallbackInvokes("onStateChange:CONNECTING");
    int backoff2Consulted = 0;
    // Forth attempt will start immediately. Keep back-off policy.
        eq(addr),
    assertEquals(3, runnableInvokes.get());
  @Test
            eq(addr2),

        }


    fakeClock.forwardNanos(99);
            eq(createClientTransportOptions()),
    assertThat(index.getCurrentEagAttributes()).isSameInstanceAs(attr3);


    assertEquals(READY, internalSubchannel.getState());
    assertExactCallbackInvokes("onStateChange:CONNECTING");
            isA(TransportLogger.class));
        .newClientTransport(
    createInternalSubchannel(addr);
        Arrays.asList(new EquivalentAddressGroup(Arrays.asList(addr3, addr4))));
    assertThat(index.getCurrentEagAttributes()).isSameInstanceAs(attr1);
        Collections.emptyList(), AUTHORITY, mockMetricRecorder
      };
    assertEquals(IDLE, internalSubchannel.getState());
            isA(TransportLogger.class));
 *
            eq(addr1),
    fakeExecutor.runDueTasks();
      ConnectivityStateInfo.forTransientFailure(Status.RESOURCE_EXHAUSTED);
  @Test
    MockClientTransportInfo transportInfo = transports.poll();
        eq(Arrays.asList(AUTHORITY)),
        .newClientTransport(
    assertEquals(IDLE, internalSubchannel.getState());
            eq(addr2),
    assertThat(index.seekTo(addr2)).isTrue();
      new InternalSubchannel.Callback() {
    assertThat(index.getCurrentEagAttributes()).isSameInstanceAs(attr1);
    createInternalSubchannel(addr1, addr2);
  @Test
    SocketAddress addr1 = mock(SocketAddress.class);
    // Invocation counters
    assertNull(internalSubchannel.obtainActiveTransport());
    internalSubchannel.obtainActiveTransport();
    assertEquals(3, runnableInvokes.get());
    assertThat(index.getCurrentEagAttributes()).isSameInstanceAs(attr1);


    verify(mockTransportFactory, times(++transportsAddr1))

            eq(createClientTransportOptions()),
 *
    assertThat(index.getCurrentEagAttributes()).isSameInstanceAs(attr3);
    callbackInvokes.clear();
    index.increment();
    verify(mockTransportFactory, times(transportsCreated))
    verify(mockTransportFactory, times(++transportsCreated))
        CallTracer.getDefaultFactory().create(), subchannelTracer, logId,
        .newClientTransport(
  static class MetricRecorderImpl implements MetricRecorder {
    // Second address connects
    transports.poll().listener.transportShutdown(Status.UNAVAILABLE,
    // Here we use a different status from the first failure, and verify that it's passed to

  @SuppressWarnings("TypeParameterUnusedInFormals")
            isA(TransportLogger.class));
  @Test
    assertExactCallbackInvokes("onStateChange:CONNECTING");

    assertNull(internalSubchannel.obtainActiveTransport());
        .newClientTransport(

    assertExactCallbackInvokes("onInUse");
            isA(TransportLogger.class));
        SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
            eq(createClientTransportOptions()),
  public void shutdownWhenReady() throws Exception {
    assertNotNull("There should be at least one reconnectTask", reconnectTask);
    }
    SocketAddress addr = new SocketAddress() {};

    assertNoCallbackInvoke();
            eq(createClientTransportOptions()),
            eq(addr1),

import org.junit.After;
  private static final SecurityLevel SECURITY_LEVEL = SecurityLevel.PRIVACY_AND_INTEGRITY;
        ((CallTracingTransport) internalSubchannel.obtainActiveTransport()).delegate());
    // First attempt
import java.net.SocketAddress;
    assertNull(internalSubchannel.obtainActiveTransport());
 * Licensed under the Apache License, Version 2.0 (the "License");
    // Fail this one. Because there is only one address to try, enter TRANSIENT_FAILURE.
    // First address fails
    fakeClock.forwardNanos(10000);
    );
    // Won't connect until requested
  public void constructor_emptyEagList_throws() {
    verify(mockTransportFactory, times(++transportsAddr1))
            eq(addr3),
    Runnable startRunnable = new Runnable() {


    // Third attempt
    InternalWithLogId registeredTransport
    // All addresses have failed. Enter TRANSIENT_FAILURE. Back-off in effect.

    Attributes attr3 = Attributes.newBuilder().set(key, "3").build();
            eq(createClientTransportOptions()),
    SocketAddress addr = new SocketAddress() {};
@RunWith(JUnit4.class)
            eq(createClientTransportOptions()),
        transports.peek().transport,
    fakeClock.runDueTasks(); // Process the failure event
  }
    fakeClock.forwardNanos(10);
    assertNull(internalSubchannel.getConnectedAddressAttributes());
    internalSubchannel.shutdown(SHUTDOWN_REASON);

    assertEquals(2, runnableInvokes.get());
            createClientTransportOptions(),
import static org.mockito.Mockito.mock;
import org.junit.runner.RunWith;
  private ClientTransportFactory.ClientTransportOptions createClientTransportOptions() {
    assertEquals(0, fakeClock.numPendingTasks());
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    transportInfo.listener.transportShutdown(SHUTDOWN_REASON,
    // Fail this one too
    int transportsAddr2 = 0;
  private MetricRecorder mockMetricRecorder = mock(MetricRecorder.class,

            isA(TransportLogger.class));
    assertNull(internalSubchannel.obtainActiveTransport());
    assertNull(internalSubchannel.obtainActiveTransport());
    assertEquals(READY, internalSubchannel.getState());
    fakeClock.runDueTasks(); // Process the shutdown
    transportInfo.listener.transportShutdown(Status.UNAVAILABLE,
  private void createInternalSubchannel(boolean reconnectDisabled,
    // 2nd address: reconnect immediatly
    assertEquals(0, fakeClock.numPendingTasks());
        }
  }
    assertExactCallbackInvokes("onStateChange:CONNECTING");
    assertExactCallbackInvokes("onStateChange:CONNECTING");
