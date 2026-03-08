                  hcLb.acceptResolvedAddresses(resolvedAddresses);
    verifyNoMoreInteractions(mockStateListener);
    assertThat(healthImpls[0].calls).isEmpty();
import io.grpc.LoadBalancer.SubchannelStateListener;
  }
      SubchannelStateListener mockStateListener = mockStateListeners[i];
          eq(ConnectivityStateInfo.forNonError(CONNECTING)));
import io.grpc.ManagedChannel;

        .build();
    inOrder.verify(backoffPolicy2).nextBackoffNanos();
    inOrder.verify(listener).onSubchannelState(eq(ConnectivityStateInfo.forNonError(CONNECTING)));
      serverCalls[i] = healthImpl.calls.poll();
    }
        @Override
      // Subchannel attributes set by origLb are correctly plumbed in
    serverCall0.responseObserver.onNext(makeResponse(ServingStatus.SERVICE_UNKNOWN));
    hcLbEventDelivery.acceptResolvedAddresses(result);

import org.mockito.Captor;
    ResolvedAddresses result = ResolvedAddresses.newBuilder()
    }

 * Unless required by applicable law or agreed to in writing, software
    }
        @Override
            });
    assertThat(healthImpl.calls).hasSize(1);
          "INFO: CONNECTING: Starting health-check for \"FooService\"");
          returnedSubchannel.set(s);

  private final List<EquivalentAddressGroup>[] eagLists = new List[NUM_SUBCHANNELS];
import io.grpc.Server;
    for (HealthImpl impl : healthImpls) {
    public String toString() {
    InOrder inOrder = inOrder(origLb, mockListener, mockHealthListener);
  @Test
    assertThat(healthImpls[1].calls).isEmpty();
    // Without health checking, states from underlying Subchannel are delivered directly to the mock
    SubchannelStateListener listener;
    deliverSubchannelState(0, ConnectivityStateInfo.forNonError(READY));
    // Concluded CONNECTING state
      HealthImpl healthImpl = healthImpls[i];
        }
            @Override
    verifyNoMoreInteractions(origLb);
    assertThat(healthImpls[0].calls).isEmpty();
    // which results in TRANSIENT_FAILURE
      new SubchannelStateListener[NUM_SUBCHANNELS];
    ConnectivityStateInfo underlyingErrorState =
        .setAddresses(resolvedAddressList)
          new EquivalentAddressGroup(new FakeSocketAddress("address-" + i));
    ResolvedAddresses result1 = ResolvedAddresses.newBuilder()
    final Attributes attrs;

    ResolvedAddresses result1 = ResolvedAddresses.newBuilder()
        {true}, {false}
  private static final int NUM_SUBCHANNELS = 2;

          public LoadBalancer newLoadBalancer(Helper helper) {
import io.grpc.internal.ServiceConfigUtil;
    inOrder.verify(getMockListener()).onSubchannelState(
    serverCall0.responseObserver.onError(Status.UNIMPLEMENTED.asException());
  private static class ServerSideCall {
    // with the new service name
import static org.mockito.AdditionalAnswers.delegatesTo;
  private HealthCheckRequest makeRequest(String service) {
        .setAttributes(resolutionAttrs)
        .build();
    assertThat(healthImpls[0].calls).hasSize(1);
        mockHealthListeners[0], mockHealthListeners[1]);
    verifyNoMoreInteractions(origLb);

    verifyNoInteractions(backoffPolicyProvider);
      FakeSubchannel subchannel = subchannels[i];
import org.junit.Rule;
              }
    boolean cancelled;
            wrappedSubchannels[i].shutdown();
        .setAddresses(resolvedAddressList)
    }
    assertThat(serverCall.cancelled).isFalse();

                if (!shutdown) {
      inOrder.verify(mockListener).onSubchannelState(
        HealthCheckRequest request, StreamObserver<HealthCheckResponse> responseObserver) {
      FakeSubchannel subchannel = new FakeSubchannel(index, args, channels[index]);
    verifyNoMoreInteractions(origLb);
    return MockitoHamcrest.argThat(
import io.grpc.protobuf.services.HealthCheckingLoadBalancerFactory.SubchannelImpl;
import static org.mockito.Mockito.doAnswer;
    verifyNoMoreInteractions(origLb, mockStateListeners[0]);
import org.mockito.hamcrest.MockitoHamcrest;
    serverCall0 = healthImpls[0].calls.poll();
      }
      return subchannel;
    inOrder.verify(origLb).acceptResolvedAddresses(result2);
        StreamObserver<HealthCheckResponse> responseObserver) {
      assertThat(createArgsCaptor.getValue().getAttributes().get(SUBCHANNEL_ATTR_KEY))
    hcLbEventDelivery.acceptResolvedAddresses(result1);

      final SubchannelStateListener hcListener) {

    assertThat(healthImpls[0].calls).hasSize(1);
      });

    // Retry with backoff
    @Override
    final ArrayList<String> logs = new ArrayList<>();
    verifyNoMoreInteractions(origLb);

    if (hasHealthConsumer) {
    Subchannel subchannel = createSubchannel(0, Attributes.EMPTY, maybeGetMockListener());
    public void updateBalancingState(ConnectivityState newState, SubchannelPicker newPicker) {
    verifyRetryAfterNanos(inOrder, getMockListener(), healthImpl, 11);
      };
    @Override
    assertThat(clock.getPendingTasks()).isEmpty();
      subchannels[index] = subchannel;
    assertThat(clock.getPendingTasks()).hasSize(1);
    ResolvedAddresses result2 = ResolvedAddresses.newBuilder()
              .onSubchannelState(
        subchannel.logs.clear();
      inOrder.verify(mockHealthListeners[0]).onSubchannelState(
      return logger;
        .build();
  public void getHealthCheckedServiceName_missingServiceName() {

          inOrder.verify(hasHealthConsumer ? mockHealthListener : mockStateListener)
    Subchannel[] wrappedSubchannels = new Subchannel[NUM_SUBCHANNELS];

  @Parameterized.Parameter
  private final EquivalentAddressGroup[] eags = new EquivalentAddressGroup[NUM_SUBCHANNELS];
    assertThat(healthImpls[0].calls).hasSize(1);
    hcLbEventDelivery.acceptResolvedAddresses(result1);
    verifyNoMoreInteractions(origLb, mockListener);
    createSubchannel(1, Attributes.EMPTY);
        @Override
    // Health check RPC cancelled.
    assertThat(serverCall.request).isEqualTo(makeRequest("TeeService"));
        @Override
    }
              "INFO: TRANSIENT_FAILURE: health-check responded " + servingStatus);
    }

    ResolvedAddresses result2 = ResolvedAddresses.newBuilder()
import io.grpc.inprocess.InProcessServerBuilder;
import com.google.common.util.concurrent.MoreExecutors;
          inOrder.verify(hasHealthConsumer ? mockHealthListener : mockStateListener)
        .isEqualTo("FooService");
      assertThat(serverCalls[i].cancelled).isFalse();
    public String getAuthority() {
        .build();
 * You may obtain a copy of the License at
    HealthImpl healthImpl = healthImpls[0];
        .build();
    });
    }
        unavailableStateWithMsg(
    public void watch(HealthCheckRequest request,
    // Because server has responded, the first retry is not subject to backoff.
        }
    @Override

  private BackoffPolicy backoffPolicy2;
    Attributes resolutionAttrs = attrsWithHealthCheckService("TeeService");

    // Health check stream should be cancelled
        "DEBUG: Will retry health-check after 21 ns").inOrder();


  }
                + Status.UNAVAILABLE + " for 'TeeService'"));
  }
  }
                 ServingStatus.UNKNOWN, ServingStatus.NOT_SERVING, ServingStatus.SERVICE_UNKNOWN,
    final AtomicReference<Subchannel> returnedSubchannel = new AtomicReference<>();
        .setAddresses(resolvedAddressList)
            desc.appendText("Matches unavailable state with msg='" + expectedMsg + "'");
  // correctly.  Mocking Channel and ClientCall is a bad idea because it can easily be done wrong.
                if (!shutdown) {
  private SubchannelStateListener getMockListener() {

  public void healthCheckDisabledWhenServiceNotImplemented() {
    hcLbEventDelivery.acceptResolvedAddresses(result1);
  }
    // and there is no health check activity.
        // Per LoadBalancer API, no more callbacks will be called after shutdown() is called.
            }
      }
        .build();

    // Health check stream closed without responding.  Client in retry backoff.
