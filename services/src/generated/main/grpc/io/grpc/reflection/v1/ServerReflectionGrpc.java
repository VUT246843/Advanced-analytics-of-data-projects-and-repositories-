      }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    public io.grpc.stub.StreamObserver<io.grpc.reflection.v1.ServerReflectionRequest> serverReflectionInfo(
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
  }
     * The reflection service is structured as a bidirectional stream, ensuring
  }
        .build();

    io.grpc.MethodDescriptor<io.grpc.reflection.v1.ServerReflectionRequest, io.grpc.reflection.v1.ServerReflectionResponse> getServerReflectionInfoMethod;
   * A stub to allow clients to do asynchronous rpc calls to service ServerReflection.
    return ServerReflectionBlockingStub.newStub(factory, channel);

  }
  private static abstract class ServerReflectionBaseDescriptorSupplier
  // Static method descriptors that strictly reflect the proto.
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    protected ServerReflectionStub build(
              io.grpc.reflection.v1.ServerReflectionRequest,
        default:
      switch (methodId) {


    private ServerReflectionBlockingStub(
        io.grpc.stub.StreamObserver<io.grpc.reflection.v1.ServerReflectionResponse> responseObserver) {
   * A stub to allow clients to do limited synchronous rpc calls to service ServerReflection.
 */
          throw new AssertionError();
   */
        io.grpc.stub.StreamObserver<Resp> responseObserver) {

          getChannel().newCall(getServerReflectionInfoMethod(), getCallOptions()), responseObserver);
      io.grpc.reflection.v1.ServerReflectionResponse> getServerReflectionInfoMethod;
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
  }
    }
      extends ServerReflectionBaseDescriptorSupplier {
                  io.grpc.reflection.v1.ServerReflectionRequest.getDefaultInstance()))

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      extends io.grpc.stub.AbstractFutureStub<ServerReflectionFutureStub> {
   */
        }

  public static final class ServerReflectionFutureStub
    private final int methodId;
    private final AsyncService serviceImpl;
      extends io.grpc.stub.AbstractBlockingStub<ServerReflectionBlockingV2Stub> {
      extends ServerReflectionBaseDescriptorSupplier

      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    }
    private ServerReflectionBlockingV2Stub(
    protected ServerReflectionFutureStub build(
      synchronized (ServerReflectionGrpc.class) {

      super(channel, callOptions);
        public ServerReflectionStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      };
    io.grpc.stub.AbstractStub.StubFactory<ServerReflectionBlockingStub> factory =
    @java.lang.Override


    @java.lang.Override
          return new ServerReflectionStub(channel, callOptions);
    return ServerReflectionFutureStub.newStub(factory, channel);
    }
        @java.lang.Override
     * all related requests go to a single server.
   */
  public static final class ServerReflectionStub
    return result;
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
      io.grpc.Channel channel) {
                service, METHODID_SERVER_REFLECTION_INFO)))
              .build();
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   * A stub to allow clients to do synchronous rpc calls to service ServerReflection.
    ServerReflectionFileDescriptorSupplier() {}
      this.methodName = methodName;
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ServerReflectionInfo"))


    }
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
  public static ServerReflectionBlockingV2Stub newBlockingV2Stub(
        }

      extends io.grpc.stub.AbstractBlockingStub<ServerReflectionBlockingStub> {
   */
    @java.lang.Override
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        public ServerReflectionFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * all related requests go to a single server.

      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
        if (result == null) {
      extends io.grpc.stub.AbstractAsyncStub<ServerReflectionStub> {
@io.grpc.stub.annotations.GrpcGenerated
    @java.lang.Override
        .addMethod(
      }
}
    @java.lang.Override
  /**
            new MethodHandlers<
      super(channel, callOptions);
    io.grpc.stub.AbstractStub.StubFactory<ServerReflectionBlockingV2Stub> factory =
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      io.grpc.reflection.v1.ServerReflectionResponse> getServerReflectionInfoMethod() {
    }
  }
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
      io.grpc.Channel channel) {
    private ServerReflectionFutureStub(
      new io.grpc.stub.AbstractStub.StubFactory<ServerReflectionBlockingStub>() {
  }
      return new ServerReflectionBlockingStub(channel, callOptions);
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
   * Creates a new blocking-style stub that supports all types of calls on the service
          return new ServerReflectionBlockingStub(channel, callOptions);
    /**
              io.grpc.reflection.v1.ServerReflectionResponse>(
          return new ServerReflectionFutureStub(channel, callOptions);
      return new ServerReflectionStub(channel, callOptions);
    }

import static io.grpc.MethodDescriptor.generateFullMethodName;
    }
      new io.grpc.stub.AbstractStub.StubFactory<ServerReflectionStub>() {
     * </pre>
      new io.grpc.stub.AbstractStub.StubFactory<ServerReflectionBlockingV2Stub>() {

     */
      this.methodId = methodId;
    protected ServerReflectionBlockingV2Stub build(
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
   */

  }
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
package io.grpc.reflection.v1;
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getServerReflectionInfoMethod(), responseObserver);
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())

        @java.lang.Override
    public io.grpc.stub.StreamObserver<Req> invoke(
  public static final class ServerReflectionBlockingV2Stub
      return io.grpc.reflection.v1.ServerReflectionProto.getDescriptor();

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
              .build();
    return getServerReflectionInfoMethod;
     * The reflection service is structured as a bidirectional stream, ensuring
    /**
              .addMethod(getServerReflectionInfoMethod())
     * </pre>
    }
  private static final class ServerReflectionFileDescriptorSupplier
     * <pre>
    @java.lang.Override


        @java.lang.Override
          throw new AssertionError();
    }
  /**
      };
  }

  private static final class ServerReflectionMethodDescriptorSupplier

    }
  private static final int METHODID_SERVER_REFLECTION_INFO = 0;

    }
              .setSchemaDescriptor(new ServerReflectionMethodDescriptorSupplier("ServerReflectionInfo"))
                  io.grpc.reflection.v1.ServerReflectionResponse.getDefaultInstance()))
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   */
        }
  }
  public static ServerReflectionFutureStub newFutureStub(
    if (result == null) {
      }
          getServerReflectionInfoMethod(),
    return ServerReflectionStub.newStub(factory, channel);

    return ServerReflectionBlockingV2Stub.newStub(factory, channel);
    }
   * A stub to allow clients to do ListenableFuture-style rpc calls to service ServerReflection.
      switch (methodId) {
    io.grpc.stub.AbstractStub.StubFactory<ServerReflectionFutureStub> factory =
  public static final java.lang.String SERVICE_NAME = "grpc.reflection.v1.ServerReflection";
   */
        io.grpc.stub.StreamObserver<io.grpc.reflection.v1.ServerReflectionResponse> responseObserver) {

  @io.grpc.stub.annotations.RpcMethod(
        }
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
        serverReflectionInfo() {
        result = serviceDescriptor;
   */
   */
      this.serviceImpl = serviceImpl;
    public io.grpc.stub.BlockingClientCall<io.grpc.reflection.v1.ServerReflectionRequest, io.grpc.reflection.v1.ServerReflectionResponse>

  }
  }

  }
      super(channel, callOptions);
    /**
              .setSampledToLocalTracing(true)
        public ServerReflectionBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    }
      return ServerReflectionGrpc.bindService(this);
  }
  public interface AsyncService {
  /**
    ServerReflectionMethodDescriptorSupplier(java.lang.String methodName) {
public final class ServerReflectionGrpc {
     * <pre>
  /**
      };
      fullMethodName = SERVICE_NAME + '/' + "ServerReflectionInfo",
      return new ServerReflectionBlockingV2Stub(channel, callOptions);

    }
  public static ServerReflectionStub newStub(io.grpc.Channel channel) {
      super(channel, callOptions);

  /**
  /**
  public static ServerReflectionBlockingStub newBlockingStub(
      };
    }

      requestType = io.grpc.reflection.v1.ServerReflectionRequest.class,
  private ServerReflectionGrpc() {}
    }
    io.grpc.ServiceDescriptor result = serviceDescriptor;
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
  private static final class MethodHandlers<Req, Resp> implements

      responseType = io.grpc.reflection.v1.ServerReflectionResponse.class,
        default:
        if ((getServerReflectionInfoMethod = ServerReflectionGrpc.getServerReflectionInfoMethod) == null) {
    }
      return getServiceDescriptor().findMethodByName(methodName);

        }
    if ((getServerReflectionInfoMethod = ServerReflectionGrpc.getServerReflectionInfoMethod) == null) {
  /**
  }
        case METHODID_SERVER_REFLECTION_INFO:
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
    private ServerReflectionStub(
     * The reflection service is structured as a bidirectional stream, ensuring
    protected ServerReflectionBlockingStub build(
          getChannel(), getServerReflectionInfoMethod(), getCallOptions());
  public static io.grpc.MethodDescriptor<io.grpc.reflection.v1.ServerReflectionRequest,
     */
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
          ServerReflectionGrpc.getServerReflectionInfoMethod = getServerReflectionInfoMethod =
              (io.grpc.stub.StreamObserver<io.grpc.reflection.v1.ServerReflectionResponse>) responseObserver);
      return new ServerReflectionFutureStub(channel, callOptions);
    }
  /**
      }
   * Creates a new async stub that supports all call types for the service
    MethodHandlers(AsyncService serviceImpl, int methodId) {
  /**
    private final java.lang.String methodName;
        }
      new io.grpc.stub.AbstractStub.StubFactory<ServerReflectionFutureStub>() {
    @java.lang.SuppressWarnings("unchecked")
        @java.lang.Override
      io.grpc.Channel channel) {
    }
   */
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return getFileDescriptor().findServiceByName("ServerReflection");
    io.grpc.stub.AbstractStub.StubFactory<ServerReflectionStub> factory =
              .setSchemaDescriptor(new ServerReflectionFileDescriptorSupplier())
  }
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.serverReflectionInfo(

      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
  public static abstract class ServerReflectionImplBase
    @java.lang.Override
          return new ServerReflectionBlockingV2Stub(channel, callOptions);
    }
     * </pre>
      implements io.grpc.BindableService, AsyncService {
  }
     */
     * all related requests go to a single server.
     * <pre>
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(

    @java.lang.Override
              io.grpc.MethodDescriptor.<io.grpc.reflection.v1.ServerReflectionRequest, io.grpc.reflection.v1.ServerReflectionResponse>newBuilder()
  }
  /**
    default io.grpc.stub.StreamObserver<io.grpc.reflection.v1.ServerReflectionRequest> serverReflectionInfo(
   * Base class for the server implementation of the service ServerReflection.
  public static final class ServerReflectionBlockingStub
    ServerReflectionBaseDescriptorSupplier() {}
    }
    @java.lang.SuppressWarnings("unchecked")

      return io.grpc.stub.ClientCalls.blockingBidiStreamingCall(
  private static volatile io.grpc.MethodDescriptor<io.grpc.reflection.v1.ServerReflectionRequest,
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
/**
      synchronized (ServerReflectionGrpc.class) {
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
        public ServerReflectionBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

    @java.lang.Override
