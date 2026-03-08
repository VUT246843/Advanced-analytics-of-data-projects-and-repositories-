      return;
    // Set the frame listener on the decoder.
    @Override

      if (!cmd.stream().isNonExistent()) {
      Status.Code statusCode, String context, long errorCode, byte[] debugData) {
        softLimitHeaderListSize);
            && NettyClientHandler.this.keepAliveManager != null) {
        streamStatus = channelInactiveReason;
                  status = Status.UNAVAILABLE.withCause(cause)
    private boolean firstSettings = true;
    });
      command.stream().setNonExistent();
        int padding, boolean endStream, ChannelPromise promise) {
                stream.getStatsTraceContext().clientOutboundHeaders();
      ChannelPromise promise) {
                Status status = Status.INTERNAL.withDescription("unknown stream for connection");
        }
              Level.WARNING, "Received GOAWAY with ENHANCE_YOUR_CALM. Debug data: {0}", data);
        .set(GrpcAttributes.ATTR_CLIENT_EAG_ATTRS, eagAttributes).build();
  private final String authority;
import io.perfmark.Tag;
}
          status,
    // for the transport
        authorityVerificationStatus = attributes.get(GrpcAttributes.ATTR_AUTHORITY_VERIFIER)
          }
          return;
          command.stream().transportReportStatus(
  }
                    .withCause(future.cause());
        keepAliveManager,
    // Stream 1 is reserved for the Upgrade response, so we should ignore its headers here:
              authorityHeader.toString());

      final Status streamStatus;
        int streamDependency,
      @Override
   */

import io.netty.handler.codec.http2.Http2StreamVisitor;
        maxHeaderListSize,
          if (stream.id() > lastKnownStream) {
    } else {
   */
    return stream;
                + "Initiating graceful shutdown of the connection.");
        // This should only be reachable during onGoAwayReceived, as otherwise
  }
   * The protocol negotiation attributes, available once the protocol negotiation completes;
  /**
    } else if (msg == NOOP_MESSAGE) {
    }
          status = Utils.statusFromThrowable(cause);
    ChannelHandlerContext handlerCtx =
          command.stream().setNonExistent();
        int padding, boolean endStream, ChannelPromise promise) {
   */
  /**
      NettyClientStream.TransportState stream = clientStream(requireHttp2Stream(streamId));
    // set outstanding operation
    close(ctx, promise);
package io.grpc.netty;
      // This is for the only RPCs that are actually covered by the GOAWAY error code. All other
          PerfMark.linkIn(msg.getLink());
  private static class PingCountingFrameWriter extends DecoratingHttp2FrameWriter
    // StreamBufferingEncoder, the stream is created immediately even if the bytes of the HEADERS
      Runnable tooManyPingsRunnable,
    settings.pushEnabled(false);
                  InternalStatus.asRuntimeExceptionWithoutStacktrace(
        });
      logger.log(Level.FINE, "Stream error for unknown stream " + http2Ex.streamId(), cause);
        }
      createStream((CreateStreamCommand) msg, promise);
      int h2HeadersSize = Utils.getH2HeadersSize(headers);
                // unanswered. Ensure that some exception has been delivered consistent with the
import io.netty.handler.codec.http2.Http2FrameAdapter;
        .withDescription(context + ". " + status.getDescription() + debugString);
    settings.maxHeaderListSize(maxHeaderListSize);
              promise.setFailure(cause);
    // stream of failures.
      }
import io.grpc.internal.TransportTracer;
        ChannelPromise promise) {
    @Override
    public void onRstStreamRead(ChannelHandlerContext ctx, int streamId, long errorCode)
      return super.writePing(ctx, ack, data, promise);
    this.lifecycleManager = lifecycleManager;
      // If a debug message was provided, use it.

      // Call the base class to write the HTTP/2 DATA frame.
import io.netty.buffer.ByteBufUtil;
    }
import io.netty.handler.codec.http2.Http2Error;
      public void onStreamClosed(Http2Stream stream) {
          stream.close();
    @Override
      if (channelInactiveReason != null) {
  WriteQueue getWriteQueue() {
  static final Object NOOP_MESSAGE = new Object();
        } else {
import io.netty.handler.codec.http2.Http2InboundFrameLogger;
    checkNotNull(channel, "channel");
                  inUseState.updateObjectInUse(http2Stream, true);
        streamStatus = lifecycleManager.getShutdownStatus();
      int maxHeaderListSize,

   * A message that simply passes through the channel without any real processing. It is useful to
        logger.log(Level.FINE, "Window: {0}",
        GrpcUtil.Http2Error.forCode(errorCode));
      if (keepAliveManager != null) {
  private void goingAway(long errorCode, byte[] debugData) {
    Preconditions.checkNotNull(tooManyPingsRunnable, "tooManyPingsRunnable");
      String authority,
      NettyClientHandler.this.onHeadersRead(streamId, headers, endStream);
    ((WriteBufferingAndExceptionHandler) handlerCtx.handler()).writeBufferedAndRemove(handlerCtx);
    }
    DefaultHttp2RemoteFlowController controller =
                cause = status.asRuntimeException();
        public boolean visit(Http2Stream stream) throws Http2Exception {
    lifecycleManager.notifyGracefulShutdown(finalStatus, disconnectError);
   */
