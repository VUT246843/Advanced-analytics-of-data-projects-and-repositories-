          }
    private void closedInternal(final Status status) {

    }
      ServerCall.Listener<WReqT> callListener =
  /**
          HalfClosed() {
        terminated = true;
            PerfMark.attachTag(tag);
            return;
            } catch (IOException ioException) {
import io.grpc.InternalStatus;

      // When executorSupplier is enabled, MethodLookup() may set/change the executor in the
      final StatsTraceContext statsTraceCtx = Preconditions.checkNotNull(
      }
            public void cancelled(Context context) {
            jumpListener.setListener(listener);
 * You may obtain a copy of the License at
        }
      ServerCallHandler<ReqT, RespT> handler = methodDef.getServerCallHandler();

import io.perfmark.PerfMark;
          // This causes NPE as in issue: https://github.com/grpc/grpc-java/issues/6300
    synchronized (lock) {
              ((SerializingExecutor)wrappedExecutor).setExecutor(switchingExecutor);
    @Override
    return logId;
            final ServerStream stream,
      executor = Preconditions.checkNotNull(executorPool.getObject(), "executor");
    @Override
    public void transportTerminated() {
        if (addr instanceof InetSocketAddress) {
            callParams = maySwitchExecutor(wrapMethod, stream, headers, context, tag);
          }
    } else {
        MethodLookup() {
    ServerStats.Builder builder = new ServerStats.Builder();
        handshakeTimeoutFuture.cancel(false);
import static io.grpc.Status.DEADLINE_EXCEEDED;
        }
  public ServerImpl shutdownNow() {
import com.google.common.util.concurrent.ListenableFuture;
  @Override
            final Context.CancellableContext context,
    ContextCloser(Context.CancellableContext context, Throwable cause) {

      InternalServer transportServer,
import java.util.concurrent.Executor;
    }
            try {
      services.addAll(fallbackServices);
      if (headers.containsKey(MESSAGE_ENCODING_KEY)) {
        stream.optimizeForDirectExecutor();
              future.cancel(false);
            if (method == null) {
                  context,
              getListener().messagesAvailable(producer);
            } catch (Throwable t) {
              getListener().halfClosed();
          new ServerCallInfoImpl<>(
        if (shutdownNowStatusCopy == null) {
          } catch (Throwable ex) {
import io.grpc.ServerMethodDefinition;
    @Override
      this.attributes = attributes;
  private final Object lock = new Object();

import java.util.List;
        }
      }
import java.util.HashSet;


    this.handshakeTimeoutMillis = builder.handshakeTimeoutMillis;
      checkState(!terminated, "Already terminated");
  private final InternalServer transportServer;
      while (!terminated) {
 * See the License for the specific language governing permissions and
              // just log additional exceptions as we are already going to throw
 * distributed under the License is distributed on an "AS IS" BASIS,
      stream.close(Status.UNKNOWN.withDescription(description).withCause(t), new Metadata());
            final Metadata headers,
    public void messagesAvailable(final MessageProducer producer) {
    boolean shutdownTransportServers;
  private final HandlerRegistry registry;
                      "Method not found: " + methodName);
          } finally {
  }
      this.cancelExecutor = cancelExecutor;
      } else {
 *   public static Server newServer(Executor executor, HandlerRegistry registry,
        // The callExecutor might be busy doing user work. To avoid waiting, use an executor that

          OnReady() {
            final Tag tag) {
      if (!status.isOk()) {
          public void runInContext() {
        callExecutor.execute(new HalfClosed());
     */
    private <WReqT, WRespT> ServerStreamListener startWrappedCall(
      if (shutdownNowStatus != null) {
      }
              log.log(Level.WARNING, "Exception closing stream", ioException);
          } catch (Throwable t) {
import io.grpc.ServerTransportFilter;
          }
