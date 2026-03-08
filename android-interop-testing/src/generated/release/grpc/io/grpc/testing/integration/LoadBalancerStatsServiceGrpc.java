  /**
     * Gets the accumulated stats for RPCs sent by a test client.
    return LoadBalancerStatsServiceStub.newStub(factory, channel);
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
    /**
     * <pre>
   * A stub to allow clients to do synchronous rpc calls to service LoadBalancerStatsService.
              .build();
      return new LoadBalancerStatsServiceBlockingStub(channel, callOptions);
     * </pre>

    io.grpc.stub.AbstractStub.StubFactory<LoadBalancerStatsServiceStub> factory =
  }
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  /**
    public io.grpc.testing.integration.Messages.LoadBalancerStatsResponse getClientStats(io.grpc.testing.integration.Messages.LoadBalancerStatsRequest request) throws io.grpc.StatusException {
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
    }

   * <pre>
     * <pre>
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
      };
  }
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
  }

     * Gets the backend distribution for RPCs sent by a test client.
    }
        if ((getGetClientStatsMethod = LoadBalancerStatsServiceGrpc.getGetClientStatsMethod) == null) {
     * <pre>
              .build();
        }
      io.grpc.stub.ClientCalls.asyncUnaryCall(
   */
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  public static final class LoadBalancerStatsServiceStub
          getChannel(), getGetClientStatsMethod(), getCallOptions(), request);
   */
  /**
  }
    io.grpc.stub.AbstractStub.StubFactory<LoadBalancerStatsServiceBlockingStub> factory =
   * A service used to obtain stats for verifying LB behavior.
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse> responseObserver) {
    /**
     * <pre>
     */
    }

        public LoadBalancerStatsServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          io.grpc.stub.ServerCalls.asyncUnaryCall(
     * <pre>
      new io.grpc.stub.AbstractStub.StubFactory<LoadBalancerStatsServiceStub>() {

  // Static method descriptors that strictly reflect the proto.
        io.grpc.testing.integration.Messages.LoadBalancerStatsRequest request) {
        default:
  }
                service, METHODID_GET_CLIENT_STATS)))
   * </pre>
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Messages.LoadBalancerStatsRequest, io.grpc.testing.integration.Messages.LoadBalancerStatsResponse>newBuilder()

  public static final class LoadBalancerStatsServiceFutureStub
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.LoadBalancerStatsResponse> responseObserver) {
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
   * <pre>
    }

      synchronized (LoadBalancerStatsServiceGrpc.class) {
    }
    }
    }

    }
      super(channel, callOptions);


    MethodHandlers(AsyncService serviceImpl, int methodId) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
    private LoadBalancerStatsServiceBlockingV2Stub(
     */
      new io.grpc.stub.AbstractStub.StubFactory<LoadBalancerStatsServiceBlockingV2Stub>() {
   * A service used to obtain stats for verifying LB behavior.

          getChannel().newCall(getGetClientStatsMethod(), getCallOptions()), request, responseObserver);
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse> getClientAccumulatedStats(
          break;
        .addMethod(
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.LoadBalancerStatsResponse> responseObserver) {
    }

     * </pre>

  public static final java.lang.String SERVICE_NAME = "grpc.testing.LoadBalancerStatsService";
     */
      this.serviceImpl = serviceImpl;
     */
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    if ((getGetClientAccumulatedStatsMethod = LoadBalancerStatsServiceGrpc.getGetClientAccumulatedStatsMethod) == null) {
  public static final class LoadBalancerStatsServiceBlockingStub
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      super(channel, callOptions);
                  io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest.getDefaultInstance()))
     * <pre>
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
    protected LoadBalancerStatsServiceFutureStub build(
          getChannel(), getGetClientStatsMethod(), getCallOptions(), request);
     * </pre>
    private final int methodId;

          serviceImpl.getClientAccumulatedStats((io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest) request,
      extends io.grpc.stub.AbstractBlockingStub<LoadBalancerStatsServiceBlockingStub> {
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
          getGetClientStatsMethod(),
    }
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.Messages.LoadBalancerStatsResponse> getClientStats(
   * </pre>
        @java.lang.Override
      }
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetClientAccumulatedStatsMethod(), responseObserver);
      super(channel, callOptions);

        default:
     * <pre>
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
    io.grpc.stub.AbstractStub.StubFactory<LoadBalancerStatsServiceFutureStub> factory =
  }
        }
      extends io.grpc.stub.AbstractBlockingStub<LoadBalancerStatsServiceBlockingV2Stub> {
    public void getClientStats(io.grpc.testing.integration.Messages.LoadBalancerStatsRequest request,
        if (result == null) {

      responseType = io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse.class,
    }
      }
  }


            new MethodHandlers<
     * Gets the backend distribution for RPCs sent by a test client.
    /**
     * </pre>
              .setSampledToLocalTracing(true)
  @io.grpc.stub.annotations.RpcMethod(
    private LoadBalancerStatsServiceBlockingStub(

  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest,
    }

              .addMethod(getGetClientStatsMethod())
          throw new AssertionError();
          getChannel(), getGetClientAccumulatedStatsMethod(), getCallOptions(), request);
    private LoadBalancerStatsServiceStub(
    @java.lang.SuppressWarnings("unchecked")
   */
    protected LoadBalancerStatsServiceBlockingStub build(
     * </pre>
      switch (methodId) {
  @io.grpc.stub.annotations.RpcMethod(

        result = serviceDescriptor;
   */
   * <pre>
   */
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.LoadBalancerStatsRequest,
    }
  private static final int METHODID_GET_CLIENT_STATS = 0;
import static io.grpc.MethodDescriptor.generateFullMethodName;
    protected LoadBalancerStatsServiceBlockingV2Stub build(
   * Creates a new blocking-style stub that supports all types of calls on the service
   * A service used to obtain stats for verifying LB behavior.
   * A stub to allow clients to do asynchronous rpc calls to service LoadBalancerStatsService.
      extends io.grpc.stub.AbstractAsyncStub<LoadBalancerStatsServiceStub> {
  /**
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.LoadBalancerStatsRequest,
package io.grpc.testing.integration;
      return new LoadBalancerStatsServiceBlockingV2Stub(channel, callOptions);
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
  public static LoadBalancerStatsServiceStub newStub(io.grpc.Channel channel) {
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse> responseObserver) {
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
        case METHODID_GET_CLIENT_ACCUMULATED_STATS:
      io.grpc.testing.integration.Messages.LoadBalancerStatsResponse> getGetClientStatsMethod() {
public final class LoadBalancerStatsServiceGrpc {
              io.grpc.testing.integration.Messages.LoadBalancerStatsRequest,

   * A stub to allow clients to do ListenableFuture-style rpc calls to service LoadBalancerStatsService.
   * Creates a new async stub that supports all call types for the service
   * <pre>
    /**
          return new LoadBalancerStatsServiceBlockingV2Stub(channel, callOptions);
    return LoadBalancerStatsServiceBlockingStub.newStub(factory, channel);
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest,
     */

        public LoadBalancerStatsServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetClientAccumulatedStats"))
   * A service used to obtain stats for verifying LB behavior.
      io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse> getGetClientAccumulatedStatsMethod;
  private LoadBalancerStatsServiceGrpc() {}
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
      };
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
   * </pre>
   * Base class for the server implementation of the service LoadBalancerStatsService.
   */
    @java.lang.Override
 */
      fullMethodName = SERVICE_NAME + '/' + "GetClientStats",
  }
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
          return new LoadBalancerStatsServiceStub(channel, callOptions);
    if (result == null) {
  public static LoadBalancerStatsServiceBlockingV2Stub newBlockingV2Stub(
   * A service used to obtain stats for verifying LB behavior.
      extends io.grpc.stub.AbstractFutureStub<LoadBalancerStatsServiceFutureStub> {
   * A service used to obtain stats for verifying LB behavior.

    @java.lang.SuppressWarnings("unchecked")

    public io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse getClientAccumulatedStats(io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest request) throws io.grpc.StatusException {
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    if ((getGetClientStatsMethod = LoadBalancerStatsServiceGrpc.getGetClientStatsMethod) == null) {
    private final AsyncService serviceImpl;
  }
          serviceImpl.getClientStats((io.grpc.testing.integration.Messages.LoadBalancerStatsRequest) request,
      }
            new MethodHandlers<
     */
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
   */
        case METHODID_GET_CLIENT_STATS:
    return getGetClientAccumulatedStatsMethod;
     * Gets the backend distribution for RPCs sent by a test client.
  /**
    }
        @java.lang.Override
 * A service used to obtain stats for verifying LB behavior.
    public io.grpc.testing.integration.Messages.LoadBalancerStatsResponse getClientStats(io.grpc.testing.integration.Messages.LoadBalancerStatsRequest request) {
              io.grpc.testing.integration.Messages.LoadBalancerStatsResponse>(
      io.grpc.Channel channel) {
      fullMethodName = SERVICE_NAME + '/' + "GetClientAccumulatedStats",
    }

    }
      }
  /**
        .addMethod(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      new io.grpc.stub.AbstractStub.StubFactory<LoadBalancerStatsServiceBlockingStub>() {
      io.grpc.Channel channel) {
      return LoadBalancerStatsServiceGrpc.bindService(this);
  /**
        }
     * </pre>
        }
          break;
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetClientStats"))

     * </pre>
     * <pre>
    return LoadBalancerStatsServiceBlockingV2Stub.newStub(factory, channel);

      switch (methodId) {
   * A stub to allow clients to do limited synchronous rpc calls to service LoadBalancerStatsService.
        @java.lang.Override
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
    io.grpc.stub.AbstractStub.StubFactory<LoadBalancerStatsServiceBlockingV2Stub> factory =
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest, io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse> getGetClientAccumulatedStatsMethod;
     */
    }
      return io.grpc.stub.ClientCalls.futureUnaryCall(
/**
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
 * </pre>
    public io.grpc.stub.StreamObserver<Req> invoke(
    /**
    default void getClientAccumulatedStats(io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest request,


        io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest request) {
          getChannel().newCall(getGetClientAccumulatedStatsMethod(), getCallOptions()), request);
    }
   */


                service, METHODID_GET_CLIENT_ACCUMULATED_STATS)))
  }
    }
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.LoadBalancerStatsRequest, io.grpc.testing.integration.Messages.LoadBalancerStatsResponse> getGetClientStatsMethod;
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
  }
              io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest,
        }
      this.methodId = methodId;
      };
    /**
     * Gets the backend distribution for RPCs sent by a test client.
      synchronized (LoadBalancerStatsServiceGrpc.class) {
        if ((getGetClientAccumulatedStatsMethod = LoadBalancerStatsServiceGrpc.getGetClientAccumulatedStatsMethod) == null) {
        @java.lang.Override
  }
   * <pre>
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  }

   */
              .addMethod(getGetClientAccumulatedStatsMethod())
          throw new AssertionError();
  /**
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest, io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse>newBuilder()
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
   * </pre>
      new io.grpc.stub.AbstractStub.StubFactory<LoadBalancerStatsServiceFutureStub>() {
   * </pre>
    @java.lang.Override
    }
      io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse> getGetClientAccumulatedStatsMethod() {
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse>) responseObserver);
  public static LoadBalancerStatsServiceFutureStub newFutureStub(
    @java.lang.Override

              io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse>(

      implements io.grpc.BindableService, AsyncService {
              .build();
    /**
     * Gets the accumulated stats for RPCs sent by a test client.
    protected LoadBalancerStatsServiceStub build(
      requestType = io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest.class,


              .setSampledToLocalTracing(true)
@io.grpc.stub.annotations.GrpcGenerated
      return new LoadBalancerStatsServiceStub(channel, callOptions);
    @java.lang.Override
    /**
    }
  /**
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    /**
        }
                  io.grpc.testing.integration.Messages.LoadBalancerStatsResponse.getDefaultInstance()))
      }
          getChannel().newCall(getGetClientStatsMethod(), getCallOptions()), request);
          LoadBalancerStatsServiceGrpc.getGetClientStatsMethod = getGetClientStatsMethod =
   * <pre>
    /**
          return new LoadBalancerStatsServiceFutureStub(channel, callOptions);
     */
      return io.grpc.stub.ClientCalls.futureUnaryCall(
        public LoadBalancerStatsServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   */
          getChannel().newCall(getGetClientAccumulatedStatsMethod(), getCallOptions()), request, responseObserver);
    @java.lang.Override
   * </pre>
  public interface AsyncService {
          getChannel(), getGetClientAccumulatedStatsMethod(), getCallOptions(), request);
    return result;
    public io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse getClientAccumulatedStats(io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest request) {
                  io.grpc.testing.integration.Messages.LoadBalancerStatsRequest.getDefaultInstance()))
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * Gets the accumulated stats for RPCs sent by a test client.
     */
      synchronized (LoadBalancerStatsServiceGrpc.class) {
          LoadBalancerStatsServiceGrpc.getGetClientAccumulatedStatsMethod = getGetClientAccumulatedStatsMethod =
  /**
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
     * </pre>

     * </pre>
      io.grpc.Channel channel) {
     * Gets the accumulated stats for RPCs sent by a test client.
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
     * <pre>
}
          getGetClientAccumulatedStatsMethod(),
    private LoadBalancerStatsServiceFutureStub(
     */
  }
          io.grpc.stub.ServerCalls.asyncUnaryCall(
  private static final class MethodHandlers<Req, Resp> implements
    }

    return LoadBalancerStatsServiceFutureStub.newStub(factory, channel);
      };
    }
        }
      io.grpc.testing.integration.Messages.LoadBalancerStatsResponse> getGetClientStatsMethod;
  public static LoadBalancerStatsServiceBlockingStub newBlockingStub(
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetClientStatsMethod(), responseObserver);

      io.grpc.stub.ClientCalls.asyncUnaryCall(
      return new LoadBalancerStatsServiceFutureStub(channel, callOptions);
     * <pre>
  public static abstract class LoadBalancerStatsServiceImplBase
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.LoadBalancerStatsResponse>) responseObserver);
    }
     * Gets the accumulated stats for RPCs sent by a test client.
  private static final int METHODID_GET_CLIENT_ACCUMULATED_STATS = 1;
        .build();
 * <pre>
     * Gets the backend distribution for RPCs sent by a test client.
  public static final class LoadBalancerStatsServiceBlockingV2Stub
    @java.lang.Override
      responseType = io.grpc.testing.integration.Messages.LoadBalancerStatsResponse.class,
        public LoadBalancerStatsServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      requestType = io.grpc.testing.integration.Messages.LoadBalancerStatsRequest.class,
    }
     * </pre>
          return new LoadBalancerStatsServiceBlockingStub(channel, callOptions);
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
                  io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse.getDefaultInstance()))
      super(channel, callOptions);
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    public void getClientAccumulatedStats(io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest request,
    return getGetClientStatsMethod;
    default void getClientStats(io.grpc.testing.integration.Messages.LoadBalancerStatsRequest request,

  }
