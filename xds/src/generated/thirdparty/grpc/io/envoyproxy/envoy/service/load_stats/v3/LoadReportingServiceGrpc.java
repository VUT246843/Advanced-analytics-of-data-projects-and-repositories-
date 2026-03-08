     * Independently, Envoy will initiate a StreamLoadStats bidi stream with a
      return new LoadReportingServiceBlockingV2Stub(channel, callOptions);
      }
     * server. For receiving LB assignments, the steps are:
  /**
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      io.grpc.Channel channel) {
      io.grpc.Channel channel) {
    public io.grpc.stub.StreamObserver<io.envoyproxy.envoy.service.load_stats.v3.LoadStatsRequest> streamLoadStats(
  }
          return new LoadReportingServiceFutureStub(channel, callOptions);
    @java.lang.Override
      this.methodId = methodId;

     *    to balance.

        streamLoadStats() {
  /**
     *    based on intra-zone LbPolicy. This information comes from the above
      }
     *    assignment destined for each zone Envoys are located in. Goto 2.

   */
package io.envoyproxy.envoy.service.load_stats.v3;
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
     *    name&gt; with ASCII representation of EndpointLoadMetricStats.
     *    from around the world, computes global assignment and prepares traffic
   */
          LoadReportingServiceGrpc.getStreamLoadStatsMethod = getStreamLoadStatsMethod =
        case METHODID_STREAM_LOAD_STATS:
  public static abstract class LoadReportingServiceImplBase
    }
  public static LoadReportingServiceFutureStub newFutureStub(
    @java.lang.Override
     *    {Stream,Fetch}Endpoints.
  }
        if (result == null) {
              io.grpc.MethodDescriptor.<io.envoyproxy.envoy.service.load_stats.v3.LoadStatsRequest, io.envoyproxy.envoy.service.load_stats.v3.LoadStatsResponse>newBuilder()
              .addMethod(getStreamLoadStatsMethod())


    MethodHandlers(AsyncService serviceImpl, int methodId) {
  public interface AsyncService {
     * Advanced API to allow for multi-dimensional load balancing by remote
     * Independently, Envoy will initiate a StreamLoadStats bidi stream with a
     */
  public static final java.lang.String SERVICE_NAME = "envoy.service.load_stats.v3.LoadReportingService";
     *    {Stream,Fetch}Endpoints.
   * Base class for the server implementation of the service LoadReportingService.
      io.grpc.Channel channel) {
     * 5. When the timer of load_reporting_interval expires, Envoy sends new
  }
   * Creates a new blocking-style stub that supports all types of calls on the service
    return LoadReportingServiceStub.newStub(factory, channel);
  // Static method descriptors that strictly reflect the proto.
    return getStreamLoadStatsMethod;
    }
     *    based on per-zone weights and/or per-instance weights (if specified)
  }
      extends io.grpc.stub.AbstractAsyncStub<LoadReportingServiceStub> {
    @java.lang.SuppressWarnings("unchecked")
              (io.grpc.stub.StreamObserver<io.envoyproxy.envoy.service.load_stats.v3.LoadStatsResponse>) responseObserver);
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
    public io.grpc.stub.StreamObserver<Req> invoke(
     * 3. When upstream hosts reply, they optionally add header &lt;define header
    }
      };

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
        @java.lang.Override
     * management server:
     *    stats Envoy maintains by itself (total_requests, rpc_errors etc.) as
    }
     *    {Stream,Fetch}Endpoints.

    private LoadReportingServiceBlockingStub(
        public LoadReportingServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * Advanced API to allow for multi-dimensional load balancing by remote
        public LoadReportingServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LoadReportingServiceStub(channel, callOptions);
      new io.grpc.stub.AbstractStub.StubFactory<LoadReportingServiceStub>() {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  /**
      extends io.grpc.stub.AbstractFutureStub<LoadReportingServiceFutureStub> {
  }
              .setSchemaDescriptor(new LoadReportingServiceFileDescriptorSupplier())
   */
  public static final class LoadReportingServiceStub
    private final int methodId;
     * 4. Envoy aggregates load reports over the period of time given to it in
  @io.grpc.stub.annotations.RpcMethod(
    @java.lang.Override
   * A stub to allow clients to do ListenableFuture-style rpc calls to service LoadReportingService.
    public io.grpc.stub.BlockingClientCall<io.envoyproxy.envoy.service.load_stats.v3.LoadStatsRequest, io.envoyproxy.envoy.service.load_stats.v3.LoadStatsResponse>
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    private final java.lang.String methodName;
    }
  public static LoadReportingServiceStub newStub(io.grpc.Channel channel) {

  public static final class LoadReportingServiceFutureStub
    io.grpc.stub.AbstractStub.StubFactory<LoadReportingServiceBlockingStub> factory =
  /**
        }
    protected LoadReportingServiceBlockingStub build(
     *    LoadStatsResponse.load_reporting_interval. This includes aggregation
      requestType = io.envoyproxy.envoy.service.load_stats.v3.LoadStatsRequest.class,

     * <pre>

      extends LoadReportingServiceBaseDescriptorSupplier

        }
  }
public final class LoadReportingServiceGrpc {

    /**
  private static final class MethodHandlers<Req, Resp> implements

        }
     * 3. When upstream hosts reply, they optionally add header &lt;define header
    private LoadReportingServiceFutureStub(
  private static abstract class LoadReportingServiceBaseDescriptorSupplier
      new io.grpc.stub.AbstractStub.StubFactory<LoadReportingServiceFutureStub>() {
    }

    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
   */
   * A stub to allow clients to do limited synchronous rpc calls to service LoadReportingService.
      this.serviceImpl = serviceImpl;
                service, METHODID_STREAM_LOAD_STATS)))
    }
     *    name&gt; with ASCII representation of EndpointLoadMetricStats.
        @java.lang.Override
    @java.lang.Override
          throw new AssertionError();
  }
   */
        public LoadReportingServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * 1. Once a connection establishes, the management server publishes a

  private LoadReportingServiceGrpc() {}
  }
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
    @java.lang.Override
      return io.envoyproxy.envoy.service.load_stats.v3.LrsProto.getDescriptor();

    private final AsyncService serviceImpl;
     *    name&gt; with ASCII representation of EndpointLoadMetricStats.
    default io.grpc.stub.StreamObserver<io.envoyproxy.envoy.service.load_stats.v3.LoadStatsRequest> streamLoadStats(
  private static final class LoadReportingServiceFileDescriptorSupplier
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(

    }
  }


    @java.lang.Override
     * 2. For each cluster, Envoy load balances incoming traffic to upstream hosts
    io.grpc.MethodDescriptor<io.envoyproxy.envoy.service.load_stats.v3.LoadStatsRequest, io.envoyproxy.envoy.service.load_stats.v3.LoadStatsResponse> getStreamLoadStatsMethod;

    }
     *    LoadStatsRequest filled with load reports for each cluster.
     * 6. The management server uses the load reports from all reported Envoys
              .build();
     * 6. The management server uses the load reports from all reported Envoys
          getStreamLoadStatsMethod(),

      return new LoadReportingServiceStub(channel, callOptions);

     *    LoadStatsResponse for all clusters it is interested in learning load
        default:
          getChannel(), getStreamLoadStatsMethod(), getCallOptions());
     *    LoadStatsResponse for all clusters it is interested in learning load
    if ((getStreamLoadStatsMethod = LoadReportingServiceGrpc.getStreamLoadStatsMethod) == null) {
     *    LoadStatsResponse.load_reporting_interval. This includes aggregation
     * Advanced API to allow for multi-dimensional load balancing by remote
          throw new AssertionError();
   */
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
 */
     * <pre>
        }
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
     *    stats about.
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
     * </pre>
        @java.lang.Override
    }
      };
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    if (result == null) {
     *    LoadStatsRequest filled with load reports for each cluster.
     *    to balance.
     *    well as load metrics from upstream hosts.
  }
   */
    }
              .setSampledToLocalTracing(true)
      }
      new io.grpc.stub.AbstractStub.StubFactory<LoadReportingServiceBlockingV2Stub>() {
      };
     * 1. Once a connection establishes, the management server publishes a
    }
  public static LoadReportingServiceBlockingV2Stub newBlockingV2Stub(


     * 2. Envoy issues a standard {Stream,Fetch}Endpoints request for the clusters
    protected LoadReportingServiceFutureStub build(
   * A stub to allow clients to do synchronous rpc calls to service LoadReportingService.
    private LoadReportingServiceBlockingV2Stub(
  /**
        @java.lang.Override
     * <pre>
    }
     *    to balance.
  public static LoadReportingServiceBlockingStub newBlockingStub(
                  io.envoyproxy.envoy.service.load_stats.v3.LoadStatsResponse.getDefaultInstance()))
     * </pre>
import static io.grpc.MethodDescriptor.generateFullMethodName;
   * A stub to allow clients to do asynchronous rpc calls to service LoadReportingService.
      super(channel, callOptions);
     *    stats Envoy maintains by itself (total_requests, rpc_errors etc.) as
  }
      io.envoyproxy.envoy.service.load_stats.v3.LoadStatsResponse> getStreamLoadStatsMethod;
     *    capacity configuration. The capacity configuration definition is
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
      responseType = io.envoyproxy.envoy.service.load_stats.v3.LoadStatsResponse.class,

     * management server:
    LoadReportingServiceMethodDescriptorSupplier(java.lang.String methodName) {
   */
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
      extends io.grpc.stub.AbstractBlockingStub<LoadReportingServiceBlockingStub> {

        public LoadReportingServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  private static final int METHODID_STREAM_LOAD_STATS = 0;
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    return LoadReportingServiceBlockingV2Stub.newStub(factory, channel);

          return new LoadReportingServiceBlockingV2Stub(channel, callOptions);

      io.envoyproxy.envoy.service.load_stats.v3.LoadStatsResponse> getStreamLoadStatsMethod() {
     * 2. Envoy issues a standard {Stream,Fetch}Endpoints request for the clusters
     *    capacity configuration. The capacity configuration definition is
              .setSchemaDescriptor(new LoadReportingServiceMethodDescriptorSupplier("StreamLoadStats"))
  private static final class LoadReportingServiceMethodDescriptorSupplier
    /**
     * server. For receiving LB assignments, the steps are:
    @java.lang.Override
      super(channel, callOptions);
              io.envoyproxy.envoy.service.load_stats.v3.LoadStatsRequest,
        default:
        io.grpc.stub.StreamObserver<io.envoyproxy.envoy.service.load_stats.v3.LoadStatsResponse> responseObserver) {
  public static final class LoadReportingServiceBlockingV2Stub

      synchronized (LoadReportingServiceGrpc.class) {
      return new LoadReportingServiceFutureStub(channel, callOptions);
      synchronized (LoadReportingServiceGrpc.class) {
   */
      switch (methodId) {
    return LoadReportingServiceBlockingStub.newStub(factory, channel);

        io.grpc.stub.StreamObserver<io.envoyproxy.envoy.service.load_stats.v3.LoadStatsResponse> responseObserver) {
    LoadReportingServiceFileDescriptorSupplier() {}

     *    based on per-zone weights and/or per-instance weights (if specified)
    return LoadReportingServiceFutureStub.newStub(factory, channel);
    @java.lang.Override
     * 5. When the timer of load_reporting_interval expires, Envoy sends new
     */
     *    assignment destined for each zone Envoys are located in. Goto 2.
    /**
     * 2. For each cluster, Envoy load balances incoming traffic to upstream hosts
   */
@io.grpc.stub.annotations.GrpcGenerated
  /**
    io.grpc.stub.AbstractStub.StubFactory<LoadReportingServiceBlockingV2Stub> factory =
              io.envoyproxy.envoy.service.load_stats.v3.LoadStatsResponse>(
  }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
     * 2. For each cluster, Envoy load balances incoming traffic to upstream hosts
  public static io.grpc.MethodDescriptor<io.envoyproxy.envoy.service.load_stats.v3.LoadStatsRequest,
        result = serviceDescriptor;
     * 2. Envoy issues a standard {Stream,Fetch}Endpoints request for the clusters
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
   * Creates a new async stub that supports all call types for the service
     *    stats about.
        .build();
     * 1, The management server is configured with per cluster/zone/load metric
     *    based on intra-zone LbPolicy. This information comes from the above
  public static final class LoadReportingServiceBlockingStub
        .addMethod(
    private LoadReportingServiceStub(
     *    LoadStatsRequest filled with load reports for each cluster.
     * 1, The management server is configured with per cluster/zone/load metric
          getChannel().newCall(getStreamLoadStatsMethod(), getCallOptions()), responseObserver);
     *    outside of the scope of this document.
    }

  }
    protected LoadReportingServiceStub build(
    }
    @java.lang.SuppressWarnings("unchecked")
     * 1. Once a connection establishes, the management server publishes a
}
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
    }
            new MethodHandlers<
     * </pre>
     *    based on per-zone weights and/or per-instance weights (if specified)
      implements io.grpc.BindableService, AsyncService {
          return new LoadReportingServiceBlockingStub(channel, callOptions);
     *    capacity configuration. The capacity configuration definition is
     * 4. Envoy aggregates load reports over the period of time given to it in
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
      extends io.grpc.stub.AbstractBlockingStub<LoadReportingServiceBlockingV2Stub> {
     */
     *    stats about.
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
     * 6. The management server uses the load reports from all reported Envoys
     *    stats Envoy maintains by itself (total_requests, rpc_errors etc.) as

    io.grpc.ServiceDescriptor result = serviceDescriptor;

          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.streamLoadStats(
     *    well as load metrics from upstream hosts.
     *    LoadStatsResponse for all clusters it is interested in learning load
  }
      return new LoadReportingServiceBlockingStub(channel, callOptions);
      return io.grpc.stub.ClientCalls.blockingBidiStreamingCall(
    io.grpc.stub.AbstractStub.StubFactory<LoadReportingServiceStub> factory =

      new io.grpc.stub.AbstractStub.StubFactory<LoadReportingServiceBlockingStub>() {
      return LoadReportingServiceGrpc.bindService(this);
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
  }

      super(channel, callOptions);
    }
      };
  /**
/**

    return result;
      switch (methodId) {
  /**
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
     *    from around the world, computes global assignment and prepares traffic
      return getFileDescriptor().findServiceByName("LoadReportingService");
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
              .build();
    @java.lang.Override
  /**
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
      extends LoadReportingServiceBaseDescriptorSupplier {
      fullMethodName = SERVICE_NAME + '/' + "StreamLoadStats",
      return getServiceDescriptor().findMethodByName(methodName);
    protected LoadReportingServiceBlockingV2Stub build(
      this.methodName = methodName;
     * management server:
    }
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
    }

     *    assignment destined for each zone Envoys are located in. Goto 2.
     * 4. Envoy aggregates load reports over the period of time given to it in
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
     *    based on intra-zone LbPolicy. This information comes from the above
     * 1, The management server is configured with per cluster/zone/load metric
     *    LoadStatsResponse.load_reporting_interval. This includes aggregation
  }
    }
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
  }
     * Independently, Envoy will initiate a StreamLoadStats bidi stream with a
                  io.envoyproxy.envoy.service.load_stats.v3.LoadStatsRequest.getDefaultInstance()))
  /**
    }
     * server. For receiving LB assignments, the steps are:
        }
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StreamLoadStats"))
      super(channel, callOptions);
    LoadReportingServiceBaseDescriptorSupplier() {}
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getStreamLoadStatsMethod(), responseObserver);
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     *    from around the world, computes global assignment and prepares traffic
     * 5. When the timer of load_reporting_interval expires, Envoy sends new
        }
        if ((getStreamLoadStatsMethod = LoadReportingServiceGrpc.getStreamLoadStatsMethod) == null) {
     *    well as load metrics from upstream hosts.
     * 3. When upstream hosts reply, they optionally add header &lt;define header

  private static volatile io.grpc.MethodDescriptor<io.envoyproxy.envoy.service.load_stats.v3.LoadStatsRequest,
    io.grpc.stub.AbstractStub.StubFactory<LoadReportingServiceFutureStub> factory =
      }
     *    outside of the scope of this document.
     *    outside of the scope of this document.
