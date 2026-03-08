        case METHODID_STREAM_RATE_LIMIT_QUOTAS:
    }

   * </pre>
  /**
  }
   * <pre>
              .build();
   * A stub to allow clients to do limited synchronous rpc calls to service RateLimitQuotaService.
        @java.lang.Override
    MethodHandlers(AsyncService serviceImpl, int methodId) {
     * </pre>
  /**
  }
    protected RateLimitQuotaServiceBlockingV2Stub build(
    }

                  io.envoyproxy.envoy.service.rate_limit_quota.v3.RateLimitQuotaUsageReports.getDefaultInstance()))
      io.envoyproxy.envoy.service.rate_limit_quota.v3.RateLimitQuotaResponse> getStreamRateLimitQuotasMethod() {
   * Base class for the server implementation of the service RateLimitQuotaService.
package io.envoyproxy.envoy.service.rate_limit_quota.v3;
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   */
          return new RateLimitQuotaServiceFutureStub(channel, callOptions);
   */
   * <pre>
    @java.lang.Override

    io.grpc.stub.AbstractStub.StubFactory<RateLimitQuotaServiceBlockingStub> factory =
    protected RateLimitQuotaServiceFutureStub build(
        result = serviceDescriptor;
        default:
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      extends RateLimitQuotaServiceBaseDescriptorSupplier {
}
import static io.grpc.MethodDescriptor.generateFullMethodName;
  /**
/**
                  io.envoyproxy.envoy.service.rate_limit_quota.v3.RateLimitQuotaResponse.getDefaultInstance()))
  public interface AsyncService {
  public static final class RateLimitQuotaServiceBlockingStub
   * </pre>
      switch (methodId) {
   * </pre>
      super(channel, callOptions);
  // Static method descriptors that strictly reflect the proto.
      this.methodName = methodName;
   * Creates a new async stub that supports all call types for the service
  public static abstract class RateLimitQuotaServiceImplBase
        @java.lang.Override
     * and the server asynchronously responding with the assignments.
        .build();
        }
    private RateLimitQuotaServiceFutureStub(
    io.grpc.ServiceDescriptor result = serviceDescriptor;
public final class RateLimitQuotaServiceGrpc {
    }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
 */
      new io.grpc.stub.AbstractStub.StubFactory<RateLimitQuotaServiceBlockingStub>() {
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
      };
        io.grpc.stub.StreamObserver<io.envoyproxy.envoy.service.rate_limit_quota.v3.RateLimitQuotaResponse> responseObserver) {
      super(channel, callOptions);
              io.envoyproxy.envoy.service.rate_limit_quota.v3.RateLimitQuotaUsageReports,
    }
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
              .build();

   * A stub to allow clients to do synchronous rpc calls to service RateLimitQuotaService.
        }
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
        public RateLimitQuotaServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
              .addMethod(getStreamRateLimitQuotasMethod())
     * <pre>

    RateLimitQuotaServiceBaseDescriptorSupplier() {}
      }
    @java.lang.Override
    }

    default io.grpc.stub.StreamObserver<io.envoyproxy.envoy.service.rate_limit_quota.v3.RateLimitQuotaUsageReports> streamRateLimitQuotas(
    RateLimitQuotaServiceFileDescriptorSupplier() {}
   */

    private RateLimitQuotaServiceBlockingV2Stub(
    return result;
    /**
  /**
              .setSchemaDescriptor(new RateLimitQuotaServiceMethodDescriptorSupplier("StreamRateLimitQuotas"))
  private static abstract class RateLimitQuotaServiceBaseDescriptorSupplier
    io.grpc.stub.AbstractStub.StubFactory<RateLimitQuotaServiceBlockingV2Stub> factory =
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
     * </pre>
      return new RateLimitQuotaServiceBlockingStub(channel, callOptions);
  /**
    if ((getStreamRateLimitQuotasMethod = RateLimitQuotaServiceGrpc.getStreamRateLimitQuotasMethod) == null) {

      io.grpc.Channel channel) {
    public io.grpc.stub.StreamObserver<io.envoyproxy.envoy.service.rate_limit_quota.v3.RateLimitQuotaUsageReports> streamRateLimitQuotas(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        public RateLimitQuotaServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

  /**

  public static RateLimitQuotaServiceStub newStub(io.grpc.Channel channel) {
  private static final class RateLimitQuotaServiceFileDescriptorSupplier
    @java.lang.SuppressWarnings("unchecked")
  }
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
      implements io.grpc.BindableService, AsyncService {
    }
   */
   * Defines the Rate Limit Quota Service (RLQS).
      return io.grpc.stub.ClientCalls.blockingBidiStreamingCall(
   */
      };
  }
              .setSchemaDescriptor(new RateLimitQuotaServiceFileDescriptorSupplier())
        public RateLimitQuotaServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    @java.lang.Override
              io.grpc.MethodDescriptor.<io.envoyproxy.envoy.service.rate_limit_quota.v3.RateLimitQuotaUsageReports, io.envoyproxy.envoy.service.rate_limit_quota.v3.RateLimitQuotaResponse>newBuilder()
      }
      new io.grpc.stub.AbstractStub.StubFactory<RateLimitQuotaServiceFutureStub>() {
    RateLimitQuotaServiceMethodDescriptorSupplier(java.lang.String methodName) {
  public static final java.lang.String SERVICE_NAME = "envoy.service.rate_limit_quota.v3.RateLimitQuotaService";
      new io.grpc.stub.AbstractStub.StubFactory<RateLimitQuotaServiceBlockingV2Stub>() {
   * </pre>
  public static RateLimitQuotaServiceBlockingStub newBlockingStub(
  }
  public static final class RateLimitQuotaServiceFutureStub
    private final int methodId;
    return RateLimitQuotaServiceBlockingV2Stub.newStub(factory, channel);
      requestType = io.envoyproxy.envoy.service.rate_limit_quota.v3.RateLimitQuotaUsageReports.class,
    private RateLimitQuotaServiceBlockingStub(
    private RateLimitQuotaServiceStub(

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

   * A stub to allow clients to do asynchronous rpc calls to service RateLimitQuotaService.
      return getFileDescriptor().findServiceByName("RateLimitQuotaService");
    io.grpc.stub.AbstractStub.StubFactory<RateLimitQuotaServiceStub> factory =
    }
  }
    }
    /**
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      extends io.grpc.stub.AbstractFutureStub<RateLimitQuotaServiceFutureStub> {
    protected RateLimitQuotaServiceStub build(
        if ((getStreamRateLimitQuotasMethod = RateLimitQuotaServiceGrpc.getStreamRateLimitQuotasMethod) == null) {
    }
   * Defines the Rate Limit Quota Service (RLQS).
   * Defines the Rate Limit Quota Service (RLQS).
      return new RateLimitQuotaServiceStub(channel, callOptions);
    return RateLimitQuotaServiceBlockingStub.newStub(factory, channel);
    }
    }
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
      super(channel, callOptions);
          return new RateLimitQuotaServiceBlockingV2Stub(channel, callOptions);
              io.envoyproxy.envoy.service.rate_limit_quota.v3.RateLimitQuotaResponse>(

  }
    @java.lang.Override
 * <pre>
      };


  }
      this.methodId = methodId;

      switch (methodId) {
      return new RateLimitQuotaServiceFutureStub(channel, callOptions);


  }
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
        .addMethod(
   */
      synchronized (RateLimitQuotaServiceGrpc.class) {
    io.grpc.MethodDescriptor<io.envoyproxy.envoy.service.rate_limit_quota.v3.RateLimitQuotaUsageReports, io.envoyproxy.envoy.service.rate_limit_quota.v3.RateLimitQuotaResponse> getStreamRateLimitQuotasMethod;
          getStreamRateLimitQuotasMethod(),
   */
      return RateLimitQuotaServiceGrpc.bindService(this);
   * Defines the Rate Limit Quota Service (RLQS).
   * Defines the Rate Limit Quota Service (RLQS).
  private static volatile io.grpc.MethodDescriptor<io.envoyproxy.envoy.service.rate_limit_quota.v3.RateLimitQuotaUsageReports,

              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StreamRateLimitQuotas"))
      extends io.grpc.stub.AbstractBlockingStub<RateLimitQuotaServiceBlockingV2Stub> {
     * and the server asynchronously responding with the assignments.
    @java.lang.Override
     * <pre>
      io.envoyproxy.envoy.service.rate_limit_quota.v3.RateLimitQuotaResponse> getStreamRateLimitQuotasMethod;
   */
      new io.grpc.stub.AbstractStub.StubFactory<RateLimitQuotaServiceStub>() {

            new MethodHandlers<

    }
      synchronized (RateLimitQuotaServiceGrpc.class) {
    io.grpc.stub.AbstractStub.StubFactory<RateLimitQuotaServiceFutureStub> factory =
  }

   */
          RateLimitQuotaServiceGrpc.getStreamRateLimitQuotasMethod = getStreamRateLimitQuotasMethod =
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
  }

          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.streamRateLimitQuotas(
  public static final class RateLimitQuotaServiceStub
        }
      extends io.grpc.stub.AbstractBlockingStub<RateLimitQuotaServiceBlockingStub> {
          throw new AssertionError();
  private static final class RateLimitQuotaServiceMethodDescriptorSupplier
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    @java.lang.Override
        }
    protected RateLimitQuotaServiceBlockingStub build(
     * Main communication channel: the data plane sends usage reports to the RLQS server,

    public io.grpc.stub.BlockingClientCall<io.envoyproxy.envoy.service.rate_limit_quota.v3.RateLimitQuotaUsageReports, io.envoyproxy.envoy.service.rate_limit_quota.v3.RateLimitQuotaResponse>

        public RateLimitQuotaServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    }
   * <pre>
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  /**
    }
    /**
    return RateLimitQuotaServiceFutureStub.newStub(factory, channel);
      return io.envoyproxy.envoy.service.rate_limit_quota.v3.RlqsProto.getDescriptor();
   * <pre>
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * <pre>
  public static RateLimitQuotaServiceBlockingV2Stub newBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

  }
  /**
     * and the server asynchronously responding with the assignments.
    }
     * Main communication channel: the data plane sends usage reports to the RLQS server,
    }

    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
  @io.grpc.stub.annotations.RpcMethod(
  public static io.grpc.MethodDescriptor<io.envoyproxy.envoy.service.rate_limit_quota.v3.RateLimitQuotaUsageReports,
    }
  }
    }
      }
  }
        streamRateLimitQuotas() {
              .setSampledToLocalTracing(true)
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service

    private final AsyncService serviceImpl;
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
    @java.lang.Override
     * Main communication channel: the data plane sends usage reports to the RLQS server,
      this.serviceImpl = serviceImpl;
  private static final int METHODID_STREAM_RATE_LIMIT_QUOTAS = 0;
   */
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getStreamRateLimitQuotasMethod(), responseObserver);
  /**

    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
      return getServiceDescriptor().findMethodByName(methodName);
   * </pre>
        @java.lang.Override
  }


  public static RateLimitQuotaServiceFutureStub newFutureStub(
        default:
   * A stub to allow clients to do ListenableFuture-style rpc calls to service RateLimitQuotaService.
          return new RateLimitQuotaServiceStub(channel, callOptions);

    @java.lang.Override
      return new RateLimitQuotaServiceBlockingV2Stub(channel, callOptions);
   * Creates a new blocking-style stub that supports all types of calls on the service
    }
    if (result == null) {
      io.grpc.Channel channel) {
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
        io.grpc.stub.StreamObserver<Resp> responseObserver) {

      };
        @java.lang.Override
        if (result == null) {
     */
    return RateLimitQuotaServiceStub.newStub(factory, channel);
  private static final class MethodHandlers<Req, Resp> implements
        io.grpc.stub.StreamObserver<io.envoyproxy.envoy.service.rate_limit_quota.v3.RateLimitQuotaResponse> responseObserver) {
          throw new AssertionError();
      super(channel, callOptions);
  private RateLimitQuotaServiceGrpc() {}
      io.grpc.Channel channel) {
    @java.lang.Override
@io.grpc.stub.annotations.GrpcGenerated
     */

                service, METHODID_STREAM_RATE_LIMIT_QUOTAS)))
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
        }
      extends io.grpc.stub.AbstractAsyncStub<RateLimitQuotaServiceStub> {
    }
    public io.grpc.stub.StreamObserver<Req> invoke(
      fullMethodName = SERVICE_NAME + '/' + "StreamRateLimitQuotas",
          getChannel(), getStreamRateLimitQuotasMethod(), getCallOptions());
     */
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
              (io.grpc.stub.StreamObserver<io.envoyproxy.envoy.service.rate_limit_quota.v3.RateLimitQuotaResponse>) responseObserver);
    @java.lang.SuppressWarnings("unchecked")
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
     * </pre>
      responseType = io.envoyproxy.envoy.service.rate_limit_quota.v3.RateLimitQuotaResponse.class,
      }
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
          getChannel().newCall(getStreamRateLimitQuotasMethod(), getCallOptions()), responseObserver);
    }
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
          return new RateLimitQuotaServiceBlockingStub(channel, callOptions);

      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      extends RateLimitQuotaServiceBaseDescriptorSupplier
        }
   * <pre>
 * </pre>
   * Defines the Rate Limit Quota Service (RLQS).

  /**

    private final java.lang.String methodName;
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   * <pre>
  }
  public static final class RateLimitQuotaServiceBlockingV2Stub
 * Defines the Rate Limit Quota Service (RLQS).
  }


   * </pre>
    return getStreamRateLimitQuotasMethod;
