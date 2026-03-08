    // has been processed (auto flow control)
              }
    callHandler.startCall(serverCall, new Metadata());
            new ServerCalls.BidiStreamingMethod<Integer, Integer>() {
        public void run() {
    listener.onHalfClose();
                  }

import io.grpc.ManagedChannel;
    }
                serverCallObserver.setOnReadyThreshold(req);
      fail("Expected cancellation exception when onCallHandler not set");

    callListener.onReady();
          public void invoke(Integer request, StreamObserver<Integer> responseObserver) {
    }
              public void invoke(Integer req, StreamObserver<Integer> responseObserver) {
      // Expected
              @Override
  }
    listener.onHalfClose();
  @Test
            new ServerCalls.ServerStreamingMethod<Integer, Integer>() {

      try {
                return new ServerCalls.NoopStreamObserver<>();
import io.grpc.StatusRuntimeException;
      callObserver.get().setOnReadyHandler(new Runnable() {
    }
import io.grpc.Status;
    // of the unary semantic.
                    semaphore.release();
              }
import org.junit.Test;
    public boolean isCancelled() {
    callListener.onHalfClose();
  }
          }
    }

          }
        public void run() {
                });
}
                    onReadyCalled.set(true);
    assertThat(serverCall.requestCalls).isEmpty();
                callObserver.set((ServerCallStreamObserver<Integer>) responseObserver);
                    (ServerCallStreamObserver<Integer>) responseObserver;
              @Override
                  }
    ServerCallRecorder serverCall = new ServerCallRecorder(UNARY_METHOD);
    ServerCallHandler<Integer, Integer> callHandler = ServerCalls.asyncServerStreamingCall(

                callObserver.set(serverCallObserver);
            serverCallObserver.setOnCloseHandler(new Runnable() {
  @Test
  public void onCloseHandlerCalledIfSetInStreamingClientCall() throws Exception {
 * Unless required by applicable law or agreed to in writing, software
package io.grpc.stub;
    ServerCallRecorder serverCall = new ServerCallRecorder(SERVER_STREAMING_METHOD);
        return new ByteArrayInputStream(baos.toByteArray());
    assertEquals(testThreshold, serverCall.getOnReadyThreshold());
                onCloseHandlerCalled.set(true);
            return new ServerCalls.NoopStreamObserver<>();
import static org.junit.Assert.fail;
    }
        });

      MethodDescriptor.<Integer, Integer>newBuilder()
    clientCall.start(new ClientCall.Listener<Integer>() {
import java.util.concurrent.Semaphore;
    final AtomicBoolean onCancelCalled = new AtomicBoolean();
                });
                fail("should not be reached");
  public void setOnReadyThreshold() throws Exception {
    ServerCall.Listener<Integer> callListener =
  public void cannotSetOnReadyHandlerAfterServiceInvocation() throws Exception {
              public void run() {
    ServerCallHandler<Integer, Integer> callHandler =
    assertTrue(onReadyCalled.get());
    callListener.onReady();
    try {
        });
    listener.onMessage(1);
                callObserver.set((ServerCallStreamObserver<Integer>) responseObserver);
              int iteration;
              }
  public void disablingInboundAutoRequestForUnaryHasNoEffect() throws Exception {


  public static class IntegerMarshaller implements MethodDescriptor.Marshaller<Integer> {
          .setType(MethodDescriptor.MethodType.UNARY)
    serverCall.isCancelled = false;
    trailers.put(key, "trailers-test-value1");
 *     http://www.apache.org/licenses/LICENSE-2.0
    @Override
    ServerCallHandler<Integer, Integer> callHandler =
    // Should never be called
  }
import io.grpc.ServerCallHandler;
    @Override
    public void request(int numMessages) {
      // Expected
                });
    callListener.onReady();
          @Override
    callListener.onCancel();
            });
        callHandler.startCall(serverCall, new Metadata());
    callListener.onMessage(1);
    assertTrue(callObserver.get().isCancelled());
      fail("Cannot set onReady after service invocation");
  @Test
          .build();
    public void sendHeaders(Metadata headers) {
        new ServerCalls.BidiStreamingMethod<Integer, Integer>() {
        }
              @Override
    // half-closing triggers the unary request delivery and onReady
    ServerCall.Listener<Integer> listener = callHandler.startCall(serverCall, new Metadata());
                  public void run() {
    ServerCall.Listener<Integer> listener = callHandler.startCall(serverCall, new Metadata());
    callListener.onComplete();
        });
                fail("should not be reached");
    assertTrue(onCloseHandlerCalled.get());
            new ServerCalls.BidiStreamingMethod<Integer, Integer>() {
    private final MethodDescriptor<Integer, Integer> methodDescriptor;
            Metadata.ASCII_STRING_MARSHALLER);
    assertTrue(onCloseHandlerCalled.get());
        ServerCalls.asyncServerStreamingCall(
          @Override
              }
    }
  }
 * Tests for {@link ServerCalls}.

                return new ServerCalls.NoopStreamObserver<>();
          }
        }
            new ServerCalls.BidiStreamingMethod<Integer, Integer>() {
    private boolean isReady;
    }
                callObserver.set(serverCallObserver);
