    public void disableAutoInboundFlowControl() {
 * Copyright 2014 The gRPC Authors
    }
  }
    }
    }
          responseObserver.onCloseHandler.run();
          return;
    }
    public void setMessageCompression(boolean enable) {
        if (serverStreamingOrBidi) {
/**
   */
      return new UnaryServerCallListener(responseObserver, call);
import com.google.common.base.Preconditions;
   * No-op implementation of StreamObserver. Used in abstract stubs for default implementations of
  private static final class UnaryServerCallHandler<ReqT, RespT>
                  + "Use ServerCallStreamObserver.setOnCancelHandler() to disable this exception")
          + "StreamObserver");
        if (!halfClosed) {
    public void onError(Throwable t) {
    }
    private Runnable onCancelHandler;
      ClientStreamingMethod<ReqT, RespT> method) {
      public void onCancel() {
    final ServerCall<ReqT, RespT> call;


  public interface ClientStreamingMethod<ReqT, RespT> extends StreamingRequestMethod<ReqT, RespT> {
  }
  /**
      }
    public void request(int count) {
    }
    public boolean isCancelled() {
      return call.isCancelled();
      call.setOnReadyThreshold(numBytes);
import com.google.common.annotations.VisibleForTesting;
          // Only trigger exceptions if unable to provide notification via a callback. Even though
    }
          call.close(
    @Override StreamObserver<ReqT> invoke(StreamObserver<RespT> responseObserver);
      ServerCallStreamObserverImpl<ReqT, RespT> responseObserver =
      private final ServerCall<ReqT, RespT> call;
   * @param method an adaptor to the actual method on the service implementation.
  }
  }
   * Adaptor to a unary call method.

     * The provided {@code responseObserver} will extend {@link ServerCallStreamObserver}.
    // Non private to avoid synthetic class

  @VisibleForTesting
          throw Status.CANCELLED
      }
    asyncUnimplementedUnaryCall(methodDescriptor, responseObserver);
  /**
        call.request(1);

          call.getMethodDescriptor().getType().clientSendsOneMessage(),
    public void setOnReadyHandler(Runnable r) {
   * @param method an adaptor to the actual method on the service implementation.
    @Override

    @Override
      this.onCloseHandler = onCloseHandler;
      if (responseObserver.autoRequestEnabled) {

      checkState(!frozen, "Cannot alter onCancelHandler after initialization. May only be called "
import static com.google.common.base.Preconditions.checkState;
          new ServerCallStreamObserverImpl<>(call, serverStreaming);

          ServerCallStreamObserverImpl<ReqT, RespT> responseObserver,
   *
    private boolean sentHeaders;

  /**
  }
/*
  }
        this.responseObserver = responseObserver;
        if (responseObserver.onCancelHandler != null) {
        }
    @Override
      // We expect only 1 request, but we ask for 2 requests here so that if a misbehaving client
      call.setCompression(compression);
      private boolean wasReady;
  }
    @Override
    UnaryServerCallHandler(UnaryRequestMethod<ReqT, RespT> method, boolean serverStreaming) {
        }
        request = null;
    }
      }


 */
          + "called during the initial call to the application, before the service returns its "
   * Sets unimplemented status for streaming call.
          // Safe to close the call, because the application has not yet been invoked
   */

          + "StreamObserver");
  public static <ReqT, RespT> ServerCallHandler<ReqT, RespT> asyncUnaryCall(
        if (responseObserver.autoRequestEnabled) {
   * @param methodDescriptor of method for which error will be thrown.
      @Override
    @Override void invoke(ReqT request, StreamObserver<RespT> responseObserver);
        if (responseObserver.onCloseHandler != null) {
   */
          + "during the initial call to the application, before the service returns its "
 * Unless required by applicable law or agreed to in writing, software


        }
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    void invoke(ReqT request, StreamObserver<RespT> responseObserver);
      return call.isReady();
      }
   * Sets unimplemented status for method on given response stream for unary call.
      }

        }
    @Override
    }
    public void onCompleted() {

      }
    public void onError(Throwable t) {
import io.grpc.ServerCall;
        if (!canInvoke) {
    private void freeze() {
      @Override
    /**
   */
          // We choose not to throw for unary responses. The exception is intended to stop servers
      @Override


  private static final class StreamingServerCallHandler<ReqT, RespT>
    }
    private final boolean bidi;


  public static <ReqT, RespT> ServerCallHandler<ReqT, RespT> asyncServerStreamingCall(

   */
    public void setOnCancelHandler(Runnable onCancelHandler) {
    @Override
    
        requestObserver.onNext(request);
          return;
   * @param responseObserver on which error will be set.
   * @param methodDescriptor of method for which error will be thrown.
          // order the service could be surprised to see the exception.
 * Utility functions for adapting {@link ServerCallHandler}s to application service implementation,
        }
   * @param method an adaptor to the actual method on the service implementation.
      public void onHalfClose() {

    @Override
      public void onComplete() {
 *
import io.grpc.Status;
     */
    }
  public interface ServerStreamingMethod<ReqT, RespT> extends UnaryRequestMethod<ReqT, RespT> {

    private Runnable onCloseHandler;
        sentHeaders = true;
  static final String MISSING_REQUEST = "Half-closed without a request";
   * Creates a {@link ServerCallHandler} for a client streaming method of the service.
    @Override

      private final StreamObserver<ReqT> requestObserver;

        .asRuntimeException());
   * Creates a {@link ServerCallHandler} for a unary call method of the service.
      @Override
  public interface UnaryMethod<ReqT, RespT> extends UnaryRequestMethod<ReqT, RespT> {
   *
      ServerCallStreamObserverImpl<ReqT, RespT> responseObserver =
      private final ServerCallStreamObserverImpl<ReqT, RespT> responseObserver;

    }
      }
        if (request == null) {
      aborted = true;
    public ServerCall.Listener<ReqT> startCall(ServerCall<ReqT, RespT> call, Metadata headers) {
              new Metadata());
      call.sendMessage(response);
    }
          call.close(

   */

    public ServerCall.Listener<ReqT> startCall(ServerCall<ReqT, RespT> call, Metadata headers) {
      this.frozen = true;
      }
    // Non private to avoid synthetic class
      checkState(!frozen, "Cannot alter onCloseHandler after initialization. May only be called "
      Metadata trailers = Status.trailersFromThrowable(t);
    public boolean isReady() {
        this.responseObserver = responseObserver;
      StreamingServerCallListener(

        } else {
      MethodDescriptor<?, ?> methodDescriptor, StreamObserver<?> responseObserver) {
import static com.google.common.base.Preconditions.checkNotNull;
   * Creates a {@link ServerCallHandler} for a bidi streaming method of the service.
        } else {

      }
  public static <ReqT, RespT> ServerCallHandler<ReqT, RespT> asyncBidiStreamingCall(
          // from continuing processing, but for unary responses there is no further processing
          ServerCall<ReqT, RespT> call) {
    }
    @Override
      }
      checkState(!completed, "Stream is already completed, no further calls are allowed");
      @Override
          ServerCall<ReqT, RespT> call) {
      private boolean halfClosed = false;
          StreamObserver<ReqT> requestObserver,
}

      MethodDescriptor<?, ?> methodDescriptor, StreamObserver<?> responseObserver) {
      this.method = method;
      checkState(!aborted, "Stream was terminated by error, no further calls are allowed");
    }
    @Override
    // NB: For streaming call we want to do the same as for unary call. Fail-fast by setting error
              .withDescription("call already cancelled. "

   */
    checkNotNull(methodDescriptor, "methodDescriptor");
        } else {
      this.method = method;
      this.bidi = bidi;
      @Override
    checkNotNull(responseObserver, "responseObserver");
   */
   * Creates a {@link ServerCallHandler} for a server streaming method of the service.
    return new StreamingServerCallHandler<>(method, false);
          return;
    @Override
  static class NoopStreamObserver<V> implements StreamObserver<V> {
      @Override
        }
      return new StreamingServerCallListener(requestObserver, responseObserver, call);
   *
    }
    private final UnaryRequestMethod<ReqT, RespT> method;

  /**
      // Non private to avoid synthetic class
    public void onCompleted() {
  private static final class ServerCallStreamObserverImpl<ReqT, RespT>
          // Only trigger exceptions if unable to provide notification via a callback
        // We delay calling method.invoke() until onHalfClose() to make sure the client
      extends ServerCallStreamObserver<RespT> {

  private interface UnaryRequestMethod<ReqT, RespT> {
   */
        halfClosed = true;
      call.request(2);
  @VisibleForTesting
      Preconditions.checkArgument(
      implements ServerCallHandler<ReqT, RespT> {
package io.grpc.stub;
    responseObserver.onError(Status.UNIMPLEMENTED
      public void onMessage(ReqT request) {

      private final ServerCallStreamObserverImpl<ReqT, RespT> responseObserver;


        this.request = request;
    @Override
          responseObserver.onCloseHandler.run();

      @Override
          + "StreamObserver");
      private ReqT request;
          responseObserver.onCancelHandler.run();
      public void onComplete() {
  /**
 *     http://www.apache.org/licenses/LICENSE-2.0
          new ServerCallStreamObserverImpl<>(call, bidi);

    public void onNext(V value) {
      public void onReady() {
  private ServerCalls() {
          onReady();
    @Override
    @Override StreamObserver<ReqT> invoke(StreamObserver<RespT> responseObserver);
    }
      StreamObserver<ReqT> requestObserver = method.invoke(responseObserver);
    @Override
        if (responseObserver.onCloseHandler != null) {

          + "StreamObserver");
    public void disableAutoRequest() {

  }
    @Override
    volatile boolean cancelled;

        this.requestObserver = requestObserver;
     * The provided {@code responseObserver} will extend {@link ServerCallStreamObserver}.
 * Licensed under the Apache License, Version 2.0 (the "License");
    StreamingServerCallHandler(StreamingRequestMethod<ReqT, RespT> method, boolean bidi) {
      this.call = call;
          + "during the initial call to the application, before the service returns its "

      disableAutoRequest();
          responseObserver.cancelled = true;
   * methods which throws UNIMPLEMENTED error and tests.
    @Override
      UnaryServerCallListener(
      }
            methodDescriptor.getFullMethodName()))

      }
import io.grpc.Metadata;
        if (responseObserver.onReadyHandler != null) {
    private final class StreamingServerCallListener extends ServerCall.Listener<ReqT> {
        if (wasReady) {
          // complexity.


        }
 * meant to be used by the generated code.
      }
      call.setMessageCompression(enable);
      this.serverStreaming = serverStreaming;
 * distributed under the License is distributed on an "AS IS" BASIS,
        wasReady = true;
    public void setOnCloseHandler(Runnable onCloseHandler) {

    }
        metadata.merge(trailers);
          // isn't a guaranteed callback available. If the cancellation happened in a different
        }
  public static <ReqT> StreamObserver<ReqT> asyncUnimplementedStreamingCall(

  /**
    private boolean completed = false;
    /**
  public static <ReqT, RespT> ServerCallHandler<ReqT, RespT> asyncClientStreamingCall(
              Status.CANCELLED

      call.request(count);

    private final StreamingRequestMethod<ReqT, RespT> method;
      this.onReadyHandler = r;
    StreamObserver<ReqT> invoke(StreamObserver<RespT> responseObserver);
    public void onNext(RespT response) {
      checkState(!frozen, "Cannot alter setOnReadyThreshold after initialization. May only be "
    @Override
    return new StreamingServerCallHandler<>(method, true);
      autoRequestEnabled = false;
        if (responseObserver.onReadyHandler != null) {
          responseObserver.onReadyHandler.run();
      private final ServerCall<ReqT, RespT> call;
      // sends more than 1 requests, ServerCall will catch it. Note that disabling auto
                  .asRuntimeException());
      // inbound flow control has no effect on unary calls.
      public void onMessage(ReqT request) {
   *
              new Metadata());
    return new UnaryServerCallHandler<>(method, false);
      public void onHalfClose() {

      Metadata metadata = new Metadata();
  public interface BidiStreamingMethod<ReqT, RespT> extends StreamingRequestMethod<ReqT, RespT> {


          // event from the transport so recover it here.
public final class ServerCalls {
          // Safe to close the call, because the application has not yet been invoked
    // Non private to avoid synthetic class
 * See the License for the specific language governing permissions and
        }
    }
        method.invoke(request, responseObserver);
   * Adaptor to a bidirectional streaming method.
          // so throwing an exception would not provide a benefit and would increase application
        responseObserver.freeze();
          ServerCallStreamObserverImpl<ReqT, RespT> responseObserver,
import io.grpc.MethodDescriptor;
      completed = true;
  }
        }
  /**
  }
          requestObserver.onError(
   */
              Status.INTERNAL.withDescription(TOO_MANY_REQUESTS),

      if (cancelled) {
   *
    }
      responseObserver.freeze();
          + "during the initial call to the application, before the service returns its "
      implements ServerCallHandler<ReqT, RespT> {
import io.grpc.ServerCallHandler;
    // on responseObserver and then return no-op observer.
        // Request delivery of the next inbound message.

      this.onCancelHandler = onCancelHandler;
        if (this.request != null) {
  }
      public void onCancel() {
    }
        // half-closes.
   * @param method an adaptor to the actual method on the service implementation.
    private boolean aborted = false;
              Status.INTERNAL.withDescription(MISSING_REQUEST),
   *
  }
    return new NoopStreamObserver<>();
        if (responseObserver.onCancelHandler != null) {
    public void setOnReadyThreshold(int numBytes) {

      call.close(Status.OK, new Metadata());
 * you may not use this file except in compliance with the License.
          responseObserver.onReadyHandler.run();
    @Override
    private final boolean serverStreaming;
          // Since we are calling invoke in halfClose we have missed the onReady
      if (trailers != null) {
  public static void asyncUnimplementedUnaryCall(
 */
 *
   */
        requestObserver.onCompleted();
    ServerCallStreamObserverImpl(ServerCall<ReqT, RespT> call, boolean serverStreamingOrBidi) {


     */
  /**

 * You may obtain a copy of the License at
    }
          canInvoke = false;
  }

      @Override
      // Non private to avoid synthetic class
 * limitations under the License.

      if (!sentHeaders) {
    private final class UnaryServerCallListener extends ServerCall.Listener<ReqT> {
      @Override
          // onError would provide notification to the server, we still throw an error since there
    }
      public void onReady() {
      checkState(!frozen, "Cannot alter onReadyHandler after initialization. May only be called "
  }
  }
  /**
        .withDescription(String.format("Method %s is unimplemented",
    private boolean autoRequestEnabled = true;
          responseObserver.cancelled = true;
      }
        }
          "asyncUnaryRequestCall is only for clientSendsOneMessage methods");
  private interface StreamingRequestMethod<ReqT, RespT> {
      ServerStreamingMethod<ReqT, RespT> method) {
        }
          call.request(1);
      call.close(Status.fromThrowable(t), metadata);
  }
  static final String TOO_MANY_REQUESTS = "Too many requests";
  }
  /**
  /**
                  .withDescription("client cancelled")
      UnaryMethod<ReqT, RespT> method) {
          responseObserver.onCancelHandler.run();
      this.serverStreamingOrBidi = serverStreamingOrBidi;
        this.call = call;
   * @param responseObserver on which error will be set.
        call.sendHeaders(new Metadata());
   * Adaptor to a client streaming method.
    public void setCompression(String compression) {
    private boolean frozen;
    private final boolean serverStreamingOrBidi;
   * Adaptor to a server streaming method.
    }
      }
    @Override
              .asRuntimeException();
    return new UnaryServerCallHandler<>(method, true);
      private boolean canInvoke = true;
        this.call = call;
    }
        }
    @Override void invoke(ReqT request, StreamObserver<RespT> responseObserver);


      checkState(!frozen, "Cannot disable auto flow control after initialization");
      BidiStreamingMethod<ReqT, RespT> method) {
    private Runnable onReadyHandler;
      }
