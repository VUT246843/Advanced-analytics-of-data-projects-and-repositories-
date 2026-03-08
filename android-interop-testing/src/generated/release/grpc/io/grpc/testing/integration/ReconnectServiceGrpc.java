    return result;

   * A service used to control reconnect server.
      switch (methodId) {
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
          getChannel().newCall(getStopMethod(), getCallOptions()), request);
      new io.grpc.stub.AbstractStub.StubFactory<ReconnectServiceStub>() {
    }
     */
              .build();
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStopMethod(), responseObserver);
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
    }

    /**

    io.grpc.stub.AbstractStub.StubFactory<ReconnectServiceFutureStub> factory =
        default:
        if (result == null) {
      super(channel, callOptions);
      }
      io.grpc.Channel channel) {
          return new ReconnectServiceStub(channel, callOptions);
   * A service used to control reconnect server.
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
  private static final class MethodHandlers<Req, Resp> implements
      super(channel, callOptions);
    @java.lang.Override

   * Base class for the server implementation of the service ReconnectService.
    @java.lang.SuppressWarnings("unchecked")
    }
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
    }
    /**
  }
      return new ReconnectServiceStub(channel, callOptions);
package io.grpc.testing.integration;
    }
    }

              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Start"))
    io.grpc.stub.AbstractStub.StubFactory<ReconnectServiceBlockingStub> factory =
    return ReconnectServiceFutureStub.newStub(factory, channel);
     */

      this.methodId = methodId;
  public static final java.lang.String SERVICE_NAME = "grpc.testing.ReconnectService";
