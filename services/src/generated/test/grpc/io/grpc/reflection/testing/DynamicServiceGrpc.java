   */
      return DynamicServiceGrpc.bindService(this);
          getChannel().newCall(getMethodMethod(), getCallOptions()), request, responseObserver);
  }
      }


  /**
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
        @java.lang.Override
      return new DynamicServiceBlockingV2Stub(channel, callOptions);
    return result;
    @java.lang.Override
    }
                  io.grpc.reflection.testing.DynamicRequest.getDefaultInstance()))
        @java.lang.Override
    protected DynamicServiceFutureStub build(
      switch (methodId) {
    }

   */
      }
        io.grpc.stub.StreamObserver<io.grpc.reflection.testing.DynamicReply> responseObserver) {
@io.grpc.stub.annotations.GrpcGenerated
    private DynamicServiceBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        if ((getMethodMethod = DynamicServiceGrpc.getMethodMethod) == null) {
  /**

    }
     */
    DynamicServiceBaseDescriptorSupplier() {}
              .setSampledToLocalTracing(true)
  public static DynamicServiceStub newStub(io.grpc.Channel channel) {
  private static final class MethodHandlers<Req, Resp> implements

    public io.grpc.stub.StreamObserver<Req> invoke(
      this.methodId = methodId;
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    }
    default void method(io.grpc.reflection.testing.DynamicRequest request,
      extends io.grpc.stub.AbstractFutureStub<DynamicServiceFutureStub> {
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    private DynamicServiceStub(
    io.grpc.stub.AbstractStub.StubFactory<DynamicServiceBlockingV2Stub> factory =

  }
      this.serviceImpl = serviceImpl;

        }
   * <pre>
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
  }
  public static abstract class DynamicServiceImplBase
   */
  /**

 * </pre>
      new io.grpc.stub.AbstractStub.StubFactory<DynamicServiceFutureStub>() {
   */

              io.grpc.reflection.testing.DynamicRequest,
        .addMethod(
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
  }
   * </pre>
      io.grpc.Channel channel) {
  }
     * A method
   * </pre>
    }
    }
 */
  public interface AsyncService {

    }
  }
    }
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
      extends io.grpc.stub.AbstractBlockingStub<DynamicServiceBlockingV2Stub> {
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
        if (result == null) {
  private static final int METHODID_METHOD = 0;


  public static DynamicServiceFutureStub newFutureStub(
  private static final class DynamicServiceMethodDescriptorSupplier
     * <pre>
   * </pre>
   */
}
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
     * </pre>


  /**
   * </pre>
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    /**
              .build();
        default:
 * <pre>

     * <pre>
  public static final class DynamicServiceFutureStub
    }
    io.grpc.stub.AbstractStub.StubFactory<DynamicServiceFutureStub> factory =
          break;
      switch (methodId) {
      return getFileDescriptor().findServiceByName("DynamicService");
   * <pre>
        @java.lang.Override
    public void method(io.grpc.reflection.testing.DynamicRequest request,
      extends io.grpc.stub.AbstractAsyncStub<DynamicServiceStub> {
   * </pre>
      io.grpc.Channel channel) {
   * Creates a new async stub that supports all call types for the service
  }
              .addMethod(getMethodMethod())
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
   */


        default:
    private final int methodId;
      return io.grpc.reflection.testing.DynamicReflectionTestProto.getDescriptor();
   * A stub to allow clients to do asynchronous rpc calls to service DynamicService.
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,

      extends DynamicServiceBaseDescriptorSupplier {
      super(channel, callOptions);

              .build();
      synchronized (DynamicServiceGrpc.class) {
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
   * A DynamicService
     */
    /**
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
              (io.grpc.stub.StreamObserver<io.grpc.reflection.testing.DynamicReply>) responseObserver);

    public io.grpc.reflection.testing.DynamicReply method(io.grpc.reflection.testing.DynamicRequest request) {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DynamicServiceFutureStub(channel, callOptions);
    return DynamicServiceFutureStub.newStub(factory, channel);
          throw new AssertionError();
     * A method
    MethodHandlers(AsyncService serviceImpl, int methodId) {

    @java.lang.Override
          return new DynamicServiceBlockingV2Stub(channel, callOptions);
      implements io.grpc.BindableService, AsyncService {
      io.grpc.reflection.testing.DynamicReply> getMethodMethod() {
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
        }

     * </pre>
    /**
      };
              .setSchemaDescriptor(new DynamicServiceFileDescriptorSupplier())
      fullMethodName = SERVICE_NAME + '/' + "Method",
      responseType = io.grpc.reflection.testing.DynamicReply.class,
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
        public DynamicServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      io.grpc.reflection.testing.DynamicReply> getMethodMethod;
      extends io.grpc.stub.AbstractBlockingStub<DynamicServiceBlockingStub> {

  public static DynamicServiceBlockingV2Stub newBlockingV2Stub(
    }
  public static final class DynamicServiceBlockingStub
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
    protected DynamicServiceBlockingV2Stub build(
          getMethodMethod(),
   */
     * <pre>
      super(channel, callOptions);
   * A DynamicService
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
    if ((getMethodMethod = DynamicServiceGrpc.getMethodMethod) == null) {
        io.grpc.reflection.testing.DynamicRequest request) {
      requestType = io.grpc.reflection.testing.DynamicRequest.class,
    }
  }

  /**
     * <pre>
  private DynamicServiceGrpc() {}
      }
    @java.lang.Override
   * A stub to allow clients to do synchronous rpc calls to service DynamicService.
   * Creates a new blocking-style stub that supports all types of calls on the service
    @java.lang.Override
      super(channel, callOptions);
    }

        case METHODID_METHOD:
    return DynamicServiceBlockingV2Stub.newStub(factory, channel);
    return DynamicServiceStub.newStub(factory, channel);
          throw new AssertionError();
   */
   * A DynamicService
    private final java.lang.String methodName;

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  /**
   * </pre>
      };
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          serviceImpl.method((io.grpc.reflection.testing.DynamicRequest) request,
    }
   * A stub to allow clients to do ListenableFuture-style rpc calls to service DynamicService.
  }
                service, METHODID_METHOD)))
    return DynamicServiceBlockingStub.newStub(factory, channel);
   * A stub to allow clients to do limited synchronous rpc calls to service DynamicService.
  }
    private final AsyncService serviceImpl;
    }
import static io.grpc.MethodDescriptor.generateFullMethodName;
  public static final class DynamicServiceBlockingV2Stub
        public DynamicServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

        public DynamicServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   */
  }
  // Static method descriptors that strictly reflect the proto.

      return new DynamicServiceBlockingStub(channel, callOptions);
      new io.grpc.stub.AbstractStub.StubFactory<DynamicServiceBlockingStub>() {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
        public DynamicServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  }
  private static final class DynamicServiceFileDescriptorSupplier

     * A method
    }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  }
    }
    /**
    @java.lang.Override
    @java.lang.Override
  }
              .setSchemaDescriptor(new DynamicServiceMethodDescriptorSupplier("Method"))
                  io.grpc.reflection.testing.DynamicReply.getDefaultInstance()))
      super(channel, callOptions);
    }
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.reflection.testing.DynamicReply> method(
     * A method
   * A DynamicService
    public io.grpc.reflection.testing.DynamicReply method(io.grpc.reflection.testing.DynamicRequest request) throws io.grpc.StatusException {
      new io.grpc.stub.AbstractStub.StubFactory<DynamicServiceStub>() {
          io.grpc.stub.ServerCalls.asyncUnaryCall(
    io.grpc.stub.AbstractStub.StubFactory<DynamicServiceStub> factory =
     * </pre>
              io.grpc.reflection.testing.DynamicReply>(
  /**
   * A DynamicService
    DynamicServiceFileDescriptorSupplier() {}
    DynamicServiceMethodDescriptorSupplier(java.lang.String methodName) {
              io.grpc.MethodDescriptor.<io.grpc.reflection.testing.DynamicRequest, io.grpc.reflection.testing.DynamicReply>newBuilder()
        .build();
    protected DynamicServiceStub build(
    protected DynamicServiceBlockingStub build(
        }
    }
        io.grpc.stub.StreamObserver<Resp> responseObserver) {

  public static final java.lang.String SERVICE_NAME = "grpc.reflection.testing.DynamicService";
   * <pre>
      return new DynamicServiceFutureStub(channel, callOptions);
    @java.lang.SuppressWarnings("unchecked")
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMethodMethod(), getCallOptions()), request);
    return getMethodMethod;
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  }

          getChannel(), getMethodMethod(), getCallOptions(), request);
      };
    @java.lang.SuppressWarnings("unchecked")
      return io.grpc.stub.ClientCalls.futureUnaryCall(
    @java.lang.Override
    private DynamicServiceBlockingStub(
    @java.lang.Override
/**
        }
          DynamicServiceGrpc.getMethodMethod = getMethodMethod =
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        @java.lang.Override
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
      new io.grpc.stub.AbstractStub.StubFactory<DynamicServiceBlockingV2Stub>() {
     */
    }
    io.grpc.stub.AbstractStub.StubFactory<DynamicServiceBlockingStub> factory =
  }
   * Base class for the server implementation of the service DynamicService.
  public static io.grpc.MethodDescriptor<io.grpc.reflection.testing.DynamicRequest,
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMethodMethod(), responseObserver);
      };
      io.grpc.Channel channel) {
        }
      return getServiceDescriptor().findMethodByName(methodName);
     */
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      synchronized (DynamicServiceGrpc.class) {

  public static final class DynamicServiceStub
          return new DynamicServiceStub(channel, callOptions);
     * </pre>
   */


      }
     */
     * A method
        }
    }
      return new DynamicServiceStub(channel, callOptions);
    if (result == null) {
  private static abstract class DynamicServiceBaseDescriptorSupplier
  /**

package io.grpc.reflection.testing;
public final class DynamicServiceGrpc {
          getChannel(), getMethodMethod(), getCallOptions(), request);
  @io.grpc.stub.annotations.RpcMethod(
    @java.lang.Override
      this.methodName = methodName;
    }
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
  /**

   * <pre>

     * </pre>
  /**
  private static volatile io.grpc.MethodDescriptor<io.grpc.reflection.testing.DynamicRequest,
   * <pre>
    }
            new MethodHandlers<
        result = serviceDescriptor;
   * <pre>
 * A DynamicService
   * A DynamicService

        io.grpc.stub.StreamObserver<io.grpc.reflection.testing.DynamicReply> responseObserver) {
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
    }
  }
    io.grpc.MethodDescriptor<io.grpc.reflection.testing.DynamicRequest, io.grpc.reflection.testing.DynamicReply> getMethodMethod;
    /**
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Method"))
      extends DynamicServiceBaseDescriptorSupplier

    io.grpc.ServiceDescriptor result = serviceDescriptor;

     * <pre>
          return new DynamicServiceBlockingStub(channel, callOptions);

    private DynamicServiceFutureStub(
  public static DynamicServiceBlockingStub newBlockingStub(
