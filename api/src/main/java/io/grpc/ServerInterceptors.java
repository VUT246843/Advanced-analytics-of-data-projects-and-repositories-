 *
  public static ServerServiceDefinition intercept(ServerServiceDefinition serviceDef,
          }
            .startCall(unwrappedCall, headers);
  }
    }

   * @param serviceDef   the service definition for which to intercept all its methods.
    }
  public static ServerServiceDefinition interceptForward(
    return useMarshalledMessages(serviceDef, marshaller, marshaller);

    return serviceDefBuilder.build();
   * @param serviceDef the service definition to convert messages to InputStream
    for (ServerMethodDefinition<?, ?> definition : wrappedMethods) {
              }
            final InputStream is = wrappedMethod.streamRequest(message);
   * and from InputStream for all methods.  The InputStream is guaranteed return true for
   * {@code ServerCallHandler}.  Calling this method combined with the intercept methods will
  }

              @Override
  public static <T> ServerServiceDefinition useMarshalledMessages(
 *     http://www.apache.org/licenses/LICENSE-2.0
import java.util.List;
    return new ServerCallHandler<WReqT, WRespT>() {
        definition.getMethodDescriptor(),
   * @param interceptors list of interceptors to apply to the service.
   */
        new ArrayList<>();
          @Override
          @Override
      List<? extends ServerInterceptor> interceptors) {

      final MethodDescriptor<OReqT, ORespT> originalMethod,
 *
   *
    List<? extends ServerInterceptor> copy = new ArrayList<>(interceptors);
    return ServerMethodDefinition.create(wrappedMethod, wrappedHandler);
    }
          public InputStream stream(final InputStream value) {
          @Override
 * Copyright 2014 The gRPC Authors

          @Override

      final MethodDescriptor<ReqT, RespT> wrappedMethodDescriptor =
/**
  }
 *
  public static ServerServiceDefinition useInputStreamMessages(
      final MethodDescriptor.Marshaller<T> marshaller) {
  private ServerInterceptors() {}
  }

    @Override
            }
      ServerInterceptor... interceptors) {
 * See the License for the specific language governing permissions and
   * of their application.  This can also be chained to allow for interceptors to handle messages
   * combined with the intercept methods will allow the developer to choose whether to intercept

   * @param serviceDef the service definition to convert messages to T
          final ServerCall<WReqT, WRespT> call,
   * types of their application.
    ServerServiceDefinition.Builder serviceDefBuilder

          }
              }
   * @return a wrapped version of {@code serviceDef} with the InputStream conversion applied.
  public static ServerServiceDefinition intercept(BindableService bindableService,
      final MethodDescriptor<?, ?> originalMethodDescriptor = definition.getMethodDescriptor();
              }
    ServerCallHandler<ReqT, RespT> callHandler = method.getServerCallHandler();
            .setSchemaDescriptor(serviceDef.getServiceDescriptor().getSchemaDescriptor());
   * {@code interceptors} before calling the pre-existing {@code ServerCallHandler}. The last

  public static <ReqT, RespT> ServerServiceDefinition useMarshalledMessages(
            if (stream.markSupported()) {
   * Create a new {@code ServerServiceDefinition} whose {@link ServerCallHandler}s will call
    return serviceBuilder.build();
        final ServerCall<OReqT, ORespT> unwrappedCall =
  /**
   * markSupported().  The {@code ServerCallHandler} created will automatically
        new ArrayList<>();

    return interceptForward(serviceDef, Arrays.asList(interceptors));
  /**
    return intercept(serviceDef, Arrays.asList(interceptors));
   *
        };
  // Prevent instantiation
                                                  List<? extends ServerInterceptor> interceptors) {
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/9870")
    Collections.reverse(copy);
              protected ServerCall<WReqT, WRespT> delegate() {
   */
   * Create a new {@code ServerServiceDefinition} whose {@link MethodDescriptor} serializes to
   * requests and separate {@link MethodDescriptor} for serializing responses. The {@code
   * @param interceptors list of interceptors to apply to the service.
   * the chain if the added cost of serialization is not a concern.
            delegate().onMessage(originalMessage);
  static <OReqT, ORespT, WReqT, WRespT> ServerMethodDefinition<WReqT, WRespT> wrapMethod(
   * as multiple different T types within the chain if the added cost of serialization is not
      this.callHandler = callHandler;
  }
      final ServerServiceDefinition serviceDef,
import java.io.BufferedInputStream;
        wrappedMethod);
   * messages of ReqT/RespT, or the modeled types of their application. This can also be chained
      ServerServiceDefinition.Builder serviceDefBuilder, ServerMethodDefinition<ReqT, RespT> method,
      final ServerCallHandler<OReqT, ORespT> originalHandler,
    }
  }
          protected ServerCall.Listener<OReqT> delegate() {
   * Create a new {@code ServerServiceDefinition} with {@link MethodDescriptor} for deserializing
    final ServerCallHandler<WReqT, WRespT> wrappedHandler = wrapHandler(
package io.grpc;


  public static ServerServiceDefinition interceptForward(BindableService bindableService,
          originalMethodDescriptor.toBuilder(requestMarshaller, responseMarshaller).build();
   * convert back to the original types for request and response before calling the existing
   * @return a wrapped version of {@code serviceDef} with the ReqT and RespT conversion applied.

      callHandler = InterceptCallHandler.create(interceptor, callHandler);
   * convert back to the original types for request and response before calling the existing
      return serviceDef;
              return new BufferedInputStream(stream);
   *
    serviceDefBuilder.addMethod(method.withServerCallHandler(callHandler));
      List<? extends ServerInterceptor> interceptors) {
   * @param interceptors array of interceptors to apply to the service.
        final ServerCall.Listener<OReqT> originalListener = originalHandler
        return new PartialForwardingServerCallListener<WReqT>() {
      final MethodDescriptor<WReqT, WRespT> wrappedMethod) {
   * {@code ServerCallHandler}.  Calling this method combined with the intercept methods will
          public InputStream parse(final InputStream stream) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  private static final class KnownLengthBufferedInputStream extends BufferedInputStream
      return new InterceptCallHandler<>(interceptor, callHandler);

import java.io.InputStream;
  /**
   * interceptor will have its {@link ServerInterceptor#interceptCall} called first.
      final ServerServiceDefinition serviceDef) {
   * @param serviceDef   the service definition for which to intercept all its methods.
          final Metadata headers) {
    return interceptForward(bindableService.bindService(), Arrays.asList(interceptors));
   */
 * you may not use this file except in compliance with the License.
        new MethodDescriptor.Marshaller<InputStream>() {
   * a concern.
      BindableService bindableService,
import java.util.Collections;
 * Licensed under the Apache License, Version 2.0 (the "License");
   * @param serviceDef   the service definition for which to intercept all its methods.
      @Override
            } else if (stream instanceof KnownLength) {
  /** {@link BufferedInputStream} that also implements {@link KnownLength}. */
   * @return a wrapped version of {@code serviceDef} with the interceptors applied.
                return originalMethod;

   * @param <RespT>            the response payload type.
    for (ServerInterceptor interceptor : interceptors) {
 * limitations under the License.
    private InterceptCallHandler(
 * distributed under the License is distributed on an "AS IS" BASIS,
          }
  private static <ReqT, RespT> void wrapAndAddMethod(
        ServerInterceptor interceptor, ServerCallHandler<ReqT, RespT> callHandler) {
                final WRespT wrappedMessage = wrappedMethod.parseResponse(is);
 * Utility methods for working with {@link ServerInterceptor}s.
  }
    private final ServerCallHandler<ReqT, RespT> callHandler;
   * and response before calling the existing {@code ServerCallHandler}.  Calling this method
    List<MethodDescriptor<?, ?>> wrappedDescriptors =
      List<? extends ServerInterceptor> interceptors) {
   *
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1712")
   * @return a wrapped version of {@code serviceDef} with the interceptors applied.
      final MethodDescriptor.Marshaller<RespT> responseMarshaller) {
    Preconditions.checkNotNull(bindableService, "bindableService");
   */

      ServerInterceptor... interceptors) {
            final OReqT originalMessage = originalMethod.parseRequest(is);
    final ServiceDescriptor.Builder serviceDescriptorBuilder =
    return useMarshalledMessages(serviceDef, marshaller);
      final ServerMethodDefinition<OReqT, ORespT> definition,
        Metadata headers) {
      return interceptor.interceptCall(call, headers, callHandler);
  }
  }
      serviceBuilder.addMethod(definition);
    }
    return intercept(bindableService.bindService(), interceptors);
   * @return a wrapped version of {@code serviceDef} with the interceptors applied.
        ServerInterceptor interceptor, ServerCallHandler<ReqT, RespT> callHandler) {
              return stream;
          }

}
   * @param responseMarshaller response marshaller
import java.util.ArrayList;
    }
                                                  ServerInterceptor... interceptors) {
   * Create a new {@code ServerServiceDefinition} whose {@link ServerCallHandler}s will call
          public void onMessage(WReqT message) {
import java.util.Arrays;
   */
      List<? extends ServerInterceptor> interceptors) {
  public static ServerServiceDefinition interceptForward(
  }
import com.google.common.base.Preconditions;
      wrapAndAddMethod(serviceDefBuilder, method, interceptors);
    return interceptForward(bindableService.bindService(), interceptors);
              public void sendMessage(ORespT message) {

    public static <ReqT, RespT> InterceptCallHandler<ReqT, RespT> create(
      serviceDescriptorBuilder.addMethod(wrappedDescriptor);
 * You may obtain a copy of the License at
   * @param requestMarshaller  request marshaller
   * @param interceptors array of interceptors to apply to the service.
    // Create the new service definition.
  /**
    return intercept(bindableService.bindService(), Arrays.asList(interceptors));
  }
    // Build the new service descriptor
  }
            new PartialForwardingServerCall<OReqT, ORespT>() {

   * to allow for interceptors to handle messages as multiple different ReqT/RespT types within
  }
    }
        = ServerServiceDefinition.builder(serviceDef.getServiceDescriptor());
    for (final ServerMethodDefinition<?, ?> definition : serviceDef.getMethods()) {
   * @param <ReqT>             the request payload type
    private final ServerInterceptor interceptor;
              @Override
   * @return a wrapped version of {@code serviceDef} with the T conversion applied.

    for (ServerMethodDefinition<?, ?> method : serviceDef.getMethods()) {
      wrappedDescriptors.add(wrappedMethodDescriptor);
      public ServerCall.Listener<WReqT> startCall(
   * {@code interceptors} before calling the pre-existing {@code ServerCallHandler}. The first
      this.interceptor = Preconditions.checkNotNull(interceptor, "interceptor");
  private static <OReqT, ORespT, WReqT, WRespT> ServerCallHandler<WReqT, WRespT> wrapHandler(
              return new KnownLengthBufferedInputStream(stream);
   * @param serviceDef   the service definition for which to intercept all its methods.
  /**
   * @return a wrapped version of {@code serviceDef} with the interceptors applied.
   * allow the developer to choose whether to intercept messages of T, or the modeled types
  }
   *
public final class ServerInterceptors {
  public static ServerServiceDefinition intercept(ServerServiceDefinition serviceDef,
    }
   * and from T for all methods.  The {@code ServerCallHandler} created will automatically
 * Unless required by applicable law or agreed to in writing, software
                final InputStream is = originalMethod.streamResponse(message);
    }
      final MethodDescriptor.Marshaller<ReqT> requestMarshaller,
    final ServerServiceDefinition.Builder serviceBuilder =

                delegate().sendMessage(wrappedMessage);
        };
 */
      wrappedMethods.add(wrapMethod(definition, wrappedMethodDescriptor));
      super(in);
  public static ServerServiceDefinition interceptForward(ServerServiceDefinition serviceDef,
   * interceptor will have its {@link ServerInterceptor#interceptCall} called first.
   */
    // Wrap the descriptors
  static final class InterceptCallHandler<ReqT, RespT> implements ServerCallHandler<ReqT, RespT> {
   * {@code interceptors} before calling the pre-existing {@code ServerCallHandler}. The last
              @Override
            return value;
      final ServerServiceDefinition serviceDef,
    Preconditions.checkNotNull(serviceDef, "serviceDef");
    List<ServerMethodDefinition<?, ?>> wrappedMethods =

  /**
        ServerServiceDefinition.builder(serviceDescriptorBuilder.build());
   * Create a new {@code ServerServiceDefinition} whose {@link MethodDescriptor} serializes to
  }
      implements KnownLength {
            } else {
   * interceptor will have its {@link ServerInterceptor#interceptCall} called first.
   * interceptor will have its {@link ServerInterceptor#interceptCall} called first.
   * Create a new {@code ServerServiceDefinition} whose {@link ServerCallHandler}s will call
   * ServerCallHandler} created will automatically convert back to the original types for request

        ServiceDescriptor.newBuilder(serviceDef.getServiceDescriptor().getName())
    final MethodDescriptor.Marshaller<InputStream> marshaller =

 */
    if (interceptors.isEmpty()) {
    KnownLengthBufferedInputStream(InputStream in) {
    };
  public static ServerServiceDefinition intercept(BindableService bindableService,
                return call;

                                                         ServerInterceptor... interceptors) {
   *
   * @param serviceDef         the service definition to add request and response marshallers to.
    Preconditions.checkNotNull(bindableService, "bindableService");
   */
        definition.getServerCallHandler(),
    for (MethodDescriptor<?, ?> wrappedDescriptor : wrappedDescriptors) {
              public MethodDescriptor<OReqT, ORespT> getMethodDescriptor() {
   *
    return intercept(serviceDef, copy);
   * Create a new {@code ServerServiceDefinition} whose {@link ServerCallHandler}s will call
      ServerServiceDefinition serviceDef,
  /**
    }
    public ServerCall.Listener<ReqT> startCall(
      final MethodDescriptor<WReqT, WRespT> wrappedMethod) {

            return originalListener;
      }
            };
        ServerCall<ReqT, RespT> call,
/*
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1712")
   * {@code interceptors} before calling the pre-existing {@code ServerCallHandler}. The first

   * allow the developer to choose whether to intercept messages of InputStream, or the modeled
  }

