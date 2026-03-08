  /** Configuration applies to the specific type of RPCs. */
              + c.numChannels

import io.grpc.testing.integration.Messages.LoadBalancerStatsRequest;
                public void onCompleted() {
public final class XdsTestClient {
    public void getClientAccumulatedStats(LoadBalancerAccumulatedStatsRequest request,
                    server,
      synchronized (lock) {
import java.util.logging.Level;
    if (enableCsmObservability) {
                public void onNext(EmptyProtos.Empty response) {}
            new Thread() {
              + c.rpcTimeoutSec
      }
    Futures.addCallback(
        new FutureCallback<Object>() {
    private final Map<String, Integer> rpcsFailedByMethod = new HashMap<>();
                  // Use the hostname from the response if not present in the metadata.
    private RpcConfig(RpcType rpcType, Metadata metadata, int timeoutSec) {
          stub.unaryCall(
      @Override
import io.grpc.testing.integration.Messages.LoadBalancerStatsResponse;
  private int rpcTimeoutSec = 20;
      if ("help".equals(key)) {
    }
        logger.log(Level.INFO, "Await interrupted, returning partial stats", e);
      try {
      watcher.rpcCompleted(rpcType, requestId, hostname);
      }
          SimpleRequest request = SimpleRequest.newBuilder()
    } catch (Throwable t) {
    private synchronized LoadBalancerAccumulatedStatsResponse getRpcStats() {
  }
    }
    }
    } else {
  private final List<ManagedChannel> channels = new ArrayList<>();
        } else if (config.rpcType == RpcType.UNARY_CALL) {
    }
        future,
    private final long endId;
    private int rpcsFailed;
      }
          logger.log(Level.INFO, "Await timed out, returning partial stats");
  private ListeningScheduledExecutorService exec;
              + "\n[deprecated] Use XdsUpdateClientConfigureService"
      if ("metadata".equals(key)) {
      } else if ("stats_port".equals(key)) {
      Map<Integer, Integer> statusCounts = rpcStatusByMethod.get(method);
import io.grpc.CallOptions;
      LoadBalancerStatsResponse response = watcher.waitForRpcStats(req.getTimeoutSec());
      String key = parts.get(1);
                public void onNext(SimpleResponse response) {
      this.rpcType = rpcType;
                    secureMode
                @Override
        for (RpcConfig cfg : configs) {

        List<RpcConfig> configs = rpcConfigs;
    private final long startId;
              + c.printResponse
        usage = true;
    } else if ("UnaryCall".equals(rpc)) {
          methodStatsBuilder.putAllResult(rpcStatusByMethod.get(method));
    rpcConfigs = Collections.unmodifiableList(configs);
      Metadata md = new Metadata();
                          }
  }
      synchronized (lock) {
  }
        LoadBalancerStatsRequest req, StreamObserver<LoadBalancerStatsResponse> responseObserver) {
    private final Map<String, Integer> rpcsSucceededByMethod = new HashMap<>();
  }
              + c.enableCsmObservability
  private boolean enableCsmObservability;
                public void onCompleted() {
  }
          }
      if (!arg.startsWith("--")) {
                }
          @Override
import io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest;
import io.grpc.Grpc;
        boolean success = latch.await(timeoutSeconds, TimeUnit.SECONDS);
        final AtomicReference<String> hostnameRef = new AtomicReference<>();
        TestServiceGrpc.TestServiceStub stub = TestServiceGrpc.newStub(channel);
import io.grpc.InsecureServerCredentials;
                  if (printResponse) {
 * distributed under the License is distributed on an "AS IS" BASIS,
      }
      if (parts.size() != 3) {
  private final Set<XdsStatsWatcher> watchers = new HashSet<>();
      String key = parts[0];
import io.grpc.protobuf.services.ProtoReflectionServiceV1;
      }
      EnumMap<RpcType, Metadata> newMetadata = new EnumMap<>(RpcType.class);
  }
        break;
              rpcsByTypeAndPeer.put(rpcType, rpcMap);
              + c.server
    @Override
              + "\n"
          savedWatchers.addAll(watchers);
import java.util.EnumMap;
        Metadata md = newMetadata.get(metadata.getType());
  private long currentRequestId;
    private final EnumMap<RpcType, Map<String, Integer>> rpcsByTypeAndPeer =
      }
        statsAccumulator.recordRpcFinished(rpcType, Status.OK);
                    .put(hostname, rpcsByTypeAndPeer.get(rpcType).get(hostname) + 1);

import io.grpc.Server;
    }
  @IgnoreJRERequirement // OpenTelemetry uses Java 8+ APIs
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        methodStatsBuilder.setRpcsStarted(rpcsStartedByMethod.get(method));
    void rpcCompleted(RpcType rpcType, long requestId, @Nullable String hostname) {
          requestId = currentRequestId;
      }
              .setFillServerId(true)
              + "Default: "
              + "\n  --qps=INT              Qps per channel, for each type of RPC. Default: "
            } else {
      } catch (InterruptedException e) {
      } else {
          public void onSuccess(Object o) {}
        }
      }

              + "\n  --stats_port=INT       Port to expose peer distribution stats service. "
      throw new IllegalArgumentException("Unknown RPC: '" + rpc + "'");
              Map<String, Integer> rpcMap = new HashMap<>();
        builder.putAllRpcsByPeer(rpcsByPeer);
                                new SimpleForwardingClientCallListener<RespT>(responseListener) {
      exec = MoreExecutors.listeningDecorator(Executors.newSingleThreadScheduledExecutor());
        long startId = currentRequestId + 1;
      return builder.build();
    statsServer =
        usage = true;
      this.metadata = metadata;
      return builder.build();
      this.endId = endId;
                        ? XdsChannelCredentials.create(InsecureChannelCredentials.create())
      int count = statusCounts.containsKey(statusCode) ? statusCounts.get(statusCode) : 0;
      } else if ("server".equals(key)) {
/** Client for xDS interop tests. */
              });
    }
