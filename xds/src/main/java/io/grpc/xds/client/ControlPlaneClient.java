
    String versionInfo = versions.getOrDefault(type, "");
    private void cleanUp() {
      MessagePrettyPrinter messagePrinter) {
  // A version_info is used to update management server with client's most recent knowledge of
    public void onRecvMessage(DiscoveryResponse response) {
  @Nullable
    private final MethodDescriptor<DiscoveryRequest, DiscoveryResponse> methodDescriptor =
    this.xdsResponseHandler = checkNotNull(xdsResponseHandler, "xdsResponseHandler");
    // management server should not send a DiscoveryResponse for any DiscoveryRequest that has a
                .build();
      sendDiscoveryRequest(type, versions.getOrDefault(type, ""), resources,
        @Override
      });
              "ADS stream ready handler called, but not ready {0}", logId);
  private final XdsLogger logger;

  }
    }
   * Establishes the RPC connection by creating a new RPC stream on the given channel for

  public final class RpcRetryTask implements Runnable {

    private AdsStream() {
        // no-op
  void adjustResourceSubscription(XdsResourceType<?> resourceType) {
   */
  XdsResourceType<?> fromTypeUrl(String typeUrl) {
import io.grpc.xds.client.XdsLogger.XdsLogLevel;

import java.util.Map;
import io.grpc.InternalLogId;
        type.typeName(), nonce, versionInfo);
  @Nullable
  static class FailingXdsTransport implements XdsTransport {
        public void run() {
                            MethodDescriptor.Marshaller<ReqT> reqMarshaller,
        inError = true;
      rpcRetryTimer.cancel();
              "ADS stream closed with OK before receiving a response");
      call.start(this);
        // Reset the backoff sequence if had received a response, or backoff sequence
      // to avoid TSAN races, since tests may wait until callbacks are called but then would run
    adsStream.start();
     * #sendDiscoveryRequest(XdsResourceType, Collection)}.
     * client-initiated discovery requests, use {@link
        if (adsStream != null) {


  private class AdsStream implements XdsTransportFactory.EventHandler<DiscoveryResponse> {
    private class FailingXdsStreamingCall<ReqT, RespT> implements StreamingCall<ReqT, RespT> {
          methodDescriptor.getRequestMarshaller(), methodDescriptor.getResponseMarshaller());
          }
  // resources.
    }
      // no-op
    }
    }
   *
      return;

    }
    this.bootstrapNode = checkNotNull(bootstrapNode, "bootstrapNode");
  }
    this.syncContext = checkNotNull(syncContext, "syncContext");
        shutdown = true;
              status.getCode(), status.getDescription(), status.getCause());
