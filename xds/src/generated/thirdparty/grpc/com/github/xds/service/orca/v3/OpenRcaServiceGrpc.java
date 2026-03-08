      super(channel, callOptions);
   * costs for backends that do not provide a steady stream of telemetry such as


        }
 * OOB reporting compensates the limitation of in-band reporting in revealing
        }
  public static OpenRcaServiceStub newStub(io.grpc.Channel channel) {
   * streaming service, client needs to terminate current RPC and initiate
 * with sufficient frequency to provide temporal association with requests.
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
}
        io.grpc.stub.StreamObserver<com.github.xds.data.orca.v3.OrcaLoadReport> responseObserver) {
    protected OpenRcaServiceBlockingV2Stub build(
      implements io.grpc.BindableService, AsyncService {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
      new io.grpc.stub.AbstractStub.StubFactory<OpenRcaServiceStub>() {
    }
   * </pre>
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  private static final class OpenRcaServiceFileDescriptorSupplier
        default:


      synchronized (OpenRcaServiceGrpc.class) {
   * Out-of-band (OOB) load reporting service for the additional load reporting
   * <pre>
      };
  /**
  }
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
   */
     */
              com.github.xds.data.orca.v3.OrcaLoadReport>(
  }
   * costs for backends that do not provide a steady stream of telemetry such as
  private static final class MethodHandlers<Req, Resp> implements
                  com.github.xds.data.orca.v3.OrcaLoadReport.getDefaultInstance()))
    OpenRcaServiceFileDescriptorSupplier() {}

        public OpenRcaServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
 */
      return getServiceDescriptor().findMethodByName(methodName);
        @java.lang.Override
  public static io.grpc.MethodDescriptor<com.github.xds.service.orca.v3.OrcaLoadReportRequest,
   */
        public OpenRcaServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   * A stub to allow clients to do ListenableFuture-style rpc calls to service OpenRcaService.
   * streaming service, client needs to terminate current RPC and initiate
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
      return new OpenRcaServiceStub(channel, callOptions);
      }
              .build();
  public static abstract class OpenRcaServiceImplBase
    OpenRcaServiceMethodDescriptorSupplier(java.lang.String methodName) {
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StreamCoreMetrics"))
     */
   * a new call to change backend reporting frequency.
    private OpenRcaServiceBlockingStub(
      return getFileDescriptor().findServiceByName("OpenRcaService");
  /**
    public io.grpc.stub.BlockingClientCall<?, com.github.xds.data.orca.v3.OrcaLoadReport>
    }
 * a new call to change backend reporting frequency.

  }
    @java.lang.Override
        if ((getStreamCoreMetricsMethod = OpenRcaServiceGrpc.getStreamCoreMetricsMethod) == null) {
      return com.github.xds.service.orca.v3.OrcaProto.getDescriptor();
   * A stub to allow clients to do synchronous rpc calls to service OpenRcaService.
    return getStreamCoreMetricsMethod;
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
  }
    @java.lang.Override
  }
  /**
    default void streamCoreMetrics(com.github.xds.service.orca.v3.OrcaLoadReportRequest request,
      requestType = com.github.xds.service.orca.v3.OrcaLoadReportRequest.class,
        }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        public OpenRcaServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      }
              .addMethod(getStreamCoreMetricsMethod())
    /**
                service, METHODID_STREAM_CORE_METRICS)))
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    }
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
  public static final class OpenRcaServiceStub
    }
   * streaming service, client needs to terminate current RPC and initiate

   * with sufficient frequency to provide temporal association with requests.
   * agent that does not sit in the request path. Reports are periodically sampled
public final class OpenRcaServiceGrpc {
   * costs for backends that do not provide a steady stream of telemetry such as
      return new OpenRcaServiceBlockingStub(channel, callOptions);
      io.grpc.Channel channel) {
  /**
import static io.grpc.MethodDescriptor.generateFullMethodName;
   * streaming service, client needs to terminate current RPC and initiate
    io.grpc.stub.AbstractStub.StubFactory<OpenRcaServiceFutureStub> factory =
          getChannel(), getStreamCoreMetricsMethod(), getCallOptions(), request);
      extends OpenRcaServiceBaseDescriptorSupplier

      responseType = com.github.xds.data.orca.v3.OrcaLoadReport.class,
   * costs for backends that do not provide a steady stream of telemetry such as
 * Out-of-band (OOB) load reporting service for the additional load reporting
   * long running stream operations and zero QPS services. This is a server
    private final int methodId;
          break;
   * agent that does not sit in the request path. Reports are periodically sampled
 * agent that does not sit in the request path. Reports are periodically sampled
      extends OpenRcaServiceBaseDescriptorSupplier {
   * a new call to change backend reporting frequency.
    }
      extends io.grpc.stub.AbstractBlockingStub<OpenRcaServiceBlockingV2Stub> {
   * agent that does not sit in the request path. Reports are periodically sampled
   * long running stream operations and zero QPS services. This is a server
                  com.github.xds.service.orca.v3.OrcaLoadReportRequest.getDefaultInstance()))
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   * long running stream operations and zero QPS services. This is a server
  /**
   * Creates a new blocking-style stub that supports all types of calls on the service
      return io.grpc.stub.ClientCalls.blockingV2ServerStreamingCall(
   * Out-of-band (OOB) load reporting service for the additional load reporting
   * </pre>
  /**
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStreamCoreMetricsMethod(), responseObserver);
    }
   * a new call to change backend reporting frequency.
    @java.lang.Override
   * costs for backends that do not provide a steady stream of telemetry such as
          getChannel().newCall(getStreamCoreMetricsMethod(), getCallOptions()), request, responseObserver);
      new io.grpc.stub.AbstractStub.StubFactory<OpenRcaServiceBlockingV2Stub>() {
    io.grpc.stub.AbstractStub.StubFactory<OpenRcaServiceBlockingStub> factory =
    }
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
  /**
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
   * </pre>
   * with sufficient frequency to provide temporal association with requests.
  }
  public static final class OpenRcaServiceFutureStub
              .setSchemaDescriptor(new OpenRcaServiceMethodDescriptorSupplier("StreamCoreMetrics"))
        }
  /**
@io.grpc.stub.annotations.GrpcGenerated
        }

    /**

   * A stub to allow clients to do asynchronous rpc calls to service OpenRcaService.
  public static OpenRcaServiceBlockingStub newBlockingStub(
     */
    }
      com.github.xds.data.orca.v3.OrcaLoadReport> getStreamCoreMetricsMethod() {
      super(channel, callOptions);
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static OpenRcaServiceBlockingV2Stub newBlockingV2Stub(
    return OpenRcaServiceStub.newStub(factory, channel);
    @java.lang.Override
   */
   * Out-of-band (OOB) load reporting service for the additional load reporting
  public static OpenRcaServiceFutureStub newFutureStub(
 * </pre>
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
        }
 * <pre>
   * OOB reporting compensates the limitation of in-band reporting in revealing
        com.github.xds.service.orca.v3.OrcaLoadReportRequest request) {
 * long running stream operations and zero QPS services. This is a server
   * A stub to allow clients to do limited synchronous rpc calls to service OpenRcaService.
   */
   * a new call to change backend reporting frequency.
    }

  public static final java.lang.String SERVICE_NAME = "xds.service.orca.v3.OpenRcaService";
  private OpenRcaServiceGrpc() {}
        default:
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OpenRcaServiceBlockingV2Stub(channel, callOptions);
  public static final class OpenRcaServiceBlockingStub
          getChannel(), getStreamCoreMetricsMethod(), getCallOptions(), request);

        streamCoreMetrics(com.github.xds.service.orca.v3.OrcaLoadReportRequest request) {
  }
    if ((getStreamCoreMetricsMethod = OpenRcaServiceGrpc.getStreamCoreMetricsMethod) == null) {

          throw new AssertionError();
    }

   * Out-of-band (OOB) load reporting service for the additional load reporting
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
/**

    private OpenRcaServiceStub(
        @java.lang.Override
      }

      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
    public void streamCoreMetrics(com.github.xds.service.orca.v3.OrcaLoadReportRequest request,
    MethodHandlers(AsyncService serviceImpl, int methodId) {
          return new OpenRcaServiceFutureStub(channel, callOptions);
   */
    }
  public static final class OpenRcaServiceBlockingV2Stub
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

        result = serviceDescriptor;
    return OpenRcaServiceFutureStub.newStub(factory, channel);
  public interface AsyncService {
    }
  private static abstract class OpenRcaServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
            new MethodHandlers<
      fullMethodName = SERVICE_NAME + '/' + "StreamCoreMetrics",
     */
   * with sufficient frequency to provide temporal association with requests.
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        .build();
    protected OpenRcaServiceFutureStub build(
      return OpenRcaServiceGrpc.bindService(this);
    protected OpenRcaServiceStub build(
          getStreamCoreMetricsMethod(),
  /**
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
   * long running stream operations and zero QPS services. This is a server
      switch (methodId) {
package com.github.xds.service.orca.v3;
        @java.lang.Override

      };
    @java.lang.Override

              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(

      return new OpenRcaServiceBlockingV2Stub(channel, callOptions);
      this.methodId = methodId;
      this.methodName = methodName;
  }
  private static final int METHODID_STREAM_CORE_METRICS = 0;
    private final java.lang.String methodName;
        case METHODID_STREAM_CORE_METRICS:
 * streaming service, client needs to terminate current RPC and initiate
    }
   * long running stream operations and zero QPS services. This is a server
  }
   * <pre>
   * </pre>
        public OpenRcaServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

   * streaming service, client needs to terminate current RPC and initiate
  }
   * OOB reporting compensates the limitation of in-band reporting in revealing
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  }


    }
   * agent that does not sit in the request path. Reports are periodically sampled
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
   */
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   * OOB reporting compensates the limitation of in-band reporting in revealing
    @java.lang.Override
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      switch (methodId) {
              com.github.xds.service.orca.v3.OrcaLoadReportRequest,
        if (result == null) {
   * costs for backends that do not provide a steady stream of telemetry such as
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(

      super(channel, callOptions);
    io.grpc.stub.AbstractStub.StubFactory<OpenRcaServiceStub> factory =

              .setSchemaDescriptor(new OpenRcaServiceFileDescriptorSupplier())
        .addMethod(
   * </pre>
  @io.grpc.stub.annotations.RpcMethod(
   */
  }
    }

    private final AsyncService serviceImpl;
    /**
    @java.lang.Override
   * with sufficient frequency to provide temporal association with requests.
    io.grpc.MethodDescriptor<com.github.xds.service.orca.v3.OrcaLoadReportRequest, com.github.xds.data.orca.v3.OrcaLoadReport> getStreamCoreMetricsMethod;
    }
      extends io.grpc.stub.AbstractAsyncStub<OpenRcaServiceStub> {
    private OpenRcaServiceBlockingV2Stub(
   * <pre>
    protected OpenRcaServiceBlockingStub build(

    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          serviceImpl.streamCoreMetrics((com.github.xds.service.orca.v3.OrcaLoadReportRequest) request,
    @java.lang.Override
    }
    return OpenRcaServiceBlockingStub.newStub(factory, channel);

              .build();
      this.serviceImpl = serviceImpl;

   * Out-of-band (OOB) load reporting service for the additional load reporting
    private OpenRcaServiceFutureStub(
  }
  private static final class OpenRcaServiceMethodDescriptorSupplier
    if (result == null) {
      io.grpc.Channel channel) {

   * </pre>

   * Base class for the server implementation of the service OpenRcaService.
    return result;
    @java.lang.Override
  private static volatile io.grpc.MethodDescriptor<com.github.xds.service.orca.v3.OrcaLoadReportRequest,
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
   * OOB reporting compensates the limitation of in-band reporting in revealing
   * a new call to change backend reporting frequency.
   * OOB reporting compensates the limitation of in-band reporting in revealing

    @java.lang.SuppressWarnings("unchecked")
      };
  }
      new io.grpc.stub.AbstractStub.StubFactory<OpenRcaServiceBlockingStub>() {
   * long running stream operations and zero QPS services. This is a server
  // Static method descriptors that strictly reflect the proto.
      super(channel, callOptions);
   * Creates a new async stub that supports all call types for the service
          OpenRcaServiceGrpc.getStreamCoreMetricsMethod = getStreamCoreMetricsMethod =

   * <pre>

      new io.grpc.stub.AbstractStub.StubFactory<OpenRcaServiceFutureStub>() {

  }
   * OOB reporting compensates the limitation of in-band reporting in revealing
              io.grpc.MethodDescriptor.<com.github.xds.service.orca.v3.OrcaLoadReportRequest, com.github.xds.data.orca.v3.OrcaLoadReport>newBuilder()
    }
          return new OpenRcaServiceStub(channel, callOptions);
   * with sufficient frequency to provide temporal association with requests.
   * Out-of-band (OOB) load reporting service for the additional load reporting
          throw new AssertionError();
      }
    @java.lang.SuppressWarnings("unchecked")
    public java.util.Iterator<com.github.xds.data.orca.v3.OrcaLoadReport> streamCoreMetrics(
   * a new call to change backend reporting frequency.
    }
   */
              .setSampledToLocalTracing(true)
    }

    }
      };
      synchronized (OpenRcaServiceGrpc.class) {
    /**
   */
    public io.grpc.stub.StreamObserver<Req> invoke(
      io.grpc.Channel channel) {
      extends io.grpc.stub.AbstractBlockingStub<OpenRcaServiceBlockingStub> {
   */
   * streaming service, client needs to terminate current RPC and initiate
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
    io.grpc.stub.AbstractStub.StubFactory<OpenRcaServiceBlockingV2Stub> factory =
  }

 * costs for backends that do not provide a steady stream of telemetry such as

  }
          return new OpenRcaServiceBlockingStub(channel, callOptions);
      extends io.grpc.stub.AbstractFutureStub<OpenRcaServiceFutureStub> {

      com.github.xds.data.orca.v3.OrcaLoadReport> getStreamCoreMetricsMethod;
        io.grpc.stub.StreamObserver<com.github.xds.data.orca.v3.OrcaLoadReport> responseObserver) {
   * agent that does not sit in the request path. Reports are periodically sampled
      return new OpenRcaServiceFutureStub(channel, callOptions);
        @java.lang.Override
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
   * <pre>
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
   * <pre>
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
   * with sufficient frequency to provide temporal association with requests.
   * agent that does not sit in the request path. Reports are periodically sampled
    OpenRcaServiceBaseDescriptorSupplier() {}
    }
   * Creates a new ListenableFuture-style stub that supports unary calls on the service

  /**
              (io.grpc.stub.StreamObserver<com.github.xds.data.orca.v3.OrcaLoadReport>) responseObserver);
    return OpenRcaServiceBlockingV2Stub.newStub(factory, channel);
