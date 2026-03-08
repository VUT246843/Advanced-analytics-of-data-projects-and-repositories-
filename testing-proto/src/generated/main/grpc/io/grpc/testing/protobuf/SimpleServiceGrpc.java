      synchronized (SimpleServiceGrpc.class) {

      fullMethodName = SERVICE_NAME + '/' + "ServerStreamingRpc",
    }
                  io.grpc.testing.protobuf.SimpleRequest.getDefaultInstance()))
        .addMethod(
    io.grpc.ServiceDescriptor result = serviceDescriptor;
     */
     */
      return new SimpleServiceBlockingStub(channel, callOptions);
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
      responseType = io.grpc.testing.protobuf.SimpleResponse.class,
      }
   */
      responseType = io.grpc.testing.protobuf.SimpleResponse.class,
        io.grpc.stub.StreamObserver<io.grpc.testing.protobuf.SimpleResponse> responseObserver) {
   */
      }
              (io.grpc.stub.StreamObserver<io.grpc.testing.protobuf.SimpleResponse>) responseObserver);
      io.grpc.testing.protobuf.SimpleResponse> getUnaryRpcMethod;
          getChannel(), getClientStreamingRpcMethod(), getCallOptions());
    }
        public SimpleServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
              io.grpc.MethodDescriptor.<io.grpc.testing.protobuf.SimpleRequest, io.grpc.testing.protobuf.SimpleResponse>newBuilder()
          serviceImpl.serverStreamingRpc((io.grpc.testing.protobuf.SimpleRequest) request,
   */
  @io.grpc.stub.annotations.RpcMethod(
   * </pre>
  public static io.grpc.MethodDescriptor<io.grpc.testing.protobuf.SimpleRequest,
        .addMethod(
  }
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      synchronized (SimpleServiceGrpc.class) {
              .setType(io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
                service, METHODID_CLIENT_STREAMING_RPC)))
          throw new AssertionError();
      return io.grpc.stub.ClientCalls.futureUnaryCall(
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
      super(channel, callOptions);
              .addMethod(getBidiStreamingRpcMethod())
   * </pre>
        case METHODID_UNARY_RPC:
              io.grpc.testing.protobuf.SimpleResponse>(
      responseType = io.grpc.testing.protobuf.SimpleResponse.class,

    }
  /**
          getChannel(), getBidiStreamingRpcMethod(), getCallOptions());
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
      return SimpleServiceGrpc.bindService(this);
     * Simple bidirectional streaming RPC.
      new io.grpc.stub.AbstractStub.StubFactory<SimpleServiceBlockingStub>() {
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ClientStreamingRpc"))
    io.grpc.stub.AbstractStub.StubFactory<SimpleServiceFutureStub> factory =
    @java.lang.Override

public final class SimpleServiceGrpc {
     * <pre>
      return new SimpleServiceStub(channel, callOptions);
     */
        io.grpc.testing.protobuf.SimpleRequest request) {
                  io.grpc.testing.protobuf.SimpleResponse.getDefaultInstance()))
  private static final int METHODID_BIDI_STREAMING_RPC = 3;
    SimpleServiceBaseDescriptorSupplier() {}
      implements io.grpc.BindableService, AsyncService {
}
        }
  public static io.grpc.MethodDescriptor<io.grpc.testing.protobuf.SimpleRequest,
     * Simple bidirectional streaming RPC.
    public io.grpc.stub.BlockingClientCall<io.grpc.testing.protobuf.SimpleRequest, io.grpc.testing.protobuf.SimpleResponse>

        default:

   */
    private final int methodId;
              .build();
      requestType = io.grpc.testing.protobuf.SimpleRequest.class,
     * <pre>
      extends SimpleServiceBaseDescriptorSupplier {
          getChannel().newCall(getUnaryRpcMethod(), getCallOptions()), request, responseObserver);
              .setSampledToLocalTracing(true)
      io.grpc.testing.protobuf.SimpleResponse> getClientStreamingRpcMethod() {
      requestType = io.grpc.testing.protobuf.SimpleRequest.class,
    public java.util.Iterator<io.grpc.testing.protobuf.SimpleResponse> serverStreamingRpc(
      return io.grpc.stub.ClientCalls.blockingBidiStreamingCall(

      fullMethodName = SERVICE_NAME + '/' + "ClientStreamingRpc",
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
          SimpleServiceGrpc.getClientStreamingRpcMethod = getClientStreamingRpcMethod =
          getChannel().newCall(getUnaryRpcMethod(), getCallOptions()), request);
      this.methodName = methodName;
 * A simple service for test.
    default io.grpc.stub.StreamObserver<io.grpc.testing.protobuf.SimpleRequest> clientStreamingRpc(
        }
        if (result == null) {
          break;

    }
                  io.grpc.testing.protobuf.SimpleRequest.getDefaultInstance()))
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
    }
    }
  @io.grpc.stub.annotations.RpcMethod(
  public static SimpleServiceFutureStub newFutureStub(
      methodType = io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
              .setSampledToLocalTracing(true)
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
        }
      synchronized (SimpleServiceGrpc.class) {

    if ((getBidiStreamingRpcMethod = SimpleServiceGrpc.getBidiStreamingRpcMethod) == null) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
   * A simple service for test.

        serverStreamingRpc(io.grpc.testing.protobuf.SimpleRequest request) {
   * A simple service for test.

        .build();
        bidiStreamingRpc() {
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UnaryRpc"))
     */
    /**
      extends SimpleServiceBaseDescriptorSupplier
        if ((getUnaryRpcMethod = SimpleServiceGrpc.getUnaryRpcMethod) == null) {
  }
     * </pre>
      extends io.grpc.stub.AbstractBlockingStub<SimpleServiceBlockingStub> {

          getUnaryRpcMethod(),
        io.grpc.stub.StreamObserver<io.grpc.testing.protobuf.SimpleResponse> responseObserver) {
     * </pre>
      switch (methodId) {
    return SimpleServiceBlockingStub.newStub(factory, channel);
    private SimpleServiceFutureStub(
      super(channel, callOptions);
  public static io.grpc.MethodDescriptor<io.grpc.testing.protobuf.SimpleRequest,
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(

      io.grpc.Channel channel) {
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
    private SimpleServiceStub(
          getServerStreamingRpcMethod(),

   */
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
              .addMethod(getUnaryRpcMethod())
          SimpleServiceGrpc.getBidiStreamingRpcMethod = getBidiStreamingRpcMethod =
     * </pre>
    SimpleServiceMethodDescriptorSupplier(java.lang.String methodName) {
          io.grpc.stub.ServerCalls.asyncClientStreamingCall(
      io.grpc.testing.protobuf.SimpleResponse> getUnaryRpcMethod() {
      io.grpc.Channel channel) {
     * Simple client-to-server streaming RPC.

/**
  private static final int METHODID_SERVER_STREAMING_RPC = 1;
            new MethodHandlers<
    io.grpc.MethodDescriptor<io.grpc.testing.protobuf.SimpleRequest, io.grpc.testing.protobuf.SimpleResponse> getBidiStreamingRpcMethod;
    io.grpc.stub.AbstractStub.StubFactory<SimpleServiceStub> factory =
              .setSchemaDescriptor(new SimpleServiceMethodDescriptorSupplier("ServerStreamingRpc"))
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
  /**
    io.grpc.MethodDescriptor<io.grpc.testing.protobuf.SimpleRequest, io.grpc.testing.protobuf.SimpleResponse> getServerStreamingRpcMethod;
  }
   * A simple service for test.

    default io.grpc.stub.StreamObserver<io.grpc.testing.protobuf.SimpleRequest> bidiStreamingRpc(
    public io.grpc.stub.StreamObserver<io.grpc.testing.protobuf.SimpleRequest> clientStreamingRpc(
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      switch (methodId) {
  private static final class SimpleServiceMethodDescriptorSupplier
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.bidiStreamingRpc(
     */
   * A stub to allow clients to do limited synchronous rpc calls to service SimpleService.
     * </pre>
 * </pre>


              io.grpc.testing.protobuf.SimpleRequest,
    /**
  }
  public static final class SimpleServiceFutureStub
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)

      this.methodId = methodId;
      responseType = io.grpc.testing.protobuf.SimpleResponse.class,
    @java.lang.Override
        io.grpc.testing.protobuf.SimpleRequest request) {
    if ((getClientStreamingRpcMethod = SimpleServiceGrpc.getClientStreamingRpcMethod) == null) {
    io.grpc.MethodDescriptor<io.grpc.testing.protobuf.SimpleRequest, io.grpc.testing.protobuf.SimpleResponse> getClientStreamingRpcMethod;
          getBidiStreamingRpcMethod(),
    }
    }
          SimpleServiceGrpc.getServerStreamingRpcMethod = getServerStreamingRpcMethod =
    /**
                  io.grpc.testing.protobuf.SimpleRequest.getDefaultInstance()))
                  io.grpc.testing.protobuf.SimpleResponse.getDefaultInstance()))

package io.grpc.testing.protobuf;
   * A simple service for test.
      new io.grpc.stub.AbstractStub.StubFactory<SimpleServiceBlockingV2Stub>() {
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              (io.grpc.stub.StreamObserver<io.grpc.testing.protobuf.SimpleResponse>) responseObserver);
    io.grpc.MethodDescriptor<io.grpc.testing.protobuf.SimpleRequest, io.grpc.testing.protobuf.SimpleResponse> getUnaryRpcMethod;
    return getUnaryRpcMethod;

    private SimpleServiceBlockingV2Stub(
     */
     * <pre>
   */
      return new SimpleServiceBlockingV2Stub(channel, callOptions);
    /**
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
  }
    return SimpleServiceFutureStub.newStub(factory, channel);
  }
        io.grpc.stub.StreamObserver<io.grpc.testing.protobuf.SimpleResponse> responseObserver) {

          return new SimpleServiceBlockingV2Stub(channel, callOptions);
    }

  // Static method descriptors that strictly reflect the proto.
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
          serviceImpl.unaryRpc((io.grpc.testing.protobuf.SimpleRequest) request,
    private final AsyncService serviceImpl;
        public SimpleServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    @java.lang.Override

      io.grpc.testing.protobuf.SimpleResponse> getServerStreamingRpcMethod() {
          getChannel(), getUnaryRpcMethod(), getCallOptions(), request);
        }
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.protobuf.SimpleRequest,
      };
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.clientStreamingRpc(
    }
      fullMethodName = SERVICE_NAME + '/' + "UnaryRpc",
          SimpleServiceGrpc.getUnaryRpcMethod = getUnaryRpcMethod =
    /**
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ServerStreamingRpc"))
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
  public static SimpleServiceStub newStub(io.grpc.Channel channel) {
     * Simple bidirectional streaming RPC.
    /**
  public static SimpleServiceBlockingStub newBlockingStub(
    }
              io.grpc.testing.protobuf.SimpleResponse>(
    protected SimpleServiceStub build(
   * <pre>
      };
   * </pre>
    @java.lang.Override
  private static final class MethodHandlers<Req, Resp> implements
    }
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getServerStreamingRpcMethod(), responseObserver);
              io.grpc.testing.protobuf.SimpleResponse>(
        @java.lang.Override
          return new SimpleServiceFutureStub(channel, callOptions);
   */

      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
     * Simple client-to-server streaming RPC.
      super(channel, callOptions);
     */
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
     * <pre>
   * Base class for the server implementation of the service SimpleService.
              .build();
              .addMethod(getClientStreamingRpcMethod())
     * <pre>
     * Simple unary RPC.
     * Simple server-to-client streaming RPC.

     * </pre>

      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<io.grpc.testing.protobuf.SimpleRequest,
   */
    }
    @java.lang.SuppressWarnings("unchecked")
        io.grpc.stub.StreamObserver<io.grpc.testing.protobuf.SimpleResponse> responseObserver) {
      synchronized (SimpleServiceGrpc.class) {
    io.grpc.stub.AbstractStub.StubFactory<SimpleServiceBlockingV2Stub> factory =
    /**
  public interface AsyncService {
      requestType = io.grpc.testing.protobuf.SimpleRequest.class,
          getChannel(), getServerStreamingRpcMethod(), getCallOptions(), request);
        result = serviceDescriptor;

    public io.grpc.stub.BlockingClientCall<?, io.grpc.testing.protobuf.SimpleResponse>
    }
  /**

    return getClientStreamingRpcMethod;
     * <pre>
    }
     * <pre>
     */
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

      return io.grpc.stub.ClientCalls.blockingV2ServerStreamingCall(
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getClientStreamingRpcMethod(), responseObserver);

    }
        if ((getClientStreamingRpcMethod = SimpleServiceGrpc.getClientStreamingRpcMethod) == null) {
        .addMethod(
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
              io.grpc.testing.protobuf.SimpleRequest,
    }

@io.grpc.stub.annotations.GrpcGenerated
    /**
              .setSampledToLocalTracing(true)
          getChannel().newCall(getBidiStreamingRpcMethod(), getCallOptions()), responseObserver);
  private static final int METHODID_UNARY_RPC = 0;
        }
    if ((getUnaryRpcMethod = SimpleServiceGrpc.getUnaryRpcMethod) == null) {
     * <pre>
        @java.lang.Override
     */
    }

        case METHODID_BIDI_STREAMING_RPC:
  }
     */
   * <pre>
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUnaryRpcMethod(), responseObserver);
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
     * <pre>
    }
     * </pre>
  /**
  }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
              io.grpc.testing.protobuf.SimpleRequest,
     * Simple server-to-client streaming RPC.
    public io.grpc.testing.protobuf.SimpleResponse unaryRpc(io.grpc.testing.protobuf.SimpleRequest request) throws io.grpc.StatusException {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        .addMethod(
    @java.lang.Override
  /**
    public io.grpc.stub.StreamObserver<io.grpc.testing.protobuf.SimpleRequest> bidiStreamingRpc(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    }
              .setSchemaDescriptor(new SimpleServiceMethodDescriptorSupplier("ClientStreamingRpc"))
        case METHODID_CLIENT_STREAMING_RPC:
  }
      new io.grpc.stub.AbstractStub.StubFactory<SimpleServiceStub>() {

      }
     * </pre>
      io.grpc.Channel channel) {
        io.grpc.stub.StreamObserver<io.grpc.testing.protobuf.SimpleResponse> responseObserver) {
  }
    io.grpc.stub.AbstractStub.StubFactory<SimpleServiceBlockingStub> factory =
  }
    public void serverStreamingRpc(io.grpc.testing.protobuf.SimpleRequest request,
     * <pre>
    protected SimpleServiceFutureStub build(
            new MethodHandlers<

              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "BidiStreamingRpc"))
      return io.grpc.stub.ClientCalls.asyncClientStreamingCall(
    public io.grpc.testing.protobuf.SimpleResponse unaryRpc(io.grpc.testing.protobuf.SimpleRequest request) {
  }

      synchronized (SimpleServiceGrpc.class) {
   * A stub to allow clients to do synchronous rpc calls to service SimpleService.
        }
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
    default void serverStreamingRpc(io.grpc.testing.protobuf.SimpleRequest request,
      requestType = io.grpc.testing.protobuf.SimpleRequest.class,
              io.grpc.testing.protobuf.SimpleResponse>(
     * </pre>
    /**
     * Simple client-to-server streaming RPC.

    }
      }
    }
              io.grpc.MethodDescriptor.<io.grpc.testing.protobuf.SimpleRequest, io.grpc.testing.protobuf.SimpleResponse>newBuilder()
              io.grpc.MethodDescriptor.<io.grpc.testing.protobuf.SimpleRequest, io.grpc.testing.protobuf.SimpleResponse>newBuilder()
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * </pre>
     * Simple unary RPC.
      new io.grpc.stub.AbstractStub.StubFactory<SimpleServiceFutureStub>() {
     * </pre>
        @java.lang.Override
    }

  @io.grpc.stub.annotations.RpcMethod(
        io.grpc.stub.StreamObserver<io.grpc.testing.protobuf.SimpleResponse> responseObserver) {
    if (result == null) {

        public SimpleServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            new MethodHandlers<
     * <pre>
      return new SimpleServiceFutureStub(channel, callOptions);
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.protobuf.SimpleRequest,
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
    }
        @java.lang.Override

   * </pre>
  public static final class SimpleServiceStub
  }
      return io.grpc.stub.ClientCalls.blockingClientStreamingCall(
  }
    }
          getChannel(), getServerStreamingRpcMethod(), getCallOptions(), request);
     * </pre>
              io.grpc.testing.protobuf.SimpleRequest,
      };
  /**
        default:
   * A stub to allow clients to do ListenableFuture-style rpc calls to service SimpleService.
  private static abstract class SimpleServiceBaseDescriptorSupplier
    }
  }
     * <pre>
      return getServiceDescriptor().findMethodByName(methodName);
        public SimpleServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.protobuf.SimpleRequest,
                service, METHODID_BIDI_STREAMING_RPC)))
    return SimpleServiceBlockingV2Stub.newStub(factory, channel);
    /**
    private SimpleServiceBlockingStub(
  public static SimpleServiceBlockingV2Stub newBlockingV2Stub(
    /**
    /**
    @java.lang.Override
     * <pre>
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.protobuf.SimpleRequest,
              (io.grpc.stub.StreamObserver<io.grpc.testing.protobuf.SimpleResponse>) responseObserver);
     * </pre>
    }
   * Creates a new blocking-style stub that supports all types of calls on the service
   * A simple service for test.

     */
    }
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
      this.serviceImpl = serviceImpl;
     * <pre>
     */
    /**
    return result;
          getClientStreamingRpcMethod(),
    return SimpleServiceStub.newStub(factory, channel);
   */
          throw new AssertionError();
     */
    SimpleServiceFileDescriptorSupplier() {}
              (io.grpc.stub.StreamObserver<io.grpc.testing.protobuf.SimpleResponse>) responseObserver);
    public void unaryRpc(io.grpc.testing.protobuf.SimpleRequest request,
    /**
        if ((getBidiStreamingRpcMethod = SimpleServiceGrpc.getBidiStreamingRpcMethod) == null) {
    }
  }
    public io.grpc.stub.StreamObserver<Req> invoke(
      };
    }
        io.grpc.stub.StreamObserver<io.grpc.testing.protobuf.SimpleResponse> responseObserver) {
  /**
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(

        if ((getServerStreamingRpcMethod = SimpleServiceGrpc.getServerStreamingRpcMethod) == null) {
   * A simple service for test.
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      io.grpc.testing.protobuf.SimpleResponse> getBidiStreamingRpcMethod() {
              .setSampledToLocalTracing(true)
            new MethodHandlers<

     * Simple unary RPC.
              .addMethod(getServerStreamingRpcMethod())
     * Simple server-to-client streaming RPC.
        case METHODID_SERVER_STREAMING_RPC:
    protected SimpleServiceBlockingStub build(
    default void unaryRpc(io.grpc.testing.protobuf.SimpleRequest request,
        }
    protected SimpleServiceBlockingV2Stub build(
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
                  io.grpc.testing.protobuf.SimpleResponse.getDefaultInstance()))
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
    if ((getServerStreamingRpcMethod = SimpleServiceGrpc.getServerStreamingRpcMethod) == null) {
     * </pre>


      io.grpc.testing.protobuf.SimpleResponse> getServerStreamingRpcMethod;
   * <pre>
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * </pre>
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
      }
import static io.grpc.MethodDescriptor.generateFullMethodName;
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          getChannel().newCall(getClientStreamingRpcMethod(), getCallOptions()), responseObserver);
  /**
          getChannel().newCall(getServerStreamingRpcMethod(), getCallOptions()), request, responseObserver);
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
  public static final java.lang.String SERVICE_NAME = "grpc.testing.SimpleService";
  /**
              .build();
  private SimpleServiceGrpc() {}
      extends io.grpc.stub.AbstractAsyncStub<SimpleServiceStub> {
              .setSchemaDescriptor(new SimpleServiceMethodDescriptorSupplier("BidiStreamingRpc"))
              .setSchemaDescriptor(new SimpleServiceMethodDescriptorSupplier("UnaryRpc"))
   * </pre>
      extends io.grpc.stub.AbstractFutureStub<SimpleServiceFutureStub> {

    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.protobuf.SimpleResponse> unaryRpc(

    private final java.lang.String methodName;
          io.grpc.stub.ServerCalls.asyncUnaryCall(
   * <pre>
    @java.lang.Override
   * <pre>
  public static final class SimpleServiceBlockingV2Stub
     * Simple server-to-client streaming RPC.

    @java.lang.SuppressWarnings("unchecked")
      fullMethodName = SERVICE_NAME + '/' + "BidiStreamingRpc",
          break;
     * <pre>
        }
     * Simple unary RPC.
      }
  public static final class SimpleServiceBlockingStub
      io.grpc.testing.protobuf.SimpleResponse> getBidiStreamingRpcMethod;
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   */
        clientStreamingRpc() {

    }
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
   * Creates a new async stub that supports all call types for the service

   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
 */

  private static final class SimpleServiceFileDescriptorSupplier
                  io.grpc.testing.protobuf.SimpleResponse.getDefaultInstance()))
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
    }

              io.grpc.MethodDescriptor.<io.grpc.testing.protobuf.SimpleRequest, io.grpc.testing.protobuf.SimpleResponse>newBuilder()
      return getFileDescriptor().findServiceByName("SimpleService");
      super(channel, callOptions);
              .setSchemaDescriptor(new SimpleServiceFileDescriptorSupplier())
                  io.grpc.testing.protobuf.SimpleRequest.getDefaultInstance()))
    }
          getChannel(), getUnaryRpcMethod(), getCallOptions(), request);
     * </pre>
  }
    MethodHandlers(AsyncService serviceImpl, int methodId) {
     */
    }
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
                service, METHODID_SERVER_STREAMING_RPC)))
  }

                service, METHODID_UNARY_RPC)))
   * A stub to allow clients to do asynchronous rpc calls to service SimpleService.
   * <pre>
    public io.grpc.stub.BlockingClientCall<io.grpc.testing.protobuf.SimpleRequest, io.grpc.testing.protobuf.SimpleResponse>
    @java.lang.Override

   * </pre>
  /**

    }
    /**
      extends io.grpc.stub.AbstractBlockingStub<SimpleServiceBlockingV2Stub> {
          return new SimpleServiceStub(channel, callOptions);
 * <pre>
     * Simple unary RPC.

        }
  private static final int METHODID_CLIENT_STREAMING_RPC = 2;
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  }
      io.grpc.testing.protobuf.SimpleResponse> getClientStreamingRpcMethod;
  }
    return getServerStreamingRpcMethod;
     */
      }
  public static abstract class SimpleServiceImplBase
          return new SimpleServiceBlockingStub(channel, callOptions);
              .build();
  @io.grpc.stub.annotations.RpcMethod(
      io.grpc.stub.ClientCalls.asyncUnaryCall(
    }
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getBidiStreamingRpcMethod(), responseObserver);
    @java.lang.Override
              .build();
    return getBidiStreamingRpcMethod;

        io.grpc.stub.StreamObserver<io.grpc.testing.protobuf.SimpleResponse> responseObserver) {
      return io.grpc.testing.protobuf.SimpleServiceProto.getDescriptor();
