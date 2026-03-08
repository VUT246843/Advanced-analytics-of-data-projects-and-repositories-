
   * of received responses.
   * Useful for triggering a subset of the benchmark in a profiler.
   * Measure throughput of unary calls. The calls are already running, we just observe a counter
    System.exit(0);
import org.openjdk.jmh.annotations.Setup;
 * limitations under the License.
import org.openjdk.jmh.annotations.State;

/**
public class UnaryCallQpsBenchmark extends AbstractBenchmark {
@Fork(1)
  @TearDown(Level.Trial)
    Thread.sleep(1001);
/*
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
 *
   * Stop the running calls then stop the server and client channels.
 */
import org.openjdk.jmh.annotations.Benchmark;
    public void clean() {
  @Setup(Level.Trial)
    // No need to do anything, just sleep here.
import org.openjdk.jmh.annotations.Fork;
        MessageSize.SMALL,
      return callCounter.get();
    bench.teardown();
 */
  public void teardown() throws Exception {
   */
      callCounter.set(0);
        ChannelType.NIO,

@State(Scope.Benchmark)
  private static AtomicLong callCounter;
    startUnaryCalls(maxConcurrentStreams, callCounter, completed, 1);
 * You may obtain a copy of the License at


  /**
    super.setup(ExecutorType.DIRECT,
    Thread.sleep(5000);
        maxConcurrentStreams,
  public int maxConcurrentStreams = 100;
    }
   * in the benchmark method.
import org.openjdk.jmh.annotations.Level;
 * distributed under the License is distributed on an "AS IS" BASIS,
   */

   */
    }
  public static class AdditionalCounters {
    callCounter = new AtomicLong();
  @Param({"1", "2", "4", "8"})

    completed = new AtomicBoolean();
import java.util.concurrent.atomic.AtomicLong;

    public long callsPerSecond() {
    bench.setup();
    UnaryCallQpsBenchmark bench = new UnaryCallQpsBenchmark();
 *     http://www.apache.org/licenses/LICENSE-2.0
  /**
   */
        FlowWindowSize.LARGE,


 * Unless required by applicable law or agreed to in writing, software
  @State(Scope.Thread)
   * Use an AuxCounter so we can measure that calls as they occur without consuming CPU
import org.openjdk.jmh.annotations.AuxCounters;
  }
  public void setup() throws Exception {

import org.openjdk.jmh.annotations.TearDown;
  @AuxCounters
   * Setup with direct executors, small payloads and a large flow control window.
  /**
  @Param({"10", "100", "1000"})

 * Copyright 2014 The gRPC Authors
    super.teardown();
import java.util.concurrent.atomic.AtomicBoolean;
import org.openjdk.jmh.annotations.Scope;
  public int channelCount = 4;
package io.grpc.benchmarks.netty;
    completed.set(true);
 * you may not use this file except in compliance with the License.
import org.openjdk.jmh.annotations.Param;
   */
  /**
  public static void main(String[] argv) throws Exception {
        ExecutorType.DIRECT,
        MessageSize.SMALL,
 * See the License for the specific language governing permissions and
 * Benchmark using configuration intended to allow maximum QPS for unary calls.
  }
    @Setup(Level.Iteration)

  private AtomicBoolean completed;
  /**
    Thread.sleep(30000);
  @Override
}
  }
  @Benchmark
 *
 *
  public void unary(AdditionalCounters counters) throws Exception {
        channelCount);
  }
