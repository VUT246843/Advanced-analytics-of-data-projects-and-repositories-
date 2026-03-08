          getChannel(), getHalfDuplexCallMethod(), getCallOptions());
    /**
    io.grpc.stub.AbstractStub.StubFactory<TestServiceBlockingStub> factory =
        .build();
     * satisfy subsequent requests.
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUnaryCallMethod(), responseObserver);
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
        streamingInputCall() {
      super(channel, callOptions);
    /**
     * <pre>
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUnimplementedCallMethod(), responseObserver);
                service, METHODID_UNIMPLEMENTED_CALL)))
    }
      fullMethodName = SERVICE_NAME + '/' + "StreamingInputCall",
      io.grpc.testing.integration.Messages.StreamingInputCallResponse> getStreamingInputCallMethod() {
              .build();
        }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

      extends io.grpc.stub.AbstractAsyncStub<TestServiceStub> {
     * <pre>
          getChannel(), getUnimplementedCallMethod(), getCallOptions(), request);
      requestType = io.grpc.testing.integration.Messages.StreamingOutputCallRequest.class,
  }
     * As one request could lead to multiple responses, this interface
    private final java.lang.String methodName;
      implements io.grpc.BindableService, AsyncService {
          getHalfDuplexCallMethod(),
      synchronized (TestServiceGrpc.class) {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          break;
          getChannel().newCall(getHalfDuplexCallMethod(), getCallOptions()), responseObserver);
   */
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    public void streamingOutputCall(io.grpc.testing.integration.Messages.StreamingOutputCallRequest request,
   * </pre>
      return new TestServiceBlockingV2Stub(channel, callOptions);
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())

  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.SimpleRequest,
     * </pre>
 */
      io.grpc.stub.ClientCalls.asyncUnaryCall(

     * </pre>
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
     * A sequence of requests followed by one response (streamed upload).
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallResponse>) responseObserver);
              .build();
      new io.grpc.stub.AbstractStub.StubFactory<TestServiceBlockingStub>() {
              .build();
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
          break;
     * One empty request followed by one empty response.
    }
              .build();
  @io.grpc.stub.annotations.RpcMethod(
    protected TestServiceBlockingV2Stub build(
public final class TestServiceGrpc {

    public io.grpc.stub.BlockingClientCall<?, io.grpc.testing.integration.Messages.StreamingOutputCallResponse>
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingOutputCallRequest,
        streamingOutputCall(io.grpc.testing.integration.Messages.StreamingOutputCallRequest request) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getFullDuplexCallMethod(), responseObserver);
     * <pre>
          io.grpc.stub.ServerCalls.asyncUnaryCall(
      new io.grpc.stub.AbstractStub.StubFactory<TestServiceStub>() {
            new MethodHandlers<
    }
    }
    return getUnimplementedCallMethod;
     * The server returns the aggregated size of client payload as the result.
      }
     * </pre>
        .addMethod(
    private TestServiceBlockingStub(
    }
  public static final class TestServiceStub
          getChannel(), getEmptyCallMethod(), getCallOptions(), request);
    return getHalfDuplexCallMethod;
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
     * A sequence of requests followed by one response (streamed upload).
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   * </pre>
     * satisfy subsequent requests.
    public io.grpc.stub.BlockingClientCall<io.grpc.testing.integration.Messages.StreamingInputCallRequest, io.grpc.testing.integration.Messages.StreamingInputCallResponse>
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.EmptyProtos.Empty> unimplementedCall(
              .setSchemaDescriptor(new TestServiceMethodDescriptorSupplier("EmptyCall"))
      responseType = io.grpc.testing.integration.Messages.StreamingOutputCallResponse.class,
   * </pre>

      fullMethodName = SERVICE_NAME + '/' + "EmptyCall",
    }
      }
              io.grpc.testing.integration.EmptyProtos.Empty>(
     * stream of responses are returned to the client when the server starts with
     * One request followed by a sequence of responses (streamed download).
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
      io.grpc.testing.integration.Messages.SimpleResponse> getUnaryCallMethod() {
    if ((getStreamingOutputCallMethod = TestServiceGrpc.getStreamingOutputCallMethod) == null) {
          getChannel().newCall(getCacheableUnaryCallMethod(), getCallOptions()), request, responseObserver);
      }
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEmptyCallMethod(), responseObserver);
    }
        if ((getUnimplementedCallMethod = TestServiceGrpc.getUnimplementedCallMethod) == null) {
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
      }
      requestType = io.grpc.testing.integration.Messages.StreamingInputCallRequest.class,
     * </pre>
        if ((getFullDuplexCallMethod = TestServiceGrpc.getFullDuplexCallMethod) == null) {
    }
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StreamingInputCall"))

    return getCacheableUnaryCallMethod;
     */
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
     */
    }
  /**

    if (result == null) {
     * to test the behavior when clients call unimplemented methods.
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingInputCallResponse>) responseObserver);
        case METHODID_FULL_DUPLEX_CALL:
        .addMethod(

              io.grpc.testing.integration.Messages.StreamingOutputCallRequest,
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Messages.StreamingInputCallRequest, io.grpc.testing.integration.Messages.StreamingInputCallResponse>newBuilder()
      return TestServiceGrpc.bindService(this);
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
    public io.grpc.stub.StreamObserver<Req> invoke(
  }
              .setSchemaDescriptor(new TestServiceMethodDescriptorSupplier("StreamingInputCall"))
    }
  }
        public TestServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  }
     */
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(

  }
    /**
   */
    @java.lang.Override
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.EmptyProtos.Empty>newBuilder()

