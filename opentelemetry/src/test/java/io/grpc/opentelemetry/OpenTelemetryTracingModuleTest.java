 * You may obtain a copy of the License at

        }
      CallOptions.DEFAULT.withOption(CUSTOM_OPTION, "customvalue");
    assertEquals(rpcStatus.getDescription(), "No you don't");
    // Check the baggage that was captured
    assertEquals(
    assertTrue(clientSpanEvents.get(0).getAttributes().isEmpty());
    serverStreamTracer.streamClosed(Status.CANCELLED);
    Span testSpan = Span.wrap(


    serverStreamTracer.inboundUncompressedSize(255);
                capturedMetadata.set(headers);
      initialGrpcContext.detach(previous);
            TraceFlags.getSampled(), TraceState.getDefault()));
      }
    ServerServiceDefinition serviceDefinition =

    assertEquals(1, capturedCallOptions.get().getStreamTracerFactories().size());
            .put("message-size", 255)
        events.get(1).getAttributes());
    assertEquals(
        OpenTelemetryConstants.INSTRUMENTATION_SCOPE);
  public void clientBasicTracingMocking() {
    assertEquals(serverSpan.getStatus().getStatusCode(), StatusCode.ERROR);
        events.get(3).getAttributes());
    ServerInterceptor interceptor = tracingModule.getServerSpanPropagationInterceptor();
    List<SpanData> spans = openTelemetryRule.getSpans();
        .setParent(contextArgumentCaptor.capture());
    assertEquals(clientSpan.getStatus().getDescription(), "PERMISSION_DENIED: No you don't");
    inOrder.verify(mockAttemptSpan).setStatus(StatusCode.OK);
    clientStreamTracer.inboundMessageRead(0, 255, -1);
import java.util.concurrent.atomic.AtomicReference;
    verify(mockTracer).spanBuilder(eq("Attempt.package1.service2.method3"));
  TextMapPropagator mockPropagator;
    assertEquals(
    testClientInterceptors(true);
    assertEquals(callbackSpan.get(), Span.getInvalid());
        io.opentelemetry.api.common.Attributes.builder()
    List<EventData> events = spans.get(0).getEvents();
  public void setUp() {
            .put("message-size-compressed", 255)
            .put("message-size-compressed", 882)
      public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
    Status rpcStatus = statusCaptor.getValue();
      public void onHalfClose() {
    // child(attempt) span data
import io.opentelemetry.api.OpenTelemetry;
import io.opentelemetry.api.trace.StatusCode;
      listener.onHalfClose();
        "Delayed LB pick complete",
import org.junit.runner.RunWith;
            .build(),
        attemptSpanEvents.get(1).getAttributes());
    serverStreamTracer.outboundMessage(1);
        attemptSpanEvents.get(3).getName());
      initialGrpcContext.detach(previous);
    Span testClientSpan = tracerRule.spanBuilder("test-client-span").startSpan();
    assertEquals(spans.size(), 1);
import static org.mockito.Mockito.doAnswer;
        "Outbound message" ,
  }
    Server server = InProcessServerBuilder.forName("test-span-propagation-interceptor")
      return string == null ? 0 : string.length();
              public ServerCall.Listener<String> startCall(
    inOrder.verify(mockAttemptSpan, times(3)).addEvent(
package io.grpc.opentelemetry;
    assertEquals(
        events.get(2));
    assertEquals(
  private static final ClientStreamTracer.StreamInfo STREAM_INFO =

      @Override
        callbackSpan.set(Span.fromContext(Context.current()));
        attemptSpan.getSpanContext().getSpanId());
    Status status = statusCaptor.getValue();
        events.get(0).getName());
      return mockListener;
    assertEquals(testAttemptSpan.getSpanContext(),

    clientStreamTracer.outboundMessage(1);
          .build();
    verify(mockClientSpan).setStatus(eq(StatusCode.ERROR),
    clientStreamTracer.streamClosed(Status.OK);
    TracerProvider mockTracerProvider = mock(TracerProvider.class);
  }
    } else {

    // W3C format: 00-<trace id>-<span id>-<trace flag>
                    Status.PERMISSION_DENIED.withDescription("No you don't"), new Metadata());
        call = interceptedChannel.newCall(method, CALL_OPTIONS);
  }
  private void testClientInterceptors(boolean nonDefaultOtelContext) {
    clientStreamTracer.inboundMessage(0);
      }


    final AtomicReference<Span> callbackSpan = new AtomicReference<>();
        .setAttribute("transparent-retry", false);
                call.sendHeaders(new Metadata());
        "Outbound message" ,
