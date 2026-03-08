    assertThat(annotationAttributes.get(1).get("id"))

    stringCaptor = ArgumentCaptor.forClass(String.class);
    clientStreamTracer.inboundUncompressedSize(60);
  @Before
import org.mockito.Mock;
    inOrder
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import org.junit.Before;
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
    assertEquals("↘ 128 bytes received", stringCaptor.getValue());
        .verify(spyClientSpan, times(1))
import java.util.Random;
import java.util.Map;
  @Test
    final String string;
        new CensusModulesTest.CallInfo<>(method, Attributes.EMPTY, null));
        tracerFactory.newServerStreamTracer(method.getFullMethodName(), new Metadata());
    serverStreamTracer.serverCallStarted(
import org.mockito.junit.MockitoJUnit;
  private final MethodDescriptor<String, String> method =
    inOrder
import io.grpc.MethodDescriptor;
    serverStreamTracer.outboundMessageSent(0, 882, -1);
}
        .thenReturn(spyServerSpanBuilder);

    clientStreamTracer.inboundUncompressedSize(90);
  }
  private ArgumentCaptor<String> stringCaptor;
  }
import java.io.InputStream;
  @Test
import static org.mockito.Mockito.times;
  private final SpanBuilder spyServerSpanBuilder = spy(new MockableSpan.Builder());
    List<Map<String, AttributeValue>> annotationAttributes =
