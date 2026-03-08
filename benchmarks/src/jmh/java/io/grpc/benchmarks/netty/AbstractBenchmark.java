              }
                      }

          InetSocketAddress.class);
              ByteBuf slice = request.slice();
    server.start();
                logger.log(Level.WARNING, "call error", t);
    for (ManagedChannel channel : channels) {
    // into a WritableBuffer


        };
                unaryMethod,
import io.netty.channel.nio.NioEventLoopGroup;
      channelBuilder = NettyChannelBuilder.forAddress(address).channelType(NioSocketChannel.class,
              ClientCalls.asyncUnaryCall(
            channel.newCall(pingPongMethod, CALL_OPTIONS);
  }
    private final int bytes;
      this.bytes = bytes;
                // request is called automatically because the observer implicitly has auto
    NettyChannelBuilder channelBuilder;
   *
                }
    // Always use a different worker group from the client.
    channelBuilder.flowControlWindow(windowSize.bytes());
                      }
        requestObserver.onNext(request.slice());
                      }
    serverBuilder.addService(
    // Server implementation of unary & streaming methods
 * Abstract base class for Netty end-to-end benchmarks.
   * Initialize the environment for the executor.
        final ClientCall<ByteBuf, ByteBuf> streamingCall =
                      Metadata headers) {
  }
                  }
import io.grpc.ServerServiceDefinition;

                      @Override
