          NUM_SLOTS);
 * specified to the constructor) and throttles requests at the client side based on the number of
import com.google.common.base.Ticker;
          if (currentSlot != null && now - currentSlot.endNanos < 0) {
 * Unless required by applicable law or agreed to in writing, software
   */
 * Copyright 2020 The gRPC Authors
      this.historySeconds = historySeconds;
        }
    }
  public void registerBackendResponse(boolean throttled) {
  }
 * Implementation of {@link Throttler} that keeps track of recent history (the duration of which is
        }
    private final long slotNanos;
 * distributed under the License is distributed on an "AS IS" BASIS,
      Slot currentSlot = slots.get(currentIndex);
        ATOMIC_COUNT.incrementAndGet(this);
          int newIndex = (index == NUM_SLOTS - 1) ? 0 : index + 1;
      return this;

    }
    private final Ticker ticker;

      }
    long get(long now) {
   * Calculates throttleProbability.
      return this.interval;
     * synchronization, but all writes must be performed inside of a {@code synchronized(this){}}
          .add("interval", interval)
    return new Builder();
    public AdaptiveThrottler build() {
  private static final int DEFAULT_REQUEST_PADDING = 8;
     * @return the interval


   * is currently accepting.

      Slot(long endNanos) {
  public String toString() {
      getSlot(now).increment();
      this.slotNanos = internalNanos / NUM_SLOTS;
 */

   */

      }
        .add("requestStat", requestStat)
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * <pre>
    }
          currentSlot = slots.get(index);
    /** The number of nanoseconds in each slot. */

    long nowNanos = ticker.read();
     * @param now is the time used to increment the count
      this.ratioForAccepts = ratioForAccepts;

      volatile long count;
  private static final int DEFAULT_HISTORY_SECONDS = 30;
    throttledStat.increment(nowNanos);
    @Override

    // take place.
import com.google.common.annotations.VisibleForTesting;
        Slot currentSlot = slots.get(index);
        if (currentSlot == null) {
  private final int requestsPadding;
          break;

    this.throttledStat = new TimeBasedAccumulator(internalNanos, ticker);
      long accumulated = 0L;
      Long prevSlotEnd = null;
   */
          int index = currentIndex;

    private final AtomicReferenceArray<Slot> slots = new AtomicReferenceArray<>(NUM_SLOTS);

   * A magic number to tune the aggressiveness of the throttling. High numbers throttle less. The
      // The nearest 0 modulo slot boundary in nanoseconds. The slot boundary
      this.ticker = checkNotNull(ticker, "ticker");
      return MoreObjects.toStringHelper(this)
    return true;
    private Ticker ticker = Ticker.systemTicker();
            || (prevSlotEnd != null && currentSlotEnd - prevSlotEnd > 0)) {
     */
    public Builder setRequestsPadding(int requestsPadding) {
  }
  public static Builder builder() {
   * </pre>
    /** The time interval this statistic is concerned with. */
    void increment(long now) {
  private static final float DEFAULT_RATIO_FOR_ACCEPT = 2.0f;
    return (requests - ratioForAccepts * accepts) / (requests + requestsPadding);
    private final long interval;
   * history of calls. This includes requests throttled at the client. The history period defaults
      throttledStat.increment(now);


     * Returns the count of the statistic using the specified time value as the current time.
  private AdaptiveThrottler(Builder builder) {
    return ThreadLocalRandom.current().nextFloat();
     */
      return this;
     *
    }
          continue;
          index = NUM_SLOTS - 1;
  public boolean shouldThrottle() {


    TimeBasedAccumulator(long internalNanos, Ticker ticker) {
    public Builder setRatioForAccepts(float ratioForAccepts) {
      this.requestsPadding = requestsPadding;
          }
    /** Gets the current slot. */
 * throttled with a probability
    public String toString() {
  @Override
     * block.
   * default is 8.
        .add("throttledStat", throttledStat)
    }
        this.count = 0;
 *   throttleProbability = (requests - ratio_for_accepts * accepts) / (requests + requests_padding)
  /**
    long internalNanos = TimeUnit.SECONDS.toNanos(historySeconds);
    /** The array of slots. */
  }
        accumulated = accumulated + currentSlot.count;
  /**
    // It's possible that this probability will be negative, which means that no throttling should
final class AdaptiveThrottler implements Throttler {
    private long getSlotEndTime(long time) {
    /**
    private static final class Slot {

      return false;
      checkArgument(
        index--;
 *
     * @return the nearest slot boundary in nanos
     */
     * The number of slots. This value determines the accuracy of the get() method to interval /


     */
    this.ratioForAccepts = builder.ratioForAccepts;
    }
      }
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
   */
   * The number of requests attempted by the client during the Adaptive Throttler instance's
        }
    long now = ticker.read();
            return currentSlot;
   * or the backend in recent history.
 * where requests is the total number of requests, accepts is the total number of requests that the
        if (currentSlotEnd - intervalEnd > 0) {
          continue;
   * Counter for the total number of requests that were throttled by either the client (this class)

      }
  }
      static final AtomicLongFieldUpdater<Slot> ATOMIC_COUNT =
          "Interval must be greater than %s",
     */
  @VisibleForTesting
    }
  /**


     * @param internalNanos is the stat interval in nanoseconds
    this.historySeconds = builder.historySeconds;
        prevSlotEnd = currentSlotEnd;
  private final Ticker ticker;
        long currentSlotEnd = currentSlot.endNanos;
import java.util.concurrent.ThreadLocalRandom;
      for (int i = 0; i < NUM_SLOTS; i++) {
     * Returns the interval used by this statistic.

import static com.google.common.base.Preconditions.checkNotNull;
        .toString();
  float getThrottleProbability(long nowNanos) {
  }
    public Builder setTicker(Ticker ticker) {
    }
    this.requestsPadding = builder.requestsPadding;
          currentIndex = newIndex;
    long accepts = requests - throttledStat.get(nowNanos);

        .add("requestsPadding", requestsPadding)
  @Override
    }
    /**
        return currentSlot;


     * Increments the count of the statistic by the specified amount for the specified time.
    /**
 * you may not use this file except in compliance with the License.
  /** Builder for {@link AdaptiveThrottler}. */
    if (getThrottleProbability(nowNanos) <= random) {
        if (currentSlotEnd - intervalStart <= 0
   */

     *
     *
    /** Holds the data for each slot (amount and end timestamp). */
  private static float randomFloat() {
  @VisibleForTesting
    }
      void increment() {
    requestStat.increment(now);
  }
          Slot nextSlot = new Slot(slotBoundary);
  /**

      // The count of statistics for the time range represented by this slot.
      if (currentSlot != null && now - currentSlot.endNanos < 0) {
  }
  @Override
  boolean shouldThrottle(float random) {
 */
      // is exclusive. [previous_slot.end, end)
    public Builder setHistorySeconds(int historySeconds) {
  final TimeBasedAccumulator requestStat;
        }
    requestStat.increment(nowNanos);
        .add("historySeconds", historySeconds)
   * throttleProbability = (requests - ratio_for_accepts * accepts) / (requests + requests_padding)
import java.util.concurrent.atomic.AtomicReferenceArray;
  /**
package io.grpc.rls;
          .add("current_count", get(ticker.read()))
      int index = currentIndex;
    /**
import com.google.common.base.MoreObjects;
     */
 * <pre>
      return this;
    long getInterval() {
 *

      return accumulated;
/*
    private static final int NUM_SLOTS = 50;
    return shouldThrottle(randomFloat());
 *
    /**
      this.ticker = checkNotNull(ticker, "ticker");
    }

        this.endNanos = endNanos;
    private Slot getSlot(long now) {
  /**
}
  }
  final TimeBasedAccumulator throttledStat;
import java.util.concurrent.TimeUnit;
 * backend has accepted and ratio_for_accepts is just a constant multiplier passed to the

    if (throttled) {
 * Licensed under the Apache License, Version 2.0 (the "License");
      // This is the point at which increments to new slots will be ignored.

 * limitations under the License.

 * You may obtain a copy of the License at
          // Set currentIndex only after assigning the new slot to slots, otherwise
          slots.set(newIndex, nextSlot);
 *     http://www.apache.org/licenses/LICENSE-2.0

        synchronized (this) {
     * @throws IllegalArgumentException if the supplied interval is too small to be effective

  @VisibleForTesting
      return (time / slotNanos + 1) * slotNanos;
  static final class Builder {
   * to 30 seconds.
    private float ratioForAccepts = DEFAULT_RATIO_FOR_ACCEPT;
   * The ratio by which the Adaptive Throttler will attempt to send requests above what the server
     * @param time the time for which to find the nearest slot boundary

      return this;
          // racing readers will see null or an old slot.
     * @param now the current time
        }
 * See the License for the specific language governing permissions and
 * requests that the
     * @return the statistic count
      this.interval = internalNanos;
    }
    private volatile int currentIndex;
    }
   */
 * </pre>
 * backend has accepted and the total number of requests generated. A given request will be
    this.requestStat = new TimeBasedAccumulator(internalNanos, ticker);
          internalNanos >= NUM_SLOTS,
    /**
        long slotBoundary = getSlotEndTime(now);
          .toString();
     */
    private int historySeconds = DEFAULT_HISTORY_SECONDS;
     *
  private final int historySeconds;
      long intervalStart = intervalEnd - interval;
      } else {
     *
    /**
      final long endNanos;
 * constructor (see the description of ratio_for_accepts for more information).
    return MoreObjects.toStringHelper(this)

        .add("ratioForAccepts", ratioForAccepts)
  @VisibleForTesting
   * The duration of history of calls used by Adaptive Throttler.
     * Computes the end boundary since the last bucket can be partial size.

  }
  private final float ratioForAccepts;
    private int requestsPadding = DEFAULT_REQUEST_PADDING;
    this.ticker = builder.ticker;
          AtomicLongFieldUpdater.newUpdater(Slot.class, "count");
     * Interval constructor.
      long intervalEnd = getSlotEndTime(now);
  static final class TimeBasedAccumulator {
      this.currentIndex = 0;
    long requests = this.requestStat.get(nowNanos);
/**
     * The current index into the slot array. {@code currentIndex} may be safely read without

    }


import static com.google.common.base.Preconditions.checkArgument;
     * NUM_SLOTS.
    }
  }
      return new AdaptiveThrottler(this);
        if (index < 0) {
          return nextSlot;
