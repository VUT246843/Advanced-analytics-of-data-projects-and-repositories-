  @Mock private FrameWriter mockedFrameWriter;
/*
        methodDescriptor,
 * Copyright 2016 The gRPC Authors
import java.io.ByteArrayInputStream;
    stream.start(new BaseClientStreamListener() {
  @SuppressWarnings("GuardedBy")
  public void getUnaryRequest() throws IOException {
        new Metadata(),

        .synStream(eq(true), eq(false), eq(3), eq(0), headersCaptor.capture());
        Headers.CONTENT_TYPE_HEADER,
  private final TransportTracer transportTracer = new TransportTracer();
    stream = new OkHttpClientStream(methodDescriptor, metaData, frameWriter, transport,
      }
        .build();
 * Licensed under the Apache License, Version 2.0 (the "License");
import static org.mockito.Mockito.when;
    Metadata metaData = new Metadata();
  @Test
    assertEquals(Status.Code.CANCELLED, statusRef.get().getCode());
        flowController, lock, MAX_MESSAGE_SIZE, INITIAL_WINDOW_SIZE, "localhost",

    stream.cancel(Status.CANCELLED);
    }).when(transport).finishStream(
import io.grpc.CallOptions;
            .inOrder();
        Headers.HTTP_SCHEME_HEADER,
}
        "good-application", StatsTraceContext.NOOP, transportTracer, CallOptions.DEFAULT, true);
 * You may obtain a copy of the License at
public class OkHttpClientStreamTest {
        assertTrue(Thread.holdsLock(lock));
    verify(mockedFrameWriter)
 *     http://www.apache.org/licenses/LICENSE-2.0


    methodDescriptor = MethodDescriptor.<Void, Void>newBuilder()

      @Override
import java.util.List;
    stream.halfClose();


import static org.junit.Assert.assertTrue;
    verify(transport).streamReadyToStart(eq(stream), any(String.class));
  @Test
  @Test
import java.io.IOException;

        .setFullMethodName("service/method")
        INITIAL_WINDOW_SIZE,
 *
import static org.mockito.ArgumentMatchers.eq;
        new Header(Header.TARGET_PATH, "/" + methodDescriptor.getFullMethodName()),
  private static final int INITIAL_WINDOW_SIZE = 65535;
    verify(mockedFrameWriter, times(0)).synStream(
  @Test
        .setRequestMarshaller(marshaller)
        .contains(new Header(GrpcUtil.USER_AGENT_KEY.name(), "good-application"));
        Headers.TE_HEADER)
import org.junit.runners.JUnit4;

    stream.transportState().start(3);
  }
 * limitations under the License.
  public void getType() {
  @Captor private ArgumentCaptor<List<Header>> headersCaptor;
        flowController, lock, MAX_MESSAGE_SIZE, INITIAL_WINDOW_SIZE, "localhost",
import io.grpc.internal.TransportTracer;
  @Mock private OutboundFlowController flowController;
  public void cancel_notStarted() {

        .synStream(eq(false), eq(false), eq(3), eq(0), headersCaptor.capture());


    assertThat(headersCaptor.getValue())
import io.grpc.Metadata;
        .build();

        new Header(Header.TARGET_PATH, "/" + methodDescriptor.getFullMethodName()),
import static com.google.common.truth.Truth.assertThat;

  }
 * See the License for the specific language governing permissions and
  }
        "good-application", StatsTraceContext.NOOP, transportTracer, CallOptions.DEFAULT, false);

    });
 */
    final AtomicReference<Status> statusRef = new AtomicReference<>();
  @SuppressWarnings("GuardedBy")
    stream.start(new BaseClientStreamListener());
        eq(false), eq(false), eq(3), eq(0), headersCaptor.capture());
import static org.mockito.Mockito.times;
    verify(mockedFrameWriter)
  private MethodDescriptor<?, ?> methodDescriptor;
import org.junit.runner.RunWith;
  // TODO(carl-mastrangelo): extract this out into a testing/ directory and remove other definitions
        "userAgent",
 * you may not use this file except in compliance with the License.

        return null;
        .setResponseMarshaller(marshaller)
    metaData.put(GrpcUtil.USER_AGENT_KEY, "misbehaving-application");
    verify(transport).finishStream(1234, Status.CANCELLED, PROCESSED,true, ErrorCode.CANCEL, null);
import io.grpc.MethodDescriptor;
        CallOptions.DEFAULT,
    verify(mockedFrameWriter)
        false);
        StatsTraceContext.NOOP,
import java.nio.charset.Charset;
      public void closed(
import io.grpc.Status;
            isA(String.class));
  @Before
    // GET streams send headers after halfClose is called.

    assertThat(headersCaptor.getValue()).containsExactly(
    }
      while (producer.next() != null) {}
    stream.transportState().start(3);
import io.grpc.internal.NoopClientStreamListener;
    verify(transport, times(0)).streamReadyToStart(isA(OkHttpClientStream.class),
        new Header(Header.TARGET_PATH, "/" + getMethod.getFullMethodName() + "?"
  }
import org.mockito.junit.MockitoJUnit;


  public void start_alreadyCancelled() {
    stream.start(new BaseClientStreamListener());
  }
    stream = new OkHttpClientStream(
import org.mockito.ArgumentCaptor;

  }


    assertEquals(MethodType.UNARY, stream.getType());

import org.mockito.Captor;

  @Test
  public void cancel_started() {
        frameWriter,
  }
import org.mockito.stubbing.Answer;
      public Void answer(InvocationOnMock invocation) throws Throwable {
      @Override
        1234, Status.CANCELLED, PROCESSED, true, ErrorCode.CANCEL, null);

        flowController, lock, MAX_MESSAGE_SIZE, INITIAL_WINDOW_SIZE, "localhost",
  }
        "localhost",
        new Header(GrpcUtil.USER_AGENT_KEY.name(), "good-application"),
        new Header(Header.TARGET_AUTHORITY, "localhost"),
    verifyNoMoreInteractions(mockedFrameWriter);
    stream.start(new BaseClientStreamListener());
    stream.writeMessage(new ByteArrayInputStream(msg));

