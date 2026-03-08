      r = null;
import java.util.concurrent.Semaphore;
              r = new GenericBlockingUnaryWorker(channels[i % channels.length]);
    final Semaphore maxOutstanding = new Semaphore(config.getOutstandingRpcsPerChannel());
import io.netty.buffer.PooledByteBufAllocator;
      osBean = null;
            if (config.getRpcType() == Control.RpcType.UNARY) {
      case BYTEBUF_PARAMS: {
   * sending the ping and receiving the pong.
                }
      while (true) {
  ManagedChannel[] channels;
      this.stub = stub;

    statsBuilder.setTimeElapsed((intervalHistogram.getEndTimeStamp()
    final BenchmarkServiceGrpc.BenchmarkServiceBlockingStub stub;
import java.util.concurrent.TimeUnit;
import io.grpc.ClientCall;
            + " not supported for client type "
                maxOutstanding.release();
              return;
   */
/*
    AsyncPingPongWorker(BenchmarkServiceGrpc.BenchmarkServiceStub stub) {
    @Override
   * Worker which executes blocking unary calls. Event timing is the duration between sending the
  private long lastMarkCpuTime;
      latenciesBuilder.addBucket((int) logIterator.next().getCountAddedInThisIterationStep());
            new AtomicReference<>();
    latenciesBuilder.setMinSeen((double) intervalHistogram.getMinNonZeroValue());
      latenciesBuilder.addBucket(0);
        throw new IllegalArgumentException("Scenario not implemented");
              @Override
            }
        break;
import io.netty.util.concurrent.DefaultThreadFactory;
        now = System.nanoTime();
    final Channel channel;
   * Worker which executes a streaming ping-pong call. Event timing is the duration between
import io.grpc.benchmarks.proto.BenchmarkServiceGrpc;

    } else {
    final BenchmarkServiceGrpc.BenchmarkServiceStub stub;
  /**
        ClientCalls.blockingUnaryCall(channel, LoadServer.GENERIC_UNARY_METHOD,
        default: {
    }
        maxOutstanding.acquireUninterruptibly();
          }
  Stats.ClientStats getStats() {
    }
      switch (config.getPayloadConfig().getPayloadCase()) {
    for (int i = 0; i < channels.length; i++) {
    }
import io.netty.channel.epoll.Epoll;

  }
   * Worker which executes generic async unary calls. Event timing is the duration between
  private class GenericBlockingUnaryWorker implements Runnable {
          public void onError(Throwable t) {
    if (osBean != null) {
          long now = System.nanoTime();

            threadCount / config.getLoadParams().getPoisson().getOfferedLoad());
          public void onCompleted() {
              long now = System.nanoTime();
      }
        if (shutdown) {
      while (!shutdown) {
      }
      osBean = beans.get(0);
            log.log(level, "Error in AsyncUnary call", t);
 */
    AsyncUnaryWorker(BenchmarkServiceGrpc.BenchmarkServiceStub stub) {
   */
      lastMarkCpuTime = nowCpu;
                log.log(level, "Error in Generic Async Unary call", t);
    final Semaphore maxOutstanding = new Semaphore(config.getOutstandingRpcsPerChannel());
      // Initiate channel shutdown
import io.grpc.CallOptions;

    @Override
              public void onNext(ByteBuf value) {
    double resolution = 1.0 + Math.max(config.getHistogramParams().getResolution(), 0.01);
    @Override
            genericRequest.slice());
        break;
    }
            + config.getClientType());

      }
        LockSupport.parkNanos(nextPermitted - alreadyElapsed);
        maxOutstanding.acquireUninterruptibly();
import org.apache.commons.math3.distribution.ExponentialDistribution;
              call.cancel("Shutting down", null);
        channels[i].awaitTermination(1, TimeUnit.SECONDS);
            }
    Stats.ClientStats.Builder statsBuilder = Stats.ClientStats.newBuilder();
            } else if (config.getRpcType() == Control.RpcType.STREAMING) {
        final AtomicReference<StreamObserver<Messages.SimpleRequest>> requestObserver =
        case BYTEBUF_PARAMS: {
   * request and receiving the response.
    GenericAsyncUnaryWorker(Channel channel) {
              long now = System.nanoTime();
  }
              public void onError(Throwable t) {
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
      }
        }
    switch (config.getPayloadConfig().getPayloadCase()) {

          if (config.getClientType() == Control.ClientType.SYNC_CLIENT) {
      case CLOSED_LOOP:
            channel.newCall(LoadServer.GENERIC_STREAMING_PING_PONG_METHOD, CallOptions.DEFAULT);

      }
    return statsBuilder.build();
 * limitations under the License.
        }, new Metadata());
              r = new GenericAsyncPingPongWorker(channels[i % channels.length]);
            }

    }
    // Create the channels
      }
    shutdown = true;

          @Override
 * Copyright 2016 The gRPC Authors
    }
      base = base * resolution;
      channels[i].shutdown();
            delay(System.nanoTime() - now);
  LoadClient(Control.ClientConfig config) throws Exception {
        asyncStubs[i] = BenchmarkServiceGrpc.newStub(channels[i]);
   * on the load distribution.
      fixedThreadPool.execute(r);
    @Override
      lastMarkCpuTime = osBean.getProcessCpuTime();
            now = System.nanoTime();
            genericRequest.slice(),
  class BlockingUnaryWorker implements Runnable {
   * sending the request and receiving the response.
          return;

                Level level = shutdown ? Level.FINE : Level.INFO;
import io.grpc.benchmarks.Transport;
import io.grpc.benchmarks.proto.Stats;
      }
        Payloads.SimpleProtoParams simpleParams = config.getPayloadConfig().getSimpleParams();
          break;

    recorder.recordValue(alreadyElapsed);
    public void run() {
    final Channel channel;
        long now = System.nanoTime();
    }
        * intervalHistogram.getTotalCount());
}
    Runnable r;
