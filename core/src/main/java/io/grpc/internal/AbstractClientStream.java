    if (!useGet) {
      boolean needToCloseFrame = true;
    private void setDecompressorRegistry(DecompressorRegistry decompressorRegistry) {
      return this;
      //
                  .withDescription(String.format("Can't find decompressor for %s", messageEncoding))
      if (deframerClosed) {
      WritableBufferAllocator bufferAllocator,



  public final void halfClose() {
                Status.INTERNAL
    return framer;
    public boolean isClosed() {
  protected interface Sink {
     *     endOfStream} with no data to send
        if (decompressor == null) {
              Status.INTERNAL
    private final void setOutboundClosed() {
      WritableBuffer frame, boolean endOfStream, boolean flush, int numMessages) {
        TransportTracer transportTracer,
     * @param payload the payload needs to be sent in the headers if not null. Should only be used
    return transportTracer;
    public Framer setMessageCompression(boolean enable) {
     */
     *        delivered to the application.
      this.listener = checkNotNull(listener, "listener");
    /**


      return outboundClosed;
    @Override
        Decompressor decompressor = decompressorRegistry.lookupDecompressor(messageEncoding);
    headers.discardAll(TIMEOUT_KEY);
      checkState(statusReported, "status should have been reported on deframer closed");
  @Override
    void cancel(Status status);

      //
      this.decompressorRegistry =
  }
  public final void setDecompressorRegistry(DecompressorRegistry decompressorRegistry) {
          setFullStreamDecompressor(new GzipInflatingBuffer());
     * Sends the request headers to the remote end point.
   * A sink for outbound operations, separated from the stream simply to avoid name
        deframerClosedTask = null;
        log.log(Level.INFO, "Received trailers on closed stream:\n {1}\n {2}",
import com.google.common.base.Preconditions;

    }
import javax.annotation.Nullable;
  public final void appendTimeoutInsight(InsightBuilder insight) {

      payload = null;
                      String.format("Can't find full stream decompressor for %s", streamEncoding))
    }
  @Override
    @SuppressWarnings("BetaApi") // ByteStreams is not Beta in v27
        deframerClosedTask =
      super(maxMessageSize, statsTraceCtx, transportTracer);
    cancelled = true;
          return;
    void writeHeaders(Metadata metadata, @Nullable byte[] payload);
    /**
     * Whether the stream is closed from the transport's perspective. This can differ from {@link
      checkNotNull(status, "status");
     * method must be called from the transport thread.
     * Report stream closure with status to the application layer if not already reported. This
      if (!listenerClosed) {
package io.grpc.internal;
      } finally {
    checkNotNull(headers, "headers");
      transportReportStatus(status, false, trailers);
  private Metadata headers;
 * The abstract base class for {@link ClientStream} implementations.
import static io.grpc.internal.GrpcUtil.MESSAGE_ENCODING_KEY;
        transportReportStatus(



    protected final ClientStreamListener listener() {
      checkState(payload == null, "writePayload should not be called multiple times");
    /**
    }
      }
              @Override
     *

      abstractClientStreamSink().writeHeaders(headers, payload);
        if (statusReported) {
import io.grpc.Codec;
    private Runnable deframerClosedTask;
        deframerClosedTask = null;
    @Override
      this.headers = headers;
    }
     * Tears down the stream, typically in the event of a timeout. This method may be called

    /** True if the status reported (set via {@link #transportReportStatus}) is OK. */


      }
   * Sink for transport to be called to perform outbound operations. Each stream must have its own
      this.fullStreamDecompression = fullStreamDecompression;
     * @param trailers new instance of {@code Trailers}, either empty or those returned by the

    transportState().setListener(listener);
     *        server
        deframe(frame);
          return;
      statusReportedIsOk = status.isOk();
     *

    private DecompressorRegistry decompressorRegistry = DecompressorRegistry.getDefaultInstance();
 */
        listenerClosed = true;


 * See the License for the specific language governing permissions and
  protected abstract Sink abstractClientStreamSink();
      boolean useGet) {
    /** Closes, with flush. */
        }
      checkState(this.listener == null, "Already called setListener");
    }
     */
      this.headers = checkNotNull(headers, "headers");
      }
        throw new RuntimeException(ex);

    }
  }
      statsTraceCtx.outboundMessage(0);
 * distributed under the License is distributed on an "AS IS" BASIS,
        } else if (decompressor != Codec.Identity.NONE) {
        if (streamEncoding.equalsIgnoreCase("gzip")) {
                  .withDescription(
  /**
          deframeFailed(
     * @param rpcProgress RPC progress that the
     * <p>This is a clone of {@link ClientStream#cancel(Status)};
    }
      return listener;
    abstractClientStreamSink().writeFrame(frame, endOfStream, flush, numMessages);
  public final void cancel(Status reason) {
import io.grpc.Metadata;
  public void setMaxInboundMessageSize(int maxSize) {
import static com.google.common.base.Preconditions.checkNotNull;
            Status.INTERNAL.withDescription("Encountered end-of-stream mid-frame"),

    this.shouldBeCountedForInUse = GrpcUtil.shouldBeCountedForInUse(callOptions);

  public final void start(ClientStreamListener listener) {
            new Metadata());
  @Override
  /** {@inheritDoc} */
  @Override
    transportState().setFullStreamDecompression(fullStreamDecompression);
     */
     */
import io.grpc.Decompressor;
    private void setFullStreamDecompression(boolean fullStreamDecompression) {
  @Override
  protected AbstractClientStream(
 * you may not use this file except in compliance with the License.
      // it using e.g., base64.  However, we are not supposed to know such detail here.
    protected void inboundHeadersReceived(Metadata headers) {
    transportState().setDecompressorRegistry(decompressorRegistry);
     * @param flush {@code true} if more data may not be arriving soon
        if (getTransportTracer() != null) {
  }
    implements ClientStream, MessageFramer.Sink {
    public void writePayload(InputStream message) {
      deframerClosed = true;
     *
  protected abstract static class TransportState extends AbstractStream.TransportState {
 * limitations under the License.
      return closed;
        statsTraceCtx.streamClosed(status);
        final Status status,
  }
     * @param metadata the metadata to be sent
                  .asRuntimeException());
      String messageEncoding = headers.get(MESSAGE_ENCODING_KEY);
     */
  @Override
      headers = null;
  private class GetFramer implements Framer {

  public final boolean shouldBeCountedForInUse() {
        needToCloseFrame = false;
    public final void setListener(ClientStreamListener listener) {
     *        server
      this.statsTraceCtx = checkNotNull(statsTraceCtx, "statsTraceCtx");
    }
          "Lack of request message. GET request is only supported for unary requests");
    public final void transportReportStatus(
     */

  }
  private static final Logger log = Logger.getLogger(AbstractClientStream.class.getName());
    /** Closes, without flush. */
  @Override


import io.grpc.Grpc;
          deframeFailed(


     * Sends an outbound frame to the remote end point.
        closeDeframer(stopDelivery);
  /**
    private boolean fullStreamDecompression;
            new Object[]{status, trailers});
        int maxMessageSize,
      statsTraceCtx.clientInboundHeaders(headers);
    private ClientStreamListener listener;
  }
        } else if (!streamEncoding.equalsIgnoreCase("identity")) {
        final Metadata trailers) {
     * Called by transport implementations when they receive headers.
    public void flush() {}
      }
    @Override
      checkNotNull(trailers, "trailers");
     *        will receive
                    .withDescription("Full stream and gRPC message encoding cannot both be set")
  @Override
    private boolean closed;
  }
    private volatile boolean outboundClosed;

    return shouldBeCountedForInUse;
import io.grpc.Deadline;
    public GetFramer(Metadata headers, StatsTraceContext statsTraceCtx) {
    private Metadata headers;
     * @param status the new status to set
      statusReported = true;
      if (options.getOnReadyThreshold() != null) {
 * Unless required by applicable law or agreed to in writing, software
  public final void deliverFrame(
     * #listenerClosed} because there may still be messages buffered to deliver to the application.
  public final void setFullStreamDecompression(boolean fullStreamDecompression) {
    public void setMaxOutboundMessageSize(int maxSize) {}
    }
     * multiple times and from any thread.
    public void dispose() {
      checkNotNull(trailers, "trailers");


      checkNotNull(status, "status");
import java.util.logging.Level;
    @Override
        }

  private final boolean useGet;
        final RpcProgress rpcProgress,
/*
  }
      checkState(payload != null,
      CallOptions callOptions,
     * method must be called from the transport thread.
        if (needToCloseFrame) {
        @Nullable WritableBuffer frame, boolean endOfStream, boolean flush, int numMessages);
  protected TransportTracer getTransportTracer() {
 */
import io.grpc.internal.ClientStreamListener.RpcProgress;

        CallOptions options) {
 *
    insight.appendKeyValue("remote_addr", attrs.get(Grpc.TRANSPORT_ATTR_REMOTE_ADDR));
              Status.INTERNAL
      // NB(zhangkun83): this is not accurate, because the underlying transport will probably encode
      if (messageEncoding != null) {
    /**
      listener().headersRead(headers);
  /**
    }
    }

     *
      // contain the message stats reporting in Framer as suggested in StatsTraceContext.
    public final void transportReportStatus(final Status status, boolean stopDelivery,
      statsTraceCtx.clientInboundTrailers(trailers);
      // Because the payload is usually very small, people shouldn't care about the size difference
              public void run() {
        this.setOnReadyThreshold(options.getOnReadyThreshold());

      checkNotNull(frame, "frame");

    }
import java.io.InputStream;
      Metadata headers,
    protected void inboundTrailersReceived(Metadata trailers, Status status) {
        payload = ByteStreams.toByteArray(message);
     * @param frame a buffer containing the chunk of data to be sent, or {@code null} if {@code
      this.statsTraceCtx = checkNotNull(statsTraceCtx, "statsTraceCtx");
        Status status, RpcProgress rpcProgress, Metadata trailers) {
        final Metadata trailers) {
  }
 * Licensed under the Apache License, Version 2.0 (the "License");

    private void closeListener(
   */
    /** 
  public void setMaxOutboundMessageSize(int maxSize) {

   * processed asynchronously.
      // Scattering the reporting sites increases the risk of mis-counting or double-counting.
    }
  @Override
      endOfMessages();
import io.grpc.CallOptions;
     * @param headers the parsed headers
     * @param endOfStream {@code true} if this is the last frame; {@code flush} is guaranteed to be
/**
    @Override

    this.transportTracer = checkNotNull(transportTracer, "transportTracer");
  @Override
     * Processes the contents of a received data frame from the server.
        listener().closed(status, rpcProgress, trailers);
    /**
    framer.setMaxOutboundMessageSize(maxSize);

     *     {@code true} if this is {@code true}

import static io.grpc.internal.GrpcUtil.CONTENT_ENCODING_KEY;
   * Returns true if this stream should be counted when determining the in-use state of the
            new Runnable() {
          return;
      try {
    headers.put(TIMEOUT_KEY, deadline.timeRemaining(TimeUnit.NANOSECONDS));
    }
    public void deframerClosed(boolean hasPartialMessage) {
     * @param trailers new instance of {@code Trailers}, either empty or those returned by the

      }

        deframerClosedTask.run();
 * <p>Must only be called from the sending application thread.
      } catch (java.io.IOException ex) {
   * collisions/confusion. Only called from application thread.
}
    if (!transportState().isOutboundClosed()) {
import io.grpc.Attributes;
        }
     * @param stopDelivery if {@code true}, interrupts any further delivery of inbound messages that
      }
   */

      transportReportStatus(status, RpcProgress.PROCESSED, stopDelivery, trailers);

  }
    protected TransportState(
    private byte[] payload;
        return;
    }
          log.log(Level.INFO, "Received data on closed stream");
     */
    transportState().setMaxInboundMessageSize(maxSize);
        StatsTraceContext statsTraceCtx,
      statsTraceCtx.outboundMessageSent(0, payload.length, payload.length);
     */
import static io.grpc.internal.GrpcUtil.TIMEOUT_KEY;
    Preconditions.checkArgument(!reason.isOk(), "Should not cancel with OK status");
    /** Whether the client has half-closed the stream. */
import com.google.common.annotations.VisibleForTesting;
      abstractClientStreamSink().writeHeaders(headers, null);
import io.grpc.Status;
  protected final Framer framer() {
    }
     *        {@link ClientStreamListener#closed(Status, RpcProgress, Metadata)}
     */
    /**
  }
      checkState(!statusReported, "Received headers on closed stream");
          }
     * @param stopDelivery if {@code true}, interrupts any further delivery of inbound messages that

     *
  /** This should only be called from the transport thread. */
    protected void inboundDataReceived(ReadableBuffer frame) {

  @Override
    Preconditions.checkArgument(frame != null || endOfStream, "null frame before EOS");
     * @param frame the received data frame. Its ownership is transferred to this method.

      onStreamDeallocated();
      // We don't want to move this line to where the encoding happens either, because we'd better
      framer = new GetFramer(headers, statsTraceCtx);
    @Override
    private final StatsTraceContext statsTraceCtx;
        }
  protected abstract TransportState transportState();
    // Compression is not supported for GET encoding.
      } else {
     *     when sending an unary GET request
     *
    @Override
      }
      this.framer = new MessageFramer(this, bufferAllocator, statsTraceCtx);
     * @param status the status extracted from the trailers
          checkNotNull(decompressorRegistry, "decompressorRegistry");
    private boolean listenerClosed;
    private boolean statusReported;
      }
  /**
      statsTraceCtx.outboundWireSize(payload.length);

  @Override
     * Report stream closure with status to the application layer if not already reported. This
    }
  @Override
      outboundClosed = true;
  }
    @Override
     *        may already be queued up in the deframer and overrides any previously queued status.
    /**
  private final TransportTracer transportTracer;
    this.useGet = useGet;
    }
        }
import static com.google.common.base.Preconditions.checkState;
      if (deframerClosedTask != null) {
      checkState(this.listener == null, "Already called start");
     * @throws IllegalStateException if the call has not yet been started.
     * @param trailers the received trailers
 *
   * Whether cancel() has been called. This is not strictly necessary, but removes the delay between
  }

    } else {
  private volatile boolean cancelled;
    private final StatsTraceContext statsTraceCtx;
import io.grpc.DecompressorRegistry;
      if (statusReported) {

      TransportTracer transportTracer,
      closed = true;
                closeListener(status, rpcProgress, trailers);
      return this;
      transportState().setOutboundClosed();

          if (compressedStream) {
      if (statusReportedIsOk && hasPartialMessage) {
    }
import io.grpc.Compressor;
    Attributes attrs = getAttributes();
    }
  private final boolean shouldBeCountedForInUse;
public abstract class AbstractClientStream extends AbstractStream
    /**
    /**
            deframeFailed(
      boolean compressedStream = false;

      }
        closeListener(status, rpcProgress, trailers);

      // caused by encoding.
            };
    void writeFrame(
    @VisibleForTesting
  public final boolean isReady() {
     *
          frame.close();
      try {
              }
    private boolean statusReportedIsOk;
import java.util.logging.Logger;
     *        If {@code false}, the listener will be notified immediately after all currently
     *
  }
      statsTraceCtx.outboundUncompressedSize(payload.length);
   */
  }
          compressedStream = true;
      payload = null;
    return super.isReady() && !cancelled;
      // If stopDelivery, we continue in case previous invocation is waiting for stall
      String streamEncoding = headers.get(CONTENT_ENCODING_KEY);
    }
                  .asRuntimeException());
      StatsTraceContext statsTraceCtx,
      }
            true,
     *        may already be queued up in the deframer. If {@code false}, the listener will be
    private boolean deframerClosed = false;

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

      headers = null;
   * transport.
  }
     *        completed messages in the deframer have been delivered to the application.
     * Processes the trailers and status from the server.
    /** Whether listener.closed() has been called. */
   * unique sink.
import java.util.concurrent.TimeUnit;
    public void close() {
   * cancel() being called and isReady() beginning to return false, since cancel is commonly
  }
   */
      headers = null;
    protected final boolean isOutboundClosed() {
     *

  private final Framer framer;
     * @param status the new status to set
     * @param numMessages the number of messages this series of frames represents, must be >= 0.
      if (fullStreamDecompression && streamEncoding != null) {
                    .asRuntimeException());
 * You may obtain a copy of the License at
     */
        boolean stopDelivery,
 *
  @SuppressWarnings("this-escape")
      closed = true;
    @Override
    public Framer setCompressor(Compressor compressor) {
    // TODO(zsurocking): support this
            return;
     *        notified immediately after all currently completed messages in the deframer have been

    @Override
     * {@link AbstractClientStream#cancel} delegates to this method.
 *
          getTransportTracer().reportStreamClosed(status.isOk());
    }
      }
    }
    if (!useGet) {
  public void setDeadline(Deadline deadline) {
    abstractClientStreamSink().cancel(reason);
  }
 * Copyright 2014 The gRPC Authors
 *     http://www.apache.org/licenses/LICENSE-2.0
      if (statusReported && !stopDelivery) {
    }
        return;

          setDecompressor(decompressor);
     * Closes the listener if not previously closed.
import com.google.common.io.ByteStreams;
