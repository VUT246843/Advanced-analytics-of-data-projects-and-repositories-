            + " connecting_and_lb_delay=[0-9]+ns, was_still_waiting]");
    return new TransportProvider() {
    assertThat(insight.toString())

import io.grpc.LoadBalancer.PickSubchannelArgs;
    assertEquals(Status.Code.UNAVAILABLE, statusCaptor.getValue().getCode());
            any(MethodDescriptor.class), any(Metadata.class), any(CallOptions.class),
    // Wait-for-ready streams
      }
    inOrder.verifyNoMoreInteractions();
  @Test public void assignTransportThenShutdownThenNewStream() {
 * Copyright 2015 The gRPC Authors
import io.grpc.LoadBalancer.SubchannelPicker;
  public void reprocess_newStreamRacesWithReprocess() throws Exception {
            any(MethodDescriptor.class), any(Metadata.class), any(CallOptions.class),
    InOrder inOrder = inOrder(picker);
    verify(picker2, timeout(5000)).pickSubchannel(argThat(args2));
    verify(mockInternalSubchannel).obtainActiveTransport();
    // Create the second stream
        .thenReturn(PickResult.withSubchannel(mockSubchannel));
  @Test public void newStreamThenShutdownTransportThenCancelStream() {
    SubchannelPicker picker = mock(SubchannelPicker.class);
    Thread sideThread = new Thread("sideThread") {
    verify(picker, timeout(5000)).pickSubchannel(argThat(args));
  private static final ClientStreamTracer[] tracers = new ClientStreamTracer[] {
import io.grpc.IntegerMarshaller;
    inOrder.verifyNoMoreInteractions();

        return PickResult.withError(Status.UNAVAILABLE.withDescription("expected"));
    verify(transportListener).transportInUse(false);
  }
    CallOptions failFastCallOptions = CallOptions.DEFAULT.withOption(SHARD_ID, 1);
        same(method), same(headers), same(callOptions),
        eq(SimpleDisconnectError.SUBCHANNEL_SHUTDOWN));
    verify(transportListener).transportTerminated();
    assertEquals(0, delayedTransport.getPendingStreamsCount());
          // Will call pickSubchannel and wait on barrier
    verify(picker).pickSubchannel(argThat(args));
      };
    // necessary during shut down to guarantee that when DelayedClientTransport terminates, all
    assertFalse(delayedTransport.hasPendingStreams());
    InsightBuilder insight = new InsightBuilder();
    when(mockRealTransport.newStream(
    AbstractSubchannel subchannel1 = mock(AbstractSubchannel.class);
    inOrder.verify(mockRealStream).setAuthority("authority-override-hostname-from-lb");
        any(Status.class), any(RpcProgress.class), any(Metadata.class));
    SubchannelPicker picker = mock(SubchannelPicker.class);
    verify(picker, times(2)).pickSubchannel(argThat(args));
    when(mockRealTransport2.newStream(
    // but incrementing the picker version.
    fakeExecutor.runDueTasks();
    ClientStream stream = delayedTransport.newStream(
          delayedTransport.newStream(method, headers, callOptions, tracers);
    verify(tracer).addOptionalLabel("routed", "perfectly");
        method, headers, callOptions, tracers);
        .thenReturn(mockRealStream2);
        waitForReadyCallOptions);
  @Mock private TransportProvider mockInternalSubchannel;

        // Act like IDLE LB
    verify(streamListener).closed(
        return transport;
        "authority-override-hostname-from-lb");
  }
    doAnswer(new Answer<PickResult>() {
    DelayedStream ff3 = (DelayedStream) delayedTransport.newStream(

      @Override public PickResult pickSubchannel(PickSubchannelArgs args) {

            } catch (Exception e) {

    when(mockInternalSubchannel.obtainActiveTransport()).thenReturn(mockRealTransport);
    delayedTransport.reprocess(mockPicker);

        delayedTransport.reprocess(null);
        method, headers, failFastCallOptions, tracers);
    assertTrue(stream instanceof DelayedStream);
import org.junit.Before;
    fakeExecutor.runDueTasks();
import java.util.concurrent.atomic.AtomicBoolean;
  private final DelayedClientTransport delayedTransport = new DelayedClientTransport(
        method, new Metadata(), CallOptions.DEFAULT, tracers);
import org.mockito.stubbing.Answer;

        ArgumentMatchers.<ClientStreamTracer[]>any());
    final CyclicBarrier barrier = new CyclicBarrier(2);
    verify(mockRealStream).start(any(ClientStreamListener.class));
            + "Last Pick Failure=Status\\{code=PERMISSION_DENIED, description=null, cause=null\\},"
        .thenReturn(mockRealStream);
    SubchannelPicker picker = new SubchannelPicker() {
  @Test
    PickSubchannelArgsMatcher ff4args = new PickSubchannelArgsMatcher(method2, headers2,
    verify(transportListener).transportTerminated();
    assertFalse("sideThread2 should've exited", sideThread2.isAlive());

    verify(mockRealTransport).newStream(

    delayedTransport.shutdownNow(Status.UNAVAILABLE);
    delayedTransport.reprocess(picker);
        PickResult.withSubchannel(subchannel2),  // wfr4
    stream.cancel(Status.CANCELLED);
    stream.start(streamListener);
  }
    delayedTransport.reprocess(picker2);
    delayedTransport.shutdown(SHUTDOWN_STATUS);
import static org.junit.Assert.assertNull;
    stream.start(streamListener);
    ff1.start(mock(ClientStreamListener.class));
    AbstractSubchannel subchannel = mock(AbstractSubchannel.class);
        .closed(statusCaptor.capture(), eq(RpcProgress.REFUSED), any(Metadata.class));
    verify(mockRealStream).start(same(streamListener));
        method, new Metadata(), CallOptions.DEFAULT, tracers);
    inOrder.verify(picker).pickSubchannel(argThat(ff1args));
    delayedTransport.reprocess(picker);
    verify(transportListener).transportShutdown(same(SHUTDOWN_STATUS),
 */
  }
        .thenReturn(mockRealStream);
    // The second stream should see the new picker
    assertEquals(0, delayedTransport.getPendingStreamsCount());
    assertTrue(stream instanceof FailingClientStream);
        PickResult.withSubchannel(subchannel2),  // ff4
    // Because there is no pending stream yet, it will do nothing but save the picker.
    ClientStream stream = delayedTransport.newStream(
    // Since no more streams are pending, delayed transport is now terminated
          }
    PickResult pickResult = PickResult.withSubchannel(
  public final MockitoRule mocks = MockitoJUnit.rule();
  private static final Status SHUTDOWN_STATUS =
import static org.junit.Assert.assertSame;
    DelayedStream wfr4 = (DelayedStream) delayedTransport.newStream(
        .matches("\\[wait_for_ready, "
    verify(mockRealTransport, never()).newStream(
    delayedTransport.shutdown(SHUTDOWN_STATUS);
          .build();
import static org.mockito.Mockito.times;
        .thenReturn(PickResult.withNoResult());
    assertEquals(0, fakeExecutor.numPendingTasks());
    delayedTransport.reprocess(picker);

    wfr3Executor.runDueTasks();
        PickResult.withSubchannel(subchannel1),    // ff1: proceed
            @Override
            ArgumentMatchers.<ClientStreamTracer[]>any()))
import static io.grpc.PickSubchannelArgsMatcher.eqPickSubchannelArgs;
    delayedTransport.reprocess(picker);
    stream.start(streamListener);
    };
            ArgumentMatchers.<ClientStreamTracer[]>any()))
    verify(transportListener, never()).transportInUse(false);
    barrier.reset();
  }
 * Unit tests for {@link DelayedClientTransport}.
    // Now let the stuck newStream() through
    stream.start(streamListener);
import org.junit.Test;
    DelayedStream wfr3 = (DelayedStream) delayedTransport.newStream(
public class DelayedClientTransportTest {
    stream.start(streamListener);
        method, headers, callOptions.withWaitForReady(), tracers);
    verifyNoMoreInteractions(picker);
    DelayedStream delayedStream = (DelayedStream) delayedTransport.newStream(
    verifyNoMoreInteractions(transportListener);

  public void reprocess_NoPendingStream() {
    assertEquals(1, delayedTransport.getPendingStreamsCount());
          }));
    assertEquals(1, delayedTransport.getPendingStreamsCount());
    when(picker.pickSubchannel(any(PickSubchannelArgs.class))).thenReturn(
    assertSame(mockRealStream2, wfr2.getRealStream());
    ClientStream stream = delayedTransport.newStream(
        }

        failFastCallOptions);

    delayedTransport.reprocess(picker);
    sideThread2.join(5000);
    verify(mockRealTransport).newStream(
    inOrder.verify(picker).pickSubchannel(argThat(wfr4args));
    verify(streamListener).closed(
    verify(mockRealStream).halfClose();
        // Assume entering idle mode raced with the pick
import static org.mockito.Mockito.verify;
    assertSame(mockRealStream2, ff4.getRealStream());
    assertSame(Status.UNAVAILABLE, ((FailingClientStream) ff2.getRealStream()).getError());
    // Must be set before start(), and may be overwritten
            same(method2), same(headers2), same(callOptions2),

      new ClientStreamTracer() {}
import io.grpc.internal.ClientStreamListener.RpcProgress;
 * you may not use this file except in compliance with the License.
  }
    listenerCaptor.getValue().onReady();
        eq(SimpleDisconnectError.SUBCHANNEL_SHUTDOWN));
    assertSame(mockRealStream, ff1.getRealStream());
  @Test public void reprocessSemantics() {
    verify(transportListener).transportTerminated();
    delayedTransport.reprocess(mockPicker);
    ff1.halfClose();
 *
  private final CallOptions callOptions2 = CallOptions.DEFAULT.withAuthority("dummy_value2");
@RunWith(JUnit4.class)
        method, headers, failFastCallOptions, tracers);
    delayedTransport.shutdown(SHUTDOWN_STATUS);
    SubchannelPicker picker = mock(SubchannelPicker.class);
        any(MethodDescriptor.class), any(Metadata.class), any(CallOptions.class),
    verify(mockRealStream).start(listenerCaptor.capture());
    when(picker.pickSubchannel(any(PickSubchannelArgs.class))).thenReturn(
        public PickResult answer(InvocationOnMock invocation) throws Throwable {
  }
import static org.junit.Assert.assertEquals;

    assertThat(insight.toString())
import static org.mockito.Mockito.mock;
    barrier.await(5, TimeUnit.SECONDS);
    nextPickShouldWait.set(true);
        eq(SimpleDisconnectError.SUBCHANNEL_SHUTDOWN));
        }
  private final MethodDescriptor<String, Integer> method2 =
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
    delayedTransport.reprocess(picker);

    inOrder.verify(mockRealStream).start(any(ClientStreamListener.class));
    inOrder.verify(picker).pickSubchannel(argThat(wfr1args));
    verify(transportListener).transportShutdown(same(SHUTDOWN_STATUS),
    PickSubchannelArgsMatcher wfr3args = new PickSubchannelArgsMatcher(method, headers,
import org.mockito.junit.MockitoJUnit;
            public void uncaughtException(Thread t, Throwable e) {
      Status.UNAVAILABLE.withDescription("shutdown called");
import org.junit.Rule;
    sideThread2.start();
        statusCaptor.capture(), any(RpcProgress.class), any(Metadata.class));
    stream.start(streamListener);
    assertEquals(Status.Code.UNAVAILABLE, statusCaptor.getValue().getCode());
    ClientStream stream = delayedTransport.newStream(
 * Licensed under the Apache License, Version 2.0 (the "License");

    verify(mockRealTransport).newStream(
    verify(transportListener).transportTerminated();
    delayedTransport.reprocess(mockPicker);
    // Second reprocess(). All existing streams will proceed.
    fakeExecutor.runDueTasks();
    when(subchannel1.getInternalSubchannel()).thenReturn(newTransportProvider(mockRealTransport));
        PickResult.withError(Status.UNAVAILABLE),  // ff2: fail
        args.getPickDetailsConsumer().addOptionalLabel("routed", "perfectly");

    FakeClock wfr3Executor = new FakeClock();
import org.junit.runners.JUnit4;
        failFastCallOptions);
  public void newStream_racesWithReprocessIdleMode() throws Exception {

        PickResult.withNoResult(),                 // ff4: stay
    SubchannelPicker picker = mock(SubchannelPicker.class);
  @Rule
    delayedTransport.shutdownNow(Status.UNAVAILABLE);
import io.grpc.Metadata;
    delayedTransport.start(transportListener);
    stream.setAuthority("authority-override-from-calloptions");

  }
    // New streams will use the last picker
    inOrder.verify(picker).pickSubchannel(argThat(wfr2args));
    // streams are now owned by a real transport (which should prevent the Channel from
    assertTrue(delayedTransport.hasPendingStreams());
    assertFalse(delayedTransport.hasPendingStreams());

          .setFullMethodName("service/method")
    inOrder.verify(picker).pickSubchannel(argThat(wfr4args));  // wfr4
  @Test public void streamStartThenAssignTransport() {
    assertEquals(8, delayedTransport.getPendingStreamsCount());
    verifyNoMoreInteractions(mockRealStream);
        method, headers, callOptions, tracers);
        statusCaptor.capture(), any(RpcProgress.class), any(Metadata.class));
 * You may obtain a copy of the License at

    when(picker.pickSubchannel(any(PickSubchannelArgs.class))).thenReturn(pickResult);
            }
  }
    inOrder.verify(picker).pickSubchannel(argThat(wfr3args));  // wfr3
    verifyNoMoreInteractions(picker);
    verify(transportListener).transportShutdown(any(Status.class),
    assertEquals(0, delayedTransport.getPendingStreamsCount());
  public void reprocess_authorityOverrideFromLb() {

            ArgumentMatchers.<ClientStreamTracer[]>any()))
import static org.mockito.Mockito.doAnswer;
  private static final CallOptions.Key<Integer> SHARD_ID
    });
  @Test
    when(subchannel2.getInternalSubchannel()).thenReturn(newTransportProvider(mockRealTransport2));
              return PickResult.withNoResult();
    // The pending first stream uses the new picker


  }
    assertEquals(0, delayedTransport.getPendingStreamsCount());
    fakeExecutor.runDueTasks();
    // Wrapping up
    wfr3.start(mock(ClientStreamListener.class));
  }
  }
  }
  }
        same(method), same(headers), any(CallOptions.class),
    AbstractSubchannel subchannel = mock(AbstractSubchannel.class);
    delayedTransport.shutdown(SHUTDOWN_STATUS);

 * limitations under the License.
    verify(picker, never()).pickSubchannel(any(PickSubchannelArgs.class));

    assertEquals(1, delayedTransport.getPendingStreamsCount());
  @Test public void shutdownThenNewStream() {
  @Test
    verify(picker, timeout(5000)).pickSubchannel(argThat(args2));
    when(mockRealTransport.newStream(
import java.util.concurrent.CyclicBarrier;
    inOrder.verifyNoMoreInteractions();
    // Now let the second stream finish creation
    verify(mockRealStream, times(1)).halfClose(); // 1 for ff1
  }
  private final MethodDescriptor<String, Integer> method =
    verify(streamListener).closed(
    assertNull(wfr5.getRealStream());
  @Test public void newStreamThenShutdownTransportThenAssignTransport() {
        PickResult.withSubchannel(subchannel3),    // ff3: stay
    PickSubchannelArgsMatcher wfr1args = new PickSubchannelArgsMatcher(method, headers,
  public void newStream_authorityOverrideFromLb() {
    when(picker.pickSubchannel(any(PickSubchannelArgs.class)))
    // The second stream will see the first picker

        method, new Metadata(), CallOptions.DEFAULT, tracers);

  }

    stream = delayedTransport.newStream(
        }

 */

  }
    stream.start(streamListener);
    ClientStream stream = delayedTransport.newStream(
    assertEquals(Status.Code.UNAVAILABLE, statusCaptor.getValue().getCode());
    ClientStream stream = delayedTransport.newStream(
        method, headers, callOptions.withWaitForReady(), tracers);
    };
        PickResult.withSubchannel(subchannel));
    verifyNoMoreInteractions(streamListener);
import io.grpc.MethodDescriptor.MethodType;
    verifyNoMoreInteractions(mockRealStream);

import static org.mockito.ArgumentMatchers.argThat;
import org.mockito.ArgumentCaptor;
        statusCaptor.capture(), any(RpcProgress.class), any(Metadata.class));
        method, headers, waitForReadyCallOptions, tracers);
      public ClientTransport obtainActiveTransport() {

    stream.start(streamListener);
  };
    // ... and will proceed if a real transport is available
    ClientStream stream = delayedTransport.newStream(
    PickSubchannelArgsMatcher wfr2args = new PickSubchannelArgsMatcher(method2, headers2,
  @Mock private SubchannelPicker mockPicker;
    ClientStream stream = delayedTransport.newStream(
    verifyNoMoreInteractions(mockRealStream);
        method, headers, callOptions, tracers);
        method2, headers2, failFastCallOptions, tracers);
    verify(transportListener).transportShutdown(same(SHUTDOWN_STATUS),
        method2, headers2, waitForReadyCallOptions, tracers);
    verifyNoMoreInteractions(streamListener);
import static org.mockito.ArgumentMatchers.same;
  }
            }
        eq(SimpleDisconnectError.SUBCHANNEL_SHUTDOWN));
              e.printStackTrace();
    verify(picker, times(2)).pickSubchannel(argThat(args));
    // If there is an executor in the CallOptions, it will be used to create the real stream.
  @After public void noMorePendingTasks() {
  @Mock private ClientStream mockRealStream;
    verify(mockRealTransport2).newStream(
        // For the wait-for-ready streams
    // Now use a different picker
        PickResult.withSubchannel(subchannel1),  // wfr3
    delayedTransport.reprocess(picker);
 *

        eq(SimpleDisconnectError.SUBCHANNEL_SHUTDOWN));
        method, headers, callOptions, tracers);
    verify(transportListener).transportTerminated();
    verifyNoMoreInteractions(transportListener);

 * See the License for the specific language governing permissions and

        PickResult.withSubchannel(subchannel1),  // ff3
    when(mockRealTransport.newStream(
    picker = mock(SubchannelPicker.class);
    DelayedStream wfr5 = (DelayedStream) delayedTransport.newStream(
    fakeExecutor.runDueTasks();
  @Mock private ManagedClientTransport.Listener transportListener;

  public void reprocess_addOptionalLabelCallsTracer() throws Exception {
    verify(picker).pickSubchannel(argThat(args2));
    PickSubchannelArgsMatcher ff3args = new PickSubchannelArgsMatcher(method, headers,
    InOrder inOrder = inOrder(mockRealStream);
    when(picker.pickSubchannel(any(PickSubchannelArgs.class))).thenReturn(
    // Stream is still buffered
        method, headers, callOptions, new ClientStreamTracer[] {tracer});
    when(mockSubchannel.getInternalSubchannel()).thenReturn(mockInternalSubchannel);

import static org.mockito.Mockito.inOrder;
          .setType(MethodType.UNKNOWN)
    delayedTransport.newStream(method, headers, callOptions, tracers);
      method.toBuilder().setFullMethodName("service/method").build();
    // ff1 and wfr1 went through
    PickSubchannelArgsMatcher args = new PickSubchannelArgsMatcher(method, headers, callOptions);
    // Though picker was not originally used, it will be saved and serve future streams.
import io.grpc.ClientStreamTracer;
    verify(transportListener, never()).transportTerminated();
  @Test public void shutdownNowThenNewStream() {
      };
    verify(transportListener).transportTerminated();
    assertSame(mockRealStream, ff3.getRealStream());

    InOrder inOrder = inOrder(mockRealStream);
  public void pendingStream_appendTimeoutInsight_waitForReady_withLastPickFailure() {
    assertEquals(0, fakeExecutor.numPendingTasks());
    verify(transportListener).transportShutdown(any(Status.class),
        failFastCallOptions);
    verify(transportListener).transportShutdown(same(SHUTDOWN_STATUS),
            try {
    // wfr5 will stop delayed transport from terminating
    assertEquals(0, fakeExecutor.numPendingTasks());
  @Captor private ArgumentCaptor<ClientStreamListener> listenerCaptor;
        @Override
    inOrder.verify(picker).pickSubchannel(argThat(ff2args));
  @Test public void transportTerminatedThenAssignTransport() {
    AbstractSubchannel subchannel2 = mock(AbstractSubchannel.class);
    inOrder.verify(picker).pickSubchannel(
    delayedTransport.shutdown(SHUTDOWN_STATUS);
import static org.mockito.Mockito.verifyNoMoreInteractions;
    delayedTransport.reprocess(new SubchannelPicker() {
          .setResponseMarshaller(new IntegerMarshaller())
        method, new Metadata(), CallOptions.DEFAULT, tracers);
        eq(SimpleDisconnectError.SUBCHANNEL_SHUTDOWN));
        @Override
        ArgumentMatchers.<ClientStreamTracer[]>any());
        ArgumentCaptor.forClass(CallOptions.class);
          return PickResult.withNoResult();
    verifyNoMoreInteractions(transportListener);
  private final Metadata headers = new Metadata();
    // ... until it's gone
    inOrder.verify(picker).pickSubchannel(argThat(ff4args));
          // Will call pickSubchannel and wait on barrier
    // The second stream is still pending in creation, doesn't use the new picker.
  @Captor private ArgumentCaptor<Status> statusCaptor;
    assertEquals(0, delayedTransport.getPendingStreamsCount());
        waitForReadyCallOptions);

    DelayedStream wfr2 = (DelayedStream) delayedTransport.newStream(
        mockSubchannel, null, "authority-override-hostname-from-lb");
    when(mockRealTransport2.newStream(
    verify(picker).pickSubchannel(eqPickSubchannelArgs(method, headers, CallOptions.DEFAULT));
    inOrder.verify(picker).pickSubchannel(argThat(wfr2args));  // wfr2
      MethodDescriptor.<String, Integer>newBuilder()
    assertEquals(0, delayedTransport.getPendingStreamsCount());
    assertEquals(Status.Code.UNAVAILABLE, statusCaptor.getValue().getCode());

    verify(transportListener).transportTerminated();
    inOrder.verify(picker).pickSubchannel(argThat(ff3args));  // ff3

    PickSubchannelArgsMatcher ff2args = new PickSubchannelArgsMatcher(method2, headers2,
        .withWaitForReady();
        eq(SimpleDisconnectError.SUBCHANNEL_SHUTDOWN));
        .thenReturn(mockRealStream);
        same(Status.CANCELLED), same(RpcProgress.PROCESSED), any(Metadata.class));
import io.grpc.PickSubchannelArgsMatcher;
    // Must be set before start(), and may be overwritten
        public void run() {
    when(picker.pickSubchannel(any(PickSubchannelArgs.class))).thenReturn(pickResult);
    assertTrue(stream instanceof DelayedStream);
    delayedTransport.reprocess(mockPicker);
    DelayedStream wfr1 = (DelayedStream) delayedTransport.newStream(
    wfr3.halfClose();
    ClientStream stream = delayedTransport.newStream(
    ClientStreamTracer tracer = mock(ClientStreamTracer.class);
      @Override
    ClientStream stream = delayedTransport.newStream(method, headers, callOptions, tracers);
    // Make sure that streams are created and started immediately, not in any executor. This is
import java.util.concurrent.TimeUnit;

    ClientStream stream = delayedTransport.newStream(
    verifyNoMoreInteractions(mockRealTransport);
    ClientStream stream = delayedTransport.newStream(
import static com.google.common.truth.Truth.assertThat;
    assertSame(mockRealStream, stream);
    // terminating).
    // While the first stream won't use the first picker any more.

 * Unless required by applicable law or agreed to in writing, software
    SubchannelPicker picker = mock(SubchannelPicker.class);
    stream.start(mock(ClientStreamListener.class));
        subchannel, null, "authority-override-hostname-from-lb");
        wfr3callOptions);
  }
  private final FakeClock fakeExecutor = new FakeClock();
    stream.start(streamListener);
    verify(streamListener)
  }
        ArgumentMatchers.<ClientStreamTracer[]>any()))

import io.grpc.LoadBalancer.PickResult;
    assertEquals(5, delayedTransport.getPendingStreamsCount());
    assertEquals(1, delayedTransport.getPendingStreamsCount());
    DelayedStream ff1 = (DelayedStream) delayedTransport.newStream(

      @Override public PickResult pickSubchannel(PickSubchannelArgs args) {
    PickResult pickResult = PickResult.withSubchannel(
    verify(streamListener, never()).closed(
import static org.mockito.Mockito.timeout;
    stream.appendTimeoutInsight(insight);
  public void newStream_assignsTransport_authorityFromLB() {
    DelayedStream ff4 = (DelayedStream) delayedTransport.newStream(
    when(mockRealTransport.newStream(
    inOrder.verify(picker).pickSubchannel(argThat(ff4args));  // ff4
    ClientStream stream = delayedTransport.newStream(
    delayedStream.start(mock(ClientStreamListener.class));
      }
    PickSubchannelArgsMatcher wfr4args = new PickSubchannelArgsMatcher(method2, headers2,
    // slow.
        method, headers, callOptions.withAuthority(null), tracers);
    when(picker2.pickSubchannel(any(PickSubchannelArgs.class)))
          .setRequestMarshaller(new StringMarshaller())
        PickResult.withSubchannel(subchannel3));          // wfr3: stay

        method2, headers2, failFastCallOptions, tracers);
        method, headers, waitForReadyCallOptions, tracers);
            ArgumentMatchers.<ClientStreamTracer[]>any()))

  @Mock private ClientTransport mockRealTransport2;
    AbstractSubchannel subchannel3 = mock(AbstractSubchannel.class);
        // For the fail-fast streams
      fakeExecutor.getScheduledExecutorService(),
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        eqPickSubchannelArgs(method, headers, waitForReadyCallOptions));
              throw new AssertionError(e);
import io.grpc.SynchronizationContext;
    delayedTransport.reprocess(picker);
    when(subchannel3.getInternalSubchannel()).thenReturn(newTransportProvider(null));
        eqPickSubchannelArgs(method, headers, waitForReadyCallOptions));
    // But also verify that non-start()-related calls are run within the Executor, since they may be
        ArgumentMatchers.<ClientStreamTracer[]>any());
        ArgumentMatchers.<ClientStreamTracer[]>any());
    // Fail-fast streams

    assertNull(wfr4.getRealStream());
    sideThread.join(5000);
    barrier.await(5, TimeUnit.SECONDS);
              barrier.await();

        PickResult.withError(Status.RESOURCE_EXHAUSTED),  // wfr2: stay
    ///////// Phase 1: reprocess() twice with the same picker
    assertEquals(0, fakeExecutor.runDueTasks());
        .thenReturn(mockRealStream);
          if (nextPickShouldWait.compareAndSet(true, false)) {
    when(subchannel.getInternalSubchannel()).thenReturn(mockInternalSubchannel);
        ArgumentMatchers.any()))
        return PickResult.withNoResult();
    verifyNoMoreInteractions(mockRealTransport);
    SubchannelPicker picker2 = mock(SubchannelPicker.class);
      = CallOptions.Key.createWithDefault("shard-id", -1);
    SubchannelPicker picker = mock(SubchannelPicker.class);
    stream.cancel(Status.CANCELLED);
    delayedTransport.reprocess(mockPicker);
    stream.appendTimeoutInsight(insight);
/*
  @Test public void startStreamThenShutdownNow() {

    verify(transportListener).transportInUse(true);
    assertFalse("sideThread should've exited", sideThread.isAlive());
    inOrder.verify(picker).pickSubchannel(argThat(wfr3args));
    verify(mockRealStream, never()).halfClose();
    when(mockRealTransport.newStream(
        method, headers, callOptions, tracers);
import io.grpc.StringMarshaller;
    assertEquals(0, delayedTransport.getPendingStreamsCount());
  @Before public void setUp() {
  private static TransportProvider newTransportProvider(final ClientTransport transport) {

  @Test
    assertSame(mockRealStream2, wfr4.getRealStream());
        method2, headers2, waitForReadyCallOptions, tracers);
import org.mockito.ArgumentMatchers;
    verify(transportListener).transportInUse(true);
    delayedStream.setAuthority("authority-override-from-calloptions");
            same(method), same(headers), same(callOptions),
    // Because there is no pending stream yet, it will do nothing but save the picker.
    inOrder = inOrder(picker);
        @SuppressWarnings("CatchAndPrintStackTrace")

        .matches("\\[wait_for_ready, connecting_and_lb_delay=[0-9]+ns\\, was_still_waiting]");
            any(MethodDescriptor.class), any(Metadata.class), any(CallOptions.class),
    when(mockPicker.pickSubchannel(any(PickSubchannelArgs.class)))
    verify(transportListener).transportTerminated();
    assertEquals(0, delayedTransport.getPendingStreamsCount());
        any(MethodDescriptor.class), any(Metadata.class), any(CallOptions.class),
    stream.start(streamListener);

        method, headers, wfr3callOptions, tracers);
    verify(picker2).pickSubchannel(argThat(args));
    sideThread.start();
  @Mock private ClientTransport mockRealTransport;
    CallOptions waitForReadyCallOptions = CallOptions.DEFAULT.withOption(SHARD_ID, 2)
            ArgumentMatchers.<ClientStreamTracer[]>any()))
import static org.mockito.Mockito.never;
    inOrder.verify(mockRealStream).start(any(ClientStreamListener.class));
    verify(mockRealTransport).newStream(
package io.grpc.internal;
    verify(transportListener, times(0)).transportTerminated();
        .thenReturn(PickResult.withError(Status.PERMISSION_DENIED));
    SubchannelPicker picker = mock(SubchannelPicker.class);
    assertEquals(0, fakeExecutor.numPendingTasks());
        @Override
  @Test public void assignTransportThenShutdownNowThenNewStream() {
    verify(transportListener).transportShutdown(same(SHUTDOWN_STATUS),
        failFastCallOptions);
        PickResult.withSubchannel(subchannel2),  // wfr2
    PickResult pickResult = PickResult.withSubchannel(
    when(subchannel.getInternalSubchannel()).thenReturn(mockInternalSubchannel);

    final AtomicBoolean nextPickShouldWait = new AtomicBoolean(true);
          new Thread.UncaughtExceptionHandler() {
  @Mock private ClientStreamListener streamListener;
import org.mockito.Captor;
    verify(streamListener).onReady();
import io.grpc.MethodDescriptor;
import org.mockito.junit.MockitoRule;
    assertNull(wfr3.getRealStream());
    delayedTransport.shutdownNow(Status.UNAVAILABLE);
    delayedTransport.reprocess(mockPicker);
 *
    verify(picker2).pickSubchannel(argThat(args));
}
    // Further newStream() will return a failing stream
        method, headers, CallOptions.DEFAULT, tracers);

    assertEquals(1, delayedTransport.getPendingStreamsCount());
  }
  }
  @Test public void startThenCancelStreamWithoutSetTransport() {
import static org.junit.Assert.assertFalse;
    // First reprocess(). Some will proceed, some will fail and the rest will stay buffered.
    ClientStream stream = delayedTransport.newStream(method, headers, callOptions, tracers);
    assertEquals(1, fakeExecutor.runDueTasks());
    inOrder.verify(mockRealStream).setAuthority("authority-override-from-calloptions");
    verify(transportListener).transportShutdown(same(SHUTDOWN_STATUS),
  @Test
      new SynchronizationContext(

import org.junit.runner.RunWith;



    ////////// Phase 2: reprocess() with a different picker

import static org.mockito.Mockito.when;
    DelayedStream ff2 = (DelayedStream) delayedTransport.newStream(
  @Test
        PickResult.withSubchannel(subchannel1));
    assertTrue(stream instanceof FailingClientStream);

        .thenReturn(mockRealStream2);
    ClientStream stream = delayedTransport.newStream(
        public void run() {
import static org.mockito.ArgumentMatchers.any;
import org.junit.After;
        mockSubchannel, null, "authority-override-hostname-from-lb");
    assertTrue(delayedTransport.hasPendingStreams());
    CallOptions wfr3callOptions = waitForReadyCallOptions.withExecutor(
/**
    assertEquals(0, delayedTransport.getPendingStreamsCount());
        PickResult.withSubchannel(subchannel2),           // wfr1: proceed
    delayedTransport.reprocess(picker);
    inOrder.verify(picker).pickSubchannel(argThat(ff3args));
  @Mock private AbstractSubchannel mockSubchannel;
    verify(picker2).pickSubchannel(argThat(args));
    stream.start(streamListener);
    // Other streams are still buffered
    verify(picker2, never()).pickSubchannel(argThat(args2));
    picker = mock(SubchannelPicker.class);
    }).when(picker).pickSubchannel(any(PickSubchannelArgs.class));
    // Because stream has not been buffered (it's still stuck in newStream()), this will do nothing,
    assertThat(stream).isSameInstanceAs(mockRealStream);
    assertSame(mockRealStream, wfr5.getRealStream());
        method, headers, callOptions, tracers);
  private final Metadata headers2 = new Metadata();
    CallOptions callOptions = CallOptions.DEFAULT;
    verify(picker).pickSubchannel(
          delayedTransport.newStream(method, headers2, callOptions, tracers);
    ClientStream stream = delayedTransport.newStream(
    PickSubchannelArgsMatcher ff1args = new PickSubchannelArgsMatcher(method, headers,
    delayedTransport.reprocess(picker);
    assertNull(wfr2.getRealStream());
    PickSubchannelArgsMatcher args2 = new PickSubchannelArgsMatcher(method, headers2, callOptions);
    verify(picker, times(2)).pickSubchannel(argThat(args));
    assertEquals(0, delayedTransport.getPendingStreamsCount());
        same(method), same(headers), same(callOptions),
        method, headers, failFastCallOptions, tracers);
        .thenReturn(mockRealStream);
        .thenReturn(mockRealStream);
  @Mock private ClientStream mockRealStream2;
import org.mockito.InOrder;
  @Test


    when(mockRealTransport.newStream(
    delayedTransport.shutdown(SHUTDOWN_STATUS);
  @Test
      }
    assertThat(callOptionsArgumentCaptor.getValue().getAuthority()).isEqualTo(
    ArgumentCaptor<CallOptions> callOptionsArgumentCaptor =
    assertNull(ff4.getRealStream());
    delayedTransport.reprocess(picker);
        wfr3Executor.getScheduledExecutorService());
    Thread sideThread2 = new Thread("sideThread2") {
    verifyNoMoreInteractions(mockRealTransport);
    // The ff2 has failed due to picker returning an error
        waitForReadyCallOptions);
  @Test public void newStreamThenAssignTransportThenShutdown() {
    stream.start(streamListener);
        method, headers, waitForReadyCallOptions, tracers);
    verify(transportListener).transportShutdown(same(SHUTDOWN_STATUS),
import org.mockito.invocation.InvocationOnMock;
    assertEquals(1, delayedTransport.getPendingStreamsCount());

import io.grpc.Status;
  private final CallOptions callOptions = CallOptions.DEFAULT.withAuthority("dummy_value");
  public void pendingStream_appendTimeoutInsight_waitForReady() {
        PickResult.withNoResult());              // wfr5 (not yet created)
        method, new Metadata(), CallOptions.DEFAULT, tracers);

    assertSame(mockRealStream2, wfr1.getRealStream());
import static org.mockito.ArgumentMatchers.eq;
    inOrder.verify(mockRealStream).setAuthority("authority-override-hostname-from-lb");
    verify(transportListener).transportTerminated();
    // Is called from sideThread
    delayedTransport.shutdown(SHUTDOWN_STATUS);

    // In both phases, we only expect the first pickSubchannel() call to block on the barrier.
        any(MethodDescriptor.class), any(Metadata.class), any(CallOptions.class), any()))
    verify(transportListener, times(0)).transportTerminated();
        any(MethodDescriptor.class), any(Metadata.class), callOptionsArgumentCaptor.capture(),
    verify(transportListener).transportShutdown(any(Status.class),
import static org.junit.Assert.assertTrue;

    verify(mockRealStream).start(any(ClientStreamListener.class));
    // newStream() detects that there has been a new picker while it's stuck, thus will pick again.
    verify(mockRealTransport, never()).newStream(
import io.grpc.CallOptions;
    assertEquals(0, wfr3Executor.numPendingTasks());
    assertNull(ff3.getRealStream());
        method, new Metadata(), CallOptions.DEFAULT, tracers);
    when(picker.pickSubchannel(any(PickSubchannelArgs.class))).thenReturn(
    verify(streamListener).closed(
    inOrder.verify(mockRealStream).setAuthority("authority-override-from-calloptions");
import org.mockito.Mock;

  @Test
    assertSame(mockRealStream, wfr3.getRealStream());

        eq(SimpleDisconnectError.SUBCHANNEL_SHUTDOWN));

    verify(transportListener).transportTerminated();
    InsightBuilder insight = new InsightBuilder();
    when(picker.pickSubchannel(any(PickSubchannelArgs.class))).thenReturn(pickResult);
    stream.start(streamListener);
    verify(mockRealStream, times(2)).halfClose();
        eq(SimpleDisconnectError.SUBCHANNEL_SHUTDOWN));
  }
        eq(SimpleDisconnectError.SUBCHANNEL_SHUTDOWN));

 * distributed under the License is distributed on an "AS IS" BASIS,