import io.grpc.stub.StreamObserver;
import io.grpc.LoadBalancer.CreateSubchannelArgs;
    final Subchannel[] wrappedSubchannels = new Subchannel[NUM_SUBCHANNELS];
  public void serviceConfigChangesServiceNameWhenRpcInactive() {
    InOrder inOrder = inOrder(origLb, mockListener, mockHealthListener);

      inOrder.verify(mockListener).onSubchannelState(eq(ConnectivityStateInfo.forNonError(READY)));

        .setAddresses(resolvedAddressList)


    final int index;
    public Subchannel createSubchannel(CreateSubchannelArgs args) {
    // Service config returns a different health check name.


    HealthImpl healthImpl = healthImpls[0];
    inOrder.verify(getMockListener()).onSubchannelState(


            "Health-check stream unexpectedly closed with "
    verify(origLb).acceptResolvedAddresses(result1);
  private LoadBalancer hcLbEventDelivery;
      subchannel.logs.clear();
        public void run() {
    assertThat(subchannel.logs).containsExactly(
    assertThat(subchannels[0].logs).containsExactly(
    @Override
  }
  public void typicalWorkflow() {
      inOrder.verify(mockStateListeners[0]).onSubchannelState(
      Subchannel subchannel = createSubchannel(i, Attributes.EMPTY,
    }
    syncContext.execute(new Runnable() {
    hcLbEventDelivery.acceptResolvedAddresses(result);
    verifyNoMoreInteractions(origLb, mockStateListeners[0]);
      if (hasHealthConsumer) {
import static org.mockito.Mockito.atLeast;
    inOrder.verify(backoffPolicy1).nextBackoffNanos();
        .setAddresses(resolvedAddressList)
      throw new AssertionError("Should not be called");
          return Status.OK;

    HealthImpl healthImpl = healthImpls[0];
          eq(ConnectivityStateInfo.forNonError(READY)));
  // The helper seen by the origLb
    assertThat(serverCall.cancelled).isFalse();
    verifyNoMoreInteractions(origLb, mockListener);

 */
  private final Helper origHelper = mock(Helper.class, delegatesTo(new FakeHelper()));

            Status.UNAVAILABLE.withDescription("connection refused"));
        .setAttributes(resolutionAttrs)
    ServerSideCall[] serverCalls = new ServerSideCall[NUM_SUBCHANNELS];
      }
  }
            "Health-check stream unexpectedly closed with " + Status.OK + " for 'TeeService'"));
          eq(ConnectivityStateInfo.forNonError(READY)));
        "INFO: TRANSIENT_FAILURE: health-check stream closed with " + Status.OK,
        eq(ConnectivityStateInfo.forNonError(CONNECTING)));
    for (int i = 0; i < NUM_SUBCHANNELS; i++) {
    verify(origLb).acceptResolvedAddresses(result);
import static org.mockito.Mockito.verify;

    for (int i = 0; i < 2; i++) {
    return HealthCheckResponse.newBuilder().setStatus(status).build();
  }
        mockHealthListeners[1]);
    inOrder.verify(origLb).acceptResolvedAddresses(result1);

    // Subchannel uses original state
        "DEBUG: Will retry health-check after 11 ns").inOrder();
    public ChannelLogger getChannelLogger() {
    inOrder.verify(backoffPolicy1).nextBackoffNanos();
              return false;

    @Override
    ResolvedAddresses result2 = ResolvedAddresses.newBuilder()
import static io.grpc.ConnectivityState.SHUTDOWN;
        eq(ConnectivityStateInfo.forNonError(READY)));
import java.net.SocketAddress;

    // But the backoff policy has been reset.  A new backoff policy will be used for
    for (int i = 0; i < NUM_SUBCHANNELS; i++) {


        eq(ConnectivityStateInfo.forNonError(CONNECTING)));
import javax.annotation.Nullable;
  private final Server[] servers = new Server[NUM_SUBCHANNELS];
      if (hasHealthConsumer) {
    ResolvedAddresses result1 = ResolvedAddresses.newBuilder()

        public void log(ChannelLogLevel level, String msg) {
  public boolean hasHealthConsumer;
}
  public void getHealthCheckedServiceName_healthCheckConfigHasServiceName() {
public class HealthCheckingLoadBalancerFactoryTest {
            eq(ConnectivityStateInfo.forNonError(READY)));
        };
import org.mockito.Mock;
    inOrder.verify(backoffPolicyProvider).get();
    if (hasHealthConsumer) {


    doAnswer(new Answer<Void>() {
  public void serviceConfigHasNoHealthCheckingInitiallyButDoesLater() {
        .build();
    }
              }
    verify(origLb).acceptResolvedAddresses(result);

    serverCall1.responseObserver.onNext(makeResponse(ServingStatus.NOT_SERVING));
                + Status.UNAVAILABLE + " for 'TeeService'"));

  private static final Attributes.Key<String> SUBCHANNEL_ATTR_KEY =
@RunWith(Parameterized.class)
          }, MoreExecutors.directExecutor());
    clock.forwardNanos(1);
      verify(origHelper, times(i + 1)).createSubchannel(createArgsCaptor.capture());
    assertThat(clock.getPendingTasks()).isEmpty();
    public Channel asChannel() {
    // Server closes the health checking RPC without any response
    syncContext.execute(new Runnable() {
      assertThat(healthImpls[i].calls).hasSize(1);
    assertThat(serverCall.cancelled).isTrue();
        .setAttributes(resolutionAttrs)
    }
    // Retry with backoff is scheduled
          public boolean matches(Object item) {
  private final SynchronizationContext syncContext = new SynchronizationContext(

    Attributes resolutionAttrs = attrsWithHealthCheckService("TeeService");
  private HealthCheckResponse makeResponse(ServingStatus status) {
      deliverSubchannelState(i, ConnectivityStateInfo.forNonError(IDLE));
    // Retry with a new backoff policy
        unavailableStateWithMsg(
      new Thread.UncaughtExceptionHandler() {
    // which results in TRANSIENT_FAILURE
      deliverSubchannelState(i, ConnectivityStateInfo.forNonError(READY));
    for (int i = 0; i < 2; i++) {
    Subchannel subchannel = createSubchannel(0, Attributes.EMPTY, maybeGetMockListener());
    }
    // We create 2 Subchannels. One of them connects to a server that doesn't implement health check
    InOrder inOrder = inOrder(mockStateListeners[0], mockStateListeners[1], mockHealthListeners[0],
      throw new AssertionError("Should not be called");
    inOrder.verify(getMockListener()).onSubchannelState(
      verifyNoMoreInteractions(origLb);

    }
import io.grpc.Status;
import static io.grpc.ConnectivityState.CONNECTING;
        unavailableStateWithMsg(
      verify(hasHealthConsumer ? mockHealthListener : mockListener).onSubchannelState(
    public ManagedChannel createOobChannel(EquivalentAddressGroup eag, String authority) {
      String subchannelAttrValue = "eag attr " + i;
    // origLb shuts down Subchannels
          .isEqualTo(subchannelAttrValue);
          assertThat(subchannel.logs).containsExactly(
  }
    Attributes resolutionAttrs = attrsWithHealthCheckService("FooService");
    inOrder.verify(getMockListener()).onSubchannelState(
              .onSubchannelState(eq(ConnectivityStateInfo.forNonError(READY)));
    // Server responds


    verifyNoMoreInteractions(origLb);
  }
        }
    hcLbEventDelivery.acceptResolvedAddresses(result);
    healthImpl.calls.poll().responseObserver.onError(Status.CANCELLED.asException());
  }
      // health check RPC
        .setAttributes(Attributes.EMPTY)
    inOrder.verifyNoMoreInteractions();
      int index = -1;
      SubchannelStateListener mockHealthListener = mockHealthListeners[i];
    verifyNoMoreInteractions(origLb, mockStateListeners[0]);
import io.grpc.ConnectivityState;
    assertThat(healthImpl.calls).hasSize(1);
/** Tests for {@link HealthCheckingLoadBalancerFactory} with new generic health implementation. */
          InProcessServerBuilder.forName("health-check-test-" + i)
    @Override
  }
    }

    hcLbEventDelivery = new LoadBalancer() {

    }
      inOrder.verify(mockStateListener).onSubchannelState(
    verifyNoMoreInteractions(listener);
    if (hcListener != null) {
        }
    // Health check RPC is started
    // Retry timer is cancelled
      inOrder.verify(mockStateListener).onSubchannelState(





    }
      // Subchannel enters SHUTDOWN state as a response to shutdown(), and that will cancel the


  public void getHealthCheckedServiceName_nullHealthCheckConfig() {
        .setAddresses(resolvedAddressList)
          eq(ConnectivityStateInfo.forNonError(CONNECTING)));
 *
      assertThat(unwrap(subchannel)).isSameInstanceAs(subchannels[i]);
        // SERVING is mapped to READY, while other statuses are mapped to TRANSIENT_FAILURE
        unavailableStateWithMsg("Health-check service responded NOT_SERVING for 'BarService'"));
          public void run() {
    return returnedSubchannel.get();
import java.util.HashMap;
  @Test
    verify(origLb).acceptResolvedAddresses(result);

    // listeners.
  private Attributes attrsWithHealthCheckService(@Nullable String serviceName) {
  public void util_newHealthCheckingLoadBalancer() {
      inOrder.verify(mockStateListeners[0]).onSubchannelState(same(underlyingErrorState));
    HealthImpl healthImpl = healthImpls[0];
          syncContext.execute(new Runnable() {
    InOrder inOrder = inOrder(origLb, mockListener, mockHealthListeners[0]);
import org.junit.After;

      // Simulate a series of responses.
      responseObserver.onError(new UnsupportedOperationException("Should never be called"));
    ResolvedAddresses result1 = ResolvedAddresses.newBuilder()
    return Arrays.asList(new Object[][] {
          eq(ConnectivityStateInfo.forNonError(READY)));

    assertThat(healthImpl.calls).isEmpty();

    hcConfig.put("serviceName", "FooService");
    assertThat(clock.getPendingTasks()).isEmpty();
    verify(mockStateListeners[0]).onSubchannelState(eq(ConnectivityStateInfo.forNonError(READY)));
        .setAttributes(resolutionAttrs)
        serverCall.responseObserver.onNext(makeResponse(servingStatus));
          public void describeTo(org.hamcrest.Description desc) {
  public void teardown() throws Exception {

import java.util.concurrent.atomic.AtomicReference;
    }
          log(level, MessageFormat.format(template, args));
  @Parameterized.Parameters(name = "{0}")
        .setAddresses(eagLists[index])

    deliverSubchannelState(0, ConnectivityStateInfo.forNonError(READY));
      assertThat(impl.checkCalled).isFalse();
    assertThat(clock.getPendingTasks()).isEmpty();
    assertThat(healthImpl.calls.poll().request).isEqualTo(makeRequest("FooService"));
    if (hasHealthConsumer) {

        }

          throw new AssertionError(e);
    ServerSideCall serverCall = healthImpl.calls.poll();

    assertThat(clock.getPendingTasks()).isEmpty();
    public Object getInternalSubchannel() {
      deliverSubchannelState(i, ConnectivityStateInfo.forNonError(CONNECTING));
import static io.grpc.ConnectivityState.TRANSIENT_FAILURE;
            ConnectivityStateInfo.forNonError(READY)));
    // It's delivered to origLb, but nothing else happens
    verify(origLb).acceptResolvedAddresses(result);
    // clear wrappedHelper so that we can create hcLb again with the util.
        unavailableStateWithMsg(
  @Test

    }
    // Service config returns a different health check name.

    // It's delivered to origLb, but nothing else happens
    if (hasHealthConsumer) {


          @Override

    assertThat(clock.getPendingTasks()).isEmpty();

            "Health-check stream unexpectedly closed with " + Status.OK + " for 'TeeService'"));
      final Subchannel wrappedSubchannel = wrappedSubchannels[i];

    // Service config returns with the same health check name.
          eq(ConnectivityStateInfo.forNonError(CONNECTING)));
      assertThat(healthImpl.calls).isEmpty();
import io.grpc.Attributes;
    resolutionAttrs = attrsWithHealthCheckService("FooService");

              return false;
    }
        inOrder.verify(mockHealthListener).onSubchannelState(
      checkState(this.listener == null);
            });

    }
      this.responseObserver = responseObserver;
      verify(mockStateListeners[i]).onSubchannelState(ConnectivityStateInfo.forNonError(SHUTDOWN));
    // Retry with backoff is scheduled
                  shutdown = true;
import io.grpc.health.v1.HealthCheckRequest;
    return (FakeSubchannel) s1.getInternalSubchannel();
    assertThat(healthImpl.calls).isEmpty();
        .setAttributes(resolutionAttrs)
  private final FakeSubchannel[] subchannels = new FakeSubchannel[NUM_SUBCHANNELS];
    ResolvedAddresses result1 = ResolvedAddresses.newBuilder()
    inOrder.verify(hasHealthConsumer ? mockHealthListeners[0] : mockStateListeners[0])
  }
  }
import io.grpc.SynchronizationContext;
        eq(ConnectivityStateInfo.forNonError(CONNECTING)));
    verify(origLb).acceptResolvedAddresses(result2);

      this.channel = checkNotNull(channel);
    ResolvedAddresses result = ResolvedAddresses.newBuilder()
    verify(origLbFactory).newLoadBalancer(any(Helper.class));
      inOrder.verify(mockStateListener).onSubchannelState(

    inOrder.verify(origLb).acceptResolvedAddresses(result2);

  @Test
    FakeSocketAddress(String name) {
 * distributed under the License is distributed on an "AS IS" BASIS,
        .setAttributes(resolutionAttrs)

        .build();
            Status error = info.getStatus();
import java.util.concurrent.TimeUnit;
    if (hasHealthConsumer) {
      return syncContext;
    ServerSideCall serverCall = healthImpl.calls.poll();
    final StreamObserver<HealthCheckResponse> responseObserver;
        @Override
  private final LoadBalancer.Factory origLbFactory =
        verifyNoMoreInteractions(hasHealthConsumer ? mockHealthListener : mockStateListener);
        .build();
      assertThat(serverCall.cancelled).isTrue();


    Attributes resolutionAttrs = attrsWithHealthCheckService("BarService");
    if (hasHealthConsumer) {
    subchannel.logs.clear();
          throw new AssertionError("Not supposed to be called");
  @Test
      eagLists[i] = eagList;
        .set(LoadBalancer.ATTR_HEALTH_CHECKING_CONFIG, hcConfig)
    ServerSideCall(
    @Override
import io.grpc.inprocess.InProcessChannelBuilder;
      };
    SubchannelStateListener mockHealthListener = mockHealthListeners[0];
        backoffPolicy1, backoffPolicy2);
    Subchannel s1 = ((SubchannelImpl) s).delegate();
                }
import java.text.MessageFormat;

            ConnectivityStateInfo info = (ConnectivityStateInfo) item;

        .build();
    // Current health check RPC cancelled.
            "Health-check stream unexpectedly closed with "
    inOrder.verify(getMockListener()).onSubchannelState(
    inOrder.verify(getMockListener()).onSubchannelState(
        public Void answer(InvocationOnMock invocation) {
    hcLbEventDelivery.acceptResolvedAddresses(result2);
      inOrder.verify(hasHealthConsumer ? mockHealthListener : mockStateListener).onSubchannelState(
    verifyNoMoreInteractions(mockStateListeners[0]);
    SubchannelStateListener mockHealthListener = mockHealthListeners[0];
      assertThat(serverCall.request).isEqualTo(makeRequest("FooService"));
    return HealthCheckRequest.newBuilder().setService(service).build();
    hcConfig.put("serviceName", serviceName);

    // Simulate that the original LB creates Subchannels
    hcLbEventDelivery.acceptResolvedAddresses(result);
    inOrder.verifyNoMoreInteractions();
    assertThat(healthImpl.calls).isEmpty();
        .setAddresses(resolvedAddressList)
    Attributes resolutionAttrs = attrsWithHealthCheckService("TeeService");
    }
    verifyNoMoreInteractions(origLb);

  public void setup() throws Exception {
import java.util.Arrays;
        .setAddresses(resolvedAddressList)
    verify(origLb).acceptResolvedAddresses(result1);
    }
    verify(origLb).acceptResolvedAddresses(result1);
    inOrder.verify(getMockListener()).onSubchannelState(
        verify(mockListener).onSubchannelState(
    // checking and it'll use the original state, which is currently READY.
    when(backoffPolicyProvider.get()).thenReturn(backoffPolicy1, backoffPolicy2);
    ServerSideCall serverCall1 = healthImpls[1].calls.poll();
        .setAddresses(resolvedAddressList)
    if (hasHealthConsumer) {
    serverCall.responseObserver.onNext(makeResponse(ServingStatus.SERVING));
    Subchannel subchannel = createSubchannel(0, Attributes.EMPTY, maybeGetMockListener());
      inOrder.verify(mockListener).onSubchannelState(same(underlyingErrorState));
      assertThat(server.awaitTermination(1, TimeUnit.SECONDS)).isTrue();
        public void run() {
            Status.UNAVAILABLE.withDescription("connection refused"));

import org.junit.Test;
    clock.forwardNanos(nanos - 1);

  @Before
    }
  // each Subchannel.
  @Test

        eq(ConnectivityStateInfo.forNonError(CONNECTING)));
import static org.mockito.Mockito.mock;
    final Channel channel;
        .build();
        .setAttributes(resolutionAttrs)

    inOrder.verify(getMockListener()).onSubchannelState(
  private HealthCheckingLoadBalancerFactory hcLbFactory;
      });
    final Queue<ServerSideCall> calls = new ArrayDeque<>();
      assertThat(serverCall.cancelled).isFalse();
            "Health-check stream unexpectedly closed with "
        .build();
    serverCall = healthImpl.calls.poll();
    // Service config enables health check
    return hasHealthConsumer ? mockHealthListeners[0] : null;
    HealthImpl healthImpl = healthImpls[0];
    assertThat(serverCall.request).isEqualTo(makeRequest("FooService"));
    hcLbEventDelivery.acceptResolvedAddresses(result1);
import static org.mockito.Mockito.times;
    inOrder.verify(getMockListener()).onSubchannelState(
    if (hasHealthConsumer) {
      this.eagList = args.getAddresses();
    // Service config returns a different health check name.
import io.grpc.LoadBalancer;
    assertThat(unwrap(subchannel)).isSameInstanceAs(subchannels[0]);
            if (!info.getState().equals(TRANSIENT_FAILURE)) {
            backoffPolicyProvider, backoffPolicy1, backoffPolicy2);

    assertThat(unwrap(subchannel)).isSameInstanceAs(subchannels[0]);
        .build();
      inOrder.verify(mockStateListeners[0]).onSubchannelState(
    resolutionAttrs = attrsWithHealthCheckService("FooService");
  private FakeSubchannel unwrap(Subchannel s) {
  // We use in-process channels for Subchannel.asChannel(), so that we make sure we are making RPCs
          }
        .build();
    HashMap<String, Object> hcConfig = new HashMap<>();
    deliverSubchannelState(0, ConnectivityStateInfo.forNonError(READY));
 * Licensed under the Apache License, Version 2.0 (the "License");
    public ScheduledExecutorService getScheduledExecutorService() {
        origLbFactory, backoffPolicyProvider,
import java.util.concurrent.ScheduledExecutorService;

      assertThat(subchannels[i].isShutdown).isFalse();
    verify(origLb).acceptResolvedAddresses(result);
  private final ManagedChannel[] channels = new ManagedChannel[NUM_SUBCHANNELS];

  @Mock

    verify(origLb).acceptResolvedAddresses(result);
import org.mockito.stubbing.Answer;

    verify(origHelper, atLeast(0)).getSynchronizationContext();
    // Subchannel uses raw state as health state

import io.grpc.internal.FakeClock;

    // No health check activity.  Underlying Subchannel states are directly propagated
    @Override
        "INFO: TRANSIENT_FAILURE: health-check stream closed with " + Status.CANCELLED,

    assertThat(clock.getPendingTasks()).isEmpty();
    }
      inOrder.verify(mockStateListener).onSubchannelState(
  @Mock
          syncContext.execute(new Runnable() {
  public void backoffRetriesWhenServerErroneouslyClosesRpcBeforeAnyResponse() {
    // First, create Subchannels 0
            "Health-check stream unexpectedly closed with " + Status.OK + " for 'TeeService'"));
          eq(ConnectivityStateInfo.forNonError(READY)));
    hcLbEventDelivery.acceptResolvedAddresses(result);
    hcLbEventDelivery.acceptResolvedAddresses(result2);
    verifyRetryAfterNanos(inOrder, getMockListener(), healthImpl, 11);
        .setAddresses(resolvedAddressList)
      // Trigger the health check
import static io.grpc.ConnectivityState.READY;
    // Service config returns with the same health check name.
 *
    final String name;
        .onSubchannelState(eq(ConnectivityStateInfo.forNonError(READY)));

  ArgumentCaptor<CreateSubchannelArgs> createArgsCaptor;
        .setAddresses(resolvedAddressList)
    deliverSubchannelState(0, ConnectivityStateInfo.forNonError(READY));
        .setAttributes(resolutionAttrs)
        .setAttributes(attrs);
import io.grpc.LoadBalancer.Helper;
      Server server =
    @Override
    verify(origHelper, atLeast(0)).getScheduledExecutorService();
    inOrder.verify(mockStateListeners[0]).onSubchannelState(

      inOrder.verify(mockListener).onSubchannelState(eq(ConnectivityStateInfo.forNonError(READY)));
    inOrder.verifyNoMoreInteractions();
  public void serverRespondResetsBackoff() {
  }
    healthImpl.calls.poll().responseObserver.onNext(makeResponse(ServingStatus.SERVING));
      ServerSideCall serverCall = healthImpls[i].calls.peek();
          hasHealthConsumer ? mockHealthListeners[i] : null);
    ServerSideCall serverCall = healthImpl.calls.poll();
      server.shutdownNow();
    verifyNoMoreInteractions(origHelper);
          }
          break;
          .set(SUBCHANNEL_ATTR_KEY, subchannelAttrValue).build();

    deliverSubchannelState(0, ConnectivityStateInfo.forNonError(READY));
  }
  private static class FakeSocketAddress extends SocketAddress {
          eq(ConnectivityStateInfo.forNonError(SHUTDOWN)));
          eq(ConnectivityStateInfo.forNonError(READY)));
    inOrder.verify(getMockListener()).onSubchannelState(
            return origLb;

    inOrder.verify(origLb).acceptResolvedAddresses(result2);
    // subchannels[1] has normal health checking
    assertThat(clock.getPendingTasks()).hasSize(1);
      }
        .setAddresses(resolvedAddressList)
    verify(origLb).shutdown();
    assertThat(subchannel).isSameInstanceAs(subchannels[0]);

    LoadBalancer.Factory hcFactory =
    assertThat(serverCall.cancelled).isFalse();
    verifyNoMoreInteractions(origLb);
import static org.mockito.Mockito.when;
 *     http://www.apache.org/licenses/LICENSE-2.0
            return true;
    verifyNoMoreInteractions(origLb, mockListener);
    inOrder.verify(getMockListener()).onSubchannelState(
      mockHealthListeners[i] = mock(SubchannelStateListener.class);
      createSubchannel(i, Attributes.EMPTY, hasHealthConsumer ? mockHealthListeners[i] : null);
  @Test
    Subchannel subchannel = createSubchannel(0, Attributes.EMPTY, maybeGetMockListener());
      Attributes attrs = Attributes.newBuilder()
        .setAttributes(resolutionAttrs)
    deliverSubchannelState(0, ConnectivityStateInfo.forNonError(IDLE));

      assertThat(subchannel.logs).isEmpty();
    inOrder.verify(getMockListener()).onSubchannelState(
  }
    SubchannelStateListener mockListener = mockStateListeners[0];
            public void cancelled(Context ctx) {
  private LoadBalancer hcLb;
    assertThat(clock.getPendingTasks()).isEmpty();
    hcLb = hcFactory.newLoadBalancer(origHelper);
  }
  public void balancerShutdown() {
        .setAttributes(resolutionAttrs)
    when(backoffPolicy1.nextBackoffNanos()).thenReturn(11L, 21L, 31L);
    // Before and after dual stack
    }
    assertThat(clock.getPendingTasks()).hasSize(1);
      inOrder.verify(mockListener).onSubchannelState(
      final ServerSideCall call = new ServerSideCall(request, responseObserver);
    // A second RPC is started immediately

            "Health-check stream unexpectedly closed with "
        StreamObserver<HealthCheckResponse> responseObserver) {
  private final HealthImpl[] healthImpls = new HealthImpl[NUM_SUBCHANNELS];
  private class FakeHelper extends Helper {
    verifyNoMoreInteractions(origLb);
    assertThat(subchannel.logs).containsExactly(
    InOrder inOrder = inOrder(origLb, mockStateListeners[0], mockHealthListeners[0]);
    SubchannelStateListener mockListener = mockStateListeners[0];
          }


    ResolvedAddresses result2 = ResolvedAddresses.newBuilder()

  @Test
import io.grpc.health.v1.HealthCheckResponse;
    SubchannelStateListener mockHealthListener = mockHealthListeners[0];
  public void serviceConfigDisablesHealthCheckWhenRpcInactive() {
    assertThat(healthImpls[0].calls).hasSize(0);
import static com.google.common.truth.Truth.assertThat;
      if (hasHealthConsumer) {
import static com.google.common.base.Preconditions.checkState;
    // Current retry timer cancelled
        clock.getStopwatchSupplier());
          index = i;
    hcLbEventDelivery.acceptResolvedAddresses(result);
        .setAttributes(resolutionAttrs)
    hcLbEventDelivery.acceptResolvedAddresses(result2);
      assertThat(subchannel.logs).isEmpty();

  }
        .setAddresses(resolvedAddressList)
  private final FakeClock clock = new FakeClock();
  public void serviceConfigChangesServiceNameWhenRpcActive() {
    verify(origLb).acceptResolvedAddresses(result1);
      assertThat(channel.awaitTermination(1, TimeUnit.SECONDS)).isTrue();
        eq(ConnectivityStateInfo.forNonError(READY)));
  @Test
        @Override
        .build();
    inOrder.verifyNoMoreInteractions();
    @Override
  private BackoffPolicy.Provider backoffPolicyProvider;
    // the next backed-off retry.
        inOrder.verify(mockHealthListener).onSubchannelState(
    for (int i = 0; i < NUM_SUBCHANNELS; i++) {
    @Override
    // then closes the stream for this retry
    // It's delivered to origLb, but nothing else happens
      assertThat(healthImpls[i].calls).isEmpty();
    hcLbEventDelivery.acceptResolvedAddresses(result2);
      return name;

      ServerSideCall serverCall = healthImpl.calls.peek();
    verifyNoMoreInteractions(mockStateListeners[0]);
          public LoadBalancer newLoadBalancer(Helper helper) {
    assertThat(clock.getPendingTasks()).isEmpty();

    Attributes resolutionAttrs = attrsWithHealthCheckService("TeeService");
        .setAddresses(resolvedAddressList)
    Attributes resolutionAttrs = attrsWithHealthCheckService("TeeService");
import org.mockito.invocation.InvocationOnMock;
      HealthImpl healthImpl = healthImpls[i];
    assertThat(healthImpl.calls).hasSize(1);
  }
            return HealthCheckingLoadBalancerUtil.newHealthCheckingLoadBalancer(
    // Start Subchannel 1, which will have health check
    verifyNoMoreInteractions(origLb, mockListener, mockHealthListener);
    inOrder.verify(getMockListener()).onSubchannelState(


        .setAttributes(resolutionAttrs)
    healthImpl.calls.peek().responseObserver.onNext(makeResponse(ServingStatus.SERVING));
      eags[i] = eag;
    assertThat(clock.getPendingTasks()).isEmpty();
import org.junit.Before;
        .setAddresses(resolvedAddressList)
      EquivalentAddressGroup eag =


    hcLbEventDelivery.acceptResolvedAddresses(result2);
      return clock.getScheduledExecutorService();
      mock(LoadBalancer.Factory.class, delegatesTo(new LoadBalancer.Factory() {
          .onSubchannelState(eq(ConnectivityStateInfo.forNonError(CONNECTING)));
          logs.add(level + ": " + msg);
    assertThat(unwrap(subchannel)).isSameInstanceAs(subchannels[0]);
import io.grpc.LoadBalancer.ResolvedAddresses;
    verifyNoMoreInteractions(origLb);
    inOrder.verify(getMockListener()).onSubchannelState(
      checkState(index >= 0, "addrs " + args.getAddresses() + " not found");
    // Since health check is disabled, READY state is propagated directly.

        .build();
    // Health check responded
    deliverSubchannelState(0, ConnectivityStateInfo.forNonError(READY));
        new LoadBalancer.Factory() {
        .onSubchannelState(
          }
    verifyRetryAfterNanos(inOrder, getMockListener(), healthImpl, 12);

      inOrder.verify(hasHealthConsumer ? mockHealthListeners[i] : mockStateListeners[i])
        .setAddresses(resolvedAddressList)

        inOrder.verify(mockStateListener).onSubchannelState(
            if (!error.getDescription().equals(expectedMsg)) {
  @Test


    ResolvedAddresses result = ResolvedAddresses.newBuilder()
            }
    public void start(SubchannelStateListener listener) {
    deliverSubchannelState(1, ConnectivityStateInfo.forNonError(READY));
      verifyNoMoreInteractions(mockStateListener);
        }
          eq(ConnectivityStateInfo.forNonError(IDLE)));

    createSubchannel(0, Attributes.EMPTY);
    }
      assertThat(subchannels[i].isShutdown).isTrue();
import static org.mockito.ArgumentMatchers.eq;
  @After
        maybeGetMockListener()));
  private ConnectivityStateInfo unavailableStateWithMsg(final String expectedMsg) {
        .build();
    // State stays in READY, instead of switching to CONNECTING.
        .setAddresses(resolvedAddressList)
    verifyNoMoreInteractions(origLb, mockListener, mockHealthListener);
      deliverSubchannelState(i, ConnectivityStateInfo.forNonError(READY));
    // Server responds this time
      mockStateListeners[i] = mock(SubchannelStateListener.class);
      channels[i] = channel;
      subchannelArgsBuilder.addOption(LoadBalancer.HEALTH_CONSUMER_LISTENER_ARG_KEY, hcListener);
      return eagList;
        }
import io.grpc.ConnectivityStateInfo;
    assertThat(healthImpl.calls).hasSize(1);
        public void shutdown() {
    // then closes the stream
import static io.grpc.ConnectivityState.IDLE;
      return attrs;

        unavailableStateWithMsg(
                }
        eq(ConnectivityStateInfo.forNonError(READY)));
  @SuppressWarnings({"rawtypes", "unchecked"})
  private Subchannel createSubchannel(final int index, final Attributes attrs,
    inOrder.verify(getMockListener()).onSubchannelState(
  }
    @Override
  private Helper wrappedHelper;
    verifyNoMoreInteractions(origLb, mockStateListeners[0], mockStateListeners[1],
          assertThat(subchannel.logs).containsExactly(

        public void log(ChannelLogLevel level, String template, Object... args) {

    assertThat(unwrap(subchannel)).isSameInstanceAs(subchannels[0]);
    inOrder.verify(origLb).acceptResolvedAddresses(result2);
      for (int i = 0; i < NUM_SUBCHANNELS; i++) {
        eq(ConnectivityStateInfo.forNonError(CONNECTING)));
    // whether it's the server library or the service implementation that returned this status.
          return null;
      throw new AssertionError("Should not be called");
        unavailableStateWithMsg(
          @Override
    for (int i = 0; i < NUM_SUBCHANNELS; i++) {

    deliverSubchannelState(0, ConnectivityStateInfo.forNonError(READY));
        public void uncaughtException(Thread t, Throwable e) {

            }
      }).when(origLb).shutdown();
import org.junit.runners.Parameterized;
    }
  }
    // Underlying subchannel is now ready
    }
 * Copyright 2018 The gRPC Authors
    }
    boolean isShutdown;


  }
    ServerSideCall serverCall0 = healthImpls[0].calls.poll();
            wrappedSubchannel.shutdown();
  @Test
    SubchannelStateListener mockHealthListener = mockHealthListeners[0];
  private static class HealthImpl extends HealthGrpc.HealthImplBase {
        "ERROR: Health-check disabled: " + Status.UNIMPLEMENTED,
    private final ChannelLogger logger = new ChannelLogger() {
        .build();

              public void run() {

    for (int i = 0; i < NUM_SUBCHANNELS; i++) {
              unavailableStateWithMsg(
    serverCall.responseObserver.onCompleted();
            }


    ResolvedAddresses result2 = ResolvedAddresses.newBuilder()
    inOrder.verify(backoffPolicyProvider).get();

import static org.mockito.ArgumentMatchers.any;
          @Override

  @Test

              "INFO: READY: health-check responded SERVING");
    inOrder.verify(getMockListener()).onSubchannelState(

  private SubchannelStateListener maybeGetMockListener() {
    // Server closes the stream without responding.  Client in retry backoff
    createSubchannel(0, Attributes.EMPTY);
      verifyNoMoreInteractions(mockHealthListener);
  @Test
    // Health check started on existing Subchannel
        inOrder(mockStateListener, mockHealthListener,
import io.grpc.Channel;
    hcLbEventDelivery.acceptResolvedAddresses(result1);
  private final SubchannelStateListener[] mockStateListeners =
    // which also results in TRANSIENT_FAILURE, with a different description
                  hcLb.shutdown();
    // NameResolver gives an update without service config, thus health check will be disabled
    healthImpl.calls.poll().responseObserver.onError(Status.UNAVAILABLE.asException());
        unavailableStateWithMsg(
    SubchannelStateListener mockListener = mockStateListeners[0];
import static org.mockito.ArgumentMatchers.same;
    inOrder.verify(getMockListener()).onSubchannelState(same(underlyingErrorState));

    @Override
        .build();
    hcLbFactory = new HealthCheckingLoadBalancerFactory(
import io.grpc.health.v1.HealthGrpc;
    verifyNoInteractions(backoffPolicyProvider);
        eq(ConnectivityStateInfo.forNonError(READY)));
import io.grpc.internal.BackoffPolicy;
      this.listener = listener;
              @Override



    }
    Attributes resolutionAttrs = attrsWithHealthCheckService("TeeService");
      inOrder.verify(mockStateListeners[0]).onSubchannelState(
    verifyRetryAfterNanos(inOrder, getMockListener(), healthImpl, 21);
  @Test
    Attributes resolutionAttrs = attrsWithHealthCheckService("TeeService");
    assertThat(clock.getPendingTasks()).isEmpty();
        .setAttributes(resolutionAttrs)
    HealthImpl healthImpl = healthImpls[0];
import static org.mockito.Mockito.inOrder;
          eq(ConnectivityStateInfo.forNonError(READY)));
    if (hasHealthConsumer) {
    // Server closes the health checking RPC without any response
 *
        if (eagLists[i].equals(args.getAddresses())) {
  // Each Channel goes to a different server, so that we can verify the health check activity on
    if (hasHealthConsumer) {
        inOrder.verify(mockStateListeners[i]).onSubchannelState(eq(
            wrappedHelper = helper;
    }
      if (hasHealthConsumer) {
    // Underlying subchannel is now ready
    ResolvedAddresses result2 = ResolvedAddresses.newBuilder()
  public void serviceConfigChangesServiceNameWhenRetryPending() {

    }
      servers[i] = server;
      channel.shutdownNow();
    inOrder.verify(getMockListener()).onSubchannelState(same(underlyingErrorState));
            "Health-check service responded SERVICE_UNKNOWN for 'BarService'"));
          @Override
    inOrder.verify(backoffPolicyProvider).get();
  // Make sure it's the case in the test too.
      assertThat(subchannel.logs).containsExactly(
        eq(ConnectivityStateInfo.forNonError(IDLE)));
    assertThat(impl.calls).hasSize(1);



    assertThat(healthImpl.calls).hasSize(1);
    deliverSubchannelState(0, ConnectivityStateInfo.forNonError(READY));

                + Status.CANCELLED + " for 'TeeService'"));
      this.name = name;
import static com.google.common.base.Preconditions.checkNotNull;
        }
  }
    Attributes resolutionAttrs = attrsWithHealthCheckService("TeeService");
        .setAttributes(resolutionAttrs)
    serverCall = healthImpl.calls.poll();
    assertThat(healthImpl.calls).hasSize(1);


import io.grpc.LoadBalancer.SubchannelPicker;
            eq(ConnectivityStateInfo.forTransientFailure(Status.UNAVAILABLE)));
    inOrder.verify(getMockListener()).onSubchannelState(
    verify(origLb).acceptResolvedAddresses(result1);
    Attributes resolutionAttrs = attrsWithHealthCheckService("TeeService");


          InProcessChannelBuilder.forName("health-check-test-" + i).directExecutor().build();
      this.attrs = args.getAttributes();
    assertThat(impl.calls).isEmpty();
              @Override
    Attributes resolutionAttrs = attrsWithHealthCheckService("BarService");
    assertThat(healthImpl.calls).hasSize(1);
      SubchannelStateListener mockStateListener = mockStateListeners[i];
    InOrder inOrder = inOrder(mockListener, mockHealthListener, backoffPolicyProvider,
    InOrder inOrder = inOrder(origLb, mockStateListeners[0], mockHealthListeners[0]);
    // All scheduled tasks have been accounted for
    inOrder.verify(hasHealthConsumer ? mockHealthListeners[1] : mockStateListeners[1])
    verifyNoMoreInteractions(origLb, getMockListener(), backoffPolicyProvider, backoffPolicy1);
      calls.add(call);

        inOrder.verify(mockHealthListener).onSubchannelState(
    // Health check now works as normal
    }
        eq(ConnectivityStateInfo.forNonError(CONNECTING)));
      }
        ConnectivityStateInfo.forTransientFailure(
              return false;
        .build();
import org.mockito.InOrder;
      Context.current().addListener(
    // with the new service name
import java.util.List;
      }
    }
      // No more health check call is made or scheduled
    }
    // In reality UNIMPLEMENTED is generated by GRPC server library, but the client can't tell
    assertThat(unwrap(subchannel)).isSameInstanceAs(subchannels[0]);
import org.mockito.junit.MockitoRule;
      assertThat(unwrap(wrappedSubchannels[i])).isSameInstanceAs(subchannels[i]);
    for (int i = NUM_SUBCHANNELS - 1; i >= 0; i--) {

        eq(ConnectivityStateInfo.forNonError(READY)));
    }
/*
import io.grpc.Context.CancellationListener;
    HealthImpl healthImpl = healthImpls[0];
  }
  }
    assertThat(healthImpl.calls).hasSize(1);
        .setAttributes(Attributes.EMPTY)
    healthImpl.calls.poll().responseObserver.onError(Status.CANCELLED.asException());
      SubchannelStateListener mockHealthListener = mockHealthListeners[i];
    inOrder.verify(getMockListener()).onSubchannelState(
    public void requestConnection() {
          eq(ConnectivityStateInfo.forTransientFailure(Status.UNAVAILABLE)));
    ResolvedAddresses result = ResolvedAddresses.newBuilder()
    assertThat(serverCall.request).isEqualTo(makeRequest("FooService"));
    public void shutdown() {
    return createSubchannel(index, attrs, null);
  private List<EquivalentAddressGroup> resolvedAddressList;
    final HealthCheckRequest request;
      assertThat(createArgsCaptor.getValue().getAddresses()).isEqualTo(eagLists[i]);
    // with the new service name
    if (hasHealthConsumer) {

    hcLbEventDelivery.acceptResolvedAddresses(result1);
      wrappedSubchannels[i] = createSubchannel(i, attrs,
  @Test


      this.request = request;
    assertThat(healthImpls[1].calls).hasSize(1);
    assertThat(ServiceConfigUtil.getHealthCheckedServiceName(hcConfig)).isNull();
    hcLbEventDelivery.acceptResolvedAddresses(result2);
  }
      assertThat(healthImpl.calls).hasSize(1);
import org.mockito.ArgumentCaptor;
      verifyNoMoreInteractions(mockStateListener);
    }
    // Verify that HC works
      if (hasHealthConsumer) {
    inOrder.verify(origLb).acceptResolvedAddresses(result1);
    for (int i = 0; i < NUM_SUBCHANNELS; i++) {
        eq(ConnectivityStateInfo.forNonError(CONNECTING)));
    inOrder.verify(getMockListener()).onSubchannelState(
    ResolvedAddresses result1 = ResolvedAddresses.newBuilder()
import java.util.Queue;

  }
    FakeSubchannel(int index, CreateSubchannelArgs args, Channel channel) {
    // State stays in READY, instead of switching to CONNECTING.
  private final SubchannelStateListener[] mockHealthListeners =
        public void handleNameResolutionError(Status error) {
    verify(origLb).acceptResolvedAddresses(result);
        .build();
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
    assertThat(unwrap(subchannel)).isSameInstanceAs(subchannels[0]);

    // Underlying subchannel is not READY initially
    HashMap<String, Object> hcConfig = new HashMap<>();
      isShutdown = true;
    SubchannelStateListener mockListener = mockStateListeners[0];
        "INFO: READY (no health-check)").inOrder();
      deliverSubchannelState(index, ConnectivityStateInfo.forNonError(SHUTDOWN));
    }
 * you may not use this file except in compliance with the License.
        @Override
            checkState(wrappedHelper == null, "LoadBalancer already created");
            eq(ConnectivityStateInfo.forNonError(CONNECTING)));
      assertThat(serverCalls[i].cancelled).isTrue();
              call.cancelled = true;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

    final List<EquivalentAddressGroup> eagList;
  @Captor

 * See the License for the specific language governing permissions and
    deliverSubchannelState(0, ConnectivityStateInfo.forNonError(READY));
    public Attributes getAttributes() {
  @SuppressWarnings("unchecked")
    // NameResolver gives an update without service config, thus health check will be disabled
      return channel;
    public List<EquivalentAddressGroup> getAllAddresses() {
      FakeSubchannel subchannel = subchannels[i];
    assertThat(clock.getPendingTasks()).hasSize(1);

  public void serviceConfigDisablesHealthCheckWhenRetryPending() {
          subchannels[index].listener.onSubchannelState(newState);
    for (Server server : servers) {

    assertThat(serverCall.request).isEqualTo(makeRequest("TeeService"));

  }

      verify(mockStateListener).onSubchannelState(
  }
          @Override
      });
        eq(ConnectivityStateInfo.forNonError(CONNECTING)));
      throw new AssertionError("Should not be called");
  }

    subchannel.logs.clear();
 * limitations under the License.

    assertThat(impl.calls).isEmpty();
        .onSubchannelState(eq(ConnectivityStateInfo.forNonError(CONNECTING)));
    FakeSubchannel subchannel = unwrap(createSubchannel(0, Attributes.EMPTY,
  private Subchannel createSubchannel(final int index, final Attributes attrs) {
    return Attributes.newBuilder()
    // A second RPC is started immediately
      ManagedChannel channel =
import io.grpc.Context;
        eq(ConnectivityStateInfo.forNonError(CONNECTING)));
    Subchannel subchannel = createSubchannel(0, Attributes.EMPTY, maybeGetMockListener());
      HealthImpl healthImpl = new HealthImpl();
    }
        boolean shutdown;

        .onSubchannelState(unavailableStateWithMsg(
      assertThat(healthImpls[i].calls).hasSize(1);
    inOrder.verify(origLb).acceptResolvedAddresses(result2);

    public SynchronizationContext getSynchronizationContext() {
      this.index = index;
    when(backoffPolicy2.nextBackoffNanos()).thenReturn(12L, 22L, 32L);
      SubchannelStateListener mockListener = mockStateListeners[i];
          }
      return this;

    for (ManagedChannel channel : channels) {
        }
            eq(ConnectivityStateInfo.forNonError(IDLE)));


import io.grpc.health.v1.HealthCheckResponse.ServingStatus;
    Subchannel subchannel = createSubchannel(0, Attributes.EMPTY, maybeGetMockListener());
      List<EquivalentAddressGroup> eagList = Arrays.asList(eag);
  private LoadBalancer origLb;
    return hasHealthConsumer ? mockHealthListeners[0] : mockStateListeners[0];

                + Status.CANCELLED + " for 'TeeService'"));
      }
      new SubchannelStateListener[NUM_SUBCHANNELS];


      deliverSubchannelState(i, ConnectivityStateInfo.forTransientFailure(Status.UNAVAILABLE));
    hcLbEventDelivery.acceptResolvedAddresses(result);
        if (servingStatus == ServingStatus.SERVING) {
      syncContext.execute(new Runnable() {

    }
    boolean checkCalled;
  @Mock
    // hcLb and wrappedHelper are already set in setUp().  For this special test case, we
        .setAttributes(Attributes.EMPTY)

  // In reality wrappedHelper.createSubchannel() is always called from syncContext.
    InOrder inOrder =

    // Concluded CONNECTING state
    ResolvedAddresses result2 = ResolvedAddresses.newBuilder()
    public void check(HealthCheckRequest request,


    inOrder.verify(origLb).acceptResolvedAddresses(result1);
            }
    }
    // Server closes the health checking RPC without any response
      }
import io.grpc.EquivalentAddressGroup;
    hcLbEventDelivery.acceptResolvedAddresses(result2);
    verifyNoMoreInteractions(origLb);


import static org.mockito.Mockito.verifyNoInteractions;
      long nanos) {
    Subchannel subchannel = createSubchannel(0, Attributes.EMPTY, maybeGetMockListener());
               new ServingStatus[] {
    verify(origLb).acceptResolvedAddresses(result1);
        @Override
    @Override
  }
  private class FakeSubchannel extends Subchannel {
    assertThat(clock.getPendingTasks()).hasSize(1);
    // Re-connecting on a Subchannel will reset the "disabled" flag.

      inOrder.verify(mockStateListeners[0]).onSubchannelState(
  private void verifyRetryAfterNanos(
    InOrder inOrder = inOrder(origLb, mockStateListeners[0], mockHealthListener);
          hasHealthConsumer ? mockHealthListeners[i] : null);

        eq(ConnectivityStateInfo.forNonError(READY)));
    }
    healthImpl.calls.poll().responseObserver.onCompleted();
  }
        ConnectivityStateInfo.forTransientFailure(

    }
    inOrder.verify(origLb).acceptResolvedAddresses(result2);
          }
import org.junit.runner.RunWith;
import static org.mockito.Mockito.verifyNoMoreInteractions;
    verifyNoMoreInteractions(origLb);
        }
    deliverSubchannelState(0, underlyingErrorState);
    inOrder.verify(getMockListener()).onSubchannelState(
        .setAddresses(resolvedAddressList)
    hcLbEventDelivery.acceptResolvedAddresses(result1);
                  "Health-check service responded " + servingStatus + " for 'FooService'"));
        .setAddresses(resolvedAddressList)
      healthImpls[i] = healthImpl;
    assertThat(healthImpl.calls).hasSize(1);

    // Service config returns with the same health check name.

    CreateSubchannelArgs.Builder subchannelArgsBuilder = CreateSubchannelArgs.newBuilder()

        }
  private void deliverSubchannelState(final int index, final ConnectivityStateInfo newState) {
    SubchannelStateListener mockStateListener = mockStateListeners[0];
    resolutionAttrs = attrsWithHealthCheckService("FooService");

      InOrder inOrder, SubchannelStateListener listener, HealthImpl impl,
    inOrder.verify(hasHealthConsumer ? mockHealthListeners[0] : mockStateListeners[0])
    inOrder.verify(hasHealthConsumer ? mockHealthListeners[0] : mockStateListeners[0])
      wrappedSubchannels[i] = subchannel;
    SubchannelStateListener mockHealthListener = mockHealthListeners[0];
    if (hasHealthConsumer) {
    hcLbEventDelivery.shutdown();
    Attributes resolutionAttrs = attrsWithHealthCheckService("FooService");
import org.mockito.junit.MockitoJUnit;

    resolvedAddressList = Arrays.asList(eags);
    inOrder.verify(getMockListener()).onSubchannelState(
    subchannels[0].logs.clear();
    hcLbEventDelivery.acceptResolvedAddresses(result1);

        @Override
    inOrder.verifyNoMoreInteractions();
        .setAddresses(resolvedAddressList)

    // Make sure all calls into the hcLb is from the syncContext
          eq(ConnectivityStateInfo.forNonError(IDLE)));
    // No service config, thus no health check.

        new org.hamcrest.BaseMatcher<ConnectivityStateInfo>() {
    // No retry was attempted
        });

    assertThat(ServiceConfigUtil.getHealthCheckedServiceName(null)).isNull();
  public void serviceConfigDisablesHealthCheckWhenRpcActive() {
            if (!error.getCode().equals(Status.Code.UNAVAILABLE)) {
    // NameResolver gives an update without service config, thus health check will be disabled
import java.util.ArrayList;
      assertThat(healthImpl.calls).hasSize(1);

      deliverSubchannelState(i, ConnectivityStateInfo.forNonError(READY));
    verifyNoMoreInteractions(origLb);
          for (int i = 0; i < NUM_SUBCHANNELS; i++) {
    hcLbEventDelivery.acceptResolvedAddresses(result1);
        }));

    inOrder.verifyNoMoreInteractions();
        .setAttributes(Attributes.EMPTY)
          eq(ConnectivityStateInfo.forNonError(READY)));
          new CancellationListener() {
    // New backoff policy is used
          Subchannel s = wrappedHelper.createSubchannel(subchannelArgsBuilder.build());
      for (ServingStatus servingStatus :
  public static Iterable<Object[]> data() {
                 ServingStatus.SERVING, ServingStatus.NOT_SERVING, ServingStatus.SERVING}) {
    wrappedHelper = null;
    ResolvedAddresses result = ResolvedAddresses.newBuilder()
    deliverSubchannelState(0, ConnectivityStateInfo.forNonError(READY));
    inOrder.verify(backoffPolicy1).nextBackoffNanos();
    hcLb = hcLbFactory.newLoadBalancer(origHelper);
  private BackoffPolicy backoffPolicy1;
    // faked.  Force closing for clean up.
          .addService(healthImpl).directExecutor().build().start();
    ConnectivityStateInfo underlyingErrorState =
    healthImpl.calls.poll().responseObserver.onCompleted();
    @Override
            eq(ConnectivityStateInfo.forNonError(READY)));
        .setAttributes(resolutionAttrs)
    @Override
import io.grpc.ChannelLogger;
    assertThat(healthImpl.calls).isEmpty();
    assertThat(healthImpl.calls).hasSize(1);
    verifyNoMoreInteractions(origLb);
    assertThat(healthImpls[0].calls).isEmpty();
    // Underlying subchannel is not READY initially
import io.grpc.LoadBalancer.Subchannel;
  @Mock
      verifyNoMoreInteractions(mockStateListener, mockHealthListener);


  @Test
  }
    }
              return false;

            if (!(item instanceof ConnectivityStateInfo)) {

    healthImpl.calls.poll().responseObserver.onError(Status.UNAVAILABLE.asException());
          s.start(mockStateListeners[index]);

package io.grpc.protobuf.services;
import java.util.ArrayDeque;

    assertThat(ServiceConfigUtil.getHealthCheckedServiceName(hcConfig))
    }
        .setAttributes(resolutionAttrs)
    inOrder.verify(getMockListener()).onSubchannelState(
    ResolvedAddresses result = ResolvedAddresses.newBuilder()
    // Health-check streams are usually not closed in the tests because onSubchannelState() is
      if (hasHealthConsumer) {
    assertThat(unwrap(subchannel)).isSameInstanceAs(subchannels[0]);
    assertThat(healthImpl.calls).isEmpty();
    ResolvedAddresses result = ResolvedAddresses.newBuilder()
    @Override
                origLbFactory, helper);
    // Shut down the balancer
              public void run() {
  }
      // Not starting health check until underlying Subchannel is READY
      checkState(subchannels[index] == null, "subchannels[" + index + "] already created");



        public Status acceptResolvedAddresses(final ResolvedAddresses resolvedAddresses) {
    assertThat(serverCall.cancelled).isTrue();
    HashMap<String, Object> hcConfig = new HashMap<>();
    // subchannels[0] gets UNIMPLEMENTED for health checking, which will disable health
        } else {

    deliverSubchannelState(0, ConnectivityStateInfo.forNonError(READY));
    }
    deliverSubchannelState(0, underlyingErrorState);

      Attributes.Key.create("subchannel-attr-for-test");
        });
      InOrder inOrder = inOrder(mockStateListener, mockHealthListener);
      checkCalled = true;
