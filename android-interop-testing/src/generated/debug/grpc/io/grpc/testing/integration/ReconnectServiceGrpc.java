    }
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
    @java.lang.Override
      }
        case METHODID_STOP:
          getChannel().newCall(getStartMethod(), getCallOptions()), request);
      switch (methodId) {
   * </pre>
      };
          break;
     */
      this.serviceImpl = serviceImpl;
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
        io.grpc.testing.integration.EmptyProtos.Empty request) {
          getChannel(), getStopMethod(), getCallOptions(), request);
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          getChannel().newCall(getStartMethod(), getCallOptions()), request, responseObserver);
              io.grpc.testing.integration.EmptyProtos.Empty,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
        .addMethod(
        default:
      io.grpc.Channel channel) {
  // Static method descriptors that strictly reflect the proto.
      io.grpc.testing.integration.EmptyProtos.Empty> getStartMethod() {
          getStopMethod(),
     */
          io.grpc.stub.ServerCalls.asyncUnaryCall(
    }
  /**
  }
        if ((getStartMethod = ReconnectServiceGrpc.getStartMethod) == null) {
  private static final int METHODID_STOP = 1;
    /**
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Stop"))
  public static ReconnectServiceBlockingStub newBlockingStub(

        case METHODID_START:
      extends io.grpc.stub.AbstractFutureStub<ReconnectServiceFutureStub> {
      requestType = io.grpc.testing.integration.EmptyProtos.Empty.class,
    MethodHandlers(AsyncService serviceImpl, int methodId) {
    /**
      return io.grpc.stub.ClientCalls.futureUnaryCall(
      fullMethodName = SERVICE_NAME + '/' + "Start",
    @java.lang.Override
    /**
      };
  }
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(

    }
              .setSampledToLocalTracing(true)
  }
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.ReconnectInfo> responseObserver) {
   */
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.Messages.ReconnectInfo> stop(
        }
import static io.grpc.MethodDescriptor.generateFullMethodName;
  public static final class ReconnectServiceBlockingV2Stub
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
   */
      return new ReconnectServiceStub(channel, callOptions);
          throw new AssertionError();
   * A service used to control reconnect server.
     */
    }
        }
     */
   */
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Start"))
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
   * </pre>
    }
   * A stub to allow clients to do synchronous rpc calls to service ReconnectService.
 * A service used to control reconnect server.
   */
    /**

              .setSampledToLocalTracing(true)
      new io.grpc.stub.AbstractStub.StubFactory<ReconnectServiceStub>() {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    /**
    public io.grpc.testing.integration.EmptyProtos.Empty start(io.grpc.testing.integration.Messages.ReconnectParams request) throws io.grpc.StatusException {
        }
      }
  }

    @java.lang.Override
        public ReconnectServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
              .build();
              .addMethod(getStopMethod())
      }
    @java.lang.Override
   * A service used to control reconnect server.
        if ((getStopMethod = ReconnectServiceGrpc.getStopMethod) == null) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStartMethod(), responseObserver);
    io.grpc.stub.AbstractStub.StubFactory<ReconnectServiceBlockingV2Stub> factory =
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)

  /**
  }
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.ReconnectParams,
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Messages.ReconnectParams, io.grpc.testing.integration.EmptyProtos.Empty>newBuilder()
          throw new AssertionError();
          return new ReconnectServiceBlockingV2Stub(channel, callOptions);
  public static final class ReconnectServiceFutureStub

        io.grpc.testing.integration.Messages.ReconnectParams request) {
      }
    io.grpc.ServiceDescriptor result = serviceDescriptor;
          return new ReconnectServiceBlockingStub(channel, callOptions);
        public ReconnectServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    /**
  private static final class MethodHandlers<Req, Resp> implements
    io.grpc.stub.AbstractStub.StubFactory<ReconnectServiceStub> factory =
                service, METHODID_STOP)))
    return ReconnectServiceBlockingV2Stub.newStub(factory, channel);
   * <pre>
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  private static final int METHODID_START = 0;
      switch (methodId) {
    }
              io.grpc.testing.integration.Messages.ReconnectInfo>(
}
  /**
    public io.grpc.stub.StreamObserver<Req> invoke(
    /**

@io.grpc.stub.annotations.GrpcGenerated
      extends io.grpc.stub.AbstractBlockingStub<ReconnectServiceBlockingV2Stub> {
    public io.grpc.testing.integration.Messages.ReconnectInfo stop(io.grpc.testing.integration.EmptyProtos.Empty request) throws io.grpc.StatusException {
        }
     */
          ReconnectServiceGrpc.getStopMethod = getStopMethod =
    protected ReconnectServiceBlockingV2Stub build(
   * <pre>
    public void start(io.grpc.testing.integration.Messages.ReconnectParams request,
   * A stub to allow clients to do asynchronous rpc calls to service ReconnectService.
    }
    /**

    }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      io.grpc.Channel channel) {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .addMethod(getStartMethod())
   * A service used to control reconnect server.
    }
/**
  }
    }
  /**


   * </pre>
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
  /**
  /**
    /**
          getStartMethod(),
      new io.grpc.stub.AbstractStub.StubFactory<ReconnectServiceBlockingV2Stub>() {
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.ReconnectParams, io.grpc.testing.integration.EmptyProtos.Empty> getStartMethod;
public final class ReconnectServiceGrpc {
      io.grpc.Channel channel) {
    private final AsyncService serviceImpl;
    }
        @java.lang.Override
   * <pre>
   * Base class for the server implementation of the service ReconnectService.
            new MethodHandlers<


        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {

  public static final java.lang.String SERVICE_NAME = "grpc.testing.ReconnectService";
    return getStopMethod;
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
              io.grpc.testing.integration.EmptyProtos.Empty>(
      implements io.grpc.BindableService, AsyncService {
    private ReconnectServiceBlockingV2Stub(
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
          getChannel().newCall(getStopMethod(), getCallOptions()), request, responseObserver);

              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
   * A service used to control reconnect server.
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
  }

      synchronized (ReconnectServiceGrpc.class) {

    }
 * <pre>

  /**
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(

          return new ReconnectServiceStub(channel, callOptions);
              io.grpc.testing.integration.Messages.ReconnectParams,
        }
    if ((getStopMethod = ReconnectServiceGrpc.getStopMethod) == null) {
   * A stub to allow clients to do limited synchronous rpc calls to service ReconnectService.
  /**
              .build();
    }
    public void stop(io.grpc.testing.integration.EmptyProtos.Empty request,
      io.grpc.testing.integration.EmptyProtos.Empty> getStartMethod;
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.ReconnectInfo> responseObserver) {
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.ReconnectInfo>) responseObserver);

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    }
   */
   * </pre>
      new io.grpc.stub.AbstractStub.StubFactory<ReconnectServiceBlockingStub>() {
        .addMethod(
      io.grpc.testing.integration.Messages.ReconnectInfo> getStopMethod() {
    @java.lang.Override
    }
      responseType = io.grpc.testing.integration.Messages.ReconnectInfo.class,
  /**
  public static ReconnectServiceBlockingV2Stub newBlockingV2Stub(
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.ReconnectParams,
                  io.grpc.testing.integration.Messages.ReconnectParams.getDefaultInstance()))
   * Creates a new blocking-style stub that supports all types of calls on the service
  @io.grpc.stub.annotations.RpcMethod(
    @java.lang.SuppressWarnings("unchecked")
        }
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.Messages.ReconnectInfo>newBuilder()
      new io.grpc.stub.AbstractStub.StubFactory<ReconnectServiceFutureStub>() {

   */
  /**

  @io.grpc.stub.annotations.RpcMethod(
        default:
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
  }
   * </pre>
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
  }

      this.methodId = methodId;
      synchronized (ReconnectServiceGrpc.class) {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  }


          io.grpc.stub.ServerCalls.asyncUnaryCall(
        if (result == null) {
  }


                service, METHODID_START)))
      extends io.grpc.stub.AbstractBlockingStub<ReconnectServiceBlockingStub> {
      }
  }
  public static final class ReconnectServiceBlockingStub
    default void stop(io.grpc.testing.integration.EmptyProtos.Empty request,
      return new ReconnectServiceBlockingStub(channel, callOptions);
    }
      extends io.grpc.stub.AbstractAsyncStub<ReconnectServiceStub> {
    public io.grpc.testing.integration.Messages.ReconnectInfo stop(io.grpc.testing.integration.EmptyProtos.Empty request) {
          return new ReconnectServiceFutureStub(channel, callOptions);
   * Creates a new async stub that supports all call types for the service
     */
    return getStartMethod;
      fullMethodName = SERVICE_NAME + '/' + "Stop",
    }
   */
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
  }
   * <pre>
    protected ReconnectServiceStub build(
    if ((getStartMethod = ReconnectServiceGrpc.getStartMethod) == null) {
      super(channel, callOptions);
     */
        @java.lang.Override
    /**

    default void start(io.grpc.testing.integration.Messages.ReconnectParams request,
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
      synchronized (ReconnectServiceGrpc.class) {
    io.grpc.stub.AbstractStub.StubFactory<ReconnectServiceBlockingStub> factory =
      super(channel, callOptions);
    private final int methodId;
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.EmptyProtos.Empty> start(

   */
    protected ReconnectServiceBlockingStub build(

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   */
      return ReconnectServiceGrpc.bindService(this);
        .build();
    }
  }
    return ReconnectServiceBlockingStub.newStub(factory, channel);
      io.grpc.testing.integration.Messages.ReconnectInfo> getStopMethod;
    }
   * A stub to allow clients to do ListenableFuture-style rpc calls to service ReconnectService.
    }
    io.grpc.stub.AbstractStub.StubFactory<ReconnectServiceFutureStub> factory =
          ReconnectServiceGrpc.getStartMethod = getStartMethod =
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
    }
   * <pre>
