 * <p>It doesn't own any thread.  Tasks are run from caller's or caller-provided threads.
 * limitations under the License.
    this.uncaughtExceptionHandler =

        return;
 * <ul>
      public void run() {

      // must check queue again here to catch any added prior to clearing drainingThread
import static io.grpc.TimeUtils.convertToNanos;
      }
 *
  public final ScheduledHandle schedule(
import javax.annotation.concurrent.ThreadSafe;
import static com.google.common.base.Preconditions.checkState;
/*
  /**
   * #executeLater} in the lock, and call {@link #drain} outside the lock.
    } while (!queue.isEmpty());
    do {
   * @param task the task being scheduled
        }
    ManagedRunnable(Runnable task) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        task.run();
     * running nor been cancelled.
   * SynchronizationContext} as which the task was scheduled in.
      runnable.isCancelled = true;


   * @param timerService the {@code ScheduledExecutorService} that provides delayed execution
import java.util.concurrent.ConcurrentLinkedQueue;
 * <p>Conceptually, it is fairly accurate to think of {@code SynchronizationContext} like a cheaper
    public boolean isPending() {

   * been run, this method will trigger them to be run before the given task.  This is equivalent to
   */
  public SynchronizationContext(UncaughtExceptionHandler uncaughtExceptionHandler) {
import static com.google.common.base.Preconditions.checkNotNull;

      }, delay, unit);
   */
  }
   * Throw {@link IllegalStateException} if this method is not called from this synchronization
