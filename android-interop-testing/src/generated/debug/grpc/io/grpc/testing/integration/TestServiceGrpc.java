     * satisfy subsequent requests.
  }
     * <pre>
    }
     * A sequence of requests with each request served by the server immediately.
    public io.grpc.stub.BlockingClientCall<io.grpc.testing.integration.Messages.StreamingOutputCallRequest, io.grpc.testing.integration.Messages.StreamingOutputCallResponse>
     * </pre>
    return getUnaryCallMethod;
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.SimpleResponse>) responseObserver);
  private static final int METHODID_CACHEABLE_UNARY_CALL = 2;
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallResponse> responseObserver) {
    }
     * A sequence of requests followed by a sequence of responses.
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
    return TestServiceBlockingStub.newStub(factory, channel);
      responseType = io.grpc.testing.integration.Messages.StreamingInputCallResponse.class,
  /**
      }
      io.grpc.testing.integration.Messages.SimpleResponse> getCacheableUnaryCallMethod;
          getChannel(), getUnaryCallMethod(), getCallOptions(), request);
     * The test server will not implement this method. It will be used
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.fullDuplexCall(
        case METHODID_CACHEABLE_UNARY_CALL:
      requestType = io.grpc.testing.integration.Messages.SimpleRequest.class,
     * The server returns the payload with client desired type and sizes.
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallResponse> responseObserver) {
    return TestServiceStub.newStub(factory, channel);
    @java.lang.Override

    }
          serviceImpl.emptyCall((io.grpc.testing.integration.EmptyProtos.Empty) request,
      }
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
                service, METHODID_UNIMPLEMENTED_CALL)))
    if (result == null) {
      io.grpc.testing.integration.Messages.SimpleResponse> getUnaryCallMethod() {
     * to test the behavior when clients call unimplemented methods.
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    /**
      return io.grpc.stub.ClientCalls.futureUnaryCall(
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.SimpleRequest,
     * <pre>
     * <pre>
   * A simple service to test the various types of RPCs and experiment with
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
      io.grpc.Channel channel) {
      switch (methodId) {
  private TestServiceGrpc() {}
  /**
      io.grpc.testing.integration.Messages.SimpleResponse> getCacheableUnaryCallMethod() {

     * The server returns the aggregated size of client payload as the result.
              .build();
      io.grpc.testing.integration.EmptyProtos.Empty> getEmptyCallMethod;
    /**
        }
      io.grpc.stub.ClientCalls.asyncUnaryCall(
      this.serviceImpl = serviceImpl;
      io.grpc.stub.ClientCalls.asyncUnaryCall(
    public io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallRequest> halfDuplexCall(
      fullMethodName = SERVICE_NAME + '/' + "CacheableUnaryCall",
     * headers set such that a caching HTTP proxy (such as GFE) can
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
    }
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingOutputCallRequest,
     * satisfy subsequent requests.
  }
    public io.grpc.stub.StreamObserver<Req> invoke(
      requestType = io.grpc.testing.integration.EmptyProtos.Empty.class,
     * </pre>

     * headers set such that a caching HTTP proxy (such as GFE) can
      };
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UnimplementedCall"))
    /**
  public static TestServiceBlockingStub newBlockingStub(
    }

    @java.lang.Override
     * to test the behavior when clients call unimplemented methods.
     * A sequence of requests followed by a sequence of responses.
     * <pre>
    }
    /**
        .addMethod(
      io.grpc.Channel channel) {
    return getUnimplementedCallMethod;
    public io.grpc.testing.integration.EmptyProtos.Empty unimplementedCall(io.grpc.testing.integration.EmptyProtos.Empty request) throws io.grpc.StatusException {
        }
    return getFullDuplexCallMethod;
              .build();
     * One request followed by one response. Response has cache control
    public io.grpc.testing.integration.Messages.SimpleResponse unaryCall(io.grpc.testing.integration.Messages.SimpleRequest request) {
            new MethodHandlers<
        io.grpc.testing.integration.EmptyProtos.Empty request) {

            new MethodHandlers<
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallResponse> responseObserver) {
     * The server buffers all the client requests and then serves them in order. A
            new MethodHandlers<
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
          getChannel().newCall(getUnaryCallMethod(), getCallOptions()), request, responseObserver);
  public static final java.lang.String SERVICE_NAME = "grpc.testing.TestService";
    /**
    /**
            new MethodHandlers<
          getChannel().newCall(getUnaryCallMethod(), getCallOptions()), request);
   */

   */
            new MethodHandlers<
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingOutputCallRequest,
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingOutputCallRequest,
    /**
     * <pre>
  /**
  private static final int METHODID_FULL_DUPLEX_CALL = 6;
    io.grpc.stub.AbstractStub.StubFactory<TestServiceStub> factory =
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
  }
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Messages.StreamingOutputCallRequest, io.grpc.testing.integration.Messages.StreamingOutputCallResponse>newBuilder()
                service, METHODID_HALF_DUPLEX_CALL)))
        }
    }
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty>) responseObserver);
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallResponse> responseObserver) {
     * <pre>
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * One request followed by one response. Response has cache control
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallResponse>) responseObserver);
   */
    }
      responseType = io.grpc.testing.integration.Messages.SimpleResponse.class,
  public static TestServiceStub newStub(io.grpc.Channel channel) {
    /**
  private static final int METHODID_HALF_DUPLEX_CALL = 7;
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingInputCallRequest, io.grpc.testing.integration.Messages.StreamingInputCallResponse> getStreamingInputCallMethod;
      io.grpc.testing.integration.Messages.StreamingOutputCallResponse> getHalfDuplexCallMethod() {
    }
   */
     * </pre>
   */
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(

   */
   * A simple service to test the various types of RPCs and experiment with
  }
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
        case METHODID_UNARY_CALL:
              .addMethod(getHalfDuplexCallMethod())
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
    }
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.EmptyProtos.Empty>newBuilder()
    /**
          TestServiceGrpc.getEmptyCallMethod = getEmptyCallMethod =
    default io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallRequest> halfDuplexCall(
    }

  }
   * </pre>
    default void cacheableUnaryCall(io.grpc.testing.integration.Messages.SimpleRequest request,
    }
  @io.grpc.stub.annotations.RpcMethod(
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
    io.grpc.stub.AbstractStub.StubFactory<TestServiceBlockingV2Stub> factory =
              .addMethod(getUnaryCallMethod())
          getChannel(), getCacheableUnaryCallMethod(), getCallOptions(), request);
    public void emptyCall(io.grpc.testing.integration.EmptyProtos.Empty request,
      super(channel, callOptions);
     * </pre>
      io.grpc.testing.integration.Messages.StreamingOutputCallResponse> getStreamingOutputCallMethod;
        result = serviceDescriptor;
        }
              io.grpc.testing.integration.Messages.StreamingOutputCallResponse>(
      }
     */
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.SimpleRequest,
      implements io.grpc.BindableService, AsyncService {
      extends io.grpc.stub.AbstractAsyncStub<TestServiceStub> {
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.SimpleResponse> responseObserver) {

    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
    private final AsyncService serviceImpl;
        @java.lang.Override
   */
    /**
    }

              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EmptyCall"))
     * <pre>
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.SimpleResponse> responseObserver) {
     * A sequence of requests followed by one response (streamed upload).
    }
     * As one request could lead to multiple responses, this interface
     * <pre>
          break;

    io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingOutputCallRequest, io.grpc.testing.integration.Messages.StreamingOutputCallResponse> getStreamingOutputCallMethod;
     * </pre>
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.SimpleRequest, io.grpc.testing.integration.Messages.SimpleResponse> getCacheableUnaryCallMethod;
  }
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.Messages.SimpleResponse> cacheableUnaryCall(
      io.grpc.testing.integration.Messages.StreamingOutputCallResponse> getHalfDuplexCallMethod;

          getChannel(), getStreamingOutputCallMethod(), getCallOptions(), request);
     * The test server will not implement this method. It will be used
        }
     * One request followed by one response. Response has cache control
          TestServiceGrpc.getHalfDuplexCallMethod = getHalfDuplexCallMethod =
   */
    /**
    }
      super(channel, callOptions);
/**
    return getHalfDuplexCallMethod;
      synchronized (TestServiceGrpc.class) {
        case METHODID_STREAMING_INPUT_CALL:
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
   * </pre>
      return new TestServiceBlockingStub(channel, callOptions);
      return new TestServiceStub(channel, callOptions);
     */
     * demonstrates the idea of full duplexing.

              io.grpc.testing.integration.Messages.SimpleRequest,
     * One request followed by one response.
                service, METHODID_EMPTY_CALL)))

      io.grpc.testing.integration.Messages.StreamingInputCallResponse> getStreamingInputCallMethod;
              io.grpc.testing.integration.Messages.StreamingOutputCallResponse>(
              .setSampledToLocalTracing(true)
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
   */
    public io.grpc.testing.integration.Messages.SimpleResponse unaryCall(io.grpc.testing.integration.Messages.SimpleRequest request) throws io.grpc.StatusException {
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
     * One request followed by one response. Response has cache control
      extends io.grpc.stub.AbstractBlockingStub<TestServiceBlockingV2Stub> {
              io.grpc.testing.integration.Messages.StreamingOutputCallResponse>(
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEmptyCallMethod(), responseObserver);
          serviceImpl.cacheableUnaryCall((io.grpc.testing.integration.Messages.SimpleRequest) request,
              io.grpc.testing.integration.Messages.StreamingInputCallRequest,
    }
public final class TestServiceGrpc {
    /**

      }
     * One request followed by a sequence of responses (streamed download).
                service, METHODID_STREAMING_OUTPUT_CALL)))
     * <pre>
    protected TestServiceBlockingStub build(
    default void streamingOutputCall(io.grpc.testing.integration.Messages.StreamingOutputCallRequest request,
    }
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingOutputCallRequest, io.grpc.testing.integration.Messages.StreamingOutputCallResponse> getHalfDuplexCallMethod;
              .setType(io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)

              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
     * </pre>

  private static final int METHODID_UNIMPLEMENTED_CALL = 4;
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Messages.SimpleRequest, io.grpc.testing.integration.Messages.SimpleResponse>newBuilder()
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  /**

     * satisfy subsequent requests.
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.EmptyProtos.Empty>newBuilder()
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * <pre>
          getHalfDuplexCallMethod(),
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingInputCallResponse> responseObserver) {
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
      extends io.grpc.stub.AbstractFutureStub<TestServiceFutureStub> {
     * </pre>
        }
     * </pre>
  private static final int METHODID_UNARY_CALL = 1;

              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
    }
          return new TestServiceBlockingStub(channel, callOptions);
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
  }
          getChannel().newCall(getCacheableUnaryCallMethod(), getCallOptions()), request);
                  io.grpc.testing.integration.Messages.StreamingInputCallRequest.getDefaultInstance()))
      return io.grpc.stub.ClientCalls.futureUnaryCall(
      responseType = io.grpc.testing.integration.Messages.StreamingOutputCallResponse.class,
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUnimplementedCallMethod(), responseObserver);
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.SimpleRequest,
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
     * <pre>
    }
    if ((getCacheableUnaryCallMethod = TestServiceGrpc.getCacheableUnaryCallMethod) == null) {
     * to test the behavior when clients call unimplemented methods.
   * A stub to allow clients to do limited synchronous rpc calls to service TestService.
              io.grpc.testing.integration.Messages.StreamingInputCallResponse>(
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
    return getStreamingOutputCallMethod;

          getChannel(), getCacheableUnaryCallMethod(), getCallOptions(), request);
     * One request followed by one response.
        streamingInputCall() {
          return new TestServiceBlockingV2Stub(channel, callOptions);
          getChannel().newCall(getEmptyCallMethod(), getCallOptions()), request);
  @io.grpc.stub.annotations.RpcMethod(
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
  }
    }
      new io.grpc.stub.AbstractStub.StubFactory<TestServiceBlockingV2Stub>() {
      synchronized (TestServiceGrpc.class) {
     */
    }
        if ((getHalfDuplexCallMethod = TestServiceGrpc.getHalfDuplexCallMethod) == null) {
        public TestServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     */

  // Static method descriptors that strictly reflect the proto.
          serviceImpl.streamingOutputCall((io.grpc.testing.integration.Messages.StreamingOutputCallRequest) request,
                service, METHODID_UNARY_CALL)))
    }
      fullMethodName = SERVICE_NAME + '/' + "EmptyCall",
   * <pre>
      }
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
    }
 * performance with various types of payload.
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
    }
