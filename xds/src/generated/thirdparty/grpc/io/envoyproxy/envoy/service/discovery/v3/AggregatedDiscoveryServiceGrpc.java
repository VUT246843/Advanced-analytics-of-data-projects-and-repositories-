   * </pre>
    }
    io.grpc.stub.AbstractStub.StubFactory<AggregatedDiscoveryServiceFutureStub> factory =

      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
  }
  private static final class AggregatedDiscoveryServiceMethodDescriptorSupplier
   * <pre>
  }
    }
        @java.lang.Override
    protected AggregatedDiscoveryServiceStub build(
        io.grpc.stub.StreamObserver<io.envoyproxy.envoy.service.discovery.v3.DeltaDiscoveryResponse> responseObserver) {
   * A stub to allow clients to do synchronous rpc calls to service AggregatedDiscoveryService.
   * ADS and how it is intended to be used by a management server. ADS requests
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {

                  io.envoyproxy.envoy.service.discovery.v3.DiscoveryRequest.getDefaultInstance()))
              (io.grpc.stub.StreamObserver<io.envoyproxy.envoy.service.discovery.v3.DeltaDiscoveryResponse>) responseObserver);
    io.grpc.stub.AbstractStub.StubFactory<AggregatedDiscoveryServiceBlockingV2Stub> factory =
    public io.grpc.stub.StreamObserver<Req> invoke(
    io.grpc.MethodDescriptor<io.envoyproxy.envoy.service.discovery.v3.DeltaDiscoveryRequest, io.envoyproxy.envoy.service.discovery.v3.DeltaDiscoveryResponse> getDeltaAggregatedResourcesMethod;
      io.grpc.Channel channel) {
    io.grpc.MethodDescriptor<io.envoyproxy.envoy.service.discovery.v3.DiscoveryRequest, io.envoyproxy.envoy.service.discovery.v3.DiscoveryResponse> getStreamAggregatedResourcesMethod;


      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
    protected AggregatedDiscoveryServiceBlockingStub build(
     * </pre>
   * See https://github.com/envoyproxy/envoy-api#apis for a description of the role of
    @java.lang.Override
    io.grpc.stub.AbstractStub.StubFactory<AggregatedDiscoveryServiceStub> factory =
              io.envoyproxy.envoy.service.discovery.v3.DiscoveryRequest,
        case METHODID_STREAM_AGGREGATED_RESOURCES:
   * </pre>
     * <pre>
   * multiplex many resource types on a single stream. The type_url in the
      return AggregatedDiscoveryServiceGrpc.bindService(this);
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
        }
   * <pre>
    @java.lang.Override
        }
    }
      return io.envoyproxy.envoy.service.discovery.v3.AdsProto.getDescriptor();
              io.grpc.MethodDescriptor.<io.envoyproxy.envoy.service.discovery.v3.DeltaDiscoveryRequest, io.envoyproxy.envoy.service.discovery.v3.DeltaDiscoveryResponse>newBuilder()
    public io.grpc.stub.BlockingClientCall<io.envoyproxy.envoy.service.discovery.v3.DiscoveryRequest, io.envoyproxy.envoy.service.discovery.v3.DiscoveryResponse>
      return io.grpc.stub.ClientCalls.blockingBidiStreamingCall(


      new io.grpc.stub.AbstractStub.StubFactory<AggregatedDiscoveryServiceFutureStub>() {
     * </pre>
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeltaAggregatedResources"))
  /**
     */
  /**
    private AggregatedDiscoveryServiceFutureStub(
    @java.lang.Override
     * This is a gRPC-only API.
    io.grpc.stub.AbstractStub.StubFactory<AggregatedDiscoveryServiceBlockingStub> factory =

        public AggregatedDiscoveryServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   * </pre>
      synchronized (AggregatedDiscoveryServiceGrpc.class) {
      new io.grpc.stub.AbstractStub.StubFactory<AggregatedDiscoveryServiceBlockingStub>() {
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
    public io.grpc.stub.StreamObserver<io.envoyproxy.envoy.service.discovery.v3.DiscoveryRequest> streamAggregatedResources(
     */
  public static final class AggregatedDiscoveryServiceStub

   */
      fullMethodName = SERVICE_NAME + '/' + "DeltaAggregatedResources",
  }
  public static AggregatedDiscoveryServiceStub newStub(io.grpc.Channel channel) {
    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      synchronized (AggregatedDiscoveryServiceGrpc.class) {
    private final int methodId;
   * the multiplexed singleton APIs at the Envoy instance and management server.
        if ((getDeltaAggregatedResourcesMethod = AggregatedDiscoveryServiceGrpc.getDeltaAggregatedResourcesMethod) == null) {
   * </pre>
      extends AggregatedDiscoveryServiceBaseDescriptorSupplier {
    }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  }


      extends io.grpc.stub.AbstractBlockingStub<AggregatedDiscoveryServiceBlockingV2Stub> {
    }
                  io.envoyproxy.envoy.service.discovery.v3.DeltaDiscoveryResponse.getDefaultInstance()))
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   * ADS and how it is intended to be used by a management server. ADS requests
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
  /**
   * the multiplexed singleton APIs at the Envoy instance and management server.
   * <pre>
    return AggregatedDiscoveryServiceBlockingStub.newStub(factory, channel);
              .build();
import static io.grpc.MethodDescriptor.generateFullMethodName;
    }
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
    /**
          getChannel().newCall(getDeltaAggregatedResourcesMethod(), getCallOptions()), responseObserver);
      switch (methodId) {
        }
 * <pre>
   * ADS and how it is intended to be used by a management server. ADS requests
      return new AggregatedDiscoveryServiceBlockingStub(channel, callOptions);
    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
     */
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
  public static AggregatedDiscoveryServiceBlockingStub newBlockingStub(
    if (result == null) {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
  }
      io.envoyproxy.envoy.service.discovery.v3.DiscoveryResponse> getStreamAggregatedResourcesMethod() {
   */
                  io.envoyproxy.envoy.service.discovery.v3.DiscoveryResponse.getDefaultInstance()))
   * A stub to allow clients to do asynchronous rpc calls to service AggregatedDiscoveryService.
        @java.lang.Override
   * See https://github.com/envoyproxy/envoy-api#apis for a description of the role of
      }
  }
    @java.lang.Override

          return new AggregatedDiscoveryServiceBlockingStub(channel, callOptions);
   * See https://github.com/envoyproxy/envoy-api#apis for a description of the role of
  }
   * have the same structure as their singleton xDS counterparts, but can
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
          throw new AssertionError();


  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;
   * Base class for the server implementation of the service AggregatedDiscoveryService.
          getChannel().newCall(getStreamAggregatedResourcesMethod(), getCallOptions()), responseObserver);
              .setSchemaDescriptor(new AggregatedDiscoveryServiceMethodDescriptorSupplier("DeltaAggregatedResources"))
    return AggregatedDiscoveryServiceFutureStub.newStub(factory, channel);
  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
    return AggregatedDiscoveryServiceStub.newStub(factory, channel);
              .setSampledToLocalTracing(true)

    private final java.lang.String methodName;
              io.grpc.MethodDescriptor.<io.envoyproxy.envoy.service.discovery.v3.DiscoveryRequest, io.envoyproxy.envoy.service.discovery.v3.DiscoveryResponse>newBuilder()
      extends io.grpc.stub.AbstractBlockingStub<AggregatedDiscoveryServiceBlockingStub> {
  public static final class AggregatedDiscoveryServiceFutureStub
  private static final class MethodHandlers<Req, Resp> implements
     * This is a gRPC-only API.
  }
      this.serviceImpl = serviceImpl;
    @java.lang.Override
    }
   * See https://github.com/envoyproxy/envoy-api#apis for a description of the role of
   * Creates a new blocking-style stub that supports all types of calls on the service
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.streamAggregatedResources(
   * See https://github.com/envoyproxy/envoy-api#apis for a description of the role of
  }

      extends AggregatedDiscoveryServiceBaseDescriptorSupplier
  @io.grpc.stub.annotations.RpcMethod(
          return new AggregatedDiscoveryServiceBlockingV2Stub(channel, callOptions);
      super(channel, callOptions);
              io.envoyproxy.envoy.service.discovery.v3.DeltaDiscoveryRequest,
    private AggregatedDiscoveryServiceStub(

          getStreamAggregatedResourcesMethod(),
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
/**
 * See https://github.com/envoyproxy/envoy-api#apis for a description of the role of
    }
  }
      responseType = io.envoyproxy.envoy.service.discovery.v3.DeltaDiscoveryResponse.class,
   * the multiplexed singleton APIs at the Envoy instance and management server.

   * ADS and how it is intended to be used by a management server. ADS requests
      responseType = io.envoyproxy.envoy.service.discovery.v3.DiscoveryResponse.class,
     * This is a gRPC-only API.
            new MethodHandlers<
    @java.lang.Override
    private final AsyncService serviceImpl;
        public AggregatedDiscoveryServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
    return AggregatedDiscoveryServiceBlockingV2Stub.newStub(factory, channel);
      return new AggregatedDiscoveryServiceFutureStub(channel, callOptions);
      extends io.grpc.stub.AbstractAsyncStub<AggregatedDiscoveryServiceStub> {
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
              io.envoyproxy.envoy.service.discovery.v3.DeltaDiscoveryResponse>(
  /**

              .setSampledToLocalTracing(true)
    }
    if ((getStreamAggregatedResourcesMethod = AggregatedDiscoveryServiceGrpc.getStreamAggregatedResourcesMethod) == null) {
    AggregatedDiscoveryServiceBaseDescriptorSupplier() {}
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getStreamAggregatedResourcesMethod(), responseObserver);
        .build();
        case METHODID_DELTA_AGGREGATED_RESOURCES:
   * Creates a new async stub that supports all call types for the service
    @java.lang.Override
        io.grpc.stub.StreamObserver<io.envoyproxy.envoy.service.discovery.v3.DiscoveryResponse> responseObserver) {
            new MethodHandlers<
    private AggregatedDiscoveryServiceBlockingStub(

              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StreamAggregatedResources"))
      switch (methodId) {
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)

    }
  public static io.grpc.MethodDescriptor<io.envoyproxy.envoy.service.discovery.v3.DeltaDiscoveryRequest,
      };

      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getDeltaAggregatedResourcesMethod(), responseObserver);
      fullMethodName = SERVICE_NAME + '/' + "StreamAggregatedResources",
        if (result == null) {


              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
          AggregatedDiscoveryServiceGrpc.getDeltaAggregatedResourcesMethod = getDeltaAggregatedResourcesMethod =
  public static final class AggregatedDiscoveryServiceBlockingStub
    @java.lang.Override
  private static final int METHODID_DELTA_AGGREGATED_RESOURCES = 1;
  /**
   * <pre>

    default io.grpc.stub.StreamObserver<io.envoyproxy.envoy.service.discovery.v3.DiscoveryRequest> streamAggregatedResources(
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
        public AggregatedDiscoveryServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   * ADS and how it is intended to be used by a management server. ADS requests
        io.grpc.stub.StreamObserver<io.envoyproxy.envoy.service.discovery.v3.DiscoveryResponse> responseObserver) {
  /**
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.deltaAggregatedResources(
   * DiscoveryRequest/DiscoveryResponse provides sufficient information to recover
      io.envoyproxy.envoy.service.discovery.v3.DeltaDiscoveryResponse> getDeltaAggregatedResourcesMethod() {
        @java.lang.Override
    MethodHandlers(AsyncService serviceImpl, int methodId) {
   * DiscoveryRequest/DiscoveryResponse provides sufficient information to recover
    }
        public AggregatedDiscoveryServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
              .setSchemaDescriptor(new AggregatedDiscoveryServiceFileDescriptorSupplier())
   * DiscoveryRequest/DiscoveryResponse provides sufficient information to recover
     */
  /**
    }
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
        }
 * the multiplexed singleton APIs at the Envoy instance and management server.
        streamAggregatedResources() {
    if ((getDeltaAggregatedResourcesMethod = AggregatedDiscoveryServiceGrpc.getDeltaAggregatedResourcesMethod) == null) {
   * ADS and how it is intended to be used by a management server. ADS requests
      };
        io.grpc.stub.StreamObserver<io.envoyproxy.envoy.service.discovery.v3.DeltaDiscoveryResponse> responseObserver) {
    AggregatedDiscoveryServiceMethodDescriptorSupplier(java.lang.String methodName) {
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
  /**
      io.envoyproxy.envoy.service.discovery.v3.DeltaDiscoveryResponse> getDeltaAggregatedResourcesMethod;
      }
          return new AggregatedDiscoveryServiceFutureStub(channel, callOptions);
    }
      synchronized (AggregatedDiscoveryServiceGrpc.class) {
      return io.grpc.stub.ClientCalls.blockingBidiStreamingCall(
   * multiplex many resource types on a single stream. The type_url in the
 * have the same structure as their singleton xDS counterparts, but can
   * multiplex many resource types on a single stream. The type_url in the
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)

      }
 */
    }
    return result;
   * have the same structure as their singleton xDS counterparts, but can
        }
   * multiplex many resource types on a single stream. The type_url in the
