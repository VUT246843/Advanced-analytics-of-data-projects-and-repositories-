    verifyNoMoreInteractions(handler);
        requestMarshaller, responseMarshaller);

    ServerServiceDefinition serviceDef = ServerServiceDefinition.builder(
          }
        serviceDefinition, Arrays.asList(interceptor1, interceptor2));
            order.add("handler");
        .setType(MethodType.UNKNOWN)
  private ServerCall<String, Integer> call = new NoopServerCall<>();
      @Override
    serverMethod
  private MethodDescriptor<String, Integer> flowMethod;
      }
  @Test
        serviceDefinition, Arrays.asList(interceptor));
  @Test
            order.add("i2");
  @Test
        .setFullMethodName("basic/wrapped")
    };
  @Mock
          public ServerCall.Listener<String> startCall(
  }

    assertEquals(
    ServerMethodDefinition<String, String> serverMethod =

            super.sendMessage(message);
        return value.get();
  }
        getSoleMethod(intercepted).getServerCallHandler().startCall(call, headers));
  public void correctHandlerCalled() {

        return new Listener<Holder>() {
    ServerServiceDefinition intercepted = ServerInterceptors.intercept(
      return inputStream;
import org.junit.Before;
  private ServerCallHandler<String, Integer> anyCallHandler() {

      public Holder parse(InputStream stream) {
    flowMethod = MethodDescriptor.<String, Integer>newBuilder()
      }
        return value.get();

      @Override
  @Test
        .addMethod(flowMethod, handler).build();
import org.junit.Test;
  @Test
import static org.junit.Assert.assertTrue;

        requestFlowOrder.add("ResponseStream");
    assertSame(listener2,
    };
    final ServerCall<String, Integer> call2 = new NoopServerCall<>();
        @SuppressWarnings("unchecked") // Lot's of casting for no benefit.  Not intended use.
            .thenReturn(listener);


        .useInputStreamMessages(intercepted);
  private static class Holder {
    assertSame(listener,
        getSoleMethod(intercepted).getServerCallHandler().startCall(call, headers));
  }
    byte[] bytes = {};
    ServerInterceptor interceptor2 = new ServerInterceptor() {
  public void orderedForward() {
    @Override
      public <ReqT, RespT> Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> call,
import io.grpc.MethodDescriptor.Marshaller;
    serviceDefinition = ServerServiceDefinition.builder(
    ServerInterceptor interceptor =
import static org.mockito.Mockito.mock;
    ServerInterceptor interceptor2 = new ServerInterceptor() {
    verifyNoMoreInteractions(handler2);
        (ServerMethodDefinition<InputStream, InputStream>) intercepted2.getMethod("basic/wrapped");
        order);
        };
            order.add("i2onMessage");

import static org.mockito.Mockito.times;
  /** Set up for test. */
import static org.mockito.Mockito.verifyNoInteractions;
    final List<String> order = new ArrayList<>();
                                        final Metadata headers) {
        return null;
/*
                                                        ServerCallHandler<ReqT, RespT> next) {

              ServerCall<String, Integer> call,


      ServerServiceDefinition serviceDef) {
    };
    final Marshaller<String> requestMarshaller = new Marshaller<String>() {
          ServerCallHandler<ReqT, RespT> next) {
        };
  }
      @Override
        getSoleMethod(intercepted).getServerCallHandler().startCall(call, headers));
        new ServiceDescriptor("basic", flowMethod))
public class ServerInterceptorsTest {
 *
  }
    verifyNoMoreInteractions(handler);

    serviceDefinition = ServerServiceDefinition.builder(new ServiceDescriptor("basic", flowMethod))
        .addMethod(flowMethod2, handler2).build();
import org.junit.runner.RunWith;
        };
  public void setUp() {
}
            order.add("i1sendMessage");
          Metadata headers,
    MethodDescriptor<Holder, Holder> wrappedMethod = MethodDescriptor.<Holder, Holder>newBuilder()
  }
        return null;
   * response marshaller's parse method is called
    if (serviceDef.getMethods().size() != 1) {
    List<ServerInterceptor> interceptors = Arrays.asList();
              Metadata headers,
    ServerMethodDefinition<InputStream, InputStream> serverMethod =
  private final Metadata headers = new Metadata();

          public void onMessage(Holder message) {
    };
        ServerInterceptors.intercept(serviceDefinition, Arrays.<ServerInterceptor>asList()));
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
    assertEquals(Arrays.asList("i2", "i1", "handler"), order);
  public void distinctMarshallerForRequestAndResponse() {
    getMethod(intercepted, "basic/flow").getServerCallHandler().startCall(call, headers);
        requestFlowOrder.add("RequestStream");
  @Mock
      }
import java.util.ArrayList;
import static org.mockito.AdditionalAnswers.delegatesTo;
      public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
    final Marshaller<Holder> dummyMarshaller = new Marshaller<Holder>() {
        .setRequestMarshaller(requestMarshaller)
            order.add("i1onMessage");
    ServerCall<String, String> serverCall = new NoopServerCall<>();
            order.add("handler");
    assertThrows(NullPointerException.class,


      @Override

import io.grpc.MethodDescriptor.MethodType;
  private ServerCallHandler<String, Integer> handler;
        ServerCall<ReqT, RespT> interceptedCall = new ForwardingServerCall
          @Override
          public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
        return null;
    ServerServiceDefinition intercepted = ServerInterceptors.interceptForward(
      return next.startCall(call, headers);
        ServerCall.Listener<ReqT> originalListener = next
        .interceptCall(same(call), same(headers), anyCallHandler());
      @Override
  public void makeSureExpectedMocksUnused() {
            super.onMessage(message);
  private ServerCall.Listener<String> listener;
      }
    ServerInterceptor interceptor1 = new ServerInterceptor() {
import static org.junit.Assert.assertSame;
            handler.startCall(
      throw new AssertionError("Not exactly one method present");
import org.mockito.junit.MockitoJUnit;
            call.sendMessage(message);
        .onMessage(new ByteArrayInputStream(bytes));
          @Override
  @Test
import java.io.InputStream;

        flowMethod.toBuilder().setFullMethodName("basic/flow2").build();
        order.add("handler");

   */
import org.junit.runners.JUnit4;
  /**

        ServerCallHandler<ReqT, RespT> next) {
import org.mockito.Mock;
 *
import static org.mockito.Mockito.verify;
        };
    verify(interceptor).interceptCall(same(call), same(headers), anyCallHandler());
  private ServerServiceDefinition serviceDefinition;
          public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
package io.grpc;
        .getServerCallHandler()
    ServerInterceptor interceptor1 = new ServerInterceptor() {
      public String parse(InputStream stream) {
  }
      }
            .startCall(interceptedCall, headers);
  public void argumentsPassed() {
            super.onMessage(message);

          }
    ServerCallHandler<Holder, Holder> handler = (call, headers) -> new Listener<Holder>() {
          ServerCall<String, Integer> call,
            order.add("i2sendMessage");
 *     http://www.apache.org/licenses/LICENSE-2.0

  public void typedMarshalledMessages() {

          Metadata headers) {
import io.grpc.ServerCall.Listener;
        order.add("i1");
              ServerCall<ReqT, RespT> call,
  public void npeForNullServiceDefinition() {
  /** Final checks for all tests. */
  }
  @Mock
            .startCall(interceptedCall, headers);
          public void sendMessage(RespT message) {

    ServerServiceDefinition intercepted = ServerInterceptors.useMarshalledMessages(serviceDef,
    }
          Metadata headers,
      @Override
  private static class NoopInterceptor implements ServerInterceptor {

  @Test
          ServerCall<ReqT, RespT> call,
              ServerCallHandler<ReqT, RespT> next) {
 */
      public void onMessage(Holder message) {
    assertSame(listener,
      @Override
      }
        getSoleMethod(intercepted).getServerCallHandler().startCall(call, headers));

        return new ForwardingServerCallListener

      public Holder parse(InputStream stream) {
 * Licensed under the Apache License, Version 2.0 (the "License");
          }
    ServerCall<InputStream, InputStream> call2 = new NoopServerCall<>();
    verify(handler, times(2)).startCall(same(call), same(headers));
      @Override
      ServerServiceDefinition serviceDef, String name) {
  public void ordered() {
            ServerCallHandler<R1, R2> next) {

        .startCall(call2, headers)
        };
    };

        Arrays.asList("i2onMessage", "i1onMessage", "handler", "i1sendMessage", "i2sendMessage"),
  @SuppressWarnings("unchecked")
    verifyNoMoreInteractions(handler);
  @SuppressWarnings("unchecked")

    }
              ServerCall<ReqT, RespT> call,
  private Marshaller<Integer> responseMarshaller;
    ServerServiceDefinition serviceDef = ServerServiceDefinition.builder(
    final Marshaller<String> responseMarshaller = new Marshaller<String>() {
        .setRequestMarshaller(dummyMarshaller)


    @SuppressWarnings("unchecked")
  }
        .setType(MethodType.UNKNOWN)
    MethodDescriptor<Holder, Holder> wrappedMethod = MethodDescriptor.<Holder, Holder>newBuilder()
    Holder(InputStream inputStream) {
   * on incoming request the request marshaller's stream method is called and on response the
      public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
  }
      }
    serverMethod.getServerCallHandler().startCall(serverCall, headers).onMessage("TestMessage");
    handler = new ServerCallHandler<String, Integer>() {
        ServerCall<ReqT, RespT> interceptedCall = new ForwardingServerCall
          @Override

        };
  @Test
    return (ServerMethodDefinition<String, Integer>) serviceDef.getMethod(name);
            super.sendMessage(message);
import static org.junit.Assert.assertThrows;
  @Test
      public <ReqT, RespT> Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> call,
          }
    ServerServiceDefinition serviceDefinition = ServerServiceDefinition.builder(
import org.mockito.junit.MockitoRule;
    verify(handler2).startCall(call, headers);
  @Test

  @SuppressWarnings("unchecked")
  }
  }
 * limitations under the License.
    verify(handler).startCall(call, headers);
    public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
        .addMethod(flowMethod, handler).build();
        };
    ServerServiceDefinition serviceDef = null;
                ArgumentMatchers.<Metadata>any()))
          public void onMessage(ReqT message) {
          ServerCallHandler<ReqT, RespT> next) {
        serviceDefinition, interceptor1, interceptor2);
        return listener;
  @Test
    verifyNoMoreInteractions(interceptor, handler);
  }
