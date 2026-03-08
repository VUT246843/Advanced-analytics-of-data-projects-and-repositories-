 * you may not use this file except in compliance with the License.
      http2ProcessingFailed(Status.fromThrowable(cause), true, new Metadata());
    public void writeHeaders(Metadata metadata, byte[] payload) {
      for (Map.Entry<String, String> entry : headers) {
      // TODO(ericgribkoff): create new utility methods to eliminate all these conversions
  private static boolean isApplicationHeader(String key) {
    public void onResponseTrailersReceived(BidirectionalStream stream, UrlResponseInfo info,
import io.grpc.internal.AbstractClientStream;
    return state;
    private void writeAllPendingData() {
      CallOptions callOptions,
    }
  @VisibleForTesting

    public void onReadCompleted(BidirectionalStream stream, UrlResponseInfo info,
    @Override
        state.onStreamAllocated();
// TODO(ericgribkoff): Consider changing from android.util.Log to java logging.
    private boolean haveTrailersBeenReported() {
import io.grpc.Attributes;
          stream.cancel();
      if (Log.isLoggable(LOG_TAG, Log.VERBOSE)) {
      boolean usePutForIdempotentMethods) {
    }
      if (Log.isLoggable(LOG_TAG, Log.VERBOSE)) {
      }
    // We need this method because UrlResponseInfo.HeaderBlock is a final class and cannot be
  }
        ByteBuffer buffer, boolean endOfStream) {
import com.google.common.annotations.VisibleForTesting;
      }

          reportHeaders(trailerList, true);
  }
      boolean readClosed;
import org.chromium.net.UrlResponseInfo;
      }
        if (!state.firstWriteComplete) {
      setGrpcHeaders(builder);
    this.executor = Preconditions.checkNotNull(executor, "executor");
      this.flush = flush;
        }
      boolean useGetForSafeMethods,
        reportHeaders(trailerList, true);
  private final StatsTraceContext statsTraceCtx;
      if (Log.isLoggable(LOG_TAG, Log.VERBOSE)) {
    @GuardedBy("lock")
        if (!state.streamReady) {
        }
    } else {
    @Override
        new CronetWritableBufferAllocator(), statsTraceCtx, transportTracer, headers, callOptions,
import static io.grpc.internal.GrpcUtil.USER_AGENT_KEY;
    private List<Map.Entry<String, String>> trailerList;
  private StreamBuilderFactory streamFactory;
      return GrpcUtil.httpStatusToGrpcStatus(info.getHttpStatusCode());
    this.statsTraceCtx = Preconditions.checkNotNull(statsTraceCtx, "statsTraceCtx");
        Log.v(LOG_TAG, "onSucceeded");
  }
      Preconditions.checkNotNull(stream, "stream must not be null");
    ArrayList<Object> newAnnotations;
          throw new AssertionError("No response header or trailer");
import io.grpc.internal.GrpcUtil;

    @GuardedBy("lock")
      }
      synchronized (state.lock) {
      }
      if (readClosed) {
        // appropriate.
      CallOptions.Key.createWithDefault("cronet-read-buffer-size", 4 * 1024);
import io.grpc.internal.ReadableBuffers;
      Executor executor,
    }
    }
      @Nullable String userAgent,
      this.trailerList = trailerList;
