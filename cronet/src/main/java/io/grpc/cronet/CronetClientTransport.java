      if (startedGoAway) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      if (goAway && !stopped && streams.isEmpty()) {
        }
import io.grpc.Metadata;
      boolean useGetForSafeMethods,


import io.grpc.MethodDescriptor;
      }
import io.grpc.Status.Code;
    // TODO(ericgribkoff): depend on cronet implemenetation
  public Attributes getAttributes() {
import io.grpc.CallOptions;
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.InternalLogId;
        // Listener callbacks should not be called simultaneously
  @GuardedBy("lock")
  // Used to indicate the special phase while we are going to enter go-away state but before
      public void run() {
    this.userAgent = GrpcUtil.getGrpcUserAgent("cronet", userAgent);
    shutdown(status);
import java.util.concurrent.Executor;
    return super.toString() + "(" + address + ")";
    stream.transportState().start(streamFactory);

  @Override
    this.address = Preconditions.checkNotNull(address, "address");
import java.util.ArrayList;
  CronetClientTransport(
    }

  private Attributes attrs;
    final String url = "https://" + authority + defaultPath;
  @Override
  public String toString() {
      String authority,
      Executor executor,
    final StatsTraceContext statsTraceCtx =
import java.util.Collections;
        // Another go-away is in progress, ignore this one.
  public Runnable start(Listener listener) {
  @GuardedBy("lock")
  public void shutdown() {
    class StartCallback implements Runnable {
    stopIfNecessary();
  private final boolean useGetForSafeMethods;
        return;
        .build();
  @GuardedBy("lock")
  public InternalLogId getLogId() {
  // Whether this transport has started.

import com.google.common.util.concurrent.ListenableFuture;
      @Override
    synchronized (lock) {
  private final TransportTracer transportTracer;

    for (CronetClientStream cronetClientStream : streamsCopy) {
  @Override
          alwaysUsePut, method, statsTraceCtx, callOptions, transportTracer, useGetForSafeMethods,
      TransportTracer transportTracer,
    shutdown(Status.UNAVAILABLE.withDescription("Transport stopped"));
        stopped = true;
      streamsCopy = new ArrayList<>(streams);
      } else {
      started = true;
   * When the transport is in goAway state, we should stop it once all active streams finish.
        return;
    streams.add(stream);
  public ListenableFuture<SocketStats> getStats() {
  private boolean stopped;
 *     http://www.apache.org/licenses/LICENSE-2.0
    }
    // TODO(b/145386688): This access should be guarded by 'stream.transportState().lock'; instead
    }
  private final String userAgent;
import io.grpc.internal.TransportTracer;
  @SuppressWarnings("GuardedBy")
import io.grpc.SecurityLevel;
  public void shutdown(Status status) {
    throw new UnsupportedOperationException();
}
  private Listener listener;
    listener.transportShutdown(status, SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
 * you may not use this file except in compliance with the License.
    this.transportTracer = Preconditions.checkNotNull(transportTracer, "transportTracer");
        .set(GrpcAttributes.ATTR_SECURITY_LEVEL, SecurityLevel.PRIVACY_AND_INTEGRITY)
          new IdentityHashMap<>());
        return;
      boolean usePutForIdempotentMethods) {
import java.util.Set;
  @Override
import com.google.common.base.Preconditions;
    this.usePutForIdempotentMethods = usePutForIdempotentMethods;
    };
    startGoAway(status);
    }


  }
    listener.transportTerminated();
      // thread in stopIfNecessary() may stop the transport and cause the
  }
          } else {
  private boolean goAway;
import com.google.common.util.concurrent.SettableFuture;
        CronetClientTransport.this.listener.transportReady();

  private final int maxMessageSize;
        stream.transportState().transportReportStatus(status, isCancelled, new Metadata());
    stopIfNecessary();
import java.net.InetSocketAddress;
  private final Executor executor;
      final CallOptions callOptions, ClientStreamTracer[] tracers) {
    f.set(null);


  private final Object lock = new Object();
  }
  @Override
            throw new AssertionError("Transport is not started");
 * Licensed under the Apache License, Version 2.0 (the "License");
  private void startGoAway(Status status) {
  @Override
import io.grpc.Status;
  private final Set<CronetClientStream> streams = Collections.newSetFromMap(
            startStream(clientStream);

    final String defaultPath = "/" + method.getFullMethodName();
  private final String authority;
    return new Runnable() {
  private final StreamBuilderFactory streamFactory;
import io.grpc.InternalChannelz.SocketStats;
    // found: 'this.lock'
      // Avoid deadlock by calling into stream without lock held
import com.google.errorprone.annotations.concurrent.GuardedBy;

 */


    this.attrs = Attributes.newBuilder()
      }
      // listener.transportTerminated() be called before listener.transportShutdown().
      Attributes eagAttrs,
 * A cronet-based {@link ConnectionClientTransport} implementation.
import io.grpc.internal.GrpcAttributes;

  }
import io.grpc.cronet.CronetChannelBuilder.StreamBuilderFactory;
          url, userAgent, executor, headers, CronetClientTransport.this, this, lock, maxMessageSize,
  }
 * limitations under the License.
    this.useGetForSafeMethods = useGetForSafeMethods;
  void finishStream(CronetClientStream stream, Status status) {
/**
    Preconditions.checkNotNull(method, "method");
        .set(GrpcAttributes.ATTR_CLIENT_EAG_ATTRS, eagAttrs)
  }
      @Nullable String userAgent,

 *


    }
    return attrs;
import io.grpc.Attributes;
      goAwayStatus = status;
 */
    Preconditions.checkNotNull(headers, "headers");
  // goAway is turned to true, see the comment at where this is set about why it is needed.
    synchronized (lock) {
  }
  private final InetSocketAddress address;
      final CronetClientStream clientStream = new CronetClientStream(
  @Override
  }
  @GuardedBy("lock")
  }
            clientStream.transportState().transportReportStatus(goAwayStatus, true, new Metadata());
  }
  @GuardedBy("lock")
      if (streams.remove(stream)) {
  }
  private boolean startedGoAway;
          if (goAway) {
      // streams.remove()
import javax.annotation.Nullable;
    return f;

      }
  // but existing streams may continue.
      InetSocketAddress address,

          } else if (started) {
    return new StartCallback().clientStream;
  public void ping(final PingCallback callback, Executor executor) {
    }
      @Override
    synchronized (lock) {
  private void startStream(CronetClientStream stream) {
      boolean alwaysUsePut,
    this.listener = Preconditions.checkNotNull(listener, "listener");
/*
    stopIfNecessary();
    synchronized (lock) {
import io.grpc.internal.GrpcUtil;
      }
    ArrayList<CronetClientStream> streamsCopy;
    return logId;
  private final InternalLogId logId;
    synchronized (lock) {

    }
import java.util.IdentityHashMap;
 * Unless required by applicable law or agreed to in writing, software
        return;
  private final boolean usePutForIdempotentMethods;
    this.alwaysUsePut = alwaysUsePut;
  // Indicates the transport is in go-away state: no new streams will be processed,
  @Override
import io.grpc.ClientStreamTracer;
 *
      int maxMessageSize,
    this.streamFactory = Preconditions.checkNotNull(streamFactory, "streamFactory");

  @GuardedBy("lock")
 *
        boolean isCancelled = (status.getCode() == Code.CANCELLED
        attrs = CronetClientTransport.this.listener.filterTransport(attrs);
package io.grpc.cronet;
   */
  @Override
      }
    synchronized (lock) {
import io.grpc.internal.ConnectionClientTransport;
          }
      goAway = true;
  private final boolean alwaysUsePut;
        StatsTraceContext.newClientContext(tracers, attrs, headers);
  }
    this.executor = Preconditions.checkNotNull(executor, "executor");
      StreamBuilderFactory streamFactory,
            || status.getCode() == Code.DEADLINE_EXCEEDED);
      }
class CronetClientTransport implements ConnectionClientTransport {
  void stopIfNecessary() {
      cronetClientStream.cancel(status);
  public CronetClientStream newStream(final MethodDescriptor<?, ?> method, final Metadata headers,
    }
  /**
    this.logId = InternalLogId.allocate(getClass(), address.toString());
  }
      startedGoAway = true;
  private Status goAwayStatus;
 * You may obtain a copy of the License at
    SettableFuture<SocketStats> f = SettableFuture.create();
    this.maxMessageSize = maxMessageSize;
      } else {
          usePutForIdempotentMethods);
    this.authority = authority;
  private boolean started;
  }
import io.grpc.internal.SimpleDisconnectError;
 * Copyright 2016 The gRPC Authors
import io.grpc.internal.StatsTraceContext;
      public void run() {
    synchronized (lock) {
  @GuardedBy("lock")

      if (goAway) {
      // A copy is always necessary since cancel() can call finishStream() which calls
    }

  public void shutdownNow(Status status) {
      // We use startedGoAway here instead of goAway, because once the goAway becomes true, other
 * See the License for the specific language governing permissions and
        synchronized (lock) {
  }

