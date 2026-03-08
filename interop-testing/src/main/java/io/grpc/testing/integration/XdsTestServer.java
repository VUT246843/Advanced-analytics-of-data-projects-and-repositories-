          } catch (NumberFormatException e) {
        if (callBehavior.startsWith(CALL_BEHAVIOR_ERROR_CODE)) {
          if (attemptNum == succeedOnAttemptNum) {
    }
import io.grpc.health.v1.HealthCheckResponse.ServingStatus;
          break;
        port = Integer.valueOf(value);
import io.grpc.ServerCall;
    if (!server.awaitTermination(5, TimeUnit.SECONDS)) {
import com.google.common.collect.ImmutableMap;
    }
      }
        }
      List<String> callBehaviors = getCallBehaviors(requestHeaders);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      health.setStatus("", ServingStatus.SERVING);
    final XdsTestServer server = new XdsTestServer();
    private XdsUpdateHealthServiceImpl(HealthStatusManager health) {
              .build();
}
              .addPropertiesSupplier(() -> ImmutableMap.of(
                  System.out.println("Shutting down");
import java.net.InetSocketAddress;
            );
  private static final String CALL_BEHAVIOR_SLEEP_VALUE = "sleep-";
              .addService(ProtoReflectionServiceV1.newInstance())
import io.grpc.ForwardingServerCall.SimpleForwardingServerCall;
          }
      }
        if (callBehavior.equals(CALL_BEHAVIOR_KEEP_OPEN_VALUE)) {
      if (parts.length != 2) {
                new Metadata());
      server =
              .getOpenTelemetrySdk())
import io.grpc.Server;
    private HealthStatusManager health;
            ((NettyServerBuilder) serverBuilder).addListenAddress(v4Address);
      System.exit(1);
                Status.INVALID_ARGUMENT.withDescription(
      this.serverId = serverId;
      health.setStatus("", ServingStatus.NOT_SERVING);

            .build())
        usage = true;
 * You may obtain a copy of the License at
                try {
    }
    private final String host;
  private static final Splitter HEADER_HOSTNAME_SPLITTER = Splitter.on(' ');
    @Override
              .addService(health.getHealthService())
import io.grpc.protobuf.services.ProtoReflectionServiceV1;
  public static void main(String[] args) throws Exception {

          .build());
    }
              continue;

        case IPV6:
  private static class TestServiceImpl extends TestServiceGrpc.TestServiceImplBase {
          .build();
                new Metadata()
        @Override
          }
                  "otel.metrics.exporter", "prometheus",
import io.grpc.BindableService;
          if (v4Address != null && !v4Address.equals(localV4Address) ) {
          Grpc.newServerBuilderForPort(maintenancePort, InsecureServerCredentials.create())
  }
              + s.secureMode
