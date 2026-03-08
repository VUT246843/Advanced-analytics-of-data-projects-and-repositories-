 * you may not use this file except in compliance with the License.
    public void run() {

  @OutputTimeUnit(TimeUnit.NANOSECONDS)

    public void run() {


      val++;
    phaser.arriveAndAwaitAdvance();
    executor.execute(phaserRunnable);

import java.util.concurrent.ExecutorService;
  }
package io.grpc.internal;
 * <p>Since this is a microbenchmark, don't actually believe the numbers in a strict sense. Instead,
  private Executor executor = new SerializingExecutor(executorService);


  @Benchmark

    if (!executorService.awaitTermination(1, TimeUnit.SECONDS)) {
  }
      throw new AssertionError();
 * it is a gauge that the code is behaving roughly as expected, to increase confidence that our
 */
  private static class IncrRunnable implements Runnable {
  private final IncrRunnable incrRunnable = new IncrRunnable();
  private ExecutorService executorService = Executors.newSingleThreadExecutor();
  /**
  }
import org.openjdk.jmh.annotations.Scope;
  @TearDown
import org.openjdk.jmh.annotations.State;
    phaser.arriveAndAwaitAdvance();
 * Licensed under the Apache License, Version 2.0 (the "License");
import org.openjdk.jmh.annotations.Benchmark;
import java.util.concurrent.Executor;
    if (incrRunnable.val != 500) {
 *
   */
  @OutputTimeUnit(TimeUnit.NANOSECONDS)
import org.openjdk.jmh.annotations.OutputTimeUnit;
      throw new RuntimeException("executor failed to shut down in a timely fashion");
import org.openjdk.jmh.annotations.BenchmarkMode;
  @Benchmark
import org.openjdk.jmh.annotations.Mode;

 * You may obtain a copy of the License at
import java.util.concurrent.Phaser;
  public void oneRunnableLatency() throws Exception {
}
 * helpfully it pushes the implementation, which should weed out many multithreading bugs.
 * SerializingExecutor benchmark.
  private final Runnable phaserRunnable = new Runnable() {
  private final Phaser phaser = new Phaser(2);
 * distributed under the License is distributed on an "AS IS" BASIS,
    int val;
    }
 * limitations under the License.
/**
@State(Scope.Thread)
    for (int i = 0; i < 500; i++) {
  public void tearDown() throws Exception {
 * Unless required by applicable law or agreed to in writing, software
  };
  @BenchmarkMode(Mode.SampleTime)
 *
    incrRunnable.val = 0;
    }
 *
import java.util.concurrent.TimeUnit;
import org.openjdk.jmh.annotations.TearDown;
 *     http://www.apache.org/licenses/LICENSE-2.0
 * See the License for the specific language governing permissions and
  @BenchmarkMode(Mode.SampleTime)
 *
    }
 * Copyright 2017 The gRPC Authors
    @Override

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      phaser.arrive();
 * understanding of the code is correct (and will behave as expected in other cases). Even more
    }
   * Queue many runnables, to better see queuing/consumption cost instead of just context switch.
    executor.execute(phaserRunnable);
      executor.execute(incrRunnable);
import java.util.concurrent.Executors;
    }
  }
/*
public class SerializingExecutorBenchmark {
    @Override
 */
  public void manyRunnables() throws Exception {
    executorService.shutdownNow();

