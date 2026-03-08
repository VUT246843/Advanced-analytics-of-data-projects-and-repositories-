  @Nullable private static final AtomicIntegerFieldUpdater<ServerTracer> streamClosedUpdater;
      if (callEndedUpdater != null) {
      recordAnnotation(
   *        {@link MethodDescriptor#getFullMethodName}.
        callEnded = 1;
      isPendingStream = true;
  private final Tracer censusTracer;
    @SuppressWarnings("deprecation")
      SpanContext remoteSpan = headers.get(tracingHeader);
          "previous-rpc-attempts", AttributeValue.longAttributeValue(info.getPreviousAttempts()));
        int seqNo, long optionalWireSize, long optionalUncompressedSize) {
      span.end(createEndSpanOptions(status, isSampledToLocalTracing));
      // Safe usage of the unsafe trace API because CONTEXT_SPAN_KEY.get() returns the same value
    @SuppressWarnings("deprecation")
          censusTracer
  CallAttemptsTracerFactory newClientCallTracer(
    String messageDirection = type == MessageEvent.Type.SENT ? "↗ " : "↘ ";
    private final String fullMethodName;
    CallAttemptsTracerFactory(@Nullable Span clientSpan, MethodDescriptor<?, ?> method) {
import java.util.logging.Level;
    final Metadata.Key<SpanContext> tracingHeader;
import io.grpc.MethodDescriptor;
    } catch (Throwable t) {
      this.seqNo = seqNo;


      case ABORTED:
      this.seqNo = seqNo;
      case UNKNOWN:
    callEndedUpdater = tmpCallEndedUpdater;
    span.addAnnotation(inlineDescription, attributes);
              return censusPropagationBinaryFormat.toByteArray(context);
        status = Status.UNIMPLEMENTED;
      @Nullable Span clientSpan, MethodDescriptor<?, ?> method) {

                  super.onClose(status, trailers);
import io.grpc.Context;
    volatile int callEnded;
      if (info.getCallOptions().getOption(NAME_RESOLUTION_DELAYED) != null) {
        status = Status.NOT_FOUND;
import io.grpc.Channel;
        status = Status.CANCELLED;

        break;
        break;
      checkNotNull(fullMethodName, "fullMethodName");

          next.newCall(
 * Licensed under the Apache License, Version 2.0 (the "License");
    switch (grpcStatus.getCode()) {
      case UNIMPLEMENTED:
      this.isSampledToLocalTracing = isSampledToLocalTracing;
  }
      return new SimpleForwardingClientCall<ReqT, RespT>(call) {
  @VisibleForTesting
     * <p>Can be called from any thread without synchronization.  Calling it the second time or more

        throw new AssertionError("Unhandled status code " + grpcStatus.getCode());
    }
    return clientInterceptor;
    public void inboundUncompressedSize(long bytes) {
  }
  }

              .startSpan();
      this.tracingHeader = tracingHeader;
     * <p>Can be called from any thread without synchronization.  Calling it the second time or more
      case UNAUTHENTICATED:
 */
        break;
      case OK:
                logger.log(Level.FINE, "Failed to parse tracing header", e);
      case NOT_FOUND:

    }
        break;
import io.opencensus.trace.AttributeValue;
          AtomicIntegerFieldUpdater.newUpdater(ServerTracer.class, "streamClosed");

        break;
     * is a no-op.
        headers.discardAll(tracingHeader);
    volatile int streamClosed;
              },
        boolean isSampledToLocalTracing) {
    Map<String, AttributeValue> attributes = new HashMap<>();
      eventBuilder.setUncompressedMessageSize(optionalUncompressedSize);
    @Override
    }
import io.grpc.CallOptions;
    public void streamClosed(io.grpc.Status status) {
   */
    public void inboundUncompressedSize(long bytes) {
/**
   * Convert a full method name to a tracing span name.
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
    }
import static io.grpc.census.internal.ObservabilityCensusConstants.CLIENT_TRACE_SPAN_CONTEXT_KEY;
        status = Status.DATA_LOSS;
      };
     */
      this.parentSpan = checkNotNull(parentSpan, "parent span");
import java.util.Locale;
    return new CallAttemptsTracerFactory(clientSpan, method);
          return;
              span)
      Span parentSpan = io.opencensus.trace.unsafe.ContextUtils.getValue(Context.current());
        status = Status.UNAVAILABLE;
        span.addAnnotation("Delayed name resolution complete");
          parentSpan, MessageEvent.Type.RECEIVED, seqNo, false, bytes);
     * Record a finished call and mark the current time as the end time.
        }
        .setStatus(convertStatus(status))
   */
      recordAnnotation(
        status = Status.ALREADY_EXISTS;
    }
        status = Status.OUT_OF_RANGE;
      io.grpc.Status status, boolean sampledToLocalTracing) {
      status = status.withDescription(grpcStatus.getDescription());
      eventBuilder.setCompressedMessageSize(optionalWireSize);
        status = Status.UNKNOWN;
          "transparent-retry", AttributeValue.booleanAttributeValue(info.isTransparentRetry()));
      case CANCELLED:
     * Record a finished stream and mark the current time as the end time.
        }
                return SpanContext.INVALID;

        }
    }
      // as Tracer.getCurrentSpan() except when no value available when the return value is null

   *                 server-side
        status = Status.UNAUTHENTICATED;
    MessageEvent.Builder eventBuilder = MessageEvent.builder(type, seqNo);
      ClientCall<ReqT, RespT> call =
    @Override
