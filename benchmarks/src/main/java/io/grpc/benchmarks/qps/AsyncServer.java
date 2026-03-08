        }
            }
    // Always use the same canned response for bidi. This is allowed by the spec.
          // via the handler for onReady, we would never expect this callback to be able to
      Runnable onReady = () -> {
          return;
import java.io.IOException;
          (ServerCallStreamObserver<Messages.SimpleResponse>) observer;
      configBuilder.printUsage();
    }
    @Override
          Class<?> groupClass = Class.forName("io.netty.channel.epoll.EpollEventLoopGroup");
import io.grpc.benchmarks.Utils;

 * You may obtain a copy of the License at
      // TODO(spencerfang): flow control to stop reading when !responseObserver.isReady
        @Override
public class AsyncServer {
    public BenchmarkServiceImpl() {

        }
              (EventLoopGroup)
import io.grpc.testing.TlsTesting;

      };
        throw new IllegalArgumentException("Unsupported transport: " + config.transport);
import java.util.concurrent.atomic.AtomicInteger;
  public static void main(String... args) throws Exception {
import java.util.concurrent.ForkJoinPool.ForkJoinWorkerThreadFactory;
    switch (config.transport) {
import java.util.concurrent.ForkJoinPool;
  /** Equivalent of "main", but non-static. */
import io.netty.util.concurrent.DefaultThreadFactory;
          responseObserver.onCompleted();
import io.grpc.stub.StreamObserver;

        }
      }
              (EventLoopGroup)
    public StreamObserver<Messages.SimpleRequest> streamingFromClient(
      final ServerCallStreamObserver<Messages.SimpleResponse> responseObserver =
 *
    @Override
        try {
        public void onNext(Messages.SimpleRequest value) {
    final EventLoopGroup boss;
        public void onNext(final Messages.SimpleRequest request) {
    public void shutdown() {
          Class<? extends ServerChannel> channelClass = (Class<? extends ServerChannel>)
import java.util.concurrent.ForkJoinWorkerThread;
      InputStream cert = TlsTesting.loadCert("server1.pem");
        }
          responseObserver.onNext(BIDI_RESPONSE);
    public void unaryCall(Messages.SimpleRequest request,
    } catch (Exception e) {
        final StreamObserver<Messages.SimpleResponse> observer) {
      onReady.run();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
                    .withDescription("never received any requests").asException());
        @Override

          channelType = channelClass;
package io.grpc.benchmarks.qps;
        }
      // TODO(carl-mastrangelo): This should not be necessary.  I don't know where this should be
          break;
        public void onError(Throwable t) {
          responseObserver.onNext(response);
      };
/**
        }
          responseObserver.onNext(Utils.makeResponse(value));

          boss =
          @SuppressWarnings("unchecked")
        // Should never get here.
 * Copyright 2015 The gRPC Authors
      return new StreamObserver<Messages.SimpleRequest>() {
      // put.  Move it somewhere else, or remove it if no longer necessary.
        .newBuilder()
        while (responseObserver.isReady() && !responseObserver.isCancelled()) {
    return builder.build();
            responseObserver.onCompleted();
            public ForkJoinWorkerThread newThread(ForkJoinPool pool) {
        worker = new NioEventLoopGroup(0, tf);
      shutdown.set(true);
              thread.setName("grpc-server-app-" + "-" + num.getAndIncrement());
          }
        @Override
            @Override
        }
        }
        }
  /**
          if (shutdown.get()) {
      config = configBuilder.build(args);
          Class<? extends ServerChannel> channelClass = (Class<? extends ServerChannel>)

    NettyServerBuilder builder = NettyServerBuilder


      }
 * limitations under the License.
    }
        } catch (Exception e) {
    ServerConfiguration.Builder configBuilder = ServerConfiguration.newBuilder();

        }
    public void streamingFromServer(
  public void run(String[] args) throws Exception {
            responseObserver.onCompleted();
              Class.forName("io.netty.channel.epoll.EpollServerDomainSocketChannel");
          (ServerCallStreamObserver<Messages.SimpleResponse>) observer;
        while (responseObserver.isReady() && !responseObserver.isCancelled()) {

import io.grpc.Server;
import io.grpc.stub.ServerCallStreamObserver;

          // noop
          } else {
 * you may not use this file except in compliance with the License.

              Class.forName("io.netty.channel.epoll.EpollServerSocketChannel");
 */
    @Override

        @Override
          responseObserver.onError(t);
      case NETTY_UNIX_DOMAIN_SOCKET: {
                      .getConstructor(int.class, ThreadFactory.class)
import io.grpc.netty.NettyServerBuilder;
        @Override
      builder.directExecutor();
      // receive data forever and send data forever until client cancels or we shut down.
            responseObserver.onError(
            .setBody(ByteString.copyFrom(new byte[BIDI_RESPONSE_BYTES])).build())
        if (shutdown.get()) {
        .setPayload(Messages.Payload.newBuilder()
    private static final Messages.SimpleResponse BIDI_RESPONSE = Messages.SimpleResponse
          // other side cancelled
        }
        public void onCompleted() {

import java.util.concurrent.ThreadFactory;
    public StreamObserver<Messages.SimpleRequest> streamingBothWays(
              (EventLoopGroup)
    if (config.directExecutor) {
      default: {
        public void onNext(Messages.SimpleRequest value) {
        final StreamObserver<Messages.SimpleResponse> responseObserver) {
              ForkJoinWorkerThread thread =
        public void onCompleted() {
          }
      public void run() {
    final Server server = newServer(config);
          // other side closed with non OK
        if (shutdown.get()) {
      responseObserver.onNext(Utils.makeResponse(request));
      return;
        public void onCompleted() {

      responseObserver.setOnReadyHandler(onReady);
            responseObserver.onCompleted();
            final AtomicInteger num = new AtomicInteger();
      }
          }, UncaughtExceptionHandlers.systemExit(), true /* async */));
    }
        break;
            return;
 *     http://www.apache.org/licenses/LICENSE-2.0
   */
          Class<?> groupClass = Class.forName("io.netty.channel.epoll.EpollEventLoopGroup");
        channelType = NioServerSocketChannel.class;
                      .newInstance(1, tf);
      final ServerCallStreamObserver<Messages.SimpleResponse> responseObserver =
import com.google.common.util.concurrent.UncaughtExceptionHandlers;
import java.util.logging.Logger;
    private final AtomicBoolean shutdown = new AtomicBoolean();
        final StreamObserver<Messages.SimpleResponse> observer) {
 *
          worker =
      responseObserver.setOnReadyHandler(onReady);
      };
    server.awaitTermination();
    }
  private static final Logger log = Logger.getLogger(AsyncServer.class.getName());
  }
    }
    final Class<? extends ServerChannel> channelType;
                      .getConstructor(int.class, ThreadFactory.class)
        .channelType(channelType)

    Runtime.getRuntime().addShutdownHook(new Thread() {
                  groupClass
        .workerEventLoopGroup(worker)
          log.severe("clients should CANCEL the call to stop bidi streaming");
    new AsyncServer().run(args);
    final EventLoopGroup worker;
 * See the License for the specific language governing permissions and

      return new StreamObserver<Messages.SimpleRequest>() {
                      .getConstructor(int.class, ThreadFactory.class)
          // These classes are only available on linux.
    });
        @Override
        Messages.SimpleRequest lastSeen = null;
import io.grpc.benchmarks.proto.Messages;
  }
        }
        }
          responseObserver.onCompleted();
    }
    @Override
      }
