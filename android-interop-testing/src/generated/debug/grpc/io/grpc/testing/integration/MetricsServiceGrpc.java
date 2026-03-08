    MethodHandlers(AsyncService serviceImpl, int methodId) {
  }
      fullMethodName = SERVICE_NAME + '/' + "GetGauge",
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.Metrics.GaugeResponse> getGauge(
  /**
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
   * A stub to allow clients to do ListenableFuture-style rpc calls to service MetricsService.
          MetricsServiceGrpc.getGetGaugeMethod = getGetGaugeMethod =
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Metrics.EmptyMessage,
     */
          break;
  }
   */
package io.grpc.testing.integration;

      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
  private static final int METHODID_GET_ALL_GAUGES = 0;
      extends io.grpc.stub.AbstractBlockingStub<MetricsServiceBlockingV2Stub> {
     * </pre>
    }
import static io.grpc.MethodDescriptor.generateFullMethodName;

      return io.grpc.stub.ClientCalls.futureUnaryCall(
    public io.grpc.stub.StreamObserver<Req> invoke(
     */
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          getGetGaugeMethod(),

     * <pre>
          getChannel(), getGetAllGaugesMethod(), getCallOptions(), request);
        if ((getGetAllGaugesMethod = MetricsServiceGrpc.getGetAllGaugesMethod) == null) {
    @java.lang.SuppressWarnings("unchecked")
    protected MetricsServiceStub build(
              .build();
  /**
      };
   */
  }
  }
  public static MetricsServiceStub newStub(io.grpc.Channel channel) {

    }
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
                  io.grpc.testing.integration.Metrics.GaugeRequest.getDefaultInstance()))
    @java.lang.Override
   */
          serviceImpl.getGauge((io.grpc.testing.integration.Metrics.GaugeRequest) request,
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetAllGauges"))
    return MetricsServiceBlockingV2Stub.newStub(factory, channel);
          return new MetricsServiceStub(channel, callOptions);
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
    if ((getGetAllGaugesMethod = MetricsServiceGrpc.getGetAllGaugesMethod) == null) {
      new io.grpc.stub.AbstractStub.StubFactory<MetricsServiceFutureStub>() {
 */
    io.grpc.ServiceDescriptor result = serviceDescriptor;
        .build();
   */
  /**
      synchronized (MetricsServiceGrpc.class) {
  public static MetricsServiceFutureStub newFutureStub(
  public static final java.lang.String SERVICE_NAME = "grpc.testing.MetricsService";
      responseType = io.grpc.testing.integration.Metrics.GaugeResponse.class,
      super(channel, callOptions);
     */
        public MetricsServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return io.grpc.stub.ClientCalls.blockingV2ServerStreamingCall(
          MetricsServiceGrpc.getGetAllGaugesMethod = getGetAllGaugesMethod =
    }
     * Returns the values of all the gauges that are currently being maintained by
          getChannel().newCall(getGetAllGaugesMethod(), getCallOptions()), request, responseObserver);
     */
    private MetricsServiceStub(
    }
    public java.util.Iterator<io.grpc.testing.integration.Metrics.GaugeResponse> getAllGauges(

  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Metrics.EmptyMessage,
    default void getAllGauges(io.grpc.testing.integration.Metrics.EmptyMessage request,

      io.grpc.testing.integration.Metrics.GaugeResponse> getGetGaugeMethod;
    return MetricsServiceBlockingStub.newStub(factory, channel);
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
     * <pre>
                  io.grpc.testing.integration.Metrics.GaugeResponse.getDefaultInstance()))


          getGetAllGaugesMethod(),
    private MetricsServiceFutureStub(
    return MetricsServiceStub.newStub(factory, channel);
@io.grpc.stub.annotations.GrpcGenerated
    }
    default void getGauge(io.grpc.testing.integration.Metrics.GaugeRequest request,

        case METHODID_GET_GAUGE:
      };
  public interface AsyncService {

    public void getGauge(io.grpc.testing.integration.Metrics.GaugeRequest request,
      synchronized (MetricsServiceGrpc.class) {
  }
    }

      }
  }
      }
      return new MetricsServiceFutureStub(channel, callOptions);
  }
      io.grpc.testing.integration.Metrics.GaugeResponse> getGetAllGaugesMethod() {
  /**
  /**
   */
      super(channel, callOptions);
  }
        io.grpc.testing.integration.Metrics.EmptyMessage request) {
  public static final class MetricsServiceBlockingV2Stub
  private static final int METHODID_GET_GAUGE = 1;
public final class MetricsServiceGrpc {
     * Returns the value of one gauge
      return new MetricsServiceBlockingV2Stub(channel, callOptions);
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
    protected MetricsServiceBlockingV2Stub build(
     * <pre>
        }
                service, METHODID_GET_GAUGE)))
        .addMethod(
    }
          throw new AssertionError();
    /**
          break;
      io.grpc.Channel channel) {
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Metrics.GaugeRequest,
        public MetricsServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   * Base class for the server implementation of the service MetricsService.
        }

    /**
    private MetricsServiceBlockingV2Stub(
}
          throw new AssertionError();
          return new MetricsServiceBlockingStub(channel, callOptions);
     * <pre>
     */
              .addMethod(getGetAllGaugesMethod())
    return MetricsServiceFutureStub.newStub(factory, channel);
  public static final class MetricsServiceStub
      return new MetricsServiceBlockingStub(channel, callOptions);
        default:

   */
     * </pre>
    }
    @java.lang.Override
          getChannel().newCall(getGetGaugeMethod(), getCallOptions()), request, responseObserver);
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      this.methodId = methodId;
      implements io.grpc.BindableService, AsyncService {
    private final AsyncService serviceImpl;
    }

    }
          getChannel(), getGetGaugeMethod(), getCallOptions(), request);
  /**
     * </pre>
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
                  io.grpc.testing.integration.Metrics.EmptyMessage.getDefaultInstance()))

  @io.grpc.stub.annotations.RpcMethod(

    @java.lang.Override
     * Returns the value of one gauge
     * </pre>
      io.grpc.testing.integration.Metrics.GaugeResponse> getGetGaugeMethod() {
              .addMethod(getGetGaugeMethod())
        @java.lang.Override
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    }
      return new MetricsServiceStub(channel, callOptions);
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Metrics.GaugeResponse>) responseObserver);
  }
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Metrics.GaugeResponse> responseObserver) {
   * A stub to allow clients to do asynchronous rpc calls to service MetricsService.
          serviceImpl.getAllGauges((io.grpc.testing.integration.Metrics.EmptyMessage) request,
      requestType = io.grpc.testing.integration.Metrics.EmptyMessage.class,
     * <pre>
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Metrics.GaugeRequest,
    if ((getGetGaugeMethod = MetricsServiceGrpc.getGetGaugeMethod) == null) {
   * Creates a new blocking-style stub that supports all types of calls on the service
     * Returns the values of all the gauges that are currently being maintained by
              io.grpc.testing.integration.Metrics.EmptyMessage,

    }
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Metrics.GaugeResponse>) responseObserver);
    @java.lang.Override
      new io.grpc.stub.AbstractStub.StubFactory<MetricsServiceStub>() {
      fullMethodName = SERVICE_NAME + '/' + "GetAllGauges",

    /**
      };
  /**
    public io.grpc.testing.integration.Metrics.GaugeResponse getGauge(io.grpc.testing.integration.Metrics.GaugeRequest request) {
   */
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
    /**
  /**
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)

    io.grpc.stub.AbstractStub.StubFactory<MetricsServiceBlockingStub> factory =
        @java.lang.Override

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.stub.AbstractStub.StubFactory<MetricsServiceStub> factory =
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Metrics.EmptyMessage, io.grpc.testing.integration.Metrics.GaugeResponse> getGetAllGaugesMethod;
        public MetricsServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
              .build();
      switch (methodId) {
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,

    /**
              .setSampledToLocalTracing(true)
      super(channel, callOptions);
        if ((getGetGaugeMethod = MetricsServiceGrpc.getGetGaugeMethod) == null) {
      super(channel, callOptions);
      io.grpc.stub.ClientCalls.asyncUnaryCall(
     * the service
  }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    }
      }
      io.grpc.Channel channel) {
          io.grpc.stub.ServerCalls.asyncUnaryCall(
  private static final class MethodHandlers<Req, Resp> implements

      responseType = io.grpc.testing.integration.Metrics.GaugeResponse.class,
    io.grpc.stub.AbstractStub.StubFactory<MetricsServiceFutureStub> factory =

          return new MetricsServiceFutureStub(channel, callOptions);
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetGaugeMethod(), responseObserver);
        @java.lang.Override
          getChannel().newCall(getGetGaugeMethod(), getCallOptions()), request);
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
  /**
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
     * <pre>
      extends io.grpc.stub.AbstractAsyncStub<MetricsServiceStub> {
   */
  }
        default:
        @java.lang.Override
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
      }
     */
        case METHODID_GET_ALL_GAUGES:

  }
    protected MetricsServiceBlockingStub build(
        .addMethod(
    }
      io.grpc.testing.integration.Metrics.GaugeResponse> getGetAllGaugesMethod;
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    protected MetricsServiceFutureStub build(

              .build();
      };
     * </pre>
  public static MetricsServiceBlockingV2Stub newBlockingV2Stub(
      requestType = io.grpc.testing.integration.Metrics.GaugeRequest.class,

    /**
      new io.grpc.stub.AbstractStub.StubFactory<MetricsServiceBlockingStub>() {
    public void getAllGauges(io.grpc.testing.integration.Metrics.EmptyMessage request,
     * Returns the value of one gauge
  public static abstract class MetricsServiceImplBase
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      synchronized (MetricsServiceGrpc.class) {
    private MetricsServiceBlockingStub(
        }
    io.grpc.stub.AbstractStub.StubFactory<MetricsServiceBlockingV2Stub> factory =
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
              io.grpc.testing.integration.Metrics.GaugeResponse>(
          getChannel(), getGetGaugeMethod(), getCallOptions(), request);
     * </pre>

                  io.grpc.testing.integration.Metrics.GaugeResponse.getDefaultInstance()))
    @java.lang.SuppressWarnings("unchecked")

              io.grpc.testing.integration.Metrics.GaugeRequest,
     * <pre>
  /**
    }
    /**
    }
     * <pre>
        public MetricsServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     */

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    /**
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
    if (result == null) {
  }

    @java.lang.Override
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Metrics.GaugeRequest, io.grpc.testing.integration.Metrics.GaugeResponse>newBuilder()
        }
        }
    }

        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Metrics.GaugeResponse> responseObserver) {
     * the service
     * the service
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
          return new MetricsServiceBlockingV2Stub(channel, callOptions);
    }

     * Returns the value of one gauge

  public static final class MetricsServiceBlockingStub
   * A stub to allow clients to do limited synchronous rpc calls to service MetricsService.
  private MetricsServiceGrpc() {}
    return getGetGaugeMethod;
              io.grpc.testing.integration.Metrics.GaugeResponse>(
   */
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
    }
      switch (methodId) {
    /**
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetGauge"))

/**

     * the service

     * <pre>
     * </pre>
        getAllGauges(io.grpc.testing.integration.Metrics.EmptyMessage request) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetAllGaugesMethod(), responseObserver);
    public io.grpc.stub.BlockingClientCall<?, io.grpc.testing.integration.Metrics.GaugeResponse>
  public static MetricsServiceBlockingStub newBlockingStub(
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Metrics.EmptyMessage, io.grpc.testing.integration.Metrics.GaugeResponse>newBuilder()
            new MethodHandlers<
    return getGetAllGaugesMethod;
    }
     * Returns the value of one gauge

  // Static method descriptors that strictly reflect the proto.
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Metrics.GaugeResponse> responseObserver) {

        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Metrics.GaugeResponse> responseObserver) {
    }
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
                service, METHODID_GET_ALL_GAUGES)))
      }
      this.serviceImpl = serviceImpl;
        }
    public io.grpc.testing.integration.Metrics.GaugeResponse getGauge(io.grpc.testing.integration.Metrics.GaugeRequest request) throws io.grpc.StatusException {
      return MetricsServiceGrpc.bindService(this);
  }
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
    }
      extends io.grpc.stub.AbstractFutureStub<MetricsServiceFutureStub> {
              .setSampledToLocalTracing(true)
   */
     * </pre>
    }
     * Returns the values of all the gauges that are currently being maintained by
    private final int methodId;
          getChannel(), getGetAllGaugesMethod(), getCallOptions(), request);
    return result;
  @io.grpc.stub.annotations.RpcMethod(
  public static final class MetricsServiceFutureStub
      new io.grpc.stub.AbstractStub.StubFactory<MetricsServiceBlockingV2Stub>() {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        result = serviceDescriptor;
    @java.lang.Override
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Metrics.GaugeRequest, io.grpc.testing.integration.Metrics.GaugeResponse> getGetGaugeMethod;
     * </pre>
      io.grpc.Channel channel) {
      extends io.grpc.stub.AbstractBlockingStub<MetricsServiceBlockingStub> {
     * Returns the values of all the gauges that are currently being maintained by
   * A stub to allow clients to do synchronous rpc calls to service MetricsService.
     */


   * Creates a new async stub that supports all call types for the service
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  }
     */
        io.grpc.testing.integration.Metrics.GaugeRequest request) {
        if (result == null) {
        }
