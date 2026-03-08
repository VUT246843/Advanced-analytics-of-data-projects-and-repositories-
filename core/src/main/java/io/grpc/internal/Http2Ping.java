import java.util.logging.Logger;
   * Used to measure elapsed time.
        callbacks.put(callback, executor);
  /**
    synchronized (this) {
   * failure.
 *
  public long payload() {
    } catch (Throwable th) {
 *

      runnable = this.failureCause != null ? asRunnable(callback, failureCause)
  /**
import java.util.Map;
   */
   * @param stopwatch a stopwatch for measuring round-trip time
    try {
   * Notifies the given callback that the ping operation failed.

      callbacks = this.callbacks;
import com.google.errorprone.annotations.concurrent.GuardedBy;
      }
   * Registers a callback that is invoked when the ping operation completes. If this ping operation
    return data;
      if (!completed) {
package io.grpc.internal;
 * limitations under the License.
  }
   * The PING frame includes 8 octets of payload data, e.g. 64 bits.
      this.callbacks = null;
    }
    }
  @GuardedBy("this") private boolean completed;
      @Override
   * using the given payload. The caller is also responsible for starting the stopwatch when the
  /**
  public static void notifyFailed(PingCallback callback, Executor executor, Status cause) {

import io.grpc.Status;
  private final long data;
   * Completes this operation successfully. The stopwatch given during construction is used to
import java.util.logging.Level;
      }
      callbacks = this.callbacks;
  }
   * PING frame is sent.
  }
  public boolean complete() {
      log.log(Level.SEVERE, "Failed to execute PingCallback", th);
 * Represents an outstanding PING operation on an HTTP/2 channel. This can be used by HTTP/2-based

    this.data = data;
   */
   * time.

      public void run() {
  /**
    Map<ClientTransport.PingCallback, Executor> callbacks;
   * @return the expected payload for this outstanding ping
   * Returns the expected ping payload for this outstanding operation.
   * Returns a runnable that, when run, invokes the given callback, providing the given cause of

  }
 * You may obtain a copy of the License at
   *
 * transports to implement {@link ClientTransport#ping}.
      doExecute(entry.getValue(), asRunnable(entry.getKey(), roundTripTimeNanos));
 * Unless required by applicable law or agreed to in writing, software
   * @return true if the operation is marked as complete; false if it was already complete
  public void addCallback(final ClientTransport.PingCallback callback, Executor executor) {
   * duration.

public class Http2Ping {
   * The registered callbacks and the executor used to invoke them.
    }
  }
    doExecute(executor, runnable);
   */
 * <p>A typical transport need only support one outstanding ping at a time. So, if a ping is
   * @param executor the executor used to invoke the callback
 * Licensed under the Apache License, Version 2.0 (the "License");
import java.util.LinkedHashMap;
/**
        return;
   * Returns a runnable that, when run, invokes the given callback, providing the given round-trip
   * If non-null, indicates the ping failed.
  /**
 */

  private static void doExecute(Executor executor, Runnable runnable) {
      // otherwise, invoke callback immediately (but not while holding lock)
   */
   * given throwable as the cause of failure.
  @GuardedBy("this") private Status failureCause;
   */
  @GuardedBy("this") private Map<PingCallback, Executor> callbacks
    return new Runnable() {
    for (Map.Entry<ClientTransport.PingCallback, Executor> entry : callbacks.entrySet()) {

  @GuardedBy("this") private long roundTripTimeNanos;
                                     final Status failureCause) {
   *
}
                                     final long roundTripTimeNanos) {
   *
   *
 * you may not use this file except in compliance with the License.
  /**
   * False until the operation completes, either successfully (other side sent acknowledgement) or
      this.callbacks = null;
    };

      if (completed) {
   *
   * @param callback the callback
  /**
      @Override
  /**
    }
    this.stopwatch = stopwatch;
 */
 * existing operation completes.
  public Http2Ping(long data, Stopwatch stopwatch) {
   *
  }
   * {@link #completed} is true and {@link #failureCause} is null.
  private final Stopwatch stopwatch;
import io.grpc.internal.ClientTransport.PingCallback;

   * @param executor the executor to use
      = new LinkedHashMap<>();
   * @param cause the cause of failure
  }
  }
  private static Runnable asRunnable(final ClientTransport.PingCallback callback,
      if (completed) {
  /**
      public void run() {

    Map<ClientTransport.PingCallback, Executor> callbacks;
    Runnable runnable;
  /**

 *     http://www.apache.org/licenses/LICENSE-2.0
   * The round-trip time for the ping, in nanoseconds. This value is only meaningful when
    synchronized (this) {
  }
   * @param failureCause the cause of failure
      completed = true;
    };
    doExecute(executor, asRunnable(callback, cause));
  /**
        return false;

      roundTripTimeNanos = this.roundTripTimeNanos = stopwatch.elapsed(TimeUnit.NANOSECONDS);

    long roundTripTimeNanos;
  public void failed(Status failureCause) {
      }
 * Copyright 2015 The gRPC Authors
   * Completes this operation exceptionally. Registered callbacks are invoked and provided the
        callback.onFailure(failureCause);
   */
   */
      this.failureCause = failureCause;
   */
    }
 * distributed under the License is distributed on an "AS IS" BASIS,
 * See the License for the specific language governing permissions and
  /**

   */
      }
 *

   */
   */
   */
    synchronized (this) {
                                           : asRunnable(callback, roundTripTimeNanos);
      }
      notifyFailed(entry.getKey(), entry.getValue(), failureCause);
/*
    return new Runnable() {
   */
   * Creates a new ping operation. The caller is responsible for sending a ping on an HTTP/2 channel
  /**
import java.util.concurrent.Executor;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        return;
   */
   * @param data the ping payload
   * @param callback the callback to invoke
   * is already completed, the callback is invoked immediately.
  private static final Logger log = Logger.getLogger(Http2Ping.class.getName());

   * Executes the given runnable. This prevents exceptions from propagating so that an exception
  private static Runnable asRunnable(final ClientTransport.PingCallback callback,
        callback.onSuccess(roundTripTimeNanos);
    return true;
   * thrown by one callback won't prevent subsequent callbacks from being executed.

   * measure the elapsed time. Registered callbacks are invoked and provided the measured elapsed
      completed = true;
    }
      executor.execute(runnable);
 * requested while an operation is already in progress, the given callback is notified when the
    for (Map.Entry<ClientTransport.PingCallback, Executor> entry : callbacks.entrySet()) {
import java.util.concurrent.TimeUnit;
  /**
 *
   * unsuccessfully.
   */
import com.google.common.base.Stopwatch;
  /**
