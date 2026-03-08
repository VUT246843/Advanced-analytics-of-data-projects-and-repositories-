          throw new AssertionError();
    if ((getGetClientStatsMethod = LoadBalancerStatsServiceGrpc.getGetClientStatsMethod) == null) {
    @java.lang.SuppressWarnings("unchecked")

      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
        io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest request) {


              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse>) responseObserver);
      synchronized (LoadBalancerStatsServiceGrpc.class) {
     * <pre>
                  io.grpc.testing.integration.Messages.LoadBalancerStatsResponse.getDefaultInstance()))
     * </pre>

      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetClientAccumulatedStatsMethod(), responseObserver);
     */
        io.grpc.testing.integration.Messages.LoadBalancerStatsRequest request) {
    }
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
   */


      };
     * <pre>
   * A stub to allow clients to do limited synchronous rpc calls to service LoadBalancerStatsService.
    /**
      }
    }
    io.grpc.stub.AbstractStub.StubFactory<LoadBalancerStatsServiceBlockingV2Stub> factory =
     * Gets the backend distribution for RPCs sent by a test client.

        @java.lang.Override
    }
        @java.lang.Override
     */
              .build();
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest,
   */
  /**
  @io.grpc.stub.annotations.RpcMethod(
/**
              io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse>(
     * <pre>
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
  private static final class MethodHandlers<Req, Resp> implements
        if ((getGetClientAccumulatedStatsMethod = LoadBalancerStatsServiceGrpc.getGetClientAccumulatedStatsMethod) == null) {
    if ((getGetClientAccumulatedStatsMethod = LoadBalancerStatsServiceGrpc.getGetClientAccumulatedStatsMethod) == null) {
    }

              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
      extends io.grpc.stub.AbstractFutureStub<LoadBalancerStatsServiceFutureStub> {
              .setSampledToLocalTracing(true)
              .addMethod(getGetClientStatsMethod())

      return new LoadBalancerStatsServiceBlockingV2Stub(channel, callOptions);
      fullMethodName = SERVICE_NAME + '/' + "GetClientStats",
  }
  /**
   * A service used to obtain stats for verifying LB behavior.
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
  /**
   * A service used to obtain stats for verifying LB behavior.
        if (result == null) {
    }
   * Base class for the server implementation of the service LoadBalancerStatsService.
          getChannel().newCall(getGetClientAccumulatedStatsMethod(), getCallOptions()), request, responseObserver);
              io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest,
  public static final java.lang.String SERVICE_NAME = "grpc.testing.LoadBalancerStatsService";
  public static abstract class LoadBalancerStatsServiceImplBase
    /**

   */
   * <pre>
          getChannel(), getGetClientAccumulatedStatsMethod(), getCallOptions(), request);
     * Gets the backend distribution for RPCs sent by a test client.
   * </pre>
      extends io.grpc.stub.AbstractBlockingStub<LoadBalancerStatsServiceBlockingStub> {

  // Static method descriptors that strictly reflect the proto.
   */
     * </pre>
   * A stub to allow clients to do synchronous rpc calls to service LoadBalancerStatsService.
        @java.lang.Override
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
   * </pre>
     * <pre>
      return io.grpc.stub.ClientCalls.futureUnaryCall(

              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest,
    private LoadBalancerStatsServiceStub(
      requestType = io.grpc.testing.integration.Messages.LoadBalancerStatsRequest.class,
      };
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      };
          LoadBalancerStatsServiceGrpc.getGetClientAccumulatedStatsMethod = getGetClientAccumulatedStatsMethod =
          throw new AssertionError();
        }
    private final int methodId;
     * Gets the accumulated stats for RPCs sent by a test client.
    @java.lang.Override
   * <pre>
   */
  public static LoadBalancerStatsServiceBlockingStub newBlockingStub(
    /**
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.LoadBalancerStatsRequest,
      return LoadBalancerStatsServiceGrpc.bindService(this);
          io.grpc.stub.ServerCalls.asyncUnaryCall(
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetClientAccumulatedStats"))

              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest, io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse>newBuilder()
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
      io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse> getGetClientAccumulatedStatsMethod() {
      new io.grpc.stub.AbstractStub.StubFactory<LoadBalancerStatsServiceBlockingV2Stub>() {
   * A stub to allow clients to do ListenableFuture-style rpc calls to service LoadBalancerStatsService.
     */

              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Messages.LoadBalancerStatsRequest, io.grpc.testing.integration.Messages.LoadBalancerStatsResponse>newBuilder()
  /**
     * </pre>
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      extends io.grpc.stub.AbstractAsyncStub<LoadBalancerStatsServiceStub> {
@io.grpc.stub.annotations.GrpcGenerated
        result = serviceDescriptor;
     * Gets the accumulated stats for RPCs sent by a test client.

              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest, io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse> getGetClientAccumulatedStatsMethod;
     * Gets the backend distribution for RPCs sent by a test client.
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetClientStatsMethod(), responseObserver);
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
        @java.lang.Override

  }
        case METHODID_GET_CLIENT_STATS:
        }
  /**
   * <pre>
      io.grpc.stub.ClientCalls.asyncUnaryCall(
              io.grpc.testing.integration.Messages.LoadBalancerStatsRequest,
    }
                service, METHODID_GET_CLIENT_ACCUMULATED_STATS)))
   * Creates a new async stub that supports all call types for the service
      return io.grpc.stub.ClientCalls.futureUnaryCall(
     * </pre>
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    /**

      responseType = io.grpc.testing.integration.Messages.LoadBalancerStatsResponse.class,
  }
    MethodHandlers(AsyncService serviceImpl, int methodId) {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    public io.grpc.testing.integration.Messages.LoadBalancerStatsResponse getClientStats(io.grpc.testing.integration.Messages.LoadBalancerStatsRequest request) {
   * A service used to obtain stats for verifying LB behavior.
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * <pre>
     */
      io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse> getGetClientAccumulatedStatsMethod;
    if (result == null) {
   * Creates a new blocking-style stub that supports all types of calls on the service
   * <pre>
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
   * A service used to obtain stats for verifying LB behavior.
      switch (methodId) {
  }
      io.grpc.Channel channel) {
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
              .setSampledToLocalTracing(true)
  public static LoadBalancerStatsServiceBlockingV2Stub newBlockingV2Stub(
          getChannel().newCall(getGetClientAccumulatedStatsMethod(), getCallOptions()), request);
 * <pre>
    public io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse getClientAccumulatedStats(io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest request) {
          io.grpc.stub.ServerCalls.asyncUnaryCall(
   * </pre>
     * </pre>
        .addMethod(

  }
  /**
  }
    return LoadBalancerStatsServiceStub.newStub(factory, channel);
    public void getClientAccumulatedStats(io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest request,

  }
     * </pre>
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
    }
    }
          getChannel().newCall(getGetClientStatsMethod(), getCallOptions()), request);
     * Gets the accumulated stats for RPCs sent by a test client.
  @io.grpc.stub.annotations.RpcMethod(
          serviceImpl.getClientStats((io.grpc.testing.integration.Messages.LoadBalancerStatsRequest) request,
    io.grpc.stub.AbstractStub.StubFactory<LoadBalancerStatsServiceStub> factory =
    }
      return new LoadBalancerStatsServiceBlockingStub(channel, callOptions);
              .build();
        if ((getGetClientStatsMethod = LoadBalancerStatsServiceGrpc.getGetClientStatsMethod) == null) {
                service, METHODID_GET_CLIENT_STATS)))
     * <pre>
    io.grpc.stub.AbstractStub.StubFactory<LoadBalancerStatsServiceBlockingStub> factory =

    }
      implements io.grpc.BindableService, AsyncService {
        public LoadBalancerStatsServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

          getChannel(), getGetClientStatsMethod(), getCallOptions(), request);
   * <pre>

  }
        public LoadBalancerStatsServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    }
    /**
      new io.grpc.stub.AbstractStub.StubFactory<LoadBalancerStatsServiceFutureStub>() {
  public static final class LoadBalancerStatsServiceBlockingV2Stub
  }
          break;
          return new LoadBalancerStatsServiceBlockingV2Stub(channel, callOptions);
          getGetClientStatsMethod(),
    @java.lang.Override
      }
      io.grpc.testing.integration.Messages.LoadBalancerStatsResponse> getGetClientStatsMethod() {
            new MethodHandlers<
    protected LoadBalancerStatsServiceFutureStub build(
    }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  public static final class LoadBalancerStatsServiceStub

     * <pre>
    }
    }
      io.grpc.testing.integration.Messages.LoadBalancerStatsResponse> getGetClientStatsMethod;
     * <pre>
      super(channel, callOptions);
  private static final int METHODID_GET_CLIENT_ACCUMULATED_STATS = 1;
    }
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      return new LoadBalancerStatsServiceFutureStub(channel, callOptions);
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
        .addMethod(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse> responseObserver) {
          getChannel(), getGetClientAccumulatedStatsMethod(), getCallOptions(), request);
              .build();
        default:

  public static LoadBalancerStatsServiceFutureStub newFutureStub(
        default:
     * </pre>
    }
  }
    private LoadBalancerStatsServiceFutureStub(
    }
package io.grpc.testing.integration;
    }
   */
          serviceImpl.getClientAccumulatedStats((io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest) request,

     */
    default void getClientAccumulatedStats(io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest request,
    /**
    @java.lang.Override
    /**
     * Gets the accumulated stats for RPCs sent by a test client.
    /**
        }
        }
          getChannel().newCall(getGetClientStatsMethod(), getCallOptions()), request, responseObserver);
    }
              io.grpc.testing.integration.Messages.LoadBalancerStatsResponse>(
          LoadBalancerStatsServiceGrpc.getGetClientStatsMethod = getGetClientStatsMethod =
    return getGetClientStatsMethod;
  /**
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      synchronized (LoadBalancerStatsServiceGrpc.class) {

   */
      this.serviceImpl = serviceImpl;
        }
  /**
     * Gets the backend distribution for RPCs sent by a test client.
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
        .build();
      }
    @java.lang.Override
      super(channel, callOptions);

    }
    protected LoadBalancerStatsServiceBlockingV2Stub build(
    @java.lang.SuppressWarnings("unchecked")
          return new LoadBalancerStatsServiceBlockingStub(channel, callOptions);
  /**
    @java.lang.Override
    return getGetClientAccumulatedStatsMethod;
     * <pre>
import static io.grpc.MethodDescriptor.generateFullMethodName;
      fullMethodName = SERVICE_NAME + '/' + "GetClientAccumulatedStats",
      io.grpc.Channel channel) {
      }
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
    private final AsyncService serviceImpl;
     */
            new MethodHandlers<

      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetClientStats"))
  }
    @java.lang.Override
  /**
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse> getClientAccumulatedStats(
   */
     */
      switch (methodId) {
    private LoadBalancerStatsServiceBlockingV2Stub(
    /**
      super(channel, callOptions);

   * </pre>
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.Messages.LoadBalancerStatsResponse> getClientStats(

      requestType = io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest.class,
          return new LoadBalancerStatsServiceStub(channel, callOptions);
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.LoadBalancerStatsResponse>) responseObserver);
      super(channel, callOptions);
                  io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest.getDefaultInstance()))
      new io.grpc.stub.AbstractStub.StubFactory<LoadBalancerStatsServiceBlockingStub>() {
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.LoadBalancerStatsResponse> responseObserver) {
      };
    }
                  io.grpc.testing.integration.Messages.LoadBalancerStatsRequest.getDefaultInstance()))
    return LoadBalancerStatsServiceBlockingStub.newStub(factory, channel);
      responseType = io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse.class,
          getChannel(), getGetClientStatsMethod(), getCallOptions(), request);
        }
  public static final class LoadBalancerStatsServiceBlockingStub
    /**
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    return LoadBalancerStatsServiceFutureStub.newStub(factory, channel);
      io.grpc.Channel channel) {
     * </pre>
  public static LoadBalancerStatsServiceStub newStub(io.grpc.Channel channel) {
  public interface AsyncService {
          return new LoadBalancerStatsServiceFutureStub(channel, callOptions);
    }
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse> responseObserver) {
      return new LoadBalancerStatsServiceStub(channel, callOptions);
   */
    public void getClientStats(io.grpc.testing.integration.Messages.LoadBalancerStatsRequest request,

      new io.grpc.stub.AbstractStub.StubFactory<LoadBalancerStatsServiceStub>() {
     * </pre>
  }
    private LoadBalancerStatsServiceBlockingStub(
    default void getClientStats(io.grpc.testing.integration.Messages.LoadBalancerStatsRequest request,


              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
 */
      }

      synchronized (LoadBalancerStatsServiceGrpc.class) {
     */
 * A service used to obtain stats for verifying LB behavior.
     * Gets the backend distribution for RPCs sent by a test client.

   * A stub to allow clients to do asynchronous rpc calls to service LoadBalancerStatsService.
    }

              .addMethod(getGetClientAccumulatedStatsMethod())
     * Gets the accumulated stats for RPCs sent by a test client.
      io.grpc.stub.ClientCalls.asyncUnaryCall(
  private static final int METHODID_GET_CLIENT_STATS = 0;
     */
        public LoadBalancerStatsServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    return LoadBalancerStatsServiceBlockingV2Stub.newStub(factory, channel);
        }
          getGetClientAccumulatedStatsMethod(),
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
        case METHODID_GET_CLIENT_ACCUMULATED_STATS:
     * <pre>
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    io.grpc.stub.AbstractStub.StubFactory<LoadBalancerStatsServiceFutureStub> factory =
      this.methodId = methodId;
  public static final class LoadBalancerStatsServiceFutureStub
     */

    protected LoadBalancerStatsServiceStub build(
    return result;
  }
                  io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse.getDefaultInstance()))
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.LoadBalancerStatsResponse> responseObserver) {

    public io.grpc.testing.integration.Messages.LoadBalancerStatsResponse getClientStats(io.grpc.testing.integration.Messages.LoadBalancerStatsRequest request) throws io.grpc.StatusException {
   * </pre>
  private LoadBalancerStatsServiceGrpc() {}
   */
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.LoadBalancerStatsRequest, io.grpc.testing.integration.Messages.LoadBalancerStatsResponse> getGetClientStatsMethod;
      extends io.grpc.stub.AbstractBlockingStub<LoadBalancerStatsServiceBlockingV2Stub> {
public final class LoadBalancerStatsServiceGrpc {
 * </pre>
     * </pre>
  }
   * A service used to obtain stats for verifying LB behavior.
    protected LoadBalancerStatsServiceBlockingStub build(
   * A service used to obtain stats for verifying LB behavior.
}

   * <pre>
    }
   * </pre>
    }
          break;
        public LoadBalancerStatsServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    public io.grpc.stub.StreamObserver<Req> invoke(
  }
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.LoadBalancerStatsRequest,

    public io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse getClientAccumulatedStats(io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest request) throws io.grpc.StatusException {
