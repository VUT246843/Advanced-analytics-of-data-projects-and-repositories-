          getChannel().newCall(getUnimplementedCallMethod(), getCallOptions()), request, responseObserver);
          return new UnimplementedServiceBlockingV2Stub(channel, callOptions);
   * that case.
      }
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          return new UnimplementedServiceBlockingStub(channel, callOptions);
    io.grpc.ServiceDescriptor result = serviceDescriptor;
   */
    public void unimplementedCall(io.grpc.testing.integration.EmptyProtos.Empty request,
  }
     * <pre>
        @java.lang.Override
              .build();
    @java.lang.Override
  /**
  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service UnimplementedService.
  }
        case METHODID_UNIMPLEMENTED_CALL:
     * A call that no server should implement
   * that case.
    }
        .addMethod(
    /**
     */
      this.methodId = methodId;
   * <pre>
     * A call that no server should implement
          getUnimplementedCallMethod(),
   */
    return getUnimplementedCallMethod;
              io.grpc.testing.integration.EmptyProtos.Empty>(

    }
/**
              io.grpc.testing.integration.EmptyProtos.Empty,
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
 * </pre>
      new io.grpc.stub.AbstractStub.StubFactory<UnimplementedServiceFutureStub>() {
      super(channel, callOptions);
        public UnimplementedServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * A call that no server should implement
 */
      io.grpc.testing.integration.EmptyProtos.Empty> getUnimplementedCallMethod() {
  }
   * </pre>
      extends io.grpc.stub.AbstractBlockingStub<UnimplementedServiceBlockingStub> {
    @java.lang.Override

      io.grpc.testing.integration.EmptyProtos.Empty> getUnimplementedCallMethod;

  public static UnimplementedServiceFutureStub newFutureStub(
        @java.lang.Override
   * A stub to allow clients to do synchronous rpc calls to service UnimplementedService.
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
      return new UnimplementedServiceBlockingStub(channel, callOptions);
      return io.grpc.stub.ClientCalls.futureUnaryCall(
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
        public UnimplementedServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    return UnimplementedServiceFutureStub.newStub(factory, channel);
    io.grpc.stub.AbstractStub.StubFactory<UnimplementedServiceStub> factory =


    MethodHandlers(AsyncService serviceImpl, int methodId) {
public final class UnimplementedServiceGrpc {
  }
   * </pre>
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(

   * that case.
  }
    private final AsyncService serviceImpl;
    io.grpc.stub.AbstractStub.StubFactory<UnimplementedServiceFutureStub> factory =
     */
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UnimplementedCall"))
     * </pre>
      new io.grpc.stub.AbstractStub.StubFactory<UnimplementedServiceBlockingStub>() {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   * </pre>
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
      }
      requestType = io.grpc.testing.integration.EmptyProtos.Empty.class,
      }
      extends io.grpc.stub.AbstractFutureStub<UnimplementedServiceFutureStub> {
     */
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      switch (methodId) {
   */
      io.grpc.Channel channel) {
      extends io.grpc.stub.AbstractBlockingStub<UnimplementedServiceBlockingV2Stub> {



  public static UnimplementedServiceBlockingV2Stub newBlockingV2Stub(

   * <pre>
          serviceImpl.unimplementedCall((io.grpc.testing.integration.EmptyProtos.Empty) request,
    io.grpc.stub.AbstractStub.StubFactory<UnimplementedServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<UnimplementedServiceBlockingV2Stub>() {

   * A simple service NOT implemented at servers so clients can test for
      };
 * that case.
}
     * <pre>
      };
  }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
   * A simple service NOT implemented at servers so clients can test for

     * <pre>
          return new UnimplementedServiceStub(channel, callOptions);
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
  }
    private UnimplementedServiceStub(
   */
     * </pre>
      };
    }
    if ((getUnimplementedCallMethod = UnimplementedServiceGrpc.getUnimplementedCallMethod) == null) {
     * A call that no server should implement

      this.serviceImpl = serviceImpl;
        public UnimplementedServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    }

  public static final class UnimplementedServiceBlockingV2Stub
   * A simple service NOT implemented at servers so clients can test for
    }

  /**
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.EmptyProtos.Empty>newBuilder()
      synchronized (UnimplementedServiceGrpc.class) {
    @java.lang.SuppressWarnings("unchecked")
  }
    @java.lang.Override
    /**
   * Creates a new async stub that supports all call types for the service
    }
        result = serviceDescriptor;
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,

  /**
      fullMethodName = SERVICE_NAME + '/' + "UnimplementedCall",
   * Base class for the server implementation of the service UnimplementedService.
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
import static io.grpc.MethodDescriptor.generateFullMethodName;
  }
    protected UnimplementedServiceStub build(
    }

 * <pre>
                service, METHODID_UNIMPLEMENTED_CALL)))
   * Creates a new blocking-style stub that supports all types of calls on the service
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.EmptyProtos.Empty> unimplementedCall(
    if (result == null) {
    io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.EmptyProtos.Empty> getUnimplementedCallMethod;
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
    @java.lang.Override
  private static final class MethodHandlers<Req, Resp> implements
   * <pre>
              .setSampledToLocalTracing(true)
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {

        }
     * </pre>
     * <pre>
    private final int methodId;
   */
          io.grpc.stub.ServerCalls.asyncUnaryCall(
    @java.lang.Override

          getChannel().newCall(getUnimplementedCallMethod(), getCallOptions()), request);
  }
  /**
  public static abstract class UnimplementedServiceImplBase
     */
    protected UnimplementedServiceFutureStub build(

    }
      extends io.grpc.stub.AbstractAsyncStub<UnimplementedServiceStub> {
   * A simple service NOT implemented at servers so clients can test for
    }
   * <pre>
   * that case.

     * <pre>
  public static final java.lang.String SERVICE_NAME = "grpc.testing.UnimplementedService";
    return UnimplementedServiceStub.newStub(factory, channel);
      super(channel, callOptions);
      return new UnimplementedServiceStub(channel, callOptions);

      return new UnimplementedServiceFutureStub(channel, callOptions);
  /**
    }
  }
   * A simple service NOT implemented at servers so clients can test for

   */
   * </pre>
  // Static method descriptors that strictly reflect the proto.
     */
      };
  }
    return UnimplementedServiceBlockingV2Stub.newStub(factory, channel);
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
   */
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
          return new UnimplementedServiceFutureStub(channel, callOptions);
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
  public interface AsyncService {
        .build();
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
        default:
  /**

          getChannel(), getUnimplementedCallMethod(), getCallOptions(), request);
          UnimplementedServiceGrpc.getUnimplementedCallMethod = getUnimplementedCallMethod =
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    @java.lang.SuppressWarnings("unchecked")
      implements io.grpc.BindableService, AsyncService {


      }
    /**
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUnimplementedCallMethod(), responseObserver);

    @java.lang.Override
   * A stub to allow clients to do asynchronous rpc calls to service UnimplementedService.
   * <pre>
    default void unimplementedCall(io.grpc.testing.integration.EmptyProtos.Empty request,
            new MethodHandlers<
    return UnimplementedServiceBlockingStub.newStub(factory, channel);
   */
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
        if (result == null) {
          getChannel(), getUnimplementedCallMethod(), getCallOptions(), request);
        }
