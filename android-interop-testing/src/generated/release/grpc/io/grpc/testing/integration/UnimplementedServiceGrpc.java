      return new UnimplementedServiceStub(channel, callOptions);
              io.grpc.testing.integration.EmptyProtos.Empty>(
  /**
          return new UnimplementedServiceBlockingStub(channel, callOptions);
      new io.grpc.stub.AbstractStub.StubFactory<UnimplementedServiceFutureStub>() {
    }
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
      io.grpc.Channel channel) {
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
    }
          break;
          getChannel(), getUnimplementedCallMethod(), getCallOptions(), request);
    MethodHandlers(AsyncService serviceImpl, int methodId) {
      io.grpc.testing.integration.EmptyProtos.Empty> getUnimplementedCallMethod;
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
     * A call that no server should implement
   * A simple service NOT implemented at servers so clients can test for
    io.grpc.stub.AbstractStub.StubFactory<UnimplementedServiceBlockingStub> factory =
      super(channel, callOptions);
              .build();
    /**
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUnimplementedCallMethod(), responseObserver);
   * A stub to allow clients to do limited synchronous rpc calls to service UnimplementedService.

    }
     */

              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty>) responseObserver);
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

    @java.lang.Override
    protected UnimplementedServiceBlockingStub build(
  /**
 * that case.
        .build();
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
   * </pre>

  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
   * </pre>
   */
  public static final class UnimplementedServiceStub
        }
  }
      super(channel, callOptions);
      return new UnimplementedServiceBlockingV2Stub(channel, callOptions);
