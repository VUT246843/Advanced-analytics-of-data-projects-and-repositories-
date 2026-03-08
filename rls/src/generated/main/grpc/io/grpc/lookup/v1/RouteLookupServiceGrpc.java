
      new io.grpc.stub.AbstractStub.StubFactory<RouteLookupServiceBlockingStub>() {
    }
    @java.lang.Override
        .addMethod(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    RouteLookupServiceFileDescriptorSupplier() {}
     * </pre>
        result = serviceDescriptor;

@io.grpc.stub.annotations.GrpcGenerated
      };
    }
          io.grpc.stub.ServerCalls.asyncUnaryCall(
    }
      io.grpc.lookup.v1.RouteLookupResponse> getRouteLookupMethod() {
    protected RouteLookupServiceBlockingV2Stub build(
    private RouteLookupServiceBlockingV2Stub(
    @java.lang.Override
  }
   */
      extends io.grpc.stub.AbstractFutureStub<RouteLookupServiceFutureStub> {
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
    /**
    @java.lang.Override
import static io.grpc.MethodDescriptor.generateFullMethodName;
              .build();

  public static final class RouteLookupServiceFutureStub

     * </pre>
        .build();

     */
        }
      switch (methodId) {
    return result;
    if (result == null) {

  }
    }
          serviceImpl.routeLookup((io.grpc.lookup.v1.RouteLookupRequest) request,
          return new RouteLookupServiceStub(channel, callOptions);
    io.grpc.stub.AbstractStub.StubFactory<RouteLookupServiceFutureStub> factory =
  public static final class RouteLookupServiceBlockingV2Stub
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
      super(channel, callOptions);

      super(channel, callOptions);
        public RouteLookupServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    }
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service

              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
  public static RouteLookupServiceFutureStub newFutureStub(
        io.grpc.stub.StreamObserver<io.grpc.lookup.v1.RouteLookupResponse> responseObserver) {
    protected RouteLookupServiceBlockingStub build(
  private RouteLookupServiceGrpc() {}
    if ((getRouteLookupMethod = RouteLookupServiceGrpc.getRouteLookupMethod) == null) {
   */
              .setSchemaDescriptor(new RouteLookupServiceFileDescriptorSupplier())
     * Lookup returns a target for a single key.
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
     * <pre>
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    io.grpc.stub.AbstractStub.StubFactory<RouteLookupServiceStub> factory =
                  io.grpc.lookup.v1.RouteLookupResponse.getDefaultInstance()))
  /**
      return io.grpc.stub.ClientCalls.futureUnaryCall(
  }
      }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  /**
      }
   */
      return new RouteLookupServiceBlockingStub(channel, callOptions);
   */
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
              io.grpc.MethodDescriptor.<io.grpc.lookup.v1.RouteLookupRequest, io.grpc.lookup.v1.RouteLookupResponse>newBuilder()
  public static RouteLookupServiceBlockingStub newBlockingStub(
    /**
      synchronized (RouteLookupServiceGrpc.class) {
  /**
    }
    RouteLookupServiceBaseDescriptorSupplier() {}
    /**
  }


      io.grpc.stub.ClientCalls.asyncUnaryCall(
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
        if ((getRouteLookupMethod = RouteLookupServiceGrpc.getRouteLookupMethod) == null) {
      new io.grpc.stub.AbstractStub.StubFactory<RouteLookupServiceBlockingV2Stub>() {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
     * Lookup returns a target for a single key.
    }
    }
     */
      responseType = io.grpc.lookup.v1.RouteLookupResponse.class,
    @java.lang.SuppressWarnings("unchecked")
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    }
    }
    @java.lang.Override
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  private static volatile io.grpc.MethodDescriptor<io.grpc.lookup.v1.RouteLookupRequest,
        io.grpc.lookup.v1.RouteLookupRequest request) {
  }
      this.serviceImpl = serviceImpl;
      };
  /**
    private RouteLookupServiceFutureStub(
     * Lookup returns a target for a single key.

     * </pre>
  }
      return new RouteLookupServiceFutureStub(channel, callOptions);
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.lookup.v1.RouteLookupResponse> routeLookup(
public final class RouteLookupServiceGrpc {
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {

      implements io.grpc.BindableService, AsyncService {

     * </pre>

    }
      return RouteLookupServiceGrpc.bindService(this);
      synchronized (RouteLookupServiceGrpc.class) {
    private final AsyncService serviceImpl;
   * A stub to allow clients to do limited synchronous rpc calls to service RouteLookupService.
      io.grpc.Channel channel) {
    @java.lang.Override
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   * A stub to allow clients to do synchronous rpc calls to service RouteLookupService.
  private static abstract class RouteLookupServiceBaseDescriptorSupplier
      extends io.grpc.stub.AbstractBlockingStub<RouteLookupServiceBlockingStub> {
          return new RouteLookupServiceBlockingV2Stub(channel, callOptions);

  public static final java.lang.String SERVICE_NAME = "grpc.lookup.v1.RouteLookupService";
  public static RouteLookupServiceStub newStub(io.grpc.Channel channel) {
      requestType = io.grpc.lookup.v1.RouteLookupRequest.class,
     * <pre>
    }
    io.grpc.stub.AbstractStub.StubFactory<RouteLookupServiceBlockingStub> factory =
          throw new AssertionError();
        }
   * Creates a new blocking-style stub that supports all types of calls on the service
        @java.lang.Override
        io.grpc.stub.StreamObserver<io.grpc.lookup.v1.RouteLookupResponse> responseObserver) {
  }
  }
    }
    }
        io.grpc.stub.StreamObserver<Resp> responseObserver) {

      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
      };
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
      new io.grpc.stub.AbstractStub.StubFactory<RouteLookupServiceFutureStub>() {
        }
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
    }
      super(channel, callOptions);
   */
  }
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
  }
    return getRouteLookupMethod;
    }

        public RouteLookupServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {


              io.grpc.lookup.v1.RouteLookupResponse>(
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
  /**
    }
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
  // Static method descriptors that strictly reflect the proto.
   * Creates a new async stub that supports all call types for the service
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
        if (result == null) {
        }
   */
    io.grpc.stub.AbstractStub.StubFactory<RouteLookupServiceBlockingV2Stub> factory =
        public RouteLookupServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RouteLookupServiceBlockingV2Stub(channel, callOptions);
  private static final class RouteLookupServiceFileDescriptorSupplier

            new MethodHandlers<
        }
/**
  /**
    /**
}
  }
      }
              .build();
        @java.lang.Override


      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
    io.grpc.MethodDescriptor<io.grpc.lookup.v1.RouteLookupRequest, io.grpc.lookup.v1.RouteLookupResponse> getRouteLookupMethod;
     * <pre>
  private static final int METHODID_ROUTE_LOOKUP = 0;
    public io.grpc.lookup.v1.RouteLookupResponse routeLookup(io.grpc.lookup.v1.RouteLookupRequest request) {
  private static final class MethodHandlers<Req, Resp> implements
          return new RouteLookupServiceBlockingStub(channel, callOptions);
    private RouteLookupServiceStub(
          throw new AssertionError();
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(

    public io.grpc.stub.StreamObserver<Req> invoke(
   */
  public interface AsyncService {
  public static abstract class RouteLookupServiceImplBase
    }
  /**
        @java.lang.Override
  }
package io.grpc.lookup.v1;
              .setSchemaDescriptor(new RouteLookupServiceMethodDescriptorSupplier("RouteLookup"))
  /**
      extends io.grpc.stub.AbstractBlockingStub<RouteLookupServiceBlockingV2Stub> {
  public static final class RouteLookupServiceStub
  public static final class RouteLookupServiceBlockingStub
      return new RouteLookupServiceStub(channel, callOptions);
    return RouteLookupServiceStub.newStub(factory, channel);
  public static RouteLookupServiceBlockingV2Stub newBlockingV2Stub(

    }

  }
    RouteLookupServiceMethodDescriptorSupplier(java.lang.String methodName) {
    @java.lang.Override
  /**
      new io.grpc.stub.AbstractStub.StubFactory<RouteLookupServiceStub>() {
 */
        default:
  }
    return RouteLookupServiceBlockingV2Stub.newStub(factory, channel);

          RouteLookupServiceGrpc.getRouteLookupMethod = getRouteLookupMethod =
  }
    }
          getChannel(), getRouteLookupMethod(), getCallOptions(), request);
      io.grpc.Channel channel) {
    public void routeLookup(io.grpc.lookup.v1.RouteLookupRequest request,
     * Lookup returns a target for a single key.
    @java.lang.Override
              .setSampledToLocalTracing(true)

      this.methodName = methodName;
      extends RouteLookupServiceBaseDescriptorSupplier
      return io.grpc.lookup.v1.RlsProto.getDescriptor();
      io.grpc.lookup.v1.RouteLookupResponse> getRouteLookupMethod;
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
    @java.lang.SuppressWarnings("unchecked")
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
     * </pre>
    MethodHandlers(AsyncService serviceImpl, int methodId) {

    protected RouteLookupServiceFutureStub build(
   */
      }
      return getServiceDescriptor().findMethodByName(methodName);
  }
      fullMethodName = SERVICE_NAME + '/' + "RouteLookup",
              io.grpc.lookup.v1.RouteLookupRequest,

    return RouteLookupServiceFutureStub.newStub(factory, channel);

     */
        }
              .addMethod(getRouteLookupMethod())
      this.methodId = methodId;

                service, METHODID_ROUTE_LOOKUP)))
    /**
      };
          getChannel(), getRouteLookupMethod(), getCallOptions(), request);


    @java.lang.Override

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    public io.grpc.lookup.v1.RouteLookupResponse routeLookup(io.grpc.lookup.v1.RouteLookupRequest request) throws io.grpc.StatusException {
     */

          getRouteLookupMethod(),
        public RouteLookupServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    private final java.lang.String methodName;
      extends io.grpc.stub.AbstractAsyncStub<RouteLookupServiceStub> {
  @io.grpc.stub.annotations.RpcMethod(
      super(channel, callOptions);
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      io.grpc.Channel channel) {
   * A stub to allow clients to do ListenableFuture-style rpc calls to service RouteLookupService.
    default void routeLookup(io.grpc.lookup.v1.RouteLookupRequest request,
              (io.grpc.stub.StreamObserver<io.grpc.lookup.v1.RouteLookupResponse>) responseObserver);
     * Lookup returns a target for a single key.
        case METHODID_ROUTE_LOOKUP:
   */
    }
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRouteLookupMethod(), responseObserver);

          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
   * A stub to allow clients to do asynchronous rpc calls to service RouteLookupService.
          break;
     * <pre>
   */
      extends RouteLookupServiceBaseDescriptorSupplier {
    }
    private final int methodId;
  /**
  }
    private RouteLookupServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  public static io.grpc.MethodDescriptor<io.grpc.lookup.v1.RouteLookupRequest,
    }
          return new RouteLookupServiceFutureStub(channel, callOptions);
    @java.lang.Override



                  io.grpc.lookup.v1.RouteLookupRequest.getDefaultInstance()))
   * Base class for the server implementation of the service RouteLookupService.
     */
          getChannel().newCall(getRouteLookupMethod(), getCallOptions()), request);

      switch (methodId) {
        default:
  private static final class RouteLookupServiceMethodDescriptorSupplier
     * <pre>
    protected RouteLookupServiceStub build(
          getChannel().newCall(getRouteLookupMethod(), getCallOptions()), request, responseObserver);
    return RouteLookupServiceBlockingStub.newStub(factory, channel);
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RouteLookup"))
      return getFileDescriptor().findServiceByName("RouteLookupService");
        @java.lang.Override

