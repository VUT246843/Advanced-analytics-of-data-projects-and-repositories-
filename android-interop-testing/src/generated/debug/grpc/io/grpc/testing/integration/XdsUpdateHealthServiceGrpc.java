        }
    }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    public io.grpc.testing.integration.EmptyProtos.Empty setServing(io.grpc.testing.integration.EmptyProtos.Empty request) throws io.grpc.StatusException {
      }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    }
    default void setServing(io.grpc.testing.integration.EmptyProtos.Empty request,
          serviceImpl.setServing((io.grpc.testing.integration.EmptyProtos.Empty) request,
    }
    io.grpc.stub.AbstractStub.StubFactory<XdsUpdateHealthServiceFutureStub> factory =
     */
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.EmptyProtos.Empty>newBuilder()
      return new XdsUpdateHealthServiceBlockingStub(channel, callOptions);
    }
        @java.lang.Override
    if (result == null) {
   * </pre>
      io.grpc.Channel channel) {


      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
        @java.lang.Override
  public interface AsyncService {
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
  /**
      };

        case METHODID_SET_SERVING:
    return result;
import static io.grpc.MethodDescriptor.generateFullMethodName;
    }
        @java.lang.Override
     */
package io.grpc.testing.integration;

      return io.grpc.stub.ClientCalls.blockingUnaryCall(
   * <pre>
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
        .addMethod(
      io.grpc.testing.integration.EmptyProtos.Empty> getSetNotServingMethod() {
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
    if ((getSetServingMethod = XdsUpdateHealthServiceGrpc.getSetServingMethod) == null) {
              .setSampledToLocalTracing(true)
  private static final int METHODID_SET_SERVING = 0;
      return XdsUpdateHealthServiceGrpc.bindService(this);
              .build();

  public static final class XdsUpdateHealthServiceStub
    }
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
      super(channel, callOptions);
  private XdsUpdateHealthServiceGrpc() {}
    public void setServing(io.grpc.testing.integration.EmptyProtos.Empty request,
      switch (methodId) {
  }
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
   * A service to remotely control health status of an xDS test server.
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          getSetNotServingMethod(),
        }
 * </pre>

        .build();
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
public final class XdsUpdateHealthServiceGrpc {
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
          break;
  }
      super(channel, callOptions);
  public static final class XdsUpdateHealthServiceBlockingV2Stub
  // Static method descriptors that strictly reflect the proto.
            new MethodHandlers<
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty>) responseObserver);
    return XdsUpdateHealthServiceBlockingStub.newStub(factory, channel);
     */
    return getSetNotServingMethod;
      };
          break;
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        public XdsUpdateHealthServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   * </pre>
    protected XdsUpdateHealthServiceStub build(
     */
        @java.lang.Override
   * A service to remotely control health status of an xDS test server.
        result = serviceDescriptor;
   */
  /**
    /**
        if (result == null) {
      io.grpc.testing.integration.EmptyProtos.Empty> getSetNotServingMethod;
          return new XdsUpdateHealthServiceFutureStub(channel, callOptions);
    default void setNotServing(io.grpc.testing.integration.EmptyProtos.Empty request,
  public static abstract class XdsUpdateHealthServiceImplBase
 * <pre>
  }
  public static XdsUpdateHealthServiceBlockingStub newBlockingStub(
        default:
      synchronized (XdsUpdateHealthServiceGrpc.class) {

    }

              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
                service, METHODID_SET_NOT_SERVING)))


   * A service to remotely control health status of an xDS test server.
      io.grpc.Channel channel) {
     */
      return new XdsUpdateHealthServiceBlockingV2Stub(channel, callOptions);
        io.grpc.testing.integration.EmptyProtos.Empty request) {

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   */

              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetNotServing"))
     */
  /**
      implements io.grpc.BindableService, AsyncService {
   */
          getChannel().newCall(getSetNotServingMethod(), getCallOptions()), request, responseObserver);
    io.grpc.stub.AbstractStub.StubFactory<XdsUpdateHealthServiceStub> factory =


    private final AsyncService serviceImpl;


      return io.grpc.stub.ClientCalls.futureUnaryCall(
 * A service to remotely control health status of an xDS test server.
      return new XdsUpdateHealthServiceFutureStub(channel, callOptions);
          getChannel().newCall(getSetServingMethod(), getCallOptions()), request);
  }
   */
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
              .build();
          getChannel(), getSetServingMethod(), getCallOptions(), request);
  public static final class XdsUpdateHealthServiceBlockingStub
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
    public io.grpc.testing.integration.EmptyProtos.Empty setServing(io.grpc.testing.integration.EmptyProtos.Empty request) {
  private static final int METHODID_SET_NOT_SERVING = 1;
          return new XdsUpdateHealthServiceStub(channel, callOptions);
    }
  public static XdsUpdateHealthServiceBlockingV2Stub newBlockingV2Stub(

    @java.lang.SuppressWarnings("unchecked")
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
      fullMethodName = SERVICE_NAME + '/' + "SetNotServing",
    if ((getSetNotServingMethod = XdsUpdateHealthServiceGrpc.getSetNotServingMethod) == null) {
     */

    }

      responseType = io.grpc.testing.integration.EmptyProtos.Empty.class,
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetNotServingMethod(), responseObserver);
          getChannel(), getSetServingMethod(), getCallOptions(), request);
   */
        public XdsUpdateHealthServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      switch (methodId) {
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
   * A service to remotely control health status of an xDS test server.
      extends io.grpc.stub.AbstractFutureStub<XdsUpdateHealthServiceFutureStub> {
    }
}
      }
   * </pre>
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)

      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
    @java.lang.Override

        public XdsUpdateHealthServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  /**
   * <pre>
   * A stub to allow clients to do synchronous rpc calls to service XdsUpdateHealthService.
    /**
    }
        }
  public static XdsUpdateHealthServiceFutureStub newFutureStub(
    /**
  public static final class XdsUpdateHealthServiceFutureStub
              .build();
   */
    public io.grpc.testing.integration.EmptyProtos.Empty setNotServing(io.grpc.testing.integration.EmptyProtos.Empty request) throws io.grpc.StatusException {
  }


  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    return XdsUpdateHealthServiceStub.newStub(factory, channel);
      this.methodId = methodId;
      };
  }

    }
      new io.grpc.stub.AbstractStub.StubFactory<XdsUpdateHealthServiceStub>() {
    /**
    @java.lang.Override
 */
    public io.grpc.stub.StreamObserver<Req> invoke(

   * A stub to allow clients to do ListenableFuture-style rpc calls to service XdsUpdateHealthService.
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
    /**
   * <pre>
      new io.grpc.stub.AbstractStub.StubFactory<XdsUpdateHealthServiceFutureStub>() {
   * Base class for the server implementation of the service XdsUpdateHealthService.
      };
   */
    io.grpc.ServiceDescriptor result = serviceDescriptor;
        }
      io.grpc.Channel channel) {
          return new XdsUpdateHealthServiceBlockingStub(channel, callOptions);
      new io.grpc.stub.AbstractStub.StubFactory<XdsUpdateHealthServiceBlockingV2Stub>() {
   * </pre>
              io.grpc.testing.integration.EmptyProtos.Empty,
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetServing"))
    }
    }
    }
    @java.lang.Override
  /**

    /**
      responseType = io.grpc.testing.integration.EmptyProtos.Empty.class,
    protected XdsUpdateHealthServiceBlockingV2Stub build(
   * Creates a new blocking-style stub that supports all types of calls on the service
      synchronized (XdsUpdateHealthServiceGrpc.class) {
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
        }
    }
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
  public static final java.lang.String SERVICE_NAME = "grpc.testing.XdsUpdateHealthService";
    protected XdsUpdateHealthServiceBlockingStub build(
      synchronized (XdsUpdateHealthServiceGrpc.class) {
          XdsUpdateHealthServiceGrpc.getSetNotServingMethod = getSetNotServingMethod =
          getSetServingMethod(),

    io.grpc.stub.AbstractStub.StubFactory<XdsUpdateHealthServiceBlockingStub> factory =
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.EmptyProtos.Empty> setNotServing(
  /**
      super(channel, callOptions);
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
              io.grpc.testing.integration.EmptyProtos.Empty,
    }
  }
      requestType = io.grpc.testing.integration.EmptyProtos.Empty.class,
        if ((getSetNotServingMethod = XdsUpdateHealthServiceGrpc.getSetNotServingMethod) == null) {
      io.grpc.testing.integration.EmptyProtos.Empty> getSetServingMethod() {

    io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.EmptyProtos.Empty> getSetNotServingMethod;
        .addMethod(
              io.grpc.testing.integration.EmptyProtos.Empty>(

    private XdsUpdateHealthServiceFutureStub(
   * <pre>
    return getSetServingMethod;
  public static XdsUpdateHealthServiceStub newStub(io.grpc.Channel channel) {
    /**
   * A service to remotely control health status of an xDS test server.
              .addMethod(getSetServingMethod())
    }
        }

@io.grpc.stub.annotations.GrpcGenerated
      }
    MethodHandlers(AsyncService serviceImpl, int methodId) {
   * </pre>
          io.grpc.stub.ServerCalls.asyncUnaryCall(
  }
    }

   * <pre>
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          getChannel(), getSetNotServingMethod(), getCallOptions(), request);
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
    }
    io.grpc.stub.AbstractStub.StubFactory<XdsUpdateHealthServiceBlockingV2Stub> factory =
              .addMethod(getSetNotServingMethod())
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
        if ((getSetServingMethod = XdsUpdateHealthServiceGrpc.getSetServingMethod) == null) {
                service, METHODID_SET_SERVING)))

    io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.EmptyProtos.Empty> getSetServingMethod;
      }
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
    private XdsUpdateHealthServiceBlockingStub(
  /**
          throw new AssertionError();
      extends io.grpc.stub.AbstractBlockingStub<XdsUpdateHealthServiceBlockingV2Stub> {
    }
  @io.grpc.stub.annotations.RpcMethod(
      extends io.grpc.stub.AbstractAsyncStub<XdsUpdateHealthServiceStub> {
          io.grpc.stub.ServerCalls.asyncUnaryCall(
    /**
  }
          XdsUpdateHealthServiceGrpc.getSetServingMethod = getSetServingMethod =

      requestType = io.grpc.testing.integration.EmptyProtos.Empty.class,
    @java.lang.Override
/**
    }
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
     */
      io.grpc.stub.ClientCalls.asyncUnaryCall(
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.EmptyProtos.Empty> setServing(
    return XdsUpdateHealthServiceBlockingV2Stub.newStub(factory, channel);
          throw new AssertionError();
        }
  private static final class MethodHandlers<Req, Resp> implements
          return new XdsUpdateHealthServiceBlockingV2Stub(channel, callOptions);
    }
          getChannel().newCall(getSetServingMethod(), getCallOptions()), request, responseObserver);
  /**
   * A service to remotely control health status of an xDS test server.
  @io.grpc.stub.annotations.RpcMethod(
            new MethodHandlers<
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
      return new XdsUpdateHealthServiceStub(channel, callOptions);
              .setSampledToLocalTracing(true)
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty>) responseObserver);
      new io.grpc.stub.AbstractStub.StubFactory<XdsUpdateHealthServiceBlockingStub>() {

        default:
          getChannel(), getSetNotServingMethod(), getCallOptions(), request);
        public XdsUpdateHealthServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          serviceImpl.setNotServing((io.grpc.testing.integration.EmptyProtos.Empty) request,
    @java.lang.Override
     */
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
    private XdsUpdateHealthServiceBlockingV2Stub(
  /**
   * A stub to allow clients to do limited synchronous rpc calls to service XdsUpdateHealthService.
   * </pre>

      this.serviceImpl = serviceImpl;
    private XdsUpdateHealthServiceStub(
   */
    @java.lang.SuppressWarnings("unchecked")

   * Creates a new async stub that supports all call types for the service
    return XdsUpdateHealthServiceFutureStub.newStub(factory, channel);

  }
    public void setNotServing(io.grpc.testing.integration.EmptyProtos.Empty request,
  }
  /**
      super(channel, callOptions);
      fullMethodName = SERVICE_NAME + '/' + "SetServing",
    /**
   */

    @java.lang.Override
   */
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.EmptyProtos.Empty>newBuilder()
  }
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

   * <pre>
      }
      io.grpc.stub.ClientCalls.asyncUnaryCall(
  }
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
      io.grpc.testing.integration.EmptyProtos.Empty> getSetServingMethod;
   * A stub to allow clients to do asynchronous rpc calls to service XdsUpdateHealthService.
  }
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
    }
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
    }
          getChannel().newCall(getSetNotServingMethod(), getCallOptions()), request);
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    protected XdsUpdateHealthServiceFutureStub build(
      return io.grpc.stub.ClientCalls.futureUnaryCall(
  }

    public io.grpc.testing.integration.EmptyProtos.Empty setNotServing(io.grpc.testing.integration.EmptyProtos.Empty request) {

                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
        io.grpc.testing.integration.EmptyProtos.Empty request) {
      extends io.grpc.stub.AbstractBlockingStub<XdsUpdateHealthServiceBlockingStub> {
    private final int methodId;
        case METHODID_SET_NOT_SERVING:
     */
    /**
              io.grpc.testing.integration.EmptyProtos.Empty>(
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetServingMethod(), responseObserver);
