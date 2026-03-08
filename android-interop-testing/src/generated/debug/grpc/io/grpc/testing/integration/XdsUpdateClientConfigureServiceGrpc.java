   * <pre>
          return new XdsUpdateClientConfigureServiceBlockingV2Stub(channel, callOptions);
        }
    }
                  io.grpc.testing.integration.Messages.ClientConfigureRequest.getDefaultInstance()))
          break;
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getConfigureMethod(), responseObserver);
package io.grpc.testing.integration;
  }
  }
    @java.lang.SuppressWarnings("unchecked")
      return XdsUpdateClientConfigureServiceGrpc.bindService(this);
  public static XdsUpdateClientConfigureServiceBlockingStub newBlockingStub(
      super(channel, callOptions);
  @io.grpc.stub.annotations.RpcMethod(
  public static XdsUpdateClientConfigureServiceStub newStub(io.grpc.Channel channel) {
     */
     * <pre>
          serviceImpl.configure((io.grpc.testing.integration.Messages.ClientConfigureRequest) request,
   */
      new io.grpc.stub.AbstractStub.StubFactory<XdsUpdateClientConfigureServiceStub>() {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
    @java.lang.Override
    }
      return new XdsUpdateClientConfigureServiceStub(channel, callOptions);
        }
    }
 * A service to dynamically update the configuration of an xDS test client.

      synchronized (XdsUpdateClientConfigureServiceGrpc.class) {
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.Messages.ClientConfigureResponse> configure(
      io.grpc.Channel channel) {
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.ClientConfigureResponse> responseObserver) {

     */

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.stub.AbstractStub.StubFactory<XdsUpdateClientConfigureServiceBlockingStub> factory =
     * </pre>
    return result;
  }
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  /**
              .addMethod(getConfigureMethod())
     * </pre>
      return new XdsUpdateClientConfigureServiceBlockingStub(channel, callOptions);
    return getConfigureMethod;


    protected XdsUpdateClientConfigureServiceBlockingV2Stub build(
              .setSampledToLocalTracing(true)
    if ((getConfigureMethod = XdsUpdateClientConfigureServiceGrpc.getConfigureMethod) == null) {
    }
    }
        }
    private XdsUpdateClientConfigureServiceFutureStub(
    }
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
  /**
    io.grpc.ServiceDescriptor result = serviceDescriptor;
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
    protected XdsUpdateClientConfigureServiceFutureStub build(

    @java.lang.Override
      }
    private XdsUpdateClientConfigureServiceBlockingStub(

    }

    return XdsUpdateClientConfigureServiceStub.newStub(factory, channel);
   */
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
          return new XdsUpdateClientConfigureServiceStub(channel, callOptions);
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
            new MethodHandlers<
      io.grpc.testing.integration.Messages.ClientConfigureResponse> getConfigureMethod;
          getChannel(), getConfigureMethod(), getCallOptions(), request);
          return new XdsUpdateClientConfigureServiceBlockingStub(channel, callOptions);
  }
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
  public static XdsUpdateClientConfigureServiceFutureStub newFutureStub(
  /**
    private final AsyncService serviceImpl;
     * </pre>
    }
   * </pre>
     * <pre>

    public io.grpc.testing.integration.Messages.ClientConfigureResponse configure(io.grpc.testing.integration.Messages.ClientConfigureRequest request) throws io.grpc.StatusException {

   * Base class for the server implementation of the service XdsUpdateClientConfigureService.
  public static final class XdsUpdateClientConfigureServiceBlockingStub
   * A service to dynamically update the configuration of an xDS test client.
        @java.lang.Override
  public static final class XdsUpdateClientConfigureServiceBlockingV2Stub
    private XdsUpdateClientConfigureServiceBlockingV2Stub(
      extends io.grpc.stub.AbstractBlockingStub<XdsUpdateClientConfigureServiceBlockingStub> {
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Configure"))
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.ClientConfigureRequest,
   * Creates a new blocking-style stub that supports all types of calls on the service
      requestType = io.grpc.testing.integration.Messages.ClientConfigureRequest.class,
      responseType = io.grpc.testing.integration.Messages.ClientConfigureResponse.class,
   */

      super(channel, callOptions);


   */
    }
        }

  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.ClientConfigureRequest,
      io.grpc.testing.integration.Messages.ClientConfigureResponse> getConfigureMethod() {
        }
          getChannel(), getConfigureMethod(), getCallOptions(), request);
   * A stub to allow clients to do synchronous rpc calls to service XdsUpdateClientConfigureService.
      return new XdsUpdateClientConfigureServiceBlockingV2Stub(channel, callOptions);
  public interface AsyncService {
   */
     * Update the tes client's configuration.
   * A stub to allow clients to do asynchronous rpc calls to service XdsUpdateClientConfigureService.
     * Update the tes client's configuration.
   */
              .build();
  }

    }
      }
      synchronized (XdsUpdateClientConfigureServiceGrpc.class) {
/**

public final class XdsUpdateClientConfigureServiceGrpc {
import static io.grpc.MethodDescriptor.generateFullMethodName;
    /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  }
      new io.grpc.stub.AbstractStub.StubFactory<XdsUpdateClientConfigureServiceFutureStub>() {
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.ClientConfigureRequest, io.grpc.testing.integration.Messages.ClientConfigureResponse> getConfigureMethod;


  public static abstract class XdsUpdateClientConfigureServiceImplBase
          throw new AssertionError();
  private static final class MethodHandlers<Req, Resp> implements
        @java.lang.Override
        @java.lang.Override
  }
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
        default:
  // Static method descriptors that strictly reflect the proto.

      this.methodId = methodId;

   * A stub to allow clients to do ListenableFuture-style rpc calls to service XdsUpdateClientConfigureService.
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      io.grpc.Channel channel) {
    @java.lang.SuppressWarnings("unchecked")
     * Update the tes client's configuration.
  public static final class XdsUpdateClientConfigureServiceStub
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        @java.lang.Override
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.ClientConfigureResponse> responseObserver) {
  private static final int METHODID_CONFIGURE = 0;
  }
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
        public XdsUpdateClientConfigureServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      };
  }
      super(channel, callOptions);
    @java.lang.Override
          io.grpc.stub.ServerCalls.asyncUnaryCall(
          return new XdsUpdateClientConfigureServiceFutureStub(channel, callOptions);
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      switch (methodId) {
        .addMethod(
      };
  private XdsUpdateClientConfigureServiceGrpc() {}
   * <pre>
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      }
  /**
     * </pre>
   * </pre>

    }
  public static final class XdsUpdateClientConfigureServiceFutureStub
    /**
  }
        public XdsUpdateClientConfigureServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
              io.grpc.testing.integration.Messages.ClientConfigureResponse>(

   * A service to dynamically update the configuration of an xDS test client.
}
        default:
      return io.grpc.stub.ClientCalls.futureUnaryCall(
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
  }
     * </pre>
    public void configure(io.grpc.testing.integration.Messages.ClientConfigureRequest request,
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
 */
        result = serviceDescriptor;
  public static final java.lang.String SERVICE_NAME = "grpc.testing.XdsUpdateClientConfigureService";
   * A service to dynamically update the configuration of an xDS test client.
      implements io.grpc.BindableService, AsyncService {
    return XdsUpdateClientConfigureServiceBlockingV2Stub.newStub(factory, channel);
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new XdsUpdateClientConfigureServiceFutureStub(channel, callOptions);
    @java.lang.Override

  /**
    private final int methodId;
      extends io.grpc.stub.AbstractFutureStub<XdsUpdateClientConfigureServiceFutureStub> {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          getChannel().newCall(getConfigureMethod(), getCallOptions()), request, responseObserver);

   */
   */
   * A service to dynamically update the configuration of an xDS test client.
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
    }
      new io.grpc.stub.AbstractStub.StubFactory<XdsUpdateClientConfigureServiceBlockingStub>() {
      super(channel, callOptions);
  }
     * Update the tes client's configuration.
    default void configure(io.grpc.testing.integration.Messages.ClientConfigureRequest request,
    }
      extends io.grpc.stub.AbstractBlockingStub<XdsUpdateClientConfigureServiceBlockingV2Stub> {
    private XdsUpdateClientConfigureServiceStub(
      };
              .build();
      switch (methodId) {
     * Update the tes client's configuration.
        case METHODID_CONFIGURE:
  }
      };
   * A service to dynamically update the configuration of an xDS test client.
    }
     * <pre>
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.ClientConfigureResponse>) responseObserver);
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
  }
        io.grpc.testing.integration.Messages.ClientConfigureRequest request) {
 * </pre>
   */
   * A service to dynamically update the configuration of an xDS test client.
    /**
   * </pre>
          getChannel().newCall(getConfigureMethod(), getCallOptions()), request);

              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
   * <pre>

          XdsUpdateClientConfigureServiceGrpc.getConfigureMethod = getConfigureMethod =
 * <pre>
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(

   * <pre>
   * <pre>
          throw new AssertionError();
        if ((getConfigureMethod = XdsUpdateClientConfigureServiceGrpc.getConfigureMethod) == null) {
        public XdsUpdateClientConfigureServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    }
     * <pre>
    MethodHandlers(AsyncService serviceImpl, int methodId) {
  /**

      }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    public io.grpc.testing.integration.Messages.ClientConfigureResponse configure(io.grpc.testing.integration.Messages.ClientConfigureRequest request) {

    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        if (result == null) {
        }
   * Creates a new async stub that supports all call types for the service

   * </pre>
    }
              io.grpc.testing.integration.Messages.ClientConfigureRequest,
  /**
     * <pre>
  /**
        public XdsUpdateClientConfigureServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    return XdsUpdateClientConfigureServiceBlockingStub.newStub(factory, channel);
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Messages.ClientConfigureRequest, io.grpc.testing.integration.Messages.ClientConfigureResponse>newBuilder()
    @java.lang.Override
    io.grpc.stub.AbstractStub.StubFactory<XdsUpdateClientConfigureServiceStub> factory =
    public io.grpc.stub.StreamObserver<Req> invoke(
          getConfigureMethod(),

    if (result == null) {

   * <pre>
   */
      fullMethodName = SERVICE_NAME + '/' + "Configure",
     */
                service, METHODID_CONFIGURE)))
   * A stub to allow clients to do limited synchronous rpc calls to service XdsUpdateClientConfigureService.
     */
    }
      extends io.grpc.stub.AbstractAsyncStub<XdsUpdateClientConfigureServiceStub> {
                  io.grpc.testing.integration.Messages.ClientConfigureResponse.getDefaultInstance()))
    protected XdsUpdateClientConfigureServiceBlockingStub build(
    /**
   * </pre>
        .build();
      this.serviceImpl = serviceImpl;
  public static XdsUpdateClientConfigureServiceBlockingV2Stub newBlockingV2Stub(
    }
      new io.grpc.stub.AbstractStub.StubFactory<XdsUpdateClientConfigureServiceBlockingV2Stub>() {
   * </pre>
    }

  /**
  /**
    io.grpc.stub.AbstractStub.StubFactory<XdsUpdateClientConfigureServiceFutureStub> factory =
     */
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    @java.lang.Override
    io.grpc.stub.AbstractStub.StubFactory<XdsUpdateClientConfigureServiceBlockingV2Stub> factory =
@io.grpc.stub.annotations.GrpcGenerated
      io.grpc.Channel channel) {
    /**
    protected XdsUpdateClientConfigureServiceStub build(

    return XdsUpdateClientConfigureServiceFutureStub.newStub(factory, channel);
