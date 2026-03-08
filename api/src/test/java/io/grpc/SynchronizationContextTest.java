    assertThat(sideThreadDone.await(5, TimeUnit.SECONDS)).isTrue();
  public final MockitoRule mocks = MockitoJUnit.rule();

import org.mockito.invocation.InvocationOnMock;
    inOrder.verify(task1).run();
import static com.google.common.truth.Truth.assertThat;
    MockScheduledExecutorService executorService = new MockScheduledExecutorService();
    doAnswer(new Answer<Void>() {
    sideThread.start();
    assertThat(uncaughtErrors).containsExactly(e);
  }
 * See the License for the specific language governing permissions and
        @Override
      syncContext.throwIfNotInThisSynchronizationContext();
        }
  @Test
 */

            throw new RuntimeException(e);
          } catch (InterruptedException e) {

    inOrder.verify(task2).run();
    sideThread.start();
  @Test
    syncContext.executeLater(task2);
        }
          syncContext.execute(task1);
    @Override public ScheduledFuture<?> scheduleWithFixedDelay(Runnable command, long intialDelay,
  public void scheduleDueImmediately() {
    Runnable command;
          syncContext.execute(task1);
        }
    doAnswer(new Answer<Void>() {
        .isEqualTo(executorService.unit.convert(10, TimeUnit.NANOSECONDS));
import static org.junit.Assert.assertSame;


        }

      syncContext.throwIfNotInThisSynchronizationContext();

    uncaughtErrors.clear();
  @Test
import java.util.concurrent.atomic.AtomicBoolean;

    assertThat(executorService.delay)
  }
      return delegate;
    ScheduledHandle handle =
    Thread sideThread = new Thread() {
import static org.mockito.Mockito.verify;
import org.junit.runner.RunWith;
    final AtomicBoolean task1Done = new AtomicBoolean();
    // Let task1 proceed and cancel task2
            throw new RuntimeException(e);


      this.delay = delay;
 * distributed under the License is distributed on an "AS IS" BASIS,
    try {
    final CountDownLatch task1Added = new CountDownLatch(1);
  @Test

public class SynchronizationContextTest {
/*
          return null;
  }
        public void run() {
    inOrder.verifyNoMoreInteractions();

    // This will execute and block in task1
      });
  public void scheduleWithFixedDelayDuration() {
        .isEqualTo(executorService.unit.convert(-1, TimeUnit.NANOSECONDS));
    verify(task1, never()).run();
      };
import org.junit.After;
    inOrder.verify(task2).run();
    try {

    assertThat(task1Done.get()).isTrue();
}
import org.mockito.junit.MockitoJUnit;
import java.util.concurrent.BlockingQueue;
    assertThat(handle.isPending()).isFalse();
  static class MockScheduledExecutorService extends ForwardingScheduledExecutorService {
import java.util.concurrent.CountDownLatch;
    inOrder.verifyNoMoreInteractions();
    syncContext.executeLater(task2);
  public void scheduleDuration() {
          } catch (InterruptedException e) {
    task1Proceed.countDown();
    assertThat(executorService.delay)
    assertThat(handle.isPending()).isTrue();
    final CountDownLatch task1Running = new CountDownLatch(1);
    verify(task1).run();

      assertThat(e.getMessage()).isEqualTo("Not called from the SynchronizationContext");

      this.command = command;
    assertThat(executorService.delay)

    private ScheduledExecutorService delegate = TestingExecutors.noOpScheduledExecutor();
    assertSame(sideThread, task1Thread.get());
  @Mock
          return null;
    // syncContext is not draining, but the current thread is not in the context
        .isEqualTo(executorService.unit.convert(10, TimeUnit.SECONDS));
          return null;
        long delay, TimeUnit unit) {
    final CountDownLatch sideThreadDone = new CountDownLatch(1);
        public Void answer(InvocationOnMock invocation) {
    verify(task1).run();
  }
import static org.mockito.Mockito.inOrder;
    sideThread.join();
    ScheduledHandle handle =
    assertThat(executorService.delay)
    syncContext.executeLater(task1);
    // task2.
          task1Running.countDown();
    MockScheduledExecutorService executorService = new MockScheduledExecutorService();
          throw e;

    // This will do nothing because task1 is running until task1Proceed is set
    verify(task2, never()).run();
    ScheduledHandle handle =



    executorService.command.run();
import java.util.concurrent.atomic.AtomicReference;
import java.time.Duration;
        }
import org.junit.Rule;
            assertTrue(task1Proceed.await(5, TimeUnit.SECONDS));

    assertTrue(sideThreadDone.await(5, TimeUnit.SECONDS));
    // drain() on the side thread has returned, which runs task2
        @Override
    final AtomicReference<Thread> task1Thread = new AtomicReference<>();
    assertThat(executorService.delay)
      };
    handle.cancel();
            task2Handle.cancel();
    verify(task1, never()).run();
    assertThat(handle.isPending()).isFalse();
    ScheduledHandle handle =
 */
      return future = super.schedule(command, delay, unit);
    // Enqueue task3 following task2
        @Override
  @Test
      this.unit = unit;
    inOrder.verify(task1).run();
        public void run() {
    assertThat(handle.isPending()).isTrue();
    syncContext.executeLater(task3);
import static org.mockito.Mockito.never;
    doAnswer(new Answer<Void>() {
          task1Running.countDown();

      }).when(task2).run();
          taskSuccess.set(true);
    assertThat(executorService.future.isCancelled()).isTrue();
        @Override
    assertThat(task1Running.await(5, TimeUnit.SECONDS)).isTrue();
import org.junit.Test;
        }

  @Test
import java.util.concurrent.TimeUnit;
  private final SynchronizationContext syncContext = new SynchronizationContext(

      fail("Should throw");
    executorService.command.run();
    assertThat(handle.isPending()).isTrue();


    sideThread.start();
    MockScheduledExecutorService executorService = new MockScheduledExecutorService();
  public void multiThread() throws Exception {

import org.mockito.InOrder;
  @Test

            assertTrue(task1Proceed.await(5, TimeUnit.SECONDS));
    verify(task1, never()).run();

    } catch (IllegalStateException e) {
      new Thread.UncaughtExceptionHandler() {
    executorService.command.run();
    assertTrue(task1Added.await(5, TimeUnit.SECONDS));
        @Override
    assertThat(handle.isPending()).isFalse();
  private Runnable task3;
          syncContext.throwIfNotInThisSynchronizationContext();
  @Test
    final LinkedBlockingQueue<ScheduledHandle> task2HandleQueue = new LinkedBlockingQueue<>();

          syncContext.executeLater(task1);
    TimeUnit unit;
    }
  }
        public Void answer(InvocationOnMock invocation) {
        @Override
    executorService.command.run();
          task1Thread.set(Thread.currentThread());
    doAnswer(new Answer<Void>() {
  @IgnoreJRERequirement

        syncContext.scheduleWithFixedDelay(task1, Duration.ofSeconds(10),
 *
          task1Running.countDown();
      return future = super.scheduleWithFixedDelay(command, intialDelay, delay, unit);
            assertThat(task2Handle = task2HandleQueue.poll(5, TimeUnit.SECONDS)).isNotNull();

 * you may not use this file except in compliance with the License.
          task2Thread.set(Thread.currentThread());
import java.util.concurrent.LinkedBlockingQueue;
import com.google.common.util.concurrent.testing.TestingExecutors;
  public void scheduledHandle_cancelRacesWithTimerExpiration() throws Exception {
        syncContext.schedule(task1, Duration.ofSeconds(10), executorService);
        .isEqualTo(executorService.unit.convert(10, TimeUnit.SECONDS));
        }
          uncaughtErrors.add(e);
    assertThat(handle.isPending()).isFalse();

      this.unit = unit;
    MockScheduledExecutorService executorService = new MockScheduledExecutorService();
    ScheduledHandle handle = syncContext.schedule(task1, -1, TimeUnit.NANOSECONDS, executorService);

import org.mockito.Mock;
    // throwIfNotInThisSynchronizationContext() didn't throw in task1
 *
    @Override public ScheduledFuture<?> schedule(Runnable command, long delay, TimeUnit unit) {
          sideThreadDone.countDown();
    InOrder inOrder = inOrder(task1, task2, task3);

    } catch (IllegalStateException e) {


    inOrder.verify(task2).run();
    verify(task3).run();
    final CountDownLatch task1Running = new CountDownLatch(1);
    assertThat(handle.isPending()).isFalse();
 * Licensed under the Apache License, Version 2.0 (the "License");
    task2HandleQueue.add(handle);
    final CountDownLatch task1Proceed = new CountDownLatch(1);
  public void scheduleHandle_cancel() {
          task1Done.set(true);
    verify(task1).run();
    syncContext.executeLater(task1);
  }
    Thread sideThread = new Thread() {
 * You may obtain a copy of the License at
/**

    inOrder.verify(task3).run();
  @Mock
    syncContext.drain();


  public void singleThread() {
  @Mock

        @Override
      }).when(task1).run();
  }
          try {
          syncContext.drain();
    executorService.command.run();


import static org.mockito.Mockito.doAnswer;

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.


    }
  @After public void tearDown() {
  public void throwIfNotInThisSynchronizationContext() throws Exception {
        .isEqualTo(executorService.unit.convert(110, TimeUnit.NANOSECONDS));
  @Rule
  }
      };
    inOrder.verify(task3).run();
  public void taskThrows() {
    syncContext.executeLater(task3);

 *
    syncContext.executeLater(task2);
    }
  // Test that a scheduled task is cancelled after the timer has expired on the
        public Void answer(InvocationOnMock invocation) {
import org.junit.runners.JUnit4;
          }
      }).when(task1).run();
    MockScheduledExecutorService executorService = new MockScheduledExecutorService();
    assertSame(sideThread, task2Thread.get());
 * Unit tests for {@link SynchronizationContext}.
    final RuntimeException e = new RuntimeException("Simulated");
    InOrder inOrder = inOrder(task1, task2);
        .isEqualTo(executorService.unit.convert(110, TimeUnit.NANOSECONDS));
    syncContext.drain();
            throw new RuntimeException(e);
  @Test
    MockScheduledExecutorService executorService = new MockScheduledExecutorService();
    final AtomicReference<Thread> task2Thread = new AtomicReference<>();
        }
    ScheduledHandle handle = syncContext.schedule(task2, 10, TimeUnit.NANOSECONDS, executorService);
import static org.junit.Assert.assertTrue;

    assertThat(handle.isPending()).isTrue();
          try {
          }
        public void uncaughtException(Thread t, Throwable e) {
    inOrder.verify(task1).run();

    InOrder inOrder = inOrder(task1, task2, task3);
    assertThat(handle.isPending()).isTrue();
import java.util.concurrent.ScheduledExecutorService;
        }
        syncContext.schedule(task1, 110, TimeUnit.NANOSECONDS, executorService);
      assertThat(e.getMessage()).isEqualTo("Not called from the SynchronizationContext");
    syncContext.drain();
    // Make sure task1 is running and blocking the execution
        public void run() {
          task1Added.countDown();

import org.mockito.junit.MockitoRule;
  }
  private Runnable task2;
    assertThat(taskSuccess.get()).isTrue();
          }
    ScheduledFuture<?> future;
      fail("Should throw");
  }
 * Unless required by applicable law or agreed to in writing, software

    syncContext.drain();
    assertTrue(task1Running.await(5, TimeUnit.SECONDS));
    }

    assertThat(executorService.delay)
 * Copyright 2016 The gRPC Authors
            ScheduledHandle task2Handle;
  // ScheduledExecutorService, but before the task is run.
    assertThat(handle.isPending()).isTrue();

    final CountDownLatch task1Running = new CountDownLatch(1);
          sideThreadDone.countDown();
    }
 * limitations under the License.
    verify(task1, never()).run();

    long delay;
          return null;

    verify(task1).run();
    // Let task1 finish
import org.mockito.stubbing.Answer;
      }).when(task1).run();

  private final BlockingQueue<Throwable> uncaughtErrors = new LinkedBlockingQueue<>();
    assertThat(handle.isPending()).isFalse();
    final AtomicBoolean taskSuccess = new AtomicBoolean(false);

      this.delay = delay;
    verify(task1, never()).run();
    @Override public ScheduledExecutorService delegate() {
      }).when(task2).run();
            Duration.ofSeconds(10), executorService);
    // Wait until sideThread is done, which would have finished task1 and task3, while skipping
        syncContext.schedule(task1, 110, TimeUnit.NANOSECONDS, executorService);
    inOrder.verifyNoMoreInteractions();
        public Void answer(InvocationOnMock invocation) {
        @Override
  }
        @Override
    syncContext.drain();
    doAnswer(new Answer<Void>() {
        public Void answer(InvocationOnMock invocation) {
    final CountDownLatch task1Proceed = new CountDownLatch(1);
    syncContext.executeLater(task3);

    // Timer expires. task2 will be enqueued, but blocked by task1
      this.command = command;
    assertThat(uncaughtErrors).isEmpty();
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.SynchronizationContext.ScheduledHandle;
    Thread sideThread = new Thread() {
import java.util.concurrent.ScheduledFuture;
    final CountDownLatch sideThreadDone = new CountDownLatch(1);
@RunWith(JUnit4.class)
  @IgnoreJRERequirement
    // syncContext is draining, but the current thread is not in the context
          try {
import static org.junit.Assert.fail;
  @Test
  }
    assertThat(task1Running.await(5, TimeUnit.SECONDS)).isTrue();
package io.grpc;
          } catch (InterruptedException e) {
    task1Proceed.countDown();
  public void schedule() {
  private Runnable task1;
