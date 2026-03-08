    fakeClock.forwardNanos(1000);
  @Rule
        fakeClock.getStopwatchSupplier().get(), 1000, 2000, false);
    // Shutdown task has been cancelled.
    // Transport becomes active again. Another ping is scheduled.
import org.junit.Test;
    ScheduledFuture<?> future = Iterables.getFirst(fakeClock.getPendingTasks(), null);
    keepAliveManager.onTransportActive();

import static org.mockito.ArgumentMatchers.isA;
  @Test
 * You may obtain a copy of the License at
import java.util.concurrent.ScheduledExecutorService;
    ScheduledExecutorService scheduler = fakeClock.getScheduledExecutorService();
    keepAliveManager.onTransportIdle();
  public void transportGoesIdle_doesntCauseIdleWhenEnabled() {
import org.mockito.junit.MockitoRule;
        "Keepalive failed. The connection is likely gone");
    // Transport becomes active again, we don't need to reschedule another ping
    ClientKeepAlivePinger pinger = new ClientKeepAlivePinger(transport);
    assertThat(fakeClock.getPendingTasks()).hasSize(1);
    // Transport becomes active. We should schedule keepalive pings.
    assertThat(status.getCode()).isEqualTo(Status.Code.UNAVAILABLE);
  public void keepAlivePingTimesOut() {

    // Forward clock to keepAliveTimeInNanos will send the ping. Shutdown task should be scheduled.
    // Forward clock to keepAliveTimeInNanos will send the ping. Shutdown task should be scheduled.
import com.google.common.collect.Iterables;
    // shutdown scheduled
    pinger.ping();
    fakeClock.forwardNanos(1000);
        eq(SimpleDisconnectError.CONNECTION_TIMED_OUT));
    fakeClock.forwardNanos(1000);
    assertThat(fakeClock.getPendingTasks()).hasSize(1);
    // Next ping should be exactly 1000 nanoseconds later.
    assertThat(fakeClock.getPendingTasks()).isEmpty();
    // Forward clock to keepAliveTimeInNanos will send the ping. Shutdown task should be scheduled.

    // Transport becomes idle. Nothing should happen when ping runnable runs.
  public void transportGoesIdleBeforePingSent() {
    verify(keepAlivePinger, times(2)).ping();
    keepAliveManager.onTransportActive();
 */
    assertEquals(1000 - 20, future.getDelay(TimeUnit.NANOSECONDS));

    keepAliveManager.onTransportActive();
  @Test


  private final FakeClock fakeClock = new FakeClock();
  @Mock private KeepAlivePinger keepAlivePinger;
    // Forward clock to keepAliveTimeInNanos will send the ping. Shutdown task should be scheduled.
  }
    // Transport becomes active. We should schedule keepalive pings.
  @Test

    keepAliveManager.onTransportActive();
    // Transport is shutting down.
}
    keepAliveManager.onTransportTermination();
    verify(keepAlivePinger).ping();
  }

    // We do not receive the ping response. Shutdown runnable runs.

  public void keepAlivePingDelayedByIncomingData() {
    keepAliveManager.onTransportActive();
    ScheduledFuture<?> shutdownFuture = Iterables.getFirst(fakeClock.getPendingTasks(), null);
    ScheduledFuture<?> shutdownFuture = Iterables.getFirst(fakeClock.getPendingTasks(), null);
  public void transportShutsdownAfterPingSent() {


  }
    verify(keepAlivePinger).ping();

        eq(SimpleDisconnectError.CONNECTION_TIMED_OUT));
    verify(keepAlivePinger, never()).ping();

    keepAliveManager.onTransportActive();
  }
import org.junit.Before;
    // We didn't send the ping.
    keepAliveManager.onDataReceived();
    keepAliveManager.onTransportTermination();

    // Shutdown is scheduled.

  }
    keepAliveManager.onTransportActive();
  }
    fakeClock.forwardNanos(1);

  @Test

  @Test
    assertEquals(1000, future.getDelay(TimeUnit.NANOSECONDS));
    assertThat(fakeClock.getPendingTasks()).hasSize(1);
    // Transport becomes idle. Should not impact the sending of the ping.
    keepAliveManager.onTransportActive();

    ScheduledFuture<?> future = Iterables.getFirst(fakeClock.getPendingTasks(), null);
    fakeClock.forwardNanos(2000);
    // Ping is now sent.

