                serverCall.set(call);
      public MethodDescriptor<ReqT, RespT> getMethodDescriptor() {
      @Override
      }
    assertEquals(
        @Override
@RunWith(JUnit4.class)
                  try {
        throw new UnsupportedOperationException();
      public String authority() {
      };
    assertThat(observedResponse).isEmpty();
        String fullMethodName, CallOptions callOptions) {


        ServerMethodDefinition.create(
    }
          @Override
            byte[] bytes = ByteStreams.toByteArray((InputStream) message);
    assertThat(binlogResp).hasSize(1);
import io.grpc.ClientCall;
        @Override
import io.grpc.ServerCallHandler;
    @Override
        final MethodDescriptor<ReqT, RespT> method,
  }
  private final class TestBinaryLogServerInterceptor implements ServerInterceptor {
import io.grpc.MethodDescriptor;
    List<Object> serializedResp = new ArrayList<>();
import com.google.common.io.ByteStreams;
          .newBuilder(reqMarshaller, respMarshaller)
      implements MethodDescriptor.Marshaller<T> {
                    super.onMessage(dup);
    assertThat(binlogResp).hasSize(1);
        expectedResponse,
      new InvocationCountMarshaller<Integer>() {
    // The request as seen by the user supplied server code
      }
            ByteArrayInputStream input = new ByteArrayInputStream(bytes);
    onClientMessageHelper(listener.get(), IntegerMarshaller.INSTANCE.stream(expectedResponse));
      public <RequestT, ResponseT> ClientCall<RequestT, ResponseT> newCall(
import io.grpc.CallOptions;
    assertSame(BinaryLogProvider.BYTEARRAY_MARSHALLER, wMethod.getResponseMarshaller());
          BinaryLogProvider.BYTEARRAY_MARSHALLER,
    Channel channel = new Channel() {

                  ServerCall<String, Integer> call, Metadata headers) {
    assertEquals(1, respMarshaller.streamInvocations);
        expectedResponse,
    public static final StringMarshaller INSTANCE = new StringMarshaller();
    assertEquals(
            });
    assertEquals(0, respMarshaller.parseInvocations);
        return new NoopClientCall<RequestT, ResponseT>() {
    assertThat(serializedReq).hasSize(1);
        }

    @Override
        }
    clientCall.sendMessage(expectedRequest);


  }
      assertSame(BinaryLogProvider.BYTEARRAY_MARSHALLER, method.getRequestMarshaller());
  private final InvocationCountMarshaller<String> reqMarshaller =
  private final MethodDescriptor<String, Integer> method =
            super.onMessage(dup);
    listener.onMessage(request);
      };
        ServerCallHandler<ReqT, RespT> next) {
  }
    assertEquals(1, reqMarshaller.streamInvocations);
import static com.google.common.truth.Truth.assertThat;
    }
      assertSame(BinaryLogProvider.BYTEARRAY_MARSHALLER, method.getResponseMarshaller());
    assertEquals(method.isSampledToLocalTracing(), wMethod.isSampledToLocalTracing());

          }
      }
