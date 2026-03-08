        StatsTraceContext statsTraceCtx,
  @Override
      Preconditions.checkState(this.listener == null, "setListener should be called only once");

/**
  }
    /** The status that the application used to close this stream. */
      onStreamDeallocated();
  public final boolean isReady() {
     */
  @Override
    if (status.getDescription() != null) {
              }
      assert endOfStream;

    /**
 *

     */
    protected ServerStreamListener listener() {
     * Sets the listener to receive notifications. Must be called in the context of the transport
    abstractServerStreamSink().writeHeaders(headers, flush);
     *
     *
              public void run() {
    public void complete() {

     * Indicates the stream is considered completely closed and there is no further opportunity for

        deframerClosedTask = null;
  @Override
    /**
   *                 positive integer.
  }
   * collisions/confusion. Only called from application thread.
          statsTraceCtx.streamClosed(closedStatus);
    }
  @Override
     *


        deframerClosedTask = null;
      endOfMessages();

    transportState().setDecompressor(Preconditions.checkNotNull(decompressor, "decompressor"));
     *              be retained.

   */
    /**
              @Override
  @Override
          return;
}
import io.grpc.Attributes;
    private void closeListener(Status newStatus) {
        deframerClosedTask.run();
    // after the trailers.
        }
    private boolean deframerClosed = false;
      // If newStatus is OK, the application must have already called AbstractServerStream.close()

      } else {
      // If newStatus non-OK, then the RPC ended some other way and the server application did

 * Unless required by applicable law or agreed to in writing, software
  }
  }
  private final StatsTraceContext statsTraceCtx;
  }
     * transport. The transport should use this method instead of {@code close(Status)} for internal
  /**

    Preconditions.checkNotNull(headers, "headers");
import io.grpc.InternalStatus;
     * error. It calls the listener's {@code closed()} if it was not already done by {@link
   * if unsupported. This may only be set before any messages are sent.
        }
 * Copyright 2014 The gRPC Authors
     */
    @Override
    this.statsTraceCtx = Preconditions.checkNotNull(statsTraceCtx, "statsTraceCtx");

   * A sink for outbound operations, separated from the stream simply to avoid name
 *
      outboundClosed = true;
 * limitations under the License.
  }
    public final void setListener(ServerStreamListener listener) {
    return statsTraceCtx;
  }
  public final void close(Status status, Metadata trailers) {
   */

     * @param numMessages the number of messages this frame represents
     */

              Status.INTERNAL
    }
        if (!newStatus.isOk()) {

                  .withDescription("Encountered end-of-stream mid-frame")
    return super.isReady();
    /**
    return null;
  }
    return framer;
        immediateCloseRequested = true;
     * @param frame the inbound HTTP/2 DATA frame. If this buffer is not used immediately, it must
    trailers.put(InternalStatus.CODE_KEY, status);
        TransportTracer transportTracer) {
 *     http://www.apache.org/licenses/LICENSE-2.0
     * Sends response headers to the remote end point.
    void cancel(Status status);

package io.grpc.internal;
        closeListener(status);
    transportState().setListener(serverStreamListener);
  /**
     * @param endOfStream {@code true} if no more data will be received on the stream.
      // closedStatus is only set from here, and is read from a place that has happen-after
    public final void transportReportStatus(final Status status) {
              public void run() {
     * the client of the failure independent of this method.
    /**
        closeDeframer(false);
  @Override
    protected TransportState(
     * client.

     *
     * Sends an outbound frame to the remote end point.
     * <p>Unlike {@link #close(Status, Metadata)}, this method is only called from the
        immediateCloseRequested = true;
          statsTraceCtx,
     */
    private Runnable deframerClosedTask;
          // enough to read the next frame ... this is bad.
        listenerClosed = true;
  }
  }
        closeDeframer(true);
        closeListener(Status.OK);
    }
     * @param status the status that the call ended with
            new Runnable() {
          Preconditions.checkNotNull(transportTracer, "transportTracer"));
   */
      getTransportTracer().reportRemoteStreamStarted();
  public String getAuthority() {
    private void setClosedStatus(Status closeStatus) {
  private final MessageFramer framer;
    /**
    @Override
  public final void setDecompressor(Decompressor decompressor) {
      onStreamDeallocated();
          // We've received the entire stream and have data available but we don't have
      trailers.put(InternalStatus.MESSAGE_KEY, status.getDescription());
     * @param frame a buffer containing the chunk of data to be sent.
    private boolean immediateCloseRequested = false;
        listener().closed(newStatus);
    private final StatsTraceContext statsTraceCtx;
  private boolean outboundClosed;
      }
  }
    private boolean endOfStream = false;
  @Override
            };


      WritableBuffer frame, boolean endOfStream, boolean flush, int numMessages) {
    private ServerStreamListener listener;
    void writeFrame(WritableBuffer frame, boolean flush, int numMessages);
  protected final MessageFramer framer() {
      }
  public final void deliverFrame(
import io.grpc.Status;
   * This should only be called from the transport thread (except for private interactions with
    /**
    private Status closedStatus;
    public void inboundDataReceived(ReadableBuffer frame, boolean endOfStream) {
 */
      }
import io.grpc.Decompressor;

import javax.annotation.Nullable;
    void writeTrailers(Metadata trailers, boolean headersSent, Status status);
      // guarantees with respect to here.
    trailers.discardAll(InternalStatus.MESSAGE_KEY);
     * Stores the {@code Status} that the application used to close this stream.
        deframerClosedTask =
     *
      return;
            new Runnable() {
  private boolean headersSent;
import io.grpc.Metadata;

  public StatsTraceContext statsTraceContext() {
  public final void writeHeaders(Metadata headers, boolean flush) {
   * unique sink.
          statsTraceCtx.streamClosed(newStatus);
   */
          deframerClosedTask = null;
      this.statsTraceCtx = Preconditions.checkNotNull(statsTraceCtx, "statsTraceCtx");
        deframerClosedTask =

  protected abstract Sink abstractServerStreamSink();
      WritableBufferAllocator bufferAllocator, StatsTraceContext statsTraceCtx) {
    if (frame == null) {
      transportState().setClosedStatus(status);

      if (endOfStream && !immediateCloseRequested) {
    Preconditions.checkNotNull(status, "status");
  protected AbstractServerStream(
      // and the status passed in there was the actual status of the RPC.

        closeDeframer(true);
    if (!outboundClosed) {
     * @param headers the headers to be sent to client.
     * Notifies failure to the listener of the stream. The transport is responsible for notifying
     * Closes the listener if not previously closed and frees resources. {@code newStatus} is a
     */
     * @param status the error status. Must not be {@link Status#OK}.
     * @param trailers metadata to be sent to the end point
    abstractServerStreamSink().writeFrame(frame, flush, numMessages);
  protected interface Sink {
    }
  /**
      deframe(frame);
  public void setOnReadyThreshold(int numBytes) {
    }
    }
      Preconditions.checkArgument(!status.isOk(), "status must not be OK");
     */
      }
      super(
  public final void cancel(Status status) {

     * multiple times and from any thread.
     * Tears down the stream, typically in the event of a timeout. This method may be called
                  .asRuntimeException());

    }
 * See the License for the specific language governing permissions and
    /**
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Override
     * Sends trailers to the remote end point. This call implies end of stream.
    public final void onStreamAllocated() {

  @Override public Attributes getAttributes() {
      Preconditions.checkState(!this.endOfStream, "Past end of stream");

     */
      this.listener = Preconditions.checkNotNull(listener, "listener");
     *
    this.framer = new MessageFramer(this, bufferAllocator, statsTraceCtx);
      if (deframerClosed) {
    implements ServerStream, MessageFramer.Sink {
      super.onStreamAllocated();
import com.google.common.base.Preconditions;
 *
     *
    }
     */

    super.setOnReadyThreshold(numBytes);
    headersSent = true;
        this.endOfStream = true;
      deframerClosed = true;
                closeListener(Status.OK);
                closeListener(status);
      // Safe to set without synchronization because access is tightly controlled.
     * errors to prevent exposing unexpected states and exceptions to the application.
      return listener;
   * @param numBytes The number of bytes that must be queued. Must be a

            };
      Preconditions.checkState(!newStatus.isOk() || closedStatus != null);
  /**
      if (deframerClosed) {
              @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     * @param flush {@code true} if more data may not be arriving soon
 * from the sending application thread.
          deframeFailed(
    /**
    /**
    }
  public final void setListener(ServerStreamListener serverStreamListener) {
     * Called in the transport thread to process the content of an inbound DATA frame from the

    private boolean listenerClosed;


    }
  }
  protected abstract TransportState transportState();
 * distributed under the License is distributed on an "AS IS" BASIS,
      }
     */

  private void addStatusToTrailers(Metadata trailers, Status status) {
  @Override
    void writeHeaders(Metadata headers, boolean flush);
      } else {
      Preconditions.checkState(closedStatus == null, "closedStatus can only be set once");
          getTransportTracer().reportStreamClosed(false);
        int maxMessageSize,
    abstractServerStreamSink().cancel(status);
      if (endOfStream) {
   * Sink for transport to be called to perform outbound operations. Each stream must have its own
   * A hint to the stream that specifies how many bytes must be queued before
  }
      }
    public void deframerClosed(boolean hasPartialMessage) {
    }
    }
      if (deframerClosedTask != null) {
    if (endOfStream) {
  }
     * @param headersSent {@code true} if response headers have already been sent.
    /** Whether listener.closed() has been called. */
    Preconditions.checkNotNull(trailers, "trailers");
    trailers.discardAll(InternalStatus.CODE_KEY);
        } else {
/*
 * Abstract base class for {@link ServerStream} implementations. Extending classes only need to
   * {@code AbstractServerStream}).
      addStatusToTrailers(trailers, status);
    @Override
  @Override
      abstractServerStreamSink().writeTrailers(trailers, headersSent, status);
      if (!listenerClosed) {
    return Attributes.EMPTY;
  protected abstract static class TransportState extends AbstractStream.TransportState {
  }

      closedStatus = closeStatus;
  }
     * thread.
     * #transportReportStatus}.
    }
   *
  @Override
  @SuppressWarnings("this-escape")
      // not initiate the termination.

   * {@link #isReady()} will return false. A stream may ignore this property
    @Nullable
 * implement {@link #transportState()} and {@link #abstractServerStreamSink()}. Must only be called
        if (hasPartialMessage) {
      flush = false;
 */
     * <p>This is a clone of {@link ServerStream#cancel(Status)}.
     * status generated by gRPC. It is <b>not</b> the status the stream closed with.
        deframerClosedTask = null;
              }
      // Deframe the message. If a failure occurs, deframeFailed will be called.
        listener.halfClosed();
          maxMessageSize,

          getTransportTracer().reportStreamClosed(closedStatus.isOk());
public abstract class AbstractServerStream extends AbstractStream
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
    }
  @Override
    // Since endOfStream is triggered by the sending of trailers, avoid flush here and just flush
