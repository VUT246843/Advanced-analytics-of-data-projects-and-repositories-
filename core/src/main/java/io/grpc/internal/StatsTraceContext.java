}
   */
import io.grpc.Status;
   * Returns a copy of the tracer list.
    }
    }
 * Licensed under the Apache License, Version 2.0 (the "License");
  /**

  public void outboundMessage(int seqNo) {
      tracer.outboundUncompressedSize(bytes);
   * See {@link StreamTracer#outboundUncompressedSize}.
  }
  public void inboundMessageRead(int seqNo, long optionalWireSize, long optionalUncompressedSize) {
   * <p>Called from {@link io.grpc.internal.Framer}.
  }
      ((ClientStreamTracer) tracer).outboundHeaders();
    }
    for (StreamTracer tracer : tracers) {
  }
 */
   * See {@link StreamTracer#inboundUncompressedSize}.
   *
   * Factory method for the server-side.
    for (ClientStreamTracer tracer : tracers) {
  }
  public List<StreamTracer> getTracersForTest() {
  /**

  public void serverCallStarted(ServerCallInfo<?, ?> callInfo) {
  public void outboundUncompressedSize(long bytes) {
  /**
  /**
   *

    StreamTracer[] tracers = new StreamTracer[factories.size()];
      tracer.inboundUncompressedSize(bytes);
    }

/*
   */
  }
   * See {@link ClientStreamTracer#inboundHeaders}.  For client-side only.
  }

    this.tracers = tracers;
  /**
  private final StreamTracer[] tracers;
  public void inboundUncompressedSize(long bytes) {
  /**
  }
import io.grpc.Attributes;
    StatsTraceContext ctx = new StatsTraceContext(tracers);
  }
 * You may obtain a copy of the License at
import io.grpc.StreamTracer;
   * <p>Called from {@link io.grpc.internal.MessageDeframer}.
    }
  /**
   * <p>Called from {@link io.grpc.internal.Framer}.
      String fullMethodName,

 *
import io.grpc.Metadata;
    for (StreamTracer tracer : tracers) {
    for (StreamTracer tracer : tracers) {

  @SuppressWarnings("UnusedTypeParameter")
   *
      tracer.outboundMessageSent(seqNo, optionalWireSize, optionalUncompressedSize);
   *
    if (closed.compareAndSet(false, true)) {
   * See {@link ServerStreamTracer#filterContext}. For server-side only.
/**
    return ctx;
  public static final StatsTraceContext NOOP = new StatsTraceContext(new StreamTracer[0]);
   *
      tracer.outboundWireSize(bytes);
package io.grpc.internal;
   * <p>Transport-specific, thus should be called by transport implementations.
  /**
    for (StreamTracer tracer : tracers) {

   */
 * Unless required by applicable law or agreed to in writing, software
   */

  private final AtomicBoolean closed = new AtomicBoolean(false);
   */
   *
 * distributed under the License is distributed on an "AS IS" BASIS,
      checkNotNull(ctx, "%s returns null context", tracer);
  public void outboundWireSize(long bytes) {
 * Copyright 2016 The gRPC Authors

import io.grpc.ServerStreamTracer.ServerCallInfo;
  public static StatsTraceContext newServerContext(
  @VisibleForTesting
  /**
  }
import io.grpc.ClientStreamTracer;
import java.util.ArrayList;

    }
 * you may not use this file except in compliance with the License.
 *
 *
      ((ClientStreamTracer) tracer).inboundTrailers(trailers);
   * <p>Called from {@link io.grpc.internal.MessageDeframer}.
  public void outboundMessageSent(int seqNo, long optionalWireSize, long optionalUncompressedSize) {
   * See {@link StreamTracer#inboundWireSize}.

   *
    for (StreamTracer tracer : tracers) {
import static com.google.common.base.Preconditions.checkNotNull;
   */
   *
    }
   * See {@link ClientStreamTracer#outboundHeaders}.  For client-side only.
    }
   */
   * See {@link StreamTracer#inboundMessage(int)}.
   * See {@link ServerStreamTracer#serverCallStarted}.  For server-side only.
import javax.annotation.concurrent.ThreadSafe;
@ThreadSafe
   *

    }

   * <p>Called from {@link io.grpc.internal.Framer}.
   * <p>Called from abstract stream implementations.
import io.grpc.Context;
   */
  /**
  }
   */
 */
  public void inboundWireSize(long bytes) {
   */
   * <p>Called from {@link io.grpc.internal.ServerImpl}.
      tracer.streamCreated(transportAtts, headers);
   * See {@link StreamTracer#outboundMessage(int)}.
      ClientStreamTracer[] tracers, Attributes transportAtts, Metadata headers) {
    }
  }
    Context ctx = checkNotNull(context, "context");
  public void clientOutboundHeaders() {
    for (StreamTracer tracer : tracers) {
  public void clientInboundTrailers(Metadata trailers) {
  }
   * <p>Called from {@link io.grpc.internal.MessageDeframer}.
   * <p>Called from {@link io.grpc.internal.MessageDeframer}.
  public void streamClosed(Status status) {
    }
    return new ArrayList<>(Arrays.asList(tracers));
   */
   * Factory method for the client-side.
   */

      }
import java.util.Arrays;
import java.util.List;
      ((ClientStreamTracer) tracer).inboundHeaders(headers);
    }
      tracers[i] = factories.get(i).newServerStreamTracer(fullMethodName, headers);
  /**
  }
   */
  }
   * See {@link ClientStreamTracer#inboundTrailers}.  For client-side only.
    for (int i = 0; i < tracers.length; i++) {
    }
   *
      return NOOP;
  @VisibleForTesting
  /**
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.


      tracer.inboundWireSize(bytes);
    for (StreamTracer tracer : tracers) {

    for (StreamTracer tracer : tracers) {
   *
   * <p>Called from abstract stream implementations.
    for (StreamTracer tracer : tracers) {
      List<? extends ServerStreamTracer.Factory> factories,
      ctx = ((ServerStreamTracer) tracer).filterContext(ctx);

   */
    }
   *
      ((ServerStreamTracer) tracer).serverCallStarted(callInfo);
        tracer.streamClosed(status);
   * <p>Called from abstract stream implementations.
 *     http://www.apache.org/licenses/LICENSE-2.0

    }
 * The stats and tracing information for a stream.
      tracer.outboundMessage(seqNo);
    for (StreamTracer tracer : tracers) {
   * See {@link StreamTracer#streamClosed}. This may be called multiple times, and only the first
   * See {@link StreamTracer#outboundWireSize}.
    }
    if (factories.isEmpty()) {
  /**
      for (StreamTracer tracer : tracers) {
   */
    for (StreamTracer tracer : tracers) {
   */
import com.google.common.annotations.VisibleForTesting;
import io.grpc.ServerStreamTracer;
   * See {@link StreamTracer#outboundMessageSent}.
 * See the License for the specific language governing permissions and
  }
    for (StreamTracer tracer : tracers) {
public final class StatsTraceContext {
  /**
    return new StatsTraceContext(tracers);
      tracer.inboundMessage(seqNo);
   *
  /**
   *
   * value will be taken.
  StatsTraceContext(StreamTracer[] tracers) {
   * See {@link StreamTracer#inboundMessageRead}.
 * limitations under the License.
      Metadata headers) {
  /**
  public void inboundMessage(int seqNo) {
   */
  }
      tracer.inboundMessageRead(seqNo, optionalWireSize, optionalUncompressedSize);
    for (StreamTracer tracer : tracers) {
  /**
    }
  }
  }
   * <p>Called from {@link io.grpc.internal.Framer}.
   * <p>Called from {@link io.grpc.internal.ServerImpl}.
import java.util.concurrent.atomic.AtomicBoolean;

    return ctx;

  public void clientInboundHeaders(Metadata headers) {

  public static StatsTraceContext newClientContext(
  public <ReqT, RespT> Context serverFilterContext(Context context) {
