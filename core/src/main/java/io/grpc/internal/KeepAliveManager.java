  private ScheduledFuture<?> pingFuture;
        if (state == State.PING_SCHEDULED) {
  private final ScheduledExecutorService scheduler;
    } else if (state == State.IDLE_AND_PING_SENT) {
                          long keepAliveTimeInNanos, long keepAliveTimeoutInNanos,
 */
      // Ping acked or effectively ping acked. Cancel shutdown, and then if not idle,
      return;
     */
    public void run() {
    IDLE,
        pingFuture = scheduler.schedule(
import java.util.concurrent.ScheduledExecutorService;
 *
            sendPing,
import java.util.concurrent.TimeUnit;
     */

       */
      /**

    } // Other states are possible when keepAliveDuringTransportIdle == true
      synchronized (KeepAliveManager.this) {
/*
 * distributed under the License is distributed on an "AS IS" BASIS,
       * should be closed with the provided {@code reason} and {@code disconnectError}.
     * We have scheduled a ping to be sent in the future. We may decide to delay it if we receive

    this.scheduler = checkNotNull(scheduler, "scheduler");
    @Override

  /** Start keepalive monitoring. */
      this.transport = transport;

   */
      }
 * Unless required by applicable law or agreed to in writing, software
          state = State.DISCONNECTED;
  public synchronized void onDataReceived() {
     * Transport goes idle after ping has been sent.
   */

  public static long clampKeepAliveTimeInNanos(long keepAliveTimeInNanos) {
  private State state = State.IDLE;
    PING_SCHEDULED,
    }
  });
    if (state == State.PING_SENT) {

          shouldShutdown = true;
     * We need to delay the scheduled keepalive ping.
  /**
     * Sends out a keep-alive ping.

    if (state != State.DISCONNECTED) {
      checkState(pingFuture == null, "There should be no outstanding pingFuture");
     */
     */
          pingFuture = scheduler.schedule(
  }
  });
          SimpleDisconnectError.CONNECTION_TIMED_OUT);
  public synchronized void onTransportStarted() {
     */
    @Override
  private enum State {
   * Default client side {@link KeepAlivePinger}.
   * Bumps keepalive timeout to 10 milliseconds if the specified value was smaller than that.
  private static final long MIN_KEEPALIVE_TIMEOUT_NANOS = TimeUnit.MILLISECONDS.toNanos(10L);
      // schedule a new ping
     * some data.
   */
    this.keepAliveDuringTransportIdle = keepAliveDuringTransportIdle;
        state = State.IDLE;
  /**
      state = State.PING_SCHEDULED;
  private final long keepAliveTimeInNanos;
        keepAlivePinger.ping();
        pingFuture.cancel(false);

    /**
        }
    /**
      }
  @VisibleForTesting
  KeepAliveManager(KeepAlivePinger keepAlivePinger, ScheduledExecutorService scheduler,
          // We haven't received a ping response within the timeout. The connection is likely gone
          transport.shutdownNow(Status.UNAVAILABLE.withDescription(
    if (state == State.IDLE) {
  public synchronized void onTransportActive() {
    }
       * Initiates a forceful shutdown in which preexisting and new calls are closed. Existing calls
    /*
  private final Runnable sendPing = new LogExceptionRunnable(new Runnable() {
  /**
          state = State.PING_SCHEDULED;
     */
  public synchronized void onTransportTermination() {
 * limitations under the License.
   * Transport is being terminated. We no longer need to do keepalives.
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
     * The transport has been disconnected. We won't do keepalives any more.
      state = State.DISCONNECTED;
  public static final class ClientKeepAlivePinger implements KeepAlivePinger {

    }
    }
import static com.google.common.base.Preconditions.checkState;
    if (state == State.PING_SCHEDULED) {
  private final Stopwatch stopwatch;
import com.google.common.annotations.VisibleForTesting;
  /**
 * Manages keepalive pings.
  }
   */
    this.keepAliveTimeoutInNanos = keepAliveTimeoutInNanos;

    this.keepAlivePinger = checkNotNull(keepAlivePinger, "keepAlivePinger");
    if (state == State.PING_SCHEDULED || state == State.PING_DELAYED) {
        } else if (state == State.PING_DELAYED) {
    } else if (state == State.PING_SENT || state == State.IDLE_AND_PING_SENT) {
   * Transport has finished all streams.
  }
 * Licensed under the Apache License, Version 2.0 (the "License");

      Stopwatch stopwatch, long keepAliveTimeInNanos, long keepAliveTimeoutInNanos,
 *
    // a busy transport. Instead, we update the status here and reschedule later. So we actually


  private static final long MIN_KEEPALIVE_TIME_NANOS = TimeUnit.SECONDS.toNanos(10);
      }
    /**
    public void ping() {
      if (shouldShutdown) {
    return Math.max(keepAliveTimeInNanos, MIN_KEEPALIVE_TIME_NANOS);
        keepAliveTimeoutInNanos,
      state = State.PING_SCHEDULED;
    /*
  public KeepAliveManager(KeepAlivePinger keepAlivePinger, ScheduledExecutorService scheduler,
    this.stopwatch = checkNotNull(stopwatch, "stopwatch");
        pingFuture = null;
    }
    }
    /*
          // We have received some data. Reschedule the ping with the new time.
    void onPingTimeout();
    }
import com.google.common.base.Stopwatch;
      state = State.IDLE_AND_PING_SENT;
  @GuardedBy("this")
   */
  }
   * Transport has received some data so that we can delay sending keepalives.
     * A {@link ClientTransport} that has life-cycle management.
      pingFuture = scheduler.schedule(sendPing, keepAliveTimeInNanos, TimeUnit.NANOSECONDS);
          // already. Shutdown the transport and fail all existing rpcs.
      if (shutdownFuture != null) {
      if (shutdownFuture != null) {
  /**
   * Bumps keepalive time to 10 seconds if the specified value was smaller than that.
import java.util.concurrent.ScheduledFuture;
      transport.ping(new ClientTransport.PingCallback() {
    /*
   */
/**
              TimeUnit.NANOSECONDS);
  public interface KeepAlivePinger {
      }
  private final long keepAliveTimeoutInNanos;
        // Send the ping.
 * Copyright 2016 The gRPC Authors
}
                          boolean keepAliveDuringTransportIdle) {
   * Transport has active streams. Start sending keepalives if necessary.
    return Math.max(keepAliveTimeoutInNanos, MIN_KEEPALIVE_TIMEOUT_NANOS);
              SimpleDisconnectError.CONNECTION_TIMED_OUT);
          shouldSendPing = true;
            TimeUnit.NANOSECONDS);

        if (state != State.DISCONNECTED) {
     */
  private final boolean keepAliveDuringTransportIdle;
  public synchronized void onTransportIdle() {
        @Override
public class KeepAliveManager {
      state = State.PING_SENT;
    PING_SENT,
      }
                   boolean keepAliveDuringTransportIdle) {
    /*

  /**
  }
     */
    public interface TransportWithDisconnectReason extends ClientTransport {
   * Creates a KeepAliverManager.
    }


    if (keepAliveDuringTransportIdle) {
     * We don't need to do any keepalives. This means the transport has no active rpcs and

        // not to schedule new pings until onTransportActive
    void ping();
    }
        public void onFailure(Status cause) {
    public ClientKeepAlivePinger(TransportWithDisconnectReason transport) {

      // When the transport goes active, we do not reset the nextKeepaliveTime. This allows us to
  public static long clampKeepAliveTimeoutInNanos(long keepAliveTimeoutInNanos) {
            keepAliveTimeInNanos - stopwatch.elapsed(TimeUnit.NANOSECONDS),
import io.grpc.Status;
  }
          shutdownFuture = scheduler.schedule(shutdown, keepAliveTimeoutInNanos,

      boolean shouldShutdown = false;
      state = State.IDLE;
 * You may obtain a copy of the License at
        public void onSuccess(long roundTripTimeNanos) {}
              sendPing,

  }
        pingFuture = null;
     * The ping has been sent out. Waiting for a ping response.
  /**
  private final Runnable shutdown = new LogExceptionRunnable(new Runnable() {
  private final KeepAlivePinger keepAlivePinger;
 *
import static com.google.common.base.Preconditions.checkNotNull;
                  "Keepalive failed. The connection is likely gone"),
      // quickly check whether the connection is still working.
      // schedule a new keep-alive ping.
  @GuardedBy("this")
     * keepAliveDuringTransportIdle == false.
      }
  }
      if (pingFuture == null) {
    public void onPingTimeout() {
    }

        }
      transport.shutdownNow(Status.UNAVAILABLE.withDescription(
      if (shouldSendPing) {
  }
     * Callback when Ping Ack was not received in KEEPALIVE_TIMEOUT. Should shutdown the transport.
        @Override
        return;
    @ThreadSafe
      void shutdownNow(Status reason, DisconnectError disconnectError);
     *
              keepAliveTimeInNanos - stopwatch.elapsed(TimeUnit.NANOSECONDS),
          state = State.PING_SENT;
      onTransportActive();
     */
    @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import com.google.common.util.concurrent.MoreExecutors;
  @GuardedBy("this")
    if (keepAliveDuringTransportIdle) {
        }
    stopwatch.reset().start();
 * See the License for the specific language governing permissions and
  @GuardedBy("this")
      if (state == State.IDLE_AND_PING_SENT) {
      }, MoreExecutors.directExecutor());
      }
    this.keepAliveTimeInNanos = keepAliveTimeInNanos;

      boolean shouldSendPing = false;
        shutdownFuture.cancel(false);
    @Override
    stopwatch.reset().start();
      }
    /*
      if (pingFuture != null) {
   */
    this(keepAlivePinger, scheduler, Stopwatch.createUnstarted(), keepAliveTimeInNanos,
        keepAliveDuringTransportIdle);
    // keep one sendPing task always in flight when there're active rpcs.
   */
          // Schedule a shutdown. It fires if we don't receive the ping response within the timeout.
    public void run() {
import javax.annotation.concurrent.ThreadSafe;
    DISCONNECTED,
      synchronized (KeepAliveManager.this) {
              "Keepalive failed. The connection is likely gone"),
      }
  /**
    PING_DELAYED,

      state = State.PING_DELAYED;
    private final TransportWithDisconnectReason transport;
import com.google.errorprone.annotations.concurrent.GuardedBy;
    }

 */
package io.grpc.internal;
        keepAlivePinger.onPingTimeout();
    }
    IDLE_AND_PING_SENT,
              TimeUnit.NANOSECONDS);
  private ScheduledFuture<?> shutdownFuture;
  }
    // We do not cancel the ping future here. This avoids constantly scheduling and cancellation in
  }

        shutdownFuture.cancel(false);

 * you may not use this file except in compliance with the License.
