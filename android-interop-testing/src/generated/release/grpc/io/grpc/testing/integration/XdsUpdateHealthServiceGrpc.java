   */
              io.grpc.testing.integration.EmptyProtos.Empty,

   * </pre>
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
    @java.lang.Override

        if ((getSetNotServingMethod = XdsUpdateHealthServiceGrpc.getSetNotServingMethod) == null) {



  private static final class MethodHandlers<Req, Resp> implements
      }
    /**
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
    private final AsyncService serviceImpl;
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetNotServingMethod(), responseObserver);
    public io.grpc.stub.StreamObserver<Req> invoke(
   * <pre>
    io.grpc.stub.AbstractStub.StubFactory<XdsUpdateHealthServiceFutureStub> factory =

    if ((getSetServingMethod = XdsUpdateHealthServiceGrpc.getSetServingMethod) == null) {
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  @io.grpc.stub.annotations.RpcMethod(
    io.grpc.stub.AbstractStub.StubFactory<XdsUpdateHealthServiceStub> factory =
  /**
    @java.lang.Override
      switch (methodId) {
    public io.grpc.testing.integration.EmptyProtos.Empty setServing(io.grpc.testing.integration.EmptyProtos.Empty request) {
   */
          getChannel().newCall(getSetNotServingMethod(), getCallOptions()), request, responseObserver);
    default void setNotServing(io.grpc.testing.integration.EmptyProtos.Empty request,
    private XdsUpdateHealthServiceBlockingV2Stub(
          io.grpc.stub.ServerCalls.asyncUnaryCall(
          io.grpc.stub.ServerCalls.asyncUnaryCall(
      synchronized (XdsUpdateHealthServiceGrpc.class) {
   * A stub to allow clients to do ListenableFuture-style rpc calls to service XdsUpdateHealthService.
    public io.grpc.testing.integration.EmptyProtos.Empty setNotServing(io.grpc.testing.integration.EmptyProtos.Empty request) throws io.grpc.StatusException {
          getChannel().newCall(getSetServingMethod(), getCallOptions()), request, responseObserver);
   * </pre>
/**
                service, METHODID_SET_NOT_SERVING)))
    private XdsUpdateHealthServiceStub(
        }
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
     */
  }
      implements io.grpc.BindableService, AsyncService {
              .build();
    protected XdsUpdateHealthServiceStub build(
              io.grpc.testing.integration.EmptyProtos.Empty,

   * </pre>
     */

     */
  /**
  public static abstract class XdsUpdateHealthServiceImplBase
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty>) responseObserver);

    return XdsUpdateHealthServiceStub.newStub(factory, channel);
      return new XdsUpdateHealthServiceBlockingV2Stub(channel, callOptions);
      io.grpc.testing.integration.EmptyProtos.Empty> getSetNotServingMethod() {

                service, METHODID_SET_SERVING)))
  private static final int METHODID_SET_SERVING = 0;
    }
      switch (methodId) {
   * A service to remotely control health status of an xDS test server.
  }
     */
      return io.grpc.stub.ClientCalls.futureUnaryCall(

      io.grpc.testing.integration.EmptyProtos.Empty> getSetNotServingMethod;
    }
    @java.lang.Override
        result = serviceDescriptor;
        default:
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.EmptyProtos.Empty>newBuilder()
  public interface AsyncService {
      super(channel, callOptions);
    }
  public static final class XdsUpdateHealthServiceBlockingStub
    /**
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.EmptyProtos.Empty> setNotServing(
          getChannel().newCall(getSetServingMethod(), getCallOptions()), request);
    }
    private XdsUpdateHealthServiceBlockingStub(
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
          throw new AssertionError();
  }
          return new XdsUpdateHealthServiceStub(channel, callOptions);
   * Creates a new ListenableFuture-style stub that supports unary calls on the service

    public void setServing(io.grpc.testing.integration.EmptyProtos.Empty request,
   * <pre>
      responseType = io.grpc.testing.integration.EmptyProtos.Empty.class,
   */
          getChannel(), getSetServingMethod(), getCallOptions(), request);
          getSetNotServingMethod(),
  }
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          return new XdsUpdateHealthServiceBlockingStub(channel, callOptions);
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new XdsUpdateHealthServiceBlockingStub(channel, callOptions);
          getChannel(), getSetServingMethod(), getCallOptions(), request);
    io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.EmptyProtos.Empty> getSetNotServingMethod;


    return XdsUpdateHealthServiceBlockingV2Stub.newStub(factory, channel);
          getSetServingMethod(),
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))

   * A stub to allow clients to do limited synchronous rpc calls to service XdsUpdateHealthService.
        public XdsUpdateHealthServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        @java.lang.Override
    }
      super(channel, callOptions);
      io.grpc.Channel channel) {
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.EmptyProtos.Empty> setServing(
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
     */

        if (result == null) {
  }
   */
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
        @java.lang.Override
      return new XdsUpdateHealthServiceStub(channel, callOptions);
  public static final class XdsUpdateHealthServiceStub
    /**
   */
      }
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetServingMethod(), responseObserver);
          break;
      };
        @java.lang.Override
    MethodHandlers(AsyncService serviceImpl, int methodId) {
      io.grpc.Channel channel) {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
      new io.grpc.stub.AbstractStub.StubFactory<XdsUpdateHealthServiceStub>() {
    @java.lang.SuppressWarnings("unchecked")
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

      synchronized (XdsUpdateHealthServiceGrpc.class) {
              .setSampledToLocalTracing(true)
          serviceImpl.setNotServing((io.grpc.testing.integration.EmptyProtos.Empty) request,
    /**

      io.grpc.Channel channel) {
        if ((getSetServingMethod = XdsUpdateHealthServiceGrpc.getSetServingMethod) == null) {



              .setSampledToLocalTracing(true)

    @java.lang.Override
  public static final java.lang.String SERVICE_NAME = "grpc.testing.XdsUpdateHealthService";
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    }
    }
  /**
        @java.lang.Override
  public static final class XdsUpdateHealthServiceBlockingV2Stub
    }
    /**
public final class XdsUpdateHealthServiceGrpc {
  }
  }
  }
   * <pre>
   * </pre>
    /**

              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
      this.methodId = methodId;
 */
   * Creates a new async stub that supports all call types for the service
 * <pre>
      new io.grpc.stub.AbstractStub.StubFactory<XdsUpdateHealthServiceBlockingStub>() {
    protected XdsUpdateHealthServiceFutureStub build(
    io.grpc.stub.AbstractStub.StubFactory<XdsUpdateHealthServiceBlockingV2Stub> factory =
   * <pre>
        }
      return XdsUpdateHealthServiceGrpc.bindService(this);
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      fullMethodName = SERVICE_NAME + '/' + "SetNotServing",
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.EmptyProtos.Empty>newBuilder()
    }
  }
     */
        default:
  public static XdsUpdateHealthServiceBlockingStub newBlockingStub(
      extends io.grpc.stub.AbstractBlockingStub<XdsUpdateHealthServiceBlockingV2Stub> {
import static io.grpc.MethodDescriptor.generateFullMethodName;
    }
    }

        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
  /**
      }
  public static final class XdsUpdateHealthServiceFutureStub
  }
    /**
      };
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetNotServing"))
 * </pre>
          getChannel(), getSetNotServingMethod(), getCallOptions(), request);
      super(channel, callOptions);
            new MethodHandlers<
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

    private XdsUpdateHealthServiceFutureStub(
   */
   * Base class for the server implementation of the service XdsUpdateHealthService.
    if ((getSetNotServingMethod = XdsUpdateHealthServiceGrpc.getSetNotServingMethod) == null) {
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
      new io.grpc.stub.AbstractStub.StubFactory<XdsUpdateHealthServiceBlockingV2Stub>() {

    }
          XdsUpdateHealthServiceGrpc.getSetServingMethod = getSetServingMethod =
      this.serviceImpl = serviceImpl;
      synchronized (XdsUpdateHealthServiceGrpc.class) {
   * A stub to allow clients to do synchronous rpc calls to service XdsUpdateHealthService.
      extends io.grpc.stub.AbstractBlockingStub<XdsUpdateHealthServiceBlockingStub> {
   * A service to remotely control health status of an xDS test server.
      super(channel, callOptions);
   * A service to remotely control health status of an xDS test server.
  }
        public XdsUpdateHealthServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    }
    io.grpc.stub.AbstractStub.StubFactory<XdsUpdateHealthServiceBlockingStub> factory =
    }
      fullMethodName = SERVICE_NAME + '/' + "SetServing",
      }
        }
    return getSetNotServingMethod;
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
          break;
   * Creates a new blocking-style stub that supports all types of calls on the service
        case METHODID_SET_SERVING:
package io.grpc.testing.integration;
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty>) responseObserver);
              .addMethod(getSetServingMethod())
    public void setNotServing(io.grpc.testing.integration.EmptyProtos.Empty request,

    }
          XdsUpdateHealthServiceGrpc.getSetNotServingMethod = getSetNotServingMethod =
  /**
      extends io.grpc.stub.AbstractFutureStub<XdsUpdateHealthServiceFutureStub> {

     */
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
    public io.grpc.testing.integration.EmptyProtos.Empty setServing(io.grpc.testing.integration.EmptyProtos.Empty request) throws io.grpc.StatusException {
@io.grpc.stub.annotations.GrpcGenerated
  public static XdsUpdateHealthServiceFutureStub newFutureStub(
   * A stub to allow clients to do asynchronous rpc calls to service XdsUpdateHealthService.
      io.grpc.testing.integration.EmptyProtos.Empty> getSetServingMethod;
    }
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
}
        }
    return XdsUpdateHealthServiceBlockingStub.newStub(factory, channel);
     */
  private static final int METHODID_SET_NOT_SERVING = 1;
    /**
    private final int methodId;
        .addMethod(


              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
      io.grpc.stub.ClientCalls.asyncUnaryCall(
  /**
  }
  /**
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
    }
    }
      new io.grpc.stub.AbstractStub.StubFactory<XdsUpdateHealthServiceFutureStub>() {
    return XdsUpdateHealthServiceFutureStub.newStub(factory, channel);
      extends io.grpc.stub.AbstractAsyncStub<XdsUpdateHealthServiceStub> {
      requestType = io.grpc.testing.integration.EmptyProtos.Empty.class,
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
   * <pre>
  private XdsUpdateHealthServiceGrpc() {}
  @io.grpc.stub.annotations.RpcMethod(
        io.grpc.testing.integration.EmptyProtos.Empty request) {
          return new XdsUpdateHealthServiceBlockingV2Stub(channel, callOptions);
    protected XdsUpdateHealthServiceBlockingStub build(
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
   * A service to remotely control health status of an xDS test server.
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
  /**
        .build();
        case METHODID_SET_NOT_SERVING:
      responseType = io.grpc.testing.integration.EmptyProtos.Empty.class,
   * A service to remotely control health status of an xDS test server.
      requestType = io.grpc.testing.integration.EmptyProtos.Empty.class,
     */
    }
    }
      io.grpc.stub.ClientCalls.asyncUnaryCall(
    @java.lang.Override
          throw new AssertionError();
     */
    if (result == null) {
    }
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
        }
   */
  }
    /**
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
   * </pre>
  public static XdsUpdateHealthServiceBlockingV2Stub newBlockingV2Stub(
            new MethodHandlers<
      }
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    return result;

              .build();
          serviceImpl.setServing((io.grpc.testing.integration.EmptyProtos.Empty) request,
      return new XdsUpdateHealthServiceFutureStub(channel, callOptions);
  /**
    @java.lang.SuppressWarnings("unchecked")
   * <pre>
      io.grpc.testing.integration.EmptyProtos.Empty> getSetServingMethod() {
      };
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
  /**
  // Static method descriptors that strictly reflect the proto.
        io.grpc.testing.integration.EmptyProtos.Empty request) {
    }

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  public static XdsUpdateHealthServiceStub newStub(io.grpc.Channel channel) {
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
  }

                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
    return getSetServingMethod;
        public XdsUpdateHealthServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   */
  }
   */
              .build();
          return new XdsUpdateHealthServiceFutureStub(channel, callOptions);
    protected XdsUpdateHealthServiceBlockingV2Stub build(
        public XdsUpdateHealthServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    @java.lang.Override
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetServing"))
   * </pre>
        .addMethod(
   * A service to remotely control health status of an xDS test server.
              io.grpc.testing.integration.EmptyProtos.Empty>(


              .addMethod(getSetNotServingMethod())
    }
    }
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
    }
              io.grpc.testing.integration.EmptyProtos.Empty>(
        }
          getChannel(), getSetNotServingMethod(), getCallOptions(), request);
    default void setServing(io.grpc.testing.integration.EmptyProtos.Empty request,
    public io.grpc.testing.integration.EmptyProtos.Empty setNotServing(io.grpc.testing.integration.EmptyProtos.Empty request) {
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
        }
      };
 * A service to remotely control health status of an xDS test server.

      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
    io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.EmptyProtos.Empty> getSetServingMethod;
    /**
          getChannel().newCall(getSetNotServingMethod(), getCallOptions()), request);




      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
   */
