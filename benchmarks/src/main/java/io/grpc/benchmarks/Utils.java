      } else {
        }
import java.net.ServerSocket;
    String filePath = value.substring(UNIX_DOMAIN_SOCKET_PREFIX.length());
  }
import com.google.common.util.concurrent.UncaughtExceptionHandlers;
    if (request.getResponseSize() > 0) {
        try {
import java.io.File;
    }
            .eventLoopGroup(new NioEventLoopGroup(0, tf))
      builder = OkHttpChannelBuilder.forTarget(target, credentials)

            transport, flowControlWindow);

      credentials = InsecureChannelCredentials.create();
    } else {
import java.util.concurrent.ForkJoinPool.ForkJoinWorkerThreadFactory;
      return domainAddress;
      DomainSocketAddress domainAddress = parseUnixSocketAddress(value);
            public ForkJoinWorkerThread newThread(ForkJoinPool pool) {
    ManagedChannelBuilder<?> builder;
            .eventLoopGroup(new EpollEventLoopGroup(0, tf))
  public static void saveHistogram(Histogram histogram, String filename) throws IOException {
  public static SimpleResponse makeResponse(SimpleRequest request) {
    } finally {
    return clientExecutor;
import java.net.SocketAddress;
 *
      }
        .build();
      // TODO(carl-mastrangelo): This should not be necessary.  I don't know where this should be
    }
        builder = configureNetty(
    }
 * See the License for the specific language governing permissions and
      }
 *     http://www.apache.org/licenses/LICENSE-2.0
              return thread;
      return port;
            "Address must be a unix:// path or be in the form host:port. Got: " + value);
      // Standard TCP/IP address.
    if (!file.isAbsolute()) {
      clientExecutor = new ForkJoinPool(
      int port = serverSocket.getLocalPort();
      }
      }
  public static SocketAddress parseServerSocketAddress(String value) {
    } catch (IOException e) {
      case NETTY_EPOLL:
    } else {
        }
    } else {
      log = new PrintStream(new FileOutputStream(file), false);
import static java.util.concurrent.ForkJoinPool.defaultForkJoinWorkerThreadFactory;
      throw new IllegalArgumentException("File path must be absolute: " + filePath);

        builder
      file = new File(filename);
  public static boolean parseBoolean(String value) {
  public static final int DEFAULT_FLOW_CONTROL_WINDOW =
        System.err.println("Failed deleting previous histogram file: " + file.getAbsolutePath());
    File file = new File(filePath);
 */
    return SimpleRequest.newBuilder()
public final class Utils {


        boolean tls, boolean testca, @Nullable String authorityOverride,
            NettyChannelBuilder.forAddress(parseUnixSocketAddress(target), credentials),
      }
  private static DomainSocketAddress parseUnixSocketAddress(String value) {
    ChannelCredentials credentials;
        // These classes only work on Linux.
        int flowControlWindow, boolean directExecutor) {
        throw Status.INTERNAL.augmentDescription("Error creating payload.").asRuntimeException();
              thread.setName("grpc-client-app-" + "-" + num.getAndIncrement());
      builder.directExecutor();
      default:
  }
  /**
    if (directExecutor) {
      }
    ByteString body = ByteString.copyFrom(new byte[reqLength]);
import java.io.IOException;
    try {
package io.grpc.benchmarks;
import io.grpc.ChannelCredentials;
import io.netty.channel.epoll.EpollDomainSocketChannel;


        "Must start with %s: %s", UNIX_DOMAIN_SOCKET_PREFIX, value);
        throw new RuntimeException(ex);
    }
 *
    DefaultThreadFactory tf = new DefaultThreadFactory("client-elg-", true /*daemon */);
      return SimpleResponse.newBuilder().setPayload(payload).build();

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   */
   * Construct a {@link SimpleRequest} with the specified dimensions.
  /**
 * Unless required by applicable law or agreed to in writing, software
  }
    }
    }
import io.grpc.okhttp.OkHttpChannelBuilder;
      } catch (IOException ex) {
      if (parts.length < 2) {
      NettyChannelBuilder builder, Transport transport, int flowControlWindow) {
  private Utils() {
        .setType(payloadType)
      ByteString body = ByteString.copyFrom(new byte[request.getResponseSize()]);
          }, UncaughtExceptionHandlers.systemExit(), true /* async */);

import com.google.protobuf.ByteString;
   * Create a {@link ManagedChannel} for the given parameters.
          .flowControlWindow(flowControlWindow);
   * creating new sockets without a specific port.

      if (file.exists() && !file.delete()) {
 * Licensed under the Apache License, Version 2.0 (the "License");
        builder
    }
  }
}
import io.grpc.testing.TlsTesting;
import javax.annotation.Nullable;
      NettyChannelBuilder.DEFAULT_FLOW_CONTROL_WINDOW;
      serverSocket.close();
 * limitations under the License.
import io.grpc.ManagedChannelBuilder;
      builder.executor(getExecutor());
          file.deleteOnExit();
      ServerSocket serverSocket = new ServerSocket(0);
      // put.  Move it somewhere else, or remove it if no longer necessary.
