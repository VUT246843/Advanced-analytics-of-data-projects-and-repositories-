    public void run() {
  public ScheduledExecutorService getScheduledExecutorService() {
    private boolean receivedEndOfStream;
        frameWriter.flush();
  public void shutdownNow(Status reason) {

      metadata.put(InternalStatus.MESSAGE_KEY, msg);
          keepAliveEnforcer.onTransportActive();
    final long maxConnectionAgeInNanos;
          }
import java.util.Map;
      synchronized (lock) {
      }
      }
    @Override public int inboundWindowAvailable() {
        outboundFlow.data(

        Settings settings = new Settings();
    @Override
      if (!newStream) {
        }
          "PUSH_PROMISE only allowed on peer-initiated streams. RFC7540 section 6.6");

    private void respondWithGrpcError(
          socket.getLocalSocketAddress(),
      goAwayStreamId = lastStreamId;
    }
          frameWriter.rstStream(entry.getKey(), ErrorCode.CANCEL);
        List<Header> headerBlock,
        StreamState stream = streams.get(streamId);
      this.gracefulShutdownPeriod = gracefulShutdownPeriod;
      asyncSink.becomeConnected(Okio.sink(socket), socket);
          throw new SocketException("Socket close raced with handshake");

          variant.newWriter(Okio.buffer(asyncSink), false));
          frameWriter.windowUpdate(0, connectionUnacknowledgedBytesRead);
      }
        // These writes will be queued in the serializingExecutor waiting for this function to

      header.remove(i);
      metadata.put(InternalStatus.MESSAGE_KEY, msg);
          builder.transportExecutorPool, "transportExecutorPool");