import java.net.InetAddress;
   */
  }
    request = alloc.heapBuffer(requestSize.bytes());
    public int bytes() {
        .build();
    unaryMethod = MethodDescriptor.<ByteBuf, ByteBuf>newBuilder()
        if (!networkInterface.isLoopback()) {
                      public void onMessage(ByteBuf message) {
                  }
    return tmp;
          @Override
   * detect it's presence and use it. E.g for Linux we can apply netem to a specific IP to

  }
   * Standard flow-control window sizes.
  public void setup(ExecutorType clientExecutor,

                      public void onComplete() {
        }
import io.grpc.Server;
      // Pick a port using an ephemeral socket.
          continue;
          @Override
                  public ServerCall.Listener<ByteBuf> startCall(
                      public void onHalfClose() {
  }
                    call.sendHeaders(new Metadata());
   */
   * Shutdown all the client channels and then shutdown the server.
  public enum ExecutorType {
                    FlowWindowSize windowSize,
                      }
    }
      Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
        Enumeration<NetworkInterface> subInterfaces = networkInterface.getSubInterfaces();
                  if (!ignoreMessages.getAndSet(true)) {
                      public void onCancel() {
                    return new ServerCall.Listener<ByteBuf>() {
  /**

                      @Override
import io.netty.buffer.PooledByteBufAllocator;
    ThreadFactory serverThreadFactory = new DefaultThreadFactory("STF pool", true /* daemon */);


import java.util.concurrent.atomic.AtomicBoolean;
                        // Request next message
    // Create buffers of the desired size for requests and responses.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        while (subInterfaces.hasMoreElements()) {
                })
    final CountDownLatch latch = new CountDownLatch(callsPerChannel * channels.length);
    // Use a heap buffer for now, since MessageFramer doesn't know how to directly convert this
              @Override
                      @Override
          .build();
   * sudo tc qdisc add dev lo parent 1:1 handle 2: netem delay 0.1ms rate 10gbit
                    call.request(1);
        .setType(MethodType.UNARY)
          public void onError(Throwable t) {
                      }
   * Resolve the address bound to the benchmark interface. Currently we assume it's a
              @Override
  public enum ChannelType {

    logger.fine("shutting down server");
    response.writerIndex(response.capacity() - 1);
                        message.release();
                  public ServerCall.Listener<ByteBuf> startCall(
import java.net.SocketAddress;

                          call.sendMessage(response.slice());
    MessageSize(int bytes) {
    try {
        final AtomicReference<StreamObserver<ByteBuf>> requestObserverRef =
  }

              public void onCompleted() {
      final AtomicLong counter, final AtomicBoolean record, final AtomicBoolean done,

import java.util.concurrent.atomic.AtomicReference;

   * Support channel types.

                    };
   * {@code done.get()} is true. Each completed call will increment the counter by the specified
        final AtomicBoolean ignoreMessages = new AtomicBoolean();
import io.grpc.ClientCall;
                      final ServerCall<ByteBuf, ByteBuf> call,
              }
                      }
                    call.request(1);
            });
              public void onNext(ByteBuf value) {
                  @Override
      for (int i = 0; i < callsPerChannel; i++) {
  protected CountDownLatch startFlowControlledStreamingCalls(int callsPerChannel,
    ThreadFactory clientThreadFactory = new DefaultThreadFactory("CTF pool", true /* daemon */);
  protected Server server;
    server.shutdown();
   */
 * See the License for the specific language governing permissions and

          @Override
        NetworkInterface networkInterface = networkInterfaces.nextElement();
    return latch;
    // Always set connection and stream window size to same value
  private static final Logger logger = Logger.getLogger(AbstractBenchmark.class.getName());
          public void onNext(ByteBuf value) {
  /**
import java.util.concurrent.ThreadFactory;
      serverBuilder.directExecutor();

                        // no-op
        .setType(MethodType.BIDI_STREAMING)
                })
import io.netty.channel.local.LocalChannel;
      }
                      @Override
                      final ServerCall<ByteBuf, ByteBuf> call,
              @Override
        logger.warning("Failed to shutdown client");
      }
 *
  protected CountDownLatch startStreamingCalls(int callsPerChannel, final AtomicLong counter,
        StreamObserver<ByteBuf> requestObserver = ClientCalls.asyncBidiStreamingCall(
        tmp = InetAddress.getLocalHost();
   * <p>>This allows traffic shaping to be applied to an IP address and to have the benchmarks
        throw new RuntimeException(uhe);
        .setFullMethodName("benchmark/pingPong")
      }
   */
    }
 * Licensed under the Apache License, Version 2.0 (the "License");
                latch.countDown();
        System.out.println(
import io.grpc.MethodDescriptor;
      SocketAddress address = sock.getLocalSocketAddress();
                  @Override
    final CountDownLatch latch = new CountDownLatch(callsPerChannel * channels.length);
   *            u32 match ip dst 127.127.127.127 flowid 2:1
    server = serverBuilder.build();
          }
    PooledByteBufAllocator alloc = PooledByteBufAllocator.DEFAULT;
                  counter.addAndGet(counterDelta);
   * Start a continuously executing set of duplex streaming ping-pong calls that will terminate when
        StreamObserver<ByteBuf> requestObserver = ClientCalls.asyncBidiStreamingCall(
            .addMethod(flowControlledStreaming, new ServerCallHandler<ByteBuf, ByteBuf>() {
                      public void onComplete() {
                      @Override
    }
import java.net.UnknownHostException;
          }
                    return new ServerCall.Listener<ByteBuf>() {
  public enum MessageSize {
   * </pre>
                        // Request next message
      }
            .addMethod(pingPongMethod, new ServerCallHandler<ByteBuf, ByteBuf>() {

              }
        .build();
  }
      for (int i = 0; i < callsPerChannel; i++) {
   * {@code done.get()} is true. Each completed call will increment the counter by the specified
  }

      channelBuilder.directExecutor();
                latch.countDown();
import java.util.logging.Level;
import io.grpc.InsecureServerCredentials;

              }
   * child interface of the loopback interface with the term 'benchmark' in its name.
            }
        ServerServiceDefinition.builder(
            new AtomicReference<>();
                flowControlledStreaming))
      final AtomicBoolean record, final AtomicBoolean done, final long counterDelta) {
    InetAddress tmp = null;
            streamingCall,
                        }
            new StreamObserver<ByteBuf>() {
        requestObserver.onNext(request.slice());
    serverBuilder.workerEventLoopGroup(new NioEventLoopGroup(0, serverThreadFactory));
  protected MethodDescriptor<ByteBuf, ByteBuf> unaryMethod;
import io.grpc.ServerCallHandler;
import io.grpc.ServiceDescriptor;
    NIO, LOCAL;
      serverBuilder = NettyServerBuilder.forAddress(address, serverCreds);
      channelBuilder = NettyChannelBuilder.forAddress(address);

                })
import io.grpc.ServerCredentials;
        // Add some outstanding requests to ensure the server is filling the connection
   * sudo ip addr add dev lo 127.127.127.127/32 label lo:benchmark
    logger.fine("shutting down channels");
      System.out.println("\nWARNING: Error trying to resolve benchmark interface \n" +  se);

import java.util.Enumeration;
          }
        requestObserverRef.set(requestObserver);

                    call.request(1);
          public void onCompleted() {
      final long counterDelta) {
  /**
                        call.sendMessage(response.slice());
  protected AbstractBenchmark() {
  /**
import io.netty.channel.local.LocalAddress;
    }
    for (final ManagedChannel channel : channels) {
              }
    serverBuilder.flowControlWindow(windowSize.bytes());
                          call.sendMessage(response.slice());
                        call.close(Status.OK, new Metadata());
                    MessageSize responseSize,
                                 final AtomicBoolean done,
                    call.sendHeaders(new Metadata());

   */
        requestObserverRef.set(requestObserver);
        }

        final AtomicBoolean ignoreMessages = new AtomicBoolean();
  /**
            done.set(true);
                latch.countDown();
        .setRequestMarshaller(new ByteBufOutputMarshaller())
                if (done.get()) {
import io.grpc.netty.NettyChannelBuilder;
   */
import java.net.SocketException;
                      @Override
                      public void onCancel() {
import io.grpc.MethodDescriptor.MethodType;

                      @Override
import java.util.concurrent.CountDownLatch;
   * sudo tc filter add dev lo parent 1:0 protocol ip prio 1  \
   */
    private final int bytes;
              @Override
import java.util.concurrent.atomic.AtomicLong;
import io.grpc.netty.NegotiationType;
                      @Override
      serverBuilder = NettyServerBuilder.forAddress(address, serverCreds)
                  return;
/**
   * Start a continuously executing set of unary calls that will terminate when

      sock.bind(new InetSocketAddress(BENCHMARK_ADDR, 0));
    pingPongMethod = unaryMethod.toBuilder()
        final ClientCall<ByteBuf, ByteBuf> streamingCall =
                        call.sendMessage(response.slice());
              @Override
    // https://github.com/grpc/grpc-java/issues/2062#issuecomment-234646216
 * you may not use this file except in compliance with the License.
  protected ManagedChannel[] channels;
                        while (call.isReady()) {
    flowControlledStreaming = pingPongMethod.toBuilder()
                      public void onMessage(ByteBuf message) {

    if (!server.awaitTermination(5, TimeUnit.SECONDS)) {
                        call.request(1);
            if (!done.get()) {
                if (done.get()) {
 *     http://www.apache.org/licenses/LICENSE-2.0
                logger.log(Level.WARNING, "call error", t);
                + subLoopback.getDisplayName() + "\n\n");
   * sudo tc qdisc add dev lo root handle 1: prio
    } else {

    // Simple method that sends and receives NettyByteBuf
                      Metadata headers) {
              public void onCompleted() {
public abstract class AbstractBenchmark {
 *
    public int bytes() {
            streamingCall,
                      public void onReady() {


 */
            new StreamObserver<ByteBuf>() {
    }
            tmp = subLoopback.getInetAddresses().nextElement();
 * Unless required by applicable law or agreed to in writing, software
                  @Override
import io.netty.util.concurrent.DefaultThreadFactory;
                      @Override
                  }
      }
