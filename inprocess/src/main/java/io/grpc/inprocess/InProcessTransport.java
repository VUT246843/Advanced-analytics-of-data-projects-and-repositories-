          }
  @Override
          if (closed) {
        syncContext.drain();

    this.clientMaxInboundMetadataSize = maxInboundMetadataSize;
 * See the License for the specific language governing permissions and
      public Attributes getAttributes() {
                String.format(
          }
        return true;
import io.grpc.internal.StreamListener;
      // All callbacks must run in syncContext to avoid possibility of deadlock in direct executors
            serverReceiveQueue.add(producer);
  }
      GrpcUtil.getFlag("GRPC_EXPERIMENTAL_SUPPORT_TRACING_MESSAGE_SIZES", false);
  }
      @Override
          statsTraceCtx.streamClosed(status);
          new ArrayDeque<>();
      @Override


 *
    }
          serverRequested += numMessages;
 *     http://www.apache.org/licenses/LICENSE-2.0
      public void setMessageCompression(boolean enable) {
      }
    private final InProcessServerStream serverStream;
            clientStream.statsTraceCtx.streamClosed(clientStatus);
        }
        @Override
      public void close(Status status, Metadata trailers) {
 * limitations under the License.
    StatsTraceContext statsTraceContext =
        // Other transports would compute a status with:
        boolean onReady = serverStream.clientRequested(numMessages);
        }
