                  @Override
 *     http://www.apache.org/licenses/LICENSE-2.0
  private LogHelper mockLogHelper;
        return method;
import io.grpc.Status;
  @SuppressWarnings("unchecked")
                        .build();
    final MethodDescriptor<byte[], byte[]> method =
  public void serverMethodOrServiceFilter_disabled() {
          eq(filterParams.headerBytes()),
                    actualServerInitial.set(headers);
      assertSame(serverInitial, actualServerInitial.get());
import static org.mockito.Mockito.verify;
                  return mockListener;
      @Override
  @Rule
    interceptedLoggingCall = new AtomicReference<>();
 *
  ServerCall.Listener<byte[]> capturedListener;
  private AtomicReference<ServerCall<byte[], byte[]>> interceptedLoggingCall;
                    return "the-authority";
          eq("the-authority"),
                },
          eq("service"),
      byte[] request = "this is a request".getBytes(US_ASCII);
          eq(SpanContext.INVALID));
  private InternalLoggingServerInterceptor.Factory factory;
import io.opencensus.trace.SpanContext;
import java.net.SocketAddress;
    reset(mockListener);
                  @Override
                  }
                  }
                clientInitial,
    actualStatus = new AtomicReference<>();
  public void serverMethodOrServiceFilter_enabled() {
    final MethodDescriptor<byte[], byte[]> method =
      verifyNoMoreInteractions(mockLogHelper);
                  @Override
 *

          eq("service"),
                  }
                  @Override

        .logClientHeader(
                  @Override
            .setFullMethodName("service/method")
                  public Attributes getAttributes() {
    // client half close
                  @Override
        timeoutCaptor.capture(),
        MethodDescriptor.<byte[], byte[]>newBuilder()
  }

          eq(SpanContext.INVALID));

                clientInitial,
      capturedListener.onHalfClose();
        ArgumentMatchers.isNull(),
  private ServerCall.Listener<byte[]> mockListener;
import io.grpc.Grpc;
    verify(mockLogHelper, times(1))
import static org.mockito.Mockito.verifyNoMoreInteractions;
    actualTrailers = new AtomicReference<>();
            .build();
