    ManagedChannel oobChannel = helper.createOobChannel(servers.subList(0,1), "localhost");
        builder.nameResolverRegistry.getProviderForScheme(targetUri.getScheme());
    when(mockLoadBalancer.acceptResolvedAddresses(isA(ResolvedAddresses.class))).thenReturn(
import static org.mockito.Mockito.mock;

import io.grpc.IntegerMarshaller;
  public void enterIdleWhileRealTransportInProgress() {
  @Mock private ClientTransportFactory mockTransportFactory;
import io.grpc.Status;
    executor.runDueTasks();
    deliverResolutionResult();
    Subchannel subchannel = createSubchannelSafely(helper, servers.get(0), Attributes.EMPTY);
    t0.listener.transportReady();


import org.mockito.junit.MockitoRule;
import static org.mockito.ArgumentMatchers.eq;
    // Create a subchannel for the real transport to happen on.
    MockClientTransportInfo t0 = newTransports.poll();
    ClientCall<String, Integer> call = channel.newCall(method, CallOptions.DEFAULT);
    changedList.add(new FakeSocketAddress("aDifferentServer"));
    channel.newCall(method, CallOptions.DEFAULT);
    // the NameResolver.
    verify(mockLoadBalancerProvider).newLoadBalancer(helperCaptor.capture());
  }
 */
import java.util.concurrent.Executor;
    // The OOB transport reports in-use state

    List<SocketAddress> changedList = new ArrayList<>(servers.get(0).getAddresses());

    assertEquals(executor.getPendingTasks() + " should be empty", 0, executor.numPendingTasks());
    // Move closer to idleness, but not yet.
        new EquivalentAddressGroup(changedList)));
    newTransports = TestUtils.captureTransports(mockTransportFactory);
  }
  }
 * See the License for the specific language governing permissions and
    assertFalse(channel.inUseStateAggregator.isInUse());
    verify(mockNameResolverFactory).newNameResolver(any(URI.class), any(NameResolver.Args.class));
        new Runnable() {

import io.grpc.ChannelLogger;
    // As long as the delayed transport is in-use (by the pending RPC), the channel won't go idle.
    // Simulate new address resolved to make sure the LoadBalancer is correctly linked to
    // And allow the channel to go idle.
import io.grpc.internal.ManagedChannelImplBuilder.UnsupportedClientTransportFactoryBuilder;
    requestConnectionSafely(helper, subchannel);
    // be handled.
import io.grpc.LoadBalancer.Subchannel;
 * limitations under the License.
    // Create a pending call without starting it.


    assertFalse(channel.inUseStateAggregator.isInUse());
import static org.mockito.ArgumentMatchers.isA;

    Helper helper = helperCaptor.getValue();
    }
