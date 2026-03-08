 * Copyright 2015 The gRPC Authors
import static io.grpc.benchmarks.qps.ClientConfiguration.ClientParam.CLIENT_PAYLOAD;
          System.err.println("Encountered an error in unaryCall. Status is " + status);
      return Math.round(nanos);
     * (see below). On the other hand calling System.nanoTime() a lot (especially from

          histogram.recordValue((end - start) / 1000);
        public void onCompleted() {


  }
    long latency50 = histogram.getValueAtPercentile(50);
import java.util.concurrent.Callable;
 * distributed under the License is distributed on an "AS IS" BASIS,
public class OpenLoopClient {
    ch.shutdown();
      stub.unaryCall(request, new StreamObserver<SimpleResponse>() {
     * different threads seems to impact its accuracy
      stub = BenchmarkServiceGrpc.newStub(checkNotNull(channel, "channel"));
      return histogram;
          .append("99%ile Latency (in micros):     ").append(latency99).append('\n')
        public void onNext(SimpleResponse value) {


import org.HdrHistogram.Histogram;
    if (config.histogramFile != null) {
import io.grpc.benchmarks.proto.BenchmarkServiceGrpc;
          newRpc(stub);

import static io.grpc.benchmarks.qps.ClientConfiguration.ClientParam.SAVE_HISTOGRAM;
    ClientConfiguration config;
      System.out.println(e.getMessage());
    values.append("Server Payload Size:            ").append(config.serverPayload).append('\n')
   */
import org.HdrHistogram.AtomicHistogram;
    final long end = System.nanoTime();
     * On my system the overhead of LockSupport.park(long) seems to average at ~55 micros.
import io.grpc.ManagedChannel;
        ADDRESS, TARGET_QPS, CLIENT_PAYLOAD, SERVER_PAYLOAD, TLS,
          .append("95%ile Latency (in micros):     ").append(latency95).append('\n')
        now = System.nanoTime();
          .append("Client Payload Size:            ").append(config.clientPayload).append('\n')
    try {
      numRpcs = (long) targetQps * duration;
        new LoadGenerationWorker(ch, req, config.targetQps, config.duration);
 * Tries to generate traffic that closely resembles user-generated RPC traffic. This is done using
     *   i++;
      }
import java.util.Random;
import io.grpc.Channel;
        @Override
    OpenLoopClient client = new OpenLoopClient(config);
import io.grpc.stub.StreamObserver;
        TESTCA, TRANSPORT, DURATION, SAVE_HISTOGRAM, FLOW_CONTROL_WINDOW);
  }
package io.grpc.benchmarks.qps;
      configBuilder.printUsage();
    public Histogram call() throws Exception {
          nextRpc += nextDelay(targetQps);
    final long start = System.nanoTime();
import static io.grpc.benchmarks.Utils.HISTOGRAM_PRECISION;
 *
      return;
    final Random rnd;

  /**
 *
    private static final double DELAY_EPSILON = Math.nextUp(0d);
      long nextRpc = now;
     * Discuss waiting strategy between calls. Sleeping seems to be very inaccurate
   */
   * Start the open loop client.

      while (i < numRpcs) {
    }
  private final ClientConfiguration config;
    final long numRpcs;


 * @see <a href="http://en.wikipedia.org/wiki/Poisson_process">Poisson Process</a>
    LoadGenerationWorker(Channel channel, SimpleRequest request, int targetQps, int duration) {
 */
 * limitations under the License.
     * System.out.println((end - start) / 10000);
      long now = System.nanoTime();
      double nanos = seconds * 1000 * 1000 * 1000;
          .append("Target QPS:                     ").append(config.targetQps).append('\n');
    final int targetQps;

  }
    }
    SimpleRequest req = config.newRequest();
        private final long start = System.nanoTime();
          .append("50%ile Latency (in micros):     ").append(latency50).append('\n')
import static io.grpc.benchmarks.qps.ClientConfiguration.ClientParam.FLOW_CONTROL_WINDOW;
      config = configBuilder.build(args);
      rnd = new Random();
import io.grpc.benchmarks.proto.Messages.SimpleRequest;
  private void printStats(Histogram histogram, long elapsedTime) {
     * long end = System.nanoTime();
    private void waitForRpcsToComplete(int duration) {
      waitForRpcsToComplete(1);
  }
          t.printStackTrace();
     * long start = System.nanoTime();
import static io.grpc.benchmarks.qps.ClientConfiguration.ClientParam.TARGET_QPS;
    } catch (Exception e) {
      this.targetQps = targetQps;
    ClientConfiguration.Builder configBuilder = ClientConfiguration.newBuilder(
        @Override
    Histogram histogram = worker.call();
    private void newRpc(BenchmarkServiceGrpc.BenchmarkServiceStub stub) {
      saveHistogram(histogram, config.histogramFile);
 * @see <a href="http://en.wikipedia.org/wiki/Exponential_distribution">Exponential Distribution</a>
    if (config == null) {
 */
    config.directExecutor = true;
      });


          i++;

  public static void main(String... args) throws Exception {
    ManagedChannel ch = config.newChannel();
import static io.grpc.benchmarks.qps.ClientConfiguration.ClientParam.DURATION;
     * int i = 0;
    long latency90 = histogram.getValueAtPercentile(90);
    long queriesPerSecond = histogram.getTotalCount() * 1000000000L / elapsedTime;
    config.channels = 1;

     * }
import static com.google.common.base.Preconditions.checkNotNull;
    final BenchmarkServiceGrpc.BenchmarkServiceStub stub;
 * a Poisson Process to average at a target QPS and the delays between calls are randomized using
  /**
      }
    }
      long end = now + duration * 1000L * 1000L * 1000L;
import static io.grpc.benchmarks.qps.ClientConfiguration.ClientParam.SERVER_PAYLOAD;
    }
    long latencyMax = histogram.getValueAtPercentile(100);
    long latency95 = histogram.getValueAtPercentile(95);
        }
}
    }
  }
        }
  public OpenLoopClient(ClientConfiguration config) {
   * Comment for checkstyle.

 *     http://www.apache.org/licenses/LICENSE-2.0
    this.config = config;

import static io.grpc.benchmarks.Utils.HISTOGRAM_MAX_VALUE;
    printStats(histogram, end - start);
 * See the License for the specific language governing permissions and
    final Histogram histogram = new AtomicHistogram(HISTOGRAM_MAX_VALUE, HISTOGRAM_PRECISION);
     *   LockSupport.parkNanos(1);
          Status status = Status.fromThrowable(t);
    client.run();
    }
     * // Try to sleep for 1 nanosecond and measure how long it actually takes.

import io.grpc.benchmarks.proto.Messages.SimpleResponse;
 * Licensed under the Apache License, Version 2.0 (the "License");
      long now = System.nanoTime();

 * an exponential variate.
          .append("Actual QPS:                     ").append(queriesPerSecond).append('\n')
      return;
        }

 *
        @Override
 * You may obtain a copy of the License at
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    System.out.println(values);
    private long nextDelay(int targetQps) {
     */
import static io.grpc.benchmarks.Utils.saveHistogram;
        }
    StringBuilder values = new StringBuilder();
    }
        if (nextRpc - now <= 0) {
          // TODO: Add option to print how far we have been off from the target delay in micros.

    }
        now = System.nanoTime();
     * http://shipilev.net/blog/2014/nanotrusting-nanotime/
import static io.grpc.benchmarks.qps.ClientConfiguration.ClientParam.TLS;
    long latency999 = histogram.getValueAtPercentile(99.9);
import static io.grpc.benchmarks.qps.ClientConfiguration.ClientParam.TESTCA;
  public void run() throws Exception {
/*
          final long end = System.nanoTime();
import io.grpc.Status;
 * you may not use this file except in compliance with the License.
      this.request = checkNotNull(request, "request");
    /**
import static io.grpc.benchmarks.qps.ClientConfiguration.ClientParam.ADDRESS;
      long i = 0;
          .append("99.9%ile Latency (in micros):   ").append(latency999).append('\n')
          .append("90%ile Latency (in micros):     ").append(latency90).append('\n')
import static io.grpc.benchmarks.qps.ClientConfiguration.ClientParam.TRANSPORT;
/**
    long latency99 = histogram.getValueAtPercentile(99);
      while (histogram.getTotalCount() < numRpcs && end - now > 0) {
      double seconds = -Math.log(Math.max(rnd.nextDouble(), DELAY_EPSILON)) / targetQps;

    LoadGenerationWorker worker =
          .append("Maximum Latency (in micros):    ").append(latencyMax).append('\n')
    @Override
 * Unless required by applicable law or agreed to in writing, software
  static class LoadGenerationWorker implements Callable<Histogram> {
 *
    final SimpleRequest request;
        public void onError(Throwable t) {
     * while (i < 10000) {

