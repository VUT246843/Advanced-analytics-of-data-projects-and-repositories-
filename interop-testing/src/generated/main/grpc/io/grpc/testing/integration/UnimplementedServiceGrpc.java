import static io.grpc.MethodDescriptor.generateFullMethodName;
   * </pre>
    @java.lang.SuppressWarnings("unchecked")

   * A simple service NOT implemented at servers so clients can test for
      return new UnimplementedServiceFutureStub(channel, callOptions);
    return UnimplementedServiceBlockingV2Stub.newStub(factory, channel);
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
    UnimplementedServiceBaseDescriptorSupplier() {}
              .setSchemaDescriptor(new UnimplementedServiceFileDescriptorSupplier())
      implements io.grpc.BindableService, AsyncService {
          getUnimplementedCallMethod(),
          break;
              .build();

        }
public final class UnimplementedServiceGrpc {
  public static final class UnimplementedServiceBlockingStub
      extends UnimplementedServiceBaseDescriptorSupplier {
      this.methodId = methodId;
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
        result = serviceDescriptor;
     * A call that no server should implement
      extends io.grpc.stub.AbstractAsyncStub<UnimplementedServiceStub> {
    io.grpc.stub.AbstractStub.StubFactory<UnimplementedServiceFutureStub> factory =
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
      io.grpc.Channel channel) {
      this.serviceImpl = serviceImpl;
  public interface AsyncService {
            new MethodHandlers<
                service, METHODID_UNIMPLEMENTED_CALL)))

    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
 * A simple service NOT implemented at servers so clients can test for
      return io.grpc.testing.integration.Test.getDescriptor();