import static org.junit.Assert.assertEquals;
  private final FakeStatsRecorder statsRecorder = new FakeStatsRecorder();
          .setType(MethodDescriptor.MethodType.UNKNOWN)
  @Mock
    assertThat(annotationAttributes.get(0).get("type"))
        public String parse(InputStream stream) {
  public final GrpcServerRule grpcServerRule = new GrpcServerRule().directExecutor();

@RunWith(JUnit4.class)
        .isEqualTo(AttributeValue.longAttributeValue(1));
    assertThat(annotationAttributesCaptor.getValue().get("id"))
    ClientStreamTracer clientStreamTracer = callTracer.newClientStreamTracer(STREAM_INFO, headers);

    clientStreamTracer.outboundMessageSent(1, -1, 27);

        .thenReturn(spyAttemptSpanBuilder);
      this.string = string;

        @Override
    assertEquals(
    clientStreamTracer.outboundMessage(1);
    callTracer.callEnded(Status.OK);
  @Rule
import io.grpc.internal.testing.StatsTestUtils.MockableSpan;
    when(spyAttemptSpanBuilder.startSpan()).thenReturn(spyAttemptSpan);
      // InProcessTransport doesn't actually read bytes from the InputStream.  The InputStream is
 * limitations under the License.
        .isEqualTo(AttributeValue.longAttributeValue(0));
import io.grpc.Status;
  @After
  private final SpanBuilder spyClientSpanBuilder = spy(new MockableSpan.Builder());
import static org.mockito.Mockito.inOrder;

import io.grpc.Metadata;

          .setResponseMarshaller(MARSHALLER)
    assertThat(annotationAttributesCaptor.getValue().get("type"))
  private final Random random = new Random(1234);
import org.mockito.ArgumentCaptor;
  private BinaryFormat mockTracingPropagationHandler;
      // passed to the InProcess server and consumed by MARSHALLER.parse().
        .addAnnotation(stringCaptor.capture(), annotationAttributesCaptor.capture());

    List<String> annotationDescriptions = stringCaptor.getAllValues();
    ServerStreamTracer.Factory tracerFactory = censusTracing.getServerTracerFactory();
    public int read() {
    clientStreamTracer.inboundMessage(0);

    ServerStreamTracer serverStreamTracer =
    assertEquals("↘ 60 bytes received", stringCaptor.getValue());
    StringInputStream(String string) {
  private ArgumentCaptor<Map<String, AttributeValue>> annotationAttributesCaptor;
        .thenReturn(fakeAttemptSpanContext);
import io.opencensus.trace.MessageEvent;
  private final SpanBuilder spyAttemptSpanBuilder = spy(new MockableSpan.Builder());

    clientStreamTracer.inboundMessageRead(1, 128, 60);
  public void clientBasicTracingUncompressedSizeAnnotation() {

  private final Span spyClientSpan = spy(MockableSpan.generateRandomSpan(random));
        MessageEvent.builder(MessageEvent.Type.SENT, 0).setCompressedMessageSize(882).build(),

    assertThat(annotationAttributes.get(1).get("type"))
import static com.google.common.truth.Truth.assertThat;
 * you may not use this file except in compliance with the License.
import io.opencensus.trace.AttributeValue;
import static org.junit.Assert.assertNull;
        censusTracing.newClientCallTracer(spyClientSpan, method);
  @Captor
public class CensusTracingAnnotationEventTest {
        MessageEvent.builder(MessageEvent.Type.SENT, 1).setUncompressedMessageSize(27).build(),
    clientStreamTracer.streamClosed(Status.OK);
/**
  public void serverBasicTracingUncompressedSizeAnnotation() {
 *     http://www.apache.org/licenses/LICENSE-2.0
 * See the License for the specific language governing permissions and
    assertThat(annotationAttributesCaptor.getValue().get("id"))
        .addAnnotation(stringCaptor.capture(), annotationAttributesCaptor.capture());

    assertThat(annotationAttributesCaptor.getValue().get("id"))
import static org.mockito.ArgumentMatchers.eq;
        }
import io.opencensus.trace.Span;
        annotationAttributesCaptor.getAllValues();
  private final Span spyServerSpan = spy(MockableSpan.generateRandomSpan(random));
 * Copyright 2022 The gRPC Authors
    serverStreamTracer.outboundMessage(1);
import org.mockito.ArgumentMatchers;
        MessageEvent.builder(MessageEvent.Type.SENT, 1).setUncompressedMessageSize(27).build(),
    when(tracer.spanBuilderWithRemoteParent(anyString(), ArgumentMatchers.<SpanContext>any()))
 * You may obtain a copy of the License at
          .build();
import org.junit.After;
    assertThat(annotationAttributesCaptor.getValue().get("id"))
import static org.mockito.Mockito.when;
        .verify(spyAttemptSpan, times(1))
        events.get(0));
        .thenReturn(binarySpanContext);
import io.grpc.ServerStreamTracer;
    serverStreamTracer.outboundMessageSent(1, -1, 27);
    }
  @Mock
import static org.mockito.ArgumentMatchers.any;
import io.grpc.ClientStreamTracer;
import io.opencensus.trace.Tracer;
    List<MessageEvent> events = messageEventCaptor.getAllValues();
  }
    assertEquals("↘ 255 bytes received", annotationDescriptions.get(0));
    serverStreamTracer.inboundMessageRead(0, 255, 90);
 *
  private Tracer tracer;
    when(tracer.spanBuilderWithExplicitParent(
    inOrder.verify(spyAttemptSpan, times(2)).addMessageEvent(messageEventCaptor.capture());
import static org.mockito.ArgumentMatchers.anyString;
  private CensusTracingModule censusTracing;

    clientStreamTracer.outboundMessage(0);
        events.get(0));

    assertEquals(
import org.junit.runners.JUnit4;
        }
        @Override

    assertThat(annotationAttributesCaptor.getValue().get("type"))
        events.get(1));
        .isEqualTo(AttributeValue.stringAttributeValue("compressed"));
    }
    clientStreamTracer.streamCreated(Attributes.EMPTY, headers);
        .isEqualTo(AttributeValue.stringAttributeValue("compressed"));

/*
    assertThat(annotationAttributes.get(0).get("id"))
    assertEquals("↘ 255 bytes received", stringCaptor.getValue());
          .setRequestMarshaller(MARSHALLER)
        .isEqualTo(AttributeValue.longAttributeValue(0));

    clientStreamTracer.inboundMessageRead(0, 255, 90);
import org.mockito.junit.MockitoRule;

        .addAnnotation(stringCaptor.capture(), annotationAttributesCaptor.capture());
import io.opencensus.trace.SpanBuilder;
        .isEqualTo(AttributeValue.longAttributeValue(1));
    inOrder
        public InputStream stream(String value) {
  private static class StringInputStream extends InputStream {

import static org.mockito.Mockito.spy;
      ClientStreamTracer.StreamInfo.newBuilder().build();

  public final MockitoRule mocks = MockitoJUnit.rule();
    clientStreamTracer.outboundMessageSent(0, 882, -1);
    serverStreamTracer.inboundMessage(0);
    serverStreamTracer.streamClosed(Status.CANCELLED);
    when(spyClientSpanBuilder.startSpan()).thenReturn(spyClientSpan);
import org.junit.Rule;

  @Rule
    List<MessageEvent> events = messageEventCaptor.getAllValues();


    InOrder inOrder = inOrder(spyClientSpan, spyAttemptSpan);
    inOrder.verify(spyServerSpan, times(2)).addMessageEvent(messageEventCaptor.capture());
 *
          .setFullMethodName("package1.service2/method3")
        events.get(1));
        .verify(spyServerSpan, times(2))
  public void setUp() throws Exception {
        .verify(spyAttemptSpan, times(1))
        .isEqualTo(AttributeValue.stringAttributeValue("uncompressed"));
    censusTracing = new CensusTracingModule(tracer, mockTracingPropagationHandler);
        .addAnnotation(stringCaptor.capture(), annotationAttributesCaptor.capture());
    assertThat(annotationAttributesCaptor.getValue().get("type"))
  private final byte[] binarySpanContext = new byte[]{3, 1, 5};
        .verify(spyClientSpan, times(1))
        .isEqualTo(AttributeValue.stringAttributeValue("uncompressed"));
package io.grpc.census;
      };
    Metadata headers = new Metadata();

 * Test for {@link CensusTracingModule}.
    inOrder
    clientStreamTracer.inboundMessage(1);

    when(spyServerSpanBuilder.startSpan()).thenReturn(spyServerSpan);
  private static final ClientStreamTracer.StreamInfo STREAM_INFO =
import org.junit.Test;
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Captor
 *
            eq("Sent.package1.service2.method3"), ArgumentMatchers.<Span>any()))
        .isEqualTo(AttributeValue.longAttributeValue(0));
    serverStreamTracer.outboundMessage(0);
    serverStreamTracer.inboundUncompressedSize(90);
  private final Span spyAttemptSpan = spy(MockableSpan.generateRandomSpan(random));

    @Override
        MessageEvent.builder(MessageEvent.Type.SENT, 0).setCompressedMessageSize(882).build(),
    assertEquals(
  private static final MethodDescriptor.Marshaller<String> MARSHALLER =
import java.util.List;
        .isEqualTo(AttributeValue.longAttributeValue(0));
        .thenReturn(spyClientSpanBuilder);

          return ((StringInputStream) stream).string;

    assertEquals("↘ 90 bytes received", annotationDescriptions.get(1));
        .isEqualTo(AttributeValue.stringAttributeValue("uncompressed"));
    when(mockTracingPropagationHandler.toByteArray(any(SpanContext.class)))
 */
  private ArgumentCaptor<MessageEvent> messageEventCaptor;


    when(tracer.spanBuilderWithExplicitParent(
import io.opencensus.trace.SpanContext;
        .addAnnotation(stringCaptor.capture(), annotationAttributesCaptor.capture());
    InOrder inOrder = inOrder(spyServerSpan);
    assertEquals(
 */
  private final SpanContext fakeAttemptSpanContext = spyAttemptSpan.getContext();
import org.junit.runner.RunWith;
    when(mockTracingPropagationHandler.fromByteArray(any(byte[].class)))
    assertEquals("↘ 90 bytes received", stringCaptor.getValue());
    CallAttemptsTracerFactory callTracer =
import io.grpc.census.CensusTracingModule.CallAttemptsTracerFactory;
  }
    assertNull(statsRecorder.pollRecord());
      throw new UnsupportedOperationException("Should not be called");

      MethodDescriptor.<String, String>newBuilder()
      new MethodDescriptor.Marshaller<String>() {
import org.mockito.InOrder;
    inOrder
  public void wrapUp() {
import io.grpc.testing.GrpcServerRule;
import io.grpc.Attributes;

import org.mockito.Captor;
import io.grpc.internal.testing.StatsTestUtils.FakeStatsRecorder;
            eq("Attempt.package1.service2.method3"), ArgumentMatchers.<Span>any()))
          return new StringInputStream(value);
    assertThat(annotationAttributesCaptor.getValue().get("type"))
import io.opencensus.trace.propagation.BinaryFormat;

  }
        .isEqualTo(AttributeValue.stringAttributeValue("compressed"));