import io.netty.channel.socket.nio.NioServerSocketChannel;
                }
      }
      if (!channel.awaitTermination(1, TimeUnit.SECONDS)) {

                      @Override
              }
    }

                // request is called automatically because the observer implicitly has auto
   * binding so that it appears as a child interface.
 */
   * delta which benchmarks can use to measure QPS or bandwidth.
import java.net.ServerSocket;
    }
                  if (!ignoreMessages.getAndSet(true)) {
    FlowWindowSize(int bytes) {
  /**
      for (int i = 0; i < callsPerChannel; i++) {
   * delta which benchmarks can use to measure messages per second or bandwidth.

          NetworkInterface subLoopback = subInterfaces.nextElement();
 *
  /**
  private static final CallOptions CALL_OPTIONS = CallOptions.DEFAULT;
import java.util.concurrent.TimeUnit;
 * distributed under the License is distributed on an "AS IS" BASIS,
            .build());
   * <pre>
                if (record.get()) {

                  }
            .addMethod(unaryMethod, new ServerCallHandler<ByteBuf, ByteBuf>() {

                    int maxConcurrentStreams,
    }
          .eventLoopGroup(new NioEventLoopGroup(1, clientThreadFactory))
package io.grpc.benchmarks.netty;
    for (final ManagedChannel channel : channels) {
    if (channelType == ChannelType.LOCAL) {

    if (serverExecutor == ExecutorType.DIRECT) {
    // by default
                      @Override

            new ServiceDescriptor("benchmark",
              public void onNext(ByteBuf value) {

                                 final long counterDelta) {
  /**
      LocalAddress address = new LocalAddress("netty-e2e-benchmark");
   * do traffic shaping, bind that IP to the loopback adapter and then apply a label to that
                // inbound flow control
                }
    logger.fine("channels shut down");
import io.grpc.stub.ClientCalls;
  }
                        message.release();
    }
                        while (call.isReady()) {
            System.out.println("\nResolved benchmark address to " + tmp + " on "
      logger.warning("Failed to shutdown server");
          }
  protected ByteBuf request;
        observer.onCompleted();
      return bytes;
import io.grpc.ServerCall;

 * You may obtain a copy of the License at

    serverBuilder.bossEventLoopGroup(new NioEventLoopGroup(1, serverThreadFactory));
  /**
   * Standard message sizes.
   * Executor types used by Channel & Server.
                StreamObserver<ByteBuf> obs = requestObserverRef.get();
                      public void onCancel() {
                      public void onComplete() {
import io.netty.channel.local.LocalServerChannel;
import java.net.NetworkInterface;
      channels[i] = channelBuilder
import io.grpc.Status;
                      }
    DEFAULT, DIRECT;

                  return;
import io.netty.buffer.ByteBuf;


    // Build and start the clients and servers
                      @Override
   * delta which benchmarks can use to measure messages per second or bandwidth.

      // Use a dedicated event-loop for each channel
      channelBuilder.channelType(LocalChannel.class, LocalAddress.class);
    }
    for (int i = 0; i < channelCount; i++) {
              @Override
  private static final InetAddress BENCHMARK_ADDR = buildBenchmarkAddr();
      sock.close();
                    requestObserverRef.get().onCompleted();
      return bytes;

import java.net.InetSocketAddress;
   * Start a continuously executing set of duplex streaming ping-pong calls that will terminate when
                  public ServerCall.Listener<ByteBuf> startCall(
   * sudo tc qdisc del dev lo root
  }
        streamingCall.request(5);
/*
                      Metadata headers) {
    ServerCredentials serverCreds = InsecureServerCredentials.create();
  }
                    };
        .setFullMethodName("benchmark/unary")
import java.util.logging.Logger;
    } catch (SocketException se) {
  public enum FlowWindowSize {
            counter.addAndGet(counterDelta);
    }
                      }
    channelBuilder.negotiationType(NegotiationType.PLAINTEXT);
      outer: while (networkInterfaces.hasMoreElements()) {
        StreamObserver<ByteBuf> observer = new StreamObserver<ByteBuf>() {
  private MethodDescriptor<ByteBuf, ByteBuf> pingPongMethod;
      } catch (UnknownHostException uhe) {
   * {@code done.get()} is true. Each completed call will increment the counter by the specified

      ServerSocket sock = new ServerSocket();
                        call.request(1);
                      public void onHalfClose() {
                requestObserverRef.get().onNext(request.slice());
    for (final ManagedChannel channel : channels) {
  @SuppressWarnings("JdkObsolete") // No choice but to use Enumeration
        requestObserver.onNext(request.slice());

   */
                      }
      this.bytes = bytes;
        .build();
                    };
