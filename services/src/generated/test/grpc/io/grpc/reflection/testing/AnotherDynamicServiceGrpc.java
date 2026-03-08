
      responseType = io.grpc.reflection.testing.DynamicReply.class,

        @java.lang.Override
    @java.lang.Override
   * <pre>
  public static AnotherDynamicServiceBlockingStub newBlockingStub(
    }
    io.grpc.stub.AbstractStub.StubFactory<AnotherDynamicServiceBlockingStub> factory =
      return io.grpc.reflection.testing.DynamicReflectionTestProto.getDescriptor();
    /**

   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   * AnotherDynamicService
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      new io.grpc.stub.AbstractStub.StubFactory<AnotherDynamicServiceStub>() {
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
    /**
  }
    }
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
      }
   * AnotherDynamicService
    return AnotherDynamicServiceBlockingV2Stub.newStub(factory, channel);
   * Creates a new blocking-style stub that supports all types of calls on the service
   */
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
    MethodHandlers(AsyncService serviceImpl, int methodId) {
  }
      extends io.grpc.stub.AbstractAsyncStub<AnotherDynamicServiceStub> {
    }
    @java.lang.Override
    return result;

    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {

    protected AnotherDynamicServiceBlockingStub build(
      };

    AnotherDynamicServiceBaseDescriptorSupplier() {}

  }
