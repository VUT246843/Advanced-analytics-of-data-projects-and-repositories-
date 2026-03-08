     * </pre>
                service, METHODID_CONFIGURE)))

@io.grpc.stub.annotations.GrpcGenerated
      extends io.grpc.stub.AbstractBlockingStub<XdsUpdateClientConfigureServiceBlockingV2Stub> {
        }
    protected XdsUpdateClientConfigureServiceStub build(
      };
   * A stub to allow clients to do ListenableFuture-style rpc calls to service XdsUpdateClientConfigureService.
    @java.lang.Override
     * Update the tes client's configuration.
    return getConfigureMethod;
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
     * Update the tes client's configuration.
  /**
   * A service to dynamically update the configuration of an xDS test client.
     * <pre>
  }
    if ((getConfigureMethod = XdsUpdateClientConfigureServiceGrpc.getConfigureMethod) == null) {
        public XdsUpdateClientConfigureServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    private final AsyncService serviceImpl;
    public io.grpc.testing.integration.Messages.ClientConfigureResponse configure(io.grpc.testing.integration.Messages.ClientConfigureRequest request) {

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        @java.lang.Override
    @java.lang.Override
  public static XdsUpdateClientConfigureServiceFutureStub newFutureStub(
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
   * </pre>
          break;
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getConfigureMethod(), responseObserver);
    @java.lang.Override
    private final int methodId;
     */
    @java.lang.Override
    protected XdsUpdateClientConfigureServiceFutureStub build(
     * </pre>
    }
      implements io.grpc.BindableService, AsyncService {
    }
  /**

      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
    }
              .setSampledToLocalTracing(true)
    }
        public XdsUpdateClientConfigureServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    @java.lang.Override
      io.grpc.Channel channel) {
          getChannel().newCall(getConfigureMethod(), getCallOptions()), request, responseObserver);
  }
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
   * A service to dynamically update the configuration of an xDS test client.
      };

   * Creates a new async stub that supports all call types for the service
  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Configure",
    /**
    }
   */
   * <pre>
      switch (methodId) {
        .build();

  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.ClientConfigureRequest,
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.Messages.ClientConfigureResponse> configure(
              .setSchemaDescriptor(new XdsUpdateClientConfigureServiceFileDescriptorSupplier())
      this.methodName = methodName;
   * A service to dynamically update the configuration of an xDS test client.
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
        result = serviceDescriptor;
        default:

      return io.grpc.testing.integration.Test.getDescriptor();
  private static final class XdsUpdateClientConfigureServiceFileDescriptorSupplier
   * A stub to allow clients to do synchronous rpc calls to service XdsUpdateClientConfigureService.
   * </pre>
    public void configure(io.grpc.testing.integration.Messages.ClientConfigureRequest request,
 * <pre>
  public static XdsUpdateClientConfigureServiceStub newStub(io.grpc.Channel channel) {
  public static final class XdsUpdateClientConfigureServiceStub
        @java.lang.Override
  }
    public io.grpc.testing.integration.Messages.ClientConfigureResponse configure(io.grpc.testing.integration.Messages.ClientConfigureRequest request) throws io.grpc.StatusException {
  private static final class XdsUpdateClientConfigureServiceMethodDescriptorSupplier
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,

              .addMethod(getConfigureMethod())
  /**
    @java.lang.Override
   */
        io.grpc.testing.integration.Messages.ClientConfigureRequest request) {
  public static final class XdsUpdateClientConfigureServiceBlockingV2Stub
      return getFileDescriptor().findServiceByName("XdsUpdateClientConfigureService");
    io.grpc.stub.AbstractStub.StubFactory<XdsUpdateClientConfigureServiceFutureStub> factory =
      }
          XdsUpdateClientConfigureServiceGrpc.getConfigureMethod = getConfigureMethod =
   * </pre>
   */

    }
      super(channel, callOptions);
    private final java.lang.String methodName;
      synchronized (XdsUpdateClientConfigureServiceGrpc.class) {
      return XdsUpdateClientConfigureServiceGrpc.bindService(this);
          getChannel(), getConfigureMethod(), getCallOptions(), request);
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
  private XdsUpdateClientConfigureServiceGrpc() {}
  /**
    @java.lang.SuppressWarnings("unchecked")
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
    }

  /**
  }
            new MethodHandlers<
      new io.grpc.stub.AbstractStub.StubFactory<XdsUpdateClientConfigureServiceBlockingV2Stub>() {

    io.grpc.stub.AbstractStub.StubFactory<XdsUpdateClientConfigureServiceStub> factory =

  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.ClientConfigureRequest,
      requestType = io.grpc.testing.integration.Messages.ClientConfigureRequest.class,
              io.grpc.testing.integration.Messages.ClientConfigureResponse>(

 * A service to dynamically update the configuration of an xDS test client.
        if ((getConfigureMethod = XdsUpdateClientConfigureServiceGrpc.getConfigureMethod) == null) {
public final class XdsUpdateClientConfigureServiceGrpc {
      extends XdsUpdateClientConfigureServiceBaseDescriptorSupplier
     */
      io.grpc.testing.integration.Messages.ClientConfigureResponse> getConfigureMethod;
  }
        .addMethod(
  }

  }
        default:
      extends XdsUpdateClientConfigureServiceBaseDescriptorSupplier {
/**
  /**
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.ClientConfigureResponse>) responseObserver);

     * <pre>
   * Base class for the server implementation of the service XdsUpdateClientConfigureService.
     * <pre>
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.ClientConfigureResponse> responseObserver) {
  /**
      io.grpc.Channel channel) {
              io.grpc.testing.integration.Messages.ClientConfigureRequest,
              .build();
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
   * </pre>
    }
        }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {

      return io.grpc.stub.ClientCalls.futureUnaryCall(
   */

  }
  }
      io.grpc.testing.integration.Messages.ClientConfigureResponse> getConfigureMethod() {
    if (result == null) {
    }
          io.grpc.stub.ServerCalls.asyncUnaryCall(
    }
      return new XdsUpdateClientConfigureServiceFutureStub(channel, callOptions);

   */
      extends io.grpc.stub.AbstractBlockingStub<XdsUpdateClientConfigureServiceBlockingStub> {
   * A stub to allow clients to do asynchronous rpc calls to service XdsUpdateClientConfigureService.
  public static final class XdsUpdateClientConfigureServiceBlockingStub
     */
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.ClientConfigureRequest, io.grpc.testing.integration.Messages.ClientConfigureResponse> getConfigureMethod;
   */
    }
    public io.grpc.stub.StreamObserver<Req> invoke(
     */
   * A service to dynamically update the configuration of an xDS test client.
package io.grpc.testing.integration;
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
        }
      super(channel, callOptions);

   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
      this.serviceImpl = serviceImpl;
    }
    XdsUpdateClientConfigureServiceBaseDescriptorSupplier() {}
    }
  }
     * Update the tes client's configuration.
          throw new AssertionError();
      io.grpc.stub.ClientCalls.asyncUnaryCall(
  public interface AsyncService {
  }
    }
      return new XdsUpdateClientConfigureServiceBlockingStub(channel, callOptions);
    private XdsUpdateClientConfigureServiceStub(
    default void configure(io.grpc.testing.integration.Messages.ClientConfigureRequest request,

  }
      extends io.grpc.stub.AbstractFutureStub<XdsUpdateClientConfigureServiceFutureStub> {
      };
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
  }
      return new XdsUpdateClientConfigureServiceStub(channel, callOptions);
   * A stub to allow clients to do limited synchronous rpc calls to service XdsUpdateClientConfigureService.
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      new io.grpc.stub.AbstractStub.StubFactory<XdsUpdateClientConfigureServiceStub>() {
    }
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Messages.ClientConfigureRequest, io.grpc.testing.integration.Messages.ClientConfigureResponse>newBuilder()
    private XdsUpdateClientConfigureServiceBlockingV2Stub(
        }
     * </pre>
  public static abstract class XdsUpdateClientConfigureServiceImplBase

    /**
    @java.lang.Override
    }
   */
          return new XdsUpdateClientConfigureServiceStub(channel, callOptions);
    /**
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    @java.lang.Override
  private static final class MethodHandlers<Req, Resp> implements

   */
      };
      super(channel, callOptions);
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Configure"))

                  io.grpc.testing.integration.Messages.ClientConfigureRequest.getDefaultInstance()))
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

    }
        }
          throw new AssertionError();

   * Creates a new blocking-style stub that supports all types of calls on the service
     */
      synchronized (XdsUpdateClientConfigureServiceGrpc.class) {
    protected XdsUpdateClientConfigureServiceBlockingV2Stub build(



                  io.grpc.testing.integration.Messages.ClientConfigureResponse.getDefaultInstance()))
    return XdsUpdateClientConfigureServiceBlockingV2Stub.newStub(factory, channel);
      }
  /**
          getChannel().newCall(getConfigureMethod(), getCallOptions()), request);
    }
     * Update the tes client's configuration.
          return new XdsUpdateClientConfigureServiceBlockingStub(channel, callOptions);

}
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
      super(channel, callOptions);
        io.grpc.stub.StreamObserver<Resp> responseObserver) {

              .setSchemaDescriptor(new XdsUpdateClientConfigureServiceMethodDescriptorSupplier("Configure"))
   */
   * A service to dynamically update the configuration of an xDS test client.
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    }
  }
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.ClientConfigureResponse> responseObserver) {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  private static abstract class XdsUpdateClientConfigureServiceBaseDescriptorSupplier
     * </pre>
        if (result == null) {
   * <pre>
      }
   * </pre>
          serviceImpl.configure((io.grpc.testing.integration.Messages.ClientConfigureRequest) request,
    }
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
    /**
          getChannel(), getConfigureMethod(), getCallOptions(), request);
      return new XdsUpdateClientConfigureServiceBlockingV2Stub(channel, callOptions);
    private XdsUpdateClientConfigureServiceFutureStub(
        }
    io.grpc.stub.AbstractStub.StubFactory<XdsUpdateClientConfigureServiceBlockingStub> factory =
  // Static method descriptors that strictly reflect the proto.
   */


  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
  public static final class XdsUpdateClientConfigureServiceFutureStub
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
    private XdsUpdateClientConfigureServiceBlockingStub(
  public static XdsUpdateClientConfigureServiceBlockingStub newBlockingStub(
      extends io.grpc.stub.AbstractAsyncStub<XdsUpdateClientConfigureServiceStub> {
  private static final int METHODID_CONFIGURE = 0;
    }
    return XdsUpdateClientConfigureServiceStub.newStub(factory, channel);
  /**
          return new XdsUpdateClientConfigureServiceFutureStub(channel, callOptions);
   * <pre>
        @java.lang.Override
      this.methodId = methodId;
      }
    }
     * <pre>
    return result;
        case METHODID_CONFIGURE:
          return new XdsUpdateClientConfigureServiceBlockingV2Stub(channel, callOptions);
    @java.lang.Override
   * <pre>
   * </pre>
    protected XdsUpdateClientConfigureServiceBlockingStub build(
  /**
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return getServiceDescriptor().findMethodByName(methodName);
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

    @java.lang.SuppressWarnings("unchecked")
     * <pre>
          getConfigureMethod(),
  public static XdsUpdateClientConfigureServiceBlockingV2Stub newBlockingV2Stub(
        public XdsUpdateClientConfigureServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
  }
      new io.grpc.stub.AbstractStub.StubFactory<XdsUpdateClientConfigureServiceBlockingStub>() {
  }
    XdsUpdateClientConfigureServiceMethodDescriptorSupplier(java.lang.String methodName) {

        public XdsUpdateClientConfigureServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * Update the tes client's configuration.
    MethodHandlers(AsyncService serviceImpl, int methodId) {
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
   * <pre>
    XdsUpdateClientConfigureServiceFileDescriptorSupplier() {}

  public static final java.lang.String SERVICE_NAME = "grpc.testing.XdsUpdateClientConfigureService";
      switch (methodId) {

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

    }
  }
 * </pre>

   * <pre>

      responseType = io.grpc.testing.integration.Messages.ClientConfigureResponse.class,


    return XdsUpdateClientConfigureServiceFutureStub.newStub(factory, channel);
    return XdsUpdateClientConfigureServiceBlockingStub.newStub(factory, channel);
import static io.grpc.MethodDescriptor.generateFullMethodName;
        @java.lang.Override
    io.grpc.stub.AbstractStub.StubFactory<XdsUpdateClientConfigureServiceBlockingV2Stub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<XdsUpdateClientConfigureServiceFutureStub>() {
     * </pre>
      io.grpc.Channel channel) {
    /**
 */
   * A service to dynamically update the configuration of an xDS test client.
              .build();
