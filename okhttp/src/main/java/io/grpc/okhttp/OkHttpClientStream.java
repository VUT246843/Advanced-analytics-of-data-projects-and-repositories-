import static io.grpc.internal.ClientStreamListener.RpcProgress.PROCESSED;
        requestHeaders = null;
package io.grpc.okhttp;
      outboundFlowState = outboundFlow.createState(this, streamId);
      if (!isOutboundClosed()) {
      super.deframerClosed(hasPartialMessage);
 * See the License for the specific language governing permissions and
              metadata,
  }
            statsTraceCtx,
  private final Attributes attributes;


    @SuppressWarnings("GuardedBy")
        statsTraceCtx.clientOutboundHeaders();
      CallOptions callOptions,
        statsTraceCtx,
          buffer = EMPTY_BUFFER;

     */
    @GuardedBy("lock")

 * You may obtain a copy of the License at
        OutboundFlowController outboundFlow,
        }
        // If buffer > frameWriter.maxDataLength() the flow-controller will ensure that it is
    @Override
      if (window < 0) {
        // been called as well.
      // instead found: 'this.lock'
import io.grpc.internal.TransportTracer;
      }
        frameWriter.windowUpdate(id(), delta);
      try (TaskCloseable ignore = PerfMark.traceTask("OkHttpClientStream$Sink.cancel")) {
      implements OutboundFlowController.Stream {
    public void transportHeadersReceived(List<Header> headers, boolean endOfStream) {
      } else {
    @GuardedBy("lock")
 * distributed under the License is distributed on an "AS IS" BASIS,


        // 'this.lock'
        frameWriter.rstStream(id(), ErrorCode.FLOW_CONTROL_ERROR);
import io.grpc.internal.Http2ClientStreamTransportState;
            id(),
import com.google.errorprone.annotations.concurrent.GuardedBy;
    public void runOnTransportThread(final Runnable r) {
    int id() {
          state.streamReady(metadata, defaultPath);
      if (cancelSent) {
        return;
      return id;
        int initialWindowSize,

 * Copyright 2014 The gRPC Authors
              userAgent,
          getTransportTracer().reportMessageSent(numMessages);
 * you may not use this file except in compliance with the License.
      window -= length + paddingLen;
    }
      this.outboundFlow = outboundFlow;
  @Override
  protected TransportState transportState() {
import io.grpc.Status;
   * Returns whether the stream uses GET. This is not known until after {@link Sink#writeHeaders} is
      if (cancelSent) {
        transport.finishStream(
      // in OkHttp's Http2 deframer. In addition, this code is after the data has been read.
        // If pendingData is null, start must have already been called, which means synStream has
  private final TransportState state;
    private int id = ABSENT_ID;
    public void writeFrame(
import io.perfmark.Tag;
          if (size > 0) {
 *     http://www.apache.org/licenses/LICENSE-2.0
    private boolean flushPendingData = false;
            PROCESSED, false, null, null);
import io.grpc.internal.AbstractClientStream;
    this.state =
    @SuppressWarnings("GuardedBy")
  @Override
 * Unless required by applicable law or agreed to in writing, software

        // properly chunked.
      synchronized (lock) {
            onSendingBytes(size);
            frameWriter,
          buffer = ((OkHttpWritableBuffer) frame).buffer();
    OutboundFlowController.StreamState getOutboundFlowState() {
      MethodDescriptor<?, ?> method,
      state.onStreamAllocated();
      requestHeaders =
          state.cancel(reason, true, null);
  protected Sink abstractClientStreamSink() {
      try (TaskCloseable ignore = PerfMark.traceTask("OkHttpClientStream$Sink.writeFrame")) {
        // Stream is pending start, queue the data.
  class TransportState extends Http2ClientStreamTransportState
 */
        frameWriter.synStream(useGet, false, id, 0, requestHeaders);
    @GuardedBy("lock")
        if (payload != null) {
    this.authority = checkNotNull(authority, "authority");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

      // We only support 16 KiB frames, and the max permitted in HTTP/2 is 16 MiB. This is verified
      if (endOfStream) {
      ExceptionHandlingFrameWriter frameWriter,

        new OkHttpWritableBufferAllocator(),
    private Buffer pendingData = new Buffer();
import io.grpc.Metadata;
      }
        synchronized (state.lock) {
      return tag;
    }
    @Override
      } else {


    protected void http2ProcessingFailed(Status status, boolean stopDelivery, Metadata trailers) {

      if (canStart) {
import static com.google.common.base.Preconditions.checkState;
    public void deframeFailed(Throwable cause) {
              useGet,
        useGetForSafeMethods && method.isSafe());
        int delta = initialWindowSize - processedWindow;

      id = streamId;
   */
/**
    private final Object lock;
      }
    }
      if (processedWindow <= initialWindowSize * Utils.DEFAULT_WINDOW_UPDATE_RATIO) {
      processedWindow -= paddingLen;
    private void onEndOfStream() {
      String userAgent,
    }
import com.google.common.io.BaseEncoding;
      this.processedWindow = initialWindowSize;
    }
    }
          outboundFlow.data(
    private final int initialWindowSize;
    @GuardedBy("lock")
        // If server's end-of-stream is received before client sends end-of-stream, we just send a
        return outboundFlowState;
      } else {
      getTransportTracer().reportLocalStreamStarted();
    @Override
  /**
            method.getFullMethodName(),
    @GuardedBy("lock")

    this.authority = authority;
    private boolean cancelSent = false;
        if (pendingData.size() > 0) {
    @Override
    @GuardedBy("lock")
      int length = (int) frame.size();
    @GuardedBy("lock")
    @Override
  }
    }
              transport.isUsingPlaintext());
      String authority,
        pendingDataHasEndOfStream |= endOfStream;
      StatsTraceContext statsTraceCtx,
    public void bytesRead(int processedBytes) {
    public void writeHeaders(Metadata metadata, byte[] payload) {


    public void start(int streamId) {
    @Override
      super.onStreamAllocated();
      }
    public void transportDataReceived(okio.Buffer frame, boolean endOfStream, int paddingLen) {
    @Override
    }
        }

        Buffer buffer;
        processedWindow += delta;

      tag = PerfMark.createTag(methodName);
  public MethodDescriptor.MethodType getType() {
 *
    }
        StatsTraceContext statsTraceCtx,
  boolean useGet() {
  private final StatsTraceContext statsTraceCtx;
            maxMessageSize,
  }
      boolean useGetForSafeMethods) {
        r.run();
    return attributes;

import okio.Buffer;
    @Override
        // reset to server to fully close the server side stream.
    // OkHttpClientStream is only created after the transport has finished connecting,
    private List<Header> requestHeaders;
        synchronized (state.lock) {
        transport.finishStream(id(),null, PROCESSED, false, ErrorCode.CANCEL, null);

            initialWindowSize,
    private boolean pendingDataHasEndOfStream = false;


  public static final int ABSENT_ID = -1;


    }
        canStart = false;
    /**
                "Received data size exceeded our receiving window size"),
     * Must be called with holding the transport lock.

        WritableBuffer frame, boolean endOfStream, boolean flush, int numMessages) {

    super(
import io.perfmark.PerfMark;
              path,
    return method.getType();
        transport.finishStream(id(), null, PROCESSED, false, null, null);

      cancel(status, stopDelivery, trailers);
  }
      OkHttpClientTransport transport,
      cancelSent = true;
        checkState(id() != ABSENT_ID, "streamId should be set");
  }
            lock,
      synchronized (lock) {
    }
    @Override
            outboundFlow,
    Tag tag() {
 * Licensed under the Apache License, Version 2.0 (the "License");
 * Client stream for the okhttp transport.
        if (frame == null) {
      this.initialWindowSize = initialWindowSize;
      }
  private final Sink sink = new Sink();
      super(maxMessageSize, statsTraceCtx, OkHttpClientStream.this.getTransportTracer(), options);
        int dataSize = (int) buffer.size();
          Headers.createRequestHeaders(
    private int window;
      super.transportDataReceived(new OkHttpReadableBuffer(frame), endOfStream);
      this.window = initialWindowSize;
/*

        transportTrailersReceived(Utils.convertTrailers(headers));
    @GuardedBy("lock")
    }
      }
      http2ProcessingFailed(Status.fromThrowable(cause), true, new Metadata());
    @GuardedBy("lock")
              authority,
      processedWindow -= processedBytes;
    /** True iff neither {@link #cancel} nor {@link #start(int)} have been called. */
    /**
   * Returns the type of this stream.
  public void setAuthority(String authority) {
      } else {
  private final MethodDescriptor<?, ?> method;
      // TODO(b/145386688): This access should be guarded by 'this.transport.lock'; instead found:
class OkHttpClientStream extends AbstractClientStream {

        window += delta;

    }
    }
        }
    @GuardedBy("lock")
        // Only happens when the stream has neither been started nor cancelled.
        }
        transportTracer,
        pendingData.clear();
  @Override

        // stream is pending.
import static com.google.common.base.Preconditions.checkNotNull;
          useGet = true;
    private final ExceptionHandlingFrameWriter frameWriter;
     */
    // so it is safe to read the transport attributes.
    this.userAgent = userAgent;
import io.grpc.okhttp.internal.framed.ErrorCode;
        Object lock,
      try (TaskCloseable ignore = PerfMark.traceTask("OkHttpClientStream$Sink.writeHeaders")) {
    return useGet;
   */
    public TransportState(
        // release holding data, so they can be GCed or returned to pool earlier.
        String methodName,
        transport.removePendingStream(OkHttpClientStream.this);
  public Attributes getAttributes() {
        return;
      }
    }
    // We make a copy here for convenience, even though we can ask the transport.
    @GuardedBy("lock")
    private final OkHttpClientTransport transport;
    @GuardedBy("lock")
    }
    @GuardedBy("lock")
    this.attributes = transport.getAttributes();
        transport.finishStream(
    }
        new TransportState(
    @SuppressWarnings("GuardedBy")

          int size = (int) buffer.size();
      if (canStart) {
        }

  private boolean useGet = false;
        transportHeadersReceived(Utils.convertHeaders(headers));
    @GuardedBy("lock")
  /**
    @GuardedBy("lock")
      }
    @GuardedBy("lock")
 *
    this.statsTraceCtx = checkNotNull(statsTraceCtx, "statsTraceCtx");
 *
      }
import io.grpc.MethodDescriptor;
  }
            id(), reason, PROCESSED, stopDelivery, ErrorCode.CANCEL, trailers);
        OkHttpClientTransport transport,
import io.grpc.okhttp.internal.framed.Header;
              pendingDataHasEndOfStream, outboundFlowState, pendingData, flushPendingData);
  }
        return;
        ExceptionHandlingFrameWriter frameWriter,
import io.grpc.CallOptions;
            Status.INTERNAL.withDescription(
      Object lock,
    this.method = method;
    @GuardedBy("lock")
      Metadata headers,
        canStart = false;
      }
    @GuardedBy("lock")
      // TODO(b/145386688): This access should be guarded by 'OkHttpClientStream.this.state.lock';
  private final String userAgent;
    private int processedWindow;
    protected void onStreamAllocated() {
          state.sendBuffer(buffer, endOfStream, flush);

      OutboundFlowController outboundFlow,
}
    }
      int maxMessageSize,
import io.grpc.Attributes;
            transport,
  private String authority;
      onEndOfStream();
      transport.streamReadyToStart(OkHttpClientStream.this, authority);
 */
    }
    private void streamReady(Metadata metadata, String path) {
  OkHttpClientStream(
    public void deframerClosed(boolean hasPartialMessage) {
    @GuardedBy("lock")

    }
  class Sink implements AbstractClientStream.Sink {
  }

      checkState(id == ABSENT_ID, "the stream has been started with id %s", streamId);
        }
        String defaultPath = "/" + method.getFullMethodName();
      this.transport = transport;
    private boolean canStart = true;
import io.grpc.internal.StatsTraceContext;
        int maxMessageSize,
    @GuardedBy("lock")
      int initialWindowSize,
      // 'this.lock'
    private void cancel(Status reason, boolean stopDelivery, Metadata trailers) {
          defaultPath += "?" + BaseEncoding.base64().encode(payload);
        transportReportStatus(reason, true, trailers != null ? trailers : new Metadata());
   * invoked.
     * Must be called with holding the transport lock.
    private final Tag tag;
        headers,
import java.util.List;
  }
      }
    return sink;
    return state;
    private void sendBuffer(Buffer buffer, boolean endOfStream, boolean flush) {
      }
import io.grpc.internal.WritableBuffer;

        requestHeaders = null;
      TransportTracer transportTracer,
import io.perfmark.TaskCloseable;
    @GuardedBy("lock")
 * limitations under the License.
        callOptions,
    private final OutboundFlowController outboundFlow;
        outboundFlow.data(endOfStream, outboundFlowState, buffer, flush);
            callOptions);
    @GuardedBy("lock")


          }
    @GuardedBy("lock")
        flushPendingData |= flush;
        // TODO(b/145386688): This access should be guarded by 'this.transport.lock'; instead found:
    private OutboundFlowController.StreamState outboundFlowState;
    public void cancel(Status reason) {

      }
        pendingData.write(buffer, dataSize);
        CallOptions options) {
      if (canStart) {
      }
  @Override
      this.lock = checkNotNull(lock, "lock");
        } else {
        synchronized (state.lock) {
  private static final Buffer EMPTY_BUFFER = new Buffer();
      this.frameWriter = frameWriter;