import io.grpc.Deadline;
import com.google.common.annotations.VisibleForTesting;
      String description = "Application error processing RPC";

   */
          // Close any remaining messages
  ServerImpl(


              Status status = Status.UNIMPLEMENTED.withDescription(
  private final DecompressorRegistry decompressorRegistry;

   * Initiates an orderly shutdown in which preexisting calls continue but new calls are rejected.
      Context baseContext =
    synchronized (lock) {
      return wMethodDef;
              stream.getAttributes(),
              // distinct unimplemented method
 *
      }
          executor = executorPool.returnObject(executor);
    }
        }
      Context.CancellableContext context =
                     PerfMark.traceTask("ServerCallListener(app).messagesAvailable")) {
      builder.addListenSockets(stats);
            super(context);
  public int getPort() {

    }
      if (!transports.remove(transport)) {
  private final CompressorRegistry compressorRegistry;
      }
      // are delivered, including any errors. MethodLookup() and HandleServerCall() are proactively
        attributes = Preconditions.checkNotNull(filter.transportReady(attributes),
              internalClose(t);
    }
            Executor switchingExecutor = executorSupplier.getExecutor(call, headers);
  /** non-{@code null} if immediate shutdown has been requested. */
          transport.shutdownNow(Status.CANCELLED.withDescription("Handshake timeout exceeded"));
          super(context);
          throw new RuntimeException(e);
          }
