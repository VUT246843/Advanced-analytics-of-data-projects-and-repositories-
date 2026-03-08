  /**
    }
     */

      extends io.grpc.stub.AbstractAsyncStub<LoadBalancerStatsServiceStub> {
    @java.lang.Override
    }

    private LoadBalancerStatsServiceStub(
   * Creates a new blocking-style stub that supports all types of calls on the service


   * A service used to obtain stats for verifying LB behavior.
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.LoadBalancerStatsRequest,
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest,

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    if ((getGetClientStatsMethod = LoadBalancerStatsServiceGrpc.getGetClientStatsMethod) == null) {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * </pre>
          io.grpc.stub.ServerCalls.asyncUnaryCall(
        .build();
      super(channel, callOptions);
    }
}
    public io.grpc.testing.integration.Messages.LoadBalancerStatsResponse getClientStats(io.grpc.testing.integration.Messages.LoadBalancerStatsRequest request) {
        .addMethod(
  /**
      return new LoadBalancerStatsServiceFutureStub(channel, callOptions);

  // Static method descriptors that strictly reflect the proto.
      }
          getGetClientAccumulatedStatsMethod(),
      fullMethodName = SERVICE_NAME + '/' + "GetClientAccumulatedStats",
      };
        }
          getChannel().newCall(getGetClientStatsMethod(), getCallOptions()), request);
  /**
     * <pre>
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
              io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest,
    @java.lang.Override
   * <pre>
    LoadBalancerStatsServiceBaseDescriptorSupplier() {}
      this.serviceImpl = serviceImpl;

  /**
     * </pre>
                  io.grpc.testing.integration.Messages.LoadBalancerStatsResponse.getDefaultInstance()))
      return io.grpc.testing.integration.Test.getDescriptor();
      return new LoadBalancerStatsServiceBlockingStub(channel, callOptions);
  public static final class LoadBalancerStatsServiceStub
  }
        if ((getGetClientStatsMethod = LoadBalancerStatsServiceGrpc.getGetClientStatsMethod) == null) {
  private static final int METHODID_GET_CLIENT_ACCUMULATED_STATS = 1;
   * <pre>

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   * A stub to allow clients to do ListenableFuture-style rpc calls to service LoadBalancerStatsService.
public final class LoadBalancerStatsServiceGrpc {

      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)

   * A service used to obtain stats for verifying LB behavior.
   */
      io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse> getGetClientAccumulatedStatsMethod() {
      new io.grpc.stub.AbstractStub.StubFactory<LoadBalancerStatsServiceFutureStub>() {
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.LoadBalancerStatsResponse> responseObserver) {
      responseType = io.grpc.testing.integration.Messages.LoadBalancerStatsResponse.class,
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
          getChannel().newCall(getGetClientStatsMethod(), getCallOptions()), request, responseObserver);
    private LoadBalancerStatsServiceFutureStub(
     */
              io.grpc.testing.integration.Messages.LoadBalancerStatsResponse>(
  public static final class LoadBalancerStatsServiceBlockingV2Stub
    @java.lang.Override
        public LoadBalancerStatsServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

      extends LoadBalancerStatsServiceBaseDescriptorSupplier
          return new LoadBalancerStatsServiceBlockingStub(channel, callOptions);
    default void getClientStats(io.grpc.testing.integration.Messages.LoadBalancerStatsRequest request,
     * <pre>
   */
        result = serviceDescriptor;
      io.grpc.Channel channel) {
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse> responseObserver) {
      extends io.grpc.stub.AbstractBlockingStub<LoadBalancerStatsServiceBlockingV2Stub> {
    }
    @java.lang.Override
      io.grpc.Channel channel) {
    }
   */
    /**
   * </pre>
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.LoadBalancerStatsResponse> responseObserver) {
    @java.lang.Override
              .setSchemaDescriptor(new LoadBalancerStatsServiceFileDescriptorSupplier())
   * Creates a new async stub that supports all call types for the service
    }
  }
   * <pre>
    }
          serviceImpl.getClientAccumulatedStats((io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest) request,
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse>) responseObserver);
    return getGetClientStatsMethod;
      io.grpc.testing.integration.Messages.LoadBalancerStatsResponse> getGetClientStatsMethod() {
              .setSampledToLocalTracing(true)
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Messages.LoadBalancerStatsRequest, io.grpc.testing.integration.Messages.LoadBalancerStatsResponse>newBuilder()
     * Gets the accumulated stats for RPCs sent by a test client.
              .addMethod(getGetClientStatsMethod())
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest, io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse>newBuilder()
     * Gets the accumulated stats for RPCs sent by a test client.
  public static LoadBalancerStatsServiceBlockingStub newBlockingStub(
    public io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse getClientAccumulatedStats(io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest request) throws io.grpc.StatusException {

      }
          getChannel(), getGetClientAccumulatedStatsMethod(), getCallOptions(), request);

      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
          break;
    /**
      io.grpc.testing.integration.Messages.LoadBalancerStatsResponse> getGetClientStatsMethod;
    public io.grpc.testing.integration.Messages.LoadBalancerStatsResponse getClientStats(io.grpc.testing.integration.Messages.LoadBalancerStatsRequest request) throws io.grpc.StatusException {
     */
    }

        @java.lang.Override
    private final AsyncService serviceImpl;
   * </pre>

  }
   * </pre>

      responseType = io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse.class,

      return new LoadBalancerStatsServiceBlockingV2Stub(channel, callOptions);
    }
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest,
    protected LoadBalancerStatsServiceBlockingV2Stub build(
        if ((getGetClientAccumulatedStatsMethod = LoadBalancerStatsServiceGrpc.getGetClientAccumulatedStatsMethod) == null) {
@io.grpc.stub.annotations.GrpcGenerated
    @java.lang.Override
     */
     * </pre>
   */
    private LoadBalancerStatsServiceBlockingStub(
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.LoadBalancerStatsRequest, io.grpc.testing.integration.Messages.LoadBalancerStatsResponse> getGetClientStatsMethod;
   */
  /**
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(

    public void getClientStats(io.grpc.testing.integration.Messages.LoadBalancerStatsRequest request,
      synchronized (LoadBalancerStatsServiceGrpc.class) {
    if (result == null) {
    default void getClientAccumulatedStats(io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest request,

      };
     * <pre>
     * <pre>
      return new LoadBalancerStatsServiceStub(channel, callOptions);
        public LoadBalancerStatsServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
                  io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest.getDefaultInstance()))

    }
    }
     * Gets the backend distribution for RPCs sent by a test client.

   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
        }
  public static final class LoadBalancerStatsServiceFutureStub
    /**
     * </pre>
              .setSchemaDescriptor(new LoadBalancerStatsServiceMethodDescriptorSupplier("GetClientAccumulatedStats"))
    io.grpc.stub.AbstractStub.StubFactory<LoadBalancerStatsServiceBlockingV2Stub> factory =
   * A stub to allow clients to do limited synchronous rpc calls to service LoadBalancerStatsService.
    }
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
    private final int methodId;
          serviceImpl.getClientStats((io.grpc.testing.integration.Messages.LoadBalancerStatsRequest) request,
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

      super(channel, callOptions);
        public LoadBalancerStatsServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest request) {
     * Gets the backend distribution for RPCs sent by a test client.
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
                  io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse.getDefaultInstance()))
    public void getClientAccumulatedStats(io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest request,
  private static abstract class LoadBalancerStatsServiceBaseDescriptorSupplier
        case METHODID_GET_CLIENT_ACCUMULATED_STATS:
    MethodHandlers(AsyncService serviceImpl, int methodId) {
  private static final class LoadBalancerStatsServiceMethodDescriptorSupplier
              .build();
    return LoadBalancerStatsServiceFutureStub.newStub(factory, channel);
      extends LoadBalancerStatsServiceBaseDescriptorSupplier {
  private static final class MethodHandlers<Req, Resp> implements
    if ((getGetClientAccumulatedStatsMethod = LoadBalancerStatsServiceGrpc.getGetClientAccumulatedStatsMethod) == null) {
     */
 */
      implements io.grpc.BindableService, AsyncService {



  private static final class LoadBalancerStatsServiceFileDescriptorSupplier
     * </pre>
        default:

  }
     * </pre>
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
      };
      requestType = io.grpc.testing.integration.Messages.LoadBalancerStatsRequest.class,
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  }
   * Base class for the server implementation of the service LoadBalancerStatsService.
    }

      synchronized (LoadBalancerStatsServiceGrpc.class) {
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse> getClientAccumulatedStats(
   * A service used to obtain stats for verifying LB behavior.
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetClientStatsMethod(), responseObserver);
    public io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse getClientAccumulatedStats(io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest request) {

     * Gets the accumulated stats for RPCs sent by a test client.
        @java.lang.Override
  }
  public static LoadBalancerStatsServiceFutureStub newFutureStub(
    /**
    return result;
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse> responseObserver) {

      return LoadBalancerStatsServiceGrpc.bindService(this);
    private final java.lang.String methodName;
     * Gets the backend distribution for RPCs sent by a test client.
        default:
      io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse> getGetClientAccumulatedStatsMethod;
  }
     */
      return io.grpc.stub.ClientCalls.futureUnaryCall(
      this.methodName = methodName;
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
   * </pre>
  }
              .build();
     * Gets the backend distribution for RPCs sent by a test client.
   * <pre>
          LoadBalancerStatsServiceGrpc.getGetClientStatsMethod = getGetClientStatsMethod =
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
      }
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  @io.grpc.stub.annotations.RpcMethod(
    /**
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
  public interface AsyncService {
   */
        }
     * </pre>
          io.grpc.stub.ServerCalls.asyncUnaryCall(
      io.grpc.stub.ClientCalls.asyncUnaryCall(

      return getServiceDescriptor().findMethodByName(methodName);
    protected LoadBalancerStatsServiceStub build(
  public static abstract class LoadBalancerStatsServiceImplBase
            new MethodHandlers<
    LoadBalancerStatsServiceFileDescriptorSupplier() {}
              .build();
  }
        public LoadBalancerStatsServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * Gets the accumulated stats for RPCs sent by a test client.
      fullMethodName = SERVICE_NAME + '/' + "GetClientStats",
  }
    @java.lang.SuppressWarnings("unchecked")

      new io.grpc.stub.AbstractStub.StubFactory<LoadBalancerStatsServiceStub>() {
      io.grpc.Channel channel) {
     * </pre>
    return LoadBalancerStatsServiceBlockingV2Stub.newStub(factory, channel);
    io.grpc.ServiceDescriptor result = serviceDescriptor;
          throw new AssertionError();
    /**
  public static LoadBalancerStatsServiceBlockingV2Stub newBlockingV2Stub(
    @java.lang.Override
          getChannel(), getGetClientStatsMethod(), getCallOptions(), request);
 * </pre>
      switch (methodId) {
     * </pre>
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
   * <pre>
      };
     * <pre>
    LoadBalancerStatsServiceMethodDescriptorSupplier(java.lang.String methodName) {
     * <pre>
      new io.grpc.stub.AbstractStub.StubFactory<LoadBalancerStatsServiceBlockingV2Stub>() {
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetClientStats"))
          return new LoadBalancerStatsServiceStub(channel, callOptions);
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {

      extends io.grpc.stub.AbstractBlockingStub<LoadBalancerStatsServiceBlockingStub> {
     * <pre>
    }
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    return getGetClientAccumulatedStatsMethod;
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
    }

          getChannel(), getGetClientAccumulatedStatsMethod(), getCallOptions(), request);
      new io.grpc.stub.AbstractStub.StubFactory<LoadBalancerStatsServiceBlockingStub>() {
        }
    public io.grpc.stub.StreamObserver<Req> invoke(
     */
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest, io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse> getGetClientAccumulatedStatsMethod;
        if (result == null) {
    }
    @java.lang.Override
    /**
  private LoadBalancerStatsServiceGrpc() {}
  }
      return io.grpc.stub.ClientCalls.futureUnaryCall(
import static io.grpc.MethodDescriptor.generateFullMethodName;
    protected LoadBalancerStatsServiceBlockingStub build(
        io.grpc.testing.integration.Messages.LoadBalancerStatsRequest request) {
    io.grpc.stub.AbstractStub.StubFactory<LoadBalancerStatsServiceFutureStub> factory =
     */
    }
      super(channel, callOptions);
      }
/**
  public static final java.lang.String SERVICE_NAME = "grpc.testing.LoadBalancerStatsService";
    io.grpc.stub.AbstractStub.StubFactory<LoadBalancerStatsServiceStub> factory =
   * A service used to obtain stats for verifying LB behavior.
        @java.lang.Override
              io.grpc.testing.integration.Messages.LoadBalancerStatsRequest,
     * <pre>
     * <pre>
          getChannel().newCall(getGetClientAccumulatedStatsMethod(), getCallOptions()), request);
  /**
    return LoadBalancerStatsServiceStub.newStub(factory, channel);
     */
                service, METHODID_GET_CLIENT_STATS)))
  }
    }
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
   */
              io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsResponse>(
              .setSampledToLocalTracing(true)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetClientAccumulatedStats"))
        .addMethod(
  private static final int METHODID_GET_CLIENT_STATS = 0;
  }
        }
    }

      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,

  public static LoadBalancerStatsServiceStub newStub(io.grpc.Channel channel) {
  /**
      io.grpc.stub.ClientCalls.asyncUnaryCall(
        }


  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.LoadBalancerStatsRequest,
            new MethodHandlers<
                  io.grpc.testing.integration.Messages.LoadBalancerStatsRequest.getDefaultInstance()))
   */
  }
   * A stub to allow clients to do synchronous rpc calls to service LoadBalancerStatsService.
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
        case METHODID_GET_CLIENT_STATS:
    /**
    }
    private LoadBalancerStatsServiceBlockingV2Stub(
    }
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.Messages.LoadBalancerStatsResponse> getClientStats(
    }
     * <pre>
          getChannel(), getGetClientStatsMethod(), getCallOptions(), request);
   * A service used to obtain stats for verifying LB behavior.
   */
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
   * </pre>
          getChannel().newCall(getGetClientAccumulatedStatsMethod(), getCallOptions()), request, responseObserver);
  /**
   * <pre>
      }
  }
     * </pre>
    }
      this.methodId = methodId;
   * A stub to allow clients to do asynchronous rpc calls to service LoadBalancerStatsService.

          throw new AssertionError();
package io.grpc.testing.integration;
  /**
      extends io.grpc.stub.AbstractFutureStub<LoadBalancerStatsServiceFutureStub> {
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
          LoadBalancerStatsServiceGrpc.getGetClientAccumulatedStatsMethod = getGetClientAccumulatedStatsMethod =
   */
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
              .addMethod(getGetClientAccumulatedStatsMethod())
   * </pre>
    }
     * Gets the accumulated stats for RPCs sent by a test client.

     */
 * A service used to obtain stats for verifying LB behavior.
    @java.lang.SuppressWarnings("unchecked")
  }
          getGetClientStatsMethod(),

  public static final class LoadBalancerStatsServiceBlockingStub
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {

    return LoadBalancerStatsServiceBlockingStub.newStub(factory, channel);

 * <pre>
              .setSchemaDescriptor(new LoadBalancerStatsServiceMethodDescriptorSupplier("GetClientStats"))
  }
   * A service used to obtain stats for verifying LB behavior.


      requestType = io.grpc.testing.integration.Messages.LoadBalancerAccumulatedStatsRequest.class,
    @java.lang.Override
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
    }
          break;
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
  }
          return new LoadBalancerStatsServiceFutureStub(channel, callOptions);
    }

    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
    /**
          return new LoadBalancerStatsServiceBlockingV2Stub(channel, callOptions);
      synchronized (LoadBalancerStatsServiceGrpc.class) {
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.LoadBalancerStatsResponse>) responseObserver);
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
    }
        @java.lang.Override
    }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      switch (methodId) {
                service, METHODID_GET_CLIENT_ACCUMULATED_STATS)))

      return getFileDescriptor().findServiceByName("LoadBalancerStatsService");
        }

      super(channel, callOptions);
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
    /**
  /**
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetClientAccumulatedStatsMethod(), responseObserver);
  @io.grpc.stub.annotations.RpcMethod(
    protected LoadBalancerStatsServiceFutureStub build(
     * Gets the backend distribution for RPCs sent by a test client.

    }
    io.grpc.stub.AbstractStub.StubFactory<LoadBalancerStatsServiceBlockingStub> factory =