public final class AnotherDynamicServiceGrpc {
        public AnotherDynamicServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        @java.lang.Override
                service, METHODID_METHOD)))
   * </pre>
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
        public AnotherDynamicServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
      return new AnotherDynamicServiceBlockingStub(channel, callOptions);

    return AnotherDynamicServiceBlockingStub.newStub(factory, channel);
  private static abstract class AnotherDynamicServiceBaseDescriptorSupplier
    io.grpc.MethodDescriptor<io.grpc.reflection.testing.DynamicRequest, io.grpc.reflection.testing.DynamicReply> getMethodMethod;
      io.grpc.stub.ClientCalls.asyncUnaryCall(
    return AnotherDynamicServiceFutureStub.newStub(factory, channel);
package io.grpc.reflection.testing;
    @java.lang.Override
      io.grpc.reflection.testing.DynamicReply> getMethodMethod;
    }
  public static abstract class AnotherDynamicServiceImplBase
          return new AnotherDynamicServiceStub(channel, callOptions);
    private AnotherDynamicServiceBlockingV2Stub(
        }
     */
   * Creates a new ListenableFuture-style stub that supports unary calls on the service

  /**
  }
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
    }
      switch (methodId) {
@io.grpc.stub.annotations.GrpcGenerated
  /**

  private static volatile io.grpc.MethodDescriptor<io.grpc.reflection.testing.DynamicRequest,
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
          getChannel().newCall(getMethodMethod(), getCallOptions()), request, responseObserver);
   * <pre>
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
      }
          getChannel().newCall(getMethodMethod(), getCallOptions()), request);
                  io.grpc.reflection.testing.DynamicRequest.getDefaultInstance()))
          throw new AssertionError();
    }
    }
    if (result == null) {
      switch (methodId) {

  public static final class AnotherDynamicServiceBlockingStub
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    @java.lang.Override
          return new AnotherDynamicServiceBlockingStub(channel, callOptions);
    }
  /**
    protected AnotherDynamicServiceBlockingV2Stub build(
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
    }
              io.grpc.reflection.testing.DynamicReply>(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    }
   * A stub to allow clients to do synchronous rpc calls to service AnotherDynamicService.

    }
    @java.lang.Override
   * </pre>
 * AnotherDynamicService
        io.grpc.stub.StreamObserver<io.grpc.reflection.testing.DynamicReply> responseObserver) {
        @java.lang.Override
import static io.grpc.MethodDescriptor.generateFullMethodName;
     * </pre>
  }
     */
  }
    /**
   * <pre>
  // Static method descriptors that strictly reflect the proto.
      return AnotherDynamicServiceGrpc.bindService(this);
        public AnotherDynamicServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    private AnotherDynamicServiceBlockingStub(
  public static final class AnotherDynamicServiceFutureStub
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,

     * </pre>
    }
      io.grpc.Channel channel) {
      extends AnotherDynamicServiceBaseDescriptorSupplier {
  /**

          serviceImpl.method((io.grpc.reflection.testing.DynamicRequest) request,
  }
        if (result == null) {
          AnotherDynamicServiceGrpc.getMethodMethod = getMethodMethod =
    return AnotherDynamicServiceStub.newStub(factory, channel);
  /**
  }
   */
     * A method
      extends AnotherDynamicServiceBaseDescriptorSupplier
   * <pre>
          getMethodMethod(),
   * A stub to allow clients to do ListenableFuture-style rpc calls to service AnotherDynamicService.
    private final java.lang.String methodName;
      return io.grpc.stub.ClientCalls.futureUnaryCall(
      return getFileDescriptor().findServiceByName("AnotherDynamicService");
    public void method(io.grpc.reflection.testing.DynamicRequest request,
        result = serviceDescriptor;


        }


   * </pre>

              io.grpc.MethodDescriptor.<io.grpc.reflection.testing.DynamicRequest, io.grpc.reflection.testing.DynamicReply>newBuilder()
     * A method
   * Creates a new async stub that supports all call types for the service
   */
    @java.lang.SuppressWarnings("unchecked")
      this.methodName = methodName;

    io.grpc.stub.AbstractStub.StubFactory<AnotherDynamicServiceStub> factory =
    /**
   * AnotherDynamicService
   */
    @java.lang.Override
  @io.grpc.stub.annotations.RpcMethod(
        @java.lang.Override
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.reflection.testing.DynamicReply> method(
    protected AnotherDynamicServiceFutureStub build(
      synchronized (AnotherDynamicServiceGrpc.class) {

        }
  private static final class AnotherDynamicServiceMethodDescriptorSupplier
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMethodMethod(), responseObserver);
     * A method
   * AnotherDynamicService
   * </pre>
      super(channel, callOptions);
   * Base class for the server implementation of the service AnotherDynamicService.
    if ((getMethodMethod = AnotherDynamicServiceGrpc.getMethodMethod) == null) {
  /**

  }

  /**
  }
    }
     * </pre>
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

      extends io.grpc.stub.AbstractFutureStub<AnotherDynamicServiceFutureStub> {
   */
    default void method(io.grpc.reflection.testing.DynamicRequest request,
    private AnotherDynamicServiceStub(
  public static AnotherDynamicServiceFutureStub newFutureStub(
  }
    @java.lang.Override
        io.grpc.stub.StreamObserver<io.grpc.reflection.testing.DynamicReply> responseObserver) {
   * <pre>
        }
      };
      return new AnotherDynamicServiceBlockingV2Stub(channel, callOptions);
   * AnotherDynamicService

              io.grpc.reflection.testing.DynamicRequest,
      this.serviceImpl = serviceImpl;
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
     * A method
    }
     * A method
  public static AnotherDynamicServiceBlockingV2Stub newBlockingV2Stub(
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Method"))
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
      io.grpc.reflection.testing.DynamicReply> getMethodMethod() {
    }
   */

    }
    }
}
      return getServiceDescriptor().findMethodByName(methodName);

        .build();
      synchronized (AnotherDynamicServiceGrpc.class) {
  }

    public io.grpc.reflection.testing.DynamicReply method(io.grpc.reflection.testing.DynamicRequest request) {
  private static final class AnotherDynamicServiceFileDescriptorSupplier
 * </pre>
      super(channel, callOptions);
    }
      return new AnotherDynamicServiceStub(channel, callOptions);
      io.grpc.Channel channel) {
    }
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
    AnotherDynamicServiceMethodDescriptorSupplier(java.lang.String methodName) {
  }
    io.grpc.ServiceDescriptor result = serviceDescriptor;
              .setSchemaDescriptor(new AnotherDynamicServiceMethodDescriptorSupplier("Method"))
        if ((getMethodMethod = AnotherDynamicServiceGrpc.getMethodMethod) == null) {
    @java.lang.Override
          return new AnotherDynamicServiceBlockingV2Stub(channel, callOptions);
   */
      extends io.grpc.stub.AbstractBlockingStub<AnotherDynamicServiceBlockingStub> {
          io.grpc.stub.ServerCalls.asyncUnaryCall(
   * </pre>
              (io.grpc.stub.StreamObserver<io.grpc.reflection.testing.DynamicReply>) responseObserver);
  public interface AsyncService {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * </pre>
   * </pre>
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
              .setSchemaDescriptor(new AnotherDynamicServiceFileDescriptorSupplier())
  public static final class AnotherDynamicServiceStub
    }
     */
  private AnotherDynamicServiceGrpc() {}


              .setSampledToLocalTracing(true)
  }
              .build();
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AnotherDynamicServiceFutureStub(channel, callOptions);
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
        public AnotherDynamicServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    @java.lang.Override
          getChannel(), getMethodMethod(), getCallOptions(), request);
          break;
              .build();
        case METHODID_METHOD:
   */
    private final int methodId;

  }

 * <pre>
    /**
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     */
      implements io.grpc.BindableService, AsyncService {
            new MethodHandlers<
  public static io.grpc.MethodDescriptor<io.grpc.reflection.testing.DynamicRequest,


     */
        default:
     * <pre>
        .addMethod(

      super(channel, callOptions);
      new io.grpc.stub.AbstractStub.StubFactory<AnotherDynamicServiceBlockingStub>() {
  public static final java.lang.String SERVICE_NAME = "grpc.reflection.testing.AnotherDynamicService";
    }
      extends io.grpc.stub.AbstractBlockingStub<AnotherDynamicServiceBlockingV2Stub> {
      new io.grpc.stub.AbstractStub.StubFactory<AnotherDynamicServiceFutureStub>() {
    AnotherDynamicServiceFileDescriptorSupplier() {}
      requestType = io.grpc.reflection.testing.DynamicRequest.class,
   */
   * AnotherDynamicService
      super(channel, callOptions);
                  io.grpc.reflection.testing.DynamicReply.getDefaultInstance()))
    }
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          getChannel(), getMethodMethod(), getCallOptions(), request);

      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
        io.grpc.reflection.testing.DynamicRequest request) {
              .addMethod(getMethodMethod())
  }
      };

   */
    @java.lang.SuppressWarnings("unchecked")
   * A stub to allow clients to do limited synchronous rpc calls to service AnotherDynamicService.
  public static AnotherDynamicServiceStub newStub(io.grpc.Channel channel) {
     * <pre>
  private static final class MethodHandlers<Req, Resp> implements

      this.methodId = methodId;


          throw new AssertionError();
  public static final class AnotherDynamicServiceBlockingV2Stub
     * <pre>
  /**
/**
  private static final int METHODID_METHOD = 0;
      new io.grpc.stub.AbstractStub.StubFactory<AnotherDynamicServiceBlockingV2Stub>() {
   * A stub to allow clients to do asynchronous rpc calls to service AnotherDynamicService.
        }
    private AnotherDynamicServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      io.grpc.Channel channel) {
        default:
      }
      return new AnotherDynamicServiceFutureStub(channel, callOptions);
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      }
    protected AnotherDynamicServiceStub build(
        }
 */
    io.grpc.stub.AbstractStub.StubFactory<AnotherDynamicServiceFutureStub> factory =
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
     * </pre>
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    return getMethodMethod;
    public io.grpc.stub.StreamObserver<Req> invoke(
     * <pre>
    io.grpc.stub.AbstractStub.StubFactory<AnotherDynamicServiceBlockingV2Stub> factory =
      };

  /**
    private final AsyncService serviceImpl;
      fullMethodName = SERVICE_NAME + '/' + "Method",
    public io.grpc.reflection.testing.DynamicReply method(io.grpc.reflection.testing.DynamicRequest request) throws io.grpc.StatusException {
  /**
   * <pre>
    }
  }
     * <pre>