import com.google.common.collect.ImmutableList;
    if ("EmptyCall".equals(rpc)) {
        Metadata md = newMetadata.containsKey(type) ? newMetadata.get(type) : new Metadata();
      if (statusCounts == null) {
  }
    }
                        ClientCall<ReqT, RespT> call = next.newCall(method, callOptions);
        md.put(Metadata.Key.of(metadata.getKey(), Metadata.ASCII_STRING_MARSHALLER),
    // e.g., RpcType.UNARY_CALL -> "UnaryCall"
                }
      } else if ("qps".equals(key)) {
      } else if ("request_payload_size".equals(key)) {
          stub.emptyCall(

  }
  }
    }
              + "EmptyCall:key1:value1,UnaryCall:key2:value2."
  }
import java.util.List;
              rpcsByPeer.put(hostname, rpcsByPeer.get(hostname) + 1);


  /** Stats recorder for test RPCs. */
      } else if ("num_channels".equals(key)) {
  }
              @Override
    for (XdsStatsWatcher watcher : watchers) {
        }
    }
    public void configure(ClientConfigureRequest request,
    final SettableFuture<Void> failure = SettableFuture.create();
              .build()
          throw new AssertionError("Unknown RPC type: " + config.rpcType);

              + c.qps
        md = metadata.get(type);
              + "\n  --num_channels=INT     Default: "
import javax.annotation.Nullable;
  private void run() {
        rpcTypes = parseRpcs(value);
    }
      LoadBalancerAccumulatedStatsResponse.Builder builder =
              }

        break;
              request,

      }
                                .get()
      return CaseFormat.UPPER_UNDERSCORE.to(CaseFormat.UPPER_CAMEL, rpcType.name());
      String[] parts = arg.substring(2).split("=", 2);
    }
    LoadBalancerStatsResponse waitForRpcStats(long timeoutSeconds) {
                  "otel.metrics.exporter", "prometheus",
                  if (hostnameRef.get() == null) {
                                .get(Grpc.TRANSPORT_ATTR_REMOTE_ADDR));
          public void onFailure(Throwable t) {
    private final Object lock = new Object();
          md = new Metadata();
                        "Greeting: Hello world, this is "
      statsServer.start();
              });
                                  @Override
