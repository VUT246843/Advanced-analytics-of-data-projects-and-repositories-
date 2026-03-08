  @Override
   *
}
      }

            // This case can only be reached if 'this' was not currently running, and we failed to
    }
    }

      log.log(Level.SEVERE, "FieldUpdaterAtomicHelper failed", t);
    public abstract void runStateSet(SerializingExecutor obj, int newValue);
    if (atomicHelper.runStateCompareAndSet(this, STOPPED, RUNNING)) {
    } catch (Throwable t) {
    @Override
      helper =
  }
      while (oldExecutor == executor && (r = runQueue.poll()) != null ) {
 * you may not use this file except in compliance with the License.
import java.util.logging.Logger;



          atomicHelper.runStateSet(this, STOPPED);
 *
    AtomicHelper helper;
          // Log it and keep going.
 * Executor ensuring that all {@link Runnable} tasks submitted are executed in order
public final class SerializingExecutor implements Executor, Runnable {
          obj.runState = update;

      synchronized (obj) {
          if (removable != null) {
      }
        try {
  }

import com.google.common.base.Preconditions;
/**
  }
        obj.runState = newValue;
 * distributed under the License is distributed on an "AS IS" BASIS,
    this.executor = executor;
            // throw if the item to remove is null.  If removable is present in the queue twice,
    } finally {

        AtomicIntegerFieldUpdater<SerializingExecutor> runStateUpdater) {
 * Unless required by applicable law or agreed to in writing, software
  /** A list of Runnables to be run in order. */
import java.util.concurrent.Executor;
    @Override
  public void execute(Runnable r) {
 * You may obtain a copy of the License at
          log.log(Level.SEVERE, "Exception while executing runnable " + r, e);

   */
    this.executor = executor;
    runQueue.add(checkNotNull(r, "'r' must not be null."));
              AtomicIntegerFieldUpdater.newUpdater(SerializingExecutor.class, "runState"));
  /** Underlying executor that all submitted Runnable objects are run on. */
   * visible to this SerializingExecutor executor.
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
   * before it, and using the {@code executor} passed to the constructor.     .
        return false;
        if (!success) {
        }

    @Override
      return runStateUpdater.compareAndSet(obj, expect, update);
 */
    schedule(r);
    Preconditions.checkNotNull(executor, "'executor' must not be null.");
  private static final Logger log =
      } finally {
package io.grpc.internal;
    public void runStateSet(SerializingExecutor obj, int newValue) {
    Preconditions.checkNotNull(executor, "'executor' must not be null.");
    }
    private final AtomicIntegerFieldUpdater<SerializingExecutor> runStateUpdater;
    public void runStateSet(SerializingExecutor obj, int newValue) {
        executor.execute(this);
 * Licensed under the Apache License, Version 2.0 (the "License");

    try {
 * limitations under the License.
          }
   * Only call this from this SerializingExecutor Runnable, so that the executor is immediately
  /**
            runQueue.remove(removable);
    try {

      Logger.getLogger(SerializingExecutor.class.getName());
      schedule(null);
      }
          r.run();
  }
    public abstract boolean runStateCompareAndSet(SerializingExecutor obj, int expect, int update);
  }
 *
            // reschedule.  The item should still be in the queue for removal.
        // our caller deems it recoverable we won't be stuck.
    }
  }
  // synchronized implementation.
  private void schedule(@Nullable Runnable removable) {
      // we didn't enqueue anything but someone else did.
  private final Queue<Runnable> runQueue = new ConcurrentLinkedQueue<>();
  public SerializingExecutor(Executor executor) {


    return helper;
        // It is possible that at this point that there are still tasks in
  // reflection API that triggers a NoSuchFieldException. When this occurs, fallback to a
import java.util.concurrent.ConcurrentLinkedQueue;
      atomicHelper.runStateSet(this, STOPPED);
  private Executor executor;
 * using the provided {@link Executor}, and serially such that no two will ever be

  private static AtomicHelper getAtomicHelper() {
  }
    }

  private static final int RUNNING = -1;
      try {
  /**
        success = true;

    }
    public boolean runStateCompareAndSet(SerializingExecutor obj, int expect, int update) {
            // This is important to run in case of RejectedExecutionException, so that future calls
  // When using Atomic*FieldUpdater, some Samsung Android 5.0.x devices encounter a bug in their JDK
   * */

  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * @param executor Executor in which tasks should be run. Must not be null.
        } catch (RuntimeException e) {
 * See the License for the specific language governing permissions and
    public boolean runStateCompareAndSet(SerializingExecutor obj, int expect, int update) {
            // the wrong one may be removed.  It doesn't seem possible for this case to exist today.
import java.util.Queue;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
      this.runStateUpdater = runStateUpdater;
import java.util.logging.Level;
      Executor oldExecutor = executor;

  private abstract static class AtomicHelper {
        }
        // the queue, it would be nice to keep trying but the error may not

      helper = new SynchronizedAtomicHelper();
   */

    @Override
          return true;
          new FieldUpdaterAtomicHelper(
    }
        }
  private static final AtomicHelper atomicHelper = getAtomicHelper();

    Runnable r;
      synchronized (obj) {
  @Override
 * Copyright 2014 The gRPC Authors
        if (obj.runState == expect) {
 * running at the same time.
  public void run() {
    }
// TODO(madongfly): figure out a way to not expose it or move it to transport package.
import static com.google.common.base.Preconditions.checkNotNull;
   * Creates a SerializingExecutor, running tasks using {@code executor}.
      }

   * Runs the given runnable strictly after all Runnables that were submitted
    private FieldUpdaterAtomicHelper(
  /**
  }
      runStateUpdater.set(obj, newValue);
      boolean success = false;
  private static final class FieldUpdaterAtomicHelper extends AtomicHelper {
  private static final class SynchronizedAtomicHelper extends AtomicHelper {
    }
  private volatile int runState = STOPPED;
  private static final int STOPPED = 0;
/*
  public void setExecutor(Executor executor) {
        // be recoverable.  So we update our state and propagate so that if
            // to execute don't succeed and accidentally run a previous runnable.
    if (!runQueue.isEmpty()) {
            // ConcurrentLinkedQueue claims that null elements are not allowed, but seems to not
import javax.annotation.Nullable;
 */