/*
        }
import io.grpc.InternalLogId;
  private final ServerCallExecutorSupplier executorSupplier;
            }
      final Link link = PerfMark.linkOut();
            final ServerMethodDefinition<ReqT, RespT> methodDef,

      checkForTermination();
  }
      }
import java.util.logging.Level;
        Executor cancelExecutor, ServerStream stream, Context.CancellableContext context, Tag tag) {
        NANOSECONDS.timedWait(lock, timeoutNanos);
            }
    this.decompressorRegistry = builder.decompressorRegistry;
            }
        checkForTermination();
            future.cancel(false);
    }
    channelz.addServer(this);
      // TODO(ejona86): this is not thread-safe :)
          @Override
        channelz.removeServer(this);
    private final Throwable cause;
      ServerCallHandler<ReqT, RespT> callHandler;
          return;
        @Override public void run() {
    this.binlog = builder.binlog;
      }
      // TODO(ejona86): should we update fullMethodName to have the canonical path of the method?
 */

        handshakeTimeoutFuture = new FutureTask<Void>(new Runnable() {
import java.util.concurrent.TimeUnit;
    @Override
import io.grpc.InternalChannelz.SocketStats;
          // Delay of setting cancellationListener to context will fix the issue.
        PerfMark.attachTag(tag);
    private void streamCreatedInternal(
      return listener;

     */
 * you may not use this file except in compliance with the License.
    }
  }
    public void closed(Status status) {}
    private final Executor cancelExecutor;

                                  ServerCallHandler<ReqT, RespT> callHandler) {
import io.perfmark.TaskCloseable;
          try (TaskCloseable ignore =
    public void halfClosed() {
  @Override
          public void runInContext() {
          @Override
      savedServerShutdownCallbackInvoked = serverShutdownCallbackInvoked;
 * Licensed under the Apache License, Version 2.0 (the "License");
    // Only accessed from callExecutor.
            stream.close(Status.fromThrowable(t), new Metadata());
    }
            ServerMethodDefinition<?, ?> method = registry.lookupMethod(methodName);

        } else {
        final Link link = PerfMark.linkOut();
      try (TaskCloseable ignore = PerfMark.traceTask("ServerTransportListener.streamCreated")) {
              new Metadata());
    }
  @GuardedBy("lock") private boolean shutdown;
  }
  public List<ServerServiceDefinition> getServices() {
          final class ServerStreamCancellationListener implements Context.CancellationListener {
          while ((message = producer.next()) != null) {
   * exceptions.
    serverCallTracer.updateBuilder(builder);
          }
      return params.call.newServerStreamListener(callListener);
      // SerializingExecutor before it finishes running.
        if (terminated) {
      // shutdownNow
import io.grpc.Decompressor;

   */
    return Collections.unmodifiableList(fallbackRegistry.getServices());
      }
    private <ReqT, RespT> ServerMethodDefinition<?,?> wrapMethod(ServerStream stream,
import java.util.concurrent.FutureTask;
          @Override
      handshakeTimeoutFuture = null;
    return this;
            }
      final class Closed extends ContextRunnable {
  private final BinaryLog binlog;
      // aborted. Otherwise, we can wait until pending work is done.
      this.stream = stream;
        }
              transport.getScheduledExecutorService());
            try (TaskCloseable ignore = PerfMark.traceTask("ServerCallListener(app).halfClosed")) {
      Preconditions.checkState(this.listener == null, "Listener already set");
          new ArrayList<>(servicesCount);
              stream.getAuthority()));
import io.grpc.ServerCallExecutorSupplier;

        // transports collection can be modified during shutdown(), even if we hold the lock, due
      this.transport = transport;

          ServerStreamListener listener = NOOP_LISTENER;
      this.tag = tag;
            context.cancel(null);
    /** Never returns {@code null}. */
      // Run in serializing executor so jumpListener.setListener() is called before any callbacks
  }
        if (executor != null) {
            PerfMark.linkIn(link);
  }

      }
    @Override
    private void internalClose(Throwable t) {
    this.executorPool = Preconditions.checkNotNull(builder.executorPool, "executorPool");
 *     http://www.apache.org/licenses/LICENSE-2.0

    /**
                // before the timeout is reached.
      final class MethodLookup extends ContextRunnable {
    // multiple shutdownNow invocations, between here and the serverShutdown callback.
            listener = startWrappedCall(methodName, Futures.getDone(future), headers);
  private void checkForTermination() {
    }
import com.google.common.base.Preconditions;
      for (ServerInterceptor interceptor : interceptors) {

      final Link link = PerfMark.linkOut();

      ServerMethodDefinition<?, ?> wMethodDef = binlog == null

    @Override
  @Override
 * Default implementation of {@link io.grpc.Server}, for creation by transports.
          @Override public void run() {}

        public void runInContext() {
        }
              context.cancel(null);
      }
      ServerListenerImpl listener = new ServerListenerImpl();
    public JumpToApplicationThreadServerStreamListener(Executor executor,
        }
        }


import java.util.Collection;
        .add("transportServer", transportServer)

              // client to blow up the server in-memory stats storage by sending large number of
        filter.transportTerminated(attributes);
    }
import io.grpc.Status;
              .withValue(io.grpc.InternalServer.SERVER_CONTEXT_KEY, ServerImpl.this);
          context.addListener(new ServerStreamCancellationListener(), directExecutor());
        }
      }
  private static final ServerStreamListener NOOP_LISTENER = new NoopListener();
  private static final class NoopListener implements ServerStreamListener {
                  stream,
          transport.shutdown();

    private final Context.CancellableContext context;
import static java.util.concurrent.TimeUnit.NANOSECONDS;
  private final InternalChannelz channelz;
        transports.add(transport);
              // names. (https://github.com/grpc/grpc-java/issues/2285)
    return this;
            jumpListener.setListener(NOOP_LISTENER);
  @Override
      // multiple shutdownNow invocations if shutdownNow is called multiple times.
  @GuardedBy("lock") private boolean serverShutdownCallbackInvoked;

      ServerImplBuilder builder,
  @Override
   *
              Status status = statusFromCancelled(context);


      }
import io.perfmark.Link;
import static io.grpc.internal.GrpcUtil.TIMEOUT_KEY;
    return registry.getServices();
      synchronized (lock) {

  public String toString() {
                "startCall() returned a null listener for method " + fullMethodName);
    // Fork from the passed in context so that it does not propagate cancellation, it only
  @Override


          public void runInContext() {

      stli.init();
    shutdown();
              internalClose(t);
import io.grpc.DecompressorRegistry;
            context.cancel(null);
 * <pre><code>public class TcpTransportServerFactory {

    synchronized (lock) {
      synchronized (lock) {
      ServerCallImpl<ReqT, RespT> call;
import com.google.common.util.concurrent.Futures;
        transportServersTerminated = true;
    synchronized (lock) {
      return -1;
          return;
  @VisibleForTesting
                  wrappedExecutor, executor, stream, context, tag);
        final class MessagesAvailable extends ContextRunnable {
            } catch (Throwable t) {
import io.grpc.ServerServiceDefinition;
    synchronized (lock) {

import io.grpc.Context;
        }
              if (DEADLINE_EXCEEDED.getCode().equals(status.getCode())) {
  @Override

   */
          MessagesAvailable() {
      // For cancellations, promptly inform any users of the context that their work should be
  @Override
      }
    // Short-circuiting not strictly necessary, but prevents transports from needing to handle

    @Override
            }
   * @param transportServer transport servers that will create new incoming transports
      }
      ServerTransportListenerImpl stli = new ServerTransportListenerImpl(transport);
              }
      }
  /** Notify of complete shutdown if necessary. */
