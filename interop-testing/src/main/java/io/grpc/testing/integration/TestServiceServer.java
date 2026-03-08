import com.google.common.annotations.VisibleForTesting;
          }
        .build()
    for (String arg : args) {
      case IPV4:
  }
                try {
        serverBuilder =
public class TestServiceServer {
      } else {
              + "\n  --local_handshaker_port=PORT"
    if (server != null) {
      serverCreds = InsecureServerCredentials.create();
 *     http://www.apache.org/licenses/LICENSE-2.0
    MetricRecorder metricRecorder = MetricRecorder.newInstance();
              + "\n  --port=PORT           Port to connect to. Default " + s.port
        serverCreds = AltsServerCredentials.newBuilder()
    }
    if (!server.awaitTermination(5, TimeUnit.SECONDS)) {
import io.grpc.ServerCredentials;
      } else if ("use_alts".equals(key)) {
  public static void main(String[] args) throws Exception {
    ServerCredentials serverCreds;
}

        localHandshakerPort = Integer.parseInt(value);

        for (SocketAddress address : v6Addresses) {
  private boolean useTls = true;
import io.grpc.services.MetricRecorder;
          ((NettyServerBuilder) serverBuilder).addListenAddress(v4Address);
          TlsTesting.loadCert("server1.pem"), TlsTesting.loadCert("server1.key"));
    if (useAlts) {
  @SuppressWarnings("AddressSelection")
        throw new AssertionError("Unknown address type: " + addressType);
  private int localHandshakerPort = -1;
import java.util.Locale;
      String key = parts[0];

      } else if ("local_handshaker_port".equals(key)) {
import io.grpc.ServerBuilder;
/*
 * Unless required by applicable law or agreed to in writing, software
      } else if ("grpc_version".equals(key)) {
        usage = true;
    server = serverBuilder
            .enableUntrustedAltsForTesting()
                }
  @VisibleForTesting
                  e.printStackTrace();
import io.grpc.testing.TlsTesting;
        .maxInboundMessageSize(AbstractInteropTest.MAX_MESSAGE_SIZE)
    boolean usage = false;
    }
  private void blockUntilShutdown() throws InterruptedException {
  void parseArgs(String[] args) {
      System.out.println(
        InetSocketAddress localV6Address = new InetSocketAddress("::1", port);
/** Server that manages startup/shutdown of a single {@code TestService}. */
              + "\n  --address_type=IPV4|IPV6|IPV4_IPV6"
    } else {

 *
import java.net.SocketAddress;
import java.util.concurrent.Executors;
              + "\n                        What type of addresses to listen on. Default IPV4_IPV6"

      } else if ("use_tls".equals(key)) {
        usage = true;
              + "\n                        Use local ALTS handshaker service on the specified port "
 *
      serverCreds = TlsServerCredentials.create(
 *

              public void run() {
  private boolean useAlts = false;
                new TestServiceImpl(executor, metricRecorder), TestServiceImpl.interceptors()))
    // - IPV4_IPV6: bind to wildcard which covers all addresses on all interfaces of both families
                } catch (Exception e) {
      }
        }
        .addService(orcaOobService)
 * Copyright 2014 The gRPC Authors
        serverBuilder = Grpc.newServerBuilderForPort(port, serverCreds);
              @Override
  }
    if (server.useTls) {
package io.grpc.testing.integration;
        if (!"2".equals(value)) {
        break;
 * limitations under the License.
        break;
            });
              + "\n"
        .start();
  @VisibleForTesting
      } else if ("address_type".equals(key)) {
import java.util.concurrent.TimeUnit;
    executor = Executors.newSingleThreadScheduledExecutor();
import io.grpc.xds.orca.OrcaServiceImpl;
    }
 */

                  System.out.println("Shutting down");
      case IPV4_IPV6:
  /** The main application allowing this server to be launched from the command line. */
      }
        serverBuilder =
        if (v4Address != null && !v4Address.equals(localV4Address)) {
        useAlts = Boolean.parseBoolean(value);
        break;
  private Server server;
import io.grpc.InsecureServerCredentials;
    System.out.println("Server started on port " + server.port);
        OrcaServiceImpl.createService(executor, metricRecorder, 1, TimeUnit.SECONDS);
    }
    server.blockUntilShutdown();
          usage = true;
    // Create ServerBuilder with appropriate addresses
        port = Integer.parseInt(value);
 * Licensed under the Apache License, Version 2.0 (the "License");
              + "\n                        Default " + s.useAlts