import io.grpc.ClientCall;
              public void invoke(Integer req, StreamObserver<Integer> responseObserver) {
    // Transport should not call this if nothing has been requested but forcing it here
    serverCall.isCancelled = false;
import io.grpc.MethodDescriptor;
          public void invoke(Integer req, StreamObserver<Integer> responseObserver) {
    public ServerCallRecorder(MethodDescriptor<Integer, Integer> methodDescriptor) {
  }
      public void onMessage(Integer message) {
    assertFalse(callObserver.get().isCancelled());
  }
        ServerCalls.asyncServerStreamingCall(
    serverCall.isReady = true;

            responseObserver.onError(
    callObserver.get().onNext(null);
    assertEquals(Status.Code.INTERNAL, serverCall.status.getCode());
 * you may not use this file except in compliance with the License.
    // to verify that message delivery does not trigger a call to request(1).
                    (ServerCallStreamObserver<Integer>) responseObserver;
                return new ServerCalls.NoopStreamObserver<>();
              public StreamObserver<Integer> invoke(StreamObserver<Integer> responseObserver) {

      requestCalls.add(numMessages);
                  public void run() {
              }
    }

      }

              @Override
    }
    assertTrue(callObserver.get().isCancelled());
    ServerCall.Listener<Integer> callListener =
    @Override
 * See the License for the specific language governing permissions and
    assertThat(serverCall.responses).isEmpty();
        ByteArrayOutputStream baos = new ByteArrayOutputStream(4);
    ServerCallHandler<Integer, Integer> callHandler =
  }
              }
                    onCancelCalled.set(true);
    ServerCallRecorder serverCall = new ServerCallRecorder(SERVER_STREAMING_METHOD);
        ServerCalls.asyncServerStreamingCall(
                    onReadyCalled.incrementAndGet();
      try {
      this.responses.add(message);
import io.grpc.ServiceDescriptor;
        @Override
    ServerCall.Listener<Integer> callListener =
                serverCallObserver.setOnCancelHandler(new Runnable() {
  public void clientSendsOne_errorMissingRequest_unary() {
              }
    ServerCall.Listener<Integer> callListener =
    ServerCallRecorder serverCall = new ServerCallRecorder(UNARY_METHOD);
            });
                  @Override
    assertEquals(0, onReadyCalled.get());
    // Auto inbound flow-control always requests 2 messages for unary to detect a violation
        callHandler.startCall(serverCall, new Metadata());
                return new ServerCalls.NoopStreamObserver<>();
    ServerCallHandler<Integer, Integer> callHandler =
        new AtomicReference<>();
                ServerCallStreamObserver<Integer> serverCallObserver =
    callListener.onMessage(1);
                return new ServerCalls.NoopStreamObserver<>();
                  public void run() {
        ServerCalls.asyncUnaryCall(
    callListener.onMessage(testThreshold);
        ServerCalls.asyncBidiStreamingCall(
              @Override
    final AtomicReference<ServerCallStreamObserver<Integer>> callObserver =
        new AtomicReference<>();
            });
    @Override
  @Test
    private Status status;
    final AtomicInteger onReadyCalled = new AtomicInteger();
          .setFullMethodName("some/client_streaming")
            new ServerCalls.UnaryMethod<Integer, Integer>() {
    ServerCall.Listener<Integer> callListener =
  }
        new AtomicReference<>();

  @Test
          .setRequestMarshaller(new IntegerMarshaller())
          .setResponseMarshaller(new IntegerMarshaller())
            });
                    (ServerCallStreamObserver<Integer>) responseObserver;
                assertTrue(responseObserver instanceof ServerCallStreamObserver);
                  @Override
              public StreamObserver<Integer> invoke(StreamObserver<Integer> responseObserver) {

  public void expectCancellationExceptionIfOnCancelHandlerNotSet() throws Exception {
            });
        .build();
 * limitations under the License.
                    iteration++;
                return new ServerCalls.NoopStreamObserver<>();
          @Override
        @Override
    final AtomicReference<ServerCallStreamObserver<Integer>> callObserver =
/**
    // to verify that message delivery does not trigger a call to request(1).
    assertTrue(callObserver.get().isCancelled());
    listener.onHalfClose();
  }
    final CountDownLatch latch = new CountDownLatch(1);
    ServerCallHandler<Integer, Integer> callHandler =
    // ensure onHalfClose does not invoke
import io.grpc.CallOptions;
    listener.onMessage(1);
      this.methodDescriptor = methodDescriptor;
    }
      });
 * Licensed under the Apache License, Version 2.0 (the "License");
    // No exception
                fail("should not be reached");
            new ServerCalls.BidiStreamingMethod<Integer, Integer>() {
              }
    assertEquals(ServerCalls.MISSING_REQUEST, serverCall.status.getDescription());
        ServerCalls.asyncBidiStreamingCall(
    public MethodDescriptor<Integer, Integer> getMethodDescriptor() {
                    (ServerCallStreamObserver<Integer>) responseObserver;
            serverCallObserver.setOnCloseHandler(new Runnable() {
      return isCancelled;
    @Override

    private boolean isCancelled;
              }
    clientCall.request(2);
        new ServerCalls.ServerStreamingMethod<Integer, Integer>() {
            });
    public Integer parse(InputStream stream) {
    ServerCall.Listener<Integer> callListener = callHandler.startCall(serverCall, new Metadata());
    public InputStream stream(Integer value) {
                });
    ServerCallHandler<Integer, Integer> callHandler =
    assertEquals(Status.Code.INTERNAL, serverCall.status.getCode());
                  }
      callObserver.get().onNext(null);
  @Test
import io.grpc.ServerServiceDefinition;
        return dis.readInt();
  }
              @Override
        });
    ServerCall.Listener<Integer> callListener =
    serverCall.isCancelled = true;
    assertThat(serverCall.responses).isEmpty();
  public void cannotDisableAutoRequestAfterServiceInvocation() throws Exception {
      });
    ServerCallRecorder serverCall = new ServerCallRecorder(SERVER_STREAMING_METHOD);
        ServerCalls.asyncUnaryCall(
import java.util.concurrent.CountDownLatch;
  }
              @Override
      public void onClose(Status status, Metadata trailers) {
  @Test
                  @Override


    assertThat(serverCall.requestCalls).containsExactly(1, 1).inOrder();
  }
                invokeCalled.set(true);
                    while (serverCallObserver.isReady()) {
            });
  public void clientSendsOne_errorTooManyRequests_serverStreaming() {
    callListener.onHalfClose();
    // delivering the message doesn't trigger onReady listener either
              }
    // Next on ready event from the transport triggers listener
            new ServerCalls.BidiStreamingMethod<Integer, Integer>() {
    ServerCall.Listener<Integer> callListener =
    public int getOnReadyThreshold() {
    }
    @Override
  }
        latch.countDown();
            new ServerCalls.ServerStreamingMethod<Integer, Integer>() {
  @Test
    callListener.onComplete();
      // Expected
    serverCall.isCancelled = false;
      });
import io.grpc.ServerCall;
    assertThat(latch.await(5, TimeUnit.SECONDS)).isTrue();
    try {

import static org.junit.Assert.assertFalse;

    ServerCallHandler<Integer, Integer> callHandler =
  public void cannotSetOnCloseHandlerAfterServiceInvocation() throws Exception {
              @Override
                onCloseHandlerCalled.set(true);
                  public void run() {
  }
              }
import java.util.concurrent.atomic.AtomicReference;
    long tag = System.nanoTime();
    assertTrue(callObserver.get().isReady());
        new ServerCalls.ServerStreamingMethod<Integer, Integer>() {
      @Override
  @Test
    ServerCall.Listener<Integer> callListener =
      return isReady;
              public StreamObserver<Integer> invoke(StreamObserver<Integer> responseObserver) {
                    (ServerCallStreamObserver<Integer>) responseObserver;
                ServerCallStreamObserver<Integer> serverCallObserver =
                ServerCallStreamObserver<Integer> serverCallObserver =

  @Test
                ServerCallStreamObserver<Integer> serverCallObserver =
    final AtomicReference<ServerCallStreamObserver<Integer>> callObserver =
    // ensure onHalfClose does not invoke
        callHandler.startCall(serverCall, new Metadata());
 */
              @Override
            new ServerCalls.ServerStreamingMethod<Integer, Integer>() {
      callObserver.get().setOnCloseHandler(new Runnable() {
    }, new Metadata());
import java.util.ArrayList;
    serverCall.isReady = true;

    ServerCallHandler<Integer, Integer> callHandler = ServerCalls.asyncServerStreamingCall(
  }
      return onReadyThreshold;
    final AtomicBoolean onCloseHandlerCalled = new AtomicBoolean();
                  public void run() {
                serverCallObserver.disableAutoRequest();

          }
    callListener.onReady();
 * distributed under the License is distributed on an "AS IS" BASIS,
  public void clientSendsOne_errorTooManyRequests_unary() {
                return new ServerCalls.NoopStreamObserver<Integer>() {
                fail("should not be reached");
    assertThat(serverCall.responses).isEmpty();
  private static class ServerCallRecorder extends ServerCall<Integer, Integer> {
    final AtomicReference<ServerCallStreamObserver<Integer>> callObserver = new AtomicReference<>();
    InProcessServerBuilder.forName("go-with-the-flow" + tag).addService(service).build().start();
                final ServerCallStreamObserver<Integer> serverCallObserver =
    callListener.onReady();
@RunWith(JUnit4.class)
              public StreamObserver<Integer> invoke(StreamObserver<Integer> responseObserver) {
      }
  @Test
              @Override
  static final MethodDescriptor<Integer, Integer> SERVER_STREAMING_METHOD =

    private int onReadyThreshold;
import java.io.IOException;
  public void disablingInboundAutoRequestSuppressesRequestsForMoreMessages() throws Exception {
              public void run() {
    callListener.onMessage(1);
    serverCall.isReady = true;
    serverCall.isReady = false;
 *

  private final ServerCallRecorder serverCall = new ServerCallRecorder(UNARY_METHOD);
  }
                });
        callHandler.startCall(serverCall, new Metadata());
    ServerCallHandler<Integer, Integer> callHandler =
            return new ServerCalls.NoopStreamObserver<>();
  @Test
                return new ServerCalls.NoopStreamObserver<>();
    final Semaphore semaphore = new Semaphore(1);
            ServerCallStreamObserver<Integer> serverCallObserver =
    try {
        ServerCalls.asyncUnaryCall(
import static org.junit.Assert.assertTrue;
    private Metadata trailers;
        DataOutputStream dos = new DataOutputStream(baos);
                (ServerCallStreamObserver<Integer>) responseObserver;
        receivedMessages[index++] = message;
    }
  @Test
    ServerCallHandler<Integer, Integer> callHandler =
        callHandler.startCall(serverCall, new Metadata());
  static final MethodDescriptor<Integer, Integer> STREAMING_METHOD =
      }
    final AtomicBoolean onCancelCalled = new AtomicBoolean();
                serverCallObserver.disableAutoRequest();
        .addMethod(STREAMING_METHOD, ServerCalls.asyncBidiStreamingCall(
      int index;
                  public void onCompleted() {
    assertEquals(1, onReadyCalled.get());
    }
    public void setOnReadyThreshold(int numBytes) {
      STREAMING_METHOD.toBuilder()
    // Should never be called
          .setType(MethodDescriptor.MethodType.BIDI_STREAMING)
 */
        ServerCalls.asyncBidiStreamingCall(
            });
            new ServerCalls.BidiStreamingMethod<Integer, Integer>() {
    assertFalse(callObserver.get().isReady());
              public void invoke(Integer req, StreamObserver<Integer> responseObserver) {
    callListener.onMessage(1);
    // verify trailers key is set
                  }
              @Override
      @Override
    ServerCall.Listener<Integer> listener = callHandler.startCall(serverCall, new Metadata());
            });
    assertEquals(ServerCalls.TOO_MANY_REQUESTS, serverCall.status.getDescription());
            });
              public StreamObserver<Integer> invoke(StreamObserver<Integer> responseObserver) {
              public void invoke(Integer req, StreamObserver<Integer> responseObserver) {
        new AtomicReference<>();
import io.grpc.inprocess.InProcessChannelBuilder;
                ServerCallStreamObserver<Integer> serverCallObserver =
                    (ServerCallStreamObserver<Integer>) responseObserver;
                serverCallObserver.setOnReadyHandler(new Runnable() {
              public void invoke(Integer req, StreamObserver<Integer> responseObserver) {
  public void onReadyHandlerCalledForUnaryRequest() throws Exception {
/*
    callListener.onHalfClose();
      STREAMING_METHOD.toBuilder()
    public void sendMessage(Integer message) {
    semaphore.acquire();
    callListener.onReady();
            });

        new ServiceDescriptor("some", STREAMING_METHOD))
    assertTrue(onCancelCalled.get());

    }
                    Status.fromCode(Status.Code.INTERNAL)
                ServerCallStreamObserver<Integer> serverCallObserver =
  }
                  }
    private final List<Integer> responses = new ArrayList<>();
    ServerCall.Listener<Integer> callListener =
 * Copyright 2016 The gRPC Authors
import java.io.InputStream;
              public StreamObserver<Integer> invoke(StreamObserver<Integer> responseObserver) {
import java.io.ByteArrayInputStream;
    } catch (StatusRuntimeException expected) {
              }
                  @Override
 * You may obtain a copy of the License at
        }
        ServerCalls.asyncBidiStreamingCall(
              @Override
    try {
            });
import static org.junit.Assert.assertEquals;
    public void close(Status status, Metadata trailers) {
                ServerCallStreamObserver<Integer> serverCallObserver =
import org.junit.runners.JUnit4;
                };
          .setFullMethodName("some/bidi_streaming")
  public void runtimeStreamObserverIsServerCallStreamObserver() throws Exception {
                return new ServerCalls.NoopStreamObserver<>();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
              @Override
    ServerServiceDefinition service = ServerServiceDefinition.builder(
              public StreamObserver<Integer> invoke(StreamObserver<Integer> responseObserver) {
    callListener.onMessage(1);
    ServerCallHandler<Integer, Integer> callHandler =
    assertEquals(Status.Code.INTERNAL, serverCall.status.getCode());
      } catch (IOException ioe) {
  public void onCloseHandlerCalledIfSetInUnaryClientCall() throws Exception {
    
 *
    semaphore.acquire();
    listener.onReady();
              }
    listener.onMessage(1);
    semaphore.acquire();
  }
    callObserver.get().onCompleted();


    callListener.onCancel();
import java.io.DataInputStream;
    serverCall.isReady = true;
  @Test

    listener.onMessage(1);
                  @Override
                serverCallObserver.setOnReadyHandler(new Runnable() {

    final AtomicBoolean onCloseHandlerCalled = new AtomicBoolean();
    listener.onMessage(1);
    ServerCall.Listener<Integer> callListener = callHandler.startCall(serverCall, new Metadata());

    assertArrayEquals(new int[]{0, 1, 1, 2, 2, 2}, receivedMessages);
      callObserver.get().disableAutoRequest();
    @Override
                            .asRuntimeException(trailers)
    serverCall.isCancelled = false;
            callObserver.set((ServerCallStreamObserver<Integer>) responseObserver);
    @Override
    Metadata trailers = new Metadata();
  public void disablingInboundAutoFlowControlSuppressesRequestsForMoreMessages() throws Exception {
import java.util.concurrent.atomic.AtomicInteger;
                serverCallObserver.disableAutoRequest();
  }
import java.util.concurrent.atomic.AtomicBoolean;
                callObserver.set(serverCallObserver);
      return methodDescriptor;
    assertEquals(2, onReadyCalled.get());
    ServerCall.Listener<Integer> listener = callHandler.startCall(serverCall, new Metadata());
    }
    callListener.onMessage(1);
                serverCallObserver.setOnCancelHandler(new Runnable() {
    callListener.onMessage(1);
                    (ServerCallStreamObserver<Integer>) responseObserver;
    @Override
      fail("Cannot set onCancel handler after service invocation");
    serverCall.isCancelled = true;
  public void cannotSetOnCancelHandlerAfterServiceInvocation() throws Exception {

      fail("Cannot set onReady after service invocation");
              }
    // half-closing triggers the unary request delivery and onReady
                ServerCallStreamObserver<Integer> serverCallObserver =
          public StreamObserver<Integer> invoke(StreamObserver<Integer> responseObserver) {

    assertTrue(serverCall.trailers.containsKey(key));
                callObserver.set((ServerCallStreamObserver<Integer>) responseObserver);
  public void clientSendsOne_errorMissingRequest_serverStreaming() {
                    (ServerCallStreamObserver<Integer>) responseObserver;
  @Test
public class ServerCallsTest {
        ServerCalls.asyncBidiStreamingCall(
    public boolean isReady() {
      onReadyThreshold = numBytes;
    assertEquals(Status.Code.INTERNAL, serverCall.status.getCode());
      this.trailers = trailers;
    } catch (IllegalStateException expected) {
    private final List<Integer> requestCalls = new ArrayList<>();

    final ClientCall<Integer, Integer> clientCall = channel.newCall(STREAMING_METHOD,
    assertThat(serverCall.requestCalls).isEmpty();
      // Expected
        throw new RuntimeException(ioe);
              }
  static final MethodDescriptor<Integer, Integer> UNARY_METHOD =
                      serverCallObserver.onNext(iteration);
            new ServerCalls.BidiStreamingMethod<Integer, Integer>() {
    // On ready is not called until the unary request message is delivered

    // Very that number of messages produced in each onReady handler call matches the number
    listener.onHalfClose();
      callObserver.get().setOnCancelHandler(new Runnable() {
            });
      // Expected
    assertEquals(0, onReadyCalled.get());
import static com.google.common.truth.Truth.assertThat;
    ServerCallHandler<Integer, Integer> callHandler =
  @Test
            new ServerCalls.UnaryMethod<Integer, Integer>() {
    assertThat(serverCall.responses).isEmpty();
      fail("Cannot set onCancel handler after service invocation");

    ServerCallHandler<Integer, Integer> callHandler = ServerCalls.asyncBidiStreamingCall(
        new AtomicReference<>();
    assertEquals(ServerCalls.TOO_MANY_REQUESTS, serverCall.status.getDescription());
  public void inprocessTransportManualFlow() throws Exception {
        dos.writeInt(value);
    callListener.onReady();
            new ServerCalls.UnaryMethod<Integer, Integer>() {
  @Test
    final AtomicBoolean onReadyCalled = new AtomicBoolean();
    final AtomicReference<ServerCallStreamObserver<Integer>> callObserver =
          @Override
    } catch (IllegalStateException expected) {
              public StreamObserver<Integer> invoke(StreamObserver<Integer> responseObserver) {
  @Test
    try {

    callListener.onReady();
              public void invoke(Integer req, StreamObserver<Integer> responseObserver) {

        new ServerCalls.BidiStreamingMethod<Integer, Integer>() {
              public void invoke(Integer req, StreamObserver<Integer> responseObserver) {
          .setType(MethodDescriptor.MethodType.SERVER_STREAMING)

    assertTrue(serverCall.status.equals(Status.INTERNAL));
                    (ServerCallStreamObserver<Integer>) responseObserver;
              public StreamObserver<Integer> invoke(StreamObserver<Integer> responseObserver) {
        callHandler.startCall(serverCall, new Metadata());
                    }
          .setFullMethodName("some/unary")
              @Override
      } catch (IOException ioe) {
        DataInputStream dis = new DataInputStream(stream);
import io.grpc.Metadata;
              @Override
        callHandler.startCall(serverCall, new Metadata());
    final AtomicReference<ServerCallStreamObserver<Integer>> callObserver =
      this.status = status;
        callHandler.startCall(serverCall, new Metadata());
  }
                    serverCallObserver.onCompleted();
    final AtomicBoolean invokeCalled = new AtomicBoolean();
import io.grpc.inprocess.InProcessServerBuilder;
import java.io.DataOutputStream;
    Metadata.Key<String> key = Metadata.Key.of("trailers-test-key1",
    callObserver.get().onCompleted();
    serverCall.isCancelled = true;
        ServerCalls.asyncBidiStreamingCall(
        ServerCalls.asyncBidiStreamingCall(
        throw new RuntimeException(ioe);
                    onCancelCalled.set(true);
            });
          .build();
  @Test
    listener.onHalfClose();
            new ServerCalls.ServerStreamingMethod<Integer, Integer>() {
    ServerCall.Listener<Integer> listener = callHandler.startCall(serverCall, new Metadata());
    callListener.onMessage(0);
        ServerCalls.asyncServerStreamingCall(
    ServerCallHandler<Integer, Integer> callHandler = ServerCalls.asyncBidiStreamingCall(

    // Transport should not call this if nothing has been requested but forcing it here
  public void clientSendsOne_serverOnErrorWithTrailers_serverStreaming() {
import java.util.List;
            new ServerCalls.BidiStreamingMethod<Integer, Integer>() {
import java.io.ByteArrayOutputStream;
    ServerCallHandler<Integer, Integer> callHandler =
  @Test
        CallOptions.DEFAULT);
          .build();
        ServerCalls.asyncBidiStreamingCall(
    @Override
import org.junit.runner.RunWith;
      super.setOnReadyThreshold(numBytes);
            });
    ServerCall.Listener<Integer> callListener = callHandler.startCall(serverCall, new Metadata());
    clientCall.request(1);
        @Override
    ServerCall.Listener<Integer> callListener =
    } catch (IllegalStateException expected) {


                  }
                serverCallObserver.setOnReadyHandler(new Runnable() {
    // requested by the client.
        new AtomicReference<>();
    final int[] receivedMessages = new int[6];
              }
    assertTrue(invokeCalled.get());
                  @Override
        public void run() {
import java.util.concurrent.TimeUnit;

              @Override
    }

            });
          public StreamObserver<Integer> invoke(StreamObserver<Integer> responseObserver) {
    ServerCallHandler<Integer, Integer> callHandler =
              @Override
            new ServerCalls.BidiStreamingMethod<Integer, Integer>() {
    }
    ServerCallHandler<Integer, Integer> callHandler =
    clientCall.halfClose();
    clientCall.request(3);
import static org.junit.Assert.assertArrayEquals;
              @Override
    assertEquals(ServerCalls.MISSING_REQUEST, serverCall.status.getDescription());
            ServerCallStreamObserver<Integer> serverCallObserver =
      }
    ManagedChannel channel = InProcessChannelBuilder.forName("go-with-the-flow" + tag).build();
              }
    final int testThreshold = Integer.MAX_VALUE;
              }
    callListener.onMessage(1);
    assertThat(serverCall.requestCalls).containsExactly(2);
    callListener.onCancel();
            });
    } catch (IllegalStateException expected) {
            }))
            );
        callHandler.startCall(serverCall, new Metadata());
  public void noCancellationExceptionIfOnCancelHandlerSet() throws Exception {
  }
    // Is called twice, once to permit the first message and once again after the first message
    assertTrue(onCancelCalled.get());
  }

    ServerCallHandler<Integer, Integer> callHandler =
    final AtomicReference<ServerCallStreamObserver<Integer>> callObserver =
                (ServerCallStreamObserver<Integer>) responseObserver;
 *
        callHandler.startCall(serverCall, new Metadata());