import java.net.InetSocketAddress;
      final Executor wrappedExecutor;
      for (ServerTransport transport : transportsCopy) {
      for (SocketAddress addr: transportServer.getListenSocketAddresses()) {
    }
  @GuardedBy("lock") private Status shutdownNowStatus;
      if (shutdown) {
import io.grpc.ServerInterceptor;
      // that comes with SerializingExecutor.
      callExecutor.execute(new Closed());
  /**
      } else {
  public List<ServerServiceDefinition> getImmutableServices() {
      if (callListener == null) {
      return registry.getServices();
      }
        ServerCallParameters<WReqT, WRespT> params,
    @VisibleForTesting
  }
    }
          cancelCause = InternalStatus.asRuntimeExceptionWithoutStacktrace(
      final class HandleServerCall extends ContextRunnable {
    synchronized (lock) {
        InternalLogId.allocate("Server", String.valueOf(getListenSocketsIgnoringLifecycle()));
 * }</code></pre>
          stream.close(

        closedInternal(status);
  @GuardedBy("lock") private final Set<ServerTransport> transports = new HashSet<>();
import io.grpc.InternalChannelz;
    public void run() {

    }
import io.grpc.InternalServerInterceptors;
  private static final Logger log = Logger.getLogger(ServerImpl.class.getName());
  /** {@code transportServer} and services encapsulating something similar to a TCP connection. */
        handshakeTimeoutFuture = null;
      transportsCopy = new ArrayList<>(transports);
  private final HandlerRegistry fallbackRegistry;

    synchronized (lock) {
   * @param builder builder with configuration for server
}
  }
          // An extremely short deadline may expire before stream.setListener(jumpListener).
          }
  @Override
  static final class JumpToApplicationThreadServerStreamListener implements ServerStreamListener {
      try (TaskCloseable ignore = PerfMark.traceTask("ServerStreamListener.halfClosed")) {
        ServerMethodDefinition<ReqT, RespT> methodDef, StatsTraceContext statsTraceCtx) {
        wrappedExecutor = new SerializeReentrantCallsDirectExecutor();
        Preconditions.checkNotNull(builder.fallbackRegistry, "fallbackRegistry");
        private <ReqT, RespT> ServerCallParameters<ReqT, RespT> maySwitchExecutor(

      for (ServerTransportFilter filter : transportFilters) {
        }
        }
        this.callHandler = callHandler;
        Metadata headers, StatsTraceContext statsTraceCtx) {
  private final class ServerListenerImpl implements ServerListener {
import io.grpc.BinaryLog;

   * @throws IOException if unable to bind

        final ServerStream stream, final String methodName, final Metadata headers, final Tag tag) {
    private final ServerTransport transport;


      return this;
        return this;
        // is not serializing.
                // This should rarely get run, since the client will likely cancel the stream

      }
      }
              jumpListener.setListener(NOOP_LISTENER);
import static com.google.common.base.Preconditions.checkNotNull;
      return getListenSocketsIgnoringLifecycle();
      }
    SettableFuture<ServerStats> ret = SettableFuture.create();
      }
      try (TaskCloseable ignore = PerfMark.traceTask("ServerStreamListener.closed")) {
      Status shutdownNowStatusCopy;
 * Unless required by applicable law or agreed to in writing, software
   * Remove transport service from accounting collection and notify of complete shutdown if
    }
        handshakeTimeoutFuture = transport.getScheduledExecutorService()
          ServerCallParameters<?, ?> callParams;
  }
      this.context = context;
      stream.setListener(jumpListener);
     * Like {@link ServerCall#close(Status, Metadata)}, but thread-safe for internal use.
        lock.notifyAll();
    }