package io.grpc.benchmarks.driver;

      channels[i] =
              Utils.DEFAULT_FLOW_CONTROL_WINDOW,
      } catch (InterruptedException ie) {

    public void run() {
                maxOutstanding.release();
      case SIMPLE_PARAMS: {
  private final Control.ClientConfig config;
        distribution = null;
    }
        }

            maxOutstanding.release();
  }
            if (!status.isOk() && status.getCode() != Status.Code.CANCELLED) {
      if (r == null) {
        if (shutdown) {
  private volatile boolean shutdown;
/**
              }
  /**
  /**
    }
    // have values.
            maxOutstanding.release();
    }
          : config.getAsyncClientThreads();
    }
              public void onNext(Messages.SimpleResponse value) {
              @Override
   */
        }
  private Messages.SimpleRequest simpleRequest;


          public void onMessage(ByteBuf message) {
      while (true) {
                requestObserver.get().onNext(simpleRequest);
            new StreamObserver<Messages.SimpleResponse>() {
          }
          maxOutstanding.release();
        distribution = null;


    if (distribution != null) {
      }
 *     http://www.apache.org/licenses/LICENSE-2.0
    // TODO: No support for sum of squares
    }

import io.grpc.Channel;
   * sending the ping and receiving the pong.
              @Override
              .asRuntimeException();
    }
  void delay(long alreadyElapsed) {
      case LOAD_NOT_SET:
        case SIMPLE_PARAMS: {
   * Take a snapshot of the statistics which can be returned to the driver.
              }
   */
      threadCount = config.getAsyncClientThreads() == 0
    public void run() {
  /**
import io.grpc.ManagedChannel;

    }

              r = new AsyncUnaryWorker(asyncStubs[i % asyncStubs.length]);
  }
    for (int i = 0; i < threadCount; i++) {
            call.sendMessage(genericRequest.slice());
    }
    Histogram intervalHistogram = recorder.getIntervalHistogram();


          @Override
          public void onNext(Messages.SimpleResponse value) {
            if (config.getRpcType() == Control.RpcType.UNARY) {
   * Worker which executes generic blocking unary calls. Event timing is the duration between
import java.util.concurrent.ExecutorService;
    GenericAsyncPingPongWorker(Channel channel) {
    latenciesBuilder.setMaxSeen((double) intervalHistogram.getMaxValue());
      for (int i = 0; i < channels.length; i++) {
        stub.unaryCall(simpleRequest, new StreamObserver<Messages.SimpleResponse>() {

   * Worker which executes async unary calls. Event timing is the duration between sending the
    this.config = config;
      }
      }

              public void onCompleted() {

                delay(System.nanoTime() - now);
  /**
    final Semaphore maxOutstanding = new Semaphore(config.getOutstandingRpcsPerChannel());
            CallOptions.DEFAULT,
    private BlockingUnaryWorker(BenchmarkServiceGrpc.BenchmarkServiceBlockingStub stub) {
 *
    // Determine no of threads
import java.util.concurrent.atomic.AtomicReference;
              @Override
              log.log(level, "Error in Generic Async Ping-Pong call", status.getCause());
            new StreamObserver<ByteBuf>() {
      if (nextPermitted > alreadyElapsed) {
            }
          }
        }
 * you may not use this file except in compliance with the License.
   * Start the load scenario.
                log.log(level, "Error in Async Ping-Pong call", t);
  }
          maxOutstanding.release();

        call.start(new ClientCall.Listener<ByteBuf>() {
    @Override
  /**
   * Record the event elapsed time to the histogram and delay initiation of the next event based
          long now = System.nanoTime();
        call.request(1);
  }
    public void run() {
    double base = 1;
              false);

  }
        requestObserver.get().onNext(simpleRequest);
                maxOutstanding.release();
      while (!shutdown) {
              }


  }
   */
import io.grpc.stub.StreamObserver;
   * Worker which executes a streaming ping-pong call. Event timing is the duration between
                if (shutdown) {
import io.grpc.benchmarks.proto.Control;

              config.getServerTargets(i % config.getServerTargetsCount()),
  private final int threadCount;
      this.channel = channel;
      case POISSON:
      // Report all the CPU time as user-time  (which is intentionally incorrect)
            }));
    List<OperatingSystemMXBean> beans =
    recorder = new Recorder((long) config.getHistogramParams().getMaxPossible(), 3);
import org.HdrHistogram.Histogram;
      this.stub = stub;
 * See the License for the specific language governing permissions and
    }
      }
      statsBuilder.setTimeUser(((double) nowCpu - lastMarkCpuTime) / 1000000000.0);

  private class AsyncPingPongWorker implements Runnable {

              r = new GenericAsyncUnaryWorker(channels[i % channels.length]);
        if (genericRequest.capacity() > 0) {
              @Override
  void shutdownNow() {
        simpleRequest = Utils.makeRequest(Messages.PayloadType.COMPRESSABLE,
    }
    }
  /**
import java.util.logging.Logger;
    // Create the histogram recorder

          maxOutstanding.release();

        maxOutstanding.acquireUninterruptibly();
      }
        genericRequest = alloc.buffer(config.getPayloadConfig().getBytebufParams().getRespSize());
import io.grpc.benchmarks.Utils;
            delay(System.nanoTime() - now);
          if (config.getClientType() == Control.ClientType.SYNC_CLIENT) {
    // Create the load distribution
    }

  BenchmarkServiceGrpc.BenchmarkServiceBlockingStub[] blockingStubs;
        - intervalHistogram.getStartTimeStamp()) / 1000.0);
                  requestObserver.get().onCompleted();
      long nowCpu = osBean.getProcessCpuTime();
        new DefaultThreadFactory("client-worker", true));

          Utils.newClientChannel(
  private ExecutorService fixedThreadPool;
import org.HdrHistogram.Recorder;
              }
    while (base < config.getHistogramParams().getMaxPossible()) {
    if (osBean != null) {
  private final OperatingSystemMXBean osBean;
  void start() {
        });
              public void onError(Throwable t) {
    public void run() {
import java.util.List;
            simpleParams.getReqSize(), simpleParams.getRespSize());
class LoadClient {
    // Driver expects values for all buckets in the range, not just the range of buckets that
  private ByteBuf genericRequest;
  BenchmarkServiceGrpc.BenchmarkServiceStub[] asyncStubs;

            call.request(1);
              public void onCompleted() {
      while (true) {
 * Implements the client-side contract for the load testing scenarios.
 *
          return;
    }
    if (config.getClientType() == Control.ClientType.SYNC_CLIENT) {
                  : null,
        ManagementFactory.getPlatformMXBeans(OperatingSystemMXBean.class);

        distribution = new ExponentialDistribution(
                delay(System.nanoTime() - now);
                maxOutstanding.release();
  /**
          ? Runtime.getRuntime().availableProcessors()
      long now;
    switch (config.getLoadParams().getLoadCase()) {
  private class GenericAsyncPingPongWorker implements Runnable {
              r = new AsyncPingPongWorker(asyncStubs[i % asyncStubs.length]);
   */


            if (config.getRpcType() == Control.RpcType.UNARY) {
            }
              }
import java.util.concurrent.Executors;
    }
 * Unless required by applicable law or agreed to in writing, software
