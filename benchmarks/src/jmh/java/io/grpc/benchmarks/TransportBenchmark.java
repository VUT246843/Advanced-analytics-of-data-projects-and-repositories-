  }
      requestObserver = bench.asyncStub
    public void setUp(TransportBenchmark bench) {
            }
    channel = channelBuilder.build();
        throw new Exception("failed to shut down event loop group.");
      case NETTY_LOCAL: {
/** Some text. */
        // Reflection used since they are only available on linux.
        break;
import io.grpc.benchmarks.qps.AsyncServer;
  }
              assert response == null;
import io.grpc.benchmarks.proto.Messages.SimpleResponse;
    return stub.unaryCall(UNARY_CALL_1024_REQUEST);
          .streamingCall(new StreamObserver<SimpleResponse>() {
import io.grpc.InsecureServerCredentials;
        if (!Status.Code.CANCELLED.equals(ex.getStatus().getCode())) {
      throw new Exception("failed to shut down server");
    if (!channel.isTerminated()) {
  public SimpleResponse streamingCallsByteThroughput(PingPongStreamState state)
    }
package io.grpc.benchmarks;
import io.grpc.StatusRuntimeException;
    public SimpleResponse recv() throws InterruptedException {
        EventLoopGroup group = (EventLoopGroup) groupClass.getConstructor().newInstance();
    public void setUp(TransportBenchmark bench) {
  private BenchmarkServiceGrpc.BenchmarkServiceStub asyncStub;
public class TransportBenchmark {
import io.netty.channel.Channel;
        throw new RuntimeException("Non-graceful stream shutdown", status);

import org.openjdk.jmh.annotations.State;
    }
              .asSubclass(ServerChannel.class);
            @Override public void onError(Throwable t) {
              response = next;
  @State(Scope.Thread)
import io.netty.channel.local.LocalServerChannel;
    server.shutdown();
import io.grpc.ManagedChannel;
    if (direct) {
        .build();
        Class<? extends Channel> channelClass =
    // Wait for channel to start
  public void tearDown() throws Exception {
            }
import static io.grpc.benchmarks.Utils.pickUnusedPort;
        break;
  @SuppressWarnings("StaticAssignmentOfThrowable")

        serverBuilder = NettyServerBuilder.forAddress(address, serverCreds);
            .eventLoopGroup(group)
 * limitations under the License.

          .withInterceptors(cancellableInterceptor)
      .setResponseSize(1024)
  public SimpleResponse streamingCallsMessageThroughput(InfiniteStreamState state)
            .negotiationType(NegotiationType.PLAINTEXT);
    }
  @Benchmark
    public SimpleResponse pingPong(SimpleRequest request) throws InterruptedException {
  @State(Scope.Thread)
import java.util.concurrent.TimeUnit;
          });
    channel.awaitTermination(1, TimeUnit.SECONDS);
  private static final SimpleRequest UNARY_CALL_1024_REQUEST = SimpleRequest.newBuilder()
        channelBuilder = NettyChannelBuilder.forAddress(address)
import org.openjdk.jmh.annotations.Param;
    switch (transport) {
      }
  private ManagedChannel channel;
      .setResponseSize(BYTE_THROUGHPUT_RESPONSE_SIZE)
        // Need to drain the queue
import io.grpc.benchmarks.proto.BenchmarkServiceGrpc;
      throws InterruptedException {
  @Benchmark
  @BenchmarkMode(Mode.Throughput)
 * you may not use this file except in compliance with the License.
    }
    ServerCredentials serverCreds = InsecureServerCredentials.create();
    @TearDown
    channel.shutdown();
  public SimpleResponse unaryCallsByteThroughput() {
          throw new RuntimeException("Unexpected stream termination", status);
        String name = "bench" + Math.random();
      }
import io.grpc.benchmarks.proto.Messages.Payload;
        .addService(new AsyncServer.BenchmarkServiceImpl())
  public void setUp() throws Exception {
import io.grpc.ServerCredentials;
import io.grpc.InsecureChannelCredentials;
      case INPROCESS: {
  @Threads(10)

          return savedResponse;
        Class<? extends ServerChannel> serverChannelClass =
    private SimpleResponse response;


          throw ex;
      requestObserver.onNext(request);
      }
            }
    @TearDown
            .negotiationType(NegotiationType.PLAINTEXT);
 *     http://www.apache.org/licenses/LICENSE-2.0
/*
import io.grpc.benchmarks.proto.Messages.SimpleRequest;
    }
import io.grpc.netty.NegotiationType;
  @Param({"INPROCESS", "NETTY", "OKHTTP"})
            @Override public void onNext(SimpleResponse next) {
            .channelType(LocalChannel.class, LocalAddress.class)
    }
import io.netty.channel.local.LocalAddress;
  }
  @BenchmarkMode(Mode.Throughput)
      if (!groupToShutdown.isTerminated()) {
    ServerBuilder<?> serverBuilder;
            .eventLoopGroup(group)

        break;
import org.openjdk.jmh.annotations.OutputTimeUnit;
            .workerEventLoopGroup(group)
 *
      .build();
      // Because blocking stubs avoid the executor, this doesn't do much.
            .channelType(serverChannelClass);
  }
import io.netty.channel.DefaultEventLoopGroup;
  public boolean direct;
        String name = "bench" + Math.random();
        serverBuilder = NettyServerBuilder.forAddress(address, serverCreds);
import io.netty.channel.local.LocalChannel;
    private final ThreadlessExecutor executor = new ThreadlessExecutor();
      case NETTY: {
      serverBuilder.directExecutor();
          .withExecutor(executor)

        if (status != null) {
    ManagedChannelBuilder<?> channelBuilder;
    private Iterator<SimpleResponse> iter;
        }
        break;
        }
  }
              status = t;
import io.grpc.inprocess.InProcessServerBuilder;
            .bossEventLoopGroup(group)
        serverBuilder = NettyServerBuilder.forAddress(address, serverCreds)

 * See the License for the specific language governing permissions and
import java.util.concurrent.Future;
import org.openjdk.jmh.annotations.Mode;

  private static final Throwable OK_THROWABLE = new RuntimeException("OK");
  @Benchmark
              status = OK_THROWABLE;
        while (iter.hasNext()) {
      } catch (StatusRuntimeException ex) {
import java.net.InetSocketAddress;
    asyncStub = BenchmarkServiceGrpc.newStub(channel);
              .asSubclass(Channel.class);
            .bossEventLoopGroup(group)
}
    private final CancellableInterceptor cancellableInterceptor = new CancellableInterceptor();

    private StreamObserver<SimpleRequest> requestObserver;
      }
        int port = pickUnusedPort();
        groupToShutdown = group;
      }
import io.netty.channel.EventLoopGroup;
        if (response != null) {
 * You may obtain a copy of the License at
      iter = bench.stub
    return state.pingPong(BYTE_THROUGHPUT_REQUEST);
  @TearDown
    @Setup

  public Transport transport;
    stub = BenchmarkServiceGrpc.newBlockingStub(channel);
import io.grpc.netty.NettyServerBuilder;
      requestObserver.onCompleted();

  // aren't too concerned.
import io.grpc.ManagedChannelBuilder;
import java.util.Iterator;
        InetSocketAddress address = new InetSocketAddress("localhost", pickUnusedPort());
        Class<?> groupClass = Class.forName("io.netty.channel.epoll.EpollEventLoopGroup");
        throw new Exception("Unknown transport: " + transport);

  private BenchmarkServiceGrpc.BenchmarkServiceBlockingStub stub;
 * Copyright 2015 The gRPC Authors
        executor.waitAndDrain();
        serverBuilder = InProcessServerBuilder.forName(name);
        channelBuilder = InProcessChannelBuilder.forName(name);
  public static class InfiniteStreamState {
    if (groupToShutdown != null) {

import io.grpc.Server;
            .negotiationType(NegotiationType.PLAINTEXT);
  public enum Transport {
    @Setup
          SimpleResponse savedResponse = response;
  @Threads(10)
  }
        LocalAddress address = new LocalAddress(name);
            .channelType(LocalServerChannel.class);
  @Benchmark
        groupToShutdown = group;
          iter.next();
    /** Issues request and waits for response. */
        channelBuilder = NettyChannelBuilder.forAddress(address)

 *
import io.grpc.netty.NettyChannelBuilder;
        executor.waitAndDrain();
    private Throwable status;
        }
      while (status == null) {
        EventLoopGroup group = new DefaultEventLoopGroup();
      .build();
    public void tearDown() throws InterruptedException {

  @OperationsPerInvocation(BYTE_THROUGHPUT_RESPONSE_SIZE)
  }
      Future<?> unused = groupToShutdown.shutdownGracefully(0, 1, TimeUnit.SECONDS);
import org.openjdk.jmh.annotations.Scope;
 * Licensed under the Apache License, Version 2.0 (the "License");
import org.openjdk.jmh.annotations.TearDown;
          .streamingFromServer(SimpleRequest.getDefaultInstance());
      throw new Exception("failed to shut down channel");
import com.google.protobuf.ByteString;
 * Unless required by applicable law or agreed to in writing, software
        serverBuilder = NettyServerBuilder.forAddress(address, serverCreds)
      throws InterruptedException {
        InetSocketAddress address = new InetSocketAddress("localhost", pickUnusedPort());
        channelBuilder = OkHttpChannelBuilder
        InetSocketAddress address = new InetSocketAddress("localhost", port);
  private Server server;
    }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
            Class.forName("io.netty.channel.epoll.EpollSocketChannel")
    INPROCESS, NETTY, NETTY_LOCAL, NETTY_EPOLL, OKHTTP
    }
      channelBuilder.directExecutor();
        }
import io.grpc.inprocess.InProcessChannelBuilder;
          response = null;
import io.grpc.Status;
  @Threads(10)
  // NOTE: Causes OOM with NETTY_LOCAL. Probably a flow control problem in NETTY_LOCAL, but we
      return iter.next();
            .workerEventLoopGroup(group)
    if (!server.isTerminated()) {
      try {
  public static class PingPongStreamState {
    }
            @Override public void onCompleted() {
 *
    server.start();


  @Setup
import io.grpc.okhttp.OkHttpChannelBuilder;
    }
  private static final int BYTE_THROUGHPUT_RESPONSE_SIZE = 1048576;
      while (true) {
    public void tearDown() throws InterruptedException {
import org.openjdk.jmh.annotations.Threads;
      case OKHTTP: {
  }
import org.openjdk.jmh.annotations.Setup;
 */
  @Param({"true", "false"})

    return state.recv();
import io.grpc.stub.StreamObserver;
    stub.unaryCall(SimpleRequest.getDefaultInstance());
  private EventLoopGroup groupToShutdown;

    }
  @OperationsPerInvocation(BYTE_THROUGHPUT_RESPONSE_SIZE)
        break;
@State(Scope.Benchmark)
        channelBuilder = NettyChannelBuilder.forAddress(address)


            Class.forName("io.netty.channel.epoll.EpollServerSocketChannel")
      }

            .channelType(channelClass, InetSocketAddress.class)


      }
      .setPayload(Payload.newBuilder().setBody(ByteString.copyFrom(new byte[1024])))
            .forAddress("localhost", port, InsecureChannelCredentials.create());
    server.awaitTermination(1, TimeUnit.SECONDS);
 * distributed under the License is distributed on an "AS IS" BASIS,

      if (status != OK_THROWABLE) {
  @BenchmarkMode(Mode.Throughput)
      case NETTY_EPOLL: {
  public SimpleResponse unaryCall1024Latency() {
  @BenchmarkMode(Mode.SampleTime)
  }

import io.netty.channel.ServerChannel;
    server = serverBuilder
  @OutputTimeUnit(TimeUnit.NANOSECONDS)
import org.openjdk.jmh.annotations.BenchmarkMode;
      }
import io.grpc.ServerBuilder;
  private static final SimpleRequest BYTE_THROUGHPUT_REQUEST = SimpleRequest.newBuilder()

import org.openjdk.jmh.annotations.Benchmark;
      cancellableInterceptor.cancel("Normal tear-down", null);
      default:
      }
    return stub.unaryCall(BYTE_THROUGHPUT_REQUEST);
import org.openjdk.jmh.annotations.OperationsPerInvocation;
      }
      groupToShutdown.awaitTermination(1, TimeUnit.SECONDS);
