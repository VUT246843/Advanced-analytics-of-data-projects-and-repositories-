    private AnotherReflectableServiceBlockingStub(
        }

              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Method"))
    io.grpc.stub.AbstractStub.StubFactory<AnotherReflectableServiceBlockingStub> factory =

      implements io.grpc.BindableService, AsyncService {
      };
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
    protected AnotherReflectableServiceStub build(
  public static AnotherReflectableServiceStub newStub(io.grpc.Channel channel) {
        }
  /**
    AnotherReflectableServiceFileDescriptorSupplier() {}
        @java.lang.Override
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
  }
                service, METHODID_METHOD)))
  public static abstract class AnotherReflectableServiceImplBase
  public static final java.lang.String SERVICE_NAME = "grpc.reflection.testing.AnotherReflectableService";
      new io.grpc.stub.AbstractStub.StubFactory<AnotherReflectableServiceStub>() {
    public io.grpc.reflection.testing.Reply method(io.grpc.reflection.testing.Request request) throws io.grpc.StatusException {
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
  /**
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.reflection.testing.Reply> method(


        result = serviceDescriptor;
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
    }
      fullMethodName = SERVICE_NAME + '/' + "Method",
      responseType = io.grpc.reflection.testing.Reply.class,
        default:
    if (result == null) {
    }
          AnotherReflectableServiceGrpc.getMethodMethod = getMethodMethod =
    io.grpc.ServiceDescriptor result = serviceDescriptor;
      io.grpc.Channel channel) {

      extends AnotherReflectableServiceBaseDescriptorSupplier
          getChannel().newCall(getMethodMethod(), getCallOptions()), request, responseObserver);
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,

      extends io.grpc.stub.AbstractFutureStub<AnotherReflectableServiceFutureStub> {
  }
    /**
   * Creates a new async stub that supports all call types for the service
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
    }
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
    return getMethodMethod;
      io.grpc.reflection.testing.Reply> getMethodMethod;
        @java.lang.Override
      synchronized (AnotherReflectableServiceGrpc.class) {
    public io.grpc.stub.StreamObserver<Req> invoke(
                  io.grpc.reflection.testing.Reply.getDefaultInstance()))
    io.grpc.stub.AbstractStub.StubFactory<AnotherReflectableServiceBlockingV2Stub> factory =
          throw new AssertionError();
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMethodMethod(), responseObserver);
      this.methodId = methodId;
        }
    }


              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              .build();
  /**
   * Base class for the server implementation of the service AnotherReflectableService.

        .build();
      return getServiceDescriptor().findMethodByName(methodName);
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private AnotherReflectableServiceStub(

      super(channel, callOptions);
      io.grpc.Channel channel) {

  }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    return AnotherReflectableServiceStub.newStub(factory, channel);
  /**
    /**
        public AnotherReflectableServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)

        @java.lang.Override
  }
    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {

        public AnotherReflectableServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        case METHODID_METHOD:
    io.grpc.stub.AbstractStub.StubFactory<AnotherReflectableServiceFutureStub> factory =
  public static AnotherReflectableServiceFutureStub newFutureStub(
      return getFileDescriptor().findServiceByName("AnotherReflectableService");
                  io.grpc.reflection.testing.Request.getDefaultInstance()))
    public io.grpc.reflection.testing.Reply method(io.grpc.reflection.testing.Request request) {

      requestType = io.grpc.reflection.testing.Request.class,
      io.grpc.stub.ClientCalls.asyncUnaryCall(
@io.grpc.stub.annotations.GrpcGenerated
    return AnotherReflectableServiceBlockingV2Stub.newStub(factory, channel);
    @java.lang.Override
    private final int methodId;
   */
      return io.grpc.stub.ClientCalls.futureUnaryCall(
    return AnotherReflectableServiceFutureStub.newStub(factory, channel);
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
    /**
    }
    @java.lang.Override
        }
          getChannel(), getMethodMethod(), getCallOptions(), request);
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      extends io.grpc.stub.AbstractBlockingStub<AnotherReflectableServiceBlockingV2Stub> {
    default void method(io.grpc.reflection.testing.Request request,

            new MethodHandlers<
    }
   * A stub to allow clients to do synchronous rpc calls to service AnotherReflectableService.
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
  private static final int METHODID_METHOD = 0;
      }
    }
      };
    }
      new io.grpc.stub.AbstractStub.StubFactory<AnotherReflectableServiceBlockingStub>() {
    @java.lang.Override
    @java.lang.Override
 */
              .setSchemaDescriptor(new AnotherReflectableServiceMethodDescriptorSupplier("Method"))
    /**
  public interface AsyncService {
  /**
   */
        io.grpc.stub.StreamObserver<io.grpc.reflection.testing.Reply> responseObserver) {
      super(channel, callOptions);
   * A stub to allow clients to do asynchronous rpc calls to service AnotherReflectableService.

      };

              .setSampledToLocalTracing(true)
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
  }
  }
      this.serviceImpl = serviceImpl;
  }

    @java.lang.Override
          getChannel().newCall(getMethodMethod(), getCallOptions()), request);
        public AnotherReflectableServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      io.grpc.reflection.testing.Reply> getMethodMethod() {
    return result;
  }
   * A stub to allow clients to do limited synchronous rpc calls to service AnotherReflectableService.
    public void method(io.grpc.reflection.testing.Request request,
   */
              io.grpc.reflection.testing.Reply>(
    @java.lang.Override
  private static final class AnotherReflectableServiceMethodDescriptorSupplier
  /**
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)

  }
      return new AnotherReflectableServiceBlockingV2Stub(channel, callOptions);
      super(channel, callOptions);
        @java.lang.Override
package io.grpc.reflection.testing;
              .build();
    }
     */
  public static final class AnotherReflectableServiceStub
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
  }
      new io.grpc.stub.AbstractStub.StubFactory<AnotherReflectableServiceFutureStub>() {
   */
      return io.grpc.reflection.testing.ReflectionTestProto.getDescriptor();
  }
  }
              io.grpc.reflection.testing.Request,
    }
        if (result == null) {

        default:
  }
    }
   */
    protected AnotherReflectableServiceBlockingStub build(
      return AnotherReflectableServiceGrpc.bindService(this);

}
        }
    io.grpc.MethodDescriptor<io.grpc.reflection.testing.Request, io.grpc.reflection.testing.Reply> getMethodMethod;
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      }
  /**
    @java.lang.Override
          return new AnotherReflectableServiceFutureStub(channel, callOptions);
    /**
      extends io.grpc.stub.AbstractAsyncStub<AnotherReflectableServiceStub> {
      };
  /**
      return new AnotherReflectableServiceBlockingStub(channel, callOptions);

      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
      super(channel, callOptions);
public final class AnotherReflectableServiceGrpc {
    private final AsyncService serviceImpl;
    }
    AnotherReflectableServiceMethodDescriptorSupplier(java.lang.String methodName) {
  // Static method descriptors that strictly reflect the proto.
      new io.grpc.stub.AbstractStub.StubFactory<AnotherReflectableServiceBlockingV2Stub>() {
   */
    return AnotherReflectableServiceBlockingStub.newStub(factory, channel);
  /**
          break;
        public AnotherReflectableServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  public static AnotherReflectableServiceBlockingStub newBlockingStub(
    if ((getMethodMethod = AnotherReflectableServiceGrpc.getMethodMethod) == null) {
        if ((getMethodMethod = AnotherReflectableServiceGrpc.getMethodMethod) == null) {
          serviceImpl.method((io.grpc.reflection.testing.Request) request,

  private AnotherReflectableServiceGrpc() {}
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
              .addMethod(getMethodMethod())
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
              io.grpc.MethodDescriptor.<io.grpc.reflection.testing.Request, io.grpc.reflection.testing.Reply>newBuilder()

  }
  }
      extends AnotherReflectableServiceBaseDescriptorSupplier {

    AnotherReflectableServiceBaseDescriptorSupplier() {}
          return new AnotherReflectableServiceBlockingStub(channel, callOptions);
        .addMethod(
      }
     */
  /**
    }
      synchronized (AnotherReflectableServiceGrpc.class) {

    protected AnotherReflectableServiceFutureStub build(
  public static final class AnotherReflectableServiceFutureStub
    }
    }
  private static volatile io.grpc.MethodDescriptor<io.grpc.reflection.testing.Request,
    MethodHandlers(AsyncService serviceImpl, int methodId) {
    }


              (io.grpc.stub.StreamObserver<io.grpc.reflection.testing.Reply>) responseObserver);
          io.grpc.stub.ServerCalls.asyncUnaryCall(
          return new AnotherReflectableServiceBlockingV2Stub(channel, callOptions);

        }
    }
    @java.lang.Override

    }




  public static AnotherReflectableServiceBlockingV2Stub newBlockingV2Stub(
    }
    }
    }
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {

     */
      extends io.grpc.stub.AbstractBlockingStub<AnotherReflectableServiceBlockingStub> {
  }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