import io.grpc.SynchronizationContext.ScheduledHandle;
      if (logger.isLoggable(XdsLogLevel.DEBUG)) {
        return;
    @Override
      DiscoveryRequest request = builder.build();
    Status error;

      @Override
  private AdsStream adsStream;
    if (adsStream == null) {
    }
import io.grpc.xds.client.XdsTransportFactory.XdsTransport;

      public boolean isReady() {
import io.grpc.SynchronizationContext;
      checkNotNull(type, "type");

    final void handleRpcResponse(XdsResourceType<?> type, String versionInfo, List<Any> resources,
    this.timeService = checkNotNull(timeService, "timeService");

    /**
      if (errorDetail != null) {
  }
        adsStream = null;
        logger.log(XdsLogLevel.INFO, "Shutting down");
          logger.log(XdsLogLevel.DEBUG,
      @Override
    }
  @VisibleForTesting
      public void startRecvMessage() {
      DiscoveryRequest.Builder builder =
import java.util.Collections;
        // underlying connection hitting its max connection age limit (see gRFC A9).
        return;
      ServerInfo serverInfo,

      long elapsed = stopwatch.elapsed(TimeUnit.NANOSECONDS);
    logId = InternalLogId.allocate("xds-cp-client", serverInfo.target());
        boolean hadSentInitialRequest = sentInitialRequest;
          DiscoveryRequest.newBuilder()
      }

    // We will do the rest of the method as part of the readyHandler when the stream is ready.
   *
  // Must be synchronized.
        } else {
  @VisibleForTesting
      XdsTransport xdsTransport,
          syncContext.schedule(new RpcRetryTask(), delayNanos, TimeUnit.NANOSECONDS, timeService);
import io.grpc.xds.client.Bootstrapper.ServerInfo;
      });
      startRpcStream();
          rpcRetryTimer.cancel();
    if (resources == null) {
  }

      this.error = error;
   * accepted version) to the management server.
      Set<XdsResourceType<?>> subscribedResourceTypes =
  }
    }
            com.google.rpc.Status.newBuilder()
      Status newStatus = status;

import io.envoyproxy.envoy.service.discovery.v3.AggregatedDiscoveryServiceGrpc;
    this.serverInfo = checkNotNull(serverInfo, "serverInfo");
    this.xdsTransport = checkNotNull(xdsTransport, "xdsTransport");
   */
  }
    logger = XdsLogger.withLogId(logId);
    public void onStatusReceived(final Status status) {
/**
  private final BackoffPolicy.Provider backoffPolicyProvider;
      @Override
    @Override
    }
    }
final class ControlPlaneClient {

      }
        if (!isReady()) {
  }
          return;
      public void sendMessage(ReqT message) {
    }
        type.typeName(), nonce, versionInfo);
      ScheduledExecutorService
    @Override
      } else {
   */

import io.grpc.xds.client.XdsClient.ResourceStore;
  private final SynchronizationContext syncContext;
      syncContext.execute(() -> {
import java.util.concurrent.ScheduledExecutorService;
        }
      Node bootstrapNode,
        return;
          adsStream.close(Status.CANCELLED.withDescription("shutdown").asException());
    logger.log(XdsLogLevel.INFO, "ADS stream started");
        // has never been initialized.
      // for old/missing nonces. Old type's nonces are dropped when the ADS stream is restarted.
    // stale nonce."
                            MethodDescriptor.Marshaller<RespT> respMarshaller) {
    });

  /** An entity that manages ADS RPCs over a single channel. */
      // concurrently with the stopwatch and schedule.
   * <p>Also used by metric to consider this control plane to not be "active".
  boolean isReady() {
  /**


          if (closed) {
    public <ReqT, RespT> StreamingCall<ReqT, RespT>
    }
  public ServerInfo getServerInfo() {
  }
 * limitations under the License.
    // map; nonces are only discarded once the stream closes because xds_protocol says "the
          }
  /**

        builder.setErrorDetail(error);
      public void run() {
     */
   */
    if (resources.isEmpty()) {
      return;
              .setTypeUrl(type.typeUrl())
          logger.log(XdsLogLevel.DEBUG, "ADS stream closed with error {0}: {1}. However, a "
    this.backoffPolicyProvider = checkNotNull(backoffPolicyProvider, "backoffPolicyProvider");
    }
 * distributed under the License is distributed on an "AS IS" BASIS,
        // no-op
    }

     * Sends a discovery request with the given {@code versionInfo}, {@code nonce} and
    public void shutdown() {
   * {@link AdsStream} closed without having received a response to the time an AdsStream does
          if (logger.isLoggable(XdsLogLevel.DEBUG)) {
import io.grpc.MethodDescriptor;
                messagePrinter.print(response));
      syncContext.execute(() -> {
   * Accepts the update for the given resource type by updating the latest resource version
   * xDS protocol communication.

  @VisibleForTesting

    // Nonce in each response is echoed back in the following ACK/NACK request. It is


          new HashSet<>(resourceStore.getSubscribedResourceTypesWithTypeUrl().values());
          isFirstResponse, processingTracker);
            XdsLogLevel.ERROR, "ADS stream failed with status {0}: {1}. Cause: {2}",

        sentInitialRequest = true;
      @Override
    if (isConnected()) {

      }
    }
   * xdsResponseHandler (in practice XdsClientImpl) to do any initialization for a new active
            return;
      }

              .addAllResourceNames(resources)
                .setCode(Code.INVALID_ARGUMENT_VALUE)  // FIXME(chengyuanzhang): use correct code
        com.google.rpc.Status error =
      if (responseReceived || retryBackoffPolicy == null) {
        xdsTransport.shutdown();
    // Response nonce for the most recently received discovery responses of each resource type URL.
        eventHandler.onStatusReceived(error);
    public FailingXdsTransport(Status error) {
import java.util.HashSet;
 *
        createStreamingCall(String fullMethodName,
      // FakeClock in tests isn't thread-safe. Schedule the retry timer before notifying callbacks
    resourceStore.startMissingResourceTimers(resources, resourceType);
    }
    }
      processingTracker.onComplete();
     * Sends a client-initiated discovery request.
     * {@code errorDetail}. Used for reacting to a specific discovery response. For
    }
                "Ignore an unknown type of DiscoveryResponse: {0}",
import com.google.rpc.Code;
      if (closed) {
    @Override
    stopwatch.reset().start();
      BackoffPolicy.Provider backoffPolicyProvider,
 * See the License for the specific language governing permissions and
        retryBackoffPolicy = backoffPolicyProvider.get();
 */
    this.messagePrinter = checkNotNull(messagePrinter, "messagePrinter");
    adsStream.sendDiscoveryRequest(type, versionInfo, resources, nonce, null);
      // for nonces. If the resource type becomes used again the control plane can ignore requests
  private final ScheduledExecutorService timeService;

import com.google.common.annotations.VisibleForTesting;
 * Licensed under the Apache License, Version 2.0 (the "License");

import io.envoyproxy.envoy.service.discovery.v3.DiscoveryResponse;
  // Must be synchronized.
        AggregatedDiscoveryServiceGrpc.getStreamAggregatedResourcesMethod();
 * Unless required by applicable law or agreed to in writing, software
  /**
            return;
   */
   * <p>A ControlPlaneClient is considered to be in error during the time from when an
    return serverInfo;
    // Client initiated requests start response nonce with empty string.
  private boolean inError;
   * control plane should be skipped over if there is a fallback.
import static com.google.common.base.Preconditions.checkState;
    if (!isConnected()) {

    logger.log(XdsLogLevel.INFO, "Sending ACK for {0} update, nonce: {1}, current version: {2}",
  void shutdown() {
  private final Node bootstrapNode;

    adsStream.sendDiscoveryRequest(type, versionInfo, resources, nonce, errorDetail);
    Collection<String> resources = resourceStore.getSubscribedResources(serverInfo, type);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
              "ADS stream closed by server after a response was received");

      xdsResponseHandler.handleStreamClosed(newStatus, !responseReceived);
 *
  /**
import java.util.Set;
          newStatus = Status.UNAVAILABLE.withDescription(

      xdsResponseHandler.handleResourceResponse(type, serverInfo, versionInfo, resources, nonce,
      return;

import io.grpc.xds.client.XdsClient.ProcessingTracker;
                                 String nonce, boolean isFirstResponse) {
  }
import javax.annotation.Nullable;
      }
          newStatus = Status.OK;

    @Override
      versions.remove(resourceType);
  // Last successfully applied version_info for each resource type. Starts with empty string.
      }
      timeService,
        // A closed ADS stream after a successful response is not considered an error. Servers may


      logger.log(XdsLogLevel.DEBUG, "Retry timeout. Restart ADS stream {0}", logId);
import io.grpc.xds.client.EnvoyProtoData.Node;
      closed = true;
  private ScheduledHandle rpcRetryTimer;
    adsStream.sendDiscoveryRequest(resourceType, resources);
      return;
        if (rpcRetryTimer != null && rpcRetryTimer.isPending()) {
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at


      resources = Collections.emptyList();
                XdsLogLevel.WARNING,
  private BackoffPolicy retryBackoffPolicy;
      logger.log(XdsLogLevel.INFO, "Sending {0} request for resources: {1}", type, resources);
    /**
        readyHandler(!hadSentInitialRequest);
  void sendDiscoveryRequests() {
    }

    if (rpcRetryTimer != null && rpcRetryTimer.isPending()) {
        && adsStream.call.isReady() && !adsStream.closed;
import com.google.common.base.Supplier;


  private final InternalLogId logId;
  }
      resources = Collections.emptyList();
          logger.log(XdsLogLevel.DEBUG,

      startRpcStream();
  // Must be synchronized.

   * If we haven't sent the initial discovery request for this RPC stream, we will delegate to

        // close streams for various reasons during normal operation, such as load balancing or
            newStatus.getCode(), newStatus.getDescription(), newStatus.getCause());
 * Common base type for XdsClient implementations, which encapsulates the layer abstraction of
      SynchronizationContext syncContext,
        if (status.isOk()) {

    syncContext.execute(new Runnable() {
      ProcessingTracker processingTracker = new ProcessingTracker(
          respNonces.put(response.getTypeUrl(), response.getNonce());
    }
          respNonces.getOrDefault(type.typeUrl(), ""), null);
      this.call = xdsTransport.createStreamingCall(methodDescriptor.getFullMethodName(),
  void ackResponse(XdsResourceType<?> type, String versionInfo, String nonce) {
      }
      if (responseReceived) {

        stopwatch.reset();

  @Nullable
    // To avoid confusion, client-initiated requests will always use the nonce in
    logger.log(XdsLogLevel.INFO, "Created");
        }
      ResourceStore resourceStore,
    return inError;
    logger.log(XdsLogLevel.INFO, "Sending NACK for {0} update, nonce: {1}, current version: {2}",
                              @Nullable String errorDetail) {
    }
  private final Map<XdsResourceType<?>, String> versions = new HashMap<>();
              response.getNonce(), isFirstResponse);
  // Must be synchronized.
            logger.log(
package io.grpc.xds.client;
    @Override
  boolean isInError() {
    Collection<String> resources = resourceStore.getSubscribedResources(serverInfo, resourceType);
      if (adsStream == this) {
  }
          XdsResourceType<?> type = fromTypeUrl(response.getTypeUrl());
  @Nullable
      call.sendError(error);
import io.grpc.xds.client.XdsClient.XdsResponseHandler;
  private final XdsTransport xdsTransport;

      call.sendMessage(request);
          inError = false;
import static com.google.common.base.Preconditions.checkNotNull;
    if (resources == null) {
      // when the stream becomes ready, it will send the discovery requests
            call.startRecvMessage();
              .setNode(bootstrapNode.toEnvoyProtoNode())
      return new FailingXdsStreamingCall<>();
      rpcRetryTimer =
  }
          if (type == null) {
        }
      cleanUp();
  // Must be synchronized.

      sendDiscoveryRequests();
    }
  /**
      return;
      // when the stream becomes ready, it will send the discovery requests
   * and sends an ACK request to the management server.
    private void handleRpcStreamClosed(Status status) {
  private final XdsResponseHandler xdsResponseHandler;
      }
      resources = Collections.emptyList();
  public String toString() {
    private boolean responseReceived;
      }

      Supplier<Stopwatch> stopwatchSupplier,
    if (shouldSendInitialRequest) {
      @Override
import io.envoyproxy.envoy.service.discovery.v3.DiscoveryRequest;
  }
import io.grpc.internal.BackoffPolicy;
          handleRpcResponse(type, response.getVersionInfo(), response.getResourcesList(),
      long delayNanos = Math.max(0, retryBackoffPolicy.nextBackoffNanos() - elapsed);
      if (closed) {
    }

import java.util.List;
              .setVersionInfo(versionInfo)
    }
      syncContext.execute(new Runnable() {
                .setMessage(errorDetail)
      }
  // Must be synchronized.
      // handling CPC management is triggered in readyHandler
   * receive a response.
  }
      });
    void sendDiscoveryRequest(XdsResourceType<?> type, String versionInfo,
    Collection<String> resources = resourceStore.getSubscribedResources(serverInfo, type);

        logger.log(XdsLogLevel.DEBUG, "ADS stream ready {0}", logId);
        logger.log(XdsLogLevel.DEBUG, "Sent DiscoveryRequest\n{0}", messagePrinter.print(request));
    private boolean closed;
    // most recently received responses of each resource type. Nonces are never deleted from the
     */
 *     http://www.apache.org/licenses/LICENSE-2.0
        // the XdsClient should consider that a connectivity error (see gRFC A57).

        }
  ControlPlaneClient(
      }
        // no-op



/*
        logger.log(
    public void run() {
import io.grpc.Status;
    return adsStream != null && adsStream.sentInitialRequest;
    versions.put(type, versionInfo);
   * stream such as starting timers.  We then send the initial discovery request.
    if (adsStream == null) {
      rpcRetryTimer = null;
              + "response was received, so this will not be treated as an error. Cause: {2}",
 * Copyright 2020 The gRPC Authors
   * Rejects the update for the given resource type and sends an NACK request (request with last
                              Collection<String> resources, String nonce,
      public void sendError(Exception e) {
    final void sendDiscoveryRequest(XdsResourceType<?> type, Collection<String> resources) {
        // If the ADS stream is closed without ever having received a response from the server, then
      if (shutdown) {
  private final ResourceStore resourceStore;
    private void close(Exception error) {
      startRpcStream();

              .setResponseNonce(nonce);

    this.resourceStore = checkNotNull(resourceStore, "resourcesSubscriber");
                response.getTypeUrl());
        return false;
    public void onReady() {

  private void startRpcStream() {

}
      @Override
import io.grpc.xds.client.XdsTransportFactory.StreamingCall;
   */
import com.google.protobuf.Any;
  boolean isConnected() {
    checkState(adsStream == null, "Previous adsStream has not been cleared yet");
    // used for management server to identify which response the client is ACKing/NACking.
    adsStream = new AdsStream();

  /**
          responseReceived = true;
      close(newStatus.asException());
  }
 *
          }
   * Cleans up outstanding rpcRetryTimer if present, since we are communicating.
      }
 * the xDS RPC stream.
                XdsLogLevel.DEBUG, "Received {0} response:\n{1}", type,
  }
      }
    return logId.toString();
      public void start(XdsTransportFactory.EventHandler<RespT> eventHandler) {
    return adsStream != null && adsStream.call != null
    }
  }
import java.util.concurrent.TimeUnit;
    if (rpcRetryTimer != null && rpcRetryTimer.isPending()) {
    if (resources == null) {
  void nackResponse(XdsResourceType<?> type, String nonce, String errorDetail) {
      // The resource type no longer has subscribing resources; clean up references to it, except
  private boolean shutdown;
import com.google.common.base.Stopwatch;

  void readyHandler(boolean shouldSendInitialRequest) {
        adjustResourceSubscription(type);
    }
    if (rpcRetryTimer != null) {
      XdsResponseHandler xdsResponseHandler,
        if (!status.isOk()) {
    private final StreamingCall<DiscoveryRequest, DiscoveryResponse> call;
    stopwatch = checkNotNull(stopwatchSupplier, "stopwatchSupplier").get();
  private final ServerInfo serverInfo;
    private boolean sentInitialRequest;
      for (XdsResourceType<?> type : subscribedResourceTypes) {
        handleRpcStreamClosed(status);
import java.util.Collection;
        }
        }
  @Override

          boolean isFirstResponse = !responseReceived;
    private final Map<String, String> respNonces = new HashMap<>();
 */
    }
    return resourceStore.getSubscribedResourceTypesWithTypeUrl().get(typeUrl);
  private final Stopwatch stopwatch;
          () -> call.startRecvMessage(), syncContext);
  private final MessagePrettyPrinter messagePrinter;
   * Updates the resource subscription for the given resource type.
    }
import java.util.HashMap;
            logger.log(
    void start() {
      }
      }
   * Used for identifying whether or not when getting a control plane for authority that this
