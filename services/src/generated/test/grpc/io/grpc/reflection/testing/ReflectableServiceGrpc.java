
    /**
  /**
        }


        }
    io.grpc.MethodDescriptor<io.grpc.reflection.testing.Request, io.grpc.reflection.testing.Reply> getMethodMethod;
    ReflectableServiceFileDescriptorSupplier() {}
 */
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())

              (io.grpc.stub.StreamObserver<io.grpc.reflection.testing.Reply>) responseObserver);
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
  @io.grpc.stub.annotations.RpcMethod(
      synchronized (ReflectableServiceGrpc.class) {
        }
          getMethodMethod(),
  private static final int METHODID_METHOD = 0;
      return io.grpc.stub.ClientCalls.futureUnaryCall(
        }
      fullMethodName = SERVICE_NAME + '/' + "Method",
    private final AsyncService serviceImpl;
   */
    @java.lang.Override
    }

      new io.grpc.stub.AbstractStub.StubFactory<ReflectableServiceBlockingStub>() {
  }
          serviceImpl.method((io.grpc.reflection.testing.Request) request,
      io.grpc.Channel channel) {
        public ReflectableServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      new io.grpc.stub.AbstractStub.StubFactory<ReflectableServiceFutureStub>() {
  }
  private static final class ReflectableServiceMethodDescriptorSupplier
    return ReflectableServiceStub.newStub(factory, channel);
      io.grpc.reflection.testing.Reply> getMethodMethod() {
  public static final java.lang.String SERVICE_NAME = "grpc.reflection.testing.ReflectableService";
        @java.lang.Override
  public static io.grpc.MethodDescriptor<io.grpc.reflection.testing.Request,
    }
    }
    /**
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
    }
      return new ReflectableServiceBlockingStub(channel, callOptions);

  }
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMethodMethod(), responseObserver);
      }
    }
          break;

    return result;
    }
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
              .addMethod(getMethodMethod())
    }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    public io.grpc.reflection.testing.Reply method(io.grpc.reflection.testing.Request request) {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      this.serviceImpl = serviceImpl;
      extends ReflectableServiceBaseDescriptorSupplier {
      implements io.grpc.BindableService, AsyncService {
      return ReflectableServiceGrpc.bindService(this);
    private ReflectableServiceBlockingStub(
   * A stub to allow clients to do synchronous rpc calls to service ReflectableService.


     */
  private static abstract class ReflectableServiceBaseDescriptorSupplier
        io.grpc.stub.StreamObserver<io.grpc.reflection.testing.Reply> responseObserver) {

          throw new AssertionError();
   * A stub to allow clients to do asynchronous rpc calls to service ReflectableService.
    io.grpc.stub.AbstractStub.StubFactory<ReflectableServiceStub> factory =
      requestType = io.grpc.reflection.testing.Request.class,
  /**
      }
      }
        io.grpc.stub.StreamObserver<io.grpc.reflection.testing.Reply> responseObserver) {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     */
   */
            new MethodHandlers<
    return ReflectableServiceFutureStub.newStub(factory, channel);

  private static final class ReflectableServiceFileDescriptorSupplier
  public interface AsyncService {
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
/**
      };
     */
  private static final class MethodHandlers<Req, Resp> implements
    }
      extends ReflectableServiceBaseDescriptorSupplier
              io.grpc.reflection.testing.Request,
        .build();
    if (result == null) {
              .build();
    }
      responseType = io.grpc.reflection.testing.Reply.class,
  }
  /**

  }
      new io.grpc.stub.AbstractStub.StubFactory<ReflectableServiceBlockingV2Stub>() {
   * A stub to allow clients to do ListenableFuture-style rpc calls to service ReflectableService.

        @java.lang.Override
      io.grpc.reflection.testing.Reply> getMethodMethod;
package io.grpc.reflection.testing;
    @java.lang.Override
    default void method(io.grpc.reflection.testing.Request request,
public final class ReflectableServiceGrpc {
              io.grpc.reflection.testing.Reply>(
  public static final class ReflectableServiceBlockingStub
          getChannel().newCall(getMethodMethod(), getCallOptions()), request);


     */
  /**
    MethodHandlers(AsyncService serviceImpl, int methodId) {
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
    private ReflectableServiceFutureStub(
    @java.lang.Override
    protected ReflectableServiceFutureStub build(
  public static ReflectableServiceBlockingV2Stub newBlockingV2Stub(
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
    }
      switch (methodId) {
    return getMethodMethod;
    }
  }
  /**
    return ReflectableServiceBlockingV2Stub.newStub(factory, channel);
  }
                service, METHODID_METHOD)))
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(

  }
    protected ReflectableServiceBlockingStub build(
        default:
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  }

          return new ReflectableServiceBlockingV2Stub(channel, callOptions);

  }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {



          throw new AssertionError();
    return ReflectableServiceBlockingStub.newStub(factory, channel);


  /**
  /**

    /**
    @java.lang.Override
    private final java.lang.String methodName;
  public static final class ReflectableServiceStub
      return getServiceDescriptor().findMethodByName(methodName);
      this.methodId = methodId;
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
      io.grpc.Channel channel) {
      io.grpc.Channel channel) {
   * A stub to allow clients to do limited synchronous rpc calls to service ReflectableService.
    ReflectableServiceMethodDescriptorSupplier(java.lang.String methodName) {
    @java.lang.Override
                  io.grpc.reflection.testing.Reply.getDefaultInstance()))
    protected ReflectableServiceBlockingV2Stub build(
      return io.grpc.reflection.testing.ReflectionTestProto.getDescriptor();
  public static final class ReflectableServiceFutureStub
    }
    @java.lang.SuppressWarnings("unchecked")
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private ReflectableServiceBlockingV2Stub(
    }
    }
  public static abstract class ReflectableServiceImplBase
    }


     */