import io.grpc.ServerCallHandler;
      responseObserver.onCompleted();

          }
              + maintenancePort);
      maintenanceServer.shutdownNow();
              .addService(new XdsUpdateHealthServiceImpl(health))
            return noopListener;
          List<SocketAddress> v6Addresses = Util.getV6Addresses(port);
    } else {

    return callBehaviors;
            int timeout = Integer.parseInt(
        } catch (NumberFormatException e) {
    health = new HealthStatusManager();
        if (callBehavior.startsWith(CALL_BEHAVIOR_SLEEP_VALUE)) {
              .build();
              + "\n                      Default: "
      maintenanceServer.start();
    }
      server.start();
import io.grpc.testing.integration.Messages.SimpleRequest;
                  localV4Address, insecureServerCreds);
    }
 * Unless required by applicable law or agreed to in writing, software
      ServerCall<ReqT, RespT> newCall = new SimpleForwardingServerCall<ReqT, RespT>(call) {
        usage = true;

        }
 *
        default:
              + "\n                      Default: "
    if (secureMode) {
        System.err.println("All arguments must start with '--': " + arg);
          newCall.close(
      System.err.println(
          }
    @Override
              }
    health.setStatus("", ServingStatus.SERVING);

  }
      this.health = health;
            return noopListener;
            newCall.close(
    private TestServiceImpl(String serverId, String host) {
        // hang if instructed by rpc-behavior

        System.err.println("All arguments must be of the form --arg=value");
  private String serverId = "java_server";
          try {
 *     http://www.apache.org/licenses/LICENSE-2.0

  private static final Splitter HEADER_VALUE_SPLITTER = Splitter.on(',')
    server.start();
                }
      server =
                new Metadata());
      } else if ("maintenance_port".equals(key)) {
                  port, XdsServerCredentials.create(InsecureServerCredentials.create()))
          } catch (NumberFormatException e) {
import com.google.common.collect.Iterables;
            return noopListener;
            int codeValue = Integer.valueOf(
      maintenanceServer =
  void start() throws Exception {
              + s.port
      String attemptNumHeader = requestHeaders.get(ATTEMPT_NUM);
                callBehavior.substring(CALL_BEHAVIOR_SUCCEED_ON_RETRY_ATTEMPT_VALUE.length()));
      Metadata.Key.of("rpc-behavior", Metadata.ASCII_STRING_MARSHALLER);
  private static final String CALL_BEHAVIOR_ERROR_CODE =
import java.util.logging.Logger;
    public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
              + "\n                      Default: "
        if (callBehavior.startsWith(CALL_BEHAVIOR_HOSTNAME)) {
      responseObserver.onNext(EmptyProtos.Empty.getDefaultInstance());
              + "\n  --secure_mode=BOOLEAN Use true to enable XdsCredentials."
            if (!splitHeader.get(0).substring(CALL_BEHAVIOR_HOSTNAME.length()).equals(host)) {
        .addShutdownHook(
      if (!arg.startsWith("--")) {
      }
          } catch (NumberFormatException e) {
    }
    }
          serverBuilder = NettyServerBuilder.forAddress(localV6Address, insecureServerCreds);
        ServerCallHandler<ReqT, RespT> next) {
          InetSocketAddress localV6Address = new InetSocketAddress("::1", port);
import java.util.logging.Level;
              .addService(oldReflectionService)
import io.grpc.Metadata;
              + ", maintenance_port="

              + "\n  --enable_csm_observability=BOOL  Enable CSM observability reporting. Default: "
        ServerCall<ReqT, RespT> call,
          "Usage: [ARGS...]"
          break;
          .setServerId(serverId)
    for (String arg : args) {
    } catch (UnknownHostException e) {
          int succeedOnAttemptNum = Integer.MAX_VALUE;
      }
      usage = true;
        throw new IllegalArgumentException("Secure mode only supports IPV4_IPV6 address type");
            callBehavior = splitHeader.get(1);
import java.net.UnknownHostException;
    boolean usage = false;
                  ServerInterceptors.intercept(
            });
              .addService(oldReflectionService)
import io.grpc.ServerInterceptor;
              + "\n  --port=INT          listening port for test server."

    if (usage) {
      maintenanceServer = null;
    List<String> callBehaviors = new ArrayList<>();
    }
 *
  @IgnoreJRERequirement // OpenTelemetry uses Java 8+ APIs
      if ("port".equals(key)) {
                    "Rpc failed as per the rpc-behavior header value:" + callBehaviors),
    Iterable<String> values = requestHeaders.getAll(CALL_BEHAVIOR_MD_KEY);
  private static class XdsUpdateHealthServiceImpl
                  server.stop();
    public void setServing(
  private static final String CALL_BEHAVIOR_KEEP_OPEN_VALUE = "keep-open";
      System.err.println("Timed out waiting for server shutdown");
        }
              + s.serverId
                    "Invalid format for rpc-behavior header: " + callBehavior),
      String[] parts = arg.substring(2).split("=", 2);
import java.util.List;
            succeedOnAttemptNum = Integer.parseInt(
import io.grpc.Grpc;
          try {
      responseObserver.onNext(EmptyProtos.Empty.getDefaultInstance());
              new Metadata());
        EmptyProtos.Empty req, StreamObserver<EmptyProtos.Empty> responseObserver) {
    }

        break;
      csmObservability.registerGlobal();
      } else if ("enable_csm_observability".equals(key)) {
      responseObserver.onCompleted();
  }

  private CsmObservability csmObservability;
  private Server maintenanceServer;
            return noopListener;
      this.host = host;
    public void emptyCall(
        System.err.println("Unknown argument: " + key);
    System.out.println("Server started on port " + server.port);

      ServerCredentials insecureServerCreds = InsecureServerCredentials.create();
          List<String> splitHeader = HEADER_HOSTNAME_SPLITTER.splitToList(callBehavior);
    }
              + "\n  --address_type=STRING  type of IP address to bind to (IPV4|IPV6|IPV4_IPV6)."
                    "Invalid format for rpc-behavior header: " + callBehavior),
                  e.printStackTrace();
          InetSocketAddress localV4Address = new InetSocketAddress("127.0.0.1", port);
      }
              public void run() {
              .addService(new XdsUpdateHealthServiceImpl(health))
      logger.log(Level.SEVERE, "Failed to get host", e);
      "succeed-on-retry-attempt-";
        }
                Status.INVALID_ARGUMENT.withDescription(
import java.net.SocketAddress;
  void parseArgs(String[] args) {
  private static final String CALL_BEHAVIOR_HOSTNAME = "hostname=";
                callBehavior.substring(CALL_BEHAVIOR_ERROR_CODE.length()));

        serverId = value;

 * See the License for the specific language governing permissions and
import java.util.ArrayList;
                callBehavior.substring(CALL_BEHAVIOR_SLEEP_VALUE.length()));
          attemptNum = Integer.valueOf(attemptNumHeader);
              + "\n                      Default: "
      Iterables.addAll(callBehaviors, HEADER_VALUE_SPLITTER.split(value));
      String key = parts[0];
              + s.addressType);
    if (maintenanceServer != null) {
          break;
import io.grpc.xds.XdsServerCredentials;
          try {
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
              @SuppressWarnings("CatchAndPrintStackTrace")
                Status.fromCodeValue(codeValue).withDescription(
        usage = true;
      throw new RuntimeException(e);
  static final Metadata.Key<String> HOSTNAME_KEY =

  @SuppressWarnings("AddressSelection")
        if (callBehavior.startsWith(CALL_BEHAVIOR_SUCCEED_ON_RETRY_ATTEMPT_VALUE)) {
  private static final Metadata.Key<String> ATTEMPT_NUM =
          }
      return next.startCall(newCall, requestHeaders);
        }
                new Metadata());
 * distributed under the License is distributed on an "AS IS" BASIS,
            newCall.close(
      maintenanceServer.awaitTermination();
 * Copyright 2020 The gRPC Authors
    }
    if (maintenanceServer != null) {
      csmObservability.close();
              + port
      } else if ("server_id".equals(key)) {
            new Thread() {
            newCall.close(
      Metadata.Key.of("hostname", Metadata.ASCII_STRING_MARSHALLER);
          responseHeaders.put(HOSTNAME_KEY, host);
          }
import io.grpc.gcp.csm.observability.CsmObservability;

  }
      host = InetAddress.getLocalHost().getHostName();
              .addService(
              + " port and maintenance_port should be different for secure mode."
  private HealthStatusManager health;
          serverBuilder = NettyServerBuilder.forAddress(
    public void unaryCall(SimpleRequest req, StreamObserver<SimpleResponse> responseObserver) {
                    "Invalid format for rpc-behavior header: " + callBehavior),
              + "\n                      Default: "
      ServerCall.Listener<ReqT> noopListener = new ServerCall.Listener<ReqT>() {};
      this.host = host;
    }
/** Interop test server that implements the xDS testing service. */
      }
  }
 * Licensed under the Apache License, Version 2.0 (the "License");
            return noopListener;
      XdsTestServer s = new XdsTestServer();
package io.grpc.testing.integration;
            Thread.currentThread().interrupt();
import io.grpc.ServerBuilder;
    if (maintenanceServer != null && !maintenanceServer.awaitTermination(5, TimeUnit.SECONDS)) {
      responseObserver.onCompleted();
import java.util.Locale;
  private boolean enableCsmObservability;
        case IPV4_IPV6:
/*
              .build();
import com.google.common.base.Splitter;
import com.google.protobuf.ByteString;
            if (!address.equals(localV6Address)) {
      } else if ("secure_mode".equals(key)) {
    if (enableCsmObservability) {
          super.sendHeaders(responseHeaders);
              + "\n"
                  "otel.traces.exporter", "none"))
   */
  }
              + "\n  --server_id=STRING  server ID for response."
                Status.INVALID_ARGUMENT.withDescription(
      server.start();
import io.grpc.protobuf.services.ProtoReflectionService;
public final class XdsTestServer {
import io.grpc.protobuf.services.HealthStatusManager;
      int attemptNum = 0;
import io.grpc.xds.XdsServerBuilder;
            Thread.sleep(timeout * 1000L);
        maintenancePort = Integer.valueOf(value);
      responseObserver.onNext(SimpleResponse.newBuilder()
          .sdk(AutoConfiguredOpenTelemetrySdk.builder()
  private static final String CALL_BEHAVIOR_SUCCEED_ON_RETRY_ATTEMPT_VALUE =

          if (splitHeader.size() > 1) {
import io.grpc.netty.NettyServerBuilder;
    }
    }
    server.parseArgs(args);
        case IPV4:
        break;
    private final String serverId;
    Runtime.getRuntime()
      } else if ("address_type".equals(key)) {
  private Server server;
              Status.INVALID_ARGUMENT.withDescription(
    }
    for (String value : values) {
      };
      String value = parts[1];
      responseObserver.onCompleted();
import io.grpc.Status;
                Status.ABORTED.withDescription("execution of server interrupted"),
      "error-code-";



      ServerBuilder<?> serverBuilder;
        final Metadata requestHeaders,
      .omitEmptyStrings();
                      new TestServiceImpl(serverId, host), new TestInfoInterceptor(host)))
    BindableService oldReflectionService = ProtoReflectionService.newInstance();
    if (values == null) {
  private int port = 8080;
 *

import io.grpc.stub.StreamObserver;
            newCall.close(
  /**
        enableCsmObservability = Boolean.valueOf(value);
              .addServices(AdminInterface.getStandardServices())
import io.grpc.ServerInterceptors;
    }
    }
              .addService(
      if ("help".equals(key)) {
                  ServerInterceptors.intercept(
                new Metadata());
import io.grpc.testing.integration.Messages.Payload;
      switch (addressType) {
                Status.INVALID_ARGUMENT.withDescription(
          for (SocketAddress address : v6Addresses) {

    }

            return noopListener;
      csmObservability = CsmObservability.newBuilder()
          "port and maintenance_port should be different for secure mode: port="
            newCall.close(
        try {
              @Override
  private void blockUntilShutdown() throws InterruptedException {
          return noopListener;
      }
          } catch (InterruptedException e) {
      } else {

        break;
  private static class TestInfoInterceptor implements ServerInterceptor {
              + s.maintenancePort
        }
          .setPayload(Payload.newBuilder()
    }

    if (secureMode && (port == maintenancePort)) {
      logger.info("Starting server on port " + port + " with address type " + addressType);
    @SuppressWarnings("deprecation")
              ((NettyServerBuilder) serverBuilder).addListenAddress(address);
      System.err.println("Timed out waiting for maintenanceServer shutdown");
        break;
            return next.startCall(newCall, requestHeaders);
import java.net.InetAddress;
  private static List<String> getCallBehaviors(Metadata requestHeaders) {
          SocketAddress v4Address = Util.getV4Address(port);
      if (addressType != Util.AddressType.IPV4_IPV6) {
    try {
      extends XdsUpdateHealthServiceGrpc.XdsUpdateHealthServiceImplBase {
              .addServices(AdminInterface.getStandardServices())
  private static final Metadata.Key<String> CALL_BEHAVIOR_MD_KEY =
      .trimResults()
      return callBehaviors;

      if (attemptNumHeader != null) {
    @Override
      server.awaitTermination();
            }
                    "Invalid format for rpc-behavior header: " + callBehavior),
import io.grpc.testing.integration.Messages.SimpleResponse;

 */
import io.grpc.InsecureServerCredentials;
            }
  }
import java.util.concurrent.TimeUnit;
              .build()
    if (csmObservability != null) {
        public void sendHeaders(Metadata responseHeaders) {
                  "Invalid format for grpc-previous-rpc-attempts header: " + attemptNumHeader),
 * limitations under the License.
        addressType = Util.AddressType.valueOf(value.toUpperCase(Locale.ROOT));
  private boolean secureMode = false;
    server.shutdownNow();
                new Metadata());
  private String host;
    private TestInfoInterceptor(String host) {
          }
      }

  }
              + s.enableCsmObservability
          .setHostname(host)
  private Util.AddressType addressType = Util.AddressType.IPV4_IPV6;
  private static Logger logger = Logger.getLogger(XdsTestServer.class.getName());
          } else {
              .addService(health.getHealthService())
   * The main application allowing this client to be launched from the command line.
                  "otel.logs.exporter", "none",

  private int maintenancePort = 8080;
        EmptyProtos.Empty req, StreamObserver<EmptyProtos.Empty> responseObserver) {
                      new TestServiceImpl(serverId, host), new TestInfoInterceptor(host)))
    public void setNotServing(
import io.opentelemetry.sdk.autoconfigure.AutoConfiguredOpenTelemetrySdk;
 * you may not use this file except in compliance with the License.
    }
          serverBuilder = Grpc.newServerBuilderForPort(port, insecureServerCreds);
  }
        }

      responseObserver.onNext(EmptyProtos.Empty.getDefaultInstance());
              + "\n  --maintenance_port=INT      listening port for other servers."
    }
import io.grpc.ServerCredentials;
      System.err.println(
    @Override
    private final String host;
      Metadata.Key.of("grpc-previous-rpc-attempts", Metadata.ASCII_STRING_MARSHALLER);
    server.blockUntilShutdown();
          serverBuilder
    if (server != null) {
  void stop() throws Exception {
            newCall.close(
              .addService(ProtoReflectionServiceV1.newInstance())
          throw new AssertionError("Unknown address type: " + addressType);
          return noopListener;
                } catch (Exception e) {
      for (String callBehavior : callBehaviors) {
        secureMode = Boolean.parseBoolean(value);
    @Override
        usage = true;
import io.grpc.services.AdminInterface;

        EmptyProtos.Empty req, StreamObserver<EmptyProtos.Empty> responseObserver) {
            .setBody(ByteString.copyFrom(new byte[req.getResponseSize()]))
          XdsServerBuilder.forPort(