import io.grpc.Status;
 * Copyright 2016 The gRPC Authors
        "Keepalive failed. The connection is likely gone");
  public void clientKeepAlivePinger_pingFailure() {
    // We receive the ping response too late.
    keepAliveManager.onTransportActive();
    assertThat(status.getCode()).isEqualTo(Status.Code.UNAVAILABLE);
    // Shutdown task has been cancelled.
  public void transportShutsdownAfterPingScheduled() {

    Status status = statusCaptor.getValue();
    assertThat(fakeClock.getPendingTasks()).hasSize(1);
import static com.google.common.truth.Truth.assertThat;
  @Test
import static org.junit.Assert.assertTrue;
    verify(keepAlivePinger).ping();
    // Transport becomes active. We should schedule keepalive pings.
    // Keepalive scheduling should have started immediately.
import io.grpc.internal.KeepAliveManager.ClientKeepAlivePinger;
    fakeClock.forwardNanos(100);
    fakeClock.forwardNanos(20);

    // Transport becomes active. We should schedule keepalive pings.
    // Ping was not sent.
    assertThat(fakeClock.getPendingTasks()).hasSize(1);
    // Ping will be scheduled.
    ClientKeepAlivePinger.TransportWithDisconnectReason transport =
import org.junit.runner.RunWith;
        mock(ClientKeepAlivePinger.TransportWithDisconnectReason.class);
    keepAliveManager.onDataReceived();

  @Test
    // Transport is shutting down.
    verify(transport).shutdownNow(statusCaptor.capture(),
    // No more ping should be scheduled.
    // another ping scheduled
import static org.mockito.Mockito.never;
    fakeClock.forwardNanos(1000);
    // Shutdown task has been cancelled.

    fakeClock.forwardNanos(999);
        mock(ClientKeepAlivePinger.TransportWithDisconnectReason.class);
  public void pingSentThenIdleThenActiveThenAck() {


  public void clientKeepAlivePinger_pingTimeout() {
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.internal.KeepAliveManager.KeepAlivePinger;
  }
import org.mockito.ArgumentCaptor;
    keepAliveManager.onTransportActive();
    ScheduledFuture<?> shutdownFuture = Iterables.getFirst(fakeClock.getPendingTasks(), null);
    future = Iterables.getFirst(fakeClock.getPendingTasks(), null);
    // Ping was sent.
    // No new ping got scheduled.

    keepAliveManager.onTransportActive();
    // Ping future should have been cancelled.
  }

    assertTrue(shutdownFuture.isCancelled());
  }
    // But when transport goes back to active
    keepAliveManager.onDataReceived();
    keepAliveManager.onTransportIdle();



import org.mockito.junit.MockitoJUnit;
    keepAliveManager.onDataReceived();

    fakeClock.forwardNanos(100);
  public void onTransportTerminationCancelsShutdownFuture() {
    keepAliveManager.onTransportActive();
 * Unless required by applicable law or agreed to in writing, software
    pinger.onPingTimeout();
    verify(keepAlivePinger, never()).ping();
 *
    // We receive some data. We may need to delay the ping.

    keepAliveManager.onTransportActive();

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    ScheduledFuture<?> shutdownFuture = Iterables.getFirst(fakeClock.getPendingTasks(), null);

    ClientTransport.PingCallback pingCallback = pingCallbackCaptor.getValue();
    verify(keepAlivePinger).ping();
  private KeepAliveManager keepAliveManager;
import java.util.concurrent.Executor;
    // Instead we reschedule.

    ArgumentCaptor<ClientTransport.PingCallback> pingCallbackCaptor =


  @Before
    fakeClock.forwardNanos(1000);
import java.util.concurrent.TimeUnit;
    keepAliveManager.onDataReceived();
  @Test
    assertThat(fakeClock.getPendingTasks()).isEmpty();
    Status status = statusCaptor.getValue();
    assertThat(fakeClock.getPendingTasks()).containsExactly(pingFuture);
        ArgumentCaptor.forClass(ClientTransport.PingCallback.class);
    // Transport becomes active. We should schedule keepalive pings.
import static org.mockito.Mockito.verify;

    pingCallback.onFailure(Status.UNAVAILABLE.withDescription("I must write descriptions"));
    assertThat(fakeClock.getPendingTasks()).hasSize(1);
    keepAliveManager.onTransportTermination();

  @Test
  }
    assertEquals(1000 - 1, future.getDelay(TimeUnit.NANOSECONDS));
    assertThat(fakeClock.getPendingTasks()).hasSize(1);

import static org.mockito.ArgumentMatchers.eq;
 * you may not use this file except in compliance with the License.
    verify(keepAlivePinger).onPingTimeout();
    keepAliveManager.onTransportActive();
 * limitations under the License.
import org.mockito.Mock;
 *     http://www.apache.org/licenses/LICENSE-2.0
@RunWith(JUnit4.class)
  @Test
    verify(keepAlivePinger).ping();
    keepAliveManager.onTransportTermination();
    // Transport becomes idle while the 1st ping is still scheduled
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
    // Data is received, and we go to ping delayed
    verify(keepAlivePinger).ping();
    assertTrue(shutdownFuture.isCancelled());
    verify(transport).shutdownNow(statusCaptor.capture(),

    ClientKeepAlivePinger pinger = new ClientKeepAlivePinger(transport);
    assertThat(fakeClock.getPendingTasks()).hasSize(1);
    keepAliveManager.onTransportIdle();

  }
    assertThat(fakeClock.getPendingTasks()).hasSize(1);
import java.util.concurrent.ScheduledFuture;
    keepAliveManager.onTransportIdle();
    assertThat(fakeClock.getPendingTasks()).isEmpty();
import static org.junit.Assert.assertEquals;
    ScheduledFuture<?> pingFuture = Iterables.getFirst(fakeClock.getPendingTasks(), null);
    verify(transport).ping(pingCallbackCaptor.capture(), isA(Executor.class));
    fakeClock.runDueTasks();

    fakeClock.forwardNanos(1000);
    // Forward clock to keepAliveTimeInNanos will send the ping. Shutdown task should be scheduled.
import static org.mockito.Mockito.times;

package io.grpc.internal;
    keepAliveManager.onTransportActive();
/*
    // Transport becomes idle. No more ping should be scheduled after we receive a ping response.
  public void sendKeepAlivePings() {
  }
    // Ping succeeds. Reschedule another ping.
  }
 * Licensed under the Apache License, Version 2.0 (the "License");
public final class KeepAliveManagerTest {
  @Test

  }

    keepAliveManager = new KeepAliveManager(keepAlivePinger, scheduler, 1000, 2000, true);
  @Test

    fakeClock.forwardNanos(2000);
    assertThat(status.getDescription()).isEqualTo(
    ClientKeepAlivePinger.TransportWithDisconnectReason transport =
    assertThat(status.getDescription()).isEqualTo(


 *
    ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
import org.junit.Rule;
    assertTrue(shutdownFuture.isCancelled());
 *
    // Transport becomes active. We should schedule keepalive pings.
    // Shutdown is triggered.
import org.junit.runners.JUnit4;
 * See the License for the specific language governing permissions and
  @Test

import static org.mockito.Mockito.mock;
    keepAliveManager.onTransportStarted();
    keepAliveManager = new KeepAliveManager(keepAlivePinger, scheduler,
    ScheduledExecutorService scheduler = fakeClock.getScheduledExecutorService();
    fakeClock.forwardNanos(990);
  public void transportGoesIdleAfterPingSent() {
  public void transportGoesIdle() {
  public final MockitoRule mocks = MockitoJUnit.rule();
  public void setUp() {
    keepAliveManager.onTransportIdle();
    verify(keepAlivePinger).ping();
    verify(keepAlivePinger).onPingTimeout();
    assertTrue(shutdownFuture.isCancelled());
    fakeClock.forwardNanos(1000);
    keepAliveManager.onDataReceived();
    ScheduledFuture<?> pingFuture = Iterables.getFirst(fakeClock.getPendingTasks(), null);
    assertThat(fakeClock.getPendingTasks()).hasSize(1);
    assertEquals(2000, shutdownFuture.getDelay(TimeUnit.NANOSECONDS));

    // Keepalive timeout is 2000.

    // Transport becomes active. We should schedule keepalive pings.
    fakeClock.forwardNanos(1000);
    assertTrue(pingFuture.isCancelled());