import io.netty.channel.ServerChannel;
        }
                      .newInstance(1, tf);
              thread.setDaemon(true);

    ThreadFactory tf = new DefaultThreadFactory("server-elg-", true /*daemon */);
      responseObserver.onCompleted();
/*
        }
        .flowControlWindow(config.flowControlWindow);

      };
                  ForkJoinPool.defaultForkJoinWorkerThreadFactory.newThread(pool);
      };
                      .newInstance(0, tf);
      InputStream key = TlsTesting.loadCert("server1.key");
          new ForkJoinWorkerThreadFactory() {
    try {
          @SuppressWarnings("unchecked")
    }
      onReady.run();
    public StreamObserver<Messages.SimpleRequest> streamingCall(
        @Override
        @Override
            return;
          // the operation. Also because copyWithFlowControl hogs the inbound network thread
    ServerConfiguration config;
              (EventLoopGroup)
  public static class BenchmarkServiceImpl extends BenchmarkServiceGrpc.BenchmarkServiceImplBase {
        StreamObserver<Messages.SimpleResponse> responseObserver) {


    if (config.tls) {
          e.printStackTrace();
          responseObserver.onError(t);
import io.grpc.Status;

}
        .bossEventLoopGroup(boss)
 * distributed under the License is distributed on an "AS IS" BASIS,
      case NETTY_EPOLL: {
import io.netty.channel.socket.nio.NioServerSocketChannel;
        public void onError(Throwable t) {
          (ServerCallStreamObserver<Messages.SimpleResponse>) observer;
        }
    }
      System.out.println("Using fake CA for TLS certificate.\n"
                  groupClass
          if (shutdown.get()) {
          boss =
                Status.FAILED_PRECONDITION
      // send forever, until the client cancels or we shut down
        try {

          }
          throw new RuntimeException(e);
 * Licensed under the Apache License, Version 2.0 (the "License");
          // run anyways.
        @Override
      }
        boss = new NioEventLoopGroup(1, tf);
    }
import java.io.InputStream;
                      .getConstructor(int.class, ThreadFactory.class)
    server.start();
      @SuppressWarnings("CatchAndPrintStackTrace")
              return thread;
        } catch (Exception e) {
    @Override
        public void onError(Throwable t) {
          // Should never happen, because clients should cancel this call in order to stop
          + "Run the Java client with --tls --testca");
      case NETTY_NIO: {
 */
            responseObserver.onNext(Utils.makeResponse(lastSeen));
          throw new RuntimeException(e);
