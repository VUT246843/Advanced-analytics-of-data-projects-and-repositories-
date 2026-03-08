 */
  /**
    /**
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
      extends io.grpc.stub.AbstractBlockingStub<EchoTestServiceBlockingV2Stub> {
      extends io.grpc.stub.AbstractAsyncStub<EchoTestServiceStub> {
      new io.grpc.stub.AbstractStub.StubFactory<EchoTestServiceStub>() {
      responseType = io.istio.test.Echo.EchoResponse.class,
      io.grpc.Channel channel) {
    }
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(

        @java.lang.Override
    }
    }


  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
      synchronized (EchoTestServiceGrpc.class) {
    io.grpc.MethodDescriptor<io.istio.test.Echo.EchoRequest, io.istio.test.Echo.EchoResponse> getEchoMethod;
              io.istio.test.Echo.ForwardEchoResponse>(
      return getFileDescriptor().findServiceByName("EchoTestService");
    default void forwardEcho(io.istio.test.Echo.ForwardEchoRequest request,
  /**
      new io.grpc.stub.AbstractStub.StubFactory<EchoTestServiceBlockingV2Stub>() {
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      extends EchoTestServiceBaseDescriptorSupplier {
      }
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
            new MethodHandlers<
      this.methodName = methodName;
      switch (methodId) {
  /**
    public void echo(io.istio.test.Echo.EchoRequest request,
    public io.istio.test.Echo.EchoResponse echo(io.istio.test.Echo.EchoRequest request) {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    return EchoTestServiceBlockingV2Stub.newStub(factory, channel);
  private static final class MethodHandlers<Req, Resp> implements
    private EchoTestServiceBlockingV2Stub(
  }
    }
package io.istio.test;
   */
          getChannel(), getEchoMethod(), getCallOptions(), request);
    }
    io.grpc.stub.AbstractStub.StubFactory<EchoTestServiceBlockingStub> factory =
      io.grpc.Channel channel) {


          getChannel().newCall(getForwardEchoMethod(), getCallOptions()), request);
          break;
  public static io.grpc.MethodDescriptor<io.istio.test.Echo.EchoRequest,
      io.istio.test.Echo.EchoResponse> getEchoMethod;
          return new EchoTestServiceFutureStub(channel, callOptions);

      fullMethodName = SERVICE_NAME + '/' + "Echo",
     */
    io.grpc.MethodDescriptor<io.istio.test.Echo.ForwardEchoRequest, io.istio.test.Echo.ForwardEchoResponse> getForwardEchoMethod;
  public static final class EchoTestServiceBlockingV2Stub

      this.serviceImpl = serviceImpl;
      requestType = io.istio.test.Echo.ForwardEchoRequest.class,
  private EchoTestServiceGrpc() {}

        io.grpc.stub.StreamObserver<io.istio.test.Echo.EchoResponse> responseObserver) {
  }
              .addMethod(getForwardEchoMethod())
        io.istio.test.Echo.ForwardEchoRequest request) {
    @java.lang.Override
      return EchoTestServiceGrpc.bindService(this);

  /**

      super(channel, callOptions);
                  io.istio.test.Echo.EchoResponse.getDefaultInstance()))
        public EchoTestServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      };
          return new EchoTestServiceBlockingV2Stub(channel, callOptions);
    /**

              .build();
  }
    if ((getForwardEchoMethod = EchoTestServiceGrpc.getForwardEchoMethod) == null) {
  public static final class EchoTestServiceBlockingStub
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
      io.istio.test.Echo.ForwardEchoResponse> getForwardEchoMethod() {
          EchoTestServiceGrpc.getEchoMethod = getEchoMethod =

          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
  private static final class EchoTestServiceMethodDescriptorSupplier
   */
      return io.grpc.stub.ClientCalls.futureUnaryCall(


      super(channel, callOptions);
              io.grpc.MethodDescriptor.<io.istio.test.Echo.ForwardEchoRequest, io.istio.test.Echo.ForwardEchoResponse>newBuilder()
              .addMethod(getEchoMethod())
    }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

          EchoTestServiceGrpc.getForwardEchoMethod = getForwardEchoMethod =
  public static final java.lang.String SERVICE_NAME = "proto.EchoTestService";
    }
  public static final class EchoTestServiceFutureStub
   * A stub to allow clients to do asynchronous rpc calls to service EchoTestService.
   * Creates a new blocking-style stub that supports all types of calls on the service
        }
          getEchoMethod(),
      synchronized (EchoTestServiceGrpc.class) {
    private EchoTestServiceBlockingStub(
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Echo"))
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
        }
    /**
          getChannel().newCall(getEchoMethod(), getCallOptions()), request, responseObserver);
    @java.lang.Override
    public io.grpc.stub.StreamObserver<Req> invoke(
          getForwardEchoMethod(),
    @java.lang.Override
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
          break;
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {

    io.grpc.stub.AbstractStub.StubFactory<EchoTestServiceStub> factory =
        @java.lang.Override
      this.methodId = methodId;
  private static final int METHODID_ECHO = 0;
    return EchoTestServiceBlockingStub.newStub(factory, channel);
          serviceImpl.forwardEcho((io.istio.test.Echo.ForwardEchoRequest) request,
    }

      new io.grpc.stub.AbstractStub.StubFactory<EchoTestServiceBlockingStub>() {
     */
                  io.istio.test.Echo.EchoRequest.getDefaultInstance()))
  private static volatile io.grpc.MethodDescriptor<io.istio.test.Echo.EchoRequest,
    private final int methodId;
    /**

   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
      };
        if ((getForwardEchoMethod = EchoTestServiceGrpc.getForwardEchoMethod) == null) {
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
     */

    }
              .setSchemaDescriptor(new EchoTestServiceMethodDescriptorSupplier("Echo"))
      return io.istio.test.Echo.getDescriptor();
     */
  }
  }
    /**
public final class EchoTestServiceGrpc {
              io.grpc.MethodDescriptor.<io.istio.test.Echo.EchoRequest, io.istio.test.Echo.EchoResponse>newBuilder()
        @java.lang.Override
    return result;

              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
    /**
      switch (methodId) {
          throw new AssertionError();
        io.istio.test.Echo.EchoRequest request) {
        io.grpc.stub.StreamObserver<io.istio.test.Echo.ForwardEchoResponse> responseObserver) {

    /**
              .setSampledToLocalTracing(true)
        default:
        public EchoTestServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    EchoTestServiceBaseDescriptorSupplier() {}
    }
    public void forwardEcho(io.istio.test.Echo.ForwardEchoRequest request,
                service, METHODID_ECHO)))
   */
   * A stub to allow clients to do synchronous rpc calls to service EchoTestService.
  }
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEchoMethod(), responseObserver);
        if (result == null) {

    EchoTestServiceMethodDescriptorSupplier(java.lang.String methodName) {
        default:
  }
    }
              .setSampledToLocalTracing(true)
        }
    }
    }

  /**
          io.grpc.stub.ServerCalls.asyncUnaryCall(
    }
    }

    io.grpc.stub.AbstractStub.StubFactory<EchoTestServiceFutureStub> factory =
      responseType = io.istio.test.Echo.ForwardEchoResponse.class,
     */
    protected EchoTestServiceStub build(
          getChannel(), getForwardEchoMethod(), getCallOptions(), request);
  public static io.grpc.MethodDescriptor<io.istio.test.Echo.ForwardEchoRequest,
      super(channel, callOptions);
        io.grpc.stub.StreamObserver<io.istio.test.Echo.ForwardEchoResponse> responseObserver) {
  private static abstract class EchoTestServiceBaseDescriptorSupplier
      return new EchoTestServiceFutureStub(channel, callOptions);
    private final java.lang.String methodName;
}
    public io.istio.test.Echo.EchoResponse echo(io.istio.test.Echo.EchoRequest request) throws io.grpc.StatusException {
              (io.grpc.stub.StreamObserver<io.istio.test.Echo.ForwardEchoResponse>) responseObserver);
      }
    @java.lang.Override


      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    @java.lang.SuppressWarnings("unchecked")
                  io.istio.test.Echo.ForwardEchoResponse.getDefaultInstance()))

                service, METHODID_FORWARD_ECHO)))
    private EchoTestServiceFutureStub(
   * Base class for the server implementation of the service EchoTestService.
              .setSchemaDescriptor(new EchoTestServiceMethodDescriptorSupplier("ForwardEcho"))
          return new EchoTestServiceStub(channel, callOptions);
   * A stub to allow clients to do ListenableFuture-style rpc calls to service EchoTestService.
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
          getChannel(), getForwardEchoMethod(), getCallOptions(), request);
          getChannel(), getEchoMethod(), getCallOptions(), request);
   * Creates a new async stub that supports all call types for the service
        .addMethod(

     */
          serviceImpl.echo((io.istio.test.Echo.EchoRequest) request,

        }
   */
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  private static final int METHODID_FORWARD_ECHO = 1;
   */
                  io.istio.test.Echo.ForwardEchoRequest.getDefaultInstance()))
     */
    EchoTestServiceFileDescriptorSupplier() {}
    }
        }

        case METHODID_ECHO:
    private EchoTestServiceStub(
          throw new AssertionError();
              io.istio.test.Echo.EchoRequest,
    }
    if ((getEchoMethod = EchoTestServiceGrpc.getEchoMethod) == null) {
      }
    }
  }
    if (result == null) {
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    public io.istio.test.Echo.ForwardEchoResponse forwardEcho(io.istio.test.Echo.ForwardEchoRequest request) {
              io.istio.test.Echo.ForwardEchoRequest,
    @java.lang.Override
      };

    public io.istio.test.Echo.ForwardEchoResponse forwardEcho(io.istio.test.Echo.ForwardEchoRequest request) throws io.grpc.StatusException {
  /**
        case METHODID_FORWARD_ECHO:
    }
  public static final class EchoTestServiceStub
     */

      return io.grpc.stub.ClientCalls.futureUnaryCall(
    }

  }
     */
/**
      new io.grpc.stub.AbstractStub.StubFactory<EchoTestServiceFutureStub>() {
     */
      extends io.grpc.stub.AbstractBlockingStub<EchoTestServiceBlockingStub> {
              io.istio.test.Echo.EchoResponse>(
  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<io.istio.test.Echo.ForwardEchoRequest,
  }
    private final AsyncService serviceImpl;
    return EchoTestServiceFutureStub.newStub(factory, channel);

    io.grpc.stub.AbstractStub.StubFactory<EchoTestServiceBlockingV2Stub> factory =
      super(channel, callOptions);
@io.grpc.stub.annotations.GrpcGenerated
      return new EchoTestServiceBlockingV2Stub(channel, callOptions);
    @java.lang.Override

              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ForwardEcho"))
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
              .build();
  }
    public com.google.common.util.concurrent.ListenableFuture<io.istio.test.Echo.EchoResponse> echo(
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    }
      }
   */

  }
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      return getServiceDescriptor().findMethodByName(methodName);
  public static EchoTestServiceBlockingStub newBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      io.grpc.Channel channel) {

    public com.google.common.util.concurrent.ListenableFuture<io.istio.test.Echo.ForwardEchoResponse> forwardEcho(
      return new EchoTestServiceStub(channel, callOptions);
    return getEchoMethod;
      fullMethodName = SERVICE_NAME + '/' + "ForwardEcho",
    @java.lang.Override
    /**

        io.grpc.stub.StreamObserver<io.istio.test.Echo.EchoResponse> responseObserver) {
    return EchoTestServiceStub.newStub(factory, channel);
    }
        if ((getEchoMethod = EchoTestServiceGrpc.getEchoMethod) == null) {
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
   */
  /**
      extends io.grpc.stub.AbstractFutureStub<EchoTestServiceFutureStub> {
   */
  /**
    @java.lang.SuppressWarnings("unchecked")
      implements io.grpc.BindableService, AsyncService {
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
  /**
    @java.lang.Override
        result = serviceDescriptor;
              .build();
   */
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
    @java.lang.Override
      }
  public static abstract class EchoTestServiceImplBase
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
              .setSchemaDescriptor(new EchoTestServiceFileDescriptorSupplier())
  }
          return new EchoTestServiceBlockingStub(channel, callOptions);
   * Creates a new ListenableFuture-style stub that supports unary calls on the service

          getChannel().newCall(getEchoMethod(), getCallOptions()), request);
      synchronized (EchoTestServiceGrpc.class) {


              (io.grpc.stub.StreamObserver<io.istio.test.Echo.EchoResponse>) responseObserver);
      requestType = io.istio.test.Echo.EchoRequest.class,
            new MethodHandlers<
  private static final class EchoTestServiceFileDescriptorSupplier
  /**
    }
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
        public EchoTestServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      extends EchoTestServiceBaseDescriptorSupplier
    }

  public static EchoTestServiceBlockingV2Stub newBlockingV2Stub(
    MethodHandlers(AsyncService serviceImpl, int methodId) {
  public static EchoTestServiceFutureStub newFutureStub(
    }
    }
    protected EchoTestServiceBlockingStub build(
      io.grpc.stub.ClientCalls.asyncUnaryCall(
        }
   * A stub to allow clients to do limited synchronous rpc calls to service EchoTestService.
   */
        @java.lang.Override
      return new EchoTestServiceBlockingStub(channel, callOptions);
  }
    protected EchoTestServiceBlockingV2Stub build(

    }
  }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        .addMethod(
      io.istio.test.Echo.EchoResponse> getEchoMethod() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;

  public static EchoTestServiceStub newStub(io.grpc.Channel channel) {
      };
    }
  }
    return getForwardEchoMethod;
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
      io.istio.test.Echo.ForwardEchoResponse> getForwardEchoMethod;
    /**
    protected EchoTestServiceFutureStub build(
          getChannel().newCall(getForwardEchoMethod(), getCallOptions()), request, responseObserver);
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(

        .build();
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          io.grpc.stub.ServerCalls.asyncUnaryCall(
import static io.grpc.MethodDescriptor.generateFullMethodName;
  public interface AsyncService {
        public EchoTestServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  }
        }
  @io.grpc.stub.annotations.RpcMethod(

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
    default void echo(io.istio.test.Echo.EchoRequest request,
  }
  @io.grpc.stub.annotations.RpcMethod(

    /**
    }

      return io.grpc.stub.ClientCalls.blockingUnaryCall(
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getForwardEchoMethod(), responseObserver);
      io.grpc.stub.ClientCalls.asyncUnaryCall(
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
