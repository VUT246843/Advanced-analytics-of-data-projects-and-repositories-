        MessageSize.SMALL,
        FlowWindowSize.MEDIUM,
    record.set(false);
    @Setup(Level.Iteration)
 * You may obtain a copy of the License at
 * See the License for the specific language governing permissions and
  @Benchmark
    }
  public int channelCount = 1;
    }
      return callCounter.get();
    super.setup(ExecutorType.DIRECT,
import java.util.concurrent.TimeUnit;
    latch = startStreamingCalls(maxConcurrentStreams, callCounter, record, completed, 1);
  public void pingPong(AdditionalCounters counters) throws Exception {
 * ping-pong messages.
        channelCount);
 * Licensed under the Apache License, Version 2.0 (the "License");
import org.openjdk.jmh.annotations.Level;
 * Copyright 2015 The gRPC Authors

  /**
import org.openjdk.jmh.annotations.Fork;
  private AtomicBoolean completed;
/*

import java.util.concurrent.CountDownLatch;


    completed = new AtomicBoolean();

    callCounter = new AtomicLong();
   * Stop the running calls then stop the server and client channels.
   */
  @AuxCounters
 * Benchmark measuring messages per second using a set of permanently open duplex streams which
      logger.warning("Failed to shutdown all calls.");
    System.exit(0);
import org.openjdk.jmh.annotations.Param;
 */
    completed.set(true);
 *
   */
@State(Scope.Benchmark)

 * you may not use this file except in compliance with the License.
   * Use an AuxCounter so we can measure that calls as they occur without consuming CPU
        ExecutorType.DIRECT,
    super.teardown();
 * limitations under the License.
   * of received responses.
        MessageSize.SMALL,
    record = new AtomicBoolean();

@Fork(1)
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Benchmark;
    bench.teardown();
    // No need to do anything, just sleep here.
    Thread.sleep(1001);
 *
import java.util.logging.Logger;
  private AtomicBoolean record;
        maxConcurrentStreams,
}
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
package io.grpc.benchmarks.netty;
  /**


public class StreamingPingPongsPerSecondBenchmark extends AbstractBenchmark {
  /**
        ChannelType.NIO,
  private static final Logger logger =
    public void clean() {
  /**
    }
import org.openjdk.jmh.annotations.Setup;
  private static AtomicLong callCounter;
    StreamingPingPongsPerSecondBenchmark bench = new StreamingPingPongsPerSecondBenchmark();
   * Setup with direct executors, small payloads and the default flow-control window.
import java.util.concurrent.atomic.AtomicBoolean;
   */
  @Param({"1", "10", "100", "1000"})
 */

  @Override
import org.openjdk.jmh.annotations.TearDown;
 *
   * Measure throughput of unary calls. The calls are already running, we just observe a counter
  }
  }
  }
  public void teardown() throws Exception {
  @Param({"1", "2", "4", "8"})
  @TearDown(Level.Trial)

 *     http://www.apache.org/licenses/LICENSE-2.0
  /**
    Thread.sleep(30000);
import org.openjdk.jmh.annotations.Scope;
    if (!latch.await(5, TimeUnit.SECONDS)) {
import java.util.concurrent.atomic.AtomicLong;
  public static void main(String[] argv) throws Exception {
      Logger.getLogger(StreamingPingPongsPerSecondBenchmark.class.getName());

  private CountDownLatch latch;

   * Useful for triggering a subset of the benchmark in a profiler.
   */
  public int maxConcurrentStreams = 1;
    public long pingPongsPerSecond() {
      callCounter.set(0);
 * Unless required by applicable law or agreed to in writing, software
  @Setup(Level.Trial)
  public static class AdditionalCounters {
  public void setup() throws Exception {
    record.set(true);
  }
/**
import org.openjdk.jmh.annotations.AuxCounters;
    bench.setup();
  @State(Scope.Thread)
   */
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
   * in the benchmark method.