import com.google.common.collect.ImmutableMap;
      synchronized (lock) {
      if (status.isOk()) {
 * Unless required by applicable law or agreed to in writing, software
                    .get(rpcType)
      configs.add(new RpcConfig(type, md, rpcTimeoutSec));
  @ThreadSafe
              + "\n  --rpc_timeout_sec=INT  Per RPC timeout seconds. Default: "
              + c.secureMode
 * Licensed under the Apache License, Version 2.0 (the "License");
      LoadBalancerStatsResponse.Builder builder = LoadBalancerStatsResponse.newBuilder();
        System.err.println("All arguments must start with '--': " + arg);
  private int numChannels = 1;
            rpcsSucceededByMethod.containsKey(method) ? rpcsSucceededByMethod.get(method) : 0;
    client.run();
  private class XdsStatsImpl extends LoadBalancerStatsServiceGrpc.LoadBalancerStatsServiceImplBase {
import java.util.concurrent.TimeUnit;
import java.util.Set;
        rpcMetadata.put(rpc, md);
import io.grpc.testing.integration.Messages.ClientConfigureRequest;
      }

      }
      List<RpcConfig> configs = new ArrayList<>();
      } else if ("enable_csm_observability".equals(key)) {
 */
    final XdsTestClient client = new XdsTestClient();
    }
        notifyWatchers(watchers, rpcType, requestId, null);
    Runtime.getRuntime()
    private synchronized void recordRpcFinished(RpcType rpcType, Status status) {
              + "\n  --metadata=STR         The metadata to send with each RPC, in the format "
        final long requestId;
 *     http://www.apache.org/licenses/LICENSE-2.0
    if (exec != null) {
                }
        rpcTimeoutSec = Integer.valueOf(value);
        long endId = startId + req.getNumRpcs();
    }
          .build();
      rpcs.add(parseRpc(rpc));
        ManagedChannel channel = channels.get((int) (requestId % channels.size()));
    private final int timeoutSec;

                  handleRpcCompleted(requestId, config.rpcType, hostnameRef.get(), savedWatchers);
        } else {
      }
            stub.withDeadlineAfter(config.timeoutSec, TimeUnit.SECONDS)
        }
        metadata = parseMetadata(value);
                    });
