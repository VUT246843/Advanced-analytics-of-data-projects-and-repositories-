        @java.lang.Override
      }
            new MethodHandlers<
    }
  /**
    private AuthorizationBlockingV2Stub(
      extends io.grpc.stub.AbstractFutureStub<AuthorizationFutureStub> {

 * requests to a networked service.
   * A generic interface for performing authorization check on incoming

        default:
  }
    protected AuthorizationFutureStub build(
    AuthorizationBaseDescriptorSupplier() {}
  /**
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
   * <pre>

  }
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCheckMethod(), responseObserver);
  }
   */
        @java.lang.Override
/**
     * incoming request, and returns status `OK` or not `OK`.
  public static final java.lang.String SERVICE_NAME = "envoy.service.auth.v3.Authorization";
          return new AuthorizationStub(channel, callOptions);
        }
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {

          getChannel(), getCheckMethod(), getCallOptions(), request);
  public static final class AuthorizationBlockingV2Stub
   * <pre>
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
              .build();
   * A stub to allow clients to do synchronous rpc calls to service Authorization.
     */
          return new AuthorizationBlockingStub(channel, callOptions);

  public static final class AuthorizationFutureStub
  }
   * </pre>
        result = serviceDescriptor;
   * Creates a new async stub that supports all call types for the service
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)


     * <pre>
          AuthorizationGrpc.getCheckMethod = getCheckMethod =
  }
    if ((getCheckMethod = AuthorizationGrpc.getCheckMethod) == null) {
      };

        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        io.grpc.stub.StreamObserver<io.envoyproxy.envoy.service.auth.v3.CheckResponse> responseObserver) {
   */
    io.grpc.stub.AbstractStub.StubFactory<AuthorizationBlockingStub> factory =
  }

      }
    }
          serviceImpl.check((io.envoyproxy.envoy.service.auth.v3.CheckRequest) request,
      switch (methodId) {
        default:
      new io.grpc.stub.AbstractStub.StubFactory<AuthorizationBlockingStub>() {
              .addMethod(getCheckMethod())
  private static final class MethodHandlers<Req, Resp> implements
package io.envoyproxy.envoy.service.auth.v3;
   * Base class for the server implementation of the service Authorization.
    default void check(io.envoyproxy.envoy.service.auth.v3.CheckRequest request,
    }
    private AuthorizationFutureStub(
    public io.envoyproxy.envoy.service.auth.v3.CheckResponse check(io.envoyproxy.envoy.service.auth.v3.CheckRequest request) throws io.grpc.StatusException {
      return new AuthorizationFutureStub(channel, callOptions);

        io.envoyproxy.envoy.service.auth.v3.CheckRequest request) {
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {

   */
      return new AuthorizationBlockingStub(channel, callOptions);
  }
        .build();
import static io.grpc.MethodDescriptor.generateFullMethodName;

    io.grpc.stub.AbstractStub.StubFactory<AuthorizationFutureStub> factory =
    }
      extends io.grpc.stub.AbstractBlockingStub<AuthorizationBlockingV2Stub> {
     * Performs authorization check based on the attributes associated with the
  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
public final class AuthorizationGrpc {
    }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    AuthorizationFileDescriptorSupplier() {}
      io.envoyproxy.envoy.service.auth.v3.CheckResponse> getCheckMethod() {
              .setSchemaDescriptor(new AuthorizationFileDescriptorSupplier())
      io.envoyproxy.envoy.service.auth.v3.CheckResponse> getCheckMethod;
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
      io.grpc.Channel channel) {
              .setSampledToLocalTracing(true)
      fullMethodName = SERVICE_NAME + '/' + "Check",
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
                  io.envoyproxy.envoy.service.auth.v3.CheckResponse.getDefaultInstance()))
    io.grpc.stub.AbstractStub.StubFactory<AuthorizationBlockingV2Stub> factory =
    }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
  /**
  /**
    public io.envoyproxy.envoy.service.auth.v3.CheckResponse check(io.envoyproxy.envoy.service.auth.v3.CheckRequest request) {
  }
        if ((getCheckMethod = AuthorizationGrpc.getCheckMethod) == null) {

        case METHODID_CHECK:
      extends AuthorizationBaseDescriptorSupplier {
      return io.grpc.stub.ClientCalls.futureUnaryCall(

  }
        }

    /**
   * A generic interface for performing authorization check on incoming
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {

    @java.lang.Override
      extends io.grpc.stub.AbstractAsyncStub<AuthorizationStub> {
    }
   * A stub to allow clients to do limited synchronous rpc calls to service Authorization.
    }
      synchronized (AuthorizationGrpc.class) {
      new io.grpc.stub.AbstractStub.StubFactory<AuthorizationFutureStub>() {
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Check"))

    }
  public interface AsyncService {
  /**
  }
        }
    }
}
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

  public static AuthorizationFutureStub newFutureStub(
  @io.grpc.stub.annotations.RpcMethod(
  public static final class AuthorizationBlockingStub

      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
   * requests to a networked service.
      return AuthorizationGrpc.bindService(this);
     * incoming request, and returns status `OK` or not `OK`.
      };
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

      return getFileDescriptor().findServiceByName("Authorization");
  public static AuthorizationBlockingV2Stub newBlockingV2Stub(
   * <pre>
   * </pre>
      implements io.grpc.BindableService, AsyncService {
  /**
   * A generic interface for performing authorization check on incoming

     * </pre>
    private final java.lang.String methodName;
    /**
    }
   */
              .setSchemaDescriptor(new AuthorizationMethodDescriptorSupplier("Check"))
      this.methodId = methodId;
 * </pre>
    }
 * A generic interface for performing authorization check on incoming

          throw new AssertionError();
    return result;
   * <pre>
  private AuthorizationGrpc() {}
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
  }
                service, METHODID_CHECK)))
   * <pre>
  private static abstract class AuthorizationBaseDescriptorSupplier
   * A generic interface for performing authorization check on incoming
   * Creates a new blocking-style stub that supports all types of calls on the service
    protected AuthorizationBlockingStub build(
  }
   * requests to a networked service.
    private final int methodId;
        public AuthorizationStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
        }
          getChannel().newCall(getCheckMethod(), getCallOptions()), request, responseObserver);
      return new AuthorizationStub(channel, callOptions);
     * </pre>
    return getCheckMethod;
  private static final int METHODID_CHECK = 0;
     * <pre>
              io.envoyproxy.envoy.service.auth.v3.CheckResponse>(
      extends io.grpc.stub.AbstractBlockingStub<AuthorizationBlockingStub> {
        .addMethod(
    private AuthorizationStub(
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    @java.lang.SuppressWarnings("unchecked")
        public AuthorizationFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

        public AuthorizationBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    return AuthorizationStub.newStub(factory, channel);
    public void check(io.envoyproxy.envoy.service.auth.v3.CheckRequest request,
     * </pre>

    @java.lang.Override
        }
          throw new AssertionError();
    /**
  /**
              (io.grpc.stub.StreamObserver<io.envoyproxy.envoy.service.auth.v3.CheckResponse>) responseObserver);
      io.grpc.Channel channel) {
     * <pre>
      super(channel, callOptions);
      }


    protected AuthorizationStub build(
     * Performs authorization check based on the attributes associated with the
              io.envoyproxy.envoy.service.auth.v3.CheckRequest,
    io.grpc.MethodDescriptor<io.envoyproxy.envoy.service.auth.v3.CheckRequest, io.envoyproxy.envoy.service.auth.v3.CheckResponse> getCheckMethod;
     * </pre>
          getChannel(), getCheckMethod(), getCallOptions(), request);

  public static io.grpc.MethodDescriptor<io.envoyproxy.envoy.service.auth.v3.CheckRequest,
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
  }


  // Static method descriptors that strictly reflect the proto.
    }
    }
  public static AuthorizationStub newStub(io.grpc.Channel channel) {
    MethodHandlers(AsyncService serviceImpl, int methodId) {
   * </pre>
  private static volatile io.grpc.MethodDescriptor<io.envoyproxy.envoy.service.auth.v3.CheckRequest,
    @java.lang.Override
    @java.lang.Override
      requestType = io.envoyproxy.envoy.service.auth.v3.CheckRequest.class,
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
 * <pre>
     * Performs authorization check based on the attributes associated with the
      io.grpc.stub.ClientCalls.asyncUnaryCall(
      switch (methodId) {
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
     * Performs authorization check based on the attributes associated with the

     */
  }
    /**
        io.grpc.stub.StreamObserver<io.envoyproxy.envoy.service.auth.v3.CheckResponse> responseObserver) {
   * A stub to allow clients to do asynchronous rpc calls to service Authorization.

  public static abstract class AuthorizationImplBase
   * requests to a networked service.

        if (result == null) {
     */
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
        }
    }
    }
      }
    private AuthorizationBlockingStub(
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
  }
    io.grpc.stub.AbstractStub.StubFactory<AuthorizationStub> factory =
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
     * incoming request, and returns status `OK` or not `OK`.


     * Performs authorization check based on the attributes associated with the
      responseType = io.envoyproxy.envoy.service.auth.v3.CheckResponse.class,
   * A generic interface for performing authorization check on incoming
    public com.google.common.util.concurrent.ListenableFuture<io.envoyproxy.envoy.service.auth.v3.CheckResponse> check(
  public static AuthorizationBlockingStub newBlockingStub(
   * <pre>
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
      this.serviceImpl = serviceImpl;
   * A generic interface for performing authorization check on incoming
  /**
      return getServiceDescriptor().findMethodByName(methodName);
     */
          getChannel().newCall(getCheckMethod(), getCallOptions()), request);
   * requests to a networked service.
  private static final class AuthorizationMethodDescriptorSupplier
      };
      io.grpc.Channel channel) {
    /**
     * </pre>
    }
   */
     * incoming request, and returns status `OK` or not `OK`.
                  io.envoyproxy.envoy.service.auth.v3.CheckRequest.getDefaultInstance()))
        @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
    @java.lang.Override
   */
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
          break;
   */
              io.grpc.MethodDescriptor.<io.envoyproxy.envoy.service.auth.v3.CheckRequest, io.envoyproxy.envoy.service.auth.v3.CheckResponse>newBuilder()
 */
      return io.envoyproxy.envoy.service.auth.v3.ExternalAuthProto.getDescriptor();
    }
   * requests to a networked service.
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      this.methodName = methodName;
        @java.lang.Override
      synchronized (AuthorizationGrpc.class) {

      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  }
  public static final class AuthorizationStub
     * incoming request, and returns status `OK` or not `OK`.
   * A stub to allow clients to do ListenableFuture-style rpc calls to service Authorization.
     * <pre>
          return new AuthorizationBlockingV2Stub(channel, callOptions);
   * </pre>

      extends AuthorizationBaseDescriptorSupplier
  /**
      super(channel, callOptions);
    private final AsyncService serviceImpl;
   * requests to a networked service.
    }
          return new AuthorizationFutureStub(channel, callOptions);

    @java.lang.Override
     */
  /**
    if (result == null) {
    }

    }
   * </pre>
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
    return AuthorizationBlockingV2Stub.newStub(factory, channel);
      super(channel, callOptions);
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    }
    return AuthorizationBlockingStub.newStub(factory, channel);
@io.grpc.stub.annotations.GrpcGenerated
     * <pre>

   */
    protected AuthorizationBlockingV2Stub build(
   */
      new io.grpc.stub.AbstractStub.StubFactory<AuthorizationStub>() {
              .build();
  }

          getCheckMethod(),
   */
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
      super(channel, callOptions);
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
      new io.grpc.stub.AbstractStub.StubFactory<AuthorizationBlockingV2Stub>() {
  private static final class AuthorizationFileDescriptorSupplier
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
    @java.lang.Override
      };
    return AuthorizationFutureStub.newStub(factory, channel);
        public AuthorizationBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   * </pre>
    }
          io.grpc.stub.ServerCalls.asyncUnaryCall(

      return new AuthorizationBlockingV2Stub(channel, callOptions);
    @java.lang.Override
    AuthorizationMethodDescriptorSupplier(java.lang.String methodName) {