import static com.google.common.base.Preconditions.checkState;
              .serverFilterContext(rootContext)
              return;
    this.registry = Preconditions.checkNotNull(builder.registryBuilder.build(), "registryBuilder");
          if (executorSupplier != null) {

      // This is a performance optimization that avoids the synchronization and queuing overhead
        throw new NullPointerException(

  }
import java.util.concurrent.Future;
    synchronized (lock) {
      this.context = context;
  public ServerImpl start() throws IOException {
    }

          return ((InetSocketAddress) addr).getPort();
import io.perfmark.Tag;
              Deadline.after(timeoutNanos, NANOSECONDS, ticker),
  }
    // inherits values.
  private final long handshakeTimeoutMillis;
      return terminated;
      transportClosed(transport);
      transportServer.start(listener);
      this.listener = listener;
            PerfMark.attachTag(tag);
    if (fallbackServices.isEmpty()) {
    return ret;
          }
        public void runInContext() {
      wrappedExecutor.execute(new HandleServerCall());
  public List<SocketAddress> getListenSockets() {
            wrapMethod = wrapMethod(stream, method, statsTraceCtx);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    List<InternalInstrumented<SocketStats>> stats = transportServer.getListenSocketStatsList();
    this.compressorRegistry = builder.compressorRegistry;
        Metadata headers) {
        }
        Closed() {
    this.channelz = builder.channelz;
        PerfMark.attachTag(tag);
    if (savedServerShutdownCallbackInvoked) {
      InputStream message;
  }
    if (stats != null ) {
    this.interceptors =
    @Override
   * necessary.
package io.grpc.internal;

        // to reentrancy.
 *
      if (handshakeTimeoutFuture != null) {
          }
            try (TaskCloseable ignore =
        final class OnReady extends ContextRunnable {
          try {
        cancelExecutor.execute(new ContextCloser(context, cancelCause));
    this.serverCallTracer = builder.callTracerFactory.create();
    synchronized (lock) {
  @VisibleForTesting
  }
      handshakeTimeoutFuture.cancel(false);
        PerfMark.attachTag(tag);
              internalClose(t);
      context.cancel(cause);
    public void closed(final Status status) {

  }
        throw new IllegalStateException("listener unset");
            try (TaskCloseable ignore = PerfMark.traceTask("ServerCallListener(app).onReady")) {
      }
          = new JumpToApplicationThreadServerStreamListener(
      Context rootContext) {
   * @return {@code this} object
  @Override
  public ListenableFuture<ServerStats> getStats() {

    synchronized (lock) {
    }
  public boolean isTerminated() {
    void setListener(ServerStreamListener listener) {
   * Construct a server.
    this.transportServer = Preconditions.checkNotNull(transportServer, "transportServer");
        final Link link = PerfMark.linkOut();
        callExecutor.execute(new OnReady());

      }
    }
                   PerfMark.traceTask("ServerTransportListener$MethodLookup.startCall")) {
    @Override
          }
public final class ServerImpl extends io.grpc.Server implements InternalInstrumented<ServerStats> {

    }
import io.grpc.ServerCall;
import io.grpc.Metadata;
                  String.format("Can't find decompressor for %s", encoding)),
              PerfMark.attachTag(tag);
    this.fallbackRegistry =
            throw t;
import static io.grpc.internal.GrpcUtil.MESSAGE_ENCODING_KEY;
          ServerMethodDefinition<?, ?> wrapMethod;
            if (switchingExecutor != null) {
    this.executorSupplier = builder.executorSupplier;
            runInternal();
  /** Service encapsulating something similar to an accept() socket. */
    private final ServerStream stream;
import static io.grpc.Contexts.statusFromCancelled;
        final class HalfClosed extends ContextRunnable {

  static final class ContextCloser implements Runnable {
                  tag);
          statsTraceCtx
        private void runInternal() {
          }
      }
import io.grpc.ServerCallHandler;
      transportServer.shutdown();
        .toString();
        PerfMark.attachTag(tag);
    private ServerStreamListener getListener() {
    }
        }
          transport.shutdownNow(shutdownNowStatusCopy);
import io.grpc.Attributes;
                  methodDef.getMethodDescriptor(),
          ? interceptedDef : binlog.wrapMethodDefinition(interceptedDef);
        return this;
 *   }
              message.close();
      shutdown = true;
            } catch (Throwable t) {
   */
      if (executorSupplier != null || executor != directExecutor()) {
import java.io.InputStream;
 *
 */
          try {
    ServerTransportListenerImpl(ServerTransport transport) {
      }
      ArrayList<ServerTransport> copiedTransports;
import io.grpc.InternalChannelz.ServerStats;
      long timeoutNanos = unit.toNanos(timeout);
          super(context);
    public void halfClosed() {}

  private final InternalLogId logId;
        if (serverShutdownCallbackInvoked) {
          }
      }
      wrappedExecutor.execute(new MethodLookup());
  // creations.
    }
      }
      while (!terminated && (timeoutNanos = endTimeNanos - System.nanoTime()) > 0) {
      if (handshakeTimeoutMillis != Long.MAX_VALUE) {
      checkState(!shutdown, "Shutting down");
    }
      List<ServerServiceDefinition> registryServices = registry.getServices();
    }
      return Collections.unmodifiableList(transportServer.getListenSocketAddresses());
   * Bind and start the server.
  public void awaitTermination() throws InterruptedException {
    @Override
   * @param transport service to remove

        shutdownNowStatusCopy = shutdownNowStatus;
          baseContext.withDeadline(
    public void onReady() {}
      return attributes;
          }
  /**
          try (TaskCloseable ignore = PerfMark.traceTask("ServerCallListener(app).closed")) {
      final SettableFuture<ServerCallParameters<?,?>> future = SettableFuture.create();
    Status nowStatus = Status.UNAVAILABLE.withDescription("Server shutdownNow invoked");
        @Override
      ServerMethodDefinition<ReqT, RespT> interceptedDef = methodDef.withServerCallHandler(handler);
                  headers,
  private Executor executor;
              // TODO(zhangkun83): this error may be recorded by the tracer, and if it's kept in
    this.ticker = checkNotNull(builder.ticker, "ticker");

        }
import java.util.ArrayList;
      // Then HandleServerCall() and callbacks would switch to the executorSupplier executor.
    @Override
   *
  private final ServerInterceptor[] interceptors;
    }
            "Filter %s returned null", filter);
      return terminated;
import com.google.errorprone.annotations.concurrent.GuardedBy;
  public boolean isShutdown() {
      shutdownTransportServers = started;
          try (TaskCloseable ignore =
          }
 *
      }
    }

        // Noop, to avoid triggering Thread creation in InProcessServer
   *
    private final class ServerCallParameters<ReqT, RespT> {
        }
  }
import io.grpc.InternalInstrumented;
                  decompressorRegistry,
      checkState(!terminated, "Already terminated");
import java.net.SocketAddress;
      try (TaskCloseable ignore = PerfMark.traceTask("ServerStreamListener.messagesAvailable")) {


  private final Deadline.Ticker ticker;
     * This call MUST be serialized on callExecutor to avoid races.
        }
    }
  }
import com.google.common.base.MoreObjects;
  public InternalLogId getLogId() {
      // Have to call shutdownNow, because serverShutdown callback only called shutdown, not

            future.set(callParams);
            }
  }
          throw new AssertionError("Server already terminated");
      class TransportShutdownNow implements Runnable {
import java.io.IOException;
    }

      Preconditions.checkNotNull(listener, "listener must not be null");
    }
        wrappedExecutor = new SerializingExecutor(executor);
        }, null);
      if (timeoutNanos == null) {
  }
  @GuardedBy("lock") private boolean started;


              Status.CANCELLED.withDescription("RPC cancelled"), null);
        }
            throw new IllegalStateException(ex);
  private final CallTracer serverCallTracer;
        transportServersTerminated = true;
 * limitations under the License.
        new ArrayList<>(builder.transportFilters));
 *       String configuration) {

            PerfMark.attachTag(tag);
        String encoding = headers.get(MESSAGE_ENCODING_KEY);
        transport.shutdownNow(nowStatus);
            if (method == null) {
import static com.google.common.util.concurrent.MoreExecutors.directExecutor;
        Throwable cancelCause = status.getCause();
        PerfMark.attachTag(tag);
      channelz.addServerSocket(ServerImpl.this, transport);
              methodDef.getMethodDescriptor(), // notify with original method descriptor

              Status.UNIMPLEMENTED.withDescription(
  @Override

      if (listener == null) {
      Long timeoutNanos = headers.get(TIMEOUT_KEY);
    List<ServerServiceDefinition> fallbackServices = fallbackRegistry.getServices();
  }
      this.callExecutor = executor;
              throw t;
      public ServerCallParameters(ServerCallImpl<ReqT, RespT> call,
    @Override

    public Attributes transportReady(Attributes attributes) {
                   PerfMark.traceTask("ServerTransportListener$HandleServerCall.startCall")) {
            }
  /**
      checkState(!started, "Already started");
    synchronized (lock) {
        return baseContext.withCancellation();

        @Override
                stream.cancel(status);
 * server stops servicing new requests and waits for all connections to terminate.
        } catch (IOException e) {
        throw new AssertionError("Transport already removed");
 *
import io.grpc.HandlerRegistry;
  private void transportClosed(ServerTransport transport) {
    this.transportFilters = Collections.unmodifiableList(
      checkState(started, "Not started");
          final ServerCallImpl<ReqT, RespT> call = new ServerCallImpl<>(
  @Override
        private void runInternal() {

      return stli;
        checkForTermination();
          stream.setListener(NOOP_LISTENER);
              method = fallbackRegistry.lookupMethod(methodName, stream.getAuthority());
      }
    public void messagesAvailable(MessageProducer producer) {
    }
      synchronized (lock) {
      channelz.removeServerSocket(ServerImpl.this, transport);
      }
            super(context);
/**
            runInternal();
      started = true;
              params.callHandler.startCall(params.call, headers);

  private List<SocketAddress> getListenSocketsIgnoringLifecycle() {
import com.google.common.util.concurrent.SettableFuture;
        String fullMethodName,
        handler = InternalServerInterceptors.interceptCallHandlerCreate(interceptor, handler);
      List<ServerServiceDefinition> services =
    private Context.CancellableContext createContext(
    public ServerTransportListener transportCreated(ServerTransport transport) {
  /** Executor for application processing. Safe to read after {@link #start()}. */
            PerfMark.linkIn(link);
  @GuardedBy("lock") private boolean transportServersTerminated;

  /** {@code true} if ServerListenerImpl.serverShutdown() was called. */

  @Override
        if (cancelCause == null) {
              throw t;
      // Otherwise, they all run on the default executor.
      statsTraceCtx.serverCallStarted(
    }
          stream.statsTraceContext(), "statsTraceCtx not present from stream");
        // Since status was not OK we know that the call did not complete and got cancelled. To
import java.util.logging.Logger;
                  compressorRegistry,
      int servicesCount = registryServices.size() + fallbackServices.size();
      }
    private Future<?> handshakeTimeoutFuture;
  }
      // MethodLookup() runs on the default executor.

      Tag tag = PerfMark.createTag(methodName, stream.streamId());
      checkState(started, "Not started");
      while ((message = producer.next()) != null) {
      if (!shutdownTransportServers) {
  public ServerImpl shutdown() {
              throw t;
            }

      // queued before any callbacks are queued at serializing executor.

      try (TaskCloseable ignore = PerfMark.traceTask("ServerStreamListener.onReady")) {
  // This is iterated on a per-call basis.  Use an array instead of a Collection to avoid iterator
              PerfMark.linkIn(link);
    }
        HandleServerCall() {
    return MoreObjects.toStringHelper(this)
  public boolean awaitTermination(long timeout, TimeUnit unit) throws InterruptedException {
    }
   * Dispatches callbacks onto an application-provided executor and correctly propagates
    }
    ret.set(builder.build());
        streamCreatedInternal(stream, methodName, headers, tag);
        try {
    boolean savedServerShutdownCallbackInvoked;
      for (ServerTransportFilter filter : transportFilters) {

      services.addAll(registryServices);

    }
        if (decompressor == null) {
    private final Tag tag;
  @GuardedBy("lock") private boolean terminated;


              PerfMark.linkIn(link);
    public void serverShutdown() {
    this.logId =
        lock.wait();
      return context;
      return shutdown;
            @Override

  private final List<ServerTransportFilter> transportFilters;
import java.util.Set;
            stream.close(Status.fromThrowable(ex), new Metadata());


    }
    }
        final Link link = PerfMark.linkOut();

    private Attributes attributes;
    }
            getListener().closed(status);
 *     return new ServerImpl(executor, registry, new TcpTransportServer(configuration));

    @Override
    private final Context.CancellableContext context;

              getListener().onReady();
        builder.interceptors.toArray(new ServerInterceptor[builder.interceptors.size()]);
      // Start and wait for any ports to actually be bound.
  }
          super(context);
        .add("logId", logId.getId())
      long endTimeNanos = System.nanoTime() + timeoutNanos;
      }
      }
      final JumpToApplicationThreadServerStreamListener jumpListener
      }
import java.util.Collections;
    public void onReady() {
    public void streamCreated(ServerStream stream, String methodName, Metadata headers) {
    this.rootContext = Preconditions.checkNotNull(rootContext, "rootContext").fork();
      if (shutdown && transports.isEmpty() && transportServersTerminated) {
    public void init() {
        }
      for (ServerTransport transport : copiedTransports) {
    synchronized (lock) {
import io.grpc.CompressorRegistry;
        // failed status has an exception we will create one here if needed.
   * @throws IllegalStateException if already started
              PerfMark.attachTag(tag);
      }
            super(context);
        Decompressor decompressor = decompressorRegistry.lookupDecompressor(encoding);
  private final Context rootContext;

  }
    @Override
      return Collections.unmodifiableList(services);
      final Context.CancellableContext context = createContext(headers, statsTraceCtx);

    if (shutdownTransportServers) {
  }
  private final ObjectPool<? extends Executor> executorPool;
      }
              PerfMark.linkIn(link);
  }
  public List<ServerServiceDefinition> getMutableServices() {
    }
          if (future.isCancelled()) {
      // Short-circuiting not strictly necessary, but prevents transports from needing to handle
              stream.close(status, new Metadata());
                  serverCallTracer,
  @Override
    Collection<ServerTransport> transportsCopy;
 * <p>Expected usage (by a theoretical TCP transport):
              // memory as a map whose key is the method name, this would allow a misbehaving
        serverShutdownCallbackInvoked = true;
   */
          }
      this.cause = cause;
          message.close();
        public void runInContext() {

          return new ServerCallParameters<>(call, methodDef.getServerCallHandler());
        @Override
   * @param rootContext context that callbacks for new RPCs should be derived from
              PerfMark.attachTag(tag);
        }
    /**
            .schedule(new TransportShutdownNow(), handshakeTimeoutMillis, TimeUnit.MILLISECONDS);
 * Copyright 2014 The gRPC Authors
  @Override
        callExecutor.execute(new MessagesAvailable());
        this.call = call;
        // reflect this on the context we need to close it with a cause exception. Since not every
    }

            PerfMark.linkIn(link);
        stream.setDecompressor(decompressor);
  private final class ServerTransportListenerImpl implements ServerTransportListener {
 * <p>Starting the server starts the underlying transport for servicing requests. Stopping the
          }
    private final Executor callExecutor;
      shutdownNowStatus = nowStatus;
  /**
    private ServerStreamListener listener;
        copiedTransports = new ArrayList<>(transports);
