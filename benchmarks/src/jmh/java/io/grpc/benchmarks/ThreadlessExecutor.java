 * You may obtain a copy of the License at
}
   */
 * you may not use this file except in compliance with the License.
final class ThreadlessExecutor implements Executor {

  }

/*
 * distributed under the License is distributed on an "AS IS" BASIS,

  public void execute(Runnable runnable) {
      runnable = queue.poll();
    }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
 *
 * See the License for the specific language governing permissions and
      }
    Runnable runnable = queue.take();
   * Waits until there is a Runnable, then executes it and all queued Runnables after it.
import java.util.concurrent.Executor;
 */
  /**
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
        throw new RuntimeException("Runnable threw exception", t);
  @Override
 * Unless required by applicable law or agreed to in writing, software
import java.util.concurrent.BlockingQueue;
  private final BlockingQueue<Runnable> queue = new LinkedBlockingQueue<Runnable>();
 *     http://www.apache.org/licenses/LICENSE-2.0
      } catch (Throwable t) {

package io.grpc.benchmarks;
 * limitations under the License.

      try {
    queue.add(runnable);
  public void waitAndDrain() throws InterruptedException {
 * Copyright 2018, gRPC Authors All rights reserved.
 *
        runnable.run();
import java.util.concurrent.LinkedBlockingQueue;
    while (runnable != null) {
