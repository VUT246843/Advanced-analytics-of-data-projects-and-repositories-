import java.util.Arrays;
        .usePlaintext();
import io.opentelemetry.sdk.OpenTelemetrySdk;
          }
            return listener;
      // OpenTelemetry's GrpcTraceBinPropagator.
          @Override
        };
    }
import io.opentelemetry.api.trace.Span;
import io.grpc.opentelemetry.GrpcOpenTelemetry;

          applicationSpan.get().getSpanContext().getTraceId());
      }
  }
        {W3CTraceContextPropagator.getInstance(), false},
  @Parameterized.Parameters(name = "ContextPropagator={0}, CensusClient={1}")
public class OpenTelemetryContextPropagationTest extends AbstractInteropTest {
    grpcOpenTelemetry.configureServerBuilder(builder);
  @Test
import io.grpc.netty.InternalNettyChannelBuilder;
  protected boolean metricsExpected() {
        io.grpc.Context.current(), parentSpan);
  private void maybeCloseSpan(AtomicReference<Span> applicationSpan) {

  @Override
            delegate().onMessage(request);
  private final AtomicReference<Span> applicationSpan = new AtomicReference<>();
import io.grpc.ServerCall;
            delegate().onCancel();
  @Override

 *
    Assume.assumeTrue(censusClient);
    });
    this.censusClient = isCensusClient;
    return false;
          }
                                             boolean isCensusClient) {
            maybeCloseSpan(applicationSpan);
  }

        .maxInboundMessageSize(AbstractInteropTest.MAX_MESSAGE_SIZE);
      blockingStub.unaryCall(SimpleRequest.getDefaultInstance());
import io.opentelemetry.context.Context;

  public static Iterable<Object[]> data() {
import java.util.concurrent.atomic.AtomicReference;
          @Override
import io.opentelemetry.context.propagation.TextMapPropagator;
    NettyChannelBuilder builder = NettyChannelBuilder.forAddress(getListenAddress())
import io.grpc.InsecureServerCredentials;
            maybeCloseSpan(applicationSpan);
          }
