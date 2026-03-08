      PerfMark.attachTag(cmd.stream().tag());
    }
import javax.annotation.Nullable;
    Level level = Level.WARNING;
        autoFlowControl,
  private NettyServerHandler(
      long maxConnectionAgeGraceInNanos,
          };
          keepAliveEnforcer.onTransportActive();
          public void operationComplete(ChannelFuture future) {
    Tag tag = serverStream != null ? serverStream.tag() : PerfMark.createTag();
      forcefulClose(ctx, (ForcefulCloseCommand) msg, promise);
      if (stream == null) {
import io.grpc.netty.GrpcHttp2HeadersUtils.GrpcHttp2ServerHeadersDecoder;
              "Multiple host headers");
  }
      ReferenceCountUtil.release(msg);
  private final class KeepAlivePinger implements KeepAliveManager.KeepAlivePinger {
  private static Level toJavaLogLevel(ChannelLogLevel level) {

 * limitations under the License.
    negotiationAttributes = attrs;
        cmd.release();
    return securityInfo;
            maxConnectionIdleManager.onTransportIdle();
  }
import io.netty.handler.codec.http2.Http2Exception;
    }
        }
      long maxConnectionIdleInNanos,
import io.netty.handler.codec.http2.Http2LifecycleManager;
      if (cmd.endStream()) {
        }
        graceTimeInNanos = msg.getGraceTimeUnit().toNanos(msg.getGraceTime());

      int streamId = cmd.stream().id();
      if (!teWarningLogged && !TE_TRAILERS.contentEquals(headers.get(TE_HEADER))) {
  // Determine whether a CancelServerStreamCommand should try to close the stream with a
          TimeUnit.NANOSECONDS);
        softLimitHeaderListSize > 0, "softLimitHeaderListSize must be positive: %s",
      }
  private Http2Stream requireHttp2Stream(int streamId) {

          return new Http2Exception(Http2Error.ENHANCE_YOUR_CALM, "too_many_rststreams") {
    super(
import io.netty.handler.codec.http2.Http2Exception.StreamException;
      // method.
  private ScheduledFuture<?> maxConnectionAgeMonitor;
        if (cmd.reason().getDescription() != null) {
    this.maxConnectionAgeInNanos = maxConnectionAgeInNanos;
        autoFlowControl,
      PerfMark.linkIn(cmd.getLink());
      ticker = Ticker.systemTicker();
        // Delay transportReady until we see the client's HTTP handshake, for coverage with
    @Override
            state,
        permitKeepAliveTimeInNanos,
        Http2Headers headers = Utils.convertServerHeaders(md);
      keepAliveEnforcer.resetCounters();
  void setKeepAliveManagerForTest(KeepAliveManager keepAliveManager) {
import io.netty.handler.codec.http2.Http2FrameLogger;
      } catch (Exception ex) {
    final MaxConnectionIdleManager maxConnectionIdleManager;
      return TimeUnit.NANOSECONDS.toMillis(graceTimeInNanos);
                gracefulShutdown = new GracefulShutdown("max_age", maxConnectionAgeGraceInNanos);
      if (graceTimeInNanos == MAX_CONNECTION_AGE_GRACE_NANOS_INFINITE) {
   */
      int maxHeaderListSize,
  @CheckForNull
    this.maxConnectionIdleManager = maxConnectionIdleManager;
        respondWithHttpError(
  /** Sends the given gRPC frame to the client. */
        int padding,
import java.util.concurrent.TimeUnit;

    private int rstCount;
      pingFuture.cancel(false);
 * Server-side Netty handler for GRPC processing. All event handlers are executed entirely within
      this.graceTimeInNanos = graceTimeInNanos;
import io.grpc.InternalStatus;
      return super.writeData(ctx, streamId, data, padding, endStream, promise);

  }
      if (now - lastRstNanoTime > maxRstPeriodNanos) {
    }
    private long graceTimeOverrideMillis(long originalMillis) {
    NettyClientHandler.writeBufferingAndRemove(ctx().channel());
            ctx, streamId, 415, Status.Code.INTERNAL, "Content-Type is missing from the request");

        maxHeaderListSize,
        return Level.FINER;

      PerfMark.attachTag(tag);
                .withDescription("Keepalive failed. The connection is likely gone")),
      // Call the base class to write the HTTP/2 DATA frame.
      if (graceTimeInNanos == null) {
      long maxConnectionAgeInNanos,
      if (keepAliveManager != null) {
          @Override
      throws Http2Exception {
import io.netty.handler.codec.http2.Http2Error;
    super.handlerAdded(ctx);
        connection,
    }
          http2Stream,
    }
    this.keepAliveTimeInNanos = keepAliveTimeInNanos;
    @Override
        softLimitHeaderListSize,
        maxConnectionAgeInNanos, maxConnectionAgeGraceInNanos,
      int streamId = cmd.stream().id();
import io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController;

  }
import io.netty.handler.codec.http2.Http2StreamVisitor;
  private AsciiString lastKnownAuthority;
 */
      Long graceTimeInNanos = null;
        NettyServerHandler.super.close(ctx, ctx.newPromise());
            String.format("Method '%s' is not supported", headers.method()), extraHeaders);
      }
    Preconditions.checkArgument(maxHeaderListSize > 0, "maxHeaderListSize must be positive: %s",
                h2HeadersSize,
     * The grace time between starting graceful shutdown and closing the netty channel,

    KeepAlivePinger(ChannelHandlerContext ctx) {
      Attributes eagAttributes,
        resetStream(ctx, streamId, Http2Error.PROTOCOL_ERROR.code(), ctx.newPromise());
  private final int maxMessageSize;
  static final long GRACEFUL_SHUTDOWN_PING = 0x97ACEF001L;
    try {
      }
  private final long keepAliveTimeInNanos;
    // Set the frame listener on the decoder.
    public void log(ChannelLogLevel level, String messageFormat, Object... args) {
      checkArgument(maxRstCount >= 0, "maxRstCount must be non-negative: %s", maxRstCount);
    checkArgument(maxMessageSize >= 0, "maxMessageSize must be non-negative: %s", maxMessageSize);
import io.grpc.Metadata;
          ctx,
    assert encoder().connection().equals(decoder().connection());
    }
class NettyServerHandler extends AbstractNettyHandler {
        null,
        md.put(InternalStatus.CODE_KEY, cmd.reason());
      try {
import static io.netty.handler.codec.http2.Http2Headers.PseudoHeaderName.AUTHORITY;
        closeStreamWhenDone(promise, stream);
    }
      long maxConnectionIdleInNanos,
          }
      long maxConnectionIdleInNanos,
/**


    }
      NettyServerStream.TransportState stream = serverStream(connection().stream(streamId));
        Status status = Status.RESOURCE_EXHAUSTED.withDescription("Too many pings from client");
      gracefulShutdown.start(ctx);
  }
        transportTracer,
                gracefulShutdown.start(ctx);
      int maxHeaderListSize,
      StatsTraceContext statsTraceCtx =
      if (shouldCloseStreamWithHeaders(cmd, connection())) {
        return null;
      maxConnectionAgeMonitor = ctx.executor().schedule(
        autoFlowControl,
import static io.grpc.netty.NettyServerBuilder.MAX_CONNECTION_AGE_GRACE_NANOS_INFINITE;
      long keepAliveTimeoutInNanos,

import io.grpc.internal.MaxConnectionIdleManager;
 * Licensed under the Apache License, Version 2.0 (the "License");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        settings,
    for (int i = 0; i < serialized.length; i += 2) {
      });
  }
  private final long maxConnectionAgeGraceInNanos;

      return super.writeHeaders(ctx, streamId, headers, padding, endStream, promise);
      }
    Http2Stream stream = connection().stream(streamId);
    private Http2LifecycleManager lifecycleManager;
        logger.warning("Received unexpected ping ack. No ping outstanding");
        respondWithHttpError(ctx, streamId, 404, Status.Code.UNIMPLEMENTED,
        permitKeepAliveWithoutCalls,
    } catch (Throwable e) {
      CharSequence path = headers.path();
    this.maxMessageSize = maxMessageSize;
      pingAckedOrTimeout = true;
      }
    if (maxConnectionAgeInNanos != MAX_CONNECTION_AGE_NANOS_DISABLED) {
  private void respondWithHttpError(
      }
      throws Http2Exception {
    return serverWriteQueue;
import io.netty.handler.codec.http.HttpHeaderNames;
      if (keepAliveManager != null) {
        public void run() {
    logger.log(Level.FINE, "Connection Error", cause);
            gracefulShutdown = new GracefulShutdown("max_idle", null);
        Http2Headers extraHeaders = new DefaultHttp2Headers();
import io.grpc.ChannelLogger;
    Http2Settings settings = new Http2Settings();
        try {
    return eagAttributes;
  }
    public void onSettingsRead(ChannelHandlerContext ctx, Http2Settings settings) {
      PerfMark.attachTag(cmd.stream().tag());
        // netty treats -1 as "no timeout"
 *
          lifecycleManager.onError(ctx, true, tooManyRstStream);
      boolean autoFlowControl,
  }
  }
    super.onConnectionError(ctx, outbound, cause, http2Ex);
      gracefulClose(ctx, (GracefulServerCloseCommand) msg, promise);
      long permitKeepAliveTimeInNanos,
  }

     */
import java.text.MessageFormat;
    try {
  /**
      }
        maxHeaderListSize,
      boolean normalRst
    public void onHeadersRead(ChannelHandlerContext ctx,
      Http2ConnectionEncoder encoder,
      }
      if (serverStream != null) {

 * Copyright 2014 The gRPC Authors
import io.netty.buffer.ByteBuf;
      }
    public void onPingAckRead(ChannelHandlerContext ctx, long data) throws Http2Exception {
      throw tooManyRstStream;
 *
      if (firstSettings) {
          padding, endStream, promise);

import io.netty.handler.codec.http2.Http2FrameWriter;
            }
    }
import io.netty.handler.codec.http2.EmptyHttp2Headers;
  private final TransportTracer transportTracer;
      return padding;
          ctx, false /* isAck */, KEEPALIVE_PING, ctx.newPromise());
      throw newStreamException(streamId, e);
    @CheckForNull
  }
        }
          }
        KeepAliveEnforcer keepAliveEnforcer) {

      List<? extends ServerStreamTracer.Factory> streamTracerFactories,
      System.getProperty("io.grpc.netty.disableConnectionHeaderCheck", "false"));
          ctx.newPromise());
  }
        maxMessageSize);
  public Attributes getEagAttributes() {
      pingFuture = ctx.executor().schedule(
    return stream;
        new IllegalStateException(
        .set(CONTENT_TYPE_HEADER, "text/plain; charset=utf-8");
  public void channelInactive(ChannelHandlerContext ctx) throws Exception {

import static io.grpc.netty.Utils.TE_TRAILERS;
        // Terminate the stream.
   */
  private Attributes attributes;

            return this;
      super(encoder);
      promise.setFailure(e);
      // Throw an exception that will get handled by onStreamError.
        maxConnectionIdleInNanos,
    this.keepAliveTimeoutInNanos = keepAliveTimeoutInNanos;
  protected void onStreamError(ChannelHandlerContext ctx, boolean outbound, Throwable cause,
        keepAliveTimeoutInNanos,
    /** Returns non-{@code null} when the connection should be killed by the caller. */

import static io.netty.handler.codec.http.HttpHeaderNames.CONNECTION;

          respondWithHttpError(ctx, streamId, 400, Status.Code.INTERNAL,
      if (path == null) {
      }
  public void handleProtocolNegotiationCompleted(
      keepAliveManager.onTransportStarted();
        streamTracerFactories,
  }
    encoder = new Http2RstCounterEncoder(encoder, rstStreamCounter);
        streamGone(streamId, promise);
        if (hosts.size() > 1) {
        return;
      long keepAliveTimeInNanos,
      Attributes eagAttributes,
      log.log(toJavaLogLevel(level), message);
      if (path.charAt(0) != '/') {
  @Override
import io.netty.handler.codec.http2.Http2Connection;
      long maxRstPeriodNanos,
      long keepAliveTimeInNanos,

  private void onDataRead(int streamId, ByteBuf data, int padding, boolean endOfStream)
  /**
          transportTracer,
        }
  public void handlerAdded(final ChannelHandlerContext ctx) throws Exception {
      ChannelHandlerContext ctx, SendGrpcFrameCommand cmd, ChannelPromise promise)
  }
import io.netty.util.AsciiString;
        maxConnectionAgeGraceInNanos,
 */
          method);
      long maxConnectionAgeInNanos,
     * {@code null} is unspecified.
      CharSequence contentType = headers.get(CONTENT_TYPE_HEADER);
import io.grpc.internal.LogExceptionRunnable;
      final Status status =
  private Attributes negotiationAttributes;
      if (!keepAliveEnforcer.pingAcceptable()) {
        keepAliveEnforcer,
      super.channelInactive(ctx);
import io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder;
import io.perfmark.PerfMark;
          Status.UNAVAILABLE.withDescription("connection terminated for unknown reason");
    Preconditions.checkArgument(maxHeaderListSize > 0, "maxHeaderListSize must be positive: %s",
  }
            new ForcefulCloseCommand(Status.UNAVAILABLE

      if (stream == null) {
        transportTracer,
      NettyServerHandler.this.onHeadersRead(ctx, streamId, headers);
  private void sendResponseHeaders(ChannelHandlerContext ctx, SendResponseHeadersCommand cmd,
    } else if (msg instanceof CancelServerStreamCommand) {
     */
        .status("" + code)
      }

      public boolean visit(Http2Stream stream) throws Http2Exception {
        = new RstStreamCounter(maxRstCount, maxRstPeriodNanos, ticker);
      AssertionError e =
        @Override
    Http2HeadersDecoder headersDecoder = new GrpcHttp2ServerHeadersDecoder(maxHeaderListSize);
            serverStream.transportReportStatus(status);

      ChannelPromise promise) throws Http2Exception {
        eagAttributes, ticker);
          @Override
            resetStream(ctx, stream.id(), Http2Error.CANCEL.code(), ctx.newPromise());
          CancelServerStreamCommand cmd, Http2Connection conn) {
import com.google.common.base.Ticker;
          PerfMark.attachTag(stream.tag());
            ctx, cmd.stream().id(), headers, /* padding = */ 0, /* endStream = */ true, promise);


import io.netty.buffer.Unpooled;
  private final Attributes eagAttributes;
  @Override
          this,
      final KeepAliveEnforcer keepAliveEnforcer,
  private GracefulShutdown gracefulShutdown;

        onError(ctx, /* outbound= */ true, e);
    private final RstStreamCounter rstStreamCounter;
    this.keepAliveManager = keepAliveManager;
import java.util.concurrent.ScheduledFuture;
  }
    try (TaskCloseable ignore = PerfMark.traceTask("NettyServerHandler.sendGrpcFrame")) {

    promise.setFailure(
      int flowControlWindow,
    final Http2Connection connection = new DefaultHttp2Connection(true);
        }
      throw e;
      String method = path.subSequence(1, path.length()).toString();
  private InternalChannelz.Security securityInfo;
      throw newStreamException(streamId, e);

      long now = ticker.read();
        softLimitHeaderListSize);
        return originalMillis;
    }

    }
    public WriteMonitoringFrameWriter(Http2FrameWriter delegate,
      }

        keepAliveTimeInNanos,
          }
    logger.log(level, "Stream Error", cause);
      try {
    }
      Ticker ticker) {
    if (keepAliveTimeInNanos != SERVER_KEEPALIVE_TIME_NANOS_DISABLED) {
  }

  /** Completed attributes produced by transportReady. */
        rstCount = 1;
        keepAliveManager.onTransportTermination();
import com.google.common.base.Strings;
      throw new AssertionError("Stream does not exist: " + streamId);
import io.netty.handler.codec.http2.Http2HeadersEncoder;
    return newHandler(
    @Override
          if (gracefulShutdown == null) {
    @Override
      if (!HTTP_METHOD.contentEquals(headers.method())) {
      Http2Exception http2Ex) {
      // gracefully shutdown with specified grace time

  WriteQueue getWriteQueue() {
import io.netty.handler.codec.http2.Http2HeadersDecoder;
      }
      // Verify that the Content-Type is correct in the request.
      List<? extends ServerStreamTracer.Factory> streamTracerFactories,
      ChannelFuture pingFuture = encoder().writePing(
      encoder().writeHeaders(ctx, streamId, cmd.headers(), 0, cmd.endOfStream(), promise);
    encoder().writeHeaders(ctx, streamId, headers, 0, false, ctx.newPromise());
      if (stream != null) {
        PerfMark.attachTag(state.tag());
        keepAliveManager.onDataReceived();
  private void gracefulClose(final ChannelHandlerContext ctx, final GracefulServerCloseCommand msg,
  /** Incomplete attributes produced by negotiator. */
      PerfMark.linkIn(cmd.getLink());
    }
            @SuppressWarnings("UnsynchronizedOverridesSynchronized") // No memory accesses
  @Nullable
      // Any streams that are still active must be closed
    Http2FrameWriter frameWriter =
  @Override
          public synchronized Throwable fillInStackTrace() {
import io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder;

        firstSettings = false;
        new ServerChannelLogger(),
        public void operationComplete(ChannelFuture future) throws Exception {
  }
  private WriteQueue serverWriteQueue;
import io.netty.channel.ChannelFutureListener;
        connection().stream(Http2Exception.streamId(http2Ex)));

    Http2FrameLogger frameLogger = new Http2FrameLogger(LogLevel.DEBUG, NettyServerHandler.class);
    String goAwayMessage;
  private void onRstStreamRead(int streamId, long errorCode) throws Http2Exception {

              // Avoid the CPU cycles, since the resets may be a CPU consumption attack
  private final long keepAliveTimeoutInNanos;
    GracefulShutdown(String goAwayMessage,
      NettyServerHandler.this.onRstStreamRead(streamId, errorCode);
        maxHeaderListSize);

      Http2Headers extraHeaders) {

      PerfMark.linkIn(cmd.getLink());

  private void onHeadersRead(ChannelHandlerContext ctx, int streamId, Http2Headers headers)
      NettyServerStream.TransportState stream = serverStream(requireHttp2Stream(streamId));
import java.util.List;
    headers.add(extraHeaders);
import io.grpc.Attributes;

      }
      }

              Status.CANCELLED.withDescription("RST_STREAM received for code " + errorCode));
  void returnProcessedBytes(Http2Stream http2Stream, int bytes) {
      }
      int maxHeaderListSize,
      NettyServerHandler.this.onDataRead(streamId, data, padding, endOfStream);

import io.perfmark.TaskCloseable;
    @Override
        @Override
          md.put(InternalStatus.MESSAGE_KEY, cmd.reason().getDescription());
        maxHeaderListSize,
            authority,
      this.lifecycleManager = lifecycleManager;

  }
        frameReader,
    UniformStreamByteDistributor dist = new UniformStreamByteDistributor(connection);
        keepAliveManager.onDataReceived();
          return;
          ByteBufUtil.writeAscii(ctx.alloc(), goAwayMessage),
        frameWriter,
    private final Ticker ticker;
      ChannelPromise channelUnused,
        channelUnused,
            transportTracer.reportKeepAliveSent();
        stream.inboundDataReceived(data, endOfStream);
      public void onStreamClosed(Http2Stream stream) {
          connection().remote().lastStreamCreated(),
  private void sendGrpcFrame(
    connection().forEachActiveStream(new Http2StreamVisitor() {
        softLimitHeaderListSize,
  }
      maxConnectionIdleManager.start(new Runnable() {
      keepAliveEnforcer.resetCounters();
  }
    return new NettyServerHandler(
    }
      PerfMark.attachTag(cmd.stream().tag());
      // The Http2Stream object was put by AbstractHttp2ConnectionHandler before calling this

      super.onStreamError(ctx, outbound, cause, http2Ex);
import io.netty.channel.ChannelPromise;
      ServerTransportListener transportListener,
      if (keepAliveManager != null) {
          ctx,
      if (endStream) {
 * the context of the Netty Channel thread.
      cancelStream(ctx, (CancelServerStreamCommand) msg, promise);
      Metadata metadata = Utils.convertHeaders(headers);
      }
      ChannelPromise promise) throws Exception {
    respondWithHttpError(ctx, streamId, code, statusCode, msg, EmptyHttp2Headers.INSTANCE);
    Http2FrameReader frameReader = new Http2InboundFrameLogger(
        return Level.FINEST;
  }
        // handshakeTimeout
        } catch (Exception ex) {
  private final List<? extends ServerStreamTracer.Factory> streamTracerFactories;
      // a structured headers frame.
      } else if (data != KEEPALIVE_PING) {
    });
          maxConnectionAgeInNanos,

      }
  private NettyServerStream.TransportState serverStream(Http2Stream stream) {
        new DefaultHttp2FrameReader(headersDecoder), frameLogger);
            @Override
        streamGone(streamId, promise);

      }
import javax.annotation.CheckForNull;
            maxConnectionIdleManager.onTransportActive();
          Http2Error.NO_ERROR.code(),
      return null;
      RstStreamCounter rstStreamCounter,
      ServerTransportListener transportListener,

        new Http2OutboundFrameLogger(new DefaultHttp2FrameWriter(encoder), frameLogger);
            public void run() {
      }
            PerfMark.linkIn(msg.getLink());

      return future;
        }
    @Override
    super.handleProtocolNegotiationCompleted(attrs, securityInfo);
    // init max connection age monitor
  }
  private Throwable connectionError;
    }
            ctx.newPromise());
        http2Stream.setProperty(streamKey, state);
        maxConnectionAgeInNanos,
  /** Temporary workaround for #8674. Fine to delete after v1.45 release, and maybe earlier. */
      Http2Stream stream = connection().stream(streamId);
    try (TaskCloseable ignore = PerfMark.traceTask("NettyServerHandler.sendResponseHeaders")) {
  // configure cmd.wantsHeaders()). The state of the stream also has an influence: we
      throws Http2Exception {
        transportListener,
import io.netty.handler.codec.http2.DecoratingHttp2FrameWriter;
        Http2Headers headers,
      return false;
    this.rstStreamCounter = rstStreamCounter;
        keepAliveTimeoutInNanos,
    }

          gracefulShutdown.secondGoAwayAndClose(ctx);
    promise.addListener(
    }
  }
        maxStreams,
    Http2ConnectionDecoder decoder = new DefaultHttp2ConnectionDecoder(connection, encoder,
    connection.local().flowController(
          new AssertionError("Write called for unexpected type: " + msg.getClass().getName());
      return super.writeHeaders(ctx, streamId, headers, streamDependency, weight, exclusive,
      }
    settings.initialWindowSize(flowControlWindow);
      try (TaskCloseable ignore = PerfMark.traceTask("NettyServerHandler.onDataRead")) {
        short weight,
          }
    encoder = new Http2ControlFrameLimitEncoder(encoder, 10000);
        flowControlWindow,
            }
import io.grpc.internal.TransportTracer;
        return;
      checkNotNull(pingFuture, "pingFuture");
  private static final long GRACEFUL_SHUTDOWN_PING_TIMEOUT_NANOS = TimeUnit.SECONDS.toNanos(10);
      }
        String authority = getOrUpdateAuthority((AsciiString) headers.authority());
    void secondGoAwayAndClose(ChannelHandlerContext ctx) {
    // AsciiString.toString() is internally cached, so subsequent calls will not
          // this should never happen
  private static boolean shouldCloseStreamWithHeaders(
        int streamId,
import io.netty.channel.ChannelHandlerContext;
      }
  }
    }
        extraHeaders.add(HttpHeaderNames.ALLOW, HTTP_METHOD);
      // by Netty. RFC 7540 section 8.1.2.2
  private static final Logger logger = Logger.getLogger(NettyServerHandler.class.getName());
  private final RstStreamCounter rstStreamCounter;
  private static class ServerChannelLogger extends ChannelLogger {
    final KeepAliveEnforcer keepAliveEnforcer = new KeepAliveEnforcer(
 *
import io.netty.handler.codec.http2.Http2ConnectionDecoder;
        eagAttributes,
import io.netty.handler.codec.http2.DefaultHttp2HeadersEncoder;
    decoder().frameListener(new FrameListener());
      }
        Ticker.systemTicker());
  // written.
        gracefulShutdownTimeoutMillis(overriddenGraceTime);
    private final KeepAliveEnforcer keepAliveEnforcer;
      log(level, MessageFormat.format(messageFormat, args));
import io.grpc.InternalChannelz;
import static io.netty.handler.codec.http.HttpHeaderNames.HOST;
      if (pingAckedOrTimeout) {

    @Override
    Preconditions.checkArgument(
        new DefaultHttp2LocalFlowController(connection, DEFAULT_WINDOW_UPDATE_RATIO, true));
        return -1L;
    public ChannelFuture writeData(ChannelHandlerContext ctx, int streamId, ByteBuf data,
   * Returns the given processed bytes back to inbound flow control.
        streamId, Http2Error.INTERNAL_ERROR, cause, Strings.nullToEmpty(cause.getMessage()));
      TransportTracer transportTracer,
      public void onStreamActive(Http2Stream stream) {
    Http2HeadersEncoder encoder = new DefaultHttp2HeadersEncoder(
      if (!GrpcUtil.isGrpcContentType(contentTypeString)) {
      ChannelFuture future = super.writeRstStream(ctx, streamId, errorCode, promise);
import io.netty.handler.codec.http2.Http2ConnectionAdapter;
          // RFC 7230 section 5.4
    public void onPingRead(ChannelHandlerContext ctx, long data) throws Http2Exception {
                + "some intermediate proxy may not support trailers",
        rstStreamCounter,

  private static final class RstStreamCounter {

        keepAliveTimeInNanos,
            attributes,
    @Override
      level = Level.FINE;
      }
    private final long maxRstPeriodNanos;
      lastKnownAuthority = authority;
        if (gracefulShutdown == null) {
    }
      sendGrpcFrame(ctx, (SendGrpcFrameCommand) msg, promise);
        Http2HeadersEncoder.NEVER_SENSITIVE, false, 16, Integer.MAX_VALUE);
import io.netty.handler.codec.http2.Http2ConnectionEncoder;
    try (TaskCloseable ignore = PerfMark.traceTask("NettyServerHandler.onStreamError")) {
    try (TaskCloseable ignore = PerfMark.traceTask("NettyServerHandler.cancelStream")) {
    flowControlPing().onDataRead(data.readableBytes(), padding);
      }
      Http2Stream http2Stream = requireHttp2Stream(streamId);
      gracefulShutdown = new GracefulShutdown(msg.getGoAwayDebugString(), graceTimeInNanos);
      }
      if (maxConnectionAgeMonitor != null) {
    }
     */
    @Override
    } catch (Http2Exception e) {
      long overriddenGraceTime = graceTimeOverrideMillis(savedGracefulShutdownTimeMillis);
    public void onRstStreamRead(ChannelHandlerContext ctx, int streamId, long errorCode)

    this.transportTracer = checkNotNull(transportTracer, "transportTracer");
  @CheckForNull

        rstCount++;
      this.maxRstCount = maxRstCount;
    if (msg instanceof SendGrpcFrameCommand) {
      int maxStreams,
      ChannelPromise promise) {
import io.netty.util.ReferenceCountUtil;
            ctx,
          return true;
        try (TaskCloseable ignore = PerfMark.traceTask("NettyServerHandler.onRstStreamRead")) {
    DefaultHttp2RemoteFlowController controller =
import static com.google.common.base.Preconditions.checkNotNull;
        keepAliveManager.onDataReceived();
import io.netty.handler.codec.http2.Http2Stream;
      int maxStreams,
        decoder, encoder, settings,
      throws Exception {
      StreamException http2Ex) {
    }

        new ChannelFutureListener() {
        flowControlPing().updateWindow();
     * True if ping is Acked or ping is timeout.
    try {
import io.netty.handler.codec.http2.DefaultHttp2Headers;
    public ChannelFuture writeHeaders(ChannelHandlerContext ctx, int streamId, Http2Headers headers,
  private final ServerTransportListener transportListener;
      ChannelPromise channelUnused,
      if (!DISABLE_CONNECTION_HEADER_CHECK && headers.contains(CONNECTION)) {
      int maxMessageSize,
  private final class GracefulShutdown {
        logger.warning(String.format("Expected header TE: %s, but %s is received. This means "
            String.format("Content-Type '%s' is not supported", contentTypeString));
  }
          forcefulClose(ctx, new ForcefulCloseCommand(status), ctx.newPromise());
  InternalChannelz.Security getSecurityInfo() {
      pingFuture.addListener(new ChannelFutureListener() {
    // requested here. But that's an edge case and seems bug-prone.
import io.grpc.ChannelLogger.ChannelLogLevel;
      boolean autoFlowControl,
    public void log(ChannelLogLevel level, String message) {
        int padding, boolean endStream, ChannelPromise promise) {
        flowControlWindow);
    metadata.put(InternalStatus.MESSAGE_KEY, msg);
    @Override
  // HEADERS or a RST_STREAM frame. The caller has some influence over this (they can
      long savedGracefulShutdownTimeMillis = gracefulShutdownTimeoutMillis();
    if (!cmd.wantsHeaders()) {
      // TODO(ejona): Abort the stream by sending headers to help the client with debugging.
          keepAliveTimeInNanos, keepAliveTimeoutInNanos, true /* keepAliveDuringTransportIdle */);
      ChannelHandlerContext ctx, int streamId, int code, Status.Code statusCode, String msg,
  private final long maxConnectionAgeInNanos;
      ChannelHandlerContext ctx, int streamId, int code, Status.Code statusCode, String msg) {

    ByteBuf msgBuf = ByteBufUtil.writeUtf8(ctx.alloc(), msg);
 * you may not use this file except in compliance with the License.
    RstStreamCounter rstStreamCounter
          new Runnable() {
        return;
        if (!hosts.isEmpty()) {
      }
              if (gracefulShutdown == null) {
    } finally {
    super.close(ctx, promise);
          logger.warning("Received GRACEFUL_SHUTDOWN_PING Ack but gracefulShutdown is null");

      decoder().flowController().consumeBytes(http2Stream, bytes);
            "attempting to write to stream " + streamId + " that no longer exists") {

        }
        lastRstNanoTime = now;
        }
    // Create the local flow controller configured to auto-refill the connection window.
                ctx.flush();
          ctx.newPromise());
      }, ctx.executor());
      }
        maxMessageSize,
      default:
      long keepAliveTimeoutInNanos,
      if (Utils.shouldRejectOnMetadataSizeSoftLimitExceeded(
      connection().forEachActiveStream(new Http2StreamVisitor() {

        return;

              h2HeadersSize, softLimitHeaderListSize, maxHeaderListSize)) {

      cmd.stream().transportReportStatus(cmd.reason());
  @Override
        }
        state.onStreamAllocated();
      } else {
    }
            decoder().flowController().initialWindowSize(connection().connectionStream()));

        return;
      try (TaskCloseable ignore = PerfMark.traceTask("NettyServerHandler.onHeadersRead")) {
        }
      maxConnectionIdleManager = null;
    }
        Metadata md = new Metadata();
          keepAliveEnforcer.onTransportIdle();
        } catch (Exception ex2) {
      int softLimitHeaderListSize,
    });
    }
          }
    private long lastRstNanoTime;
      long keepAliveTimeoutInNanos,
            statsTraceCtx);
      } else {
  @Override
        List<CharSequence> hosts = headers.getAll(HOST);
      if (maxConnectionIdleManager != null) {
    }
      }
      ctx.flush();
        NettyServerStream stream = new NettyServerStream(
import io.grpc.ServerStreamTracer;

    return lastKnownAuthority.toString();
    }
        return;
  Throwable connectionError() {
        closeStreamWhenDone(promise, stream);
      keepAliveEnforcer.resetCounters();
    public void onPingTimeout() {
      }
        transportListener.streamCreated(stream, method, metadata);
/*
    } else if (msg instanceof SendResponseHeadersCommand) {
        return Level.FINE;
        channelUnused,
          headers.add(AUTHORITY.value(), hosts.get(0));
        maxRstPeriodNanos,
  @VisibleForTesting
    /**
      ChannelPromise promise) throws Exception {
import io.netty.handler.codec.http2.Http2FrameReader;


  }
    }
  }
          GRACEFUL_SHUTDOWN_PING_TIMEOUT_NANOS,
  public void close(ChannelHandlerContext ctx, ChannelPromise promise) throws Exception {
        encoder,
            public Throwable fillInStackTrace() {
    }
    this.streamTracerFactories = checkNotNull(streamTracerFactories, "streamTracerFactories");
  @VisibleForTesting
  private static final long KEEPALIVE_PING = 0xDEADL;
      sendResponseHeaders(ctx, (SendResponseHeadersCommand) msg, promise);

import io.netty.handler.codec.http2.Http2InboundFrameLogger;
    Preconditions.checkArgument(maxStreams > 0, "maxStreams must be positive: %s", maxStreams);
    connection.remote().flowController(controller);
      TransportTracer transportTracer,
    byte[][] serialized = InternalMetadata.serialize(metadata);
    public int onDataRead(ChannelHandlerContext ctx, int streamId, ByteBuf data, int padding,
    }
        maxConnectionAgeMonitor.cancel(false);
      Http2ConnectionDecoder decoder,
    }
      goAway(
      // frame.
package io.grpc.netty;
    }
        ticker,
import io.grpc.internal.GrpcUtil;
  }
  }
                softLimitHeaderListSize));
      return null;
    } catch (Throwable e) {
      // We want to count "induced" RST_STREAM, where the server sent a reset because of a malformed
  private void respondWithHttpError(
      case WARNING:
        @Override
      } finally {
      Http2Settings settings,

      int maxRstCount,
}
        boolean endOfStream) throws Http2Exception {
      int softLimitHeaderListSize,
    if (serverStream == null && http2Ex.error() == Http2Error.STREAM_CLOSED) {
import io.grpc.internal.KeepAliveManager;
    if (ticker == null) {
    private static final Logger log = Logger.getLogger(ChannelLogger.class.getName());
    RstStreamCounter(int maxRstCount, long maxRstPeriodNanos, Ticker ticker) {
    } else if (!authority.equals(lastKnownAuthority)) {
    // Ideally we'd adjust a pre-existing graceful shutdown's grace period to at least what is
      int maxMessageSize,
      long maxConnectionAgeInNanos,
      this.ctx = ctx;
  }
        boolean endStream) throws Http2Exception {
      // Notify the listener if we haven't already.
        new DefaultHttp2ConnectionEncoder(connection, frameWriter);
    } else if (msg instanceof ForcefulCloseCommand) {
 * You may obtain a copy of the License at

        transportListener,
   */
    this.securityInfo = securityInfo;
      if (data == flowControlPing().payload()) {
    Future<?> pingFuture;
import io.grpc.internal.KeepAliveEnforcer;
  // only try to send HEADERS if the stream exists and hasn't already sent any headers.
    gracefulClose(ctx, new GracefulServerCloseCommand("app_requested"), promise);
  @VisibleForTesting
        return;
      if (keepAliveManager != null) {
      } else if (data == GRACEFUL_SHUTDOWN_PING) {
          new LogExceptionRunnable(new Runnable() {
    metadata.put(InternalStatus.CODE_KEY, statusCode.toStatus());
      }
  }
        }
      TransportTracer transportTracer,
    this.eagAttributes = checkNotNull(eagAttributes, "eagAttributes");
      headers.add(new AsciiString(serialized[i], false), new AsciiString(serialized[i + 1], false));
            }
          if (future.isSuccess()) {
    private final int maxRstCount;
        } else {
import io.netty.handler.codec.http2.DefaultHttp2Connection;


    NettyServerStream.TransportState serverStream = serverStream(
        respondWithHttpError(ctx, streamId, 431, Status.Code.RESOURCE_EXHAUSTED, String.format(
          if (maxConnectionIdleManager != null) {
  private static final boolean DISABLE_CONNECTION_HEADER_CHECK = Boolean.parseBoolean(

    dist.minAllocationChunk(MIN_ALLOCATED_CHUNK); // Increased for benchmarks performance.
    Http2Stream stream = conn.stream(cmd.stream().id());
  private MaxConnectionIdleManager maxConnectionIdleManager;
        teWarningLogged = true;
  private String getOrUpdateAuthority(AsciiString authority) {
      Ticker ticker) {
        try {
      headers.remove(HOST);
      case ERROR:
import static io.grpc.internal.GrpcUtil.SERVER_KEEPALIVE_TIME_NANOS_DISABLED;
      long maxConnectionAgeGraceInNanos,
    @Override
        });
        respondWithHttpError(ctx, streamId, 404, Status.Code.UNIMPLEMENTED,
            ctx.channel(),
    try {
    streamKey = encoder.connection().newKey();
 *     http://www.apache.org/licenses/LICENSE-2.0
          statsTraceCtx,
  @Override
import io.grpc.internal.StatsTraceContext;
      if (maxRstCount == 0) {
          onError(ctx, /* outbound= */ true, ex);
        return;
    }

          }
      // Throw an exception that will get handled by onStreamError.
   * Handler for the Channel shutting down.
      int maxMessageSize,
        ChannelPromise promise) {
  /** Handler for commands sent from the stream. */
import io.netty.handler.codec.http2.DefaultHttp2FrameReader;
  private void forcefulClose(final ChannelHandlerContext ctx, final ForcefulCloseCommand msg,
  }
      this.keepAliveEnforcer = keepAliveEnforcer;
      long maxRstPeriodNanos,
            PerfMark.attachTag(serverStream.tag());
  private final Http2Connection.PropertyKey streamKey;
  private class FrameListener extends Http2FrameAdapter {
    final ChannelHandlerContext ctx;
        attributes = transportListener.transportReady(negotiationAttributes);
      if (contentType == null) {
            gracefulShutdown.start(ctx);
        return true;
        ChannelHandlerContext ctx, int streamId, long errorCode, ChannelPromise promise) {
    }
import io.grpc.Status;
    Metadata metadata = new Metadata();
            public void run() {

    }
    return stream == null ? null : (NettyServerStream.TransportState) stream.getProperty(streamKey);
import io.netty.handler.codec.http2.DefaultHttp2LocalFlowController;
          TimeUnit.NANOSECONDS);
   * Returns the server stream associated to the given HTTP/2 stream object.

    ctx.flush();
import io.netty.channel.ChannelFuture;
  static NettyServerHandler newHandler(
          }
      // send the second GOAWAY with last stream id

     * Sends out first GOAWAY and ping, and schedules second GOAWAY and close.
    Http2ConnectionEncoder encoder =

        encoder().writeRstStream(ctx, cmd.stream().id(), Http2Error.CANCEL.code(), promise);
          NettyServerStream.TransportState serverStream = serverStream(stream);
    transportTracer.setFlowControlWindowReader(new Utils.FlowControlReader(encoder().connection()));

      encoder().writePing(ctx, false /* isAck */, GRACEFUL_SHUTDOWN_PING, ctx.newPromise());
              secondGoAwayAndClose(ctx);
    Long graceTimeInNanos;
    return connectionError;
      super(delegate);
        return;
        permitKeepAliveWithoutCalls, permitKeepAliveTimeInNanos, TimeUnit.NANOSECONDS);
        maxConnectionIdleInNanos,
        maxHeaderListSize);
 * See the License for the specific language governing permissions and
import static io.grpc.netty.NettyServerBuilder.MAX_CONNECTION_IDLE_NANOS_DISABLED;
        boolean exclusive,

      }
      }

      }
    public ChannelFuture writeRstStream(

    }
import com.google.common.base.Preconditions;
        }

    /**
      } catch (Exception e) {
    @Override
import static io.grpc.netty.Utils.HTTP_METHOD;
    public ChannelFuture writeHeaders(ChannelHandlerContext ctx, int streamId, Http2Headers headers,
  @Override
      boolean permitKeepAliveWithoutCalls,
  @CheckForNull
        NettyServerStream.TransportState serverStream = serverStream(stream);
      }
    }
            serverStream(stream).complete();
      Attributes eagAttributes) {
        decoder,
    connectionError = cause;
    if (tooManyRstStream != null) {

      if (keepAliveManager != null) {
      goAway(

  @CheckForNull
      if (!normalRst) {
            @Override
  }
    frameWriter = new WriteMonitoringFrameWriter(frameWriter, keepAliveEnforcer);
      }
    private boolean firstSettings = true;
        int padding, boolean endStream, ChannelPromise promise) {
      int h2HeadersSize = Utils.getH2HeadersSize(headers);
      this.goAwayMessage = goAwayMessage;
    Http2Headers headers = new DefaultHttp2Headers(true, serialized.length / 2)
              return this;
      @Override
          ByteBufUtil.writeAscii(ctx.alloc(), goAwayMessage),
      if (keepAliveManager != null) {
        serverStream.transportReportStatus(Utils.statusFromThrowable(cause));

import static io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.DEFAULT_WINDOW_UPDATE_RATIO;
      throw newStreamException(streamId, e);
    }
      logger.log(Level.WARNING, "Exception in onDataRead()", e);
    @Override
          StatsTraceContext.newServerContext(streamTracerFactories, method, metadata);
    }
    connection.addListener(new Http2ConnectionAdapter() {
  private final KeepAliveEnforcer keepAliveEnforcer;

          = errorCode == Http2Error.NO_ERROR.code() || errorCode == Http2Error.CANCEL.code();
    return Http2Exception.streamError(
        keepAliveManager.onDataReceived();

    } else {
      int softLimitHeaderListSize,
      }

        maxMessageSize,
      Http2FrameWriter frameWriter,


    boolean pingAckedOrTimeout;
      // Now we need to decide how we're going to notify the peer that this stream is closed.
 * Unless required by applicable law or agreed to in writing, software
        int streamDependency,
  }
    } else {
      this.lastRstNanoTime = ticker.read();
    }

      logger.log(Level.WARNING, "Exception in onRstStreamRead()", e);
      if (headers.authority() == null) {
  private KeepAliveManager keepAliveManager;
import io.netty.handler.codec.http2.Http2FrameAdapter;

      int maxRstCount,
          exceptionCaught(ctx, ex);
        respondWithHttpError(ctx, streamId, 415, Status.Code.INTERNAL,
  KeepAliveManager getKeepAliveManagerForTest() {

        throws Http2Exception {
        new DefaultHttp2RemoteFlowController(connection, dist);
  /**
            String.format("Expected path to start with /: %s", path));
    }
      keepAliveManager = new KeepAliveManager(new KeepAlivePinger(ctx), ctx.executor(),
    this.keepAliveEnforcer = checkNotNull(keepAliveEnforcer, "keepAliveEnforcer");
      this.maxRstPeriodNanos = maxRstPeriodNanos;
  /**
  }
      // If possible, it's nice to inform the peer _why_ this stream was cancelled by sending

        return;
            "Expected path but is missing");
      // Delegate to the base class to send a RST_STREAM.
import io.netty.handler.logging.LogLevel;
        @Nullable Long graceTimeInNanos) {
import java.util.concurrent.Future;
import io.grpc.InternalMetadata;
    }
      int flowControlWindow,
        maxRstCount,
        });
  protected void onConnectionError(ChannelHandlerContext ctx, boolean outbound, Throwable cause,
      }

  }
    if (stream == null) {
import io.netty.handler.codec.http2.DecoratingHttp2ConnectionEncoder;
        if (connection.numActiveStreams() == 0) {
    settings.maxConcurrentStreams(maxStreams);
      super.lifecycleManager(lifecycleManager);
          }
      Http2Stream stream = connection().stream(streamId);
        PerfMark.attachTag(stream.tag());
import io.netty.handler.codec.http2.Http2OutboundFrameLogger;
  static NettyServerHandler newHandler(
          logger.log(Level.WARNING, "Exception while propagating exception", ex2);
  public void write(ChannelHandlerContext ctx, Object msg, ChannelPromise promise)

      }


  private static void streamGone(int streamId, ChannelPromise promise) {
            serverStream.transportReportStatus(msg.getStatus());
        goAway(ctx, connection().remote().lastStreamCreated(), Http2Error.ENHANCE_YOUR_CALM.code(),
import static com.google.common.base.Preconditions.checkArgument;
import static io.grpc.netty.NettyServerBuilder.MAX_CONNECTION_AGE_NANOS_DISABLED;
      this.ticker = checkNotNull(ticker, "ticker");
import static io.grpc.netty.Utils.TE_HEADER;
  }
import java.util.logging.Level;

    if (authority == null) {
    switch (level) {
        if (tooManyRstStream != null) {

      @Override
      if (cmd.endOfStream()) {
  }
import java.util.logging.Logger;
        }
      Attributes attrs, InternalChannelz.Security securityInfo) {
  }
  }
    public void lifecycleManager(Http2LifecycleManager lifecycleManager) {
  }
    public void ping() {
      long permitKeepAliveTimeInNanos,
    encoder().writeData(ctx, streamId, msgBuf, 0, true, ctx.newPromise());

import com.google.common.annotations.VisibleForTesting;
    if (maxConnectionIdleInNanos == MAX_CONNECTION_IDLE_NANOS_DISABLED) {
      List<? extends ServerStreamTracer.Factory> streamTracerFactories,
    settings.maxHeaderListSize(maxHeaderListSize);
        if (rstCount > maxRstCount) {
        keepAliveManager.onDataReceived();
        ByteBuf debugData = ByteBufUtil.writeAscii(ctx.alloc(), "too_many_pings");

import io.netty.handler.codec.http2.Http2Settings;
    return keepAliveManager;
    }
      ChannelPromise channelUnused,
      long keepAliveTimeInNanos,

import io.netty.buffer.ByteBufUtil;
      // Throw an exception that will get handled by onStreamError.
    serverWriteQueue = new WriteQueue(ctx.channel());
      // This should never happen.
  private static class WriteMonitoringFrameWriter extends DecoratingHttp2FrameWriter {
        channelUnused,

    } catch (Exception e) {
        softLimitHeaderListSize);
    Http2RstCounterEncoder(Http2ConnectionEncoder encoder, RstStreamCounter rstStreamCounter) {
 * distributed under the License is distributed on an "AS IS" BASIS,
      boolean autoFlowControl,
          stream.transportReportStatus(
      }
import io.netty.handler.codec.http2.Http2Headers;
            TE_TRAILERS, headers.get(TE_HEADER)));
        public boolean visit(Http2Stream stream) throws Http2Exception {
    @Override
    if (maxConnectionIdleManager != null) {
      if (msg.getGraceTimeUnit() != null) {
                "Client Headers of size %d exceeded Metadata size soft limit: %d",
          },
          if (maxConnectionIdleManager != null) {
      encoder().writeData(ctx, streamId, cmd.content(), 0, cmd.endStream(), promise);
  private void closeStreamWhenDone(ChannelPromise promise, Http2Stream stream) {
    this.transportListener = checkNotNull(transportListener, "transportListener");

        forcefulClose(
    } else if (msg instanceof GracefulServerCloseCommand) {
  private Http2Exception newStreamException(int streamId, Throwable cause) {
              }
          ctx.close();
import io.netty.handler.codec.http2.DefaultHttp2FrameWriter;
          Http2Error.NO_ERROR.code(),
    promise.setSuccess();
import io.perfmark.Tag;
      ServerTransportListener transportListener,
    void start(final ChannelHandlerContext ctx) {
      NettyServerStream.TransportState state = new NettyServerStream.TransportState(

    // result in recomputing the String representation of lastKnownAuthority.
    }
  private void cancelStream(ChannelHandlerContext ctx, CancelServerStreamCommand cmd,
import io.grpc.internal.ServerTransportListener;

    private Http2Exception countRstStream() {
    Preconditions.checkArgument(flowControlWindow > 0, "flowControlWindow must be positive: %s",
      if (stream == null) {
          if (serverStream != null) {
  private static final class Http2RstCounterEncoder extends DecoratingHttp2ConnectionEncoder {
    /**
   * Sends the response headers to the client.
        return;
      });
        gracefulShutdownTimeoutMillis(savedGracefulShutdownTimeMillis);
      @Override
          Integer.MAX_VALUE,
        if (serverStream != null) {
      Http2FrameReader frameReader,
    this.maxConnectionAgeGraceInNanos = maxConnectionAgeGraceInNanos;
  @Override
        if (connection.numActiveStreams() == 1) {

      throw new RuntimeException(e);
  // Use a frame writer so that we know when frames are through flow control and actually being
      // Remove the leading slash of the path and get the fully qualified method name
    @Override
      }
    return stream != null && !stream.isHeadersSent();
        encoder().writeHeaders(
    }
        logger.log(Level.FINE, "Window: {0}",
        maxConnectionIdleManager.onTransportTermination();
        }
      long maxConnectionAgeGraceInNanos,

        streamTracerFactories,
          logger.log(Level.WARNING, "Original failure", ex);
      String contentTypeString = contentType.toString();
      // Connection-specific header fields makes a request malformed. Ideally this would be handled
        respondWithHttpError(ctx, streamId, 405, Status.Code.INTERNAL,
    try {
            ctx.flush();
  private boolean teWarningLogged;
            debugData, ctx.newPromise());

        }
      final Http2Connection connection,
      logger.log(Level.WARNING, "Exception in onHeadersRead()", e);
          maxMessageSize,
          }),
      this.rstStreamCounter = rstStreamCounter;
        frameReader);
          ctx.channel().eventLoop(),
            @Override
import io.netty.handler.codec.http2.UniformStreamByteDistributor;
        stream.close();
      maxConnectionIdleManager = new MaxConnectionIdleManager(maxConnectionIdleInNanos);
        NettyServerHandler.this.onDataRead(streamId, Unpooled.EMPTY_BUFFER, 0, endStream);
    }
        Http2Exception tooManyRstStream = rstStreamCounter.countRstStream();
import static io.grpc.netty.Utils.CONTENT_TYPE_HEADER;
      boolean permitKeepAliveWithoutCalls,
      }
    Http2Exception tooManyRstStream = rstStreamCounter.countRstStream();
    if (gracefulShutdown == null) {
   */
    }
        int streamDependency, short weight, boolean exclusive, int padding, boolean endStream,

          try (TaskCloseable ignore = PerfMark.traceTask("NettyServerHandler.forcefulClose")) {
    }
    Preconditions.checkArgument(maxMessageSize > 0, "maxMessageSize must be positive: %s",