import com.google.common.util.concurrent.ListenableScheduledFuture;
    }
      if (parts.length != 2) {
    }
      return RpcType.EMPTY_CALL;
          Set<XdsStatsWatcher> watchers) {
              + "be EmptyCall or UnaryCall. Default: UnaryCall"

import io.grpc.testing.integration.Messages.ClientConfigureRequest.RpcType;
    List<RpcType> rpcs = new ArrayList<>();
  private Server statsServer;
              .setPayload(requestPayload)
      responseObserver.onNext(statsAccumulator.getRpcStats());
                            + clientCallRef
  private static RpcType parseRpc(String rpc) {
          @Override
              new StreamObserver<EmptyProtos.Empty>() {
                }
              } else {
    if (usage) {
  private int statsPort = 8081;
                .enableRetry()
/*
        break;
      statsServer.shutdownNow();
      } else {
import java.util.logging.Logger;
            .addService(new ConfigureUpdateServiceImpl())

    }
            if (rpcsByPeer.containsKey(hostname)) {
 * You may obtain a copy of the License at
      responseObserver.onCompleted();
      responseObserver.onNext(ClientConfigureResponse.getDefaultInstance());
import com.google.common.primitives.Ints;
    }

        rpcsFailedByMethod.put(method, count + 1);
  private static List<RpcType> parseRpcs(String rpcArg) {
import io.grpc.Channel;
      if (metadata.containsKey(type)) {
    EnumMap<RpcType, Metadata> rpcMetadata = new EnumMap<>(RpcType.class);
      }
          LoadBalancerStatsResponse.RpcsByPeer.Builder rpcs =
import java.util.concurrent.atomic.AtomicReference;
  private volatile List<RpcConfig> rpcConfigs;
                .build());
      channel.shutdownNow();
    public void getClientStats(
import io.grpc.MethodDescriptor;
          latch.countDown();
                  // TODO(ericgribkoff) Delete when server is deployed that sets metadata value.
      String value = parts.get(2);

            .addService(oldReflectionService)
        Thread.currentThread().interrupt();
import io.grpc.xds.XdsChannelCredentials;
      String method = getRpcTypeString(rpcType);
                                    hostnameRef.set(headers.get(XdsTestServer.HOSTNAME_KEY));
        statsPort = Integer.valueOf(value);

        enableCsmObservability = Boolean.valueOf(value);
    for (String rpc : Splitter.on(',').split(rpcArg)) {
        throw new IllegalArgumentException("Invalid metadata: '" + metadata + "'");
                                  }
              + "\n[deprecated] Use XdsUpdateClientConfigureService"
                    new ClientInterceptor() {
        break;
              + "\n  --print_response=BOOL  Write RPC response to stdout. Default: "
                @Override
        numChannels = Integer.valueOf(value);

          rpcs.putAllRpcsByPeer(entry.getValue());
      }
    try {
                          @Override
 * Copyright 2020 The gRPC Authors
    // e.g., RpcType.UNARY_CALL -> "UNARY_CALL"
        if (!success) {
                  handleRpcError(requestId, config.rpcType, Status.fromThrowable(t),
  private final Object lock = new Object();
          makeRpc(cfg);
      XdsUpdateClientConfigureServiceGrpc.XdsUpdateClientConfigureServiceImplBase {
          Set<XdsStatsWatcher> watchers) {
import com.google.common.util.concurrent.Futures;
    if (statsServer != null) {
              + "\n  --secure_mode=BOOLEAN  Use true to enable XdsCredentials. Default: "
      Set<XdsStatsWatcher> watchers, RpcType rpcType, long requestId, String hostname) {
        secureMode = Boolean.valueOf(value);
    private static String getRpcTypeString(RpcType rpcType) {
import io.grpc.testing.integration.Messages.SimpleResponse;
            .addService(ProtoReflectionServiceV1.newInstance())
import java.util.concurrent.CountDownLatch;
import io.grpc.testing.integration.Messages.Payload;
        System.err.println("Unknown argument: " + key);
        server = value;
      } else {
                  // TODO(ericgribkoff) Currently some test environments cannot access the stats RPC
    for (String metadata : Splitter.on(',').omitEmptyStrings().split(metadataArg)) {

                  if (printResponse) {
      md.put(Metadata.Key.of(key, Metadata.ASCII_STRING_MARSHALLER), value);
                @Override
        requestSize = Integer.valueOf(value);

import io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse.MethodStats;
        synchronized (lock) {
  private static final class RpcConfig {
        stub =
import com.google.common.util.concurrent.FutureCallback;
              rpcMap.put(hostname, 1);

        Grpc.newServerBuilderForPort(statsPort, InsecureServerCredentials.create())
        int count =
        }
      } else if ("secure_mode".equals(key)) {
  private void stop() throws InterruptedException {
      Payload requestPayload = Payload.newBuilder()
      synchronized (lock) {
        statsAccumulator.recordRpcFinished(rpcType, status);
        notifyWatchers(watchers, rpcType, requestId, hostname);
   */
   * The main application allowing this client to be launched from the command line.
    BindableService oldReflectionService = ProtoReflectionService.newInstance();
              .getOpenTelemetrySdk())
import io.grpc.ClientInterceptor;
          "Usage: [ARGS...]"
                @Override
 * limitations under the License.
      csmObservability.registerGlobal();
      int statusCode = status.getCode().value();
      }
  private void notifyWatchers(


              + "\n  --rpc=STR              Types of RPCs to make, ',' separated string. RPCs can "
    private final Metadata metadata;
                            + ", from "
        responseSize = Integer.valueOf(value);
    ListenableScheduledFuture<?> future =
  }
 *
                        : InsecureChannelCredentials.create())
          } else {
    }
        if (md == null) {
        builder.putStatsPerMethod(method, methodStatsBuilder.build());
                rpcsByTypeAndPeer.get(rpcType).put(hostname, 1);
        rpcsSucceededByMethod.put(method, count + 1);
import io.grpc.testing.integration.Messages.SimpleRequest;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import io.grpc.protobuf.services.ProtoReflectionService;
            rpcsFailed += 1;
      System.exit(1);
              }
    private final RpcType rpcType;
                                .getAttributes()
        }
