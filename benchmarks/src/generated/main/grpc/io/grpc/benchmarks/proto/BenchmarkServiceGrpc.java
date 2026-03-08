  }
        io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Messages.SimpleResponse> responseObserver) {
              .setSampledToLocalTracing(true)
        io.grpc.benchmarks.proto.Messages.SimpleRequest request) {
     * </pre>
        io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Messages.SimpleResponse> responseObserver) {
   * Creates a new async stub that supports all call types for the service
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * The server returns the client payload as-is.
     * Should be called streaming ping-pong
              .setSampledToLocalTracing(true)
    @java.lang.Override
    default void unaryCall(io.grpc.benchmarks.proto.Messages.SimpleRequest request,
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {


              .setSchemaDescriptor(new BenchmarkServiceMethodDescriptorSupplier("StreamingCall"))

    protected BenchmarkServiceBlockingV2Stub build(
    default io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Messages.SimpleRequest> streamingBothWays(
     * The server returns the client payload as-is.
  public static abstract class BenchmarkServiceImplBase
              .build();
        .addMethod(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    }
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
          getChannel().newCall(getStreamingFromClientMethod(), getCallOptions()), responseObserver);
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
  /**
              io.grpc.MethodDescriptor.<io.grpc.benchmarks.proto.Messages.SimpleRequest, io.grpc.benchmarks.proto.Messages.SimpleResponse>newBuilder()

              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StreamingFromClient"))
     * Single-sided unbounded streaming from server to client
   * A stub to allow clients to do limited synchronous rpc calls to service BenchmarkService.

  private static volatile io.grpc.MethodDescriptor<io.grpc.benchmarks.proto.Messages.SimpleRequest,
    return getUnaryCallMethod;
        if ((getUnaryCallMethod = BenchmarkServiceGrpc.getUnaryCallMethod) == null) {
  public interface AsyncService {
     * </pre>
    public io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Messages.SimpleRequest> streamingFromClient(

      fullMethodName = SERVICE_NAME + '/' + "StreamingBothWays",
    }
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
     * Two-sided unbounded streaming between server to client
      super(channel, callOptions);
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
    /**
/**
      return io.grpc.stub.ClientCalls.futureUnaryCall(
                  io.grpc.benchmarks.proto.Messages.SimpleRequest.getDefaultInstance()))
              io.grpc.benchmarks.proto.Messages.SimpleResponse>(
      extends io.grpc.stub.AbstractBlockingStub<BenchmarkServiceBlockingV2Stub> {
              (io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Messages.SimpleResponse>) responseObserver);
    private final AsyncService serviceImpl;
     * <pre>
  public static BenchmarkServiceBlockingStub newBlockingStub(
        public BenchmarkServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        }
      switch (methodId) {
          io.grpc.stub.ServerCalls.asyncUnaryCall(
     * Two-sided unbounded streaming between server to client
              (io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Messages.SimpleResponse>) responseObserver);
     * </pre>
    if ((getStreamingCallMethod = BenchmarkServiceGrpc.getStreamingCallMethod) == null) {
      methodType = io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
      }

public final class BenchmarkServiceGrpc {
        streamingCall() {

    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
  private static volatile io.grpc.MethodDescriptor<io.grpc.benchmarks.proto.Messages.SimpleRequest,
      io.grpc.Channel channel) {

              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
        @java.lang.Override
     * <pre>
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UnaryCall"))
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  /**
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
   */
   */
        if ((getStreamingBothWaysMethod = BenchmarkServiceGrpc.getStreamingBothWaysMethod) == null) {
    }
     */
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      super(channel, callOptions);
          getUnaryCallMethod(),
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
    return getStreamingCallMethod;
     * Single-sided unbounded streaming from client to server
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
      }
    }
  }
    }
    return result;
    public void streamingFromServer(io.grpc.benchmarks.proto.Messages.SimpleRequest request,
        public BenchmarkServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      new io.grpc.stub.AbstractStub.StubFactory<BenchmarkServiceBlockingStub>() {
      requestType = io.grpc.benchmarks.proto.Messages.SimpleRequest.class,
        }
    }
        io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Messages.SimpleResponse> responseObserver) {
    @java.lang.Override
      io.grpc.benchmarks.proto.Messages.SimpleResponse> getUnaryCallMethod() {

              io.grpc.MethodDescriptor.<io.grpc.benchmarks.proto.Messages.SimpleRequest, io.grpc.benchmarks.proto.Messages.SimpleResponse>newBuilder()
          getChannel().newCall(getStreamingFromServerMethod(), getCallOptions()), request, responseObserver);
        }
      io.grpc.benchmarks.proto.Messages.SimpleResponse> getStreamingFromClientMethod() {
    /**
    io.grpc.MethodDescriptor<io.grpc.benchmarks.proto.Messages.SimpleRequest, io.grpc.benchmarks.proto.Messages.SimpleResponse> getStreamingFromServerMethod;
     * </pre>
     */
  private static final int METHODID_STREAMING_FROM_SERVER = 1;
     */

   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
    /**
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
  }
          return new BenchmarkServiceBlockingV2Stub(channel, callOptions);
  public static BenchmarkServiceStub newStub(io.grpc.Channel channel) {
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
      synchronized (BenchmarkServiceGrpc.class) {

     * The server repeatedly returns the client payload as-is
              .build();
    /**
    public java.util.Iterator<io.grpc.benchmarks.proto.Messages.SimpleResponse> streamingFromServer(
      return io.grpc.stub.ClientCalls.asyncClientStreamingCall(
    }
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
                service, METHODID_STREAMING_CALL)))

     * One request followed by one response.
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StreamingCall"))

    @java.lang.Override

        .addMethod(
        }
        if ((getStreamingCallMethod = BenchmarkServiceGrpc.getStreamingCallMethod) == null) {
              io.grpc.benchmarks.proto.Messages.SimpleResponse>(
      io.grpc.benchmarks.proto.Messages.SimpleResponse> getStreamingFromServerMethod() {
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
  @io.grpc.stub.annotations.RpcMethod(
     * </pre>
    @java.lang.Override
  public static BenchmarkServiceFutureStub newFutureStub(
        case METHODID_STREAMING_FROM_CLIENT:
        case METHODID_STREAMING_CALL:
    /**
        default:
    private final java.lang.String methodName;
              io.grpc.benchmarks.proto.Messages.SimpleResponse>(

    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
    public io.grpc.stub.StreamObserver<Req> invoke(
    }
              .build();
     * Single-sided unbounded streaming from server to client
      responseType = io.grpc.benchmarks.proto.Messages.SimpleResponse.class,
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
  }
      io.grpc.benchmarks.proto.Messages.SimpleResponse> getUnaryCallMethod;
          getChannel().newCall(getStreamingBothWaysMethod(), getCallOptions()), responseObserver);
    @java.lang.Override
    }
    }
    if ((getStreamingFromServerMethod = BenchmarkServiceGrpc.getStreamingFromServerMethod) == null) {
          getChannel(), getUnaryCallMethod(), getCallOptions(), request);
          BenchmarkServiceGrpc.getStreamingCallMethod = getStreamingCallMethod =
      return getFileDescriptor().findServiceByName("BenchmarkService");
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
     */
      }
      return io.grpc.stub.ClientCalls.blockingClientStreamingCall(
     * </pre>
      };
  /**
     * </pre>
     */
          BenchmarkServiceGrpc.getStreamingFromClientMethod = getStreamingFromClientMethod =
     * </pre>
   */
   */
          getChannel(), getStreamingCallMethod(), getCallOptions());
              .setSchemaDescriptor(new BenchmarkServiceMethodDescriptorSupplier("StreamingFromServer"))
      super(channel, callOptions);
      this.methodId = methodId;

    }
        io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Messages.SimpleResponse> responseObserver) {
    return BenchmarkServiceFutureStub.newStub(factory, channel);
    return getStreamingBothWaysMethod;
     * The server returns the client payload as-is once the client does WritesDone
    @java.lang.SuppressWarnings("unchecked")
    if ((getStreamingBothWaysMethod = BenchmarkServiceGrpc.getStreamingBothWaysMethod) == null) {
              .setType(io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
     * <pre>
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
              io.grpc.benchmarks.proto.Messages.SimpleRequest,
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    private final int methodId;
      io.grpc.Channel channel) {
    }
          break;

          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
    }
  private static final class MethodHandlers<Req, Resp> implements
    private BenchmarkServiceStub(
  public static io.grpc.MethodDescriptor<io.grpc.benchmarks.proto.Messages.SimpleRequest,
  /**
                  io.grpc.benchmarks.proto.Messages.SimpleResponse.getDefaultInstance()))
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StreamingFromServer"))

  public static io.grpc.MethodDescriptor<io.grpc.benchmarks.proto.Messages.SimpleRequest,
    return BenchmarkServiceStub.newStub(factory, channel);
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getStreamingCallMethod(),
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getStreamingCallMethod(), responseObserver);
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    io.grpc.stub.AbstractStub.StubFactory<BenchmarkServiceStub> factory =
  }
     */
      };
    return getStreamingFromClientMethod;
     * <pre>
    protected BenchmarkServiceBlockingStub build(
        streamingFromServer(io.grpc.benchmarks.proto.Messages.SimpleRequest request) {
     */
    io.grpc.stub.AbstractStub.StubFactory<BenchmarkServiceFutureStub> factory =
    io.grpc.MethodDescriptor<io.grpc.benchmarks.proto.Messages.SimpleRequest, io.grpc.benchmarks.proto.Messages.SimpleResponse> getStreamingCallMethod;
    }
     * </pre>
              .setSampledToLocalTracing(true)
     * </pre>
  public static final class BenchmarkServiceFutureStub

  public static io.grpc.MethodDescriptor<io.grpc.benchmarks.proto.Messages.SimpleRequest,
      }
    public void unaryCall(io.grpc.benchmarks.proto.Messages.SimpleRequest request,
    io.grpc.MethodDescriptor<io.grpc.benchmarks.proto.Messages.SimpleRequest, io.grpc.benchmarks.proto.Messages.SimpleResponse> getStreamingFromClientMethod;
      this.methodName = methodName;

              io.grpc.benchmarks.proto.Messages.SimpleRequest,
     * Single-sided unbounded streaming from server to client
      requestType = io.grpc.benchmarks.proto.Messages.SimpleRequest.class,
              .addMethod(getStreamingFromServerMethod())
  // Static method descriptors that strictly reflect the proto.
   * Base class for the server implementation of the service BenchmarkService.
  }
      io.grpc.Channel channel) {
  public static final class BenchmarkServiceBlockingStub
    }

              .setSchemaDescriptor(new BenchmarkServiceFileDescriptorSupplier())
    }
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getStreamingFromClientMethod(), responseObserver);
    }
     * <pre>
          BenchmarkServiceGrpc.getStreamingBothWaysMethod = getStreamingBothWaysMethod =
              .build();
                  io.grpc.benchmarks.proto.Messages.SimpleResponse.getDefaultInstance()))
        .addMethod(
    /**
  }
          getStreamingFromServerMethod(),
  public static io.grpc.MethodDescriptor<io.grpc.benchmarks.proto.Messages.SimpleRequest,
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
    }

    }
     */
      requestType = io.grpc.benchmarks.proto.Messages.SimpleRequest.class,
    }


    default io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Messages.SimpleRequest> streamingFromClient(

    }

    /**
    return BenchmarkServiceBlockingStub.newStub(factory, channel);
     * <pre>
     */
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
                  io.grpc.benchmarks.proto.Messages.SimpleResponse.getDefaultInstance()))
     * Repeated sequence of one request followed by one response.

      io.grpc.benchmarks.proto.Messages.SimpleResponse> getStreamingCallMethod() {
  private static final class BenchmarkServiceMethodDescriptorSupplier
              .addMethod(getStreamingFromClientMethod())
package io.grpc.benchmarks.proto;
  }

    /**
    @java.lang.Override


    if ((getStreamingFromClientMethod = BenchmarkServiceGrpc.getStreamingFromClientMethod) == null) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
  }
      responseType = io.grpc.benchmarks.proto.Messages.SimpleResponse.class,
    }
          serviceImpl.streamingFromServer((io.grpc.benchmarks.proto.Messages.SimpleRequest) request,
      synchronized (BenchmarkServiceGrpc.class) {
        io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Messages.SimpleResponse> responseObserver) {
    }
    @java.lang.SuppressWarnings("unchecked")


        io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Messages.SimpleResponse> responseObserver) {
        io.grpc.benchmarks.proto.Messages.SimpleRequest request) {
    public io.grpc.benchmarks.proto.Messages.SimpleResponse unaryCall(io.grpc.benchmarks.proto.Messages.SimpleRequest request) {
   */
     * <pre>

     * The server returns the client payload as-is once the client does WritesDone
              .addMethod(getStreamingBothWaysMethod())
    }
     * One request followed by one response.
    /**
    default void streamingFromServer(io.grpc.benchmarks.proto.Messages.SimpleRequest request,
        public BenchmarkServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      }
              io.grpc.benchmarks.proto.Messages.SimpleResponse>(
    }
     * One request followed by one response.
     * </pre>
  }
  @io.grpc.stub.annotations.RpcMethod(
      return BenchmarkServiceGrpc.bindService(this);
    protected BenchmarkServiceFutureStub build(
    private BenchmarkServiceBlockingV2Stub(

    /**
        case METHODID_STREAMING_BOTH_WAYS:
    }
        }
    }
     * The server returns the client payload as-is.
          BenchmarkServiceGrpc.getStreamingFromServerMethod = getStreamingFromServerMethod =
          break;
    /**
      io.grpc.benchmarks.proto.Messages.SimpleResponse> getStreamingFromClientMethod;
    @java.lang.Override

    public io.grpc.stub.BlockingClientCall<io.grpc.benchmarks.proto.Messages.SimpleRequest, io.grpc.benchmarks.proto.Messages.SimpleResponse>
          getChannel(), getStreamingFromServerMethod(), getCallOptions(), request);
          throw new AssertionError();
  /**
              .setSchemaDescriptor(new BenchmarkServiceMethodDescriptorSupplier("StreamingFromClient"))
        io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Messages.SimpleResponse> responseObserver) {
     * The server returns the client payload as-is once the client does WritesDone
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
    }
      responseType = io.grpc.benchmarks.proto.Messages.SimpleResponse.class,
    }
          BenchmarkServiceGrpc.getUnaryCallMethod = getUnaryCallMethod =
                  io.grpc.benchmarks.proto.Messages.SimpleResponse.getDefaultInstance()))
  private BenchmarkServiceGrpc() {}
     * The server repeatedly returns the client payload as-is
          getStreamingBothWaysMethod(),
  private static final int METHODID_UNARY_CALL = 0;
  }
  }
              io.grpc.MethodDescriptor.<io.grpc.benchmarks.proto.Messages.SimpleRequest, io.grpc.benchmarks.proto.Messages.SimpleResponse>newBuilder()
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {

          getChannel(), getStreamingFromClientMethod(), getCallOptions());
   */
              io.grpc.benchmarks.proto.Messages.SimpleResponse>(
            new MethodHandlers<
  }
  @io.grpc.stub.annotations.RpcMethod(
        streamingBothWays() {
    default io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Messages.SimpleRequest> streamingCall(
     * <pre>

      return io.grpc.stub.ClientCalls.blockingV2ServerStreamingCall(
   */

     */
  }
      return io.grpc.benchmarks.proto.Services.getDescriptor();
      extends BenchmarkServiceBaseDescriptorSupplier {
              .addMethod(getUnaryCallMethod())
  public static final java.lang.String SERVICE_NAME = "grpc.testing.BenchmarkService";
      }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * The server returns the client payload as-is on each response
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
              io.grpc.benchmarks.proto.Messages.SimpleRequest,
              .setSampledToLocalTracing(true)
          getStreamingFromClientMethod(),
              (io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Messages.SimpleResponse>) responseObserver);
     * <pre>
      responseType = io.grpc.benchmarks.proto.Messages.SimpleResponse.class,
import static io.grpc.MethodDescriptor.generateFullMethodName;
      };
  private static final int METHODID_STREAMING_CALL = 2;
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StreamingBothWays"))
  }
      extends io.grpc.stub.AbstractBlockingStub<BenchmarkServiceBlockingStub> {
   */
      return new BenchmarkServiceFutureStub(channel, callOptions);
    BenchmarkServiceBaseDescriptorSupplier() {}
              .build();
        io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Messages.SimpleResponse> responseObserver) {
     * </pre>
      extends BenchmarkServiceBaseDescriptorSupplier
    @java.lang.Override
      return new BenchmarkServiceBlockingV2Stub(channel, callOptions);
      this.serviceImpl = serviceImpl;
     */
  /**
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.streamingFromClient(
        .build();
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
    }
     * <pre>
     * The server returns the client payload as-is.
    return BenchmarkServiceBlockingV2Stub.newStub(factory, channel);

      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUnaryCallMethod(), responseObserver);
        case METHODID_UNARY_CALL:
    io.grpc.stub.AbstractStub.StubFactory<BenchmarkServiceBlockingStub> factory =
          getChannel(), getUnaryCallMethod(), getCallOptions(), request);
  public static BenchmarkServiceBlockingV2Stub newBlockingV2Stub(
        result = serviceDescriptor;
  }
  /**

     */
     * <pre>
    /**
            new MethodHandlers<
              (io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Messages.SimpleResponse>) responseObserver);
 */
          getChannel(), getStreamingFromServerMethod(), getCallOptions(), request);
      fullMethodName = SERVICE_NAME + '/' + "StreamingFromServer",
          getChannel().newCall(getUnaryCallMethod(), getCallOptions()), request);
            new MethodHandlers<
        if ((getStreamingFromServerMethod = BenchmarkServiceGrpc.getStreamingFromServerMethod) == null) {

  /**
        default:
    /**
              io.grpc.MethodDescriptor.<io.grpc.benchmarks.proto.Messages.SimpleRequest, io.grpc.benchmarks.proto.Messages.SimpleResponse>newBuilder()
}
    if ((getUnaryCallMethod = BenchmarkServiceGrpc.getUnaryCallMethod) == null) {
    /**
     * Single-sided unbounded streaming from client to server
    }
      return new BenchmarkServiceBlockingStub(channel, callOptions);
              .setSchemaDescriptor(new BenchmarkServiceMethodDescriptorSupplier("UnaryCall"))
              io.grpc.benchmarks.proto.Messages.SimpleRequest,
        if (result == null) {
    }

     * <pre>
      fullMethodName = SERVICE_NAME + '/' + "StreamingFromClient",
          return new BenchmarkServiceFutureStub(channel, callOptions);
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.benchmarks.proto.Messages.SimpleResponse> unaryCall(
    /**
      requestType = io.grpc.benchmarks.proto.Messages.SimpleRequest.class,
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
        .addMethod(
    io.grpc.ServiceDescriptor result = serviceDescriptor;
  }
     * <pre>
          return new BenchmarkServiceBlockingStub(channel, callOptions);
      }
     * The server returns the client payload as-is.

  private static volatile io.grpc.MethodDescriptor<io.grpc.benchmarks.proto.Messages.SimpleRequest,
          return new BenchmarkServiceStub(channel, callOptions);
      io.grpc.benchmarks.proto.Messages.SimpleResponse> getStreamingBothWaysMethod() {
     * <pre>
  private static final class BenchmarkServiceFileDescriptorSupplier
    /**

      extends io.grpc.stub.AbstractAsyncStub<BenchmarkServiceStub> {

        @java.lang.Override
    }
  }
     * Single-sided unbounded streaming from server to client
      io.grpc.benchmarks.proto.Messages.SimpleResponse> getStreamingCallMethod;
                service, METHODID_STREAMING_FROM_CLIENT)))
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
  private static final int METHODID_STREAMING_BOTH_WAYS = 4;
      synchronized (BenchmarkServiceGrpc.class) {
   * A stub to allow clients to do ListenableFuture-style rpc calls to service BenchmarkService.
    }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
              .setSchemaDescriptor(new BenchmarkServiceMethodDescriptorSupplier("StreamingBothWays"))
    }
     * The server repeatedly returns the client payload as-is
      io.grpc.benchmarks.proto.Messages.SimpleResponse> getStreamingFromServerMethod;
            new MethodHandlers<
     * <pre>
     * Two-sided unbounded streaming between server to client

     */
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
   * Creates a new blocking-style stub that supports all types of calls on the service
        public BenchmarkServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
              .addMethod(getStreamingCallMethod())
     * Repeated sequence of one request followed by one response.
     * <pre>
          getChannel(), getStreamingBothWaysMethod(), getCallOptions());
          throw new AssertionError();
  private static volatile io.grpc.MethodDescriptor<io.grpc.benchmarks.proto.Messages.SimpleRequest,
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
  public static io.grpc.MethodDescriptor<io.grpc.benchmarks.proto.Messages.SimpleRequest,
        }
     */
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
    protected BenchmarkServiceStub build(
  @io.grpc.stub.annotations.RpcMethod(
        streamingFromClient() {
  public static final class BenchmarkServiceBlockingV2Stub
    }
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
        if ((getStreamingFromClientMethod = BenchmarkServiceGrpc.getStreamingFromClientMethod) == null) {
        io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Messages.SimpleResponse> responseObserver) {

      new io.grpc.stub.AbstractStub.StubFactory<BenchmarkServiceFutureStub>() {
     * </pre>
    private BenchmarkServiceFutureStub(
     */
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
      synchronized (BenchmarkServiceGrpc.class) {
        }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   */
  private static final int METHODID_STREAMING_FROM_CLIENT = 3;
  }
    }
   * A stub to allow clients to do asynchronous rpc calls to service BenchmarkService.
    public io.grpc.stub.BlockingClientCall<io.grpc.benchmarks.proto.Messages.SimpleRequest, io.grpc.benchmarks.proto.Messages.SimpleResponse>
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
     * Single-sided unbounded streaming from client to server
  }
    public io.grpc.stub.BlockingClientCall<?, io.grpc.benchmarks.proto.Messages.SimpleResponse>
    BenchmarkServiceMethodDescriptorSupplier(java.lang.String methodName) {
     * The server returns the client payload as-is on each response
                  io.grpc.benchmarks.proto.Messages.SimpleRequest.getDefaultInstance()))
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
      return io.grpc.stub.ClientCalls.blockingBidiStreamingCall(
        io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Messages.SimpleResponse> responseObserver) {
      };
      return io.grpc.stub.ClientCalls.blockingBidiStreamingCall(
            new MethodHandlers<
          serviceImpl.unaryCall((io.grpc.benchmarks.proto.Messages.SimpleRequest) request,
                service, METHODID_STREAMING_FROM_SERVER)))
        }
     * Repeated sequence of one request followed by one response.
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
     * The server returns the client payload as-is on each response
  /**
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
      super(channel, callOptions);
  public static final class BenchmarkServiceStub
                  io.grpc.benchmarks.proto.Messages.SimpleRequest.getDefaultInstance()))
        @java.lang.Override
        }
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
      fullMethodName = SERVICE_NAME + '/' + "UnaryCall",
     * </pre>
     * <pre>


     * Both sides send the content of their own choice to the other
                  io.grpc.benchmarks.proto.Messages.SimpleRequest.getDefaultInstance()))
  private static abstract class BenchmarkServiceBaseDescriptorSupplier
     * Should be called streaming ping-pong
    public io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Messages.SimpleRequest> streamingCall(
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
    /**
     * Both sides send the content of their own choice to the other

              io.grpc.MethodDescriptor.<io.grpc.benchmarks.proto.Messages.SimpleRequest, io.grpc.benchmarks.proto.Messages.SimpleResponse>newBuilder()
     * </pre>
        case METHODID_STREAMING_FROM_SERVER:
  }
    io.grpc.stub.AbstractStub.StubFactory<BenchmarkServiceBlockingV2Stub> factory =
    io.grpc.MethodDescriptor<io.grpc.benchmarks.proto.Messages.SimpleRequest, io.grpc.benchmarks.proto.Messages.SimpleResponse> getStreamingBothWaysMethod;
   */
     * One request followed by one response.
     */

                  io.grpc.benchmarks.proto.Messages.SimpleRequest.getDefaultInstance()))
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.streamingBothWays(
              (io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Messages.SimpleResponse>) responseObserver);
    }
                service, METHODID_UNARY_CALL)))
      switch (methodId) {
    io.grpc.MethodDescriptor<io.grpc.benchmarks.proto.Messages.SimpleRequest, io.grpc.benchmarks.proto.Messages.SimpleResponse> getUnaryCallMethod;
    BenchmarkServiceFileDescriptorSupplier() {}
                service, METHODID_STREAMING_BOTH_WAYS)))
     * </pre>
              .build();
          io.grpc.stub.ServerCalls.asyncClientStreamingCall(
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
      responseType = io.grpc.benchmarks.proto.Messages.SimpleResponse.class,
        }
  /**
    MethodHandlers(AsyncService serviceImpl, int methodId) {
      synchronized (BenchmarkServiceGrpc.class) {
     * <pre>
    return getStreamingFromServerMethod;
          getChannel().newCall(getStreamingCallMethod(), getCallOptions()), responseObserver);
     * </pre>

     */

        .addMethod(

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

      }
  private static volatile io.grpc.MethodDescriptor<io.grpc.benchmarks.proto.Messages.SimpleRequest,
      implements io.grpc.BindableService, AsyncService {
    }
     */

      synchronized (BenchmarkServiceGrpc.class) {
    private BenchmarkServiceBlockingStub(
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getStreamingBothWaysMethod(), responseObserver);
      io.grpc.benchmarks.proto.Messages.SimpleResponse> getStreamingBothWaysMethod;
                  io.grpc.benchmarks.proto.Messages.SimpleResponse.getDefaultInstance()))

    /**
    if (result == null) {
          getChannel().newCall(getUnaryCallMethod(), getCallOptions()), request, responseObserver);
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStreamingFromServerMethod(), responseObserver);
    @java.lang.Override
   * A stub to allow clients to do synchronous rpc calls to service BenchmarkService.
     * </pre>
        @java.lang.Override


     * Should be called streaming ping-pong
@io.grpc.stub.annotations.GrpcGenerated
      requestType = io.grpc.benchmarks.proto.Messages.SimpleRequest.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public io.grpc.stub.BlockingClientCall<io.grpc.benchmarks.proto.Messages.SimpleRequest, io.grpc.benchmarks.proto.Messages.SimpleResponse>
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.streamingCall(
      return new BenchmarkServiceStub(channel, callOptions);
    public io.grpc.benchmarks.proto.Messages.SimpleResponse unaryCall(io.grpc.benchmarks.proto.Messages.SimpleRequest request) throws io.grpc.StatusException {
     * Both sides send the content of their own choice to the other
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
  @io.grpc.stub.annotations.RpcMethod(
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
    public io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Messages.SimpleRequest> streamingBothWays(

     * The server repeatedly returns the client payload as-is
      new io.grpc.stub.AbstractStub.StubFactory<BenchmarkServiceStub>() {
     * One request followed by one response.
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())

    }
      return getServiceDescriptor().findMethodByName(methodName);
      extends io.grpc.stub.AbstractFutureStub<BenchmarkServiceFutureStub> {
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              io.grpc.benchmarks.proto.Messages.SimpleRequest,
      new io.grpc.stub.AbstractStub.StubFactory<BenchmarkServiceBlockingV2Stub>() {
              .setSampledToLocalTracing(true)
      fullMethodName = SERVICE_NAME + '/' + "StreamingCall",
