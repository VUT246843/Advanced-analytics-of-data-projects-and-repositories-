
          throw new AssertionError();
      requestType = io.grpc.testing.integration.Messages.ReconnectParams.class,
          io.grpc.stub.ServerCalls.asyncUnaryCall(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      implements io.grpc.BindableService, AsyncService {
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
  public static abstract class ReconnectServiceImplBase
    }
     */
    ReconnectServiceBaseDescriptorSupplier() {}
  @io.grpc.stub.annotations.RpcMethod(
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
        if (result == null) {
  }
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty>) responseObserver);
      synchronized (ReconnectServiceGrpc.class) {
    }
          ReconnectServiceGrpc.getStartMethod = getStartMethod =

      };
        }
    ReconnectServiceMethodDescriptorSupplier(java.lang.String methodName) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStopMethod(), responseObserver);
              .setSchemaDescriptor(new ReconnectServiceMethodDescriptorSupplier("Stop"))



  }
    @java.lang.Override
  /**
    }
        }
        case METHODID_STOP:
        io.grpc.testing.integration.EmptyProtos.Empty request) {
  private static final class ReconnectServiceFileDescriptorSupplier
    /**
      fullMethodName = SERVICE_NAME + '/' + "Stop",
   * <pre>
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Stop"))
    }
    private ReconnectServiceStub(
          return new ReconnectServiceStub(channel, callOptions);
   * <pre>
        @java.lang.Override
      io.grpc.Channel channel) {
    @java.lang.SuppressWarnings("unchecked")
      io.grpc.Channel channel) {

    return getStopMethod;
  /**
      new io.grpc.stub.AbstractStub.StubFactory<ReconnectServiceBlockingStub>() {
   */
public final class ReconnectServiceGrpc {
          return new ReconnectServiceBlockingV2Stub(channel, callOptions);
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
              io.grpc.testing.integration.EmptyProtos.Empty>(
    }
    }
      }
  private ReconnectServiceGrpc() {}
    public void stop(io.grpc.testing.integration.EmptyProtos.Empty request,
          getStopMethod(),
 * A service used to control reconnect server.
        }
      }
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.ReconnectInfo> responseObserver) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
      };
    io.grpc.stub.AbstractStub.StubFactory<ReconnectServiceBlockingV2Stub> factory =
   */
    }
     */