import io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse;
                  "otel.logs.exporter", "none",
      exec.shutdownNow();
          builder.putRpcsByMethod(getRpcTypeString(entry.getKey()), rpcs.build());
        watchers.add(watcher);
      }
                public void onError(Throwable t) {
      String method = getRpcTypeString(rpcType);
        .addShutdownHook(
  private CsmObservability csmObservability;
      private void makeRpc(final RpcConfig config) {
                            super.start(

    @SuppressWarnings("deprecation")
                @Override
        newMetadata.put(metadata.getType(), md);
                .withInterceptors(
        exec.scheduleAtFixedRate(new PeriodicRpc(), 0, nanosPerQuery, TimeUnit.NANOSECONDS);
    private final Map<String, Map<Integer, Integer>> rpcStatusByMethod = new HashMap<>();
 *
      String value = parts[1];
    List<RpcConfig> configs = new ArrayList<>();
      }
      statusCounts.put(statusCode, count + 1);

      XdsTestClient c = new XdsTestClient();
    @Override
    return rpcs;

                      savedWatchers);
      }

import java.util.concurrent.Executors;
      csmObservability = CsmObservability.newBuilder()
import io.grpc.ManagedChannel;
  private void parseArgs(String[] args) {
        }
    private static String getRpcTypeString(RpcType rpcType) {
      } else if ("rpc_timeout_sec".equals(key)) {
      int count = rpcsStartedByMethod.containsKey(method) ? rpcsStartedByMethod.get(method) : 0;
                try {
      private void handleRpcCompleted(long requestId, RpcType rpcType, String hostname,
  private void runQps(Payload requestPayload) throws InterruptedException, ExecutionException {
                          public void start(Listener<RespT> responseListener, Metadata headers) {
import com.google.common.util.concurrent.ListeningScheduledExecutorService;
                  e.printStackTrace();
  }
      csmObservability.close();
                  // service and rely on parsing stdout.
      builder.putAllNumRpcsFailedByMethod(rpcsFailedByMethod);
                            + response.getHostname()

    for (String arg : args) {
  /** Records the remote peer distribution for a given range of RPCs. */
      private void handleRpcError(long requestId, RpcType rpcType, Status status,
package io.grpc.testing.integration;

    List<RpcType> rpcTypes = ImmutableList.of(RpcType.UNARY_CALL);
      return RpcType.UNARY_CALL;
                            headers.merge(config.metadata);
      List<String> parts = Splitter.on(':').splitToList(metadata);
      responseObserver.onNext(response);
                    System.out.println(
import io.grpc.testing.integration.Messages.ClientConfigureResponse;
import io.grpc.ClientCall;
    for (ManagedChannel channel : channels) {
  private String server = "localhost:8080";

}
        channels.add(
                          CallOptions callOptions,
      } else if ("rpc".equals(key)) {
    EnumMap<RpcType, Metadata> metadata = new EnumMap<>(RpcType.class);
  private boolean printResponse = false;
            Grpc.newChannelBuilder(

      XdsStatsWatcher watcher;
        for (Map.Entry<RpcType, Map<String, Integer>> entry : rpcsByTypeAndPeer.entrySet()) {
      for (RpcType type : request.getTypesList()) {
      rpcConfigs = Collections.unmodifiableList(configs);
    }
      System.err.println(
import java.util.Collections;

      if (rpcMetadata.containsKey(rpc)) {
              + "\n  --request_payload_size=INT   Per-request size. Default: " + c.requestSize
              + c.statsPort);
    boolean usage = false;
        watcher = new XdsStatsWatcher(startId, endId);
import java.util.concurrent.ExecutionException;
      this.startId = startId;
                    hostnameRef.set(response.getHostname());
      responseObserver.onCompleted();
import com.google.protobuf.ByteString;
        if (config.rpcType == RpcType.EMPTY_CALL) {
  private final class ConfigureUpdateServiceImpl extends
 * See the License for the specific language governing permissions and
    }
    }
 *
      logger.log(Level.SEVERE, "Error running client", t);
                          MethodDescriptor<ReqT, RespT> method,
import javax.annotation.concurrent.ThreadSafe;
        int timeout = request.getTimeoutSec() != 0 ? request.getTimeoutSec() : rpcTimeoutSec;
                      @Override
    @SuppressWarnings("deprecation")
        StreamObserver<LoadBalancerAccumulatedStatsResponse> responseObserver) {

                  client.stop();
              public void run() {
            .addService(new XdsStatsImpl())
      } else if ("print_response".equals(key)) {
      builder.putAllNumRpcsSucceededByMethod(rpcsSucceededByMethod);
                        };
        },
                      }
    if (csmObservability != null) {
              + "\n  --response_payload_size=INT  Per-response size. Default: " + c.responseSize
      runQps(requestPayload);
        rpcStatusByMethod.put(method, statusCounts);
    }
              .build();
                                    super.onHeaders(headers);
                public void onError(Throwable t) {
import java.util.HashSet;
import java.util.HashMap;
        qps = Integer.valueOf(value);
  private static class XdsStatsWatcher {
        }
      }
                        clientCallRef.set(call);
  private static EnumMap<RpcType, Metadata> parseMetadata(String metadataArg) {

        StreamObserver<ClientConfigureResponse> responseObserver) {
      builder.putAllNumRpcsStartedByMethod(rpcsStartedByMethod);
  private int responseSize;
        MethodStats.Builder methodStatsBuilder = MethodStats.newBuilder();
            }
              + "\n  --server=host:port     Address of server. Default: "
import io.grpc.ForwardingClientCallListener.SimpleForwardingClientCallListener;
          .sdk(AutoConfiguredOpenTelemetrySdk.builder()
import com.google.common.util.concurrent.SettableFuture;
        final AtomicReference<ClientCall<?, ?>> clientCallRef = new AtomicReference<>();
        usage = true;
    final class PeriodicRpc implements Runnable {
import io.grpc.ForwardingClientCall.SimpleForwardingClientCall;
                }
    return rpcMetadata;
    @Override
      Metadata md = new Metadata();
                } catch (Exception e) {
      rpcsStartedByMethod.put(method, count + 1);
            if (rpcsByTypeAndPeer.containsKey(rpcType)) {
        System.err.println("Timed out waiting for server shutdown");
                    logger.log(Level.WARNING, "Rpc failed", t);
import com.google.common.base.Splitter;
                      savedWatchers);
              new StreamObserver<SimpleResponse>() {
          .build();
  private int qps = 1;
                  handleRpcCompleted(requestId, config.rpcType, hostnameRef.get(), savedWatchers);
        rpcMetadata.get(rpc).merge(md);
          if (hostname != null) {
      if (!statsServer.awaitTermination(5, TimeUnit.SECONDS)) {
              + "\n  --enable_csm_observability=BOOL  Enable CSM observability reporting. Default: "
            .addServices(AdminInterface.getStandardServices())
                }

            metadata.getValue());
        if (rpcStatusByMethod.containsKey(method)) {
                        return new SimpleForwardingClientCall<ReqT, RespT>(call) {
      }
    for (RpcType type : rpcTypes) {
    private XdsStatsWatcher(long startId, long endId) {
        new EnumMap<>(RpcType.class);
              .addPropertiesSupplier(() -> ImmutableMap.of(

                  }
import io.grpc.gcp.csm.observability.CsmObservability;
import io.opentelemetry.sdk.autoconfigure.AutoConfiguredOpenTelemetrySdk;
            });
          LoadBalancerAccumulatedStatsResponse.newBuilder();

            } else {
      return rpcType.name();
import io.grpc.Metadata;
      for (ClientConfigureRequest.Metadata metadata : request.getMetadataList()) {
            failure.setException(t);
        System.err.println("All arguments must be of the form --arg=value");
      for (String method : rpcsStartedByMethod.keySet()) {
                  }
  private static Logger logger = Logger.getLogger(XdsTestClient.class.getName());
      }
import io.grpc.services.AdminInterface;
import io.grpc.stub.StreamObserver;
        statsAccumulator.recordRpcStarted(config.rpcType);
  private boolean secureMode = false;
                                },
      }
    }
                                headers);

    client.parseArgs(args);
      public void run() {
        }
import io.grpc.InsecureChannelCredentials;
              @SuppressWarnings("CatchAndPrintStackTrace")
import com.google.common.util.concurrent.MoreExecutors;
        statusCounts = new HashMap<>();
                      public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(

                @Override
 * you may not use this file except in compliance with the License.
import java.util.ArrayList;
                  handleRpcError(requestId, config.rpcType, Status.fromThrowable(t),
              .setResponseSize(responseSize)
      responseObserver.onCompleted();
        usage = true;
    }
  /**
        if (startId <= requestId && requestId < endId) {


        MoreExecutors.directExecutor());
      }
        final Set<XdsStatsWatcher> savedWatchers = new HashSet<>();
                          Channel next) {
    private final CountDownLatch latch;
import io.grpc.Status;
  private static final class StatsAccumulator {
              LoadBalancerStatsResponse.RpcsByPeer.newBuilder();
    }
          }
    }
  }
    private final Map<String, Integer> rpcsStartedByMethod = new HashMap<>();
import java.util.Map;
          currentRequestId += 1;

  public static void main(String[] args) {
              if (rpcsByTypeAndPeer.get(rpcType).containsKey(hostname)) {

      this.timeoutSec = timeoutSec;
              rpcsByPeer.put(hostname, 1);
          .setBody(ByteString.copyFrom(new byte[requestSize]))
  private final StatsAccumulator statsAccumulator = new StatsAccumulator();
    failure.get();
                rpcsByTypeAndPeer
    private final Map<String, Integer> rpcsByPeer = new HashMap<>();
      System.exit(1);
                  }


      RpcType rpc = parseRpc(parts.get(0));
      for (int i = 0; i < numChannels; i++) {
            .build();
    private synchronized void recordRpcStarted(RpcType rpcType) {
        printResponse = Boolean.valueOf(value);
        configs.add(new RpcConfig(type, md, timeout));
    long nanosPerQuery = TimeUnit.SECONDS.toNanos(1) / qps;
      } else if ("response_payload_size".equals(key)) {

        int count = rpcsFailedByMethod.containsKey(method) ? rpcsFailedByMethod.get(method) : 0;
                                  public void onHeaders(Metadata headers) {
                  "otel.traces.exporter", "none"))
        watchers.remove(watcher);
import io.grpc.BindableService;
      latch = new CountDownLatch(Ints.checkedCast(endId - startId));
    // TODO(chengyuanzhang): delete the following two after corresponding fields deleted in proto.
  private int requestSize;
            }
        builder.setNumFailures(rpcsFailed);
import com.google.common.base.CaseFormat;
              EmptyProtos.Empty.getDefaultInstance(),