import java.util.concurrent.atomic.AtomicReference;
 * Copyright 2018 The gRPC Authors
   * have been or will eventually be run, while not requiring any more calls to {@code drain()}.
  }
  }
  }
      final Runnable task, Duration delay, ScheduledExecutorService timerService) {
          }
  private final Queue<Runnable> queue = new ConcurrentLinkedQueue<>();

        hasStarted = true;
  public final ScheduledHandle schedule(
          execute(runnable);
   * Allows the user to check the status and/or cancel a task scheduled by {@link #schedule}.
   * Otherwise do nothing.
  }
      @Override
 */
   * calling {@link #executeLater} immediately followed by {@link #drain}.
   */

 *
   * @param delay the delay
 * You may obtain a copy of the License at
   *
    public void cancel() {
            + ")";
   *
      future.cancel(false);
      try {
   * @param unit the time unit for the delay
   */
   *
 *
@ThreadSafe

    return scheduleWithFixedDelay(task, convertToNanos(initialDelay), convertToNanos(delay),
        while ((runnable = queue.poll()) != null) {
        drainingThread.set(null);
      // The task may have been cancelled after timerService calls SynchronizationContext.execute()
   * <p>This is useful for cases where you want to enqueue a task while under a lock of your own,
  public final void executeLater(Runnable runnable) {

 * @since 1.17.0
 *        and {@link #executeLater}.</li>

  /**
    ScheduledFuture<?> future = timerService.scheduleWithFixedDelay(new Runnable() {
  @Override
          } catch (Throwable t) {
 *    <li>Non-reentrancy.  If a task running in a synchronization context executes or schedules
    private final ScheduledFuture<?> future;
   * @param delay the delay after the first run.
 *        between them. </li>
   * @return an object for checking the status and/or cancel the scheduled task
        public String toString() {
    }
      @Override
  /**
 *     http://www.apache.org/licenses/LICENSE-2.0
    drain();
import java.util.concurrent.ScheduledExecutorService;
   * @param initialDelay the delay before the first run
            uncaughtExceptionHandler.uncaughtException(Thread.currentThread(), t);
  public final ScheduledHandle scheduleWithFixedDelay(
 * A synchronization context is a queue of tasks that run in sequence.  It offers following
/**

  }

 *        another task in the same synchronization context, the latter task will never run
   * @param task the task being scheduled
    final ManagedRunnable runnable = new ManagedRunnable(task);
            runnable.run();
  private final AtomicReference<Thread> drainingThread = new AtomicReference<>();
 */
  }

      this.task = checkNotNull(task, "task");
   * @param unit the time unit for the delay
 * guarantees:
    checkState(Thread.currentThread() == drainingThread.get(),
 * <p>This class is thread-safe.
  }
     */
    return schedule(task, convertToNanos(delay), TimeUnit.NANOSECONDS, timerService);
  /**
      return !(runnable.hasStarted || runnable.isCancelled);
    }
public final class SynchronizationContext implements Executor {
      this.future = checkNotNull(future, "future");
   *
  public final void drain() {
    @Override
   * but don't want the tasks to be run under your lock (for fear of deadlock).  You can call {@link
      if (!isCancelled) {
   * Schedules a task to be added and run via {@link #execute} after an initial delay and then
    /**
 *    <li>Ordering.  Tasks are run in the same order as they are submitted via {@link #execute}
 * are held when calling the context. So it is encouraged to avoid mixing locks and synchronization
 * </ul>
      // but before the runnable is actually run.  We must guarantee that the task will not be run
      final Runnable task, Duration initialDelay, Duration delay,
   *
      }
   * Schedules a task to be added and run via {@link #execute} after a delay.
      }
   * context.
   * Run all tasks in the queue in the current thread, if no other thread is running this method.
}    }, initialDelay, delay, unit);
        TimeUnit.NANOSECONDS, timerService);
    boolean hasStarted;
   */
   * <p>This class is NOT thread-safe.  All methods must be run from the same {@link
      final Runnable task, long delay, TimeUnit unit, ScheduledExecutorService timerService) {
import java.time.Duration;
 * See the License for the specific language governing permissions and
import java.lang.Thread.UncaughtExceptionHandler;
        public void run() {
  /**
   *        what's documented on {@link UncaughtExceptionHandler#uncaughtException}, the thread is
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/11657")
      ScheduledExecutorService timerService) {

  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/11657")
    /**

    final Runnable task;
          return task.toString() + "(scheduled in SynchronizationContext)";
 * Unless required by applicable law or agreed to in writing, software
    final ManagedRunnable runnable = new ManagedRunnable(task);
   */
 * context except via {@link #executeLater}.
   * @param uncaughtExceptionHandler handles exceptions thrown out of the tasks.  Different from
   * Adds a task that will be run when {@link #drain} is called.
    executeLater(task);
        "Not called from the SynchronizationContext");
  }
 * Licensed under the Apache License, Version 2.0 (the "License");
   */
      // in this case.
   *
import java.util.Queue;
          try {
        @Override
 *
   * <p>Upon returning, it guarantees that all tasks submitted by {@code #executeLater} before it
        }

 *    <li>Serialization.  Tasks are run in sequence and establish a happens-before relationship

     * Cancel the task if it's still {@link #isPending pending}.
 *
    return new ScheduledHandle(runnable, future);
   * @return an object for checking the status and/or cancel the scheduled task
      if (!drainingThread.compareAndSet(null, Thread.currentThread())) {
   *
 * you may not use this file except in compliance with the License.
import java.util.concurrent.TimeUnit;
    public void run() {
   * inline.  If there are tasks that are previously queued by {@link #executeLater} but have not
      this.runnable = checkNotNull(runnable, "runnable");
  /**
    ScheduledFuture<?> future = timerService.schedule(new Runnable() {
        }

     */
      public String toString() {
   * repeated after the delay until cancelled.
    }
      }
  private final UncaughtExceptionHandler uncaughtExceptionHandler;
 * tasks). Both use a queue for tasks that are run in order and neither guarantee that tasks have
  public static final class ScheduledHandle {
   * @param timerService the {@code ScheduledExecutorService} that provides delayed execution
  public final ScheduledHandle scheduleWithFixedDelay(
     * Returns {@code true} if the task will eventually run, meaning that it has neither started
  /**
      final Runnable task, long initialDelay, long delay, TimeUnit unit,
   *
import java.util.concurrent.ScheduledFuture;
  }
package io.grpc;
    return new ScheduledHandle(runnable, future);

  private static class ManagedRunnable implements Runnable {
  public final void execute(Runnable task) {
        @Override
      ScheduledExecutorService timerService) {
 * {@code Executors.newSingleThreadExecutor()} when used for synchronization (not long-running


 *        inline.  It will instead be queued and run only after the current task has returned.</li>
    queue.add(checkNotNull(runnable, "runnable is null"));
        execute(runnable);
 *
  }
    boolean isCancelled;
  public void throwIfNotInThisSynchronizationContext() {
        return task.toString() + "(scheduled in SynchronizationContext with delay of " + delay
  /**
 * completed before returning from {@code execute()}. However, the behavior does diverge if locks
   * Creates a SynchronizationContext.
      }
 *
        Runnable runnable;
    }

      } finally {
    private ScheduledHandle(ManagedRunnable runnable, ScheduledFuture<?> future) {
 * distributed under the License is distributed on an "AS IS" BASIS,
   */
 *
        checkNotNull(uncaughtExceptionHandler, "uncaughtExceptionHandler");
    private final ManagedRunnable runnable;

   *        not terminated when the handler is called.
    }
   * Adds a task and run it in this synchronization context as soon as possible.  The task may run
import java.util.concurrent.Executor;
