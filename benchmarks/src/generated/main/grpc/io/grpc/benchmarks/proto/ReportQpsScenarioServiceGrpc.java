  /**
    @java.lang.Override
    protected ReportQpsScenarioServiceFutureStub build(
  }
                service, METHODID_REPORT_SCENARIO)))
  /**
   */
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
  private static abstract class ReportQpsScenarioServiceBaseDescriptorSupplier
  }
  public static abstract class ReportQpsScenarioServiceImplBase
    }
   */
      new io.grpc.stub.AbstractStub.StubFactory<ReportQpsScenarioServiceBlockingV2Stub>() {
   */
  }
        }
    }
      return getServiceDescriptor().findMethodByName(methodName);

      return io.grpc.benchmarks.proto.Services.getDescriptor();
  private static final class ReportQpsScenarioServiceMethodDescriptorSupplier
    public io.grpc.stub.StreamObserver<Req> invoke(
          serviceImpl.reportScenario((io.grpc.benchmarks.proto.Control.ScenarioResult) request,
        .build();
              .build();
   * A stub to allow clients to do ListenableFuture-style rpc calls to service ReportQpsScenarioService.
    }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   */
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
     */
    private final AsyncService serviceImpl;
  /**
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
    return ReportQpsScenarioServiceBlockingStub.newStub(factory, channel);
package io.grpc.benchmarks.proto;
      }
    ReportQpsScenarioServiceMethodDescriptorSupplier(java.lang.String methodName) {
@io.grpc.stub.annotations.GrpcGenerated
    private ReportQpsScenarioServiceStub(
public final class ReportQpsScenarioServiceGrpc {
        public ReportQpsScenarioServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    }
  }
        result = serviceDescriptor;
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    private ReportQpsScenarioServiceBlockingStub(
      super(channel, callOptions);
  /**
    return ReportQpsScenarioServiceStub.newStub(factory, channel);
   * A stub to allow clients to do limited synchronous rpc calls to service ReportQpsScenarioService.
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
}

   * Creates a new async stub that supports all call types for the service
  public static io.grpc.MethodDescriptor<io.grpc.benchmarks.proto.Control.ScenarioResult,
 */
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
  }
    @java.lang.SuppressWarnings("unchecked")
   * A stub to allow clients to do asynchronous rpc calls to service ReportQpsScenarioService.
    io.grpc.ServiceDescriptor result = serviceDescriptor;

    return ReportQpsScenarioServiceFutureStub.newStub(factory, channel);
        io.grpc.benchmarks.proto.Control.ScenarioResult request) {
      io.grpc.benchmarks.proto.Control.Void> getReportScenarioMethod;
      extends ReportQpsScenarioServiceBaseDescriptorSupplier
    @java.lang.Override

     * </pre>

    private final int methodId;
     * </pre>

  public static ReportQpsScenarioServiceBlockingStub newBlockingStub(
        @java.lang.Override
     * Report results of a QPS test benchmark scenario.
  }
  public static ReportQpsScenarioServiceFutureStub newFutureStub(
    return getReportScenarioMethod;
  public static ReportQpsScenarioServiceStub newStub(io.grpc.Channel channel) {
      return new ReportQpsScenarioServiceStub(channel, callOptions);
    @java.lang.Override
    io.grpc.stub.AbstractStub.StubFactory<ReportQpsScenarioServiceFutureStub> factory =
        default:

    protected ReportQpsScenarioServiceStub build(
        public ReportQpsScenarioServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * <pre>
  /**
    /**
      switch (methodId) {
        if ((getReportScenarioMethod = ReportQpsScenarioServiceGrpc.getReportScenarioMethod) == null) {
    }
    default void reportScenario(io.grpc.benchmarks.proto.Control.ScenarioResult request,
              .build();
     * Report results of a QPS test benchmark scenario.
    }
    protected ReportQpsScenarioServiceBlockingStub build(


     */
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
     * Report results of a QPS test benchmark scenario.
      };
    ReportQpsScenarioServiceFileDescriptorSupplier() {}
  }
  }
    private ReportQpsScenarioServiceFutureStub(
    private ReportQpsScenarioServiceBlockingV2Stub(
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getReportScenarioMethod(), responseObserver);

    public com.google.common.util.concurrent.ListenableFuture<io.grpc.benchmarks.proto.Control.Void> reportScenario(
  }
   */
      }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  }

    public void reportScenario(io.grpc.benchmarks.proto.Control.ScenarioResult request,
        if (result == null) {
          getChannel(), getReportScenarioMethod(), getCallOptions(), request);
  }
     * </pre>
      };

    if (result == null) {
    @java.lang.Override


    }
    /**

    return result;
  // Static method descriptors that strictly reflect the proto.
  /**
  /**

   * Base class for the server implementation of the service ReportQpsScenarioService.
    }
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    MethodHandlers(AsyncService serviceImpl, int methodId) {
        }
  private static volatile io.grpc.MethodDescriptor<io.grpc.benchmarks.proto.Control.ScenarioResult,
          throw new AssertionError();
        @java.lang.Override
        @java.lang.Override
   */

     * <pre>
                  io.grpc.benchmarks.proto.Control.ScenarioResult.getDefaultInstance()))
     */
   */
    @java.lang.SuppressWarnings("unchecked")
  }

  public static final java.lang.String SERVICE_NAME = "grpc.testing.ReportQpsScenarioService";
      requestType = io.grpc.benchmarks.proto.Control.ScenarioResult.class,
      extends io.grpc.stub.AbstractAsyncStub<ReportQpsScenarioServiceStub> {
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      extends ReportQpsScenarioServiceBaseDescriptorSupplier {
      }
        io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Control.Void> responseObserver) {


      super(channel, callOptions);
          return new ReportQpsScenarioServiceBlockingV2Stub(channel, callOptions);
              .setSchemaDescriptor(new ReportQpsScenarioServiceMethodDescriptorSupplier("ReportScenario"))

   */
     */
      return new ReportQpsScenarioServiceFutureStub(channel, callOptions);
      extends io.grpc.stub.AbstractFutureStub<ReportQpsScenarioServiceFutureStub> {
        public ReportQpsScenarioServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ReportQpsScenarioServiceBlockingStub(channel, callOptions);
        public ReportQpsScenarioServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   */
        default:
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
    /**
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
        }

        }
    }
    if ((getReportScenarioMethod = ReportQpsScenarioServiceGrpc.getReportScenarioMethod) == null) {
      io.grpc.Channel channel) {

  /**
          break;
  /**
    @java.lang.Override
     * Report results of a QPS test benchmark scenario.
    io.grpc.stub.AbstractStub.StubFactory<ReportQpsScenarioServiceBlockingStub> factory =
   * Creates a new blocking-style stub that supports all types of calls on the service
          throw new AssertionError();
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  }
  }
    @java.lang.Override

      switch (methodId) {
    }
    }
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,

              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    public io.grpc.benchmarks.proto.Control.Void reportScenario(io.grpc.benchmarks.proto.Control.ScenarioResult request) throws io.grpc.StatusException {

      synchronized (ReportQpsScenarioServiceGrpc.class) {
  @io.grpc.stub.annotations.RpcMethod(
      implements io.grpc.BindableService, AsyncService {

    protected ReportQpsScenarioServiceBlockingV2Stub build(
            new MethodHandlers<
      synchronized (ReportQpsScenarioServiceGrpc.class) {
     */
          getChannel(), getReportScenarioMethod(), getCallOptions(), request);
          getChannel().newCall(getReportScenarioMethod(), getCallOptions()), request, responseObserver);
      new io.grpc.stub.AbstractStub.StubFactory<ReportQpsScenarioServiceBlockingStub>() {
  }
      io.grpc.stub.ClientCalls.asyncUnaryCall(
    }
  public static final class ReportQpsScenarioServiceBlockingV2Stub
        .addMethod(
  private static final class ReportQpsScenarioServiceFileDescriptorSupplier
     * <pre>
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      new io.grpc.stub.AbstractStub.StubFactory<ReportQpsScenarioServiceFutureStub>() {
    }
      }
    io.grpc.MethodDescriptor<io.grpc.benchmarks.proto.Control.ScenarioResult, io.grpc.benchmarks.proto.Control.Void> getReportScenarioMethod;
              io.grpc.MethodDescriptor.<io.grpc.benchmarks.proto.Control.ScenarioResult, io.grpc.benchmarks.proto.Control.Void>newBuilder()
  public static ReportQpsScenarioServiceBlockingV2Stub newBlockingV2Stub(
  /**
      fullMethodName = SERVICE_NAME + '/' + "ReportScenario",
   * A stub to allow clients to do synchronous rpc calls to service ReportQpsScenarioService.

  private static final int METHODID_REPORT_SCENARIO = 0;
    @java.lang.Override
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        }
     * </pre>
     * <pre>
                  io.grpc.benchmarks.proto.Control.Void.getDefaultInstance()))
        io.grpc.stub.StreamObserver<Resp> responseObserver) {

      super(channel, callOptions);

        io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Control.Void> responseObserver) {
    }
      return io.grpc.stub.ClientCalls.futureUnaryCall(
    }
/**
              .addMethod(getReportScenarioMethod())
    ReportQpsScenarioServiceBaseDescriptorSupplier() {}
  }
    private final java.lang.String methodName;
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
      this.methodId = methodId;
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      this.methodName = methodName;
      extends io.grpc.stub.AbstractBlockingStub<ReportQpsScenarioServiceBlockingStub> {
          getChannel().newCall(getReportScenarioMethod(), getCallOptions()), request);
     * <pre>
              .setSampledToLocalTracing(true)
              io.grpc.benchmarks.proto.Control.Void>(
              io.grpc.benchmarks.proto.Control.ScenarioResult,
              (io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Control.Void>) responseObserver);
    }
      io.grpc.Channel channel) {
          return new ReportQpsScenarioServiceBlockingStub(channel, callOptions);
      responseType = io.grpc.benchmarks.proto.Control.Void.class,
    /**
   */

      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
      io.grpc.Channel channel) {
      return new ReportQpsScenarioServiceBlockingV2Stub(channel, callOptions);
        case METHODID_REPORT_SCENARIO:
              .setSchemaDescriptor(new ReportQpsScenarioServiceFileDescriptorSupplier())

      io.grpc.benchmarks.proto.Control.Void> getReportScenarioMethod() {
      return ReportQpsScenarioServiceGrpc.bindService(this);
      extends io.grpc.stub.AbstractBlockingStub<ReportQpsScenarioServiceBlockingV2Stub> {

    io.grpc.stub.AbstractStub.StubFactory<ReportQpsScenarioServiceStub> factory =
        @java.lang.Override


          return new ReportQpsScenarioServiceFutureStub(channel, callOptions);

              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ReportScenario"))
    io.grpc.stub.AbstractStub.StubFactory<ReportQpsScenarioServiceBlockingV2Stub> factory =
    }
    /**
    }
  public static final class ReportQpsScenarioServiceBlockingStub
    }
    return ReportQpsScenarioServiceBlockingV2Stub.newStub(factory, channel);
      };
  public static final class ReportQpsScenarioServiceStub
      };
    }
     * </pre>
    @java.lang.Override
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    }
import static io.grpc.MethodDescriptor.generateFullMethodName;
  public static final class ReportQpsScenarioServiceFutureStub

    public io.grpc.benchmarks.proto.Control.Void reportScenario(io.grpc.benchmarks.proto.Control.ScenarioResult request) {
          return new ReportQpsScenarioServiceStub(channel, callOptions);
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
  private ReportQpsScenarioServiceGrpc() {}
      super(channel, callOptions);
  private static final class MethodHandlers<Req, Resp> implements
      new io.grpc.stub.AbstractStub.StubFactory<ReportQpsScenarioServiceStub>() {
          io.grpc.stub.ServerCalls.asyncUnaryCall(
    }

          getReportScenarioMethod(),
        }
    @java.lang.Override
          ReportQpsScenarioServiceGrpc.getReportScenarioMethod = getReportScenarioMethod =
      return io.grpc.stub.ClientCalls.blockingUnaryCall(

    }
      this.serviceImpl = serviceImpl;
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
  }
     * Report results of a QPS test benchmark scenario.
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
  public interface AsyncService {
      return getFileDescriptor().findServiceByName("ReportQpsScenarioService");
