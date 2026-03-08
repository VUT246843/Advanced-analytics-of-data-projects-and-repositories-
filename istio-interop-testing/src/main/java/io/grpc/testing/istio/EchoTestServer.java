    if (forwardingAddress.size() == 0) {

        final Metadata requestHeaders, ServerCallHandler<ReqT, RespT> next) {
import io.grpc.TlsServerCredentials;
          .build();

  private static final String STATUS_CODE = "StatusCode";
      responseObserver.onCompleted();
            header.getValue());
        writeKeyValue(requestHeader, key + ":" + value);
import java.io.IOException;
import io.grpc.InsecureServerCredentials;
      ctx = ctx.withValue(AUTHORITY_CONTEXT_KEY, call.getAuthority());
    }
  private static final String HOST = "Host";
        logger.info("after rpc instant=" + current);
            inetPeerAddress.getAddress().getHostAddress());
   * The main application allowing this program to be launched from the command line.
      String rawUrl = request.getUrl();
      List<String> keyValue = Splitter.on('=').limit(2).splitToList(arg);
    return ImmutableMap.<String, List<String>>builder().putAll(argsMap).build();
  }
import io.grpc.xds.XdsChannelCredentials;
      if (value != null) {
        metadata.put(Metadata.Key.of(header.getKey(), Metadata.ASCII_STRING_MARSHALLER),
      logger.severe("Both --key or --crt should be present if tls ports used");
    }
import java.util.HashMap;
        Metadata currentMetadata = new Metadata();
        creds = InsecureChannelCredentials.create();
        }
          .build();
    servers = new ArrayList<>(grpcPorts.size() + 1);
          next);

      }
    // If an xds port does not exist in gRPC ports set, add it.
        StreamObserver<ForwardEchoResponse> responseObserver) {
              echoCall.response = result;
      builder = builder.addServices(AdminInterface.getStandardServices());
    }
            }
import com.google.common.annotations.VisibleForTesting;
          new FutureCallback<EchoResponse>() {
    }
      Map<String, String> requestHeadersCopy = new HashMap<>();
            }
   * Preprocess args, for:
        responseObserver.onError(e);
            @Override
