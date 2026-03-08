import io.grpc.CallOptions;
                  .setType(MethodType.UNKNOWN)
      Metadata.Key<String> keyA =

          when(mockFilterHelper.logRpcMethod(method.getFullMethodName(), true))
          public Attributes getAttributes() {
          eq("the-authority"),
    @SuppressWarnings("unchecked")
      Metadata trailers = new Metadata();
    {
import static io.grpc.gcp.observability.interceptors.LogHelperTest.BYTEARRAY_MARSHALLER;
                        @Override
                ArgumentMatchers.any()),
            AdditionalMatchers.or(ArgumentMatchers.isNull(),
          eq("method"),
      Metadata.Key<String> keyB =
              AdditionalMatchers.or(ArgumentMatchers.isNull(), anyString()),
          public Attributes getAttributes() {
            anyString(),
  @Test

              any(Metadata.class),
                  }
    Duration timeout = contextTimeoutCaptor.getValue();
 * Copyright 2022 The gRPC Authors
    // receive trailer
        factory.create()
                  @Override
          public void cancel(String message, Throwable cause) {
import static org.mockito.Mockito.verifyNoMoreInteractions;
            anyString(),
          eq("service"),
                  .build();
          eq(filterParams.headerBytes()),
            return Attributes.newBuilder().set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, peer).build();
          public void sendMessage(RequestT message) {
          }
    Deadline contextDeadline = Deadline.after(10, TimeUnit.SECONDS);
                        public <RequestT, ResponseT> ClientCall<RequestT, ResponseT> newCall(
    {
      interceptedListener.get().onHeaders(new Metadata());
            actualClientInitial.set(headers);
          public void sendMessage(RequestT message) {
          eq(filterParams.messageBytes()),
import io.grpc.Metadata;
import io.grpc.observabilitylog.v1.GrpcLogRecord;
    }
          eq(EventLogger.CLIENT),
    Duration timeout = timeoutCaptor.getValue();
            return Attributes.newBuilder().set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, peer).build();
        return "the-authority";

          eq("service"),
          }
        .run(() -> {
      halfCloseCalled.get(1, TimeUnit.MILLISECONDS);
import java.nio.charset.Charset;
    interceptedLoggingCall.start(mockListener, new Metadata());
              callOptSpanContextCaptor.capture());
import org.junit.Rule;

      assertThat(spanContext).isEqualTo(DEFAULT_CLIENT_SPAN_CONTEXT);
      @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          /*seq=*/ eq(6L),
          @Override

      SpanContext spanContext = callOptSpanContextCaptor.getValue();
            actualRequest.set(message);
            .setFullMethodName("service/method")
                CallOptions.DEFAULT,
            actualRequest.set(message);
    MethodDescriptor<byte[], byte[]> method =
  public void clientMethodOrServiceFilter_enabled() {
          eq("method"),
        };
    ClientCall.Listener<byte[]> mockListener = mock(ClientCall.Listener.class);
      }
          }
          anyString(),
import io.grpc.MethodDescriptor;

            anyLong(),
import io.grpc.MethodDescriptor.MethodType;
                        @Override
    }
    cancelCalled = SettableFuture.create();
          .logClientHeader(
    }
            AdditionalMatchers.or(ArgumentMatchers.isNull(),
            halfCloseCalled.set(null);

  private InternalLoggingChannelInterceptor.Factory factory;
          public void sendMessage(RequestT message) {
import io.opencensus.trace.TraceOptions;
  private static final SpanContext DEFAULT_CLIENT_SPAN_CONTEXT = SpanContext.INVALID;
    actualRequest = new AtomicReference<>();
      public String authority() {
    verify(mockLogHelper, times(1))
import org.mockito.junit.MockitoJUnit;
          eq("the-authority"),
            .interceptCall(method,
    when(mockFilterHelper.logRpcMethod(method.getFullMethodName(), true))
          MethodDescriptor<RequestT, ResponseT> methodDescriptor, CallOptions callOptions) {
 *
  }
import java.util.concurrent.Executors;
      verify(mockLogHelper).logRpcMessage(
            interceptedListener.set((Listener<byte[]>) responseListener);
    verify(mockLogHelper, times(1))
    @SuppressWarnings("unchecked")
      ArgumentCaptor<SpanContext> callOptSpanContextCaptor = ArgumentCaptor.forClass(
import static org.mockito.Mockito.when;
@RunWith(JUnit4.class)
    };
          .logClientHeader(
          same(response),
                      CallOptions.DEFAULT.withDeadlineAfter(5, TimeUnit.SECONDS),
    {
import com.google.common.util.concurrent.SettableFuture;
              .thenReturn(filterParams);
            halfCloseCalled.set(null);
      @Override
            .setType(MethodType.UNKNOWN)

            .setResponseMarshaller(BYTEARRAY_MARSHALLER)
            .setResponseMarshaller(BYTEARRAY_MARSHALLER)

      @Override
    reset(mockLogHelper);
        MethodDescriptor.<byte[], byte[]>newBuilder()
                      method,
 *
    reset(mockLogHelper);
          @Override
  private FilterParams filterParams;
    ArgumentCaptor<Duration> contextTimeoutCaptor = ArgumentCaptor.forClass(Duration.class);
        .thenReturn(FilterParams.create(true, 10, 10));
                          return "the-authority";
            AdditionalMatchers.or(ArgumentMatchers.isNull(), anyString()),
    reset(mockListener);

          ArgumentMatchers.isNull(),

          MethodDescriptor<RequestT, ResponseT> methodDescriptor, CallOptions callOptions) {
    mockFilterHelper = mock(ConfigFilterHelper.class);

    }

            actualClientInitial.set(headers);
      verify(mockLogHelper, times(1))
          ArgumentMatchers.isNull(),
                CallOptions.DEFAULT.withDeadlineAfter(durationSecs, TimeUnit.SECONDS),
          @Override
            return Attributes.newBuilder().set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, peer).build();
          Metadata.Key.of("b", Metadata.ASCII_STRING_MARSHALLER);
      interceptedLoggingCall.start(mockListener, clientInitial);
            cancelCalled.set(null);
      public <RequestT, ResponseT> ClientCall<RequestT, ResponseT> newCall(
    Context.current()
            anyInt(),
      }
import static org.mockito.Mockito.verifyNoInteractions;


  private AtomicReference<Metadata> actualClientInitial;

 * Unless required by applicable law or agreed to in writing, software

import io.grpc.ClientCall;
            anyInt(),
                new Channel() {
 * distributed under the License is distributed on an "AS IS" BASIS,
          public void sendMessage(RequestT message) {
            actualClientInitial.set(headers);
        .thenReturn(FilterParams.create(true, 10, 10));
import org.mockito.ArgumentCaptor;

      interceptedLoggingCall.sendMessage(request);
              callOptSpanContextCaptor.capture());
    ClientCall.Listener<byte[]> mockListener = mock(ClientCall.Listener.class);
            .setResponseMarshaller(BYTEARRAY_MARSHALLER)
            .interceptCall(method,
      interceptedLoggingCall.start(mockListener, new Metadata());
          MethodDescriptor<RequestT, ResponseT> methodDescriptor, CallOptions callOptions) {
          @Override
          }

        factory.create()
    Objects.requireNonNull(callFuture.get()).start(mockListener, new Metadata());
              anyLong(),
    verifyNoInteractions(mockLogHelper);
                        }
      Status status = Status.INTERNAL.withDescription("trailer description");
      verify(mockLogHelper).logHalfClose(
      assertSame(request, actualRequest.get());
import io.grpc.Status;
import org.mockito.junit.MockitoRule;
    Context.current()
              factory.create()
  }
          /*seq=*/ eq(2L),
            .setType(MethodType.UNKNOWN)
          @Override
    ClientCall.Listener<byte[]> mockListener = mock(ClientCall.Listener.class);
          public void cancel(String message, Throwable cause) {
          eq(EventLogger.CLIENT),

        .isAtMost(TimeUnit.MILLISECONDS.toNanos(750));
                        @Override

  public void clientMethodOrServiceFilter_disabled() {
          same(peer),
 */
          eq(EventLogger.CLIENT),
}
          eq("service"),
          eq(filterParams.headerBytes()),
      CallOptions.DEFAULT.withOption(CLIENT_TRACE_SPAN_CONTEXT_KEY, SPAN_CONTEXT);
          eq("the-authority"),
          }
          }


              anyInt(),
    reset(mockListener);
        .thenReturn(filterParams);
import org.junit.Test;
        factory.create()
import io.grpc.Deadline;
 * you may not use this file except in compliance with the License.
                    return new NoopClientCall<>();
            any(GrpcLogRecord.EventLogger.class),
    factory = new InternalLoggingChannelInterceptor.FactoryImpl(mockLogHelper, mockFilterHelper);
      verify(mockLogHelper).logRpcMessage(
      Tracestate.builder().build());

          public Attributes getAttributes() {
          @SuppressWarnings("unchecked")

/*
    }
    {
            .build();
          public void halfClose() {
                  .setFullMethodName("service/method")
          }
import java.net.SocketAddress;
        MethodDescriptor.<byte[], byte[]>newBuilder()
      @Override
    MethodDescriptor<byte[], byte[]> method =
import io.grpc.Attributes;
                  .build();
import io.grpc.Channel;
            actualRequest.set(message);
        };
import io.grpc.observabilitylog.v1.GrpcLogRecord.EventType;
          anyString(),
              ArgumentMatchers.isNull(),
            .build();
  @Rule
    reset(mockLogHelper);
  }
 * Tests for {@link InternalLoggingChannelInterceptor}.
              factory.create()
  private SettableFuture<Void> cancelCalled;
                  .interceptCall(
      public String authority() {
          @Override
          MethodDescriptor<RequestT, ResponseT> methodDescriptor, CallOptions callOptions) {
    ArgumentCaptor<Duration> timeoutCaptor = ArgumentCaptor.forClass(Duration.class);
        .thenReturn(FilterParams.create(true, 10, 10));
          anyString(),
          eq("the-authority"),
      verifyNoMoreInteractions(mockLogHelper);
          same(trailers),
    assertThat(Math.abs(TimeUnit.SECONDS.toNanos(2) - Durations.toNanos(timeout)))
            anyInt(),
  private ConfigFilterHelper mockFilterHelper;
    Deadline callOptionsDeadline = CallOptions.DEFAULT

    };
import io.grpc.gcp.observability.interceptors.ConfigFilterHelper.FilterParams;
          public void start(Listener<ResponseT> responseListener, Metadata headers) {
      public String authority() {
              AdditionalMatchers.or(ArgumentMatchers.isNull(), anyString()),
    ClientCall.Listener<byte[]> mockListener = mock(ClientCall.Listener.class);
          MethodDescriptor<RequestT, ResponseT> methodDescriptor, CallOptions callOptions) {
      @Override
          public void halfClose() {
      byte[] request = "this is a request".getBytes(US_ASCII);
    ClientCall<byte[], byte[]> interceptedLoggingCall =
            .build();
      Metadata trailers = new Metadata();
          @SuppressWarnings("unchecked")
            .build();
          anyString(),
      interceptedListener.get().onClose(status, trailers);
    };
/**
  @Before
          same(clientInitial),
  public void clientDeadlineLogged_deadlineSetViaContext() throws Exception {
        return new NoopClientCall<RequestT, ResponseT>() {

              AdditionalMatchers.or(ArgumentMatchers.isNull(), anyString()),

          callFuture.set(

                  public String authority() {
      }
    ClientCall<byte[], byte[]> interceptedLoggingCall =

      clientInitial.put(keyA, dataA);
import static org.mockito.ArgumentMatchers.same;
    Channel channel = new Channel() {
import org.junit.runners.JUnit4;
    Channel channel = new Channel() {
            any(GrpcLogRecord.EventLogger.class),
      interceptedListener.get().onClose(status, trailers);
    MethodDescriptor<byte[], byte[]> method =
    }
      verifyNoMoreInteractions(mockLogHelper);

          SpanContext.class);
            cancelCalled.set(null);
  }
          @Override
      SpanId.fromLowerBase16("de52e84d13dd232d"),
    {
          eq(EventType.SERVER_MESSAGE),
          eq("service"),
    ClientCall<byte[], byte[]> interceptedLoggingCall =
                CallOptions.DEFAULT,
    }
              .thenReturn(filterParams);
          public void halfClose() {
  }
  }
          same(serverInitial),
    reset(mockListener);
      }
    @SuppressWarnings("unchecked")
              AdditionalMatchers.or(ArgumentMatchers.isNull(),
            .setType(MethodType.UNKNOWN)
                  .setResponseMarshaller(BYTEARRAY_MARSHALLER)
        return new NoopClientCall<RequestT, ResponseT>() {
  @Test
            any(Metadata.class),
                CALL_OPTIONS_WITH_SPAN_CONTEXT,
        return new NoopClientCall<RequestT, ResponseT>() {
                      CallOptions callOptions) {
      byte[] request = "this is a request".getBytes(US_ASCII);
    reset(mockListener);
                        public <RequestT, ResponseT> ClientCall<RequestT, ResponseT> newCall(
import io.opencensus.trace.Tracestate;
            interceptedListener.set((Listener<byte[]>) responseListener);
    reset(mockListener);
  }
          /*seq=*/ eq(7L),

            AdditionalMatchers.or(ArgumentMatchers.isNull(), anyString()),
                CallOptions.DEFAULT,
import io.grpc.observabilitylog.v1.GrpcLogRecord.EventLogger;
          }
    filterParams = FilterParams.create(true, 0, 0);
          }
      public <RequestT, ResponseT> ClientCall<RequestT, ResponseT> newCall(
            AdditionalMatchers.or(ArgumentMatchers.isNull(), anyString()),
      }
          }
                channel);
        };
          eq(DEFAULT_CLIENT_SPAN_CONTEXT));
          @Override
              any(Metadata.class),
  }
            .interceptCall(method,
              ArgumentMatchers.isNull(),
          @Override
    {
          @SuppressWarnings("unchecked")



        });
          same(status),