import io.grpc.ForwardingServerCall.SimpleForwardingServerCall;
    // it is unacceptably expensive for the binlog to double parse every logged message
            new ServerCallHandler<String, Integer>() {
                    binlogResp.add(bytes);
    }
          assertTrue(message instanceof InputStream);
      return new TestBinaryLogServerInterceptor();
    }
        Marshaller<Integer> delegate() {
    public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
        @Override
    String expectedRequest = "hello world";
        public void start(ClientCall.Listener<RespT> responseListener, Metadata headers) {
          try {
          .setType(MethodType.UNARY)
import java.util.List;
/** Unit tests for {@link BinaryLogProvider}. */
    @Override
            method,
  @Test
  private final class TestBinaryLogClientInterceptor implements ClientInterceptor {
    final List<String> observedRequest = new ArrayList<>();
        serializedResp.add(message);
    assertThat(binlogReq).isEmpty();
      final ServerMethodDefinition<ReqT, RespT> methodDef,
            super.sendMessage(dup);
    public String parse(InputStream stream) {
    assertThat(binlogReq).hasSize(1);
import java.util.concurrent.atomic.AtomicReference;

          public void onMessage(Integer message) {
import io.grpc.NoopServerCall;
import io.grpc.ServerInterceptor;
        Marshaller<String> delegate() {
    assertThat(binlogResp).isEmpty();
        },

 * Copyright 2017 The gRPC Authors
    validateWrappedMethod(methodRef.get());
        };
    // it is unacceptably expensive for the binlog to double parse every logged message
    }
    assertSame(BinaryLogProvider.BYTEARRAY_MARSHALLER, wMethod.getRequestMarshaller());
public class BinaryLogProviderTest {
              @Override
    assertEquals(expectedResponse, (int) observedResponse.get(0));
      }

      }
    assertEquals(0, reqMarshaller.parseInvocations);

            ReqT dup = call.getMethodDescriptor().parseRequest(input);
import io.grpc.ClientInterceptor;
      @Override
      return new TestBinaryLogClientInterceptor();
import static org.junit.Assert.assertTrue;
          }
        expectedRequest,
    };
    assertEquals(0, respMarshaller.parseInvocations);
  }
  private abstract static class InvocationCountMarshaller<T>
    assertEquals(expectedResponse,
    }
                @Override
      };
 * limitations under the License.
  }
    final List<byte[]> serializedReq = new ArrayList<>();
    onServerMessageHelper(wListener, StringMarshaller.INSTANCE.stream(expectedRequest));
 * distributed under the License is distributed on an "AS IS" BASIS,
        }
      assertSame(
  private void validateWrappedMethod(MethodDescriptor<?, ?> wMethod) {
            byte[] bytes = (byte[]) message;
    ServerCall.Listener<?> wListener = startServerCallHelper(wDef, serializedResp);
    assertEquals(0, reqMarshaller.streamInvocations);
            binlogResp.add(bytes);
    @Override
  }
                    byte[] bytes = ByteStreams.toByteArray((InputStream) message);
          call.getMethodDescriptor().getResponseMarshaller());
    public Integer parse(InputStream stream) {
    Channel wChannel = binlogProvider.wrapChannel(channel);
    ServerMethodDefinition<?, ?> wDef = binlogProvider.wrapMethodDefinition(methodDef);
              }
        @Override