package io.grpc.testing.integration;
    }
    io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.EmptyProtos.Empty> getUnimplementedCallMethod;
              io.grpc.testing.integration.EmptyProtos.Empty,

      extends io.grpc.stub.AbstractBlockingStub<UnimplementedServiceBlockingStub> {
        .addMethod(
    return UnimplementedServiceBlockingStub.newStub(factory, channel);
    if (result == null) {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * <pre>

    io.grpc.stub.AbstractStub.StubFactory<UnimplementedServiceBlockingV2Stub> factory =
        }
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
  }
        default:
      super(channel, callOptions);
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      return new UnimplementedServiceFutureStub(channel, callOptions);
   * that case.
  /**
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
          getChannel().newCall(getUnimplementedCallMethod(), getCallOptions()), request);
    private UnimplementedServiceFutureStub(
     * <pre>
      return new UnimplementedServiceBlockingStub(channel, callOptions);
      implements io.grpc.BindableService, AsyncService {
      io.grpc.Channel channel) {
        public UnimplementedServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   */

              .addMethod(getUnimplementedCallMethod())
   * A stub to allow clients to do asynchronous rpc calls to service UnimplementedService.
 */
   * that case.
      synchronized (UnimplementedServiceGrpc.class) {
    }
    return UnimplementedServiceBlockingV2Stub.newStub(factory, channel);
  public static final java.lang.String SERVICE_NAME = "grpc.testing.UnimplementedService";
   * Creates a new async stub that supports all call types for the service
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  /**
    private UnimplementedServiceBlockingStub(
    public io.grpc.testing.integration.EmptyProtos.Empty unimplementedCall(io.grpc.testing.integration.EmptyProtos.Empty request) {
        public UnimplementedServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    public io.grpc.stub.StreamObserver<Req> invoke(
  }
   * <pre>
import static io.grpc.MethodDescriptor.generateFullMethodName;


  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
    @java.lang.Override

      new io.grpc.stub.AbstractStub.StubFactory<UnimplementedServiceBlockingV2Stub>() {
 * </pre>
      };
      };
  public static final class UnimplementedServiceBlockingV2Stub
   * A simple service NOT implemented at servers so clients can test for
        }
   * <pre>

        io.grpc.testing.integration.EmptyProtos.Empty request) {
        @java.lang.Override
      fullMethodName = SERVICE_NAME + '/' + "UnimplementedCall",
    }
        public UnimplementedServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     */
    }
  public static final class UnimplementedServiceFutureStub
  public static UnimplementedServiceFutureStub newFutureStub(
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
    }
          throw new AssertionError();
   * Base class for the server implementation of the service UnimplementedService.
    io.grpc.stub.AbstractStub.StubFactory<UnimplementedServiceFutureStub> factory =
              .setSampledToLocalTracing(true)
  }
    @java.lang.SuppressWarnings("unchecked")
     * </pre>
  private UnimplementedServiceGrpc() {}
      synchronized (UnimplementedServiceGrpc.class) {
  }
  /**
    }
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.EmptyProtos.Empty>newBuilder()
     */
        default:
   * </pre>

   * </pre>
      }
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
        }
  private static final class MethodHandlers<Req, Resp> implements
    if ((getUnimplementedCallMethod = UnimplementedServiceGrpc.getUnimplementedCallMethod) == null) {
    @java.lang.Override
    }
    @java.lang.SuppressWarnings("unchecked")
     */
   * </pre>
  public static UnimplementedServiceBlockingV2Stub newBlockingV2Stub(
    }
  }
  }
    @java.lang.Override
}
  }
        }


   * A simple service NOT implemented at servers so clients can test for
          io.grpc.stub.ServerCalls.asyncUnaryCall(
  /**
          serviceImpl.unimplementedCall((io.grpc.testing.integration.EmptyProtos.Empty) request,
          return new UnimplementedServiceBlockingV2Stub(channel, callOptions);
    }
      return io.grpc.stub.ClientCalls.futureUnaryCall(
      };
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          throw new AssertionError();
          UnimplementedServiceGrpc.getUnimplementedCallMethod = getUnimplementedCallMethod =
    return UnimplementedServiceFutureStub.newStub(factory, channel);
      this.methodId = methodId;
    public void unimplementedCall(io.grpc.testing.integration.EmptyProtos.Empty request,
     * A call that no server should implement
   * <pre>
 * <pre>
        case METHODID_UNIMPLEMENTED_CALL:
  @io.grpc.stub.annotations.RpcMethod(
     * A call that no server should implement
   */

   * A simple service NOT implemented at servers so clients can test for
        @java.lang.Override
     * <pre>
              .build();
  public static UnimplementedServiceStub newStub(io.grpc.Channel channel) {
    private UnimplementedServiceStub(
          getChannel(), getUnimplementedCallMethod(), getCallOptions(), request);
        if (result == null) {
    protected UnimplementedServiceStub build(
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
    public io.grpc.testing.integration.EmptyProtos.Empty unimplementedCall(io.grpc.testing.integration.EmptyProtos.Empty request) throws io.grpc.StatusException {
        if ((getUnimplementedCallMethod = UnimplementedServiceGrpc.getUnimplementedCallMethod) == null) {
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {

  public static abstract class UnimplementedServiceImplBase
 * A simple service NOT implemented at servers so clients can test for

   */
          getUnimplementedCallMethod(),
@io.grpc.stub.annotations.GrpcGenerated
          return new UnimplementedServiceStub(channel, callOptions);
      this.serviceImpl = serviceImpl;
    io.grpc.ServiceDescriptor result = serviceDescriptor;
   * A stub to allow clients to do synchronous rpc calls to service UnimplementedService.
   * Creates a new blocking-style stub that supports all types of calls on the service
        }
   * that case.

     */
      };
      switch (methodId) {
    return UnimplementedServiceStub.newStub(factory, channel);
      extends io.grpc.stub.AbstractAsyncStub<UnimplementedServiceStub> {
    private final AsyncService serviceImpl;
    }
     * </pre>
    }

      io.grpc.testing.integration.EmptyProtos.Empty> getUnimplementedCallMethod() {
   */

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    private final int methodId;
  }
     * A call that no server should implement
      io.grpc.Channel channel) {
      responseType = io.grpc.testing.integration.EmptyProtos.Empty.class,
  }
   * <pre>
     * </pre>
    private UnimplementedServiceBlockingV2Stub(
  }
public final class UnimplementedServiceGrpc {
    protected UnimplementedServiceBlockingV2Stub build(

          return new UnimplementedServiceFutureStub(channel, callOptions);
   * that case.
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
     * A call that no server should implement
      }
            new MethodHandlers<
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
  }
    /**
   * A simple service NOT implemented at servers so clients can test for
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.EmptyProtos.Empty> unimplementedCall(
    }
     * </pre>
    /**
    default void unimplementedCall(io.grpc.testing.integration.EmptyProtos.Empty request,
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    io.grpc.stub.AbstractStub.StubFactory<UnimplementedServiceStub> factory =
        @java.lang.Override
    protected UnimplementedServiceFutureStub build(
      extends io.grpc.stub.AbstractFutureStub<UnimplementedServiceFutureStub> {
        result = serviceDescriptor;
      extends io.grpc.stub.AbstractBlockingStub<UnimplementedServiceBlockingV2Stub> {
    /**
   * that case.
     * <pre>
      new io.grpc.stub.AbstractStub.StubFactory<UnimplementedServiceBlockingStub>() {
      }
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUnimplementedCallMethod(), getCallOptions()), request, responseObserver);
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

      return UnimplementedServiceGrpc.bindService(this);
   */
                service, METHODID_UNIMPLEMENTED_CALL)))
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
  /**
  }
     * <pre>
  /**
     * </pre>
    /**

   * that case.
      new io.grpc.stub.AbstractStub.StubFactory<UnimplementedServiceStub>() {
    }
  }
   * <pre>
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    }

  private static final int METHODID_UNIMPLEMENTED_CALL = 0;
    return result;
   * </pre>
    }
      super(channel, callOptions);
  /**

  /**
      switch (methodId) {
    @java.lang.Override
  public static UnimplementedServiceBlockingStub newBlockingStub(
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
/**
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UnimplementedCall"))
        public UnimplementedServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

  public interface AsyncService {
   */
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))

    @java.lang.Override

      }
   */
   * A stub to allow clients to do ListenableFuture-style rpc calls to service UnimplementedService.
   */
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
   * <pre>
  // Static method descriptors that strictly reflect the proto.
  public static final class UnimplementedServiceBlockingStub
      requestType = io.grpc.testing.integration.EmptyProtos.Empty.class,

   */



   * Creates a new ListenableFuture-style stub that supports unary calls on the service

        @java.lang.Override
    return getUnimplementedCallMethod;
    }

    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
   * A simple service NOT implemented at servers so clients can test for
