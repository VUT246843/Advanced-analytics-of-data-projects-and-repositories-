              .build();
    public void quitWorker(io.grpc.benchmarks.proto.Control.Void request,
    }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     */
      };
      requestType = io.grpc.benchmarks.proto.Control.ClientArgs.class,


        }
        }

  }
        result = serviceDescriptor;

    }
/**
    public io.grpc.benchmarks.proto.Control.CoreResponse coreCount(io.grpc.benchmarks.proto.Control.CoreRequest request) {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        @java.lang.Override

    return WorkerServiceBlockingV2Stub.newStub(factory, channel);
    }
     * </pre>
     * response. After that, a "Mark" can be sent anytime to request the latest

    }
                  io.grpc.benchmarks.proto.Control.CoreResponse.getDefaultInstance()))
      io.grpc.stub.ClientCalls.asyncUnaryCall(
  }

              .setSchemaDescriptor(new WorkerServiceMethodDescriptorSupplier("CoreCount"))

          getChannel(), getQuitWorkerMethod(), getCallOptions(), request);
  public static WorkerServiceBlockingV2Stub newBlockingV2Stub(
      io.grpc.benchmarks.proto.Control.CoreResponse> getCoreCountMethod() {
      new io.grpc.stub.AbstractStub.StubFactory<WorkerServiceFutureStub>() {


    WorkerServiceMethodDescriptorSupplier(java.lang.String methodName) {
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
      synchronized (WorkerServiceGrpc.class) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        }

  }
     * response. After that, a "Mark" can be sent anytime to request the latest
      return io.grpc.stub.ClientCalls.blockingBidiStreamingCall(
                service, METHODID_RUN_CLIENT)))
    }
    }
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
      requestType = io.grpc.benchmarks.proto.Control.Void.class,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
    }
     * response. After that, a "Mark" can be sent anytime to request the latest
              (io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Control.ServerStatus>) responseObserver);
    }
  }
    }
      fullMethodName = SERVICE_NAME + '/' + "QuitWorker",
    }
              .setSampledToLocalTracing(true)
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.runServer(
    }
      super(channel, callOptions);
     * Quit this worker
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)

      super(channel, callOptions);
          getChannel().newCall(getQuitWorkerMethod(), getCallOptions()), request, responseObserver);
  }
  private static volatile io.grpc.MethodDescriptor<io.grpc.benchmarks.proto.Control.ClientArgs,
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.runClient(
   */
          break;
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
      io.grpc.benchmarks.proto.Control.ClientStatus> getRunClientMethod;
    protected WorkerServiceFutureStub build(
          serviceImpl.coreCount((io.grpc.benchmarks.proto.Control.CoreRequest) request,
  /**
      extends io.grpc.stub.AbstractBlockingStub<WorkerServiceBlockingV2Stub> {
  private static abstract class WorkerServiceBaseDescriptorSupplier
     * Start server with specified workload.
     * stats. Closing the stream will initiate shutdown of the test client
        if ((getRunServerMethod = WorkerServiceGrpc.getRunServerMethod) == null) {
          WorkerServiceGrpc.getRunClientMethod = getRunClientMethod =
    @java.lang.Override
  public static abstract class WorkerServiceImplBase

  public static WorkerServiceBlockingStub newBlockingStub(
          return new WorkerServiceFutureStub(channel, callOptions);
    }
     * <pre>
                  io.grpc.benchmarks.proto.Control.ClientArgs.getDefaultInstance()))
  @io.grpc.stub.annotations.RpcMethod(
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
    return WorkerServiceFutureStub.newStub(factory, channel);
      io.grpc.Channel channel) {
              io.grpc.benchmarks.proto.Control.Void,
     * First request sent specifies the ClientConfig followed by ClientStatus
              io.grpc.benchmarks.proto.Control.ServerStatus>(
        public WorkerServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    private final AsyncService serviceImpl;
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
     */
              (io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Control.Void>) responseObserver);
    @java.lang.SuppressWarnings("unchecked")
                  io.grpc.benchmarks.proto.Control.ServerArgs.getDefaultInstance()))

              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RunClient"))
    default io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Control.ServerArgs> runServer(

              (io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Control.ClientStatus>) responseObserver);
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
     * <pre>
  /**
  private static final int METHODID_CORE_COUNT = 0;
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
    if ((getQuitWorkerMethod = WorkerServiceGrpc.getQuitWorkerMethod) == null) {
@io.grpc.stub.annotations.GrpcGenerated
        io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Control.Void> responseObserver) {
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
              io.grpc.benchmarks.proto.Control.CoreRequest,
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
                service, METHODID_QUIT_WORKER)))
        default:
      io.grpc.stub.ClientCalls.asyncUnaryCall(
  }
        if (result == null) {
      io.grpc.benchmarks.proto.Control.CoreResponse> getCoreCountMethod;
        io.grpc.benchmarks.proto.Control.Void request) {
    /**

      };
      }
      super(channel, callOptions);
    protected WorkerServiceBlockingStub build(
     * Quit this worker
      };
  public static io.grpc.MethodDescriptor<io.grpc.benchmarks.proto.Control.ClientArgs,
      }
    }
      responseType = io.grpc.benchmarks.proto.Control.Void.class,
        io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Control.CoreResponse> responseObserver) {
     */
    @java.lang.Override
     * <pre>
     * Just return the core count - unary call
    }
      return io.grpc.stub.ClientCalls.futureUnaryCall(
      responseType = io.grpc.benchmarks.proto.Control.ServerStatus.class,

            new MethodHandlers<
     * Start client with specified workload.
      new io.grpc.stub.AbstractStub.StubFactory<WorkerServiceStub>() {
     * Quit this worker
  }

     * </pre>
        .addMethod(
              .addMethod(getCoreCountMethod())
     * Start server with specified workload.
              io.grpc.benchmarks.proto.Control.Void>(
     * this RPC.
    default void coreCount(io.grpc.benchmarks.proto.Control.CoreRequest request,

  }
     * Quit this worker
    if ((getRunServerMethod = WorkerServiceGrpc.getRunServerMethod) == null) {
      fullMethodName = SERVICE_NAME + '/' + "CoreCount",
          getChannel().newCall(getCoreCountMethod(), getCallOptions()), request, responseObserver);
        if ((getQuitWorkerMethod = WorkerServiceGrpc.getQuitWorkerMethod) == null) {
    }
    }
    }

     * response. After that, a "Mark" can be sent anytime to request the latest
  /**
              .build();
     * </pre>
   */
     * response. After that, a "Mark" can be sent anytime to request the latest
          serviceImpl.quitWorker((io.grpc.benchmarks.proto.Control.Void) request,
     * <pre>
     * <pre>
              .build();
     * response. After that, a "Mark" can be sent anytime to request the latest
              io.grpc.MethodDescriptor.<io.grpc.benchmarks.proto.Control.CoreRequest, io.grpc.benchmarks.proto.Control.CoreResponse>newBuilder()
     * this RPC.
              .setSampledToLocalTracing(true)
          WorkerServiceGrpc.getCoreCountMethod = getCoreCountMethod =
  public static final class WorkerServiceBlockingStub
    io.grpc.MethodDescriptor<io.grpc.benchmarks.proto.Control.ClientArgs, io.grpc.benchmarks.proto.Control.ClientStatus> getRunClientMethod;
  public static final class WorkerServiceStub
  }

      extends io.grpc.stub.AbstractBlockingStub<WorkerServiceBlockingStub> {
                  io.grpc.benchmarks.proto.Control.Void.getDefaultInstance()))
              .addMethod(getQuitWorkerMethod())
                  io.grpc.benchmarks.proto.Control.Void.getDefaultInstance()))
    /**
              io.grpc.benchmarks.proto.Control.CoreResponse>(
      };
     * stats. Closing the stream will initiate shutdown of the test server
      fullMethodName = SERVICE_NAME + '/' + "RunClient",
    }
    @java.lang.Override
   */
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)

      return new WorkerServiceFutureStub(channel, callOptions);
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
    io.grpc.stub.AbstractStub.StubFactory<WorkerServiceBlockingStub> factory =
        @java.lang.Override
    @java.lang.Override
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    WorkerServiceBaseDescriptorSupplier() {}
     * </pre>
      io.grpc.benchmarks.proto.Control.ServerStatus> getRunServerMethod() {
  private static final int METHODID_RUN_CLIENT = 3;
    /**
     * and once the shutdown has finished, the OK status is sent to terminate
     * </pre>
     * Start server with specified workload.
          throw new AssertionError();

        @java.lang.Override
     * and once the shutdown has finished, the OK status is sent to terminate
     * this RPC.
     * First request sent specifies the ServerConfig followed by ServerStatus
        default:

     * <pre>

    if (result == null) {
     * <pre>
        .addMethod(
    @java.lang.SuppressWarnings("unchecked")
      super(channel, callOptions);
  @io.grpc.stub.annotations.RpcMethod(
   * A stub to allow clients to do asynchronous rpc calls to service WorkerService.
     * <pre>
    return getCoreCountMethod;
    return WorkerServiceStub.newStub(factory, channel);
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.benchmarks.proto.Control.Void> quitWorker(
                  io.grpc.benchmarks.proto.Control.ClientStatus.getDefaultInstance()))

        }
    }
     * Start client with specified workload.
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.benchmarks.proto.Control.CoreResponse> coreCount(
              .addMethod(getRunServerMethod())
      this.methodId = methodId;
      }
    /**
     * <pre>
    }
      new io.grpc.stub.AbstractStub.StubFactory<WorkerServiceBlockingV2Stub>() {
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RunServer"))
      return WorkerServiceGrpc.bindService(this);
  public static io.grpc.MethodDescriptor<io.grpc.benchmarks.proto.Control.Void,

    }
     * this RPC.
  private static volatile io.grpc.MethodDescriptor<io.grpc.benchmarks.proto.Control.ServerArgs,
                service, METHODID_RUN_SERVER)))
      return new WorkerServiceStub(channel, callOptions);
    /**
      }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
     * <pre>
public final class WorkerServiceGrpc {
          io.grpc.stub.ServerCalls.asyncUnaryCall(

          WorkerServiceGrpc.getQuitWorkerMethod = getQuitWorkerMethod =
    }
        }
     * </pre>
          getChannel(), getRunServerMethod(), getCallOptions());
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
  public static WorkerServiceStub newStub(io.grpc.Channel channel) {
  }

        @java.lang.Override
              .setSchemaDescriptor(new WorkerServiceMethodDescriptorSupplier("RunClient"))
                  io.grpc.benchmarks.proto.Control.CoreRequest.getDefaultInstance()))
    }

     * stats. Closing the stream will initiate shutdown of the test server
    public io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Control.ClientArgs> runClient(
     * and once the shutdown has finished, the OK status is sent to terminate
    /**
    public io.grpc.stub.StreamObserver<Req> invoke(
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
        io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Control.ServerStatus> responseObserver) {
  public static io.grpc.MethodDescriptor<io.grpc.benchmarks.proto.Control.ServerArgs,
          throw new AssertionError();
 */
    protected WorkerServiceStub build(
   */
  // Static method descriptors that strictly reflect the proto.
     * and once the shutdown has finished, the OK status is sent to terminate
   * A stub to allow clients to do ListenableFuture-style rpc calls to service WorkerService.
          getRunClientMethod(),

   */
      responseType = io.grpc.benchmarks.proto.Control.ClientStatus.class,

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * <pre>
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(


     * </pre>
  }
      return new WorkerServiceBlockingStub(channel, callOptions);
    io.grpc.stub.AbstractStub.StubFactory<WorkerServiceFutureStub> factory =
      return io.grpc.benchmarks.proto.Services.getDescriptor();
          getQuitWorkerMethod(),

      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
     */
  private static volatile io.grpc.MethodDescriptor<io.grpc.benchmarks.proto.Control.Void,
            new MethodHandlers<
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
        public WorkerServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   */
    WorkerServiceFileDescriptorSupplier() {}
      extends WorkerServiceBaseDescriptorSupplier
     * <pre>
    }
    if ((getRunClientMethod = WorkerServiceGrpc.getRunClientMethod) == null) {
    @java.lang.Override

      return io.grpc.stub.ClientCalls.futureUnaryCall(
   */
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
  private static final int METHODID_RUN_SERVER = 2;

     * </pre>
      return getFileDescriptor().findServiceByName("WorkerService");
          getChannel(), getRunClientMethod(), getCallOptions());
          return new WorkerServiceBlockingStub(channel, callOptions);
  /**

        runClient() {
package io.grpc.benchmarks.proto;
        .addMethod(
  public static final class WorkerServiceBlockingV2Stub
    if ((getCoreCountMethod = WorkerServiceGrpc.getCoreCountMethod) == null) {
     */
  /**
      responseType = io.grpc.benchmarks.proto.Control.CoreResponse.class,
    public io.grpc.stub.BlockingClientCall<io.grpc.benchmarks.proto.Control.ServerArgs, io.grpc.benchmarks.proto.Control.ServerStatus>
        .build();
        if ((getCoreCountMethod = WorkerServiceGrpc.getCoreCountMethod) == null) {
  /**
   */
     * </pre>
    /**
  public static final class WorkerServiceFutureStub
  }

              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
      extends WorkerServiceBaseDescriptorSupplier {
  public static final java.lang.String SERVICE_NAME = "grpc.testing.WorkerService";
    }

          getChannel(), getCoreCountMethod(), getCallOptions(), request);
        if ((getRunClientMethod = WorkerServiceGrpc.getRunClientMethod) == null) {
        }
    }
          return new WorkerServiceBlockingV2Stub(channel, callOptions);
        case METHODID_RUN_CLIENT:

              .addMethod(getRunClientMethod())
     * <pre>
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
    private final java.lang.String methodName;
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
     * stats. Closing the stream will initiate shutdown of the test client
          return new WorkerServiceStub(channel, callOptions);
              io.grpc.MethodDescriptor.<io.grpc.benchmarks.proto.Control.ClientArgs, io.grpc.benchmarks.proto.Control.ClientStatus>newBuilder()
     * First request sent specifies the ClientConfig followed by ClientStatus
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
        public WorkerServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          getChannel().newCall(getRunClientMethod(), getCallOptions()), responseObserver);

          break;
  /**
      synchronized (WorkerServiceGrpc.class) {
  /**
        io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Control.ClientStatus> responseObserver) {
      return getServiceDescriptor().findMethodByName(methodName);
    @java.lang.Override
    public io.grpc.benchmarks.proto.Control.CoreResponse coreCount(io.grpc.benchmarks.proto.Control.CoreRequest request) throws io.grpc.StatusException {

      extends io.grpc.stub.AbstractFutureStub<WorkerServiceFutureStub> {
  private static final class WorkerServiceFileDescriptorSupplier
      implements io.grpc.BindableService, AsyncService {
      requestType = io.grpc.benchmarks.proto.Control.CoreRequest.class,
     * <pre>
              .setSampledToLocalTracing(true)
     * Quit this worker
    return result;
  public static WorkerServiceFutureStub newFutureStub(
     * </pre>
    }
  /**
    public io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Control.ServerArgs> runServer(
     * stats. Closing the stream will initiate shutdown of the test client


      io.grpc.Channel channel) {
              .setSchemaDescriptor(new WorkerServiceMethodDescriptorSupplier("RunServer"))
    }
              io.grpc.MethodDescriptor.<io.grpc.benchmarks.proto.Control.Void, io.grpc.benchmarks.proto.Control.Void>newBuilder()
      this.serviceImpl = serviceImpl;
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
    /**
     * and once the shutdown has finished, the OK status is sent to terminate
  public static io.grpc.MethodDescriptor<io.grpc.benchmarks.proto.Control.CoreRequest,
        io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Control.ClientStatus> responseObserver) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
      this.methodName = methodName;
        io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Control.Void> responseObserver) {
    @java.lang.Override
    /**
     */
        case METHODID_QUIT_WORKER:
  /**
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QuitWorker"))
      switch (methodId) {

  private WorkerServiceGrpc() {}
  }
    default io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Control.ClientArgs> runClient(
    }
     * </pre>
          getRunServerMethod(),
        }
        io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Control.CoreResponse> responseObserver) {
      return io.grpc.stub.ClientCalls.blockingBidiStreamingCall(
  private static volatile io.grpc.MethodDescriptor<io.grpc.benchmarks.proto.Control.CoreRequest,
     */
      synchronized (WorkerServiceGrpc.class) {
  private static final int METHODID_QUIT_WORKER = 1;
    return WorkerServiceBlockingStub.newStub(factory, channel);
          getChannel(), getCoreCountMethod(), getCallOptions(), request);
   */
              .setSchemaDescriptor(new WorkerServiceMethodDescriptorSupplier("QuitWorker"))
          WorkerServiceGrpc.getRunServerMethod = getRunServerMethod =
          getChannel().newCall(getQuitWorkerMethod(), getCallOptions()), request);
              (io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Control.CoreResponse>) responseObserver);
     */
  }
    public void coreCount(io.grpc.benchmarks.proto.Control.CoreRequest request,
     * </pre>
  }
   * Base class for the server implementation of the service WorkerService.
        public WorkerServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    return getQuitWorkerMethod;
    }
     * Just return the core count - unary call
  public interface AsyncService {
    io.grpc.stub.AbstractStub.StubFactory<WorkerServiceStub> factory =
    }
   * A stub to allow clients to do limited synchronous rpc calls to service WorkerService.
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
  }
  }
  }
      synchronized (WorkerServiceGrpc.class) {
          getChannel().newCall(getCoreCountMethod(), getCallOptions()), request);
   * Creates a new blocking-style stub that supports all types of calls on the service
        io.grpc.stub.StreamObserver<io.grpc.benchmarks.proto.Control.ServerStatus> responseObserver) {
          io.grpc.stub.ServerCalls.asyncUnaryCall(
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getRunClientMethod(), responseObserver);
     * </pre>
}
      }
     * First request sent specifies the ServerConfig followed by ServerStatus
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
     * this RPC.
    protected WorkerServiceBlockingV2Stub build(
     * <pre>
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(

     */
    /**
    return getRunServerMethod;
          getCoreCountMethod(),

  @io.grpc.stub.annotations.RpcMethod(
    /**
        case METHODID_RUN_SERVER:
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    /**

  private static final class MethodHandlers<Req, Resp> implements
        case METHODID_CORE_COUNT:
     * </pre>
          getChannel().newCall(getRunServerMethod(), getCallOptions()), responseObserver);
      switch (methodId) {
      synchronized (WorkerServiceGrpc.class) {
  private static final class WorkerServiceMethodDescriptorSupplier
    public io.grpc.benchmarks.proto.Control.Void quitWorker(io.grpc.benchmarks.proto.Control.Void request) throws io.grpc.StatusException {
              io.grpc.MethodDescriptor.<io.grpc.benchmarks.proto.Control.ServerArgs, io.grpc.benchmarks.proto.Control.ServerStatus>newBuilder()
     */
     * </pre>
    }
          getChannel(), getQuitWorkerMethod(), getCallOptions(), request);
     */
        }
              io.grpc.benchmarks.proto.Control.ClientArgs,
    @java.lang.Override
   * Creates a new async stub that supports all call types for the service
     * Just return the core count - unary call
    private WorkerServiceStub(
    default void quitWorker(io.grpc.benchmarks.proto.Control.Void request,
     */
     * First request sent specifies the ClientConfig followed by ClientStatus
  @io.grpc.stub.annotations.RpcMethod(
     * this RPC.
     */
      fullMethodName = SERVICE_NAME + '/' + "RunServer",
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CoreCount"))
        }
    public io.grpc.benchmarks.proto.Control.Void quitWorker(io.grpc.benchmarks.proto.Control.Void request) {
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
     * Just return the core count - unary call

import static io.grpc.MethodDescriptor.generateFullMethodName;
              io.grpc.benchmarks.proto.Control.ClientStatus>(
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getRunServerMethod(), responseObserver);
   * A stub to allow clients to do synchronous rpc calls to service WorkerService.
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      new io.grpc.stub.AbstractStub.StubFactory<WorkerServiceBlockingStub>() {
     * <pre>
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              .build();

    io.grpc.MethodDescriptor<io.grpc.benchmarks.proto.Control.ServerArgs, io.grpc.benchmarks.proto.Control.ServerStatus> getRunServerMethod;
     */
              .setSchemaDescriptor(new WorkerServiceFileDescriptorSupplier())
    /**
     * First request sent specifies the ServerConfig followed by ServerStatus
      }
        runServer() {
      }
      requestType = io.grpc.benchmarks.proto.Control.ServerArgs.class,

                  io.grpc.benchmarks.proto.Control.ServerStatus.getDefaultInstance()))
     */
        io.grpc.benchmarks.proto.Control.CoreRequest request) {
              .setSampledToLocalTracing(true)
    }
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQuitWorkerMethod(), responseObserver);
    io.grpc.MethodDescriptor<io.grpc.benchmarks.proto.Control.Void, io.grpc.benchmarks.proto.Control.Void> getQuitWorkerMethod;
    public io.grpc.stub.BlockingClientCall<io.grpc.benchmarks.proto.Control.ClientArgs, io.grpc.benchmarks.proto.Control.ClientStatus>
    }
    io.grpc.MethodDescriptor<io.grpc.benchmarks.proto.Control.CoreRequest, io.grpc.benchmarks.proto.Control.CoreResponse> getCoreCountMethod;
  }
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
    private WorkerServiceFutureStub(
    }

     * and once the shutdown has finished, the OK status is sent to terminate
                service, METHODID_CORE_COUNT)))
    }
    return getRunClientMethod;
  }

     * Start client with specified workload.
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
      io.grpc.Channel channel) {
      io.grpc.benchmarks.proto.Control.ClientStatus> getRunClientMethod() {
    /**
   */
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    private WorkerServiceBlockingStub(
    @java.lang.Override
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
    io.grpc.stub.AbstractStub.StubFactory<WorkerServiceBlockingV2Stub> factory =
    private WorkerServiceBlockingV2Stub(
      return new WorkerServiceBlockingV2Stub(channel, callOptions);

    /**
    MethodHandlers(AsyncService serviceImpl, int methodId) {
    }
      io.grpc.benchmarks.proto.Control.ServerStatus> getRunServerMethod;
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
        .addMethod(

      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCoreCountMethod(), responseObserver);

     */
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    private final int methodId;
            new MethodHandlers<
              .build();
            new MethodHandlers<
     * stats. Closing the stream will initiate shutdown of the test server
              io.grpc.benchmarks.proto.Control.ServerArgs,
     * </pre>
     * Just return the core count - unary call
      io.grpc.benchmarks.proto.Control.Void> getQuitWorkerMethod;
      io.grpc.benchmarks.proto.Control.Void> getQuitWorkerMethod() {
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(

    /**
      extends io.grpc.stub.AbstractAsyncStub<WorkerServiceStub> {