package io.grpc.testing.integration;
     */
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
    }

  public static ReconnectServiceFutureStub newFutureStub(
      return new ReconnectServiceBlockingV2Stub(channel, callOptions);
        }

        @java.lang.Override

    }
              .build();
  private ReconnectServiceGrpc() {}
    @java.lang.SuppressWarnings("unchecked")
 * </pre>
      super(channel, callOptions);
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
  public static abstract class ReconnectServiceImplBase
          getChannel().newCall(getStopMethod(), getCallOptions()), request);
        public ReconnectServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   * <pre>
    private ReconnectServiceBlockingStub(
            new MethodHandlers<


      super(channel, callOptions);
        result = serviceDescriptor;
          serviceImpl.stop((io.grpc.testing.integration.EmptyProtos.Empty) request,
    private ReconnectServiceFutureStub(
      return new ReconnectServiceFutureStub(channel, callOptions);
          getChannel(), getStartMethod(), getCallOptions(), request);
    }
     */

      };
    return ReconnectServiceStub.newStub(factory, channel);
    return ReconnectServiceFutureStub.newStub(factory, channel);
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    @java.lang.Override
     */
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          serviceImpl.start((io.grpc.testing.integration.Messages.ReconnectParams) request,
      io.grpc.stub.ClientCalls.asyncUnaryCall(
    private ReconnectServiceStub(
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
          getChannel(), getStartMethod(), getCallOptions(), request);
        @java.lang.Override
          getChannel(), getStopMethod(), getCallOptions(), request);
      responseType = io.grpc.testing.integration.EmptyProtos.Empty.class,

  public static final class ReconnectServiceStub
    protected ReconnectServiceFutureStub build(

                  io.grpc.testing.integration.Messages.ReconnectInfo.getDefaultInstance()))
      requestType = io.grpc.testing.integration.Messages.ReconnectParams.class,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
        public ReconnectServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  public static ReconnectServiceStub newStub(io.grpc.Channel channel) {
   * A service used to control reconnect server.

              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty>) responseObserver);
    return result;
  }
      return io.grpc.stub.ClientCalls.futureUnaryCall(
  public interface AsyncService {
 */
    }
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStopMethod(), responseObserver);
          break;

      };
    if (result == null) {

    public io.grpc.testing.integration.EmptyProtos.Empty start(io.grpc.testing.integration.Messages.ReconnectParams request) {
    io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.Messages.ReconnectInfo> getStopMethod;
   * </pre>
   * A service used to control reconnect server.
   */
