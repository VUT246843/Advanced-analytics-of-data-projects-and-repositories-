    assertTrue(ignoredDone.get());
    assertEquals(6, fakeClock.numPendingTasks());
  }
    future.cancel(false);

 */

    assertEquals(expectedElapsedNanos, stopwatch.elapsed(TimeUnit.NANOSECONDS));
      }
    stopwatch.stop();
      public void run() {
    FakeClock fakeClock = new FakeClock();
        },
    assertEquals(expectedElapsedNanos, stopwatch.elapsed(TimeUnit.NANOSECONDS));

    FakeClock fakeClock = new FakeClock();
  @Test


    fakeClock.forwardNanos(99L);
import java.util.concurrent.atomic.AtomicBoolean;
    ScheduledExecutorService scheduledExecutorService1 = fakeClock.getScheduledExecutorService();
/** Unit tests for {@link FakeClock}. */
          public void run() {
    scheduledExecutorService.execute(ignoredRunnable);

    assertSame(selectedRunnable, fakeClock.getPendingTasks(filter).iterator().next().command);
  public void testScheduledExecutorService_result() {
    assertEquals(2, fakeClock.getDueTasks().size());
    fakeClock.runDueTasks();
  public void testScheduledExecutorService_isDone() {
    };
  @SuppressWarnings("FutureReturnValueIgnored")
      }
    stopwatch.reset();
  }
    scheduledExecutorService.schedule(newRunnable(), 90L, TimeUnit.NANOSECONDS);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

  @Test



    fakeClock.forwardNanos(90L);
import static org.junit.Assert.assertEquals;
    FakeClock fakeClock = new FakeClock();
  public void testScheduledExecutorService_sameInstance() {
    assertEquals(1, fakeClock.numPendingTasks(filter));
    scheduledExecutorService.execute(selectedRunnable);
    scheduledExecutorService.execute(newRunnable());
  private Runnable newRunnable() {
}

 * you may not use this file except in compliance with the License.
 * Unless required by applicable law or agreed to in writing, software
 *
  }
    FakeClock fakeClock = new FakeClock();

public class FakeClockTest {
    assertEquals(2, fakeClock.numPendingTasks());
    long expectedElapsedNanos = 0L;
          @Override
    scheduledExecutorService.schedule(newRunnable(), 80L, TimeUnit.NANOSECONDS);
        @Override
 * See the License for the specific language governing permissions and
        public boolean shouldAccept(Runnable runnable) {
    fakeClock.forwardNanos(2);
    fakeClock.forwardNanos(2L);

@RunWith(JUnit4.class)
    assertEquals(2, fakeClock.runDueTasks());
    assertTrue(selectedDone.get());
    assertTrue(future.isCancelled());
        selectedDone.set(true);
    assertEquals(expectedElapsedNanos, stopwatch.elapsed(TimeUnit.NANOSECONDS));
  @Test
  @Test

      };
  @Test
  }
    assertTrue(scheduledExecutorService1 == scheduledExecutorService2);
    fakeClock.forwardNanos(100L);