import io.grpc.Server;
    EchoTestServer echoTestServer = new EchoTestServer();
      for (String key : requestHeaders.keys()) {
      EchoRequest echoRequest = EchoRequest.newBuilder()
      forwardingAddress.add("0.0.0.0:7072");
    if (key.size() > 1 || crt.size() > 1) {
      System.exit(1);
        EchoTestServiceGrpc.EchoTestServiceFutureStub stub

  /**
import io.istio.test.Echo.EchoResponse;

      echoMessage.writeKeyValue(HOSTNAME, hostname);
    @Override
        InetSocketAddress inetPeerAddress = (InetSocketAddress) peerAddress;
      String credTypeString = "over plaintext";
import java.io.File;
 * distributed under the License is distributed on an "AS IS" BASIS,
      String credTypeString, boolean runAdminServices)
    }
        new EchoTestServiceImpl(hostname, forwardingAddress), new EchoTestServerInterceptor());
      }
import io.grpc.Status;
      ServerCredentials tlsServerCredentials)
import java.net.SocketAddress;
  void runServers(String hostname, Collection<Integer> grpcPorts, Collection<Integer> xdsPorts,
import java.util.HashSet;
    boolean runAdminServices = Boolean.getBoolean("EXPOSE_GRPC_ADMIN");
    Set<Integer> grpcPorts = getPorts(processedArgs, "--grpc");
      logger.severe("Both --key or --crt should be present or absent");
          logger.log(Level.SEVERE, "RPC {0} failed {1}: {2}",

      if (!server.awaitTermination(5, TimeUnit.SECONDS)) {
    }
      if (keyValue.size() == 2) {
          MoreExecutors.directExecutor());
  }
import io.grpc.ServerCall;
        List<String> oldValue = argsMap.get(key);
        String value = keyValue.get(1);
  @VisibleForTesting List<Server> servers;
import java.time.Instant;

      Context ctx = Context.current();
  static final Context.Key<Map<String,String>> REQUEST_HEADERS_CONTEXT_KEY =
  @VisibleForTesting
      }
    EchoTestServiceImpl(String hostname, String forwardingAddress) {
 * You may obtain a copy of the License at
import java.util.Map;
    ServerServiceDefinition service = ServerInterceptors.intercept(
import io.istio.test.EchoTestServiceGrpc.EchoTestServiceFutureStub;
    }
        serverCredentials = XdsServerCredentials.create(InsecureServerCredentials.create());
  static Server runServer(
        echoMessage.writeKeyValueForRequest(REQUEST_HEADER, entry.getKey(), entry.getValue());
    return "generated-" + new Random().nextInt();
 * you may not use this file except in compliance with the License.
    public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> call,
      ServerCredentials serverCredentials = InsecureServerCredentials.create();
import io.grpc.stub.StreamObserver;
    }
import java.util.List;
import java.util.Collection;

import com.google.common.util.concurrent.Futures;
      ForwardEchoResponse.Builder forwardEchoResponseBuilder
            Duration.ofSeconds(1).toNanos() / request.getQps());
        if (Status.OK.equals(echoCalls[i].status)) {
    }
      for (int i = 0; i < count; i++) {
  static Set<Integer> getPorts(Map<String, List<String>> args, String flagName) {

import java.net.InetSocketAddress;
 *
      if (xdsPorts.contains(port)) {
      ManagedChannel channel = channelBuilder.build();
    private final String forwardingAddress;
import java.util.concurrent.CountDownLatch;
      // The test infrastructure might expect the entire struct instead of
    ServerBuilder<?> builder = Grpc.newServerBuilderForPort(port, serverCredentials)
      }
        if (!timeLeft.isNegative()) {
          Thread.sleep(timeLeft.toMillis());
          oldValue = new ArrayList<>();
          requestHeadersCopy.put(key,
        logger.log(Level.INFO, "Protocol {0} not supported. Forwarding to {1}",
    private static final class EchoCall {
import io.grpc.xds.XdsServerCredentials;
    List<String> key = processedArgs.get("key");
        EchoRequest echoRequest, final EchoCall echoCall, CountDownLatch latch) {
            Status.INVALID_ARGUMENT.withDescription("No protocol configured for url " + rawUrl));
          ctx,

        credTypeString = "over TLS";

        ctx = ctx.withValue(CLIENT_ADDRESS_CONTEXT_KEY,
    logger.log(Level.INFO, "Listening GRPC ({0}) on {1}", new Object[]{credTypeString, port});
import io.istio.test.Echo.ForwardEchoRequest;
    } else if (!tlsPorts.isEmpty()) {
            public void onSuccess(@Nullable EchoResponse result) {

        }
      int count = request.getCount() == 0 ? 1 : request.getCount();
      Iterable<String> iterable = Splitter.on('\n').split(echoCalls[i].response.getMessage());
      // we need this processing only for Echo
    }
      responseObserver.onNext(echoResponse);
  }
/*
  }
        // this to be supported. If we ever decide to add support for this properly,
import com.google.common.util.concurrent.FutureCallback;
    echoTestServer.blockUntilShutdown();
import com.google.common.util.concurrent.MoreExecutors;
import java.util.logging.Logger;
      return sb.toString();
 *     http://www.apache.org/licenses/LICENSE-2.0
      for (Header header : requestHeaders) {
      EchoCall[] echoCalls = new EchoCall[count];
      } catch (Exception e) {
  private static final Logger logger = Logger.getLogger(EchoTestServer.class.getName());
import io.grpc.ServerCredentials;
        System.out.println("Shutting down");
    }
          Grpc.newChannelBuilder(forwardingAddress, InsecureChannelCredentials.create()).build());
    public void forwardEcho(ForwardEchoRequest request,
      Duration expected = Duration.ZERO;
      } catch (InterruptedException e) {
      logger.info("qps=" + request.getQps());
  private static final String REQUEST_HEADER = "RequestHeader";
              buildForwardEchoStruct(i, echoCalls, request.getMessage()));
 * Licensed under the Apache License, Version 2.0 (the "License");
    if (key.size() == 1) {
      Collection<Integer> tlsPorts, String forwardingAddress,
  private static final String REQUEST_ID = "x-request-id";
            = EchoTestServiceGrpc.newFutureStub(channel).withInterceptors(
      logger.info("durationPerQuery=" + durationPerQuery);
      if (clientAddress != null) {
            Metadata.Key.of(REQUEST_ID, Metadata.ASCII_STRING_MARSHALLER), "" + i);
  private static class EchoTestServerInterceptor implements ServerInterceptor {
    }

      return InetAddress.getLocalHost().getHostName();
 *
        oldValue.add(value);
import io.grpc.Grpc;
      }
          .get(Grpc.TRANSPORT_ATTR_REMOTE_ADDR);
          = ForwardEchoResponse.newBuilder();
      }
  @VisibleForTesting
    Map<String, List<String>> processedArgs = preprocessArgs(args);
              requestHeaders.get(Metadata.Key.of(key, Metadata.ASCII_STRING_MARSHALLER)));
import io.grpc.Metadata;
import io.grpc.ServerBuilder;
  }
import io.grpc.ManagedChannel;
        if (!line.isEmpty()) {
import java.time.Duration;
        logger.info("elapsed=" + elapsed + ", expected=" + expected + ", timeLeft=" + timeLeft);
        throw new StatusRuntimeException(
  private static class EchoMessage {
  /** Turn ports from a string list to an int list. */
import io.grpc.StatusRuntimeException;
    List<String> crt = processedArgs.get("crt");
import com.google.common.base.CharMatcher;
          throw echoCalls[i].status.asRuntimeException();
      // just the message.
    for (Server server : servers) {
        Duration timeLeft = expected.minus(elapsed);
        System.err.println("Timed out waiting for server shutdown");
 * limitations under the License.

 * This class implements the Istio echo server functionality similar to
        credTypeString = "over xDS-configured mTLS";

              new Object[]{i, echoCalls[i].status.getCode(), echoCalls[i].status.getDescription()});
      echoMessage.writeKeyValue(HOST, AUTHORITY_CONTEXT_KEY.get());
   * - merging duplicate flags. So "--grpc=8080 --grpc=9090" becomes
    for (int port : grpcPorts) {
    }
        }
      Duration durationPerQuery = Duration.ZERO;
  }
        target = rawUrl;
        return forwardingStub.withDeadline(Context.current().getDeadline()).forwardEcho(request);
        Duration elapsed = Duration.between(start, current);
      this.forwardingStub = EchoTestServiceGrpc.newBlockingStub(
      }
        .addService(service);
      }
      } else {
import io.istio.test.Echo.Header;
      System.exit(1);
  void blockUntilShutdown() throws InterruptedException {
    try {
      }
    echoTestServer.runServers(hostname, grpcPorts, xdsPorts, tlsPorts, forwardingAddress.get(0),

      throws IOException {
    Set<Integer> tlsPorts = getPorts(processedArgs, "--tls");
            .withDeadlineAfter(request.getTimeoutMicros(), TimeUnit.MICROSECONDS);
    }
    for (String port : grpcPorts) {
      servers.add(runServer(port, service, serverCredentials, credTypeString, runAdminServices));
      final CountDownLatch latch = new CountDownLatch(count);
import java.util.Set;
      EchoMessage echoMessage = new EchoMessage();
}
 * Unless required by applicable law or agreed to in writing, software
import javax.annotation.Nullable;

    private ForwardEchoResponse buildEchoResponse(ForwardEchoRequest request)
        target = urlParts.get(1).substring(2);
      sb.append(key).append("=").append(value).append("\n");
      if ("grpc".equals(urlParts.get(0))) {
      tlsServerCredentials = TlsServerCredentials.create(new File(crt.get(0)),
        tlsServerCredentials);
  }
      List<Header> requestHeaders = request.getHeadersList();
        creds = XdsChannelCredentials.create(InsecureChannelCredentials.create());
      Metadata metadata = new Metadata();
          response,
          .setMessage(request.getMessage())
 */
          },

    Set<Integer> grpcPortsInt = new HashSet<>(grpcPorts.size());
  }

        String key = keyValue.get(0);
        if (oldValue == null) {
  }
    Set<Integer> xdsPorts = getPorts(processedArgs, "--xds-grpc-server");
    @Override
import io.grpc.services.AdminInterface;
import io.grpc.InsecureChannelCredentials;
  static Map<String, List<String>> preprocessArgs(String[] args) {
    private void callEcho(EchoTestServiceFutureStub stub,
      echoMessage.writeKeyValue("Echo", request.getMessage());

        return next.startCall(call, requestHeaders);
    } catch (IOException ex) {
      int port, ServerServiceDefinition service, ServerCredentials serverCredentials,
import io.istio.test.EchoTestServiceGrpc.EchoTestServiceImplBase;


        if (!key.endsWith("-bin")) {
      Status status;
import io.grpc.ManagedChannelBuilder;
      for (String line : iterable) {
        echoCalls[i] = new EchoCall();
      grpcPortsInt.add(Integer.parseInt(port));
    String hostname = determineHostname();
      }
          requestHeaders,
        Thread.currentThread().interrupt();
      port = CharMatcher.is('\"').trimFrom(port);
    private final String hostname;
            public void onFailure(Throwable t) {
import io.grpc.ChannelCredentials;
      throws IOException {
      }
          call,
    @Override
        throws InterruptedException {
      if (request.getQps() > 0) {
      return Contexts.interceptCall(
        // We don't really want to test this but the istio test infrastructure needs
    List<String> grpcPorts = args.get(flagName);
      try {
    public String toString() {
    Runtime.getRuntime().addShutdownHook(new Thread(() -> {
    void writeKeyValue(String key, String value) {
    }
      latch.await();
      StringBuilder sb = new StringBuilder();
      }
              latch.countDown();
        responseObserver.onError(e);
          logger.info("sleeping for ms =" + timeLeft);

 *
    return builder.build().start();
      }
        responseObserver.onNext(buildEchoResponse(request));
      }
        currentMetadata.put(
    if (runAdminServices) {


import io.istio.test.Echo.ForwardEchoResponse;
    }
    List<String> forwardingAddress = processedArgs.get("--forwarding-address");
    }
      final String methodName = call.getMethodDescriptor().getBareMethodName();
      server.shutdownNow();
      this.hostname = hostname;
              latch.countDown();
        echoTestServer.stopServers();
      }

  /**
    // let's make an identifier for ourselves.

        currentMetadata.merge(metadata);
            @Override
      System.exit(1);

      } else if (tlsPorts.contains(port)) {

    // which ports are supposed to use tls
      Context.key("io.grpc.testing.istio.ClientAddress");
 * Please see Istio framework docs https://github.com/istio/istio/wiki/Istio-Test-Framework .
      EchoResponse response;
      if (!"Echo".equals(methodName)) {
        serverCredentials = tlsServerCredentials;
    for (String arg : args) {
  void stopServers() {
      }
      } catch (Exception e) {
  private static final String HOSTNAME = "Hostname";
    }
        // we would need to add support for TLS creds here.
  public static void main(String[] args) throws Exception {
      return forwardEchoResponseBuilder.build();
    @Override

import java.util.Random;

   **/
import io.grpc.ServerCallHandler;
    return grpcPortsInt;
      final SocketAddress peerAddress = call.getAttributes()


                MetadataUtils.newAttachHeadersInterceptor(currentMetadata))
    }
        expected = expected.plus(durationPerQuery);
      if (peerAddress instanceof InetSocketAddress) {
  }
      logger.info("starting instant=" + start);
      logger.severe("More than one value for --key or --crt not allowed");
      Futures.addCallback(
      return sb.toString();
      List<String> urlParts = Splitter.on(':').limit(2).splitToList(rawUrl);

import java.util.concurrent.TimeUnit;
          forwardEchoResponseBuilder.clear();
      echoMessage.writeKeyValue(STATUS_CODE, "200");
          sb.append(String.format("[%d body] %s\n", i, line));

        throw e;
    }
 * https://github.com/istio/istio/blob/master/pkg/test/echo/server/endpoint/grpc.go .
      ctx = ctx.withValue(REQUEST_HEADERS_CONTEXT_KEY, requestHeadersCopy);
    }
import io.istio.test.EchoTestServiceGrpc;
import io.grpc.ServerServiceDefinition;
import io.istio.test.Echo.EchoRequest;
      String clientAddress = CLIENT_ADDRESS_CONTEXT_KEY.get();
      for (Map.Entry<String, String> entry : requestHeadersCopy.entrySet()) {
      logger.severe("More than one value for --forwarding-address not allowed");
    if (forwardingAddress.size() > 1) {
import io.grpc.stub.MetadataUtils;
      }
      for (int i = 0; i < count; i++) {
    public void echo(EchoRequest request,
        }
      Map<String, String> requestHeadersCopy = REQUEST_HEADERS_CONTEXT_KEY.get();

 */
  private static final String IP = "IP";
          .setMessage(echoMessage.toString())
    }
package io.grpc.testing.istio;
import java.net.InetAddress;
          forwardEchoResponseBuilder.addOutput(
import com.google.common.collect.ImmutableMap;
    ServerCredentials tlsServerCredentials = null;

import io.grpc.Context;
    for (Server server : servers) {

import java.util.logging.Level;
  private static class EchoTestServiceImpl extends EchoTestServiceImplBase {
  }
      sb.append(String.format("[%d] grpcecho.Echo(%s)\n", i, requestMessage));
        responseObserver.onCompleted();
import io.grpc.ServerInterceptors;
      Instant start = Instant.now();
   * "--grpc=8080,9090".
  static final Context.Key<String> AUTHORITY_CONTEXT_KEY =
import java.util.ArrayList;
              echoCall.status = Status.OK;
      ListenableFuture<EchoResponse> response = stub.echo(echoRequest);
    grpcPorts.addAll(xdsPorts);
import com.google.common.base.Splitter;
    if (key.size() != crt.size()) {
    void writeKeyValueForRequest(String requestHeader, String key, String value) {
        Instant current = Instant.now();
    }));
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import com.google.common.util.concurrent.ListenableFuture;
      logger.log(Level.INFO, "Failed to determine hostname. Will generate one", ex);
      try {
      ChannelCredentials creds;
    private final StringBuilder sb = new StringBuilder();
import io.grpc.Contexts;
/**
        callEcho(stub, echoRequest, echoCalls[i], latch);

        io.grpc.stub.StreamObserver<EchoResponse> responseObserver) {
  static final Context.Key<String> CLIENT_ADDRESS_CONTEXT_KEY =
        argsMap.put(key, oldValue);
        durationPerQuery = Duration.ofNanos(

        String requestMessage) {

          new File(key.get(0)));
      Context.key("io.grpc.testing.istio.RequestHeaders");
            new String[]{urlParts.get(0), forwardingAddress});
        }
 * See the License for the specific language governing permissions and
      String target = null;
  private static String determineHostname() {
    private final EchoTestServiceGrpc.EchoTestServiceBlockingStub forwardingStub;
 * Copyright 2022 The gRPC Authors
        } else {
      }
        logger.log(Level.SEVERE, "stopServers", e);
        echoMessage.writeKeyValue(IP, clientAddress);
              echoCall.status = Status.fromThrowable(t);
   */
      } else if ("xds".equals(urlParts.get(0))) {
import io.grpc.ServerInterceptor;
    HashMap<String, List<String>> argsMap = new HashMap<>();
    private static String buildForwardEchoStruct(int i, EchoCall[] echoCalls,

      System.exit(1);
      Context.key("io.grpc.testing.istio.Authority");
      ManagedChannelBuilder<?> channelBuilder = Grpc.newChannelBuilder(target, creds);


      // Calculate the amount of time to sleep after each call.
    }
public final class EchoTestServer {
      this.forwardingAddress = forwardingAddress;

      EchoResponse echoResponse = EchoResponse.newBuilder()
      if (urlParts.size() < 2) {