import static io.grpc.MethodDescriptor.generateFullMethodName;
   * Base class for the server implementation of the service ReflectableService.
    private final int methodId;

    /**
    }
          getChannel().newCall(getMethodMethod(), getCallOptions()), request, responseObserver);
  }
   */
        if ((getMethodMethod = ReflectableServiceGrpc.getMethodMethod) == null) {
        default:
    }
      };
      extends io.grpc.stub.AbstractBlockingStub<ReflectableServiceBlockingV2Stub> {
      return new ReflectableServiceFutureStub(channel, callOptions);
    /**
   */
    private ReflectableServiceStub(
      extends io.grpc.stub.AbstractAsyncStub<ReflectableServiceStub> {
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {

  }
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
        public ReflectableServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          ReflectableServiceGrpc.getMethodMethod = getMethodMethod =
              .setSchemaDescriptor(new ReflectableServiceMethodDescriptorSupplier("Method"))
  }
    public io.grpc.reflection.testing.Reply method(io.grpc.reflection.testing.Request request) throws io.grpc.StatusException {
@io.grpc.stub.annotations.GrpcGenerated
    ReflectableServiceBaseDescriptorSupplier() {}

          getChannel(), getMethodMethod(), getCallOptions(), request);
    @java.lang.Override
    io.grpc.stub.AbstractStub.StubFactory<ReflectableServiceBlockingStub> factory =
  }
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      extends io.grpc.stub.AbstractBlockingStub<ReflectableServiceBlockingStub> {
        io.grpc.reflection.testing.Request request) {
        if (result == null) {
          return new ReflectableServiceStub(channel, callOptions);
        case METHODID_METHOD:
   */
              io.grpc.MethodDescriptor.<io.grpc.reflection.testing.Request, io.grpc.reflection.testing.Reply>newBuilder()
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
              .setSampledToLocalTracing(true)
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
          return new ReflectableServiceBlockingStub(channel, callOptions);
      return new ReflectableServiceStub(channel, callOptions);
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
  /**
      }
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          return new ReflectableServiceFutureStub(channel, callOptions);
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    @java.lang.Override
  }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      };
      return getFileDescriptor().findServiceByName("ReflectableService");
      return new ReflectableServiceBlockingV2Stub(channel, callOptions);

    public com.google.common.util.concurrent.ListenableFuture<io.grpc.reflection.testing.Reply> method(

        @java.lang.Override
   */
    public void method(io.grpc.reflection.testing.Request request,
  // Static method descriptors that strictly reflect the proto.
  public static ReflectableServiceStub newStub(io.grpc.Channel channel) {
   */
  public static final class ReflectableServiceBlockingV2Stub
    }
  }
  private ReflectableServiceGrpc() {}


    }
   */
}
    io.grpc.stub.AbstractStub.StubFactory<ReflectableServiceBlockingV2Stub> factory =
      extends io.grpc.stub.AbstractFutureStub<ReflectableServiceFutureStub> {
          getChannel(), getMethodMethod(), getCallOptions(), request);
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {

              .setSchemaDescriptor(new ReflectableServiceFileDescriptorSupplier())

        public ReflectableServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  public static ReflectableServiceBlockingStub newBlockingStub(
      synchronized (ReflectableServiceGrpc.class) {
  private static volatile io.grpc.MethodDescriptor<io.grpc.reflection.testing.Request,
  public static ReflectableServiceFutureStub newFutureStub(
   * Creates a new blocking-style stub that supports all types of calls on the service
          io.grpc.stub.ServerCalls.asyncUnaryCall(
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    if ((getMethodMethod = ReflectableServiceGrpc.getMethodMethod) == null) {
   * Creates a new async stub that supports all call types for the service
  }
  /**
        }
      switch (methodId) {

      };
      super(channel, callOptions);
        public ReflectableServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    @java.lang.Override

  /**

      super(channel, callOptions);
      super(channel, callOptions);
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   */

        result = serviceDescriptor;
      super(channel, callOptions);
    protected ReflectableServiceStub build(
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
    }
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Method"))
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
              .build();
    }
    io.grpc.stub.AbstractStub.StubFactory<ReflectableServiceFutureStub> factory =
        }
   */
    }
      new io.grpc.stub.AbstractStub.StubFactory<ReflectableServiceStub>() {
        @java.lang.Override
      this.methodName = methodName;
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
    }
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
        .addMethod(
                  io.grpc.reflection.testing.Request.getDefaultInstance()))
