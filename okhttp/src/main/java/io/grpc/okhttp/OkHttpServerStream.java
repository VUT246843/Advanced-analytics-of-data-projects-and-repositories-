    @Override
  }
        if (endOfStream) {
import io.grpc.okhttp.internal.framed.Header;
    @GuardedBy("lock")
import io.grpc.okhttp.internal.framed.ErrorCode;
               PerfMark.traceTask("OkHttpServerStream$Sink.writeTrailers")) {
  public Attributes getAttributes() {
    @Override
    @Override
    public void deframeFailed(Throwable cause) {
 *
    @Override
     */
        ExceptionHandlingFrameWriter frameWriter,
      frameWriter.synReply(false, streamId, responseHeaders);
          frameWriter.rstStream(streamId, ErrorCode.NO_ERROR);
      this.processedWindow = initialWindowSize;
        int streamId,
          transportTracer.reportMessageSent(numMessages);
     * Must be called with holding the transport lock.
      return outboundFlowState;
  }

          state.cancel(ErrorCode.CANCEL, reason);
    }
  }
    private final OutboundFlowController outboundFlow;

      Attributes transportAttrs,
  public int streamId() {
    @Override
    return state.streamId;
    @GuardedBy("lock")
      transportReportStatus(reason);
    }
      PerfMark.event("OkHttpServerTransport$FrameHandler.rstStream", tag);
    @GuardedBy("lock")
 * limitations under the License.
import io.grpc.internal.TransportTracer;
    public TransportState(
        StatsTraceContext statsTraceCtx,
    public void writeTrailers(Metadata trailers, boolean headersSent, Status status) {
        int size = (int) buffer.size();
      }
      this.initialWindowSize = initialWindowSize;
        }
    @GuardedBy("lock")

      frameWriter.flush();
    }
  }
  class Sink implements AbstractServerStream.Sink {
      frameWriter.rstStream(streamId, http2Error);
      }
  }
 *
  protected TransportState transportState() {
    /** Must be called with holding the transport lock. */
      transport.streamClosed(streamId, /*flush=*/ true);
    public void writeHeaders(Metadata metadata, boolean flush) {
  private final Sink sink = new Sink();
import io.grpc.Status;
    this.attributes = Preconditions.checkNotNull(transportAttrs, "transportAttrs");
        Object lock,
      String authority,
        complete();

    @GuardedBy("lock")
    }
      }
        TransportTracer transportTracer,
    @GuardedBy("lock")
    public void writeFrame(WritableBuffer frame, boolean flush, int numMessages) {
    @GuardedBy("lock")
 * you may not use this file except in compliance with the License.
    public void runOnTransportThread(final Runnable r) {
      outboundFlow.data(false, outboundFlowState, buffer, flush);
import java.util.List;
      cancel(ErrorCode.INTERNAL_ERROR, Status.fromThrowable(cause));
/**
class OkHttpServerStream extends AbstractServerStream {
    public void cancel(Status reason) {

    public OutboundFlowController.StreamState getOutboundFlowState() {
    @GuardedBy("lock")
        List<Header> responseTrailers = Headers.createResponseTrailers(trailers, headersSent);
        List<Header> responseHeaders = Headers.createResponseHeaders(metadata);

    this.authority = authority;
import io.perfmark.PerfMark;
 * See the License for the specific language governing permissions and
  @Override
    @GuardedBy("lock")
 *     http://www.apache.org/licenses/LICENSE-2.0
    private void sendTrailersAfterFlowControlled(List<Header> responseTrailers) {
 * distributed under the License is distributed on an "AS IS" BASIS,
      TransportState state,
      synchronized (lock) {
    private int window;
    @Override
      transportReportStatus(status);
    private final Tag tag;
      try (TaskCloseable ignore =
      try (TaskCloseable ignore =
    public void bytesRead(int processedBytes) {

    private int processedWindow;
    }
    }
    private final OutboundFlowController.StreamState outboundFlowState;
import io.grpc.Metadata;
          state.sendHeaders(responseHeaders);
      synchronized (lock) {
    @GuardedBy("lock")

        transport.streamClosed(streamId, /*flush=*/ true);

    private void cancel(ErrorCode http2Error, Status reason) {
        return;
 * Unless required by applicable law or agreed to in writing, software
      }
      if (cancelSent) {
  private final String authority;
    }
import okio.Buffer;
        }
 */
    public void inboundDataReceived(okio.Buffer frame, int dataLength, int paddingLength,
    private final ExceptionHandlingFrameWriter frameWriter;
  protected Sink abstractServerStreamSink() {

      }
    private void sendBuffer(Buffer buffer, boolean flush) {
    private boolean cancelSent = false;
        }
                                    boolean endOfStream) {

      synchronized (lock) {
  }
               PerfMark.traceTask("OkHttpServerStream$Sink.cancel")) {
    }
        if (!receivedEndOfStream) {
    }