import org.junit.runner.RunWith;
    };
    assertTrue(result[0]);
    ScheduledFuture<?> unused = fakeClock.getScheduledExecutorService().schedule(
 * distributed under the License is distributed on an "AS IS" BASIS,

 * You may obtain a copy of the License at
        new Runnable() {
    final AtomicBoolean ignoredDone = new AtomicBoolean();


    assertEquals(0, fakeClock.getDueTasks().size());
    assertEquals(8, fakeClock.numPendingTasks());
    assertFalse(future.isDone());

import java.util.concurrent.ScheduledFuture;
 * Licensed under the Apache License, Version 2.0 (the "License");
 * limitations under the License.
    };
import java.util.concurrent.ScheduledExecutorService;
    expectedElapsedNanos = 0L;
    assertTrue(future.isDone());
      }
    assertEquals(2, fakeClock.numPendingTasks());
            result[0] = true;
        .schedule(newRunnable(), 100L, TimeUnit.NANOSECONDS);
    FakeClock.TaskFilter filter = new FakeClock.TaskFilter() {
    scheduledExecutorService.schedule(newRunnable(), 110L, TimeUnit.NANOSECONDS);

 *
    expectedElapsedNanos += TimeUnit.MINUTES.toNanos(10L);
  public void testPendingAndDueTasks() {
    Runnable ignoredRunnable = new Runnable() {

    ScheduledFuture<?> future = fakeClock.getScheduledExecutorService()

    FakeClock fakeClock = new FakeClock();

    assertEquals(0, fakeClock.getDueTasks().size());
    assertEquals(expectedElapsedNanos, stopwatch.elapsed(TimeUnit.NANOSECONDS));
  }
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertFalse;
    fakeClock.forwardNanos(99L);
    ScheduledExecutorService scheduledExecutorService = fakeClock.getScheduledExecutorService();
        TimeUnit.NANOSECONDS);
    assertEquals(4, fakeClock.numPendingTasks());
    assertEquals(10L, future.getDelay(TimeUnit.NANOSECONDS));
    final boolean[] result = new boolean[]{false};

  public void testScheduledExecutorService_cancel() {
  @Test

 *
/*
    stopwatch.start();
        .schedule(newRunnable(), 100L, TimeUnit.NANOSECONDS);
      @Override
import com.google.common.base.Stopwatch;
import java.util.concurrent.TimeUnit;
    scheduledExecutorService.schedule(newRunnable(), 100L, TimeUnit.NANOSECONDS);
        .schedule(newRunnable(), 100L, TimeUnit.NANOSECONDS);
    scheduledExecutorService.schedule(newRunnable(), 120L, TimeUnit.NANOSECONDS);

      public void run() {
          }
package io.grpc.internal;
import org.junit.runners.JUnit4;
  @Test
          return runnable == selectedRunnable;
      public void run() {
    ScheduledFuture<?> future = fakeClock.getScheduledExecutorService()
        }

    fakeClock.forwardNanos(20L);
    assertEquals(0, fakeClock.getDueTasks().size());
    FakeClock fakeClock = new FakeClock();
  public void testScheduledExecutorService_getDelay() {
  }
 * Copyright 2016 The gRPC Authors
import org.junit.Test;
    fakeClock.forwardTime(10L, TimeUnit.MINUTES);
 *     http://www.apache.org/licenses/LICENSE-2.0
    ScheduledExecutorService scheduledExecutorService = fakeClock.getScheduledExecutorService();
  public void testTaskFilter() {
        100L,

    FakeClock fakeClock = new FakeClock();
  }

    expectedElapsedNanos += 100L;

    FakeClock fakeClock = new FakeClock();
  public void testStopWatch() {
      @Override
    assertEquals(2, fakeClock.getPendingTasks().size());
    scheduledExecutorService.schedule(newRunnable(), 0L, TimeUnit.NANOSECONDS);
import static org.junit.Assert.assertTrue;


    assertEquals(1, fakeClock.getPendingTasks(filter).size());
    final AtomicBoolean selectedDone = new AtomicBoolean();
    ScheduledExecutorService scheduledExecutorService2 = fakeClock.getScheduledExecutorService();
    fakeClock.forwardNanos(1000L);
    return new Runnable() {
      @Override

        ignoredDone.set(true);
  }

    fakeClock.forwardNanos(90L);
    Stopwatch stopwatch = fakeClock.getStopwatchSupplier().get();
  @Test
    fakeClock.forwardNanos(100L);
    final Runnable selectedRunnable = new Runnable() {
    scheduledExecutorService.schedule(newRunnable(), 200L, TimeUnit.NANOSECONDS);
    ScheduledFuture<?> future = fakeClock.getScheduledExecutorService()

  }
