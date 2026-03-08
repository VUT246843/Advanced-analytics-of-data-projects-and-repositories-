    private ServerReflectionFutureStub(
   */
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
 */
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
     * </pre>
      new io.grpc.stub.AbstractStub.StubFactory<ServerReflectionBlockingStub>() {
        }
  public static io.grpc.MethodDescriptor<io.grpc.reflection.v1alpha.ServerReflectionRequest,
    return result;
  /**
      super(channel, callOptions);
     */

    io.grpc.stub.AbstractStub.StubFactory<ServerReflectionBlockingStub> factory =
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)

public final class ServerReflectionGrpc {
    }


     * </pre>

    }
  }
  public static final class ServerReflectionFutureStub
  }

                  io.grpc.reflection.v1alpha.ServerReflectionRequest.getDefaultInstance()))
                  io.grpc.reflection.v1alpha.ServerReflectionResponse.getDefaultInstance()))
    @java.lang.Override
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
      return new ServerReflectionBlockingV2Stub(channel, callOptions);
  /**
    protected ServerReflectionBlockingStub build(
  /**
    }
          getServerReflectionInfoMethod(),
      switch (methodId) {
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        public ServerReflectionBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
    public io.grpc.stub.BlockingClientCall<io.grpc.reflection.v1alpha.ServerReflectionRequest, io.grpc.reflection.v1alpha.ServerReflectionResponse>
    public io.grpc.stub.StreamObserver<Req> invoke(
    @java.lang.SuppressWarnings("unchecked")
      extends io.grpc.stub.AbstractBlockingStub<ServerReflectionBlockingStub> {
   */
  }
    io.grpc.stub.AbstractStub.StubFactory<ServerReflectionFutureStub> factory =
  /**
  /**
   */
      super(channel, callOptions);

  }
  // Static method descriptors that strictly reflect the proto.

    @java.lang.Override
        }
      new io.grpc.stub.AbstractStub.StubFactory<ServerReflectionBlockingV2Stub>() {
            new MethodHandlers<
      return getFileDescriptor().findServiceByName("ServerReflection");
  }
  private static final class MethodHandlers<Req, Resp> implements
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

     */
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
    io.grpc.ServiceDescriptor result = serviceDescriptor;
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    }

   * A stub to allow clients to do synchronous rpc calls to service ServerReflection.
    return ServerReflectionStub.newStub(factory, channel);
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ServerReflectionInfo"))
  }
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
    /**
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
              .setSchemaDescriptor(new ServerReflectionFileDescriptorSupplier())
        public ServerReflectionFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    /**
      extends io.grpc.stub.AbstractBlockingStub<ServerReflectionBlockingV2Stub> {
    }
   * A stub to allow clients to do ListenableFuture-style rpc calls to service ServerReflection.
        .build();
  public static abstract class ServerReflectionImplBase
   * Creates a new ListenableFuture-style stub that supports unary calls on the service

    io.grpc.MethodDescriptor<io.grpc.reflection.v1alpha.ServerReflectionRequest, io.grpc.reflection.v1alpha.ServerReflectionResponse> getServerReflectionInfoMethod;
    @java.lang.Override
      extends ServerReflectionBaseDescriptorSupplier {
    }
                service, METHODID_SERVER_REFLECTION_INFO)))


    io.grpc.stub.AbstractStub.StubFactory<ServerReflectionStub> factory =
      extends ServerReflectionBaseDescriptorSupplier
    @java.lang.Override
        @java.lang.Override
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getServerReflectionInfoMethod(), responseObserver);
      io.grpc.reflection.v1alpha.ServerReflectionResponse> getServerReflectionInfoMethod() {
/**
    @java.lang.Override
  /**
        public ServerReflectionBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    }
    ServerReflectionBaseDescriptorSupplier() {}

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        if ((getServerReflectionInfoMethod = ServerReflectionGrpc.getServerReflectionInfoMethod) == null) {
  }
      super(channel, callOptions);
  /**
   */
              (io.grpc.stub.StreamObserver<io.grpc.reflection.v1alpha.ServerReflectionResponse>) responseObserver);
          throw new AssertionError();
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
package io.grpc.reflection.v1alpha;
      };
   * A stub to allow clients to do limited synchronous rpc calls to service ServerReflection.
      return new ServerReflectionBlockingStub(channel, callOptions);
  private static final class ServerReflectionMethodDescriptorSupplier
    ServerReflectionFileDescriptorSupplier() {}
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
    return ServerReflectionFutureStub.newStub(factory, channel);
  }


      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.serverReflectionInfo(
  }
    private final int methodId;
        serverReflectionInfo() {

      return io.grpc.stub.ClientCalls.blockingBidiStreamingCall(
    }
    }
      requestType = io.grpc.reflection.v1alpha.ServerReflectionRequest.class,
      }
    @java.lang.Override
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
   */
  public static final class ServerReflectionStub
    return ServerReflectionBlockingStub.newStub(factory, channel);
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
  public static final java.lang.String SERVICE_NAME = "grpc.reflection.v1alpha.ServerReflection";

              io.grpc.MethodDescriptor.<io.grpc.reflection.v1alpha.ServerReflectionRequest, io.grpc.reflection.v1alpha.ServerReflectionResponse>newBuilder()
      io.grpc.Channel channel) {
      return getServiceDescriptor().findMethodByName(methodName);
  }
     * <pre>
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
              .addMethod(getServerReflectionInfoMethod())
    private ServerReflectionBlockingV2Stub(
    return getServerReflectionInfoMethod;


      io.grpc.Channel channel) {
        case METHODID_SERVER_REFLECTION_INFO:
    private ServerReflectionStub(
}
  @io.grpc.stub.annotations.RpcMethod(
      extends io.grpc.stub.AbstractFutureStub<ServerReflectionFutureStub> {
      return new ServerReflectionFutureStub(channel, callOptions);
  }
   */
      }
@io.grpc.stub.annotations.GrpcGenerated
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
    @java.lang.Override
     * <pre>
   * Creates a new blocking-style stub that supports all types of calls on the service
        default:
    }
    }
     */
   * Creates a new async stub that supports all call types for the service

      return new ServerReflectionStub(channel, callOptions);
    protected ServerReflectionFutureStub build(
      fullMethodName = SERVICE_NAME + '/' + "ServerReflectionInfo",
      };
        @java.lang.Override
    }

      synchronized (ServerReflectionGrpc.class) {
    /**
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ServerReflectionStub(channel, callOptions);
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          getChannel(), getServerReflectionInfoMethod(), getCallOptions());
        .addMethod(
  /**
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {

              .build();
        }
      responseType = io.grpc.reflection.v1alpha.ServerReflectionResponse.class,
  }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * all related requests go to a single server.
    }
      io.grpc.Channel channel) {
    }
import static io.grpc.MethodDescriptor.generateFullMethodName;
      return ServerReflectionGrpc.bindService(this);
          throw new AssertionError();
  }
        @java.lang.Override
        if (result == null) {
    MethodHandlers(AsyncService serviceImpl, int methodId) {
        default:
   */
     * The reflection service is structured as a bidirectional stream, ensuring
    }
        io.grpc.stub.StreamObserver<io.grpc.reflection.v1alpha.ServerReflectionResponse> responseObserver) {

  }
    private final java.lang.String methodName;

    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<io.grpc.reflection.v1alpha.ServerReflectionRequest> serverReflectionInfo(
    default io.grpc.stub.StreamObserver<io.grpc.reflection.v1alpha.ServerReflectionRequest> serverReflectionInfo(
  private ServerReflectionGrpc() {}
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
     * <pre>

          getChannel().newCall(getServerReflectionInfoMethod(), getCallOptions()), responseObserver);
      synchronized (ServerReflectionGrpc.class) {

    if ((getServerReflectionInfoMethod = ServerReflectionGrpc.getServerReflectionInfoMethod) == null) {
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
  public static final class ServerReflectionBlockingV2Stub
              .setSampledToLocalTracing(true)


    protected ServerReflectionBlockingV2Stub build(
    if (result == null) {
    private final AsyncService serviceImpl;
              io.grpc.reflection.v1alpha.ServerReflectionResponse>(
  }
  public static ServerReflectionBlockingV2Stub newBlockingV2Stub(

          return new ServerReflectionFutureStub(channel, callOptions);
     * The reflection service is structured as a bidirectional stream, ensuring
      io.grpc.reflection.v1alpha.ServerReflectionResponse> getServerReflectionInfoMethod;

        }
   * A stub to allow clients to do asynchronous rpc calls to service ServerReflection.
     * all related requests go to a single server.
  public interface AsyncService {
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {

     * </pre>
              io.grpc.reflection.v1alpha.ServerReflectionRequest,
     * The reflection service is structured as a bidirectional stream, ensuring
  public static final class ServerReflectionBlockingStub
      return io.grpc.reflection.v1alpha.ServerReflectionProto.getDescriptor();

      };
   */
  private static final class ServerReflectionFileDescriptorSupplier
    protected ServerReflectionStub build(
    }
        @java.lang.Override
   */
      extends io.grpc.stub.AbstractAsyncStub<ServerReflectionStub> {

    ServerReflectionMethodDescriptorSupplier(java.lang.String methodName) {
    }
        result = serviceDescriptor;
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      this.methodName = methodName;
      this.serviceImpl = serviceImpl;
    }
  }
      this.methodId = methodId;
      new io.grpc.stub.AbstractStub.StubFactory<ServerReflectionFutureStub>() {
     * all related requests go to a single server.
      }
   */
      };
        public ServerReflectionStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        }
        }
    @java.lang.Override
  private static abstract class ServerReflectionBaseDescriptorSupplier
      super(channel, callOptions);
    @java.lang.Override
          return new ServerReflectionBlockingStub(channel, callOptions);
  private static final int METHODID_SERVER_REFLECTION_INFO = 0;
  /**
    private ServerReflectionBlockingStub(
    }
  public static ServerReflectionStub newStub(io.grpc.Channel channel) {
      new io.grpc.stub.AbstractStub.StubFactory<ServerReflectionStub>() {
    io.grpc.stub.AbstractStub.StubFactory<ServerReflectionBlockingV2Stub> factory =
  public static ServerReflectionFutureStub newFutureStub(

  private static volatile io.grpc.MethodDescriptor<io.grpc.reflection.v1alpha.ServerReflectionRequest,
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
          return new ServerReflectionBlockingV2Stub(channel, callOptions);
        io.grpc.stub.StreamObserver<io.grpc.reflection.v1alpha.ServerReflectionResponse> responseObserver) {
      }
    }

  public static ServerReflectionBlockingStub newBlockingStub(
  /**
              .build();
          ServerReflectionGrpc.getServerReflectionInfoMethod = getServerReflectionInfoMethod =


    }
    return ServerReflectionBlockingV2Stub.newStub(factory, channel);
              .setSchemaDescriptor(new ServerReflectionMethodDescriptorSupplier("ServerReflectionInfo"))
  }
      switch (methodId) {
      implements io.grpc.BindableService, AsyncService {
   * Base class for the server implementation of the service ServerReflection.