import io.opencensus.trace.propagation.BinaryFormat;

    volatile int seqNo;
    }
          .setRecordEvents(true)
  }
      // because gRPC always creates a new Context for each of the server calls and does not
 * it's the tracer that reports the summary to Census.
        streamClosed = 1;
    String messageType = isCompressed ? "compressed" : "uncompressed";
  private static EndSpanOptions createEndSpanOptions(
    }
        status = Status.INTERNAL;
      case UNAVAILABLE:
    this.censusTracer = checkNotNull(censusTracer, "censusTracer");
              parentSpan)
        break;
      case OUT_OF_RANGE:
          span, MessageEvent.Type.SENT, seqNo, optionalWireSize, optionalUncompressedSize);
      recordAnnotation(
          span, MessageEvent.Type.RECEIVED, seqNo, false, bytes);
  }
                  tracerFactory.callEnded(status);
    String prefix = isServer ? "Recv" : "Sent";
        status = Status.DEADLINE_EXCEEDED;
      this.isSampledToLocalTracing = method.isSampledToLocalTracing();
     *
      final CallAttemptsTracerFactory tracerFactory = newClientCallTracer(clientSpan, method);
        int seqNo, long optionalWireSize, long optionalUncompressedSize) {
        .setSampleToLocalSpanStore(sampledToLocalTracing)
        status = Status.FAILED_PRECONDITION;
    return status;
    }
        }
      case DEADLINE_EXCEEDED:
  static String generateTraceSpanName(boolean isServer, String fullMethodName) {
import io.grpc.ForwardingClientCallListener.SimpleForwardingClientCallListener;
        break;
          .spanBuilderWithExplicitParent(
    public void inboundMessage(int seqNo) {
        break;

  private static final AtomicIntegerFieldUpdater<CallAttemptsTracerFactory> callEndedUpdater;
        break;
          return;
     TODO(dnvindhya): Replace deprecated ContextUtils usage with ContextHandleUtils to interact
 * Provides factories for {@link StreamTracer} that records traces to Census.
                return censusPropagationBinaryFormat.fromByteArray(serialized);

import io.grpc.ServerStreamTracer;
import java.util.logging.Logger;
    public void inboundMessageRead(
  }

  }
   */
    }



    @SuppressWarnings("ReferenceEquality")
    void callEnded(io.grpc.Status status) {

import com.google.common.annotations.VisibleForTesting;
 *
      attemptSpan.putAttribute(
  static Status convertStatus(io.grpc.Status grpcStatus) {
      case PERMISSION_DENIED:
          .setRecordEvents(true)
   * Returns the client interceptor that facilitates Census-based stats reporting.

 * See the License for the specific language governing permissions and
  private final class ClientTracer extends ClientStreamTracer {
        Metadata.Key.of("grpc-trace-bin", new Metadata.BinaryMarshaller<SpanContext>() {
  private final ServerTracerFactory serverTracerFactory = new ServerTracerFactory();
    }
final class CensusTracingModule {
    @Override
        break;
        MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {
        }
      Tracer censusTracer, final BinaryFormat censusPropagationBinaryFormat) {
        break;

      }
      return new ClientTracer(attemptSpan, span, tracingHeader, isSampledToLocalTracing);
    return prefix + "." + fullMethodName.replace('/', '.');
    public void streamClosed(io.grpc.Status status) {
  static {
    final boolean isSampledToLocalTracing;
    Status status;
  /**
        headers.put(tracingHeader, span.getContext());
    public void serverCallStarted(ServerCallInfo<?, ?> callInfo) {
      logger.log(Level.SEVERE, "Creating atomic field updaters failed", t);
    @Override
    }
            @Override
          span, MessageEvent.Type.RECEIVED, seqNo, true, optionalWireSize);
    }
  final class ServerTracerFactory extends ServerStreamTracer.Factory {
 * you may not use this file except in compliance with the License.

    }
    }
    boolean isPendingStream;
    }
        status = Status.RESOURCE_EXHAUSTED;
import io.grpc.ClientCall;
 * Unless required by applicable law or agreed to in writing, software
    checkNotNull(censusPropagationBinaryFormat, "censusPropagationBinaryFormat");
     */
      } else {
        span.addAnnotation("Delayed LB pick complete");
  CensusTracingModule(
 *
        remoteSpan = null;
                  .withOption(CLIENT_TRACE_SPAN_CONTEXT_KEY, clientSpan.getContext()));
      return io.opencensus.trace.unsafe.ContextUtils.withValue(context, span);
      attemptSpan.putAttribute(
import static io.grpc.ClientStreamTracer.NAME_RESOLUTION_DELAYED;
    AtomicIntegerFieldUpdater<ServerTracer> tmpStreamClosedUpdater;
      }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        .build();
   * @param isServer {@code false} if the span is on the client-side, {@code true} if on the
        break;
        status = Status.PERMISSION_DENIED;
              method,
      checkNotNull(method, "method");
          span, MessageEvent.Type.RECEIVED, seqNo, true, optionalWireSize);
  final class CallAttemptsTracerFactory extends ClientStreamTracer.Factory {

    attributes.put("id", AttributeValue.longAttributeValue(seqNo));
   */
    private int seqNo;
            }
          .startSpan();
    @Override
      if (streamClosedUpdater != null) {
    ClientTracer(
    ServerTracer(String fullMethodName, @Nullable SpanContext remoteSpan) {
            public SpanContext parseBytes(byte[] serialized) {
          .startSpan();
          span, MessageEvent.Type.SENT, seqNo, optionalWireSize, optionalUncompressedSize);
      case FAILED_PRECONDITION:
      case RESOURCE_EXHAUSTED:
    /*
import io.opencensus.trace.BlankSpan;
    span.addMessageEvent(eventBuilder.build());
  }

                  generateTraceSpanName(true, fullMethodName),
        if (streamClosedUpdater.getAndSet(this, 1) != 0) {
      }
    */
 * limitations under the License.
import io.opencensus.trace.SpanContext;
    public ServerStreamTracer newServerStreamTracer(String fullMethodName, Metadata headers) {
    }
    @Override
        if (callEnded != 0) {
              .spanBuilderWithRemoteParent(

    public void inboundMessageRead(
              .setRecordEvents(true)
            public byte[] toBytes(SpanContext context) {
    public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
      // inherit from the parent Context.
  }

    if (optionalWireSize != -1) {
      tmpStreamClosedUpdater =

      int seqNo, long optionalWireSize, long optionalUncompressedSize) {
   * Creates a {@link CallAttemptsTracerFactory} for a new call.
    }
import io.opencensus.trace.MessageEvent;
      this.span = checkNotNull(span, "span");
                public void onClose(io.grpc.Status status, Metadata trailers) {

    @Override
      // Access directly the unsafe trace API to create the new Context. This is a safe usage
    return EndSpanOptions.builder()
 *
    }
    AtomicIntegerFieldUpdater<CallAttemptsTracerFactory> tmpCallEndedUpdater;
              new SimpleForwardingClientCallListener<RespT>(responseListener) {

      case INTERNAL:
      if (isPendingStream) {

  @Nullable
     with io.grpc.Context as described in {@link io.opencensus.trace.unsafeContextUtils} to remove
  final class TracingClientInterceptor implements ClientInterceptor {
  @VisibleForTesting
  ServerStreamTracer.Factory getServerTracerFactory() {
    @Override
      this.span = clientSpan;
  /*
              "Attempt." + fullMethodName.replace('/', '.'),
    }
   * reflection API that triggers a NoSuchFieldException. When this occurs, we fallback to
 *
            @Override
     *
      span.end(createEndSpanOptions(status, isSampledToLocalTracing));
import io.grpc.ForwardingClientCall.SimpleForwardingClientCall;
import io.grpc.Attributes;
        Span span, Span parentSpan, Metadata.Key<SpanContext> tracingHeader,
    if (optionalUncompressedSize != -1) {
 * distributed under the License is distributed on an "AS IS" BASIS,

        break;
      recordMessageEvent(
/*

                }
      this.span =
  @VisibleForTesting
              headers);
  private final TracingClientInterceptor clientInterceptor = new TracingClientInterceptor();

      recordMessageEvent(
  /**
  final Metadata.Key<SpanContext> tracingHeader;
          delegate().start(

  }
   * Returns the server tracer factory.
      default:

    attributes.put("type", AttributeValue.stringAttributeValue(messageType));
          return;
 *     http://www.apache.org/licenses/LICENSE-2.0
 * the ClientStream, and in some cases may even not create a ClientStream at all.  Therefore, it's
    public Context filterContext(Context context) {
import io.grpc.Metadata;
              generateTraceSpanName(false, method.getFullMethodName()),
      // New RPCs on client-side inherit the tracing context from the current Context.
 *
    }
      case DATA_LOSS:
      }

    private final boolean isSampledToLocalTracing;
    }
  private void recordMessageEvent(
 * the factory that reports the summary to Census.
 * starts earlier than the ServerCall.  Therefore, only one tracer is created per stream/call and
      if (span != BlankSpan.INSTANCE) {
      tmpStreamClosedUpdater = null;
import io.opencensus.trace.EndSpanOptions;

            }
        @Override
        status = Status.OK;
    public ClientStreamTracer newClientStreamTracer(
    @Override
    }
          AtomicIntegerFieldUpdater.newUpdater(CallAttemptsTracerFactory.class, "callEnded");
    this.tracingHeader =
  }
        break;
import java.util.Map;
    /**
    private final Span span;
        public void start(Listener<RespT> responseListener, Metadata headers) {
          });
   * @param fullMethodName the method name as returned by
      // for the direct access and BlankSpan when Tracer API is used.
    public void streamCreated(Attributes transportAtts, Metadata headers) {
                  remoteSpan)
                @Override
   * (potentially racy) direct updates of the volatile variables.
    if (grpcStatus.getDescription() != null) {
    private final Span parentSpan;
      Span span, MessageEvent.Type type,
import io.opencensus.trace.Tracer;
        status = Status.INVALID_ARGUMENT;
        if (streamClosed != 0) {
        break;

        int seqNo, long optionalWireSize, long optionalUncompressedSize) {
    volatile boolean isSampledToLocalTracing;
      return new ServerTracer(fullMethodName, remoteSpan);
        break;
 * Copyright 2016 The gRPC Authors

  }
import io.grpc.ClientStreamTracer;
    /**
              try {


    @Override

    }
import io.grpc.ClientInterceptor;
          return;
import io.opencensus.trace.Status;
        if (callEndedUpdater.getAndSet(this, 1) != 0) {
      this.fullMethodName = method.getFullMethodName();

    public void createPendingStream() {
     * is a no-op.
      Span attemptSpan = censusTracer
        int seqNo, long optionalWireSize, long optionalUncompressedSize) {
    }
  }
 * <p>On the client-side, a factory is created for each call, because ClientCall starts earlier than
    @Override
import java.util.HashMap;
import javax.annotation.Nullable;
  @VisibleForTesting
      isSampledToLocalTracing = callInfo.getMethodDescriptor().isSampledToLocalTracing();
   * When using Atomic*FieldUpdater, some Samsung Android 5.0.x devices encounter a bug in their JDK
import static com.google.common.base.Preconditions.checkNotNull;
        status = Status.ABORTED;
}

  private void recordAnnotation(
 */
 * <p>On the server-side, there is only one ServerStream per each ServerCall, and ServerStream
              }
   */
      case INVALID_ARGUMENT:
    @Override
 * You may obtain a copy of the License at
      tmpCallEndedUpdater = null;
    private final Span span;
  /**
      recordAnnotation(

    }
    return serverTracerFactory;
import io.opencensus.trace.Span;
      }
    @Override

        ClientStreamTracer.StreamInfo info, Metadata headers) {
      tmpCallEndedUpdater =
  /**
              callOptions.withStreamTracerFactory(tracerFactory)
      Span clientSpan = censusTracer
  private static final Logger logger = Logger.getLogger(CensusTracingModule.class.getName());
     SuppressWarnings annotation.
  }
    public void outboundMessageSent(
    @Override
  }
  @VisibleForTesting
        messageDirection + size + " bytes " + type.name().toLowerCase(Locale.US);
      Span span, MessageEvent.Type type, int seqNo, boolean isCompressed, long size) {
        break;
    public void inboundMessage(int seqNo) {
      span.end(createEndSpanOptions(status, isSampledToLocalTracing));
  @VisibleForTesting
  @VisibleForTesting
    private final Span span;
package io.grpc.census;
      case ALREADY_EXISTS:
    @Override

import io.grpc.StreamTracer;
    String inlineDescription =
  ClientInterceptor getClientInterceptor() {
    public void outboundMessageSent(
    try {
    @Override
      }
    streamClosedUpdater = tmpStreamClosedUpdater;
   *
              } catch (Exception e) {
          .spanBuilderWithExplicitParent(
  private final class ServerTracer extends ServerStreamTracer {
    @Override
      if (remoteSpan == SpanContext.INVALID) {
      } else {