import com.google.common.base.MoreObjects;
    // different, but it's "sane."
  public synchronized Runnable start(ManagedClientTransport.Listener listener) {
import java.util.concurrent.TimeUnit;
    }
            syncContext.executeLater(() -> serverStreamListener.messagesAvailable(producer));
          closed = true;
        StatsTraceContext.newClientContext(tracers, getAttributes(), headers);
    }
          syncContext.drain();
      streamsCopy = new ArrayList<>(streams);
          }
      }

  private synchronized void notifyShutdown(Status s) {
            inUseState.updateObjectInUse(InProcessTransport.InProcessStream.this, true);
      }
            }
        return serverRequested > 0;
        }
      @Override
    return ret;
      @Override
  public String toString() {
        String authority , StatsTraceContext statsTraceContext) {
      private int clientRequested;
          }
          CallOptions callOptions, StatsTraceContext statsTraceContext) {
  @Override
    }
      // This method is the only reason we have to synchronize field accesses.
        synchronized (this) {
  private static final Logger log = Logger.getLogger(InProcessTransport.class.getName());

      // All callbacks must run in syncContext to avoid possibility of deadlock in direct executors
          synchronized (InProcessTransport.this) {
   * If includeCauseWithStatus is true, cause is also included.
        syncContext.drain();

          clientRequested += numMessages;

                clientStreamListener.closed(notifyStatus, RpcProgress.PROCESSED, notifyTrailers));
      public void halfClose() {
        streamClosed();
            // messageLength should be same at receiver's end as no actual wire is involved.
      }
              () ->
        return serverStreamAttributes;
      public void writeHeaders(Metadata headers, boolean flush) {
      }
import io.grpc.Status;
              }
                    "Response header metadata larger than %d: %d",
    headers.put(GrpcUtil.USER_AGENT_KEY, userAgent);
  private final String userAgent;
      @GuardedBy("this")
          if (shutdown) {
        return failedClientStream(statsTraceContext, status);
      executor.execute(new Runnable() {
        if (closed) {
              syncContext.executeLater(() -> serverStreamListener.onReady());
  @Override
      @GuardedBy("this")
        .set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, address)

              byte[] payload = ByteStreams.toByteArray(message);
        .build();
      @GuardedBy("this")
            Metadata notifyTrailers = this.clientNotifyTrailers;
        // ClientCalls.blockingUnaryCall), which may race with clientStream.serverClosed as both are
          if (closed) {
      this.method = checkNotNull(method, "method");
import java.io.ByteArrayInputStream;
        boolean justRemovedAnElement = streams.remove(this);
          }
          listener.closed(status, RpcProgress.PROCESSED, new Metadata());
      return new Runnable() {
                "Request metadata larger than %d: %d",
       * Client requested more messages.
            } else if (message instanceof KnownLength || message instanceof ByteArrayInputStream) {
            return;
    private final CallOptions callOptions;
      InputStream messageToReturn = message;
    this.clientTransportListener = listener;
        internalCancel(serverListenerStatus, serverTracerStatus);
      public void writeMessage(InputStream message) {
    clientTransportListener.transportShutdown(s, SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
        syncContext.drain();
import java.util.ArrayDeque;
      final Status localShutdownStatus = shutdownStatus;
    private final InProcessClientStream clientStream;
      /**

          new ArrayDeque<>();
          return;
      }
      int metadataSize = metadataSize(headers);
    size = Math.min(size, Integer.MAX_VALUE);
      private boolean closed;

      serverTransportListener.transportTerminated();
      private void clientCancelled(Status status) {
    private SingleMessageProducer(InputStream message) {
    // Can be called multiple times: once for ManagedClientTransport, once for ServerTransport.
          clientStream.statsTraceCtx.streamClosed(clientStatus);
        // calling internalCancel().
      public synchronized boolean isReady() {
        }
        boolean previouslyReady;
          return false;
      shutdownStatus = Status.UNAVAILABLE.withDescription("Could not find server: " + address);
        syncContext.drain();
    this.assumedMessageSize = assumedMessageSize;
                () -> clientStreamListener.closed(clientStatus, RpcProgress.PROCESSED, trailers));
            syncContext.executeLater(

      @Override
                    metadataSize));
        }
            clientStream.statsTraceCtx.streamClosed(clientNotifyStatus);
      @Override
      return failedClientStream(statsTraceContext, shutdownStatus);

          statsTraceCtx.clientOutboundHeaders();

    }
import io.grpc.SecurityLevel;
            return false;
            } else {
import io.grpc.internal.ClientStream;
        if (clientMaxInboundMetadataSize != Integer.MAX_VALUE) {
      private Status clientNotifyStatus;
            clientReceiveQueue.add(producer);
        Status status = Status.RESOURCE_EXHAUSTED.withDescription(
        // clientStream.serverClosed must happen before clientStreamListener.closed, otherwise
            serverRequested--;
      public void setMessageCompression(boolean enable) {}
      }
        syncContext.drain();
          StreamListener.MessageProducer producer;
      public void setCompressor(Compressor compressor) {}
import io.grpc.Compressor;
    if (shutdown) {
              InputStream oldMessage = message;
            trailers = new Metadata();
      }
      private boolean closed;
        .toString();
    @Override
        headers.put(TIMEOUT_KEY, deadline.timeRemaining(TimeUnit.NANOSECONDS));
   * <p>For InProcess transport to behave in the same way as the other transports,
      }

            // notifying the server of the failure.

      @GuardedBy("this")

import io.grpc.Deadline;
            }

        streamClosed();
          if (closed) {
          } else {

          if (clientReceiveQueue.isEmpty() && clientNotifyStatus != null) {
            notifyTerminated();

      @Override
        public void uncaughtException(Thread t, Throwable e) {
          syncContext.executeLater(
  private final long assumedMessageSize;
      @Override
    }
      final StatsTraceContext statsTraceCtx;
        return statsTraceCtx;
      public synchronized boolean isReady() {
      public void setDeadline(Deadline deadline) {
          if (GrpcUtil.shouldBeCountedForInUse(callOptions)) {
              oldMessage.close();
        public void run() {
        Status clientStatus = cleanStatus(status, includeCauseWithStatus);
            while ((message = producer.next()) != null) {
          if (serverRequested > 0) {
  }
import io.grpc.internal.ManagedClientTransport;
import javax.annotation.Nullable;
import io.grpc.InternalChannelz.SocketStats;
    return (int) size;
    logId = InternalLogId.allocate(getClass(), address.toString());

  }
          StreamListener.MessageProducer producer = new SingleMessageProducer(message);
  // The size is assumed from the sender's side.


      public void setListener(ServerStreamListener serverStreamListener) {
          if (closed) {


      @Override
      size += 32 + serialized[i].length + serialized[i + 1].length;
            return;
          new SynchronizationContext(uncaughtExceptionHandler);
import java.util.List;
            clientStream.statsTraceCtx.inboundUncompressedSize(messageLength);
        synchronized (this) {
                    clientMaxInboundMetadataSize,
    private InProcessStream(
        @Override

import io.grpc.internal.StatsTraceContext;
import static io.grpc.internal.GrpcUtil.TIMEOUT_KEY;
      public void writeMessage(InputStream message) {
            notifyClientClose(failedStatus, new Metadata());
        .add("logId", logId.getId())
        }
      // Must be thread-safe for shutdownNow()
        synchronized (this) {
            Status serverStatus = Status.CANCELLED.withDescription("Client cancelled the RPC");
      public void flush() {}
            clientRequested--;
  @Override

  @GuardedBy("this")
    public InputStream next() {
          }
        .set(Grpc.TRANSPORT_ATTR_LOCAL_ADDR, address)
            // messageLength should be same at receiver's end as no actual wire is involved.
       * Client requested more messages.
    }
        syncContext.drain();
import io.grpc.SynchronizationContext;
            return false;
    }
                metadataSize));
            statsTraceCtx.outboundWireSize(messageLength);
      return null;
          }
    Status clientStatus = Status
      serverStreamTracerFactories = server.getStreamTracerFactories();
  private ManagedClientTransport.Listener clientTransportListener;
  }
  @CheckReturnValue
          // Go ahead and throw in the status description's length, since that could be very long.
          }
          }
      public void setOnReadyThreshold(int numBytes) {
        @Override

    }
          }
    }
      @Override
      }
      @Override
      this.message = message;

          nowReady = serverRequested > 0;
 * Unless required by applicable law or agreed to in writing, software
          }
      // Must be semi-initialized; past this point, can begin receiving requests
import io.grpc.MethodDescriptor;
            syncContext.executeLater(() -> serverStreamListener.messagesAvailable(producer));
  @Override
      InProcessServerStream(MethodDescriptor<?, ?> method, Metadata headers) {
import io.grpc.Metadata;
import java.util.Locale;
        if (onReady) {
      public void setAuthority(String string) {

        statsTraceCtx = statsTraceContext;
      }
      @GuardedBy("this")
        //   GrpcUtil.httpStatusToGrpcStatus(431 /* Request Header Fields Too Large */);
          syncContext.executeLater(() -> clientStreamListener.headersRead(headers));
 * Licensed under the Apache License, Version 2.0 (the "License");

            syncContext.executeLater(() ->
        if (clientMaxInboundMetadataSize != Integer.MAX_VALUE) {
      @Override
      }
import java.util.ArrayList;
  }
import io.grpc.internal.ServerTransportListener;
        if (!internalCancel(Status.CANCELLED.withDescription("server cancelled stream"))) {
  }
    if (includeCauseWithStatus) {
      @Override
  }
      @Override
      @GuardedBy("this")
  private final boolean includeCauseWithStatus;
        }

          new IdentityHashMap<InProcessStream, Boolean>());

      }
      public void optimizeForDirectExecutor() {}
          try {

        .build();
          serverTransportListener.streamCreated(serverStream, method.getFullMethodName(), headers);
              try {

            }
      }

      return;
            return;
    clientTransportListener.transportTerminated();
import io.grpc.internal.ClientStreamListener;
  }
        }
        long messageLength = 0;
    if (shutdownStatus != null) {
      private void notifyClientClose(Status status, Metadata trailers) {
        public void run() {
        boolean previouslyReady;
                message.close();
      @Override
        boolean nowReady;
      }
      @Override
        }
  private synchronized void notifyTerminated() {
        }
  private ClientStream failedClientStream(
       *
        }
  }
    }
          }
   */
    }