import static com.google.common.truth.Truth.assertThat;
        factory.create()
            .build();
          same(trailers),
    Metadata clientInitial = new Metadata();
    reset(mockLogHelper);
  @SuppressWarnings("AddressSelection") // It will only be one address
        factory.create()
            .setFullMethodName("service/method")
                        .set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, peer)
                (call, headers) -> {
  @Test
          eq("service"),
import org.mockito.junit.MockitoRule;
                    return "the-authority";
      interceptedLoggingCall.get().sendMessage(response);
import io.grpc.gcp.observability.interceptors.ConfigFilterHelper.FilterParams;

          eq("method"),
      @Override
        return "the-authority";

                    actualTrailers.set(trailers);
                  public void sendMessage(byte[] message) {
                  public MethodDescriptor<byte[], byte[]> getMethodDescriptor() {
import java.nio.charset.StandardCharsets;
          /*seq=*/ eq(7L),
      Status status = Status.INTERNAL.withDescription("trailer description");
    }
  }
            .interceptCall(

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

          /*seq=*/ eq(1L),
          anyString(),

                  public String getAuthority() {
                          (call, headers) -> new ServerCall.Listener<byte[]>() {});
                  }
    reset(mockLogHelper);
    actualServerInitial = new AtomicReference<>();
      verify(mockLogHelper).logRpcMessage(
                    actualResponse.set(message);
      verifyNoMoreInteractions(mockLogHelper);
    mockListener = mock(ServerCall.Listener.class);
  public void setup() throws Exception {
      public String getAuthority() {

    // We expect the contents of the "grpc-timeout" header to be installed the context
      public MethodDescriptor<byte[], byte[]> getMethodDescriptor() {
import java.util.concurrent.Executors;
          eq("the-authority"),
          eq("method"),
    Context.current()
      verify(mockListener).onMessage(same(request));
 * distributed under the License is distributed on an "AS IS" BASIS,
    factory = new InternalLoggingServerInterceptor.FactoryImpl(mockLogHelper, mockFilterHelper);
                    actualServerInitial.set(headers);
            .setType(MethodType.UNKNOWN)
    mockFilterHelper = mock(ConfigFilterHelper.class);
public class InternalLoggingServerInterceptorTest {
        eq(EventLogger.SERVER),
          eq("method"),
  private AtomicReference<Status> actualStatus;
                        .set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, peer)
    FilterParams filterParams = FilterParams.create(true, 0, 0);
                    return "the-authority";
    reset(mockListener);
                  @Override
import org.junit.runners.JUnit4;
                  return mockListener;
import io.grpc.observabilitylog.v1.GrpcLogRecord.EventLogger;
 * See the License for the specific language governing permissions and
        MethodDescriptor.<byte[], byte[]>newBuilder()
                  public void sendHeaders(Metadata headers) {
                    actualResponse.set(message);
import static io.grpc.gcp.observability.interceptors.LogHelperTest.BYTEARRAY_MARSHALLER;
        eq("the-authority"),
            .interceptCall(

          ArgumentMatchers.isNull(),
  @Before
import io.grpc.observabilitylog.v1.GrpcLogRecord.EventType;
    FilterParams filterParams = FilterParams.create(true, 0, 0);
          eq(SpanContext.INVALID));
      interceptedLoggingCall.get().sendMessage(response);
          eq("the-authority"),
      capturedListener.onCancel();
                    actualResponse.set(message);
                  }
            .setFullMethodName("service/method")
                  interceptedLoggingCall.set(call);
      Metadata serverInitial = new Metadata();
                clientInitial,
 * Copyright 2022 The gRPC Authors

          anyString(),
        .isAtMost(TimeUnit.MILLISECONDS.toNanos(250));
import org.junit.runner.RunWith;
import static org.mockito.Mockito.times;
      capturedListener.onMessage(request);
    // receive request header
                  interceptedLoggingCall.set(call);
                  }
      assertSame(trailers, actualTrailers.get());
        factory.create()

          eq(EventLogger.SERVER),


                new NoopServerCall<byte[], byte[]>() {
                  public Attributes getAttributes() {
          eq(filterParams.messageBytes()),
                  @Override
      Metadata trailers = new Metadata();
          eq(SpanContext.INVALID));
import org.mockito.ArgumentCaptor;
@RunWith(JUnit4.class)
    assertThat(Math.abs(TimeUnit.SECONDS.toNanos(1) - Durations.toNanos(timeout)))
    final MethodDescriptor<byte[], byte[]> method =

    // cancel
                  }
            .setResponseMarshaller(BYTEARRAY_MARSHALLER)
                  @Override
import static org.mockito.Mockito.mock;
        .thenReturn(FilterParams.create(true, 10, 10));
            .build();
          eq(EventLogger.SERVER),
                  }
          eq(SpanContext.INVALID));
    final ServerCall<byte[], byte[]> noopServerCall = new NoopServerCall<byte[], byte[]>() {
                          new Metadata(),
                (call, headers) -> {
 * Tests for {@link InternalLoggingServerInterceptor}.
    mockLogHelper = mock(LogHelper.class);
import com.google.protobuf.Duration;
import static org.mockito.Mockito.reset;
import static org.junit.Assert.assertSame;
                    return Attributes
            .setResponseMarshaller(BYTEARRAY_MARSHALLER)
                  public void close(Status status, Metadata trailers) {
            .setFullMethodName("service/method")
          same(peer),
import static org.mockito.ArgumentMatchers.any;
                  @Override
            .setResponseMarshaller(BYTEARRAY_MARSHALLER)
          anyString(),
          eq("the-authority"),
      verify(mockLogHelper).logCancel(
      assertSame(status, actualStatus.get());
    {
      verifyNoMoreInteractions(mockLogHelper);
import io.grpc.MethodDescriptor;
    final MethodDescriptor<byte[], byte[]> method =
    ArgumentCaptor<Duration> timeoutCaptor = ArgumentCaptor.forClass(Duration.class);
                },
                  @Override
          eq("service"),
                    actualServerInitial.set(headers);
      verify(mockListener).onHalfClose();
                  }

import org.mockito.junit.MockitoJUnit;
import java.net.InetSocketAddress;
            .setRequestMarshaller(BYTEARRAY_MARSHALLER)
    // send response message
                  }
          eq("method"),
    {
          anyString(),
    }
                  @Override
                    return method;
    reset(mockLogHelper);
                  }
                new NoopServerCall<byte[], byte[]>() {
    reset(mockLogHelper);
            .setType(MethodType.UNKNOWN)
          eq("service"),
        anyString(),
 * Licensed under the Apache License, Version 2.0 (the "License");
    }
  @Test
          ArgumentMatchers.isNull(),
import java.util.concurrent.atomic.AtomicReference;
      capturedListener.onCancel();
          anyString(),
          same(request),
import org.junit.Rule;
                  @Override
      verify(mockLogHelper).logServerHeader(
                  public MethodDescriptor<byte[], byte[]> getMethodDescriptor() {
                    return Attributes
    capturedListener =
                    actualTrailers.set(trailers);
import static org.mockito.ArgumentMatchers.anyString;
    // send trailer
                    return method;
  public final MockitoRule mockito = MockitoJUnit.rule();
 * You may obtain a copy of the License at
      }

          eq(EventType.CLIENT_MESSAGE),
  private AtomicReference<byte[]> actualResponse;
                        .build();
          same(response),
 */
                        .newBuilder()

      assertSame(response, actualResponse.get());
          /*seq=*/ eq(5L),
import io.grpc.Context;

    when(mockFilterHelper.logRpcMethod(method.getFullMethodName(), false)).thenReturn(filterParams);
          same(serverInitial),
                  public void sendHeaders(Metadata headers) {
    Metadata clientInitial = new Metadata();
                    actualStatus.set(status);
      capturedListener.onHalfClose();
    }
                        .newBuilder()

 * limitations under the License.
      assertThat(Mockito.mockingDetails(mockLogHelper).getInvocations().size()).isEqualTo(7);

    verifyNoInteractions(mockLogHelper);
    // receive request message

          eq(EventLogger.SERVER),
                  @Override
                  }
      verifyNoMoreInteractions(mockLogHelper);
import org.junit.Before;
          /*seq=*/ eq(2L),
import static org.mockito.ArgumentMatchers.eq;
      interceptedLoggingCall.get().close(status, trailers);
import static org.mockito.Mockito.verifyNoInteractions;
                },
      byte[] response = "this is a response".getBytes(US_ASCII);
import static org.mockito.Mockito.when;
                  }
    {
        eq(filterParams.headerBytes()),

                  public void close(Status status, Metadata trailers) {
          eq(SpanContext.INVALID));
    actualResponse = new AtomicReference<>();
            .build();
                  factory.create()
        /*seq=*/ eq(1L),
    when(mockFilterHelper.logRpcMethod(method.getFullMethodName(), false))

    // send response header
      verifyNoMoreInteractions(mockLogHelper);
      interceptedLoggingCall.get().sendHeaders(serverInitial);
        MethodDescriptor.<byte[], byte[]>newBuilder()
                    return method;
    reset(mockLogHelper);

  @Test
                    actualTrailers.set(trailers);
        eq("method"),
  private AtomicReference<Metadata> actualTrailers;
          eq(EventLogger.SERVER),
    when(mockFilterHelper.logRpcMethod(method.getFullMethodName(), false))
      Metadata trailers = new Metadata();
import com.google.protobuf.util.Durations;
            .setRequestMarshaller(BYTEARRAY_MARSHALLER)
import io.grpc.Attributes;

          eq("service"),
      verifyNoMoreInteractions(mockLogHelper);
            () -> {
  public void serverDeadlineLogged() {
          eq("the-authority"),
      verify(mockLogHelper).logTrailer(
    }
import org.mockito.ArgumentMatchers;
    }
 *
    capturedListener =
        any(Metadata.class),
    verifyNoMoreInteractions(mockLogHelper);
                  @Override
                  public Attributes getAttributes() {
                        .build();
    capturedListener =
    {

            .setRequestMarshaller(BYTEARRAY_MARSHALLER)
import java.nio.charset.Charset;
        .thenReturn(FilterParams.create(false, 0, 0));
      Status status = Status.INTERNAL.withDescription("trailer description");
    {
    }
      }

import io.grpc.MethodDescriptor.MethodType;
    reset(mockListener);

          eq("method"),
  }
                    return Attributes
      verify(mockListener).onCancel();
      verify(mockLogHelper).logHalfClose(
    {
package io.grpc.gcp.observability.interceptors;
            .setRequestMarshaller(BYTEARRAY_MARSHALLER)
  public void internalLoggingServerInterceptor() {
  private SocketAddress peer = new InetSocketAddress("127.0.0.1", 1234);
  }
      verify(mockLogHelper).logRpcMessage(
                  }
  private static final Charset US_ASCII = StandardCharsets.US_ASCII;
    }
                  public String getAuthority() {
            .setType(MethodType.UNKNOWN)
  }
                  interceptedLoggingCall.set(call);
  private ConfigFilterHelper mockFilterHelper;

/**
          eq("method"),
                  @Override
      byte[] request = "this is a request".getBytes(US_ASCII);
    reset(mockListener);
                  return mockListener;
          same(status),
          eq(EventLogger.SERVER),
            eq(SpanContext.INVALID));
                  }
    reset(mockListener);
          /*seq=*/ eq(4L),
 * Unless required by applicable law or agreed to in writing, software
                      .interceptCall(noopServerCall,


    {
                });
                  public void close(Status status, Metadata trailers) {
                });
import java.util.concurrent.TimeUnit;
          ArgumentMatchers.isNull(),
  private AtomicReference<Metadata> actualServerInitial;

            });
    when(mockFilterHelper.logRpcMethod(method.getFullMethodName(), false)).thenReturn(filterParams);
import static org.mockito.ArgumentMatchers.same;
          eq(EventLogger.SERVER),
      capturedListener.onMessage(request);
      interceptedLoggingCall.get().sendHeaders(new Metadata());
    Metadata clientInitial = new Metadata();
  @SuppressWarnings("unchecked")
    Duration timeout = timeoutCaptor.getValue();
          eq(SpanContext.INVALID));
