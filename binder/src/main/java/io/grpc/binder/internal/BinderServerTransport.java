    }
  protected Inbound<?> createInbound(int callId) {
  @Override

 *
      Attributes attributes,
  @Override
  void notifyTerminated() {
    if (isShutdown()) {
import io.grpc.Attributes;

    synchronized (transport) {
import io.grpc.ServerStreamTracer;
  @Nullable
    // Nothing to do.
  }
   * @param serverTransportListener where this transport will report events
    // TODO(jdcormie): Plumb in the Server's executor() and use it here instead.
  }
      List<ServerStreamTracer.Factory> streamTracerFactories,
    listenerPromise.get().streamCreated(stream, methodName, headers);
        BinderServerTransport.class, "from " + attributes.get(Grpc.TRANSPORT_ATTR_REMOTE_ADDR));
import io.grpc.InternalLogId;
      OneWayBinderProxy.Decorator binderDecorator) {
    BinderServerTransport transport =

import javax.annotation.Nullable;
 * You may obtain a copy of the License at
import io.grpc.internal.ObjectPool;
  @GuardedBy("this")
 * Licensed under the Apache License, Version 2.0 (the "License");
public final class BinderServerTransport extends BinderTransport implements ServerTransport {
    this.listenerPromise.set(serverTransportListener);



      ObjectPool<ScheduledExecutorService> executorServicePool,
  }
  public synchronized void shutdown() {
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.Metadata;
 *
  void notifyShutdown(Status status) {
import io.grpc.Status;

      OneWayBinderProxy.Decorator binderDecorator,
  private static InternalLogId buildLogId(Attributes attributes) {
    super(executorServicePool, attributes, binderDecorator, buildLogId(attributes));
import io.grpc.Internal;
import android.os.IBinder;
import com.google.errorprone.annotations.concurrent.GuardedBy;
   */


   * first.

    }
/** Concrete server-side transport implementation. */
import io.grpc.internal.StatsTraceContext;
import java.util.concurrent.ScheduledExecutorService;
import io.grpc.internal.ServerStream;
    return new Inbound.ServerInbound(this, attributes, callId);
    if (isShutdown()) {
   *
          OneWayBinderProxy.wrap(callbackBinder, transport.getScheduledExecutorService()));
  @GuardedBy("this")
  private final List<ServerStreamTracer.Factory> streamTracerFactories;
 * See the License for the specific language governing permissions and
    shutdownInternal(Status.OK, false);
   */
    return InternalLogId.allocate(
      transport.setOutgoingBinder(

  /**
 * Copyright 2020 The gRPC Authors
   *
      // possible cause is an extremely short handshake timeout.
      return;
import io.grpc.internal.ServerTransport;
      IBinder callbackBinder) {

  public synchronized void start(ServerTransportListener serverTransportListener) {
    // it triggers), could have shut us down.
  public synchronized void shutdownNow(Status reason) {
  @Override
        new BinderServerTransport(

  @GuardedBy("this")
    }
  }
 */
  }
            executorServicePool, attributes, streamTracerFactories, binderDecorator);
  }
/*
  }

    return Status.OK;
  }
      Attributes attributes,
   */
 * limitations under the License.
}
import io.grpc.Grpc;
    listenerPromise.runWhenSet(ServerTransportListener::transportTerminated);
  }
   *
package io.grpc.binder.internal;
  /**
    // again in start() when we send the first transaction.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * you may not use this file except in compliance with the License.
  StatsTraceContext createStatsTraceContext(String methodName, Metadata headers) {

   * <p>Must be called exactly once, even if {@link #shutdown} or {@link #shutdownNow} was called
  /**
   * Initializes this transport instance.
    this.streamTracerFactories = streamTracerFactories;
 *     http://www.apache.org/licenses/LICENSE-2.0
    attributes = serverTransportListener.transportReady(attributes);
      return Status.UNAVAILABLE.withDescription("transport is shutdown");
      // It's unlikely, but we could be shutdown externally between construction and start(). One
  }
@Internal
    setState(TransportState.READY);
  private final SimplePromise<ServerTransportListener> listenerPromise = new SimplePromise<>();
      return;
   * <p>Precondition: {@link #start(ServerTransportListener)} must already have been called.
 * distributed under the License is distributed on an "AS IS" BASIS,
    }
  private BinderServerTransport(
    return transport;
    // Check we're not shutdown again, since a failure inside sendSetupTransaction (or a callback
  public static BinderServerTransport create(
  @GuardedBy("this")
  synchronized Status startStream(ServerStream stream, String methodName, Metadata headers) {
import io.grpc.internal.ServerTransportListener;

 *

      List<ServerStreamTracer.Factory> streamTracerFactories,
   *
    shutdownInternal(reason, true);
    return StatsTraceContext.newServerContext(streamTracerFactories, methodName, headers);

import java.util.List;
  }

  @Override
   * @param binderDecorator used to decorate 'callbackBinder', for fault injection.
  @Override
   * Constructs a new transport instance.
   * Reports a new ServerStream requested by the remote client.
    sendSetupTransaction();
    // No need to handle failure here because if 'callbackBinder' is already dead, we'll notice it
      ObjectPool<ScheduledExecutorService> executorServicePool,
    if (isShutdown()) {