import java.nio.charset.StandardCharsets;
    public void runOnTransportThread(final Runnable r) {
    @Override
      if (streamFactory == null) {
        // There's no pending onReadCompleted callback so we can report trailers now.
          streamFactory.newBidirectionalStreamBuilder(path, callback, executor);
        stream.read(ByteBuffer.allocateDirect(readBufferSize));
          // Will report stream finish when BidirectionalStreamCallback.onCanceled is called.

        if (trailerList != null) {
    this.delayRequestHeader = (method.getType() == MethodDescriptor.MethodType.UNARY);


        r.run();
  static final CallOptions.Key<Collection<Object>> CRONET_ANNOTATIONS_KEY =
        // Process trailers if we have already received any.

  static CallOptions withAnnotation(CallOptions callOptions, Object annotation) {
        if (state.cancelSent) {
  private final String url;
        }

  private final boolean delayRequestHeader;
          builder.addRequestAnnotation(annotation);
    // Don't allow reserved non HTTP/2 pseudo headers to be added

      if (delayRequestHeader) {
        headerValues[i] = headerList.get(i).getBytes(StandardCharsets.UTF_8);
   * @param annotation the object to attach to the Cronet stream
        state.cancelSent = true;
  }
            builder.addRequestAnnotation(o);
        }
      if (bytesPendingProcess == 0 && !readClosed) {

    }
  }

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    if (flush) {
        builder.setHttpMethod("PUT");
    Collection<Object> existingAnnotations = callOptions.getOption(CRONET_ANNOTATIONS_KEY);
      stream = builder.build();
    if (Log.isLoggable(LOG_TAG, Log.VERBOSE)) {
    private void reportHeaders(List<Map.Entry<String, String>> headers, boolean endOfStream) {
      for (PendingData data : pendingData) {
        }
      }
      StatsTraceContext statsTraceCtx,
          // Cronet API doesn't notify when headers are written to wire, but it occurs before first
    // mocked.
import org.chromium.net.BidirectionalStream;
        if (state.cancelSent) {
import io.grpc.Status;
    }
      synchronized (state.lock) {
      pendingData.clear();
import io.grpc.internal.TransportTracer;
      byte[][] headerValues = new byte[headerList.size()][];
        headerList.add(entry.getValue());
    this.transport = Preconditions.checkNotNull(transport, "transport");
      BidirectionalStreamCallback callback = new BidirectionalStreamCallback();
    @GuardedBy("lock")
      }
        // Now that the stream is ready, call the listener's onReady callback if
      processTrailers(trailers.getAsList());
    @GuardedBy("lock")
    public void onStreamReady(BidirectionalStream stream) {
    // Tests expect the "plain" deframer behavior, not MigratingDeframer
      }
import io.grpc.InternalMetadata;
      Metadata metadata =
 * Licensed under the Apache License, Version 2.0 (the "License");
    public void onWriteCompleted(BidirectionalStream stream, UrlResponseInfo info,
      }

  private static final ByteBuffer EMPTY_BUFFER = ByteBuffer.allocateDirect(0);
            callOptions);
  private final CronetClientTransport transport;
  private final Object annotation;
    @GuardedBy("lock")
    }
        } else {
  class TransportState extends Http2ClientStreamTransportState {
  }
      if (Log.isLoggable(LOG_TAG, Log.VERBOSE)) {
      super(maxMessageSize, statsTraceCtx, transportTracer, options);
      if (Log.isLoggable(LOG_TAG, Log.VERBOSE)) {
        Log.v(LOG_TAG, "BidirectionalStream.read");
        } else {

          // onWriteCompleted callback.
      synchronized (state.lock) {
    public void onSucceeded(BidirectionalStream stream, UrlResponseInfo info) {
   * When the stream finishes, the user can retrieve the annotation objects via {@link
        CRONET_ANNOTATIONS_KEY, Collections.unmodifiableList(newAnnotations));

        streamWrite(data.buffer, data.endOfStream, data.flush);
    super(
      synchronized (state.lock) {
        data.buffer.clear();
   */
   * size leads to less overhead but more memory consumption. The current default value is 4KB.
      if (payload != null) {
      } else if (idempotent) {
    }
      }
          }
      Status status;
 */
    }
      bytesPendingProcess -= processedBytes;
import java.nio.ByteBuffer;
import org.chromium.net.CronetException;
    @Override

  @Deprecated
        }



    private Status toGrpcStatus(UrlResponseInfo info) {
   * annotation objects. When an RPC is made using a {@link CallOptions} instance returned by this
  private final Collection<Object> annotations;
      streamFactory = factory;
        Log.v(LOG_TAG, "onStreamReady");
      stream.flush();
   * method, the annotation objects will be attached to the underlying Cronet bidirectional stream.
import io.grpc.internal.WritableBuffer;
        state.writeAllPendingData();
import com.google.errorprone.annotations.concurrent.GuardedBy;


      }
        Log.v(LOG_TAG, "onCanceled");
      }
    optimizeForDirectExecutor();
   * Returns a copy of {@code callOptions} with {@code annotation} included as one of the Cronet
    @GuardedBy("lock")
import io.grpc.MethodDescriptor;
      }
    }
        }
    }
   *
  private void finishStream(Status status) {
      String path = url;

 *
  @VisibleForTesting
          for (Object o : annotations) {
        Log.v(LOG_TAG, "onResponseTrailersReceived. Trailer=" + trailerList.toString());
import com.google.common.io.BaseEncoding;
    @Override
  @Override
  }
    transport.finishStream(this, status);

  private final Executor executor;
      finishStream(status);
    // https://github.com/grpc/grpc-java/issues/7140
      for (int i = 0; i < headerList.size(); i += 2) {
    @GuardedBy("lock")
    }
      this.endOfStream = endOfStream;
    @Override

  /**
    builder.addHeader(CONTENT_TYPE_KEY.name(), GrpcUtil.CONTENT_TYPE_GRPC);
  class Sink implements AbstractClientStream.Sink {
    protected void onStreamAllocated() {
    this.headers = Preconditions.checkNotNull(headers, "headers");
import java.util.Map;
 * Unless required by applicable law or agreed to in writing, software
      }
    if (existingAnnotations == null) {
    @GuardedBy("lock")
          statsTraceCtx.clientOutboundHeaders();
    }
      super.transportDataReceived(ReadableBuffers.wrap(buffer), endOfStream);
        builder.setHttpMethod("GET");
      Object lock,
    void processTrailers(List<Map.Entry<String, String>> trailerList) {
    return !CONTENT_TYPE_KEY.name().equalsIgnoreCase(key)
        Log.v(LOG_TAG, "onResponseHeadersReceived. Header=" + info.getAllHeadersAsList());
    private void transportDataReceived(ByteBuffer buffer, boolean endOfStream) {
    private boolean streamReady;
      stream.start();
      synchronized (state.lock) {
    }
    @Override
import io.grpc.cronet.CronetChannelBuilder.StreamBuilderFactory;
        state.onSentBytes(buffer.position());
    @Override
  private final Runnable startCallback;

    }
import java.util.Collections;
  private final TransportState state;
      CallOptions.Key.create("cronet-annotations");
        Log.v(LOG_TAG, "onFailed");
   * Sets the read buffer size which the GRPC layer will use to read data from Cronet. Higher buffer
      if (payload != null) {
      final Metadata headers,
      int maxMessageSize,
      boolean alwaysUsePut,
 */

      }
    this.annotation = callOptions.getOption(CRONET_ANNOTATION_KEY);
      if (endOfStream && trailerList != null) {
    public TransportState(
      synchronized (state.lock) {
    private void enqueuePendingData(PendingData data) {
    this.readBufferSize = callOptions.getOption(CRONET_READ_BUFFER_SIZE_KEY);
    // Now add any application-provided headers.
          return;
        return trailerList != null && state.readClosed;
        WritableBuffer buffer, boolean endOfStream, boolean flush, int numMessages) {
    public void onFailed(BidirectionalStream stream, UrlResponseInfo info,
        ByteBuffer byteBuffer;
    @Override
      }
      if (Log.isLoggable(LOG_TAG, Log.VERBOSE)) {
    throw new UnsupportedOperationException("Cronet does not support overriding authority");
        if (annotation != null) {
    }
          reportHeaders(info.getAllHeadersAsList(), true);
    private final Object lock;
        } else {
        state.streamReady = true;
    @Override
    private final Collection<PendingData> pendingData = new ArrayList<>();
    }
import static io.grpc.internal.GrpcUtil.CONTENT_TYPE_KEY;
import io.grpc.internal.TransportFrameUtil;
    builder.addHeader("te", GrpcUtil.TE_TRAILERS);
  private final Sink sink = new Sink();
    // All non-pseudo headers must come after pseudo headers.
        builder.delayRequestHeadersUntilFirstFlush(true);
          InternalMetadata.newMetadata(TransportFrameUtil.toRawSerializedHeaders(headerValues));
      }
  @Override

    }

  private static class PendingData {
        }
      }
        // The endOfStream in gRPC has a different meaning so we always call transportDataReceived
        }