package io.grpc.testing.integration;
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty>) responseObserver);
   */
    private UnimplementedServiceFutureStub(
  public static UnimplementedServiceBlockingStub newBlockingStub(
  @io.grpc.stub.annotations.RpcMethod(
   * </pre>
      return UnimplementedServiceGrpc.bindService(this);
     * A call that no server should implement
   * </pre>
    /**
 * A simple service NOT implemented at servers so clients can test for
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
  public static final class UnimplementedServiceStub
  public static UnimplementedServiceStub newStub(io.grpc.Channel channel) {
      io.grpc.Channel channel) {
    }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          break;
    }
     * </pre>
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
    return result;
      switch (methodId) {
   * <pre>
        }

     * </pre>

              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
  public static final class UnimplementedServiceBlockingStub
      io.grpc.Channel channel) {
   * that case.
      super(channel, callOptions);
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
    }
    }
    protected UnimplementedServiceBlockingStub build(
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
    }
  }
    protected UnimplementedServiceBlockingV2Stub build(
              .build();

        }
        }
    private UnimplementedServiceBlockingV2Stub(
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
        if ((getUnimplementedCallMethod = UnimplementedServiceGrpc.getUnimplementedCallMethod) == null) {
        @java.lang.Override
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    }
   * that case.
   * A stub to allow clients to do limited synchronous rpc calls to service UnimplementedService.
        default:
          throw new AssertionError();
    public io.grpc.testing.integration.EmptyProtos.Empty unimplementedCall(io.grpc.testing.integration.EmptyProtos.Empty request) {
   */
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
      new io.grpc.stub.AbstractStub.StubFactory<UnimplementedServiceStub>() {

        io.grpc.testing.integration.EmptyProtos.Empty request) {
      responseType = io.grpc.testing.integration.EmptyProtos.Empty.class,
  public static final class UnimplementedServiceFutureStub
        @java.lang.Override

   * A simple service NOT implemented at servers so clients can test for
        public UnimplementedServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new UnimplementedServiceBlockingV2Stub(channel, callOptions);
  /**
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  }
    private UnimplementedServiceBlockingStub(
  /**
              .addMethod(getUnimplementedCallMethod())
    }
    io.grpc.stub.AbstractStub.StubFactory<UnimplementedServiceBlockingV2Stub> factory =
        }
    }
      synchronized (UnimplementedServiceGrpc.class) {
    }
          throw new AssertionError();
  /**
  private UnimplementedServiceGrpc() {}
    /**
    public io.grpc.testing.integration.EmptyProtos.Empty unimplementedCall(io.grpc.testing.integration.EmptyProtos.Empty request) throws io.grpc.StatusException {
  private static final int METHODID_UNIMPLEMENTED_CALL = 0;
@io.grpc.stub.annotations.GrpcGenerated
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)