import io.grpc.ServerInterceptors;
import java.util.List;
  void start() throws Exception {
    server.start();
            new Thread() {
      }
  }
import io.grpc.netty.NettyServerBuilder;
    final TestServiceServer server = new TestServiceServer();
  void stop() throws Exception {
            .setHandshakerAddressForTesting("localhost:" + localHandshakerPort).build();
import io.grpc.alts.AltsServerCredentials;
        List<SocketAddress> v6Addresses = Util.getV6Addresses(port);
        serverCreds = AltsServerCredentials.create();
        usage = true;
      if (localHandshakerPort > -1) {
              + "\n  --use_tls=true|false  Whether to use TLS. Default " + s.useTls
        }
              + "\n                        for testing. Only effective when --use_alts=true."
            NettyServerBuilder.forAddress(localV6Address, serverCreds);


        .addService(
              + "\n  --use_alts=true|false Whether to use ALTS. Enable ALTS will disable TLS."
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    }
      System.out.println(
      TestServiceServer s = new TestServiceServer();
          if (!address.equals(localV6Address)) {
          break;
        usage = true;
 * you may not use this file except in compliance with the License.
      if (!arg.startsWith("--")) {
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
      default:
  int getPort() {
                  server.stop();
  @VisibleForTesting
  @VisibleForTesting
          System.err.println("Only grpc version 2 is supported");
    }
import io.grpc.BindableService;
    if (usage) {

      String[] parts = arg.substring(2).split("=", 2);
import io.grpc.Grpc;
            ServerInterceptors.intercept(
        break;
  }
      case IPV6:
    }
    server.shutdownNow();
    MoreExecutors.shutdownAndAwaitTermination(executor, 5, TimeUnit.SECONDS);
      }
  }
  private Util.AddressType addressType = Util.AddressType.IPV4_IPV6;
        SocketAddress v4Address = Util.getV4Address(port);
        }
import com.google.common.util.concurrent.MoreExecutors;
      useTls = false;
    ServerBuilder<?> serverBuilder;
import java.util.concurrent.ScheduledExecutorService;
    // - IPV6: bind to all v6 addresses for local hostname + v6 localhost
import io.grpc.Server;
import io.grpc.TlsServerCredentials;
      }
        System.err.println("Unknown argument: " + key);
      System.err.println("Timed out waiting for server shutdown");
        .intercept(OrcaMetricReportingServerInterceptor.create(metricRecorder))
      );
        break;
        addressType = Util.AddressType.valueOf(value.toUpperCase(Locale.ROOT));
 * You may obtain a copy of the License at

    server.parseArgs(args);
      server.awaitTermination();
          "Usage: [ARGS...]"
          "\nUsing fake CA for TLS certificate. Test clients should expect host\n"
import java.net.InetSocketAddress;
    switch (addressType) {

      String value = parts[1];
      if ("port".equals(key)) {
            NettyServerBuilder.forAddress(localV4Address, serverCreds);
  private int port = 8080;
              + "--server_host_override=foo.test.google.fr --use_test_ca=true\n");
              @SuppressWarnings("CatchAndPrintStackTrace")
      System.exit(1);
        break;
    BindableService orcaOobService =
        break;
            ((NettyServerBuilder) serverBuilder).addListenAddress(address);
        System.err.println("All arguments must start with '--': " + arg);
      if ("help".equals(key)) {
        useTls = Boolean.parseBoolean(value);
 * See the License for the specific language governing permissions and

      if (parts.length != 2) {
    if (useAlts) {
        .addShutdownHook(
      } else {
    Runtime.getRuntime()
              + "*.test.google.fr and our test CA. For the Java test client binary, use:\n"
    return server.getPort();
  private ScheduledExecutorService executor;
        InetSocketAddress localV4Address = new InetSocketAddress("127.0.0.1", port);
        System.err.println("All arguments must be of the form --arg=value");
    // - IPV4: bind to v4 address for local hostname + v4 localhost
    } else if (useTls) {
  /** Await termination on the main thread since the grpc library uses daemon threads. */
              }
import io.grpc.xds.orca.OrcaMetricReportingServerInterceptor;
    }