import static org.mockito.ArgumentMatchers.any;
    // client half close
        return new NoopClientCall<RequestT, ResponseT>() {

      interceptedListener.get().onMessage(response);
            any(Metadata.class),
            .setRequestMarshaller(BYTEARRAY_MARSHALLER)
    interceptedLoggingCall.start(mockListener, new Metadata());
      @Override
    when(mockFilterHelper.logRpcMethod(method.getFullMethodName(), true))
          eq("the-authority"),
      }
  public void clientDeadlineLogged_deadlineSetViaContextAndCallOptions() throws Exception {
              any(GrpcLogRecord.EventLogger.class),
            .setFullMethodName("service/method")
    ClientCall.Listener<byte[]> mockListener = mock(ClientCall.Listener.class);
          eq(EventLogger.CLIENT),
        factory.create()
 * limitations under the License.
      @Override
    MethodDescriptor<byte[], byte[]> method =
          anyString(),
    interceptedListener = new AtomicReference<>();
 */
                        }
    Channel channel = new Channel() {
                      new Channel() {
          @Override
          Metadata.Key.of("a", Metadata.ASCII_STRING_MARSHALLER);

          public void start(Listener<ResponseT> responseListener, Metadata headers) {
      verifyNoMoreInteractions(mockLogHelper);
    Channel channel = new Channel() {
    ClientCall<byte[], byte[]> interceptedLoggingCall =

    }
      public String authority() {
            AdditionalMatchers.or(ArgumentMatchers.isNull(), anyString()),
                  .interceptCall(
    int durationSecs = 5;
      }
            any(Metadata.class),

    }
            .build();
        MethodDescriptor.<byte[], byte[]>newBuilder()
            cancelCalled.set(null);
            anyLong(),

    // receive response header
    Duration timeout = callOptTimeoutCaptor.getValue();
      TraceOptions.builder().setIsSampled(true).build(),

      }

import static org.mockito.Mockito.reset;
      verifyNoMoreInteractions(mockLogHelper);
                      new Channel() {
    ClientCall<byte[], byte[]> interceptedLoggingCall =
            halfCloseCalled.set(null);
      interceptedLoggingCall.halfClose();
import com.google.protobuf.util.Durations;
            cancelCalled.set(null);
        .withDeadline(
  private static final SpanContext SPAN_CONTEXT = SpanContext.create(

    final SettableFuture<ClientCall<byte[], byte[]>> callFuture = SettableFuture.create();
          any(SpanContext.class));
            .setRequestMarshaller(BYTEARRAY_MARSHALLER)
import static org.mockito.Mockito.times;
  @Test
            .interceptCall(
            AdditionalMatchers.or(ArgumentMatchers.isNull(), anyString()),
      Status status = Status.INTERNAL.withDescription("trailer description");
                          return new NoopClientCall<>();

    when(mockFilterHelper.logRpcMethod(method.getFullMethodName(), true))
      interceptedLoggingCall.sendMessage(request);
              AdditionalMatchers.or(ArgumentMatchers.isNull(), anyString()),
                  ArgumentMatchers.any()),
            halfCloseCalled.set(null);
import static org.junit.Assert.assertSame;
    ClientCall.Listener<byte[]> mockListener = mock(ClientCall.Listener.class);

              anyString(),
          /*seq=*/ eq(3L),
          }

                  @Override
      @Override
                            CallOptions callOptions) {
  public void setup() throws Exception {
            any(SpanContext.class));
            .interceptCall(method,
          anyString(),

  private SettableFuture<Void> halfCloseCalled;
  public void clientSpanContextLogged_contextNotSetViaCallOption() {
      interceptedLoggingCall.start(mockListener, new Metadata());
          @Override

          }
          public void cancel(String message, Throwable cause) {
import com.google.protobuf.Duration;
      ArgumentCaptor<SpanContext> callOptSpanContextCaptor = ArgumentCaptor.forClass(
            .setType(MethodType.UNKNOWN)
        };
          @Override
            any(GrpcLogRecord.EventLogger.class),
          when(mockFilterHelper.logRpcMethod(method.getFullMethodName(), true))
      verifyNoMoreInteractions(mockLogHelper);
            any(SpanContext.class));
          @Override
          }
                            CallOptions callOptions) {
    ClientCall.Listener<byte[]> mockListener = mock(ClientCall.Listener.class);
          }
              anyString(),
    assertThat(Math.abs(TimeUnit.SECONDS.toNanos(durationSecs) - Durations.toNanos(timeout)))
                            MethodDescriptor<RequestT, ResponseT> methodDescriptor,
                  .setType(MethodType.UNKNOWN)
      @Override
      verify(mockListener).onHeaders(same(serverInitial));
  private static final Charset US_ASCII = StandardCharsets.US_ASCII;
    ClientCall.Listener<byte[]> mockListener = mock(ClientCall.Listener.class);
      String dataA = "aaaaaaaaa";
import java.util.Objects;

import io.grpc.Context;
        .withDeadlineAfter(15, TimeUnit.SECONDS).getDeadline();

    Channel channel = new Channel() {
                        }
          SpanContext.class);
        MethodDescriptor.<byte[], byte[]>newBuilder()
    ArgumentCaptor<Duration> callOptTimeoutCaptor = ArgumentCaptor.forClass(Duration.class);
        MethodDescriptor.<byte[], byte[]>newBuilder()
    ClientCall<byte[], byte[]> interceptedLoggingCall =
            .setResponseMarshaller(BYTEARRAY_MARSHALLER)


            AdditionalMatchers.or(ArgumentMatchers.isNull(),
          }
          public void sendMessage(RequestT message) {
        .logClientHeader(
              any(GrpcLogRecord.EventLogger.class),
    halfCloseCalled = SettableFuture.create();
          eq("method"),
      String dataB = "bbbbbbbbb";
                channel);
import static org.mockito.ArgumentMatchers.anyString;
      interceptedLoggingCall.start(mockListener, new Metadata());


          eq(EventLogger.CLIENT),
 *
      @Override
          /*seq=*/ eq(5L),
      cancelCalled.get(1, TimeUnit.MILLISECONDS);
          eq("service"),
    MethodDescriptor<byte[], byte[]> method =
      interceptedLoggingCall.cancel(null, null);
          @Override
    when(mockFilterHelper.logRpcMethod(method.getFullMethodName(), true))
            anyLong(),
  private AtomicReference<Object> actualRequest;
          @Override
          @Override
import static org.mockito.ArgumentMatchers.eq;

          public void start(Listener<ResponseT> responseListener, Metadata headers) {
                  .setResponseMarshaller(BYTEARRAY_MARSHALLER)
      public String authority() {
          public void halfClose() {
                  public <RequestT, ResponseT> ClientCall<RequestT, ResponseT> newCall(
    };
            AdditionalMatchers.or(ArgumentMatchers.isNull(), anyString()),
          }
import java.util.concurrent.TimeUnit;
          public void start(Listener<ResponseT> responseListener, Metadata headers) {
import java.net.InetSocketAddress;
    verify(mockLogHelper, times(1))
  @Test
            cancelCalled.set(null);
          public void halfClose() {
      public <RequestT, ResponseT> ClientCall<RequestT, ResponseT> newCall(
                CallOptions.DEFAULT,
    reset(mockLogHelper);
          any(SpanContext.class));
    {

                            MethodDescriptor<RequestT, ResponseT> methodDescriptor,
          }
          eq("method"),
  public void clientSpanContextLogged_contextSetViaCallOption() {
                  }
        .isAtMost(TimeUnit.MILLISECONDS.toNanos(750));
          public void cancel(String message, Throwable cause) {
import java.nio.charset.StandardCharsets;
            .setFullMethodName("service/method")
    mockLogHelper = mock(LogHelper.class);
        .run(() -> {
    when(mockFilterHelper.logRpcMethod(method.getFullMethodName(), true))
          }
    actualClientInitial = new AtomicReference<>();
              MethodDescriptor.<byte[], byte[]>newBuilder()
                      }));
            return Attributes.newBuilder().set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, peer).build();
        MethodDescriptor.<byte[], byte[]>newBuilder()
            .setRequestMarshaller(BYTEARRAY_MARSHALLER)

import org.junit.Before;
    reset(mockLogHelper);
        factory.create()
                  .setRequestMarshaller(BYTEARRAY_MARSHALLER)

    // send request message

                ArgumentMatchers.any()),
                      method,
    Objects.requireNonNull(callFuture.get()).start(mockListener, new Metadata());
    reset(mockLogHelper);
        .thenReturn(FilterParams.create(false, 0, 0));
              anyInt(),
    {
            interceptedListener.set((Listener<byte[]>) responseListener);
        return new NoopClientCall<RequestT, ResponseT>() {
  public final MockitoRule mockito = MockitoJUnit.rule();

                  .setFullMethodName("service/method")
import io.grpc.NoopClientCall;
                ArgumentMatchers.any()),
        return "the-authority";
        .logClientHeader(
      verify(mockLogHelper, times(1))
          eq(filterParams.headerBytes()),
                channel);
            .interceptCall(method,
            Executors.newSingleThreadScheduledExecutor())
                channel);
        .logClientHeader(
          eq("service"),
            AdditionalMatchers.or(ArgumentMatchers.isNull(), anyString()),
    @SuppressWarnings("unchecked")
package io.grpc.gcp.observability.interceptors;
          @SuppressWarnings("unchecked")
                          return "the-authority";
          public Attributes getAttributes() {
            .setFullMethodName("service/method")
              AdditionalMatchers.or(ArgumentMatchers.isNull(),

      verify(mockLogHelper).logCancel(
 * Licensed under the Apache License, Version 2.0 (the "License");
    };
            .setResponseMarshaller(BYTEARRAY_MARSHALLER)
          public Attributes getAttributes() {
                      CallOptions.DEFAULT.withDeadlineAfter(15, TimeUnit.SECONDS),
 * See the License for the specific language governing permissions and
            .setType(MethodType.UNKNOWN)
          @Override
    @SuppressWarnings("unchecked")

          }
  private LogHelper mockLogHelper;
    final SettableFuture<ClientCall<byte[], byte[]>> callFuture = SettableFuture.create();
                  .setRequestMarshaller(BYTEARRAY_MARSHALLER)
import static org.mockito.Mockito.mock;
          eq(EventLogger.CLIENT),
        .isSameInstanceAs(contextDeadline);
          @Override
                });
                        }
import static org.mockito.Mockito.verify;
          @Override
          }
          MethodDescriptor<byte[], byte[]> method =
  private AtomicReference<ClientCall.Listener<byte[]>> interceptedListener;

            .setRequestMarshaller(BYTEARRAY_MARSHALLER)

        };
      public <RequestT, ResponseT> ClientCall<RequestT, ResponseT> newCall(
            .setFullMethodName("service/method")
        });
          @Override
  @SuppressWarnings("AddressSelection") // It will only be one address
          eq(EventType.CLIENT_MESSAGE),
