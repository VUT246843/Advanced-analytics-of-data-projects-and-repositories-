                  io.grpc.testing.integration.Messages.SimpleRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(

              .build();
     * <pre>
            new MethodHandlers<

    protected TestServiceBlockingV2Stub build(
    public java.util.Iterator<io.grpc.testing.integration.Messages.StreamingOutputCallResponse> streamingOutputCall(
     * <pre>
          break;
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
     * One request followed by one response. Response has cache control
    }
     * </pre>
    /**
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingOutputCallRequest,
    public io.grpc.testing.integration.Messages.SimpleResponse unaryCall(io.grpc.testing.integration.Messages.SimpleRequest request) throws io.grpc.StatusException {
    @java.lang.Override
                service, METHODID_EMPTY_CALL)))
      new io.grpc.stub.AbstractStub.StubFactory<TestServiceBlockingStub>() {
     * The server returns the payload with client desired type and sizes.
    return getUnaryCallMethod;
      responseType = io.grpc.testing.integration.Messages.StreamingOutputCallResponse.class,
          getChannel(), getCacheableUnaryCallMethod(), getCallOptions(), request);
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Messages.SimpleRequest, io.grpc.testing.integration.Messages.SimpleResponse>newBuilder()
    }
              .setSampledToLocalTracing(true)
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    /**
              .build();
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.SimpleResponse> responseObserver) {
   * <pre>

              .build();
    default void unimplementedCall(io.grpc.testing.integration.EmptyProtos.Empty request,
      fullMethodName = SERVICE_NAME + '/' + "StreamingOutputCall",
    /**
    }
    if ((getStreamingOutputCallMethod = TestServiceGrpc.getStreamingOutputCallMethod) == null) {
        case METHODID_STREAMING_OUTPUT_CALL:
                service, METHODID_UNIMPLEMENTED_CALL)))
                  io.grpc.testing.integration.Messages.StreamingOutputCallRequest.getDefaultInstance()))
              .setSampledToLocalTracing(true)
    io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.EmptyProtos.Empty> getEmptyCallMethod;

    public void unaryCall(io.grpc.testing.integration.Messages.SimpleRequest request,
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   * <pre>
     * <pre>
  }
  private static final int METHODID_FULL_DUPLEX_CALL = 6;
              .setSampledToLocalTracing(true)
     * One request followed by a sequence of responses (streamed download).
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty>) responseObserver);

     * A sequence of requests followed by a sequence of responses.
     * One empty request followed by one empty response.
     * satisfy subsequent requests.
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
              .setSampledToLocalTracing(true)
      responseType = io.grpc.testing.integration.Messages.SimpleResponse.class,
              .addMethod(getUnaryCallMethod())
          return new TestServiceBlockingStub(channel, callOptions);
     * <pre>
   * <pre>
    return getUnimplementedCallMethod;
        }
     * </pre>
          break;
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
  /**
    }
                  io.grpc.testing.integration.Messages.SimpleResponse.getDefaultInstance()))

  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingInputCallRequest,
    /**
     * to test the behavior when clients call unimplemented methods.
          getChannel(), getEmptyCallMethod(), getCallOptions(), request);
     * </pre>
          getChannel().newCall(getEmptyCallMethod(), getCallOptions()), request);
    return getCacheableUnaryCallMethod;
          getChannel(), getCacheableUnaryCallMethod(), getCallOptions(), request);
          getChannel(), getStreamingInputCallMethod(), getCallOptions());

   * performance with various types of payload.
    io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.EmptyProtos.Empty> getUnimplementedCallMethod;
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * <pre>
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUnaryCallMethod(), getCallOptions()), request, responseObserver);
     * </pre>

    public void emptyCall(io.grpc.testing.integration.EmptyProtos.Empty request,
     */
          getChannel(), getStreamingOutputCallMethod(), getCallOptions(), request);
     * </pre>
    default void unaryCall(io.grpc.testing.integration.Messages.SimpleRequest request,
     * </pre>
              .setSampledToLocalTracing(true)
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingOutputCallRequest,
    public io.grpc.testing.integration.EmptyProtos.Empty emptyCall(io.grpc.testing.integration.EmptyProtos.Empty request) throws io.grpc.StatusException {
      requestType = io.grpc.testing.integration.Messages.StreamingOutputCallRequest.class,
          getChannel().newCall(getUnimplementedCallMethod(), getCallOptions()), request, responseObserver);
    if ((getStreamingInputCallMethod = TestServiceGrpc.getStreamingInputCallMethod) == null) {
   * </pre>
        case METHODID_STREAMING_INPUT_CALL:
 * A simple service to test the various types of RPCs and experiment with
  private static final int METHODID_STREAMING_OUTPUT_CALL = 3;
      requestType = io.grpc.testing.integration.EmptyProtos.Empty.class,
     * The server returns the payload with client desired type and sizes.
      return io.grpc.stub.ClientCalls.futureUnaryCall(
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          serviceImpl.unimplementedCall((io.grpc.testing.integration.EmptyProtos.Empty) request,
      fullMethodName = SERVICE_NAME + '/' + "EmptyCall",
      responseType = io.grpc.testing.integration.Messages.StreamingOutputCallResponse.class,
  public interface AsyncService {
     * satisfy subsequent requests.

              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
      extends io.grpc.stub.AbstractBlockingStub<TestServiceBlockingStub> {
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.halfDuplexCall(
   * Creates a new blocking-style stub that supports all types of calls on the service
     * One request followed by one response.
        .addMethod(

        case METHODID_FULL_DUPLEX_CALL:
      this.serviceImpl = serviceImpl;
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStreamingOutputCallMethod(), responseObserver);
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingOutputCallRequest, io.grpc.testing.integration.Messages.StreamingOutputCallResponse> getHalfDuplexCallMethod;
    }
     * <pre>
    /**
     * As one request could lead to multiple responses, this interface
   */
     * <pre>
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.SimpleResponse> responseObserver) {
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "FullDuplexCall"))
      return new TestServiceBlockingStub(channel, callOptions);
    }
   */
     * The server buffers all the client requests and then serves them in order. A
        default:
    public io.grpc.testing.integration.Messages.SimpleResponse unaryCall(io.grpc.testing.integration.Messages.SimpleRequest request) {
    /**
    }
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingOutputCallRequest,
    }
    }
    }
     * <pre>
      synchronized (TestServiceGrpc.class) {
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
      extends io.grpc.stub.AbstractFutureStub<TestServiceFutureStub> {
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Messages.SimpleRequest, io.grpc.testing.integration.Messages.SimpleResponse>newBuilder()
    MethodHandlers(AsyncService serviceImpl, int methodId) {
    if ((getEmptyCallMethod = TestServiceGrpc.getEmptyCallMethod) == null) {
          throw new AssertionError();
     * The server returns the aggregated size of client payload as the result.

                service, METHODID_HALF_DUPLEX_CALL)))
  }
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallResponse>) responseObserver);
                  io.grpc.testing.integration.Messages.StreamingOutputCallRequest.getDefaultInstance()))
import static io.grpc.MethodDescriptor.generateFullMethodName;
    }
   * performance with various types of payload.
     * </pre>
   * performance with various types of payload.

              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UnimplementedCall"))
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
      }
    /**
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
      io.grpc.Channel channel) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
        @java.lang.Override
                  io.grpc.testing.integration.Messages.SimpleResponse.getDefaultInstance()))
     * to test the behavior when clients call unimplemented methods.
     */
     */
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CacheableUnaryCall"))
   * performance with various types of payload.
     * <pre>
          break;
        io.grpc.testing.integration.Messages.SimpleRequest request) {
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.SimpleRequest,
      super(channel, callOptions);
    return getEmptyCallMethod;
          getStreamingOutputCallMethod(),

          serviceImpl.cacheableUnaryCall((io.grpc.testing.integration.Messages.SimpleRequest) request,
  @io.grpc.stub.annotations.RpcMethod(
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.SimpleRequest, io.grpc.testing.integration.Messages.SimpleResponse> getUnaryCallMethod;
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.EmptyProtos.Empty>newBuilder()
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
    /**
     * <pre>
    }
              .setSampledToLocalTracing(true)
   * A simple service to test the various types of RPCs and experiment with
    private TestServiceBlockingV2Stub(

        io.grpc.stub.StreamObserver<Resp> responseObserver) {
     * </pre>
   * <pre>
     * </pre>
  }

              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Messages.StreamingInputCallRequest, io.grpc.testing.integration.Messages.StreamingInputCallResponse>newBuilder()
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
      return io.grpc.stub.ClientCalls.blockingBidiStreamingCall(
   * A simple service to test the various types of RPCs and experiment with
    /**

    /**
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
        public TestServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        io.grpc.testing.integration.Messages.StreamingOutputCallRequest request) {
          TestServiceGrpc.getStreamingInputCallMethod = getStreamingInputCallMethod =
              .build();
     * stream of responses are returned to the client when the server starts with
              .setSampledToLocalTracing(true)
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
     * <pre>
        }
    default io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingInputCallRequest> streamingInputCall(
  }


    }
  }
   * Creates a new async stub that supports all call types for the service
     * </pre>
      }

    /**
                  io.grpc.testing.integration.Messages.StreamingOutputCallResponse.getDefaultInstance()))
    }
    public io.grpc.stub.BlockingClientCall<io.grpc.testing.integration.Messages.StreamingOutputCallRequest, io.grpc.testing.integration.Messages.StreamingOutputCallResponse>
  public static final class TestServiceBlockingStub
      io.grpc.testing.integration.Messages.SimpleResponse> getUnaryCallMethod() {
    }

    /**


              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Messages.StreamingOutputCallRequest, io.grpc.testing.integration.Messages.StreamingOutputCallResponse>newBuilder()
      new io.grpc.stub.AbstractStub.StubFactory<TestServiceBlockingV2Stub>() {
            new MethodHandlers<
     * A sequence of requests with each request served by the server immediately.

    io.grpc.stub.AbstractStub.StubFactory<TestServiceFutureStub> factory =
     * The server returns the aggregated size of client payload as the result.
                service, METHODID_CACHEABLE_UNARY_CALL)))
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
        io.grpc.testing.integration.EmptyProtos.Empty request) {
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.Messages.SimpleResponse> unaryCall(
     * One request followed by one response. Response has cache control
     * <pre>
                  io.grpc.testing.integration.Messages.StreamingInputCallResponse.getDefaultInstance()))
     */
          getChannel(), getStreamingOutputCallMethod(), getCallOptions(), request);
      io.grpc.Channel channel) {
     * One empty request followed by one empty response.
          serviceImpl.streamingOutputCall((io.grpc.testing.integration.Messages.StreamingOutputCallRequest) request,
  @io.grpc.stub.annotations.RpcMethod(
      return new TestServiceBlockingV2Stub(channel, callOptions);
      io.grpc.stub.ClientCalls.asyncUnaryCall(
  }
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.SimpleRequest,
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          io.grpc.stub.ServerCalls.asyncUnaryCall(
     * A sequence of requests with each request served by the server immediately.
    }
          TestServiceGrpc.getUnimplementedCallMethod = getUnimplementedCallMethod =
     * demonstrates the idea of full duplexing.

      implements io.grpc.BindableService, AsyncService {
     * The test server will not implement this method. It will be used

     * As one request could lead to multiple responses, this interface
    if (result == null) {
    if ((getUnaryCallMethod = TestServiceGrpc.getUnaryCallMethod) == null) {
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingInputCallRequest,
  @io.grpc.stub.annotations.RpcMethod(
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCacheableUnaryCallMethod(), responseObserver);
      io.grpc.stub.ClientCalls.asyncUnaryCall(
     * first request.
    default void emptyCall(io.grpc.testing.integration.EmptyProtos.Empty request,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public io.grpc.testing.integration.EmptyProtos.Empty emptyCall(io.grpc.testing.integration.EmptyProtos.Empty request) {
    if ((getUnimplementedCallMethod = TestServiceGrpc.getUnimplementedCallMethod) == null) {
        @java.lang.Override
     */
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.SimpleResponse>) responseObserver);
          getChannel().newCall(getUnimplementedCallMethod(), getCallOptions()), request);
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingOutputCallRequest, io.grpc.testing.integration.Messages.StreamingOutputCallResponse> getFullDuplexCallMethod;
  }
  /**
              .addMethod(getCacheableUnaryCallMethod())
        .addMethod(
     * A sequence of requests followed by one response (streamed upload).
  private static final int METHODID_CACHEABLE_UNARY_CALL = 2;
    @java.lang.SuppressWarnings("unchecked")
    io.grpc.ServiceDescriptor result = serviceDescriptor;
      io.grpc.testing.integration.Messages.StreamingOutputCallResponse> getStreamingOutputCallMethod() {
     */
  }
   * performance with various types of payload.
    public void streamingOutputCall(io.grpc.testing.integration.Messages.StreamingOutputCallRequest request,

     * A sequence of requests followed by a sequence of responses.
     * </pre>
              io.grpc.testing.integration.Messages.StreamingOutputCallResponse>(
              io.grpc.testing.integration.Messages.SimpleResponse>(
     * As one request could lead to multiple responses, this interface
      io.grpc.testing.integration.EmptyProtos.Empty> getEmptyCallMethod() {
              .addMethod(getUnimplementedCallMethod())
     * <pre>
  }
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallResponse>) responseObserver);
      return io.grpc.stub.ClientCalls.futureUnaryCall(
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
     * <pre>
    return getStreamingInputCallMethod;
    }
    public io.grpc.stub.BlockingClientCall<?, io.grpc.testing.integration.Messages.StreamingOutputCallResponse>
     * </pre>
   * </pre>
     * </pre>
        if (result == null) {
     */
     * The server returns the payload with client desired type and sizes.
      }
        case METHODID_CACHEABLE_UNARY_CALL:
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUnaryCallMethod(), responseObserver);
 * <pre>
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getHalfDuplexCallMethod(), responseObserver);
    /**
     * satisfy subsequent requests.
    @java.lang.Override
  private TestServiceGrpc() {}
     * </pre>
    }
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
    }
  /**
  /**
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.SimpleResponse> responseObserver) {

     * </pre>
          io.grpc.stub.ServerCalls.asyncUnaryCall(
    }
          getChannel(), getUnimplementedCallMethod(), getCallOptions(), request);
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UnaryCall"))
     * One request followed by one response. Response has cache control
      io.grpc.testing.integration.Messages.StreamingInputCallResponse> getStreamingInputCallMethod() {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
   * A simple service to test the various types of RPCs and experiment with
     * <pre>
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "HalfDuplexCall"))
              .build();
    }
      switch (methodId) {
     * One empty request followed by one empty response.
      return io.grpc.stub.ClientCalls.futureUnaryCall(
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingInputCallResponse> responseObserver) {
      synchronized (TestServiceGrpc.class) {
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
              .setType(io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
    }
        .addMethod(
                  io.grpc.testing.integration.Messages.SimpleRequest.getDefaultInstance()))
    public void cacheableUnaryCall(io.grpc.testing.integration.Messages.SimpleRequest request,
      return io.grpc.stub.ClientCalls.blockingClientStreamingCall(
   */
    private TestServiceBlockingStub(
    /**
     * headers set such that a caching HTTP proxy (such as GFE) can
     */
    default void streamingOutputCall(io.grpc.testing.integration.Messages.StreamingOutputCallRequest request,
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
      responseType = io.grpc.testing.integration.Messages.StreamingOutputCallResponse.class,
     */
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
   * Base class for the server implementation of the service TestService.
              io.grpc.testing.integration.Messages.StreamingInputCallResponse>(
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {

              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
      return new TestServiceFutureStub(channel, callOptions);
          break;

              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EmptyCall"))
    public io.grpc.stub.StreamObserver<Req> invoke(
     * headers set such that a caching HTTP proxy (such as GFE) can
    }
     * The test server will not implement this method. It will be used
          getChannel().newCall(getCacheableUnaryCallMethod(), getCallOptions()), request);
    /**
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getFullDuplexCallMethod(), responseObserver);
    return getHalfDuplexCallMethod;
              io.grpc.testing.integration.EmptyProtos.Empty,
    /**
    private final int methodId;
    public io.grpc.testing.integration.EmptyProtos.Empty unimplementedCall(io.grpc.testing.integration.EmptyProtos.Empty request) throws io.grpc.StatusException {
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
  }
    @java.lang.Override
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
     * One request followed by a sequence of responses (streamed download).
      };
     */
          getChannel().newCall(getStreamingOutputCallMethod(), getCallOptions()), request, responseObserver);
          getChannel().newCall(getCacheableUnaryCallMethod(), getCallOptions()), request, responseObserver);
    }
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
    }
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
    }
          getChannel(), getUnimplementedCallMethod(), getCallOptions(), request);
     */
    return TestServiceFutureStub.newStub(factory, channel);
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.SimpleResponse> responseObserver) {
    @java.lang.Override
                  io.grpc.testing.integration.Messages.StreamingOutputCallResponse.getDefaultInstance()))
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
      synchronized (TestServiceGrpc.class) {
     * One request followed by one response.
      io.grpc.testing.integration.Messages.StreamingOutputCallResponse> getStreamingOutputCallMethod;
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
  @io.grpc.stub.annotations.RpcMethod(
              .addMethod(getHalfDuplexCallMethod())
     * The test server will not implement this method. It will be used
     * </pre>
     */
  }
    /**
      synchronized (TestServiceGrpc.class) {


    return result;
              io.grpc.testing.integration.Messages.StreamingOutputCallResponse>(
      requestType = io.grpc.testing.integration.EmptyProtos.Empty.class,
    /**
      }
          io.grpc.stub.ServerCalls.asyncClientStreamingCall(
          throw new AssertionError();
     * </pre>

        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallResponse> responseObserver) {
     */
          TestServiceGrpc.getEmptyCallMethod = getEmptyCallMethod =
      io.grpc.testing.integration.EmptyProtos.Empty> getEmptyCallMethod;
    }
      switch (methodId) {
      return io.grpc.stub.ClientCalls.blockingBidiStreamingCall(
     * One request followed by a sequence of responses (streamed download).
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
  public static final class TestServiceBlockingV2Stub
  public static final java.lang.String SERVICE_NAME = "grpc.testing.TestService";
    }
    }
          io.grpc.stub.ServerCalls.asyncUnaryCall(
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
     * <pre>
        }

      }
      super(channel, callOptions);
    }

              .build();
    /**
    @java.lang.Override
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
  /**
     */
      fullMethodName = SERVICE_NAME + '/' + "CacheableUnaryCall",
     * One request followed by one response. Response has cache control
              .build();
        public TestServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * A sequence of requests followed by one response (streamed upload).
     * <pre>
    public void unimplementedCall(io.grpc.testing.integration.EmptyProtos.Empty request,
  private static final int METHODID_HALF_DUPLEX_CALL = 7;
     * A sequence of requests with each request served by the server immediately.
     * </pre>
        if ((getUnaryCallMethod = TestServiceGrpc.getUnaryCallMethod) == null) {
          getHalfDuplexCallMethod(),
    }
     * <pre>
    if ((getHalfDuplexCallMethod = TestServiceGrpc.getHalfDuplexCallMethod) == null) {
    }
   * A simple service to test the various types of RPCs and experiment with
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUnimplementedCallMethod(), responseObserver);
     * The server buffers all the client requests and then serves them in order. A
     * to test the behavior when clients call unimplemented methods.
  // Static method descriptors that strictly reflect the proto.
            new MethodHandlers<
 * </pre>
     * headers set such that a caching HTTP proxy (such as GFE) can
      return io.grpc.stub.ClientCalls.asyncClientStreamingCall(
          getChannel().newCall(getHalfDuplexCallMethod(), getCallOptions()), responseObserver);
     */
      responseType = io.grpc.testing.integration.Messages.SimpleResponse.class,
  @io.grpc.stub.annotations.RpcMethod(
     * <pre>
      super(channel, callOptions);
              io.grpc.testing.integration.Messages.SimpleResponse>(
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(

        if ((getStreamingOutputCallMethod = TestServiceGrpc.getStreamingOutputCallMethod) == null) {
  public static final class TestServiceStub
        }
    }
package io.grpc.testing.integration;
          getChannel(), getFullDuplexCallMethod(), getCallOptions());
          getUnimplementedCallMethod(),
     * to test the behavior when clients call unimplemented methods.
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.SimpleRequest,
      extends io.grpc.stub.AbstractBlockingStub<TestServiceBlockingV2Stub> {
    public io.grpc.testing.integration.Messages.SimpleResponse cacheableUnaryCall(io.grpc.testing.integration.Messages.SimpleRequest request) {
  public static TestServiceFutureStub newFutureStub(
   * A stub to allow clients to do synchronous rpc calls to service TestService.
    public io.grpc.testing.integration.Messages.SimpleResponse cacheableUnaryCall(io.grpc.testing.integration.Messages.SimpleRequest request) throws io.grpc.StatusException {
                service, METHODID_STREAMING_INPUT_CALL)))

     * </pre>
        fullDuplexCall() {
        public TestServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    if ((getCacheableUnaryCallMethod = TestServiceGrpc.getCacheableUnaryCallMethod) == null) {

    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
     * The test server will not implement this method. It will be used
        }
      io.grpc.testing.integration.Messages.SimpleResponse> getUnaryCallMethod;
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallResponse>) responseObserver);
        default:
              io.grpc.testing.integration.Messages.StreamingOutputCallRequest,
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
      responseType = io.grpc.testing.integration.Messages.StreamingInputCallResponse.class,

          getUnaryCallMethod(),
  /**
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
     * satisfy subsequent requests.
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          getFullDuplexCallMethod(),
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.EmptyProtos.Empty> unimplementedCall(
        .addMethod(
    }
   * </pre>
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.fullDuplexCall(
    }
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallResponse> responseObserver) {
  }
      io.grpc.testing.integration.Messages.StreamingOutputCallResponse> getHalfDuplexCallMethod() {
     */
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingInputCallResponse> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getStreamingInputCallMethod(), responseObserver);
     * <pre>
    /**
      fullMethodName = SERVICE_NAME + '/' + "UnaryCall",
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.EmptyProtos.Empty> emptyCall(
        if ((getHalfDuplexCallMethod = TestServiceGrpc.getHalfDuplexCallMethod) == null) {
                  io.grpc.testing.integration.Messages.StreamingInputCallRequest.getDefaultInstance()))
     * </pre>
      fullMethodName = SERVICE_NAME + '/' + "FullDuplexCall",
              io.grpc.testing.integration.Messages.SimpleRequest,

     * satisfy subsequent requests.
    }
      synchronized (TestServiceGrpc.class) {
      }
    }
      synchronized (TestServiceGrpc.class) {
      requestType = io.grpc.testing.integration.Messages.SimpleRequest.class,
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
  @io.grpc.stub.annotations.RpcMethod(
        if ((getUnimplementedCallMethod = TestServiceGrpc.getUnimplementedCallMethod) == null) {
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)

    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
      io.grpc.testing.integration.Messages.SimpleResponse> getCacheableUnaryCallMethod() {

            new MethodHandlers<
          getStreamingInputCallMethod(),
        .addMethod(

   * A simple service to test the various types of RPCs and experiment with
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
        case METHODID_HALF_DUPLEX_CALL:
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
     * demonstrates the idea of full duplexing.

    protected TestServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * <pre>
      }
      synchronized (TestServiceGrpc.class) {
            new MethodHandlers<
     * <pre>
    private TestServiceStub(
     * demonstrates the idea of full duplexing.
  private static final int METHODID_UNIMPLEMENTED_CALL = 4;
@io.grpc.stub.annotations.GrpcGenerated
    }
        if ((getEmptyCallMethod = TestServiceGrpc.getEmptyCallMethod) == null) {
    return getStreamingOutputCallMethod;
        }
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)

              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallResponse> responseObserver) {
     */
    }

     * stream of responses are returned to the client when the server starts with
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.EmptyProtos.Empty>newBuilder()
  /**
      };
  }
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      super(channel, callOptions);
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
  /**
  @io.grpc.stub.annotations.RpcMethod(
    }
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingOutputCallRequest,
                service, METHODID_UNARY_CALL)))
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
        .build();
     */
     */
        case METHODID_EMPTY_CALL:
    @java.lang.Override
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StreamingInputCall"))
     */
    return TestServiceBlockingV2Stub.newStub(factory, channel);

              io.grpc.testing.integration.Messages.StreamingInputCallRequest,
          TestServiceGrpc.getHalfDuplexCallMethod = getHalfDuplexCallMethod =
     */
  public static TestServiceStub newStub(io.grpc.Channel channel) {
     * </pre>
          io.grpc.stub.ServerCalls.asyncUnaryCall(
}
        .addMethod(
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
     * The server buffers all the client requests and then serves them in order. A
     * <pre>
   * A stub to allow clients to do limited synchronous rpc calls to service TestService.
    /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
              .addMethod(getFullDuplexCallMethod())
      new io.grpc.stub.AbstractStub.StubFactory<TestServiceFutureStub>() {
      io.grpc.testing.integration.Messages.SimpleResponse> getCacheableUnaryCallMethod;
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
  }
        }
     * One request followed by one response.
          serviceImpl.emptyCall((io.grpc.testing.integration.EmptyProtos.Empty) request,
     * The server returns the payload with client desired type and sizes.
          serviceImpl.unaryCall((io.grpc.testing.integration.Messages.SimpleRequest) request,

   * <pre>
        .addMethod(
     */
      return io.grpc.stub.ClientCalls.blockingV2ServerStreamingCall(
      this.methodId = methodId;
              io.grpc.testing.integration.Messages.StreamingOutputCallRequest,
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
    protected TestServiceBlockingStub build(
    public io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallRequest> halfDuplexCall(
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
      }
              io.grpc.testing.integration.Messages.SimpleRequest,
     * <pre>
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,

                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    /**
     */
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingOutputCallRequest, io.grpc.testing.integration.Messages.StreamingOutputCallResponse> getStreamingOutputCallMethod;
  @io.grpc.stub.annotations.RpcMethod(
    }
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.streamingInputCall(
      requestType = io.grpc.testing.integration.Messages.StreamingOutputCallRequest.class,
        if ((getStreamingInputCallMethod = TestServiceGrpc.getStreamingInputCallMethod) == null) {
          TestServiceGrpc.getCacheableUnaryCallMethod = getCacheableUnaryCallMethod =
     * </pre>
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(

   */
    }
        }
     * The test server will not implement this method. It will be used

              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.SimpleResponse>) responseObserver);
      io.grpc.testing.integration.Messages.StreamingInputCallResponse> getStreamingInputCallMethod;
          getChannel(), getHalfDuplexCallMethod(), getCallOptions());
                  io.grpc.testing.integration.Messages.StreamingOutputCallRequest.getDefaultInstance()))
        io.grpc.testing.integration.Messages.SimpleRequest request) {
  public static abstract class TestServiceImplBase
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * </pre>

          TestServiceGrpc.getStreamingOutputCallMethod = getStreamingOutputCallMethod =
     * <pre>
          return new TestServiceFutureStub(channel, callOptions);
    io.grpc.stub.AbstractStub.StubFactory<TestServiceBlockingV2Stub> factory =
            new MethodHandlers<
      return new TestServiceStub(channel, callOptions);
              .addMethod(getStreamingInputCallMethod())
      }
      new io.grpc.stub.AbstractStub.StubFactory<TestServiceStub>() {
    public io.grpc.stub.BlockingClientCall<io.grpc.testing.integration.Messages.StreamingInputCallRequest, io.grpc.testing.integration.Messages.StreamingInputCallResponse>
  }
 */

              .setSampledToLocalTracing(true)
     * first request.
          return new TestServiceBlockingV2Stub(channel, callOptions);
        result = serviceDescriptor;
        public TestServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      fullMethodName = SERVICE_NAME + '/' + "StreamingInputCall",
      extends io.grpc.stub.AbstractAsyncStub<TestServiceStub> {
  }
    private final AsyncService serviceImpl;

  public static final class TestServiceFutureStub
      synchronized (TestServiceGrpc.class) {

          getChannel().newCall(getStreamingInputCallMethod(), getCallOptions()), responseObserver);

    protected TestServiceStub build(
    public io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallRequest> fullDuplexCall(

        }
   */
    /**
    }
          getChannel().newCall(getEmptyCallMethod(), getCallOptions()), request, responseObserver);
   * A simple service to test the various types of RPCs and experiment with
     * </pre>
    return TestServiceStub.newStub(factory, channel);
      methodType = io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
        case METHODID_UNIMPLEMENTED_CALL:
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
public final class TestServiceGrpc {

    default io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallRequest> fullDuplexCall(
     * </pre>
          return new TestServiceStub(channel, callOptions);
              .addMethod(getEmptyCallMethod())
    }
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.SimpleRequest, io.grpc.testing.integration.Messages.SimpleResponse> getCacheableUnaryCallMethod;
     * </pre>
 * performance with various types of payload.
    public io.grpc.stub.BlockingClientCall<io.grpc.testing.integration.Messages.StreamingOutputCallRequest, io.grpc.testing.integration.Messages.StreamingOutputCallResponse>
     * <pre>
     * headers set such that a caching HTTP proxy (such as GFE) can
   * A stub to allow clients to do ListenableFuture-style rpc calls to service TestService.
    @java.lang.SuppressWarnings("unchecked")
   * <pre>
  private static final class MethodHandlers<Req, Resp> implements
    }
        }
     * headers set such that a caching HTTP proxy (such as GFE) can
              .build();
      return io.grpc.stub.ClientCalls.blockingUnaryCall(

     * One request followed by a sequence of responses (streamed download).
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
     * One request followed by one response.
   * </pre>
          getEmptyCallMethod(),
              io.grpc.testing.integration.EmptyProtos.Empty>(
  private static final int METHODID_STREAMING_INPUT_CALL = 5;
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.Messages.SimpleResponse> cacheableUnaryCall(
     */
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEmptyCallMethod(), responseObserver);
     * A sequence of requests followed by a sequence of responses.
     * </pre>
      requestType = io.grpc.testing.integration.Messages.SimpleRequest.class,
     * <pre>
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallResponse> responseObserver) {
     * <pre>

                  io.grpc.testing.integration.Messages.StreamingOutputCallResponse.getDefaultInstance()))
              io.grpc.testing.integration.Messages.StreamingOutputCallResponse>(
     * <pre>
          break;

  }
    /**
    /**
    }
        case METHODID_UNARY_CALL:
      responseType = io.grpc.testing.integration.EmptyProtos.Empty.class,
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallResponse> responseObserver) {
     * stream of responses are returned to the client when the server starts with

    /**
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingOutputCallRequest,
    return getFullDuplexCallMethod;
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingOutputCallRequest,
    }
              .build();
        }

     */
  }
     * <pre>
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
     */
              io.grpc.testing.integration.Messages.StreamingOutputCallRequest,
     */
          getChannel().newCall(getUnaryCallMethod(), getCallOptions()), request);
        .addMethod(
     * </pre>
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   */
    io.grpc.stub.AbstractStub.StubFactory<TestServiceStub> factory =
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
        halfDuplexCall() {
     */
      fullMethodName = SERVICE_NAME + '/' + "HalfDuplexCall",
    }
     */
    }

   */
      return TestServiceGrpc.bindService(this);
  /**

    io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingInputCallRequest, io.grpc.testing.integration.Messages.StreamingInputCallResponse> getStreamingInputCallMethod;
        if ((getCacheableUnaryCallMethod = TestServiceGrpc.getCacheableUnaryCallMethod) == null) {
     * <pre>
      synchronized (TestServiceGrpc.class) {
    /**
    }
    default void cacheableUnaryCall(io.grpc.testing.integration.Messages.SimpleRequest request,

     * One request followed by one response.
    /**
      io.grpc.Channel channel) {

        streamingOutputCall(io.grpc.testing.integration.Messages.StreamingOutputCallRequest request) {
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
/**
        @java.lang.Override
      responseType = io.grpc.testing.integration.EmptyProtos.Empty.class,
      };
    }
    public io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingInputCallRequest> streamingInputCall(
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
    /**
              io.grpc.testing.integration.EmptyProtos.Empty,
    if ((getFullDuplexCallMethod = TestServiceGrpc.getFullDuplexCallMethod) == null) {
     */
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Messages.StreamingOutputCallRequest, io.grpc.testing.integration.Messages.StreamingOutputCallResponse>newBuilder()
        }
        @java.lang.Override
    }
          TestServiceGrpc.getUnaryCallMethod = getUnaryCallMethod =
     * One empty request followed by one empty response.
          getCacheableUnaryCallMethod(),
              io.grpc.testing.integration.EmptyProtos.Empty>(
     * to test the behavior when clients call unimplemented methods.
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
     * </pre>
                service, METHODID_STREAMING_OUTPUT_CALL)))


        io.grpc.testing.integration.EmptyProtos.Empty request) {
          TestServiceGrpc.getFullDuplexCallMethod = getFullDuplexCallMethod =
   * A stub to allow clients to do asynchronous rpc calls to service TestService.
     * A sequence of requests followed by one response (streamed upload).
      requestType = io.grpc.testing.integration.Messages.StreamingOutputCallRequest.class,
      fullMethodName = SERVICE_NAME + '/' + "UnimplementedCall",
  }
     * One empty request followed by one empty response.

   */
     */
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
          getChannel(), getUnaryCallMethod(), getCallOptions(), request);
     * The server returns the aggregated size of client payload as the result.
      };
     */
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
  public static TestServiceBlockingStub newBlockingStub(
              .addMethod(getStreamingOutputCallMethod())
   * </pre>

            new MethodHandlers<
                service, METHODID_FULL_DUPLEX_CALL)))
  /**
     * </pre>
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingInputCallResponse>) responseObserver);
    return TestServiceBlockingStub.newStub(factory, channel);

    }

    /**
      io.grpc.testing.integration.Messages.StreamingOutputCallResponse> getHalfDuplexCallMethod;
    private TestServiceFutureStub(
    /**
      }
     * </pre>
   */
     * <pre>

    default io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallRequest> halfDuplexCall(
        if ((getFullDuplexCallMethod = TestServiceGrpc.getFullDuplexCallMethod) == null) {
  }
     * </pre>
     * One request followed by one response. Response has cache control
    io.grpc.stub.AbstractStub.StubFactory<TestServiceBlockingStub> factory =
     * first request.
   * </pre>
   * performance with various types of payload.
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      io.grpc.testing.integration.EmptyProtos.Empty> getUnimplementedCallMethod() {
        }
     */
     * </pre>
  }
    /**
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty>) responseObserver);
            new MethodHandlers<
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Messages.StreamingOutputCallRequest, io.grpc.testing.integration.Messages.StreamingOutputCallResponse>newBuilder()

              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
    }
          getChannel(), getUnaryCallMethod(), getCallOptions(), request);
  public static TestServiceBlockingV2Stub newBlockingV2Stub(
      io.grpc.testing.integration.EmptyProtos.Empty> getUnimplementedCallMethod;
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallResponse> responseObserver) {
    /**

      io.grpc.testing.integration.Messages.StreamingOutputCallResponse> getFullDuplexCallMethod() {

  private static final int METHODID_EMPTY_CALL = 0;
          getChannel().newCall(getFullDuplexCallMethod(), getCallOptions()), responseObserver);
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.SimpleRequest,
      requestType = io.grpc.testing.integration.Messages.StreamingInputCallRequest.class,
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StreamingOutputCall"))
     * <pre>
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
      }
        streamingInputCall() {
          getChannel(), getEmptyCallMethod(), getCallOptions(), request);
    public io.grpc.testing.integration.EmptyProtos.Empty unimplementedCall(io.grpc.testing.integration.EmptyProtos.Empty request) {
      io.grpc.testing.integration.Messages.StreamingOutputCallResponse> getFullDuplexCallMethod;
  private static final int METHODID_UNARY_CALL = 1;
