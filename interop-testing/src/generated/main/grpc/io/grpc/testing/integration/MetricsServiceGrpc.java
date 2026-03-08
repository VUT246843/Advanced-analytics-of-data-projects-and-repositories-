    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
              .setSampledToLocalTracing(true)
          MetricsServiceGrpc.getGetAllGaugesMethod = getGetAllGaugesMethod =
    }

          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
     * <pre>
     * the service
    }
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Metrics.EmptyMessage, io.grpc.testing.integration.Metrics.GaugeResponse>newBuilder()
  /**
   * A stub to allow clients to do limited synchronous rpc calls to service MetricsService.
      io.grpc.testing.integration.Metrics.GaugeResponse> getGetGaugeMethod;
  }
    }
    }
    @java.lang.Override
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Metrics.GaugeResponse> responseObserver) {
   */
                service, METHODID_GET_GAUGE)))
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
        result = serviceDescriptor;
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
     * </pre>
  }

      };
    /**

  @io.grpc.stub.annotations.RpcMethod(
        case METHODID_GET_GAUGE:
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Metrics.EmptyMessage,
import static io.grpc.MethodDescriptor.generateFullMethodName;
  private static final class MetricsServiceMethodDescriptorSupplier
                  io.grpc.testing.integration.Metrics.GaugeResponse.getDefaultInstance()))


                  io.grpc.testing.integration.Metrics.GaugeResponse.getDefaultInstance()))
              io.grpc.testing.integration.Metrics.GaugeResponse>(

  public static final class MetricsServiceFutureStub
    return MetricsServiceStub.newStub(factory, channel);
public final class MetricsServiceGrpc {
        default:
        getAllGauges(io.grpc.testing.integration.Metrics.EmptyMessage request) {
        .addMethod(
    public io.grpc.testing.integration.Metrics.GaugeResponse getGauge(io.grpc.testing.integration.Metrics.GaugeRequest request) {
          throw new AssertionError();
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        @java.lang.Override
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Metrics.GaugeRequest, io.grpc.testing.integration.Metrics.GaugeResponse> getGetGaugeMethod;
    private MetricsServiceStub(
     */
    @java.lang.Override
      return getFileDescriptor().findServiceByName("MetricsService");
      this.methodId = methodId;

    @java.lang.Override
  }
  @io.grpc.stub.annotations.RpcMethod(
              io.grpc.testing.integration.Metrics.GaugeResponse>(
    if ((getGetAllGaugesMethod = MetricsServiceGrpc.getGetAllGaugesMethod) == null) {
     * Returns the values of all the gauges that are currently being maintained by
          getChannel().newCall(getGetGaugeMethod(), getCallOptions()), request);
     * <pre>
          getGetAllGaugesMethod(),
      return new MetricsServiceBlockingV2Stub(channel, callOptions);
      return MetricsServiceGrpc.bindService(this);
  }
    return result;
    if ((getGetGaugeMethod = MetricsServiceGrpc.getGetGaugeMethod) == null) {

    }
     * the service
          getChannel(), getGetAllGaugesMethod(), getCallOptions(), request);
      synchronized (MetricsServiceGrpc.class) {
          return new MetricsServiceFutureStub(channel, callOptions);
    /**
    }
   */
 */
        @java.lang.Override

    MetricsServiceFileDescriptorSupplier() {}
     * Returns the values of all the gauges that are currently being maintained by
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
     * <pre>
    @java.lang.Override
      extends MetricsServiceBaseDescriptorSupplier {
   */
   * Creates a new blocking-style stub that supports all types of calls on the service
  private MetricsServiceGrpc() {}
      super(channel, callOptions);
      responseType = io.grpc.testing.integration.Metrics.GaugeResponse.class,
    @java.lang.Override
   */
   * Base class for the server implementation of the service MetricsService.
      implements io.grpc.BindableService, AsyncService {
        @java.lang.Override
              .build();
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetAllGaugesMethod(), responseObserver);
      io.grpc.Channel channel) {
            new MethodHandlers<
  }
    return getGetGaugeMethod;
  private static final class MethodHandlers<Req, Resp> implements

    MetricsServiceBaseDescriptorSupplier() {}
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Metrics.GaugeResponse> responseObserver) {
     * Returns the value of one gauge
     */
      io.grpc.stub.ClientCalls.asyncUnaryCall(
     * Returns the values of all the gauges that are currently being maintained by
      new io.grpc.stub.AbstractStub.StubFactory<MetricsServiceBlockingV2Stub>() {
              io.grpc.testing.integration.Metrics.EmptyMessage,

     * </pre>
        }
     * <pre>
  public interface AsyncService {
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
    default void getGauge(io.grpc.testing.integration.Metrics.GaugeRequest request,
  /**
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
     * </pre>
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
    private final java.lang.String methodName;
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Metrics.EmptyMessage, io.grpc.testing.integration.Metrics.GaugeResponse> getGetAllGaugesMethod;
     */
              io.grpc.testing.integration.Metrics.GaugeRequest,
     * <pre>
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Metrics.GaugeResponse> responseObserver) {
    @java.lang.SuppressWarnings("unchecked")
    }
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Metrics.GaugeRequest,
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
   */
              .setSchemaDescriptor(new MetricsServiceMethodDescriptorSupplier("GetGauge"))
     */
    @java.lang.Override
    }

        case METHODID_GET_ALL_GAUGES:
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Metrics.GaugeRequest,
        @java.lang.Override
    return MetricsServiceBlockingV2Stub.newStub(factory, channel);
    protected MetricsServiceFutureStub build(

        }
  }
    }
    }
  }
     * <pre>
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        }

     * </pre>
  public static MetricsServiceBlockingStub newBlockingStub(
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Metrics.GaugeResponse>) responseObserver);
      io.grpc.testing.integration.Metrics.GaugeResponse> getGetGaugeMethod() {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Metrics.EmptyMessage,
    io.grpc.stub.AbstractStub.StubFactory<MetricsServiceFutureStub> factory =
        public MetricsServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        io.grpc.testing.integration.Metrics.GaugeRequest request) {
            new MethodHandlers<
          io.grpc.stub.ServerCalls.asyncUnaryCall(
        }

     */

              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)

     * the service
  public static MetricsServiceStub newStub(io.grpc.Channel channel) {
      io.grpc.Channel channel) {

    protected MetricsServiceBlockingStub build(
      requestType = io.grpc.testing.integration.Metrics.GaugeRequest.class,
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  /**
      return io.grpc.testing.integration.Metrics.getDescriptor();
    }
              .build();
    protected MetricsServiceBlockingV2Stub build(
  /**
     * </pre>
          getChannel().newCall(getGetAllGaugesMethod(), getCallOptions()), request, responseObserver);
    @java.lang.Override
      super(channel, callOptions);
    @java.lang.Override
      extends io.grpc.stub.AbstractAsyncStub<MetricsServiceStub> {

    io.grpc.ServiceDescriptor result = serviceDescriptor;
   */
        }
    }
  public static final class MetricsServiceBlockingV2Stub
    public io.grpc.stub.StreamObserver<Req> invoke(

      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service

      io.grpc.testing.integration.Metrics.GaugeResponse> getGetAllGaugesMethod() {
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Metrics.GaugeRequest, io.grpc.testing.integration.Metrics.GaugeResponse>newBuilder()


              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetAllGauges"))
   */
      extends io.grpc.stub.AbstractBlockingStub<MetricsServiceBlockingStub> {

   * A stub to allow clients to do ListenableFuture-style rpc calls to service MetricsService.
    private MetricsServiceBlockingStub(

   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
     * the service
      io.grpc.testing.integration.Metrics.GaugeResponse> getGetAllGaugesMethod;
    }
          serviceImpl.getGauge((io.grpc.testing.integration.Metrics.GaugeRequest) request,
    io.grpc.stub.AbstractStub.StubFactory<MetricsServiceStub> factory =
    public void getGauge(io.grpc.testing.integration.Metrics.GaugeRequest request,

        if (result == null) {
      return new MetricsServiceBlockingStub(channel, callOptions);
        .build();

      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
     * <pre>
      extends MetricsServiceBaseDescriptorSupplier
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
    }
    }
          break;
     * Returns the value of one gauge
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetGaugeMethod(), responseObserver);
  /**
      extends io.grpc.stub.AbstractFutureStub<MetricsServiceFutureStub> {
    @java.lang.Override
   */
          return new MetricsServiceStub(channel, callOptions);
          getChannel(), getGetGaugeMethod(), getCallOptions(), request);
          serviceImpl.getAllGauges((io.grpc.testing.integration.Metrics.EmptyMessage) request,
    return getGetAllGaugesMethod;
    }
    if (result == null) {
          getChannel(), getGetAllGaugesMethod(), getCallOptions(), request);
                service, METHODID_GET_ALL_GAUGES)))
      return new MetricsServiceFutureStub(channel, callOptions);

      return io.grpc.stub.ClientCalls.futureUnaryCall(
     * </pre>

  }
              .build();
    }
      synchronized (MetricsServiceGrpc.class) {
    public void getAllGauges(io.grpc.testing.integration.Metrics.EmptyMessage request,

  public static final class MetricsServiceStub
    }
              .addMethod(getGetGaugeMethod())
      }
     */
        }
    default void getAllGauges(io.grpc.testing.integration.Metrics.EmptyMessage request,
        if ((getGetGaugeMethod = MetricsServiceGrpc.getGetGaugeMethod) == null) {
      this.methodName = methodName;

     * Returns the value of one gauge
    public io.grpc.testing.integration.Metrics.GaugeResponse getGauge(io.grpc.testing.integration.Metrics.GaugeRequest request) throws io.grpc.StatusException {
              .setSampledToLocalTracing(true)
  private static abstract class MetricsServiceBaseDescriptorSupplier
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.Metrics.GaugeResponse> getGauge(

  }
  /**
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
        public MetricsServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    }

   * Creates a new async stub that supports all call types for the service
      new io.grpc.stub.AbstractStub.StubFactory<MetricsServiceFutureStub>() {
  public static final class MetricsServiceBlockingStub
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
  }
  /**
  private static final int METHODID_GET_ALL_GAUGES = 0;
      return io.grpc.stub.ClientCalls.blockingV2ServerStreamingCall(
      };
      }
    }
    return MetricsServiceFutureStub.newStub(factory, channel);
      fullMethodName = SERVICE_NAME + '/' + "GetAllGauges",
    }

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * </pre>
    }
     * <pre>
      switch (methodId) {
  public static final java.lang.String SERVICE_NAME = "grpc.testing.MetricsService";
          throw new AssertionError();
    @java.lang.SuppressWarnings("unchecked")
        default:
     */
  private static final class MetricsServiceFileDescriptorSupplier
  }

  private static final int METHODID_GET_GAUGE = 1;

    }
      new io.grpc.stub.AbstractStub.StubFactory<MetricsServiceBlockingStub>() {
        if ((getGetAllGaugesMethod = MetricsServiceGrpc.getGetAllGaugesMethod) == null) {
     * </pre>
@io.grpc.stub.annotations.GrpcGenerated
  /**
      synchronized (MetricsServiceGrpc.class) {

      new io.grpc.stub.AbstractStub.StubFactory<MetricsServiceStub>() {
          getChannel().newCall(getGetGaugeMethod(), getCallOptions()), request, responseObserver);
    /**
          getChannel(), getGetGaugeMethod(), getCallOptions(), request);
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
    private final int methodId;
     * <pre>
                  io.grpc.testing.integration.Metrics.GaugeRequest.getDefaultInstance()))


      super(channel, callOptions);
      requestType = io.grpc.testing.integration.Metrics.EmptyMessage.class,

      return getServiceDescriptor().findMethodByName(methodName);
  }
    return MetricsServiceBlockingStub.newStub(factory, channel);
    }
              .setSchemaDescriptor(new MetricsServiceMethodDescriptorSupplier("GetAllGauges"))
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
     * Returns the value of one gauge
        public MetricsServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * Returns the value of one gauge
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
  }
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
    }
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Metrics.GaugeResponse>) responseObserver);
    private MetricsServiceBlockingV2Stub(
          MetricsServiceGrpc.getGetGaugeMethod = getGetGaugeMethod =
}
    }

      responseType = io.grpc.testing.integration.Metrics.GaugeResponse.class,

      io.grpc.Channel channel) {
  }
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Metrics.GaugeResponse> responseObserver) {

          break;
      extends io.grpc.stub.AbstractBlockingStub<MetricsServiceBlockingV2Stub> {
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
              .addMethod(getGetAllGaugesMethod())
      fullMethodName = SERVICE_NAME + '/' + "GetGauge",
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    /**
    MetricsServiceMethodDescriptorSupplier(java.lang.String methodName) {
      return new MetricsServiceStub(channel, callOptions);
    private MetricsServiceFutureStub(
    io.grpc.stub.AbstractStub.StubFactory<MetricsServiceBlockingStub> factory =
  }
        .addMethod(

  /**
  public static abstract class MetricsServiceImplBase
  // Static method descriptors that strictly reflect the proto.
    protected MetricsServiceStub build(
      super(channel, callOptions);
    MethodHandlers(AsyncService serviceImpl, int methodId) {
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
  public static MetricsServiceBlockingV2Stub newBlockingV2Stub(
      };
package io.grpc.testing.integration;
        io.grpc.testing.integration.Metrics.EmptyMessage request) {
          getGetGaugeMethod(),
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetGauge"))
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
      this.serviceImpl = serviceImpl;
    public io.grpc.stub.BlockingClientCall<?, io.grpc.testing.integration.Metrics.GaugeResponse>
          return new MetricsServiceBlockingV2Stub(channel, callOptions);
      switch (methodId) {
     * </pre>
      }
     */
    /**
    private final AsyncService serviceImpl;
        public MetricsServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
                  io.grpc.testing.integration.Metrics.EmptyMessage.getDefaultInstance()))
              .setSchemaDescriptor(new MetricsServiceFileDescriptorSupplier())
    }
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    }
     */
  }
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      }
      };
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
  public static MetricsServiceFutureStub newFutureStub(
      }
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    io.grpc.stub.AbstractStub.StubFactory<MetricsServiceBlockingV2Stub> factory =
    /**
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(

  }
    /**
    /**
  }
/**
          return new MetricsServiceBlockingStub(channel, callOptions);

   * A stub to allow clients to do asynchronous rpc calls to service MetricsService.
   */
  /**
        }

    /**
   * A stub to allow clients to do synchronous rpc calls to service MetricsService.
    public java.util.Iterator<io.grpc.testing.integration.Metrics.GaugeResponse> getAllGauges(
     * Returns the values of all the gauges that are currently being maintained by