import io.grpc.internal.ServerTransportListener;
      frameWriter.goAway(lastStreamId, errorCode, moreDetail.getBytes(GrpcUtil.US_ASCII));
        } catch (IOException ex) {

        @Override
  private static final ByteString CONTENT_LENGTH = ByteString.encodeUtf8("content-length");
    @Override public boolean hasReceivedEndOfStream() {


        } else {
    final ObjectPool<ScheduledExecutorService> scheduledExecutorServicePool;
          Utils.getSocketOptions(socket),
    }
      synchronized (lock) {
      for (Map.Entry<Integer, StreamState> entry : streams.entrySet()) {
        Buffer buf = new Buffer();
          authority = header.value;
        connectionError(ErrorCode.PROTOCOL_ERROR,
        OkHttpSettingsUtil.set(settings,
    @Override
      if (config.maxConnectionIdleNanos != MAX_CONNECTION_IDLE_NANOS_DISABLED) {
        int i = headerFind(headerBlock, HOST, 0);
        return;
        return;
        respondWithHttpError(streamId, inFinished, 415, Status.Code.INTERNAL,
          if (maxConnectionIdleManager != null) {

            outboundFlow.windowUpdate(stream.getOutboundFlowState(), (int) delta);
      // for I/O with a timer, which forcefully closes the socket.
      // As a workaround, we lock to synchronize initialization with shutdown().
      }
        }
        OkHttpSettingsUtil.set(settings,
        if (outboundWindowSizeIncreased) {
            "Expected path to start with /: " + asciiString(path));
  private final Variant variant = new Http2();
            /*outFinished=*/true, stream.getOutboundFlowState(), data, /*flush=*/true);
        }
              "Headers disallowed in the middle of the stream. RFC7540 section 8.1");
      }
    }
        if (maxConnectionIdleManager != null) {
    void transportReportStatus(Status status);
      }
        if (config.maxConcurrentStreams != Integer.MAX_VALUE) {
      // Ignore priority change.
        }
          frame.skip(frame.size()); // Recycle segments
        return;
    }
            frameWriter,
      maxConnectionIdleManager.onTransportTermination();

      }
        }
  }

        secondGoawayTimer = scheduledExecutorService.schedule(

    @Override
  private static final ByteString PATH = ByteString.encodeUtf8(":path");
              Status.RESOURCE_EXHAUSTED.withDescription("Too many pings from client"), false);
        int streamId, boolean inFinished, int httpCode, Status.Code statusCode, String msg,
    public void ackSettings() {}
      // RFC7540 §5.4.1. Attempt to inform the client what went wrong. We try to write the GOAWAY
      }
      } else {
      OutboundFlowController.StreamState[] flowStreams =
    synchronized (lock) {
    }
 * Licensed under the Apache License, Version 2.0 (the "License");
    return -1;
      if (config.maxConnectionAgeInNanos != MAX_CONNECTION_AGE_NANOS_DISABLED) {

        }
        // The server doesn't use PUSH_PROMISE, so all even streams are IDLE
          streamError(streamId, ErrorCode.STREAM_CLOSED,
import java.util.concurrent.TimeUnit;
      }
        connectionError(ErrorCode.PROTOCOL_ERROR,
    synchronized (lock) {

import io.grpc.internal.TransportTracer;
import com.google.common.util.concurrent.Futures;
        if (streamId == Utils.CONNECTION_STREAM_ID) {
import java.net.Socket;
      for (int i = 0; i < headerBlock.size(); i++) {
      if (headerContains(headerBlock, CONNECTION)) {
          config.handshakerSocketFactory.handshake(socket, Attributes.EMPTY);
  private void triggerGracefulSecondGoaway() {
        List<Header> extraHeaders = Lists.newArrayList(new Header(ALLOW, POST_METHOD));
        }
            respondWithHttpError(streamId, inFinished, 400, Status.Code.INTERNAL,
            Level.WARNING, "Received GOAWAY: {0} {1}", new Object[] {errorCode, debugData.utf8()});
  /** Assumes that caller requires this field, so duplicates are treated as missing. */
  }
import java.util.List;
      return (int) size;
          }
      flowControlWindow = builder.flowControlWindow;
import java.util.logging.Level;
    }
    abruptShutdown(ErrorCode.INTERNAL_ERROR, "I/O failure", status, false);
        outboundFlow = new OutboundFlowController(this, frameWriter);
      }
        throws IOException {
    GrpcUtil.closeQuietly(socket);
            GRACEFUL_SHUTDOWN_PING_TIMEOUT_NANOS, TimeUnit.NANOSECONDS);
      synchronized (lock) {
    serializingExecutor.execute(() -> startIo(serializingExecutor));
  @Override
          scheme = header.value;
  private TransportTracer.FlowControlWindows readFlowControlWindow() {
        entry.getValue().transportReportStatus(reason);
      if (!POST_METHOD.equals(httpMethod)) {
 * distributed under the License is distributed on an "AS IS" BASIS,
  private final class KeepAlivePinger implements KeepAliveManager.KeepAlivePinger {
    public void alternateService(int streamId, String origin, ByteString protocol, String host,
    }
        socket.setTcpNoDelay(true);
        return;
          tracer.getStats(),
      synchronized (lock) {
    @Override
            statsTraceCtx,
      }
      }
      abruptShutdown(errorCode, moreDetail, status, false);
        return;
        throws IOException {
        // nothing, otherwise, we finish all streams since it's a real IO issue.
          super.headers(streamId, headerBlock);
import java.util.concurrent.Executor;
        }
      if (contentType == null) {
        }
        }
      }
      }
      GrpcUtil.closeQuietly(socket);
        keepAliveManager = new KeepAliveManager(
  private Socket socket;
import static io.grpc.okhttp.OkHttpServerBuilder.MAX_CONNECTION_AGE_NANOS_DISABLED;
      if (errorCode == ErrorCode.PROTOCOL_ERROR) {
                config.maxInboundMetadataSize,
          }
          keepAliveEnforcer.resetCounters();
        config.scheduledExecutorServicePool.returnObject(scheduledExecutorService);
        frameWriter.ping(false, 0, GRACEFUL_SHUTDOWN_PING);
              return;
          return;

            streamId,
  public OutboundFlowController.StreamState[] getActiveStreams() {
          frameWriter.rstStream(stream.streamId, ErrorCode.NO_ERROR);
        return outboundFlowState;

 * See the License for the specific language governing permissions and
    @Override
    // provides benefit if the header was reused via HPACK.


        // mixed back together.
        log.log(
  }
    @Override
            String.format("Expected header TE: %s, but %s is received. "
      // HTTP/2 is 16 MiB. This is verified in OkHttp's Http2 deframer, so we don't need to be
      // a GOAWAY. RFC7540 section 6.9 says to use RST_STREAM if the stream id isn't 0. Doesn't
      }
        if (status == null) {
  }
          return;
        if (HTTP_METHOD.equals(header.name) && httpMethod == null) {
     * Send GOAWAY to the server, then finish all streams and close the transport. RFC7540 §5.4.1.
            streamError(streamId, ErrorCode.REFUSED_STREAM,
      if (gracefulShutdown && streams.isEmpty()) {
          outboundFlow.writeStreams();
        }
            attributes,
  }
    }
            throws IOException {
    @Override

      String description = String.format("Received GOAWAY: %s '%s'", errorCode, debugData.utf8());

      // delta == 0 checking is in HTTP/2 decoder. And it isn't quite right, as it will always cause

    final long maxConnectionAgeGraceInNanos;
        int port, long maxAge) {}
        forcefulCloseTimer = null;
      }
  @GuardedBy("lock")
    private final OkHttpFrameLogger frameLogger =
    }
    }
  private final Config config;
      String contentTypeString = asciiString(contentType);
    @Override public void inboundDataReceived(
      maxConnectionAgeMonitor.cancel(false);
    /** Must be holding 'lock' when calling. */
        }
      handshakerSocketFactory = Preconditions.checkNotNull(

            authority == null ? null : asciiString(authority),
import io.grpc.Attributes;
          streamClosed(streamId, /*flush=*/ false);
    synchronized (lock) {
        if (endOfStream) {

          frameWriter.flush();
        if (!handshakeShutdown) {
  }
        log.log(Level.INFO, "Received RST_STREAM: " + errorCode);

          receivedEndOfStream = true;
      }
      List<Header> headers = Headers.createResponseTrailers(metadata, false);
    public void windowUpdate(int streamId, long delta) {
      // streamId == 0 checking is in HTTP/2 decoder
  }
    boolean hasReceivedEndOfStream();
        int streamId, Object lock, OutboundFlowController outboundFlow, int initialWindowSize) {
      Status status = GrpcUtil.Http2Error.statusForCode(errorCode.httpCode)
      }
      List<Header> headers =
      if (secondGoawayTimer != null) {
      synchronized (lock) {
            .withDescription("Keepalive failed. Considering connection dead");
      frameLogger.logRstStream(OkHttpFrameLogger.Direction.INBOUND, streamId, errorCode);
    this.config = Preconditions.checkNotNull(config, "config");
              streamError(streamId, ErrorCode.STREAM_CLOSED,
    synchronized (lock) {
  }
        log.log(Level.WARNING, "Error decoding HTTP/2 frames", t);
      synchronized (lock) {
  private Attributes attributes;
        log.log(Level.INFO, "Received unexpected ping ack: " + payload);
            stream,
    public void onPingTimeout() {
  void streamClosed(int streamId, boolean flush) {


        frameWriter.flush();
        handshakeShutdown = true;
      }
        respondWithHttpError(streamId, inFinished, 405, Status.Code.INTERNAL,
      synchronized (lock) {
        return;
      ByteString scheme = null;
      if (streams.isEmpty()) {
  }

        // we also set a timer to limit the upper bound in case the PING is excessively stalled or
      while (headerBlock.size() > 0 && headerBlock.get(0).name.getByte(0) == ':') {
        return i;

  private static final ByteString HOST = ByteString.encodeUtf8("host");
    @Override
      this.frameReader = frameReader;
import io.grpc.okhttp.internal.framed.FrameReader;
import java.net.SocketException;
    private int connectionUnacknowledgedBytesRead;

    Status status = Status.UNAVAILABLE.withCause(failureCause);
          if (config.maxConcurrentStreams <= streams.size()) {
  private ExceptionHandlingFrameWriter frameWriter;
          OkHttpFrameLogger.Direction.INBOUND, streamId, headerBlock, inFinished);
      }
    logId = InternalLogId.allocate(getClass(), socket.getRemoteSocketAddress().toString());

    final int maxInboundMessageSize;
    final int flowControlWindow;
        } else {
          stream.inboundDataReceived(new Buffer(), 0, 0, inFinished);
  @Override
        GrpcUtil.closeQuietly(socket);
import com.google.common.collect.Lists;
      for (int i = 0; i < headerBlock.size(); i++) {
        if (config.flowControlWindow > Utils.DEFAULT_WINDOW_SIZE) {
  private int goAwayStreamId = Integer.MAX_VALUE;
      try {
        connectionUnacknowledgedBytesRead = 0;
import com.google.common.util.concurrent.ListenableFuture;
    }
  }
      keepAliveTimeNanos = builder.keepAliveTimeNanos;
          }
  @Override
    }
     */
          keepAliveEnforcer.resetCounters();
  public InternalLogId getLogId() {
      connectionError(ErrorCode.PROTOCOL_ERROR,
      }
import okio.BufferedSource;
  private final TransportTracer tracer;
          // the GOAWAY can't be sent anyway.
  }
            return;
        if (flush) {
        } else if (PATH.equals(header.name) && path == null) {
        if (!frameReader.nextFrame(this)) {
      if (path.size() == 0 || path.getByte(0) != '/') {
          && (httpMethod == null || scheme == null || path == null)) {
      }
          stream.inboundDataReceived(new Buffer(), 0, 0, true);
          outboundWindowSizeIncreased = outboundFlow.initialOutboundWindowSize(initialWindowSize);
      }
      terminated();
      }
      synchronized (lock) {
  }
    abruptShutdown(ErrorCode.NO_ERROR, "", reason, true);
import io.grpc.internal.KeepAliveEnforcer;
      metadata.put(InternalStatus.CODE_KEY, statusCode.toStatus());
 * OkHttp-based server transport.
   * before calling.
    @Override public void onSentBytes(int frameBytes) {}
        maxConnectionIdleManager = new MaxConnectionIdleManager(config.maxConnectionIdleNanos);
        if (stream != null) {
      long local = outboundFlow == null ? -1 : outboundFlow.windowUpdate(null, 0);
      FrameWriter writeMonitoringFrameWriter = new ForwardingFrameWriter(rawFrameWriter) {
      synchronized (lock) {
          OkHttpFrameLogger.Direction.INBOUND, streamId, in.getBuffer(), length, inFinished);
              + "Some intermediate proxy may not support trailers",
        size += 32 + header.name.size() + header.value.size();
    private void streamError(int streamId, ErrorCode errorCode, String reason) {
  }
            || ErrorCode.CANCEL.equals(errorCode)
      if (gracefulShutdownPeriod != null) {
      Metadata metadata = new Metadata();
        }
      }
      ByteString authority = null;
    synchronized (lock) {
        Header header = headerBlock.get(i);
  private OutboundFlowController outboundFlow;
    int i = headerFind(header, key, 0);
        if (streams.isEmpty()) {

        return receivedEndOfStream;
        // The changed settings are not finalized until SETTINGS acknowledgment frame is sent. Any
  private KeepAliveManager keepAliveManager;
        stream.onStreamAllocated();
  }
      keepAliveManager.onTransportTermination();
      }
        frameWriter.rstStream(streamId, errorCode);
      scheduledExecutorServicePool = Preconditions.checkNotNull(
  interface StreamState {

            OkHttpServerTransport.this,
import java.util.Locale;
   * Finish all active streams due to an IOException, then close the transport.
      // connectionUnacknowledgedBytesRead is only readable by FrameHandler, so we provide a lower
  private static final ByteString CONNECT_METHOD = ByteString.encodeUtf8("CONNECT");

        }

        StreamState stream = streams.get(streamId);
          frameWriter.rstStream(streamId, ErrorCode.NO_ERROR);

    public void goAway(int lastGoodStreamId, ErrorCode errorCode, ByteString debugData) {
        }
          streamError(streamId, ErrorCode.STREAM_CLOSED, "Received data for closed stream");
    }
      if (frameWriter == null) {
          if (headerFind(headerBlock, HOST, i + 1) != -1) {

      FrameWriter rawFrameWriter = asyncSink.limitControlFramesWriter(
    }
          // Unable to wait, so just proceed to tear-down. The socket is probably already closed so
      } else {
                Locale.US,
  /** Non-{@code null} when gracefully shutting down and have not yet sent second GOAWAY. */
    } catch (Error | IOException | RuntimeException ex) {
  private static final ByteString CONNECTION = ByteString.encodeUtf8("connection");
      };
  private static int headerFind(List<Header> header, ByteString key, int startIndex) {
            // Ignore the trailers, but still half-close the stream
        if (i != -1) {

          return;
            keepAliveManager.onDataReceived();
        abruptShutdown(ErrorCode.INTERNAL_ERROR, "I/O failure", status, false);
        public void data(boolean outFinished, int streamId, Buffer source, int byteCount)
      // concerned with the window being exceeded at this point.
            config.maxInboundMessageSize,
    }
    }
      if (gracefulShutdown || abruptShutdown) {
package io.grpc.okhttp;
    tracer = config.transportTracerFactory.create();
    listener.transportTerminated();

            "Clients cannot open even numbered streams. RFC7540 section 5.1.1");
      secondGoawayTimer.cancel(false);
        @Override
    final HandshakerSocketFactory handshakerSocketFactory;
    /**
      transportTracerFactory = Preconditions.checkNotNull(
        if (KEEPALIVE_PING == payload) {
        }
          streamTracerFactories, "streamTracerFactories");
  private static final Logger log = Logger.getLogger(OkHttpServerTransport.class.getName());
        }
        StreamState stream = streams.get(streamId);
              OkHttpSettingsUtil.MAX_CONCURRENT_STREAMS, config.maxConcurrentStreams);
 * Copyright 2022 The gRPC Authors
    @Override
  private Long gracefulShutdownPeriod = null;
  private static final ByteString SCHEME = ByteString.encodeUtf8(":scheme");
        frameWriter.flush();

      return null;
    scheduledExecutorService = config.scheduledExecutorServicePool.getObject();

            config.keepAliveTimeoutNanos, true);
        while (frameReader.nextFrame(this)) {
    private void respondWithHttpError(
      ExceptionHandlingFrameWriter.TransportExceptionHandler, OutboundFlowController.Transport {
        int streamId, boolean inFinished, Status.Code statusCode, String msg) {
      }
        }
        frameWriter.settings(settings);
        }
          OkHttpFrameLogger.Direction.INBOUND, streamId, streamDependency, weight, exclusive);
            }
    return header.get(i).value;
            throws IOException {
        frameWriter.flush();
        if (streamId > goAwayStreamId) {
      this.attributes = result.attributes;
      if ((streamId & 1) == 0) {
      // Remove the leading slash of the path and get the fully qualified method name
  private boolean gracefulShutdown;
 *
      StatsTraceContext statsTraceCtx =
      if (!ack) {
              streamError(streamId, ErrorCode.STREAM_CLOSED, "Received headers for closed stream");
            if (stream.hasReceivedEndOfStream()) {
   * streams may continue.
    Preconditions.checkNotNull(failureCause, "failureCause");
  private static final ByteString ALLOW = ByteString.encodeUtf8("allow");
          builder.transportTracerFactory, "transportTracerFactory");
          keepAliveEnforcer.onTransportActive();
      this.streamTracerFactories = Preconditions.checkNotNull(
          path = header.value;
          connectionError(ErrorCode.PROTOCOL_ERROR,
  @GuardedBy("lock")
  @Override
  private void triggerForcefulClose() {
    /** Must be holding 'lock' when calling. */
        }
          }
      }
  private static final ByteString CONTENT_TYPE = ByteString.encodeUtf8("content-type");
      }

  private Executor transportExecutor;
        forcefulCloseTimer = scheduledExecutorService.schedule(
 * You may obtain a copy of the License at
      }
        window -= dataLength + paddingLength;
        if (socket.isClosed()) {
  static final class Config {

            statsTraceCtx,

  private boolean handshakeShutdown;
        Buffer frame, int dataLength, int paddingLength, boolean endOfStream) {
      // Calculate as defined for SETTINGS_MAX_HEADER_LIST_SIZE in RFC 7540 §6.5.2.
        goAwayStatus = status;
        OkHttpServerStream streamForApp = new OkHttpServerStream(
      }
        outboundFlow.notifyWhenNoPendingData(

    @Override
      permitKeepAliveWithoutCalls = builder.permitKeepAliveWithoutCalls;
        }
  /**
        return value.string(GrpcUtil.US_ASCII);
          status = goAwayStatus;
    final int maxInboundMetadataSize;
                "Max concurrent stream reached. RFC7540 section 5.1.2");
 *     http://www.apache.org/licenses/LICENSE-2.0
      synchronized (lock) {
            return;
      }

        }
    // utf8() string is cached in ByteString, so we prefer it when the contents are ASCII. This
   */
      String method = asciiString(path).substring(1);
        // the client is malicious.
  private static final ByteString AUTHORITY = ByteString.encodeUtf8(":authority");
        frameWriter = new ExceptionHandlingFrameWriter(this, writeMonitoringFrameWriter);
      synchronized (lock) {
      size = Math.min(size, Integer.MAX_VALUE);
    private int headerBlockSize(List<Header> headerBlock) {
   * Notify the transport that the stream was closed. Any frames for the stream must be enqueued
   * Runnable which reads frames and dispatches them to in flight calls.
          return;
          super.data(outFinished, streamId, source, byteCount);
              Status.INTERNAL.withDescription(
  }
      transportExecutorPool = Preconditions.checkNotNull(
          frameWriter.ping(true, payload1, payload2);
      }
      } else {
      gracefulShutdown = true;
      }

          return;

        frameWriter.ackSettings(settings);
    synchronized (lock) {
        }
  private ServerTransportListener listener;
      }
  }
        // RFC7540 §6.8. Begin double-GOAWAY graceful shutdown. To wait one RTT we use a PING, but
              return;
  /**
        int streamId,
    }
import java.util.TreeMap;
    }
  private ScheduledFuture<?> maxConnectionAgeMonitor;
        }
      } finally {
        HeadersMode headersMode) {
      }
import io.grpc.Metadata;

import io.grpc.internal.LogExceptionRunnable;
  }
        }
      if (value.getByte(i) < 0) {
  private static final ByteString TE_TRAILERS = ByteString.encodeUtf8("trailers");
  }
    @GuardedBy("lock")
    /** Must be holding 'lock' when calling. */
      // matter much though.
  }
      if (config.keepAliveTimeNanos != GrpcUtil.KEEPALIVE_TIME_NANOS_DISABLED) {
        public void synReply(boolean outFinished, int streamId, List<Header> headerBlock)
  @GuardedBy("lock")
import io.grpc.Status;
      int i = 0;
          builder.handshakerSocketFactory, "handshakerSocketFactory");
            maxConnectionIdleManager.onTransportActive();
    final int maxConcurrentStreams;
      if (forcefulCloseTimer != null) {
import io.grpc.okhttp.internal.framed.FrameWriter;
        config.permitKeepAliveTimeInNanos, TimeUnit.NANOSECONDS);
            this::triggerForcefulClose, gracefulShutdownPeriod, TimeUnit.NANOSECONDS);
      int maxQueuedControlFrames = 10000;
import static io.grpc.okhttp.OkHttpServerBuilder.MAX_CONNECTION_IDLE_NANOS_DISABLED;
        newStream = streamId > lastStreamId;
import io.grpc.internal.SerializingExecutor;
        if (!inFinished) {
    private final int streamId;
        frameWriter.close();
 * Unless required by applicable law or agreed to in writing, software
      maxInboundMetadataSize = builder.maxInboundMetadataSize;
      }
    int inboundWindowAvailable();
      if (!GrpcUtil.isGrpcContentType(contentTypeString)) {
        if (!stream.hasReceivedEndOfStream()) {
      }
  @GuardedBy("lock")
      // The server doesn't use PUSH_PROMISE, so all even streams are IDLE, and odd streams are not
        // errors coming from rawFrameWriter are generally broken invariants/bugs, as AsyncSink
        GrpcUtil.closeQuietly(socket);

      maxConnectionAgeGraceInNanos = builder.maxConnectionAgeGraceInNanos;
        frameWriter.goAway(Integer.MAX_VALUE, ErrorCode.NO_ERROR, new byte[0]);
          outboundFlow.windowUpdate(null, (int) delta);
          abruptShutdown(ErrorCode.ENHANCE_YOUR_CALM, "too_many_pings",
        respondWithHttpError(streamId, inFinished, 415, Status.Code.INTERNAL,
    transportExecutor = config.transportExecutorPool.returnObject(transportExecutor);

    }
    final long maxConnectionIdleNanos;
          status = Status.UNAVAILABLE.withDescription("TCP connection closed or IOException");
      synchronized (lock) {

        frameWriter.close();
 */
      boolean newStream;
        @Override
  @GuardedBy("lock")
    tracer.setFlowControlWindowReader(this::readFlowControlWindow);
          log.log(Level.INFO, "Socket failed to handshake", ex);
    public FrameHandler(FrameReader frameReader) {
      }
          socket.getRemoteSocketAddress(),
    return logId;
        // otherwise it will cause a stream error (RST_STREAM).
          if (maxConnectionIdleManager != null) {
      // Wait until the frame is complete. We only support 16 KiB frames, and the max permitted in
      if (!CONNECT_METHOD.equals(httpMethod)
import io.grpc.internal.ObjectPool;
    /** Must be holding 'lock' when calling. */
          streamId, promisedStreamId, requestHeaders);
      long remote = (long) (config.flowControlWindow * Utils.DEFAULT_WINDOW_UPDATE_RATIO);
        return;
        }
        frameLogger.logPing(OkHttpFrameLogger.Direction.INBOUND, payload);
      secondGoawayTimer = null;
              asciiString(TE_TRAILERS), te == null ? "<missing>" : asciiString(te)));
        try {
            "Content-Type is missing or duplicated");
  @GuardedBy("lock")
  public OkHttpServerTransport(Config config, Socket bareSocket) {
import io.grpc.okhttp.internal.framed.Settings;
        if (stream == null) {
      frameLogger.logPriority(
      if (frameWriter == null) {
        List<Header> extraHeaders) {
          streamError(streamId, ErrorCode.PROTOCOL_ERROR,
            Level.FINE, "Responding with RST_STREAM {0}: {1}", new Object[] {errorCode, reason});
    }
          // The wrapped socket may not handle the underlying socket being closed by shutdown(). In
    private void rstOkAtEndOfHttpError(Http2ErrorStreamState stream) {
            OkHttpSettingsUtil.MAX_HEADER_LIST_SIZE, config.maxInboundMetadataSize);
import io.grpc.okhttp.internal.framed.Header;
          streamError(streamId, ErrorCode.PROTOCOL_ERROR,
import java.util.Collections;
    }
import java.io.IOException;
            Status.INTERNAL.withDescription("Error decoding HTTP/2 frames").withCause(t), false);


      synchronized (lock) {
          httpMethod = header.value;
import javax.annotation.Nullable;
  }
import okio.Buffer;

    private final Object lock;
import io.grpc.InternalStatus;
  private Status goAwayStatus;
import io.grpc.internal.ServerTransport;
}
        GrpcUtil.closeQuietly(socket);
      this.lock = lock;
      headerRemove(headerBlock, CONTENT_LENGTH);
import io.grpc.okhttp.internal.framed.Http2;
  private ScheduledFuture<?> forcefulCloseTimer;
    Http2ErrorStreamState(
          receivedSettings = true;
     * Handle HTTP2 HEADER and CONTINUATION frames.
    public void ping() {
            }
        }
    }
    if (i == -1) {
        OkHttpServerStream.TransportState stream = new OkHttpServerStream.TransportState(
      Thread.currentThread().setName("OkHttpServerTransport");

  private static final ByteString HTTP_METHOD = ByteString.encodeUtf8(":method");
        // Read until the underlying socket closes.
  @GuardedBy("lock")
            "Missing required pseudo header. RFC7540 section 8.1.2.3");
            outboundFlow,
      synchronized (lock) {
          lastStreamId = streamId;
      long payload = (((long) payload1) << 32) | (payload2 & 0xffffffffL);

      }
    }
        frameWriter.flush();
      }
            stream.getOutboundFlowState(), () -> rstOkAtEndOfHttpError(stream));
   */
      return Futures.immediateFuture(new InternalChannelz.SocketStats(
  public void onException(Throwable failureCause) {

      }

        frameWriter.flush();
          super.synReply(outFinished, streamId, headerBlock);
  private void abruptShutdown(
      long size = 0;
        if (!receivedSettings) {
          OkHttpSettingsUtil.set(settings,
        streamError(streamId, ErrorCode.PROTOCOL_ERROR,
        } else {
  }
        } else if (AUTHORITY.equals(header.name) && authority == null) {
              "Unexpected pseudo header. RFC7540 section 8.1.2.1");
      if (!TE_TRAILERS.equals(te)) {
     * Handle an HTTP2 DATA frame.
      transportExecutor.execute(new FrameHandler(
    final long keepAliveTimeoutNanos;
    synchronized (lock) {
        this.securityInfo = result.securityInfo;
    public void priority(int streamId, int streamDependency, int weight, boolean exclusive) {
   */

            this::triggerGracefulSecondGoaway,
      frameLogger.logPushPromise(OkHttpFrameLogger.Direction.INBOUND,
  private static final int KEEPALIVE_PING = 0xDEAD;
      }
   * Indicates the transport is in go-away state: no new streams will be processed, but existing
    }
    @Override public void transportReportStatus(Status status) {}
            || ErrorCode.STREAM_CLOSED.equals(errorCode))) {

        }
        int streamId, boolean inFinished, int httpCode, Status.Code statusCode, String msg) {
    synchronized (lock) {
      if (header.get(i).name.equals(key)) {
        return;
    private void respondWithHttpError(
 *
        GrpcUtil.closeQuietly(socket);
        // does not propagate syscall errors through the FrameWriter. But we handle the
    public void ping(boolean ack, int payload1, int payload2) {
    transportExecutor = config.transportExecutorPool.getObject();

  public ListenableFuture<InternalChannelz.SocketStats> getStats() {
        public void headers(int streamId, List<Header> headerBlock) throws IOException {
        streams.put(streamId, stream);
  @GuardedBy("lock")

      if (streams.isEmpty()) {
      frameLogger.logGoAway(
import io.grpc.InternalLogId;
          .withDescription(description);
        keepAliveManager.onTransportStarted();
        new OkHttpFrameLogger(Level.FINE, OkHttpServerTransport.class);

  private final Object lock = new Object();
      Status status = GrpcUtil.Http2Error.statusForCode(errorCode.httpCode)
  @GuardedBy("lock")

      // peer-initiated.
        }
      }
        }
    public Config(
        if (!keepAliveEnforcer.pingAcceptable()) {

      int metadataSize = headerBlockSize(headerBlock);
      HandshakerSocketFactory.HandshakeResult result =
    void inboundRstReceived(Status status);
  }
     * Respond with RST_STREAM, making sure to kill the associated stream if it exists. Reason will

          // particular, SSLSocket hangs future reads if the underlying socket is already closed at
    final List<? extends ServerStreamTracer.Factory> streamTracerFactories;
    final boolean permitKeepAliveWithoutCalls;
    void inboundDataReceived(Buffer frame, int dataLength, int paddingLength, boolean endOfStream);
    final ObjectPool<Executor> transportExecutorPool;
      if (secondGoawayTimer == null) {
      maxInboundMessageSize = builder.maxInboundMessageSize;
          variant.newReader(Okio.buffer(Okio.source(socket)), false)));
    }
  }
      ByteString te = headerGetRequiredSingle(headerBlock, TE);
      frameLogger.logWindowsUpdate(OkHttpFrameLogger.Direction.INBOUND, streamId, delta);
    for (int i = 0; i < value.size(); i++) {
      }

    @Override
        }
    @Override public void inboundRstReceived(Status status) {}
     * rarely be seen. RFC7540 §5.4.2.
        streams.put(streamId, stream);
    SerializingExecutor serializingExecutor = new SerializingExecutor(transportExecutor);
    }
      }
      synchronized (lock) {

          int initialWindowSize = OkHttpSettingsUtil.get(
          in.skip(length);
        }
      this.streamId = streamId;
    }

import com.google.common.base.Preconditions;
    }
            config.flowControlWindow,
      in.require(length);
      } catch (Throwable t) {
        respondWithHttpError(streamId, inFinished, 404, Status.Code.UNIMPLEMENTED,
            method);
    this.socket = Preconditions.checkNotNull(bareSocket, "bareSocket");
        }
        if (newStream) {

        } else if (SCHEME.equals(header.name) && scheme == null) {
      streams.remove(streamId);
    return scheduledExecutorService;
    for (int i = startIndex; i < header.size(); i++) {


                metadataSize));
      }
    synchronized (lock) {
  private ScheduledFuture<?> secondGoawayTimer;
    }
        try {
              settings, OkHttpSettingsUtil.INITIAL_WINDOW_SIZE);
          return;
        stream.inboundDataReceived(buf, length, paddedLength - length, inFinished);
        buf.write(in.getBuffer(), length);
  @Override
                  String.format("Responded with RST_STREAM %s: %s", errorCode, reason)));
  /**
          connectionError(ErrorCode.INTERNAL_ERROR, "Failed to read initial SETTINGS");
      respondWithHttpError(streamId, inFinished, httpCode, statusCode, msg,
          this::triggerForcefulClose, 1, TimeUnit.SECONDS);
        return;
        frameWriter.connectionPreface();
    }
      if (!ErrorCode.NO_ERROR.equals(errorCode)) {
      } else {
import io.grpc.internal.StatsTraceContext;
      if (streamId == 0) {
    }
  @GuardedBy("lock")
  private static String asciiString(ByteString value) {
        List<? extends ServerStreamTracer.Factory> streamTracerFactories) {
          // this point, even if you call sslSocket.close() later.
    final long permitKeepAliveTimeInNanos;
            tracer);
        frameReader.readConnectionPreface();
    @Override

          if (stream != null) {
        // The server doesn't use PUSH_PROMISE, so all even streams are IDLE

    }
          maxConnectionIdleManager.onTransportIdle();
        synchronized (lock) {
      }
        // Wait for the abrupt shutdown to be processed by AsyncSink and close the socket
    return headerFind(header, key, 0) != -1;
import io.grpc.okhttp.internal.framed.HeadersMode;
      frameWriter.close();
        // return.
        connectionError(ErrorCode.PROTOCOL_ERROR,
      if ((streamId & 1) == 0) {
      Metadata metadata = new Metadata();
            maxConnectionIdleManager.onTransportActive();
        }
            "Clients cannot open even numbered streams. RFC7540 section 5.1.1");
    }
        if (inFinished) {
    /**

  /**
      headerRemove(headerBlock, HOST);
import java.util.logging.Logger;

    /**
          }

        if (rstStreams) {
            stream.inboundDataReceived(new Buffer(), 0, 0, true);
    private void connectionError(ErrorCode errorCode, String moreDetail) {
      headers.addAll(extraHeaders);
        frameWriter.flush();
      metadata.put(InternalStatus.CODE_KEY, statusCode.toStatus());
        respondWithHttpError(streamId, inFinished, 431, Status.Code.RESOURCE_EXHAUSTED,
      maxConcurrentStreams = builder.maxConcurrentCallsPerConnection;
  private static ByteString headerGetRequiredSingle(List<Header> header, ByteString key) {
      ByteString httpMethod = null;
  @GuardedBy("lock")
          securityInfo));
        boolean outboundWindowSizeIncreased = false;
    }
      synchronized (lock) {
            lock,
  private InternalChannelz.Security securityInfo;
      streams.clear();
    final long keepAliveTimeNanos;
      if (authority == null) {
  private static final long GRACEFUL_SHUTDOWN_PING_TIMEOUT_NANOS = TimeUnit.SECONDS.toNanos(1);

          >= config.flowControlWindow * Utils.DEFAULT_WINDOW_UPDATE_RATIO) {
        Thread.currentThread().setName(threadName);
          return;
import io.grpc.okhttp.internal.framed.Variant;
        return window;
      // streamId == 0 checking is in HTTP/2 decoder.
        if (stream != null) {
        frameWriter.headers(streamId, headers);

      goAwayStreamId = lastStreamId;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
            "Stream 0 is reserved for control messages. RFC7540 section 5.1.1");
        return;
 * limitations under the License.
        Status status;
    scheduledExecutorService =
        if (inFinished) {
          result.socket.close();
      synchronized (lock) {
      if (abruptShutdown) {
    // Safe to do unconditionally; no need to check if timer cancellation raced
              Collections.emptyList());
import java.util.concurrent.ScheduledExecutorService;
      // The socket implementation is lazily initialized, but had broken thread-safety 
  private final KeepAliveEnforcer keepAliveEnforcer;
        maxConnectionIdleManager.start(this::shutdown, scheduledExecutorService);

        frameWriter.synReply(true, streamId, headers);
      }

          }


    final TransportTracer.Factory transportTracerFactory;
        if (stream.inboundWindowAvailable() < paddedLength) {
    public void rstStream(int streamId, ErrorCode errorCode) {
      return new TransportTracer.FlowControlWindows(local, remote);
import com.google.errorprone.annotations.concurrent.GuardedBy;
        if (headerBlock.get(i).name.getByte(0) == ':') {
      frameLogger.logData(
          streamClosed(streamId, /*flush=*/ false);
          frameWriter.flush();
  private static final int GRACEFUL_SHUTDOWN_PING = 0x1111;
  @GuardedBy("lock")
        }
     */
        }
    }
            "Connection-specific headers not permitted. RFC7540 section 8.1.2.2");
              Utils.CONNECTION_STREAM_ID, config.flowControlWindow - Utils.DEFAULT_WINDOW_SIZE);
        flowStreams[i++] = stream.getOutboundFlowState();
        secondGoawayTimer.cancel(false);
              "Received DATA size exceeded window size. RFC7540 section 6.9");
            TimeUnit.NANOSECONDS);

        respondWithGrpcError(streamId, inFinished, Status.Code.INTERNAL,
            new Http2ErrorStreamState(streamId, lock, outboundFlow, config.flowControlWindow);
      }
        OkHttpServerBuilder builder,
      frameWriter.goAway(lastStreamId, ErrorCode.NO_ERROR, new byte[0]);


          synchronized (lock) {
            (long) ((.9D + Math.random() * .2D) * config.maxConnectionAgeInNanos);
    public void settings(boolean clearPrevious, Settings settings) {
    }
        }

      abruptShutdown = true;
      goAwayStatus = reason;
      // bound.
        log.log(
  }
      AsyncSink asyncSink = AsyncSink.sink(serializingExecutor, this, maxQueuedControlFrames);
      }
      frameLogger.logSettings(OkHttpFrameLogger.Direction.INBOUND, settings);

        listener.streamCreated(streamForApp, method, metadata);
            if (stream == null) {
          new OutboundFlowController.StreamState[streams.size()];
import okio.ByteString;
    public void data(boolean inFinished, int streamId, BufferedSource in, int length,
        Http2ErrorStreamState stream =
      return flowStreams;

        int associatedStreamId,
      synchronized (lock) {

    shutdown(null);
import io.grpc.okhttp.internal.framed.ErrorCode;
        }
          throw new AssertionError(ex);
          authority = headerBlock.get(i).value;
      }
          frameWriter.windowUpdate(
  private static boolean headerContains(List<Header> header, ByteString key) {
      ErrorCode errorCode, String moreDetail, Status reason, boolean rstStreams) {
/*
      tracer.reportKeepAliveSent();
          Headers.createHttpResponseHeaders(httpCode, "text/plain; charset=utf-8", metadata);
        if (!receivedSettings) {
    }

    public void headers(boolean outFinished,
    if (maxConnectionAgeMonitor != null) {
        if (OkHttpSettingsUtil.isSet(settings, OkHttpSettingsUtil.INITIAL_WINDOW_SIZE)) {
          attributes = listener.transportReady(attributes);
      // streamId == 0 checking is in HTTP/2 decoder
          return;
    }
import java.util.concurrent.ScheduledFuture;
        Header header = headerBlock.remove(0);
      }
        goAwayStatus = Status.UNAVAILABLE
            new LogExceptionRunnable(() -> shutdown(config.maxConnectionAgeGraceInNanos)),
import io.grpc.InternalChannelz;
          GrpcUtil.exhaust(socket.getInputStream());
  private static final ByteString POST_METHOD = ByteString.encodeUtf8("POST");
      if (metadataSize > config.maxInboundMetadataSize) {

            maxConnectionAgeInNanos,
        return;
      this.outboundFlowState = outboundFlow.createState(this, streamId);
          && newStream
        if (stream.hasReceivedEndOfStream()) {
  @Override
            "Content-Type is not supported: " + contentTypeString);

      Status status = GrpcUtil.Http2Error.statusForCode(errorCode.httpCode)
            tracer,
        streamError(streamId, ErrorCode.PROTOCOL_ERROR,
      connectionUnacknowledgedBytesRead += paddedLength;
 */
      // for that laziness https://bugs.openjdk.org/browse/JDK-8278326. 
      synchronized (lock) {
      }
  private void startIo(SerializingExecutor serializingExecutor) {
  private final InternalLogId logId;
        terminated();
        this.socket = result.socket;
  static class Http2ErrorStreamState implements StreamState, OutboundFlowController.Stream {
import io.grpc.internal.KeepAliveManager;
          streamError(streamId, ErrorCode.FLOW_CONTROL_ERROR,
      frameLogger.logHeaders(
import okio.Okio;
        frameLogger.logPingAck(OkHttpFrameLogger.Direction.INBOUND, payload);
      forcefulCloseTimer = scheduledExecutorService.schedule(
      Buffer data = new Buffer().writeUtf8(msg);
    if (keepAliveManager != null) {
          .withDescription(String.format("HTTP2 connection error: %s '%s'", errorCode, moreDetail));
      headerRemove(headerBlock, ByteString.EMPTY);
        // it may be triggered by the socket closing, in such case, the startGoAway() will do
    @Override public OutboundFlowController.StreamState getOutboundFlowState() {
      maxConnectionIdleNanos = builder.maxConnectionIdleInNanos;

    keepAliveEnforcer = new KeepAliveEnforcer(config.permitKeepAliveWithoutCalls,
    @Override

      }
          keepAliveEnforcer.resetCounters();
/**
                     int paddedLength)
        }
                "Multiple host headers disallowed. RFC7230 section 5.4");
          in.skip(length);
    }
 *
  private final Map<Integer, StreamState> streams = new TreeMap<>();
        secondGoawayTimer = null;
          .withDescription("RST_STREAM");
  public void shutdown() {
import io.grpc.internal.MaxConnectionIdleManager;
      }
            String.format(
        long maxConnectionAgeInNanos =
      ByteString contentType = headerGetRequiredSingle(headerBlock, CONTENT_TYPE);
    this.listener = Preconditions.checkNotNull(listener, "listener");
              "Pseudo header not before regular headers. RFC7540 section 8.1.2.1");
              "First HTTP/2 frame must be SETTINGS. RFC7540 section 3.5");
            "HTTP Method is not supported: " + asciiString(httpMethod), extraHeaders);
        return;
        // send any pending bytes / streams
    while ((i = headerFind(header, key, i)) != -1) {
    private int window;
  private static final ByteString TE = ByteString.encodeUtf8("te");
  /** Non-{@code null} when waiting for forceful close GOAWAY to be sent. */
  private boolean abruptShutdown;
        }

      synchronized (lock) {
        // frameReader.nextFrame() returns false when the underlying read encounters an IOException,
          StreamState stream = streams.get(streamId);
          builder.scheduledExecutorServicePool, "scheduledExecutorServicePool");
final class OkHttpServerTransport implements ServerTransport,
            OkHttpSettingsUtil.INITIAL_WINDOW_SIZE, config.flowControlWindow);
  private ScheduledExecutorService scheduledExecutorService;
   */
      }
  private MaxConnectionIdleManager maxConnectionIdleManager;
      for (StreamState stream : streams.values()) {
        frameWriter.ping(false, 0, KEEPALIVE_PING);
          stream.transportReportStatus(
      // _and then_ close our side of the connection. But place an upper-bound for how long we wait
        synchronized (lock) {
          in.skip(length);
        if (inFinished) {
          return;
  }
                "Request metadata larger than %d: %d",
      return null;
      // connection window update
 * you may not use this file except in compliance with the License.
      String threadName = Thread.currentThread().getName();
          return;
    }
      // streamId == 0 checking is in HTTP/2 decoder.
        streamClosed(stream.streamId, /*flush=*/ true);
        }
import io.grpc.ServerStreamTracer;
        abruptShutdown(ErrorCode.INTERNAL_ERROR, "Error in frame decoder",
  }
          OkHttpFrameLogger.Direction.INBOUND, lastGoodStreamId, errorCode, debugData);
        keepAliveEnforcer.onTransportIdle();
    /**
  private static void headerRemove(List<Header> header, ByteString key) {
    }
  }
    try {
          streamError(streamId, ErrorCode.PROTOCOL_ERROR,
     */
          if (keepAliveManager != null) {
          StatsTraceContext.newServerContext(config.streamTracerFactories, method, metadata);
      if (connectionUnacknowledgedBytesRead
      }

      }
      synchronized (lock) {
    if (headerFind(header, key, i + 1) != -1) {
    /** Must be holding 'lock' when calling. */
          return;
        synchronized (lock) {
    }
    OutboundFlowController.StreamState getOutboundFlowState();
        }
        } catch (IOException ex) {
      if (!(ErrorCode.NO_ERROR.equals(errorCode)
      this.window = initialWindowSize;
        }
  @Override
            new KeepAlivePinger(), scheduledExecutorService, config.keepAliveTimeNanos,
            return;
        maxConnectionAgeMonitor = scheduledExecutorService.schedule(
import io.grpc.internal.GrpcUtil;
          return;
      Metadata metadata = Utils.convertHeaders(headerBlock);
      }
        // Handle FrameWriter exceptions centrally, since there are many callers. Note that
              "Received DATA for half-closed (remote) stream. RFC7540 section 5.1");
    @GuardedBy("lock")
            StreamState stream = streams.get(streamId);
    private final OutboundFlowController.StreamState outboundFlowState;
  private void shutdown(@Nullable Long gracefulShutdownPeriod) {

        // writes due to update in settings must be sent after SETTINGS acknowledgment frame,
        handshakeShutdown = true;
    return value.utf8();
        }
    int i = 0;
  private int lastStreamId;
        forcefulCloseTimer.cancel(false);
    if (maxConnectionIdleManager != null) {
    @Override
      maxConnectionAgeInNanos = builder.maxConnectionAgeInNanos;
    }
        // AsyncSink failures with the same TransportExceptionHandler instance so it is all
        return;
          stream.inboundRstReceived(status);
                  "Received HEADERS for half-closed (remote) stream. RFC7540 section 5.1");
          frameWriter.flush();
  class FrameHandler implements FrameReader.Handler, Runnable {
  public void start(ServerTransportListener listener) {

      }
    private final FrameReader frameReader;
    private boolean receivedSettings;

        if (streams.isEmpty()) {
  private void terminated() {
        if (GRACEFUL_SHUTDOWN_PING == payload) {
  @GuardedBy("lock")
    }
    public void pushPromise(int streamId, int promisedStreamId, List<Header> requestHeaders)
     */
        return;
      ByteString path = null;
      permitKeepAliveTimeInNanos = builder.permitKeepAliveTimeInNanos;


        return;
        boolean inFinished,
          triggerGracefulSecondGoaway();
      keepAliveTimeoutNanos = builder.keepAliveTimeoutNanos;