package io.envoyproxy.envoy.service.discovery.v3;
          return new AggregatedDiscoveryServiceStub(channel, callOptions);
  private static volatile io.grpc.MethodDescriptor<io.envoyproxy.envoy.service.discovery.v3.DiscoveryRequest,
          getDeltaAggregatedResourcesMethod(),
          AggregatedDiscoveryServiceGrpc.getStreamAggregatedResourcesMethod = getStreamAggregatedResourcesMethod =
   * multiplex many resource types on a single stream. The type_url in the
      implements io.grpc.BindableService, AsyncService {
    return getDeltaAggregatedResourcesMethod;
    }
   */

  }
  public static final java.lang.String SERVICE_NAME = "envoy.service.discovery.v3.AggregatedDiscoveryService";
     * <pre>

      io.envoyproxy.envoy.service.discovery.v3.DiscoveryResponse> getStreamAggregatedResourcesMethod;
   */
      this.methodName = methodName;

    }
        }
  }
  /**
    }
          getChannel(), getDeltaAggregatedResourcesMethod(), getCallOptions());
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      }

    io.grpc.ServiceDescriptor result = serviceDescriptor;
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   * the multiplexed singleton APIs at the Envoy instance and management server.
   */
      super(channel, callOptions);
   * multiplex many resource types on a single stream. The type_url in the
  public interface AsyncService {
 * </pre>
      this.methodId = methodId;
  public static final class AggregatedDiscoveryServiceBlockingV2Stub

   * have the same structure as their singleton xDS counterparts, but can
              .build();
   * DiscoveryRequest/DiscoveryResponse provides sufficient information to recover
   * have the same structure as their singleton xDS counterparts, but can
    protected AggregatedDiscoveryServiceBlockingV2Stub build(
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
    @java.lang.SuppressWarnings("unchecked")
        default:
          getChannel(), getStreamAggregatedResourcesMethod(), getCallOptions());
              .addMethod(getStreamAggregatedResourcesMethod())
                service, METHODID_STREAM_AGGREGATED_RESOURCES)))
 * DiscoveryRequest/DiscoveryResponse provides sufficient information to recover
      requestType = io.envoyproxy.envoy.service.discovery.v3.DiscoveryRequest.class,
              io.envoyproxy.envoy.service.discovery.v3.DiscoveryResponse>(
     * </pre>
              .addMethod(getDeltaAggregatedResourcesMethod())
  }

}
  public static AggregatedDiscoveryServiceBlockingV2Stub newBlockingV2Stub(
    public io.grpc.stub.BlockingClientCall<io.envoyproxy.envoy.service.discovery.v3.DeltaDiscoveryRequest, io.envoyproxy.envoy.service.discovery.v3.DeltaDiscoveryResponse>
      };
   */

  public static abstract class AggregatedDiscoveryServiceImplBase
   */
    AggregatedDiscoveryServiceFileDescriptorSupplier() {}
    /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service AggregatedDiscoveryService.
    }
      requestType = io.envoyproxy.envoy.service.discovery.v3.DeltaDiscoveryRequest.class,
  private AggregatedDiscoveryServiceGrpc() {}
  }

  private static volatile io.grpc.MethodDescriptor<io.envoyproxy.envoy.service.discovery.v3.DeltaDiscoveryRequest,
   */

    }
  private static final class AggregatedDiscoveryServiceFileDescriptorSupplier
    }
  }
        }
    /**
        .addMethod(
   * <pre>
      return new AggregatedDiscoveryServiceBlockingV2Stub(channel, callOptions);
        @java.lang.Override
        default:
      return getFileDescriptor().findServiceByName("AggregatedDiscoveryService");
    }
      extends io.grpc.stub.AbstractFutureStub<AggregatedDiscoveryServiceFutureStub> {
        deltaAggregatedResources() {
  }

    }
                service, METHODID_DELTA_AGGREGATED_RESOURCES)))
  @io.grpc.stub.annotations.RpcMethod(
    }
  /**
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
      return getServiceDescriptor().findMethodByName(methodName);

  }
              (io.grpc.stub.StreamObserver<io.envoyproxy.envoy.service.discovery.v3.DiscoveryResponse>) responseObserver);

   * have the same structure as their singleton xDS counterparts, but can
        result = serviceDescriptor;

    @java.lang.SuppressWarnings("unchecked")
   * <pre>
  // Static method descriptors that strictly reflect the proto.
    public io.grpc.stub.StreamObserver<io.envoyproxy.envoy.service.discovery.v3.DeltaDiscoveryRequest> deltaAggregatedResources(
        .addMethod(
   */
   * </pre>
     * <pre>
      new io.grpc.stub.AbstractStub.StubFactory<AggregatedDiscoveryServiceBlockingV2Stub>() {
 * ADS and how it is intended to be used by a management server. ADS requests

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
     */
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(

    default io.grpc.stub.StreamObserver<io.envoyproxy.envoy.service.discovery.v3.DeltaDiscoveryRequest> deltaAggregatedResources(
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
    private AggregatedDiscoveryServiceBlockingV2Stub(
      io.grpc.Channel channel) {
              .setSchemaDescriptor(new AggregatedDiscoveryServiceMethodDescriptorSupplier("StreamAggregatedResources"))
   * have the same structure as their singleton xDS counterparts, but can
   * A stub to allow clients to do limited synchronous rpc calls to service AggregatedDiscoveryService.
  }
  private static final int METHODID_STREAM_AGGREGATED_RESOURCES = 0;
      }
      };
    protected AggregatedDiscoveryServiceFutureStub build(
  private static abstract class AggregatedDiscoveryServiceBaseDescriptorSupplier
    /**
    /**
        if ((getStreamAggregatedResourcesMethod = AggregatedDiscoveryServiceGrpc.getStreamAggregatedResourcesMethod) == null) {
  public static io.grpc.MethodDescriptor<io.envoyproxy.envoy.service.discovery.v3.DiscoveryRequest,
   * DiscoveryRequest/DiscoveryResponse provides sufficient information to recover
      super(channel, callOptions);
              .build();
      new io.grpc.stub.AbstractStub.StubFactory<AggregatedDiscoveryServiceStub>() {

    }
     */
   * </pre>
      io.grpc.Channel channel) {
      return new AggregatedDiscoveryServiceStub(channel, callOptions);
public final class AggregatedDiscoveryServiceGrpc {
  public static AggregatedDiscoveryServiceFutureStub newFutureStub(
   */
    return getStreamAggregatedResourcesMethod;
 * multiplex many resource types on a single stream. The type_url in the
          throw new AssertionError();
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
      super(channel, callOptions);


    /**
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
   * See https://github.com/envoyproxy/envoy-api#apis for a description of the role of
                  io.envoyproxy.envoy.service.discovery.v3.DeltaDiscoveryRequest.getDefaultInstance()))
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
   * the multiplexed singleton APIs at the Envoy instance and management server.
   * the multiplexed singleton APIs at the Envoy instance and management server.
   * DiscoveryRequest/DiscoveryResponse provides sufficient information to recover
    }

@io.grpc.stub.annotations.GrpcGenerated
