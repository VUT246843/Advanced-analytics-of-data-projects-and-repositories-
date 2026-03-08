

    final Status status = Status.INTERNAL.withDescription("Unique status");
            .build())
    listener.get().onMessage("message");
      }
        .addService(ServerServiceDefinition.builder("some")
            latch.countDown();
    Metadata trailers = new Metadata();
                  requestStream.onCompleted();
            }
                  public void onCompleted() {
      };
    Integer req = 2;
        .addMethod(BIDI_STREAMING_METHOD, ServerCalls.asyncBidiStreamingCall(
          @Override
      fail("Should fail");

    when(mockChannel.newCall(
    NoopClientCall<Integer, String> call = new NoopClientCall<Integer, String>() {
    NoopClientCall<Integer, String> call = new NoopClientCall<Integer, String>() {
      public void start(io.grpc.ClientCall.Listener<Integer> listener, Metadata headers) {
      public void start(io.grpc.ClientCall.Listener<String> responseListener, Metadata headers) {
    InterruptInterceptor interceptor = new InterruptInterceptor();
      @Override
        this.request = request;
    BasicServerStreamingResponse service = new BasicServerStreamingResponse();
    final AtomicReference<ClientCall.Listener<String>> listener =
                  public void onCompleted() {
      fail("Should fail");
      fail("Should have gotten an exception for the null responseObserver");
      @Override
    NoopClientCall<Integer, String> call = new NoopClientCall<>();
 * Copyright 2015 The gRPC Authors
        listener.onClose(Status.OK, new Metadata());

import java.util.List;
      public void beforeStart(ClientCallStreamObserver<Integer> requestStream) {

      fail("Should have gotten an exception for the null responseObserver");
          public void onCompleted() {


  public void inprocessTransportInboundFlowControl() throws Exception {
      public void halfClose() {
    integerStreamObserver.request(1);
            .addMethod(UNARY_METHOD, ServerCalls.asyncUnaryCall(methodImpl))
    NoopServerStreamingMethod methodImpl = new NoopServerStreamingMethod();
          }
    NoopClientCall<Integer, String> call = new NoopClientCall<>();
          }
              onCloseCalled = true;

import io.grpc.inprocess.InProcessServerBuilder;

    ListenableFuture<String> future = ClientCalls.futureUnaryCall(call, req);
public class ClientCallsTest {
      @Override
        @Override public void start(ClientCall.Listener<RespT> listener, Metadata headers) {
  }
      throws Exception {
      public void onNext(String value) {
    CallStreamObserver<Integer> requestObserver =
      @Override public void invoke(Integer request, StreamObserver<Integer> responseObserver) {
                  @Override
            .addMethod(SERVER_STREAMING_METHOD, ServerCalls.asyncServerStreamingCall(methodImpl))
import java.util.concurrent.Executor;
    NoopClientCall<Integer, String> call = new NoopClientCall<Integer, String>() {
      public void start(io.grpc.ClientCall.Listener<String> responseListener, Metadata headers) {
      }
    assertEquals(resp, actualResponse);
    assertTrue("context not cancelled", methodImpl.observer.isCancelled());
  }

    final SettableFuture<ServerCallStreamObserver<Integer>> observerFuture
          public void onNext(String value) {
      @Override public void invoke(Integer request, StreamObserver<Integer> responseObserver) {
import org.mockito.junit.MockitoRule;
    }
                while (requestStream.isReady()) {
      public void request(int numMessages) {

  @Test
                });
      public void onError(Throwable t) {
    assertThat(requests).containsExactly(5).inOrder();
      assertTrue(Thread.interrupted());
    assertFalse(iter.hasNext());

                return new StreamObserver<Integer>() {
      @Override
      Metadata metadata = Status.trailersFromThrowable(e);
import io.grpc.Status;
      throws Exception {
          public void beforeStart(ClientCallStreamObserver<Integer> requestStream) {
      @Override public void invoke(Integer request, StreamObserver<Integer> responseObserver) {
          }
      @Override
    final List<Object> receivedMessages = new ArrayList<>(6);

import static org.junit.Assert.assertSame;
      iter.next();
        .build().start();
    }
        .intercept(interceptor)
import io.grpc.ClientCall;
      }
                }
  @Before
          @Override

        new AtomicReference<>();
        new ClientResponseObserver<Integer, String>() {
    };
    NoopClientCall<Integer, String> call = new NoopClientCall<Integer, String>() {
          @Override

          .setRequestMarshaller(new IntegerMarshaller())
      ServerCallStreamObserver<Integer> observer;
    final List<Object> receivedMessages = new ArrayList<>(6);

    listener.get().onMessage("bar");
import static org.junit.Assert.assertNotNull;
          public void onNext(Integer value) {
          }
    final AtomicReference<Integer> message = new AtomicReference<>();
        };
      @Override
    NoopClientCall<Integer, String> call = new NoopClientCall<Integer, String>() {
        ClientCalls.blockingServerStreamingCall(mockChannel, UNARY_METHOD, CallOptions.DEFAULT, 1);
                    }
        requestStream.request(numMessages);
    final SettableFuture<Void> future = SettableFuture.create();
          }
    try {
  private ArgumentCaptor<MethodDescriptor<?, ?>> methodDescriptorCaptor;

    }

      callStreamObserver.setOnReadyHandler(noOpRunnable);
import org.mockito.junit.MockitoJUnit;
                serverCallObserver.setOnReadyHandler(new Runnable() {
        listener.set(responseListener);
      public void onNext(String value) {
            future.setException(t);
  @Test
              }
    assertTrue(semaphore.tryAcquire(5, TimeUnit.SECONDS));
        listener.onMessage(1);
            requestStream.disableAutoRequestWithInitial(0);
    verify(mockChannel).newCall(methodDescriptorCaptor.capture(), callOptionsCaptor.capture());
    originalRejectRunnableOnExecutor = ClientCalls.rejectRunnableOnExecutor;
    NoopClientCall<Integer, String> call = new NoopClientCall<Integer, String>() {
    class ResponseObserver implements ClientResponseObserver<Integer, String> {

    assertTrue("context not cancelled", methodImpl.observer.isCancelled());
    assertTrue(semaphore.tryAcquire(5, TimeUnit.SECONDS));
      public void onError(Throwable t) {
                    iteration++;
    final List<Integer> requests = new ArrayList<>();
    Metadata trailers = new Metadata();
                observerFuture.set(serverCallObserver);
      Status status = Status.fromThrowable(e);
                    semaphore.release();
        observer = (ServerCallStreamObserver<Integer>) responseObserver;
          public void onNext(Integer value) {
    }
    assertEquals(Arrays.asList(0, 1, 1, 2, 2, 2), receivedMessages);
        .build();
  public void unaryFutureCallSuccess() throws Exception {
      }
      public void start(io.grpc.ClientCall.Listener<String> responseListener, Metadata headers) {
    server = InProcessServerBuilder.forName("go-with-the-flow" + tag).directExecutor()
    ResponseObserver responseObserver = new ResponseObserver();
 *
        .isEquivalentAccordingToCompareTo(StubType.BLOCKING);
  }

    assertNotNull("callOptionsExecutor should not be null", interceptor.savedExecutor);
    assertEquals("bar", future.get());
  @Captor
    ServerServiceDefinition service = ServerServiceDefinition.builder(
    assertTrue(latch.await(5, TimeUnit.SECONDS));
      assertTrue(Thread.interrupted());
          .setFullMethodName("some/method")

        requestStream.disableAutoRequestWithInitial(0);

        .intercept(interceptor)
        MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {
        .addService(service).build().start();
      }
    }
    String actualResponse = ClientCalls.blockingUnaryCall(call, req);
        responseObserver.onCompleted();
    } catch (ExecutionException e) {
  public void blockingServerStreamingCall_HasBlockingStubType() {
                };
        requests.add(numMessages);
      }
  public void disablingInboundAutoFlowControlSuppressesRequestsForMoreMessages()
        .build();
    channel = InProcessChannelBuilder.forName("simple-reply").directExecutor().build();
    responseObserver.request(5);
  @Captor
        .build();

      }
      }
        .build().start();
                semaphore.release();
    // requested by the client.
          public void onCompleted() {
      }
          @Override
    NoopClientCall<Integer, String> call = new NoopClientCall<Integer, String>() {
 * distributed under the License is distributed on an "AS IS" BASIS,
    NoopUnaryMethod methodImpl = new NoopUnaryMethod();
  public void checkForNullInAsyncUnaryCall()  {

    final AtomicReference<String> cancelMessage = new AtomicReference<>();
    NoopClientCall<Integer, String> call = new NoopClientCall<Integer, String>() {
import org.junit.runners.JUnit4;
    serverCallObserver.request(3);
  }
    future.get(5, TimeUnit.SECONDS);

        (CallStreamObserver<Integer>) ClientCalls.asyncClientStreamingCall(call,
      @Override
        .build().start();
    try {
  public void tearDown() {
  }
    server = InProcessServerBuilder.forName("simple-reply").directExecutor()
  }
    ClientCalls.asyncBidiStreamingCall(clientCall, responseObserver);

      Integer request;
    Integer unused =
                    serverCallObserver.onCompleted();
    }
          .setResponseMarshaller(new IntegerMarshaller())
  }
  }
      fail();
      }

      void request(int numMessages) {
    };

    assertTrue("context not cancelled", methodImpl.observer.isCancelled());
      }
  @Test
      }

  }
    assertTrue(iter.hasNext());
      }
        }
      @Override
    Iterator<Integer> iter = ClientCalls.blockingServerStreamingCall(
    final Integer resp2 = 4;
import static org.junit.Assert.assertNull;
    final Integer resp1 = 3;
                    receivedMessages.add(value);
                  }
    // Verify that number of messages produced in each onReady handler call matches the number
        listener.set(responseListener);
 *
 * See the License for the specific language governing permissions and
              public StreamObserver<Integer> invoke(StreamObserver<Integer> responseObserver) {
import io.grpc.stub.ServerCalls.NoopStreamObserver;
    });
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.CallOptions;
 *     http://www.apache.org/licenses/LICENSE-2.0
    try {
    final ClientCall<Integer, Integer> clientCall = channel.newCall(BIDI_STREAMING_METHOD,


    ClientCalls.asyncBidiStreamingCall(call, new ClientResponseObserver<Integer, String>() {
    } catch (NullPointerException e) {
    assertTrue("context not cancelled", methodImpl.observer.isCancelled());
      @Override
      @Override

        observer = (ServerCallStreamObserver<Integer>) responseObserver;

      public void start(io.grpc.ClientCall.Listener<Integer> listener, Metadata headers) {

              @Override
    try {
        listener.set(responseListener);

              int iteration;
        .build().start();
    channel = InProcessChannelBuilder.forName("noop")
        @Override public void halfClose() {
    future.cancel(true);
        listener.onMessage(resp);
    }
      assertEquals(Status.INTERNAL, status);
            ClientCalls.asyncBidiStreamingCall(call, responseObserver);
          public void beforeStart(final ClientCallStreamObserver<Integer> requestStream) {
              public StreamObserver<Integer> invoke(StreamObserver<Integer> responseObserver) {
        .addService(ServerServiceDefinition.builder("some")
    }
      }
    };
    assertTrue(semaphore.tryAcquire(5, TimeUnit.SECONDS));
  public void disablingAutoRequestSuppressesRequests()
    final List<Integer> requests = new ArrayList<>();
      fail();
      @Override
    };
    Integer req = 2;

    } catch (Exception e) {
    Integer req = 2;
  }
            new ServerCalls.BidiStreamingMethod<Integer, Integer>() {
      assertEquals("responseObserver", e.getMessage());
    } catch (Exception ex) {
            requestStream.setOnReadyHandler(new Runnable() {
import io.grpc.NoopClientCall;
import java.util.concurrent.ExecutionException;
        listener.onClose(status, trailers);
  public void blockingServerStreamingCall_interruptedWaitsForOnClose() throws Exception {
    ClientResponseObserver<Integer, Integer> responseObserver =
import java.util.concurrent.TimeUnit;
      public void start(io.grpc.ClientCall.Listener<String> responseListener, Metadata headers) {
          }
      return new SimpleForwardingClientCall<ReqT, RespT>(next.newCall(method, callOptions)) {
      ClientCalls.asyncBidiStreamingCall(call, null);
      @Override
    Iterator<Integer> iter = ClientCalls.blockingServerStreamingCall(

    assertThat(capturedCallOption.getOption(ClientCalls.STUB_TYPE_OPTION))
        (CallStreamObserver<Integer>)
              super.onClose(status, trailers);
      @Override
    assertEquals("GrpcFuture was cancelled", cancelMessage.get());
      @Override
import io.grpc.ServerServiceDefinition;
            }))
      @Override

    assertThat(requests).containsExactly(1);
  public void checkForNullInBidiCall()  {
    ClientCalls.asyncServerStreamingCall(call, 1, responseObserver);
    try {
  public void blockingUnaryCall2_interruptedWaitsForOnClose() throws Exception {
    Iterator<Integer> unused =
          }
import io.grpc.ServiceDescriptor;
    channel = InProcessChannelBuilder.forName("noop")
/**
    final AtomicReference<ClientCall.Listener<String>> listener =
      }


            requestStream.disableAutoRequestWithInitial(0);

            });

  private ArgumentCaptor<CallOptions> callOptionsCaptor;

      assertTrue("interrupted", ex.getCause() instanceof InterruptedException);
    };
      }
      public void start(io.grpc.ClientCall.Listener<String> responseListener, Metadata headers) {
      assertTrue(Thread.interrupted());

    final AtomicReference<Boolean> halfClosed = new AtomicReference<>();
              int iteration;
      fail();

      assertEquals("responseObserver", e.getMessage());
    try {
                  requestStream.onNext(iteration);
                      serverCallObserver.onNext(iteration);
        .directExecutor()
  }
  public void canCaptureInboundFlowControlForServerStreamingObserver()
      @Override public void invoke(Integer request, StreamObserver<Integer> responseObserver) {
import org.junit.Before;
  @Test
 * limitations under the License.
        };
          @Override
        listener.set(responseListener);
    NoopClientCall<Integer, Integer> call = new NoopClientCall<Integer, Integer>() {
      public void start(io.grpc.ClientCall.Listener<String> responseListener, Metadata headers) {
      fail("Should not be able to set handler after call started");
    assertThat(requests).isEmpty();
import org.mockito.ArgumentCaptor;
    final List<Integer> requests = new ArrayList<>();
import java.util.Arrays;
            .build())
  @Test
              }

      public void start(ClientCall.Listener<String> listener, Metadata headers) {
    class NoopUnaryMethod implements UnaryMethod<Integer, Integer> {
          }
    Integer req = 2;
    assertTrue(halfClosed.get());
  }
        .directExecutor()
  @Test
import static org.junit.Assert.assertEquals;
    }


  private ManagedChannel channel;
        new ClientResponseObserver<Integer, Integer>() {
      }
    try {
      public void sendMessage(Integer msg) {
    ClientCalls.rejectRunnableOnExecutor = true;
    assertTrue("onCloseCalled", interceptor.onCloseCalled);
      }
 *
    NoopUnaryMethod methodImpl = new NoopUnaryMethod();
                  @Override

@RunWith(JUnit4.class)
      }
    when(mockChannel.newCall(

      public void request(int numMessages) {
              @Override
  }
      }
          public void onError(Throwable t) {
    final AtomicReference<ClientCall.Listener<String>> listener =
      }
 */
  @Test
  @Test
              public void run() {
      assertTrue("interrupted", ex.getCause() instanceof InterruptedException);
  public void setUp() {
      }
      ServerCallStreamObserver<Integer> observer;
    }
  private ManagedChannel mockChannel;
        requests.add(numMessages);
      @Override
    channel = InProcessChannelBuilder.forName("go-with-the-flow" + tag).directExecutor().build();
    }
import org.junit.Test;
    };
  @Test
                  @Override
import static org.junit.Assert.assertFalse;
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
import java.util.concurrent.atomic.AtomicReference;

                  }
    }
    channel = InProcessChannelBuilder.forName("go-with-the-flow" + tag).directExecutor().build();
            }))
        .build();
      iter.next();
    @Override
    final AtomicReference<Throwable> cancelCause = new AtomicReference<>();
      public void start(io.grpc.ClientCall.Listener<String> responseListener, Metadata headers) {
          }
    class NoopServerStreamingMethod implements ServerStreamingMethod<Integer, Integer> {
  public void blockingServerStreamingCall2_interruptedWaitsForOnClose() throws Exception {
        ArgumentMatchers.<MethodDescriptor<Integer, Integer>>any(), any(CallOptions.class)))
          public void onError(Throwable t) {
        listener.onClose(status, trailers);
    }
  @Test
      }
      @Override
    assertEquals(resp, actualResponse);



      }
        .build().start();
  public void inprocessTransportOutboundFlowControl() throws Exception {
                };
        CallOptions.DEFAULT);
  }
import io.grpc.stub.ServerCalls.UnaryMethod;
    }
  }
                    serverCallObserver.onCompleted();
        ClientCalls.blockingUnaryCall(channel, UNARY_METHOD, CallOptions.DEFAULT, req);


        .addService(service).build().start();
    }

    NoopClientCall<Integer, String> call = new NoopClientCall<>();
        .addService(ServerServiceDefinition.builder("some")
    };
import org.mockito.Captor;
        = SettableFuture.create();
    assertTrue("onCloseCalled", interceptor.onCloseCalled);
                final ServerCallStreamObserver<Integer> serverCallObserver =
    listener.get().onClose(Status.INTERNAL, trailers);
import org.junit.After;

          @Override
    try {
  // Used for blocking tests to check interrupt behavior and make sure onClose is still called.
    Integer req = 2;
      assertTrue(Thread.interrupted());
      assertEquals(Status.INTERNAL, status);
import com.google.common.util.concurrent.ListenableFuture;
        responseObserver.onNext(resp1);
    try {
    InterruptInterceptor interceptor = new InterruptInterceptor();
      @Override public void invoke(Integer request, StreamObserver<Integer> responseObserver) {
  }
  @Test
  @Test
                final ServerCallStreamObserver<Integer> serverCallObserver =
                if (iteration == 3) {
    if (channel != null) {

      fail("Should have gotten an exception for the null responseObserver");

      ServerCallStreamObserver<Integer> observer;
      ClientCalls.blockingUnaryCall(channel, UNARY_METHOD, CallOptions.DEFAULT, req);
    channel = InProcessChannelBuilder.forName("simple-reply").directExecutor().build();
      @Override
    };
    final AtomicReference<ClientCall.Listener<String>> listener =
        listener.set(responseListener);
      MethodDescriptor.<Integer, Integer>newBuilder()
import java.util.concurrent.RejectedExecutionException;
    integerStreamObserver.request(2);


        observer = (ServerCallStreamObserver<Integer>) responseObserver;
    BasicUnaryResponse service = new BasicUnaryResponse();
    Integer req = 2;
      @Override
      fail();
      }

    Integer actualResponse =

  }
    }
        responseObserver.onCompleted();
  @Test

    ClientCalls.rejectRunnableOnExecutor = originalRejectRunnableOnExecutor;


                    while (serverCallObserver.isReady()) {
    NoopClientCall<Integer, String> call = new NoopClientCall<>();

      @Override
import org.mockito.ArgumentMatchers;

            .build())
import io.grpc.MethodDescriptor;
      public void request(int numMessages) {
import io.grpc.Channel;

  public void unaryBlockingCallSuccess() throws Exception {
    InterruptInterceptor interceptor = new InterruptInterceptor();
      public void beforeStart(ClientCallStreamObserver<Integer> requestStream) {
  public void unaryFutureCallCancelled() throws Exception {
    }
    assertEquals(Arrays.asList(0, 1, 1, 2, 2, 2), receivedMessages);
    Integer req = 2;
      fail();
  public void unaryFutureCallFailed() throws Exception {
    listener.get().onClose(Status.OK, new Metadata());
      }
    listener.get().onMessage("message");
          @Override



  @Test
  @Test

        responseObserver.onNext(resp2);

        .thenReturn(call);
                  public void onNext(Integer value) {
      @Override public void invoke(Integer request, StreamObserver<Integer> responseObserver) {
    assertEquals(req, message.get());

      }
    };



        new ServiceDescriptor("some", BIDI_STREAMING_METHOD))
              savedExecutor = callOptions.getExecutor();
      public void request(int numMessages) {
    ClientResponseObserver<Integer, Integer> responseObserver =
import static org.mockito.Mockito.when;
 * Unit tests for {@link ClientCalls}.


      assertSame(trailers, metadata);
                  }
      ClientCalls.blockingUnaryCall(channel, UNARY_METHOD, CallOptions.DEFAULT, req);
  @Mock
          @Override
import java.util.concurrent.CancellationException;
  @Test
    } catch (NullPointerException e) {
  }
        this.requestStream = requestStream;
import java.util.ArrayList;
      Status status = Status.fromThrowable(e);
      @Override
  @Test
      future.get();
    // Verify that number of messages produced in each onReady handler call matches the number
      }
import io.grpc.inprocess.InProcessChannelBuilder;
            receivedMessages.add(value);
        new AtomicReference<>();
  @Test
  public void callStreamObserverPropagatesFlowControlRequestsToCall()
    });
    final AtomicReference<ClientCall.Listener<String>> listener =

    } catch (CancellationException e) {
      public void cancel(String message, Throwable cause) {
    }
    final Semaphore semaphore = new Semaphore(0);
    NoopServerStreamingMethod methodImpl = new NoopServerStreamingMethod();
  private Server server;

    final AtomicReference<ClientCall.Listener<String>> listener =
    final Metadata trailers = new Metadata();
 * Licensed under the Apache License, Version 2.0 (the "License");
      throws Exception {
    // requested by the client.
      server.shutdownNow();
    NoopClientCall<Integer, String> call = new NoopClientCall<Integer, String>() {
import io.grpc.ManagedChannel;
      Integer request;
    ListenableFuture<String> future = ClientCalls.futureUnaryCall(call, req);

    assertNull(cancelCause.get());
        new AtomicReference<>();
      @Override

        halfClosed.set(true);

  @Test
      interceptor.savedExecutor.execute(() -> { });
    assertEquals(resp1, iter.next());
import java.util.concurrent.CountDownLatch;
        .directExecutor()
      @Override
            .build())
        .addService(ServerServiceDefinition.builder("some")
  public void blockingServerStreamingCall2_success() throws Exception {
                    receivedMessages.add(t);
    class BasicServerStreamingResponse implements ServerStreamingMethod<Integer, Integer> {
    } catch (StatusRuntimeException ex) {

          @Override
  public void blockingUnaryCall2_rejectExecutionOnClose() throws Exception {
      // expected
  private static final MethodDescriptor<Integer, Integer> UNARY_METHOD =
      }
      assertTrue("interrupted", ex.getCause() instanceof InterruptedException);
import java.util.Iterator;
 * you may not use this file except in compliance with the License.
            .addMethod(UNARY_METHOD, ServerCalls.asyncUnaryCall(service))
  @After
        this.request = request;
    } catch (NullPointerException e) {
      channel.shutdownNow();
      @Override
      }
  }
        responseObserver.onNext(resp);
    } catch (NullPointerException e) {
    final Semaphore semaphore = new Semaphore(0);
    try {
    NoopClientCall<Integer, Integer> call = new NoopClientCall<Integer, Integer>() {
        ClientCalls.blockingUnaryCall(mockChannel, UNARY_METHOD, CallOptions.DEFAULT, 1);
    class NoopServerStreamingMethod implements ServerStreamingMethod<Integer, Integer> {
      ServerCallStreamObserver<Integer> observer;
  }
      }
        channel, SERVER_STREAMING_METHOD, CallOptions.DEFAULT, req);

    };
    final Integer resp = 3;
    Integer req = 2;

        .thenReturn(call);
import io.grpc.ClientInterceptor;
    }
    Integer req = 2;
    } catch (StatusRuntimeException ex) {
    };

    final Status status = Status.OK;
    server = InProcessServerBuilder.forName("noop").directExecutor()
      ClientCalls.asyncServerStreamingCall(call, Integer.valueOf(1), null);
      iter.next();
    Runnable noOpRunnable = new Runnable() {
  }
        requests.add(numMessages);
      assertSame(trailers, metadata);
import org.mockito.Mock;
          .build();
    long tag = System.nanoTime();
          .setType(MethodDescriptor.MethodType.UNARY)
import static org.junit.Assert.assertTrue;
        listener.onClose(Status.OK, new Metadata());
    listener.get().onClose(Status.INTERNAL, trailers);
    assertThat(capturedCallOption.getOption(ClientCalls.STUB_TYPE_OPTION))
import io.grpc.Metadata;

        new AtomicReference<>();
      public void start(io.grpc.ClientCall.Listener<String> responseListener, Metadata headers) {
      Metadata metadata = Status.trailersFromThrowable(e);
            channel, SERVER_STREAMING_METHOD, CallOptions.DEFAULT, req);
    };
      public void beforeStart(ClientCallStreamObserver<Integer> requestStream) {
        new AtomicReference<>();
      ClientCalls.asyncUnaryCall(call, Integer.valueOf(1), null);
    };
        .addMethod(BIDI_STREAMING_METHOD, ServerCalls.asyncBidiStreamingCall(
  }
/*
import com.google.common.util.concurrent.SettableFuture;
      }

          super.start(new SimpleForwardingClientCallListener<RespT>(listener) {
      assertSame(status, e.getStatus());
      }
      // Expected
        new AtomicReference<>();
          }
    ClientCalls.asyncBidiStreamingCall(call, new ClientResponseObserver<Integer, String>() {
    ListenableFuture<String> future = ClientCalls.futureUnaryCall(call, req);
import io.grpc.stub.ServerCallsTest.IntegerMarshaller;
        new ClientResponseObserver<Integer, Integer>() {
    try {
    assertEquals(req, service.request);
        .addService(ServerServiceDefinition.builder("some")

  public void blockingUnaryCall2_success() throws Exception {
  }
import io.grpc.stub.ClientCalls.StubType;
    class BasicUnaryResponse implements UnaryMethod<Integer, Integer> {
  private static final MethodDescriptor<Integer, Integer> BIDI_STREAMING_METHOD =
    Integer req = 2;
      assertTrue(ex instanceof RejectedExecutionException);
          public void onError(Throwable t) {

  }
import io.grpc.ForwardingClientCall.SimpleForwardingClientCall;
      throws Exception {

    } catch (StatusRuntimeException ex) {
          @Override
      }

        ArgumentMatchers.<MethodDescriptor<Integer, Integer>>any(), any(CallOptions.class)))

    server = InProcessServerBuilder.forName("go-with-the-flow" + tag).directExecutor()

    Executor savedExecutor;
        message.set(msg);
      @Override
      @Override
      ClientCalls.blockingUnaryCall(call, req);
      assertEquals("responseObserver", e.getMessage());
        .build();
      ClientCalls.asyncClientStreamingCall(call, null);
    Iterator<String> iter = ClientCalls.blockingServerStreamingCall(call, req);
      public void onError(Throwable t) {
    listener.get().onClose(Status.OK, new Metadata());
    try {
        new AtomicReference<>();
    try {
      public void onCompleted() {
    InterruptInterceptor interceptor = new InterruptInterceptor();
        .build();
        requestStream.disableAutoRequestWithInitial(1);
      fail("Should fail");
    final CountDownLatch latch = new CountDownLatch(1);
      @Override
  @Test
    server = InProcessServerBuilder.forName("simple-reply").directExecutor()
        .directExecutor()

      }
    CallStreamObserver<Integer> integerStreamObserver = (CallStreamObserver<Integer>)
                  public void onError(Throwable t) {
      }
  }
        .intercept(interceptor)
    ServerCallStreamObserver<Integer> serverCallObserver = observerFuture.get(5, TimeUnit.SECONDS);
      public void onNext(String value) {
    public <ReqT,RespT> ClientCall<ReqT, RespT> interceptCall(
    try {
    requestObserver.request(5);
      }
    class NoopUnaryMethod implements UnaryMethod<Integer, Integer> {
        };
    } catch (StatusRuntimeException e) {
        }
      @Override
    CallOptions capturedCallOption = callOptionsCaptor.getValue();
package io.grpc.stub;
          }
    NoopClientCall<Integer, String> call = new NoopClientCall<Integer, String>() {
        listener.set(responseListener);
  }
              }
      public void run() {
                iteration++;
    }
    final ClientCall<Integer, Integer> clientCall = channel.newCall(BIDI_STREAMING_METHOD,
  public void blockingUnaryCall_HasBlockingStubType() {
      public void onCompleted() {

    NoopClientCall<Integer, String> call = new NoopClientCall<>();
        .isEquivalentAccordingToCompareTo(StubType.BLOCKING);
 * You may obtain a copy of the License at
 * Unless required by applicable law or agreed to in writing, software
    ClientResponseObserver<Integer, String> responseObserver =
  public void checkForNullInServerStreamCall()  {
    serverCallObserver.request(2);
  private boolean originalRejectRunnableOnExecutor;
    integerStreamObserver.request(3);
        .intercept(interceptor)

  }
          super.halfClose();
                serverCallObserver.disableAutoRequest();
    final AtomicReference<ClientCall.Listener<String>> listener =
}

    }
                  }
import static com.google.common.truth.Truth.assertThat;
        listener.onMessage(1);
            latch.countDown();
            .build())
                  @Override
      }
  public void checkForNullInClientStreamCall()  {
            future.set(null);
      future.get();
        .addService(ServerServiceDefinition.builder("some")
    verify(mockChannel).newCall(methodDescriptorCaptor.capture(), callOptionsCaptor.capture());
      }
    server = InProcessServerBuilder.forName("noop").directExecutor()
                }
      assertTrue("interrupted", ex.getCause() instanceof InterruptedException);
                  @Override
    channel = InProcessChannelBuilder.forName("noop")
            .addMethod(SERVER_STREAMING_METHOD, ServerCalls.asyncServerStreamingCall(methodImpl))
    final AtomicReference<ClientCall.Listener<String>> listener =
            .addMethod(SERVER_STREAMING_METHOD, ServerCalls.asyncServerStreamingCall(service))
import org.junit.runner.RunWith;
            @Override public void onClose(Status status, Metadata trailers) {
    assertTrue(semaphore.tryAcquire(5, TimeUnit.SECONDS));

    listener.get().onMessage("message");
    assertTrue("onCloseCalled", interceptor.onCloseCalled);
import io.grpc.StatusRuntimeException;
import static org.junit.Assert.fail;
          public void beforeStart(final ClientCallStreamObserver<Integer> requestStream) {
      assertSame(trailers, e.getTrailers());
    final List<Integer> requests = new ArrayList<>();
            receivedMessages.add(t);

import java.util.concurrent.Semaphore;
        listener.set(responseListener);
      UNARY_METHOD.toBuilder().setType(MethodDescriptor.MethodType.BIDI_STREAMING).build();
          }, headers);

  public void unaryBlockingCallFailed() throws Exception {
        listener.set(responseListener);
                  }
        .build().start();
        cancelCause.set(cause);
    } catch (StatusRuntimeException ex) {
      @Override
    integerStreamObserver.onCompleted();
    }

                  public void run() {
      private ClientCallStreamObserver<Integer> requestStream;
    final Metadata trailers = new Metadata();
    CallStreamObserver<Integer> callStreamObserver =
      public void onCompleted() {
    server = InProcessServerBuilder.forName("noop").directExecutor()
    serverCallObserver.request(1);
    listener.get().onMessage("bar");
  public void blockingResponseStreamFailed() throws Exception {
        channel.newCall(SERVER_STREAMING_METHOD, CallOptions.DEFAULT), req);


import org.junit.Rule;
import io.grpc.Server;
    Integer req = 2;
  @Test
    Integer req = 2;
            .build())
    assertTrue("onCloseCalled", interceptor.onCloseCalled);
      public void start(io.grpc.ClientCall.Listener<String> listener, Metadata headers) {
  }
            new ServerCalls.BidiStreamingMethod<Integer, Integer>() {
                    (ServerCallStreamObserver<Integer>) responseObserver;
          }
  @Test
            new NoopStreamObserver<String>());
              @Override
      fail("Should fail");


    assertThat(requests).contains(5);
        requests.add(numMessages);
        requestStream.disableAutoRequestWithInitial(0);
          @Override
      fail("Should have gotten an exception for the null responseObserver");
    CallOptions capturedCallOption = callOptionsCaptor.getValue();
        new ServiceDescriptor("some", BIDI_STREAMING_METHOD))
    long tag = System.nanoTime();
    boolean onCloseCalled;
          @Override
        new AtomicReference<>();
  @Test
import static org.mockito.ArgumentMatchers.any;
    }
 */
        cancelMessage.set(message);
  class InterruptInterceptor implements ClientInterceptor {
  @Test
          Thread.currentThread().interrupt();
import io.grpc.ForwardingClientCallListener.SimpleForwardingClientCallListener;
    }
  @Test
    } catch (IllegalStateException ise) {
      assertEquals("responseObserver", e.getMessage());
      @Override
    assertEquals(req, service.request);
    final String resp = "bar";
    if (server != null) {
    listener.get().onMessage("message");
        ClientCalls.asyncBidiStreamingCall(clientCall, responseObserver);

          public void onCompleted() {

      @Override

    server = InProcessServerBuilder.forName("noop").directExecutor()
  private static final MethodDescriptor<Integer, Integer> SERVER_STREAMING_METHOD =
import io.grpc.stub.ServerCalls.ServerStreamingMethod;
        CallOptions.DEFAULT);
    Iterator<Integer> iter = ClientCalls.blockingServerStreamingCall(
    channel = InProcessChannelBuilder.forName("noop")
  public void cannotSetOnReadyAfterCallStarted() throws Exception {
    assertEquals(resp2, iter.next());
    ServerServiceDefinition service = ServerServiceDefinition.builder(
      @Override
                return new ServerCalls.NoopStreamObserver<Integer>() {
      UNARY_METHOD.toBuilder().setType(MethodDescriptor.MethodType.SERVER_STREAMING).build();
            .addMethod(UNARY_METHOD, ServerCalls.asyncUnaryCall(methodImpl))
import static org.mockito.Mockito.verify;
                    (ServerCallStreamObserver<Integer>) responseObserver;
        observer = (ServerCallStreamObserver<Integer>) responseObserver;
