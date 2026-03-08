          getChannel().newCall(getGetSocketMethod(), getCallOptions()), request);
      }
      }
              .setSchemaDescriptor(new ChannelzMethodDescriptorSupplier("GetSocket"))
          getChannel().newCall(getGetSubchannelMethod(), getCallOptions()), request, responseObserver);
          getGetServerSocketsMethod(),
  @io.grpc.stub.annotations.RpcMethod(
        io.grpc.channelz.v1.GetChannelRequest request) {
    io.grpc.stub.AbstractStub.StubFactory<ChannelzStub> factory =
  public interface AsyncService {
    if ((getGetServersMethod = ChannelzGrpc.getGetServersMethod) == null) {

              .setSchemaDescriptor(new ChannelzMethodDescriptorSupplier("GetSubchannel"))
   */
  }
              .setSampledToLocalTracing(true)
     * <pre>
    }
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
 */
          io.grpc.stub.ServerCalls.asyncUnaryCall(
      return io.grpc.stub.ClientCalls.futureUnaryCall(
    default void getServer(io.grpc.channelz.v1.GetServerRequest request,

    /**
              .setSampledToLocalTracing(true)
              io.grpc.MethodDescriptor.<io.grpc.channelz.v1.GetServersRequest, io.grpc.channelz.v1.GetServersResponse>newBuilder()
    public io.grpc.channelz.v1.GetServerResponse getServer(io.grpc.channelz.v1.GetServerRequest request) throws io.grpc.StatusException {
    ChannelzBaseDescriptorSupplier() {}
     * </pre>

              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
      responseType = io.grpc.channelz.v1.GetSubchannelResponse.class,
    public io.grpc.channelz.v1.GetChannelResponse getChannel(io.grpc.channelz.v1.GetChannelRequest request) {
    }
     * Gets all servers that exist in the process.
    return getGetChannelMethod;
          serviceImpl.getChannel((io.grpc.channelz.v1.GetChannelRequest) request,
        @java.lang.Override



    return getGetTopChannelsMethod;
                  io.grpc.channelz.v1.GetServerSocketsResponse.getDefaultInstance()))
  }
        .addMethod(
      this.methodName = methodName;
      requestType = io.grpc.channelz.v1.GetSubchannelRequest.class,
    @java.lang.Override
     * <pre>
     * Gets all root channels (i.e. channels the application has directly
              .build();

    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
    protected ChannelzBlockingV2Stub build(
        }
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
          getChannel().newCall(getGetSocketMethod(), getCallOptions()), request, responseObserver);
        public ChannelzStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
     * Gets all servers that exist in the process.
          getGetChannelMethod(),
     * </pre>
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSubchannelMethod(), getCallOptions()), request);
    /**

    /**



      return new ChannelzStub(channel, callOptions);
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
              .setSampledToLocalTracing(true)

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    /**
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          getChannel(), getGetChannelMethod(), getCallOptions(), request);
     * </pre>
      return ChannelzGrpc.bindService(this);
        if ((getGetServersMethod = ChannelzGrpc.getGetServersMethod) == null) {
          getChannel().newCall(getGetTopChannelsMethod(), getCallOptions()), request);
  private ChannelzGrpc() {}
          serviceImpl.getSocket((io.grpc.channelz.v1.GetSocketRequest) request,
     * Returns a single Subchannel, or else a NOT_FOUND code.
          getChannel().newCall(getGetChannelMethod(), getCallOptions()), request, responseObserver);
     * <pre>
          return new ChannelzBlockingStub(channel, callOptions);
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
            new MethodHandlers<
      fullMethodName = SERVICE_NAME + '/' + "GetTopChannels",
      synchronized (ChannelzGrpc.class) {
     */
    /**
      io.grpc.channelz.v1.GetServersResponse> getGetServersMethod() {
        default:
          getGetTopChannelsMethod(),
              .setSchemaDescriptor(new ChannelzMethodDescriptorSupplier("GetChannel"))
  public static ChannelzFutureStub newFutureStub(
    io.grpc.MethodDescriptor<io.grpc.channelz.v1.GetSocketRequest, io.grpc.channelz.v1.GetSocketResponse> getGetSocketMethod;
     */
    }
  }
              io.grpc.MethodDescriptor.<io.grpc.channelz.v1.GetServerSocketsRequest, io.grpc.channelz.v1.GetServerSocketsResponse>newBuilder()
     * <pre>
          serviceImpl.getServers((io.grpc.channelz.v1.GetServersRequest) request,
    @java.lang.SuppressWarnings("unchecked")
     */
              .setSchemaDescriptor(new ChannelzMethodDescriptorSupplier("GetServer"))
        @java.lang.Override
  public static final class ChannelzStub
     */
     * </pre>
        io.grpc.stub.StreamObserver<io.grpc.channelz.v1.GetServerResponse> responseObserver) {
     * Returns a single Server, or else a NOT_FOUND code.
          ChannelzGrpc.getGetSubchannelMethod = getGetSubchannelMethod =

      io.grpc.Channel channel) {
        }
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
                service, METHODID_GET_SOCKET)))
     * Returns a single Subchannel, or else a NOT_FOUND code.
    }
      responseType = io.grpc.channelz.v1.GetServersResponse.class,
      io.grpc.channelz.v1.GetSubchannelResponse> getGetSubchannelMethod() {
          return new ChannelzBlockingV2Stub(channel, callOptions);
   * A stub to allow clients to do asynchronous rpc calls to service Channelz.
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
  private static final class ChannelzMethodDescriptorSupplier
              io.grpc.channelz.v1.GetServerRequest,
     * Gets all root channels (i.e. channels the application has directly
    /**
   * Channelz is a service exposed by gRPC servers that provides detailed debug
      this.methodId = methodId;
     * </pre>
                service, METHODID_GET_SERVER)))
    }
    /**
    }
      synchronized (ChannelzGrpc.class) {
    default void getSubchannel(io.grpc.channelz.v1.GetSubchannelRequest request,
    }
  @io.grpc.stub.annotations.RpcMethod(
    }
     */
    io.grpc.ServiceDescriptor result = serviceDescriptor;

              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
  /**
     * </pre>
              io.grpc.channelz.v1.GetTopChannelsResponse>(
    /**
          break;
    /**

    }
     * </pre>
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
                  io.grpc.channelz.v1.GetChannelRequest.getDefaultInstance()))

  }
        default:
    }
   * Channelz is a service exposed by gRPC servers that provides detailed debug
    io.grpc.MethodDescriptor<io.grpc.channelz.v1.GetTopChannelsRequest, io.grpc.channelz.v1.GetTopChannelsResponse> getGetTopChannelsMethod;

     * <pre>

      requestType = io.grpc.channelz.v1.GetSocketRequest.class,
        .addMethod(
    private ChannelzBlockingStub(
        }
      responseType = io.grpc.channelz.v1.GetTopChannelsResponse.class,
  private static abstract class ChannelzBaseDescriptorSupplier
   * Channelz is a service exposed by gRPC servers that provides detailed debug
   */
          io.grpc.stub.ServerCalls.asyncUnaryCall(
     * <pre>
    /**

                  io.grpc.channelz.v1.GetSubchannelRequest.getDefaultInstance()))
              io.grpc.channelz.v1.GetSubchannelRequest,
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
          getGetSubchannelMethod(),
   * information.

  @io.grpc.stub.annotations.RpcMethod(
    return getGetServersMethod;
  private static final int METHODID_GET_CHANNEL = 4;
          return new ChannelzStub(channel, callOptions);
    /**
    private final java.lang.String methodName;
     * </pre>
    public io.grpc.channelz.v1.GetServersResponse getServers(io.grpc.channelz.v1.GetServersRequest request) {
     * created). This does not include subchannels nor non-top level channels.
                  io.grpc.channelz.v1.GetServersRequest.getDefaultInstance()))
      return io.grpc.stub.ClientCalls.futureUnaryCall(
    return getGetSubchannelMethod;
    }
      synchronized (ChannelzGrpc.class) {
          io.grpc.stub.ServerCalls.asyncUnaryCall(
          serviceImpl.getServerSockets((io.grpc.channelz.v1.GetServerSocketsRequest) request,
        io.grpc.stub.StreamObserver<io.grpc.channelz.v1.GetTopChannelsResponse> responseObserver) {
  /**
    io.grpc.MethodDescriptor<io.grpc.channelz.v1.GetServerSocketsRequest, io.grpc.channelz.v1.GetServerSocketsResponse> getGetServerSocketsMethod;
@io.grpc.stub.annotations.GrpcGenerated

     */
   * A stub to allow clients to do limited synchronous rpc calls to service Channelz.
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetServer"))
      responseType = io.grpc.channelz.v1.GetServerSocketsResponse.class,
   */
     * </pre>
      fullMethodName = SERVICE_NAME + '/' + "GetServer",
     * <pre>
    }

    public io.grpc.channelz.v1.GetSubchannelResponse getSubchannel(io.grpc.channelz.v1.GetSubchannelRequest request) throws io.grpc.StatusException {
     * <pre>
    return ChannelzBlockingV2Stub.newStub(factory, channel);
    public io.grpc.channelz.v1.GetTopChannelsResponse getTopChannels(io.grpc.channelz.v1.GetTopChannelsRequest request) {
      fullMethodName = SERVICE_NAME + '/' + "GetSocket",
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
     * </pre>
      requestType = io.grpc.channelz.v1.GetServerRequest.class,
                  io.grpc.channelz.v1.GetServerSocketsRequest.getDefaultInstance()))
              .build();

    }
      new io.grpc.stub.AbstractStub.StubFactory<ChannelzStub>() {
        case METHODID_GET_SERVER_SOCKETS:
      extends io.grpc.stub.AbstractBlockingStub<ChannelzBlockingStub> {
      new io.grpc.stub.AbstractStub.StubFactory<ChannelzFutureStub>() {
      fullMethodName = SERVICE_NAME + '/' + "GetServers",
        }
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
              io.grpc.MethodDescriptor.<io.grpc.channelz.v1.GetServerRequest, io.grpc.channelz.v1.GetServerResponse>newBuilder()
        io.grpc.stub.StreamObserver<io.grpc.channelz.v1.GetServersResponse> responseObserver) {
          ChannelzGrpc.getGetServerSocketsMethod = getGetServerSocketsMethod =

    }
          getChannel().newCall(getGetServerSocketsMethod(), getCallOptions()), request, responseObserver);
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
          getChannel(), getGetSocketMethod(), getCallOptions(), request);
  }
        case METHODID_GET_SERVERS:
     * Gets all servers that exist in the process.
    /**
   * </pre>
     * <pre>
  private static final int METHODID_GET_SOCKET = 6;
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(

    ChannelzFileDescriptorSupplier() {}
    @java.lang.Override
   * <pre>
     * <pre>
     */
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    io.grpc.MethodDescriptor<io.grpc.channelz.v1.GetServersRequest, io.grpc.channelz.v1.GetServersResponse> getGetServersMethod;

      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSubchannelMethod(), responseObserver);
   * Channelz is a service exposed by gRPC servers that provides detailed debug
                  io.grpc.channelz.v1.GetServerRequest.getDefaultInstance()))
        }
        public ChannelzBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      new io.grpc.stub.AbstractStub.StubFactory<ChannelzBlockingStub>() {
    /**
    }
            new MethodHandlers<
     * <pre>
      synchronized (ChannelzGrpc.class) {
        case METHODID_GET_SOCKET:
    }
     * </pre>
     */
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSocket"))
          getChannel(), getGetSubchannelMethod(), getCallOptions(), request);
      return new ChannelzBlockingStub(channel, callOptions);
          getChannel(), getGetServersMethod(), getCallOptions(), request);
                  io.grpc.channelz.v1.GetSubchannelResponse.getDefaultInstance()))

   */
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
            new MethodHandlers<
     * Gets all server sockets that exist in the process.
     */
    }
    if ((getGetServerMethod = ChannelzGrpc.getGetServerMethod) == null) {
      io.grpc.channelz.v1.GetSocketResponse> getGetSocketMethod() {
    private ChannelzStub(
     * created). This does not include subchannels nor non-top level channels.
        io.grpc.stub.StreamObserver<io.grpc.channelz.v1.GetSocketResponse> responseObserver) {
    return getGetSocketMethod;
     * Returns a single Channel, or else a NOT_FOUND code.
          throw new AssertionError();
    @java.lang.Override
    /**
     */
        io.grpc.channelz.v1.GetServerSocketsRequest request) {
    public void getServer(io.grpc.channelz.v1.GetServerRequest request,
     * <pre>
            new MethodHandlers<
  }
     * Gets all server sockets that exist in the process.
            new MethodHandlers<
     * <pre>
     * </pre>
     * Gets all server sockets that exist in the process.
    }
   */
      return io.grpc.stub.ClientCalls.futureUnaryCall(
      synchronized (ChannelzGrpc.class) {
    /**
              io.grpc.channelz.v1.GetChannelResponse>(
    private final int methodId;
          getChannel(), getGetServerSocketsMethod(), getCallOptions(), request);
     * Returns a single Channel, or else a NOT_FOUND code.
  }
      responseType = io.grpc.channelz.v1.GetChannelResponse.class,
            new MethodHandlers<
    if ((getGetChannelMethod = ChannelzGrpc.getGetChannelMethod) == null) {
              .setSchemaDescriptor(new ChannelzMethodDescriptorSupplier("GetTopChannels"))
      requestType = io.grpc.channelz.v1.GetTopChannelsRequest.class,
      io.grpc.stub.ClientCalls.asyncUnaryCall(
  }
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetServers"))
    }
  public static ChannelzStub newStub(io.grpc.Channel channel) {
    public io.grpc.channelz.v1.GetServerSocketsResponse getServerSockets(io.grpc.channelz.v1.GetServerSocketsRequest request) {
          break;

      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
        io.grpc.stub.StreamObserver<io.grpc.channelz.v1.GetChannelResponse> responseObserver) {

    public io.grpc.channelz.v1.GetServerResponse getServer(io.grpc.channelz.v1.GetServerRequest request) {
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      responseType = io.grpc.channelz.v1.GetServerResponse.class,
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
    /**
   * </pre>
  /**
     * Returns a single Subchannel, or else a NOT_FOUND code.
          getChannel(), getGetServersMethod(), getCallOptions(), request);
                  io.grpc.channelz.v1.GetSocketResponse.getDefaultInstance()))
     * <pre>
      };
        io.grpc.stub.StreamObserver<io.grpc.channelz.v1.GetSubchannelResponse> responseObserver) {

  @io.grpc.stub.annotations.RpcMethod(
     * <pre>
  private static volatile io.grpc.MethodDescriptor<io.grpc.channelz.v1.GetServersRequest,
      io.grpc.channelz.v1.GetServerResponse> getGetServerMethod() {
  // Static method descriptors that strictly reflect the proto.
  public static final class ChannelzBlockingStub
  private static volatile io.grpc.MethodDescriptor<io.grpc.channelz.v1.GetSubchannelRequest,
        io.grpc.channelz.v1.GetSocketRequest request) {
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
     * Gets all servers that exist in the process.
 * Channelz is a service exposed by gRPC servers that provides detailed debug
     * <pre>
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
          getGetServerMethod(),
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
     */

    if ((getGetTopChannelsMethod = ChannelzGrpc.getGetTopChannelsMethod) == null) {
                service, METHODID_GET_CHANNEL)))
              .build();
              io.grpc.MethodDescriptor.<io.grpc.channelz.v1.GetTopChannelsRequest, io.grpc.channelz.v1.GetTopChannelsResponse>newBuilder()
    public void getSocket(io.grpc.channelz.v1.GetSocketRequest request,
        .addMethod(
     * <pre>
              (io.grpc.stub.StreamObserver<io.grpc.channelz.v1.GetSubchannelResponse>) responseObserver);
     * </pre>
              io.grpc.channelz.v1.GetChannelRequest,
     * Returns a single Server, or else a NOT_FOUND code.

      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetServersMethod(), responseObserver);
  private static volatile io.grpc.MethodDescriptor<io.grpc.channelz.v1.GetServerRequest,

  public static io.grpc.MethodDescriptor<io.grpc.channelz.v1.GetServerSocketsRequest,
   */
    }
     */

     * </pre>
  }
  }
      return io.grpc.channelz.v1.ChannelzProto.getDescriptor();
    return result;
  public static final class ChannelzBlockingV2Stub
     * Gets all root channels (i.e. channels the application has directly
      return getFileDescriptor().findServiceByName("Channelz");
      };
     * Gets all root channels (i.e. channels the application has directly
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
  /**
        io.grpc.stub.StreamObserver<io.grpc.channelz.v1.GetServersResponse> responseObserver) {
    }
      return io.grpc.stub.ClientCalls.futureUnaryCall(
     * created). This does not include subchannels nor non-top level channels.
              io.grpc.MethodDescriptor.<io.grpc.channelz.v1.GetSubchannelRequest, io.grpc.channelz.v1.GetSubchannelResponse>newBuilder()

              (io.grpc.stub.StreamObserver<io.grpc.channelz.v1.GetTopChannelsResponse>) responseObserver);
          getChannel().newCall(getGetServerMethod(), getCallOptions()), request, responseObserver);
     * Returns a single Server, or else a NOT_FOUND code.
      return io.grpc.stub.ClientCalls.futureUnaryCall(
        @java.lang.Override
   */
    /**
    /**
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)


     * Returns a single Server, or else a NOT_FOUND code.
  private static final int METHODID_GET_SERVER = 2;
     * </pre>
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
     * </pre>
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTopChannels"))
      }
      return new ChannelzBlockingV2Stub(channel, callOptions);
     */
    }
     * <pre>
    @java.lang.Override
                  io.grpc.channelz.v1.GetTopChannelsRequest.getDefaultInstance()))

      io.grpc.stub.ClientCalls.asyncUnaryCall(
     * <pre>
     * </pre>
  }
  private static final int METHODID_GET_SERVERS = 1;
  @io.grpc.stub.annotations.RpcMethod(
          serviceImpl.getSubchannel((io.grpc.channelz.v1.GetSubchannelRequest) request,
     * <pre>
  }
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetChannel"))
     */
        .addMethod(
  public static io.grpc.MethodDescriptor<io.grpc.channelz.v1.GetSocketRequest,
    }
     * <pre>
    }
    default void getServerSockets(io.grpc.channelz.v1.GetServerSocketsRequest request,
package io.grpc.channelz.v1;
    }
    public io.grpc.channelz.v1.GetServersResponse getServers(io.grpc.channelz.v1.GetServersRequest request) throws io.grpc.StatusException {

   * <pre>
              (io.grpc.stub.StreamObserver<io.grpc.channelz.v1.GetSocketResponse>) responseObserver);
      io.grpc.channelz.v1.GetServerSocketsResponse> getGetServerSocketsMethod;
            new MethodHandlers<

        if ((getGetSubchannelMethod = ChannelzGrpc.getGetSubchannelMethod) == null) {
          getChannel().newCall(getGetServerMethod(), getCallOptions()), request);
      io.grpc.stub.ClientCalls.asyncUnaryCall(
     * Returns a single Socket or else a NOT_FOUND code.
              .setSampledToLocalTracing(true)
              io.grpc.channelz.v1.GetSocketResponse>(
    return getGetServerMethod;
    }
     * Returns a single Channel, or else a NOT_FOUND code.
          return new ChannelzFutureStub(channel, callOptions);
              .addMethod(getGetSocketMethod())
    io.grpc.stub.AbstractStub.StubFactory<ChannelzBlockingV2Stub> factory =

    public com.google.common.util.concurrent.ListenableFuture<io.grpc.channelz.v1.GetSubchannelResponse> getSubchannel(
    }

     * </pre>
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  }
    private ChannelzFutureStub(
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

      return io.grpc.stub.ClientCalls.blockingUnaryCall(
    }
  }
              .build();
      super(channel, callOptions);

              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
 * <pre>
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
/**
     * </pre>
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
        if ((getGetChannelMethod = ChannelzGrpc.getGetChannelMethod) == null) {

      synchronized (ChannelzGrpc.class) {
      return getServiceDescriptor().findMethodByName(methodName);

    }
        .addMethod(
    default void getChannel(io.grpc.channelz.v1.GetChannelRequest request,
      super(channel, callOptions);
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.channelz.v1.GetServersResponse> getServers(
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
    public void getServerSockets(io.grpc.channelz.v1.GetServerSocketsRequest request,
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
    }
   * information.
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.channelz.v1.GetServerSocketsResponse> getServerSockets(
        result = serviceDescriptor;



    }
              .addMethod(getGetTopChannelsMethod())
     */
     * Returns a single Socket or else a NOT_FOUND code.
        io.grpc.stub.StreamObserver<io.grpc.channelz.v1.GetServerSocketsResponse> responseObserver) {
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.channelz.v1.GetSocketResponse> getSocket(
  public static final java.lang.String SERVICE_NAME = "grpc.channelz.v1.Channelz";
     */

}
     */

      io.grpc.stub.ClientCalls.asyncUnaryCall(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
          getChannel(), getGetSubchannelMethod(), getCallOptions(), request);
          getChannel().newCall(getGetServerSocketsMethod(), getCallOptions()), request);
      io.grpc.channelz.v1.GetTopChannelsResponse> getGetTopChannelsMethod() {
              (io.grpc.stub.StreamObserver<io.grpc.channelz.v1.GetChannelResponse>) responseObserver);
    /**
     * <pre>

     * <pre>
     * </pre>
  /**
      };
          break;
   * </pre>
      super(channel, callOptions);
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          serviceImpl.getTopChannels((io.grpc.channelz.v1.GetTopChannelsRequest) request,
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
    public io.grpc.channelz.v1.GetSubchannelResponse getSubchannel(io.grpc.channelz.v1.GetSubchannelRequest request) {
      extends ChannelzBaseDescriptorSupplier {
     * </pre>
    @java.lang.Override
        }
     * </pre>
  private static final int METHODID_GET_SUBCHANNEL = 5;
              io.grpc.channelz.v1.GetServerSocketsRequest,
    @java.lang.Override
          io.grpc.stub.ServerCalls.asyncUnaryCall(
  }
    public void getServers(io.grpc.channelz.v1.GetServersRequest request,
     * </pre>
     */
     * </pre>
    }
    /**
                service, METHODID_GET_SERVER_SOCKETS)))
  /**
              io.grpc.channelz.v1.GetServerSocketsResponse>(
    }
              io.grpc.MethodDescriptor.<io.grpc.channelz.v1.GetChannelRequest, io.grpc.channelz.v1.GetChannelResponse>newBuilder()
  private static volatile io.grpc.MethodDescriptor<io.grpc.channelz.v1.GetServerSocketsRequest,
   */
     * <pre>
  /**
      }
    @java.lang.Override
  public static io.grpc.MethodDescriptor<io.grpc.channelz.v1.GetServerRequest,
        if (result == null) {
    io.grpc.MethodDescriptor<io.grpc.channelz.v1.GetChannelRequest, io.grpc.channelz.v1.GetChannelResponse> getGetChannelMethod;
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
                service, METHODID_GET_SUBCHANNEL)))
     * </pre>
    /**
          ChannelzGrpc.getGetServerMethod = getGetServerMethod =
      this.serviceImpl = serviceImpl;
   * </pre>
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    }
          serviceImpl.getServer((io.grpc.channelz.v1.GetServerRequest) request,
      new io.grpc.stub.AbstractStub.StubFactory<ChannelzBlockingV2Stub>() {
    default void getServers(io.grpc.channelz.v1.GetServersRequest request,
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
   * <pre>
      synchronized (ChannelzGrpc.class) {
     */
     * Gets all root channels (i.e. channels the application has directly
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
  public static io.grpc.MethodDescriptor<io.grpc.channelz.v1.GetSubchannelRequest,
          io.grpc.stub.ServerCalls.asyncUnaryCall(

              io.grpc.channelz.v1.GetServersResponse>(
   * information.
          ChannelzGrpc.getGetServersMethod = getGetServersMethod =
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
      io.grpc.channelz.v1.GetChannelResponse> getGetChannelMethod() {
    default void getSocket(io.grpc.channelz.v1.GetSocketRequest request,
    /**
   * <pre>

    ChannelzMethodDescriptorSupplier(java.lang.String methodName) {
     * Returns a single Server, or else a NOT_FOUND code.
    protected ChannelzStub build(
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetServerSocketsMethod(), responseObserver);

      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
      io.grpc.Channel channel) {
    }
     * <pre>

              .addMethod(getGetSubchannelMethod())
    public void getTopChannels(io.grpc.channelz.v1.GetTopChannelsRequest request,
          getChannel().newCall(getGetChannelMethod(), getCallOptions()), request);
        }
     */

    /**
      io.grpc.channelz.v1.GetChannelResponse> getGetChannelMethod;
  public static ChannelzBlockingStub newBlockingStub(
      switch (methodId) {
      io.grpc.channelz.v1.GetServerResponse> getGetServerMethod;
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
      io.grpc.stub.ClientCalls.asyncUnaryCall(
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
   * A stub to allow clients to do synchronous rpc calls to service Channelz.
  public static io.grpc.MethodDescriptor<io.grpc.channelz.v1.GetTopChannelsRequest,
    if ((getGetSubchannelMethod = ChannelzGrpc.getGetSubchannelMethod) == null) {
        if ((getGetServerMethod = ChannelzGrpc.getGetServerMethod) == null) {
     * Returns a single Channel, or else a NOT_FOUND code.


     */
   * information.
     * <pre>
      requestType = io.grpc.channelz.v1.GetServerSocketsRequest.class,
    }
      io.grpc.channelz.v1.GetServersResponse> getGetServersMethod;
     * </pre>
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetServerMethod(), responseObserver);
    public io.grpc.channelz.v1.GetSocketResponse getSocket(io.grpc.channelz.v1.GetSocketRequest request) {
   */
          io.grpc.stub.ServerCalls.asyncUnaryCall(
      };
     */
              .setSampledToLocalTracing(true)
      }
    private ChannelzBlockingV2Stub(
  }
          getChannel(), getGetServerMethod(), getCallOptions(), request);
                  io.grpc.channelz.v1.GetServerResponse.getDefaultInstance()))
        io.grpc.channelz.v1.GetSubchannelRequest request) {
          io.grpc.stub.ServerCalls.asyncUnaryCall(
    private final AsyncService serviceImpl;
    /**
      extends io.grpc.stub.AbstractBlockingStub<ChannelzBlockingV2Stub> {

              io.grpc.channelz.v1.GetServersRequest,
     * Gets all server sockets that exist in the process.
     * <pre>
  }
  @io.grpc.stub.annotations.RpcMethod(
    }
    }
   * Creates a new blocking-style stub that supports all types of calls on the service
     */
public final class ChannelzGrpc {
    io.grpc.MethodDescriptor<io.grpc.channelz.v1.GetServerRequest, io.grpc.channelz.v1.GetServerResponse> getGetServerMethod;
        case METHODID_GET_SERVER:
     */
        .build();
        .addMethod(
    io.grpc.stub.AbstractStub.StubFactory<ChannelzBlockingStub> factory =
    }
     * Returns a single Socket or else a NOT_FOUND code.
              io.grpc.channelz.v1.GetSocketRequest,
    }
     */
    /**
    }
                  io.grpc.channelz.v1.GetTopChannelsResponse.getDefaultInstance()))
      }
              io.grpc.channelz.v1.GetTopChannelsRequest,
    }
     * <pre>
      io.grpc.channelz.v1.GetServerSocketsResponse> getGetServerSocketsMethod() {

    }
  private static final class MethodHandlers<Req, Resp> implements
        }
     * <pre>
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
    io.grpc.MethodDescriptor<io.grpc.channelz.v1.GetSubchannelRequest, io.grpc.channelz.v1.GetSubchannelResponse> getGetSubchannelMethod;

  public static io.grpc.MethodDescriptor<io.grpc.channelz.v1.GetChannelRequest,
              .addMethod(getGetServersMethod())
      io.grpc.stub.ClientCalls.asyncUnaryCall(
              .setSampledToLocalTracing(true)
     */
              .setSchemaDescriptor(new ChannelzMethodDescriptorSupplier("GetServers"))
    }
    }
              .build();
     */
    if (result == null) {
    /**
      fullMethodName = SERVICE_NAME + '/' + "GetSubchannel",
     * </pre>
          ChannelzGrpc.getGetChannelMethod = getGetChannelMethod =
   * information.
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
        @java.lang.Override
     */

      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.channelz.v1.GetServerResponse> getServer(
   * Channelz is a service exposed by gRPC servers that provides detailed debug
   * </pre>
    }
        io.grpc.channelz.v1.GetTopChannelsRequest request) {
     */
   * <pre>
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
     * <pre>

      switch (methodId) {
    /**
     * Returns a single Channel, or else a NOT_FOUND code.

   * A stub to allow clients to do ListenableFuture-style rpc calls to service Channelz.
    /**

              .addMethod(getGetServerSocketsMethod())
    public void getSubchannel(io.grpc.channelz.v1.GetSubchannelRequest request,
     */
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    public io.grpc.stub.StreamObserver<Req> invoke(
          getChannel().newCall(getGetServersMethod(), getCallOptions()), request, responseObserver);
          ChannelzGrpc.getGetTopChannelsMethod = getGetTopChannelsMethod =
          getChannel(), getGetServerSocketsMethod(), getCallOptions(), request);
     * </pre>
 * information.

  }
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSocketMethod(), responseObserver);
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,

          getGetSocketMethod(),
          getChannel().newCall(getGetServersMethod(), getCallOptions()), request);
    /**
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  }
    return ChannelzBlockingStub.newStub(factory, channel);
     * <pre>
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
  public static final class ChannelzFutureStub
  private static volatile io.grpc.MethodDescriptor<io.grpc.channelz.v1.GetChannelRequest,
                  io.grpc.channelz.v1.GetSocketRequest.getDefaultInstance()))
              .build();
          break;
    /**
    default void getTopChannels(io.grpc.channelz.v1.GetTopChannelsRequest request,
              (io.grpc.stub.StreamObserver<io.grpc.channelz.v1.GetServerResponse>) responseObserver);
        io.grpc.stub.StreamObserver<io.grpc.channelz.v1.GetChannelResponse> responseObserver) {
  /**
          getChannel(), getGetTopChannelsMethod(), getCallOptions(), request);
     * Returns a single Socket or else a NOT_FOUND code.
     * <pre>
 * </pre>
              .setSchemaDescriptor(new ChannelzMethodDescriptorSupplier("GetServerSockets"))
     */
              .build();
        io.grpc.channelz.v1.GetServerRequest request) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
     * </pre>
    }
     */
        if ((getGetTopChannelsMethod = ChannelzGrpc.getGetTopChannelsMethod) == null) {
  private static volatile io.grpc.MethodDescriptor<io.grpc.channelz.v1.GetSocketRequest,
        io.grpc.channelz.v1.GetServersRequest request) {
    protected ChannelzBlockingStub build(
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      fullMethodName = SERVICE_NAME + '/' + "GetServerSockets",
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.channelz.v1.GetTopChannelsResponse> getTopChannels(

     * </pre>
     * created). This does not include subchannels nor non-top level channels.
                service, METHODID_GET_TOP_CHANNELS)))
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTopChannelsMethod(), responseObserver);
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          throw new AssertionError();
     */

  private static final class ChannelzFileDescriptorSupplier
      }
    }
    }
      return new ChannelzFutureStub(channel, callOptions);
  public static io.grpc.MethodDescriptor<io.grpc.channelz.v1.GetServersRequest,
     * </pre>
        io.grpc.stub.StreamObserver<io.grpc.channelz.v1.GetSubchannelResponse> responseObserver) {
import static io.grpc.MethodDescriptor.generateFullMethodName;
    return ChannelzStub.newStub(factory, channel);
     * created). This does not include subchannels nor non-top level channels.
          getChannel(), getGetServerMethod(), getCallOptions(), request);
    public io.grpc.channelz.v1.GetSocketResponse getSocket(io.grpc.channelz.v1.GetSocketRequest request) throws io.grpc.StatusException {
     * </pre>
    }
   * Base class for the server implementation of the service Channelz.
     * </pre>
    return ChannelzFutureStub.newStub(factory, channel);
        case METHODID_GET_CHANNEL:
  private static final int METHODID_GET_TOP_CHANNELS = 0;
          getChannel().newCall(getGetTopChannelsMethod(), getCallOptions()), request, responseObserver);
    if ((getGetServerSocketsMethod = ChannelzGrpc.getGetServerSocketsMethod) == null) {
      }
              io.grpc.MethodDescriptor.<io.grpc.channelz.v1.GetSocketRequest, io.grpc.channelz.v1.GetSocketResponse>newBuilder()
        public ChannelzFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    }
     */
          break;
  private static final int METHODID_GET_SERVER_SOCKETS = 3;
        io.grpc.stub.StreamObserver<io.grpc.channelz.v1.GetServerSocketsResponse> responseObserver) {
   * <pre>

  }
   */
    public io.grpc.channelz.v1.GetServerSocketsResponse getServerSockets(io.grpc.channelz.v1.GetServerSocketsRequest request) throws io.grpc.StatusException {
    }
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
        .addMethod(
     * </pre>
     * Returns a single Socket or else a NOT_FOUND code.
    public void getChannel(io.grpc.channelz.v1.GetChannelRequest request,
        }
              io.grpc.channelz.v1.GetServerResponse>(
     */
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSubchannel"))
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {

  public static ChannelzBlockingV2Stub newBlockingV2Stub(
    return getGetServerSocketsMethod;
        if ((getGetSocketMethod = ChannelzGrpc.getGetSocketMethod) == null) {
    /**
    }
  /**

    protected ChannelzFutureStub build(
     * Gets all server sockets that exist in the process.
    }
          getGetServersMethod(),
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
        }
      io.grpc.stub.ClientCalls.asyncUnaryCall(
     * </pre>
              .setSchemaDescriptor(new ChannelzFileDescriptorSupplier())
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetServerSockets"))
      io.grpc.channelz.v1.GetSubchannelResponse> getGetSubchannelMethod;
    public io.grpc.channelz.v1.GetTopChannelsResponse getTopChannels(io.grpc.channelz.v1.GetTopChannelsRequest request) throws io.grpc.StatusException {
        case METHODID_GET_TOP_CHANNELS:
     * Gets all servers that exist in the process.
              (io.grpc.stub.StreamObserver<io.grpc.channelz.v1.GetServerSocketsResponse>) responseObserver);
        }
      extends io.grpc.stub.AbstractFutureStub<ChannelzFutureStub> {
      requestType = io.grpc.channelz.v1.GetChannelRequest.class,



      responseType = io.grpc.channelz.v1.GetSocketResponse.class,
  @io.grpc.stub.annotations.RpcMethod(
          break;
                  io.grpc.channelz.v1.GetServersResponse.getDefaultInstance()))
     * <pre>
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetChannelMethod(), responseObserver);
      io.grpc.Channel channel) {


    io.grpc.stub.AbstractStub.StubFactory<ChannelzFutureStub> factory =
          break;
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      implements io.grpc.BindableService, AsyncService {

              io.grpc.channelz.v1.GetSubchannelResponse>(
    /**
    }
    }
     * Returns a single Subchannel, or else a NOT_FOUND code.
    MethodHandlers(AsyncService serviceImpl, int methodId) {
  }
      io.grpc.channelz.v1.GetSocketResponse> getGetSocketMethod;
              .addMethod(getGetServerMethod())
      extends io.grpc.stub.AbstractAsyncStub<ChannelzStub> {
                  io.grpc.channelz.v1.GetChannelResponse.getDefaultInstance()))
     * <pre>
        io.grpc.stub.StreamObserver<io.grpc.channelz.v1.GetServerResponse> responseObserver) {
     * <pre>
   * information.
    @java.lang.Override
    /**
      super(channel, callOptions);
   * Channelz is a service exposed by gRPC servers that provides detailed debug
      synchronized (ChannelzGrpc.class) {
        if ((getGetServerSocketsMethod = ChannelzGrpc.getGetServerSocketsMethod) == null) {
    /**
        io.grpc.stub.StreamObserver<io.grpc.channelz.v1.GetSocketResponse> responseObserver) {
   * Creates a new async stub that supports all call types for the service
    @java.lang.SuppressWarnings("unchecked")
          getChannel(), getGetSocketMethod(), getCallOptions(), request);
    }
        io.grpc.stub.StreamObserver<io.grpc.channelz.v1.GetTopChannelsResponse> responseObserver) {
  /**

              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          ChannelzGrpc.getGetSocketMethod = getGetSocketMethod =
                service, METHODID_GET_SERVERS)))
    }
    /**
              .addMethod(getGetChannelMethod())
  }
    public com.google.common.util.concurrent.ListenableFuture<io.grpc.channelz.v1.GetChannelResponse> getChannel(
      fullMethodName = SERVICE_NAME + '/' + "GetChannel",
    public io.grpc.channelz.v1.GetChannelResponse getChannel(io.grpc.channelz.v1.GetChannelRequest request) throws io.grpc.StatusException {
              .build();
      }

              (io.grpc.stub.StreamObserver<io.grpc.channelz.v1.GetServersResponse>) responseObserver);
        public ChannelzBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        }
          getChannel(), getGetTopChannelsMethod(), getCallOptions(), request);
      }

  public static abstract class ChannelzImplBase
  }
   * </pre>
    @java.lang.Override
      extends ChannelzBaseDescriptorSupplier
      requestType = io.grpc.channelz.v1.GetServersRequest.class,
    if ((getGetSocketMethod = ChannelzGrpc.getGetSocketMethod) == null) {
     * Returns a single Subchannel, or else a NOT_FOUND code.
  private static volatile io.grpc.MethodDescriptor<io.grpc.channelz.v1.GetTopChannelsRequest,
        case METHODID_GET_SUBCHANNEL:

              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
          getChannel(), getGetChannelMethod(), getCallOptions(), request);
              .setSampledToLocalTracing(true)
    }
      io.grpc.channelz.v1.GetTopChannelsResponse> getGetTopChannelsMethod;