import io.grpc.ClientStreamTracer;
            statsTraceCtx.outboundUncompressedSize(messageLength);

      private synchronized void setListener(ServerStreamListener listener) {
    if (shutdown) {

          Status serverListenerStatus, Status serverTracerStatus) {
import io.grpc.internal.InUseStateAggregator;
      final StatsTraceContext statsTraceCtx, final Status status) {
        clientStream.setListener(serverStreamListener);
          synchronized (this) {
      // This method is the only reason we have to synchronize field accesses.
            // Override the status for the client, but not the server. Transports do not guarantee
    // Calculate based on SETTINGS_MAX_HEADER_LIST_SIZE in RFC 7540 §6.5.2. We could use something
        @Override
      @Override
          callback.onFailure(shutdownStatus);
  @Override
import com.google.common.io.ByteStreams;
            syncContext.executeLater(() -> serverStreamListener.halfClosed());
            }
    notifyShutdown(reason);
        headers.discardAll(TIMEOUT_KEY);
            clientStream.serverClosed(serverStatus, serverStatus);
            serverStreamTracerFactories, method.getFullMethodName(), headers);
  private int serverMaxInboundMetadataSize;
            }
        syncContext.drain();
          }
            // Status, which may need to be updated if statuscodes.md is updated.
      return;
            status = Status.RESOURCE_EXHAUSTED.withDescription(

    private final MethodDescriptor<?, ?> method;
      private Metadata clientNotifyTrailers;
        syncContext.drain();
          while (clientRequested > 0 && !clientReceiveQueue.isEmpty()) {

          }
    shutdown(Status.UNAVAILABLE.withDescription("InProcessTransport shutdown by the server-side"));
          inUseState.updateObjectInUse(this, false);
import com.google.errorprone.annotations.CheckReturnValue;
       */
import io.grpc.internal.InsightBuilder;
      @GuardedBy("this")

    ret.set(null);
      }
        syncContext.drain();
