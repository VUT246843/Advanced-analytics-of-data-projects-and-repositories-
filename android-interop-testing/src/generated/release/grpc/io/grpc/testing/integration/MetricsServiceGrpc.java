              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public io.grpc.stub.BlockingClientCall<?, io.grpc.testing.integration.Metrics.GaugeResponse>

      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
    return getGetAllGaugesMethod;
@io.grpc.stub.annotations.GrpcGenerated
              .addMethod(getGetGaugeMethod())
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Metrics.GaugeResponse>) responseObserver);
      super(channel, callOptions);
    }
        case METHODID_GET_GAUGE:
   */
     * </pre>
    return MetricsServiceBlockingStub.newStub(factory, channel);
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        @java.lang.Override
      return new MetricsServiceStub(channel, callOptions);
              io.grpc.testing.integration.Metrics.GaugeResponse>(
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          throw new AssertionError();
          io.grpc.stub.ServerCalls.asyncUnaryCall(
     */
  /**
                  io.grpc.testing.integration.Metrics.GaugeResponse.getDefaultInstance()))
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      }
      io.grpc.testing.integration.Metrics.GaugeResponse> getGetGaugeMethod;
        }

  }
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
    /**
    }
     * Returns the value of one gauge
     * Returns the values of all the gauges that are currently being maintained by
     * </pre>
      }
   * A stub to allow clients to do limited synchronous rpc calls to service MetricsService.
     * Returns the value of one gauge
     * the service

      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      super(channel, callOptions);


    return MetricsServiceFutureStub.newStub(factory, channel);
      synchronized (MetricsServiceGrpc.class) {
    if (result == null) {
   * A stub to allow clients to do asynchronous rpc calls to service MetricsService.
    }
                service, METHODID_GET_ALL_GAUGES)))
   * A stub to allow clients to do ListenableFuture-style rpc calls to service MetricsService.
              io.grpc.testing.integration.Metrics.GaugeRequest,
    io.grpc.stub.AbstractStub.StubFactory<MetricsServiceBlockingV2Stub> factory =
        default:
    /**
    /**

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {

          getChannel().newCall(getGetGaugeMethod(), getCallOptions()), request, responseObserver);

    protected MetricsServiceBlockingV2Stub build(
          serviceImpl.getAllGauges((io.grpc.testing.integration.Metrics.EmptyMessage) request,
          return new MetricsServiceFutureStub(channel, callOptions);
    }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   * Creates a new async stub that supports all call types for the service
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
    }
   */
    @java.lang.Override
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Metrics.EmptyMessage, io.grpc.testing.integration.Metrics.GaugeResponse>newBuilder()
      io.grpc.testing.integration.Metrics.GaugeResponse> getGetAllGaugesMethod;
  private static final int METHODID_GET_GAUGE = 1;
  /**
}
        io.grpc.testing.integration.Metrics.GaugeRequest request) {
     * <pre>
    @java.lang.Override
  @io.grpc.stub.annotations.RpcMethod(
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  }
  public interface AsyncService {
    }
     * Returns the value of one gauge
   */
      switch (methodId) {
        case METHODID_GET_ALL_GAUGES:
  public static final class MetricsServiceBlockingV2Stub
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          getGetAllGaugesMethod(),
  public static final java.lang.String SERVICE_NAME = "grpc.testing.MetricsService";
  }
    return MetricsServiceBlockingV2Stub.newStub(factory, channel);
        public MetricsServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
     */
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Metrics.GaugeRequest,
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetGaugeMethod(), responseObserver);
  }

    @java.lang.Override
    public io.grpc.testing.integration.Metrics.GaugeResponse getGauge(io.grpc.testing.integration.Metrics.GaugeRequest request) {
    return getGetGaugeMethod;
        public MetricsServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    @java.lang.Override
     * </pre>
     * </pre>
  }

        public MetricsServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    public io.grpc.stub.StreamObserver<Req> invoke(


    }
    }
  }
  }
     * <pre>
  /**
    @java.lang.SuppressWarnings("unchecked")
        getAllGauges(io.grpc.testing.integration.Metrics.EmptyMessage request) {
        }
      io.grpc.Channel channel) {
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,

      io.grpc.Channel channel) {
     */
     * </pre>
    public java.util.Iterator<io.grpc.testing.integration.Metrics.GaugeResponse> getAllGauges(
      return io.grpc.stub.ClientCalls.blockingV2ServerStreamingCall(
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Metrics.GaugeResponse> responseObserver) {
   */
    }
  /**
    private MetricsServiceFutureStub(
     */
/**
    return MetricsServiceStub.newStub(factory, channel);
              .build();
     */
     * </pre>
        public MetricsServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      extends io.grpc.stub.AbstractBlockingStub<MetricsServiceBlockingStub> {
     * Returns the values of all the gauges that are currently being maintained by
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  io.grpc.testing.integration.Metrics.EmptyMessage.getDefaultInstance()))
  /**
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Metrics.GaugeRequest, io.grpc.testing.integration.Metrics.GaugeResponse>newBuilder()
    io.grpc.ServiceDescriptor result = serviceDescriptor;
     * Returns the values of all the gauges that are currently being maintained by
      fullMethodName = SERVICE_NAME + '/' + "GetAllGauges",
            new MethodHandlers<
        .addMethod(
package io.grpc.testing.integration;
    public void getAllGauges(io.grpc.testing.integration.Metrics.EmptyMessage request,
      this.serviceImpl = serviceImpl;
    return result;
      super(channel, callOptions);
        }
      synchronized (MetricsServiceGrpc.class) {
   */
     * </pre>
          getChannel(), getGetAllGaugesMethod(), getCallOptions(), request);
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   * Creates a new blocking-style stub that supports all types of calls on the service
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Metrics.GaugeRequest, io.grpc.testing.integration.Metrics.GaugeResponse> getGetGaugeMethod;
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {

      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
        @java.lang.Override
  public static MetricsServiceBlockingStub newBlockingStub(
     * </pre>
    }
      new io.grpc.stub.AbstractStub.StubFactory<MetricsServiceBlockingStub>() {

  public static MetricsServiceStub newStub(io.grpc.Channel channel) {
        io.grpc.stub.StreamObserver<Resp> responseObserver) {

        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Metrics.GaugeResponse> responseObserver) {
  /**
  }


     * <pre>

    }
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Metrics.EmptyMessage,
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Metrics.GaugeResponse> responseObserver) {
      io.grpc.testing.integration.Metrics.GaugeResponse> getGetAllGaugesMethod() {
public final class MetricsServiceGrpc {
                  io.grpc.testing.integration.Metrics.GaugeRequest.getDefaultInstance()))
        .build();
  }
  }
    default void getGauge(io.grpc.testing.integration.Metrics.GaugeRequest request,
        @java.lang.Override
      };
      implements io.grpc.BindableService, AsyncService {
    private final int methodId;

    public void getGauge(io.grpc.testing.integration.Metrics.GaugeRequest request,
     * the service
      new io.grpc.stub.AbstractStub.StubFactory<MetricsServiceStub>() {
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
      extends io.grpc.stub.AbstractBlockingStub<MetricsServiceBlockingV2Stub> {


    protected MetricsServiceStub build(
  @io.grpc.stub.annotations.RpcMethod(
   * A stub to allow clients to do synchronous rpc calls to service MetricsService.
  /**

    }
        }
      extends io.grpc.stub.AbstractFutureStub<MetricsServiceFutureStub> {
      this.methodId = methodId;

     * <pre>
        @java.lang.Override
     * the service
      new io.grpc.stub.AbstractStub.StubFactory<MetricsServiceBlockingV2Stub>() {
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetGauge"))
   * Base class for the server implementation of the service MetricsService.
  /**
          return new MetricsServiceBlockingV2Stub(channel, callOptions);
          getChannel().newCall(getGetGaugeMethod(), getCallOptions()), request);
      requestType = io.grpc.testing.integration.Metrics.EmptyMessage.class,
              io.grpc.testing.integration.Metrics.GaugeResponse>(
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
              .build();
    protected MetricsServiceFutureStub build(
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetAllGauges"))
      responseType = io.grpc.testing.integration.Metrics.GaugeResponse.class,
  // Static method descriptors that strictly reflect the proto.
              .build();
     * Returns the value of one gauge
        }
      return new MetricsServiceBlockingV2Stub(channel, callOptions);
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    }
  /**
                  io.grpc.testing.integration.Metrics.GaugeResponse.getDefaultInstance()))
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    }
            new MethodHandlers<
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Metrics.EmptyMessage,
     * <pre>
        default:
    io.grpc.stub.AbstractStub.StubFactory<MetricsServiceBlockingStub> factory =
  }
     * Returns the value of one gauge
   */
     */

  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Metrics.GaugeRequest,
              io.grpc.testing.integration.Metrics.EmptyMessage,
    private MetricsServiceStub(
   */

        result = serviceDescriptor;
              .setSampledToLocalTracing(true)
          return new MetricsServiceStub(channel, callOptions);
      requestType = io.grpc.testing.integration.Metrics.GaugeRequest.class,
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())

  }

      super(channel, callOptions);
     * <pre>
          return new MetricsServiceBlockingStub(channel, callOptions);

     * <pre>
    }

              .setSampledToLocalTracing(true)
    /**
    public io.grpc.testing.integration.Metrics.GaugeResponse getGauge(io.grpc.testing.integration.Metrics.GaugeRequest request) throws io.grpc.StatusException {
      };
          getChannel().newCall(getGetAllGaugesMethod(), getCallOptions()), request, responseObserver);
          serviceImpl.getGauge((io.grpc.testing.integration.Metrics.GaugeRequest) request,
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
   */
      io.grpc.Channel channel) {
    if ((getGetAllGaugesMethod = MetricsServiceGrpc.getGetAllGaugesMethod) == null) {
      };
    MethodHandlers(AsyncService serviceImpl, int methodId) {

      switch (methodId) {
     */

     * </pre>
              .addMethod(getGetAllGaugesMethod())

      extends io.grpc.stub.AbstractAsyncStub<MetricsServiceStub> {
    }
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Metrics.GaugeResponse> responseObserver) {

      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
  public static final class MetricsServiceFutureStub
    /**
  private MetricsServiceGrpc() {}
      };
      new io.grpc.stub.AbstractStub.StubFactory<MetricsServiceFutureStub>() {
          getChannel(), getGetAllGaugesMethod(), getCallOptions(), request);
 */
      synchronized (MetricsServiceGrpc.class) {
  }
    private MetricsServiceBlockingStub(
    @java.lang.SuppressWarnings("unchecked")
    private final AsyncService serviceImpl;
    }
  public static final class MetricsServiceStub
        .addMethod(
  }
    }
     */
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * <pre>
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Metrics.GaugeResponse>) responseObserver);
    io.grpc.stub.AbstractStub.StubFactory<MetricsServiceStub> factory =
    @java.lang.Override
      return io.grpc.stub.ClientCalls.futureUnaryCall(
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
      }
    default void getAllGauges(io.grpc.testing.integration.Metrics.EmptyMessage request,
        }
    /**
    }

     * <pre>
      io.grpc.testing.integration.Metrics.GaugeResponse> getGetGaugeMethod() {
      return new MetricsServiceFutureStub(channel, callOptions);
     * the service
    }
        io.grpc.testing.integration.Metrics.EmptyMessage request) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetAllGaugesMethod(), responseObserver);
      return MetricsServiceGrpc.bindService(this);
   */
    if ((getGetGaugeMethod = MetricsServiceGrpc.getGetGaugeMethod) == null) {
  public static final class MetricsServiceBlockingStub
          getChannel(), getGetGaugeMethod(), getCallOptions(), request);
          throw new AssertionError();
  public static MetricsServiceFutureStub newFutureStub(

    protected MetricsServiceBlockingStub build(
  public static abstract class MetricsServiceImplBase
        if ((getGetAllGaugesMethod = MetricsServiceGrpc.getGetAllGaugesMethod) == null) {
      }
  private static final class MethodHandlers<Req, Resp> implements
        }
      return new MetricsServiceBlockingStub(channel, callOptions);
   */

    }

      fullMethodName = SERVICE_NAME + '/' + "GetGauge",
    }
    io.grpc.stub.AbstractStub.StubFactory<MetricsServiceFutureStub> factory =
          MetricsServiceGrpc.getGetAllGaugesMethod = getGetAllGaugesMethod =

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        if ((getGetGaugeMethod = MetricsServiceGrpc.getGetGaugeMethod) == null) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
  public static MetricsServiceBlockingV2Stub newBlockingV2Stub(
    /**
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.Metrics.GaugeResponse> getGauge(
        if (result == null) {
                service, METHODID_GET_GAUGE)))
  }
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Metrics.EmptyMessage, io.grpc.testing.integration.Metrics.GaugeResponse> getGetAllGaugesMethod;
    /**
          getGetGaugeMethod(),
    }
     * Returns the values of all the gauges that are currently being maintained by
    }
  /**
          break;
import static io.grpc.MethodDescriptor.generateFullMethodName;
    private MetricsServiceBlockingV2Stub(
          MetricsServiceGrpc.getGetGaugeMethod = getGetGaugeMethod =
     */
      responseType = io.grpc.testing.integration.Metrics.GaugeResponse.class,
    /**
          break;
  private static final int METHODID_GET_ALL_GAUGES = 0;
          getChannel(), getGetGaugeMethod(), getCallOptions(), request);

      }
    @java.lang.Override