/*
    private void sendTrailers(List<Header> responseTrailers) {
      }
      processedWindow -= processedBytes;
    }
    private final int initialWindowSize;
      implements OutboundFlowController.Stream, OkHttpServerTransport.StreamState {

 * Licensed under the Apache License, Version 2.0 (the "License");
    return authority;
        window += delta;
    return sink;
        OkHttpServerTransport transport,
 * Copyright 2022 The gRPC Authors
      StatsTraceContext statsTraceCtx,
 */

      }
      this.window = initialWindowSize;
  }
               PerfMark.traceTask("OkHttpServerStream$Sink.writeHeaders")) {
    return attributes;
package io.grpc.okhttp;
      cancelSent = true;
      this.frameWriter = frameWriter;
        synchronized (state.lock) {
    @GuardedBy("lock")
  private final TransportState state;
    }
 * You may obtain a copy of the License at
      tag = PerfMark.createTag(methodName);
        return window;
      synchronized (lock) {
    }
          this.receivedEndOfStream = true;
    public int inboundWindowAvailable() {
    }
    }
}
        frameWriter.flush();
import io.grpc.internal.AbstractServerStream;
      outboundFlowState = outboundFlow.createState(this, streamId);
    @Override
import io.grpc.Attributes;
      // If buffer > frameWriter.maxDataLength() the flow-controller will ensure that it is
    /**
        }
      }
  @Override
import io.perfmark.Tag;
    private void sendHeaders(List<Header> responseHeaders) {
      this.outboundFlow = outboundFlow;
        super.inboundDataReceived(new OkHttpReadableBuffer(frame), endOfStream);
        if (size > 0) {
        int delta = initialWindowSize - processedWindow;


  @Override

      outboundFlow.notifyWhenNoPendingData(


      super(maxMessageSize, statsTraceCtx, transportTracer);
import io.grpc.internal.WritableBuffer;
  static class TransportState extends AbstractServerStream.TransportState
    }
          state.sendTrailers(responseTrailers);

        synchronized (state.lock) {

    /** Must be called with holding the transport lock. */
      this.transport = Preconditions.checkNotNull(transport, "transport");
import com.google.errorprone.annotations.concurrent.GuardedBy;
        }
      }
    private final Object lock;

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    public void inboundRstReceived(Status status) {
        }
      synchronized (lock) {
        frameWriter.synReply(true, streamId, responseTrailers);
    super(new OkHttpWritableBufferAllocator(), statsTraceCtx);
import com.google.common.base.Preconditions;
  @Override
      try (TaskCloseable ignore =
    @GuardedBy("lock")
    this.state = Preconditions.checkNotNull(state, "state");
    }
    /** Must be called with holding the transport lock. */
      if (cancelSent) {
        r.run();
        int maxMessageSize,
          outboundFlowState, () -> sendTrailersAfterFlowControlled(responseTrailers));
  }
        synchronized (state.lock) {
        processedWindow += delta;
      }
import io.perfmark.TaskCloseable;
    private final OkHttpServerTransport transport;
    private boolean receivedEndOfStream;
               PerfMark.traceTask("OkHttpServerStream$Sink.writeFrame")) {
  private final TransportTracer transportTracer;
  private final Attributes attributes;
      this.streamId = streamId;
        OutboundFlowController outboundFlow,
  @Override
      TransportTracer transportTracer) {
    @Override
    @GuardedBy("lock")

      this.lock = Preconditions.checkNotNull(lock, "lock");
        Buffer buffer = ((OkHttpWritableBuffer) frame).buffer();
        PerfMark.event("OkHttpServerTransport$FrameHandler.data", tag);
    @Override
        return receivedEndOfStream;
 * Server stream for the okhttp transport.
    return state;
      if (processedWindow <= initialWindowSize * Utils.DEFAULT_WINDOW_UPDATE_RATIO) {
    }

          onSendingBytes(size);
    public boolean hasReceivedEndOfStream() {
    @Override
        frameWriter.windowUpdate(streamId, delta);
      // properly chunked.
        String methodName) {

      }
      try (TaskCloseable ignore =

    @Override
        synchronized (state.lock) {

import io.grpc.internal.StatsTraceContext;

  public OkHttpServerStream(
      }
    this.transportTracer = Preconditions.checkNotNull(transportTracer, "transportTracer");
        window -= dataLength + paddingLength;
    @GuardedBy("lock")
 *
    @Override
        int initialWindowSize,
        }
    }
        return;
    private final int streamId;
  public String getAuthority() {
        processedWindow -= paddingLength;
          state.sendBuffer(buffer, flush);
