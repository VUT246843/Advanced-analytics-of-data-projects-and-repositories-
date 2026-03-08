        onSentBytes(numBytes);
      try (TaskCloseable ignore = PerfMark.traceTask("NettyClientStream$Sink.writeFrame")) {
              transportState().transportReportStatus(
  }
import io.grpc.internal.StatsTraceContext;
package io.grpc.netty;
 * limitations under the License.
import io.grpc.internal.WritableBuffer;
      try (TaskCloseable ignore =
    @Override
        // while writing DATA frames would be an IO error and the stream is already closed.
          !method.getType().clientSendsOneMessage() || get).addListener(failureListener);
      return id;
      // id should be positive
import io.grpc.Attributes;
      StatsTraceContext statsTraceCtx,
      if (endOfStream) {
        int maxMessageSize,
  protected Sink abstractClientStreamSink() {
      this.methodName = checkNotNull(methodName, "methodName");
      AsciiString defaultPath = (AsciiString) methodDescriptorAccessor.geRawMethodName(method);
import javax.annotation.Nullable;
    }
        NettyClientHandler handler,
  }
  private static final InternalMethodDescriptor methodDescriptorAccessor =
      checkArgument(id > 0, "id must be positive %s", id);

      http2ProcessingFailed(Status.fromThrowable(cause), true, new Metadata());
    private final EventLoop eventLoop;
      if (get) {
          if (!future.isSuccess()) {
    }
      }
      } else {
 */
        if (!isOutboundClosed()) {
import io.grpc.CallOptions;

 * Client stream for a Netty transport. Must only be called from the sending application

  public abstract static class TransportState extends Http2ClientStreamTransportState
      MethodDescriptor<?, ?> method,
    private static final int NON_EXISTENT_ID = -1;
        // Add the bytes to outbound flow control.
      checkNotNull(http2Stream, "http2Stream");
    public int id() {
    private Tag tag;
      } else if (!isStreamDeallocated()) {
    public void writeFrame(
    this.scheme = checkNotNull(scheme, "scheme");
      transportReportStatus(status, stopDelivery, trailers);
        }
import io.netty.handler.codec.http2.Http2Headers;
      if (future.isSuccess() && http2Stream() == null) {
        public void operationComplete(ChannelFuture future) throws Exception {
    protected void http2ProcessingFailed(Status status, boolean stopDelivery, Metadata trailers) {

        // Remove the bytes from outbound flow control, optionally notifying
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.netty.channel.Channel;
 * You may obtain a copy of the License at
  private AsciiString authority;

        r.run();
    }
    @Override

      this.http2Stream = http2Stream;
      boolean get = (requestPayload != null);
import io.grpc.MethodDescriptor;
    public void setHttp2Stream(Http2Stream http2Stream) {
    this.authority = AsciiString.of(checkNotNull(authority, "authority"));
      return tag;
            new AsciiString(defaultPath + "?" + BaseEncoding.base64().encode(requestPayload));
    @Override
  private final TransportState state;
        // Normally we don't need to do anything here because the cause of a failed future
      }
      TransportState state,
    this.method = checkNotNull(method, "method");
    public final Tag tag() {

    @Nullable
import io.grpc.Metadata;
        WritableBuffer frame, boolean endOfStream, boolean flush, int numMessages) {
        // Forge the query string
import com.google.common.base.Preconditions;
      return this.id == NON_EXISTENT_ID || this.id == 0;
    @Override
  }

import io.netty.handler.codec.http2.Http2Stream;
 * Copyright 2015 The gRPC Authors
        @Override
    }
    this.userAgent = userAgent;
      // before it began and Netty is purging pending writes from the flow-controller.
    private final String methodName;
    this.authority = checkNotNull(authority, "authority");
 * Licensed under the Apache License, Version 2.0 (the "License");
    /**
    /**
      handler.getWriteQueue().enqueue(new CancelClientStreamCommand(this, status), true);
     * Sets the underlying Netty {@link Http2Stream} for this stream. This must be called in the
      checkState(this.http2Stream == null, "Can only set http2Stream once");
 */
 * you may not use this file except in compliance with the License.
      this.handler = checkNotNull(handler, "handler");
import io.grpc.internal.Http2ClientStreamTransportState;
  private class Sink implements AbstractClientStream.Sink {
      }



        transportTracer,
      if (numBytes > 0) {
        callOptions,
      // Now that the stream has actually been initialized, call the listener's onReady callback if

    public void deframeFailed(Throwable cause) {
      handler.getWriteQueue().scheduleFlush();
      } else {
          new CreateStreamCommand(http2Headers, transportState(), shouldBeCountedForInUse(), get),
      Channel channel,
  private final AsciiString userAgent;
            Status s = transportState().handler.getLifecycleManager().getShutdownStatus();
    private Http2Stream http2Stream;

      Preconditions.checkArgument(numMessages >= 0);
    /**
    public void writeHeaders(Metadata headers, byte[] requestPayload) {
        // However, we still need handle any unexpected failures raised in Netty.
      AsciiString authority,
    }
import io.grpc.internal.TransportTracer;

import com.google.common.io.BaseEncoding;
        writeQueue.enqueue(new CancelClientStreamCommand(transportState(), status), true);
        getTransportTracer().reportMessageSent(numMessages);

  private final AsciiString scheme;
      checkState(this.id == 0, "Id has been previously set: %s", this.id);
    }
      AsciiString userAgent,
            if (s == null) {

import io.grpc.Status;

            // receive the exceptionCaught because NettyClientHandler does not propagate it).
      // If the future succeeds when http2stream is null, the stream has been cancelled
    }
        writeFrameInternal(frame, endOfStream, flush, numMessages);
      }
        onSendingBytes(numBytes);
  public Attributes getAttributes() {
            .addListener(failureListener);
      AsciiString httpMethod;
  }
    }
        WritableBuffer frame, boolean endOfStream, boolean flush, final int numMessages) {
      }
            // When the channel is shutdown, the lifecycle manager has a better view of the failure,
 *
    boolean isNonExistent() {

import io.netty.buffer.ByteBuf;
     * context of the transport thread.
     */

 * See the License for the specific language governing permissions and
    }
    return state;
    public Http2Stream http2Stream() {
  @Override
    protected abstract Status statusFromFailedFuture(ChannelFuture f);
    void transportHeadersReceived(Http2Headers headers, boolean endOfStream) {
            }
  protected TransportState transportState() {
               PerfMark.traceTask("NettyClientStream$Sink.writeHeaders")) {
    private int id;
      if (defaultPath == null) {
      implements StreamIdHolder {
    @Override
      new InternalMethodDescriptor(
        // the client that they can send more bytes.
class NettyClientStream extends AbstractClientStream {

        CallOptions options) {
    }
        String methodName,
import io.grpc.InternalKnownTransport;
    void transportDataReceived(ByteBuf frame, boolean endOfStream) {
  @Override
    public void setId(int id) {
        ChannelFutureListener failureListener =
      }
    }
      Http2Headers http2Headers = Utils.convertClientHeaders(headers, scheme, defaultPath,
    /**
     */

      } else {
import io.grpc.InternalMethodDescriptor;
 * thread.
import static io.netty.buffer.Unpooled.EMPTY_BUFFER;
      }
    }
    private void writeHeadersInternal(Metadata headers, byte[] requestPayload) {
      this.eventLoop = checkNotNull(eventLoop, "eventLoop");
        defaultPath =
  public void setAuthority(String authority) {
}
      AsciiString scheme,
    }
      ChannelFutureListener failureListener = new ChannelFutureListener() {
        // Note: isStreamDeallocated() protects from spamming stream resets by scheduling multiple
  NettyClientStream(
        // TODO(ericgribkoff) Add the key back to the query string
        transportHeadersReceived(Utils.convertHeaders(headers));

      final int numBytes = bytebuf.readableBytes();
        }
/*
          handler.getWriteQueue().enqueue(new CancelClientStreamCommand(this, null), true);
     * Marks the stream state as if it had never existed.  This can happen if the stream is
  private final Sink sink = new Sink();
     */
      super(maxMessageSize, statsTraceCtx, transportTracer, options);

      // appropriate.
import static com.google.common.base.Preconditions.checkArgument;
 * distributed under the License is distributed on an "AS IS" BASIS,
      checkState(this.id == 0, "id has been previously set: %s", this.id);
    @Override
  }
/**
      return http2Stream;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    }
        eventLoop.execute(r);
      this.id = NON_EXISTENT_ID;
        useGetForSafeMethods && method.isSafe());
    return state.handler.getAttributes();
    public void bytesRead(int processedBytes) {
    public void runOnTransportThread(final Runnable r) {
      ByteBuf bytebuf =
  private final WriteQueue writeQueue;
          authority, httpMethod, userAgent);
    private void onWriteFrameData(ChannelFuture future, int numMessages, int numBytes) {

     */

            // Stream creation failed. Close the stream if not already closed.
        writeHeadersInternal(headers, requestPayload);
import io.netty.channel.EventLoop;
      // Write the command requesting the creation of the stream.
        new NettyWritableBufferAllocator(channel.alloc()),
      Metadata headers,
        statsTraceCtx,


          frame == null ? EMPTY_BUFFER : ((NettyWritableBuffer) frame).bytebuf().touch();
        httpMethod = Utils.HTTP_GET_METHOD;
  }
        methodDescriptorAccessor.setRawMethodName(method, defaultPath);
            // especially before negotiation completes (because the negotiator commonly doesn't
        // Future failed, fail RPC.
import io.netty.channel.ChannelFuture;
      tag = PerfMark.createTag(methodName);
    @Override
    protected TransportState(

      }
            new SendGrpcFrameCommand(transportState(), bytebuf, endOfStream), flush);
      }
      this.id = id;
import io.grpc.internal.AbstractClientStream;
      TransportTracer transportTracer,

            if (transportState().isNonExistent()) {
    this.state = checkNotNull(state, "transportState");
    private void writeFrameInternal(
     * cancelled after it is created, but before it has been started.
 *
  @Override
import static com.google.common.base.Preconditions.checkNotNull;
  @Override

        StatsTraceContext statsTraceCtx,

        // The frame is empty and will not impact outbound flow control. Just send it.

      transportDataReceived(new NettyReadableBuffer(frame.retain()), endOfStream);
     * May only be called from event loop.
    private final NettyClientHandler handler;
        transportTrailersReceived(Utils.convertTrailers(headers));
        defaultPath = new AsciiString("/" + method.getFullMethodName());
        httpMethod = Utils.HTTP_METHOD;
              s = transportState().statusFromFailedFuture(future);
      handler.returnProcessedBytes(http2Stream, processedBytes);
  private final MethodDescriptor<?, ?> method;
import io.perfmark.Tag;
    }
    super(
            } else {
import io.perfmark.TaskCloseable;
      } else {
    }
      }
      writeQueue.enqueue(
          }
                  s, RpcProgress.PROCESSED, true, new Metadata());
 * Unless required by applicable law or agreed to in writing, software
    void setNonExistent() {
      if (future.isSuccess()) {
    }
     * Intended to be overridden by NettyClientTransport, which has more information about failures.
      this.tag = PerfMark.createTag(methodName, id);
      CallOptions callOptions,
                  s, RpcProgress.MISCARRIED, true, new Metadata());

import io.perfmark.PerfMark;
      boolean useGetForSafeMethods) {
        headers,

      getTransportTracer().reportLocalStreamStarted();
    this.writeQueue = state.handler.getWriteQueue();
  }
        http2ProcessingFailed(statusFromFailedFuture(future), true, new Metadata());
        // CancelClientStreamCommand commands.
        writeQueue.enqueue(new SendGrpcFrameCommand(transportState(), bytebuf, endOfStream), flush)
  /** This should only be called from the transport thread. */
    @Override
      try (TaskCloseable ignore = PerfMark.traceTask("NettyClientStream$Sink.cancel")) {
    }

      };
     * Gets the underlying Netty {@link Http2Stream} for this stream.
 *
        return;
import io.netty.util.AsciiString;
          NettyClientTransport.class.getName().contains("grpc.netty.shaded")
import io.grpc.internal.ClientStreamListener.RpcProgress;

      onStreamAllocated();
            }
        TransportTracer transportTracer,
import static com.google.common.base.Preconditions.checkState;
      // Convert the headers into Netty HTTP/2 headers.
    public void cancel(Status status) {
    }
    }
    @Override
      if (eventLoop.inEventLoop()) {
              ? InternalKnownTransport.NETTY_SHADED : InternalKnownTransport.NETTY);
              transportState().transportReportStatus(
import io.netty.channel.ChannelFutureListener;

    return sink;
            future -> transportState().onWriteFrameData(future, numMessages, numBytes);
        writeQueue.enqueue(
        EventLoop eventLoop,
