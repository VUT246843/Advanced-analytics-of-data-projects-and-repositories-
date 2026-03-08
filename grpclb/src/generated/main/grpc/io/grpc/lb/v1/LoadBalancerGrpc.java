        result = serviceDescriptor;

      return io.grpc.stub.ClientCalls.blockingBidiStreamingCall(
  private static volatile io.grpc.MethodDescriptor<io.grpc.lb.v1.LoadBalanceRequest,
     * <pre>
  /**
    LoadBalancerMethodDescriptorSupplier(java.lang.String methodName) {
public final class LoadBalancerGrpc {
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
          getChannel(), getBalanceLoadMethod(), getCallOptions());

                  io.grpc.lb.v1.LoadBalanceRequest.getDefaultInstance()))

              io.grpc.lb.v1.LoadBalanceRequest,
     * </pre>
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    private final AsyncService serviceImpl;
     * Bidirectional rpc to get a list of servers.
      io.grpc.lb.v1.LoadBalanceResponse> getBalanceLoadMethod() {
    }
      return new LoadBalancerBlockingStub(channel, callOptions);
    }

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LoadBalancerBlockingV2Stub(channel, callOptions);
          throw new AssertionError();
  }
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.balanceLoad(
          getChannel().newCall(getBalanceLoadMethod(), getCallOptions()), responseObserver);
      super(channel, callOptions);

      };

      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
  }
        @java.lang.Override
import static io.grpc.MethodDescriptor.generateFullMethodName;
      }
      new io.grpc.stub.AbstractStub.StubFactory<LoadBalancerStub>() {
    LoadBalancerBaseDescriptorSupplier() {}
  }
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
          LoadBalancerGrpc.getBalanceLoadMethod = getBalanceLoadMethod =
  private static final int METHODID_BALANCE_LOAD = 0;
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   */
    @java.lang.Override

    return LoadBalancerBlockingV2Stub.newStub(factory, channel);
    return result;
        default:
   */
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
    }
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
   */
   * A stub to allow clients to do limited synchronous rpc calls to service LoadBalancer.
        }
    }
    return LoadBalancerBlockingStub.newStub(factory, channel);
  private LoadBalancerGrpc() {}
    private final int methodId;

    }
    if ((getBalanceLoadMethod = LoadBalancerGrpc.getBalanceLoadMethod) == null) {
      requestType = io.grpc.lb.v1.LoadBalanceRequest.class,
      new io.grpc.stub.AbstractStub.StubFactory<LoadBalancerBlockingStub>() {
  /**
   */
   * A stub to allow clients to do ListenableFuture-style rpc calls to service LoadBalancer.
    return LoadBalancerStub.newStub(factory, channel);
    io.grpc.stub.AbstractStub.StubFactory<LoadBalancerBlockingStub> factory =
  public static final class LoadBalancerBlockingStub
      fullMethodName = SERVICE_NAME + '/' + "BalanceLoad",
   * Creates a new async stub that supports all call types for the service
        }

              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "BalanceLoad"))
        io.grpc.stub.StreamObserver<io.grpc.lb.v1.LoadBalanceResponse> responseObserver) {
      return io.grpc.lb.v1.LoadBalancerProto.getDescriptor();
              .build();
      this.methodId = methodId;
  }
    @java.lang.Override
    private LoadBalancerBlockingV2Stub(
     * <pre>
  public static LoadBalancerBlockingV2Stub newBlockingV2Stub(
  }
      extends io.grpc.stub.AbstractAsyncStub<LoadBalancerStub> {
  public static LoadBalancerBlockingStub newBlockingStub(
    }
  /**
  public static final java.lang.String SERVICE_NAME = "grpc.lb.v1.LoadBalancer";
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
    protected LoadBalancerBlockingStub build(
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
      super(channel, callOptions);
     */
    }
    @java.lang.Override

    io.grpc.stub.AbstractStub.StubFactory<LoadBalancerStub> factory =

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    /**
@io.grpc.stub.annotations.GrpcGenerated
     * Bidirectional rpc to get a list of servers.
    @java.lang.Override
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
    @java.lang.SuppressWarnings("unchecked")
      io.grpc.Channel channel) {
    protected LoadBalancerFutureStub build(

   * Creates a new blocking-style stub that supports all types of calls on the service
      this.methodName = methodName;
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
      switch (methodId) {

  /**
  private static final class MethodHandlers<Req, Resp> implements

  }

    public io.grpc.stub.StreamObserver<Req> invoke(
   */
      return new LoadBalancerBlockingV2Stub(channel, callOptions);
      return new LoadBalancerStub(channel, callOptions);
      extends io.grpc.stub.AbstractBlockingStub<LoadBalancerBlockingStub> {
              (io.grpc.stub.StreamObserver<io.grpc.lb.v1.LoadBalanceResponse>) responseObserver);

  }
              .addMethod(getBalanceLoadMethod())
  private static final class LoadBalancerFileDescriptorSupplier
          getBalanceLoadMethod(),
  }
     * </pre>
  // Static method descriptors that strictly reflect the proto.
   */

      responseType = io.grpc.lb.v1.LoadBalanceResponse.class,
              .build();

  }
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
  /**
        public LoadBalancerFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    private final java.lang.String methodName;
        public LoadBalancerBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
    }
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
  }
      synchronized (LoadBalancerGrpc.class) {
   */
    /**
        public LoadBalancerBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  private static abstract class LoadBalancerBaseDescriptorSupplier

      };
    }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return getServiceDescriptor().findMethodByName(methodName);
    public io.grpc.stub.BlockingClientCall<io.grpc.lb.v1.LoadBalanceRequest, io.grpc.lb.v1.LoadBalanceResponse>
  public static abstract class LoadBalancerImplBase
  public static final class LoadBalancerFutureStub

  }
        }
    }

          throw new AssertionError();
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
      implements io.grpc.BindableService, AsyncService {
              .setSchemaDescriptor(new LoadBalancerFileDescriptorSupplier())
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
     */
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
 */
      super(channel, callOptions);

    }
              .setSchemaDescriptor(new LoadBalancerMethodDescriptorSupplier("BalanceLoad"))
  }
        balanceLoad() {


    @java.lang.Override
        default:
      }
        public LoadBalancerStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        .build();
        @java.lang.Override
      switch (methodId) {
          return new LoadBalancerStub(channel, callOptions);
    }
      }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        }
    @java.lang.Override
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
    protected LoadBalancerStub build(
            new MethodHandlers<
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
      extends LoadBalancerBaseDescriptorSupplier {
    @java.lang.Override
  }
    return LoadBalancerFutureStub.newStub(factory, channel);
  public static final class LoadBalancerStub

    private LoadBalancerFutureStub(
        .addMethod(
        @java.lang.Override
      io.grpc.Channel channel) {
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {

      }

  public static io.grpc.MethodDescriptor<io.grpc.lb.v1.LoadBalanceRequest,
     * </pre>

   * Base class for the server implementation of the service LoadBalancer.
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  /**
    io.grpc.stub.AbstractStub.StubFactory<LoadBalancerBlockingV2Stub> factory =
  @io.grpc.stub.annotations.RpcMethod(
/**
  }
}

    LoadBalancerFileDescriptorSupplier() {}
  public interface AsyncService {

    private LoadBalancerStub(
    }
    MethodHandlers(AsyncService serviceImpl, int methodId) {
      extends io.grpc.stub.AbstractFutureStub<LoadBalancerFutureStub> {
                service, METHODID_BALANCE_LOAD)))
   */

      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getBalanceLoadMethod(), responseObserver);
   * A stub to allow clients to do synchronous rpc calls to service LoadBalancer.
    /**
        io.grpc.stub.StreamObserver<io.grpc.lb.v1.LoadBalanceResponse> responseObserver) {

  public static LoadBalancerStub newStub(io.grpc.Channel channel) {
        if (result == null) {
      super(channel, callOptions);
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
    protected LoadBalancerBlockingV2Stub build(
    io.grpc.MethodDescriptor<io.grpc.lb.v1.LoadBalanceRequest, io.grpc.lb.v1.LoadBalanceResponse> getBalanceLoadMethod;
    @java.lang.Override
    if (result == null) {
    }
      return getFileDescriptor().findServiceByName("LoadBalancer");
    public io.grpc.stub.StreamObserver<io.grpc.lb.v1.LoadBalanceRequest> balanceLoad(
      return new LoadBalancerFutureStub(channel, callOptions);
          return new LoadBalancerFutureStub(channel, callOptions);
    }
  /**

    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
     * <pre>
      this.serviceImpl = serviceImpl;
      synchronized (LoadBalancerGrpc.class) {
          return new LoadBalancerBlockingStub(channel, callOptions);
  public static final class LoadBalancerBlockingV2Stub
  public static LoadBalancerFutureStub newFutureStub(
package io.grpc.lb.v1;
        }
  }
    }
      io.grpc.Channel channel) {
        @java.lang.Override
  /**
        }

    private LoadBalancerBlockingStub(
      };
   */
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
      extends LoadBalancerBaseDescriptorSupplier
     * Bidirectional rpc to get a list of servers.
    }
        if ((getBalanceLoadMethod = LoadBalancerGrpc.getBalanceLoadMethod) == null) {
    io.grpc.stub.AbstractStub.StubFactory<LoadBalancerFutureStub> factory =
  private static final class LoadBalancerMethodDescriptorSupplier
      };
   * A stub to allow clients to do asynchronous rpc calls to service LoadBalancer.
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    @java.lang.Override
  /**
              io.grpc.lb.v1.LoadBalanceResponse>(
        case METHODID_BALANCE_LOAD:
    }
              .setSampledToLocalTracing(true)

          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
              io.grpc.MethodDescriptor.<io.grpc.lb.v1.LoadBalanceRequest, io.grpc.lb.v1.LoadBalanceResponse>newBuilder()
                  io.grpc.lb.v1.LoadBalanceResponse.getDefaultInstance()))
  /**
      return LoadBalancerGrpc.bindService(this);
    @java.lang.SuppressWarnings("unchecked")
      new io.grpc.stub.AbstractStub.StubFactory<LoadBalancerBlockingV2Stub>() {
  }
      extends io.grpc.stub.AbstractBlockingStub<LoadBalancerBlockingV2Stub> {


    return getBalanceLoadMethod;
      new io.grpc.stub.AbstractStub.StubFactory<LoadBalancerFutureStub>() {
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    }
   */
    }
     */

      io.grpc.lb.v1.LoadBalanceResponse> getBalanceLoadMethod;

    }
  }
    default io.grpc.stub.StreamObserver<io.grpc.lb.v1.LoadBalanceRequest> balanceLoad(
