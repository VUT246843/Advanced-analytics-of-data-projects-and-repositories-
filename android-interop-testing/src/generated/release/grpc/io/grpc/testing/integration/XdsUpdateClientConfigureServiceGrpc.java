      io.grpc.Channel channel) {
    private XdsUpdateClientConfigureServiceFutureStub(
  public static XdsUpdateClientConfigureServiceStub newStub(io.grpc.Channel channel) {
     * Update the tes client's configuration.
      new io.grpc.stub.AbstractStub.StubFactory<XdsUpdateClientConfigureServiceFutureStub>() {
     * Update the tes client's configuration.

     * </pre>
    private XdsUpdateClientConfigureServiceStub(
      synchronized (XdsUpdateClientConfigureServiceGrpc.class) {
  private static final class MethodHandlers<Req, Resp> implements
    @java.lang.SuppressWarnings("unchecked")

      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
  public static final class XdsUpdateClientConfigureServiceBlockingStub
    protected XdsUpdateClientConfigureServiceFutureStub build(
    }
  }
    @java.lang.Override
     * Update the tes client's configuration.
      requestType = io.grpc.testing.integration.Messages.ClientConfigureRequest.class,
   * <pre>
      this.methodId = methodId;
                service, METHODID_CONFIGURE)))
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
        result = serviceDescriptor;
        @java.lang.Override

              io.grpc.testing.integration.Messages.ClientConfigureRequest,
   */
          serviceImpl.configure((io.grpc.testing.integration.Messages.ClientConfigureRequest) request,
          getChannel(), getConfigureMethod(), getCallOptions(), request);
     * Update the tes client's configuration.
   * A stub to allow clients to do synchronous rpc calls to service XdsUpdateClientConfigureService.
      synchronized (XdsUpdateClientConfigureServiceGrpc.class) {
  /**
    io.grpc.stub.AbstractStub.StubFactory<XdsUpdateClientConfigureServiceFutureStub> factory =
     * <pre>
  }
      };
        }
   */
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {


   * Creates a new async stub that supports all call types for the service

      io.grpc.Channel channel) {
   */
     */
      return new XdsUpdateClientConfigureServiceBlockingStub(channel, callOptions);
      super(channel, callOptions);
 * A service to dynamically update the configuration of an xDS test client.
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Configure"))
    io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.ClientConfigureRequest, io.grpc.testing.integration.Messages.ClientConfigureResponse> getConfigureMethod;
    /**
          getChannel().newCall(getConfigureMethod(), getCallOptions()), request, responseObserver);
    private final AsyncService serviceImpl;
  public static abstract class XdsUpdateClientConfigureServiceImplBase
        public XdsUpdateClientConfigureServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  }
    }
  /**
   * <pre>
              .setResponseMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
  /**
  public static final class XdsUpdateClientConfigureServiceStub

  public static XdsUpdateClientConfigureServiceFutureStub newFutureStub(
      };
    return XdsUpdateClientConfigureServiceBlockingStub.newStub(factory, channel);
    }
  }
  /**
   * A service to dynamically update the configuration of an xDS test client.
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {

    return result;
   */
    return getConfigureMethod;
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
      return new XdsUpdateClientConfigureServiceBlockingV2Stub(channel, callOptions);
     */
    }
            new MethodHandlers<
      super(channel, callOptions);
   * </pre>
  // Static method descriptors that strictly reflect the proto.
    }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    public void configure(io.grpc.testing.integration.Messages.ClientConfigureRequest request,
   * </pre>
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
    }
 * </pre>

  }
   * <pre>
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.testing.integration.Messages.ClientConfigureResponse> configure(
  }
          throw new AssertionError();
          break;
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
          getChannel().newCall(getConfigureMethod(), getCallOptions()), request);
              (io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.ClientConfigureResponse>) responseObserver);
        public XdsUpdateClientConfigureServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     */
              .setSampledToLocalTracing(true)
     */

      return new XdsUpdateClientConfigureServiceFutureStub(channel, callOptions);
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
      io.grpc.Channel channel) {
    }

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
              .setRequestMarshaller(io.grpc.protobuf.lite.ProtoLiteUtils.marshaller(
    }

        .build();
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          io.grpc.stub.ServerCalls.asyncUnaryCall(
    /**
     * <pre>
          return new XdsUpdateClientConfigureServiceBlockingV2Stub(channel, callOptions);
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
      extends io.grpc.stub.AbstractBlockingStub<XdsUpdateClientConfigureServiceBlockingStub> {
   * Creates a new blocking-style stub that supports all types of calls on the service
     * Update the tes client's configuration.
  }
      }
 */
  public static final class XdsUpdateClientConfigureServiceBlockingV2Stub

     * <pre>
    if ((getConfigureMethod = XdsUpdateClientConfigureServiceGrpc.getConfigureMethod) == null) {
   * </pre>
        case METHODID_CONFIGURE:
      };
        }
    if (result == null) {
    MethodHandlers(AsyncService serviceImpl, int methodId) {
    return XdsUpdateClientConfigureServiceFutureStub.newStub(factory, channel);
      extends io.grpc.stub.AbstractAsyncStub<XdsUpdateClientConfigureServiceStub> {


        .addMethod(
        }
        public XdsUpdateClientConfigureServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
     * <pre>
        default:
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.ClientConfigureResponse> responseObserver) {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          XdsUpdateClientConfigureServiceGrpc.getConfigureMethod = getConfigureMethod =


    /**
    /**
  public static final class XdsUpdateClientConfigureServiceFutureStub
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
      new io.grpc.stub.AbstractStub.StubFactory<XdsUpdateClientConfigureServiceStub>() {
    }
  }
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
      new io.grpc.stub.AbstractStub.StubFactory<XdsUpdateClientConfigureServiceBlockingV2Stub>() {
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
    @java.lang.Override
    }
  private static volatile io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.ClientConfigureRequest,
        @java.lang.Override

 * <pre>
        io.grpc.stub.StreamObserver<io.grpc.testing.integration.Messages.ClientConfigureResponse> responseObserver) {
    default void configure(io.grpc.testing.integration.Messages.ClientConfigureRequest request,

    io.grpc.ServiceDescriptor result = serviceDescriptor;
   * <pre>
  }
    return XdsUpdateClientConfigureServiceStub.newStub(factory, channel);
   * <pre>
        }
@io.grpc.stub.annotations.GrpcGenerated

      switch (methodId) {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
public final class XdsUpdateClientConfigureServiceGrpc {
      };
      switch (methodId) {
              io.grpc.testing.integration.Messages.ClientConfigureResponse>(
          return new XdsUpdateClientConfigureServiceFutureStub(channel, callOptions);
package io.grpc.testing.integration;
   * A stub to allow clients to do limited synchronous rpc calls to service XdsUpdateClientConfigureService.
              io.grpc.MethodDescriptor.<io.grpc.testing.integration.Messages.ClientConfigureRequest, io.grpc.testing.integration.Messages.ClientConfigureResponse>newBuilder()
                  io.grpc.testing.integration.Messages.ClientConfigureResponse.getDefaultInstance()))
     * </pre>
      implements io.grpc.BindableService, AsyncService {
  /**
        }
    }
              .build();
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,

    }
    private final int methodId;
      io.grpc.stub.ClientCalls.asyncUnaryCall(
     * </pre>
  /**
   */
      io.grpc.testing.integration.Messages.ClientConfigureResponse> getConfigureMethod;
    @java.lang.Override
        }
   * A service to dynamically update the configuration of an xDS test client.
        default:
     * <pre>
  }
          return new XdsUpdateClientConfigureServiceBlockingStub(channel, callOptions);
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
   * Base class for the server implementation of the service XdsUpdateClientConfigureService.
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
                  io.grpc.testing.integration.Messages.ClientConfigureRequest.getDefaultInstance()))
   * A stub to allow clients to do asynchronous rpc calls to service XdsUpdateClientConfigureService.
      fullMethodName = SERVICE_NAME + '/' + "Configure",
      responseType = io.grpc.testing.integration.Messages.ClientConfigureResponse.class,

  }
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
  private XdsUpdateClientConfigureServiceGrpc() {}
   */
          getChannel(), getConfigureMethod(), getCallOptions(), request);

  }

      }
  @io.grpc.stub.annotations.RpcMethod(
import static io.grpc.MethodDescriptor.generateFullMethodName;
  public interface AsyncService {
  /**
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getConfigureMethod(), responseObserver);
      io.grpc.testing.integration.Messages.ClientConfigureResponse> getConfigureMethod() {
    io.grpc.stub.AbstractStub.StubFactory<XdsUpdateClientConfigureServiceBlockingV2Stub> factory =
          return new XdsUpdateClientConfigureServiceStub(channel, callOptions);
    }
   * A service to dynamically update the configuration of an xDS test client.
    io.grpc.stub.AbstractStub.StubFactory<XdsUpdateClientConfigureServiceBlockingStub> factory =
    }
/**
        if (result == null) {
    private XdsUpdateClientConfigureServiceBlockingStub(
   * A service to dynamically update the configuration of an xDS test client.
   * A stub to allow clients to do ListenableFuture-style rpc calls to service XdsUpdateClientConfigureService.
    @java.lang.Override

}

  public static final java.lang.String SERVICE_NAME = "grpc.testing.XdsUpdateClientConfigureService";
      extends io.grpc.stub.AbstractFutureStub<XdsUpdateClientConfigureServiceFutureStub> {
     * </pre>
      this.serviceImpl = serviceImpl;
  }
     * </pre>
      super(channel, callOptions);
        @java.lang.Override

   * A service to dynamically update the configuration of an xDS test client.
    private XdsUpdateClientConfigureServiceBlockingV2Stub(

        io.grpc.testing.integration.Messages.ClientConfigureRequest request) {
    protected XdsUpdateClientConfigureServiceBlockingV2Stub build(
    }
   */
    protected XdsUpdateClientConfigureServiceStub build(
    public io.grpc.testing.integration.Messages.ClientConfigureResponse configure(io.grpc.testing.integration.Messages.ClientConfigureRequest request) {
  /**
    public io.grpc.testing.integration.Messages.ClientConfigureResponse configure(io.grpc.testing.integration.Messages.ClientConfigureRequest request) throws io.grpc.StatusException {
  /**
    /**
      new io.grpc.stub.AbstractStub.StubFactory<XdsUpdateClientConfigureServiceBlockingStub>() {
          throw new AssertionError();

      return io.grpc.stub.ClientCalls.futureUnaryCall(
        public XdsUpdateClientConfigureServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        @java.lang.Override
  public static io.grpc.MethodDescriptor<io.grpc.testing.integration.Messages.ClientConfigureRequest,
   * </pre>
  public static XdsUpdateClientConfigureServiceBlockingStub newBlockingStub(

   */
   * </pre>
    }
  }
   * A service to dynamically update the configuration of an xDS test client.
          getConfigureMethod(),
  /**
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new XdsUpdateClientConfigureServiceStub(channel, callOptions);
   * </pre>
    }
    @java.lang.Override
    return XdsUpdateClientConfigureServiceBlockingV2Stub.newStub(factory, channel);
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    public io.grpc.stub.StreamObserver<Req> invoke(
              .addMethod(getConfigureMethod())
    @java.lang.Override

    }
   */
        if ((getConfigureMethod = XdsUpdateClientConfigureServiceGrpc.getConfigureMethod) == null) {
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
              .build();
  private static final int METHODID_CONFIGURE = 0;
      return XdsUpdateClientConfigureServiceGrpc.bindService(this);
    protected XdsUpdateClientConfigureServiceBlockingStub build(
    }
    io.grpc.stub.AbstractStub.StubFactory<XdsUpdateClientConfigureServiceStub> factory =
   */

      extends io.grpc.stub.AbstractBlockingStub<XdsUpdateClientConfigureServiceBlockingV2Stub> {
     */


   * <pre>
  public static XdsUpdateClientConfigureServiceBlockingV2Stub newBlockingV2Stub(
      }
      }