@io.grpc.stub.annotations.GrpcGenerated
      fullMethodName = SERVICE_NAME + '/' + "Start",
    }

      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
          getChannel().newCall(getStartMethod(), getCallOptions()), request, responseObserver);
     */
   * Creates a new blocking-style stub that supports all types of calls on the service
  private static final int METHODID_START = 0;
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
    /**
    }

          serviceImpl.stop((io.grpc.testing.integration.EmptyProtos.Empty) request,
        public ReconnectServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        default:
    }
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
    @java.lang.Override

        public ReconnectServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.ReconnectParams, io.grpc.testing.integration.EmptyProtos.Empty> getStartMethod;
  public static ReconnectServiceFutureStub newFutureStub(
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          break;

   * <pre>
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(

  }
    return ReconnectServiceStub.newStub(factory, channel);
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
    public io.grpc.testing.integration.Messages.ReconnectInfo stop(io.grpc.testing.integration.EmptyProtos.Empty request) throws io.grpc.StatusException {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   * A service used to control reconnect server.
  public interface AsyncService {
   * <pre>
    @java.lang.Override

  public static final class ReconnectServiceFutureStub
          getChannel().newCall(getStartMethod(), getCallOptions()), request);
}
        public ReconnectServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  }
    @java.lang.SuppressWarnings("unchecked")
   * A service used to control reconnect server.
    private ReconnectServiceFutureStub(
  }
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
 * </pre>
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
   * <pre>

  }
          serviceImpl.start((io.grpc.testing.integration.Messages.ReconnectParams) request,
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    }
      requestType = io.grpc.testing.integration.EmptyProtos.Empty.class,
              .setSampledToLocalTracing(true)
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
              .build();
      this.methodName = methodName;
    }
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(

    io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.Messages.ReconnectInfo> getStopMethod;
      super(channel, callOptions);
    private ReconnectServiceBlockingStub(
        result = serviceDescriptor;
    io.grpc.stub.AbstractStub.StubFactory<ReconnectServiceBlockingStub> factory =
  }
    if (result == null) {
    protected ReconnectServiceStub build(
    @java.lang.Override
        }
  public static final class ReconnectServiceBlockingV2Stub
        if ((getStopMethod = ReconnectServiceGrpc.getStopMethod) == null) {

              .addMethod(getStopMethod())
   */
      super(channel, callOptions);
        @java.lang.Override
                service, METHODID_STOP)))
        .build();
  }
    if ((getStopMethod = ReconnectServiceGrpc.getStopMethod) == null) {
    private ReconnectServiceBlockingV2Stub(
  public static final class ReconnectServiceStub
  /**
      responseType = io.grpc.testing.integration.EmptyProtos.Empty.class,
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
                  io.grpc.testing.integration.Messages.ReconnectParams.getDefaultInstance()))
              .addMethod(getStartMethod())
      extends io.grpc.stub.AbstractAsyncStub<ReconnectServiceStub> {
    }
        case METHODID_START:
    }
      return new ReconnectServiceStub(channel, callOptions);
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.ReconnectInfo>) responseObserver);
      extends io.grpc.stub.AbstractBlockingStub<ReconnectServiceBlockingV2Stub> {
      synchronized (ReconnectServiceGrpc.class) {
      super(channel, callOptions);

  }

    }
          getChannel(), getStartMethod(), getCallOptions(), request);

                service, METHODID_START)))
      super(channel, callOptions);
     */
      return new ReconnectServiceBlockingV2Stub(channel, callOptions);
  }
      return new ReconnectServiceBlockingStub(channel, callOptions);
    default void stop(io.grpc.testing.integration.EmptyProtos.Empty request,
      switch (methodId) {
        }
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.EmptyProtos.Empty> start(
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
    return ReconnectServiceFutureStub.newStub(factory, channel);
    /**
    }

    }
    return ReconnectServiceBlockingV2Stub.newStub(factory, channel);
          getChannel().newCall(getStopMethod(), getCallOptions()), request, responseObserver);
      return getFileDescriptor().findServiceByName("ReconnectService");
     */
  }
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.ReconnectParams,

              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
  /**

  }
        if ((getStartMethod = ReconnectServiceGrpc.getStartMethod) == null) {
      extends io.grpc.stub.AbstractFutureStub<ReconnectServiceFutureStub> {
    @java.lang.Override
import static io.grpc.MethodDescriptor.generateFullMethodName;
          getChannel().newCall(getStopMethod(), getCallOptions()), request);

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    }
        io.grpc.testing.integration.Messages.ReconnectParams request) {
              .setSchemaDescriptor(new ReconnectServiceMethodDescriptorSupplier("Start"))
    ReconnectServiceFileDescriptorSupplier() {}

    private final AsyncService serviceImpl;
        }
    io.grpc.stub.AbstractStub.StubFactory<ReconnectServiceFutureStub> factory =
   */

  public static ReconnectServiceStub newStub(io.grpc.Channel channel) {
   * A service used to control reconnect server.
  public static final java.lang.String SERVICE_NAME = "grpc.testing.ReconnectService";
    /**
    }
      new io.grpc.stub.AbstractStub.StubFactory<ReconnectServiceStub>() {
    @java.lang.Override

  private static final int METHODID_STOP = 1;
  private static final class ReconnectServiceMethodDescriptorSupplier
  }
      }
      io.grpc.stub.ClientCalls.asyncUnaryCall(
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStartMethod(), responseObserver);
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Start"))
    public io.grpc.testing.integration.EmptyProtos.Empty start(io.grpc.testing.integration.Messages.ReconnectParams request) {
   * </pre>
    /**
      extends ReconnectServiceBaseDescriptorSupplier {
    public io.grpc.stub.StreamObserver<Req> invoke(
   */
      io.grpc.testing.integration.EmptyProtos.Empty> getStartMethod;


        io.grpc.stub.StreamObserver<Resp> responseObserver) {
   * A stub to allow clients to do asynchronous rpc calls to service ReconnectService.
      return new ReconnectServiceFutureStub(channel, callOptions);
      this.methodId = methodId;
  /**
     */
      return ReconnectServiceGrpc.bindService(this);
        default:

   * A stub to allow clients to do limited synchronous rpc calls to service ReconnectService.
    default void start(io.grpc.testing.integration.Messages.ReconnectParams request,
   * </pre>
package io.grpc.testing.integration;
          getChannel(), getStopMethod(), getCallOptions(), request);
            new MethodHandlers<
              io.grpc.testing.integration.Messages.ReconnectInfo>(
  /**
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
 */
    if ((getStartMethod = ReconnectServiceGrpc.getStartMethod) == null) {
  /**
              .setSampledToLocalTracing(true)
     */
              .build();
        .addMethod(
    /**
      this.serviceImpl = serviceImpl;
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.Messages.ReconnectInfo>newBuilder()
        }
    private final int methodId;
   * </pre>


        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          break;
   * A stub to allow clients to do synchronous rpc calls to service ReconnectService.

    /**
    protected ReconnectServiceFutureStub build(
    }
 * <pre>
   * A service used to control reconnect server.
          return new ReconnectServiceBlockingStub(channel, callOptions);
    public void start(io.grpc.testing.integration.Messages.ReconnectParams request,

      };
    }

    }
    io.grpc.stub.AbstractStub.StubFactory<ReconnectServiceStub> factory =
      extends io.grpc.stub.AbstractBlockingStub<ReconnectServiceBlockingStub> {
  /**
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    @java.lang.Override
              io.grpc.testing.integration.EmptyProtos.Empty,
   */


    @java.lang.Override
  private static abstract class ReconnectServiceBaseDescriptorSupplier
              .build();
    protected ReconnectServiceBlockingStub build(
    protected ReconnectServiceBlockingV2Stub build(
          return new ReconnectServiceFutureStub(channel, callOptions);
  /**
        .addMethod(
  // Static method descriptors that strictly reflect the proto.

   * A stub to allow clients to do ListenableFuture-style rpc calls to service ReconnectService.
          getChannel(), getStartMethod(), getCallOptions(), request);
   * <pre>
  private static final class MethodHandlers<Req, Resp> implements
            new MethodHandlers<

    /**
    public io.grpc.testing.integration.Messages.ReconnectInfo stop(io.grpc.testing.integration.EmptyProtos.Empty request) {

  public static ReconnectServiceBlockingV2Stub newBlockingV2Stub(
          getStartMethod(),
      new io.grpc.stub.AbstractStub.StubFactory<ReconnectServiceBlockingV2Stub>() {
     */
   */
  public static final class ReconnectServiceBlockingStub
  }
    }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          ReconnectServiceGrpc.getStopMethod = getStopMethod =

          getChannel(), getStopMethod(), getCallOptions(), request);
        @java.lang.Override
    }
      }
  /**
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.Messages.ReconnectInfo> stop(
              io.grpc.testing.integration.Messages.ReconnectParams,
      io.grpc.testing.integration.EmptyProtos.Empty> getStartMethod() {
      return io.grpc.testing.integration.Test.getDescriptor();


      };
    }
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
   * </pre>

     */
    }
  }
    /**
    @java.lang.Override
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Messages.ReconnectParams, io.grpc.testing.integration.EmptyProtos.Empty>newBuilder()
    private final java.lang.String methodName;
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
                  io.grpc.testing.integration.Messages.ReconnectInfo.getDefaultInstance()))

    return result;
    return ReconnectServiceBlockingStub.newStub(factory, channel);
  @io.grpc.stub.annotations.RpcMethod(
      return getServiceDescriptor().findMethodByName(methodName);
    }
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
   * Base class for the server implementation of the service ReconnectService.
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
    }
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
   * A service used to control reconnect server.
    }
    public io.grpc.testing.integration.EmptyProtos.Empty start(io.grpc.testing.integration.Messages.ReconnectParams request) throws io.grpc.StatusException {
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.ReconnectInfo> responseObserver) {
      synchronized (ReconnectServiceGrpc.class) {
    return getStartMethod;
        @java.lang.Override
      io.grpc.testing.integration.Messages.ReconnectInfo> getStopMethod() {
   * A service used to control reconnect server.
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
   */
              .setSchemaDescriptor(new ReconnectServiceFileDescriptorSupplier())
  }
/**
      switch (methodId) {
  }
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.ReconnectParams,
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
    /**
      return io.grpc.stub.ClientCalls.futureUnaryCall(
      io.grpc.testing.integration.Messages.ReconnectInfo> getStopMethod;

      extends ReconnectServiceBaseDescriptorSupplier

      responseType = io.grpc.testing.integration.Messages.ReconnectInfo.class,
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
      }
  public static ReconnectServiceBlockingStub newBlockingStub(
   * </pre>
   * </pre>
    MethodHandlers(AsyncService serviceImpl, int methodId) {
   */
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
        public ReconnectServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      new io.grpc.stub.AbstractStub.StubFactory<ReconnectServiceFutureStub>() {
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
          throw new AssertionError();

    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
   * Creates a new async stub that supports all call types for the service
      io.grpc.stub.ClientCalls.asyncUnaryCall(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   */
          io.grpc.stub.ServerCalls.asyncUnaryCall(
    io.grpc.ServiceDescriptor result = serviceDescriptor;
  }
      io.grpc.Channel channel) {

     */