import static io.grpc.MethodDescriptor.generateFullMethodName;
   */
   */
   * Creates a new blocking-style stub that supports all types of calls on the service
    @java.lang.SuppressWarnings("unchecked")
  }
      switch (methodId) {
  private static abstract class AnotherReflectableServiceBaseDescriptorSupplier
    @java.lang.SuppressWarnings("unchecked")
   */
              .setSchemaDescriptor(new AnotherReflectableServiceFileDescriptorSupplier())
   * A stub to allow clients to do ListenableFuture-style rpc calls to service AnotherReflectableService.
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     */
        io.grpc.stub.StreamObserver<io.grpc.reflection.testing.Reply> responseObserver) {
      io.grpc.Channel channel) {
    }
    private final java.lang.String methodName;
    io.grpc.stub.AbstractStub.StubFactory<AnotherReflectableServiceStub> factory =
  public static io.grpc.MethodDescriptor<io.grpc.reflection.testing.Request,
      this.methodName = methodName;
        io.grpc.reflection.testing.Request request) {
      switch (methodId) {

          return new AnotherReflectableServiceStub(channel, callOptions);
      return new AnotherReflectableServiceStub(channel, callOptions);
  public static final class AnotherReflectableServiceBlockingStub
    private AnotherReflectableServiceFutureStub(
      }
/**


          getMethodMethod(),
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
     */
    }
    protected AnotherReflectableServiceBlockingV2Stub build(

  private static final class AnotherReflectableServiceFileDescriptorSupplier
          throw new AssertionError();
  public static final class AnotherReflectableServiceBlockingV2Stub

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    private AnotherReflectableServiceBlockingV2Stub(
      return new AnotherReflectableServiceFutureStub(channel, callOptions);
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  private static final class MethodHandlers<Req, Resp> implements

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          getChannel(), getMethodMethod(), getCallOptions(), request);
  @io.grpc.stub.annotations.RpcMethod(
   */
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