package io.grpc.testing.integration;
          return new TestServiceStub(channel, callOptions);
    private TestServiceFutureStub(

      return io.grpc.stub.ClientCalls.blockingV2ServerStreamingCall(
     * </pre>
            new MethodHandlers<
    return result;
    /**
        if ((getFullDuplexCallMethod = TestServiceGrpc.getFullDuplexCallMethod) == null) {
    /**
   * </pre>
    public io.grpc.stub.BlockingClientCall<io.grpc.testing.integration.Messages.StreamingInputCallRequest, io.grpc.testing.integration.Messages.StreamingInputCallResponse>
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
              io.grpc.testing.integration.Messages.StreamingOutputCallRequest,
        case METHODID_FULL_DUPLEX_CALL:

              .setSampledToLocalTracing(true)
  }
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
      new io.grpc.stub.AbstractStub.StubFactory<TestServiceFutureStub>() {
    }
     * As one request could lead to multiple responses, this interface
      io.grpc.testing.integration.EmptyProtos.Empty> getUnimplementedCallMethod() {
     * </pre>
     * </pre>
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
   * performance with various types of payload.
          getChannel(), getFullDuplexCallMethod(), getCallOptions());
    }
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getHalfDuplexCallMethod(), responseObserver);
     * </pre>

     * <pre>
    protected TestServiceFutureStub build(

          TestServiceGrpc.getCacheableUnaryCallMethod = getCacheableUnaryCallMethod =
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
  @io.grpc.stub.annotations.RpcMethod(
    return TestServiceBlockingV2Stub.newStub(factory, channel);
        case METHODID_UNIMPLEMENTED_CALL:
     * </pre>
      responseType = io.grpc.testing.integration.EmptyProtos.Empty.class,

          break;
    }
        if ((getStreamingOutputCallMethod = TestServiceGrpc.getStreamingOutputCallMethod) == null) {
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingOutputCallRequest,
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.streamingInputCall(
      io.grpc.testing.integration.EmptyProtos.Empty> getUnimplementedCallMethod;
      return new TestServiceBlockingV2Stub(channel, callOptions);
        @java.lang.Override
          getChannel(), getStreamingInputCallMethod(), getCallOptions());

  private static final int METHODID_EMPTY_CALL = 0;
      responseType = io.grpc.testing.integration.Messages.StreamingOutputCallResponse.class,
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
     * One empty request followed by one empty response.
      synchronized (TestServiceGrpc.class) {
      synchronized (TestServiceGrpc.class) {

   */
     */
    public io.grpc.testing.integration.Messages.SimpleResponse cacheableUnaryCall(io.grpc.testing.integration.Messages.SimpleRequest request) {
   * performance with various types of payload.
     * headers set such that a caching HTTP proxy (such as GFE) can
              io.grpc.testing.integration.Messages.SimpleRequest,
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
  }
        }
        default:
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Messages.SimpleRequest, io.grpc.testing.integration.Messages.SimpleResponse>newBuilder()
     */
        .addMethod(
                  io.grpc.testing.integration.Messages.StreamingOutputCallResponse.getDefaultInstance()))
  /**
     * </pre>
     * </pre>
    private TestServiceBlockingStub(
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
      extends io.grpc.stub.AbstractBlockingStub<TestServiceBlockingStub> {

    /**
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * One request followed by one response.
 * </pre>
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
          getChannel(), getStreamingOutputCallMethod(), getCallOptions(), request);
    private final int methodId;
   * performance with various types of payload.

        io.grpc.testing.integration.Messages.SimpleRequest request) {
     */
      fullMethodName = SERVICE_NAME + '/' + "StreamingOutputCall",
      }
        if ((getUnaryCallMethod = TestServiceGrpc.getUnaryCallMethod) == null) {
      responseType = io.grpc.testing.integration.Messages.SimpleResponse.class,
    /**
  public static abstract class TestServiceImplBase
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallResponse>) responseObserver);

  /**
    return getStreamingInputCallMethod;
     * <pre>
     */
     * <pre>
     * stream of responses are returned to the client when the server starts with
    protected TestServiceBlockingV2Stub build(
  public static final class TestServiceBlockingV2Stub
     * </pre>
      synchronized (TestServiceGrpc.class) {
      fullMethodName = SERVICE_NAME + '/' + "UnaryCall",

                  io.grpc.testing.integration.Messages.SimpleResponse.getDefaultInstance()))
     * The server buffers all the client requests and then serves them in order. A
      }
   * <pre>
  }
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)

    public java.util.Iterator<io.grpc.testing.integration.Messages.StreamingOutputCallResponse> streamingOutputCall(
   * Base class for the server implementation of the service TestService.
    }
     */
        public TestServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * The server buffers all the client requests and then serves them in order. A
     * first request.
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StreamingOutputCall"))
    }
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UnaryCall"))
        .addMethod(
          getChannel(), getEmptyCallMethod(), getCallOptions(), request);
              .setSampledToLocalTracing(true)
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
     */

          getChannel(), getEmptyCallMethod(), getCallOptions(), request);
      }
        if ((getUnimplementedCallMethod = TestServiceGrpc.getUnimplementedCallMethod) == null) {
    public io.grpc.testing.integration.EmptyProtos.Empty emptyCall(io.grpc.testing.integration.EmptyProtos.Empty request) {
     */
     * </pre>
     */
    }
      responseType = io.grpc.testing.integration.Messages.StreamingOutputCallResponse.class,

      responseType = io.grpc.testing.integration.EmptyProtos.Empty.class,

    /**
        io.grpc.testing.integration.EmptyProtos.Empty request) {
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,

    }
    /**
     * satisfy subsequent requests.
  public interface AsyncService {
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingOutputCallRequest,
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
    }
     */
     * </pre>
        if ((getStreamingInputCallMethod = TestServiceGrpc.getStreamingInputCallMethod) == null) {
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
     */
        public TestServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * </pre>
        }

                  io.grpc.testing.integration.Messages.StreamingOutputCallResponse.getDefaultInstance()))
          serviceImpl.unaryCall((io.grpc.testing.integration.Messages.SimpleRequest) request,
     * The server returns the payload with client desired type and sizes.
     */
  private static final int METHODID_STREAMING_OUTPUT_CALL = 3;
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getFullDuplexCallMethod(), responseObserver);
  }
                  io.grpc.testing.integration.Messages.StreamingOutputCallRequest.getDefaultInstance()))
        case METHODID_EMPTY_CALL:
     * </pre>
      requestType = io.grpc.testing.integration.Messages.StreamingOutputCallRequest.class,
    @java.lang.Override
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
     * stream of responses are returned to the client when the server starts with
    /**
        streamingOutputCall(io.grpc.testing.integration.Messages.StreamingOutputCallRequest request) {
          serviceImpl.unimplementedCall((io.grpc.testing.integration.EmptyProtos.Empty) request,

                service, METHODID_FULL_DUPLEX_CALL)))
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCacheableUnaryCallMethod(), responseObserver);
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
                  io.grpc.testing.integration.Messages.StreamingInputCallResponse.getDefaultInstance()))

     * A sequence of requests with each request served by the server immediately.
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.halfDuplexCall(
    if ((getFullDuplexCallMethod = TestServiceGrpc.getFullDuplexCallMethod) == null) {
          getUnaryCallMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
          getChannel(), getUnimplementedCallMethod(), getCallOptions(), request);
     * A sequence of requests with each request served by the server immediately.
        .build();

    public io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallRequest> fullDuplexCall(
     * first request.
    }
          TestServiceGrpc.getUnaryCallMethod = getUnaryCallMethod =
  @io.grpc.stub.annotations.RpcMethod(
          getChannel().newCall(getStreamingInputCallMethod(), getCallOptions()), responseObserver);
    public void unimplementedCall(io.grpc.testing.integration.EmptyProtos.Empty request,
          getStreamingInputCallMethod(),
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingOutputCallRequest, io.grpc.testing.integration.Messages.StreamingOutputCallResponse> getFullDuplexCallMethod;
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
   * performance with various types of payload.
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUnaryCallMethod(), responseObserver);
     */
        .addMethod(


    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.EmptyProtos.Empty> unimplementedCall(
@io.grpc.stub.annotations.GrpcGenerated
     * One request followed by one response.
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
 */

    io.grpc.ServiceDescriptor result = serviceDescriptor;


     * stream of responses are returned to the client when the server starts with
        @java.lang.Override
        @java.lang.Override
        .addMethod(
     * <pre>
    return TestServiceFutureStub.newStub(factory, channel);
      switch (methodId) {
     */
    default io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallRequest> fullDuplexCall(
      io.grpc.stub.ClientCalls.asyncUnaryCall(

     */
                  io.grpc.testing.integration.Messages.StreamingOutputCallRequest.getDefaultInstance()))
        case METHODID_HALF_DUPLEX_CALL:
    public io.grpc.testing.integration.EmptyProtos.Empty emptyCall(io.grpc.testing.integration.EmptyProtos.Empty request) throws io.grpc.StatusException {
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
   * </pre>
    if ((getHalfDuplexCallMethod = TestServiceGrpc.getHalfDuplexCallMethod) == null) {
   * </pre>
          getEmptyCallMethod(),

  public static final class TestServiceFutureStub
  @io.grpc.stub.annotations.RpcMethod(
        if (result == null) {
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.SimpleRequest,

        }
     * The test server will not implement this method. It will be used
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.SimpleResponse>) responseObserver);
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.SimpleRequest, io.grpc.testing.integration.Messages.SimpleResponse> getUnaryCallMethod;

    @java.lang.Override
    }
    /**
  }
      };
     * <pre>
     * One request followed by a sequence of responses (streamed download).
        .addMethod(
                  io.grpc.testing.integration.Messages.StreamingOutputCallRequest.getDefaultInstance()))
      super(channel, callOptions);
      synchronized (TestServiceGrpc.class) {

                  io.grpc.testing.integration.Messages.SimpleResponse.getDefaultInstance()))
    if ((getUnimplementedCallMethod = TestServiceGrpc.getUnimplementedCallMethod) == null) {
              .build();
  }
     */
     * <pre>
        }
      return io.grpc.stub.ClientCalls.blockingBidiStreamingCall(
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
        case METHODID_STREAMING_OUTPUT_CALL:
      return TestServiceGrpc.bindService(this);
  }
   * performance with various types of payload.
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.Messages.SimpleResponse> unaryCall(
    }
    public void cacheableUnaryCall(io.grpc.testing.integration.Messages.SimpleRequest request,
    }
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingOutputCallRequest,
    if ((getStreamingOutputCallMethod = TestServiceGrpc.getStreamingOutputCallMethod) == null) {
          io.grpc.stub.ServerCalls.asyncClientStreamingCall(
          getChannel().newCall(getCacheableUnaryCallMethod(), getCallOptions()), request, responseObserver);
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
     * <pre>
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Messages.StreamingOutputCallRequest, io.grpc.testing.integration.Messages.StreamingOutputCallResponse>newBuilder()
      io.grpc.testing.integration.Messages.StreamingInputCallResponse> getStreamingInputCallMethod() {
        .addMethod(
    io.grpc.stub.AbstractStub.StubFactory<TestServiceBlockingStub> factory =
                service, METHODID_CACHEABLE_UNARY_CALL)))
              .addMethod(getUnimplementedCallMethod())
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StreamingInputCall"))
            new MethodHandlers<
    io.grpc.stub.AbstractStub.StubFactory<TestServiceFutureStub> factory =
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
      io.grpc.testing.integration.EmptyProtos.Empty> getEmptyCallMethod() {
    }
   * Creates a new async stub that supports all call types for the service
      requestType = io.grpc.testing.integration.Messages.StreamingOutputCallRequest.class,
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * <pre>
     * headers set such that a caching HTTP proxy (such as GFE) can
              .build();
    /**
                  io.grpc.testing.integration.Messages.StreamingOutputCallResponse.getDefaultInstance()))
      fullMethodName = SERVICE_NAME + '/' + "StreamingInputCall",
     * The server returns the aggregated size of client payload as the result.
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
                  io.grpc.testing.integration.Messages.SimpleRequest.getDefaultInstance()))
import static io.grpc.MethodDescriptor.generateFullMethodName;
        }
              .setSampledToLocalTracing(true)
      return io.grpc.stub.ClientCalls.futureUnaryCall(

     * As one request could lead to multiple responses, this interface
     * to test the behavior when clients call unimplemented methods.
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
     * The server returns the payload with client desired type and sizes.
     * <pre>
    /**
      io.grpc.testing.integration.Messages.StreamingOutputCallResponse> getFullDuplexCallMethod() {
    @java.lang.SuppressWarnings("unchecked")
      new io.grpc.stub.AbstractStub.StubFactory<TestServiceStub>() {
   * <pre>
      fullMethodName = SERVICE_NAME + '/' + "HalfDuplexCall",
     */
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
        halfDuplexCall() {
        io.grpc.testing.integration.Messages.StreamingOutputCallRequest request) {
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CacheableUnaryCall"))
          io.grpc.stub.ServerCalls.asyncUnaryCall(
     * <pre>
    default void unimplementedCall(io.grpc.testing.integration.EmptyProtos.Empty request,
 * <pre>
              .addMethod(getFullDuplexCallMethod())
      super(channel, callOptions);
     * <pre>
    }
     * One request followed by a sequence of responses (streamed download).
          break;
    }
    return getEmptyCallMethod;
     * <pre>
      methodType = io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
              io.grpc.testing.integration.EmptyProtos.Empty>(
              .addMethod(getStreamingOutputCallMethod())
     * <pre>
  /**
          getChannel().newCall(getHalfDuplexCallMethod(), getCallOptions()), responseObserver);
      return new TestServiceFutureStub(channel, callOptions);
                  io.grpc.testing.integration.Messages.SimpleRequest.getDefaultInstance()))
    }
          TestServiceGrpc.getFullDuplexCallMethod = getFullDuplexCallMethod =
    @java.lang.Override

      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStreamingOutputCallMethod(), responseObserver);
    /**
     * to test the behavior when clients call unimplemented methods.
    default void emptyCall(io.grpc.testing.integration.EmptyProtos.Empty request,
              .addMethod(getEmptyCallMethod())
   * A stub to allow clients to do synchronous rpc calls to service TestService.
              io.grpc.testing.integration.EmptyProtos.Empty,
     * </pre>
    if ((getEmptyCallMethod = TestServiceGrpc.getEmptyCallMethod) == null) {

     * <pre>

    public io.grpc.testing.integration.Messages.SimpleResponse cacheableUnaryCall(io.grpc.testing.integration.Messages.SimpleRequest request) throws io.grpc.StatusException {
  private static final int METHODID_STREAMING_INPUT_CALL = 5;
    private TestServiceBlockingV2Stub(
          TestServiceGrpc.getUnimplementedCallMethod = getUnimplementedCallMethod =
     * <pre>
              io.grpc.testing.integration.Messages.StreamingOutputCallRequest,
        public TestServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  }
              .build();
          getChannel().newCall(getUnimplementedCallMethod(), getCallOptions()), request);
    }
    io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.EmptyProtos.Empty> getEmptyCallMethod;
     * </pre>
    private TestServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  private static final class MethodHandlers<Req, Resp> implements
          getChannel(), getUnimplementedCallMethod(), getCallOptions(), request);

      }
          getUnimplementedCallMethod(),

          io.grpc.stub.ServerCalls.asyncUnaryCall(
              io.grpc.testing.integration.EmptyProtos.Empty,
     * <pre>
    }
    }
          TestServiceGrpc.getStreamingInputCallMethod = getStreamingInputCallMethod =
     */
     * demonstrates the idea of full duplexing.
          getChannel().newCall(getUnimplementedCallMethod(), getCallOptions()), request, responseObserver);
    }
   * <pre>
        io.grpc.testing.integration.Messages.SimpleRequest request) {

    }
    if ((getUnaryCallMethod = TestServiceGrpc.getUnaryCallMethod) == null) {
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingInputCallRequest,
              .build();
     */
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
     * </pre>
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingInputCallResponse> responseObserver) {
      synchronized (TestServiceGrpc.class) {
     * </pre>
      return io.grpc.stub.ClientCalls.asyncClientStreamingCall(

  }
      };
     * A sequence of requests followed by one response (streamed upload).
     */
     */
      synchronized (TestServiceGrpc.class) {
              .setSampledToLocalTracing(true)
              .build();
    return getCacheableUnaryCallMethod;
    /**
          break;
      io.grpc.testing.integration.Messages.StreamingOutputCallResponse> getStreamingOutputCallMethod() {
    public void streamingOutputCall(io.grpc.testing.integration.Messages.StreamingOutputCallRequest request,

  /**
   * performance with various types of payload.
     * The test server will not implement this method. It will be used
          TestServiceGrpc.getStreamingOutputCallMethod = getStreamingOutputCallMethod =

    /**
     * </pre>
  }
     * One request followed by one response. Response has cache control
     */
     * The server returns the payload with client desired type and sizes.
     */
          getCacheableUnaryCallMethod(),
      requestType = io.grpc.testing.integration.Messages.StreamingOutputCallRequest.class,
        fullDuplexCall() {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
              io.grpc.testing.integration.EmptyProtos.Empty>(
     * first request.
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      io.grpc.testing.integration.Messages.SimpleResponse> getUnaryCallMethod;
     */
        if ((getEmptyCallMethod = TestServiceGrpc.getEmptyCallMethod) == null) {
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
    default io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingInputCallRequest> streamingInputCall(
    /**
  /**
   * A simple service to test the various types of RPCs and experiment with
    /**
     * </pre>
    MethodHandlers(AsyncService serviceImpl, int methodId) {
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
    @java.lang.Override
     * The server returns the aggregated size of client payload as the result.
     * </pre>

              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty>) responseObserver);
   * <pre>
    }
}
              .setSampledToLocalTracing(true)
              .addMethod(getStreamingInputCallMethod())
    public io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingInputCallRequest> streamingInputCall(
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallResponse> responseObserver) {
              .setSampledToLocalTracing(true)
          getChannel(), getUnaryCallMethod(), getCallOptions(), request);
    }
    /**
     * </pre>
          getFullDuplexCallMethod(),
          break;
    /**
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Messages.StreamingOutputCallRequest, io.grpc.testing.integration.Messages.StreamingOutputCallResponse>newBuilder()
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.SimpleResponse> responseObserver) {
  }
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
      }
          throw new AssertionError();
     */
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

     * <pre>
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Messages.StreamingInputCallRequest, io.grpc.testing.integration.Messages.StreamingInputCallResponse>newBuilder()
              io.grpc.testing.integration.Messages.SimpleResponse>(
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
    public io.grpc.testing.integration.EmptyProtos.Empty unimplementedCall(io.grpc.testing.integration.EmptyProtos.Empty request) {
            new MethodHandlers<
      }

              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallResponse>) responseObserver);
     * One empty request followed by one empty response.
    /**
    io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.EmptyProtos.Empty> getUnimplementedCallMethod;
   * <pre>
    /**
  }
        }
          getChannel().newCall(getEmptyCallMethod(), getCallOptions()), request, responseObserver);
              .build();
          io.grpc.stub.ServerCalls.asyncUnaryCall(
     * One empty request followed by one empty response.
     * A sequence of requests followed by a sequence of responses.
 * A simple service to test the various types of RPCs and experiment with
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.StreamingInputCallRequest,
              io.grpc.testing.integration.Messages.StreamingOutputCallRequest,
   * Creates a new blocking-style stub that supports all types of calls on the service
      requestType = io.grpc.testing.integration.Messages.SimpleRequest.class,
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
    public io.grpc.stub.BlockingClientCall<?, io.grpc.testing.integration.Messages.StreamingOutputCallResponse>
    protected TestServiceStub build(
              .setSampledToLocalTracing(true)
    default void unaryCall(io.grpc.testing.integration.Messages.SimpleRequest request,
     * One request followed by a sequence of responses (streamed download).
  public static final class TestServiceStub
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getStreamingInputCallMethod(), responseObserver);
      io.grpc.Channel channel) {
     * </pre>
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {

    }
     * One empty request followed by one empty response.
          getStreamingOutputCallMethod(),
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
   * A stub to allow clients to do asynchronous rpc calls to service TestService.
          getChannel().newCall(getStreamingOutputCallMethod(), getCallOptions()), request, responseObserver);
      synchronized (TestServiceGrpc.class) {
                service, METHODID_STREAMING_INPUT_CALL)))
  /**
      return io.grpc.stub.ClientCalls.blockingBidiStreamingCall(
          throw new AssertionError();

              io.grpc.testing.integration.Messages.SimpleResponse>(
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
              .build();
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * <pre>
    }

    public void unaryCall(io.grpc.testing.integration.Messages.SimpleRequest request,
     */
    }
     * </pre>
      new io.grpc.stub.AbstractStub.StubFactory<TestServiceBlockingStub>() {
  public static TestServiceFutureStub newFutureStub(
        if ((getCacheableUnaryCallMethod = TestServiceGrpc.getCacheableUnaryCallMethod) == null) {
  @io.grpc.stub.annotations.RpcMethod(
     * One request followed by one response.
    }
  public static TestServiceBlockingV2Stub newBlockingV2Stub(
      fullMethodName = SERVICE_NAME + '/' + "FullDuplexCall",
     */
     * One empty request followed by one empty response.

    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
     * A sequence of requests followed by one response (streamed upload).
     * </pre>

        }

          return new TestServiceFutureStub(channel, callOptions);
   * A simple service to test the various types of RPCs and experiment with
  @io.grpc.stub.annotations.RpcMethod(
    /**
    }
      fullMethodName = SERVICE_NAME + '/' + "UnimplementedCall",

      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
      io.grpc.stub.ClientCalls.asyncUnaryCall(
     * <pre>
    /**
              .addMethod(getCacheableUnaryCallMethod())

    }
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
        default:
      requestType = io.grpc.testing.integration.EmptyProtos.Empty.class,
      requestType = io.grpc.testing.integration.Messages.StreamingInputCallRequest.class,
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
    @java.lang.SuppressWarnings("unchecked")
      return io.grpc.stub.ClientCalls.blockingClientStreamingCall(
        .addMethod(
    public io.grpc.stub.BlockingClientCall<io.grpc.testing.integration.Messages.StreamingOutputCallRequest, io.grpc.testing.integration.Messages.StreamingOutputCallResponse>
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))

    }
    if ((getStreamingInputCallMethod = TestServiceGrpc.getStreamingInputCallMethod) == null) {
     * </pre>
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingInputCallResponse>) responseObserver);
          getChannel(), getHalfDuplexCallMethod(), getCallOptions());
     */
     * satisfy subsequent requests.
  }
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "HalfDuplexCall"))
     * </pre>
     * demonstrates the idea of full duplexing.

        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.StreamingOutputCallResponse> responseObserver) {
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.EmptyProtos.Empty> emptyCall(
     * <pre>
      };
     * The test server will not implement this method. It will be used
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.SimpleResponse> responseObserver) {
   * A simple service to test the various types of RPCs and experiment with
   * A stub to allow clients to do ListenableFuture-style rpc calls to service TestService.
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "FullDuplexCall"))
     */
  public static final class TestServiceBlockingStub
     * <pre>
      io.grpc.testing.integration.Messages.StreamingOutputCallResponse> getFullDuplexCallMethod;
   * A simple service to test the various types of RPCs and experiment with
  @io.grpc.stub.annotations.RpcMethod(
      this.methodId = methodId;
     * <pre>
     */
          getChannel().newCall(getFullDuplexCallMethod(), getCallOptions()), responseObserver);

     * headers set such that a caching HTTP proxy (such as GFE) can
   * </pre>
