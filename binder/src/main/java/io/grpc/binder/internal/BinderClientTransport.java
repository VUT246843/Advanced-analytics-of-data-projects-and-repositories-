        : Futures.submit(() -> securityPolicy.checkAuthorization(remoteUid), offloadExecutor);
      shutdownInternal(authorization, true);
      this.endpointBinder = endpointBinder;
              "Connect timeout " + readyTimeoutMillis + "ms lapsed"),
      if (!inState(TransportState.SETUP)) {
                shutdownInternal(Status.fromThrowable(t), true);
    if (inbound.countsForInUse() && numInUseStreams.getAndIncrement() == 0) {

      latestCallId = FIRST_CALL_ID;
      return;
        new ServiceBinding(

  /**
          public void onSuccess(Status result) {

    if (!inState(TransportState.SETUP)) {
            options.getEagAttributes(),
import com.google.common.util.concurrent.ListenableFuture;
    return InternalLogId.allocate(
  /** Number of ongoing calls which keep this transport "in-use". */
        },

            public void onSuccess(ServiceInfo result) {
  void notifyShutdown(Status status) {
    serviceBinding.unbind();
    } else {
import android.os.IBinder;

    Futures.addCallback(
    @Override
  @GuardedBy("this")
        .set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, targetAddress)
    shutdownInternal(
    ListenableFuture<Status> authResultFuture = register(checkServerAuthorizationAsync(remoteUid));
  private final Executor offloadExecutor;
          @Override
    }
        .set(
    public void handleSetupTransport() {
  @Override
              synchronized (BinderClientTransport.this) {
 * You may obtain a copy of the License at
  protected void handleSetupTransport(Parcel parcel) {
        BinderClientTransport.class,
        new Outbound.ClientOutbound(this, callId, method, headers, statsTraceContext);
    clientTransportListener.transportReady();
      sendSetupTransaction(binder);

    @BinderThread
    public void handleSetupTransport() {
          Status.UNAVAILABLE.withDescription("Failed to observe outgoing binder"), true);
  protected void unregisterInbound(Inbound<?> inbound) {
              synchronized (BinderClientTransport.this) {
/** Concrete client-side transport implementation. */
  @GuardedBy("this")

    } catch (StatusException e) {
   */
        .build();
      InboundParcelablePolicy inboundParcelablePolicy) {
        buildClientAttributes(
import io.grpc.StatusException;
          isShutdown()
    }
    if (!inState(TransportState.SETUP)) {
    shutdownInternal(reason, true);
  }
            handleAuthResult(t);
          @Override
  public synchronized void onBound(IBinder binder) {
  private static Attributes buildClientAttributes(
        ? ((AsyncSecurityPolicy) securityPolicy).checkAuthorizationAsync(remoteUid)
    }


  }
   *
import java.util.concurrent.atomic.AtomicInteger;
      shutdownInternal(Status.UNAVAILABLE.withDescription("Wire format version mismatch"), true);
            uid == Process.myUid()
    setState(TransportState.SETUP);
  void releaseExecutors() {
        offloadExecutor);
    }
    // check later in handshake. Pre-auth remains effective at mitigating abuse because malware
    }
      return;
    @GuardedBy("BinderClientTransport.this") // By way of @GuardedBy("this") `handshake` member.
        factory.scheduledExecutorPool,
    @MainThread
    pingTracker = new PingTracker(Ticker.systemTicker(), (id) -> sendPing(id));
/*
        factory.binderDecorator,
            factory.channelCredentials,
  }
    setState(TransportState.READY);
    this.offloadExecutorPool = factory.offloadExecutorPool;
    @GuardedBy("BinderClientTransport.this") // By way of @GuardedBy("this") `handshake` member.

    private OneWayBinderProxy endpointBinder;
  @Override
     */
 */
          tracers);
                ? SecurityLevel.PRIVACY_AND_INTEGRITY
import io.grpc.internal.ConnectionClientTransport;
        .set(GrpcAttributes.ATTR_SECURITY_LEVEL, SecurityLevel.NONE) // Trust noone for now.
    handshake.handleSetupTransport();
    if (numInUseStreams.getAndSet(0) > 0) {
import io.grpc.internal.GrpcUtil;

  @GuardedBy("this")

  /**
            targetAddress.asBindIntent(),
  @Override
  }
  private final ClientHandshake handshake;
    /** Notifies the implementation that the SecurityPolicy check of the server succeeded. */
    // can't typically control the exact timing of its installation.
 * See the License for the specific language governing permissions and
        register(checkServerAuthorizationAsync(serviceInfo.applicationInfo.uid));
  private final Bindable serviceBinding;
    handshake.onBound(binderDecorator.decorate(OneWayBinderProxy.wrap(binder, offloadExecutor)));
    numInUseStreams = new AtomicInteger();
import io.grpc.Status;
    @GuardedBy("BinderClientTransport.this")
    }
  }
  public synchronized void onUnbound(Status reason) {
    return Attributes.newBuilder()
import io.grpc.binder.InboundParcelablePolicy;
              .schedule(
     * Notifies the implementation that the binding has succeeded and we are now connected to the
    if (!inState(TransportState.READY)) {
  }
      return newFailingClientStream(

      ClientTransportOptions options) {
    @GuardedBy("BinderClientTransport.this") // By way of @GuardedBy("this") `handshake` member.
      Attributes eagAttrs,
              }
  private synchronized void handleAuthResult(Throwable t) {

  public synchronized Runnable start(Listener clientTransportListener) {
        .build();
    int version = parcel.readInt();
        StatsTraceContext.newClientContext(tracers, attributes, headers);
            this);
    @MainThread
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          },
import io.grpc.binder.AndroidComponentAddress;

      return newFailingClientStream(failure, attributes, headers, tracers);
  private synchronized void onReadyTimeout() {
    }
          true);
            handleAuthResult(t);
    }
      AndroidComponentAddress targetAddress,
    /**
    if (latestCallId == LAST_CALL_ID) {
      return;
  }
      BinderClientTransportFactory factory,

            GrpcAttributes.ATTR_SECURITY_LEVEL,

            @Override
          Status.DEADLINE_EXCEEDED.withDescription(
    void handleSetupTransport();
  @GuardedBy("this")
import android.os.Parcel;
    }
            }
            targetAddress,
import io.grpc.internal.SimpleDisconnectError;

  }
  @GuardedBy("this")
        buildLogId(factory.sourceContext, targetAddress));
import androidx.annotation.BinderThread;
          }

      restrictIncomingBinderToCallsFrom(remoteUid);

        authResultFuture,
  }
@Internal
  @Override
import io.grpc.SecurityLevel;
    }
import static com.google.common.base.Preconditions.checkNotNull;
  }
  private void onHandshakeComplete() {
      checkServerAuthorization(remoteUid);
    @Override
    // will eventually retry using a new transport instance that will see the Service's new state.
import android.content.Context;
  @GuardedBy("this")
        preAuthorize(serviceBinding.resolve());
    super(
      ClientStreamTracer[] tracers) {
          new FutureCallback<ServiceInfo>() {
import io.grpc.internal.ObjectPool;
        preAuthResultFuture,
    StatsTraceContext statsTraceContext =
    if (method.getType().clientSendsOneMessage()) {
      checkServerAuthorization(serviceInfo.applicationInfo.uid);
      return new SingleMessageClientStream(inbound, outbound, attributes);
 * you may not use this file except in compliance with the License.
        StatsTraceContext.newClientContext(tracers, attributes, headers);
  }
  private final PingTracker pingTracker;
    }
    @GuardedBy("BinderClientTransport.this") // By way of @GuardedBy("this") `handshake` member.
                : SecurityLevel.INTEGRITY) // TODO: Have the SecrityPolicy decide this.
  private interface ClientHandshake {
  public synchronized ClientStream newStream(
import javax.annotation.concurrent.ThreadSafe;
      final CallOptions callOptions,
  @GuardedBy("this")
  private final boolean preAuthorizeServer;
    this.offloadExecutor = offloadExecutorPool.getObject();
            }
    this.handshake =
  }
    super.releaseExecutors();
        factory.useLegacyAuthStrategy ? new LegacyClientHandshake() : new V2ClientHandshake();

    if (!authorization.isOk()) {
      AndroidComponentAddress targetAddress,
  private ScheduledFuture<?> readyTimeoutFuture; // != null iff timeout scheduled.

          Futures.submit(serviceBinding::getConnectedServiceInfo, offloadExecutor),
  }
  private static InternalLogId buildLogId(

  @Override
  @GuardedBy("this")

      readyTimeoutFuture.cancel(false);
  @Override
import java.util.concurrent.Executor;
   *
    return this::postStartRunnable;

import io.grpc.internal.FailingClientStream;
    super.unregisterInbound(inbound);
          headers,
    if (ongoingCalls.putIfAbsent(callId, inbound) != null) {
    if (version != WIRE_FORMAT_VERSION) {
    shutdownInternal(reason, true);
  }
    IBinder binder = parcel.readStrongBinder();
    @Override
              ? shutdownStatus

    @GuardedBy("BinderClientTransport.this") // By way of @GuardedBy("this") `handshake` member.
    offloadExecutorPool.returnObject(offloadExecutor);
      final MethodDescriptor<?, ?> method,
    public void onBound(OneWayBinderProxy binder) {
            factory.inboundParcelablePolicy),
            targetAddress.getTargetUser(),
                  BinderClientTransport.this::onReadyTimeout, readyTimeoutMillis, MILLISECONDS);
import io.grpc.Attributes;
  private final AtomicInteger numInUseStreams;
  private synchronized void handlePreAuthResult(Status authorization) {
import android.content.pm.ServiceInfo;
import io.grpc.internal.GrpcAttributes;
    int callId = latestCallId++;

            @Override
    clientTransportListener.transportShutdown(status, SimpleDisconnectError.UNKNOWN);

      }
      onHandshakeComplete();
      return;
    checkNotNull(reason, "reason");
        offloadExecutor);
   */
  }
import io.grpc.MethodDescriptor;
    @Override
        new FutureCallback<Status>() {
    attributes = clientTransportListener.filterTransport(attributes);
    }
    if (!inState(TransportState.NOT_STARTED)) {
    @Override
        new FutureCallback<Status>() {
  }
import com.google.common.util.concurrent.FutureCallback;
  private final ObjectPool<? extends Executor> offloadExecutorPool;
   * An abstract implementation of the client's connection handshake.
import com.google.common.util.concurrent.Futures;
  private final class V2ClientHandshake implements ClientHandshake {
  private static Attributes setSecurityAttrs(Attributes attributes, int uid) {
    ListenableFuture<Status> preAuthResultFuture =

  @Override
    }
      return;
      return;
  @Override
      clientTransportListener.transportInUse(true);

          attributes,
    public void onBound(OneWayBinderProxy endpointBinder) {
  }

    @GuardedBy("BinderClientTransport.this")
      Context sourceContext, AndroidComponentAddress targetAddress) {
  @Override
  private void preAuthorize(ServiceInfo serviceInfo) {
  private ListenableFuture<Status> checkServerAuthorizationAsync(int remoteUid) {
import androidx.annotation.MainThread;
  @Override
import io.grpc.Internal;
import io.grpc.binder.SecurityPolicy;

  private final class LegacyClientHandshake implements ClientHandshake {
}

    this.clientTransportListener = checkNotNull(clientTransportListener);
            this, attributes, callId, GrpcUtil.shouldBeCountedForInUse(callOptions));
  @Nullable private ManagedClientTransport.Listener clientTransportListener;
    }
          offloadExecutor);

  }


      attributes = setSecurityAttrs(attributes, remoteUid);
    }
      shutdownInternal(failure, true);
    // It's unlikely, but the identity/existence of this Service could change by the time we
      } else {
        new Inbound.ClientInbound(
  protected void handlePingResponse(Parcel parcel) {
        .set(GrpcAttributes.ATTR_CLIENT_EAG_ATTRS, eagAttrs)
    }
    }

        },
        return;
      shutdownInternal(Status.UNAVAILABLE.withDescription("Malformed SETUP_TRANSPORT data"), true);
    if (inState(TransportState.SETUP)) {

      return;
      readyTimeoutFuture.cancel(false);
            handlePreAuthResult(result);
          @Override
    Inbound.ClientInbound inbound =
    if (!setOutgoingBinder(OneWayBinderProxy.wrap(binder, offloadExecutor))) {
          getScheduledExecutorService()
 * Unless required by applicable law or agreed to in writing, software
  }
      shutdownInternal(e.getStatus(), true);
import com.google.errorprone.annotations.concurrent.GuardedBy;
    statsTraceContext.clientOutboundHeaders();
   * <p>Supports a clean migration away from the legacy approach, one client at a time.
import io.grpc.internal.StatsTraceContext;


 *
      readyTimeoutFuture = null;
    public void onServerAuthorizationOk() {

    }
          @Override
        .set(Grpc.TRANSPORT_ATTR_LOCAL_ADDR, AndroidComponentAddress.forContext(sourceContext))
    // unauthorized server a chance to run, but the connection will still fail by SecurityPolicy
      Futures.addCallback(
  }
 *
import android.os.Process;
  void notifyTerminated() {
    if (readyTimeoutFuture != null) {

      return;
import com.google.errorprone.annotations.CheckReturnValue;
  @Override

    public void onServerAuthorizationOk() {
                onConnectedServiceInfo(result);
    if (binder == null) {
    }
              }
import io.grpc.internal.ClientTransportFactory.ClientTransportOptions;
      return;
  }
    // actually connect. It doesn't matter though, because:
  private void checkServerAuthorization(int remoteUid) {
    serviceBinding.bind();

    pingTracker.onPingResponse(parcel.readInt());
          public void onFailure(Throwable t) {
            factory.sourceContext,
            factory.sourceContext,
package io.grpc.binder.internal;
          }
        .set(INBOUND_PARCELABLE_POLICY, inboundParcelablePolicy)
    pingTracker.startPing(callback, executor);
    handshake.onServerAuthorizationOk();
 * Licensed under the Apache License, Version 2.0 (the "License");
import javax.annotation.Nullable;
    }

   * @param factory parameters common to all a Channel's transports
      onHandshakeComplete();
import io.grpc.internal.ClientStream;
  private final SecurityPolicy securityPolicy;
    return (securityPolicy instanceof AsyncSecurityPolicy)
  }
    }

import static io.grpc.binder.ApiConstants.PRE_AUTH_SERVER_OVERRIDE;
          }
 * limitations under the License.
    @BinderThread
    }
    return new FailingClientStream(failure, tracers);
      clientTransportListener.transportInUse(false);
    return attributes.toBuilder()
import android.os.Binder;
      return;
    }
    Outbound.ClientOutbound outbound =
    try {
        serviceBinding.bind();
        sourceContext.getClass().getSimpleName() + "->" + targetAddress);
  }


  public synchronized void shutdown(Status reason) {
      final Metadata headers,
    clientTransportListener.transportTerminated();
    this.readyTimeoutMillis = factory.readyTimeoutMillis;
  }
      shutdownInternal(
    if (readyTimeoutFuture != null) {

    @Override
    }
    void onBound(OneWayBinderProxy endpointBinder);
  @GuardedBy("this")
          public void onFailure(Throwable t) {
  public void ping(final PingCallback callback, Executor executor) {
  public synchronized void shutdownNow(Status reason) {
    shutdownInternal(reason, false);
    if (inbound.countsForInUse() && numInUseStreams.decrementAndGet() == 0) {
  }

    if (readyTimeoutMillis >= 0) {
      Status failure = Status.INTERNAL.withDescription("Clashing call IDs");
  private static ClientStream newFailingClientStream(


    }
@ThreadSafe

  private final long readyTimeoutMillis;
  @GuardedBy("this")
   * @param targetAddress the fully resolved and load-balanced server address
        preAuthServerOverride != null ? preAuthServerOverride : factory.preAuthorizeServers;
          }
          public void onSuccess(Status result) {
 * distributed under the License is distributed on an "AS IS" BASIS,
      attributes = setSecurityAttrs(attributes, serviceInfo.applicationInfo.uid);
    if (!authorization.isOk()) {
    StatsTraceContext statsTraceContext =
      return new MultiMessageClientStream(inbound, outbound, attributes);
import io.grpc.ClientStreamTracer;
import com.google.common.base.Ticker;
     * server's "endpoint" which can be reached at 'endpointBinder'.

      readyTimeoutFuture =
  }
   * @param options other parameters that can vary as transports come and go within a Channel
      Status failure, Attributes attributes, Metadata headers, ClientStreamTracer[] tracers) {
    checkNotNull(reason, "reason");
    implements ConnectionClientTransport, Bindable.Observer {
      if (preAuthorizeServer) {

import io.grpc.InternalLogId;
      readyTimeoutFuture = null;
    }
            public void onFailure(Throwable t) {

      }

    // - If pre-auth succeeds (but would fail against the server's new state), we might give an
    Boolean preAuthServerOverride = options.getEagAttributes().get(PRE_AUTH_SERVER_OVERRIDE);
import java.util.concurrent.ScheduledFuture;
    /** Notifies the implementation that we've received a valid SETUP_TRANSPORT transaction. */

            handleAuthResult(result);

    // - If pre-auth fails (but would succeed against the server's new state), the grpc-core layer
            factory.mainThreadExecutor,
  private int latestCallId = FIRST_CALL_ID;

  @Override
import io.grpc.Grpc;
      shutdownInternal(
  }
    if (!inState(TransportState.SETUP)) {
      int remoteUid = Binder.getCallingUid();

  }
      sendSetupTransaction(endpointBinder);
import static java.util.concurrent.TimeUnit.MILLISECONDS;
    }
    void onServerAuthorizationOk();
              : Status.INTERNAL.withDescription("newStream() before transportReady()"),
  private synchronized void handleAuthResult(Status authorization) {
  public BinderClientTransport(
    Futures.addCallback(
public final class BinderClientTransport extends BinderTransport
    this.preAuthorizeServer =
  }

  @Override
 * Copyright 2020 The gRPC Authors
import io.grpc.CallOptions;
    serviceBinding =
      shutdownInternal(authorization, true);
    this.securityPolicy = factory.securityPolicy;
  private synchronized void postStartRunnable() {
 *
import io.grpc.internal.ManagedClientTransport;
      Context sourceContext,

  }
import io.grpc.Metadata;
        Status.INTERNAL.withDescription("Could not evaluate SecurityPolicy").withCause(t), true);
    private void onConnectedServiceInfo(ServiceInfo serviceInfo) {
 *     http://www.apache.org/licenses/LICENSE-2.0
            factory.bindServiceFlags.toInteger(),
      readyTimeoutFuture = null;
   * Constructs a new transport instance.
    }
  @CheckReturnValue
import io.grpc.binder.AsyncSecurityPolicy;
        .set(REMOTE_UID, uid)
      clientTransportListener.transportInUse(false);