/*
    requestConnectionSafely(helper, subchannel);
    updateBalancingStateSafely(helper, READY, mockPicker);
  public void allPendingTasksAreRun() {
  @Test

    ClientCall<String, Integer> call = channel.newCall(method, CallOptions.DEFAULT);
    call.cancel("In test", null);
import io.grpc.NameResolver;
    Subchannel subchannel = createSubchannelSafely(helper, servers.get(0), Attributes.EMPTY);
          public String getPolicyName() {
    // Verify the initial idleness

        .defaultLoadBalancingPolicy(MOCK_POLICY_NAME)
          }
          @Override
    builder.executorPool = executorPool;
  @Mock private NameResolver mockNameResolver;
import org.junit.runners.JUnit4;
    final EquivalentAddressGroup addressGroup = servers.get(1);
        Collections.<ClientInterceptor>emptyList(),
    t0.listener.transportInUse(true);
    ArgumentCaptor<Helper> helperCaptor = ArgumentCaptor.forClass(Helper.class);
    assertNull(newTransports.poll());
    builder
  @Mock private NameResolver.Factory mockNameResolverFactory;
  private final ObjectPool<Executor> executorPool =


          .setFullMethodName("service/method")
  }
    // Verify that we have exited the idle mode
    assertFalse(channel.inUseStateAggregator.isInUse());
    call.start(mockCallListener, new Metadata());
  private final LoadBalancerProvider mockLoadBalancerProvider =




    changedList.add(new FakeSocketAddress("aDifferentServer"));
        new FakeBackoffPolicyProvider(),
import java.util.Collection;
            .setAddressesOrError(StatusOr.fromValue(servers))
    helper.getSynchronizationContext().execute(
        }));
import org.junit.Before;
import io.grpc.ManagedChannel;
    // Just the existence of a non-started, pending call means the channel cannot stay
    // Now it's in-use
    updateBalancingStateSafely(helper, TRANSIENT_FAILURE, failingPicker);
        .idleTimeout(IDLE_TIMEOUT_SECONDS, TimeUnit.SECONDS)

    Helper helper = helperCaptor.getValue();
import org.mockito.Mock;
/**
  private static final long IDLE_TIMEOUT_SECONDS = 30;
    ArgumentCaptor<Helper> helperCaptor = ArgumentCaptor.forClass(Helper.class);
            helper.updateBalancingState(state, picker);
  @SuppressWarnings("deprecation") // For NameResolver.Listener
    when(mockPicker.pickSubchannel(any(PickSubchannelArgs.class)))

      final Helper helper, final ConnectivityState state, final SubchannelPicker picker) {
    public String toString() {
  private static final String USER_AGENT = "fakeagent";

        any(SocketAddress.class),
    deliverResolutionResult();

          @Override
import org.mockito.Captor;
  }
    ClientCall<String, Integer> oobCall = oob.newCall(method, CallOptions.DEFAULT);
      mock(LoadBalancerProvider.class, delegatesTo(new LoadBalancerProvider() {
        new Runnable() {
    requestConnectionSafely(helper, subchannel);

    ClientCall<String, Integer> call = channel.newCall(method, CallOptions.DEFAULT);
    verify(mockLoadBalancerProvider).newLoadBalancer(helperCaptor.capture());
    // But it won't stop the channel from going idle
    URI targetUri = URI.create(target);
            .thenReturn(PickResult.withSubchannel(subchannel));
  public void updateOobChannelAddresses_newAddressConnects() {
            eq(new ClientTransportFactory.ClientTransportOptions()
        .thenReturn(PickResult.withSubchannel(subchannel));
    verify(mockNameResolver).start(nameResolverListenerCaptor.capture());
      new FixedObjectPool<Executor>(oobExecutor.getScheduledExecutorService());
    oobCall.start(mockCallListener2, new Metadata());
}
    when(mockTransportFactory.getScheduledExecutorService())
 *     http://www.apache.org/licenses/LICENSE-2.0
    requestConnectionSafely(helper, subchannel);
  // Helper methods to call methods from SynchronizationContext
    }
      MethodDescriptor.<String, Integer>newBuilder()
  @Test
  public void oobTransportDoesNotAffectIdleness() {
    oobTransportInfo.listener.transportInUse(true);
 */
              .setAuthority("oobauthority")
    verify(mockLoadBalancer, never()).shutdown();
    deliverResolutionResult();
  }
    verify(mockLoadBalancer).shutdown();
    // Drain InternalSubchannel's delayed shutdown on updateAddresses
    }
  }

    String target = "mockscheme:///target";
  @Captor private ArgumentCaptor<NameResolver.Listener2> nameResolverListenerCaptor;
            resultCapture.set(s);
    Subchannel subchannel = createSubchannelSafely(helper, addressGroup, Attributes.EMPTY);
    ClientCall<String, Integer> call = channel.newCall(method, CallOptions.DEFAULT);
import io.grpc.Attributes;
import java.util.concurrent.atomic.AtomicReference;
  @Test

  private final FakeClock oobExecutor = new FakeClock();
        .newClientTransport(
    assertTrue(channel.inUseStateAggregator.isInUse());
    deliverResolutionResult();
  }

    // Fail the RPC

    assertTrue(channel.inUseStateAggregator.isInUse());
    verify(mockLoadBalancer).acceptResolvedAddresses(resolvedAddressCaptor.capture());
    verify(mockNameResolver, times(2)).start(any(NameResolver.Listener2.class));
  }
            subchannel.updateAddresses(Collections.singletonList(addrs));
  @Test


    deliverResolutionResult();
        new UnsupportedClientTransportFactoryBuilder(), null);

    requestConnectionSafely(helper, subchannel);
    assertNull(newTransports.poll());
