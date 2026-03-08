      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    protected ClientStatusDiscoveryServiceBlockingV2Stub build(
  /**
              .build();
        case METHODID_STREAM_CLIENT_STATUS:
  }
   * </pre>
      switch (methodId) {
   * </pre>
      return new ClientStatusDiscoveryServiceFutureStub(channel, callOptions);
    }
   * CSDS is Client Status Discovery Service. It can be used to get the status of
        io.grpc.stub.StreamObserver<io.envoyproxy.envoy.service.status.v3.ClientStatusResponse> responseObserver) {

      io.grpc.Channel channel) {
    if ((getFetchClientStatusMethod = ClientStatusDiscoveryServiceGrpc.getFetchClientStatusMethod) == null) {
      responseType = io.envoyproxy.envoy.service.status.v3.ClientStatusResponse.class,
          io.grpc.stub.ServerCalls.asyncUnaryCall(
      this.methodId = methodId;
      };
    }
      synchronized (ClientStatusDiscoveryServiceGrpc.class) {
              .build();
    }
              io.grpc.MethodDescriptor.<io.envoyproxy.envoy.service.status.v3.ClientStatusRequest, io.envoyproxy.envoy.service.status.v3.ClientStatusResponse>newBuilder()
    io.grpc.stub.AbstractStub.StubFactory<ClientStatusDiscoveryServiceBlockingV2Stub> factory =
      this.serviceImpl = serviceImpl;
        }

        public ClientStatusDiscoveryServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    }
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
        default:
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getStreamClientStatusMethod(), responseObserver);

      new io.grpc.stub.AbstractStub.StubFactory<ClientStatusDiscoveryServiceBlockingV2Stub>() {
    }
      io.envoyproxy.envoy.service.status.v3.ClientStatusResponse> getFetchClientStatusMethod;

  }
   * A stub to allow clients to do ListenableFuture-style rpc calls to service ClientStatusDiscoveryService.
}
    }
    /**
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(

   * <pre>
    private ClientStatusDiscoveryServiceStub(
    public io.grpc.stub.StreamObserver<io.envoyproxy.envoy.service.status.v3.ClientStatusRequest> streamClientStatus(
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
          serviceImpl.fetchClientStatus((io.envoyproxy.envoy.service.status.v3.ClientStatusRequest) request,
      io.envoyproxy.envoy.service.status.v3.ClientStatusResponse> getFetchClientStatusMethod() {
 * <pre>
   * also be used to get the current xDS states directly from the client.
    public void fetchClientStatus(io.envoyproxy.envoy.service.status.v3.ClientStatusRequest request,
    return ClientStatusDiscoveryServiceStub.newStub(factory, channel);
    }
    /**
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
  private static final int METHODID_FETCH_CLIENT_STATUS = 0;
  }
    /**
    }
      io.grpc.Channel channel) {
  }
   * </pre>

      super(channel, callOptions);
          throw new AssertionError();
          getChannel(), getStreamClientStatusMethod(), getCallOptions());
     */

  public static final java.lang.String SERVICE_NAME = "envoy.service.status.v3.ClientStatusDiscoveryService";
        .addMethod(
                  io.envoyproxy.envoy.service.status.v3.ClientStatusRequest.getDefaultInstance()))


              .setSchemaDescriptor(new ClientStatusDiscoveryServiceMethodDescriptorSupplier("StreamClientStatus"))
  }
        .build();
  public static final class ClientStatusDiscoveryServiceFutureStub
      io.envoyproxy.envoy.service.status.v3.ClientStatusResponse> getStreamClientStatusMethod;
  }
    @java.lang.Override
      super(channel, callOptions);
  private static final class ClientStatusDiscoveryServiceFileDescriptorSupplier
   */
      }
    }