import java.util.IdentityHashMap;
            clientStream.statsTraceCtx.clientInboundTrailers(trailers);
        // in-process. We go ahead and make a Status, which may need to be updated if
        return true;


      public String getAuthority() {
        this.callOptions = callOptions;
  private List<ServerStreamTracer.Factory> serverStreamTracerFactories;
      MethodDescriptor<?, ?> method, Metadata headers, CallOptions callOptions,
            notifyTerminated();
                    metadataSize));
              messageLength = assumedMessageSize;
                message.close();
      }
        if (closed) {

      @Override
        // statuscodes.md is updated.
          while (serverRequested > 0 && !serverReceiveQueue.isEmpty()) {

        if (!internalCancel(serverStatus, serverStatus)) {
      final Status shutdownStatus = this.shutdownStatus;
  private boolean shutdown;
  private final String authority;
@ThreadSafe

      }
      @Override

    for (InProcessStream stream : streamsCopy) {
  private ObjectPool<ScheduledExecutorService> serverSchedulerPool;
import static com.google.common.base.Preconditions.checkNotNull;
import io.grpc.KnownLength;

      @Override public Attributes getAttributes() {
      serverScheduler = serverSchedulerPool.getObject();

  private final SocketAddress address;

      }
      serverTransportListener = server.register(this);
          if (isEnabledSupportTracingMessageSizes) {
import java.util.Set;
        boolean onReady = clientStream.serverRequested(numMessages);
      if (metadataSize > serverMaxInboundMetadataSize) {
 * You may obtain a copy of the License at

        clientStreamListener = listener;
        // clientStreamListener.closed can trigger clientStream.cancel (see code in
      };
              InputStream oldMessage = message;
          syncContext.executeLater(() -> serverStreamListener.closed(serverListenerStatus));
          int metadataSize = metadataSize(trailers) + statusSize;
          if (e instanceof Error) {
       *
      });
  @GuardedBy("this")
            Status notifyStatus = this.clientNotifyStatus;
      this.headers = checkNotNull(headers, "headers");

        statsTraceCtx = StatsTraceContext.newServerContext(
  public Attributes getAttributes() {
          new SynchronizationContext(uncaughtExceptionHandler);
  private Attributes serverStreamAttributes;
            if (assumedMessageSize != -1) {
        .set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, address)
            if (!closed) {

  private static int metadataSize(Metadata metadata) {
      @Override
            closed = true;
    }
import com.google.common.util.concurrent.ListenableFuture;

    Attributes serverTransportAttrs = Attributes.newBuilder()
      public void setDecompressorRegistry(DecompressorRegistry decompressorRegistry) {}
    attributes = clientTransportListener.filterTransport(attributes);

          statsTraceCtx.outboundMessageSent(outboundSeqNo, -1, -1);
        }
        .clientStream;
    return serverScheduler;
        }
import java.net.SocketAddress;
        return !previouslyReady && nowReady;
            closed = true;
          closed = true;
    if (serverTransportListener != null) {
          while ((producer = serverReceiveQueue.poll()) != null) {

        if (streams.isEmpty() && justRemovedAnElement) {
import io.grpc.internal.NoopClientStream;

      message = null;
          }
          }
      @Override

      synchronized (InProcessTransport.this) {
    if (status == null) {
      @GuardedBy("this")
      // Only is intended to prevent double-close when server closes.
      return 0;
        }

      }
          throw new RuntimeException(e);
            return false;

      }
import java.io.InputStream;
              oldMessage.close();
            notifyShutdown(localShutdownStatus);
        InProcessStream.this.authority = string;
        synchronized (this) {
final class InProcessTransport implements ServerTransport, ConnectionClientTransport {
            } else {
      clientStatus = clientStatus.withCause(status.getCause());
    synchronized (this) {
   * For easier debugging, the status may be optionally included.
          } else {
        }

        return !previouslyReady && nowReady;
      /** clientStream.serverClosed() must be called before this method. */
                    "Response header metadata larger than %d: %d",
      return messageToReturn;
      }
          clientTransportListener.transportInUse(false);
      serverScheduler = serverSchedulerPool.returnObject(serverScheduler);
        }
            } else if (message instanceof KnownLength || message instanceof ByteArrayInputStream) {
          }
import io.grpc.internal.SimpleDisconnectError;

    serverStreamAttributes = serverTransportListener.transportReady(serverTransportAttrs);
import com.google.common.util.concurrent.SettableFuture;
      @GuardedBy("this")
      @Override
            // Status, which may need to be updated if statuscodes.md is updated.
      }

          statsTraceCtx.outboundMessage(outboundSeqNo);
            throw new Error(e);
    checkNotNull(eagAttrs, "eagAttrs");
          StreamListener.MessageProducer producer = new SingleMessageProducer(message);
        .set(GrpcAttributes.ATTR_CLIENT_EAG_ATTRS, eagAttrs)
          statsTraceCtx.outboundMessageSent(outboundSeqNo, -1, -1);
    }

              messageLength = message.available();
            serverStream.statsTraceCtx.inboundUncompressedSize(messageLength);
    long size = 0;
      @Override
        clientStream.serverClosed(status, status);
            InputStream message;
          return false;


          callback.onSuccess(0);
            return;
      return;
    }

}

      ClientStreamTracer[] tracers) {
      private ServerStreamListener serverStreamListener;
      }
  private ServerTransportListener serverTransportListener;
            syncContext.executeLater(() -> serverStreamListener.halfClosed());
    private InputStream message;
        return InProcessStream.this.authority;
              messageLength = payload.length;

                    clientMaxInboundMetadataSize,
      @Override
    byte[][] serialized = InternalMetadata.serialize(metadata);
      if (terminated) {
  @GuardedBy("this")
import java.util.logging.Level;

        streamClosed();
    return clientStatus;
      private void serverClosed(Status serverListenerStatus, Status serverTracerStatus) {
      @Override
      private boolean internalCancel(Status clientStatus) {
          serverStream.statsTraceCtx.inboundMessage(outboundSeqNo);
    if (serverTransportListener == null) {
    } else {
    private class InProcessServerStream implements ServerStream {
      private int outboundSeqNo;
            clientRequested--;
/*
  private Thread.UncaughtExceptionHandler uncaughtExceptionHandler =
      @Override
import io.grpc.internal.ConnectionClientTransport;
  }
  @Override
        // noop
      @Override
      }
            // Other transports provide very little information in this case. We go ahead and make a
    SettableFuture<SocketStats> ret = SettableFuture.create();

            statsTraceCtx.outboundWireSize(messageLength);
          previouslyReady = serverRequested > 0;

          }
 *
      @Override
            if (!closed) {
      public void setDecompressor(Decompressor decompressor) {}
  }

                serverMaxInboundMetadataSize,

        }
          clientStream.statsTraceCtx.clientInboundHeaders(headers);
          if (closed) {
            return false;

      public void flush() {}
      }
      @Override
                String.format(
  public InProcessTransport(SocketAddress address, int maxInboundMetadataSize, String authority,
          } else {
    }
      };
    private class InProcessClientStream implements ClientStream {
          if (metadataSize > clientMaxInboundMetadataSize) {
              } catch (Throwable t) {

import io.grpc.internal.GrpcAttributes;
        }
  private ScheduledExecutorService serverScheduler;
          }

  public synchronized void ping(final PingCallback callback, Executor executor) {
    clientTransportListener.transportReady();
        serverStream.setListener(listener);
  private final Set<InProcessStream> streams = Collections.newSetFromMap(
                    Locale.US,
    return MoreObjects.toStringHelper(this)
              }
              message = new ByteArrayInputStream(payload);
          if (closed) {
                Locale.US,
        }
            serverRequested--;
          outboundSeqNo++;
      private synchronized void setListener(ClientStreamListener listener) {
  public InternalLogId getLogId() {
    return null;
      public void setMaxInboundMessageSize(int maxSize) {}
      executor.execute(new Runnable() {
      private final SynchronizationContext syncContext =
            StreamListener.MessageProducer producer = serverReceiveQueue.poll();
          StreamListener.MessageProducer producer;
            throw new RuntimeException("Error processing the message length", e);
      boolean includeCauseWithStatus, long assumedMessageSize) {
      private ArrayDeque<StreamListener.MessageProducer> clientReceiveQueue =
    if (serverMaxInboundMetadataSize != Integer.MAX_VALUE) {
      public void start(ClientStreamListener listener) {
 *
        return -1;
      private boolean serverRequested(int numMessages) {
          }
 * Copyright 2015 The gRPC Authors
      this.serverStream = new InProcessServerStream(method, headers);

import io.grpc.Decompressor;
    checkNotNull(reason, "reason");
    List<InProcessStream> streamsCopy;

          }
      @Override
  @Override
      public void setMaxOutboundMessageSize(int maxSize) {}
    private void streamClosed() {
        synchronized (InProcessTransport.this) {
  @GuardedBy("this")
      final StatsTraceContext statsTraceCtx;
        }
        .set(Grpc.TRANSPORT_ATTR_LOCAL_ADDR, address)
      private final SynchronizationContext syncContext =
          statsTraceCtx.outboundMessage(outboundSeqNo);
  public void shutdownNow(Status reason) {

          } catch (Exception e) {
      private boolean serverNotifyHalfClose;
        synchronized (this) {
  @GuardedBy("this")

            InputStream message;
    // Can be called multiple times due to races on both client and server closing at same time.
  private final int clientMaxInboundMetadataSize;
import io.grpc.CallOptions;
    if (serverScheduler != null) {
              messageLength = assumedMessageSize;
      };
        protected void handleInUse() {
    return logId;
          } catch (Exception e) {
        synchronized (this) {
        internalCancel(status);
          }
    private final Metadata headers;
              messageLength = payload.length;
      @Override
      };
        clientStream.serverClosed(Status.OK, status);
      }
      stream.clientStream.cancel(reason);
        }
  /**


          }
          clientTransportListener.transportInUse(true);
  private Attributes attributes;
      // Only is intended to prevent double-close when client cancels.
      this.clientStream = new InProcessClientStream(callOptions, statsTraceContext);
    return new NoopClientStream() {
              syncContext.executeLater(() -> clientStreamListener.onReady());
          if (serverReceiveQueue.isEmpty()) {
import io.grpc.internal.ClientStreamListener.RpcProgress;
      @GuardedBy("this")
      }
      public void setCompressor(Compressor compressor) {}
  }
      public void setFullStreamDecompression(boolean fullStreamDecompression) {}
            statsTraceCtx.outboundUncompressedSize(messageLength);
          outboundSeqNo++;
      public void request(int numMessages) {
            String.format(
   * Returns a new status with the same code and description.
       */
        return attributes;
        .fromCodeValue(status.getCode().value())
        if (isEnabledSupportTracingMessageSizes) {
          if (clientRequested > 0) {
   *
    this.includeCauseWithStatus = includeCauseWithStatus;
        synchronized (this) {
  @GuardedBy("this")

      }
        }
    this.attributes = Attributes.newBuilder()
        Status serverStatus = cleanStatus(reason, includeCauseWithStatus);
      public void cancel(Status status) {
          }
      private boolean internalCancel(

import io.grpc.internal.ServerTransport;
    }
 * distributed under the License is distributed on an "AS IS" BASIS,

      final CallOptions callOptions;
import java.util.concurrent.ScheduledExecutorService;
            StreamListener.MessageProducer producer = clientReceiveQueue.poll();
        long messageLength = 0;
          return;
      public void cancel(Status reason) {
        // noop
          if (closed) {

          while ((producer = clientReceiveQueue.poll()) != null) {
        public void start(ClientStreamListener listener) {
  }

      this.authority = authority;
        }
          } else {
  public synchronized void shutdown(Status reason) {
      }
    }
        // However, that isn't handled specially today, so we'd leak HTTP-isms even though we're
      String userAgent, Attributes eagAttrs,
                log.log(Level.WARNING, "Exception closing stream", t);
        .add("address", address)
      @Override
          if (isEnabledSupportTracingMessageSizes) {
  @Override
      new InUseStateAggregator<InProcessStream>() {
        this.serverStreamListener = listener;
          statsTraceCtx.clientOutboundHeaders();
        }
      }

    this.address = address;
          int statusSize = status.getDescription() == null ? 0 : status.getDescription().length();
        public void run() {
          synchronized (this) {
        synchronized (this) {
  private final InternalLogId logId;
          if (clientReceiveQueue.isEmpty()) {

    if (serialized == null) {
          nowReady = clientRequested > 0;
              try {
            syncContext.executeLater(() -> clientStreamListener.messagesAvailable(producer));
      public void request(int numMessages) {
   * the cause should be excluded from the status.
          if (closed) {
          }
      private ClientStreamListener clientStreamListener;
      public int streamId() {
        }
      @Override
        notifyClientClose(status, trailers);
    this.userAgent = GrpcUtil.getGrpcUserAgent("inprocess", userAgent);
      private boolean clientRequested(int numMessages) {
        boolean nowReady;
      }
  private static Status cleanStatus(Status status, boolean includeCauseWithStatus) {
  }
      });
            Status failedStatus = Status.RESOURCE_EXHAUSTED.withDescription(
        serverStream.clientCancelled(reason);
  }
        if (onReady) {
      }
       * @return whether onReady should be called on the server
            clientNotifyTrailers = trailers;
            }

            return;
        }
        syncContext.drain();
        @Override
      private ArrayDeque<StreamListener.MessageProducer> serverReceiveQueue =
  private static class SingleMessageProducer implements StreamListener.MessageProducer {
          }
import java.util.logging.Logger;
          if (closed) {

  private final InUseStateAggregator<InProcessStream> inUseState =
        @Override
import io.grpc.internal.ServerStream;
          }
import javax.annotation.concurrent.ThreadSafe;
import io.grpc.InternalMetadata;
    shutdown = true;
          }
      }
import io.grpc.InternalLogId;
        if (GrpcUtil.shouldBeCountedForInUse(callOptions)) {
import java.util.Collections;
        }
  }
  @Override
        synchronized (this) {
              message = new ByteArrayInputStream(payload);
import java.util.concurrent.Executor;
 * you may not use this file except in compliance with the License.
              byte[] payload = ByteStreams.toByteArray(message);
      serverMaxInboundMetadataSize = server.getMaxInboundMetadataSize();
                    Locale.US,
       * @return whether onReady should be called on the server
  private boolean terminated;
            if (assumedMessageSize != -1) {
          }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          if (metadataSize > clientMaxInboundMetadataSize) {
        @Override
import io.grpc.internal.GrpcUtil;
  public ScheduledExecutorService getScheduledExecutorService() {
import io.grpc.internal.ObjectPool;
            clientStream.statsTraceCtx.inboundWireSize(messageLength);
  private class InProcessStream {
      }
          clientStream.statsTraceCtx.inboundMessage(outboundSeqNo);
    }
        return clientRequested > 0;
      }
        return;
    if (terminated) {
        }
  public synchronized void shutdown() {
      }
    if (terminated) {
    this.authority = authority;
  }
          if (serverReceiveQueue.isEmpty() && serverNotifyHalfClose) {
            serverNotifyHalfClose = true;
import com.google.errorprone.annotations.concurrent.GuardedBy;
          }
                  clientStreamListener.closed(clientStatus, RpcProgress.PROCESSED, new Metadata()));
      notifyTerminated();
          streams.add(InProcessTransport.InProcessStream.this);
      /**
      shutdown(reason);
            clientNotifyStatus = clientStatus;
import io.grpc.Attributes;
  public synchronized ClientStream newStream(
import io.grpc.Grpc;
        }
    shutdownStatus = reason;

            while ((message = producer.next()) != null) {
                log.log(Level.WARNING, "Exception closing stream", t);

          }
          previouslyReady = clientRequested > 0;
    private volatile String authority;
            return;
    }
 */
    for (int i = 0; i < serialized.length; i += 2) {
            // Other transports provide very little information in this case. We go ahead and make a

      this.callOptions = checkNotNull(callOptions, "callOptions");
      new Thread.UncaughtExceptionHandler() {
      @Override
      serverSchedulerPool = server.getScheduledExecutorServicePool();
  public ListenableFuture<SocketStats> getStats() {
        MethodDescriptor<?, ?> method, Metadata headers, CallOptions callOptions,
          serverStream.statsTraceCtx.inboundMessageRead(outboundSeqNo, -1, -1);
            clientStream.statsTraceCtx.clientInboundTrailers(clientNotifyTrailers);
      public void appendTimeoutInsight(InsightBuilder insight) {

import io.grpc.internal.ServerStreamListener;
      public StatsTraceContext statsTraceContext() {
  private Status shutdownStatus;
    terminated = true;
      private int serverRequested;
    }
            syncContext.executeLater(() -> clientStreamListener.messagesAvailable(producer));
   * when exchanging statuses between client and server and vice versa,
          try {
            serverStream.statsTraceCtx.inboundWireSize(messageLength);
    if (streams.isEmpty()) {
        protected void handleNotInUse() {
              messageLength = message.available();

  static boolean isEnabledSupportTracingMessageSizes =
    }
      InProcessClientStream(
    return attributes;
        .withDescription(status.getDescription());
        .set(GrpcAttributes.ATTR_SECURITY_LEVEL, SecurityLevel.PRIVACY_AND_INTEGRITY)
        if (isEnabledSupportTracingMessageSizes) {
      public void optimizeForDirectExecutor() {}
    }
          clientStream.statsTraceCtx.inboundMessageRead(outboundSeqNo, -1, -1);
            throw new RuntimeException("Error processing the message length", e);
package io.grpc.inprocess;
  @Override
    return new InProcessStream(method, headers, callOptions, authority, statsTraceContext)
              } catch (Throwable t) {
          serverStream.statsTraceCtx.streamClosed(serverTracerStatus);
import io.grpc.DecompressorRegistry;

      @GuardedBy("this")
    if (server != null) {
            serverNotifyHalfClose = false;
    InProcessServer server = InProcessServer.findServer(address);
import io.grpc.ServerStreamTracer;
    @Nullable
  }
      private int outboundSeqNo;
          int metadataSize = metadataSize(headers);