import io.grpc.netty.NettyServerBuilder;
                      }
                                 final AtomicLong counter,
                latch.countDown();
            });
import io.grpc.Metadata;
                    ChannelType channelType,
                      }
                pingPongMethod,
import io.grpc.CallOptions;

 * limitations under the License.
  /**
          if (subLoopback.getDisplayName().contains("benchmark")) {

    SMALL(10), MEDIUM(1024), LARGE(65536), JUMBO(1048576);
    }
                      }
   *
    NettyServerBuilder serverBuilder;
   */
        .setResponseMarshaller(new ByteBufOutputMarshaller())
          .channelType(NioServerSocketChannel.class);
      channel.shutdown();
    logger.fine("server shut down");
  protected ByteBuf response;
    if (clientExecutor == ExecutorType.DIRECT) {
                    ExecutorType serverExecutor,
                    return new ServerCall.Listener<ByteBuf>() {
                      }
                  channel.newCall(unaryMethod, CALL_OPTIONS), slice, this);
    }
    SMALL(16383), MEDIUM(65535), LARGE(1048575), JUMBO(8388607);
                  }

                    call.sendHeaders(new Metadata());
                    obs.onCompleted();
              public void onError(Throwable t) {
    for (ManagedChannel channel : channels) {

  protected void startUnaryCalls(int callsPerChannel,
        .setFullMethodName("benchmark/flowControlledStreaming")
    channels = new ManagedChannel[channelCount];
    return latch;
}

      serverBuilder.channelType(LocalServerChannel.class);
    if (tmp == null) {
            new AtomicReference<>();
                if (record.get()) {

    request.writerIndex(request.capacity() - 1);
                  counter.addAndGet(counterDelta);
                    int channelCount) throws Exception {
                        }
              public void onError(Throwable t) {
import io.grpc.ManagedChannel;
    // TODO(carl-mastrangelo): convert this into a regular buffer() call.  See
    // Max out at 1MB to avoid creating messages larger than Netty's buffer pool can handle
            "\nWARNING: Unable to resolve benchmark interface, defaulting to localhost");
                      public void onHalfClose() {

      try {
    }
  private static InetAddress buildBenchmarkAddr() {
                // inbound flow control
   */
import io.grpc.benchmarks.ByteBufOutputMarshaller;
                      public void onMessage(ByteBuf message) {
                      final ServerCall<ByteBuf, ByteBuf> call,
    }
 * Copyright 2015 The gRPC Authors
import io.grpc.stub.StreamObserver;
                    MessageSize requestSize,
    serverBuilder.maxConcurrentCallsPerConnection(maxConcurrentStreams);
  private MethodDescriptor<ByteBuf, ByteBuf> flowControlledStreaming;
                        call.close(Status.OK, new Metadata());
            break outer;
            channel.newCall(flowControlledStreaming, CALL_OPTIONS);
                }
                      @Override
                        message.release();
import io.netty.channel.socket.nio.NioSocketChannel;
    response = alloc.heapBuffer(responseSize.bytes());
    }
  protected void teardown() throws Exception {
                        call.close(Status.OK, new Metadata());
        final AtomicReference<StreamObserver<ByteBuf>> requestObserverRef =