import static io.grpc.census.internal.ObservabilityCensusConstants.CLIENT_TRACE_SPAN_CONTEXT_KEY;
          callFuture.set(
          same(peer),
      verify(mockLogHelper).logClientHeader(
          @Override
import org.mockito.ArgumentMatchers;
    assertThat(Math.abs(TimeUnit.SECONDS.toNanos(10) - Durations.toNanos(timeout)))
      verify(mockLogHelper).logServerHeader(
          any(SpanContext.class));

      interceptedListener.get().onHeaders(serverInitial);
          @Override
            return Attributes.newBuilder().set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, peer).build();
              anyLong(),
          @Override
            any(SpanContext.class));
          }
 * You may obtain a copy of the License at
        factory.create()
                method,
            interceptedListener.set((Listener<byte[]>) responseListener);
          anyString(),
import static com.google.common.truth.Truth.assertThat;

import org.mockito.AdditionalMatchers;
          same(request),
          @Override
            actualClientInitial.set(headers);
public class InternalLoggingChannelInterceptorTest {

          /*seq=*/ eq(1L),
            .setResponseMarshaller(BYTEARRAY_MARSHALLER)
import java.util.concurrent.atomic.AtomicReference;
            actualClientInitial.set(headers);
          eq("the-authority"),
  @Test