import io.grpc.benchmarks.proto.BenchmarkServiceGrpc;
          worker =
      final Messages.SimpleResponse response = Utils.makeResponse(request);
          server.shutdown();
 * Unless required by applicable law or agreed to in writing, software
    }
          channelType = channelClass;
                  groupClass
      builder.executor(new ForkJoinPool(Runtime.getRuntime().availableProcessors(),
import com.google.protobuf.ByteString;
      // See: https://github.com/grpc/grpc-java/issues/2119
import io.netty.channel.EventLoopGroup;

        .addService(new BenchmarkServiceImpl())
      builder.useTransportSecurity(cert, key);
                  groupClass
        final StreamObserver<Messages.SimpleResponse> observer) {
        .build();
    private static final int BIDI_RESPONSE_BYTES = 100;
    System.out.println("QPS Server started on " + config.address);
          // other side closed with non OK
      return new StreamObserver<Messages.SimpleRequest>() {
import io.netty.channel.nio.NioEventLoopGroup;
  static Server newServer(ServerConfiguration config) throws IOException {

          // These classes are only available on linux.
          break;
          // other side closed with OK
      System.out.println(e.getMessage());
          responseObserver.onCompleted();
          if (lastSeen != null) {
        } catch (Exception e) {

      @Override
  }
        .forAddress(config.address)
import java.util.concurrent.atomic.AtomicBoolean;
 *

   * checkstyle complains if there is no javadoc comment here.
          lastSeen = value;
 * QPS server using the non-blocking API.
    } else {
    }
      Runnable onReady = () -> {
        final Messages.SimpleRequest request,
        try {
  }
                      .newInstance(0, tf);
      final ServerCallStreamObserver<Messages.SimpleResponse> responseObserver =
          System.out.println("QPS Server shutting down");
          return;