import java.util.concurrent.atomic.AtomicInteger;
        .setResponseSize(respLength)
    if (value.startsWith(UNIX_DOMAIN_SOCKET_PREFIX)) {
      case NETTY_NIO:
    // Create the underlying file for the Unix Domain Socket.
                                          int respLength) {
        } catch (IOException ex) {
 * Copyright 2015 The gRPC Authors
    PrintStream log = null;
   */
import io.grpc.Status;
  private static ExecutorService clientExecutor;
   * Warning: Not thread safe. May see "BindException: Address already in use: bind" if using the
import io.netty.channel.epoll.EpollSocketChannel;
      // See: https://github.com/grpc/grpc-java/issues/2119
            .channelType(EpollSocketChannel.class, InetSocketAddress.class);

/*
  /**
      throw new RuntimeException(e);
    }
import io.grpc.benchmarks.proto.Messages;
import java.util.concurrent.ForkJoinPool;

import io.grpc.benchmarks.proto.Messages.SimpleResponse;
import java.util.concurrent.ForkJoinWorkerThread;
    File file;
        builder = configureNetty(
    // Unix Domain Socket address.

    // Create the SocketAddress referencing the file.
import io.netty.channel.socket.nio.NioSocketChannel;
    return builder;
        .setBody(body)
import io.netty.channel.unix.DomainSocketAddress;
      Payload payload = Payload.newBuilder().setType(type).setBody(body).build();
  public static int pickUnusedPort() {
  }
    try {
        .setPayload(payload)

        value.startsWith(UNIX_DOMAIN_SOCKET_PREFIX),
          credentials = TlsChannelCredentials.newBuilder()
      if (log != null) {

   * Picks a port that is not used right at this moment.
 * distributed under the License is distributed on an "AS IS" BASIS,
        break;

      Messages.PayloadType type = request.getResponseType();
            final AtomicInteger num = new AtomicInteger();
      return new InetSocketAddress(host, port);
import com.google.common.base.Preconditions;
import java.util.concurrent.ExecutorService;
        log.close();
   * Construct a {@link SimpleResponse} for the given request.
    if (transport == Transport.OK_HTTP) {
   * Parse a {@link SocketAddress} from the given string.
  /**
      int port = Integer.parseInt(parts[1]);
    return value.isEmpty() || Boolean.parseBoolean(value);
      try {
import io.netty.channel.nio.NioEventLoopGroup;
              .trustManager(TlsTesting.loadCert("ca.pem"))

    if (clientExecutor == null) {
   */
  // Value quantization will be no more than 1%. See the README of HdrHistogram for more details.
 * You may obtain a copy of the License at

        throw new IllegalArgumentException("Unsupported transport: " + transport);
    switch (transport) {
import io.grpc.netty.NettyChannelBuilder;
      String[] parts = value.split(":", 2);
import io.netty.channel.epoll.EpollEventLoopGroup;

/**

            .channelType(NioSocketChannel.class, InetSocketAddress.class);
  }
        .build();
import io.netty.util.concurrent.DefaultThreadFactory;
  /**
        break;

        if (file.createNewFile()) {
          throw new RuntimeException(ex);
          Runtime.getRuntime().availableProcessors(),
  // The histogram can record values between 1 microsecond and 1 min.
            transport, flowControlWindow);
    }
      if (target.startsWith(UNIX_DOMAIN_SOCKET_PREFIX)) {
            @Override
   */
import java.net.InetSocketAddress;
    return builder.build();
            }
   * returned port to create a new server socket when other threads/processes are concurrently

      histogram.outputPercentileDistribution(log, 1.0);
import io.grpc.benchmarks.proto.Messages.Payload;
    }
    }
              .build();
  private static final String UNIX_DOMAIN_SOCKET_PREFIX = "unix://";
import org.HdrHistogram.Histogram;

import io.grpc.TlsChannelCredentials;
 * you may not use this file except in compliance with the License.


    return new DomainSocketAddress(file);
              ForkJoinWorkerThread thread = defaultForkJoinWorkerThreadFactory.newThread(pool);
import io.grpc.InsecureChannelCredentials;
   */
            .eventLoopGroup(new EpollEventLoopGroup(0, tf))
    if (tls) {
import java.io.PrintStream;
          // If this application created the file, delete it when the application exits.
  public static ManagedChannel newClientChannel(Transport transport, String target,
 * Utility methods to support benchmarking classes.
        break;
      if (testca) {
  private static NettyChannelBuilder configureNetty(

import java.io.FileOutputStream;
import io.grpc.benchmarks.proto.Messages.SimpleRequest;
import io.grpc.ManagedChannel;
  }
   * Save a {@link Histogram} to a file.
      case NETTY_UNIX_DOMAIN_SOCKET:
  }
  public static final long HISTOGRAM_MAX_VALUE = 60000000L;
  private static synchronized ExecutorService getExecutor() {
      File file = new File(domainAddress.path());
  public static final int HISTOGRAM_PRECISION = 2;
  }
        builder
    } else {
    Payload payload = Payload.newBuilder()
        .setResponseType(payloadType)
        // These classes only work on Linux.
    builder.flowControlWindow(flowControlWindow);

          new ForkJoinWorkerThreadFactory() {
      if (!Messages.PayloadType.COMPRESSABLE.equals(request.getResponseType())) {
    Preconditions.checkArgument(
      } else {
   */
              thread.setDaemon(true);
  }
  /**
  public static SimpleRequest makeRequest(Messages.PayloadType payloadType, int reqLength,
      }
    return SimpleResponse.getDefaultInstance();
      builder.overrideAuthority(authorityOverride);
    if (authorityOverride != null) {
  }
 *
        // Should never get here.
            NettyChannelBuilder.forTarget(target, credentials),
            .channelType(EpollDomainSocketChannel.class, DomainSocketAddress.class);
      String host = parts[0];
 */
        credentials = TlsChannelCredentials.create();
        throw new IllegalArgumentException(