import org.mockito.Mockito;
import org.junit.Test;
        eq("service"),
                        .newBuilder()
          eq(filterParams.headerBytes()),
                    actualStatus.set(status);
          eq("the-authority"),

            .setType(MethodType.UNKNOWN)
                  public String getAuthority() {
import io.grpc.NoopServerCall;


              ServerCall.Listener<byte[]> unused =
                  @Override
                  }

  // capture these manually because ServerCall can not be mocked

    reset(mockLogHelper);
    reset(mockListener);
                new NoopServerCall<byte[], byte[]>() {
          eq(filterParams.messageBytes()),
          eq("method"),
                });
  @Test
          anyString(),
          eq(EventLogger.SERVER),
          eq("service"),
import io.grpc.Metadata;
                  public MethodDescriptor<byte[], byte[]> getMethodDescriptor() {

/*
    {
            .interceptCall(
                  public void sendHeaders(Metadata headers) {
      verify(mockLogHelper).logClientHeader(
          eq(EventType.SERVER_MESSAGE),
          eq("the-authority"),
          /*seq=*/ eq(3L),
            .setResponseMarshaller(BYTEARRAY_MARSHALLER)
 * you may not use this file except in compliance with the License.
    };
                    actualStatus.set(status);
                  public void sendMessage(byte[] message) {
                (call, headers) -> {

        .run(

import io.grpc.ServerCall;
}
                  }
          same(clientInitial),
                  }
      interceptedLoggingCall.get().close(status, trailers);

        MethodDescriptor.<byte[], byte[]>newBuilder()
          eq(filterParams.headerBytes()),
          anyString(),
        .withDeadlineAfter(1, TimeUnit.SECONDS, Executors.newSingleThreadScheduledExecutor())
                  public void sendMessage(byte[] message) {
 */
                  @Override
      byte[] response = "this is a response".getBytes(US_ASCII);
                        .set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, peer)
          /*seq=*/ eq(6L),
