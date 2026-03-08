
import static com.google.common.base.Preconditions.checkNotNull;

    this.streamTracerFactories = streamTracerFactories;
   * container.
  public ServletServerBuilder() {

import static io.grpc.internal.GrpcUtil.DEFAULT_MAX_MESSAGE_SIZE;
  List<? extends ServerStreamTracer.Factory> streamTracerFactories;
      if (serverListener != null) {

import io.grpc.ServerBuilder;
      scheduler = SharedResourceHolder.get(GrpcUtil.TIMER_SERVICE);
      throw new RuntimeException(e);
  protected ServerBuilder<?> delegate() {
    serverImplBuilder = new ServerImplBuilder(this::buildTransportServers);
    }

    public void start(ServerListener listener) {
    internalServer = new InternalServerImpl();
      ServletAdapter.DEFAULT_METHOD_NAME_RESOLVER;
 * Licensed under the Apache License, Version 2.0 (the "License");
    return serverImplBuilder;
   * <p>Users should not call this method directly. Instead users should call
package io.grpc.servlet;


      }
    throw new UnsupportedOperationException("TLS should be configured by the servlet container");
      @Override

   */

  /**
   * Specifies how to determine gRPC method name from servlet request.
  private static final class InternalServerImpl implements InternalServer {
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/5066")
    return new GrpcServlet(buildServletAdapter());
  InternalServer buildTransportServers(
   *
   * @return this
    usingCustomScheduler = true;
import io.grpc.internal.GrpcUtil;
    checkArgument(bytes >= 0, "bytes must be >= 0");
    InternalServerImpl() {}
  /**

  @Override
import io.grpc.internal.SharedResourceHolder;
    @Override
    }
      public Attributes transportReady(Attributes attributes) {
    ServerListener serverListener;
  @Override
    ServerTransportImpl(ScheduledExecutorService scheduler) {
   * Provides a custom scheduled executor service to the server builder.
    }
import java.net.SocketAddress;
import static com.google.common.base.Preconditions.checkArgument;
import io.grpc.Attributes;
    @Override
    // container does.
  }
   *
  @Internal
        delegate.streamCreated(stream, method, headers);
      return logId;
import io.grpc.InternalChannelz.SocketStats;
        public String toString() {
    return this;
      }
   */
    }
    @Override
 *
    return new ServerTransportListener() {
 * limitations under the License.
    ServerTransportImpl serverTransport = new ServerTransportImpl(scheduler);


/**
  }
public final class ServletServerBuilder extends ForwardingServerBuilder<ServletServerBuilder> {
}
   *

  int maxInboundMessageSize = DEFAULT_MAX_MESSAGE_SIZE;
 */
import java.util.function.Function;
    @Override
    // Create only one "transport" for all requests because it has no knowledge of which request is
import io.grpc.internal.ServerStream;
import io.grpc.internal.ServerListener;

import io.grpc.InternalLogId;

        delegate.transportTerminated();
  @VisibleForTesting
    checkNotNull(streamTracerFactories, "streamTracerFactories");
import com.google.common.util.concurrent.ListenableFuture;
      List<? extends ServerStreamTracer.Factory> streamTracerFactories) {
   *

    public void shutdown() {}
    if (!usingCustomScheduler) {
 *
    @Override
    }
      // sockets are managed by the servlet container, grpc is ignorant of that
 * <p>The API is experimental. The authors would like to know more about the real usecases. Users
 * You may obtain a copy of the License at
    return new ServletAdapter(buildAndStart(), streamTracerFactories, methodNameResolver,
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Normally, users should consider extending the out-of-box {@link GrpcServlet} directly instead.

  private final ServerImplBuilder serverImplBuilder;
   * slash.</p>
    // associated with which client socket. This "transport" does not do socket connection, the

  /**
 */
  private Function<HttpServletRequest, String> methodNameResolver =


import io.grpc.Status;
 *
      @Override
    }
    return this;
   */
  public ServletServerBuilder useTransportSecurity(File certChain, File privateKey) {
  }
  private boolean usingCustomScheduler;
  }
  public ServletServerBuilder scheduledExecutorService(ScheduledExecutorService scheduler) {
        }
  private ScheduledExecutorService scheduler;

    } catch (IOException e) {
    public ListenableFuture<SocketStats> getStats() {
      @Override
import io.grpc.InternalInstrumented;
   * {@link #buildServletAdapter()} which internally will call {@code build()} and {@code start()}
      // does not support instrumentation
      public void transportTerminated() {
  }
import io.grpc.internal.InternalServer;
   */
import java.io.IOException;
    return super.build();
      internalCaller = true;
  }
    private final InternalLogId logId = InternalLogId.allocate(ServerTransportImpl.class, null);
  public Server build() {
 *     http://www.apache.org/licenses/LICENSE-2.0
    this.methodNameResolver = checkNotNull(methodResolver);
import java.io.File;

import io.grpc.ExperimentalApi;
        }

    private final ScheduledExecutorService scheduler;
        maxInboundMessageSize);
    @Override
    @Override
    @Nullable
   * @throws IllegalStateException if this method is called by users directly
    ServerTransportListener delegate =

      // actually this should never happen
import io.grpc.internal.ServerTransport;
  @Override
   * <p>The default strategy is using {@link HttpServletRequest#getRequestURI()} without the leading
    @Override
        server.shutdown();
      };


    checkState(internalCaller, "build() method should not be called directly by an application");


        internalServer.serverListener.transportCreated(serverTransport);
   */
    }
      return scheduler;
      return null;
    public InternalLogId getLogId() {
      return null;
    public void shutdownNow(Status reason) {}
      internalCaller = false;
  static final class ServerTransportImpl implements ServerTransport {
    this.scheduler = checkNotNull(scheduler, "scheduler");
   */
 * you may not use this file except in compliance with the License.

    @Override
   * Builds a gRPC server that can run as a servlet.
import javax.servlet.http.HttpServletRequest;
    Server server;
  public GrpcServlet buildServlet() {
          SharedResourceHolder.release(GrpcUtil.TIMER_SERVICE, scheduler);
  public ServletServerBuilder maxInboundMessageSize(int bytes) {
import io.grpc.ServerStreamTracer;
   * Throws {@code UnsupportedOperationException}. TLS should be configured by the servlet
      this.scheduler = checkNotNull(scheduler, "scheduler");
      return new SocketAddress() {
  /**
 * are welcome to provide feedback by commenting on
@NotThreadSafe
    } finally {
import io.grpc.Server;
        return delegate.transportReady(attributes);

  @Override

    };

    public List<? extends SocketAddress> getListenSocketAddresses() {
  }
  }
import io.grpc.Metadata;
import io.grpc.ForwardingServerBuilder;
  }
    return this;
      return Collections.emptyList();
 * Copyright 2018 The gRPC Authors


 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      Function<HttpServletRequest, String> methodResolver) {
 * <a href=https://github.com/grpc/grpc-java/issues/5066>the tracking issue</a>.
import javax.annotation.concurrent.NotThreadSafe;
import io.grpc.internal.ServerTransportListener;
    public ScheduledExecutorService getScheduledExecutorService() {
    }
import java.util.List;
  public ServletServerBuilder methodNameResolver(
    }
   * appropriately.

      }
      return null;
import javax.annotation.Nullable;
          return "ServletServer";
   * Creates a {@link ServletAdapter}.
/*
  private InternalServerImpl internalServer;
  }
        if (!usingCustomScheduler) {
    @Override
import static com.google.common.base.Preconditions.checkState;
import com.google.common.annotations.VisibleForTesting;
    public SocketAddress getListenSocketAddress() {
  }
      public void streamCreated(ServerStream stream, String method, Metadata headers) {
  }
 * Builder to build a gRPC server that can run as a servlet. This is for advanced custom settings.
  @VisibleForTesting
    return internalServer;


 * See the License for the specific language governing permissions and
  public ServletAdapter buildServletAdapter() {
   *
    public List<InternalInstrumented<SocketStats>> getListenSocketStatsList() {
import io.grpc.Internal;
   * <p>The returned server will not be started or bound to a port.
    }

    maxInboundMessageSize = bytes;
  /**
import java.util.Collections;
      server = build().start();
        @Override
      serverListener = listener;
  private boolean internalCaller;
    }
    @Override
        serverListener.serverShutdown();
 *
import io.grpc.internal.ServerImplBuilder;
    public void shutdown() {
   * Creates a {@link GrpcServlet}.
  private ServerTransportListener buildAndStart() {
    public InternalInstrumented<SocketStats> getListenSocketStats() {
    try {
 * Unless required by applicable law or agreed to in writing, software
  /**
import java.util.concurrent.ScheduledExecutorService;
  }
      }
    }
