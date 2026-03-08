  public void onTransportIdle() {
  }
  /**
      shutdownDelayed = false;
          // if isActive, exit. Will schedule a new shutdownFuture once onTransportIdle
  }
 * See the License for the specific language governing permissions and
 * Monitors connection idle time; shutdowns the connection if the max connection idle is reached.
          .schedule(shutdownTask, maxConnectionIdleInNanos, TimeUnit.NANOSECONDS);
            shutdownFuture = scheduler.schedule(
import com.google.common.annotations.VisibleForTesting;
 * Copyright 2017 The gRPC Authors
 * you may not use this file except in compliance with the License.
   *     debug data max_idle and then doing the graceful connection termination.
    this.scheduler = scheduler;
 * limitations under the License.
    });
            shutdownDelayed = false;
  public void start(final Runnable closeJob, final ScheduledExecutorService scheduler) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      shutdownFuture.cancel(false);
    public long nanoTime() {
  private boolean shutdownDelayed;
      return System.nanoTime();
  @VisibleForTesting
 */
  }
      return;
      nextIdleMonitorTime = ticker.nanoTime() + maxConnectionIdleInNanos;
  private boolean isActive;
          closeJob.run();
 *
 *     http://www.apache.org/licenses/LICENSE-2.0

import java.util.concurrent.ScheduledExecutorService;

 * Licensed under the Apache License, Version 2.0 (the "License");
      public void run() {
 *
    }

  private final Ticker ticker;

  public void onTransportTermination() {

  /** There are no outstanding RPCs on the transport. */
    shutdownFuture =
   * @param closeJob Closes the connection by sending GO_AWAY with status code NO_ERROR and ASCII
                shutdownTask, nextIdleMonitorTime - ticker.nanoTime(), TimeUnit.NANOSECONDS);
      shutdownFuture = scheduler
 */
        }

   * Start the initial scheduled shutdown given the transport status reaches max connection idle.
  private final long maxConnectionIdleInNanos;
}

  private long nextIdleMonitorTime;
    } else {
    }
 * Unless required by applicable law or agreed to in writing, software
      shutdownFuture = null;
  }

        if (shutdownDelayed) {

      @Override
    nextIdleMonitorTime = ticker.nanoTime() + maxConnectionIdleInNanos;
    isActive = false;
import javax.annotation.CheckForNull;
  /** There are outstanding RPCs on the transport. */
        scheduler.schedule(shutdownTask, maxConnectionIdleInNanos, TimeUnit.NANOSECONDS);
    if (shutdownFuture == null) {

   *
import java.util.concurrent.ScheduledFuture;
 * distributed under the License is distributed on an "AS IS" BASIS,
    if (shutdownFuture.isDone()) {
   */
    }
/**
          if (!isActive) {
  public MaxConnectionIdleManager(long maxConnectionIdleInNanos, Ticker ticker) {
        } else {
    long nanoTime();

  public MaxConnectionIdleManager(long maxConnectionIdleInNanos) {
  };

  }
            // delay shutdown
  private static final Ticker systemTicker = new Ticker() {

 *
    if (shutdownFuture != null) {
package io.grpc.internal;
    }
  public void onTransportActive() {
  /** Transport is being terminated. */
  private ScheduledExecutorService scheduler;
    isActive = true;
      }
public final class MaxConnectionIdleManager {
  }
    shutdownDelayed = true;

          }
    shutdownTask = new LogExceptionRunnable(new Runnable() {
    this.maxConnectionIdleInNanos = maxConnectionIdleInNanos;
  private ScheduledFuture<?> shutdownFuture;
/*
import java.util.concurrent.TimeUnit;
 * You may obtain a copy of the License at
    this.ticker = ticker;
  }
  @CheckForNull
  private Runnable shutdownTask;

  @VisibleForTesting
    @Override
    this(maxConnectionIdleInNanos, systemTicker);
          shutdownFuture = null;
  public interface Ticker {
