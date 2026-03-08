import static io.grpc.benchmarks.Utils.saveHistogram;
    return histograms;
    }
        long now = System.nanoTime();
          .append("Client Payload Size:            ").append(config.clientPayload).append('\n')
    long elapsedTime = System.nanoTime() - startTime;
      channel.shutdown();

    StringBuilder values = new StringBuilder();
    }
    long latency50 = histogram.getValueAtPercentile(50);
        merged.recordValueWithCount(latency, count);
  }
  }
import io.grpc.benchmarks.proto.Messages.SimpleRequest;
  }
    this.config = config;
    final SimpleRequest request;
  private List<Histogram> doBenchmark(SimpleRequest req,
    // with a clean heap.
import static io.grpc.benchmarks.qps.ClientConfiguration.ClientParam.FLOW_CONTROL_WINDOW;
}
      public void onNext(SimpleResponse value) {
      long lastCall = System.nanoTime();
        ADDRESS, CHANNELS, OUTSTANDING_RPCS, CLIENT_PAYLOAD, SERVER_PAYLOAD,

      }
import static io.grpc.benchmarks.qps.ClientConfiguration.ClientParam.TLS;
    stub.unaryCall(request, new StreamObserver<SimpleResponse>() {

import com.google.common.util.concurrent.SettableFuture;
  }
    for (int i = 0; i < config.channels; i++) {
      lastCall = now;
  private Future<Histogram> doRpcs(Channel channel, SimpleRequest request, long endTime) {
  private void warmup(SimpleRequest req, List<? extends Channel> channels) throws Exception {
  private static class ThisIsAHackStreamObserver implements StreamObserver<SimpleResponse> {
        return doStreamingCalls(channel, request, endTime);
    public void onError(Throwable t) {
  private static void shutdown(List<ManagedChannel> channels) {
    }
            .build();
    long queriesPerSecond = histogram.getTotalCount() * 1000000000L / elapsedTime;
  private void printStats(Histogram histogram, long elapsedTime) {
        // Record the latencies in microseconds

  /**
        lastCall = now;
    }
  }
        throw new IllegalStateException("unsupported rpc type");
import java.util.concurrent.TimeUnit;
    List<Histogram> histograms = new ArrayList<>(futures.size());

          .append("99%ile Latency (in micros):     ").append(latency99).append('\n')
    final BenchmarkServiceStub stub = BenchmarkServiceGrpc.newStub(channel);
          .append("99.9%ile Latency (in micros):   ").append(latency999).append('\n')
        TLS, TESTCA, TRANSPORT, DURATION, WARMUP_DURATION, DIRECTEXECUTOR,
  public AsyncClient(ClientConfiguration config) {

      public void onError(Throwable t) {
    } catch (Exception e) {
    Histogram merged = merge(histograms);
    @Override

  }
            .setPayload(payload)
    long latencyMax = histogram.getValueAtPercentile(100);
                              long endTime) {

 * QPS Client using the non-blocking API.

import static io.grpc.benchmarks.qps.ClientConfiguration.ClientParam.SERVER_PAYLOAD;
    }

import static io.grpc.benchmarks.Utils.HISTOGRAM_PRECISION;
    final SettableFuture<Histogram> future;
    values.append("Channels:                       ").append(config.channels).append('\n')
    }
 */
    AsyncClient client = new AsyncClient(config);
import io.grpc.ManagedChannel;
import java.util.List;
import org.HdrHistogram.HistogramIterationValue;
import static io.grpc.benchmarks.Utils.HISTOGRAM_MAX_VALUE;
    }
      for (HistogramIterationValue value : histogram.allValues()) {
   */
    }

      } else {
      this.histogram = histogram;
   */
  }
import static io.grpc.benchmarks.qps.ClientConfiguration.ClientParam.ADDRESS;
        new ArrayList<>(config.outstandingRpcsPerChannel);
 * distributed under the License is distributed on an "AS IS" BASIS,
    public void onCompleted() {
      return;
      case UNARY:
    Histogram merged = new Histogram(HISTOGRAM_MAX_VALUE, HISTOGRAM_PRECISION);

                                      List<? extends Channel> channels,
import org.HdrHistogram.Histogram;

    List<Histogram> histograms = doBenchmark(req, channels, endTime);
    client.run();
    long lastCall = System.nanoTime();
  private SimpleRequest newRequest() {
        future.setException(new RuntimeException("Encountered an error in unaryCall", t));
   * This seems necessary as we need to reference the requestObserver in the responseObserver.
    });

    ClientConfiguration config;
          .append("Server Payload Size:            ").append(config.serverPayload).append('\n')


import static io.grpc.benchmarks.qps.ClientConfiguration.ClientParam.SAVE_HISTOGRAM;
    long endTime = System.nanoTime() + TimeUnit.SECONDS.toNanos(config.warmupDuration);
      channels.add(config.newChannel());
import java.util.ArrayList;
 * you may not use this file except in compliance with the License.
            .setResponseSize(config.serverPayload)
          .append("95%ile Latency (in micros):     ").append(latency95).append('\n')
    return future;
    final Histogram histogram;
      public void onCompleted() {

  /**
    long latency999 = histogram.getValueAtPercentile(99.9);
      configBuilder.printUsage();
  private final ClientConfiguration config;

    }

    final long endTime;
    }
    SimpleRequest req = newRequest();
      }

    if (config == null) {
    shutdown(channels);

import io.grpc.benchmarks.proto.BenchmarkServiceGrpc.BenchmarkServiceStub;
  }
    @Override
                              SettableFuture<Histogram> future,
   * The alternative would be to use the channel layer directly.
import io.grpc.benchmarks.proto.BenchmarkServiceGrpc;
      future.set(histogram);
                                         final long endTime) {
  /**
 * Copyright 2015 The gRPC Authors

    for (Histogram histogram : histograms) {
      for (int j = 0; j < config.outstandingRpcsPerChannel; j++) {
    switch (config.rpcType) {
    System.out.println(values);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.Channel;
        futures.add(doRpcs(channel, req, endTime));
          .append("Maximum Latency (in micros):    ").append(latencyMax).append('\n')
import static io.grpc.benchmarks.qps.ClientConfiguration.ClientParam.WARMUP_DURATION;
        }
    long latency99 = histogram.getValueAtPercentile(99);
 * See the License for the specific language governing permissions and
        requestObserver.onNext(request);
    // I don't know if this helps, but it doesn't hurt trying. We sometimes run warmups

import io.grpc.stub.StreamObserver;

import static io.grpc.benchmarks.qps.ClientConfiguration.ClientParam.TRANSPORT;
      this.endTime = endTime;
            .setResponseType(config.payloadType)
      if (endTime - now > 0) {

public class AsyncClient {
      System.out.println(e.getMessage());
                              Histogram histogram,
    final Histogram histogram = new Histogram(HISTOGRAM_MAX_VALUE, HISTOGRAM_PRECISION);
      this.future = future;
        histogram.recordValue((now - lastCall) / 1000);
    // Do a warmup first. It's the same as the actual benchmark, except that
  private static Histogram merge(List<Histogram> histograms) {
    }
    @Override
import static io.grpc.benchmarks.qps.ClientConfiguration.ClientParam.OUTSTANDING_RPCS;
      return;
      default:
    List<Future<Histogram>> futures =
 * You may obtain a copy of the License at
import java.util.concurrent.Future;
    if (config.histogramFile != null) {
 * limitations under the License.
    long latency95 = histogram.getValueAtPercentile(95);
  private static Future<Histogram> doStreamingCalls(Channel channel, final SimpleRequest request,
  public static void main(String... args) throws Exception {
 *
    responseObserver.requestObserver = requestObserver;
    for (ManagedChannel channel : channels) {
import static io.grpc.benchmarks.qps.ClientConfiguration.ClientParam.STREAMING_RPCS;
          .append("90%ile Latency (in micros):     ").append(latency90).append('\n')
      case STREAMING:
 * Licensed under the Apache License, Version 2.0 (the "License");
    final SettableFuture<Histogram> future = SettableFuture.create();
      }

      }
import static io.grpc.benchmarks.qps.ClientConfiguration.ClientParam.TESTCA;
          .append("QPS:                            ").append(queriesPerSecond).append('\n');
        return doUnaryCalls(channel, request, endTime);
import com.google.protobuf.ByteString;

    final Histogram histogram = new Histogram(HISTOGRAM_MAX_VALUE, HISTOGRAM_PRECISION);
import static io.grpc.benchmarks.qps.ClientConfiguration.ClientParam.CLIENT_PAYLOAD;
    return future;
import io.grpc.benchmarks.proto.Messages.SimpleResponse;

    warmup(req, channels);
      }

    System.gc();
 *
import static io.grpc.benchmarks.qps.ClientConfiguration.ClientParam.DURATION;
  }
    ThisIsAHackStreamObserver responseObserver =
    }
    // Wait for completion
  public void run() throws Exception {
          future.set(histogram);
    // of several minutes at full load and it would be nice to start the actual benchmark
          .append("50%ile Latency (in micros):     ").append(latency50).append('\n')
      @Override
        new ThisIsAHackStreamObserver(request, histogram, future, endTime);
      this.request = request;
          .append(config.outstandingRpcsPerChannel).append('\n')
    ThisIsAHackStreamObserver(SimpleRequest request,
   */
      @Override
    }
      long now = System.nanoTime();
    StreamObserver<SimpleRequest> requestObserver = stub.streamingCall(responseObserver);


    requestObserver.onNext(request);
package io.grpc.benchmarks.qps;
 *     http://www.apache.org/licenses/LICENSE-2.0
    Payload payload = Payload.newBuilder().setType(config.payloadType).setBody(body).build();
    StreamObserver<SimpleRequest> requestObserver;


  }
    // Initiate the concurrent calls
    for (Future<Histogram> future : futures) {
      future.setException(new RuntimeException("Encountered an error in streamingCall", t));
  }
 */
      histograms.add(future.get());
      @Override
    final BenchmarkServiceStub stub = BenchmarkServiceGrpc.newStub(channel);
    return merged;
    List<ManagedChannel> channels = new ArrayList<>(config.channels);
        requestObserver.onCompleted();
        Channel channel = channels.get(i);
    ClientConfiguration.Builder configBuilder = ClientConfiguration.newBuilder(
    long latency90 = histogram.getValueAtPercentile(90);
    for (int i = 0; i < config.channels; i++) {

   * Start the QPS Client.
    // we ignore the statistics.


    try {
    doBenchmark(req, channels, endTime);
        long count = value.getCountAtValueIteratedTo();
 *

          .append("Outstanding RPCs per Channel:   ")
   * checkstyle complains if there is no javadoc comment here.

    long startTime = System.nanoTime();

import io.grpc.benchmarks.proto.Messages.Payload;
  }
    return SimpleRequest.newBuilder()
/*
      histogram.recordValue((now - lastCall) / 1000);
        SAVE_HISTOGRAM, STREAMING_RPCS, FLOW_CONTROL_WINDOW);
        if (endTime - now > 0) {
import static io.grpc.benchmarks.qps.ClientConfiguration.ClientParam.CHANNELS;
    printStats(merged, elapsedTime);
          stub.unaryCall(request, this);
      saveHistogram(merged, config.histogramFile);
        } else {
      }
                                             final long endTime) {
    final SettableFuture<Histogram> future = SettableFuture.create();
    public void onNext(SimpleResponse value) {
  private Future<Histogram> doUnaryCalls(Channel channel, final SimpleRequest request,
                                      long endTime) throws Exception {
import static io.grpc.benchmarks.qps.ClientConfiguration.ClientParam.DIRECTEXECUTOR;

 * Unless required by applicable law or agreed to in writing, software
    long endTime = startTime + TimeUnit.SECONDS.toNanos(config.duration);
      // Record the latencies in microseconds
    ByteString body = ByteString.copyFrom(new byte[config.clientPayload]);
/**
        long latency = value.getValueIteratedTo();
  }

      config = configBuilder.build(args);