@io.grpc.stub.annotations.GrpcGenerated
   * A stub to allow clients to do asynchronous rpc calls to service ClientStatusDiscoveryService.
    if ((getStreamClientStatusMethod = ClientStatusDiscoveryServiceGrpc.getStreamClientStatusMethod) == null) {
    }
  private static final class ClientStatusDiscoveryServiceMethodDescriptorSupplier

  /**
  }
    @java.lang.Override
   */
    io.grpc.MethodDescriptor<io.envoyproxy.envoy.service.status.v3.ClientStatusRequest, io.envoyproxy.envoy.service.status.v3.ClientStatusResponse> getStreamClientStatusMethod;
          getFetchClientStatusMethod(),
  }
   * CSDS is Client Status Discovery Service. It can be used to get the status of
      this.methodName = methodName;

              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
    public io.grpc.stub.StreamObserver<Req> invoke(
  /**
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

      return io.grpc.stub.ClientCalls.blockingUnaryCall(
   */
      implements io.grpc.BindableService, AsyncService {
  }
        default:
      };
        public ClientStatusDiscoveryServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

   * an xDS-compliant client from the management server's point of view. It can
   * </pre>
  /**
    }
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())

      extends io.grpc.stub.AbstractAsyncStub<ClientStatusDiscoveryServiceStub> {
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.streamClientStatus(
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
              (io.grpc.stub.StreamObserver<io.envoyproxy.envoy.service.status.v3.ClientStatusResponse>) responseObserver);
 * CSDS is Client Status Discovery Service. It can be used to get the status of
      }

      }
              io.envoyproxy.envoy.service.status.v3.ClientStatusRequest,

    }
  }
      };

      synchronized (ClientStatusDiscoveryServiceGrpc.class) {
              io.grpc.MethodDescriptor.<io.envoyproxy.envoy.service.status.v3.ClientStatusRequest, io.envoyproxy.envoy.service.status.v3.ClientStatusResponse>newBuilder()
  /**
     */
      super(channel, callOptions);

  }

    return ClientStatusDiscoveryServiceFutureStub.newStub(factory, channel);
  }
    io.grpc.stub.AbstractStub.StubFactory<ClientStatusDiscoveryServiceStub> factory =
  public static ClientStatusDiscoveryServiceBlockingV2Stub newBlockingV2Stub(
    }
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ClientStatusDiscoveryServiceBaseDescriptorSupplier() {}
    default void fetchClientStatus(io.envoyproxy.envoy.service.status.v3.ClientStatusRequest request,
    @java.lang.SuppressWarnings("unchecked")
        case METHODID_FETCH_CLIENT_STATUS:
        public ClientStatusDiscoveryServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      extends io.grpc.stub.AbstractBlockingStub<ClientStatusDiscoveryServiceBlockingV2Stub> {
  /**
      extends io.grpc.stub.AbstractFutureStub<ClientStatusDiscoveryServiceFutureStub> {
      return getFileDescriptor().findServiceByName("ClientStatusDiscoveryService");
    /**
    io.grpc.stub.AbstractStub.StubFactory<ClientStatusDiscoveryServiceFutureStub> factory =
  @io.grpc.stub.annotations.RpcMethod(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            new MethodHandlers<
  public static io.grpc.MethodDescriptor<io.envoyproxy.envoy.service.status.v3.ClientStatusRequest,
      responseType = io.envoyproxy.envoy.service.status.v3.ClientStatusResponse.class,
   * A stub to allow clients to do synchronous rpc calls to service ClientStatusDiscoveryService.
    @java.lang.Override
    @java.lang.Override
    io.grpc.stub.AbstractStub.StubFactory<ClientStatusDiscoveryServiceBlockingStub> factory =
        }

        io.grpc.stub.StreamObserver<io.envoyproxy.envoy.service.status.v3.ClientStatusResponse> responseObserver) {
          return new ClientStatusDiscoveryServiceStub(channel, callOptions);
   * Creates a new blocking-style stub that supports all types of calls on the service
          throw new AssertionError();
   * <pre>
    }

public final class ClientStatusDiscoveryServiceGrpc {
      return ClientStatusDiscoveryServiceGrpc.bindService(this);
  public static io.grpc.MethodDescriptor<io.envoyproxy.envoy.service.status.v3.ClientStatusRequest,
package io.envoyproxy.envoy.service.status.v3;

   * also be used to get the current xDS states directly from the client.
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
   */
              .setSchemaDescriptor(new ClientStatusDiscoveryServiceFileDescriptorSupplier())
    @java.lang.Override
/**

      };
   * Creates a new async stub that supports all call types for the service
              .addMethod(getFetchClientStatusMethod())
      extends ClientStatusDiscoveryServiceBaseDescriptorSupplier
import static io.grpc.MethodDescriptor.generateFullMethodName;
  private static volatile io.grpc.MethodDescriptor<io.envoyproxy.envoy.service.status.v3.ClientStatusRequest,
        }
          getChannel(), getFetchClientStatusMethod(), getCallOptions(), request);
        @java.lang.Override
                service, METHODID_FETCH_CLIENT_STATUS)))
  }
    io.grpc.MethodDescriptor<io.envoyproxy.envoy.service.status.v3.ClientStatusRequest, io.envoyproxy.envoy.service.status.v3.ClientStatusResponse> getFetchClientStatusMethod;
        @java.lang.Override
   * CSDS is Client Status Discovery Service. It can be used to get the status of
              io.envoyproxy.envoy.service.status.v3.ClientStatusRequest,
              .setSchemaDescriptor(new ClientStatusDiscoveryServiceMethodDescriptorSupplier("FetchClientStatus"))
      extends io.grpc.stub.AbstractBlockingStub<ClientStatusDiscoveryServiceBlockingStub> {
   * <pre>
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
 * </pre>
   * an xDS-compliant client from the management server's point of view. It can
  public static ClientStatusDiscoveryServiceStub newStub(io.grpc.Channel channel) {
    }
  }
    public com.google.common.util.concurrent.ListenableFuture<io.envoyproxy.envoy.service.status.v3.ClientStatusResponse> fetchClientStatus(
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
  public interface AsyncService {
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
   */
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "FetchClientStatus"))
      }
    private final int methodId;
 * also be used to get the current xDS states directly from the client.
    return ClientStatusDiscoveryServiceBlockingV2Stub.newStub(factory, channel);
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
   * Base class for the server implementation of the service ClientStatusDiscoveryService.
    public io.grpc.stub.BlockingClientCall<io.envoyproxy.envoy.service.status.v3.ClientStatusRequest, io.envoyproxy.envoy.service.status.v3.ClientStatusResponse>
      io.envoyproxy.envoy.service.status.v3.ClientStatusResponse> getStreamClientStatusMethod() {
          getChannel().newCall(getFetchClientStatusMethod(), getCallOptions()), request, responseObserver);
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  private static final int METHODID_STREAM_CLIENT_STATUS = 1;
  /**
    }
   * CSDS is Client Status Discovery Service. It can be used to get the status of
        if ((getStreamClientStatusMethod = ClientStatusDiscoveryServiceGrpc.getStreamClientStatusMethod) == null) {
      return io.grpc.stub.ClientCalls.blockingBidiStreamingCall(

    default io.grpc.stub.StreamObserver<io.envoyproxy.envoy.service.status.v3.ClientStatusRequest> streamClientStatus(

     */
   * A stub to allow clients to do limited synchronous rpc calls to service ClientStatusDiscoveryService.
    @java.lang.Override
  }
    /**
    }

                service, METHODID_STREAM_CLIENT_STATUS)))
     */


   * </pre>
     */
   * <pre>
        if (result == null) {
     */
      new io.grpc.stub.AbstractStub.StubFactory<ClientStatusDiscoveryServiceBlockingStub>() {
        result = serviceDescriptor;
    /**
     */
   * <pre>
      }

  /**
   */
        public ClientStatusDiscoveryServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      fullMethodName = SERVICE_NAME + '/' + "StreamClientStatus",
   */
    return result;
    public io.envoyproxy.envoy.service.status.v3.ClientStatusResponse fetchClientStatus(io.envoyproxy.envoy.service.status.v3.ClientStatusRequest request) throws io.grpc.StatusException {
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
    @java.lang.Override
    public io.envoyproxy.envoy.service.status.v3.ClientStatusResponse fetchClientStatus(io.envoyproxy.envoy.service.status.v3.ClientStatusRequest request) {

      return io.envoyproxy.envoy.service.status.v3.CsdsProto.getDescriptor();
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
    }
  private static final class MethodHandlers<Req, Resp> implements
        @java.lang.Override
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
    }
    }
      requestType = io.envoyproxy.envoy.service.status.v3.ClientStatusRequest.class,
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service

  public static final class ClientStatusDiscoveryServiceStub
            new MethodHandlers<
              io.envoyproxy.envoy.service.status.v3.ClientStatusResponse>(
        streamClientStatus() {
    private final AsyncService serviceImpl;
    protected ClientStatusDiscoveryServiceBlockingStub build(
  }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

   * also be used to get the current xDS states directly from the client.
    }
  public static abstract class ClientStatusDiscoveryServiceImplBase
      return new ClientStatusDiscoveryServiceBlockingStub(channel, callOptions);
    return ClientStatusDiscoveryServiceBlockingStub.newStub(factory, channel);
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          return new ClientStatusDiscoveryServiceFutureStub(channel, callOptions);
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    }
    }
          getChannel().newCall(getStreamClientStatusMethod(), getCallOptions()), responseObserver);
              (io.grpc.stub.StreamObserver<io.envoyproxy.envoy.service.status.v3.ClientStatusResponse>) responseObserver);

    }
    }
   */

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    protected ClientStatusDiscoveryServiceStub build(
      synchronized (ClientStatusDiscoveryServiceGrpc.class) {
  }

      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
   * CSDS is Client Status Discovery Service. It can be used to get the status of
      io.grpc.Channel channel) {
  /**
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
          getChannel(), getFetchClientStatusMethod(), getCallOptions(), request);

  private static abstract class ClientStatusDiscoveryServiceBaseDescriptorSupplier
        }
  /**
    protected ClientStatusDiscoveryServiceFutureStub build(
  @io.grpc.stub.annotations.RpcMethod(
        io.grpc.stub.StreamObserver<io.envoyproxy.envoy.service.status.v3.ClientStatusResponse> responseObserver) {
  public static final class ClientStatusDiscoveryServiceBlockingV2Stub
    if (result == null) {
   * an xDS-compliant client from the management server's point of view. It can
   * also be used to get the current xDS states directly from the client.
              .addMethod(getStreamClientStatusMethod())
    private final java.lang.String methodName;
        if ((getFetchClientStatusMethod = ClientStatusDiscoveryServiceGrpc.getFetchClientStatusMethod) == null) {
  }
   * </pre>
          getStreamClientStatusMethod(),
   * CSDS is Client Status Discovery Service. It can be used to get the status of
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
   */
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
     */
    private ClientStatusDiscoveryServiceFutureStub(
  public static ClientStatusDiscoveryServiceBlockingStub newBlockingStub(
        @java.lang.Override
      new io.grpc.stub.AbstractStub.StubFactory<ClientStatusDiscoveryServiceStub>() {
    }
    return getStreamClientStatusMethod;
      super(channel, callOptions);
    MethodHandlers(AsyncService serviceImpl, int methodId) {
          ClientStatusDiscoveryServiceGrpc.getFetchClientStatusMethod = getFetchClientStatusMethod =
    ClientStatusDiscoveryServiceMethodDescriptorSupplier(java.lang.String methodName) {
      switch (methodId) {
        }
              io.envoyproxy.envoy.service.status.v3.ClientStatusResponse>(
      return new ClientStatusDiscoveryServiceBlockingV2Stub(channel, callOptions);

        .addMethod(
    @java.lang.SuppressWarnings("unchecked")
  // Static method descriptors that strictly reflect the proto.
  private ClientStatusDiscoveryServiceGrpc() {}
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    ClientStatusDiscoveryServiceFileDescriptorSupplier() {}
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
              .build();
   * <pre>
   * an xDS-compliant client from the management server's point of view. It can
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
 */
        io.grpc.stub.StreamObserver<io.envoyproxy.envoy.service.status.v3.ClientStatusResponse> responseObserver) {
          getChannel().newCall(getFetchClientStatusMethod(), getCallOptions()), request);
   * also be used to get the current xDS states directly from the client.
   */
    @java.lang.Override
      requestType = io.envoyproxy.envoy.service.status.v3.ClientStatusRequest.class,
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getFetchClientStatusMethod(), responseObserver);

    }

          return new ClientStatusDiscoveryServiceBlockingStub(channel, callOptions);
   * an xDS-compliant client from the management server's point of view. It can
              .setSampledToLocalTracing(true)
      return getServiceDescriptor().findMethodByName(methodName);
      fullMethodName = SERVICE_NAME + '/' + "FetchClientStatus",
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StreamClientStatus"))

    private ClientStatusDiscoveryServiceBlockingV2Stub(
                  io.envoyproxy.envoy.service.status.v3.ClientStatusResponse.getDefaultInstance()))

    /**
    @java.lang.Override
        }
                  io.envoyproxy.envoy.service.status.v3.ClientStatusRequest.getDefaultInstance()))
      extends ClientStatusDiscoveryServiceBaseDescriptorSupplier {
        io.envoyproxy.envoy.service.status.v3.ClientStatusRequest request) {
      new io.grpc.stub.AbstractStub.StubFactory<ClientStatusDiscoveryServiceFutureStub>() {
  public static ClientStatusDiscoveryServiceFutureStub newFutureStub(
                  io.envoyproxy.envoy.service.status.v3.ClientStatusResponse.getDefaultInstance()))
  public static final class ClientStatusDiscoveryServiceBlockingStub



 * an xDS-compliant client from the management server's point of view. It can
      return new ClientStatusDiscoveryServiceStub(channel, callOptions);
          return new ClientStatusDiscoveryServiceBlockingV2Stub(channel, callOptions);
  private static volatile io.grpc.MethodDescriptor<io.envoyproxy.envoy.service.status.v3.ClientStatusRequest,
    private ClientStatusDiscoveryServiceBlockingStub(
   * an xDS-compliant client from the management server's point of view. It can
              .setSampledToLocalTracing(true)
        }

    io.grpc.ServiceDescriptor result = serviceDescriptor;
    /**
    return getFetchClientStatusMethod;
          break;
          ClientStatusDiscoveryServiceGrpc.getStreamClientStatusMethod = getStreamClientStatusMethod =
   * also be used to get the current xDS states directly from the client.