package io.grpc.testing.integration;
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StreamingOutputCall"))
    private TestServiceStub(
          throw new AssertionError();
          getChannel().newCall(getEmptyCallMethod(), getCallOptions()), request, responseObserver);
     * One request followed by a sequence of responses (streamed download).
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Messages.StreamingOutputCallRequest, io.grpc.testing.integration.Messages.StreamingOutputCallResponse>newBuilder()
  }
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)

     * A sequence of requests followed by a sequence of responses.
      }
        .addMethod(
      super(channel, callOptions);
    }


     * <pre>
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.streamingInputCall(

        public TestServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    public void unimplementedCall(io.grpc.testing.integration.EmptyProtos.Empty request,
              .setSampledToLocalTracing(true)
     * </pre>
     */
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(

      return io.grpc.stub.ClientCalls.blockingClientStreamingCall(
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallResponse>) responseObserver);
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
    return getStreamingInputCallMethod;
    if ((getUnaryCallMethod = TestServiceGrpc.getUnaryCallMethod) == null) {
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
   * A stub to allow clients to do ListenableFuture-style rpc calls to service TestService.
    }
                  io.grpc.testing.integration.Messages.StreamingOutputCallRequest.getDefaultInstance()))
      switch (methodId) {
              .build();
  private TestServiceGrpc() {}
   * A stub to allow clients to do asynchronous rpc calls to service TestService.
      return io.grpc.stub.ClientCalls.blockingBidiStreamingCall(
        case METHODID_EMPTY_CALL:
     * first request.
     * <pre>
        .addMethod(

        case METHODID_UNIMPLEMENTED_CALL:
    /**
     * One empty request followed by one empty response.
          getFullDuplexCallMethod(),
      synchronized (TestServiceGrpc.class) {
      synchronized (TestServiceGrpc.class) {
    /**
     * </pre>
        }
     */
    /**
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
    }
      synchronized (TestServiceGrpc.class) {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel().newCall(getEmptyCallMethod(), getCallOptions()), request);
          getChannel().newCall(getStreamingInputCallMethod(), getCallOptions()), responseObserver);
              .setSchemaDescriptor(new TestServiceMethodDescriptorSupplier("FullDuplexCall"))
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
  public static final class TestServiceBlockingV2Stub
     * </pre>
    }
    default void streamingOutputCall(io.grpc.testing.integration.Messages.StreamingOutputCallRequest request,

     * satisfy subsequent requests.
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.SimpleRequest, io.grpc.testing.integration.Messages.SimpleResponse> getCacheableUnaryCallMethod;
   * performance with various types of payload.
      fullMethodName = SERVICE_NAME + '/' + "UnimplementedCall",
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
   * </pre>
      io.grpc.testing.integration.Messages.SimpleResponse> getCacheableUnaryCallMethod;
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallResponse> responseObserver) {
  private static final int METHODID_STREAMING_OUTPUT_CALL = 3;
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
      switch (methodId) {
      requestType = io.grpc.testing.integration.EmptyProtos.Empty.class,
    if ((getHalfDuplexCallMethod = TestServiceGrpc.getHalfDuplexCallMethod) == null) {
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
    public io.grpc.stub.BlockingClientCall<io.grpc.testing.integration.Messages.StreamingOutputCallRequest, io.grpc.testing.integration.Messages.StreamingOutputCallResponse>
              io.grpc.testing.integration.Messages.SimpleResponse>(
        @java.lang.Override
     * headers set such that a caching HTTP proxy (such as GFE) can
        if ((getHalfDuplexCallMethod = TestServiceGrpc.getHalfDuplexCallMethod) == null) {
    TestServiceMethodDescriptorSupplier(java.lang.String methodName) {
     * </pre>
     */
    @java.lang.Override
    }
     * <pre>
     * <pre>
    return getUnaryCallMethod;
  }
      requestType = io.grpc.testing.integration.Messages.SimpleRequest.class,
    public void cacheableUnaryCall(io.grpc.testing.integration.Messages.SimpleRequest request,

     * headers set such that a caching HTTP proxy (such as GFE) can
          serviceImpl.cacheableUnaryCall((io.grpc.testing.integration.Messages.SimpleRequest) request,
     * The test server will not implement this method. It will be used
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
     * demonstrates the idea of full duplexing.
   */
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EmptyCall"))
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
              .setSampledToLocalTracing(true)
  /**
        result = serviceDescriptor;
    /**
              io.grpc.testing.integration.EmptyProtos.Empty,
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "FullDuplexCall"))
          getUnimplementedCallMethod(),
    }
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.SimpleRequest,
    /**
      fullMethodName = SERVICE_NAME + '/' + "StreamingOutputCall",
              io.grpc.testing.integration.Messages.SimpleRequest,
    private TestServiceBlockingV2Stub(
      requestType = io.grpc.testing.integration.Messages.StreamingOutputCallRequest.class,
   * Creates a new async stub that supports all call types for the service
          getChannel().newCall(getUnimplementedCallMethod(), getCallOptions()), request);
      extends TestServiceBaseDescriptorSupplier
    /**
              .setSchemaDescriptor(new TestServiceFileDescriptorSupplier())
     * </pre>
     * satisfy subsequent requests.
     * The server buffers all the client requests and then serves them in order. A
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.SimpleRequest,
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {

     * to test the behavior when clients call unimplemented methods.

        @java.lang.Override
                service, METHODID_STREAMING_OUTPUT_CALL)))
     */
     */
   * Creates a new blocking-style stub that supports all types of calls on the service
              io.grpc.testing.integration.Messages.StreamingOutputCallResponse>(
              .setSchemaDescriptor(new TestServiceMethodDescriptorSupplier("UnimplementedCall"))
        @java.lang.Override
            new MethodHandlers<

              io.grpc.testing.integration.Messages.SimpleRequest,
    default void cacheableUnaryCall(io.grpc.testing.integration.Messages.SimpleRequest request,
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
      methodType = io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
    private final int methodId;
      return getServiceDescriptor().findMethodByName(methodName);
        }

     * One empty request followed by one empty response.
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallResponse> responseObserver) {
        if (result == null) {
     */
  @io.grpc.stub.annotations.RpcMethod(
          io.grpc.stub.ServerCalls.asyncUnaryCall(
   * </pre>
                  io.grpc.testing.integration.Messages.StreamingOutputCallResponse.getDefaultInstance()))

  }
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Messages.SimpleRequest, io.grpc.testing.integration.Messages.SimpleResponse>newBuilder()
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.testing.integration.EmptyProtos.Empty> getUnimplementedCallMethod() {
  }
   */
     * stream of responses are returned to the client when the server starts with
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallResponse> responseObserver) {
     * </pre>
   * performance with various types of payload.
     */
      fullMethodName = SERVICE_NAME + '/' + "UnaryCall",
    }
              io.grpc.testing.integration.EmptyProtos.Empty>(
    }
     * <pre>
    }
  /**
              .setSchemaDescriptor(new TestServiceMethodDescriptorSupplier("UnaryCall"))
    @java.lang.Override
    if ((getCacheableUnaryCallMethod = TestServiceGrpc.getCacheableUnaryCallMethod) == null) {
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty>) responseObserver);
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingInputCallRequest,
     */
      io.grpc.testing.integration.Messages.SimpleResponse> getCacheableUnaryCallMethod() {
   * <pre>
     * The server returns the payload with client desired type and sizes.
     * demonstrates the idea of full duplexing.

     * to test the behavior when clients call unimplemented methods.
     */
        if ((getEmptyCallMethod = TestServiceGrpc.getEmptyCallMethod) == null) {
    }
   * <pre>
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
    public java.util.Iterator<io.grpc.testing.integration.Messages.StreamingOutputCallResponse> streamingOutputCall(
          getUnaryCallMethod(),
              .build();
      new io.grpc.stub.AbstractStub.StubFactory<TestServiceBlockingV2Stub>() {
  public static final class TestServiceBlockingStub
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))

     */
        .addMethod(
     * <pre>
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
     * </pre>
     */
/**
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.Messages.SimpleResponse> cacheableUnaryCall(
     * <pre>
      io.grpc.testing.integration.Messages.StreamingOutputCallResponse> getStreamingOutputCallMethod() {
    if ((getUnimplementedCallMethod = TestServiceGrpc.getUnimplementedCallMethod) == null) {
     * </pre>
     * A sequence of requests with each request served by the server immediately.
        case METHODID_UNARY_CALL:

     */

    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
        default:
    /**
     * One request followed by one response. Response has cache control
              .setSampledToLocalTracing(true)
     * The test server will not implement this method. It will be used
    /**
  public static abstract class TestServiceImplBase
          throw new AssertionError();
    default void unaryCall(io.grpc.testing.integration.Messages.SimpleRequest request,
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStreamingOutputCallMethod(), responseObserver);
          break;
    TestServiceFileDescriptorSupplier() {}
}
     * The server returns the payload with client desired type and sizes.
              .setSampledToLocalTracing(true)
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingInputCallResponse> responseObserver) {
  private static final int METHODID_FULL_DUPLEX_CALL = 6;
  private static abstract class TestServiceBaseDescriptorSupplier
              .setSchemaDescriptor(new TestServiceMethodDescriptorSupplier("CacheableUnaryCall"))
     */
    public io.grpc.testing.integration.Messages.SimpleResponse cacheableUnaryCall(io.grpc.testing.integration.Messages.SimpleRequest request) throws io.grpc.StatusException {
    public io.grpc.testing.integration.Messages.SimpleResponse unaryCall(io.grpc.testing.integration.Messages.SimpleRequest request) {
     * headers set such that a caching HTTP proxy (such as GFE) can
    /**
              io.grpc.testing.integration.Messages.StreamingOutputCallRequest,
     * headers set such that a caching HTTP proxy (such as GFE) can
    /**
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingInputCallResponse> responseObserver) {

      return io.grpc.stub.ClientCalls.blockingBidiStreamingCall(
    return result;
            new MethodHandlers<
     * One request followed by one response. Response has cache control
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
     * first request.
     * One request followed by one response.
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
    }

     * One request followed by one response.
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CacheableUnaryCall"))
          getStreamingOutputCallMethod(),
        case METHODID_STREAMING_INPUT_CALL:
     * demonstrates the idea of full duplexing.
     * <pre>
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
   * A stub to allow clients to do limited synchronous rpc calls to service TestService.
            new MethodHandlers<
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Messages.StreamingOutputCallRequest, io.grpc.testing.integration.Messages.StreamingOutputCallResponse>newBuilder()
     * The test server will not implement this method. It will be used
  /**
  /**
        }

          TestServiceGrpc.getUnaryCallMethod = getUnaryCallMethod =
      }

  }

      return io.grpc.stub.ClientCalls.blockingUnaryCall(
  }
        io.grpc.testing.integration.EmptyProtos.Empty request) {
    if ((getEmptyCallMethod = TestServiceGrpc.getEmptyCallMethod) == null) {
              io.grpc.testing.integration.Messages.SimpleResponse>(
  /**
     */
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * One request followed by one response. Response has cache control
   * Base class for the server implementation of the service TestService.
                service, METHODID_STREAMING_INPUT_CALL)))
    /**
          return new TestServiceBlockingStub(channel, callOptions);
          getChannel().newCall(getUnaryCallMethod(), getCallOptions()), request);
        fullDuplexCall() {
 * <pre>
    return TestServiceFutureStub.newStub(factory, channel);
     */
              .addMethod(getCacheableUnaryCallMethod())
  /**
  private static final int METHODID_CACHEABLE_UNARY_CALL = 2;
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
    public io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingInputCallRequest> streamingInputCall(
     * headers set such that a caching HTTP proxy (such as GFE) can
    }
    }

          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
    }
     * A sequence of requests with each request served by the server immediately.
      io.grpc.stub.ClientCalls.asyncUnaryCall(
     */
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
                service, METHODID_HALF_DUPLEX_CALL)))
    /**
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
    public io.grpc.testing.integration.Messages.SimpleResponse unaryCall(io.grpc.testing.integration.Messages.SimpleRequest request) throws io.grpc.StatusException {
     * <pre>
    }
                  io.grpc.testing.integration.Messages.SimpleResponse.getDefaultInstance()))
      };
                  io.grpc.testing.integration.Messages.StreamingOutputCallRequest.getDefaultInstance()))
                service, METHODID_UNARY_CALL)))
      io.grpc.stub.ClientCalls.asyncUnaryCall(
      extends io.grpc.stub.AbstractBlockingStub<TestServiceBlockingV2Stub> {
              .build();
              io.grpc.testing.integration.Messages.StreamingInputCallResponse>(

      return new TestServiceStub(channel, callOptions);

      return io.grpc.stub.ClientCalls.futureUnaryCall(

     * The test server will not implement this method. It will be used

   * A simple service to test the various types of RPCs and experiment with
  // Static method descriptors that strictly reflect the proto.
          getChannel(), getUnaryCallMethod(), getCallOptions(), request);
            new MethodHandlers<
     * </pre>

     * <pre>
  public static TestServiceBlockingStub newBlockingStub(
      return getFileDescriptor().findServiceByName("TestService");
     * </pre>
    /**
        public TestServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
     * <pre>
     * <pre>
     * </pre>

   * <pre>
        if ((getCacheableUnaryCallMethod = TestServiceGrpc.getCacheableUnaryCallMethod) == null) {
    @java.lang.Override
        }
     * One request followed by one response. Response has cache control
              .build();
     * </pre>
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
    }
              .addMethod(getFullDuplexCallMethod())
    }

      return io.grpc.stub.ClientCalls.futureUnaryCall(
    /**
    return TestServiceBlockingStub.newStub(factory, channel);
   * performance with various types of payload.

    public void unaryCall(io.grpc.testing.integration.Messages.SimpleRequest request,
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UnimplementedCall"))
    public io.grpc.stub.BlockingClientCall<io.grpc.testing.integration.Messages.StreamingOutputCallRequest, io.grpc.testing.integration.Messages.StreamingOutputCallResponse>
     * <pre>
              .addMethod(getHalfDuplexCallMethod())
    return getStreamingOutputCallMethod;
      return io.grpc.stub.ClientCalls.futureUnaryCall(
      io.grpc.testing.integration.Messages.StreamingInputCallResponse> getStreamingInputCallMethod;
      io.grpc.Channel channel) {
          getEmptyCallMethod(),
      synchronized (TestServiceGrpc.class) {
    default io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallRequest> fullDuplexCall(
   */
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
   * A simple service to test the various types of RPCs and experiment with
  }
      };
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
     * One request followed by one response.
      extends TestServiceBaseDescriptorSupplier {
        }
      responseType = io.grpc.testing.integration.EmptyProtos.Empty.class,
                  io.grpc.testing.integration.Messages.SimpleRequest.getDefaultInstance()))
   * performance with various types of payload.
          serviceImpl.emptyCall((io.grpc.testing.integration.EmptyProtos.Empty) request,
    @java.lang.Override
     * The server returns the aggregated size of client payload as the result.
      requestType = io.grpc.testing.integration.EmptyProtos.Empty.class,
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
        case METHODID_HALF_DUPLEX_CALL:
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
     * <pre>
   * </pre>
  }
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallResponse> responseObserver) {

      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {

    io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingOutputCallRequest, io.grpc.testing.integration.Messages.StreamingOutputCallResponse> getFullDuplexCallMethod;
      synchronized (TestServiceGrpc.class) {
     * </pre>
  /**
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.SimpleRequest, io.grpc.testing.integration.Messages.SimpleResponse> getUnaryCallMethod;
              .addMethod(getUnimplementedCallMethod())
      }
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel().newCall(getFullDuplexCallMethod(), getCallOptions()), responseObserver);
        .addMethod(
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
    /**
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
        }
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.SimpleResponse>) responseObserver);
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    }
      this.methodName = methodName;
     * A sequence of requests followed by one response (streamed upload).
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
  private static final int METHODID_UNARY_CALL = 1;
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallResponse>) responseObserver);
     * <pre>
     * </pre>
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {


     * <pre>
          io.grpc.stub.ServerCalls.asyncUnaryCall(
          getChannel(), getCacheableUnaryCallMethod(), getCallOptions(), request);
     * One request followed by a sequence of responses (streamed download).
    io.grpc.stub.AbstractStub.StubFactory<TestServiceFutureStub> factory =
     * One request followed by one response.
  private static final class MethodHandlers<Req, Resp> implements
        default:
     * One request followed by one response.
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingOutputCallRequest, io.grpc.testing.integration.Messages.StreamingOutputCallResponse> getHalfDuplexCallMethod;
      fullMethodName = SERVICE_NAME + '/' + "FullDuplexCall",
    @java.lang.Override
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingOutputCallRequest,
  public static final class TestServiceFutureStub
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCacheableUnaryCallMethod(), responseObserver);

    io.grpc.ServiceDescriptor result = serviceDescriptor;
  /**
     * <pre>
     */
     */
    /**
    }
          TestServiceGrpc.getCacheableUnaryCallMethod = getCacheableUnaryCallMethod =
              .setType(io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
  }
      fullMethodName = SERVICE_NAME + '/' + "HalfDuplexCall",
  }

    }
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingOutputCallRequest,
                  io.grpc.testing.integration.Messages.SimpleRequest.getDefaultInstance()))
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        }
  }
    }

      super(channel, callOptions);
     * satisfy subsequent requests.
              .addMethod(getEmptyCallMethod())
    }
              .setSchemaDescriptor(new TestServiceMethodDescriptorSupplier("StreamingOutputCall"))
      io.grpc.testing.integration.EmptyProtos.Empty> getEmptyCallMethod() {
    }
        case METHODID_STREAMING_OUTPUT_CALL:
      synchronized (TestServiceGrpc.class) {
     * As one request could lead to multiple responses, this interface
  /**
    return getFullDuplexCallMethod;
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
                service, METHODID_CACHEABLE_UNARY_CALL)))
     * </pre>

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.Messages.SimpleResponse> unaryCall(
   * <pre>
 * performance with various types of payload.

    /**
      extends io.grpc.stub.AbstractFutureStub<TestServiceFutureStub> {
  }
            new MethodHandlers<
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
  }
    private final AsyncService serviceImpl;
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        .addMethod(
    io.grpc.stub.AbstractStub.StubFactory<TestServiceStub> factory =
                service, METHODID_EMPTY_CALL)))

    /**
          TestServiceGrpc.getHalfDuplexCallMethod = getHalfDuplexCallMethod =
    }
            new MethodHandlers<
      requestType = io.grpc.testing.integration.Messages.StreamingOutputCallRequest.class,
          TestServiceGrpc.getFullDuplexCallMethod = getFullDuplexCallMethod =
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Messages.SimpleRequest, io.grpc.testing.integration.Messages.SimpleResponse>newBuilder()
    /**
      io.grpc.testing.integration.Messages.SimpleResponse> getUnaryCallMethod;
      requestType = io.grpc.testing.integration.Messages.SimpleRequest.class,
  @io.grpc.stub.annotations.RpcMethod(
      return new TestServiceFutureStub(channel, callOptions);
    io.grpc.stub.AbstractStub.StubFactory<TestServiceBlockingV2Stub> factory =
    /**
    MethodHandlers(AsyncService serviceImpl, int methodId) {
      responseType = io.grpc.testing.integration.Messages.StreamingOutputCallResponse.class,
      io.grpc.testing.integration.EmptyProtos.Empty> getUnimplementedCallMethod;
          TestServiceGrpc.getEmptyCallMethod = getEmptyCallMethod =
   * A simple service to test the various types of RPCs and experiment with
    /**
          getChannel().newCall(getStreamingOutputCallMethod(), getCallOptions()), request, responseObserver);
          getChannel(), getCacheableUnaryCallMethod(), getCallOptions(), request);
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingOutputCallRequest,
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UnaryCall"))
          getChannel(), getUnimplementedCallMethod(), getCallOptions(), request);
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.SimpleResponse> responseObserver) {
     * The server returns the payload with client desired type and sizes.
    /**
  public static TestServiceFutureStub newFutureStub(

  @io.grpc.stub.annotations.RpcMethod(
    }
    @java.lang.SuppressWarnings("unchecked")
    }
    public io.grpc.testing.integration.Messages.SimpleResponse cacheableUnaryCall(io.grpc.testing.integration.Messages.SimpleRequest request) {
     */
      this.methodId = methodId;
              io.grpc.testing.integration.Messages.StreamingOutputCallResponse>(
 * A simple service to test the various types of RPCs and experiment with
@io.grpc.stub.annotations.GrpcGenerated
    public void emptyCall(io.grpc.testing.integration.EmptyProtos.Empty request,
     * </pre>
                  io.grpc.testing.integration.Messages.StreamingInputCallRequest.getDefaultInstance()))
    }
     * </pre>
    }
      return io.grpc.stub.ClientCalls.futureUnaryCall(
    }
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "HalfDuplexCall"))
  }
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
  private static final class TestServiceMethodDescriptorSupplier
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getStreamingInputCallMethod(), responseObserver);
          return new TestServiceBlockingV2Stub(channel, callOptions);
    public io.grpc.testing.integration.EmptyProtos.Empty emptyCall(io.grpc.testing.integration.EmptyProtos.Empty request) {
     * One request followed by a sequence of responses (streamed download).
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingInputCallRequest,
    protected TestServiceStub build(
   * <pre>

  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingOutputCallRequest,
  @io.grpc.stub.annotations.RpcMethod(
      synchronized (TestServiceGrpc.class) {
        io.grpc.testing.integration.EmptyProtos.Empty request) {

                  io.grpc.testing.integration.Messages.StreamingOutputCallRequest.getDefaultInstance()))
                  io.grpc.testing.integration.Messages.StreamingOutputCallResponse.getDefaultInstance()))
     * The server buffers all the client requests and then serves them in order. A

     * <pre>
    private TestServiceFutureStub(
    }
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.SimpleResponse>) responseObserver);
     * to test the behavior when clients call unimplemented methods.
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.SimpleRequest,
   * <pre>
     * </pre>
     * <pre>
                  io.grpc.testing.integration.Messages.SimpleResponse.getDefaultInstance()))
    return TestServiceBlockingV2Stub.newStub(factory, channel);
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
                  io.grpc.testing.integration.Messages.StreamingOutputCallResponse.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
          break;
              .setSampledToLocalTracing(true)
    }
    /**
     * As one request could lead to multiple responses, this interface
    }
          serviceImpl.unaryCall((io.grpc.testing.integration.Messages.SimpleRequest) request,
          getChannel(), getStreamingOutputCallMethod(), getCallOptions(), request);
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
   * performance with various types of payload.
        io.grpc.testing.integration.Messages.SimpleRequest request) {
              .setSampledToLocalTracing(true)

     */


    default io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallRequest> halfDuplexCall(

   * A simple service to test the various types of RPCs and experiment with
          TestServiceGrpc.getStreamingInputCallMethod = getStreamingInputCallMethod =
     * One request followed by one response. Response has cache control
     * <pre>
     * <pre>
     * </pre>
              .addMethod(getStreamingOutputCallMethod())
  @io.grpc.stub.annotations.RpcMethod(
      return io.grpc.stub.ClientCalls.blockingV2ServerStreamingCall(
     */
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty>) responseObserver);
              io.grpc.testing.integration.Messages.StreamingOutputCallResponse>(
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.SimpleResponse> responseObserver) {
      };
              io.grpc.testing.integration.Messages.StreamingOutputCallRequest,
          TestServiceGrpc.getUnimplementedCallMethod = getUnimplementedCallMethod =
     * <pre>
        halfDuplexCall() {
     * </pre>
     * </pre>
    }
    }
   */
     */
    /**
    }
   * A simple service to test the various types of RPCs and experiment with
     */
    }
     * The server returns the aggregated size of client payload as the result.

     * first request.
    if ((getStreamingInputCallMethod = TestServiceGrpc.getStreamingInputCallMethod) == null) {
      };
    public io.grpc.testing.integration.EmptyProtos.Empty unimplementedCall(io.grpc.testing.integration.EmptyProtos.Empty request) throws io.grpc.StatusException {
    }
      }
    }
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallResponse> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
    public io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallRequest> halfDuplexCall(
import static io.grpc.MethodDescriptor.generateFullMethodName;
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
  @io.grpc.stub.annotations.RpcMethod(

      extends io.grpc.stub.AbstractBlockingStub<TestServiceBlockingStub> {
    public io.grpc.testing.integration.EmptyProtos.Empty unimplementedCall(io.grpc.testing.integration.EmptyProtos.Empty request) {
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingInputCallRequest, io.grpc.testing.integration.Messages.StreamingInputCallResponse> getStreamingInputCallMethod;

        if ((getStreamingInputCallMethod = TestServiceGrpc.getStreamingInputCallMethod) == null) {
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.SimpleResponse> responseObserver) {
     * The server buffers all the client requests and then serves them in order. A
        }
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.fullDuplexCall(
              .setSampledToLocalTracing(true)
   * A simple service to test the various types of RPCs and experiment with
          getChannel().newCall(getUnaryCallMethod(), getCallOptions()), request, responseObserver);
      io.grpc.testing.integration.EmptyProtos.Empty> getEmptyCallMethod;
      io.grpc.Channel channel) {

              .setSchemaDescriptor(new TestServiceMethodDescriptorSupplier("HalfDuplexCall"))
    }

     * A sequence of requests with each request served by the server immediately.
  }
     * <pre>
     * </pre>
      new io.grpc.stub.AbstractStub.StubFactory<TestServiceFutureStub>() {

    public io.grpc.testing.integration.EmptyProtos.Empty emptyCall(io.grpc.testing.integration.EmptyProtos.Empty request) throws io.grpc.StatusException {
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingOutputCallRequest, io.grpc.testing.integration.Messages.StreamingOutputCallResponse> getStreamingOutputCallMethod;
     */
        io.grpc.testing.integration.Messages.SimpleRequest request) {
      return io.grpc.testing.integration.Test.getDescriptor();
          getChannel(), getFullDuplexCallMethod(), getCallOptions());
     * <pre>

              .addMethod(getStreamingInputCallMethod())
      this.serviceImpl = serviceImpl;
    }
        @java.lang.Override
      }
  public interface AsyncService {
        if ((getStreamingOutputCallMethod = TestServiceGrpc.getStreamingOutputCallMethod) == null) {
     * </pre>
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
    }
  }
      io.grpc.Channel channel) {
          return new TestServiceStub(channel, callOptions);
     */

    if ((getFullDuplexCallMethod = TestServiceGrpc.getFullDuplexCallMethod) == null) {
          getChannel(), getStreamingInputCallMethod(), getCallOptions());
     */
        if ((getUnaryCallMethod = TestServiceGrpc.getUnaryCallMethod) == null) {
                  io.grpc.testing.integration.Messages.StreamingInputCallResponse.getDefaultInstance()))
  private static final int METHODID_HALF_DUPLEX_CALL = 7;
              io.grpc.testing.integration.Messages.StreamingInputCallRequest,
    }
     * </pre>
      io.grpc.testing.integration.Messages.StreamingOutputCallResponse> getFullDuplexCallMethod() {
     * One empty request followed by one empty response.
  private static final int METHODID_STREAMING_INPUT_CALL = 5;
    @java.lang.Override
  private static final class TestServiceFileDescriptorSupplier
  private static final int METHODID_UNIMPLEMENTED_CALL = 4;
    /**


      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
     * <pre>
  private static final int METHODID_EMPTY_CALL = 0;

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      responseType = io.grpc.testing.integration.Messages.StreamingInputCallResponse.class,
        }
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.EmptyProtos.Empty>newBuilder()
          TestServiceGrpc.getStreamingOutputCallMethod = getStreamingOutputCallMethod =
          getChannel(), getEmptyCallMethod(), getCallOptions(), request);
          getChannel(), getUnaryCallMethod(), getCallOptions(), request);
      return io.grpc.stub.ClientCalls.asyncClientStreamingCall(
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.halfDuplexCall(
        public TestServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      responseType = io.grpc.testing.integration.Messages.StreamingOutputCallResponse.class,

        }
      io.grpc.testing.integration.Messages.StreamingOutputCallResponse> getFullDuplexCallMethod;
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
    default void unimplementedCall(io.grpc.testing.integration.EmptyProtos.Empty request,
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getHalfDuplexCallMethod(), responseObserver);
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.EmptyProtos.Empty> emptyCall(
   * performance with various types of payload.
    public io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallRequest> fullDuplexCall(
     * <pre>

              .setSampledToLocalTracing(true)
      io.grpc.testing.integration.Messages.StreamingOutputCallResponse> getStreamingOutputCallMethod;
    io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.EmptyProtos.Empty> getEmptyCallMethod;
     */
   */
      return new TestServiceBlockingStub(channel, callOptions);
    }
      }
              .addMethod(getUnaryCallMethod())
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
    }
     * <pre>
     * </pre>
     * stream of responses are returned to the client when the server starts with
    @java.lang.SuppressWarnings("unchecked")
      fullMethodName = SERVICE_NAME + '/' + "CacheableUnaryCall",
   */
          getChannel().newCall(getCacheableUnaryCallMethod(), getCallOptions()), request);
    /**
    }
     * to test the behavior when clients call unimplemented methods.
    default void emptyCall(io.grpc.testing.integration.EmptyProtos.Empty request,
     * <pre>
      io.grpc.stub.ClientCalls.asyncUnaryCall(
  public static TestServiceStub newStub(io.grpc.Channel channel) {
    /**
     * One empty request followed by one empty response.
    return getEmptyCallMethod;
     */
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Messages.StreamingOutputCallRequest, io.grpc.testing.integration.Messages.StreamingOutputCallResponse>newBuilder()
    @java.lang.Override
          return new TestServiceFutureStub(channel, callOptions);
  public static final java.lang.String SERVICE_NAME = "grpc.testing.TestService";
          io.grpc.stub.ServerCalls.asyncUnaryCall(
    /**
 * </pre>
    }
    return TestServiceStub.newStub(factory, channel);
          getChannel(), getStreamingOutputCallMethod(), getCallOptions(), request);

          serviceImpl.unimplementedCall((io.grpc.testing.integration.EmptyProtos.Empty) request,
     * <pre>
        case METHODID_CACHEABLE_UNARY_CALL:
   */
            new MethodHandlers<
     */
          serviceImpl.streamingOutputCall((io.grpc.testing.integration.Messages.StreamingOutputCallRequest) request,
      io.grpc.testing.integration.Messages.StreamingOutputCallResponse> getHalfDuplexCallMethod;
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallResponse> responseObserver) {
              io.grpc.testing.integration.EmptyProtos.Empty,
  }
    io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.EmptyProtos.Empty> getUnimplementedCallMethod;
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   * A stub to allow clients to do synchronous rpc calls to service TestService.
     * The server returns the payload with client desired type and sizes.
   */
          getStreamingInputCallMethod(),
    /**
  @io.grpc.stub.annotations.RpcMethod(
     * <pre>
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
      super(channel, callOptions);
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingOutputCallRequest,
  }
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.SimpleResponse> responseObserver) {
              .build();
  }
     * </pre>
     * A sequence of requests followed by a sequence of responses.
     * </pre>
      io.grpc.testing.integration.Messages.StreamingOutputCallResponse> getHalfDuplexCallMethod() {
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
        }


        }
                service, METHODID_FULL_DUPLEX_CALL)))
  public static TestServiceBlockingV2Stub newBlockingV2Stub(

    /**
    protected TestServiceBlockingStub build(
     * A sequence of requests followed by a sequence of responses.
    default io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingInputCallRequest> streamingInputCall(

      responseType = io.grpc.testing.integration.Messages.SimpleResponse.class,

      synchronized (TestServiceGrpc.class) {
      }
     * </pre>
        .addMethod(
    }
     * The test server will not implement this method. It will be used
          getChannel().newCall(getUnimplementedCallMethod(), getCallOptions()), request, responseObserver);

        io.grpc.testing.integration.Messages.StreamingOutputCallRequest request) {
          getCacheableUnaryCallMethod(),


      responseType = io.grpc.testing.integration.EmptyProtos.Empty.class,
     * </pre>

              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
      responseType = io.grpc.testing.integration.Messages.SimpleResponse.class,
    protected TestServiceFutureStub build(
          io.grpc.stub.ServerCalls.asyncClientStreamingCall(
     */

    TestServiceBaseDescriptorSupplier() {}
    @java.lang.Override
    }
          break;