import static org.mockito.ArgumentMatchers.same;
    MethodDescriptor<String, Integer> flowMethod2 =
        () -> ServerInterceptors.intercept(serviceDefinition, (List<ServerInterceptor>) null));
    ServerCallHandler<String, Integer> handler2 = mock(ServerCallHandler.class);
      @Override
        return new Holder(stream);
          }
import org.mockito.Mockito;
@RunWith(JUnit4.class)
        return new Holder(stream);
  private Marshaller<String> requestMarshaller;
          ServerCall<ReqT, RespT> call,
      public InputStream stream(Holder value) {
        new ServiceDescriptor("basic", wrappedMethod))
      };
  @Before
/** Unit tests for {@link ServerInterceptors}. */
  @Rule
          }
 *
        call.sendMessage(message);
    verify(handler).startCall(call2, headers);
        requestFlowOrder.add("handler");
                                                        Metadata headers,
        .setResponseMarshaller(responseMarshaller)
          Metadata headers,

        .addMethod(flowMethod, handler)
    final List<String> order = new ArrayList<>();

  private static ServerMethodDefinition<String, Integer> getMethod(
      }
        (ServerMethodDefinition<String, String>) intercepted.getMethod("basic/wrapped");
    assertSame(listener,
          ServerCall<ReqT, RespT> call,
    ServerServiceDefinition serviceDefinition = ServerServiceDefinition.builder(
    ServerServiceDefinition intercepted = ServerInterceptors.intercept(serviceDef, interceptor1);
        return next.startCall(call, headers);
    assertSame(listener,
import java.util.List;
        .setRequestMarshaller(marshaller)
        serviceDefinition, Arrays.<ServerInterceptor>asList(new NoopInterceptor()));
        = ServerInterceptors.intercept(serviceDefinition, Arrays.asList(interceptor));

              next.startCall((ServerCall<R1, R2>)call2, headers));
      @Override
    ServerServiceDefinition intercepted = ServerInterceptors.intercept(
        interceptor);
import static com.google.common.collect.Iterables.getOnlyElement;
                                                        ServerCallHandler<ReqT, RespT> next) {
        };
      @Override
    ServerServiceDefinition intercepted
        return new ForwardingServerCallListener
            order.add("i1");
   * Tests the ServerInterceptors#useMarshalledMessages()} with two marshallers. Makes sure that
            assertTrue(message instanceof InputStream);
    Marshaller<Holder> marshaller = new Marshaller<Holder>() {
        @Override
          ServerCallHandler<ReqT, RespT> next) {
          assertSame(listener,
            ServerCall<R1, R2> call,
          public void sendMessage(RespT message) {
        .setFullMethodName("basic/wrapped")
  @After
            return next.startCall(call, headers);
import org.junit.Rule;
            new ServiceDescriptor("basic", wrappedMethod))
        new ServiceDescriptor("basic", flowMethod))

          }

    getMethod(intercepted, "basic/flow2").getServerCallHandler().startCall(call, headers);
    ServerInterceptor interceptor2 = new ServerInterceptor() {
      @Override
  @Test
  }
        .addMethod(wrappedMethod, handler2).build();
    @SuppressWarnings("unchecked")
  public void multipleInvocationsOfHandler() {
  }

        .addMethod(flowMethod, handler).build();
    ServerInterceptor interceptor = new ServerInterceptor() {
    };
            .SimpleForwardingServerCall<ReqT, RespT>(call) {
        .addMethod(wrappedMethod, handler).build();
  }
        }
            return listener;
 * You may obtain a copy of the License at
    };
        ServerCall.Listener<ReqT> originalListener = next
    }
      }
      @Override
    };
    verifyNoInteractions(listener);
  @SuppressWarnings("unchecked")
            assertTrue(message instanceof Holder);
