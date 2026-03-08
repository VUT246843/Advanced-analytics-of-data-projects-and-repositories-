      valid = compareNanos(lastValidPingTime + IMPLICIT_PERMIT_TIME_NANOS, now) <= 0;

    hasOutstandingCalls = true;
      return System.nanoTime();
    long now = ticker.nanoTime();
  public void onTransportIdle() {
  @CheckReturnValue
  private int pingStrikes;
      return true;
    public long nanoTime() {
    pingStrikes = 0;
      pingStrikes++;
 *
    Preconditions.checkArgument(minTime >= 0, "minTime must be non-negative: %s", minTime);
import com.google.common.base.Preconditions;
  /**

 */
  public void onTransportActive() {

  private long lastValidPingTime;

 * You may obtain a copy of the License at
  static class SystemTicker implements Ticker {
   */

  public boolean pingAcceptable() {
import com.google.errorprone.annotations.CheckReturnValue;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

  public static final long IMPLICIT_PERMIT_TIME_NANOS = TimeUnit.HOURS.toNanos(2);
   * System#nanoTime}.

      valid = compareNanos(lastValidPingTime + minTimeNanos, now) <= 0;
    hasOutstandingCalls = false;

import java.util.concurrent.TimeUnit;
  private static long compareNanos(long time1, long time2) {
    } else {
    boolean valid;
   * Positive when time1 is greater; negative when time2 is greater; 0 when equal. It is important
  private final long minTimeNanos;
    this.epoch = ticker.nanoTime();
   * when sending HEADERS and DATA frames.
    }
  }
 *
   * Reset any counters because PINGs are allowed in response to something sent. Typically called
  }
  /** There are outstanding RPCs on the transport. */
 * Unless required by applicable law or agreed to in writing, software
    }
 *
    return time1 - time2;

    } else {
  /** There are no outstanding RPCs on the transport. */
    @Override
  @VisibleForTesting
  public KeepAliveEnforcer(boolean permitWithoutCalls, long minTime, TimeUnit unit) {
      return pingStrikes <= MAX_PING_STRIKES;
      lastValidPingTime = now;
  /** Returns {@code false} when client is misbehaving and should be disconnected. */
/*
   */
  public void resetCounters() {
 * Licensed under the Apache License, Version 2.0 (the "License");
    lastValidPingTime = epoch;
  private final Ticker ticker;
public final class KeepAliveEnforcer {

    this(permitWithoutCalls, minTime, unit, SystemTicker.INSTANCE);
  private final boolean permitWithoutCalls;
  /**
    this.permitWithoutCalls = permitWithoutCalls;
 * See the License for the specific language governing permissions and
  interface Ticker {
    public static final SystemTicker INSTANCE = new SystemTicker();
    }
  @VisibleForTesting
 * limitations under the License.

  @VisibleForTesting
  @VisibleForTesting

  private final long epoch;
  private boolean hasOutstandingCalls;
 *     http://www.apache.org/licenses/LICENSE-2.0
   * to use something like this instead of directly comparing nano times. See {@link
package io.grpc.internal;
    if (!valid) {
import com.google.common.annotations.VisibleForTesting;
  }
    lastValidPingTime = epoch;
 * Copyright 2017 The gRPC Authors
  @VisibleForTesting
    long nanoTime();
  }
  }
    // Possibility of overflow/underflow is on purpose and necessary for correctness
    this.ticker = ticker;
  public static final int MAX_PING_STRIKES = 2;
 * distributed under the License is distributed on an "AS IS" BASIS,
  }

}

    this.minTimeNanos = Math.min(unit.toNanos(minTime), IMPLICIT_PERMIT_TIME_NANOS);
    if (!hasOutstandingCalls && !permitWithoutCalls) {
 * you may not use this file except in compliance with the License.
  KeepAliveEnforcer(boolean permitWithoutCalls, long minTime, TimeUnit unit, Ticker ticker) {
  }
/** Monitors the client's PING usage to make sure the rate is permitted. */
  }


  }