      verify(mockListener).onMessage(same(response));
            .setFullMethodName("service/method")
          eq("method"),
            contextDeadline, Executors.newSingleThreadScheduledExecutor())
      Metadata serverInitial = new Metadata();
  }

            actualRequest.set(message);
          any(SpanContext.class));
              AdditionalMatchers.or(ArgumentMatchers.isNull(), anyString()),
  @Test

            AdditionalMatchers.or(ArgumentMatchers.isNull(), anyString()),
            .setRequestMarshaller(BYTEARRAY_MARSHALLER)

                        public String authority() {
  private static final CallOptions CALL_OPTIONS_WITH_SPAN_CONTEXT =
        return "the-authority";
        return "the-authority";
  @SuppressWarnings("unchecked")

    // send request header
          any(SpanContext.class));
  private SocketAddress peer = new InetSocketAddress("127.0.0.1", 1234);
          }
          @SuppressWarnings("unchecked")
            contextTimeoutCaptor.capture(),
            halfCloseCalled.set(null);
                      MethodDescriptor<RequestT, ResponseT> methodDescriptor,
            .setRequestMarshaller(BYTEARRAY_MARSHALLER)
              MethodDescriptor.<byte[], byte[]>newBuilder()
          eq("the-authority"),
import io.opencensus.trace.TraceId;
    }
    // cancel
      interceptedListener.get().onMessage(response);
          @Override

      verify(mockLogHelper).logTrailer(
  @Test
import io.opencensus.trace.SpanContext;
    {
      TraceId.fromLowerBase16("4c6af40c499951eb7de2777ba1e4fefa"),
          eq("method"),
                          return new NoopClientCall<>();

            Deadline.after(2, TimeUnit.SECONDS),
            actualRequest.set(message);
                  ArgumentMatchers.any()),
      assertThat(spanContext).isEqualTo(SPAN_CONTEXT);
        .isAtMost(TimeUnit.MILLISECONDS.toNanos(750));
                        public String authority() {
          any(SpanContext.class));

      interceptedLoggingCall.halfClose();
  public void clientDeadLineLogged_deadlineSetViaCallOption() {
      }
            timeoutCaptor.capture(),
          eq(filterParams.messageBytes()),
                    return "the-authority";

 *     http://www.apache.org/licenses/LICENSE-2.0
    reset(mockListener);
                      }));
      public <RequestT, ResponseT> ClientCall<RequestT, ResponseT> newCall(
            AdditionalMatchers.or(ArgumentMatchers.isNull(), anyString()),
          }
    {
    // receive response message
            .build();
          /*seq=*/ eq(4L),


              AdditionalMatchers.or(ArgumentMatchers.isNull(), anyString()),
            anyString(),
          }
    MethodDescriptor<byte[], byte[]> method =
