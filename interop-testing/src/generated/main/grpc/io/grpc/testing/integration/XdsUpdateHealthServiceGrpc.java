   * Creates a new blocking-style stub that supports all types of calls on the service
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
        @java.lang.Override
  }

/**
    }
        public XdsUpdateHealthServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      implements io.grpc.BindableService, AsyncService {


      return new XdsUpdateHealthServiceFutureStub(channel, callOptions);
    private XdsUpdateHealthServiceFutureStub(
        default:
    /**

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

     */

    }
    protected XdsUpdateHealthServiceStub build(
          serviceImpl.setNotServing((io.grpc.testing.integration.EmptyProtos.Empty) request,
        default:
              .setSampledToLocalTracing(true)
    /**
     */
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetServingMethod(), responseObserver);
      return new XdsUpdateHealthServiceBlockingStub(channel, callOptions);
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    private final AsyncService serviceImpl;
    }
  }
          break;
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.EmptyProtos.Empty> setNotServing(
      };
        @java.lang.Override
      extends io.grpc.stub.AbstractFutureStub<XdsUpdateHealthServiceFutureStub> {
    /**
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    }
   * <pre>

  public static XdsUpdateHealthServiceBlockingStub newBlockingStub(
    }
    return XdsUpdateHealthServiceBlockingStub.newStub(factory, channel);
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  private static final int METHODID_SET_NOT_SERVING = 1;
              io.grpc.testing.integration.EmptyProtos.Empty>(
          getChannel(), getSetNotServingMethod(), getCallOptions(), request);
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    @java.lang.Override
  private static final class MethodHandlers<Req, Resp> implements
    }
        }


   */
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
          throw new AssertionError();
    }
   */
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
      }
      io.grpc.testing.integration.EmptyProtos.Empty> getSetNotServingMethod;
      extends io.grpc.stub.AbstractAsyncStub<XdsUpdateHealthServiceStub> {

     */

        }
        io.grpc.testing.integration.EmptyProtos.Empty request) {
        }
    }

    /**
    public void setServing(io.grpc.testing.integration.EmptyProtos.Empty request,
  // Static method descriptors that strictly reflect the proto.
   */
    io.grpc.ServiceDescriptor result = serviceDescriptor;
   * </pre>
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,

    public io.grpc.stub.StreamObserver<Req> invoke(
   * <pre>
   * A stub to allow clients to do asynchronous rpc calls to service XdsUpdateHealthService.
    }
        @java.lang.Override
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
  /**
            new MethodHandlers<
   * <pre>
      this.methodId = methodId;
      extends io.grpc.stub.AbstractBlockingStub<XdsUpdateHealthServiceBlockingStub> {
      responseType = io.grpc.testing.integration.EmptyProtos.Empty.class,
    return XdsUpdateHealthServiceStub.newStub(factory, channel);
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty>) responseObserver);

      return io.grpc.testing.integration.Test.getDescriptor();
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
  }
          throw new AssertionError();
   * A service to remotely control health status of an xDS test server.
  private static final int METHODID_SET_SERVING = 0;
        if ((getSetNotServingMethod = XdsUpdateHealthServiceGrpc.getSetNotServingMethod) == null) {
  public static final class XdsUpdateHealthServiceBlockingStub
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
              io.grpc.testing.integration.EmptyProtos.Empty,
      synchronized (XdsUpdateHealthServiceGrpc.class) {
    @java.lang.Override
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetNotServing"))
     */
              io.grpc.testing.integration.EmptyProtos.Empty>(
      super(channel, callOptions);
      switch (methodId) {
    private final java.lang.String methodName;
    }
          serviceImpl.setServing((io.grpc.testing.integration.EmptyProtos.Empty) request,
    io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.EmptyProtos.Empty> getSetServingMethod;
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
   */
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
   */
   * <pre>
    public io.grpc.testing.integration.EmptyProtos.Empty setServing(io.grpc.testing.integration.EmptyProtos.Empty request) {

    return getSetServingMethod;
              .build();

                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
    io.grpc.stub.AbstractStub.StubFactory<XdsUpdateHealthServiceStub> factory =
  @io.grpc.stub.annotations.RpcMethod(
    @java.lang.Override

              io.grpc.MethodDescriptor.<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.EmptyProtos.Empty>newBuilder()
   * </pre>
      extends io.grpc.stub.AbstractBlockingStub<XdsUpdateHealthServiceBlockingV2Stub> {
    public io.grpc.testing.integration.EmptyProtos.Empty setNotServing(io.grpc.testing.integration.EmptyProtos.Empty request) {
      new io.grpc.stub.AbstractStub.StubFactory<XdsUpdateHealthServiceBlockingV2Stub>() {
      super(channel, callOptions);
              .setSchemaDescriptor(new XdsUpdateHealthServiceFileDescriptorSupplier())
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
    protected XdsUpdateHealthServiceBlockingStub build(
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
    @java.lang.Override

  /**
              .setSchemaDescriptor(new XdsUpdateHealthServiceMethodDescriptorSupplier("SetServing"))
    }
      responseType = io.grpc.testing.integration.EmptyProtos.Empty.class,
   * <pre>
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
  }
        public XdsUpdateHealthServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {


    }
          io.grpc.stub.ServerCalls.asyncUnaryCall(
    if (result == null) {
              .setSampledToLocalTracing(true)
          XdsUpdateHealthServiceGrpc.getSetNotServingMethod = getSetNotServingMethod =
      fullMethodName = SERVICE_NAME + '/' + "SetServing",
 * <pre>
    /**
          getSetNotServingMethod(),
    @java.lang.SuppressWarnings("unchecked")
      this.methodName = methodName;
          getChannel().newCall(getSetServingMethod(), getCallOptions()), request, responseObserver);
      return io.grpc.stub.ClientCalls.futureUnaryCall(
      io.grpc.testing.integration.EmptyProtos.Empty> getSetNotServingMethod() {
    /**

    }
      fullMethodName = SERVICE_NAME + '/' + "SetNotServing",
package io.grpc.testing.integration;
            new MethodHandlers<
 */
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty>) responseObserver);


   * A service to remotely control health status of an xDS test server.
   */
    }
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
    XdsUpdateHealthServiceFileDescriptorSupplier() {}
      }
    @java.lang.Override
    }
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
              io.grpc.testing.integration.EmptyProtos.Empty,
  }

      return new XdsUpdateHealthServiceStub(channel, callOptions);
        if ((getSetServingMethod = XdsUpdateHealthServiceGrpc.getSetServingMethod) == null) {

      super(channel, callOptions);

    }
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
  public static final class XdsUpdateHealthServiceBlockingV2Stub
    private XdsUpdateHealthServiceBlockingV2Stub(
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
  }
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
    MethodHandlers(AsyncService serviceImpl, int methodId) {
   * </pre>
    }
    public io.grpc.testing.integration.EmptyProtos.Empty setNotServing(io.grpc.testing.integration.EmptyProtos.Empty request) throws io.grpc.StatusException {
  public static abstract class XdsUpdateHealthServiceImplBase

  }
      requestType = io.grpc.testing.integration.EmptyProtos.Empty.class,
      this.serviceImpl = serviceImpl;

    return XdsUpdateHealthServiceFutureStub.newStub(factory, channel);
      io.grpc.Channel channel) {
      }
    }

      io.grpc.testing.integration.EmptyProtos.Empty> getSetServingMethod() {
  public static XdsUpdateHealthServiceStub newStub(io.grpc.Channel channel) {

  public static XdsUpdateHealthServiceFutureStub newFutureStub(
   */
      synchronized (XdsUpdateHealthServiceGrpc.class) {
              .addMethod(getSetNotServingMethod())
              .build();
  public static XdsUpdateHealthServiceBlockingV2Stub newBlockingV2Stub(
     */
   */
    io.grpc.stub.AbstractStub.StubFactory<XdsUpdateHealthServiceFutureStub> factory =
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<XdsUpdateHealthServiceBlockingV2Stub> factory =
  /**
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)


        result = serviceDescriptor;
    @java.lang.SuppressWarnings("unchecked")
  private static final class XdsUpdateHealthServiceFileDescriptorSupplier

        .build();
          getChannel(), getSetServingMethod(), getCallOptions(), request);
    return result;
    public void setNotServing(io.grpc.testing.integration.EmptyProtos.Empty request,
  }
              .setSchemaDescriptor(new XdsUpdateHealthServiceMethodDescriptorSupplier("SetNotServing"))
    }
    }
      return getServiceDescriptor().findMethodByName(methodName);
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.EmptyProtos.Empty>newBuilder()
        public XdsUpdateHealthServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

  /**
        io.grpc.testing.integration.EmptyProtos.Empty request) {

    protected XdsUpdateHealthServiceBlockingV2Stub build(

              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.EmptyProtos.Empty> setServing(
     */
   * A stub to allow clients to do synchronous rpc calls to service XdsUpdateHealthService.
  /**
          io.grpc.stub.ServerCalls.asyncUnaryCall(
  /**
    return getSetNotServingMethod;
   * A service to remotely control health status of an xDS test server.
  }
      }
  }
   * </pre>
  /**
        @java.lang.Override

          break;
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    @java.lang.Override
   */
     */
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
}
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
  /**
   * A service to remotely control health status of an xDS test server.
              .build();
          getChannel().newCall(getSetNotServingMethod(), getCallOptions()), request, responseObserver);
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
   * A service to remotely control health status of an xDS test server.
import static io.grpc.MethodDescriptor.generateFullMethodName;
          getSetServingMethod(),
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
   * <pre>
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    }
              .addMethod(getSetServingMethod())
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
      io.grpc.testing.integration.EmptyProtos.Empty> getSetServingMethod;
          return new XdsUpdateHealthServiceBlockingStub(channel, callOptions);
  }
  public interface AsyncService {

      new io.grpc.stub.AbstractStub.StubFactory<XdsUpdateHealthServiceBlockingStub>() {
      };

          getChannel(), getSetServingMethod(), getCallOptions(), request);
    default void setNotServing(io.grpc.testing.integration.EmptyProtos.Empty request,
    /**
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
                service, METHODID_SET_NOT_SERVING)))
      switch (methodId) {
      requestType = io.grpc.testing.integration.EmptyProtos.Empty.class,
    default void setServing(io.grpc.testing.integration.EmptyProtos.Empty request,
  }
    XdsUpdateHealthServiceBaseDescriptorSupplier() {}
  }
  @io.grpc.stub.annotations.RpcMethod(
      new io.grpc.stub.AbstractStub.StubFactory<XdsUpdateHealthServiceFutureStub>() {
    private XdsUpdateHealthServiceBlockingStub(
  private static final class XdsUpdateHealthServiceMethodDescriptorSupplier
      extends XdsUpdateHealthServiceBaseDescriptorSupplier {

    XdsUpdateHealthServiceMethodDescriptorSupplier(java.lang.String methodName) {
      return getFileDescriptor().findServiceByName("XdsUpdateHealthService");

   */
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      new io.grpc.stub.AbstractStub.StubFactory<XdsUpdateHealthServiceStub>() {
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
    }
     */

      io.grpc.Channel channel) {
  public static final class XdsUpdateHealthServiceFutureStub
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
    /**
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty,
      super(channel, callOptions);
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
    }
    io.grpc.MethodDescriptor<io.grpc.testing.integration.EmptyProtos.Empty, io.grpc.testing.integration.EmptyProtos.Empty> getSetNotServingMethod;
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          getChannel(), getSetNotServingMethod(), getCallOptions(), request);
          getChannel().newCall(getSetServingMethod(), getCallOptions()), request);
   * A stub to allow clients to do ListenableFuture-style rpc calls to service XdsUpdateHealthService.
  /**
        }
      return XdsUpdateHealthServiceGrpc.bindService(this);
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
    }
 * A service to remotely control health status of an xDS test server.
        case METHODID_SET_NOT_SERVING:
    @java.lang.Override
    }
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static final class XdsUpdateHealthServiceStub
  }
    }
 * </pre>
  /**
  }
    public io.grpc.testing.integration.EmptyProtos.Empty setServing(io.grpc.testing.integration.EmptyProtos.Empty request) throws io.grpc.StatusException {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          XdsUpdateHealthServiceGrpc.getSetServingMethod = getSetServingMethod =
    io.grpc.stub.AbstractStub.StubFactory<XdsUpdateHealthServiceBlockingStub> factory =

      synchronized (XdsUpdateHealthServiceGrpc.class) {
        case METHODID_SET_SERVING:
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   * </pre>
  private static abstract class XdsUpdateHealthServiceBaseDescriptorSupplier
     */
    if ((getSetServingMethod = XdsUpdateHealthServiceGrpc.getSetServingMethod) == null) {
public final class XdsUpdateHealthServiceGrpc {
      }
        }
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.EmptyProtos.Empty> responseObserver) {
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
    @java.lang.Override
    return XdsUpdateHealthServiceBlockingV2Stub.newStub(factory, channel);

    protected XdsUpdateHealthServiceFutureStub build(
   * A service to remotely control health status of an xDS test server.
   * </pre>
   * A stub to allow clients to do limited synchronous rpc calls to service XdsUpdateHealthService.
    private final int methodId;
        }
                service, METHODID_SET_SERVING)))
  private XdsUpdateHealthServiceGrpc() {}
      extends XdsUpdateHealthServiceBaseDescriptorSupplier
    }

   * Base class for the server implementation of the service XdsUpdateHealthService.

  }
          return new XdsUpdateHealthServiceBlockingV2Stub(channel, callOptions);
@io.grpc.stub.annotations.GrpcGenerated
        .addMethod(
        public XdsUpdateHealthServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          getChannel().newCall(getSetNotServingMethod(), getCallOptions()), request);
    private XdsUpdateHealthServiceStub(
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    if ((getSetNotServingMethod = XdsUpdateHealthServiceGrpc.getSetNotServingMethod) == null) {
      };
   * Creates a new async stub that supports all call types for the service
    }
    }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new XdsUpdateHealthServiceStub(channel, callOptions);
          return new XdsUpdateHealthServiceFutureStub(channel, callOptions);
  }
        if (result == null) {
  }
  public static final java.lang.String SERVICE_NAME = "grpc.testing.XdsUpdateHealthService";
      };
        }
    /**
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetServing"))


      io.grpc.stub.ClientCalls.asyncUnaryCall(
      return new XdsUpdateHealthServiceBlockingV2Stub(channel, callOptions);
    @java.lang.Override
                  io.grpc.testing.integration.EmptyProtos.Empty.getDefaultInstance()))
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetNotServingMethod(), responseObserver);
     */
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
        .addMethod(
    /**