import io.netty.handler.codec.http2.Http2CodecUtil;
    }

      PerfMark.linkIn(cmd.getLink());
        frameWriter,
              }
    @Override

      int flowControlWindow,

    }
        Tag tag = clientStream != null ? clientStream.tag() : PerfMark.createTag();
  void startWriteQueue(Channel channel) {
import io.netty.handler.codec.http2.Http2ConnectionDecoder;

    // While this _should_ be UNAVAILABLE, Netty uses the wrong stream id in the GOAWAY when it
        Status.Code.UNAVAILABLE, "Abrupt GOAWAY closed unsent stream", errorCode, debugData);
    settings.maxConcurrentStreams(0);
   * check if buffers have been drained and test the health of the channel in a single operation.
                    Status.Code.UNAVAILABLE, "GOAWAY closed buffered stream",
                  authorityVerificationStatus, null));
        s = Status.INTERNAL.withDescription(
                  abruptGoAwayStatusConservative, progress, false, new Metadata());
      Supplier<Stopwatch> stopwatchFactory,
        } else {
      return super.writeWindowUpdate(ctx, streamId, windowSizeIncrement, promise);
        NettyClientStream.TransportState clientStream = clientStream(stream);
      stream.transportHeadersReceived(headers, endStream);
        }
      if (keepAliveManager != null) {
    ctx.flush();
    if (debugData != null && debugData.length > 0) {
                  : RpcProgress.REFUSED;
    Http2Settings settings = new Http2Settings();
      }
    } finally {
        new DefaultHttp2RemoteFlowController(connection, dist);
        authority,
    try {
    }
      } else if (connection().local().numActiveStreams() == maxActiveStreams) {
import io.netty.handler.codec.http2.DecoratingHttp2FrameWriter;
        @Override
      http2Stream.setProperty(streamKey, stream);
        if (cause instanceof ClosedChannelException) {
          null, "Connection closed after GOAWAY", errorCode, debugData);
    Http2Stream http2Stream = connection().stream(streamId);
        .addListener(new ChannelFutureListener() {
    settings.initialWindowSize(flowControlWindow);
        }
          }
  }
  private final ClientTransportLifecycleManager lifecycleManager;
      promise.setSuccess();
  /**
  // Returns new unstarted stopwatches
    // Explicitly flush to create any buffered streams before sending GOAWAY.
        maxHeaderListSize,
      command.stream().transportReportStatus(
  }
      new LinkedHashMap<String, Status>() {
import io.netty.handler.codec.http2.Http2FrameReader;
      int softLimitHeaderListSize,
        firstSettings = false;
      ChannelPromise promise) {
      if (reason != null) {
        ticker,
    Http2ConnectionDecoder decoder = new DefaultHttp2ConnectionDecoder(connection, encoder,
        settings,
  /**
        flowControlPing().updateWindow();
          logger.log(
  private final KeepAliveManager keepAliveManager;
      PerfMark.attachTag(cmd.stream().tag());
      ClientTransportLifecycleManager lifecycleManager,
  @Override
 * Client-side Netty handler for GRPC processing. All event handlers are executed entirely within
      }
   */
  private Http2Ping ping;
    // When the HEADERS are not buffered because of MAX_CONCURRENT_STREAMS in
    if (stream != null) {
  public void channelInactive(ChannelHandlerContext ctx) throws Exception {
    try {
    // Get the stream ID for the new stream.
                    e.errorCode(), e.debugData());
                    softLimitHeaderListSize)), true, new Metadata());