import static org.mockito.ArgumentMatchers.anyInt;
import org.mockito.Mockito;
          MethodDescriptor<byte[], byte[]> method =
          eq("service"),
      interceptedLoggingCall.cancel(null, null);
  @Test

            .setType(MethodType.UNKNOWN)
          eq(EventLogger.CLIENT),
        return "the-authority";
    @SuppressWarnings("unchecked")
      byte[] response = "this is a response".getBytes(US_ASCII);
                        @Override
    @SuppressWarnings("unchecked")
          public void start(Listener<ResponseT> responseListener, Metadata headers) {
            callOptTimeoutCaptor.capture(),
      assertThat(Mockito.mockingDetails(mockLogHelper).getInvocations().size()).isEqualTo(7);
    when(mockFilterHelper.logRpcMethod(method.getFullMethodName(), true))
import static org.mockito.ArgumentMatchers.anyLong;
  public void internalLoggingChannelInterceptor() throws Exception {
import org.junit.runner.RunWith;
        .thenReturn(filterParams);
            interceptedListener.set((Listener<byte[]>) responseListener);
      Metadata clientInitial = new Metadata();
import io.opencensus.trace.SpanId;
                channel);
      }
          }
      assertSame(clientInitial, actualClientInitial.get());

      byte[] response = "this is a response".getBytes(US_ASCII);
      verifyNoMoreInteractions(mockLogHelper);
    assertThat(LogHelper.min(contextDeadline, callOptionsDeadline))
          public void cancel(String message, Throwable cause) {
import io.grpc.Grpc;
        .withDeadline(
      verify(mockListener).onClose(same(status), same(trailers));
          eq("method"),
      SpanContext spanContext = callOptSpanContextCaptor.getValue();
      clientInitial.put(keyB, dataB);