import com.google.common.base.Preconditions;
    @GuardedBy("lock")
        transportHeadersReceived(metadata);
    // TODO(ericgribkoff): make a String-based version to avoid unnecessary conversion between
    @Override
    }
      }
        TransportTracer transportTracer, CallOptions options) {
      newAnnotations = new ArrayList<>();
      this.lock = Preconditions.checkNotNull(lock, "lock");
        headerList.add(entry.getKey());
      List<String> headerList = new ArrayList<>();
  public Attributes getAttributes() {
      if (Log.isLoggable(LOG_TAG, Log.VERBOSE)) {
      // TODO(ericgribkoff): log an error or throw an exception
    this.state = new TransportState(maxMessageSize, statsTraceCtx, lock, transportTracer,
  // TODO(ericgribkoff): move header related method to a common place like GrpcUtil.
    protected void http2ProcessingFailed(Status status, boolean stopDelivery, Metadata trailers) {
        if (annotations != null) {
      if (!haveTrailersBeenReported()) {
    public void bytesRead(int processedBytes) {
    boolean flush;
      Log.v(LOG_TAG, "BidirectionalStream.write");
      final String url,
    private int bytesPendingProcess;
 * See the License for the specific language governing permissions and
        onSendingBytes(byteBuffer.remaining());
    public void onResponseHeadersReceived(BidirectionalStream stream, UrlResponseInfo info) {
        state.readClosed = endOfStream;
    // Only delay flushing header for unary rpcs.
    boolean endOfStream;
      if (endOfStream) {
      }
    if (stream == null) {
        readClosed = state.readClosed;
    @GuardedBy("lock")


        headerValues[i + 1] = headerList.get(i + 1).getBytes(StandardCharsets.UTF_8);
        if (stream != null) {
import javax.annotation.Nullable;
    // HTTP/2 headers can not be created as keys because Header.Key disallows the ':' character.
import java.util.concurrent.Executor;
          status = toGrpcStatus(info);
import io.grpc.Metadata;
        UrlResponseInfo.HeaderBlock trailers) {
        } else if (info != null) {
    private void transportHeadersReceived(Metadata metadata, boolean endOfStream) {
        useGetForSafeMethods && method.isSafe());
        }
      }
      this.buffer = buffer;
      CallOptions.Key.create("cronet-annotation");
      // Otherwise report trailers in onReadCompleted, or onSucceeded.
      synchronized (state.lock) {
 *     http://www.apache.org/licenses/LICENSE-2.0
class CronetClientStream extends AbstractClientStream {
 *

    }
        CronetException error) {
   */
    this.url = Preconditions.checkNotNull(url, "url");
      }
  }
        transportTrailersReceived(metadata);
    @Override
    // Psuedo-headers are set by cronet.
        } else {
import java.util.Collection;
    private boolean readClosed;
    @Override
          transport.finishStream(CronetClientStream.this, reason);
    }
    @GuardedBy("lock")
        state.cancelReason = reason;
      }
      }
      if (Log.isLoggable(LOG_TAG, Log.VERBOSE)) {
        path += "?" + BaseEncoding.base64().encode(payload);
import io.grpc.CallOptions;

    PendingData(ByteBuffer buffer, boolean endOfStream, boolean flush) {
  }
    this.idempotent = (usePutForIdempotentMethods && method.isIdempotent()) || alwaysUsePut;
    @GuardedBy("lock")
    return callOptions.withOption(


    for (int i = 0; i < serializedHeaders.length; i += 2) {
    }
          return;
      if (Log.isLoggable(LOG_TAG, Log.VERBOSE)) {
    }
    this.startCallback = Preconditions.checkNotNull(startCallback, "startCallback");

import java.util.ArrayList;
          state.enqueuePendingData(new PendingData(byteBuffer, endOfStream, flush));
        // There's no pending onReadCompleted callback so we can report trailers now.
        if (state.cancelReason != null) {

  class BidirectionalStreamCallback extends BidirectionalStream.Callback {
      stream.read(ByteBuffer.allocateDirect(readBufferSize));
    }

  private final String userAgent;


      if (annotation != null || annotations != null) {


import java.util.List;
    this.userAgent = Preconditions.checkNotNull(userAgent, "userAgent");
  @Override
    public void start(StreamBuilderFactory factory) {
    byte[][] serializedHeaders = TransportFrameUtil.toHttp2Headers(headers);
 * Client stream for the cronet transport.
        if (buffer.remaining() != 0) {

      }
        } else {
 * limitations under the License.
    public void cancel(Status reason) {
          Log.v(LOG_TAG, "BidirectionalStream.read");
      newAnnotations = new ArrayList<>(existingAnnotations);
          streamWrite(byteBuffer, endOfStream, flush);
        reportHeaders(trailerList, true);
        }
    public void onCanceled(BidirectionalStream stream, UrlResponseInfo info) {
        if (Log.isLoggable(LOG_TAG, Log.VERBOSE)) {
    ByteBuffer buffer;
      synchronized (state.lock) {
    public void writeFrame(
      finishStream(Status.UNAVAILABLE.withCause(error));
    }
 * distributed under the License is distributed on an "AS IS" BASIS,

      pendingData.clear();
    @Override
  final boolean idempotent;
   * org.chromium.net.RequestFinishedInfo.Listener}.
    }

  protected Sink abstractClientStreamSink() {
/**

      reportHeaders(info.getAllHeadersAsList(), false);
      MethodDescriptor<?, ?> method,
    @GuardedBy("lock")
  }
          byteBuffer = ((CronetWritableBuffer) buffer).buffer();
    private boolean cancelSent = false;
      }
package io.grpc.cronet;
    this.annotations = callOptions.getOption(CRONET_ANNOTATIONS_KEY);
      synchronized (state.lock) {

        if (buffer != null) {
  }
          ((Buffer) byteBuffer).flip();

          state.transportDataReceived(buffer, false);
    @GuardedBy("lock")
  /**
    @GuardedBy("lock")
        } else if (info != null) {
    }

    builder.addHeader(USER_AGENT_KEY.name(), userAgent);
}
import android.util.Log;
    }
      return;
  static final CallOptions.Key<Integer> CRONET_READ_BUFFER_SIZE_KEY =
        return;
      }
 * You may obtain a copy of the License at
      }
  static final CallOptions.Key<Object> CRONET_ANNOTATION_KEY =
      ((Buffer) buffer).flip();
    }
  private void streamWrite(ByteBuffer buffer, boolean endOfStream, boolean flush) {

    newAnnotations.add(annotation);
      bytesPendingProcess += buffer.remaining();
  }
        builder.addHeader(key, value);
      Runnable startCallback,
    }
      }
 *
        }
  private BidirectionalStream stream;
        state.transportHeadersReceived(metadata, endOfStream);



      CronetClientTransport transport,
  private final Metadata headers;
      transportReportStatus(status, stopDelivery, trailers);
        Log.v(LOG_TAG, "onReadCompleted. Size=" + buffer.remaining());
  }
      synchronized (lock) {
    @Override
        Log.v(LOG_TAG, "BidirectionalStream.flush");
    @GuardedBy("lock")
        String value = new String(serializedHeaders[i + 1], StandardCharsets.UTF_8);
import static io.grpc.internal.GrpcUtil.TE_HEADER;
  CronetClientStream(
    private void clearPendingData() {
  protected TransportState transportState() {
      }
    private Status cancelReason;
      stream.cancel();
      }
        Log.v(LOG_TAG, "onWriteCompleted");
      TransportTracer transportTracer,
      }
    @VisibleForTesting
        state.clearPendingData();
        ByteBuffer buffer, boolean endOfStream) {
      startCallback.run();
      if (isApplicationHeader(key)) {
          byteBuffer = EMPTY_BUFFER;
  }
  private static final String LOG_TAG = "grpc-java-cronet";
      super.onStreamAllocated();
    }
    // String and byte array.

    }
        && !USER_AGENT_KEY.name().equalsIgnoreCase(key)
          status = state.cancelReason;
import io.grpc.internal.Http2ClientStreamTransportState;

/*
        && !TE_HEADER.name().equalsIgnoreCase(key);
  @Override
          status = Status.CANCELLED.withDescription("stream cancelled without reason");
    }

      String key = new String(serializedHeaders[i], StandardCharsets.UTF_8);
      for (PendingData data : pendingData) {
    return sink;
        int maxMessageSize, StatsTraceContext statsTraceCtx, Object lock,
    stream.write(buffer, endOfStream);
    @GuardedBy("lock")
    @Override
    public void deframeFailed(Throwable cause) {
      }
      } else {
      finishStream(toGrpcStatus(info));
      }
  final int readBufferSize;
    private boolean firstWriteComplete;
        // with endOfStream=false.
  public void setAuthority(String authority) {
    return Attributes.EMPTY;
      pendingData.add(data);
import java.nio.Buffer;
import io.grpc.internal.StatsTraceContext;
          state.firstWriteComplete = true;
      BidirectionalStream.Builder builder =
 * Copyright 2016 The gRPC Authors
  private void setGrpcHeaders(BidirectionalStream.Builder builder) {
      Preconditions.checkNotNull(stream, "stream must not be null");
      // streamFactory will be set by startCallback, unless the transport is in go-away state