import io.grpc.internal.InUseStateAggregator;
        softLimitHeaderListSize,
            stream.close();
      Supplier<Stopwatch> stopwatchFactory,
    } else if (msg instanceof SendGrpcFrameCommand) {
    Http2Stream stream = connection().stream(streamId);
      }
      };
  private void sendGrpcFrame(ChannelHandlerContext ctx, SendGrpcFrameCommand cmd,
    connection.addListener(new Http2ConnectionAdapter() {
      }

      boolean isGet,

          command.stream().transportReportStatus(
  public void close(ChannelHandlerContext ctx, ChannelPromise promise) throws Exception {
    // fails streams due to HPACK failures (e.g., header list too large). To be more conservative,
    return nextStreamId;
          throws Exception {
      @Override

              Throwable cause = future.cause();
      if (s == null) {
    @Override
    }

            if (future.isSuccess()) {
      if (!authorityVerificationStatus.isOk()) {
        lifecycleManager,
  private Status abruptGoAwayStatus;
                StreamBufferingEncoder.Http2GoAwayException e =

    }
      TransportTracer transportTracer,
 * Licensed under the Apache License, Version 2.0 (the "License");
    }
  }
    long data = USER_PING_PAYLOAD;
import io.netty.handler.codec.http2.Http2Exception;
          promise.setFailure(InternalStatus.asRuntimeExceptionWithoutStacktrace(
              "Received unexpected ping ack. Expecting {0}, got {1}",
    } else if (msg instanceof ForcefulCloseCommand) {
    public ChannelFuture writeHeaders(
        channel.pipeline().context(WriteBufferingAndExceptionHandler.class);
                    h2HeadersSize,
import io.perfmark.PerfMark;

  static boolean enablePerRpcAuthorityCheck =
                if (shouldBeCountedForInUse) {
      // Close any open streams
    // are delayed because the OS may have too much buffered and isn't accepting the write. The
                // This delays the in-use state until the I/O completes, which technically may
          Utils.shouldRejectOnMetadataSizeSoftLimitExceeded(
    }
          public boolean visit(Http2Stream stream) throws Http2Exception {
    super.onStreamError(ctx, outbound, cause, http2Ex);

    // there wasn't a protocol error the error code was probably NO_ERROR which is mapped to
    }
   * Sends a PING frame. If a ping operation is already outstanding, the callback in the message is
import io.grpc.netty.GrpcHttp2HeadersUtils.GrpcHttp2ClientHeadersDecoder;
   */
  private void sendPingFrameTraced(ChannelHandlerContext ctx, SendPingCommand msg,
      Status status = statusFromH2Error(null, "RST_STREAM closed stream", errorCode, null);
                // RST_STREAM frame which causes it to purge pending writes from the
import java.nio.channels.ClosedChannelException;
    @Override
        command.stream().transportReportStatus(s, RpcProgress.MISCARRIED, true, new Metadata());
        // the first place, we don't propagate that option here, and it's safe to reset the in-use

import io.netty.buffer.ByteBuf;
    this.attributes = this.attributes.toBuilder().setAll(attributes).build();
    if (ping != null) {
      pingCount = 0;
    PerfMark.event("NettyClientHandler.onDataRead", stream.tag());
          authorityVerificationStatus = Status.UNAVAILABLE.withDescription(
      // "3 strikes" may cause the server to complain, so we limit ourselves to 2 or below.
        softLimitHeaderListSize);
      final int streamId,
    Stopwatch stopwatch = stopwatchFactory.get();

      }
        boolean endOfStream) throws Http2Exception {
 * the context of the Netty Channel thread.
    decoder().frameListener(new FrameListener());
        }
        pingCount++;
            clientStream.transportReportStatus(msg.getStatus(), true, new Metadata());
  }
    // pipeline clears all handlers on channel close.
      }
  private void cancelStream(ChannelHandlerContext ctx, CancelClientStreamCommand cmd,
    Preconditions.checkArgument(flowControlWindow > 0, "flowControlWindow must be positive");
      if (keepAliveManager != null) {
  private final Supplier<Stopwatch> stopwatchFactory;
    if (streamId != Http2CodecUtil.HTTP_UPGRADE_STREAM_ID) {
      final NettyClientStream.TransportState stream,
        // Although streams with CALL_OPTIONS_RPC_OWNED_BY_BALANCER are not marked as "in-use" in
                stream.transportReportStatus(status, RpcProgress.MISCARRIED, true, new Metadata());
    // Create the local flow controller configured to auto-refill the connection window.
    // any outstanding operation
    @Override
    final boolean mayBeHittingNettyBug = errorCode != Http2Error.NO_ERROR.code();

    public void onPingAckRead(ChannelHandlerContext ctx, long ackPayload) throws Http2Exception {
      super.channelInactive(ctx);
                    softLimitHeaderListSize)), true, new Metadata());
      String authority,
    } catch (StatusException e) {
      boolean shouldFail =
      Status authorityVerificationStatus = Status.UNAVAILABLE.withDescription(
  }

 * distributed under the License is distributed on an "AS IS" BASIS,
        // getShutdownThrowable() != null
    try (TaskCloseable ignore = PerfMark.traceTask("NettyClientHandler.cancelStream")) {
        negotiationLogger,
    }
   * Sends the given GRPC frame for the stream.
  private static final Logger logger = Logger.getLogger(NettyClientHandler.class.getName());
import com.google.common.base.Supplier;
    Status finalStatus = statusFromH2Error(
      PerfMark.attachTag(stream.tag());
        return;
      if (data.isReadable()) {
  }

  private static final long USER_PING_PAYLOAD = 1111;
import io.netty.handler.codec.http2.DefaultHttp2Connection;
    writeBufferingAndRemove(ctx().channel());
      stream.transportReportStatus(
    if (http2Stream != null) {
import io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder;
    if (handlerCtx == null) {
    clientWriteQueue = new WriteQueue(channel);
      PerfMark.event("NettyClientHandler.onHeadersRead", stream.tag());
    // Create an intermediate promise so that we can intercept the failure reported back to the
    public void onPingRead(ChannelHandlerContext ctx, long data) throws Http2Exception {
  }
            } else {

          return true;
      Http2Exception http2Ex) {
      ClientTransportLifecycleManager lifecycleManager,
import io.grpc.Attributes;
      encoder().writeData(ctx, cmd.stream().id(), cmd.content(), 0, cmd.endStream(), promise);
import io.netty.handler.codec.http2.Http2Settings;
      @Override
    // response to a read. Also, the call stack is rather shallow at this point
        && ((StreamBufferingEncoder) encoder()).numBufferedStreams() == 0;
   * last known stream. May only be called during a read.




   * Handler for commands sent from the stream.
        new StreamBufferingEncoder(
  /**
          lifecycleManager.getShutdownStatus(), RpcProgress.MISCARRIED, true, new Metadata());
    }

              RpcProgress progress = mayBeHittingNettyBug
    }
          if (clientStream != null) {

          String data = new String(debugDataBytes, UTF_8);
      decoder().flowController().consumeBytes(stream, bytes);
    return statusCode.toStatus()
        pingLimiter,
import io.grpc.StatusException;
import static io.netty.util.CharsetUtil.UTF_8;
    public ChannelFuture writeHeaders(
              Status.UNAVAILABLE, RpcProgress.PROCESSED, true, new Metadata());
  }
        stream.transportReportStatus(Status.RESOURCE_EXHAUSTED

        eagAttributes,
            && NettyClientHandler.this.keepAliveManager != null) {
   */
            if (clientStream != null) {
      if (!connection().goAwaySent()) {
              // The http2Stream will be null in case a stream buffered in the encoder
  @Override
  }
    close(ctx, promise);
      return super.writeHeaders(ctx, streamId, headers, padding, endStream, promise);
                // been notified of cancellation so there is nothing to do.
 * See the License for the specific language governing permissions and
import io.grpc.InternalStatus;
      NettyClientHandler.this.onRstStreamRead(streamId, errorCode);
    }
                    "Server Status + Trailers of size %d exceeded Metadata size soft limit: %d",
                                  ? "" : " This will be an error in the future."),
      // RPCs were not observed by the remote and so should be UNAVAILABLE.
  @Override
  private NettyClientHandler(
          }
import io.grpc.internal.ClientStreamListener.RpcProgress;
    } catch (Http2Exception e) {
      });
  @Override
      Attributes eagAttributes,
      Runnable tooManyPingsRunnable,
      @Nullable KeepAliveManager keepAliveManager,

    ChannelPromise tempPromise = ctx().newPromise();
  /**
  }
        /* channelUnused= */ null,
        negotiationLogger,
  @Override
  private Status channelInactiveReason;
        peerVerificationResults.put(authorityHeader.toString(), authorityVerificationStatus);

            "Failed due to abrupt GOAWAY, but can't find GOAWAY details");
    Preconditions.checkNotNull(eagAttributes, "eagAttributes");
        transportTracer,
import io.netty.handler.codec.http2.Http2FrameLogger;
    if (keepAliveManager != null) {
                      .withDescription("Connection closed while stream is buffered");
      ping.failed(s);
    }
/*
          SimpleDisconnectError.UNKNOWN);
        ChannelHandlerContext ctx, int streamId, Http2Headers headers,
    Preconditions.checkNotNull(connection, "connection");
      }

            if (clientStream != null) {
    // TODO(ejona): determine if the need to flush is a bug in Netty

      if (streamId > lastStreamId || connection().local().numActiveStreams() == maxActiveStreams) {
 * You may obtain a copy of the License at
        }
      int softLimitHeaderListSize) {
import io.netty.handler.codec.http2.DefaultHttp2HeadersEncoder;
        null, "Abrupt GOAWAY closed sent stream", errorCode, debugData);
          ping = null;
              clientStream.transportReportStatus(
              if (http2Stream != null) {
          public void operationComplete(ChannelFuture future) throws Exception {
      } else {
      throw new RuntimeException(e);
      Http2Exception.StreamException http2Ex) {
    }
import io.netty.handler.logging.LogLevel;
        boolean exclusive,
        negotiationLogger,
        autoFlowControl,
      NettyClientHandler.this.onDataRead(streamId, data, padding, endOfStream);

  protected void onStreamError(ChannelHandlerContext ctx, boolean outbound, Throwable cause,
      } else {
        pingCounter,
import java.util.LinkedHashMap;
import io.netty.handler.codec.http2.Http2Stream;
import javax.annotation.Nullable;
import io.netty.handler.codec.http2.Http2HeadersDecoder;
    try {
              // retries, but only if something else caused a connection failure.

   */
  private void onDataRead(int streamId, ByteBuf data, int padding, boolean endOfStream) {
          command.stream().setNonExistent();
   * the creation request is queued.
            decoder().flowController().initialWindowSize(connection().connectionStream()));


   */
                  "Authority verifier not found to verify authority");
  protected boolean isGracefulShutdownComplete() {
    frameReader = new Http2InboundFrameLogger(frameReader, frameLogger);
        if (attributes.get(GrpcAttributes.ATTR_AUTHORITY_VERIFIER) == null) {
      PingLimiter pingLimiter,
    DisconnectError disconnectError = new GoAwayDisconnectError(
      return;
    // it is better than nothing.
      sendGrpcFrame(ctx, (SendGrpcFrameCommand) msg, promise);
    // Parent class will shut down the Channel
    }
    if (msg instanceof CreateStreamCommand) {
  private final Map<String, Status> peerVerificationResults =

    if (keepAliveManager != null) {
    try (TaskCloseable ignore = PerfMark.traceTask("NettyClientHandler.createStream")) {
  }
    @Override
    flowControlPing().onDataRead(data.readableBytes(), padding);
            "stream id: " + streamId + ", GOAWAY Last-Stream-ID:" + lastStreamId);
    if (connection().goAwayReceived()) {
          false /*stop delivery*/,
      int flowControlWindow,
        decoder,
        encoder,
    // ping != null above.
      }
 *
    public ChannelFuture writeWindowUpdate(
        protected void handleNotInUse() {
    Http2HeadersEncoder encoder = new DefaultHttp2HeadersEncoder(
            .withDescription(

  }
    }
    } else if (msg instanceof GracefulCloseCommand) {
        logger.fine("Stream IDs have been exhausted for this connection. "
        @Override
  private void gracefulClose(ChannelHandlerContext ctx, GracefulCloseCommand msg,
      Http2Settings settings,
import io.grpc.internal.GoAwayDisconnectError;
              lifecycleManager.getShutdownStatus(), null));
        protected void handleInUse() {
    UniformStreamByteDistributor dist = new UniformStreamByteDistributor(connection);
    logger.log(Level.FINE, "Caught a connection error", cause);
    connection().forEachActiveStream(new Http2StreamVisitor() {
        Throwable cause = future.cause();
        if (errorCode == Http2Error.ENHANCE_YOUR_CALM.code()) {
      Http2ConnectionDecoder decoder,
  }
                Status status = lifecycleManager.getShutdownStatus();
import io.grpc.Metadata;
    Preconditions.checkArgument(maxHeaderListSize > 0, "maxHeaderListSize must be positive");
    clientWriteQueue.drainNow();
      promise.setFailure(e);
      final Runnable tooManyPingsRunnable,
                  authorityVerificationStatus, null));
        command.stream().setNonExistent();
  InternalChannelz.Security getSecurityInfo() {
import io.netty.handler.codec.http2.Http2ConnectionAdapter;
        if (p.payload() == ackPayload) {
    public void onSettingsRead(ChannelHandlerContext ctx, Http2Settings settings) {
    }
    }
import io.netty.handler.codec.http2.Http2FrameWriter;
      ChannelPromise promise) throws Exception {
    // we assume any sent streams may be related to the GOAWAY. This should rarely impact users
    stream.setId(streamId);
    transportTracer.setFlowControlWindowReader(new Utils.FlowControlReader(connection));
          lifecycleManager.notifyInUse(false);
    stream.transportDataReceived(data, endOfStream);

        // Report status to the application layer for any open streams
    flush(ctx);
      Ticker ticker,
      int softLimitHeaderListSize,
        if (connection().numActiveStreams() == 1
      final boolean shouldBeCountedForInUse,
        // Should be impossible, but handle pseudo-gracefully

import io.netty.channel.ChannelFuture;
    if (nextStreamId < 0) {
 * you may not use this file except in compliance with the License.
      if (ackPayload == flowControlPing().payload()) {
import com.google.common.base.Preconditions;
      debugString = ", debug data: " + new String(debugData, UTF_8);
    Preconditions.checkArgument(maxHeaderListSize > 0, "maxHeaderListSize must be positive");

      statusCode = status.getCode();
import io.grpc.ChannelLogger;
  private class FrameListener extends Http2FrameAdapter {
    int streamId;
import io.grpc.internal.SimpleDisconnectError;
   * Handler for an inbound HTTP/2 RST_STREAM frame, terminating a stream.
    super.close(ctx, promise);
    Preconditions.checkNotNull(lifecycleManager, "lifecycleManager");
      public void operationComplete(ChannelFuture future) throws Exception {
      command.stream().setNonExistent();
      ClientTransportLifecycleManager lifecycleManager,
      pingCount = 0;
   * registered to be called when the existing operation completes, and no new frame is sent.
      } else if (shouldFail) {
    }
        autoFlowControl,
    return stream == null ? null : (NettyClientStream.TransportState) stream.getProperty(streamKey);
    PingCountingFrameWriter pingCounter;
import io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder;
                          enablePerRpcAuthorityCheck
              Http2Stream http2Stream = connection().stream(streamId);
    // Use a new promise to prevent calling the callback twice on write failure: here and in
      KeepAliveManager keepAliveManager,
    public void onHeadersRead(ChannelHandlerContext ctx,
              } else if (cause instanceof StreamBufferingEncoder.Http2ChannelClosedException) {
  private NettyClientStream.TransportState clientStream(Http2Stream stream) {
        boolean endStream) throws Http2Exception {
  private static final Status EXHAUSTED_STREAMS_STATUS =
        stream.transportReportStatus(Status.RESOURCE_EXHAUSTED
import com.google.common.base.Ticker;
        inUseState.updateObjectInUse(stream, false);
                  authorityVerificationStatus, RpcProgress.PROCESSED, true, new Metadata());
              ? RpcProgress.REFUSED : RpcProgress.PROCESSED,
      Ticker ticker) {
import io.grpc.internal.GrpcAttributes;
              // abruptGoAwayStatusConservative. This does reduce our ability to perform transparent

        }
    return lifecycleManager;
  public Attributes getEagAttributes() {
          transportTracer.reportKeepAliveSent();
        ChannelHandlerContext ctx, int streamId, int windowSizeIncrement, ChannelPromise promise) {
      try {
        Http2Headers headers,
   */
  }
      Attributes eagAttributes,
    // application.
      public void onStreamActive(Http2Stream stream) {
  Attributes getAttributes() {
  public String getAuthority() {
      final ChannelPromise promise) {
    Http2Connection connection = new DefaultHttp2Connection(false);
          ping = null;
    }
  private InternalChannelz.Security securityInfo;
      keepAliveManager.onDataReceived();
          @Override
import java.util.logging.Level;
    connection.remote().flowController(controller);
    promise.addListener(new ChannelFutureListener() {
  }
  }
      }
      TransportTracer transportTracer,
    this.keepAliveManager = keepAliveManager;

    }
      ChannelPromise promise) {
        byte[] debugDataBytes = ByteBufUtil.getBytes(debugData);
    // but before termination. After termination, messages will no longer arrive because the
  }
        connection,
      Status authorityVerificationStatus = peerVerificationResults.get(
  }
    // gracefully shut down the connection with two GOAWAYs. gRPC servers generally send a PING
    StreamBufferingEncoder encoder =
    try (TaskCloseable ignore = PerfMark.traceTask("NettyClientHandler.sendGrpcFrame")) {
    lifecycleManager.notifyShutdown(Utils.statusFromThrowable(cause),
      final Http2Connection connection,
  }
/**
  }
              // RpcProgress _should_ be REFUSED, but are being conservative. See comment for
  public void handleProtocolNegotiationCompleted(
                stream.transportReportStatus(status, RpcProgress.MISCARRIED, true, new Metadata());
      promise.setFailure(InternalStatus.asRuntimeExceptionWithoutStacktrace(
      stream.transportReportStatus(Utils.statusFromThrowable(cause), false, new Metadata());
      PerfMark.linkIn(command.getLink());
  static NettyClientHandler newHandler(
    } else if (msg instanceof CancelClientStreamCommand) {
      }
    promise.setSuccess();


import io.grpc.InternalChannelz;
  /**
  private Attributes attributes;
          return;

    }
      new InUseStateAggregator<Http2Stream>() {
  private void createStream(CreateStreamCommand command, ChannelPromise promise)
    return eagAttributes;
    streamKey = connection.newKey();
      }
   */
        ticker,
      ping = null;
   * Attempts to create a new stream from the given command. If there are too many active streams,
      throw new AssertionError("Stream does not exist: " + streamId);
    Preconditions.checkNotNull(authority, "authority");
    } else if (msg instanceof SendPingCommand) {
      }
      } else if (streamId > lastStreamId) {
 */
        promise.setSuccess();
            }
          throws Exception {
      // Stream IDs have been exhausted for this connection. Fail the promise immediately.
    Http2FrameWriter frameWriter = new DefaultHttp2FrameWriter(encoder);
        lifecycleManager.notifyReady();
  @Override
        keepAliveManager.onDataReceived();
   * Handler for an inbound HTTP/2 DATA frame.
    CharSequence authorityHeader = command.headers().authority();
        int padding,
      }
    this.attributes = Attributes.newBuilder()
    // UNAVAILABLE. https://github.com/netty/netty/issues/10670

          return size() > 100;
        ChannelHandlerContext ctx, boolean ack, long data, ChannelPromise promise) {
        // state for them, which will be a cheap no-op.
    }
      return super.writeData(ctx, streamId, data, padding, endStream, promise);
          logger.log(Level.WARNING, String.format("%s.%s",
                http2Stream.setProperty(streamKey, stream);
      return;
        stopwatchFactory,
import io.netty.handler.codec.http2.UniformStreamByteDistributor;
                // This process has been observed to fail in some circumstances, leaving listeners

    // This leaves a hole when MAX_CONCURRENT_STREAMS is reached, as http2Stream will be null, but
                String.format(
    @Override
        authority,
    this.stopwatchFactory = stopwatchFactory;
        if (future.isSuccess()) {
    return authority;
    return super.isGracefulShutdownComplete()
    return newHandler(
                // Attach the client stream to the HTTP/2 stream object as user data.
      int maxHeaderListSize,
      @Override
      boolean autoFlowControl,
    Http2FrameLogger frameLogger = new Http2FrameLogger(LogLevel.DEBUG, NettyClientHandler.class);
        keepAliveManager,
  public void write(ChannelHandlerContext ctx, Object msg, ChannelPromise promise)
          return true;
    public int onDataRead(ChannelHandlerContext ctx, int streamId, ByteBuf data, int padding,
import static io.netty.util.internal.ObjectUtil.checkNotNull;
import com.google.common.base.Stopwatch;
import io.grpc.internal.GrpcUtil;
        SimpleDisconnectError.SOCKET_ERROR);
      boolean autoFlowControl,
        transportTracer,
      // The connection is going away (it is really the GOAWAY case),
 *     http://www.apache.org/licenses/LICENSE-2.0
        });
    // Try to allocate as many in-flight streams as possible, to reduce race window of
        try (TaskCloseable ignore = PerfMark.traceTask("NettyClientHandler.forcefulClose")) {
        return;
                if (status == null) {
      }
      }
    // write promise is also delayed until flush(). However, we need to associate the netty stream
  /**
    if (ping != null) {
    frameWriter = new Http2OutboundFrameLogger(frameWriter, frameLogger);
            status = Status.UNKNOWN.withDescription("Ping failed but for unknown reason.")
    @Override
        if (ping == finalPing) {
        @Override

    super.handleProtocolNegotiationCompleted(attributes, securityInfo);
import io.netty.handler.codec.http2.Http2Connection;
        logger.warning("Received unexpected ping ack. No ping outstanding");
  /** If {@code statusCode} is non-null, it will be used instead of the http2 error code mapping. */
      };
      lifecycleManager.notifyShutdown(
  /**
    final Http2Ping finalPing = ping;
import java.util.concurrent.Executor;
                  ? RpcProgress.PROCESSED
    Preconditions.checkNotNull(frameReader, "frameReader");
   */
    NettyClientStream.TransportState stream = command.stream();
      ChannelLogger negotiationLogger,
            tooManyPingsRunnable.run();
    this.authority = authority;
          NettyClientHandler.this.keepAliveManager.onTransportActive();
  private void onHeadersRead(int streamId, Http2Headers headers, boolean endStream) {
      lifecycleManager.notifyShutdown(status, SimpleDisconnectError.UNKNOWN);
import io.netty.handler.codec.http2.Http2ConnectionEncoder;
import io.grpc.Status;
      streamId = incrementAndGetNextStreamId();
    }
      cancelStream(ctx, (CancelClientStreamCommand) msg, promise);
    NettyClientStream.TransportState stream = clientStream(connection().stream(streamId));
  private Http2Stream requireHttp2Stream(int streamId) {
  }
            new DefaultHttp2ConnectionEncoder(connection, frameWriter));
    // after the first GOAWAY, so they can very precisely detect when the GOAWAY has been
  private final InUseStateAggregator<Http2Stream> inUseState =
  /**
import java.util.Map;
                // Otherwise, the stream has been cancelled and Netty is sending a
      if (shouldFail && endStream) {
    super(
  @Override
      gracefulClose(ctx, (GracefulCloseCommand) msg, promise);
          lifecycleManager.notifyInUse(true);
    if (stream == null) {
    PingCallback callback = msg.callback();
        decoder,
      Ticker ticker) {
        pingCount = 0;
    try {
    abruptGoAwayStatus = statusFromH2Error(
      ChannelPromise promise) throws Exception {
  private final TransportTracer transportTracer;
import io.grpc.internal.KeepAliveManager;
 * Copyright 2014 The gRPC Authors
import io.grpc.internal.Http2Ping;
        frameReader);
  static NettyClientHandler newHandler(
    return attributes;
   */

        }
                  authorityVerificationStatus, RpcProgress.PROCESSED, true, new Metadata());
      if (!ack) {
      }
  }

   * Returns the given processed bytes back to inbound flow control.



          streamId, stream, headers, command.isGet(), command.shouldBeCountedForInUse(), promise);
    encoder().writePing(ctx, false, USER_PING_PAYLOAD, promise);
        lifecycleManager.notifyTerminated(status, SimpleDisconnectError.UNKNOWN);
    if (lifecycleManager.notifyShutdown(finalStatus, disconnectError)) {
    // https://github.com/grpc/grpc-java/issues/2562 . To be of any help, the server has to
    if (!authority.contentEquals(authorityHeader)) {
                          authorityVerificationStatus, null));
      int lastStreamId = connection().local().lastStreamKnownByPeer();
    ping = new Http2Ping(data, stopwatch);
        "softLimitHeaderListSize must be positive");
        return;
    }
              h2HeadersSize, softLimitHeaderListSize, maxHeaderListSize);
  private void onRstStreamRead(int streamId, long errorCode) {
        new DefaultHttp2LocalFlowController(connection, DEFAULT_WINDOW_UPDATE_RATIO, true));
      PerfMark.linkIn(cmd.getLink());
    NettyClientStream.TransportState stream = cmd.stream();
        stopwatchFactory,
  }
  /**
import io.netty.handler.codec.http2.Http2OutboundFrameLogger;



        flowControlWindow,

    if (statusCode == null) {
      public boolean visit(Http2Stream stream) throws Http2Exception {
    }
    // NettyClientTransport.ping(). It may appear strange, but it will behave the same as if
    }
      channelInactiveReason = statusFromH2Error(
              // was canceled via RST_STREAM.

      }
        attributes = lifecycleManager.filterAttributes(attributes);
      return super.writeHeaders(ctx, streamId, headers, streamDependency, weight, exclusive,
      } else {
  @Override
  }
      sendPingFrameTraced(ctx, msg, promise);

        keepAliveManager.onDataReceived();
  void returnProcessedBytes(Http2Stream stream, int bytes) {
      Status reason = cmd.reason();
      command.stream().transportReportStatus(
        tooManyPingsRunnable,
    try (TaskCloseable ignore = PerfMark.traceTask("NettyClientHandler.sendPingFrame")) {
            resetStream(ctx, stream.id(), Http2Error.CANCEL.code(), ctx.newPromise());
      return padding;
  private final Http2Connection.PropertyKey streamKey;
                }
      boolean autoFlowControl,
      return;
  private final Attributes eagAttributes;
        keepAliveManager.onTransportTermination();

    // since the main time servers should use abrupt GOAWAYs if there is a protocol error, and if
          promise.setFailure(InternalStatus.asRuntimeExceptionWithoutStacktrace(

        }
      // This should never happen.
  private void cancelPing(Status s) {
            }
      if (firstSettings) {
    Http2FrameReader frameReader = new DefaultHttp2FrameReader(headersDecoder);
   * Gets the client stream associated to the given HTTP/2 stream object.
          logger.log(Level.WARNING,
 *
  }
  }

                // be later than we would like.
      ChannelLogger negotiationLogger,
      command.stream().setNonExistent();
    private int pingCount;
      Attributes attributes, InternalChannelz.Security securityInfo) {
  }
              + "Initiating graceful shutdown of the connection.");
    return new NettyClientHandler(
        maxHeaderListSize,
    this.securityInfo = securityInfo;
      // Note: no need to flush since this is handled by the outbound flow controller.
    }
    encoder().writeHeaders(ctx(), streamId, headers, 0, isGet, tempPromise)
    this.eagAttributes = eagAttributes;
    public ChannelFuture writePing(
    }
  }
        Status.Code.UNAVAILABLE, "GOAWAY shut down transport", errorCode, debugData);
  private int incrementAndGetNextStreamId() throws StatusException {
    dist.minAllocationChunk(MIN_ALLOCATED_CHUNK); // Increased for benchmarks performance.
      // Initiate a graceful shutdown if we haven't already.
import static io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.DEFAULT_WINDOW_UPDATE_RATIO;

    }
    // Don't check lifecycleManager.getShutdownStatus() since we want to allow pings after shutdown
      throw new AssertionError("Write called for unexpected type: " + msg.getClass().getName());
  private void createStreamTraced(
    // Close the stream with a status that contains the cause.
    if (lifecycleManager.getShutdownStatus() != null) {
import io.netty.handler.codec.http2.Http2HeadersEncoder;
  /**
        short weight,
        finalPing.failed(status);
   * Handler for a GOAWAY being received. Fails any streams created after the

      Attributes eagAttributes,
        eagAttributes,
        ticker);
   * otherwise returns {@code Attributes.EMPTY}.
      // just terminate the stream now.
        autoFlowControl,
    public ChannelFuture writeData(
      implements AbstractNettyHandler.PingLimiter {
        }
import io.perfmark.TaskCloseable;
        connection().forEachActiveStream(new Http2StreamVisitor() {
              if (cause instanceof StreamBufferingEncoder.Http2GoAwayException) {
                    (StreamBufferingEncoder.Http2GoAwayException) cause;

            return true;
        promise.setFailure(s.asRuntimeException());
        ChannelHandlerContext ctx, int streamId, ByteBuf data, int padding, boolean endStream,
    super.onConnectionError(ctx, outbound, cause, http2Ex);
  protected void onConnectionError(ChannelHandlerContext ctx,  boolean outbound, Throwable cause,
              } else {
    public boolean isPingAllowed() {
  private void forcefulClose(final ChannelHandlerContext ctx, final ForcefulCloseCommand msg,
      Supplier<Stopwatch> stopwatchFactory,

                promise.setFailure(status.asRuntimeException());
    });
  private void sendPingFrame(ChannelHandlerContext ctx, SendPingCommand msg,
 *
import io.netty.handler.codec.http2.DefaultHttp2FrameWriter;
          Status.UNAVAILABLE.withDescription("Stream IDs have been exhausted");
      KeepAliveManager keepAliveManager,
                          authorityVerificationStatus.getDescription(),
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    Http2Headers headers = command.headers();
        }
        cancelPing(lifecycleManager.getShutdownStatus());
      Status status = Status.UNAVAILABLE.withDescription("Network closed for unknown reason");
import io.netty.handler.codec.http2.DefaultHttp2LocalFlowController;
        }
  }
    if (stream != null) {
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelPromise;

import io.grpc.internal.ClientTransport.PingCallback;
    }
      @Override
    // Delegate to the base class to send a RST_STREAM.
        tooManyPingsRunnable,
      // check metadata size vs soft limit
      logger.fine("Network channel is closed");
        }
            NettyClientStream.TransportState clientStream = clientStream(stream);

    @Override
          }
   * Handler for the Channel shutting down.
      public void onGoAwayReceived(int lastStreamId, long errorCode, ByteBuf debugData) {
      PerfMark.linkIn(msg.getLink());
      pingCount = 0;
        if (!authorityVerificationStatus.isOk() && !enablePerRpcAuthorityCheck) {
    }
      int maxHeaderListSize,
    }
    ping.addCallback(callback, executor);
          p.complete();
 * Unless required by applicable law or agreed to in writing, software
        Status status = lifecycleManager.getShutdownStatus();
  private WriteQueue clientWriteQueue;
      super(delegate);
    frameWriter = pingCounter = new PingCountingFrameWriter(frameWriter);

        }
                    "Server Headers of size %d exceeded Metadata size soft limit: %d",
          @Override
 */
                String.format(
import java.util.logging.Logger;
      ChannelLogger negotiationLogger,
      Http2Ping p = ping;
      TransportTracer transportTracer,
import com.google.common.annotations.VisibleForTesting;
        if (enablePerRpcAuthorityCheck) {
  /**
      return;
                // flow-controller and delete the http2Stream. The stream listener has already
              "Missing authority header");
    Status status = GrpcUtil.Http2Error.statusForCode(errorCode);
        settings,
  }
      int maxActiveStreams = connection().local().maxActiveStreams();
    }

  ClientTransportLifecycleManager getLifecycleManager() {

      forcefulClose(ctx, (ForcefulCloseCommand) msg, promise);
  private Status statusFromH2Error(
      keepAliveManager.onDataReceived();
  @VisibleForTesting
    });
              clientStream.transportReportStatus(streamStatus, false, new Metadata());
   * Status used when the transport has exhausted the number of streams.
      ctx.write(Unpooled.EMPTY_BUFFER, promise);

          Status.UNAVAILABLE.withDescription("Transport closed for unknown reason"),
    } else {
    NettyClientStream.TransportState stream = clientStream(requireHttp2Stream(streamId));
    int nextStreamId = connection().local().incrementAndGetNextStreamId();
        encoder().writeRstStream(ctx, stream.id(), Http2Error.CANCEL.code(), promise);

          NettyClientHandler.this.keepAliveManager.onTransportIdle();
        @Override

          if (status == null) {
    if (authorityHeader == null) {
    String debugString = "";

    promise = ctx().newPromise();
          return;
      createStreamTraced(
    }
          padding, endStream, promise);
    // we only allow one outstanding ping at a time, so just add the callback to
  }

              }
  }

                // implied RST_STREAM result above.
      sendPingFrame(ctx, (SendPingCommand) msg, promise);
        close(ctx(), ctx().newPromise());
    // Only allow graceful shutdown to complete after all pending streams have completed.
 * limitations under the License.
      logger.fine("Stream IDs have been exhausted for this connection. "
    connection.local().flowController(
    lifecycleManager.notifyShutdown(msg.getStatus(), SimpleDisconnectError.SUBCHANNEL_SHUTDOWN);
        s = s.augmentDescription("At MAX_CONCURRENT_STREAMS limit. limit: " + maxActiveStreams);
    final int lastKnownStream = connection().local().lastStreamKnownByPeer();
      } finally {
      if (keepAliveManager != null) {
  @Override
      throw new RuntimeException(e);
    Http2Connection connection = encoder.connection();
          if ("too_many_pings".equals(data)) {
    //
import io.netty.channel.ChannelHandlerContext;
    final Status abruptGoAwayStatusConservative = statusFromH2Error(
      connection().forEachActiveStream(new Http2StreamVisitor() {
  }
    Executor executor = msg.executor();

              authorityVerificationStatus, null));
                stream.setHttp2Stream(http2Stream);
    }
      Http2ConnectionEncoder encoder,
            NettyClientStream.TransportState clientStream = clientStream(stream);
    stopwatch.start();
  static void writeBufferingAndRemove(Channel channel) {
      Http2FrameWriter frameWriter,
      String authority,
      ChannelPromise promise) {
  }
        protected boolean removeEldestEntry(Map.Entry<String, Status> eldest) {

      Status s = abruptGoAwayStatus;
  }
    } catch (Http2Exception e) {
    // No need to verify authority for the rpc outgoing header if it is same as the authority
      } else if (p != null) {
      if (authorityVerificationStatus == null) {
   */
      }

      }
              new Object[] {p.payload(), ackPayload});
    }
                }
    NettyClientStream.TransportState stream = clientStream(connection().stream(http2Ex.streamId()));
      throw EXHAUSTED_STREAMS_STATUS.asException();
    // and then write the ping
    }
      Http2FrameReader frameReader,
        ChannelHandlerContext ctx, int streamId, Http2Headers headers,
                    h2HeadersSize,
import io.netty.channel.Channel;
      promise.setFailure(InternalStatus.asRuntimeExceptionWithoutStacktrace(
import io.netty.handler.codec.http2.DefaultHttp2FrameReader;
      ping.addCallback(callback, executor);
        int streamDependency, short weight, boolean exclusive,
      GrpcUtil.getFlag("GRPC_ENABLE_PER_RPC_AUTHORITY_CHECK", false);
            }
      }
class NettyClientHandler extends AbstractNettyHandler {
        stream.transportReportStatus(reason, true, new Metadata());
            .withDescription(
      }
    public PingCountingFrameWriter(Http2FrameWriter delegate) {
          new Metadata());
      return pingCount < 2;
        lifecycleManager,
          }

                //
          }
    Http2HeadersDecoder headersDecoder = new GrpcHttp2ClientHeadersDecoder(maxHeaderListSize);
import io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController;
      PerfMark.event("NettyClientHandler.onRstStreamRead", stream.tag());
import io.netty.handler.codec.http2.Http2Headers;
    @Override
  }
    logger.fine("Network channel being closed by the application.");
    this.transportTracer = Preconditions.checkNotNull(transportTracer);
          PerfMark.attachTag(tag);
        Http2HeadersEncoder.NEVER_SENSITIVE, false, 16, Integer.MAX_VALUE);
        goingAway(errorCode, debugDataBytes);
    Preconditions.checkArgument(softLimitHeaderListSize > 0,
                .verifyAuthority(authorityHeader.toString());
    // processed and thus this processing must be in-line before processing additional reads.
   * Cancels this stream.
                promise.setSuccess();
          errorCode == Http2Error.REFUSED_STREAM.code()
                Status status = statusFromH2Error(
        }

      final Http2Headers headers,
    if (ctx.channel().isActive()) { // Ignore notification that the socket was closed
        if (connection().numActiveStreams() == 0

    return clientWriteQueue;
        int streamId,
import io.netty.channel.ChannelFutureListener;
        s = s.augmentDescription(
  /**
        frameReader,
    return securityInfo;
    // This can cause reentrancy, but should be minor since it is normal to handle writes in
        throws Http2Exception {
import io.netty.handler.codec.http2.StreamBufferingEncoder;
    // with the transport state so that goingAway() and forcefulClose() and able to notify the
        keepAliveManager.onDataReceived();
        lifecycleManager.notifyShutdown(e.getStatus(), SimpleDisconnectError.UNKNOWN);
import io.grpc.internal.DisconnectError;
      }

      PerfMark.attachTag(stream.tag());
        encoder,
    Preconditions.checkNotNull(stopwatchFactory, "stopwatchFactory");
