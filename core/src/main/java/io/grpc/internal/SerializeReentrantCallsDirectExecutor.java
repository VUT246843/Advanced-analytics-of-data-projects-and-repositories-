 * <p>This class is not thread-safe.
class SerializeReentrantCallsDirectExecutor implements Executor {
import com.google.common.base.Preconditions;
        }
 * Licensed under the Apache License, Version 2.0 (the "License");
    }
      try {

        task.run();
 * Executes a task directly in the calling thread, unless it's a reentrant call in which case the
import java.util.logging.Level;
 */
    if (taskQueue == null) {
      enqueue(task);
    }
    Preconditions.checkNotNull(task, "'task' must not be null.");
 *     http://www.apache.org/licenses/LICENSE-2.0

 * Copyright 2015 The gRPC Authors
    } else {
  private static final Logger log =

 *
      }
 * <p>The {@code Executor} assumes that reentrant calls are rare and its fast path is thus
  private void completeQueuedTasks() {
/**
  public void execute(Runnable task) {
package io.grpc.internal;
          completeQueuedTasks();
  }
  private void enqueue(Runnable r) {
    while ((task = taskQueue.poll()) != null) {
 * distributed under the License is distributed on an "AS IS" BASIS,
      }
  }
 *
 * Unless required by applicable law or agreed to in writing, software
  }
    Runnable task = null;

      } finally {
 * optimized for that - avoiding queuing and additional object creation altogether.

        task.run();
        if (taskQueue != null) {
    taskQueue.add(r);
      } catch (Throwable t) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 */
      } catch (Throwable t) {
  @Override
      taskQueue = new ArrayDeque<>(4);
      Logger.getLogger(SerializeReentrantCallsDirectExecutor.class.getName());
  private boolean executing;

 *
  // Lazily initialized if a reentrant call is detected.
      executing = true;
  private ArrayDeque<Runnable> taskQueue;
import java.util.concurrent.Executor;

}
import java.util.logging.Logger;
        executing = false;
    if (!executing) {
 *
 * See the License for the specific language governing permissions and
 * you may not use this file except in compliance with the License.
        log.log(Level.SEVERE, "Exception while executing runnable " + task, t);

 * task is enqueued and executed once the calling task completes.
    }
      try {
 * You may obtain a copy of the License at
        log.log(Level.SEVERE, "Exception while executing runnable " + task, t);
 *
/*
        // Log it and keep going
 * limitations under the License.
import java.util.ArrayDeque;
