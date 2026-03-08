

    this.task = checkNotNull(task, "task");
 * You may obtain a copy of the License at
  public String toString() {



  }
 * limitations under the License.
import java.util.logging.Level;
import static com.google.common.base.Preconditions.checkNotNull;
      task.run();
/**
  private static final Logger log = Logger.getLogger(LogExceptionRunnable.class.getName());
      log.log(Level.SEVERE, "Exception while executing runnable " + task, t);
 */
  @Override
  @Override
    }
    return "LogExceptionRunnable(" + task + ")";
 * Copyright 2016 The gRPC Authors
 * A simple wrapper for a {@link Runnable} that logs any exception thrown by it, before
public final class LogExceptionRunnable implements Runnable {
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
    try {
import com.google.common.base.Throwables;
  }
      throw new AssertionError(t);
 * re-throwing it.
  }
 * Unless required by applicable law or agreed to in writing, software
import java.util.logging.Logger;
package io.grpc.internal;
  public LogExceptionRunnable(Runnable task) {
 *
    } catch (Throwable t) {

 * you may not use this file except in compliance with the License.
 * Licensed under the Apache License, Version 2.0 (the "License");
      Throwables.throwIfUnchecked(t);
/*
 */
 *     http://www.apache.org/licenses/LICENSE-2.0
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  private final Runnable task;

  public void run() {
 * See the License for the specific language governing permissions and

 *

}