import io.grpc.StringMarshaller;
    when(mockNameResolverFactory
    List<SocketAddress> changedList = new ArrayList<>(servers.get(0).getAddresses());
import java.net.InetSocketAddress;
    assertFalse(channel.inUseStateAggregator.isInUse());
    ClientCall<String, Integer> call = channel.newCall(method, CallOptions.DEFAULT);

    call.cancel("For testing", null);
  public void updateSubchannelAddresses_newAddressConnects() {
import static org.junit.Assert.assertNull;
    // ... so that passing the same length of time will not trigger idle mode

            any(SocketAddress.class),
  @Test
import static org.mockito.Mockito.never;
    when(mockPicker.pickSubchannel(any(PickSubchannelArgs.class)))
import static org.mockito.Mockito.times;
    verify(mockTransportFactory, never()).newClientTransport(
 * Licensed under the Apache License, Version 2.0 (the "License");

        .thenReturn(PickResult.withError(Status.UNAVAILABLE));
  }
            return true;
import static org.mockito.Mockito.verify;
    // we remain in idle mode. We verify this by making sure that the name resolver

        public long nextBackoffNanos() {
    // Drain InternalSubchannel's delayed shutdown on updateAddresses
    Collection<ScheduledTask> pendingTimerTasks = timer.getPendingTasks();


          @Override
    updateBalancingStateSafely(helper, READY, mockPicker);
  @Mock private ClientCall.Listener<Integer> mockCallListener2;
import static org.mockito.ArgumentMatchers.any;

      ArrayList<SocketAddress> addrs = Lists.newArrayList();
                .setAttributes(attrs)
import java.util.ArrayList;
          public int getPriority() {
    helper.updateOobChannelAddresses(oobChannel, Collections.singletonList(

  private ManagedChannelImpl channel;
    verify(mockNameResolver, never()).start(any(NameResolver.Listener.class));

    MockClientTransportInfo t0 = newTransports.poll();
  @Test
    // the channel going to idle mode and then immediately exiting. We confirm this by verifying
import io.grpc.NameResolver.ResolutionResult;
    // Delayed transport creates real streams in the app executor
    verify(mockNameResolver).shutdown();
    timer.forwardTime(IDLE_TIMEOUT_SECONDS, TimeUnit.SECONDS);

    assertTrue(channel.inUseStateAggregator.isInUse());
    final AtomicReference<Subchannel> resultCapture = new AtomicReference<>();
    // that the name resolver was started up twice - once when the call was first created and a
    ResolutionResult resolutionResult =
import io.grpc.LoadBalancer.SubchannelStateListener;
    verify(mockLoadBalancer, never()).shutdown();
  @Test
            eq(new ClientTransportFactory.ClientTransportOptions()
    channel = new ManagedChannelImpl(
import io.grpc.LoadBalancerRegistry;

  @Test

    verify(mockLoadBalancerProvider).newLoadBalancer(helperCaptor.capture());
    Helper helper = helperCaptor.getValue();
    // Verify that the name resolver and the load balance were shut down.


        TimeProvider.SYSTEM_TIME_PROVIDER);
    for (ScheduledTask a : pendingTimerTasks) {

    call.start(mockCallListener, new Metadata());
  }
    call.start(mockCallListener, new Metadata());
  }
    call.start(mockCallListener, new Metadata()); // Create LB
    verify(mockLoadBalancer).shutdown();
          .setType(MethodType.UNKNOWN)
    ClientCall<String, Integer> call = channel.newCall(method, CallOptions.DEFAULT);
import io.grpc.internal.FakeClock.ScheduledTask;
  @Rule
    timer.forwardTime(IDLE_TIMEOUT_SECONDS - 1, TimeUnit.SECONDS);
    verify(mockLoadBalancer, never()).shutdown();
    call.start(mockCallListener, new Metadata()); // Create LB
            .setAttributes(Attributes.EMPTY)
    executor.runDueTasks();
    // Verify that we have exited the idle mode
import io.grpc.LoadBalancer.PickSubchannelArgs;
import io.grpc.LoadBalancer;
    // Delayed transport exits in-use, while real transport has not entered in-use yet.
    // ... until the time since last call has reached the timeout
    verify(mockLoadBalancerProvider).newLoadBalancer(helperCaptor.capture());
        oobExecutorPool, timer.getStopwatchSupplier(),
    // Now we enter Idle mode while real transport is happening
    // A new call would refresh the timer
    final String name;
    when(mockNameResolverFactory.getDefaultScheme())
    timer.forwardTime(1, TimeUnit.SECONDS);
import org.mockito.junit.MockitoJUnit;
    assertFalse(channel.inUseStateAggregator.isInUse());
  @Test
    verify(mockCallListener, times(2)).onClose(any(Status.class), any(Metadata.class));


import io.grpc.LoadBalancer.ResolvedAddresses;
    // When there are no pending streams, the call to enterIdle() should stick and
    // As long as the transport is in-use, the channel won't go idle.
  }
        });
import io.grpc.NameResolverProvider;
    MockClientTransportInfo t0 = newTransports.poll();
  private static class FakeBackoffPolicyProvider implements BackoffPolicy.Provider {
    timer.forwardTime(IDLE_TIMEOUT_SECONDS * 2, TimeUnit.SECONDS);
            return mockLoadBalancer;
    helper.getSynchronizationContext().execute(

        ResolutionResult.newBuilder()
          return 1;

  public final MockitoRule mocks = MockitoJUnit.rule();
      final Helper helper, final EquivalentAddressGroup addressGroup, final Attributes attrs) {
              .setUserAgent(USER_AGENT)),



    assertTrue(channel.inUseStateAggregator.isInUse());
    t0.listener.transportInUse(true);
  private final FakeClock executor = new FakeClock();
            return 999;
  public void newCallRefreshesIdlenessTimer() throws Exception {


    // Verify that we have exited the idle mode
    t0.listener.transportReady();

  private static void updateSubchannelAddressesSafely(
    // Verify that we have exited the idle mode
  private void deliverResolutionResult() {

          }
    SubchannelPicker mockPicker = mock(SubchannelPicker.class);
        addrs.add(new FakeSocketAddress("servergroup" + i + "server" + j));
    t1.listener.transportReady();
    executor.runDueTasks();
        .thenReturn(timer.getScheduledExecutorService());
    public BackoffPolicy get() {
    // Start a call, which goes to delayed transport
          @Override
import java.util.concurrent.TimeUnit;
    MockClientTransportInfo t1 = newTransports.poll();
    final EquivalentAddressGroup addressGroup = servers.get(1);
          public boolean isAvailable() {
import org.junit.Rule;
    verify(mockCallListener).onClose(any(Status.class), any(Metadata.class));
    Helper helper = helperCaptor.getValue();
    verify(mockTransportFactory)

    LoadBalancerRegistry.getDefaultRegistry().deregister(mockLoadBalancerProvider);
    verify(mockLoadBalancer, never()).shutdown();
import io.grpc.ConnectivityState;
        .thenReturn(mockNameResolver);
    helper.updateOobChannelAddresses(oobChannel, servers.subList(1,2));
    channel.enterIdle();
    deliverResolutionResult();
import org.junit.After;

  private static final String MOCK_POLICY_NAME = "mock_lb";
  @After
    oobChannel.newCall(method, CallOptions.DEFAULT).start(mockCallListener, new Metadata());
        new Runnable() {
          .setResponseMarshaller(new IntegerMarshaller())

  private Subchannel createSubchannelSafely(
    ArgumentCaptor<Helper> helperCaptor = ArgumentCaptor.forClass(Helper.class);
 *
    ArgumentCaptor<Helper> helperCaptor = ArgumentCaptor.forClass(Helper.class);
    LoadBalancerRegistry.getDefaultRegistry().register(mockLoadBalancerProvider);
import org.junit.runner.RunWith;
    timer.forwardTime(1, TimeUnit.SECONDS);
    // Now make an RPC on an OOB channel
    // was not started up more than once (the initial startup).
        .thenReturn("mockscheme");

 * Copyright 2016 The gRPC Authors
    oobChannel.newCall(method, CallOptions.DEFAULT).start(mockCallListener, new Metadata());
    ClientCall<String, Integer> call = channel.newCall(method, CallOptions.DEFAULT);
            return MOCK_POLICY_NAME;
    call.start(mockCallListener, new Metadata());
    call = channel.newCall(method, CallOptions.DEFAULT);
              .setUserAgent(USER_AGENT)),

import static org.mockito.AdditionalAnswers.delegatesTo;
              .setAuthority("oobauthority")
                .setAddresses(addressGroup)
    deliverResolutionResult();
    ClientCall<String, Integer> call = channel.newCall(method, CallOptions.DEFAULT);
    timer.forwardTime(1, TimeUnit.SECONDS);

                .build());
    // second time after exiting idle mode.
    verify(mockLoadBalancerProvider, never()).newLoadBalancer(any(Helper.class));
import org.junit.Test;
    when(mockNameResolver.getServiceAuthority()).thenReturn(AUTHORITY);
    ClientCall<String, Integer> call = channel.newCall(method, CallOptions.DEFAULT);
    verify(mockLoadBalancerProvider).newLoadBalancer(helperCaptor.capture());
  public void setUp() {
          }

    verify(mockLoadBalancer).shutdown();
import java.util.Collections;
    updateSubchannelAddressesSafely(helper, subchannel, new EquivalentAddressGroup(changedList));
    MockClientTransportInfo oobTransportInfo = newTransports.poll();
    timer.forwardTime(IDLE_TIMEOUT_SECONDS * 2, TimeUnit.SECONDS);
    t0.listener.transportReady();
import org.mockito.ArgumentCaptor;

    executor.runDueTasks();
    deliverResolutionResult();
      assertFalse(Rescheduler.isEnabled(a.command));
import java.util.concurrent.BlockingQueue;
    verify(mockNameResolver, atMostOnce()).start(isA(NameResolver.Listener2.class));
import com.google.common.collect.Lists;
    timer.forwardTime(ManagedChannelImpl.SUBCHANNEL_SHUTDOWN_DELAY_SECONDS, TimeUnit.SECONDS);
            subchannel.requestConnection();
    call.start(mockCallListener, new Metadata()); // Create LB

import io.grpc.Metadata;
  @Test
      return new BackoffPolicy() {
    timer.forwardTime(IDLE_TIMEOUT_SECONDS - 1, TimeUnit.SECONDS);

      return "FakeSocketAddress-" + name;
  }
    deliverResolutionResult();
    t0.listener.transportReady();

    assertFalse(channel.inUseStateAggregator.isInUse());
    Helper helper = helperCaptor.getValue();
import io.grpc.CallOptions;
          }

            any(ChannelLogger.class));

          }
import static org.mockito.ArgumentMatchers.same;



  }
    verify(mockLoadBalancerProvider).newLoadBalancer(helperCaptor.capture());
    ArgumentCaptor<Helper> helperCaptor = ArgumentCaptor.forClass(Helper.class);
  public void realTransportsHoldsOffIdleness() throws Exception {

    t0.listener.transportReady();
 * You may obtain a copy of the License at
    }
 * Unit tests for {@link ManagedChannelImpl}'s idle mode.
    ManagedChannel oob = helper.createOobChannel(servers, "oobauthority");
      servers.add(new EquivalentAddressGroup(addrs));
@RunWith(JUnit4.class)
        .newNameResolver(any(URI.class), any(NameResolver.Args.class)))
    SubchannelPicker failingPicker = mock(SubchannelPicker.class);
  private final List<EquivalentAddressGroup> servers = Lists.newArrayList();
    Helper helper = helperCaptor.getValue();
import static org.mockito.Mockito.atMostOnce;
    // Cancelling the only RPC will reset the in-use state.
          public void run() {
    verify(mockLoadBalancerProvider).newLoadBalancer(any(Helper.class));
import java.util.List;
    t0.listener.transportInUse(false);
  private final ObjectPool<Executor> oobExecutorPool =
    FakeSocketAddress(String name) {
import static org.junit.Assert.assertFalse;
        @Override
  }
          @Override

  @Mock private ClientCall.Listener<Integer> mockCallListener;
    return resultCapture.get();
    ClientCall<String, Integer> call = channel.newCall(method, CallOptions.DEFAULT);
import static org.junit.Assert.assertEquals;
import io.grpc.ClientCall;
  }
          }
    verify(mockLoadBalancer).shutdown();
        builder, mockTransportFactory, wrap(targetUri), nameResolverProvider,
    // Since we have a call in delayed transport, the call to enterIdle() should have resulted in
import static io.grpc.internal.UriWrapper.wrap;
 *

    verify(mockTransportFactory, never())
  @After
  private static final String AUTHORITY = "fakeauthority";
    // Assume LoadBalancer has received an address, then create a subchannel.
    call.start(mockCallListener, new Metadata());
  public void delayedTransportHoldsOffIdleness() throws Exception {
          .setRequestMarshaller(new StringMarshaller())

            any(ChannelLogger.class));
    }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import java.net.URI;
import io.grpc.EquivalentAddressGroup;
  }
    deliverResolutionResult();
    // Start a call, which goes to delayed transport
    updateSubchannelAddressesSafely(helper, subchannel, servers.get(1));

        .thenReturn(Collections.singleton(InetSocketAddress.class));
  public void delayedTransportExitsIdleAfterEnter() throws Exception {
    ArgumentCaptor<Helper> helperCaptor = ArgumentCaptor.forClass(Helper.class);
    call.cancel("For testing", null);

    t1.listener.transportReady();

        .containsExactlyElementsIn(servers);

    // And allow the channel to go idle.
  }
    verify(mockNameResolver, times(2)).start(any(NameResolver.Listener2.class));
  @Test
    assertEquals(0, newTransports.size());
    // Start a new call that will go to the delayed transport
    // Move transport to the in-use state
    assertTrue(channel.inUseStateAggregator.isInUse());

  @Before
      new FixedObjectPool<Executor>(executor.getScheduledExecutorService());
    executor.runDueTasks();

    // Start a call, which goes to delayed transport
    SubchannelPicker mockPicker = mock(SubchannelPicker.class);
        });
    when(failingPicker.pickSubchannel(any(PickSubchannelArgs.class)))
    @Override

  public void updateOobChannelAddresses_existingAddressDoesNotConnect() {
import static io.grpc.ConnectivityState.READY;
    verify(mockLoadBalancer, never()).shutdown();
    oobChannel.newCall(method, CallOptions.DEFAULT).start(mockCallListener, new Metadata());
        .nameResolverFactory(mockNameResolverFactory)
    Subchannel subchannel = createSubchannelSafely(helper, addressGroup, Attributes.EMPTY);
  public void pendingCallExitsIdleAfterEnter() throws Exception {
    // Delayed transport creates real streams in the app executor
        any(ChannelLogger.class));
    assertFalse(channel.inUseStateAggregator.isInUse());
  @Mock private LoadBalancer mockLoadBalancer;
import io.grpc.MethodDescriptor.MethodType;
import io.grpc.LoadBalancer.Helper;
import io.grpc.LoadBalancer.PickResult;
        new Runnable() {
          .build();
            s.start(subchannelStateListener);
    // ... so that the channel resets its in-use state
        any(ClientTransportFactory.ClientTransportOptions.class),
    ClientCall<String, Integer> call = channel.newCall(method, CallOptions.DEFAULT);
    nameResolverListenerCaptor.getValue().onResult(resolutionResult);
    assertEquals(0, executor.numPendingTasks());
    helper.getSynchronizationContext().execute(
    assertThat(resolvedAddressCaptor.getValue().getAddresses())
    ArgumentCaptor<Helper> helperCaptor = ArgumentCaptor.forClass(Helper.class);
package io.grpc.internal;
    timer.forwardTime(ManagedChannelImpl.SUBCHANNEL_SHUTDOWN_DELAY_SECONDS, TimeUnit.SECONDS);
        });
    call.start(mockCallListener, new Metadata());
  @Test
import io.grpc.LoadBalancerProvider;
    deliverResolutionResult();
import io.grpc.LoadBalancer.SubchannelPicker;
    // in idle mode because the expectation is that the pending call will also need to
  }
  }
    MockClientTransportInfo t0 = newTransports.poll();
    MockClientTransportInfo t0 = newTransports.poll();

    call.start(mockCallListener, new Metadata());
    channel.enterIdle();
        .newClientTransport(
import static org.mockito.Mockito.when;
  private final MethodDescriptor<String, Integer> method =
import io.grpc.internal.TestUtils.MockClientTransportInfo;
            .build();
    ManagedChannel oobChannel = helper.createOobChannel(servers.subList(0,1), "localhost");
          public void run() {
 * you may not use this file except in compliance with the License.
import static io.grpc.ConnectivityState.TRANSIENT_FAILURE;

          @Override

    oobChannel.newCall(method, CallOptions.DEFAULT).start(mockCallListener, new Metadata());
          @Override
    assertEquals(1, executor.runDueTasks());
import io.grpc.MethodDescriptor;
  public void cleanUp() {
import java.net.SocketAddress;
          @Override
 * Unless required by applicable law or agreed to in writing, software
          public LoadBalancer newLoadBalancer(Helper helper) {
import static org.junit.Assert.assertTrue;
    verify(mockLoadBalancerProvider).newLoadBalancer(helperCaptor.capture());
  private static void updateBalancingStateSafely(
          }
      final Helper helper, final Subchannel subchannel, final EquivalentAddressGroup addrs) {
        });
import io.grpc.LoadBalancer.CreateSubchannelArgs;
      this.name = name;

    assertFalse(channel.inUseStateAggregator.isInUse());
 *
    MockClientTransportInfo t0 = newTransports.poll();
  }
          }
  private BlockingQueue<MockClientTransportInfo> newTransports;
        .userAgent(USER_AGENT);
    for (int i = 0; i < 2; i++) {
        Status.OK);
    verify(mockLoadBalancerProvider).newLoadBalancer(any(Helper.class));
    NameResolverProvider nameResolverProvider =
    call.start(mockCallListener, new Metadata());
  @Mock private SubchannelStateListener subchannelStateListener;
          public void run() {
    Helper helper = helperCaptor.getValue();
import static com.google.common.truth.Truth.assertThat;
        }
          public void run() {
    ArgumentCaptor<ResolvedAddresses> resolvedAddressCaptor =
    verify(mockNameResolver, never()).start(any(NameResolver.Listener2.class));
            Subchannel s = helper.createSubchannel(CreateSubchannelArgs.newBuilder()
            any(SocketAddress.class),
    MockClientTransportInfo t1 = newTransports.poll();
import io.grpc.ClientInterceptor;
    // First call to exit the initial idleness, then immediately cancel the call.
  public void newCallExitsIdleness() throws Exception {
    verify(mockCallListener).onClose(same(Status.UNAVAILABLE), any(Metadata.class));
    assertFalse(channel.inUseStateAggregator.isInUse());
    requestConnectionSafely(helper, subchannel);

public class ManagedChannelImplIdlenessTest {
  private static class FakeSocketAddress extends SocketAddress {
  private final FakeClock timer = new FakeClock();
    timer.forwardTime(IDLE_TIMEOUT_SECONDS - 1, TimeUnit.SECONDS);
  public void updateSubchannelAddresses_existingAddressDoesNotConnect() {
      }

 * distributed under the License is distributed on an "AS IS" BASIS,
      };
        ArgumentCaptor.forClass(ResolvedAddresses.class);
      for (int j = 0; j < 2; j++) {
    call.start(mockCallListener, new Metadata()); // Create LB
    channel.enterIdle();
    timer.forwardTime(IDLE_TIMEOUT_SECONDS - 1, TimeUnit.SECONDS);
import io.grpc.StatusOr;
    @Override
  private static void requestConnectionSafely(Helper helper, final Subchannel subchannel) {
    helper.getSynchronizationContext().execute(
    verify(mockLoadBalancer).shutdown();
    ManagedChannelImplBuilder builder = new ManagedChannelImplBuilder(target,
    t0.listener.transportReady();
    when(mockTransportFactory.getSupportedSocketAddressTypes())