import io.grpc.Metadata;
 *
  private static <ReqT, RespT> ServerCall.Listener<ReqT> startServerCallHelper(

import java.util.ArrayList;
    ClientCall<String, Integer> unusedClientCall = wChannel.newCall(method, CallOptions.DEFAULT);
          }
    int expectedResponse = 12345;
              public ServerCall.Listener<String> startCall(
                };
        final ServerCall<ReqT, RespT> call,
  @SuppressWarnings({"rawtypes", "unchecked"})
            method,
                  public void onMessage(String message) {
        new Metadata());
    assertThat(binlogResp).isEmpty();
    assertEquals(0, reqMarshaller.parseInvocations);
    assertEquals(
            RespT dup = call.getMethodDescriptor().parseResponse(input);
        return new NoopClientCall<>();
                  ServerCall<String, Integer> call, Metadata headers) {
          @Override
        }
                return new ServerCall.Listener<String>() {
 * Licensed under the Apache License, Version 2.0 (the "License");
    assertThat(binlogReq).isEmpty();


          .setFullMethodName("myservice/mymethod")
    ClientCall<String, Integer> clientCall = wChannel.newCall(method, CallOptions.DEFAULT);
 *     http://www.apache.org/licenses/LICENSE-2.0
                }
            ByteArrayInputStream input = new ByteArrayInputStream(bytes);
          public void start(ClientCall.Listener<ResponseT> responseListener, Metadata headers) {
import java.io.IOException;

import io.grpc.MethodDescriptor.Marshaller;
    ServerMethodDefinition<String, Integer> methodDef =
import io.grpc.ForwardingClientCall.SimpleForwardingClientCall;
    public static final IntegerMarshaller INSTANCE = new IntegerMarshaller();
  private final BinaryLogProvider binlogProvider = new BinaryLogProvider() {
                public void onMessage(RespT message) {
      new InvocationCountMarshaller<String>() {

          .setSchemaDescriptor(new Object())
        StringMarshaller.INSTANCE.parse(new ByteArrayInputStream(serializedReq.get(0))));
    final AtomicReference<ClientCall.Listener<?>> listener =
    listener.onMessage(request);
    assertEquals(expectedRequest, observedRequest.get(0));

            binlogReq.add(bytes);
        (int) method.parseResponse(new ByteArrayInputStream((byte[]) serializedResp.get(0))));
/*
    public InputStream stream(T value) {
    ServerMethodDefinition<?, ?> wMethodDef = binlogProvider.wrapMethodDefinition(methodDef);
          .setSampledToLocalTracing(true)
            });

    // it is unacceptably expensive for the binlog to double parse every logged message
  @SuppressWarnings({"rawtypes", "unchecked"})
      public void sendMessage(RespT message) {
    public ClientInterceptor getClientInterceptor(
    // it is unacceptably expensive for the binlog to double parse every logged message
    assertThat(binlogReq).hasSize(1);
                  assertTrue(message instanceof InputStream);
    }
  @Test
        return methodDef.getMethodDescriptor();
    assertEquals(

            super.sendMessage(dup);
            throw new RuntimeException(e);
        new NoopClientCall.NoopClientCallListener<Integer>() {
package io.grpc.protobuf.services;
        @Override
        StringMarshaller.INSTANCE.parse(new ByteArrayInputStream(binlogReq.get(0))));
 * See the License for the specific language governing permissions and
      parseInvocations++;

    public T parse(InputStream stream) {
    assertThat(serializedReq).isEmpty();
        methodRef.set(method);
        Metadata headers,
          return StringMarshaller.INSTANCE;
    assertThat(observedRequest).hasSize(1);
              }
        throw new UnsupportedOperationException();
 *
      return delegate().parse(stream);
      public String authority() {
 */
  private static class IntegerMarshaller implements MethodDescriptor.Marshaller<Integer> {
        }
    public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
    @Override
          public void sendMessage(RequestT message) {
import io.grpc.NoopClientCall;
    }
    assertThat(observedResponse).hasSize(1);
      } catch (IOException ex) {
 * you may not use this file except in compliance with the License.
        throw new RuntimeException(ex);
    assertEquals(method.getFullMethodName(), wMethod.getFullMethodName());
import io.grpc.ServerMethodDefinition;
import org.junit.Test;
    };
                    RespT dup = method.parseResponse(input);
  private final List<byte[]> binlogResp = new ArrayList<>();
import static org.junit.Assert.assertEquals;
    assertEquals(0, reqMarshaller.streamInvocations);
    ServerCall<ReqT, RespT> serverCall = new NoopServerCall<ReqT, RespT>() {
import static java.nio.charset.StandardCharsets.UTF_8;
  private static void onClientMessageHelper(ClientCall.Listener listener, Object request) {
          super.start(
        new AtomicReference<>();
              @Override
  public void wrapChannel_methodDescriptor() throws Exception {
              headers);
    Channel wChannel = binlogProvider.wrapChannel(channel);
    @Override
  }
          .build();
import org.junit.runners.JUnit4;
            serializedReq.add((byte[]) message);
      }
  }
    @Override
 *
              public ServerCall.Listener<String> startCall(
        }
          MethodDescriptor<RequestT, ResponseT> method, CallOptions callOptions) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertThat(serializedResp).isEmpty();
      };
              new SimpleForwardingClientCallListener<RespT>(responseListener) {
import io.grpc.ServerCall;
  private final List<byte[]> binlogReq = new ArrayList<>();
    final List<Integer> observedResponse = new ArrayList<>();
  @Test
      final List<Object> serializedResp) {
  @Test
              },
        @Override
            new ServerCallHandler<String, Integer>() {
      @Override
        ServerMethodDefinition.create(
          BinaryLogProvider.BYTEARRAY_MARSHALLER,
            observedResponse.add(message);
      }
        return new String(ByteStreams.toByteArray(stream), UTF_8);
        StringMarshaller.INSTANCE.parse(new ByteArrayInputStream(binlogReq.get(0))));
    abstract MethodDescriptor.Marshaller<T> delegate();
    assertEquals(method.isSafe(), wMethod.isSafe());
    clientCall.start(
    serverCall.get().sendMessage(expectedResponse);

    public ServerInterceptor getServerInterceptor(String fullMethodName) {
    return methodDef.getServerCallHandler().startCall(serverCall, new Metadata());

  }
    final AtomicReference<MethodDescriptor<?, ?>> methodRef =
      MethodDescriptor
}
            ReqT dup = method.parseRequest(input);

  public void wrapMethodDefinition_handler() throws Exception {
 * Unless required by applicable law or agreed to in writing, software
      return delegate().stream(value);
  }
      public <RequestT, ResponseT> ClientCall<RequestT, ResponseT> newCall(
            byte[] bytes = (byte[]) message;
        new AtomicReference<>();
  private final InvocationCountMarshaller<Integer> respMarshaller =
        expectedRequest,
      @Override
                    observedRequest.add(message);
        Channel next) {
      return new SimpleForwardingServerCallListener<ReqT>(oListener) {
      return StringMarshaller.INSTANCE.stream(value.toString());
                  }
      try {
        CallOptions callOptions,

    assertEquals(
            listener.set(responseListener);
      assertSame(
    assertEquals(0, respMarshaller.streamInvocations);
          .setSafe(true)
          MethodDescriptor<RequestT, ResponseT> methodDescriptor, CallOptions callOptions) {
    @Override
import org.junit.runner.RunWith;
import java.io.InputStream;
      return new ByteArrayInputStream(value.getBytes(UTF_8));
import io.grpc.MethodDescriptor.MethodType;
      ServerCall<ReqT, RespT> wCall = new SimpleForwardingServerCall<ReqT, RespT>(call) {
    };
                    ByteArrayInputStream input = new ByteArrayInputStream(bytes);
    private int parseInvocations = 0;
                  }
      };
    public InputStream stream(Integer value) {
    validateWrappedMethod(wMethodDef.getMethodDescriptor());
  }
    assertEquals(1, respMarshaller.parseInvocations);
    String expectedRequest = "hello world";
    public InputStream stream(String value) {


  private static class StringMarshaller implements MethodDescriptor.Marshaller<String> {
      return new SimpleForwardingClientCall<ReqT, RespT>(next.newCall(method, callOptions)) {
            binlogReq.add(bytes);

          } catch (IOException e) {
    private int streamInvocations = 0;
  }
    ServerMethodDefinition<String, Integer> methodDef =
                  } catch (IOException e) {
      @Override
          }

    }

            ByteArrayInputStream input = new ByteArrayInputStream(bytes);
    assertEquals(method.getType(), wMethod.getType());
        (int) IntegerMarshaller.INSTANCE.parse(new ByteArrayInputStream(binlogResp.get(0))));
        public void sendMessage(ReqT message) {

          call.getMethodDescriptor().getRequestMarshaller());
    int expectedResponse = 12345;
    assertEquals(method.isIdempotent(), wMethod.isIdempotent());
import io.grpc.ForwardingClientCallListener.SimpleForwardingClientCallListener;
          .setIdempotent(true)
  private static void onServerMessageHelper(ServerCall.Listener listener, Object request) {
 * You may obtain a copy of the License at
    @Override
import java.io.ByteArrayInputStream;
        public void onMessage(ReqT message) {
  public void wrapMethodDefinition_methodDescriptor() throws Exception {
import static org.junit.Assert.assertSame;
import io.grpc.Channel;
          @Override
  public void wrapChannel_handler() throws Exception {
      streamInvocations++;
  }
        (int) IntegerMarshaller.INSTANCE.parse(new ByteArrayInputStream(binlogResp.get(0))));
    Channel channel = new Channel() {

      return Integer.valueOf(StringMarshaller.INSTANCE.parse(stream));
      @Override
    @Override
    assertEquals(0, respMarshaller.streamInvocations);
    assertEquals(method.getSchemaDescriptor(), wMethod.getSchemaDescriptor());
    final AtomicReference<ServerCall<String, Integer>> serverCall =

        expectedRequest,
      final ServerCall.Listener<ReqT> oListener = next.startCall(wCall, headers);
import io.grpc.ForwardingServerCallListener.SimpleForwardingServerCallListener;
    assertEquals(1, reqMarshaller.parseInvocations);
  };
        public void sendMessage(RespT message) {
          return IntegerMarshaller.INSTANCE;
    assertThat(serializedResp).hasSize(1);
                    throw new RuntimeException(e);
                  @Override
        new AtomicReference<>();
    assertThat(observedRequest).isEmpty();
    }

                throw new UnsupportedOperationException();