public final class ReconnectServiceGrpc {
      };
              io.grpc.testing.integration.EmptyProtos.Empty>(
  public static final class ReconnectServiceBlockingStub
   * A stub to allow clients to do ListenableFuture-style rpc calls to service ReconnectService.
        io.grpc.stub.StreamObserver<Resp> responseObserver) {

    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.EmptyProtos.Empty> start(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          getChannel(), getStopMethod(), getCallOptions(), request);

          serviceImpl.stop((io.grpc.testing.integration.EmptyProtos.Empty) request,
    public io.grpc.testing.integration.EmptyProtos.Empty start(io.grpc.testing.integration.Messages.ReconnectParams request) throws io.grpc.StatusException {
      fullMethodName = SERVICE_NAME + '/' + "Stop",
  }
        @java.lang.Override
   * <pre>
    if ((getStartMethod = ReconnectServiceGrpc.getStartMethod) == null) {
   * <pre>
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Stop"))
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.ReconnectInfo> responseObserver) {
    public io.grpc.testing.integration.Messages.ReconnectInfo stop(io.grpc.testing.integration.EmptyProtos.Empty request) throws io.grpc.StatusException {
  }
      extends io.grpc.stub.AbstractBlockingStub<ReconnectServiceBlockingStub> {
        @java.lang.Override
   * </pre>

    /**
                service, METHODID_STOP)))
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
  public static final class ReconnectServiceStub
 * <pre>
  public static final class ReconnectServiceFutureStub
   */
      extends io.grpc.stub.AbstractAsyncStub<ReconnectServiceStub> {
          getStartMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
    io.grpc.stub.AbstractStub.StubFactory<ReconnectServiceBlockingV2Stub> factory =
      io.grpc.testing.integration.Messages.ReconnectInfo> getStopMethod() {
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.ReconnectParams,
}
  /**
      };
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    @java.lang.Override
   * <pre>
  public static ReconnectServiceFutureStub newFutureStub(
    }
    public void stop(io.grpc.testing.integration.EmptyProtos.Empty request,

  }
  @io.grpc.stub.annotations.RpcMethod(
        .addMethod(

                  io.grpc.testing.integration.Messages.ReconnectParams.getDefaultInstance()))
  /**
  }
  /**
              io.grpc.testing.integration.EmptyProtos.Empty,

      io.grpc.testing.integration.EmptyProtos.Empty> getStartMethod() {
  }
          return new ReconnectServiceBlockingStub(channel, callOptions);

  public static ReconnectServiceStub newStub(io.grpc.Channel channel) {
    }
    @java.lang.Override
    }
      synchronized (ReconnectServiceGrpc.class) {
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
      io.grpc.Channel channel) {
    protected ReconnectServiceBlockingStub build(
  public static ReconnectServiceBlockingStub newBlockingStub(
   * </pre>
      };
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Messages.ReconnectParams, io.grpc.testing.integration.EmptyProtos.Empty>newBuilder()
      responseType = io.grpc.testing.integration.Messages.ReconnectInfo.class,
    default void stop(io.grpc.testing.integration.EmptyProtos.Empty request,
    private ReconnectServiceFutureStub(

        case METHODID_START:

    private final AsyncService serviceImpl;
    io.grpc.stub.AbstractStub.StubFactory<ReconnectServiceStub> factory =
  }
      extends io.grpc.stub.AbstractFutureStub<ReconnectServiceFutureStub> {
        public ReconnectServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          break;
      return io.grpc.stub.ClientCalls.futureUnaryCall(

   */
  }
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
    return ReconnectServiceBlockingV2Stub.newStub(factory, channel);
 * </pre>

          return new ReconnectServiceBlockingV2Stub(channel, callOptions);
        io.grpc.testing.integration.Messages.ReconnectParams request) {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

    return ReconnectServiceStub.newStub(factory, channel);
  public static ReconnectServiceBlockingV2Stub newBlockingV2Stub(
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
      };
              io.grpc.testing.integration.Messages.ReconnectParams,

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      io.grpc.Channel channel) {
    protected ReconnectServiceFutureStub build(
        }
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        @java.lang.Override
      super(channel, callOptions);
        case METHODID_STOP:
    @java.lang.Override
/**
  }
  public static final class ReconnectServiceBlockingV2Stub
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
      return ReconnectServiceGrpc.bindService(this);
      new io.grpc.stub.AbstractStub.StubFactory<ReconnectServiceBlockingV2Stub>() {
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
  /**
    io.grpc.ServiceDescriptor result = serviceDescriptor;

      }
  @io.grpc.stub.annotations.RpcMethod(
          ReconnectServiceGrpc.getStartMethod = getStartMethod =
   * A stub to allow clients to do asynchronous rpc calls to service ReconnectService.

              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty>) responseObserver);
      new io.grpc.stub.AbstractStub.StubFactory<ReconnectServiceFutureStub>() {
     */
      this.serviceImpl = serviceImpl;
    public void start(io.grpc.testing.integration.Messages.ReconnectParams request,
    }
          getChannel(), getStartMethod(), getCallOptions(), request);
    private ReconnectServiceStub(
    /**
    }

      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    }

  }

          serviceImpl.start((io.grpc.testing.integration.Messages.ReconnectParams) request,
      requestType = io.grpc.testing.integration.EmptyProtos.Empty.class,
        result = serviceDescriptor;
      fullMethodName = SERVICE_NAME + '/' + "Start",
          return new ReconnectServiceFutureStub(channel, callOptions);
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
    @java.lang.SuppressWarnings("unchecked")
   * </pre>
    public io.grpc.testing.integration.EmptyProtos.Empty start(io.grpc.testing.integration.Messages.ReconnectParams request) {
      }
     */
  private static final int METHODID_START = 0;
   * </pre>
  }
   * A service used to control reconnect server.

      return new ReconnectServiceFutureStub(channel, callOptions);
   * Creates a new async stub that supports all call types for the service
      responseType = io.grpc.testing.integration.EmptyProtos.Empty.class,

          getChannel(), getStartMethod(), getCallOptions(), request);
        }
                service, METHODID_START)))
            new MethodHandlers<
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        .build();
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      }
    /**
    protected ReconnectServiceBlockingV2Stub build(

              io.grpc.testing.integration.Messages.ReconnectInfo>(
      new io.grpc.stub.AbstractStub.StubFactory<ReconnectServiceBlockingStub>() {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    }
   */
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.Messages.ReconnectInfo> stop(
    return ReconnectServiceBlockingStub.newStub(factory, channel);
    MethodHandlers(AsyncService serviceImpl, int methodId) {

   */
import static io.grpc.MethodDescriptor.generateFullMethodName;
        }
    private final int methodId;
              .build();
      synchronized (ReconnectServiceGrpc.class) {
            new MethodHandlers<
   * A stub to allow clients to do limited synchronous rpc calls to service ReconnectService.
@io.grpc.stub.annotations.GrpcGenerated
  }
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.Messages.ReconnectInfo> getStopMethod;
    public io.grpc.testing.integration.Messages.ReconnectInfo stop(io.grpc.testing.integration.EmptyProtos.Empty request) {
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
      }
   */
    }
    @java.lang.Override
    }

              .addMethod(getStartMethod())
          ReconnectServiceGrpc.getStopMethod = getStopMethod =
   */
 */
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.ReconnectParams,
   * <pre>
          getChannel().newCall(getStartMethod(), getCallOptions()), request, responseObserver);
      switch (methodId) {
    }
          getChannel().newCall(getStartMethod(), getCallOptions()), request);
      io.grpc.testing.integration.EmptyProtos.Empty> getStartMethod;
  // Static method descriptors that strictly reflect the proto.
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
    }
      io.grpc.stub.ClientCalls.asyncUnaryCall(
 * A service used to control reconnect server.
    private ReconnectServiceBlockingV2Stub(
   * </pre>
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,

    public io.grpc.stub.StreamObserver<Req> invoke(
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
  private static final int METHODID_STOP = 1;
   * <pre>
          getChannel().newCall(getStopMethod(), getCallOptions()), request, responseObserver);
    return getStopMethod;

  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
          getStopMethod(),
    /**


      implements io.grpc.BindableService, AsyncService {
        default:
    /**
          io.grpc.stub.ServerCalls.asyncUnaryCall(

        public ReconnectServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      extends io.grpc.stub.AbstractBlockingStub<ReconnectServiceBlockingV2Stub> {
        }
     */
        @java.lang.Override
   * A service used to control reconnect server.
   * <pre>
    }
  public interface AsyncService {
          throw new AssertionError();
        public ReconnectServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   * A stub to allow clients to do synchronous rpc calls to service ReconnectService.
  /**
    default void start(io.grpc.testing.integration.Messages.ReconnectParams request,
    }
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    }
          throw new AssertionError();
   * Creates a new blocking-style stub that supports all types of calls on the service
                  io.grpc.testing.integration.Messages.ReconnectInfo.getDefaultInstance()))
    }
     */
   * </pre>
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.ReconnectInfo> responseObserver) {
        io.grpc.testing.integration.EmptyProtos.Empty request) {
    }
      io.grpc.stub.ClientCalls.asyncUnaryCall(
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
              .setSampledToLocalTracing(true)
              .addMethod(getStopMethod())

     */
    }
        }
    /**
  /**
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.ReconnectInfo>) responseObserver);
        }
   * A service used to control reconnect server.
      super(channel, callOptions);
              .setSampledToLocalTracing(true)

        }
      requestType = io.grpc.testing.integration.Messages.ReconnectParams.class,
   * A service used to control reconnect server.
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
      synchronized (ReconnectServiceGrpc.class) {
   */
    private ReconnectServiceBlockingStub(
     */
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)

          break;
      io.grpc.testing.integration.Messages.ReconnectInfo> getStopMethod;
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.Messages.ReconnectInfo>newBuilder()
    }
          getChannel(), getStopMethod(), getCallOptions(), request);
      return io.grpc.stub.ClientCalls.futureUnaryCall(

  /**
    /**
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  /**
    protected ReconnectServiceStub build(
    /**
   */
  }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.ReconnectParams, io.grpc.testing.integration.EmptyProtos.Empty> getStartMethod;
  /**

  public static abstract class ReconnectServiceImplBase
        public ReconnectServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  /**
    return getStartMethod;

  }
    if ((getStopMethod = ReconnectServiceGrpc.getStopMethod) == null) {
              .build();
   */
      return new ReconnectServiceBlockingStub(channel, callOptions);
    @java.lang.Override
  }
     */
    }
        if ((getStopMethod = ReconnectServiceGrpc.getStopMethod) == null) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStartMethod(), responseObserver);
        .addMethod(
      return new ReconnectServiceBlockingV2Stub(channel, callOptions);
   */
  private ReconnectServiceGrpc() {}
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
     */
        if ((getStartMethod = ReconnectServiceGrpc.getStartMethod) == null) {
    if (result == null) {
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