    protected UnimplementedServiceFutureStub build(


  /**
   * that case.
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    @java.lang.Override
 * that case.
              .addMethod(getUnimplementedCallMethod())
  }
   */
     * <pre>
    private UnimplementedServiceStub(
   * </pre>

   * </pre>
    private UnimplementedServiceBlockingV2Stub(
    if (result == null) {
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
   */
   * </pre>
          getChannel(), getUnimplementedCallMethod(), getCallOptions(), request);
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UnimplementedCall"))
      extends io.grpc.stub.AbstractBlockingStub<UnimplementedServiceBlockingStub> {
      new io.grpc.stub.AbstractStub.StubFactory<UnimplementedServiceFutureStub>() {
   * Creates a new async stub that supports all call types for the service
    MethodHandlers(AsyncService serviceImpl, int methodId) {
  }
    }
   * <pre>
   * A stub to allow clients to do asynchronous rpc calls to service UnimplementedService.
      io.grpc.testing.integration.EmptyProtos.Empty> getUnimplementedCallMethod;
     * <pre>

      }
    }
     * A call that no server should implement
        public UnimplementedServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  /**
  }
    }
        public UnimplementedServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          throw new AssertionError();
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  /**

  }
    public io.grpc.testing.integration.EmptyProtos.Empty unimplementedCall(io.grpc.testing.integration.EmptyProtos.Empty request) {
      new io.grpc.stub.AbstractStub.StubFactory<UnimplementedServiceStub>() {
     * <pre>
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * <pre>
    }
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
   * <pre>

    private final java.lang.String methodName;
  /**
    @java.lang.Override

      return new UnimplementedServiceBlockingV2Stub(channel, callOptions);
      };
    @java.lang.SuppressWarnings("unchecked")
      fullMethodName = SERVICE_NAME + '/' + "UnimplementedCall",
    @java.lang.Override
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {

   * that case.
  }
        @java.lang.Override
   * <pre>
     * </pre>
    return result;

     * A call that no server should implement
      return new UnimplementedServiceBlockingStub(channel, callOptions);
    }

      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUnimplementedCallMethod(), responseObserver);
          throw new AssertionError();
      return UnimplementedServiceGrpc.bindService(this);
   * A simple service NOT implemented at servers so clients can test for
  }
  /**
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
        case METHODID_UNIMPLEMENTED_CALL:
    @java.lang.Override
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
  }
  // Static method descriptors that strictly reflect the proto.
     */
    }
          getChannel().newCall(getUnimplementedCallMethod(), getCallOptions()), request, responseObserver);
              io.grpc.testing.integration.EmptyProtos.Empty>(

          return new UnimplementedServiceBlockingV2Stub(channel, callOptions);
   */
   */
  }
  }
    }
   * </pre>
    }
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty>) responseObserver);
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
      synchronized (UnimplementedServiceGrpc.class) {
     */


    protected UnimplementedServiceBlockingV2Stub build(
    protected UnimplementedServiceBlockingStub build(
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.EmptyProtos.Empty> unimplementedCall(
    private final AsyncService serviceImpl;

        .build();
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.EmptyProtos.Empty>newBuilder()
    public io.grpc.testing.integration.EmptyProtos.Empty unimplementedCall(io.grpc.testing.integration.EmptyProtos.Empty request) throws io.grpc.StatusException {
   * that case.

     * A call that no server should implement
  public static final class UnimplementedServiceStub
    }
    }
  public static final java.lang.String SERVICE_NAME = "grpc.testing.UnimplementedService";
   * A stub to allow clients to do ListenableFuture-style rpc calls to service UnimplementedService.
      switch (methodId) {
          getChannel(), getUnimplementedCallMethod(), getCallOptions(), request);
   */
    public void unimplementedCall(io.grpc.testing.integration.EmptyProtos.Empty request,
     */
   * A simple service NOT implemented at servers so clients can test for
      io.grpc.Channel channel) {
     * </pre>
   * A stub to allow clients to do limited synchronous rpc calls to service UnimplementedService.
        default:
      extends io.grpc.stub.AbstractBlockingStub<UnimplementedServiceBlockingV2Stub> {
   * that case.
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    /**
  public static final class UnimplementedServiceFutureStub
      io.grpc.testing.integration.EmptyProtos.Empty> getUnimplementedCallMethod() {
      new io.grpc.stub.AbstractStub.StubFactory<UnimplementedServiceBlockingStub>() {
  }
      synchronized (UnimplementedServiceGrpc.class) {
        public UnimplementedServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  public static abstract class UnimplementedServiceImplBase
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
  /**

      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,

      };
        @java.lang.Override
  /**
    protected UnimplementedServiceStub build(
    /**
    }
    if ((getUnimplementedCallMethod = UnimplementedServiceGrpc.getUnimplementedCallMethod) == null) {

              io.grpc.testing.integration.EmptyProtos.Empty,
    }
    io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.EmptyProtos.Empty> getUnimplementedCallMethod;
        if (result == null) {

      return io.grpc.stub.ClientCalls.futureUnaryCall(

      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
   * that case.

    private UnimplementedServiceFutureStub(
  private static final class UnimplementedServiceFileDescriptorSupplier
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
  }
      super(channel, callOptions);
    private UnimplementedServiceBlockingStub(
      responseType = io.grpc.testing.integration.EmptyProtos.Empty.class,
      new io.grpc.stub.AbstractStub.StubFactory<UnimplementedServiceBlockingV2Stub>() {
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
 * <pre>
   */
    return UnimplementedServiceStub.newStub(factory, channel);
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
    public io.grpc.stub.StreamObserver<Req> invoke(
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(

  }
package io.grpc.testing.integration;
   * Base class for the server implementation of the service UnimplementedService.
        .addMethod(
      };
  public static UnimplementedServiceBlockingV2Stub newBlockingV2Stub(
     * </pre>
    @java.lang.Override
        @java.lang.Override

    io.grpc.stub.AbstractStub.StubFactory<UnimplementedServiceBlockingStub> factory =
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
    return UnimplementedServiceBlockingStub.newStub(factory, channel);
          serviceImpl.unimplementedCall((io.grpc.testing.integration.EmptyProtos.Empty) request,
    return getUnimplementedCallMethod;
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      requestType = io.grpc.testing.integration.EmptyProtos.Empty.class,
      }
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
    UnimplementedServiceFileDescriptorSupplier() {}

   */
 */
      extends UnimplementedServiceBaseDescriptorSupplier
          return new UnimplementedServiceStub(channel, callOptions);
   * A simple service NOT implemented at servers so clients can test for
    }

    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
   * A simple service NOT implemented at servers so clients can test for

 * </pre>
      this.methodName = methodName;
   * <pre>
@io.grpc.stub.annotations.GrpcGenerated
  public static final class UnimplementedServiceBlockingV2Stub
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    @java.lang.Override

  }
   * </pre>
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
  public static UnimplementedServiceBlockingStub newBlockingStub(
   * A simple service NOT implemented at servers so clients can test for
        }
              .setSampledToLocalTracing(true)
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
/**
  }
      io.grpc.stub.ClientCalls.asyncUnaryCall(
  private UnimplementedServiceGrpc() {}
  }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    }
        }
        @java.lang.Override

     * <pre>
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
        public UnimplementedServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

    /**
      super(channel, callOptions);
  private static final class MethodHandlers<Req, Resp> implements
      }
      }
  /**
  private static abstract class UnimplementedServiceBaseDescriptorSupplier
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
   * that case.
    }
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
    }
      switch (methodId) {
      super(channel, callOptions);
      return getFileDescriptor().findServiceByName("UnimplementedService");
    }
      };
     */
     * </pre>
  private static final class UnimplementedServiceMethodDescriptorSupplier
        }
    }
          getChannel().newCall(getUnimplementedCallMethod(), getCallOptions()), request);
   * <pre>
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
        default:
    @java.lang.Override
    /**
    UnimplementedServiceMethodDescriptorSupplier(java.lang.String methodName) {
    }
          return new UnimplementedServiceFutureStub(channel, callOptions);

      return getServiceDescriptor().findMethodByName(methodName);
    }
     * </pre>
        if ((getUnimplementedCallMethod = UnimplementedServiceGrpc.getUnimplementedCallMethod) == null) {

      return new UnimplementedServiceStub(channel, callOptions);
   */
          UnimplementedServiceGrpc.getUnimplementedCallMethod = getUnimplementedCallMethod =
        }


      super(channel, callOptions);

          return new UnimplementedServiceBlockingStub(channel, callOptions);
   */
}
              .setSchemaDescriptor(new UnimplementedServiceMethodDescriptorSupplier("UnimplementedCall"))
    /**
    @java.lang.Override
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    io.grpc.stub.AbstractStub.StubFactory<UnimplementedServiceBlockingV2Stub> factory =
    }
     */
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {

        io.grpc.testing.integration.EmptyProtos.Empty request) {
  @io.grpc.stub.annotations.RpcMethod(
  public static UnimplementedServiceStub newStub(io.grpc.Channel channel) {
        }
    }
     * A call that no server should implement
      extends io.grpc.stub.AbstractFutureStub<UnimplementedServiceFutureStub> {
   */
      io.grpc.Channel channel) {
          io.grpc.stub.ServerCalls.asyncUnaryCall(
  /**
  }
  /**
    return UnimplementedServiceFutureStub.newStub(factory, channel);
    default void unimplementedCall(io.grpc.testing.integration.EmptyProtos.Empty request,
    @java.lang.Override
  private static final int METHODID_UNIMPLEMENTED_CALL = 0;
    private final int methodId;
    }
  public static UnimplementedServiceFutureStub newFutureStub(
   * A stub to allow clients to do synchronous rpc calls to service UnimplementedService.
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
              .build();
  }
   * Creates a new blocking-style stub that supports all types of calls on the service
    io.grpc.stub.AbstractStub.StubFactory<UnimplementedServiceStub> factory =
   * <pre>