import io.opentelemetry.context.Scope;
    // must be after any application interceptors that interact with spans. This allows the tracing
    io.opencensus.trace.Tracer censusTracer = io.opencensus.trace.Tracing.getTracer();
    io.grpc.Context context =  io.opencensus.trace.unsafe.ContextUtils.withValue(
 * limitations under the License.
    try (Scope scope = Context.current().with(parentSpan).makeCurrent()) {
            delegate().onHalfClose();
    grpcOpenTelemetry = grpcOpentelemetryBuilder.build();
  @Override
        .sdk(openTelemetrySdk);
  @SuppressWarnings("deprecation")



        {GrpcTraceBinContextPropagator.defaultInstance(), true}
          @Override
        .getTracer("grpc-java-interop-test");
  protected ManagedChannelBuilder<?> createChannelBuilder() {
  public OpenTelemetryContextPropagationTest(TextMapPropagator textMapPropagator,
  }
import io.grpc.ForwardingServerCallListener;
          Metadata headers, ServerCallHandler<ReqT, RespT> next) {
        .startSpan();
    NettyServerBuilder builder = NettyServerBuilder.forPort(0, InsecureServerCredentials.create())
 *     http://www.apache.org/licenses/LICENSE-2.0

  }
    assertEquals(parentSpan.getSpanContext().getTraceId(),
import io.grpc.opentelemetry.GrpcTraceBinContextPropagator;
 */
          protected ServerCall.Listener<ReqT> delegate() {
 *
    // handlers to access the span.
import io.grpc.ManagedChannelBuilder;
            applicationSpan.set(tracer.spanBuilder("InteropTest.Application.Span").startSpan());
 * Copyright 2024 The gRPC Authors
    return Arrays.asList(new Object[][] {
  }
    try {
    return builder;
    InternalGrpcOpenTelemetry.enableTracing(grpcOpentelemetryBuilder, true);
      // Disabling census-tracing is necessary to avoid trace ID mismatches.
import io.grpc.ServerBuilder;
        )))


import io.grpc.ServerCallHandler;
        return new ForwardingServerCallListener<ReqT>() {

import io.opentelemetry.sdk.trace.SdkTracerProvider;
import org.junit.Assume;
  protected ServerBuilder<?> getServerBuilder() {
  private final OpenTelemetrySdk openTelemetrySdk;
/*
import org.junit.Test;
  @Test
          @Override
        .setPropagators(ContextPropagators.create(TextMapPropagator.composite(
        .setTracerProvider(SdkTracerProvider.builder().build())
import io.grpc.netty.NettyServerBuilder;

import io.opentelemetry.api.trace.propagation.W3CTraceContextPropagator;
    Span parentSpan = tracer.spanBuilder("Test.interopTest").startSpan();
import io.grpc.testing.integration.Messages.SimpleRequest;
import io.grpc.netty.NettyChannelBuilder;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> call,
        .build();
          public void onMessage(ReqT request) {
    builder.intercept(new ServerInterceptor() {
  private final Tracer tracer;
import org.junit.runners.Parameterized;
    io.opencensus.trace.Span parentSpan = censusTracer.spanBuilder("Test.interopTest")
import io.opentelemetry.context.propagation.ContextPropagators;
    }
        ServerCall.Listener<ReqT> listener = next.startCall(call, headers);
    // To ensure proper propagation of remote spans from gRPC to your application, this interceptor
  }
            delegate().onComplete();
    io.grpc.Context previous = context.attach();
          public void onHalfClose() {
      context.detach(previous);
    // information to be correctly passed along. However, it's fine for application-level onMessage
    }

      assertEquals(parentSpan.getContext().getTraceId().toLowerBase16(),
        .maxInboundMessageSize(AbstractInteropTest.MAX_MESSAGE_SIZE)
    if (tmp != null) {
            textMapPropagator
    Span tmp = applicationSpan.get();

      InternalNettyChannelBuilder.setTracingEnabled(builder, false);
 * See the License for the specific language governing permissions and
            maybeCloseSpan(applicationSpan);
import io.opentelemetry.api.trace.Tracer;
          }
import io.grpc.Metadata;
  }
          public void onCancel() {
  public void censusToOtelGrpcTraceBinPropagator() {
  }
      // This is because census-tracing overrides the grpc-trace-bin header with
    Assume.assumeFalse(censusClient);
      grpcOpenTelemetry.configureChannelBuilder(builder);
  private final GrpcOpenTelemetry grpcOpenTelemetry;
    }
      @Override
 * You may obtain a copy of the License at
import static org.junit.Assert.assertEquals;
import io.grpc.ServerInterceptor;
  public void otelSpanContextPropagation() {
package io.grpc.testing.integration;
  private final boolean censusClient;
    this.tracer = openTelemetrySdk
    return builder;
 * you may not use this file except in compliance with the License.
        applicationSpan.get().getSpanContext().getTraceId());
    GrpcOpenTelemetry.Builder grpcOpentelemetryBuilder = GrpcOpenTelemetry.newBuilder()
}
      blockingStub.unaryCall(SimpleRequest.getDefaultInstance());
 * distributed under the License is distributed on an "AS IS" BASIS,
import org.junit.runner.RunWith;
        {GrpcTraceBinContextPropagator.defaultInstance(), false},
          @Override
 * Unless required by applicable law or agreed to in writing, software
    });
 *
      tmp.end();
    if (!censusClient) {
 * Licensed under the Apache License, Version 2.0 (the "License");
          public void onComplete() {
import io.grpc.opentelemetry.InternalGrpcOpenTelemetry;
@RunWith(Parameterized.class)
    this.openTelemetrySdk = OpenTelemetrySdk.builder()
    } finally {
          }

