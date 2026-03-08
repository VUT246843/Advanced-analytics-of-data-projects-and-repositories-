      Context context = contextPropagators.getTextMapPropagator().extract(
      if (remoteSpan == Span.getInvalid()) {

    public void onComplete() {
    span.addEvent("Outbound message", attributesBuilder.build());
      Baggage baggage = BAGGAGE_KEY.get();
 *
      return new SimpleForwardingClientCall<ReqT, RespT>(call) {

    }
  Tracer getTracer() {
  }
  // Attribute named "message-size" always means the message size the application sees.
      int seqNo, long optionalWireSize, long optionalUncompressedSize) {
      this.span =
  }
  }
   */
  }
      }
    public void onReady() {
          AtomicIntegerFieldUpdater.newUpdater(CallAttemptsTracerFactory.class, "callEnded");
  // |-- Event 'Inbound message received', attributes('sequence-numer' = 0,
  // |-- Event 'Outbound message sent', attributes('sequence-numer' = 0, 'message-size' = 7854,
    this.contextPropagators = checkNotNull(openTelemetry.getPropagators(), "contextPropagators");
  }
    @Override
        delegate().onCancel();

      if (info.getCallOptions().getOption(NAME_RESOLUTION_DELAYED) != null) {

        Metadata headers, ServerCallHandler<ReqT, RespT> next) {
    return prefix + "." + fullMethodName.replace('/', '.');
  }

  // If there was compression, additional event reports "message-size-compressed".
  final class CallAttemptsTracerFactory extends ClientStreamTracer.Factory {
import static com.google.common.base.Preconditions.checkNotNull;

      this.parentSpan = checkNotNull(parentSpan, "parent span");
          delegate().start(
      this.span = checkNotNull(span, "span");
  // Receiving:
    public void streamClosed(io.grpc.Status status) {

                @Override
   * @param fullMethodName the method name as returned by

        serverCallContext = serverCallContext.with(baggage);
      if (baggage != null) {
      Context serverCallContext = Context.current();
import static io.grpc.ClientStreamTracer.NAME_RESOLUTION_DELAYED;
    CallAttemptsTracerFactory(Span clientSpan, MethodDescriptor<?, ?> method) {
    }
      Span clientSpan = otelTracer.spanBuilder(
        logger.log(Level.FINE, "Server span not found. ServerTracerFactory for server "
    @Override
          .withValue(BAGGAGE_KEY, baggage);
    ServerTracer(String fullMethodName, @Nullable Span remoteSpan, Baggage baggage) {
      }
      ForwardingServerCallListener.SimpleForwardingServerCallListener<ReqT> {
        if (streamClosed != 0) {
 * See the License for the specific language governing permissions and
          .startSpan();
    @Override
      if (isPendingStream) {
import io.grpc.CallOptions;
      recordInboundMessageSize(parentSpan, seqNo, bytes);
      try (Scope scope = context.makeCurrent()) {
  }
    }
      recordInboundMessageSize(span, seqNo, bytes);
      }
     */
        streamClosed = 1;
    @Override
        return new ContextServerCallListener<>(next.startCall(call, headers), serverCallContext);
    public void streamClosed(io.grpc.Status status) {
      }
    public void createPendingStream() {
import io.grpc.ForwardingServerCallListener;
        }
  @Nullable
      return new ClientTracer(attemptSpan, clientSpan);
                public void onClose(io.grpc.Status status, Metadata trailers) {
      if (span == null) {
        }
      this.seqNo = seqNo;
import io.opentelemetry.api.baggage.Baggage;
    @Override
    }
  final class ServerTracerFactory extends ServerStreamTracer.Factory {
    this.otelTracer = checkNotNull(openTelemetry.getTracerProvider(), "tracerProvider")
    return new CallAttemptsTracerFactory(clientSpan, method);
  // |-- Event 'Outbound message sent', attributes('sequence-numer' = 0, 'message-size' = 7854) ---|
    }
      };
     * <p>Can be called from any thread without synchronization.  Calling it the second time or more
import io.grpc.ServerStreamTracer;
import io.grpc.MethodDescriptor;
        int seqNo, long optionalWireSize, long optionalUncompressedSize) {


        span.addEvent("Delayed LB pick complete");
  //                                                  'message-size' = 7854) ----|
  }
  private void endSpanWithStatus(Span span, io.grpc.Status status) {
 * Provides factories for {@link io.grpc.StreamTracer} that records tracing to OpenTelemetry.
  @VisibleForTesting
  //
     */
import io.grpc.Attributes;
  ServerInterceptor getServerSpanPropagationInterceptor() {
  @VisibleForTesting
        recordInboundCompressedMessage(span, seqNo, optionalWireSize);
   * Creates a {@link CallAttemptsTracerFactory} for a new call.
   */
import java.util.logging.Level;
      }


  @Nullable
  // Sending:
      tmpStreamClosedUpdater =
  }
        MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {
    }
import io.grpc.ServerCall;
          return;
        }

      endSpanWithStatus(clientSpan, status);

     * is a no-op.
     * Record a finished call and mark the current time as the end time.

  //
    }
  @VisibleForTesting
        .setInstrumentationVersion(IMPLEMENTATION_VERSION)
  private static final AtomicIntegerFieldUpdater<ServerTracer> streamClosedUpdater;
      attributesBuilder.put("message-size-compressed", optionalWireSize);
          .setParent(Context.current().with(clientSpan))
        delegate().onHalfClose();

    /**

   */
    AtomicIntegerFieldUpdater<ServerTracer> tmpStreamClosedUpdater;
      Baggage baggage = Baggage.fromContext(context);
  private final ContextPropagators contextPropagators;
        .tracerBuilder(OpenTelemetryConstants.INSTRUMENTATION_SCOPE)
          Context.current(), headers, metadataGetter
    public void inboundMessage(int seqNo) {
import io.grpc.Metadata;
        ClientStreamTracer.StreamInfo info, Metadata headers) {
      attributesBuilder.put("message-size", optionalUncompressedSize);
      }
  private void recordInboundCompressedMessage(Span span, int seqNo, long optionalWireSize) {
      recordOutboundMessageSentEvent(span, seqNo, optionalWireSize, optionalUncompressedSize);
      final CallAttemptsTracerFactory tracerFactory = newClientCallTracer(clientSpan, method);
  ServerStreamTracer.Factory getServerTracerFactory() {
  @VisibleForTesting
      try (Scope scope = context.makeCurrent()) {
        }
     *
      isPendingStream = true;

}
      }
      span.setStatus(StatusCode.ERROR, GrpcUtil.statusToPrettyString(status));
    try {
    public void onCancel() {
      );
  // Receiving:
import com.google.common.annotations.VisibleForTesting;
      }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

    }
    public void inboundMessageRead(
        return next.startCall(call, headers);
      if (streamClosedUpdater != null) {
  static {
    span.addEvent("Inbound message", attributesBuilder.build());
          return;
  //                                               'message-size-compressed' = 5493) ----|
    }
import static io.grpc.internal.GrpcUtil.IMPLEMENTATION_VERSION;
import io.opentelemetry.api.trace.StatusCode;
  private final MetadataGetter metadataGetter = MetadataGetter.getInstance();
      logger.log(Level.SEVERE, "Creating atomic field updaters failed", t);
      tmpStreamClosedUpdater = null;
  @VisibleForTesting

    }
    public void outboundMessageSent(
    public void inboundMessageRead(

          metadataSetter);
    private final Context context;
 * Copyright 2024 The gRPC Authors
    attributesBuilder.put("sequence-number", seqNo);
      return new ServerTracer(fullMethodName, remoteSpan, baggage);
 * limitations under the License.
      try (Scope scope = context.makeCurrent()) {
  }
  //

 * distributed under the License is distributed on an "AS IS" BASIS,
    }
    }
      }
    }
  //                                                    'message-size-compressed' = 5493 ) ----|
      } else {
          .startSpan();
  private static final Logger logger = Logger.getLogger(OpenTelemetryTracingModule.class.getName());
    }
    attributesBuilder.put("message-size-compressed", optionalWireSize);
    } else {
import java.util.logging.Logger;
    public void inboundMessage(int seqNo) {
    AtomicIntegerFieldUpdater<CallAttemptsTracerFactory> tmpCallEndedUpdater;

        }
    streamClosedUpdater = tmpStreamClosedUpdater;
        if (callEndedUpdater.getAndSet(this, 1) != 0) {
      this.seqNo = seqNo;

    span.addEvent("Inbound compressed message", attributesBuilder.build());
    AttributesBuilder attributesBuilder = io.opentelemetry.api.common.Attributes.builder();
    @Override
  OpenTelemetryTracingModule(OpenTelemetry openTelemetry) {
   * When using Atomic*FieldUpdater, some Samsung Android 5.0.x devices encounter a bug in their JDK
   * @param isServer {@code false} if the span is on the client-side, {@code true} if on the

   * (potentially racy) direct updates of the volatile variables.
    if (optionalUncompressedSize != -1) {
    span.end();
  // An example trace with message compression:
 * You may obtain a copy of the License at
      Span attemptSpan = otelTracer.spanBuilder(
      }
  /*
  // |-- Event 'Inbound compressed message', attributes('sequence-numer' = 0,
  /**
    private final Span clientSpan;
        clientSpan.addEvent("Delayed name resolution complete");
    volatile int callEnded;
 *     http://www.apache.org/licenses/LICENSE-2.0
      try (Scope scope = serverCallContext.makeCurrent()) {

  }
              .startSpan();
      return context


import io.opentelemetry.api.trace.Span;
    @Override
  }
    /**
      contextPropagators.getTextMapPropagator().inject(Context.current().with(span), headers,
    attributesBuilder.put("sequence-number", seqNo);
    return clientInterceptor;
   * Returns the client interceptor that facilitates otel tracing reporting.
        delegate().onComplete();
 * Licensed under the Apache License, Version 2.0 (the "License");
      this.baggage = baggage;
      }

  private final MetadataSetter metadataSetter = MetadataSetter.getInstance();
    }
              new SimpleForwardingClientCallListener<RespT>(responseListener) {
      endSpanWithStatus(span, status);
  //
    }
              "Attempt." + fullMethodName.replace('/', '.'))
    AttributesBuilder attributesBuilder = io.opentelemetry.api.common.Attributes.builder();
import io.grpc.ForwardingClientCallListener.SimpleForwardingClientCallListener;

    private final Span parentSpan;
    @SuppressWarnings("ReferenceEquality")
      checkNotNull(fullMethodName, "fullMethodName");
    public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
/*

import io.opentelemetry.context.Scope;
    }
    if (status.isOk()) {
    protected ContextServerCallListener(ServerCall.Listener<ReqT> delegate, Context context) {
      try (Scope scope = context.makeCurrent()) {
  }
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
      serverCallContext = serverCallContext.with(span);
   * Returns the server tracer factory.
    private final Span span;
import io.grpc.opentelemetry.internal.OpenTelemetryConstants;
  CallAttemptsTracerFactory newClientCallTracer(Span clientSpan, MethodDescriptor<?, ?> method) {

  private final ServerInterceptor serverSpanPropagationInterceptor =
 *
 * Unless required by applicable law or agreed to in writing, software
    @Override
    @Override
      } else {
    @Override
    public io.grpc.Context filterContext(io.grpc.Context context) {

    } catch (Throwable t) {
    public ServerStreamTracer newServerStreamTracer(String fullMethodName, Metadata headers) {
    @Override
    }
  private final class ServerTracer extends ServerStreamTracer {
    ClientTracer(Span span, Span parentSpan) {
    }
              .setParent(remoteSpan == null ? null : Context.current().with(remoteSpan))
    }
  final class TracingClientInterceptor implements ClientInterceptor {
 *
import io.grpc.ForwardingClientCall.SimpleForwardingClientCall;
import io.opentelemetry.api.OpenTelemetry;
    }
    attributesBuilder.put("sequence-number", seqNo);

        int seqNo, long optionalWireSize, long optionalUncompressedSize) {
  @VisibleForTesting
    return serverSpanPropagationInterceptor;
        if (streamClosedUpdater.getAndSet(this, 1) != 0) {
    private final Span span;

          return;
/**
      }

    @Override
    public void inboundUncompressedSize(long bytes) {
    }
 */
    public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> call,
        .build();
    }
    }
    public void streamCreated(Attributes transportAtts, Metadata headers) {
      if (optionalWireSize != optionalUncompressedSize) {
          "previous-rpc-attempts", info.getPreviousAttempts());
    attributesBuilder.put("message-size", bytes);
      new TracingServerSpanPropagationInterceptor();
    boolean isPendingStream;
    void callEnded(io.grpc.Status status) {
  @VisibleForTesting
  private final TracingClientInterceptor clientInterceptor = new TracingClientInterceptor();
     * <p>Can be called from any thread without synchronization.  Calling it the second time or more
        int seqNo, long optionalWireSize, long optionalUncompressedSize) {
        if (callEnded != 0) {
final class OpenTelemetryTracingModule {
    public void onHalfClose() {
import io.opentelemetry.api.common.AttributesBuilder;
  //                                                  'message-size' = 7854) ----|
 */
import io.grpc.Channel;
import static io.grpc.opentelemetry.internal.OpenTelemetryConstants.BAGGAGE_KEY;
    @Override
        int seqNo, long optionalWireSize, long optionalUncompressedSize) {


      this.fullMethodName = checkNotNull(method.getFullMethodName(), "fullMethodName");
      Span remoteSpan = Span.fromContext(context);
    volatile int seqNo;
          return;
import io.grpc.internal.GrpcUtil;
    }
  /**
    @Override
   *
    private Baggage baggage;
  final io.grpc.Context.Key<Span> otelSpan = io.grpc.Context.key("opentelemetry-span-key");
      if (optionalWireSize != optionalUncompressedSize) {
      }


  private static final AtomicIntegerFieldUpdater<CallAttemptsTracerFactory> callEndedUpdater;
    public void onMessage(ReqT message) {
 * you may not use this file except in compliance with the License.
     * is a no-op.
              headers);
      attemptSpan.setAttribute(
  // An example trace with no message compression:

    public void inboundUncompressedSize(long bytes) {
    String prefix = isServer ? "Recv" : "Sent";
    @Override
              },
    }
    callEndedUpdater = tmpCallEndedUpdater;
    volatile int streamClosed;
  private final Tracer otelTracer;
    @Override
      }
  private final class ClientTracer extends ClientStreamTracer {
  }
      Span span = otelSpan.get(io.grpc.Context.current());

  private final ServerTracerFactory serverTracerFactory = new ServerTracerFactory();
   *                 server-side
   */
import io.grpc.ServerInterceptor;
              method,
      super(delegate);
      attemptSpan.setAttribute(
   *        {@link MethodDescriptor#getFullMethodName}.
        @Override
          otelTracer.spanBuilder(generateTraceSpanName(true, fullMethodName))
    @Override

  private void recordOutboundMessageSentEvent(Span span,
     *
  private void recordInboundMessageSize(Span span, int seqNo, long bytes) {
import io.opentelemetry.context.Context;
    }

    @Override
import io.grpc.ClientCall;
                  tracerFactory.callEnded(status);
  }
      this.clientSpan = checkNotNull(clientSpan, "clientSpan");

  final class TracingServerSpanPropagationInterceptor implements ServerInterceptor {
import io.opentelemetry.context.propagation.ContextPropagators;
import io.grpc.ClientStreamTracer;
            + "tracing must be set.");
      tmpCallEndedUpdater = null;
  //
import io.grpc.ServerCallHandler;

    public ClientStreamTracer newClientStreamTracer(
    return otelTracer;
  /**
        delegate().onMessage(message);
  // Sending:
    public void outboundMessageSent(
      try (Scope scope = context.makeCurrent()) {
        delegate().onReady();
import javax.annotation.Nullable;
        remoteSpan = null;
    @Override
      endSpanWithStatus(span, status);
              callOptions.withStreamTracerFactory(tracerFactory));
          "transparent-retry",info.isTransparentRetry());
      span.setStatus(StatusCode.OK);

      tmpCallEndedUpdater =
  private static class ContextServerCallListener<ReqT> extends
    AttributesBuilder attributesBuilder = io.opentelemetry.api.common.Attributes.builder();
        logger.log(Level.WARNING, "Server baggage not found which is unexpected, "
import io.grpc.ClientInterceptor;
  /**
      if (callEndedUpdater != null) {
          next.newCall(
  // |-- Event 'Inbound message received', attributes('sequence-numer' = 0,
   * reflection API that triggers a NoSuchFieldException. When this occurs, we fallback to
          generateTraceSpanName(false, method.getFullMethodName()))
  }
      checkNotNull(method, "method");
    }
    @Override
                  super.onClose(status, trailers);
          AtomicIntegerFieldUpdater.newUpdater(ServerTracer.class, "streamClosed");

        public void start(Listener<RespT> responseListener, Metadata headers) {
    }

    private int seqNo;
    return serverTracerFactory;
  }
          .withValue(otelSpan, span)
  static String generateTraceSpanName(boolean isServer, String fullMethodName) {
   */
  }
    }
  }
      }
   * Convert a full method name to a tracing span name.
  ClientInterceptor getClientInterceptor() {
package io.grpc.opentelemetry;
  @VisibleForTesting
                }

      this.context = checkNotNull(context, "context");
     * Record a finished stream and mark the current time as the end time.
      ClientCall<ReqT, RespT> call =
        recordInboundCompressedMessage(span, seqNo, optionalWireSize);
    @Override
    @Override
            + "as it is being added unconditionally in filterContext().");

      recordOutboundMessageSentEvent(span, seqNo, optionalWireSize, optionalUncompressedSize);
import io.opentelemetry.api.trace.Tracer;
    if (optionalWireSize != -1 && optionalWireSize != optionalUncompressedSize) {
        callEnded = 1;
    }
  //
      } else {

    private final String fullMethodName;
