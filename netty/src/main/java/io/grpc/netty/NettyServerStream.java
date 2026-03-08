 * Licensed under the Apache License, Version 2.0 (the "License");
    }
  private final TransportState state;
      }
    }
  private final String authority;
      }
    }
                     PerfMark.traceTask("NettyServerStream$TransportState.runOnTransportThread")) {

    private final EventLoop eventLoop;
      transportReportStatus(status);
      }

        Preconditions.checkArgument(numMessages >= 0);
  }
    public Tag tag() {
      handler.getWriteQueue().scheduleFlush();
        final int numBytes = bytebuf.readableBytes();
        Http2Stream http2Stream,
        r.run();
    @Override
      // Remove the bytes from outbound flow control, optionally notifying
    public int id() {
    @Override
    public void writeFrame(WritableBuffer frame, boolean flush, final int numMessages) {
        NettyServerHandler handler,
  private static final Logger log = Logger.getLogger(NettyServerStream.class.getName());
    private void onWriteFrameData(ChannelFuture future, int numMessages, int numBytes) {
          @Override
        writeQueue.enqueue(trailersCommand, true)
    }
      if (eventLoop.inEventLoop()) {
  private final WriteQueue writeQueue;
 *
class NettyServerStream extends AbstractServerStream {
        onSendingBytes(numBytes);
}
  }
  }
        ChannelFutureListener failureListener =
    @Override
    /**
    }
 * You may obtain a copy of the License at
  public String getAuthority() {
    @Override
      log.log(Level.WARNING, "Exception processing message", cause);
        writeQueue.enqueue(new SendGrpcFrameCommand(transportState(), bytebuf, false), flush)
    private void handleWriteFutureFailures(ChannelFuture future) {
        ByteBuf bytebuf = ((NettyWritableBuffer) frame).bytebuf().touch();
              PerfMark.linkIn(link);
        getTransportTracer().reportMessageSent(numMessages);
 * Copyright 2014 The gRPC Authors
import io.perfmark.Link;
      }
    }
    private final Tag tag;

        handleWriteFutureFailures(future);
  public int streamId() {
      } else {

 * you may not use this file except in compliance with the License.


        writeQueue.enqueue(headersCommand, flush)
      return http2Stream.id();
      try (TaskCloseable ignore = PerfMark.traceTask("NettyServerStream$Sink.writeHeaders")) {
        String methodName) {
    // Read the id early to avoid reading transportState later.
  @Override
      if (future.isSuccess()) {
      this.http2Stream = checkNotNull(http2Stream, "http2Stream");
      } else {
        return;
      super(maxMessageSize, statsTraceCtx, transportTracer);

      }
  protected TransportState transportState() {

    @Override
import io.grpc.Metadata;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.perfmark.PerfMark;

    @Override
/**
  }
    }
      try (TaskCloseable ignore = PerfMark.traceTask("NettyServerStream$Sink.writeFrame")) {
 * Server stream for a Netty HTTP2 transport. Must only be called from the sending application


      // the failed future would be an IO error that closed the stream.
     */
/*
import io.grpc.Status;
  private final Attributes attributes;
        StatsTraceContext statsTraceCtx,
            .addListener(failureListener);
            }
    public void writeTrailers(Metadata trailers, boolean headersSent, Status status) {
      try (TaskCloseable ignore = PerfMark.traceTask("NettyServerStream$Sink.cancel")) {
        SendResponseHeadersCommand headersCommand =
            .addListener((ChannelFutureListener) transportState()::handleWriteFutureFailures);
        EventLoop eventLoop,
import io.grpc.internal.AbstractServerStream;
      handler.getWriteQueue().enqueue(CancelServerStreamCommand.withReason(this, status), true);
      Status status = Status.fromThrowable(cause);
 */
      String authority,
      StatsTraceContext statsTraceCtx) {

      // However, we still need handle any unexpected failures raised in Netty.
  @Override
 *
    return sink;
    return authority;

    return state;
      // Normally we don't need to do anything on frame write failures because the cause of
    public void bytesRead(int processedBytes) {

        // Add the bytes to outbound flow control.
    this.attributes = checkNotNull(transportAttrs);
      this.tag = PerfMark.createTag(methodName, http2Stream.id());
  public NettyServerStream(
  @Override
  }
      transportReportStatus(status);
  protected Sink abstractServerStreamSink() {
      // CancelServerStreamCommand commands.
        Http2Headers http2Trailers = Utils.convertTrailers(trailers, headersSent);
              PerfMark.attachTag(tag);
import io.netty.channel.ChannelFuture;
  public Attributes getAttributes() {
    this.state = checkNotNull(state, "transportState");
        eventLoop.execute(new Runnable() {
    private final Http2Stream http2Stream;
      this.eventLoop = eventLoop;

      TransportState state,
 * See the License for the specific language governing permissions and
      implements StreamIdHolder {
      }
    @Override
      super.inboundDataReceived(new NettyReadableBuffer(frame.retain()), endOfStream);
 * thread.
  @Override
import static com.google.common.base.Preconditions.checkNotNull;

    }
    return attributes;
    void inboundDataReceived(ByteBuf frame, boolean endOfStream) {
    public void deframeFailed(Throwable cause) {
import io.netty.channel.Channel;
        onSentBytes(numBytes);
        Http2Headers http2headers = Utils.convertServerHeaders(headers);
import java.util.logging.Logger;
    }
import io.grpc.internal.StatsTraceContext;
  }
        SendResponseHeadersCommand trailersCommand =
        });

      try (TaskCloseable ignore = PerfMark.traceTask("NettyServerStream$Sink.writeTrailers")) {
        writeQueue.enqueue(CancelServerStreamCommand.withReset(transportState(), status), true);
    @Override
  }
        TransportTracer transportTracer,
            SendResponseHeadersCommand.createHeaders(transportState(), http2headers);
 *
import io.grpc.internal.TransportTracer;
     * Called to process a failure in HTTP/2 processing.
      }
    }
    private final NettyServerHandler handler;
  public static class TransportState extends AbstractServerStream.TransportState
            SendResponseHeadersCommand.createTrailers(transportState(), http2Trailers, status);
    this.writeQueue = state.handler.getWriteQueue();
      Channel channel,
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.EventLoop;
      http2ProcessingFailed(Utils.statusFromThrowable(future.cause()));
      this.handler = checkNotNull(handler, "handler");
        int maxMessageSize,
    }
import io.perfmark.Tag;
      return tag;
            .addListener((ChannelFutureListener) transportState()::handleWriteFutureFailures);
 * Unless required by applicable law or agreed to in writing, software
import io.netty.buffer.ByteBuf;
            try (TaskCloseable ignore =
              r.run();
    }

      // the client that they can send more bytes.
      if (future.isSuccess() || isStreamDeallocated()) {
    this.streamId = transportState().id();
import com.google.common.base.Preconditions;
  private final int streamId;
      // Future failed, fail RPC.




 * distributed under the License is distributed on an "AS IS" BASIS,
      // isStreamDeallocated() check protects from spamming stream resets by scheduling multiple
      Attributes transportAttrs,
      handler.returnProcessedBytes(http2Stream, processedBytes);
        final Link link = PerfMark.linkOut();
      handler.getWriteQueue().enqueue(CancelServerStreamCommand.withReset(this, status), true);
  /** This should only be called from the transport thread. */
    public TransportState(

    public void runOnTransportThread(final Runnable r) {

import java.util.logging.Level;
  }

    }
    super(new NettyWritableBufferAllocator(channel.alloc()), statsTraceCtx);
import io.grpc.internal.WritableBuffer;
  private class Sink implements AbstractServerStream.Sink {
            future -> transportState().onWriteFrameData(future, numMessages, numBytes);
    @Override
  private final Sink sink = new Sink();


    }
import io.netty.handler.codec.http2.Http2Stream;
  @Override
import io.perfmark.TaskCloseable;
    public void cancel(Status status) {
    public void writeHeaders(Metadata headers, boolean flush) {
import io.netty.handler.codec.http2.Http2Headers;
    protected void http2ProcessingFailed(Status status) {
import io.grpc.Attributes;
          public void run() {
 */
          }
    this.authority = authority;
 * limitations under the License.
package io.grpc.netty;
    return streamId;
