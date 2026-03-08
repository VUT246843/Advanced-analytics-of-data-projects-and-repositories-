
  private final Runner runner = new Runner();
    scheduler.forwardNanos(1);
    scheduler.forwardNanos(1);
    rescheduler.reschedule(1, TimeUnit.NANOSECONDS);
    assertTrue(runner.ran);
    assertFalse(runner.ran);
    rescheduler.reschedule(50, TimeUnit.NANOSECONDS);
  }
 * See the License for the specific language governing permissions and

      scheduler.getStopwatchSupplier().get());
    assertFalse(runner.ran);
 * Licensed under the Apache License, Version 2.0 (the "License");
import java.util.concurrent.TimeUnit;
    rescheduler.reschedule(1, TimeUnit.NANOSECONDS);
    @Override
    assertFalse(exec.executed);
  }
    assertFalse(runner.ran);
    boolean ran;
  private static final class Exec implements Executor {
      runner,
    assertTrue(exec.executed);
    assertFalse(runner.ran);
public class ReschedulerTest {
    public void execute(Runnable command) {
    assertTrue(runner.ran);
    assertFalse(exec.executed);

/**

 * You may obtain a copy of the License at
import org.junit.Test;
    assertFalse(runner.ran);
    assertFalse(exec.executed);
 *

  @Test
/*
  public void cancels() {
 *
    assertFalse(runner.ran);

      ran = true;
  @Test
  private final FakeClock scheduler = new FakeClock();
    scheduler.forwardNanos(1);
@RunWith(JUnit4.class)
import static org.junit.Assert.assertFalse;
 * you may not use this file except in compliance with the License.

 * distributed under the License is distributed on an "AS IS" BASIS,
    boolean executed;

  public void reschedules() {
package io.grpc.internal;
 * Unless required by applicable law or agreed to in writing, software
      scheduler.getScheduledExecutorService(),

  }
import java.util.concurrent.Executor;
    assertFalse(exec.executed);

    rescheduler.reschedule(1, TimeUnit.NANOSECONDS);
import static org.junit.Assert.assertTrue;
  }
    assertTrue(exec.executed);
    assertFalse(runner.ran);
  @Test
  }
import org.junit.runners.JUnit4;
  public void reschedulesShortDelay() {
import org.junit.runner.RunWith;
    assertFalse(exec.executed);

      exec,

    assertFalse(runner.ran);
  private final Exec exec = new Exec();
 * Tests for {@link Rescheduler}.
    scheduler.forwardNanos(50);


    assertFalse(runner.ran);
      executed = true;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertFalse(runner.ran);
 */
  private static final class Runner implements Runnable {
}
 */
    rescheduler.reschedule(1, TimeUnit.NANOSECONDS);

    rescheduler.cancel(/* permanent= */ false);
 * Copyright 2018 The gRPC Authors
    assertTrue(runner.ran);
    }
 *     http://www.apache.org/licenses/LICENSE-2.0
    assertFalse(runner.ran);
    assertFalse(runner.ran);
  @Test

  public void cancelPermanently() {
    assertFalse(runner.ran);
      command.run();
    rescheduler.reschedule(1, TimeUnit.NANOSECONDS);
  private final Rescheduler rescheduler = new Rescheduler(
    scheduler.forwardNanos(1);
    assertTrue(exec.executed);

 * limitations under the License.
    rescheduler.cancel(/* permanent= */ true);
    assertFalse(runner.ran);



  }
    assertFalse(runner.ran);

 *
    @Override
    public void run() {
    scheduler.forwardNanos(1);


  public void runs() {
  }
  @Test


    }
    rescheduler.reschedule(50, TimeUnit.NANOSECONDS);