import org.mockito.ArgumentMatchers;
    final List<String> order = new ArrayList<>();
            .SimpleForwardingServerCallListener<ReqT>(originalListener) {
      }
          @Override
    public InputStream get() {
        order.add("i2");
import static org.mockito.Mockito.verifyNoMoreInteractions;
        .setResponseMarshaller(marshaller)
        () -> ServerInterceptors.intercept(serviceDef, interceptors));
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    verify(handler, times(2)).startCall(call, headers);
          public void onMessage(ReqT message) {

        getSoleMethod(intercepted).getServerCallHandler().startCall(call, headers));
      }
        mock(ServerInterceptor.class, delegatesTo(new NoopInterceptor()));
            return next.startCall(call, headers);
        .build();
  public void npeForNullInterceptorList() {

      public ServerCall.Listener<String> startCall(
  public void npeForNullInterceptor() {
    ServerInterceptor interceptor = new ServerInterceptor() {

      public InputStream stream(String value) {
    };
        return null;
                ArgumentMatchers.<ServerCall<String, Integer>>any(),
    verifyNoMoreInteractions(interceptor, handler);
        Metadata headers,
 * you may not use this file except in compliance with the License.
    ServerServiceDefinition intercepted = ServerInterceptors.intercept(serviceDefinition,
      }
    ServerServiceDefinition inputStreamMessageService = ServerInterceptors
    private final InputStream inputStream;
import static org.junit.Assert.assertEquals;
  }
          }

        ServerCall<ReqT, RespT> call,
        () -> ServerInterceptors.intercept(serviceDefinition, interceptors));
    ServerCallHandler<Holder, Holder> handler2 = new ServerCallHandler<Holder, Holder>() {
    verify(handler).startCall(call, headers);
 * See the License for the specific language governing permissions and
          return (ServerCall.Listener<R1>) listener2;


      public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
    handler = new ServerCallHandler<String, Integer>() {
    assertEquals(Arrays.asList("i1", "i2", "handler"), order);
 * Unless required by applicable law or agreed to in writing, software
      }
    ServerInterceptor interceptor1 = new ServerInterceptor() {
          @Override

      }
            Metadata headers,
      public InputStream stream(String value) {

      @Override
        .setType(MethodType.UNKNOWN)
        new ServiceDescriptor("basic", flowMethod, flowMethod2))
    assertSame(serviceDefinition,

              Metadata headers) {
        .intercept(inputStreamMessageService, interceptor2);
        .setResponseMarshaller(dummyMarshaller)
              ServerCallHandler<ReqT, RespT> next) {

              Metadata headers,
      public Listener<Holder> startCall(final ServerCall<Holder, Holder> call,
        assertSame(listener, next.startCall(call, headers));
      @Override
        requestFlowOrder.add("ResponseParse");
        // Calling next twice is permitted, although should only rarely be useful.
    return ArgumentMatchers.any();
    verify(interceptor, times(2))
    };
        return next.startCall(call, headers);
    }
    ServerServiceDefinition intercepted = ServerInterceptors.intercept(
  public void callNextTwice() {
            assertTrue(message instanceof Holder);
    Mockito.when(
    final List<String> requestFlowOrder = new ArrayList<>();
        .build();
  private static ServerMethodDefinition<String, Integer> getSoleMethod(
  }
      }
    assertThrows(NullPointerException.class,
 * Copyright 2014 The gRPC Authors
      }
          @Override
import org.junit.After;
    };
    verifyNoMoreInteractions(handler2);
        public <R1, R2> ServerCall.Listener<R1> interceptCall(
      public String parse(InputStream stream) {
  public void noop() {
        getSoleMethod(intercepted).getServerCallHandler().startCall(call, headers));
    verifyNoInteractions(responseMarshaller);
    List<ServerInterceptor> interceptors = Arrays.asList((ServerInterceptor) null);
      this.inputStream = inputStream;
            .SimpleForwardingServerCallListener<ReqT>(originalListener) {
    assertEquals(Arrays.asList("RequestStream",  "handler", "ResponseParse"), requestFlowOrder);
          @Override
      public InputStream stream(Holder value) {
            assertTrue(message instanceof InputStream);
  @Mock
    assertThrows(NullPointerException.class,
        .build();
                                                        Metadata headers,
    ServerServiceDefinition intercepted2 = ServerInterceptors
      @Override
import java.util.Arrays;
        .setFullMethodName("basic/flow")
        return next.startCall(call, headers);
    };
            .SimpleForwardingServerCall<ReqT, RespT>(call) {
    assertSame(listener,
  public final MockitoRule mocks = MockitoJUnit.rule();

    verifyNoInteractions(requestMarshaller);
        requestFlowOrder.add("RequestParse");
    return (ServerMethodDefinition<String, Integer>) getOnlyElement(serviceDef.getMethods());
          @Override
    final ServerCall.Listener<String> listener2 = mock(ServerCall.Listener.class);
          assertSame(call, ServerInterceptorsTest.this.call);
import java.io.ByteArrayInputStream;