import org.mockito.Mock;
        events.get(0));
  private final MethodDescriptor<String, String> method =
        "Sent.io.grpc.Foo", OpenTelemetryTracingModule.generateTraceSpanName(
import static org.mockito.Mockito.inOrder;
  @Captor
    assertEquals(callbackSpan.get(), Span.getInvalid());
    inOrder.verify(mockAttemptSpan).end();
  @Test
    Span serverSpan = tracerRule.spanBuilder("test-server-span").startSpan();
}

  }
        attemptSpan.getSpanContext().getTraceId());
    ArgumentCaptor<Context> contextArgumentCaptor = ArgumentCaptor.forClass(Context.class);
    assertEquals(callbackSpan.get(), Span.getInvalid());
    assertEquals(headers.keys(), ImmutableSet.of("traceparent"));
          MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {
  public void generateTraceSpanName() {

              channel, tracingModule.getClientInterceptor());
    ServerStreamTracer serverStreamTracer =
      Channel interceptedChannel =
    assertEquals(clientSpan.getStatus().getStatusCode(), StatusCode.ERROR);
    SpanData clientSpan = spans.get(1);
      listener.onMessage(1);
    assertEquals(

  @Rule
        Baggage.empty(), capturedBaggage.get());

    // parent(client) span data

  }
    }
        capturedCallOptions.get().getStreamTracerFactories().get(0)
    InOrder inOrder = inOrder(mockClientSpan, mockAttemptSpan);
            .put("sequence-number", 0)
              public ServerCall.Listener<String> startCall(
      public void onCancel() {

    } finally {
            .put("message-size", 288)
          .setFullMethodName("package1.service2/method3")

  private OpenTelemetry mockOpenTelemetry;
    Span parentSpan = tracerRule.spanBuilder("test-parent-span").startSpan();
import io.grpc.ClientInterceptors;
import io.opentelemetry.api.trace.Span;
    if (nonDefaultOtelContext) {
      Metadata headers = new Metadata();
  @Rule
    List<io.opentelemetry.api.common.Attributes> attributes = attributesCaptor.getAllValues();
        GrpcTraceBinContextPropagator.GRPC_TRACE_BIN_HEADER, Metadata.BINARY_BYTE_MARSHALLER);
              }
    OpenTelemetryTracingModule tracingModule = new OpenTelemetryTracingModule(
    // End the call
    assertEquals(
        tracingModule.newClientCallTracer(mockClientSpan, method);
            .put("sequence-number", 1)
                  ServerCall<String, String> call, Metadata headers) {
            .put("message-size", 27)
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
            .put("message-size-compressed", 90)
import io.opentelemetry.api.trace.TracerBuilder;
        "Outbound message" ,
  private ServerCall.Listener<String> mockServerCallListener;
    clientStreamTracer.inboundMessage(1);
    // Verify the next handler was called
import io.grpc.Status;
    }

    @Override
    ClientInterceptor callOptionsCaptureInterceptor = new ClientInterceptor() {
            .put("message-size", 27)
        .withValue(tracingModule.otelSpan, testSpan);
    verify(mockPropagator).inject(any(), eq(headers), eq(MetadataSetter.getInstance()));
 *     http://www.apache.org/licenses/LICENSE-2.0
    OpenTelemetryTracingModule tracingModule = new OpenTelemetryTracingModule(mockOpenTelemetry);
  private ArgumentCaptor<io.opentelemetry.api.common.Attributes> attributesCaptor;
        "Inbound compressed message" ,
    Span parentSpan = tracerRule.spanBuilder("test-parent-span").startSpan();
import io.opentelemetry.sdk.trace.data.SpanData;
import io.opentelemetry.api.trace.TraceState;
                return mockServerCallListener;
    List<EventData> clientSpanEvents = clientSpanData.getEvents();
    call.halfClose();
          return ((StringInputStream) stream).string;
      assertEquals(callbackSpan.get().getSpanContext().getTraceId(),
import io.grpc.ServerStreamTracer;

    // 1. ARRANGE
  // Use mock instead of OpenTelemetryRule to verify inOrder and propagator.
    String spanContext = capturedMetadata.get().get(
    grpcServerRule.getServiceRegistry().addService(
            .build(),
import io.opentelemetry.sdk.trace.data.EventData;
    assertEquals(spans.get(0).getParentSpanContext(), Span.getInvalid().getSpanContext());
        "Inbound message" ,
 *
        "Inbound message" ,
import io.opentelemetry.api.trace.TraceId;
import io.opentelemetry.context.propagation.TextMapPropagator;
      capturedBaggage.set(Baggage.current());
 * limitations under the License.
    serverStreamTracer.inboundMessage(0);
    assertEquals(
  public void clientBasicTracingRule() {
            }).build();
      interceptor.interceptCall(mockCall, mockHeaders, mockHandler);
    ServerInterceptor interceptor = tracingModule.getServerSpanPropagationInterceptor();
    assertEquals("No you don't", status.getDescription());

import static org.junit.Assert.assertEquals;
    assertEquals(callbackSpan.get(), Span.getInvalid());
    doAnswer(invocation -> {
    assertNotNull("Baggage should not be null in handler context", capturedBaggage.get());
        attemptSpanEvents.get(2).getAttributes());
    OpenTelemetryTracingModule tracingModule = new OpenTelemetryTracingModule(
    assertEquals(
    verify(mockAttemptSpan, never()).end();
        io.opentelemetry.api.common.Attributes.builder()
    // 2. ACT

    final String string;
  public void serverBasicTracingNoHeaders() {
    String spanContext = headers.get(
    inOrder.verify(mockClientSpan).addEvent("Delayed name resolution complete");
      assertEquals(callbackSpan.get().getSpanContext().getTraceId(),
  @Test
        .directExecutor().build();
    clientStreamTracer.inboundUncompressedSize(288);
            .put("sequence-number", 0)
    assertEquals(clientSpan.getName(), "Sent.package1.service2.method3");
            }).build());
      @Override
    CallAttemptsTracerFactory callTracer =
    when(handler.startCall(any(), any())).thenReturn(getContextListener);
      call.halfClose();
  @Before
      // Baggage.current() gets baggage from io.opentelemetry.context.Context.current()
    }
    listener.onComplete();
      @Override
        io.opentelemetry.api.common.Attributes.builder()
    Server server = InProcessServerBuilder.forName("test-server-span")
      throw new UnsupportedOperationException("Should not be called");
  @Test
        @Override
    testClientInterceptors(false);
    assertEquals(
    callTracer.callEnded(Status.OK);

    CallAttemptsTracerFactory callTracer =
            .build(),
    assertEquals(clientSpan.getStatus().getDescription(), "PERMISSION_DENIED: No you don't");

import io.grpc.ServerCall;
  private static final CallOptions.Key<String> CUSTOM_OPTION =
    assertTrue(clientSpanEvents.get(0).getAttributes().isEmpty());

        "R2D2", capturedBaggage.get().getEntryValue("best-bot"));
  public void serverSpanPropagationInterceptor() throws Exception {
        ServerServiceDefinition.builder("package1.service2").addMethod(

    OpenTelemetryTracingModule tracingModule = new OpenTelemetryTracingModule(

    ServerCall<Integer, Integer> call = new NoopServerCall<>();
    };

        @Override
    OpenTelemetryTracingModule tracingModule = new OpenTelemetryTracingModule(
 * you may not use this file except in compliance with the License.
    assertTrue(serverSpan.hasEnded());
        clientSpanEvents.get(2).getAttributes());
    ServerCall<String, String> mockCall = new NoopServerCall<>();
    assertTrue(attemptSpan.hasEnded());
    when(mockSpanBuilder.startSpan()).thenReturn(testAttemptSpan);
            tracingModule.getClientInterceptor());
        attemptSpanEvents.get(2).getName());
import io.opentelemetry.api.trace.TracerProvider;
    listener.onMessage(1);
import java.io.IOException;
    assertEquals(
  private Tracer tracerRule;

    List<String> events = eventNameCaptor.getAllValues();
    assertEquals(spanContext.substring(3 + TraceId.getLength() + 1,
        callbackSpan.set(Span.fromContext(Context.current()));
  public final GrpcCleanupRule grpcCleanupRule = new GrpcCleanupRule();
import static io.grpc.opentelemetry.internal.OpenTelemetryConstants.BAGGAGE_KEY;
import static org.mockito.Mockito.verify;
        attributes.get(1));
  @Captor
  @Mock


    }

        "Inbound compressed message" ,
    serverStreamTracer.outboundMessageSent(0, 882, 998);
            .put("sequence-number", 0)
    ClientStreamTracer clientStreamTracer = callTracer.newClientStreamTracer(STREAM_INFO, headers);
    final AtomicReference<Span> applicationSpan = new AtomicReference<>();
    CallAttemptsTracerFactory callTracer =
            .put("message-size", 998)
        Span.fromContext(contextArgumentCaptor.getValue()).getSpanContext());
    List<SpanData> spans = openTelemetryRule.getSpans();
            .put("sequence-number", 0)

    ServerCallHandler<String, String> mockHandler = mock(ServerCallHandler.class);
    Baggage testBaggage = Baggage.builder().put("best-bot", "R2D2").build();
    verifyNoMoreInteractions(mockClientSpan);
    // Stub the handler to capture the *current* context when it's called
  private Span mockClientSpan;
    assertEquals("customvalue", capturedCallOptions.get().getOption(CUSTOM_OPTION));
    assertEquals(spans.size(), 4);
    };
    try {
    OpenTelemetryTracingModule tracingModule = new OpenTelemetryTracingModule(
    // 2. ACT
  @Test
    ManagedChannel channel = InProcessChannelBuilder.forName("test-server-span")
    }
    Span testAttemptSpan = tracerRule.spanBuilder("test-attempt-span").startSpan();
    List<EventData> attemptSpanEvents = attemptSpanData.getEvents();

  @Mock

        Metadata.Key.of("traceparent", Metadata.ASCII_STRING_MARSHALLER));
        "Outbound message" ,
      parentSpan.end();
    assertEquals(
    assertEquals(attemptSpan.getStatus().getStatusCode(), StatusCode.ERROR);

  @Rule
    assertSame(Span.fromContext(Context.current()), Span.getInvalid());
    serverStreamTracer.outboundMessageSent(1, -1, 27);
    assertEquals(clientSpanData.getName(), "test-client-span");
import static org.mockito.Mockito.mock;
        openTelemetryRule.getOpenTelemetry());
import io.opentelemetry.context.Scope;
import io.grpc.KnownLength;
    // Create mocks for the gRPC call chain
      verify(handler, times(2)).startCall(same(call), same(metadata));
  private SpanBuilder mockSpanBuilder;
    assertEquals(
import io.grpc.Attributes;
import io.grpc.inprocess.InProcessChannelBuilder;
                call.close(
import java.util.Arrays;
    assertEquals(serverSpan.getStatus().getDescription(), "PERMISSION_DENIED: No you don't");

  }
    clientStreamTracer.outboundMessage(0);
    Metadata headers = new Metadata();
  @Test
        }


  public void clientStreamNeverCreatedStillRecordTracing() {
            .put("sequence-number", 1)
        eventNameCaptor.capture(), attributesCaptor.capture()
  private static final CallOptions CALL_OPTIONS =
            .build(),
        SpanContext.create("time-period", "star-wars",
                applicationSpan.set(Span.fromContext(Context.current()));
    // Make the call
        openTelemetryRule.getOpenTelemetry());
      listener = interceptor.interceptCall(call, metadata, handler);
    assertEquals(clientSpanEvents.size(), 3);
    ServerCallHandler<Integer, Integer> handler = mock(ServerCallHandler.class);
    ServerInterceptor interceptor = tracingModule.getServerSpanPropagationInterceptor();

    callTracer.callEnded(Status.DEADLINE_EXCEEDED.withDescription("3 seconds"));
    assertEquals("Baggage was not correctly propagated to the handler's context",
    OpenTelemetryTracingModule tracingModule = new OpenTelemetryTracingModule(
                call.sendHeaders(new Metadata());
    verify(mockClientCallListener).onClose(statusCaptor.capture(), any(Metadata.class));
    clientStreamTracer.streamClosed(Status.OK);
  @Mock
    assertEquals(spans.size(), 2);
    assertEquals(callbackSpan.get(), Span.getInvalid());

import io.opentelemetry.context.propagation.ContextPropagators;
    List<SpanData> spans = openTelemetryRule.getSpans();
public class OpenTelemetryTracingModuleTest {
    when(mockSpanBuilder.startSpan()).thenReturn(serverSpan);
            .put("sequence-number", 0)
    io.grpc.Context previous = initialGrpcContext.attach();
            .build(),
import io.grpc.testing.GrpcCleanupRule;
    call.request(1);
import org.junit.runners.JUnit4;
        tracingModule.newClientCallTracer(testClientSpan, method);
    try {
        io.opentelemetry.api.common.Attributes.builder()
    final AtomicReference<Metadata> capturedMetadata = new AtomicReference<>();
    ServerCallHandler<String, String> mockHandler = mock(ServerCallHandler.class);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public void clientInterceptor() {
    assertEquals(spans.get(0).getName(), "Recv.package1.service2.method3");
    assertEquals(
 * Copyright 2024 The gRPC Authors
  }
  @Mock
                call.sendMessage("Hello");
    assertEquals(spans.size(), 3);
    inOrder.verify(mockAttemptSpan)
    listener.onReady();
      call = interceptedChannel.newCall(method, CALL_OPTIONS);

  @Mock
/*
    assertEquals(spanContext.substring(3, 3 + TraceId.getLength()),
      assertEquals(callbackSpan.get().getSpanContext().getTraceId(),
    if (nonDefaultOtelContext) {
    tracerRule = openTelemetryRule.getOpenTelemetry().getTracer(
    SpanData clientSpanData = spans.get(1);
        events.get(1));
    when(mockTracerProvider.tracerBuilder(OpenTelemetryConstants.INSTRUMENTATION_SCOPE))

        io.opentelemetry.api.common.Attributes.builder()
    @Override
    when(mockSpanBuilder.startSpan()).thenReturn(mockAttemptSpan);
        events.get(2).getAttributes());
 */
    assertEquals(
import io.grpc.ServerInterceptor;

        .thenReturn(mockTracerBuilder);
    when(mockOpenTelemetry.getPropagators()).thenReturn(
    inOrder.verifyNoMoreInteractions();
        openTelemetryRule.getOpenTelemetry());
    Metadata headers = new Metadata();
            grpcServerRule.getChannel(), callOptionsCaptureInterceptor,

    // 1. ARRANGE
    io.grpc.Context previous = context.attach();
        ContextPropagators.create(GrpcTraceBinContextPropagator.defaultInstance()));
    doAnswer(invocation -> {
    // No baggage is set in the context
    clientStreamTracer.outboundMessageSent(1, -1, 27);
import io.grpc.ServerCallHandler;
   */
    assertEquals(spanContext.substring(3, 3 + TraceId.getLength()),
   * Tests that the interceptor proceeds correctly if baggage is null or empty.
        capturedCallOptions.set(callOptions);
    clientStreamTracer.createPendingStream();
      }
      }
        clientSpanEvents.get(0).getName());
    public int available() throws IOException {

    inOrder.verify(mockClientSpan).setStatus(StatusCode.OK);
    }).when(mockHandler).startCall(any(), any());
      interceptor.interceptCall(mockCall, mockHeaders, mockHandler);
        tracingModule.newClientCallTracer(mockClientSpan, method);
        attemptSpanEvents.get(3).getAttributes());


    assertEquals(attemptSpan.getParentSpanContext(), clientSpan.getSpanContext());
      assertEquals(clientSpan.getParentSpanContext(), parentSpan.getSpanContext());
      new MethodDescriptor.Marshaller<String>() {
import io.grpc.opentelemetry.internal.OpenTelemetryConstants;
        .addStreamTracerFactory(tracingModule.getServerTracerFactory())
import io.grpc.opentelemetry.OpenTelemetryTracingModule.CallAttemptsTracerFactory;
    Metadata.Key<byte[]> key = Metadata.Key.of(
        events.get(2).getName());
import static org.mockito.Mockito.never;
    grpcCleanupRule.register(channel);
import static org.junit.Assert.assertSame;
import java.io.InputStream;
    verify(mockHandler).startCall(same(mockCall), same(mockHeaders));
    @SuppressWarnings("unchecked")
    final AtomicReference<Baggage> capturedBaggage = new AtomicReference<>();
import org.mockito.ArgumentCaptor;
import io.opentelemetry.sdk.testing.junit4.OpenTelemetryRule;
    assertTrue(Arrays.equals(BinaryFormat.getInstance().toBytes(testAttemptSpan.getSpanContext()),
      }


    ClientStreamTracer clientStreamTracer = callTracer.newClientStreamTracer(STREAM_INFO, headers);
    clientStreamTracer.outboundMessage(0);
    );

      // passed to the InProcess server and consumed by MARSHALLER.parse().
import io.grpc.ServerInterceptors;
  public final OpenTelemetryRule openTelemetryRule = OpenTelemetryRule.create();

    assertEquals(
import io.grpc.Metadata;
    assertEquals(clientSpanEvents.size(), 3);
        spans.get(1).getSpanContext().getTraceId());
        tracingModule.otelSpan, parentSpan);
    assertEquals(
            instanceof CallAttemptsTracerFactory);
    callTracer.callEnded(Status.OK);
 * Licensed under the Apache License, Version 2.0 (the "License");
import org.junit.Rule;
        "Outbound message" ,
    verify(mockHandler).startCall(same(mockCall), same(mockHeaders));

  /**
    Span clientSpan = tracerRule.spanBuilder("test-client-span").startSpan();
import org.mockito.Captor;
    assertEquals(

  private ClientCall.Listener<String> mockClientCallListener;
    }
    assertTrue(attemptSpan.hasEnded());
import static org.junit.Assert.assertNotNull;
  public void testNullBaggageIsHandledGracefully() {
import io.grpc.ClientInterceptor;
            .put("sequence-number", 0)

            .put("sequence-number", 1)
   * to the context active during the next handler's execution.
    assertEquals(attemptSpanData.getName(), "Attempt.package1.service2.method3");
  public void testServerParentSpanPropagation() throws Exception {

    SpanData serverSpan = spans.get(0);
      @Override

    assertEquals(
        io.opentelemetry.api.common.Attributes.builder()
  @Rule
          parentSpan.getSpanContext().getTraceId());

        "Outbound message" ,
import static io.grpc.ClientStreamTracer.NAME_RESOLUTION_DELAYED;
import static org.mockito.Mockito.when;
        io.opentelemetry.api.common.Attributes.builder()
    assertEquals(
            .put("message-size", 128)
    OpenTelemetryTracingModule tracingModule = new OpenTelemetryTracingModule(
    // This AtomicReference will capture the Baggage from *within* the handler
      ClientStreamTracer.StreamInfo.newBuilder()
    // Baggage should be null in the downstream context
import io.opentelemetry.api.trace.TraceFlags;
        openTelemetryRule.getOpenTelemetry());
  @Test
    CallAttemptsTracerFactory callTracer =
import io.opentelemetry.context.Context;
    assertEquals(
        ServerServiceDefinition.builder("package1.service2").addMethod(

    when(mockTracerBuilder.build()).thenReturn(mockTracer);
        io.opentelemetry.api.common.Attributes.builder()
          return new StringInputStream(value);
import io.grpc.ClientCall;

    when(mockOpenTelemetry.getPropagators()).thenReturn(ContextPropagators.create(mockPropagator));
    clientStreamTracer.inboundMessageRead(1, 128, 128);
    inOrder.verify(mockAttemptSpan).addEvent("Delayed LB pick complete");
    clientStreamTracer.outboundMessage(1);
          parentSpan.getSpanContext().getTraceId());
 *
      return mockListener;
    clientStreamTracer.streamClosed(Status.CANCELLED);
              @Override
            .put("sequence-number", 0)
    parentSpan.end();
      listener.onReady();
            false, "io.grpc/Foo"));
    assertEquals(rpcStatus.getCode(), Status.Code.PERMISSION_DENIED);
import io.grpc.MethodDescriptor;
    clientStreamTracer.inboundMessage(0);
  @Test
    assertEquals(serverSpan.getName(), "Recv.package1.service2.method3");
    TracerBuilder mockTracerBuilder = mock(TracerBuilder.class);
          .setCallOptions(CallOptions.DEFAULT.withOption(NAME_RESOLUTION_DELAYED, 10L)).build();
    assertTrue(clientSpan.hasEnded());
            .build(),
      };

  @Captor
        public InputStream stream(String value) {
        io.opentelemetry.api.common.Attributes.builder()
        io.opentelemetry.api.common.Attributes.builder()

import io.grpc.Channel;
            .put("sequence-number", 0)
    List<SpanData> spans = openTelemetryRule.getSpans();
        clientSpanEvents.get(1).getAttributes());
    serverStreamTracer.streamClosed(Status.CANCELLED);
        io.opentelemetry.api.common.Attributes.builder()
    assertEquals(
              }
    io.grpc.Context previous = initialGrpcContext.attach();
    // Create a non-null Span (required to pass the first 'if' check)


import java.util.List;
            ServerInterceptors.intercept(serviceDefinition,
        clientSpanEvents.get(2).getName());
    SpanData attemptSpan = spans.get(1);
  }
import org.mockito.junit.MockitoJUnit;
              @Override
  /**
    assertEquals("Baggage should be empty when not provided",
  @Mock
      // InProcessTransport doesn't actually read bytes from the InputStream. The InputStream is
    final AtomicReference<Baggage> capturedBaggage = new AtomicReference<>();
  @Mock
    clientStreamTracer.createPendingStream();
        return next.newCall(method, callOptions);
import static org.mockito.Mockito.times;
 * Unless required by applicable law or agreed to in writing, software

  @Mock
    OpenTelemetryTracingModule tracingModule = new OpenTelemetryTracingModule(

            .put("sequence-number", 1)
    assertEquals(
  @Test
          Span.fromContext(Context.root()).getSpanContext());
    Metadata headers = new Metadata();
        attributes.get(0));
  }
          parentSpan.getSpanContext().getTraceId());
          ClientInterceptors.intercept(
        ClientInterceptors.intercept(

    when(mockOpenTelemetry.getTracerProvider()).thenReturn(mockTracerProvider);



      listener.onCancel();
    // 3. ASSERT
    assertTrue(attemptSpan.hasEnded());

    grpcCleanupRule.register(server);

    verify(mockClientCallListener).onClose(statusCaptor.capture(), any(Metadata.class));
    clientStreamTracer.outboundMessageSent(0, 882, -1);
import io.opentelemetry.api.trace.SpanId;
      }
        attemptSpanEvents.get(1).getName());
                    Status.PERMISSION_DENIED.withDescription("No you don't"), new Metadata());
        .addService(
    io.grpc.Context initialGrpcContext = io.grpc.Context.current()

    clientStreamTracer.inboundUncompressedSize(128);
        "Delayed name resolution complete",
        callbackSpan.set(Span.fromContext(Context.current()));
      try (Scope scope = io.opentelemetry.context.Context.current().with(parentSpan)
    ServerStreamTracer.Factory tracerFactory = tracingModule.getServerTracerFactory();
          parentSpan.getSpanContext().getTraceId());
        "Recv.io.grpc.Bar", OpenTelemetryTracingModule.generateTraceSpanName(
    }


        .setAttribute("previous-rpc-attempts", 0);
    call.start(mockClientCallListener, headers);
  }
   * Tests that baggage from the initial context is propagated
            .build(),
        tracerFactory.newServerStreamTracer(method.getFullMethodName(), headers);
    SpanData attemptSpan = spans.get(0);
                tracingModule.getServerSpanPropagationInterceptor()))
import io.grpc.CallOptions;
    assertEquals(
        3 + TraceId.getLength() + 1 + SpanId.getLength()),
            .put("message-size-compressed", 882)
    }).when(mockHandler).startCall(any(), any());
            method, new ServerCallHandler<String, String>() {
            .put("message-size-compressed", 255)
          .setResponseMarshaller(MARSHALLER)
    // Create the initial gRPC context that the interceptor will read from
    inOrder.verify(mockAttemptSpan)
    try (Scope scope = Context.current().with(parentSpan).makeCurrent()) {
    assertEquals(attemptSpan.getStatus().getDescription(), "PERMISSION_DENIED: No you don't");

    clientStreamTracer.outboundMessageSent(1, -1, 27);
  @Test
  @Test

import com.google.common.collect.ImmutableSet;
  private static class StringInputStream extends InputStream implements KnownLength {
        eq("DEADLINE_EXCEEDED: 3 seconds"));
            .build(),
      call.request(1);
    io.grpc.Context initialGrpcContext = io.grpc.Context.current()
  @Test
        openTelemetryRule.getOpenTelemetry());
    // Create the test Baggage
  public final GrpcServerRule grpcServerRule = new GrpcServerRule().directExecutor();
        "Inbound message" ,
    final AtomicReference<CallOptions> capturedCallOptions = new AtomicReference<>();

  private Tracer mockTracer;
    verify(mockSpanBuilder).setParent(contextArgumentCaptor.capture());
    Span parentSpan = tracerRule.spanBuilder("parent-span").startSpan();
    } finally {
  public void testBaggageIsPropagatedToHandlerContext() {

import org.mockito.InOrder;
            .put("message-size", 27)
        events.get(0).getAttributes());
import io.grpc.ClientStreamTracer;
            .build(),
    ClientStreamTracer clientStreamTracer = callTracer.newClientStreamTracer(STREAM_INFO, headers);

        attemptSpanEvents.get(0).getName());
        public String parse(InputStream stream) {

    assertEquals(
 * See the License for the specific language governing permissions and
      MethodDescriptor.<String, String>newBuilder()
 *
    @SuppressWarnings("unchecked")
    assertTrue(clientSpan.hasEnded());
      context.detach(previous);
        callbackSpan.set(Span.fromContext(Context.current()));
  }
            .build(),
        attributes.get(2));
    assertEquals(applicationSpan.get().getSpanContext().getTraceId(),
    assertEquals(Status.Code.PERMISSION_DENIED, status.getCode());
    OpenTelemetryTracingModule tracingModule = new OpenTelemetryTracingModule(mockOpenTelemetry);
import io.opentelemetry.api.trace.SpanBuilder;
   */
        tracingModule.newClientCallTracer(clientSpan, method);
        .withValue(BAGGAGE_KEY, testBaggage);
    // 3. ASSERT
      assertEquals(callbackSpan.get().getSpanContext().getTraceId(),
            method, new ServerCallHandler<String, String>() {

    assertEquals(clientSpanData.hasEnded(), true);

        clientSpanEvents.get(1).getName());
    listener.onCancel();
    assertEquals(attemptSpanData.hasEnded(), true);
    } else {
    assertEquals(
    StringInputStream(String string) {
    serverStreamTracer.inboundMessageRead(0, 90, -1);
    assertEquals(attemptSpan.getName(), "Attempt.package1.service2.method3");
    ServerCall.Listener<Integer> getContextListener = new ServerCall.Listener<Integer>() {
                  ServerCall<String, String> call, Metadata headers) {
  }
    Metadata metadata = new Metadata();
            .build(),
        events.get(3).getName());
    ServerStreamTracer.Factory tracerFactory = tracingModule.getServerTracerFactory();
import io.grpc.inprocess.InProcessServerBuilder;
import static org.mockito.Mockito.verifyNoMoreInteractions;
      assertEquals(callbackSpan.get().getSpanContext().getTraceId(),
import static org.junit.Assert.assertTrue;
            .put("message-size-compressed", 882)
        events.get(1).getName());
    assertEquals(attemptSpan.getStatus().getStatusCode(), StatusCode.ERROR);
import io.opentelemetry.api.trace.Tracer;
        Metadata.Key.of("traceparent", Metadata.ASCII_STRING_MARSHALLER));
      assertEquals(clientSpan.getParentSpanContext(),
      capturedBaggage.set(Baggage.current());
import static org.mockito.ArgumentMatchers.any;
        "Inbound compressed message" ,

          .setRequestMarshaller(MARSHALLER)

    Channel interceptedChannel =
    inOrder.verify(mockClientSpan).end();
import io.opentelemetry.api.trace.SpanContext;
  public void clientInterceptorNonDefaultOtelContext() {

    ServerCall.Listener<Integer> listener = interceptor.interceptCall(call, metadata, handler);
        tracerFactory.newServerStreamTracer(method.getFullMethodName(), new Metadata());
    verify(mockClientSpan).end();
    public int read() {
    Span testSpan = Span.getInvalid(); // A non-null span
import io.grpc.ManagedChannel;
  public final MockitoRule mocks = MockitoJUnit.rule();
  public void grpcTraceBinPropagator() {

  private Span mockAttemptSpan;
      CallOptions.Key.createWithDefault("option1", "default");
          .setType(MethodDescriptor.MethodType.UNKNOWN)
import org.junit.Test;
import io.grpc.testing.GrpcServerRule;
    SpanData clientSpan = spans.get(2);
  @Test
  }
        openTelemetryRule.getOpenTelemetry());

    }
        parentSpan.getSpanContext().getTraceId());
import org.junit.Before;

    ServerCall.Listener<String> mockListener = mock(ServerCall.Listener.class);
      this.string = string;
        .directExecutor().build().start();
    Metadata mockHeaders = new Metadata();
    try {
    ServerCall.Listener<String> mockListener = mock(ServerCall.Listener.class);
        .withValue(tracingModule.otelSpan, testSpan)
    clientStreamTracer.streamCreated(Attributes.EMPTY, headers);
    assertEquals(events.size(), 4);
          parentSpan.getSpanContext().getTraceId());
    ));
      call.start(mockClientCallListener, headers);
        io.opentelemetry.api.common.Attributes.builder()
import io.opentelemetry.api.baggage.Baggage;
    io.grpc.Context context = io.grpc.Context.current().withValue(
import static org.mockito.ArgumentMatchers.same;
    clientStreamTracer.streamCreated(Attributes.EMPTY, headers);
    when(mockTracerBuilder.setInstrumentationVersion(any())).thenReturn(mockTracerBuilder);

    @SuppressWarnings("unchecked")
import io.grpc.NoopServerCall;
import static org.mockito.ArgumentMatchers.eq;
    serverStreamTracer.outboundMessage(0);
    ServerStreamTracer serverStreamTracer =

        .directExecutor().build().start();
    clientStreamTracer.outboundMessageSent(0, 882, -1);
    assertTrue(
      // End the call
            true, "io.grpc/Bar"));
                call.close(
      public void onComplete() {
                call.sendMessage("Hello");
    @SuppressWarnings("unchecked")
    clientStreamTracer.inboundMessageRead(0, 255, 90);
  private ArgumentCaptor<Status> statusCaptor;
  private static final MethodDescriptor.Marshaller<String> MARSHALLER =
        headers.get(key)


import io.grpc.Server;
      // Baggage.current() gets baggage from io.opentelemetry.context.Context.current()
    // Run the interceptCall method within the prepared context
    assertEquals(clientSpan.getStatus().getStatusCode(), StatusCode.ERROR);
      @Override
  }
        openTelemetryRule.getOpenTelemetry());

    SpanData attemptSpanData = spans.get(0);
    Metadata headers = new Metadata();
@RunWith(JUnit4.class)
    grpcCleanupRule.register(server);
    clientStreamTracer.streamCreated(Attributes.EMPTY, headers);
  private ArgumentCaptor<String> eventNameCaptor;
      public void onMessage(Integer message) {
    when(mockSpanBuilder.setParent(any())).thenReturn(mockSpanBuilder);

    } finally {
            .build(),
    listener.onHalfClose();
    verify(mockSpanBuilder, times(2))
    ServerCall<String, String> mockCall = new NoopServerCall<>();
    // Stub the handler to capture the *current* context when it's called
    assertEquals(attemptSpan.getStatus().getDescription(), "PERMISSION_DENIED: No you don't");
          .makeCurrent()) {
    }
        openTelemetryRule.getOpenTelemetry());
    ClientCall<String, String> call;
import io.grpc.ServerServiceDefinition;

    Metadata mockHeaders = new Metadata();
    assertEquals(spans.get(0).hasEnded(), true);
    assertEquals(testClientSpan, Span.fromContext(contextArgumentCaptor.getValue()));
                return mockServerCallListener;
    @SuppressWarnings("unchecked")

      listener.onComplete();
      ClientCall<String, String> call = interceptedChannel.newCall(method, CALL_OPTIONS);
    verify(handler).startCall(same(call), same(metadata));
    verify(mockClientSpan, never()).end();
    when(mockTracer.spanBuilder(any())).thenReturn(mockSpanBuilder);
import org.mockito.junit.MockitoRule;
    assertEquals(
    assertEquals(