import java.util.concurrent.locks.LockSupport;
      base = base * resolution;
    GenericBlockingUnaryWorker(Channel channel) {
      this.channel = channel;
   */

    final BenchmarkServiceGrpc.BenchmarkServiceStub stub;
    if (config.getClientType() == Control.ClientType.ASYNC_CLIENT) {
    }
    @Override
          @Override
      this.channel = channel;
            });
    public void run() {

        }
        break;
        delay(System.nanoTime() - now);
    log.log(Level.INFO, "Client Config \n" + config.toString());
  Recorder recorder;

    }
              }
                  // Must not send another request.
import io.netty.buffer.ByteBuf;
    channels = new ManagedChannel[config.getClientChannels()];
      }
        throw new IllegalArgumentException("Scenario not implemented");
      this.stub = stub;
  }

          @Override
   */
      blockingStubs = new BenchmarkServiceGrpc.BenchmarkServiceBlockingStub[channels.length];
          genericRequest.writerIndex(genericRequest.capacity() - 1);

import java.lang.management.ManagementFactory;
        }
    }
import io.grpc.Status;
      threadCount = config.getOutstandingRpcsPerChannel() * config.getClientChannels();
        break;
        blockingStubs[i] = BenchmarkServiceGrpc.newBlockingStub(channels[i]);
        throw new IllegalStateException(config.getRpcType().name()
        channels[i].shutdownNow();
        maxOutstanding.acquireUninterruptibly();
  /**
      for (int i = 0; i < channels.length; i++) {
   * sending the request and receiving the response.
        call.sendMessage(genericRequest.slice());
    if (!beans.isEmpty()) {
    fixedThreadPool = Executors.newFixedThreadPool(threadCount,
            channel.newCall(LoadServer.GENERIC_UNARY_METHOD, CallOptions.DEFAULT),
          }
                  ? config.getSecurityParams().getServerHostOverride()
      }
  private static final Logger log = Logger.getLogger(LoadClient.class.getName());
import io.grpc.benchmarks.proto.Payloads;
import java.util.logging.Level;
        }
        // Wait for channel termination
        PooledByteBufAllocator alloc = PooledByteBufAllocator.DEFAULT;

  private class AsyncUnaryWorker implements Runnable {

      }
              config.hasSecurityParams(),
    // Create payloads
   * request and receiving the response.
          }
        stub.unaryCall(simpleRequest);
          public void onClose(Status status, Metadata trailers) {
    for (int i = 0; i < channels.length; i++) {
import com.sun.management.OperatingSystemMXBean;
  /**
    for (int i = 0; i < config.getClientChannels(); i++) {
            if (shutdown) {
          }
   */
    latenciesBuilder.setSum(intervalHistogram.getMean()
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.benchmarks.proto.Messages;
import io.grpc.Metadata;
      long nextPermitted = Math.round(distribution.sample() * 1000000000.0);
              r = new BlockingUnaryWorker(blockingStubs[i % blockingStubs.length]);
              "Unknown payload case " + config.getPayloadConfig().getPayloadCase().name())
   * Shutdown the scenario as cleanly as possible.
        // Mean of exp distribution per thread is <no threads> / <offered load per second>
  private class GenericAsyncUnaryWorker implements Runnable {
  }
    // Use a fixed sized pool of daemon threads.
              config.hasSecurityParams() && config.getSecurityParams().getUseTestCa(),
    final Semaphore maxOutstanding = new Semaphore(config.getOutstandingRpcsPerChannel());
            Level level = shutdown ? Level.FINE : Level.INFO;
    LogarithmicIterator logIterator = new LogarithmicIterator(intervalHistogram, 1,
    }
    final Channel channel;
          @Override
      asyncStubs = new BenchmarkServiceGrpc.BenchmarkServiceStub[channels.length];
              Epoll.isAvailable() ?  Transport.NETTY_EPOLL : Transport.NETTY_NIO,
              config.hasSecurityParams()
    Stats.HistogramData.Builder latenciesBuilder = statsBuilder.getLatenciesBuilder();
            Level level = shutdown ? Level.FINE : Level.INFO;
  private final ExponentialDistribution distribution;
          return;
import io.grpc.stub.ClientCalls;
        requestObserver.set(stub.streamingCall(
    // Create a stub per channel
  }
        ClientCalls.asyncUnaryCall(
                now = System.nanoTime();
        break;
        // Not implemented yet
            maxOutstanding.release();
    } else {
          } else if (config.getClientType() == Control.ClientType.ASYNC_CLIENT) {
              @Override
    }
          }
    while (logIterator.hasNext()) {
        delay(System.nanoTime() - now);
import org.HdrHistogram.LogarithmicIterator;
        resolution);
   */
      default:
 * distributed under the License is distributed on an "AS IS" BASIS,

          break;
    } else {
            }
            if (config.getRpcType() == Control.RpcType.UNARY) {

    fixedThreadPool.shutdownNow();
      default: {
        if (shutdown) {
      try {
          throw Status.UNIMPLEMENTED.withDescription(
 * You may obtain a copy of the License at
                Level level = shutdown ? Level.FINE : Level.INFO;
            } else if (config.getRpcType() == Control.RpcType.STREAMING) {
    latenciesBuilder.setCount((double) intervalHistogram.getTotalCount());
      while (!shutdown) {
 */
                  return;
        final ClientCall<ByteBuf, ByteBuf> call =
          } else if (config.getClientType() == Control.ClientType.ASYNC_CLIENT) {