import io.grpc.MethodDescriptor.MethodType;
import org.mockito.invocation.InvocationOnMock;
            + BaseEncoding.base64().encode(msg)));
import org.mockito.Mockito;
    Mockito.doAnswer(new Answer<Void>() {
  @Mock private MethodDescriptor.Marshaller<Void> marshaller;
    stream = new OkHttpClientStream(methodDescriptor, metaData, frameWriter, transport,
      }

        flowController,
import io.grpc.okhttp.internal.framed.ErrorCode;
  @SuppressWarnings("GuardedBy")
 * Unless required by applicable law or agreed to in writing, software
    frameWriter =
        Headers.TE_HEADER)
        .setSafe(true)
  public void start_userAgentRemoved() throws IOException {
import io.grpc.okhttp.internal.framed.Header;
  @Mock private OkHttpClientTransport transport;
 *
        flowController, lock, MAX_MESSAGE_SIZE, INITIAL_WINDOW_SIZE, "localhost",
  private final Object lock = new Object();
        Headers.METHOD_HEADER,
package io.grpc.okhttp;
  @SuppressWarnings("GuardedBy")
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    byte[] msg = "request".getBytes(Charset.forName("UTF-8"));
import org.junit.Rule;
    metaData.put(GrpcUtil.USER_AGENT_KEY, "misbehaving-application");
import static org.junit.Assert.assertEquals;
        .setRequestMarshaller(marshaller)
  }
    Metadata metaData = new Metadata();
    Metadata metaData = new Metadata();
        assertTrue(Thread.holdsLock(lock));
@RunWith(JUnit4.class)
  @Test
  private ExceptionHandlingFrameWriter frameWriter;
    stream.start(new BaseClientStreamListener());
    metaData.put(GrpcUtil.USER_AGENT_KEY, "misbehaving-application");
    stream = new OkHttpClientStream(getMethod, new Metadata(), frameWriter, transport,
        transportTracer,
    stream.transportState().start(3);
  public void start_headerPlaintext() throws IOException {
          Status status, RpcProgress rpcProgress, Metadata trailers) {
        statusRef.set(status);
        Headers.HTTPS_SCHEME_HEADER,
        .synStream(eq(false), eq(false), eq(3), eq(0), headersCaptor.capture());
    verify(mockedFrameWriter)
    stream.start(new BaseClientStreamListener());
        MAX_MESSAGE_SIZE,
    assertThat(headersCaptor.getValue()).contains(
    public void messagesAvailable(MessageProducer producer) {
        .setIdempotent(true)

  @SuppressWarnings("GuardedBy")
        .setResponseMarshaller(marshaller)
        transport,
  }
import static org.mockito.Mockito.verify;
        .inOrder();
import static io.grpc.internal.ClientStreamListener.RpcProgress.PROCESSED;
        Headers.CONTENT_TYPE_HEADER,
        .synStream(eq(false), eq(false), eq(3), eq(0), headersCaptor.capture());

        new Header(GrpcUtil.USER_AGENT_KEY.name(), "good-application"),
import com.google.common.io.BaseEncoding;
import org.mockito.junit.MockitoRule;
  private static class BaseClientStreamListener extends NoopClientStreamListener {
        .setType(MethodDescriptor.MethodType.UNARY)
 *
        new ExceptionHandlingFrameWriter(transport, mockedFrameWriter);
import static org.mockito.ArgumentMatchers.isA;
    stream.start(new BaseClientStreamListener());

import org.mockito.Mock;
import org.junit.Test;
  public void setUp() {
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
import static org.mockito.Mockito.verifyNoMoreInteractions;
        .setFullMethodName("testService/test")
import io.grpc.internal.GrpcUtil;
        "good-application", StatsTraceContext.NOOP, transportTracer, CallOptions.DEFAULT, false);
  public void start_headerFieldOrder() throws IOException {
    assertThat(headersCaptor.getValue()).contains(Headers.METHOD_GET_HEADER);
  @Test
    MethodDescriptor<?, ?> getMethod = MethodDescriptor.<Void, Void>newBuilder()

    @Override
    stream = new OkHttpClientStream(methodDescriptor, metaData, frameWriter, transport,

        new Header(Header.TARGET_AUTHORITY, "localhost"),
 * distributed under the License is distributed on an "AS IS" BASIS,
        lock,
    stream.cancel(Status.CANCELLED);
    stream.transportState().start(1234);
    stream.transportState().start(1234);
import org.junit.Before;
  private static final int MAX_MESSAGE_SIZE = 100;
        Headers.METHOD_HEADER,

        .setType(MethodDescriptor.MethodType.UNARY)
    stream.transportState().start(3);
    when(transport.isUsingPlaintext()).thenReturn(true);
import io.grpc.internal.StatsTraceContext;
    stream.cancel(Status.CANCELLED);
import java.util.concurrent.atomic.AtomicReference;
import static org.mockito.ArgumentMatchers.any;
  // of it.
        "good-application", StatsTraceContext.NOOP, transportTracer, CallOptions.DEFAULT, false);
  private OkHttpClientStream stream;
import io.grpc.okhttp.internal.framed.FrameWriter;
    assertThat(headersCaptor.getValue()).containsExactly(
  @SuppressWarnings("GuardedBy")
  @Test
