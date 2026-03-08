      extends io.grpc.stub.AbstractBlockingStub<HealthBlockingStub> {
    io.grpc.stub.AbstractStub.StubFactory<HealthBlockingV2Stub> factory =
    /**
     * </pre>
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
      return getFileDescriptor().findServiceByName("Health");
  }

     * The server will immediately send back a message indicating the current
     * clients should retry the call with appropriate exponential backoff.
  public static final java.lang.String SERVICE_NAME = "grpc.health.v1.Health";
    @java.lang.Override
  public static HealthBlockingStub newBlockingStub(

              .addMethod(getCheckMethod())
              io.grpc.MethodDescriptor.<io.grpc.health.v1.HealthCheckRequest, io.grpc.health.v1.HealthCheckResponse>newBuilder()
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
    }
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCheckMethod(), responseObserver);

  private static final class HealthMethodDescriptorSupplier
    io.grpc.stub.AbstractStub.StubFactory<HealthBlockingStub> factory =
    @java.lang.Override
     * call.  If the call terminates with any other status (including OK),

  }
        if ((getWatchMethod = HealthGrpc.getWatchMethod) == null) {
  /**
   */

      io.grpc.Channel channel) {
        }
    @java.lang.Override
  }

   * A stub to allow clients to do asynchronous rpc calls to service Health.
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    HealthMethodDescriptorSupplier(java.lang.String methodName) {
    default void check(io.grpc.health.v1.HealthCheckRequest request,
     */

        result = serviceDescriptor;
  /**
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
   * Base class for the server implementation of the service Health.
    private HealthBlockingV2Stub(
    MethodHandlers(AsyncService serviceImpl, int methodId) {
    private HealthFutureStub(

      new io.grpc.stub.AbstractStub.StubFactory<HealthBlockingStub>() {
     * call.  If the call terminates with any other status (including OK),
    }
    public void check(io.grpc.health.v1.HealthCheckRequest request,
     * <pre>
    if ((getCheckMethod = HealthGrpc.getCheckMethod) == null) {
  }
  public static HealthStub newStub(io.grpc.Channel channel) {
              .setSchemaDescriptor(new HealthMethodDescriptorSupplier("Watch"))
  private static final class MethodHandlers<Req, Resp> implements

     * SERVICE_UNKNOWN but will *not* terminate the call.  If at some
     * <pre>
    }
      synchronized (HealthGrpc.class) {
              .setSampledToLocalTracing(true)

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        @java.lang.Override
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * </pre>
            new MethodHandlers<

      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,

        io.grpc.stub.StreamObserver<io.grpc.health.v1.HealthCheckResponse> responseObserver) {
        if ((getCheckMethod = HealthGrpc.getCheckMethod) == null) {
  }
      io.grpc.Channel channel) {
     * NOT_FOUND.
        public HealthStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
}
      }

      return new HealthStub(channel, callOptions);
  }
          getChannel().newCall(getCheckMethod(), getCallOptions()), request, responseObserver);
      return new HealthBlockingStub(channel, callOptions);
      responseType = io.grpc.health.v1.HealthCheckResponse.class,
    }
  }

      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
        public HealthBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * NOT_FOUND.
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
    }
    public io.grpc.health.v1.HealthCheckResponse check(io.grpc.health.v1.HealthCheckRequest request) {
    public io.grpc.stub.BlockingClientCall<?, io.grpc.health.v1.HealthCheckResponse>
     * Performs a watch for the serving status of the requested service.
        if (result == null) {
     * the service's serving status changes.
  public static HealthBlockingV2Stub newBlockingV2Stub(
    }
                service, METHODID_WATCH)))

  }
     * If the requested service is unknown, the call will fail with status
    }
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getWatchMethod(), responseObserver);
     * The server will immediately send back a message indicating the current

      extends HealthBaseDescriptorSupplier {
     * call.  If the call terminates with any other status (including OK),

    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
    }
      return io.grpc.health.v1.HealthProto.getDescriptor();
     * call.  If the call terminates with any other status (including OK),
     * If the call terminates with status UNIMPLEMENTED, then clients
     * SERVICE_UNKNOWN but will *not* terminate the call.  If at some
     * server will send a new message with the service's serving status.
    private final int methodId;
     * serving status.  It will then subsequently send a new message whenever
     * future point, the serving status of the service becomes known, the
  /**
        io.grpc.stub.StreamObserver<io.grpc.health.v1.HealthCheckResponse> responseObserver) {
        public HealthFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

                  io.grpc.health.v1.HealthCheckResponse.getDefaultInstance()))
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
              io.grpc.MethodDescriptor.<io.grpc.health.v1.HealthCheckRequest, io.grpc.health.v1.HealthCheckResponse>newBuilder()
   */
    }
     * serving status.  It will then subsequently send a new message whenever
     * If the requested service is unknown when the call is received, the
      };
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
     * server will send a message setting the serving status to
 */
  }
      super(channel, callOptions);
                  io.grpc.health.v1.HealthCheckRequest.getDefaultInstance()))
     * </pre>
      };
    protected HealthFutureStub build(
      return new HealthFutureStub(channel, callOptions);
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
     * should assume this method is not supported and should not retry the
      new io.grpc.stub.AbstractStub.StubFactory<HealthFutureStub>() {
      return HealthGrpc.bindService(this);
        io.grpc.stub.StreamObserver<io.grpc.health.v1.HealthCheckResponse> responseObserver) {
    private final AsyncService serviceImpl;
    /**
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
     * <pre>
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
@io.grpc.stub.annotations.GrpcGenerated
     * should assume this method is not supported and should not retry the
   * A stub to allow clients to do limited synchronous rpc calls to service Health.
    @java.lang.SuppressWarnings("unchecked")
/**
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * serving status.  It will then subsequently send a new message whenever
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
    }
        .addMethod(
      }
              .setSampledToLocalTracing(true)
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
     * server will send a message setting the serving status to
     * If the requested service is unknown, the call will fail with status
     */
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Check"))
  /**
        case METHODID_CHECK:
        case METHODID_WATCH:
        .addMethod(
  }
        watch(io.grpc.health.v1.HealthCheckRequest request) {
          getChannel(), getWatchMethod(), getCallOptions(), request);
    io.grpc.stub.AbstractStub.StubFactory<HealthStub> factory =
     * If the requested service is unknown, the call will fail with status
   * Creates a new blocking-style stub that supports all types of calls on the service
      };
              io.grpc.health.v1.HealthCheckRequest,
        }
  }
import static io.grpc.MethodDescriptor.generateFullMethodName;
     * server will send a message setting the serving status to
      super(channel, callOptions);
  }
        public HealthBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      synchronized (HealthGrpc.class) {
     * </pre>
      super(channel, callOptions);
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Watch"))
        io.grpc.stub.StreamObserver<io.grpc.health.v1.HealthCheckResponse> responseObserver) {
      new io.grpc.stub.AbstractStub.StubFactory<HealthStub>() {
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
    @java.lang.Override
      new io.grpc.stub.AbstractStub.StubFactory<HealthBlockingV2Stub>() {
    private HealthStub(
public final class HealthGrpc {
     * should assume this method is not supported and should not retry the
     * <pre>
      io.grpc.health.v1.HealthCheckResponse> getCheckMethod;
          return new HealthBlockingV2Stub(channel, callOptions);
    if ((getWatchMethod = HealthGrpc.getWatchMethod) == null) {
     * server will send a message setting the serving status to
          getWatchMethod(),

      extends io.grpc.stub.AbstractAsyncStub<HealthStub> {
      io.grpc.health.v1.HealthCheckResponse> getCheckMethod() {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(

              .build();
    HealthBaseDescriptorSupplier() {}
   * A stub to allow clients to do ListenableFuture-style rpc calls to service Health.
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
     * If the call terminates with status UNIMPLEMENTED, then clients
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
     */
     */

    protected HealthBlockingV2Stub build(
  @io.grpc.stub.annotations.RpcMethod(
  }

  public static abstract class HealthImplBase
      responseType = io.grpc.health.v1.HealthCheckResponse.class,
    }
    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      this.serviceImpl = serviceImpl;
  public static io.grpc.MethodDescriptor<io.grpc.health.v1.HealthCheckRequest,
     * If the requested service is unknown when the call is received, the
     */
        }
      this.methodName = methodName;
   * Creates a new async stub that supports all call types for the service
   */
     * If the requested service is unknown, the call will fail with status
          HealthGrpc.getCheckMethod = getCheckMethod =

  }
    }
    private HealthBlockingStub(
    }
  private HealthGrpc() {}
    return getWatchMethod;
      super(channel, callOptions);
     * <pre>
  private static final int METHODID_WATCH = 1;
                  io.grpc.health.v1.HealthCheckRequest.getDefaultInstance()))
                  io.grpc.health.v1.HealthCheckResponse.getDefaultInstance()))
  public static final class HealthBlockingStub
    }
  private static final class HealthFileDescriptorSupplier
     * </pre>

      io.grpc.health.v1.HealthCheckResponse> getWatchMethod;
     * <pre>
      };
   */
      }
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
      io.grpc.Channel channel) {
     * the service's serving status changes.
    io.grpc.MethodDescriptor<io.grpc.health.v1.HealthCheckRequest, io.grpc.health.v1.HealthCheckResponse> getWatchMethod;
    }

              .build();
      this.methodId = methodId;
    @java.lang.Override

        }
              (io.grpc.stub.StreamObserver<io.grpc.health.v1.HealthCheckResponse>) responseObserver);
     */
    }
     * server will send a new message with the service's serving status.
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
          serviceImpl.watch((io.grpc.health.v1.HealthCheckRequest) request,
    }
    }
    default void watch(io.grpc.health.v1.HealthCheckRequest request,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
  public static final class HealthBlockingV2Stub
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
          getChannel().newCall(getWatchMethod(), getCallOptions()), request, responseObserver);
        }
    /**
    protected HealthBlockingStub build(


    /**

      fullMethodName = SERVICE_NAME + '/' + "Watch",
      return io.grpc.stub.ClientCalls.futureUnaryCall(
    }

  }
    if (result == null) {
  public static final class HealthStub
      fullMethodName = SERVICE_NAME + '/' + "Check",
      io.grpc.stub.ClientCalls.asyncUnaryCall(
    protected HealthStub build(
   */
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
          serviceImpl.check((io.grpc.health.v1.HealthCheckRequest) request,
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
    private final java.lang.String methodName;
     * server will send a new message with the service's serving status.
     * <pre>
     * clients should retry the call with appropriate exponential backoff.
    }
  }
          io.grpc.stub.ServerCalls.asyncUnaryCall(
        @java.lang.Override
    return getCheckMethod;
     * SERVICE_UNKNOWN but will *not* terminate the call.  If at some
  /**
    }
     * future point, the serving status of the service becomes known, the
          getChannel(), getWatchMethod(), getCallOptions(), request);
      requestType = io.grpc.health.v1.HealthCheckRequest.class,
      }
        @java.lang.Override
     * the service's serving status changes.
    }
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
                service, METHODID_CHECK)))
     * If the call terminates with status UNIMPLEMENTED, then clients
      return new HealthBlockingV2Stub(channel, callOptions);
    }
     * The server will immediately send back a message indicating the current
     * the service's serving status changes.
    public void watch(io.grpc.health.v1.HealthCheckRequest request,
      synchronized (HealthGrpc.class) {

          return new HealthBlockingStub(channel, callOptions);

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        default:
  private static volatile io.grpc.MethodDescriptor<io.grpc.health.v1.HealthCheckRequest,
     */
      }
  public static final class HealthFutureStub
  /**
    return HealthBlockingStub.newStub(factory, channel);
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
    /**
          break;
  /**

  // Static method descriptors that strictly reflect the proto.
     * Performs a watch for the serving status of the requested service.
     * <pre>
          throw new AssertionError();
     * should assume this method is not supported and should not retry the
  private static volatile io.grpc.MethodDescriptor<io.grpc.health.v1.HealthCheckRequest,
     * NOT_FOUND.
    }
              io.grpc.health.v1.HealthCheckResponse>(
    /**
          return new HealthFutureStub(channel, callOptions);
     */
     * SERVICE_UNKNOWN but will *not* terminate the call.  If at some
   */

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * NOT_FOUND.
     * clients should retry the call with appropriate exponential backoff.
     * future point, the serving status of the service becomes known, the
          break;
     * Performs a watch for the serving status of the requested service.
              (io.grpc.stub.StreamObserver<io.grpc.health.v1.HealthCheckResponse>) responseObserver);
    }
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.health.v1.HealthCheckResponse> check(
      extends HealthBaseDescriptorSupplier
  }
  public static io.grpc.MethodDescriptor<io.grpc.health.v1.HealthCheckRequest,
     * future point, the serving status of the service becomes known, the
     * <pre>
        @java.lang.Override

     * NOT_FOUND.
        default:
      requestType = io.grpc.health.v1.HealthCheckRequest.class,
  public static HealthFutureStub newFutureStub(
     * If the requested service is unknown when the call is received, the
        io.grpc.health.v1.HealthCheckRequest request) {
    public io.grpc.health.v1.HealthCheckResponse check(io.grpc.health.v1.HealthCheckRequest request) throws io.grpc.StatusException {
          return new HealthStub(channel, callOptions);
              .build();
      return io.grpc.stub.ClientCalls.blockingV2ServerStreamingCall(
    @java.lang.SuppressWarnings("unchecked")
    }
          getCheckMethod(),
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  private static abstract class HealthBaseDescriptorSupplier
    }

      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(

    }
  /**
  public interface AsyncService {
  }
          HealthGrpc.getWatchMethod = getWatchMethod =
  /**
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    public io.grpc.stub.StreamObserver<Req> invoke(
        }
              io.grpc.health.v1.HealthCheckRequest,
          getChannel(), getCheckMethod(), getCallOptions(), request);
    @java.lang.Override
        io.grpc.health.v1.HealthCheckRequest request) {
      extends io.grpc.stub.AbstractFutureStub<HealthFutureStub> {
              .setSchemaDescriptor(new HealthMethodDescriptorSupplier("Check"))
    return HealthBlockingV2Stub.newStub(factory, channel);
      io.grpc.health.v1.HealthCheckResponse> getWatchMethod() {
     * </pre>
  /**
    @java.lang.Override
        }
    @java.lang.Override
              .addMethod(getWatchMethod())
    /**
package io.grpc.health.v1;

  private static final int METHODID_CHECK = 0;
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      switch (methodId) {
    public java.util.Iterator<io.grpc.health.v1.HealthCheckResponse> watch(

     * </pre>
   * A stub to allow clients to do synchronous rpc calls to service Health.
     */
     * If the requested service is unknown when the call is received, the
     * serving status.  It will then subsequently send a new message whenever
     * clients should retry the call with appropriate exponential backoff.
    /**
   */
          getChannel().newCall(getCheckMethod(), getCallOptions()), request);


     * server will send a new message with the service's serving status.
              io.grpc.health.v1.HealthCheckResponse>(
   */
     * </pre>
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    return result;
    io.grpc.MethodDescriptor<io.grpc.health.v1.HealthCheckRequest, io.grpc.health.v1.HealthCheckResponse> getCheckMethod;
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      implements io.grpc.BindableService, AsyncService {

     * If the requested service is unknown, the call will fail with status
  @io.grpc.stub.annotations.RpcMethod(
    return HealthStub.newStub(factory, channel);
          getChannel(), getCheckMethod(), getCallOptions(), request);

     * </pre>
          throw new AssertionError();
    HealthFileDescriptorSupplier() {}

   */
    return HealthFutureStub.newStub(factory, channel);
      extends io.grpc.stub.AbstractBlockingStub<HealthBlockingV2Stub> {
              .setSchemaDescriptor(new HealthFileDescriptorSupplier())
     * Performs a watch for the serving status of the requested service.
            new MethodHandlers<
      switch (methodId) {
     * The server will immediately send back a message indicating the current
        .build();
      return getServiceDescriptor().findMethodByName(methodName);

   */
    /**
    io.grpc.stub.AbstractStub.StubFactory<HealthFutureStub> factory =
     * If the call terminates with status UNIMPLEMENTED, then clients

