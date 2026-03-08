      }
    return HandshakerServiceBlockingV2Stub.newStub(factory, channel);
        }
    }
      return getFileDescriptor().findServiceByName("HandshakerService");
          getChannel(), getDoHandshakeMethod(), getCallOptions());
              io.grpc.alts.internal.HandshakerReq,

  }
      };


              .setSchemaDescriptor(new HandshakerServiceMethodDescriptorSupplier("DoHandshake"))
      return HandshakerServiceGrpc.bindService(this);
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(

        }
   */
  // Static method descriptors that strictly reflect the proto.
  private static final class MethodHandlers<Req, Resp> implements
 */
    private final AsyncService serviceImpl;
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
    }
    private HandshakerServiceBlockingV2Stub(

      extends io.grpc.stub.AbstractBlockingStub<HandshakerServiceBlockingV2Stub> {
      super(channel, callOptions);
      this.methodName = methodName;
          return new HandshakerServiceFutureStub(channel, callOptions);
     * response before sending next request.
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
    io.grpc.MethodDescriptor<io.grpc.alts.internal.HandshakerReq, io.grpc.alts.internal.HandshakerResp> getDoHandshakeMethod;
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
    return getDoHandshakeMethod;
              .setSchemaDescriptor(new HandshakerServiceFileDescriptorSupplier())
  }
        }

     * service expects to respond. Client does not have to wait for service's
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
     * message with either client_start or server_start followed by one or more
          throw new AssertionError();
     * service expects to respond. Client does not have to wait for service's
      io.grpc.Channel channel) {
     * </pre>
          getChannel().newCall(getDoHandshakeMethod(), getCallOptions()), responseObserver);
  public static abstract class HandshakerServiceImplBase
      extends HandshakerServiceBaseDescriptorSupplier {
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              .addMethod(getDoHandshakeMethod())
  public static final class HandshakerServiceBlockingV2Stub

      new io.grpc.stub.AbstractStub.StubFactory<HandshakerServiceBlockingStub>() {
          return new HandshakerServiceStub(channel, callOptions);
    return HandshakerServiceBlockingStub.newStub(factory, channel);
      implements io.grpc.BindableService, AsyncService {
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
   */
    }

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

      extends io.grpc.stub.AbstractAsyncStub<HandshakerServiceStub> {
  public static HandshakerServiceBlockingStub newBlockingStub(
      };
    }
        case METHODID_DO_HANDSHAKE:

    return HandshakerServiceStub.newStub(factory, channel);
  private static final class HandshakerServiceFileDescriptorSupplier
      extends io.grpc.stub.AbstractBlockingStub<HandshakerServiceBlockingStub> {
        public HandshakerServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
    }
   */

    protected HandshakerServiceStub build(
  }
          getDoHandshakeMethod(),
     * message with either client_start or server_start followed by one or more
    @java.lang.Override
    io.grpc.stub.AbstractStub.StubFactory<HandshakerServiceFutureStub> factory =
    return HandshakerServiceFutureStub.newStub(factory, channel);
        default:
    public io.grpc.stub.StreamObserver<Req> invoke(
      super(channel, callOptions);
    if ((getDoHandshakeMethod = HandshakerServiceGrpc.getDoHandshakeMethod) == null) {
  }
      new io.grpc.stub.AbstractStub.StubFactory<HandshakerServiceStub>() {
      super(channel, callOptions);
        }

      return new HandshakerServiceStub(channel, callOptions);
     * messages with next. Each time client sends a request, the handshaker
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
  @io.grpc.stub.annotations.RpcMethod(
     * <pre>
    }
        result = serviceDescriptor;
public final class HandshakerServiceGrpc {
    io.grpc.stub.AbstractStub.StubFactory<HandshakerServiceBlockingV2Stub> factory =
    @java.lang.Override
  }
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")

  private HandshakerServiceGrpc() {}
  /**

    }
    @java.lang.Override
    protected HandshakerServiceFutureStub build(
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
   */
    @java.lang.Override
        @java.lang.Override
  /**

        public HandshakerServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    }
   * A stub to allow clients to do limited synchronous rpc calls to service HandshakerService.
      return new HandshakerServiceBlockingStub(channel, callOptions);
        default:
  private static final int METHODID_DO_HANDSHAKE = 0;
      synchronized (HandshakerServiceGrpc.class) {
  }
                  io.grpc.alts.internal.HandshakerReq.getDefaultInstance()))
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
          throw new AssertionError();
              (io.grpc.stub.StreamObserver<io.grpc.alts.internal.HandshakerResp>) responseObserver);
                service, METHODID_DO_HANDSHAKE)))
    private final java.lang.String methodName;
/**
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
        @java.lang.Override

   */
      };
                  io.grpc.alts.internal.HandshakerResp.getDefaultInstance()))
   * Creates a new blocking-style stub that supports all types of calls on the service
}

      new io.grpc.stub.AbstractStub.StubFactory<HandshakerServiceFutureStub>() {
  public static final class HandshakerServiceFutureStub
        }
     * </pre>

      requestType = io.grpc.alts.internal.HandshakerReq.class,
    /**
     * messages with next. Each time client sends a request, the handshaker
    HandshakerServiceMethodDescriptorSupplier(java.lang.String methodName) {

   */
      super(channel, callOptions);

    private final int methodId;
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      switch (methodId) {
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.doHandshake(
     * messages with next. Each time client sends a request, the handshaker
  }
    @java.lang.Override
    }

    }
      return new HandshakerServiceBlockingV2Stub(channel, callOptions);

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      }
    if (result == null) {
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
              .build();
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
    protected HandshakerServiceBlockingV2Stub build(
    io.grpc.stub.AbstractStub.StubFactory<HandshakerServiceStub> factory =
    @java.lang.SuppressWarnings("unchecked")
      io.grpc.alts.internal.HandshakerResp> getDoHandshakeMethod() {
    private HandshakerServiceFutureStub(
     * Handshaker service accepts a stream of handshaker request, returning a
  public static HandshakerServiceBlockingV2Stub newBlockingV2Stub(
              .setSampledToLocalTracing(true)

      return getServiceDescriptor().findMethodByName(methodName);
    MethodHandlers(AsyncService serviceImpl, int methodId) {
  }
    HandshakerServiceFileDescriptorSupplier() {}
   */
      responseType = io.grpc.alts.internal.HandshakerResp.class,
          return new HandshakerServiceBlockingV2Stub(channel, callOptions);
        public HandshakerServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  /**
        public HandshakerServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    HandshakerServiceBaseDescriptorSupplier() {}
        }
     * stream of handshaker response. Client is expected to send exactly one

  /**
    return result;
  }
     * </pre>

      io.grpc.Channel channel) {
        io.grpc.stub.StreamObserver<io.grpc.alts.internal.HandshakerResp> responseObserver) {
     * message with either client_start or server_start followed by one or more

    /**
  /**
    private HandshakerServiceBlockingStub(
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
      this.methodId = methodId;
    io.grpc.stub.AbstractStub.StubFactory<HandshakerServiceBlockingStub> factory =
      };
              .build();
      }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  /**
     * stream of handshaker response. Client is expected to send exactly one
        if ((getDoHandshakeMethod = HandshakerServiceGrpc.getDoHandshakeMethod) == null) {
  }
      switch (methodId) {
    @java.lang.SuppressWarnings("unchecked")
    @java.lang.Override
        .addMethod(
   */
  public static final java.lang.String SERVICE_NAME = "grpc.gcp.HandshakerService";
        if (result == null) {
      return io.grpc.alts.internal.HandshakerProto.getDescriptor();
  }
      fullMethodName = SERVICE_NAME + '/' + "DoHandshake",
      io.grpc.alts.internal.HandshakerResp> getDoHandshakeMethod;

   * A stub to allow clients to do ListenableFuture-style rpc calls to service HandshakerService.
  private static final class HandshakerServiceMethodDescriptorSupplier
     * service expects to respond. Client does not have to wait for service's

      new io.grpc.stub.AbstractStub.StubFactory<HandshakerServiceBlockingV2Stub>() {
    }
     * stream of handshaker response. Client is expected to send exactly one

  /**
    }
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
    }
     */

    io.grpc.ServiceDescriptor result = serviceDescriptor;
     * Handshaker service accepts a stream of handshaker request, returning a

    public io.grpc.stub.BlockingClientCall<io.grpc.alts.internal.HandshakerReq, io.grpc.alts.internal.HandshakerResp>
  public interface AsyncService {
     * <pre>
      this.serviceImpl = serviceImpl;
  /**
          return new HandshakerServiceBlockingStub(channel, callOptions);
  public static final class HandshakerServiceBlockingStub

  public static HandshakerServiceStub newStub(io.grpc.Channel channel) {
    /**
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
   * A stub to allow clients to do asynchronous rpc calls to service HandshakerService.
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
     */
      return new HandshakerServiceFutureStub(channel, callOptions);
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
        .build();
        doHandshake() {

          HandshakerServiceGrpc.getDoHandshakeMethod = getDoHandshakeMethod =

    }
   * Creates a new async stub that supports all call types for the service
  }
  private static abstract class HandshakerServiceBaseDescriptorSupplier
    @java.lang.Override

   */
@io.grpc.stub.annotations.GrpcGenerated
              io.grpc.alts.internal.HandshakerResp>(
    }
            new MethodHandlers<
     */
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
      return io.grpc.stub.ClientCalls.blockingBidiStreamingCall(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * Handshaker service accepts a stream of handshaker request, returning a
  public static HandshakerServiceFutureStub newFutureStub(
     * <pre>
  public static io.grpc.MethodDescriptor<io.grpc.alts.internal.HandshakerReq,
      io.grpc.Channel channel) {
  }

    }
    @java.lang.Override
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    }
  /**
  private static volatile io.grpc.MethodDescriptor<io.grpc.alts.internal.HandshakerReq,
  }
      extends io.grpc.stub.AbstractFutureStub<HandshakerServiceFutureStub> {

              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DoHandshake"))

    }
        @java.lang.Override
   * A stub to allow clients to do synchronous rpc calls to service HandshakerService.
        @java.lang.Override
     * response before sending next request.
  }
     * response before sending next request.
      synchronized (HandshakerServiceGrpc.class) {
  /**
import static io.grpc.MethodDescriptor.generateFullMethodName;
   */
    protected HandshakerServiceBlockingStub build(
    }
    @java.lang.Override
  public static final class HandshakerServiceStub
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
      extends HandshakerServiceBaseDescriptorSupplier
    default io.grpc.stub.StreamObserver<io.grpc.alts.internal.HandshakerReq> doHandshake(
    public io.grpc.stub.StreamObserver<io.grpc.alts.internal.HandshakerReq> doHandshake(
              io.grpc.MethodDescriptor.<io.grpc.alts.internal.HandshakerReq, io.grpc.alts.internal.HandshakerResp>newBuilder()
        io.grpc.stub.StreamObserver<io.grpc.alts.internal.HandshakerResp> responseObserver) {
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   * Base class for the server implementation of the service HandshakerService.
    }
    }
  }
    private HandshakerServiceStub(
      }

      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getDoHandshakeMethod(), responseObserver);
  }
package io.grpc.alts.internal;
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
